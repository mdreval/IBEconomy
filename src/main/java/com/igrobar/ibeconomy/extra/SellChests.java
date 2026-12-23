package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.feature.ConfirmMenu;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.util.Money;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.block.Container;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.5.0: сундук-скупщик (сам продаёт содержимое по ценам /sell) и жезл продажи (клик по сундуку). У обоих один жёсткий
 * дневной лимит денег на игрока — иначе фермы печатали бы деньги.
 * 1.5.0: the seller chest (sells its contents at /sell prices by itself) and the sell wand (click a chest). Both share one
 * hard daily money limit per player — otherwise farms would print money.
 */
public final class SellChests extends Feature implements Listener {
    /** Поставленный сундук. / A placed chest. */
    record Placed(String world, int x, int y, int z, UUID owner) {
        String key() {
            return this.world + ":" + this.x + ":" + this.y + ":" + this.z;
        }
    }

    private final NamespacedKey chestKey;
    private final NamespacedKey wandKey;
    private final NamespacedKey usesKey;
    private final Map<String, Placed> chests = new ConcurrentHashMap<>();
    /** uuid → [день, сумма]. / uuid → [day, sum]. */
    private final Map<UUID, Object[]> sold = new ConcurrentHashMap<>();
    private final Map<UUID, BigDecimal> report = new ConcurrentHashMap<>();
    private final Map<UUID, String> warned = new ConcurrentHashMap<>();
    private Tasks.Handle timer;
    private boolean loaded;
    private long reported = System.currentTimeMillis();

    public SellChests(IBEconomy plugin) {
        super(plugin);
        this.chestKey = new NamespacedKey(plugin, "sell_chest");
        this.wandKey = new NamespacedKey(plugin, "sell_wand");
        this.usesKey = new NamespacedKey(plugin, "sell_wand_uses");
    }

    @Override
    protected void forget(UUID uuid) {
        this.sold.remove(uuid);
    }

    @Override
    protected String path() {
        return "sell-chests";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    private File file() {
        return this.plugin.file("sell-chests.yml");
    }

    @Override
    protected void reloaded() {
        if (!this.loaded) {
            this.loaded = true;
            for (String line : YamlConfiguration.loadConfiguration(this.file()).getStringList("chests")) {
                String[] p = line.split("\\|");
                try {
                    Placed placed = new Placed(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3]), UUID.fromString(p[4]));
                    this.chests.put(placed.key(), placed);
                } catch (RuntimeException exception) {
                    this.plugin.getLogger().warning("sell-chests.yml: bad line " + line);
                }
            }
        }
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        if (this.enabled && this.config.getBoolean("chest.enabled", true)) {
            long period = Math.max(5, this.config.getLong("chest.interval-seconds", 60)) * 20L;
            this.timer = this.plugin.tasks().globalTimer(this::tick, period, period);
        }
    }

    private void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("chests", this.chests.values().stream().map(c -> c.world() + "|" + c.x() + "|" + c.y() + "|" + c.z() + "|" + c.owner()).toList());
        DataFile.save(this.plugin, this.file(), yaml.saveToString());
    }

    // ------------------------------------------------------------------ the limit

    private BigDecimal ladder(Player player, String key, double fallback) {
        return BigDecimal.valueOf(Auction.ladderValue(Auction.ladder(this.config.getConfigurationSection(key)),
                permission -> player != null && player.hasPermission(permission), true, fallback));
    }

    /** Дневной лимит игрока; не меньше нуля, «без лимита» не бывает. / A player's daily limit; there is no "unlimited". */
    BigDecimal limit(Player player) {
        return this.ladder(player, "daily-limit", 10000).max(BigDecimal.ZERO);
    }

    private synchronized BigDecimal soldToday(UUID uuid) {
        Object[] state = this.sold.computeIfAbsent(uuid, key -> {
            String value = this.data(key, "chestsold");
            BigDecimal sum = value != null && value.startsWith(today() + ";") ? Money.parse(value.substring(value.indexOf(';') + 1)) : null;
            return new Object[] {today(), sum == null ? BigDecimal.ZERO : sum};
        });
        if (!today().equals(state[0])) {
            state[0] = today();
            state[1] = BigDecimal.ZERO;
        }
        return (BigDecimal) state[1];
    }

    BigDecimal left(Player player) {
        return this.limit(player).subtract(this.soldToday(player.getUniqueId())).max(BigDecimal.ZERO);
    }

    /** Продать содержимое: проверка лимита и начисление под одним замком. / Sell the contents: limit check and payout under one lock. */
    private SellShop.Sale sell(Player owner, String group, Inventory inventory, double percent) {
        Currency currency = this.plugin.extras().sell().currency();
        String storage = currency.storageGroup(group);
        if (this.plugin.noIncome(currency, storage)) {
            return new SellShop.Sale(0, BigDecimal.ZERO, false);
        }
        UUID uuid = owner.getUniqueId();
        double multiplier = Math.max(0, percent) / 100 * (this.config.getBoolean("use-boosters", false)
                ? this.plugin.extras().sell().bonus(uuid, group) : 1);
        synchronized (this) {
            BigDecimal room = this.left(owner);
            SellShop.Sale sale = this.plugin.extras().sell().sellContents(inventory, group, multiplier, room);
            BigDecimal money = sale.money().setScale(currency.decimals(), RoundingMode.DOWN);
            if (money.signum() > 0) {
                BigDecimal sum = this.soldToday(uuid).add(money);
                Object[] state = this.sold.get(uuid);
                if (state != null) {
                    state[1] = sum;
                }
                String value = today() + ";" + sum.toPlainString();
                this.plugin.tasks().async(() -> {
                    this.accounts().deposit(uuid, currency, storage, money, TxType.CHEST_SELL, "sell-chest", null, "sold " + sale.count() + " items");
                    this.data(uuid, "chestsold", value);
                });
            }
            return new SellShop.Sale(sale.count(), money, sale.limited());
        }
    }

    private void limitMessage(Player player) {
        if (!today().equals(this.warned.put(player.getUniqueId(), today()))) {
            this.send(player, "chest-limit", "%limit%", this.plugin.extras().sell().currency().format(this.limit(player)));
        }
    }

    // ------------------------------------------------------------------ the timer

    private void tick() {
        for (Placed placed : this.chests.values()) {
            Player owner = Bukkit.getPlayer(placed.owner());
            World world = Bukkit.getWorld(placed.world());
            // хозяин не в сети — сундук ждёт (иначе ферма работала бы сутками без игрока) / the owner is offline — the chest waits
            if (owner == null || world == null || !world.isChunkLoaded(placed.x() >> 4, placed.z() >> 4)) {
                continue;
            }
            Location at = new Location(world, placed.x(), placed.y(), placed.z());
            this.plugin.tasks().location(at, () -> this.process(placed, at.getBlock(), owner));
        }
        long minutes = Math.max(1, this.config.getLong("chest.report-minutes", 10));
        if (System.currentTimeMillis() - this.reported >= minutes * 60_000L) {
            this.reported = System.currentTimeMillis();
            for (UUID uuid : new ArrayList<>(this.report.keySet())) {
                BigDecimal sum = this.report.remove(uuid);
                Player player = Bukkit.getPlayer(uuid);
                if (player != null && sum != null && sum.signum() > 0) {
                    Currency currency = this.plugin.extras().sell().currency();
                    this.send(player, "chest-report", "%amount%", currency.format(sum), "%left%", currency.format(this.left(player)));
                }
            }
        }
    }

    private void process(Placed placed, Block block, Player owner) {
        if (!(block.getState() instanceof Chest chest) || !this.marked(chest)) {
            this.chests.remove(placed.key());
            this.save();
            return;
        }
        Inventory inventory = chest.getBlockInventory();
        if (inventory.isEmpty() || this.plugin.guard() != null && this.plugin.guard().isFrozen(placed.owner())) {
            return;
        }
        String group = this.plugin.service().groups().groupOf(placed.world());
        if (this.onMap(this.list("disabled-maps"), group)) {
            return;
        }
        SellShop.Sale sale = this.sell(owner, group, inventory, this.config.getDouble("chest.price-percent", 100));
        if (sale.money().signum() > 0) {
            this.report.merge(placed.owner(), sale.money(), BigDecimal::add);
        }
        if (sale.limited()) {
            this.limitMessage(owner);
        }
    }

    private boolean marked(Chest chest) {
        return chest.getPersistentDataContainer().has(this.chestKey, PersistentDataType.STRING);
    }

    // ------------------------------------------------------------------ items

    ItemStack chestItem(CommandSender viewer, int amount) {
        ItemStack item = Menu.item(Material.CHEST, this.plugin.lang().get(viewer, "chest-item"),
                List.of(this.plugin.lang().get(viewer, "chest-item-lore", "%seconds%", String.valueOf(this.config.getLong("chest.interval-seconds", 60))).split("\n")));
        item.setAmount(amount);
        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(this.chestKey, PersistentDataType.STRING, "1");
        item.setItemMeta(meta);
        return item;
    }

    /** uses = 0 — бесконечный. / uses = 0 — unlimited. */
    ItemStack wandItem(CommandSender viewer, int uses) {
        ItemStack item = new ItemStack(Menu.material(this.config.getString("wand.material", "BLAZE_ROD"), Material.BLAZE_ROD));
        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(this.wandKey, PersistentDataType.STRING, UUID.randomUUID().toString());
        meta.getPersistentDataContainer().set(this.usesKey, PersistentDataType.INTEGER, uses);
        item.setItemMeta(meta);
        this.describe(item, viewer, uses);
        return item;
    }

    private void describe(ItemStack item, CommandSender viewer, int uses) {
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(this.plugin.lang().get(viewer, "wand-item"));
        meta.setLore(List.of(this.plugin.lang().get(viewer, "wand-item-lore", "%uses%", uses <= 0 ? "∞" : String.valueOf(uses)).split("\n")));
        item.setItemMeta(meta);
    }

    private boolean is(ItemStack item, NamespacedKey key) {
        return item != null && item.hasItemMeta() && item.getItemMeta().getPersistentDataContainer().has(key, PersistentDataType.STRING);
    }

    private long owned(UUID uuid) {
        return this.chests.values().stream().filter(c -> c.owner().equals(uuid)).count();
    }

    // ------------------------------------------------------------------ events

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        if (!this.is(event.getItemInHand(), this.chestKey)) {
            return;
        }
        Player player = event.getPlayer();
        String group = this.group(player.getUniqueId());
        if (!this.enabled || !this.config.getBoolean("chest.enabled", true) || this.onMap(this.list("disabled-maps"), group)
                || this.plugin.noIncome(this.plugin.extras().sell().currency(), this.plugin.extras().sell().currency().storageGroup(group))) {
            this.send(player, this.enabled ? "feature-not-here" : "feature-disabled");
            event.setCancelled(true);
            return;
        }
        int max = this.ladder(player, "chest.max-per-player", 3).intValue();
        if (this.owned(player.getUniqueId()) >= max) {
            this.send(player, "chest-max", "%limit%", String.valueOf(max));
            event.setCancelled(true);
            return;
        }
        Block block = event.getBlockPlaced();
        Placed placed = new Placed(block.getWorld().getName(), block.getX(), block.getY(), block.getZ(), player.getUniqueId());
        this.plugin.tasks().locationLater(block.getLocation(), () -> {
            if (!(block.getState() instanceof Chest chest)) {
                return;
            }
            chest.getPersistentDataContainer().set(this.chestKey, PersistentDataType.STRING, player.getUniqueId().toString());
            chest.update(true, false);
            this.chests.put(placed.key(), placed);
            this.save();
            this.send(player, "chest-placed", "%seconds%", String.valueOf(this.config.getLong("chest.interval-seconds", 60)),
                    "%limit%", this.plugin.extras().sell().currency().format(this.limit(player)));
        }, 1L);
    }

    private Placed at(Block block) {
        return block.getType() != Material.CHEST ? null
                : this.chests.get(block.getWorld().getName() + ":" + block.getX() + ":" + block.getY() + ":" + block.getZ());
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        Placed placed = this.at(event.getBlock());
        if (placed == null) {
            return;
        }
        Player player = event.getPlayer();
        if (!placed.owner().equals(player.getUniqueId()) && !player.hasPermission("ibeconomy.sellchest.admin")) {
            event.setCancelled(true);
            this.send(player, "chest-not-yours");
        }
    }

    /** Сломали по-настоящему: сундук выпадает как сундук-скупщик. / Really broken: it drops as a seller chest. */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBroken(BlockBreakEvent event) {
        Block block = event.getBlock();
        Placed placed = this.at(block);
        if (placed == null) {
            return;
        }
        this.chests.remove(placed.key());
        this.save();
        if (!event.isDropItems()) {
            return;
        }
        event.setDropItems(false);
        Location drop = block.getLocation().add(0.5, 0.3, 0.5);
        if (block.getState() instanceof Chest chest) {
            for (ItemStack item : chest.getBlockInventory().getContents()) {
                if (item != null && !item.getType().isAir()) {
                    block.getWorld().dropItemNaturally(drop, item);
                }
            }
            chest.getBlockInventory().clear();
        }
        if (event.getPlayer().getGameMode() != org.bukkit.GameMode.CREATIVE) {
            block.getWorld().dropItemNaturally(drop, this.chestItem(event.getPlayer(), 1));
        }
    }

    private void explode(List<Block> blocks) {
        blocks.removeIf(block -> this.at(block) != null);
    }

    @EventHandler(ignoreCancelled = true)
    public void onEntityExplode(EntityExplodeEvent event) {
        this.explode(event.blockList());
    }

    @EventHandler(ignoreCancelled = true)
    public void onBlockExplode(BlockExplodeEvent event) {
        this.explode(event.blockList());
    }

    /** Обе половины двойного сундука (или один блок). / Both halves of a double chest (or the single block). */
    private static List<Block> halves(Block block) {
        if (block.getState() instanceof Chest chest && chest.getInventory().getHolder() instanceof org.bukkit.block.DoubleChest pair) {
            List<Block> blocks = new ArrayList<>();
            for (Object side : new Object[] {pair.getLeftSide(), pair.getRightSide()}) {
                if (side instanceof Chest half) {
                    blocks.add(half.getBlock());
                }
            }
            if (!blocks.isEmpty()) {
                return blocks;
            }
        }
        return List.of(block);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onInteract(PlayerInteractEvent event) {
        Block block = event.getClickedBlock();
        if (!this.enabled || block == null || block.getType() != Material.CHEST || event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        Player player = event.getPlayer();
        if (player.hasPermission("ibeconomy.sellchest.admin")) {
            return;
        }
        // чужой сундук-скупщик не открыть и через обычный сундук, приставленный рядом
        // someone else's seller chest can't be opened through a normal chest placed next to it either
        for (Block half : halves(block)) {
            Placed placed = this.at(half);
            if (placed != null && !placed.owner().equals(player.getUniqueId())) {
                event.setCancelled(true);
                if (event.getHand() == EquipmentSlot.HAND) {
                    this.send(player, "chest-not-yours");
                }
                return;
            }
        }
    }

    /**
     * Жезл. MONITOR — после всех плагинов защиты (WorldGuard, замки, другие приваты): запретил хоть один — жезл не сработает.
     * The wand. MONITOR — after every protection plugin (WorldGuard, locks, other claims): if any of them denied, the wand does nothing.
     */
    @EventHandler(priority = EventPriority.MONITOR)
    public void onWand(PlayerInteractEvent event) {
        Block block = event.getClickedBlock();
        ItemStack hand = event.getItem();
        if (!this.enabled || block == null || event.getAction() != Action.RIGHT_CLICK_BLOCK || event.getHand() != EquipmentSlot.HAND
                || !this.is(hand, this.wandKey) || !(block.getState() instanceof Container container)) {
            return;
        }
        Player player = event.getPlayer();
        boolean denied = event.useInteractedBlock() == Event.Result.DENY;
        event.setCancelled(true);
        UUID shopOwner = this.plugin.extras().signs().containerOwner(block);
        if (denied || shopOwner != null && !shopOwner.equals(player.getUniqueId())) {
            this.send(player, "chest-not-yours");
            return;
        }
        for (Block half : halves(block)) {
            Placed placed = this.at(half);
            if (placed != null && !placed.owner().equals(player.getUniqueId())) {
                this.send(player, "chest-not-yours");
                return;
            }
            if (!this.claimAllows(player, half)) {
                this.send(player, "wand-claim");
                return;
            }
        }
        this.useWand(player, hand, container);
    }

    /**
     * wand.claims: owner — в привате только его владелец; members — и участники; never — ни в одном привате; any — решает только защита.
     * Проверяются приваты блоками и регионы WorldGuard; действует и на админов.
     * wand.claims: owner — in a claim only its owner; members — members too; never — in no claim; any — only the protection decides.
     * Checks private blocks and WorldGuard regions; applies to admins as well.
     */
    private boolean claimAllows(Player player, Block block) {
        String mode = this.config.getString("wand.claims", "owner").trim().toLowerCase(Locale.ROOT);
        if (mode.equals("any")) {
            return true;
        }
        UUID uuid = player.getUniqueId();
        PrivateBlocks.Privat privat = this.plugin.extras().privateBlocks().privatAt(block.getLocation());
        if (privat != null && !claimAllows(mode, uuid, java.util.Set.of(privat.owner), privat.member(uuid))) {
            return false;
        }
        int[] at = {block.getX(), block.getY(), block.getZ()};
        List<WorldGuardBridge.Overlap> regions = WorldGuardBridge.overlapping(block.getWorld(), at, at);
        int top = regions.stream().mapToInt(WorldGuardBridge.Overlap::priority).max().orElse(0);
        for (WorldGuardBridge.Overlap region : regions) {
            // решают регионы с высшим приоритетом: приват внутри большого региона карты / the highest priority decides: a claim inside a map-wide region
            if (region.priority() == top && !claimAllows(mode, uuid, region.owners(), region.owners().contains(uuid) || region.members().contains(uuid))) {
                return false;
            }
        }
        return true;
    }

    static boolean claimAllows(String mode, UUID uuid, java.util.Set<UUID> owners, boolean member) {
        return switch (mode) {
            case "never" -> false;
            case "members" -> member;
            default -> owners.contains(uuid);
        };
    }

    private void useWand(Player player, ItemStack wand, Container container) {
        String group = this.group(player.getUniqueId());
        if (!this.config.getBoolean("wand.enabled", true) || this.onMap(this.list("disabled-maps"), group)) {
            this.send(player, "feature-not-here");
            return;
        }
        if (!player.hasPermission("ibeconomy.sellwand.use")) {
            this.send(player, "wand-privilege");
            return;
        }
        Currency currency = this.plugin.extras().sell().currency();
        if (this.blocked(player) || this.plugin.noIncome(player, currency, currency.storageGroup(group))) {
            return;
        }
        SellShop.Sale sale = this.sell(player, group, container.getInventory(), this.config.getDouble("wand.price-percent", 100));
        if (sale.count() == 0) {
            if (sale.limited()) {
                this.send(player, "chest-limit", "%limit%", currency.format(this.limit(player)));
            } else {
                this.send(player, "sell-nothing");
            }
            return;
        }
        this.send(player, "wand-sold", "%count%", String.valueOf(sale.count()), "%amount%", currency.format(sale.money()), "%left%", currency.format(this.left(player)));
        ItemMeta meta = wand.getItemMeta();
        int uses = meta.getPersistentDataContainer().getOrDefault(this.usesKey, PersistentDataType.INTEGER, 0);
        if (uses == 1) {
            player.getInventory().setItemInMainHand(null);
            this.send(player, "wand-broken");
        } else if (uses > 1) {
            meta.getPersistentDataContainer().set(this.usesKey, PersistentDataType.INTEGER, uses - 1);
            wand.setItemMeta(meta);
            this.describe(wand, player, uses - 1);
            player.getInventory().setItemInMainHand(wand);
        }
    }

    // ------------------------------------------------------------------ commands and placeholders

    private void buy(Player player, boolean wand) {
        String section = wand ? "wand" : "chest";
        BigDecimal price = this.money(section + ".price", "0");
        Currency currency = this.currency(this.config.getString(section + ".price-currency", ""));
        if (!this.config.getBoolean(section + ".enabled", true) || price.signum() <= 0) {
            this.send(player, "chest-not-sold");
            return;
        }
        if (wand && !player.hasPermission("ibeconomy.sellwand.use")) {
            this.send(player, "wand-privilege");
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        int uses = Math.max(0, this.config.getInt("wand.uses", 50));
        BigDecimal cost = currency.scale(price);
        ItemStack item = wand ? this.wandItem(player, uses) : this.chestItem(player, 1);
        ConfirmMenu.open(this.plugin, player, this.plugin.lang().get(player, "chest-buy", "%item%", item.getItemMeta().getDisplayName(), "%price%", currency.format(cost)), () -> {
            String group = this.group(player.getUniqueId());
            var result = this.accounts().withdraw(player.getUniqueId(), currency, currency.storageGroup(group), cost, TxType.SHOP_BUY, player.getName(), null, "sell " + section);
            if (!result.success()) {
                com.igrobar.ibeconomy.command.Messages.result(this.plugin, player, result, currency);
                return;
            }
            this.treasury().collect("sell-chests", currency, currency.storageGroup(group), cost, "sell " + section);
            this.plugin.extras().auction().giveBack(player, group, item, "ah-reason-bought");
            this.send(player, "ah-bought", "%item%", item.getItemMeta().getDisplayName(), "%amount%", "1", "%price%", currency.format(cost));
        });
    }

    /** Окно: что это такое, остаток лимита на сегодня, купить сундук или жезл. / A window: what it is, today's limit, buy a chest or a wand. */
    void open(Player player) {
        Currency currency = this.plugin.extras().sell().currency();
        Menu menu = new Menu(4, this.plugin.lang().get(player, "chest-menu-title"));
        menu.set(4, Menu.item(Material.KNOWLEDGE_BOOK, this.plugin.lang().get(player, "ah-help-title"),
                List.of(this.plugin.lang().get(player, "chest-menu-help").split("\n"))), null);
        menu.set(11, this.offer(player, this.chestItem(player, 1), "chest"), click -> this.buy(click.player(), false));
        menu.set(13, Menu.item(Material.CLOCK, this.plugin.lang().get(player, "chest-menu-today"),
                List.of(this.plugin.lang().get(player, "chest-menu-today-lore", "%count%", String.valueOf(this.owned(player.getUniqueId())),
                        "%max%", this.ladder(player, "chest.max-per-player", 3).toBigInteger().toString(), "%left%", currency.format(this.left(player)),
                        "%limit%", currency.format(this.limit(player))).split("\n"))), null);
        menu.set(15, this.offer(player, this.wandItem(player, Math.max(0, this.config.getInt("wand.uses", 50))), "wand"), click -> this.buy(click.player(), true));
        menu.set(31, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    /** Товар в окне: только картинка с ценой, без меток настоящего сундука и жезла. / A picture with the price, without the real item's marks. */
    private ItemStack offer(Player player, ItemStack real, String section) {
        ItemMeta meta = real.getItemMeta();
        List<String> lore = new ArrayList<>(meta.getLore() == null ? List.of() : meta.getLore());
        lore.add("");
        BigDecimal price = this.money(section + ".price", "0");
        if (section.equals("wand") && !player.hasPermission("ibeconomy.sellwand.use")) {
            lore.add(this.plugin.lang().get(player, "wand-privilege"));
        } else if (this.config.getBoolean(section + ".enabled", true) && price.signum() > 0) {
            Currency currency = this.currency(this.config.getString(section + ".price-currency", ""));
            lore.addAll(List.of(this.plugin.lang().get(player, "chest-menu-price", "%price%", currency.format(currency.scale(price))).split("\n")));
        } else {
            lore.add(this.plugin.lang().get(player, "chest-not-sold"));
        }
        return Menu.item(real.getType(), meta.getDisplayName(), lore);
    }

    private BaseCommand command(String name, List<String> aliases, boolean wand) {
        SellChests feature = this;
        return new BaseCommand(this.plugin, name, aliases, "ibeconomy.sellchest") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String action = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
                if (action.equals("give")) {
                    if (!sender.hasPermission("ibeconomy.sellchest.admin")) {
                        this.send(sender, "no-permission");
                        return;
                    }
                    Player target = args.length > 1 ? Bukkit.getPlayerExact(args[1]) : sender instanceof Player self ? self : null;
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", args.length > 1 ? args[1] : "-");
                        return;
                    }
                    int n = (int) Math.max(wand ? 0 : 1, Math.min(wand ? 1_000_000 : 64, number(args.length > 2 ? args[2] : null,
                            wand ? feature.config.getInt("wand.uses", 50) : 1)));
                    ItemStack item = wand ? feature.wandItem(target, n) : feature.chestItem(target, n);
                    this.plugin.tasks().player(target, () -> {
                        for (ItemStack rest : target.getInventory().addItem(item).values()) {
                            target.getWorld().dropItemNaturally(target.getLocation(), rest);
                        }
                    });
                    this.send(sender, "chest-given", "%player%", target.getName(), "%item%", item.getItemMeta().getDisplayName());
                    this.plugin.audit(sender.getName() + " gave a sell " + (wand ? "wand" : "chest") + " (" + n + ") to " + target.getName());
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (action.equals("buy")) {
                    feature.buy(player, wand);
                    return;
                }
                if (!action.equals("info")) {
                    feature.open(player);
                    return;
                }
                Currency currency = this.plugin.extras().sell().currency();
                this.send(player, "chest-info", "%count%", String.valueOf(feature.owned(player.getUniqueId())),
                        "%max%", feature.ladder(player, "chest.max-per-player", 3).toBigInteger().toString(), "%left%", currency.format(feature.left(player)),
                        "%limit%", currency.format(feature.limit(player)), "%label%", label);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                boolean admin = sender.hasPermission("ibeconomy.sellchest.admin");
                return args.length == 1 ? admin ? List.of("info", "buy", "give") : List.of("info", "buy") : args.length == 2 && admin ? players() : List.of();
            }
        };
    }

    @Override
    public List<BaseCommand> commands() {
        List<BaseCommand> list = new ArrayList<>();
        list.add(this.command(this.commandName("sellchest"), this.commandAliases(List.of()), false));
        String wand = this.config.getString("wand.command", "sellwand");
        if (wand != null && !wand.isBlank()) {
            list.add(this.command(wand.trim().toLowerCase(Locale.ROOT), List.of(), true));
        }
        return list;
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().async(() -> {
            this.sold.remove(player.getUniqueId());
            this.soldToday(player.getUniqueId());
        });
    }

    /** %ibeco_sellchest_left%, _limit, _sold (+ _formatted / _short), _count. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("sellchest_") || player == null) {
            return null;
        }
        Currency currency = this.plugin.extras().sell().currency();
        Player online = player.getPlayer();
        BigDecimal limit = this.limit(online);
        BigDecimal sum = this.soldToday(player.getUniqueId());
        return switch (unstyled(params.substring(10))) {
            case "left" -> style(currency, limit.subtract(sum).max(BigDecimal.ZERO), params);
            case "limit" -> style(currency, limit, params);
            case "sold" -> style(currency, sum, params);
            case "count" -> String.valueOf(this.owned(player.getUniqueId()));
            default -> null;
        };
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.IntStream;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.4: скупщик (shops/buyer.yml): окно, куда складывают вещи и продают одной кнопкой; категории с прокачкой цены; автопродажа для
 * привилегий. Цены и дневной предел — те же, что у /sell (shops/prices.yml, sell.daily-limit).
 * 1.5.4: the buyer (shops/buyer.yml): a window to put items in and sell with one button; categories whose price can be upgraded; auto-sell for
 * privileges. Prices and the daily limit are those of /sell (shops/prices.yml, sell.daily-limit).
 */
public final class Buyer extends Feature implements Listener {
    private static final String FILE = "buyer.yml";
    private static final int CELLS = 45;
    private static final int CLOSE = 45;
    private static final int SELL = 49;
    private static final int INVENTORY = 47;
    private static final int INFO = 53;

    private record Category(String id, String name, String color, Material icon, List<String> masks, boolean auto) {
    }

    /** Окно «сложите вещи сюда». / The "put items here" window. */
    static final class Window implements InventoryHolder {
        private Inventory inventory;
        private boolean closed;
        private boolean queued;

        @Override
        public Inventory getInventory() {
            return this.inventory;
        }
    }

    private final Map<String, Category> categories = new LinkedHashMap<>();
    private final Map<Material, Category> known = new ConcurrentHashMap<>();
    /** «владелец|карта» → категория → уровень. / "owner|map" → category → level. */
    private final Map<String, Map<String, Integer>> levels = new ConcurrentHashMap<>();
    private final Map<UUID, Set<String>> auto = new ConcurrentHashMap<>();
    private final Map<UUID, Window> open = new ConcurrentHashMap<>();
    private final Set<String> upgrading = ConcurrentHashMap.newKeySet();
    private com.igrobar.ibeconomy.platform.Tasks.Handle timer;

    public Buyer(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "buyer";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void reloaded() {
        this.categories.clear();
        this.known.clear();
        ConfigurationSection list = this.config.getConfigurationSection("categories");
        if (list != null) {
            for (String id : list.getKeys(false)) {
                ConfigurationSection one = list.getConfigurationSection(id);
                if (one != null && one.getBoolean("enabled", true)) {
                    this.categories.put(id.toLowerCase(Locale.ROOT), new Category(id.toLowerCase(Locale.ROOT), one.getString("name", id), one.getString("color", "&f"),
                            Menu.material(one.getString("icon"), Material.CHEST),
                            one.getStringList("items").stream().map(mask -> mask.trim().toUpperCase(Locale.ROOT).replace("*", ".*")).toList(), one.getBoolean("auto-sell", true)));
                }
            }
        }
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        if (this.enabled && this.config.getBoolean("auto-sell.enabled", true)) {
            long every = Math.max(3, this.config.getLong("auto-sell.every-seconds", 15)) * 20L;
            this.timer = this.plugin.tasks().asyncTimer(this::autoSell, every, every);
        }
    }

    private boolean ready() {
        return this.enabled && this.plugin.extras().sell().hasPrices();
    }

    private Category category(Material material) {
        return this.known.computeIfAbsent(material, type -> {
            for (Category category : this.categories.values()) {
                for (String mask : category.masks()) {
                    if (type.name().matches(mask)) {
                        return category;
                    }
                }
            }
            return new Category("", "", "", type, List.of(), false);
        });
    }

    // ------------------------------------------------------------------ upgrades

    private boolean upgrades() {
        return this.enabled && this.config.getBoolean("upgrades.enabled", true);
    }

    /** Чья прокачка: игрока или его клана (upgrades.owner). / Whose upgrade: the player's or their clan's (upgrades.owner). */
    private String owner(UUID uuid, String group) {
        if (this.config.getString("upgrades.owner", "player").equalsIgnoreCase("clan")) {
            Clan clan = this.plugin.extras().clanSystem().clanOf(uuid);
            return clan == null ? null : "clan:" + clan.id + "|" + group.toLowerCase(Locale.ROOT);
        }
        return uuid + "|" + group.toLowerCase(Locale.ROOT);
    }

    private Map<String, Integer> read(String owner) {
        Map<String, Integer> map = new ConcurrentHashMap<>();
        String raw = null;
        int cut = owner.indexOf('|');
        try {
            raw = owner.startsWith("clan:") ? this.storage().getMeta("buyer." + owner.substring(5)) : this.data(UUID.fromString(owner.substring(0, cut)), "buyer_" + owner.substring(cut + 1));
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning("buyer: " + exception.getMessage());
        }
        if (raw != null && !raw.isBlank()) {
            for (String part : raw.split(",")) {
                int colon = part.indexOf(':');
                if (colon > 0) {
                    map.put(part.substring(0, colon), (int) number(part.substring(colon + 1), 0));
                }
            }
        }
        return map;
    }

    private void write(String owner, Map<String, Integer> map) {
        String value = String.join(",", map.entrySet().stream().map(entry -> entry.getKey() + ":" + entry.getValue()).toList());
        int cut = owner.indexOf('|');
        if (owner.startsWith("clan:")) {
            try {
                this.storage().setMeta("buyer." + owner.substring(5), value);
            } catch (java.sql.SQLException exception) {
                this.plugin.getLogger().warning("buyer: " + exception.getMessage());
            }
        } else {
            this.data(UUID.fromString(owner.substring(0, cut)), "buyer_" + owner.substring(cut + 1), value);
        }
    }

    private int most() {
        return Math.max(0, this.config.getInt("upgrades.max-level", 10));
    }

    private int level(UUID uuid, String group, Category category) {
        String owner = this.upgrades() ? this.owner(uuid, group) : null;
        Map<String, Integer> map = owner == null ? null : this.levels.get(owner);
        if (map == null) {
            if (owner != null && Bukkit.getPlayer(uuid) != null) {
                this.plugin.tasks().async(() -> this.levels.computeIfAbsent(owner, this::read));
            }
            return 0;
        }
        return Math.min(this.most(), map.getOrDefault(category.id(), 0));
    }

    /** Множитель цены от прокачки категории. / The price multiplier of the category's upgrade. */
    double factor(UUID uuid, String group, Material material) {
        if (!this.upgrades()) {
            return 1;
        }
        Category category = this.category(material);
        return category.id().isEmpty() ? 1 : 1 + this.level(uuid, group, category) * Math.max(0, this.config.getDouble("upgrades.percent-per-level", 3)) / 100.0;
    }

    private BigDecimal cost(int level) {
        return this.currencyOf().scale(this.money("upgrades.price", "2500").multiply(BigDecimal.valueOf(Math.pow(Math.max(1, this.config.getDouble("upgrades.price-factor", 1.7)), level))));
    }

    private Currency currencyOf() {
        return this.currency(this.config.getString("upgrades.currency", "").isBlank() ? null : this.config.getString("upgrades.currency"));
    }

    private void upgrade(Player player, Category category, Runnable then) {
        if (!this.upgrades() || this.blocked(player)) {
            return;
        }
        UUID uuid = player.getUniqueId();
        String map = this.group(uuid);
        String owner = this.owner(uuid, map);
        if (owner == null) {
            this.send(player, "by-no-clan");
            return;
        }
        if (!this.upgrading.add(owner)) {
            return;
        }
        int seen = this.level(uuid, map, category);
        this.plugin.tasks().async(() -> {
            try {
                Map<String, Integer> now = this.read(owner); // уровень — из базы: его мог купить соклановец на другом сервере / from the database
                this.levels.put(owner, now);
                int level = now.getOrDefault(category.id(), 0);
                if (level != seen || level >= this.most()) {
                    return; // цена на кнопке уже другая — показать новую / the price on the button has changed — show the new one
                }
                Currency currency = this.currencyOf();
                String group = currency.storageGroup(map);
                BigDecimal price = this.cost(level);
                if (!this.accounts().withdraw(uuid, currency, group, price, TxType.BUYER_UPGRADE, "buyer", null, "buyer " + category.id() + " " + (level + 1)).success()) {
                    Look.poor(this.plugin, player, currency, price, map);
                    return;
                }
                now.put(category.id(), level + 1);
                this.write(owner, now);
                this.treasury().collect("shop", currency, group, price, "buyer " + category.id());
                this.send(player, "by-upgraded", "%category%", category.color() + Look.text(this.plugin, player, category.name()), "%level%", String.valueOf(level + 1),
                        "%percent%", this.percent(level + 1));
                this.plugin.tasks().player(player, () -> CustomMenus.playSound(player, "ENTITY_PLAYER_LEVELUP"));
            } finally {
                this.upgrading.remove(owner);
                this.plugin.tasks().player(player, then);
            }
        });
    }

    private String percent(int level) {
        double value = level * Math.max(0, this.config.getDouble("upgrades.percent-per-level", 3));
        return value == Math.rint(value) ? String.valueOf((long) value) : String.format(Locale.ROOT, "%.1f", value);
    }

    // ------------------------------------------------------------------ menus

    /** what: пусто — категории, put — сразу окно продажи, auto — автопродажа, иначе категория. / empty — categories, put — the sell window, auto. */
    void open(Player player, String what) {
        if (!this.ready()) {
            this.send(player, "feature-disabled");
            return;
        }
        if (!this.hereOrPreview(player, this.list("maps"), FILE)) {
            this.onlyHere(player, this.list("maps"), FILE);
            return;
        }
        if (!this.plugin.extras().sell().allowed(player)) {
            return;
        }
        String id = what == null ? "" : what.trim().toLowerCase(Locale.ROOT);
        if (id.equals("put") || id.equals("sell") || id.isEmpty() && this.config.getString("opens", "menu").equalsIgnoreCase("put")) {
            this.window(player);
        } else if (id.equals("auto")) {
            this.autoMenu(player);
        } else if (this.categories.containsKey(id)) {
            this.list(player, this.categories.get(id), 0);
        } else {
            this.menu(player);
        }
    }

    private Look income(Player player, Look look) {
        Currency currency = this.currency();
        BigDecimal[] day = this.plugin.extras().sell().day(player.getUniqueId());
        look.text("by-day", "%amount%", currency.format(day[0]));
        if (day[1].signum() > 0) {
            look.text("by-day-limit", "%amount%", currency.format(day[1])).raw(ProgressBar.of(day[0].longValue(), day[1].longValue()));
        }
        return look;
    }

    private void menu(Player player) {
        Menu menu = new Menu(5, this.plugin.lang().get(player, "by-title"));
        UUID uuid = player.getUniqueId();
        String group = this.group(uuid);
        Currency currency = this.currencyOf();
        int slot = 10;
        for (Category category : this.categories.values()) {
            if (slot > 16) {
                break;
            }
            int level = this.level(uuid, group, category);
            Look look = new Look(this.plugin, player).gap();
            if (this.upgrades()) {
                look.text("by-level", "%level%", String.valueOf(level), "%max%", String.valueOf(this.most())).text("by-bonus", "%percent%", this.percent(level));
                if (level < this.most()) {
                    BigDecimal price = this.cost(level);
                    look.gap().text("by-next", "%percent%", this.percent(level + 1)).price("look-price", currency, price).balance(currency, group, price);
                    look.click("by-click-list").text("by-click-upgrade");
                } else {
                    look.text("by-max").click("by-click-list");
                }
            } else {
                look.click("by-click-list");
            }
            menu.set(slot++, look.on(category.icon(), category.color() + "&l" + Look.text(this.plugin, player, category.name())), click -> {
                if (click.right()) {
                    this.upgrade(click.player(), category, () -> this.menu(click.player()));
                } else {
                    this.list(click.player(), category, 0);
                }
            });
        }
        menu.set(29, new Look(this.plugin, player).gap().text("by-put-lore").click("look-open").on(Material.HOPPER, this.plugin.lang().get(player, "by-put")), click -> this.window(click.player()));
        SellShop sell = this.plugin.extras().sell();
        List<Integer> all = IntStream.range(0, 36).boxed().toList();
        SellShop.Batch batch = sell.quote(player, player.getInventory(), all);
        Look every = new Look(this.plugin, player).gap().text("by-all-lore").gap().text("by-get", "%amount%", this.currency().format(batch.money()))
                .text("by-items", "%count%", String.valueOf(batch.count())).click(batch.count() > 0 ? "by-click-sell" : "by-empty-inventory");
        menu.set(31, every.on(batch.count() > 0 ? Material.EMERALD_BLOCK : Material.REDSTONE_BLOCK, this.plugin.lang().get(player, "by-all")), click -> {
            if (sell.allowed(click.player())) {
                this.done(click.player(), sell.sell(click.player(), click.player().getInventory(), all, item -> true, Integer.MAX_VALUE));
                this.menu(click.player());
            }
        });
        if (this.config.getBoolean("auto-sell.enabled", true)) {
            boolean may = this.mayAuto(player);
            boolean on = !this.auto.getOrDefault(uuid, Set.of()).isEmpty();
            Look look = new Look(this.plugin, player).gap().text("by-auto-lore").gap().text(on ? "by-auto-on" : "by-auto-off");
            if (!this.list("auto-sell.maps").isEmpty()) {
                look.text("by-auto-maps", "%maps%", this.maps(player));
            }
            look.click(may ? "look-open" : "by-auto-need");
            menu.set(33, look.on(may ? Material.REDSTONE_TORCH : Material.LEVER, this.plugin.lang().get(player, "by-auto")), click -> this.autoMenu(click.player()));
        }
        menu.set(40, this.income(player, new Look(this.plugin, player).gap()).on(Material.CLOCK, this.plugin.lang().get(player, "by-income")), null);
        menu.open(player);
    }

    private String maps(Player player) {
        return String.join(", ", this.list("auto-sell.maps").stream().map(map -> {
            String group = this.groupNamed(map);
            return group == null ? map : this.plugin.groupDisplayName(group, player);
        }).toList());
    }

    private void done(Player player, SellShop.Batch batch) {
        if (batch.count() > 0) {
            UsageStats.touch("Buyer");
            if (!this.plugin.extras().winScreen().money(player.getUniqueId(), "buyer", this.currency(), batch.money())) {
                this.send(player, "sell-done", "%count%", String.valueOf(batch.count()), "%amount%", this.currency().format(batch.money()));
            }
            if (batch.limited()) {
                this.send(player, "sell-limit", "%limit%", this.currency().format(this.plugin.extras().sell().day(player.getUniqueId())[1]));
            }
            CustomMenus.playSound(player, "ENTITY_EXPERIENCE_ORB_PICKUP");
        }
    }

    /** Товары категории с ценами: ЛКМ 1, ПКМ 16, Shift+ЛКМ 64, Shift+ПКМ всё. / A category's goods: left 1, right 16, Shift+left 64, Shift+right all. */
    private void list(Player player, Category category, int page) {
        SellShop sell = this.plugin.extras().sell();
        String group = this.group(player.getUniqueId());
        Map<Material, Integer> have = new HashMap<>();
        for (int slot = 0; slot < 36; slot++) {
            ItemStack item = player.getInventory().getItem(slot);
            if (sell.sellable(item, group)) {
                have.merge(item.getType(), item.getAmount(), Integer::sum);
            }
        }
        List<Material> goods = new ArrayList<>();
        for (Material material : Material.values()) {
            if (!material.name().startsWith("LEGACY_") && material.isItem() && material != Material.AIR && sell.price(material, group) != null && this.category(material) == category) {
                goods.add(material);
            }
        }
        // сначала то, что у игрока с собой, потом дорогие / what the player carries first, then the expensive ones
        goods.sort(java.util.Comparator.<Material>comparingInt(material -> have.containsKey(material) ? 0 : 1)
                .thenComparing(material -> sell.current(material, group), java.util.Comparator.reverseOrder()));
        int pages = Math.max(1, (goods.size() + CELLS - 1) / CELLS);
        int shown = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, Menu.fit("§8" + Text.strip(this.plugin.lang().get(player, "by-title")) + " » " + Text.strip(Look.text(this.plugin, player, category.name()))));
        Currency currency = this.currency();
        int slot = 0;
        for (Material material : goods.subList(shown * CELLS, Math.min(goods.size(), (shown + 1) * CELLS))) {
            BigDecimal price = sell.current(material, group).multiply(BigDecimal.valueOf(this.factor(player.getUniqueId(), group, material) * sell.bonus(player.getUniqueId(), group)));
            Look look = new Look(this.plugin, player).gap().price("look-sell-price", currency, currency.scale(price))
                    .text("by-stack", "%count%", String.valueOf(material.getMaxStackSize()), "%price%", currency.format(currency.scale(price.multiply(BigDecimal.valueOf(material.getMaxStackSize())))))
                    .text("by-have", "%count%", String.valueOf(have.getOrDefault(material, 0)));
            if (have.containsKey(material)) {
                look.click("by-clicks");
            }
            ItemStack icon = look.on(material, null);
            Look.tint(icon, "gold");
            menu.set(slot++, have.containsKey(material) ? Menu.glow(icon) : icon, click -> {
                if (!sell.allowed(click.player())) {
                    return;
                }
                int most = click.shift() ? click.right() ? Integer.MAX_VALUE : 64 : click.right() ? 16 : 1;
                this.done(click.player(), sell.sell(click.player(), click.player().getInventory(), IntStream.range(0, 36).boxed().toList(), item -> item.getType() == material, most));
                this.list(click.player(), category, shown);
            });
        }
        menu.set(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.menu(click.player()));
        Paging.buttons(this.plugin, player, menu, shown, pages, next -> this.list(player, category, next));
        int level = this.level(player.getUniqueId(), group, category);
        if (this.upgrades()) {
            Look look = new Look(this.plugin, player).gap().text("by-level", "%level%", String.valueOf(level), "%max%", String.valueOf(this.most())).text("by-bonus", "%percent%", this.percent(level));
            if (level < this.most()) {
                look.gap().text("by-next", "%percent%", this.percent(level + 1)).price("look-price", this.currencyOf(), this.cost(level)).balance(this.currencyOf(), group, this.cost(level)).click("by-click-up");
            } else {
                look.text("by-max");
            }
            menu.set(53, look.on(Material.EXPERIENCE_BOTTLE, this.plugin.lang().get(player, "by-upgrade")), level >= this.most() ? null
                    : click -> this.upgrade(click.player(), category, () -> this.list(click.player(), category, shown)));
        }
        menu.open(player);
    }

    // ------------------------------------------------------------------ the "put items here" window

    private void window(Player player) {
        Window before = this.open.remove(player.getUniqueId());
        if (before != null) {
            this.giveBack(player, before);
        }
        Window window = new Window();
        window.inventory = Bukkit.createInventory(window, 54, Menu.fit(this.plugin.lang().get(player, "by-window")));
        for (int slot = CELLS; slot < 54; slot++) {
            window.inventory.setItem(slot, Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of()));
        }
        window.inventory.setItem(CLOSE, new Look(this.plugin, player).gap().text("by-close-lore").on(Material.RED_STAINED_GLASS_PANE, this.plugin.lang().get(player, "by-close")));
        this.refresh(player, window);
        player.openInventory(window.inventory);
        if (window(player.getOpenInventory().getTopInventory()) == window) {
            this.open.put(player.getUniqueId(), window); // после открытия: прошлое окно уже закрылось / after opening: the previous window has closed
        }
    }

    private static final List<Integer> SLOTS = IntStream.range(0, CELLS).boxed().toList();

    /** Инвентарь без брони. / The inventory without armour. */
    private static final List<Integer> BAG = IntStream.range(0, 36).boxed().toList();

    private void refresh(Player player, Window window) {
        SellShop.Batch batch = this.plugin.extras().sell().quote(player, window.inventory, SLOTS);
        boolean any = batch.count() > 0;
        Look look = new Look(this.plugin, player).gap();
        if (any) {
            look.text("by-get", "%amount%", this.currency().format(batch.money())).text("by-items", "%count%", String.valueOf(batch.count()));
        } else {
            look.text("by-put-here");
        }
        if (batch.refused() > 0) {
            look.text(batch.limited() ? "by-refused-limit" : "by-refused", "%count%", String.valueOf(batch.refused()));
        }
        look.click(any ? "by-click-sell" : "by-nothing");
        window.inventory.setItem(SELL, look.on(any ? Material.LIME_STAINED_GLASS_PANE : Material.RED_STAINED_GLASS_PANE, this.plugin.lang().get(player, "by-all")));
        SellShop.Batch own = this.plugin.extras().sell().quote(player, player.getInventory(), BAG);
        Look every = new Look(this.plugin, player).gap().text("by-all-lore").gap().text("by-get", "%amount%", this.currency().format(own.money()))
                .text("by-items", "%count%", String.valueOf(own.count())).click(own.count() > 0 ? "by-click-sell" : "by-empty-inventory");
        window.inventory.setItem(INVENTORY, every.on(own.count() > 0 ? Material.EMERALD_BLOCK : Material.REDSTONE_BLOCK, this.plugin.lang().get(player, "by-inventory")));
        window.inventory.setItem(INFO, this.income(player, new Look(this.plugin, player).gap()).on(Material.CLOCK, this.plugin.lang().get(player, "by-income")));
    }

    private static Window window(Inventory inventory) {
        return inventory != null && inventory.getHolder() instanceof Window window ? window : null;
    }

    /** Пересчитать сумму после того, как вещь легла. / Recount after the item has landed. */
    private void later(Player player, Window window) {
        if (window.queued) {
            return;
        }
        window.queued = true;
        this.plugin.tasks().playerLater(player, () -> {
            window.queued = false;
            if (!window.closed && player.isOnline()) {
                this.refresh(player, window);
            }
        }, 1L);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onClick(InventoryClickEvent event) {
        Window window = window(event.getView().getTopInventory());
        if (window == null) {
            return;
        }
        Player player = (Player) event.getWhoClicked();
        if (window.closed) {
            event.setCancelled(true);
            return;
        }
        int raw = event.getRawSlot();
        if (raw >= CELLS && raw < 54) {
            event.setCancelled(true);
            if (raw == CLOSE) {
                this.plugin.tasks().player(player, player::closeInventory);
            } else if (raw == SELL && (event.isLeftClick() || event.isRightClick())) {
                this.press(player, window.inventory, SLOTS, window);
            } else if (raw == INVENTORY && (event.isLeftClick() || event.isRightClick())) {
                this.press(player, player.getInventory(), BAG, window); // 1.5.4: всё из инвентаря, вещи в окне остаются / the whole inventory, the window keeps its items
            }
            return;
        }
        if (event.getAction() == InventoryAction.COLLECT_TO_CURSOR) {
            event.setCancelled(true); // двойной клик собрал бы и кнопки / a double click could collect the buttons
            return;
        }
        this.later(player, window);
    }

    private void press(Player player, Inventory from, List<Integer> slots, Window window) {
        SellShop sell = this.plugin.extras().sell();
        if (!sell.allowed(player)) {
            return;
        }
        SellShop.Batch batch = sell.quote(player, from, slots);
        if (batch.count() == 0) {
            CustomMenus.playSound(player, "ENTITY_VILLAGER_NO");
            this.refresh(player, window);
            return;
        }
        this.done(player, sell.sell(player, from, slots, item -> true, Integer.MAX_VALUE));
        if (this.config.getBoolean("close-after-sale", false)) {
            this.plugin.tasks().player(player, player::closeInventory);
        } else {
            this.refresh(player, window);
        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onDrag(InventoryDragEvent event) {
        Window window = window(event.getView().getTopInventory());
        if (window == null) {
            return;
        }
        if (window.closed || event.getRawSlots().stream().anyMatch(slot -> slot >= CELLS && slot < 54)) {
            event.setCancelled(true);
            return;
        }
        this.later((Player) event.getWhoClicked(), window);
    }

    /** Вещи карты остаются на карте: окно закрывается до телепорта. / The map's items stay on the map: the window closes before a teleport. */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onTeleport(PlayerTeleportEvent event) {
        if (this.open.containsKey(event.getPlayer().getUniqueId()) && event.getTo() != null && event.getFrom().getWorld() != event.getTo().getWorld()) {
            event.getPlayer().closeInventory();
        }
    }

    /** Забрать непроданное из окна; второй раз — пусто. / Take the unsold items out; the second call gives nothing. */
    private List<ItemStack> takeBack(Window window) {
        List<ItemStack> out = new ArrayList<>();
        if (!window.closed) {
            window.closed = true;
            for (int slot = 0; slot < CELLS; slot++) {
                ItemStack item = window.inventory.getItem(slot);
                if (item != null && item.getType() != Material.AIR) {
                    out.add(item.clone());
                    window.inventory.setItem(slot, null);
                }
            }
        }
        return out;
    }

    private void giveBack(Player player, Window window) {
        List<ItemStack> items = this.takeBack(window);
        if (items.isEmpty()) {
            return;
        }
        if (player.isDead()) {
            items.forEach(item -> player.getWorld().dropItemNaturally(player.getLocation(), item));
            return;
        }
        for (ItemStack rest : player.getInventory().addItem(items.toArray(new ItemStack[0])).values()) {
            player.getWorld().dropItemNaturally(player.getLocation(), rest);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onClose(InventoryCloseEvent event) {
        Window window = window(event.getInventory());
        if (window != null) {
            this.open.remove(event.getPlayer().getUniqueId(), window);
            this.giveBack((Player) event.getPlayer(), window);
        }
    }

    /** Умер с открытым окном: вещи падают вместе с остальными. / Died with the window open: the items drop with the rest. */
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDeath(PlayerDeathEvent event) {
        Window window = this.open.remove(event.getEntity().getUniqueId());
        if (window == null) {
            return;
        }
        List<ItemStack> items = this.takeBack(window);
        if (event.getKeepInventory()) {
            event.getEntity().getInventory().addItem(items.toArray(new ItemStack[0])).values().forEach(event.getDrops()::add);
        } else {
            event.getDrops().addAll(items);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        Window window = this.open.remove(uuid);
        if (window != null) {
            this.giveBack(event.getPlayer(), window);
        }
        this.auto.remove(uuid);
        this.levels.keySet().removeIf(key -> key.startsWith(uuid.toString()));
    }

    void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
        }
        this.open.forEach((uuid, window) -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                this.giveBack(player, window); // сервер останавливается: вещи — обратно, до сохранения игроков / the server stops: items go back before players are saved
                try {
                    player.closeInventory();
                } catch (Throwable folia) {
                    // Folia при остановке не даёт закрыть окно — вещи уже возвращены / Folia may refuse on shutdown — the items are already back
                }
            }
        });
        this.open.clear();
    }

    // ------------------------------------------------------------------ auto-sell

    private boolean mayAuto(Player player) {
        return this.plugin.extras().ranks().has(player, "auto-sell");
    }

    @Override
    protected void forget(UUID uuid) {
        this.levels.keySet().removeIf(key -> key.startsWith(uuid.toString()));
        this.plugin.tasks().async(() -> this.load(uuid));
    }

    private void load(UUID uuid) {
        String raw = this.data(uuid, "buyer_auto");
        Set<String> set = ConcurrentHashMap.newKeySet();
        if (raw != null && !raw.isBlank()) {
            set.addAll(List.of(raw.split(",")));
        }
        this.auto.put(uuid, set);
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().async(() -> this.load(player.getUniqueId()));
    }

    @Override
    public void minute() {
        if (this.config.getString("upgrades.owner", "player").equalsIgnoreCase("clan")) {
            // соклановец мог прокачать на другом сервере / a clanmate may have upgraded on another server
            this.levels.keySet().stream().filter(key -> key.startsWith("clan:") && !this.upgrading.contains(key)).toList().forEach(key -> this.levels.put(key, this.read(key)));
        }
    }

    private void autoMenu(Player player) {
        Menu menu = new Menu(3, this.plugin.lang().get(player, "by-auto-title"));
        UUID uuid = player.getUniqueId();
        Set<String> mine = this.auto.getOrDefault(uuid, Set.of());
        int slot = 10;
        for (Category category : this.categories.values()) {
            if (!category.auto() || slot > 16) {
                continue;
            }
            boolean on = mine.contains(category.id());
            Look look = new Look(this.plugin, player).gap().text(on ? "by-auto-on" : "by-auto-off").click(on ? "by-auto-turn-off" : "by-auto-turn-on");
            ItemStack icon = look.on(category.icon(), category.color() + "&l" + Look.text(this.plugin, player, category.name()));
            menu.set(slot++, on ? Menu.glow(icon) : icon, click -> {
                if (!this.mayAuto(click.player())) {
                    this.send(click.player(), "by-auto-no-rank");
                    return;
                }
                Set<String> set = this.auto.get(uuid);
                if (set == null) {
                    return;
                }
                if (!set.remove(category.id())) {
                    set.add(category.id());
                }
                String value = String.join(",", set);
                this.plugin.tasks().async(() -> this.data(uuid, "buyer_auto", value));
                CustomMenus.playSound(click.player(), "UI_BUTTON_CLICK");
                this.autoMenu(click.player());
            });
        }
        menu.set(18, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.menu(click.player()));
        Look help = new Look(this.plugin, player).gap().text("by-auto-help", "%seconds%", String.valueOf(Math.max(3, this.config.getLong("auto-sell.every-seconds", 15))));
        if (!this.list("auto-sell.maps").isEmpty()) {
            help.gap().text("by-auto-maps", "%maps%", this.maps(player));
        }
        menu.set(22, help.on(Material.BOOK, this.plugin.lang().get(player, "by-auto")), null);
        menu.open(player);
    }

    private void autoSell() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            Set<String> mine = this.auto.get(player.getUniqueId());
            if (mine != null && !mine.isEmpty()) {
                this.plugin.tasks().player(player, () -> this.autoSell(player, mine));
            }
        }
    }

    private void autoSell(Player player, Set<String> mine) {
        SellShop sell = this.plugin.extras().sell();
        if (!player.isOnline() || player.isDead() || !this.ready() || player.getGameMode() != org.bukkit.GameMode.SURVIVAL || !this.mayAuto(player) || !this.here(player, this.list("auto-sell.maps"))
                || this.open.containsKey(player.getUniqueId())) {
            return;
        }
        BigDecimal[] day = sell.day(player.getUniqueId());
        if (day[1].signum() > 0 && day[0].compareTo(day[1]) >= 0) {
            return;
        }
        String group = this.group(player.getUniqueId());
        // панель быстрого доступа не трогаем: там инструменты и блоки, которыми строят / the hotbar is left alone: tools and building blocks live there
        List<Integer> slots = IntStream.range(this.config.getBoolean("auto-sell.hotbar", false) ? 0 : 9, 36).filter(slot -> {
            ItemStack item = player.getInventory().getItem(slot);
            return item != null && mine.contains(this.category(item.getType()).id()) && sell.sellable(item, group);
        }).boxed().toList();
        if (slots.isEmpty() || this.plugin.noIncome(this.currency(), this.currency().storageGroup(group)) || this.blocked(player)) {
            return;
        }
        SellShop.Batch batch = sell.sell(player, player.getInventory(), slots, item -> true, Integer.MAX_VALUE);
        if (batch.count() > 0) {
            UsageStats.touch("Buyer");
            UsageStats.touch("Auto-sell");
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(this.plugin.lang().get(player, "by-auto-sold",
                    "%count%", String.valueOf(batch.count()), "%amount%", this.currency().format(batch.money()))));
        }
    }

    // ------------------------------------------------------------------ commands, placeholders

    /** 1.5.6: название категории для кнопок-голограмм; null — такой нет. / A category's name for button holograms; null — no such one. */
    /** 1.5.8: значок категории; null — нет такой. / A category's icon; null — no such one. */
    Material iconOf(String id) {
        Category category = this.categories.get(id.toLowerCase(Locale.ROOT));
        return category == null ? null : category.icon();
    }

    String titleOf(String id) {
        return switch (id.toLowerCase(Locale.ROOT)) {
            case "put" -> "{t:by-put}";
            case "auto" -> "{t:by-auto}";
            default -> {
                Category category = this.categories.get(id.toLowerCase(Locale.ROOT));
                yield category == null ? null : category.name();
            }
        };
    }

    List<String> targets() {
        Set<String> out = new LinkedHashSet<>(List.of("put", "auto"));
        out.addAll(this.categories.keySet());
        return new ArrayList<>(out);
    }

    /** buyer_today, buyer_limit, buyer_level_<категория>, buyer_auto. / buyer_today, buyer_limit, buyer_level_<category>, buyer_auto. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !params.startsWith("buyer_")) {
            return null;
        }
        UUID uuid = player.getUniqueId();
        if (params.startsWith("buyer_level_")) {
            Category category = this.categories.get(params.substring("buyer_level_".length()));
            return category == null ? "" : String.valueOf(this.level(uuid, this.group(uuid), category));
        }
        return switch (unstyled(params)) {
            case "buyer_today" -> style(this.currency(), this.plugin.extras().sell().day(uuid)[0], params);
            case "buyer_limit" -> style(this.currency(), this.plugin.extras().sell().day(uuid)[1], params);
            case "buyer_auto" -> this.plugin.lang().get(player.getPlayer(), this.auto.getOrDefault(uuid, Set.of()).isEmpty() ? "by-word-off" : "by-word-on");
            default -> null;
        };
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("buyer"), this.commandAliases(List.of()), "ibeconomy.buyer") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                Buyer.this.open(player, args.length == 0 ? "" : args[0]);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? filter(Buyer.this.targets(), args[0]) : List.of();
            }
        });
    }
}

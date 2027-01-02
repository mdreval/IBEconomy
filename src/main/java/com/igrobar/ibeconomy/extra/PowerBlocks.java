package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.Furnace;
import org.bukkit.block.TileState;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Directional;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BrewingStartEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.inventory.BrewingStandFuelEvent;
import org.bukkit.event.inventory.FurnaceBurnEvent;
import org.bukkit.event.inventory.FurnaceSmeltEvent;
import org.bukkit.event.inventory.FurnaceStartSmeltEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.6.2: прокачанные блоки (game/power-blocks.yml): быстрые, удачливые и экономные печки и зельеварки, вечная наковальня и прогрузчик чанков. Какой это блок, записано
 * в нём самом, поэтому он остаётся собой после перезапуска и выпадает с теми же свойствами.
 * 1.6.2: upgraded blocks (game/power-blocks.yml): fast, lucky and thrifty furnaces and brewing stands, an everlasting anvil and a chunk loader. What a block is, is
 * written in the block itself, so it stays what it is after a restart and drops with the same properties.
 */
final class PowerBlocks extends Feature implements Listener {
    private static final String FILE = "power-blocks.yml";
    private static final String DATA = "chunk-loaders.yml";
    private static final int MOST_BURN = Short.MAX_VALUE;
    private static final Set<Material> KINDS = Set.of(Material.FURNACE, Material.BLAST_FURNACE, Material.SMOKER, Material.BREWING_STAND, Material.ANVIL, Material.BEACON);

    /** Прогрузчик: чей и до какого времени работает. / A loader: whose and until when it works. */
    private static final class Loader {
        final String world;
        final int x;
        final int y;
        final int z;
        final UUID owner;
        final int radius;
        volatile long until;
        volatile boolean warned;

        Loader(String world, int x, int y, int z, UUID owner, int radius, long until) {
            this.world = world;
            this.x = x;
            this.y = y;
            this.z = z;
            this.owner = owner;
            this.radius = radius;
            this.until = until;
        }

        String id() {
            return this.world + ";" + this.x + ";" + this.y + ";" + this.z;
        }

        boolean works() {
            return this.until > System.currentTimeMillis();
        }
    }

    private final Map<String, Loader> loaders = new ConcurrentHashMap<>();
    /** Чанки, которые мы сейчас держим: "мир;x;z". / The chunks we hold now: "world;x;z". */
    private final Set<String> held = new LinkedHashSet<>();
    private boolean read;
    private com.igrobar.ibeconomy.platform.Tasks.Handle timer;

    PowerBlocks(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "power-blocks";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    private NamespacedKey key() {
        return new NamespacedKey(this.plugin, "power_block");
    }

    private NamespacedKey restKey() {
        return new NamespacedKey(this.plugin, "power_burn");
    }

    private NamespacedKey anvilsKey() {
        return new NamespacedKey(this.plugin, "power_anvils");
    }

    @Override
    protected void reloaded() {
        if (!this.read) {
            this.read = true;
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.plugin.file(DATA));
            ConfigurationSection all = yaml.getConfigurationSection("loaders");
            for (String id : all == null ? Set.<String>of() : all.getKeys(false)) {
                ConfigurationSection one = all.getConfigurationSection(id);
                try {
                    Loader loader = new Loader(one.getString("world"), one.getInt("x"), one.getInt("y"), one.getInt("z"), UUID.fromString(one.getString("owner", "")), one.getInt("radius", 4), one.getLong("until"));
                    this.loaders.put(loader.id(), loader);
                } catch (RuntimeException broken) {
                    this.plugin.getLogger().warning(DATA + ": " + id);
                }
            }
        }
        if (this.timer == null) {
            this.timer = this.plugin.tasks().globalTimer(this::hold, 40L, 5L);
        }
    }

    void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
    }

    private void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        int number = 0;
        for (Loader loader : this.loaders.values()) {
            String at = "loaders." + ++number + ".";
            yaml.set(at + "world", loader.world);
            yaml.set(at + "x", loader.x);
            yaml.set(at + "y", loader.y);
            yaml.set(at + "z", loader.z);
            yaml.set(at + "owner", loader.owner.toString());
            yaml.set(at + "radius", loader.radius);
            yaml.set(at + "until", loader.until);
        }
        java.io.File file = this.plugin.file(DATA);
        file.getParentFile().mkdirs();
        DataFile.save(this.plugin, file, yaml.saveToString());
    }

    // ------------------------------------------------------------------ items

    List<String> ids() {
        ConfigurationSection blocks = this.config.getConfigurationSection("blocks");
        return blocks == null || !this.enabled ? List.of() : new ArrayList<>(blocks.getKeys(false));
    }

    private ConfigurationSection cfg(String id) {
        return id == null ? null : this.config.getConfigurationSection("blocks." + id);
    }

    ItemStack create(String id) {
        ConfigurationSection cfg = this.enabled ? this.cfg(id) : null;
        Material material = cfg == null ? null : Material.matchMaterial(cfg.getString("item", ""));
        if (material == null || !KINDS.contains(material)) {
            return null;
        }
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return null;
        }
        CommandSender console = Bukkit.getConsoleSender();
        meta.setDisplayName(Look.text(this.plugin, console, cfg.getString("name", id)));
        List<String> lore = new ArrayList<>();
        for (String line : cfg.getStringList("lore")) {
            String text = Look.text(this.plugin, console, line).replace("%speed%", whole(cfg.getDouble("speed", 1))).replace("%luck%", String.valueOf(cfg.getInt("luck", 1)))
                    .replace("%fuel%", whole(cfg.getDouble("fuel", 1))).replace("%radius%", String.valueOf(cfg.getInt("radius", 4))).replace("%hours%", String.valueOf(cfg.getInt("hours", 24)))
                    .replace("%ore%", "32").replace("%ingots%", String.valueOf(32 * Math.max(1, cfg.getInt("luck", 1))));
            lore.addAll(List.of(text.split("\n")));
        }
        meta.setLore(lore);
        if (cfg.getBoolean("glow", false)) {
            try {
                meta.setEnchantmentGlintOverride(true);
            } catch (RuntimeException | LinkageError old) {
                // без блеска / no glint
            }
        }
        meta.getPersistentDataContainer().set(this.key(), PersistentDataType.STRING, id);
        item.setItemMeta(meta);
        return item;
    }

    private static String whole(double value) {
        return value == Math.rint(value) ? String.valueOf((long) value) : String.valueOf(value);
    }

    private String of(ItemStack item) {
        return item == null || !KINDS.contains(item.getType()) || !item.hasItemMeta() ? null : item.getItemMeta().getPersistentDataContainer().get(this.key(), PersistentDataType.STRING);
    }

    private String of(BlockState state) {
        return state instanceof TileState tile ? tile.getPersistentDataContainer().get(this.key(), PersistentDataType.STRING) : null;
    }

    /** Что это за блок; обычный — null. / Which block it is; an ordinary one — null. */
    private String of(Block block) {
        Material type = block.getType();
        if (type == Material.ANVIL || type == Material.CHIPPED_ANVIL || type == Material.DAMAGED_ANVIL) {
            return this.anvils(block).get(spot(block));
        }
        return KINDS.contains(type) ? this.of(block.getState()) : null;
    }

    private ConfigurationSection power(Block block) {
        return this.enabled ? this.cfg(this.of(block)) : null;
    }

    // ------------------------------------------------------------------ anvils: an anvil has no memory of its own, the chunk remembers

    private static String spot(Block block) {
        return (block.getX() & 15) + "," + block.getY() + "," + (block.getZ() & 15);
    }

    private Map<String, String> anvils(Block block) {
        Map<String, String> out = new java.util.LinkedHashMap<>();
        PersistentDataContainer memory = block.getChunk().getPersistentDataContainer();
        String text = memory == null ? null : memory.get(this.anvilsKey(), PersistentDataType.STRING);
        for (String one : text == null || text.isEmpty() ? new String[0] : text.split(";")) {
            int at = one.indexOf('=');
            if (at > 0) {
                out.put(one.substring(0, at), one.substring(at + 1));
            }
        }
        return out;
    }

    private void anvil(Block block, String id) {
        Map<String, String> all = this.anvils(block);
        if (id == null ? all.remove(spot(block)) == null : id.equals(all.put(spot(block), id))) {
            return;
        }
        PersistentDataContainer memory = block.getChunk().getPersistentDataContainer();
        if (all.isEmpty()) {
            memory.remove(this.anvilsKey());
        } else {
            memory.set(this.anvilsKey(), PersistentDataType.STRING, String.join(";", all.entrySet().stream().map(one -> one.getKey() + "=" + one.getValue()).toList()));
        }
    }

    private static boolean anvil(Material type) {
        return type == Material.ANVIL || type == Material.CHIPPED_ANVIL || type == Material.DAMAGED_ANVIL;
    }

    /** После использования наковальня снова целая. / After each use the anvil is whole again. */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onAnvil(InventoryClickEvent event) {
        if (!this.enabled || event.getRawSlot() != 2 || !(event.getView().getTopInventory() instanceof AnvilInventory anvil) || anvil.getLocation() == null) {
            return;
        }
        Block block = anvil.getLocation().getBlock();
        ConfigurationSection cfg = this.power(block);
        if (cfg == null || !cfg.getBoolean("unbreakable", false)) {
            return;
        }
        BlockData before = block.getBlockData();
        String id = this.of(block);
        this.plugin.tasks().locationLater(block.getLocation(), () -> {
            if (block.getType() == Material.ANVIL || !anvil(block.getType()) && !block.getType().isAir()) {
                return;
            }
            BlockData whole = Material.ANVIL.createBlockData();
            if (whole instanceof Directional next && before instanceof Directional old) {
                next.setFacing(old.getFacing());
            }
            block.setBlockData(whole, false);
            this.anvil(block, id);
        }, 1);
    }

    /** Вечная наковальня не падает: упав, она могла бы сломаться. / The everlasting anvil doesn't fall: it could break by falling. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onFall(EntityChangeBlockEvent event) {
        if (anvil(event.getBlock().getType()) && this.power(event.getBlock()) != null) {
            event.setCancelled(true);
        }
    }

    // ------------------------------------------------------------------ placing and breaking

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlaceFirst(BlockPlaceEvent event) {
        ConfigurationSection cfg = this.cfg(this.of(event.getItemInHand()));
        if (cfg == null) {
            return;
        }
        Player player = event.getPlayer();
        if (!this.enabled || this.onMap(this.list("disabled-maps"), this.plugin.service().groupOfWorld(event.getBlock().getWorld().getName()))) {
            event.setCancelled(true);
            this.send(player, "pb-not-here");
            return;
        }
        if (event.getItemInHand().getType() != Material.BEACON || player.hasPermission("ibeconomy.admin")) {
            return;
        }
        int mine = this.config.getInt("loaders.per-player", 2);
        int all = this.config.getInt("loaders.per-server", 20);
        if (mine > 0 && this.loaders.values().stream().filter(one -> one.owner.equals(player.getUniqueId())).count() >= mine) {
            event.setCancelled(true);
            this.send(player, "pb-loader-mine", "%count%", String.valueOf(mine));
        } else if (all > 0 && this.loaders.values().stream().filter(Loader::works).count() >= all) {
            event.setCancelled(true);
            this.send(player, "pb-loader-all", "%count%", String.valueOf(all));
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        Block block = event.getBlockPlaced();
        String id = this.of(event.getItemInHand());
        ConfigurationSection cfg = this.cfg(id);
        if (cfg == null || !this.enabled) {
            if (anvil(block.getType())) {
                this.anvil(block, null); // обычная на месте прежней / an ordinary one where the special one was
            }
            return;
        }
        UsageStats.touch("power blocks");
        if (anvil(block.getType())) {
            this.anvil(block, id);
            return;
        }
        if (block.getState() instanceof TileState tile) {
            tile.getPersistentDataContainer().set(this.key(), PersistentDataType.STRING, id);
            tile.update();
        }
        if (block.getType() == Material.BEACON) {
            int hours = Math.max(1, cfg.getInt("hours", 24));
            Loader loader = new Loader(block.getWorld().getName(), block.getX(), block.getY(), block.getZ(), event.getPlayer().getUniqueId(), Math.max(0, Math.min(8, cfg.getInt("radius", 4))),
                    System.currentTimeMillis() + hours * 3_600_000L);
            this.loaders.put(loader.id(), loader);
            this.save();
            this.send(event.getPlayer(), "pb-loader-placed", "%hours%", String.valueOf(hours), "%radius%", String.valueOf(loader.radius));
        }
    }

    /** Выпадает со своими свойствами. / It drops with its own properties. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDrop(BlockDropItemEvent event) {
        BlockState state = event.getBlockState();
        String id = anvil(state.getType()) ? this.anvils(event.getBlock()).get(spot(event.getBlock())) : this.of(state);
        ItemStack own = id == null ? null : this.create(id);
        if (own == null) {
            return;
        }
        for (Item item : event.getItems()) {
            ItemStack stack = item.getItemStack();
            if (stack.getType() == state.getType() || anvil(stack.getType()) && anvil(state.getType())) {
                item.setItemStack(own);
                break;
            }
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        if (anvil(block.getType())) {
            this.plugin.tasks().locationLater(block.getLocation(), () -> {
                if (!anvil(block.getType())) {
                    this.anvil(block, null);
                }
            }, 1);
        } else if (block.getType() == Material.BEACON) {
            this.forget(block);
        }
    }

    private void forget(Block block) {
        if (this.loaders.remove(block.getWorld().getName() + ";" + block.getX() + ";" + block.getY() + ";" + block.getZ()) != null) {
            this.save();
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onExplode(EntityExplodeEvent event) {
        this.blown(event.blockList());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onExplode(BlockExplodeEvent event) {
        this.blown(event.blockList());
    }

    /** Взрыв выбивает такой блок целым, со всем, что внутри. / An explosion knocks such a block out whole, with everything inside. */
    private void blown(List<Block> blocks) {
        for (Block block : List.copyOf(blocks)) {
            String id = KINDS.contains(block.getType()) || anvil(block.getType()) ? this.of(block) : null;
            ItemStack own = id == null ? null : this.create(id);
            if (own == null) {
                continue;
            }
            blocks.remove(block);
            Location at = block.getLocation().add(0.5, 0.5, 0.5);
            List<ItemStack> drops = new ArrayList<>(List.of(own));
            if (block.getState() instanceof InventoryHolder holder) {
                for (ItemStack inside : holder.getInventory().getContents()) {
                    if (inside != null && !inside.getType().isAir()) {
                        drops.add(inside.clone());
                    }
                }
                holder.getInventory().clear();
            }
            if (anvil(block.getType())) {
                this.anvil(block, null);
            }
            this.forget(block);
            block.setType(Material.AIR);
            drops.forEach(drop -> block.getWorld().dropItemNaturally(at, drop));
        }
    }

    // ------------------------------------------------------------------ furnaces and brewing stands

    @EventHandler(priority = EventPriority.HIGH)
    public void onSmeltStart(FurnaceStartSmeltEvent event) {
        ConfigurationSection cfg = this.power(event.getBlock());
        double speed = cfg == null ? 1 : cfg.getDouble("speed", 1);
        if (speed > 1) {
            event.setTotalCookTime(Math.max(1, (int) Math.round(event.getTotalCookTime() / speed)));
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBurn(FurnaceBurnEvent event) {
        ConfigurationSection cfg = this.power(event.getBlock());
        double fuel = cfg == null ? 1 : cfg.getDouble("fuel", 1);
        if (fuel <= 1 || event.getBurnTime() <= 0) {
            return;
        }
        long time = Math.round(event.getBurnTime() * fuel);
        event.setBurnTime((int) Math.min(MOST_BURN, time));
        if (time > MOST_BURN) { // ведро лавы ×3 игра за раз не вмещает: остаток добавится по ходу плавки / a lava bucket ×3 doesn't fit at once: the rest is added while smelting
            int rest = (int) (time - MOST_BURN);
            this.plugin.tasks().locationLater(event.getBlock().getLocation(), () -> this.rest(event.getBlock(), rest), 1);
        }
    }

    private void rest(Block block, int rest) {
        if (block.getState() instanceof Furnace furnace) {
            furnace.getPersistentDataContainer().set(this.restKey(), PersistentDataType.INTEGER, rest);
            furnace.update();
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onSmelt(FurnaceSmeltEvent event) {
        Block block = event.getBlock();
        ConfigurationSection cfg = this.power(block);
        if (cfg == null || !(block.getState() instanceof Furnace furnace)) {
            return;
        }
        int luck = cfg.getInt("luck", 1);
        if (luck > 1 && this.list("no-luck").stream().noneMatch(name -> event.getSource().getType().name().equalsIgnoreCase(name.trim()))) {
            ItemStack result = event.getResult().clone();
            ItemStack ready = furnace.getInventory().getResult();
            int room = result.getMaxStackSize() - (ready == null || ready.getType().isAir() ? 0 : ready.getAmount());
            result.setAmount(Math.max(event.getResult().getAmount(), Math.min(room, event.getResult().getAmount() * luck)));
            event.setResult(result);
        }
        if (furnace.getPersistentDataContainer().has(this.restKey(), PersistentDataType.INTEGER)) {
            this.plugin.tasks().locationLater(block.getLocation(), () -> this.refill(block), 1);
        }
    }

    private void refill(Block block) {
        if (!(block.getState() instanceof Furnace furnace)) {
            return;
        }
        PersistentDataContainer memory = furnace.getPersistentDataContainer();
        Integer rest = memory.get(this.restKey(), PersistentDataType.INTEGER);
        int now = furnace.getBurnTime();
        if (rest == null || now <= 0 || now > MOST_BURN / 2) {
            return;
        }
        int add = Math.min(rest, MOST_BURN - now);
        furnace.setBurnTime((short) (now + add));
        if (rest > add) {
            memory.set(this.restKey(), PersistentDataType.INTEGER, rest - add);
        } else {
            memory.remove(this.restKey());
        }
        furnace.update();
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onBrewStart(BrewingStartEvent event) {
        ConfigurationSection cfg = this.power(event.getBlock());
        double speed = cfg == null ? 1 : cfg.getDouble("speed", 1);
        if (speed > 1) {
            int time = Math.max(1, (int) Math.round(event.getTotalBrewTime() / speed));
            try {
                event.setBrewingTime(time);
            } catch (LinkageError spigot) {
                event.setTotalBrewTime(time);
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBrewFuel(BrewingStandFuelEvent event) {
        ConfigurationSection cfg = this.power(event.getBlock());
        double fuel = cfg == null ? 1 : cfg.getDouble("fuel", 1);
        if (fuel > 1) {
            event.setFuelPower((int) Math.min(120, Math.round(event.getFuelPower() * fuel)));
        }
    }

    // ------------------------------------------------------------------ the chunk loader

    /** Клик продлевает работу. / A click prolongs its work. */
    @EventHandler(priority = EventPriority.HIGH)
    public void onClick(PlayerInteractEvent event) {
        Block block = event.getClickedBlock();
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK || block == null || block.getType() != Material.BEACON || event.getHand() != EquipmentSlot.HAND && event.getHand() != EquipmentSlot.OFF_HAND) {
            return;
        }
        ConfigurationSection cfg = this.cfg(this.of(block));
        if (cfg == null || event.getPlayer().isSneaking() && event.getItem() != null) {
            return;
        }
        boolean allowed = event.useInteractedBlock() != Event.Result.DENY;
        event.setCancelled(true); // окно маяка не нужно / no beacon window
        if (!allowed || event.getHand() != EquipmentSlot.HAND) {
            return; // приват не пускает / a claim doesn't let him
        }
        if (!this.enabled) {
            this.send(event.getPlayer(), "feature-disabled");
            return;
        }
        int hours = Math.max(1, cfg.getInt("hours", 24));
        String id = block.getWorld().getName() + ";" + block.getX() + ";" + block.getY() + ";" + block.getZ();
        Loader old = this.loaders.get(id);
        Loader loader = new Loader(block.getWorld().getName(), block.getX(), block.getY(), block.getZ(), old == null ? event.getPlayer().getUniqueId() : old.owner, Math.max(0, Math.min(8, cfg.getInt("radius", 4))),
                System.currentTimeMillis() + hours * 3_600_000L);
        this.loaders.put(id, loader);
        this.save();
        this.send(event.getPlayer(), "pb-loader-on", "%hours%", String.valueOf(hours), "%radius%", String.valueOf(loader.radius));
        event.getPlayer().playSound(block.getLocation(), "minecraft:block.beacon.activate", 0.7f, 1.2f);
    }

    private Set<String> wanted() {
        Set<String> out = new LinkedHashSet<>();
        if (!this.enabled) {
            return out;
        }
        for (Loader loader : this.loaders.values()) {
            if (!loader.works()) {
                continue;
            }
            for (int x = -loader.radius; x <= loader.radius; x++) {
                for (int z = -loader.radius; z <= loader.radius; z++) {
                    out.add(loader.world + ";" + ((loader.x >> 4) + x) + ";" + ((loader.z >> 4) + z));
                }
            }
        }
        return out;
    }

    /** Понемногу, чтобы сервер не замер: четыре раза в секунду по четыре чанка. / Little by little so that the server doesn't freeze: four chunks four times a second. */
    private void hold() {
        if (this.loaders.isEmpty() && this.held.isEmpty()) {
            return;
        }
        Set<String> wanted = this.wanted();
        for (String chunk : List.copyOf(this.held)) {
            if (!wanted.contains(chunk)) {
                this.held.remove(chunk);
                this.ticket(chunk, false);
            }
        }
        int left = 4;
        for (String chunk : wanted) {
            if (!this.held.contains(chunk) && this.ticket(chunk, true)) {
                this.held.add(chunk);
                if (--left <= 0) {
                    return;
                }
            }
        }
    }

    private boolean ticket(String chunk, boolean on) {
        String[] parts = chunk.split(";");
        World world = Bukkit.getWorld(parts[0]);
        if (world == null) {
            return false; // мир ещё не загружен / the world isn't loaded yet
        }
        int x = Integer.parseInt(parts[1]);
        int z = Integer.parseInt(parts[2]);
        try {
            if (on) {
                world.addPluginChunkTicket(x, z, this.plugin);
            } else {
                world.removePluginChunkTicket(x, z, this.plugin);
            }
        } catch (RuntimeException exception) {
            this.plugin.getLogger().warning("chunk loader " + chunk + ": " + exception.getMessage());
        }
        return true;
    }

    @EventHandler
    public void onWorldUnload(org.bukkit.event.world.WorldUnloadEvent event) {
        this.held.removeIf(chunk -> chunk.startsWith(event.getWorld().getName() + ";"));
    }

    @Override
    public void minute() {
        long hour = System.currentTimeMillis() + 3_600_000L;
        for (Loader loader : this.loaders.values()) {
            Player owner = loader.works() && loader.until < hour && !loader.warned ? Bukkit.getPlayer(loader.owner) : null;
            if (owner != null) {
                loader.warned = true;
                this.plugin.tasks().player(owner, () -> this.send(owner, "pb-loader-soon", "%where%", loader.x + " " + loader.y + " " + loader.z));
            }
        }
        this.plugin.tasks().global(this::check);
    }

    /** Блока уже нет (сломан чем-то в обход событий) — запись не нужна. / The block is gone (broken by something without an event) — the entry isn't needed. */
    private void check() {
        Set<Loader> gone = new HashSet<>();
        for (Loader loader : this.loaders.values()) {
            World world = Bukkit.getWorld(loader.world);
            if (world != null && world.isChunkLoaded(loader.x >> 4, loader.z >> 4) && !com.igrobar.ibeconomy.platform.Tasks.isFolia()
                    && this.of(world.getBlockAt(loader.x, loader.y, loader.z)) == null) {
                gone.add(loader);
            }
        }
        if (!gone.isEmpty()) {
            gone.forEach(loader -> this.loaders.remove(loader.id(), loader));
            this.save();
        }
    }
}

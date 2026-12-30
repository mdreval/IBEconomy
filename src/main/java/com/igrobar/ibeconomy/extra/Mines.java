package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * Шахты: прямоугольные зоны, которые заново заполняются рудой по таймеру или когда выкопано reset-percent %.
 * Создаются в игре (/ibmine) и хранятся в mines.yml. Деньги за руду в шахтах платит раздел earnings.
 * Mines: box zones refilled with ore on a timer or when reset-percent % is dug out.
 * Made in game (/ibmine) and stored in mines.yml. Money for ore in mines is paid by the earnings section.
 */
public final class Mines extends Feature implements Listener {
    /** Шахта. / A mine. */
    static final class Mine {
        final String name;
        String world;
        int minX;
        int minY;
        int minZ;
        int maxX;
        int maxY;
        int maxZ;
        final Map<Material, Integer> blocks = new LinkedHashMap<>();
        int intervalMinutes = 15;
        int resetPercent = 0;
        long lastReset;
        volatile int broken;
        /** Копия нарисованной шахты: палитра блоков и номер блока в каждой точке. / A copy: block palette and an index per block. */
        boolean copy;
        volatile String[] palette;
        volatile char[] pattern;
        /** Сколько в копии настоящих блоков (без воздуха). / How many real (non-air) blocks the copy has. */
        volatile long filled;
        /** 1.5.6: шахта внутри привата: свой регион WorldGuard, где игрокам можно ломать, и его приоритет. / Inside a claim: its own region that lets players dig. */
        boolean open;
        int priority;

        Mine(String name) {
            this.name = name;
        }

        int sizeX() {
            return this.maxX - this.minX + 1;
        }

        int sizeY() {
            return this.maxY - this.minY + 1;
        }

        int sizeZ() {
            return this.maxZ - this.minZ + 1;
        }

        /** Номер точки в копии. / Index of a point in the copy. */
        int index(int x, int y, int z) {
            return ((x - this.minX) * this.sizeZ() + (z - this.minZ)) * this.sizeY() + (y - this.minY);
        }

        long volume() {
            return (long) (this.maxX - this.minX + 1) * (this.maxY - this.minY + 1) * (this.maxZ - this.minZ + 1);
        }

        /**
         * Сколько блоков можно выкопать: в копии — только настоящие блоки (воздух не считается), иначе весь объём.
         * How many blocks can be dug: in a copy only real blocks (air doesn't count), otherwise the whole volume.
         */
        long diggable() {
            return this.copy && this.filled > 0 ? this.filled : this.volume();
        }

        /** Стоял ли в копии в этой точке настоящий блок. / Whether the copy has a real block at this point. */
        boolean solidInCopy(int x, int y, int z) {
            char[] pattern = this.pattern;
            String[] palette = this.palette;
            if (!this.copy || pattern == null || palette == null) {
                return true;
            }
            int index = this.index(x, y, z);
            return index >= 0 && index < pattern.length && pattern[index] < palette.length && !isAir(palette[pattern[index]]);
        }

        void setCopy(String[] palette, char[] pattern) {
            this.palette = palette;
            this.pattern = pattern;
            this.filled = countFilled(palette, pattern);
        }

        boolean contains(Location location) {
            return location.getWorld() != null && location.getWorld().getName().equals(this.world)
                    && location.getBlockX() >= this.minX && location.getBlockX() <= this.maxX
                    && location.getBlockY() >= this.minY && location.getBlockY() <= this.maxY
                    && location.getBlockZ() >= this.minZ && location.getBlockZ() <= this.maxZ;
        }
    }

    static final long MAX_VOLUME = 2_000_000L;

    /** Воздух в палитре копии (air, cave_air, void_air). / Air in the copy palette. */
    static boolean isAir(String blockData) {
        String lower = blockData == null ? "" : blockData.toLowerCase(Locale.ROOT);
        int bracket = lower.indexOf('[');
        String id = bracket < 0 ? lower : lower.substring(0, bracket);
        return id.isEmpty() || id.endsWith(":air") || id.endsWith(":cave_air") || id.endsWith(":void_air") || id.equals("air");
    }

    /** Сколько точек копии — не воздух. / How many points of the copy are not air. */
    static long countFilled(String[] palette, char[] pattern) {
        if (palette == null || pattern == null) {
            return 0;
        }
        boolean[] air = new boolean[palette.length];
        for (int i = 0; i < palette.length; i++) {
            air[i] = isAir(palette[i]);
        }
        long filled = 0;
        for (char index : pattern) {
            if (index < air.length && !air[index]) {
                filled++;
            }
        }
        return filled;
    }
    private final Map<String, Mine> mines = new ConcurrentHashMap<>();

    /** 1.5.4: сколько шахт. / Mine count. */
    int count() {
        return this.mines.size();
    }

    /** Имена шахт (голограммы, Tab). / Mine names (holograms, Tab). */
    List<String> names() {
        List<String> names = new java.util.ArrayList<>(this.mines.keySet());
        java.util.Collections.sort(names);
        return names;
    }
    private final Map<UUID, Location[]> selections = new ConcurrentHashMap<>();
    private final java.util.Set<String> resetting = ConcurrentHashMap.newKeySet();

    private final org.bukkit.NamespacedKey wandKey;

    public Mines(IBEconomy plugin) {
        super(plugin);
        this.wandKey = new org.bukkit.NamespacedKey(plugin, "mine_wand");
    }

    // ------------------------------------------------------------------ блоки / blocks

    /**
     * Блок по имени, в том числе из модов: "iron_ore", "minecraft:iron_ore", "modid:ruby_ore" (на гибридных ядрах — MODID_RUBY_ORE).
     * A block by name, mods included: "iron_ore", "minecraft:iron_ore", "modid:ruby_ore" (on hybrid cores — MODID_RUBY_ORE).
     */
    static Material block(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        Material material = Material.matchMaterial(name);
        if (material == null && name.contains(":")) {
            material = Material.getMaterial(name.replace(':', '_').replace('-', '_').toUpperCase(Locale.ROOT));
            if (material == null) {
                try {
                    org.bukkit.NamespacedKey key = org.bukkit.NamespacedKey.fromString(name.toLowerCase(Locale.ROOT));
                    material = key == null ? null : org.bukkit.Registry.MATERIAL.get(key);
                } catch (RuntimeException | LinkageError ignored) {
                    // нет такого реестра / no such registry
                }
            }
        }
        return material != null && material.isBlock() ? material : null;
    }

    /**
     * Состав из слов "блок" или "блок:вес" (вес по умолчанию 1). null — есть неизвестный блок.
     * Contents from words "block" or "block:weight" (weight 1 by default). null — an unknown block.
     */
    static Map<Material, Integer> parseBlocks(List<String> words) {
        return parseBlocks(words, Mines::block);
    }

    static Map<Material, Integer> parseBlocks(List<String> words, java.util.function.Function<String, Material> resolver) {
        Map<Material, Integer> blocks = new LinkedHashMap<>();
        for (String word : words) {
            String name = word;
            int weight = 1;
            int cut = word.lastIndexOf(':');
            if (cut > 0 && word.substring(cut + 1).matches("\\d+")) {
                name = word.substring(0, cut);
                weight = Integer.parseInt(word.substring(cut + 1));
            }
            Material material = resolver.apply(name);
            if (material == null) {
                return null;
            }
            blocks.merge(material, Math.max(0, weight), Integer::sum);
        }
        return blocks;
    }

    /** Смешанный состав по умолчанию из config.yml (mines.default-blocks). / Default mix from config.yml. */
    Map<Material, Integer> defaultBlocks() {
        Map<Material, Integer> blocks = new LinkedHashMap<>();
        ConfigurationSection section = this.config.getConfigurationSection("default-blocks");
        if (section != null) {
            for (String key : section.getKeys(false)) {
                Material material = block(key);
                if (material != null && section.getInt(key) > 0) {
                    blocks.put(material, section.getInt(key));
                }
            }
        }
        if (blocks.isEmpty()) {
            blocks.put(Material.STONE, 60);
            blocks.put(Material.COAL_ORE, 20);
            blocks.put(Material.IRON_ORE, 15);
            blocks.put(Material.DIAMOND_ORE, 5);
        }
        return blocks;
    }

    // ------------------------------------------------------------------ выделение / selection

    /** Топорик для выделения шахты. / The axe for selecting a mine. */
    ItemStack wand(Player player) {
        Material type = Material.matchMaterial(this.config.getString("wand-item", "GOLDEN_AXE"));
        ItemStack item = new ItemStack(type == null || !type.isItem() ? Material.GOLDEN_AXE : type);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(this.plugin.lang().get(player, "mine-wand-name"));
            meta.setLore(List.of(this.plugin.lang().get(player, "mine-wand-lore").split("\n")));
            meta.getPersistentDataContainer().set(this.wandKey, PersistentDataType.BYTE, (byte) 1);
            item.setItemMeta(meta);
        }
        return item;
    }

    boolean isWand(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return false;
        }
        return item.getItemMeta().getPersistentDataContainer().has(this.wandKey, PersistentDataType.BYTE);
    }

    /** ЛКМ топориком — угол 1, ПКМ — угол 2 (только для админов). / Left click — corner 1, right click — corner 2 (admins only). */
    @EventHandler(priority = EventPriority.LOW)
    public void onWand(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND || event.getClickedBlock() == null || !this.isWand(event.getItem())) {
            return;
        }
        Player player = event.getPlayer();
        if (!this.mayMark(player)) {
            return;
        }
        int index;
        if (event.getAction() == Action.LEFT_CLICK_BLOCK) {
            index = 0;
        } else if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            index = 1;
        } else {
            return;
        }
        event.setCancelled(true);
        this.select(player, event.getClickedBlock().getLocation(), index);
    }

    void select(Player player, Location location, int index) {
        this.selections.computeIfAbsent(player.getUniqueId(), key -> new Location[2])[index] = location;
        this.send(player, "mine-pos", "%pos%", String.valueOf(index + 1), "%x%", String.valueOf(location.getBlockX()),
                "%y%", String.valueOf(location.getBlockY()), "%z%", String.valueOf(location.getBlockZ()));
        this.offer(player);
    }

    /**
     * Выделение WorldEdit (//wand, деревянный топор), если WorldEdit или FastAsyncWorldEdit стоит. null — нет выделения.
     * The WorldEdit selection (//wand, wooden axe) when WorldEdit or FastAsyncWorldEdit is installed. null — no selection.
     */
    static Location[] worldEditSelection(Player player) {
        var plugin = Bukkit.getPluginManager().getPlugin("WorldEdit");
        if (plugin == null) {
            plugin = Bukkit.getPluginManager().getPlugin("FastAsyncWorldEdit");
        }
        if (plugin == null || !plugin.isEnabled()) {
            return null;
        }
        try {
            ClassLoader loader = plugin.getClass().getClassLoader();
            Class<?> adapter = Class.forName("com.sk89q.worldedit.bukkit.BukkitAdapter", true, loader);
            Object actor = adapter.getMethod("adapt", Player.class).invoke(null, player);
            Object worldEdit = Class.forName("com.sk89q.worldedit.WorldEdit", true, loader).getMethod("getInstance").invoke(null);
            Object sessions = worldEdit.getClass().getMethod("getSessionManager").invoke(worldEdit);
            java.lang.reflect.Method get = null;
            for (java.lang.reflect.Method method : sessions.getClass().getMethods()) {
                if (method.getName().equals("get") && method.getParameterCount() == 1 && method.getParameterTypes()[0].isInstance(actor)) {
                    get = method;
                    break;
                }
            }
            if (get == null) {
                return null;
            }
            Object session = get.invoke(sessions, actor);
            Object weWorld = adapter.getMethod("adapt", World.class).invoke(null, player.getWorld());
            java.lang.reflect.Method selection = null;
            for (java.lang.reflect.Method method : session.getClass().getMethods()) {
                if (method.getName().equals("getSelection") && method.getParameterCount() == 1 && method.getParameterTypes()[0].isInstance(weWorld)) {
                    selection = method;
                    break;
                }
            }
            if (selection == null) {
                return null;
            }
            Object region = selection.invoke(session, weWorld);
            Object min = region.getClass().getMethod("getMinimumPoint").invoke(region);
            Object max = region.getClass().getMethod("getMaximumPoint").invoke(region);
            return new Location[] {point(player.getWorld(), min), point(player.getWorld(), max)};
        } catch (java.lang.reflect.InvocationTargetException exception) {
            return null; // выделения нет / no selection (IncompleteRegionException)
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return null;
        }
    }

    private static Location point(World world, Object vector) throws ReflectiveOperationException {
        int[] xyz = new int[3];
        String[] axes = {"x", "y", "z"};
        for (int i = 0; i < 3; i++) {
            Object value = null;
            for (String name : new String[] {axes[i], "get" + axes[i].toUpperCase(Locale.ROOT), "getBlock" + axes[i].toUpperCase(Locale.ROOT)}) {
                try {
                    value = vector.getClass().getMethod(name).invoke(vector);
                    break;
                } catch (NoSuchMethodException ignored) {
                    // другая версия / another version
                }
            }
            if (value == null) {
                throw new NoSuchMethodException(axes[i]);
            }
            xyz[i] = ((Number) value).intValue();
        }
        return new Location(world, xyz[0], xyz[1], xyz[2]);
    }

    @Override
    protected String path() {
        return "mines";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    private File file() {
        return this.plugin.file("mines.yml");
    }

    @Override
    protected void reloaded() {
        this.mines.clear();
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file());
        ConfigurationSection root = yaml.getConfigurationSection("mines");
        if (root == null) {
            return;
        }
        for (String name : root.getKeys(false)) {
            ConfigurationSection section = root.getConfigurationSection(name);
            if (section == null) {
                continue;
            }
            Mine mine = new Mine(name.toLowerCase(Locale.ROOT));
            mine.world = section.getString("world", "");
            List<Integer> min = section.getIntegerList("min");
            List<Integer> max = section.getIntegerList("max");
            if (min.size() < 3 || max.size() < 3) {
                continue;
            }
            mine.minX = Math.min(min.get(0), max.get(0));
            mine.minY = Math.min(min.get(1), max.get(1));
            mine.minZ = Math.min(min.get(2), max.get(2));
            mine.maxX = Math.max(min.get(0), max.get(0));
            mine.maxY = Math.max(min.get(1), max.get(1));
            mine.maxZ = Math.max(min.get(2), max.get(2));
            ConfigurationSection blocks = section.getConfigurationSection("blocks");
            if (blocks != null) {
                for (String key : blocks.getKeys(false)) {
                    Material material = block(key);
                    if (material != null) {
                        mine.blocks.put(material, Math.max(0, blocks.getInt(key)));
                    }
                }
            }
            mine.copy = "copy".equalsIgnoreCase(section.getString("mode", "random"));
            if (mine.copy) {
                this.plugin.tasks().async(() -> this.loadCopy(mine));
            }
            mine.intervalMinutes = Math.max(0, section.getInt("interval-minutes", 15));
            mine.resetPercent = Math.max(0, Math.min(100, section.getInt("reset-percent", 0)));
            mine.lastReset = section.getLong("last-reset", 0L);
            mine.open = section.getBoolean("open-in-region", false);
            mine.priority = section.getInt("region-priority", 0);
            this.mines.put(mine.name, mine);
        }
        if (this.enabled) {
            // миры и WorldGuard к этому времени уже загружены / worlds and WorldGuard are loaded by then
            this.plugin.tasks().global(() -> this.mines.values().stream().filter(mine -> mine.open).forEach(this::region));
        }
    }

    private synchronized void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.options().setHeader(List.of("Шахты IB Economy. Создаются командой /ibmine. / IB Economy mines. Made with /ibmine."));
        for (Mine mine : this.mines.values()) {
            String base = "mines." + mine.name + ".";
            yaml.set(base + "world", mine.world);
            yaml.set(base + "min", List.of(mine.minX, mine.minY, mine.minZ));
            yaml.set(base + "max", List.of(mine.maxX, mine.maxY, mine.maxZ));
            for (Map.Entry<Material, Integer> entry : mine.blocks.entrySet()) {
                yaml.set(base + "blocks." + entry.getKey().name(), entry.getValue());
            }
            yaml.set(base + "mode", mine.copy ? "copy" : "random");
            yaml.set(base + "interval-minutes", mine.intervalMinutes);
            yaml.set(base + "reset-percent", mine.resetPercent);
            yaml.set(base + "last-reset", mine.lastReset);
            if (mine.open || mine.priority != 0) {
                yaml.set(base + "open-in-region", mine.open);
                yaml.set(base + "region-priority", mine.priority);
            }
        }
        try {
            yaml.save(this.file());
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not save mines.yml: " + exception.getMessage());
        }
    }

    Mine mine(String name) {
        return this.mines.get(name.toLowerCase(Locale.ROOT));
    }

    /** 1.5.6: свободное имя: mine-1, forest-1. / A free name. */
    String freeName(String base) {
        int number = 1;
        while (this.mines.containsKey(base + "-" + number) || this.plugin.extras().zones().forest(base + "-" + number) != null) {
            number++;
        }
        return base + "-" + number;
    }

    /** 1.5.6: запомнить настройки шахты для «Вернуть» и поменять их. / Remember a mine's settings for undo and change them. */
    void change(CommandSender who, Mine mine, java.util.function.Consumer<Mine> change) {
        this.plugin.extras().editor().undo().push(who, "edit", "mine", mine.name, this.settings(mine), () -> this.settings(mine));
        change.accept(mine);
        this.plugin.tasks().async(this::save);
    }

    /** Запомнить настройки шахты и дать возврат к ним. / Remember a mine's settings and give a way back to them. */
    private java.util.function.Supplier<String> settings(Mine mine) {
        int interval = mine.intervalMinutes;
        int percent = mine.resetPercent;
        boolean open = mine.open;
        int priority = mine.priority;
        Map<Material, Integer> blocks = new LinkedHashMap<>(mine.blocks);
        return () -> {
            if (this.mines.get(mine.name) != mine) {
                return null;
            }
            mine.intervalMinutes = interval;
            mine.resetPercent = percent;
            mine.blocks.clear();
            mine.blocks.putAll(blocks);
            mine.open = open;
            mine.priority = priority;
            this.region(mine);
            this.plugin.tasks().async(this::save);
            return mine.name;
        };
    }

    // ------------------------------------------------------------------ 1.5.6: mines inside a claim

    /** Имя региона шахты в WorldGuard: ibe-mine-hub. / The mine's region name in WorldGuard. */
    static String regionId(Mine mine) {
        return "ibe-mine-" + mine.name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "_");
    }

    /** Чужие регионы на месте шахты. / Other regions where the mine is. */
    static List<WorldGuardBridge.Overlap> around(Mine mine) {
        List<WorldGuardBridge.Overlap> list = new ArrayList<>(WorldGuardBridge.overlapping(Bukkit.getWorld(mine.world),
                new int[] {mine.minX, mine.minY, mine.minZ}, new int[] {mine.maxX, mine.maxY, mine.maxZ}));
        list.removeIf(one -> one.id().equalsIgnoreCase(regionId(mine)));
        return list;
    }

    /** Ближайшее сверху число, кратное 5: 0 → 5, 10 → 15; регионов нет — 0. / The next multiple of 5 above; no regions — 0. */
    static int above(List<WorldGuardBridge.Overlap> regions) {
        int top = regions.stream().mapToInt(WorldGuardBridge.Overlap::priority).max().orElse(-1);
        return top < 0 ? 0 : (top / 5 + 1) * 5;
    }

    /**
     * Регион шахты в WorldGuard по её настройкам: только флаг block-break: allow, ставить блоки по-прежнему нельзя. Выключено — региона нет.
     * The mine's region in WorldGuard as set: only the flag block-break: allow, placing stays forbidden. Off — no region.
     */
    boolean region(Mine mine) {
        World world = Bukkit.getWorld(mine.world);
        if (world == null || !WorldGuardBridge.available()) {
            return false;
        }
        String id = regionId(mine);
        Integer now = WorldGuardBridge.priority(world, id);
        if (!mine.open) {
            return now == null || WorldGuardBridge.remove(world, id);
        }
        WorldGuardBridge.Region old = now == null ? null : WorldGuardBridge.find(mine.world, id);
        if (old != null && old.minX() == mine.minX && old.minY() == mine.minY && old.minZ() == mine.minZ
                && old.maxX() == mine.maxX && old.maxY() == mine.maxY && old.maxZ() == mine.maxZ) {
            return now == mine.priority || WorldGuardBridge.setPriority(world, id, mine.priority); // флаги админа не трогаем / the admin's own flags stay
        }
        if (now != null) {
            WorldGuardBridge.remove(world, id); // шахту создали заново в другом месте / the mine was made anew elsewhere
        }
        return WorldGuardBridge.create(world, id, new int[] {mine.minX, mine.minY, mine.minZ}, new int[] {mine.maxX, mine.maxY, mine.maxZ}, null, mine.priority,
                Map.of("block-break", "allow"));
    }

    /** Новая шахта встала внутри привата — открыть её игрокам (mines.open-in-regions). / A new mine inside a claim is opened to players. */
    void openInside(CommandSender who, Mine mine) {
        World world = Bukkit.getWorld(mine.world);
        if (!this.config.getBoolean("open-in-regions", true) || world == null || !WorldGuardBridge.available()) {
            this.region(mine);
            return;
        }
        List<WorldGuardBridge.Overlap> regions = around(mine);
        mine.open = !regions.isEmpty() || WorldGuardBridge.closed(world);
        mine.priority = mine.open ? above(regions) : 0;
        if (this.region(mine) && mine.open) {
            this.send(who, "mine-opened", "%mine%", mine.name, "%regions%", regionsText(regions), "%priority%", String.valueOf(mine.priority));
        }
    }

    /** spawn (0), hub (10). */
    static String regionsText(List<WorldGuardBridge.Overlap> regions) {
        if (regions.isEmpty()) {
            return "__global__";
        }
        List<String> names = new ArrayList<>();
        regions.stream().sorted(java.util.Comparator.comparingInt(WorldGuardBridge.Overlap::priority).reversed()).limit(4)
                .forEach(one -> names.add(one.id() + " (" + one.priority() + ")"));
        return String.join(", ", names) + (regions.size() > 4 ? "…" : "");
    }

    /** Отмеченные углы: топорик, pos1/pos2 или WorldEdit; нет — null. / The marked corners: the axe, pos1/pos2 or WorldEdit; none — null. */
    Location[] marked(Player player) {
        Location[] own = this.selections.get(player.getUniqueId());
        if (own == null || own[0] == null || own[1] == null || own[0].getWorld() != own[1].getWorld()) {
            own = worldEditSelection(player);
        }
        return own == null || own[0] == null || own[1] == null || own[0].getWorld() != own[1].getWorld() ? null : own;
    }

    void unmark(Player player) {
        this.selections.remove(player.getUniqueId());
    }

    /** Топорик в руки; второй не выдаём. / The axe into the inventory; never a second one. */
    void giveWand(Player player) {
        for (ItemStack item : player.getInventory().getContents()) {
            if (this.isWand(item)) {
                this.send(player, "ed-axe-have");
                return;
            }
        }
        player.getInventory().addItem(this.wand(player));
        this.send(player, "ed-axe-given");
    }

    private boolean mayMark(Player player) {
        return this.enabled && player.hasPermission("ibeconomy.mine.admin")
                || this.plugin.extras().realty().enabled() && player.hasPermission(RealtyEditor.PERMISSION)
                || this.plugin.extras().arenas().enabled() && player.hasPermission(MoreEditor.PERMISSION); // 1.6.0
    }

    /** Оба угла отмечены — кнопки в чате: что здесь поставить. / Both corners are marked — chat buttons: what to put here. */
    private void offer(Player player) {
        Location[] own = this.selections.get(player.getUniqueId());
        if (own == null || own[0] == null || own[1] == null || own[0].getWorld() != own[1].getWorld()) {
            return;
        }
        net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent(
                net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(player, "ed-marked") + " "));
        if (this.enabled && player.hasPermission("ibeconomy.mine.admin")) {
            line.addExtra(this.button(player, "ed-marked-mine", "/ibe editor mine"));
        }
        if (this.plugin.extras().realty().enabled() && player.hasPermission(RealtyEditor.PERMISSION)) {
            line.addExtra(this.button(player, "ed-marked-realty", "/ibe editor realty"));
        }
        if (this.plugin.extras().arenas().enabled() && player.hasPermission(MoreEditor.PERMISSION)) {
            line.addExtra(this.button(player, "ed-marked-arena", "/ibe editor arena")); // 1.6.0
            line.addExtra(this.button(player, "ed-marked-duel", "/ibe editor duel"));
            line.addExtra(this.button(player, "ed-marked-arenas", "/ibe editor arenas"));
        }
        String resizing = this.plugin.extras().editor().placed().resizing(player);
        if (resizing != null) {
            // 1.5.7: топорик взяли из карточки, чтобы изменить размер / the axe was taken from a card to change the size
            line = this.button(player, "ed-marked-size", "/ibe editor resize", "%name%", resizing);
        }
        player.spigot().sendMessage(line);
    }

    private net.md_5.bungee.api.chat.TextComponent button(Player player, String key, String command, Object... values) {
        net.md_5.bungee.api.chat.TextComponent button = new net.md_5.bungee.api.chat.TextComponent(
                net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(player, key, values) + " "));
        button.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, command));
        return button;
    }

    /**
     * 1.5.7: та же шахта в новых границах: настройки, регион и имя остаются. Обычная сразу наполняется, копия запоминает новое место.
     * Блоки за новой границей не трогаются.
     * 1.5.7: the same mine within new borders: settings, region and name stay. A mix is refilled at once, a copy remembers the new place.
     * Blocks beyond the new border are left alone.
     */
    void resize(CommandSender who, Mine old, int[] min, int[] max) {
        Mine mine = new Mine(old.name);
        mine.world = old.world;
        mine.minX = min[0];
        mine.minY = min[1];
        mine.minZ = min[2];
        mine.maxX = max[0];
        mine.maxY = max[1];
        mine.maxZ = max[2];
        if (mine.volume() > MAX_VOLUME) {
            this.send(who, "mine-too-big", "%max%", String.valueOf(MAX_VOLUME));
            return;
        }
        mine.blocks.putAll(old.blocks);
        mine.intervalMinutes = old.intervalMinutes;
        mine.resetPercent = old.resetPercent;
        mine.lastReset = old.lastReset;
        mine.priority = old.priority;
        if (old.open) {
            mine.open = true;
            mine.priority = Math.max(old.priority, above(around(mine)));
            this.region(mine);
        } else if (around(old).isEmpty() && !around(mine).isEmpty()) {
            this.openInside(who, mine); // теперь заходит на приват / it reaches into a claim now
        }
        BlockShot shot;
        if (old.copy) {
            shot = null; // копия запоминает блоки и ничего не ставит / a copy remembers the blocks and places nothing
            this.capture(mine, who);
        } else {
            this.mines.put(mine.name, mine);
            shot = this.fill(mine);
            this.plugin.tasks().async(this::save);
        }
        this.send(who, "ed-size-done", "%name%", mine.name, "%size%", mine.sizeX() + "×" + mine.sizeY() + "×" + mine.sizeZ());
        boolean opened = mine.open;
        java.util.function.Supplier<String> back = () -> {
            Mine now = this.mines.get(old.name);
            if (now == null || !sameBox(now, mine) && !sameBox(now, old)) {
                return null;
            }
            if (mine.open && !old.open) {
                mine.open = false;
                this.region(mine);
            }
            this.mines.put(old.name, old);
            this.region(old);
            this.keepCopy(old);
            if (shot != null) {
                shot.restore();
            }
            return old.name;
        };
        this.plugin.extras().editor().undo().push(who, "edit", "mine", old.name, back, EditorUndo.flip(back, () -> this.again(mine, old, opened, shot != null)));
    }

    // ------------------------------------------------------------------ 1.5.7: copying a map

    void copyOut(String world, ConfigurationSection into) {
        for (Mine mine : this.mines.values()) {
            if (!mine.world.equals(world)) {
                continue;
            }
            ConfigurationSection one = into.createSection(mine.name);
            one.set("min", List.of(mine.minX, mine.minY, mine.minZ));
            one.set("max", List.of(mine.maxX, mine.maxY, mine.maxZ));
            mine.blocks.forEach((material, weight) -> one.set("blocks." + material.name(), weight));
            one.set("interval-minutes", mine.intervalMinutes);
            one.set("reset-percent", mine.resetPercent);
            String[] palette = mine.palette;
            char[] pattern = mine.pattern;
            if (mine.copy && palette != null && pattern != null) {
                try {
                    // блоки построенной вручную шахты — внутри того же файла / the blocks of a hand-built mine go into the same file
                    java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream();
                    try (java.util.zip.GZIPOutputStream out = new java.util.zip.GZIPOutputStream(bytes)) {
                        for (char index : pattern) {
                            out.write(index >> 8);
                            out.write(index);
                        }
                    }
                    one.set("palette", List.of(palette));
                    one.set("pattern", java.util.Base64.getEncoder().encodeToString(bytes.toByteArray()));
                } catch (IOException exception) {
                    this.plugin.getLogger().warning("Mine " + mine.name + ": " + exception.getMessage());
                }
            }
        }
    }

    /** Имя новой шахты; "=имя" — здесь уже эта шахта; null — раздел испорчен. / The new mine's name; "=name" — this mine is here already; null — a broken section. */
    String copyIn(CommandSender who, String name, ConfigurationSection one, World world, int[] shift, List<BlockShot> shots) {
        List<Integer> min = one.getIntegerList("min");
        List<Integer> max = one.getIntegerList("max");
        if (min.size() < 3 || max.size() < 3) {
            return null;
        }
        Mine mine = new Mine(this.mines.containsKey(name) || this.plugin.extras().zones().forest(name) != null ? this.freeName(name.replaceFirst("-\\d+$", "")) : name);
        mine.world = world.getName();
        mine.minX = min.get(0) + shift[0];
        mine.minY = min.get(1) + shift[1];
        mine.minZ = min.get(2) + shift[2];
        mine.maxX = max.get(0) + shift[0];
        mine.maxY = max.get(1) + shift[1];
        mine.maxZ = max.get(2) + shift[2];
        if (mine.volume() > MAX_VOLUME || mine.volume() <= 0) {
            return null;
        }
        for (Mine old : this.mines.values()) {
            if (old.world.equals(mine.world) && old.minX == mine.minX && old.minY == mine.minY && old.minZ == mine.minZ) {
                return "=" + old.name;
            }
        }
        mine.intervalMinutes = one.getInt("interval-minutes", 15);
        mine.resetPercent = one.getInt("reset-percent", 0);
        ConfigurationSection blocks = one.getConfigurationSection("blocks");
        if (blocks != null) {
            for (String key : blocks.getKeys(false)) {
                Material material = block(key);
                if (material != null) {
                    mine.blocks.put(material, blocks.getInt(key, 1));
                }
            }
        }
        List<String> palette = one.getStringList("palette");
        if (!palette.isEmpty()) {
            char[] pattern = new char[(int) mine.volume()];
            try (java.util.zip.GZIPInputStream in = new java.util.zip.GZIPInputStream(new java.io.ByteArrayInputStream(java.util.Base64.getDecoder().decode(one.getString("pattern", ""))))) {
                byte[] all = in.readNBytes(pattern.length * 2);
                if (all.length != pattern.length * 2) {
                    return null;
                }
                for (int i = 0; i < pattern.length; i++) {
                    pattern[i] = (char) ((all[i * 2] & 0xFF) << 8 | all[i * 2 + 1] & 0xFF);
                    if (pattern[i] >= palette.size()) {
                        return null;
                    }
                }
            } catch (IOException | IllegalArgumentException broken) {
                return null;
            }
            mine.copy = true;
            mine.setCopy(palette.toArray(new String[0]), pattern);
        } else if (mine.blocks.isEmpty()) {
            return null;
        }
        this.openInside(who, mine);
        this.mines.put(mine.name, mine);
        shots.add(this.fill(mine));
        return mine.name;
    }

    void copyDone(java.util.Collection<String> made, boolean gone) {
        for (String name : made) {
            Mine mine = this.mines.get(name);
            if (mine != null && gone) {
                this.mines.remove(name);
                if (mine.open) {
                    mine.open = false;
                    this.region(mine);
                }
                this.plugin.tasks().async(() -> this.copyFile(mine).delete());
            } else if (mine != null) {
                this.keepCopy(mine);
            }
        }
        this.plugin.tasks().async(this::save);
    }

    /** Записать шахту, у копии — и её блоки. / Save a mine; a copy — with its blocks. */
    private void keepCopy(Mine mine) {
        this.plugin.tasks().async(() -> {
            String[] palette = mine.palette;
            char[] pattern = mine.pattern;
            if (mine.copy && palette != null && pattern != null) {
                try {
                    writeCopy(this.copyFile(mine), mine.sizeX(), mine.sizeY(), mine.sizeZ(), palette, pattern);
                } catch (IOException exception) {
                    this.plugin.getLogger().warning("Mine " + mine.name + ": " + exception.getMessage());
                }
            }
            this.save();
        });
    }

    /** 1.5.7: запомнить блоки на месте шахты, потом заполнить её рудой. / Remember the blocks at the mine's place, then fill it with ore. */
    private BlockShot fill(Mine mine) {
        World world = Bukkit.getWorld(mine.world);
        if (world == null) {
            return null;
        }
        BlockShot shot = new BlockShot(this.plugin, world, new int[] {mine.minX, mine.minY, mine.minZ}, new int[] {mine.maxX, mine.maxY, mine.maxZ});
        mine.lastReset = System.currentTimeMillis(); // чтобы своё обновление не опередило снимок / so that its own refill doesn't outrun the shot
        shot.take(() -> this.plugin.tasks().global(() -> {
            if (this.mines.get(mine.name) != null) {
                this.reset(this.mines.get(mine.name), null);
            }
        }));
        return shot;
    }

    /** «Вернуть» после создания: шахты нет, блоки прежние. / Undo of a creation: no mine, the former blocks. */
    private void created(CommandSender who, Mine mine, Mine previous, BlockShot shot) {
        boolean opened = mine.open;
        java.util.function.Supplier<String> back = () -> {
            Mine now = this.mines.get(mine.name);
            if (now == null || !sameBox(now, mine)) {
                return null;
            }
            this.mines.remove(mine.name);
            if (now.open) {
                now.open = false;
                this.region(now);
            }
            if (previous != null) {
                this.mines.put(previous.name, previous);
                this.region(previous);
                this.keepCopy(previous);
            } else {
                this.plugin.tasks().async(() -> {
                    this.copyFile(mine).delete();
                    this.save();
                });
            }
            if (shot != null) {
                shot.restore();
            }
            return mine.name;
        };
        this.plugin.extras().editor().undo().push(who, "create", "mine", mine.name, back, EditorUndo.flip(back, () -> this.again(mine, previous, opened, shot != null)));
    }

    /** «Вперёд»: та же шахта снова на месте; old — кто стоял там без неё. / "Forward": the same mine is there again; old — what stood there without it. */
    private String again(Mine mine, Mine old, boolean open, boolean filled) {
        Mine there = this.mines.get(mine.name);
        if (there != null && (old == null || !sameBox(there, old)) || Bukkit.getWorld(mine.world) == null) {
            return null;
        }
        this.mines.put(mine.name, mine);
        mine.open = open;
        this.region(mine);
        this.keepCopy(mine);
        if (filled) {
            this.reset(mine, null);
        }
        return mine.name;
    }

    private static boolean sameBox(Mine one, Mine two) {
        return one.world.equals(two.world) && one.minX == two.minX && one.minY == two.minY && one.minZ == two.minZ && one.maxX == two.maxX && one.maxY == two.maxY && one.maxZ == two.maxZ;
    }

    /** 1.5.6: убрать шахту; блоки на карте остаются. / Remove a mine; the blocks on the map stay. */
    void delete(CommandSender who, Mine mine) {
        boolean open = mine.open;
        this.drop(mine);
        java.util.function.Supplier<String> back = () -> {
            if (this.mines.containsKey(mine.name)) {
                return null;
            }
            this.mines.put(mine.name, mine);
            if (open) {
                mine.open = true;
                this.region(mine);
            }
            this.keepCopy(mine);
            return mine.name;
        };
        this.plugin.extras().editor().undo().push(who, "delete", "mine", mine.name, back, EditorUndo.flip(back, () -> {
            if (this.mines.get(mine.name) != mine) {
                return null;
            }
            this.drop(mine);
            return mine.name;
        }));
    }

    private void drop(Mine mine) {
        this.mines.remove(mine.name);
        if (mine.open) {
            mine.open = false;
            this.region(mine);
        }
        this.plugin.tasks().async(() -> {
            this.copyFile(mine).delete();
            this.save();
        });
    }

    /** 1.5.6: убрать лесопилку; деревья остаются. / Remove a sawmill; the trees stay. */
    boolean deleteForest(CommandSender who, String name) {
        Zones zones = this.plugin.extras().zones();
        Zones.Forest forest = zones.forest(name);
        if (forest == null || !zones.remove(name)) {
            return false;
        }
        this.plugin.extras().editor().undo().push(who, "delete", "mine", forest.name, () -> zones.back(forest) ? forest.name : null,
                EditorUndo.flip(() -> zones.back(forest) ? forest.name : null, () -> zones.remove(name) ? forest.name : null));
        return true;
    }

    /** Есть ли точка в какой-нибудь шахте. / Whether the location is inside any mine. */
    public boolean inMine(Location location) {
        for (Mine mine : this.mines.values()) {
            if (mine.contains(location)) {
                return true;
            }
        }
        return false;
    }

    /** Случайный блок по весам. / A random block by weights. */
    static Material pick(Map<Material, Integer> weights, int roll) {
        int total = 0;
        for (int weight : weights.values()) {
            total += weight;
        }
        if (total <= 0) {
            return Material.STONE;
        }
        int value = Math.floorMod(roll, total);
        for (Map.Entry<Material, Integer> entry : weights.entrySet()) {
            value -= entry.getValue();
            if (value < 0) {
                return entry.getKey();
            }
        }
        return Material.STONE;
    }

    @Override
    public void minute() {
        long now = System.currentTimeMillis();
        for (Mine mine : this.mines.values()) {
            if (mine.intervalMinutes > 0 && now - mine.lastReset >= mine.intervalMinutes * 60_000L) {
                this.plugin.tasks().global(() -> this.reset(mine, null));
            }
        }
    }

    private final Map<UUID, Long> fullWarned = new ConcurrentHashMap<>();

    /** 1.5.4: через сколько мс шахта обновится; -1 — по времени не обновляется. / Milliseconds to the refill; -1 — not refilled by time. */
    long untilReset(String name) {
        Mine mine = this.mines.get(name.toLowerCase(Locale.ROOT));
        return mine == null || mine.intervalMinutes <= 0 ? -1 : Math.max(0, mine.lastReset + mine.intervalMinutes * 60_000L - System.currentTimeMillis());
    }

    /** 1.5.4: шахта в этом месте. / The mine at this place. */
    Mine at(Location location) {
        return this.enabled ? this.mineAt(location) : null;
    }

    /** 1.5.4: шахта рядом: на side блоков по сторонам и up вверх (игрок стоит на краю). / A mine nearby: the player may stand on its edge. */
    Mine near(Location at, int side, int up) {
        if (!this.enabled || at.getWorld() == null) {
            return null;
        }
        for (Mine mine : this.mines.values()) {
            if (at.getWorld().getName().equals(mine.world) && at.getBlockX() >= mine.minX - side && at.getBlockX() <= mine.maxX + side && at.getBlockY() >= mine.minY - side
                    && at.getBlockY() <= mine.maxY + up && at.getBlockZ() >= mine.minZ - side && at.getBlockZ() <= mine.maxZ + side) {
                return mine;
            }
        }
        return null;
    }

    private Mine mineAt(Location location) {
        for (Mine mine : this.mines.values()) {
            if (mine.contains(location)) {
                return mine;
            }
        }
        return null;
    }

    /**
     * Добыча в шахте сразу попадает в инвентарь тому, кто сломал блок: рядом стоящие её не подберут.
     * Не влезло — остаётся на земле, но поднять может только он. auto-pickup: false — выключить.
     * Mine drops go straight into the breaker's inventory, so nobody nearby picks them up. What doesn't fit stays
     * on the ground, but only the breaker can pick it up. auto-pickup: false — turn it off.
     */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDrop(BlockDropItemEvent event) {
        if (!this.enabled || !this.config.getBoolean("auto-pickup", true)) {
            return;
        }
        Player player = event.getPlayer();
        if (player.getGameMode() == org.bukkit.GameMode.CREATIVE || this.mineAt(event.getBlock().getLocation()) == null) {
            return;
        }
        boolean full = false;
        java.util.Iterator<org.bukkit.entity.Item> items = event.getItems().iterator();
        while (items.hasNext()) {
            org.bukkit.entity.Item item = items.next();
            this.plugin.extras().dupeWatch().explain(player.getUniqueId(), item.getItemStack());
            Map<Integer, ItemStack> left = player.getInventory().addItem(item.getItemStack().clone());
            if (left.isEmpty()) {
                items.remove();
            } else {
                item.setItemStack(left.values().iterator().next());
                item.setOwner(player.getUniqueId()); // поднять может только он / only they can pick it up
                full = true;
            }
        }
        if (full) {
            long now = System.currentTimeMillis();
            Long last = this.fullWarned.put(player.getUniqueId(), now);
            if (last == null || now - last > 5000) {
                this.send(player, "mine-inventory-full");
            }
        }
    }

    /** Опыт из руды в шахте — сразу игроку. / Ore experience in a mine goes straight to the player. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onExp(BlockBreakEvent event) {
        if (!this.enabled || event.getExpToDrop() <= 0 || !this.config.getBoolean("auto-pickup", true)
                || !this.config.getBoolean("auto-pickup-exp", true) || this.mineAt(event.getBlock().getLocation()) == null) {
            return;
        }
        event.getPlayer().giveExp(event.getExpToDrop());
        event.setExpToDrop(0);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (!this.enabled) {
            return;
        }
        for (Mine mine : this.mines.values()) {
            if (mine.contains(event.getBlock().getLocation())) {
                Block block = event.getBlock();
                if (!mine.solidInCopy(block.getX(), block.getY(), block.getZ())) {
                    return; // в копии здесь воздух: блок поставил игрок / air in the copy: a player placed this block
                }
                mine.broken++;
                if (mine.resetPercent > 0 && mine.broken * 100L >= mine.diggable() * mine.resetPercent) {
                    mine.broken = 0;
                    this.plugin.tasks().global(() -> this.reset(mine, null));
                }
                return;
            }
        }
    }

    /**
     * Заполнить шахту заново: игроков внутри поднять наверх, блоки ставить кусками по чанкам (так работает и на Folia).
     * Refill the mine: lift players inside to the top, place blocks chunk by chunk (works on Folia too).
     */
    void reset(Mine mine, CommandSender by) {
        World world = Bukkit.getWorld(mine.world);
        if (mine.copy && mine.pattern == null) {
            if (by != null) {
                this.send(by, "mine-copy-missing", "%mine%", mine.name);
            }
            return;
        }
        if (world == null || !mine.copy && mine.blocks.isEmpty() || !this.resetting.add(mine.name)) {
            if (by != null && world == null) {
                this.send(by, "mine-no-world", "%world%", mine.world);
            }
            return;
        }
        mine.lastReset = System.currentTimeMillis();
        mine.broken = 0;
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (mine.contains(player.getLocation())) {
                Location top = player.getLocation().clone();
                top.setY(mine.maxY + 1.0);
                this.plugin.tasks().player(player, () -> {
                    player.teleport(top);
                    this.send(player, "mine-reset", "%mine%", mine.name);
                });
            }
        }
        Map<Long, List<int[]>> byChunk = new HashMap<>();
        for (int x = mine.minX; x <= mine.maxX; x++) {
            for (int z = mine.minZ; z <= mine.maxZ; z++) {
                byChunk.computeIfAbsent(((long) (x >> 4) << 32) ^ ((z >> 4) & 0xffffffffL), key -> new ArrayList<>()).add(new int[] {x, z});
            }
        }
        Map<Material, Integer> weights = new LinkedHashMap<>(mine.blocks);
        org.bukkit.block.data.BlockData[] palette = mine.copy ? parsePalette(mine.palette) : null;
        char[] pattern = mine.pattern;
        java.util.concurrent.atomic.AtomicInteger left = new java.util.concurrent.atomic.AtomicInteger(byChunk.size());
        for (List<int[]> columns : byChunk.values()) {
            int[] first = columns.get(0);
            this.plugin.tasks().location(new Location(world, first[0], mine.minY, first[1]), () -> {
                ThreadLocalRandom random = ThreadLocalRandom.current();
                for (int[] column : columns) {
                    for (int y = mine.minY; y <= mine.maxY; y++) {
                        Block block = world.getBlockAt(column[0], y, column[1]);
                        if (palette != null) {
                            // Режим копии: ставим ровно тот блок, что был нарисован. / Copy mode: put back exactly the drawn block.
                            org.bukkit.block.data.BlockData data = palette[pattern[mine.index(column[0], y, column[1])]];
                            if (data != null && !block.getBlockData().equals(data)) {
                                block.setBlockData(data, false);
                            }
                            continue;
                        }
                        Material material = pick(weights, random.nextInt(Integer.MAX_VALUE));
                        if (block.getType() != material) {
                            block.setType(material, false);
                        }
                    }
                }
                if (left.decrementAndGet() == 0) {
                    this.resetting.remove(mine.name);
                }
            });
        }
        this.plugin.tasks().async(this::save);
        if (by != null) {
            this.send(by, "mine-reset-done", "%mine%", mine.name);
        }
    }

    // ------------------------------------------------------------------ копия / copy

    private File copyFile(Mine mine) {
        return new File(new File(this.file().getParentFile(), "mines"), mine.name + ".copy");
    }

    static org.bukkit.block.data.BlockData[] parsePalette(String[] names) {
        org.bukkit.block.data.BlockData[] parsed = new org.bukkit.block.data.BlockData[names.length];
        for (int i = 0; i < names.length; i++) {
            try {
                parsed[i] = Bukkit.createBlockData(names[i]);
            } catch (IllegalArgumentException exception) {
                parsed[i] = null; // блок из удалённого мода — пропускаем / a block from a removed mod — skipped
            }
        }
        return parsed;
    }

    /** Записать копию: размеры, палитра, номера блоков (gzip). / Write a copy: sizes, palette, block indexes (gzip). */
    static void writeCopy(File file, int sizeX, int sizeY, int sizeZ, String[] palette, char[] pattern) throws IOException {
        file.getParentFile().mkdirs();
        try (java.io.DataOutputStream out = new java.io.DataOutputStream(new java.io.BufferedOutputStream(
                new java.util.zip.GZIPOutputStream(new java.io.FileOutputStream(file))))) {
            out.writeInt(0x49424D43);
            out.writeInt(sizeX);
            out.writeInt(sizeY);
            out.writeInt(sizeZ);
            out.writeInt(palette.length);
            for (String name : palette) {
                out.writeUTF(name);
            }
            for (char index : pattern) {
                out.writeChar(index);
            }
        }
    }

    /** Прочитать копию; null — файла нет или размеры не совпадают. / Read a copy; null — no file or sizes differ. */
    static Object[] readCopy(File file, int sizeX, int sizeY, int sizeZ) throws IOException {
        if (!file.isFile()) {
            return null;
        }
        try (java.io.DataInputStream in = new java.io.DataInputStream(new java.io.BufferedInputStream(
                new java.util.zip.GZIPInputStream(new java.io.FileInputStream(file))))) {
            if (in.readInt() != 0x49424D43 || in.readInt() != sizeX || in.readInt() != sizeY || in.readInt() != sizeZ) {
                return null;
            }
            String[] palette = new String[in.readInt()];
            for (int i = 0; i < palette.length; i++) {
                palette[i] = in.readUTF();
            }
            char[] pattern = new char[sizeX * sizeY * sizeZ];
            for (int i = 0; i < pattern.length; i++) {
                pattern[i] = in.readChar();
                if (pattern[i] >= palette.length) {
                    return null;
                }
            }
            return new Object[] {palette, pattern};
        }
    }

    void loadCopy(Mine mine) {
        try {
            Object[] copy = readCopy(this.copyFile(mine), mine.sizeX(), mine.sizeY(), mine.sizeZ());
            if (copy == null) {
                this.plugin.getLogger().warning("Mine " + mine.name + ": no saved copy, run /ibmine copy " + mine.name);
                return;
            }
            mine.setCopy((String[]) copy[0], (char[]) copy[1]);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Mine " + mine.name + ": " + exception.getMessage());
        }
    }

    /**
     * Запомнить, как шахта выглядит сейчас (каждый блок), и дальше восстанавливать ровно так. Читает по чанкам (Folia тоже).
     * Remember how the mine looks now (every block) and restore exactly that from now on. Reads chunk by chunk (Folia too).
     */
    void capture(Mine mine, CommandSender by) {
        World world = Bukkit.getWorld(mine.world);
        if (world == null) {
            this.send(by, "mine-no-world", "%world%", mine.world);
            return;
        }
        this.send(by, "mine-copying", "%mine%", mine.name, "%blocks%", String.valueOf(mine.volume()));
        char[] pattern = new char[(int) mine.volume()];
        Map<String, Integer> paletteIndex = new LinkedHashMap<>();
        Map<Long, List<int[]>> byChunk = new HashMap<>();
        for (int x = mine.minX; x <= mine.maxX; x++) {
            for (int z = mine.minZ; z <= mine.maxZ; z++) {
                byChunk.computeIfAbsent(((long) (x >> 4) << 32) ^ ((z >> 4) & 0xffffffffL), key -> new ArrayList<>()).add(new int[] {x, z});
            }
        }
        java.util.concurrent.atomic.AtomicInteger left = new java.util.concurrent.atomic.AtomicInteger(byChunk.size());
        java.util.concurrent.atomic.AtomicBoolean tooMany = new java.util.concurrent.atomic.AtomicBoolean();
        for (List<int[]> columns : byChunk.values()) {
            int[] first = columns.get(0);
            this.plugin.tasks().location(new Location(world, first[0], mine.minY, first[1]), () -> {
                for (int[] column : columns) {
                    for (int y = mine.minY; y <= mine.maxY; y++) {
                        String data = world.getBlockAt(column[0], y, column[1]).getBlockData().getAsString();
                        int index;
                        synchronized (paletteIndex) {
                            index = paletteIndex.computeIfAbsent(data, key -> paletteIndex.size());
                        }
                        if (index > Character.MAX_VALUE) {
                            tooMany.set(true);
                            index = 0;
                        }
                        pattern[mine.index(column[0], y, column[1])] = (char) index;
                    }
                }
                if (left.decrementAndGet() == 0) {
                    this.plugin.tasks().async(() -> this.finishCapture(mine, by, paletteIndex, pattern, tooMany.get()));
                }
            });
        }
    }

    private void finishCapture(Mine mine, CommandSender by, Map<String, Integer> paletteIndex, char[] pattern, boolean tooMany) {
        if (tooMany) {
            this.send(by, "mine-too-big", "%max%", String.valueOf(MAX_VOLUME));
            return;
        }
        String[] palette = paletteIndex.keySet().toArray(new String[0]);
        try {
            writeCopy(this.copyFile(mine), mine.sizeX(), mine.sizeY(), mine.sizeZ(), palette, pattern);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Mine " + mine.name + ": " + exception.getMessage());
            return;
        }
        mine.copy = true;
        mine.setCopy(palette, pattern);
        mine.lastReset = System.currentTimeMillis();
        this.mines.put(mine.name, mine);
        this.save();
        this.send(by, "mine-copied", "%mine%", mine.name, "%blocks%", String.valueOf(mine.filled), "%types%", String.valueOf(palette.length));
    }

    @Override
    public List<BaseCommand> commands() {
        Mines feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("ibmine"), this.commandAliases(List.of("mine")), "ibeconomy.mine.admin") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String action = args.length == 0 ? "list" : args[0].toLowerCase(Locale.ROOT);
                switch (action) {
                    case "pos1", "pos2" -> this.pos(sender, action.equals("pos1") ? 0 : 1);
                    case "wand" -> {
                        if (sender instanceof Player player) {
                            this.plugin.tasks().player(player, () -> {
                                player.getInventory().addItem(feature.wand(player));
                                this.send(player, "mine-wand-given", "%label%", label);
                            });
                        } else {
                            this.send(sender, "players-only");
                        }
                    }
                    case "create" -> this.create(sender, label, args);
                    case "copy", "snapshot" -> {
                        Mine mine = this.mine(sender, label, args);
                        if (mine != null) {
                            feature.capture(mine, sender);
                        }
                    }
                    case "delete", "remove" -> this.delete(sender, label, args);
                    case "set" -> this.setBlock(sender, label, args);
                    case "unset" -> this.unset(sender, label, args);
                    case "interval" -> this.number(sender, label, args, true);
                    case "percent" -> this.number(sender, label, args, false);
                    case "reset" -> {
                        Mine mine = this.mine(sender, label, args);
                        if (mine != null) {
                            this.plugin.tasks().global(() -> feature.reset(mine, sender));
                        }
                    }
                    case "trees", "scan" -> {
                        // 1.5.4: пересчитать деревья после правки леса / look for the trees again after editing the forest
                        Zones.Forest forest = args.length < 2 ? null : this.plugin.extras().zones().forest(args[1]);
                        World world = forest == null ? null : Bukkit.getWorld(forest.world);
                        if (world == null) {
                            this.send(sender, "mine-unknown", "%mine%", args.length < 2 ? "" : args[1]);
                        } else {
                            this.plugin.extras().zones().scan(sender, forest.name, world, forest.min, forest.max);
                        }
                    }
                    case "info" -> {
                        Mine mine = this.mine(sender, label, args);
                        if (mine != null) {
                            feature.info(sender, mine);
                        }
                    }
                    default -> this.list(sender, label);
                }
            }

            private void pos(CommandSender sender, int index) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                Block target = player.getTargetBlockExact(6);
                Location location = target != null ? target.getLocation() : player.getLocation().getBlock().getLocation();
                feature.select(player, location, index);
            }

            private void create(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player) || args.length < 2) {
                    this.send(sender, "mine-usage", "%label%", label);
                    return;
                }
                // Сначала своё выделение (топорик /ibmine wand или pos1/pos2), потом выделение WorldEdit (//wand).
                // Own selection first (the /ibmine wand axe or pos1/pos2), then the WorldEdit selection (//wand).
                Location[] selection = feature.marked(player);
                if (selection == null) {
                    this.send(sender, "mine-no-selection", "%label%", label);
                    return;
                }
                if (args.length == 3 && (args[2].equalsIgnoreCase("forest") || args[2].equalsIgnoreCase("лес"))) {
                    // 1.5.4: лесопилка: деревья на этом месте уже стоят / a sawmill: the trees are already there
                    if (!this.plugin.extras().zones().enabled()) {
                        this.send(sender, "feature-disabled");
                        return;
                    }
                    int[] min = {Math.min(selection[0].getBlockX(), selection[1].getBlockX()), Math.min(selection[0].getBlockY(), selection[1].getBlockY()),
                            Math.min(selection[0].getBlockZ(), selection[1].getBlockZ())};
                    int[] max = {Math.max(selection[0].getBlockX(), selection[1].getBlockX()), Math.max(selection[0].getBlockY(), selection[1].getBlockY()),
                            Math.max(selection[0].getBlockZ(), selection[1].getBlockZ())};
                    if ((long) (max[0] - min[0] + 1) * (max[1] - min[1] + 1) * (max[2] - min[2] + 1) > MAX_VOLUME) {
                        this.send(sender, "mine-too-big", "%max%", String.valueOf(MAX_VOLUME));
                        return;
                    }
                    feature.selections.remove(player.getUniqueId());
                    this.plugin.extras().zones().scan(sender, args[1], selection[0].getWorld(), min, max);
                    return;
                }
                boolean copy = args.length == 3 && args[2].equalsIgnoreCase("copy");
                Map<Material, Integer> ready = args.length == 3 ? this.plugin.extras().zones().preset(args[2]) : null; // 1.5.4: готовая смесь / a ready mix
                Map<Material, Integer> contents = copy ? Map.of(Material.STONE, 1) : ready != null ? ready : args.length > 2
                        ? Mines.parseBlocks(java.util.Arrays.asList(args).subList(2, args.length)) : feature.defaultBlocks();
                if (contents == null || contents.isEmpty()) {
                    this.send(sender, "mine-bad-block", "%label%", label);
                    return;
                }
                Mine mine = new Mine(args[1].toLowerCase(Locale.ROOT));
                mine.world = selection[0].getWorld().getName();
                mine.minX = Math.min(selection[0].getBlockX(), selection[1].getBlockX());
                mine.minY = Math.min(selection[0].getBlockY(), selection[1].getBlockY());
                mine.minZ = Math.min(selection[0].getBlockZ(), selection[1].getBlockZ());
                mine.maxX = Math.max(selection[0].getBlockX(), selection[1].getBlockX());
                mine.maxY = Math.max(selection[0].getBlockY(), selection[1].getBlockY());
                mine.maxZ = Math.max(selection[0].getBlockZ(), selection[1].getBlockZ());
                if (mine.volume() > MAX_VOLUME) {
                    this.send(sender, "mine-too-big", "%max%", String.valueOf(MAX_VOLUME));
                    return;
                }
                feature.selections.remove(player.getUniqueId());
                feature.openInside(sender, mine);
                if (copy) {
                    // Режим копии: запоминаем блоки как есть, ничего не перекладываем. / Copy mode: remember blocks as they are.
                    feature.created(sender, mine, feature.mines.get(mine.name), null);
                    feature.capture(mine, sender);
                    return;
                }
                mine.blocks.putAll(contents);
                Mine previous = feature.mines.put(mine.name, mine);
                feature.created(sender, mine, previous, feature.fill(mine));
                this.plugin.tasks().async(feature::save);
                this.send(sender, "mine-created", "%mine%", mine.name, "%blocks%", String.valueOf(mine.volume()), "%label%", label,
                        "%contents%", Mines.describe(contents));
            }

            private Mine mine(CommandSender sender, String label, String[] args) {
                if (args.length < 2) {
                    this.send(sender, "mine-usage", "%label%", label);
                    return null;
                }
                Mine mine = feature.mines.get(args[1].toLowerCase(Locale.ROOT));
                if (mine == null) {
                    this.send(sender, "mine-unknown", "%mine%", args[1]);
                }
                return mine;
            }

            private void delete(CommandSender sender, String label, String[] args) {
                if (args.length >= 2 && feature.deleteForest(sender, args[1])) {
                    this.send(sender, "zn-removed", "%name%", args[1]);
                    return;
                }
                Mine mine = this.mine(sender, label, args);
                if (mine != null) {
                    this.send(sender, "mine-deleted", "%mine%", mine.name);
                    feature.delete(sender, mine);
                }
            }

            private void setBlock(CommandSender sender, String label, String[] args) {
                Mine mine = this.mine(sender, label, args);
                if (mine == null) {
                    return;
                }
                if (mine.copy) {
                    this.send(sender, "mine-copy-hint", "%mine%", mine.name, "%label%", label);
                    return;
                }
                Material material = args.length >= 3 ? Mines.block(args[2]) : null;
                long weight = args.length >= 4 ? Feature.number(args[3], -1) : -1;
                if (material == null || !material.isBlock() || weight < 0) {
                    this.send(sender, "mine-usage", "%label%", label);
                    return;
                }
                feature.change(sender, mine, one -> one.blocks.put(material, (int) weight));
                this.send(sender, "mine-block-set", "%mine%", mine.name, "%block%", material.name(), "%weight%", String.valueOf(weight));
            }

            private void unset(CommandSender sender, String label, String[] args) {
                Mine mine = this.mine(sender, label, args);
                Material material = args.length >= 3 ? Mines.block(args[2]) : null;
                if (mine == null || material == null) {
                    return;
                }
                feature.change(sender, mine, one -> one.blocks.remove(material));
                this.send(sender, "mine-block-removed", "%mine%", mine.name, "%block%", material.name());
            }

            private void number(CommandSender sender, String label, String[] args, boolean interval) {
                Mine mine = this.mine(sender, label, args);
                long value = args.length >= 3 ? Feature.number(args[2], -1) : -1;
                if (mine == null || value < 0) {
                    if (mine != null) {
                        this.send(sender, "mine-usage", "%label%", label);
                    }
                    return;
                }
                feature.change(sender, mine, one -> {
                    if (interval) {
                        one.intervalMinutes = (int) value;
                    } else {
                        one.resetPercent = (int) Math.min(100, value);
                    }
                });
                feature.info(sender, mine);
            }

            private void list(CommandSender sender, String label) {
                List<String> forests = this.plugin.extras().zones().forestNames();
                for (String name : forests) {
                    Zones.Forest forest = this.plugin.extras().zones().forest(name);
                    this.raw(sender, "zn-list-line", "%name%", forest.name, "%world%", forest.world, "%trees%", String.valueOf(forest.trees.size()));
                }
                if (feature.mines.isEmpty()) {
                    if (forests.isEmpty()) {
                        this.send(sender, "mine-none", "%label%", label);
                    }
                    return;
                }
                this.send(sender, "mine-list-title");
                for (Mine mine : feature.mines.values()) {
                    this.raw(sender, "mine-list-line", "%mine%", mine.name, "%world%", mine.world, "%blocks%", String.valueOf(mine.diggable()),
                            "%interval%", String.valueOf(mine.intervalMinutes), "%percent%", String.valueOf(mine.resetPercent));
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return filter(List.of("wand", "pos1", "pos2", "create", "copy", "set", "unset", "interval", "percent", "reset", "info", "list", "trees", "delete"), args[0]);
                }
                String action = args[0].toLowerCase(Locale.ROOT);
                if (args.length == 2) {
                    List<String> names = new ArrayList<>(action.equals("trees") ? List.of() : feature.mines.keySet());
                    names.addAll(action.equals("trees") || action.equals("delete") ? this.plugin.extras().zones().forestNames() : List.of());
                    return action.equals("create") ? filter(List.of("hub", "ores", "iron", "diamonds", "forest"), args[1]) : filter(names, args[1]);
                }
                if (args.length == 3 && action.equals("create")) {
                    List<String> options = new ArrayList<>(List.of("copy", "forest"));
                    options.addAll(this.plugin.extras().zones().presets());
                    options.addAll(Mines.oreNames());
                    return filter(options, args[2]);
                }
                if (args.length == 3 && (action.equals("set") || action.equals("unset")) || args.length > 3 && action.equals("create")) {
                    return filter(Mines.oreNames(), args[args.length - 1]);
                }
                if (args.length == 4 && action.equals("set")) {
                    return filter(List.of("1", "5", "10", "20", "50"), args[3]);
                }
                return List.of();
            }
        });
    }

    /** "iron_ore 70%, stone 30%". */
    static String describe(Map<Material, Integer> blocks) {
        int total = 0;
        for (int weight : blocks.values()) {
            total += weight;
        }
        List<String> parts = new ArrayList<>();
        for (Map.Entry<Material, Integer> entry : blocks.entrySet()) {
            parts.add(entry.getKey().name().toLowerCase(Locale.ROOT) + " " + (total <= 0 ? 0 : Math.round(entry.getValue() * 100.0 / total)) + "%");
        }
        return String.join(", ", parts);
    }

    /** Руды и камень для подсказок, в том числе из модов. / Ores and stone for tab completion, mods included. */
    static List<String> oreNames() {
        List<String> ores = new ArrayList<>();
        for (Material material : Material.values()) {
            String name = material.name();
            if (material.isBlock() && !material.isLegacy() && (name.endsWith("_ORE") || name.equals("STONE") || name.equals("DEEPSLATE")
                    || name.equals("ANCIENT_DEBRIS") || name.equals("NETHERRACK") || name.equals("COBBLESTONE") || name.endsWith("_BLOCK") && name.startsWith("RAW_"))) {
                ores.add(name.toLowerCase(Locale.ROOT));
            }
        }
        return ores;
    }

    void info(CommandSender sender, Mine mine) {
        List<String> blocks = new ArrayList<>();
        if (mine.copy) {
            blocks.add(this.plugin.lang().get(sender, "mine-copy-contents", "%types%", String.valueOf(mine.palette == null ? 0 : mine.palette.length)));
        } else {
            blocks.add(describe(mine.blocks));
        }
        this.send(sender, "mine-info", "%mine%", mine.name, "%world%", mine.world,
                "%from%", mine.minX + " " + mine.minY + " " + mine.minZ, "%to%", mine.maxX + " " + mine.maxY + " " + mine.maxZ,
                "%blocks%", String.join(", ", blocks), "%interval%", String.valueOf(mine.intervalMinutes), "%percent%", String.valueOf(mine.resetPercent));
    }

    /** %ibeco_mine_<имя>_reset% — минут до обновления; _left — сколько % ещё не выкопано. / Minutes to refill; % left. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("mine_")) {
            return null;
        }
        String rest = params.substring("mine_".length());
        int cut = rest.lastIndexOf('_');
        if (cut < 0) {
            return "";
        }
        Mine mine = this.mines.get(rest.substring(0, cut).toLowerCase(Locale.ROOT));
        if (mine == null) {
            return "";
        }
        return switch (rest.substring(cut + 1)) {
            case "reset" -> mine.intervalMinutes <= 0 ? "-"
                    : duration(mine.lastReset + mine.intervalMinutes * 60_000L - System.currentTimeMillis());
            case "left" -> String.valueOf(Math.max(0, 100 - (int) (mine.broken * 100L / Math.max(1, mine.diggable()))));
            default -> "";
        };
    }
}

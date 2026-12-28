package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * 1.5.4: шахта и лесопилка (game/zones.yml). Лес — выделенное место с деревьями: дерево рубится за несколько ударов, падает у того, кто
 * рубил, и сразу вырастает снова; за каждое дерево деньги, за каждое N-е — премия, уровень повышает оплату. Мир при этом не меняется:
 * падение дерева видит только сам игрок. В шахте считаются блоки и тоже есть премия. В зоне справа своё табло.
 * 1.5.4: the mine and the sawmill (game/zones.yml). A forest is a selected place with trees: a tree is cut with a few hits, falls for the one
 * who cut it and grows back at once; every tree pays money, every Nth pays a bonus, a level raises the pay. The world never changes: only the
 * player sees the tree fall. In a mine blocks are counted and there is a bonus too. Inside a zone there is an own sidebar.
 */
public final class Zones extends Feature implements Listener {
    private static final String FILE = "zones.yml";

    static final class Tree {
        int id;
        String kind;
        final List<int[]> logs = new ArrayList<>();
        final List<int[]> leaves = new ArrayList<>();
    }

    static final class Forest {
        String name;
        String world;
        int[] min;
        int[] max;
        List<Tree> trees = new ArrayList<>();
        final Map<Long, Tree> byBlock = new HashMap<>();

        boolean contains(Location at, int side, int up) {
            return at.getWorld() != null && at.getWorld().getName().equals(this.world) && at.getBlockX() >= this.min[0] - side && at.getBlockX() <= this.max[0] + side
                    && at.getBlockY() >= this.min[1] - side && at.getBlockY() <= this.max[1] + up && at.getBlockZ() >= this.min[2] - side && at.getBlockZ() <= this.max[2] + side;
        }

        void index() {
            this.byBlock.clear();
            this.trees.forEach(tree -> tree.logs.forEach(log -> this.byBlock.put(pack(log[0], log[1], log[2]), tree)));
        }
    }

    /** Уровень игрока в шахте или в лесу. / A player's level in the mine or the forest. */
    private static final class Progress {
        int level = 1;
        double xp;
        long count;
        BigDecimal total = BigDecimal.ZERO;
    }

    private static final class Visit {
        volatile String kind = "";
        volatile String name = "";
        /** Доход за это посещение. / The income of this visit. */
        volatile BigDecimal income = BigDecimal.ZERO;
        long left;
        ZoneBoard board;
        Tree tree;
        int hits;
        long lastHit;
        final Map<Integer, Long> resting = new HashMap<>();
        BigDecimal pending = BigDecimal.ZERO;
        String pendingGroup;
        volatile long flushed;
        volatile long quietUntil;
    }

    private final Map<String, Forest> forests = new ConcurrentHashMap<>();
    private final java.util.Set<String> unwanted = ConcurrentHashMap.newKeySet();
    private final Map<UUID, Visit> visits = new ConcurrentHashMap<>();
    private final Map<UUID, Map<String, Progress>> progress = new ConcurrentHashMap<>();
    private final Map<UUID, Object[]> today = new ConcurrentHashMap<>();
    private com.igrobar.ibeconomy.platform.Tasks.Handle timer;

    public Zones(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "zones";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void forget(UUID uuid) {
        this.progress.remove(uuid);
        this.today.remove(uuid);
        this.plugin.tasks().async(() -> this.load(uuid));
    }

    // ------------------------------------------------------------------ files

    private File file() {
        return this.plugin.file("forests.yml");
    }

    @Override
    protected void reloaded() {
        this.forests.clear();
        ConfigurationSection root = YamlConfiguration.loadConfiguration(this.file()).getConfigurationSection("forests");
        if (root != null) {
            for (String name : root.getKeys(false)) {
                ConfigurationSection one = root.getConfigurationSection(name);
                List<Integer> min = one == null ? List.of() : one.getIntegerList("min");
                List<Integer> max = one == null ? List.of() : one.getIntegerList("max");
                if (min.size() < 3 || max.size() < 3) {
                    continue;
                }
                Forest forest = new Forest();
                forest.name = name;
                forest.world = one.getString("world", "");
                forest.min = new int[] {min.get(0), min.get(1), min.get(2)};
                forest.max = new int[] {max.get(0), max.get(1), max.get(2)};
                for (String line : one.getStringList("trees")) {
                    String[] parts = line.split("\\|", -1);
                    if (parts.length == 3) {
                        Tree tree = new Tree();
                        tree.id = forest.trees.size();
                        tree.kind = parts[0];
                        points(parts[1], tree.logs);
                        points(parts[2], tree.leaves);
                        forest.trees.add(tree);
                    }
                }
                forest.index();
                this.forests.put(name.toLowerCase(Locale.ROOT), forest);
            }
        }
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        if (this.enabled) {
            this.timer = this.plugin.tasks().asyncTimer(this::tick, 40L, Math.max(5, this.config.getLong("board.update-ticks", 10)));
        } else {
            for (Player player : Bukkit.getOnlinePlayers()) {
                this.plugin.tasks().player(player, () -> this.leave(player));
            }
        }
    }

    private static void points(String text, List<int[]> into) {
        for (String point : text.split(";")) {
            String[] xyz = point.split(",");
            if (xyz.length == 3) {
                into.add(new int[] {Integer.parseInt(xyz[0]), Integer.parseInt(xyz[1]), Integer.parseInt(xyz[2])});
            }
        }
    }

    private static String points(List<int[]> list) {
        StringBuilder out = new StringBuilder();
        for (int[] at : list) {
            out.append(out.length() == 0 ? "" : ";").append(at[0]).append(',').append(at[1]).append(',').append(at[2]);
        }
        return out.toString();
    }

    private void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.options().setHeader(List.of("Лесопилки IB Economy: /ibmine create <имя> forest. Руками не менять. / IB Economy forests: /ibmine create <name> forest. Do not edit."));
        for (Forest forest : this.forests.values()) {
            String base = "forests." + forest.name + ".";
            yaml.set(base + "world", forest.world);
            yaml.set(base + "min", List.of(forest.min[0], forest.min[1], forest.min[2]));
            yaml.set(base + "max", List.of(forest.max[0], forest.max[1], forest.max[2]));
            yaml.set(base + "trees", forest.trees.stream().map(tree -> tree.kind + "|" + points(tree.logs) + "|" + points(tree.leaves)).toList());
        }
        DataFile.save(this.plugin, this.file(), yaml.saveToString());
    }

    static long pack(int x, int y, int z) {
        return ((long) (x & 0x3FFFFFF) << 38) | ((long) (z & 0x3FFFFFF) << 12) | (y & 0xFFF);
    }

    static boolean log(Material type) {
        String name = type.name();
        return name.endsWith("_LOG") || name.endsWith("_WOOD") || name.endsWith("_STEM") && !name.contains("MUSHROOM") && !name.contains("MELON") && !name.contains("PUMPKIN")
                || name.endsWith("_HYPHAE");
    }

    static boolean leaf(Material type) {
        String name = type.name();
        return name.endsWith("_LEAVES") || name.endsWith("_WART_BLOCK") || name.equals("SHROOMLIGHT");
    }

    // ------------------------------------------------------------------ create / remove (from /ibmine)

    List<String> forestNames() {
        return new ArrayList<>(this.forests.keySet());
    }

    Forest forest(String name) {
        return name == null ? null : this.forests.get(name.toLowerCase(Locale.ROOT));
    }

    boolean remove(String name) {
        if (this.forests.remove(name.toLowerCase(Locale.ROOT)) == null) {
            this.unwanted.add(name.toLowerCase(Locale.ROOT)); // ещё ищет деревья: не создавать / still looking for trees: don't create it
            return false;
        }
        this.save();
        return true;
    }

    /** 1.5.6: вернуть убранную лесопилку. / Put a removed sawmill back. */
    boolean back(Forest forest) {
        if (this.forests.putIfAbsent(forest.name, forest) != null) {
            return false;
        }
        this.save();
        return true;
    }

    // ------------------------------------------------------------------ 1.5.7: copying a map

    void copyOut(String world, ConfigurationSection into) {
        for (Forest forest : this.forests.values()) {
            if (forest.world.equals(world)) {
                ConfigurationSection one = into.createSection(forest.name);
                one.set("min", List.of(forest.min[0], forest.min[1], forest.min[2]));
                one.set("max", List.of(forest.max[0], forest.max[1], forest.max[2]));
            }
        }
    }

    /** Лесопилка: деревья на новом месте ищутся заново. Имя; "" — здесь уже есть; null — раздел испорчен. / A sawmill: the trees of the new place are found anew. */
    String copyIn(CommandSender who, String name, ConfigurationSection one, World world, int[] shift) {
        List<Integer> min = one.getIntegerList("min");
        List<Integer> max = one.getIntegerList("max");
        if (min.size() < 3 || max.size() < 3) {
            return null;
        }
        int[] low = {min.get(0) + shift[0], min.get(1) + shift[1], min.get(2) + shift[2]};
        int[] high = {max.get(0) + shift[0], max.get(1) + shift[1], max.get(2) + shift[2]};
        if (this.forests.values().stream().anyMatch(old -> old.world.equals(world.getName()) && java.util.Arrays.equals(old.min, low))) {
            return "";
        }
        String as = this.forests.containsKey(name) || this.plugin.extras().mines().mine(name) != null ? this.plugin.extras().mines().freeName(name.replaceFirst("-\\d+$", "")) : name;
        this.scan(who, as, world, low, high);
        return as;
    }

    /** 1.5.7: та же лесопилка в новых границах; деревья ищутся заново. / The same sawmill within new borders; the trees are found anew. */
    void resize(CommandSender by, Forest old, World world, int[] min, int[] max) {
        this.scan(by, old.name, world, min, max);
        this.plugin.extras().editor().undo().push(by, "edit", "mine", old.name, this.present(old), () -> this.present(this.forests.get(old.name)));
    }

    private java.util.function.Supplier<String> present(Forest forest) {
        return () -> {
            if (forest == null || !this.forests.containsKey(forest.name)) {
                return null;
            }
            this.forests.put(forest.name, forest);
            this.plugin.tasks().async(this::save);
            return forest.name;
        };
    }

    /** Состав готовой смеси (mine-presets) или null. / The blocks of a ready mix (mine-presets) or null. */
    Map<Material, Integer> preset(String name) {
        ConfigurationSection section = this.config.getConfigurationSection("mine-presets." + name.toLowerCase(Locale.ROOT));
        if (section == null) {
            return null;
        }
        Map<Material, Integer> blocks = new LinkedHashMap<>();
        for (String key : section.getKeys(false)) {
            Material material = Mines.block(key);
            if (material != null && section.getInt(key) > 0) {
                blocks.put(material, section.getInt(key)); // блока нет на этой версии — без него / no such block on this version — skipped
            }
        }
        return blocks.isEmpty() ? null : blocks;
    }

    List<String> presets() {
        ConfigurationSection section = this.config.getConfigurationSection("mine-presets");
        return section == null ? List.of() : new ArrayList<>(section.getKeys(false));
    }

    /** Запомнить лес: найти все деревья в выделенном месте. / Remember a forest: find every tree of the selected place. */
    void scan(CommandSender by, String name, World world, int[] min, int[] max) {
        this.send(by, "zn-scanning", "%name%", name);
        this.unwanted.remove(name.toLowerCase(Locale.ROOT));
        Map<Long, List<int[]>> chunks = new HashMap<>();
        for (int x = min[0]; x <= max[0]; x++) {
            for (int z = min[2]; z <= max[2]; z++) {
                chunks.computeIfAbsent(((long) (x >> 4) << 32) ^ ((z >> 4) & 0xffffffffL), key -> new ArrayList<>()).add(new int[] {x, z});
            }
        }
        Map<Long, int[]> logs = new ConcurrentHashMap<>();
        Map<Long, int[]> leaves = new ConcurrentHashMap<>();
        Map<Long, String> kinds = new ConcurrentHashMap<>();
        java.util.concurrent.atomic.AtomicInteger left = new java.util.concurrent.atomic.AtomicInteger(chunks.size());
        for (List<int[]> columns : chunks.values()) {
            int[] first = columns.get(0);
            this.plugin.tasks().location(new Location(world, first[0], min[1], first[1]), () -> {
                for (int[] column : columns) {
                    for (int y = min[1]; y <= max[1]; y++) {
                        Material type = world.getBlockAt(column[0], y, column[1]).getType();
                        if (log(type)) {
                            long key = pack(column[0], y, column[1]);
                            logs.put(key, new int[] {column[0], y, column[1]});
                            kinds.put(key, kind(type));
                        } else if (leaf(type)) {
                            leaves.put(pack(column[0], y, column[1]), new int[] {column[0], y, column[1]});
                        }
                    }
                }
                if (left.decrementAndGet() == 0) {
                    this.plugin.tasks().async(() -> {
                        Forest forest = new Forest();
                        forest.name = name.toLowerCase(Locale.ROOT);
                        forest.world = world.getName();
                        forest.min = min;
                        forest.max = max;
                        forest.trees = grow(logs, leaves, kinds, Math.max(1, this.config.getInt("forest.min-logs", 3)));
                        if (forest.trees.isEmpty()) {
                            this.send(by, "zn-no-trees");
                            return;
                        }
                        if (this.unwanted.remove(forest.name)) {
                            return;
                        }
                        forest.index();
                        this.forests.put(forest.name, forest);
                        this.save();
                        this.send(by, "zn-created", "%name%", forest.name, "%trees%", String.valueOf(forest.trees.size()));
                    });
                }
            });
        }
    }

    /** OAK_LOG, STRIPPED_OAK_WOOD → OAK. */
    static String kind(Material type) {
        return type.name().replace("STRIPPED_", "").replaceAll("_(LOG|WOOD|STEM|HYPHAE)$", "");
    }

    /** Брёвна, которые касаются друг друга, — одно дерево; листья достаются ближайшему. / Touching logs are one tree; leaves go to the nearest. */
    static List<Tree> grow(Map<Long, int[]> logs, Map<Long, int[]> leaves, Map<Long, String> kinds, int least) {
        List<Tree> trees = new ArrayList<>();
        Map<Long, int[]> free = new HashMap<>(logs);
        for (long start : new java.util.TreeSet<>(logs.keySet())) {
            if (!free.containsKey(start)) {
                continue;
            }
            Tree tree = new Tree();
            tree.kind = kinds.get(start);
            Deque<int[]> queue = new ArrayDeque<>();
            queue.add(free.remove(start));
            while (!queue.isEmpty()) {
                int[] at = queue.poll();
                tree.logs.add(at);
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dy = -1; dy <= 1; dy++) {
                        for (int dz = -1; dz <= 1; dz++) {
                            long key = pack(at[0] + dx, at[1] + dy, at[2] + dz);
                            // другая порода рядом — другое дерево / another wood kind nearby is another tree
                            if (free.containsKey(key) && tree.kind.equals(kinds.get(key))) {
                                queue.add(free.remove(key));
                            }
                        }
                    }
                }
            }
            if (tree.logs.size() >= least) {
                tree.id = trees.size();
                trees.add(tree);
            }
        }
        Map<Long, int[]> green = new HashMap<>(leaves);
        Deque<Object[]> queue = new ArrayDeque<>();
        trees.forEach(tree -> tree.logs.forEach(at -> queue.add(new Object[] {tree, at, 0})));
        int[][] sides = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
        while (!queue.isEmpty()) {
            Object[] entry = queue.poll();
            int[] at = (int[]) entry[1];
            int steps = (int) entry[2];
            if (steps >= 6) {
                continue;
            }
            for (int[] side : sides) {
                int[] found = green.remove(pack(at[0] + side[0], at[1] + side[1], at[2] + side[2]));
                if (found != null) {
                    ((Tree) entry[0]).leaves.add(found);
                    queue.add(new Object[] {entry[0], found, steps + 1});
                }
            }
        }
        return trees;
    }

    private Forest forestAt(Location at) {
        for (Forest forest : this.forests.values()) {
            if (forest.contains(at, 0, 0)) {
                return forest;
            }
        }
        return null;
    }

    /** Стоит ли место в зоне лесопилки. / Whether the place is inside a sawmill zone. */
    boolean inForest(Location at) {
        return this.enabled && this.forestAt(at) != null;
    }

    // ------------------------------------------------------------------ protection

    private boolean admin(Player player) {
        return player.getGameMode() == GameMode.CREATIVE && player.hasPermission("ibeconomy.mine.admin");
    }

    private void keep(Cancellable event, Block block) {
        if (this.enabled && !this.forests.isEmpty() && this.forestAt(block.getLocation()) != null) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlace(BlockPlaceEvent event) {
        if (!this.admin(event.getPlayer())) {
            this.keep(event, event.getBlock());
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDecay(org.bukkit.event.block.LeavesDecayEvent event) {
        this.keep(event, event.getBlock());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBurn(org.bukkit.event.block.BlockBurnEvent event) {
        this.keep(event, event.getBlock());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onSpread(org.bukkit.event.block.BlockIgniteEvent event) {
        this.keep(event, event.getBlock());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onExplode(org.bukkit.event.entity.EntityExplodeEvent event) {
        if (this.enabled && !this.forests.isEmpty()) {
            event.blockList().removeIf(block -> this.forestAt(block.getLocation()) != null);
        }
    }

    /** Топор не снимает кору, лопата не делает тропинки. / An axe doesn't strip bark, a shovel makes no paths. */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onUse(PlayerInteractEvent event) {
        if (!this.enabled || this.forests.isEmpty() || event.getAction() != org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK || event.getClickedBlock() == null || event.getItem() == null) {
            return;
        }
        String name = event.getItem().getType().name();
        if ((name.endsWith("_AXE") || name.endsWith("_SHOVEL") || name.endsWith("_HOE") || name.equals("BONE_MEAL") || name.equals("FLINT_AND_STEEL") || name.equals("FIRE_CHARGE"))
                && !this.admin(event.getPlayer()) && this.forestAt(event.getClickedBlock().getLocation()) != null) {
            event.setUseItemInHand(org.bukkit.event.Event.Result.DENY);
        }
    }

    // ------------------------------------------------------------------ cutting

    @EventHandler(priority = EventPriority.LOWEST)
    public void onChop(BlockBreakEvent event) {
        if (!this.enabled || this.forests.isEmpty()) {
            return;
        }
        Block block = event.getBlock();
        Forest forest = this.forestAt(block.getLocation());
        Player player = event.getPlayer();
        if (forest == null || this.admin(player)) {
            return;
        }
        event.setCancelled(true); // мир не меняется никогда / the world never changes
        Tree tree = forest.byBlock.get(pack(block.getX(), block.getY(), block.getZ()));
        if (tree == null || player.getGameMode() != GameMode.SURVIVAL || this.plugin.extras().bigTools().extra(player)) {
            return;
        }
        this.hit(player, forest, tree, block);
    }

    private void hit(Player player, Forest forest, Tree tree, Block block) {
        Visit visit = this.visit(player);
        long now = System.currentTimeMillis();
        if (this.config.getBoolean("forest.needs-axe", true) && !player.getInventory().getItemInMainHand().getType().name().endsWith("_AXE")) {
            this.bar(player, "zn-need-axe");
            return;
        }
        Long until = visit.resting.get(tree.id);
        if (until != null && until > now) {
            this.bar(player, "zn-resting", "%seconds%", String.valueOf((until - now + 999) / 1000));
            return;
        }
        if (now - visit.lastHit < Math.max(50, this.config.getLong("forest.hit-delay-ms", 250))) {
            return; // автокликер быстрее не нарубит / an auto-clicker is no faster
        }
        visit.lastHit = now;
        if (visit.tree != tree) {
            visit.tree = tree;
            visit.hits = 0;
        }
        visit.hits++;
        int need = Math.max(1, this.config.getInt("forest.hits", 5));
        String name = this.plugin.lang().get(player, "zn-tree-" + tree.kind.toLowerCase(Locale.ROOT));
        if (name.startsWith("zn-tree-")) {
            name = CustomMenus.nice(Menu.material(tree.kind + "_LOG", Material.OAK_LOG)).replace(" log", "");
        }
        if (visit.hits < need) {
            CustomMenus.playSound(player, this.config.getString("forest.hit-sound", "BLOCK_WOOD_BREAK"));
            this.bar(player, "zn-hit", "%tree%", name, "%bar%", Text.color("&a" + "▰".repeat(visit.hits) + "&8" + "▱".repeat(need - visit.hits)),
                    "%hits%", String.valueOf(visit.hits), "%need%", String.valueOf(need));
            return;
        }
        visit.tree = null;
        visit.hits = 0;
        visit.resting.put(tree.id, now + Math.max(0, this.config.getLong("forest.tree-rest-seconds", 0)) * 1000L);
        visit.resting.values().removeIf(end -> end < now);
        this.fall(player, forest, tree);
        double base = this.config.getDouble("forest.pay." + tree.kind, this.config.getDouble("forest.pay.default", 3));
        this.did(player.getUniqueId(), "chop", tree.kind);
        this.earned(player, "forest", base, 1, name);
    }

    /** Дерево падает и вырастает снова — только на экране того, кто рубил. / The tree falls and grows back — only on the cutter's screen. */
    private void fall(Player player, Forest forest, Tree tree) {
        CustomMenus.playSound(player, this.config.getString("forest.fall-sound", "ENTITY_ZOMBIE_BREAK_WOODEN_DOOR"));
        World world = Bukkit.getWorld(forest.world);
        if (world == null) {
            return;
        }
        List<int[]> blocks = new ArrayList<>(tree.logs);
        blocks.addAll(tree.leaves);
        List<int[]> shown = blocks.size() > 600 ? blocks.subList(0, 600) : blocks;
        org.bukkit.block.data.BlockData air = Material.AIR.createBlockData();
        for (int[] at : shown) {
            player.sendBlockChange(new Location(world, at[0], at[1], at[2]), air);
        }
        this.plugin.tasks().playerLater(player, () -> {
            if (player.isOnline() && player.getWorld() == world) {
                for (int[] at : shown) {
                    Location place = new Location(world, at[0], at[1], at[2]);
                    if (world.isChunkLoaded(at[0] >> 4, at[2] >> 4)) {
                        player.sendBlockChange(place, place.getBlock().getBlockData());
                    }
                }
            }
        }, Math.max(1, this.config.getLong("forest.regrow-ticks", 30)));
    }

    // ------------------------------------------------------------------ mines

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMine(BlockBreakEvent event) {
        Player player = event.getPlayer();
        if (!this.enabled || !this.config.getBoolean("mine.enabled", true) || player.getGameMode() != GameMode.SURVIVAL || this.plugin.extras().bigTools().extra(player)) {
            return;
        }
        Mines.Mine mine = this.plugin.extras().mines().at(event.getBlock().getLocation());
        if (mine == null || !mine.copy && !mine.blocks.containsKey(event.getBlock().getType())) {
            return;
        }
        this.earned(player, "mine", this.config.getDouble("mine.pay-per-block", 0), 1, null);
    }

    // ------------------------------------------------------------------ money, levels

    private void load(UUID uuid) {
        Map<String, Progress> map = new ConcurrentHashMap<>();
        for (String kind : List.of("forest", "mine")) {
            Progress progress = new Progress();
            String raw = this.data(uuid, "zone_" + kind);
            if (raw != null && !raw.isBlank()) {
                String[] parts = raw.split(":");
                try {
                    progress.level = Math.max(1, Integer.parseInt(parts[0]));
                    progress.xp = Double.parseDouble(parts[1]);
                    progress.count = Long.parseLong(parts[2]);
                    progress.total = new BigDecimal(parts[3]);
                } catch (RuntimeException broken) {
                    // битая запись — с начала / a broken entry — start over
                }
            }
            map.put(kind, progress);
        }
        String day = this.data(uuid, "zone_day");
        BigDecimal sum = day != null && day.startsWith(today() + ";") ? com.igrobar.ibeconomy.util.Money.parse(day.substring(day.indexOf(';') + 1)) : null;
        this.today.put(uuid, new Object[] {today(), sum == null ? BigDecimal.ZERO : sum});
        this.progress.put(uuid, map);
    }

    private void store(UUID uuid) {
        Map<String, Progress> map = this.progress.get(uuid);
        Object[] day = this.today.get(uuid);
        if (map == null) {
            return;
        }
        map.forEach((kind, p) -> this.data(uuid, "zone_" + kind, p.level + ":" + Math.round(p.xp * 100) / 100.0 + ":" + p.count + ":" + p.total.toPlainString()));
        if (day != null) {
            this.data(uuid, "zone_day", day[0] + ";" + ((BigDecimal) day[1]).toPlainString());
        }
    }

    private double need(String kind, int level) {
        return Math.max(1, this.config.getDouble(kind + ".level.first", 20)) * Math.pow(level, Math.max(1, this.config.getDouble(kind + ".level.power", 1.4)));
    }

    private int bonusEvery(String kind) {
        return Math.max(0, this.config.getInt(kind + ".bonus.every", kind.equals("forest") ? 12 : 250));
    }

    private Currency currencyOf() {
        String id = this.config.getString("currency", "");
        return this.currency(id == null || id.isBlank() ? null : id);
    }

    /** Одно дерево или один блок: деньги, опыт, премия. / One tree or one block: money, XP, the bonus. */
    private void earned(Player player, String kind, double base, double xp, String tree) {
        UUID uuid = player.getUniqueId();
        Map<String, Progress> map = this.progress.get(uuid);
        if (map == null) {
            return; // ещё грузится / still loading
        }
        Progress progress = map.get(kind);
        Visit visit = this.visit(player);
        String group = this.group(uuid);
        if (this.plugin.noIncome(this.currencyOf(), this.currencyOf().storageGroup(group))) {
            // карта без дохода (хаб): деньги пропали бы на её счету / a no-income map (the hub): the money would be stuck there
            this.bar(player, "income-map-off", "%map%", this.plugin.groupDisplayName(group, player));
            return;
        }
        double factor = (1 + (progress.level - 1) * Math.max(0, this.config.getDouble(kind + ".level.pay-percent", 4)) / 100.0)
                * this.plugin.extras().events().earningsMultiplier(group) * this.plugin.extras().boosters().multiplier(uuid, "jobs") * this.plugin.extras().autoBalance().factor("jobs");
        progress.count++;
        UsageStats.touch(kind.equals("forest") ? "Sawmill" : "Mine levels");
        int every = this.bonusEvery(kind);
        boolean bonus = every > 0 && progress.count % every == 0;
        Currency currency = this.currencyOf();
        BigDecimal pay = this.limited(uuid, currency.scale(BigDecimal.valueOf(base * factor)));
        BigDecimal extra = bonus ? this.limited(uuid, currency.scale(BigDecimal.valueOf(this.config.getDouble(kind + ".bonus.money", 25) * factor))) : BigDecimal.ZERO;
        BigDecimal sum = pay.add(extra);
        if (sum.signum() > 0) {
            progress.total = progress.total.add(sum);
            visit.income = visit.income.add(sum);
            String storage = currency.storageGroup(group);
            if (visit.pendingGroup != null && !visit.pendingGroup.equals(storage)) {
                this.flush(uuid, visit);
            }
            visit.pendingGroup = storage;
            visit.pending = visit.pending.add(sum);
        }
        int max = Math.max(1, this.config.getInt(kind + ".level.max", 30));
        progress.xp += xp;
        boolean up = false;
        while (progress.level < max && progress.xp >= this.need(kind, progress.level)) {
            progress.xp -= this.need(kind, progress.level);
            progress.level++;
            up = true;
        }
        if (up) {
            this.send(player, "zn-level-up", "%zone%", this.plugin.lang().get(player, "zn-" + kind), "%level%", String.valueOf(progress.level));
            CustomMenus.playSound(player, "ENTITY_PLAYER_LEVELUP");
        }
        if (tree != null) {
            boolean full = pay.signum() <= 0 && base > 0;
            this.bar(player, full ? "zn-day-limit" : every > 0 ? "zn-paid" : "zn-paid-only", "%amount%", currency.format(pay), "%left%", String.valueOf(every - progress.count % Math.max(1, every)));
        }
        if (bonus && extra.signum() > 0) {
            this.send(player, "zn-bonus-paid", "%amount%", currency.format(extra));
            CustomMenus.playSound(player, "ENTITY_EXPERIENCE_ORB_PICKUP");
        }
        long now = System.currentTimeMillis();
        if (now - visit.flushed > 10_000L) {
            this.flush(uuid, visit);
        }
    }

    /** Сколько из суммы ещё можно сегодня (daily-limit). / How much of the sum still fits today (daily-limit). */
    private BigDecimal limited(UUID uuid, BigDecimal amount) {
        BigDecimal limit = this.money("daily-limit", "30000");
        Object[] day = this.today.computeIfAbsent(uuid, key -> new Object[] {today(), BigDecimal.ZERO});
        if (!today().equals(day[0])) {
            day[0] = today();
            day[1] = BigDecimal.ZERO;
        }
        BigDecimal fits = limit.signum() <= 0 ? amount : amount.min(limit.subtract((BigDecimal) day[1]).max(BigDecimal.ZERO));
        day[1] = ((BigDecimal) day[1]).add(fits);
        return fits;
    }

    /** Накопленное — на счёт: раз в 10 секунд, а не за каждое дерево, чтобы не засорять историю. / Pay what has piled up: every 10 s, not per tree. */
    private void flush(UUID uuid, Visit visit) {
        BigDecimal amount = visit.pending;
        String group = visit.pendingGroup;
        visit.pending = BigDecimal.ZERO;
        visit.flushed = System.currentTimeMillis();
        if (amount.signum() > 0 && group != null) {
            visit.quietUntil = visit.flushed + 1000L;
            this.accounts().deposit(uuid, this.currencyOf(), group, amount, TxType.JOB, "zones", null, "mine and forest");
        }
    }

    /** Выплата зоны идёт прямо сейчас: своя строка уже показана. / The zone is paying right now: its own line is already shown. */
    boolean quiet(UUID uuid) {
        Visit visit = this.visits.get(uuid);
        return visit != null && System.currentTimeMillis() < visit.quietUntil;
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().async(() -> this.load(player.getUniqueId()));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.gone(event.getPlayer().getUniqueId());
    }

    private void gone(UUID uuid) {
        Visit visit = this.visits.remove(uuid);
        if (visit != null) {
            this.flush(uuid, visit);
        }
        this.plugin.tasks().async(() -> {
            this.store(uuid);
            this.progress.remove(uuid);
            this.today.remove(uuid);
        });
    }

    @Override
    public void minute() {
        this.visits.forEach((uuid, visit) -> {
            this.flush(uuid, visit);
            this.store(uuid);
        });
    }

    void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
        }
        this.visits.forEach((uuid, visit) -> {
            this.flush(uuid, visit);
            Player player = Bukkit.getPlayer(uuid);
            if (visit.board != null && player != null) {
                visit.board.close(player);
            }
        });
        this.progress.keySet().forEach(this::store);
    }

    // ------------------------------------------------------------------ inside a zone

    private Visit visit(Player player) {
        return this.visits.computeIfAbsent(player.getUniqueId(), key -> new Visit());
    }

    private void bar(Player player, String key, Object... placeholders) {
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(this.plugin.lang().get(player, key, placeholders)));
    }

    private void tick() {
        if (this.forests.isEmpty() && this.plugin.extras().mines().count() == 0) {
            return;
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.plugin.tasks().player(player, () -> this.check(player));
        }
    }

    private void check(Player player) {
        if (!player.isOnline()) {
            return;
        }
        Location at = player.getLocation();
        String kind = "";
        String name = "";
        for (Forest forest : this.forests.values()) {
            if (forest.contains(at, 1, 3)) {
                kind = "forest";
                name = forest.name;
            }
        }
        if (kind.isEmpty() && this.config.getBoolean("mine.enabled", true)) {
            Mines.Mine mine = this.plugin.extras().mines().near(at, 2, 5);
            if (mine != null) {
                kind = "mine";
                name = mine.name;
            }
        }
        Visit visit = this.visits.get(player.getUniqueId());
        if (kind.isEmpty()) {
            if (visit != null && !visit.kind.isEmpty()) {
                this.leave(player);
            }
            return;
        }
        visit = visit == null ? this.visit(player) : visit;
        if (!visit.kind.equals(kind) || !visit.name.equals(name)) {
            // вернулся быстро — доход посещения не сбрасывается / came back quickly — the visit's income stays
            if (!visit.kind.isEmpty() && !visit.kind.equals(kind) || System.currentTimeMillis() - visit.left > 60_000L) {
                visit.income = BigDecimal.ZERO;
            }
            visit.kind = kind;
            visit.name = name;
            if (visit.board != null) {
                visit.board.close(player);
                visit.board = null;
            }
        }
        if (this.config.getString("board.mode", "own").equalsIgnoreCase("own") && this.config.getBoolean(kind + ".board.enabled", true)) {
            if (visit.board == null) {
                visit.board = ZoneBoard.open(player);
            }
            if (visit.board != null) {
                visit.board.show(player, this.line(player, visit, this.config.getString(kind + ".board.title", "")), this.lines(player, visit));
            }
        }
    }

    private void leave(Player player) {
        Visit visit = this.visits.get(player.getUniqueId());
        if (visit == null) {
            return;
        }
        this.flush(player.getUniqueId(), visit);
        visit.kind = "";
        visit.name = "";
        visit.left = System.currentTimeMillis();
        visit.tree = null;
        if (visit.board != null) {
            visit.board.close(player);
            visit.board = null;
        }
        this.plugin.tasks().async(() -> this.store(player.getUniqueId()));
    }

    /** Строки табло; пустой сайт — нет ни его строки, ни пустой перед ней. / Sidebar lines; no site — neither its line nor the blank one before it. */
    private List<String> lines(Player player, Visit visit) {
        List<String> out = new ArrayList<>();
        boolean site = !Look.site(this.plugin, "zone-board").isEmpty();
        for (String line : this.config.getStringList(visit.kind + ".board.lines")) {
            if (line.contains("%site%") && !site) {
                if (!out.isEmpty() && out.get(out.size() - 1).isBlank()) {
                    out.remove(out.size() - 1);
                }
                continue;
            }
            out.add(this.line(player, visit, line));
        }
        return out.size() > 15 ? out.subList(0, 15) : out;
    }

    private String line(Player player, Visit visit, String raw) {
        String text = raw;
        for (String key : List.of("level", "bar", "percent", "income", "bonus", "reset", "left", "xp", "need", "name", "today")) {
            if (text.contains("%" + key + "%")) {
                text = text.replace("%" + key + "%", this.value(player.getUniqueId(), visit, key, this.plugin.lang().languageOf(player)));
            }
        }
        text = text.replace("%site%", Look.site(this.plugin, "zone-board"));
        return this.plugin.extras().customMenus().text(player, text);
    }

    /** Ведёт ли плагин уровни в шахтах (mine) или в лесу (forest). / Whether the plugin keeps levels in mines (mine) or in the forest (forest). */
    boolean levels(String kind) {
        return this.enabled && (kind.equals("forest") || this.config.getBoolean("mine.enabled", true));
    }

    /** Уровень и всё, что с ним: не зависит от того, где стоит игрок. / The level and all about it: doesn't depend on where the player stands. */
    private String own(UUID uuid, String kind, String key) {
        Progress progress = this.progress.getOrDefault(uuid, Map.of()).get(kind);
        progress = progress == null ? new Progress() : progress; // ещё грузится / still loading
        double need = this.need(kind, progress.level);
        boolean top = progress.level >= Math.max(1, this.config.getInt(kind + ".level.max", 30));
        int percent = top ? 100 : (int) Math.max(0, Math.min(100, Math.floor(progress.xp * 100 / need)));
        return switch (key) {
            case "level" -> String.valueOf(progress.level);
            case "percent" -> String.valueOf(percent);
            case "bar" -> {
                int width = Math.max(4, Math.min(30, this.config.getInt("board.bar-width", 10)));
                int lit = percent * width / 100;
                yield Text.color(this.config.getString("board.bar-on", "&e") + "■".repeat(lit) + this.config.getString("board.bar-off", "&8") + "■".repeat(width - lit));
            }
            case "xp" -> String.valueOf(Math.round(progress.xp));
            case "need" -> String.valueOf(Math.round(need));
            case "count" -> String.valueOf(progress.count);
            case "total" -> this.currencyOf().format(progress.total);
            default -> null;
        };
    }

    private String value(UUID uuid, Visit visit, String key, String language) {
        Progress progress = this.progress.getOrDefault(uuid, Map.of()).get(visit.kind);
        if (progress == null) {
            return "";
        }
        String own = this.own(uuid, visit.kind, key);
        if (own != null) {
            return own;
        }
        Currency currency = this.currencyOf();
        return switch (key) {
            case "income" -> currency.format(visit.income);
            case "today" -> currency.format((BigDecimal) this.today.getOrDefault(uuid, new Object[] {"", BigDecimal.ZERO})[1]);
            case "bonus" -> {
                int every = this.bonusEvery(visit.kind);
                yield every == 0 ? "-" : progress.count % every + "/" + every;
            }
            case "name" -> visit.name;
            case "reset" -> {
                long left = visit.kind.equals("mine") ? this.plugin.extras().mines().untilReset(visit.name) : -1;
                yield left < 0 ? "-" : Look.time(this.plugin, Bukkit.getPlayer(uuid), left);
            }
            case "left" -> {
                String value = visit.kind.equals("mine") ? this.plugin.extras().mines().placeholder(null, "mine_" + visit.name + "_left") : "";
                yield value == null ? "" : value;
            }
            default -> "";
        };
    }

    /**
     * zone — mine, forest или пусто; zone_name, zone_level, zone_bar, zone_percent, zone_xp, zone_need, zone_income, zone_today, zone_bonus,
     * zone_reset, zone_left. zone_forest_level, zone_mine_level (_percent, _bar, _xp, _need, _count, _total) — где угодно. / zone — mine, forest or
     * empty; the rest are values of the current zone; zone_forest_level, zone_mine_level (and _percent, _bar, _xp, _need, _count, _total) — anywhere.
     */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null) {
            return null;
        }
        if (params.startsWith("zone_forest_") || params.startsWith("zone_mine_")) {
            String kind = params.startsWith("zone_mine_") ? "mine" : "forest";
            String own = this.own(player.getUniqueId(), kind, params.substring(kind.length() + 6));
            return own == null ? "" : own;
        }
        if (!params.equals("zone") && !params.startsWith("zone_")) {
            return null;
        }
        Visit visit = this.visits.get(player.getUniqueId());
        if (visit == null || visit.kind.isEmpty()) {
            return "";
        }
        return params.equals("zone") ? visit.kind : this.value(player.getUniqueId(), visit, params.substring(5), this.plugin.lang().serverLanguage());
    }

}

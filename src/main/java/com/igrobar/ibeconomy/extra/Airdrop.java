package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

/**
 * 1.6.0: аирдроп (events/airdrop.yml): ящик падает в случайное место карты, координаты в чате, над ним таймер; открылся — берёт кто успел. Потом место
 * становится как было. / An airdrop: a crate lands at a random place of the map, the coordinates go to the chat, a timer stands above it; once it opens,
 * whoever is there takes the things. Then the place becomes what it was.
 */
public class Airdrop extends MapEvent {
    static final String FILE = "airdrop.yml";

    /** Ящик на карте. / A crate on a map. */
    static final class Crate implements InventoryHolder {
        /** Один ящик на ключ: карта, а у сундука смерти — арена. / One crate per key: a map, for the death chest — an arena. */
        final String key;
        final String group;
        final Location at;
        final long opens;
        final long ends;
        final List<ItemStack> items;
        /** Вид: название и блок. / The kind: the name and the block. */
        final String name;
        final Material box;
        BlockData before;
        TextDisplay label;
        org.bukkit.entity.Interaction click;
        BlockDisplay falling;
        com.igrobar.ibeconomy.platform.Tasks.Handle timer;
        Pointer pointer;
        Inventory inventory;
        boolean landed;
        boolean told;
        boolean over;
        int missing;
        String last = "";

        Crate(String key, String group, Location at, long opens, long ends, List<ItemStack> items, String name, Material box) {
            this.key = key;
            this.group = group;
            this.at = at;
            this.opens = opens;
            this.ends = ends;
            this.items = items;
            this.name = name;
            this.box = box;
        }

        @Override
        public Inventory getInventory() {
            return this.inventory;
        }

        Block block() {
            return this.at.getBlock();
        }
    }

    private final Map<String, Crate> crates = new ConcurrentHashMap<>();
    private final Map<UUID, Long> called = new ConcurrentHashMap<>();
    /** Что падало на карте в прошлый раз: подряд одно и то же не падает. / What fell on the map last time: never the same twice in a row. */
    private final Map<String, String> before = new ConcurrentHashMap<>();
    private boolean restored;

    public Airdrop(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "airdrop";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    String kind() {
        return "airdrop";
    }

    @Override
    protected void reloaded() {
        this.older();
        super.reloaded();
        if (!this.restored) {
            this.restored = true;
            this.plugin.tasks().globalLater(this::restore, 40L);
        }
    }

    // ------------------------------------------------------------------ kinds

    public List<String> ids() {
        ConfigurationSection list = this.config.getConfigurationSection("list");
        return list == null ? List.of() : list.getKeys(false).stream().filter(id -> list.isConfigurationSection(id) && list.getBoolean(id + ".enabled", true)).toList();
    }

    /** Названный вид, иначе случайный по весу, но не тот, что был. / The named kind, else a random one by weight, but not the last one. */
    private ConfigurationSection kind(String group, String what) {
        ConfigurationSection list = this.config.getConfigurationSection("list");
        if (list != null && what != null && !what.isBlank() && list.isConfigurationSection(what)) {
            return list.getConfigurationSection(what);
        }
        List<String> ids = new java.util.ArrayList<>(this.ids());
        if (ids.size() > 1) {
            ids.remove(this.before.get(group));
        }
        ids.removeIf(id -> ids.size() > 1 && list.getDouble(id + ".weight", 10) <= 0);
        double all = ids.stream().mapToDouble(id -> Math.max(0, list.getDouble(id + ".weight", 10))).sum();
        double at = java.util.concurrent.ThreadLocalRandom.current().nextDouble() * all;
        for (String id : ids) {
            at -= Math.max(0, list.getDouble(id + ".weight", 10));
            if (at < 0) {
                return list.getConfigurationSection(id);
            }
        }
        return ids.isEmpty() ? null : list.getConfigurationSection(ids.get(0));
    }

    private String name(Crate crate, CommandSender viewer) {
        return Text.color(this.plugin.extras().shop().localize(crate.name, viewer));
    }

    /** Всем на карте, название вида — на языке каждого. / To everyone on the map, the kind's name in each one's language. */
    private void sayKind(Crate crate, String key, Object... values) {
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (crate.group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                List<Object> all = new java.util.ArrayList<>(List.of(values));
                all.addAll(List.of("%name%", this.name(crate, online)));
                this.send(online, key, all.toArray());
            }
        }
    }

    /** Пробные сборки 1.6.0: аирдроп был один. Его вещи становятся первым видом, остальные добавляются. / The test builds of 1.6.0: there was one airdrop. Its items become the first kind, the rest are added. */
    protected void older() {
        this.oldKinds();
        this.mystic();
    }

    /** 1.6.0, один раз: мистический сундук трёх уровней — в уже созданный файл. Удалили — не вернётся. / Once: the mystic chest of three levels goes to an existing file. Deleted — it doesn't come back. */
    private void mystic() {
        File file = this.plugin.file(FILE);
        try (java.io.InputStream in = this.plugin.getResource(FILE)) {
            String text = file.isFile() && in != null ? DataFile.read(file) : MYSTIC;
            if (text.contains(MYSTIC) || !this.config.isConfigurationSection("list")) {
                return;
            }
            ConfigurationSection fresh = YamlConfiguration.loadConfiguration(new java.io.InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8)).getConfigurationSection("list");
            for (String id : List.of("mystic", "mystic-rich", "mystic-elite")) {
                ConfigurationSection one = fresh == null || this.config.isSet("list." + id) ? null : fresh.getConfigurationSection(id);
                for (String key : one == null ? List.<String>of() : new java.util.ArrayList<>(one.getKeys(false))) {
                    text = text == null ? null : YamlCards.set(text, one.get(key), List.of("list", id, key));
                }
            }
            if (text == null) {
                return;
            }
            text = text.stripTrailing() + "\n" + MYSTIC + "\n";
            YamlConfiguration yaml = new YamlConfiguration();
            yaml.loadFromString(text);
            DataFile.save(this.plugin, file, text);
            this.config = yaml;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException | RuntimeException exception) {
            this.plugin.getLogger().warning("airdrop.yml: " + exception.getMessage());
        }
    }

    private static final String MYSTIC = "# 1.6.0: + mystic";

    private void oldKinds() {
        File file = this.plugin.file(FILE);
        if (!file.isFile() || this.config.isSet("list")) {
            return;
        }
        try (java.io.InputStream in = this.plugin.getResource(FILE)) {
            if (in == null) {
                return;
            }
            String sample = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8).replace("\r\n", "\n");
            String text = DataFile.read(file).replace("\r\n", "\n");
            if (!text.endsWith("\n")) {
                text += "\n";
            }
            String kinds = sample.substring(sample.indexOf("# Виды аирдропа"), sample.indexOf("# Игрок сам вызывает"));
            java.util.regex.Matcher items = java.util.regex.Pattern.compile("(?m)^items:[ \\t]*\\n((?:[ \\t]*-[^\\n]*\\n|[ \\t]+[^\\n]*\\n)+)").matcher(text);
            if (items.find()) {
                String own = items.group(1).stripTrailing().stripIndent().indent(6);
                kinds = kinds.replaceFirst("(?s)(  common:.*?    items:\\n).*?(  war:)", "$1" + java.util.regex.Matcher.quoteReplacement(own) + "$2");
            }
            kinds = kinds.replaceFirst("block: CHEST", "block: " + java.util.regex.Matcher.quoteReplacement(Menu.material(this.config.getString("block"), Material.CHEST).name()))
                    .replaceFirst("max-items: 9", "max-items: " + Math.max(1, Math.min(27, this.config.getInt("max-items", 9))));
            text = text.replaceAll("(?m)^items:[^\\n]*\\n(?:[ \\t]*-[^\\n]*\\n|[ \\t]+[^\\n]*\\n)*", "").replaceAll("(?m)^(block|max-items):[^\\n]*\\n", "")
                    .replaceAll("(?m)^# (Блок ящика|Сколько вещей лежит|Что может лежать|What may be inside)[^\\n]*\\n", "");
            int at = text.indexOf("# Игрок сам вызывает");
            at = at < 0 ? text.indexOf("\ncall:") + 1 : at;
            String next = at <= 0 ? text.stripTrailing() + "\n\n" + kinds : text.substring(0, at).stripTrailing() + "\n\n" + kinds + text.substring(at);
            YamlConfiguration yaml = new YamlConfiguration();
            yaml.loadFromString(next);
            DataFile.save(this.plugin, file, next);
            this.config = yaml;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException | RuntimeException exception) {
            this.plugin.getLogger().warning("airdrop.yml: " + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------ life of a crate

    @Override
    boolean live(String group) {
        return this.crates.values().stream().anyMatch(crate -> crate.group.equalsIgnoreCase(group));
    }

    // ------------------------------------------------------------------ what the death chest does its own way

    /** Файл, где записано, что было на месте ящика. / The file that says what was in the crate's place. */
    protected String data() {
        return "events-data.yml";
    }

    protected String word(String key) {
        return "ad-" + key;
    }

    protected String where(Crate crate, CommandSender viewer) {
        return this.config.getBoolean("tell-place", true) ? Spot.words(crate.at) : "?";
    }

    protected int height(Crate crate) {
        return 40;
    }

    protected boolean stays(Crate crate) {
        return true;
    }

    protected boolean mayTake(Player player, Crate crate) {
        return true;
    }

    protected String title() {
        return "ad-title";
    }

    protected void got(Player player) {
        this.did(player.getUniqueId(), "airdrop", null);
    }

    Crate crate(String key) {
        return this.crates.get(key);
    }

    boolean any() {
        return !this.crates.isEmpty();
    }

    @Override
    String now(String group, CommandSender viewer) {
        List<String> lines = this.crates.values().stream().filter(crate -> crate.group.equalsIgnoreCase(group)).map(crate -> {
            long left = crate.opens - System.currentTimeMillis();
            String where = this.where(crate, viewer);
            return left > 0 ? this.text(viewer, "ad-now-closed", "%name%", this.name(crate, viewer), "%where%", where, "%time%", clock(left)) : this.text(viewer, "ad-now-open", "%name%", this.name(crate, viewer), "%where%", where);
        }).toList();
        return lines.isEmpty() ? null : String.join("\n", lines);
    }

    static String clock(long millis) {
        long seconds = Math.max(0, millis + 999) / 1000;
        return seconds >= 3600 ? String.format("%d:%02d:%02d", seconds / 3600, seconds / 60 % 60, seconds % 60) : String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    @Override
    void start(String group, String what, CommandSender by) {
        World world = this.world(group);
        if (world == null || this.live(group) || !this.searching.add(group)) {
            return;
        }
        this.search(group, world, world.getSpawnLocation(), this.config.getDouble("min-distance", 100), this.config.getDouble("max-distance", 1500), place -> {
            this.searching.remove(group);
            if (place == null) {
                this.later(group, 300_000L);
                if (by != null) {
                    this.send(by, "mx-no-place");
                }
                return;
            }
            this.drop(group, group, place, what, by);
        });
    }

    protected void drop(String key, String group, Location place, String what, CommandSender by) {
        long now = System.currentTimeMillis();
        long wait = Math.max(0, this.config.getLong("open-after-seconds", 300)) * 1000L;
        ConfigurationSection kind = this.kind(key, what);
        int most = kind == null ? 1 : Math.max(1, Math.min(27, kind.getInt("max-items", 9)));
        List<ItemStack> items = kind == null ? List.of() : Loot.roll(kind.getList("items", List.of()), Math.min(most, kind.getInt("min-items", 5)), most);
        if (items.isEmpty()) {
            if (by != null) {
                this.send(by, this.word("no-items"));
            }
            return;
        }
        Crate crate = new Crate(key, group, place.getBlock().getLocation(), now + wait, now + wait + Math.max(1, this.config.getLong("stay-minutes", 10)) * 60_000L, items, kind.getString("name", kind.getName()), box(kind.getString("block")));
        if (this.crates.putIfAbsent(key, crate) != null) {
            return;
        }
        this.before.put(key, kind.getName());
        this.hold(crate, true);
        boolean tell = this.config.getBoolean("tell-place", true);
        if (by instanceof Player caller && !caller.hasPermission("ibeconomy.admin")) {
            this.sayMap(group, "ad-called", "%player%", caller.getName());
        }
        this.sayKind(crate, this.word(tell ? "falls" : "falls-hidden"), "%where%", this.where(crate, Bukkit.getConsoleSender()), "%x%", String.valueOf(place.getBlockX()), "%y%", String.valueOf(place.getBlockY()), "%z%", String.valueOf(place.getBlockZ()),
                "%world%", place.getWorld().getName(), "%time%", clock(wait));
        this.lead(crate);
        this.fall(crate, this.height(crate));
    }

    /** Как его найти: компас игрокам, телепорт админам. / How to find it: a compass for players, a teleport for admins. */
    protected void lead(Crate crate) {
        long wait = Math.max(1, crate.opens - System.currentTimeMillis());
        long stay = Math.max(1, crate.ends - crate.opens);
        crate.pointer = this.pointer(crate.group, crate.at.clone().add(0.5, 0, 0.5), "YELLOW", () -> {
            long left = crate.opens - System.currentTimeMillis();
            return left > 0 ? left / (double) wait : (crate.ends - System.currentTimeMillis()) / (double) stay;
        }, (player, compass, distance) -> {
            long left = crate.opens - System.currentTimeMillis();
            return this.text(player, left > 0 ? "ad-bar" : "ad-bar-open", "%name%", this.name(crate, player), "%compass%", compass, "%distance%", distance, "%time%", clock(left > 0 ? left : crate.ends - System.currentTimeMillis()));
        });
        this.guide(crate.group, crate.at);
    }

    @Override
    Location place(String group) {
        return this.crates.values().stream().filter(crate -> crate.group.equalsIgnoreCase(group)).map(crate -> crate.at.clone().add(0.5, 0, 0.5)).findFirst().orElse(null);
    }

    /** Чанк загружен, пока ящик есть: иначе, когда рядом никого, пропала бы надпись над ним. / The chunk stays loaded while the crate is there: otherwise the label above it would be gone when nobody is near. */
    private void hold(Crate crate, boolean on) {
        try {
            if (on) {
                crate.at.getWorld().addPluginChunkTicket(crate.at.getBlockX() >> 4, crate.at.getBlockZ() >> 4, this.plugin);
            } else {
                crate.at.getWorld().removePluginChunkTicket(crate.at.getBlockX() >> 4, crate.at.getBlockZ() >> 4, this.plugin);
            }
        } catch (RuntimeException | LinkageError exception) {
            // ядро не умеет или сервер останавливается: надпись вернёт tick / the server can't or is stopping: tick brings the label back
        }
    }

    private static Material box(String name) {
        Material type = Menu.material(name, Material.CHEST);
        return type.isBlock() && type.isSolid() ? type : Material.CHEST;
    }

    /** Ящик спускается с неба. / The crate comes down from the sky. */
    private void fall(Crate crate, int height) {
        if (crate.over) {
            return;
        }
        Location top = crate.at.clone().add(0, height, 0);
        try {
            if (crate.falling == null && height > 0) {
                BlockData look = crate.box.createBlockData();
                crate.falling = top.getWorld().spawn(top, BlockDisplay.class, spawned -> {
                    spawned.setPersistent(false);
                    spawned.setBlock(look);
                    spawned.setViewRange(3f);
                    spawned.setTeleportDuration(4);
                });
            }
        } catch (RuntimeException | LinkageError exception) {
            height = 0; // дисплея нет — ящик просто появляется / no display — the crate just appears
        }
        if (height <= 0) {
            this.land(crate);
            return;
        }
        if (crate.falling != null) {
            if (com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
                crate.falling.teleportAsync(top);
            } else {
                crate.falling.teleport(top);
            }
        }
        effect(top.clone().add(0.5, 1.2, 0.5), Particle.CLOUD, 6, 0.3);
        int next = height - 1;
        this.plugin.tasks().locationLater(crate.at, () -> this.fall(crate, next), 4L);
    }

    private void land(Crate crate) {
        remove(crate.falling);
        crate.falling = null;
        Block block = crate.block();
        crate.before = block.getBlockData();
        this.keep(crate, true);
        block.setType(crate.box, false);
        crate.landed = true;
        sound(crate.at, "entity.generic.explode", 2f);
        effect(crate.at.clone().add(0.5, 1, 0.5), Particle.CLOUD, 40, 0.6);
        this.sign(crate);
        crate.timer = this.plugin.tasks().globalTimer(() -> this.plugin.tasks().location(crate.at, () -> this.tick(crate)), 1L, 20L);
    }

    private void sign(Crate crate) {
        remove(crate.label);
        remove(crate.click);
        crate.click = DisplayUtil.clickBox(crate.at, this.key, "airdrop-click");
        crate.last = "";
        crate.label = label(crate.at.clone().add(0.5, 1.5, 0.5), " ", this.key, "airdrop");
        if (crate.label != null) {
            crate.label.setSeeThrough(true); // видно и сквозь деревья / seen through the trees too
            crate.label.setViewRange(3f);
        }
    }

    private void tick(Crate crate) {
        if (crate.over) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now >= crate.ends || !this.stays(crate)) {
            this.finish(crate, this.word("gone"));
            return;
        }
        boolean open = now >= crate.opens;
        if (open && !crate.told) {
            crate.told = true;
            this.sayKind(crate, this.word("open"), "%where%", this.where(crate, Bukkit.getConsoleSender()), "%x%", String.valueOf(crate.at.getBlockX()), "%y%", String.valueOf(crate.at.getBlockY()), "%z%", String.valueOf(crate.at.getBlockZ()));
            sound(crate.at, "block.chest.open", 2f);
        }
        String text = this.text(Bukkit.getConsoleSender(), open ? "ad-label-open" : "ad-label", "%name%", this.name(crate, Bukkit.getConsoleSender()), "%time%", clock((open ? crate.ends : crate.opens) - now));
        if ((crate.label == null || !crate.label.isValid()) && ++crate.missing > 2 && crate.at.getWorld().isChunkLoaded(crate.at.getBlockX() >> 4, crate.at.getBlockZ() >> 4)) {
            crate.missing = 0;
            this.sign(crate); // надпись пропала вместе с чанком — вот она снова / the label went away with the chunk — here it is again
        }
        if (crate.label != null && !text.equals(crate.last)) {
            crate.label.setText(text);
            crate.last = text;
        }
        if (this.config.getBoolean("beam", true)) {
            for (int i = 2; i < 24; i += 2) {
                effect(crate.at.clone().add(0.5, i, 0.5), Particle.END_ROD, 1, 0.05);
            }
        }
    }

    /** null — молча. / null — silently. */
    private void finish(Crate crate, String message, Object... values) {
        if (crate.over) {
            return;
        }
        crate.over = true;
        this.crates.remove(crate.key, crate);
        if (crate.timer != null) {
            crate.timer.cancel();
        }
        if (crate.inventory != null) {
            List.copyOf(crate.inventory.getViewers()).forEach(viewer -> viewer.closeInventory());
        }
        if (crate.pointer != null) {
            crate.pointer.stop();
        }
        remove(crate.label);
        remove(crate.click);
        remove(crate.falling);
        this.hold(crate, false);
        if (crate.landed && crate.before != null) {
            crate.block().setBlockData(crate.before, false);
        }
        this.keep(crate, false);
        if (message != null) {
            this.sayMap(crate.group, message, values);
        }
    }

    @Override
    void stop(String group) {
        List.copyOf(this.crates.values()).stream().filter(crate -> crate.group.equalsIgnoreCase(group)).forEach(crate -> this.end(crate.key));
    }

    @Override
    void shutdown() {
        List.copyOf(this.crates.keySet()).forEach(this::end);
    }

    void end(String key) {
        Crate crate = this.crates.get(key);
        if (crate == null) {
            return;
        }
        if (this.plugin.isEnabled() && com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
            this.plugin.tasks().location(crate.at, () -> this.finish(crate, this.word("gone")));
        } else {
            this.finish(crate, this.plugin.isEnabled() ? this.word("gone") : null);
        }
    }

    // ------------------------------------------------------------------ after a crash

    /** Что было на месте ящика — чтобы вернуть и после падения сервера. / What was in the crate's place — to put it back even after a crash. */
    private synchronized void keep(Crate crate, boolean on) {
        File file = this.plugin.file(this.data());
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        String path = "airdrop." + crate.key;
        yaml.set(path, null);
        if (on) {
            yaml.set(path + ".at", Spot.write(crate.at));
            yaml.set(path + ".block", crate.before == null ? "minecraft:air" : crate.before.getAsString());
            yaml.set(path + ".crate", crate.box.name());
        }
        DataFile.save(this.plugin, file, yaml.saveToString());
    }

    private void restore() {
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.plugin.file(this.data()));
        var all = yaml.getConfigurationSection("airdrop");
        for (String group : all == null ? List.<String>of() : List.copyOf(all.getKeys(false))) {
            Location at = Spot.read(all.getString(group + ".at"));
            String was = all.getString(group + ".block", "minecraft:air");
            String crate = all.getString(group + ".crate", "CHEST");
            if (at == null || this.crates.containsKey(group)) {
                continue;
            }
            this.plugin.tasks().location(at, () -> {
                if (at.getBlock().getType().name().equals(crate)) {
                    at.getBlock().setBlockData(Bukkit.createBlockData(was), false);
                }
                this.keep(new Crate(group, group, at, 0, 0, List.of(), "", Material.CHEST), false);
            });
        }
    }

    // ------------------------------------------------------------------ players

    private Crate at(Block block) {
        for (Crate crate : this.crates.values()) {
            if (crate.landed && block.getX() == crate.at.getBlockX() && block.getY() == crate.at.getBlockY() && block.getZ() == crate.at.getBlockZ() && block.getWorld().equals(crate.at.getWorld())) {
                return crate;
            }
        }
        return null;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onUse(PlayerInteractEvent event) {
        if (this.crates.isEmpty() || event.getClickedBlock() == null || event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        Crate crate = this.at(event.getClickedBlock());
        if (crate == null) {
            return;
        }
        event.setCancelled(true);
        if (event.getHand() != EquipmentSlot.OFF_HAND) {
            this.open(event.getPlayer(), crate);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onUseArea(org.bukkit.event.player.PlayerInteractEntityEvent event) {
        for (Crate crate : this.crates.values()) {
            if (crate.click != null && crate.click.equals(event.getRightClicked())) {
                event.setCancelled(true);
                if (event.getHand() != EquipmentSlot.OFF_HAND) {
                    this.open(event.getPlayer(), crate);
                }
                return;
            }
        }
    }

    private void open(Player player, Crate crate) {
        long left = crate.opens - System.currentTimeMillis();
        if (left > 0) {
            this.send(player, "ad-wait", "%time%", clock(left));
            return;
        }
        if (!this.mayTake(player, crate) || this.blocked(player)) {
            return;
        }
        if (crate.inventory == null) {
            WindowLooks looks = this.plugin.extras().windowLooks();
            crate.inventory = Bukkit.createInventory(crate, 45, looks.title(player, "airdrop", this.title()));
            for (int slot = 0; slot < 45; slot++) {
                ItemStack pane = looks.pane(player, "airdrop", slot, 5);
                if (pane != null) {
                    crate.inventory.setItem(slot, pane);
                }
            }
            int[] slots = slots(crate.items.size());
            for (int i = 0; i < slots.length; i++) {
                crate.inventory.setItem(slots[i], crate.items.get(i));
            }
        }
        player.openInventory(crate.inventory);
    }

    /** Вещи по центру трёх средних рядов. / Items centred in the three middle rows. */
    static int[] slots(int count) {
        int[] all = new int[Math.min(27, count)];
        int rows = (all.length + 8) / 9;
        int first = rows <= 1 ? 2 : 1;
        for (int i = 0; i < all.length; i++) {
            int row = i / 9;
            int here = Math.min(9, all.length - row * 9);
            all[i] = (first + row) * 9 + (9 - here) / 2 + i % 9;
        }
        return all;
    }

    private static boolean loot(Crate crate, int slot) {
        for (int one : slots(crate.items.size())) {
            if (one == slot) {
                return true;
            }
        }
        return false;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getView().getTopInventory().getHolder() instanceof Crate crate)) {
            return;
        }
        event.setCancelled(true);
        int slot = event.getRawSlot();
        if (!(event.getWhoClicked() instanceof Player player) || crate.over || slot < 0 || slot >= 45 || !loot(crate, slot)) {
            return;
        }
        ItemStack item = crate.inventory.getItem(slot);
        if (item == null || item.getType() == Material.AIR) {
            return;
        }
        crate.inventory.setItem(slot, null); // сначала убрать, потом отдать: двое не возьмут одно и то же / remove first, then give: two can't take the same
        this.plugin.extras().dupeWatch().explain(player.getUniqueId(), item);
        for (ItemStack rest : player.getInventory().addItem(item).values()) {
            crate.inventory.setItem(slot, rest); // места нет — остаток лежит дальше / no room — the rest stays
            this.send(player, "ad-full");
        }
        sound(player.getLocation(), "entity.item.pickup", 0.6f);
        for (int one : slots(crate.items.size())) {
            ItemStack left = crate.inventory.getItem(one);
            if (left != null && left.getType() != Material.AIR) {
                return;
            }
        }
        this.got(player);
        this.plugin.tasks().locationLater(crate.at, () -> this.finish(crate, this.word("taken"), "%player%", player.getName()), 1L);
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {
        if (event.getView().getTopInventory().getHolder() instanceof Crate) {
            event.setCancelled(true);
        }
    }

    // ------------------------------------------------------------------ the crate can't be broken

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBreak(BlockBreakEvent event) {
        if (!this.crates.isEmpty() && this.at(event.getBlock()) != null) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onExplode(EntityExplodeEvent event) {
        if (!this.crates.isEmpty()) {
            event.blockList().removeIf(block -> this.at(block) != null);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlast(BlockExplodeEvent event) {
        if (!this.crates.isEmpty()) {
            event.blockList().removeIf(block -> this.at(block) != null);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPiston(BlockPistonExtendEvent event) {
        if (!this.crates.isEmpty() && event.getBlocks().stream().anyMatch(block -> this.at(block) != null)) {
            event.setCancelled(true);
        }
    }

    // ------------------------------------------------------------------ calling one for money

    boolean callable() {
        return this.enabled && this.config.getBoolean("call.enabled", false);
    }

    Currency callCurrency() {
        return this.currency(this.config.getString("call.currency", "rubies"));
    }

    BigDecimal callPrice() {
        return this.callCurrency().scale(this.money("call.price", "100"));
    }

    /** Игрок вызывает аирдроп на свою карту. / A player calls an airdrop to his map. */
    void call(Player player) {
        String group = this.group(player.getUniqueId());
        if (!this.callable() || !this.works(group)) {
            this.send(player, "feature-not-here");
            return;
        }
        if (this.live(group) || this.searching.contains(group)) {
            this.send(player, "ad-already");
            return;
        }
        long wait = this.called.getOrDefault(player.getUniqueId(), 0L) + this.config.getLong("call.cooldown-minutes", 60) * 60_000L - System.currentTimeMillis();
        if (wait > 0) {
            this.send(player, "ad-call-wait", "%time%", Look.time(this.plugin, player, wait));
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        Currency currency = this.callCurrency();
        BigDecimal price = this.callPrice();
        if (price.signum() > 0 && !this.accounts().withdraw(player.getUniqueId(), currency, currency.storageGroup(group), price, TxType.EVENT_PAY, "airdrop", null, "airdrop call").success()) {
            Look.poor(this.plugin, player, currency, price, group);
            return;
        }
        this.called.put(player.getUniqueId(), System.currentTimeMillis());
        World world = this.world(group);
        if (world == null || !this.searching.add(group)) {
            this.refund(player, currency, group, price);
            return;
        }
        this.search(group, world, world.getSpawnLocation(), this.config.getDouble("min-distance", 100), this.config.getDouble("max-distance", 1500), place -> {
            this.searching.remove(group);
            if (place == null) {
                this.refund(player, currency, group, price);
                this.send(player, "mx-no-place");
                return;
            }
            this.drop(group, group, place, "", player);
            if (this.crate(group) == null) {
                this.refund(player, currency, group, price);
            } else if (price.signum() > 0) {
                this.plugin.tasks().async(() -> this.treasury().collect("shop", currency, group, price, "airdrop"));
            }
        });
    }

    private void refund(Player player, Currency currency, String group, BigDecimal price) {
        this.called.remove(player.getUniqueId());
        if (price.signum() > 0) {
            this.accounts().deposit(player.getUniqueId(), currency, currency.storageGroup(group), price, TxType.EVENT_PRIZE, "airdrop", null, "airdrop refund");
        }
    }

    static String strip(String text) {
        return Text.strip(text);
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.EulerAngle;

/**
 * 1.4.5: статуи топа — стойка в броне (или большая голова) со скином игрока с N-го места и надписью с суммой.
 * Встаньте на место: /ibstatue podium &lt;имя&gt; — сразу три (1, 2, 3 место), /ibstatue set &lt;имя&gt; &lt;место&gt; — одна.
 * 1.4.5: top statues — an armour stand (or a big head) with the skin of the player in place N and a label with the amount.
 * Stand on the spot: /ibstatue podium &lt;name&gt; — three at once (places 1, 2, 3), /ibstatue set &lt;name&gt; &lt;place&gt; — one.
 */
public final class TopStatues extends Feature {

    static final class Statue {
        String id;
        String world;
        double x;
        double y;
        double z;
        float yaw;
        int place;
        String currency = "";
        String map = "";
        String style = "stand";
        /** 1.5.2: своя надпись. / Own label look. */
        final Map<String, String> holo = new LinkedHashMap<>();
        ArmorStand stand;
        ItemDisplay head;
        TextDisplay label;
        UUID shown;
        String text;
    }

    private final Map<String, Statue> statues = new LinkedHashMap<>();

    /** 1.5.4: сколько статуй. / Statue count. */
    int count() {
        return this.statues.size();
    }
    private final NamespacedKey key;
    private Tasks.Handle timer;

    public TopStatues(IBEconomy plugin) {
        super(plugin);
        this.key = new NamespacedKey(plugin, "top_statue");
    }

    @Override
    protected String path() {
        return "top-statues";
    }

    private File file() {
        return this.plugin.file("statues.yml");
    }

    @Override
    protected void reloaded() {
        this.shutdown();
        this.statues.clear();
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file());
        ConfigurationSection list = yaml.getConfigurationSection("statues");
        if (list != null) {
            for (String id : list.getKeys(false)) {
                ConfigurationSection one = list.getConfigurationSection(id);
                if (one == null) {
                    continue;
                }
                Statue statue = new Statue();
                statue.id = id;
                statue.world = one.getString("world", "world");
                statue.x = one.getDouble("x");
                statue.y = one.getDouble("y");
                statue.z = one.getDouble("z");
                statue.yaw = (float) one.getDouble("yaw");
                statue.place = Math.max(1, one.getInt("place", 1));
                statue.currency = one.getString("currency", "");
                statue.map = one.getString("map", "");
                statue.style = one.getString("style", "stand");
                statue.holo.putAll(LabelLook.read(one.getConfigurationSection("holo")));
                this.statues.put(id.toLowerCase(Locale.ROOT), statue);
            }
        }
        if (this.enabled) {
            long period = Math.max(2, this.config.getLong("check-seconds", 5)) * 20L;
            this.timer = this.plugin.tasks().globalTimer(this::tick, 40L, period);
        }
    }

    private void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        for (Statue statue : this.statues.values()) {
            String path = "statues." + statue.id;
            yaml.set(path + ".world", statue.world);
            yaml.set(path + ".x", statue.x);
            yaml.set(path + ".y", statue.y);
            yaml.set(path + ".z", statue.z);
            yaml.set(path + ".yaw", statue.yaw);
            yaml.set(path + ".place", statue.place);
            yaml.set(path + ".currency", statue.currency);
            yaml.set(path + ".map", statue.map);
            yaml.set(path + ".style", statue.style);
            yaml.set(path + ".holo", LabelLook.forFile(statue.holo));
        }
        try {
            yaml.save(this.file());
        } catch (Exception exception) {
            this.plugin.getLogger().warning("statues.yml: " + exception.getMessage());
        }
    }

    public void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        for (Statue statue : this.statues.values()) {
            Location location = this.location(statue);
            if (location == null) {
                continue;
            }
            this.plugin.tasks().location(location, () -> this.despawn(statue));
        }
    }

    private Location location(Statue statue) {
        World world = Bukkit.getWorld(statue.world);
        return world == null ? null : new Location(world, statue.x, statue.y, statue.z, statue.yaw, 0);
    }

    private void tick() {
        for (Statue statue : new ArrayList<>(this.statues.values())) {
            Location location = this.location(statue);
            if (location == null) {
                continue;
            }
            this.plugin.tasks().location(location, () -> this.sync(statue, location));
        }
    }

    private Currency currencyOf(Statue statue) {
        return this.currency(statue.currency.isBlank() ? null : statue.currency);
    }

    private String groupOf(Statue statue, World world) {
        if (!statue.map.isBlank()) {
            if (this.plugin.service().groups().server(statue.map)) {
                return com.igrobar.ibeconomy.config.WorldGroups.SERVER; // 1.5.2: статуи богачей всего сервера / the whole server's richest
            }
            String resolved = this.plugin.service().groups().resolve(statue.map);
            return resolved == null ? statue.map : resolved;
        }
        return this.plugin.service().groupOfWorld(world.getName());
    }

    /** 1.5.3: clans, clans:money, clans:kills, clans:wins — статуи лидеров кланов; null — обычный топ. / Clan leaders' statues; null — a normal top. */
    private static String clanKind(String currency) {
        if (!currency.toLowerCase(Locale.ROOT).startsWith("clans")) {
            return null;
        }
        String kind = currency.length() > 6 ? currency.substring(6).toLowerCase(Locale.ROOT) : "level";
        return ClanSystem.TOPS.contains(kind) ? kind : "level";
    }

    /** 1.6.0: top:kills, top:online, top:arena — статуи убийств, времени в игре и арены; null — другой топ. / Statues of kills, play time and the arena; null — another top. */
    private static String playKind(String currency) {
        String kind = currency.toLowerCase(Locale.ROOT).startsWith("top:") ? currency.substring(4).toLowerCase(Locale.ROOT) : "";
        return ActivityTops.KINDS.contains(kind) ? kind : null;
    }

    private final Map<String, List<Rows.Top>> playRows = new java.util.concurrent.ConcurrentHashMap<>();
    private final Map<String, Long> playAsked = new java.util.concurrent.ConcurrentHashMap<>();

    /** Топ из базы в фоне, раз в 15 секунд; статуя берёт готовый. / The top from the database in the background, once in 15 seconds; a statue takes the ready one. */
    private List<Rows.Top> playTop(String kind, String group) {
        String key = kind + "|" + group;
        long now = System.currentTimeMillis();
        if (now - this.playAsked.getOrDefault(key, 0L) > 15_000L) {
            this.playAsked.put(key, now);
            this.plugin.tasks().async(() -> this.playRows.put(key, this.plugin.extras().activityTops().top(kind, group, "all", 10)));
        }
        return this.playRows.getOrDefault(key, List.of());
    }

    private final Map<String, String> clanAmounts = new java.util.concurrent.ConcurrentHashMap<>();

    private String clanKey(Statue statue, String group) {
        String kind = clanKind(statue.currency);
        return kind + "|" + (kind.equals("level") || statue.map.isBlank() || group.equals(com.igrobar.ibeconomy.config.WorldGroups.SERVER) ? "*" : group);
    }

    /** Топ кланов считается в фоне, статуя берёт готовый. / The clan top is counted in the background, a statue takes the ready one. */
    private List<Rows.Top> clanTop(Statue statue, String group) {
        ClanSystem clans = this.plugin.extras().clanSystem();
        String kind = clanKind(statue.currency);
        String key = this.clanKey(statue, group);
        String map = key.substring(kind.length() + 1);
        List<Rows.Top> ready = this.clanRows.getOrDefault(key, List.of());
        if (clans.active()) {
            this.plugin.tasks().async(() -> {
                List<Rows.Top> rows = new ArrayList<>();
                for (ClanSystem.Row row : clans.top(kind, map)) {
                    if (rows.size() < 10) {
                        rows.add(new Rows.Top(row.clan().leader, clans.tag(row.clan()) + " §f" + row.clan().name, row.value()));
                        this.clanAmounts.put(key + "|" + rows.size(), clans.topValue(kind, row, this.plugin.lang().serverLanguage()));
                    }
                }
                this.clanRows.put(key, rows);
            });
        }
        return ready;
    }

    private final Map<String, List<Rows.Top>> clanRows = new java.util.concurrent.ConcurrentHashMap<>();

    /** Подпись под статуей: деньги игрока или место клана. / The amount under a statue: a player's money or the clan's value. */
    private String amount(Statue statue, Rows.Top row, Currency currency, String group) {
        String kind = clanKind(statue.currency);
        if (playKind(statue.currency) != null) {
            return this.plugin.extras().activityTops().amount(playKind(statue.currency), row.balance().longValue(), this.plugin.lang().serverLanguage());
        }
        if (kind == null) {
            return currency.format(row.balance());
        }
        String map = kind.equals("level") || statue.map.isBlank() || group.equals(com.igrobar.ibeconomy.config.WorldGroups.SERVER) ? "*" : group;
        return this.clanAmounts.getOrDefault(kind + "|" + map + "|" + statue.place, "-");
    }

    private static boolean alive(Entity entity) {
        return entity != null && entity.isValid() && !entity.isDead();
    }

    /** Поставить / обновить статую (в потоке региона). / Spawn / update a statue (on the region thread). */
    private void sync(Statue statue, Location location) {
        World world = location.getWorld();
        if (world == null || !world.isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4)) {
            return;
        }
        Currency currency = this.currencyOf(statue);
        String group = this.groupOf(statue, world);
        String play = playKind(statue.currency);
        List<Rows.Top> top = play != null ? this.playTop(play, group) : clanKind(statue.currency) != null ? this.clanTop(statue, group) : this.plugin.top().top(currency, group);
        Rows.Top row = statue.place <= top.size() ? top.get(statue.place - 1) : null;
        boolean counting = play != null ? !this.playRows.containsKey(play + "|" + group) : clanKind(statue.currency) != null ? !this.clanRows.containsKey(this.clanKey(statue, group)) && this.plugin.extras().clanSystem().active() : !this.plugin.top().ready(currency, group);
        if (counting && statue.shown != null && (alive(statue.stand) || alive(statue.head))) {
            return; // топ пересчитывается: пусть стоит прежний игрок / the top is being counted: keep the former player
        }
        boolean head = statue.style.equalsIgnoreCase("head");
        if (head) {
            if (!alive(statue.head)) {
                statue.head = world.spawn(location.clone().add(0, 0.6, 0), ItemDisplay.class, display -> {
                    display.setPersistent(false);
                    display.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, statue.id);
                    float scale = (float) this.config.getDouble("head-scale", 1.6);
                    display.setTransformation(new org.bukkit.util.Transformation(new org.joml.Vector3f(0, 0, 0),
                            new org.joml.Quaternionf(), new org.joml.Vector3f(scale, scale, scale), new org.joml.Quaternionf()));
                    display.setRotation(statue.yaw, 0);
                });
                statue.shown = null;
            }
        } else if (!alive(statue.stand)) {
            statue.stand = world.spawn(location, ArmorStand.class, stand -> {
                stand.setPersistent(false);
                stand.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, statue.id);
                stand.setGravity(false);
                stand.setInvulnerable(true);
                stand.setBasePlate(false);
                stand.setArms(true);
                stand.setMarker(this.config.getBoolean("marker", true));
                stand.setRotation(statue.yaw, 0);
                stand.setRightArmPose(new EulerAngle(Math.toRadians(-110), Math.toRadians(-10), 0));
                stand.setLeftArmPose(new EulerAngle(Math.toRadians(-15), 0, Math.toRadians(-10)));
                try {
                    stand.addEquipmentLock(org.bukkit.inventory.EquipmentSlot.HEAD, ArmorStand.LockType.REMOVING_OR_CHANGING);
                    stand.addEquipmentLock(org.bukkit.inventory.EquipmentSlot.CHEST, ArmorStand.LockType.REMOVING_OR_CHANGING);
                    stand.addEquipmentLock(org.bukkit.inventory.EquipmentSlot.LEGS, ArmorStand.LockType.REMOVING_OR_CHANGING);
                    stand.addEquipmentLock(org.bukkit.inventory.EquipmentSlot.FEET, ArmorStand.LockType.REMOVING_OR_CHANGING);
                    stand.addEquipmentLock(org.bukkit.inventory.EquipmentSlot.HAND, ArmorStand.LockType.REMOVING_OR_CHANGING);
                } catch (Throwable ignored) {
                    // старое ядро / old server
                }
                this.dress(stand, statue.place);
            });
            statue.shown = null;
        }
        UUID uuid = row == null ? null : row.uuid();
        if (statue.shown == null || !statue.shown.equals(uuid == null ? new UUID(0, 0) : uuid)) {
            ItemStack skull = row == null ? new ItemStack(Material.SKELETON_SKULL) : Heads.headItem(row.uuid(), row.name());
            if (head) {
                statue.head.setItemStack(skull);
            } else {
                EntityEquipment equipment = statue.stand.getEquipment();
                if (equipment != null) {
                    equipment.setHelmet(skull);
                }
            }
            statue.shown = uuid == null ? new UUID(0, 0) : uuid;
        }
        String text = this.label(statue, row, currency, group, counting);
        double height = head ? 1.9 : this.config.getDouble("label-height", 2.35);
        if (Boolean.FALSE.equals(LabelLook.shown(statue.holo))) {
            if (alive(statue.label)) {
                statue.label.remove();
            }
            statue.label = null;
            return;
        }
        HoloCare.heal(statue.label, "statue:" + statue.id);
        if (!alive(statue.label)) {
            statue.label = world.spawn(LabelLook.shift(location.clone().add(0, height, 0), statue.holo), TextDisplay.class, display -> {
                display.setPersistent(false);
                display.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, statue.id);
                display.setBillboard(Display.Billboard.CENTER);
                display.setAlignment(TextDisplay.TextAlignment.CENTER);
                display.setShadowed(true);
                try {
                    display.setBackgroundColor(Color.fromARGB(this.config.getInt("background-alpha", 64), 0, 0, 0));
                } catch (Throwable ignored) {
                    // нет фона / no background
                }
                LabelLook.apply(display, statue.holo);
            });
            statue.text = null;
        }
        if (!text.equals(statue.text)) {
            statue.label.setText(text);
            statue.text = text;
        }
    }

    /** Броня по месту: 1 — золото, 2 — железо, 3 — бронза (кожа), дальше — кольчуга. / Armour by place. */
    private void dress(ArmorStand stand, int place) {
        if (!this.config.getBoolean("armor", true)) {
            return;
        }
        EntityEquipment equipment = stand.getEquipment();
        if (equipment == null) {
            return;
        }
        switch (place) {
            case 1 -> {
                equipment.setChestplate(new ItemStack(Material.GOLDEN_CHESTPLATE));
                equipment.setLeggings(new ItemStack(Material.GOLDEN_LEGGINGS));
                equipment.setBoots(new ItemStack(Material.GOLDEN_BOOTS));
                equipment.setItemInMainHand(new ItemStack(Material.NETHERITE_SWORD));
            }
            case 2 -> {
                equipment.setChestplate(new ItemStack(Material.IRON_CHESTPLATE));
                equipment.setLeggings(new ItemStack(Material.IRON_LEGGINGS));
                equipment.setBoots(new ItemStack(Material.IRON_BOOTS));
                equipment.setItemInMainHand(new ItemStack(Material.DIAMOND_SWORD));
            }
            case 3 -> {
                equipment.setChestplate(leather(Material.LEATHER_CHESTPLATE));
                equipment.setLeggings(leather(Material.LEATHER_LEGGINGS));
                equipment.setBoots(leather(Material.LEATHER_BOOTS));
                equipment.setItemInMainHand(new ItemStack(Material.GOLDEN_SWORD));
            }
            default -> {
                equipment.setChestplate(new ItemStack(Material.CHAINMAIL_CHESTPLATE));
                equipment.setLeggings(new ItemStack(Material.CHAINMAIL_LEGGINGS));
                equipment.setBoots(new ItemStack(Material.CHAINMAIL_BOOTS));
            }
        }
    }

    private static ItemStack leather(Material material) {
        ItemStack item = new ItemStack(material);
        if (item.getItemMeta() instanceof LeatherArmorMeta meta) {
            meta.setColor(Color.fromRGB(0xCD7F32));
            item.setItemMeta(meta);
        }
        return item;
    }

    private String label(Statue statue, Rows.Top row, Currency currency, String group, boolean counting) {
        String color = switch (statue.place) {
            case 1 -> this.config.getString("colors.1", "&6");
            case 2 -> this.config.getString("colors.2", "&f");
            case 3 -> this.config.getString("colors.3", "&#CD7F32");
            default -> this.config.getString("colors.other", "&7");
        };
        List<String> lines = LabelLook.lines(statue.holo).isEmpty() ? this.config.getStringList("lines") : LabelLook.lines(statue.holo);
        if (lines.isEmpty()) {
            lines = List.of("{color}&l#{place} &r{color}{name}", "&e{amount}");
        }
        String language = this.plugin.lang().serverLanguage();
        String empty = counting ? "…" : this.plugin.lang().raw(language, "statue-empty"); // ещё считается / still counting
        List<String> out = new ArrayList<>();
        for (String line : lines) {
            out.add(Traders.translate(line, k -> this.plugin.lang().raw(language, k))
                    .replace("{color}", color)
                    .replace("{place}", String.valueOf(statue.place))
                    .replace("{name}", row == null ? empty : row.name() == null ? row.uuid().toString().substring(0, 8) : row.name())
                    .replace("{amount}", row == null ? "-" : this.amount(statue, row, currency, group))
                    .replace("{currency}", currency.namePlural())
                    .replace("{map}", this.plugin.groupDisplayName(currency.perWorldGroup() || playKind(statue.currency) != null ? group : com.igrobar.ibeconomy.config.WorldGroups.SERVER)));
        }
        return Text.color(String.join("\n", out));
    }

    private void despawn(Statue statue) {
        for (Entity entity : new Entity[] {statue.stand, statue.head, statue.label}) {
            if (entity != null && entity.isValid()) {
                entity.remove();
            }
        }
        statue.stand = null;
        statue.head = null;
        statue.label = null;
        statue.shown = null;
        statue.text = null;
    }

    // ------------------------------------------------------------------ 1.5.6: the list in the editor

    /** Все статуи: ближние к игроку первыми, другие миры в конце. / Every statue: the nearest first, other worlds last. */
    List<Statue> placed(Player player) {
        List<Statue> list = new ArrayList<>(this.statues.values());
        // пьедестал не разрывается: ближний первым, внутри 1, 2, 3 место / a podium is kept together: the nearest first, inside it places 1, 2, 3
        Map<String, Double> podium = new java.util.HashMap<>();
        list.forEach(statue -> podium.merge(podiumId(statue), Editor.distance(player, statue.world, statue.x, statue.y, statue.z), Math::min));
        list.sort(java.util.Comparator.<Statue>comparingDouble(statue -> podium.get(podiumId(statue))).thenComparing(statue -> statue.world)
                .thenComparing(TopStatues::podiumId).thenComparingInt(statue -> statue.place).thenComparing(statue -> statue.id));
        return list;
    }

    Statue placed(String id) {
        return this.statues.get(id.toLowerCase(Locale.ROOT));
    }

    private static String podiumId(Statue statue) {
        return statue.id.toLowerCase(Locale.ROOT).replaceFirst("-\\d+$", "");
    }

    /** Статуи того же пьедестала (имя-1, имя-2, имя-3), сама статуя тоже. / The statues of the same podium, this one included. */
    List<Statue> podiumOf(Statue statue) {
        String base = statue.id.toLowerCase(Locale.ROOT).replaceFirst("-\\d+$", "");
        return this.statues.values().stream().filter(one -> one == statue
                || !base.equalsIgnoreCase(statue.id) && one.id.toLowerCase(Locale.ROOT).matches(java.util.regex.Pattern.quote(base) + "-\\d+")).toList();
    }

    void delete(List<Statue> gone) {
        List.copyOf(gone).forEach(this::remove);
        this.save();
    }

    /** false — мир статуи сейчас не загружен. / false — the statue's world is not loaded. */
    boolean visit(Player player, Statue statue) {
        Location at = this.location(statue);
        if (at != null) {
            Actions.visit(this.plugin, player, at, 3);
        }
        return at != null;
    }

    /** Чей топ: валюта и карта. / Whose top: the currency and the map. */
    /** Вид топа, как в kinds(): валюта или clans, clans:money... / The kind of top as in kinds(): a currency or clans, clans:money... */
    String kind(Statue statue) {
        String kind = clanKind(statue.currency);
        return playKind(statue.currency) != null ? "top:" + playKind(statue.currency) : kind == null ? this.currencyOf(statue).id() : kind.equals("level") ? "clans" : "clans:" + kind;
    }

    String about(Player player, Statue statue) {
        String kind = clanKind(statue.currency);
        String what = kind != null || playKind(statue.currency) != null ? statue.currency : Text.strip(this.currencyOf(statue).name());
        return what + (statue.map.isBlank() ? "" : ", " + statue.map);
    }

    private void remove(Statue statue) {
        Location location = this.location(statue);
        if (location != null) {
            this.plugin.tasks().location(location, () -> this.despawn(statue));
        }
        this.statues.remove(statue.id.toLowerCase(Locale.ROOT));
    }

    private static Statue copy(Statue from) {
        Statue to = new Statue();
        to.id = from.id;
        to.world = from.world;
        to.x = from.x;
        to.y = from.y;
        to.z = from.z;
        to.yaw = from.yaw;
        to.place = from.place;
        to.currency = from.currency;
        to.map = from.map;
        to.style = from.style;
        to.holo.putAll(from.holo);
        return to;
    }

    // ------------------------------------------------------------------ 1.5.7: copying a map

    void copyOut(String world, ConfigurationSection into) {
        for (Statue statue : this.statues.values()) {
            if (statue.world.equals(world)) {
                ConfigurationSection one = into.createSection(statue.id);
                one.set("x", statue.x);
                one.set("y", statue.y);
                one.set("z", statue.z);
                one.set("yaw", statue.yaw);
                one.set("place", statue.place);
                one.set("currency", statue.currency);
                one.set("map", statue.map);
                one.set("style", statue.style);
                one.set("holo", LabelLook.forFile(statue.holo));
            }
        }
    }

    /** Имя новой статуи; "" — такая здесь уже стоит. / The new statue's name; "" — it stands here already. */
    String copyIn(String name, ConfigurationSection one, org.bukkit.World world, Map<String, String> podiums) {
        double x = one.getDouble("x");
        double y = one.getDouble("y");
        double z = one.getDouble("z");
        if (this.statues.values().stream().anyMatch(old -> old.world.equals(world.getName()) && Math.abs(old.x - x) + Math.abs(old.y - y) + Math.abs(old.z - z) < 0.2)) {
            return "";
        }
        // имя-1, имя-2, имя-3 одного пьедестала остаются вместе / name-1, name-2, name-3 of one podium stay together
        String base = name.replaceFirst("-[1-3]$", "");
        String fresh = podiums.computeIfAbsent(base, key -> {
            String as = key;
            for (int number = 2; this.taken(as, true); number++) {
                as = key + "_" + number;
            }
            return as;
        });
        Statue statue = new Statue();
        statue.id = fresh + name.substring(base.length());
        statue.world = world.getName();
        statue.x = x;
        statue.y = y;
        statue.z = z;
        statue.yaw = (float) one.getDouble("yaw");
        statue.place = Math.max(1, one.getInt("place", 1));
        statue.currency = one.getString("currency", "");
        statue.map = one.getString("map", "");
        statue.style = one.getString("style", "stand");
        statue.holo.putAll(LabelLook.read(one.getConfigurationSection("holo")));
        this.statues.put(statue.id.toLowerCase(Locale.ROOT), statue);
        return statue.id;
    }

    void copyDone(java.util.Collection<String> gone) {
        for (String name : gone) {
            Statue now = this.statues.get(name.toLowerCase(Locale.ROOT));
            if (now != null) {
                this.remove(now);
            }
        }
        this.save();
    }

    /** 1.5.6: для «Вернуть»: before — какими были, made — какие появились. / For undo: before — how they were, made — the new ones. */
    private void remember(CommandSender who, String what, String name, List<Statue> before, List<String> made) {
        List<String> all = new ArrayList<>(made);
        before.forEach(one -> all.add(one.id));
        this.plugin.extras().editor().undo().push(who, what, "statue", name, this.back(what, name, before, made), () -> this.back("edit", name,
                all.stream().distinct().map(id -> this.statues.get(id.toLowerCase(Locale.ROOT))).filter(java.util.Objects::nonNull).toList(), all));
    }

    private java.util.function.Supplier<String> back(String what, String name, List<Statue> before, List<String> made) {
        List<Statue> kept = before.stream().map(TopStatues::copy).toList();
        return () -> {
            for (String id : made) {
                Statue now = this.statues.get(id.toLowerCase(Locale.ROOT));
                if (now != null) {
                    this.remove(now);
                }
            }
            boolean busy = what.equals("delete") && kept.stream().anyMatch(one -> this.statues.containsKey(one.id.toLowerCase(Locale.ROOT)));
            String as = name;
            if (busy) {
                // имя занято новой статуей / the name is taken by a new statue
                for (int number = 2; this.taken(as, true); number++) {
                    as = name + "_" + number;
                }
            }
            for (Statue one : kept) {
                Statue old = copy(one);
                if (busy) {
                    old.id = one.id.toLowerCase(Locale.ROOT).startsWith(name.toLowerCase(Locale.ROOT)) ? as + one.id.substring(name.length()) : as + "-" + one.place;
                }
                Statue now = this.statues.get(old.id.toLowerCase(Locale.ROOT));
                if (now != null) {
                    this.remove(now);
                }
                this.statues.put(old.id.toLowerCase(Locale.ROOT), old);
                Location at = this.location(old);
                if (at != null) {
                    this.plugin.tasks().location(at, () -> this.sync(old, at));
                }
            }
            this.save();
            return as;
        };
    }

    /** 1.5.6: удалить из редактора. / Delete from the editor. */
    void delete(CommandSender who, String name, List<Statue> gone) {
        this.remember(who, "delete", name, gone, List.of());
        this.delete(gone);
    }

    private static List<String> podiumIds(String id) {
        return List.of(id + "-1", id + "-2", id + "-3");
    }

    /** 1.5.6: перенести сюда одну статую или весь пьедестал (только те его статуи, что стоят). / Move one statue here, or the whole podium (only the statues it has). */
    void moveHere(Player player, Statue statue, boolean whole) {
        Location here = player.getLocation();
        if (whole) {
            this.remember(player, "move", statue.id.replaceFirst("-\\d+$", ""), this.podiumOf(statue), List.of());
            List<Integer> places = this.podiumOf(statue).stream().map(one -> one.place).toList();
            this.podium(statue.id.replaceFirst("-\\d+$", ""), here, statue.currency, statue.map, statue.style, places);
        } else {
            this.remember(player, "move", statue.id, List.of(statue), List.of());
            this.create(statue.id, here, here.getYaw(), statue.place, statue.currency, statue.map, statue.style);
        }
        this.save();
    }

    /** 1.5.6: какие топы можно поставить: сначала валюты, потом кланы. / The tops that can be placed: currencies first, then clans. */
    List<String> kinds() {
        List<String> list = new ArrayList<>();
        this.plugin.service().currencyManager().all().forEach(currency -> list.add(currency.id()));
        if (this.plugin.extras().activityTops().enabled()) {
            list.addAll(List.of("top:kills", "top:arena", "top:duels", "top:online"));
        }
        if (this.plugin.extras().clanSystem().active()) {
            list.addAll(List.of("clans", "clans:money", "clans:kills", "clans:wins"));
        }
        return list;
    }

    /** 1.5.7: топ одинаковый для всего сервера: так выбрано или у валюты один счёт на все карты. / The top is the whole server's: chosen so, or the currency has one balance for every map. */
    boolean whole(String kind, String map) {
        if (playKind(kind) != null) {
            return this.plugin.service().groups().server(map);
        }
        Currency currency = clanKind(kind) != null ? null : this.currency(kind.isBlank() ? null : kind);
        return clanKind(kind) != null ? clanKind(kind).equals("level") || map.isBlank() || this.plugin.service().groups().server(map)
                : currency != null && !currency.perWorldGroup() || this.plugin.service().groups().server(map);
    }

    /** Карта не выбрана, а здесь своих денег нет (хаб). / No map is chosen and there is no money of its own here (the hub). */
    boolean homeless(String kind, String map, Player player) {
        if (playKind(kind) != null) {
            return map.isBlank() && !this.plugin.extras().activityTops().counts(this.plugin.service().groupOfWorld(player.getWorld().getName())); // в хабе убийств нет / no kills in the hub
        }
        Currency currency = clanKind(kind) != null ? null : this.plugin.service().currencyManager().get(kind);
        return map.isBlank() && currency != null && this.plugin.noIncome(currency, currency.storageGroup(this.plugin.service().groupOfWorld(player.getWorld().getName())));
    }

    private void recount(Statue statue) {
        World world = Bukkit.getWorld(statue.world);
        if (statue.place == 1 && world != null && clanKind(statue.currency) == null && playKind(statue.currency) == null) {
            this.plugin.top().soon(this.currencyOf(statue), this.groupOf(statue, world));
        }
    }

    /** 1.5.7: чей топ показывают эти статуи. / Whose top these statues show. */
    void setMap(Player player, List<Statue> list, String name, String map) {
        this.remember(player, "edit", name, list, List.of());
        for (Statue statue : list) {
            statue.map = map;
            statue.shown = null;
            this.recount(statue);
            Location at = this.location(statue);
            if (at != null) {
                this.plugin.tasks().location(at, () -> this.sync(statue, at));
            }
        }
        this.save();
    }

    /** 1.5.6: пьедестал там, где стоит игрок; имя — карта или вид топа, занятое получает номер. / A podium where the player stands; the name is the map or the kind of top, a taken one gets a number. */
    void place(Player player, String kind, String map, String style) {
        Location here = player.getLocation();
        String own = this.plugin.service().groupOfWorld(here.getWorld().getName());
        Currency currency = this.plugin.service().currencyManager().get(kind);
        if (this.homeless(kind, map, player)) {
            this.plugin.lang().send(player, "ed-place-statue-hub");
            return;
        }
        boolean server = this.whole(kind, map);
        // имя all нельзя: /ibstatue remove all убирает все статуи / the name can't be all: /ibstatue remove all removes every statue
        String base = clanKind(kind) != null || playKind(kind) != null ? kind.replace(':', '_') : server ? kind : (map.isBlank() ? String.valueOf(own).replace("_group", "") : map);
        String id = base;
        for (int number = 2; this.taken(id, true); number++) {
            id = base + "_" + number;
        }
        this.podium(id, here, kind, map, style, List.of(1, 2, 3));
        this.save();
        this.remember(player, "create", id, List.of(), podiumIds(id));
        this.plugin.lang().send(player, "statue-podium", "%name%", id);
    }

    /** Занято ли имя (для пьедестала — имя-1..3). / Whether a name is taken (for a podium — name-1..3). */
    private boolean taken(String id, boolean podium) {
        String key = id.toLowerCase(Locale.ROOT);
        if (podium) {
            return this.statues.containsKey(key + "-1") || this.statues.containsKey(key + "-2")
                    || this.statues.containsKey(key + "-3") || this.statues.containsKey(key);
        }
        return this.statues.containsKey(key) || this.statues.containsKey(key + "-1");
    }

    /** Пьедестал: 1 — где вы стоите, 2 — слева, 3 — справа. / A podium: 1 where you stand, 2 on the left, 3 on the right. */
    private void podium(String id, Location here, String currencyId, String map, String style) {
        this.podium(id, here, currencyId, map, style, List.of(1, 2, 3));
    }

    private void podium(String id, Location here, String currencyId, String map, String style, List<Integer> places) {
        double spacing = this.config.getDouble("podium-spacing", 2.0);
        double radians = Math.toRadians(here.getYaw());
        double rightX = -Math.cos(radians);
        double rightZ = -Math.sin(radians);
        List<Double> heights = this.config.getDoubleList("podium-heights");
        for (int place = 1; place <= 3; place++) {
            if (!places.contains(place)) {
                continue;
            }
            double side = place == 1 ? 0 : place == 2 ? -spacing : spacing;
            double lift = heights.size() >= place ? heights.get(place - 1) : 0;
            Location spot = here.clone().add(-rightX * side, lift, -rightZ * side);
            this.create(id + "-" + place, spot, here.getYaw(), place, currencyId, map, style);
        }
    }

    private Statue create(String id, Location location, float yaw, int place, String currency, String map, String style) {
        Statue old = this.statues.get(id.toLowerCase(Locale.ROOT));
        if (old != null) {
            this.remove(old);
        }
        Statue statue = new Statue();
        if (old != null) {
            statue.holo.putAll(old.holo); // переезд не сбрасывает вид надписи / moving keeps the label's look
        }
        statue.id = id;
        statue.world = location.getWorld().getName();
        statue.x = location.getBlockX() + 0.5;
        statue.y = location.getY();
        statue.z = location.getBlockZ() + 0.5;
        statue.yaw = yaw;
        statue.place = place;
        statue.currency = currency;
        statue.map = map;
        statue.style = style;
        this.statues.put(id.toLowerCase(Locale.ROOT), statue);
        this.recount(statue);
        Location at = this.location(statue);
        this.plugin.tasks().location(at, () -> this.sync(statue, at));
        return statue;
    }

    /** 1.5.2: /ibstatue holo <имя|пьедестал|all> <настройка> <значение>. / The label of one statue, a podium or all. */
    private void holo(CommandSender sender, String label, String[] args) {
        String id = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "";
        List<Statue> targets = new ArrayList<>();
        for (Statue statue : this.statues.values()) {
            String own = statue.id.toLowerCase(Locale.ROOT);
            if (id.equals("all") || own.equals(id) || own.matches(java.util.regex.Pattern.quote(id) + "-\\d+")) {
                targets.add(statue);
            }
        }
        if (targets.isEmpty()) {
            this.send(sender, "statue-not-found", "%name%", id.isEmpty() ? "-" : id);
            return;
        }
        String key = args.length > 2 ? args[2].toLowerCase(Locale.ROOT) : "";
        String value = args.length > 3 ? String.join(" ", java.util.Arrays.asList(args).subList(3, args.length)) : "";
        String wrong = key.isEmpty() ? "" : LabelLook.change(new LinkedHashMap<>(), key, value);
        if (wrong != null) {
            if (key.isEmpty()) {
                targets.forEach(one -> this.send(sender, "label-now", "%name%", one.id, "%value%", LabelLook.describe(one.holo)));
            }
            this.send(sender, "label-usage", "%label%", label + " holo", "%keys%", wrong.isEmpty() ? String.join(", ", LabelLook.KEYS) : key + ": " + wrong);
            return;
        }
        for (Statue statue : targets) {
            LabelLook.change(statue.holo, key, value);
            Location location = this.location(statue);
            if (location != null) {
                this.plugin.tasks().location(location, () -> {
                    if (alive(statue.label)) {
                        statue.label.remove();
                    }
                    statue.label = null;
                });
            }
        }
        this.save();
        this.send(sender, "label-changed", "%name%", id, "%value%", (key + " " + value).trim());
        this.tick();
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        TopStatues self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("ibstatue"), this.commandAliases(List.of("ibstatues", "topstatue")),
                "ibeconomy.statues.admin") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String sub = args.length == 0 ? "help" : args[0].toLowerCase(Locale.ROOT);
                switch (sub) {
                    case "list" -> {
                        List<String> names = new ArrayList<>();
                        for (Statue statue : self.statues.values()) {
                            names.add(statue.id + " (#" + statue.place + ", " + statue.world + " " + (int) statue.x + " " + (int) statue.y + " " + (int) statue.z + ")");
                        }
                        this.send(sender, "statue-list", "%count%", String.valueOf(names.size()), "%list%", String.join(", ", names));
                    }
                    case "remove", "delete" -> {
                        if (args.length < 2) {
                            this.send(sender, "statue-usage", "%label%", label);
                            return;
                        }
                        String id = args[1].toLowerCase(Locale.ROOT);
                        List<Statue> found = new ArrayList<>();
                        for (Statue statue : self.statues.values()) {
                            String own = statue.id.toLowerCase(Locale.ROOT);
                            if (own.equals(id) || own.matches(java.util.regex.Pattern.quote(id) + "-\\d+")) {
                                found.add(statue);
                            }
                        }
                        if (found.isEmpty()) {
                            this.send(sender, "statue-not-found", "%name%", args[1]);
                            return;
                        }
                        this.send(sender, "statue-removed", "%name%", args[1], "%count%", String.valueOf(found.size()));
                        self.delete(sender, args[1], found);
                    }
                    case "holo", "hologram" -> self.holo(sender, label, args);
                    case "update" -> {
                        for (Statue statue : self.statues.values()) {
                            statue.shown = null;
                            statue.text = null;
                        }
                        this.plugin.top().refreshAll();
                        self.tick();
                        this.send(sender, "statue-updated");
                    }
                    case "set", "podium", "move" -> {
                        if (!(sender instanceof Player player)) {
                            this.send(sender, "players-only");
                            return;
                        }
                        if ((args.length < 2 && !sub.equals("podium")) || (sub.equals("set") && args.length < 3)) {
                            this.send(sender, "statue-usage", "%label%", label);
                            return;
                        }
                        // /ibstatue podium без имени — имя = карта, где вы стоите (на каждой карте свой пьедестал)
                        // /ibstatue podium without a name — the name is your map (every map gets its own podium)
                        boolean named = args.length >= 2 && !args[1].equals("-"); // "-" — имя само / "-" — automatic name
                        String id = named ? args[1]
                                : String.valueOf(this.plugin.service().groupOfWorld(player.getWorld().getName())).replace("_group", "");
                        Location here = player.getLocation();
                        // статуя смотрит туда же, куда смотрите вы (встаньте и посмотрите туда, откуда подходят игроки)
                        // the statue looks where you look (stand there and look towards where players come from)
                        float yaw = here.getYaw();
                        if (sub.equals("move")) {
                            Statue statue = self.statues.get(id.toLowerCase(Locale.ROOT));
                            Statue first = self.statues.get((id + "-1").toLowerCase(Locale.ROOT));
                            if (statue == null && first != null) {
                                // целый пьедестал переезжает сюда / the whole podium moves here
                                self.remember(sender, "move", id, self.podiumOf(first), podiumIds(id));
                                self.podium(id, here, first.currency, first.map, first.style);
                                self.save();
                                this.send(sender, "statue-moved", "%name%", id);
                                return;
                            }
                            if (statue == null) {
                                this.send(sender, "statue-not-found", "%name%", id);
                                return;
                            }
                            self.remember(sender, "move", statue.id, List.of(statue), List.of());
                            self.create(statue.id, here, yaw, statue.place, statue.currency, statue.map, statue.style);
                            self.save();
                            this.send(sender, "statue-moved", "%name%", id);
                            return;
                        }
                        int index = sub.equals("set") ? 3 : 2;
                        String currencyId = args.length > index ? args[index] : "";
                        Currency currency = currencyId.isBlank() ? null : this.plugin.service().currencyManager().get(currencyId);
                        if (!currencyId.isBlank() && currency == null && clanKind(currencyId) == null && playKind(currencyId) == null) {
                            this.send(sender, "unknown-currency", "%input%", currencyId, "%currencies%", String.join(", ", this.currencyIds(sender)));
                            return;
                        }
                        String map = args.length > index + 1 ? args[index + 1] : "";
                        if (map.equals("-")) {
                            map = "";
                        }
                        String style = args.length > index + 2 ? args[index + 2].toLowerCase(Locale.ROOT) : self.config.getString("style", "stand");
                        if (!style.equals("head")) {
                            style = "stand";
                        }
                        // на карте без заработка (хаб) нужно указать, чей топ показывать / on a no-income map (hub) the map is required
                        Currency shown = currency == null ? self.currency() : currency;
                        String here2 = this.plugin.service().groupOfWorld(here.getWorld().getName());
                        if (clanKind(currencyId) == null && map.isBlank() && this.plugin.noIncome(shown, shown.storageGroup(here2))) {
                            List<String> maps = new ArrayList<>(List.of("all"));
                            for (String name : this.plugin.service().groups().names()) {
                                String resolved = this.plugin.service().groups().resolve(name);
                                if (!this.plugin.noIncome(shown, shown.storageGroup(resolved == null ? name : resolved))) {
                                    maps.add(name.endsWith("_group") ? name.substring(0, name.length() - 6) : name);
                                }
                            }
                            this.send(sender, "statue-choose-map", "%maps%", String.join(", ", maps), "%label%", label);
                            return;
                        }
                        // имя без указания — карта, чей топ показывается; занятое имя получает номер (_2, _3...),
                        // старые статуи остаются на месте — пьедесталов сколько угодно, на любых картах
                        // no name — the map whose top is shown; a taken name gets a number (_2, _3...),
                        // the old statues stay where they are — any number of podiums on any maps
                        if (!named && !map.isBlank()) {
                            id = map;
                        }
                        String wanted = id;
                        int number = 1;
                        while (self.taken(id, sub.equals("podium"))) {
                            number++;
                            id = wanted + "_" + number;
                        }
                        if (number > 1 && named) {
                            this.send(sender, "statue-renamed", "%name%", wanted, "%new%", id, "%label%", label);
                        }
                        if (sub.equals("set")) {
                            int place = (int) number(args[2], 0);
                            if (place < 1) {
                                this.send(sender, "statue-usage", "%label%", label);
                                return;
                            }
                            self.create(id, here, yaw, place, currencyId, map, style);
                            self.remember(sender, "create", id, List.of(), List.of(id));
                            self.save();
                            this.send(sender, "statue-created", "%name%", id, "%place%", String.valueOf(place));
                            return;
                        }
                        self.podium(id, here, currencyId, map, style);
                        self.save();
                        self.remember(sender, "create", id, List.of(), podiumIds(id));
                        this.send(sender, "statue-podium", "%name%", id);
                    }
                    default -> this.send(sender, "statue-usage", "%label%", label);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return List.of("podium", "set", "move", "remove", "list", "update", "holo");
                }
                String sub = args[0].toLowerCase(Locale.ROOT);
                if (sub.equals("holo")) {
                    List<String> ids = new ArrayList<>(self.statues.keySet());
                    ids.add("all");
                    return args.length == 2 ? ids : args.length == 3 ? LabelLook.KEYS : args.length == 4 ? LabelLook.complete(args[2].toLowerCase(Locale.ROOT)) : List.of();
                }
                if (args.length == 2 && (sub.equals("remove") || sub.equals("move"))) {
                    return new ArrayList<>(self.statues.keySet());
                }
                if (args.length == 3 && sub.equals("set")) {
                    return List.of("1", "2", "3", "4", "5");
                }
                int index = sub.equals("set") ? 4 : 3;
                if (args.length == index) {
                    List<String> ids = new ArrayList<>(this.currencyIds(sender));
                    ids.addAll(List.of("clans", "clans:money", "clans:kills", "clans:wins"));
                    return ids;
                }
                if (args.length == index + 1) {
                    List<String> maps = new ArrayList<>(this.plugin.service().groups().names());
                    maps.add("all"); // весь сервер / the whole server
                    maps.add("-");
                    return maps;
                }
                if (args.length == index + 2) {
                    return List.of("stand", "head");
                }
                return List.of();
            }
        });
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

/**
 * Приваты блоками (для анархии): игрок ставит блок из списка — вокруг создаётся регион WorldGuard. Над блоком голограмма,
 * у привата есть прочность: взрывы рядом снимают её, на нуле приват пропадает. Рейд, анти-рейд щит, скрытый приват,
 * эффекты в привате, телепорт домой, магазин блоков. Работает только в мирах из worlds.
 * Private blocks (for anarchy): a player places a listed block and a WorldGuard region is made around it. A hologram above,
 * durability that explosions nearby take away (at zero the private is gone), raids, an anti-raid shield, hidden privates,
 * effects inside, teleport home and a block shop. Works only in the worlds listed in worlds.
 */
public final class PrivateBlocks extends Feature implements Listener {
    static final String KIND = "privat";
    static final String REGION_PREFIX = "privat_";

    /** Вид блока привата. / A private block type. */
    record Type(String id, Material material, String name, int size, int height, int durability, int maxDurability,
                BigDecimal price, BigDecimal repairPrice, BigDecimal upgradePrice, boolean hidden, String source, String currency) {
        int half() {
            return PrivateBlocks.half(this.size);
        }
    }

    /** Один приват. / One private. */
    static final class Privat {
        volatile long id;
        final UUID owner;
        final String world;
        final int x;
        final int y;
        final int z;
        final String type;
        final int half;
        final int minY;
        final int maxY;
        int hp;
        int max;
        long shield;
        long shieldNext;
        boolean hidden;
        /** 1.5.2: хозяин убрал надпись над блоком. / The owner removed the label above the block. */
        volatile boolean quiet;
        /** Строки, которые хозяин убрал: type, owner, size, durability, shield, id. / Lines the owner removed. */
        final Set<String> skip = ConcurrentHashMap.newKeySet();
        long raid;
        long lastHit;
        BigDecimal savedHp;
        volatile Set<UUID> members = Set.of();
        final Map<String, Long> effects = new ConcurrentHashMap<>();
        String home;
        /** 1.5.2: клан, которому открыт приват (null — никому), и что какой роли можно. / The clan let in (null — none) and what each role may do. */
        volatile String clan;
        /** Бит = роль * 3 + (0 двери, 1 сундуки, 2 стройка). / Bit = role * 3 + (0 doors, 1 chests, 2 building). */
        volatile int clanMask;

        boolean clanMay(int role, int what) {
            return role >= 0 && (this.clanMask >> role * 3 + what & 1) == 1;
        }
        /** Кого в регион добавил клан, а не владелец. / Who is in the region because of the clan, not the owner. */
        final Set<UUID> clanAdded = ConcurrentHashMap.newKeySet();

        Privat(long id, UUID owner, String world, int x, int y, int z, String type, int half, int minY, int maxY, int hp, int max) {
            this.id = id;
            this.owner = owner;
            this.world = world;
            this.x = x;
            this.y = y;
            this.z = z;
            this.type = type;
            this.half = half;
            this.minY = minY;
            this.maxY = maxY;
            this.hp = hp;
            this.max = max;
            this.savedHp = BigDecimal.valueOf(hp);
        }

        String key() {
            return PrivateBlocks.key(this.world, this.x, this.y, this.z);
        }

        String region() {
            return regionId(this.x, this.y, this.z);
        }

        boolean contains(String world, int bx, int by, int bz) {
            return this.world.equalsIgnoreCase(world) && Math.abs(bx - this.x) <= this.half && Math.abs(bz - this.z) <= this.half
                    && by >= this.minY && by <= this.maxY;
        }

        boolean member(UUID uuid) {
            return this.owner.equals(uuid) || this.members.contains(uuid);
        }

        /** Свой: владелец, участник или соклановец с доступом. / Belongs here: the owner, a member or a clanmate with access. */
        boolean insider(UUID uuid) {
            return this.member(uuid) || this.clanAdded.contains(uuid);
        }

        boolean raiding(long now) {
            return this.raid > now;
        }

        boolean shielded(long now) {
            return this.shield > now;
        }

        /** Дополнительные поля для базы. / Extra fields for the database. */
        String extra() {
            return PrivateBlocks.extra(this.x, this.y, this.z, this.max, this.shieldNext, this.hidden, this.half, this.minY, this.maxY);
        }
    }

    private final NamespacedKey itemKey;
    private final NamespacedKey holoKey;
    final Map<String, Privat> privats = new ConcurrentHashMap<>();
    /** Настройки карты: подпись, раздел, миры, виды блоков. / A map's settings: label, section, worlds, block types. */
    record Profile(String name, ConfigurationSection cfg, Set<String> worlds, Map<String, Type> types) {
    }

    private static final ConfigurationSection EMPTY = new org.bukkit.configuration.file.YamlConfiguration();
    private volatile List<Profile> profiles = List.of();
    private final Map<String, TextDisplay> holograms = new ConcurrentHashMap<>();
    private final Map<UUID, String> inside = new ConcurrentHashMap<>();
    private final Map<UUID, Long> homeUsed = new ConcurrentHashMap<>();
    private final Set<UUID> off = ConcurrentHashMap.newKeySet();
    private final Map<Object, List<Block>> exploding = Collections.synchronizedMap(new WeakHashMap<>());
    private Tasks.Handle timer;
    private volatile boolean loaded;
    private boolean warned;

    public PrivateBlocks(IBEconomy plugin) {
        super(plugin);
        this.itemKey = new NamespacedKey(plugin, "privat_type");
        this.holoKey = new NamespacedKey(plugin, "privat_holo");
    }

    @Override
    protected String path() {
        return "private-blocks";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    // ------------------------------------------------------------------ pure helpers (tested)

    static String key(String world, int x, int y, int z) {
        return world.toLowerCase(Locale.ROOT) + "|" + x + "|" + y + "|" + z;
    }

    static String regionId(int x, int y, int z) {
        return REGION_PREFIX + x + "_" + y + "_" + z;
    }

    /** 1.5.7: сколько приватов этого вида стоит на карте. / How many privates of this type stand on the map. */
    int standing(String map, String type) {
        int count = 0;
        for (Privat privat : this.privats.values()) {
            Profile profile = privat.type.equalsIgnoreCase(type) ? this.profile(privat.world) : null;
            if (profile != null && profile.name().equalsIgnoreCase(map)) {
                count++;
            }
        }
        return count;
    }

    /** Сколько блоков от блока привата в каждую сторону. / How many blocks from the private block in every direction. */
    static int half(int size) {
        return Math.max(0, (size - 1) / 2);
    }

    static String extra(int x, int y, int z, int max, long shieldNext, boolean hidden, int half, int minY, int maxY) {
        return x + "|" + y + "|" + z + "|" + max + "|" + shieldNext + "|" + (hidden ? 1 : 0) + "|" + half + "|" + minY + "|" + maxY;
    }

    /** Углы региона: [minX, minY, minZ], [maxX, maxY, maxZ]. / Region corners. */
    static int[][] bounds(int x, int y, int z, int half, int height, int worldMin, int worldMax) {
        int minY = height <= 0 ? worldMin : Math.max(worldMin, y - height);
        int maxY = height <= 0 ? worldMax : Math.min(worldMax, y + height);
        return new int[][] {{x - half, minY, z - half}, {x + half, maxY, z + half}};
    }

    /** Строка прочности сердечками. / Durability as hearts. */
    static String hearts(int hp, int max) {
        int shown = Math.min(10, Math.max(1, max));
        int full = max <= 0 ? 0 : (int) Math.ceil(hp * (double) shown / max);
        if (hp > 0) {
            full = Math.max(1, full);
        }
        return "&c" + "❤".repeat(Math.max(0, full)) + "&8" + "❤".repeat(Math.max(0, shown - full));
    }

    /** Секунды как м:сс. / Seconds as m:ss. */
    static String clock(long millis) {
        long seconds = Math.max(0, millis / 1000);
        return seconds / 60 + ":" + String.format(Locale.ROOT, "%02d", seconds % 60);
    }

    /** Эффекты «имя:до,имя:до». / Effects "name:until,name:until". */
    static Map<String, Long> parseEffects(String text) {
        Map<String, Long> effects = new HashMap<>();
        if (text == null || text.isBlank()) {
            return effects;
        }
        for (String part : text.split(",")) {
            String[] pair = part.split(":");
            if (pair.length == 2) {
                effects.put(pair[0], number(pair[1], 0L));
            }
        }
        return effects;
    }

    static String joinEffects(Map<String, Long> effects, long now) {
        List<String> parts = new ArrayList<>();
        effects.forEach((name, until) -> {
            if (until > now) {
                parts.add(name + ":" + until);
            }
        });
        Collections.sort(parts);
        return String.join(",", parts);
    }

    /** Лимит по правам ibeconomy.privat.limit.<n>. / The limit from ibeconomy.privat.limit.<n>. */
    static int limit(Iterable<String> permissions, int fallback) {
        int best = -1;
        for (String permission : permissions) {
            String lower = permission.toLowerCase(Locale.ROOT);
            if (lower.equals("ibeconomy.privat.unlimited")) {
                return Integer.MAX_VALUE;
            }
            if (lower.startsWith("ibeconomy.privat.limit.")) {
                try {
                    best = Math.max(best, Integer.parseInt(lower.substring("ibeconomy.privat.limit.".length())));
                } catch (NumberFormatException ignored) {
                    // не число / not a number
                }
            }
        }
        return best < 0 ? fallback : best;
    }

    /** Можно ли поставить приват рядом с этими регионами. / Whether a private may overlap these regions. */
    static String blockingRegion(List<WorldGuardBridge.Overlap> overlaps, UUID player, int priority, boolean allowLower) {
        for (WorldGuardBridge.Overlap overlap : overlaps) {
            boolean privat = overlap.id().toLowerCase(Locale.ROOT).startsWith(REGION_PREFIX);
            if (privat && overlap.owners().contains(player)) {
                continue; // свой приват / your own private
            }
            if (!privat && allowLower && overlap.priority() < priority) {
                continue; // большая зона ниже по приоритету / a big zone with a lower priority
            }
            // Спавн, хаб и любые регионы с приоритетом 10+ закрыты даже для их владельца. / Closed even for their owner.
            return overlap.id();
        }
        return null;
    }

    // ------------------------------------------------------------------ settings

    @Override
    protected void reloaded() {
        List<Profile> loaded = new ArrayList<>();
        ConfigurationSection maps = this.config.getConfigurationSection("maps");
        if (maps != null) {
            for (String name : maps.getKeys(false)) {
                ConfigurationSection map = maps.getConfigurationSection(name);
                if (map == null || !map.getBoolean("enabled", true)) {
                    continue;
                }
                Set<String> worlds = new HashSet<>();
                for (String world : map.getStringList("worlds")) {
                    if (world != null && !world.isBlank()) {
                        worlds.add(world.trim().toLowerCase(Locale.ROOT));
                    }
                }
                Map<String, Type> types = new LinkedHashMap<>();
                ConfigurationSection section = map.getConfigurationSection("types");
                if (section != null) {
                    for (String id : section.getKeys(false)) {
                        ConfigurationSection type = section.getConfigurationSection(id);
                        Material material = type == null ? null : Material.matchMaterial(type.getString("block", ""));
                        if (material == null || !material.isBlock()) {
                            this.plugin.getLogger().warning("private-blocks.maps." + name + ".types." + id + ": unknown block "
                                    + (type == null ? "" : type.getString("block")));
                            continue;
                        }
                        int durability = Math.max(1, type.getInt("durability", 1));
                        types.put(id.toLowerCase(Locale.ROOT), new Type(id.toLowerCase(Locale.ROOT), material, type.getString("name", ""),
                                Math.max(1, type.getInt("size", 5)), type.getInt("height", 0), durability,
                                Math.max(durability, type.getInt("max-durability", durability)), this.money(type, "price", "0"),
                                this.money(type, "repair-price", "0"), this.money(type, "upgrade-price", "0"), type.getBoolean("hidden", false),
                                type.getString("source", ""), type.getString("currency", "")));
                    }
                }
                loaded.add(new Profile(name, map, worlds, types));
            }
        }
        this.profiles = List.copyOf(loaded);
        if (!this.enabled) {
            this.stop();
            return;
        }
        if (!WorldGuardBridge.available()) {
            if (!this.warned) {
                this.plugin.getLogger().warning("private-blocks: WorldGuard 7 is not installed, private blocks do nothing.");
                this.warned = true;
            }
            return;
        }
        if (this.timer == null) {
            this.timer = this.plugin.tasks().asyncTimer(this::second, 40L, 20L);
        }
        if (!this.loaded) {
            this.plugin.tasks().async(this::loadAll);
        } else {
            this.privats.values().forEach(this::refreshHologram);
        }
    }

    /** 1.5.2: мир привата на этом сервере или null, если приват стоит на другом сервере сети. / The private's world here or null when it is on another server. */
    private String worldOf(Rows.Record record) throws SQLException {
        String local = this.plugin.localWorld(record.group());
        if (this.network() == null) {
            return local;
        }
        if (record.group().indexOf('/') >= 0 && local != null) {
            return local;
        }
        // запись без имени сервера (до сети) или с прежним именем: приват наш, если его регион есть в нашем мире
        // a record without a server name (before the network) or with a former name: it is ours when its region is in our world
        String name = record.group().substring(record.group().indexOf('/') + 1);
        String[] parts = record.extra().split("\\|");
        World world = Bukkit.getWorld(name);
        if (world == null || !WorldGuardBridge.available()
                || !WorldGuardBridge.exists(world, regionId((int) number(parts[0], 0), (int) number(parts[1], 0), (int) number(parts[2], 0)))) {
            return null;
        }
        return this.storage().moveRecord(record.id(), record.group(), this.plugin.worldKey(name)) ? name : null;
    }

    private void loadAll() {
        try {
            for (Rows.Record record : this.storage().records(KIND, null)) {
                String[] parts = record.extra() == null ? new String[0] : record.extra().split("\\|");
                if (parts.length < 9) {
                    continue;
                }
                String world = this.worldOf(record);
                if (world == null) {
                    continue; // приват другого сервера сети / a private of another network server
                }
                Privat privat = new Privat(record.id(), record.uuid(), world, (int) number(parts[0], 0), (int) number(parts[1], 0),
                        (int) number(parts[2], 0), record.currency(), (int) number(parts[6], 2), (int) number(parts[7], -64), (int) number(parts[8], 320),
                        record.amount().intValue(), (int) number(parts[3], 1));
                privat.savedHp = record.amount();
                privat.shieldNext = number(parts[4], 0);
                privat.hidden = "1".equals(parts[5]);
                privat.shield = record.until();
                privat.effects.putAll(parseEffects(this.meta("privat-eff:" + record.id())));
                privat.home = this.meta("privat-home:" + record.id());
                String quiet = this.meta("privat-quiet:" + record.id()); // 1 — убрана вся; owner,id — убраны строки / 1 — all removed; owner,id — lines removed
                for (String part : quiet == null ? new String[0] : quiet.split(",")) {
                    if (part.equals("1")) {
                        privat.quiet = true;
                    } else if (LINE_PARTS.containsValue(part)) {
                        privat.skip.add(part);
                    }
                }
                this.loadClan(privat);
                this.privats.put(privat.key(), privat);
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("private-blocks: " + exception.getMessage());
            return;
        }
        this.loaded = true;
        for (Player online : Bukkit.getOnlinePlayers()) {
            this.loadToggle(online.getUniqueId());
        }
        this.plugin.tasks().global(() -> {
            for (Privat privat : this.privats.values()) {
                World world = Bukkit.getWorld(privat.world);
                if (world != null) {
                    privat.members = own(world, privat);
                    this.syncClan(privat);
                    this.refreshHologram(privat);
                }
            }
        });
    }

    // ------------------------------------------------------------------ 1.4.4: cleanup of inactive players' privates

    /**
     * Приваты тех, кто не заходил days дней (map — только эта карта/мир, null — все).
     * Privates of players away for days days (map — only this map/world, null — all).
     */
    List<Privat> inactive(long days, String map) {
        String group = map == null ? null : this.plugin.service().groups().resolve(map);
        List<Privat> found = new ArrayList<>();
        for (Privat privat : this.privats.values()) {
            if (map != null && !privat.world.equalsIgnoreCase(map) && !(group != null && group.equalsIgnoreCase(this.groupOf(privat)))) {
                continue;
            }
            if (Inactivity.away(privat.owner, days)) {
                found.add(privat);
            }
        }
        found.sort(java.util.Comparator.comparing((Privat privat) -> privat.world).thenComparing(privat -> privat.owner));
        return found;
    }

    /**
     * /privat cleanup [дни] [карта] [confirm] — без confirm только показывает, что будет удалено.
     * /privat cleanup [days] [map] [confirm] — without confirm only shows what would be removed.
     */
    void cleanup(CommandSender sender, String label, String[] args) {
        if (!this.admin(sender)) {
            this.send(sender, "no-permission");
            return;
        }
        if (!this.loaded) {
            this.send(sender, "privat-no-worldguard");
            return;
        }
        long days = Math.max(1, this.config.getLong("cleanup.command-days", 180));
        String map = null;
        boolean confirm = false;
        for (int i = 1; i < args.length; i++) {
            String arg = args[i];
            if (arg.equalsIgnoreCase("confirm")) {
                confirm = true;
            } else if (arg.matches("\\d+")) {
                days = Math.max(1, Long.parseLong(arg));
            } else {
                map = arg;
            }
        }
        long chosenDays = days;
        String chosenMap = map;
        boolean run = confirm;
        this.plugin.tasks().async(() -> {
            List<Privat> found = this.inactive(chosenDays, chosenMap);
            if (found.isEmpty()) {
                this.send(sender, "privat-cleanup-none", "%days%", String.valueOf(chosenDays));
                return;
            }
            if (!run) {
                this.send(sender, "privat-cleanup-preview", "%count%", String.valueOf(found.size()), "%days%", String.valueOf(chosenDays));
                for (int i = 0; i < found.size() && i < 10; i++) {
                    Privat privat = found.get(i);
                    this.raw(sender, "privat-cleanup-line", "%owner%", this.name(privat.owner), "%world%", privat.world,
                            "%x%", String.valueOf(privat.x), "%y%", String.valueOf(privat.y), "%z%", String.valueOf(privat.z),
                            "%away%", String.valueOf(Inactivity.daysAway(privat.owner)));
                }
                if (found.size() > 10) {
                    this.raw(sender, "privat-cleanup-more", "%count%", String.valueOf(found.size() - 10));
                }
                this.raw(sender, "privat-cleanup-confirm", "%command%", "/" + label + " cleanup " + chosenDays + (chosenMap == null ? "" : " " + chosenMap) + " confirm");
                return;
            }
            int removed = this.removeInactive(found, sender.getName(), chosenDays);
            this.send(sender, "privat-cleanup-done", "%count%", String.valueOf(removed), "%days%", String.valueOf(chosenDays));
        });
    }

    /** Удалить приваты: блок, регион, запись; отчёт в cleanup/privates.log. / Remove privates and write a report. */
    int removeInactive(List<Privat> found, String by, long days) {
        List<String> report = new ArrayList<>();
        String now = java.time.LocalDateTime.now().withNano(0).toString();
        int removed = 0;
        for (Privat privat : found) {
            if (!this.privats.containsKey(privat.key()) || !Inactivity.away(privat.owner, days)) {
                continue; // уже удалён или игрок зашёл / already gone or the player came back
            }
            report.add(now + " " + by + " removed " + privat.region() + " of " + this.name(privat.owner) + " (" + privat.owner + ") at "
                    + privat.world + " " + privat.x + " " + privat.y + " " + privat.z + ", type " + privat.type + ", away "
                    + Inactivity.daysAway(privat.owner) + " days");
            Privat gone = privat;
            this.remove(gone);
            World world = Bukkit.getWorld(gone.world);
            if (world != null) {
                org.bukkit.Location location = new org.bukkit.Location(world, gone.x, gone.y, gone.z);
                this.plugin.tasks().location(location, () -> world.getBlockAt(gone.x, gone.y, gone.z).setType(Material.AIR, false));
            }
            removed++;
        }
        Inactivity.report(this.plugin.getDataFolder(), "privates", report);
        if (removed > 0) {
            this.plugin.audit(by + " cleaned up " + removed + " private(s) of players away " + days + "+ days");
            this.plugin.getLogger().info("private-blocks: removed " + removed + " private(s) of players away " + days + "+ days (cleanup/privates.log).");
        }
        return removed;
    }

    /** Автоочистка: выключена по умолчанию, раз в сутки, срок auto-days (365). / Auto cleanup: off by default, daily. */
    private void autoCleanup() {
        if (!this.config.getBoolean("cleanup.auto", false)) {
            return;
        }
        long now = System.currentTimeMillis();
        long last = number(this.meta(this.plugin.worldKey("privat-cleanup-last")), 0);
        if (now - last < Inactivity.DAY) {
            return;
        }
        this.meta(this.plugin.worldKey("privat-cleanup-last"), String.valueOf(now));
        long days = Math.max(1, this.config.getLong("cleanup.auto-days", 365));
        this.removeInactive(this.inactive(days, null), "auto-cleanup", days);
    }

    private String meta(String key) {
        try {
            return this.storage().getMeta(key);
        } catch (SQLException exception) {
            return null;
        }
    }

    private void meta(String key, String value) {
        this.plugin.tasks().async(() -> {
            try {
                this.storage().setMeta(key, value == null || value.isEmpty() ? null : value);
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("private-blocks: " + exception.getMessage());
            }
        });
    }

    public void stop() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        for (TextDisplay display : this.holograms.values()) {
            try {
                if (Bukkit.isPrimaryThread() || !this.plugin.isEnabled()) {
                    display.remove(); // при выключении задачи уже нельзя ставить / no tasks while disabling
                } else {
                    this.plugin.tasks().location(display.getLocation(), display::remove);
                }
            } catch (RuntimeException ignored) {
                // голограмма не сохраняется в мир и исчезнет сама / not saved to the world, it goes away anyway
            }
        }
        this.holograms.clear();
    }

    boolean inWorld(World world) {
        return world != null && this.profile(world.getName()) != null;
    }

    /** Настройки карты, к которой относится мир; null — приватов там нет. / The map settings of a world; null — none. */
    Profile profile(String world) {
        if (world == null) {
            return null;
        }
        String lower = world.toLowerCase(Locale.ROOT);
        for (Profile profile : this.profiles) {
            if (profile.worlds().contains(lower)) {
                return profile;
            }
        }
        return null;
    }

    ConfigurationSection cfg(String world) {
        Profile profile = this.profile(world);
        return profile == null ? EMPTY : profile.cfg();
    }

    ConfigurationSection cfg(Privat privat) {
        return this.cfg(privat.world);
    }

    Map<String, Type> types(String world) {
        Profile profile = this.profile(world);
        return profile == null ? Map.of() : profile.types();
    }

    static List<String> cfgList(ConfigurationSection section, String key) {
        List<String> values = new ArrayList<>();
        for (String value : section.getStringList(key)) {
            if (value != null && !value.isBlank()) {
                values.add(value.trim());
            }
        }
        return values;
    }

    /** Все миры с приватами. / Every world with privates. */
    List<String> allWorlds() {
        List<String> worlds = new ArrayList<>();
        this.profiles.forEach(profile -> worlds.addAll(profile.worlds()));
        return worlds;
    }

    /** Карта для магазина и подсказок: мир игрока, затем shop.worlds, затем первая. / A map for the shop and hints. */
    Profile profileFor(Player player) {
        Profile here = this.profile(player.getWorld().getName());
        if (here != null) {
            return here;
        }
        for (Profile profile : this.profiles) {
            for (String world : profile.cfg().getStringList("shop.worlds")) {
                if (world.equalsIgnoreCase(player.getWorld().getName())) {
                    return profile;
                }
            }
        }
        return this.profiles.isEmpty() ? null : this.profiles.get(0);
    }

    Privat privatAt(Location location) {
        if (location.getWorld() == null) {
            return null;
        }
        String world = location.getWorld().getName();
        for (Privat privat : this.privats.values()) {
            if (privat.contains(world, location.getBlockX(), location.getBlockY(), location.getBlockZ())) {
                return privat;
            }
        }
        return null;
    }

    Privat core(Block block) {
        return this.privats.get(key(block.getWorld().getName(), block.getX(), block.getY(), block.getZ()));
    }

    private Type type(Privat privat) {
        Type type = this.types(privat.world).get(privat.type);
        return type != null ? type : new Type(privat.type, Material.STONE, privat.type, privat.half * 2 + 1, 0, privat.max, privat.max,
                BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, false, "", "");
    }

    private int owned(UUID uuid, Profile profile) {
        int count = 0;
        for (Privat privat : this.privats.values()) {
            if (privat.owner.equals(uuid) && (profile == null || this.profile(privat.world) == profile)) {
                count++;
            }
        }
        return count;
    }

    private int limitOf(Player player, Profile profile) {
        List<String> permissions = new ArrayList<>();
        player.getEffectivePermissions().forEach(info -> {
            if (info.getValue()) {
                permissions.add(info.getPermission());
            }
        });
        // 1.5.4: предел привилегии (game/ranks.yml), если он больше / the privilege's limit when it is bigger
        return this.plugin.extras().ranks().most(player, limit(permissions, profile == null ? 3 : profile.cfg().getInt("limit", 3)), Ranks.Rank::privates);
    }

    private String name(UUID uuid) {
        String name = this.plugin.service().nameOf(uuid);
        return name == null ? uuid.toString().substring(0, 8) : name;
    }

    private String typeName(Privat privat) {
        return this.displayName(this.type(privat));
    }

    /** Название вида: name из config.yml или текст privat-type-<id> на языке сервера. / The type's display name. */
    String displayName(Type type) {
        if (type.name() != null && !type.name().isBlank()) {
            return Text.color(type.name());
        }
        String key = "privat-type-" + type.id();
        String text = this.plugin.lang().server(key);
        return text.equals(key) ? type.id() : text;
    }

    private String size(Privat privat) {
        int side = privat.half * 2 + 1;
        return side + "x" + side;
    }

    private boolean admin(CommandSender sender) {
        return sender.hasPermission("ibeconomy.privat.admin");
    }

    // ------------------------------------------------------------------ items

    ItemStack item(Type type, int amount) {
        ItemStack item = new ItemStack(type.material(), Math.max(1, amount));
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(this.displayName(type));
            meta.setLore(this.lines(null, "privat-item-lore", "%size%", type.size() + "x" + type.size(), "%hp%", String.valueOf(type.durability())));
            meta.getPersistentDataContainer().set(this.itemKey, PersistentDataType.STRING, type.id());
            item.setItemMeta(meta);
        }
        return item;
    }

    private Type typeOf(ItemStack item, Material placed, Profile profile) {
        String tagged = null;
        if (item != null && item.hasItemMeta()) {
            tagged = item.getItemMeta().getPersistentDataContainer().get(this.itemKey, PersistentDataType.STRING);
        }
        if (tagged != null) {
            return profile == null ? null : profile.types().get(tagged);
        }
        for (Type type : profile == null ? List.<Type>of() : profile.types().values()) {
            if (type.material() == placed && !this.boughtOnly(type, profile)) {
                return type;
            }
        }
        return null;
    }

    /** 1.5.2: вид работает только купленным или выданным (source: item у вида или у карты). / Works only when bought or given. */
    private boolean boughtOnly(Type type, Profile profile) {
        String source = type.source() == null || type.source().isBlank() ? profile.cfg().getString("source", "any") : type.source();
        return !"any".equalsIgnoreCase(source);
    }

    /** Почему блок встал как обычный: не чаще раза в минуту. / Why the block is a normal one: once a minute at most. */
    private void why(Player player, String key, Object... placeholders) {
        long now = System.currentTimeMillis();
        String id = player.getUniqueId() + key;
        this.told.values().removeIf(until -> until < now);
        if (this.told.putIfAbsent(id, now + 60_000L) == null) {
            this.send(player, key, placeholders);
        }
    }

    private final Map<String, Long> told = new ConcurrentHashMap<>();

    private boolean tagged(ItemStack item) {
        return item != null && item.hasItemMeta() && item.getItemMeta().getPersistentDataContainer().has(this.itemKey, PersistentDataType.STRING);
    }

    private List<String> lines(CommandSender viewer, String key, Object... placeholders) {
        String text = viewer == null ? this.plugin.lang().server(key, placeholders) : this.plugin.lang().get(viewer, key, placeholders);
        List<String> lines = new ArrayList<>();
        for (String line : text.split("\n")) {
            lines.add(Text.color(line));
        }
        return lines;
    }

    // ------------------------------------------------------------------ placing and breaking

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        if (!this.enabled || !this.loaded || this.profiles.isEmpty()) {
            return;
        }
        Player player = event.getPlayer();
        Block block = event.getBlockPlaced();
        ItemStack hand = event.getItemInHand();
        Profile profile = this.profile(block.getWorld().getName());
        boolean tagged = this.tagged(hand);
        if (profile == null) {
            if (tagged) {
                event.setCancelled(true);
                this.send(player, "privat-wrong-world", "%worlds%", String.join(", ", this.allWorlds()));
            }
            return;
        }
        ConfigurationSection cfg = profile.cfg();
        Type type = this.typeOf(hand, block.getType(), profile);
        if (type == null) {
            if (tagged) {
                event.setCancelled(true);
                this.send(player, "privat-wrong-world", "%worlds%", String.join(", ", this.allWorlds()));
            } else if (!player.isSneaking() && !this.toggledOff(player.getUniqueId()) && player.hasPermission("ibeconomy.privat")
                    && this.privatAt(block.getLocation()) == null) {
                for (Type bought : profile.types().values()) {
                    if (bought.material() == block.getType()) {
                        this.why(player, "privat-bought-only", "%type%", this.displayName(bought), "%command%", "/" + this.commandName("privat") + " shop");
                        break;
                    }
                }
            }
            return;
        }
        if (player.isSneaking() && cfg.getBoolean("sneak-places-normal-block", true)) {
            return;
        }
        if (this.toggledOff(player.getUniqueId()) || !player.hasPermission("ibeconomy.privat")) {
            return;
        }
        if (this.plugin.extras().clanSystem().bases.at(block.getLocation()) != null) {
            return; // 1.5.3: на базе клана блоки приватов — обычные / on a clan base private blocks are normal ones
        }
        Privat around = this.privatAt(block.getLocation());
        if (around != null) {
            // Внутри привата блок ставится как обычный (стройка из блоков привата). / Inside a private it is a normal block.
            this.why(player, "privat-inside", "%owner%", this.name(around.owner));
            return;
        }
        int limit = this.limitOf(player, profile);
        if (this.owned(player.getUniqueId(), profile) >= limit) {
            event.setCancelled(true);
            this.send(player, "privat-limit", "%limit%", String.valueOf(limit));
            return;
        }
        World world = block.getWorld();
        int[][] corners = bounds(block.getX(), block.getY(), block.getZ(), type.half(), type.height(), world.getMinHeight(), world.getMaxHeight() - 1);
        int priority = cfg.getInt("priority", 10);
        String blocking = blockingRegion(WorldGuardBridge.overlapping(world, corners[0], corners[1]), player.getUniqueId(), priority,
                cfg.getBoolean("allow-inside-lower-priority", true));
        if (blocking != null) {
            event.setCancelled(true);
            this.send(player, "privat-overlap", "%region%", blocking);
            return;
        }
        Map<String, String> flags = new LinkedHashMap<>();
        ConfigurationSection flagSection = cfg.getConfigurationSection("flags");
        if (flagSection != null) {
            for (String flag : flagSection.getKeys(false)) {
                flags.put(flag, flagSection.getString(flag, ""));
            }
        }
        String region = regionId(block.getX(), block.getY(), block.getZ());
        if (!WorldGuardBridge.create(world, region, corners[0], corners[1], player.getUniqueId(), priority, flags)) {
            event.setCancelled(true);
            this.send(player, "privat-error");
            return;
        }
        Privat privat = new Privat(0, player.getUniqueId(), world.getName(), block.getX(), block.getY(), block.getZ(), type.id(), type.half(),
                corners[0][1], corners[1][1], type.durability(), type.durability());
        privat.hidden = type.hidden();
        this.privats.put(privat.key(), privat);
        this.plugin.tasks().async(() -> {
            try {
                privat.id = this.storage().addRecord(KIND, privat.owner, this.plugin.worldKey(privat.world), privat.type, BigDecimal.valueOf(privat.hp), privat.extra(), 0L);
                this.refreshHologram(privat);
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("private-blocks: " + exception.getMessage());
            }
        });
        this.did(player.getUniqueId(), "privat-place", type.id());
        this.send(player, "privat-created", "%type%", this.displayName(type), "%size%", this.size(privat), "%hp%", String.valueOf(type.durability()));
        if (!privat.hidden) {
            this.border(player, privat, cfg.getInt("border-seconds", 5));
            if (cfg.getBoolean("lightning-on-place", false)) {
                world.strikeLightningEffect(block.getLocation());
            }
        }
        this.sound(player, cfg.getString("sounds.create", "minecraft:block.beacon.activate"));
        this.inside.remove(player.getUniqueId());
        this.refreshHologram(privat);
    }

    /** Игрок выключил создание приватов (/privat toggle); хранится в памяти, читается при входе. / Toggled off. */
    private boolean toggledOff(UUID uuid) {
        return this.off.contains(uuid);
    }

    private void loadToggle(UUID uuid) {
        this.plugin.tasks().async(() -> {
            if ("1".equals(this.data(uuid, "privat-off"))) {
                this.off.add(uuid);
            } else {
                this.off.remove(uuid);
            }
        });
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (!this.enabled) {
            return;
        }
        Privat privat = this.core(event.getBlock());
        if (privat == null) {
            return;
        }
        Player player = event.getPlayer();
        boolean admin = this.admin(player);
        if (!privat.owner.equals(player.getUniqueId()) && !admin) {
            event.setCancelled(true);
            this.send(player, "privat-not-owner");
            return;
        }
        if (privat.raiding(System.currentTimeMillis()) && !admin) {
            event.setCancelled(true);
            this.send(player, "privat-raid-locked");
            return;
        }
        event.setDropItems(false);
        this.remove(privat);
        Type type = this.types(privat.world).get(privat.type);
        if (type != null && privat.owner.equals(player.getUniqueId())) {
            for (ItemStack left : player.getInventory().addItem(this.item(type, 1)).values()) {
                player.getWorld().dropItemNaturally(player.getLocation(), left);
            }
        }
        this.send(player, "privat-removed");
    }

    /** Убрать приват: регион, запись, голограмму. Блок не трогает. / Remove a private: region, record, hologram. */
    void remove(Privat privat) {
        this.privats.remove(privat.key());
        World world = Bukkit.getWorld(privat.world);
        WorldGuardBridge.remove(world, privat.region());
        this.removeHologram(privat);
        long id = privat.id;
        this.plugin.tasks().async(() -> {
            try {
                if (id > 0) {
                    this.storage().deleteRecord(id);
                    this.storage().setMeta("privat-eff:" + id, null);
                    this.storage().setMeta("privat-home:" + id, null);
                    this.storage().setMeta("privat-quiet:" + id, null);
                    privat.clan = null;
                    this.saveClan(privat);
                }
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("private-blocks: " + exception.getMessage());
            }
        });
    }

    private void save(Privat privat) {
        this.plugin.tasks().async(() -> {
            synchronized (privat) {
                if (privat.id <= 0) {
                    return;
                }
                BigDecimal hp = BigDecimal.valueOf(privat.hp);
                try {
                    if (!this.storage().updateRecord(privat.id, privat.savedHp, hp, privat.extra(), privat.shield)) {
                        // запись изменили в обход — перезаписать по текущему значению / changed elsewhere — write over it
                        for (Rows.Record record : this.storage().records(KIND, privat.owner)) {
                            if (record.id() == privat.id) {
                                this.storage().updateRecord(privat.id, record.amount(), hp, privat.extra(), privat.shield);
                            }
                        }
                    }
                    privat.savedHp = hp;
                } catch (SQLException exception) {
                    this.plugin.getLogger().warning("private-blocks: " + exception.getMessage());
                }
            }
        });
    }

    // ------------------------------------------------------------------ explosions, raids

    @EventHandler(priority = EventPriority.LOWEST)
    public void onExplodeFirst(EntityExplodeEvent event) {
        if (this.enabled && this.inWorld(event.getLocation().getWorld())) {
            this.exploding.put(event, new ArrayList<>(event.blockList()));
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBlockExplodeFirst(BlockExplodeEvent event) {
        if (this.enabled && this.inWorld(event.getBlock().getWorld())) {
            this.exploding.put(event, new ArrayList<>(event.blockList()));
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onExplode(EntityExplodeEvent event) {
        List<Block> before = this.exploding.remove(event);
        if (before != null) {
            boolean cancelled = this.explode(event.getLocation(), event.getEntityType().name(), before, event.blockList(), event.isCancelled());
            event.setCancelled(cancelled);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onBlockExplode(BlockExplodeEvent event) {
        List<Block> before = this.exploding.remove(event);
        if (before != null) {
            boolean cancelled = this.explode(event.getBlock().getLocation(), "BLOCK", before, event.blockList(), event.isCancelled());
            event.setCancelled(cancelled);
        }
    }

    /** Взрыв в мире приватов. Возвращает, отменён ли взрыв. / An explosion in a private world; returns whether it is cancelled. */
    private boolean explode(Location center, String source, List<Block> before, List<Block> list, boolean cancelled) {
        long now = System.currentTimeMillis();
        String world = center.getWorld().getName();
        ConfigurationSection cfg = this.cfg(world);
        double radius = cfg.getDouble("damage-radius", 4.0);
        boolean damages = cfgList(cfg, "damaged-by").stream().anyMatch(name -> name.equalsIgnoreCase(source));
        for (Privat privat : new ArrayList<>(this.privats.values())) {
            if (!privat.world.equalsIgnoreCase(world) || !damages || cancelled && !cfg.getBoolean("damage-when-cancelled", true)) {
                continue;
            }
            double dx = privat.x + 0.5 - center.getX();
            double dy = privat.y + 0.5 - center.getY();
            double dz = privat.z + 0.5 - center.getZ();
            if (dx * dx + dy * dy + dz * dz <= radius * radius && !privat.shielded(now)) {
                this.damage(privat, center.getWorld().getBlockAt(privat.x, privat.y, privat.z));
            }
        }
        boolean breakInside = cfg.getBoolean("explosions-break-blocks", true);
        List<Block> allowed = new ArrayList<>();
        for (Block block : before) {
            Privat in = this.privatAt(block.getLocation());
            if (in == null) {
                continue;
            }
            boolean core = in.x == block.getX() && in.y == block.getY() && in.z == block.getZ();
            if (core || !breakInside || in.shielded(now)) {
                list.remove(block);
            } else {
                allowed.add(block);
                if (!cancelled && !list.contains(block)) {
                    list.add(block);
                }
            }
        }
        if (cancelled && !allowed.isEmpty()) {
            // Взрыв отменили (WorldGuard): ломаем только блоки внутри приватов. / Cancelled: break only blocks inside privates.
            list.clear();
            list.addAll(allowed);
            return false;
        }
        return cancelled;
    }

    /** Взрыв рядом с блоком привата: -1 прочности, рейд. / An explosion near a private block: -1 durability, a raid. */
    void damage(Privat privat, Block block) {
        long now = System.currentTimeMillis();
        boolean started;
        int left;
        synchronized (privat) {
            privat.hp--;
            privat.lastHit = now;
            started = !privat.raiding(now);
            privat.raid = now + this.cfg(privat).getLong("raid.seconds", 120) * 1000L;
            left = privat.hp;
        }
        if (left <= 0) {
            block.setType(Material.AIR, false);
            this.remove(privat);
            this.notifyMembers(privat, "privat-destroyed", "%coords%", privat.x + " " + privat.y + " " + privat.z);
            return;
        }
        this.save(privat);
        this.refreshHologram(privat);
        if (started && this.cfg(privat).getBoolean("raid.notify", true)) {
            this.notifyMembers(privat, "privat-raid-started", "%coords%", privat.x + " " + privat.y + " " + privat.z, "%hp%", String.valueOf(left),
                    "%max%", String.valueOf(privat.max));
            for (UUID uuid : this.audience(privat)) {
                Player player = Bukkit.getPlayer(uuid);
                if (player != null) {
                    this.plugin.tasks().player(player, () -> {
                        player.sendTitle(Text.color(this.plugin.lang().get(player, "privat-raid-title")),
                                Text.color(this.plugin.lang().get(player, "privat-raid-subtitle", "%coords%", privat.x + " " + privat.y + " " + privat.z)), 5, 60, 10);
                        this.sound(player, this.cfg(privat).getString("sounds.raid", "minecraft:entity.wither.spawn"));
                    });
                }
            }
        } else {
            for (UUID uuid : this.audience(privat)) {
                Player player = Bukkit.getPlayer(uuid);
                if (player != null) {
                    this.actionBar(player, this.plugin.lang().get(player, "privat-raid-hit", "%hp%", String.valueOf(left), "%max%", String.valueOf(privat.max)));
                }
            }
        }
    }

    private Set<UUID> audience(Privat privat) {
        Set<UUID> all = new HashSet<>(privat.members);
        all.addAll(privat.clanAdded);
        all.add(privat.owner);
        return all;
    }

    private void notifyMembers(Privat privat, String key, Object... placeholders) {
        for (UUID uuid : this.audience(privat)) {
            this.tell(uuid, key, placeholders);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onChange(EntityChangeBlockEvent event) {
        if (this.enabled && this.core(event.getBlock()) != null) {
            event.setCancelled(true); // визер, эндермен, падающие блоки / wither, endermen, falling blocks
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPistonExtend(BlockPistonExtendEvent event) {
        if (this.enabled && event.getBlocks().stream().anyMatch(block -> this.core(block) != null)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPistonRetract(BlockPistonRetractEvent event) {
        if (this.enabled && event.getBlocks().stream().anyMatch(block -> this.core(block) != null)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onInteract(PlayerInteractEvent event) {
        if (!this.enabled || event.getAction() != Action.RIGHT_CLICK_BLOCK || event.getHand() != EquipmentSlot.HAND
                || event.getClickedBlock() == null || event.getPlayer().isSneaking()) {
            return;
        }
        Privat privat = this.core(event.getClickedBlock());
        if (privat == null) {
            return;
        }
        Player player = event.getPlayer();
        if (privat.member(player.getUniqueId()) || this.admin(player)) {
            event.setCancelled(true);
            this.menu(player, privat);
        } else if (!privat.hidden) {
            this.actionBar(player, this.plugin.lang().get(player, "privat-stranger", "%type%", this.typeName(privat), "%owner%", this.name(privat.owner),
                    "%hp%", String.valueOf(privat.hp), "%max%", String.valueOf(privat.max)));
        }
    }

    // ------------------------------------------------------------------ every second: enter/leave, effects, raid timers

    private void second() {
        if (!this.enabled || !this.loaded) {
            return;
        }
        long now = System.currentTimeMillis();
        for (Privat privat : this.privats.values()) {
            if (privat.raid > now - 2000) {
                this.refreshHologram(privat);
            }
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.plugin.tasks().player(player, () -> this.check(player, now));
        }
    }

    private void check(Player player, long now) {
        UUID uuid = player.getUniqueId();
        Privat privat = this.inWorld(player.getWorld()) ? this.privatAt(player.getLocation()) : null;
        if (privat != null && !privat.insider(uuid)) {
            privat = null;
        }
        String before = this.inside.get(uuid);
        if (privat != null) {
            if (!privat.key().equals(before)) {
                this.inside.put(uuid, privat.key());
                this.notice(player, this.cfg(privat), "privat-enter", "%type%", this.typeName(privat), "%owner%", this.name(privat.owner));
            }
            for (Map.Entry<String, Long> effect : privat.effects.entrySet()) {
                PotionEffectType type = effectType(effect.getKey());
                if (type != null && effect.getValue() > now) {
                    int level = Math.max(1, this.cfg(privat).getInt("effects.list." + effect.getKey() + ".level", 1));
                    player.addPotionEffect(new PotionEffect(type, 60, level - 1, true, false, true));
                }
            }
        } else if (before != null) {
            this.inside.remove(uuid);
            Privat left = this.privats.get(before);
            this.notice(player, left == null ? this.cfg(player.getWorld().getName()) : this.cfg(left), "privat-leave");
        }
    }

    private void notice(Player player, ConfigurationSection cfg, String key, Object... placeholders) {
        String mode = cfg.getString("enter-leave-message", "chat").toLowerCase(Locale.ROOT);
        if (mode.equals("off") || mode.equals("false")) {
            return;
        }
        if (mode.equals("actionbar")) {
            this.actionBar(player, this.plugin.lang().get(player, key, placeholders));
        } else {
            this.send(player, key, placeholders);
        }
    }

    static PotionEffectType effectType(String name) {
        String lower = name.toLowerCase(Locale.ROOT);
        try {
            PotionEffectType type = org.bukkit.Registry.EFFECT.get(NamespacedKey.minecraft(lower));
            if (type != null) {
                return type;
            }
        } catch (Throwable ignored) {
            // старый API / older API
        }
        @SuppressWarnings("deprecation")
        PotionEffectType type = PotionEffectType.getByName(lower.toUpperCase(Locale.ROOT));
        return type;
    }

    private void actionBar(Player player, String text) {
        this.plugin.tasks().player(player, () -> player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(Text.color(text))));
    }

    private void sound(Player player, String sound) {
        if (sound == null || sound.isBlank()) {
            return;
        }
        try {
            player.playSound(player.getLocation(), sound, 1f, 1f);
        } catch (RuntimeException ignored) {
            // неверный звук / bad sound name
        }
    }

    @Override
    public void minute() {
        if (!this.loaded) {
            return;
        }
        this.autoCleanup();
        long now = System.currentTimeMillis();
        for (Privat privat : this.privats.values()) {
            if (privat.shield > 0 || !privat.effects.isEmpty()) {
                privat.effects.values().removeIf(until -> until <= now);
                this.refreshHologram(privat);
            }
        }
        // Участники могли поменяться через /rg addmember. / Members could change through /rg addmember.
        this.plugin.tasks().global(() -> {
            for (Privat privat : this.privats.values()) {
                World world = Bukkit.getWorld(privat.world);
                if (world != null) {
                    privat.members = own(world, privat);
                }
            }
        });
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.inside.remove(event.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if (!this.enabled) {
            return;
        }
        Player player = event.getPlayer();
        this.loadToggle(player.getUniqueId());
        for (Privat privat : this.privats.values()) {
            TextDisplay display = this.holograms.get(privat.key());
            if (privat.hidden && display != null && privat.insider(player.getUniqueId())) {
                this.plugin.tasks().player(player, () -> player.showEntity(this.plugin, display));
            }
        }
    }

    // ------------------------------------------------------------------ holograms

    /** Строка с этим плейсхолдером относится к этой части привата. / Which part of a private a placeholder belongs to. */
    static final Map<String, String> LINE_PARTS = Map.of("%type%", "type", "%owner%", "owner", "%size%", "size", "%hearts%", "durability",
            "%hp%", "durability", "%max%", "durability", "%shield%", "shield", "%id%", "id");

    /**
     * Оставить только строки нужных частей (type, owner, size, durability, shield, id). Строка без этих плейсхолдеров остаётся.
     * Keep only the lines of the wanted parts (type, owner, size, durability, shield, id). A line without them stays.
     */
    static String keepLines(String template, java.util.Collection<String> parts) {
        List<String> kept = new ArrayList<>();
        for (String line : template.split("\n", -1)) {
            boolean keep = true;
            for (Map.Entry<String, String> part : LINE_PARTS.entrySet()) {
                if (line.contains(part.getKey()) && !parts.contains(part.getValue())) {
                    keep = false;
                    break;
                }
            }
            if (keep) {
                kept.add(line);
            }
        }
        return String.join("\n", kept);
    }

    /** Есть ли у привата на этой карте прочность (взрывы её снимают). / Whether privates on this map have durability. */
    boolean durable(Privat privat) {
        return !cfgList(this.cfg(privat), "damaged-by").isEmpty();
    }

    /** Части привата, которые показываются на этой карте. / The parts of a private shown on this map. */
    List<String> parts(Privat privat) {
        ConfigurationSection cfg = this.cfg(privat);
        if (cfg.isList("hologram.lines")) {
            // Прочность и щит показываются, только если они есть на этой карте.
            // Durability and shield are shown only when this map has them.
            boolean durable = this.durable(privat);
            boolean shield = cfg.getBoolean("shield.enabled", true);
            List<String> lines = new ArrayList<>();
            for (String line : cfg.getStringList("hologram.lines")) {
                String part = line.trim().toLowerCase(Locale.ROOT);
                if (part.equals("durability") && !durable || part.equals("shield") && !shield) {
                    continue;
                }
                lines.add(part);
            }
            return lines;
        }
        List<String> lines = new ArrayList<>(List.of("type", "owner", "size"));
        if (this.durable(privat)) {
            lines.add("durability");
        }
        if (cfg.getBoolean("shield.enabled", true)) {
            lines.add("shield");
        }
        lines.add("id");
        return lines;
    }

    /** Текст из lang/ с нужными строками и подставленными значениями. / A lang/ text with the wanted lines, filled in. */
    String privatText(CommandSender viewer, String key, Privat privat, Object... placeholders) {
        return this.privatText(viewer, key, this.parts(privat), placeholders);
    }

    private String privatText(CommandSender viewer, String key, java.util.Collection<String> parts, Object... placeholders) {
        String template = viewer == null ? this.plugin.lang().server(key) : this.plugin.lang().get(viewer, key);
        String text = keepLines(template, parts);
        for (int i = 0; i + 1 < placeholders.length; i += 2) {
            text = text.replace(String.valueOf(placeholders[i]), String.valueOf(placeholders[i + 1]));
        }
        return Text.color(text);
    }

    /** Может ли хозяин менять надпись над своим блоком. / Whether an owner may change the label above their block. */
    private boolean ownLabel(Privat privat) {
        return this.cfg(privat).getBoolean("hologram.enabled", true) && this.cfg(privat).getBoolean("hologram.owner-toggle", true);
    }

    /** Строки надписи: что разрешено на карте, без убранных хозяином. / The label's lines: allowed on the map minus those the owner removed. */
    private List<String> shownParts(Privat privat) {
        return this.ownLabel(privat) ? this.parts(privat).stream().filter(part -> !privat.skip.contains(part)).toList() : this.parts(privat);
    }

    private String labelText(CommandSender viewer, Privat privat, java.util.Collection<String> parts) {
        long now = System.currentTimeMillis();
        String on = "privat-shield-on";
        String time = duration(privat.shield - now);
        String shield = !privat.shielded(now) ? viewer == null ? this.plugin.lang().server("privat-shield-off") : this.plugin.lang().get(viewer, "privat-shield-off")
                : viewer == null ? this.plugin.lang().server(on, "%time%", time) : this.plugin.lang().get(viewer, on, "%time%", time);
        return this.privatText(viewer, "privat-hologram", parts, "%type%", this.typeName(privat), "%owner%", this.name(privat.owner),
                "%size%", this.size(privat), "%hearts%", hearts(privat.hp, privat.max), "%hp%", String.valueOf(privat.hp), "%max%", String.valueOf(privat.max),
                "%shield%", shield, "%id%", String.valueOf(privat.id));
    }

    String hologramText(Privat privat) {
        long now = System.currentTimeMillis();
        List<String> parts = this.shownParts(privat);
        String text = parts.isEmpty() && !privat.skip.isEmpty() ? "" : this.labelText(null, privat, parts);
        if (privat.raiding(now)) {
            text = this.plugin.lang().server("privat-hologram-raid", "%time%", clock(privat.raid - now)) + "\n" + text;
        }
        if (privat.hidden) {
            text = text + "\n" + this.plugin.lang().server("privat-hologram-hidden");
        }
        return Text.color(text);
    }

    void refreshHologram(Privat privat) {
        if (!this.cfg(privat).getBoolean("hologram.enabled", true) || this.ownLabel(privat) && (privat.quiet || Text.strip(this.hologramText(privat)).isBlank())) {
            this.removeHologram(privat); // выключили и сделали /ibe reload — стоящие тоже исчезают / switched off and reloaded — the shown ones go too
            return;
        }
        World world = Bukkit.getWorld(privat.world);
        if (world == null) {
            return;
        }
        Location location = new Location(world, privat.x + 0.5, privat.y + this.cfg(privat).getDouble("hologram.height", 1.3), privat.z + 0.5);
        this.plugin.tasks().location(location, () -> this.showHologram(privat, location));
    }

    private void showHologram(Privat privat, Location location) {
        if (!location.getWorld().isChunkLoaded(privat.x >> 4, privat.z >> 4) || !this.privats.containsKey(privat.key())) {
            return;
        }
        Block block = location.getWorld().getBlockAt(privat.x, privat.y, privat.z);
        Type type = this.types(privat.world).get(privat.type);
        if (type != null && block.getType() != type.material()) {
            // Блок привата убрали в обход (WorldEdit, админ) — приват больше не действует. / The block is gone — so is the private.
            this.remove(privat);
            return;
        }
        String text = this.hologramText(privat);
        TextDisplay display = this.holograms.get(privat.key());
        HoloCare.heal(display, "privat:" + privat.key());
        if (display != null && display.isValid()) {
            display.setText(text);
            return;
        }
        display = location.getWorld().spawn(location, TextDisplay.class, spawned -> {
            spawned.setPersistent(false);
            spawned.setBillboard(Display.Billboard.CENTER);
            spawned.setAlignment(TextDisplay.TextAlignment.CENTER);
            spawned.setShadowed(true);
            spawned.setSeeThrough(false);
            spawned.setLineWidth(300);
            spawned.setViewRange((float) this.cfg(privat).getDouble("hologram.view-range", 0.5));
            spawned.setText(text);
            spawned.getPersistentDataContainer().set(this.holoKey, PersistentDataType.STRING, privat.key());
            if (privat.hidden) {
                spawned.setVisibleByDefault(false);
            }
        });
        this.holograms.put(privat.key(), display);
        if (privat.hidden) {
            for (UUID uuid : this.audience(privat)) {
                Player player = Bukkit.getPlayer(uuid);
                if (player != null) {
                    TextDisplay shown = display;
                    this.plugin.tasks().player(player, () -> player.showEntity(this.plugin, shown));
                }
            }
        }
    }

    /** 1.5.2: хозяин меняет надпись над своим блоком (бесплатно). / The owner changes the label above their block (free). */
    private void saveLabel(Privat privat) {
        this.refreshHologram(privat);
        List<String> off = new ArrayList<>(privat.skip.stream().sorted().toList());
        if (privat.quiet) {
            off.add(0, "1");
        }
        this.plugin.tasks().async(() -> {
            try {
                if (privat.id > 0) {
                    this.storage().setMeta("privat-quiet:" + privat.id, off.isEmpty() ? null : String.join(",", off));
                }
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("private-blocks: " + exception.getMessage());
            }
        });
    }

    private void quiet(Player player, Privat privat, boolean quiet) {
        if (!this.ownLabel(privat)) {
            this.send(player, "privat-off-feature");
            return;
        }
        privat.quiet = quiet;
        this.saveLabel(privat);
        this.send(player, quiet ? "privat-holo-off" : "privat-holo-on", "%command%", "/" + this.commandName("privat") + " holo on");
    }

    /** Окно надписи: вся целиком и каждая строка отдельно. / The label window: the whole one and every line. */
    void labelMenu(Player player, Privat privat) {
        if (!this.ownLabel(privat)) {
            this.send(player, "privat-off-feature");
            return;
        }
        Menu menu = new Menu(3, this.plugin.lang().get(player, "privat-menu-holo"));
        menu.set(4, Menu.item(privat.quiet ? Material.RED_DYE : Material.LIME_DYE, this.plugin.lang().get(player, privat.quiet ? "privat-menu-holo-off" : "privat-menu-holo-on"),
                this.lines(player, "privat-menu-holo-lore")), click -> {
                    privat.quiet = !privat.quiet;
                    this.saveLabel(privat);
                    this.labelMenu(click.player(), privat);
                });
        int slot = 10;
        for (String part : this.parts(privat)) {
            Material icon = switch (part) {
                case "type" -> this.type(privat).material();
                case "owner" -> Material.PLAYER_HEAD;
                case "size" -> Material.SPYGLASS;
                case "durability" -> Material.REDSTONE;
                case "shield" -> Material.SHIELD;
                case "id" -> Material.PAPER;
                default -> null;
            };
            if (icon == null || slot > 16) {
                continue;
            }
            boolean shown = !privat.skip.contains(part);
            String line = Text.strip(this.labelText(player, privat, List.of(part))).trim();
            ItemStack item = Menu.item(icon, Text.color((shown ? "&a✔ " : "&c✖ ") + line), this.lines(player, "privat-menu-holo-line"));
            menu.set(slot++, shown ? Menu.glow(item) : item, click -> {
                if (!privat.skip.remove(part)) {
                    privat.skip.add(part);
                }
                this.saveLabel(privat);
                this.labelMenu(click.player(), privat);
            });
        }
        menu.set(22, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.menu(click.player(), privat));
        menu.open(player);
    }

    private void removeHologram(Privat privat) {
        TextDisplay display = this.holograms.remove(privat.key());
        if (display != null) {
            this.plugin.tasks().location(display.getLocation(), display::remove);
        }
    }

    @EventHandler
    public void onChunkLoad(ChunkLoadEvent event) {
        if (!this.enabled || !this.loaded || !this.inWorld(event.getWorld())) {
            return;
        }
        for (Entity entity : event.getChunk().getEntities()) {
            if (entity instanceof TextDisplay display && display.getPersistentDataContainer().has(this.holoKey, PersistentDataType.STRING)
                    && this.holograms.get(display.getPersistentDataContainer().get(this.holoKey, PersistentDataType.STRING)) != display) {
                display.remove(); // осталась после сбоя / left after a crash
            }
        }
        int chunkX = event.getChunk().getX();
        int chunkZ = event.getChunk().getZ();
        String world = event.getWorld().getName();
        for (Privat privat : this.privats.values()) {
            if (privat.world.equalsIgnoreCase(world) && privat.x >> 4 == chunkX && privat.z >> 4 == chunkZ) {
                this.refreshHologram(privat);
            }
        }
    }

    // ------------------------------------------------------------------ border particles

    void border(Player player, Privat privat, int seconds) {
        int[] ticks = {Math.max(1, seconds) * 2};
        Runnable[] step = new Runnable[1];
        step[0] = () -> {
            if (!player.isOnline() || !player.getWorld().getName().equalsIgnoreCase(privat.world) || ticks[0]-- <= 0) {
                return;
            }
            double y = Math.max(privat.minY, Math.min(privat.maxY, player.getLocation().getY())) + 0.5;
            int min = -privat.half;
            int max = privat.half + 1;
            for (int i = min; i <= max; i++) {
                for (double[] point : new double[][] {{privat.x + i, privat.z + min}, {privat.x + i, privat.z + max}, {privat.x + min, privat.z + i}, {privat.x + max, privat.z + i}}) {
                    player.spawnParticle(Particle.END_ROD, point[0], y, point[1], 1, 0, 0, 0, 0);
                }
            }
            this.plugin.tasks().playerLater(player, step[0], 10L);
        };
        this.plugin.tasks().player(player, step[0]);
    }

    // ------------------------------------------------------------------ money

    private Currency moneyCurrency(String id) {
        Currency currency = id == null || id.isBlank() ? null : this.plugin.service().currencyManager().get(id);
        return currency != null ? currency : this.plugin.service().currencyManager().primary();
    }

    private String groupOf(Privat privat) {
        return this.plugin.service().groupOfWorld(privat.world);
    }

    /** Списать деньги (в фоне) → казна. / Charge money (in background) → treasury. */
    private boolean charge(Player player, Currency currency, String group, BigDecimal amount, String reason) {
        if (amount == null || amount.signum() <= 0) {
            return true;
        }
        if (!this.accounts().withdraw(player.getUniqueId(), currency, group, amount, TxType.PRIVAT, player.getName(), null, reason).success()) {
            this.send(player, "privat-not-enough", "%price%", currency.format(amount),
                    "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group)));
            return false;
        }
        this.treasury().collect("private-blocks", currency, group, amount, reason + " " + player.getName());
        return true;
    }

    // ------------------------------------------------------------------ actions

    private Privat own(Player player, boolean ownerOnly) {
        Privat privat = this.privatAt(player.getLocation());
        if (privat == null || (!privat.member(player.getUniqueId()) && !this.admin(player))) {
            this.send(player, "privat-stand-inside");
            return null;
        }
        if (ownerOnly && !privat.owner.equals(player.getUniqueId()) && !this.admin(player)) {
            this.send(player, "privat-not-owner");
            return null;
        }
        return privat;
    }

    void repair(Player player, Privat privat) {
        if (!this.durable(privat)) {
            this.send(player, "privat-off-feature"); // приваты здесь вечные / privates here are permanent
            return;
        }
        long now = System.currentTimeMillis();
        if (privat.hp >= privat.max) {
            this.send(player, "privat-repair-full");
            return;
        }
        long wait = privat.lastHit + this.cfg(privat).getLong("repair-delay-minutes", 10) * 60_000L - now;
        if (privat.raiding(now) || wait > 0) {
            this.send(player, "privat-repair-wait", "%time%", duration(Math.max(wait, privat.raid - now)));
            return;
        }
        Type type = this.type(privat);
        int points = privat.max - privat.hp;
        Currency currency = this.moneyCurrency(this.cfg(privat).getString("currency", ""));
        BigDecimal price = currency.scale(type.repairPrice().multiply(BigDecimal.valueOf(points)));
        this.plugin.tasks().async(() -> {
            if (!this.charge(player, currency, this.groupOf(privat), price, "privat repair")) {
                return;
            }
            synchronized (privat) {
                privat.hp = privat.max;
            }
            this.save(privat);
            this.refreshHologram(privat);
            this.send(player, "privat-repaired", "%hp%", String.valueOf(privat.max), "%price%", currency.format(price));
        });
    }

    void upgrade(Player player, Privat privat) {
        if (!this.durable(privat)) {
            this.send(player, "privat-off-feature");
            return;
        }
        Type type = this.type(privat);
        if (privat.max >= type.maxDurability()) {
            this.send(player, "privat-upgrade-max", "%max%", String.valueOf(type.maxDurability()));
            return;
        }
        Currency currency = this.moneyCurrency(this.cfg(privat).getString("currency", ""));
        BigDecimal price = currency.scale(type.upgradePrice());
        this.plugin.tasks().async(() -> {
            if (!this.charge(player, currency, this.groupOf(privat), price, "privat upgrade")) {
                return;
            }
            synchronized (privat) {
                privat.max++;
                privat.hp++;
            }
            this.save(privat);
            this.refreshHologram(privat);
            this.send(player, "privat-upgraded", "%max%", String.valueOf(privat.max), "%price%", currency.format(price));
        });
    }

    void shield(Player player, Privat privat, int hours) {
        if (!this.cfg(privat).getBoolean("shield.enabled", true)) {
            this.send(player, "privat-off-feature");
            return;
        }
        long now = System.currentTimeMillis();
        int maxHours = this.cfg(privat).getInt("shield.max-hours", 12);
        if (hours < 1 || hours > maxHours) {
            this.send(player, "privat-shield-hours", "%max%", String.valueOf(maxHours));
            return;
        }
        if (privat.raiding(now)) {
            this.send(player, "privat-raid-locked");
            return;
        }
        if (privat.shielded(now)) {
            this.send(player, "privat-shield-active", "%time%", duration(privat.shield - now));
            return;
        }
        if (privat.shieldNext > now) {
            this.send(player, "privat-shield-cooldown", "%time%", duration(privat.shieldNext - now));
            return;
        }
        Currency currency = this.moneyCurrency(this.cfg(privat).getString("shield.currency", ""));
        BigDecimal price = currency.scale(this.plugin.extras().ranks().discount(player, this.money(this.cfg(privat), "shield.price-per-hour", "2000"), Ranks.Rank::shieldDiscount)
                .multiply(BigDecimal.valueOf(hours)));
        this.plugin.tasks().async(() -> {
            if (!this.charge(player, currency, this.groupOf(privat), price, "privat shield " + hours + "h")) {
                return;
            }
            synchronized (privat) {
                privat.shield = now + hours * 3_600_000L;
                privat.shieldNext = privat.shield + this.cfg(privat).getLong("shield.cooldown-hours", 24) * 3_600_000L;
            }
            this.save(privat);
            this.refreshHologram(privat);
            this.notifyMembers(privat, "privat-shield-bought", "%hours%", String.valueOf(hours), "%price%", currency.format(price));
        });
    }

    void hide(Player player, Privat privat) {
        if (!this.cfg(privat).getBoolean("hide.enabled", true)) {
            this.send(player, "privat-off-feature");
            return;
        }
        if (privat.hidden) {
            this.send(player, "privat-already-hidden");
            return;
        }
        Currency currency = this.moneyCurrency(this.cfg(privat).getString("hide.currency", "rubies"));
        BigDecimal price = currency.scale(this.money(this.cfg(privat), "hide.price", "100"));
        this.plugin.tasks().async(() -> {
            if (!this.charge(player, currency, this.groupOf(privat), price, "privat hide")) {
                return;
            }
            privat.hidden = true;
            this.save(privat);
            this.removeHologram(privat);
            this.refreshHologram(privat);
            this.send(player, "privat-hidden", "%price%", currency.format(price));
        });
    }

    void buyEffect(Player player, Privat privat, String effect) {
        ConfigurationSection section = this.cfg(privat).getConfigurationSection("effects.list." + effect);
        if (section == null || !this.cfg(privat).getBoolean("effects.enabled", true) || effectType(effect) == null) {
            this.send(player, "privat-off-feature");
            return;
        }
        List<String> allowed = section.getStringList("types");
        if (!allowed.isEmpty() && allowed.stream().noneMatch(type -> type.equalsIgnoreCase(privat.type))) {
            this.send(player, "privat-effect-type", "%types%", String.join(", ", allowed));
            return;
        }
        Currency currency = this.moneyCurrency(section.getString("currency", ""));
        BigDecimal price = currency.scale(this.money(section, "price", "0"));
        long minutes = section.getLong("minutes", this.cfg(privat).getLong("effects.minutes", 60));
        this.plugin.tasks().async(() -> {
            if (!this.charge(player, currency, this.groupOf(privat), price, "privat effect " + effect)) {
                return;
            }
            long now = System.currentTimeMillis();
            privat.effects.merge(effect, now + minutes * 60_000L, (old, fresh) -> Math.max(old, now) + minutes * 60_000L);
            this.meta("privat-eff:" + privat.id, joinEffects(privat.effects, now));
            this.notifyMembers(privat, "privat-effect-bought", "%effect%", this.effectName(null, effect), "%minutes%", String.valueOf(minutes),
                    "%price%", currency.format(price));
        });
    }

    private String effectName(CommandSender viewer, String effect) {
        String key = "privat-effect-" + effect.replace('_', '-');
        String name = viewer == null ? this.plugin.lang().server(key) : this.plugin.lang().get(viewer, key);
        return name.equals(key) ? effect : name;
    }

    void members(Player player, Privat privat, String targetName, boolean add) {
        var found = this.plugin.service().find(targetName);
        OfflinePlayer target = found == null ? null : Bukkit.getOfflinePlayer(found.uuid());
        if (target == null) {
            this.send(player, "player-not-found", "%player%", targetName);
            return;
        }
        World world = Bukkit.getWorld(privat.world);
        if (add) {
            int maxMembers = this.cfg(privat).getInt("max-members", 10);
            if (privat.members.size() >= maxMembers) {
                this.send(player, "privat-members-max", "%max%", String.valueOf(maxMembers));
                return;
            }
            if (target.getUniqueId().equals(privat.owner)) {
                return;
            }
            privat.clanAdded.remove(target.getUniqueId()); // теперь добавлен самим владельцем / now added by the owner
        }
        WorldGuardBridge.member(world, privat.region(), target.getUniqueId(), add);
        privat.members = own(world, privat);
        this.syncClan(privat);
        this.send(player, add ? "privat-member-added" : "privat-member-removed", "%player%", targetName);
        if (privat.hidden) {
            this.removeHologram(privat);
            this.refreshHologram(privat);
        }
    }

    // ------------------------------------------------------------------ teleport home

    List<Privat> homes(UUID uuid) {
        List<Privat> list = new ArrayList<>();
        for (Privat privat : this.privats.values()) {
            if (privat.owner.equals(uuid) || (this.cfg(privat).getBoolean("home.members", true) && privat.members.contains(uuid))) {
                list.add(privat);
            }
        }
        list.sort(Comparator.comparingLong(privat -> privat.id));
        return list;
    }

    void home(Player player, int number) {
        if (this.plugin.extras().combat().stop(player)) {
            return;
        }
        List<Privat> homes = this.homes(player.getUniqueId());
        homes.removeIf(privat -> !this.cfg(privat).getBoolean("home.enabled", true));
        if (homes.isEmpty()) {
            this.send(player, "privat-home-none");
            return;
        }
        if (number < 1 || number > homes.size()) {
            this.send(player, "privat-home-number", "%count%", String.valueOf(homes.size()));
            return;
        }
        Privat chosen = homes.get(number - 1);
        ConfigurationSection cfg = this.cfg(chosen);
        List<String> from = cfgList(cfg, "home.from-worlds");
        if (!from.isEmpty() && from.stream().noneMatch(world -> world.equalsIgnoreCase(player.getWorld().getName())) && !this.admin(player)) {
            this.send(player, "privat-home-world", "%worlds%", String.join(", ", from));
            return;
        }
        long now = System.currentTimeMillis();
        long cooldown = cfg.getLong("home.cooldown-seconds", 60) * 1000L;
        Long used = this.homeUsed.get(player.getUniqueId());
        if (used != null && used + cooldown > now && !this.admin(player)) {
            this.send(player, "privat-home-cooldown", "%time%", clock(used + cooldown - now));
            return;
        }
        Privat privat = chosen;
        int warmup = this.admin(player) || this.plugin.extras().ranks().instantHome(player) ? 0 : Math.max(0, cfg.getInt("home.warmup-seconds", 5));
        Location start = player.getLocation();
        if (warmup > 0) {
            this.send(player, "privat-home-wait", "%seconds%", String.valueOf(warmup));
        }
        this.plugin.tasks().playerLater(player, () -> {
            Location now2 = player.getLocation();
            if (warmup > 0 && (now2.getWorld() != start.getWorld() || now2.distanceSquared(start) > 1.0)) {
                this.send(player, "privat-home-cancelled");
                return;
            }
            if (this.plugin.extras().combat().stop(player)) {
                return;
            }
            World world = Bukkit.getWorld(privat.world);
            if (world == null) {
                this.send(player, "privat-home-none");
                return;
            }
            this.plugin.tasks().location(new Location(world, privat.x, privat.y, privat.z), () -> {
                Location target = this.homeLocation(privat, world, player.getUniqueId());
                if (target == null) {
                    this.send(player, "privat-home-blocked");
                    return;
                }
                this.homeUsed.put(player.getUniqueId(), System.currentTimeMillis());
                this.plugin.tasks().player(player, () -> teleport(player, target));
                this.send(player, "privat-home-done", "%type%", this.typeName(privat));
            });
        }, Math.max(1L, warmup * 20L));
    }

    /**
     * Своя точка (/privat sethome), если её не застроили; иначе рядом с блоком привата, хоть под землёй. Встать негде — null.
     * The own point (/privat sethome) unless it has been built over; otherwise beside the private block, even underground. Nowhere to stand — null.
     */
    private Location homeLocation(Privat privat, World world, UUID uuid) {
        if (privat.home != null) {
            String[] parts = privat.home.split(",");
            if (parts.length >= 5) {
                try {
                    Location point = new Location(world, Double.parseDouble(parts[0]), Double.parseDouble(parts[1]), Double.parseDouble(parts[2]),
                            Float.parseFloat(parts[3]), Float.parseFloat(parts[4]));
                    Block eyes = point.clone().add(0, 1.6, 0).getBlock();
                    boolean wall = !eyes.isPassable() && eyes.getType().isOccluding();
                    if (!wall && eyes.getType() != Material.LAVA && point.getBlock().getType() != Material.LAVA) {
                        return point;
                    }
                } catch (NumberFormatException ignored) {
                    // старая точка / broken point
                }
            }
        }
        return NearSpot.find(world, privat.x, privat.y, privat.z, at -> privat.contains(privat.world, at.getBlockX(), at.getBlockY(), at.getBlockZ()), at -> {
            Privat other = this.privatAt(at);
            return other != null && other != privat && !other.insider(uuid);
        });
    }

    void setHome(Player player, Privat privat) {
        Location location = player.getLocation();
        privat.home = String.format(Locale.ROOT, "%.2f,%.2f,%.2f,%.1f,%.1f", location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
        this.meta("privat-home:" + privat.id, privat.home);
        this.send(player, "privat-home-set");
    }

    static void teleport(Player player, Location target) {
        try {
            player.getClass().getMethod("teleportAsync", Location.class).invoke(player, target);
        } catch (ReflectiveOperationException | RuntimeException exception) {
            player.teleport(target);
        }
    }

    // ------------------------------------------------------------------ menus

    void menu(Player player, Privat privat) {
        long now = System.currentTimeMillis();
        Type type = this.type(privat);
        Currency money = this.moneyCurrency(this.cfg(privat).getString("currency", ""));
        Menu menu = new Menu(3, this.plugin.lang().get(player, "privat-menu-title", "%type%", this.typeName(privat)));
        List<String> names = new ArrayList<>();
        privat.members.forEach(uuid -> names.add(this.name(uuid)));
        String shield = privat.shielded(now) ? this.plugin.lang().get(player, "privat-shield-on", "%time%", duration(privat.shield - now))
                : this.plugin.lang().get(player, "privat-shield-off");
        menu.set(4, Menu.item(type.material(), this.typeName(privat), List.of(this.privatText(player, "privat-menu-info", privat, "%owner%", this.name(privat.owner),
                "%size%", this.size(privat), "%hp%", String.valueOf(privat.hp), "%max%", String.valueOf(privat.max), "%shield%", shield,
                "%coords%", privat.x + " " + privat.y + " " + privat.z, "%id%", String.valueOf(privat.id)).split("\n"))), null);
        menu.set(10, Menu.head(privat.owner, this.plugin.lang().get(player, "privat-menu-members"),
                this.lines(player, this.plugin.extras().windows().on() ? "ww-privat-head" : "privat-menu-members-lore", "%members%", names.isEmpty() ? "-" : String.join(", ", names),
                        "%max%", String.valueOf(this.cfg(privat).getInt("max-members", 10)))), !this.plugin.extras().windows().on() ? null : click -> this.people(click.player(), privat));
        if (this.durable(privat)) {
            BigDecimal repair = money.scale(type.repairPrice().multiply(BigDecimal.valueOf(Math.max(0, privat.max - privat.hp))));
            menu.set(11, Menu.item(Material.ANVIL, this.plugin.lang().get(player, "privat-menu-repair"),
                    this.lines(player, "privat-menu-repair-lore", "%price%", money.format(repair), "%hp%", String.valueOf(privat.hp), "%max%", String.valueOf(privat.max))),
                    click -> {
                        click.player().closeInventory();
                        this.repair(click.player(), privat);
                    });
            menu.set(12, Menu.item(Material.EXPERIENCE_BOTTLE, this.plugin.lang().get(player, "privat-menu-upgrade"),
                    this.lines(player, "privat-menu-upgrade-lore", "%price%", money.format(type.upgradePrice()), "%max%", String.valueOf(type.maxDurability()))),
                    click -> {
                        click.player().closeInventory();
                        this.upgrade(click.player(), privat);
                    });
        }
        if (this.cfg(privat).getBoolean("shield.enabled", true)) {
            menu.set(13, Menu.item(Material.SHIELD, this.plugin.lang().get(player, "privat-menu-shield"),
                    this.lines(player, "privat-menu-shield-lore", "%shield%", shield)), click -> this.shieldMenu(click.player(), privat));
        }
        if (this.cfg(privat).getBoolean("hide.enabled", true)) {
            Currency rubies = this.moneyCurrency(this.cfg(privat).getString("hide.currency", "rubies"));
            menu.set(14, Menu.item(Material.ENDER_EYE, this.plugin.lang().get(player, privat.hidden ? "privat-menu-hidden" : "privat-menu-hide"),
                    this.lines(player, "privat-menu-hide-lore", "%price%", rubies.format(this.money(this.cfg(privat), "hide.price", "100")))),
                    privat.hidden ? null : click -> {
                        click.player().closeInventory();
                        this.hide(click.player(), privat);
                    });
        }
        if (this.cfg(privat).getBoolean("effects.enabled", true)) {
            menu.set(15, Menu.item(Material.BREWING_STAND, this.plugin.lang().get(player, "privat-menu-effects"),
                    this.lines(player, "privat-menu-effects-lore")), click -> this.effectsMenu(click.player(), privat));
        }
        menu.set(16, Menu.item(Material.SPYGLASS, this.plugin.lang().get(player, "privat-menu-view"), List.of()), click -> {
            click.player().closeInventory();
            this.border(click.player(), privat, 10);
        });
        ClanSystem clans = this.plugin.extras().clanSystem();
        if (player.getUniqueId().equals(privat.owner) && clans.active() && (privat.clan != null || clans.clanOf(player.getUniqueId()) != null)) {
            Clan clan = clans.byId(privat.clan);
            menu.set(20, Menu.item(Material.LIGHT_BLUE_BANNER, this.plugin.lang().get(player, "cl-privat-button"), this.lines(player, "cl-privat-button-lore",
                    "%clan%", clan == null ? "-" : clan.name)), click -> this.clanMenu(click.player(), privat));
        }
        if ((player.getUniqueId().equals(privat.owner) || this.admin(player)) && this.ownLabel(privat)) {
            menu.set(24, Menu.item(Material.NAME_TAG, this.plugin.lang().get(player, "privat-menu-holo"), this.lines(player, "privat-menu-holo-about")),
                    click -> this.labelMenu(click.player(), privat));
        }
        if (this.cfg(privat).getBoolean("home.enabled", true)) {
            menu.set(22, Menu.item(Material.RED_BED, this.plugin.lang().get(player, "privat-menu-sethome"), this.lines(player, "privat-menu-sethome-lore")),
                    click -> {
                        click.player().closeInventory();
                        Privat here = this.privatAt(click.player().getLocation());
                        if (here == privat) {
                            this.setHome(click.player(), privat);
                        } else {
                            this.send(click.player(), "privat-stand-inside");
                        }
                    });
        }
        menu.open(player);
    }

    // ------------------------------------------------------------------ 1.5.2: a private open to the clan

    static final List<String> CLAN_ACCESS = List.of("doors", "chests", "build");

    /** Участники, которых добавил сам владелец. / Members added by the owner. */
    private static Set<UUID> own(World world, Privat privat) {
        Set<UUID> all = new HashSet<>(WorldGuardBridge.members(world, privat.region()));
        all.removeAll(privat.clanAdded);
        return Set.copyOf(all);
    }

    private void loadClan(Privat privat) {
        String text = this.meta("privat-clan:" + privat.id);
        for (int i = 0; ; i++) {
            String part = this.meta("privat-clanm:" + privat.id + ":" + i);
            if (part == null || part.isEmpty()) {
                break;
            }
            for (String uuid : part.split(",")) {
                java.nio.ByteBuffer bytes = java.nio.ByteBuffer.wrap(java.util.Base64.getUrlDecoder().decode(uuid));
                privat.clanAdded.add(new UUID(bytes.getLong(), bytes.getLong()));
            }
        }
        String[] parts = text == null ? new String[0] : text.split(";");
        if (parts.length == 3) {
            privat.clan = parts[0];
            privat.clanMask = parts[1].matches("\\d+") ? Integer.parseInt(parts[1]) : clanMask(parts[1], parts[2]);
        }
    }

    /** Записать доступ клана (в фоне). / Save the clan's access (background). */
    private void saveClan(Privat privat) {
        if (privat.id <= 0) {
            return;
        }
        boolean gone = !this.privats.containsKey(privat.key());
        List<String> ids = new ArrayList<>();
        for (UUID uuid : gone ? Set.<UUID>of() : privat.clanAdded) {
            ids.add(java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(java.nio.ByteBuffer.allocate(16).putLong(uuid.getMostSignificantBits())
                    .putLong(uuid.getLeastSignificantBits()).array()));
        }
        try {
            this.storage().setMeta("privat-clan:" + privat.id, privat.clan == null ? null : privat.clan + ";" + privat.clanMask + ";2");
            int part = 0;
            for (; part * 10 < ids.size(); part++) {
                this.storage().setMeta("privat-clanm:" + privat.id + ":" + part, String.join(",", ids.subList(part * 10, Math.min(ids.size(), part * 10 + 10))));
            }
            for (; part < 12 && this.storage().getMeta("privat-clanm:" + privat.id + ":" + part) != null; part++) {
                this.storage().setMeta("privat-clanm:" + privat.id + ":" + part, null);
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("private-blocks: " + exception.getMessage());
        }
    }

    /** Состав или роли клана поменялись. / The clan's members or roles changed. */
    void clanChanged(String clan) {
        if (!this.loaded) {
            return;
        }
        for (Privat privat : this.privats.values()) {
            if (clan.equals(privat.clan)) {
                this.plugin.tasks().global(() -> this.syncClan(privat));
            }
        }
    }

    /** Привести регион в порядок: кто из клана имеет доступ, тот в регионе. / Bring the region in line with the clan. */
    private void syncClan(Privat privat) {
        ClanSystem clans = this.plugin.extras().clanSystem();
        World world = Bukkit.getWorld(privat.world);
        if (world == null || privat.clan == null && privat.clanAdded.isEmpty()) {
            return;
        }
        boolean changed = false;
        Set<UUID> wanted = new HashSet<>();
        if (privat.clan != null && clans.active()) {
            Clan clan = clans.byId(privat.clan);
            if (clan == null || clan.member(privat.owner) == null) {
                privat.clan = null; // владелец ушёл из клана или клана больше нет / the owner left or the clan is gone
                changed = true;
            } else {
                for (UUID uuid : clan.members.keySet()) {
                    if ((privat.clanMask >> Math.max(0, clan.rank(uuid)) * 3 & 7) != 0 && !uuid.equals(privat.owner) && !privat.members.contains(uuid)) {
                        wanted.add(uuid);
                    }
                }
            }
        }
        for (UUID uuid : List.copyOf(privat.clanAdded)) {
            if (!wanted.contains(uuid)) {
                privat.clanAdded.remove(uuid);
                if (!privat.members.contains(uuid)) {
                    WorldGuardBridge.member(world, privat.region(), uuid, false);
                }
                changed = true;
            }
        }
        for (UUID uuid : wanted) {
            if (privat.clanAdded.add(uuid)) {
                WorldGuardBridge.member(world, privat.region(), uuid, true);
                changed = true;
            }
        }
        if (changed) {
            this.plugin.tasks().async(() -> this.saveClan(privat));
            if (privat.hidden) {
                this.removeHologram(privat);
                this.refreshHologram(privat);
            }
        }
    }

    /** /privat clan [off|doors|chests|build] [роль] и меню. / /privat clan [off|doors|chests|build] [role] and the menu. */
    /** «doors/chests/build с роли …» → что какой роли можно. / "doors/chests/build from role …" → what each role may do. */
    static int clanMask(String access, String role) {
        int mask = 0;
        for (int i = Math.max(0, Clan.ROLES.indexOf(role)); i < Clan.ROLES.size(); i++) {
            mask |= (2 << Math.max(0, CLAN_ACCESS.indexOf(access))) - 1 << i * 3;
        }
        return mask;
    }

    private String accessText(Player player, Privat privat, Clan clan) {
        List<String> open = new ArrayList<>();
        for (int what = 0; what < 3; what++) {
            for (int role = 0; role < Clan.ROLES.size(); role++) {
                if (privat.clanMay(role, what)) {
                    open.add(this.plugin.lang().get(player, "cl-may-" + CLAN_ACCESS.get(what)));
                    break;
                }
            }
        }
        return this.plugin.lang().get(player, privat.clan == null ? "cl-privat-closed" : "cl-privat-open", "%clan%", clan == null ? "-" : clan.name,
                "%access%", String.join("§7, ", open));
    }

    /** Команда: /privat clan doors|chests|build [с роли] | off. / The command. */
    void clanAccess(Player player, Privat privat, String access, String role) {
        if (this.clanSet(player, privat, access.equals("off") ? 0 : clanMask(access, Clan.ROLES.contains(role) ? role : "novice"))) {
            player.sendMessage(this.plugin.lang().get(player, "prefix") + this.accessText(player, privat, this.plugin.extras().clanSystem().clanOf(player.getUniqueId())));
        }
    }

    private boolean clanSet(Player player, Privat privat, int mask) {
        Clan clan = this.plugin.extras().clanSystem().clanOf(player.getUniqueId());
        if (!privat.owner.equals(player.getUniqueId())) {
            this.send(player, "privat-not-owner");
            return false;
        }
        if (mask != 0 && clan == null) {
            this.send(player, "clan-none");
            return false;
        }
        privat.clanMask = mask;
        privat.clan = mask == 0 ? null : clan.id;
        this.syncClan(privat);
        this.plugin.tasks().async(() -> this.saveClan(privat));
        return true;
    }

    /** Таблица: сверху роли, слева что можно, на пересечении ✔ или ✖. / A table: roles on top, actions on the left, ✔ or ✖ in the cells. */
    void clanMenu(Player player, Privat privat) {
        ClanSystem clans = this.plugin.extras().clanSystem();
        Clan clan = clans.clanOf(player.getUniqueId());
        if (clan == null) {
            this.send(player, "clan-none");
            return;
        }
        int now = privat.clan == null ? 0 : privat.clanMask;
        Menu menu = new Menu(6, this.plugin.lang().get(player, "cl-privat-button"));
        menu.set(0, Menu.item(Material.BOOK, this.accessText(player, privat, clan), this.lines(player, "cl-privat-help")), null);
        Material[] icons = {Material.OAK_DOOR, Material.CHEST, Material.BRICKS};
        Material[] heads = {Material.LEATHER_HELMET, Material.CHAINMAIL_HELMET, Material.IRON_HELMET, Material.DIAMOND_HELMET, Material.GOLDEN_HELMET};
        for (int role = 0; role < 5; role++) {
            int column = 7 << role * 3;
            boolean full = (now & column) == column;
            menu.set(3 + role, Menu.item(heads[role], "§e§l" + clans.roleName(clan, Clan.ROLES.get(role), player),
                    this.lines(player, "cl-privat-role-lore", "%players%", this.roleNames(clan, role))), click -> this.clanClick(click.player(), privat, full ? now & ~column : now | column));
        }
        for (int what = 0; what < 3; what++) {
            int row = 9 + what * 9;
            String name = this.plugin.lang().get(player, "cl-may-" + CLAN_ACCESS.get(what));
            int line = 0b1001001001001 << what;
            boolean full = (now & line) == line;
            menu.set(row + 1, Menu.item(icons[what], name, this.lines(player, "cl-may-" + CLAN_ACCESS.get(what) + "-lore")),
                    click -> this.clanClick(click.player(), privat, full ? now & ~line : now | line));
            for (int role = 0; role < 5; role++) {
                int bit = 1 << role * 3 + what;
                boolean on = (now & bit) != 0;
                menu.set(row + 3 + role, Menu.item(on ? Material.LIME_CONCRETE : Material.RED_CONCRETE, this.plugin.lang().get(player, on ? "cl-access-on" : "cl-access-off"),
                        this.lines(player, "cl-access-cell", "%access%", name, "%role%", clans.roleName(clan, Clan.ROLES.get(role), player), "%players%", this.roleNames(clan, role))),
                        click -> this.clanClick(click.player(), privat, now ^ bit));
            }
        }
        menu.set(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.menu(click.player(), privat));
        menu.set(48, Menu.item(Material.EMERALD_BLOCK, this.plugin.lang().get(player, "cl-privat-all"), List.of()), click -> this.clanClick(click.player(), privat, (1 << 15) - 1));
        menu.set(50, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "cl-privat-off"), List.of()), click -> this.clanClick(click.player(), privat, 0));
        menu.open(player);
    }

    private void clanClick(Player player, Privat privat, int mask) {
        if (this.clanSet(player, privat, mask)) {
            this.clanMenu(player, privat);
        }
    }

    private String roleNames(Clan clan, int role) {
        List<String> names = new ArrayList<>();
        for (Clan.Member member : clan.members.values()) {
            if (Clan.rank(member.role) == role) {
                names.add(member.name);
            }
        }
        return names.isEmpty() ? "-" : names.size() > 5 ? String.join(", ", names.subList(0, 5)) + " +" + (names.size() - 5) : String.join(", ", names);
    }

    /** Приват, где игрок только через клан; null — не через клан. / The private where the player is only via the clan; null — not via the clan. */
    private Privat clanPrivat(Player player, Location location) {
        if (!this.enabled || !this.loaded || location == null || location.getWorld() == null) {
            return null;
        }
        Privat privat = this.privatAt(location);
        return privat == null || !privat.clanAdded.contains(player.getUniqueId()) || this.admin(player) ? null : privat;
    }

    private boolean clanDenied(Player player, Location location, int need) {
        if (this.plugin.extras().clanSystem().bases.denied(player, location, need)) { // 1.5.3: база клана / the clan base
            this.actionBar(player, this.plugin.lang().get(player, "cl-privat-no"));
            return true;
        }
        Privat privat = this.clanPrivat(player, location);
        if (privat == null) {
            return false;
        }
        Clan clan = privat.clan == null ? null : this.plugin.extras().clanSystem().byId(privat.clan);
        if (clan != null && privat.clanMay(clan.rank(player.getUniqueId()), need)) {
            return false;
        }
        this.actionBar(player, this.plugin.lang().get(player, "cl-privat-no"));
        return true;
    }

    static boolean doorLike(Material material) {
        String name = material.name();
        return name.endsWith("DOOR") || name.endsWith("FENCE_GATE") || name.endsWith("BUTTON") || name.equals("LEVER") || name.endsWith("PRESSURE_PLATE")
                || name.equals("BELL") || name.equals("CRAFTING_TABLE") || name.equals("ENDER_CHEST") || name.equals("TRIPWIRE");
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClanPlace(BlockPlaceEvent event) {
        if (this.clanDenied(event.getPlayer(), event.getBlockPlaced().getLocation(), 2)
                || event.getBlockPlaced().getType() == Material.HOPPER && this.clanDenied(event.getPlayer(), event.getBlockPlaced().getLocation(), 1)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClanBreak(BlockBreakEvent event) {
        // сундуки запрещены — сломать их ради вещей тоже нельзя / chests denied — no breaking them for the items either
        if (this.clanDenied(event.getPlayer(), event.getBlock().getLocation(), 2)
                || event.getBlock().getState() instanceof org.bukkit.inventory.InventoryHolder && this.clanDenied(event.getPlayer(), event.getBlock().getLocation(), 1)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClanBucket(org.bukkit.event.player.PlayerBucketEmptyEvent event) {
        if (this.clanDenied(event.getPlayer(), event.getBlockClicked().getRelative(event.getBlockFace()).getLocation(), 2)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClanBucket(org.bukkit.event.player.PlayerBucketFillEvent event) {
        if (this.clanDenied(event.getPlayer(), event.getBlockClicked().getLocation(), 2)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onClanUse(PlayerInteractEvent event) {
        Block block = event.getClickedBlock();
        if (block == null || event.getAction() == Action.LEFT_CLICK_BLOCK) {
            return;
        }
        if (this.clanPrivat(event.getPlayer(), block.getLocation()) == null
                && !this.plugin.extras().clanSystem().bases.guest(event.getPlayer(), block.getLocation())) {
            return;
        }
        int need = doorLike(block.getType()) ? 0 : block.getState() instanceof org.bukkit.inventory.InventoryHolder && event.getAction() == Action.RIGHT_CLICK_BLOCK ? 1 : 2;
        if (!this.clanDenied(event.getPlayer(), block.getLocation(), need)) {
            return;
        }
        event.setUseInteractedBlock(org.bukkit.event.Event.Result.DENY);
        if (event.getItem() == null || !event.getItem().getType().isEdible()) {
            event.setUseItemInHand(org.bukkit.event.Event.Result.DENY);
        }
    }

    private void clanEntity(Player player, org.bukkit.entity.Entity entity, org.bukkit.event.Cancellable event) {
        if (entity instanceof org.bukkit.entity.AbstractVillager || entity instanceof Player) {
            return;
        }
        if (this.clanDenied(player, entity.getLocation(), entity instanceof org.bukkit.inventory.InventoryHolder ? 1 : 2)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClanEntity(org.bukkit.event.player.PlayerInteractEntityEvent event) {
        this.clanEntity(event.getPlayer(), event.getRightClicked(), event);
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClanStand(org.bukkit.event.player.PlayerArmorStandManipulateEvent event) {
        if (this.clanDenied(event.getPlayer(), event.getRightClicked().getLocation(), 2)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClanHit(org.bukkit.event.entity.EntityDamageByEntityEvent event) {
        Player player = event.getDamager() instanceof Player one ? one
                : event.getDamager() instanceof org.bukkit.entity.Projectile shot && shot.getShooter() instanceof Player shooter ? shooter : null;
        if (player != null && !(event.getEntity() instanceof Player) && !(event.getEntity() instanceof org.bukkit.entity.Enemy)
                && this.clanDenied(player, event.getEntity().getLocation(), 2)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClanHanging(org.bukkit.event.hanging.HangingBreakByEntityEvent event) {
        if (event.getRemover() instanceof Player player && this.clanDenied(player, event.getEntity().getLocation(), 2)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onClanHanging(org.bukkit.event.hanging.HangingPlaceEvent event) {
        if (event.getPlayer() != null && this.clanDenied(event.getPlayer(), event.getEntity().getLocation(), 2)) {
            event.setCancelled(true);
        }
    }

    void shieldMenu(Player player, Privat privat) {
        Currency currency = this.moneyCurrency(this.cfg(privat).getString("shield.currency", ""));
        BigDecimal perHour = this.plugin.extras().ranks().discount(player, this.money(this.cfg(privat), "shield.price-per-hour", "2000"), Ranks.Rank::shieldDiscount);
        List<Integer> options = this.cfg(privat).getIntegerList("shield.options");
        if (options.isEmpty()) {
            options = List.of(1, 3, 6, 12);
        }
        Menu menu = new Menu(1, this.plugin.lang().get(player, "privat-menu-shield"));
        int slot = 0;
        for (int hours : options) {
            menu.set(slot++, Menu.item(Material.CLOCK, this.plugin.lang().get(player, "privat-shield-option", "%hours%", String.valueOf(hours)),
                    this.lines(player, "privat-shield-option-lore", "%price%", currency.format(perHour.multiply(BigDecimal.valueOf(hours))),
                            "%cooldown%", String.valueOf(this.cfg(privat).getLong("shield.cooldown-hours", 24)))), click -> {
                click.player().closeInventory();
                this.shield(click.player(), privat, hours);
            });
        }
        menu.set(8, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.menu(click.player(), privat));
        menu.open(player);
    }

    void effectsMenu(Player player, Privat privat) {
        ConfigurationSection list = this.cfg(privat).getConfigurationSection("effects.list");
        Menu menu = new Menu(2, this.plugin.lang().get(player, "privat-menu-effects"));
        int slot = 0;
        long now = System.currentTimeMillis();
        if (list != null) {
            for (String effect : list.getKeys(false)) {
                ConfigurationSection section = list.getConfigurationSection(effect);
                if (section == null || slot >= 17) {
                    continue;
                }
                Currency currency = this.moneyCurrency(section.getString("currency", ""));
                Long until = privat.effects.get(effect);
                List<String> types = section.getStringList("types");
                menu.set(slot++, Menu.item(Menu.material(section.getString("icon", "POTION"), Material.POTION), this.effectName(player, effect),
                        this.lines(player, "privat-effect-lore", "%price%", currency.format(this.money(section, "price", "0")),
                                "%minutes%", String.valueOf(section.getLong("minutes", this.cfg(privat).getLong("effects.minutes", 60))),
                                "%level%", String.valueOf(section.getInt("level", 1)),
                                "%types%", types.isEmpty() ? "*" : String.join(", ", types),
                                "%active%", until != null && until > now ? duration(until - now) : "-")), click -> {
                    click.player().closeInventory();
                    this.buyEffect(click.player(), privat, effect);
                });
            }
        }
        menu.set(17, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.menu(click.player(), privat));
        menu.open(player);
    }

    /** 1.5.2: карта, для которой покупают блок. / The map a block is bought for. */
    private record Place(Profile profile, String group) {
    }

    /** Карты с приватами, для которых можно купить блок издалека (из хаба). / Maps with privates a block can be bought for from afar. */
    private List<Place> places(Player player) {
        List<Place> out = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (Profile profile : this.profiles) {
            List<String> from = cfgList(profile.cfg(), "shop.worlds");
            if (!profile.cfg().getBoolean("shop.enabled", true)
                    || !from.isEmpty() && from.stream().noneMatch(world -> world.equalsIgnoreCase(player.getWorld().getName()))) {
                continue;
            }
            for (String world : profile.cfg().getStringList("worlds")) {
                if (Bukkit.getWorlds().stream().anyMatch(one -> one.getName().equalsIgnoreCase(world)) || this.network() != null) {
                    String group = this.plugin.service().groupOfWorld(world);
                    if (seen.add(group.toLowerCase(Locale.ROOT))) {
                        out.add(new Place(profile, group));
                    }
                }
            }
        }
        return out;
    }

    void shop(Player player) {
        this.shop(player, null);
    }

    /**
     * Магазин блоков. На карте с приватами блок сразу в инвентарь; из хаба — выбор карты, блок ждёт в /mail на ней.
     * The block shop. On a map with privates the block goes to the inventory; from the hub — pick a map, the block waits in its /mail.
     */
    void shop(Player player, String map) {
        if (this.profile(player.getWorld().getName()) != null) {
            this.shop(player, this.profileFor(player), null, null);
            return;
        }
        List<Place> places = this.places(player);
        String wanted = MapPick.resolve(this.plugin, map);
        List<Place> chosen = wanted == null ? places : places.stream().filter(place -> place.group().equalsIgnoreCase(wanted)).toList();
        if (chosen.isEmpty()) {
            List<String> open = new ArrayList<>(this.allWorlds());
            this.send(player, open.isEmpty() ? "privat-off-feature" : "privat-shop-world", "%worlds%", String.join(", ", open));
            return;
        }
        if (chosen.size() == 1) {
            this.shop(player, chosen.get(0).profile(), chosen.get(0).group(), null);
            return;
        }
        this.maps(player, chosen, 0, true, null);
    }

    /** Под одной кнопкой — карты одного вида: Анархия → Анархия 1, 2, 3… / Maps of one kind are under one button: Anarchy → Anarchy 1, 2, 3… */
    private String family(Place place) {
        String own = place.profile().cfg().getString("shop.group", "");
        return own == null || own.isBlank() ? PrivatWindow.family(place.group()) : own.trim();
    }

    private void maps(Player player, List<Place> all, int page, boolean together, Consumer<Player> back) {
        Map<String, List<Place>> families = new LinkedHashMap<>();
        for (Place place : all) {
            families.computeIfAbsent(together ? this.family(place).toLowerCase(Locale.ROOT) : place.group(), key -> new ArrayList<>()).add(place);
        }
        List<List<Place>> shown = new ArrayList<>(families.values());
        // 1.5.7: у окна выбора свой вид, а не вид первой карты / the choice has a look of its own, not the first map's
        ConfigurationSection cfg = PrivatWindow.look(this.config.getConfigurationSection("choose"));
        String title = this.config.getString("choose.title", "");
        boolean framed = PrivatWindow.framed(cfg);
        int fits = framed ? 28 : 45;
        boolean paged = shown.size() > (framed ? 28 : back == null ? 54 : 45);
        int pages = paged ? (shown.size() + fits - 1) / fits : 1;
        int at = Math.max(0, Math.min(page, pages - 1));
        List<List<Place>> here = paged ? shown.subList(at * fits, Math.min(shown.size(), (at + 1) * fits)) : shown;
        int rows = paged ? 6 : framed ? Math.max(3, Math.min(6, (here.size() + 6) / 7 + 2)) : Math.min(6, (here.size() + 8) / 9 + 1);
        Menu menu = new Menu(rows, PrivatWindow.tint(title == null || title.isBlank() ? this.plugin.lang().get(player, "privat-shop-which") : Menu.fit(this.plugin.extras().shop().localize(title, player)), this.config.getString("choose.title-color", "")));
        Map<List<Place>, Integer> places = PrivatWindow.places(here, one -> -1, rows, framed);
        PrivatWindow.decorate(this.plugin, player, menu, cfg, rows, new HashSet<>(places.values()));
        Consumer<Player> again = who -> this.maps(who, all, at, together, back);
        places.forEach((one, slot) -> {
            Place first = one.get(0);
            String own = first.profile().cfg().getString("shop.group", "");
            String name = this.plugin.groupDisplayName(first.group(), player);
            if (one.size() > 1) {
                String known = this.plugin.service().groups().resolve(this.family(first));
                name = own != null && !own.isBlank() ? Text.color(own) : known != null ? this.plugin.groupDisplayName(known, player) : PrivatWindow.familyTitle(name);
            }
            List<String> lore = one.size() > 1 ? this.lines(player, "privat-shop-maps", "%count%", String.valueOf(one.size())) : this.lines(player, "map-open-hover", "%map%", name);
            menu.set(slot, Menu.item(this.plugin.extras().customMenus().mapIcon(MapPick.shortName(first.group()), first.profile().types().values().stream().findFirst().map(Type::material).orElse(Material.GRASS_BLOCK)), "§e" + name, lore), click -> {
                if (one.size() > 1) {
                    this.maps(click.player(), one, 0, false, again);
                } else {
                    this.shop(click.player(), first.profile(), first.group(), again);
                }
            });
        });
        PrivatWindow.leave(this.plugin, player, menu, rows, new HashSet<>(places.values()), back);
        if (at > 0) {
            menu.set(48, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-prev"), List.of()), click -> this.maps(click.player(), all, at - 1, together, back));
        }
        if (at + 1 < pages) {
            menu.set(50, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-next"), List.of()), click -> this.maps(click.player(), all, at + 1, together, back));
        }
        menu.open(player);
    }

    /** Заголовок окна: свой shop.title или обычный. / The window's title: an own shop.title or the usual one. */
    private String shopTitle(Player player, ConfigurationSection cfg, String group) {
        String own = cfg == null ? "" : cfg.getString("shop.title", "");
        String colour = cfg == null ? "" : cfg.getString("shop.title-color", "");
        String name = group == null || group.equalsIgnoreCase("default") ? "" : this.plugin.groupDisplayName(group, player);
        if (own != null && !own.isBlank()) {
            return PrivatWindow.tint(Menu.fit(this.plugin.extras().shop().localize(own.replace("%map%", name), player)), colour);
        }
        // чьи это блоки, видно сразу / whose blocks these are is seen at once
        return PrivatWindow.tint(Menu.fit(this.plugin.lang().get(player, "privat-shop-title") + (name.isEmpty() ? "" : Text.color(" &8· ") + Text.strip(Text.color(name)))), colour);
    }

    /** Окно магазина этой карты — для редактора. / This map's shop window — for the editor. */
    void look(Player player, String map) {
        for (Profile profile : this.profiles) {
            if (profile.name().equalsIgnoreCase(map)) {
                String world = profile.worlds().stream().findFirst().orElse(null);
                boolean here = profile.worlds().contains(player.getWorld().getName().toLowerCase(Locale.ROOT));
                this.shop(player, profile, here || world == null ? null : this.plugin.service().groupOfWorld(world), null);
                return;
            }
        }
        this.send(player, "privat-off-feature");
    }

    /** remote — карта, на которой блок будет ждать; null — игрок уже на ней. / remote — the map where the block waits; null — the player is on it. */
    private void shop(Player player, Profile profile, String remote, Consumer<Player> back) {
        ConfigurationSection cfg = profile == null ? EMPTY : profile.cfg();
        if (profile == null || !cfg.getBoolean("shop.enabled", true)) {
            this.send(player, "privat-off-feature");
            return;
        }
        List<String> maps = cfgList(cfg, "shop.worlds");
        if (!maps.isEmpty() && maps.stream().noneMatch(world -> world.equalsIgnoreCase(player.getWorld().getName()))
                && !profile.worlds().contains(player.getWorld().getName().toLowerCase(Locale.ROOT))) {
            this.send(player, "privat-shop-world", "%worlds%", String.join(", ", maps));
            return;
        }
        String payMap = cfg.getString("shop.pay-map", "");
        String group = payMap == null || payMap.isBlank() ? remote != null ? remote : this.plugin.service().groupOf(player.getUniqueId())
                : this.plugin.service().groups().resolve(payMap) == null ? payMap : this.plugin.service().groups().resolve(payMap);
        // та же карта денег (сервер без world-groups) — сразу в руки / the same money map (no world-groups) — straight to the hands
        boolean mail = remote != null && !remote.equalsIgnoreCase(this.plugin.service().groupOf(player.getUniqueId()));
        if (mail && !this.plugin.extras().auction().enabled()) {
            this.send(player, "privat-shop-world", "%worlds%", String.join(", ", profile.cfg().getStringList("worlds"))); // почта выключена / no mailbox
            return;
        }
        List<Type> sold = new ArrayList<>();
        for (Type type : profile.types().values()) {
            if (type.price().signum() <= 0) {
                continue;
            }
            // 1.5.2: у вида может быть своя валюта (рубины) / a type may have its own currency (rubies)
            String own = type.currency() == null ? "" : type.currency();
            if (!own.isBlank() && this.plugin.service().currencyManager().get(own) == null) {
                this.plugin.getLogger().warning("private-blocks: there is no currency " + own + ", type " + type.id() + " is not sold.");
                continue; // не продавать за другую валюту по той же цене / never sell for another currency at the same price
            }
            sold.add(type);
        }
        // 1.5.7: ряды, рамка, заливка и места — из shop этой карты / rows, the frame, the fill and places come from this map's shop
        int asked = PrivatWindow.rows(cfg, sold.size());
        // из одного ряда не вернуться: для «Назад» нужен второй / there is no way back from one row: Back needs the second one
        int rows = Math.max(2, asked);
        Menu menu = new Menu(rows, this.shopTitle(player, cfg, remote != null ? remote : this.plugin.service().groupOf(player.getUniqueId())));
        Map<Type, Integer> places = PrivatWindow.places(sold, type -> cfg.getInt("types." + type.id() + ".slot", -1), rows, PrivatWindow.framed(cfg));
        PrivatWindow.decorate(this.plugin, player, menu, cfg, rows, new HashSet<>(places.values()));
        for (Map.Entry<Type, Integer> entry : places.entrySet()) {
            Type type = entry.getKey();
            String own = type.currency() == null ? "" : type.currency();
            Currency currency = this.moneyCurrency(own.isBlank() ? cfg.getString("currency", "") : own);
            menu.set(entry.getValue(), Menu.item(type.material(), this.displayName(type), this.lines(player, "privat-shop-lore", "%size%", type.size() + "x" + type.size(),
                    "%hp%", String.valueOf(type.durability()), "%max%", String.valueOf(type.maxDurability()), "%price%", currency.format(type.price()))), click -> {
                int amount = click.shift() ? 4 : 1;
                BigDecimal price = currency.scale(type.price().multiply(BigDecimal.valueOf(amount)));
                this.plugin.tasks().async(() -> {
                    if (!this.charge(click.player(), currency, group, price, "privat shop " + type.id())) {
                        return;
                    }
                    if (mail) {
                        this.plugin.extras().auction().addMail(click.player().getUniqueId(), remote, Signs.encode(this.item(type, amount)), "privat", "ah-reason-bought");
                        this.send(click.player(), "privat-bought-mail", "%type%", this.displayName(type), "%amount%", String.valueOf(amount), "%price%", currency.format(price),
                                "%map%", this.plugin.groupDisplayName(remote, click.player()));
                        return;
                    }
                    this.plugin.tasks().player(click.player(), () -> {
                        for (ItemStack left : click.player().getInventory().addItem(this.item(type, amount)).values()) {
                            click.player().getWorld().dropItemNaturally(click.player().getLocation(), left);
                        }
                    });
                    this.send(click.player(), "privat-bought", "%type%", this.displayName(type), "%amount%", String.valueOf(amount), "%price%", currency.format(price));
                });
            });
        }
        PrivatWindow.leave(this.plugin, player, menu, rows, new HashSet<>(places.values()), back);
        menu.open(player);
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        PrivateBlocks feature = this;
        List<BaseCommand> commands = new ArrayList<>();
        commands.add(new BaseCommand(this.plugin, this.commandName("privat"), this.commandAliases(List.of("privates")), "ibeconomy.privat") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                feature.command(sender, label, args);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return feature.complete(sender, args);
            }
        });
        if (this.config.getBoolean("home-command-enabled", true)) {
            String name = this.config.getString("home-command", "phome");
            commands.add(new BaseCommand(this.plugin, name == null || name.isBlank() ? "phome" : name.toLowerCase(Locale.ROOT),
                    this.config.isList("home-aliases") ? this.config.getStringList("home-aliases") : List.of("privathome"), "ibeconomy.privat.home") {
                @Override
                protected void run(CommandSender sender, String label, String[] args) {
                    if (sender instanceof Player player) {
                        feature.home(player, args.length > 0 ? (int) number(args[0], 1) : 1);
                    } else {
                        this.send(sender, "players-only");
                    }
                }

                @Override
                protected List<String> complete(CommandSender sender, String[] args) {
                    if (args.length == 1 && sender instanceof Player player) {
                        List<String> numbers = new ArrayList<>();
                        for (int i = 1; i <= feature.homes(player.getUniqueId()).size(); i++) {
                            numbers.add(String.valueOf(i));
                        }
                        return filter(numbers, args[0]);
                    }
                    return List.of();
                }
            });
        }
        return commands;
    }

    void command(CommandSender sender, String label, String[] args) {
        String action = args.length == 0 ? "help" : args[0].toLowerCase(Locale.ROOT);
        if (action.equals("give")) {
            this.give(sender, args);
            return;
        }
        if (action.equals("cleanup")) {
            this.cleanup(sender, label, args);
            return;
        }
        if (action.equals("list") && args.length > 1) {
            if (!this.admin(sender)) {
                this.send(sender, "no-permission");
                return;
            }
            var target = this.plugin.service().named(args[1]);
            this.list(sender, target.uuid(), target.name());
            return;
        }
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        if (!WorldGuardBridge.available()) {
            this.send(player, "privat-no-worldguard");
            return;
        }
        Privat privat;
        switch (action) {
            case "info" -> this.info(player);
            case "list" -> this.list(player, player.getUniqueId(), player.getName());
            case "add", "remove" -> {
                if (args.length < 2) {
                    this.raw(player, "privat-help", "%label%", label);
                    return;
                }
                privat = this.own(player, true);
                if (privat != null) {
                    this.members(player, privat, args[1], action.equals("add"));
                }
            }
            case "clan" -> {
                privat = this.own(player, true);
                if (privat == null) {
                    return;
                }
                String access = args.length < 2 ? "" : args[1].toLowerCase(Locale.ROOT);
                if (!this.plugin.extras().clanSystem().active()) {
                    this.send(player, "feature-disabled");
                } else if (access.equals("off") || CLAN_ACCESS.contains(access)) {
                    this.clanAccess(player, privat, access, args.length > 2 ? args[2].toLowerCase(Locale.ROOT) : "");
                } else {
                    this.clanMenu(player, privat);
                }
            }
            case "view" -> {
                privat = this.privatAt(player.getLocation());
                if (privat == null || privat.hidden && !privat.member(player.getUniqueId()) && !this.admin(player)) {
                    this.send(player, "privat-none-here");
                } else {
                    this.border(player, privat, 10);
                }
            }
            case "toggle" -> {
                boolean turnOff = !this.toggledOff(player.getUniqueId());
                if (turnOff) {
                    this.off.add(player.getUniqueId());
                } else {
                    this.off.remove(player.getUniqueId());
                }
                this.plugin.tasks().async(() -> this.data(player.getUniqueId(), "privat-off", turnOff ? "1" : null));
                this.send(player, turnOff ? "privat-toggle-off" : "privat-toggle-on");
            }
            case "shop", "buy" -> this.shop(player, args.length > 1 ? args[1] : null);
            case "home", "tp" -> this.home(player, args.length > 1 ? (int) number(args[1], 1) : 1);
            case "sethome" -> {
                privat = this.own(player, false);
                if (privat != null) {
                    this.setHome(player, privat);
                }
            }
            case "repair" -> {
                privat = this.own(player, false);
                if (privat != null) {
                    this.repair(player, privat);
                }
            }
            case "upgrade" -> {
                privat = this.own(player, true);
                if (privat != null) {
                    this.upgrade(player, privat);
                }
            }
            case "shield" -> {
                privat = this.own(player, true);
                if (privat != null) {
                    if (args.length > 1) {
                        this.shield(player, privat, (int) number(args[1], 0));
                    } else {
                        this.shieldMenu(player, privat);
                    }
                }
            }
            case "hide" -> {
                privat = this.own(player, true);
                if (privat != null) {
                    this.hide(player, privat);
                }
            }
            case "holo", "hologram" -> {
                privat = this.own(player, true);
                if (privat != null) {
                    String wanted = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "";
                    if (wanted.equals("on") || wanted.equals("off")) {
                        this.quiet(player, privat, wanted.equals("off"));
                    } else {
                        this.labelMenu(player, privat);
                    }
                }
            }
            case "effects", "effect" -> {
                privat = this.own(player, false);
                if (privat != null) {
                    if (args.length > 1) {
                        this.buyEffect(player, privat, args[1].toLowerCase(Locale.ROOT));
                    } else {
                        this.effectsMenu(player, privat);
                    }
                }
            }
            case "menu" -> {
                privat = this.own(player, false);
                if (privat != null) {
                    this.menu(player, privat);
                }
            }
            case "delete" -> {
                if (!this.admin(player)) {
                    this.send(player, "no-permission");
                    return;
                }
                privat = this.privatAt(player.getLocation());
                if (privat == null) {
                    this.send(player, "privat-none-here");
                    return;
                }
                Privat gone = privat;
                this.remove(gone);
                this.plugin.tasks().location(player.getLocation(), () -> {
                    World world = Bukkit.getWorld(gone.world);
                    if (world != null) {
                        world.getBlockAt(gone.x, gone.y, gone.z).setType(Material.AIR, false);
                    }
                });
                this.plugin.audit(player.getName() + " deleted private " + gone.region() + " of " + this.name(gone.owner));
                this.send(player, "privat-deleted");
            }
            default -> {
                if (args.length == 0 && this.plugin.extras().windows().on()) {
                    this.mine(player); // 1.5.7
                } else {
                    this.raw(player, "privat-help", "%label%", label);
                }
            }
        }
    }

    /** 1.5.7: /privat — окно «Мои приваты»: домой, участники, магазин, приват под ногами. / /privat — the "My privates" window: home, members, the shop, the private here. */
    void mine(Player player) {
        List<Privat> list = this.homes(player.getUniqueId());
        List<Privat> tp = new ArrayList<>(list);
        tp.removeIf(privat -> !this.cfg(privat).getBoolean("home.enabled", true));
        Menu menu = new Menu(6, this.plugin.lang().get(player, "ww-privat-title"));
        menu.set(4, new Look(this.plugin, player).text("ww-privat-help").on(Material.KNOWLEDGE_BOOK, this.plugin.lang().get(player, "tw-help-name")), null);
        for (int i = 0; i < Math.min(28, list.size()); i++) {
            Privat privat = list.get(i);
            Type type = this.type(privat);
            boolean owner = privat.owner.equals(player.getUniqueId());
            int number = tp.indexOf(privat) + 1;
            Look look = new Look(this.plugin, player).gap().text("ww-privat-where", "%world%", privat.world, "%coords%", privat.x + " " + privat.y + " " + privat.z).text("ww-privat-size", "%size%", this.size(privat));
            if (this.durable(privat)) {
                look.text("ww-privat-hp", "%hp%", String.valueOf(privat.hp), "%max%", String.valueOf(privat.max));
            }
            look.text(owner ? "ww-privat-members" : "ww-account-owner", owner ? new Object[] {"%count%", String.valueOf(privat.members.size())} : new Object[] {"%player%", this.name(privat.owner)}).gap();
            if (number > 0) {
                look.text("ww-privat-home");
            }
            if (owner) {
                look.text("ww-privat-people");
            }
            menu.set(Auction.INNER[i], look.on(type == null ? Material.STONE : type.material(), this.typeName(privat)), click -> {
                if (click.right() && owner) {
                    this.people(click.player(), privat);
                } else if (!click.right() && number > 0) {
                    click.player().closeInventory();
                    this.home(click.player(), number);
                }
            });
        }
        if (list.isEmpty()) {
            menu.set(22, Menu.item(Material.GRAY_DYE, this.plugin.lang().get(player, "ww-privat-none"), this.lines(player, "ww-privat-none-lore")), null);
        }
        Privat here = this.privatAt(player.getLocation());
        if (here != null && (here.member(player.getUniqueId()) || this.admin(player))) {
            menu.set(48, new Look(this.plugin, player).text("ww-privat-here-lore").click("look-open").on(Material.ANVIL, this.plugin.lang().get(player, "ww-privat-here")), click -> this.menu(click.player(), here));
        }
        menu.set(50, new Look(this.plugin, player).text("ww-privat-shop-lore").click("look-open").on(Material.EMERALD, this.plugin.lang().get(player, "ww-privat-shop")), click -> {
            this.plugin.extras().mainMenu().cameFrom(click.player(), "act:privats");
            this.shop(click.player(), null);
        });
        menu.open(player);
    }

    /** 1.5.7: участники привата кликом: добавить, убрать. / Members of a private by a click: add, remove. */
    void people(Player player, Privat privat) {
        if (!player.getUniqueId().equals(privat.owner) && !this.admin(player)) {
            this.send(player, "privat-not-owner");
            return;
        }
        Windows windows = this.plugin.extras().windows();
        int most = this.cfg(privat).getInt("max-members", 10);
        Menu menu = new Menu(6, this.plugin.lang().get(player, "ww-privat-people-title"));
        List<UUID> members = new ArrayList<>(privat.members);
        menu.set(4, new Look(this.plugin, player).text("ww-privat-people-help").text("ww-privat-count", "%count%", String.valueOf(members.size()), "%max%", String.valueOf(most))
                .on(Material.KNOWLEDGE_BOOK, this.typeName(privat)), null);
        for (int i = 0; i < Math.min(28, members.size()); i++) {
            String name = this.name(members.get(i));
            menu.set(Auction.INNER[i], Menu.head(members.get(i), "§e" + name, List.of(this.plugin.lang().get(player, "ww-privat-kick"))), click -> {
                if (click.shift() && click.right()) {
                    windows.act(click.player(), () -> this.members(click.player(), privat, name, false), p -> this.people(p, privat));
                }
            });
        }
        boolean full = members.size() >= most;
        menu.set(49, new Look(this.plugin, player).text("ww-privat-add-lore").click(full ? "ww-privat-full" : "look-choose").on(full ? Material.GRAY_DYE : Material.PLAYER_HEAD, this.plugin.lang().get(player, "ww-privat-add")), full ? null : click ->
                windows.pick(click.player(), this.plugin.lang().get(player, "ww-privat-people-title"), (p, who) -> windows.act(p, () -> this.members(p, privat, who, true), q -> this.people(q, privat)), true, p -> this.people(p, privat), 0));
        windows.close(menu, player, this::mine);
        menu.open(player);
    }

    private void info(Player player) {
        Privat privat = this.privatAt(player.getLocation());
        boolean insider = privat != null && (privat.member(player.getUniqueId()) || this.admin(player));
        if (privat == null || privat.hidden && !insider) {
            this.send(player, "privat-none-here");
            return;
        }
        long now = System.currentTimeMillis();
        List<String> names = new ArrayList<>();
        privat.members.forEach(uuid -> names.add(this.name(uuid)));
        String shield = privat.shielded(now) ? this.plugin.lang().get(player, "privat-shield-on", "%time%", duration(privat.shield - now))
                : this.plugin.lang().get(player, "privat-shield-off");
        for (String line : this.privatText(player, "privat-info", privat, "%type%", this.typeName(privat), "%owner%", this.name(privat.owner),
                "%size%", this.size(privat), "%hp%", String.valueOf(privat.hp), "%max%", String.valueOf(privat.max), "%shield%", shield,
                "%members%", insider ? (names.isEmpty() ? "-" : String.join(", ", names)) : "?",
                "%coords%", insider ? privat.x + " " + privat.y + " " + privat.z : "?", "%id%", String.valueOf(privat.id)).split("\n")) {
            player.sendMessage(line);
        }
        if (privat.raiding(now)) {
            this.raw(player, "privat-hologram-raid", "%time%", clock(privat.raid - now));
        }
    }

    private void list(CommandSender sender, UUID uuid, String name) {
        List<Privat> list = new ArrayList<>();
        for (Privat privat : this.privats.values()) {
            if (privat.owner.equals(uuid)) {
                list.add(privat);
            }
        }
        list.sort(Comparator.comparingLong(privat -> privat.id));
        this.raw(sender, "privat-list-title", "%player%", name, "%count%", String.valueOf(list.size()),
                "%limit%", sender instanceof Player player && player.getUniqueId().equals(uuid) ? String.valueOf(this.limitOf(player, this.profile(player.getWorld().getName()))) : "?");
        int number = 1;
        for (Privat privat : list) {
            this.raw(sender, "privat-list-line", "%n%", String.valueOf(number++), "%type%", this.typeName(privat), "%world%", privat.world,
                    "%coords%", privat.x + " " + privat.y + " " + privat.z, "%hp%", String.valueOf(privat.hp), "%max%", String.valueOf(privat.max));
        }
    }

    private void give(CommandSender sender, String[] args) {
        if (!this.admin(sender)) {
            this.send(sender, "no-permission");
            return;
        }
        if (args.length < 3) {
            this.raw(sender, "privat-help", "%label%", "privat");
            return;
        }
        Player target = Bukkit.getPlayerExact(args[1]);
        Type type = null;
        List<String> known = new ArrayList<>();
        for (Profile profile : this.profiles) {
            known.addAll(profile.types().keySet());
            if (type == null) {
                type = profile.types().get(args[2].toLowerCase(Locale.ROOT));
            }
        }
        if (target == null) {
            this.send(sender, "player-not-found", "%player%", args[1]);
            return;
        }
        if (type == null) {
            this.send(sender, "privat-unknown-type", "%types%", String.join(", ", known));
            return;
        }
        int amount = args.length > 3 ? (int) Math.max(1, Math.min(64, number(args[3], 1))) : 1;
        Type given = type;
        this.plugin.tasks().player(target, () -> {
            for (ItemStack left : target.getInventory().addItem(this.item(given, amount)).values()) {
                target.getWorld().dropItemNaturally(target.getLocation(), left);
            }
        });
        this.send(sender, "privat-given", "%player%", target.getName(), "%type%", this.displayName(type), "%amount%", String.valueOf(amount));
    }

    List<String> complete(CommandSender sender, String[] args) {
        if (args.length == 1) {
            List<String> options = new ArrayList<>(List.of("info", "list", "add", "remove", "view", "toggle", "shop", "home", "sethome", "repair",
                    "upgrade", "shield", "hide", "holo", "effects", "menu", "clan"));
            if (this.admin(sender)) {
                options.addAll(List.of("give", "delete", "cleanup"));
            }
            return filter(options, args[0]);
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        if (action.equals("cleanup") && this.admin(sender)) {
            // 1.4.4: дни, карта, confirm / days, map, confirm
            List<String> options = new ArrayList<>(List.of("90", "180", "365", "confirm"));
            options.addAll(this.plugin.service().groups().names());
            return filter(options, args[args.length - 1]);
        }
        if (args.length == 2) {
            switch (action) {
                case "clan" -> {
                    return filter(List.of("doors", "chests", "build", "off"), args[1]);
                }
                case "add", "remove", "give", "list" -> {
                    List<String> names = new ArrayList<>();
                    Bukkit.getOnlinePlayers().forEach(player -> names.add(player.getName()));
                    return filter(names, args[1]);
                }
                case "holo", "hologram" -> {
                    return filter(List.of("on", "off"), args[1]);
                }
                case "shield" -> {
                    List<String> hours = new ArrayList<>();
                    this.cfg(sender instanceof Player player ? player.getWorld().getName() : "").getIntegerList("shield.options").forEach(value -> hours.add(String.valueOf(value)));
                    return filter(hours.isEmpty() ? List.of("1", "3", "6", "12") : hours, args[1]);
                }
                case "effects", "effect" -> {
                    ConfigurationSection list = this.cfg(sender instanceof Player player ? player.getWorld().getName() : "").getConfigurationSection("effects.list");
                    return filter(list == null ? List.of() : new ArrayList<>(list.getKeys(false)), args[1]);
                }
                case "home", "tp" -> {
                    List<String> numbers = new ArrayList<>();
                    if (sender instanceof Player player) {
                        for (int i = 1; i <= this.homes(player.getUniqueId()).size(); i++) {
                            numbers.add(String.valueOf(i));
                        }
                    }
                    return filter(numbers, args[1]);
                }
                default -> {
                    return List.of();
                }
            }
        }
        if (args.length == 3 && action.equals("give")) {
            Set<String> ids = new java.util.TreeSet<>();
            this.profiles.forEach(profile -> ids.addAll(profile.types().keySet()));
            return filter(new ArrayList<>(ids), args[2]);
        }
        if (args.length == 4 && action.equals("give")) {
            return filter(List.of("1", "4", "16"), args[3]);
        }
        return List.of();
    }

    static List<String> filter(List<String> values, String prefix) {
        List<String> found = new ArrayList<>();
        String lower = prefix.toLowerCase(Locale.ROOT);
        for (String value : values) {
            if (value.toLowerCase(Locale.ROOT).startsWith(lower)) {
                found.add(value);
            }
        }
        return found;
    }

    // ------------------------------------------------------------------ placeholders

    /**
     * %ibeco_privat_count%, %ibeco_privat_limit%, %ibeco_privat_here_owner|type|hp|max|shield%, %ibeco_privat_raid%.
     */
    @Override
    public String placeholder(OfflinePlayer offline, String params) {
        if (!params.startsWith("privat_")) {
            return null;
        }
        if (offline == null) {
            return "";
        }
        UUID uuid = offline.getUniqueId();
        long now = System.currentTimeMillis();
        switch (params) {
            case "privat_count" -> {
                return String.valueOf(this.owned(uuid, null));
            }
            case "privat_limit" -> {
                Player player = offline.getPlayer();
                return player == null ? "" : String.valueOf(this.limitOf(player, this.profileFor(player)));
            }
            case "privat_raid" -> {
                for (Privat privat : this.privats.values()) {
                    if (privat.member(uuid) && privat.raiding(now)) {
                        return "true";
                    }
                }
                return "false";
            }
            default -> {
                // дальше — приват, где стоит игрок / below — the private where the player stands
            }
        }
        Player player = offline.getPlayer();
        Privat privat = player == null ? null : this.privatAt(player.getLocation());
        if (privat == null || privat.hidden && !privat.member(uuid)) {
            return "";
        }
        return switch (params) {
            case "privat_here_owner" -> this.name(privat.owner);
            case "privat_here_type" -> this.typeName(privat);
            case "privat_here_hp" -> String.valueOf(privat.hp);
            case "privat_here_max" -> String.valueOf(privat.max);
            case "privat_here_shield" -> privat.shielded(now) ? duration(privat.shield - now) : "";
            default -> "";
        };
    }
}

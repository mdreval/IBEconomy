package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.network.SharedMap;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.5.3: база клана — блок «Сердце клана», один на карту. Покупается и растёт за деньги казны этой карты, каждый день берёт
 * содержание. На raid-maps Сердце можно взорвать, на остальных картах сломать его нельзя. Защита — регион WorldGuard.
 * 1.5.3: the clan base — the "Heart of the Clan" block, one per map. Bought and upgraded with that map's bank money, takes upkeep
 * every day. On raid-maps the Heart can be blown up, elsewhere it can't be destroyed. Protection is a WorldGuard region.
 */
final class ClanBases implements Listener {
    record Level(int number, int size, int hp, BigDecimal price, BigDecimal upkeep) {
        int half() {
            return (this.size - 1) / 2;
        }
    }

    static final class Base {
        String clan = "";
        String group = "";
        /** Мир, как его знает вся сеть. / The world as the whole network knows it. */
        String world = "";
        int x;
        int y;
        int z;
        int level = 1;
        double hp;
        long shield;
        /** Режим parts: начало текущего запаса, сколько часов из него взято; часы щита подряд. / parts mode: when the current budget began, hours taken from it; shield hours in a row. */
        long shieldFrom;
        int shieldUsed;
        int shieldRow;
        long raid;
        /** До какого времени оплачено. / Paid until. */
        long paid;
        boolean pvp;
        boolean closed;
        /** Бит = роль * 3 + (0 двери, 1 сундуки, 2 стройка); новичкам — только двери. / Bit = role * 3 + (0 doors, 1 chests, 2 building). */
        int mask = 1 | 7 << 3 | 7 << 6 | 7 << 9 | 7 << 12;
        /** Союзникам: 0 — ничего, 1 — двери, 2 — и сундуки, 3 — всё. / Allies: 0 — nothing, 1 — doors, 2 — chests too, 3 — everything. */
        int ally;
        /** 1.5.6: надпись: что убрано (run, level, hp, status, own0…). / The label: what is hidden. */
        final java.util.Set<String> hidden = new java.util.TreeSet<>();
        /** Строка → стиль; свои строки. / A line → its style; own lines. */
        final Map<String, String> styles = new java.util.TreeMap<>();
        final List<String> own = new ArrayList<>();
        /** Куда смотрит надпись (player — на игрока) и видна ли она сзади. / Where the label looks (player — at the player) and whether it's seen from behind. */
        String face = "player";
        boolean both;

        String key() {
            return ClanBases.key(this.clan, this.group);
        }
    }

    /** База на этом сервере: мир и границы для быстрых проверок. / A base on this server: the world and borders for quick checks. */
    private record Spot(Base base, String world, int half) {
        boolean has(Location at) {
            return Math.abs(at.getBlockX() - this.base.x) <= this.half && Math.abs(at.getBlockZ() - this.base.z) <= this.half
                    && at.getWorld() != null && at.getWorld().getName().equalsIgnoreCase(this.world);
        }
    }

    private static final long DAY = 86_400_000L;
    private final IBEconomy plugin;
    private final ClanSystem clans;
    final SharedMap<Base> bases;
    private final NamespacedKey holoKey;
    private volatile List<Spot> spots = List.of();
    private List<Level> levels = List.of(new Level(1, 31, 10, BigDecimal.valueOf(250000), BigDecimal.valueOf(5000)));
    /** Что сейчас стоит в WorldGuard: ключ базы → подпись. / What WorldGuard has now: base key → signature. */
    private final Map<String, String> regions = new ConcurrentHashMap<>();
    private final Map<String, TextDisplay> labels = new ConcurrentHashMap<>();
    /** Обратные стороны надписей и то, как надписи повёрнуты сейчас. / The back sides of the labels and how the labels are turned now. */
    private final Map<String, TextDisplay> backs = new ConcurrentHashMap<>();
    private final Map<String, String> turned = new ConcurrentHashMap<>();
    private final Map<String, Long> warned = new ConcurrentHashMap<>();
    private final Map<UUID, String> inside = new ConcurrentHashMap<>();
    private final Map<Event, List<Block>> exploding = java.util.Collections.synchronizedMap(new java.util.WeakHashMap<>());
    private boolean started;

    ClanBases(IBEconomy plugin, ClanSystem clans, Runnable saver) {
        this.plugin = plugin;
        this.clans = clans;
        this.holoKey = new NamespacedKey(plugin, "clan_base");
        this.bases = clans.shared("clanbase", ClanBases::write, ClanBases::read, saver);
        this.bases.listen((id, old, now, remote) -> {
            this.index();
            if (now == null) {
                this.gone(old);
            }
        });
    }

    static String key(String clan, String group) {
        return clan + ":" + group.toLowerCase(Locale.ROOT);
    }

    static String write(Base b) {
        return Fields.write("clan", b.clan, "group", b.group, "world", b.world, "x", b.x, "y", b.y, "z", b.z, "level", b.level, "hp", b.hp, "shield", b.shield,
                "shieldFrom", b.shieldFrom, "shieldUsed", b.shieldUsed, "shieldRow", b.shieldRow, "raid", b.raid, "paid", b.paid, "pvp", b.pvp, "closed", b.closed, "mask", b.mask, "ally", b.ally,
                "hidden", b.hidden.isEmpty() ? null : String.join(",", b.hidden),
                "styles", b.styles.isEmpty() ? null : String.join(",", b.styles.entrySet().stream().map(one -> one.getKey() + ">" + one.getValue()).toList()),
                "own", b.own.isEmpty() ? null : String.join("\n", b.own), "face", b.face.equals("player") ? null : b.face, "both", b.both ? true : null);
    }

    static Base read(String id, String text) {
        try {
            Fields f = Fields.read(text);
            Base b = new Base();
            b.clan = f.get("clan");
            b.group = f.get("group");
            b.world = f.get("world");
            b.x = (int) f.number("x");
            b.y = (int) f.number("y");
            b.z = (int) f.number("z");
            b.level = Math.max(1, (int) f.number("level"));
            b.hp = Double.parseDouble(f.get("hp", "1"));
            b.shield = f.number("shield");
            b.shieldFrom = f.number("shieldFrom");
            b.shieldUsed = (int) f.number("shieldUsed");
            b.shieldRow = (int) f.number("shieldRow");
            b.raid = f.number("raid");
            b.paid = f.number("paid");
            b.pvp = f.flag("pvp");
            b.closed = f.flag("closed");
            b.mask = (int) f.number("mask");
            b.ally = (int) f.number("ally");
            for (String one : f.get("hidden", "").split(",")) {
                if (!one.isBlank()) {
                    b.hidden.add(one);
                }
            }
            for (String one : f.get("styles", "").split(",")) {
                int cut = one.indexOf('>');
                if (cut > 0) {
                    b.styles.put(one.substring(0, cut), one.substring(cut + 1));
                }
            }
            b.face = f.get("face", "player");
            b.both = f.flag("both");
            for (String one : f.get("own", "").split("\n")) {
                if (!one.isBlank()) {
                    b.own.add(one);
                }
            }
            return b.clan == null || b.world == null ? null : b;
        } catch (RuntimeException exception) {
            return null;
        }
    }

    // ------------------------------------------------------------------ settings

    private ConfigurationSection cfg() {
        ConfigurationSection section = this.clans.yml().getConfigurationSection("base");
        return section == null ? new org.bukkit.configuration.file.YamlConfiguration() : section;
    }

    boolean on() {
        return this.clans.part("base");
    }

    void reloaded() {
        List<Level> out = new ArrayList<>();
        for (Map<?, ?> one : this.clans.yml().getMapList("base.levels")) {
            try {
                int size = Math.max(3, Integer.parseInt(String.valueOf(one.get("size"))));
                out.add(new Level(out.size() + 1, size, Math.max(1, Integer.parseInt(String.valueOf(one.get("hp")))),
                        new BigDecimal(String.valueOf(one.get("price"))), new BigDecimal(String.valueOf(one.get("upkeep")))));
            } catch (RuntimeException exception) {
                this.plugin.getLogger().warning("clans.yml: bad base level " + one);
            }
        }
        if (!out.isEmpty()) {
            this.levels = List.copyOf(out);
        }
        this.regions.clear();
        this.index();
        if (!this.started) {
            this.started = true;
            this.plugin.tasks().globalTimer(this::second, 60L, 20L);
            this.plugin.tasks().globalTimer(this::animate, 60L, 4L);
        }
    }

    List<Level> levels() {
        return this.levels;
    }

    Level level(Base base) {
        return this.levels.get(Math.min(this.levels.size(), Math.max(1, base.level)) - 1);
    }

    boolean raids(String group) {
        return this.clans.onMap(this.cfg().getStringList("raid-maps"), group);
    }

    /** Можно ли закрыть вход: на картах рейдов нельзя, иначе до Сердца не дойти. / Can the entry be closed: not on raid maps, or nobody reaches the Heart. */
    boolean closable(String group) {
        return !this.raids(group) || this.cfg().getBoolean("closed-on-raid-maps", false);
    }

    /** 1.5.3: на картах рейдов PvP на базе включён всегда, иначе рейдерам не ответить. / On raid maps PvP on a base is always on, or raiders can't be fought. */
    boolean fights(String group) {
        return this.raids(group) && this.cfg().getBoolean("pvp-on-raid-maps", true);
    }

    /** Чужих не пускает стена: вход закрыт кнопкой или включён щит. / Strangers meet a wall: the entry is closed by the button or the shield is on. */
    boolean walled(Base base) {
        return base.closed && this.closable(base.group)
                || base.shield > System.currentTimeMillis() && this.raids(base.group) && this.cfg().getBoolean("shield.closes-entry", true);
    }

    /** Частицы стены рядом с игроком, которого она не пускает (поток игрока). / The wall's particles near a player it stops (the player's thread). */
    private void wall(Player player) {
        Location at = player.getLocation();
        String world = at.getWorld().getName();
        for (Spot spot : this.spots) {
            Base base = spot.base();
            if (!spot.world().equalsIgnoreCase(world) || !this.walled(base) || !this.guarded(base)) {
                continue;
            }
            double half = this.level(base).half() + 0.5;
            double dx = at.getX() - base.x - 0.5;
            double dz = at.getZ() - base.z - 0.5;
            boolean byX = Math.abs(Math.abs(dx) - half) < 5 && Math.abs(dz) < half + 5;
            boolean byZ = Math.abs(Math.abs(dz) - half) < 5 && Math.abs(dx) < half + 5;
            Clan clan = byX || byZ ? this.clans.byId(base.clan) : null;
            if (clan == null || clan.leader.equals(player.getUniqueId()) || this.guests(base, clan).contains(player.getUniqueId())) {
                continue;
            }
            org.bukkit.Particle.DustOptions dust = new org.bukkit.Particle.DustOptions(base.shield > System.currentTimeMillis()
                    ? org.bukkit.Color.fromRGB(0x38, 0xBD, 0xF8) : org.bukkit.Color.fromRGB(0xFF, 0x5A, 0x5A), 1.3f);
            for (int side = 0; side < 2; side++) {
                if (side == 0 ? !byX : !byZ) {
                    continue;
                }
                double along = side == 0 ? dz : dx;
                double edge = Math.copySign(half, side == 0 ? dx : dz);
                for (double k = -3; k <= 3; k += 0.75) {
                    double place = along + k;
                    if (Math.abs(place) > half) {
                        continue; // за углом стены нет / no wall past the corner
                    }
                    for (double up = 0.2; up <= 2.9; up += 0.9) {
                        double x = base.x + 0.5 + (side == 0 ? edge : place);
                        double z = base.z + 0.5 + (side == 0 ? place : edge);
                        player.spawnParticle(org.bukkit.Particle.DUST, x, at.getY() + up, z, 1, 0, 0, 0, 0, dust);
                    }
                }
            }
        }
    }

    Material block() {
        Material material = Material.matchMaterial(this.cfg().getString("block", "LODESTONE"));
        return material == null || !material.isBlock() ? Material.LODESTONE : material;
    }

    long graceEnds(Base base) {
        return base.paid + (long) (this.cfg().getDouble("grace-days", 7) * DAY);
    }

    /** Защищена ли база: содержание оплачено или идёт отсрочка. / Whether the base is protected: upkeep paid or the grace period runs. */
    boolean guarded(Base base) {
        return this.on() && System.currentTimeMillis() < this.graceEnds(base);
    }

    Base of(Clan clan, String group) {
        return clan == null || group == null ? null : this.bases.get(key(clan.id, group));
    }

    private void index() {
        List<Spot> out = new ArrayList<>();
        for (Base base : this.bases.values()) {
            String world = this.plugin.localWorld(base.world);
            if (world != null && Bukkit.getWorld(world) != null) {
                out.add(new Spot(base, world, this.level(base).half()));
            }
        }
        this.spots = List.copyOf(out);
    }

    /** База, на земле которой это место (и защита действует). / The base whose land this is (while protection works). */
    Base at(Location location) {
        for (Spot spot : this.spots) {
            if (spot.has(location) && this.guarded(spot.base())) {
                return spot.base();
            }
        }
        return null;
    }

    Base heart(Block block) {
        for (Spot spot : this.spots) {
            Base b = spot.base();
            if (b.x == block.getX() && b.y == block.getY() && b.z == block.getZ() && block.getWorld().getName().equalsIgnoreCase(spot.world())) {
                return b;
            }
        }
        return null;
    }

    private Location center(Base base) {
        String name = this.plugin.localWorld(base.world);
        World world = name == null ? null : Bukkit.getWorld(name);
        return world == null ? null : new Location(world, base.x + 0.5, base.y, base.z + 0.5);
    }

    // ------------------------------------------------------------------ rights on the land

    /** Гость ли это на чьей-то базе через клан или союз: тогда права решает таблица. / Is the player on a base via a clan or an alliance. */
    boolean guest(Player player, Location location) {
        return this.role(player, this.at(location)) != -9;
    }

    /** Роль в клане базы; -1 — союзник; -9 — чужой. / The role in the base's clan; -1 — an ally; -9 — a stranger. */
    private int role(Player player, Base base) {
        Clan clan = base == null ? null : this.clans.byId(base.clan);
        if (clan == null) {
            return -9;
        }
        int rank = clan.rank(player.getUniqueId());
        if (rank >= 0) {
            return rank;
        }
        Clan own = this.clans.clanOf(player.getUniqueId());
        return own != null && clan.allies.containsKey(own.id) ? -1 : -9;
    }

    /** need: 0 двери, 1 сундуки, 2 стройка. / need: 0 doors, 1 chests, 2 building. */
    boolean denied(Player player, Location location, int need) {
        Base base = this.at(location);
        int role = this.role(player, base);
        if (role == -9 || player.hasPermission("ibeconomy.clan.admin")) {
            return false; // чужих останавливает WorldGuard / strangers are stopped by WorldGuard
        }
        return role == -1 ? base.ally <= need : (base.mask >> role * 3 + need & 1) == 0;
    }

    // ------------------------------------------------------------------ placing, upgrades, removal

    private int[][] bounds(World world, int x, int z, int half) {
        return new int[][] {{x - half, world.getMinHeight(), z - half}, {x + half, world.getMaxHeight() - 1, z + half}};
    }

    static String region(Base base) {
        return "ibe_clan_" + base.clan.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "_") + "_" + base.group.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "_");
    }

    /** Что мешает занять это место; null — свободно. / What is in the way; null — free. */
    private String blocking(Clan clan, String group, World world, int x, int z, int half) {
        int[][] corners = this.bounds(world, x, z, half);
        int priority = this.cfg().getInt("priority", 10);
        String own = region(this.blank(clan, group));
        for (WorldGuardBridge.Overlap overlap : WorldGuardBridge.overlapping(world, corners[0], corners[1])) {
            if (overlap.id().equalsIgnoreCase(own) || overlap.priority() < priority) {
                continue; // своя база или большая зона ниже по приоритету / own base or a big zone with a lower priority
            }
            if (!overlap.owners().isEmpty() && clan.members.keySet().containsAll(overlap.owners())) {
                continue; // приват участника клана / a clan member's private
            }
            return overlap.id();
        }
        return null;
    }

    private Base blank(Clan clan, String group) {
        Base base = new Base();
        base.clan = clan.id;
        base.group = group;
        return base;
    }

    /** Клан игрока, если тому можно распоряжаться базой. / The player's clan if they may manage the base. */
    private Clan manager(Player player) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (!this.on() || clan == null) {
            this.clans.send(player, clan == null ? "clan-none" : "feature-disabled");
            return null;
        }
        if (!this.clans.allowed(clan, player.getUniqueId(), "upgrade")) {
            this.clans.send(player, "cl-no-right");
            return null;
        }
        if (clan.frozen) {
            this.clans.send(player, "cl-frozen");
            return null;
        }
        return clan;
    }

    /** Поставить Сердце там, где стоит игрок (в потоке игрока). / Place the Heart where the player stands (on the player's thread). */
    void place(Player player) {
        Clan clan = this.manager(player);
        if (clan == null) {
            return;
        }
        String group = this.clans.group(player.getUniqueId());
        Location here = player.getLocation();
        World world = here.getWorld();
        Block block = here.getBlock();
        long now = System.currentTimeMillis();
        if (!this.clans.mapOk(group)) {
            this.clans.notHere(player);
            return;
        }
        if (!WorldGuardBridge.available()) {
            this.clans.send(player, "cl-base-no-wg");
            return;
        }
        if (this.of(clan, group) != null) {
            this.clans.send(player, "cl-base-have");
            return;
        }
        long again = clan.baseAgain.getOrDefault(group, 0L);
        if (again > now) {
            this.clans.send(player, "cl-base-again", "%time%", Feature.duration(again - now));
            return;
        }
        if (block.getY() <= world.getMinHeight() || block.getY() >= world.getMaxHeight() - 2 || !block.getType().isAir()) {
            this.clans.send(player, "cl-base-spot");
            return;
        }
        Level first = this.levels.get(0);
        String busy = this.blocking(clan, group, world, block.getX(), block.getZ(), first.half());
        if (busy != null) {
            this.clans.send(player, "cl-base-busy", "%region%", busy, "%size%", first.size() + "x" + first.size());
            return;
        }
        Currency currency = this.clans.primary0();
        Base base = this.blank(clan, group);
        base.world = this.plugin.worldKey(world.getName());
        base.x = block.getX();
        base.y = block.getY();
        base.z = block.getZ();
        base.hp = first.hp();
        base.paid = now + DAY;
        String home = this.plugin.worldKey(world.getName()) + ";" + (base.x + 0.5) + ";" + (base.y + 1) + ";" + (base.z + 0.5) + ";0;0";
        this.plugin.tasks().async(() -> {
            if (!this.clans.spend(clan, group, first.price(), player.getName(), "base", "1")) {
                this.clans.send(player, "clan-not-enough", "%balance%", currency.format(this.clans.bank(clan, group)));
                return;
            }
            if (!this.bases.add(base.key(), base)) {
                this.clans.income(clan, group, first.price(), "refund", "");
                this.clans.send(player, "cl-error");
                return;
            }
            this.clans.clans.change(clan.id, c -> c.homes.putIfAbsent(group + "#1", home) == null);
            Location center = this.center(base);
            this.plugin.tasks().location(center, () -> {
                block.setType(this.block(), false);
                this.sync(base);
                world.strikeLightningEffect(center);
            });
            this.beside(player, base, world); // 1.5.6: рядом, а не на сам блок / beside it, not onto the block
            this.clans.tellClan(clan, "cl-base-placed", "%player%", player.getName(), "%size%", first.size() + "x" + first.size(),
                    "%map%", com.igrobar.ibeconomy.network.NetworkSync.map(group));
            this.plugin.audit(player.getName() + " placed the base of clan " + clan.name + " at " + world.getName() + " " + base.x + " " + base.y + " " + base.z);
        });
    }

    /** 1.5.6: телепорт в 2 блоках от сердца, лицом к нему. / Teleport 2 blocks from the heart, facing it. */
    void beside(Player player, Base base, World world) {
        int[] at = {base.x, base.y, base.z};
        Actions.beside(this.plugin, player, world, at, at, base.y);
    }

    /** Точка дома стоит на самом сердце базы (так было по умолчанию до 1.5.6) — вернуть базу. / The home point is right on the heart — the base. */
    Base heartAt(Location point) {
        for (Spot spot : this.spots) {
            Base base = spot.base();
            if (spot.has(point) && point.getBlockX() == base.x && point.getBlockZ() == base.z && point.getBlockY() >= base.y && point.getBlockY() <= base.y + 3) {
                return base;
            }
        }
        return null;
    }

    void upgrade(Player player, Base base) {
        Clan clan = this.manager(player);
        if (clan == null || !clan.id.equals(base.clan)) {
            return;
        }
        Level now = this.level(base);
        if (now.number() >= this.levels.size()) {
            this.clans.send(player, "cl-base-max");
            return;
        }
        if (this.raided(player, base)) {
            return;
        }
        Level next = this.levels.get(now.number());
        Location center = this.center(base);
        if (center == null) {
            this.clans.send(player, "cl-base-here-only");
            return;
        }
        this.plugin.tasks().location(center, () -> {
            String busy = this.blocking(clan, base.group, center.getWorld(), base.x, base.z, next.half());
            if (busy != null) {
                this.clans.send(player, "cl-base-busy", "%region%", busy, "%size%", next.size() + "x" + next.size());
                return;
            }
            this.pay(player, clan, base, next.price(), "base", String.valueOf(next.number()), b -> {
                if (b.level != now.number()) {
                    return false;
                }
                b.level = next.number();
                b.hp = Math.min(next.hp(), b.hp + next.hp() - now.hp());
                return true;
            }, () -> this.clans.tellClan(clan, "cl-base-upgraded", "%player%", player.getName(), "%level%", String.valueOf(next.number()), "%size%", next.size() + "x" + next.size()));
        });
    }

    /** Взять деньги казны и изменить базу; не вышло — вернуть. / Take bank money and change the base; failed — give it back. */
    private void pay(Player player, Clan clan, Base base, BigDecimal price, String kind, String extra, Predicate<Base> change, Runnable done) {
        this.plugin.tasks().async(() -> {
            Currency currency = this.clans.primary0();
            if (!this.clans.spend(clan, base.group, price, player.getName(), kind, extra)) {
                this.clans.send(player, "clan-not-enough", "%balance%", currency.format(this.clans.bank(clan, base.group)));
                return;
            }
            if (this.bases.change(base.key(), change) == null) {
                this.clans.income(clan, base.group, price, "refund", "");
                this.clans.send(player, "cl-error");
                return;
            }
            done.run();
        });
    }

    private boolean raided(Player player, Base base) {
        if (base.raid > System.currentTimeMillis()) {
            this.clans.send(player, "privat-raid-locked");
            return true;
        }
        return false;
    }

    BigDecimal repairPrice(Base base) {
        BigDecimal one = this.money("repair-price", "10000");
        return one.multiply(BigDecimal.valueOf(Math.ceil(this.level(base).hp() - base.hp)));
    }

    void repair(Player player, Base base) {
        Clan clan = this.manager(player);
        if (clan == null || !clan.id.equals(base.clan) || this.raided(player, base)) {
            return;
        }
        int max = this.level(base).hp();
        double was = base.hp;
        if (was >= max) {
            this.clans.send(player, "cl-base-whole");
            return;
        }
        this.pay(player, clan, base, this.repairPrice(base), "base-repair", "", b -> {
            if (b.hp < was) {
                return false; // пока платили, Сердце ранили ещё / it was hit again meanwhile
            }
            b.hp = max;
            return true;
        }, () -> this.clans.tellClan(clan, "cl-base-repaired", "%player%", player.getName()));
    }

    /**
     * Сколько часов щита можно купить сейчас и через сколько миллисекунд, если нельзя.
     * strict — одна покупка, потом пауза cooldown-hours после конца щита. parts — запас max-hours на refill-hours с первой
     * покупки, берётся любыми частями. В обоих режимах больше max-hours подряд нельзя: нужен перерыв min-pause-hours.
     * How many shield hours can be bought now and in how many milliseconds if none. strict — one purchase, then cooldown-hours
     * after the shield ends. parts — max-hours per refill-hours from the first purchase, in any parts. In both modes no more
     * than max-hours in a row: a break of min-pause-hours is needed.
     */
    static long[] shieldLeft(boolean parts, long now, long end, long from, int used, int row, int max, double refill, double cooldown, double pause) {
        double hour = 3_600_000.0;
        long rested = end + (long) (pause * hour);
        if (!parts) {
            long next = end <= 0 ? 0 : Math.max(end + (long) (cooldown * hour), rested);
            return now >= next ? new long[] {max, 0} : new long[] {0, next - now};
        }
        long renewed = from + (long) (refill * hour);
        int budget = now >= renewed ? max : max - used;
        int inRow = now >= rested ? max : max - row;
        int left = Math.max(0, Math.min(budget, inRow));
        return new long[] {left, left > 0 ? 0 : Math.max(budget <= 0 ? renewed : 0, inRow <= 0 ? rested : 0) - now};
    }

    boolean shieldParts() {
        return !this.cfg().getString("shield.mode", "parts").trim().equalsIgnoreCase("strict");
    }

    long[] shieldLeft(Base base) {
        return shieldLeft(this.shieldParts(), System.currentTimeMillis(), base.shield, base.shieldFrom, base.shieldUsed, base.shieldRow,
                Math.max(1, this.cfg().getInt("shield.max-hours", 12)), Math.max(0, this.cfg().getDouble("shield.refill-hours", 24)),
                Math.max(0, this.cfg().getDouble("shield.cooldown-hours", 24)), Math.max(0, this.cfg().getDouble("shield.min-pause-hours", 3)));
    }

    void shield(Player player, Base base, int hours) {
        Clan clan = this.manager(player);
        if (clan == null || !clan.id.equals(base.clan) || !this.raids(base.group) || this.raided(player, base)) {
            return;
        }
        long[] can = this.shieldLeft(base);
        if (can[0] <= 0) {
            this.clans.send(player, "cl-base-shield-wait", "%time%", Feature.duration(can[1]));
            return;
        }
        int count = (int) Math.min(can[0], Math.max(1, hours));
        BigDecimal price = this.money("shield.price-per-hour", "5000").multiply(BigDecimal.valueOf(count));
        this.pay(player, clan, base, price, "base-shield", count + "h", b -> {
            long now = System.currentTimeMillis();
            if (b.raid > now || this.shieldLeft(b)[0] < count) {
                return false;
            }
            if (now >= b.shieldFrom + (long) (Math.max(0, this.cfg().getDouble("shield.refill-hours", 24)) * 3_600_000L)) {
                b.shieldFrom = now;
                b.shieldUsed = 0;
            }
            if (now >= b.shield + (long) (Math.max(0, this.cfg().getDouble("shield.min-pause-hours", 3)) * 3_600_000L)) {
                b.shieldRow = 0;
            }
            b.shieldUsed += count;
            b.shieldRow += count;
            b.shield = Math.max(now, b.shield) + count * 3_600_000L;
            return true;
        }, () -> {
            Base after = this.bases.get(base.key());
            this.clans.tellClan(clan, "cl-base-shield-on", "%player%", player.getName(), "%time%", Feature.duration((after == null ? base : after).shield - System.currentTimeMillis() + 999));
        });
    }

    /** Флаги и доступ: бесплатно. / Flags and access: free. */
    void set(Player player, Base base, Predicate<Base> change, Runnable after) {
        Clan clan = this.manager(player);
        if (clan == null || !clan.id.equals(base.clan)) {
            return;
        }
        this.plugin.tasks().async(() -> {
            this.bases.change(base.key(), change);
            after.run();
        });
    }

    void remove(Player player, Base base) {
        Clan clan = this.manager(player);
        if (clan == null || !clan.id.equals(base.clan) || this.raided(player, base)) {
            return;
        }
        this.plugin.tasks().async(() -> {
            if (this.bases.take(base.key()) != null) {
                this.clans.log(clan.id, "base-gone", player.getName(), "", base.group, "");
                this.clans.tellClan(clan, "cl-base-removed", "%player%", player.getName());
            }
        });
    }

    private BigDecimal money(String key, String fallback) {
        BigDecimal value = Money.parse(this.cfg().getString(key, fallback));
        return value == null ? new BigDecimal(fallback) : value;
    }

    /** Базы больше нет: убрать регион, надпись и блок. / The base is gone: remove the region, the label and the block. */
    private void gone(Base base) {
        Location center = base == null ? null : this.center(base);
        this.regions.remove(base == null ? "" : base.key());
        if (center == null) {
            return;
        }
        Material block = this.block();
        this.plugin.tasks().location(center, () -> {
            WorldGuardBridge.remove(center.getWorld(), region(base));
            this.dropLabel(base.key());
            Block at = center.getWorld().getBlockAt(base.x, base.y, base.z);
            if (at.getType() == block) {
                at.setType(Material.AIR, false);
            }
        });
    }

    void clanGone(String id) {
        for (Base base : this.bases.values()) {
            if (base.clan.equals(id)) {
                this.bases.take(base.key());
            }
        }
    }

    void wiped(List<String> maps) {
        for (Base base : this.bases.values()) {
            if (maps.stream().anyMatch(base.group::equalsIgnoreCase)) {
                this.bases.take(base.key());
            }
        }
    }

    // ------------------------------------------------------------------ the region

    private Map<String, String> flags(Base base) {
        Map<String, String> flags = new LinkedHashMap<>();
        flags.put("pvp", this.fights(base.group) || base.pvp ? "allow" : "deny");
        if (this.walled(base)) {
            flags.put("entry", "deny");
            flags.put("entry-deny-message", this.plugin.lang().server(base.shield > System.currentTimeMillis() ? "cl-base-wall-shield" : "cl-base-wall"));
        }
        String blast = this.raids(base.group) ? "allow" : "deny";
        for (String flag : List.of("tnt", "creeper-explosion", "other-explosion", "ghast-fireball", "wither-damage")) {
            flags.put(flag, blast);
        }
        return flags;
    }

    private Set<UUID> guests(Base base, Clan clan) {
        Set<UUID> out = new HashSet<>(clan.members.keySet());
        out.remove(clan.leader);
        if (base.ally > 0) {
            for (String id : clan.allies.keySet()) {
                Clan ally = this.clans.byId(id);
                if (ally != null) {
                    out.addAll(ally.members.keySet());
                }
            }
        }
        return out;
    }

    /** Привести регион в порядок (в потоке места). / Bring the region in line (on the location's thread). */
    private void sync(Base base) {
        Clan clan = this.clans.byId(base.clan);
        Location center = this.center(base);
        if (clan == null || center == null || this.bases.get(base.key()) == null) {
            return;
        }
        boolean guarded = this.guarded(base);
        Set<UUID> guests = this.guests(base, clan);
        String now = !guarded ? "off" : base.level + "|" + this.level(base).size() + "|" + this.flags(base) + "|" + clan.leader + "|" + new java.util.TreeSet<>(guests);
        if (now.equals(this.regions.put(base.key(), now))) {
            return;
        }
        WorldGuardBridge.remove(center.getWorld(), region(base));
        if (guarded) {
            int[][] corners = this.bounds(center.getWorld(), base.x, base.z, this.level(base).half());
            WorldGuardBridge.create(center.getWorld(), region(base), corners[0], corners[1], clan.leader, guests, this.cfg().getInt("priority", 10), this.flags(base));
        }
    }

    // ------------------------------------------------------------------ explosions and raids

    @EventHandler(priority = EventPriority.LOWEST)
    public void onExplodeFirst(EntityExplodeEvent event) {
        if (!this.spots.isEmpty()) {
            this.exploding.put(event, new ArrayList<>(event.blockList()));
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBlockExplodeFirst(BlockExplodeEvent event) {
        if (!this.spots.isEmpty()) {
            this.exploding.put(event, new ArrayList<>(event.blockList()));
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onExplode(EntityExplodeEvent event) {
        List<Block> before = this.exploding.remove(event);
        if (before != null) {
            event.setCancelled(this.explode(event.getLocation(), event.getEntityType().name(), before, event.blockList(), event.isCancelled()));
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onBlockExplode(BlockExplodeEvent event) {
        List<Block> before = this.exploding.remove(event);
        if (before != null) {
            event.setCancelled(this.explode(event.getBlock().getLocation(), "BLOCK", before, event.blockList(), event.isCancelled()));
        }
    }

    private boolean explode(Location center, String source, List<Block> before, List<Block> list, boolean cancelled) {
        long now = System.currentTimeMillis();
        double radius = this.cfg().getDouble("damage-radius", 4.0);
        boolean damages = this.cfg().getStringList("damaged-by").stream().anyMatch(name -> name.equalsIgnoreCase(source));
        for (Spot spot : this.spots) {
            Base base = spot.base();
            if (!damages || !center.getWorld().getName().equalsIgnoreCase(spot.world()) || !this.raids(base.group) || !this.on() || base.shield > now) {
                continue;
            }
            double dx = base.x + 0.5 - center.getX();
            double dy = base.y + 0.5 - center.getY();
            double dz = base.z + 0.5 - center.getZ();
            if (dx * dx + dy * dy + dz * dz <= radius * radius) {
                this.plugin.tasks().async(() -> this.damage(base));
            }
        }
        List<Block> allowed = new ArrayList<>();
        for (Block block : before) {
            if (this.heart(block) != null) {
                list.remove(block);
                continue;
            }
            Base base = this.at(block.getLocation());
            if (base == null) {
                continue;
            }
            if (!this.raids(base.group) || base.shield > now) {
                list.remove(block);
            } else {
                allowed.add(block);
                if (!cancelled && !list.contains(block)) {
                    list.add(block);
                }
            }
        }
        if (cancelled && !allowed.isEmpty()) {
            // взрыв отменил WorldGuard: ломаем только блоки внутри базы / cancelled by WorldGuard: break only blocks inside the base
            list.clear();
            list.addAll(allowed);
            return false;
        }
        return cancelled;
    }

    /** Взрыв рядом с Сердцем (в фоне). / An explosion near the Heart (background). */
    void damage(Base base) {
        Clan clan = this.clans.byId(base.clan);
        if (clan == null) {
            return;
        }
        long now = System.currentTimeMillis();
        double hit = this.clans.online(clan) > 0 ? 1 : Math.max(0, this.cfg().getDouble("offline-damage", 0.5));
        boolean[] first = {false};
        Base after = this.bases.change(base.key(), b -> {
            if (b.shield > now) {
                return false;
            }
            first[0] = b.raid <= now;
            b.hp -= hit;
            b.raid = now + this.cfg().getLong("raid-seconds", 120) * 1000L;
            return true;
        });
        if (after == null) {
            return;
        }
        String coords = after.x + " " + after.y + " " + after.z;
        if (after.hp <= 0.0001) {
            if (this.bases.take(after.key(), b -> b.hp <= 0.0001) == null) {
                return; // добили сразу двумя взрывами — базу убрал другой / two blasts at once — the other one removed it
            }
            long again = now + (long) (this.cfg().getDouble("destroyed-hours", 24) * 3_600_000L);
            this.clans.clans.change(clan.id, c -> {
                c.baseAgain.put(after.group, again);
                return true;
            });
            this.clans.log(clan.id, "base-lost", "", "", after.group, coords);
            this.clans.tellClan(clan, "cl-base-lost", "%coords%", coords);
            this.clans.sayMap(after.group, "cl-base-lost-all", "%clan%", clan.name);
            this.plugin.audit("The base of clan " + clan.name + " was destroyed at " + after.world + " " + coords);
            return;
        }
        String hp = points(after.hp) + "/" + this.level(after).hp();
        for (UUID uuid : clan.members.keySet()) {
            Player member = Bukkit.getPlayer(uuid);
            if (first[0]) {
                this.clans.tell(uuid, "cl-base-raid", "%coords%", coords, "%hp%", hp);
            }
            if (member != null) {
                this.plugin.tasks().player(member, () -> {
                    if (first[0]) {
                        member.sendTitle(Text.color(this.plugin.lang().get(member, "cl-base-raid-title")), Text.color("&f" + coords), 5, 60, 10);
                    }
                    member.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                            net.md_5.bungee.api.chat.TextComponent.fromLegacyText(Text.color(this.plugin.lang().get(member, "cl-base-hit", "%hp%", hp))));
                });
            }
        }
    }

    static String points(double hp) {
        return hp == Math.floor(hp) ? String.valueOf((long) hp) : String.valueOf(Math.round(hp * 10) / 10.0);
    }

    // ------------------------------------------------------------------ the block itself

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (this.heart(event.getBlock()) != null) {
            event.setCancelled(true);
            this.clans.send(event.getPlayer(), "cl-base-break");
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onChange(EntityChangeBlockEvent event) {
        if (this.heart(event.getBlock()) != null) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPistonExtend(BlockPistonExtendEvent event) {
        if (!this.spots.isEmpty() && event.getBlocks().stream().anyMatch(block -> this.heart(block) != null)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPistonRetract(BlockPistonRetractEvent event) {
        if (!this.spots.isEmpty() && event.getBlocks().stream().anyMatch(block -> this.heart(block) != null)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK || event.getHand() != EquipmentSlot.HAND || event.getClickedBlock() == null) {
            return;
        }
        Base base = this.heart(event.getClickedBlock());
        if (base == null) {
            return;
        }
        event.setCancelled(true);
        Player player = event.getPlayer();
        Clan clan = this.clans.byId(base.clan);
        if (clan != null && clan.member(player.getUniqueId()) != null) {
            this.clans.more.base(player);
        } else if (clan != null) {
            this.clans.menus.view(player, clan);
        }
    }

    // ------------------------------------------------------------------ every second: the label, the region, who came in

    private void second() {
        if (!this.clans.active()) {
            return;
        }
        for (Spot spot : this.spots) {
            Location center = this.center(spot.base());
            if (center != null) {
                this.plugin.tasks().location(center, () -> {
                    this.sync(spot.base());
                    this.label(spot.base(), center);
                });
            }
        }
        if (!this.spots.isEmpty() || !this.inside.isEmpty()) {
            for (Player player : Bukkit.getOnlinePlayers()) {
                this.plugin.tasks().player(player, () -> {
                    this.entered(player);
                    this.wall(player);
                });
            }
        }
    }

    private void entered(Player player) {
        Base base = this.at(player.getLocation());
        String now = base == null ? "" : base.key();
        String was = this.inside.put(player.getUniqueId(), now);
        if (now.isEmpty()) {
            this.inside.remove(player.getUniqueId());
        }
        Clan clan = base == null || now.equals(was) ? null : this.clans.byId(base.clan);
        if (clan != null) {
            player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR, net.md_5.bungee.api.chat.TextComponent.fromLegacyText(
                    Text.color(this.plugin.lang().get(player, "cl-base-enter", "%clan%", clan.name, "%tag%", this.clans.tag(clan)))));
        }
    }

    private String labelText(Base base, Clan clan, String name) {
        long now = System.currentTimeMillis();
        Level level = this.level(base);
        List<String> lines = new ArrayList<>();
        lines.add(this.clans.tag(clan) + " " + name); // тег и название видны всегда / the tag and the name are always shown
        if (!this.hidden(base, "level")) {
            lines.add(this.styled(base, "level", this.plugin.lang().server("cl-base-label", "%level%", String.valueOf(level.number()), "%size%", level.size() + "x" + level.size())));
        }
        for (int i = 0; i < base.own.size() && i < this.ownLines(); i++) {
            if (!this.hidden(base, "own" + i)) {
                lines.add(this.styled(base, "own" + i, "&f" + base.own.get(i)));
            }
        }
        if (this.raids(base.group) && !this.hidden(base, "hp")) {
            lines.add(ProgressBar.of(Math.max(0, Math.round(base.hp * 10)), level.hp() * 10L) + " &f" + points(base.hp) + "/" + level.hp());
        }
        String status = !this.guarded(base) ? this.plugin.lang().server("cl-base-label-open")
                : base.raid > now ? this.plugin.lang().server("cl-base-label-raid")
                : base.shield > now ? this.plugin.lang().server("cl-base-label-shield", "%time%", Feature.duration(base.shield - now))
                : base.paid < now ? this.plugin.lang().server("cl-base-label-debt", "%time%", Feature.duration(this.graceEnds(base) - now)) : null;
        if (status != null && !this.hidden(base, "status")) {
            lines.add(this.styled(base, "status", status));
        }
        return Text.color(HoloAnim.render(String.join("\n", lines), now / 150, false));
    }

    // ------------------------------------------------------------------ 1.5.6: the label's settings

    /** Строки надписи по порядку: name, level, свои, hp, status. / The label's lines in order. */
    List<String> labelLines(Base base) {
        List<String> out = new ArrayList<>(List.of("name", "level"));
        for (int i = 0; i < base.own.size() && i < this.ownLines(); i++) {
            out.add("own" + i);
        }
        if (this.raids(base.group)) {
            out.add("hp");
        }
        out.add("status");
        return out;
    }

    int ownLines() {
        return Math.max(0, Math.min(5, this.cfg().getInt("label.own-lines", 2)));
    }

    int lineLength() {
        return Math.max(5, Math.min(100, this.cfg().getInt("label.line-length", 40)));
    }

    /** Можно ли клану убирать эту строку; свои — всегда. / Whether a clan may hide this line; its own ones — always. */
    boolean canHide(String line) {
        return line.startsWith("own") || this.cfg().getStringList("label.can-hide").contains(line);
    }

    /** Стили, из которых выбирает клан. / The styles a clan chooses from. */
    List<String> labelStyles() {
        List<String> out = new ArrayList<>();
        for (String one : this.cfg().getStringList("label.styles")) {
            if (Holograms.TITLE_STYLES.containsKey(one.toLowerCase(Locale.ROOT))) {
                out.add(one.toLowerCase(Locale.ROOT));
            }
        }
        return out;
    }

    private boolean hidden(Base base, String line) {
        return base.hidden.contains(line) && this.canHide(line);
    }

    private String styled(Base base, String line, String text) {
        String style = base.styles.get(line);
        return style == null || !style.equals("none") && !this.labelStyles().contains(style) ? text : Holograms.lineStyled(text, style);
    }

    /** Есть ли строки с переливом: им нужен кадр чаще. / Whether some lines shimmer: they need frames. */
    private boolean shimmers(Base base) {
        return base.styles.values().stream().anyMatch(style -> !style.equals("none"));
    }

    /** Убрать своё название строки: сдвинуть настройки следующих. / Drop an own line: the settings of the next ones move up. */
    static void dropOwn(Base base, int index) {
        base.own.remove(index);
        for (int i = index; i <= base.own.size(); i++) {
            String next = base.styles.remove("own" + (i + 1));
            if (next == null) {
                base.styles.remove("own" + i);
            } else {
                base.styles.put("own" + i, next);
            }
            if (base.hidden.remove("own" + (i + 1))) {
                base.hidden.add("own" + i);
            } else {
                base.hidden.remove("own" + i);
            }
        }
    }

    /** Свой текст: только слова и цвета &a, без подстановок и меток. / An own text: words and &a colours only, no placeholders or tags. */
    String cleanLine(String input) {
        String text = input.replaceAll("[{}%<>\\n\\r§\\\\]", "").strip();
        String plain = Text.strip(Text.color(text));
        if (plain.isBlank()) {
            return null;
        }
        return plain.length() <= this.lineLength() ? text : plain.substring(0, this.lineLength());
    }

    private String title(Base base, Clan clan) {
        return clan.owned.contains("holo") && !base.hidden.contains("run") ? "&l" + ClanSystem.paint(clan.name, new String[] {"#FFC93C", "#FF5E62", "#C084FC", "#38BDF8"},
                System.currentTimeMillis() % 4000 / 4000.0) : "&f&l" + clan.name;
    }

    private void label(Base base, Location center) {
        World world = center.getWorld();
        Clan clan = this.clans.byId(base.clan);
        if (clan == null || !world.isChunkLoaded(base.x >> 4, base.z >> 4) || this.bases.get(base.key()) == null) {
            return;
        }
        Block block = world.getBlockAt(base.x, base.y, base.z);
        if (block.getType() != this.block()) {
            block.setType(this.block(), false); // блок убрали в обход (WorldEdit) — Сердце возвращается / removed by WorldEdit — the Heart returns
        }
        String face = this.canTurn() ? base.face : "player";
        Float yaw = face.equals("vertical") || face.equals("player") ? null : Holograms.compassYaw(face);
        boolean both = yaw != null && base.both;
        String turn = face + both;
        TextDisplay label = this.labels.get(base.key());
        TextDisplay back = this.backs.get(base.key());
        String text = this.labelText(base, clan, this.title(base, clan));
        HoloCare.heal(label, "base:" + base.key());
        if (label != null && label.isValid() && turn.equals(this.turned.get(base.key())) && (!both || back != null && back.isValid())) {
            label.setText(text);
            if (both) {
                back.setText(text);
            }
            return;
        }
        this.dropLabel(base.key());
        this.turned.put(base.key(), turn);
        this.labels.put(base.key(), this.spawnLabel(center, text, base.key(), face.equals("vertical") ? Display.Billboard.VERTICAL : Display.Billboard.CENTER, yaw));
        if (both) {
            // сзади Minecraft текст не рисует — вторая надпись лицом назад / Minecraft draws no text from behind — a second label faces back
            this.backs.put(base.key(), this.spawnLabel(center, text, base.key() + "#back", Display.Billboard.FIXED, yaw + 180f));
        }
    }

    boolean canTurn() {
        return this.cfg().getBoolean("label.can-turn", true);
    }

    private void dropLabel(String key) {
        for (TextDisplay label : new TextDisplay[] {this.labels.remove(key), this.backs.remove(key)}) {
            if (label != null && label.isValid()) {
                label.remove();
            }
        }
    }

    private TextDisplay spawnLabel(Location center, String text, String tag, Display.Billboard billboard, Float yaw) {
        return center.getWorld().spawn(center.clone().add(0, 1.6, 0), TextDisplay.class, spawned -> {
            spawned.setPersistent(false);
            spawned.setBillboard(yaw == null ? billboard : Display.Billboard.FIXED);
            if (yaw != null) {
                spawned.setRotation((yaw % 360f + 540f) % 360f - 180f, 0f);
            }
            spawned.setAlignment(TextDisplay.TextAlignment.CENTER);
            spawned.setShadowed(true);
            spawned.setLineWidth(300);
            spawned.setText(text);
            spawned.getPersistentDataContainer().set(this.holoKey, PersistentDataType.STRING, tag);
        });
    }

    /** Бегущее название и бегущий тег. / A running name and a running tag. */
    private void animate() {
        if (!this.clans.active()) {
            return;
        }
        for (Spot spot : this.spots) {
            Clan clan = this.clans.byId(spot.base().clan);
            TextDisplay label = this.labels.get(spot.base().key());
            Location center = label == null || clan == null || (!clan.owned.contains("holo") || spot.base().hidden.contains("run")) && !this.clans.runs(clan) && !this.shimmers(spot.base()) ? null : this.center(spot.base());
            if (center != null) {
                this.plugin.tasks().location(center, () -> {
                    String text = this.labelText(spot.base(), clan, this.title(spot.base(), clan));
                    for (TextDisplay one : new TextDisplay[] {label, this.backs.get(spot.base().key())}) {
                        if (one != null && one.isValid()) {
                            one.setText(text);
                        }
                    }
                });
            }
        }
    }

    @EventHandler
    public void onChunkLoad(ChunkLoadEvent event) {
        for (Entity entity : event.getChunk().getEntities()) {
            if (entity instanceof TextDisplay display && display.getPersistentDataContainer().has(this.holoKey, PersistentDataType.STRING)
                    && !this.labels.containsValue(display) && !this.backs.containsValue(display)) {
                display.remove(); // осталась после сбоя / left after a crash
            }
        }
    }

    void shutdown() {
        List<TextDisplay> all = new ArrayList<>(this.labels.values());
        all.addAll(this.backs.values());
        for (TextDisplay label : all) {
            try {
                label.remove();
            } catch (RuntimeException ignored) {
                // Folia при выключении / Folia while stopping
            }
        }
        this.labels.clear();
        this.backs.clear();
    }

    // ------------------------------------------------------------------ upkeep (once a minute, background)

    void minute() {
        if (!this.on() || !this.clans.primary()) {
            return;
        }
        long now = System.currentTimeMillis();
        for (Base base : this.bases.values()) {
            Clan clan = this.clans.byId(base.clan);
            if (clan == null || base.paid > now) {
                continue;
            }
            BigDecimal upkeep = this.level(base).upkeep();
            // сначала срок: сбой не возьмёт деньги дважды / the date first: a crash won't take the money twice
            long was = base.paid;
            if (this.clans.bank(clan, base.group).compareTo(upkeep) >= 0) {
                if (this.bases.change(base.key(), b -> {
                    if (b.paid != was) {
                        return false;
                    }
                    b.paid = now + DAY;
                    return true;
                }) != null) {
                    if (this.clans.spend(clan, base.group, upkeep, "", "upkeep", "")) {
                        this.warned.remove(base.key());
                        continue;
                    }
                    this.bases.change(base.key(), b -> {
                        b.paid = was;
                        return true;
                    });
                }
            }
            if (now - this.warned.getOrDefault(base.key(), 0L) > DAY) {
                this.warned.put(base.key(), now);
                long left = this.graceEnds(base) - now;
                this.clans.tellClan(clan, left > 0 ? "cl-base-debt" : "cl-base-open", "%price%", this.clans.primary0().format(upkeep), "%time%", Feature.duration(left),
                        "%map%", com.igrobar.ibeconomy.network.NetworkSync.map(base.group));
            }
        }
    }
}

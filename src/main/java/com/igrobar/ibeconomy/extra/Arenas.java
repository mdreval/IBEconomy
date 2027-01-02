package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityResurrectEvent;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.inventory.ItemStack;

/**
 * 1.6.0: PvP-арены и арены для дуэлей (pvp/arenas.yml): круг или прямоугольник, вход через жителя, защита после входа, свои правила, награда за убийство,
 * свой топ и своё табло. Регион WorldGuard плагин создаёт сам. / PvP arenas and duel arenas (pvp/arenas.yml): a circle or a rectangle, the entrance through a
 * villager, protection after entering, own rules, a prize for a kill, an own top and an own sidebar. The plugin creates the WorldGuard region itself.
 */
public final class Arenas extends Feature implements Listener {
    static final String FILE = "arenas.yml";
    static final String KIND = "arena";
    /** Что можно разрешить на арене. / What can be allowed in an arena. */
    static final List<String> RULES = List.of("pearl", "golden-apple", "enchanted-apple", "potion", "drinks", "totem", "shield", "bow", "crystal", "trident", "mace", "wind-charge", "fishing-rod", "battle-items", "chorus", "elytra", "fly");
    private static final String PASS = "ibeconomy.arena.bypass";

    /** Арена. / An arena. */
    static final class Arena {
        String id;
        boolean duel;
        boolean circle;
        String world;
        double x;
        double z;
        double radius;
        double x2;
        double z2;
        int minY;
        int maxY;
        /** Подъём купола над стенами в середине; 0 — крыша плоская. / How high the dome rises above the walls in the middle; 0 — a flat roof. */
        int dome;
        ConfigurationSection cfg;

        /** На сколько блоков крыша выше стен над этой точкой: у края 0, в середине весь подъём. / How many blocks the roof is above the walls over this point: 0 at the edge, the whole rise in the middle. */
        int rise(double px, double pz) {
            if (this.dome <= 0) {
                return 0;
            }
            double part;
            if (this.circle) {
                part = Math.hypot(px - this.x, pz - this.z) / (this.radius + 0.5);
            } else {
                double halfX = Math.abs(this.x2 - this.x) / 2 + 0.5;
                double halfZ = Math.abs(this.z2 - this.z) / 2 + 0.5;
                part = Math.max(Math.abs(px - (this.x + this.x2) / 2) / halfX, Math.abs(pz - (this.z + this.z2) / 2) / halfZ);
            }
            return part >= 1 ? 0 : (int) Math.round(this.dome * Math.sqrt(1 - part * part));
        }

        /** Высота купола, если админ оставил 0: половина от середины до края. / The dome's height when the admin left 0: half the way from the middle to the edge. */
        int autoDome() {
            double half = this.circle ? this.radius : Math.min(Math.abs(this.x2 - this.x), Math.abs(this.z2 - this.z)) / 2;
            return Math.max(2, (int) Math.round(half / 2));
        }

        /** Всё, от чего зависит ограда. / Everything the fence depends on. */
        String shape() {
            return this.world + "|" + this.circle + "|" + this.x + "|" + this.z + "|" + this.x2 + "|" + this.z2 + "|" + this.radius + "|" + this.minY + "|" + this.maxY + "|" + this.dome;
        }

        boolean contains(Location at) {
            return at != null && at.getWorld() != null && at.getWorld().getName().equalsIgnoreCase(this.world) && at.getY() >= this.minY - 0.5 && at.getY() <= this.maxY + 1.5 + this.rise(at.getX(), at.getZ()) && this.flat(at.getX(), at.getZ(), 0);
        }

        /** Внутри по плану; edge — запас внутрь. / Inside on the plan; edge — a margin inwards. */
        boolean flat(double px, double pz, double edge) {
            if (this.circle) {
                double r = this.radius + 0.5 - edge;
                return (px - this.x) * (px - this.x) + (pz - this.z) * (pz - this.z) <= r * r;
            }
            return px >= Math.min(this.x, this.x2) - 0.5 + edge && px <= Math.max(this.x, this.x2) + 0.5 - edge && pz >= Math.min(this.z, this.z2) - 0.5 + edge && pz <= Math.max(this.z, this.z2) + 0.5 - edge;
        }

        Location centre() {
            World where = Bukkit.getWorld(this.world);
            return where == null ? null : new Location(where, this.circle ? this.x : (this.x + this.x2) / 2, this.minY + 1, this.circle ? this.z : (this.z + this.z2) / 2);
        }

        boolean allows(String rule) {
            return this.cfg.getStringList("allow").stream().anyMatch(rule::equalsIgnoreCase);
        }
    }

    /** Заход игрока на арену. / A player's visit to an arena. */
    static final class Session {
        final Arena arena;
        /** Куда вернуть. / Where to bring back. */
        Location back;
        long safeUntil;
        int kills;
        int deaths;
        int streak;
        BigDecimal earned = BigDecimal.ZERO;
        ZoneBoard board;
        /** Стоит и ждёт выхода. / Standing still to leave. */
        Location leaving;
        long leaveAt;
        boolean over;
        /** Дуэль кончилась, идут секунды на сбор вещей. / The duel is over, the seconds to pick the items up are running. */
        boolean loot;

        Session(Arena arena, Location back) {
            this.arena = arena;
            this.back = back;
        }
    }

    private volatile Map<String, Arena> arenas = Map.of();
    private final Map<UUID, Session> sessions = new ConcurrentHashMap<>();
    private final Map<UUID, Location> respawn = new ConcurrentHashMap<>();
    /** Убийства и смерти этого запуска по игроку — для табло после смерти. / Kills and deaths by player, for the sidebar after a death. */
    private final Map<UUID, int[]> visit = new ConcurrentHashMap<>();
    private final Map<UUID, Long> visitAt = new ConcurrentHashMap<>();
    private final java.util.Set<UUID> moving = ConcurrentHashMap.newKeySet();
    private com.igrobar.ibeconomy.platform.Tasks.Handle timer;
    private int ticks;

    public Arenas(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "arenas";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void reloaded() {
        if (!this.config.isSet("blocked-commands")) {
            this.addBlocked();
        }
        this.newRules();
        Map<String, Arena> all = new java.util.LinkedHashMap<>();
        ConfigurationSection list = this.config.getConfigurationSection("arenas");
        for (String id : list == null ? List.<String>of() : list.getKeys(false)) {
            ConfigurationSection one = list.getConfigurationSection(id);
            if (one == null || one.getString("world", "").isBlank()) {
                continue;
            }
            Arena arena = new Arena();
            arena.id = id;
            arena.cfg = one;
            arena.duel = lower(one.getString("type", "pvp")).equals("duel");
            arena.circle = !lower(one.getString("shape", "circle")).equals("box");
            arena.world = one.getString("world");
            arena.x = one.getDouble("x");
            arena.z = one.getDouble("z");
            arena.x2 = one.getDouble("x2", arena.x);
            arena.z2 = one.getDouble("z2", arena.z);
            arena.radius = Math.max(3, one.getDouble("radius", 20));
            arena.minY = one.getInt("min-y", 0);
            arena.maxY = Math.max(arena.minY + 3, one.getInt("max-y", 100));
            if (lower(one.getString("roof", "flat")).equals("dome")) {
                int height = one.getInt("dome-height", 0);
                arena.dome = Math.min(300, height > 0 ? height : arena.autoDome());
            }
            all.put(id, arena);
        }
        this.arenas = java.util.Collections.unmodifiableMap(all);
        for (Map.Entry<UUID, Session> entry : List.copyOf(this.sessions.entrySet())) {
            Arena now = all.get(entry.getValue().arena.id);
            if (!this.enabled || now == null || !this.open(now)) {
                Player player = Bukkit.getPlayer(entry.getKey());
                if (player != null) {
                    this.plugin.tasks().player(player, () -> this.out(player, "ar-closed-now"));
                }
            } else {
                entry.getValue().arena.cfg = now.cfg; // новые правила — и тем, кто уже внутри / the new rules reach those already inside
            }
        }
        if (this.timer == null) {
            this.timer = this.plugin.tasks().globalTimer(this::tick, 20L, 10L);
        }
        this.plugin.tasks().globalLater(this::regions, 30L);
        if (this.enabled) {
            this.plugin.tasks().globalLater(this::lostFences, 40L);
            this.reshape(all);
        }
    }

    // ------------------------------------------------------------------ lookups

    Map<String, Arena> all() {
        return this.arenas;
    }

    Arena arena(String id) {
        return id == null ? null : this.arenas.get(id.toLowerCase(Locale.ROOT));
    }

    String group(Arena arena) {
        return this.plugin.service().groupOfWorld(arena.world);
    }

    /** Включена, мир есть, карта отмечена. / Switched on, the world is there, the map is marked. */
    boolean open(Arena arena) {
        return this.enabled && arena.cfg.getBoolean("enabled", true) && Bukkit.getWorld(arena.world) != null && this.worksOn(this.list("maps"), this.group(arena));
    }

    List<Arena> on(String group, boolean duel) {
        return this.arenas.values().stream().filter(arena -> arena.duel == duel && this.open(arena) && group.equalsIgnoreCase(this.group(arena))).toList();
    }

    List<String> arenaMaps() {
        return this.arenas.values().stream().filter(this::open).map(this::group).distinct().toList();
    }

    Arena at(Location at) {
        for (Arena arena : this.arenas.values()) {
            if (arena.contains(at) && this.open(arena)) {
                return arena;
            }
        }
        return null;
    }

    /** Арена, где игрок сейчас дерётся; null — не на арене. / The arena the player is fighting in; null — none. */
    Arena inside(Player player) {
        Session session = this.sessions.get(player.getUniqueId());
        return session == null ? null : session.arena;
    }

    Session session(UUID uuid) {
        return this.sessions.get(uuid);
    }

    int fighters(Arena arena) {
        return (int) this.sessions.values().stream().filter(session -> session.arena.id.equals(arena.id)).count();
    }

    String name(Arena arena, CommandSender viewer) {
        String own = arena.cfg.getString("name", "");
        return own == null || own.isBlank() ? this.plugin.lang().get(viewer, arena.duel ? "ar-name-duel" : "ar-name-pvp") : Look.text(this.plugin, viewer, own);
    }

    // ------------------------------------------------------------------ the window

    void openWindow(Player player, String id) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        Session mine = this.sessions.get(player.getUniqueId());
        String group = this.group(player.getUniqueId());
        List<Arena> here = this.on(group, false);
        if (mine == null && here.isEmpty()) {
            List<String> maps = this.arenaMaps();
            if (maps.isEmpty() && player.hasPermission("ibeconomy.admin")) {
                this.send(player, "ar-none");
                this.raw(player, "ar-none-admin");
            } else {
                this.plugin.extras().liveEvents().notHere(player, maps);
            }
            return;
        }
        WindowLooks looks = this.plugin.extras().windowLooks();
        Menu menu = looks.menu(player, "arena", 3, "ar-title");
        if (mine != null) {
            menu.set(13, new Look(this.plugin, player).gap().text(mine.arena.cfg.getInt("leave-seconds", 0) > 0 ? "ar-out-lore" : "ar-out-now-lore", "%seconds%", String.valueOf(mine.arena.cfg.getInt("leave-seconds", 0))).click("ar-out-click").on(Material.OAK_DOOR, this.plugin.lang().get(player, "ar-out")), click -> {
                click.player().closeInventory();
                this.leave(click.player());
            });
            looks.open(player, menu, "arena");
            return;
        }
        Arena one = this.arena(id);
        List<Arena> show = one != null && here.contains(one) ? List.of(one) : here;
        this.plugin.tasks().async(() -> {
            List<Rows.Top> top = this.plugin.extras().activityTops().top(KIND, group, "all", 5);
            this.plugin.tasks().player(player, () -> {
                for (int i = 0; i < Math.min(7, show.size()); i++) {
                    Arena arena = show.get(i);
                    int max = arena.cfg.getInt("max-players", 0);
                    int count = this.fighters(arena);
                    Look look = new Look(this.plugin, player).gap().text(max > 0 ? "ar-count-max" : "ar-count", "%count%", String.valueOf(count), "%max%", String.valueOf(max))
                            .text("ar-safe", "%seconds%", String.valueOf(arena.cfg.getInt("protect-seconds", 5))).text(arena.cfg.getBoolean("keep-items", false) ? "ar-keeps" : "ar-loses");
                    BigDecimal reward = this.reward(arena);
                    if (reward.signum() > 0) {
                        look.text("ar-reward", "%amount%", this.rewardCurrency(arena).format(reward));
                    }
                    if (boss(arena)) {
                        look.text("ar-boss");
                    }
                    if (!top.isEmpty()) {
                        look.gap().text("ar-top");
                        for (int place = 0; place < Math.min(3, top.size()); place++) {
                            look.raw("&7" + (place + 1) + ". &f" + top.get(place).name() + " &7— &e" + ActivityTops.amount(top.get(place)));
                        }
                    }
                    BigDecimal price = this.price(arena);
                    if (price.signum() > 0) {
                        look.gap().price("look-price", this.currency(), price).balance(this.currency(), group, price);
                    }
                    boolean full = max > 0 && count >= max;
                    menu.set(Windows.place(1, i, Math.min(7, show.size())), look.click(full ? "ar-full" : "ar-enter").on(Menu.material(arena.cfg.getString("icon"), Material.IRON_SWORD), this.name(arena, player)), full ? null : click -> {
                        click.player().closeInventory();
                        this.enter(click.player(), arena);
                    });
                }
                looks.open(player, menu, "arena");
            });
        });
    }

    private boolean boss(Arena arena) {
        return this.plugin.extras().boss().inArena(arena.id);
    }

    private BigDecimal price(Arena arena) {
        return this.currency().scale(this.money(arena.cfg, "entry-price", "0"));
    }

    Currency rewardCurrency(Arena arena) {
        return this.currency(arena.cfg.getString("reward.currency", ""));
    }

    BigDecimal reward(Arena arena) {
        return this.rewardCurrency(arena).scale(this.money(arena.cfg, "reward.money", "0"));
    }

    // ------------------------------------------------------------------ in and out

    void enter(Player player, Arena arena) {
        UUID uuid = player.getUniqueId();
        if (this.sessions.containsKey(uuid) || !this.open(arena)) {
            return;
        }
        String group = this.group(uuid);
        if (!group.equalsIgnoreCase(this.group(arena))) {
            this.plugin.extras().liveEvents().notHere(player, List.of(this.group(arena)));
            return;
        }
        if (this.blocked(player) || this.plugin.extras().combat().stop(player)) {
            return;
        }
        int max = arena.cfg.getInt("max-players", 0);
        if (max > 0 && this.fighters(arena) >= max) {
            this.send(player, "ar-full-msg");
            return;
        }
        this.spot(arena, null, place -> {
            if (place == null) {
                this.send(player, "ar-no-spot");
                return;
            }
            BigDecimal price = this.price(arena);
            if (price.signum() > 0) {
                if (!this.accounts().withdraw(uuid, this.currency(), this.currency().storageGroup(group), price, TxType.EVENT_PAY, "arena", null, "arena " + arena.id).success()) {
                    Look.poor(this.plugin, player, this.currency(), price, group);
                    return;
                }
                this.plugin.tasks().async(() -> this.treasury().collect("shop", this.currency(), group, price, "arena"));
            }
            this.plugin.tasks().player(player, () -> this.put(player, arena, place, null));
        });
    }

    /** Поставить на арену: safe — своя защита в секундах, null — как у арены. / Put into an arena: safe — own protection in seconds, null — the arena's. */
    Session put(Player player, Arena arena, Location place, Integer safe) {
        Session session = this.begin(player, arena, player.getLocation(), safe);
        this.moving.add(player.getUniqueId());
        this.go(player, place);
        this.plugin.tasks().playerLater(player, () -> this.moving.remove(player.getUniqueId()), 10L);
        return session;
    }

    private Session begin(Player player, Arena arena, Location back, Integer safe) {
        UUID uuid = player.getUniqueId();
        Location home = Spot.read(arena.cfg.getString("exit", ""));
        Session session = new Session(arena, home != null ? home : arena.contains(back) || back == null ? this.outside(arena) : back);
        int seconds = safe == null ? Math.max(0, arena.cfg.getInt("protect-seconds", 5)) : safe;
        session.safeUntil = System.currentTimeMillis() + seconds * 1000L;
        int[] before = System.currentTimeMillis() - this.visitAt.getOrDefault(uuid, 0L) < 600_000L ? this.visit.get(uuid) : null;
        if (before != null) {
            session.kills = before[0]; // умер и вернулся — счёт захода продолжается / died and came back — the visit's score goes on
            session.deaths = before[1];
        }
        this.sessions.put(uuid, session);
        String keep = Spot.write(session.back);
        this.plugin.tasks().async(() -> this.data(uuid, "arena_back", keep));
        if (player.getGameMode() != GameMode.CREATIVE && player.getGameMode() != GameMode.SPECTATOR && !arena.allows("fly") && player.getAllowFlight()) {
            player.setFlying(false);
            player.setAllowFlight(false);
        }
        if (seconds > 0) {
            player.sendTitle(this.name(arena, player), this.plugin.lang().get(player, "ar-safe-title", "%seconds%", String.valueOf(seconds)), 5, 40, 10);
            this.send(player, "ar-in", "%arena%", this.name(arena, player), "%seconds%", String.valueOf(seconds));
        }
        return session;
    }

    /** Рядом с ареной, снаружи. / Next to the arena, outside. */
    private Location outside(Arena arena) {
        World world = Bukkit.getWorld(arena.world);
        return world == null ? null : world.getSpawnLocation();
    }

    private void go(Player player, Location place) {
        player.setFallDistance(0);
        Spot.teleport(player, place);
    }

    /** Выйти: не в бою, постоять на месте. / Leave: not in a fight, stand still. */
    void leave(Player player) {
        Session session = this.sessions.get(player.getUniqueId());
        if (session == null) {
            this.send(player, "ar-not-in");
            return;
        }
        boolean duel = this.plugin.extras().duels().busy(player.getUniqueId());
        if (session.leaving != null || !duel && this.plugin.extras().combat().stop(player)) {
            return;
        }
        // дуэль, где ещё не дрались, можно отменить: ставки вернутся обоим / a duel with no fight yet can be called off: both get their stakes back
        int seconds = duel ? this.plugin.extras().duels().leaving(player) : Math.max(0, session.arena.cfg.getInt("leave-seconds", 0));
        if (seconds < 0) {
            return;
        }
        if (seconds == 0) {
            this.gone(player);
            return;
        }
        session.leaving = player.getLocation().clone();
        session.leaveAt = System.currentTimeMillis() + seconds * 1000L;
        this.send(player, duel ? "du-leaving" : "ar-leaving", "%seconds%", String.valueOf(seconds));
    }

    private void gone(Player player) {
        if (this.plugin.extras().duels().busy(player.getUniqueId())) {
            this.plugin.extras().duels().walkAway(player);
        } else {
            this.out(player, "ar-left");
        }
    }

    /** Убрать с арены и вернуть туда, откуда пришёл. / Take out of the arena and bring back to where he came from. */
    void out(Player player, String message) {
        Session session = this.finish(player);
        if (session == null) {
            return;
        }
        this.moving.add(player.getUniqueId());
        this.go(player, session.back);
        this.plugin.tasks().playerLater(player, () -> this.moving.remove(player.getUniqueId()), 10L);
        this.visit.remove(player.getUniqueId());
        if (message != null) {
            this.send(player, message);
        }
    }

    private Session finish(Player player) {
        UUID uuid = player.getUniqueId();
        Session session = this.sessions.remove(uuid);
        if (session == null) {
            return null;
        }
        session.over = true;
        this.visit.put(uuid, new int[] {session.kills, session.deaths});
        this.visitAt.put(uuid, System.currentTimeMillis());
        this.plugin.extras().combat().calm(uuid);
        if (session.board != null) {
            session.board.close(player);
            session.board = null;
        }
        this.plugin.tasks().async(() -> this.data(uuid, "arena_back", null));
        return session;
    }

    /**
     * Место появления: отмеченные точки или случайное; far — подальше от этого места (дуэль).
     * Where to appear: marked points or a random place; far — far from this place (a duel).
     */
    void spot(Arena arena, Location far, java.util.function.Consumer<Location> done) {
        List<Location> points = lower(arena.cfg.getString("entry", "random")).equals("points") || arena.duel ? Spot.read(arena.cfg.getStringList("points")) : List.of();
        if (!points.isEmpty()) {
            Location point = far == null ? Spot.any(points) : points.stream().max(java.util.Comparator.comparingDouble(one -> one.distanceSquared(far))).orElseThrow();
            this.plugin.tasks().location(point, () -> {
                if (clear(point)) {
                    done.accept(point);
                } else { // точку застроили — рядом с ней, а нет места — случайное / the point has been built over — beside it, or a random place
                    this.near(arena, point, place -> {
                        if (place != null) {
                            done.accept(place);
                        } else {
                            this.random(arena, far, done, 0);
                        }
                    });
                }
            });
            return;
        }
        this.random(arena, far, done, 0);
    }

    private void random(Arena arena, Location far, java.util.function.Consumer<Location> done, int count) {
        World world = Bukkit.getWorld(arena.world);
        if (world == null || count >= 40) {
            done.accept(null);
            return;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double px;
        double pz;
        if (arena.circle) {
            Location at = Spot.ring(world, arena.x, arena.z, 0, Math.max(1, arena.radius - 2.5));
            px = at.getX();
            pz = at.getZ();
        } else {
            px = Math.floor(Math.min(arena.x, arena.x2) + 2 + random.nextDouble(Math.max(1, Math.abs(arena.x - arena.x2) - 4))) + 0.5;
            pz = Math.floor(Math.min(arena.z, arena.z2) + 2 + random.nextDouble(Math.max(1, Math.abs(arena.z - arena.z2) - 4))) + 0.5;
        }
        Location column = new Location(world, px, arena.minY, pz);
        double need = far == null ? 0 : Math.max(4, (arena.circle ? arena.radius : Math.min(Math.abs(arena.x - arena.x2), Math.abs(arena.z - arena.z2)) / 2) * (count < 25 ? 0.9 : 0.4));
        this.plugin.tasks().location(column, () -> {
            Location floor = count < 40 ? this.floor(arena, column) : null;
            boolean crowded = floor != null && this.sessions.keySet().stream().map(Bukkit::getPlayer).anyMatch(other -> other != null && other.getWorld().equals(world) && other.getLocation().distanceSquared(floor) < 25 && count < 20);
            if (floor == null || crowded || far != null && floor.distanceSquared(far) < need * need) {
                this.random(arena, far, done, count + 1);
            } else {
                floor.setYaw(random.nextInt(360));
                done.accept(floor);
            }
        });
    }

    /**
     * Не замкнутая пустота внутри постамента или стены: отсюда есть куда уйти хотя бы на 60 блоков воздуха.
     * Not a closed hollow inside a pedestal or a wall: from here there are at least 60 blocks of air to go to.
     */
    static boolean roomy(World world, int x, int y, int z) {
        java.util.ArrayDeque<int[]> queue = new java.util.ArrayDeque<>();
        java.util.Set<Long> seen = new java.util.HashSet<>();
        queue.add(new int[] {x, y, z});
        seen.add(0L);
        while (!queue.isEmpty()) {
            if (seen.size() > 60) {
                return true;
            }
            int[] at = queue.poll();
            for (int[] step : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {0, 1, 0}, {0, -1, 0}}) {
                int nx = at[0] + step[0];
                int ny = at[1] + step[1];
                int nz = at[2] + step[2];
                long key = ((long) (nx - x) & 0xffff) << 32 | ((long) (ny - y) & 0xffff) << 16 | (long) (nz - z) & 0xffff;
                // человек пройдёт, только если свободны два блока / a man passes only where two blocks are free
                if (!seen.contains(key) && world.getBlockAt(nx, ny, nz).isPassable() && world.getBlockAt(nx, ny + 1, nz).isPassable()) {
                    seen.add(key);
                    queue.add(new int[] {nx, ny, nz});
                }
            }
        }
        return seen.size() > 60;
    }

    /** Тело в этой точке не в блоках (полублок и ковёр под ногами — можно). / The body at this point is not in blocks (a slab or a carpet under the feet is fine). */
    static boolean clear(Location at) {
        World world = at.getWorld();
        return world.getBlockAt(at.getBlockX(), (int) Math.floor(at.getY() + 0.6), at.getBlockZ()).isPassable() && world.getBlockAt(at.getBlockX(), (int) Math.floor(at.getY() + 1.7), at.getBlockZ()).isPassable();
    }

    /** Ближайшее к точке место, где можно встать; не нашлось — null. / The nearest place to the point where one can stand; none — null. */
    void near(Arena arena, Location point, java.util.function.Consumer<Location> done) {
        this.plugin.tasks().location(point, () -> {
            Location best = null;
            for (int far = 0; far <= 12 && best == null; far++) {
                double least = Double.MAX_VALUE;
                for (int dx = -far; dx <= far; dx++) {
                    for (int dz = -far; dz <= far; dz++) {
                        if (Math.max(Math.abs(dx), Math.abs(dz)) != far || !arena.flat(point.getX() + dx, point.getZ() + dz, 1)) {
                            continue;
                        }
                        Location floor = this.floor(arena, point.clone().add(dx, 0, dz));
                        if (floor != null && Math.abs(floor.getY() - point.getY()) <= 12 && floor.distanceSquared(point) < least) {
                            least = floor.distanceSquared(point);
                            best = floor;
                        }
                    }
                }
            }
            if (best != null) {
                best.setYaw(point.getYaw());
                best.setPitch(point.getPitch());
            }
            done.accept(best);
        });
    }

    /** Пол, ближайший к отмеченному уровню: не крыша и не подвал. / The floor nearest to the marked level: neither the roof nor a cellar. */
    private Location floor(Arena arena, Location column) {
        World world = column.getWorld();
        int level = Math.max(arena.minY, Math.min(arena.maxY, arena.cfg.getInt("level", arena.minY)));
        for (int step = 0; step <= (arena.maxY - arena.minY) * 2; step++) {
            int y = level + (step % 2 == 0 ? step / 2 : -(step + 1) / 2);
            if (y < arena.minY || y > arena.maxY) {
                continue;
            }
            Material type = world.getBlockAt(column.getBlockX(), y, column.getBlockZ()).getType();
            if (type == Material.BARRIER || !Actions.standable(world, column.getBlockX(), y + 1, column.getBlockZ()) || !roomy(world, column.getBlockX(), y + 1, column.getBlockZ())) {
                continue;
            }
            return new Location(world, column.getBlockX() + 0.5, y + 1, column.getBlockZ() + 0.5);
        }
        return null;
    }

    // ------------------------------------------------------------------ every half a second

    private void tick() {
        this.ticks++;
        if (this.sessions.isEmpty()) {
            return;
        }
        for (Map.Entry<UUID, Session> entry : this.sessions.entrySet()) {
            Player player = Bukkit.getPlayer(entry.getKey());
            Session session = entry.getValue();
            if (player == null) {
                this.sessions.remove(entry.getKey());
                continue;
            }
            this.plugin.tasks().player(player, () -> this.one(player, session));
        }
    }

    private void one(Player player, Session session) {
        if (session.over || player.isDead()) {
            return;
        }
        long now = System.currentTimeMillis();
        long safe = session.safeUntil - now;
        if (safe > 0) {
            this.plugin.extras().combat().bar(player, this.plugin.lang().get(player, session.loot ? "du-loot-bar" : "ar-safe-bar", "%seconds%", String.valueOf((safe + 999) / 1000)));
        } else if (session.safeUntil > 0) {
            session.safeUntil = 0;
            this.plugin.extras().combat().bar(player, this.plugin.lang().get(player, "ar-safe-over"));
        }
        if (session.leaving != null) {
            Location at = player.getLocation();
            if (!at.getWorld().equals(session.leaving.getWorld()) || at.distanceSquared(session.leaving) > 0.3 && !this.plugin.extras().duels().busy(player.getUniqueId()) || this.plugin.extras().combat().left(player.getUniqueId()) > 0) {
                session.leaving = null;
                this.send(player, "ar-leave-stopped");
            } else if (now >= session.leaveAt) {
                this.gone(player);
                return;
            } else {
                this.plugin.extras().combat().bar(player, this.plugin.lang().get(player, this.plugin.extras().duels().busy(player.getUniqueId()) ? "du-leave-bar" : "ar-leave-bar", "%seconds%", String.valueOf((session.leaveAt - now + 999) / 1000)));
            }
        }
        if (!this.moving.contains(player.getUniqueId()) && !session.arena.contains(player.getLocation())) {
            this.walkedOut(player, session);
            return;
        }
        if (this.config.getBoolean("board.enabled", true) && lower(this.config.getString("board.mode", "own")).equals("own")) {
            if (session.board == null) {
                session.board = ZoneBoard.open(player);
            }
            if (session.board != null) {
                boolean duel = this.plugin.extras().duels().busy(player.getUniqueId());
                session.board.show(player, this.line(player, session, this.config.getString(duel ? "board.duel-title" : "board.title", "")), this.lines(player, session, duel));
            }
        } else if (session.board != null) {
            session.board.close(player);
            session.board = null;
        }
    }

    /** Оказался снаружи без нашего ведома: чужой телепорт или баг стены. / Is outside without our knowledge: another plugin's teleport or a wall bug. */
    private void walkedOut(Player player, Session session) {
        if (this.plugin.extras().combat().left(player.getUniqueId()) > 0 || this.plugin.extras().duels().busy(player.getUniqueId())) {
            this.spot(session.arena, null, place -> {
                if (place != null) {
                    this.plugin.tasks().player(player, () -> this.go(player, place));
                }
            });
            return;
        }
        this.finish(player); // ушёл телепортом: /spawn, меню / left by a teleport: /spawn, a menu
    }

    // ------------------------------------------------------------------ the sidebar

    private final Map<String, Object[]> places = new ConcurrentHashMap<>();

    /** Место в топе арены и лидер; из базы раз в 10 секунд. / The place in the arena top and the leader; from the database once in 10 seconds. */
    @SuppressWarnings("unchecked")
    private List<Rows.Top> top(String group) {
        Object[] cached = this.places.get(group);
        long now = System.currentTimeMillis();
        if (cached == null || now - (long) cached[1] > 10_000L) {
            this.places.put(group, new Object[] {cached == null ? List.of() : cached[0], now});
            this.plugin.tasks().async(() -> this.places.put(group, new Object[] {this.plugin.extras().activityTops().top(KIND, group, "all", 100), System.currentTimeMillis()}));
        }
        return cached == null ? List.of() : (List<Rows.Top>) cached[0];
    }

    private List<String> lines(Player player, Session session, boolean duel) {
        List<String> out = new ArrayList<>();
        boolean site = !Look.site(this.plugin, "zone-board").isEmpty();
        for (String line : this.config.getStringList(duel ? "board.duel-lines" : "board.lines")) {
            if (line.contains("%site%") && !site) {
                if (!out.isEmpty() && out.get(out.size() - 1).isBlank()) {
                    out.remove(out.size() - 1);
                }
                continue;
            }
            out.add(this.line(player, session, line));
        }
        return out.size() > 15 ? out.subList(0, 15) : out;
    }

    private String line(Player player, Session session, String raw) {
        String text = raw;
        for (String key : List.of("arena", "fighters", "kills", "deaths", "streak", "earned", "combat", "place", "leader", "leader_kills", "total", "enemy", "enemy_health", "enemy_hearts", "ping", "enemy_ping", "stake", "time")) {
            if (text.contains("%" + key + "%")) {
                text = text.replace("%" + key + "%", this.value(player, session, key));
            }
        }
        return this.plugin.extras().customMenus().text(player, text.replace("%site%", Look.site(this.plugin, "zone-board")));
    }

    String value(Player player, Session session, String key) {
        UUID uuid = player.getUniqueId();
        List<Rows.Top> top = List.of("place", "leader", "leader_kills", "total").contains(key) ? this.top(this.group(session.arena)) : List.of();
        return switch (key) {
            case "arena" -> this.name(session.arena, player);
            case "fighters" -> String.valueOf(this.fighters(session.arena));
            case "kills" -> String.valueOf(session.kills);
            case "deaths" -> String.valueOf(session.deaths);
            case "streak" -> String.valueOf(session.streak);
            case "earned" -> this.rewardCurrency(session.arena).format(session.earned);
            case "combat" -> {
                int left = this.plugin.extras().combat().left(uuid);
                yield left > 0 ? this.plugin.lang().get(player, "ar-board-combat", "%seconds%", String.valueOf(left)) : this.plugin.lang().get(player, "ar-board-free");
            }
            case "place" -> {
                int place = 0;
                for (int i = 0; i < top.size(); i++) {
                    if (top.get(i).uuid().equals(uuid)) {
                        place = i + 1;
                    }
                }
                yield place == 0 ? "-" : String.valueOf(place);
            }
            case "total" -> top.stream().filter(row -> row.uuid().equals(uuid)).findFirst().map(ActivityTops::amount).orElse("0");
            case "leader" -> top.isEmpty() ? "-" : top.get(0).name();
            case "leader_kills" -> top.isEmpty() ? "0" : ActivityTops.amount(top.get(0));
            default -> this.plugin.extras().duels().value(player, key);
        };
    }

    // ------------------------------------------------------------------ commands inside

    /** Чего на арене нельзя с самого начала: дом, вызов друзей, лечение и полёт командами. / Forbidden in an arena from the start: a home, calling friends, healing and flying with commands. */
    static final List<String> BLOCKED = List.of("sethome", "setwarp", "tpa", "tpahere", "tpaccept", "tpacceptall", "back", "fly", "god", "heal", "feed", "repair", "fix", "clan sethome", "privat sethome");

    private static final String RULE = "keep-items: false";
    private boolean ruled;

    /**
     * 1.6.0, один раз, для арен из пробных сборок: вещи достаются победителю, выход сразу. Дальше решает админ в карточке.
     * Once, for arenas made by the test builds: the winner gets the items, leaving is instant. After that it is up to the admin in the card.
     */
    private void newRules() {
        if (this.ruled) {
            return;
        }
        this.ruled = true;
        this.itemRule();
        this.pingLines();
        File file = this.plugin.file(FILE);
        try {
            String text = file.isFile() ? DataFile.read(file) : "";
            if (text.isEmpty() || text.contains(RULE)) {
                return;
            }
            String next = text.replaceAll("(?m)^( +)keep-items: true[ \\t]*$", "$1keep-items: false").replaceAll("(?m)^( +)leave-seconds: 3[ \\t]*$", "$1leave-seconds: 0");
            next = next.stripTrailing() + "\n\n# " + RULE + " — вещи достаются тому, кто убил; от босса, мобов и падения остаются / the killer gets the items; a boss, mobs and falls don't take them\n";
            DataFile.save(this.plugin, file, next);
            org.bukkit.configuration.file.YamlConfiguration yaml = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(new java.io.StringReader(next));
            this.config = yaml;
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning("arenas.yml: " + exception.getMessage());
        }
    }

    private static final List<String> OLD_LINES = List.of("&7{t:ar-b-enemy}: &f%enemy%", "&7{t:ar-b-health}: &c%enemy_health% ❤", "", "&7{t:ar-b-stake}: &6%stake%", "&7{t:ar-b-time}: &e%time%", "", "&e%site%");

    /** 1.6.2: табло дуэли с пингом; строки, которые админ менял, не трогаются. / The duel's sidebar with the ping; lines changed by the admin stay. */
    private void pingLines() {
        if (!this.config.getStringList("board.duel-lines").equals(OLD_LINES)) {
            return;
        }
        List<String> next = List.of("&7{t:ar-b-enemy}:", "&f%enemy% &c%enemy_hearts%", "", "&7{t:ar-b-ping}:", "&7{t:ar-b-ping-you}: &a%ping% ms", "&7{t:ar-b-ping-enemy}: &a%enemy_ping% ms", "", "&7{t:ar-b-stake}: &6%stake%", "&7{t:ar-b-ends}: &e%time%", "", "&e%site%");
        File file = this.plugin.file(FILE);
        try {
            String text = file.isFile() ? YamlCards.set(DataFile.read(file), next, List.of("board", "duel-lines")) : null;
            if (text != null) {
                org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
                yaml.loadFromString(text);
                DataFile.save(this.plugin, file, text);
                this.config = yaml;
            }
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning("arenas.yml: " + exception.getMessage());
        }
    }

    private static final String ITEMS = "# 1.6.0: + battle-items";

    /** 1.6.0, один раз: предметы для боя открываются на всех уже созданных аренах. Дальше решает админ в карточке. / Once: battle items are allowed in every arena made before. After that it is up to the admin in the card. */
    private void itemRule() {
        File file = this.plugin.file(FILE);
        try {
            String text = file.isFile() ? DataFile.read(file) : "";
            if (text.isEmpty() || text.contains(ITEMS)) {
                return;
            }
            org.bukkit.configuration.file.YamlConfiguration yaml = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(new java.io.StringReader(text));
            ConfigurationSection list = yaml.getConfigurationSection("arenas");
            for (String id : list == null ? List.<String>of() : new ArrayList<>(list.getKeys(false))) {
                List<String> allow = new ArrayList<>(list.getStringList(id + ".allow"));
                if (list.isConfigurationSection(id) && allow.stream().noneMatch("battle-items"::equalsIgnoreCase)) {
                    allow.add("battle-items");
                    text = text == null ? null : YamlCards.set(text, allow, List.of("arenas", id, "allow"));
                }
            }
            if (text == null) {
                return;
            }
            text = text.stripTrailing() + "\n" + ITEMS + "\n";
            yaml = new org.bukkit.configuration.file.YamlConfiguration();
            yaml.loadFromString(text);
            DataFile.save(this.plugin, file, text);
            this.config = yaml;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning("arenas.yml: " + exception.getMessage());
        }
    }

    /** В файле, созданном раньше, списка нет — дописать его один раз, чтобы он был виден в редакторе. / A file made earlier has no list — add it once so that the editor shows it. */
    private void addBlocked() {
        this.config.set("blocked-commands", BLOCKED);
        File file = this.plugin.file(FILE);
        try {
            String text = file.isFile() ? DataFile.read(file) : "";
            java.util.regex.Matcher place = java.util.regex.Pattern.compile("(?m)^maps:.*(?:\\R[ \\t]*-.*)*\\R?").matcher(text);
            if (!text.contains("\nblocked-commands:") && place.find()) {
                String add = "\n# Команды, которые не работают на арене, даже когда боя нет. / Commands that don't work in an arena even without a fight.\nblocked-commands: [" + String.join(", ", BLOCKED) + "]\n";
                String head = text.substring(0, place.end());
                DataFile.save(this.plugin, file, (head.endsWith("\n") ? head : head + "\n") + add + text.substring(place.end()));
            }
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning("arenas.yml: " + exception.getMessage());
        }
    }

    /** /cmi sethome, /essentials:sethome и /sethome — одно и то же. / /cmi sethome, /essentials:sethome and /sethome are the same. */
    static boolean blocked(String message, List<String> list) {
        List<String> words = new ArrayList<>(List.of(message.replaceFirst("^/", "").trim().toLowerCase(Locale.ROOT).split("\\s+")));
        words.set(0, words.get(0).substring(words.get(0).indexOf(':') + 1));
        if (words.size() > 1 && words.get(0).equals("cmi")) {
            words.remove(0);
        }
        String line = String.join(" ", words) + " ";
        return list.stream().map(one -> one.replaceFirst("^/", "").trim().toLowerCase(Locale.ROOT)).anyMatch(one -> !one.isEmpty() && line.startsWith(one + " "));
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onArenaCommand(org.bukkit.event.player.PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        if (this.arenas.isEmpty() || player.hasPermission("ibeconomy.admin") || !this.sessions.containsKey(player.getUniqueId()) && this.at(player.getLocation()) == null) {
            return;
        }
        if (blocked(event.getMessage(), this.config.getStringList("blocked-commands"))) {
            event.setCancelled(true);
            this.send(player, "ar-no-command");
        }
    }

    // ------------------------------------------------------------------ walls

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        if (event instanceof PlayerTeleportEvent || this.arenas.isEmpty() || event.getTo() == null) {
            return;
        }
        Location from = event.getFrom();
        Location to = event.getTo();
        if (from.getX() == to.getX() && from.getZ() == to.getZ() && Math.abs(from.getY() - to.getY()) < 0.01) {
            return;
        }
        Player player = event.getPlayer();
        Session session = this.sessions.get(player.getUniqueId());
        if (session != null) {
            if (!session.arena.contains(to) && !this.moving.contains(player.getUniqueId())) {
                if (session.arena.contains(from)) {
                    Location stay = from.clone();
                    stay.setYaw(to.getYaw());
                    stay.setPitch(to.getPitch());
                    event.setTo(stay);
                    this.plugin.extras().combat().hint(player, "ar-wall");
                }
            }
            return;
        }
        if (player.getGameMode() == GameMode.SPECTATOR || player.getGameMode() == GameMode.CREATIVE || player.hasPermission(PASS)) {
            return;
        }
        Arena arena = this.at(to);
        if (arena != null && !arena.contains(from) && arena.cfg.getBoolean("closed", true)) {
            Location stay = from.clone();
            stay.setYaw(to.getYaw());
            stay.setPitch(to.getPitch());
            event.setTo(stay);
            this.plugin.extras().combat().hint(player, "ar-no-walk");
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        if (this.arenas.isEmpty() || event.getTo() == null) {
            return;
        }
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        String cause = event.getCause().name();
        Session session = this.sessions.get(uuid);
        if (session == null) {
            Arena arena = this.moving.contains(uuid) ? null : this.at(event.getTo());
            if (arena == null || player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR || player.hasPermission(PASS)) {
                return;
            }
            if (cause.equals("ENDER_PEARL") || cause.startsWith("CHORUS") || cause.equals("CONSUMABLE_EFFECT") || arena.duel) {
                event.setCancelled(true); // жемчугом внутрь не попасть / no way in with a pearl
                this.plugin.extras().combat().hint(player, "ar-no-walk");
                return;
            }
            // чужой телепорт (/warp pvp) — это тоже вход / another plugin's teleport (/warp pvp) is an entrance too
            this.begin(player, arena, event.getFrom(), null);
            return;
        }
        if (this.moving.contains(uuid) || session.arena.contains(event.getTo())) {
            return;
        }
        if (cause.equals("ENDER_PEARL") || cause.startsWith("CHORUS") || cause.equals("CONSUMABLE_EFFECT")) {
            event.setCancelled(true);
            if (cause.equals("ENDER_PEARL") && player.getGameMode() != GameMode.CREATIVE) {
                player.getInventory().addItem(new ItemStack(Material.ENDER_PEARL)); // улетел за стену — жемчуг вернётся / flew over the wall — the pearl comes back
            }
            this.plugin.extras().combat().hint(player, "ar-wall");
            return;
        }
        if (this.plugin.extras().combat().left(uuid) > 0 || this.plugin.extras().duels().busy(uuid)) {
            if (!player.hasPermission("ibeconomy.admin")) {
                event.setCancelled(true);
                this.plugin.extras().combat().stop(player);
            }
        }
    }

    // ------------------------------------------------------------------ rules

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (this.sessions.isEmpty() && this.arenas.isEmpty() || !(event.getEntity() instanceof Player victim)) {
            return;
        }
        Player attacker = Combat.attacker(event.getDamager());
        Session mine = this.sessions.get(victim.getUniqueId());
        long now = System.currentTimeMillis();
        if (attacker == null) {
            if (mine != null && mine.safeUntil > now) {
                event.setCancelled(true);
            }
            return;
        }
        Session his = this.sessions.get(attacker.getUniqueId());
        if (mine == null && his == null || attacker.equals(victim)) {
            return;
        }
        if (mine == null || his == null || !mine.arena.id.equals(his.arena.id)) {
            event.setCancelled(true); // снаружи внутрь и обратно не бьют / no hits through the wall
            return;
        }
        if (this.plugin.extras().duels().apart(victim.getUniqueId(), attacker.getUniqueId())) {
            event.setCancelled(true);
            boolean self = this.plugin.extras().duels().busy(attacker.getUniqueId());
            this.plugin.extras().combat().hint(attacker, self ? "du-only-rival" : "du-hands-off", "%player%", victim.getName());
        } else if (mine.safeUntil > now) {
            event.setCancelled(true);
            this.plugin.extras().combat().hint(attacker, "ar-he-safe", "%player%", victim.getName());
        } else if (his.safeUntil > now) {
            event.setCancelled(true);
            this.plugin.extras().combat().hint(attacker, "ar-you-safe", "%seconds%", String.valueOf((his.safeUntil - now + 999) / 1000));
        } else if (this.plugin.extras().boss().noPvp(mine.arena.id) && !this.plugin.extras().duels().pair(victim.getUniqueId(), attacker.getUniqueId())) {
            event.setCancelled(true);
            this.plugin.extras().combat().hint(attacker, "ar-boss-truce");
        }
    }

    /** Падение и прочий урон во время защиты. / Falls and other damage while protected. */
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        if (!(event instanceof EntityDamageByEntityEvent) && event.getEntity() instanceof Player player) {
            Session session = this.sessions.get(player.getUniqueId());
            if (session != null && session.safeUntil > System.currentTimeMillis()) {
                event.setCancelled(true);
            }
        }
    }

    private boolean forbid(Player player, String rule, Cancellable event) {
        Session session = this.sessions.get(player.getUniqueId());
        if (session == null || session.arena.allows(rule) || this.plugin.extras().duels().kitted(player.getUniqueId()) && !rule.equals("fly")) {
            return false; // кит сервера админ собрал сам: в нём можно всё / the admin made the server kit himself: all of it is allowed
        }
        event.setCancelled(true);
        this.plugin.extras().combat().hint(player, "ar-forbidden", "%what%", this.plugin.lang().get(player, "cd-allow-" + rule));
        return true;
    }

    static String rule(Material type) {
        String name = type.name();
        return switch (name) {
            case "ENDER_PEARL" -> "pearl";
            case "GOLDEN_APPLE" -> "golden-apple";
            case "ENCHANTED_GOLDEN_APPLE" -> "enchanted-apple";
            case "POTION", "SPLASH_POTION", "LINGERING_POTION" -> "potion";
            case "SHIELD" -> "shield";
            case "BOW", "CROSSBOW" -> "bow";
            case "END_CRYSTAL", "RESPAWN_ANCHOR" -> "crystal";
            case "TRIDENT" -> "trident";
            case "MACE" -> "mace";
            case "WIND_CHARGE" -> "wind-charge";
            case "FISHING_ROD" -> "fishing-rod";
            case "CHORUS_FRUIT" -> "chorus";
            case "TOTEM_OF_UNDYING" -> "totem";
            default -> null;
        };
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onUse(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        Session session = this.sessions.get(player.getUniqueId());
        if (session == null || event.getItem() == null || event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        Material type = event.getItem().getType();
        String rule = rule(type);
        if (rule != null && !type.isEdible()) {
            this.forbid(player, rule, event);
        }
        if (!this.plugin.extras().duels().kitted(player.getUniqueId()) && session.arena.cfg.getStringList("forbidden").stream().anyMatch(mask -> type.name().matches(mask.toUpperCase(Locale.ROOT).replace("*", ".*")))) {
            event.setCancelled(true);
            this.plugin.extras().combat().hint(player, "ar-forbidden", "%what%", Auction.itemName(event.getItem()));
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onEat(PlayerItemConsumeEvent event) {
        String rule = rule(event.getItem().getType());
        if (rule != null) {
            this.forbid(event.getPlayer(), rule, event);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onMace(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player player && this.sessions.containsKey(player.getUniqueId())) {
            ItemStack hand = player.getInventory().getItemInMainHand();
            String rule = hand == null ? null : rule(hand.getType());
            if ("mace".equals(rule) || "trident".equals(rule)) {
                this.forbid(player, rule, event);
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onTotem(EntityResurrectEvent event) {
        if (event.getEntity() instanceof Player player) {
            this.forbid(player, "totem", event);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onGlide(EntityToggleGlideEvent event) {
        if (event.isGliding() && event.getEntity() instanceof Player player) {
            this.forbid(player, "elytra", event);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onFly(PlayerToggleFlightEvent event) {
        if (event.isFlying() && event.getPlayer().getGameMode() != GameMode.CREATIVE && event.getPlayer().getGameMode() != GameMode.SPECTATOR) {
            this.forbid(event.getPlayer(), "fly", event);
        }
    }

    /** Напитки плагина: разрешены ли на этой арене. / The plugin's drinks: whether they are allowed in this arena. */
    boolean noDrinks(Player player) {
        Session session = this.sessions.get(player.getUniqueId());
        if (session == null || session.arena.allows("drinks")) {
            return false;
        }
        this.send(player, "ar-forbidden", "%what%", this.plugin.lang().get(player, "cd-allow-drinks"));
        return true;
    }

    /** Он на арене или в дуэли, и предметы для боя там разрешены. / He is in an arena or a duel, and battle items are allowed there. */
    boolean itemsHere(Player player) {
        Session session = this.sessions.get(player.getUniqueId());
        return session != null && session.arena.allows("battle-items");
    }

    /** 1.6.0: предметы для боя: разрешены ли на этой арене. / Battle items: whether they are allowed in this arena. */
    boolean noItems(Player player, boolean tell) {
        Session session = this.sessions.get(player.getUniqueId());
        if (session == null || session.arena.allows("battle-items")) {
            return false;
        }
        if (tell) {
            this.send(player, "ar-forbidden", "%what%", this.plugin.lang().get(player, "cd-allow-battle-items"));
        }
        return true;
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        this.guard(event.getPlayer(), event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        this.guard(event.getPlayer(), event.getBlock(), event);
    }

    /** Ломать и ставить на арене нельзя и без WorldGuard. / No breaking or placing in an arena even without WorldGuard. */
    private void guard(Player player, Block block, Cancellable event) {
        if (!this.arenas.isEmpty() && this.at(block.getLocation()) != null && (this.sessions.containsKey(player.getUniqueId()) || !player.hasPermission("ibeconomy.admin"))) {
            event.setCancelled(true);
        }
    }

    // ------------------------------------------------------------------ death

    /** true — смертью занимается арена, общий топ не считает её сам. / true — the arena handles this death, the common top doesn't count it itself. */
    boolean counts(Player victim) {
        return this.sessions.containsKey(victim.getUniqueId()) || this.dying.contains(victim.getUniqueId());
    }

    private final java.util.Set<UUID> dying = ConcurrentHashMap.newKeySet();
    private final Map<UUID, UUID> killers = new ConcurrentHashMap<>();

    /** Кто убил на арене только что. / Who has just killed him in an arena. */
    UUID killedBy(UUID victim) {
        return this.killers.get(victim);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Session session = this.sessions.get(victim.getUniqueId());
        if (session == null) {
            return;
        }
        UUID uuid = victim.getUniqueId();
        this.dying.add(uuid);
        this.plugin.tasks().globalLater(() -> {
            this.dying.remove(uuid);
            this.killers.remove(uuid);
        }, 5L);
        UUID by = this.plugin.extras().combat().killer(victim);
        // дуэль решает сама: на китах и на деньги вещи остаются, на всё — выпадают / a duel decides itself: with kits and for money items stay, for all — drop
        String duel = this.plugin.extras().duels().mode(uuid);
        boolean kit = this.plugin.extras().duels().kitted(uuid);
        this.plugin.extras().duels().kits().giveBack(victim);
        boolean levels = kit || "money".equals(duel) || session.arena.cfg.getBoolean("keep-levels", true);
        boolean stay = duel == null ? session.arena.cfg.getBoolean("keep-items", false) : !duel.equals("all");
        if (stay && duel != null) {
            this.must.add(uuid);
        }
        // вещи выпадают при любой смерти: от игрока, босса, мобов, падения / items drop on any death: from a player, a boss, mobs, a fall
        if (stay) {
            event.setKeepInventory(true);
            event.getDrops().clear();
            this.kept.put(uuid, new Kept(copy(victim.getInventory().getContents()), levels ? victim.getLevel() : 0, levels ? victim.getExp() : 0));
        } else if (event.getKeepInventory()) { // правило мира keepInventory: на арене вещи всё равно выпадают / the world's keepInventory rule: in an arena items drop anyway
            event.setKeepInventory(false);
            if (event.getDrops().isEmpty()) {
                for (ItemStack item : copy(victim.getInventory().getContents())) {
                    if (item != null && !item.getType().isAir() && !item.containsEnchantment(org.bukkit.enchantments.Enchantment.VANISHING_CURSE)) {
                        event.getDrops().add(item);
                    }
                }
            }
        }
        if (levels) {
            event.setKeepLevel(true);
            event.setDroppedExp(0);
        }
        if (by != null) {
            this.killers.put(uuid, by);
        }
        this.died(victim, session, by);
        this.respawn.put(uuid, session.back);
    }

    /** Вещи погибшего, пока он не возродился. / A dead player's items until he respawns. */
    private record Kept(ItemStack[] items, int level, float exp) {
    }

    private final Map<UUID, Kept> kept = new ConcurrentHashMap<>();
    /** Дуэль, где вещи остаются: другому плагину их не отдаём. / A duel where items stay: no other plugin gets them. */
    private final java.util.Set<UUID> must = ConcurrentHashMap.newKeySet();

    private static ItemStack[] copy(ItemStack[] items) {
        ItemStack[] out = new ItemStack[items.length];
        for (int i = 0; i < items.length; i++) {
            out[i] = items[i] == null ? null : items[i].clone();
        }
        return out;
    }

    /** Другой плагин передумал после нас: вещи выпали — возвращать их нельзя, а не выпали — пусть остаются. / Another plugin changed its mind after us: dropped — nothing to give back, not dropped — they stay. */
    @EventHandler(priority = EventPriority.MONITOR)
    public void onDeathDone(PlayerDeathEvent event) {
        UUID uuid = event.getEntity().getUniqueId();
        if (this.must.remove(uuid)) {
            event.setKeepInventory(true);
            event.getDrops().clear();
            return;
        }
        if (this.kept.containsKey(uuid) && !event.getKeepInventory()) {
            if (event.getDrops().isEmpty()) {
                event.setKeepInventory(true);
            } else {
                this.kept.remove(uuid);
            }
        }
    }

    /**
     * Сервер (бывает на гибридах с модами) не послушал «вещи остаются» и отдал пустой инвентарь — возвращаем то, что было.
     * The server (it happens on hybrids with mods) ignored "keep the items" and gave an empty inventory — what was there comes back.
     */
    private void giveBack(Player player, Kept had) {
        MenuItems menu = this.plugin.extras().menuItems();
        org.bukkit.inventory.PlayerInventory inventory = player.getInventory();
        ItemStack[] now = inventory.getContents();
        boolean any = false;
        for (int i = 0; i < had.items().length; i++) {
            ItemStack item = had.items()[i];
            if (item == null || item.getType().isAir() || menu.ours(item)) {
                had.items()[i] = null;
                continue;
            }
            any = true;
            for (ItemStack one : now) {
                if (one != null && one.isSimilar(item)) {
                    return; // вещи на месте / the items are there
                }
            }
        }
        if (any) {
            for (int i = 0; i < had.items().length; i++) {
                ItemStack item = had.items()[i];
                if (item == null) {
                    continue;
                }
                ItemStack there = i < now.length ? inventory.getItem(i) : item;
                if (there == null || there.getType().isAir()) {
                    inventory.setItem(i, item);
                } else {
                    inventory.addItem(item).values().forEach(rest -> player.getWorld().dropItemNaturally(player.getLocation(), rest));
                }
            }
            this.plugin.getLogger().info("Arena: the server didn't keep " + player.getName() + "'s items after a death, they were given back.");
        }
        if (had.level() > 0 && player.getLevel() == 0) {
            player.setLevel(had.level());
            player.setExp(had.exp());
        }
    }

    /** Смерть или побег: счёт, награда, дуэль. / A death or an escape: the score, the prize, the duel. */
    private void died(Player victim, Session session, UUID by) {
        session.deaths++;
        session.streak = 0;
        Player killer = by == null ? null : Bukkit.getPlayer(by);
        Session his = by == null ? null : this.sessions.get(by);
        boolean duel = by != null && this.plugin.extras().duels().pair(by, victim.getUniqueId());
        this.plugin.extras().duels().died(victim, by);
        this.finish(victim);
        if (killer == null || his == null) {
            return;
        }
        his.kills++;
        his.streak++;
        this.plugin.extras().combat().calm(by, victim.getUniqueId());
        if (his.arena.cfg.getBoolean("heal-on-kill", false)) {
            killer.setHealth(MapEvent.health(killer));
            killer.setFoodLevel(20);
        }
        this.kill(killer, victim, his, duel);
    }

    private final Map<String, Integer> sameToday = new ConcurrentHashMap<>();
    private volatile String sameDay = "";

    /** Сколько раз он уже убил этого игрока сегодня. / How many times he has killed this player today. */
    private int sameVictim(UUID by, UUID who) {
        if (!today().equals(this.sameDay)) {
            this.sameDay = today();
            this.sameToday.clear();
        }
        return this.sameToday.merge(by + "|" + who, 1, Integer::sum) - 1;
    }

    /** Убийство в оба топа и награда: за одну и ту же жертву — не больше раз в день. / A kill for both tops and the prize: the same victim counts only so many times a day. */
    private void kill(Player killer, Player victim, Session his, boolean duel) {
        UUID by = killer.getUniqueId();
        UUID who = victim.getUniqueId();
        Arena arena = his.arena;
        String group = this.group(arena);
        boolean near = killer.getAddress() != null && victim.getAddress() != null && killer.getAddress().getAddress() != null && killer.getAddress().getAddress().equals(victim.getAddress().getAddress());
        int streak = his.streak;
        if (streak > 0 && streak % 5 == 0) {
            this.sayMap(group, "ar-streak", "%player%", killer.getName(), "%count%", String.valueOf(streak));
        }
        this.plugin.tasks().async(() -> {
            boolean alts = this.config.getBoolean("count-same-ip", false);
            if (!alts && (near || this.plugin.extras().altGuard().sameIp(by, who))) {
                this.tell(by, "ar-same-ip");
                return;
            }
            int before = this.sameVictim(by, who);
            int limit = this.config.getInt("same-victim-per-day", 10);
            if (limit > 0 && before >= limit) {
                this.tell(by, "ar-same-victim", "%player%", victim.getName(), "%limit%", String.valueOf(limit));
                return;
            }
            ActivityTops tops = this.plugin.extras().activityTops();
            tops.add(duel ? "duels" : KIND, group, by, 1); // дуэли — свой счёт / duels have their own count
            this.places.remove(group); // место в табло — сразу / the place on the sidebar — at once
            if (tops.enabled() && tops.counts(group)) {
                tops.add("kills", group, by, 1); // и в общий топ убийств / and to the common top of kills
            }
            this.plugin.extras().quests().progress(by, "arena-kill", arena.id, 1);
            BigDecimal reward = this.reward(arena);
            if (reward.signum() > 0) {
                Currency currency = this.rewardCurrency(arena);
                if (this.accounts().deposit(by, currency, currency.storageGroup(group), reward, TxType.ARENA_KILL, "arena", null, "arena " + arena.id + " " + victim.getName()).success()) {
                    his.earned = his.earned.add(reward);
                    this.tell(by, "ar-paid", "%amount%", currency.format(reward), "%player%", victim.getName());
                }
            }
            List<String> commands = arena.cfg.getStringList("reward.commands");
            if (!commands.isEmpty() || !arena.cfg.getStringList("reward.items").isEmpty()) {
                new Prize(BigDecimal.ZERO, "", arena.cfg.getStringList("reward.items"), commands, "").give(this.plugin, by, killer.getName(), group, TxType.ARENA_KILL, "arena " + arena.id);
            }
        });
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onRespawn(PlayerRespawnEvent event) {
        Kept had = this.kept.remove(event.getPlayer().getUniqueId());
        if (had != null) {
            Player player = event.getPlayer();
            this.plugin.tasks().playerLater(player, () -> {
                Player now = Bukkit.getPlayer(player.getUniqueId()); // на гибридах после возрождения это другой объект / on hybrids it is another object after a respawn
                this.giveBack(now == null ? player : now, had);
            }, 5L);
        }
        Location back = this.respawn.remove(event.getPlayer().getUniqueId());
        if (back != null && back.getWorld() != null) {
            event.setRespawnLocation(back);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        this.moving.remove(uuid);
        Session session = this.sessions.get(uuid);
        if (session == null) {
            return;
        }
        boolean escape = this.plugin.extras().combat().escaping(player);
        boolean duel = this.plugin.extras().duels().busy(uuid) && !this.plugin.extras().duels().testing(uuid);
        String back = Spot.write(session.back);
        if (escape || duel && this.plugin.isEnabled() && !this.plugin.extras().combat().wasKicked(uuid)) {
            String mode = this.plugin.extras().duels().mode(uuid);
            this.plugin.extras().duels().kits().giveBack(player); // кит — серверу, своё — с собой / the kit goes to the server, own things stay with him
            if (mode == null ? !session.arena.cfg.getBoolean("keep-items", false) : mode.equals("all")) {
                Location at = player.getLocation();
                for (ItemStack item : player.getInventory().getContents()) {
                    if (item != null && item.getType() != Material.AIR) {
                        at.getWorld().dropItemNaturally(at, item);
                    }
                }
                player.getInventory().clear();
            }
            UUID by = this.plugin.extras().combat().killer(player);
            UUID rival = by != null ? by : this.plugin.extras().duels().rival(uuid);
            Player winner = rival == null ? null : Bukkit.getPlayer(rival);
            this.sayMap(this.group(session.arena), "cb-escaped", "%player%", player.getName(), "%killer%", winner == null ? "-" : winner.getName());
            this.died(player, session, by);
        } else {
            this.plugin.extras().duels().cancelled(uuid);
            this.finish(player);
        }
        this.plugin.tasks().async(() -> this.data(uuid, "arena_back", back)); // зайдёт снова — вернётся туда, откуда пришёл / comes again — returns to where he came from
    }

    @Override
    public void join(Player player) {
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            String raw = this.data(uuid, "arena_back");
            Location back = raw == null || raw.isBlank() ? null : Spot.read(raw);
            if (raw != null && !raw.isBlank()) {
                this.data(uuid, "arena_back", null);
            }
            this.plugin.tasks().playerLater(player, () -> {
                Arena arena = this.at(player.getLocation());
                if (arena != null && !this.sessions.containsKey(uuid) && player.getGameMode() != GameMode.CREATIVE && !player.hasPermission(PASS)) {
                    this.moving.add(uuid);
                    this.go(player, back != null ? back : this.outside(arena));
                    this.plugin.tasks().playerLater(player, () -> this.moving.remove(uuid), 10L);
                }
            }, 20L);
        });
    }

    // ------------------------------------------------------------------ WorldGuard

    static String region(Arena arena) {
        return ("ib-arena-" + arena.id).replaceAll("[^A-Za-z0-9_,'+/-]", "-").toLowerCase(Locale.ROOT);
    }

    private static String stamp(Arena arena) {
        return arena.world + "|" + arena.circle + "|" + arena.x + "|" + arena.z + "|" + arena.x2 + "|" + arena.z2 + "|" + arena.radius + "|" + arena.minY + "|" + arena.maxY + "|" + arena.cfg.getInt("priority", 15) + "|" + (arena.duel || arena.allows("pearl")) + (arena.dome > 0 ? "|" + arena.dome : "");
    }

    /** Регионы под арены: нет — создать, арена изменилась — переделать, арены нет — убрать. / Regions for arenas: none — create, changed — remake, gone — remove. */
    private void regions() {
        if (!WorldGuardBridge.available()) {
            return;
        }
        Map<String, Arena> all = this.arenas;
        // свой список у каждого сервера сети / every network server has its own list
        Map<String, String> known = new java.util.LinkedHashMap<>();
        try {
            for (String line : this.regionFile().isFile() ? Files.readAllLines(this.regionFile().toPath(), StandardCharsets.UTF_8) : List.<String>of()) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    known.put(parts[0], parts[1]);
                }
            }
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning("arenas: " + exception.getMessage());
        }
        this.sync(all, known);
    }

    private File regionFile() {
        return new File(this.data(), "arena-regions.txt");
    }

    private void sync(Map<String, Arena> all, Map<String, String> known) {
        Map<String, String> next = new java.util.LinkedHashMap<>();
        known.forEach((id, stamp) -> {
            Arena arena = all.get(id);
            World world = Bukkit.getWorld(stamp.split("\\|")[0]);
            if ((arena == null || !stamp.equals(stamp(arena))) && world != null) {
                WorldGuardBridge.remove(world, ("ib-arena-" + id).toLowerCase(Locale.ROOT));
            }
        });
        for (Arena arena : all.values()) {
            World world = Bukkit.getWorld(arena.world);
            if (world == null) {
                if (known.containsKey(arena.id)) {
                    next.put(arena.id, known.get(arena.id));
                }
                continue;
            }
            String stamp = stamp(arena);
            if (!stamp.equals(known.get(arena.id)) || !WorldGuardBridge.exists(world, region(arena))) {
                this.region(arena, world);
            }
            next.put(arena.id, stamp);
        }
        if (!next.equals(known)) {
            StringBuilder text = new StringBuilder();
            next.forEach((id, stamp) -> text.append(id).append('=').append(stamp).append('\n'));
            DataFile.save(this.plugin, this.regionFile(), text.toString());
        }
    }

    private void region(Arena arena, World world) {
        Map<String, String> flags = new java.util.LinkedHashMap<>();
        flags.put("pvp", "allow");
        flags.put("block-break", "deny");
        flags.put("block-place", "deny");
        flags.put("tnt", "deny");
        flags.put("creeper-explosion", "deny");
        flags.put("invincible", "deny");
        flags.put("use", "allow");
        flags.put("enderpearl", arena.duel || arena.allows("pearl") ? "allow" : "deny"); // в дуэли решает сам плагин: в ките жемчуг можно / in a duel the plugin decides itself: a kit may have pearls
        int priority = arena.cfg.getInt("priority", 15);
        boolean done;
        if (arena.circle) {
            List<int[]> points = new ArrayList<>();
            int count = Math.max(16, Math.min(64, (int) arena.radius * 2));
            for (int i = 0; i < count; i++) {
                double angle = Math.PI * 2 * i / count;
                int[] point = {(int) Math.floor(arena.x + Math.cos(angle) * (arena.radius + 1)), (int) Math.floor(arena.z + Math.sin(angle) * (arena.radius + 1))};
                if (points.isEmpty() || points.get(points.size() - 1)[0] != point[0] || points.get(points.size() - 1)[1] != point[1]) {
                    points.add(point);
                }
            }
            done = WorldGuardBridge.polygon(world, region(arena), points, arena.minY - 1, arena.maxY + 2 + arena.dome, priority, flags);
        } else {
            done = WorldGuardBridge.create(world, region(arena), new int[] {(int) Math.min(arena.x, arena.x2), arena.minY - 1, (int) Math.min(arena.z, arena.z2)},
                    new int[] {(int) Math.max(arena.x, arena.x2), arena.maxY + 2 + arena.dome, (int) Math.max(arena.z, arena.z2)}, null, priority, flags);
        }
        if (done) {
            this.plugin.getLogger().info("arena " + arena.id + ": WorldGuard region " + region(arena) + ", priority " + priority);
        }
    }

    // ------------------------------------------------------------------ the border and the fence

    /** Точки границы на одной высоте. / The border's points at one height. */
    static List<int[]> border(Arena arena) {
        java.util.Set<Long> seen = new java.util.HashSet<>();
        List<int[]> out = new ArrayList<>();
        int x1 = (int) Math.floor(arena.circle ? arena.x - arena.radius - 2 : Math.min(arena.x, arena.x2) - 1);
        int x2 = (int) Math.ceil(arena.circle ? arena.x + arena.radius + 2 : Math.max(arena.x, arena.x2) + 1);
        int z1 = (int) Math.floor(arena.circle ? arena.z - arena.radius - 2 : Math.min(arena.z, arena.z2) - 1);
        int z2 = (int) Math.ceil(arena.circle ? arena.z + arena.radius + 2 : Math.max(arena.z, arena.z2) + 1);
        for (int px = x1; px <= x2; px++) {
            for (int pz = z1; pz <= z2; pz++) {
                if (arena.flat(px + 0.5, pz + 0.5, 0)) {
                    continue;
                }
                boolean edge = arena.flat(px + 1.5, pz + 0.5, 0) || arena.flat(px - 0.5, pz + 0.5, 0) || arena.flat(px + 0.5, pz + 1.5, 0) || arena.flat(px + 0.5, pz - 0.5, 0);
                if (edge && seen.add(((long) px << 32) ^ (pz & 0xffffffffL))) {
                    out.add(new int[] {px, pz});
                }
            }
        }
        return out;
    }

    /** Показать границу частицами на 15 секунд. / Show the border with particles for 15 seconds. */
    void show(Player player, Arena arena) {
        List<int[]> points = border(arena);
        List<int[]> top = new ArrayList<>();
        for (int[] cell : roof(arena, arena.maxY + 1, 4000)) {
            if (Math.floorMod(cell[0], 4) == 0 && Math.floorMod(cell[2], 2) == 0 || Math.floorMod(cell[2], 4) == 0 && Math.floorMod(cell[0], 2) == 0) {
                top.add(cell);
            }
        }
        this.show(player, arena, points, top, 15);
    }

    private void show(Player player, Arena arena, List<int[]> points, List<int[]> top, int left) {
        if (left <= 0 || !player.isOnline() || !player.getWorld().getName().equalsIgnoreCase(arena.world)) {
            return;
        }
        double y = player.getLocation().getY();
        Particle.DustOptions red = new Particle.DustOptions(arena.duel ? Color.AQUA : Color.RED, 1.6f);
        for (int[] point : points) {
            if (Math.hypot(point[0] - player.getLocation().getX(), point[1] - player.getLocation().getZ()) < 60) {
                for (double up = 0.2; up <= 2.2; up += 1) {
                    try {
                        player.spawnParticle(Particle.DUST, point[0] + 0.5, y + up, point[1] + 0.5, 1, 0, 0, 0, 0, red);
                    } catch (RuntimeException exception) {
                        return;
                    }
                }
            }
        }
        for (int[] cell : top) { // сетка крыши / the grid of the roof
            if (Math.hypot(cell[0] - player.getLocation().getX(), cell[2] - player.getLocation().getZ()) < 60) {
                try {
                    player.spawnParticle(Particle.DUST, cell[0] + 0.5, cell[1] + 0.5, cell[2] + 0.5, 1, 0, 0, 0, 0, red);
                } catch (RuntimeException exception) {
                    return;
                }
            }
        }
        this.plugin.tasks().playerLater(player, () -> this.show(player, arena, points, top, left - 1), 20L);
    }

    /** Крыша: ровная на высоте стен или купол, который от стен поднимается к середине. Без щелей. / The roof: flat at the height of the walls, or a dome that rises from the walls to the middle. No gaps. */
    static List<int[]> roof(Arena arena, int base, int limit) {
        List<int[]> out = new ArrayList<>();
        int x1 = (int) Math.floor(arena.circle ? arena.x - arena.radius - 1 : Math.min(arena.x, arena.x2));
        int x2 = (int) Math.ceil(arena.circle ? arena.x + arena.radius + 1 : Math.max(arena.x, arena.x2));
        int z1 = (int) Math.floor(arena.circle ? arena.z - arena.radius - 1 : Math.min(arena.z, arena.z2));
        int z2 = (int) Math.ceil(arena.circle ? arena.z + arena.radius + 1 : Math.max(arena.z, arena.z2));
        for (int px = x1; px <= x2; px++) {
            for (int pz = z1; pz <= z2; pz++) {
                if (!arena.flat(px + 0.5, pz + 0.5, 0)) {
                    continue;
                }
                int top = Math.min(limit, base + arena.rise(px + 0.5, pz + 0.5));
                int low = top;
                for (int[] side : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                    double nx = px + side[0] + 0.5;
                    double nz = pz + side[1] + 0.5;
                    // сосед ниже — закрыть ступеньку сверху донизу / the neighbour is lower — close the step from top to bottom
                    low = Math.min(low, Math.min(limit, base + (arena.flat(nx, nz, 0) ? arena.rise(nx, nz) : 0)) + 1);
                }
                for (int y = Math.min(low, top); y <= top; y++) {
                    out.add(new int[] {px, y, pz});
                }
            }
        }
        return out;
    }

    private final java.util.Set<String> building = ConcurrentHashMap.newKeySet();
    /** Под какой размер стоит ограда. / The size a fence stands for. */
    private final Map<String, String> fencedAs = new ConcurrentHashMap<>();
    private final Map<String, Long> reshapeAt = new ConcurrentHashMap<>();

    /** Огороженную арену изменили (крыша, высота, размер) — ограда сама перестроится через несколько секунд после последнего клика. / A fenced arena was changed (the roof, the height, the size) — the fence is rebuilt by itself a few seconds after the last click. */
    private void reshape(Map<String, Arena> all) {
        for (Arena arena : all.values()) {
            if (!this.fenced(arena)) {
                continue;
            }
            String shape = arena.shape();
            if (shape.equals(this.fencedAs.computeIfAbsent(arena.id, id -> shape))) {
                this.reshapeAt.remove(arena.id);
                continue;
            }
            long at = System.nanoTime();
            this.reshapeAt.put(arena.id, at);
            this.plugin.tasks().globalLater(() -> {
                Arena now = this.arenas.get(arena.id);
                if (now == null || !this.fenced(now) || !this.reshapeAt.remove(arena.id, at)) {
                    return;
                }
                this.unfence(null, this.fenceFile(now), () -> {
                    Arena last = this.arenas.get(arena.id);
                    if (last != null) {
                        this.fence(Bukkit.getConsoleSender(), last);
                    }
                });
            }, 80L);
        }
    }

    private File data() {
        return this.plugin.file("events-data.yml").getParentFile();
    }

    /** Арену удалили — ограда уходит вместе с ней. / The arena is deleted — the fence goes with it. */
    private void lostFences() {
        File[] files = this.data().listFiles((dir, name) -> name.startsWith("arena-fence-") && name.endsWith(".txt"));
        for (File file : files == null ? new File[0] : files) {
            if (!this.arenas.containsKey(file.getName().substring(12, file.getName().length() - 4))) {
                this.unfence(Bukkit.getConsoleSender(), file);
            }
        }
    }

    private File fenceFile(Arena arena) {
        return new File(this.data(), "arena-fence-" + arena.id + ".txt");
    }

    boolean fenced(Arena arena) {
        return this.fenceFile(arena).isFile();
    }

    /** Невидимые блоки по границе и сверху, только туда, где воздух; что поставлено — записано, чтобы убрать только своё. / Invisible blocks along the border and on top, only into air; what is placed is written down, so that only our own is removed. */
    void fence(CommandSender player, Arena arena) {
        World world = Bukkit.getWorld(arena.world);
        if (world == null || this.fenced(arena)) {
            return;
        }
        List<int[]> cells = new ArrayList<>();
        int from = Math.max(world.getMinHeight(), arena.minY);
        int to = Math.min(world.getMaxHeight() - 1, arena.maxY + 1);
        for (int[] point : border(arena)) {
            for (int y = from; y <= to; y++) {
                cells.add(new int[] {point[0], y, point[1]});
            }
        }
        cells.addAll(roof(arena, to, world.getMaxHeight() - 1));
        if (!this.building.add(arena.id)) {
            return;
        }
        this.send(player, "ar-fence-start", "%count%", String.valueOf(cells.size()));
        this.build(player, arena, world, cells, 0, new StringBuilder(), new int[1]);
    }

    private void build(CommandSender player, Arena arena, World world, List<int[]> cells, int at, StringBuilder done, int[] count) {
        int end = Math.min(cells.size(), at + 800);
        for (int i = at; i < end; i++) {
            int[] cell = cells.get(i);
            Block block = world.getBlockAt(cell[0], cell[1], cell[2]);
            if (block.getType().isAir()) {
                block.setType(Material.BARRIER, false);
                done.append(cell[0]).append(' ').append(cell[1]).append(' ').append(cell[2]).append('\n');
                count[0]++;
            }
        }
        if (end < cells.size()) {
            this.plugin.tasks().globalLater(() -> this.build(player, arena, world, cells, end, done, count), 1L);
            return;
        }
        try {
            File file = this.fenceFile(arena);
            file.getParentFile().mkdirs();
            Files.writeString(file.toPath(), arena.world + "\n" + done, StandardCharsets.UTF_8);
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning("arena fence: " + exception.getMessage());
        }
        this.building.remove(arena.id);
        this.fencedAs.put(arena.id, arena.shape());
        Arena now = this.arenas.get(arena.id);
        if (now != null && !now.shape().equals(arena.shape())) {
            this.reshape(this.arenas); // пока ставили, арену изменили / the arena was changed while the fence was being built
        }
        this.send(player, "ar-fence-done", "%count%", String.valueOf(count[0]));
    }

    void unfence(CommandSender sender, Arena arena) {
        this.unfence(sender, this.fenceFile(arena));
    }

    /** Убрать только свои блоки. / Remove only our own blocks. */
    void unfence(CommandSender sender, File file) {
        this.unfence(sender, file, null);
    }

    private void unfence(CommandSender sender, File file, Runnable then) {
        if (!file.isFile()) {
            return;
        }
        try {
            List<String> lines = Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
            World world = lines.isEmpty() ? null : Bukkit.getWorld(lines.get(0));
            if (world == null) {
                return;
            }
            Files.delete(file.toPath());
            this.clear(sender, world, lines, 1, 0, then);
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning("arena fence: " + exception.getMessage());
        }
    }

    private void clear(CommandSender sender, World world, List<String> lines, int at, int count, Runnable then) {
        int end = Math.min(lines.size(), at + 1200);
        int removed = count;
        for (int i = at; i < end; i++) {
            String[] parts = lines.get(i).split(" ");
            if (parts.length == 3) {
                Block block = world.getBlockAt(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
                if (block.getType() == Material.BARRIER) {
                    block.setType(Material.AIR, false);
                    removed++;
                }
            }
        }
        int total = removed;
        if (end < lines.size()) {
            this.plugin.tasks().globalLater(() -> this.clear(sender, world, lines, end, total, then), 1L);
        } else {
            if (sender != null) {
                this.send(sender, "ar-fence-off", "%count%", String.valueOf(total));
            }
            if (then != null) {
                then.run();
            }
        }
    }

    // ------------------------------------------------------------------ command and placeholders

    @Override
    public List<BaseCommand> commands() {
        List<BaseCommand> all = new ArrayList<>(List.of(this.command(this.commandName("arena"), this.commandAliases(List.of()), false)));
        if (this.plugin.extras().combat().ownName() && all.stream().noneMatch(one -> one.getName().equals("pvp") || one.getAliases().contains("pvp"))) {
            all.add(this.command("pvp", List.of(), true)); // 1.6.2: /pvp — то же, что /arena / the same as /arena
        }
        return all;
    }

    /** pvp — это /pvp: on и off, и всё, пока арен нет, — режим боя, как раньше. / pvp — it is /pvp: on and off, and everything while there are no arenas, is the combat mode as before. */
    private BaseCommand command(String name, List<String> aliases, boolean pvp) {
        return new BaseCommand(this.plugin, name, aliases, pvp ? null : "ibeconomy.arena") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                Combat combat = this.plugin.extras().combat();
                if (pvp && combat.enabled() && (args.length > 0 && (args[0].equalsIgnoreCase("on") || args[0].equalsIgnoreCase("off")) || Arenas.this.arenaMaps().isEmpty())) {
                    if (player.hasPermission("ibeconomy.pvp")) {
                        combat.command(player, args);
                    } else {
                        this.send(player, "no-permission");
                    }
                } else if (pvp && !player.hasPermission("ibeconomy.arena")) {
                    this.send(player, "no-permission");
                } else if (args.length > 0 && args[0].equalsIgnoreCase("leave")) {
                    Arenas.this.leave(player);
                } else if (args.length > 0 && args[0].equalsIgnoreCase("top")) {
                    this.plugin.extras().topsMenu().open(player, KIND, args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : null, null);
                } else if (args.length > 0 && Arenas.this.arena(args[0]) != null && !Arenas.this.arena(args[0]).duel) {
                    Arenas.this.enter(player, Arenas.this.arena(args[0]));
                } else {
                    Arenas.this.openWindow(player, null);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 2 && args[0].equalsIgnoreCase("top")) {
                    return ActivityTops.PERIODS;
                }
                List<String> all = new ArrayList<>(List.of("leave", "top"));
                Arenas.this.arenas.values().stream().filter(arena -> !arena.duel).forEach(arena -> all.add(arena.id));
                return args.length == 1 ? all : List.of();
            }
        };
    }

    /**
     * arena — id или пусто; arena_name, arena_fighters, arena_kills, arena_deaths, arena_streak, arena_earned, arena_combat, arena_place, arena_leader — этот заход;
     * arenakills_day и topарена — в ActivityTops. / arena — the id or empty; the rest is about this visit; arenakills_day and toparena are in ActivityTops.
     */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !params.equals("arena") && !params.startsWith("arena_")) {
            return null;
        }
        if (params.startsWith("arena_fighters_")) {
            Arena arena = this.arena(params.substring(15));
            return arena == null ? "0" : String.valueOf(this.fighters(arena));
        }
        Session session = this.sessions.get(player.getUniqueId());
        Player online = player.getPlayer();
        if (session == null || online == null) {
            return params.equals("arena_fighters") ? String.valueOf(this.sessions.size()) : "";
        }
        return params.equals("arena") ? session.arena.id : Text.color(this.value(online, session, params.substring(6)));
    }

    void shutdown() {
        for (Map.Entry<UUID, Session> entry : this.sessions.entrySet()) {
            Player player = Bukkit.getPlayer(entry.getKey());
            if (player != null && entry.getValue().board != null) {
                entry.getValue().board.close(player);
            }
        }
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
    }

}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityPortalEvent;
import org.bukkit.event.entity.EntityTransformEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.6.0: босс (events/boss.yml): выходит только на PvP-аренах, на любой карте: на одной, на нескольких или на всех сразу; награда делится по нанесённому урону. Блоки не ломает.
 * 1.6.0: a boss (events/boss.yml): comes out only in PvP arenas, on any map: in one, in several or in all at once; the prize is shared by the damage dealt. Breaks no blocks.
 */
public final class Boss extends MapEvent implements ArenaEvent {
    static final String FILE = "boss.yml";
    static final List<String> ABILITIES = List.of("lightning", "shockwave", "pull", "fire", "poison", "minions", "rage", "leap", "dash", "freeze", "blind", "heal", "shield", "fireballs", "blink");
    /** 1.6.2: уровни, от слабого к сильному, и цвет их полосы. / The tiers, from the weakest to the strongest, and the colour of their bar. */
    static final List<String> TIERS = List.of("common", "rare", "epic", "legendary", "mythic");
    private static final Map<String, String> TIER_BARS = Map.of("common", "WHITE", "rare", "BLUE", "epic", "PURPLE", "legendary", "YELLOW", "mythic", "RED");
    static final List<String> MOBS = List.of("ZOMBIE", "HUSK", "SKELETON", "STRAY", "WITHER_SKELETON", "PIGLIN_BRUTE", "VINDICATOR", "IRON_GOLEM", "RAVAGER", "BLAZE", "SPIDER", "ZOGLIN", "WARDEN");
    /** Что в руке, только вид: AIR — как у обычного моба. / What is in the hand, looks only: AIR — as the usual mob has. */
    static final List<String> WEAPONS = List.of("AIR", "WOODEN_SWORD", "IRON_SWORD", "DIAMOND_SWORD", "NETHERITE_SWORD", "IRON_AXE", "DIAMOND_AXE", "NETHERITE_AXE", "MACE", "TRIDENT", "STICK", "BONE");
    /** Больше ванильная сущность не держит: остальное считает плагин. / A vanilla entity can't hold more: the plugin counts the rest. */
    private static final double MOST = 1000;

    private static final class Fight {
        final String group;
        final String id;
        final ConfigurationSection cfg;
        final Location home;
        /** После /ibe reload это новый объект той же арены. / After /ibe reload it is a new object of the same arena. */
        volatile Arenas.Arena arena;
        int[][] chunks = new int[0][];
        int missing;
        long walkAt;
        final double max;
        final long started = System.currentTimeMillis();
        final long ends;
        final Map<UUID, Double> damage = new ConcurrentHashMap<>();
        final Map<UUID, String> names = new ConcurrentHashMap<>();
        final Map<UUID, BossBar> bars = new ConcurrentHashMap<>();
        volatile boolean casting;
        final List<Entity> minions = java.util.Collections.synchronizedList(new ArrayList<>());
        com.igrobar.ibeconomy.platform.Tasks.Handle timer;
        volatile LivingEntity entity;
        volatile double left;
        /** Здоровье моба, какое видели в прошлый раз. / The mob's health as seen last time. */
        double seen;
        /** Полное здоровье моба в игре: не больше MOST, а у босса может быть и больше. / The mob's full health in the game: at most MOST, the boss may have more. */
        double full = 20;
        /** Удары, ещё не разделённые на урон. / Hits not yet turned into damage. */
        final Map<UUID, Double> hits = new java.util.LinkedHashMap<>();
        long nextTrick;
        boolean rage;
        /** Щит: до этого времени урон по боссу меньше. / The shield: until then the boss takes less damage. */
        volatile long shield;
        boolean over;
        /** Имя над головой: сменили язык или имя — обновится. / The name above the head: a changed language or name refreshes it. */
        String shown;
        /** Имя крупно и выше головы: у большого моба обычное закрывает лицо. / The name, bigger and above the head: a big mob's own one is hidden by the face. */
        org.bukkit.entity.TextDisplay label;
        boolean plain;
        long called;

        Fight(String group, String id, ConfigurationSection cfg, Location home, Arenas.Arena arena, double max, long ends) {
            this.group = group;
            this.id = id;
            this.cfg = cfg;
            this.home = home;
            this.arena = arena;
            this.max = max;
            this.left = max;
            this.ends = ends;
        }

        double held() {
            return Math.min(MOST, this.max);
        }

        List<UUID> order() {
            List<UUID> all = new ArrayList<>(this.damage.keySet());
            all.sort(java.util.Comparator.comparingDouble((UUID uuid) -> this.damage.getOrDefault(uuid, 0D)).reversed());
            return all;
        }
    }

    private final Map<String, Fight> fights = new ConcurrentHashMap<>();

    public Boss(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "boss";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    String kind() {
        return "boss";
    }

    @Override
    boolean live(String group) {
        return !this.on(group).isEmpty();
    }

    // ------------------------------------------------------------------ arenas

    /** Все включённые PvP-арены, на любой карте. / All the PvP arenas that are on, on any map. */
    @Override
    public List<Arenas.Arena> all() {
        Arenas arenas = this.plugin.extras().arenas();
        return arenas.all().values().stream().filter(arena -> !arena.duel && arenas.open(arena)).toList();
    }

    /** Арены, отмеченные для босса: all — все. Ни одной — нигде. / The arenas marked for the boss: all — every one. None — nowhere. */
    List<Arenas.Arena> marked() {
        List<String> chosen = this.list("arenas");
        boolean every = chosen.stream().anyMatch(EVERY::equalsIgnoreCase);
        return this.enabled ? this.all().stream().filter(arena -> every || chosen.stream().anyMatch(arena.id::equalsIgnoreCase)).toList() : List.of();
    }

    /** Карта босса — та, где стоит его арена; список maps ему не нужен. / The boss's map is the one its arena stands on; it needs no maps list. */
    @Override
    boolean works(String group) {
        return this.enabled && group != null && (this.live(group) || this.marked().stream().anyMatch(arena -> group.equalsIgnoreCase(this.plugin.extras().arenas().group(arena))));
    }

    /** Идущие бои карты, старые первыми. / The map's fights, the oldest first. */
    private List<Fight> on(String group) {
        return this.fights.values().stream().filter(fight -> fight.group.equalsIgnoreCase(group)).sorted(java.util.Comparator.comparingLong((Fight fight) -> fight.started).thenComparing(fight -> fight.arena.id)).toList();
    }

    /** Бой игрока: на его арене, иначе первый на карте. / The player's fight: in his arena, else the first one on the map. */
    private Fight of(OfflinePlayer player) {
        Arenas.Session session = this.plugin.extras().arenas().session(player.getUniqueId());
        Fight mine = session == null ? null : this.fights.get(session.arena.id);
        return mine != null ? mine : this.on(this.group(player.getUniqueId())).stream().findFirst().orElse(null);
    }

    /** Босс сейчас на этой арене. / The boss is in this arena now. */
    @Override
    public boolean inArena(String arena) {
        return this.fights.containsKey(arena);
    }

    /** Пока босс жив, игроки на арене друг друга не бьют. / While the boss is alive, players in the arena can't hit each other. */
    boolean noPvp(String arena) {
        return this.config.getBoolean("no-pvp", true) && this.inArena(arena);
    }

    /** Уровень и имя: «Мифический · Король визеров». / The tier and the name: "Mythic · Wither King". */
    private String name(Fight fight, CommandSender viewer) {
        String tier = tier(fight.cfg);
        return (tier.isEmpty() ? "" : this.text(viewer, "bo-tier-" + tier) + Text.color(" &7· ")) + this.bare(fight, viewer);
    }

    private String bare(Fight fight, CommandSender viewer) {
        return named(this.plugin.extras().shop().localize(fight.cfg.getString("name", fight.id), viewer), fight.cfg);
    }

    /** Свой цвет имени, если выбран. / The name's own colour, when chosen. */
    private static String named(String name, ConfigurationSection cfg) {
        String color = cfg.getString("color", "");
        return color.startsWith("&") ? Text.color(color) + Text.strip(Text.color(name)) : Text.color(name);
    }

    private static String tier(ConfigurationSection cfg) {
        String tier = lower(cfg.getString("tier", ""));
        return TIERS.contains(tier) ? tier : "";
    }

    private String where(Fight fight, CommandSender viewer) {
        return this.plugin.extras().arenas().name(fight.arena, viewer);
    }

    @Override
    List<String[]> best(String group, int size) {
        Fight fight = this.on(group).stream().findFirst().orElse(null);
        return fight == null ? List.of() : fight.order().stream().limit(size).map(uuid -> new String[] {fight.names.getOrDefault(uuid, "?"), whole(fight.damage.get(uuid))}).toList();
    }

    @Override
    String now(String group, CommandSender viewer) {
        List<Fight> here = this.on(group);
        return here.isEmpty() ? null : here.stream().map(fight -> this.line(fight, viewer)).collect(java.util.stream.Collectors.joining("\n"));
    }

    private String line(Fight fight, CommandSender viewer) {
        return this.text(viewer, "bo-now", "%name%", this.name(fight, viewer), "%where%", this.where(fight, viewer), "%health%", whole(fight.left), "%max%", whole(fight.max), "%time%", Airdrop.clock(fight.ends - System.currentTimeMillis()));
    }

    private static String whole(double value) {
        return String.valueOf((long) Math.ceil(Math.max(0, value)));
    }

    @Override
    public List<String> ids() {
        ConfigurationSection list = this.config.getConfigurationSection("list");
        return list == null ? List.of() : list.getKeys(false).stream().filter(id -> list.getBoolean(id + ".enabled", true)).toList();
    }

    // ------------------------------------------------------------------ coming out

    /** Расписание одно на все арены: босс приходит на все сразу или на одну из них. / One schedule for all the arenas: the boss comes to all at once or to one of them. */
    @Override
    long nextAt(String group) {
        return super.nextAt(EVERY);
    }

    @Override
    protected void later(String group, long millis) {
        super.later(EVERY, millis);
    }

    @Override
    public void minute() {
        List<Arenas.Arena> where = this.marked();
        if (!this.scheduled() || where.isEmpty() || !this.fights.isEmpty() || !this.searching.isEmpty() || System.currentTimeMillis() < this.nextAt(EVERY)) {
            return;
        }
        Arenas arenas = this.plugin.extras().arenas();
        List<Arenas.Arena> ours = where.stream().filter(arena -> this.runsMap(arenas.group(arena))).toList();
        if (ours.isEmpty()) {
            return;
        }
        int online = ours.stream().map(arenas::group).distinct().mapToInt(this::onlineOn).sum(); // 0 — выходит и на пустой сервер / 0 — comes out on an empty server too
        if (online < this.config.getInt("min-players", 0) || !open(this.list("days"), this.config.getString("from", "00:00"), this.config.getString("to", "23:59"), java.time.LocalDateTime.now())) {
            this.later(EVERY, 120_000L);
            return;
        }
        this.later(EVERY, this.interval());
        List<Arenas.Arena> chosen = lower(this.config.getString("start-on", EVERY)).equals("random") ? List.of(ours.get(ThreadLocalRandom.current().nextInt(ours.size()))) : ours;
        this.plugin.tasks().global(() -> chosen.forEach(arena -> this.start(arena, "", null)));
    }

    /** На всех отмеченных аренах карты. / In all the marked arenas of the map. */
    @Override
    void start(String group, String what, CommandSender by) {
        List<Arenas.Arena> here = this.marked().stream().filter(arena -> group.equalsIgnoreCase(this.plugin.extras().arenas().group(arena))).toList();
        if (here.isEmpty()) {
            this.say(by, "bo-no-arena");
        }
        here.forEach(arena -> this.start(arena, what, by));
    }

    /** Кто выходил на арене последним. / Who came out in the arena last. */
    private final Map<String, String> came = new ConcurrentHashMap<>();

    /**
     * Случайный босс по шансам: не тот, что был здесь в прошлый раз, и не тот, что сейчас на другой арене. Выбора не осталось — любой.
     * A random boss by chance: not the one who was here last time and not one who is in another arena now. Nobody left to choose from — any.
     */
    private String pick(String arena) {
        Map<String, Double> chances = new java.util.LinkedHashMap<>();
        for (String id : this.ids()) {
            double chance = this.config.getDouble("list." + id + ".chance", 10);
            if (chance > 0) {
                chances.put(id, chance);
            }
        }
        java.util.Set<String> busy = new java.util.HashSet<>();
        this.fights.values().forEach(fight -> busy.add(fight.id));
        this.searching.forEach(other -> busy.add(this.came.getOrDefault(other, "")));
        if (!busy.containsAll(chances.keySet())) {
            chances.keySet().removeAll(busy);
        }
        if (chances.size() > 1) {
            chances.remove(this.came.getOrDefault(arena, ""));
        }
        double left = ThreadLocalRandom.current().nextDouble() * chances.values().stream().mapToDouble(Double::doubleValue).sum();
        String last = null;
        for (Map.Entry<String, Double> one : chances.entrySet()) {
            last = one.getKey();
            left -= one.getValue();
            if (left < 0) {
                break;
            }
        }
        return last;
    }

    void start(Arenas.Arena arena, String what, CommandSender by) {
        ConfigurationSection list = this.config.getConfigurationSection("list");
        if (this.inArena(arena.id) || this.searching.contains(arena.id)) {
            return;
        }
        String id = what != null && !what.isBlank() && list != null && list.isConfigurationSection(what) ? what : this.pick(arena.id);
        if (id == null) {
            this.say(by, "bo-none");
            return;
        }
        if (!this.searching.add(arena.id)) {
            return;
        }
        this.came.put(arena.id, id);
        ConfigurationSection cfg = list.getConfigurationSection(id);
        this.plugin.extras().arenas().spot(arena, null, at -> this.begin(this.plugin.extras().arenas().group(arena), id, cfg, at, arena, by));
    }

    /** Кнопка редактора и команда: на выбранных аренах. / The editor's button and the command: in the chosen arenas. */
    @Override
    public void admin(CommandSender sender, List<Arenas.Arena> where, boolean start, String what) {
        if (!this.enabled) {
            this.send(sender, "feature-disabled");
            return;
        }
        if (where.isEmpty()) {
            this.send(sender, start ? "bo-no-arena" : "mx-not-live");
            return;
        }
        List<Arenas.Arena> fit = where.stream().filter(arena -> this.inArena(arena.id) != start).toList();
        if (fit.isEmpty()) {
            this.send(sender, start ? "mx-already" : "mx-not-live");
            return;
        }
        this.plugin.audit(sender.getName() + (start ? " started " : " stopped ") + "boss in " + String.join(", ", fit.stream().map(arena -> arena.id).toList()));
        this.plugin.tasks().global(() -> fit.forEach(arena -> {
            if (start) {
                this.start(arena, what, sender);
            } else {
                Fight fight = this.fights.get(arena.id);
                if (fight != null) {
                    this.stop(fight);
                }
            }
        }));
        this.send(sender, start ? "bo-started" : "bo-stopped", "%arenas%", Text.strip(String.join(", ", fit.stream().map(arena -> this.plugin.extras().arenas().name(arena, sender)).toList())));
    }

    /**
     * Чанки арены загружены, пока босс жив: он не исчезает, даже когда на сервере никого, и его видно снаружи.
     * The arena's chunks stay loaded while the boss is alive: it doesn't vanish even with nobody on the server, and it is seen from outside.
     */
    private void hold(Fight fight) {
        Arenas.Arena a = fight.arena;
        int x1 = (int) Math.floor(a.circle ? a.x - a.radius : Math.min(a.x, a.x2)) >> 4;
        int x2 = (int) Math.floor(a.circle ? a.x + a.radius : Math.max(a.x, a.x2)) >> 4;
        int z1 = (int) Math.floor(a.circle ? a.z - a.radius : Math.min(a.z, a.z2)) >> 4;
        int z2 = (int) Math.floor(a.circle ? a.z + a.radius : Math.max(a.z, a.z2)) >> 4;
        int hx = fight.home.getBlockX() >> 4;
        int hz = fight.home.getBlockZ() >> 4;
        List<int[]> all = new ArrayList<>();
        for (int x = Math.max(x1, hx - 6); x <= Math.min(x2, hx + 6); x++) { // очень большая арена — только вокруг босса / a huge arena — only around the boss
            for (int z = Math.max(z1, hz - 6); z <= Math.min(z2, hz + 6); z++) {
                all.add(new int[] {x, z});
            }
        }
        try {
            all.forEach(one -> fight.home.getWorld().addPluginChunkTicket(one[0], one[1], this.plugin));
            fight.chunks = all.toArray(int[][]::new);
        } catch (RuntimeException | LinkageError exception) {
            this.plugin.getLogger().fine("boss: " + exception.getMessage()); // ядро не умеет — босс вернётся, когда кто-то подойдёт / the server can't — the boss comes back when someone is near
        }
    }

    private void letGo(Fight fight) {
        for (int[] one : fight.chunks) {
            boolean needed = this.fights.values().stream().anyMatch(other -> other != fight && other.home.getWorld().equals(fight.home.getWorld()) && java.util.Arrays.stream(other.chunks).anyMatch(two -> two[0] == one[0] && two[1] == one[1]));
            if (!needed) {
                try {
                    fight.home.getWorld().removePluginChunkTicket(one[0], one[1], this.plugin);
                } catch (RuntimeException | LinkageError exception) {
                    // сервер останавливается / the server is stopping
                }
            }
        }
    }

    /** Врагов нет — гуляет по арене, а не стоит столбом (Paper и потомки). / No enemies — walks around the arena instead of standing still (Paper and its forks). */
    private void walk(Fight fight, Mob mob) {
        long now = System.currentTimeMillis();
        if (now < fight.walkAt) {
            return;
        }
        fight.walkAt = now + 4000L + ThreadLocalRandom.current().nextLong(4000L);
        Location at = mob.getLocation();
        Location to = at.clone().add(ThreadLocalRandom.current().nextDouble(-12, 12), 0, ThreadLocalRandom.current().nextDouble(-12, 12));
        if (!fight.arena.flat(to.getX(), to.getZ(), 2)) {
            to = fight.home.clone();
        }
        try {
            Object finder = Mob.class.getMethod("getPathfinder").invoke(mob);
            Class.forName("com.destroystokyo.paper.entity.Pathfinder").getMethod("moveTo", Location.class).invoke(finder, to);
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            fight.walkAt = Long.MAX_VALUE; // не Paper: ходит сам, как обычный моб / not Paper: walks by itself like a normal mob
        }
    }

    private void say(CommandSender by, String key) {
        if (by != null) {
            this.send(by, key);
        }
    }

    private void begin(String group, String id, ConfigurationSection cfg, Location at, Arenas.Arena arena, CommandSender by) {
        this.searching.remove(arena.id);
        if (at == null) {
            this.later(group, 300_000L);
            this.say(by, "mx-no-place");
            return;
        }
        Fight fight = new Fight(group, id, cfg, at, arena, Math.max(1, cfg.getDouble("health", 500)), System.currentTimeMillis() + Math.max(1, cfg.getLong("minutes", 10)) * 60_000L);
        if (this.fights.putIfAbsent(arena.id, fight) != null) {
            return;
        }
        this.hold(fight);
        if (!this.appear(fight)) {
            this.finish(fight);
            this.say(by, "bo-cant");
            return;
        }
        if (this.can(fight, "minions")) {
            this.minions(fight, at); // помощники выходят вместе с боссом / the helpers come out together with the boss
        }
        effect(at.clone().add(0, 1, 0), Particle.CLOUD, 60, 1);
        sound(at, "entity.wither.spawn", 3f);
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                this.send(online, "bo-came", "%name%", this.name(fight, online), "%where%", this.where(fight, online), "%time%", Look.time(this.plugin, online, fight.ends - System.currentTimeMillis()));
                online.sendTitle(this.name(fight, online), this.text(online, "bo-came-sub", "%where%", this.where(fight, online)), 10, 60, 10);
            }
        }
        fight.nextTrick = System.currentTimeMillis() + 8000L;
        fight.timer = this.plugin.tasks().globalTimer(() -> this.plugin.tasks().location(this.at(fight), () -> this.tick(fight)), 20L, 20L);
    }

    private Location at(Fight fight) {
        LivingEntity entity = fight.entity;
        return entity == null || !entity.isValid() ? fight.home : entity.getLocation();
    }

    private boolean appear(Fight fight) {
        ConfigurationSection cfg = fight.cfg;
        EntityType type = type(cfg.getString("mob"), EntityType.WITHER_SKELETON);
        World world = fight.home.getWorld();
        Entity spawned;
        try {
            spawned = world.spawn(fight.home, type.getEntityClass(), one -> {
                one.setPersistent(false);
                one.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, "boss:" + fight.arena.id);
                if (one instanceof LivingEntity living) {
                    living.setRemoveWhenFarAway(false);
                    fight.shown = this.name(fight, Bukkit.getConsoleSender());
                    living.setCustomName(fight.shown);
                    living.setCustomNameVisible(true);
                    living.setCanPickupItems(false);
                    living.setGlowing(cfg.getBoolean("glow", true));
                    if (living.getEquipment() != null) {
                        Material weapon = Menu.material(cfg.getString("weapon", ""), null);
                        if (weapon != null && weapon.isItem() && !weapon.isAir()) {
                            living.getEquipment().setItemInMainHand(new org.bukkit.inventory.ItemStack(weapon));
                        }
                        living.getEquipment().setHelmetDropChance(0);
                        living.getEquipment().setItemInMainHandDropChance(0);
                    }
                    if (living instanceof org.bukkit.entity.Ageable age) {
                        age.setAdult();
                    }
                    Attributes.set(living, "max_health", fight.held());
                    Attributes.set(living, "attack_damage", Math.max(0, cfg.getDouble("damage", 8)));
                    Attributes.set(living, "movement_speed", Math.max(0.05, Math.min(1, cfg.getDouble("speed", 0.28))));
                    Attributes.set(living, "scale", Math.max(0.3, Math.min(8, cfg.getDouble("size", 2))));
                    Attributes.set(living, "knockback_resistance", 0.8);
                    Attributes.set(living, "follow_range", 48);
                    Attributes.set(living, "armor", 0);
                }
            });
        } catch (RuntimeException exception) {
            this.plugin.getLogger().warning("boss.yml: " + cfg.getString("mob") + ": " + exception.getMessage());
            return false;
        }
        // isValid() сразу после появления на пустом сервере бывает false: чанк ещё просыпается / right after the spawn on an empty server isValid() may be false: the chunk is still waking up
        if (!(spawned instanceof LivingEntity living) || living.isDead() || world.getDifficulty() == org.bukkit.Difficulty.PEACEFUL && living instanceof org.bukkit.entity.Monster) {
            remove(spawned);
            return false; // мирная сложность мира / a peaceful world
        }
        fight.full = Math.max(health(living), living.getHealth());
        living.setHealth(Math.max(0.5, Math.min(fight.full, fight.left / fight.max * fight.full)));
        fight.seen = living.getHealth();
        fight.hits.clear();
        fight.entity = living;
        this.crown(fight, living);
        if (fight.rage) {
            this.fury(fight, living);
        }
        return true;
    }

    /**
     * Надпись едет на боссе пассажиром, поэтому не отстаёт, а обычное имя игра сама прячет. Не вышло — остаётся обычное имя.
     * The label rides the boss, so it never lags behind, and the game hides the usual name by itself. Failed — the usual name stays.
     */
    private void crown(Fight fight, LivingEntity boss) {
        remove(fight.label);
        fight.label = null;
        if (fight.plain) {
            return;
        }
        try {
            org.bukkit.entity.TextDisplay label = label(boss.getLocation(), fight.shown, this.key, "crown:" + fight.arena.id);
            fight.label = label;
            if (!boss.addPassenger(label)) {
                remove(label);
                fight.label = null;
                fight.plain = true;
                return;
            }
            double size = Math.max(0.3, Math.min(8, fight.cfg.getDouble("size", 2)));
            float scale = (float) Math.max(1, Math.min(4, size * 0.6));
            DisplayUtil.transform(label, (float) (0.3 + size * 0.2), 0, scale);
            this.plugin.tasks().locationLater(boss.getLocation(), () -> { // на разных версиях пассажир сидит на разной высоте / a passenger sits at a different height on different versions
                if (!fight.over && fight.label == label && label.isValid() && boss.isValid()) {
                    double top = boss.getLocation().getY() + boss.getHeight();
                    DisplayUtil.transform(label, (float) Math.max(0.2, Math.min(12, top - label.getLocation().getY() + 0.3 + size * 0.2)), 0, scale);
                }
            }, 3L);
        } catch (RuntimeException | LinkageError exception) {
            remove(fight.label);
            fight.label = null;
            fight.plain = true;
        }
    }

    static EntityType type(String name, EntityType other) {
        try {
            EntityType type = name == null ? other : EntityType.valueOf(name.trim().toUpperCase(Locale.ROOT));
            return type.isAlive() && type.isSpawnable() && type != EntityType.PLAYER ? type : other;
        } catch (IllegalArgumentException exception) {
            return other;
        }
    }

    // ------------------------------------------------------------------ every second

    /** Кого босс может бить: рядом и на той же арене. / Whom the boss can hit: near and in the same arena. */
    private List<Player> near(Fight fight, Location at, double radius) {
        List<Player> out = new ArrayList<>();
        for (Player player : at.getWorld().getPlayers()) {
            if (!player.isDead() && player.getGameMode() != GameMode.CREATIVE && player.getGameMode() != GameMode.SPECTATOR && player.getLocation().distanceSquared(at) <= radius * radius
                    && this.fighter(fight, player)) {
                out.add(player);
            }
        }
        out.sort(java.util.Comparator.comparingDouble(player -> player.getLocation().distanceSquared(at)));
        return out;
    }

    private boolean fighter(Fight fight, Player player) {
        Arenas.Session session = this.plugin.extras().arenas().session(player.getUniqueId());
        return session != null && session.arena.id.equals(fight.arena.id) && !this.plugin.extras().duels().kitted(player.getUniqueId()) && session.safeUntil < System.currentTimeMillis();
    }

    private void tick(Fight fight) {
        if (fight.over) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now >= fight.ends) {
            this.finish(fight);
            this.tellAll(fight, "bo-left");
            return;
        }
        Arenas arenas = this.plugin.extras().arenas();
        Arenas.Arena arena = arenas.arena(fight.arena.id);
        if (!this.enabled || arena == null || arena.duel || !arenas.open(arena)) { // арену или босса выключили / the arena or the boss was switched off
            this.stop(fight);
            return;
        }
        fight.arena = arena;
        LivingEntity entity = fight.entity;
        // у выгруженного или убранного моба isDead() тоже true, а настоящая смерть уже закончила бой в onDeath
        // an unloaded or removed mob says isDead() too, and a real death has already ended the fight in onDeath
        if (entity == null || !entity.isValid()) {
            if (++fight.missing > 2 && fight.home.getWorld().isChunkLoaded(fight.home.getBlockX() >> 4, fight.home.getBlockZ() >> 4)) {
                if (entity != null) {
                    remove(fight.label);
                    remove(entity); // чтобы старый не вернулся вторым / so the old one doesn't come back as a second
                    fight.entity = null;
                }
                this.appear(fight); // чанк выгружался — босс вернулся с тем же здоровьем / the chunk was unloaded — the boss is back with the same health
            }
            this.bars(fight);
            return;
        }
        fight.missing = 0;
        this.count(fight, entity.getHealth());
        Location at = entity.getLocation();
        if (!at.getWorld().equals(fight.home.getWorld()) || !fight.arena.contains(at) || at.getY() < at.getWorld().getMinHeight()) {
            remove(fight.label); // с пассажиром телепорт не сработает; надпись вернётся сама / a teleport fails with a passenger; the label comes back by itself
            if (com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
                entity.teleportAsync(fight.home);
            } else {
                entity.teleport(fight.home);
            }
            at = fight.home;
        }
        String name = this.name(fight, Bukkit.getConsoleSender());
        if (!name.equals(fight.shown)) {
            fight.shown = name;
            entity.setCustomName(name);
            if (fight.label != null) {
                fight.label.setText(name);
            }
        }
        if (!fight.plain && (fight.label == null || !fight.label.isValid())) {
            this.crown(fight, entity);
        }
        for (Entity minion : List.copyOf(fight.minions)) { // помощники с арены не уходят / the helpers don't leave the arena
            this.plugin.tasks().location(minion.getLocation(), () -> {
                if (minion.isValid() && !fight.over && !fight.arena.contains(minion.getLocation())) {
                    if (com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
                        minion.teleportAsync(fight.home);
                    } else {
                        minion.teleport(fight.home);
                    }
                }
            });
        }
        List<Player> near = this.near(fight, at, 40);
        if (entity instanceof Mob mob) {
            LivingEntity target = mob.getTarget();
            if (near.isEmpty()) {
                mob.setTarget(null);
                this.walk(fight, mob);
            } else if (!(target instanceof Player player) || !near.contains(player) || ThreadLocalRandom.current().nextInt(10) == 0) {
                mob.setTarget(near.get(ThreadLocalRandom.current().nextInt(Math.min(3, near.size()))));
            }
        }
        double pace = Math.max(3, fight.cfg.getDouble("ability-seconds", 10)) * 1000;
        if (now >= fight.nextTrick && !near.isEmpty()) {
            fight.nextTrick = now + (long) (fight.rage ? pace * 0.6 : pace);
            this.trick(fight, entity, near);
        }
        if (!fight.rage && fight.left < fight.max * 0.3 && this.can(fight, "rage")) {
            fight.rage = true;
            this.fury(fight, entity);
            sound(at, "entity.ravager.roar", 2f);
            this.tellAll(fight, "bo-rage");
        }
        this.bars(fight);
    }

    private void fury(Fight fight, LivingEntity entity) {
        Attributes.set(entity, "movement_speed", Math.min(1, fight.cfg.getDouble("speed", 0.28) * 1.3));
        Attributes.set(entity, "attack_damage", fight.cfg.getDouble("damage", 8) * 1.25);
    }

    /** Босс или слуга, оставшийся в чанке от прошлого раза, не нужен. / A boss or a minion left in the chunk from before isn't needed. */
    @EventHandler
    public void onEntitiesLoad(org.bukkit.event.world.EntitiesLoadEvent event) {
        for (Entity entity : event.getEntities()) {
            if (!(entity instanceof LivingEntity) || entity instanceof Player || entity.getPersistentDataContainer() == null) {
                continue;
            }
            String tag = entity.getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
            if (tag == null || !tag.startsWith("boss:") && !tag.startsWith("minion:")) {
                continue;
            }
            boolean needed = this.fights.values().stream().anyMatch(fight -> fight.entity != null && fight.entity.getUniqueId().equals(entity.getUniqueId())
                    || fight.minions.stream().anyMatch(one -> one.getUniqueId().equals(entity.getUniqueId())));
            if (!needed) {
                remove(entity);
            }
        }
    }

    private boolean can(Fight fight, String ability) {
        return fight.cfg.getStringList("abilities").stream().anyMatch(ability::equalsIgnoreCase);
    }

    private void trick(Fight fight, LivingEntity boss, List<Player> near) {
        List<String> all = fight.cfg.getStringList("abilities").stream().map(Feature::lower).filter(one -> ABILITIES.contains(one) && !one.equals("rage")).toList();
        fight.minions.removeIf(one -> !one.isValid());
        long now = System.currentTimeMillis();
        // здоров — лечиться незачем; щит ещё держится — второй не нужен / healthy — no need to heal; the shield still holds — no second one
        all = all.stream().filter(one -> !one.equals("heal") || fight.left < fight.max * 0.7).filter(one -> !one.equals("shield") || now > fight.shield).toList();
        boolean calls = all.contains("minions") && fight.cfg.getInt("minions.count", 3) > 0;
        // все помощники живы — звать некого; никого не осталось — зовёт новых, но не чаще раза в 20 с
        // all the helpers are alive — nobody to call; none left — calls new ones, but not more often than every 20 s
        List<String> rest = all.stream().filter(one -> !one.equals("minions") || fight.minions.size() < fight.cfg.getInt("minions.count", 3)).toList();
        String trick = calls && fight.minions.isEmpty() && now - fight.called > 20_000L ? "minions" : Spot.any(rest);
        if (trick == null) {
            return;
        }
        Location at = boss.getLocation();
        double hurt = magic(fight);
        List<Player> close = near.stream().filter(player -> player.getLocation().distanceSquared(at) < 144).toList();
        switch (trick) {
            case "lightning" -> {
                for (Player player : near.subList(0, Math.min(3, near.size()))) {
                    player.getWorld().strikeLightningEffect(player.getLocation());
                    this.hurt(fight, player, hurt, boss);
                }
            }
            case "shockwave" -> {
                effect(at, Particle.CLOUD, 80, 2.5);
                sound(at, "entity.generic.explode", 1.5f);
                for (Player player : close) {
                    push(player, player.getLocation().toVector().subtract(at.toVector()), 1.1, 0.55);
                    this.hurt(fight, player, hurt, boss);
                }
            }
            case "pull" -> {
                sound(at, "entity.enderman.scream", 1f);
                near.forEach(player -> push(player, at.toVector().subtract(player.getLocation().toVector()), 1.2, 0.35));
            }
            case "fire" -> {
                effect(at.clone().add(0, 1, 0), Particle.FLAME, 80, 2);
                close.forEach(player -> player.setFireTicks(80));
            }
            case "poison" -> {
                effect(at.clone().add(0, 1, 0), Particle.WITCH, 60, 2);
                close.forEach(player -> player.addPotionEffect(new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.POISON, 100, 0)));
            }
            case "leap" -> { // прыгнул к игроку и ударил о землю / jumped at a player and hit the ground
                Player aim = Spot.any(near);
                org.bukkit.util.Vector way = aim.getLocation().toVector().subtract(at.toVector()).setY(0);
                double far = way.length();
                boss.setVelocity((far < 0.1 ? way : way.normalize().multiply(Math.min(1.6, far * 0.12))).setY(0.9));
                sound(at, "entity.ravager.attack", 1.5f);
                this.after(fight, boss, 20L, place -> {
                    effect(place, Particle.CLOUD, 100, 2.5);
                    sound(place, "entity.generic.explode", 1.5f);
                    for (Player player : this.near(fight, place, 6)) {
                        push(player, player.getLocation().toVector().subtract(place.toVector()), 0.8, 0.7);
                        this.hurt(fight, player, hurt, boss);
                    }
                });
            }
            case "dash" -> { // рывок: сбивает тех, кто рядом / a dash: knocks those near off their feet
                Player aim = Spot.any(near);
                org.bukkit.util.Vector way = aim.getLocation().toVector().subtract(at.toVector()).setY(0);
                if (way.lengthSquared() > 0.01) {
                    boss.setVelocity(way.normalize().multiply(1.8).setY(0.25));
                }
                sound(at, "entity.ravager.step", 2f);
                this.after(fight, boss, 9L, place -> {
                    effect(place.clone().add(0, 1, 0), Particle.CRIT, 60, 1.5);
                    for (Player player : this.near(fight, place, 4)) {
                        push(player, player.getLocation().toVector().subtract(place.toVector()), 1.3, 0.35);
                        this.hurt(fight, player, hurt, boss);
                    }
                });
            }
            case "freeze" -> {
                effect(at.clone().add(0, 1, 0), Particle.SNOWFLAKE, 120, 3);
                sound(at, "block.glass.break", 1.5f);
                close.forEach(player -> player.addPotionEffect(new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.SLOWNESS, 60, 4)));
            }
            case "blind" -> {
                effect(at.clone().add(0, 1, 0), Particle.SQUID_INK, 80, 2.5);
                sound(at, "entity.elder_guardian.curse", 1f);
                close.forEach(player -> player.addPotionEffect(new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.BLINDNESS, 80, 0)));
            }
            case "heal" -> {
                this.count(fight, boss.getHealth()); // сначала досчитать удары / count the hits first
                boss.setHealth(Math.min(fight.full, boss.getHealth() + fight.full * 0.05));
                fight.seen = boss.getHealth();
                fight.left = Math.min(fight.max, fight.seen * fight.max / fight.full);
                effect(at.clone().add(0, 1.5, 0), Particle.HEART, 20, 1.5);
                sound(at, "entity.witch.drink", 1.5f);
            }
            case "shield" -> {
                fight.shield = now + 4000L;
                effect(at.clone().add(0, 1, 0), Particle.ENCHANTED_HIT, 120, 2);
                sound(at, "item.shield.block", 2f);
            }
            case "fireballs" -> {
                sound(at, "entity.blaze.shoot", 2f);
                for (Player player : near.subList(0, Math.min(3, near.size()))) {
                    this.fireball(fight, boss, player);
                }
            }
            case "blink" -> { // появился за спиной / appeared behind the back
                Player aim = Spot.any(near);
                Location behind = aim.getLocation().clone();
                behind.add(behind.getDirection().setY(0).multiply(-2));
                if (behind.getBlock().getType().isSolid() || behind.clone().add(0, 1, 0).getBlock().getType().isSolid() || !fight.arena.contains(behind)) {
                    return;
                }
                effect(at.clone().add(0, 1, 0), Particle.PORTAL, 80, 1.5);
                remove(fight.label); // с пассажиром телепорт не сработает / a teleport fails with a passenger
                fight.label = null;
                if (com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
                    boss.teleportAsync(behind);
                } else {
                    boss.teleport(behind);
                }
                sound(behind, "entity.enderman.teleport", 1.5f);
            }
            default -> this.minions(fight, at);
        }
    }

    /** Урон приёма растёт медленнее удара: издалека одним приёмом не убивает. / An ability's damage grows slower than the hit: it doesn't kill from afar at one go. */
    private static double magic(Fight fight) {
        double damage = Math.max(0, fight.cfg.getDouble("damage", 8));
        return Math.max(1, Math.min(damage * 0.6, 6 + damage * 0.25));
    }

    private void after(Fight fight, LivingEntity boss, long ticks, java.util.function.Consumer<Location> then) {
        this.plugin.tasks().locationLater(boss.getLocation(), () -> {
            if (!fight.over && fight.entity == boss && boss.isValid()) {
                then.accept(boss.getLocation());
            }
        }, ticks);
    }

    /** Огненный шар: блоки не ломает и не поджигает. / A fireball: breaks and burns no blocks. */
    private void fireball(Fight fight, LivingEntity boss, Player aim) {
        Location from = boss.getEyeLocation();
        org.bukkit.util.Vector way = aim.getEyeLocation().toVector().subtract(from.toVector());
        if (way.lengthSquared() < 0.01) {
            return;
        }
        way.normalize();
        try {
            org.bukkit.entity.LargeFireball ball = from.getWorld().spawn(from.add(way.clone().multiply(1 + Math.max(0.3, Math.min(8, fight.cfg.getDouble("size", 2))) * 0.5)), org.bukkit.entity.LargeFireball.class, one -> {
                one.setPersistent(false);
                one.setShooter(boss);
                one.setYield(0);
                one.setIsIncendiary(false);
                one.setDirection(way);
                one.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, "minion:" + fight.arena.id);
            });
            this.plugin.tasks().locationLater(from, () -> remove(ball), 100L);
        } catch (RuntimeException | LinkageError exception) {
            this.plugin.getLogger().fine("boss: " + exception.getMessage());
        }
    }

    /** Урон приёма: свой, а не урон удара. / An ability's damage: its own, not the melee one. */
    private void hurt(Fight fight, Player player, double amount, LivingEntity boss) {
        fight.casting = true;
        try {
            player.damage(amount, boss);
        } finally {
            fight.casting = false;
        }
    }

    private static void push(Player player, org.bukkit.util.Vector way, double power, double up) {
        way.setY(0);
        if (way.lengthSquared() > 0.01) {
            player.setVelocity(way.normalize().multiply(power).setY(up));
        }
    }

    private void minions(Fight fight, Location at) {
        fight.minions.removeIf(one -> !one.isValid());
        fight.called = System.currentTimeMillis();
        double ring = 2 + Math.max(0.3, Math.min(8, fight.cfg.getDouble("size", 2))) * 0.5;
        double turn = ThreadLocalRandom.current().nextDouble(Math.PI * 2);
        int max = Math.max(0, Math.min(20, fight.cfg.getInt("minions.count", 3)));
        EntityType type = type(fight.cfg.getString("minions.mob"), EntityType.ZOMBIE);
        for (int i = fight.minions.size(); i < max; i++) {
            double angle = turn + Math.PI * 2 * i / max; // вокруг босса, а не внутри него / around the boss, not inside him
            Location place = at.clone().add(Math.cos(angle) * ring, 0.2, Math.sin(angle) * ring);
            if (place.getBlock().getType().isSolid() || place.clone().add(0, 1, 0).getBlock().getType().isSolid() || !fight.arena.contains(place)) {
                place = at.clone();
            }
            try {
                fight.minions.add(at.getWorld().spawn(place, type.getEntityClass(), one -> {
                    one.setPersistent(false);
                    one.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, "minion:" + fight.arena.id);
                    if (one instanceof LivingEntity living) {
                        living.setCanPickupItems(false);
                        living.setRemoveWhenFarAway(false);
                        Attributes.set(living, "follow_range", 40);
                    }
                }));
            } catch (RuntimeException exception) {
                return;
            }
        }
        sound(at, "entity.evoker.prepare_summon", 1.5f);
    }

    /** Полоса здоровья — тем, кто рядом или на этой арене. / The health bar — for those near or in this arena. */
    private void bars(Fight fight) {
        Location at = this.at(fight);
        double part = Math.max(0, Math.min(1, fight.left / fight.max));
        String time = Airdrop.clock(fight.ends - System.currentTimeMillis());
        for (Player online : Bukkit.getOnlinePlayers()) {
            UUID uuid = online.getUniqueId();
            boolean see = this.config.getBoolean("boss-bar", true) && online.getWorld().equals(at.getWorld()) && fight.arena.contains(online.getLocation());
            BossBar bar = fight.bars.get(uuid);
            if (!see) {
                if (bar != null) {
                    bar.removeAll();
                    fight.bars.remove(uuid);
                }
                continue;
            }
            String title = this.text(online, "bo-bar", "%name%", this.name(fight, online), "%health%", whole(fight.left), "%max%", whole(fight.max), "%time%", time, "%damage%", whole(fight.damage.getOrDefault(uuid, 0D)))
                    + (fight.shield > System.currentTimeMillis() ? this.text(online, "bo-shield") : "");
            if (bar == null) {
                bar = Bukkit.createBossBar(title, Contests.color(TIER_BARS.getOrDefault(tier(fight.cfg), this.config.getString("bar-color", "PURPLE"))), BarStyle.SEGMENTED_20);
                if (bar == null) {
                    return;
                }
                bar.addPlayer(online);
                fight.bars.put(uuid, bar);
            }
            bar.setTitle(title);
            bar.setProgress(part);
        }
    }

    private void tellAll(Fight fight, String key, Object... more) {
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (fight.group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                List<Object> values = new ArrayList<>(List.of("%name%", this.name(fight, online)));
                values.addAll(List.of(more));
                this.send(online, key, values.toArray());
            }
        }
    }

    // ------------------------------------------------------------------ damage

    private Fight of(Entity entity) {
        if (this.fights.isEmpty() || entity == null) {
            return null;
        }
        for (Fight fight : this.fights.values()) {
            if (tagged(entity, this.key, "boss:" + fight.arena.id)) {
                return fight;
            }
        }
        return null;
    }

    private boolean ours(Entity entity) {
        if (this.fights.isEmpty() || entity == null) {
            return false;
        }
        String tag = entity.getPersistentDataContainer() == null ? null : entity.getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
        return tag != null && (tag.startsWith("boss:") || tag.startsWith("minion:"));
    }

    /** Падение, лава, чужие мобы боссу не вредят. / Falls, lava and other mobs don't hurt the boss. */
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onAny(EntityDamageEvent event) {
        Fight fight = this.of(event.getEntity());
        if (fight == null) {
            return;
        }
        Player player = event instanceof EntityDamageByEntityEvent hit ? Combat.attacker(hit.getDamager()) : null;
        if (player == null || !this.fighter(fight, player)) {
            event.setCancelled(true); // снаружи арены в босса не стреляют / no shooting at the boss from outside the arena
        }
    }

    /** Босс и его слуги бьют только своих: на арене — тех, кто на ней. / The boss and its minions hit only theirs: in an arena — those inside. */
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onHurt(EntityDamageByEntityEvent event) {
        if (this.fights.isEmpty()) {
            return;
        }
        Entity by = event.getDamager() instanceof Projectile projectile && projectile.getShooter() instanceof Entity shooter ? shooter : event.getDamager();
        if (this.ours(by) && !(event.getEntity() instanceof Player)) {
            event.setCancelled(true);
            return;
        }
        // удар босса — ровно damage из настроек: оружие в руке и сложность мира не прибавляются (броня защищает как обычно)
        // the boss's hit is exactly damage from the settings: the weapon in hand and the world's difficulty add nothing (armour works as usual)
        Fight fight = event.getEntity() instanceof Player ? this.of(by) : null;
        if (fight != null && by != event.getDamager()) {
            if (event.getDamager() instanceof org.bukkit.entity.Fireball) {
                event.setDamage(magic(fight)); // 1.6.2: огненный шар бьёт как приём / a fireball hurts like an ability
            }
        } else if (fight != null && !fight.casting) {
            event.setDamage(Math.max(0, fight.cfg.getDouble("damage", 8)) * (fight.rage ? 1.25 : 1));
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDamage(EntityDamageByEntityEvent event) {
        Fight fight = this.of(event.getEntity());
        Player player = fight == null ? null : Combat.attacker(event.getDamager());
        if (player == null || fight.over) {
            return;
        }
        fight.names.put(player.getUniqueId(), player.getName());
        LivingEntity boss = (LivingEntity) event.getEntity();
        if (fight.shield > System.currentTimeMillis()) {
            event.setDamage(event.getDamage() * 0.2);
            effect(boss.getLocation().add(0, 1, 0), Particle.ENCHANTED_HIT, 20, 1);
        }
        if (fight.max > fight.full) {
            // здоровья больше, чем держит игра: каждый удар снимает долю / more health than the game can hold: every hit takes a share
            event.setDamage(event.getDamage() * fight.full / fight.max);
        }
        boolean first = fight.hits.isEmpty();
        this.count(fight, boss.getHealth()); // прошлый удар того же мига / the previous hit of the same moment
        fight.hits.merge(player.getUniqueId(), Math.max(0.001, Math.min(fight.seen, event.getFinalDamage())), Double::sum);
        if (first) {
            // сколько снято на самом деле, видно после удара: частые удары игра засчитывает не целиком
            // how much was really taken is seen after the hit: the game doesn't count quick hits in full
            this.plugin.tasks().locationLater(boss.getLocation(), () -> {
                if (!fight.over && fight.entity == boss && boss.isValid()) {
                    this.count(fight, boss.getHealth());
                    this.bars(fight);
                }
            }, 1);
        }
    }

    /** Здоровье босса — настоящее здоровье моба; убыль делится между теми, кто бил. / The boss's health is the mob's real one; the loss is shared by those who hit. */
    private void count(Fight fight, double now) {
        double all = fight.hits.values().stream().mapToDouble(Double::doubleValue).sum();
        double scale = fight.max / fight.full;
        double lost = (fight.seen - now) * scale;
        if (lost > 0 && all > 0) {
            fight.hits.forEach((uuid, part) -> fight.damage.merge(uuid, lost * part / all, Double::sum));
        }
        fight.hits.clear();
        fight.seen = now;
        fight.left = Math.max(0, Math.min(fight.max, now * scale));
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDeath(EntityDeathEvent event) {
        if (this.ours(event.getEntity())) {
            event.getDrops().clear();
            event.setDroppedExp(0);
        }
        Fight fight = this.of(event.getEntity());
        if (fight != null && !fight.over) {
            this.count(fight, 0);
            this.won(fight, event.getEntity().getLocation());
        }
    }

    private void won(Fight fight, Location at) {
        this.finish(fight);
        effect(at.clone().add(0, 1, 0), Particle.TOTEM_OF_UNDYING, 150, 1.5);
        sound(at, "ui.toast.challenge_complete", 2f);
        double all = fight.damage.values().stream().mapToDouble(Double::doubleValue).sum();
        double least = Math.max(0, this.config.getDouble("min-damage-percent", 1));
        List<UUID> order = fight.order().stream().filter(uuid -> all > 0 && fight.damage.get(uuid) * 100 / all >= least).toList();
        Currency currency = this.currency(fight.cfg.getString("currency", ""));
        BigDecimal pool = this.money(fight.cfg, "money", "0");
        double counted = order.stream().mapToDouble(fight.damage::get).sum();
        Map<UUID, BigDecimal> shares = new java.util.LinkedHashMap<>();
        for (UUID uuid : order) {
            shares.put(uuid, currency.scale(pool.multiply(BigDecimal.valueOf(fight.damage.get(uuid) / Math.max(0.001, counted))).setScale(8, RoundingMode.DOWN)));
        }
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (!fight.group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                continue;
            }
            this.send(online, "bo-dead", "%name%", this.name(fight, online));
            for (int i = 0; i < Math.min(3, order.size()); i++) {
                UUID uuid = order.get(i);
                Prize prize = this.prize(fight, i + 1);
                String got = shares.get(uuid).signum() > 0 ? currency.format(shares.get(uuid)) + (prize.empty() ? "" : " + " + prize.describe(this.plugin, online)) : prize.describe(this.plugin, online);
                this.raw(online, "bo-place", "%place%", String.valueOf(i + 1), "%player%", fight.names.getOrDefault(uuid, "?"), "%damage%", whole(fight.damage.get(uuid)), "%prize%", got);
            }
            int mine = order.indexOf(online.getUniqueId());
            if (mine >= 3) {
                this.raw(online, "bo-your-place", "%place%", String.valueOf(mine + 1), "%damage%", whole(fight.damage.get(online.getUniqueId())), "%prize%", currency.format(shares.get(online.getUniqueId())));
            }
        }
        this.plugin.tasks().async(() -> {
            for (int i = 0; i < order.size(); i++) {
                UUID uuid = order.get(i);
                if (shares.get(uuid).signum() > 0) {
                    this.accounts().deposit(uuid, currency, currency.storageGroup(fight.group), shares.get(uuid), TxType.EVENT_PRIZE, "boss", null, "boss " + fight.id);
                }
                if (i < 3) {
                    this.prize(fight, i + 1).give(this.plugin, uuid, fight.names.getOrDefault(uuid, "?"), fight.group, TxType.EVENT_PRIZE, "boss " + fight.id + " place " + (i + 1));
                }
                this.plugin.extras().quests().progress(uuid, "boss", fight.id, 1);
            }
        });
    }

    /** Приз за место: свой у босса, а нет своего — общий. / The prize of a place: the boss's own, else the common one. */
    private Prize prize(Fight fight, int place) {
        ConfigurationSection own = fight == null ? null : fight.cfg.getConfigurationSection("prizes." + place);
        return Prize.read(own != null ? own : this.config.getConfigurationSection("prizes." + place));
    }

    /** Убрать босса, слуг и полосы. / Remove the boss, its minions and the bars. */
    private void finish(Fight fight) {
        if (fight.over) {
            return;
        }
        fight.over = true;
        this.fights.remove(fight.arena.id, fight);
        this.letGo(fight);
        if (fight.timer != null) {
            fight.timer.cancel();
        }
        fight.bars.values().forEach(BossBar::removeAll);
        List.copyOf(fight.minions).forEach(MapEvent::remove);
        remove(fight.label);
        if (fight.entity != null && !fight.entity.isDead()) {
            remove(fight.entity);
        }
    }

    @Override
    void stop(String group) {
        this.on(group).forEach(this::stop);
    }

    @Override
    void shutdown() {
        List.copyOf(this.fights.values()).forEach(this::stop);
    }

    /** Файл перечитан; арену или босса выключили — это заметит tick. / The file has been read again; tick notices a switched off arena or boss. */
    @Override
    protected void reloaded() {
        this.older();
        this.tiers();
        this.ownPrizes();
    }

    /** 1.6.2: призы настраиваются у каждого босса; общие переходят тем, у кого своих нет. / Prizes are set for every boss; the common ones go to those without their own. */
    private void ownPrizes() {
        java.io.File file = this.plugin.file(FILE);
        ConfigurationSection common = this.config.getConfigurationSection("prizes");
        ConfigurationSection list = this.config.getConfigurationSection("list");
        if (!file.isFile() || common == null) {
            return;
        }
        try {
            String text = DataFile.read(file).replace("\r\n", "\n");
            for (String id : list == null ? List.<String>of() : List.copyOf(list.getKeys(false))) {
                if (list.isConfigurationSection(id) && !list.isSet(id + ".prizes")) {
                    text = this.changed(text, YamlCards.deep(common), List.of("list", id, "prizes"));
                }
            }
            text = this.changed(text, null, List.of("prizes")).replaceFirst("(?m)^# Призы первым трём[^\\n]*\\n(?:#[^\\n]*\\n)*", "");
            org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
            yaml.loadFromString(text);
            DataFile.save(this.plugin, file, text);
            this.config = yaml;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning("boss.yml: " + exception.getMessage());
        }
    }

    /**
     * 1.6.2: пять уровней боссов. В файле прошлых версий два готовых босса получают новые силу и банк, три новых дописываются; свои боссы админа и
     * остальные настройки не меняются. Один раз: потом в файле есть строка levels.
     * 1.6.2: five tiers of bosses. In a file of an older version the two ready bosses get the new strength and pool, three new ones are added; the
     * admin's own bosses and the other settings stay. Once only: after that the file has the levels line.
     */
    private void tiers() {
        java.io.File file = this.plugin.file(FILE);
        if (!file.isFile() || this.config.isSet("levels")) {
            return;
        }
        try (java.io.InputStream in = this.plugin.getResource(FILE)) {
            if (in == null) {
                return;
            }
            org.bukkit.configuration.file.YamlConfiguration fresh = new org.bukkit.configuration.file.YamlConfiguration();
            String jar = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8).replace("\r\n", "\n");
            fresh.loadFromString(jar);
            String text = DataFile.read(file).replace("\r\n", "\n");
            int from = text.indexOf("\n# mob — моб");
            int to = text.indexOf("\nlist:");
            if (from >= 0 && to > from) { // пояснения к новым настройкам / notes on the new settings
                text = text.substring(0, from) + jar.substring(jar.indexOf("\n# Каждый раз выходит"), jar.indexOf("\nlist:")) + text.substring(to);
            }
            boolean prizes = this.oldPrizes(); // общие призы админ менял — у боссов своих не заводим / the admin changed the common prizes — no own ones for the bosses
            ConfigurationSection ready = fresh.getConfigurationSection("list");
            for (String id : ready.getKeys(false)) {
                Map<String, Object> all = YamlCards.deep(ready.getConfigurationSection(id));
                if (!prizes) {
                    all.remove("prizes");
                }
                boolean old = id.equals("wither-king") || id.equals("sand-giant");
                if (!old && !this.config.isSet("list." + id)) {
                    text = this.changed(text, all, List.of("list", id));
                } else if (old && this.config.isConfigurationSection("list." + id)) {
                    for (String key : List.of("tier", "chance", "health", "damage", "money", "abilities", "prizes")) {
                        if (all.containsKey(key)) {
                            text = this.changed(text, all.get(key), List.of("list", id, key));
                        }
                    }
                }
            }
            text = this.changed(text, 5, List.of("levels"));
            org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
            yaml.loadFromString(text);
            DataFile.save(this.plugin, file, text);
            this.config = yaml;
            this.plugin.getLogger().info("boss.yml: five tiers of bosses have been added (1.6.2).");
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning("boss.yml: " + exception.getMessage());
        }
    }

    private String changed(String text, Object value, List<String> path) throws java.io.IOException {
        String next = YamlCards.set(text, value, path);
        if (next == null) {
            throw new java.io.IOException(String.join(".", path));
        }
        return next;
    }

    private boolean oldPrizes() {
        List<String> ready = List.of("ENCHANTED_GOLDEN_APPLE", "GOLDEN_APPLE:4", "GOLDEN_APPLE:2");
        for (int i = 1; i <= 3; i++) {
            ConfigurationSection one = this.config.getConfigurationSection("prizes." + i);
            if (one == null || one.getDouble("money", 0) != 0 || !one.getStringList("items").equals(List.of(ready.get(i - 1))) || !one.getStringList("commands").isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /** Пробные сборки 1.6.0: босс выходил и вне арен. Теперь — только на PvP-аренах, лишнее из файла уходит. / The test builds of 1.6.0: the boss came out outside arenas too. Now only in PvP arenas, what isn't needed leaves the file. */
    private void older() {
        java.io.File file = this.plugin.file(FILE);
        if (!file.isFile() || this.config.isSet("arenas")) {
            return;
        }
        try {
            String text = DataFile.read(file).replace("\r\n", "\n");
            String one = this.config.getString("arena", "").strip();
            String next = text.replaceAll("(?m)^#[^\\n]*(Карты, где это работает|arena — на PvP-арене|arena — in the map's PvP|Какая арена \\(id\\)|Дальше стольких блоков)[^\\n]*\\n", "")
                    .replaceAll("(?m)^(maps|worlds|spots|place|arena|min-distance|max-distance|leash):[^\\n]*\\n(?:[ ]*-[^\\n]*\\n|[ ]+[^\\n]*\\n)*", "")
                    .replaceFirst("(?m)^min-players: 3[ \\t]*$", "min-players: 0");
            String mine = "# PvP-арены, где выходит босс: all — все, или [pvp-1, pvp-2]. Пусто — нигде. / The PvP arenas where the boss comes out: all — every one, or [pvp-1, pvp-2]. Empty — nowhere.\narenas: ["
                    + (one.matches("[\\w-]+") ? one : EVERY) + "]\n# all — на всех отмеченных сразу, random — каждый раз на одной из них. / all — in all the marked ones at once, random — in one of them each time.\nstart-on: all\n\n";
            int at = next.indexOf("\nschedule:");
            next = at < 0 ? next.stripTrailing() + "\n\n" + mine : next.substring(0, at + 1) + mine + next.substring(at + 1);
            org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
            yaml.loadFromString(next);
            DataFile.save(this.plugin, file, next);
            this.config = yaml;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning("boss.yml: " + exception.getMessage());
        }
    }

    private void stop(Fight fight) {
        if (this.plugin.isEnabled() && com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
            this.plugin.tasks().location(this.at(fight), () -> this.finish(fight));
        } else {
            this.finish(fight);
        }
        if (this.plugin.isEnabled()) {
            this.tellAll(fight, "bo-left");
        }
    }

    // ------------------------------------------------------------------ no harm to the world

    @EventHandler(ignoreCancelled = true)
    public void onBurn(EntityCombustEvent event) {
        if (this.ours(event.getEntity())) {
            event.setCancelled(true); // на солнце не горит / doesn't burn in the sun
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onBlock(EntityChangeBlockEvent event) {
        if (this.ours(event.getEntity())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onExplode(EntityExplodeEvent event) {
        if (this.ours(event.getEntity())) {
            event.blockList().clear();
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTransform(EntityTransformEvent event) {
        if (this.ours(event.getEntity())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onPortal(EntityPortalEvent event) {
        if (this.ours(event.getEntity())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        for (Fight fight : this.fights.values()) {
            BossBar bar = fight.bars.remove(event.getPlayer().getUniqueId());
            if (bar != null) {
                bar.removeAll();
            }
        }
    }

    // ------------------------------------------------------------------ the window and placeholders

    void open(Player player) {
        String group = this.group(player.getUniqueId());
        if (!this.works(group)) {
            this.plugin.extras().liveEvents().notHere(player, this.eventMaps());
            return;
        }
        List<Fight> here = this.on(group);
        if (here.size() > 1) { // на нескольких аренах сразу — сначала выбрать / in several arenas at once — pick one first
            WindowLooks looks = this.plugin.extras().windowLooks();
            Menu menu = looks.menu(player, "boss", 4, "bo-title");
            for (int i = 0; i < Math.min(14, here.size()); i++) {
                Fight fight = here.get(i);
                menu.set(10 + i % 7 + i / 7 * 9, new Look(this.plugin, player).gap().raw(this.line(fight, player)).click("look-open").on(Menu.material(fight.cfg.getString("icon"), Material.WITHER_SKELETON_SKULL), this.name(fight, player)), click -> this.open(click.player(), group, this.fights.get(fight.arena.id)));
            }
            looks.open(player, menu, "boss");
            return;
        }
        this.open(player, group, here.isEmpty() ? null : here.get(0));
    }

    private void open(Player player, String group, Fight fight) {
        WindowLooks looks = this.plugin.extras().windowLooks();
        Menu menu = looks.menu(player, "boss", 4, "bo-title");
        if (fight == null) {
            menu.set(13, new Look(this.plugin, player).gap().text("bo-idle-lore", "%time%", this.nextIn(group, player)).on(Material.CLOCK, this.text(player, "bo-idle")), null);
        } else {
            BigDecimal pool = this.money(fight.cfg, "money", "0");
            Look look = new Look(this.plugin, player).gap().raw(this.line(fight, player));
            if (pool.signum() > 0) {
                look.text("bo-pool", "%amount%", this.currency(fight.cfg.getString("currency", "")).format(pool));
            }
            boolean arena = this.plugin.extras().arenas().inside(player) == null;
            menu.set(4, (arena ? look.click("ar-enter") : look).on(Menu.material(fight.cfg.getString("icon"), Material.WITHER_SKELETON_SKULL), this.name(fight, player)), arena ? click -> {
                click.player().closeInventory();
                this.plugin.extras().arenas().enter(click.player(), fight.arena);
            } : null);
            List<UUID> order = fight.order();
            for (int i = 0; i < Math.min(7, order.size()); i++) {
                UUID uuid = order.get(i);
                menu.set(10 + i, Menu.head(uuid, Text.color("&e#" + (i + 1) + " &f") + fight.names.getOrDefault(uuid, "?"), List.of(this.text(player, "bo-damage", "%damage%", whole(fight.damage.get(uuid))))), null);
            }
        }
        if (fight == null) { // никого нет — показать, кто может прийти и что за него дают / nobody here — show who may come and what he gives
            List<String> ids = this.ids();
            for (int i = 0; i < Math.min(7, ids.size()); i++) {
                ConfigurationSection one = this.config.getConfigurationSection("list." + ids.get(i));
                Look look = new Look(this.plugin, player).gap();
                if (!tier(one).isEmpty()) {
                    look.text("bo-tier-" + tier(one));
                }
                look.text("bo-strength", "%health%", whole(one.getDouble("health", 500)), "%damage%", whole(one.getDouble("damage", 8))).text("bo-pool", "%amount%", this.currency(one.getString("currency", "")).format(this.money(one, "money", "0")));
                for (int place = 1; place <= 3; place++) {
                    Prize prize = Prize.read(one.getConfigurationSection("prizes." + place));
                    if (!prize.empty()) {
                        look.raw(this.text(player, "bo-prize-place", "%place%", String.valueOf(place)) + Text.color("&7: &f") + prize.describe(this.plugin, player));
                    }
                }
                menu.set(Windows.place(2, i, Math.min(7, ids.size())), look.on(Menu.material(one.getString("icon"), Material.WITHER_SKELETON_SKULL), named(this.plugin.extras().shop().localize(one.getString("name", ids.get(i)), player), one)), null);
            }
        }
        for (int i = 1; fight != null && i <= 3; i++) {
            Prize prize = this.prize(fight, i);
            menu.set(20 + i, new Look(this.plugin, player).gap().text("ct-prize", "%prize%", prize.empty() ? "-" : prize.describe(this.plugin, player)).on(i == 1 ? Material.GOLD_BLOCK : i == 2 ? Material.IRON_BLOCK : Material.COPPER_BLOCK, this.text(player, "bo-prize-place", "%place%", String.valueOf(i))), null);
        }
        looks.open(player, menu, "boss");
    }

    /** boss_name, boss_tier, boss_health, boss_max_health, boss_damage, boss_top_1_name, boss_top_1_damage. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (List.of("boss_name", "boss_health", "boss_max_health", "boss_damage").contains(params) || params.equals("boss_tier") || params.matches("boss_top_\\d+_(name|damage)")) {
            Fight fight = player == null ? null : this.of(player);
            if (fight == null) {
                return params.endsWith("name") || params.endsWith("tier") ? "-" : "0";
            }
            if (params.startsWith("boss_top_")) {
                String[] parts = params.split("_");
                int place = Integer.parseInt(parts[2]);
                List<UUID> order = fight.order();
                return place < 1 || place > order.size() ? params.endsWith("name") ? "-" : "0" : params.endsWith("name") ? fight.names.getOrDefault(order.get(place - 1), "?") : whole(fight.damage.get(order.get(place - 1)));
            }
            return switch (params) {
                case "boss_name" -> this.bare(fight, player.getPlayer() == null ? Bukkit.getConsoleSender() : player.getPlayer());
                case "boss_tier" -> tier(fight.cfg).isEmpty() ? "-" : this.text(player.getPlayer() == null ? Bukkit.getConsoleSender() : player.getPlayer(), "bo-tier-" + tier(fight.cfg));
                case "boss_health" -> whole(fight.left);
                case "boss_max_health" -> whole(fight.max);
                default -> whole(fight.damage.getOrDefault(player.getUniqueId(), 0D));
            };
        }
        String text = super.placeholder(player, params);
        return text == null ? null : text.replace("\n", " | ");
    }
}

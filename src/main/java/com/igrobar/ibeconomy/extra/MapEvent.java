package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.entity.Villager;
import org.bukkit.event.Listener;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.6.0: событие на карте по расписанию: аирдроп, тайный торговец, соревнование, босс. Работает только на картах из maps: ни одной не отмечено — нигде.
 * 1.6.0: a scheduled map event: an airdrop, a secret trader, a contest, a boss. Works only on the maps listed in maps: none marked — nowhere.
 */
abstract class MapEvent extends Feature implements Listener {
    static final List<String> KINDS = List.of("airdrop", "trader", "contest", "boss", "deathchest");

    /** Когда начнётся следующее на каждой карте. / When the next one starts on every map. */
    private final Map<String, Long> next = new ConcurrentHashMap<>();
    /** Карты, где сейчас ищется место. / Maps where a place is being looked for now. */
    protected final java.util.Set<String> searching = ConcurrentHashMap.newKeySet();
    protected final NamespacedKey key;

    MapEvent(IBEconomy plugin) {
        super(plugin);
        this.key = new NamespacedKey(plugin, "map_event");
    }

    /** airdrop, trader, contest, boss. */
    abstract String kind();

    abstract boolean live(String group);

    /** Начать на карте (главный поток). what — какое именно, пусто — любое. / Start on a map (main thread). what — which one, blank — any. */
    abstract void start(String group, String what, CommandSender by);

    abstract void stop(String group);

    /** «До конца 5 мин», «120 64 -30»; null — сейчас ничего. / What is going on now; null — nothing. */
    abstract String now(String group, CommandSender viewer);

    /** Куда телепортировать админа; null — некуда. / Where to teleport an admin; null — nowhere. */
    Location place(String group) {
        return null;
    }

    /** Полоска-компас для игроков карты. / The compass strip for the map's players. */
    protected Pointer pointer(String group, Location to, String color, java.util.function.Supplier<Double> full, Pointer.Title title) {
        return new Pointer(this.plugin, to, () -> this.config.getBoolean("compass", false), player -> group.equalsIgnoreCase(this.group(player.getUniqueId())), () -> Contests.color(this.config.getString("bar-color", color)), full, title);
    }

    /** Кнопка «Телепортироваться» админам. / The "Teleport" button for admins. */
    protected void guide(String group, Location to) {
        if (this.config.getBoolean("admin-teleport", true)) {
            Pointer.offer(this.plugin, group, to, this.kind() + " " + MapPick.shortName(group), "mx-tp-" + this.kind());
        }
    }

    /** {ник, счёт} лучших, если у события есть счёт. / {name, score} of the best, when the event has a score. */
    List<String[]> best(String group, int size) {
        return List.of();
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    boolean works(String group) {
        return this.enabled && this.worksOn(this.list("maps"), group);
    }

    List<String> eventMaps() {
        return this.enabled ? this.everyMap().stream().filter(this::works).toList() : List.of(); // у босса и сундука смерти works своё / the boss and the death chest have their own works
    }

    protected String text(CommandSender viewer, String key, Object... values) {
        return this.plugin.lang().get(viewer, key, values);
    }

    // ------------------------------------------------------------------ schedule

    protected long interval() {
        long every = Math.max(1, this.config.getLong("every-minutes", 120));
        long spread = Math.max(0, this.config.getLong("spread-minutes", 0));
        return (every + (spread == 0 ? 0 : ThreadLocalRandom.current().nextLong(spread + 1))) * 60_000L;
    }

    /** Подходит ли сейчас день и час. / Whether the day and the hour fit now. */
    static boolean open(List<String> days, String from, String to, LocalDateTime now) {
        if (!days.isEmpty() && days.stream().noneMatch(day -> now.getDayOfWeek().name().startsWith(day.trim().toUpperCase(Locale.ROOT)))) {
            return false;
        }
        LocalTime start = time(from, LocalTime.MIN);
        LocalTime end = time(to, LocalTime.MAX);
        LocalTime at = now.toLocalTime();
        return start.isBefore(end) || start.equals(end) ? !at.isBefore(start) && (!at.isAfter(end) || start.equals(end)) : !at.isBefore(start) || !at.isAfter(end);
    }

    private static LocalTime time(String text, LocalTime other) {
        String[] parts = text == null ? new String[0] : text.trim().split(":");
        try {
            return parts.length < 2 ? other : LocalTime.of(Integer.parseInt(parts[0]) % 24, Integer.parseInt(parts[1]) % 60);
        } catch (NumberFormatException exception) {
            return other;
        }
    }

    long nextAt(String group) {
        return this.next.computeIfAbsent(group, map -> {
            String saved = this.meta(map);
            long at = number(saved, 0);
            if (at <= 0 || at > System.currentTimeMillis() + this.interval() * 2) {
                at = System.currentTimeMillis() + Math.max(120_000L, this.interval() / 2);
                this.meta(map, at);
            }
            return at;
        });
    }

    private String meta(String group) {
        try {
            return this.storage().getMeta("event_" + this.kind() + "_" + group);
        } catch (java.sql.SQLException exception) {
            return null;
        }
    }

    private void meta(String group, long at) {
        try {
            this.storage().setMeta("event_" + this.kind() + "_" + group, String.valueOf(at));
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().fine(this.path() + ": " + exception.getMessage());
        }
    }

    /** Отложить следующее. / Put the next one off. */
    protected void later(String group, long millis) {
        long at = System.currentTimeMillis() + millis;
        this.next.put(group, at);
        this.plugin.tasks().async(() -> this.meta(group, at));
    }

    protected boolean scheduled() {
        return this.config.getBoolean("schedule", true);
    }

    @Override
    public void minute() {
        for (String group : this.eventMaps()) {
            if (!this.scheduled() || !this.runsMap(group) || this.live(group) || this.searching.contains(group) || System.currentTimeMillis() < this.nextAt(group)) {
                continue;
            }
            if (this.onlineOn(group) < Math.max(1, this.config.getInt("min-players", 2)) || !open(this.list("days"), this.config.getString("from", "00:00"), this.config.getString("to", "23:59"), LocalDateTime.now())) {
                this.later(group, 120_000L); // мало игроков или не то время — проверить позже / few players or a wrong time — look later
                continue;
            }
            this.later(group, this.interval());
            this.plugin.tasks().global(() -> this.start(group, "", null));
        }
    }

    // ------------------------------------------------------------------ places

    /** Мир карты, где всё происходит: worlds из файла, иначе обычный мир карты, а не её хаб. / The map's world where it happens: worlds of the file, else the map's normal world, not its hub. */
    World world(String group) {
        return this.world(group, false);
    }

    /** Отмеченные миры этой карты; чужие и несуществующие не в счёт. / The marked worlds of this map; foreign and missing ones don't count. */
    static List<World> marked(IBEconomy plugin, List<String> names, String group) {
        return names.isEmpty() ? List.of() : Bukkit.getWorlds().stream().filter(world -> names.stream().anyMatch(world.getName()::equalsIgnoreCase) && group.equalsIgnoreCase(plugin.service().groupOfWorld(world.getName()))).toList();
    }

    /** usual — без выбора из файла: обычный мир карты. / usual — without the choice of the file: the map's normal world. */
    World world(String group, boolean usual) {
        return this.world(group, usual, this.list("maps"));
    }

    World world(String group, boolean usual, List<String> maps) {
        List<World> all = new ArrayList<>();
        for (String name : this.plugin.service().groups().worlds(group)) {
            World world = Bukkit.getWorld(name);
            if (world != null) {
                all.add(world);
            }
        }
        if (all.isEmpty()) {
            Bukkit.getWorlds().stream().filter(world -> group.equalsIgnoreCase(this.plugin.service().groupOfWorld(world.getName()))).forEach(all::add);
            if (all.stream().anyMatch(world -> maps.stream().anyMatch(world.getName()::equalsIgnoreCase))) {
                all.removeIf(world -> maps.stream().noneMatch(world.getName()::equalsIgnoreCase)); // отмечен сам мир — событие в нём / the world itself is marked — the event is in it
            }
        }
        List<World> marked = usual ? List.of() : marked(this.plugin, this.list("worlds"), group);
        if (!marked.isEmpty()) {
            return marked.get(ThreadLocalRandom.current().nextInt(marked.size())); // отмечено несколько — каждый раз случайный / several are marked — a random one each time
        }
        for (World world : all) {
            String name = world.getName().toLowerCase(Locale.ROOT);
            if (world.getEnvironment() == World.Environment.NORMAL && !name.contains("hub") && !name.contains("lobby") && !name.contains("spawn")) {
                return world;
            }
        }
        return all.isEmpty() ? null : all.get(0);
    }

    /** Случайное место на земле: не вода, не приват, не регион, внутри границы мира. / A random place on the ground: no water, no private, no region, inside the world border. */
    protected void search(String group, World world, Location center, double min, double max, Consumer<Location> found) {
        search(this.plugin, world, center, min, max, at -> WorldGuardBridge.at(at).isEmpty(), found);
    }

    static void search(IBEconomy plugin, World world, Location center, double min, double max, Predicate<Location> fits, Consumer<Location> found) {
        attempt(plugin, world, center, Math.max(0, min), Math.max(min + 1, max), fits, found, 0);
    }

    private static void attempt(IBEconomy plugin, World world, Location center, double min, double max, Predicate<Location> fits, Consumer<Location> found, int count) {
        if (count >= 60) {
            found.accept(null);
            return;
        }
        Location at = Spot.ring(world, center.getX(), center.getZ(), min, max);
        plugin.tasks().locationLater(at, () -> {
            Location place = null;
            try {
                boolean ready = count >= 45 || world.isChunkLoaded(at.getBlockX() >> 4, at.getBlockZ() >> 4) || world.isChunkGenerated(at.getBlockX() >> 4, at.getBlockZ() >> 4); // сначала готовые чанки, новые — только в конце / ready chunks first, new ones only at the end
                place = ready && (world.getWorldBorder() == null || world.getWorldBorder().isInside(at)) ? Spot.ground(at) : null;
            } catch (RuntimeException exception) {
                plugin.getLogger().fine("map event: " + exception.getMessage());
            }
            if (place != null && fits.test(place)) {
                found.accept(place);
            } else {
                attempt(plugin, world, center, min, max, fits, found, count + 1);
            }
        }, 2L);
    }

    // ------------------------------------------------------------------ things in the world

    /** Надпись над местом; исчезает вместе с сервером. / A label above a place; it goes away with the server. */
    static TextDisplay label(Location at, String text, NamespacedKey key, String tag) {
        return at.getWorld().spawn(at, TextDisplay.class, spawned -> {
            spawned.setPersistent(false);
            spawned.setBillboard(Display.Billboard.CENTER);
            spawned.setAlignment(TextDisplay.TextAlignment.CENTER);
            spawned.setText(text);
            spawned.setViewRange(1.5f);
            spawned.getPersistentDataContainer().set(key, PersistentDataType.STRING, tag);
        });
    }

    /** Временный житель: стоит, бессмертен, не сохраняется. / A temporary villager: stands still, can't be hurt, isn't saved. */
    static Villager villager(Location at, String name, String profession, NamespacedKey key, String tag) {
        return at.getWorld().spawn(at, Villager.class, spawned -> {
            spawned.setPersistent(false);
            spawned.setRemoveWhenFarAway(false);
            spawned.setAI(false);
            spawned.setInvulnerable(true);
            spawned.setSilent(true);
            spawned.setCollidable(false);
            spawned.setAdult();
            spawned.setCustomName(name);
            spawned.setCustomNameVisible(true);
            Traders.dressUp(spawned, profession);
            spawned.getPersistentDataContainer().set(key, PersistentDataType.STRING, tag);
        });
    }

    static void remove(Entity entity) {
        if (entity != null) {
            entity.remove();
        }
    }

    static boolean tagged(Entity entity, NamespacedKey key, String tag) {
        return entity != null && entity.getPersistentDataContainer() != null && tag.equals(entity.getPersistentDataContainer().get(key, PersistentDataType.STRING));
    }

    static void effect(Location at, org.bukkit.Particle particle, int count, double spread) {
        try {
            at.getWorld().spawnParticle(particle, at, count, spread, spread, spread, 0.02);
        } catch (RuntimeException exception) {
            // старое ядро требует данных частицы / an old server wants particle data
        }
    }

    static void sound(Location at, String name, float volume) {
        try {
            at.getWorld().playSound(at, "minecraft:" + name, volume, 1f);
        } catch (RuntimeException exception) {
            // нет такого звука / no such sound
        }
    }

    static double health(LivingEntity entity) {
        org.bukkit.attribute.AttributeInstance max = Attributes.maxHealth(entity);
        return max == null ? 20 : max.getValue();
    }

    // ------------------------------------------------------------------ placeholders

    /** airdrop_now, airdrop_next (с картой в конце: airdrop_next_anarchy). / With a map at the end: airdrop_next_anarchy. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        String head = this.kind() + "_";
        if (!params.startsWith(head)) {
            return null;
        }
        String rest = params.substring(head.length());
        String what = rest.contains("_") ? rest.substring(0, rest.indexOf('_')) : rest;
        if (!what.equals("now") && !what.equals("next")) {
            return null;
        }
        String group = rest.contains("_") ? MapPick.resolve(this.plugin, rest.substring(rest.indexOf('_') + 1)) : player == null ? null : this.group(player.getUniqueId());
        CommandSender viewer = player == null || player.getPlayer() == null ? Bukkit.getConsoleSender() : player.getPlayer();
        return !this.works(group) ? "-" : what.equals("now") ? java.util.Objects.requireNonNullElse(this.now(group, viewer), "-") : this.live(group) ? Text.strip(this.text(viewer, "mx-on")) : this.nextIn(group, viewer);
    }

    String nextIn(String group, CommandSender viewer) {
        return !this.scheduled() ? "-" : Look.time(this.plugin, viewer, Math.max(60_000L, this.nextAt(group) - System.currentTimeMillis()));
    }

    /** Выключили или убрали карту — событие заканчивается. / Switched off or the map removed — the event ends. */
    @Override
    protected void reloaded() {
        switch (this.kind()) {
            case "airdrop", "trader" -> this.quiet("compass");
            case "contest" -> this.quiet("boss-bar");
            default -> { }
        }
        for (String group : this.everyMap()) {
            if (this.live(group) && !this.works(group)) {
                this.plugin.tasks().global(() -> this.stop(group));
            }
        }
    }

    private static final String QUIET = "# 1.6.2: the bar at the top is off";

    /**
     * 1.6.2, один раз: полоса события вверху экрана выключается и у тех, кто обновился (несколько событий сразу закрывали экран); включили снова — останется.
     * Once: the event's bar at the top is switched off for those who update too (several events at once covered the screen); switched on again — it stays.
     */
    private void quiet(String key) {
        java.io.File file = this.plugin.file(this.ownFile());
        try {
            String text = file.isFile() ? DataFile.read(file) : "";
            if (text.isEmpty() || text.contains(QUIET)) {
                return;
            }
            String done = text.replaceFirst("(?m)^" + key + ":[ \\t]*[\"']?(?:true|yes|on)[\"']?(?=[ \\t\\r]*(?:#.*)?$)", key + ": false").stripTrailing() + "\n" + QUIET + "\n";
            org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
            yaml.loadFromString(done);
            DataFile.save(this.plugin, file, done);
            this.config = yaml;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning(this.ownFile() + ": " + exception.getMessage());
        }
    }

    void shutdown() {
        for (String group : this.everyMap()) {
            if (this.live(group)) {
                this.stop(group);
            }
        }
    }
}

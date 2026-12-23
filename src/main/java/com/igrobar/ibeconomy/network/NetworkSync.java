package com.igrobar.ibeconomy.network;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.Settings;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.storage.Storage;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/**
 * Сетевой режим (BungeeCord, Velocity, Waterfall): общий MySQL + сообщения между серверами.
 * Network mode (BungeeCord, Velocity, Waterfall): shared MySQL + messages between servers.
 *
 * Сообщения / messages:
 *   B  uuid key                — баланс изменился / a balance changed
 *   R                          — перечитать всех / reload everyone
 *   N  uuid langKey k v k v…   — сообщение игроку, если он на этом сервере / a message for the player if they are here
 *   F  uuid 0|1                — заморозка защиты / protection freeze
 *   S  kind id                 — строка общих данных изменилась (1.5.2) / a shared data row changed
 *   A  group langKey k v…      — объявление игрокам карты, * — всем (1.5.2) / an announcement to a map's players, * — everyone
 *   G  uuid group              — игрок вошёл или сменил карту (1.5.2) / a player joined or changed the map
 *   L  uuid                    — игрок вышел, его данные записаны (1.5.2) / a player left and their data is saved
 *   W  uuid                    — игрока ждёт приз или подарок (1.5.2) / a prize or a gift waits for the player
 *   E  name args…              — действие функции (1.5.2) / a feature's action
 */
public final class NetworkSync implements Link {
    private static final char FIELD = '\t';
    /** Значение, которое каждый игрок увидит на своём языке: название карты. / A value each player sees in their language: a map name. */
    private static final String MAP = "\u0001map:";
    private static final String TASK = "\u0001clantask:";
    private static final String SERVERS = "server";
    private static final long BEAT = 5_000L;
    private static final long ALIVE = 20_000L;

    /** Другой сервер сети. / Another server of the network. */
    public record Peer(String name, String instance, long seen, String version, List<String> maps, Map<String, Integer> online, Map<UUID, String> players,
                       String currencies) {
        public int total() {
            return this.players.size();
        }
    }

    private final IBEconomy plugin;
    private final String instance = UUID.randomUUID().toString().substring(0, 13);
    private final Map<String, SharedMap<?>> shared = new ConcurrentHashMap<>();
    private final Map<String, java.util.function.Consumer<String[]>> actions = new ConcurrentHashMap<>();
    private final Map<UUID, String> elsewhere = new ConcurrentHashMap<>();
    private volatile Map<String, Peer> peers = Map.of();
    private Messenger messenger;
    private ExecutorService sender;
    private Thread heart;
    private String name = "";
    private volatile long offset;
    private volatile long leaderUntil;
    private volatile boolean sameName;
    private volatile long lastBeat;

    public NetworkSync(IBEconomy plugin) {
        this.plugin = plugin;
    }

    // ------------------------------------------------------------------ link

    @Override
    public Storage storage() {
        return this.plugin.service().accounts().storage();
    }

    @Override
    public Logger logger() {
        return this.plugin.getLogger();
    }

    /** Отправить в фоне: сообщения не задерживают игру. / Send in the background: messages never delay the game. */
    @Override
    public void publish(String message) {
        ExecutorService current = this.sender;
        Messenger to = this.messenger;
        if (current != null && to != null) {
            try {
                current.execute(() -> to.publish(message));
            } catch (java.util.concurrent.RejectedExecutionException stopped) {
                // сервер выключается, остальные сверят данные сами / shutting down, the others will compare the data themselves
            }
        }
    }

    // ------------------------------------------------------------------ start and stop

    /** Запустить; false — сетевой режим не включён (причина в консоли). / Start; false — not enabled. */
    public boolean start() {
        Settings settings = this.plugin.settings();
        this.name = settings.networkServerName == null ? "" : settings.networkServerName.trim();
        if (this.name.isBlank()) {
            this.name = "server-" + Bukkit.getPort();
        }
        // адрес сообщений у каждого запуска свой: даже два сервера с одним именем слышат друг друга
        // every run has its own message address: even two servers with the same name hear each other
        if ("redis".equalsIgnoreCase(settings.networkSync)) {
            this.messenger = new RedisMessenger(settings.redisHost, settings.redisPort, settings.redisUsername, settings.redisPassword,
                    settings.redisChannel, this.instance, this.plugin.getLogger());
        } else {
            this.messenger = new DatabaseMessenger(this.storage(), this.instance, settings.networkPollMillis, this.plugin.getLogger());
        }
        this.sender = Executors.newSingleThreadExecutor(task -> {
            Thread thread = new Thread(task, "IBEconomy-Network");
            thread.setDaemon(true);
            return thread;
        });
        try {
            this.messenger.start(this::receive, this::resync);
        } catch (Exception exception) {
            this.plugin.getLogger().severe(this.plugin.lang().server("log-network-failed", "%sync%", this.messenger.name(),
                    "%error%", String.valueOf(exception.getMessage())));
            // Без сети писать в общую базу нельзя: балансы из памяти затёрли бы чужие. Redis недоступен — сообщения идут через базу.
            // Never write to a shared database without the network mode: balances from memory would overwrite the others'.
            // Redis is unavailable — messages go through the database.
            this.messenger = new DatabaseMessenger(this.storage(), this.instance, settings.networkPollMillis, this.plugin.getLogger());
            try {
                this.messenger.start(this::receive, this::resync);
            } catch (Exception again) {
                this.messenger = null;
                this.sender.shutdownNow();
                this.sender = null;
                throw new IllegalStateException("Network database is unavailable", again);
            }
        }
        this.plugin.service().accounts().setNetwork(this::publish);
        this.plugin.getLogger().info(this.plugin.lang().server("log-network-started", "%server%", this.name, "%sync%", this.messenger.name()));
        this.heart = new Thread(this::beatLoop, "IBEconomy-Heartbeat");
        this.heart.setDaemon(true);
        this.heart.start();
        return true;
    }

    public void stop() {
        if (this.messenger == null) {
            return;
        }
        this.heart.interrupt();
        try {
            Rows.Shared row = this.storage().sharedGet(SERVERS, this.key());
            if (row != null && row.data().contains(this.instance)) {
                this.storage().sharedDelete(SERVERS, this.key(), row.version());
            }
            this.release("global");
        } catch (SQLException exception) {
            this.plugin.getLogger().fine("network: " + exception.getMessage());
        }
        this.plugin.service().accounts().setNetwork(null);
        this.sender.shutdown();
        try {
            this.sender.awaitTermination(3, TimeUnit.SECONDS);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        }
        this.messenger.stop();
        this.messenger = null;
        this.sender = null;
    }

    public String syncName() {
        return this.messenger == null ? "-" : this.messenger.name();
    }

    public String serverName() {
        return this.name;
    }

    // ------------------------------------------------------------------ messages

    private void receive(String message) {
        String[] parts = message.split(String.valueOf(FIELD), -1);
        switch (parts[0]) {
            case "S" -> {
                SharedMap<?> map = parts.length < 3 ? null : this.shared.get(parts[1]);
                if (map != null) {
                    map.refresh(parts[2]);
                }
            }
            case "N" -> {
                Player player = parts.length < 3 ? null : Bukkit.getPlayer(UUID.fromString(parts[1]));
                if (player != null) {
                    this.plugin.lang().send(player, parts[2], this.values(player, parts));
                }
            }
            case "A" -> {
                if (parts.length >= 3) {
                    this.announceHere(parts);
                }
            }
            case "F" -> {
                if (parts.length == 3 && this.plugin.guard() != null) {
                    this.plugin.guard().applyRemote(UUID.fromString(parts[1]), "1".equals(parts[2]));
                }
            }
            case "G" -> {
                if (parts.length == 3) {
                    UUID uuid = UUID.fromString(parts[1]);
                    if (Bukkit.getPlayer(uuid) == null) {
                        this.elsewhere.put(uuid, parts[2]);
                    }
                    this.plugin.service().accounts().applyRemote(message);
                }
            }
            case "L" -> {
                if (parts.length == 2 && this.plugin.extras() != null) {
                    UUID uuid = UUID.fromString(parts[1]);
                    if (Bukkit.getPlayer(uuid) != null) {
                        this.elsewhere.remove(uuid);
                    }
                    // прошлый сервер дописал данные игрока — перечитать их / the previous server has saved the player's data — read it again
                    this.plugin.extras().forget(uuid);
                }
            }
            case "W" -> {
                Player player = parts.length < 2 ? null : Bukkit.getPlayer(UUID.fromString(parts[1]));
                if (player != null && this.plugin.extras() != null) {
                    this.plugin.extras().parcels(player);
                }
            }
            case "E" -> {
                java.util.function.Consumer<String[]> action = parts.length < 2 ? null : this.actions.get(parts[1]);
                if (action != null) {
                    action.accept(java.util.Arrays.copyOfRange(parts, 2, parts.length));
                }
            }
            default -> this.plugin.service().accounts().applyRemote(message);
        }
    }

    private Object[] values(Player viewer, String[] parts) {
        Object[] placeholders = new Object[(parts.length - 3) / 2 * 2];
        for (int i = 0; i < placeholders.length; i++) {
            placeholders[i] = parts[i + 3];
        }
        return localize(this.plugin, viewer, placeholders);
    }

    /** Подставить названия карт на языке игрока. / Put map names in the viewer's language. */
    public static Object[] localize(IBEconomy plugin, org.bukkit.command.CommandSender viewer, Object... values) {
        Object[] out = values.clone();
        for (int i = 0; i < out.length; i++) {
            if (out[i] instanceof String value && value.startsWith(MAP)) {
                out[i] = plugin.groupDisplayName(value.substring(MAP.length()), viewer);
            } else if (out[i] instanceof String value && value.startsWith(TASK)) {
                String[] task = value.substring(TASK.length()).split(" ", 2);
                String name = plugin.lang().get(viewer, "cl-task-" + task[0], "%amount%", task[1]);
                out[i] = name.equals("cl-task-" + task[0]) ? task[0] + " " + task[1] : name;
            }
        }
        return out;
    }

    private void announceHere(String[] parts) {
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (parts[1].equals("*") || parts[1].equalsIgnoreCase(this.plugin.service().groupOf(online.getUniqueId()))) {
                this.plugin.lang().send(online, parts[2], this.values(online, parts));
            }
        }
    }

    /** Название карты, которое каждый увидит на своём языке. / A map name everyone sees in their own language. */
    public static String map(String group) {
        return MAP + group;
    }

    /** Задание клана, которое каждый увидит на своём языке. / A clan task everyone sees in their own language. */
    public static String task(String type, long amount) {
        return TASK + type + " " + amount;
    }

    private static String join(String first, Object... values) {
        StringBuilder builder = new StringBuilder(first);
        for (Object value : values) {
            builder.append(FIELD).append(String.valueOf(value).replace(FIELD, ' '));
        }
        return builder.toString();
    }

    /**
     * Отправить игроку сообщение на том сервере, где он сейчас (если не на этом).
     * Send a message to the player on whichever server they are on (if not this one).
     */
    public void notify(UUID player, String langKey, Object... placeholders) {
        if (this.messenger != null && Bukkit.getPlayer(player) == null) {
            this.publish(join("N" + FIELD + player + FIELD + langKey, placeholders));
        }
    }

    /** Объявление игрокам карты (null — всем) на ОСТАЛЬНЫХ серверах. / An announcement to a map's players (null — all) on the OTHER servers. */
    public void announce(String group, String langKey, Object... placeholders) {
        this.publish(join("A" + FIELD + (group == null ? "*" : group) + FIELD + langKey, placeholders));
    }

    public void freeze(UUID player, boolean frozen) {
        this.publish(join("F", player, frozen ? "1" : "0"));
    }

    public void moved(UUID player, String group) {
        this.elsewhere.remove(player);
        this.publish(join("G", player, group));
    }

    public void left(UUID player) {
        this.publish(join("L", player));
    }

    /** Игрока ждёт приз: сервер, где он сейчас, выдаст его. / A prize waits: the server the player is on will give it. */
    public void wake(UUID player) {
        this.publish(join("W", player));
    }

    public void action(String action, Object... values) {
        this.publish(join("E" + FIELD + action, values));
    }

    public void onAction(String action, java.util.function.Consumer<String[]> handler) {
        this.actions.put(action, handler);
    }

    // ------------------------------------------------------------------ shared data

    /** Подключить общие данные и загрузить их. / Register shared data and load it. */
    public void register(SharedMap<?> map) throws SQLException {
        this.shared.put(map.kind(), map);
        map.loadAll();
    }

    /** После обрыва связи: сверить всё. / After a lost connection: compare everything. */
    private void resync() {
        this.plugin.service().accounts().reloadAll();
        this.checkAll();
    }

    private void checkAll() {
        for (SharedMap<?> map : this.shared.values()) {
            try {
                map.check();
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("Network data (" + map.kind() + "): " + exception.getMessage());
            }
        }
    }

    // ------------------------------------------------------------------ what could not be saved

    private File outbox() {
        return new File(this.plugin.getDataFolder(), "data/network-outbox.txt");
    }

    /** База недоступна: вещь игрока пишется в файл и попадёт в базу, когда та вернётся. / The database is down: kept in a file until it returns. */
    @Override
    public synchronized void later(String kind, String id, String data) {
        String line = kind + FIELD + id + FIELD + Base64.getEncoder().encodeToString(data.getBytes(StandardCharsets.UTF_8)) + "\n";
        try {
            File file = this.outbox();
            file.getParentFile().mkdirs();
            Files.writeString(file.toPath(), line, StandardCharsets.UTF_8, java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.APPEND);
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().log(Level.SEVERE, "Could not keep network data: " + line, exception);
        }
    }

    private synchronized void sendOutbox() throws SQLException {
        File file = this.outbox();
        if (!file.isFile()) {
            return;
        }
        List<String> left = new ArrayList<>();
        SQLException failed = null;
        try {
            for (String line : Files.readAllLines(file.toPath(), StandardCharsets.UTF_8)) {
                String[] parts = line.split(String.valueOf(FIELD));
                if (parts.length != 3) {
                    continue;
                }
                try {
                    if (failed != null) {
                        throw failed;
                    }
                    this.storage().sharedInsert(parts[0], parts[1], System.currentTimeMillis() << 16, new String(Base64.getDecoder().decode(parts[2]), StandardCharsets.UTF_8));
                    SharedMap<?> map = this.shared.get(parts[0]);
                    if (map != null) {
                        map.refresh(parts[1]);
                    }
                    this.publish(join("S", parts[0], parts[1]));
                } catch (SQLException exception) {
                    failed = exception;
                    left.add(line);
                }
            }
            if (left.isEmpty()) {
                Files.delete(file.toPath());
            } else {
                Files.write(file.toPath(), left, StandardCharsets.UTF_8);
            }
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning("network-outbox.txt: " + exception.getMessage());
        }
        if (failed != null) {
            throw failed;
        }
    }

    // ------------------------------------------------------------------ servers of the network

    private String key() {
        return this.name.toLowerCase(Locale.ROOT);
    }

    /** Общее время сети: часы базы, поэтому таймеры торгов совпадают на всех серверах. / The network time: the database clock. */
    public long now() {
        return System.currentTimeMillis() + this.offset;
    }

    /** На сколько часы этого сервера отстают от базы (мс). / How far this server's clock is behind the database (ms). */
    public long clockOffset() {
        return this.offset;
    }

    public boolean sameName() {
        return this.sameName;
    }

    /** Все серверы за последние сутки, и выключенные. / All servers of the last day, stopped ones too. */
    public List<Peer> known() {
        return List.copyOf(this.peers.values());
    }

    public boolean alive(Peer peer) {
        return peer.seen() > this.now() - ALIVE;
    }

    /** Живые серверы сети, кроме этого. / Live servers of the network except this one. */
    public List<Peer> peers() {
        long border = this.now() - ALIVE;
        return this.peers.values().stream().filter(peer -> peer.seen() > border).toList();
    }

    /** Есть ли миры этой карты на этом сервере. / Whether this server has the map's worlds. */
    public boolean hosts(String group) {
        return this.maps().stream().anyMatch(group::equalsIgnoreCase);
    }

    private List<String> maps() {
        List<String> out = new ArrayList<>();
        for (org.bukkit.World world : Bukkit.getWorlds()) {
            String group = this.plugin.service().groups().groupOf(world.getName());
            if (!out.contains(group) && !group.equalsIgnoreCase("default")) {
                out.add(group);
            }
        }
        return out;
    }

    /** Игроков на карте на других серверах. / Players on a map on the other servers. */
    public int online(String group) {
        int total = 0;
        for (Peer peer : this.peers()) {
            total += peer.online().getOrDefault(group.toLowerCase(Locale.ROOT), 0);
        }
        return total;
    }

    /** Игрок сейчас на другом сервере сети. / The player is on another server of the network now. */
    public boolean elsewhere(UUID uuid) {
        return Bukkit.getPlayer(uuid) == null && this.elsewhere.containsKey(uuid);
    }

    /** Карта игрока, который сейчас на другом сервере; null — его там нет. / The map of a player on another server; null — they aren't there. */
    public String mapOf(UUID uuid) {
        return this.elsewhere(uuid) ? this.elsewhere.get(uuid) : null;
    }

    private void beatLoop() {
        boolean failed = false;
        long nextCheck = System.currentTimeMillis() + 30_000L;
        while (this.messenger != null && !Thread.currentThread().isInterrupted()) {
            try {
                this.beat();
                this.sendOutbox();
                if (System.currentTimeMillis() > nextCheck) {
                    nextCheck = System.currentTimeMillis() + 30_000L;
                    this.checkAll();
                }
                failed = false;
            } catch (SQLException | RuntimeException exception) {
                if (!failed && this.messenger != null) {
                    this.plugin.getLogger().warning("Network heartbeat: " + exception.getMessage());
                }
                failed = true;
            }
            try {
                Thread.sleep(BEAT);
            } catch (InterruptedException interrupted) {
                return;
            }
        }
    }

    private void beat() throws SQLException {
        long before = System.currentTimeMillis();
        long clock = this.storage().clock();
        long after = System.currentTimeMillis();
        this.offset = clock - (before + after) / 2;
        Map<String, Integer> online = new java.util.TreeMap<>();
        List<String> players = new ArrayList<>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            online.merge(this.plugin.service().groupOf(player.getUniqueId()).toLowerCase(Locale.ROOT), 1, Integer::sum);
            players.add(player.getUniqueId() + "=" + this.plugin.service().groupOf(player.getUniqueId()));
        }
        String data = String.join("\t", this.name, this.instance, String.valueOf(this.now()), this.plugin.getDescription().getVersion(), String.join(",", this.maps()),
                String.join(",", online.entrySet().stream().map(e -> e.getKey() + "=" + e.getValue()).toList()), String.join(",", players), this.currencies());
        Rows.Shared mine = this.storage().sharedGet(SERVERS, this.key());
        if (mine == null) {
            this.storage().sharedInsert(SERVERS, this.key(), 1, data);
        } else {
            Peer other = peer(mine.data());
            boolean clash = other != null && !other.instance().equals(this.instance) && other.seen() > this.now() - ALIVE;
            // чужая запись под нашим именем обновляется — второй сервер с тем же именем / someone keeps updating our name — a second server uses it
            if (clash && this.lastBeat > 0 && other.seen() > this.lastBeat) {
                if (!this.sameName) {
                    this.plugin.getLogger().severe(this.plugin.lang().server("log-network-same-name", "%server%", this.name));
                }
                this.sameName = true;
            } else if (!clash && this.sameName && this.lastBeat > 0) {
                this.sameName = false;
            }
            this.storage().sharedUpdate(SERVERS, this.key(), mine.version(), mine.version() + 1, data);
        }
        this.lastBeat = this.now();
        Map<String, Peer> read = new java.util.TreeMap<>();
        Map<UUID, String> there = new java.util.HashMap<>();
        for (Map.Entry<String, Rows.Shared> row : this.storage().sharedAll(SERVERS).entrySet()) {
            Peer peer = peer(row.getValue().data());
            if (peer == null || peer.instance().equals(this.instance)) {
                continue;
            }
            if (peer.seen() < this.now() - 86_400_000L) {
                this.storage().sharedDelete(SERVERS, row.getKey(), row.getValue().version()); // сервера давно нет / the server is long gone
                continue;
            }
            read.put(row.getKey(), peer);
            if (peer.seen() > this.now() - ALIVE) {
                there.putAll(peer.players());
            }
        }
        this.peers = read;
        this.elsewhere.keySet().removeIf(uuid -> !there.containsKey(uuid));
        there.forEach(this.elsewhere::put);
        if (this.plugin.settings().networkRunGlobalTasks) {
            long until = this.now() + ALIVE;
            this.leaderUntil = this.lease("global", ALIVE) ? until : 0;
        }
    }

    /** Валюты сервера: должны совпадать на всех. / The server's currencies: must be the same everywhere. */
    public String currencies() {
        return String.join(",", new java.util.TreeSet<>(this.plugin.service().currencyManager().ids()));
    }

    /** Карты, миры которых есть на этом сервере. / The maps whose worlds are on this server. */
    public List<String> ownMaps() {
        return this.maps();
    }

    private static Peer peer(String data) {
        String[] parts = data.split("\t", -1);
        if (parts.length < 7) {
            return null;
        }
        try {
            Map<String, Integer> online = new java.util.TreeMap<>();
            for (String part : parts[5].split(",")) {
                int eq = part.lastIndexOf('=');
                if (eq > 0) {
                    online.put(part.substring(0, eq), Integer.parseInt(part.substring(eq + 1)));
                }
            }
            Map<UUID, String> players = new java.util.HashMap<>();
            for (String part : parts[6].split(",")) {
                int eq = part.indexOf('=');
                if (eq > 0) {
                    players.put(UUID.fromString(part.substring(0, eq)), part.substring(eq + 1));
                }
            }
            return new Peer(parts[0], parts[1], Long.parseLong(parts[2]), parts[3], parts[4].isBlank() ? List.of() : List.of(parts[4].split(",")), online, players, parts.length > 7 ? parts[7] : "");
        } catch (RuntimeException exception) {
            return null;
        }
    }

    // ------------------------------------------------------------------ one server does the job

    /**
     * Общие задачи (налоги, лотерея) делает один сервер. Он выбирается сам; выключится — его место займёт другой.
     * Shared jobs (taxes, lottery) are done by one server. It is chosen by itself; if it stops, another one takes over.
     */
    public boolean leader() {
        return this.now() < this.leaderUntil;
    }

    /** Занять работу на ttl мс; true — она наша. / Take a job for ttl ms; true — it is ours. */
    public boolean lease(String job, long ttl) {
        try {
            for (int i = 0; i < 5; i++) {
                Rows.Shared row = this.storage().sharedGet("lease", job);
                String data = this.instance + ";" + (this.now() + ttl);
                if (row == null) {
                    if (this.storage().sharedInsert("lease", job, 1, data)) {
                        return true;
                    }
                    continue;
                }
                String[] parts = row.data().split(";");
                if (!parts[0].equals(this.instance) && Long.parseLong(parts[1]) > this.now()) {
                    return false;
                }
                if (this.storage().sharedUpdate("lease", job, row.version(), row.version() + 1, data)) {
                    return true;
                }
            }
        } catch (SQLException | RuntimeException exception) {
            this.plugin.getLogger().warning("network: " + exception.getMessage());
        }
        return false;
    }

    private void release(String job) throws SQLException {
        Rows.Shared row = this.storage().sharedGet("lease", job);
        if (row != null && row.data().startsWith(this.instance + ";")) {
            this.storage().sharedDelete("lease", job, row.version());
        }
    }
}

package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.storage.Database;
import com.igrobar.ibeconomy.storage.Storage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 1.6.0: свежая копия файлов плагина в самой базе MySQL: кто копирует только базу, не теряет кланы, аукцион, магазины, голограммы и настройки.
 * Пишутся только изменившиеся файлы. Пароли, токены и вебхуки в базу не попадают. У каждой папки плагина своя копия с номером: новая
 * установка или другая папка никогда не затирает чужую.
 * 1.6.0: a fresh copy of the plugin's files in the MySQL database itself: whoever backs up the database alone doesn't lose clans, the auction,
 * shops, holograms and settings. Only changed files are written. Passwords, tokens and webhooks don't get into the database. Every plugin
 * folder has its own numbered copy: a new install or another folder never overwrites someone else's.
 */
public final class MysqlFiles {
    static final String ID = "data/mysql-files.id";
    /** Что стоит вместо пароля. / What stands instead of a password. */
    static final String HIDDEN = "\"<hidden>\"";
    private static final long BIGGEST = 16L * 1024 * 1024;
    private static final Pattern SECRET = Pattern.compile("^(\\s*(?:[\\w-]*-)?(?:password|token|secret|webhook|webhook-url|api-key):[ \\t]+)(\\S.*)$", Pattern.CASE_INSENSITIVE);

    /** Копия в базе: чья, когда менялась, сколько файлов. / A copy in the database: whose, when it changed, how many files. */
    public record Copy(String server, long at, int files) {
    }

    private final IBEconomy plugin;
    private final Map<String, String> known = new HashMap<>();
    private final Map<String, long[]> seen = new HashMap<>();
    private final Set<String> tooBig = new HashSet<>();
    private volatile List<Copy> last = List.of();
    private String loaded = "";
    private boolean table;

    public MysqlFiles(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private Storage storage() {
        return this.plugin.service() == null ? null : this.plugin.service().accounts().storage();
    }

    public boolean mysql() {
        Storage storage = this.storage();
        return storage != null && storage.database().type() == Database.Type.MYSQL;
    }

    public boolean on() {
        return this.mysql() && this.plugin.getConfig().getBoolean("backups.files-in-mysql", true);
    }

    private String table() throws SQLException {
        String name = this.storage().prefix() + "files";
        if (!this.table) {
            this.storage().database().with(connection -> {
                try (Statement statement = connection.createStatement()) {
                    statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + name + " (server VARCHAR(80) NOT NULL, path VARCHAR(160) NOT NULL, "
                            + "updated BIGINT NOT NULL, size BIGINT NOT NULL, hash VARCHAR(40) NOT NULL, data MEDIUMTEXT, PRIMARY KEY (server, path)) "
                            + "ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_bin");
                }
                return null;
            });
            this.table = true;
        }
        return name;
    }

    private String server() {
        String name = this.plugin.settings().networkEnabled ? this.plugin.settings().networkServerName : "";
        name = name == null ? "" : name.replaceAll("[^A-Za-z0-9_.-]", "_");
        return name.isBlank() ? "server" : name.length() > 40 ? name.substring(0, 40) : name;
    }

    // ------------------------------------------------------------------ writing

    /** Дописать изменившееся; в фоне или при выключении. Сколько файлов в копии. / Write what has changed; in the background or on shutdown. How many files the copy has. */
    public synchronized int sync() throws SQLException, IOException {
        String table = this.table();
        File root = this.plugin.getDataFolder();
        File mark = new File(root, ID);
        String[] own = mark.isFile() ? Files.readString(mark.toPath(), StandardCharsets.UTF_8).trim().split("\\s+") : new String[0];
        boolean fresh = own.length < 3 || !own[0].matches("[0-9a-f]{6}");
        String id = fresh ? number() : own[0];
        String key = this.server() + "-" + id;
        long there = this.stamp(table, key);
        if (there != 0 && !String.valueOf(there).equals(own[1]) && !String.valueOf(there).equals(own[2])) {
            // копию писал кто-то другой, либо базу или папку вернули из старой копии: ту не трогаем, начинаем свою
            // someone else wrote that copy, or the database or the folder was rolled back: it is left alone, a new one is started
            this.plugin.getLogger().info(this.plugin.lang().server("log-mysql-files-other", "%server%", key));
            id = number();
            key = this.server() + "-" + id;
            there = 0;
        }
        if (!key.equals(this.loaded) || there == 0) {
            this.known.clear();
            this.seen.clear();
            this.load(table, key);
            this.loaded = key;
        }
        if (fresh) {
            this.hint(key);
        }
        long packet = this.packet();
        Map<String, byte[]> changed = new HashMap<>();
        Map<String, long[]> looked = new HashMap<>();
        Set<String> present = new HashSet<>();
        List<Path> all;
        try (Stream<Path> walk = Files.walk(root.toPath())) {
            all = walk.filter(Files::isRegularFile).toList();
        }
        for (Path file : all) {
            String path = root.toPath().relativize(file).toString().replace(File.separatorChar, '/');
            if (!wanted(path)) {
                continue;
            }
            try {
                long[] now = {Files.size(file), Files.getLastModifiedTime(file).toMillis()};
                long[] before = this.seen.get(path);
                if (before != null && before[0] == now[0] && before[1] == now[1]) {
                    if (this.known.containsKey(path)) {
                        present.add(path);
                    }
                    continue;
                }
                if (now[0] > BIGGEST) {
                    this.big(path);
                    continue;
                }
                byte[] bytes = Files.readAllBytes(file);
                looked.put(path, now);
                if (path.startsWith("lang/") && this.stock(path, bytes)) {
                    continue; // тексты плагина без правок и так есть в jar / the plugin's own untouched texts are in the jar anyway
                }
                if (com.igrobar.ibeconomy.config.ConfigFiles.isConfig(path)) {
                    bytes = hide(new String(bytes, StandardCharsets.UTF_8)).getBytes(StandardCharsets.UTF_8);
                }
                if (hash(bytes).equals(this.known.get(path))) {
                    present.add(path);
                    continue;
                }
                byte[] packed = pack(bytes);
                if (packed.length + 4096L > packet) {
                    this.big(path);
                    continue;
                }
                present.add(path);
                changed.put(path, bytes);
            } catch (java.nio.file.NoSuchFileException exception) {
                // файл только что заменили новым / the file has just been replaced with a new one
                if (this.known.containsKey(path)) {
                    present.add(path);
                }
            }
        }
        List<String> gone = this.known.keySet().stream().filter(path -> !present.contains(path)).toList();
        if (!changed.isEmpty() || !gone.isEmpty() || there == 0) {
            long next = Math.max(System.currentTimeMillis(), there + 1);
            this.mark(mark, id, there, next); // сначала у себя: сбой между двумя записями не примут за чужую копию / here first: a failure between the two isn't taken for another copy
            this.write(table, key, changed, gone, next, present.size());
            this.mark(mark, id, next, next);
            for (Map.Entry<String, byte[]> one : changed.entrySet()) {
                this.known.put(one.getKey(), hash(one.getValue()));
            }
            gone.forEach(this.known::remove);
        }
        this.seen.putAll(looked);
        this.seen.keySet().removeIf(path -> !new File(root, path).isFile());
        return present.size();
    }

    private void write(String table, String key, Map<String, byte[]> changed, List<String> gone, long now, int files) throws SQLException {
        String sql = "INSERT INTO " + table + " (server, path, updated, size, hash, data) VALUES (?, ?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE updated = VALUES(updated), size = VALUES(size), hash = VALUES(hash), data = VALUES(data)";
        this.storage().database().with(connection -> {
            connection.setAutoCommit(false);
            try (PreparedStatement put = connection.prepareStatement(sql); PreparedStatement drop = connection.prepareStatement("DELETE FROM " + table + " WHERE server = ? AND path = ?")) {
                for (Map.Entry<String, byte[]> one : changed.entrySet()) {
                    this.row(put, key, one.getKey(), now, one.getValue().length, hash(one.getValue()), new String(pack(one.getValue()), StandardCharsets.US_ASCII));
                }
                for (String path : gone) {
                    drop.setString(1, key);
                    drop.setString(2, path);
                    drop.executeUpdate();
                }
                this.row(put, key, "", now, files, this.plugin.getDescription().getVersion(), null);
                connection.commit();
            } catch (IOException exception) {
                connection.rollback();
                throw new SQLException(exception);
            } catch (SQLException | RuntimeException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
            return null;
        });
    }

    private void row(PreparedStatement put, String key, String path, long now, long size, String hash, String data) throws SQLException {
        put.setString(1, key);
        put.setString(2, path);
        put.setLong(3, now);
        put.setLong(4, size);
        put.setString(5, hash);
        put.setString(6, data);
        put.executeUpdate();
    }

    private void mark(File file, String id, long before, long now) throws IOException {
        file.getParentFile().mkdirs();
        com.igrobar.ibeconomy.config.ConfigUpgrade.write(file.toPath(), id + "\n" + before + " " + now + "\n");
    }

    private void load(String table, String key) throws SQLException {
        this.storage().database().with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT path, hash FROM " + table + " WHERE server = ? AND path <> ''")) {
                statement.setString(1, key);
                try (ResultSet rows = statement.executeQuery()) {
                    while (rows.next()) {
                        this.known.put(rows.getString(1), rows.getString(2));
                    }
                }
            }
            return null;
        });
    }

    private long stamp(String table, String key) throws SQLException {
        return this.storage().database().with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT updated FROM " + table + " WHERE server = ? AND path = ''")) {
                statement.setString(1, key);
                try (ResultSet rows = statement.executeQuery()) {
                    return rows.next() ? rows.getLong(1) : 0L;
                }
            }
        });
    }

    private long packet() throws SQLException {
        return this.storage().database().with(connection -> {
            try (Statement statement = connection.createStatement(); ResultSet rows = statement.executeQuery("SELECT @@max_allowed_packet")) {
                return rows.next() ? rows.getLong(1) : 1_048_576L;
            }
        });
    }

    private void big(String path) {
        if (this.tooBig.add(path)) {
            this.plugin.getLogger().warning(this.plugin.lang().server("log-mysql-files-big", "%file%", path));
        }
    }

    /** Новая папка, а в базе уже есть копия такого же сервера: подсказать, как вернуть. / A new folder while the database has a copy of such a server: hint how to bring it back. */
    private void hint(String own) throws SQLException {
        for (Copy copy : this.copies()) {
            if (!copy.server.equals(own) && copy.server.startsWith(this.server() + "-")) {
                this.plugin.getLogger().info(this.plugin.lang().server("log-mysql-files-found", "%server%", copy.server, "%time%", time(copy.at), "%count%", String.valueOf(copy.files)));
                return;
            }
        }
    }

    static boolean wanted(String path) {
        return FullBackup.wanted(path) && path.length() <= 160 && !path.equals(ID) && !path.endsWith(".log") && !path.equals("web-token.txt") && !path.equals("FILES.txt");
    }

    private boolean stock(String path, byte[] bytes) throws IOException {
        try (InputStream own = this.plugin.getResource(path)) {
            return own != null && java.util.Arrays.equals(own.readAllBytes(), bytes);
        }
    }

    // ------------------------------------------------------------------ bringing it back

    /** Все копии в базе, свежие первыми. / Every copy in the database, the freshest first. */
    public List<Copy> copies() throws SQLException {
        String table = this.table();
        List<Copy> list = this.storage().database().with(connection -> {
            List<Copy> found = new ArrayList<>();
            try (Statement statement = connection.createStatement(); ResultSet rows = statement.executeQuery("SELECT server, updated, size FROM " + table + " WHERE path = '' ORDER BY updated DESC")) {
                while (rows.next()) {
                    found.add(new Copy(rows.getString(1), rows.getLong(2), rows.getInt(3)));
                }
            }
            return found;
        });
        this.last = List.copyOf(list);
        return list;
    }

    /** Для подсказки по Tab: без обращения к базе. / For Tab hints: without asking the database. */
    public List<String> names() {
        return this.last.stream().map(Copy::server).toList();
    }

    /** Сложить копию в zip для возврата при запуске: деньги и всё, что в базе, не меняются. / Put a copy into a zip to bring back at the start: money and everything in the database stay as they are. */
    public File zip(String server) throws SQLException, IOException {
        String table = this.table();
        File root = this.plugin.getDataFolder();
        File file = new File(this.plugin.backups().folder(), "mysql-" + server.replaceAll("[^A-Za-z0-9_.-]", "_") + "-" + FullBackup.stamp() + ".zip");
        file.getParentFile().mkdirs();
        Map<String, String> found = this.storage().database().with(connection -> {
            Map<String, String> rows = new java.util.TreeMap<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT path, data FROM " + table + " WHERE server = ? AND path <> ''")) {
                statement.setString(1, server);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        rows.put(result.getString(1), result.getString(2));
                    }
                }
            }
            return rows;
        });
        if (found.isEmpty()) {
            throw new IOException(server + ": 0 files");
        }
        long stamp = this.stamp(table, server);
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(file.toPath()), StandardCharsets.UTF_8)) {
            for (Map.Entry<String, String> one : found.entrySet()) {
                byte[] bytes = unpack(one.getValue());
                if (com.igrobar.ibeconomy.config.ConfigFiles.isConfig(one.getKey())) {
                    File now = new File(root, "config.yml");
                    bytes = merge(new String(bytes, StandardCharsets.UTF_8), now.isFile() ? com.igrobar.ibeconomy.config.ConfigFiles.read(now) : "").getBytes(StandardCharsets.UTF_8);
                }
                entry(out, "files/" + one.getKey(), bytes);
            }
            String id = server.substring(server.lastIndexOf('-') + 1);
            entry(out, "files/" + ID, (id + "\n" + stamp + " " + stamp + "\n").getBytes(StandardCharsets.UTF_8));
            entry(out, FullBackup.ONLY_FILES, new byte[0]);
            entry(out, "backup.txt", ("IB Economy, MySQL: " + server + ", " + time(stamp) + ", files: " + found.size() + "\n").getBytes(StandardCharsets.UTF_8));
        } catch (IOException | RuntimeException exception) {
            Files.deleteIfExists(file.toPath());
            throw exception;
        }
        return file;
    }

    private static void entry(ZipOutputStream out, String name, byte[] bytes) throws IOException {
        out.putNextEntry(new ZipEntry(name));
        out.write(bytes);
        out.closeEntry();
    }

    public static String time(long at) {
        return new SimpleDateFormat("dd.MM.yyyy HH:mm").format(new Date(at));
    }

    // ------------------------------------------------------------------ text

    /** Пароли, токены и вебхуки config.yml не уходят в базу. / Passwords, tokens and webhooks of config.yml don't go to the database. */
    static String hide(String text) {
        String[] lines = text.split("\n", -1);
        for (int i = 0; i < lines.length; i++) {
            Matcher secret = SECRET.matcher(lines[i].endsWith("\r") ? lines[i].substring(0, lines[i].length() - 1) : lines[i]);
            if (secret.matches() && !lines[i].stripLeading().startsWith("#") && !empty(secret.group(2))) {
                lines[i] = secret.group(1) + HIDDEN + (lines[i].endsWith("\r") ? "\r" : "");
            }
        }
        return String.join("\n", lines);
    }

    private static boolean empty(String value) {
        String own = value.replaceAll("\\s+#.*$", "").trim();
        return own.isEmpty() || own.startsWith("#") || own.equals("\"\"") || own.equals("''") || own.equals("true") || own.equals("false") || own.matches("\\d{1,4}");
    }

    /** База и сеть остаются нынешними (с ними сервер уже работает), спрятанное берётся из нынешнего файла. / The database and the network stay as they are now (the server works with them already), what is hidden is taken from the present file. */
    static String merge(String old, String now) {
        String text = old;
        for (String section : List.of("storage", "network")) {
            int[] from = section(now, section);
            int[] to = section(text, section);
            if (from != null && to != null) {
                text = text.substring(0, to[0]) + now.substring(from[0], from[1]) + text.substring(to[1]);
            }
        }
        Map<String, String> values = new HashMap<>();
        walk(now, (path, line) -> {
            values.put(path, line.substring(line.indexOf(':') + 1).trim());
            return line;
        });
        return walk(text, (path, line) -> {
            if (!line.trim().endsWith(": " + HIDDEN)) {
                return line;
            }
            String value = values.getOrDefault(path, "\"\"");
            return line.substring(0, line.indexOf(':') + 1) + " " + (value.isEmpty() ? "\"\"" : value) + (line.endsWith("\r") ? "\r" : "");
        });
    }

    private static String walk(String text, java.util.function.BinaryOperator<String> each) {
        String[] lines = text.split("\n", -1);
        List<String> path = new ArrayList<>();
        List<Integer> indents = new ArrayList<>();
        for (int i = 0; i < lines.length; i++) {
            Matcher key = Pattern.compile("^( *)([\\w-]+):(?:\\s.*)?$").matcher(lines[i]);
            if (!key.matches()) {
                continue;
            }
            int indent = key.group(1).length();
            while (!indents.isEmpty() && indents.get(indents.size() - 1) >= indent) {
                indents.remove(indents.size() - 1);
                path.remove(path.size() - 1);
            }
            indents.add(indent);
            path.add(key.group(2));
            lines[i] = each.apply(String.join(".", path), lines[i]);
        }
        return String.join("\n", lines);
    }

    /** Где в тексте раздел: от «имя:» до последней строки с отступом. / Where the section is: from "name:" to the last indented line. */
    private static int[] section(String text, String name) {
        Matcher head = Pattern.compile("(?m)^" + name + ":.*$").matcher(text);
        if (!head.find()) {
            return null;
        }
        int end = head.end();
        int at = end;
        while (at < text.length()) {
            int start = at + 1;
            int stop = text.indexOf('\n', start);
            String line = text.substring(Math.min(start, text.length()), stop < 0 ? text.length() : stop);
            if (line.startsWith(" ") && !line.isBlank()) {
                end = stop < 0 ? text.length() : stop;
            } else if (!line.isBlank()) {
                break;
            }
            if (stop < 0) {
                break;
            }
            at = stop;
        }
        return new int[] {head.start(), end};
    }

    private static String number() {
        return String.format("%06x", ThreadLocalRandom.current().nextInt(0x1000000));
    }

    static String hash(byte[] bytes) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-1").digest(bytes));
        } catch (NoSuchAlgorithmException impossible) {
            throw new IllegalStateException(impossible);
        }
    }

    /** gzip + base64: одни латинские буквы, любая кодировка базы подходит. / gzip + base64: Latin letters only, any database charset will do. */
    static byte[] pack(byte[] bytes) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (GZIPOutputStream zip = new GZIPOutputStream(out)) {
            zip.write(bytes);
        }
        return Base64.getEncoder().encode(out.toByteArray());
    }

    static byte[] unpack(String text) throws IOException {
        try (GZIPInputStream zip = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(text)))) {
            return zip.readAllBytes();
        }
    }
}

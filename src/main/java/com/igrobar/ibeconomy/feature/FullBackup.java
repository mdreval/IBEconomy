package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.storage.Database;
import com.igrobar.ibeconomy.storage.Storage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * 1.6.0: полная копия одним zip: все таблицы базы (SQLite или MySQL — одинаково) и все файлы плагина. Возвращается при следующем запуске сервера: сначала
 * файлы, потом база, а нынешнее состояние перед этим тоже сохраняется.
 * 1.6.0: a full copy as one zip: every database table (SQLite or MySQL alike) and every file of the plugin. It is brought back at the next server start:
 * the files first, then the database; the present state is saved before that too.
 */
public final class FullBackup {
    public static final String PREFIX = "full-";
    private static final String ORDER = "restore.txt";
    private static final String BASE = "restore-database.txt";
    /** В zip только файлы (копия из MySQL): базу не трогать. / Only files are in the zip (a copy from MySQL): leave the database alone. */
    static final String ONLY_FILES = "only-files.txt";
    private static final long BIGGEST = 64L * 1024 * 1024;
    private static final int PAGE = 5000;

    private FullBackup() {
    }

    // ------------------------------------------------------------------ making a copy

    /** Сколько строк в каждой таблице; ключ files — сколько файлов. / How many rows every table has; the key files — how many files. */
    public static Map<String, Long> write(File zip, File root, Storage storage, int historyDays, String about) throws IOException, SQLException {
        Map<String, Long> counts = new LinkedHashMap<>();
        File part = new File(zip.getParentFile(), zip.getName() + ".part");
        zip.getParentFile().mkdirs();
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(part.toPath()), StandardCharsets.UTF_8)) {
            BufferedWriter text = new BufferedWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8));
            if (storage != null) {
                for (String table : Storage.TABLES) {
                    if (table.equals("sync")) {
                        continue; // переписка серверов сети, живёт минуты / messages between network servers, live for minutes
                    }
                    out.putNextEntry(new ZipEntry("database/" + table + ".tsv"));
                    counts.put(table, table(storage, table, historyDays, text));
                    text.flush();
                    out.closeEntry();
                }
            }
            counts.put("files", files(root, out));
            out.putNextEntry(new ZipEntry("backup.txt"));
            text.write(about + "\n" + counts + "\n\n"
                    + "Вернуть: /ibe restore " + zip.getName() + ", потом перезапустите сервер. / Bring back: /ibe restore " + zip.getName() + ", then restart the server.\n"
                    + "Внутри настройки с паролями и токенами — не отдавайте этот файл посторонним. / There are settings with passwords and tokens inside — don't give this file to strangers.\n");
            text.flush();
            out.closeEntry();
        } catch (IOException | SQLException | RuntimeException exception) {
            Files.deleteIfExists(part.toPath());
            throw exception;
        }
        Files.move(part.toPath(), zip.toPath(), StandardCopyOption.REPLACE_EXISTING);
        return counts;
    }

    private static long table(Storage storage, String table, int historyDays, BufferedWriter out) throws SQLException, IOException {
        String name = storage.prefix() + table;
        boolean paged = table.equals("transactions") || table.equals("records");
        long since = table.equals("transactions") && historyDays > 0 ? System.currentTimeMillis() - historyDays * 86_400_000L : 0;
        long last = -1;
        long total = 0;
        boolean header = false;
        while (true) {
            long after = last;
            List<String> lines = new ArrayList<>();
            boolean head = !header;
            // страницами: база не занята надолго, память не растёт / by pages: the database isn't busy for long, the memory doesn't grow
            long[] seen = storage.database().with(connection -> {
                long[] now = {after, 0};
                try (PreparedStatement statement = connection.prepareStatement("SELECT * FROM " + name + (paged ? " WHERE id > ?" + (since > 0 ? " AND time >= ?" : "") + " ORDER BY id LIMIT " + PAGE : ""))) {
                    if (paged) {
                        statement.setLong(1, after);
                        if (since > 0) {
                            statement.setLong(2, since);
                        }
                    }
                    try (ResultSet rows = statement.executeQuery()) {
                        ResultSetMetaData meta = rows.getMetaData();
                        int columns = meta.getColumnCount();
                        if (head) {
                            List<String> names = new ArrayList<>();
                            for (int i = 1; i <= columns; i++) {
                                names.add(meta.getColumnName(i));
                            }
                            lines.add(String.join("\t", names));
                        }
                        while (rows.next()) {
                            StringBuilder line = new StringBuilder();
                            for (int i = 1; i <= columns; i++) {
                                line.append(i == 1 ? "" : "\t").append(pack(rows.getString(i)));
                            }
                            lines.add(line.toString());
                            now[1]++;
                            if (paged) {
                                now[0] = rows.getLong("id");
                            }
                        }
                    }
                }
                return now;
            });
            header = true;
            for (String line : lines) {
                out.write(line);
                out.write('\n');
            }
            total += seen[1];
            last = seen[0];
            if (!paged || seen[1] < PAGE) {
                return total;
            }
        }
    }

    static String pack(String value) {
        return value == null ? "\\N" : value.replace("\\", "\\\\").replace("\t", "\\t").replace("\n", "\\n").replace("\r", "\\r");
    }

    static String unpack(String value) {
        if (value.equals("\\N")) {
            return null;
        }
        if (value.indexOf('\\') < 0) {
            return value;
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char one = value.charAt(i);
            if (one == '\\' && i + 1 < value.length()) {
                char next = value.charAt(++i);
                out.append(next == 't' ? '\t' : next == 'n' ? '\n' : next == 'r' ? '\r' : next);
            } else {
                out.append(one);
            }
        }
        return out.toString();
    }

    /** Всё, кроме самих копий и файла базы: её таблицы уже в копии. / Everything but the copies themselves and the database file: its tables are in the copy already. */
    static boolean wanted(String path) {
        return !path.startsWith("backups/") && !path.startsWith("data.db") && !path.endsWith(".tmp") && !path.endsWith(".part") && !path.endsWith(".lock");
    }

    private static long files(File root, ZipOutputStream out) throws IOException {
        long count = 0;
        List<Path> all;
        try (Stream<Path> walk = Files.walk(root.toPath())) {
            all = walk.filter(Files::isRegularFile).toList();
        }
        for (Path file : all) {
            String path = root.toPath().relativize(file).toString().replace(File.separatorChar, '/');
            try {
                if (!wanted(path) || Files.size(file) > BIGGEST) {
                    continue;
                }
                byte[] bytes = Files.readAllBytes(file);
                out.putNextEntry(new ZipEntry("files/" + path));
                out.write(bytes);
                out.closeEntry();
                count++;
            } catch (java.nio.file.NoSuchFileException exception) {
                // файл только что заменили новым / the file has just been replaced with a new one
            }
        }
        return count;
    }

    // ------------------------------------------------------------------ bringing it back

    /** Копия цела и сделана плагином. / The copy is whole and made by the plugin. */
    public static boolean good(File zip) {
        try (ZipFile file = new ZipFile(zip, StandardCharsets.UTF_8)) {
            return file.getEntry("backup.txt") != null && (file.getEntry("database/balances.tsv") != null || file.getEntry(ONLY_FILES) != null);
        } catch (IOException exception) {
            return false;
        }
    }

    /** Вернуть при следующем запуске; null — передумали. / Bring back at the next start; null — changed one's mind. */
    public static void order(File root, String zip) throws IOException {
        File order = new File(root, "backups/" + ORDER);
        if (zip == null) {
            Files.deleteIfExists(order.toPath());
        } else {
            Files.writeString(order.toPath(), zip, StandardCharsets.UTF_8);
        }
    }

    public static boolean ordered(File root) {
        return new File(root, "backups/" + ORDER).isFile();
    }

    /** Самое начало запуска: файлы. / The very start: the files. */
    public static void files(File root, Logger log) {
        File order = new File(root, "backups/" + ORDER);
        if (!order.isFile()) {
            return;
        }
        try {
            File zip = new File(root, "backups/" + Files.readString(order.toPath(), StandardCharsets.UTF_8).trim());
            Files.delete(order.toPath()); // одна попытка: сбой не повторяется при каждом запуске / one try: a failure isn't repeated on every start
            if (!good(zip)) {
                log.severe("Restore: " + zip.getName() + " is broken or missing, nothing was changed.");
                return;
            }
            File before = new File(root, "backups/before-restore-files-" + stamp() + ".zip");
            try {
                write(before, root, null, 0, "Files before the restore of " + zip.getName());
            } catch (SQLException impossible) {
                throw new IOException(impossible);
            }
            int count = 0;
            boolean base;
            Set<String> data = new HashSet<>();
            try (ZipFile file = new ZipFile(zip, StandardCharsets.UTF_8)) {
                base = file.getEntry(ONLY_FILES) == null;
                Enumeration<? extends ZipEntry> entries = file.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry entry = entries.nextElement();
                    if (entry.isDirectory() || !entry.getName().startsWith("files/")) {
                        continue;
                    }
                    String path = entry.getName().substring(6);
                    Path target = root.toPath().resolve(path).normalize();
                    if (!target.startsWith(root.toPath().normalize()) || !wanted(path)) {
                        continue;
                    }
                    data.add(path);
                    Files.createDirectories(target.getParent());
                    try (InputStream in = file.getInputStream(entry)) {
                        Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
                    }
                    count++;
                }
            }
            // данные, появившиеся позже копии, не смешиваются со старыми / data that appeared after the copy isn't mixed with the old one
            File[] later = new File(root, "data").listFiles(File::isFile);
            for (File one : later == null ? new File[0] : later) {
                if (!data.contains("data/" + one.getName())) {
                    Files.deleteIfExists(one.toPath());
                }
            }
            if (base) {
                Files.writeString(new File(root, "backups/" + BASE).toPath(), zip.getName(), StandardCharsets.UTF_8);
            }
            log.info("Restore: " + count + " files were brought back from " + zip.getName() + "; how it was: backups/" + before.getName());
        } catch (IOException exception) {
            log.log(java.util.logging.Level.SEVERE, "Restore: the files were not brought back", exception);
        }
    }

    /** База открыта: таблицы. / The database is open: the tables. */
    public static void database(File root, Storage storage, Logger log) {
        File order = new File(root, "backups/" + BASE);
        if (!order.isFile()) {
            return;
        }
        try {
            File zip = new File(root, "backups/" + Files.readString(order.toPath(), StandardCharsets.UTF_8).trim());
            Files.delete(order.toPath());
            File before = new File(root, "backups/before-restore-" + stamp() + ".zip");
            write(before, root, storage, 0, "Everything before the restore of " + zip.getName());
            Map<String, Long> done = tables(zip, storage);
            log.info("Restore: the database was brought back from " + zip.getName() + ": " + done + "; how it was: backups/" + before.getName());
        } catch (IOException | SQLException exception) {
            log.log(java.util.logging.Level.SEVERE, "Restore: the database was not brought back, it is as it was", exception);
        }
    }

    /** Одной операцией: либо вся база из копии, либо всё как было. / In one transaction: either the whole database of the copy, or everything as it was. */
    static Map<String, Long> tables(File zip, Storage storage) throws IOException, SQLException {
        Map<String, Long> done = new LinkedHashMap<>();
        IOException[] failed = {null};
        try (ZipFile file = new ZipFile(zip, StandardCharsets.UTF_8)) {
            storage.database().with(connection -> {
                boolean auto = connection.getAutoCommit();
                connection.setAutoCommit(false);
                try {
                    for (String table : Storage.TABLES) {
                        ZipEntry entry = file.getEntry("database/" + table + ".tsv");
                        if (entry == null) {
                            continue;
                        }
                        String name = storage.prefix() + table;
                        Set<String> known = new HashSet<>();
                        try (Statement statement = connection.createStatement(); ResultSet rows = statement.executeQuery("SELECT * FROM " + name + " WHERE 1 = 0")) {
                            for (int i = 1; i <= rows.getMetaData().getColumnCount(); i++) {
                                known.add(rows.getMetaData().getColumnName(i).toLowerCase(java.util.Locale.ROOT));
                            }
                        }
                        try (Statement statement = connection.createStatement()) {
                            statement.executeUpdate("DELETE FROM " + name);
                        }
                        done.put(table, insert(connection, name, known, file.getInputStream(entry)));
                    }
                    connection.commit();
                } catch (IOException exception) {
                    connection.rollback();
                    failed[0] = exception;
                } catch (SQLException | RuntimeException exception) {
                    connection.rollback();
                    throw exception;
                } finally {
                    connection.setAutoCommit(auto);
                }
                return null;
            });
        }
        if (failed[0] != null) {
            throw failed[0];
        }
        return done;
    }

    private static long insert(java.sql.Connection connection, String name, Set<String> known, InputStream in) throws IOException, SQLException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String head = reader.readLine();
            if (head == null) {
                return 0;
            }
            String[] columns = head.split("\t");
            List<Integer> use = new ArrayList<>();
            List<String> names = new ArrayList<>();
            for (int i = 0; i < columns.length; i++) {
                if (known.contains(columns[i].toLowerCase(java.util.Locale.ROOT)) && columns[i].matches("\\w+")) {
                    use.add(i);
                    names.add(columns[i]);
                }
            }
            long count = 0;
            try (PreparedStatement statement = connection.prepareStatement("INSERT INTO " + name + " (" + String.join(", ", names) + ") VALUES (" + String.join(", ", java.util.Collections.nCopies(names.size(), "?")) + ")")) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("\t", -1);
                    if (parts.length != columns.length) {
                        throw new IOException(name + ": broken line " + (count + 1));
                    }
                    for (int i = 0; i < use.size(); i++) {
                        statement.setString(i + 1, unpack(parts[use.get(i)]));
                    }
                    statement.addBatch();
                    if (++count % 1000 == 0) {
                        statement.executeBatch();
                    }
                }
                statement.executeBatch();
            }
            return count;
        }
    }

    static String stamp() {
        return new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
    }

    /** Для подсказки типа базы в копии. / The database type named in the copy. */
    static String kind(Storage storage) {
        return storage.database().type() == Database.Type.MYSQL ? "MySQL" : "SQLite";
    }
}

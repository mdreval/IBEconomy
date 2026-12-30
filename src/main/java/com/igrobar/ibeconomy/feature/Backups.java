package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.storage.Rows;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/** Резервные копии в plugins/IBEconomy/backups/: балансы в CSV и полная копия в zip (1.6.0). / Backups: balances in CSV and a full copy in zip (1.6.0). */
public final class Backups {
    private final IBEconomy plugin;

    public Backups(IBEconomy plugin) {
        this.plugin = plugin;
    }

    public File folder() {
        return new File(this.plugin.getDataFolder(), "backups");
    }

    /** Сохранить все балансы (вызывать в фоне). Возвращает файл. / Save all balances (call in background). */
    public File export() throws SQLException, IOException {
        this.plugin.service().accounts().flush();
        List<Rows.Balance> rows = this.plugin.service().accounts().storage().allBalances();
        File folder = this.folder();
        folder.mkdirs();
        File file = new File(folder, "balances-" + new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date()) + ".csv");
        try (PrintWriter writer = new PrintWriter(file, StandardCharsets.UTF_8)) {
            writer.println("uuid,currency,group,balance");
            for (Rows.Balance row : rows) {
                writer.println(row.uuid() + "," + row.currency() + "," + row.group() + "," + row.balance().toPlainString());
            }
        }
        this.prune();
        return file;
    }

    /** 1.6.0: полная копия: база и все файлы. / A full copy: the database and every file. */
    public synchronized File full() throws SQLException, IOException {
        this.plugin.service().accounts().flush();
        File file = new File(this.folder(), FullBackup.PREFIX + FullBackup.stamp() + ".zip");
        var storage = this.plugin.service().accounts().storage();
        FullBackup.write(file, this.plugin.getDataFolder(), storage, this.plugin.getConfig().getInt("backups.history-days", 30),
                "IB Economy " + this.plugin.getDescription().getVersion() + ", " + new Date() + ", " + FullBackup.kind(storage));
        this.prune();
        return file;
    }

    public boolean fullOn() {
        return this.plugin.getConfig().getBoolean("backups.full", true);
    }

    /** Когда сделана последняя копия: перезапуски сервера её не откладывают. / When the last copy was made: server restarts don't put it off. */
    public long lastAt() {
        File[] files = this.folder().listFiles((dir, name) -> name.startsWith(this.fullOn() ? FullBackup.PREFIX : "balances-"));
        return files == null ? 0 : Arrays.stream(files).mapToLong(File::lastModified).max().orElse(0);
    }

    private void prune() {
        this.prune("balances-", ".csv", this.plugin.settings().backupKeep);
        this.prune(FullBackup.PREFIX, ".zip", Math.max(1, this.plugin.getConfig().getInt("backups.full-keep", 5)));
    }

    private void prune(String start, String end, int keep) {
        File[] files = this.folder().listFiles((dir, name) -> name.startsWith(start) && name.endsWith(end));
        if (files == null || files.length <= keep) {
            return;
        }
        Arrays.sort(files, Comparator.comparing(File::getName));
        for (int i = 0; i < files.length - keep; i++) {
            files[i].delete();
        }
    }

    public List<String> names() {
        List<String> names = new ArrayList<>();
        File[] files = this.folder().listFiles((dir, name) -> name.endsWith(".csv") || name.endsWith(".zip") && !name.startsWith("before-restore-files-"));
        if (files != null) {
            Arrays.sort(files, Comparator.comparingLong(File::lastModified).reversed());
            for (File file : files) {
                names.add(file.getName());
            }
        }
        return names;
    }

    public static List<Rows.Balance> read(File file) throws IOException {
        List<Rows.Balance> rows = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(file.toPath(), StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    try {
                        rows.add(new Rows.Balance(UUID.fromString(parts[0]), parts[1], parts[2], new BigDecimal(parts[3])));
                    } catch (IllegalArgumentException ignored) {
                        // плохая строка
                    }
                }
            }
        }
        return rows;
    }
}

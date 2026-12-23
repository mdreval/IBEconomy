package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

/**
 * 1.4.4: сколько игрок не заходил — для очистки приватов и домов. / How long a player has been away — for cleanups.
 */
final class Inactivity {
    static final long DAY = 86_400_000L;

    private Inactivity() {
    }

    /**
     * Когда игрок был в игре последний раз (мс); в сети — сейчас; неизвестно — 0 (такого не трогаем).
     * When the player was last seen (ms); online — now; unknown — 0 (never touched).
     */
    static long lastSeen(UUID uuid) {
        if (uuid == null) {
            return 0L;
        }
        if (Bukkit.getPlayer(uuid) != null) {
            return System.currentTimeMillis();
        }
        long elsewhere = 0L;
        IBEconomy plugin = org.bukkit.plugin.java.JavaPlugin.getPlugin(IBEconomy.class);
        if (plugin.network() != null) {
            // 1.5.2: игрок мог играть на другом сервере сети — тогда он не «пропал» / the player may play on another server — then they aren't away
            if (plugin.network().elsewhere(uuid)) {
                return System.currentTimeMillis();
            }
            try {
                var row = plugin.service().accounts().storage().loadPlayer(uuid);
                elsewhere = row == null ? 0L : row.lastSeen();
            } catch (java.sql.SQLException exception) {
                return System.currentTimeMillis(); // не знаем — не трогаем / unknown — never touched
            }
        }
        OfflinePlayer player = Bukkit.getOfflinePlayer(uuid);
        long seen = 0L;
        try {
            // Paper: getLastSeen — и выход из игры, не только вход / Paper: getLastSeen counts the logout too
            Object value = player.getClass().getMethod("getLastSeen").invoke(player);
            if (value instanceof Long time) {
                seen = time;
            }
        } catch (ReflectiveOperationException | RuntimeException | LinkageError ignored) {
            // не Paper / not Paper
        }
        return Math.max(elsewhere, Math.max(seen, player.getLastPlayed()));
    }

    /** Не заходил не меньше days дней (неизвестно — false). / Away for at least days days (unknown — false). */
    static boolean away(UUID uuid, long days) {
        long seen = lastSeen(uuid);
        return seen > 0 && System.currentTimeMillis() - seen >= days * DAY;
    }

    /** Сколько полных дней не заходил. / Full days away. */
    static long daysAway(UUID uuid) {
        long seen = lastSeen(uuid);
        return seen <= 0 ? -1 : (System.currentTimeMillis() - seen) / DAY;
    }

    /** Запись в файл отчёта plugins/IBEconomy/cleanup/<name>.log. / Append to the cleanup report file. */
    static void report(File dataFolder, String name, List<String> lines) {
        if (lines.isEmpty()) {
            return;
        }
        File folder = new File(dataFolder, "cleanup");
        folder.mkdirs();
        try {
            Files.write(new File(folder, name + ".log").toPath(), lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException ignored) {
            // отчёт не важнее очистки / the report is not more important than the cleanup
        }
    }
}

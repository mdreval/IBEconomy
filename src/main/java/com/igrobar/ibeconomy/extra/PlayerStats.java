package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;

/**
 * Статистика игроков по картам (1.4.0) для голограмм-топов: выполненные задания (quests) и проданные на аукционе лоты
 * (auction). Хранится в данных игрока: stat_<вид>_<карта> = "месяц:за месяц:всего".
 * Per-map player stats (1.4.0) for top holograms: quests done and auction lots sold.
 * Kept in the player's data: stat_<kind>_<map> = "month:this month:total".
 */
public final class PlayerStats {
    private PlayerStats() {
    }

    public record Entry(UUID uuid, String name, long count) {
    }

    static String key(String kind, String group) {
        return "stat_" + kind + "_" + group.toLowerCase(Locale.ROOT);
    }

    static String month() {
        return YearMonth.now().toString();
    }

    /** Новое значение после +1. / The value after +1. */
    static String bump(String raw, String month) {
        long[] v = parse(raw, month);
        return month + ":" + (v[0] + 1) + ":" + (v[1] + 1);
    }

    /** {за месяц (0, если месяц прошёл), всего}. / {this month (0 if the month passed), total}. */
    static long[] parse(String raw, String month) {
        if (raw == null || raw.isBlank()) {
            return new long[] {0, 0};
        }
        String[] parts = raw.split(":");
        try {
            long monthly = parts.length > 1 && parts[0].equals(month) ? Long.parseLong(parts[1]) : 0;
            long total = parts.length > 2 ? Long.parseLong(parts[2]) : 0;
            return new long[] {monthly, total};
        } catch (NumberFormatException exception) {
            return new long[] {0, 0};
        }
    }

    /** +1 игроку на карте (вызывать не в основном потоке). / +1 for a player on a map (call off the main thread). */
    static synchronized void add(IBEconomy plugin, String kind, UUID uuid, String group) {
        try {
            String key = key(kind, group);
            plugin.service().accounts().storage().setData(uuid, key, bump(plugin.service().accounts().storage().getData(uuid, key), month()));
        } catch (Exception exception) {
            plugin.getLogger().warning("stats: " + exception.getMessage());
        }
    }

    /** Лучшие на карте: за месяц (monthly) или за всё время. / The best on a map: this month or all time. */
    static List<Entry> top(IBEconomy plugin, String kind, String group, boolean monthly, int size) {
        List<Entry> out = new ArrayList<>();
        try {
            String month = month();
            for (Map.Entry<UUID, String> e : plugin.service().accounts().storage().allData(key(kind, group)).entrySet()) {
                long count = parse(e.getValue(), month)[monthly ? 0 : 1];
                if (count > 0) {
                    String name = Bukkit.getOfflinePlayer(e.getKey()).getName();
                    out.add(new Entry(e.getKey(), name == null ? e.getKey().toString().substring(0, 8) : name, count));
                }
            }
        } catch (Exception exception) {
            plugin.getLogger().warning("stats: " + exception.getMessage());
        }
        out.sort((a, b) -> Long.compare(b.count(), a.count()));
        return out.size() > size ? new ArrayList<>(out.subList(0, size)) : out;
    }
}

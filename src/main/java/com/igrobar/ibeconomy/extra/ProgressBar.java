package com.igrobar.ibeconomy.extra;

import org.bukkit.configuration.ConfigurationSection;

/**
 * 1.5.2: шкала прогресса — одна на весь плагин (задания, достижения, контракты, пропуск, цели, голограммы): раздел progress-bar.
 * 1.5.2: the progress bar — one for the whole plugin (quests, achievements, contracts, pass, goals, holograms): the progress-bar section.
 */
public final class ProgressBar {
    private static volatile String full = "▰";
    private static volatile String empty = "▱";
    private static volatile String fullColor = "&a";
    private static volatile String emptyColor = "&8";
    private static volatile int length = 10;
    private static volatile boolean percent = true;

    private ProgressBar() {
    }

    public static void load(ConfigurationSection config) {
        full = text(config, "full", "▰");
        empty = text(config, "empty", "▱");
        fullColor = config == null ? "&a" : config.getString("full-color", "&a");
        emptyColor = config == null ? "&8" : config.getString("empty-color", "&8");
        length = config == null ? 10 : Math.max(1, Math.min(50, config.getInt("length", 10)));
        percent = config == null || config.getBoolean("percent", true);
    }

    private static String text(ConfigurationSection config, String key, String fallback) {
        String value = config == null ? null : config.getString(key, fallback);
        return value == null || value.isEmpty() ? fallback : value;
    }

    /** ▰▰▰▱▱▱▱▱▱▱ 30% */
    static String of(double share, String color, boolean number) {
        double part = Double.isNaN(share) ? 0 : Math.max(0, Math.min(1, share));
        // полная шкала — только когда готово, хоть одно деление — как только начали / full only when done, one cell as soon as started
        int cells = part >= 1 ? length : part <= 0 ? 0 : Math.max(1, Math.min(length - 1, (int) Math.round(part * length)));
        if (length == 1) {
            cells = part >= 1 ? 1 : 0;
        }
        return (color == null ? fullColor : color) + full.repeat(cells) + emptyColor + empty.repeat(length - cells) + (number && percent ? " &7" + (int) (part * 100) + "%" : "");
    }

    static String of(long value, long target) {
        return of(value / (double) Math.max(1, target), null, true);
    }
}

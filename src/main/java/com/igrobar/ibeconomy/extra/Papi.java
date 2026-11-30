package com.igrobar.ibeconomy.extra;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/**
 * Безопасный вызов PlaceholderAPI: класс PlaceholderAPI трогаем, только если плагин установлен.
 * Safe PlaceholderAPI call: the PlaceholderAPI class is touched only when the plugin is installed.
 */
final class Papi {
    private Papi() {
    }

    static boolean present() {
        return Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
    }

    static String apply(Player player, String text) {
        if (text == null || text.isEmpty() || !present()) {
            return text;
        }
        try {
            return Bridge.apply(player, text);
        } catch (Throwable throwable) {
            return text;
        }
    }

    private static final class Bridge {
        static String apply(Player player, String text) {
            return me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, text);
        }
    }
}

package com.igrobar.ibeconomy.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.ChatColor;

/**
 * Цвета: коды &a, HEX &#RRGGBB и (на Paper) MiniMessage &lt;gradient&gt;, &lt;#ff0000&gt;.
 * Colors: &a codes, &#RRGGBB hex and (on Paper) MiniMessage tags.
 */
public final class Text {
    private static final Pattern HEX = Pattern.compile("&#([0-9a-fA-F]{6})");
    private static final Pattern TAG = Pattern.compile("<[a-zA-Z#/!][^<>]*>");
    private static Boolean miniMessage;

    private Text() {
    }

    public static String color(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        String result = text;
        if (result.indexOf('<') >= 0 && TAG.matcher(result).find()) {
            result = mini(result);
        }
        Matcher matcher = HEX.matcher(result);
        StringBuilder buffer = new StringBuilder();
        while (matcher.find()) {
            StringBuilder hex = new StringBuilder("§x");
            for (char c : matcher.group(1).toCharArray()) {
                hex.append('§').append(c);
            }
            matcher.appendReplacement(buffer, Matcher.quoteReplacement(hex.toString()));
        }
        matcher.appendTail(buffer);
        return ChatColor.translateAlternateColorCodes('&', buffer.toString());
    }

    /** Убирает все цвета. / Removes all colors. */
    public static String strip(String text) {
        return ChatColor.stripColor(color(text));
    }

    private static String mini(String text) {
        if (miniMessage == null) {
            try {
                Class.forName("net.kyori.adventure.text.minimessage.MiniMessage");
                Class.forName("net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer");
                miniMessage = Boolean.TRUE;
            } catch (ClassNotFoundException exception) {
                miniMessage = Boolean.FALSE;
            }
        }
        if (!miniMessage) {
            return TAG.matcher(text).replaceAll("");
        }
        try {
            return MiniBridge.toLegacy(text.replace('§', '&'));
        } catch (Throwable throwable) {
            return TAG.matcher(text).replaceAll("");
        }
    }
}

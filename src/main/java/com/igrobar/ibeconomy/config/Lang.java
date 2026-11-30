package com.igrobar.ibeconomy.config;

import com.igrobar.ibeconomy.util.Text;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Тексты на нескольких языках. Язык сервера задаётся в config.yml; при language: auto
 * каждый игрок видит свой язык клиента (если он есть), иначе — язык по умолчанию.
 */
public final class Lang {
    public static final List<String> LANGUAGES = List.of("en", "ru", "uk", "de", "es", "fr", "pl", "pt", "tr", "zh");
    public static final String FALLBACK = "en";

    private final Map<String, Map<String, String>> texts = new HashMap<>();
    private String serverLanguage = FALLBACK;
    private boolean perPlayer;

    public Lang() {
        for (String code : LANGUAGES) {
            this.texts.put(code, defaults(code));
        }
    }

    public void load(JavaPlugin plugin, String configured, boolean usePlayerLocale) {
        this.perPlayer = usePlayerLocale;
        String code = normalize(configured);
        if (code == null) {
            plugin.getLogger().warning("Unknown language '" + configured + "', using en.");
            code = FALLBACK;
        }
        this.serverLanguage = code;
        for (String language : LANGUAGES) {
            File file = new File(plugin.getDataFolder(), "lang/" + language + ".yml");
            if (!file.exists() && plugin.getResource("lang/" + language + ".yml") != null) {
                plugin.saveResource("lang/" + language + ".yml", false);
            }
            Map<String, String> merged = defaults(language);
            if (file.isFile()) {
                YamlConfiguration custom = YamlConfiguration.loadConfiguration(file);
                for (String key : merged.keySet()) {
                    if (custom.isString(key)) {
                        merged.put(key, custom.getString(key));
                    }
                }
            }
            this.texts.put(language, merged);
        }
    }

    public String serverLanguage() {
        return this.serverLanguage;
    }

    /** ru_ru, ru, Русский → ru; null — неизвестный. */
    public static String normalize(String value) {
        if (value == null || value.isBlank()) {
            return FALLBACK;
        }
        String lower = value.trim().toLowerCase(Locale.ROOT);
        if (lower.startsWith("рус")) {
            return "ru";
        }
        if (lower.startsWith("укр") || lower.startsWith("ua")) {
            return "uk";
        }
        if (lower.startsWith("zh") || lower.startsWith("cn")) {
            return "zh";
        }
        String two = lower.length() >= 2 ? lower.substring(0, 2) : lower;
        return LANGUAGES.contains(two) ? two : null;
    }

    public String languageOf(CommandSender sender) {
        if (this.perPlayer && sender instanceof Player player) {
            try {
                String code = normalize(player.getLocale());
                if (code != null) {
                    return code;
                }
            } catch (Throwable ignored) {
                // старые/необычные ядра
            }
        }
        return this.serverLanguage;
    }

    /** Сырой текст без цвета. / Raw text without colors. */
    public String raw(String language, String key, Object... placeholders) {
        Map<String, String> map = this.texts.getOrDefault(language, this.texts.get(FALLBACK));
        String text = map.get(key);
        if (text == null) {
            text = this.texts.get(FALLBACK).getOrDefault(key, key);
        }
        for (int i = 0; i + 1 < placeholders.length; i += 2) {
            text = text.replace(String.valueOf(placeholders[i]), String.valueOf(placeholders[i + 1]));
        }
        return text;
    }

    public String get(CommandSender sender, String key, Object... placeholders) {
        return Text.color(this.raw(this.languageOf(sender), key, placeholders));
    }

    public String server(String key, Object... placeholders) {
        return Text.color(this.raw(this.serverLanguage, key, placeholders));
    }

    /** Отправить с префиксом. / Send with prefix. */
    public void send(CommandSender sender, String key, Object... placeholders) {
        String language = this.languageOf(sender);
        String text = this.raw(language, key, placeholders);
        if (text.isEmpty()) {
            return;
        }
        sender.sendMessage(Text.color(this.raw(language, "prefix") + text));
    }

    /** Отправить без префикса. / Send without prefix. */
    public void sendRaw(CommandSender sender, String key, Object... placeholders) {
        String text = this.raw(this.languageOf(sender), key, placeholders);
        if (!text.isEmpty()) {
            sender.sendMessage(Text.color(text));
        }
    }

    public Map<String, String> texts(String language) {
        return this.texts.get(language);
    }

    public static Map<String, String> defaults(String language) {
        String code = LANGUAGES.contains(language) ? language : FALLBACK;
        Map<String, String> result = new LinkedHashMap<>();
        if (!code.equals(FALLBACK)) {
            result.putAll(read(FALLBACK));
        }
        result.putAll(read(code));
        return result;
    }

    private static Map<String, String> read(String code) {
        try (InputStream stream = Lang.class.getResourceAsStream("/lang/" + code + ".yml")) {
            if (stream == null) {
                return new LinkedHashMap<>();
            }
            return parse(new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8)));
        } catch (IOException exception) {
            return new LinkedHashMap<>();
        }
    }

    /** Плоский YAML key: "value". / Flat YAML key: "value". */
    static Map<String, String> parse(BufferedReader reader) throws IOException {
        Map<String, String> result = new LinkedHashMap<>();
        String line;
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                continue;
            }
            int colon = trimmed.indexOf(':');
            if (colon <= 0) {
                continue;
            }
            String key = trimmed.substring(0, colon).trim();
            String value = trimmed.substring(colon + 1).trim();
            if (value.length() >= 2 && value.startsWith("\"") && value.endsWith("\"")) {
                value = value.substring(1, value.length() - 1).replace("\\\"", "\"").replace("\\n", "\n").replace("\\\\", "\\");
            } else if (value.length() >= 2 && value.startsWith("'") && value.endsWith("'")) {
                value = value.substring(1, value.length() - 1).replace("''", "'");
            }
            result.put(key, value);
        }
        return result;
    }
}

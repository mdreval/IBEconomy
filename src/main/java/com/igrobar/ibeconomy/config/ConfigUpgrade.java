package com.igrobar.ibeconomy.config;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Дописывает в config.yml новые разделы после обновления плагина, не трогая настройки и комментарии сервера.
 * Appends new sections to config.yml after a plugin update without touching the server's settings and comments.
 */
public final class ConfigUpgrade {
    private static final Pattern TOP_KEY = Pattern.compile("^([A-Za-z0-9_-]+):");

    private ConfigUpgrade() {
    }

    /**
     * @param defaults текст config.yml из jar / config.yml text from the jar
     * @param file     config.yml сервера / the server's config.yml
     * @param keys     разделы, которые можно дописать / sections that may be appended
     * @return дописанные разделы / appended sections
     */
    public static List<String> appendMissing(InputStream defaults, File file, List<String> keys) throws IOException {
        List<String> added = new ArrayList<>();
        if (defaults == null || !file.isFile()) {
            return added;
        }
        String current = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        Set<String> present = new HashSet<>();
        for (String line : current.split("\\R")) {
            Matcher matcher = TOP_KEY.matcher(line);
            if (matcher.find()) {
                present.add(matcher.group(1));
            }
        }
        List<String> lines = List.of(new String(defaults.readAllBytes(), StandardCharsets.UTF_8).split("\\R", -1));
        StringBuilder append = new StringBuilder();
        for (int i = 0; i < lines.size(); i++) {
            Matcher matcher = TOP_KEY.matcher(lines.get(i));
            if (!matcher.find() || present.contains(matcher.group(1)) || !keys.contains(matcher.group(1))) {
                continue;
            }
            // комментарии над разделом / comments above the section
            int start = i;
            while (start > 0 && (lines.get(start - 1).startsWith("#") || lines.get(start - 1).isBlank())) {
                start--;
            }
            while (start < i && lines.get(start).isBlank()) {
                start++;
            }
            // тело раздела: строки с отступом / section body: indented lines
            int end = i + 1;
            while (end < lines.size() && (lines.get(end).isBlank() || lines.get(end).startsWith(" "))) {
                end++;
            }
            while (end > i + 1 && lines.get(end - 1).isBlank()) {
                end--;
            }
            append.append(System.lineSeparator());
            for (int line = start; line < end; line++) {
                append.append(lines.get(line)).append(System.lineSeparator());
            }
            added.add(matcher.group(1));
        }
        if (!added.isEmpty()) {
            String text = current.endsWith("\n") ? current : current + System.lineSeparator();
            Files.writeString(file.toPath(), text + append, StandardCharsets.UTF_8);
        }
        return added;
    }

    /** Старый ключ, который заменяется новым. / An old key replaced by a new one. */
    public record Rename(String oldKey, UnaryOperator<String> value) {
    }

    private static final Pattern SUB_KEY = Pattern.compile("^  ([A-Za-z0-9_-]+):\\s*(.*)$");

    /**
     * Дописывает в уже существующий раздел новые строки-настройки из config.yml в jar (например, update-check.github-fallback).
     * Старый ключ из renames заменяется новым на месте, значение пересчитывается. Остальное не трогается.
     * Adds new setting lines from the jar's config.yml to an existing section (for example update-check.github-fallback).
     * An old key from renames is replaced in place with the new one and its value converted. Nothing else is touched.
     *
     * @return добавленные ключи / added keys
     */
    public static List<String> addMissingKeys(InputStream defaults, File file, String section, Map<String, Rename> renames) throws IOException {
        List<String> added = new ArrayList<>();
        if (defaults == null || !file.isFile()) {
            return added;
        }
        List<String> lines = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        int[] own = body(lines, section);
        if (own == null) {
            return added;
        }
        List<String> template = List.of(new String(defaults.readAllBytes(), StandardCharsets.UTF_8).split("\\R", -1));
        int[] theirs = body(template, section);
        if (theirs == null) {
            return added;
        }
        Set<String> present = new HashSet<>();
        for (int i = own[0]; i < own[1]; i++) {
            Matcher matcher = SUB_KEY.matcher(lines.get(i));
            if (matcher.find()) {
                present.add(matcher.group(1));
            }
        }
        int insertAt = own[1];
        for (int i = theirs[0]; i < theirs[1]; i++) {
            Matcher matcher = SUB_KEY.matcher(template.get(i));
            if (!matcher.find() || present.contains(matcher.group(1))) {
                continue;
            }
            String key = matcher.group(1);
            Rename rename = renames.get(key);
            int old = -1;
            if (rename != null) {
                for (int line = own[0]; line < own[1]; line++) {
                    Matcher oldMatcher = SUB_KEY.matcher(lines.get(line));
                    if (oldMatcher.find() && oldMatcher.group(1).equals(rename.oldKey())) {
                        old = line;
                        break;
                    }
                }
            }
            if (old >= 0) {
                Matcher oldMatcher = SUB_KEY.matcher(lines.get(old));
                oldMatcher.find();
                String value = oldMatcher.group(2).replaceAll("\\s+#.*$", "").trim();
                lines.set(old, "  " + key + ": " + rename.value().apply(value));
            } else {
                lines.add(insertAt, template.get(i));
                insertAt++;
            }
            added.add(key);
        }
        if (!added.isEmpty()) {
            Files.writeString(file.toPath(), String.join(System.lineSeparator(), lines), StandardCharsets.UTF_8);
        }
        return added;
    }

    /** [первая строка тела, конец тела) раздела или null. / [first body line, body end) of a section or null. */
    private static int[] body(List<String> lines, String section) {
        for (int i = 0; i < lines.size(); i++) {
            if (!lines.get(i).startsWith(section + ":")) {
                continue;
            }
            int end = i + 1;
            while (end < lines.size() && (lines.get(end).isBlank() || lines.get(end).startsWith(" "))) {
                end++;
            }
            while (end > i + 1 && lines.get(end - 1).isBlank()) {
                end--;
            }
            return new int[] {i + 1, end};
        }
        return null;
    }

    /**
     * interval-hours → interval-seconds. Старое значение по умолчанию 12 часов становится новым — 1 час.
     * The old default of 12 hours becomes the new default of 1 hour.
     */
    public static String hoursToSeconds(String hours) {
        try {
            long value = Long.parseLong(hours.replace("\"", "").replace("'", "").trim());
            return value == 12 ? "3600" : String.valueOf(Math.max(1, value) * 3600L);
        } catch (NumberFormatException exception) {
            return "3600";
        }
    }
}

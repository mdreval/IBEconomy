package com.igrobar.ibeconomy.config;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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
}

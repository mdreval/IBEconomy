package com.igrobar.ibeconomy.config;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 1.5.0: правка одной настройки в yml текстом — комментарии, порядок и остальные значения остаются как были.
 * 1.5.0: changes one yml setting as text — comments, order and every other value stay as they were.
 */
public final class ConfigEdit {
    private static final Pattern KEY = Pattern.compile("^( *)(\"[^\"]*\"|'[^']*'|[^\\s#:'\"][^:#]*):(?:\\s+(.*))?$");

    private ConfigEdit() {
    }

    /** Строка в кавычках для yml. / A quoted yml string. */
    public static String quote(String text) {
        return "\"" + text.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }

    public static boolean set(File file, String rendered, String... path) throws IOException {
        String text = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        String updated = set(text, rendered, path);
        if (updated == null) {
            throw new IOException("could not edit " + String.join(".", path));
        }
        if (updated.equals(text)) {
            return false;
        }
        ConfigUpgrade.write(file.toPath(), updated);
        return true;
    }

    /**
     * Новый текст файла; rendered = null — удалить настройку. null — не получилось (например, раздел записан в одну строку).
     * The new file text; rendered = null removes the setting. null — impossible (e.g. an inline section).
     */
    public static String set(String text, String rendered, String... path) {
        String eol = text.contains("\r\n") ? "\r\n" : "\n";
        List<String> lines = new ArrayList<>(List.of(text.split("\\r?\\n", -1)));
        int from = 0;
        int to = lines.size();
        int indent = -1;
        int parent = -1;
        for (int depth = 0; depth < path.length; depth++) {
            int found = -1;
            int level = -1;
            for (int i = from; i < to; i++) {
                Matcher matcher = KEY.matcher(lines.get(i));
                if (!matcher.matches() || lines.get(i).stripLeading().startsWith("- ")) {
                    continue;
                }
                int spaces = matcher.group(1).length();
                if (level < 0) {
                    level = spaces;
                }
                if (spaces <= indent) {
                    break;
                }
                if (spaces == level && unquote(matcher.group(2).trim()).equals(path[depth])) {
                    found = i;
                    break;
                }
            }
            boolean last = depth == path.length - 1;
            if (found < 0) {
                if (rendered == null) {
                    return text;
                }
                return insert(lines, parent, from, to, level < 0 ? indent + (indent < 0 ? 1 : 2) : level, path, depth, rendered, eol);
            }
            int end = end(lines, found, to);
            if (last) {
                Matcher matcher = KEY.matcher(lines.get(found));
                matcher.matches();
                if (end > found + 1) {
                    lines.subList(found + 1, end).clear(); // прежнее значение было многострочным / the old value had several lines
                }
                if (rendered == null) {
                    lines.remove(found);
                } else {
                    lines.set(found, matcher.group(1) + matcher.group(2) + ": " + rendered + comment(matcher.group(3)));
                }
                return String.join(eol, lines);
            }
            Matcher matcher = KEY.matcher(lines.get(found));
            matcher.matches();
            String value = matcher.group(3) == null ? "" : matcher.group(3).strip();
            if (!value.isEmpty() && !value.startsWith("#")) {
                if (!value.startsWith("{}")) {
                    return null; // раздел в одну строку / an inline section
                }
                lines.set(found, matcher.group(1) + matcher.group(2) + ":" + comment(value));
            }
            parent = found;
            indent = matcher.group(1).length();
            from = found + 1;
            to = end;
        }
        return null;
    }

    /** Где кончается содержимое ключа (комментарии и пустые строки в хвосте не входят). / Where a key's content ends. */
    private static int end(List<String> lines, int at, int limit) {
        int spaces = lines.get(at).length() - lines.get(at).stripLeading().length();
        int end = at + 1;
        for (int i = at + 1; i < limit; i++) {
            String line = lines.get(i);
            String trimmed = line.strip();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                continue;
            }
            int own = line.length() - line.stripLeading().length();
            if (own > spaces || own == spaces && trimmed.startsWith("- ")) {
                end = i + 1;
                continue;
            }
            break;
        }
        return end;
    }

    private static String insert(List<String> lines, int parent, int from, int to, int level, String[] path, int depth, String rendered, String eol) {
        int at = parent < 0 ? lines.size() : end(lines, parent, to);
        if (parent < 0) {
            while (at > 0 && lines.get(at - 1).isBlank()) {
                at--;
            }
        }
        if (parent < 0) {
            level = 0;
        }
        for (int i = depth; i < path.length; i++) {
            lines.add(at++, " ".repeat(level) + key(path[i]) + ":" + (i == path.length - 1 ? " " + rendered : ""));
            level += 2;
        }
        return String.join(eol, lines);
    }

    private static String key(String name) {
        return name.matches("[A-Za-z0-9_.-]+") ? name : quote(name);
    }

    private static String unquote(String key) {
        return key.length() > 1 && (key.startsWith("\"") && key.endsWith("\"") || key.startsWith("'") && key.endsWith("'"))
                ? key.substring(1, key.length() - 1) : key;
    }

    /** Комментарий в конце строки остаётся. / A trailing comment is kept. */
    private static String comment(String value) {
        if (value == null) {
            return "";
        }
        if (value.startsWith("#")) {
            return "  " + value;
        }
        char quote = 0;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (quote != 0) {
                if (c == '\\' && quote == '"') {
                    i++;
                } else if (c == quote) {
                    quote = 0;
                }
            } else if ((c == '"' || c == '\'') && (i == 0 || " [{,:".indexOf(value.charAt(i - 1)) >= 0)) {
                quote = c;
            } else if (c == '#' && i > 0 && Character.isWhitespace(value.charAt(i - 1))) {
                return "   " + value.substring(i);
            }
        }
        return "";
    }
}

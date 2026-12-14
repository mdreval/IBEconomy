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
     * @param keys     разделы, которые можно дописать; null — любой раздел шаблона, кроме config-version
     *                 / sections that may be appended; null means any template section except config-version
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
            if (!matcher.find() || present.contains(matcher.group(1))
                    || (keys == null ? matcher.group(1).equals("config-version") : !keys.contains(matcher.group(1)))) {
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
            // Закомментированный пример, приклеенный снизу к предыдущей настройке (group-names: {} и под ним
            // "#  survival_group: ..."), — часть той настройки, а не заголовок этого раздела: пропускаем его.
            // A commented example stuck under the previous setting belongs to it, not to this section's header: skip it.
            while (start < i && start > 0 && !lines.get(start - 1).isBlank() && !lines.get(start - 1).startsWith("#")) {
                while (start < i && lines.get(start).startsWith("#")) {
                    start++;
                }
                while (start < i && lines.get(start).isBlank()) {
                    start++;
                }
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

    private static final Pattern VERSION = Pattern.compile("^config-version:\\s*(\\d+)");

    /** Версия config.yml сервера; 0, если ключа нет (конфиг старше 1.2.2). / The server's config.yml version; 0 if missing. */
    public static int version(File file) throws IOException {
        if (!file.isFile()) {
            return 0;
        }
        for (String line : Files.readAllLines(file.toPath(), StandardCharsets.UTF_8)) {
            Matcher matcher = VERSION.matcher(line);
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));
            }
        }
        return 0;
    }

    /**
     * Записывает версию config.yml: меняет строку config-version или вставляет её с комментарием из шаблона после шапки файла.
     * Writes the config.yml version: replaces the config-version line or inserts it with the template comment after the file header.
     */
    public static void setVersion(InputStream defaults, File file, int version) throws IOException {
        if (!file.isFile()) {
            return;
        }
        List<String> lines = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        for (int i = 0; i < lines.size(); i++) {
            if (VERSION.matcher(lines.get(i)).find()) {
                lines.set(i, "config-version: " + version);
                Files.writeString(file.toPath(), String.join(System.lineSeparator(), lines), StandardCharsets.UTF_8);
                return;
            }
        }
        List<String> block = new ArrayList<>();
        if (defaults != null) {
            List<String> template = List.of(new String(defaults.readAllBytes(), StandardCharsets.UTF_8).split("\\R", -1));
            for (int i = 0; i < template.size(); i++) {
                if (template.get(i).startsWith("config-version:")) {
                    int from = i;
                    while (from > 0 && template.get(from - 1).startsWith("#") && !template.get(from - 1).startsWith("# ====")) {
                        from--;
                    }
                    block.addAll(template.subList(from, i));
                    break;
                }
            }
        }
        block.add("config-version: " + version);
        // после шапки из комментариев в начале файла / after the comment header at the top of the file
        int at = 0;
        while (at < lines.size() && lines.get(at).startsWith("#")) {
            at++;
        }
        block.add(0, "");
        if (at == 0) {
            block.remove(0);
            block.add("");
        }
        lines.addAll(at, block);
        Files.writeString(file.toPath(), String.join(System.lineSeparator(), lines), StandardCharsets.UTF_8);
    }

    private static final Pattern INLINE_SIZE = Pattern.compile("\\bsize:\\s*(\\d+)");
    private static final Pattern INLINE_ZERO_HEIGHT = Pattern.compile("\\bheight:\\s*0\\b");

    /**
     * Делает приваты карты кубами: у каждого вида в section.mapsKey.map.types с height: 0 ставит height = половина size.
     * Виды с другой высотой не трогаются. Возвращает число изменённых видов.
     * Makes a map's privates cubes: every type in section.mapsKey.map.types with height: 0 gets height = half of size.
     * Types with another height are left alone. Returns the number of changed types.
     */
    public static int cubeHeights(File file, String section, String mapsKey, String map) throws IOException {
        if (!file.isFile()) {
            return 0;
        }
        List<String> lines = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        int maps = child(lines, topKey(lines, section), mapsKey);
        if (maps < 0) {
            return 0;
        }
        Integer mapLine = keys(lines, maps + 1, blockEnd(lines, maps, lines.size())).get(map);
        if (mapLine == null) {
            return 0;
        }
        Integer typesLine = keys(lines, mapLine + 1, blockEnd(lines, mapLine, lines.size())).get("types");
        if (typesLine == null) {
            return 0;
        }
        int changed = 0;
        int typesEnd = blockEnd(lines, typesLine, lines.size());
        for (int type : keys(lines, typesLine + 1, typesEnd).values()) {
            String line = lines.get(type);
            if (value(line).contains("{")) {
                // iron: {block: IRON_BLOCK, size: 5, height: 0, ...}
                Matcher size = INLINE_SIZE.matcher(line);
                if (size.find() && INLINE_ZERO_HEIGHT.matcher(line).find()) {
                    lines.set(type, INLINE_ZERO_HEIGHT.matcher(line).replaceFirst("height: " + half(size.group(1))));
                    changed++;
                }
                continue;
            }
            // вид в несколько строк / a type written over several lines
            int end = blockEnd(lines, type, typesEnd);
            Map<String, Integer> fields = keys(lines, type + 1, end);
            Integer sizeLine = fields.get("size");
            Integer heightLine = fields.get("height");
            if (sizeLine != null && heightLine != null && blank(value(lines.get(heightLine)).replaceFirst("^\\s*0\\b", ""))) {
                String size = value(lines.get(sizeLine)).replaceAll("#.*$", "").trim();
                if (size.matches("\\d+")) {
                    lines.set(heightLine, " ".repeat(indent(lines.get(heightLine))) + "height: " + half(size));
                    changed++;
                }
            }
        }
        if (changed > 0) {
            Files.writeString(file.toPath(), String.join(System.lineSeparator(), lines), StandardCharsets.UTF_8);
        }
        return changed;
    }

    private static int half(String size) {
        return Math.max(0, (Integer.parseInt(size) - 1) / 2);
    }

    private static final Pattern ANY_KEY = Pattern.compile("^( *)([A-Za-z0-9_.-]+):(.*)$");

    /**
     * Дописывает недостающие настройки на всех уровнях раздела (например private-blocks), не меняя значения сервера.
     * Каждая карта из {@code mapsKey} дополняется по шаблонной карте с тем же именем, иначе по первой шаблонной.
     * Новые карты не добавляются; ключи из {@code skip} (пути внутри карты или раздела) — свободные списки
     * (виды блоков, эффекты, флаги), в них ничего не дописывается. Если задан {@code only}, дописываются только эти пути
     * (внутри карты или раздела), например {@code hologram.lines}.
     * Adds missing settings at every level of a section (for example private-blocks) without changing the server's values.
     * Every map under {@code mapsKey} is completed from the template map with the same name, otherwise from the first one.
     * No new maps are added; keys in {@code skip} (paths inside a map or the section) are free lists
     * (block types, effects, flags) and are never filled in. When {@code only} is given, only those paths
     * (inside a map or the section) are added, for example {@code hologram.lines}.
     *
     * @return добавленные пути / added paths
     */
    public static List<String> addMissingNested(InputStream defaults, File file, String section, String mapsKey, Set<String> skip,
                                                Set<String> only) throws IOException {
        List<String> added = new ArrayList<>();
        if (defaults == null || !file.isFile()) {
            return added;
        }
        List<String> own = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        List<String> template = List.of(new String(defaults.readAllBytes(), StandardCharsets.UTF_8).split("\\R", -1));
        int ownSection = topKey(own, section);
        int templateSection = topKey(template, section);
        if (ownSection < 0 || templateSection < 0) {
            return added;
        }
        Set<String> sectionSkip = new HashSet<>(skip);
        if (mapsKey != null) {
            sectionSkip.add(mapsKey);
        }
        merge(own, ownSection + 1, blockEnd(own, ownSection, own.size()), template, templateSection + 1,
                blockEnd(template, templateSection, template.size()), "", sectionSkip, only, added, section + ".");
        if (mapsKey != null) {
            ownSection = topKey(own, section);
            int ownMaps = child(own, ownSection, mapsKey);
            int templateMaps = child(template, templateSection, mapsKey);
            if (ownMaps >= 0 && templateMaps >= 0) {
                Map<String, Integer> templateList = keys(template, templateMaps + 1, blockEnd(template, templateMaps, template.size()));
                if (!templateList.isEmpty()) {
                    String first = templateList.keySet().iterator().next();
                    Map<String, Integer> ownList = keys(own, ownMaps + 1, blockEnd(own, ownMaps, own.size()));
                    for (String name : ownList.keySet()) {
                        // позиции сдвигаются после вставок — ищем заново / positions move after inserts — look again
                        ownSection = topKey(own, section);
                        ownMaps = child(own, ownSection, mapsKey);
                        Integer ownMap = keys(own, ownMaps + 1, blockEnd(own, ownMaps, own.size())).get(name);
                        if (ownMap == null || !blank(value(own.get(ownMap)))) {
                            continue;
                        }
                        int templateMap = templateList.getOrDefault(name, templateList.get(first));
                        merge(own, ownMap + 1, blockEnd(own, ownMap, own.size()), template, templateMap + 1,
                                blockEnd(template, templateMap, template.size()), "", skip, only, added, section + "." + mapsKey + "." + name + ".");
                    }
                }
            }
        }
        if (!added.isEmpty()) {
            Files.writeString(file.toPath(), String.join(System.lineSeparator(), own), StandardCharsets.UTF_8);
        }
        return added;
    }

    /** Дописывает ключи шаблона в [ownStart, ownEnd); возвращает число вставленных строк. / Returns inserted line count. */
    private static int merge(List<String> own, int ownStart, int ownEnd, List<String> template, int templateStart, int templateEnd,
                             String path, Set<String> skip, Set<String> only, List<String> added, String label) {
        int ownIndent = childIndent(own, ownStart, ownEnd);
        int templateIndent = childIndent(template, templateStart, templateEnd);
        if (ownIndent < 0 || templateIndent < 0) {
            return 0;
        }
        int inserted = 0;
        String previous = null;
        for (Map.Entry<String, Integer> entry : keys(template, templateStart, templateEnd).entrySet()) {
            String key = entry.getKey();
            int templateLine = entry.getValue();
            int templateBlockEnd = blockEnd(template, templateLine, templateEnd);
            String full = path.isEmpty() ? key : path + "." + key;
            int end = ownEnd + inserted;
            Map<String, Integer> ownKeys = keys(own, ownStart, end);
            Integer ownLine = ownKeys.get(key);
            if (ownLine == null && only != null && !only.contains(full)) {
                // этот ключ не дописываем / this key is not added
                previous = key;
                continue;
            }
            if (ownLine == null) {
                int at;
                if (previous != null && ownKeys.containsKey(previous)) {
                    at = blockEnd(own, ownKeys.get(previous), end);
                } else if (previous == null && !ownKeys.isEmpty()) {
                    at = ownKeys.values().iterator().next();
                    while (at > ownStart && own.get(at - 1).trim().startsWith("#") && indent(own.get(at - 1)) == ownIndent) {
                        at--;
                    }
                } else {
                    at = end;
                }
                int from = templateLine;
                while (from > templateStart && template.get(from - 1).trim().startsWith("#") && indent(template.get(from - 1)) == templateIndent) {
                    from--;
                }
                List<String> block = new ArrayList<>();
                for (String line : template.subList(from, templateBlockEnd)) {
                    block.add(reindent(line, ownIndent - templateIndent));
                }
                own.addAll(at, block);
                inserted += block.size();
                added.add(label + full);
            } else if (!skip.contains(full) && blank(value(template.get(templateLine))) && blank(value(own.get(ownLine)))) {
                inserted += merge(own, ownLine + 1, blockEnd(own, ownLine, end), template, templateLine + 1, templateBlockEnd,
                        full, skip, only, added, label);
            }
            previous = key;
        }
        return inserted;
    }

    private static int topKey(List<String> lines, String key) {
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).startsWith(key + ":")) {
                return i;
            }
        }
        return -1;
    }

    private static int child(List<String> lines, int parent, String key) {
        if (parent < 0) {
            return -1;
        }
        Integer line = keys(lines, parent + 1, blockEnd(lines, parent, lines.size())).get(key);
        return line == null ? -1 : line;
    }

    /** Ключи ближайшего уровня в [start, end) по порядку. / Keys of the nearest level in [start, end), in order. */
    private static Map<String, Integer> keys(List<String> lines, int start, int end) {
        Map<String, Integer> keys = new java.util.LinkedHashMap<>();
        int level = childIndent(lines, start, end);
        for (int i = start; i < end; i++) {
            String line = lines.get(i);
            if (!content(line) || indent(line) != level) {
                continue;
            }
            Matcher matcher = ANY_KEY.matcher(line);
            if (matcher.find()) {
                keys.putIfAbsent(matcher.group(2), i);
            }
        }
        return keys;
    }

    private static int childIndent(List<String> lines, int start, int end) {
        for (int i = start; i < end; i++) {
            if (content(lines.get(i))) {
                return indent(lines.get(i));
            }
        }
        return -1;
    }

    /** Конец блока ключа в строке {@code line} (без хвостовых пустых строк и комментариев). / End of a key's block. */
    private static int blockEnd(List<String> lines, int line, int limit) {
        int level = indent(lines.get(line));
        int last = line;
        for (int i = line + 1; i < limit; i++) {
            String text = lines.get(i);
            if (!content(text)) {
                continue;
            }
            int indent = indent(text);
            if (indent < level || indent == level && !text.trim().startsWith("-")) {
                break;
            }
            last = i;
        }
        return last + 1;
    }

    private static String value(String line) {
        Matcher matcher = ANY_KEY.matcher(line);
        return matcher.find() ? matcher.group(3) : "";
    }

    /** Значение пустое (дальше вложенный блок). / The value is empty (a nested block follows). */
    private static boolean blank(String value) {
        String text = value.trim();
        return text.isEmpty() || text.startsWith("#");
    }

    private static boolean content(String line) {
        String text = line.trim();
        return !text.isEmpty() && !text.startsWith("#");
    }

    private static int indent(String line) {
        int i = 0;
        while (i < line.length() && line.charAt(i) == ' ') {
            i++;
        }
        return i;
    }

    private static String reindent(String line, int delta) {
        if (delta > 0) {
            return " ".repeat(delta) + line;
        }
        int remove = Math.min(-delta, indent(line));
        return line.substring(remove);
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

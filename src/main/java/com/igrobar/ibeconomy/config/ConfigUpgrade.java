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
     * Безопасная запись: сначала во временный файл рядом, потом замена одним действием. Если сервер выключится
     * посреди записи, старый файл останется целым (не пустым). / Safe write: a temp file next to it first, then one
     * replace. If the server stops mid-write, the old file stays whole (not empty).
     */
    public static void write(java.nio.file.Path path, String text, java.nio.charset.Charset charset) throws IOException {
        write(path, text);
    }

    /** 1.6.1: config.yml плагина раскладывается по файлам. / The plugin's config.yml is split into its files. */
    public static void write(java.nio.file.Path path, String text) throws IOException {
        ConfigFiles.write(path.toFile(), text);
    }

    static void writeRaw(java.nio.file.Path path, String text) throws IOException {
        java.nio.file.Path temp = path.resolveSibling(path.getFileName() + ".tmp");
        Files.writeString(temp, text, StandardCharsets.UTF_8);
        try {
            Files.move(temp, path, java.nio.file.StandardCopyOption.REPLACE_EXISTING, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
        } catch (java.nio.file.AtomicMoveNotSupportedException exception) {
            Files.move(temp, path, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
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
            write(file.toPath(), text + append);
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
            write(file.toPath(), String.join(System.lineSeparator(), lines));
        }
        return added;
    }

    /**
     * 1.4.4: дописать в раздел целый подраздел из jar (комментарии над ним, сам ключ и вложенные строки), если его нет.
     * Ставится перед строкой before (например "  maps:") или в конец раздела. Остальное не трогается.
     * 1.4.4: add a whole sub-section from the jar (its comments, the key and nested lines) if it's missing.
     * Placed before the before line (e.g. "  maps:") or at the end of the section. Nothing else is touched.
     *
     * @return true, если добавлено / true if added
     */
    public static boolean addMissingBlock(InputStream defaults, File file, String section, String key, String before) throws IOException {
        if (defaults == null || !file.isFile()) {
            return false;
        }
        List<String> lines = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        int[] own = body(lines, section);
        if (own == null) {
            return false;
        }
        for (int i = own[0]; i < own[1]; i++) {
            if (lines.get(i).startsWith("  " + key + ":")) {
                return false;
            }
        }
        List<String> template = List.of(new String(defaults.readAllBytes(), StandardCharsets.UTF_8).split("\\R", -1));
        int[] theirs = body(template, section);
        if (theirs == null) {
            return false;
        }
        int start = -1;
        for (int i = theirs[0]; i < theirs[1]; i++) {
            if (template.get(i).startsWith("  " + key + ":")) {
                start = i;
                break;
            }
        }
        if (start < 0) {
            return false;
        }
        int from = start;
        while (from - 1 >= theirs[0] && template.get(from - 1).startsWith("  #")) {
            from--;
        }
        int to = start + 1;
        while (to < theirs[1] && (template.get(to).startsWith("    ") || template.get(to).isBlank())) {
            to++;
        }
        while (to > start + 1 && template.get(to - 1).isBlank()) {
            to--;
        }
        int insertAt = own[1];
        if (before != null) {
            for (int i = own[0]; i < own[1]; i++) {
                if (lines.get(i).startsWith(before)) {
                    insertAt = i;
                    while (insertAt - 1 >= own[0] && lines.get(insertAt - 1).startsWith("  #")) {
                        insertAt--;
                    }
                    break;
                }
            }
        }
        lines.addAll(insertAt, template.subList(from, to));
        write(file.toPath(), String.join(System.lineSeparator(), lines));
        return true;
    }

    /**
     * 1.4.4: раздел subscriptions — новое описание из jar; старый пример claim-rent (аренда приватов GriefPrevention)
     * заменяется примером privat-tax (налог на блоки-приваты), у примера vip-fee название "VIP" → {t:sub-name-vip}.
     * enabled, свои платежи админа и все остальные значения не трогаются.
     * 1.4.4: the subscriptions section — the new description from the jar; the old claim-rent example (GriefPrevention claim
     * rent) is replaced with the privat-tax example (block private tax), vip-fee's name "VIP" → {t:sub-name-vip}.
     * enabled, the admin's own payments and all other values are kept.
     *
     * @return что сделано / what was done
     */
    public static List<String> migrateSubscriptions(InputStream defaults, File file) throws IOException {
        List<String> notes = new ArrayList<>();
        if (defaults == null || !file.isFile()) {
            return notes;
        }
        List<String> lines = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        List<String> template = List.of(new String(defaults.readAllBytes(), StandardCharsets.UTF_8).split("\\R", -1));
        int own = indexOf(lines, "subscriptions:");
        int theirs = indexOf(template, "subscriptions:");
        if (own < 0 || theirs < 0) {
            return notes;
        }
        // 1. описание над разделом / the description above the section
        int ownTop = commentTop(lines, own);
        int theirTop = commentTop(template, theirs);
        List<String> header = template.subList(theirTop, theirs);
        if (!lines.subList(ownTop, own).equals(header)) {
            for (int i = ownTop; i < own; i++) {
                lines.remove(ownTop);
            }
            lines.addAll(ownTop, header);
            own = ownTop + header.size();
            notes.add("subscriptions description");
        }
        int[] body = body(lines, "subscriptions");
        int[] tbody = body(template, "subscriptions");
        if (body == null || tbody == null) {
            write(file.toPath(), String.join(System.lineSeparator(), lines));
            return notes;
        }
        // 2. claim-rent (пример GriefPrevention) → privat-tax / claim-rent (the GriefPrevention example) → privat-tax
        int[] old = entry(lines, body, "claim-rent");
        boolean hasTax = entry(lines, body, "privat-tax") != null;
        // только нетронутый пример (как в jar: 50 за приват раз в 7 дней, сумма 0 или старая 100); изменённый админ
        // использует сам — не трогаем / only the untouched example (as shipped); a changed one is in use — left alone
        java.util.Set<String> rentLines = new java.util.HashSet<>();
        if (old != null) {
            for (int i = old[0]; i < old[1]; i++) {
                rentLines.add(lines.get(i).trim());
            }
        }
        boolean rentUntouched = rentLines.contains("permission: \"griefprevention.createclaims\"") && rentLines.contains("per-unit: 50")
                && rentLines.contains("every-days: 7") && (rentLines.contains("amount: 0") || rentLines.contains("amount: 100"));
        if (old != null && rentUntouched) {
            int[] tax = entry(template, tbody, "privat-tax");
            for (int i = old[0]; i < old[1]; i++) {
                lines.remove(old[0]);
            }
            if (!hasTax && tax != null) {
                lines.addAll(old[0], template.subList(tax[0], tax[1]));
            }
            notes.add("subscriptions.list.claim-rent -> privat-tax");
            body = body(lines, "subscriptions");
        }
        // 2b. claim-rent, изменённый админом: остаётся, но старое название → «Налог на приват» на языке игрока, а старая
        // строка msg «Аренда привата не оплачена» убирается (плагин сам пишет игроку на его языке, sub-failed).
        // A claim-rent changed by the admin stays, but the old name becomes "Private tax" in the player's language and the old
        // "Claim rent is not paid" msg line is removed (the plugin itself tells the player in their language, sub-failed).
        int[] kept = body == null ? null : entry(lines, body, "claim-rent");
        if (kept != null) {
            for (int i = kept[1] - 1; i >= kept[0]; i--) {
                String trimmed = lines.get(i).trim();
                if (trimmed.equals("name: \"Аренда привата / Claim rent\"")) {
                    lines.set(i, "      name: \"{t:sub-name-privat-tax}\"");
                    notes.add("subscriptions.list.claim-rent.name");
                } else if (trimmed.equals("- \"msg %player% Аренда привата не оплачена! / Claim rent is not paid!\"")) {
                    lines.remove(i);
                    notes.add("subscriptions.list.claim-rent.on-fail");
                    if (i - 1 >= 0 && lines.get(i - 1).trim().equals("on-fail:")
                            && (i >= lines.size() || !lines.get(i).trim().startsWith("- "))) {
                        lines.set(i - 1, "      on-fail: []");
                    }
                }
            }
            body = body(lines, "subscriptions");
        }
        // 3. vip-fee: name "VIP" → {t:sub-name-vip}
        int[] vip = body == null ? null : entry(lines, body, "vip-fee");
        if (vip != null) {
            boolean hasEnabled = false;
            for (int i = vip[0]; i < vip[1]; i++) {
                if (lines.get(i).trim().equals("name: \"VIP\"")) {
                    lines.set(i, "      name: \"{t:sub-name-vip}\"");
                    notes.add("subscriptions.list.vip-fee.name");
                }
                if (lines.get(i).startsWith("      enabled:")) {
                    hasEnabled = true;
                }
            }
            // пример VIP выключается, как и в новом файле, — только если он не изменён (1000, group.vip, 30 дней).
            // Изменённый админ использует сам — не трогаем. / The VIP example is turned off like in the new file, only when
            // it is unchanged (1000, group.vip, 30 days). A changed one is in use by the admin — left alone.
            java.util.Set<String> vipLines = new java.util.HashSet<>();
            for (int i = vip[0]; i < vip[1]; i++) {
                vipLines.add(lines.get(i).trim());
            }
            boolean untouched = vipLines.contains("permission: \"group.vip\"") && vipLines.contains("amount: 1000") && vipLines.contains("every-days: 30");
            if (!hasEnabled) {
                // нетронутый пример — выключен; изменённый админом — enabled: true, работает как раньше
                // the untouched example — off; one changed by the admin — enabled: true, works as before
                lines.add(vip[0] + 1, "      enabled: " + !untouched);
                notes.add("subscriptions.list.vip-fee.enabled=" + !untouched);
            }
            body = body(lines, "subscriptions");
        }
        // 4. у каждого своего платежа без строки enabled — enabled: true (как и было: платёж работает)
        // every own payment without an enabled line gets enabled: true (as before: the payment works)
        if (body != null) {
            for (int i = body[0]; i < body[1]; i++) {
                String line = lines.get(i);
                if (!line.matches("^    [^ #][^:]*:\\s*$")) {
                    continue;
                }
                int[] pay = entry(lines, body, line.trim().substring(0, line.trim().length() - 1));
                if (pay == null || pay[0] != i) {
                    continue;
                }
                boolean has = false;
                for (int j = pay[0] + 1; j < pay[1]; j++) {
                    if (lines.get(j).startsWith("      enabled:")) {
                        has = true;
                        break;
                    }
                }
                if (!has) {
                    lines.add(i + 1, "      enabled: true");
                    notes.add("subscriptions.list." + line.trim().replace(":", "") + ".enabled=true");
                    body = body(lines, "subscriptions");
                }
            }
        }
        if (!notes.isEmpty()) {
            write(file.toPath(), String.join(System.lineSeparator(), lines));
        }
        return notes;
    }

    private static int indexOf(List<String> lines, String key) {
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).startsWith(key)) {
                return i;
            }
        }
        return -1;
    }

    /** Начало блока комментариев над строкой (до пустой строки). / Start of the comment block above a line. */
    private static int commentTop(List<String> lines, int index) {
        int top = index;
        while (top - 1 >= 0 && lines.get(top - 1).startsWith("#")) {
            top--;
        }
        return top;
    }

    /** Строки подпункта list.<key> (4 пробела) внутри раздела. / Lines of a list.<key> entry (4 spaces) inside a section. */
    private static int[] entry(List<String> lines, int[] body, String key) {
        for (int i = body[0]; i < body[1]; i++) {
            if (lines.get(i).startsWith("    " + key + ":")) {
                int end = i + 1;
                while (end < body[1] && (lines.get(end).startsWith("      ") || lines.get(end).isBlank())) {
                    end++;
                }
                while (end > i + 1 && lines.get(end - 1).isBlank()) {
                    end--;
                }
                return new int[] {i, end};
            }
        }
        return null;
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
                write(file.toPath(), String.join(System.lineSeparator(), lines));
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
        write(file.toPath(), String.join(System.lineSeparator(), lines));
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
            write(file.toPath(), String.join(System.lineSeparator(), lines));
        }
        return changed;
    }

    /**
     * 1.5.2: дописывает каждому виду привата пустые source и currency (пусто — как у карты, поведение не меняется)
     * и одну строку пояснения над types. Значения сервера не трогаются. Возвращает число дополненных видов.
     * 1.5.2: adds empty source and currency to every private type (empty — as the map, nothing changes)
     * and one explaining line above types. The server's values are left alone. Returns the number of completed types.
     */
    public static int typeSources(File file, String section, String mapsKey, List<String> hint) throws IOException {
        if (!file.isFile()) {
            return 0;
        }
        String before = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        List<String> lines = new ArrayList<>(List.of(before.split("\\R", -1)));
        int maps = child(lines, topKey(lines, section), mapsKey);
        if (maps < 0) {
            return 0;
        }
        List<Integer> typeLines = new ArrayList<>();
        for (int map : keys(lines, maps + 1, blockEnd(lines, maps, lines.size())).values()) {
            Integer types = keys(lines, map + 1, blockEnd(lines, map, lines.size())).get("types");
            if (types != null) {
                typeLines.add(types);
            }
        }
        // снизу вверх: добавленные строки не сдвигают то, что ещё не обработано / bottom-up, so added lines shift nothing ahead
        typeLines.sort(java.util.Comparator.reverseOrder());
        int changed = 0;
        for (int types : typeLines) {
            int typesEnd = blockEnd(lines, types, lines.size());
            List<Integer> list = new ArrayList<>(keys(lines, types + 1, typesEnd).values());
            list.sort(java.util.Comparator.reverseOrder());
            int here = 0;
            for (int type : list) {
                String line = lines.get(type);
                if (value(line).contains("{")) {
                    String add = (inline(line, "source") >= 0 ? "" : "source: \"\", ") + (inline(line, "currency") >= 0 ? "" : "currency: \"\", ");
                    int at = inline(line, "price");
                    if (at < 0) {
                        at = line.indexOf('{') + 1;
                    }
                    if (!add.isEmpty() && line.indexOf('}') > at) {
                        lines.set(type, line.substring(0, at) + add + line.substring(at));
                        here++;
                    }
                    continue;
                }
                Map<String, Integer> fields = keys(lines, type + 1, blockEnd(lines, type, typesEnd));
                if (fields.isEmpty()) {
                    continue;
                }
                int first = java.util.Collections.min(fields.values());
                String pad = " ".repeat(indent(lines.get(first)));
                List<String> add = new ArrayList<>();
                for (String key : List.of("source", "currency")) {
                    if (!fields.containsKey(key)) {
                        add.add(pad + key + ": \"\"");
                    }
                }
                if (!add.isEmpty()) {
                    lines.addAll(first, add);
                    here++;
                }
            }
            if (here > 0) {
                String pad = " ".repeat(indent(lines.get(types)));
                lines.addAll(types, hint.stream().map(text -> pad + text).toList());
                changed += here;
            }
        }
        if (changed == 0) {
            return 0;
        }
        String after = String.join(System.lineSeparator(), lines);
        try {
            new org.bukkit.configuration.file.YamlConfiguration().loadFromString(after);
        } catch (org.bukkit.configuration.InvalidConfigurationException exception) {
            return 0; // необычная запись — файл остаётся как был / an unusual layout: the file stays as it was
        }
        write(file.toPath(), after);
        return changed;
    }

    private static final Set<String> FREE_BLOCKS = Set.of("IRON_BLOCK", "GOLD_BLOCK", "DIAMOND_BLOCK", "EMERALD_BLOCK");

    /**
     * 1.5.2: новый стандарт приватов: незерит 71x71 только за донат-валюту, остальные блоки не продаются (их крафтят).
     * У всех, какие бы цены ни стояли; карта с source: item становится any, иначе эти блоки было бы негде взять.
     * Незерит, которому уже дали свою валюту, и свои виды из других блоков не трогаются.
     * 1.5.2: the new standard: netherite 71x71 only for the donation currency, other blocks are not sold (they are crafted).
     * For everyone, whatever the prices were; a map with source: item becomes any, or there would be nowhere to get the blocks.
     * Netherite that already has its own currency and own types of other blocks are left alone.
     */
    public static int privateStandard(File file, String donation) throws IOException {
        if (!file.isFile()) {
            return 0;
        }
        String before = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        org.bukkit.configuration.file.YamlConfiguration yml = new org.bukkit.configuration.file.YamlConfiguration();
        try {
            yml.loadFromString(before);
        } catch (org.bukkit.configuration.InvalidConfigurationException exception) {
            return 0;
        }
        org.bukkit.configuration.ConfigurationSection maps = yml.getConfigurationSection("private-blocks.maps");
        List<String> lines = new ArrayList<>(List.of(before.split("\\R", -1)));
        int changed = 0;
        for (String map : maps == null ? Set.<String>of() : maps.getKeys(false)) {
            org.bukkit.configuration.ConfigurationSection types = maps.getConfigurationSection(map + ".types");
            if (types == null) {
                continue;
            }
            boolean free = false;
            for (String id : types.getKeys(false)) {
                org.bukkit.configuration.ConfigurationSection type = types.getConfigurationSection(id);
                if (type == null) {
                    continue;
                }
                String block = type.getString("block", "").trim().toUpperCase(java.util.Locale.ROOT).replace("MINECRAFT:", "");
                Map<String, String> values = new java.util.LinkedHashMap<>();
                if (FREE_BLOCKS.contains(block)) {
                    free = true;
                    if (type.getDouble("price") > 0 || type.isString("price")) {
                        values.put("price", "0");
                    }
                } else if (block.equals("NETHERITE_BLOCK") && donation != null && type.getString("currency", "").isBlank()) {
                    values.put("size", "71");
                    if (type.getInt("height") > 0) {
                        values.put("height", "35");
                    }
                    values.put("source", "item");
                    values.put("currency", donation);
                    values.put("price", "20");
                }
                if (!values.isEmpty() && typeValues(lines, map, id, values)) {
                    changed++;
                }
            }
            if (free && !"any".equalsIgnoreCase(maps.getString(map + ".source", "any"))) {
                int at = child(lines, topKey(lines, "private-blocks"), "maps");
                Integer mapLine = keys(lines, at + 1, blockEnd(lines, at, lines.size())).get(map);
                Integer source = mapLine == null ? null : keys(lines, mapLine + 1, blockEnd(lines, mapLine, lines.size())).get("source");
                if (source != null) {
                    lines.set(source, " ".repeat(indent(lines.get(source))) + "source: any");
                    changed++;
                }
            }
        }
        if (changed == 0) {
            return 0;
        }
        String after = String.join(System.lineSeparator(), lines);
        try {
            new org.bukkit.configuration.file.YamlConfiguration().loadFromString(after);
        } catch (org.bukkit.configuration.InvalidConfigurationException exception) {
            return 0;
        }
        write(file.toPath(), after);
        return changed;
    }

    /** 1.5.7: карта.вид привата, у которых в файле уже записана цена. / map.type of private blocks that have a price written in the file. */
    public static Set<String> privatePrices(File file) {
        Set<String> known = new java.util.HashSet<>();
        if (!file.isFile()) {
            return known;
        }
        org.bukkit.configuration.ConfigurationSection maps = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(file).getConfigurationSection("private-blocks.maps");
        for (String map : maps == null ? Set.<String>of() : maps.getKeys(false)) {
            org.bukkit.configuration.ConfigurationSection types = maps.getConfigurationSection(map + ".types");
            for (String id : types == null ? Set.<String>of() : types.getKeys(false)) {
                if (types.isSet(id + ".price")) {
                    known.add(map + "." + id);
                }
            }
        }
        return known;
    }

    /**
     * 1.5.7: на новом сервере железо, золото, алмаз и изумруд сразу продаются. Сервер, который обновился, цен не просил: то, что
     * добавило обновление, получает цену 0 — серое в редакторе, включает админ. Записанные цены не трогаются.
     * 1.5.7: a new server sells iron, gold, diamond and emerald at once. An updated server didn't ask for prices: what the update has
     * added gets price 0 — grey in the editor, the admin turns it on. Written prices are left alone.
     */
    public static int unsoldPrivates(File file, Set<String> known) throws IOException {
        if (!file.isFile()) {
            return 0;
        }
        String before = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        org.bukkit.configuration.file.YamlConfiguration yml = new org.bukkit.configuration.file.YamlConfiguration();
        try {
            yml.loadFromString(before);
        } catch (org.bukkit.configuration.InvalidConfigurationException exception) {
            return 0;
        }
        org.bukkit.configuration.ConfigurationSection maps = yml.getConfigurationSection("private-blocks.maps");
        List<String> lines = new ArrayList<>(List.of(before.split("\\R", -1)));
        int changed = 0;
        for (String map : maps == null ? Set.<String>of() : maps.getKeys(false)) {
            org.bukkit.configuration.ConfigurationSection types = maps.getConfigurationSection(map + ".types");
            for (String id : types == null ? Set.<String>of() : types.getKeys(false)) {
                String block = types.getString(id + ".block", "").trim().toUpperCase(java.util.Locale.ROOT).replace("MINECRAFT:", "");
                if (!known.contains(map + "." + id) && FREE_BLOCKS.contains(block) && types.getDouble(id + ".price") > 0
                        && typeValues(lines, map, id, Map.of("price", "0"))) {
                    changed++;
                }
            }
        }
        if (changed > 0) {
            write(file.toPath(), String.join(before.contains("\r\n") ? "\r\n" : "\n", lines));
        }
        return changed;
    }

    private static boolean typeValues(List<String> lines, String map, String id, Map<String, String> values) {
        int maps = child(lines, topKey(lines, "private-blocks"), "maps");
        Integer mapLine = maps < 0 ? null : keys(lines, maps + 1, blockEnd(lines, maps, lines.size())).get(map);
        Integer types = mapLine == null ? null : keys(lines, mapLine + 1, blockEnd(lines, mapLine, lines.size())).get("types");
        Integer line = types == null ? null : keys(lines, types + 1, blockEnd(lines, types, lines.size())).get(id);
        if (line == null) {
            return false;
        }
        boolean flow = value(lines.get(line)).contains("{");
        for (Map.Entry<String, String> entry : values.entrySet()) {
            if (flow) {
                String text = lines.get(line);
                int at = inline(text, entry.getKey());
                if (at < 0) {
                    int open = text.indexOf('{') + 1;
                    lines.set(line, text.substring(0, open) + entry.getKey() + ": " + entry.getValue() + ", " + text.substring(open).stripLeading());
                    continue;
                }
                int from = at + entry.getKey().length() + 1;
                int to = from;
                while (to < text.length() && text.charAt(to) != ',' && text.charAt(to) != '}') {
                    to++;
                }
                lines.set(line, text.substring(0, from) + " " + entry.getValue() + text.substring(to));
            } else {
                Integer field = keys(lines, line + 1, blockEnd(lines, line, lines.size())).get(entry.getKey());
                if (field == null) {
                    Map<String, Integer> fields = keys(lines, line + 1, blockEnd(lines, line, lines.size()));
                    if (fields.isEmpty()) {
                        return false;
                    }
                    int first = java.util.Collections.min(fields.values());
                    lines.add(first, " ".repeat(indent(lines.get(first))) + entry.getKey() + ": " + entry.getValue());
                    continue;
                }
                lines.set(field, " ".repeat(indent(lines.get(field))) + entry.getKey() + ": " + entry.getValue());
            }
        }
        return true;
    }

    /** Где в строке {a: 1, b: 2} начинается ключ; -1 — нет. / Where a key starts in {a: 1, b: 2}; -1 — absent. */
    private static int inline(String line, String key) {
        Matcher matcher = Pattern.compile("[{,]\\s*(" + Pattern.quote(key) + "):").matcher(line);
        return matcher.find() ? matcher.start(1) : -1;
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
            write(file.toPath(), String.join(System.lineSeparator(), own));
        }
        return added;
    }

    // ------------------------------------------------------------------ 1.4.1: разовая починка / one-time repair

    /**
     * 1.5.0: дописать значения в конец списка section.key (в одну строку или столбиком), если их там нет. Пустой список не трогаем.
     * 1.5.0: append values to the list section.key (inline or one per line) unless present. An empty list is left alone.
     */
    public static List<String> addToList(File file, String section, String key, List<String> values) throws IOException {
        List<String> added = new ArrayList<>();
        if (!file.isFile()) {
            return added;
        }
        List<String> lines = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        int top = topKey(lines, section);
        int at = top < 0 ? -1 : child(lines, top, key);
        if (at < 0) {
            return added;
        }
        int end = blockEnd(lines, at, lines.size());
        String line = lines.get(at);
        int open = line.indexOf('[');
        int close = line.indexOf(']');
        Set<String> present = new HashSet<>();
        if (open >= 0 && close > open) {
            for (String part : line.substring(open + 1, close).split(",")) {
                if (!part.isBlank()) {
                    present.add(part.replaceAll("[\"'\\s]", "").toUpperCase(java.util.Locale.ROOT));
                }
            }
        } else {
            for (int i = at + 1; i < lines.size() && (i < end || lines.get(i).strip().startsWith("- ")); i++) {
                if (lines.get(i).strip().startsWith("- ")) {
                    present.add(lines.get(i).strip().substring(2).replaceAll("#.*$", "").replaceAll("[\"'\\s]", "").toUpperCase(java.util.Locale.ROOT));
                    end = Math.max(end, i + 1);
                    open = -2 - i; // последняя строка списка / the last list line
                }
            }
        }
        if (present.isEmpty()) {
            return added;
        }
        for (String value : values) {
            if (!present.contains(value)) {
                added.add(section + "." + key + ": " + value);
            }
        }
        if (added.isEmpty()) {
            return added;
        }
        List<String> fresh = values.stream().filter(value -> !present.contains(value)).toList();
        if (open >= 0) {
            lines.set(at, line.substring(0, close).stripTrailing() + ", " + String.join(", ", fresh) + line.substring(close));
        } else {
            int last = -2 - open;
            String indent = lines.get(last).substring(0, lines.get(last).indexOf('-'));
            for (int i = 0; i < fresh.size(); i++) {
                lines.add(last + 1 + i, indent + "- " + fresh.get(i));
            }
        }
        write(file.toPath(), String.join(System.lineSeparator(), lines));
        return added;
    }

    /**
     * Свободные списки админа: сюда ничего не дописывается (удалённое админом не возвращается).
     * The admin's free lists: nothing is added inside them (what the admin removed doesn't come back).
     */
    public static final Map<String, Set<String>> FREE_LISTS = Map.ofEntries(
            Map.entry("world-groups", Set.of("*")), Map.entry("group-names", Set.of("*")),
            Map.entry("playtime-rewards", Set.of("rewards")), Map.entry("bank", Set.of("levels")),
            Map.entry("exchange", Set.of("rates")), Map.entry("protection", Set.of("limits")),
            Map.entry("loans", Set.of("max-by-bank-level")), Map.entry("term-deposits", Set.of("plans")),
            Map.entry("daily", Set.of("multipliers")), Map.entry("subscriptions", Set.of("list")),
            Map.entry("coins", Set.of("denominations")), Map.entry("pay-limit", Set.of("limits")),
            Map.entry("donations", Set.of("bonus")), Map.entry("earnings", Set.of("mobs", "ores")),
            Map.entry("server-goals", Set.of("goals")), Map.entry("promo-codes", Set.of("codes")),
            Map.entry("top-rewards", Set.of("periods")), Map.entry("private-blocks", Set.of("maps")),
            Map.entry("auction", Set.of("tax", "limits", "price-limits")), Map.entry("quests", Set.of("pool")),
            Map.entry("pass", Set.of("levels", "map-levels")), Map.entry("economy-events", Set.of("list")),
            Map.entry("mines", Set.of("default-blocks")), Map.entry("subscriptions.list", Set.of("*")),
            Map.entry("menu", Set.of("buttons")), Map.entry("command-costs", Set.of("commands")),
            Map.entry("dupe-watch", Set.of("items")), Map.entry("orders", Set.of("limits", "tax")), Map.entry("market", Set.of("daily-sell-limit")), Map.entry("wipe-schedule", Set.of("rewards")),
            Map.entry("donation-market", Set.of("tax", "limits", "price-limits")),
            Map.entry("votes", Set.of("streak", "sites")), Map.entry("sell-chests", Set.of("daily-limit")), Map.entry("menu.admin", Set.of("buttons")));

    /**
     * 1.4.1: разовая починка config.yml. Разделы встают в порядке нового файла (с его комментариями), недостающие
     * настройки дописываются на всех уровнях, пустые значения там, где в новом файле true/false, получают значение
     * из нового файла, строки, из которых пропало «false», восстанавливаются. Значения админа не меняются; разделы,
     * которых нет в новом файле, остаются в конце. Разделы из {@code drop} удаляются (уже перенесённые старые).
     * 1.4.1: a one-time config.yml repair. Sections go in the order of the new file (with its comments), missing settings
     * are added at every level, empty values where the new file has true/false get the new file's value, strings that
     * lost "false" are restored. The admin's values are kept; sections the new file doesn't have stay at the end.
     * Sections in {@code drop} are removed (old ones that were already moved).
     *
     * @return что сделано / what was done
     */
    public static List<String> repair(InputStream defaults, File file, Set<String> drop) throws IOException {
        List<String> notes = new ArrayList<>();
        if (defaults == null || !file.isFile()) {
            return notes;
        }
        byte[] templateBytes = defaults.readAllBytes();
        List<String> template = List.of(new String(templateBytes, StandardCharsets.UTF_8).split("\\R", -1));
        List<String> own = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        // 1. порядок разделов / the order of sections
        List<String> ordered = reorderTop(own, template, drop, notes, true, true);
        // настройки внутри разделов — тоже по порядку нового файла и с его комментариями (свободные списки не трогаем)
        // settings inside sections — also in the new file's order with its comments (free lists are left alone)
        for (String section : topKeys(template)) {
            if (!FREE_LISTS.getOrDefault(section, Set.of()).contains("*")) {
                ordered = reorderChildren(ordered, template, section, false);
            }
        }
        if (!ordered.equals(own)) {
            write(file.toPath(), String.join(System.lineSeparator(), ordered));
            notes.add("sections in the order of the new file");
        }
        // 2. недостающие настройки / missing settings
        for (String section : topKeys(template)) {
            if (FREE_LISTS.getOrDefault(section, Set.of()).contains("*")) {
                continue;
            }
            Set<String> skip = new HashSet<>(FREE_LISTS.getOrDefault(section, Set.of()));
            String mapsKey = section.equals("private-blocks") ? "maps" : null;
            if (mapsKey != null) {
                skip = new HashSet<>(Set.of("types", "flags", "effects.list"));
            }
            List<String> added = addMissingNested(new java.io.ByteArrayInputStream(templateBytes), file, section, mapsKey, skip, null);
            if (!added.isEmpty()) {
                notes.add("added " + String.join(", ", added));
            }
        }
        // после дописывания записи могут совпасть с новыми — ещё раз по порядку и с комментариями
        // after adding, entries may match the new ones — order and comments once more
        List<String> sections = new ArrayList<>();
        for (String section : topKeys(template)) {
            if (!FREE_LISTS.getOrDefault(section, Set.of()).contains("*")) {
                sections.add(section);
            }
        }
        refreshEntries(file, template, sections);
        // 3. пустые значения и пропавшее «false» / empty values and lost "false"
        fillBlanks(file, template, notes);
        return notes;
    }

    /**
     * 1.4.1: разовая починка файла шаблонов (holograms-templates.yml, traders-templates.yml, cases-templates.yml, shop.yml):
     * разделы и записи {@code section} — в порядке нового файла с его комментариями, свои записи админа — после них;
     * в записях с тем же именем дописываются недостающие настройки ({@code fill}); пустые true/false восстанавливаются.
     * 1.4.1: a one-time repair of a templates file: sections and the entries of {@code section} in the new file's order with
     * its comments, the admin's own entries after them; entries with the same name get missing settings ({@code fill});
     * empty true/false values are restored.
     */
    public static List<String> repairTemplates(InputStream defaults, File file, String section, boolean fill) throws IOException {
        List<String> notes = new ArrayList<>();
        if (defaults == null || !file.isFile()) {
            return notes;
        }
        byte[] templateBytes = defaults.readAllBytes();
        List<String> template = List.of(new String(templateBytes, StandardCharsets.UTF_8).split("\\R", -1));
        List<String> own = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        // старая раскладка файла (нет разделов нового) — порядок не трогаем / an old layout — the order is left alone
        boolean sameLayout = fill || new HashSet<>(topKeys(own)).containsAll(topKeys(template));
        List<String> ordered = sameLayout ? reorderTop(own, template, Set.of(), notes, false, fill) : own;
        if (section != null) {
            ordered = reorderChildren(ordered, template, section, fill);
        }
        if (!ordered.equals(own)) {
            write(file.toPath(), String.join(System.lineSeparator(), ordered));
            notes.add("entries in the order of the new file");
        }
        if (fill && section != null) {
            List<String> added = addMissingNested(new java.io.ByteArrayInputStream(templateBytes), file, section, null, Set.of(), null);
            if (!added.isEmpty()) {
                notes.add("added " + String.join(", ", added));
            }
        }
        if (section != null && sameLayout) {
            refreshEntries(file, template, List.of(section));
        }
        fillBlanks(file, template, notes);
        return notes;
    }

    /**
     * Пустое значение у настройки, которая в новом файле true/false, — это пропавшее «false»: ставим false.
     * Строка, из которой пропало «false» (useSSL=&...), получает значение нового файла.
     * An empty value of a setting that is true/false in the new file is a lost "false": put false.
     * A string that lost "false" (useSSL=&...) gets the new file's value.
     */
    static void fillBlanks(File file, List<String> template, List<String> notes) throws IOException {
        List<String> own = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        Map<String, String> templateValues = scalarPaths(template);
        Set<String> booleanKeys = new HashSet<>();
        for (Map.Entry<String, String> entry : templateValues.entrySet()) {
            String clean = unquote(entry.getValue());
            if (clean.equals("true") || clean.equals("false")) {
                String full = entry.getKey();
                booleanKeys.add(full.substring(full.lastIndexOf('.') + 1));
            }
        }
        List<String> fixed = new ArrayList<>();
        String[] path = new String[64];
        for (int i = 0; i < own.size(); i++) {
            String line = own.get(i);
            if (!content(line) || line.trim().startsWith("-")) {
                continue;
            }
            Matcher matcher = ANY_KEY.matcher(line);
            if (!matcher.find()) {
                continue;
            }
            int depth = Math.min(indent(line) / 2, path.length - 1);
            path[depth] = matcher.group(2);
            String full = String.join(".", java.util.Arrays.copyOf(path, depth + 1));
            String rest = matcher.group(3);
            String comment = "";
            String value = rest.trim();
            if (value.startsWith("#")) {
                comment = value;
                value = "";
            } else if (!value.startsWith("\"") && !value.startsWith("'") && value.contains(" #")) {
                comment = value.substring(value.indexOf(" #")).trim();
                value = value.substring(0, value.indexOf(" #")).trim();
            }
            String expected = templateValues.get(full);
            String replacement = null;
            if (value.isEmpty() && !hasChildren(own, i)) {
                String clean = expected == null ? null : unquote(expected);
                if (clean != null ? clean.equals("true") || clean.equals("false") : booleanKeys.contains(matcher.group(2))) {
                    replacement = "false";
                }
            } else if (expected != null && !value.isEmpty() && expected.contains("false") && !value.equals(expected)
                    && expected.replace("false", "").equals(value)) {
                replacement = expected;
            }
            if (replacement != null) {
                own.set(i, matcher.group(1) + matcher.group(2) + ": " + replacement + (comment.isEmpty() ? "" : "   " + comment));
                fixed.add(full);
            }
        }
        if (!fixed.isEmpty()) {
            write(file.toPath(), String.join(System.lineSeparator(), own));
            notes.add("empty values restored: " + String.join(", ", fixed));
        }
    }

    private static String unquote(String value) {
        String text = value.trim();
        if (text.length() > 1 && (text.startsWith("\"") && text.endsWith("\"") || text.startsWith("'") && text.endsWith("'"))) {
            return text.substring(1, text.length() - 1);
        }
        return text;
    }

    private static boolean hasChildren(List<String> lines, int line) {
        int level = indent(lines.get(line));
        for (int i = line + 1; i < lines.size(); i++) {
            if (!content(lines.get(i))) {
                continue;
            }
            return indent(lines.get(i)) > level || indent(lines.get(i)) == level && lines.get(i).trim().startsWith("-");
        }
        return false;
    }

    /** Пути и значения всех простых настроек файла. / Paths and values of every plain setting. */
    static Map<String, String> scalarPaths(List<String> lines) {
        Map<String, String> out = new java.util.HashMap<>();
        String[] path = new String[64];
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (!content(line) || line.trim().startsWith("-")) {
                continue;
            }
            Matcher matcher = ANY_KEY.matcher(line);
            if (!matcher.find()) {
                continue;
            }
            int depth = Math.min(indent(line) / 2, path.length - 1);
            path[depth] = matcher.group(2);
            String rest = matcher.group(3).trim();
            if (rest.isEmpty() || rest.startsWith("#")) {
                continue;
            }
            int hash = rest.indexOf(" #");
            if (hash >= 0 && !rest.startsWith("\"") && !rest.startsWith("'")) {
                rest = rest.substring(0, hash).trim();
            }
            out.put(String.join(".", java.util.Arrays.copyOf(path, depth + 1)), rest);
        }
        return out;
    }

    private static List<String> topKeys(List<String> lines) {
        List<String> keys = new ArrayList<>();
        for (String line : lines) {
            Matcher matcher = TOP_KEY.matcher(line);
            if (matcher.find()) {
                keys.add(matcher.group(1));
            }
        }
        return keys;
    }

    /** Блоки верхнего уровня: ключ → [начало ключа, конец тела). / Top-level blocks: key → [key line, body end). */
    private static Map<String, int[]> topBlocks(List<String> lines) {
        Map<String, int[]> blocks = new java.util.LinkedHashMap<>();
        for (int i = 0; i < lines.size(); i++) {
            Matcher matcher = TOP_KEY.matcher(lines.get(i));
            if (!matcher.find()) {
                continue;
            }
            int end = i + 1;
            int last = i;
            while (end < lines.size() && !TOP_KEY.matcher(lines.get(end)).find()) {
                String text = lines.get(end);
                if (!text.isBlank() && (text.startsWith(" ") || text.startsWith("-"))) {
                    last = end;
                }
                end++;
            }
            blocks.putIfAbsent(matcher.group(1), new int[] {i, last + 1});
        }
        return blocks;
    }

    /**
     * Новый порядок: шапка и комментарии разделов — из нового файла, тело раздела — из файла сервера (или новое,
     * если раздела нет). Разделы, которых нет в новом файле, — в конце.
     * The new order: the header and section comments come from the new file, a section's body from the server's file
     * (or the new one if the section is missing). Sections the new file lacks go to the end.
     */
    static List<String> reorderTop(List<String> own, List<String> template, Set<String> drop, List<String> notes, boolean header,
                                   boolean addMissing) {
        Map<String, int[]> ownBlocks = topBlocks(own);
        Map<String, int[]> templateBlocks = topBlocks(template);
        if (ownBlocks.isEmpty() || templateBlocks.isEmpty()) {
            return own;
        }
        List<String> out = new ArrayList<>();
        int cursor = 0;
        for (Map.Entry<String, int[]> entry : templateBlocks.entrySet()) {
            int[] block = entry.getValue();
            int[] mine = ownBlocks.get(entry.getKey());
            if (mine == null && !addMissing) {
                // раздела нет и добавлять не нужно — без его комментариев / no section and nothing to add — skip its comments
                cursor = block[1];
                continue;
            }
            out.addAll(template.subList(cursor, block[0])); // комментарии перед разделом / comments before the section
            if (mine != null) {
                out.addAll(own.subList(mine[0], mine[1]));
            } else {
                out.addAll(template.subList(block[0], block[1]));
            }
            cursor = block[1];
        }
        out.addAll(template.subList(cursor, template.size()));
        List<String> extra = new ArrayList<>();
        for (Map.Entry<String, int[]> entry : ownBlocks.entrySet()) {
            if (templateBlocks.containsKey(entry.getKey())) {
                continue;
            }
            if (drop.contains(entry.getKey())) {
                notes.add("removed the old section " + entry.getKey());
                continue;
            }
            extra.addAll(own.subList(entry.getValue()[0], entry.getValue()[1]));
        }
        if (!extra.isEmpty()) {
            while (!out.isEmpty() && out.get(out.size() - 1).isBlank()) {
                out.remove(out.size() - 1);
            }
            if (!header) {
                out.addAll(extra);
                out.add("");
                return out;
            }
            out.add("");
            out.add("# ----------------------------------------------------------------------------");
            out.add("#  Настройки, которых нет в этой версии (оставлены как были) / Settings this version doesn't have (kept as they were)");
            out.add("# ----------------------------------------------------------------------------");
            out.addAll(extra);
            out.add("");
        }
        return out;
    }


    /** Записи раздела: имя → [начало комментариев, строка ключа, конец]. / Section entries: name → [comments, key, end]. */
    private static Map<String, int[]> entries(List<String> lines, int start, int end) {
        Map<String, int[]> out = new java.util.LinkedHashMap<>();
        int level = childIndent(lines, start, end);
        if (level < 0) {
            return out;
        }
        List<Integer> keyLines = new ArrayList<>();
        for (int i = start; i < end; i++) {
            String line = lines.get(i);
            if (content(line) && indent(line) == level && ANY_KEY.matcher(line).find() && !line.trim().startsWith("-")) {
                keyLines.add(i);
            }
        }
        int previousEnd = start;
        for (int k = 0; k < keyLines.size(); k++) {
            int key = keyLines.get(k);
            int limit = k + 1 < keyLines.size() ? keyLines.get(k + 1) : end;
            int last = key;
            for (int i = key + 1; i < limit; i++) {
                String text = lines.get(i);
                if (!text.isBlank() && indent(text) > level) {
                    last = i;
                }
            }
            Matcher matcher = ANY_KEY.matcher(lines.get(key));
            matcher.find();
            out.putIfAbsent(matcher.group(2), new int[] {previousEnd, key, last + 1});
            previousEnd = last + 1;
        }
        return out;
    }

    /**
     * Записи раздела {@code section} — в порядке нового файла с его комментариями; записи админа, которых нет в новом
     * файле, — после них со своими комментариями. Новые записи добавляются, только если {@code fill}.
     * The entries of {@code section} in the new file's order with its comments; the admin's entries the new file
     * doesn't have follow with their own comments. New entries are added only when {@code fill}.
     */
    static List<String> reorderChildren(List<String> own, List<String> template, String section, boolean fill) {
        int ownKey = topKey(own, section);
        int templateKey = topKey(template, section);
        if (ownKey < 0 || templateKey < 0) {
            return own;
        }
        int ownEnd = topBlocks(own).get(section)[1];
        int templateEnd = topBlocks(template).get(section)[1];
        Map<String, int[]> mine = entries(own, ownKey + 1, ownEnd);
        Map<String, int[]> theirs = entries(template, templateKey + 1, templateEnd);
        if (mine.isEmpty() || theirs.isEmpty() || childIndent(own, ownKey + 1, ownEnd) != childIndent(template, templateKey + 1, templateEnd)) {
            return own;
        }
        List<String> body = new ArrayList<>();
        for (Map.Entry<String, int[]> entry : theirs.entrySet()) {
            int[] t = entry.getValue();
            int[] o = mine.get(entry.getKey());
            if (o == null && !fill) {
                continue;
            }
            body.addAll(template.subList(t[0], t[1]));
            if (o != null && sameIgnoringComments(own.subList(o[1], o[2]), template.subList(t[1], t[2]))) {
                body.addAll(template.subList(t[1], t[2])); // те же значения — с комментариями нового файла / same values — new comments
            } else if (o != null) {
                body.addAll(own.subList(o[1], o[2]));
            } else {
                body.addAll(template.subList(t[1], t[2]));
            }
        }
        for (Map.Entry<String, int[]> entry : mine.entrySet()) {
            if (!theirs.containsKey(entry.getKey())) {
                int[] o = entry.getValue();
                body.addAll(own.subList(o[0], o[2]));
            }
        }
        // хвост раздела нового файла (закомментированные примеры) / the new file's section tail (commented examples)
        int templateLast = 0;
        for (int[] t : theirs.values()) {
            templateLast = Math.max(templateLast, t[2]);
        }
        if (templateLast < templateEnd) {
            body.addAll(template.subList(templateLast, templateEnd));
        }
        List<String> out = new ArrayList<>(own.subList(0, ownKey + 1));
        out.addAll(body);
        out.addAll(own.subList(ownEnd, own.size()));
        return out;
    }



    private static void refreshEntries(File file, List<String> template, List<String> sections) throws IOException {
        List<String> own = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        List<String> ordered = own;
        for (String section : sections) {
            ordered = reorderChildren(ordered, template, section, false);
        }
        if (!ordered.equals(own)) {
            write(file.toPath(), String.join(System.lineSeparator(), ordered));
        }
    }

    /** Те же строки без комментариев и пробелов в конце. / The same lines without comments and trailing spaces. */
    static boolean sameIgnoringComments(List<String> a, List<String> b) {
        return stripComments(a).equals(stripComments(b));
    }

    private static List<String> stripComments(List<String> lines) {
        List<String> out = new ArrayList<>();
        for (String line : lines) {
            if (!content(line)) {
                continue;
            }
            boolean quoted = false;
            int cut = line.length();
            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                if (ch == '"') {
                    quoted = !quoted;
                } else if (ch == '#' && !quoted && i > 0 && Character.isWhitespace(line.charAt(i - 1))) {
                    cut = i;
                    break;
                }
            }
            out.add(line.substring(0, cut).stripTrailing());
        }
        return out;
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

    /** К какой карте относится предмет: все его миры — одного вида; иначе null. / The map an item belongs to: all its worlds are of one kind, else null. */
    private static String itemMap(List<String> worlds) {
        String kind = null;
        for (String world : worlds) {
            String name = world.trim().toLowerCase(java.util.Locale.ROOT);
            String one = name.contains("anarchy") ? "anarchy" : name.contains("survival") ? "survival" : Set.of("hub", "lobby", "spawn").contains(name) ? "hub" : null;
            if (one == null || kind != null && !kind.equals(one)) {
                return null;
            }
            kind = one;
        }
        return kind;
    }

    /**
     * 1.5.4: предметы в руке. Предмет хаба открывает hub, Анархии — anarchy, Выживания — survival; вид и миры предмета не меняются.
     * Нет предмета для хаба, Анархии или Выживания — добавляется. Предметы других карт не трогаются. Возвращает число правок.
     * 1.5.4: the hand items. The hub's item opens hub, Anarchy's — anarchy, Survival's — survival; its look and worlds stay. No item for
     * the hub, Anarchy or Survival — it is added. Items of other maps are not touched. Returns the number of changes.
     */
    public static int menuItems(File file) throws IOException {
        List<String> lines = new ArrayList<>(Files.readAllLines(file.toPath(), StandardCharsets.UTF_8));
        int[] body = body(lines, "menu-items");
        if (body == null) {
            return 0;
        }
        org.bukkit.configuration.ConfigurationSection items = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(file).getConfigurationSection("menu-items.items");
        Integer top = keys(lines, body[0], body[1]).get("items");
        if (items == null || top == null || !blank(value(lines.get(top)))) {
            return 0;
        }
        // на каждом наборе миров — один предмет меню: тот, что в 9-й ячейке, иначе первый / one menu item per set of worlds: slot 9, else the first
        Map<String, String> chosen = new java.util.LinkedHashMap<>();
        Map<String, String> kinds = new java.util.HashMap<>();
        for (String id : items.getKeys(false)) {
            String kind = items.isString(id + ".open") && !items.getString(id + ".open", "").isBlank() ? itemMap(items.getStringList(id + ".worlds")) : null;
            if (kind == null) {
                continue;
            }
            kinds.put(id, kind);
            String worlds = new java.util.TreeSet<>(items.getStringList(id + ".worlds").stream().map(w -> w.toLowerCase(java.util.Locale.ROOT)).toList()).toString();
            if (!chosen.containsKey(worlds) || items.getInt(id + ".slot", 8) == 8 && items.getInt(chosen.get(worlds) + ".slot", 8) != 8) {
                chosen.put(worlds, id);
            }
        }
        int changes = 0;
        for (String id : chosen.values()) {
            String kind = kinds.get(id);
            if (kind.equalsIgnoreCase(items.getString(id + ".open"))) {
                continue;
            }
            Integer line = keys(lines, top + 1, blockEnd(lines, top, body[1])).get(id);
            if (line == null) {
                continue;
            }
            for (int i = line; i < blockEnd(lines, line, body[1]); i++) {
                String text = lines.get(i);
                String next = i > line ? text.replaceFirst("^(\\s+open:\\s*)[^#]*?(\\s+#.*)?$", "$1" + kind + "$2") : text.replaceFirst("([{,]\\s*open:\\s*)[^,}]+", "$1" + kind);
                if (!next.equals(text)) {
                    lines.set(i, next);
                    changes++;
                    break;
                }
            }
        }
        // предмет главного меню открывает меню экономики / the main-menu item opens the economy menu
        for (String id : items.getKeys(false)) {
            Integer line = "main".equalsIgnoreCase(items.getString(id + ".open")) ? keys(lines, top + 1, blockEnd(lines, top, body[1])).get(id) : null;
            for (int i = line == null ? 0 : line; line != null && i < blockEnd(lines, line, body[1]); i++) {
                String next = lines.get(i).replaceFirst("(^\\s+|[{,]\\s*)open:(\\s*)[\"']?main[\"']?(?=\\s|,|}|$)", "$1action:$2menu")
                        .replace("{t:cmx-main}", "{t:cmx-classic}").replace("{t:mi-lore-main}", "{t:cmx-lore-classic}");
                if (!next.equals(lines.get(i))) {
                    lines.set(i, next);
                    changes++;
                }
            }
        }
        int level = childIndent(lines, top + 1, blockEnd(lines, top, body[1]));
        String pad = " ".repeat(level < 0 ? 4 : level);
        List<String> fresh = new ArrayList<>();
        for (String kind : List.of("hub", "anarchy", "survival")) {
            if (kinds.containsValue(kind) || items.contains(kind)) {
                continue;
            }
            fresh.add(pad + kind + ":");
            fresh.add(pad + "  worlds: [" + (kind.equals("hub") ? "hub, lobby, spawn" : kind.equals("anarchy") ? "anarchy" : "survival, survival1") + "]");
            fresh.add(pad + "  slot: 8");
            fresh.add(pad + "  material: NETHER_STAR");
            fresh.add(pad + "  name: \"{t:cmx-title-" + kind + "}\"");
            fresh.add(pad + "  lore: [\"{t:mi-lore-" + kind + "}\", \"\", \"{t:mi-click}\"]");
            fresh.add(pad + "  open: " + kind);
            changes++;
        }
        lines.addAll(top + 1, fresh);
        if (changes > 0) {
            write(file.toPath(), String.join("\n", lines) + "\n");
        }
        return changes;
    }

    /**
     * 1.5.5: общий предмет ("*", action: menu, стандартное название) открывает меню хаба; изменённый вами не трогается.
     * 1.5.5: the common item ("*", action: menu, the stock name) opens the hub menu; one you changed is left alone.
     */
    public static boolean hubItem(File file) throws IOException {
        List<String> lines = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        org.bukkit.configuration.ConfigurationSection items = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(file).getConfigurationSection("menu-items.items");
        int top = child(lines, topKey(lines, "menu-items"), "items");
        boolean changed = false;
        for (String id : items == null || top < 0 ? Set.<String>of() : items.getKeys(false)) {
            int line = child(lines, top, id);
            if (line < 0 || !items.getStringList(id + ".worlds").contains("*") || !"menu".equalsIgnoreCase(items.getString(id + ".action"))
                    || !items.getString(id + ".open", "").isBlank() || !items.getString(id + ".name", "").contains("{t:cmx-classic}")) {
                continue;
            }
            int end = blockEnd(lines, line, lines.size());
            for (int i = line; i < Math.max(end, line + 1); i++) {
                String next = lines.get(i).replaceFirst("(^\\s+|[{,]\\s*)action:(\\s*)[\"']?menu[\"']?(?=\\s|,|}|$)", "$1open:$2hub")
                        .replace("COMPASS", "CLOCK").replace("{t:cmx-classic}", "{t:cmx-title-hub}").replace("{t:cmx-lore-classic}", "{t:mi-lore-hub}");
                changed |= !next.equals(lines.get(i));
                lines.set(i, next);
            }
        }
        if (changed) {
            write(file.toPath(), String.join("\n", lines));
        }
        return changed;
    }

    /**
     * 1.5.5: готовые предметы меню (звезда со стандартным названием) становятся часами: из часов ничего не скрафтить. Свои не трогаются.
     * 1.5.5: the stock menu items (a star with the stock name) become clocks: nothing is crafted from a clock. Your own ones stay.
     */
    public static boolean clockItems(File file) throws IOException {
        List<String> lines = new ArrayList<>(List.of(Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        org.bukkit.configuration.ConfigurationSection items = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(file).getConfigurationSection("menu-items.items");
        int top = child(lines, topKey(lines, "menu-items"), "items");
        boolean changed = false;
        for (String id : items == null || top < 0 ? Set.<String>of() : items.getKeys(false)) {
            int line = child(lines, top, id);
            String name = items.getString(id + ".name", "");
            if (line < 0 || !"NETHER_STAR".equalsIgnoreCase(items.getString(id + ".material"))
                    || List.of("hub", "anarchy", "survival").stream().noneMatch(kind -> name.contains("{t:cmx-title-" + kind + "}"))) {
                continue;
            }
            int end = blockEnd(lines, line, lines.size());
            for (int i = line; i < Math.max(end, line + 1); i++) {
                String next = lines.get(i).replaceFirst("(^\\s+|[{,]\\s*)(material:\\s*[\"']?)(?i:NETHER_STAR)", "$1$2CLOCK");
                changed |= !next.equals(lines.get(i));
                lines.set(i, next);
            }
        }
        if (changed) {
            write(file.toPath(), String.join("\n", lines));
        }
        return changed;
    }

    /** Начало пояснения про призы карт в cases-templates.yml. / The start of the note about per-map prizes. */
    static final String CASE_MAPS_NOTE = "# Свои призы на каждой карте (maps).";

    /**
     * 1.5.0: в каждый кейс дописывается пустая строка maps (свои призы карт), над cases: — пояснение с примером.
     * Остальное в файле не меняется. Кейс, где maps уже есть, не трогается.
     * 1.5.0: every case gets an empty maps line (a map's own prizes) and a note with an example goes above cases:.
     * Nothing else changes; a case that already has maps is left alone.
     */
    public static String addCaseMaps(String text, String stock) {
        String nl = text.contains("\r\n") ? "\r\n" : "\n";
        List<String> own = new ArrayList<>(List.of(text.split("\\R", -1)));
        int section = topKey(own, "cases");
        if (section < 0 || !blank(value(own.get(section)))) {
            return text;
        }
        boolean changed = false;
        Map<String, Integer> cases = keys(own, section + 1, blockEnd(own, section, own.size()));
        for (String name : cases.keySet()) {
            Integer at = keys(own, section + 1, blockEnd(own, section, own.size())).get(name);
            if (at == null || !blank(value(own.get(at)))) {
                continue; // кейс в одну строку {…} / an inline case
            }
            Map<String, Integer> inside = keys(own, at + 1, blockEnd(own, at, own.size()));
            if (inside.isEmpty() || inside.containsKey("maps")) {
                continue;
            }
            int before = inside.getOrDefault("rewards", inside.values().iterator().next());
            String line = own.get(before);
            String indent = line.substring(0, line.length() - line.stripLeading().length());
            own.add(before, indent + "maps: {}   # свои призы карт / a map's own prizes: /ibcase template map " + name + " here copy");
            changed = true;
        }
        if (!changed) {
            return text;
        }
        if (stock != null && !text.contains(CASE_MAPS_NOTE)) {
            List<String> template = List.of(stock.split("\\R", -1));
            int from = template.indexOf(CASE_MAPS_NOTE);
            int to = from;
            while (from >= 0 && to < template.size() && template.get(to).startsWith("#")) {
                to++;
            }
            if (from >= 0) {
                List<String> note = new ArrayList<>(template.subList(from, to));
                note.add("");
                int place = topKey(own, "cases");
                while (place > 0 && own.get(place - 1).startsWith("#")) {
                    place--; // над комментарием раздела / above the section's comment
                }
                own.addAll(place, note);
            }
        }
        return String.join(nl, own);
    }

    /**
     * 1.5.4: новые призы у стандартных кейсов — у всех, и если список правили (прежний файл остаётся копией); новые привилегии — в конец ranks.
     * Кейсы со своими названиями, цены и вид не меняются. / New prizes of the stock cases for everyone, edited lists too (the old file is kept);
     * new privileges after ranks. Cases with your own names, prices and looks stay.
     */
    public static String casePrizes(String text, String stock) {
        String eol = text.contains("\r\n") ? "\r\n" : "\n";
        java.util.List<String> lines = new java.util.ArrayList<>(java.util.List.of(text.replace("\r\n", "\n").split("\n", -1)));
        java.util.List<String> fresh = java.util.List.of(stock.replace("\r\n", "\n").split("\n", -1));
        boolean changed = false;
        for (String id : java.util.List.of("daily", "common", "rare", "donate", "legendary")) {
            int[] next = block(fresh, id, "rewards");
            if (next == null) {
                continue;
            }
            java.util.List<String> prizes = new java.util.ArrayList<>(fresh.subList(next[0], next[1]));
            int[] own = block(lines, id, "rewards");
            if (own != null) {
                changed |= !lines.subList(own[0], own[1]).equals(prizes);
                lines.subList(own[0], own[1]).clear();
                lines.addAll(own[0], prizes);
            }
            // свои призы карт заслонили бы новые / a map's own prizes would hide the new ones
            int[] maps = block(lines, id, "maps");
            if (maps != null && maps[1] - maps[0] > 1) {
                lines.subList(maps[0], maps[1]).clear();
                lines.add(maps[0], "    maps: {}");
                changed = true;
            }
        }
        int ranks = lines.indexOf("ranks:");
        int from = fresh.indexOf("  warden:");
        if (ranks >= 0 && from > 0) {
            int end = ranks + 1;
            while (end < lines.size() && (lines.get(end).startsWith("  ") || lines.get(end).isBlank())) {
                end++;
            }
            while (end > ranks + 1 && lines.get(end - 1).isBlank()) {
                end--;
            }
            java.util.List<String> add = new java.util.ArrayList<>();
            for (int i = from; i < fresh.size() && fresh.get(i).startsWith("  "); i += 5) {
                if (!lines.subList(ranks, end).contains(fresh.get(i))) {
                    add.addAll(fresh.subList(i, i + 5));
                }
            }
            changed |= !add.isEmpty();
            lines.addAll(end, add);
        }
        return changed ? String.join(eol, lines) : text;
    }

    /** Строки настройки кейса вместе с вложенными: [с, до). / The lines of a case's setting with the nested ones. */
    private static int[] block(java.util.List<String> lines, String id, String key) {
        int at = lines.indexOf("cases:");
        if (at < 0) {
            return null;
        }
        do {
            at++;
        } while (at < lines.size() && !lines.get(at).stripTrailing().matches("  [\"']?" + id + "[\"']?:"));
        for (at++; at < lines.size(); at++) {
            String line = lines.get(at);
            if (line.matches("( {0,2})[^\\s#].*")) {
                return null;
            }
            if (line.startsWith("    " + key + ":")) {
                int to = at + 1;
                while (to < lines.size() && (lines.get(to).matches("    ( |-).*"))) {
                    to++;
                }
                return new int[] {at, to};
            }
        }
        return null;
    }

    /** 1.5.4: NPC-скупщик сразу открывает окно для вещей (заготовка из ранних сборок 1.5.4). / The buyer NPC opens the window at once. */
    public static String buyerWindow(String text) {
        return text.replaceAll("(?m)^(\\s+action: )[\"']?buyer[\"']?([ \\t]*(?:#.*)?\\r?)$", "$1buyer:put$2");
    }

    /** Занятые места меню. / The busy places of a menu. */
    private static Set<Integer> busy(org.bukkit.configuration.file.YamlConfiguration yaml) {
        org.bukkit.configuration.ConfigurationSection buttons = yaml.getConfigurationSection("items");
        Set<Integer> busy = new HashSet<>();
        for (String name : buttons == null ? Set.<String>of() : buttons.getKeys(false)) {
            org.bukkit.configuration.ConfigurationSection one = buttons.getConfigurationSection(name);
            if (one != null) {
                busy.add(one.getInt("slot", -1));
                for (Object slot : one.getList("slots", List.of())) {
                    Matcher range = Pattern.compile("(\\d+)(?:\\s*-\\s*(\\d+))?").matcher(String.valueOf(slot));
                    if (range.matches()) {
                        int from = Integer.parseInt(range.group(1));
                        for (int i = from; i <= (range.group(2) == null ? from : Integer.parseInt(range.group(2))); i++) {
                            busy.add(i);
                        }
                    }
                }
            }
        }
        return busy;
    }

    /**
     * 1.5.5: добавить кнопку из готового меню в меню, которое админ правил. Его кнопки не двигаются: занятый слот — берём свободный.
     * null — добавлять нечего или некуда.
     * 1.5.5: add a button of the stock menu to a menu the admin edited. Their buttons stay: a busy slot — a free one is taken. null — nothing to add or no room.
     */
    public static String menuButton(String text, String stock, String key, String action) {
        String eol = text.contains("\r\n") ? "\r\n" : "\n";
        String mine = text.replace("\r\n", "\n");
        if (java.util.regex.Pattern.compile("(?m)^[^#\n]*\\[action\\] " + action + "\\b").matcher(mine).find()) {
            return null;
        }
        Matcher block = Pattern.compile("(?m)^  " + Pattern.quote(key) + ":\n(?:(?: {3,}.*| *)\n)+").matcher(stock.replace("\r\n", "\n"));
        Matcher items = Pattern.compile("(?m)^items:[ \t]*(?:#.*)?\n").matcher(mine);
        if (!block.find() || !items.find()) {
            return null;
        }
        org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
        try {
            yaml.loadFromString(mine);
        } catch (org.bukkit.configuration.InvalidConfigurationException exception) {
            return null; // файл и так сломан / the file is broken anyway
        }
        org.bukkit.configuration.ConfigurationSection buttons = yaml.getConfigurationSection("items");
        if (buttons == null || buttons.contains(key)) {
            return null;
        }
        Set<Integer> busy = busy(yaml);
        Matcher own = Pattern.compile("(?m)^    slot: (\\d+)").matcher(block.group());
        int wanted = own.find() ? Integer.parseInt(own.group(1)) : -1;
        int rows = Math.max(1, Math.min(6, yaml.getInt("rows", 5)));
        List<Integer> free = new ArrayList<>(List.of(wanted));
        for (int i = 0; i < rows * 9; i++) {
            if (i % 9 > 0 && i % 9 < 8) {
                free.add(i);
            }
        }
        // ближе к задуманному месту / closer to the intended place
        free.sort(java.util.Comparator.comparingInt(i -> i < 0 || wanted < 0 ? i : (Math.abs(i / 9 - wanted / 9) + Math.abs(i % 9 - wanted % 9)) * 100 - i));
        Integer slot = free.stream().filter(i -> i >= 0 && i < rows * 9 && !busy.contains(i)).findFirst().orElse(null);
        if (slot == null) {
            return null;
        }
        int at = items.end();
        String done = mine.substring(0, at) + block.group().stripTrailing().replaceFirst("(?m)^    slot: \\d+", "    slot: " + slot) + "\n" + mine.substring(at);
        try {
            org.bukkit.configuration.file.YamlConfiguration check = new org.bukkit.configuration.file.YamlConfiguration();
            check.loadFromString(done);
            if (check.getConfigurationSection("items").getKeys(false).size() != buttons.getKeys(false).size() + 1) {
                return null;
            }
        } catch (org.bukkit.configuration.InvalidConfigurationException exception) {
            return null; // другие отступы — не портим / other indents — don't break it
        }
        return done.replace("\n", eol);
    }

    /** 1.5.4: обычная элитра в магазине Выживания: только «Снаряжение», за монеты. / The plain elytra of the Survival shop: only Gear, for coins. */
    public static String survivalElytra(String text) {
        int from = text.indexOf("\n  survival:");
        if (from < 0) {
            return text;
        }
        java.util.regex.Matcher next = java.util.regex.Pattern.compile("\\n  [A-Za-z0-9_-]+:").matcher(text);
        int to = next.find(from + 5) ? next.start() : text.length();
        String shop = text.substring(from, to)
                .replace("elytra-plain: {slot: 23, item: ELYTRA, color: yellow, price: 300, currency: rubies}", "elytra-plain: {slot: 23, item: ELYTRA, color: yellow, price: 10000}")
                .replace("\n        prices: {ELYTRA: 0, MACE: 0,", "\n        remove: [ELYTRA]\n        prices: {MACE: 0,");
        return text.substring(0, from) + shop + text.substring(to);
    }
}

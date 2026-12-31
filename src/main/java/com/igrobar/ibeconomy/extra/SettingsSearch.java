package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.ConfigEdit;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * 1.5.7: поиск по настройкам: админ пишет «налог» — видит все настройки про налоги с пояснением и меняет их кликом. Ищет в config.yml и в
 * файлах функций (buyer.yml, smith.yml…). Пароли, токены и ссылки вебхуков не показываются и не меняются из игры.
 * 1.5.7: settings search: an admin types "tax" and sees every setting about taxes with an explanation, changing them with a click. Looks in
 * config.yml and in the files of features (buyer.yml, smith.yml…). Passwords, tokens and webhook links are neither shown nor changed in the game.
 */
final class SettingsSearch {
    static final String PERMISSION = "ibeconomy.admin";
    private static final Pattern KEY = Pattern.compile("^( *)(\"[^\"]*\"|'[^']*'|[^\\s#:'\"-][^:#]*):(?:\\s+(.*))?$");
    /** Такое в игре не показываем. / Never shown in the game. */
    private static final Pattern SECRET = Pattern.compile("(?i)(password|passwd|secret|token|webhook|api-?key|(^|[.-])key$|jdbc|username|(^|\\.)user$)");
    /** Меняется только в файле: нужен перезапуск, ошибка оставит без денег. / Only in the file: needs a restart, a mistake costs the money. */
    private static final Set<String> FILE_ONLY = Set.of("storage", "network", "config-version", "world-groups", "provider", "redis");
    /** Русские слова → как это называется в файлах. / Russian words → what the files call it. */
    private static final String[][] WORDS = {{"налог", "tax"}, {"аукцион", "auction"}, {"комисси", "fee", "tax", "commission"}, {"кейс", "case"}, {"казино", "casino"}, {"лотере", "lottery"},
            {"банк", "bank"}, {"вклад", "deposit"}, {"кредит", "loan"}, {"займ", "loan"}, {"приват", "private"}, {"шахт", "mine"}, {"лесопил", "forest"}, {"голограм", "holo"},
            {"торгов", "trader"}, {"скупщик", "buyer"}, {"клан", "clan"}, {"задани", "quest"}, {"квест", "quest"}, {"работ", "job"}, {"професси", "job"}, {"наград", "reward"},
            {"онлайн", "online", "playtime"}, {"убийств", "kill"}, {"язык", "language"}, {"меню", "menu"}, {"обмен", "exchange"}, {"перевод", "pay"}, {"цена", "price"}, {"цены", "price"},
            {"недвижимос", "realty"}, {"дома", "realty", "house"}, {"статуи", "statue"}, {"статуя", "statue"}, {"биржа", "market"}, {"биржи", "market"}, {"донат", "donat"}, {"магазин", "shop"},
            {"вайп", "wipe"}, {"сезон", "season"}, {"валют", "currenc"}, {"деньг", "money", "balance"}, {"карта", "map"}, {"карты", "map"}, {"хаб", "hub"}, {"приветств", "welcome", "join"},
            {"сообщени", "message"}, {"лимит", "limit"}, {"страхов", "insurance"}, {"друг", "referral"}, {"набор", "kit"}, {"кит", "kit"}, {"табличк", "sign"}, {"голосован", "vote"}, {"казна", "treasury"}};
    private static final char SEPARATOR = '\u0001';

    /** Одна настройка файла. / One setting of a file. */
    record Setting(String file, List<String> path, List<String> notes, List<String> head) {
        String title() {
            return String.join(".", this.path);
        }

        String key() {
            return String.join(String.valueOf(SEPARATOR), this.path);
        }
    }

    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    private final Map<UUID, String> last = new ConcurrentHashMap<>();

    SettingsSearch(IBEconomy plugin, Editor editor, PlacedEditor placed) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
    }

    // ------------------------------------------------------------------ reading

    /** Все настройки файла с пояснениями над ними и шапкой раздела. / Every setting of a file with the notes above it and the section's head. */
    static List<Setting> scan(String file, String text) {
        List<Setting> out = new ArrayList<>();
        Deque<int[]> levels = new ArrayDeque<>();
        List<String> path = new ArrayList<>();
        List<String> notes = new ArrayList<>();
        List<String> head = List.of();
        String[] lines = text.split("\\r?\\n", -1);
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];
            String bare = line.strip();
            if (bare.startsWith("#")) {
                String note = bare.replaceFirst("^#+\\s?", "");
                if (!note.isBlank() && !note.matches("[=\\-~\\s]+")) {
                    notes.add(note);
                }
                continue;
            }
            if (bare.isEmpty()) {
                continue; // пустая строка между пояснением и настройкой бывает / a blank line may stand between a note and its setting
            }
            Matcher matcher = KEY.matcher(line);
            if (bare.startsWith("- ") || bare.equals("-") || !matcher.matches()) {
                notes = new ArrayList<>();
                continue;
            }
            int indent = matcher.group(1).length();
            while (!levels.isEmpty() && levels.peek()[0] >= indent) {
                levels.pop();
                path.remove(path.size() - 1);
            }
            String name = matcher.group(2).strip();
            path.add(name.length() > 1 && (name.startsWith("\"") || name.startsWith("'")) ? name.substring(1, name.length() - 1) : name);
            levels.push(new int[] {indent});
            if (indent == 0) {
                head = List.copyOf(notes);
            }
            String value = matcher.group(3) == null ? "" : matcher.group(3).strip();
            List<String> own = new ArrayList<>(notes);
            int tail = value.startsWith("#") ? 0 : value.indexOf(" #");
            if (tail >= 0) {
                own.add(value.substring(tail).replaceFirst("^\\s*#+\\s?", ""));
            }
            boolean section = (value.isEmpty() || value.startsWith("#")) && deeper(lines, i, indent);
            if (!section && !value.startsWith("{")) {
                out.add(new Setting(file, List.copyOf(path), own, head));
            }
            notes = new ArrayList<>();
        }
        return out;
    }

    /** Ниже идут вложенные настройки (а не список). / Nested settings follow (not a list). */
    private static boolean deeper(String[] lines, int at, int indent) {
        for (int i = at + 1; i < lines.length; i++) {
            String bare = lines[i].strip();
            if (bare.isEmpty() || bare.startsWith("#")) {
                continue;
            }
            return !bare.startsWith("-") && lines[i].length() - lines[i].stripLeading().length() > indent;
        }
        return false;
    }

    private static boolean cyrillic(String text) {
        return text.chars().anyMatch(c -> c >= 0x0400 && c <= 0x04FF);
    }

    /** Пояснение на языке игрока: в файлах есть русский и английский. / The note in the player's language: the files have Russian and English. */
    static String explain(Setting setting, boolean russian) {
        String key = setting.path().get(setting.path().size() - 1);
        List<String> notes = new ArrayList<>(setting.path().size() == 1 ? List.of() : setting.notes());
        if (notes.isEmpty()) {
            // в шапке раздела: «# movable: true — предмет можно двигать» / in the section's head: "# movable: true — the item can be moved"
            Pattern about = Pattern.compile("(?i)(^|[\\s;,(])" + Pattern.quote(key) + "(\\s*[:—–=(]|\\s+-\\s|\\s+—)");
            for (String line : setting.head()) {
                if (about.matcher(line).find()) {
                    notes.add(line);
                }
            }
        }
        if (notes.isEmpty() && setting.path().size() == 1) {
            notes.addAll(setting.notes());
        }
        List<String> mine = new ArrayList<>();
        for (String note : notes) {
            // «по-русски / in English» в одной строке / both languages in one line
            int cut = note.indexOf(" / ");
            if (cut > 0 && cyrillic(note.substring(0, cut)) && !cyrillic(note.substring(cut + 3))) {
                mine.add(russian ? note.substring(0, cut) : note.substring(cut + 3));
            } else if (cyrillic(note) == russian) {
                mine.add(note);
            }
        }
        if (mine.isEmpty()) {
            mine.addAll(notes);
        }
        String text = String.join(" ", mine).replaceAll("\\s+", " ").strip();
        return text.length() > 260 ? text.substring(0, 257).replaceFirst("\\s\\S*$", "") + "…" : text;
    }

    /** Слово без окончания: налог → налоги, налогов. / A word without its ending. */
    static String stem(String word) {
        String low = word.toLowerCase(Locale.ROOT).replace('ё', 'е');
        return low.length() >= 8 ? low.substring(0, low.length() - 3) : low.length() >= 6 ? low.substring(0, low.length() - 2) : low.length() == 5 ? low.substring(0, 4) : low;
    }

    /** Слово и его английские названия. / A word and its English names. */
    static List<String> variants(String word) {
        String low = word.toLowerCase(Locale.ROOT).replace('ё', 'е');
        List<String> out = new ArrayList<>(List.of(stem(low)));
        for (String[] row : WORDS) {
            if (low.startsWith(row[0])) {
                out.addAll(List.of(row).subList(1, row.length));
            }
        }
        return out;
    }

    private static boolean has(String text, List<String> words) {
        return words.stream().anyMatch(text::contains);
    }

    /** Чем больше, тем точнее; 0 — не подходит. / The bigger the closer; 0 — no match. */
    static int score(Setting setting, List<List<String>> words, String feature) {
        String path = setting.title().toLowerCase(Locale.ROOT);
        String own = String.join(" ", setting.notes()).toLowerCase(Locale.ROOT).replace('ё', 'е');
        String head = String.join(" ", setting.head()).toLowerCase(Locale.ROOT).replace('ё', 'е');
        String name = feature.toLowerCase(Locale.ROOT).replace('ё', 'е');
        int sum = 0;
        String last = setting.path().get(setting.path().size() - 1).toLowerCase(Locale.ROOT);
        // шапка раздела говорит о многом сразу — она находит только выключатель раздела / a section's head speaks of many things — it only finds the section's switch
        String first = setting.path().get(0).toLowerCase(Locale.ROOT);
        boolean toggle = last.equals("enabled") && setting.path().size() <= 2;
        for (List<String> word : words) {
            // раздел назван этим словом: его выключатель — первым / the section is named so: its switch comes first
            int one = toggle && has(first, word) ? 13 : has(last, word) ? 10 : has(path, word) ? 7 : setting.path().size() > 1 && has(own, word) ? 6 : has(name, word) ? 4 : toggle && has(head, word) ? 2 : 0;
            if (one == 0) {
                return 0; // подходят только настройки, где есть все слова / only settings with every word match
            }
            sum += one;
        }
        return sum * 10 + (toggle ? 5 : 0) - Math.min(4, setting.path().size());
    }

    private Set<String> files() {
        Set<String> files = new LinkedHashSet<>(List.of("config.yml", "clans.yml"));
        for (Feature feature : this.plugin.extras().all()) {
            if (feature.ownFile() != null) {
                files.add(feature.ownFile());
            }
        }
        return files;
    }

    private List<Setting> find(Player player, String query) {
        List<List<String>> words = new ArrayList<>();
        for (String word : query.strip().split("[\\s,]+")) {
            if (word.length() > 1) {
                words.add(variants(word));
            }
        }
        Map<Setting, Integer> found = new HashMap<>();
        Map<String, String> names = new HashMap<>();
        if (words.isEmpty()) {
            return List.of();
        }
        for (String name : this.files()) {
            File file = this.plugin.file(name);
            if (!file.isFile()) {
                continue;
            }
            try {
                for (Setting setting : scan(name, com.igrobar.ibeconomy.config.ConfigFiles.read(file))) {
                    if (setting.title().equals("config-version")) {
                        continue;
                    }
                    String feature = names.computeIfAbsent(name + "/" + setting.path().get(0), key -> this.feature(player, setting));
                    int score = score(setting, words, feature);
                    if (score > 0) {
                        found.put(setting, score);
                    }
                }
            } catch (IOException exception) {
                this.plugin.getLogger().warning(name + ": " + exception.getMessage());
            }
        }
        List<Setting> list = new ArrayList<>(found.keySet());
        list.sort(Comparator.comparingInt((Setting one) -> -found.get(one)).thenComparing(Setting::file).thenComparing(Setting::title));
        return list.size() > 280 ? new ArrayList<>(list.subList(0, 280)) : list;
    }

    /** Название функции на языке игрока: «Налог на богатство». / The feature's name in the player's language. */
    private String feature(Player player, Setting setting) {
        for (Feature feature : this.plugin.extras().all()) {
            boolean own = setting.file().equals(feature.ownFile());
            if (own || setting.file().equals("config.yml") && feature.ownFile() == null && feature.path().equals(setting.path().get(0))) {
                String key = "feat-" + feature.path().replace('.', '-');
                String text = this.placed.text(player, key);
                return text.equals(key) ? "" : Text.strip(text);
            }
        }
        return "";
    }

    // ------------------------------------------------------------------ windows

    void ask(Player player) {
        if (!player.hasPermission(PERMISSION)) {
            this.plugin.lang().send(player, "no-permission");
            return;
        }
        this.editor.ask(player, "ed-search-ask", typed -> this.search(player, typed));
    }

    void search(Player player, String query) {
        if (!player.hasPermission(PERMISSION)) {
            this.plugin.lang().send(player, "no-permission");
            return;
        }
        this.last.put(player.getUniqueId(), query);
        // файлы большие — читаем не в игровом потоке / the files are big — read off the game thread
        this.plugin.tasks().async(() -> {
            List<Setting> found = this.find(player, query);
            Map<String, YamlConfiguration> values = new HashMap<>();
            Map<String, YamlConfiguration> stock = new HashMap<>();
            for (Setting one : found) {
                values.computeIfAbsent(one.file(), name -> load(this.plugin.file(name)));
                stock.computeIfAbsent(one.file(), this::stock);
            }
            this.plugin.tasks().player(player, () -> this.show(player, query, found, values, stock, 0));
        });
    }

    private static YamlConfiguration load(File file) {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.options().pathSeparator(SEPARATOR);
        try {
            yaml.loadFromString(com.igrobar.ibeconomy.config.ConfigFiles.read(file));
        } catch (IOException | org.bukkit.configuration.InvalidConfigurationException broken) {
            // проверка файла — в /ibe doctor / the file is checked by /ibe doctor
        }
        return yaml;
    }

    /** Файл из jar — чтобы показать значение по умолчанию. / The file from the jar — to show the default value. */
    private YamlConfiguration stock(String name) {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.options().pathSeparator(SEPARATOR);
        try (InputStream in = this.plugin.getResource(name)) {
            if (in != null) {
                yaml.loadFromString(new String(in.readAllBytes(), StandardCharsets.UTF_8));
            }
        } catch (IOException | org.bukkit.configuration.InvalidConfigurationException broken) {
            // без значения по умолчанию / without a default value
        }
        return yaml;
    }

    static String show(Object value) {
        if (value instanceof List<?> list) {
            String text = list.toString();
            return text.length() > 60 ? text.substring(0, 57) + "…" : text;
        }
        if (value instanceof Double number && number == Math.rint(number) && Math.abs(number) < 1e15) {
            return number.toString();
        }
        if (value == null) {
            return "—";
        }
        String text = String.valueOf(value);
        return text.isEmpty() ? "\"\"" : text.length() > 60 ? text.substring(0, 57) + "…" : text;
    }

    private void show(Player player, String query, List<Setting> found, Map<String, YamlConfiguration> values, Map<String, YamlConfiguration> stock, int page) {
        if (!player.isOnline()) {
            return;
        }
        int at = Editor.page(page, found.size());
        Menu menu = this.editor.list(player, Menu.fit(this.text(player, "ed-search-title", "%query%", query, "%count%", String.valueOf(found.size()))), at, Editor.pages(found.size()),
                next -> this.show(player, query, found, values, stock, next), this.editor::open);
        menu.set(4, this.placed.item(player, Material.SPYGLASS, "ed-search-again"), click -> this.ask(click.player()));
        this.placed.undoButton(player, menu, 5, who -> this.search(who, query));
        if (found.isEmpty()) {
            menu.set(22, this.placed.item(player, Material.PAPER, "ed-search-none"), null);
        }
        String language = this.plugin.lang().languageOf(player);
        boolean russian = language.equals("ru") || language.equals("uk");
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < found.size(); i++) {
            Setting one = found.get(at * Auction.INNER.length + i);
            Object value = values.get(one.file()).get(one.key());
            Object usual = stock.get(one.file()).get(one.key());
            boolean secret = SECRET.matcher(one.title()).find();
            boolean locked = secret || one.file().equals("config.yml") && FILE_ONLY.contains(one.path().get(0)) || value == null || value instanceof List<?> list && list.stream().anyMatch(item -> item instanceof Map<?, ?> || item instanceof List<?>);
            List<String> lore = new ArrayList<>();
            String about = explain(one, russian);
            if (!about.isEmpty()) {
                lore.addAll(this.editor.wrap(about.replace('&', '＆')));
            } else {
                String feature = this.feature(player, one).split("\n")[0];
                if (!feature.isEmpty()) {
                    lore.add(Text.color("&7") + feature); // пояснения нет — хотя бы название функции / no note — at least the feature's name
                }
            }
            lore.add("");
            lore.addAll(this.placed.lines(player, "ed-search-value", "%value%", secret ? "••••" : show(value).replace('&', '＆'), "%file%", one.file().equals("config.yml") ? com.igrobar.ibeconomy.config.ConfigFiles.where(one.path()) : one.file()));
            if (!secret && usual != null && !show(usual).equals(show(value))) {
                lore.addAll(this.placed.lines(player, "ed-search-usual", "%value%", show(usual).replace('&', '＆')));
            }
            boolean on = Boolean.TRUE.equals(value);
            Material icon = secret ? Material.TRIPWIRE_HOOK : locked ? Material.IRON_BARS : value instanceof Boolean ? on ? Material.LIME_DYE : Material.GRAY_DYE
                    : value instanceof Number ? Material.GOLD_NUGGET : value instanceof List<?> ? Material.WRITABLE_BOOK : Material.NAME_TAG;
            lore.addAll(this.placed.lines(player, secret ? "ed-search-secret" : locked ? "ed-search-locked" : value instanceof Boolean ? "ed-search-switch" : "ed-search-write"));
            if (!locked && usual != null && !show(usual).equals(show(value))) {
                lore.addAll(this.placed.lines(player, "ed-search-reset"));
            }
            menu.set(Auction.INNER[i], Menu.item(icon, Text.color("&e") + one.title(), lore), locked ? null : click -> {
                if (click.right()) {
                    if (usual != null && !show(usual).equals(show(value))) {
                        this.change(click.player(), one, value, usual, query);
                    }
                } else if (value instanceof Boolean) {
                    this.change(click.player(), one, value, !on, query);
                } else {
                    this.editor.ask(click.player(), "ed-search-type", typed -> {
                        Object fresh = parse(value, typed);
                        if (fresh == null) {
                            this.plugin.lang().send(click.player(), "ed-search-bad", "%input%", typed);
                            this.search(click.player(), query);
                        } else {
                            this.change(click.player(), one, value, fresh, query);
                        }
                    }, "%name%", one.title(), "%value%", show(value));
                }
            });
        }
        menu.open(player);
    }

    private String text(Player player, String key, Object... values) {
        return this.placed.text(player, key, values);
    }

    /** Написанное — того же вида, что и прежнее значение; null — не подходит. / The typed text as the same kind as the former value; null — doesn't fit. */
    static Object parse(Object old, String typed) {
        String text = typed.strip();
        if (old instanceof Number) {
            String number = text.replace(" ", "").replace(',', '.');
            if (!number.matches("-?\\d{1,15}(\\.\\d{1,8})?")) {
                return null;
            }
            return number.contains(".") ? (Object) Double.parseDouble(number) : (Object) Long.parseLong(number);
        }
        if (old instanceof List<?> before) {
            boolean numbers = !before.isEmpty() && before.stream().allMatch(one -> one instanceof Number);
            String inner = text.startsWith("[") && text.endsWith("]") ? text.substring(1, text.length() - 1) : text;
            List<Object> list = new ArrayList<>();
            for (String part : inner.split(",")) {
                String one = part.strip().replaceAll("^[\"']|[\"']$", "");
                if (!one.isEmpty() && !one.equals("-")) {
                    Object number = numbers ? parse(0, one) : null;
                    list.add(number == null ? one : number);
                }
            }
            return list;
        }
        return text.equals("-") ? "" : text;
    }

    static String render(Object value) {
        if (value instanceof List<?> list) {
            List<String> parts = new ArrayList<>();
            list.forEach(one -> parts.add(one instanceof Number || one instanceof Boolean || String.valueOf(one).matches("[\\p{L}][\\p{L}\\p{N}_.-]*") && !String.valueOf(one).matches("(?i)true|false|yes|no|on|off|null|y|n")
                    ? String.valueOf(one) : ConfigEdit.quote(String.valueOf(one))));
            return "[" + String.join(", ", parts) + "]";
        }
        return value instanceof Boolean || value instanceof Number ? String.valueOf(value) : ConfigEdit.quote(String.valueOf(value));
    }

    private void change(Player player, Setting setting, Object old, Object fresh, String query) {
        if (!player.hasPermission(PERMISSION)) {
            return;
        }
        String[] path = setting.path().toArray(new String[0]);
        if (!this.editor.write(player, setting.file(), render(fresh), path)) {
            return;
        }
        this.plugin.audit(player.getName() + " set " + setting.file() + " " + setting.title() + ": " + show(old) + " -> " + show(fresh));
        this.plugin.reload();
        this.plugin.lang().send(player, "ed-search-done", "%name%", setting.title(), "%old%", show(old), "%value%", show(fresh));
        java.util.function.Function<Object, java.util.function.Supplier<String>> put = value -> () -> {
            if (!this.editor.write(player, setting.file(), render(value), path)) {
                return null;
            }
            this.plugin.reload();
            return setting.title();
        };
        this.editor.undo().push(player, "edit", "setting", setting.title(), put.apply(old), EditorUndo.flip(put.apply(old), put.apply(fresh)));
        this.search(player, query);
    }
}

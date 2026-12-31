package com.igrobar.ibeconomy.config;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;

/**
 * 1.6.1: большие разделы config.yml лежат в своих файлах (economy/bank.yml, game/casino.yml…), а в config.yml от каждого
 * остаётся enabled и строка, где искать остальное. Для плагина это по-прежнему один общий config.yml: {@link #read} собирает
 * его из файлов, {@link #write} раскладывает обратно и трогает только те файлы, где что-то поменялось. Поэтому редактор,
 * мастер, поиск, сайт и разовые обновления работают с общим текстом и не знают, где что лежит.
 * 1.6.1: the big sections of config.yml live in their own files (economy/bank.yml, game/casino.yml…); config.yml keeps
 * "enabled" and a line saying where the rest is. For the plugin it is still one whole config.yml: {@link #read} puts it
 * together, {@link #write} splits it back and touches only the files where something changed.
 */
public final class ConfigFiles {
    public static final String MAIN = "config.yml";

    /** Раздел → файл и название. / Section → file and title. */
    public record Part(String section, String path, String ru, String en) {
    }

    private static final Map<String, Part> PARTS = new LinkedHashMap<>();

    static {
        put("economy", "bank", "Банк с процентами", "Bank with interest");
        put("economy", "loans", "Кредиты", "Loans");
        put("economy", "term-deposits", "Вклады на срок", "Term deposits");
        put("economy", "treasury", "Казна сервера", "Server treasury");
        put("economy", "auto-balance", "Автобаланс доходов", "Auto-balance of income");
        put("economy", "economy-events", "События экономики по расписанию", "Economy events by schedule");
        put("economy", "map-transfer", "Перевод денег между картами", "Money between maps");
        put("economy", "earnings", "Деньги за мобов и руду", "Money for mobs and ore");
        put("economy", "command-costs", "Платные команды", "Paid commands");
        put("economy", "subscriptions", "Регулярные платежи", "Recurring payments");
        put("shops", "auction", "Аукцион и почта", "Auction and mail");
        put("shops", "market", "Биржа", "Market");
        put("shops", "donation-market", "Донатный маркет", "Donation market");
        put("shops", "orders", "Заказы игроков", "Buy orders");
        put("shops", "sell", "Продажа /sell", "Selling with /sell");
        put("shops", "sell-chests", "Сундук и палочка продажи", "Seller chest and wand");
        put("shops", "signs", "Таблички-магазины", "Shop signs");
        put("shops", "player-shops", "Витрина и поиск магазинов игроков", "Player shops: showcase and search");
        put("shops", "donations", "Пополнение с сайта", "Website top-ups");
        put("shops", "traders", "traders-settings", "Торговцы", "Traders");
        put("game", "jobs", "Работы", "Jobs");
        put("game", "quests", "Задания", "Quests");
        put("game", "pass", "Сезонный пропуск", "Season pass");
        put("game", "daily", "Ежедневная награда", "Daily reward");
        put("game", "playtime-rewards", "Награда за время в игре", "Playtime reward");
        put("game", "boosters", "Бустеры", "Boosters");
        put("game", "mines", "mines-settings", "Шахты", "Mines");
        put("game", "casino", "Казино", "Casino");
        put("game", "contracts", "contracts-settings", "Контракты сервера", "Server contracts");
        put("game", "votes", "Награды за голосование", "Vote rewards");
        put("land", "private-blocks", "Блоки приватов", "Block privates");
        put("land", "realty", "Дома на продажу", "Houses for sale");
        put("interface", "menu", "Главное меню и окна", "Main menu and windows");
        put("interface", "menu-items", "Предметы, открывающие меню", "Items that open menus");
        put("interface", "custom-menus", "Свои меню", "Custom menus");
        put("holograms", "holograms", "holograms-settings", "Голограммы", "Holograms");
        put("holograms", "player-tops", "Топы убийств и онлайна", "Tops of kills and playtime");
        put("holograms", "top-statues", "Статуи топа", "Top statues");
        put("holograms", "top-rewards", "Награды за топ", "Rewards for the top");
        put("holograms", "public-top", "Страница топа на сайте", "Public top page");
        put("cases", "cases", "cases-settings", "Кейсы", "Cases");
        put("clans", "clan-system", "Кланы", "Clans");
        put("admin", "web-panel", "Веб-панель", "Web panel");
        put("admin", "dupe-watch", "Слежение за дюпом", "Dupe watch");
        put("admin", "wipe-schedule", "Вайп по расписанию", "Scheduled wipe");
        put("admin", "join-message", "Приветствие при входе", "Join greeting");
        put("admin", "commands", "Названия команд", "Command names");
    }

    private static final Pattern TOP = Pattern.compile("^([A-Za-z0-9_-]+|\"[^\"]+\"|'[^']+'):(\\s.*)?$");
    private static final Pattern CHILD = Pattern.compile("^( +)([A-Za-z0-9_-]+|\"[^\"]+\"|'[^']+'):(\\s.*)?$");
    /** Строки шапки файла раздела: пишет плагин, в общий текст не попадают. / Header lines of a section file: written by the plugin. */
    private static final String HEAD = "#~";

    private static volatile File root;
    private static volatile List<String> stock = List.of();
    /** Разложить не вышло: config.yml остаётся одним файлом. / Splitting failed: config.yml stays one file. */
    private static volatile boolean single;
    private static volatile Logger log = Logger.getLogger("IBEconomy");
    private static final Set<String> WARNED = java.util.concurrent.ConcurrentHashMap.newKeySet();

    private ConfigFiles() {
    }

    private static void put(String folder, String section, String ru, String en) {
        put(folder, section, section, ru, en);
    }

    private static void put(String folder, String section, String file, String ru, String en) {
        PARTS.put(section, new Part(section, folder + "/" + file + ".yml", ru, en));
    }

    /** Папка плагина и стандартный config.yml из jar. / The plugin folder and the stock config.yml of the jar. */
    public static void init(File folder, InputStream defaults, Logger logger) throws IOException {
        stock = lines(new String(defaults.readAllBytes(), StandardCharsets.UTF_8));
        root = folder.getAbsoluteFile();
        log = logger;
        WARNED.clear();
    }

    public static Collection<Part> parts() {
        return PARTS.values();
    }

    /** Где лежит настройка: «economy/bank.yml» или «config.yml». / Where a setting lives. */
    public static String where(List<String> path) {
        Part part = path.isEmpty() ? null : PARTS.get(path.get(0));
        if (part == null || path.size() == 2 && path.get(1).equals("enabled") || root == null || !new File(root, part.path()).isFile()) {
            return MAIN;
        }
        return part.path();
    }

    /** Путь внутри папки плагина — config.yml или файл раздела. / A path in the plugin folder: config.yml or a section file. */
    public static boolean isConfig(String path) {
        return path.equals(MAIN) || PARTS.values().stream().anyMatch(part -> part.path().equals(path));
    }

    /** Это config.yml плагина, то есть общий текст из нескольких файлов. / This is the plugin's config.yml: one text of several files. */
    public static boolean whole(File file) {
        return root != null && file.getName().equals(MAIN) && root.equals(file.getAbsoluteFile().getParentFile());
    }

    // ------------------------------------------------------------------ reading

    /** Общий config.yml (строки разделены \n); для других файлов — просто их текст. / The whole config.yml; any other file is read as is. */
    public static synchronized String read(File file) throws IOException {
        if (!whole(file)) {
            return Files.readString(file.toPath(), StandardCharsets.UTF_8);
        }
        return join(Files.readString(file.toPath(), StandardCharsets.UTF_8), parts(null));
    }

    /** Файлы разделов с диска. / The section files on disk. */
    private static Map<String, String> parts(Map<String, String> instead) throws IOException {
        Map<String, String> texts = new LinkedHashMap<>();
        for (Part part : PARTS.values()) {
            File file = new File(root, part.path());
            if (instead != null && instead.containsKey(part.section())) {
                texts.put(part.section(), instead.get(part.section()));
            } else if (file.isFile()) {
                texts.put(part.section(), Files.readString(file.toPath(), StandardCharsets.UTF_8));
            }
        }
        return texts;
    }

    /**
     * Собрать. Если админ написал настройку раздела прямо в config.yml (или вернул старый config.yml), она главнее файла.
     * Put together. A setting of a section written right into config.yml (or an old config.yml put back) beats the file.
     */
    static String join(String main, Map<String, String> files) {
        List<Block> blocks = blocks(lines(main));
        List<Block> stocks = null;
        Set<String> met = new LinkedHashSet<>();
        List<String> out = new ArrayList<>();
        for (Block block : blocks) {
            Part part = block.key == null ? null : PARTS.get(block.key);
            if (part == null || !met.add(block.key)) {
                out.addAll(block.lines);
                continue;
            }
            Block own = section(files.get(block.key), block.key);
            if (own == null && block.bare()) {
                // файл раздела удалили: берём стандартный / the section file was deleted: the stock one
                stocks = stocks == null ? blocks(stock) : stocks;
                own = find(stocks, block.key);
            }
            out.addAll(own == null ? block.lines : own.with(block));
        }
        for (Part part : PARTS.values()) {
            if (met.contains(part.section())) {
                continue;
            }
            Block own = section(files.get(part.section()), part.section());
            if (own == null) {
                continue; // нет нигде: стандартный раздел вернёт обновление / nowhere: the upgrade brings the stock section back
            }
            stocks = stocks == null ? blocks(stock) : stocks;
            Block usual = find(stocks, part.section());
            Block enabled = usual == null ? null : usual.only();
            space(out);
            out.addAll(enabled == null || enabled.child("enabled") == null || own.child("enabled") != null ? own.lines : own.with(enabled));
        }
        return String.join("\n", out);
    }

    /** Раздел из его файла. Что написано выше пояснений раздела, остаётся только в файле. / A section from its file. Whatever stands above the section's own notes stays in the file only. */
    private static Block section(String text, String key) {
        if (text == null) {
            return null;
        }
        List<String> lines = lines(text);
        int from = start(lines, key);
        if (from < 0) {
            return null;
        }
        List<String> own = new ArrayList<>(lines.subList(from, lines.size()));
        while (own.get(own.size() - 1).isBlank()) {
            own.remove(own.size() - 1);
        }
        own.add("");
        int at = 0;
        while (!TOP.matcher(own.get(at)).matches()) {
            at++;
        }
        return new Block(key, own, at);
    }

    /** Строка, с которой начинается раздел вместе с пояснениями; -1 — его нет. / The line where the section with its notes starts; -1 — it isn't there. */
    private static int start(List<String> lines, String key) {
        for (int i = 0; i < lines.size(); i++) {
            Matcher top = TOP.matcher(lines.get(i));
            if (top.matches()) {
                int from = i;
                while (from > 0 && lines.get(from - 1).startsWith("#") && !lines.get(from - 1).startsWith(HEAD)) {
                    from--;
                }
                return unquoted(top.group(1)).equals(key) ? from : -1;
            }
        }
        return -1;
    }

    // ------------------------------------------------------------------ writing

    /** Записать общий текст: по файлам, только изменившиеся. / Write the whole text: into the files, only the changed ones. */
    public static synchronized void write(File file, String text) throws IOException {
        if (!whole(file)) {
            ConfigUpgrade.writeRaw(file.toPath(), text);
            return;
        }
        String disk = file.isFile() ? Files.readString(file.toPath(), StandardCharsets.UTF_8) : null;
        if (single) {
            ConfigUpgrade.writeRaw(file.toPath(), eol(text.replace("\r\n", "\n"), disk));
            return;
        }
        Map<String, String> files = parts(null);
        List<Block> before = disk == null ? List.of() : blocks(lines(join(disk, files)));
        List<Block> diskBlocks = disk == null ? List.of() : blocks(lines(disk));
        List<Block> now = blocks(lines(text));
        Map<String, String> changed = new LinkedHashMap<>();
        List<String> main = new ArrayList<>();
        Set<String> met = new LinkedHashSet<>();
        for (Block block : now) {
            Part part = block.key == null ? null : PARTS.get(block.key);
            if (part == null || !met.add(block.key)) {
                main.addAll(block.lines);
                continue;
            }
            Block old = find(diskBlocks, block.key);
            Block was = find(before, block.key);
            boolean fresh = !files.containsKey(block.key) || old != null && !old.bare();
            String own = files.get(block.key);
            if (own != null && !own.isBlank() && section(own, block.key) == null) {
                // в файле ошибка, и раздел из него не прочитать: админ исправит / the file is broken and its section can't be read: the admin fixes it
                if (WARNED.add(part.path())) {
                    log.severe(part.path() + ": the line \"" + part.section() + ":\" was not found, the file is ignored and left alone");
                }
            } else if (fresh || was == null || !was.without("enabled").equals(block.without("enabled"))) {
                changed.put(block.key, fileText(part, block, files.get(block.key)));
            }
            stub(main, part, block, old != null && old.bare() ? old : null);
        }
        for (Map.Entry<String, String> one : changed.entrySet()) {
            File target = new File(root, PARTS.get(one.getKey()).path());
            target.getParentFile().mkdirs();
            ConfigUpgrade.writeRaw(target.toPath(), eol(one.getValue(), files.get(one.getKey())));
        }
        // config.yml последним: до этого в нём ещё лежит всё / config.yml goes last: until then it still holds everything
        String result = String.join("\n", main);
        if (disk == null || !String.join("\n", lines(disk)).equals(result)) {
            ConfigUpgrade.writeRaw(file.toPath(), eol(result, disk));
        }
    }

    private static String fileText(Part part, Block block, String old) {
        List<String> out = new ArrayList<>();
        if (old != null) {
            List<String> own = lines(old);
            int from = start(own, part.section());
            if (from > 0) {
                out.addAll(own.subList(0, from));
            }
        }
        if (out.isEmpty()) {
            if (block.child("enabled") != null) {
                out.add(HEAD + " Включить и выключить: config.yml, " + part.section() + ".enabled. После правки: /ibe reload");
                out.add(HEAD + " Turn on and off: config.yml, " + part.section() + ".enabled. After editing: /ibe reload");
            } else {
                out.add(HEAD + " После правки / after editing: /ibe reload");
            }
            out.add("");
        }
        List<String> body = block.without("enabled");
        out.addAll(body);
        while (out.get(out.size() - 1).isBlank()) {
            out.remove(out.size() - 1);
        }
        return String.join("\n", out) + "\n";
    }

    /** Что остаётся в config.yml от раздела. / What config.yml keeps of a section. */
    private static void stub(List<String> main, Part part, Block block, Block old) {
        List<String> enabled = block.child("enabled");
        if (enabled == null) {
            if (main.stream().noneMatch(line -> line.startsWith("#") && line.contains("→ " + part.path()))) {
                space(main);
                main.add("# " + part.ru() + " → " + part.path());
                main.add("# " + part.en() + " → " + part.path());
                main.add("");
            }
            return;
        }
        if (old != null) {
            main.addAll(old.lines.subList(0, old.at + 1)); // пояснения админа над разделом остаются / the admin's own notes stay
        } else {
            main.add("# " + part.ru() + " → " + part.path());
            main.add("# " + part.en() + " → " + part.path());
            main.add(block.lines.get(block.at));
        }
        main.addAll(enabled);
        main.add("");
    }

    private static void space(List<String> out) {
        while (!out.isEmpty() && out.get(out.size() - 1).isBlank()) {
            out.remove(out.size() - 1);
        }
        if (!out.isEmpty()) {
            out.add("");
        }
    }

    /**
     * Записать общий текст после обновления. Если config.yml ещё целый, раскладывает его по файлам, но сначала сверяет: до
     * и после — те же настройки с теми же значениями. Не сошлось — config.yml остаётся одним файлом. Возвращает, что вынесено.
     * Write the whole text after an upgrade. A config.yml that is still whole is split into files, but it checks first: the
     * same settings with the same values before and after. If not, config.yml stays one file. Returns what was moved.
     */
    public static synchronized List<String> save(File file, String text) throws IOException {
        List<String> moved = new ArrayList<>();
        for (Block block : blocks(lines(Files.readString(file.toPath(), StandardCharsets.UTF_8)))) {
            Part part = block.key == null ? null : PARTS.get(block.key);
            if (part != null && (!block.bare() || !new File(root, part.path()).isFile())) {
                moved.add(part.path());
            }
        }
        single = false;
        if (!moved.isEmpty()) {
            Map<String, Object> before = values(text);
            Map<String, String> files = new LinkedHashMap<>(parts(null));
            List<String> main = new ArrayList<>();
            Set<String> met = new LinkedHashSet<>();
            for (Block block : blocks(lines(text))) {
                Part part = block.key == null ? null : PARTS.get(block.key);
                if (part == null || !met.add(block.key)) {
                    main.addAll(block.lines);
                } else {
                    files.put(block.key, fileText(part, block, files.get(block.key)));
                    stub(main, part, block, null);
                }
            }
            Map<String, Object> after = before == null ? null : values(join(String.join("\n", main), files));
            if (before == null || !before.equals(after)) {
                single = true;
                write(file, text);
                throw new IOException(before == null ? "YAML error" : difference(before, after));
            }
        }
        write(file, text);
        return moved;
    }

    /** config.yml нет: создать из текста (null — стандартный). Файлы разделов, которые уже есть, не трогаются. / No config.yml: make it from the text (null — the stock one). Section files that exist stay. */
    public static synchronized void create(File file, String text) throws IOException {
        root.mkdirs();
        List<String> main = new ArrayList<>();
        Set<String> met = new LinkedHashSet<>();
        for (Block block : blocks(text == null ? stock : lines(text))) {
            Part part = block.key == null ? null : PARTS.get(block.key);
            if (part == null || !met.add(block.key)) {
                main.addAll(block.lines);
                continue;
            }
            File target = new File(root, part.path());
            if (!target.isFile() && !block.bare()) {
                target.getParentFile().mkdirs();
                ConfigUpgrade.writeRaw(target.toPath(), fileText(part, block, null));
            }
            stub(main, part, block, null);
        }
        ConfigUpgrade.writeRaw(file.toPath(), String.join("\n", main));
    }

    /** Когда меняли config.yml или любой из его файлов. / When config.yml or any of its files was changed. */
    public static long stamp(File file) {
        long sum = file.lastModified();
        if (whole(file)) {
            for (Part part : PARTS.values()) {
                sum = sum * 31 + new File(root, part.path()).lastModified();
            }
        }
        return sum;
    }

    public static long size(File file) {
        long sum = file.length();
        if (whole(file)) {
            for (Part part : PARTS.values()) {
                sum += new File(root, part.path()).length();
            }
        }
        return sum;
    }

    private static String difference(Map<String, Object> before, Map<String, Object> after) {
        if (after == null) {
            return "YAML error after splitting";
        }
        Set<String> keys = new LinkedHashSet<>(before.keySet());
        keys.addAll(after.keySet());
        return "settings differ: " + String.join(", ", keys.stream().filter(key -> !java.util.Objects.equals(before.get(key), after.get(key))).limit(5).toList());
    }

    /** Все значения текста; null — ошибка YAML. / Every value of the text; null — a YAML error. */
    static Map<String, Object> values(String text) {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.options().pathSeparator('\u0001');
        try {
            yaml.loadFromString(text);
        } catch (InvalidConfigurationException | RuntimeException exception) {
            return null;
        }
        Map<String, Object> out = new java.util.HashMap<>();
        for (String key : yaml.getKeys(true)) {
            Object value = yaml.get(key);
            out.put(key, value instanceof ConfigurationSection ? "{}" : value == null ? "~" : value.getClass().getSimpleName().replaceAll(".*List$", "List") + value);
        }
        return out;
    }

    // ------------------------------------------------------------------ config

    /**
     * Общий config для плагина. Ошибка в одном файле не ломает остальные: этот раздел берётся из последней хорошей копии
     * или стандартный, а сам файл не трогается. / The whole config for the plugin. An error in one file does not break the
     * rest: that section comes from the last good copy or the stock one, the file itself is left alone.
     */
    public static YamlConfiguration load(File file) {
        YamlConfiguration yaml = new YamlConfiguration();
        if (!file.isFile()) {
            return yaml;
        }
        try {
            String text = read(file);
            try {
                yaml.loadFromString(text);
                return yaml;
            } catch (InvalidConfigurationException broken) {
                Map<String, String> instead = new LinkedHashMap<>();
                List<Block> good = blocks(lines(lastGood()));
                List<Block> usual = blocks(stock);
                for (Map.Entry<String, String> one : parts(null).entrySet()) {
                    try {
                        new YamlConfiguration().loadFromString(one.getValue());
                    } catch (InvalidConfigurationException error) {
                        String path = PARTS.get(one.getKey()).path();
                        Block block = find(good, one.getKey());
                        boolean copy = block != null && !block.bare();
                        block = copy ? block : find(usual, one.getKey());
                        instead.put(one.getKey(), block == null ? "" : String.join("\n", block.without("enabled")));
                        if (WARNED.add(path + error.getMessage())) {
                            log.severe(path + " has a YAML error, the " + (copy ? "last good copy" : "default settings") + " of this section is used until it is fixed: " + error.getMessage());
                        }
                    }
                }
                yaml = new YamlConfiguration();
                yaml.loadFromString(join(Files.readString(file.toPath(), StandardCharsets.UTF_8), parts(instead)));
                return yaml;
            }
        } catch (IOException | InvalidConfigurationException exception) {
            log.severe("Could not read config.yml: " + exception.getMessage());
            return new YamlConfiguration();
        }
    }

    private static String lastGood() throws IOException {
        Path good = root.toPath().resolve("backups").resolve("config").resolve("config-last-good.yml");
        return Files.isRegularFile(good) ? Files.readString(good, StandardCharsets.UTF_8) : "";
    }

    // ------------------------------------------------------------------ text

    private static List<String> lines(String text) {
        String own = text.startsWith("\uFEFF") ? text.substring(1) : text;
        return new ArrayList<>(List.of(own.split("\\r?\\n", -1)));
    }

    private static String eol(String text, String like) {
        return like != null && like.contains("\r\n") ? text.replace("\r\n", "\n").replace("\n", "\r\n") : text;
    }

    private static String unquoted(String key) {
        return key.startsWith("\"") || key.startsWith("'") ? key.substring(1, key.length() - 1) : key;
    }

    private static Block find(List<Block> blocks, String key) {
        for (Block block : blocks) {
            if (key.equals(block.key)) {
                return block;
            }
        }
        return null;
    }

    /** Текст по разделам; пояснения прямо над ключом — его. key = null — то, что стоит до первого ключа. / The text by sections. */
    private static List<Block> blocks(List<String> lines) {
        List<Block> out = new ArrayList<>();
        int start = 0;
        String key = null;
        int at = -1;
        for (int i = 0; i < lines.size(); i++) {
            Matcher top = TOP.matcher(lines.get(i));
            if (!top.matches()) {
                continue;
            }
            int from = i;
            while (from > start && from - 1 > at && lines.get(from - 1).startsWith("#")) {
                from--;
            }
            if (from > start) {
                out.add(new Block(key, new ArrayList<>(lines.subList(start, from)), at - start));
            }
            start = from;
            key = unquoted(top.group(1));
            at = i;
        }
        out.add(new Block(key, new ArrayList<>(lines.subList(start, lines.size())), at - start));
        return out;
    }

    /** Раздел: пояснения, строка ключа (at) и содержимое. / A section: notes, the key line (at) and the content. */
    private static final class Block {
        final String key;
        final List<String> lines;
        final int at;

        Block(String key, List<String> lines, int at) {
            this.key = key;
            this.lines = lines;
            this.at = at;
        }

        /** Настройки раздела: имя → [начало с пояснениями, конец). / The section's settings: name → [start with notes, end). */
        private Map<String, int[]> children() {
            Map<String, int[]> out = new LinkedHashMap<>();
            if (this.key == null) {
                return out;
            }
            int indent = -1;
            String open = null;
            for (int i = this.at + 1; i < this.lines.size(); i++) {
                String line = this.lines.get(i);
                Matcher child = CHILD.matcher(line);
                if (line.isBlank() || line.stripLeading().startsWith("#") || !child.matches() || indent >= 0 && child.group(1).length() != indent) {
                    continue;
                }
                indent = child.group(1).length();
                int from = i;
                while (from - 1 > this.at && this.lines.get(from - 1).stripLeading().startsWith("#")) {
                    from--;
                }
                if (open != null) {
                    out.get(open)[1] = from;
                }
                open = unquoted(child.group(2));
                out.put(open, new int[] {from, this.lines.size(), i});
            }
            if (open != null) {
                int[] last = out.get(open);
                while (last[1] > last[2] + 1 && this.lines.get(last[1] - 1).isBlank()) {
                    last[1]--;
                }
            }
            return out;
        }

        List<String> child(String name) {
            int[] span = this.children().get(name);
            return span == null ? null : this.lines.subList(span[0], span[1]);
        }

        /** В config.yml остался только enabled. / Only enabled is left in config.yml. */
        boolean bare() {
            Map<String, int[]> own = this.children();
            String line = this.lines.get(this.at);
            String value = line.substring(line.indexOf(':') + 1).strip();
            return (value.isEmpty() || value.startsWith("#")) && own.size() == 1 && own.containsKey("enabled");
        }

        /** Только ключ и enabled. / Only the key and enabled. */
        Block only() {
            List<String> own = this.child("enabled");
            List<String> text = new ArrayList<>(List.of(this.lines.get(this.at)));
            if (own != null) {
                text.addAll(own);
            }
            return new Block(this.key, text, 0);
        }

        List<String> without(String name) {
            int[] span = this.children().get(name);
            List<String> out = new ArrayList<>(this.lines);
            if (span != null) {
                out.subList(span[0], span[1]).clear();
            }
            while (!out.isEmpty() && out.get(out.size() - 1).isBlank()) {
                out.remove(out.size() - 1);
            }
            out.add("");
            return out;
        }

        /** Раздел из файла с настройками из config.yml поверх. / The section of the file with config.yml's settings over it. */
        List<String> with(Block top) {
            Block now = this;
            for (String name : top.children().keySet()) {
                now = new Block(this.key, new ArrayList<>(now.without(name)), this.at);
            }
            List<String> out = new ArrayList<>(now.lines);
            String line = out.get(this.at);
            String value = line.substring(line.indexOf(':') + 1).strip();
            if (!top.children().isEmpty() && (value.startsWith("{}") || value.startsWith("~") || value.startsWith("null"))) {
                out.set(this.at, line.substring(0, line.indexOf(':') + 1));
            }
            int at = this.at + 1;
            List<String> enabled = top.child("enabled");
            if (enabled != null) {
                out.addAll(at, this.indented(enabled, top));
            }
            int end = out.size() - 1;
            for (String name : top.children().keySet()) {
                if (!name.equals("enabled")) {
                    List<String> own = this.indented(top.child(name), top);
                    out.addAll(end, own);
                    end += own.size();
                }
            }
            return out;
        }

        private int indent() {
            for (int[] span : this.children().values()) {
                String line = this.lines.get(span[2]);
                return line.length() - line.stripLeading().length();
            }
            return 2;
        }

        /** Отступ как у остальных настроек раздела. / The same indent as the section's other settings. */
        private List<String> indented(List<String> text, Block from) {
            int shift = this.indent() - from.indent();
            if (shift == 0) {
                return new ArrayList<>(text);
            }
            List<String> out = new ArrayList<>();
            for (String line : text) {
                out.add(line.isBlank() ? line : shift > 0 ? " ".repeat(shift) + line : line.substring(Math.min(-shift, line.length() - line.stripLeading().length())));
            }
            return out;
        }
    }
}

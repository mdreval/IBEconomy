package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.ConfigEdit;
import com.igrobar.ibeconomy.config.ConfigUpgrade;
import com.igrobar.ibeconomy.util.Text;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.7: правка разделов yml карточками: список записей (задания, профессии, привилегии, награды) → карточка с кнопками. Комментарии и порядок
 * в файле остаются, каждое изменение можно вернуть. Файл перечитывается через секунду после последнего клика, а не на каждый.
 * 1.5.7: editing yml sections as cards: a list of entries (quests, jobs, privileges, prizes) → a card with buttons. Comments and the order in
 * the file stay, every change can be undone. The file is reloaded a second after the last click, not on every one.
 */
final class YamlCards {
    enum Kind { NUMBER, TEXT, BOOL, ICON, CHOICE, CURRENCY, LIST, PRIZES, PAY, ACTION, BUTTON, KEY, ITEMS, ITEM, SPOTS, FLAGS, EFFECTS }

    /** 1.6.0: 16 цветов чата: стикеры, наборы, напитки. / The 16 chat colours: stickers, packs, drinks. */
    static final List<String> PAINTS = List.of("&f", "&7", "&8", "&0", "&c", "&4", "&6", "&e", "&a", "&2", "&b", "&3", "&9", "&1", "&d", "&5");

    static Field paint(String key) {
        return new Field(key, Kind.CHOICE, Material.CYAN_DYE, 1, PAINTS);
    }

    /** 1.6.0: вид окна: заголовок, цвет, рамка, заливка и надписи. / The look of a window: the title, colour, frame, fill and texts. */
    static List<Field> look() {
        return List.of(new Field("title", Kind.TEXT, Material.OAK_SIGN), new Field("title-color", Kind.CHOICE, Material.CYAN_DYE, 1, PrivatWindow.COLOURS), new Field("frame", Kind.CHOICE, Material.GRAY_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS),
                new Field("frame-lore", Kind.LIST, Material.PAPER), new Field("fill", Kind.CHOICE, Material.LIGHT_GRAY_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), new Field("fill-lore", Kind.LIST, Material.MAP));
    }

    /** Одна кнопка карточки: ключ в файле, вид, значок, шаг числа, варианты. / One button of a card. */
    record Field(String key, Kind kind, Material icon, double step, List<String> choices) {
        Field(String key, Kind kind, Material icon) {
            this(key, kind, icon, 1, List.of());
        }

        Field(String key, Material icon, double step) {
            this(key, Kind.NUMBER, icon, step, List.of());
        }

        /** Кнопка есть, только если ключ уже записан. / The button is there only when the key is written already. */
        Field ifPresent() {
            List<String> all = new ArrayList<>(this.choices);
            all.add("if-present");
            return new Field(this.key, this.kind, this.icon, this.step, List.copyOf(all));
        }

        /** 1.6.0: своё название кнопки. / An own label of the button. */
        Field as(String label) {
            List<String> all = new ArrayList<>(List.of("#label:" + label));
            all.addAll(this.options());
            if (this.choices.contains("on")) {
                all.add("on"); // включено, пока не выключат / on until switched off
            }
            if (this.choices.contains("if-present")) {
                all.add("if-present");
            }
            return new Field(this.key, this.kind, this.icon, this.step, List.copyOf(all));
        }

        /** Варианты и границы без служебной первой строки. / The options and limits without the service first line. */
        List<String> options() {
            if (this.choices == PrivatWindow.GLASS || this.choices == PrivatWindow.COLOURS || this.choices == PAINTS) {
                return this.choices;
            }
            return this.choices.stream().filter(one -> !one.startsWith("#label:") && !one.equals("if-present") && !one.equals("on")).toList();
        }

        /** Название кнопки в lang: reward.money → cd-money. / The button's lang key. */
        String label() {
            if (this.kind == Kind.KEY) {
                return "cd-key"; // правит команду выдачи ключа / edits the key-giving command
            }
            if (this.choices == PrivatWindow.COLOURS) {
                return "cd-title-color";
            }
            if (this.choices == PAINTS) {
                return this.key.startsWith("rarities.") ? "cd-rarity-" + this.key.substring(9) : "cd-paint";
            }
            if (!this.choices.isEmpty() && this.choices.get(0).startsWith("#label:")) {
                return this.choices.get(0).substring(7);
            }
            return "cd-" + (this.key.endsWith(".enabled") || this.key.startsWith("shop.") || this.key.startsWith("choose.") || this.key.startsWith("finish.") || this.key.endsWith(".percent") || this.key.endsWith(".until") ? this.key.replace('.', '-') : this.key.substring(this.key.lastIndexOf('.') + 1));
        }
    }

    /** Раздел файла, который правится карточками. / A file section edited as cards. */
    record Book(String id, String file, List<String> base, Material icon, List<Field> fields, List<Field> common, List<String> commonBase, Map<String, Object> fresh, boolean fixed, boolean ordered) {
        /** Убирать записи нельзя: по видам приватов живут уже стоящие. / Entries can't be removed: standing privates live by their types. */
        boolean keeps() {
            return this.id.equals("privates");
        }

        String iconKey() {
            return this.keeps() ? "block" : this.fields.stream().filter(field -> field.kind() == Kind.ICON).map(Field::key).findFirst().orElse("icon");
        }
    }

    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    private final Map<String, Cached> cache = new ConcurrentHashMap<>();
    private final AtomicInteger reloads = new AtomicInteger();

    private record Cached(long stamp, long size, YamlConfiguration yaml) {
    }

    YamlCards(IBEconomy plugin, Editor editor, PlacedEditor placed) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
    }

    private String text(Player player, String key, Object... values) {
        return this.placed.text(player, key, values);
    }

    // ------------------------------------------------------------------ file

    YamlConfiguration yaml(String name) {
        File file = this.plugin.file(name);
        Cached now = this.cache.get(file.getPath());
        if (now != null && now.stamp() == com.igrobar.ibeconomy.config.ConfigFiles.stamp(file) && now.size() == com.igrobar.ibeconomy.config.ConfigFiles.size(file)) {
            return now.yaml();
        }
        long stamp = com.igrobar.ibeconomy.config.ConfigFiles.stamp(file);
        long size = com.igrobar.ibeconomy.config.ConfigFiles.size(file);
        YamlConfiguration yaml = com.igrobar.ibeconomy.config.ConfigFiles.whole(file) ? com.igrobar.ibeconomy.config.ConfigFiles.load(file) : YamlConfiguration.loadConfiguration(file);
        this.cache.put(file.getPath(), new Cached(stamp, size, yaml));
        return yaml;
    }

    static String path(List<String> base, String... more) {
        List<String> all = new ArrayList<>(base);
        for (String one : more) {
            all.addAll(List.of(one.split("\\.")));
        }
        return String.join(".", all);
    }

    /** Значение для yml: число, текст в кавычках, [список], {раздел}. / A value for yml. */
    static String render(Object value) {
        if (value instanceof ConfigurationSection section) {
            value = section.getValues(false);
        }
        if (value instanceof Map<?, ?> map) {
            List<String> parts = new ArrayList<>();
            map.forEach((key, one) -> parts.add(render(String.valueOf(key)) + ": " + render(one)));
            return "{" + String.join(", ", parts) + "}";
        }
        if (value instanceof List<?> list) {
            List<String> parts = new ArrayList<>();
            list.forEach(one -> parts.add(render(one)));
            return "[" + String.join(", ", parts) + "]";
        }
        if (value instanceof Double number && number == Math.rint(number) && Math.abs(number) < 1e15) {
            return String.valueOf(number.longValue());
        }
        String text = String.valueOf(value);
        return value instanceof Boolean || value instanceof Number || text.matches("[A-Za-z][A-Za-z0-9_-]*") && !text.matches("(?i)true|false|yes|no|on|off|null|y|n") ? text : ConfigEdit.quote(text);
    }

    /**
     * Новый текст файла: value = null — убрать. Раздел записан в одну строку ({money: 300, xp: 20}) — строка собирается заново.
     * The new file text: value = null — remove. A section written in one line ({money: 300, xp: 20}) is put together anew.
     */
    static String set(String text, Object value, List<String> path) {
        if (value instanceof Block block) {
            return ConfigEdit.set(text, block.text(path.size(), text.contains("\r\n") ? "\r\n" : "\n"), path.toArray(new String[0]));
        }
        if (path.stream().skip(1).anyMatch(one -> one.matches("\\d+"))) { // 1.6.0: запись списка «- {…}» / an entry of a list "- {…}"
            YamlConfiguration whole = new YamlConfiguration();
            try {
                whole.loadFromString(text);
            } catch (org.bukkit.configuration.InvalidConfigurationException broken) {
                return null;
            }
            for (int depth = 1; depth < path.size(); depth++) {
                List<String> at = path.subList(0, depth);
                if (path.get(depth).matches("\\d+") && whole.get(String.join(".", at)) instanceof List<?> old) {
                    List<Object> list = new ArrayList<>(old);
                    int index = Integer.parseInt(path.get(depth));
                    if (depth == path.size() - 1) {
                        if (value == null && index < list.size()) {
                            list.remove(index);
                        } else if (value != null) {
                            put(list, index, value);
                        }
                    } else {
                        Map<String, Object> one = new LinkedHashMap<>();
                        if (index < list.size() && list.get(index) instanceof Map<?, ?> map) {
                            map.forEach((key, item) -> one.put(String.valueOf(key), item));
                        }
                        String key = String.join(".", path.subList(depth + 1, path.size()));
                        if (value == null) {
                            one.remove(key);
                        } else {
                            one.put(key, value);
                        }
                        put(list, index, one);
                    }
                    return set(text, new Block(list), at);
                }
            }
        }
        String rendered = value == null ? null : render(value);
        String done = ConfigEdit.set(text, rendered, path.toArray(new String[0]));
        if (done != null) {
            return done;
        }
        YamlConfiguration yaml = new YamlConfiguration();
        try {
            yaml.loadFromString(text);
        } catch (org.bukkit.configuration.InvalidConfigurationException broken) {
            return null;
        }
        for (int depth = path.size() - 1; depth > 0; depth--) {
            ConfigurationSection inline = yaml.getConfigurationSection(String.join(".", path.subList(0, depth)));
            if (inline == null) {
                continue;
            }
            inline.set(String.join(".", path.subList(depth, path.size())), value);
            String whole = ConfigEdit.set(text, render(deep(inline)), path.subList(0, depth).toArray(new String[0]));
            if (whole != null) {
                return whole;
            }
        }
        return null;
    }

    /** 1.6.0: список записей, каждая на своей строке. / A list of entries, each on its own line. */
    record Block(List<?> list) {
        String text(int depth, String eol) {
            if (this.list.isEmpty()) {
                return "[]";
            }
            StringBuilder out = new StringBuilder();
            this.list.forEach(one -> out.append(eol).append("  ".repeat(depth)).append("- ").append(render(one)));
            return out.toString();
        }
    }

    private static void put(List<Object> list, int index, Object value) {
        if (index < list.size()) {
            list.set(index, value);
        } else {
            list.add(value);
        }
    }

    /** Раздел по пути; запись списка «- {…}» — тоже раздел. / The section at a path; a list entry "- {…}" is a section too. */
    static ConfigurationSection section(YamlConfiguration yaml, List<String> path) {
        ConfigurationSection plain = yaml.getConfigurationSection(String.join(".", path));
        if (plain != null || path.isEmpty()) {
            return plain != null ? plain : yaml;
        }
        for (int depth = 1; depth < path.size(); depth++) {
            if (path.get(depth).matches("\\d+") && yaml.get(String.join(".", path.subList(0, depth))) instanceof List<?> list) {
                int index = Integer.parseInt(path.get(depth));
                if (index < list.size() && list.get(index) instanceof Map<?, ?> map) {
                    ConfigurationSection one = new YamlConfiguration().createSection("one", map);
                    return depth == path.size() - 1 ? one : one.getConfigurationSection(String.join(".", path.subList(depth + 1, path.size())));
                }
                return null;
            }
        }
        return null;
    }

    static Map<String, Object> deep(ConfigurationSection section) {
        Map<String, Object> map = new LinkedHashMap<>();
        for (String key : section.getKeys(false)) {
            Object one = section.get(key);
            map.put(key, one instanceof ConfigurationSection inner ? deep(inner) : one);
        }
        return map;
    }

    /** Записать несколько значений разом и запомнить файл для «Вернуть». / Write several values at once and remember the file for undo. */
    boolean write(Player player, String name, String title, String what, Map<List<String>, Object> changes) {
        File file = this.plugin.file(name);
        try {
            String before = DataFile.read(file);
            String after = before;
            for (Map.Entry<List<String>, Object> one : changes.entrySet()) {
                String next = set(after, one.getValue(), one.getKey());
                if (next == null) {
                    throw new IOException(name + ": " + String.join(".", one.getKey()));
                }
                after = next;
            }
            if (after.equals(before)) {
                return true;
            }
            this.store(file, after);
            this.plugin.audit(player.getName() + " edited " + name + ": " + title);
            this.remember(player, what, "setting", title, file, before, after);
            this.reloadSoon();
            return true;
        } catch (IOException exception) {
            this.plugin.lang().send(player, "error", "%error%", String.valueOf(exception.getMessage()));
            return false;
        }
    }

    /** Файл был before, стал after; null — файла нет. «Назад» и «вперёд» меняют один на другой. / The file was before and became after; null — no file. Back and forward swap one for the other. */
    void remember(Player player, String what, String kind, String title, File file, String before, String after) throws IOException {
        java.util.function.Supplier<String> back = this.swap(title, file, before, after);
        this.editor.undo().push(player, what, kind, title, back, EditorUndo.flip(back, this.swap(title, file, after, before)));
    }

    private java.util.function.Supplier<String> swap(String title, File file, String to, String from) throws IOException {
        byte[] kept = to == null ? null : pack(to);
        int mark = from == null ? 0 : from.hashCode();
        int length = from == null ? -1 : from.length();
        return () -> {
            try {
                String now = file.isFile() ? DataFile.read(file) : null;
                if (now == null ? length >= 0 : now.hashCode() != mark || now.length() != length) {
                    return null; // файл с тех пор правили иначе / the file has been edited some other way since
                }
                if (kept == null) {
                    Files.delete(file.toPath());
                    this.cache.remove(file.getPath());
                } else {
                    file.getParentFile().mkdirs();
                    this.store(file, unpack(kept));
                }
                this.reloadSoon();
                return title;
            } catch (IOException exception) {
                return null;
            }
        };
    }

    /** Создать, заменить или удалить (text = null) файл целиком; отменяется. / Create, replace or delete (text = null) a whole file; can be undone. */
    boolean whole(Player player, String name, String title, String what, String text) {
        File file = new File(this.plugin.getDataFolder(), name);
        try {
            String before = file.isFile() ? DataFile.read(file) : null;
            if (text == null) {
                Files.deleteIfExists(file.toPath());
                this.cache.remove(file.getPath());
            } else {
                file.getParentFile().mkdirs();
                this.store(file, text);
            }
            this.plugin.audit(player.getName() + " " + what + " " + name);
            this.remember(player, what, "menu", title, file, before, text);
            this.reloadSoon();
            return true;
        } catch (IOException exception) {
            this.plugin.lang().send(player, "error", "%error%", String.valueOf(exception.getMessage()));
            return false;
        }
    }

    private void store(File file, String text) throws IOException {
        ConfigUpgrade.write(file.toPath(), text);
        this.cache.remove(file.getPath());
    }

    private static byte[] pack(String text) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (GZIPOutputStream out = new GZIPOutputStream(bytes)) {
            out.write(text.getBytes(StandardCharsets.UTF_8));
        }
        return bytes.toByteArray();
    }

    private static String unpack(byte[] bytes) throws IOException {
        try (GZIPInputStream in = new GZIPInputStream(new ByteArrayInputStream(bytes))) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    /** Десять кликов подряд — одна перезагрузка. / Ten clicks in a row — one reload. */
    void reloadSoon() {
        int mine = this.reloads.incrementAndGet();
        this.plugin.tasks().globalLater(() -> {
            if (this.reloads.get() == mine) {
                this.plugin.reload();
            }
        }, 20L);
    }

    // ------------------------------------------------------------------ list

    String name(Player player, Book book, String id, ConfigurationSection one) {
        String raw = one == null ? "" : one.getString("name", "");
        String key = "cd-" + book.id() + "-" + id.replace('.', '-');
        if (book.fixed()) {
            return this.text(player, key);
        }
        if (raw.isBlank() && this.numbered(book)) {
            return this.text(player, "cd-number-" + book.id(), "%number%", book.id().equals("pass") ? id : String.valueOf(Integer.parseInt(id) + 1));
        }
        if (raw.isBlank() && goodsItem(one) != null) {
            return Text.color("&f") + Auction.itemName(goodsItem(one));
        }
        if (raw.isBlank() && book.keeps()) {
            String type = this.text(player, "privat-type-" + id);
            raw = type.equals("privat-type-" + id) ? id : type;
        }
        if (raw.isBlank() && book.id().equals("moves")) {
            String group = this.plugin.service().groups().resolve(id);
            raw = group == null ? id : this.plugin.groupDisplayName(group, player);
        }
        raw = raw.isBlank() ? id : raw;
        if (book.id().equals("boss") && one != null && one.getString("color", "").startsWith("&")) {
            raw = one.getString("color") + Text.strip(Text.color(this.tags(player, raw)));
        }
        return Text.color("&f") + Text.color(this.tags(player, raw).replace("{target}", one == null ? "" : String.valueOf(one.get("target", ""))).replace("%target%", one == null ? "" : String.valueOf(one.get("target", ""))));
    }

    /** 1.5.8: пометка у строки, которую переводит плагин; своя строка — без неё. / The mark on a line the plugin translates; an own line has none. */
    private String ours(Player player, Object raw) {
        return raw != null && String.valueOf(raw).matches("(?s).*\\{(t:|action-(name|about):).*") ? " " + this.text(player, "cd-own-lang") : "";
    }

    private String words(Player player, String raw) {
        return raw.contains("{action-") ? this.plugin.extras().customMenus().actionTexts(player, raw).replaceAll("\\n(&7)?", " ") : raw;
    }

    private String tags(Player player, String raw) {
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("\\{t:([\\w-]+)}").matcher(raw);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            matcher.appendReplacement(out, java.util.regex.Matcher.quoteReplacement(this.text(player, matcher.group(1))));
        }
        String text = this.plugin.extras().customMenus().actionTexts(player, matcher.appendTail(out).toString()).replace("%c%", "");
        return text.contains("{key:") ? this.plugin.extras().shop().localize(text, player) : text;
    }

    List<String> ids(Book book) {
        if (this.yaml(book.file()).get(String.join(".", book.base())) instanceof List<?> list) {
            return java.util.stream.IntStream.range(0, list.size()).mapToObj(String::valueOf).toList();
        }
        ConfigurationSection section = this.yaml(book.file()).getConfigurationSection(String.join(".", book.base()));
        return section == null ? List.of() : new ArrayList<>(section.getKeys(false));
    }

    /** 1.6.0: свои кнопки над списком книги (ячейки 1–7). / Own buttons above a book's list (slots 1–7). */
    interface Buttons {
        void add(Player player, Menu menu, Consumer<Player> again);
    }

    final Map<String, Buttons> above = new java.util.HashMap<>();
    /** Кнопки карточки: id записи — в строке. / Buttons of a card, with the entry's id. */
    interface CardButtons {
        void add(Player player, Menu menu, String id, Consumer<Player> again);
    }

    /** 1.6.0: запись из другого файла первой в списке книги: трапка среди предметов для боя. / An entry of another file, first in a book's list: the trap among battle items. */
    interface First {
        ItemStack icon(Player player);

        void open(Player player, Consumer<Player> back);
    }

    final Map<String, First> first = new java.util.HashMap<>();

    final Map<String, CardButtons> inside = new java.util.HashMap<>();

    /** 1.6.0: записи самого плагина: выключить можно, удалить нельзя. / The plugin's own entries: may be switched off, not deleted. */
    final Map<String, java.util.function.Predicate<String>> locked = new java.util.HashMap<>();

    private boolean locked(Book book, String id) {
        return id != null && this.locked.containsKey(book.id()) && this.locked.get(book.id()).test(id);
    }

    /** 1.6.0: что ещё поменять вместе с этой кнопкой. / What else changes together with this button. */
    interface Along {
        void add(Player player, List<String> path, Object value, Map<List<String>, Object> changes);
    }

    final Map<String, Along> along = new java.util.HashMap<>();

    /** Записи без названий: номер подбирается сам. / Entries without names: the number is chosen by itself. */
    private boolean numbered(Book book) {
        return book.id().equals("pass") || this.yaml(book.file()).get(String.join(".", book.base())) instanceof List<?>;
    }

    private static boolean goods(Book book) {
        return book.fields().stream().anyMatch(field -> field.kind() == Kind.ITEM);
    }

    private static ItemStack goodsItem(ConfigurationSection one) {
        return one == null || !one.isSet("item") ? null : Cases.safeItem(one.get("item"));
    }

    /** Свои блоки приватов и цены как на другой карте. / Own private blocks and prices like on another map. */
    ShopEditor shops;
    /** 1.5.8: перенос вещей. / Moving items. */
    MoveEditor moves;

    void list(Player player, Book book, int page, Consumer<Player> back) {
        List<String> ids = new ArrayList<>(book.fixed() ? List.copyOf(book.fresh().keySet()) : this.ids(book));
        if (this.first.containsKey(book.id())) {
            ids.add(0, "#");
        }
        this.list(player, book, page, back, ids);
    }

    private void list(Player player, Book book, int page, Consumer<Player> back, List<String> ids) {
        YamlConfiguration yaml = this.yaml(book.file());
        int at = Editor.page(page, ids.size());
        Consumer<Player> again = who -> this.list(who, book, at, back);
        Menu menu = this.editor.list(player, this.text(player, "cd-book-" + book.id()), at, Editor.pages(ids.size()), next -> this.list(player, book, next, back), back);
        this.placed.undoButton(player, menu, 5, again);
        if (book.id().equals("moves")) {
            this.moves.buttons(player, menu, again); // карты выбираются кликом / maps are picked by a click
        } else if (!book.fixed() && !book.keeps()) {
            boolean goods = goods(book);
            menu.set(4, this.placed.item(player, Material.LIME_DYE, goods ? "cd-new-item" : "cd-new"), goods ? null : click -> this.create(click.player(), book, at, back));
            if (goods) {
                menu.onInventory(item -> this.fresh(player, book, "", Map.of("item", Loot.write(item)), again));
            }
        }
        if (this.above.containsKey(book.id())) {
            this.above.get(book.id()).add(player, menu, again);
        }
        if (book.keeps()) {
            this.shops.privateButtons(player, menu, book, again);
        } else if (book.id().equals("ranks")) {
            menu.set(2, this.placed.item(player, Material.PAINTING, "se-ranks"), click -> this.shops.ranks(click.player(), again));
        }
        if (!book.common().isEmpty()) {
            menu.set(3, this.placed.item(player, Material.COMPARATOR, "cd-common"), click -> this.card(click.player(), book, null, again));
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < ids.size(); i++) {
            String id = ids.get(at * Auction.INNER.length + i);
            if (id.equals("#")) {
                First extra = this.first.get(book.id());
                menu.set(Auction.INNER[i], extra.icon(player), click -> extra.open(click.player(), again));
                continue;
            }
            ConfigurationSection one = section(yaml, this.full(book, id));
            List<String> lore = new ArrayList<>();
            for (Field field : book.fields()) {
                Object value = this.common(book, field, one == null ? null : one.get(field.key()), yaml);
                if (value != null && lore.size() < 9 && field.kind() != Kind.ICON && field.kind() != Kind.ITEM && !field.key().equals("name") && !field.key().equals("lore") && !field.key().equals("perks") && !(value instanceof List<?> list && list.isEmpty()) && !String.valueOf(value).isBlank()) {
                    lore.add(Text.color("&7") + Text.strip(this.text(player, field.label())) + ": " + Text.color("&f") + this.brief(player, field, value));
                }
            }
            lore.add("");
            boolean off = book.keeps() && one != null && number(one.get("price")) <= 0; // цена 0 — в магазине нет / price 0 — not in the shop
            if (off) {
                lore.addAll(this.placed.lines(player, "se-not-sold"));
            }
            lore.addAll(this.placed.lines(player, book.keeps() ? "se-privat-click" : book.fixed() ? "ed-click-open" : this.locked(book, id) ? "cd-list-locked" : book.ordered() ? "cd-list-order" : "cd-list-click"));
            boolean own = book.keeps() && !ShopEditor.STANDARD.contains(id);
            if (own) {
                lore.addAll(this.placed.lines(player, "se-own-delete"));
            }
            Material icon = off || one != null && !one.getBoolean("enabled", true) ? Material.GRAY_DYE : one == null ? book.fixed() && book.fresh().get(id) instanceof Material own1 ? own1 : book.icon() : Menu.material(one.getString(book.iconKey()), goodsItem(one) != null ? goodsItem(one).getType()
                    : book.fixed() && book.fresh().get(id) instanceof Material own2 ? own2 : book.icon());
            menu.set(Auction.INNER[i], Menu.item(icon, (book.ordered() ? Text.color("&e") + (at * Auction.INNER.length + i + 1) + ". " : "") + this.name(player, book, id, one), lore), click -> {
                if (click.shift() && click.right() && this.locked(book, id)) {
                    this.plugin.lang().send(click.player(), "cd-locked");
                } else if (click.shift() && click.right() && !book.fixed() && !book.keeps()) {
                    this.write(click.player(), book.file(), id, "delete", single(this.full(book, id), null));
                    again.accept(click.player());
                } else if (click.shift() && click.right() && own) {
                    this.shops.removePrivate(click.player(), book, id);
                    again.accept(click.player());
                } else if (click.shift() && !click.right() && book.ordered()) {
                    this.up(click.player(), book, id);
                    again.accept(click.player());
                } else {
                    this.card(click.player(), book, id, again);
                }
            });
        }
        menu.open(player);
    }

    /** Цена карты не задана — действует общая. / A map without a price has the common one. */
    private Object common(Book book, Field field, Object value, YamlConfiguration yaml) {
        if (book.id().startsWith("store-") && yaml != null) {
            // 1.6.0: не записано у товара — как у категории, а у той — как у магазина / not written for a good — as in its category, there — as in the shop
            boolean money = field.key().equals("currency");
            for (int depth = book.base().size(); value == null && depth >= 2 && (money || field.key().equals("markup")); depth--) {
                value = yaml.get(String.join(".", book.base().subList(0, depth)) + "." + field.key());
            }
            if ((money || field.key().equals("currency2")) && value != null && String.valueOf(value).equalsIgnoreCase(this.plugin.service().currencyManager().primary().id())) {
                return "";
            }
            return value == null && field.key().equals("amount") ? Integer.valueOf(1) : value;
        }
        if (book.id().equals("moves") && field.key().equals("currency") && (value == null || String.valueOf(value).isBlank())) {
            return this.plugin.extras().donations().donationCurrency().id(); // пусто — донатная / blank — the donation one
        }
        if (value == null && book.id().equals("choose") && book.file().equals("shop.yml") && field.key().equals("choose.frame")) {
            return DonationShop.CHOOSE_FRAME; // не записано — рамка салатовая / not written — the frame is lime
        }
        return value == null && yaml != null && book.id().equals("moves") && field.key().equals("price") ? yaml.get("price", 50) : value;
    }

    static Map<List<String>, Object> single(List<String> path, Object value) {
        Map<List<String>, Object> map = new LinkedHashMap<>();
        map.put(path, value);
        return map;
    }

    private List<String> full(Book book, String id, String... more) {
        List<String> all = new ArrayList<>(id == null ? book.commonBase() : book.base());
        if (id != null) {
            all.addAll(book.fixed() ? List.of(id.split("\\.")) : List.of(id));
        }
        for (String one : more) {
            all.addAll(List.of(one.split("\\.")));
        }
        return all;
    }

    /** Название новой кнопки ещё не меняли. / A new button's name hasn't been changed yet. */
    private boolean justMade(Player player, String name) {
        return name.equals("&fНовая кнопка / New button") || name.equals(this.local(player, MenuEditor.NEW_NAME));
    }

    /** {new:boss} — «Новый босс» на языке того, кто создаёт. / {new:boss} — "New boss" in the language of the one who creates. */
    Object local(Player player, Object value) {
        if (!(value instanceof String text) || !text.contains("{new:")) {
            return value;
        }
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("\\{new:([a-z-]+)}").matcher(text);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            matcher.appendReplacement(out, java.util.regex.Matcher.quoteReplacement(this.text(player, "new-" + matcher.group(1))));
        }
        return matcher.appendTail(out).toString();
    }

    /** Что написал админ, то и название; цвет — готовый, если не указал своего. / What the admin typed is the name; the colour is the ready one unless he gave his own. */
    private static String title(String ready, String typed) {
        String text = typed.strip();
        if (ready.contains("{target}")) {
            return ready; // имя задания собирается само / a quest's name is put together by itself
        }
        java.util.regex.Matcher colour = java.util.regex.Pattern.compile("^(?:&[0-9a-fk-or])+").matcher(ready);
        return text.startsWith("&") || !colour.find() ? text : colour.group() + text;
    }

    private static final String CYRILLIC = "абвгдеёжзийклмнопрстуфхцчшщъыьэюяіїєґ";
    private static final String[] LATIN = {"a", "b", "v", "g", "d", "e", "e", "zh", "z", "i", "y", "k", "l", "m", "n", "o", "p", "r", "s", "t", "u", "f", "h", "ts", "ch", "sh", "sch", "", "y", "", "e", "yu", "ya", "i", "yi", "ye", "g"};

    /** 1.6.2: внутреннее имя из названия на любом языке: «Ледяной король» → ledyanoy-korol; занято — ledyanoy-korol-2. / The inner name out of a name in any language; taken — with a number. */
    static String slug(String typed, String other, java.util.Collection<String> taken) {
        StringBuilder out = new StringBuilder();
        for (char c : java.text.Normalizer.normalize(Text.strip(Text.color(typed)).toLowerCase(Locale.ROOT).replace('ł', 'l').replace('ı', 'i').replace("ß", "ss"), java.text.Normalizer.Form.NFC).toCharArray()) {
            int at = CYRILLIC.indexOf(c);
            out.append(at >= 0 ? LATIN[at] : java.text.Normalizer.normalize(String.valueOf(c), java.text.Normalizer.Form.NFD).replaceAll("\\p{M}", ""));
        }
        String id = out.toString().replaceAll("[^a-z0-9_]+", "-").replaceAll("^-+|-+$", "");
        id = id.length() > 32 ? id.substring(0, 32).replaceAll("-+$", "") : id;
        if (id.length() < 2) {
            id = id.isEmpty() ? other : other + "-" + id; // иероглифы и знаки: boss, boss-2… / hieroglyphs and signs
        }
        String free = id;
        for (int i = 2; taken.contains(free); i++) {
            free = id + "-" + i;
        }
        return free;
    }

    private void create(Player player, Book book, int page, Consumer<Player> back) {
        if (this.numbered(book)) {
            List<String> ids = this.ids(book);
            int next = book.id().equals("pass") ? ids.stream().filter(one -> one.matches("\\d+")).mapToInt(Integer::parseInt).max().orElse(0) + 1 : ids.size();
            this.fresh(player, book, String.valueOf(next), Map.of(), who -> this.list(who, book, 999, back));
            return;
        }
        // имя привилегии — группа LuckPerms, она только латиницей; остальное можно назвать на любом языке
        // a privilege's name is a LuckPerms group, Latin only; anything else may be named in any language
        boolean strict = book.id().equals("ranks");
        boolean named = !strict && book.fresh().get("name") instanceof String;
        this.editor.ask(player, named ? "cd-ask-name" : "cd-ask-id", typed -> {
            String id = strict ? typed.strip().toLowerCase(Locale.ROOT).replace(' ', '-') : slug(typed, book.id(), this.ids(book));
            if (!id.matches("[a-z0-9_-]{2,48}")) {
                this.plugin.lang().send(player, "cd-bad-id");
            } else if (this.ids(book).contains(id)) {
                this.plugin.lang().send(player, "cd-taken", "%name%", id);
            } else {
                Map<List<String>, Object> all = new LinkedHashMap<>();
                Map<String, Object> ready = new LinkedHashMap<>(book.fresh());
                ready.replaceAll((key, value) -> this.local(player, value));
                if (named) {
                    ready.put("name", title(String.valueOf(ready.get("name")), typed));
                }
                // новая привилегия — своя группа LuckPerms, а не newrank / a new privilege has its own LuckPerms group, not newrank
                ready.forEach((key, value) -> {
                    if (value instanceof Map<?, ?> inner && !inner.isEmpty() && !book.id().equals("ranks") && !book.id().equals("quests") && !book.id().equals("path")) {
                        flat(Map.of(key, value), this.full(book, id), all);
                        return;
                    }
                    all.put(this.full(book, id, key), !book.id().equals("ranks") ? value : value instanceof List<?> list
                        ? list.stream().map(one -> String.valueOf(one).replace("newrank", id)).toList() : value.equals("newrank") ? id : value);
                });
                if (this.write(player, book.file(), id, "create", all)) {
                    this.card(player, book, id, who -> this.list(who, book, 999, back));
                    return;
                }
            }
            this.list(player, book, page, back);
        });
    }

    /** 1.6.0: новая запись без вопроса про название: id пуст — i1, i2… / A new entry without asking for a name: a blank id — i1, i2… */
    private void fresh(Player player, Book book, String id, Map<String, Object> more, Consumer<Player> back) {
        List<String> ids = this.ids(book);
        String own = id;
        for (int i = 1; own.isEmpty() || id.isEmpty() && ids.contains(own); i++) {
            own = "i" + i;
        }
        String key = own;
        Map<String, Object> values = new LinkedHashMap<>(book.fresh());
        values.replaceAll((name, value) -> this.local(player, value));
        values.putAll(more);
        Map<List<String>, Object> all = new LinkedHashMap<>();
        if (this.yaml(book.file()).get(String.join(".", book.base())) instanceof List<?>) {
            all.put(this.full(book, key), values);
        } else {
            flat(values, this.full(book, key), all);
        }
        if (this.write(player, book.file(), key, "create", all)) {
            this.card(player, book, key, back);
        } else {
            back.accept(player);
        }
    }

    /** Поднять запись на одну строку выше: раздел собирается заново в новом порядке. / Move an entry one line up: the section is put together in a new order. */
    void up(Player player, Book book, String id) {
        List<String> ids = new ArrayList<>(this.ids(book));
        int at = ids.indexOf(id);
        if (at <= 0) {
            return;
        }
        if (this.yaml(book.file()).get(String.join(".", book.base())) instanceof List<?> list) {
            List<Object> next = new ArrayList<>(list);
            java.util.Collections.swap(next, at, at - 1);
            this.write(player, book.file(), id, "move", single(book.base(), new Block(next)));
            return;
        }
        ids.remove(at);
        ids.add(at - 1, id);
        ConfigurationSection section = this.yaml(book.file()).getConfigurationSection(String.join(".", book.base()));
        Map<List<String>, Object> all = new LinkedHashMap<>();
        all.put(book.base(), null);
        for (String one : ids) {
            flat(deep(section.getConfigurationSection(one)), new ArrayList<>(this.full(book, one)), all);
        }
        this.write(player, book.file(), id, "move", all);
    }

    private static void flat(Map<String, Object> map, List<String> at, Map<List<String>, Object> all) {
        map.forEach((key, value) -> {
            List<String> path = new ArrayList<>(at);
            if (value instanceof Map<?, ?> inner && !inner.isEmpty()) {
                Map<String, Object> next = new LinkedHashMap<>();
                inner.forEach((name, item) -> next.put(String.valueOf(name), item));
                path.addAll(List.of(key));
                flat(next, path, all);
                return;
            }
            path.add(key);
            all.put(path, value);
        });
    }

    // ------------------------------------------------------------------ card

    private static final int[] SLOTS = {10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};

    /** Коротко для названия и списка: длинное — в описании карточки. / Short for a name and a list: the long text is in the card's description. */
    private String brief(Player player, Field field, Object value) {
        String text = this.shown(player, field, value).replace("\n", " ").trim();
        return text.length() > 38 ? text.substring(0, 36).trim() + "…" : text;
    }

    String shown(Player player, Field field, Object value) {
        if (value == null && field.key().equals("target")) {
            return "1";
        }
        if (field.key().equals("go") && (value == null || String.valueOf(value).isBlank())) {
            return Text.strip(this.text(player, "cd-go-auto"));
        }
        if (field.key().equals("go") && String.valueOf(value).startsWith("world:")) {
            return String.valueOf(value).substring(6);
        }
        if (field.kind() == Kind.CHOICE && (value == null || String.valueOf(value).isBlank()) && (field.key().equals("source") || field.key().equals("delivery"))) {
            value = field.options().get(0); // не записано — как у карты или магазина / not written — as the map or the shop has it
        }
        if (value == null && field.kind() == Kind.CURRENCY) {
            value = "";
        }
        if (value == null && field.kind() != Kind.BOOL) {
            return this.text(player, "cd-empty");
        }
        if (field.kind() == Kind.BOOL) {
            return this.text(player, Boolean.TRUE.equals(value) ? "ed-on" : "ed-off");
        }
        if (field.choices() == PAINTS) {
            return Text.color(value + "■■■ &7") + value;
        }
        if (field.choices() == PrivatWindow.COLOURS) {
            String glass = PrivatWindow.INKS.get(String.valueOf(value));
            return String.valueOf(value).isBlank() ? this.text(player, "cd-empty") : glass == null ? String.valueOf(value) : this.colour(player, glass);
        }
        if (field.kind() == Kind.CHOICE) {
            String key = "cd-" + field.key().substring(field.key().lastIndexOf('.') + 1) + "-" + value;
            String text = this.text(player, key);
            if (text.equals(key) && field.choices() == PrivatWindow.GLASS) {
                String colour = this.colour(player, String.valueOf(value));
                if (!colour.isEmpty()) {
                    return colour;
                }
                Material glass = Material.matchMaterial(String.valueOf(value));
                return glass == null ? this.text(player, "cd-empty") : CustomMenus.nice(glass);
            }
            return text.equals(key) ? String.valueOf(value) : text;
        }
        if (field.kind() == Kind.KEY) {
            String[] key = key(value);
            return key == null ? this.text(player, "cd-empty") : Text.strip(this.plugin.extras().cases().keyName(key[0], player)) + " ×" + key[1];
        }
        if (field.kind() == Kind.CURRENCY) {
            if (String.valueOf(value).isBlank() && !field.options().isEmpty()) {
                value = field.options().get(0); // у донат-магазина пусто — рубины, а не доллары / empty in a donation shop means rubies, not dollars
            }
            var currency = String.valueOf(value).isBlank() ? this.plugin.service().currencyManager().primary() : this.plugin.service().currencyManager().get(String.valueOf(value));
            return currency == null ? String.valueOf(value) : Text.strip(Text.color(currency.namePlural()));
        }
        if (field.label().equals("cd-size") && value != null) {
            int side = PrivateBlocks.half((int) number(value)) * 2 + 1;
            return side + "×" + side;
        }
        if (field.kind() == Kind.BUTTON) {
            String line = value instanceof List<?> list ? list.stream().map(String::valueOf).filter(one -> !one.matches("(?i)\\[(sound|close|refresh)].*")).findFirst().orElse("") : String.valueOf(value);
            return line.isBlank() ? this.text(player, "cd-empty") : line.regionMatches(true, 0, "[action] ", 0, 9)
                    ? Text.strip(this.plugin.extras().holograms().actionTitle(line.substring(9).trim(), this.plugin.lang().languageOf(player))) : line;
        }
        if (field.kind() == Kind.ITEMS || field.kind() == Kind.SPOTS || field.kind() == Kind.EFFECTS) {
            return String.valueOf(value instanceof List<?> list ? list.size() : 0);
        }
        if (field.kind() == Kind.ITEM) {
            ItemStack item = Cases.safeItem(value);
            return item == null ? this.text(player, "cd-empty") : Auction.itemName(item) + (item.getAmount() > 1 ? " ×" + item.getAmount() : "");
        }
        if (field.kind() == Kind.PAY) {
            return String.valueOf(value instanceof ConfigurationSection section ? section.getKeys(false).size() : 0);
        }
        if (field.kind() == Kind.FLAGS) {
            return value instanceof List<?> list && !list.isEmpty() ? String.join(", ", list.stream().map(one -> this.flag(player, field, String.valueOf(one))).toList()) : this.text(player, "cd-empty");
        }
        if (value instanceof List<?> list) {
            return list.isEmpty() ? this.text(player, "cd-empty") : Text.strip(Text.color(this.tags(player, list.stream().map(one -> one instanceof Double number && number == Math.rint(number) ? String.valueOf(number.longValue()) : String.valueOf(one)).collect(java.util.stream.Collectors.joining(", ")))));
        }
        if (field.kind() == Kind.ACTION && !String.valueOf(value).isBlank()) {
            return Text.strip(this.plugin.extras().holograms().actionTitle(String.valueOf(value), this.plugin.lang().languageOf(player)));
        }
        String text = Text.strip(Text.color(this.tags(player, SettingsSearch.show(value instanceof Double number && number == Math.rint(number) ? (Object) number.longValue() : value))));
        return text.isBlank() && !String.valueOf(value).isBlank() ? String.valueOf(value) : text.isBlank() || text.equals("\"\"") ? this.text(player, "cd-empty") : text;
    }

    /** id = null — общие настройки раздела. / id = null — the section's common settings. */
    void card(Player player, Book book, String id, Consumer<Player> back) {
        YamlConfiguration yaml = this.yaml(book.file());
        List<String> base = this.full(book, id);
        ConfigurationSection one = section(yaml, base);
        if (one == null && id != null && !book.fixed()) {
            back.accept(player);
            return;
        }
        List<Field> fields = id == null ? book.common() : book.fields();
        boolean lone = id == null && book.base().equals(List.of("-")); // 1.6.0: настройки без списка / settings without a list
        String title = id == null ? this.text(player, lone ? "cd-book-" + book.id() : "cd-common") : this.name(player, book, id, one);
        Consumer<Player> again = who -> this.card(who, book, id, back);
        Menu menu = new Menu(6, Menu.fit(lone ? title : Text.strip(this.text(player, "cd-book-" + book.id()) + ": " + title))).framed();
        menu.set(45, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        this.placed.undoButton(player, menu, 49, again);
        String icon = one == null ? null : one.getString(book.iconKey());
        menu.set(4, Menu.item(id == null ? Material.COMPARATOR : Menu.material(icon, goodsItem(one) != null ? goodsItem(one).getType() : book.fixed() && book.fresh().get(id) instanceof Material own ? own : book.icon()), title, id == null ? List.of() : List.of(Text.color("&8" + id))), null);
        int slot = 0;
        for (Field field : fields) {
            if (field.choices().contains("if-present") && (one == null || one.get(field.key()) == null)) {
                continue;
            }
            if (field.kind() == Kind.KEY && (one == null || key(one.get(field.key())) == null)) {
                continue; // товар не про ключ / the item is not a key
            }
            if (slot >= SLOTS.length) {
                break;
            }
            Object value = this.common(book, field, one == null ? null : one.get(field.key()), id == null ? null : yaml);
            this.button(player, menu, SLOTS[slot++], book, id, field, value == null && field.choices().contains("on") ? Boolean.TRUE : value, again);
        }
        if (this.inside.containsKey(book.id())) {
            this.inside.get(book.id()).add(player, menu, id, again);
        }
        if (fields.stream().anyMatch(field -> field.kind() == Kind.ITEM)) {
            menu.onInventory(item -> {
                this.write(player, book.file(), Text.strip(title), "edit", single(this.full(book, id, "item"), Loot.write(item)));
                again.accept(player);
            });
        } else if (fields.stream().anyMatch(field -> field.kind() == Kind.ICON)) {
            menu.onInventory(item -> {
                // клик по вещи в своём инвентаре — это значок / a click on an item of the own inventory is the icon
                this.write(player, book.file(), Text.strip(title), "edit", single(this.full(book, id, fields.stream().filter(field -> field.kind() == Kind.ICON).findFirst().orElseThrow().key()), item.getType().name()));
                again.accept(player);
            });
        }
        String action = id != null && book.id().equals("menu") ? actionIn(anyClick(one)) : null;
        if (action != null) {
            menu.set(47, this.placed.item(player, this.editor.actionIcon(action), "cd-from-action", "%name%", this.plugin.extras().holograms().actionTitle(action, this.plugin.lang().languageOf(player))), click -> {
                Map<List<String>, Object> changes = new LinkedHashMap<>();
                this.look(click.player(), book, id, one, action, action, true, changes);
                this.write(click.player(), book.file(), id + ": " + Text.strip(this.text(click.player(), "cd-from-action")), "edit", changes);
                again.accept(click.player());
            });
        }
        if (id != null && !book.fixed() && !this.locked(book, id) && (!book.keeps() || !ShopEditor.STANDARD.contains(id))) {
            menu.set(53, this.placed.item(player, Material.LAVA_BUCKET, "cd-delete"), click -> {
                if (click.shift() && book.keeps()) {
                    this.shops.removePrivate(click.player(), book, id);
                    back.accept(click.player());
                } else if (click.shift()) {
                    this.write(click.player(), book.file(), id, "delete", single(this.full(book, id), null));
                    back.accept(click.player());
                }
            });
        }
        menu.open(player);
    }

    private void button(Player player, Menu menu, int slot, Book book, String id, Field field, Object value, Consumer<Player> again) {
        String label = Text.strip(this.text(player, field.label()));
        List<String> lore = new ArrayList<>();
        String about = this.text(player, field.label() + "-lore");
        if (!about.equals(field.label() + "-lore")) {
            int now = (int) number(value);
            int half = PrivateBlocks.half(now);
            // у привата размер и высота — живые числа, а не пример / a private's size and height are live numbers, not an example
            lore.addAll(this.placed.lines(player, field.label() + (field.key().equals("height") && now == 0 ? "-all-lore" : "-lore"), "%side%", String.valueOf(half * 2 + 1), "%half%", String.valueOf(half),
                    "%value%", String.valueOf(now), "%tall%", String.valueOf(now * 2 + 1)));
        }
        if (field.kind() == Kind.LIST || field.kind() == Kind.PRIZES) {
            int number = 1;
            for (Object line : value instanceof List<?> list ? list : List.of()) {
                lore.add(Text.color("&8" + number++ + ". &f") + Text.strip(Text.color(this.tags(player, String.valueOf(line)))).replace("\n", " ") + this.ours(player, line));
            }
        }
        if (field.kind() == Kind.TEXT && this.shown(player, field, value).length() > 38) {
            lore.addAll(this.editor.wrap(this.shown(player, field, value).replace("\n", " ")));
        }
        if (field.kind() == Kind.TEXT && !this.ours(player, value).isEmpty()) {
            lore.add(this.ours(player, value).trim());
        }
        lore.add("");
        lore.addAll(this.placed.lines(player, switch (field.kind()) {
            case NUMBER -> "cd-click-number";
            case BOOL -> "ed-click-toggle";
            case CHOICE, CURRENCY -> field.choices() == PAINTS ? "cd-click-paint" : field.choices() == PrivatWindow.GLASS || field.choices() == PrivatWindow.COLOURS ? "cd-click-glass" : field.options().size() > 6 ? "ed-click-choose" : "ed-click-cycle";
            case ICON -> "cd-click-icon";
            case PAY, ITEMS, FLAGS, EFFECTS -> "ed-click-open";
            case ITEM -> "cd-click-item";
            case SPOTS -> "cd-click-spots";
            case ACTION, BUTTON -> "cd-click-action";
            case KEY -> "cd-click-key";
            case LIST -> field.key().equals("maps") || field.key().equals("worlds") || field.key().endsWith("-maps") ? "cd-click-maps" : "cd-click-list";
            default -> "ed-click-write";
        }, "%step%", SettingsSearch.show(field.step() == Math.rint(field.step()) ? (Object) (long) field.step() : field.step())));
        Material icon = field.kind() == Kind.ICON ? Menu.material(value == null ? null : String.valueOf(value), field.icon())
                : field.choices() == PAINTS ? value == null ? field.icon() : Stickers.dye(String.valueOf(value))
                : field.choices() == PrivatWindow.COLOURS ? Menu.material(PrivatWindow.INKS.getOrDefault(String.valueOf(value), ""), field.icon())
                : field.choices() == PrivatWindow.GLASS ? value == null || String.valueOf(value).isBlank() ? Material.GLASS_PANE : Menu.material(String.valueOf(value), field.icon())
                : field.kind() == Kind.BOOL ? Boolean.TRUE.equals(value) ? Material.LIME_DYE : Material.GRAY_DYE : field.icon();
        String title = Text.color("&e") + label + (field.kind() == Kind.LIST ? "" : ": " + Text.color("&f") + this.brief(player, field, value));
        menu.set(slot, Menu.item(icon, title, lore), click -> this.edit(click, book, id, field, value, again));
    }

    private void put(Player player, Book book, String id, Field field, Object value, Consumer<Player> again) {
        Map<List<String>, Object> changes = single(this.full(book, id, field.key()), value);
        if (field.kind() == Kind.BUTTON || field.key().startsWith("actions.")) {
            List<String> path = this.full(book, id, "actions");
            if (this.yaml(book.file()).get(String.join(".", path)) instanceof List<?>) {
                changes = single(path, map(field.key().substring(8), value)); // actions: [..] без any / actions: [..] without any
            }
        }
        if ((field.key().equals("title") || field.key().endsWith(".title")) && String.valueOf(value).matches(".*(?:&[0-9a-fA-F#]|<).*")) {
            changes = new LinkedHashMap<>(changes);
            List<String> ink = this.full(book, id, field.key() + "-color");
            if (this.yaml(book.file()).isSet(String.join(".", ink))) {
                changes.put(ink, null); // цвет написан в самом заголовке — он и главный / the colour is written in the title itself — it wins
            }
        }
        if (field.key().equals("rows")) {
            changes.put(this.full(book, id, "size"), null); // size главнее rows / size wins over rows
        }
        if (id != null && this.along.containsKey(book.id())) {
            changes = new LinkedHashMap<>(changes);
            this.along.get(book.id()).add(player, this.full(book, id, field.key()), value, changes);
        }
        String title = id == null ? "" : (book.id().equals("sticker") || book.id().equals("stickers") ? Text.strip(this.name(player, book, id, section(this.yaml(book.file()), this.full(book, id)))) : id) + ": ";
        this.write(player, book.file(), title + Text.strip(this.text(player, field.label())), "edit", changes);
        again.accept(player);
    }

    private static double number(Object value) {
        try {
            return value instanceof Number number ? number.doubleValue() : value == null ? 0 : Double.parseDouble(String.valueOf(value).trim().replace(',', '.'));
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    /** Границы числа (choices: [от, до]). / The number's limits (choices: [from, to]). */
    private static double within(Field field, double value) {
        return field.options().size() == 2 ? Math.max(number(field.options().get(0)), Math.min(number(field.options().get(1)), value)) : Math.max(0, value);
    }

    /** 1234.0 → 1234, 0.1+0.2 → 0.3. */
    static Object neat(double value) {
        double round = Math.round(value * 100.0) / 100.0;
        return round == Math.rint(round) ? (Object) (long) round : (Object) round;
    }

    private void edit(Menu.Click click, Book book, String id, Field field, Object value, Consumer<Player> again) {
        Player player = click.player();
        String label = Text.strip(this.text(player, field.label()));
        switch (field.kind()) {
            case BOOL -> this.put(player, book, id, field, !Boolean.TRUE.equals(value), again);
            case NUMBER -> {
                if (click.shift()) {
                    this.editor.ask(player, "cd-ask-number", typed -> {
                        Object fresh = SettingsSearch.parse(0, typed);
                        if (fresh == null || ((Number) fresh).doubleValue() < 0) {
                            this.plugin.lang().send(player, "ed-search-bad", "%input%", typed);
                            again.accept(player);
                        } else {
                            this.put(player, book, id, field, neat(within(field, ((Number) fresh).doubleValue())), again);
                        }
                    }, "%name%", label, "%value%", this.shown(player, field, value));
                } else {
                    this.put(player, book, id, field, neat(within(field, number(value == null && field.key().equals("target") ? 1 : value) + (click.right() ? -field.step() : field.step()))), again);
                }
            }
            case CHOICE, CURRENCY -> {
                if (field.choices() == PAINTS) {
                    ConfigurationSection one = section(this.yaml(book.file()), this.full(book, id));
                    this.paint(player, Text.strip(id == null ? label : this.name(player, book, id, one)), value == null ? "" : String.valueOf(value), code -> this.put(player, book, id, field, code, again), again);
                    return;
                }
                if (field.choices() == PrivatWindow.COLOURS) {
                    this.ink(click, book, id, field, value, again);
                    return;
                }
                if (field.choices() == PrivatWindow.GLASS) {
                    this.glass(click, book, id, field, value, again);
                    return;
                }
                List<String> all = field.kind() == Kind.CURRENCY ? field.options().isEmpty() ? this.currencies() : this.plugin.service().currencyManager().all().stream().map(com.igrobar.ibeconomy.currency.Currency::id).toList() : field.choices().contains("#menus") ? new ArrayList<>(this.plugin.extras().customMenus().names()) : field.options();
                String now = value == null ? "" : String.valueOf(value);
                if (now.isBlank() && !field.options().isEmpty() && (field.kind() == Kind.CURRENCY || field.key().equals("source") || field.key().equals("delivery"))) {
                    now = field.options().get(0);
                }
                if (all.size() > 6) {
                    List<PlacedEditor.Option> options = new ArrayList<>();
                    for (String one : all) {
                        String key = field.label() + "-" + one;
                        options.add(new PlacedEditor.Option(one, NewbiePath.icon(one), Text.color("&e") + this.shown(player, field, one),
                                this.text(player, key + "-lore").equals(key + "-lore") ? List.of() : this.placed.lines(player, key + "-lore")));
                    }
                    this.placed.pick(player, label, options, now, 0, chosen -> this.put(player, book, id, field, chosen, again), again);
                } else {
                    int at = all.indexOf(now);
                    this.put(player, book, id, field, all.get(at < 0 ? 0 : (at + (click.right() ? all.size() - 1 : 1)) % all.size()), again);
                }
            }
            case KEY -> {
                String[] key = key(value);
                if (key == null) {
                    return;
                }
                if (click.shift()) {
                    this.key(player, book, id, key[0], key[0], Math.max(1, Math.min(64, Integer.parseInt(key[1]) + (click.right() ? -1 : 1))), again);
                } else {
                    this.placed.pick(player, label, this.keys(player), key[0], 0, chosen -> this.key(player, book, id, key[0], chosen, Integer.parseInt(key[1]), again), again);
                }
            }
            case ICON -> this.plugin.lang().send(player, "cd-icon-how");
            case ACTION -> {
                if (click.right()) {
                    this.put(player, book, id, field, "", again);
                } else {
                    // 1.5.8: «На эту карту» — первыми «само» и миры сервера / "To this map": "by itself" and the server's worlds come first
                    List<PlacedEditor.Option> first = field.key().equals("go") ? this.places(player) : List.of();
                    this.placed.actions(player, value == null ? "" : String.valueOf(value), first, chosen -> this.put(player, book, id, field, chosen, again), again);
                }
            }
            case PAY -> this.pay(player, book, id, field, 0, again);
            case ITEMS -> this.items(player, book, id, field, 0, again);
            case FLAGS -> this.flags(player, book, id, field, again);
            case EFFECTS -> this.effects(player, book, id, field, 0, again);
            case ITEM -> this.plugin.lang().send(player, "cd-item-how");
            case SPOTS -> this.spots(player, book, id, field, 0, again);
            case LIST -> this.rows(player, book, id, field, 0, again);
            case BUTTON -> {
                if (click.right()) {
                    this.rows(player, book, id, field, 0, again);
                } else {
                    List<PlacedEditor.Option> first = new ArrayList<>(this.extra(player));
                    first.add(1, new PlacedEditor.Option("#editor", Material.CRAFTING_TABLE, this.text(player, "cd-editor"), this.placed.lines(player, "cd-editor-lore")));
                    this.placed.actions(player, "", first, chosen -> {
                        if (!chosen.startsWith("#")) {
                            this.actionButton(player, book, id, field, value, chosen, again);
                        } else if (chosen.equals("#editor")) {
                            this.editorButton(player, book, id, field, value, again);
                        } else if (chosen.equals("#command")) {
                            this.editor.ask(player, "cd-ask-command", typed -> this.put(player, book, id, field, button(value, "[player] " + (typed.startsWith("/") ? typed.substring(1) : typed)), again));
                        } else {
                            this.put(player, book, id, field, button(value, ""), again);
                        }
                    }, again);
                }
            }
            case PRIZES -> this.editor.ask(player, "cd-ask-prizes", typed -> {
                List<Object> list = new ArrayList<>();
                for (String part : typed.equals("-") ? new String[0] : typed.split("[,;]\\s*|\\s+")) {
                    Object one = SettingsSearch.parse(0, part);
                    if (one == null) {
                        this.plugin.lang().send(player, "ed-search-bad", "%input%", part);
                        again.accept(player);
                        return;
                    }
                    list.add(one);
                }
                this.put(player, book, id, field, list, again);
            }, "%name%", label, "%value%", this.shown(player, field, value));
            default -> {
                // текст плагина — словами, а не меткой; отправили как был — метка остаётся / a plugin text as words, not as a tag; sent unchanged — the tag stays
                String raw = value == null ? "" : String.valueOf(value);
                String words = this.words(player, raw);
                this.placed.askText(player, "cd-ask-text", words, typed -> this.put(player, book, id, field, typed.equals("-") ? "" : typed.equals(words) ? raw : typed, again));
            }
        }
    }

    private static final java.util.regex.Pattern GIVE_KEY = java.util.regex.Pattern.compile("(?i)(givekey\\s+%player%\\s+)([A-Za-z0-9_-]+)(?:\\s+(\\d+))?");

    /** Кейс и сколько ключей из команды товара; null — товар не ключ. / The case and the amount of keys from the item's command; null — not a key. */
    static String[] key(Object commands) {
        for (Object one : commands instanceof List<?> list ? list : commands == null ? List.of() : List.of(commands)) {
            java.util.regex.Matcher matcher = GIVE_KEY.matcher(String.valueOf(one));
            if (matcher.find()) {
                return new String[] {matcher.group(2), matcher.group(3) == null ? "1" : matcher.group(3)};
            }
        }
        return null;
    }

    List<PlacedEditor.Option> keys(Player player) {
        List<PlacedEditor.Option> options = new ArrayList<>();
        for (String id : this.plugin.extras().cases().templateIds()) {
            options.add(new PlacedEditor.Option(id, Material.TRIPWIRE_HOOK, Text.color("&b") + this.plugin.extras().cases().keyName(id, player), List.of(Text.color("&8" + id))));
        }
        return options;
    }

    /** Другой кейс или число ключей: команда и название товара вместе. / Another case or amount of keys: the command and the name together. */
    private void key(Player player, Book book, String id, String from, String to, int amount, Consumer<Player> again) {
        ConfigurationSection one = this.yaml(book.file()).getConfigurationSection(path(book.base(), id));
        if (one != null) {
            List<String> commands = one.getStringList("commands").stream().map(line -> GIVE_KEY.matcher(line).replaceFirst("$1" + to + " " + amount)).toList();
            String name = one.getString("name", "").replace("{key:" + from + "}", "{key:" + to + "}").replaceFirst(" ?(?:&[0-9a-fk-or])?×\\d+$", "");
            Map<List<String>, Object> changes = single(this.full(book, id, "commands"), commands);
            changes.put(this.full(book, id, "name"), amount > 1 ? name + " &7×" + amount : name);
            this.write(player, book.file(), id + ": " + Text.strip(this.text(player, "cd-key")), "edit", changes);
        }
        again.accept(player);
    }

    /** 1.5.7: кнопка редактора: команда, право для админов, а у новой кнопки — ещё название и значок. / The editor button: the command, the admins' permission and, for a new button, the name and the icon. */
    private void editorButton(Player player, Book book, String id, Field field, Object value, Consumer<Player> again) {
        ConfigurationSection one = this.yaml(book.file()).getConfigurationSection(path(book.base(), id));
        Map<List<String>, Object> changes = new LinkedHashMap<>();
        Object line = button(value, "[player] ibe editor");
        if (one != null && one.get("actions") instanceof List<?>) {
            changes.put(this.full(book, id, "actions"), map(field.key().substring(8), line));
        } else {
            changes.put(this.full(book, id, field.key()), line);
        }
        if (one == null || one.getString("permission", "").isBlank()) {
            changes.put(this.full(book, id, "permission"), "ibeconomy.menu.admin");
        }
        if (one != null && this.justMade(player, one.getString("name", ""))) {
            changes.put(this.full(book, id, "name"), "{t:cd-editor}");
            changes.put(this.full(book, id, "material"), "CRAFTING_TABLE");
        }
        this.write(player, book.file(), id + ": " + Text.strip(this.text(player, field.label())), "edit", changes);
        again.accept(player);
    }

    private List<PlacedEditor.Option> places(Player player) {
        List<PlacedEditor.Option> all = new ArrayList<>(List.of(new PlacedEditor.Option("", Material.ENDER_PEARL, this.text(player, "cd-go-auto"), this.placed.lines(player, "cd-go-auto-lore"))));
        for (org.bukkit.World world : org.bukkit.Bukkit.getWorlds()) {
            all.add(new PlacedEditor.Option("world:" + world.getName(), world.getEnvironment() == org.bukkit.World.Environment.NETHER ? Material.NETHERRACK
                    : world.getEnvironment() == org.bukkit.World.Environment.THE_END ? Material.END_STONE : Material.GRASS_BLOCK, Text.color("&a") + world.getName(), this.placed.lines(player, "cd-go-world-lore")));
        }
        return all;
    }

    /** 1.5.8: цвет рамки или заливки: из списка, любой вещью из своего инвентаря, Shift+правый клик — убрать. / The colour of a frame or a fill: from the list, by any item of the own inventory, Shift+right click — remove. */
    private void glass(Menu.Click click, Book book, String id, Field field, Object value, Consumer<Player> again) {
        Player player = click.player();
        if (click.shift() && click.right()) {
            this.put(player, book, id, field, "", again);
            return;
        }
        List<PlacedEditor.Option> options = new ArrayList<>();
        for (String one : PrivatWindow.GLASS) {
            options.add(new PlacedEditor.Option(one, Menu.material(one, Material.BARRIER), one.isEmpty() ? this.text(player, "cd-glass-none") : Text.color("&e") + this.shown(player, field, one), List.of()));
        }
        options.add(new PlacedEditor.Option("#own", Material.CHEST, this.text(player, "cd-glass-own"), this.placed.lines(player, "cd-glass-own-lore")));
        this.placed.pick(player, Text.strip(this.text(player, field.label())), options, value == null ? "" : String.valueOf(value), 0, chosen -> {
            if (!chosen.equals("#own")) {
                this.put(player, book, id, field, chosen, again);
                return;
            }
            this.editor.ask(player, "cd-ask-glass", typed -> {
                Material material = Material.matchMaterial(typed.strip());
                if (material == null || !material.isItem() || material.isAir()) {
                    this.plugin.lang().send(player, "ed-search-bad", "%input%", typed);
                    again.accept(player);
                } else {
                    this.put(player, book, id, field, material.name(), again);
                }
            });
        }, item -> this.put(player, book, id, field, item.getType().name(), again), again);
    }

    /** RED_STAINED_GLASS_PANE → «Красный»; пусто — не цветное стекло. / → "Red"; empty — not a coloured pane. */
    private String colour(Player player, String glass) {
        String key = "cd-glass-" + glass.toLowerCase(java.util.Locale.ROOT).replace("_stained_glass_pane", "").replace('_', '-');
        String name = this.text(player, key);
        return name.equals(key) ? "" : Text.strip(name);
    }

    /** 1.6.0: выбор из 16 цветов или свой; на каждом цвете — само слово. / A choice of 16 colours or an own one; the word itself is shown in each colour. */
    void paint(Player player, String word, String now, Consumer<String> chosen, Consumer<Player> back) {
        List<PlacedEditor.Option> options = new ArrayList<>();
        PAINTS.forEach(code -> options.add(new PlacedEditor.Option(code, Stickers.dye(code), Text.color(code) + word, List.of(Text.color("&8") + code))));
        options.add(new PlacedEditor.Option("#own", Material.NAME_TAG, this.text(player, "cd-ink-own"), this.placed.lines(player, "cd-ink-own-lore")));
        this.placed.pick(player, Text.strip(this.text(player, "cd-paint")) + ": " + word, options, now, 0, one -> {
            if (one.equals("#own")) {
                this.askInk(player, chosen, back);
            } else {
                chosen.accept(one);
            }
        }, back);
    }

    private void askInk(Player player, Consumer<String> chosen, Consumer<Player> back) {
        this.editor.ask(player, "cd-ask-ink", typed -> {
            String code = typed.strip().replaceFirst("^(?=#)", "&");
            if (code.matches("(?i)(?:&#[0-9a-f]{6}|&[0-9a-f])(?:&[lo])*")) {
                chosen.accept(code);
            } else {
                this.plugin.lang().send(player, "ed-search-bad", "%input%", typed);
                back.accept(player);
            }
        });
    }

    /** 1.5.8: цвет заголовка: слова и переводы остаются прежними. / The title's colour: the words and the translations stay. */
    private void ink(Menu.Click click, Book book, String id, Field field, Object value, Consumer<Player> again) {
        Player player = click.player();
        if (click.shift() && click.right()) {
            this.put(player, book, id, field, "", again);
            return;
        }
        List<PlacedEditor.Option> options = new ArrayList<>(List.of(new PlacedEditor.Option("", Material.BARRIER, this.text(player, "cd-ink-none"), List.of())));
        PrivatWindow.INKS.forEach((code, glass) -> options.add(new PlacedEditor.Option(code, Menu.material(glass, Material.PAPER), Text.color(code) + this.colour(player, glass), List.of())));
        options.add(new PlacedEditor.Option("#own", Material.NAME_TAG, this.text(player, "cd-ink-own"), this.placed.lines(player, "cd-ink-own-lore")));
        this.placed.pick(player, Text.strip(this.text(player, field.label())), options, value == null ? "" : String.valueOf(value), 0, chosen -> {
            if (!chosen.equals("#own")) {
                this.put(player, book, id, field, chosen, again);
                return;
            }
            this.askInk(player, code -> this.put(player, book, id, field, code, again), again);
        }, again);
    }

    private static Field ink(String key) {
        return new Field(key, Kind.CHOICE, Material.NAME_TAG, 1, PrivatWindow.COLOURS);
    }

    /** Длинная надпись сама делится на строки, цвет в начале остаётся у каждой. / A long text splits into lines by itself, the colour at its start stays on each. */
    private List<String> split(String typed) {
        java.util.regex.Matcher start = java.util.regex.Pattern.compile("^((?:&#[0-9A-Fa-f]{6}|&[0-9A-Fa-fK-Ok-oRr])*)(.*)$").matcher(typed);
        if (typed.length() <= 45 || !start.matches() || start.group(2).matches(".*(?:&#?[0-9A-Fa-fK-Ok-oRr]|[{%<]).*")) {
            return List.of(typed);
        }
        String colour = start.group(1).isEmpty() ? "&7" : start.group(1);
        return this.editor.wrap(start.group(2)).stream().map(part -> colour + Text.strip(part)).toList();
    }

    private static Field pane(String key, String label, Material icon) {
        return new Field(key, Kind.LIST, icon, 1, List.of("#label:" + label));
    }

    private static final java.util.regex.Pattern ACTION_LINE = java.util.regex.Pattern.compile("(?i)\\[action]\\s*(\\S.*)");

    /** Действие плагина в строках клика; null — там другое. / The plugin action in the lines of a click; null — something else is there. */
    private static String actionIn(Object value) {
        for (Object line : value instanceof List<?> list ? list : value == null ? List.of() : List.of(value)) {
            java.util.regex.Matcher matcher = ACTION_LINE.matcher(String.valueOf(line).trim());
            if (matcher.matches()) {
                return matcher.group(1).trim();
            }
        }
        return null;
    }

    private static Object anyClick(ConfigurationSection one) {
        return one == null ? null : one.get("actions") instanceof List<?> list ? list : one.get("actions.any");
    }

    /**
     * 1.5.8: выбрано действие плагина: кнопка сразу получает его значок, название и описание, у каждого игрока на его языке.
     * Своё, что админ уже поставил руками, не меняется.
     * 1.5.8: a plugin action is chosen: the button takes its icon, name and description at once, for every player in his language.
     * What the admin has set by hand already is left as it is.
     */
    private void actionButton(Player player, Book book, String id, Field field, Object value, String action, Consumer<Player> again) {
        ConfigurationSection one = this.yaml(book.file()).getConfigurationSection(path(book.base(), id));
        Map<List<String>, Object> changes = new LinkedHashMap<>();
        Object line = button(value, "[action] " + action);
        if (one != null && one.get("actions") instanceof List<?>) {
            changes.put(this.full(book, id, "actions"), map(field.key().substring(8), line));
        } else {
            changes.put(this.full(book, id, field.key()), line);
        }
        if (one != null && field.key().equals("actions.any")) {
            this.look(player, book, id, one, actionIn(value), action, false, changes);
        }
        this.write(player, book.file(), id + ": " + Text.strip(this.text(player, field.label())), "edit", changes);
        again.accept(player);
    }

    /** Значок, название и описание от действия; all — заменить и своё. / The icon, the name and the description of an action; all — replace the own ones too. */
    private void look(Player player, Book book, String id, ConfigurationSection one, String before, String action, boolean all, Map<List<String>, Object> changes) {
        String name = one.getString("name", one.getString("display-name", "")).trim();
        // {t:…} — название от плагина: его кнопка меняет дело, меняется и вид / {t:…} — a name from the plugin: its button gets another job and another look
        boolean stock = name.contains("{t:");
        if (all || name.isBlank() || stock || name.contains("{action-name:") || this.justMade(player, name)) {
            changes.put(this.full(book, id, "name"), "&e{action-name:" + action + "}");
        }
        List<String> lore = CustomMenus.strings(one, "lore");
        if (all || lore.stream().allMatch(line -> line.isBlank() || line.contains("{t:") || line.contains("{action-about:") || line.contains("%ibeco_site%"))) {
            List<String> fresh = new ArrayList<>(List.of("&7%ibeco_site%", ""));
            // «Открывает это меню из папки menus» — подсказка админу, игрокам не нужна / that hint is for admins, players don't need it
            if (!Actions.base(action).equals("open") && !this.editor.aboutAction(player, action).isEmpty()) {
                fresh.addAll(List.of("{action-about:" + action + "}", ""));
            }
            fresh.add(List.of("world", "rtp", "spawn", "hub", "connect", "server").contains(Actions.base(action)) ? "{t:look-teleport}"
                    : List.of("sell", "kit").contains(Actions.base(action)) ? "{t:look-choose}" : "{t:look-open}");
            changes.put(this.full(book, id, "lore"), fresh);
        }
        String icon = one.getString("material", one.getString("icon", "")).trim();
        if (all || icon.isBlank() || stock || icon.equalsIgnoreCase("PAPER") || before != null && icon.equalsIgnoreCase(this.editor.actionIcon(before).name())) {
            changes.put(this.full(book, id, "material"), this.editor.actionIcon(action).name());
            if (!one.isSet("hide-attributes")) {
                changes.put(this.full(book, id, "hide-attributes"), true);
            }
        }
        if (one.isSet("feature") && !action.equals(before)) {
            changes.put(this.full(book, id, "feature"), null); // прятала бы кнопку вместе с прежней функцией / would hide the button with the former feature
        }
    }

    /** Первыми в выборе: своя команда и «ничего». / First in the picker: an own command and "nothing". */
    private List<PlacedEditor.Option> extra(Player player) {
        return List.of(new PlacedEditor.Option("#command", Material.COMMAND_BLOCK, this.text(player, "cd-own-command"), this.placed.lines(player, "cd-own-command-lore")),
                new PlacedEditor.Option("#none", Material.BARRIER, this.text(player, "cd-no-action"), this.placed.lines(player, "cd-no-action-lore")));
    }

    /** Действие кнопки меню: звук и всё прочее остаются. / A menu button's action: the sound and the rest stay. */
    static List<Object> button(Object value, String line) {
        List<Object> list = new ArrayList<>();
        int at = -1;
        for (Object one : value instanceof List<?> old ? old : value == null ? List.of("[sound] UI_BUTTON_CLICK") : List.of(value)) {
            if (String.valueOf(one).matches("(?i)\\[(sound|refresh)].*")) {
                list.add(one);
            } else if (String.valueOf(one).matches("(?i)\\[(action|open|player|command|console|connect)].*") && at < 0) {
                at = list.size();
            } else if (!String.valueOf(one).matches("(?i)\\[(action|open|player|command|console|connect|close)].*")) {
                list.add(one);
            }
        }
        if (!line.isEmpty()) {
            list.add(at < 0 ? list.size() : Math.min(at, list.size()), line);
            String action = Actions.base(line.substring(line.indexOf(']') + 1));
            if (line.startsWith("[player]") || List.of("world", "rtp", "spawn", "hub", "connect", "server", "kit").contains(action)) {
                list.add("[close]"); // телепорт и команды — меню закрывается / a teleport and commands close the menu
            }
        }
        return list;
    }

    /** Значение кнопки сейчас. / The button's value now. */
    private Object value(Book book, String id, Field field) {
        ConfigurationSection one = section(this.yaml(book.file()), this.full(book, id));
        return one == null ? null : one.get(field.key());
    }

    /**
     * 1.6.0: вещи: клик по вещи в своём инвентаре добавляет её целиком, с чарами и названием. С шансом — если у кнопки есть вариант chance.
     * 1.6.0: items: a click on an item of the own inventory adds it whole, with enchantments and the name. With a chance — when the button has the option chance.
     */
    private void items(Player player, Book book, String id, Field field, int page, Consumer<Player> back) {
        List<Object> list = new ArrayList<>(this.value(book, id, field) instanceof List<?> old ? old : List.of());
        boolean chance = field.options().contains("chance");
        boolean maps = field.options().contains("maps");
        int at = Editor.page(page, list.size());
        Consumer<Player> again = who -> this.items(who, book, id, field, at, back);
        Menu menu = this.editor.list(player, Text.strip(this.text(player, field.label())), at, Editor.pages(list.size()), next -> this.items(player, book, id, field, next, back), back);
        this.placed.undoButton(player, menu, 5, again);
        menu.set(4, this.placed.item(player, Material.BOOK, chance ? "cd-items-help-chance" : "cd-items-help"), null);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < list.size(); i++) {
            int index = at * Auction.INNER.length + i;
            Loot loot = Loot.read(list.get(index));
            ItemStack icon = loot.item() == null ? new ItemStack(Material.BARRIER) : loot.item().clone();
            org.bukkit.inventory.meta.ItemMeta meta = icon.getItemMeta();
            if (meta != null) {
                List<String> lore = meta.hasLore() && meta.getLore() != null ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
                lore.add("");
                if (chance) {
                    lore.add(this.text(player, "cd-items-chance", "%chance%", SettingsSearch.show(neat(loot.chance()))));
                }
                lore.addAll(this.placed.lines(player, chance ? "cd-items-click-chance" : "cd-items-click"));
                if (loot.item() == null) {
                    meta.setDisplayName(Text.color("&c") + list.get(index));
                }
                meta.setLore(lore);
                icon.setItemMeta(meta);
            }
            menu.set(Auction.INNER[i], icon, click -> {
                if (click.shift() && click.right() || loot.item() == null) {
                    list.remove(index);
                } else if (click.shift()) {
                    this.editor.ask(click.player(), chance ? "cd-ask-chance" : "cd-ask-number", typed -> {
                        String[] parts = typed.replace("%", "").replace(',', '.').trim().split("\\s+");
                        if (parts[0].matches("\\d{1,4}") && (parts.length < 2 || parts[1].matches("\\d{1,3}(\\.\\d+)?"))) {
                            double odds = parts.length < 2 ? loot.chance() : Math.max(0, Math.min(100, Double.parseDouble(parts[1])));
                            list.set(index, loot.with(Integer.parseInt(parts[0]), odds).text(chance, maps));
                            this.put(player, book, id, field, maps ? new Block(list) : list, again);
                        } else {
                            this.plugin.lang().send(player, "ed-search-bad", "%input%", typed);
                            again.accept(player);
                        }
                    }, "%name%", Auction.itemName(loot.item()), "%value%", String.valueOf(loot.item().getAmount()));
                    return;
                } else {
                    list.set(index, loot.with(loot.item().getAmount() + (click.right() ? -1 : 1), loot.chance()).text(chance, maps));
                }
                this.put(click.player(), book, id, field, maps ? new Block(list) : list, again);
            });
        }
        menu.onInventory(item -> {
            list.add(new Loot(DupeWatch.clean(item.clone()), 100).text(chance, maps));
            this.put(player, book, id, field, maps ? new Block(list) : list, again);
        });
        menu.open(player);
    }

    private String flag(Player player, Field field, String value) {
        String key = field.label() + "-" + value.toLowerCase(Locale.ROOT);
        String text = this.text(player, key);
        return text.equals(key) ? value : Text.strip(text);
    }

    /** 1.6.0: несколько вариантов из готового списка, клик включает и выключает. / Several options of a ready list, a click switches one. */
    private void flags(Player player, Book book, String id, Field field, Consumer<Player> back) {
        List<Object> now = new ArrayList<>(this.value(book, id, field) instanceof List<?> old ? old : List.of());
        Menu menu = this.editor.list(player, Text.strip(this.text(player, field.label())), 0, 1, next -> {
        }, back);
        this.placed.undoButton(player, menu, 5, who -> this.flags(who, book, id, field, back));
        int slot = 0;
        for (String one : field.options()) {
            boolean on = now.stream().anyMatch(value -> one.equalsIgnoreCase(String.valueOf(value)));
            ItemStack icon = Menu.item(on ? Material.LIME_DYE : Material.GRAY_DYE, Text.color(on ? "&a✔ " : "&7") + this.flag(player, field, one), this.placed.lines(player, "ed-click-toggle"));
            menu.set(Auction.INNER[slot++], on ? Menu.glow(icon) : icon, click -> {
                List<Object> next = new ArrayList<>(now);
                if (on) {
                    next.removeIf(value -> one.equalsIgnoreCase(String.valueOf(value)));
                } else {
                    next.add(one);
                }
                this.put(click.player(), book, id, field, next, who -> this.flags(who, book, id, field, back));
            });
        }
        menu.open(player);
    }

    static final List<String> EFFECTS = List.of("speed", "haste", "strength", "resistance", "regeneration", "absorption", "saturation", "night_vision", "jump_boost", "fire_resistance", "water_breathing",
            "dolphins_grace", "slow_falling", "luck", "invisibility");

    private String effect(Player player, String name) {
        String key = "effect-" + name.toLowerCase(Locale.ROOT);
        String text = this.text(player, key);
        return text.equals(key) ? name : Text.strip(text);
    }

    /** 1.6.0: эффекты «speed;1;480» кликами: уровень, время, выбор из списка. / Effects "speed;1;480" by clicks: the level, the time, a picker. */
    private void effects(Player player, Book book, String id, Field field, int page, Consumer<Player> back) {
        List<Object> list = new ArrayList<>(this.value(book, id, field) instanceof List<?> old ? old : List.of());
        int at = Editor.page(page, list.size());
        Consumer<Player> again = who -> this.effects(who, book, id, field, at, back);
        Menu menu = this.editor.list(player, Text.strip(this.text(player, field.label())), at, Editor.pages(list.size()), next -> this.effects(player, book, id, field, next, back), back);
        this.placed.undoButton(player, menu, 5, again);
        menu.set(4, this.placed.item(player, Material.LIME_DYE, "cd-effect-new"), click -> {
            List<PlacedEditor.Option> options = EFFECTS.stream().map(one -> new PlacedEditor.Option(one, Material.POTION, Text.color("&e") + this.effect(player, one), List.<String>of())).toList();
            this.placed.pick(click.player(), Text.strip(this.text(player, "cd-effect-new")), options, "", 0, chosen -> {
                list.add(chosen + ";1;60");
                this.put(player, book, id, field, list, again);
            }, again);
        });
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < list.size(); i++) {
            int index = at * Auction.INNER.length + i;
            String[] parts = String.valueOf(list.get(index)).split("[;:]");
            int level = parts.length > 1 ? (int) Math.max(1, number(parts[1])) : 1;
            int seconds = parts.length > 2 ? (int) Math.max(1, number(parts[2])) : 60;
            menu.set(Auction.INNER[i], Menu.item(Material.POTION, Text.color("&e") + this.effect(player, parts[0].trim()) + " " + Smith.roman(level), this.placed.lines(player, "cd-effect-lore", "%seconds%", String.valueOf(seconds))), click -> {
                if (click.shift() && click.right()) {
                    list.remove(index);
                } else if (click.shift()) {
                    this.editor.ask(click.player(), "cd-ask-number", typed -> {
                        if (number(typed) >= 1) {
                            list.set(index, parts[0].trim() + ";" + level + ";" + (int) number(typed));
                        }
                        this.put(player, book, id, field, list, again);
                    }, "%name%", this.effect(player, parts[0].trim()), "%value%", String.valueOf(seconds));
                    return;
                } else {
                    list.set(index, parts[0].trim() + ";" + Math.max(1, Math.min(10, level + (click.right() ? -1 : 1))) + ";" + seconds);
                }
                this.put(click.player(), book, id, field, list, again);
            });
        }
        menu.open(player);
    }

    /** 1.6.0: места на карте: «здесь» добавляет, клик телепортирует, Shift+правый клик убирает. / Places on a map: "here" adds, a click teleports, Shift+right click removes. */
    private void spots(Player player, Book book, String id, Field field, int page, Consumer<Player> back) {
        List<Object> list = new ArrayList<>(this.value(book, id, field) instanceof List<?> old ? old : List.of());
        int at = Editor.page(page, list.size());
        Consumer<Player> again = who -> this.spots(who, book, id, field, at, back);
        Menu menu = this.editor.list(player, Text.strip(this.text(player, field.label())), at, Editor.pages(list.size()), next -> this.spots(player, book, id, field, next, back), back);
        this.placed.undoButton(player, menu, 5, again);
        menu.set(4, this.placed.item(player, Material.LIME_DYE, "cd-spot-new"), click -> {
            list.add(Spot.write(click.player().getLocation()));
            this.put(click.player(), book, id, field, list, again);
        });
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < list.size(); i++) {
            int index = at * Auction.INNER.length + i;
            String raw = String.valueOf(list.get(index));
            org.bukkit.Location place = Spot.read(raw);
            menu.set(Auction.INNER[i], this.placed.item(player, place == null ? Material.BARRIER : Material.ENDER_PEARL, "cd-spot", "%number%", String.valueOf(index + 1), "%where%", raw.replace(";", " ")), click -> {
                if (click.shift() && click.right()) {
                    list.remove(index);
                    this.put(click.player(), book, id, field, list, again);
                } else if (place != null) {
                    click.player().closeInventory();
                    this.plugin.tasks().player(click.player(), () -> Spot.teleport(click.player(), place));
                }
            });
        }
        menu.open(player);
    }

    interface ArenaPick {
        void open(Player player, String label, List<String> now, Consumer<List<String>> save, Consumer<Player> back);
    }

    ArenaPick bossArenas;

    /** Кнопка «В каком мире» → подсказка в её окне. / The button "In which world" → the hint in its window. */
    private static final Map<String, String> WORLDS = Map.of("cd-event-worlds", "ed-worlds-help", "cd-contest-worlds", "ed-worlds-contest", "cd-courier-worlds", "ed-worlds-courier");

    /** Строки по одной: переписать, поднять, убрать, добавить. / Lines one by one: rewrite, raise, remove, add. */
    private void rows(Player player, Book book, String id, Field field, int page, Consumer<Player> back) {
        Object value = this.value(book, id, field);
        List<Object> list = new ArrayList<>(value instanceof List<?> old ? old : value == null || String.valueOf(value).isBlank() ? List.of() : List.of(value));
        if (field.key().equals("maps") || field.key().equals("worlds") || field.key().endsWith("-maps")) {
            // карты — кликом / maps — by a click
            List<String> now = list.stream().map(String::valueOf).toList();
            if (WORLDS.containsKey(field.label())) { // 1.6.0: настоящие миры отмеченных карт, а не те же карты / the real worlds of the marked maps, not the same maps
                List<String> marked = this.value(book, id, MoreBooks.workMaps()) instanceof List<?> maps ? maps.stream().map(String::valueOf).toList() : List.of();
                this.placed.worlds(player, Text.strip(this.text(player, field.label())), now, marked, WORLDS.get(field.label()), page, (who, next) -> this.put(who, book, id, field, new ArrayList<>(next), again -> this.rows(again, book, id, field, page, back)), back);
                return;
            }
            this.placed.maps(player, Text.strip(this.text(player, field.label())), now, this.placed.lines(player, field.label().equals("cd-menu-maps") ? "ed-maps-menu" : field.label().equals("cd-work-maps") ? "ed-maps-none" : field.key().equals("worlds") ? "ed-maps-worlds" : field.key().equals("maps") ? "ed-maps-only" : "ed-maps-not"), true, map -> false, page,
                    (who, next) -> this.put(who, book, id, field, new ArrayList<>(next), again -> this.rows(again, book, id, field, page, back)), back);
            return;
        }
        if (field.label().equals("cd-boss-arenas") || field.label().equals("cd-death-arenas")) { // 1.6.0: арены босса — кликом / the boss's arenas — by a click
            this.bossArenas.open(player, field.label(), list.stream().map(String::valueOf).toList(), next -> this.put(player, book, id, field, new ArrayList<>(next), who -> this.rows(who, book, id, field, page, back)), back);
            return;
        }
        int at = Editor.page(page, list.size() + 1);
        String label = Text.strip(this.text(player, field.label()));
        Consumer<Player> again = who -> this.rows(who, book, id, field, at, back);
        Menu menu = this.editor.list(player, label, at, Editor.pages(list.size() + 1), next -> this.rows(player, book, id, field, next, back), back);
        this.placed.undoButton(player, menu, 5, again);
        boolean commands = field.key().endsWith("commands");
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i <= list.size(); i++) {
            int index = at * Auction.INNER.length + i;
            if (index == list.size()) {
                menu.set(Auction.INNER[i], this.placed.item(player, Material.LIME_DYE, "cd-line-new"), click -> this.editor.ask(click.player(), field.key().equals("maps") || field.key().endsWith("-maps") ? "cd-ask-map" : "cd-ask-line", typed -> {
                    list.addAll(field.label().startsWith("cd-pane-") && !typed.equals("-") ? this.split(typed) : List.of(commands && typed.startsWith("/") ? typed.substring(1) : typed.equals("-") ? "" : typed));
                    this.put(player, book, id, field, list, again);
                }, "%name%", label));
                break;
            }
            String line = String.valueOf(list.get(index));
            String look = Text.color(this.tags(player, line));
            // один текст плагина бывает из нескольких строк: первая — в названии, остальные под ним / one text of the plugin may be several lines: the first is the name, the rest go below
            String[] parts = look.split("\n");
            List<String> below = new ArrayList<>(List.of(parts).subList(Math.min(1, parts.length), parts.length));
            if (!this.ours(player, line).isEmpty()) {
                below.add(this.ours(player, line).trim());
            }
            below.addAll(this.placed.lines(player, "cd-line-lore"));
            menu.set(Auction.INNER[i], Menu.item(Material.PAPER, Text.color("&8" + (index + 1) + ". &f") + (look.isBlank() ? this.text(player, "cd-line-blank") : parts[0]), below), click -> {
                if (click.shift() && click.right()) {
                    list.remove(index);
                } else if (click.shift()) {
                    if (index == 0) {
                        return;
                    }
                    java.util.Collections.swap(list, index, index - 1);
                } else {
                    String words = this.words(player, line);
                    this.placed.askText(click.player(), "cd-ask-text", words, typed -> {
                        if (!words.equals(line) && typed.length() > 45 && !typed.equals(words)) {
                            // описание плагина переписали своими словами: длинное — по строкам / the plugin's description in own words: a long one goes in lines
                            list.remove(index);
                            list.addAll(index, this.editor.wrap(Text.strip(Text.color(typed))).stream().map(part -> part.replace("\u00a7f", "&7")).toList());
                        } else if (field.label().startsWith("cd-pane-") && !typed.equals("-")) {
                            list.remove(index);
                            list.addAll(index, this.split(typed));
                        } else if (words.equals(line) || !typed.equals(words)) {
                            list.set(index, commands && typed.startsWith("/") ? typed.substring(1) : typed.equals("-") ? "" : typed);
                        }
                        this.put(player, book, id, field, list, again);
                    });
                    return;
                }
                this.put(click.player(), book, id, field, list, again);
            });
        }
        menu.open(player);
    }

    private List<String> currencies() {
        List<String> all = new ArrayList<>(List.of(""));
        this.plugin.service().currencyManager().all().forEach(currency -> {
            if (!currency.primary()) {
                all.add(currency.id());
            }
        });
        return all;
    }

    // ------------------------------------------------------------------ pay table

    /** Ключ с точкой («group.vip») — одно слово, а не путь. / A key with a dot ("group.vip") is one word, not a path. */
    private static List<String> one(List<String> root, String key) {
        List<String> all = new ArrayList<>(root);
        all.add(key);
        return all;
    }

    /** Таблица цен профессии: что и сколько платят за штуку. / A job's pay table: what and how much for one. */
    private void pay(Player player, Book book, String id, Field field, int page, Consumer<Player> back) {
        ConfigurationSection table = section(this.yaml(book.file()), this.full(book, id, field.key()));
        List<String> keys = table == null ? List.of() : new ArrayList<>(table.getKeys(true).stream().filter(key -> !(table.get(key) instanceof ConfigurationSection)).toList());
        String prefix = id == null ? "" : id + ": ";
        boolean lower = field.options().contains("lower");
        List<String> root = this.full(book, id, field.key());
        int at = Editor.page(page, keys.size());
        Consumer<Player> again = who -> this.pay(who, book, id, field, at, back);
        Menu menu = this.editor.list(player, this.text(player, field.label()), at, Editor.pages(keys.size()), next -> this.pay(player, book, id, field, next, back), back);
        this.placed.undoButton(player, menu, 5, again);
        menu.set(4, this.placed.item(player, Material.LIME_DYE, "cd-pay-new"), click -> this.editor.ask(click.player(), lower ? "cd-ask-pay-lower" : "cd-ask-pay", typed -> {
            String[] parts = typed.strip().split("\\s+");
            Object price = parts.length < 2 ? null : SettingsSearch.parse(0, parts[1]);
            if (price == null || !parts[0].matches("[A-Za-z0-9_*:.-]+")) {
                this.plugin.lang().send(player, "cd-pay-bad");
            } else {
                this.write(player, book.file(), prefix + parts[0], "edit", single(one(root, lower ? parts[0].toLowerCase(Locale.ROOT) : parts[0].toUpperCase(Locale.ROOT)), price));
            }
            again.accept(player);
        }));
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < keys.size(); i++) {
            String key = keys.get(at * Auction.INNER.length + i);
            double price = number(table.get(key));
            Material icon = lower ? Material.ENCHANTED_BOOK : Material.matchMaterial(key);
            if (icon == null || !icon.isItem()) {
                icon = Material.matchMaterial(key + "_SPAWN_EGG");
            }
            double step = lower && price < 100 ? 1 : price >= 100 ? 10 : price >= 10 ? 1 : price >= 1 ? 0.5 : 0.05;
            menu.set(Auction.INNER[i], Menu.item(icon == null || !icon.isItem() ? Material.PAPER : icon, Text.color("&f") + key, this.placed.lines(player, "cd-pay-lore", "%value%", SettingsSearch.show(neat(price)), "%step%", SettingsSearch.show(neat(step)))), click -> {
                if (click.shift() && click.right()) {
                    this.write(click.player(), book.file(), prefix + key, "delete", single(one(root, key), null));
                    again.accept(click.player());
                } else if (click.shift()) {
                    this.editor.ask(click.player(), "cd-ask-number", typed -> {
                        Object fresh = SettingsSearch.parse(0, typed);
                        if (fresh != null) {
                            this.write(player, book.file(), prefix + key, "edit", single(one(root, key), fresh));
                        }
                        again.accept(player);
                    }, "%name%", key, "%value%", SettingsSearch.show(neat(price)));
                } else {
                    this.write(click.player(), book.file(), prefix + key, "edit", single(one(root, key), neat(Math.max(0, price + (click.right() ? -step : step)))));
                    again.accept(click.player());
                }
            });
        }
        menu.onInventory(item -> {
            if (!lower && !keys.contains(item.getType().name())) {
                String key = item.getType().name().endsWith("_SPAWN_EGG") && field.key().equals("kill") ? item.getType().name().replace("_SPAWN_EGG", "") : item.getType().name();
                this.write(player, book.file(), prefix + key, "edit", single(one(root, key), 1));
                again.accept(player);
            }
        });
        menu.open(player);
    }

    // ------------------------------------------------------------------ books

    static final List<String> EVENTS = List.of("sell-money", "sell-items", "mine", "kill", "chop", "auction-lot", "auction-sell", "auction-buy", "case-open", "casino-play", "daily", "helper", "job-join",
            "clan-join", "privat-place", "shop-buy", "kit", "menu", "bank", "pay", "order", "realty", "map-visit", "arena-kill", "duel-win", "airdrop", "contest", "boss", "courier");

    static List<Field> rewards() {
        return List.of(new Field("reward.money", Material.GOLD_INGOT, 50), new Field("reward.currency", Kind.CURRENCY, Material.EMERALD), new Field("reward.commands", Kind.LIST, Material.COMMAND_BLOCK));
    }

    static List<String> with(List<String> first, String more) {
        List<String> all = new ArrayList<>(first);
        all.add(more);
        return List.copyOf(all);
    }

    private static List<Field> with(List<Field> first, List<Field> more) {
        List<Field> all = new ArrayList<>(first);
        all.addAll(more);
        return List.copyOf(all);
    }

    static Map<String, Object> map(Object... pairs) {
        Map<String, Object> map = new LinkedHashMap<>();
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            map.put(String.valueOf(pairs[i]), pairs[i + 1]);
        }
        return map;
    }

    static Book quests() {
        return new Book("quests", "config.yml", List.of("quests", "pool"), Material.WRITABLE_BOOK, with(List.of(new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("icon", Kind.ICON, Material.ITEM_FRAME),
                new Field("period", Kind.CHOICE, Material.CLOCK, 1, List.of("daily", "weekly")), new Field("type", Kind.CHOICE, Material.COMPASS, 1, EVENTS), new Field("target", Material.TARGET, 5),
                new Field("filter", Kind.TEXT, Material.HOPPER), new Field("maps", Kind.LIST, Material.MAP)), with(rewards(), List.of(new Field("reward.xp", Material.EXPERIENCE_BOTTLE, 5)))),
                List.of(new Field("enabled", Kind.BOOL, Material.LEVER), new Field("daily-count", Material.SUNFLOWER, 1), new Field("weekly-count", Material.GOLD_BLOCK, 1), new Field("disabled-maps", Kind.LIST, Material.BARRIER)),
                List.of("quests"), map("period", "daily", "type", "mine", "target", 50, "name", "&f{new:quest}: {target}", "icon", "PAPER", "reward", map("money", 100, "xp", 10)), false, false);
    }

    static Book jobs() {
        List<Field> fields = new ArrayList<>(List.of(new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("description", Kind.TEXT, Material.PAPER), new Field("icon", Kind.ICON, Material.ITEM_FRAME)));
        Map<String, Material> icons = Map.of("break", Material.IRON_PICKAXE, "harvest", Material.WHEAT, "kill", Material.IRON_SWORD, "fish", Material.FISHING_ROD, "place", Material.BRICKS, "craft", Material.CRAFTING_TABLE, "enchant", Material.ENCHANTING_TABLE);
        Jobs.TYPES.forEach(type -> fields.add(new Field(type, Kind.PAY, icons.getOrDefault(type, Material.PAPER))));
        return new Book("jobs", "config.yml", List.of("jobs", "list"), Material.IRON_PICKAXE, List.copyOf(fields),
                List.of(new Field("enabled", Kind.BOOL, Material.LEVER), new Field("max-jobs", Material.CHEST, 1), new Field("max-level", Material.EXPERIENCE_BOTTLE, 5), new Field("level-bonus-percent", Material.GOLD_INGOT, 1),
                        new Field("rejoin-cooldown-minutes", Material.CLOCK, 5), new Field("xp-base", Material.LAPIS_LAZULI, 10), new Field("currency", Kind.CURRENCY, Material.EMERALD), new Field("disabled-maps", Kind.LIST, Material.BARRIER)),
                List.of("jobs"), map("name", "{new:job}", "description", "", "icon", "IRON_PICKAXE", "break", map("STONE", 0.1)), false, false);
    }

    /** 1.5.8: рамка, заливка и надписи окна «Привилегии». / The frame, the fill and the texts of the "Privileges" window. */
    static Book ranksWindow() {
        return new Book("rankwindow", "ranks.yml", List.of("window"), Material.PAINTING, List.of(),
                List.of(new Field("window.title", Kind.TEXT, Material.NAME_TAG), ink("window.title-color"), new Field("window.frame", Kind.CHOICE, Material.GRAY_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("window.frame-lore", "cd-pane-frame", Material.OAK_SIGN),
                        new Field("window.fill", Kind.CHOICE, Material.BLACK_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("window.fill-lore", "cd-pane-fill", Material.OAK_SIGN)), List.of(), map(), false, false);
    }

    static Book ranks() {
        return new Book("ranks", "ranks.yml", List.of("ranks"), Material.NAME_TAG, List.of(new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("color", Kind.TEXT, Material.CYAN_DYE), new Field("icon", Kind.ICON, Material.ITEM_FRAME),
                new Field("group", Kind.TEXT, Material.PLAYER_HEAD), new Field("price", Material.GOLD_INGOT, 50), new Field("currency", Kind.CURRENCY, Material.EMERALD), new Field("days", Material.CLOCK, 5),
                new Field("salary", Material.GOLD_NUGGET, 50), new Field("privates", Material.DIAMOND_BLOCK, 1), new Field("lots", Material.ANVIL, 1), new Field("homes", Material.RED_BED, 1), new Field("jobs", Material.IRON_PICKAXE, 1),
                new Field("auction-tax", Material.PAPER, 0.5), new Field("smith-discount", Material.SMITHING_TABLE, 5), new Field("perks", Kind.LIST, Material.WRITABLE_BOOK), new Field("commands", Kind.LIST, Material.COMMAND_BLOCK)),
                List.of(new Field("salary.enabled", Kind.BOOL, Material.GOLD_NUGGET), new Field("salary.every-minutes", Material.CLOCK, 5), new Field("salary.afk-minutes", Material.RED_BED, 1),
                        new Field("salary.currency", Kind.CURRENCY, Material.EMERALD), new Field("trail.enabled", Kind.BOOL, Material.BLAZE_POWDER)),
                List.of(), map("group", "newrank", "name", "New", "color", "&a", "icon", "LIME_STAINED_GLASS", "perks", List.of(), "privates", 4, "lots", 7, "homes", 2, "salary", 100, "jobs", 1, "price", 300, "currency", "rubies", "days", 30,
                        "commands", List.of("lp user %player% parent addtemp newrank 30d")), false, false);
    }

    /** Предмет меню в руке (часы в слоте 9): у каждой карты свой. / The menu item in the hand (the clock in slot 9): every map has its own. */
    static Book menuItems() {
        return new Book("menuitem", "config.yml", List.of("menu-items", "items"), Material.CLOCK, List.of(new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("lore", Kind.LIST, Material.WRITABLE_BOOK), new Field("material", Kind.ICON, Material.ITEM_FRAME),
                new Field("slot", Kind.NUMBER, Material.HOPPER, 1, List.of("0", "35")), new Field("worlds", Kind.LIST, Material.MAP), new Field("open", Kind.CHOICE, Material.BOOK, 1, List.of("#menus"))),
                List.of(new Field("enabled", Kind.BOOL, Material.LEVER), new Field("held-slot", Kind.NUMBER, Material.STICK, 1, List.of("-1", "8")), new Field("protect", Kind.BOOL, Material.SHIELD), new Field("movable", Kind.BOOL, Material.PISTON),
                        new Field("hide-on-drop", Kind.BOOL, Material.HOPPER_MINECART), new Field("hidden-until", Kind.CHOICE, Material.CLOCK, 1, List.of("world-change", "join")), new Field("left-click", Kind.BOOL, Material.LEVER)),
                List.of("menu-items"), map("worlds", List.of("world"), "slot", 8, "material", "CLOCK", "name", "&e&l{new:menu}", "lore", List.of("{t:mi-click}"), "open", "hub"), false, false);
    }

    /** Кнопка меню из папки menus. / A button of a menu from the menus folder. */
    static Book menu(String file) {
        return new Book("menu", file, List.of("items"), Material.PAPER, List.of(new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("lore", Kind.LIST, Material.WRITABLE_BOOK), new Field("material", Kind.ICON, Material.ITEM_FRAME),
                new Field("actions.any", Kind.BUTTON, Material.OAK_BUTTON), new Field("actions.left", Kind.BUTTON, Material.STONE_BUTTON).ifPresent(), new Field("actions.right", Kind.BUTTON, Material.STONE_BUTTON).ifPresent(),
                new Field("permission", Kind.TEXT, Material.TRIPWIRE_HOOK), new Field("amount", Kind.NUMBER, Material.SLIME_BALL, 1, List.of("1", "64")), new Field("glow", Kind.BOOL, Material.GLOWSTONE_DUST),
                new Field("priority", Kind.NUMBER, Material.LADDER, 1, List.of("0", "100"))),
                List.of(new Field("title", Kind.TEXT, Material.NAME_TAG), ink("title-color"), new Field("rows", Kind.NUMBER, Material.LADDER, 1, List.of("1", "6")), new Field("maps", Kind.LIST, Material.MAP, 1, List.of("#label:cd-menu-maps")), new Field("permission", Kind.TEXT, Material.TRIPWIRE_HOOK),
                        new Field("update-interval", Material.CLOCK, 1), new Field("frame", Kind.CHOICE, Material.GRAY_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("frame-lore", "cd-pane-frame", Material.OAK_SIGN), new Field("fill", Kind.CHOICE, Material.BLACK_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("fill-lore", "cd-pane-fill", Material.OAK_SIGN)),
                List.of(), map(), false, false);
    }

    /** Товары одного донат-магазина. / Items of one donation shop. */
    static Book shop(String shop, String currency, String delivery) {
        return new Book("shop", "shop.yml", List.of("shops", shop, "items"), Material.CHEST, List.of(new Field("commands", Kind.KEY, Material.TRIPWIRE_HOOK), new Field("price", Material.GOLD_INGOT, 10), new Field("currency", Kind.CURRENCY, Material.EMERALD, 1, List.of(currency)),
                new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("lore", Kind.LIST, Material.WRITABLE_BOOK), new Field("icon", Kind.ICON, Material.ITEM_FRAME), new Field("commands", Kind.LIST, Material.COMMAND_BLOCK),
                new Field("sale.percent", Kind.NUMBER, Material.RED_DYE, 5, List.of("0", "100")), new Field("sale.until", Kind.TEXT, Material.CLOCK), new Field("stock", Material.BARREL, 1), new Field("once", Kind.BOOL, Material.LEVER),
                new Field("permission", Kind.TEXT, Material.IRON_BARS, 1, List.of("#label:cd-buy-permission")), new Field("delivery", Kind.CHOICE, Material.CHEST_MINECART, 1, delivery.equalsIgnoreCase("now") ? List.of("now", "map") : List.of("map", "now"))),
                List.of(new Field("title", Kind.TEXT, Material.NAME_TAG), ink("title-color"), new Field("rows", Kind.NUMBER, Material.LADDER, 1, List.of("1", "6")), new Field("permission", Kind.TEXT, Material.IRON_BARS, 1, List.of("#label:cd-buy-permission")), new Field("delivery", Kind.CHOICE, Material.CHEST_MINECART, 1, List.of("map", "now")),
                        new Field("daily-deal.percent", Kind.NUMBER, Material.SUNFLOWER, 5, List.of("0", "100")), new Field("hide-locked", Kind.BOOL, Material.LEVER),
                        new Field("frame", Kind.CHOICE, Material.GRAY_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("frame-lore", "cd-pane-frame", Material.OAK_SIGN), new Field("fill", Kind.CHOICE, Material.BLACK_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("fill-lore", "cd-pane-fill", Material.OAK_SIGN)),
                List.of("shops", shop), map(), false, false);
    }

    /**
     * Блоки приватов карты и их цены. Сам блок здесь не меняется: стоящие приваты с прежним блоком перестали бы действовать.
     * Private blocks of a map and their prices. The block itself isn't changed here: standing privates with the former block would stop working.
     */
    static Book privates(String map, String currency, String source) {
        return new Book("privates", "config.yml", List.of("private-blocks", "maps", map, "types"), Material.DIAMOND_BLOCK, List.of(new Field("price", Material.GOLD_INGOT, 100), new Field("currency", Kind.CURRENCY, Material.EMERALD, 1, List.of(currency)),
                new Field("source", Kind.CHOICE, Material.CRAFTING_TABLE, 1, source.equalsIgnoreCase("item") ? List.of("item", "any") : List.of("any", "item")), new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("size", Kind.NUMBER, Material.MAP, 2, List.of("1", "301")),
                new Field("height", Material.LADDER, 1), new Field("durability", Kind.NUMBER, Material.SHIELD, 1, List.of("1", "100")), new Field("max-durability", Kind.NUMBER, Material.OBSIDIAN, 1, List.of("1", "100")),
                new Field("repair-price", Material.ANVIL, 100), new Field("upgrade-price", Material.SMITHING_TABLE, 1000)),
                List.of(new Field("enabled", Kind.BOOL, Material.LEVER, 1, List.of("#label:cd-map-privates", "on")), new Field("shop.enabled", Kind.BOOL, Material.EMERALD, 1, List.of("on")), new Field("shop.title", Kind.TEXT, Material.NAME_TAG), ink("shop.title-color"), new Field("shop.rows", Kind.NUMBER, Material.LADDER, 1, List.of("0", "6")),
                        new Field("shop.frame", Kind.CHOICE, Material.GRAY_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("shop.frame-lore", "cd-pane-frame", Material.OAK_SIGN), new Field("shop.fill", Kind.CHOICE, Material.BLACK_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("shop.fill-lore", "cd-pane-fill", Material.OAK_SIGN), new Field("shop.group", Kind.TEXT, Material.MAP), new Field("limit", Material.DIAMOND_BLOCK, 1), new Field("max-members", Material.PLAYER_HEAD, 1)),
                List.of("private-blocks", "maps", map), map(), false, false);
    }

    /** 1.5.7: вид окна, где в хабе выбирают карту. / The look of the window where a map is chosen in the hub. */
    static Book chooser() {
        return new Book("choose", "config.yml", List.of("private-blocks", "choose"), Material.PAINTING, List.of(),
                List.of(new Field("choose.title", Kind.TEXT, Material.NAME_TAG), ink("choose.title-color"), new Field("choose.frame", Kind.CHOICE, Material.GRAY_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("choose.frame-lore", "cd-pane-frame", Material.OAK_SIGN),
                        new Field("choose.fill", Kind.CHOICE, Material.BLACK_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("choose.fill-lore", "cd-pane-fill", Material.OAK_SIGN)), List.of("private-blocks"), map(), false, false);
    }

    /** 1.5.8: вид окна, где в хабе выбирают карту донат-магазина. / The look of the window where the donation shop's map is chosen in the hub. */
    static Book donationChooser() {
        return new Book("choose", "shop.yml", List.of("choose"), Material.PAINTING, List.of(),
                List.of(new Field("choose.title", Kind.TEXT, Material.NAME_TAG, 1, List.of("#label:cd-shop-maps-title")), ink("choose.title-color"),
                        new Field("choose.frame", Kind.CHOICE, Material.GRAY_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("choose.frame-lore", "cd-pane-frame", Material.OAK_SIGN),
                        new Field("choose.fill", Kind.CHOICE, Material.BLACK_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), pane("choose.fill-lore", "cd-pane-fill", Material.OAK_SIGN)), List.of(), map(), false, false);
    }

    /** Призы за топы: разделы известны заранее. / Prizes for the tops: the sections are known in advance. */
    static Book prizes() {
        return new Book("prizes", "config.yml", List.of("top-rewards"), Material.GOLD_BLOCK, List.of(new Field("enabled", Kind.BOOL, Material.LEVER), new Field("currency", Kind.CURRENCY, Material.EMERALD).ifPresent(), new Field("from-treasury", Kind.BOOL, Material.RAW_GOLD_BLOCK).ifPresent(),
                new Field("rewards", Kind.PRIZES, Material.GOLD_BLOCK).ifPresent(), new Field("kills", Kind.PRIZES, Material.NETHERITE_SWORD).ifPresent(), new Field("online", Kind.PRIZES, Material.RECOVERY_COMPASS).ifPresent(),
                new Field("commands", Kind.LIST, Material.COMMAND_BLOCK).ifPresent()),
                List.of(new Field("enabled", Kind.BOOL, Material.LEVER), new Field("currency", Kind.CURRENCY, Material.EMERALD), new Field("from-treasury", Kind.BOOL, Material.RAW_GOLD_BLOCK), new Field("broadcast", Kind.BOOL, Material.BELL),
                        new Field("discord", Kind.BOOL, Material.PAPER), new Field("activity.min-kills", Material.IRON_SWORD, 1), new Field("activity.min-minutes", Material.CLOCK, 5), new Field("skip-maps", Kind.LIST, Material.BARRIER)),
                List.of("top-rewards"), map("activity.day", Material.SUNFLOWER, "activity.week", Material.GOLD_INGOT, "activity.wipe", Material.NETHER_STAR, "periods.week", Material.GOLD_BLOCK, "periods.month", Material.DIAMOND_BLOCK), true, false);
    }

    /** 1.5.8: карты, между которыми переносят вещи. / The maps items are moved between. */
    static Book moves() {
        return new Book("moves", ItemTransfer.FILE, List.of("maps"), Material.NETHERRACK, List.of(new Field("price", Kind.NUMBER, Material.EMERALD, 5, List.of("#label:cd-move-own-price")), new Field("enabled", Kind.BOOL, Material.LEVER, 1, List.of("#label:cd-move-on", "on")),
                new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("icon", Kind.ICON, Material.ITEM_FRAME), new Field("opened", Kind.TEXT, Material.CLOCK)),
                List.of(new Field("price", Kind.NUMBER, Material.EMERALD, 5, List.of("#label:cd-move-price")), new Field("currency", Kind.CURRENCY, Material.AMETHYST_SHARD, 1, List.of()), new Field("per-day", Material.CLOCK, 1),
                        new Field("new-map-days", Material.OAK_SAPLING, 1), new Field("combat-seconds", Material.IRON_SWORD, 5), new Field("slots", Kind.NUMBER, Material.CHEST, 1, List.of("1", "45")), new Field("blocked", Kind.LIST, Material.BARRIER),
                        new Field("private-blocks", Kind.BOOL, Material.IRON_BLOCK), new Field("money.enabled", Kind.BOOL, Material.GOLD_INGOT, 1, List.of("on")), new Field("money.fee-percent", Kind.NUMBER, Material.PAPER, 1, List.of("0", "100")), new Field("money.max", Material.GOLD_BLOCK, 1000)),
                List.of(), map(), false, true);
    }

    static Book path(String path) {
        return new Book("path", "newbie-path.yml", List.of("paths", path, "steps"), Material.PAPER, with(List.of(new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("hint", Kind.TEXT, Material.WRITABLE_BOOK), new Field("icon", Kind.ICON, Material.ITEM_FRAME),
                new Field("type", Kind.CHOICE, Material.COMPASS, 1, EVENTS), new Field("target", Material.TARGET, 1), new Field("filter", Kind.TEXT, Material.HOPPER), new Field("open", Kind.ACTION, Material.OAK_BUTTON)), rewards()),
                List.of(new Field("finish.money", Material.GOLD_BLOCK, 100), new Field("finish.currency", Kind.CURRENCY, Material.EMERALD), new Field("finish.commands", Kind.LIST, Material.COMMAND_BLOCK), new Field("maps", Kind.LIST, Material.MAP),
                        new Field("name", Kind.TEXT, Material.NAME_TAG), new Field("icon", Kind.ICON, Material.ITEM_FRAME), new Field("go", Kind.ACTION, Material.ENDER_PEARL)),
                List.of("paths", path), map("type", "mine", "target", 10, "icon", "PAPER", "name", "&f{new:step}", "hint", "", "reward", map("money", 100)), false, true);
    }
}

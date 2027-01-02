package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.ConfigUpgrade;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.7: меню мышкой: меню показано так, как его видит игрок; клик по кнопке — её карточка, пустая клетка — новая кнопка, Shift+клик — перенести.
 * Правится сам файл из папки menus, комментарии остаются. Здесь же разделы заданий, работ, привилегий, призов и пути новичка.
 * 1.5.7: menus with the mouse: a menu is shown the way players see it; a click on a button — its card, an empty cell — a new button, Shift+click —
 * move it. The very file in the menus folder is edited, comments stay. Quests, jobs, privileges, prizes and the newbie path are here too.
 */
final class MenuEditor {
    static final String PERMISSION = "ibeconomy.menus.admin";
    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    static final String NEW_NAME = "&f{new:button}";
    final YamlCards cards;
    private final ShopEditor shops;
    /** Кнопка «в руке»: меню, id, слот. / The button being moved: menu, id, slot. */
    private final Map<UUID, String[]> moving = new ConcurrentHashMap<>();

    MenuEditor(IBEconomy plugin, Editor editor, PlacedEditor placed) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
        this.cards = new YamlCards(plugin, editor, placed);
        this.shops = new ShopEditor(plugin, editor, placed, this.cards);
        this.cards.shops = this.shops;
        this.cards.moves = new MoveEditor(plugin, editor, placed, this.cards);
    }

    private String text(Player player, String key, Object... values) {
        return this.placed.text(player, key, values);
    }

    // ------------------------------------------------------------------ list of menus

    /** Файлы меню: имя → путь от папки плагина. / Menu files: name → the path from the plugin folder. */
    private Map<String, String> files() {
        Map<String, String> map = new TreeMap<>();
        this.walk(new File(this.plugin.getDataFolder(), "menus"), "menus/", map);
        return map;
    }

    private void walk(File folder, String prefix, Map<String, String> map) {
        File[] files = folder.listFiles();
        for (File file : files == null ? new File[0] : files) {
            if (file.isDirectory()) {
                this.walk(file, prefix + file.getName() + "/", map);
            } else if (file.getName().toLowerCase(Locale.ROOT).endsWith(".yml") && !file.getName().startsWith("_")) {
                map.put(file.getName().substring(0, file.getName().length() - 4).toLowerCase(Locale.ROOT), prefix + file.getName());
            }
        }
    }

    /** 1.5.8: «Перенос вещей». / "Moving items". */
    YamlCards cards() {
        return this.cards;
    }

    void moves(Player player) {
        this.cards.moves.open(player);
    }

    void movesFrom(Player player) {
        this.cards.moves.here(player);
    }

    void menus(Player player, int page) {
        Map<String, String> files = this.files();
        List<String> names = new ArrayList<>(files.keySet());
        if (player.hasPermission(ShopEditor.PERMISSION)) {
            names.addAll(0, List.of("#ranks", "#donation", "#privates")); // магазины правятся там же, где меню / shops are edited where menus are
        }
        for (Object[] window : WindowLooks.ALL) {
            names.add("#win-" + window[0]); // 1.6.0: окна арены, дуэлей и событий / the arena, duel and event windows
        }
        int at = Editor.page(page, names.size());
        Consumer<Player> again = who -> this.menus(who, at);
        Menu menu = this.editor.list(player, this.text(player, "me-title"), at, Editor.pages(names.size()), next -> this.menus(player, next), this.editor::open);
        this.placed.undoButton(player, menu, 5, again);
        menu.set(4, this.placed.item(player, Material.LIME_DYE, "me-new"), click -> this.create(click.player(), at));
        menu.set(3, this.placed.item(player, Material.CLOCK, "me-item"), click -> this.cards.list(click.player(), YamlCards.menuItems(), 0, again));
        CustomMenus custom = this.plugin.extras().customMenus();
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < names.size(); i++) {
            String name = names.get(at * Auction.INNER.length + i);
            if (name.startsWith("#win-")) {
                Object[] window = java.util.Arrays.stream(WindowLooks.ALL).filter(one -> name.equals("#win-" + one[0])).findFirst().orElseThrow();
                YamlCards.Book book = WindowLooks.book((String) window[0], (Material) window[1]);
                menu.set(Auction.INNER[i], Menu.item((Material) window[1], Text.color("&e&l") + Text.strip(this.text(player, "cd-book-" + book.id())), this.placed.lines(player, "me-window-lore")), click -> this.cards.card(click.player(), book, null, again));
                continue;
            }
            if (name.startsWith("#")) {
                if (name.equals("#ranks")) {
                    menu.set(Auction.INNER[i], this.placed.item(player, Material.DIAMOND, "se-ranks"), click -> this.shops.ranks(click.player(), again));
                    continue;
                }
                boolean donation = name.equals("#donation");
                menu.set(Auction.INNER[i], this.placed.item(player, donation ? Material.TRIPWIRE_HOOK : Material.DIAMOND_BLOCK, donation ? "me-donation" : "me-privates"), click -> {
                    if (donation) {
                        this.shops.shops(click.player(), 0, again);
                    } else {
                        this.shops.privates(click.player(), again);
                    }
                });
                continue;
            }
            YamlConfiguration yaml = this.cards.yaml(files.get(name));
            List<String> maps = CustomMenus.strings(yaml, "maps");
            ConfigurationSection items = yaml.getConfigurationSection("items");
            List<String> lore = new ArrayList<>(this.placed.lines(player, "me-list-lore", "%file%", files.get(name), "%title%", Text.strip(custom.text(player, CustomMenus.str(yaml, "title", name))),
                    "%maps%", maps.isEmpty() ? this.text(player, "ed-all-maps") : String.join(", ", maps), "%count%", String.valueOf(items == null ? 0 : items.getKeys(false).size())));
            // удаляются только свои меню: без меню хаба, Анархии и Выживания плагину не обойтись / only own menus can be deleted: the plugin needs the hub, Anarchy and Survival ones
            boolean stock = CustomMenus.DEFAULTS.contains(name + ".yml");
            lore.addAll(this.placed.lines(player, stock ? "me-list-stock" : "me-list-delete"));
            menu.set(Auction.INNER[i], Menu.item(icon(name), Text.color("&e&l") + name, lore), click -> {
                if (click.shift() && click.right()) {
                    if (stock) {
                        this.plugin.lang().send(click.player(), "me-stock", "%name%", name);
                        return;
                    }
                    this.cards.whole(click.player(), files.get(name), name, "delete", null);
                    again.accept(click.player());
                } else if (click.right()) {
                    custom.open(click.player(), name, true, false);
                } else {
                    this.edit(click.player(), name, files.get(name), 0, false);
                }
            });
        }
        menu.open(player);
    }

    private void create(Player player, int page) {
        this.editor.ask(player, "cd-ask-name", typed -> {
            String id = YamlCards.slug(typed, "menu", this.files().keySet());
            if (!id.matches("[a-z0-9_-]{2,48}")) {
                this.plugin.lang().send(player, "cd-bad-id");
            } else if (this.files().containsKey(id)) {
                this.plugin.lang().send(player, "cd-taken", "%name%", id);
            } else {
                this.source(player, "", who -> this.menus(who, page), from -> {
                    String file = "menus/" + id + ".yml";
                    if (this.cards.whole(player, file, id, "create", from == null ? "# " + id + "\n# Открыть / open: /ibmenus open " + id + "  ·  кнопка, голограмма, житель / a button, a hologram, a villager: open:" + id
                            + "\n# Мышкой / with the mouse: /ibe editor. Все возможности / everything menus can do: menus/example.yml\ntitle: \"&8" + typed.strip().replace("\\", "").replace("\"", "") + "\"\nrows: 4\nmaps: []\nframe: GRAY_STAINED_GLASS_PANE\nitems: {}\n"
                            : this.copied(from, id, null))) {
                        this.edit(player, id, file, 0, false);
                    } else {
                        this.menus(player, page);
                    }
                });
                return;
            }
            this.menus(player, page);
        });
    }

    /** С какого меню копировать; except — его самого нет в списке, "" — новое меню, есть и «Пустое» (null). / Which menu to copy; except — not in the list itself, "" — a new menu, "Empty" (null) is there too. */
    private void source(Player player, String except, Consumer<Player> back, Consumer<String> chosen) {
        List<PlacedEditor.Option> options = new ArrayList<>();
        if (except.isEmpty()) {
            options.add(new PlacedEditor.Option("#empty", Material.PAPER, this.text(player, "me-source-empty"), this.placed.lines(player, "me-source-empty-lore")));
        }
        Map<String, String> files = this.files();
        CustomMenus custom = this.plugin.extras().customMenus();
        files.forEach((name, file) -> {
            if (!name.equalsIgnoreCase(except)) {
                YamlConfiguration yaml = this.cards.yaml(file);
                ConfigurationSection items = yaml.getConfigurationSection("items");
                options.add(new PlacedEditor.Option(name, icon(name), Text.color("&e&l") + name, this.placed.lines(player, "me-source-lore", "%title%", Text.strip(custom.text(player, CustomMenus.str(yaml, "title", name))),
                        "%count%", String.valueOf(items == null ? 0 : items.getKeys(false).size()))));
            }
        });
        this.placed.pick(player, this.text(player, except.isEmpty() ? "me-source-title" : "me-copy"), options, "", 0, value -> chosen.accept(value.equals("#empty") ? null : files.get(value)), back);
    }

    private static Material icon(String name) {
        return name.contains("anarchy") ? Material.NETHERITE_SWORD : name.contains("survival") ? Material.GRASS_BLOCK : name.contains("shop") || name.contains("trader") ? Material.EMERALD
                : name.equals("hub") ? Material.COMPASS : Material.CHEST;
    }

    /** Что у каждого меню своё и не копируется: карты, команда, предмет в руке. / What every menu keeps to itself: the maps, the command, the hand item. */
    private static final List<String> OWN = List.of("maps", "command", "open-command", "commands", "open-commands-names", "hand-item");

    /** Меню from целиком, но со своими картами и командой; own — прежний файл или null. / The whole menu from, but with its own maps and command; own — the former file or null. */
    private String copied(String from, String id, YamlConfiguration own) {
        try {
            String text = java.nio.file.Files.readString(new File(this.plugin.getDataFolder(), from).toPath(), java.nio.charset.StandardCharsets.UTF_8);
            YamlConfiguration source = this.cards.yaml(from);
            for (String key : source.getKeys(false)) {
                if (OWN.contains(key.toLowerCase(Locale.ROOT).replace('_', '-'))) {
                    String next = YamlCards.set(text, null, List.of(key));
                    text = next == null ? text : next;
                }
            }
            for (String key : own == null ? List.<String>of() : new ArrayList<>(own.getKeys(false))) {
                if (OWN.contains(key.toLowerCase(Locale.ROOT).replace('_', '-'))) {
                    String next = YamlCards.set(text, own.get(key), List.of(key));
                    text = next == null ? text : next;
                }
            }
            if (own == null) {
                String next = YamlCards.set(text, List.of(), List.of("maps"));
                text = next == null ? text : next;
            }
            return "# " + id + " — копия / a copy: " + from + "\n" + text;
        } catch (IOException exception) {
            return null;
        }
    }

    // ------------------------------------------------------------------ the menu as it is

    private static int size(YamlConfiguration yaml) {
        int size = CustomMenus.integer(yaml, "size", 0);
        int rows = CustomMenus.integer(yaml, "rows", 0);
        return Math.max(9, Math.min(54, ((size > 0 ? size : (rows > 0 ? rows : 3) * 9) + 8) / 9 * 9));
    }

    /** Меню из шести рядов не помещается с рядом кнопок: low — показать нижние пять. / A six-row menu doesn't fit with the row of buttons: low — show the lower five. */
    void edit(Player player, String name, String file, int page, boolean low) {
        YamlConfiguration yaml = this.cards.yaml(file);
        CustomMenus custom = this.plugin.extras().customMenus();
        int size = size(yaml);
        int rows = Math.min(5, size / 9);
        boolean tall = size == 54;
        int shift = tall && low ? 9 : 0;
        ConfigurationSection items = yaml.getConfigurationSection("items");
        int pages = Math.max(1, CustomMenus.integer(yaml, "pages", 1));
        Map<Integer, List<String>> bySlot = new LinkedHashMap<>();
        if (items != null) {
            for (String id : items.getKeys(false)) {
                ConfigurationSection item = items.getConfigurationSection(id);
                if (item == null) {
                    continue;
                }
                int own = CustomMenus.integer(item, "page", 1);
                pages = Math.max(pages, own);
                if (own > 0 && own - 1 != page) {
                    continue;
                }
                CustomMenus.slots(item, size).forEach(slot -> bySlot.computeIfAbsent(slot, key -> new ArrayList<>()).add(id));
            }
        }
        Consumer<Player> again = who -> this.edit(who, name, file, page, low);
        String[] held = this.moving.get(player.getUniqueId());
        boolean moves = held != null && held[0].equals(file);
        Menu menu = new Menu(rows + 1, Menu.fit(Text.strip(this.text(player, moves ? "me-moving" : "me-editing", "%name%", name)))).noSite().noHome();
        String frame = CustomMenus.str(yaml, "frame", "");
        String fill = CustomMenus.str(yaml, "fill", "");
        for (int cell = 0; cell < rows * 9; cell++) {
            int slot = cell + shift;
            List<String> here = bySlot.get(slot);
            if (here == null) {
                boolean edge = slot < 9 || slot >= size - 9 || slot % 9 == 0 || slot % 9 == 8;
                String glass = edge && !frame.isBlank() ? frame : fill;
                ItemStack pane = glass.isBlank() ? null : Menu.item(Menu.material(glass, Material.GRAY_STAINED_GLASS_PANE), this.text(player, "me-empty"), this.placed.lines(player, "me-empty-lore"));
                List<String> words = CustomMenus.strings(yaml, edge && !frame.isBlank() ? "frame-lore" : "fill-lore");
                if (pane != null && !words.isEmpty()) {
                    // надпись видна и здесь, под ней — что делает клик / the text is seen here too, below it — what a click does
                    pane = custom.pane(player, pane.getType(), words);
                    var meta = pane.getItemMeta();
                    List<String> lore = meta.hasLore() && meta.getLore() != null ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
                    lore.add(Text.color("&8――――――――――"));
                    lore.addAll(this.placed.lines(player, "me-empty-lore"));
                    meta.setLore(lore);
                    pane.setItemMeta(meta);
                }
                menu.set(cell, pane, click -> {
                    if (this.moving.get(click.player().getUniqueId()) != null) {
                        this.drop(click.player(), file, slot, size, again);
                    } else {
                        this.add(click.player(), file, slot, page, again);
                    }
                });
                continue;
            }
            here.sort(Comparator.comparingInt(id -> CustomMenus.integer(items.getConfigurationSection(id), "priority", 0)));
            String id = here.stream().filter(one -> custom.visible(player, items.getConfigurationSection(one))).findFirst().orElse(here.get(0));
            ConfigurationSection item = items.getConfigurationSection(id);
            ItemStack stack;
            try {
                stack = custom.build(player, item);
            } catch (RuntimeException broken) {
                stack = null;
            }
            if (stack == null || stack.getType() == Material.AIR) {
                stack = new ItemStack(Material.BARRIER);
            }
            stack = stack.clone();
            var meta = stack.getItemMeta();
            if (meta != null) {
                List<String> lore = meta.hasLore() && meta.getLore() != null ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
                lore.add(Text.color("&8――――――――――"));
                lore.add(Text.color("&8" + id + " · " + slot));
                if (!custom.visible(player, item)) {
                    lore.addAll(this.placed.lines(player, "me-hidden"));
                }
                if (here.size() > 1) {
                    lore.addAll(this.placed.lines(player, "me-several", "%count%", String.valueOf(here.size())));
                }
                lore.addAll(this.placed.lines(player, moves ? "me-click-swap" : "me-click"));
                meta.setLore(lore);
                if (!meta.hasDisplayName() || Text.strip(meta.getDisplayName()).isBlank()) {
                    meta.setDisplayName(Text.color("&f") + id);
                }
                stack.setItemMeta(meta);
            }
            boolean mine = moves && held[1].equals(id);
            menu.set(cell, mine ? Menu.glow(stack) : stack, click -> {
                Player who = click.player();
                if (this.moving.get(who.getUniqueId()) != null) {
                    this.drop(who, file, slot, size, again);
                } else if (click.shift() && click.right()) {
                    this.remove(who, file, id, slot, size);
                    again.accept(who);
                } else if (click.shift()) {
                    this.moving.put(who.getUniqueId(), new String[] {file, id, String.valueOf(slot)});
                    again.accept(who);
                } else if (here.size() > 1) {
                    this.several(who, file, slot, here, again);
                } else {
                    this.cards.card(who, YamlCards.menu(file), id, again);
                }
            });
        }
        int base = rows * 9;
        menu.set(base, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> {
            this.moving.remove(click.player().getUniqueId());
            this.menus(click.player(), 0);
        });
        menu.set(base + 1, moves ? this.placed.item(player, Material.BARRIER, "me-cancel-move") : this.placed.item(player, Material.WRITABLE_BOOK, "me-copy"), click -> {
            if (this.moving.remove(click.player().getUniqueId()) != null) {
                again.accept(click.player());
                return;
            }
            this.source(click.player(), name, again, from -> {
                String text = this.copied(from, name, this.cards.yaml(file));
                if (text != null) {
                    this.cards.whole(player, file, name, "edit", text);
                }
                this.edit(player, name, file, 0, false);
            });
        });
        if (tall) {
            menu.set(base + 2, this.placed.item(player, low ? Material.SPECTRAL_ARROW : Material.LADDER, low ? "me-upper" : "me-lower"), click -> this.edit(click.player(), name, file, page, !low));
        }
        menu.set(base + 3, this.placed.item(player, Material.BOOK, "me-help"), null);
        this.placed.undoButton(player, menu, base + 4, again);
        menu.set(base + 5, this.placed.item(player, Material.COMPARATOR, "me-settings"), click -> this.cards.card(click.player(), YamlCards.menu(file), null, again));
        menu.set(base + 6, this.placed.item(player, Material.ENDER_EYE, "me-look"), click -> custom.open(click.player(), name, true, false));
        if (page > 0) {
            menu.set(base + 7, Menu.item(Material.ARROW, this.text(player, "ah-prev"), List.of()), click -> this.edit(click.player(), name, file, page - 1, low));
        }
        if (page + 1 < pages) {
            menu.set(base + 8, Menu.item(Material.ARROW, this.text(player, "ah-next"), List.of()), click -> this.edit(click.player(), name, file, page + 1, low));
        }
        menu.open(player);
    }

    /** Несколько кнопок на одной клетке (для разных прав и карт). / Several buttons on one cell (for different permissions and maps). */
    private void several(Player player, String file, int slot, List<String> ids, Consumer<Player> back) {
        YamlConfiguration yaml = this.cards.yaml(file);
        CustomMenus custom = this.plugin.extras().customMenus();
        Menu menu = this.editor.list(player, this.text(player, "me-several-title", "%slot%", String.valueOf(slot)), 0, 1, next -> { }, back);
        for (int i = 0; i < ids.size() && i < Auction.INNER.length; i++) {
            String id = ids.get(i);
            ConfigurationSection item = yaml.getConfigurationSection(YamlCards.path(List.of("items"), id));
            if (item == null) {
                continue;
            }
            List<String> lore = new ArrayList<>();
            String permission = CustomMenus.str(item, "permission", "");
            if (!permission.isBlank()) {
                lore.add(Text.color("&7" + permission));
            }
            if (!custom.visible(player, item)) {
                lore.addAll(this.placed.lines(player, "me-hidden"));
            }
            lore.addAll(this.placed.lines(player, "ed-click-open"));
            menu.set(Auction.INNER[i], Menu.item(Menu.material(CustomMenus.str(item, "material", "PAPER"), Material.PAPER), Text.color("&f") + id + Text.color(" &8· ") + custom.text(player, CustomMenus.str(item, "name", "")), lore),
                    click -> this.cards.card(click.player(), YamlCards.menu(file), id, who -> this.several(who, file, slot, ids, back)));
        }
        menu.open(player);
    }

    private void add(Player player, String file, int slot, int page, Consumer<Player> back) {
        ConfigurationSection items = this.cards.yaml(file).getConfigurationSection("items");
        int number = 1;
        while (items != null && items.contains("button" + number)) {
            number++;
        }
        String id = "button" + number;
        Map<List<String>, Object> all = new LinkedHashMap<>();
        all.put(List.of("items", id, "slot"), slot);
        if (page > 0) {
            all.put(List.of("items", id, "page"), page + 1);
        }
        all.put(List.of("items", id, "material"), "PAPER");
        all.put(List.of("items", id, "name"), this.cards.local(player, NEW_NAME));
        all.put(List.of("items", id, "lore"), List.of());
        all.put(List.of("items", id, "actions", "any"), List.of("[sound] UI_BUTTON_CLICK"));
        if (this.cards.write(player, file, id, "create", all)) {
            this.cards.card(player, YamlCards.menu(file), id, back);
        }
    }

    /** Новые клетки кнопки: одна — slot, несколько — slots. / The button's new cells: one — slot, several — slots. */
    private static void place(Map<List<String>, Object> all, String id, List<Integer> slots) {
        boolean one = slots.size() == 1;
        all.put(List.of("items", id, one ? "slots" : "slot"), null);
        all.put(List.of("items", id, one ? "slot" : "slots"), one ? slots.get(0) : List.copyOf(slots));
    }

    private void drop(Player player, String file, int slot, int size, Consumer<Player> again) {
        String[] held = this.moving.remove(player.getUniqueId());
        ConfigurationSection items = this.cards.yaml(file).getConfigurationSection("items");
        ConfigurationSection item = items == null || !held[0].equals(file) ? null : items.getConfigurationSection(held[1]);
        int from = Integer.parseInt(held[2]);
        if (item != null && from != slot) {
            Map<List<String>, Object> all = new LinkedHashMap<>();
            for (String id : items.getKeys(false)) {
                // то, что стояло на новой клетке, встаёт на старую (кроме рамки) / what was on the new cell goes to the old one (except the frame)
                ConfigurationSection other = items.getConfigurationSection(id);
                List<Integer> slots = other == null ? List.of() : new ArrayList<>(CustomMenus.slots(other, size));
                if (id.equals(held[1])) {
                    slots.remove((Integer) from);
                    if (!slots.contains(slot)) {
                        slots.add(slot);
                    }
                    place(all, id, slots);
                } else if (slots.size() == 1 && slots.contains(slot) && CustomMenus.integer(other, "page", 1) == CustomMenus.integer(item, "page", 1)) {
                    place(all, id, List.of(from));
                }
            }
            this.cards.write(player, file, held[1], "move", all);
        }
        again.accept(player);
    }

    private void remove(Player player, String file, String id, int slot, int size) {
        ConfigurationSection item = this.cards.yaml(file).getConfigurationSection(YamlCards.path(List.of("items"), id));
        if (item == null) {
            return;
        }
        List<Integer> slots = new ArrayList<>(CustomMenus.slots(item, size));
        slots.remove((Integer) slot);
        Map<List<String>, Object> all = new LinkedHashMap<>();
        if (slots.isEmpty()) {
            all.put(List.of("items", id), null);
        } else {
            place(all, id, slots);
        }
        this.cards.write(player, file, id, "delete", all);
    }

    // ------------------------------------------------------------------ quests, jobs, privileges, prizes, the newbie path

    void rewards(Player player) {
        Menu menu = new Menu(4, this.text(player, "rw-title")).framed();
        Consumer<Player> again = this::rewards;
        menu.set(27, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.editor.open(click.player()));
        this.placed.undoButton(player, menu, 31, again);
        Map<Integer, YamlCards.Book> books = new LinkedHashMap<>();
        books.put(10, YamlCards.quests());
        books.put(11, YamlCards.jobs());
        books.put(13, YamlCards.ranks());
        books.put(15, YamlCards.prizes());
        books.forEach((slot, book) -> menu.set(slot, this.placed.item(player, book.id().equals("ranks") ? Material.GOLDEN_HELMET : book.icon(), "rw-" + book.id()), click -> this.cards.list(click.player(), book, 0, again)));
        menu.set(16, this.placed.item(player, Material.FILLED_MAP, "rw-path"), click -> this.paths(click.player()));
        menu.open(player);
    }

    private void paths(Player player) {
        String file = "newbie-path.yml";
        YamlConfiguration yaml = this.cards.yaml(file);
        boolean on = yaml.getBoolean("enabled", true);
        Menu menu = new Menu(4, this.text(player, "rw-path")).framed();
        Consumer<Player> again = this::paths;
        menu.set(27, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.rewards(click.player()));
        this.placed.undoButton(player, menu, 31, again);
        menu.set(4, Menu.item(on ? Material.LIME_DYE : Material.GRAY_DYE, this.text(player, "np-switch", "%value%", this.text(player, on ? "ed-on" : "ed-off")), this.placed.lines(player, "np-switch-lore")), click -> {
            this.cards.write(click.player(), file, Text.strip(this.text(click.player(), "rw-path")), "edit", YamlCards.single(List.of("enabled"), !on));
            again.accept(click.player());
        });
        boolean hint = yaml.getBoolean("hub-hint", true);
        menu.set(21, Menu.item(Material.OAK_SIGN, this.text(player, "np-hub", "%value%", this.text(player, hint ? "ed-on" : "ed-off")), this.placed.lines(player, "np-hub-lore")), click -> {
            this.cards.write(click.player(), file, "hub-hint", "edit", YamlCards.single(List.of("hub-hint"), !hint));
            again.accept(click.player());
        });
        int remind = yaml.getInt("remind-minutes", 10);
        menu.set(22, this.placed.item(player, Material.CLOCK, "np-remind", "%value%", String.valueOf(remind)), click -> {
            this.cards.write(click.player(), file, "remind-minutes", "edit", YamlCards.single(List.of("remind-minutes"), Math.max(0, Math.min(120, remind + (click.right() ? -5 : 5)))));
            again.accept(click.player());
        });
        menu.set(23, this.placed.item(player, Material.PLAYER_HEAD, "np-try"), click -> {
            click.player().closeInventory();
            click.player().performCommand(this.plugin.extras().newbiePath().commandName("path") + " start");
        });
        Consumer<String> path = typed -> {
            String id = typed.strip().toLowerCase(Locale.ROOT).replace(' ', '_');
            if (!id.matches("[a-z0-9_-]{2,48}")) {
                this.plugin.lang().send(player, "cd-bad-id");
            } else if (yaml.contains("paths." + id)) {
                this.plugin.lang().send(player, "cd-taken", "%name%", id);
            } else {
                Map<List<String>, Object> all = new LinkedHashMap<>();
                all.put(List.of("paths", id, "maps"), List.of(typed.strip()));
                all.put(List.of("paths", id, "name"), "&e" + typed.strip());
                all.put(List.of("paths", id, "icon"), "GRASS_BLOCK");
                all.put(List.of("paths", id, "finish", "money"), 1000);
                all.put(List.of("paths", id, "steps", "menu", "type"), "menu");
                all.put(List.of("paths", id, "steps", "menu", "name"), "{t:nwn-menu}");
                all.put(List.of("paths", id, "steps", "menu", "hint"), "{t:nwh-menu}");
                all.put(List.of("paths", id, "steps", "menu", "icon"), "CLOCK");
                all.put(List.of("paths", id, "steps", "menu", "reward", "money"), 100);
                this.cards.write(player, file, id, "create", all);
            }
            again.accept(player);
        };
        menu.set(24, this.placed.item(player, Material.LIME_DYE, "np-new"), click -> this.placed.maps(click.player(), Text.strip(this.text(player, "np-new")), List.of(), this.placed.lines(player, "np-new-help"), true, map -> yaml.contains("paths." + map.toLowerCase(Locale.ROOT)), 0,
                (who, chosen) -> path.accept(chosen.get(0)), again));
        ConfigurationSection paths = yaml.getConfigurationSection("paths");
        int slot = 10;
        for (String id : paths == null ? List.<String>of() : new ArrayList<>(paths.getKeys(false))) {
            ConfigurationSection one = paths.getConfigurationSection(id);
            ConfigurationSection steps = one == null ? null : one.getConfigurationSection("steps");
            if (one == null || slot > 16) {
                continue;
            }
            menu.set(slot++, Menu.item(Menu.material(one.getString("icon"), Material.MAP), this.plugin.extras().customMenus().text(player, one.getString("name", id)),
                    this.placed.lines(player, "np-path-lore", "%maps%", String.join(", ", one.getStringList("maps")), "%count%", String.valueOf(steps == null ? 0 : steps.getKeys(false).size()))), click -> {
                if (click.shift() && click.right()) {
                    this.cards.write(click.player(), file, id, "delete", YamlCards.single(List.of("paths", id), null));
                    again.accept(click.player());
                } else {
                    this.cards.list(click.player(), YamlCards.path(id), 0, again);
                }
            });
        }
        menu.open(player);
    }
}

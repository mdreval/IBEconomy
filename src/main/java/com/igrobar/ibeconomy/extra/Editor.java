package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.ConfigEdit;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * 1.5.0: редактор в игре (/ibe editor): цены /sell, товары торговцев, наборы, биржа, платные команды и включение функций —
 * мышкой, без yml. Файлы правятся построчно: комментарии и остальные значения остаются.
 * 1.5.0: the in-game editor (/ibe editor): /sell prices, trader goods, kits, the market, paid commands and switching features —
 * with the mouse, no yml. Files are edited line by line: comments and every other value stay.
 */
public final class Editor {
    private final IBEconomy plugin;
    private final CaseEditor cases;
    private final ContractEditor contracts;
    private final CollectionEditor collections;
    private final EditorUndo undo;
    private final PlacedEditor placed;
    private final MapCopy copy;
    private final SettingsSearch search;
    private final MenuEditor menus;

    Editor(IBEconomy plugin) {
        this.plugin = plugin;
        this.cases = new CaseEditor(plugin);
        this.contracts = new ContractEditor(plugin);
        this.collections = new CollectionEditor(plugin);
        this.undo = new EditorUndo(plugin);
        this.placed = new PlacedEditor(plugin, this);
        this.copy = new MapCopy(plugin, this, this.placed);
        this.search = new SettingsSearch(plugin, this, this.placed);
        this.menus = new MenuEditor(plugin, this, this.placed);
        this.more = new MoreEditor(plugin, this, this.placed, this.menus.cards());
    }

    /** 1.6.0: вторая страница. / The second page. */
    private final MoreEditor more;

    /** 1.6.0: список арен. / The list of arenas. */
    public void arenas(Player player) {
        this.more.arenas(player);
    }

    /** 1.6.0: новая арена на отмеченном месте. / A new arena in the marked place. */
    public void newArena(Player player, boolean duel) {
        this.more.arena(player, duel);
    }

    MoreEditor more() {
        return this.more;
    }

    EditorUndo undo() {
        return this.undo;
    }

    /** /ibe editor undo */
    public void undo(Player player) {
        this.undo.undo(player);
    }

    /** /ibe editor redo */
    public void redo(Player player) {
        this.undo.redo(player);
    }

    PlacedEditor placed() {
        return this.placed;
    }

    CaseEditor caseEditor() {
        return this.cases;
    }

    // ------------------------------------------------------------------ helpers

    String text(Player player, String key, Object... placeholders) {
        return this.plugin.lang().get(player, key, placeholders);
    }

    List<String> lines(Player player, String key, Object... placeholders) {
        return List.of(this.text(player, key, placeholders).split("\n"));
    }

    void ask(Player player, String key, Consumer<String> action, Object... placeholders) {
        player.closeInventory();
        this.plugin.extras().chatInput().ask(player, key, action, placeholders);
    }

    private File file(String name) {
        return this.plugin.file(name);
    }

    /** Записать настройку и сказать об этом. / Write a setting and report it. */
    boolean write(Player player, String name, String rendered, String... path) {
        try {
            ConfigEdit.set(this.file(name), rendered, path);
            this.plugin.getLogger().info("Editor: " + player.getName() + " set " + name + " " + String.join(".", path) + " = " + rendered);
            return true;
        } catch (IOException exception) {
            this.plugin.lang().send(player, "error", "%error%", name + ": " + exception.getMessage());
            return false;
        }
    }

    /** Меню-список с рамкой, страницами и кнопкой «Назад». / A framed list menu with pages and a "Back" button. */
    Menu list(Player player, String title, int page, int pages, IntConsumer open, Consumer<Player> back) {
        Menu menu = new Menu(6, title);
        this.plugin.extras().auction().frame(menu, Material.PURPLE_STAINED_GLASS_PANE);
        Paging.buttons(this.plugin, player, menu, page, pages, open);
        menu.set(45, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        return menu;
    }

    static int pages(int size) {
        return Math.max(1, (size + Auction.INNER.length - 1) / Auction.INNER.length);
    }

    static int page(int page, int size) {
        return Math.max(0, Math.min(page, pages(size) - 1));
    }

    // ------------------------------------------------------------------ main

    /** 1.5.6: /ibe editor mine | realty — кнопки в чате после двух углов. / The chat buttons after two corners. */
    public void openMine(Player player) {
        if (player.hasPermission(PlacedEditor.MINES)) {
            this.placed.newMine(player);
        } else {
            this.plugin.lang().send(player, "no-permission");
        }
    }

    /** 1.5.7: /ibe search <слово>. */
    public void search(Player player, String query) {
        if (query.isBlank()) {
            this.search.ask(player);
        } else {
            this.search.search(player, query);
        }
    }

    /** 1.5.7: /ibe editor resize — снова карточка того, чей размер меняют. / The card of the thing being resized again. */
    public void resume(Player player) {
        this.placed.resume(player);
    }

    public void openRealty(Player player) {
        if (player.hasPermission(RealtyEditor.PERMISSION) && this.plugin.extras().realty().enabled()) {
            this.placed.realty.create(player);
        } else {
            this.plugin.lang().send(player, "no-permission");
        }
    }

    /** 1.5.8: поставили жителя «Перенос вещей». / The villager "Moving items" has been placed. */
    void movesFrom(Player player) {
        this.menus.movesFrom(player);
    }

    public void open(Player player) {
        this.from.remove(player.getUniqueId());
        Menu menu = new Menu(6, this.text(player, "ed-title")).admin().framed();
        this.placed.leaveNear(player);
        this.placed.undoButton(player, menu, 4, this::open);
        menu.set(10, Menu.item(Material.HOPPER, this.text(player, "ed-prices"), this.lines(player, "ed-prices-lore")), click -> this.prices(click.player(), 0, "", null));
        menu.set(11, Menu.item(Material.VILLAGER_SPAWN_EGG, this.text(player, "ed-traders"), this.lines(player, "ed-traders-lore")), click -> this.traders(click.player(), 0));
        menu.set(12, Menu.item(Material.CHEST, this.text(player, "ed-kits"), this.lines(player, "ed-kits-lore")), click -> this.kits(click.player(), 0));
        menu.set(13, Menu.item(Material.GOLD_INGOT, this.text(player, "ed-market"), this.lines(player, "ed-market-lore")), click -> this.market(click.player(), 0));
        menu.set(14, Menu.item(Material.COMMAND_BLOCK, this.text(player, "ed-commands"), this.lines(player, "ed-commands-lore")), click -> this.commands(click.player(), 0));
        menu.set(15, Menu.item(Material.LEVER, this.text(player, "ed-features"), this.lines(player, "ed-features-lore")), click -> this.features(click.player(), 0));
        menu.set(16, Menu.item(Material.NETHER_STAR, this.text(player, "ed-setup"), this.lines(player, "ed-setup-lore")), click -> this.plugin.extras().setup().open(click.player()));
        // 1.5.1
        menu.set(19, Menu.item(Material.ENDER_CHEST, this.text(player, "ed-cases"), this.lines(player, "ed-cases-lore")), click -> this.cases.open(click.player(), 0));
        menu.set(20, Menu.item(Material.LECTERN, this.text(player, "ed-contracts"), this.lines(player, "ed-contracts-lore")), click -> this.contracts.open(click.player(), 0));
        menu.set(21, Menu.item(Material.ITEM_FRAME, this.text(player, "ed-collections"), this.lines(player, "ed-collections-lore")), click -> this.collections.open(click.player(), 0));
        menu.set(24, Menu.item(Material.BREWING_STAND, this.text(player, "ed-doctor"), this.lines(player, "ed-doctor-lore")), click -> {
            click.player().closeInventory();
            this.plugin.tasks().global(() -> Doctor.run(this.plugin, player, "ibe"));
        });
        menu.set(22, Menu.item(Material.WRITABLE_BOOK, this.text(player, "ed-language", "%now%", this.plugin.extras().setup().language(player, this.language())),
                this.lines(player, "setup-language-lore")), click -> this.languages(click.player()));
        // 1.5.6
        if (player.hasPermission("ibeconomy.holo")) {
            menu.set(28, Menu.item(Material.NAME_TAG, this.text(player, "ed-holos"), this.lines(player, "ed-holos-lore")), click -> this.holos(click.player(), 0, true));
        }
        if (player.hasPermission("ibeconomy.statues.admin")) {
            menu.set(30, Menu.item(Material.ARMOR_STAND, this.text(player, "ed-statues"), this.lines(player, "ed-statues-lore")), click -> this.statues(click.player(), 0));
            menu.set(39, Menu.item(Material.PLAYER_HEAD, this.text(player, "ed-place-statue"), this.lines(player, "ed-place-statue-lore")), click -> this.placeStatue(click.player(), 0, this.firstMap(click.player())));
        }
        if (player.hasPermission("ibeconomy.holo")) {
            menu.set(37, Menu.item(Material.OAK_SIGN, this.text(player, "ed-place-holo"), this.lines(player, "ed-place-holo-lore")), click -> this.placeHolo(click.player(), 0, this.firstMap(click.player())));
        }
        if (player.hasPermission("ibeconomy.trader.admin")) {
            menu.set(34, this.placed.item(player, Material.EMERALD, "ed-traders-placed"), click -> this.placed.traders(click.player(), 0));
            menu.set(43, Menu.item(Material.WANDERING_TRADER_SPAWN_EGG, this.text(player, "ed-place-trader"), this.lines(player, "ed-place-trader-lore")),
                    click -> this.placeTrader(click.player(), 0, ""));
        }
        if (player.hasPermission(PlacedEditor.CASES)) {
            menu.set(32, Menu.item(Material.CHEST_MINECART, this.text(player, "ed-cases-placed"), this.lines(player, "ed-cases-placed-lore")), click -> this.placed.cases(click.player(), 0));
            menu.set(41, Menu.item(Material.TRAPPED_CHEST, this.text(player, "ed-place-case"), this.lines(player, "ed-place-case-lore")), click -> this.placed.placeCase(click.player(), 0, ""));
        }
        if (player.hasPermission(PlacedEditor.MINES)) {
            menu.set(25, Menu.item(Material.IRON_PICKAXE, this.text(player, "ed-mines"), this.lines(player, "ed-mines-lore")), click -> this.placed.mines(click.player(), 0));
        }
        if (this.plugin.extras().realty().enabled() && player.hasPermission(RealtyEditor.PERMISSION)) {
            menu.set(31, Menu.item(Material.OAK_DOOR, this.text(player, "ed-realty"), this.lines(player, "ed-realty-lore")), click -> this.placed.realty.list(click.player(), 0));
            menu.set(40, this.placed.item(player, Material.LIME_BED, "ed-realty-new"), click -> this.placed.realty.create(click.player()));
        }
        if (player.hasPermission(SettingsSearch.PERMISSION)) {
            menu.set(42, this.placed.item(player, Material.SPYGLASS, "ed-search"), click -> this.search.ask(click.player()));
            menu.set(33, this.placed.item(player, Material.GOLDEN_HELMET, "ed-rewards"), click -> this.menus.rewards(click.player()));
        }
        if (player.hasPermission(MenuEditor.PERMISSION)) {
            menu.set(29, this.placed.item(player, Material.KNOWLEDGE_BOOK, "ed-menus"), click -> this.menus.menus(click.player(), 0));
        }
        if (MapCopy.allowed(player)) {
            // 1.5.7
            menu.set(38, this.placed.item(player, Material.FILLED_MAP, "ed-copy"), click -> this.copy.open(click.player(), 0));
        }
        if (player.hasPermission(MoveEditor.PERMISSION)) {
            menu.set(52, this.placed.item(player, Material.OAK_CHEST_BOAT, "ed-moves"), click -> this.menus.moves(click.player())); // 1.5.8
        }
        menu.set(53, Menu.item(Material.RECOVERY_COMPASS, this.text(player, "ed-near"), this.lines(player, "ed-near-lore")), click -> this.placed.near(click.player(), 0));
        if (player.hasPermission(MoreEditor.PERMISSION)) {
            menu.set(MoreEditor.NEXT, this.placed.item(player, Material.SPECTRAL_ARROW, "ed-page-next"), click -> this.more.open(click.player())); // 1.6.0
        }
        // 1.5.5: окна-диалоги или сундуки / dialog windows or chests
        boolean windows = this.dialogWindows();
        ItemStack look = Menu.item(Material.PAINTING, this.text(player, "ed-windows", "%value%", this.text(player, windows ? "ed-on" : "ed-off")), this.lines(player, "ed-windows-lore"));
        menu.set(23, windows ? Menu.glow(look) : look, click -> this.toggleWindows(click.player()));
        menu.set(49, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    private boolean dialogWindows() {
        return !"chest".equalsIgnoreCase(this.plugin.getConfig().getString("menu.style", "chest"));
    }

    private void toggleWindows(Player player) {
        String style = this.dialogWindows() ? "chest" : "auto";
        if (this.write(player, "config.yml", style, "menu", "style")) {
            this.plugin.audit(player.getName() + " set menu.style: " + style);
            this.plugin.reload();
        }
        this.open(player);
    }

    // ------------------------------------------------------------------ language

    /** auto — у каждого свой, иначе один язык для всех. / auto — everyone their own, otherwise one language for all. */
    private String language() {
        return this.plugin.settings().perPlayerLanguage ? "auto" : com.igrobar.ibeconomy.config.Lang.normalize(this.plugin.settings().language);
    }

    /** Список языков: клик меняет язык плагина сразу. / The language list: a click changes the plugin's language at once. */
    public static List<String> languageIds() {
        return SetupWizard.LANGUAGES;
    }

    public void openLanguages(Player player) {
        this.languages(player);
    }

    private void languages(Player player) {
        Menu menu = new Menu(4, this.text(player, "ed-language", "%now%", this.plugin.extras().setup().language(player, this.language())));
        int[] slots = {4, 10, 11, 12, 13, 14, 15, 16, 21, 22, 23};
        String now = this.language();
        for (int i = 0; i < SetupWizard.LANGUAGES.size() && i < slots.length; i++) {
            String id = SetupWizard.LANGUAGES.get(i);
            boolean chosen = id.equals(now);
            menu.set(slots[i], Menu.item(chosen ? Material.LIME_DYE : id.equals("auto") ? Material.PLAYER_HEAD : Material.BOOK,
                    Text.color(chosen ? "&a▶ " : "&e") + this.plugin.extras().setup().language(player, id),
                    id.equals("auto") ? this.lines(player, "setup-language-lore") : List.of()), click -> {
                this.setLanguage(click.player(), id);
                this.languages(click.player());
            });
        }
        menu.set(27, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.open(click.player()));
        menu.set(31, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    /** /ibe language ru | auto; false — такого языка нет. / false — no such language. */
    public boolean setLanguage(org.bukkit.command.CommandSender sender, String input) {
        String id = input.trim().toLowerCase(Locale.ROOT);
        if (!SetupWizard.LANGUAGES.contains(id)) {
            return false;
        }
        try {
            ConfigEdit.set(this.file("config.yml"), String.valueOf(id.equals("auto")), "use-player-language");
            if (!id.equals("auto")) {
                ConfigEdit.set(this.file("config.yml"), id, "language");
            }
        } catch (IOException exception) {
            this.plugin.lang().send(sender, "error", "%error%", "config.yml: " + exception.getMessage());
            return true;
        }
        this.plugin.audit(sender.getName() + " set the plugin language: " + id);
        this.plugin.reload();
        this.plugin.lang().send(sender, "language-set", "%language%", sender instanceof Player player ? this.plugin.extras().setup().language(player, id) : id);
        return true;
    }

    // ------------------------------------------------------------------ prices.yml

    /** map = null — раздел default (все карты). / map = null — the default section (every map). */
    private void prices(Player player, int page, String search, String map) {
        SellShop sell = this.plugin.extras().sell();
        List<Material> all = new ArrayList<>();
        String wanted = search.toLowerCase(Locale.ROOT).replace(' ', '_');
        for (String name : Materials.names()) {
            if (name.contains(wanted)) {
                all.add(Material.matchMaterial(name));
            }
        }
        int at = page(page, all.size());
        String mapName = map == null ? this.text(player, "ed-all-maps") : this.plugin.groupDisplayName(map, player);
        Menu menu = this.list(player, this.text(player, "ed-prices-title", "%map%", mapName), at, pages(all.size()),
                next -> this.prices(player, next, search, map), this::leave);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            Material material = all.get(at * Auction.INNER.length + i);
            BigDecimal own = sell.own(material, map);
            BigDecimal price = own != null ? own : sell.own(material, null);
            String shown = price == null || price.signum() <= 0 ? this.text(player, "ed-not-bought") : sell.currency().format(price);
            menu.set(Auction.INNER[i], Menu.item(material, Text.color("&e") + Auction.itemName(new ItemStack(material)),
                    this.linesBack(player, "ed-price-lore", "%price%", shown)), click -> {
                String[] path = map == null ? new String[] {"default", material.name()} : new String[] {"maps", sell.mapKey(map), material.name()};
                if (click.right()) {
                    // «-» — своей строки не было, цена общая / "-" — there was no own line, the shared price
                    String value = click.shift() ? "-" : this.swap("price:" + map + ":" + material.name(),
                            price == null || price.signum() <= 0 ? "0" : own == null ? "-" : own.toPlainString(), "0", "0");
                    if (this.write(player, "prices.yml", value.equals("-") ? null : value, path)) {
                        this.reload(sell);
                    }
                    this.prices(click.player(), at, search, map);
                    return;
                }
                this.ask(click.player(), "ed-ask-price", input -> {
                    BigDecimal value = input.equals("0") ? BigDecimal.ZERO : Money.parse(input);
                    if (value == null || value.signum() < 0) {
                        this.plugin.lang().send(player, "invalid-amount", "%input%", input);
                    } else if (this.write(player, "prices.yml", value.toPlainString(), path)) {
                        this.reload(sell);
                    }
                    this.prices(player, at, search, map);
                }, "%item%", Auction.itemName(new ItemStack(material)));
            });
        }
        menu.set(4, Menu.item(Material.SPYGLASS, this.text(player, "ah-search"), this.lines(player, "ah-search-lore", "%search%", search.isEmpty() ? "-" : search)), click -> {
            if (click.right()) {
                this.prices(click.player(), 0, "", map);
            } else {
                this.ask(click.player(), "ah-search-ask", input -> this.prices(player, 0, input, map));
            }
        });
        List<String> maps = this.plugin.extras().auction().realMaps();
        menu.set(5, Menu.item(Material.MAP, this.text(player, "ed-map", "%map%", mapName), this.lines(player, "ed-map-lore")), click -> {
            int index = map == null ? 0 : maps.indexOf(map) + 1;
            this.prices(click.player(), at, search, index >= maps.size() ? null : maps.get(index));
        });
        menu.open(player);
    }

    /** Убранное правой кнопкой: второй клик возвращает (до перезапуска). / What a right-click removed: the second one brings it back (until a restart). */
    private final Map<String, String> gone = new java.util.concurrent.ConcurrentHashMap<>();

    /**
     * Правая кнопка туда и обратно: есть значение — запомнить и убрать (empty), убрано — вернуть прежнее, а неизвестно — fallback.
     * Right-click there and back: a value is remembered and removed (empty), a removed one comes back, an unknown one — fallback.
     */
    String swap(String key, String now, String empty, String fallback) {
        if (now != null && !now.isBlank() && !now.equalsIgnoreCase(empty)) {
            this.gone.put(key, now);
            return empty;
        }
        String back = this.gone.remove(key);
        return back == null ? fallback : back;
    }

    /** Подсказка с припиской «ещё раз — вернуть». / A hint with "once more — bring it back". */
    private List<String> linesBack(Player player, String key, String... vars) {
        List<String> out = new ArrayList<>(this.lines(player, key, vars));
        out.addAll(this.lines(player, "ed-click-again"));
        return out;
    }

    private void reload(Feature feature) {
        feature.load(this.plugin.getConfig());
    }

    // ------------------------------------------------------------------ 1.5.6: holograms

    /** Список голограмм: где стоит, телепорт, перенос, удаление. editor — «Назад» ведёт в редактор. / The hologram list; editor — Back leads to the editor. */
    void holos(Player player, int page, boolean editor) {
        Holograms holograms = this.plugin.extras().holograms();
        if (!player.hasPermission("ibeconomy.holo")) {
            this.plugin.lang().send(player, "no-permission");
            return;
        }
        this.placed.leaveNear(player);
        List<Holograms.Holo> all = holograms.placed(player);
        boolean sections = this.bySections.contains(player.getUniqueId());
        List<Row<Holograms.Holo>> rows = rows(sections ? sorted(HOLO_SHELVES, all, one -> one.template, null) : List.of());
        int total = sections ? rowPages(rows) : pages(all.size());
        int at = Math.max(0, Math.min(page, total - 1));
        Menu menu = this.list(player, this.text(player, "ed-holos"), at, total, next -> this.holos(player, next, editor),
                editor ? this::open : who -> this.plugin.extras().mainMenu().back(who));
        this.placed.undoButton(player, menu, 4, who -> this.holos(who, at, editor));
        menu.set(5, Menu.item(Material.HOPPER, this.text(player, "ed-holo-order", "%value%", this.text(player, sections ? "ed-holo-order-kind" : "ed-holo-order-near")), this.lines(player, "ed-holo-order-lore")), click -> {
            if (!this.bySections.remove(click.player().getUniqueId())) {
                this.bySections.add(click.player().getUniqueId());
            }
            this.holos(click.player(), 0, editor);
        });
        if (all.isEmpty()) {
            menu.set(22, Menu.item(Material.PAPER, this.text(player, "ed-holos-none"), this.lines(player, "ed-holos-none-lore")), null);
        }
        java.util.function.BiConsumer<Integer, Holograms.Holo> put = (slot, holo) -> {
            List<String> lore = new ArrayList<>(this.holoLore(player, holo));
            lore.addAll(this.lines(player, "ed-holo-click"));
            boolean here = Double.isFinite(Holograms.distance(player.getLocation(), holo));
            menu.set(slot, Menu.item(here ? Material.NAME_TAG : Material.PAPER, Text.color("&e") + holograms.title(player, holo), lore),
                    click -> this.placed.holo(click.player(), holo.id(), at, editor));
        };
        if (sections) {
            this.shelves(player, menu, rows, at, put);
        } else {
            for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
                put.accept(Auction.INNER[i], all.get(at * Auction.INNER.length + i));
            }
        }
        menu.open(player);
    }

    /** Кто смотрит список голограмм по разделам, а не по близости. / Who sees the hologram list by sections rather than by distance. */
    private final java.util.Set<java.util.UUID> bySections = java.util.concurrent.ConcurrentHashMap.newKeySet();

    List<String> holoLore(Player player, Holograms.Holo holo) {
        org.bukkit.Location spot = holo.location;
        double far = Holograms.distance(player.getLocation(), holo);
        List<String> lore = new ArrayList<>(holo.template.equals("button") && !holo.arg.isBlank() ? this.aboutAction(player, holo.arg)
                : this.wrap(this.plugin.extras().holograms().stockAbout(player, holo.template)));
        lore.addAll(this.lines(player, "ed-holo-lore", "%type%", holo.name,
                "%where%", spot.getWorld().getName() + " " + spot.getBlockX() + " " + spot.getBlockY() + " " + spot.getBlockZ(),
                "%far%", this.far(player, far)));
        return lore;
    }

    String far(Player player, double far) {
        return this.text(player, Double.isFinite(far) ? "ed-holo-near" : "ed-holo-far", "%blocks%", String.valueOf(Math.round(Double.isFinite(far) ? far : 0)));
    }

    /** Расстояние в блоках; другой мир — бесконечность. / The distance in blocks; another world — infinity. */
    static double distance(Player player, String world, double x, double y, double z) {
        org.bukkit.Location here = player.getLocation();
        return here.getWorld() == null || !here.getWorld().getName().equalsIgnoreCase(world) ? Double.POSITIVE_INFINITY
                : Math.sqrt(Math.pow(here.getX() - x, 2) + Math.pow(here.getY() - y, 2) + Math.pow(here.getZ() - z, 2));
    }

    // ------------------------------------------------------------------ 1.5.6: place new ones

    /** В хабе своих денег и топов нет — там сначала «весь сервер». / The hub has no money or tops of its own — "the whole server" comes first there. */
    private String firstMap(Player player) {
        var money = this.plugin.service().currencyManager().primary();
        return this.plugin.noIncome(money, money.storageGroup(this.plugin.service().groupOfWorld(player.getWorld().getName()))) ? "all" : "";
    }

    /** Кнопка карты: где стою → каждая карта → весь сервер (если можно). / The map button: here → every map → the whole server. */
    void mapPick(Player player, Menu menu, String map, boolean all, Consumer<String> open) {
        this.mapPick(player, menu, map, all, all ? "ed-place-map-all-lore" : "ed-place-map-lore", open);
    }

    void mapPick(Player player, Menu menu, String map, boolean all, String lore, Consumer<String> open) {
        List<String> maps = new ArrayList<>(all ? List.of("", "all") : List.of(""));
        maps.addAll(this.plugin.extras().holograms().mapNames());
        int next = (maps.indexOf(map) + 1) % maps.size();
        int back = (Math.max(0, maps.indexOf(map)) + maps.size() - 1) % maps.size();
        menu.set(4, Menu.item(Material.MAP, this.text(player, "ed-map", "%map%", this.placeMap(player, map)), this.lines(player, lore)),
                click -> open.accept(maps.get(click.right() ? back : next)));
    }

    /** Описание, перенесённое по строкам (иероглиф — две буквы шириной). / A description split into lines (a CJK sign is two letters wide). */
    List<String> about(Player player, String key, Object... values) {
        return this.wrap(Text.strip(this.text(player, key, values)));
    }

    List<String> wrap(String text) {
        List<String> out = new ArrayList<>();
        if (text.contains("\n")) {
            for (String part : text.split("\n")) {
                out.addAll(this.wrap(part));
            }
            return out;
        }
        StringBuilder line = new StringBuilder();
        int width = 0;
        int space = -1;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            boolean wide = c >= 0x2E80;
            line.append(c);
            width += wide ? 2 : 1;
            space = c == ' ' ? line.length() - 1 : space;
            // знак препинания не уходит на новую строку один / punctuation never starts a line
            if (width >= 42 && i + 1 < text.length() && (wide || space > 0) && "，。：、；！？）,.:;!?)".indexOf(text.charAt(i + 1)) < 0) {
                int cut = wide ? line.length() : space;
                String rest = wide ? "" : line.substring(cut + 1);
                out.add(Text.color("&f") + line.substring(0, cut));
                line = new StringBuilder(rest);
                width = rest.length();
                space = -1;
            }
        }
        out.add(Text.color("&f") + line);
        return out;
    }

    /** Что делает кнопка или житель: about-<действие>; у игр казино и торговцев — своё. / What a button or a villager does. */
    List<String> aboutAction(Player player, String action) {
        String base = Actions.base(action);
        String rest = action.contains(":") ? action.substring(action.indexOf(':') + 1).split(":")[0].trim() : "";
        String language = this.plugin.lang().languageOf(player);
        if (base.equals("trader")) {
            Traders traders = this.plugin.extras().traders();
            if (traders.presetIds().contains(rest)) {
                return this.aboutPreset(player, rest);
            }
        }
        if (base.equals("store") && !rest.isEmpty()) {
            // описание раздела — то, что написано в файле магазина / a section's description is the one in the shop's file
            List<String> own = this.plugin.extras().serverShop().loreOf(action.substring(action.indexOf(':') + 1));
            if (!own.isEmpty()) {
                List<String> lore = new ArrayList<>();
                for (String line : own) {
                    lore.addAll(this.wrap(Text.strip(Text.color(Traders.translate(line, key -> this.plugin.lang().raw(language, key))))));
                }
                return lore;
            }
        }
        for (String key : List.of("about-" + base + "-" + rest, "about-" + base)) {
            if (!this.plugin.lang().raw(language, key).equals(key)) {
                return this.about(player, key);
            }
        }
        return List.of();
    }

    /** 1.5.8: значок действия в выборе и на кнопке меню: у раздела магазина, работы, жителя, игры и торговца — свой. / An action's icon in the picker and on a menu button. */
    Material actionIcon(String action) {
        var extras = this.plugin.extras();
        String rest = action.contains(":") ? action.substring(action.indexOf(':') + 1).trim() : "";
        Material own = rest.isEmpty() ? null : switch (Actions.base(action)) {
            case "buyer" -> extras.buyer().iconOf(rest);
            case "store" -> extras.serverShop().iconOf(rest);
            case "job" -> extras.jobs().iconOf(rest);
            case "helper" -> extras.helpers().iconOf(rest);
            case "casino" -> extras.casino().game(rest.split(":")[0]) == null ? null : extras.casino().game(rest.split(":")[0]).icon();
            case "trader" -> this.traderIcon(rest);
            case "open" -> extras.customMenus().mapIcon(rest, null); // меню карты — значок этой карты / a map's menu — the map's icon
            default -> null;
        };
        own = own == null ? Actions.icon(action) : own;
        return own == null || !own.isItem() || own.isAir() ? Material.OAK_BUTTON : own;
    }

    private Material traderIcon(String id) {
        Traders traders = this.plugin.extras().traders();
        boolean preset = traders.presetIds().contains(id);
        if (preset && traders.presetKind(id)[0].equals("action")) {
            return this.actionIcon(traders.presetKind(id)[1]);
        }
        List<Traders.Offer> offers = preset && !traders.presetKind(id)[0].equals("shop") ? null : traders.offersOf(id, preset);
        return offers == null || offers.isEmpty() || offers.get(0).item == null ? null : offers.get(0).item.getType();
    }

    private List<String> aboutPreset(Player player, String id) {
        String[] kind = this.plugin.extras().traders().presetKind(id);
        if (kind[0].equals("action")) {
            return this.aboutAction(player, kind[1]);
        }
        String key = "about-npc-" + id;
        boolean known = !this.plugin.lang().raw(this.plugin.lang().languageOf(player), key).equals(key);
        return this.about(player, known ? key : kind[0].equals("merchant") ? "about-npc-coin-merchant" : "about-trader");
    }

    String placeMap(Player player, String map) {
        if (map.isEmpty() || map.equals("all") || this.plugin.service().groups().server(map)) {
            return this.text(player, map.isEmpty() ? "ed-place-map-here" : "ed-place-map-all");
        }
        String group = this.plugin.service().groups().resolve(map);
        return Text.strip(Text.color(this.plugin.groupDisplayName(group == null ? map : group)));
    }

    // ------------------------------------------------------------------ 1.5.6: sections of a list

    /** Раздел списка: с новой строки, слева — значок с названием. / A section of a list: starts on a new row, an icon with its name on the left. */
    private record Shelf<T>(String key, Material icon, List<T> items) {
    }

    private record Row<T>(Shelf<T> shelf, List<T> items) {
    }

    private static final int WIDE = 7;
    private static final int TALL = 4;

    private static <T> List<Row<T>> rows(List<Shelf<T>> shelves) {
        List<Row<T>> rows = new ArrayList<>();
        for (Shelf<T> shelf : shelves) {
            for (int from = 0; from < shelf.items().size(); from += WIDE) {
                rows.add(new Row<>(shelf, shelf.items().subList(from, Math.min(shelf.items().size(), from + WIDE))));
            }
        }
        return rows;
    }

    private static int rowPages(List<?> rows) {
        return Math.max(1, (rows.size() + TALL - 1) / TALL);
    }

    /** Страница из строк: put — что положить в ячейку. / A page of rows: put — what goes into a slot. */
    private <T> void shelves(Player player, Menu menu, List<Row<T>> rows, int page, java.util.function.BiConsumer<Integer, T> put) {
        for (int line = 0; line < TALL && page * TALL + line < rows.size(); line++) {
            Row<T> row = rows.get(page * TALL + line);
            menu.set(9 + line * 9, Menu.item(row.shelf().icon(), this.text(player, "ed-shelf-" + row.shelf().key()), this.lines(player, "ed-shelf-lore")), null);
            for (int i = 0; i < row.items().size(); i++) {
                put.accept(Auction.INNER[line * WIDE + i], row.items().get(i));
            }
        }
    }

    private static final Object[][] HOLO_SHELVES = {
            {"money", Material.GOLD_BLOCK, List.of("top", "day", "week", "tops", "toprewards", "halloffame", "halloffame-server")},
            {"play", Material.NETHERITE_SWORD, List.of("kills-top", "kills-top-day", "kills-top-week", "kills-top-all", "bounties", "awards", "online-top", "online-top-day", "online-top-week", "online-top-all")},
            {"h-arena", Material.IRON_SWORD, List.of("arena-top", "arena-top-day", "arena-top-week", "arena-top-all", "duels-top", "duels-top-day", "duels-top-week", "duels-top-all", "arena-enter", "map-events", "airdrop", "secret-trader", "contest", "boss", "courier")},
            {"clans", Material.WHITE_BANNER, List.of("clans-top", "clans-money", "clans-kills", "clans-wins", "clan-wars", "clans-fame")},
            {"tasks", Material.WRITABLE_BOOK, List.of("daily", "quests", "quests-top", "pass", "contracts", "achievements")},
            {"mines", Material.IRON_PICKAXE, List.of("mine", "mine-level", "sawmill")},
            {"shops", Material.EMERALD, List.of("shop", "ranks", "shop-vip", "shop-legend", "shop-mixed", "shop-battle", "shop-")},
            {"trade", Material.ANVIL, List.of("auction", "auction-top", "liveauction", "market", "orders", "dmarket")},
            {"economy", Material.GOLD_INGOT, List.of("balance", "economy", "treasury", "exchange", "realty", "house", "goal", "eco-event")},
            {"casino", Material.GOLD_NUGGET, List.of("casino", "coinflip", "jackpot", "crash", "roulette", "lottery")},
            {"boards", Material.OAK_SIGN, List.of("rtp", "world-hub", "world-survival", "world-anarchy", "welcome", "info", "event")},
            {"own", Material.NAME_TAG, List.of("custom")}};

    private static final Object[][] BUTTON_SHELVES = {
            {"b-money", Material.GOLD_BLOCK, List.of("bank", "deposits", "pay", "exchange", "history", "account", "mapmoney", "moveitems", "insurance", "loan", "lend", "coins", "banknote", "payrequest", "promo", "sell", "sellchest", "buyer")},
            {"b-shops", Material.EMERALD, List.of("shop", "store", "ranks", "rankperks", "kits", "kit", "privat-shop", "privats", "stickers", "smith", "drinks", "realty")},
            {"trade", Material.ANVIL, List.of("auction", "liveauction", "dmarket", "market", "orders", "findshop", "myshops", "mail", "trade")},
            {"b-tops", Material.GOLDEN_HELMET, List.of("top", "tops", "topkills", "toponline", "clantop", "toprewards", "halloffame", "mystats")},
            {"tasks", Material.WRITABLE_BOOK, List.of("daily", "quests", "pass", "contracts", "achievements", "collections", "goals", "events", "boosters", "bounty", "referral", "vote")},
            {"b-jobs", Material.IRON_AXE, List.of("jobs", "job")},
            {"b-arena", Material.IRON_SWORD, List.of("arena", "arenaleave", "duel", "mapevents", "contest", "boss", "courier", "battleitems")},
            {"b-cases", Material.CHEST, List.of("case")},
            {"casino", Material.GOLD_NUGGET, List.of("casino", "lottery")},
            {"b-menus", Material.COMPASS, List.of("menu", "clan", "storage", "helper", "spawn", "hub", "world", "rtp", "open")},
            {"b-traders", Material.VILLAGER_SPAWN_EGG, List.of("trader")},
            {"own", Material.NAME_TAG, List.of("command", "console")}};

    /** Место в разделах {раздел, номер}; чего нет в списке — в последний раздел. / The place in the sections; what isn't listed goes to the last one. */
    private static int[] spot(Object[][] shelves, String id) {
        for (int shelf = 0; shelf < shelves.length; shelf++) {
            int at = ((List<?>) shelves[shelf][2]).indexOf(id);
            if (at >= 0) {
                return new int[] {shelf, at};
            }
        }
        if (id.startsWith("shop-")) {
            return spot(shelves, "shop-"); // магазин из shop.yml / a shop of shop.yml
        }
        return new int[] {shelves.length - 1, 99};
    }

    private static <T> List<Shelf<T>> sorted(Object[][] shelves, List<T> all, java.util.function.Function<T, String> id, java.util.Comparator<T> then) {
        List<Shelf<T>> out = new ArrayList<>();
        for (int shelf = 0; shelf < shelves.length; shelf++) {
            int index = shelf;
            List<T> own = new ArrayList<>(all.stream().filter(one -> spot(shelves, id.apply(one))[0] == index).toList());
            java.util.Comparator<T> order = java.util.Comparator.comparingInt(one -> spot(shelves, id.apply(one))[1]);
            own.sort(then == null ? order : order.thenComparing(then)); // порядок внутри одного вида остаётся прежним / the order within one kind stays
            if (!own.isEmpty()) {
                out.add(new Shelf<>((String) shelves[shelf][0], (Material) shelves[shelf][1], own));
            }
        }
        return out;
    }

    /** Все шаблоны голограмм, после них — кнопки на своих страницах. / Every hologram template, then the buttons on pages of their own. */
    private void placeHolo(Player player, int page, String map) {
        Holograms holograms = this.plugin.extras().holograms();
        if (!player.hasPermission("ibeconomy.holo")) {
            this.plugin.lang().send(player, "no-permission");
            return;
        }
        List<Holograms.Stock> holos = holograms.stock(false);
        List<Holograms.Stock> buttons = holograms.stock(true);
        List<Row<Holograms.Stock>> holoRows = rows(sorted(HOLO_SHELVES, holos, Holograms.Stock::template, null));
        List<Row<Holograms.Stock>> buttonRows = rows(sorted(BUTTON_SHELVES, buttons, one -> Actions.base(one.arg()), null));
        int first = rowPages(holoRows);
        int total = first + (buttons.isEmpty() ? 0 : rowPages(buttonRows));
        int at = Math.max(0, Math.min(page, total - 1));
        boolean button = at >= first;
        Menu menu = this.list(player, this.text(player, button ? "ed-place-buttons" : "ed-place-holos"), at, total, next -> this.placeHolo(player, next, map), this::open);
        if (button) {
            // рамка другого цвета: здесь кнопки / a frame of another colour: these are buttons
            ItemStack pane = Menu.item(Material.LIGHT_BLUE_STAINED_GLASS_PANE, " ", List.of());
            for (int slot = 0; slot < 54; slot++) {
                ItemStack now = menu.getInventory().getItem(slot);
                if (now != null && now.getType() == Material.PURPLE_STAINED_GLASS_PANE) {
                    menu.set(slot, pane, null);
                }
            }
            this.mapPick(player, menu, map.equals("all") ? "" : map, false, "ed-place-map-npc-lore", next -> this.placeHolo(player, at, next));
        } else {
            this.mapPick(player, menu, map, true, next -> this.placeHolo(player, at, next));
        }
        ItemStack tabHolo = Menu.item(Material.NAME_TAG, this.text(player, "ed-place-holos"), List.of());
        ItemStack tabButton = Menu.item(Material.OAK_BUTTON, this.text(player, "ed-place-buttons"), List.of());
        menu.set(3, button ? tabHolo : Menu.glow(tabHolo), click -> this.placeHolo(click.player(), 0, map));
        menu.set(5, button ? Menu.glow(tabButton) : tabButton, click -> this.placeHolo(click.player(), first, map));
        String language = this.plugin.lang().languageOf(player);
        Map<String, Integer> titles = new java.util.HashMap<>(); // сколько кнопок с таким названием / how many buttons share a title
        if (button) {
            buttons.forEach(one -> titles.merge(Actions.base(one.arg()) + ":" + holograms.actionTitle(one.arg(), language), 1, Integer::sum));
        }
        String to = map.equals("all") ? "" : map; // у кнопки нет «всего сервера» / a button has no "whole server"
        this.shelves(player, menu, button ? buttonRows : holoRows, button ? at - first : at, (slot, stock) -> {
            boolean empty = stock.arg().isEmpty() && (stock.needs().equals("mine") || stock.needs().equals("goal"));
            boolean single = !button && map.equals("all") && stock.oneMap(); // весь сервер выбран, а она про одну карту / the whole server is chosen, but it is about one map
            Works.Fit fit = button ? Works.action(this.plugin, player, stock.arg(), to) : Works.Fit.YES;
            boolean grey = single || fit != Works.Fit.YES;
            String mapped = button && !to.isEmpty() ? Actions.withMap(stock.arg(), to) : null;
            Holograms.Stock put = mapped == null ? stock : new Holograms.Stock(stock.template(), mapped, stock.needs(), stock.icon(), stock.wide(), stock.oneMap());
            List<String> lore = new ArrayList<>();
            String name;
            if (button) {
                // «Снаряжение» есть у двух магазинов — дописываем, у какого / "Gear" is in two shops — add which one
                String title = holograms.actionTitle(stock.arg(), this.plugin.lang().languageOf(player));
                if (stock.arg().startsWith("store:")) {
                    title += " · " + stock.arg().substring(stock.arg().indexOf(':') + 1).split(":")[0];
                } else if (stock.arg().startsWith("trader:")) {
                    // «Рыбак» — и торговец, и профессия / "Fisherman" is both a trader and a job
                    title += " · " + this.text(player, "undo-kind-trader");
                } else if (stock.arg().startsWith("job:")) {
                    title += " · " + this.text(player, "ed-kind-job");
                }
                if (stock.arg().contains(":") && !stock.arg().startsWith("store:")
                        && titles.getOrDefault(Actions.base(stock.arg()) + ":" + holograms.actionTitle(stock.arg(), language), 0) > 1) {
                    title += " · " + stock.arg().substring(stock.arg().indexOf(':') + 1); // два «Кузнеца» / two "Blacksmiths"
                }
                name = this.text(player, "ed-place-button-name", "%name%", title);
                name = grey ? Text.color("&7") + Text.strip(name) : name;
                lore.addAll(this.aboutAction(player, stock.arg()));
                lore.addAll(this.lines(player, "ed-place-button-item", "%type%", put.arg()));
                if (mapped != null && !grey) {
                    lore.addAll(this.lines(player, "ed-place-trader-map", "%map%", this.placeMap(player, to)));
                }
            } else {
                name = Text.color(single ? "&7" : "&e") + holograms.templateName(player, stock.template()) + (stock.arg().isEmpty() ? "" : ": " + stock.arg());
                boolean own = stock.needs().equals("text") || stock.needs().equals("time") || map.equals("all") && !stock.wide();
                lore.addAll(this.about(player, "ed-place-holo-about", "%about%", holograms.stockAbout(player, stock.template())));
                if (!single) {
                    lore.addAll(this.lines(player, "ed-place-holo-item", "%map%", this.placeMap(player, own ? "" : map)));
                }
                lore.addAll(this.lines(player, "ed-id", "%id%", stock.template()));
            }
            lore.addAll(this.lines(player, single ? "ed-place-one-map" : empty ? "ed-place-empty" : fitKey(fit)));
            menu.set(slot, Menu.item(grey ? Material.GRAY_DYE : stock.icon(), name, lore), click -> {
                if (empty || grey || !click.shift() || click.right()) {
                    return;
                }
                if (stock.needs().equals("time")) {
                    this.ask(click.player(), "ed-place-time", input -> holograms.place(player, stock, map, input));
                    return;
                }
                click.player().closeInventory();
                holograms.place(click.player(), put, map, "");
            });
        });
        menu.open(player);
    }

    /** Все готовые торговцы: Shift+клик ставит туда, где стоишь. / Every ready trader: Shift+click places it where you stand. */
    void placeTrader(Player player, int page, String map) {
        Traders traders = this.plugin.extras().traders();
        List<Shelf<String>> shelves = new ArrayList<>();
        Map<String, List<String>> kinds = new java.util.LinkedHashMap<>();
        for (String key : List.of("t-shops", "t-help", "t-quests", "t-jobs")) {
            kinds.put(key, new ArrayList<>());
        }
        for (String id : traders.presetIds()) {
            String action = traders.presetKind(id)[0].equals("action") ? Actions.base(traders.presetKind(id)[1]) : "";
            kinds.get(traders.presetKind(id)[0].equals("shop") ? "t-shops" : action.equals("helper") ? "t-quests" : action.equals("job") || action.equals("jobs") ? "t-jobs" : "t-help").add(id);
        }
        Map<String, Material> icons = Map.of("t-shops", Material.EMERALD, "t-help", Material.GOLD_INGOT, "t-quests", Material.WRITABLE_BOOK, "t-jobs", Material.IRON_AXE);
        kinds.forEach((key, list) -> shelves.add(new Shelf<>(key, icons.get(key), list)));
        List<Row<String>> rows = rows(shelves);
        int at = Math.max(0, Math.min(page, rowPages(rows) - 1));
        Menu menu = this.list(player, this.text(player, "ed-place-trader"), at, rowPages(rows), next -> this.placeTrader(player, next, map), this::open);
        this.mapPick(player, menu, map, false, "ed-place-map-npc-lore", next -> this.placeTrader(player, at, next));
        this.shelves(player, menu, rows, at, (slot, id) -> {
            String[] kind = traders.presetKind(id);
            List<Traders.Offer> offers = kind[0].equals("shop") ? traders.offersOf(id, true) : null;
            Material icon = Material.GOLD_INGOT;
            List<String> lore = new ArrayList<>(this.aboutPreset(player, id));
            if (kind[0].equals("action")) {
                icon = Actions.icon(kind[1]);
                lore.addAll(this.lines(player, "ed-place-trader-action", "%what%",
                        this.plugin.extras().holograms().actionTitle(kind[1], this.plugin.lang().languageOf(player))));
                if (!map.isEmpty() && Actions.withMap(kind[1], map) != null) {
                    lore.addAll(this.lines(player, "ed-place-trader-map", "%map%", this.placeMap(player, map)));
                }
            } else if (kind[0].equals("shop")) {
                icon = offers == null || offers.isEmpty() || offers.get(0).item == null ? Material.EMERALD : offers.get(0).item.getType();
                lore.addAll(this.lines(player, "ed-place-trader-shop", "%count%", String.valueOf(offers == null ? 0 : offers.size())));
            } else {
                lore.addAll(this.lines(player, "ed-place-trader-coins"));
            }
            lore.addAll(this.lines(player, "ed-id", "%id%", id));
            Works.Fit fit = Works.preset(this.plugin, player, id, map);
            lore.addAll(this.lines(player, fitKey(fit)));
            boolean grey = fit != Works.Fit.YES;
            String name = traders.nameIn(id, true, player);
            menu.set(slot, Menu.item(grey ? Material.GRAY_DYE : icon == null || !icon.isItem() ? Material.VILLAGER_SPAWN_EGG : icon, grey ? Text.color("&7") + Text.strip(Text.color(name)) : name, lore), click -> {
                if (!grey && click.shift() && !click.right()) {
                    click.player().closeInventory();
                    traders.place(click.player(), id, map);
                }
            });
        });
        menu.open(player);
    }

    /** Подсказка внизу: ставится, нужна карта или работает только на самой карте. / The hint: can be placed, needs a map or works only on the map itself. */
    private static String fitKey(Works.Fit fit) {
        return switch (fit) {
            case YES -> "ed-place-click";
            case MAP -> "ed-place-fit-map";
            case THERE -> "ed-place-fit-there";
        };
    }

    /** Все топы для статуй: по валютам и клановые. / Every top for statues: by currency and of clans. */
    private void placeStatue(Player player, int page, String map) {
        TopStatues statues = this.plugin.extras().statues();
        List<Row<String>> rows = rows(List.of(
                new Shelf<>("s-players", Material.PLAYER_HEAD, statues.kinds().stream().filter(one -> !one.startsWith("clans")).toList()),
                new Shelf<>("s-clans", Material.WHITE_BANNER, statues.kinds().stream().filter(one -> one.startsWith("clans")).toList())));
        int at = Math.max(0, Math.min(page, rowPages(rows) - 1));
        Menu menu = this.list(player, this.text(player, "ed-place-statue"), at, rowPages(rows), next -> this.placeStatue(player, next, map), this::open);
        this.mapPick(player, menu, map, true, next -> this.placeStatue(player, at, next));
        this.shelves(player, menu, rows, at, (slot, kind) -> {
            com.igrobar.ibeconomy.currency.Currency currency = kind.startsWith("clans") ? null : this.plugin.service().currencyManager().get(kind);
            String key = statueKey(kind);
            String money = currency == null ? "" : Text.strip(currency.name());
            List<String> lore = new ArrayList<>(this.about(player, key, "%currency%", money));
            // у топа кланов по уровню и у рубинов карты нет: они общие / the clan level top and rubies have no map: they are shared
            boolean whole = statues.whole(kind, map);
            boolean homeless = statues.homeless(kind, map, player);
            if (!homeless) {
                lore.addAll(this.lines(player, "ed-place-holo-item", "%map%", this.placeMap(player, whole ? "all" : map)));
            }
            lore.addAll(this.lines(player, homeless ? "ed-place-no-money" : "ed-place-statue-click"));
            String name = this.text(player, key + "-name", "%currency%", money);
            menu.set(slot, Menu.item(homeless ? Material.GRAY_DYE : this.statueIcon(kind), homeless ? Text.color("&7") + Text.strip(name) : name, lore), click -> {
                if (click.shift() && !homeless) {
                    click.player().closeInventory();
                    statues.place(click.player(), kind, kind.equals("clans") ? "" : map, click.right() ? "head" : "stand");
                }
            });
        });
        menu.open(player);
    }

    private static String statueKey(String kind) {
        return kind.startsWith("clans") || kind.startsWith("top:") ? "about-statue-" + kind.replace(':', '-') : "about-statue-money";
    }

    private Material statueIcon(String kind) {
        com.igrobar.ibeconomy.currency.Currency currency = this.plugin.service().currencyManager().get(kind);
        return switch (kind) {
            case "clans" -> Material.WHITE_BANNER;
            case "clans:money" -> Material.GOLD_BLOCK;
            case "clans:kills" -> Material.IRON_SWORD;
            case "clans:wins" -> Material.TOTEM_OF_UNDYING;
            case "top:kills" -> Material.IRON_SWORD;
            case "top:arena" -> Material.NETHERITE_SWORD;
            case "top:duels" -> Material.GOLDEN_SWORD;
            case "top:online" -> Material.CLOCK;
            default -> currency == null ? Material.ARMOR_STAND : Menu.material(currency.icon(), Material.GOLD_INGOT);
        };
    }

    /** «Самые богатые игроки: Рубины». / "The richest players: Rubies". */
    String statueTitle(Player player, TopStatues.Statue statue) {
        String kind = this.plugin.extras().statues().kind(statue);
        com.igrobar.ibeconomy.currency.Currency currency = this.plugin.service().currencyManager().get(kind);
        return this.text(player, "ed-statue-name", "%top%", this.text(player, statueKey(kind) + "-name", "%currency%", currency == null ? "" : Text.strip(currency.name())), "%place%", String.valueOf(statue.place));
    }

    // ------------------------------------------------------------------ 1.5.6: top statues

    private void statues(Player player, int page) {
        TopStatues statues = this.plugin.extras().statues();
        this.placed.leaveNear(player);
        List<TopStatues.Statue> all = statues.placed(player);
        int at = page(page, all.size());
        Menu menu = this.list(player, this.text(player, "ed-statues"), at, pages(all.size()), next -> this.statues(player, next), this::open);
        this.placed.undoButton(player, menu, 4, who -> this.statues(who, at));
        if (all.isEmpty()) {
            menu.set(22, Menu.item(Material.PAPER, this.text(player, "ed-statues-none"), this.lines(player, "ed-statues-none-lore")), null);
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            TopStatues.Statue statue = all.get(at * Auction.INNER.length + i);
            List<String> lore = new ArrayList<>(this.statueLore(player, statue));
            lore.addAll(this.lines(player, "ed-holo-click"));
            lore.addAll(0, this.lines(player, "ed-id", "%id%", statue.id));
            menu.set(Auction.INNER[i], Menu.item(this.statueIcon(statues.kind(statue)), this.statueTitle(player, statue), lore), click -> this.statue(click.player(), statue.id, at));
        }
        menu.open(player);
    }

    private List<String> statueLore(Player player, TopStatues.Statue statue) {
        return this.lines(player, "ed-statue-lore", "%place%", String.valueOf(statue.place), "%what%", this.placeMap(player, this.plugin.extras().statues().whole(this.plugin.extras().statues().kind(statue), statue.map) ? "all"
                        : statue.map.isBlank() ? String.valueOf(this.plugin.service().groupOfWorld(statue.world)) : statue.map),
                "%where%", statue.world + " " + (int) Math.floor(statue.x) + " " + (int) Math.floor(statue.y) + " " + (int) Math.floor(statue.z),
                "%far%", this.far(player, distance(player, statue.world, statue.x, statue.y, statue.z)));
    }

    void statue(Player player, String id, int page) {
        TopStatues statues = this.plugin.extras().statues();
        TopStatues.Statue statue = statues.placed(id);
        if (statue == null) {
            this.placed.gone(player, who -> this.statues(who, page));
            return;
        }
        List<TopStatues.Statue> podium = statues.podiumOf(statue);
        Menu menu = new Menu(3, Menu.fit(this.text(player, "ed-statue-title", "%name%", id))).framed();
        menu.set(4, Menu.item(Material.ARMOR_STAND, Text.color("&e") + id, this.statueLore(player, statue)), null);
        boolean many = podium.size() > 1;
        menu.set(many ? 10 : 11, Menu.item(Material.ENDER_PEARL, this.text(player, "ed-tp"), this.lines(player, "ed-tp-lore", "%where%", statue.world)), click -> {
            click.player().closeInventory();
            if (!statues.visit(click.player(), statue)) {
                this.plugin.lang().send(click.player(), "ed-statue-noworld", "%world%", statue.world);
            }
        });
        menu.set(many ? 12 : 13, Menu.item(Material.PISTON, this.text(player, "ed-holo-move"), this.lines(player, many ? "ed-podium-move-lore" : "ed-holo-move-lore")), click -> {
            if (click.shift() && statues.placed(id) == statue) {
                click.player().closeInventory();
                boolean whole = many && !click.right();
                statues.moveHere(click.player(), statue, whole);
                this.plugin.lang().send(click.player(), "statue-moved", "%name%", whole ? id.replaceFirst("-\\d+$", "") : id);
            }
        });
        menu.set(many ? 14 : 15, Menu.item(Material.LAVA_BUCKET, this.text(player, "ed-statue-delete"), this.lines(player, "ed-statue-delete-lore")),
                click -> this.deleteStatues(click, List.of(statue), id, page));
        if (many) {
            menu.set(16, Menu.item(Material.TNT, this.text(player, "ed-podium-delete", "%count%", String.valueOf(podium.size())),
                    this.lines(player, "ed-podium-delete-lore", "%list%", String.join(", ", podium.stream().map(one -> one.id).toList()))),
                    click -> this.deleteStatues(click, podium, id.replaceFirst("-\\d+$", ""), page));
        }
        menu.set(18, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.placed.back(click.player(), who -> this.statues(who, page)));
        this.placed.undoButton(player, menu, 22, who -> this.statue(who, id, page));
        String kind = statues.kind(statue);
        boolean fixed = statues.whole(kind, "") && !kind.startsWith("clans:"); // рубины и уровень клана общие для всех карт / rubies and the clan level are shared by every map
        menu.set(20, this.placed.item(player, Material.MAP, fixed ? "ed-map-whole" : "ed-ht-map", "%value%", this.placeMap(player, statues.whole(kind, statue.map) ? "all" : statue.map)),
                fixed ? null : click -> this.nextMap(click, podium, statue, id, page));
        menu.open(player);
    }

    /** Карта топа у всего пьедестала. / The top's map for the whole podium. */
    private void nextMap(Menu.Click click, List<TopStatues.Statue> podium, TopStatues.Statue statue, String id, int page) {
        TopStatues statues = this.plugin.extras().statues();
        if (statues.placed(id) == statue) {
            boolean clans = statues.kind(statue).startsWith("clans");
            List<String> maps = new ArrayList<>(clans ? List.of("all") : List.of("", "all"));
            maps.addAll(this.plugin.extras().holograms().mapNames());
            var groups = this.plugin.service().groups();
            String now = statue.map.isBlank() ? clans ? "all" : "" : groups.server(statue.map) ? "all"
                    : maps.stream().filter(one -> !one.isEmpty() && java.util.Objects.equals(groups.resolve(one), groups.resolve(statue.map))).findFirst().orElse("");
            int at = maps.indexOf(now);
            statues.setMap(click.player(), podium, podium.size() > 1 ? id.replaceFirst("-\\d+$", "") : id, maps.get((at + (click.right() ? maps.size() - 1 : 1)) % maps.size()));
        }
        this.statue(click.player(), id, page);
    }

    private void deleteStatues(Menu.Click click, List<TopStatues.Statue> gone, String name, int page) {
        TopStatues statues = this.plugin.extras().statues();
        if (!click.shift() || gone.stream().anyMatch(one -> statues.placed(one.id) != one)) {
            return;
        }
        this.plugin.lang().send(click.player(), "statue-removed", "%name%", name, "%count%", String.valueOf(gone.size()));
        statues.delete(click.player(), name, gone);
        this.plugin.audit(click.player().getName() + " deleted top statues: " + name + " (" + gone.size() + ")");
        this.placed.gone(click.player(), who -> this.statues(who, page));
    }

    // ------------------------------------------------------------------ traders

    void traders(Player player, int page) {
        Traders traders = this.plugin.extras().traders();
        this.placed.leaveNear(player);
        this.goodsBack.remove(player.getUniqueId());
        List<String[]> keys = new ArrayList<>();
        for (String id : traders.presetIds()) {
            if (traders.offersOf(id, true) != null) {
                keys.add(new String[] {id, "p"});
            }
        }
        for (String id : traders.ids()) {
            // торговцы на заготовке правятся вместе с ней, а сами жители — в списке «Все торговцы»
            // traders linked to a preset are edited with it, the villagers themselves are in the "All traders" list
            Traders.Trader trader = traders.get(id);
            if (trader != null && trader.mode.equals("shop") && trader.shop.isEmpty()) {
                keys.add(new String[] {id, ""});
            }
        }
        int at = page(page, keys.size());
        Menu menu = this.list(player, this.text(player, "ed-traders"), at, pages(keys.size()), next -> this.traders(player, next), this::open);
        this.placed.undoButton(player, menu, 4, who -> this.traders(who, at));
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < keys.size(); i++) {
            String[] key = keys.get(at * Auction.INNER.length + i);
            boolean preset = key[1].equals("p");
            List<Traders.Offer> offers = traders.offersOf(key[0], preset);
            List<String> about = new ArrayList<>(this.lines(player, preset ? "ed-preset-lore" : "ed-trader-lore", "%count%", String.valueOf(offers.size())));
            about.addAll(1, this.lines(player, "ed-id", "%id%", key[0]));
            menu.set(Auction.INNER[i], Menu.item(preset ? Material.EMERALD : Material.VILLAGER_SPAWN_EGG, traders.nameIn(key[0], preset, player), about),
                    click -> this.offers(click.player(), key[0], preset, 0));
        }
        menu.open(player);
    }

    List<String> npcLore(Player player, Traders.Trader npc) {
        List<String> lore = new ArrayList<>(this.lines(player, "ed-npc-lore", "%what%", npc.shop.isEmpty() ? npc.mode.equals("shop") ? Text.strip(this.text(player, "ed-npc-own-lore"))
                : npc.action.isEmpty() ? npc.mode : npc.action
                : Text.strip(this.plugin.extras().traders().nameIn(npc.shop, true, player)), "%where%", where(npc)));
        lore.addAll(Math.min(2, lore.size()), this.lines(player, "ed-id", "%id%", npc.id));
        if (npc.location != null && npc.location.getWorld() != null) {
            lore.add(Math.max(0, lore.size() - 1), this.far(player, distance(player, npc.location.getWorld().getName(), npc.location.getX(), npc.location.getY(), npc.location.getZ())));
        }
        return lore;
    }

    static String where(Traders.Trader trader) {
        org.bukkit.Location at = trader.location;
        return at == null || at.getWorld() == null ? "-" : at.getWorld().getName() + " " + at.getBlockX() + " " + at.getBlockY() + " " + at.getBlockZ();
    }

    /** 1.5.4: удалить поставленного торговца — Shift+клик. / Delete a placed trader with Shift+click. */
    private void deleteButton(Player player, Menu menu, int slot, String id) {
        Traders.Trader trader = this.plugin.extras().traders().get(id);
        if (trader == null) {
            return;
        }
        // 1.5.6: телепорт к жителю / teleport to the villager
        if (trader.location != null && trader.location.getWorld() != null) {
            menu.set(slot - 2 == 4 ? 2 : slot - 2, Menu.item(Material.ENDER_PEARL, this.text(player, "ed-tp"), this.lines(player, "ed-tp-lore", "%where%", where(trader))), click -> {
                click.player().closeInventory();
                Actions.visit(this.plugin, click.player(), trader.location, 2);
            });
        }
        menu.set(slot - 2 == 4 ? 3 : slot - 1, Menu.item(Material.PISTON, this.text(player, "ed-holo-move"), this.lines(player, "ed-holo-move-lore")), click -> {
            if (click.shift() && this.plugin.extras().traders().get(id) == trader) {
                click.player().closeInventory();
                this.plugin.extras().traders().moveHere(click.player(), trader);
                this.plugin.lang().send(click.player(), "trader-moved", "%name%", id);
            }
        });
        menu.set(slot, Menu.item(Material.LAVA_BUCKET, this.text(player, "ed-trader-delete"), this.lines(player, "ed-trader-delete-lore", "%where%", where(trader))), click -> {
            if (click.shift() && this.plugin.extras().traders().get(id) == trader) {
                this.plugin.lang().send(click.player(), "trader-deleted", "%name%", id);
                this.plugin.extras().traders().delete(click.player(), id);
                // из карточки: её больше нет, она сама закроется или вернёт в свой список / from the card: it is gone and closes itself or leads to its list
                this.leaveGoods(click.player());
            }
        });
    }

    /** Товары открыли из карточки жителя — «Назад» ведёт в неё. / The goods were opened from a villager's card — Back leads to it. */
    private final Map<java.util.UUID, Consumer<Player>> goodsBack = new java.util.concurrent.ConcurrentHashMap<>();

    void goods(Player player, String id, boolean preset, Consumer<Player> card) {
        this.goodsBack.put(player.getUniqueId(), card);
        this.offers(player, id, preset, 0);
    }

    private void leaveGoods(Player player) {
        Consumer<Player> card = this.goodsBack.remove(player.getUniqueId());
        if (card == null) {
            this.traders(player, 0);
        } else {
            card.accept(player);
        }
    }

    void offers(Player player, String id, boolean preset, int page) {
        Traders traders = this.plugin.extras().traders();
        List<Traders.Offer> offers = traders.offersOf(id, preset);
        if (offers == null) {
            this.leaveGoods(player);
            return;
        }
        int at = page(page, offers.size());
        Menu menu = this.list(player, Menu.fit(this.text(player, "ed-offers-title", "%name%", Text.strip(traders.nameIn(id, preset, player)))), at, pages(offers.size()),
                next -> this.offers(player, id, preset, next), this::leaveGoods);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < offers.size(); i++) {
            Traders.Offer offer = offers.get(at * Auction.INNER.length + i);
            menu.set(Auction.INNER[i], this.offerIcon(player, offer, "ed-offer-lore"), click -> {
                if (click.right() && click.shift()) {
                    offers.remove(offer);
                    traders.edited(id, preset, true);
                    this.offers(click.player(), id, preset, at);
                } else {
                    this.offer(click.player(), id, preset, offer, at);
                }
            });
        }
        if (preset) {
            menu.set(6, Menu.item(Material.SHIELD, this.text(player, "ed-trader-stock"), this.lines(player, "ed-trader-stock-lore")), null);
        } else {
            this.deleteButton(player, menu, 6, id);
            menu.set(5, Menu.item(Material.VILLAGER_SPAWN_EGG, this.text(player, "ed-tr-card"), this.lines(player, "ed-tr-card-lore")), click -> {
                Consumer<Player> card = this.goodsBack.remove(click.player().getUniqueId());
                if (card != null) {
                    card.accept(click.player());
                } else {
                    this.placed.trader(click.player(), id, 0, who -> this.traders(who, 0));
                }
            });
        }
        menu.set(4, Menu.item(Material.LIME_DYE, this.text(player, "ed-add-hand"), this.lines(player, "ed-add-hand-lore")), click -> {
            ItemStack hand = click.player().getInventory().getItemInMainHand();
            if (hand.getType().isAir()) {
                this.plugin.lang().send(click.player(), "ah-empty-hand");
                return;
            }
            Traders.Offer offer = new Traders.Offer();
            offer.item = DupeWatch.clean(hand.clone());
            offer.missing = "";
            offer.item.setAmount(1);
            offer.amount = hand.getAmount();
            BigDecimal worth = this.plugin.extras().sell().price(hand.getType(), this.plugin.service().groupOf(player.getUniqueId()));
            // цена сразу разумная: вдвое дороже /sell / a sane price at once: twice the /sell price
            offer.buy = worth == null ? BigDecimal.TEN : worth.multiply(BigDecimal.valueOf(2L * offer.amount)).setScale(2, java.math.RoundingMode.UP);
            offers.add(offer);
            traders.edited(id, preset, false);
            this.offer(click.player(), id, preset, offer, Integer.MAX_VALUE);
        });
        menu.open(player);
    }

    private ItemStack offerIcon(Player player, Traders.Offer offer, String key) {
        ItemStack icon = offer.item.clone();
        icon.setAmount(Math.max(1, Math.min(icon.getMaxStackSize(), offer.amount)));
        ItemMeta meta = icon.getItemMeta();
        if (meta != null) {
            if (!offer.missing.isEmpty()) {
                meta.setDisplayName("§c" + offer.missing);
            }
            meta.setLore(this.lines(player, key, "%amount%", String.valueOf(offer.amount), "%buy%", this.amount(player, offer.buy), "%sell%", this.amount(player, offer.sell),
                    "%stock%", offer.stock < 0 ? "∞" : String.valueOf(offer.stock), "%limit%", offer.dailyLimit <= 0 ? "∞" : String.valueOf(offer.dailyLimit)));
            icon.setItemMeta(meta);
        }
        return icon;
    }

    private String amount(Player player, BigDecimal price) {
        return price.signum() <= 0 ? this.text(player, "ed-off") : price.stripTrailingZeros().toPlainString();
    }

    private void offer(Player player, String id, boolean preset, Traders.Offer offer, int back) {
        Traders traders = this.plugin.extras().traders();
        Menu menu = new Menu(4, this.text(player, "ed-offers-title", "%name%", id));
        menu.set(4, this.offerIcon(player, offer, "ed-offer-info"), null);
        Runnable again = () -> {
            traders.edited(id, preset, false);
            this.offer(player, id, preset, offer, back);
        };
        menu.set(10, Menu.item(Material.LIME_DYE, this.text(player, "ed-offer-buy", "%value%", this.amount(player, offer.buy)), this.lines(player, "ed-click-number")),
                click -> this.number(player, offer.buy, value -> offer.buy = value, again));
        menu.set(11, Menu.item(Material.GOLD_NUGGET, this.text(player, "ed-offer-sell", "%value%", this.amount(player, offer.sell)), this.lines(player, "ed-click-number")),
                click -> this.number(player, offer.sell, value -> offer.sell = value, again));
        menu.set(12, Menu.item(Material.CHEST, this.text(player, "ed-offer-amount", "%value%", String.valueOf(offer.amount)), this.lines(player, "ed-click-number")),
                click -> this.number(player, BigDecimal.valueOf(offer.amount), value -> offer.amount = Math.max(1, Math.min(2304, value.intValue())), again));
        menu.set(13, Menu.item(Material.BARREL, this.text(player, "ed-offer-stock", "%value%", offer.stock < 0 ? "∞" : String.valueOf(offer.stock)),
                this.lines(player, "ed-click-zero")), click -> this.number(player, BigDecimal.valueOf(offer.stock), value -> offer.stock = value.signum() == 0 ? -1 : value.intValue(), again));
        menu.set(14, Menu.item(Material.CLOCK, this.text(player, "ed-offer-restock", "%value%", String.valueOf(offer.restockMinutes)), this.lines(player, "ed-click-number")),
                click -> this.number(player, BigDecimal.valueOf(offer.restockMinutes), value -> offer.restockMinutes = Math.max(1, value.intValue()), again));
        menu.set(15, Menu.item(Material.PLAYER_HEAD, this.text(player, "ed-offer-limit", "%value%", offer.dailyLimit <= 0 ? "∞" : String.valueOf(offer.dailyLimit)),
                this.lines(player, "ed-click-zero")), click -> this.number(player, BigDecimal.valueOf(offer.dailyLimit), value -> offer.dailyLimit = value.intValue(), again));
        menu.set(16, Menu.item(Material.NAME_TAG, this.text(player, "ed-permission", "%value%", offer.permission.isEmpty() ? "-" : offer.permission),
                this.linesBack(player, "ed-permission-lore")), click -> {
            if (click.right()) {
                offer.permission = this.swap("offer:" + id + ":" + preset + ":" + System.identityHashCode(offer), offer.permission, "", "");
                again.run();
            } else {
                this.ask(player, "ed-ask-text", input -> {
                    offer.permission = input;
                    again.run();
                });
            }
        });
        menu.set(27, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.offers(click.player(), id, preset, back));
        menu.set(35, Menu.item(Material.LAVA_BUCKET, this.text(player, "ed-delete"), this.lines(player, "ed-delete-lore")), click -> {
            if (click.shift()) {
                List<Traders.Offer> offers = traders.offersOf(id, preset);
                if (offers != null) {
                    offers.remove(offer);
                }
                traders.edited(id, preset, true);
                this.offers(click.player(), id, preset, back);
            }
        });
        menu.open(player);
    }

    private void number(Player player, BigDecimal now, Consumer<BigDecimal> action, Runnable after) {
        this.ask(player, "ed-ask-number", input -> {
            BigDecimal value = input.equals("0") ? BigDecimal.ZERO : Money.parse(input);
            if (value == null || value.signum() < 0) {
                this.plugin.lang().send(player, "invalid-amount", "%input%", input);
            } else {
                action.accept(value);
            }
            after.run();
        }, "%now%", now.stripTrailingZeros().toPlainString());
    }

    /** 1.6.0: откуда зашли в киты и цены: из магазина карты «Назад» ведёт туда. / Where kits and prices were opened from: from a map's shop Back leads there. */
    private final java.util.Map<java.util.UUID, Consumer<Player>> from = new java.util.concurrent.ConcurrentHashMap<>();

    private void leave(Player player) {
        Consumer<Player> back = this.from.remove(player.getUniqueId());
        if (back == null) {
            this.open(player);
        } else {
            back.accept(player);
        }
    }

    void kits(Player player, Consumer<Player> back) {
        this.from.put(player.getUniqueId(), back);
        this.kits(player, 0);
    }

    void prices(Player player, Consumer<Player> back) {
        this.from.put(player.getUniqueId(), back);
        this.prices(player, 0, "", null);
    }

    // ------------------------------------------------------------------ kits

    private void kits(Player player, int page) {
        JoinKits kits = this.plugin.extras().joinKits();
        List<String> ids = kits.ids();
        int at = page(page, ids.size());
        Menu menu = this.list(player, this.text(player, "ed-kits"), at, pages(ids.size()), next -> this.kits(player, next), this::leave);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < ids.size(); i++) {
            String id = ids.get(at * Auction.INNER.length + i);
            ConfigurationSection kit = kits.kit(id);
            ConfigurationSection items = kit.getConfigurationSection("items");
            menu.set(Auction.INNER[i], Menu.item(kit.getBoolean("enabled", true) ? kits.iconOf(id) : Material.GRAY_DYE, kits.nameIn(id, this.plugin.lang().languageOf(player)),
                    this.kitLore(player, kit, items == null ? 0 : items.getKeys(false).size())), click -> this.kit(click.player(), id));
        }
        menu.set(4, Menu.item(Material.LIME_DYE, this.text(player, "ed-kit-new"), this.lines(player, "ed-kit-new-lore")), click -> this.ask(click.player(), "ed-ask-text", input -> {
            String id = input.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "_");
            if (kits.kit(id) == null) {
                ConfigurationSection kit = kits.create(id);
                kit.set("enabled", true);
                kit.set("name", "&e" + input);
                kit.set("on-join", false);
                kit.set("claim", true);
                kit.set("repeat-hours", 24);
                kit.set("worlds", List.of("*"));
                kits.store();
            }
            this.kit(player, id);
        }));
        menu.open(player);
    }

    /** 1.5.4: цена словами: «бесплатно» или «90 ♦». / The price in words. */
    private String money(Player player, ConfigurationSection kit, String price, String currency) {
        double value = kit.getDouble(price, 0);
        if (value <= 0) {
            return this.text(player, "ed-kit-price-free");
        }
        String id = kit.getString(currency, "");
        com.igrobar.ibeconomy.currency.Currency money = id == null || id.isBlank() ? null : this.plugin.service().currencyManager().get(id);
        money = money == null ? this.plugin.service().currencyManager().primary() : money;
        return Text.color("&f") + money.format(BigDecimal.valueOf(value));
    }

    private List<String> kitLore(Player player, ConfigurationSection kit, int count) {
        List<String> lore = new ArrayList<>(this.lines(player, "ed-kit-lore", "%count%", String.valueOf(count),
                "%price%", this.money(player, kit, "price", "currency"), "%hours%", kit.getString("repeat-hours", "0")));
        List<String> more = new ArrayList<>();
        if (kit.getDouble("instant-price", 0) > 0) {
            more.addAll(this.lines(player, "ed-kit-line-instant", "%price%", this.money(player, kit, "instant-price", "instant-currency")));
        }
        String rank = kit.getString("rank", "");
        if (rank != null && !rank.isBlank()) {
            String name = this.text(player, "rank-" + rank);
            more.addAll(this.lines(player, "ed-kit-line-rank", "%rank%", this.text(player, "ed-kit-rank-up", "%rank%", name.startsWith("rank-") ? rank : name)));
        }
        if (this.plugin.extras().joinKits().stock(kit.getName())) {
            more.addAll(this.lines(player, "ed-kit-line-stock"));
        }
        more.addAll(this.lines(player, "ed-id", "%id%", kit.getName()));
        lore.addAll(Math.min(3, lore.size()), more);
        return lore;
    }

    private void toggle(Player player, Menu menu, int slot, ConfigurationSection kit, String key, boolean fallback, String title) {
        boolean on = kit.getBoolean(key, fallback);
        menu.set(slot, Menu.item(on ? Material.LIME_DYE : Material.GRAY_DYE, this.text(player, title, "%value%", this.text(player, on ? "ed-on" : "ed-off")),
                this.lines(player, "ed-click-toggle")), click -> {
            kit.set(key, !on);
            this.plugin.extras().joinKits().store();
            this.kit(click.player(), kit.getName());
        });
    }

    private void kit(Player player, String id) {
        JoinKits kits = this.plugin.extras().joinKits();
        ConfigurationSection kit = kits.kit(id);
        if (kit == null) {
            this.kits(player, 0);
            return;
        }
        Menu menu = new Menu(6, Menu.fit(this.text(player, "ed-offers-title", "%name%", Text.strip(kits.nameIn(id, this.plugin.lang().languageOf(player))))));
        ConfigurationSection items = kit.getConfigurationSection("items");
        int slot = 0;
        if (items != null) {
            for (String key : items.getKeys(false)) {
                ConfigurationSection item = items.getConfigurationSection(key);
                ItemStack icon = item == null || slot >= 36 ? null : kits.item(player, item);
                if (icon == null) {
                    continue;
                }
                ItemMeta meta = icon.getItemMeta();
                if (meta != null) {
                    List<String> lore = meta.getLore() == null ? new ArrayList<>() : new ArrayList<>(meta.getLore());
                    lore.addAll(this.lines(player, "cle-piece-lore"));
                    meta.setLore(lore);
                    icon.setItemMeta(meta);
                }
                int amount = icon.getAmount();
                menu.set(slot++, icon, click -> {
                    if (click.right() && click.shift()) {
                        items.set(key, null);
                    } else if (click.shift()) {
                        this.ask(player, "ed-ask-number", input -> {
                            kits.amount(item, (int) Math.max(1, Math.min(64, Feature.number(input, amount))));
                            kits.store();
                            this.kit(player, id);
                        }, "%now%", String.valueOf(amount));
                        return;
                    } else {
                        kits.amount(item, amount + (click.right() ? -1 : 1));
                    }
                    kits.store();
                    this.kit(click.player(), id);
                });
            }
        }
        this.toggle(player, menu, 36, kit, "enabled", true, "ed-kit-enabled");
        this.toggle(player, menu, 37, kit, "on-join", true, "ed-kit-join");
        this.toggle(player, menu, 38, kit, "claim", true, "ed-kit-claim");
        this.toggle(player, menu, 39, kit, "per-map", false, "ed-kit-map");
        Runnable again = () -> {
            kits.store();
            this.kit(player, id);
        };
        menu.set(41, Menu.item(Material.GOLD_INGOT, this.text(player, "ed-kit-price", "%value%", this.money(player, kit, "price", "currency")),
                this.lines(player, "ed-kit-price-lore")), click -> this.ask(player, "ed-ask-cost", input -> {
            CommandCosts.Cost cost = this.plugin.extras().commandCosts().parse(input);
            if (cost == null) {
                this.plugin.lang().send(player, "invalid-amount", "%input%", input);
            } else {
                kit.set("price", cost.amount().doubleValue());
                kit.set("currency", input.contains(" ") ? cost.currency().id() : null);
            }
            again.run();
        }));
        menu.set(40, Menu.item(Material.EMERALD, this.text(player, "ed-kit-instant", "%value%", kit.getDouble("instant-price", 0) > 0 ? this.money(player, kit, "instant-price", "instant-currency") : "-"),
                this.lines(player, "ed-kit-instant-lore")), click -> this.ask(player, "ed-ask-cost", input -> {
            CommandCosts.Cost cost = this.plugin.extras().commandCosts().parse(input);
            if (cost != null) {
                kit.set("instant-price", cost.amount().doubleValue());
                kit.set("instant-currency", cost.currency().id());
            } else if (input.trim().equals("0")) {
                kit.set("instant-price", null);
                kit.set("instant-currency", null);
            } else {
                this.plugin.lang().send(player, "invalid-amount", "%input%", input);
            }
            again.run();
        }));
        menu.set(42, Menu.item(Material.CLOCK, this.text(player, "ed-kit-hours", "%value%", kit.getString("repeat-hours", "0")), this.lines(player, "ed-kit-hours-lore")),
                click -> this.ask(player, "ed-ask-number", input -> {
                    try {
                        kit.set("repeat-hours", Double.parseDouble(input.replace(',', '.')));
                    } catch (NumberFormatException exception) {
                        this.plugin.lang().send(player, "invalid-amount", "%input%", input);
                    }
                    again.run();
                }, "%now%", kit.getString("repeat-hours", "0")));
        // 1.5.4: привилегия (группа LuckPerms), с которой кит доступен / the privilege (LuckPerms group) the kit comes with
        Ranks ranks = this.plugin.extras().ranks();
        String wanted = kit.getString("rank", "") == null ? "" : kit.getString("rank", "");
        Ranks.Rank rank = ranks.all().stream().filter(one -> one.id().equalsIgnoreCase(wanted) || one.group().equalsIgnoreCase(wanted)).findFirst().orElse(null);
        String rankName = wanted.isBlank() ? this.text(player, "ed-kit-rank-all") : this.text(player, "ed-kit-rank-up", "%rank%",
                rank == null ? wanted : Text.strip(ranks.nameOf(rank, this.plugin.lang().languageOf(player))) + " (" + rank.group() + ")");
        menu.set(44, Menu.item(rank == null ? Material.GOLDEN_HELMET : rank.icon(), this.text(player, "ed-kit-rank", "%value%", rankName),
                this.linesBack(player, "ed-kit-rank-lore")), click -> {
            List<Ranks.Rank> all = new ArrayList<>(ranks.all());
            int next = rank == null ? 0 : all.indexOf(rank) + 1;
            if (click.right()) {
                String back = this.swap("kit-rank:" + id, wanted, "", "");
                kit.set("rank", back.isEmpty() ? null : back);
                again.run();
                return;
            }
            kit.set("rank", next >= all.size() ? null : all.get(next).id());
            again.run();
        });
        String permission = kit.getString("permission", "");
        menu.set(43, Menu.item(Material.NAME_TAG, this.text(player, "ed-permission", "%value%", permission == null || permission.isEmpty() ? "-" : permission),
                this.linesBack(player, "ed-kit-permission-lore")), click -> {
            if (click.right()) {
                kit.set("permission", this.swap("kit-permission:" + id, permission, "", ""));
                again.run();
            } else {
                this.ask(player, "ed-ask-text", input -> {
                    kit.set("permission", input);
                    again.run();
                });
            }
        });
        menu.set(45, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.kits(click.player(), 0));
        // 1.5.1: клик по вещи в своём инвентаре добавляет её в набор / a click on an item in the own inventory adds it to the kit
        menu.set(48, Menu.item(Material.KNOWLEDGE_BOOK, this.text(player, "ah-help-title"), this.lines(player, "ed-kit-hand-lore")), null);
        menu.onInventory(item -> {
            ConfigurationSection now = kit.getConfigurationSection("items");
            if (now != null && now.getKeys(false).size() >= 36) {
                this.plugin.lang().send(player, "ed-kit-full");
                return;
            }
            kits.addItem(kit, item, -1);
            again.run();
        });
        menu.set(49, Menu.item(Material.PLAYER_HEAD, this.text(player, "ed-kit-inventory"), this.lines(player, "ed-kit-inventory-lore")), click -> {
            if (!click.shift()) {
                return;
            }
            kit.set("items", null);
            ItemStack[] contents = player.getInventory().getContents();
            for (int i = 0; i < contents.length; i++) {
                if (contents[i] != null && !contents[i].getType().isAir()) {
                    kits.addItem(kit, contents[i], i);
                }
            }
            again.run();
        });
        if (kits.stock(id)) {
            menu.set(53, Menu.item(Material.SHIELD, this.text(player, "ed-kit-stock"), this.lines(player, "ed-kit-stock-lore")), null);
            menu.open(player);
            return;
        }
        menu.set(53, Menu.item(Material.LAVA_BUCKET, this.text(player, "ed-delete"), this.lines(player, "ed-delete-lore")), click -> {
            if (click.shift()) {
                kits.delete(id);
                this.kits(click.player(), 0);
            }
        });
        menu.open(player);
    }

    // ------------------------------------------------------------------ exchange-market.yml

    private void market(Player player, int page) {
        Market market = this.plugin.extras().market();
        List<Market.Good> goods = new ArrayList<>(market.goods().values());
        goods.sort(java.util.Comparator.comparing(good -> good.material().name()));
        int at = page(page, goods.size());
        String group = this.plugin.service().groupOf(player.getUniqueId());
        Menu menu = this.list(player, this.text(player, "ed-market"), at, pages(goods.size()), next -> this.market(player, next), this::open);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < goods.size(); i++) {
            Market.Good good = goods.get(at * Auction.INNER.length + i);
            BigDecimal base = market.base(good, group);
            menu.set(Auction.INNER[i], Menu.item(good.material(), Text.color("&e") + Auction.itemName(new ItemStack(good.material())),
                    this.lines(player, "ed-good-lore", "%price%", (base == null ? "-" : market.currency().format(base)) + (good.base() == null ? " (auto)" : ""))), click -> {
                if (click.right()) {
                    if (click.shift() && this.write(player, "exchange-market.yml", null, "goods", good.material().name())) {
                        this.reload(market);
                        this.market(player, at);
                    }
                    return;
                }
                this.ask(player, "ed-ask-good", input -> {
                    BigDecimal value = Money.parse(input);
                    if (!input.equalsIgnoreCase("auto") && (value == null || value.signum() <= 0)) {
                        this.plugin.lang().send(player, "invalid-amount", "%input%", input);
                    } else {
                        String rendered = value == null ? "auto" : value.toPlainString();
                        boolean section = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(market.goodsFile())
                                .isConfigurationSection("goods." + good.material().name());
                        if (section ? this.write(player, "exchange-market.yml", rendered, "goods", good.material().name(), "price")
                                : this.write(player, "exchange-market.yml", rendered, "goods", good.material().name())) {
                            this.reload(market);
                        }
                    }
                    this.market(player, at);
                });
            });
        }
        boolean floor = this.plugin.getConfig().getBoolean("market.shop-floor", true);
        menu.set(3, this.placed.item(player, floor ? Material.LIME_DYE : Material.GRAY_DYE, floor ? "ed-shop-floor-on" : "ed-shop-floor-off"), click -> {
            if (this.write(player, "config.yml", String.valueOf(!floor), "market", "shop-floor")) {
                this.plugin.reload();
            }
            this.market(player, at);
        });
        menu.set(4, Menu.item(Material.LIME_DYE, this.text(player, "ed-add-hand"), this.lines(player, "ed-good-hand-lore")), click -> {
            Material material = player.getInventory().getItemInMainHand().getType();
            if (material.isAir()) {
                this.plugin.lang().send(player, "ah-empty-hand");
            } else if (!market.goods().containsKey(material) && this.write(player, "exchange-market.yml", "auto", "goods", material.name())) {
                this.reload(market);
                this.market(player, at);
            }
        });
        menu.open(player);
    }

    // ------------------------------------------------------------------ command-costs

    private void commands(Player player, int page) {
        ConfigurationSection section = this.plugin.getConfig().getConfigurationSection("command-costs.commands");
        List<String> names = section == null ? List.of() : new ArrayList<>(section.getKeys(false));
        CommandCosts costs = this.plugin.extras().commandCosts();
        int at = page(page, names.size());
        Menu menu = this.list(player, this.text(player, "ed-commands"), at, pages(names.size()), next -> this.commands(player, next), this::open);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < names.size(); i++) {
            String name = names.get(at * Auction.INNER.length + i);
            CommandCosts.Cost cost = costs.parse(section.getString(name));
            boolean paid = cost != null && cost.amount().signum() > 0;
            menu.set(Auction.INNER[i], Menu.item(paid ? Material.GOLD_NUGGET : Material.MAP, Text.color("&e/") + name,
                    this.linesBack(player, "ed-command-lore", "%price%", paid ? cost.currency().format(cost.amount()) : this.text(player, "ed-free"))), click -> {
                if (click.right()) {
                    this.cost(player, name, this.swap("cost:" + name, paid ? section.getString(name) : "0", "0", "0"));
                    this.commands(player, at);
                    return;
                }
                this.ask(player, "ed-ask-cost", input -> {
                    if (costs.parse(input) == null) {
                        this.plugin.lang().send(player, "invalid-amount", "%input%", input);
                    } else {
                        this.cost(player, name, input);
                    }
                    this.commands(player, at);
                });
            });
        }
        menu.set(4, Menu.item(Material.LIME_DYE, this.text(player, "ed-command-new"), this.lines(player, "ed-command-new-lore")), click -> this.ask(player, "ed-ask-command", input -> {
            // «kit vip 5 rubies»: цена — с первого числа / the price starts at the first number
            java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("^/?([^0-9][^=]*?)\\s+([0-9][^\\s]*(?:\\s+\\S+)?)$").matcher(input.trim());
            if (!matcher.matches() || costs.parse(matcher.group(2)) == null) {
                this.plugin.lang().send(player, "invalid-amount", "%input%", input);
            } else {
                this.cost(player, matcher.group(1).toLowerCase(Locale.ROOT), matcher.group(2));
            }
            this.commands(player, at);
        }));
        menu.open(player);
    }

    private void cost(Player player, String name, String price) {
        if (this.write(player, "config.yml", price.matches("[0-9.]+") ? price : ConfigEdit.quote(price), "command-costs", "commands", name)) {
            this.plugin.reloadConfig();
            this.reload(this.plugin.extras().commandCosts());
        }
    }

    // ------------------------------------------------------------------ features

    /** Функции с выключателем enabled в config.yml. / Features with an enabled switch in config.yml. */
    List<Feature> switches() {
        List<Feature> all = new ArrayList<>();
        for (Feature feature : this.plugin.extras().all()) {
            if (feature.ownFile() != null) {
                all.add(feature); // 1.5.4: выключатель в своём файле / the switch is in its own file
                continue;
            }
            if (this.plugin.getConfig().isConfigurationSection(feature.path()) && this.plugin.getConfig().isBoolean(feature.path() + ".enabled")) {
                all.add(feature);
                if (feature.path().equals("private-blocks")) {
                    all.addAll(this.privateMaps());
                }
                if (feature.path().equals("clan-system")) {
                    for (String part : ClanSystem.PARTS) {
                        all.add(new ClanPart(this.plugin, part));
                    }
                }
            }
        }
        return all;
    }

    /** 1.5.2: выключатель приватов одной карты (private-blocks.maps.<карта>.enabled). / The privates switch of one map. */
    private static final class PrivateMap extends Feature {
        private final String map;

        PrivateMap(IBEconomy plugin, String map) {
            super(plugin);
            this.map = map;
            this.load(plugin.getConfig());
        }

        @Override
        protected String path() {
            return "private-blocks.maps." + this.map;
        }

        @Override
        protected boolean enabledByDefault() {
            return true;
        }

        /** Миры карты; которых нет на сервере — красным. / The map's worlds; missing ones in red. */
        String worlds() {
            return String.join("&7, ", this.config.getStringList("worlds").stream().map(world -> (this.known(world) ? "&f" : "&c") + world).toList());
        }

        boolean missing() {
            return this.network() == null && this.config.getStringList("worlds").stream().noneMatch(this::known);
        }

        private boolean known(String world) {
            return this.network() != null || org.bukkit.Bukkit.getWorlds().stream().anyMatch(one -> one.getName().equalsIgnoreCase(world));
        }

        String title() {
            return this.map.substring(0, 1).toUpperCase(Locale.ROOT) + this.map.substring(1);
        }
    }

    /** 1.5.3: выключатель части кланов (clan-system.<часть>.enabled). / The switch of a clan part. */
    private static final class ClanPart extends Feature {
        private final String part;

        ClanPart(IBEconomy plugin, String part) {
            super(plugin);
            this.part = part;
            this.load(plugin.getConfig());
        }

        @Override
        protected String path() {
            return "clan-system." + this.part;
        }

        @Override
        protected boolean enabledByDefault() {
            return true;
        }

        @Override
        protected boolean enabledWithoutSection() {
            return true;
        }
    }

    private List<Feature> privateMaps() {
        List<Feature> all = new ArrayList<>();
        org.bukkit.configuration.ConfigurationSection maps = this.plugin.getConfig().getConfigurationSection("private-blocks.maps");
        for (String map : maps == null ? java.util.Set.<String>of() : maps.getKeys(false)) {
            if (!map.isEmpty() && maps.isConfigurationSection(map)) {
                all.add(new PrivateMap(this.plugin, map));
            }
        }
        return all;
    }

    /** Ключ названия функции. / The name key of a feature. */
    private static String nameKey(Feature feature) {
        return feature instanceof PrivateMap ? "feat-private-map" : "feat-" + feature.path().replace('.', '-');
    }

    /** {раздел, включена, ключ названия} — для веб-панели. / {section, on, name key} — for the web panel. */
    public List<String[]> switchable() {
        return this.switches().stream().map(feature -> new String[] {feature.path(), String.valueOf(feature.enabled()), nameKey(feature)}).toList();
    }

    /** Свой значок у каждой функции, без повторов. / Every feature has its own icon, no repeats. */
    static String featureIcon(String path) {
        return switch (path) {
            case "achievements" -> "GOLDEN_HELMET";
            case "alt-protection" -> "SPYGLASS";
            case "auction" -> "ANVIL";
            case "auto-balance" -> "COMPARATOR";
            case "bedrock-menus" -> "BEDROCK";
            case "boosters" -> "EXPERIENCE_BOTTLE";
            case "bounty" -> "SKELETON_SKULL";
            case "cases" -> "ENDER_CHEST";
            case "casino" -> "GOLD_NUGGET";
            case "clan-system" -> "SHIELD";
            case "clans" -> "CHAIN";
            case "clan-system.base" -> "LODESTONE";
            case "clan-system.tasks" -> "SCAFFOLDING";
            case "clan-system.boosters" -> "BLAZE_POWDER";
            case "clan-system.salaries" -> "RAW_GOLD";
            case "clan-system.alliances" -> "PINK_BANNER";
            case "clan-system.wars" -> "CROSSBOW";
            case "clan-system.points" -> "LIGHTNING_ROD";
            case "coins" -> "SUNFLOWER";
            case "collections" -> "ITEM_FRAME";
            case "command-costs" -> "COMMAND_BLOCK";
            case "contracts" -> "LECTERN";
            case "custom-menus" -> "BOOK";
            case "daily" -> "CHEST";
            case "daily-report" -> "PAPER";
            case "death-loss" -> "WITHER_ROSE";
            case "discord-bot" -> "NOTE_BLOCK";
            case "donation-shop" -> "PURPLE_SHULKER_BOX";
            case "donations" -> "AMETHYST_SHARD";
            case "dupe-watch" -> "OBSERVER";
            case "earnings" -> "IRON_SWORD";
            case "economy-events" -> "FIREWORK_ROCKET";
            case "donation-shop.gifts" -> "CAKE";
            case "holograms" -> "END_CRYSTAL";
            case "inactive-tax" -> "COBWEB";
            case "income-tax" -> "SHEARS";
            case "insurance" -> "TOTEM_OF_UNDYING";
            case "server-shop" -> "BARREL";
            case "ranks" -> "DIAMOND";
            case "stickers" -> "NAME_TAG";
            case "zones" -> "OAK_LOG";
            case "buyer" -> "HOPPER";
            case "win-screen" -> "FIREWORK_ROCKET";
            case "tops-menu" -> "FEATHER";
            case "quest-npcs" -> "WRITABLE_BOOK";
            case "newbie-path" -> "FILLED_MAP";
            case "personal-storage" -> "ENDER_CHEST";
            case "smith" -> "ANVIL";
            case "item-transfer" -> "OAK_CHEST_BOAT";
            case "combat" -> "DIAMOND_SWORD";
            case "arenas" -> "IRON_AXE";
            case "duels" -> "GOLDEN_SWORD";
            case "airdrop" -> "CHEST_MINECART";
            case "secret-trader" -> "WANDERING_TRADER_SPAWN_EGG";
            case "contests" -> "GOLDEN_HOE";
            case "boss" -> "WITHER_SKELETON_SKULL";
            case "courier" -> "LEATHER_BOOTS";
            case "battleitems" -> "NETHERITE_SWORD";
            case "map-events" -> "BEACON";
            case "announce" -> "BELL";
            case "drinks" -> "HONEY_BOTTLE";
            case "big-tools" -> "NETHERITE_PICKAXE";
            case "jobs" -> "IRON_PICKAXE";
            case "join-kits" -> "BUNDLE";
            case "auction.live" -> "BELL";
            case "loans" -> "GOLD_INGOT";
            case "lottery" -> "RABBIT_FOOT";
            case "menu" -> "COMPASS";
            case "map-transfer" -> "FILLED_MAP";
            case "market" -> "DIAMOND";
            case "donation-market" -> "AMETHYST_CLUSTER";
            case "player-tops" -> "NETHERITE_SWORD";
            case "top-rewards.activity" -> "GOLDEN_CARROT";
            case "menu-items" -> "NETHER_STAR";
            case "mines" -> "TNT";
            case "my-stats" -> "CLOCK";
            case "notifications" -> "JUKEBOX";
            case "orders" -> "WRITABLE_BOOK";
            case "pay-limit" -> "IRON_BARS";
            case "pay-menu" -> "PLAYER_HEAD";
            case "player-loans" -> "LEAD";
            case "player-shops" -> "GLASS";
            case "private-blocks" -> "DIAMOND_BLOCK";
            case "private-blocks.maps.anarchy" -> "NETHERITE_BLOCK";
            case "private-blocks.maps.survival" -> "GRASS_BLOCK";
            case "promo-codes" -> "NAME_TAG";
            case "public-top" -> "MAP";
            case "quests" -> "KNOWLEDGE_BOOK";
            case "realty" -> "OAK_DOOR";
            case "referrals" -> "PINK_TULIP";
            case "pass" -> "DRAGON_BREATH";
            case "seasons" -> "GOLD_BLOCK";
            case "sell-chests" -> "BARREL";
            case "sell" -> "HOPPER";
            case "server-goals" -> "BEACON";
            case "signs" -> "OAK_SIGN";
            case "stats" -> "REDSTONE_TORCH";
            case "subscriptions" -> "REPEATER";
            case "term-deposits" -> "IRON_DOOR";
            case "top-rewards" -> "DIAMOND_HELMET";
            case "top-statues" -> "ARMOR_STAND";
            case "trade" -> "EMERALD";
            case "traders" -> "VILLAGER_SPAWN_EGG";
            case "treasury" -> "RAW_GOLD_BLOCK";
            case "undo" -> "ENDER_PEARL";
            case "update-check" -> "RECOVERY_COMPASS";
            case "votes" -> "TARGET";
            case "wealth-tax" -> "GOLDEN_APPLE";
            case "web-panel.manage" -> "REDSTONE_LAMP";
            case "join-message" -> "OAK_HANGING_SIGN";
            case "wipe-schedule" -> "LAVA_BUCKET";
            default -> path.startsWith("private-blocks.maps.") ? "MOSS_BLOCK" : "PAPER";
        };
    }

    /** Список функций: название, что делает, раздел конфига, команды. / The feature list: name, what it does, config section, commands. */
    Menu switchList(Player player, int page, IntConsumer open, Consumer<Player> back, java.util.function.Predicate<Feature> value,
            java.util.function.Predicate<Feature> pending, Consumer<Feature> toggle) {
        List<Feature> all = this.switches();
        int at = page(page, all.size());
        Menu menu = this.list(player, this.text(player, "ed-features"), at, pages(all.size()), open, back);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            Feature feature = all.get(at * Auction.INNER.length + i);
            boolean on = value.test(feature);
            String about = feature instanceof PrivateMap map
                    ? this.text(player, "feat-private-map", "%map%", map.title(), "%worlds%", map.worlds()) + (map.missing() ? "\n" + this.text(player, "feat-private-map-missing") : "")
                    : this.text(player, nameKey(feature));
            String[] parts = about.equals(nameKey(feature)) ? new String[] {feature.path()} : about.split("\n");
            List<String> lore = new ArrayList<>(List.of(parts).subList(1, parts.length));
            lore.add(Text.color("&8" + feature.path()));
            lore.add("");
            List<String> names = feature.registered.stream().map(command -> "/" + command.getName()).toList();
            lore.addAll(this.lines(player, "ed-feature-lore", "%value%", this.text(player, on ? "ed-on" : "ed-off"), "%commands%", names.isEmpty() ? "-" : String.join(" ", names)));
            if (pending.test(feature)) {
                lore.addAll(this.lines(player, "setup-feature-pending"));
            }
            // 1.5.1: у каждой функции свой значок; включена — зелёное название и свечение / its own icon; on — a green name and a glow
            ItemStack icon = Menu.item(Menu.material(featureIcon(feature.path()), Material.PAPER), Text.color((on ? "&a✔ " : "&c✖ ") + parts[0]), lore);
            menu.set(Auction.INNER[i], on ? Menu.glow(icon) : icon, click -> toggle.accept(feature));
        }
        return menu;
    }

    private void features(Player player, int page) {
        this.switchList(player, page, next -> this.features(player, next), this::open, Feature::enabled, feature -> false, feature -> {
            boolean on = feature.enabled();
            List<String> path = new ArrayList<>(List.of(feature.path().split("\\.")));
            path.add("enabled");
            boolean own = feature.ownFile() != null;
            if (this.write(player, own ? feature.ownFile() : "config.yml", String.valueOf(!on), own ? new String[] {"enabled"} : path.toArray(new String[0]))) {
                this.plugin.audit(player.getName() + " turned " + feature.path() + (on ? " off" : " on"));
                this.plugin.reload();
            }
            this.features(player, page);
        }).open(player);
    }

}

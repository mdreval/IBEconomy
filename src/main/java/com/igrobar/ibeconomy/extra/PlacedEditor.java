package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.6: всё, что стоит на карте, правится мышкой: голограмма (текст, размер, карта, вид), торговец (имя, подпись, моб), кейсы,
 * шахты и лесопилки; «Что рядом» — всё вокруг админа одним списком. Меняет то же, что и команды.
 * 1.5.6: everything placed on a map, edited with the mouse: a hologram (text, size, map, look), a trader (name, subtitle, mob), cases,
 * mines and sawmills; "Nearby" lists everything around the admin. It changes the same things the commands do.
 */
final class PlacedEditor {
    static final String CASES = "ibeconomy.case.admin";
    static final String MINES = "ibeconomy.mine.admin";
    private static final int[] RADII = {30, 60, 120, 15};
    private static final List<String> PROFESSIONS = List.of("NONE", "ARMORER", "BUTCHER", "CARTOGRAPHER", "CLERIC", "FARMER", "FISHERMAN", "FLETCHER",
            "LEATHERWORKER", "LIBRARIAN", "MASON", "NITWIT", "SHEPHERD", "TOOLSMITH", "WEAPONSMITH");
    private static final List<String> FACES = List.of("player", "vertical", "north", "south", "east", "west", "fixed");
    /** Первые в списке мобов: к жителю возвращаются чаще всего. / First in the list of mobs: people go back to the villager most often. */
    private static final List<String> FIRST_MOBS = List.of("villager", "wandering_trader", "zombie_villager");
    private static final List<String> BIOMES = List.of("PLAINS", "DESERT", "JUNGLE", "SAVANNA", "SNOW", "SWAMP", "TAIGA");
    /** Фон голограммы по кругу. / Hologram backgrounds in turn. */
    private static final List<String> BACKGROUNDS = List.of("default", "none", "#80000000", "#C0000000", "#A0102040", "#A0401010", "#A0104010", "#A0402060");

    private final IBEconomy plugin;
    private final Editor editor;
    /** Кто открыл карточку из «Что рядом» — «Назад» ведёт туда. / Who opened a card from "Nearby" — Back leads there. */
    private final Map<UUID, Integer> nearby = new ConcurrentHashMap<>();
    private final java.util.Set<UUID> direct = ConcurrentHashMap.newKeySet();
    private final Map<UUID, Integer> radius = new ConcurrentHashMap<>();

    final RealtyEditor realty;
    /** Список шахт: all, mine, forest. / The mines list filter. */
    private final Map<UUID, String> mineFilter = new ConcurrentHashMap<>();

    PlacedEditor(IBEconomy plugin, Editor editor) {
        this.plugin = plugin;
        this.editor = editor;
        this.realty = new RealtyEditor(plugin, editor, this);
    }

    // ------------------------------------------------------------------ helpers

    String text(Player player, String key, Object... values) {
        return this.editor.text(player, key, values);
    }

    List<String> lines(Player player, String key, Object... values) {
        return this.editor.lines(player, key, values);
    }

    ItemStack item(Player player, Material icon, String key, Object... values) {
        List<String> lore = new ArrayList<>();
        for (String line : this.lines(player, key + "-lore", values)) {
            // @cycle, @step… — общие подсказки, как кликать / the shared click hints
            if (line.startsWith("@")) {
                if (!line.equals("@again")) {
                    lore.add("");
                }
                lore.addAll(this.lines(player, "ed-click-" + line.substring(1)));
            } else {
                lore.add(line);
            }
        }
        return Menu.item(icon, this.text(player, key, values), lore);
    }

    private String onOff(Player player, boolean on) {
        return this.text(player, on ? "ed-on" : "ed-off");
    }

    private static <T> T next(List<T> list, T now, boolean back) {
        int at = list.indexOf(now);
        return list.get(at < 0 ? 0 : (at + (back ? list.size() - 1 : 1)) % list.size());
    }

    private static String where(World world, double x, double y, double z) {
        return (world == null ? "?" : world.getName()) + " " + (int) Math.floor(x) + " " + (int) Math.floor(y) + " " + (int) Math.floor(z);
    }

    /** Спросить новый текст; старый — кнопкой в чате, чтобы не печатать заново. / Ask for a new text; the old one is a chat button, no need to retype it. */
    void askText(Player player, String key, String old, Consumer<String> action) {
        this.editor.ask(player, key, action);
        if (old.isBlank()) {
            return;
        }
        TextComponent button = new TextComponent(TextComponent.fromLegacyText(this.text(player, "ed-ask-old")));
        button.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, old));
        button.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new net.md_5.bungee.api.chat.hover.content.Text(old)));
        player.spigot().sendMessage(button);
    }

    /** Карточка: рамка, «Назад», «Вернуть». / A card: the frame, Back and undo. */
    Menu card(Player player, String title, Consumer<Player> list, Consumer<Player> again) {
        Menu menu = new Menu(5, Menu.fit(title)).framed();
        menu.set(36, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.back(click.player(), list));
        this.undoButton(player, menu, 40, again);
        return menu;
    }

    void back(Player player, Consumer<Player> list) {
        Integer page = this.nearby.get(player.getUniqueId());
        if (page != null) {
            this.near(player, page);
        } else {
            list.accept(player);
        }
    }

    /** Открыли обычный список — «Назад» снова ведёт в него. / An ordinary list was opened — Back leads to it again. */
    void leaveNear(Player player) {
        this.nearby.remove(player.getUniqueId());
        this.direct.remove(player.getUniqueId());
    }

    /** Карточку открыли прямо в мире, Shift+правый клик: списка за ней нет. / The card was opened right in the world with Shift+right click: there is no list behind it. */
    void fromWorld(Player player) {
        this.leaveNear(player);
        this.direct.add(player.getUniqueId());
    }

    /** Того, что было в карточке, больше нет: открыли в мире — окно закрывается, из списка — снова список. / The thing is gone: opened in the world — the window closes, from a list — the list again. */
    void gone(Player player, Consumer<Player> list) {
        if (this.direct.remove(player.getUniqueId())) {
            player.closeInventory();
        } else {
            this.back(player, list);
        }
    }

    /** Левый клик — шаг назад, правый — шаг вперёд. / Left click — a step back, right click — a step forward. */
    void undoButton(Player player, Menu menu, int slot, Consumer<Player> again) {
        List<EditorUndo.Step> steps = this.editor.undo().last(player);
        List<EditorUndo.Step> next = this.editor.undo().next(player);
        List<String> lore = new ArrayList<>();
        for (int i = 0; i < steps.size() && i < 5; i++) {
            lore.add(Text.color(i == 0 ? "&f▸ " : "&8   ") + Text.strip(this.editor.undo().title(player, steps.get(i))));
        }
        if (!next.isEmpty()) {
            lore.addAll(this.lines(player, "ed-redo-next", "%what%", Text.strip(this.editor.undo().title(player, next.get(0))), "%count%", String.valueOf(next.size())));
        }
        boolean none = steps.isEmpty() && next.isEmpty();
        lore.addAll(this.lines(player, none ? "ed-undo-none" : "ed-undo-lore"));
        menu.set(slot, Menu.item(none ? Material.GRAY_DYE : Material.CLOCK, this.text(player, "ed-undo"), lore), none ? null : click -> {
            if (click.right()) {
                this.editor.undo().redo(click.player());
            } else {
                this.editor.undo().undo(click.player());
            }
            again.accept(click.player());
        });
    }

    void teleport(Player player, Menu menu, int slot, String where, Consumer<Player> go) {
        menu.set(slot, Menu.item(Material.ENDER_PEARL, this.text(player, "ed-tp"), this.lines(player, "ed-tp-lore", "%where%", where)), click -> {
            click.player().closeInventory();
            go.accept(click.player());
        });
    }

    /** Предмет выбора. / One option of a picker. */
    record Option(String value, Material icon, String name, List<String> lore) {
    }

    void pick(Player player, String title, List<Option> all, String now, int page, Consumer<String> chosen, Consumer<Player> back) {
        this.pick(player, title, all, now, page, chosen, null, back);
    }

    /** own — что сделать с вещью, которую кликнули в своём инвентаре; null — ничего. / own — what to do with an item clicked in the own inventory; null — nothing. */
    void pick(Player player, String title, List<Option> all, String now, int page, Consumer<String> chosen, Consumer<ItemStack> own, Consumer<Player> back) {
        int at = Editor.page(page, all.size());
        Menu menu = this.editor.list(player, title, at, Editor.pages(all.size()), next -> this.pick(player, title, all, now, next, chosen, own, back), back);
        if (own != null) {
            menu.onInventory(own);
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            Option one = all.get(at * Auction.INNER.length + i);
            List<String> lore = new ArrayList<>(one.lore());
            lore.addAll(this.lines(player, "ed-pick-click"));
            ItemStack icon = Menu.item(one.icon(), one.name(), lore);
            mobName(icon, one.value());
            menu.set(Auction.INNER[i], one.value().equalsIgnoreCase(now) ? Menu.glow(icon) : icon, click -> chosen.accept(one.value()));
        }
        menu.open(player);
    }

    /** Карта в списке выбора: что пишется в файл и как называется. / A map of the picker: what is written to the file and how it is called. */
    private record MapChoice(String value, String name, Material icon) {
    }

    /** Карты сервера: группы из world-groups и миры, которых нет ни в одной. / The server's maps: the groups of world-groups and the worlds that are in none. */
    private List<MapChoice> mapChoices(Player player) {
        var groups = this.plugin.service().groups();
        CustomMenus custom = this.plugin.extras().customMenus();
        List<MapChoice> all = new ArrayList<>();
        for (String group : groups.asMap().keySet()) {
            if (!group.equalsIgnoreCase(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP)) {
                String name = MapPick.shortName(group);
                all.add(new MapChoice(group.equalsIgnoreCase(groups.resolve(name)) ? name : group, Text.strip(Text.color(this.plugin.groupDisplayName(group, player))), custom.mapIcon(name, Material.GRASS_BLOCK)));
            }
        }
        for (World world : Bukkit.getWorlds()) {
            if (groups.asMap().values().stream().noneMatch(list -> list.stream().anyMatch(world.getName()::equalsIgnoreCase))) {
                all.add(new MapChoice(world.getName(), world.getName(), world.getEnvironment() == World.Environment.NETHER ? Material.NETHERRACK
                        : world.getEnvironment() == World.Environment.THE_END ? Material.END_STONE : Material.DIRT));
            }
        }
        return all;
    }

    /** 1.5.8: карты сервера, которых ещё нет в списке. / The server's maps that are not in the list yet. */
    List<Option> mapOptions(Player player, List<String> now, List<String> lore) {
        List<Option> all = new ArrayList<>();
        for (MapChoice one : this.mapChoices(player)) {
            if (now.stream().noneMatch(value -> this.sameMap(one.value(), value))) {
                List<String> lines = new ArrayList<>(List.of(Text.color("&8") + one.value()));
                lines.addAll(lore);
                all.add(new Option(one.value(), one.icon(), Text.color("&e") + one.name(), lines));
            }
        }
        return all;
    }

    private boolean sameMap(String one, String two) {
        var groups = this.plugin.service().groups();
        String first = groups.resolve(one);
        return one.equalsIgnoreCase(two) || first != null && first.equalsIgnoreCase(groups.resolve(two));
    }

    /**
     * 1.5.7: карты кликом: есть в списке — убрать, нет — добавить. help — строки подсказки; own — можно ли написать свой вариант в чат; skip — какие не показывать.
     * 1.5.7: maps by a click: in the list — remove, not in it — add. help — the hint; own — whether an own value may be typed in the chat; skip — the ones not shown.
     */
    void maps(Player player, String title, List<String> now, List<String> help, boolean own, java.util.function.Predicate<String> skip, int page, java.util.function.BiConsumer<Player, List<String>> save, Consumer<Player> back) {
        List<MapChoice> all = new ArrayList<>(this.mapChoices(player));
        all.removeIf(one -> skip.test(one.value()));
        for (String value : now) {
            if (all.stream().noneMatch(one -> this.sameMap(one.value(), value))) {
                all.add(new MapChoice(value, value, Material.PAPER)); // вписано руками / typed by hand
            }
        }
        int count = all.size() + (own ? 1 : 0);
        int at = Editor.page(page, count);
        Menu menu = this.editor.list(player, title, at, Editor.pages(count), next -> this.maps(player, title, now, help, own, skip, next, save, back), back);
        this.undoButton(player, menu, 5, back);
        menu.set(4, Menu.item(Material.BOOK, this.text(player, "ed-maps-help"), help), null);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < count; i++) {
            int index = at * Auction.INNER.length + i;
            if (index == all.size()) {
                menu.set(Auction.INNER[i], this.item(player, Material.LIME_DYE, "ed-maps-own"), click -> this.editor.ask(click.player(), "cd-ask-map", typed -> {
                    List<String> next = new ArrayList<>(now);
                    if (next.stream().noneMatch(typed.strip()::equalsIgnoreCase)) {
                        next.add(typed.strip());
                    }
                    save.accept(player, next);
                }, "%name%", title));
                break;
            }
            MapChoice one = all.get(index);
            boolean on = now.stream().anyMatch(value -> this.sameMap(one.value(), value));
            List<String> lore = new ArrayList<>(List.of(Text.color("&8") + one.value()));
            lore.addAll(this.lines(player, on ? "ed-maps-on" : "ed-maps-off"));
            ItemStack icon = Menu.item(one.icon(), Text.color(on ? "&a✔ " : "&7") + one.name(), lore);
            menu.set(Auction.INNER[i], on ? Menu.glow(icon) : icon, click -> {
                List<String> next = new ArrayList<>(now);
                if (on) {
                    next.removeIf(value -> this.sameMap(one.value(), value));
                } else {
                    next.add(one.value());
                }
                save.accept(click.player(), next);
            });
        }
        menu.open(player);
    }

    /** 1.6.0: миры карт кликом: хаб, обычный, ад, край. / The worlds of maps by a click: the hub, the normal one, the nether, the end. */
    void worlds(Player player, String title, List<String> now, List<String> maps, String help, int page, java.util.function.BiConsumer<Player, List<String>> save, Consumer<Player> back) {
        List<World> all = new ArrayList<>();
        for (String map : maps) {
            for (World world : Bukkit.getWorlds()) {
                String own = this.plugin.service().groupOfWorld(world.getName());
                if (!all.contains(world) && (this.sameMap(map, own) || own.equals("default") && map.equalsIgnoreCase(world.getName()))) {
                    all.add(world);
                }
            }
        }
        int at = Editor.page(page, all.size());
        Menu menu = this.editor.list(player, title, at, Editor.pages(all.size()), next -> this.worlds(player, title, now, maps, help, next, save, back), back);
        this.undoButton(player, menu, 5, back);
        menu.set(4, Menu.item(Material.BOOK, this.text(player, "ed-maps-help"), this.lines(player, all.isEmpty() ? "ed-worlds-none" : help)), null);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            World world = all.get(at * Auction.INNER.length + i);
            boolean on = now.stream().anyMatch(world.getName()::equalsIgnoreCase);
            List<String> lore = new ArrayList<>(List.of(Text.color("&7") + Text.strip(Text.color(this.plugin.groupDisplayName(this.plugin.service().groupOfWorld(world.getName()), player)))));
            lore.addAll(this.lines(player, on ? "ed-maps-on" : "ed-maps-off"));
            ItemStack icon = Menu.item(world.getEnvironment() == World.Environment.NETHER ? Material.NETHERRACK : world.getEnvironment() == World.Environment.THE_END ? Material.END_STONE : Material.GRASS_BLOCK,
                    Text.color(on ? "&a✔ " : "&f") + world.getName(), lore);
            menu.set(Auction.INNER[i], on ? Menu.glow(icon) : icon, click -> {
                // остаются только настоящие миры: названия карт отсюда ничего не делали / only real worlds stay: names of maps did nothing here
                List<String> next = new ArrayList<>(now.stream().filter(value -> Bukkit.getWorlds().stream().anyMatch(one -> one.getName().equalsIgnoreCase(value))).toList());
                if (!next.removeIf(world.getName()::equalsIgnoreCase)) {
                    next.add(world.getName());
                }
                save.accept(click.player(), next);
            });
        }
        menu.open(player);
    }

    /** Все действия кнопок с описаниями. / Every button action with its description. */
    void actions(Player player, String now, Consumer<String> chosen, Consumer<Player> back) {
        this.actions(player, now, List.of(), chosen, back);
    }

    void actions(Player player, String now, List<Option> first, Consumer<String> chosen, Consumer<Player> back) {
        List<Option> all = new ArrayList<>(first);
        String language = this.plugin.lang().languageOf(player);
        for (Holograms.Stock stock : this.plugin.extras().holograms().stock(true)) {
            if (all.stream().noneMatch(one -> one.value().equals(stock.arg()))) {
                List<String> lore = new ArrayList<>(this.editor.aboutAction(player, stock.arg()));
                lore.add(Text.color("&8") + stock.arg());
                all.add(new Option(stock.arg(), this.editor.actionIcon(stock.arg()),
                        Text.color("&e") + this.plugin.extras().holograms().actionTitle(stock.arg(), language), lore));
            }
        }
        this.pick(player, this.text(player, "ed-pick-action"), all, now, 0, chosen, back);
    }

    // ------------------------------------------------------------------ hologram

    void holo(Player player, String id, int page, boolean editor) {
        Holograms holograms = this.plugin.extras().holograms();
        Holograms.Holo holo = holograms.placed(id);
        Consumer<Player> list = who -> this.editor.holos(who, page, editor);
        if (holo == null) {
            this.gone(player, list);
            return;
        }
        Consumer<Player> again = who -> this.holo(who, id, page, editor);
        Menu menu = this.card(player, this.text(player, "ed-holo-title", "%name%", holo.name), list, again);
        menu.set(4, Menu.item(Material.NAME_TAG, Text.color("&e") + holo.name, this.editor.holoLore(player, holo)), null);
        String needs = holograms.now(holo, "needs");

        menu.set(10, this.item(player, Material.WRITABLE_BOOK, "ed-ht-lines", "%value%", String.valueOf(holo.text.size())), click -> this.holoLines(click.player(), id, 0, page, editor));
        menu.set(11, this.item(player, Material.LADDER, "ed-ht-size", "%value%", String.valueOf(holo.size)), click ->
                this.holoSet(click.player(), id, "size", String.valueOf(Math.max(1, Math.min(30, holo.size + (click.right() ? -1 : 1)))), again));
        double scale = Double.parseDouble(holograms.now(holo, "scale"));
        menu.set(12, this.item(player, Material.SPYGLASS, "ed-ht-scale", "%value%", String.format(Locale.ROOT, "%.1f", scale)), click ->
                this.holoSet(click.player(), id, "scale", String.format(Locale.ROOT, "%.1f", scale + (click.right() ? -0.1 : 0.1)), again));
        List<String> maps = new ArrayList<>(List.of("here"));
        maps.addAll(holograms.mapNames());
        if (Boolean.parseBoolean(holograms.now(holo, "wide"))) {
            maps.add("all");
        }
        String map = holo.map.isBlank() ? "here" : this.plugin.service().groups().server(holo.map) ? "all" : maps.stream()
                .filter(one -> holo.map.equalsIgnoreCase(this.plugin.service().groups().resolve(one))).findFirst().orElse(holo.map);
        // банк, продажа, работы всегда берут карту игрока — выбор ничего не меняет / the bank, selling and jobs always use the player's map
        boolean noMap = needs.equals("action") && !Holograms.mapMatters(holograms.now(holo, "click"));
        menu.set(13, noMap ? this.item(player, Material.MAP, "ed-ht-map-own") : this.item(player, Material.MAP, "ed-ht-map", "%value%", this.editor.placeMap(player, map.equals("here") ? "" : map)), noMap ? null : click ->
                this.holoSet(click.player(), id, "map", next(maps, map, click.right()), again));
        List<String> currencies = new ArrayList<>(List.of("default"));
        currencies.addAll(this.plugin.service().currencyManager().ids());
        String currency = holo.currency.isBlank() ? "default" : holo.currency;
        menu.set(14, this.item(player, Material.GOLD_INGOT, "ed-ht-currency", "%value%", holo.currency.isBlank() ? this.text(player, "ed-by-default") : holo.currency), click ->
                this.holoSet(click.player(), id, "currency", next(currencies, currency, click.right()), again));
        String icon = holograms.now(holo, "icon");
        Material shown = icon == null || icon.equalsIgnoreCase("none") || icon.equalsIgnoreCase("auto") ? null : Material.matchMaterial(icon);
        menu.set(15, this.item(player, shown == null || !shown.isItem() ? Material.ITEM_FRAME : shown, "ed-ht-icon", "%value%", String.valueOf(icon)), click ->
                this.holoSet(click.player(), id, "icon", click.right() ? this.editor.swap("holo-icon:" + id, holo.icon == null ? "default" : holo.icon, "none", "default")
                        : "default", again));
        menu.onInventory(item -> this.holoSet(player, id, "icon", item.getType().name(), again));

        boolean button = needs.equals("action");
        String action = holograms.now(holo, "click");
        String title = action.isBlank() ? "-" : holograms.actionTitle(action, this.plugin.lang().languageOf(player));
        menu.set(16, this.item(player, Material.OAK_BUTTON, button ? "ed-ht-button" : "ed-ht-click", "%value%", title), click -> {
            if (!button && click.right()) {
                String own = holo.click == null ? "default" : holo.click.isEmpty() ? "none" : holo.click;
                this.holoSet(click.player(), id, "click", click.shift() ? this.editor.swap("holo-none:" + id, own, "none", "default")
                        : this.editor.swap("holo-click:" + id, own, "default", "default"), again);
                return;
            }
            this.actions(click.player(), action, value -> this.holoSet(player, id, button ? "arg" : "click", value, again), again);
        });

        List<String> faces = FACES;
        String face = holograms.now(holo, "facing");
        menu.set(19, this.item(player, Material.COMPASS, "ed-ht-facing", "%value%", this.text(player, "ed-face-" + (faces.contains(face) ? face : "fixed"))), click ->
                this.holoSet(click.player(), id, "facing", click.shift() ? "fixed" : next(faces, face, click.right()), again));
        // неподвижную сзади не видно — вторая сторона; остальные и так поворачиваются / a still one can't be seen from behind — a second side
        String sides = holograms.now(holo, "two-sided");
        menu.set(28, sides.isEmpty() ? this.item(player, Material.PAPER, "ed-ht-sides-off") : this.item(player, Material.MAP, "ed-ht-sides", "%value%", this.onOff(player, sides.equals("on"))),
                sides.isEmpty() ? null : click -> this.holoSet(click.player(), id, "two-sided", sides.equals("on") ? "off" : "on", again));
        String background = holo.background == null ? "default" : holo.background;
        menu.set(20, this.backgroundItem(player, background, holograms.now(holo, "background")), click ->
                this.holoSet(click.player(), id, "background", next(BACKGROUNDS, background, click.right()), again));
        // сплошной, у каждой строки свой или без фона / one block, a strip for every line or none
        List<String> modes = List.of("block", "lines", "none");
        String mode = holograms.now(holo, "background-mode");
        menu.set(21, this.item(player, Material.BOOKSHELF, "ed-ht-bgmode", "%value%", this.text(player, "ed-bg-" + mode)), click ->
                this.holoSet(click.player(), id, "background-mode", next(modes, mode, click.right()), again));
        this.gap(player, menu, 30, mode, holograms.now(holo, "line-spacing"), (what, value) -> this.holoSet(player, id, what, value, again));
        this.paddings(player, menu, mode, what -> holograms.now(holo, what), (what, value) -> this.holoSet(player, id, what, value, again));
        String hint = holograms.now(holo, "hint");
        if (!hint.isEmpty()) {
            menu.set(34, this.item(player, Material.BELL, "ed-ht-hint", "%value%", this.onOff(player, hint.equals("on"))), click ->
                    this.holoSet(click.player(), id, "hint", hint.equals("on") ? "off" : "on", again));
        }
        List<String> motions = List.of("default", "none", "spin", "bob", "swing");
        String motion = holo.motion == null ? "default" : holo.motion;
        menu.set(22, this.item(player, Material.FEATHER, "ed-ht-motion", "%value%", this.text(player, "ed-motion-" + (motions.contains(motion) ? motion : "default"))), click ->
                this.holoSet(click.player(), id, "motion", next(motions, motion, click.right()), again));
        boolean moves = holo.animation == null || holo.animation;
        menu.set(23, this.item(player, Material.REDSTONE_TORCH, "ed-ht-animation", "%value%", this.onOff(player, moves)), click ->
                this.holoSet(click.player(), id, "animation", moves ? "off" : "default", again));
        if (needs.equals("time")) {
            menu.set(24, this.item(player, Material.CLOCK, "ed-ht-time"), click ->
                    this.editor.ask(click.player(), "ed-ask-time", input -> this.holoSet(player, id, "time", input, again)));
        } else if (needs.equals("mine") || needs.equals("goal")) {
            List<String> values = holograms.argOptions(needs);
            menu.set(24, this.item(player, needs.equals("mine") ? Material.IRON_PICKAXE : Material.BEACON, "ed-ht-arg", "%value%", holo.arg.isEmpty() ? "-" : holo.arg), values.isEmpty() ? null : click ->
                    this.holoSet(click.player(), id, "arg", next(values, holo.arg, click.right()), again));
        }

        menu.set(25, this.styleItem(player, holograms.now(holo, "title-style"), "ed-ht-style"), click -> this.titleStyle(click.player(), id, again));

        Location spot = holo.location;
        this.teleport(player, menu, 29, where(spot.getWorld(), spot.getX(), spot.getY(), spot.getZ()), who -> holograms.visit(who, holo));
        menu.set(31, this.item(player, Material.PISTON, "ed-holo-move"), click -> {
            if (click.shift() && holograms.placed(id) == holo) {
                holograms.moveHere(click.player(), holo);
                this.plugin.lang().send(click.player(), "holo-moved", "%name%", holo.name);
                again.accept(click.player());
            }
        });
        menu.set(33, this.item(player, Material.LAVA_BUCKET, "ed-holo-delete"), click -> {
            if (click.shift() && holograms.placed(id) == holo) {
                this.plugin.lang().send(click.player(), "holo-deleted", "%name%", holo.name);
                holograms.delete(click.player(), holo);
                this.plugin.audit(click.player().getName() + " deleted the hologram " + holo.name);
                this.gone(click.player(), list);
            }
        });
        menu.open(player);
    }

    private static final List<String> SIDES = List.of("0", "4", "8", "12", "16", "20");
    private static final List<String> EDGES = List.of("0", "0.2", "0.3", "0.5", "1", "1.5", "2");

    /** 1.5.6: отступы фона: по бокам в пикселях, сверху и снизу в долях строки. / Background padding: sides in pixels, top and bottom in parts of a line. */
    private void paddings(Player player, Menu menu, String mode, java.util.function.UnaryOperator<String> now, java.util.function.BiConsumer<String, String> set) {
        int slot = 37;
        for (String what : List.of("padding", "padding-top", "padding-bottom")) {
            List<String> values = what.equals("padding") ? SIDES : EDGES;
            String value;
            try {
                value = new java.math.BigDecimal(now.apply(what)).stripTrailingZeros().toPlainString();
            } catch (NumberFormatException exception) {
                value = "0";
            }
            String shown = value;
            Material icon = what.equals("padding") ? Material.ITEM_FRAME : what.equals("padding-top") ? Material.STONE_SLAB : Material.SMOOTH_STONE_SLAB;
            // у построчного фона полосы по строкам: сверху и снизу добавлять нечего / a per-line background has a strip per line: nothing to add on top
            boolean works = mode.equals("block") || mode.equals("lines") && what.equals("padding");
            menu.set(slot++, this.item(player, icon, works ? "ed-ht-" + what : "ed-ht-" + what + "-off", "%value%", shown.equals("0") ? this.text(player, "ed-gap-none") : shown),
                    !works ? null : click -> set.accept(what, next(values, shown, click.right())));
        }
    }

    /** 1.5.6: фон словами: «синий #A0102040», а кнопка — стекло того же цвета. / The background in words: "blue #A0102040", the button is glass of that colour. */
    private ItemStack backgroundItem(Player player, String own, String shown) {
        String color = colorOf(shown);
        String name = this.text(player, "ed-color-" + color);
        String value = own.equals("default") ? this.text(player, "ed-by-default") + " (" + name + ")" : own.equalsIgnoreCase("none") ? name : name + Text.color(" &8") + own;
        Material glass = Material.matchMaterial(switch (color) {
            case "none" -> "GLASS";
            case "dark", "black" -> "BLACK_STAINED_GLASS";
            case "purple" -> "PURPLE_STAINED_GLASS";
            case "grey" -> "GRAY_STAINED_GLASS";
            default -> color.toUpperCase(Locale.ROOT) + "_STAINED_GLASS";
        });
        return this.item(player, glass == null ? Material.GLASS : glass, "ed-ht-background", "%value%", value);
    }

    /** Название цвета фона по коду #AARRGGBB: чёрный, синий… / The name of a background colour by its #AARRGGBB code. */
    static String colorOf(String code) {
        if (code == null || code.equalsIgnoreCase("default")) {
            return "grey"; // обычный серый фон игры / the game's usual grey background
        }
        String hex = code.startsWith("#") ? code.substring(1) : code;
        if (code.equalsIgnoreCase("none") || !hex.matches("[0-9a-fA-F]{6}([0-9a-fA-F]{2})?")) {
            return "none";
        }
        int alpha = hex.length() == 8 ? Integer.parseInt(hex.substring(0, 2), 16) : 255;
        int rgb = Integer.parseInt(hex.substring(hex.length() - 6), 16);
        if (alpha == 0) {
            return "none";
        }
        int r = rgb >> 16 & 255;
        int g = rgb >> 8 & 255;
        int b = rgb & 255;
        float[] hsb = java.awt.Color.RGBtoHSB(r, g, b, null);
        int most = Math.max(r, Math.max(g, b));
        if (most - Math.min(r, Math.min(g, b)) < 16) {
            return most < 64 ? alpha < 0xA0 ? "dark" : "black" : most < 200 ? "grey" : "white";
        }
        float hue = hsb[0] * 360;
        return hue < 15 || hue >= 345 ? "red" : hue < 45 ? most < 128 ? "brown" : "orange" : hue < 70 ? "yellow" : hue < 165 ? "green"
                : hue < 200 ? "cyan" : hue < 255 ? "blue" : hue < 335 ? "purple" : "pink";
    }

    /** Видимый просвет между полосами построчного фона. / The visible gap between the strips of the per-line background. */
    private static final List<String> GAPS = List.of("0", "0.05", "0.1", "0.2", "0.3", "0.4", "0.5");

    /**
     * Просвет между строками. line-spacing 0.1 — полосы вплотную (игра сама расширяет фон на пиксель), поэтому просвет = line-spacing − 0.1.
     * The gap between the lines. line-spacing 0.1 — the strips touch (the game widens the background by a pixel), so the gap is line-spacing − 0.1.
     */
    private void gap(Player player, Menu menu, int slot, String mode, String spacing, java.util.function.BiConsumer<String, String> set) {
        if (!mode.equals("lines")) {
            menu.set(slot, this.item(player, Material.STRING, "ed-ht-gap-off"), click -> set.accept("background-mode", "lines"));
            return;
        }
        double now;
        try {
            now = Math.max(0, Double.parseDouble(spacing.replace(',', '.')) - 0.1);
        } catch (NumberFormatException exception) {
            now = 0;
        }
        String shown = java.math.BigDecimal.valueOf(Math.round(now * 100)).movePointLeft(2).stripTrailingZeros().toPlainString();
        menu.set(slot, this.item(player, Material.STRING, "ed-ht-gap", "%value%", shown.equals("0") ? this.text(player, "ed-gap-none") : shown), click ->
                set.accept("line-spacing", new java.math.BigDecimal(next(GAPS, shown, click.right())).add(new java.math.BigDecimal("0.1")).toPlainString()));
    }

    private void holoSet(Player player, String id, String what, String value, Consumer<Player> again) {
        Holograms.Holo holo = this.plugin.extras().holograms().placed(id);
        if (holo != null) {
            this.plugin.extras().holograms().change(player, holo, what, value);
        }
        again.accept(player);
    }

    private ItemStack styleItem(Player player, String style, String key) {
        boolean known = style.equals("default") || style.equals("none") || Holograms.TITLE_STYLES.containsKey(style);
        return this.item(player, Material.GLOW_INK_SAC, key, "%value%", known ? this.text(player, "ed-style-" + style) : style);
    }

    /** Стиль заголовка: названия показаны своими цветами. / Title styles: the names are shown in their own colours. */
    private void titleStyle(Player player, String id, Consumer<Player> again) {
        Holograms.Holo holo = this.plugin.extras().holograms().placed(id);
        if (holo == null) {
            again.accept(player);
            return;
        }
        this.styles(player, this.plugin.extras().holograms().now(holo, "title-style"), value -> this.holoSet(player, id, "title-style", value, again), again);
    }

    private void styles(Player player, String now, Consumer<String> chosen, Consumer<Player> again) {
        List<Option> all = new ArrayList<>();
        all.add(new Option("default", Material.BOOK, Text.color("&e") + this.text(player, "ed-style-default"), this.lines(player, "ed-style-default-lore")));
        all.add(new Option("none", Material.PAPER, Text.color("&f") + this.text(player, "ed-style-none"), this.lines(player, "ed-style-none-lore")));
        Holograms.TITLE_STYLES.forEach((name, spec) -> all.add(new Option(name, styleIcon(name),
                Text.color(HoloAnim.render("{anim:" + spec + ":" + this.text(player, "ed-style-" + name) + "}", 3, false)), this.lines(player, "ed-style-kind-" + spec.split(",")[0]))));
        this.pick(player, this.text(player, "ed-pick-style"), all, now, 0, chosen, again);
    }

    private static Material styleIcon(String style) {
        return switch (style) {
            case "gold" -> Material.GOLD_INGOT;
            case "ice" -> Material.DIAMOND;
            case "emerald" -> Material.EMERALD;
            case "ruby" -> Material.REDSTONE;
            case "violet" -> Material.AMETHYST_SHARD;
            case "pink" -> Material.PINK_DYE;
            case "silver" -> Material.IRON_INGOT;
            case "fire" -> Material.BLAZE_POWDER;
            case "ocean" -> Material.PRISMARINE_CRYSTALS;
            case "sunset" -> Material.MAGENTA_DYE;
            case "wave" -> Material.PURPLE_DYE;
            case "alarm" -> Material.RED_DYE;
            default -> Material.NETHER_STAR;
        };
    }

    /** Строки голограммы: клик — новый текст. / The lines of a hologram: a click — a new text. */
    private void holoLines(Player player, String id, int at, int page, boolean editor) {
        Holograms holograms = this.plugin.extras().holograms();
        Holograms.Holo holo = holograms.placed(id);
        if (holo == null) {
            this.holo(player, id, page, editor);
            return;
        }
        List<String> all = holo.text;
        int now = Editor.page(at, all.size());
        Consumer<Player> again = who -> this.holoLines(who, id, now, page, editor);
        Menu menu = this.editor.list(player, Menu.fit(this.text(player, "ed-lines-title", "%name%", holo.name)), now, Editor.pages(all.size()),
                next -> this.holoLines(player, id, next, page, editor), who -> this.holo(who, id, page, editor));
        menu.set(3, this.item(player, Material.NAME_TAG, "ed-lines-head", "%value%", holo.title.isBlank() ? this.text(player, "ed-by-default") : Text.color(holo.title)), click -> {
            if (click.right()) {
                String title = this.editor.swap("holo-title:" + id, holo.title, "", "");
                holograms.rewrite(click.player(), holo, one -> one.title = title);
                again.accept(click.player());
                return;
            }
            this.askText(click.player(), "ed-ask-line", holo.title, input -> {
                holograms.rewrite(player, holo, one -> one.title = input);
                again.accept(player);
            });
        });
        menu.set(2, this.styleItem(player, holograms.now(holo, "title-style"), "ed-ht-style"), click -> this.titleStyle(click.player(), id, again));
        menu.set(4, this.item(player, Material.LIME_DYE, "ed-lines-add"), click -> this.askText(click.player(), "ed-ask-line", "", input -> {
            holograms.rewrite(player, holo, one -> {
                for (String part : input.split("\\\\n")) {
                    if (!part.isBlank()) {
                        one.text.add(part.strip());
                    }
                }
            });
            this.holoLines(player, id, Integer.MAX_VALUE, page, editor);
        }));
        this.undoButton(player, menu, 5, again);
        for (int i = 0; i < Auction.INNER.length && now * Auction.INNER.length + i < all.size(); i++) {
            int index = now * Auction.INNER.length + i;
            String line = all.get(index);
            menu.set(Auction.INNER[i], Menu.item(Material.PAPER, Text.color("&f") + Text.color(HoloAnim.render(line, 3, true)), this.lines(player, "ed-line-lore", "%n%", String.valueOf(index + 1))), click -> {
                if (index >= holo.text.size() || !holo.text.get(index).equals(line)) {
                    again.accept(click.player());
                    return;
                }
                if (click.shift()) {
                    holograms.rewrite(click.player(), holo, one -> {
                        if (click.right()) {
                            one.text.remove(index);
                        } else if (index > 0) {
                            one.text.add(index - 1, one.text.remove(index));
                        }
                    });
                    again.accept(click.player());
                    return;
                }
                String style = Holograms.lineStyle(line);
                if (click.right()) {
                    this.styles(click.player(), style, value -> {
                        if (index < holo.text.size() && holo.text.get(index).equals(line)) {
                            holograms.rewrite(player, holo, one -> one.text.set(index, value.equals("default") ? Holograms.plainLine(line) : Holograms.lineStyled(line, value)));
                        }
                        again.accept(player);
                    }, again);
                    return;
                }
                this.askText(click.player(), "ed-ask-line", style.equals("default") ? line : Holograms.plainLine(line), input -> {
                    if (index < holo.text.size()) {
                        // новый текст — в прежнем стиле, если в нём нет своих цветов / the new text keeps the style unless it has its own colours
                        boolean own = input.contains("&") || input.contains("{anim:") || input.contains("<");
                        holograms.rewrite(player, holo, one -> one.text.set(index, own ? input : Holograms.lineStyled(input, style)));
                    }
                    again.accept(player);
                });
            });
        }
        menu.open(player);
    }

    // ------------------------------------------------------------------ trader

    /** Все поставленные торговцы и помощники, ближние первыми. / Every placed trader and helper, the nearest first. */
    void traders(Player player, int page) {
        Traders traders = this.plugin.extras().traders();
        if (!player.hasPermission("ibeconomy.trader.admin")) {
            this.plugin.lang().send(player, "no-permission");
            return;
        }
        this.leaveNear(player);
        List<Traders.Trader> all = new ArrayList<>();
        traders.ids().forEach(id -> all.add(traders.get(id)));
        all.removeIf(one -> one == null || one.location == null);
        all.sort(Comparator.<Traders.Trader>comparingDouble(one -> this.far(player, one.location)).thenComparing(one -> one.id));
        int at = Editor.page(page, all.size());
        Menu menu = this.editor.list(player, this.text(player, "ed-traders-placed"), at, Editor.pages(all.size()), next -> this.traders(player, next), this.editor::open);
        menu.set(4, this.item(player, Material.LIME_DYE, "ed-place-trader"), click -> this.editor.placeTrader(click.player(), 0, ""));
        this.undoButton(player, menu, 5, who -> this.traders(who, at));
        if (all.isEmpty()) {
            menu.set(22, this.item(player, Material.PAPER, "ed-traders-none"), null);
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            Traders.Trader one = all.get(at * Auction.INNER.length + i);
            menu.set(Auction.INNER[i], Menu.item(egg(one.entity), traders.nameIn(one.id, false, player), this.editor.npcLore(player, one)),
                    click -> this.trader(click.player(), one.id, at));
        }
        menu.open(player);
    }

    void trader(Player player, String id, int page) {
        this.trader(player, id, page, who -> this.traders(who, page));
    }

    /** Карточка; list — куда ведёт «Назад». / The card; list — where Back leads. */
    void trader(Player player, String id, int page, Consumer<Player> list) {
        Traders traders = this.plugin.extras().traders();
        Traders.Trader trader = traders.get(id);
        if (trader == null) {
            this.gone(player, list);
            return;
        }
        Consumer<Player> again = who -> this.trader(who, id, page, list);
        Menu menu = this.card(player, this.text(player, "ed-offers-title", "%name%", Text.strip(traders.nameIn(id, false, player))), list, again);
        List<String> about = new ArrayList<>(this.editor.npcLore(player, trader));
        about.remove(about.size() - 1);
        menu.set(4, Menu.item(Material.PLAYER_HEAD, traders.nameIn(id, false, player), about), null);
        String name = traders.nameIn(id, false, player);
        menu.set(10, this.item(player, Material.NAME_TAG, "ed-tr-name", "%value%", name), click ->
                this.askText(click.player(), "ed-ask-trader-name", name.replace('§', '&'), input -> this.traderSet(player, id, "name", input, again)));
        String subtitle = String.join("\\n", trader.subtitle.stream().map(line -> traders.text(line, player)).toList());
        menu.set(11, this.item(player, Material.PAPER, "ed-tr-subtitle", "%value%", trader.subtitle.isEmpty() ? "-" : Text.strip(Text.color(subtitle)).replace("\\n", " / ")), click -> {
            if (click.right()) {
                // ещё раз — вернуть ту же подпись, а если её никто не помнит — из заготовки / once more — the same line back, or the preset's one
                this.traderSet(click.player(), id, "subtitle", this.editor.swap("subtitle:" + id, String.join("\\n", trader.subtitle), "none",
                        traders.presetSubtitle(trader)), again);
            } else {
                this.askText(click.player(), "ed-ask-subtitle", subtitle.replace('§', '&'), input -> this.traderSet(player, id, "subtitle", input, again));
            }
        });
        menu.set(12, this.item(player, egg(trader.entity), "ed-tr-entity", "%value%", pretty(trader.entity)), click -> {
            List<Option> mobs = new ArrayList<>();
            // сначала житель и похожие на него, дальше все мобы по алфавиту / the villager and his kin first, then every mob in order
            List<String> order = new ArrayList<>(Traders.mobs());
            order.sort(java.util.Comparator.comparingInt(mob -> FIRST_MOBS.contains(mob) ? FIRST_MOBS.indexOf(mob) : FIRST_MOBS.size()));
            for (String mob : order) {
                mobs.add(new Option(mob, egg(mob), Text.color("&e") + pretty(mob), List.of(Text.color("&8" + mob))));
            }
            this.pick(click.player(), this.text(player, "ed-pick-entity"), mobs, trader.entity, 0, value -> this.traderSet(player, id, "entity", value, again), again);
        });
        boolean villager = trader.entity.contains("VILLAGER");
        if (villager) {
            menu.set(13, this.item(player, Material.LECTERN, "ed-tr-profession", "%value%", pretty(trader.profession)), click -> {
                List<Option> jobs = PROFESSIONS.stream().map(one -> new Option(one, tool(one), Text.color("&e") + pretty(one), List.<String>of())).toList();
                this.pick(click.player(), this.text(player, "ed-pick-profession"), jobs, trader.profession, 0, value -> this.traderSet(player, id, "profession", value, again), again);
            });
            menu.set(14, this.item(player, Material.GRASS_BLOCK, "ed-tr-biome", "%value%", pretty(trader.villagerType)), click ->
                    this.traderSet(click.player(), id, "villager-type", next(BIOMES, trader.villagerType, click.right()), again));
        }
        menu.set(15, this.item(player, Material.EGG, "ed-tr-baby", "%value%", this.onOff(player, trader.baby)), click ->
                this.traderSet(click.player(), id, "baby", trader.baby ? "off" : "on", again));
        menu.set(16, this.item(player, Material.ENDER_EYE, "ed-tr-look", "%value%", this.onOff(player, trader.look)), click ->
                this.traderSet(click.player(), id, "look", trader.look ? "off" : "on", again));
        String label = trader.nameless ? "off" : !trader.hologram ? "name" : trader.titleOnly ? "title" : "on";
        menu.set(19, this.item(player, Material.OAK_SIGN, "ed-tr-label", "%value%", this.text(player, "ed-label-" + label)), click ->
                this.traderSet(click.player(), id, "hologram", next(List.of("on", "title", "name", "off"), label, click.right()), again));
        boolean hint = !trader.hint.equalsIgnoreCase("off");
        menu.set(20, this.item(player, Material.BELL, "ed-tr-hint", "%value%", this.onOff(player, hint)), click ->
                this.traderSet(click.player(), id, "hint", hint ? "none" : "on", again));
        if (trader.hologram && traders.templated(trader)) {
            // вид надписи: стиль имени, фон, размер — как у голограмм / the label's look: name style, background, size — as with holograms
            String style = trader.holo.getOrDefault("title-style", "default");
            menu.set(21, this.styleItem(player, style, "ed-tr-style"), click ->
                    this.styles(click.player(), style, value -> this.traderSet(player, id, "title-style", value, again), again));
            String background = trader.holo.getOrDefault("background", "default");
            menu.set(22, this.backgroundItem(player, background, background.equals("default") ? "#90101018" : background), click ->
                    this.traderSet(click.player(), id, "background", next(BACKGROUNDS, background, click.right()), again));
            List<String> modes = List.of("block", "lines", "none");
            String mode = trader.holo.getOrDefault("background-mode", "block");
            menu.set(23, this.item(player, Material.BOOKSHELF, "ed-ht-bgmode", "%value%", this.text(player, "ed-bg-" + (modes.contains(mode) ? mode : "block"))), click ->
                    this.traderSet(click.player(), id, "background-mode", next(modes, mode, click.right()), again));
            this.gap(player, menu, 32, mode, trader.holo.getOrDefault("line-spacing", "0.1"), (what, value) -> this.traderSet(player, id, what, value, again));
            String face = Holograms.side(trader.holo.get("facing"));
            menu.set(28, this.item(player, Material.COMPASS, "ed-ht-facing", "%value%", this.text(player, "ed-face-" + face)), click ->
                    this.traderSet(click.player(), id, "facing", click.shift() ? "fixed" : next(FACES, face, click.right()), again));
            boolean both = "on".equalsIgnoreCase(trader.holo.get("two-sided"));
            boolean still = !face.equals("player") && !face.equals("vertical");
            menu.set(30, !still ? this.item(player, Material.PAPER, "ed-ht-sides-off") : this.item(player, Material.MAP, "ed-ht-sides", "%value%", this.onOff(player, both)),
                    !still ? null : click -> this.traderSet(click.player(), id, "two-sided", both ? "default" : "on", again));
            this.paddings(player, menu, mode, what -> trader.holo.getOrDefault(what, "0"), (what, value) -> this.traderSet(player, id, what, value, again));
            double scale = LabelLook.number(trader.holo, "scale", 1);
            menu.set(25, this.item(player, Material.SPYGLASS, "ed-ht-scale", "%value%", String.format(Locale.ROOT, "%.1f", scale)), click ->
                    this.traderSet(click.player(), id, "scale", String.format(Locale.ROOT, "%.1f", scale + (click.right() ? -0.1 : 0.1)), again));
        }
        if (trader.mode.equals("action")) {
            menu.set(24, this.item(player, Material.LEVER, "ed-tr-action", "%value%",
                    this.plugin.extras().holograms().actionTitle(trader.action, this.plugin.lang().languageOf(player))), click ->
                    this.actions(click.player(), trader.action, value -> this.traderSet(player, id, "action", value, again), again));
        } else if (trader.mode.equals("shop")) {
            boolean shared = !trader.shop.isEmpty() && traders.offersOf(trader.shop, true) != null;
            menu.set(24, Menu.item(Material.EMERALD, this.text(player, "ed-npc-shop", "%name%", Text.strip(shared ? traders.nameIn(trader.shop, true, player) : name)),
                    this.lines(player, shared ? "ed-npc-shop-lore" : "ed-npc-own-lore")), click -> this.editor.goods(click.player(), shared ? trader.shop : id, shared, again));
        }

        Location spot = trader.location;
        if (spot != null && spot.getWorld() != null) {
            this.teleport(player, menu, 29, where(spot.getWorld(), spot.getX(), spot.getY(), spot.getZ()), who -> Actions.visit(this.plugin, who, spot, 2));
        }
        menu.set(31, this.item(player, Material.PISTON, "ed-holo-move"), click -> {
            if (click.shift() && traders.get(id) == trader) {
                traders.moveHere(click.player(), trader);
                this.plugin.lang().send(click.player(), "trader-moved", "%name%", id);
                again.accept(click.player());
            }
        });
        menu.set(33, Menu.item(Material.LAVA_BUCKET, this.text(player, "ed-trader-delete"), this.lines(player, "ed-trader-delete-lore", "%where%", Editor.where(trader))), click -> {
            if (click.shift() && traders.get(id) == trader) {
                this.plugin.lang().send(click.player(), "trader-deleted", "%name%", id);
                traders.delete(click.player(), id);
                this.gone(click.player(), list);
            }
        });
        menu.open(player);
    }

    private void traderSet(Player player, String id, String what, String value, Consumer<Player> again) {
        Traders.Trader trader = this.plugin.extras().traders().get(id);
        if (trader != null) {
            this.plugin.extras().traders().change(player, trader, what, value);
        }
        again.accept(player);
    }

    private static Material egg(String mob) {
        Material egg = Material.matchMaterial(mob.toUpperCase(Locale.ROOT) + "_SPAWN_EGG");
        return egg == null ? Material.EGG : egg;
    }

    /** Имя моба на языке игры у игрока: «Крестьянин», «Зомби». Нет Adventure — остаётся английское. / The mob's name in the player's game language; without Adventure the English one stays. */
    private static void mobName(ItemStack icon, String mob) {
        if (!icon.getType().name().endsWith("_SPAWN_EGG") && icon.getType() != Material.EGG || !Traders.mobs().contains(mob)) {
            return;
        }
        try {
            org.bukkit.inventory.meta.ItemMeta meta = icon.getItemMeta();
            meta.displayName(net.kyori.adventure.text.Component.translatable("entity.minecraft." + mob)
                    .color(net.kyori.adventure.text.format.NamedTextColor.YELLOW)
                    .decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
            icon.setItemMeta(meta);
        } catch (Throwable ignored) {
            // Spigot без Adventure / Spigot without Adventure
        }
    }

    /** Рабочий блок профессии. / A profession's job block. */
    private static Material tool(String profession) {
        return switch (profession) {
            case "ARMORER" -> Material.BLAST_FURNACE;
            case "BUTCHER" -> Material.SMOKER;
            case "CARTOGRAPHER" -> Material.CARTOGRAPHY_TABLE;
            case "CLERIC" -> Material.BREWING_STAND;
            case "FARMER" -> Material.COMPOSTER;
            case "FISHERMAN" -> Material.BARREL;
            case "FLETCHER" -> Material.FLETCHING_TABLE;
            case "LEATHERWORKER" -> Material.CAULDRON;
            case "LIBRARIAN" -> Material.LECTERN;
            case "MASON" -> Material.STONECUTTER;
            case "SHEPHERD" -> Material.LOOM;
            case "TOOLSMITH" -> Material.SMITHING_TABLE;
            case "WEAPONSMITH" -> Material.GRINDSTONE;
            case "NITWIT" -> Material.GREEN_WOOL;
            default -> Material.VILLAGER_SPAWN_EGG;
        };
    }

    private static String pretty(String id) {
        String text = id.toLowerCase(Locale.ROOT).replace('_', ' ');
        return text.isEmpty() ? "-" : Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }

    // ------------------------------------------------------------------ cases

    void cases(Player player, int page) {
        Cases cases = this.plugin.extras().cases();
        this.leaveNear(player);
        List<Cases.Placed> all = new ArrayList<>();
        cases.placedIds().forEach(id -> all.add(cases.placedCase(id)));
        all.removeIf(one -> one == null);
        all.sort(Comparator.<Cases.Placed>comparingDouble(one -> this.far(player, one.block)).thenComparing(one -> one.id));
        int at = Editor.page(page, all.size());
        Menu menu = this.editor.list(player, this.text(player, "ed-cases-placed"), at, Editor.pages(all.size()), next -> this.cases(player, next), this.editor::open);
        menu.set(4, this.item(player, Material.LIME_DYE, "ed-place-case"), click -> this.placeCase(click.player(), 0, ""));
        this.undoButton(player, menu, 5, who -> this.cases(who, at));
        if (all.isEmpty()) {
            menu.set(22, this.item(player, Material.PAPER, "ed-cases-none"), null);
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            Cases.Placed one = all.get(at * Auction.INNER.length + i);
            List<String> lore = new ArrayList<>(this.caseLore(player, one));
            lore.addAll(this.lines(player, "ed-holo-click"));
            menu.set(Auction.INNER[i], Menu.item(this.caseIcon(one.template), Text.color("&e") + one.id, lore), click -> this.placedCase(click.player(), one.id, at));
        }
        menu.open(player);
    }

    private Material caseIcon(String template) {
        Cases.Template found = this.plugin.extras().cases().template(template);
        return found == null || found.icon == null || !found.icon.isItem() ? Material.CHEST : found.icon;
    }

    private List<String> caseLore(Player player, Cases.Placed one) {
        Cases cases = this.plugin.extras().cases();
        return this.lines(player, "ed-case-lore", "%case%", cases.template(one.template) == null ? one.template : cases.displayName(one.template, player),
                "%map%", Text.strip(Text.color(this.plugin.groupDisplayName(cases.mapOf(one, player), player))),
                "%where%", where(one.block.getWorld(), one.block.getX(), one.block.getY(), one.block.getZ()), "%far%", this.editor.far(player, this.far(player, one.block)));
    }

    private double far(Player player, Location at) {
        return at.getWorld() == null ? Double.POSITIVE_INFINITY : Editor.distance(player, at.getWorld().getName(), at.getX(), at.getY(), at.getZ());
    }

    void placedCase(Player player, String id, int page) {
        Cases cases = this.plugin.extras().cases();
        Cases.Placed one = cases.placedCase(id);
        Consumer<Player> list = who -> this.cases(who, page);
        if (one == null) {
            this.gone(player, list);
            return;
        }
        Consumer<Player> again = who -> this.placedCase(who, id, page);
        Menu menu = this.card(player, this.text(player, "ed-case-title", "%name%", id), list, again);
        menu.set(4, Menu.item(this.caseIcon(one.template), Text.color("&e") + id, this.caseLore(player, one)), null);
        menu.set(20, this.item(player, Material.CHEST, "ed-case-template", "%value%", cases.template(one.template) == null ? one.template : cases.displayName(one.template, player)), click -> {
            List<Option> all = new ArrayList<>();
            for (String template : cases.templateIds()) {
                all.add(new Option(template, this.caseIcon(template), cases.displayName(template, player), this.lines(player, "ed-id", "%id%", template)));
            }
            this.pick(click.player(), this.text(player, "ed-pick-case"), all, one.template, 0, value -> {
                if (cases.placedCase(id) == one) {
                    cases.change(player, one, value, one.map == null ? "" : one.map);
                }
                again.accept(player);
            }, again);
        });
        List<String> maps = new ArrayList<>(List.of(""));
        this.plugin.extras().holograms().mapNames().stream().filter(name -> cases.mapAllowed(String.valueOf(this.plugin.service().groups().resolve(name)))).forEach(maps::add);
        String map = one.map == null ? "" : maps.stream().filter(name -> one.map.equalsIgnoreCase(this.plugin.service().groups().resolve(name))).findFirst().orElse(one.map);
        menu.set(22, this.item(player, Material.MAP, "ed-case-map", "%value%", this.editor.placeMap(player, map)), click -> {
            if (cases.placedCase(id) == one) {
                cases.change(click.player(), one, one.template, next(maps, map, click.right()));
            }
            again.accept(click.player());
        });
        menu.set(24, this.item(player, Material.ENDER_CHEST, "ed-case-prizes"), cases.template(one.template) == null ? null : click ->
                this.editor.caseEditor().edit(click.player(), one.template, null, 0));
        boolean shown = cases.labelShown(one);
        menu.set(13, this.item(player, shown ? Material.OAK_SIGN : Material.BARRIER, "ed-case-label", "%value%", this.onOff(player, shown)), click -> {
            if (cases.placedCase(id) == one) {
                cases.switchLabel(click.player(), one);
            }
            again.accept(click.player());
        });
        this.teleport(player, menu, 29, where(one.block.getWorld(), one.block.getX(), one.block.getY(), one.block.getZ()), who -> visitBlock(this.plugin, who, one.block));
        menu.set(31, this.item(player, Material.PISTON, "ed-case-move"), click -> {
            if (click.shift() && cases.placedCase(id) == one) {
                if (cases.moveTo(click.player(), one)) {
                    this.plugin.lang().send(click.player(), "ed-case-moved", "%name%", id);
                }
                again.accept(click.player());
            }
        });
        menu.set(33, this.item(player, Material.LAVA_BUCKET, "ed-case-delete"), click -> {
            if (click.shift() && cases.placedCase(id) == one) {
                this.plugin.lang().send(click.player(), "case-deleted", "%name%", id);
                cases.unplace(click.player(), one);
                this.plugin.audit(click.player().getName() + " deleted the case " + id);
                this.gone(click.player(), list);
            }
        });
        menu.open(player);
    }

    /** Все кейсы: Shift+клик ставит на блок, на который смотришь. / Every case: Shift+click puts it on the block you look at. */
    void placeCase(Player player, int page, String map) {
        Cases cases = this.plugin.extras().cases();
        List<String> ids = cases.templateIds();
        int at = Editor.page(page, ids.size());
        Menu menu = this.editor.list(player, this.text(player, "ed-place-case"), at, Editor.pages(ids.size()), next -> this.placeCase(player, next, map), this.editor::open);
        this.editor.mapPick(player, menu, map, false, "ed-case-map-pick-lore", next -> this.placeCase(player, at, next));
        Block block = player.getTargetBlockExact(6);
        boolean good = block != null && !block.getType().isAir();
        menu.set(5, Menu.item(good && block.getType().isItem() ? block.getType() : good ? Material.CHEST : Material.BARRIER,
                this.text(player, good ? "ed-case-block" : "ed-case-noblock", "%block%", good ? pretty(block.getType().name()) : ""), this.lines(player, "ed-case-block-lore")), null);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < ids.size(); i++) {
            String id = ids.get(at * Auction.INNER.length + i);
            Cases.Template template = cases.template(id);
            List<String> lore = new ArrayList<>(this.editor.about(player, template.key ? "about-case" : "about-case-paid"));
            lore.addAll(this.lines(player, "ed-case-prizes-count", "%count%", String.valueOf(template.rewards.size())));
            lore.addAll(this.lines(player, "ed-id", "%id%", id));
            lore.addAll(this.lines(player, "ed-place-case-click"));
            menu.set(Auction.INNER[i], Menu.item(this.caseIcon(id), cases.displayName(id, player), lore), click -> {
                if (click.shift() && !click.right()) {
                    click.player().closeInventory();
                    cases.place(click.player(), id, map);
                }
            });
        }
        menu.open(player);
    }

    /** Встать рядом с блоком лицом к нему; места нет — сверху. / Stand next to a block facing it; no room — on top. */
    static void visitBlock(IBEconomy plugin, Player player, Location block) {
        plugin.tasks().location(block, () -> {
            Location target = block.clone().add(0, 1, 0);
            float yaw = player.getLocation().getYaw();
            int[][] sides = {{0, 1, 180}, {0, -1, 0}, {1, 0, 90}, {-1, 0, -90}};
            for (int[] side : sides) {
                Location to = block.clone().add(side[0] * 2, 0, side[1] * 2);
                if (to.getBlock().isPassable() && to.clone().add(0, 1, 0).getBlock().isPassable() && !to.clone().add(0, -1, 0).getBlock().isPassable()) {
                    target = to;
                    yaw = side[2];
                    break;
                }
            }
            Location spot = target;
            spot.setYaw(yaw);
            spot.setPitch(15f);
            plugin.tasks().player(player, () -> Actions.teleport(player, spot));
        });
    }

    // ------------------------------------------------------------------ mines and sawmills

    void mines(Player player, int page) {
        Mines mines = this.plugin.extras().mines();
        Zones zones = this.plugin.extras().zones();
        this.leaveNear(player);
        List<String[]> all = new ArrayList<>();
        String only = this.mineFilter.getOrDefault(player.getUniqueId(), "all");
        if (!only.equals("forest")) {
            mines.names().stream().sorted().forEach(name -> all.add(new String[] {name, "mine"}));
        }
        if (!only.equals("mine")) {
            zones.forestNames().stream().sorted().forEach(name -> all.add(new String[] {name, "forest"}));
        }
        int at = Editor.page(page, all.size());
        Menu menu = this.editor.list(player, this.text(player, "ed-mines"), at, Editor.pages(all.size()), next -> this.mines(player, next), this.editor::open);
        menu.set(3, this.item(player, Material.GOLDEN_AXE, "ed-mine-axe"), click -> {
            click.player().closeInventory();
            mines.giveWand(click.player());
        });
        menu.set(4, this.item(player, Material.LIME_DYE, "ed-mine-new"), click -> this.newMine(click.player()));
        this.undoButton(player, menu, 5, who -> this.mines(who, at));
        menu.set(6, this.item(player, only.equals("mine") ? Material.IRON_PICKAXE : only.equals("forest") ? Material.OAK_LOG : Material.HOPPER, "ed-mine-filter",
                "%value%", this.text(player, "ed-mine-filter-" + only), "%mines%", String.valueOf(mines.names().size()), "%forests%", String.valueOf(zones.forestNames().size())), click -> {
            this.mineFilter.put(click.player().getUniqueId(), next(List.of("all", "mine", "forest"), only, click.right()));
            this.mines(click.player(), 0);
        });
        if (all.isEmpty()) {
            menu.set(22, this.item(player, Material.PAPER, "ed-mines-none"), null);
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            String[] one = all.get(at * Auction.INNER.length + i);
            this.mineItem(player, menu, Auction.INNER[i], one[0], one[1].equals("forest"), at);
        }
        menu.open(player);
    }

    private void mineItem(Player player, Menu menu, int slot, String name, boolean forest, int page) {
        List<String> lore = new ArrayList<>();
        Material icon = Material.OAK_LOG;
        if (forest) {
            Zones.Forest one = this.plugin.extras().zones().forest(name);
            if (one == null) {
                return;
            }
            lore.addAll(this.forestLore(player, one));
        } else {
            Mines.Mine one = this.plugin.extras().mines().mine(name);
            if (one == null) {
                return;
            }
            icon = mineIcon(one);
            lore.addAll(this.mineLore(player, one));
        }
        lore.addAll(this.lines(player, "ed-holo-click"));
        menu.set(slot, Menu.item(icon, Text.color("&e") + name, lore), click -> {
            if (forest) {
                this.forest(click.player(), name, page);
            } else {
                this.mine(click.player(), name, page);
            }
        });
    }

    /** Самая заметная руда смеси. / The most telling ore of the mix. */
    private static Material mineIcon(Mines.Mine mine) {
        return mine.copy ? Material.PAINTING : icon(mine.blocks);
    }

    private static Material icon(Map<Material, Integer> blocks) {
        return blocks.entrySet().stream().filter(entry -> entry.getKey().isItem()).min(Comparator.comparingInt(entry ->
                (entry.getKey().name().endsWith("_ORE") ? 0 : 1000) - entry.getValue())).map(Map.Entry::getKey).orElse(Material.STONE);
    }

    static double box(Player player, String world, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
        Location at = player.getLocation();
        return Editor.distance(player, world, Math.max(minX, Math.min(maxX + 1, at.getX())), Math.max(minY, Math.min(maxY + 1, at.getY())), Math.max(minZ, Math.min(maxZ + 1, at.getZ())));
    }

    private static double far(Player player, Mines.Mine mine) {
        return box(player, mine.world, mine.minX, mine.minY, mine.minZ, mine.maxX, mine.maxY, mine.maxZ);
    }

    private static double far(Player player, Zones.Forest forest) {
        return box(player, forest.world, forest.min[0], forest.min[1], forest.min[2], forest.max[0], forest.max[1], forest.max[2]);
    }

    private List<String> mineLore(Player player, Mines.Mine mine) {
        List<String> lore = new ArrayList<>(this.lines(player, "ed-mine-lore", "%where%", mine.world + " " + mine.minX + " " + mine.minY + " " + mine.minZ + " → " + mine.maxX + " " + mine.maxY + " " + mine.maxZ,
                "%left%", String.valueOf(Math.max(0, 100 - (int) (mine.broken * 100L / Math.max(1, mine.diggable()))))));
        lore.addAll(this.editor.wrap(mine.copy ? this.text(player, "ed-mine-copy") : Mines.describe(mine.blocks)));
        lore.add(this.editor.far(player, far(player, mine)));
        return lore;
    }

    private List<String> forestLore(Player player, Zones.Forest forest) {
        List<String> lore = new ArrayList<>(this.lines(player, "ed-forest-lore", "%where%", forest.world + " " + forest.min[0] + " " + forest.min[1] + " " + forest.min[2],
                "%trees%", String.valueOf(forest.trees.size())));
        lore.add(this.editor.far(player, far(player, forest)));
        return lore;
    }

    void mine(Player player, String name, int page) {
        Mines mines = this.plugin.extras().mines();
        Mines.Mine mine = mines.mine(name);
        Consumer<Player> list = who -> this.mines(who, page);
        if (mine == null) {
            this.gone(player, list);
            return;
        }
        Consumer<Player> again = who -> this.mine(who, name, page);
        Menu menu = this.card(player, this.text(player, "ed-mine-title", "%name%", name), list, again);
        menu.set(4, Menu.item(mineIcon(mine), Text.color("&e") + name, this.mineLore(player, mine)), null);
        menu.set(19, this.item(player, Material.STONE, "ed-mine-refill"), click -> {
            this.plugin.tasks().global(() -> mines.reset(mine, player));
            click.player().closeInventory();
        });
        menu.set(21, this.item(player, Material.CLOCK, "ed-mine-interval", "%value%", mine.intervalMinutes <= 0 ? this.text(player, "ed-off") : String.valueOf(mine.intervalMinutes)), click -> {
            int step = click.shift() ? 1 : 5;
            mines.change(click.player(), mine, one -> one.intervalMinutes = Math.max(0, Math.min(10_080, one.intervalMinutes + (click.right() ? -step : step))));
            again.accept(click.player());
        });
        menu.set(23, this.item(player, Material.IRON_PICKAXE, "ed-mine-percent", "%value%", mine.resetPercent <= 0 ? this.text(player, "ed-off") : mine.resetPercent + "%"), click -> {
            int step = click.shift() ? 1 : 5;
            mines.change(click.player(), mine, one -> one.resetPercent = Math.max(0, Math.min(100, one.resetPercent + (click.right() ? -step : step))));
            again.accept(click.player());
        });
        if (mine.copy) {
            menu.set(25, this.item(player, Material.PAINTING, "ed-mine-recopy"), click -> {
                if (click.shift()) {
                    click.player().closeInventory();
                    mines.capture(mine, click.player());
                }
            });
        } else {
            menu.set(25, this.item(player, Material.CHEST_MINECART, "ed-mine-blocks", "%value%", String.valueOf(mine.blocks.size())), click -> this.mineBlocks(click.player(), name, 0, page));
        }
        boolean level = this.plugin.extras().zones().levels("mine");
        this.holoButton(player, menu, level ? "mine-level" : "mine", level ? "mine" : null, mine.name);
        List<WorldGuardBridge.Overlap> around = Mines.around(mine);
        String regions = around.isEmpty() ? this.text(player, "ed-region-none") : Mines.regionsText(around);
        if (WorldGuardBridge.available()) {
            menu.set(28, this.item(player, mine.open ? Material.LIME_DYE : Material.GRAY_DYE, "ed-mine-open", "%value%", this.onOff(player, mine.open), "%regions%", regions), click -> {
                mines.change(click.player(), mine, one -> {
                    one.open = !one.open;
                    one.priority = one.open ? Math.max(one.priority, Mines.above(around)) : one.priority;
                });
                if (!mines.region(mine)) {
                    this.plugin.lang().send(click.player(), "ed-region-failed");
                }
                again.accept(click.player());
            });
            boolean low = mine.open && around.stream().anyMatch(one -> one.priority() >= mine.priority);
            menu.set(34, this.item(player, low ? Material.RED_DYE : Material.ANVIL, !mine.open ? "ed-mine-priority-off" : low ? "ed-mine-priority-low" : "ed-mine-priority",
                    "%value%", String.valueOf(mine.priority), "%regions%", regions, "%need%", String.valueOf(Mines.above(around))), !mine.open ? null : click -> {
                int step = click.shift() ? 1 : 5;
                mines.change(click.player(), mine, one -> one.priority = RealtyEditor.priority(one.priority, click.right() ? -step : step));
                mines.region(mine);
                again.accept(click.player());
            });
        }
        this.teleport(player, menu, 30, mine.world, who -> this.visitBeside(who, mine.world, new int[] {mine.minX, mine.minY, mine.minZ}, new int[] {mine.maxX, mine.maxY, mine.maxZ}, mine.maxY + 1));
        this.sizeButton(player, menu, 31, name, mine.world, new int[] {mine.minX, mine.minY, mine.minZ}, new int[] {mine.maxX, mine.maxY, mine.maxZ},
                mine.copy ? "ed-size-note-copy" : "ed-size-note-mine", again, (who, box) -> {
                    if (mines.mine(name) == mine) {
                        mines.resize(who, mine, box[0], box[1]);
                        this.plugin.audit(who.getName() + " resized the mine " + name + " to " + size(box[0], box[1]));
                    }
                });
        menu.set(32, this.item(player, Material.LAVA_BUCKET, "ed-mine-delete"), click -> {
            if (click.shift() && mines.mine(name) == mine) {
                this.plugin.lang().send(click.player(), "mine-deleted", "%mine%", name);
                mines.delete(click.player(), mine);
                this.plugin.audit(click.player().getName() + " deleted the mine " + name);
                this.gone(click.player(), list);
            }
        });
        menu.open(player);
    }

    private void mineBlocks(Player player, String name, int at, int page) {
        Mines mines = this.plugin.extras().mines();
        Mines.Mine mine = mines.mine(name);
        if (mine == null || mine.copy) {
            this.mine(player, name, page);
            return;
        }
        List<Map.Entry<Material, Integer>> all = new ArrayList<>(mine.blocks.entrySet().stream().map(entry -> Map.entry(entry.getKey(), entry.getValue())).toList());
        int now = Editor.page(at, all.size());
        long total = Math.max(1, all.stream().mapToLong(Map.Entry::getValue).sum());
        Consumer<Player> again = who -> this.mineBlocks(who, name, now, page);
        Menu menu = this.editor.list(player, Menu.fit(this.text(player, "ed-mine-blocks-title", "%name%", name)), now, Editor.pages(all.size()),
                next -> this.mineBlocks(player, name, next, page), who -> this.mine(who, name, page));
        menu.set(4, this.item(player, Material.LIME_DYE, "ed-mine-add"), null);
        this.undoButton(player, menu, 5, again);
        menu.onInventory(item -> {
            if (item.getType().isBlock()) {
                mines.change(player, mine, one -> one.blocks.putIfAbsent(item.getType(), 5));
                this.mineBlocks(player, name, now, page);
            }
        });
        for (int i = 0; i < Auction.INNER.length && now * Auction.INNER.length + i < all.size(); i++) {
            Map.Entry<Material, Integer> entry = all.get(now * Auction.INNER.length + i);
            Material block = entry.getKey();
            menu.set(Auction.INNER[i], Menu.item(block.isItem() ? block : Material.PAPER, Text.color("&e") + pretty(block.name()), this.lines(player, "ed-mine-block-lore",
                    "%weight%", String.valueOf(entry.getValue()), "%percent%", String.valueOf(Math.round(entry.getValue() * 100.0 / total)))), click -> {
                int step = click.shift() ? 10 : 1;
                int weight = mine.blocks.getOrDefault(block, 0) + (click.right() ? -step : step);
                if (weight > 0 || mine.blocks.size() > 1) {
                    mines.change(click.player(), mine, one -> {
                        if (weight <= 0) {
                            one.blocks.remove(block);
                        } else {
                            one.blocks.put(block, Math.min(10_000, weight));
                        }
                    });
                }
                again.accept(click.player());
            });
        }
        menu.open(player);
    }

    /** 1.5.6: голограмма этой шахты или лесопилки там, где стоит игрок; other — по Shift+ПКМ. / A hologram of this mine or sawmill where the player stands; other — on Shift+right click. */
    private void holoButton(Player player, Menu menu, String template, String other, String arg) {
        Holograms holograms = this.plugin.extras().holograms();
        if (!holograms.enabled() || !player.hasPermission("ibeconomy.holo")) {
            return;
        }
        List<String> lore = new ArrayList<>(this.lines(player, "ed-zone-holo-lore", "%about%", holograms.templateName(player, template)));
        if (other != null) {
            lore.addAll(this.lines(player, "ed-zone-holo-plain"));
        }
        menu.set(13, Menu.item(Material.NAME_TAG, this.text(player, "ed-zone-holo"), lore), click -> {
            if (click.shift() && (!click.right() || other != null)) {
                click.player().closeInventory();
                holograms.place(click.player(), new Holograms.Stock(click.right() ? other : template, arg, arg.isEmpty() ? "none" : "mine", Material.NAME_TAG, false, false), "", "");
            }
        });
    }

    void forest(Player player, String name, int page) {
        Zones zones = this.plugin.extras().zones();
        Zones.Forest forest = zones.forest(name);
        Consumer<Player> list = who -> this.mines(who, page);
        if (forest == null) {
            this.gone(player, list);
            return;
        }
        Menu menu = this.card(player, this.text(player, "ed-forest-title", "%name%", name), list, who -> this.forest(who, name, page));
        List<String> lore = new ArrayList<>(this.forestLore(player, forest));
        if (WorldGuardBridge.available()) {
            lore.addAll(this.lines(player, "ed-forest-region"));
        }
        menu.set(4, Menu.item(Material.OAK_LOG, Text.color("&e") + name, lore), null);
        this.holoButton(player, menu, "sawmill", null, "");
        this.teleport(player, menu, 20, forest.world, who -> this.visitBeside(who, forest.world, forest.min, forest.max, trunk(forest)));
        menu.set(22, this.item(player, Material.OAK_SAPLING, "ed-forest-scan"), click -> {
            World world = Bukkit.getWorld(forest.world);
            click.player().closeInventory();
            if (world != null) {
                zones.scan(click.player(), forest.name, world, forest.min, forest.max);
            }
        });
        this.sizeButton(player, menu, 31, name, forest.world, forest.min, forest.max, "ed-size-note-forest", who -> this.forest(who, name, page), (who, box) -> {
            World world = Bukkit.getWorld(forest.world);
            if (world == null || zones.forest(name) != forest) {
                return;
            }
            if ((long) (box[1][0] - box[0][0] + 1) * (box[1][1] - box[0][1] + 1) * (box[1][2] - box[0][2] + 1) > Mines.MAX_VOLUME) {
                this.plugin.lang().send(who, "mine-too-big", "%max%", String.valueOf(Mines.MAX_VOLUME));
                return;
            }
            zones.resize(who, forest, world, box[0], box[1]);
            this.plugin.audit(who.getName() + " resized the sawmill " + name + " to " + size(box[0], box[1]));
        });
        menu.set(24, this.item(player, Material.LAVA_BUCKET, "ed-forest-delete"), click -> {
            if (click.shift() && zones.forest(name) == forest) {
                this.plugin.lang().send(click.player(), "zn-removed", "%name%", name);
                this.plugin.extras().mines().deleteForest(click.player(), name);
                this.plugin.audit(click.player().getName() + " deleted the sawmill " + name);
                this.gone(click.player(), list);
            }
        });
        menu.open(player);
    }

    /** Новая шахта в выделенном месте: готовая смесь, копия постройки или лесопилка. / A new mine in the selected place: a ready mix, a copy of a build or a sawmill. */
    void newMine(Player player) {
        Mines mines = this.plugin.extras().mines();
        Zones zones = this.plugin.extras().zones();
        List<String> kinds = new ArrayList<>(List.of("default"));
        kinds.addAll(zones.presets());
        kinds.add("copy");
        if (zones.enabled()) {
            kinds.add("forest");
        }
        Menu menu = this.editor.list(player, this.text(player, "ed-mine-new"), 0, 1, next -> this.newMine(player), who -> this.mines(who, 0));
        menu.set(4, this.item(player, Material.GOLDEN_AXE, "ed-mine-axe"), click -> {
            click.player().closeInventory();
            mines.giveWand(click.player());
        });
        if (this.plugin.extras().realty().enabled() && player.hasPermission(RealtyEditor.PERMISSION)) {
            menu.set(5, this.item(player, Material.LIME_BED, "ed-realty-new"), click -> this.realty.create(click.player()));
        }
        String language = this.plugin.lang().languageOf(player);
        for (int i = 0; i < kinds.size() && i < Auction.INNER.length; i++) {
            String kind = kinds.get(i);
            Map<Material, Integer> blocks = kind.equals("default") ? mines.defaultBlocks() : zones.preset(kind);
            String key = "about-mine-" + kind;
            boolean known = !this.plugin.lang().raw(language, key).equals(key);
            List<String> lore = new ArrayList<>(known ? this.editor.about(player, key) : List.of());
            if (blocks != null) {
                lore.addAll(this.editor.wrap(Mines.describe(blocks)));
                lore.addAll(this.lines(player, "ed-mine-warn"));
            }
            lore.addAll(this.lines(player, "ed-mine-new-click"));
            Material icon = kind.equals("copy") ? Material.PAINTING : kind.equals("forest") ? Material.OAK_SAPLING : blocks == null ? Material.STONE : icon(blocks);
            menu.set(Auction.INNER[i], Menu.item(icon, known ? this.text(player, key + "-name") : Text.color("&e") + kind, lore), click -> {
                if (click.shift() && !click.right()) {
                    click.player().closeInventory();
                    String name = mines.freeName(kind.equals("forest") ? "forest" : "mine");
                    click.player().performCommand(Actions.label(mines, "ibmine") + " create " + name + (kind.equals("default") ? "" : " " + kind));
                }
            });
        }
        menu.open(player);
    }

    // ------------------------------------------------------------------ 1.5.7: size

    /** Что изменяют: имя и карточка, куда вернуться после топорика. / What is being resized: its name and the card to come back to after the axe. */
    private record Resizing(String name, Consumer<Player> card, long until) {
    }

    private final Map<java.util.UUID, Resizing> resizing = new java.util.concurrent.ConcurrentHashMap<>();

    String resizing(Player player) {
        Resizing now = this.resizing.get(player.getUniqueId());
        return now == null || now.until() < System.currentTimeMillis() ? null : now.name(); // забыли про топорик — через 10 минут он снова обычный / forgotten — an ordinary axe again in 10 minutes
    }

    /** Кнопка в чате после топорика: снова та же карточка. / The chat button after the axe: the same card again. */
    void resume(Player player) {
        Resizing now = this.resizing.get(player.getUniqueId());
        if (now != null) {
            now.card().accept(player);
        }
    }

    static String size(int[] min, int[] max) {
        return (max[0] - min[0] + 1) + "×" + (max[1] - min[1] + 1) + "×" + (max[2] - min[2] + 1);
    }

    /** «Изменить размер»: отметили топориком новые углы — Shift+клик ставит их. / "Change the size": mark new corners with the axe, Shift+click applies them. */
    void sizeButton(Player player, Menu menu, int slot, String name, String world, int[] min, int[] max, String note, Consumer<Player> again,
                    java.util.function.BiConsumer<Player, int[][]> apply) {
        Mines mines = this.plugin.extras().mines();
        org.bukkit.Location[] marked = mines.marked(player);
        List<String> lore = new ArrayList<>(this.lines(player, "ed-size-now", "%size%", size(min, max)));
        if (marked == null || !marked[0].getWorld().getName().equals(world)) {
            lore.addAll(this.lines(player, "ed-size-mark", "%world%", world));
            menu.set(slot, Menu.item(Material.SPYGLASS, this.text(player, "ed-size"), lore), click -> {
                this.resizing.put(click.player().getUniqueId(), new Resizing(name, again, System.currentTimeMillis() + 600_000L));
                mines.unmark(click.player());
                click.player().closeInventory();
                mines.giveWand(click.player());
                this.plugin.lang().send(click.player(), "ed-size-how", "%name%", name);
            });
            return;
        }
        int[] low = {Math.min(marked[0].getBlockX(), marked[1].getBlockX()), Math.min(marked[0].getBlockY(), marked[1].getBlockY()), Math.min(marked[0].getBlockZ(), marked[1].getBlockZ())};
        int[] high = {Math.max(marked[0].getBlockX(), marked[1].getBlockX()), Math.max(marked[0].getBlockY(), marked[1].getBlockY()), Math.max(marked[0].getBlockZ(), marked[1].getBlockZ())};
        lore.addAll(this.lines(player, "ed-size-new", "%size%", size(low, high)));
        lore.addAll(this.lines(player, note));
        lore.addAll(this.lines(player, "ed-size-click"));
        menu.set(slot, Menu.glow(Menu.item(Material.SPYGLASS, this.text(player, "ed-size"), lore)), click -> {
            if (click.right()) {
                mines.unmark(click.player()); // отметить заново / mark again
                again.accept(click.player());
            } else if (click.shift()) {
                this.resizing.remove(click.player().getUniqueId());
                mines.unmark(click.player());
                click.player().closeInventory();
                apply.accept(click.player(), new int[][] {low, high});
            }
        });
    }

    /** Встать рядом с зоной, лицом к ней. / Stand beside a zone, facing it. */
    void visitBeside(Player player, String world, int[] min, int[] max, int level) {
        World to = Bukkit.getWorld(world);
        if (to == null) {
            this.plugin.lang().send(player, "ed-statue-noworld", "%world%", world);
            return;
        }
        Actions.beside(this.plugin, player, to, min, max, level);
    }

    /** Высота корней: самые нижние брёвна деревьев, по середине. / The height of the roots: the lowest logs, the middle value. */
    private static int trunk(Zones.Forest forest) {
        int[] low = forest.trees.stream().filter(tree -> !tree.logs.isEmpty()).mapToInt(tree -> tree.logs.stream().mapToInt(log -> log[1]).min().orElse(0)).sorted().toArray();
        return low.length == 0 ? forest.min[1] + 1 : low[low.length / 2];
    }

    // ------------------------------------------------------------------ nearby

    private record Near(double far, ItemStack icon, Consumer<Player> open) {
    }

    /** Всё, что стоит вокруг: клик открывает карточку. / Everything placed around: a click opens its card. */
    void near(Player player, int page) {
        int radius = this.radius.getOrDefault(player.getUniqueId(), RADII[0]);
        List<Near> all = new ArrayList<>();
        if (player.hasPermission("ibeconomy.holo")) {
            Holograms holograms = this.plugin.extras().holograms();
            for (Holograms.Holo holo : holograms.placed(player)) {
                double far = Holograms.distance(player.getLocation(), holo);
                if (far <= radius) {
                    all.add(this.near(player, far, Material.NAME_TAG, "holo", holo.name, holograms.title(player, holo), who -> this.holo(who, holo.id(), 0, true)));
                }
            }
        }
        if (player.hasPermission("ibeconomy.trader.admin")) {
            Traders traders = this.plugin.extras().traders();
            for (String id : traders.ids()) {
                Traders.Trader trader = traders.get(id);
                double far = trader == null || trader.location == null ? Double.POSITIVE_INFINITY : this.far(player, trader.location);
                if (far <= radius) {
                    all.add(this.near(player, far, egg(trader.entity), "trader", id, Text.strip(traders.nameIn(id, false, player)), who -> this.trader(who, id, 0)));
                }
            }
        }
        if (player.hasPermission("ibeconomy.statues.admin")) {
            TopStatues statues = this.plugin.extras().statues();
            for (TopStatues.Statue statue : statues.placed(player)) {
                double far = Editor.distance(player, statue.world, statue.x, statue.y, statue.z);
                if (far <= radius) {
                    all.add(this.near(player, far, Material.ARMOR_STAND, "statue", statue.id, Text.strip(this.editor.statueTitle(player, statue)), who -> this.editor.statue(who, statue.id, 0)));
                }
            }
        }
        if (player.hasPermission(CASES)) {
            Cases cases = this.plugin.extras().cases();
            for (String id : cases.placedIds()) {
                Cases.Placed one = cases.placedCase(id);
                double far = one == null ? Double.POSITIVE_INFINITY : this.far(player, one.block);
                if (far <= radius) {
                    all.add(this.near(player, far, this.caseIcon(one.template), "case", id,
                            cases.template(one.template) == null ? one.template : Text.strip(cases.displayName(one.template, player)), who -> this.placedCase(who, id, 0)));
                }
            }
        }
        if (player.hasPermission(MINES)) {
            for (String name : this.plugin.extras().mines().names()) {
                Mines.Mine mine = this.plugin.extras().mines().mine(name);
                double far = mine == null ? Double.POSITIVE_INFINITY : far(player, mine);
                if (far <= radius) {
                    all.add(this.near(player, far, mineIcon(mine), "mine", name, mine.copy ? this.text(player, "ed-mine-copy") : Mines.describe(mine.blocks), who -> this.mine(who, name, 0)));
                }
            }
            for (String name : this.plugin.extras().zones().forestNames()) {
                Zones.Forest forest = this.plugin.extras().zones().forest(name);
                double far = forest == null ? Double.POSITIVE_INFINITY : far(player, forest);
                if (far <= radius) {
                    all.add(this.near(player, far, Material.OAK_LOG, "mine", name, String.valueOf(forest.trees.size()), who -> this.forest(who, name, 0)));
                }
            }
        }
        RealtyMarket market = this.plugin.extras().realty();
        if (market.enabled() && player.hasPermission(RealtyEditor.PERMISSION)) {
            for (RealtyMarket.Listing listing : market.known()) {
                double far = this.realty.far(player, listing);
                if (far <= radius) {
                    all.add(this.near(player, far, RealtyEditor.icon(listing), "realty", listing.region(), String.join("\n", this.realty.about(player, listing)),
                            who -> this.realty.card(who, listing.record().id(), 0)));
                }
            }
        }
        all.sort(Comparator.comparingDouble(Near::far));
        int at = Editor.page(page, all.size());
        this.leaveNear(player);
        Menu menu = this.editor.list(player, this.text(player, "ed-near"), at, Editor.pages(all.size()), next -> this.near(player, next), this.editor::open);
        menu.set(4, this.item(player, Material.RECOVERY_COMPASS, "ed-near-radius", "%value%", String.valueOf(radius)), click -> {
            int index = 0;
            for (int i = 0; i < RADII.length; i++) {
                index = RADII[i] == radius ? i : index;
            }
            this.radius.put(click.player().getUniqueId(), RADII[(index + (click.right() ? RADII.length - 1 : 1)) % RADII.length]);
            this.near(click.player(), 0);
        });
        this.undoButton(player, menu, 5, who -> this.near(who, at));
        if (all.isEmpty()) {
            menu.set(22, this.item(player, Material.PAPER, "ed-near-none"), null);
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            Near one = all.get(at * Auction.INNER.length + i);
            menu.set(Auction.INNER[i], one.icon(), click -> {
                this.nearby.put(click.player().getUniqueId(), at);
                one.open().accept(click.player());
            });
        }
        menu.open(player);
    }

    private Near near(Player player, double far, Material icon, String kind, String name, String about, Consumer<Player> open) {
        List<String> lore = new ArrayList<>();
        lore.add(Text.color("&7") + this.text(player, "undo-kind-" + kind));
        lore.addAll(this.editor.wrap(Text.strip(Text.color(about))));
        lore.add(this.editor.far(player, far));
        lore.addAll(this.lines(player, "ed-holo-click"));
        return new Near(far, Menu.item(icon == null || !icon.isItem() ? Material.PAPER : icon, Text.color("&e") + name, lore), open);
    }
}

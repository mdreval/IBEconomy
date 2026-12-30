package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.extra.YamlCards.Book;
import com.igrobar.ibeconomy.extra.YamlCards.Field;
import com.igrobar.ibeconomy.extra.YamlCards.Kind;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.6.0: магазины карт (/shop, файл server-shops.yml) мышкой: магазин → категории на своих местах → товары с ценами.
 * 1.6.0: the maps' shops (/shop, server-shops.yml) with the mouse: a shop → its categories in their places → goods with prices.
 */
final class StoreEditor {
    private static final String FILE = ServerShop.FILE;
    private static final int PAGE = 45;
    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    private final YamlCards cards;
    /** Что переставляем: где, id. / What is being moved: where, id. */
    private final Map<UUID, String[]> moving = new ConcurrentHashMap<>();

    StoreEditor(IBEconomy plugin, Editor editor, PlacedEditor placed, YamlCards cards) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
        this.cards = cards;
        cards.along.put("store-good", (player, path, value, changes) -> {
            String key = path.get(path.size() - 1);
            List<String> at = path.subList(0, path.size() - 1);
            ConfigurationSection good = this.section(at);
            if (good == null || !key.equals("price") && !key.equals("price2")) {
                return;
            }
            String currency = key.equals("price2") ? good.getString("currency2", "") : this.currencyAt(at);
            BigDecimal price = Goods.money(String.valueOf(value));
            this.alike(player, at, identity(good), price.divide(BigDecimal.valueOf(Math.max(1, good.getInt("amount", 1))), 6, java.math.RoundingMode.HALF_UP), currency, changes);
        });
    }

    /** Что это за вещь: всё, кроме места, цены и надписей. / What the item is: everything but the place, price and texts. */
    private static Map<String, Object> identity(ConfigurationSection good) {
        Map<String, Object> all = new java.util.TreeMap<>(YamlCards.deep(good));
        all.keySet().removeAll(java.util.Set.of("slot", "amount", "price", "price2", "currency", "currency2", "name", "lore", "color", "glow", "permission", "icon"));
        all.values().removeIf(value -> value == null || value instanceof java.util.Collection<?> list && list.isEmpty());
        all.computeIfPresent("item", (key, value) -> String.valueOf(value).toUpperCase(Locale.ROOT));
        return all;
    }

    /** Валюта первой цены: своя, категории или магазина. / The first price's currency: own, the category's or the shop's. */
    private String currencyAt(List<String> path) {
        for (int depth = path.size(); depth >= 2; depth--) {
            ConfigurationSection one = this.section(path.subList(0, depth));
            if (one != null && one.isSet("currency")) {
                return one.getString("currency", "");
            }
        }
        return "";
    }

    /** Та же вещь в других местах этого магазина получает ту же цену за штуку. / The same item in other places of this shop gets the same price per piece. */
    private void alike(Player player, List<String> from, Map<String, Object> what, BigDecimal unit, String currency, Map<List<String>, Object> changes) {
        if (unit.signum() <= 0) {
            return; // 0 — не продавать именно здесь / 0 — not for sale right here
        }
        ServerShop store = this.plugin.extras().serverShop();
        Currency money = store.money(currency);
        String shop = from.get(1);
        ConfigurationSection categories = this.section(List.of("shops", shop, "categories"));
        int count = 0;
        List<List<String>> places = new ArrayList<>();
        for (String id : categories == null ? List.<String>of() : categories.getKeys(false)) {
            places.add(List.of("shops", shop, "categories", id));
            ConfigurationSection tabs = categories.getConfigurationSection(id + ".tabs");
            if (tabs != null) {
                tabs.getKeys(false).forEach(tab -> places.add(List.of("shops", shop, "categories", id, "tabs", tab)));
            }
        }
        boolean plain = what.size() == 1 && what.containsKey("item");
        for (List<String> place : places) {
            ConfigurationSection items = this.section(at(place, "items"));
            for (String id : items == null ? List.<String>of() : items.getKeys(false)) {
                List<String> path = at(place, "items", id);
                ConfigurationSection good = items.getConfigurationSection(id);
                if (good == null || path.equals(from) || !identity(good).equals(what)) {
                    continue;
                }
                BigDecimal price = money.scale(unit.multiply(BigDecimal.valueOf(Math.max(1, good.getInt("amount", 1)))));
                if (store.money(this.currencyAt(path)).id().equals(money.id())) {
                    changes.put(at(path, "price"), YamlCards.neat(price.doubleValue()));
                    count++;
                } else if (Goods.money(good.getString("price2")).signum() > 0 && store.money(good.getString("currency2", "")).id().equals(money.id())) {
                    changes.put(at(path, "price2"), YamlCards.neat(price.doubleValue()));
                    count++;
                }
            }
            // своя цена в категории, что собирается сама: 0 (не продаётся) не трогаем / an own price in an automatic category: 0 (not for sale) stays
            List<String> own = at(place, "prices", String.valueOf(what.get("item")));
            ConfigurationSection prices = plain ? this.section(at(place, "prices")) : null;
            if (prices != null && !own.equals(from) && prices.isSet(own.get(own.size() - 1))) {
                ConfigurationSection full = this.section(own);
                String old = full != null ? full.getString("buy") : prices.getString(own.get(own.size() - 1));
                String now = full != null && full.isSet("currency") ? full.getString("currency") : this.currencyAt(place);
                if (Goods.money(old).signum() > 0 && store.money(now).id().equals(money.id())) {
                    changes.put(full != null ? at(own, "buy") : own, YamlCards.neat(money.scale(unit).doubleValue()));
                    count++;
                }
            }
        }
        if (count > 0) {
            this.plugin.lang().send(player, "st-alike", "%count%", String.valueOf(count));
        }
    }

    private String text(Player player, String key, Object... values) {
        return this.placed.text(player, key, values);
    }

    private String look(Player player, String raw) {
        return Look.text(this.plugin, player, raw);
    }

    private ConfigurationSection section(List<String> path) {
        return this.cards.yaml(FILE).getConfigurationSection(String.join(".", path));
    }

    // ------------------------------------------------------------------ books

    private static Book shopBook(String shop) {
        return MoreBooks.card("store", FILE, "shops." + shop, Material.EMERALD_BLOCK, MoreBooks.on("enabled", Material.LEVER), MoreBooks.maps(), MoreBooks.t("title", Material.OAK_SIGN),
                MoreBooks.c("currency"), MoreBooks.n("markup", Material.GOLD_INGOT, 0.5, 1, 1000).as("cd-store-markup"), MoreBooks.n("rows", Material.LADDER, 1, 3, 6),
                new Field("frame", Kind.CHOICE, Material.GRAY_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS), new Field("corner", Kind.CHOICE, Material.BLACK_STAINED_GLASS_PANE, 1, PrivatWindow.GLASS));
    }

    private static Book categoryBook(List<String> base) {
        return new Book("store-cat", FILE, base, Material.CHEST, List.of(MoreBooks.name(), new Field("icon", Kind.ICON, Material.ITEM_FRAME), MoreBooks.l("lore", Material.PAPER), MoreBooks.on("enabled", Material.LEVER),
                MoreBooks.n("markup", Material.GOLD_INGOT, 0.5, 1, 1000).as("cd-store-markup"), MoreBooks.c("currency"), MoreBooks.on("sell", Material.HOPPER).as("cd-store-sell"), MoreBooks.on("glow", Material.GLOWSTONE_DUST).ifPresent(),
                MoreBooks.t("permission", Material.TRIPWIRE_HOOK).as("cd-store-permission")), List.of(), List.of(), Map.of(), false, false);
    }

    /** Категория-кнопка (стикеры, киты, бустеры): цены и товары — не её, а того окна, которое она открывает. / A category that is a button (stickers, kits, boosters): prices and goods are not its own but of the window it opens. */
    private static Book buttonBook(List<String> base) {
        return new Book("store-cat", FILE, base, Material.CHEST, List.of(MoreBooks.name(), new Field("icon", Kind.ICON, Material.ITEM_FRAME), MoreBooks.l("lore", Material.PAPER), MoreBooks.on("enabled", Material.LEVER),
                MoreBooks.t("permission", Material.TRIPWIRE_HOOK).as("cd-store-permission"), new Field("action", Kind.ACTION, Material.COMMAND_BLOCK).as("cd-store-action")), List.of(), List.of(), Map.of(), false, false);
    }

    /** Категория-кнопка, у которой в редакторе есть своё содержимое. / A category that is a button with contents of its own in the editor. */
    private static boolean inside(ConfigurationSection one) {
        return List.of("stickers", "boosters", "kits", "open:traders").contains(one.getString("action", "").trim().toLowerCase(java.util.Locale.ROOT));
    }

    /** Карточка категории. / A category's card. */
    private void category(Player player, List<String> base, String id, Consumer<Player> back) {
        ConfigurationSection one = this.section(at(base, id));
        boolean button = one != null && !one.getString("action", "").isBlank();
        this.cards.card(player, button ? buttonBook(base) : categoryBook(base), id, back);
    }

    private static Book goodBook(List<String> base) {
        return new Book("store-good", FILE, base, Material.CHEST, List.of(MoreBooks.n("price", Material.GOLD_INGOT, 10), MoreBooks.c("currency"), MoreBooks.n("price2", Material.EMERALD, 10).as("cd-store-price2"),
                MoreBooks.c("currency2").as("cd-store-currency2"), MoreBooks.n("amount", Material.CHEST, 1, 1, 64), MoreBooks.l("enchants", Material.ENCHANTED_BOOK).as("cd-store-enchants"), MoreBooks.name(), MoreBooks.l("lore", Material.PAPER),
                new Field("glow", Kind.BOOL, Material.GLOWSTONE_DUST), MoreBooks.t("permission", Material.TRIPWIRE_HOOK).as("cd-store-permission"), MoreBooks.n("levels", Material.EXPERIENCE_BOTTLE, 1).as("cd-store-levels"), MoreBooks.l("commands", Material.COMMAND_BLOCK).as("cd-store-commands")),
                List.of(), List.of(), Map.of(), false, true);
    }

    private static List<String> at(List<String> base, String... more) {
        List<String> all = new ArrayList<>(base);
        all.addAll(List.of(more));
        return all;
    }

    /** categories.gear.tabs.armor. */
    private static List<String> path(String shop, List<String> keys) {
        List<String> all = new ArrayList<>(List.of("shops", shop));
        for (int i = 0; i < keys.size(); i++) {
            all.add(i == 0 ? "categories" : "tabs");
            all.add(keys.get(i));
        }
        return all;
    }

    // ------------------------------------------------------------------ shops

    private String group(String shop) {
        List<String> maps = this.cards.yaml(FILE).getStringList("shops." + shop + ".maps");
        String group = maps.isEmpty() ? null : this.plugin.service().groups().resolve(maps.get(0));
        return group != null ? group : maps.isEmpty() ? "default" : maps.get(0);
    }

    private String title(Player player, String shop) {
        List<String> names = new ArrayList<>();
        for (String map : this.cards.yaml(FILE).getStringList("shops." + shop + ".maps")) {
            String group = this.plugin.service().groups().resolve(map);
            if (group == null && org.bukkit.Bukkit.getWorld(map) == null) {
                continue; // такой карты на сервере нет / no such map on this server
            }
            String name = Text.strip(group == null ? map : this.plugin.groupDisplayName(group, player));
            if (!names.contains(name)) {
                names.add(name);
            }
        }
        return names.isEmpty() ? shop : String.join(", ", names);
    }

    void shops(Player player, Consumer<Player> back) {
        this.shops(player, 0, back);
    }

    private void shops(Player player, int page, Consumer<Player> back) {
        this.moving.remove(player.getUniqueId());
        ConfigurationSection all = this.section(List.of("shops"));
        List<String> ids = all == null ? List.of() : all.getKeys(false).stream().filter(all::isConfigurationSection).toList();
        int at = Editor.page(page, ids.size());
        Consumer<Player> again = who -> this.shops(who, at, back);
        Menu menu = this.editor.list(player, this.text(player, "sto-title"), at, Editor.pages(ids.size()), next -> this.shops(player, next, back), back);
        menu.set(3, this.placed.item(player, Material.BOOK, "sto-help"), null);
        menu.set(4, this.placed.item(player, Material.LIME_DYE, "st-new-shop"), click -> this.newShop(click.player(), ids, again));
        this.placed.undoButton(player, menu, 5, again);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < ids.size(); i++) {
            String id = ids.get(at * Auction.INNER.length + i);
            ConfigurationSection one = all.getConfigurationSection(id);
            ConfigurationSection categories = one.getConfigurationSection("categories");
            boolean on = one.getBoolean("enabled", true);
            Material frame = Menu.material(one.getString("frame", ""), null);
            String color = frame == null ? "" : frame.name().replaceFirst("_STAINED_GLASS_PANE$", "");
            menu.set(Auction.INNER[i], Menu.item(on ? Menu.material(color + "_SHULKER_BOX", Material.EMERALD_BLOCK) : Material.GRAY_DYE, this.text(player, "st-shop", "%map%", this.title(player, id)),
                    this.placed.lines(player, "st-shop-lore", "%id%", id, "%count%", String.valueOf(categories == null ? 0 : categories.getKeys(false).size()))), click -> {
                if (click.right()) {
                    this.cards.card(click.player(), shopBook(id), null, again);
                } else {
                    this.shop(click.player(), id, false, again);
                }
            });
        }
        menu.open(player);
    }

    /** Новый магазин для другой карты: пустой, админ наполнит. / A new shop for another map: empty, the admin fills it. */
    private void newShop(Player player, List<String> taken, Consumer<Player> back) {
        this.placed.pick(player, this.text(player, "st-new-shop"), this.placed.mapOptions(player, List.of(), List.of()), "", 0, map -> {
            String wanted = map.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "-");
            String id = wanted;
            for (int i = 2; taken.contains(id); i++) {
                id = wanted + "-" + i;
            }
            Map<List<String>, Object> all = new LinkedHashMap<>();
            YamlCards.map("enabled", true, "maps", List.of(map), "title", "&8{t:ss-title}", "rows", 6, "frame", "LIGHT_BLUE_STAINED_GLASS_PANE", "corner", "BLUE_STAINED_GLASS_PANE", "currency", "", "markup", 5)
                    .forEach(this.at(all, List.of("shops", id)));
            YamlCards.map("slot", 10, "icon", "CHEST", "name", "&6&l{t:ss-cat-valuables}", "lore", List.of("{t:ss-lore-valuables}"), "items", Map.of())
                    .forEach(this.at(all, List.of("shops", id, "categories", "goods")));
            String made = id;
            if (this.cards.write(player, FILE, id, "create", all)) {
                this.shop(player, made, false, back);
            } else {
                back.accept(player);
            }
        }, back);
    }

    private java.util.function.BiConsumer<String, Object> at(Map<List<String>, Object> all, List<String> base) {
        return (key, value) -> all.put(at(base, key), value);
    }

    // ------------------------------------------------------------------ one shop

    /** Магазин, каким его видит игрок: категории на своих местах. / The shop the way a player sees it: categories in their places. */
    private void shop(Player player, String shop, boolean low, Consumer<Player> back) {
        ConfigurationSection root = this.section(List.of("shops", shop));
        if (root == null) {
            back.accept(player);
            return;
        }
        ConfigurationSection categories = root.getConfigurationSection("categories");
        int all = Math.max(3, Math.min(6, root.getInt("rows", 5)));
        int rows = Math.min(5, all);
        int shift = all == 6 && low ? 9 : 0;
        Map<Integer, String> bySlot = new HashMap<>();
        List<String> hidden = new ArrayList<>();
        for (String id : categories == null ? List.<String>of() : categories.getKeys(false)) {
            int slot = categories.getInt(id + ".slot", -1);
            if (categories.isConfigurationSection(id)) {
                if (slot < 0 || slot >= all * 9 || bySlot.putIfAbsent(slot, id) != null) {
                    hidden.add(id);
                }
            }
        }
        Consumer<Player> again = who -> this.shop(who, shop, low, back);
        String key = "shop:" + shop;
        String[] held = this.moving.get(player.getUniqueId());
        boolean moves = held != null && held[0].equals(key);
        Material frame = Menu.material(root.getString("frame", ""), null);
        Menu menu = new Menu(rows + 1, Menu.fit(Text.strip(this.text(player, moves ? "me-moving" : "me-editing", "%name%", this.title(player, shop))))).noSite().noHome();
        for (int cell = 0; cell < rows * 9; cell++) {
            int slot = cell + shift;
            String id = bySlot.get(slot);
            if (id == null && !hidden.isEmpty() && slot % 9 != 0 && slot % 9 != 8 && slot > 9 && slot < (all - 1) * 9) {
                id = hidden.remove(0); // без места или на занятом: показать, чтобы можно было поправить / without a place or on a taken one: shown so it can be fixed
            }
            if (id == null) {
                boolean edge = slot < 9 || slot >= (all - 1) * 9 || slot % 9 == 0 || slot % 9 == 8;
                ItemStack empty = this.placed.item(player, edge && frame != null ? frame : Material.LIGHT_GRAY_STAINED_GLASS_PANE, moves ? "st-put-here" : "st-empty");
                menu.set(cell, empty, click -> {
                    if (this.moving.get(click.player().getUniqueId()) != null) {
                        this.drop(click.player(), key, List.of("shops", shop, "categories"), slot, bySlot);
                        again.accept(click.player());
                    } else {
                        this.newCategory(click.player(), shop, slot, again);
                    }
                });
                continue;
            }
            String category = id;
            ConfigurationSection one = categories.getConfigurationSection(id);
            boolean on = one.getBoolean("enabled", true);
            List<String> lore = new ArrayList<>();
            if (!on) {
                lore.addAll(this.placed.lines(player, "st-off"));
            }
            for (String line : one.getStringList("lore")) {
                lore.addAll(List.of(this.look(player, line).split("\n")));
            }
            lore.add(Text.color("&8" + id));
            lore.addAll(this.placed.lines(player, moves ? "me-click-swap" : inside(one) ? "st-button-lore" : one.getString("action", "").isBlank() ? "st-category-lore" : "st-button-only"));
            ItemStack icon = Menu.item(on ? Menu.material(one.getString("icon"), Material.CHEST) : Material.GRAY_DYE, this.look(player, one.getString("name", id)), lore);
            menu.set(cell, moves && held[1].equals(id) || !moves && one.getBoolean("glow", false) ? Menu.glow(icon) : icon, click -> {
                Player who = click.player();
                if (this.moving.get(who.getUniqueId()) != null) {
                    this.drop(who, key, List.of("shops", shop, "categories"), slot, bySlot);
                    again.accept(who);
                } else if (click.shift()) {
                    this.moving.put(who.getUniqueId(), new String[] {key, category});
                    again.accept(who);
                } else if (click.right()) {
                    this.category(who, List.of("shops", shop, "categories"), category, again);
                } else {
                    this.enter(who, shop, List.of(category), again);
                }
            });
        }
        int base = rows * 9;
        this.backAndMoves(player, menu, base, moves, again, back);
        if (all == 6) {
            menu.set(base + 2, this.placed.item(player, low ? Material.SPECTRAL_ARROW : Material.LADDER, low ? "me-upper" : "me-lower"), click -> this.shop(click.player(), shop, !low, back));
        }
        menu.set(base + 3, this.placed.item(player, Material.BOOK, "sto-help"), null);
        this.placed.undoButton(player, menu, base + 4, again);
        menu.set(base + 5, this.placed.item(player, Material.COMPARATOR, "st-settings"), click -> this.cards.card(click.player(), shopBook(shop), null, again));
        menu.set(base + 6, this.placed.item(player, Material.ENDER_EYE, "me-look"), click -> {
            click.player().closeInventory();
            this.plugin.extras().serverShop().open(click.player(), shop);
        });
        menu.open(player);
    }

    private void backAndMoves(Player player, Menu menu, int base, boolean moves, Consumer<Player> again, Consumer<Player> back) {
        menu.set(base, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> {
            this.moving.remove(click.player().getUniqueId());
            back.accept(click.player());
        });
        if (moves) {
            menu.set(base + 1, this.placed.item(player, Material.BARRIER, "me-cancel-move"), click -> {
                this.moving.remove(click.player().getUniqueId());
                again.accept(click.player());
            });
        }
    }

    /** Поставить на клетку; что там было — на прежнее место. / Put on a cell; what was there goes to the former one. */
    private void drop(Player player, String key, List<String> base, int slot, Map<Integer, String> bySlot) {
        String[] held = this.moving.remove(player.getUniqueId());
        if (held == null || !held[0].equals(key)) {
            return;
        }
        ConfigurationSection all = this.section(base);
        if (all == null || !all.isConfigurationSection(held[1])) {
            return;
        }
        int old = all.getInt(held[1] + ".slot", -1);
        String other = bySlot.get(slot);
        if (held[1].equals(other)) {
            return;
        }
        Map<List<String>, Object> changes = new LinkedHashMap<>();
        changes.put(at(base, held[1], "slot"), slot);
        if (other != null && old >= 0) {
            changes.put(at(base, other, "slot"), old);
        }
        this.cards.write(player, FILE, held[1], "move", changes);
    }

    /** Пустая клетка: своя категория или готовая группа предметов. / An empty cell: an own category or a ready group of items. */
    private void newCategory(Player player, String shop, int slot, Consumer<Player> back) {
        List<PlacedEditor.Option> options = new ArrayList<>();
        options.add(new PlacedEditor.Option("#own", Material.LIME_DYE, this.text(player, "st-own-category"), this.placed.lines(player, "st-own-category-lore")));
        Map<Material, String> all = ShopCatalog.all();
        for (String group : ShopCatalog.GROUPS) {
            List<Material> items = ShopCatalog.of(all, group);
            options.add(new PlacedEditor.Option(group, items.isEmpty() ? Material.CHEST : items.get(0), Text.color("&e") + Text.strip(this.look(player, "{t:ss-cat-" + group + "}")), this.placed.lines(player, "st-auto-lore", "%count%", String.valueOf(items.size()))));
        }
        this.placed.pick(player, this.text(player, "st-empty"), options, "", 0, chosen -> {
            ConfigurationSection categories = this.section(List.of("shops", shop, "categories"));
            String wanted = chosen.equals("#own") ? "own" : chosen;
            String id = wanted;
            for (int i = 2; categories != null && categories.contains(id); i++) {
                id = wanted + "-" + i;
            }
            Map<String, Object> values = chosen.equals("#own") ? YamlCards.map("slot", slot, "icon", "CHEST", "name", "&e" + Text.strip(this.text(player, "st-own-name")), "lore", List.of(), "items", Map.of())
                    : YamlCards.map("slot", slot, "icon", ShopCatalog.of(all, chosen).stream().findFirst().orElse(Material.CHEST).name(), "name", "&e&l{t:ss-cat-" + chosen + "}", "lore", List.of("{t:ss-lore-" + chosen + "}"), "currency", "", "auto", chosen); // цены /sell — в основной валюте / /sell prices are in the primary currency
            Map<List<String>, Object> changes = new LinkedHashMap<>();
            values.forEach(this.at(changes, List.of("shops", shop, "categories", id)));
            if (this.cards.write(player, FILE, id, "create", changes)) {
                this.cards.card(player, categoryBook(List.of("shops", shop, "categories")), id, back);
            } else {
                back.accept(player);
            }
        }, back);
    }

    // ------------------------------------------------------------------ a category

    private void enter(Player player, String shop, List<String> keys, Consumer<Player> back) {
        ConfigurationSection one = this.section(path(shop, keys));
        if (one == null) {
            back.accept(player);
        } else if (!one.getString("action", "").isBlank()) {
            switch (one.getString("action", "").trim().toLowerCase(java.util.Locale.ROOT)) {
                // товары этой кнопки — в своём разделе редактора / the goods of this button are in their own section of the editor
                case "stickers" -> this.cards.list(player, MoreBooks.stickers(), 0, back);
                case "boosters" -> this.cards.list(player, MoreBooks.boosters(), 0, back);
                case "kits" -> this.editor.kits(player, back);
                case "open:traders" -> this.editor.prices(player, back);
                default -> {
                    List<String> base = path(shop, keys);
                    this.category(player, base.subList(0, base.size() - 1), keys.get(keys.size() - 1), back);
                }
            }
        } else if (one.isConfigurationSection("tabs")) {
            this.tabs(player, shop, keys, back);
        } else {
            this.goods(player, shop, keys, 0, back);
        }
    }

    private void tabs(Player player, String shop, List<String> keys, Consumer<Player> back) {
        List<String> base = path(shop, keys);
        ConfigurationSection tabs = this.section(at(base, "tabs"));
        Consumer<Player> again = who -> this.tabs(who, shop, keys, back);
        Menu menu = this.editor.list(player, Menu.fit(Text.strip(this.look(player, this.section(base).getString("name", "")))), 0, 1, next -> {
        }, back);
        this.placed.undoButton(player, menu, 5, again);
        int i = 0;
        for (String id : tabs.getKeys(false)) {
            ConfigurationSection one = tabs.getConfigurationSection(id);
            if (one == null || i >= Auction.INNER.length) {
                continue;
            }
            List<String> lore = new ArrayList<>();
            for (String line : one.getStringList("lore")) {
                lore.addAll(List.of(this.look(player, line).split("\n")));
            }
            lore.addAll(this.placed.lines(player, "st-tab-lore"));
            menu.set(Auction.INNER[i++], Menu.item(one.getBoolean("enabled", true) ? Menu.material(one.getString("icon"), Material.CHEST) : Material.GRAY_DYE, this.look(player, one.getString("name", id)), lore), click -> {
                if (click.right()) {
                    this.category(click.player(), at(base, "tabs"), id, again);
                } else {
                    this.enter(click.player(), shop, List.of(keys.get(0), id), again);
                }
            });
        }
        menu.open(player);
    }

    private void goods(Player player, String shop, List<String> keys, int page, Consumer<Player> back) {
        ServerShop store = this.plugin.extras().serverShop();
        List<String> base = path(shop, keys);
        ConfigurationSection section = this.section(base);
        ServerShop.Category category = section == null ? null : store.draft(this.section(List.of("shops", shop)), shop, keys);
        if (category == null) {
            back.accept(player);
            return;
        }
        String group = this.group(shop);
        ConfigurationSection items = section.getConfigurationSection("items");
        List<Object> all = new ArrayList<>(category.materials);
        List<String> ids = items == null ? List.of() : items.getKeys(false).stream().filter(items::isConfigurationSection).toList();
        boolean slots = category.materials.isEmpty() && ids.stream().anyMatch(id -> items.getInt(id + ".slot", -1) >= 0);
        all.addAll(ids);
        int pages = slots ? 1 : Math.max(1, (all.size() + PAGE - 1) / PAGE);
        int at = Math.max(0, Math.min(pages - 1, page));
        Consumer<Player> again = who -> this.goods(who, shop, keys, at, back);
        String key = String.join(".", base);
        String[] held = this.moving.get(player.getUniqueId());
        boolean moves = slots && held != null && held[0].equals(key);
        String name = Text.strip(this.look(player, category.name));
        Menu menu = new Menu(6, Menu.fit(moves ? Text.strip(this.text(player, "me-moving", "%name%", name)) : name + (pages > 1 ? " (" + (at + 1) + "/" + pages + ")" : ""))).noSite().noHome();
        Map<Integer, Object> cells = new HashMap<>();
        Map<Integer, String> bySlot = new HashMap<>();
        if (slots) {
            List<String> rest = new ArrayList<>();
            for (String id : ids) {
                int slot = items.getInt(id + ".slot", -1);
                if (slot >= 0 && slot < PAGE && cells.putIfAbsent(slot, id) == null) {
                    bySlot.put(slot, id);
                } else {
                    rest.add(id);
                }
            }
            for (int slot = 0; slot < PAGE && !rest.isEmpty(); slot++) {
                if (!cells.containsKey(slot)) {
                    cells.put(slot, rest.remove(0));
                }
            }
        } else {
            for (int i = 0; i < PAGE && at * PAGE + i < all.size(); i++) {
                cells.put(i, all.get(at * PAGE + i));
            }
        }
        Map<String, Goods.Good> goods = new HashMap<>();
        category.goods.forEach(good -> goods.put(good.id(), good));
        for (int cell = 0; cell < PAGE; cell++) {
            int slot = cell;
            Object one = cells.get(cell);
            if (one instanceof Material material) {
                menu.set(cell, this.auto(player, store, category, material, group), click -> this.autoClick(click, category, at(base, "prices", material.name()), material, again));
            } else if (one instanceof String id) {
                ItemStack icon = this.good(player, store, category, items.getConfigurationSection(id), goods.get(id), id, moves ? "me-click-swap" : slots ? "st-good-slot-lore" : "st-good-lore");
                menu.set(cell, moves && held[1].equals(id) ? Menu.glow(icon) : icon, click -> {
                    Player who = click.player();
                    if (this.moving.get(who.getUniqueId()) != null) {
                        this.drop(who, key, at(base, "items"), slot, bySlot);
                    } else if (click.shift() && click.right()) {
                        this.cards.write(who, FILE, id, "delete", YamlCards.single(at(base, "items", id), null));
                    } else if (click.shift() && slots) {
                        this.moving.put(who.getUniqueId(), new String[] {key, id});
                    } else if (click.shift()) {
                        this.cards.up(who, goodBook(at(base, "items")), id);
                    } else {
                        this.cards.card(who, goodBook(at(base, "items")), id, again);
                        return;
                    }
                    again.accept(who);
                });
            } else if (moves) {
                menu.set(cell, this.placed.item(player, Material.LIGHT_GRAY_STAINED_GLASS_PANE, "st-put-here"), click -> {
                    this.drop(click.player(), key, at(base, "items"), slot, bySlot);
                    again.accept(click.player());
                });
            }
        }
        this.backAndMoves(player, menu, PAGE, moves, again, back);
        if (at > 0) {
            menu.set(47, Menu.item(Material.SPECTRAL_ARROW, this.text(player, "ss-prev"), List.of()), click -> this.goods(click.player(), shop, keys, at - 1, back));
        }
        this.placed.undoButton(player, menu, 49, again);
        menu.set(50, this.placed.item(player, Material.COMPARATOR, "st-category-settings"), click -> this.cards.card(click.player(), categoryBook(base.subList(0, base.size() - 1)), keys.get(keys.size() - 1), who -> {
            if (this.section(base) == null) {
                back.accept(who);
            } else {
                again.accept(who);
            }
        }));
        if (at < pages - 1) {
            menu.set(51, Menu.item(Material.SPECTRAL_ARROW, this.text(player, "ss-next"), List.of()), click -> this.goods(click.player(), shop, keys, at + 1, back));
        }
        menu.set(53, this.placed.item(player, Material.LIME_DYE, category.auto ? "st-add-auto" : "st-add"), null);
        menu.onInventory(item -> {
            this.moving.remove(player.getUniqueId());
            if (category.auto && !item.hasItemMeta()) {
                Material material = item.getType();
                if (category.materials.contains(material)) {
                    this.askPrice(player, at(base, "prices", material.name()), material, again);
                    return;
                }
                Map<List<String>, Object> changes = new LinkedHashMap<>();
                List<String> add = new ArrayList<>(section.getStringList("add"));
                List<String> removed = new ArrayList<>(section.getStringList("remove"));
                if (removed.removeIf(material.name()::equalsIgnoreCase)) {
                    changes.put(at(base, "remove"), removed);
                }
                add.add(material.name());
                changes.put(at(base, "add"), add);
                this.cards.write(player, FILE, material.name(), "create", changes);
                this.askPrice(player, at(base, "prices", material.name()), material, again);
                return;
            }
            this.addGood(player, base, items, item, slots, cells, again);
        });
        menu.open(player);
    }

    private void addGood(Player player, List<String> base, ConfigurationSection items, ItemStack item, boolean slots, Map<Integer, Object> cells, Consumer<Player> again) {
        String wanted = item.getType().name().toLowerCase(Locale.ROOT).replace('_', '-');
        String id = wanted;
        for (int i = 2; items != null && items.contains(id); i++) {
            id = wanted + "-" + i;
        }
        Map<String, Object> values = new LinkedHashMap<>();
        if (slots) {
            int free = 0;
            while (free < PAGE && cells.containsKey(free)) {
                free++;
            }
            if (free < PAGE) {
                values.put("slot", free);
            }
        }
        ItemStack single = item.clone();
        single.setAmount(1);
        values.put("item", Loot.write(single));
        values.put("amount", item.getAmount());
        values.put("price", 100);
        Map<List<String>, Object> changes = new LinkedHashMap<>();
        values.forEach(this.at(changes, at(base, "items", id)));
        if (this.cards.write(player, FILE, id, "create", changes)) {
            this.cards.card(player, goodBook(at(base, "items")), id, again);
        } else {
            again.accept(player);
        }
    }

    // ------------------------------------------------------------------ goods with prices

    /** Предмет auto-категории: цена сама или своя. / An auto category's item: an automatic or an own price. */
    private ItemStack auto(Player player, ServerShop store, ServerShop.Category category, Material material, String group) {
        Currency currency = store.currencyOf(category, material);
        BigDecimal buy = store.buyPrice(player, category, material, group);
        BigDecimal sell = store.sellPrice(player, category, material, group);
        boolean own = category.prices != null && category.prices.isSet(material.name());
        ConfigurationSection full = own ? category.prices.getConfigurationSection(material.name()) : null;
        BigDecimal typed = own ? Goods.money(full != null ? full.getString("buy") : category.prices.getString(material.name())) : null;
        List<String> lore = new ArrayList<>();
        if (buy == null) {
            lore.addAll(this.placed.lines(player, own ? "st-not-sold" : "st-no-price"));
        } else {
            lore.addAll(this.placed.lines(player, own ? "st-own-price" : "st-auto-price", "%price%", currency.format(buy)));
            if (own && typed.compareTo(buy) < 0) {
                lore.addAll(this.placed.lines(player, "st-raised", "%price%", currency.format(typed)));
            }
        }
        if (sell != null) {
            Currency payout = this.plugin.extras().sell().currency();
            lore.addAll(this.placed.lines(player, "st-sell-price", "%price%", payout.format(payout.scale(sell))));
        }
        lore.add("");
        lore.addAll(this.placed.lines(player, own && buy != null ? "st-own-click" : own ? "st-not-sold-click" : "st-auto-click"));
        ItemStack icon = Menu.item(material, (buy == null ? Text.color("&c") : Text.color("&e")) + Auction.itemName(new ItemStack(material)), lore);
        return own && buy != null ? Menu.glow(icon) : icon;
    }

    private void autoClick(Menu.Click click, ServerShop.Category category, List<String> path, Material material, Consumer<Player> again) {
        Player player = click.player();
        boolean own = category.prices != null && category.prices.isSet(material.name());
        if (click.shift() && click.right()) {
            // не продавать ↔ снова сама / not for sale ↔ automatic again
            this.cards.write(player, FILE, Auction.itemName(new ItemStack(material)), "edit", YamlCards.single(path, own ? null : 0));
            again.accept(player);
        } else if (click.right() && own) {
            ConfigurationSection full = category.prices.getConfigurationSection(material.name());
            String price = full != null ? full.getString("buy", "0") : category.prices.getString(material.name(), "0");
            List<Currency> all = new ArrayList<>(this.plugin.service().currencyManager().all());
            String now = this.plugin.extras().serverShop().currencyOf(category, material).id();
            int at = 0;
            while (at < all.size() - 1 && !all.get(at).id().equals(now)) {
                at++;
            }
            this.cards.write(player, FILE, Auction.itemName(new ItemStack(material)), "edit", YamlCards.single(path, YamlCards.map("buy", number(price), "currency", all.get((at + 1) % all.size()).id())));
            again.accept(player);
        } else {
            this.askPrice(player, path, material, again);
        }
    }

    private static Object number(String price) {
        BigDecimal value = Money.parse(price);
        return value == null ? (Object) price : YamlCards.neat(value.doubleValue());
    }

    private void askPrice(Player player, List<String> path, Material material, Consumer<Player> again) {
        this.editor.ask(player, "st-ask-price", typed -> {
            String text = typed.strip();
            BigDecimal value = Money.parse(text);
            if (text.equalsIgnoreCase("auto")) {
                this.cards.write(player, FILE, Auction.itemName(new ItemStack(material)), "edit", YamlCards.single(path, null));
            } else if (value == null || value.signum() < 0) {
                this.plugin.lang().send(player, "invalid-amount", "%input%", typed);
            } else {
                // своя валюта у предмета остаётся / the item keeps its own currency
                boolean full = this.cards.yaml(FILE).isConfigurationSection(String.join(".", path));
                Map<List<String>, Object> changes = YamlCards.single(full ? at(path, "buy") : path, number(text));
                String currency = full && this.section(path).isSet("currency") ? this.section(path).getString("currency") : this.currencyAt(path.subList(0, path.size() - 2));
                this.alike(player, path, Map.of("item", material.name()), value, currency, changes);
                this.cards.write(player, FILE, Auction.itemName(new ItemStack(material)), "edit", changes);
            }
            again.accept(player);
        }, "%item%", Auction.itemName(new ItemStack(material)));
    }

    /** Свой товар. / An own good. */
    private ItemStack good(Player player, ServerShop store, ServerShop.Category category, ConfigurationSection one, Goods.Good good, String id, String clicks) {
        List<String> lore = new ArrayList<>();
        Currency first = store.money(one.getString("currency", category.currency));
        BigDecimal price = Goods.money(one.getString("price"));
        lore.addAll(price.signum() > 0 ? this.placed.lines(player, "st-good-price", "%price%", first.format(price)) : this.placed.lines(player, "st-not-sold"));
        BigDecimal second = Goods.money(one.getString("price2"));
        if (second.signum() > 0) {
            lore.addAll(this.placed.lines(player, "st-good-price2", "%price%", store.money(one.getString("currency2", "")).format(second)));
        }
        if (good == null) {
            lore.addAll(this.placed.lines(player, "st-no-item", "%item%", one.getString("item", "?").length() > 30 ? "?" : one.getString("item", "?")));
        }
        lore.add(Text.color("&8" + id));
        lore.add("");
        lore.addAll(this.placed.lines(player, clicks));
        ItemStack icon = good == null ? new ItemStack(Material.BARRIER) : good.look();
        var meta = icon.getItemMeta();
        if (meta != null) {
            List<String> full = new ArrayList<>(meta.hasLore() ? meta.getLore() : List.of());
            full.addAll(lore);
            meta.setLore(full);
            if (good == null) {
                meta.setDisplayName(Text.color("&c" + id));
            } else if (good.name() != null) {
                meta.setDisplayName(this.look(player, good.name()));
            }
            icon.setItemMeta(meta);
        }
        return icon;
    }
}

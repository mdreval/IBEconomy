package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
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
 * 1.5.7: донат-магазины и магазин приватов мышкой, из списка меню в /ibe editor. Донат-магазин показан как у игроков: ключ или товар —
 * переставить, поменять кейс, количество, цену, валюту; пустая клетка — новый. Магазин приватов: блоки с ценой 0 серые, поставили цену — продаётся.
 * 1.5.7: donation shops and the private block shop with the mouse, from the menu list in /ibe editor. A donation shop is shown as players see it:
 * move a key or an item, change its case, amount, price, currency; an empty cell — a new one. Private blocks: those with price 0 are grey, set a price
 * and it is on sale.
 */
final class ShopEditor {
    static final String PERMISSION = "ibeconomy.admin";
    private static final String FILE = "shop.yml";
    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    private final YamlCards cards;
    /** Товар «в руке»: магазин, id. / The item being moved: shop, id. */
    private final Map<UUID, String[]> moving = new ConcurrentHashMap<>();

    ShopEditor(IBEconomy plugin, Editor editor, PlacedEditor placed, YamlCards cards) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
        this.cards = cards;
    }

    private String text(Player player, String key, Object... values) {
        return this.placed.text(player, key, values);
    }

    private ConfigurationSection section(String shop) {
        return this.cards.yaml(FILE).getConfigurationSection("shops." + shop);
    }

    private String defaultCurrency() {
        return this.plugin.extras().shop().currency(null).id();
    }

    // ------------------------------------------------------------------ donation shops

    private String title(Player player, String shop) {
        if (shop.equalsIgnoreCase("default")) {
            return this.text(player, "se-default");
        }
        ConfigurationSection section = this.section(shop);
        if (battle(section)) {
            return Text.color("&f") + Text.strip(this.text(player, "bi-title"));
        }
        String group = section == null || this.plugin.extras().shop().named(shop, section) ? null : this.plugin.service().groups().resolve(shop);
        return group == null ? shop : Text.color("&f") + Text.strip(this.plugin.groupDisplayName(group, player));
    }

    /** 1.6.0: окно «Предметы для боя», а не отдельный магазин. / The "Battle items" window, not a separate shop. */
    private static boolean battle(ConfigurationSection section) {
        return section != null && section.getString("feature", "").equals("battle");
    }

    void shops(Player player, int page, Consumer<Player> back) {
        ConfigurationSection all = this.cards.yaml(FILE).getConfigurationSection("shops");
        List<String> names = new ArrayList<>();
        if (all != null) {
            all.getKeys(false).stream().filter(all::isConfigurationSection).forEach(names::add);
        }
        int at = Editor.page(page, names.size());
        Consumer<Player> again = who -> this.shops(who, at, back);
        Menu menu = this.editor.list(player, this.text(player, "se-title"), at, Editor.pages(names.size()), next -> this.shops(player, next, back), back);
        this.placed.undoButton(player, menu, 5, again);
        if (all == null) {
            menu.set(22, this.placed.item(player, Material.BARRIER, "se-legacy"), null); // файл до 1.3 без раздела shops / a file from before 1.3 without shops
            menu.open(player);
            return;
        }
        menu.set(4, this.placed.item(player, Material.LIME_DYE, "se-own"), click -> this.own(click.player(), names, again));
        menu.set(3, this.placed.item(player, Material.MAP, "se-where"), click -> this.where(click.player(), again));
        menu.set(2, this.placed.item(player, Material.PAINTING, "se-choose"), click -> this.cards.card(click.player(), YamlCards.donationChooser(), null, again));
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < names.size(); i++) {
            String name = names.get(at * Auction.INNER.length + i);
            ConfigurationSection items = all.getConfigurationSection(name + ".items");
            boolean fixed = name.equalsIgnoreCase("default") || name.equalsIgnoreCase("hub") || battle(all.getConfigurationSection(name));
            List<String> lore = new ArrayList<>(this.about(player, name, all.getConfigurationSection(name)));
            lore.addAll(this.placed.lines(player, "se-list-lore", "%id%", name, "%count%", String.valueOf(items == null ? 0 : items.getKeys(false).size())));
            if (!fixed) {
                lore.addAll(this.placed.lines(player, "se-list-delete"));
            }
            menu.set(Auction.INNER[i], Menu.item(name.equalsIgnoreCase("hub") ? Material.COMPASS : name.equalsIgnoreCase("default") ? Material.ENDER_CHEST : battle(all.getConfigurationSection(name)) ? Material.NETHERITE_SWORD : Material.CHEST, Text.color("&e&l") + Text.strip(this.title(player, name)), lore), click -> {
                if (click.shift() && click.right() && !fixed) {
                    this.cards.write(click.player(), FILE, name, "delete", YamlCards.single(List.of("shops", name), null));
                    again.accept(click.player());
                } else if (click.right()) {
                    this.look(click.player(), name);
                } else {
                    this.shop(click.player(), name, false, again);
                }
            });
        }
        menu.open(player);
    }

    /** На каких картах есть общий магазин: выключенной нет и в выборе карты в хабе. / Which maps have the common shop: one that is off isn't in the hub's choice either. */
    private void where(Player player, Consumer<Player> back) {
        var groups = this.plugin.service().groups();
        var money = this.plugin.service().currencyManager().primary();
        DonationShop donation = this.plugin.extras().shop();
        List<String> off = this.cards.yaml("config.yml").getStringList("donation-shop.disabled-maps");
        java.util.function.Predicate<String> closed = map -> off.stream().anyMatch(one -> one.equalsIgnoreCase(map) || groups.resolve(one) != null && groups.resolve(one).equalsIgnoreCase(groups.resolve(map)));
        // хаб сам спрашивает карту, у карты со своим магазином выключать нечего / the hub asks for a map itself, a map with its own shop has nothing to turn off
        java.util.function.Predicate<String> skip = map -> {
            String group = groups.resolve(map);
            return group == null || this.plugin.noIncome(money, group) || donation.ownShop(group);
        };
        List<String> all = groups.asMap().keySet().stream().filter(group -> !group.equalsIgnoreCase(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP) && !skip.test(group)).toList();
        List<String> open = all.stream().filter(closed.negate()).map(MapPick::shortName).toList();
        this.placed.maps(player, Text.strip(this.text(player, "se-where")), open, this.placed.lines(player, "se-where-help"), false, skip, 0, (who, next) -> {
            List<String> closedNow = new ArrayList<>(off.stream().filter(one -> all.stream().noneMatch(group -> group.equalsIgnoreCase(one) || group.equalsIgnoreCase(groups.resolve(one)))).toList());
            for (String group : all) {
                if (next.stream().noneMatch(one -> one.equalsIgnoreCase(MapPick.shortName(group)) || group.equalsIgnoreCase(groups.resolve(one)))) {
                    String name = MapPick.shortName(group);
                    closedNow.add(group.equalsIgnoreCase(groups.resolve(name)) ? name : group);
                }
            }
            this.cards.write(who, "config.yml", Text.strip(this.text(who, "se-where")), "edit", YamlCards.single(List.of("donation-shop", "disabled-maps"), closedNow));
            this.where(who, back);
        }, back);
    }

    /** Где открывается этот магазин и для кого. / Where this shop opens and for whom. */
    private List<String> about(Player player, String name, ConfigurationSection section) {
        DonationShop donation = this.plugin.extras().shop();
        List<String> lore = new ArrayList<>();
        if (battle(section)) {
            lore.addAll(this.placed.lines(player, "se-shop-battle"));
        } else if (donation.named(name, section)) {
            String map = section.getString("map", "");
            String who = section.getString("permission", "").isBlank() ? this.text(player, "se-who-all") : Text.strip(Text.color(donation.rankName(section.getString("permission-name", ""), section.getString("permission", ""), player)));
            lore.addAll(this.placed.lines(player, "se-shop-named", "%id%", name, "%map%", map.isBlank() ? this.text(player, "se-map-here") : this.mapTitle(player, map), "%who%", who));
        } else {
            lore.addAll(this.placed.lines(player, name.equalsIgnoreCase("hub") ? "se-shop-hub" : name.equalsIgnoreCase("default") ? "se-shop-common" : "se-shop-own"));
        }
        lore.add("");
        return lore;
    }

    // ------------------------------------------------------------------ the privileges window

    /** Кнопки самого окна привилегий: «Мои фишки», книга, «Назад». / The window's own buttons: "My perks", the book, Back. */
    private static final java.util.Set<Integer> KEPT = java.util.Set.of(37, 38, 40, 41);

    /** Окно «Привилегии», каким его видят игроки. / The "Privileges" window the way players see it. */
    void ranks(Player player, Consumer<Player> back) {
        String file = "ranks.yml";
        ConfigurationSection all = this.cards.yaml(file).getConfigurationSection("ranks");
        Map<String, Integer> places = new LinkedHashMap<>();
        Map<Integer, String> bySlot = new HashMap<>();
        int index = 0;
        for (String id : all == null ? List.<String>of() : new ArrayList<>(all.getKeys(false))) {
            if (all.isConfigurationSection(id)) {
                int slot = Ranks.cell(all.getInt(id + ".slot", -1), ++index);
                places.put(id, slot);
                bySlot.put(slot, id);
            }
        }
        Consumer<Player> again = who -> this.ranks(who, back);
        String[] held = this.moving.get(player.getUniqueId());
        boolean moves = held != null && held[0].equals("ranks");
        YamlCards.Book book = YamlCards.ranks();
        ConfigurationSection look = PrivatWindow.look(this.cards.yaml(file).getConfigurationSection("window"));
        Menu menu = new Menu(6, Menu.fit(Text.strip(this.text(player, moves ? "me-moving" : "me-editing", "%name%", Text.strip(this.text(player, "se-ranks")))))).noSite().noHome();
        for (int cell = 0; cell < 45; cell++) {
            int slot = cell;
            String id = bySlot.get(slot);
            if (id == null) {
                if (slot == 40 || slot == 41) {
                    menu.set(slot, Menu.item(slot == 40 ? Material.NETHER_STAR : Material.BOOK, this.text(player, slot == 40 ? "rk-settings" : "rk-how-title"), List.of()), null);
                } else if (KEPT.contains(slot)) {
                    menu.set(slot, PrivatWindow.pane(this.plugin, player, look, slot, 5), null);
                } else {
                    menu.set(slot, PrivatWindow.pane(this.plugin, player, look, slot, 5), click -> {
                        if (this.moving.get(click.player().getUniqueId()) != null) {
                            this.putRank(click.player(), slot, places);
                            again.accept(click.player());
                        } else {
                            this.newRank(click.player(), slot, places.size(), again);
                        }
                    });
                }
                continue;
            }
            ConfigurationSection one = all.getConfigurationSection(id);
            List<String> lore = new ArrayList<>();
            var currency = this.plugin.service().currencyManager().get(one.getString("currency", "rubies"));
            lore.add(Text.color("&7") + Text.strip(this.text(player, "cd-price")) + ": " + (one.getDouble("price") <= 0 ? this.text(player, "se-off")
                    : Text.color("&f") + (currency == null ? this.plugin.service().currencyManager().primary() : currency).format(java.math.BigDecimal.valueOf(one.getDouble("price")))));
            for (String perk : one.getStringList("perks")) {
                lore.add(Text.color("&8• &7") + Text.strip(Text.color(this.plugin.extras().shop().localize(perk, player).replace("%c%", ""))));
            }
            lore.add(Text.color("&8" + id));
            lore.addAll(this.placed.lines(player, moves ? "me-click-swap" : "se-ranks-click"));
            ItemStack stack = Menu.item(Menu.material(one.getString("icon"), Material.LIME_STAINED_GLASS), Text.color(one.getString("color", "&f") + "&l") + Text.strip(this.cards.name(player, book, id, one)), lore);
            menu.set(slot, moves && held[1].equals(id) ? Menu.glow(stack) : stack, click -> {
                Player who = click.player();
                if (this.moving.get(who.getUniqueId()) != null) {
                    this.putRank(who, slot, places);
                    again.accept(who);
                } else if (click.shift() && click.right()) {
                    this.cards.write(who, file, id, "delete", YamlCards.single(List.of("ranks", id), null));
                    again.accept(who);
                } else if (click.shift()) {
                    this.moving.put(who.getUniqueId(), new String[] {"ranks", id});
                    again.accept(who);
                } else {
                    this.cards.card(who, book, id, again);
                }
            });
        }
        menu.set(45, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> {
            this.moving.remove(click.player().getUniqueId());
            back.accept(click.player());
        });
        if (moves) {
            menu.set(46, this.placed.item(player, Material.BARRIER, "me-cancel-move"), click -> {
                this.moving.remove(click.player().getUniqueId());
                again.accept(click.player());
            });
        }
        menu.set(48, Menu.item(Material.BOOK, this.text(player, "se-help"), this.placed.lines(player, "se-ranks-help-lore")), null);
        this.placed.undoButton(player, menu, 49, again);
        menu.set(50, this.placed.item(player, Material.PAINTING, "se-decor"), click -> this.cards.card(click.player(), YamlCards.ranksWindow(), null, again));
        menu.set(51, this.placed.item(player, Material.ENDER_EYE, "me-look"), click -> this.plugin.extras().ranks().open(click.player()));
        menu.open(player);
    }

    private void putRank(Player player, int slot, Map<String, Integer> places) {
        String[] held = this.moving.remove(player.getUniqueId());
        if (held == null || !held[0].equals("ranks") || !places.containsKey(held[1]) || places.get(held[1]) == slot) {
            return;
        }
        ConfigurationSection all = this.cards.yaml("ranks.yml").getConfigurationSection("ranks");
        Map<List<String>, Object> changes = new LinkedHashMap<>();
        places.forEach((id, now) -> {
            int next = id.equals(held[1]) ? slot : now == slot ? places.get(held[1]) : now;
            if (all.getInt(id + ".slot", -1) != next) {
                changes.put(List.of("ranks", id, "slot"), next);
            }
        });
        this.cards.write(player, "ranks.yml", held[1], "move", changes);
    }

    /** Новая привилегия: имя латиницей — это и группа LuckPerms. / A new privilege: the Latin name is the LuckPerms group too. */
    private void newRank(Player player, int slot, int count, Consumer<Player> back) {
        this.editor.ask(player, "se-ask-rank", typed -> {
            String id = typed.strip().toLowerCase(Locale.ROOT);
            if (!id.matches("[a-z0-9_-]{2,32}")) {
                this.plugin.lang().send(player, "cd-bad-id");
            } else if (this.cards.yaml("ranks.yml").contains("ranks." + id)) {
                this.plugin.lang().send(player, "cd-taken", "%name%", id);
            } else {
                Map<List<String>, Object> all = new LinkedHashMap<>();
                YamlCards.map("group", id, "name", id.substring(0, 1).toUpperCase(Locale.ROOT) + id.substring(1), "color", "&a", "icon", "LIME_STAINED_GLASS", "slot", slot, "perks", List.of(), "price", 1000, "currency", "rubies",
                        "days", 30, "commands", List.of("lp user %player% parent addtemp " + id + " 30d")).forEach((key, value) -> all.put(List.of("ranks", id, key), value));
                if (this.cards.write(player, "ranks.yml", id, "create", all)) {
                    this.plugin.lang().send(player, "se-rank-new", "%id%", id, "%weight%", String.valueOf(30 + count * 5));
                    this.cards.card(player, YamlCards.ranks(), id, back);
                    return;
                }
            }
            back.accept(player);
        });
    }

    private YamlCards.Book shopBook(String shop) {
        ConfigurationSection section = this.section(shop);
        return YamlCards.shop(shop, this.defaultCurrency(), section == null ? "map" : section.getString("delivery", "map"));
    }

    private void look(Player player, String shop) {
        player.closeInventory();
        this.plugin.extras().shop().open(player, shop.equalsIgnoreCase("default") ? null : shop);
    }

    /** Свой магазин карты: копия общего, дальше меняйте отдельно. / A map's own shop: a copy of the common one, then change it separately. */
    private void own(Player player, List<String> taken, Consumer<Player> back) {
        List<PlacedEditor.Option> options = new ArrayList<>();
        for (String name : this.plugin.service().groups().names()) {
            String group = this.plugin.service().groups().resolve(name);
            String id = (group == null ? name : group).replaceFirst("_group$", "");
            boolean busy = taken.stream().anyMatch(one -> one.equalsIgnoreCase(id) || group != null && group.equalsIgnoreCase(this.plugin.service().groups().resolve(one)));
            if (!busy && !id.equalsIgnoreCase("default") && !id.contains(".") && options.stream().noneMatch(one -> one.value().equalsIgnoreCase(id))) {
                options.add(new PlacedEditor.Option(id, Material.GRASS_BLOCK, Text.color("&e") + Text.strip(this.plugin.groupDisplayName(group == null ? name : group, player)), List.of(Text.color("&8" + id))));
            }
        }
        this.placed.pick(player, this.text(player, "se-own"), options, "", 0, id -> {
            ConfigurationSection from = this.section("default");
            Map<List<String>, Object> all = new LinkedHashMap<>();
            all.put(List.of("shops", id, "title"), from == null ? "{t:shop-title-map}" : from.getString("title", "{t:shop-title-map}"));
            all.put(List.of("shops", id, "rows"), from == null ? 3 : from.getInt("rows", 3));
            all.put(List.of("shops", id, "delivery"), from == null ? "map" : from.getString("delivery", "map"));
            ConfigurationSection items = from == null ? null : from.getConfigurationSection("items");
            if (items == null || items.getKeys(false).isEmpty()) {
                all.put(List.of("shops", id, "items"), Map.of());
            } else {
                for (String item : items.getKeys(false)) {
                    ConfigurationSection one = items.getConfigurationSection(item);
                    if (one != null) {
                        one.getValues(false).forEach((key, value) -> all.put(List.of("shops", id, "items", item, key), value));
                    }
                }
            }
            if (this.cards.write(player, FILE, id, "create", all)) {
                this.shop(player, id, false, back);
            } else {
                back.accept(player);
            }
        }, back);
    }

    /** Магазин, каким его видит игрок; из шести рядов сюда помещаются пять. / A shop the way a player sees it; five of six rows fit here. */
    private void shop(Player player, String shop, boolean low, Consumer<Player> back) {
        ConfigurationSection root = this.section(shop);
        if (root == null) {
            back.accept(player);
            return;
        }
        DonationShop donation = this.plugin.extras().shop();
        int all = Math.max(1, Math.min(6, root.getInt("rows", 3)));
        int rows = Math.min(5, all);
        int shift = all == 6 && low ? 9 : 0;
        Map<Integer, DonationShop.Offer> bySlot = new HashMap<>();
        donation.offers(new DonationShop.Shop(shop, root, "")).forEach(offer -> bySlot.put(offer.slot(), offer));
        Consumer<Player> again = who -> this.shop(who, shop, low, back);
        String[] held = this.moving.get(player.getUniqueId());
        boolean moves = held != null && held[0].equals(shop);
        Menu menu = new Menu(rows + 1, Menu.fit(Text.strip(this.text(player, moves ? "me-moving" : "me-editing", "%name%", Text.strip(this.title(player, shop)))))).noSite().noHome();
        YamlCards.Book book = this.shopBook(shop);
        ConfigurationSection look = PrivatWindow.look(root);
        for (int cell = 0; cell < rows * 9; cell++) {
            int slot = cell + shift;
            DonationShop.Offer offer = bySlot.get(slot);
            if (offer == null) {
                menu.set(cell, PrivatWindow.pane(this.plugin, player, look, slot, all), click -> {
                    if (this.moving.get(click.player().getUniqueId()) != null) {
                        this.drop(click.player(), shop, slot, bySlot);
                        again.accept(click.player());
                    } else {
                        this.add(click.player(), shop, slot, again);
                    }
                });
                continue;
            }
            List<String> lore = new ArrayList<>();
            String price = donation.currency(offer.currency().isBlank() ? null : offer.currency()).format(offer.price());
            for (String line : offer.lore()) {
                lore.addAll(List.of(donation.localize(line.replace("%price%", price), player).split("\n", -1)));
            }
            lore.add(Text.color("&8――――――――――"));
            lore.add(Text.color("&8" + offer.id()));
            offer.commands().forEach(command -> lore.add(Text.color("&8/") + (command.length() > 48 ? command.substring(0, 46) + "…" : command)));
            lore.addAll(this.placed.lines(player, moves ? "me-click-swap" : "se-click"));
            ItemStack stack = Menu.item(offer.icon(), donation.localize(offer.name(), player), lore);
            menu.set(cell, moves && held[1].equals(offer.id()) ? Menu.glow(stack) : stack, click -> {
                Player who = click.player();
                if (this.moving.get(who.getUniqueId()) != null) {
                    this.drop(who, shop, slot, bySlot);
                    again.accept(who);
                } else if (click.shift() && click.right()) {
                    this.cards.write(who, FILE, offer.id(), "delete", YamlCards.single(List.of("shops", shop, "items", offer.id()), null));
                    again.accept(who);
                } else if (click.shift()) {
                    this.moving.put(who.getUniqueId(), new String[] {shop, offer.id()});
                    again.accept(who);
                } else {
                    this.cards.card(who, book, offer.id(), again);
                }
            });
        }
        int base = rows * 9;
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
        if (all == 6) {
            menu.set(base + 2, this.placed.item(player, low ? Material.SPECTRAL_ARROW : Material.LADDER, low ? "me-upper" : "me-lower"), click -> this.shop(click.player(), shop, !low, back));
        }
        menu.set(base + 3, this.placed.item(player, Material.BOOK, "se-help"), null);
        this.placed.undoButton(player, menu, base + 4, again);
        menu.set(base + 5, this.placed.item(player, Material.COMPARATOR, "se-settings"), click -> this.cards.card(click.player(), book, null, again));
        menu.set(base + 6, this.placed.item(player, Material.ENDER_EYE, "me-look"), click -> this.look(click.player(), shop));
        menu.open(player);
    }

    /** Поставить товар на клетку; что там было — на прежнее место. / Put the item on a cell; what was there goes to the former one. */
    private void drop(Player player, String shop, int slot, Map<Integer, DonationShop.Offer> bySlot) {
        String[] held = this.moving.remove(player.getUniqueId());
        DonationShop.Offer mine = held == null || !held[0].equals(shop) ? null : bySlot.values().stream().filter(one -> one.id().equals(held[1])).findFirst().orElse(null);
        if (mine == null || mine.slot() == slot) {
            return;
        }
        Map<List<String>, Object> all = new LinkedHashMap<>();
        all.put(List.of("shops", shop, "items", mine.id(), "slot"), slot);
        DonationShop.Offer other = bySlot.get(slot);
        if (other != null) {
            all.put(List.of("shops", shop, "items", other.id(), "slot"), mine.slot());
        }
        this.cards.write(player, FILE, mine.id(), "move", all);
    }

    /** Пустая клетка: ключ от любого кейса или свой товар с командой. / An empty cell: a key of any case or an own item with a command. */
    private void add(Player player, String shop, int slot, Consumer<Player> back) {
        List<PlacedEditor.Option> options = new ArrayList<>();
        options.add(new PlacedEditor.Option("#own", Material.COMMAND_BLOCK, this.text(player, "se-new-item"), this.placed.lines(player, "se-new-item-lore")));
        options.addAll(this.cards.keys(player));
        JoinKits kits = this.plugin.extras().joinKits();
        for (String kit : kits.enabled() ? kits.ids() : List.<String>of()) {
            ConfigurationSection one = kits.kit(kit);
            options.add(new PlacedEditor.Option("#kit:" + kit, Material.CHEST_MINECART, Text.color("&a") + Text.strip(this.plugin.extras().shop().localize(one == null ? kit : one.getString("name", kit), player)), List.of(Text.color("&8" + kit))));
        }
        this.placed.pick(player, this.text(player, "se-add"), options, "", 0, chosen -> {
            if (chosen.startsWith("#kit:")) {
                String kit = chosen.substring(5);
                ConfigurationSection one = kits.kit(kit);
                String name = one == null ? kit : one.getString("name", kit);
                this.create(player, shop, slot, "kit-" + kit.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "-"), "CHEST_MINECART", name.startsWith("&") ? name : "&a" + name, List.of("", "&e{t:shop-price}: &f%price%"),
                        "ibkits give %player% " + kit, back);
            } else if (chosen.equals("#own")) {
                this.editor.ask(player, "se-ask-command", typed -> {
                    String command = typed.strip().replaceFirst("^/", "");
                    this.create(player, shop, slot, "item", "PAPER", "&f" + (command.length() > 30 ? command.substring(0, 30) : command), List.of("", "&e{t:shop-price}: &f%price%"), command, back);
                });
            } else {
                this.create(player, shop, slot, "key-" + chosen.toLowerCase(Locale.ROOT), "TRIPWIRE_HOOK", "&b{key:" + chosen + "}", List.of("{t:shop-key-lore}", "", "&e{t:shop-price}: &f%price%"),
                        "ibcase givekey %player% " + chosen + " 1 item", back);
            }
        }, back);
    }

    private void create(Player player, String shop, int slot, String wanted, String icon, String name, List<String> lore, String command, Consumer<Player> back) {
        ConfigurationSection items = this.cards.yaml(FILE).getConfigurationSection("shops." + shop + ".items");
        String id = wanted;
        for (int number = 2; items != null && items.contains(id); number++) {
            id = wanted + "-" + number;
        }
        Map<List<String>, Object> all = new LinkedHashMap<>();
        YamlCards.map("slot", slot, "icon", icon, "name", name, "lore", lore, "price", 100, "currency", "", "commands", List.of(command), "permission", "", "once", false)
                .forEach(this.at(all, shop, id));
        if (this.cards.write(player, FILE, id, "create", all)) {
            this.cards.card(player, this.shopBook(shop), id, back);
        } else {
            back.accept(player);
        }
    }

    private java.util.function.BiConsumer<String, Object> at(Map<List<String>, Object> all, String shop, String id) {
        return (key, value) -> all.put(List.of("shops", shop, "items", id, key), value);
    }

    // ------------------------------------------------------------------ private blocks

    void privates(Player player, Consumer<Player> back) {
        this.privates(player, 0, back);
    }

    private void privates(Player player, int page, Consumer<Player> back) {
        ConfigurationSection maps = this.cards.yaml("config.yml").getConfigurationSection("private-blocks.maps");
        List<String> names = new ArrayList<>(maps == null ? List.of() : maps.getKeys(false).stream().filter(maps::isConfigurationSection).toList());
        if (!names.isEmpty()) {
            this.without(maps).forEach(group -> names.add("+" + group)); // карты, где приватов ещё нет / maps that have no privates yet
        }
        this.maps(player, names, page, true, back);
    }

    /** Карты сервера без своего раздела приватов (хаб и прочие без денег не в счёт). / Server maps without a private section (the hub and others without money don't count). */
    private List<String> without(ConfigurationSection maps) {
        var groups = this.plugin.service().groups();
        java.util.Set<String> has = new java.util.HashSet<>();
        for (String name : maps.getKeys(false)) {
            has.add(String.valueOf(groups.resolve(name)));
            maps.getStringList(name + ".worlds").forEach(world -> has.add(groups.groupOf(world)));
        }
        var money = this.plugin.service().currencyManager().primary();
        return groups.names().stream().filter(group -> !has.contains(group) && !group.equals(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP)
                && !groups.worlds(group).isEmpty() && !this.plugin.noIncome(money, group)).toList();
    }

    /** Раздел целиком; вид привата — одной строкой, как в файле из коробки. / A whole section; a private type is one line, as in the stock file. */
    private static void leaves(ConfigurationSection section, List<String> at, Map<List<String>, Object> all) {
        for (String key : section.getKeys(false)) {
            List<String> path = new ArrayList<>(at);
            path.add(key);
            ConfigurationSection inner = section.getConfigurationSection(key);
            if (inner == null) {
                all.put(path, section.get(key));
            } else if (at.get(at.size() - 1).equals("types") || at.get(at.size() - 1).equals("list")) {
                all.put(path, YamlCards.deep(inner));
            } else {
                leaves(inner, path, all);
            }
        }
    }

    /** Включить приваты на новой карте: всё как на выбранной, миры — этой карты. / Turn privates on for a new map: everything as on the chosen one, the worlds are this map's. */
    private void turnOn(Player player, String from, String group, Consumer<Player> back) {
        ConfigurationSection source = this.cards.yaml("config.yml").getConfigurationSection("private-blocks.maps." + from);
        String id = group.replaceFirst("_group$", "").replace('.', '_');
        if (source == null || this.cards.yaml("config.yml").contains("private-blocks.maps." + id)) {
            back.accept(player);
            return;
        }
        Map<List<String>, Object> all = new LinkedHashMap<>();
        leaves(source, List.of("private-blocks", "maps", id), all);
        List<String> worlds = this.plugin.service().groups().worlds(group);
        List<String> main = worlds.stream().filter(world -> !world.toLowerCase(Locale.ROOT).matches(".*(_nether|_the_end)$")).toList();
        all.put(List.of("private-blocks", "maps", id, "enabled"), true);
        all.put(List.of("private-blocks", "maps", id, "worlds"), main.isEmpty() ? worlds : main);
        all.keySet().removeIf(path -> path.equals(List.of("private-blocks", "maps", id, "shop", "group")));
        if (this.cards.write(player, "config.yml", this.mapTitle(player, group), "create", all)) {
            this.plugin.lang().send(player, "se-map-on", "%map%", this.mapTitle(player, group), "%from%", this.mapTitle(player, from));
            this.cards.list(player, this.book(id), 0, back);
        } else {
            back.accept(player);
        }
    }

    /** Карты одного вида — под одной кнопкой, остальные отдельно; страниц сколько нужно. / Maps of one kind are under one button, others stand apart; as many pages as needed. */
    private void maps(Player player, List<String> names, int page, boolean together, Consumer<Player> back) {
        if (names.size() == 1 && !names.get(0).startsWith("+")) {
            this.cards.list(player, this.book(names.get(0)), 0, back);
            return;
        }
        ConfigurationSection maps = this.cards.yaml("config.yml").getConfigurationSection("private-blocks.maps");
        Map<String, List<String>> families = new LinkedHashMap<>();
        for (String name : names) {
            String own = maps.getString(name + ".shop.group", "");
            families.computeIfAbsent(!together || name.startsWith("+") ? name : own == null || own.isBlank() ? PrivatWindow.family(name) : own.trim().toLowerCase(Locale.ROOT), key -> new ArrayList<>()).add(name);
        }
        List<List<String>> shown = new ArrayList<>(families.values());
        int at = Editor.page(page, shown.size());
        // список карт мог поменяться: включили новую / the list of maps may have changed: a new one has been turned on
        Consumer<Player> again = together ? who -> this.privates(who, at, back) : who -> this.maps(who, names, at, false, back);
        Menu menu = this.editor.list(player, this.text(player, "se-privates"), at, Editor.pages(shown.size()), next -> this.maps(player, names, next, together, back), back);
        if (together) {
            menu.set(4, this.placed.item(player, Material.PAINTING, "se-choose"), click -> this.cards.card(click.player(), YamlCards.chooser(), null, again));
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < shown.size(); i++) {
            List<String> one = shown.get(at * Auction.INNER.length + i);
            String name = one.get(0);
            Material icon = name.contains("anarchy") ? Material.NETHERITE_SWORD : Material.GRASS_BLOCK;
            if (name.startsWith("+")) {
                String group = name.substring(1);
                menu.set(Auction.INNER[i], Menu.item(Material.GRAY_DYE, Text.color("&7&l") + this.mapTitle(player, group), this.placed.lines(player, "se-map-none")),
                        click -> this.like(click.player(), group, 0, true, again));
                continue;
            }
            if (one.size() > 1) {
                String own = maps.getString(name + ".shop.group", "");
                menu.set(Auction.INNER[i], Menu.item(icon, Text.color("&e&l") + (own == null || own.isBlank() ? PrivatWindow.familyTitle(this.mapTitle(player, name)) : Text.strip(Text.color(own))),
                        this.placed.lines(player, "se-family-lore", "%count%", String.valueOf(one.size()), "%maps%", String.join(", ", one.stream().limit(8).map(map -> this.mapTitle(player, map)).toList()) + (one.size() > 8 ? "…" : ""))),
                        click -> this.maps(click.player(), one, 0, false, again));
                continue;
            }
            ConfigurationSection types = maps.getConfigurationSection(name + ".types");
            long all = types == null ? 0 : types.getKeys(false).size();
            long sold = types == null ? 0 : types.getKeys(false).stream().filter(id -> types.getDouble(id + ".price", 0) > 0).count();
            boolean off = !maps.getBoolean(name + ".enabled", true);
            menu.set(Auction.INNER[i], Menu.item(off ? Material.GRAY_DYE : icon, Text.color(off ? "&7&l" : "&e&l") + this.mapTitle(player, name),
                    this.placed.lines(player, off ? "se-map-off" : "se-privates-lore", "%sold%", String.valueOf(sold), "%count%", String.valueOf(all))), click -> this.cards.list(click.player(), this.book(name), 0, again));
        }
        menu.open(player);
    }

    /** Окно «Блоки привата», каким его видят игроки: переставить блоки, ряды, рамка. / The private block window the way players see it: move blocks, rows, the frame. */
    private void window(Player player, String map, boolean low, Consumer<Player> back) {
        ConfigurationSection cfg = this.cards.yaml("config.yml").getConfigurationSection("private-blocks.maps." + map);
        ConfigurationSection types = cfg == null ? null : cfg.getConfigurationSection("types");
        if (types == null) {
            back.accept(player);
            return;
        }
        List<String> ids = types.getKeys(false).stream().filter(types::isConfigurationSection).toList();
        int all = PrivatWindow.rows(cfg, ids.size());
        int rows = Math.min(5, all);
        int shift = all == 6 && low ? 9 : 0;
        Map<String, Integer> places = PrivatWindow.places(ids, id -> types.getInt(id + ".slot", -1), all, PrivatWindow.framed(cfg));
        Map<Integer, String> bySlot = new HashMap<>();
        places.forEach((id, slot) -> bySlot.put(slot, id));
        String shop = "privates:" + map;
        String[] held = this.moving.get(player.getUniqueId());
        boolean moves = held != null && held[0].equals(shop);
        Consumer<Player> again = who -> this.window(who, map, low, back);
        YamlCards.Book book = this.book(map);
        Menu menu = new Menu(rows + 1, Menu.fit(Text.strip(this.text(player, moves ? "me-moving" : "me-editing", "%name%", this.mapTitle(player, map))))).noSite().noHome();
        for (int cell = 0; cell < rows * 9; cell++) {
            int slot = cell + shift;
            String id = bySlot.get(slot);
            if (id == null) {
                menu.set(cell, PrivatWindow.pane(this.plugin, player, cfg, slot, all), click -> {
                    if (this.moving.get(click.player().getUniqueId()) != null) {
                        this.put(click.player(), map, slot, places);
                        again.accept(click.player());
                    }
                });
                continue;
            }
            ConfigurationSection one = types.getConfigurationSection(id);
            boolean off = one.getDouble("price", 0) <= 0;
            List<String> lore = new ArrayList<>(off ? this.placed.lines(player, "se-not-sold") : List.of());
            lore.addAll(this.placed.lines(player, moves ? "me-click-swap" : "se-window-click"));
            ItemStack stack = Menu.item(off ? Material.GRAY_DYE : Menu.material(one.getString("block"), Material.STONE), this.cards.name(player, book, id, one), lore);
            menu.set(cell, moves && held[1].equals(id) ? Menu.glow(stack) : stack, click -> {
                Player who = click.player();
                if (this.moving.get(who.getUniqueId()) != null) {
                    this.put(who, map, slot, places);
                    again.accept(who);
                } else if (click.shift() && !click.right()) {
                    this.moving.put(who.getUniqueId(), new String[] {shop, id});
                    again.accept(who);
                } else {
                    this.cards.card(who, book, id, again);
                }
            });
        }
        int base = rows * 9;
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
        if (all == 6) {
            menu.set(base + 2, this.placed.item(player, low ? Material.SPECTRAL_ARROW : Material.LADDER, low ? "me-upper" : "me-lower"), click -> this.window(click.player(), map, !low, back));
        }
        menu.set(base + 3, this.placed.item(player, Material.BOOK, "se-window-help"), null);
        this.placed.undoButton(player, menu, base + 4, again);
        menu.set(base + 5, this.placed.item(player, Material.COMPARATOR, "se-window-look"), click -> this.cards.card(click.player(), book, null, again));
        menu.set(base + 6, this.placed.item(player, Material.ENDER_EYE, "me-look"), click -> this.plugin.extras().privateBlocks().look(click.player(), map));
        menu.open(player);
    }

    /** Поставить блок на клетку. Остальные остаются на своих местах, поэтому записываются все. / Put a block on a cell. The others stay where they are, so every place is written. */
    private void put(Player player, String map, int slot, Map<String, Integer> places) {
        String[] held = this.moving.remove(player.getUniqueId());
        if (held == null || !held[0].equals("privates:" + map) || !places.containsKey(held[1]) || places.get(held[1]) == slot) {
            return;
        }
        ConfigurationSection types = this.types(map);
        Map<List<String>, Object> all = new LinkedHashMap<>();
        places.forEach((id, now) -> {
            int next = id.equals(held[1]) ? slot : now == slot ? places.get(held[1]) : now;
            if (types.getInt(id + ".slot", -1) != next) {
                this.type(all, map, id).accept("slot", next);
            }
        });
        this.cards.write(player, "config.yml", held[1], "move", all);
    }

    /** Пять видов из коробки: у них есть названия на всех языках. / The five stock types: they have names in every language. */
    static final java.util.Set<String> STANDARD = java.util.Set.of("iron", "gold", "diamond", "emerald", "netherite");
    /** Больше видов не помещается в окно магазина. / More types don't fit into the shop's window. */
    private static final int MOST = 45;
    private static final List<Material> READY = List.of(Material.STONE_BRICKS, Material.COAL_BLOCK, Material.COPPER_BLOCK, Material.LAPIS_BLOCK, Material.REDSTONE_BLOCK, Material.QUARTZ_BLOCK, Material.AMETHYST_BLOCK,
            Material.BRICKS, Material.PRISMARINE_BRICKS, Material.END_STONE_BRICKS, Material.OBSIDIAN, Material.CRYING_OBSIDIAN, Material.SEA_LANTERN, Material.PURPUR_BLOCK);

    private ConfigurationSection types(String map) {
        return this.cards.yaml("config.yml").getConfigurationSection("private-blocks.maps." + map + ".types");
    }

    private String mapTitle(Player player, String map) {
        String group = this.plugin.service().groups().resolve(map);
        return Text.strip(group == null ? map : this.plugin.groupDisplayName(group, player));
    }

    private List<String> otherMaps(String map) {
        ConfigurationSection maps = this.cards.yaml("config.yml").getConfigurationSection("private-blocks.maps");
        return maps == null ? List.of() : maps.getKeys(false).stream().filter(one -> !one.equals(map) && maps.isConfigurationSection(one + ".types")).toList();
    }

    void privateButtons(Player player, Menu menu, YamlCards.Book book, Consumer<Player> again) {
        String map = book.base().get(2);
        menu.set(2, this.placed.item(player, Material.PAINTING, "se-window"), click -> this.window(click.player(), map, false, again));
        menu.set(4, this.placed.item(player, Material.LIME_DYE, "se-block"), click -> this.block(click.player(), map, again));
        if (!this.otherMaps(map).isEmpty()) {
            menu.set(6, this.placed.item(player, Material.WRITABLE_BOOK, "se-like", "%map%", this.mapTitle(player, map)), click -> this.like(click.player(), map, 0, false, again));
        }
    }

    // ------------------------------------------------------------------ an own block

    private static Material material(ConfigurationSection type) {
        return type == null ? null : Material.matchMaterial(type.getString("block", ""));
    }

    /** Обычный целый блок: не сыплется, не открывается, не двойной и не взрывается. / An ordinary full block: doesn't fall, open, take two cells or explode. */
    @SuppressWarnings("deprecation")
    static boolean fits(Material material) {
        String name = material.name();
        if (name.matches("(RED_)?SAND|GRAVEL|.*_POWDER|SUSPICIOUS_.*|.*ANVIL|DRAGON_EGG|.*CHEST|.*SHULKER_BOX|.*FURNACE|SMOKER|BARREL|HOPPER|DISPENSER|DROPPER|CRAFTER|CRAFTING_TABLE|.*_TABLE|LOOM|STONECUTTER|JUKEBOX|NOTE_BLOCK|.*COMMAND_BLOCK|BEACON|LODESTONE|RESPAWN_ANCHOR|.*PISTON")) {
            return false;
        }
        return material.isBlock() && material.isItem() && material.isSolid() && !material.hasGravity() && !material.isInteractable()
                && (material.isOccluding() || name.endsWith("GLASS") || name.equals("SEA_LANTERN") || name.equals("GLOWSTONE")) && !name.endsWith("LEAVES") && !name.endsWith("ICE")
                && !java.util.Set.of("TNT", "SPAWNER", "TRIAL_SPAWNER", "BEDROCK", "BARRIER").contains(name);
    }

    /** Из чего сделать новый приват: готовые варианты или блок из своего инвентаря. / What the new private is made of: ready ones or a block of the own inventory. */
    private void block(Player player, String map, Consumer<Player> back) {
        ConfigurationSection types = this.types(map);
        java.util.Set<Material> used = new java.util.HashSet<>();
        if (types != null) {
            types.getKeys(false).forEach(id -> used.add(material(types.getConfigurationSection(id))));
        }
        Menu menu = new Menu(4, this.text(player, "se-block-title")).framed();
        menu.set(27, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        menu.set(4, this.placed.item(player, Material.BOOK, "se-block-how"), null);
        int slot = 10;
        for (Material ready : READY) {
            if (!used.contains(ready)) {
                slot += slot % 9 == 8 ? 2 : 0;
                menu.set(slot++, Menu.item(ready, null, this.placed.lines(player, "ed-pick-click")), click -> this.name(click.player(), map, ready, back));
            }
        }
        menu.onInventory(item -> this.name(player, map, item.getType(), back));
        menu.open(player);
    }

    private void name(Player player, String map, Material block, Consumer<Player> back) {
        ConfigurationSection types = this.types(map);
        String problem = !fits(block) ? "se-block-bad" : types != null && types.getKeys(false).stream().anyMatch(id -> material(types.getConfigurationSection(id)) == block) ? "se-block-used"
                : types != null && types.getKeys(false).size() >= MOST ? "se-block-many" : null;
        if (problem != null) {
            this.plugin.lang().send(player, problem, "%count%", String.valueOf(MOST));
            return;
        }
        this.editor.ask(player, "se-ask-name", typed -> {
            String id = block.name().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "_");
            for (int number = 2; types != null && types.contains(id); number++) {
                id = block.name().toLowerCase(Locale.ROOT) + "_" + number;
            }
            String name = typed.strip().equals("-") || typed.isBlank() ? CustomMenus.nice(block) : typed.strip();
            int size = 9;
            Map<List<String>, Object> all = new LinkedHashMap<>();
            // source: item — иначе приватом стал бы каждый такой блок на стройке / source: item — or every such block of a building would become a private
            YamlCards.map("block", block.name(), "name", name.startsWith("&") ? name : "&f" + name, "size", size, "height", whole(types) ? 0 : PrivateBlocks.half(size), "durability", 1, "max-durability", 3,
                    "source", "item", "currency", "", "price", 1000, "repair-price", 500, "upgrade-price", 5000).forEach(this.type(all, map, id));
            if (this.cards.write(player, "config.yml", Text.strip(Text.color(name)), "create", all)) {
                this.cards.card(player, this.book(map), id, back);
            } else {
                back.accept(player);
            }
        }, "%block%", CustomMenus.nice(block));
    }

    private java.util.function.BiConsumer<String, Object> type(Map<List<String>, Object> all, String map, String id) {
        return (key, value) -> all.put(List.of("private-blocks", "maps", map, "types", id, key), value);
    }

    /** На этой карте приваты на всю высоту (Выживание). / On this map privates take the whole height (Survival). */
    private static boolean whole(ConfigurationSection types) {
        return types != null && types.getKeys(false).stream().anyMatch(id -> types.getInt(id + ".height", 0) <= 0);
    }

    void removePrivate(Player player, YamlCards.Book book, String id) {
        int standing = this.plugin.extras().privateBlocks().standing(book.base().get(2), id);
        if (standing > 0) {
            this.plugin.lang().send(player, "se-standing", "%count%", String.valueOf(standing));
            return;
        }
        List<String> path = new ArrayList<>(book.base());
        path.add(id);
        this.cards.write(player, book.file(), id, "delete", YamlCards.single(path, null));
    }

    // ------------------------------------------------------------------ like on another map

    private void like(Player player, String map, int page, boolean fresh, Consumer<Player> back) {
        List<String> maps = this.otherMaps(map);
        int at = Editor.page(page, maps.size());
        Menu menu = this.editor.list(player, this.text(player, "se-like-title"), at, Editor.pages(maps.size()), next -> this.like(player, map, next, fresh, back), back);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < maps.size(); i++) {
            String from = maps.get(at * Auction.INNER.length + i);
            ConfigurationSection types = this.types(from);
            YamlCards.Book book = this.book(from);
            List<String> lore = new ArrayList<>();
            for (String id : types.getKeys(false)) {
                ConfigurationSection one = types.getConfigurationSection(id);
                if (one != null && lore.size() < 12) {
                    var currency = this.plugin.service().currencyManager().get(this.money(from, one));
                    lore.add(Text.color("&7") + Text.strip(this.cards.name(player, book, id, one)) + ": " + (one.getDouble("price") <= 0 ? this.text(player, "se-off")
                            : Text.color("&f") + (currency == null ? this.plugin.service().currencyManager().primary() : currency).format(java.math.BigDecimal.valueOf(one.getDouble("price")))));
                }
            }
            lore.addAll(this.placed.lines(player, fresh ? "se-like-new" : "se-like-click", "%map%", this.mapTitle(player, map)));
            menu.set(Auction.INNER[i], Menu.item(from.contains("anarchy") ? Material.NETHERITE_SWORD : Material.GRASS_BLOCK, Text.color("&e&l") + this.mapTitle(player, from), lore), click -> {
                if (fresh && !click.right()) {
                    this.turnOn(click.player(), from, map, back);
                } else if (!click.right()) {
                    this.copy(click.player(), from, map, click.shift());
                    back.accept(click.player());
                }
            });
        }
        menu.open(player);
    }

    /** Валюта вида: своя или карты. / A type's currency: its own or the map's. */
    private String money(String map, ConfigurationSection type) {
        String own = type.getString("currency", "");
        return own == null || own.isBlank() ? this.cards.yaml("config.yml").getString("private-blocks.maps." + map + ".currency", "") : own;
    }

    /** Цены (или все настройки) с другой карты; чего здесь нет — добавляется, лишнее остаётся. / Prices (or every setting) of another map; what is missing here is added, what is extra stays. */
    private void copy(Player player, String from, String to, boolean everything) {
        ConfigurationSection source = this.types(from);
        ConfigurationSection mine = this.types(to);
        if (source == null) {
            return;
        }
        String wanted = this.cards.yaml("config.yml").getString("private-blocks.maps." + to + ".currency", "");
        Map<List<String>, Object> all = new LinkedHashMap<>();
        int touched = 0;
        for (String id : source.getKeys(false)) {
            ConfigurationSection one = source.getConfigurationSection(id);
            if (one == null) {
                continue;
            }
            String here = mine == null ? null : mine.getKeys(false).stream().filter(other -> material(mine.getConfigurationSection(other)) == material(one)).findFirst().orElse(mine.isConfigurationSection(id) ? id : null);
            ConfigurationSection now = here == null ? null : mine.getConfigurationSection(here);
            Map<String, Object> values = new LinkedHashMap<>();
            for (Map.Entry<String, Object> entry : one.getValues(false).entrySet()) {
                boolean price = List.of("price", "repair-price", "upgrade-price").contains(entry.getKey());
                if (now == null && (everything || !entry.getKey().equals("slot")) || now != null && (price || everything && !entry.getKey().equals("block"))) {
                    values.put(entry.getKey(), entry.getValue());
                }
            }
            String money = this.money(from, one);
            values.put("currency", money.equals(wanted) ? "" : money);
            if (now == null || everything) {
                String way = one.getString("source", "");
                values.put("source", way == null || way.isBlank() ? this.cards.yaml("config.yml").getString("private-blocks.maps." + from + ".source", "any") : way);
            }
            if (now == null && !everything) {
                // новый вид — по высоте этой карты / a new type — with this map's height
                values.put("height", whole(mine) ? 0 : one.getInt("height", 0) > 0 ? one.getInt("height") : PrivateBlocks.half(one.getInt("size", 5)));
            }
            boolean changed = false;
            for (Map.Entry<String, Object> entry : values.entrySet()) {
                Object old = now == null ? null : now.get(entry.getKey());
                boolean way = entry.getKey().equals("source") && now != null && (old == null || String.valueOf(old).isBlank())
                        && this.cards.yaml("config.yml").getString("private-blocks.maps." + to + ".source", "any").equals(entry.getValue());
                if (!way && (now == null || !String.valueOf(entry.getValue()).equals(old == null ? "" : String.valueOf(old)))) {
                    this.type(all, to, here == null ? id : here).accept(entry.getKey(), entry.getValue());
                    changed = true;
                }
            }
            touched += changed ? 1 : 0;
        }
        if (everything) {
            // и само окно: ряды, рамка, заливка, заголовок / and the window itself: rows, the frame, the fill, the title
            String base = "private-blocks.maps.";
            for (String key : List.of("title", "title-color", "rows", "frame", "fill", "frame-lore", "fill-lore")) {
                Object theirs = this.cards.yaml("config.yml").get(base + from + ".shop." + key);
                Object ours = this.cards.yaml("config.yml").get(base + to + ".shop." + key);
                if (!java.util.Objects.equals(theirs, ours)) {
                    all.put(List.of("private-blocks", "maps", to, "shop", key), theirs);
                }
            }
        }
        if (all.isEmpty()) {
            this.plugin.lang().send(player, "se-like-same", "%from%", this.mapTitle(player, from), "%map%", this.mapTitle(player, to));
        } else if (this.cards.write(player, "config.yml", this.mapTitle(player, from) + " → " + this.mapTitle(player, to), "edit", all)) {
            this.plugin.lang().send(player, "se-like-done", "%from%", this.mapTitle(player, from), "%map%", this.mapTitle(player, to), "%count%", String.valueOf(touched));
        }
    }

    private YamlCards.Book book(String map) {
        String own = this.cards.yaml("config.yml").getString("private-blocks.maps." + map + ".currency", "");
        var currency = own == null || own.isBlank() ? null : this.plugin.service().currencyManager().get(own);
        return YamlCards.privates(map, (currency == null ? this.plugin.service().currencyManager().primary() : currency).id(), this.cards.yaml("config.yml").getString("private-blocks.maps." + map + ".source", "any"));
    }
}

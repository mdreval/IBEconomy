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

    Editor(IBEconomy plugin) {
        this.plugin = plugin;
        this.cases = new CaseEditor(plugin);
        this.contracts = new ContractEditor(plugin);
        this.collections = new CollectionEditor(plugin);
    }

    // ------------------------------------------------------------------ helpers

    private String text(Player player, String key, Object... placeholders) {
        return this.plugin.lang().get(player, key, placeholders);
    }

    private List<String> lines(Player player, String key, Object... placeholders) {
        return List.of(this.text(player, key, placeholders).split("\n"));
    }

    private void ask(Player player, String key, Consumer<String> action, Object... placeholders) {
        player.closeInventory();
        this.plugin.extras().chatInput().ask(player, key, action, placeholders);
    }

    private File file(String name) {
        return this.plugin.file(name);
    }

    /** Записать настройку и сказать об этом. / Write a setting and report it. */
    private boolean write(Player player, String name, String rendered, String... path) {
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
    private Menu list(Player player, String title, int page, int pages, IntConsumer open, Consumer<Player> back) {
        Menu menu = new Menu(6, title);
        this.plugin.extras().auction().frame(menu, Material.PURPLE_STAINED_GLASS_PANE);
        Paging.buttons(this.plugin, player, menu, page, pages, open);
        menu.set(45, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        return menu;
    }

    private static int pages(int size) {
        return Math.max(1, (size + Auction.INNER.length - 1) / Auction.INNER.length);
    }

    private static int page(int page, int size) {
        return Math.max(0, Math.min(page, pages(size) - 1));
    }

    // ------------------------------------------------------------------ main

    public void open(Player player) {
        Menu menu = new Menu(4, this.text(player, "ed-title")).admin().framed();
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
        // 1.5.5: окна-диалоги или сундуки / dialog windows or chests
        boolean windows = this.dialogWindows();
        ItemStack look = Menu.item(Material.PAINTING, this.text(player, "ed-windows", "%value%", this.text(player, windows ? "ed-on" : "ed-off")), this.lines(player, "ed-windows-lore"));
        menu.set(23, windows ? Menu.glow(look) : look, click -> this.toggleWindows(click.player()));
        menu.set(31, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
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
                next -> this.prices(player, next, search, map), this::open);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            Material material = all.get(at * Auction.INNER.length + i);
            BigDecimal own = sell.own(material, map);
            BigDecimal price = own != null ? own : sell.own(material, null);
            String shown = price == null || price.signum() <= 0 ? this.text(player, "ed-not-bought") : sell.currency().format(price);
            menu.set(Auction.INNER[i], Menu.item(material, Text.color("&e") + Auction.itemName(new ItemStack(material)),
                    this.lines(player, "ed-price-lore", "%price%", shown)), click -> {
                String[] path = map == null ? new String[] {"default", material.name()} : new String[] {"maps", sell.mapKey(map), material.name()};
                if (click.right()) {
                    if (this.write(player, "prices.yml", click.shift() ? null : "0", path)) {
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

    private void reload(Feature feature) {
        feature.load(this.plugin.getConfig());
    }

    // ------------------------------------------------------------------ traders

    private void traders(Player player, int page) {
        Traders traders = this.plugin.extras().traders();
        List<String[]> keys = new ArrayList<>();
        for (String id : traders.presetIds()) {
            if (traders.offersOf(id, true) != null) {
                keys.add(new String[] {id, "p"});
            }
        }
        for (String id : traders.ids()) {
            // торговцы на заготовке правятся вместе с ней / traders linked to a preset are edited with it
            Traders.Trader trader = traders.get(id);
            // 1.5.4: видны все поставленные — их можно удалить / every placed one is shown — it can be deleted here
            if (trader != null) {
                keys.add(new String[] {id, trader.mode.equals("shop") && trader.shop.isEmpty() ? "" : "n"});
            }
        }
        int at = page(page, keys.size());
        Menu menu = this.list(player, this.text(player, "ed-traders"), at, pages(keys.size()), next -> this.traders(player, next), this::open);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < keys.size(); i++) {
            String[] key = keys.get(at * Auction.INNER.length + i);
            boolean preset = key[1].equals("p");
            if (key[1].equals("n")) {
                Traders.Trader npc = traders.get(key[0]);
                if (npc != null) {
                    menu.set(Auction.INNER[i], Menu.item(Material.PLAYER_HEAD, traders.nameIn(key[0], false, player), this.npcLore(player, npc)), click -> this.npc(click.player(), key[0], page));
                }
                continue;
            }
            List<Traders.Offer> offers = traders.offersOf(key[0], preset);
            List<String> about = new ArrayList<>(this.lines(player, preset ? "ed-preset-lore" : "ed-trader-lore", "%count%", String.valueOf(offers.size())));
            about.addAll(1, this.lines(player, "ed-id", "%id%", key[0]));
            menu.set(Auction.INNER[i], Menu.item(preset ? Material.EMERALD : Material.VILLAGER_SPAWN_EGG, traders.nameIn(key[0], preset, player), about),
                    click -> this.offers(click.player(), key[0], preset, 0));
        }
        menu.open(player);
    }

    private List<String> npcLore(Player player, Traders.Trader npc) {
        List<String> lore = new ArrayList<>(this.lines(player, "ed-npc-lore", "%what%", npc.shop.isEmpty() ? npc.action.isEmpty() ? npc.mode : npc.action
                : Text.strip(this.plugin.extras().traders().nameIn(npc.shop, true, player)), "%where%", where(npc)));
        lore.addAll(Math.min(2, lore.size()), this.lines(player, "ed-id", "%id%", npc.id));
        return lore;
    }

    private static String where(Traders.Trader trader) {
        org.bukkit.Location at = trader.location;
        return at == null || at.getWorld() == null ? "-" : at.getWorld().getName() + " " + at.getBlockX() + " " + at.getBlockY() + " " + at.getBlockZ();
    }

    /** 1.5.4: удалить поставленного торговца — Shift+клик. / Delete a placed trader with Shift+click. */
    private void deleteButton(Player player, Menu menu, int slot, String id) {
        Traders.Trader trader = this.plugin.extras().traders().get(id);
        if (trader == null) {
            return;
        }
        menu.set(slot, Menu.item(Material.LAVA_BUCKET, this.text(player, "ed-trader-delete"), this.lines(player, "ed-trader-delete-lore", "%where%", where(trader))), click -> {
            if (click.shift() && this.plugin.extras().traders().delete(id)) {
                this.plugin.lang().send(click.player(), "trader-deleted", "%name%", id);
                this.traders(click.player(), 0);
            }
        });
    }

    /** 1.5.4: житель с общим магазином или действием. / A villager with a shared shop or an action. */
    private void npc(Player player, String id, int page) {
        Traders traders = this.plugin.extras().traders();
        Traders.Trader trader = traders.get(id);
        if (trader == null) {
            this.traders(player, 0);
            return;
        }
        Menu menu = new Menu(3, Menu.fit(this.text(player, "ed-offers-title", "%name%", Text.strip(traders.nameIn(id, false, player))))).framed();
        if (!trader.shop.isEmpty() && traders.offersOf(trader.shop, true) != null) {
            menu.set(11, Menu.item(Material.EMERALD, this.text(player, "ed-npc-shop", "%name%", Text.strip(traders.nameIn(trader.shop, true, player))), this.lines(player, "ed-npc-shop-lore")),
                    click -> this.offers(click.player(), trader.shop, true, 0));
        }
        this.deleteButton(player, menu, 15, id);
        menu.set(18, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.traders(click.player(), page));
        menu.open(player);
    }

    private void offers(Player player, String id, boolean preset, int page) {
        Traders traders = this.plugin.extras().traders();
        List<Traders.Offer> offers = traders.offersOf(id, preset);
        if (offers == null) {
            this.traders(player, 0);
            return;
        }
        int at = page(page, offers.size());
        Menu menu = this.list(player, Menu.fit(this.text(player, "ed-offers-title", "%name%", Text.strip(traders.nameIn(id, preset, player)))), at, pages(offers.size()),
                next -> this.offers(player, id, preset, next), who -> this.traders(who, 0));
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
                this.lines(player, "ed-permission-lore")), click -> {
            if (click.right()) {
                offer.permission = "";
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

    // ------------------------------------------------------------------ kits

    private void kits(Player player, int page) {
        JoinKits kits = this.plugin.extras().joinKits();
        List<String> ids = kits.ids();
        int at = page(page, ids.size());
        Menu menu = this.list(player, this.text(player, "ed-kits"), at, pages(ids.size()), next -> this.kits(player, next), this::open);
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
                this.lines(player, "ed-kit-rank-lore")), click -> {
            List<Ranks.Rank> all = new ArrayList<>(ranks.all());
            int next = rank == null ? 0 : all.indexOf(rank) + 1;
            kit.set("rank", click.right() || next >= all.size() ? null : all.get(next).id());
            again.run();
        });
        String permission = kit.getString("permission", "");
        menu.set(43, Menu.item(Material.NAME_TAG, this.text(player, "ed-permission", "%value%", permission == null || permission.isEmpty() ? "-" : permission),
                this.lines(player, "ed-kit-permission-lore")), click -> {
            if (click.right()) {
                kit.set("permission", "");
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
                    this.lines(player, "ed-command-lore", "%price%", paid ? cost.currency().format(cost.amount()) : this.text(player, "ed-free"))), click -> {
                if (click.right()) {
                    this.cost(player, name, "0");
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
            case "personal-storage" -> "ENDER_CHEST";
            case "smith" -> "ANVIL";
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

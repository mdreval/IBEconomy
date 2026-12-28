package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.feature.ConfirmMenu;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * Аукцион (1.4.0): у каждой карты свой рынок — предметы и деньги этой карты. Продажа по цене или ставками, категории,
 * поиск, сортировка, витрина игрока, почтовый ящик (купленное, снятое, истёкшее, посылки /mail send). Лимит лотов и
 * налог — по лестнице прав (group.vip … group.ultra). На картах из disabled-maps (хаб) не открывается.
 * Auction (1.4.0): every map has its own market — that map's items and money. Fixed price or bids, categories, search,
 * sorting, a player's store, a mailbox (bought, removed, expired, parcels /mail send). Listing limit and tax follow a
 * permission ladder (group.vip … group.ultra). Doesn't open on disabled-maps (the hub).
 */
public final class Auction extends Feature implements Listener {
    /** Лот. bid — ставки (price — текущая ставка или стартовая цена). / A lot. bid — bidding (price — the current bid or the start). */
    static final class Lot {
        long id;
        UUID seller;
        String sellerName;
        String group;
        String currency;
        BigDecimal price;
        boolean bid;
        UUID bidder;
        String bidderName = "";
        String item;
        long created;
        long until;
        /** Налог продавца по его правам при выставлении; -1 — неизвестен. / The seller's tax by their permissions when listed; -1 — unknown. */
        double tax = -1;
    }

    /** Письмо: предмет (или null — только записка) на карте group. / A mail entry: an item (or null — a note) on map group. */
    static final class Mail {
        long id;
        String group;
        String item;
        String from;
        String reason;
        long time;
    }

    /** Что игрок смотрит в меню. / What the player looks at in the menu. */
    static final class View {
        String category = "all";
        String sort = "new";
        String search = "";
        UUID seller;
        String sellerName;
        int page;
        int mailPage;
        /** 1.5.2: открыто окно одного предмета (все мечи разных игроков); null — общий список. / One item's window is open; null — the whole list. */
        Material item;
        /** Страница общего списка, куда вернёт «Назад». / The page of the whole list "Back" returns to. */
        int listPage;
        /** Одинаковые предметы — одной иконкой; null — как в config.yml. / Same items as one icon; null — as in config.yml. */
        Boolean grouped;
        /** 1.5.2: открыт донатный маркет, а не аукцион. / The donation market is open, not the auction. */
        boolean donate;
        /** Карта, чей аукцион открыт (голограмма или кнопка с картой); null — карта игрока. / The viewed map; null — the player's map. */
        String group;
    }

    static final List<String> CATEGORIES = List.of("all", "blocks", "tools", "weapons", "armor", "food", "potions", "enchanted", "misc");
    static final List<String> SORTS = List.of("new", "cheap", "expensive", "ending");

    /** 1.5.2: в сети лоты и почта общие для всех серверов. / In a network lots and mail are shared by all servers. */
    private final com.igrobar.ibeconomy.network.SharedMap<Lot> lots = this.shared("lot", Auction::write, Auction::readLot, this::save);
    private final com.igrobar.ibeconomy.network.SharedMap<Mail> letters = this.shared("mail", Auction::write, Auction::readMail, this::save);
    /** Письма по игрокам — чтобы не перебирать все. / Mail by player — so not every letter is looked through. */
    private final Map<UUID, Map<String, Mail>> mail = new ConcurrentHashMap<>();
    private final Map<UUID, View> views = new ConcurrentHashMap<>();
    private long nextId = 1;
    private boolean loaded;
    /** 1.5.4: свои продажи и покупки. / Own sales and purchases. */
    private final SaleLog sales;
    /** 1.5.0: история цен. / Price history. */
    private final PriceHistory history;

    public Auction(IBEconomy plugin) {
        super(plugin);
        this.history = new PriceHistory(plugin, this);
        this.sales = new SaleLog(plugin);
    }

    @Override
    protected String path() {
        return "auction";
    }

    private File file() {
        return this.plugin.file("auction-data.yml");
    }

    @Override
    protected void reloaded() {
        if (!this.loaded) {
            this.loaded = true;
            this.letters.listen((id, old, now, remote) -> {
                UUID owner = UUID.fromString(id.substring(0, id.indexOf(':')));
                if (now != null) {
                    this.mail.computeIfAbsent(owner, uuid -> new ConcurrentHashMap<>()).put(id, now);
                } else {
                    Map<String, Mail> own = this.mail.get(owner);
                    if (own != null) {
                        own.remove(id);
                    }
                }
            });
            if (!this.joinNetwork(this.file(), this::importFile, this.lots, this.letters)) {
                this.load(this.file(), (lot, id) -> this.lots.fill(String.valueOf(id), lot), (owner, entry) -> this.letters.fill(owner + ":" + entry.id, entry));
            }
            this.history.load();
        }
    }

    // ------------------------------------------------------------------ storage

    /** Был один сервер, теперь сеть: лоты и почта переезжают в общую базу. / Was one server, now a network: lots and mail move to the shared database. */
    private void importFile() {
        this.load(this.moved, (lot, id) -> {
            lot.id = this.newNumber();
            this.lots.keep(String.valueOf(lot.id), lot);
        }, (owner, entry) -> {
            entry.id = letterId();
            this.letters.keep(owner + ":" + entry.id, entry);
        });
    }

    /** Номер лота: в сети — единый счётчик базы. / A lot number: in a network — one counter in the database. */
    private long newNumber() {
        if (this.network() == null) {
            synchronized (this) {
                return this.nextId++;
            }
        }
        try {
            return com.igrobar.ibeconomy.network.SharedMap.nextNumber(this.network(), "lot");
        } catch (java.sql.SQLException exception) {
            return letterId(); // база молчит: уникальный номер, хоть и длинный / the database is silent: a unique number, though a long one
        }
    }

    /** Номер письма не повторится ни на одном сервере. / A letter number never repeats on any server. */
    private static long letterId() {
        return (System.currentTimeMillis() << 20) | java.util.concurrent.ThreadLocalRandom.current().nextInt(1 << 20);
    }

    static String write(Lot lot) {
        return Fields.write("seller", lot.seller, "seller-name", lot.sellerName, "map", lot.group, "currency", lot.currency, "price", lot.price.toPlainString(),
                "bid", lot.bid, "bidder", lot.bidder, "bidder-name", lot.bidderName, "item", lot.item, "created", lot.created, "until", lot.until, "tax", lot.tax);
    }

    static Lot readLot(String id, String text) {
        try {
            Fields f = Fields.read(text);
            Lot lot = new Lot();
            lot.id = Long.parseLong(id);
            lot.seller = f.uuid("seller");
            lot.sellerName = f.get("seller-name", "?");
            lot.group = f.get("map", "");
            lot.currency = f.get("currency", "");
            lot.price = f.decimal("price");
            lot.bid = f.flag("bid");
            lot.bidder = f.uuid("bidder");
            lot.bidderName = f.get("bidder-name", "");
            lot.item = f.get("item");
            lot.created = f.number("created");
            lot.until = f.number("until");
            lot.tax = Double.parseDouble(f.get("tax", "-1"));
            return lot.seller == null ? null : lot;
        } catch (RuntimeException exception) {
            return null;
        }
    }

    static String write(Mail entry) {
        return Fields.write("map", entry.group, "item", entry.item, "from", entry.from, "reason", entry.reason, "time", entry.time);
    }

    static Mail readMail(String id, String text) {
        try {
            Fields f = Fields.read(text);
            Mail entry = new Mail();
            entry.id = Long.parseLong(id.substring(id.indexOf(':') + 1));
            entry.group = f.get("map", "");
            entry.item = f.get("item");
            entry.from = f.get("from", "");
            entry.reason = f.get("reason", "");
            entry.time = f.number("time");
            return entry;
        } catch (RuntimeException exception) {
            return null;
        }
    }

    private synchronized void load(File file, java.util.function.BiConsumer<Lot, Long> lotTo, java.util.function.BiConsumer<UUID, Mail> mailTo) {
        if (!file.isFile()) {
            return;
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        this.nextId = yaml.getLong("next-id", 1);
        ConfigurationSection lotsSection = yaml.getConfigurationSection("lots");
        if (lotsSection != null) {
            for (String key : lotsSection.getKeys(false)) {
                ConfigurationSection s = lotsSection.getConfigurationSection(key);
                if (s == null) {
                    continue;
                }
                try {
                    Lot lot = new Lot();
                    lot.id = Long.parseLong(key);
                    lot.seller = UUID.fromString(s.getString("seller"));
                    lot.sellerName = s.getString("seller-name", "?");
                    lot.group = s.getString("map", "");
                    lot.currency = s.getString("currency", "");
                    lot.price = Money.parse(s.getString("price", "0"));
                    lot.bid = s.getBoolean("bid");
                    String bidder = s.getString("bidder", "");
                    lot.bidder = bidder.isEmpty() ? null : UUID.fromString(bidder);
                    lot.bidderName = s.getString("bidder-name", "");
                    lot.item = s.getString("item");
                    lot.created = s.getLong("created");
                    lot.until = s.getLong("until");
                    lot.tax = s.getDouble("tax", -1);
                    lotTo.accept(lot, lot.id);
                } catch (RuntimeException exception) {
                    this.plugin.getLogger().warning("auction-data.yml: bad lot " + key);
                }
            }
        }
        ConfigurationSection mailSection = yaml.getConfigurationSection("mail");
        if (mailSection != null) {
            for (String owner : mailSection.getKeys(false)) {
                UUID uuid;
                try {
                    uuid = UUID.fromString(owner);
                } catch (IllegalArgumentException ignored) {
                    continue; // не UUID / not a UUID
                }
                for (Map<?, ?> raw : mailSection.getMapList(owner)) {
                    Mail entry = new Mail();
                    entry.id = Long.parseLong(String.valueOf(raw.get("id")));
                    entry.group = String.valueOf(raw.get("map"));
                    Object item = raw.get("item");
                    entry.item = item == null ? null : String.valueOf(item);
                    entry.from = String.valueOf(raw.get("from"));
                    entry.reason = String.valueOf(raw.get("reason"));
                    entry.time = Long.parseLong(String.valueOf(raw.get("time")));
                    mailTo.accept(uuid, entry);
                }
            }
        }
    }

    /** Сохранить всё (снимок под замком, запись в фоне). / Save everything (snapshot under the lock, write in the background). */
    private void save() {
        String text;
        synchronized (this) {
            YamlConfiguration yaml = new YamlConfiguration();
            yaml.set("next-id", this.nextId);
            for (Lot lot : this.lots.values()) {
                String p = "lots." + lot.id + ".";
                yaml.set(p + "seller", lot.seller.toString());
                yaml.set(p + "seller-name", lot.sellerName);
                yaml.set(p + "map", lot.group);
                yaml.set(p + "currency", lot.currency);
                yaml.set(p + "price", lot.price.toPlainString());
                yaml.set(p + "bid", lot.bid);
                yaml.set(p + "bidder", lot.bidder == null ? "" : lot.bidder.toString());
                yaml.set(p + "bidder-name", lot.bidderName == null ? "" : lot.bidderName);
                yaml.set(p + "item", lot.item);
                yaml.set(p + "created", lot.created);
                yaml.set(p + "until", lot.until);
                if (lot.tax >= 0) {
                    yaml.set(p + "tax", lot.tax);
                }
            }
            for (Map.Entry<UUID, Map<String, Mail>> entry : this.mail.entrySet()) {
                if (entry.getValue().isEmpty()) {
                    continue;
                }
                List<Map<String, Object>> list = new ArrayList<>();
                for (Mail m : entry.getValue().values()) {
                    Map<String, Object> row = new LinkedHashMap<>();
                    row.put("id", m.id);
                    row.put("map", m.group);
                    if (m.item != null) {
                        row.put("item", m.item);
                    }
                    row.put("from", m.from);
                    row.put("reason", m.reason);
                    row.put("time", m.time);
                    list.add(row);
                }
                yaml.set("mail." + entry.getKey(), list);
            }
            text = yaml.saveToString();
        }
        File file = this.file();
        this.plugin.tasks().async(() -> {
            synchronized (Auction.class) {
                try {
                    File temp = new File(file.getParentFile(), file.getName() + ".tmp");
                    java.nio.file.Files.writeString(temp.toPath(), text, java.nio.charset.StandardCharsets.UTF_8);
                    java.nio.file.Files.move(temp.toPath(), file.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING,
                            java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                } catch (java.io.IOException exception) {
                    try {
                        java.nio.file.Files.writeString(file.toPath(), text, java.nio.charset.StandardCharsets.UTF_8);
                    } catch (java.io.IOException again) {
                        this.plugin.getLogger().warning("Could not save auction-data.yml: " + again.getMessage());
                    }
                }
            }
        });
    }

    // ------------------------------------------------------------------ settings

    /** Аукцион открыт на этой карте. / The auction is open on this map. */
    boolean mapAllowed(String group) {
        return this.mapAllowed(group, false);
    }

    /** 1.5.2: настройки аукциона или донатного маркета. / The auction's or the donation market's settings. */
    private ConfigurationSection conf(boolean donate) {
        return donate ? this.donation().config : this.config;
    }

    private DonationMarket donation() {
        return this.plugin.extras().donationMarket();
    }

    /** Лот донатного маркета. / A donation market lot. */
    boolean donate(Lot lot) {
        return this.donation().owns(lot.currency);
    }

    /** Текст донатного маркета, если для него есть свой: ah-title → dm-title. / The donation market's own text. */
    private static String key(boolean donate, String key) {
        return donate ? "dm-" + key.substring(3) : key;
    }

    boolean mapAllowed(String group, boolean donate) {
        return this.realMap(group) && !this.onMap(donate ? this.donation().list("disabled-maps") : this.list("disabled-maps"), group);
    }

    List<String> allowedMaps(boolean donate) {
        List<String> out = new ArrayList<>();
        for (String group : this.realMaps()) {
            if (this.mapAllowed(group, donate)) {
                out.add(group);
            }
        }
        return out;
    }

    /**
     * Открыть аукцион карты (кнопка, голограмма, NPC с картой). Выставлять лоты можно только на самой карте.
     * Open a map's auction (a button, hologram or NPC with a map). Lots can be listed only on the map itself.
     */
    public void openMap(Player player, String map) {
        this.openMap(player, map, false);
    }

    void openMap(Player player, String map, boolean donate) {
        String group = MapPick.resolve(this.plugin, map);
        if (group == null || !this.mapAllowed(group, donate)) {
            String here = group == null ? this.plugin.service().groupOf(player.getUniqueId()) : group;
            this.send(player, key(donate, "ah-map-off"), "%map%", this.plugin.groupDisplayName(here, player), "%maps%", this.openMaps(player, donate));
            return;
        }
        View view = this.view(player);
        view.donate = donate;
        view.group = group.equalsIgnoreCase(this.plugin.service().groupOf(player.getUniqueId())) ? null : group;
        view.seller = null;
        view.sellerName = null;
        view.item = null;
        view.page = 0;
        this.browse(player);
    }

    /** Карта открытого аукциона. / The map of the open auction. */
    String viewGroup(Player player) {
        View view = this.view(player);
        return view.group != null ? view.group : this.plugin.service().groupOf(player.getUniqueId());
    }

    /** Можно ли покупать лот этой карты: игрок на ней или открыл её аукцион. / Whether the player may buy on that map. */
    boolean canTrade(Player player, String lotGroup) {
        return lotGroup.equalsIgnoreCase(this.plugin.service().groupOf(player.getUniqueId())) || lotGroup.equalsIgnoreCase(this.viewGroup(player));
    }

    /** Названия карт, где аукцион работает. / The names of maps with an auction. */
    String openMaps(CommandSender viewer, boolean donate) {
        List<String> names = new ArrayList<>();
        for (String group : this.realMaps()) {
            if (this.mapAllowed(group, donate)) {
                names.add(this.plugin.groupDisplayName(group, viewer));
            }
        }
        return names.isEmpty() ? "-" : String.join("&7, &f", names);
    }

    /** Валюты, за которые можно продавать (первая — по умолчанию). / Currencies to sell for (the first is the default). */
    List<Currency> currencies(boolean donate) {
        if (donate) {
            return this.donation().currencies();
        }
        List<Currency> out = new ArrayList<>();
        for (String id : this.list("currencies")) {
            Currency currency = this.plugin.service().currencyManager().get(id);
            if (currency != null && !out.contains(currency) && !this.donation().owns(currency.id())) { // донатная — только на маркете / donation — the market only
                out.add(currency);
            }
        }
        if (out.isEmpty()) {
            out.add(this.plugin.service().currencyManager().primary());
        }
        return out;
    }

    /** Лестница прав: "право" → число, плюс default. / A permission ladder: "permission" → number, plus default. */
    static Map<String, Double> ladder(ConfigurationSection section) {
        Map<String, Double> out = new LinkedHashMap<>();
        if (section == null) {
            return out;
        }
        // точка в праве (group.vip) — для Bukkit вложенный раздел, берём листья / dotted keys are nested for Bukkit
        for (String key : section.getKeys(true)) {
            if (!section.isConfigurationSection(key)) {
                out.put(key, section.getDouble(key));
            }
        }
        return out;
    }

    /** Значение лестницы для игрока: max (лимиты) или min (налог) среди его прав и default. / The ladder value for a player. */
    static double ladderValue(Map<String, Double> ladder, java.util.function.Predicate<String> has, boolean highest, double fallback) {
        double value = ladder.getOrDefault("default", fallback);
        for (Map.Entry<String, Double> entry : ladder.entrySet()) {
            if (entry.getKey().equals("default") || !has.test(entry.getKey())) {
                continue;
            }
            value = highest ? Math.max(value, entry.getValue()) : Math.min(value, entry.getValue());
        }
        return value;
    }

    int limit(Player player, boolean donate) {
        return this.plugin.extras().ranks().most(player, (int) ladderValue(ladder(this.conf(donate).getConfigurationSection("limits")), player::hasPermission, true, 5), Ranks.Rank::lots);
    }

    double tax(Player player, boolean donate) {
        return this.plugin.extras().ranks().tax(player, ladderValue(ladder(this.conf(donate).getConfigurationSection("tax")), player::hasPermission, false, 5));
    }

    /** Налог продавца, когда его нет в сети (по сохранённому при выставлении). / Tax for an offline seller. */
    double taxOf(Lot lot) {
        Player online = Bukkit.getPlayer(lot.seller);
        if (online != null) {
            return this.tax(online, this.donate(lot));
        }
        if (lot.tax >= 0) {
            return lot.tax;
        }
        return ladderValue(ladder(this.conf(this.donate(lot)).getConfigurationSection("tax")), key -> false, false, 5);
    }

    BigDecimal priceLimit(Currency currency, String which) {
        BigDecimal value = Money.parse(this.conf(this.donation().owns(currency.id())).getString("price-limits." + currency.id() + "." + which, "0"));
        return value == null ? BigDecimal.ZERO : value;
    }

    boolean blacklisted(ItemStack item) {
        for (String name : this.list("blacklist")) {
            if (item.getType().name().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }
        return false;
    }

    long durationMillis(boolean bid, boolean donate) {
        double hours = this.conf(donate).getDouble(bid ? "bid-duration-hours" : "duration-hours", bid ? 24 : 48);
        return (long) (Math.max(0.05, hours) * 3_600_000L);
    }

    /** Категория предмета. / The item's category. */
    static String category(ItemStack item) {
        Material type = item.getType();
        String name = type.name();
        ItemMeta meta = item.getItemMeta();
        if (type == Material.ENCHANTED_BOOK || (meta != null && meta.hasEnchants())) {
            return "enchanted";
        }
        if (name.endsWith("_HELMET") || name.endsWith("_CHESTPLATE") || name.endsWith("_LEGGINGS") || name.endsWith("_BOOTS")
                || type == Material.SHIELD || type == Material.ELYTRA || name.endsWith("_HORSE_ARMOR")) {
            return "armor";
        }
        if (name.endsWith("_SWORD") || type == Material.BOW || type == Material.CROSSBOW || type == Material.TRIDENT || name.equals("MACE")
                || type == Material.ARROW || name.endsWith("_ARROW")) {
            return "weapons";
        }
        if (name.endsWith("_PICKAXE") || name.endsWith("_AXE") || name.endsWith("_SHOVEL") || name.endsWith("_HOE") || type == Material.SHEARS
                || type == Material.FISHING_ROD || type == Material.FLINT_AND_STEEL || name.endsWith("BRUSH")) {
            return "tools";
        }
        if (name.contains("POTION") || type == Material.EXPERIENCE_BOTTLE) {
            return "potions";
        }
        if (type.isEdible()) {
            return "food";
        }
        if (type.isBlock()) {
            return "blocks";
        }
        return "misc";
    }

    static String itemName(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta != null && meta.hasDisplayName()) {
            return meta.getDisplayName();
        }
        String name = item.getType().name().toLowerCase(Locale.ROOT).replace('_', ' ');
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    /** Следующая минимальная ставка. / The next minimal bid. */
    BigDecimal nextBid(Lot lot, Currency currency) {
        if (lot.bidder == null) {
            return lot.price;
        }
        BigDecimal step = lot.price.multiply(BigDecimal.valueOf(this.config.getDouble("bid-step-percent", 5))).divide(BigDecimal.valueOf(100), 8, RoundingMode.UP);
        BigDecimal next = currency.scale(lot.price.add(step));
        if (next.compareTo(lot.price) <= 0) {
            next = lot.price.add(BigDecimal.ONE); // шаг меньше копейки — хотя бы +1 / a step below one unit — at least +1
        }
        return next;
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        Auction auction = this;
        List<BaseCommand> list = new ArrayList<>();
        list.add(new BaseCommand(this.plugin, this.commandName("ah"), this.commandAliases(List.of("auction")), "ibeconomy.auction") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                auction.command(sender, label, args, false);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return auction.complete(sender, args, false);
            }
        });
        String mailName = this.config.getString("mail-command", "mail");
        List<String> mailAliases = new ArrayList<>(this.config.getStringList("mail-aliases"));
        String own = this.ownMail();
        if (mailName == null || mailName.isBlank()) {
            mailName = own;
        } else if (!own.isEmpty() && !own.equalsIgnoreCase(mailName) && mailAliases.stream().noneMatch(own::equalsIgnoreCase)) {
            mailAliases.add(own);
        }
        if (!mailName.isBlank()) {
            list.add(new BaseCommand(this.plugin, mailName, mailAliases, "ibeconomy.auction") {
                @Override
                protected void run(CommandSender sender, String label, String[] args) {
                    auction.mailCommand(sender, label, args);
                }

                @Override
                protected List<String> complete(CommandSender sender, String[] args) {
                    if (args.length == 1) {
                        return List.of("send");
                    }
                    return args.length == 2 && args[0].equalsIgnoreCase("send") ? null : List.of();
                }
            });
        }
        return list;
    }

    /** 1.5.8: команда почты, которую не занимает другой плагин; пусто — выключена. / The mail command no other plugin takes; empty — off. */
    String ownMail() {
        String own = this.plugin.getConfig().getString("auction.mail-own-command", "ibmail");
        return own == null ? "" : own.trim().toLowerCase(Locale.ROOT);
    }

    List<String> complete(CommandSender sender, String[] args, boolean donate) {
        if (args.length == 1) {
            List<String> out = new ArrayList<>(donate ? List.of("sell", "sellinv", "player", "search", "my", "sales", "mail") : List.of("sell", "sellinv", "bid", "player", "search", "my", "sales", "mail", "prices"));
            if (sender.hasPermission("ibeconomy.auction.admin")) {
                out.add("admin");
            }
            return out;
        }
        String sub = args[0].toLowerCase(Locale.ROOT);
        if ((sub.equals("sell") && args.length == 4) || (sub.equals("bid") && args.length == 3)) {
            return this.currencies(donate).stream().map(Currency::id).toList();
        }
        if ((sub.equals("sell") || sub.equals("bid")) && args.length == 2) {
            return List.of("<price>");
        }
        if (sub.equals("sell") && args.length == 3) {
            return List.of("1", "16", "32", "64");
        }
        if (sub.equals("player") && args.length == 2) {
            return null;
        }
        if (sub.equals("admin") && sender.hasPermission("ibeconomy.auction.admin")) {
            if (args.length == 2) {
                return List.of("remove", "list", "clear");
            }
            if (args.length == 3 && args[1].equalsIgnoreCase("remove")) {
                return List.copyOf(this.lots.ids());
            }
            if (args.length == 3) {
                return null;
            }
        }
        return List.of();
    }

    void command(CommandSender sender, String label, String[] args, boolean donate) {
        String sub = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
        if (sub.equals("admin")) {
            this.admin(sender, label, args);
            return;
        }
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        String group = this.plugin.service().groupOf(player.getUniqueId());
        // /ah anarchy — аукцион карты Анархия (из хаба тоже): смотреть, покупать, ставить
        // /ah anarchy — the Anarchy auction (from the hub too): browse, buy, bid
        String asMap = args.length == 1 && !List.of("sell", "bid", "auction", "player", "search", "my", "mail", "prices", "history", "sales", "sellinv", "help", "?").contains(sub)
                ? MapPick.resolve(this.plugin, args[0]) : null;
        if (asMap != null) {
            this.openMap(player, asMap, donate);
            return;
        }
        if (!this.mapAllowed(group, donate)) {
            // хаб: аукцион не открывается, подсказка и кнопки карт / the hub: closed, a hint and map buttons
            this.send(player, key(donate, "ah-map-off"), "%map%", this.plugin.groupDisplayName(group, player), "%maps%", this.openMaps(player, donate));
            MapPick.offer(this.plugin, player, this.allowedMaps(donate), m -> "/" + label + " " + m);
            return;
        }
        this.view(player).group = null;
        this.view(player).donate = donate;
        this.view(player).item = null;
        if (donate && List.of("bid", "auction", "prices", "history").contains(sub)) {
            sub = "help"; // на маркете — только твёрдая цена / the market has fixed prices only
        }
        switch (sub) {
            case "sell" -> this.sell(player, label, args, false);
            case "sellinv" -> this.sellInventory(player, label, args);
            case "sales" -> this.sales.open(player, this::myLots);
            case "bid", "auction" -> this.sell(player, label, args, true);
            case "prices", "history" -> this.history.open(player, group, args.length > 1
                    ? String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)).toLowerCase(Locale.ROOT) : "", 0);
            case "player" -> {
                if (args.length < 2) {
                    this.send(player, key(donate, "ah-usage"), "%label%", label);
                    return;
                }
                var target = this.plugin.service().named(args[1]);
                View view = this.view(player);
                view.seller = target.uuid();
                view.sellerName = target.name();
                view.page = 0;
                this.browse(player);
            }
            case "search" -> {
                View view = this.view(player);
                view.search = args.length > 1 ? String.join(" ", java.util.Arrays.asList(args).subList(1, args.length)).toLowerCase(Locale.ROOT) : "";
                view.page = 0;
                this.browse(player);
            }
            case "my" -> this.myLots(player);
            case "mail" -> this.mailbox(player);
            case "help", "?" -> this.send(player, key(donate, "ah-usage"), "%label%", label);
            default -> {
                View view = this.view(player);
                view.seller = null;
                view.sellerName = null;
                this.browse(player);
            }
        }
    }

    private View view(Player player) {
        return this.views.computeIfAbsent(player.getUniqueId(), uuid -> new View());
    }

    // ------------------------------------------------------------------ selling

    long activeLots(UUID uuid, boolean donate) {
        return this.lots.values().stream().filter(lot -> lot.seller.equals(uuid) && this.donate(lot) == donate).count();
    }

    /** Лотов на карте (null — на всех). / Lots on a map (null — on every map). */
    long total(String group, boolean donate) {
        return this.lots.values().stream().filter(lot -> this.donate(lot) == donate && (group == null || lot.group.equalsIgnoreCase(group))).count();
    }

    void sell(Player player, String label, String[] args, boolean bid) {
        if (this.blocked(player)) {
            return;
        }
        boolean donate = this.view(player).donate;
        if (args.length < 2) {
            this.send(player, key(donate, "ah-usage"), "%label%", label);
            return;
        }
        BigDecimal price = Money.parse(args[1]);
        int argCurrency = bid ? 2 : 3;
        Currency currency = this.currencies(donate).get(0);
        if (args.length > argCurrency) {
            Currency chosen = this.plugin.service().currencyManager().get(args[argCurrency]);
            if (chosen == null || !this.currencies(donate).contains(chosen)) {
                this.send(player, "ah-bad-currency", "%currencies%", String.join(", ", this.currencies(donate).stream().map(Currency::id).toList()));
                if (chosen != null && !donate && this.donation().owns(chosen.id())) {
                    this.send(player, "dm-only-here", "%command%", this.donation().commandName("dmarket"), "%currency%", chosen.namePlural());
                }
                return;
            }
            currency = chosen;
        }
        if (price == null || price.signum() <= 0) {
            this.send(player, "invalid-amount", "%input%", args[1]);
            return;
        }
        price = currency.scale(price);
        BigDecimal min = this.priceLimit(currency, "min");
        BigDecimal max = this.priceLimit(currency, "max");
        if (min.signum() > 0 && price.compareTo(min) < 0 || max.signum() > 0 && price.compareTo(max) > 0) {
            this.send(player, "ah-price-range", "%min%", currency.format(min), "%max%", max.signum() > 0 ? currency.format(max) : "∞");
            return;
        }
        ItemStack hand = player.getInventory().getItemInMainHand();
        if (hand == null || hand.getType() == Material.AIR || hand.getAmount() <= 0) {
            this.send(player, "ah-empty-hand");
            return;
        }
        if (this.blacklisted(hand)) {
            this.send(player, "ah-blacklisted");
            return;
        }
        int amount = hand.getAmount();
        if (!bid && args.length > 2) {
            amount = (int) number(args[2], -1);
            if (amount < 1 || amount > hand.getAmount()) {
                this.send(player, "invalid-amount", "%input%", args[2]);
                return;
            }
        }
        int limit = this.limit(player, donate);
        if (this.activeLots(player.getUniqueId(), donate) >= limit) {
            this.send(player, "ah-limit", "%limit%", String.valueOf(limit));
            return;
        }
        // взять предмет сейчас, в потоке игрока / take the item now, on the player's thread
        ItemStack lotItem = hand.clone();
        lotItem.setAmount(amount);
        if (amount >= hand.getAmount()) {
            player.getInventory().setItemInMainHand(null);
        } else {
            hand.setAmount(hand.getAmount() - amount);
        }
        this.put(player, currency, price, bid, donate, lotItem, true);
    }

    /** Одна цена за каждую стопку инвентаря: /ah sellinv <цена> [all]. / One price for every stack of the inventory. */
    private void sellInventory(Player player, String label, String[] args) {
        boolean donate = this.view(player).donate;
        BigDecimal wanted = args.length < 2 ? null : Money.parse(args[1]);
        Currency currency = this.currencies(donate).get(0);
        if (this.blocked(player)) {
            return;
        }
        if (wanted == null || wanted.signum() <= 0) {
            this.send(player, "ah-sellinv-usage", "%label%", label);
            return;
        }
        BigDecimal price = currency.scale(wanted);
        BigDecimal min = this.priceLimit(currency, "min");
        BigDecimal max = this.priceLimit(currency, "max");
        if (min.signum() > 0 && price.compareTo(min) < 0 || max.signum() > 0 && price.compareTo(max) > 0) {
            this.send(player, "ah-price-range", "%min%", currency.format(min), "%max%", max.signum() > 0 ? currency.format(max) : "∞");
            return;
        }
        long free = this.limit(player, donate) - this.activeLots(player.getUniqueId(), donate);
        int listed = 0;
        int left = 0;
        // без all панель быстрого доступа остаётся у игрока / without "all" the hotbar stays with the player
        for (int slot = args.length > 2 && args[2].equalsIgnoreCase("all") ? 0 : 9; slot < 36; slot++) {
            ItemStack item = player.getInventory().getItem(slot);
            if (item == null || item.getType() == Material.AIR) {
                continue;
            }
            if (this.blacklisted(item) || listed >= free) {
                left++;
                continue;
            }
            player.getInventory().setItem(slot, null);
            this.put(player, currency, price, false, donate, item.clone(), false);
            listed++;
        }
        if (listed == 0) {
            this.send(player, free <= 0 ? "ah-limit" : "sell-nothing", "%limit%", String.valueOf(this.limit(player, donate)));
            return;
        }
        this.send(player, "ah-sellinv-done", "%count%", String.valueOf(listed), "%price%", currency.format(price), "%left%", String.valueOf(left));
    }

    /** Выставить вещь, которую уже забрали у игрока. / Put up an item already taken from the player. */
    private void put(Player player, Currency currency, BigDecimal price, boolean bid, boolean donate, ItemStack lotItem, boolean tell) {
        String group = currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
        String map = this.plugin.service().groupOf(player.getUniqueId());
        double tax = this.tax(player, donate);
        BigDecimal fee = currency.scale(percent(price, BigDecimal.valueOf(this.conf(donate).getDouble("listing-fee-percent", 0))));
        this.plugin.tasks().async(() -> {
            if (fee.signum() > 0) {
                if (!this.accounts().withdraw(player.getUniqueId(), currency, group, fee, TxType.AUCTION_FEE, player.getName(), null, "auction fee").success()) {
                    this.send(player, "ah-no-fee", "%fee%", currency.format(fee));
                    this.giveBack(player, map, lotItem, "ah-reason-returned");
                    return;
                }
            }
            Lot lot = new Lot();
            lot.id = this.newNumber();
            lot.tax = tax;
            lot.seller = player.getUniqueId();
            lot.sellerName = player.getName();
            lot.group = map;
            lot.currency = currency.id();
            lot.price = price;
            lot.bid = bid;
            lot.item = Signs.encode(lotItem);
            lot.created = System.currentTimeMillis();
            lot.until = lot.created + this.durationMillis(bid, donate);
            if (!this.lots.add(String.valueOf(lot.id), lot)) {
                // база сети недоступна: вещь и сбор возвращаются / the network database is unavailable: the item and the fee come back
                if (fee.signum() > 0) {
                    this.accounts().deposit(player.getUniqueId(), currency, group, fee, TxType.AUCTION_REFUND, "auction", null, "auction fee back");
                }
                this.giveBack(player, map, lotItem, "ah-reason-returned");
                this.send(player, "network-busy");
                return;
            }
            this.treasury().collect("auction", currency, group, fee, "listing fee");
            this.did(player.getUniqueId(), "auction-lot", lotItem.getType().name());
            if (tell) {
                this.send(player, bid ? "ah-listed-bid" : "ah-listed", "%item%", itemName(lotItem), "%amount%", String.valueOf(lotItem.getAmount()),
                    "%price%", currency.format(price), "%time%", duration(lot.until - lot.created));
            }
            this.plugin.audit(player.getName() + " listed #" + lot.id + " " + lotItem.getType() + "x" + lotItem.getAmount() + " for " + price.toPlainString()
                    + " " + currency.id() + (bid ? " (bid)" : "") + " on " + map);
            this.announce(lot, lotItem, currency);
        });
    }

    private void announce(Lot lot, ItemStack item, Currency currency) {
        boolean donate = this.donate(lot);
        BigDecimal from = Money.parse(this.conf(donate).getString("announce-from", "0"));
        if (!this.conf(donate).getBoolean("announce", false) || from == null || lot.price.compareTo(from) < 0) {
            return;
        }
        this.sayMap(lot.group, key(donate, "ah-announce"), "%player%", lot.sellerName, "%item%", itemName(item), "%amount%", String.valueOf(item.getAmount()),
                "%price%", currency.format(lot.price));
    }

    // ------------------------------------------------------------------ menus

    private List<Lot> filtered(Player player, View view) {
        String group = this.viewGroup(player);
        List<Lot> list = new ArrayList<>();
        for (Lot lot : this.lots.values()) {
            if (this.donate(lot) != view.donate || !lot.group.equalsIgnoreCase(group) || (view.seller != null && !lot.seller.equals(view.seller))) {
                continue;
            }
            ItemStack item = Signs.decode(lot.item);
            if (item == null) {
                continue;
            }
            if (view.item != null) {
                if (item.getType() != view.item) {
                    continue;
                }
            } else if (!view.category.equals("all") && !category(item).equals(view.category)) {
                continue;
            }
            if (!view.search.isEmpty()) {
                String text = (item.getType().name().replace('_', ' ') + " " + Text.strip(Text.color(itemName(item))) + " " + lot.sellerName).toLowerCase(Locale.ROOT);
                if (!text.contains(view.search)) {
                    continue;
                }
            }
            list.add(lot);
        }
        // в списке по предметам дешевле тот, у кого меньше цена за штуку / in the by-item list the cheapest is by the price per item
        boolean each = view.item != null || this.grouped(view);
        Map<Long, BigDecimal> prices = new HashMap<>();
        list.forEach(lot -> prices.put(lot.id, each ? each(lot, Signs.decode(lot.item)) : lot.price));
        Comparator<Lot> order = switch (view.sort) {
            case "cheap" -> Comparator.comparing((Lot lot) -> prices.get(lot.id));
            case "expensive" -> Comparator.comparing((Lot lot) -> prices.get(lot.id)).reversed();
            case "ending" -> Comparator.comparingLong((Lot lot) -> lot.until);
            default -> Comparator.comparingLong((Lot lot) -> lot.created).reversed();
        };
        list.sort(order);
        return list;
    }

    /** 1.5.2: показывать ли одинаковые предметы одной иконкой (в лотах одного игрока — нет). / Whether same items share one icon. */
    private boolean grouped(View view) {
        return view.seller == null && (view.grouped != null ? view.grouped : this.conf(view.donate).getBoolean("group-items", true));
    }

    /** Цена за штуку. / The price per item. */
    private static BigDecimal each(Lot lot, ItemStack item) {
        return item == null || item.getAmount() <= 1 ? lot.price : lot.price.divide(BigDecimal.valueOf(item.getAmount()), 8, RoundingMode.HALF_UP);
    }

    /** Иконка предмета, который продают несколько раз: сколько лотов, у скольких игроков, цены. / An item listed several times. */
    private ItemStack groupIcon(Player player, List<Lot> lots) {
        ItemStack first = Signs.decode(lots.get(0).item);
        // зелья и книги без содержимого выглядят одинаково — берётся вид первого лота / empty potions and books look the same — the first lot's look
        ItemStack icon = category(first).equals("potions") || first.getType() == Material.ENCHANTED_BOOK ? first.clone() : new ItemStack(first.getType());
        icon.setAmount(Math.max(1, Math.min(icon.getMaxStackSize(), lots.size())));
        ItemMeta meta = icon.getItemMeta();
        if (meta == null) {
            return icon;
        }
        List<String> lore = new ArrayList<>();
        lore.add(this.plugin.lang().get(player, "ah-group-lots", "%count%", String.valueOf(lots.size()),
                "%sellers%", String.valueOf(lots.stream().map(lot -> lot.seller).distinct().count())));
        // цены в разных валютах не сравниваются / prices in different currencies are not compared
        if (lots.stream().map(lot -> lot.currency).distinct().count() == 1) {
            Currency currency = this.currency(lots.get(0).currency);
            List<BigDecimal> prices = lots.stream().map(lot -> each(lot, Signs.decode(lot.item))).sorted().toList();
            String low = currency.format(prices.get(0));
            String high = currency.format(prices.get(prices.size() - 1));
            lore.add(low.equals(high) ? this.plugin.lang().get(player, "ah-group-price", "%price%", low)
                    : this.plugin.lang().get(player, "ah-group-prices", "%min%", low, "%max%", high));
        }
        lore.add("");
        lore.add(this.plugin.lang().get(player, "ah-group-open"));
        meta.setLore(lore);
        icon.setItemMeta(meta);
        return icon;
    }

    private ItemStack lotIcon(Player player, Lot lot, boolean own) {
        ItemStack item = Signs.decode(lot.item);
        if (item == null) {
            item = new ItemStack(Material.BARRIER);
        }
        Currency currency = this.currency(lot.currency);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        List<String> lore = meta.hasLore() && meta.getLore() != null ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
        lore.add(Text.color("&8&m                    "));
        lore.add(this.plugin.lang().get(player, "ah-lore-seller", "%player%", lot.sellerName));
        if (lot.bid) {
            lore.add(this.plugin.lang().get(player, lot.bidder == null ? "ah-lore-start" : "ah-lore-bid", "%price%", currency.format(lot.price),
                    "%player%", lot.bidderName == null ? "" : lot.bidderName));
        } else {
            lore.add(this.plugin.lang().get(player, "ah-lore-price", "%price%", currency.format(lot.price)));
        }
        if (item.getAmount() > 1) {
            lore.add(this.plugin.lang().get(player, "ah-lore-each", "%price%", currency.format(each(lot, item))));
        }
        String average = this.history.lotLine(player, lot.group, currency, item);
        if (average != null) {
            lore.add(average);
        }
        lore.add(this.plugin.lang().get(player, "ah-lore-left", "%time%", duration(lot.until - System.currentTimeMillis())));
        lore.add("");
        if (own) {
            lore.add(this.plugin.lang().get(player, lot.bid && lot.bidder != null ? "ah-lore-own-bids" : (lot.bid ? "ah-lore-own-bid" : "ah-lore-own")));
        } else if (lot.bid) {
            lore.add(this.plugin.lang().get(player, "ah-lore-click-bid", "%price%", currency.format(this.nextBid(lot, currency))));
            lore.add(this.plugin.lang().get(player, "ah-lore-bid-own"));
        } else {
            lore.add(this.plugin.lang().get(player, "ah-lore-click-buy"));
        }
        if (player.hasPermission("ibeconomy.auction.admin")) {
            lore.add(Text.color("&8#" + lot.id));
        }
        meta.setLore(lore);
        item.setItemMeta(meta);
        return item;
    }

    void browse(Player player) {
        View view = this.view(player);
        String group = this.viewGroup(player);
        List<Lot> list = this.filtered(player, view);
        if (view.item != null && list.isEmpty()) {
            view.item = null; // последний такой предмет купили — обратно в общий список / the last one was bought — back to the whole list
            view.page = view.listPage;
            list = this.filtered(player, view);
        }
        boolean inside = view.item != null;
        // 1.5.2: одинаковые предметы — одной иконкой, по клику все лоты этого предмета / same items as one icon, a click opens all their lots
        List<List<Lot>> cells = new ArrayList<>();
        if (!inside && this.grouped(view)) {
            Map<Material, List<Lot>> byItem = new LinkedHashMap<>();
            for (Lot lot : list) {
                byItem.computeIfAbsent(Signs.decode(lot.item).getType(), type -> new ArrayList<>()).add(lot);
            }
            cells.addAll(byItem.values());
        } else {
            list.forEach(lot -> cells.add(List.of(lot)));
        }
        Map<Material, Integer> counts = new HashMap<>();
        list.forEach(lot -> counts.merge(Signs.decode(lot.item).getType(), 1, Integer::sum));
        int pages = Math.max(1, (cells.size() + INNER.length - 1) / INNER.length);
        view.page = Math.max(0, Math.min(view.page, pages - 1));
        String title = this.plugin.lang().get(player, view.seller == null ? key(view.donate, "ah-title") : "ah-title-player", "%map%",
                this.plugin.groupDisplayName(group, player), "%player%", view.sellerName == null ? "" : view.sellerName,
                "%page%", String.valueOf(view.page + 1), "%pages%", String.valueOf(pages));
        Menu menu = new Menu(6, title);
        int mails = this.mailOf(player.getUniqueId()).size();
        this.frame(menu, mails > 0 ? Material.LIME_STAINED_GLASS_PANE : view.donate ? Material.MAGENTA_STAINED_GLASS_PANE : Material.GRAY_STAINED_GLASS_PANE);
        for (int i = 0; i < INNER.length && view.page * INNER.length + i < cells.size(); i++) {
            List<Lot> cell = cells.get(view.page * INNER.length + i);
            Lot lot = cell.get(0);
            if (cell.size() > 1) {
                menu.set(INNER[i], this.groupIcon(player, cell), click -> {
                    view.item = Signs.decode(lot.item).getType();
                    view.listPage = view.page;
                    view.page = 0;
                    this.browse(click.player());
                });
                continue;
            }
            boolean own = lot.seller.equals(player.getUniqueId());
            // общий список вперемешку: клик по предмету, который продают несколько раз, открывает все его лоты
            // the mixed list: a click on an item listed several times opens all its lots
            Material type = Signs.decode(lot.item).getType();
            int same = inside || view.seller != null ? 1 : counts.getOrDefault(type, 1);
            ItemStack icon = this.lotIcon(player, lot, own);
            ItemMeta look = icon.getItemMeta();
            if (same > 1 && look != null && look.getLore() != null) {
                List<String> lore = new ArrayList<>(look.getLore());
                for (int line = lore.size() - 1; line >= 0; line--) {
                    if (lore.get(line).isEmpty()) {
                        lore.subList(line + 1, lore.size()).clear(); // вместо «нажмите — купить» / instead of "click to buy"
                        break;
                    }
                }
                lore.add(this.plugin.lang().get(player, "ah-group-open") + Text.color(" &7(" + same + ")"));
                look.setLore(lore);
                icon.setItemMeta(look);
            }
            menu.set(INNER[i], icon, click -> {
                if (same > 1) {
                    view.item = type;
                    view.listPage = view.page;
                    view.page = 0;
                    this.browse(click.player());
                } else if (own) {
                    this.myLots(click.player());
                } else if (lot.bid) {
                    this.bid(click.player(), lot.id, click.right() || click.shift());
                } else {
                    this.buy(click.player(), lot.id);
                }
            });
        }
        if (view.page > 0) {
            menu.set(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-prev"), List.of()), click -> {
                view.page = click.shift() ? 0 : view.page - 1;
                this.browse(click.player());
            });
        }
        List<String> catLore = new ArrayList<>();
        for (String category : CATEGORIES) {
            catLore.add((category.equals(view.category) ? "&a▶ " : "&7  ") + this.plugin.lang().raw(this.plugin.lang().languageOf(player), "ah-cat-" + category));
        }
        if (inside) {
            // «Назад» — на ту же страницу общего списка / "Back" — to the same page of the whole list
            menu.set(48, Menu.item(Material.OAK_DOOR, this.plugin.lang().get(player, "ah-back"), List.of(this.plugin.lang().get(player, "ah-group-back"))), click -> {
                view.item = null;
                view.page = view.listPage;
                this.browse(click.player());
            });
        } else if (view.seller == null) {
            boolean on = this.grouped(view);
            menu.set(50, Menu.item(on ? Material.CHEST : Material.PAPER, this.plugin.lang().get(player, on ? "ah-group-on" : "ah-group-off"),
                    List.of(this.plugin.lang().get(player, "ah-group-lore").split("\n"))), click -> {
                view.grouped = !on;
                view.page = 0;
                this.browse(click.player());
            });
        }
        if (!inside) {
            catLore.add(this.plugin.lang().get(player, "click-next-back"));
            menu.set(3, Menu.item(categoryIcon(view.category), this.plugin.lang().get(player, "ah-category"), colorAll(catLore)), click -> {
                int at = CATEGORIES.indexOf(view.category);
                view.category = CATEGORIES.get(Math.floorMod(at + (click.right() ? -1 : 1), CATEGORIES.size()));
                view.page = 0;
                this.browse(click.player());
            });
        }
        List<String> sortLore = new ArrayList<>();
        for (String sort : SORTS) {
            sortLore.add((sort.equals(view.sort) ? "&a▶ " : "&7  ") + this.plugin.lang().raw(this.plugin.lang().languageOf(player), "ah-sort-" + sort));
        }
        sortLore.add(this.plugin.lang().get(player, "click-next-back"));
        menu.set(4, Menu.item(Material.COMPARATOR, this.plugin.lang().get(player, "ah-sort"), colorAll(sortLore)), click -> {
            int at = SORTS.indexOf(view.sort);
            view.sort = SORTS.get(Math.floorMod(at + (click.right() ? -1 : 1), SORTS.size()));
            view.page = 0;
            this.browse(click.player());
        });
        menu.set(5, Menu.item(view.search.isEmpty() ? Material.SPYGLASS : Material.NAME_TAG, this.plugin.lang().get(player, "ah-search"),
                List.of(this.plugin.lang().get(player, "ah-search-lore", "%search%", view.search.isEmpty() ? "-" : view.search).split("\n"))), click -> {
            Player who = click.player();
            if (click.right()) {
                view.search = "";
                view.item = null;
                view.seller = null;
                view.sellerName = null;
                view.page = 0;
                this.browse(who);
                return;
            }
            who.closeInventory();
            this.plugin.extras().chatInput().ask(who, "ah-search-ask", text -> {
                view.search = text.toLowerCase(Locale.ROOT);
                view.item = null;
                view.page = 0;
                this.browse(who);
            });
        });
        long mine = this.activeLots(player.getUniqueId(), view.donate);
        menu.set(47, Menu.head(player.getUniqueId(), this.plugin.lang().get(player, "ah-my"),
                List.of(this.plugin.lang().get(player, "ah-my-lore", "%count%", String.valueOf(mine), "%limit%", String.valueOf(this.limit(player, view.donate))))),
                click -> this.myLots(click.player()));
        menu.set(51, Menu.item(mails > 0 ? Material.CHEST_MINECART : Material.MINECART, this.plugin.lang().get(player, "ah-mailbox"),
                List.of(this.plugin.lang().get(player, "ah-mailbox-lore", "%count%", String.valueOf(mails)))), click -> this.mailbox(click.player()));
        menu.set(49, Menu.item(Material.PAPER, this.plugin.lang().get(player, "ah-page", "%page%", String.valueOf(view.page + 1), "%pages%", String.valueOf(pages)),
                List.of(this.plugin.lang().get(player, "ah-page-lore", "%count%", String.valueOf(list.size())).split("\n"))), click -> this.browse(click.player()));
        menu.set(8, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.set(0, Menu.item(Material.KNOWLEDGE_BOOK, this.plugin.lang().get(player, "ah-help-title"),
                List.of(this.plugin.lang().get(player, key(view.donate, "ah-help-lore"), "%command%", this.donation().commandName("dmarket"),
                        "%tax%", trim(this.tax(player, view.donate)), "%limit%", String.valueOf(this.limit(player, view.donate))).split("\n"))),
                click -> {
                });
        // 1.5.0: заявки, биржа, история цен / buy orders, the market, price history
        if (!view.donate && this.plugin.extras().orders().enabled()) {
            menu.set(1, Menu.item(Material.LECTERN, this.plugin.lang().get(player, "ah-orders"),
                    List.of(this.plugin.lang().get(player, "ah-orders-lore").split("\n"))), click -> this.plugin.extras().orders().openMap(click.player(), this.viewGroup(click.player())));
        }
        if (!view.donate && this.plugin.extras().market().enabled()) {
            menu.set(2, Menu.item(Material.DIAMOND, this.plugin.lang().get(player, "ah-market"),
                    List.of(this.plugin.lang().get(player, "ah-market-lore").split("\n"))), click -> this.plugin.extras().market().openMap(click.player(), this.viewGroup(click.player())));
        }
        // 1.5.2: из аукциона в донатный маркет и обратно / from the auction to the donation market and back
        if ((view.donate ? this.enabled : this.donation().open()) && this.mapAllowed(group, !view.donate)) { // 1.5.4: выключен на карте — нет и кнопки / off on the map — no button
            menu.set(7, Menu.item(view.donate ? Material.ANVIL : Material.AMETHYST_CLUSTER, this.plugin.lang().get(player, view.donate ? "dm-to-auction" : "dm-button"),
                    List.of(this.plugin.lang().get(player, view.donate ? "dm-to-auction-lore" : "dm-button-lore").split("\n"))),
                    click -> this.openMap(click.player(), group, !view.donate));
        }
        if (!view.donate && this.history.enabled()) {
            menu.set(6, Menu.item(Material.CLOCK, this.plugin.lang().get(player, "ah-hist-button"),
                    List.of(this.plugin.lang().get(player, "ah-hist-button-lore").split("\n"))), click -> this.history.open(click.player(), group, "", 0));
        }
        if (view.page < pages - 1) {
            menu.set(53, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-next"), List.of()), click -> {
                view.page = click.shift() ? Integer.MAX_VALUE : view.page + 1;
                this.browse(click.player());
            });
        }
        menu.open(player);
    }

    /** Внутренние слоты меню 6×9 в рамке: 4 ряда по 7. / The inner slots of a framed 6×9 menu: 4 rows of 7. */
    static final int[] INNER = innerSlots();

    private static int[] innerSlots() {
        int[] out = new int[28];
        int n = 0;
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= 7; col++) {
                out[n++] = row * 9 + col;
            }
        }
        return out;
    }

    /** Рамка из стекла по краю меню (кнопки ставятся поверх). / A glass frame around the menu (buttons go on top). */
    void frame(Menu menu, Material glass) {
        menu.framed();
        ItemStack pane = Menu.item(glass, " ", List.of());
        for (int slot = 0; slot < 54; slot++) {
            int row = slot / 9;
            int col = slot % 9;
            if (row == 0 || row == 5 || col == 0 || col == 8) {
                menu.set(slot, pane, click -> {
                });
            }
        }
    }

    static Material categoryIcon(String category) {
        return switch (category) {
            case "blocks" -> Material.GRASS_BLOCK;
            case "tools" -> Material.IRON_PICKAXE;
            case "weapons" -> Material.IRON_SWORD;
            case "armor" -> Material.IRON_CHESTPLATE;
            case "food" -> Material.BREAD;
            case "potions" -> Material.POTION;
            case "enchanted" -> Material.ENCHANTED_BOOK;
            case "misc" -> Material.BUNDLE;
            default -> Material.HOPPER;
        };
    }

    private static List<String> colorAll(List<String> lines) {
        List<String> out = new ArrayList<>();
        for (String line : lines) {
            out.add(Text.color(line));
        }
        return out;
    }

    static String trim(double value) {
        return value == Math.floor(value) ? String.valueOf((long) value) : String.valueOf(value);
    }

    void myLots(Player player) {
        boolean donate = this.view(player).donate;
        Menu menu = new Menu(6, this.plugin.lang().get(player, "ah-my-title"));
        this.frame(menu, Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        List<Lot> own = this.lots.values().stream().filter(lot -> lot.seller.equals(player.getUniqueId()) && this.donate(lot) == donate)
                .sorted(Comparator.comparingLong((Lot lot) -> lot.created).reversed()).toList();
        for (int i = 0; i < INNER.length && i < own.size(); i++) {
            Lot lot = own.get(i);
            ItemStack icon = this.lotIcon(player, lot, true);
            if (!lot.group.equalsIgnoreCase(this.plugin.service().groupOf(player.getUniqueId()))) {
                ItemMeta meta = icon.getItemMeta();
                if (meta != null) {
                    List<String> lore = meta.getLore() == null ? new ArrayList<>() : new ArrayList<>(meta.getLore());
                    lore.add(this.plugin.lang().get(player, "ah-lore-other-map", "%map%", this.plugin.groupDisplayName(lot.group, player)));
                    meta.setLore(lore);
                    icon.setItemMeta(meta);
                }
            }
            menu.set(INNER[i], icon, click -> {
                if (click.shift() && !lot.bid) {
                    this.reprice(click.player(), lot.id);
                } else {
                    this.cancel(click.player(), lot.id);
                }
            });
        }
        menu.set(0, Menu.item(Material.KNOWLEDGE_BOOK, this.plugin.lang().get(player, "ah-my-help"),
                List.of(this.plugin.lang().get(player, "ah-my-help-lore").split("\n"))), click -> {
                });
        menu.set(4, Menu.head(player.getUniqueId(), this.plugin.lang().get(player, "ah-my"),
                List.of(this.plugin.lang().get(player, "ah-my-lore", "%count%", String.valueOf(own.size()), "%limit%", String.valueOf(this.limit(player, donate))))),
                click -> {
                });
        menu.set(8, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.set(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-back"), List.of()), click -> this.browse(click.player()));
        menu.set(49, new Look(this.plugin, player).gap().text("sl-lore").click("look-open").on(Material.WRITABLE_BOOK, this.plugin.lang().get(player, "sl-name")),
                click -> this.sales.open(click.player(), this::myLots));
        menu.set(51, Menu.item(Material.CHEST_MINECART, this.plugin.lang().get(player, "ah-mailbox"),
                List.of(this.plugin.lang().get(player, "ah-mailbox-lore", "%count%", String.valueOf(this.mailOf(player.getUniqueId()).size())))),
                click -> this.mailbox(click.player()));
        menu.open(player);
    }

    // ------------------------------------------------------------------ buying and bidding

    void buy(Player player, long id) {
        Lot lot = this.lots.get(String.valueOf(id));
        if (lot == null) {
            this.send(player, "ah-gone");
            this.browse(player);
            return;
        }
        Currency currency = this.currency(lot.currency);
        ItemStack item = Signs.decode(lot.item);
        String description = this.plugin.lang().get(player, "ah-confirm-buy", "%item%", item == null ? "?" : itemName(item),
                "%amount%", item == null ? "1" : String.valueOf(item.getAmount()), "%price%", currency.format(lot.price), "%player%", lot.sellerName);
        player.closeInventory();
        ConfirmMenu.open(this.plugin, player, description, () -> this.plugin.tasks().async(() -> this.doBuy(player, id)));
    }

    private void doBuy(Player player, long id) {
        if (this.network() != null) {
            this.lots.refresh(String.valueOf(id)); // самая свежая цена / the freshest price
        }
        Lot seen = this.lots.get(String.valueOf(id));
        if (seen == null || seen.bid) {
            this.send(player, "ah-gone");
            return;
        }
        if (seen.seller.equals(player.getUniqueId())) {
            this.send(player, "ah-own");
            return;
        }
        if (!this.canTrade(player, seen.group)) {
            this.send(player, "ah-wrong-map", "%map%", this.plugin.groupDisplayName(seen.group, player));
            return;
        }
        BigDecimal price = seen.price;
        Currency currency = this.currency(seen.currency);
        String group = currency.storageGroup(seen.group);
        if (!this.accounts().withdraw(player.getUniqueId(), currency, group, price, TxType.AUCTION_BUY, player.getName(), seen.seller, "auction #" + id).success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group)));
            return;
        }
        // лот достаётся ровно одному покупателю во всей сети и только по оплаченной цене / exactly one buyer in the whole network gets the lot, at the paid price
        Lot lot = this.lots.take(String.valueOf(id), current -> !current.bid && current.price.compareTo(price) == 0);
        if (lot == null) {
            this.accounts().deposit(player.getUniqueId(), currency, group, price, TxType.AUCTION_REFUND, "auction", null, "auction #" + id + " is gone");
            this.send(player, "ah-gone");
            return;
        }
        ItemStack item = Signs.decode(lot.item);
        this.paySeller(lot, currency, lot.price, player.getName(), item);
        this.sales.add(player.getUniqueId(), false, item, lot.price, currency, lot.sellerName, lot.group);
        this.giveBack(player, lot.group, item, "ah-reason-bought");
        this.send(player, "ah-bought", "%item%", item == null ? "?" : itemName(item), "%amount%", item == null ? "1" : String.valueOf(item.getAmount()),
                "%price%", currency.format(lot.price));
        this.plugin.audit(player.getName() + " bought auction #" + lot.id + " for " + lot.price.toPlainString() + " " + currency.id());
        this.progress(player.getUniqueId(), "auction-buy", 1);
    }

    /** Продавцу — цена минус налог (налог в казну), записка если не в сети. / Pay the seller the price minus tax. */
    private void paySeller(Lot lot, Currency currency, BigDecimal amount, String buyer, ItemStack item) {
        String group = currency.storageGroup(lot.group);
        BigDecimal tax = currency.scale(percent(amount, BigDecimal.valueOf(this.taxOf(lot))));
        BigDecimal net = amount.subtract(tax);
        this.accounts().deposit(lot.seller, currency, group, net, TxType.AUCTION_SELL, buyer, null, "auction #" + lot.id);
        this.treasury().collect("auction", currency, group, tax, "auction tax #" + lot.id);
        String name = item == null ? "?" : itemName(item);
        Player seller = Bukkit.getPlayer(lot.seller);
        if (seller != null) {
            this.send(seller, "ah-sold", "%item%", name, "%amount%", item == null ? "1" : String.valueOf(item.getAmount()), "%player%", buyer,
                    "%price%", currency.format(net), "%tax%", currency.format(tax));
        } else {
            this.addMail(lot.seller, lot.group, null, buyer, "sold:" + name + ":" + currency.format(net));
            // продавец может быть на другом сервере сети / the seller may be on another server of the network
            this.tell(lot.seller, "ah-sold", "%item%", name, "%amount%", item == null ? "1" : String.valueOf(item.getAmount()), "%player%", buyer,
                    "%price%", currency.format(net), "%tax%", currency.format(tax));
        }
        this.history.add(lot.group, currency.id(), item, amount);
        this.sales.add(lot.seller, true, item, net, currency, buyer, lot.group);
        this.progress(lot.seller, "auction-sell", 1);
        String statGroup = lot.group;
        this.plugin.tasks().async(() -> PlayerStats.add(this.plugin, this.donate(lot) ? "dmarket" : "auction", lot.seller, statGroup)); // топ продавцов карты / the map's seller top
    }

    void bid(Player player, long id, boolean custom) {
        Lot lot = this.lots.get(String.valueOf(id));
        if (lot == null) {
            this.send(player, "ah-gone");
            this.browse(player);
            return;
        }
        Currency currency = this.currency(lot.currency);
        BigDecimal next = this.nextBid(lot, currency);
        if (custom) {
            player.closeInventory();
            this.plugin.extras().chatInput().ask(player, "ah-bid-ask", text -> {
                BigDecimal amount = Money.parse(text);
                if (amount == null || amount.compareTo(next) < 0) {
                    this.send(player, "ah-bid-low", "%price%", currency.format(next));
                    return;
                }
                BigDecimal scaled = currency.scale(amount);
                this.plugin.tasks().async(() -> this.doBid(player, id, scaled));
            }, "%price%", currency.format(next));
            return;
        }
        ItemStack item = Signs.decode(lot.item);
        String description = this.plugin.lang().get(player, "ah-confirm-bid", "%item%", item == null ? "?" : itemName(item), "%price%", currency.format(next));
        player.closeInventory();
        ConfirmMenu.open(this.plugin, player, description, () -> this.plugin.tasks().async(() -> this.doBid(player, id, next)));
    }

    private void doBid(Player player, long id, BigDecimal amount) {
        if (this.network() != null) {
            this.lots.refresh(String.valueOf(id));
        }
        Lot lot = this.lots.get(String.valueOf(id));
        if (lot == null || !lot.bid) {
            this.send(player, "ah-gone");
            return;
        }
        if (lot.seller.equals(player.getUniqueId())) {
            this.send(player, "ah-own");
            return;
        }
        if (player.getUniqueId().equals(lot.bidder)) {
            this.send(player, "ah-bid-already");
            return;
        }
        if (!this.canTrade(player, lot.group)) {
            this.send(player, "ah-wrong-map", "%map%", this.plugin.groupDisplayName(lot.group, player));
            return;
        }
        Currency currency = this.currency(lot.currency);
        String group = currency.storageGroup(lot.group);
        if (amount.compareTo(this.nextBid(lot, currency)) < 0) {
            this.send(player, "ah-bid-low", "%price%", currency.format(this.nextBid(lot, currency)));
            return;
        }
        // деньги ставки держатся у плагина до конца торгов / the bid money is held until the auction ends
        if (!this.accounts().withdraw(player.getUniqueId(), currency, group, amount, TxType.AUCTION_BID, player.getName(), lot.seller, "auction bid #" + lot.id).success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group)));
            return;
        }
        UUID[] outbid = new UUID[1];
        BigDecimal[] outbidAmount = new BigDecimal[1];
        long extend = (long) (this.config.getDouble("anti-snipe-seconds", 60) * 1000);
        Lot changed = this.lots.change(String.valueOf(id), current -> {
            if (!current.bid || current.until <= System.currentTimeMillis() || player.getUniqueId().equals(current.bidder)
                    || amount.compareTo(this.nextBid(current, currency)) < 0) {
                return false;
            }
            outbid[0] = current.bidder;
            outbidAmount[0] = current.price;
            current.bidder = player.getUniqueId();
            current.bidderName = player.getName();
            current.price = amount;
            if (extend > 0 && current.until - System.currentTimeMillis() < extend) {
                current.until = System.currentTimeMillis() + extend; // ставка в последнюю минуту продлевает торги / a last-minute bid extends
            }
            return true;
        });
        if (changed == null) {
            // пока платили — лот ушёл или ставку перебили / the lot is gone or outbid meanwhile
            this.accounts().deposit(player.getUniqueId(), currency, group, amount, TxType.AUCTION_REFUND, "auction", null, "auction bid back #" + id);
            Lot now = this.lots.get(String.valueOf(id));
            this.send(player, now == null ? "ah-gone" : "ah-bid-low", "%price%", now == null ? "" : currency.format(this.nextBid(now, currency)));
            return;
        }
        UUID previous = outbid[0];
        BigDecimal previousAmount = outbidAmount[0];
        if (previous != null) {
            this.accounts().deposit(previous, currency, group, previousAmount, TxType.AUCTION_REFUND, "auction", null, "outbid #" + id);
            this.tell(previous, "ah-outbid", "%player%", player.getName(), "%price%", currency.format(amount));
        }
        this.tell(lot.seller, "ah-new-bid", "%player%", player.getName(), "%price%", currency.format(amount));
        this.send(player, "ah-bid-done", "%price%", currency.format(amount));
    }

    // ------------------------------------------------------------------ own lots

    void cancel(Player player, long id) {
        Lot seen = this.lots.get(String.valueOf(id));
        if (seen == null || !seen.seller.equals(player.getUniqueId())) {
            this.send(player, "ah-gone");
            return;
        }
        if (seen.bid && seen.bidder != null) {
            this.send(player, "ah-has-bids");
            return;
        }
        this.plugin.tasks().async(() -> {
            Lot lot = this.lots.take(String.valueOf(id), current -> current.seller.equals(player.getUniqueId()) && current.bidder == null);
            if (lot == null) {
                this.send(player, this.lots.get(String.valueOf(id)) == null ? "ah-gone" : "ah-has-bids");
                return;
            }
            ItemStack item = Signs.decode(lot.item);
            this.giveBack(player, lot.group, item, "ah-reason-removed");
            this.send(player, "ah-removed", "%item%", item == null ? "?" : itemName(item));
            this.plugin.tasks().player(player, () -> this.myLots(player));
        });
    }

    void reprice(Player player, long id) {
        Lot lot = this.lots.get(String.valueOf(id));
        if (lot == null) {
            return;
        }
        Currency currency = this.currency(lot.currency);
        player.closeInventory();
        this.plugin.extras().chatInput().ask(player, "ah-reprice-ask", text -> {
            BigDecimal price = Money.parse(text);
            if (price == null || price.signum() <= 0) {
                this.send(player, "invalid-amount", "%input%", text);
                return;
            }
            BigDecimal scaled = currency.scale(price);
            BigDecimal fee = currency.scale(percent(scaled, BigDecimal.valueOf(this.conf(this.donate(lot)).getDouble("listing-fee-percent", 0))));
            String group = currency.storageGroup(lot.group);
            this.plugin.tasks().async(() -> {
                if (fee.signum() > 0) {
                    if (!this.accounts().withdraw(player.getUniqueId(), currency, group, fee, TxType.AUCTION_FEE, player.getName(), null, "auction fee").success()) {
                        this.send(player, "ah-no-fee", "%fee%", currency.format(fee));
                        return;
                    }
                }
                if (this.lots.change(String.valueOf(id), current -> {
                    if (current.bid) {
                        return false;
                    }
                    current.price = scaled;
                    return true;
                }) == null) {
                    if (fee.signum() > 0) { // лот успели купить: сбор возвращается / the lot has been bought meanwhile: the fee comes back
                        this.accounts().deposit(player.getUniqueId(), currency, group, fee, TxType.AUCTION_REFUND, "auction", null, "auction fee back");
                    }
                    this.send(player, "ah-gone");
                    return;
                }
                this.treasury().collect("auction", currency, group, fee, "reprice fee");
                this.send(player, "ah-repriced", "%price%", currency.format(scaled));
            });
        }, "%price%", currency.format(lot.price));
    }

    // ------------------------------------------------------------------ mailbox

    List<Mail> mailOf(UUID uuid) {
        Map<String, Mail> own = this.mail.get(uuid);
        return own == null ? List.of() : new ArrayList<>(own.values());
    }

    void addMail(UUID owner, String group, String item, String from, String reason) {
        Mail entry = new Mail();
        if (this.network() != null) {
            entry.id = letterId();
        } else {
            entry.id = this.newNumber();
        }
        entry.group = group;
        entry.item = item;
        entry.from = from;
        entry.reason = reason;
        entry.time = System.currentTimeMillis();
        this.letters.keep(owner + ":" + entry.id, entry); // база сети недоступна — письмо не пропадёт / not lost when the database is down
    }

    /** 1.5.8: много вещей сразу — одна запись файла вместо десятков. / Many items at once: the file is written once, not dozens of times. */
    void addMails(UUID owner, String group, List<String> items, String from, String reason) {
        if (this.network() != null) {
            items.forEach(item -> this.addMail(owner, group, item, from, reason));
            return;
        }
        for (String item : items) {
            Mail entry = new Mail();
            entry.id = this.newNumber();
            entry.group = group;
            entry.item = item;
            entry.from = from;
            entry.reason = reason;
            entry.time = System.currentTimeMillis();
            this.letters.fill(owner + ":" + entry.id, entry);
        }
        this.save();
    }

    /**
     * Отдать предмет игроку на карте group: в инвентарь, если он на этой карте и есть место, иначе — в почтовый ящик.
     * Give an item to a player on map group: into the inventory if they are on that map and have room, else to the mailbox.
     */
    void giveBack(Player player, String group, ItemStack item, String reason) {
        if (item == null) {
            return;
        }
        UUID uuid = player.getUniqueId();
        if (!player.isOnline() || !group.equalsIgnoreCase(this.plugin.service().groupOf(uuid))) {
            this.addMail(uuid, group, Signs.encode(item), "auction", reason);
            this.tell(uuid, "ah-in-mail", "%map%", this.plugin.groupDisplayName(group, player));
            return;
        }
        this.plugin.tasks().player(player, () -> {
            if (!player.isOnline() || !group.equalsIgnoreCase(this.plugin.service().groupOf(player))) {
                // успел уйти на другую карту — вещь ждёт на своей / already left for another map — the item waits on its own
                this.addMail(uuid, group, Signs.encode(item), "auction", reason);
                this.tell(uuid, "ah-in-mail", "%map%", this.plugin.groupDisplayName(group, player));
                return;
            }
            this.plugin.extras().dupeWatch().explain(uuid, item);
            Map<Integer, ItemStack> left = player.getInventory().addItem(item.clone());
            if (!left.isEmpty()) {
                for (ItemStack rest : left.values()) {
                    this.addMail(uuid, group, Signs.encode(rest), "auction", reason);
                }
                this.send(player, "ah-to-mail", "%map%", this.plugin.groupDisplayName(group, player));
            }
        });
    }

    void mailbox(Player player) {
        String here = this.plugin.service().groupOf(player.getUniqueId());
        Menu menu = new Menu(6, this.plugin.lang().get(player, "ah-mail-title", "%map%", this.plugin.groupDisplayName(here, player)));
        this.frame(menu, Material.ORANGE_STAINED_GLASS_PANE);
        List<Mail> list = new ArrayList<>(this.mailOf(player.getUniqueId()));
        list.sort(Comparator.comparingLong((Mail m) -> m.time).reversed());
        View view = this.view(player);
        int pages = Math.max(1, (list.size() + INNER.length - 1) / INNER.length);
        view.mailPage = Math.max(0, Math.min(view.mailPage, pages - 1));
        int offset = view.mailPage * INNER.length;
        for (int i = 0; i < INNER.length && offset + i < list.size(); i++) {
            Mail entry = list.get(offset + i);
            ItemStack icon = entry.item == null ? new ItemStack(Material.PAPER) : Signs.decode(entry.item);
            if (icon == null) {
                icon = new ItemStack(Material.BARRIER);
            }
            ItemMeta meta = icon.getItemMeta();
            if (meta != null) {
                List<String> lore = meta.hasLore() && meta.getLore() != null ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
                lore.add(Text.color("&8&m                    "));
                lore.add(this.mailReason(player, entry));
                lore.add(this.plugin.lang().get(player, "ah-mail-from", "%player%", entry.from, "%time%", duration(System.currentTimeMillis() - entry.time)));
                boolean here2 = entry.group.equalsIgnoreCase(here);
                if (entry.item == null) {
                    lore.add(this.plugin.lang().get(player, "ah-mail-dismiss"));
                    meta.setDisplayName(this.plugin.lang().get(player, "ah-mail-note"));
                } else {
                    lore.add(this.plugin.lang().get(player, here2 ? "ah-mail-take" : "ah-mail-other-map", "%map%", this.plugin.groupDisplayName(entry.group, player)));
                }
                meta.setLore(lore);
                icon.setItemMeta(meta);
            }
            menu.set(INNER[i], icon, click -> this.claim(click.player(), entry.id));
        }
        if (view.mailPage > 0) {
            menu.set(48, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-prev"), List.of()), click -> {
                view.mailPage--;
                this.mailbox(click.player());
            });
        }
        if (view.mailPage < pages - 1) {
            menu.set(50, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-next"), List.of()), click -> {
                view.mailPage++;
                this.mailbox(click.player());
            });
        }
        menu.set(49, Menu.item(Material.PAPER, this.plugin.lang().get(player, "ah-page", "%page%", String.valueOf(view.mailPage + 1), "%pages%", String.valueOf(pages)),
                List.of(this.plugin.lang().get(player, "ah-mailbox-lore", "%count%", String.valueOf(list.size())))), click -> this.mailbox(click.player()));
        menu.set(8, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.set(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-back"), List.of()), click -> {
            if ((this.view(click.player()).donate ? this.donation().open() : this.enabled) && this.mapAllowed(this.viewGroup(click.player()), this.view(click.player()).donate)) {
                this.browse(click.player());
            } else {
                click.player().closeInventory();
            }
        });
        menu.set(53, Menu.item(Material.HOPPER, this.plugin.lang().get(player, "ah-mail-all"), List.of()), click -> this.claimAll(click.player()));
        menu.open(player);
    }

    private String mailReason(Player player, Mail entry) {
        if (entry.reason.startsWith("sold:")) {
            String[] parts = entry.reason.split(":", 3);
            return this.plugin.lang().get(player, "ah-reason-sold", "%item%", parts.length > 1 ? parts[1] : "", "%price%", parts.length > 2 ? parts[2] : "");
        }
        if (entry.reason.startsWith("parcel:")) {
            return this.plugin.lang().get(player, "ah-reason-parcel", "%text%", entry.reason.substring(7));
        }
        return this.plugin.lang().get(player, entry.reason.startsWith("ah-") ? entry.reason : "ah-reason-returned");
    }

    /** Вещи из письма — в инвентарь; что не влезло — обратно в почту. / A letter's items into the inventory; what doesn't fit goes back. */
    private void unpack(Player player, Mail entry) {
        ItemStack item = Signs.decode(entry.item);
        if (item == null) {
            return;
        }
        UUID uuid = player.getUniqueId();
        this.plugin.extras().dupeWatch().explain(uuid, item);
        for (ItemStack rest : player.getInventory().addItem(item).values()) {
            this.addMail(uuid, entry.group, Signs.encode(rest), entry.from, entry.reason);
        }
    }

    /**
     * Забрать письмо: в сети его убирает из базы ровно один сервер, и только потом вещь попадает к игроку.
     * Take a letter: in a network exactly one server removes it from the database, and only then the player gets the item.
     */
    private void receive(Player player, List<Mail> wanted, java.util.function.BiConsumer<Player, Mail> give, Runnable after) {
        UUID uuid = player.getUniqueId();
        if (this.network() == null) {
            for (Mail entry : wanted) {
                if (this.fits(player, entry) && this.letters.take(uuid + ":" + entry.id) != null) {
                    give.accept(player, entry);
                }
            }
            after.run();
            return;
        }
        this.plugin.tasks().async(() -> {
            List<Mail> taken = new ArrayList<>();
            for (Mail entry : wanted) {
                Mail mine = this.letters.take(uuid + ":" + entry.id);
                if (mine != null) {
                    taken.add(mine);
                }
            }
            java.util.concurrent.atomic.AtomicBoolean done = new java.util.concurrent.atomic.AtomicBoolean();
            this.plugin.tasks().player(player, () -> {
                if (!done.compareAndSet(false, true)) {
                    return;
                }
                for (Mail entry : taken) {
                    if (player.isOnline() && this.fits(player, entry)) {
                        give.accept(player, entry);
                    } else if (entry.item != null) {
                        this.letters.keep(uuid + ":" + entry.id, entry); // вышел или нет места — письмо возвращается / left or no room — the letter returns
                    }
                }
                after.run();
            });
            // поток игрока мог не дождаться его (Folia): письма возвращаются / the player's thread may never run (Folia): the letters return
            this.plugin.tasks().globalLater(() -> this.plugin.tasks().async(() -> {
                if (done.compareAndSet(false, true)) {
                    taken.stream().filter(entry -> entry.item != null).forEach(entry -> this.letters.keep(uuid + ":" + entry.id, entry));
                }
            }), 100L);
            if (!player.isOnline() && done.compareAndSet(false, true)) {
                taken.stream().filter(entry -> entry.item != null).forEach(entry -> this.letters.keep(uuid + ":" + entry.id, entry));
            }
        });
    }

    /** Письмо можно забрать здесь и сейчас. / The letter can be taken here and now. */
    private boolean fits(Player player, Mail entry) {
        return entry.item == null || entry.group.equalsIgnoreCase(this.plugin.service().groupOf(player.getUniqueId())) && player.getInventory().firstEmpty() >= 0;
    }

    void claim(Player player, long id) {
        UUID uuid = player.getUniqueId();
        Mail entry = this.letters.get(uuid + ":" + id);
        if (entry == null) {
            this.mailbox(player);
            return;
        }
        if (entry.item != null && !entry.group.equalsIgnoreCase(this.plugin.service().groupOf(uuid))) {
            this.send(player, "ah-mail-other-map-msg", "%map%", this.plugin.groupDisplayName(entry.group, player));
            return;
        }
        if (entry.item != null && player.getInventory().firstEmpty() < 0) {
            this.send(player, "ah-mail-full");
            return;
        }
        this.receive(player, List.of(entry), (to, mine) -> {
            if (mine.item != null) {
                this.unpack(to, mine);
            }
        }, () -> this.mailbox(player));
    }

    /** Сколько писем с вещами точно поместится. / How many letters with items surely fit. */
    private List<Mail> room(Player player, java.util.function.Predicate<Mail> wanted) {
        int free = 0;
        for (ItemStack stack : player.getInventory().getStorageContents()) {
            if (stack == null || stack.getType() == Material.AIR) {
                free++;
            }
        }
        List<Mail> out = new ArrayList<>();
        for (Mail entry : this.mailOf(player.getUniqueId())) {
            if (wanted.test(entry) && (entry.item == null || free-- > 0)) {
                out.add(entry);
            }
        }
        return out;
    }

    void claimAll(Player player) {
        String here = this.plugin.service().groupOf(player.getUniqueId());
        this.receive(player, this.room(player, entry -> entry.item == null || entry.group.equalsIgnoreCase(here)), (to, mine) -> {
            if (mine.item != null) {
                this.unpack(to, mine);
            }
        }, () -> this.mailbox(player));
    }

    /** 1.5.1: призы сервера этой карты — сразу в инвентарь, без /mail. / Server prizes of this map — right into the inventory, no /mail. */
    void claimPrizes(Player player, String here) {
        java.util.function.Predicate<Mail> prize = entry -> entry.item != null && Prize.REASON.equals(entry.reason) && entry.group.equalsIgnoreCase(here);
        long all = this.mailOf(player.getUniqueId()).stream().filter(prize).count();
        if (all == 0) {
            return;
        }
        List<Mail> list = this.room(player, prize);
        if (list.size() < all) {
            this.send(player, "ah-to-mail", "%map%", this.plugin.groupDisplayName(here, player));
        }
        this.receive(player, list, (to, mine) -> {
            ItemStack item = Signs.decode(mine.item);
            if (item != null) {
                this.unpack(to, mine);
                this.send(to, "prize-item", "%item%", itemName(item) + (item.getAmount() > 1 ? " x" + item.getAmount() : ""));
            }
        }, () -> {
        });
    }

    void mailCommand(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        if (args.length == 0) {
            this.mailbox(player);
            return;
        }
        if (!args[0].equalsIgnoreCase("send") || args.length < 2) {
            this.send(player, "ah-mail-usage", "%label%", label);
            return;
        }
        if (!this.config.getBoolean("parcels", true)) {
            this.send(player, "feature-disabled");
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        var target = this.plugin.service().find(args[1]);
        if (target == null || target.uuid().equals(player.getUniqueId())) {
            this.send(player, "player-not-found", "%player%", args[1]);
            return;
        }
        ItemStack hand = player.getInventory().getItemInMainHand();
        if (hand == null || hand.getType() == Material.AIR) {
            this.send(player, "ah-empty-hand");
            return;
        }
        if (this.blacklisted(hand)) {
            this.send(player, "ah-blacklisted");
            return;
        }
        ItemStack parcel = hand.clone();
        player.getInventory().setItemInMainHand(null);
        String group = this.plugin.service().groupOf(player.getUniqueId());
        String note = args.length > 2 ? String.join(" ", java.util.Arrays.asList(args).subList(2, args.length)) : "";
        this.addMail(target.uuid(), group, Signs.encode(parcel), player.getName(), "parcel:" + Text.strip(note));
        this.send(player, "ah-parcel-sent", "%player%", target.name(), "%item%", itemName(parcel),
                "%map%", this.plugin.groupDisplayName(group, player));
        this.tell(target.uuid(), "ah-parcel-got", "%player%", player.getName(), "%map%", this.plugin.groupDisplayName(group, player));
        this.plugin.audit(player.getName() + " sent a parcel " + parcel.getType() + "x" + parcel.getAmount() + " to " + target.name() + " on " + group);
    }

    /** 1.5.1: перед вайпом: ставки карты возвращаются, лоты остаются. / Before a wipe: the map's bids are returned, the lots stay. */
    void releaseBids(Currency currency, String storageGroup) {
        List<Object[]> back = new ArrayList<>();
        for (String id : this.lots.ids()) {
            Object[][] bid = new Object[1][];
            Lot freed = this.lots.change(id, lot -> {
                if (!lot.bid || lot.bidder == null || this.currency(lot.currency) != currency || !currency.storageGroup(lot.group).equalsIgnoreCase(storageGroup)) {
                    return false;
                }
                bid[0] = new Object[] {lot.bidder, lot.price, lot.id};
                lot.bidder = null;
                lot.bidderName = "";
                return true;
            });
            if (freed != null) {
                back.add(bid[0]);
            }
        }
        back.forEach(b -> this.accounts().deposit((UUID) b[0], currency, storageGroup, (BigDecimal) b[1], TxType.AUCTION_REFUND, "wipe", null, "auction #" + b[2]));
    }

    // ------------------------------------------------------------------ time

    @Override
    public void minute() {
        if (!this.enabled && !this.donation().enabled()) {
            return;
        }
        long now = System.currentTimeMillis();
        List<Lot> done = new ArrayList<>();
        for (Lot lot : this.lots.values()) {
            if (lot.until <= now) {
                // в сети закончившийся лот забирает ровно один сервер / in a network exactly one server takes a finished lot
                Lot ended = this.lots.take(String.valueOf(lot.id), current -> current.until <= now);
                if (ended != null) {
                    done.add(ended);
                }
            }
        }
        for (Lot lot : done) {
            Currency currency = this.currency(lot.currency);
            ItemStack item = Signs.decode(lot.item);
            if (lot.bid && lot.bidder != null) {
                // торги закончились: предмет — победителю, деньги (уже снятые) — продавцу / ended: item to the winner, money to the seller
                this.paySeller(lot, currency, lot.price, lot.bidderName, item);
                this.sales.add(lot.bidder, false, item, lot.price, currency, lot.sellerName, lot.group);
                this.addMail(lot.bidder, lot.group, Signs.encode(item), lot.sellerName, "ah-reason-won");
                this.tell(lot.bidder, "ah-won", "%item%", item == null ? "?" : itemName(item), "%price%", currency.format(lot.price),
                        "%map%", this.plugin.groupDisplayName(lot.group));
                this.progress(lot.bidder, "auction-buy", 1);
            } else if (item != null) {
                this.addMail(lot.seller, lot.group, Signs.encode(item), "auction", "ah-reason-expired");
                this.tell(lot.seller, "ah-expired", "%item%", itemName(item));
            }
        }
    }

    @Override
    public void join(Player player) {
        long notes = this.mailOf(player.getUniqueId()).stream().filter(m -> m.item == null).count();
        int items = (int) this.mailOf(player.getUniqueId()).stream().filter(m -> m.item != null).count();
        if (notes + items > 0) {
            this.plugin.tasks().playerLater(player, () -> this.send(player, "ah-join", "%count%", String.valueOf(notes + items)), 60L);
        }
    }

    /** Прогресс заданий (если задания включены). / Quest progress (when quests are on). */
    private void progress(UUID uuid, String type, long amount) {
        if (this.network() != null && this.network().elsewhere(uuid)) {
            this.network().action("progress", uuid, type, amount); // считает сервер, где игрок сейчас / counted by the server the player is on
            return;
        }
        if (this.plugin.extras() != null && this.plugin.extras().quests() != null) {
            this.plugin.extras().quests().progress(uuid, type, null, amount);
        }
    }

    // ------------------------------------------------------------------ admin

    void admin(CommandSender sender, String label, String[] args) {
        if (!sender.hasPermission("ibeconomy.auction.admin")) {
            this.send(sender, "no-permission");
            return;
        }
        String what = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "";
        switch (what) {
            case "remove" -> {
                long id = args.length > 2 ? number(args[2], -1) : -1;
                Lot lot = this.lots.take(String.valueOf(id));
                if (lot == null) {
                    this.send(sender, "ah-gone");
                    return;
                }
                Currency currency = this.currency(lot.currency);
                if (lot.bidder != null) {
                    this.plugin.tasks().async(() -> this.accounts().deposit(lot.bidder, currency, currency.storageGroup(lot.group), lot.price,
                            TxType.AUCTION_REFUND, "auction", null, "removed by admin #" + id));
                }
                this.addMail(lot.seller, lot.group, lot.item, "admin", "ah-reason-admin");
                this.send(sender, "ah-admin-removed", "%id%", String.valueOf(id));
            }
            case "list" -> {
                var target = args.length > 2 ? this.plugin.service().named(args[2]) : null;
                int shown = 0;
                for (Lot lot : this.lots.values()) {
                    if (target != null && !lot.seller.equals(target.uuid())) {
                        continue;
                    }
                    ItemStack item = Signs.decode(lot.item);
                    this.raw(sender, "ah-admin-line", "%id%", String.valueOf(lot.id), "%player%", lot.sellerName, "%item%", item == null ? "?" : itemName(item),
                            "%amount%", item == null ? "1" : String.valueOf(item.getAmount()), "%price%", this.currency(lot.currency).format(lot.price),
                            "%map%", this.plugin.groupDisplayName(lot.group));
                    if (++shown >= 50) {
                        break;
                    }
                }
                if (shown == 0) {
                    this.send(sender, "ah-admin-empty");
                }
            }
            case "clear" -> {
                var target = args.length > 2 ? this.plugin.service().named(args[2]) : null;
                if (target == null) {
                    this.send(sender, "ah-admin-usage", "%label%", label);
                    return;
                }
                int removed = 0;
                for (Lot seen : this.lots.values()) {
                    Lot lot = seen.seller.equals(target.uuid()) ? this.lots.take(String.valueOf(seen.id)) : null;
                    if (lot != null) {
                        if (lot.bidder != null) {
                            Currency currency = this.currency(lot.currency);
                            this.plugin.tasks().async(() -> this.accounts().deposit(lot.bidder, currency, currency.storageGroup(lot.group), lot.price,
                                    TxType.AUCTION_REFUND, "auction", null, "cleared by admin #" + lot.id));
                        }
                        this.addMail(lot.seller, lot.group, lot.item, "admin", "ah-reason-admin");
                        removed++;
                    }
                }
                this.send(sender, "ah-admin-cleared", "%count%", String.valueOf(removed), "%player%", target.name());
            }
            default -> this.send(sender, "ah-admin-usage", "%label%", label);
        }
    }

    // ------------------------------------------------------------------ placeholders

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("auction_")) {
            return null;
        }
        String key = params.substring(8);
        UUID uuid = player == null ? null : player.getUniqueId();
        return switch (key) {
            case "lots" -> uuid == null ? "0" : String.valueOf(this.activeLots(uuid, false));
            case "limit" -> player != null && player.getPlayer() != null ? String.valueOf(this.limit(player.getPlayer(), false)) : "0";
            case "mail" -> uuid == null ? "0" : String.valueOf(this.mailOf(uuid).size());
            case "has_mail" -> String.valueOf(uuid != null && !this.mailOf(uuid).isEmpty());
            case "total" -> {
                String group = uuid == null ? null : this.plugin.service().groupOf(uuid);
                yield String.valueOf(this.total(group, false));
            }
            case "all" -> String.valueOf(this.total(null, false));
            case "map" -> uuid == null ? "" : this.plugin.groupDisplayName(this.plugin.service().groupOf(uuid));
            default -> {
                // auction_total_<карта> — лоты карты (all — всех карт), auction_map_<карта> — название
                // auction_total_<map> — that map's lots (all — every map), auction_map_<map> — its name
                if (key.startsWith("total_") || key.startsWith("map_")) {
                    String arg = key.substring(key.indexOf('_') + 1);
                    String group = MapPick.resolve(this.plugin, arg);
                    if (key.startsWith("map_")) {
                        yield group == null ? this.plugin.lang().raw(this.plugin.lang().languageOf(player == null ? null : player.getPlayer()), "holo-all-maps")
                                : this.plugin.groupDisplayName(group);
                    }
                    yield String.valueOf(this.total(group, false));
                }
                yield null;
            }
        };
    }

    /** Для тестов: число лотов. / For tests: the number of lots. */
    int size() {
        return this.lots.size();
    }

    Map<String, Object> debug() {
        Map<String, Object> out = new HashMap<>();
        out.put("lots", this.lots.size());
        out.put("mail", this.mail.size());
        return out;
    }
}

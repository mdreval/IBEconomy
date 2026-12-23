package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.1: живой аукцион: раз в час сервер сам выставляет редкий лот на случайной карте, ставки видны в чате. Деньги снимаются при
 * ставке; перебили — сразу возвращаются. Деньги победителя уходят в казну. Лоты — shops/live-auction.yml.
 * 1.5.1: the live auction: once an hour the server itself puts up a rare lot on a random map, bids are seen in chat. Money is taken
 * with the bid; outbid — returned at once. The winner's money goes to the treasury. Lots — shops/live-auction.yml.
 */
public final class LiveAuction extends Feature {
    record Lot(String id, String name, Material icon, List<String> maps, int weight, BigDecimal start, Prize prize) {
    }

    /** Идущие торги. / A running auction. */
    static final class Round {
        Lot lot;
        String group;
        String currency;
        BigDecimal price;
        UUID bidder;
        String bidderName = "";
        long until;
        /** Начало торгов: отличает один раунд от другого на всех серверах. / The start: tells one round from another on all servers. */
        long started;

        boolean same(Round other) {
            return other != null && other.started == this.started;
        }
    }

    private final Map<String, Lot> lots = new LinkedHashMap<>();
    /** 1.5.2: идущий раунд; в сети — один на все серверы, ставки из хаба на другом сервере тоже. / The round; one for the whole network. */
    private final com.igrobar.ibeconomy.network.SharedMap<Round> rounds = this.shared("live", LiveAuction::write, LiveAuction::read, () -> this.save(this.round))
            .listen(this::changed);
    private final com.igrobar.ibeconomy.network.SharedMap<long[]> plan = this.shared("live-next", v -> String.valueOf(v[0]), (id, text) -> new long[] {number(text, 0)}, () -> {
    }).listen((id, old, now, remote) -> {
        if (now != null) {
            this.next = now[0];
        }
    });
    private volatile Round round;
    private volatile long next;
    private final java.util.Set<Integer> called = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private boolean loaded;
    private com.igrobar.ibeconomy.platform.Tasks.Handle timer;

    public LiveAuction(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "auction.live";
    }

    private String label() {
        return this.commandName("bid");
    }

    private File data() {
        return this.plugin.file("live-auction-data.yml");
    }

    @Override
    protected void reloaded() {
        this.plugin.saveFile("live-auction.yml");
        Map<String, Lot> read = new LinkedHashMap<>();
        ConfigurationSection section = YamlConfiguration.loadConfiguration(this.plugin.file("live-auction.yml")).getConfigurationSection("lots");
        if (section != null) {
            for (String id : section.getKeys(false)) {
                Lot lot = lot(id, section.getConfigurationSection(id));
                if (lot != null) {
                    read.put(id, lot);
                }
            }
        }
        synchronized (this) {
            this.lots.clear();
            this.lots.putAll(read);
        }
        if (this.network() != null && !this.loaded) {
            this.loaded = true;
            this.network().onAction("live-won", v -> this.announceWon(UUID.fromString(v[0]), v[1], v[2], null, v[3], v[4]));
            this.joinNetwork(this.data(), () -> this.giveBack(YamlConfiguration.loadConfiguration(this.moved)), this.rounds, this.plan);
        }
        if (this.next == 0) {
            this.planNext();
        }
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        if (this.enabled) {
            this.timer = this.plugin.tasks().asyncTimer(this::second, 20L, 20L);
        } else if (this.network() == null || this.round != null && this.network().hosts(this.round.group)) {
            this.cancel("off");
        }
    }

    static Lot lot(String id, ConfigurationSection c) {
        if (c == null) {
            return null;
        }
        Prize prize = Prize.read(c);
        if (prize.items().isEmpty() && prize.commands().isEmpty()) {
            return null;
        }
        BigDecimal start = Money.parse(c.getString("start", "100"));
        return new Lot(id, c.getString("name", ""), Menu.material(c.getString("icon"), null), c.getStringList("maps"), Math.max(0, c.getInt("weight", 10)),
                start == null ? BigDecimal.ONE : start, new Prize(BigDecimal.ZERO, "", prize.items(), prize.commands(), c.getString("name", "")));
    }

    List<Lot> lots() {
        synchronized (this) {
            return new ArrayList<>(this.lots.values());
        }
    }

    private long pause() {
        return Math.max(1, this.config.getLong("every-minutes", 60)) * 60_000L;
    }

    boolean mapAllowed(String group) {
        return this.realMap(group) && !this.onMap(this.list("disabled-maps"), group) && (this.list("maps").isEmpty() || this.onMap(this.list("maps"), group));
    }

    Currency money(String id) {
        return this.currency(id == null || id.isBlank() ? null : id);
    }

    private void planNext() {
        long time = this.plugin.now() + this.pause();
        this.next = time;
        if (this.network() != null) {
            this.plan.change("next", () -> new long[1], value -> {
                value[0] = time;
                return true;
            });
        }
    }

    static String write(Round r) {
        Lot lot = r.lot;
        return Fields.write("lot", lot.id(), "name", lot.name(), "icon", lot.icon() == null ? null : lot.icon().name(), "start", lot.start().toPlainString(),
                "items", String.join("\n", lot.prize().items()), "commands", String.join("\n", lot.prize().commands()), "text", lot.prize().text(),
                "map", r.group, "currency", r.currency, "price", r.price.toPlainString(), "bidder", r.bidder, "bidder-name", r.bidderName, "until", r.until, "started", r.started);
    }

    static Round read(String id, String text) {
        try {
            Fields f = Fields.read(text);
            Round r = new Round();
            Prize prize = new Prize(BigDecimal.ZERO, "", Contracts.lines(f.get("items", "")), Contracts.lines(f.get("commands", "")), f.get("text", ""));
            r.lot = new Lot(f.get("lot", "?"), f.get("name", ""), Menu.material(f.get("icon"), null), List.of(), 0, f.decimal("start"), prize);
            r.group = f.get("map");
            r.currency = f.get("currency", "");
            r.price = f.decimal("price");
            r.bidder = f.uuid("bidder");
            r.bidderName = f.get("bidder-name", "");
            r.until = f.number("until");
            r.started = f.number("started");
            return r.group == null ? null : r;
        } catch (RuntimeException exception) {
            return null;
        }
    }

    /** Раунд изменился; remote — на другом сервере сети: рассказать своим игрокам. / The round changed; remote — on another server: tell our players. */
    private void changed(String id, Round old, Round now, boolean remote) {
        this.round = now;
        if (now != null && !now.same(old)) {
            this.called.clear();
        }
        if (!remote || now == null || !this.enabled) {
            return;
        }
        if (!now.same(old)) {
            this.announceStart(now);
        } else if (now.bidder != null && !now.bidder.equals(old.bidder)) {
            this.announceBid(now, null);
        }
    }

    // ------------------------------------------------------------------ state on disk

    private void save(Round r) {
        YamlConfiguration yaml = new YamlConfiguration();
        if (r != null && r.bidder != null) {
            yaml.set("bidder", r.bidder.toString());
            yaml.set("price", r.price.toPlainString());
            yaml.set("currency", r.currency);
            yaml.set("map", r.group);
        }
        DataFile.save(this.plugin, this.data(), yaml.saveToString());
    }

    /** Сервер упал посреди торгов: ставка возвращается. / The server went down mid-auction: the bid is returned. */
    private void recover() {
        this.loaded = true;
        if (!this.data().isFile()) {
            return;
        }
        this.giveBack(YamlConfiguration.loadConfiguration(this.data()));
        this.save(null);
    }

    private void giveBack(YamlConfiguration yaml) {
        if (yaml.contains("bidder")) {
            this.refund(UUID.fromString(yaml.getString("bidder")), this.money(yaml.getString("currency")), yaml.getString("map"),
                    new BigDecimal(yaml.getString("price", "0")));
        }
    }

    private void refund(UUID uuid, Currency currency, String group, BigDecimal amount) {
        this.accounts().deposit(uuid, currency, currency.storageGroup(group), amount, TxType.AUCTION_REFUND, "auction", null, "live auction");
    }

    /** Прервать торги и вернуть ставку. / Cancel the auction and return the bid. */
    void cancel(String reason) {
        Round r = this.rounds.take("now");
        if (r == null) {
            return;
        }
        if (r.bidder != null) {
            this.refund(r.bidder, this.money(r.currency), r.group, r.price);
        }
        this.planNext();
        if (!reason.equals("shutdown")) {
            this.sayMap(r.group, "la-cancelled");
        }
    }

    boolean on(String group) {
        Round r = this.round;
        return r != null && r.group.equalsIgnoreCase(group);
    }

    /** Выключение сервера: ставка записана в файл и вернётся при старте. / Shutdown: the bid is in the file and returns on start. */
    void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
        }
    }

    // ------------------------------------------------------------------ time

    private void second() {
        try {
            if (!this.loaded) {
                this.recover();
            }
            long now = this.plugin.now();
            Round r = this.round;
            if (r == null) {
                if (this.network() != null) {
                    // торги начинает сервер, где есть подходящая карта; случайная пауза — чтобы не всегда один и тот же
                    // a server with a suitable map starts the auction; the random pause keeps it from always being the same one
                    if (now >= this.next + ThreadLocalRandom.current().nextInt(4000) && !this.startRandom(null, null)) {
                        this.next = now + 30_000L;
                    }
                } else if (now >= this.next) {
                    this.next = now + this.pause();
                    this.startRandom(null, null);
                }
                return;
            }
            long left = (r.until - now + 999) / 1000;
            if (left <= 0) {
                // заканчивает сервер этой карты; если он выключился — любой другой через 5 секунд / the map's server ends it; if it is down, any other in 5 s
                if (this.network() == null || this.network().hosts(r.group) || left <= -5) {
                    this.finish(r);
                }
                return;
            }
            for (int mark : new int[] {60, 30, 10, 5}) {
                if (left == mark && this.called.add(mark)) {
                    this.say(r.group, "la-left", "%time%", String.valueOf(mark), "%price%", this.money(r.currency).format(r.price),
                            "%player%", r.bidder == null ? "-" : r.bidderName);
                }
            }
        } catch (RuntimeException exception) {
            this.plugin.getLogger().log(java.util.logging.Level.WARNING, "Live auction failed", exception);
        }
    }

    /** Начать на карте group (null — случайная, где есть игроки). / Start on map group (null — a random one with players). */
    boolean startRandom(String group, String lotId) {
        List<String> maps = new ArrayList<>();
        int need = Math.max(1, this.config.getInt("min-players", 2));
        if (group != null) {
            maps.add(group);
        } else {
            for (String map : this.realMaps()) {
                if (this.mapAllowed(map) && (this.network() == null || this.network().hosts(map)) && this.onlineOn(map) >= need
                        && !this.fit(map, null).isEmpty()) {
                    maps.add(map);
                }
            }
        }
        if (maps.isEmpty()) {
            return false;
        }
        String map = maps.get(ThreadLocalRandom.current().nextInt(maps.size()));
        List<Lot> list = this.fit(map, lotId);
        if (list.isEmpty()) {
            return false;
        }
        int total = list.stream().mapToInt(Lot::weight).sum();
        int roll = total <= 0 ? 0 : ThreadLocalRandom.current().nextInt(total);
        Lot chosen = list.get(0);
        for (Lot lot : list) {
            chosen = lot;
            roll -= lot.weight();
            if (roll < 0) {
                break;
            }
        }
        Round r = new Round();
        r.lot = chosen;
        r.group = map;
        r.currency = this.money(this.config.getString("currency", "")).id();
        r.price = this.money(r.currency).scale(chosen.start());
        r.started = this.plugin.now();
        r.until = r.started + Math.max(15, this.config.getInt("duration-seconds", 120)) * 1000L;
        if (!this.rounds.add("now", r)) {
            return false; // торги уже идут (в сети — и на другом сервере) / an auction is already running (in a network — on another server too)
        }
        this.planNext();
        this.announceStart(r);
        this.plugin.getLogger().info("Live auction: " + chosen.id() + " on " + map);
        return true;
    }

    private void announceStart(Round r) {
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (r.group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                this.send(online, "la-start", "%item%", this.name(r.lot, online), "%price%", this.money(r.currency).format(r.price),
                        "%time%", String.valueOf(Math.max(0, (r.until - this.plugin.now() + 500) / 1000)), "%label%", this.label());
                this.buttons(online, r);
                this.plugin.tasks().player(online, () -> online.playSound(online.getLocation(), "minecraft:block.note_block.bell", 1f, 1f));
            } else if (this.config.getBoolean("announce-everywhere", true)) {
                this.send(online, "la-start-there", "%item%", this.name(r.lot, online), "%map%", this.plugin.groupDisplayName(r.group, online));
            }
        }
    }

    private void announceWon(UUID bidder, String group, String name, Lot lot, String title, String price) {
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online.getUniqueId().equals(bidder) || group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                this.send(online, "la-won", "%player%", name, "%item%", lot == null ? title : this.name(lot, online), "%price%", price);
            }
        }
    }

    private void announceBid(Round r, Player bidder) {
        Currency currency = this.money(r.currency);
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online == bidder || r.group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                this.send(online, "la-bid", "%player%", r.bidderName, "%price%", currency.format(r.price), "%item%", this.name(r.lot, online));
                if (online != bidder) {
                    this.buttons(online, r);
                }
            }
        }
    }

    private List<Lot> fit(String map, String id) {
        return this.lots().stream().filter(lot -> id != null ? lot.id().equalsIgnoreCase(id)
                : lot.weight() > 0 && (lot.maps().isEmpty() || this.onMap(lot.maps(), map))).toList();
    }

    private void finish(Round r) {
        // последняя ставка могла продлить торги; в сети закончить может только один сервер
        // the last bid may have extended the auction; in a network only one server can end it
        r = this.rounds.take("now", now -> now.until <= this.plugin.now());
        if (r == null) {
            return;
        }
        this.planNext();
        if (r.bidder == null) {
            this.sayMap(r.group, "la-nobody");
            return;
        }
        Currency currency = this.money(r.currency);
        this.treasury().collect("auction", currency, currency.storageGroup(r.group), r.price, "live auction");
        r.lot.prize().give(this.plugin, r.bidder, r.bidderName, r.group, TxType.REWARD, "live auction " + r.lot.id());
        if (this.network() != null) {
            this.network().action("live-won", r.bidder, r.group, r.bidderName, this.name(r.lot, null), currency.format(r.price));
        }
        this.announceWon(r.bidder, r.group, r.bidderName, r.lot, null, currency.format(r.price));
        if (this.network() != null && this.network().elsewhere(r.bidder)) {
            this.network().action("progress", r.bidder, "auction-buy", 1);
        } else {
            this.plugin.extras().quests().progress(r.bidder, "auction-buy", null, 1);
        }
        this.plugin.getLogger().info("Live auction: " + r.bidderName + " won " + r.lot.id() + " for " + r.price.toPlainString() + " " + currency.id());
    }

    private void say(String group, String key, Object... placeholders) {
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                this.send(online, key, placeholders);
            }
        }
    }

    // ------------------------------------------------------------------ bids

    static BigDecimal minimum(BigDecimal price, boolean hasBid, double step, Currency currency) {
        if (!hasBid) {
            return price;
        }
        BigDecimal next = currency.scale(price.add(price.multiply(BigDecimal.valueOf(step)).divide(BigDecimal.valueOf(100), 8, RoundingMode.UP)));
        return next.compareTo(price) <= 0 ? price.add(BigDecimal.ONE) : next;
    }

    private BigDecimal minimum(Round r) {
        return minimum(r.price, r.bidder != null, this.config.getDouble("step-percent", 5), this.money(r.currency));
    }

    /** Ставка (в фоне); wanted = null — наименьшая. / A bid (in the background); wanted = null — the smallest. */
    void bid(Player player, BigDecimal wanted) {
        UUID uuid = player.getUniqueId();
        if (this.blocked(player)) {
            return;
        }
        if (this.network() != null) {
            this.rounds.refresh("now");
        }
        Round r = this.round;
        if (r == null || r.until <= this.plugin.now()) {
            this.send(player, "la-none", "%time%", duration(Math.max(0, this.next - this.plugin.now())));
            return;
        }
        if (!this.canBid(uuid, r)) {
            this.send(player, "map-only-there", "%map%", this.plugin.groupDisplayName(r.group, player));
            return;
        }
        if (uuid.equals(r.bidder)) {
            this.send(player, "la-already");
            return;
        }
        Currency currency = this.money(r.currency);
        BigDecimal least = this.minimum(r);
        BigDecimal price = wanted == null ? least : currency.scale(wanted);
        if (price.compareTo(least) < 0) {
            this.send(player, "la-too-low", "%price%", currency.format(least));
            return;
        }
        String storage = currency.storageGroup(r.group);
        if (!this.accounts().withdraw(uuid, currency, storage, price, TxType.AUCTION_BID, "auction", null, "live auction " + r.lot.id()).success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(uuid, currency, storage)));
            return;
        }
        UUID[] before = new UUID[1];
        BigDecimal[] back = new BigDecimal[1];
        long extend = Math.max(0, this.config.getLong("extend-seconds", 10)) * 1000L;
        // две ставки в одну секунду (даже с разных серверов): засчитывается первая, вторая возвращается
        // two bids in the same second (even from different servers): the first counts, the second is returned
        Round now = this.rounds.change("now", fresh -> {
            if (!fresh.same(r) || fresh.until <= this.plugin.now() || uuid.equals(fresh.bidder) || price.compareTo(this.minimum(fresh)) < 0) {
                return false;
            }
            before[0] = fresh.bidder;
            back[0] = fresh.price;
            fresh.bidder = uuid;
            fresh.bidderName = player.getName();
            fresh.price = price;
            fresh.until = Math.max(fresh.until, this.plugin.now() + extend);
            return true;
        });
        if (now == null) {
            this.refund(uuid, currency, r.group, price);
            Round current = this.round;
            if (current == null || !current.same(r)) {
                this.send(player, "la-none", "%time%", duration(Math.max(0, this.next - this.plugin.now())));
            } else {
                this.send(player, "la-too-low", "%price%", currency.format(this.minimum(current)));
            }
            return;
        }
        if (before[0] != null) {
            this.refund(before[0], currency, r.group, back[0]);
            this.tell(before[0], "la-outbid", "%player%", player.getName(), "%price%", currency.format(price));
        }
        this.announceBid(now, player);
    }

    /** Кнопки ставок в чате. / Bid buttons in chat. */
    private void buttons(Player player, Round r) {
        Currency currency = this.money(r.currency);
        BigDecimal least = this.minimum(r);
        TextComponent line = new TextComponent("");
        for (int extra : EXTRA) {
            BigDecimal price = raised(least, extra, currency);
            if (extra > 0) {
                line.addExtra(new TextComponent(" "));
            }
            TextComponent button = new TextComponent(TextComponent.fromLegacyText(this.plugin.lang().get(player, "la-button", "%price%", currency.format(price))));
            button.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + this.label() + " " + price.toPlainString()));
            button.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new net.md_5.bungee.api.chat.hover.content.Text(this.plugin.lang().get(player, "la-button-hover"))));
            line.addExtra(button);
        }
        this.plugin.tasks().player(player, () -> player.spigot().sendMessage(line));
    }

    String name(Lot lot, CommandSender viewer) {
        if (!lot.name().isBlank()) {
            return this.plugin.extras().shop().localize(lot.name(), viewer);
        }
        return lot.prize().describe(this.plugin, viewer);
    }

    ItemStack icon(Lot lot) {
        ItemStack first = lot.prize().items().isEmpty() ? null : Cases.safeItem(lot.prize().items().get(0));
        return lot.icon() != null ? new ItemStack(lot.icon()) : first != null ? first : new ItemStack(Material.NETHER_STAR);
    }

    // ------------------------------------------------------------------ menu, commands

    /** Можно ли ставить: на карте торгов или из хаба (bids-from-hub) — деньги и приз всё равно карты торгов. */
    /** May the player bid: on the auction's map or from the hub (bids-from-hub) — the money and the prize are still that map's. */
    private boolean canBid(UUID uuid, Round r) {
        String group = this.group(uuid);
        return r.group.equalsIgnoreCase(group) || this.config.getBoolean("bids-from-hub", true)
                && (this.onMap(List.of("hub", "lobby", "spawn"), group) || this.onMap(this.list("disabled-maps"), group));
    }

    /** Окно торгов: ставки кнопками, раз в секунду обновляется само. / The auction window: bids by buttons, refreshed every second. */
    void open(Player player) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        Menu menu = new Menu(4, this.plugin.lang().get(player, "la-title")).framed();
        this.fill(menu, player);
        menu.set(35, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
        this.refresh(menu, player);
    }

    private void refresh(Menu menu, Player player) {
        this.plugin.tasks().playerLater(player, () -> {
            if (player.isOnline() && player.getOpenInventory().getTopInventory().getHolder() == menu) {
                this.fill(menu, player);
                this.refresh(menu, player);
            }
        }, 20L);
    }

    private void fill(Menu menu, Player player) {
        for (int slot = 20; slot <= 24; slot++) {
            menu.set(slot, null, null);
        }
        Round r = this.round;
        if (r == null) {
            menu.set(13, Menu.item(Material.CLOCK, this.plugin.lang().get(player, "la-title"), List.of(this.plugin.lang().get(player, "la-none", "%time%",
                    duration(Math.max(0, this.next - this.plugin.now()))).split("\n"))), null);
            return;
        }
        Currency currency = this.money(r.currency);
        ItemStack icon = this.icon(r.lot);
        var meta = icon.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(this.name(r.lot, player));
            meta.setLore(List.of(this.plugin.lang().get(player, "la-lore", "%price%", currency.format(r.price), "%player%", r.bidder == null ? "-" : r.bidderName,
                    "%time%", String.valueOf(Math.max(0, (r.until - this.plugin.now()) / 1000)), "%map%", this.plugin.groupDisplayName(r.group, player)).split("\n")));
            icon.setItemMeta(meta);
        }
        menu.set(13, icon, null);
        if (!this.canBid(player.getUniqueId(), r)) {
            menu.set(22, Menu.item(Material.PAPER, this.plugin.lang().get(player, "map-only-there", "%map%", this.plugin.groupDisplayName(r.group, player)), List.of()), null);
            return;
        }
        if (player.getUniqueId().equals(r.bidder)) {
            menu.set(22, Menu.item(Material.LIME_DYE, this.plugin.lang().get(player, "la-already"), List.of()), null);
            return;
        }
        Material[] coins = {Material.IRON_NUGGET, Material.GOLD_NUGGET, Material.GOLD_INGOT, Material.GOLD_BLOCK};
        BigDecimal least = this.minimum(r);
        List<String> hover = List.of(this.plugin.lang().get(player, "la-button-hover").split("\n"));
        for (int i = 0; i < EXTRA.length; i++) {
            BigDecimal price = raised(least, EXTRA[i], currency);
            List<String> lore = new ArrayList<>();
            if (EXTRA[i] > 0) {
                lore.add("§6+" + EXTRA[i] + "%");
            }
            lore.addAll(hover);
            menu.set(20 + i, Menu.item(coins[i], this.plugin.lang().get(player, "la-button", "%price%", currency.format(price)), lore), click -> this.press(menu, click.player(), r, price));
        }
        menu.set(24, Menu.item(Material.NAME_TAG, this.plugin.lang().get(player, "la-own"), hover), click -> {
            click.player().closeInventory();
            this.plugin.extras().chatInput().ask(click.player(), "la-own-ask", text -> {
                BigDecimal amount = Money.parse(text);
                if (amount == null || amount.signum() <= 0) {
                    this.send(click.player(), "invalid-amount", "%input%", text);
                } else if (!r.same(this.round)) {
                    this.send(click.player(), "la-none", "%time%", duration(Math.max(0, this.next - this.plugin.now())));
                } else {
                    this.plugin.tasks().async(() -> this.bid(click.player(), amount));
                }
            }, "%price%", currency.format(this.minimum(r)));
        });
    }

    private void press(Menu menu, Player player, Round r, BigDecimal price) {
        this.plugin.tasks().async(() -> {
            if (r.same(this.round)) { // не на следующий лот / not on the next lot
                this.bid(player, price);
            }
            this.plugin.tasks().player(player, () -> {
                if (player.getOpenInventory().getTopInventory().getHolder() == menu) {
                    this.fill(menu, player);
                }
            });
        });
    }

    /** Насколько больше наименьшей ставки, %. / How much above the smallest bid, %. */
    private static final int[] EXTRA = {0, 10, 25, 50};

    static BigDecimal raised(BigDecimal least, int percent, Currency currency) {
        return currency.scale(least.multiply(BigDecimal.valueOf(100 + percent)).divide(BigDecimal.valueOf(100), 8, RoundingMode.UP));
    }

    @Override
    public List<BaseCommand> commands() {
        LiveAuction self = this;
        return List.of(new BaseCommand(this.plugin, this.label(), this.commandAliases(List.of("liveauction")), "ibeconomy.auction.live") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String action = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
                if (List.of("start", "stop").contains(action) && sender.hasPermission("ibeconomy.auction.admin")) {
                    if (action.equals("stop")) {
                        this.async(() -> self.cancel("admin"));
                        return;
                    }
                    String lot = args.length > 1 && !args[1].equalsIgnoreCase("random") ? args[1] : null;
                    String group = args.length > 2 ? MapPick.resolve(this.plugin, args[2]) : sender instanceof Player player ? self.group(player.getUniqueId()) : null;
                    if (group != null && !self.mapAllowed(group)) {
                        group = null;
                    }
                    String map = group;
                    this.async(() -> {
                        if (!self.startRandom(map, lot)) {
                            this.send(sender, "la-cannot-start", "%lots%", String.join(", ", self.lots().stream().map(Lot::id).toList()));
                        }
                    });
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0) {
                    self.open(player);
                    return;
                }
                BigDecimal amount = Money.parse(args[0]);
                if (amount == null || amount.signum() <= 0) {
                    this.send(sender, "invalid-amount", "%input%", args[0]);
                } else {
                    this.async(() -> self.bid(player, amount));
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                boolean admin = sender.hasPermission("ibeconomy.auction.admin");
                if (args.length == 1) {
                    Round r = self.round;
                    List<String> out = new ArrayList<>();
                    if (r != null) {
                        out.add(self.minimum(r).toPlainString());
                    }
                    if (admin) {
                        out.addAll(List.of("start", "stop"));
                    }
                    return out;
                }
                if (admin && args[0].equalsIgnoreCase("start")) {
                    List<String> out = new ArrayList<>();
                    if (args.length == 2) {
                        out.add("random");
                        self.lots().forEach(lot -> out.add(lot.id()));
                    } else if (args.length == 3) {
                        self.realMaps().stream().filter(self::mapAllowed).forEach(map -> out.add(MapPick.shortName(map)));
                    }
                    return out;
                }
                return List.of();
            }
        });
    }

    // ------------------------------------------------------------------ holograms, placeholders

    /** item, price, player, time, map, next — для голограммы и плейсхолдеров. / for holograms and placeholders. */
    String field(String what, CommandSender viewer) {
        Round r = this.round;
        return switch (what) {
            case "next" -> r != null ? "0m" : duration(Math.max(0, this.next - this.plugin.now()));
            case "active" -> r == null ? "no" : "yes";
            case "item" -> r == null ? "-" : this.name(r.lot, viewer);
            case "price" -> r == null ? "-" : this.money(r.currency).format(r.price);
            case "player" -> r == null || r.bidder == null ? "-" : r.bidderName;
            case "time" -> r == null ? "-" : Math.max(0, (r.until - this.plugin.now()) / 1000) + "s";
            case "map" -> r == null ? "-" : this.plugin.groupDisplayName(r.group);
            default -> null;
        };
    }

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("live_auction_")) {
            return null;
        }
        Player online = player == null ? null : player.getPlayer();
        return this.field(params.substring(13), online);
    }
}

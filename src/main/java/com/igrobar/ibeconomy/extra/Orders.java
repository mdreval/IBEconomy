package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.feature.ConfirmMenu;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * 1.5.0: заявки на покупку. Игрок пишет, что и почём ему нужно, деньги сразу замораживаются; другие сдают предметы
 * (можно частями) и сразу получают деньги, а вещи приходят заказчику в почту аукциона (/mail).
 * 1.5.0: buy orders. A player states what they need and for how much, the money is frozen at once; others deliver items
 * (partly too) and are paid immediately, the goods arrive in the buyer's auction mailbox (/mail).
 */
public final class Orders extends Feature {
    /** Заявка: left штук ещё нужно, на них заморожено left × price. / An order: left items wanted, left × price is frozen. */
    static final class Order {
        long id;
        UUID owner;
        String ownerName;
        String group;
        String currency;
        ItemStack item;
        BigDecimal price;
        int amount;
        int left;
        long created;
        long until;
    }

    private static final List<String> SORTS = List.of("new", "expensive", "cheap", "ending");

    /** 1.5.2: в сети заявки общие для всех серверов. / In a network orders are shared by all servers. */
    private final com.igrobar.ibeconomy.network.SharedMap<Order> orders = this.shared("order", Orders::write, Orders::read, this::save);
    private final MapView views = new MapView(this.plugin, this::mapAllowed);
    private final AtomicLong nextId = new AtomicLong(1);
    private final Map<UUID, String> sorts = new ConcurrentHashMap<>();
    private final Map<UUID, String> searches = new ConcurrentHashMap<>();
    private boolean loaded;

    public Orders(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "orders";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    private File file() {
        return this.plugin.file("orders-data.yml");
    }

    @Override
    protected void reloaded() {
        if (this.loaded) {
            return;
        }
        this.loaded = true;
        if (!this.joinNetwork(this.file(), () -> this.readFile(this.moved, order -> {
            order.id = this.newNumber();
            this.orders.keep(String.valueOf(order.id), order);
        }), this.orders)) {
            this.readFile(this.file(), order -> this.orders.fill(String.valueOf(order.id), order));
        }
    }

    private long newNumber() {
        if (this.network() == null) {
            return this.nextId.getAndIncrement();
        }
        try {
            return com.igrobar.ibeconomy.network.SharedMap.nextNumber(this.network(), "order");
        } catch (java.sql.SQLException exception) {
            return (System.currentTimeMillis() << 20) | java.util.concurrent.ThreadLocalRandom.current().nextInt(1 << 20);
        }
    }

    static String write(Order order) {
        return Fields.write("owner", order.owner, "owner-name", order.ownerName, "map", order.group, "currency", order.currency, "item", Signs.encode(order.item),
                "price", order.price.toPlainString(), "amount", order.amount, "left", order.left, "created", order.created, "until", order.until);
    }

    static Order read(String id, String text) {
        try {
            Fields f = Fields.read(text);
            Order order = new Order();
            order.id = Long.parseLong(id);
            order.owner = f.uuid("owner");
            order.ownerName = f.get("owner-name", "?");
            order.group = f.get("map", "");
            order.currency = f.get("currency", "");
            order.item = Signs.decode(f.get("item"));
            order.price = f.decimal("price");
            order.amount = (int) f.number("amount");
            order.left = (int) f.number("left");
            order.created = f.number("created");
            order.until = f.number("until");
            return order.item == null || order.owner == null ? null : order;
        } catch (RuntimeException exception) {
            return null;
        }
    }

    private void readFile(File file, java.util.function.Consumer<Order> to) {
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        this.nextId.set(Math.max(1, yaml.getLong("next-id", 1)));
        ConfigurationSection list = yaml.getConfigurationSection("orders");
        if (list == null) {
            return;
        }
        for (String key : list.getKeys(false)) {
            ConfigurationSection s = list.getConfigurationSection(key);
            try {
                Order order = new Order();
                order.id = Long.parseLong(key);
                order.owner = UUID.fromString(s.getString("owner"));
                order.ownerName = s.getString("owner-name", "?");
                order.group = s.getString("map", "");
                order.currency = s.getString("currency", "");
                order.item = Signs.decode(s.getString("item"));
                order.price = new BigDecimal(s.getString("price"));
                order.amount = s.getInt("amount");
                order.left = s.getInt("left");
                order.created = s.getLong("created");
                order.until = s.getLong("until");
                if (order.item != null && order.left > 0) {
                    to.accept(order);
                }
            } catch (RuntimeException exception) {
                this.plugin.getLogger().warning("orders-data.yml: bad order " + key);
            }
        }
    }

    private synchronized void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("next-id", this.nextId.get());
        for (Order order : this.orders.values()) {
            String p = "orders." + order.id + ".";
            yaml.set(p + "owner", order.owner.toString());
            yaml.set(p + "owner-name", order.ownerName);
            yaml.set(p + "map", order.group);
            yaml.set(p + "currency", order.currency);
            yaml.set(p + "item", Signs.encode(order.item));
            yaml.set(p + "price", order.price.toPlainString());
            yaml.set(p + "amount", order.amount);
            yaml.set(p + "left", order.left);
            yaml.set(p + "created", order.created);
            yaml.set(p + "until", order.until);
        }
        DataFile.save(this.plugin, this.file(), yaml.saveToString());
    }

    // ------------------------------------------------------------------ settings

    boolean mapAllowed(String group) {
        return this.realMap(group) && !this.onMap(this.list("disabled-maps"), group);
    }

    private double ladder(Player player, String key, boolean highest, double fallback) {
        return Auction.ladderValue(Auction.ladder(this.config.getConfigurationSection(key)), player::hasPermission, highest, fallback);
    }

    private List<Currency> currencies() {
        List<Currency> out = new ArrayList<>();
        for (String id : this.list("currencies")) {
            Currency currency = this.plugin.service().currencyManager().get(id);
            if (currency != null && !out.contains(currency)) {
                out.add(currency);
            }
        }
        if (out.isEmpty()) {
            out.add(this.plugin.service().currencyManager().primary());
        }
        return out;
    }

    private Currency currencyOf(Order order) {
        return this.currency(order.currency);
    }

    /** Можно ли тут пользоваться заявками; иначе сообщение. / Whether orders work here; otherwise a message. */
    private boolean here(Player player) {
        if (this.mapAllowed(this.views.of(player))) {
            return true;
        }
        this.views.offer(player, this.openMaps(), this.commandName("orders"));
        return false;
    }

    private List<String> openMaps() {
        return this.realMaps().stream().filter(this::mapAllowed).toList();
    }

    /** Заявки карты, даже из хаба (orders:anarchy). / A map's orders, even from the hub (orders:anarchy). */
    void openMap(Player player, String map) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
        } else if (this.views.open(player, map)) {
            this.browse(player, 0);
        } else {
            this.views.offer(player, this.openMaps(), this.commandName("orders"));
        }
    }

    /** Карта для голограммы: просили карту с заявками — её, иначе (хаб) первую, где они открыты; null — нет. / The map for a hologram. */
    String showMap(String group) {
        if (!this.enabled) {
            return null;
        }
        return this.mapAllowed(group) ? group : this.openMaps().stream().findFirst().orElse(null);
    }

    long total(String group) {
        return this.orders.values().stream().filter(order -> order.group.equalsIgnoreCase(group)).count();
    }

    /** Сколько стоит заявка в основной валюте (по курсу обмена, если он есть). / An order's worth in the primary currency (by the exchange rate). */
    private double worth(Order order) {
        double sum = order.price.doubleValue() * order.left;
        String primary = this.plugin.service().currencyManager().primary().id();
        if (order.currency.equalsIgnoreCase(primary)) {
            return sum;
        }
        for (Map.Entry<String, String> rate : this.plugin.settings().exchangeRates.entrySet()) {
            String[] pair = rate.getKey().split("[^A-Za-z0-9_]+");
            BigDecimal value = pair.length == 2 && pair[0].equalsIgnoreCase(order.currency) && pair[1].equalsIgnoreCase(primary) ? Money.parse(rate.getValue()) : null;
            if (value != null) {
                return sum * value.doubleValue();
            }
        }
        return sum;
    }

    /** Строки голограммы: самые дорогие заявки карты. / Hologram lines: the map's most valuable orders. */
    List<String> holoRows(String group, int size, String format, java.util.function.Function<ItemStack, String> name) {
        List<Order> list = new ArrayList<>(this.orders.values().stream().filter(order -> order.left > 0 && order.group.equalsIgnoreCase(group)).toList());
        list.sort(Comparator.comparingDouble(this::worth).reversed());
        List<String> rows = new ArrayList<>();
        for (Order order : list.subList(0, Math.min(list.size(), Math.max(1, size)))) {
            Currency currency = this.currencyOf(order);
            rows.add(format.replace("%player%", order.ownerName).replace("%amount%", String.valueOf(order.left)).replace("%item%", name.apply(order.item))
                    .replace("%price%", currency.format(order.price)).replace("%total%", currency.format(order.price.multiply(BigDecimal.valueOf(order.left)))));
        }
        return rows;
    }

    // ------------------------------------------------------------------ create

    /** &lt;предмет|hand&gt; &lt;кол-во&gt; &lt;цена за штуку&gt; [валюта] */
    void create(Player player, String[] args) {
        if (this.blocked(player) || !this.here(player)) {
            return;
        }
        if (args.length < 3) {
            this.send(player, "order-usage", "%label%", this.commandName("orders"));
            return;
        }
        ItemStack item;
        if (args[0].equalsIgnoreCase("hand")) {
            ItemStack hand = player.getInventory().getItemInMainHand();
            item = hand.getType().isAir() ? null : DupeWatch.clean(hand.clone());
        } else {
            Material material = Material.matchMaterial(args[0]);
            item = material == null || !material.isItem() || material.isAir() ? null : new ItemStack(material);
        }
        if (item == null) {
            this.send(player, "sell-unknown-item", "%item%", args[0]);
            return;
        }
        item.setAmount(1);
        if (this.plugin.extras().battleItems().onlyAuction(item)) {
            this.send(player, "bi-only-auction");
            return;
        }
        Auction auction = this.plugin.extras().auction();
        for (String name : this.list("blacklist")) {
            if (name.equalsIgnoreCase(item.getType().name())) {
                this.send(player, "ah-blacklisted");
                return;
            }
        }
        if (auction.blacklisted(item)) {
            this.send(player, "ah-blacklisted");
            return;
        }
        long wanted = number(args[1], -1);
        int max = Math.max(1, this.config.getInt("max-amount", 2304));
        if (wanted < 1 || wanted > max) {
            this.send(player, "order-amount", "%max%", String.valueOf(max));
            return;
        }
        Currency currency = this.currencies().get(0);
        if (args.length > 3) {
            currency = this.plugin.service().currencyManager().get(args[3]);
            if (currency == null || !this.currencies().contains(currency)) {
                this.send(player, "ah-bad-currency", "%currencies%", String.join(", ", this.currencies().stream().map(Currency::id).toList()));
                return;
            }
        }
        BigDecimal price = Money.parse(args[2]);
        price = price == null ? null : currency.scale(price);
        if (price == null || price.signum() <= 0) {
            this.send(player, "invalid-amount", "%input%", args[2]);
            return;
        }
        int limit = (int) this.ladder(player, "limits", true, 5);
        if (this.count(player.getUniqueId()) >= limit) {
            this.send(player, "order-limit", "%limit%", String.valueOf(limit));
            return;
        }
        int amount = (int) wanted;
        BigDecimal total = price.multiply(BigDecimal.valueOf(amount));
        Currency chosen = currency;
        BigDecimal each = price;
        ConfirmMenu.open(this.plugin, player, this.plugin.lang().get(player, "order-confirm", "%item%", Auction.itemName(item), "%amount%", String.valueOf(amount),
                "%price%", chosen.format(each), "%total%", chosen.format(total)), () -> this.doCreate(player, item, amount, each, chosen, limit));
    }

    private void doCreate(Player player, ItemStack item, int amount, BigDecimal price, Currency currency, int limit) {
        UUID uuid = player.getUniqueId();
        String group = this.views.of(player);
        if (!this.mapAllowed(group) || this.count(uuid) >= limit) {
            this.send(player, "feature-not-here");
            return;
        }
        BigDecimal total = price.multiply(BigDecimal.valueOf(amount));
        EconomyResult result = this.accounts().withdraw(uuid, currency, currency.storageGroup(group), total, TxType.ORDER_LOCK, player.getName(), null,
                "order " + amount + "x " + item.getType());
        if (!result.success()) {
            com.igrobar.ibeconomy.command.Messages.result(this.plugin, player, result, currency);
            return;
        }
        Order order = new Order();
        order.id = this.newNumber();
        order.owner = uuid;
        order.ownerName = player.getName();
        order.group = group;
        order.currency = currency.id();
        order.item = item;
        order.price = price;
        order.amount = amount;
        order.left = amount;
        order.created = System.currentTimeMillis();
        order.until = order.created + Math.max(1, this.config.getLong("duration-hours", 168)) * 3_600_000L;
        if (!this.orders.add(String.valueOf(order.id), order)) {
            // база сети недоступна: деньги возвращаются / the network database is unavailable: the money comes back
            this.accounts().deposit(uuid, currency, currency.storageGroup(group), total, TxType.ORDER_REFUND, "network", null, "order back");
            this.send(player, "network-busy");
            return;
        }
        this.did(uuid, "order", item.getType().name());
        this.send(player, "order-created", "%item%", Auction.itemName(item), "%amount%", String.valueOf(amount), "%price%", currency.format(price),
                "%total%", currency.format(total), "%time%", duration(order.until - order.created));
        this.plugin.audit(player.getName() + " ordered #" + order.id + " " + item.getType() + "x" + amount + " at " + price.toPlainString() + " " + currency.id() + " on " + group);
        if (this.config.getBoolean("announce", false)) {
            this.sayMap(group, "order-announce", "%player%", player.getName(), "%item%", Auction.itemName(item), "%amount%", String.valueOf(amount),
                    "%price%", currency.format(price));
        }
    }

    private long count(UUID uuid) {
        return this.orders.values().stream().filter(order -> order.owner.equals(uuid)).count();
    }

    // ------------------------------------------------------------------ deliver

    private static boolean same(Order order, ItemStack stack) {
        return stack != null && !stack.getType().isAir() && stack.getType() == order.item.getType() && DupeWatch.clean(stack.clone()).isSimilar(order.item);
    }

    static int have(Player player, Order order) {
        int total = 0;
        for (ItemStack stack : player.getInventory().getStorageContents()) {
            if (same(order, stack)) {
                total += stack.getAmount();
            }
        }
        return total;
    }

    /** Сдать предметы по заявке (в потоке игрока). / Deliver items for an order (on the player's thread). */
    void deliver(Player player, long id) {
        Order order = this.orders.get(String.valueOf(id));
        if (order == null) {
            this.send(player, "order-gone");
            return;
        }
        if (order.owner.equals(player.getUniqueId())) {
            this.send(player, "order-own");
            return;
        }
        if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR) {
            this.send(player, "sell-creative");
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        if (!order.group.equalsIgnoreCase(this.group(player.getUniqueId()))) {
            this.send(player, "order-give-there", "%map%", this.plugin.groupDisplayName(order.group, player));
            return;
        }
        int have = have(player, order);
        if (have <= 0) {
            this.send(player, "order-no-items", "%item%", Auction.itemName(order.item));
            return;
        }
        int[] claimed = new int[1];
        // эти штуки заняты этим продавцом — на всех серверах сразу / these items are claimed by this seller — on all servers at once
        Order now = this.orders.change(String.valueOf(id), current -> {
            if (current.left <= 0) {
                return false;
            }
            claimed[0] = Math.min(have, current.left);
            current.left -= claimed[0];
            return true;
        });
        if (now == null) {
            this.send(player, "order-gone");
            return;
        }
        int taken = claimed[0];
        int rest = taken;
        ItemStack[] contents = player.getInventory().getStorageContents();
        for (int i = 0; i < contents.length && rest > 0; i++) {
            if (same(order, contents[i])) {
                int part = Math.min(rest, contents[i].getAmount());
                rest -= part;
                if (part >= contents[i].getAmount()) {
                    contents[i] = null;
                } else {
                    contents[i].setAmount(contents[i].getAmount() - part);
                }
            }
        }
        player.getInventory().setStorageContents(contents);
        int count = taken;
        double tax = this.ladder(player, "tax", false, 5);
        this.plugin.tasks().async(() -> this.pay(player, now, count, tax));
    }

    private void pay(Player player, Order order, int count, double taxPercent) {
        Currency currency = this.currencyOf(order);
        String group = currency.storageGroup(order.group);
        BigDecimal gross = order.price.multiply(BigDecimal.valueOf(count));
        BigDecimal tax = currency.scale(percent(gross, BigDecimal.valueOf(taxPercent)));
        BigDecimal net = gross.subtract(tax);
        if (net.signum() > 0 && !this.accounts().deposit(player.getUniqueId(), currency, group, net, TxType.ORDER_SELL, order.ownerName, order.owner,
                "order #" + order.id).success()) {
            if (this.orders.change(String.valueOf(order.id), current -> {
                current.left += count;
                return true;
            }) == null) {
                order.left = count;
                this.orders.keep(String.valueOf(order.id), order);
            }
            for (ItemStack stack : stacks(order.item, count)) {
                this.plugin.extras().auction().giveBack(player, order.group, stack, "ah-reason-returned");
            }
            return;
        }
        this.treasury().collect("orders", currency, group, tax, "order tax #" + order.id);
        for (ItemStack stack : stacks(order.item, count)) {
            this.plugin.extras().auction().addMail(order.owner, order.group, Signs.encode(stack), player.getName(), "ah-reason-order");
        }
        boolean done = this.orders.take(String.valueOf(order.id), current -> current.left <= 0) != null;
        this.send(player, "order-delivered", "%item%", Auction.itemName(order.item), "%amount%", String.valueOf(count), "%price%", currency.format(net),
                "%tax%", currency.format(tax));
        this.tell(order.owner, done ? "order-done" : "order-part", "%player%", player.getName(), "%item%", Auction.itemName(order.item),
                "%amount%", String.valueOf(count), "%left%", String.valueOf(order.left), "%map%", this.plugin.groupDisplayName(order.group));
        this.plugin.audit(player.getName() + " delivered " + count + " for order #" + order.id + " (" + gross.toPlainString() + " " + currency.id() + ")");
    }

    static List<ItemStack> stacks(ItemStack item, int amount) {
        List<ItemStack> out = new ArrayList<>();
        int max = Math.max(1, item.getMaxStackSize());
        for (int left = amount; left > 0; left -= max) {
            ItemStack stack = item.clone();
            stack.setAmount(Math.min(max, left));
            out.add(stack);
        }
        return out;
    }

    // ------------------------------------------------------------------ cancel and expiry

    /** Закрыть заявку: деньги за непривезённое возвращаются. / Close an order: money for what wasn't delivered comes back. */
    private boolean close(long id, String reason) {
        Order order = this.orders.take(String.valueOf(id));
        if (order == null) {
            return false;
        }
        int left = order.left;
        if (left > 0) {
            Currency currency = this.currencyOf(order);
            BigDecimal back = order.price.multiply(BigDecimal.valueOf(left));
            this.accounts().deposit(order.owner, currency, currency.storageGroup(order.group), back, TxType.ORDER_REFUND, reason, null, "order #" + id);
            this.tell(order.owner, "order-refund", "%item%", Auction.itemName(order.item), "%price%", currency.format(back));
        }
        return true;
    }

    /** 1.5.1: перед вайпом: все заявки карты закрываются, деньги возвращаются (и обнуляются вместе с остальными). / Before a wipe. */
    void closeAll(Currency currency, String storageGroup) {
        for (Order order : this.orders.values()) {
            Currency own = this.currencyOf(order);
            if (own == currency && own.storageGroup(order.group).equalsIgnoreCase(storageGroup)) {
                this.close(order.id, "wipe");
            }
        }
    }

    @Override
    public void minute() {
        long now = System.currentTimeMillis();
        for (Order order : this.orders.values()) {
            if (order.until <= now) {
                this.close(order.id, "expired");
            }
        }
    }

    // ------------------------------------------------------------------ menus

    void browse(Player player, int page) {
        this.show(player, page, false);
    }

    private void show(Player player, int page, boolean mine) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        if (!mine && !this.here(player)) {
            return;
        }
        UUID uuid = player.getUniqueId();
        String group = this.views.of(player);
        String search = this.searches.getOrDefault(uuid, "");
        String sort = this.sorts.getOrDefault(uuid, "new");
        List<Order> list = new ArrayList<>();
        for (Order order : this.orders.values()) {
            if (mine ? order.owner.equals(uuid) : order.group.equalsIgnoreCase(group) && (search.isEmpty()
                    || (order.item.getType().name().replace('_', ' ') + " " + Text.strip(Auction.itemName(order.item)) + " " + order.ownerName).toLowerCase(Locale.ROOT)
                    .contains(search))) {
                list.add(order);
            }
        }
        list.sort(switch (sort) {
            case "expensive" -> Comparator.comparing((Order order) -> order.price).reversed();
            case "cheap" -> Comparator.comparing((Order order) -> order.price);
            case "ending" -> Comparator.comparingLong((Order order) -> order.until);
            default -> Comparator.comparingLong((Order order) -> order.created).reversed();
        });
        int size = Auction.INNER.length;
        int pages = Math.max(1, (list.size() + size - 1) / size);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.plugin.lang().get(player, mine ? "order-my-title" : "order-title", "%map%", this.plugin.groupDisplayName(group, player)));
        this.plugin.extras().auction().frame(menu, mine ? Material.LIGHT_BLUE_STAINED_GLASS_PANE : Material.YELLOW_STAINED_GLASS_PANE);
        for (int i = 0; i < size && at * size + i < list.size(); i++) {
            Order order = list.get(at * size + i);
            boolean own = order.owner.equals(uuid);
            menu.set(Auction.INNER[i], this.icon(player, order, own), click -> {
                if (own) {
                    if (click.shift()) {
                        this.plugin.tasks().async(() -> {
                            this.close(order.id, "cancelled");
                            this.plugin.tasks().player(click.player(), () -> this.show(click.player(), at, mine));
                        });
                    }
                    return;
                }
                if (click.shift() && click.player().hasPermission("ibeconomy.orders.admin")) {
                    this.plugin.audit(click.player().getName() + " closed order #" + order.id);
                    this.plugin.tasks().async(() -> {
                        this.close(order.id, "admin");
                        this.plugin.tasks().player(click.player(), () -> this.show(click.player(), at, mine));
                    });
                    return;
                }
                this.deliver(click.player(), order.id);
                this.plugin.tasks().playerLater(click.player(), () -> {
                    if (click.player().getOpenInventory().getTopInventory().getHolder() == menu) {
                        this.show(click.player(), at, mine);
                    }
                }, 5L);
            });
        }
        if (list.isEmpty()) {
            menu.set(22, Menu.item(Material.PAPER, this.plugin.lang().get(player, "order-empty"), List.of()), null);
        }
        menu.set(4, Menu.item(Material.WRITABLE_BOOK, this.plugin.lang().get(player, "order-new"),
                List.of(this.plugin.lang().get(player, "order-new-lore").split("\n"))), click -> {
            click.player().closeInventory();
            this.plugin.extras().chatInput().ask(click.player(), "order-ask", text -> this.create(click.player(), text.trim().split("\\s+")));
        });
        if (!mine) {
            menu.set(3, Menu.item(Material.COMPARATOR, this.plugin.lang().get(player, "ah-sort"),
                    List.of(this.plugin.lang().get(player, "ah-sort-" + sort))), click -> {
                this.sorts.put(uuid, SORTS.get((SORTS.indexOf(sort) + 1) % SORTS.size()));
                this.show(click.player(), 0, false);
            });
            menu.set(5, Menu.item(Material.SPYGLASS, this.plugin.lang().get(player, "ah-search"),
                    List.of(this.plugin.lang().get(player, "ah-search-lore", "%search%", search.isEmpty() ? "-" : search).split("\n"))), click -> {
                if (click.right()) {
                    this.searches.remove(uuid);
                    this.show(click.player(), 0, false);
                    return;
                }
                click.player().closeInventory();
                this.plugin.extras().chatInput().ask(click.player(), "ah-search-ask", text -> {
                    this.searches.put(uuid, text.toLowerCase(Locale.ROOT));
                    this.show(click.player(), 0, false);
                });
            });
        }
        menu.set(47, Menu.head(uuid, this.plugin.lang().get(player, mine ? "order-all" : "order-my"),
                List.of(this.plugin.lang().get(player, "ah-my-lore", "%count%", String.valueOf(this.count(uuid)),
                        "%limit%", String.valueOf((int) this.ladder(player, "limits", true, 5))))), click -> this.show(click.player(), 0, !mine));
        menu.set(51, Menu.item(Material.CHEST_MINECART, this.plugin.lang().get(player, "ah-mailbox"),
                List.of(this.plugin.lang().get(player, "ah-mailbox-lore", "%count%", String.valueOf(this.plugin.extras().auction().mailOf(uuid).size())))),
                click -> this.plugin.extras().auction().mailbox(click.player()));
        if (this.plugin.extras().auction().enabled()) {
            menu.set(0, Menu.item(Material.ANVIL, this.plugin.lang().get(player, "action-auction"), List.of()),
                    click -> this.plugin.extras().auction().openMap(click.player(), group));
        }
        menu.set(8, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.show(player, next, mine));
        menu.open(player);
    }

    private ItemStack icon(Player player, Order order, boolean own) {
        ItemStack icon = order.item.clone();
        ItemMeta meta = icon.getItemMeta();
        if (meta == null) {
            return icon;
        }
        Currency currency = this.currencyOf(order);
        List<String> lore = meta.hasLore() && meta.getLore() != null ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
        lore.add(Text.color("&8&m                    "));
        for (String line : this.plugin.lang().get(player, "order-lore", "%player%", order.ownerName, "%left%", String.valueOf(order.left),
                "%amount%", String.valueOf(order.amount), "%price%", currency.format(order.price),
                "%total%", currency.format(order.price.multiply(BigDecimal.valueOf(order.left))),
                "%time%", duration(order.until - System.currentTimeMillis())).split("\n")) {
            lore.add(line);
        }
        lore.add("");
        if (own) {
            lore.add(this.plugin.lang().get(player, "order-lore-own"));
        } else if (!order.group.equalsIgnoreCase(this.group(player.getUniqueId()))) {
            lore.add(this.plugin.lang().get(player, "order-give-there", "%map%", this.plugin.groupDisplayName(order.group, player)));
        } else {
            int have = Math.min(order.left, have(player, order));
            BigDecimal sum = order.price.multiply(BigDecimal.valueOf(have));
            sum = sum.subtract(percent(sum, BigDecimal.valueOf(this.ladder(player, "tax", false, 5))));
            lore.add(have > 0 ? this.plugin.lang().get(player, "order-lore-give", "%count%", String.valueOf(have), "%price%", currency.format(sum))
                    : this.plugin.lang().get(player, "order-lore-none"));
            if (player.hasPermission("ibeconomy.orders.admin")) {
                lore.add(this.plugin.lang().get(player, "order-lore-admin", "%id%", String.valueOf(order.id)));
            }
        }
        meta.setLore(lore);
        icon.setItemMeta(meta);
        return icon;
    }

    // ------------------------------------------------------------------ command and placeholders

    @Override
    public List<BaseCommand> commands() {
        Orders orders = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("orders"), this.commandAliases(List.of("order")), "ibeconomy.orders") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                orders.views.clear(player);
                switch (args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT)) {
                    case "" -> orders.browse(player, 0);
                    case "create", "new", "buy" -> orders.create(player, java.util.Arrays.copyOfRange(args, 1, args.length));
                    case "my" -> orders.show(player, 0, true);
                    case "mail" -> this.plugin.extras().auction().mailbox(player);
                    case "search" -> {
                        orders.searches.put(player.getUniqueId(), String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)).toLowerCase(Locale.ROOT));
                        orders.browse(player, 0);
                    }
                    default -> {
                        if (args.length == 1 && MapPick.resolve(this.plugin, args[0]) != null) {
                            orders.openMap(player, args[0]); // /orders anarchy — и из хаба / from the hub too
                        } else {
                            this.send(player, "order-usage", "%label%", label);
                        }
                    }
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return List.of("create", "my", "search", "mail");
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("create")) {
                    return Materials.names();
                }
                if (args.length == 3 && args[0].equalsIgnoreCase("create")) {
                    return List.of("16", "64", "256");
                }
                return args.length == 5 ? orders.currencies().stream().map(Currency::id).toList() : List.of();
            }
        });
    }

    /** %ibeco_orders_mine%, %ibeco_orders_total%, %ibeco_orders_all%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        return switch (params) {
            case "orders_mine" -> player == null ? "0" : String.valueOf(this.count(player.getUniqueId()));
            case "orders_all" -> String.valueOf(this.orders.size());
            case "orders_total" -> {
                String group = player == null ? "" : this.group(player.getUniqueId());
                yield String.valueOf(this.orders.values().stream().filter(order -> order.group.equalsIgnoreCase(group)).count());
            }
            default -> null;
        };
    }
}

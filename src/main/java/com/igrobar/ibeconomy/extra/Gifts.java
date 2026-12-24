package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.feature.ConfirmMenu;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;

/**
 * 1.5.1: подарок другу в донат-магазине. Платит даритель, товар получает друг; не в сети — придёт при входе. Уже есть такая
 * привилегия (или товар не для его ранга) — деньги возвращаются дарителю.
 * 1.5.1: a gift to a friend from the donation shop. The giver pays, the friend gets it; offline — on join. Already owned (or not for
 * their rank) — the giver gets the money back.
 */
public final class Gifts extends Feature implements Listener {
    static final class Gift {
        UUID to;
        UUID from;
        String fromName;
        String offer;
        String name;
        String map;
        boolean onMap;
        String needs;
        String owned;
        String currency;
        BigDecimal price;
        String once;
        List<String> commands = List.of();
    }

    private final com.igrobar.ibeconomy.network.SharedMap<Gift> waiting = this.shared("gift", Gifts::write, Gifts::read, this::save);
    private boolean loaded;

    public Gifts(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "donation-shop.gifts";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected void reloaded() {
        if (this.loaded) {
            return;
        }
        this.loaded = true;
        java.io.File file = this.plugin.file("gifts.yml");
        if (this.joinNetwork(file, () -> this.readFile(this.moved).forEach(gift -> this.waiting.keep(UUID.randomUUID().toString(), gift)), this.waiting)) {
            return;
        }
        this.readFile(file).forEach(gift -> this.waiting.fill(UUID.randomUUID().toString(), gift));
    }

    private List<Gift> readFile(java.io.File file) {
        List<Gift> out = new ArrayList<>();
        if (!file.isFile()) {
            return out;
        }
        for (Map<?, ?> row : YamlConfiguration.loadConfiguration(file).getMapList("gifts")) {
            try {
                out.add(from(row));
            } catch (RuntimeException exception) {
                this.plugin.getLogger().warning("gifts.yml: bad gift " + row.get("offer"));
            }
        }
        return out;
    }

    private static Gift from(Map<?, ?> row) {
        Gift gift = new Gift();
        gift.to = UUID.fromString(text(row, "to"));
        gift.from = UUID.fromString(text(row, "from"));
        gift.fromName = text(row, "from-name");
        gift.offer = text(row, "offer");
        gift.name = text(row, "name");
        gift.map = text(row, "map");
        gift.onMap = Boolean.parseBoolean(text(row, "on-map"));
        gift.needs = text(row, "needs");
        gift.owned = text(row, "owned");
        gift.currency = text(row, "currency");
        gift.price = new BigDecimal(text(row, "price"));
        gift.once = text(row, "once");
        List<String> commands = new ArrayList<>();
        if (row.get("commands") instanceof List<?> list) {
            list.forEach(line -> commands.add(String.valueOf(line)));
        }
        gift.commands = commands;
        return gift;
    }

    private static Map<String, Object> row(Gift gift) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("to", gift.to.toString());
        row.put("from", gift.from.toString());
        row.put("from-name", gift.fromName);
        row.put("offer", gift.offer);
        row.put("name", gift.name);
        row.put("map", gift.map);
        row.put("on-map", gift.onMap);
        row.put("needs", gift.needs);
        row.put("owned", gift.owned);
        row.put("currency", gift.currency);
        row.put("price", gift.price.toPlainString());
        row.put("once", gift.once);
        row.put("commands", gift.commands);
        return row;
    }

    static String write(Gift gift) {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("gifts", List.of(row(gift)));
        return yaml.saveToString();
    }

    static Gift read(String id, String text) {
        try {
            YamlConfiguration yaml = new YamlConfiguration();
            yaml.loadFromString(text);
            return from(yaml.getMapList("gifts").get(0));
        } catch (org.bukkit.configuration.InvalidConfigurationException | RuntimeException exception) {
            return null;
        }
    }

    private static String text(Map<?, ?> row, String key) {
        Object value = row.get(key);
        return value == null ? "" : String.valueOf(value);
    }

    private void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("gifts", this.waiting.values().stream().map(Gifts::row).toList());
        DataFile.save(this.plugin, this.plugin.file("gifts.yml"), yaml.saveToString());
    }

    /** Можно ли дарить этот товар. / Whether this item can be a gift. */
    boolean allowed(String offer) {
        return this.enabled && this.list("not-for-gift").stream().noneMatch(offer::equalsIgnoreCase);
    }

    // ------------------------------------------------------------------ choose a friend

    void choose(Player player, DonationShop.Shop shop, DonationShop.Offer offer, BigDecimal price, int page) {
        List<Player> friends = new ArrayList<>(Bukkit.getOnlinePlayers());
        friends.removeIf(other -> other == player || !player.canSee(other));
        friends.sort(Comparator.comparing(Player::getName, String.CASE_INSENSITIVE_ORDER));
        int per = Auction.INNER.length;
        int pages = Math.max(1, (friends.size() + per - 1) / per);
        int at = Math.max(0, Math.min(page, pages - 1));
        String item = this.plugin.extras().shop().localize(offer.name(), player);
        Menu menu = new Menu(6, this.plugin.lang().get(player, "gift-title"));
        this.plugin.extras().auction().frame(menu, Material.PINK_STAINED_GLASS_PANE);
        for (int i = 0; i < per && at * per + i < friends.size(); i++) {
            Player friend = friends.get(at * per + i);
            menu.set(Auction.INNER[i], Menu.head(friend.getUniqueId(), com.igrobar.ibeconomy.util.Text.color("&e") + friend.getName(),
                    List.of(this.plugin.lang().get(player, "gift-pick", "%item%", item))),
                    click -> this.confirm(click.player(), friend.getUniqueId(), friend.getName(), shop, offer, price));
        }
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.choose(player, shop, offer, price, next));
        menu.set(4, Menu.item(Material.NAME_TAG, this.plugin.lang().get(player, "gift-type"), List.of(this.plugin.lang().get(player, "gift-type-lore").split("\n"))), click -> {
            player.closeInventory();
            this.plugin.extras().chatInput().ask(player, "gift-ask", name -> this.plugin.tasks().async(() -> {
                var target = this.plugin.service().find(name);
                if (target == null) {
                    this.send(player, "player-not-found", "%player%", name);
                } else if (target.uuid().equals(player.getUniqueId())) {
                    this.send(player, "gift-self");
                } else {
                    this.plugin.tasks().player(player, () -> this.confirm(player, target.uuid(), target.name(), shop, offer, price));
                }
            }));
        });
        menu.set(8, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    private void confirm(Player player, UUID to, String name, DonationShop.Shop shop, DonationShop.Offer offer, BigDecimal price) {
        if (!offer.permission().isBlank() && !player.hasPermission(offer.permission())) {
            this.send(player, "no-permission");
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        Player friend = Bukkit.getPlayer(to);
        if (friend != null && !offer.ownedPermission().isBlank() && friend.hasPermission(offer.ownedPermission())
                || friend != null && !offer.permission().isBlank() && !friend.hasPermission(offer.permission())) {
            this.send(player, "gift-cannot", "%player%", name);
            return;
        }
        Currency currency = this.currencyOf(offer.currency());
        ConfirmMenu.open(this.plugin, player, this.plugin.lang().get(player, "gift-confirm", "%item%", this.plugin.extras().shop().localize(offer.name(), player),
                "%player%", name, "%price%", currency.format(price)), () -> this.plugin.tasks().async(() -> this.pay(player, to, name, shop, offer, currency, price)));
    }

    /** Валюта товара; пусто — валюта магазина. / The offer's currency; empty — the shop's. */
    private Currency currencyOf(String id) {
        return this.plugin.extras().shop().currency(id == null || id.isBlank() ? null : id);
    }

    private void pay(Player player, UUID to, String name, DonationShop.Shop shop, DonationShop.Offer offer, Currency currency, BigDecimal price) {
        DonationShop donation = this.plugin.extras().shop();
        String once = offer.once() ? DonationShop.onceKey(shop, offer) : "";
        if (!once.isEmpty() && this.data(to, once) != null) {
            this.send(player, "gift-cannot", "%player%", name);
            return;
        }
        if (offer.stock() > 0) {
            if (!donation.takeStock(shop, offer)) {
                this.send(player, "shop-sold-out-msg");
                return;
            }
        }
        String group = currency.storageGroup(shop.group());
        if (!this.accounts().withdraw(player.getUniqueId(), currency, group, price, TxType.SHOP_BUY, player.getName(), to, "gift " + offer.id() + " to " + name).success()) {
            if (offer.stock() > 0) {
                donation.returnStock(shop, offer);
            }
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group)));
            return;
        }
        UsageStats.touch("Donation shop");
        if (!once.isEmpty()) {
            this.data(to, once, String.valueOf(System.currentTimeMillis()));
        }
        Gift gift = new Gift();
        gift.to = to;
        gift.from = player.getUniqueId();
        gift.fromName = player.getName();
        gift.offer = offer.id();
        gift.name = offer.name();
        gift.map = shop.group();
        gift.onMap = offer.onMap();
        gift.needs = offer.permission();
        gift.owned = offer.ownedPermission();
        gift.currency = currency.id();
        gift.price = price;
        gift.once = once;
        gift.commands = offer.commands();
        this.waiting.keep(UUID.randomUUID().toString(), gift);
        this.plugin.audit(player.getName() + " bought " + offer.id() + " as a gift for " + name + ": " + price.toPlainString() + " " + currency.id());
        Player friend = Bukkit.getPlayer(to);
        this.send(player, friend == null ? "gift-sent-offline" : "gift-sent", "%player%", name, "%item%", donation.localize(offer.name(), player), "%price%", currency.format(price));
        if (friend != null) {
            this.deliver(friend);
        } else if (this.network() != null) {
            this.network().wake(to); // друг может быть на другом сервере / the friend may be on another server
        }
    }

    // ------------------------------------------------------------------ delivery

    void deliver(Player player) {
        UUID uuid = player.getUniqueId();
        if (this.waiting.values().stream().noneMatch(gift -> gift.to.equals(uuid))) {
            return;
        }
        String here = this.plugin.service().groupOf(uuid);
        DonationShop shop = this.plugin.extras().shop();
        this.plugin.tasks().player(player, () -> {
            for (String id : this.waiting.ids()) {
                Gift gift = this.waiting.get(id);
                if (gift == null || !gift.to.equals(uuid)) {
                    continue;
                }
                String item = shop.localize(gift.name, player);
                boolean cannot = !gift.owned.isBlank() && player.hasPermission(gift.owned) || !gift.needs.isBlank() && !player.hasPermission(gift.needs);
                if (!cannot && gift.onMap && !gift.map.equalsIgnoreCase(here)) {
                    this.send(player, "gift-waits", "%player%", gift.fromName, "%item%", item, "%map%", this.plugin.groupDisplayName(gift.map, player));
                    continue;
                }
                if (this.waiting.take(id) == null) {
                    continue; // уже выдан (в сети — и на другом сервере) / already given (in a network — on another server too)
                }
                Currency currency = this.currencyOf(gift.currency);
                if (cannot) {
                    this.plugin.tasks().async(() -> {
                        this.accounts().deposit(gift.from, currency, currency.storageGroup(gift.map), gift.price, TxType.DEPOSIT, "refund", gift.to, "gift " + gift.offer);
                        if (!gift.once.isEmpty()) {
                            this.data(gift.to, gift.once, null);
                        }
                        this.tell(gift.from, "gift-returned", "%player%", player.getName(), "%price%", currency.format(gift.price));
                    });
                    this.plugin.getLogger().info("Gift " + gift.offer + " for " + player.getName() + " returned to " + gift.fromName + " (already owned or not allowed)");
                    continue;
                }
                this.plugin.tasks().async(() -> this.treasury().collect("shop", currency, currency.storageGroup(gift.map), gift.price, gift.offer));
                shop.run(player.getName(), uuid, gift.commands);
                this.send(player, "gift-got", "%player%", gift.fromName, "%item%", item);
                player.playSound(player.getLocation(), "minecraft:entity.player.levelup", 0.8f, 1.2f);
            }
        });
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().playerLater(player, () -> this.deliver(player), 100L);
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent event) {
        this.plugin.tasks().playerLater(event.getPlayer(), () -> this.deliver(event.getPlayer()), 25L);
    }
}

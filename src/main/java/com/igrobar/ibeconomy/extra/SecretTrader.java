package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

/**
 * 1.6.0: тайный торговец (events/secret-trader.yml): приходит сам на несколько минут, в случайное место или в одну из отмеченных точек, с редкими товарами
 * в малом числе. / The secret trader: comes by himself for a few minutes, to a random place or one of the marked spots, with a few rare goods.
 */
public final class SecretTrader extends MapEvent {
    static final String FILE = "secret-trader.yml";

    static final class Offer {
        final String id;
        final ItemStack item;
        final BigDecimal price;
        final String currency;
        final int perPlayer;
        int stock;
        final Map<UUID, Integer> bought = new ConcurrentHashMap<>();

        Offer(String id, ItemStack item, BigDecimal price, String currency, int perPlayer, int stock) {
            this.id = id;
            this.item = item;
            this.price = price;
            this.currency = currency;
            this.perPlayer = perPlayer;
            this.stock = stock;
        }
    }

    private static final class Visit {
        final String group;
        final Location at;
        final long ends;
        final List<Offer> offers;
        Villager villager;
        String shown;
        Pointer pointer;

        Visit(String group, Location at, long ends, List<Offer> offers) {
            this.group = group;
            this.at = at;
            this.ends = ends;
            this.offers = offers;
        }
    }

    private final Map<String, Visit> visits = new ConcurrentHashMap<>();

    public SecretTrader(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "secret-trader";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    String kind() {
        return "trader";
    }

    @Override
    boolean live(String group) {
        return this.visits.containsKey(group);
    }

    /** exact — координаты, area — примерно, none — ищите сами. / exact — coordinates, area — roughly, none — look for him. */
    private String hint(Visit visit, CommandSender viewer) {
        return switch (lower(this.config.getString("hint", "area"))) {
            case "exact" -> Spot.words(visit.at);
            case "none" -> this.text(viewer, "sc-somewhere");
            default -> this.text(viewer, "sc-near", "%x%", String.valueOf(Math.round(visit.at.getX() / 100.0) * 100), "%z%", String.valueOf(Math.round(visit.at.getZ() / 100.0) * 100));
        };
    }

    @Override
    String now(String group, CommandSender viewer) {
        Visit visit = this.visits.get(group);
        return visit == null ? null : this.text(viewer, "sc-now", "%where%", this.hint(visit, viewer), "%time%", Airdrop.clock(visit.ends - System.currentTimeMillis()));
    }

    @Override
    void start(String group, String what, CommandSender by) {
        World world = this.world(group);
        if (world == null || this.live(group) || !this.searching.add(group)) {
            return;
        }
        List<Offer> offers = this.offers();
        if (offers.isEmpty()) {
            this.searching.remove(group);
            if (by != null) {
                this.send(by, "sc-no-goods");
            }
            return;
        }
        if (lower(this.config.getString("place", "random")).equals("spots")) {
            Location spot = Spot.any(Spot.read(this.config.getStringList("spots")).stream().filter(at -> group.equalsIgnoreCase(this.plugin.service().groupOfWorld(at.getWorld().getName()))).toList());
            this.searching.remove(group);
            if (spot == null) {
                if (by != null) {
                    this.send(by, "sc-no-spots");
                }
                return;
            }
            this.plugin.tasks().location(spot, () -> this.come(group, spot, offers));
            return;
        }
        this.search(group, world, world.getSpawnLocation(), this.config.getDouble("min-distance", 50), this.config.getDouble("max-distance", 800), place -> {
            this.searching.remove(group);
            if (place == null) {
                this.later(group, 300_000L);
                if (by != null) {
                    this.send(by, "mx-no-place");
                }
                return;
            }
            this.come(group, place, offers);
        });
    }

    /** Несколько товаров: с большим весом выпадают чаще. / A few goods: those with a bigger weight come up more often. */
    private List<Offer> offers() {
        ConfigurationSection goods = this.config.getConfigurationSection("goods");
        Map<Offer, Double> pool = new java.util.LinkedHashMap<>();
        for (String id : goods == null ? List.<String>of() : goods.getKeys(false)) {
            ConfigurationSection one = goods.getConfigurationSection(id);
            ItemStack item = one == null || !one.getBoolean("enabled", true) ? null : Cases.safeItem(one.get("item"));
            if (item != null) {
                pool.put(new Offer(id, item, Goods.money(one.getString("price")), one.getString("currency", ""), one.getInt("per-player", 0), Math.max(1, one.getInt("stock", 1))), Math.max(0.01, one.getDouble("weight", 10)));
            }
        }
        List<Offer> out = new ArrayList<>();
        int count = Math.max(1, Math.min(21, this.config.getInt("goods-count", 5)));
        while (out.size() < count && !pool.isEmpty()) {
            double roll = ThreadLocalRandom.current().nextDouble(pool.values().stream().mapToDouble(Double::doubleValue).sum());
            Offer chosen = null;
            for (Map.Entry<Offer, Double> entry : pool.entrySet()) {
                chosen = entry.getKey();
                roll -= entry.getValue();
                if (roll <= 0) {
                    break;
                }
            }
            pool.remove(chosen);
            out.add(chosen);
        }
        return out;
    }

    private void come(String group, Location place, List<Offer> offers) {
        long stay = Math.max(1, this.config.getLong("stay-minutes", 15)) * 60_000L;
        Visit visit = new Visit(group, place, System.currentTimeMillis() + stay, offers);
        if (this.visits.putIfAbsent(group, visit) != null) {
            return;
        }
        this.appear(visit);
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                this.send(online, "sc-came", "%where%", this.hint(visit, online), "%time%", Look.time(this.plugin, online, stay));
            }
        }
        visit.pointer = this.pointer(group, place, "PURPLE", () -> (visit.ends - System.currentTimeMillis()) / (double) stay, (player, compass, distance) ->
                this.text(player, "sc-bar", "%name%", Look.text(this.plugin, player, this.config.getString("name", "{t:sc-name}")), "%compass%", compass, "%distance%", distance, "%time%", Airdrop.clock(visit.ends - System.currentTimeMillis())));
        this.guide(group, place);
        this.watch(visit);
    }

    @Override
    Location place(String group) {
        Visit visit = this.visits.get(group);
        return visit == null ? null : visit.at;
    }

    private void appear(Visit visit) {
        String name = Look.text(this.plugin, Bukkit.getConsoleSender(), this.config.getString("name", "{t:sc-name}"));
        visit.villager = villager(visit.at, Text.color(name), this.config.getString("profession", "CARTOGRAPHER"), this.key, "secret:" + visit.group);
        effect(visit.at.clone().add(0, 1, 0), Particle.PORTAL, 60, 0.5);
        sound(visit.at, "entity.enderman.teleport", 1f);
    }

    /** Раз в 5 секунд: пора уходить? цел ли житель? / Every 5 seconds: time to leave? is the villager still there? */
    private void watch(Visit visit) {
        this.plugin.tasks().locationLater(visit.at, () -> {
            if (this.visits.get(visit.group) != visit) {
                return;
            }
            if (System.currentTimeMillis() >= visit.ends) {
                this.leave(visit, "sc-left");
                return;
            }
            if (visit.villager != null && !visit.villager.isValid() && visit.at.getWorld().isChunkLoaded(visit.at.getBlockX() >> 4, visit.at.getBlockZ() >> 4)) {
                this.appear(visit); // чанк выгружался — житель не сохраняется / the chunk was unloaded — the villager isn't saved
            }
            String name = Look.text(this.plugin, Bukkit.getConsoleSender(), this.config.getString("name", "{t:sc-name}"));
            if (visit.villager != null && !name.equals(visit.shown)) { // сменили язык или имя / the language or the name has changed
                visit.shown = name;
                visit.villager.setCustomName(Text.color(name));
            }
            this.watch(visit);
        }, 100L);
    }

    private void leave(Visit visit, String message) {
        if (this.visits.remove(visit.group, visit)) {
            if (visit.pointer != null) {
                visit.pointer.stop();
            }
            if (visit.villager != null) {
                effect(visit.at.clone().add(0, 1, 0), Particle.PORTAL, 60, 0.5);
                remove(visit.villager);
            }
            if (message != null) {
                this.sayMap(visit.group, message);
            }
        }
    }

    @Override
    void stop(String group) {
        Visit visit = this.visits.get(group);
        if (visit == null) {
            return;
        }
        if (this.plugin.isEnabled() && com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
            this.plugin.tasks().location(visit.at, () -> this.leave(visit, "sc-left"));
        } else {
            this.leave(visit, this.plugin.isEnabled() ? "sc-left" : null);
        }
    }

    // ------------------------------------------------------------------ the shop

    @EventHandler(priority = EventPriority.LOWEST)
    public void onClickVillager(PlayerInteractEntityEvent event) {
        for (Visit visit : this.visits.values()) {
            if (tagged(event.getRightClicked(), this.key, "secret:" + visit.group)) {
                event.setCancelled(true);
                if (event.getHand() != EquipmentSlot.OFF_HAND) {
                    this.open(event.getPlayer(), visit.group);
                }
                return;
            }
        }
    }

    void open(Player player, String group) {
        Visit visit = this.visits.get(group);
        if (visit == null) {
            this.send(player, "sc-gone");
            return;
        }
        WindowLooks looks = this.plugin.extras().windowLooks();
        int rows = Math.min(6, (visit.offers.size() + 6) / 7 + 2);
        Menu menu = looks.menu(player, "trader", rows, "sc-title");
        for (int i = 0; i < visit.offers.size(); i++) {
            Offer offer = visit.offers.get(i);
            int row = i / 7;
            int here = Math.min(7, visit.offers.size() - row * 7);
            int slot = (row + 1) * 9 + 1 + (7 - here) / 2 + i % 7;
            Currency currency = this.currency(offer.currency.isBlank() ? null : offer.currency);
            BigDecimal price = currency.scale(offer.price);
            int mine = offer.bought.getOrDefault(player.getUniqueId(), 0);
            boolean over = offer.stock <= 0 || offer.perPlayer > 0 && mine >= offer.perPlayer;
            Look look = new Look(this.plugin, player).gap().text("sc-stock", "%count%", String.valueOf(offer.stock));
            if (offer.perPlayer > 0) {
                look.text("sc-limit", "%left%", String.valueOf(Math.max(0, offer.perPlayer - mine)), "%limit%", String.valueOf(offer.perPlayer));
            }
            look.gap().price("look-price", currency, price).balance(currency, visit.group, price).click(over ? "sc-over" : "look-buy");
            ItemStack icon = offer.item.clone();
            org.bukkit.inventory.meta.ItemMeta meta = icon.getItemMeta();
            if (meta != null) {
                List<String> lore = meta.hasLore() && meta.getLore() != null ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
                lore.addAll(look.lines());
                meta.setLore(lore);
                icon.setItemMeta(meta);
            }
            menu.set(slot, icon, over ? null : click -> {
                this.buy(click.player(), visit, offer);
                this.open(click.player(), visit.group);
            });
        }
        looks.open(player, menu, "trader");
    }

    private void buy(Player player, Visit visit, Offer offer) {
        UUID uuid = player.getUniqueId();
        if (this.visits.get(visit.group) != visit || this.blocked(player) || !visit.group.equalsIgnoreCase(this.group(uuid))) {
            this.send(player, "sc-gone");
            return;
        }
        if (player.getInventory().firstEmpty() < 0) {
            this.send(player, "ad-full");
            return;
        }
        Currency currency = this.currency(offer.currency.isBlank() ? null : offer.currency);
        BigDecimal price = currency.scale(offer.price);
        synchronized (offer) {
            int mine = offer.bought.getOrDefault(uuid, 0);
            if (offer.stock <= 0 || offer.perPlayer > 0 && mine >= offer.perPlayer) {
                this.send(player, "sc-sold-out");
                return;
            }
            if (price.signum() > 0 && !this.accounts().withdraw(uuid, currency, currency.storageGroup(visit.group), price, TxType.EVENT_PAY, "trader", null, "secret trader " + offer.id).success()) {
                Look.poor(this.plugin, player, currency, price, visit.group);
                return;
            }
            offer.stock--;
            offer.bought.put(uuid, mine + 1);
        }
        Goods.give(this.plugin, player, offer.item, offer.item.getAmount());
        this.plugin.tasks().async(() -> this.treasury().collect("shop", currency, visit.group, price, "secret trader"));
        this.did(uuid, "shop-buy", offer.item.getType().name());
        this.send(player, "sc-bought", "%item%", Auction.itemName(offer.item) + (offer.item.getAmount() > 1 ? " x" + offer.item.getAmount() : ""), "%price%", currency.format(price));
        if (visit.offers.stream().allMatch(one -> one.stock <= 0)) {
            this.leave(visit, "sc-all-sold");
        }
    }
}

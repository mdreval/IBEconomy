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
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * Магазин за донат-валюту: меню из shop.yml, покупка выполняет консольные команды (префикс, ключ, набор).
 * Donation shop: a menu from shop.yml, a purchase runs console commands (prefix, key, kit).
 */
public final class DonationShop extends Feature {
    private YamlConfiguration shop = new YamlConfiguration();

    record Offer(String id, int slot, Material icon, String name, List<String> lore, BigDecimal price, String currency, List<String> commands,
                 String permission, boolean once) {
    }

    public DonationShop(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "donation-shop";
    }

    @Override
    protected void reloaded() {
        if (!this.enabled) {
            this.shop = new YamlConfiguration();
            return;
        }
        File file = new File(this.plugin.getDataFolder(), "shop.yml");
        if (!file.exists() && this.plugin.getResource("shop.yml") != null) {
            this.plugin.saveResource("shop.yml", false);
        }
        this.shop = YamlConfiguration.loadConfiguration(file);
    }

    List<Offer> offers() {
        List<Offer> offers = new ArrayList<>();
        ConfigurationSection items = this.shop.getConfigurationSection("items");
        if (items == null) {
            return offers;
        }
        int next = 0;
        for (String id : items.getKeys(false)) {
            ConfigurationSection item = items.getConfigurationSection(id);
            if (item == null) {
                continue;
            }
            BigDecimal price = Money.parse(item.getString("price", "0"));
            offers.add(new Offer(id, item.getInt("slot", next), Menu.material(item.getString("icon"), Material.CHEST), item.getString("name", id),
                    item.getStringList("lore"), price == null ? BigDecimal.ZERO : price, item.getString("currency", ""), item.getStringList("commands"),
                    item.getString("permission", ""), item.getBoolean("once", false)));
            next++;
        }
        return offers;
    }

    @Override
    public List<BaseCommand> commands() {
        DonationShop donation = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("donateshop"), this.commandAliases(List.of("dshop")), "ibeconomy.shop") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                donation.open(player);
            }
        });
    }

    public void open(Player player) {
        int rows = Math.max(1, Math.min(6, this.shop.getInt("rows", 3)));
        Menu menu = new Menu(rows, Text.color(this.shop.getString("title", "&8Shop")));
        for (Offer offer : this.offers()) {
            Currency currency = this.currency(offer.currency().isBlank() ? null : offer.currency());
            List<String> lore = new ArrayList<>();
            for (String line : offer.lore()) {
                lore.add(Text.color(line.replace("%price%", currency.format(offer.price()))));
            }
            menu.set(offer.slot(), Menu.item(offer.icon(), Text.color(offer.name()), lore), click -> this.buy(click.player(), offer));
        }
        menu.open(player);
    }

    void buy(Player player, Offer offer) {
        if (!offer.permission().isBlank() && !player.hasPermission(offer.permission())) {
            this.send(player, "no-permission");
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        Currency currency = this.currency(offer.currency().isBlank() ? null : offer.currency());
        String description = this.plugin.lang().get(player, "shop-confirm", "%item%", Text.color(offer.name()), "%price%", currency.format(offer.price()));
        player.closeInventory();
        ConfirmMenu.open(this.plugin, player, description, () -> this.plugin.tasks().async(() -> this.pay(player, offer, currency)));
    }

    void pay(Player player, Offer offer, Currency currency) {
        if (offer.once() && this.data(player.getUniqueId(), "shop:" + offer.id()) != null) {
            this.send(player, "shop-once");
            return;
        }
        String group = currency.storageGroup(this.group(player.getUniqueId()));
        if (!this.accounts().withdraw(player.getUniqueId(), currency, group, offer.price(), TxType.SHOP_BUY, player.getName(), null, "shop " + offer.id()).success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group)));
            return;
        }
        if (offer.once()) {
            this.data(player.getUniqueId(), "shop:" + offer.id(), String.valueOf(System.currentTimeMillis()));
        }
        this.treasury().collect("shop", currency, group, offer.price(), offer.id());
        String name = player.getName();
        this.plugin.tasks().global(() -> {
            for (String command : offer.commands()) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command.replace("%player%", name).replace("%uuid%", player.getUniqueId().toString()));
            }
        });
        this.send(player, "shop-bought", "%item%", Text.color(offer.name()), "%price%", currency.format(offer.price()));
        this.plugin.audit(name + " bought " + offer.id() + " for " + offer.price().toPlainString() + " " + currency.id());
    }
}

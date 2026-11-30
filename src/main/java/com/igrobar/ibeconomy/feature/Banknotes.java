package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

/**
 * Банкноты: /withdraw превращает деньги в предмет, ПКМ возвращает их.
 * У каждой банкноты свой номер в базе, поэтому скопированная (дюп) банкнота не обналичится второй раз.
 */
public final class Banknotes implements Listener {
    private final IBEconomy plugin;
    private final NamespacedKey idKey;
    private final NamespacedKey currencyKey;
    private final NamespacedKey amountKey;
    private final NamespacedKey groupKey;

    public Banknotes(IBEconomy plugin) {
        this.plugin = plugin;
        this.idKey = new NamespacedKey(plugin, "note_id");
        this.currencyKey = new NamespacedKey(plugin, "note_currency");
        this.amountKey = new NamespacedKey(plugin, "note_amount");
        this.groupKey = new NamespacedKey(plugin, "note_map");
    }

    /** /withdraw &lt;сумма&gt; [валюта]. */
    public BaseCommand command(String name, List<String> aliases) {
        return new BaseCommand(this.plugin, name, aliases, "ibeconomy.banknote") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length < 1) {
                    this.send(sender, "usage-withdraw", "%label%", label);
                    return;
                }
                if (this.plugin.guard() != null && this.plugin.guard().blocked(player)) {
                    return;
                }
                if (!this.plugin.canSendMoney(player)) {
                    return;
                }
                Currency currency = args.length > 1 ? this.plugin.service().currencyManager().get(args[1]) : this.plugin.service().currencyManager().primary();
                if (currency == null || !this.canUse(sender, currency)) {
                    this.send(sender, "unknown-currency", "%input%", args.length > 1 ? args[1] : "?", "%currencies%", String.join(", ", this.currencyIds(sender)));
                    return;
                }
                if (!currency.transferable()) {
                    this.send(sender, "pay-disabled", "%currency%", currency.namePlural());
                    return;
                }
                BigDecimal amount = this.amount(sender, currency, args[0]);
                if (amount == null) {
                    return;
                }
                BigDecimal minimum = Money.parse(this.plugin.settings().banknoteMinimum);
                if (minimum != null && amount.compareTo(minimum) < 0) {
                    this.send(sender, "pay-minimum", "%amount%", currency.format(minimum));
                    return;
                }
                Banknotes.this.create(player, currency, amount);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("100", "1000") : args.length == 2 ? this.currencyIds(sender) : List.of();
            }
        };
    }

    private void create(Player player, Currency currency, BigDecimal amount) {
        this.plugin.tasks().async(() -> {
            var accounts = this.plugin.service().accounts();
            String group = this.plugin.service().groupOf(player.getUniqueId());
            UUID id = UUID.randomUUID();
            EconomyResult result = accounts.withdraw(player.getUniqueId(), currency, group, amount, TxType.NOTE_OUT, player.getName(), null, "banknote " + id);
            if (!result.success()) {
                this.plugin.lang().send(player, "result-not-enough", "%balance%", currency.format(result.balance()));
                return;
            }
            try {
                accounts.storage().createNote(id, currency.id(), amount, player.getUniqueId());
            } catch (SQLException exception) {
                accounts.deposit(player.getUniqueId(), currency, group, amount, TxType.DEPOSIT, "refund", null, "banknote failed");
                this.plugin.lang().send(player, "error", "%error%", exception.getMessage());
                return;
            }
            this.plugin.tasks().player(player, () -> {
                ItemStack note = this.item(player, currency, amount, id, currency.storageGroup(group));
                for (ItemStack left : player.getInventory().addItem(note).values()) {
                    player.getWorld().dropItemNaturally(player.getLocation(), left);
                }
                this.plugin.lang().send(player, "banknote-created", "%amount%", currency.format(amount));
            });
        });
    }

    private ItemStack item(Player player, Currency currency, BigDecimal amount, UUID id, String storageGroup) {
        Material material = Material.matchMaterial(this.plugin.settings().banknoteMaterial);
        ItemStack item = new ItemStack(material == null ? Material.PAPER : material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(this.plugin.lang().get(player, "banknote-name", "%amount%", currency.format(amount)));
            List<String> lore = new ArrayList<>();
            for (String line : this.plugin.lang().get(player, "banknote-lore", "%player%", player.getName(), "%amount%", currency.format(amount),
                    "%id%", id.toString().substring(0, 8)).split("\n")) {
                lore.add(line);
            }
            // Карта, где выписан чек: деньги с неё не уходят на другие карты. / Map the banknote belongs to.
            if (currency.perWorldGroup()) {
                lore.add(this.plugin.lang().get(player, "banknote-lore-map", "%map%", this.plugin.groupDisplayName(storageGroup)));
            }
            meta.setLore(lore);
            PersistentDataContainer data = meta.getPersistentDataContainer();
            data.set(this.idKey, PersistentDataType.STRING, id.toString());
            data.set(this.currencyKey, PersistentDataType.STRING, currency.id());
            data.set(this.amountKey, PersistentDataType.STRING, amount.toPlainString());
            if (currency.perWorldGroup()) {
                data.set(this.groupKey, PersistentDataType.STRING, storageGroup);
            }
            item.setItemMeta(meta);
        }
        return item;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onUse(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND || (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK)) {
            return;
        }
        ItemStack item = event.getItem();
        if (item == null || !item.hasItemMeta()) {
            return;
        }
        PersistentDataContainer data = item.getItemMeta().getPersistentDataContainer();
        String idText = data.get(this.idKey, PersistentDataType.STRING);
        if (idText == null) {
            return;
        }
        event.setCancelled(true);
        Player player = event.getPlayer();
        Currency currency = this.plugin.service().currencyManager().get(data.get(this.currencyKey, PersistentDataType.STRING));
        BigDecimal amount;
        UUID id;
        try {
            amount = new BigDecimal(data.get(this.amountKey, PersistentDataType.STRING));
            id = UUID.fromString(idText);
        } catch (RuntimeException exception) {
            this.plugin.lang().send(player, "banknote-invalid");
            return;
        }
        if (currency == null) {
            this.plugin.lang().send(player, "banknote-invalid");
            return;
        }
        // Деньги одной карты не переносятся на другую: чек обналичивается только там, где выписан.
        // Money of one map does not move to another: a banknote is cashed in only on the map it was written on.
        String noteMap = data.get(this.groupKey, PersistentDataType.STRING);
        if (currency.perWorldGroup() && noteMap != null && this.plugin.settings().banknotesSameMap
                && !noteMap.equals(currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId())))) {
            this.plugin.lang().send(player, "banknote-wrong-map", "%map%", this.plugin.groupDisplayName(noteMap));
            return;
        }
        ItemStack single = item.clone();
        single.setAmount(1);
        item.setAmount(item.getAmount() - 1);
        this.plugin.tasks().async(() -> {
            try {
                if (!this.plugin.service().accounts().storage().redeemNote(id, currency.id(), amount, player.getUniqueId())) {
                    this.plugin.lang().send(player, "banknote-invalid");
                    this.plugin.audit("Banknote " + id + " (" + amount.toPlainString() + " " + currency.id() + ") was used again by " + player.getName() + " — removed");
                    return;
                }
            } catch (SQLException exception) {
                this.plugin.tasks().player(player, () -> player.getInventory().addItem(single));
                this.plugin.lang().send(player, "error", "%error%", exception.getMessage());
                return;
            }
            EconomyResult result = this.plugin.service().accounts().deposit(player.getUniqueId(), currency, this.plugin.service().groupOf(player.getUniqueId()),
                    amount, TxType.NOTE_IN, player.getName(), null, "banknote " + id);
            if (result.success()) {
                this.plugin.lang().send(player, "banknote-redeemed", "%amount%", currency.format(amount), "%balance%", currency.format(result.balance()));
            } else {
                this.plugin.lang().send(player, "result-limit", "%max%", currency.maxBalance() == null ? "-" : currency.format(currency.maxBalance()));
            }
        });
    }
}

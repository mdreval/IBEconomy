package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.PayCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.feature.ConfirmMenu;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

/**
 * /pay без аргументов — меню с головами игроков онлайн: голова → сумма → подтверждение.
 * /pay without arguments — a menu of online players' heads: head → amount → confirmation.
 */
public final class PayMenu extends Feature {
    public PayMenu(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "pay-menu";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Валюты, которые игрок может переводить. / Currencies the player may send. */
    private List<Currency> currencies(Player player, Currency fixed) {
        List<Currency> list = new ArrayList<>();
        if (fixed != null) {
            list.add(fixed);
            return list;
        }
        list.add(this.plugin.service().currencyManager().primary());
        if (this.config.getBoolean("all-currencies", true)) {
            for (Currency currency : this.plugin.service().currencyManager().all()) {
                if (!list.contains(currency) && currency.transferable() && (currency.permission() == null || player.hasPermission(currency.permission()))) {
                    list.add(currency);
                }
            }
        }
        return list;
    }

    /** Меню выбора игрока. / Player picker. */
    public void openPlayers(Player player, Currency fixed, int page) {
        this.plugin.tasks().player(player, () -> {
            List<Player> online = new ArrayList<>(Bukkit.getOnlinePlayers());
            online.remove(player);
            if (this.config.getBoolean("hide-vanished", true)) {
                online.removeIf(other -> !player.canSee(other));
            }
            online.sort(Comparator.comparing(Player::getName, String.CASE_INSENSITIVE_ORDER));
            if (online.isEmpty()) {
                this.send(player, "pay-all-nobody");
                return;
            }
            int pages = Math.max(1, (online.size() + 44) / 45);
            int current = Math.max(0, Math.min(page, pages - 1));
            Menu menu = new Menu(6, this.plugin.lang().get(player, "paymenu-title", "%page%", String.valueOf(current + 1), "%pages%", String.valueOf(pages)));
            for (int i = 0; i < 45 && current * 45 + i < online.size(); i++) {
                Player target = online.get(current * 45 + i);
                String name = target.getName();
                menu.set(i, Menu.head(target.getUniqueId(), "§e" + name, List.of(this.plugin.lang().get(player, "paymenu-head-lore"))),
                        click -> this.openAmounts(click.player(), name, target.getUniqueId(), fixed, 0));
            }
            if (current > 0) {
                menu.set(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-previous"), List.of()), click -> this.openPlayers(click.player(), fixed, current - 1));
            }
            menu.set(49, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "paymenu-close"), List.of()), click -> click.player().closeInventory());
            if (current < pages - 1) {
                menu.set(53, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-next"), List.of()), click -> this.openPlayers(click.player(), fixed, current + 1));
            }
            menu.open(player);
        });
    }

    /** Меню суммы для выбранного игрока. / Amount menu for the chosen player. */
    public void openAmounts(Player player, String targetName, java.util.UUID targetId, Currency fixed, int currencyIndex) {
        this.plugin.tasks().player(player, () -> {
            List<Currency> currencies = this.currencies(player, fixed);
            Currency currency = currencies.get(Math.floorMod(currencyIndex, currencies.size()));
            String group = this.plugin.service().groupOf(player.getUniqueId());
            BigDecimal balance = this.plugin.service().accounts().balance(player.getUniqueId(), currency, group);
            Menu menu = new Menu(3, this.plugin.lang().get(player, "paymenu-amount-title", "%player%", targetName));
            menu.set(4, Menu.head(targetId, "§e" + targetName, List.of(this.plugin.lang().get(player, "paymenu-balance", "%balance%", currency.format(balance)))), null);
            List<String> amounts = this.config.isList("amounts") ? this.config.getStringList("amounts") : List.of("10", "100", "1000", "10000", "100000");
            int[] slots = {10, 11, 12, 13, 14, 15, 16};
            int index = 0;
            for (String text : amounts) {
                BigDecimal amount = Money.parse(text);
                if (amount == null || amount.signum() <= 0 || index >= slots.length) {
                    continue;
                }
                BigDecimal value = currency.scale(amount);
                boolean affordable = balance.compareTo(value) >= 0;
                menu.set(slots[index++], Menu.item(affordable ? Material.GOLD_NUGGET : Material.GRAY_DYE, (affordable ? "§a" : "§7") + currency.format(value),
                        List.of(this.plugin.lang().get(player, affordable ? "paymenu-amount-lore" : "paymenu-amount-short"))),
                        click -> this.confirm(click.player(), targetName, value, currency));
            }
            menu.set(22, Menu.item(Material.NAME_TAG, this.plugin.lang().get(player, "paymenu-custom"), List.of(this.plugin.lang().get(player, "paymenu-custom-lore"))),
                    click -> {
                        this.plugin.tasks().playerLater(click.player(), click.player()::closeInventory, 1L);
                        this.plugin.extras().chatInput().ask(click.player(), "paymenu-type-amount",
                                text -> this.confirm(click.player(), targetName, text, currency), "%player%", targetName, "%currency%", currency.namePlural());
                    });
            menu.set(18, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.openPlayers(click.player(), fixed, 0));
            if (currencies.size() > 1) {
                menu.set(26, Menu.item(Menu.material(currency.icon(), Material.SUNFLOWER), this.plugin.lang().get(player, "paymenu-currency", "%currency%", currency.namePlural()),
                        List.of(this.plugin.lang().get(player, "paymenu-currency-lore"))),
                        click -> this.openAmounts(click.player(), targetName, targetId, fixed, currencyIndex + 1));
            }
            menu.open(player);
        });
    }

    private void confirm(Player player, String targetName, BigDecimal amount, Currency currency) {
        this.confirm(player, targetName, amount.toPlainString(), currency);
    }

    private void confirm(Player player, String targetName, String amountText, Currency currency) {
        BigDecimal value = Money.parse(amountText);
        if (value == null || currency.scale(value).signum() <= 0) {
            this.send(player, "invalid-amount", "%input%", amountText);
            return;
        }
        BigDecimal amount = currency.scale(value);
        ConfirmMenu.open(this.plugin, player, this.plugin.lang().get(player, "pay-confirm", "%amount%", currency.format(amount), "%player%", targetName),
                () -> this.plugin.tasks().player(player, () -> PayCommand.pay(this.plugin, player, targetName, amount.toPlainString(), currency, true)));
    }
}

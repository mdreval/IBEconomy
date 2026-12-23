package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.RemoteConsoleCommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Пополнение донат-валюты с сайта: сайт (Tebex, EasyDonate, свой) выполняет консольную команду
 * /ibtopup <игрок> <сумма> [номер-платежа]. Обычные игроки её вызвать не могут.
 * Donation currency top-up from a website: the site runs the console command
 * /ibtopup <player> <amount> [payment-id]. Ordinary players can't use it.
 */
public final class Donations extends Feature {
    private final TreeMap<BigDecimal, BigDecimal> bonus = new TreeMap<>();

    public Donations(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "donations";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected void reloaded() {
        this.bonus.clear();
        ConfigurationSection section = this.config.getConfigurationSection("bonus");
        if (section != null) {
            for (String key : section.getKeys(false)) {
                BigDecimal from = Money.parse(key);
                BigDecimal percent = Money.parse(section.getString(key, "0"));
                if (from != null && percent != null && percent.signum() > 0) {
                    this.bonus.put(from, percent);
                }
            }
        }
    }

    /** Донат-валюта: currency из раздела; пусто — первая валюта, не основная. / Donation currency. */
    Currency donationCurrency() {
        String id = this.config.getString("currency", "rubies");
        Currency currency = id == null || id.isBlank() ? null : this.plugin.service().currencyManager().get(id);
        if (currency != null) {
            return currency;
        }
        for (Currency other : this.plugin.service().currencyManager().all()) {
            if (!other.equals(this.plugin.service().currencyManager().primary())) {
                return other;
            }
        }
        return this.plugin.service().currencyManager().primary();
    }

    /** Бонус к пополнению по порогам bonus. / Top-up bonus by the bonus thresholds. */
    BigDecimal bonusFor(BigDecimal amount) {
        Map.Entry<BigDecimal, BigDecimal> entry = this.bonus.floorEntry(amount);
        if (entry == null) {
            return BigDecimal.ZERO;
        }
        return amount.multiply(entry.getValue()).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN);
    }

    /** Кто может пополнять: консоль/RCON; игрок — только при console-only: false и праве. / Who may top up. */
    boolean allowed(CommandSender sender) {
        if (sender instanceof ConsoleCommandSender || sender instanceof RemoteConsoleCommandSender) {
            return true;
        }
        if (sender instanceof Player) {
            return !this.config.getBoolean("console-only", true) && sender.hasPermission("ibeconomy.topup");
        }
        // командные блоки и прочее — только с правом / command blocks etc. — only with the permission
        return !this.config.getBoolean("console-only", true) && sender.hasPermission("ibeconomy.topup");
    }

    @Override
    public List<BaseCommand> commands() {
        Donations feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("ibtopup"), this.commandAliases(List.of("ibdonate")), null) {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!feature.allowed(sender)) {
                    this.send(sender, feature.config.getBoolean("console-only", true) ? "topup-console-only" : "no-permission");
                    return;
                }
                if (args.length < 2) {
                    this.send(sender, "topup-usage", "%label%", label);
                    return;
                }
                Currency currency = feature.donationCurrency();
                int next = 2;
                if (args.length > 2) {
                    Currency asked = feature.plugin.service().currencyManager().get(args[2]);
                    if (asked != null) {
                        currency = asked;
                        next = 3;
                    }
                }
                BigDecimal amount = this.amount(sender, currency, args[1]);
                if (amount == null) {
                    return;
                }
                String order = args.length > next ? args[next] : null;
                if (order != null && order.toLowerCase(Locale.ROOT).startsWith("order:")) {
                    order = order.substring(6);
                }
                feature.topUp(sender, args[0], currency, amount, order);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (!feature.allowed(sender)) {
                    return List.of();
                }
                if (args.length == 1) {
                    return players();
                }
                if (args.length == 2) {
                    return List.of("100", "500", "1000");
                }
                if (args.length == 3) {
                    List<String> ids = new ArrayList<>();
                    feature.plugin.service().currencyManager().all().forEach(currency -> ids.add(currency.id()));
                    return ids;
                }
                return List.of();
            }
        });
    }

    void topUp(CommandSender sender, String playerName, Currency currency, BigDecimal amount, String order) {
        String actor = sender.getName();
        this.plugin.tasks().async(() -> {
            EcoService service = this.plugin.service();
            EcoService.OfflineTarget target = service.find(playerName);
            if (target == null) {
                this.plugin.lang().send(sender, "player-not-found", "%player%", playerName);
                return;
            }
            if (order != null && !order.isBlank()) {
                try {
                    if (!this.storage().claimOrder(currency.id() + ":" + order)) {
                        this.plugin.lang().send(sender, "order-duplicate", "%order%", order);
                        return;
                    }
                } catch (java.sql.SQLException exception) {
                    this.plugin.lang().send(sender, "error", "%error%", exception.getMessage());
                    return;
                }
            }
            BigDecimal extra = currency.scale(this.bonusFor(amount));
            BigDecimal total = amount.add(extra);
            String group = service.groupOf(target.uuid());
            EconomyResult result = service.accounts().deposit(target.uuid(), currency, group, total, TxType.DONATE, actor, null,
                    order == null ? "top-up " + actor : "order " + order);
            if (!result.success()) {
                com.igrobar.ibeconomy.command.Messages.result(this.plugin, sender, result, currency);
                return;
            }
            String formatted = currency.format(total);
            String bonusText = extra.signum() > 0 ? currency.format(extra) : "";
            this.plugin.lang().send(sender, "topup-done", "%player%", target.name(), "%amount%", formatted, "%balance%", currency.format(result.balance()));
            this.tell(target.uuid(), extra.signum() > 0 ? "topup-received-bonus" : "topup-received", "%amount%", formatted, "%bonus%", bonusText,
                    "%balance%", currency.format(result.balance()));
            if (this.config.getBoolean("broadcast", false)) {
                for (Player online : Bukkit.getOnlinePlayers()) {
                    if (!online.getUniqueId().equals(target.uuid())) {
                        this.send(online, "topup-broadcast", "%player%", target.name(), "%amount%", formatted);
                    }
                }
                if (this.network() != null) {
                    this.network().announce(null, "topup-broadcast", "%player%", target.name(), "%amount%", formatted);
                }
            }
            this.plugin.notify(IBEconomy.Notice.DONATION, "💎 " + this.plugin.lang().server("topup-notice", "%player%", target.name(),
                    "%amount%", com.igrobar.ibeconomy.util.Text.strip(formatted)) + (order == null ? "" : " #" + order));
            this.plugin.audit("top-up " + actor + " -> " + target.name() + " " + currency.id() + " " + total.toPlainString()
                    + (order == null ? "" : " order " + order));
        });
    }
}

package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Обмен валют по курсу из config.yml (exchange.rates: "rubies-dollars: 100" = 1 рубин → 100 долларов).
 * Разрешены только указанные направления.
 */
public final class Exchange {
    private final IBEconomy plugin;

    public Exchange(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private BigDecimal rate(Currency from, Currency to) {
        String value = this.plugin.settings().exchangeRates.get(from.id() + "-" + to.id());
        return value == null ? null : Money.parse(value);
    }

    public BaseCommand command(String name, List<String> aliases) {
        Exchange exchange = this;
        return new BaseCommand(this.plugin, name, aliases, "ibeconomy.exchange") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length < 3) {
                    this.send(sender, "exchange-rates-header");
                    for (Map.Entry<String, String> entry : this.plugin.settings().exchangeRates.entrySet()) {
                        String[] pair = entry.getKey().split("-", 2);
                        Currency from = this.plugin.service().currencyManager().get(pair[0]);
                        Currency to = pair.length > 1 ? this.plugin.service().currencyManager().get(pair[1]) : null;
                        if (from != null && to != null) {
                            this.raw(sender, "exchange-rate-line", "%from%", from.format(BigDecimal.ONE), "%to%", to.format(Money.parse(entry.getValue())));
                        }
                    }
                    this.raw(sender, "usage-exchange", "%label%", label, "%fee%", this.plugin.settings().exchangeFeePercent);
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (this.plugin.guard() != null && this.plugin.guard().blocked(player)) {
                    return;
                }
                var currencies = this.plugin.service().currencyManager();
                Currency from = currencies.get(args[0]);
                Currency to = currencies.get(args[1]);
                if (from == null || to == null || !this.canUse(sender, from) || !this.canUse(sender, to)) {
                    this.send(sender, "unknown-currency", "%input%", from == null ? args[0] : args[1], "%currencies%", String.join(", ", this.currencyIds(sender)));
                    return;
                }
                BigDecimal rate = exchange.rate(from, to);
                if (rate == null || rate.signum() <= 0) {
                    this.send(sender, "exchange-not-allowed", "%from%", from.namePlural(), "%to%", to.namePlural());
                    return;
                }
                BigDecimal amount = this.amount(sender, from, args[2]);
                if (amount == null) {
                    return;
                }
                BigDecimal fee = Money.parse(this.plugin.settings().exchangeFeePercent);
                BigDecimal gross = amount.multiply(rate);
                BigDecimal feeAmount = fee == null ? BigDecimal.ZERO : gross.multiply(fee).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN);
                BigDecimal result = to.scale(gross.subtract(feeAmount));
                if (result.signum() <= 0) {
                    this.send(sender, "invalid-amount", "%input%", args[2]);
                    return;
                }
                this.async(() -> {
                    var accounts = this.plugin.service().accounts();
                    String group = this.plugin.service().groupOf(player.getUniqueId());
                    EconomyResult taken = accounts.withdraw(player.getUniqueId(), from, group, amount, TxType.EXCHANGE_OUT, player.getName(), null, "exchange to " + to.id());
                    if (!taken.success()) {
                        this.send(sender, "result-not-enough", "%balance%", from.format(taken.balance()));
                        return;
                    }
                    EconomyResult given = accounts.deposit(player.getUniqueId(), to, group, result, TxType.EXCHANGE_IN, player.getName(), null, "exchange from " + from.id());
                    if (!given.success()) {
                        accounts.deposit(player.getUniqueId(), from, group, amount, TxType.DEPOSIT, "refund", null, "exchange failed");
                        this.send(sender, "result-limit", "%max%", to.maxBalance() == null ? "-" : to.format(to.maxBalance()));
                        return;
                    }
                    if (this.plugin.extras() != null) {
                        this.plugin.extras().treasury().collect("exchange-fee", to, to.storageGroup(group), to.scale(feeAmount), "exchange fee " + player.getName());
                    }
                    this.send(sender, "exchange-done", "%from%", from.format(amount), "%to%", to.format(result), "%fee%", to.format(to.scale(feeAmount)));
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> ids = new ArrayList<>();
                if (args.length <= 2) {
                    ids.addAll(this.currencyIds(sender));
                }
                return ids;
            }
        };
    }
}

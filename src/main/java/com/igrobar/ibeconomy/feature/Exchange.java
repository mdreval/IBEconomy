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

    /** Карты, куда можно зачислить валюту (все карты, кроме no-income-maps). / Maps the currency can be credited to. */
    List<String> creditMaps(Currency to) {
        List<String> maps = new ArrayList<>();
        List<String> source = new ArrayList<>();
        for (String entry : this.plugin.getConfig().getStringList("exchange.credit-maps")) {
            if (entry != null && !entry.isBlank()) {
                String resolved = this.plugin.service().groups().resolve(entry.trim());
                source.add(resolved == null ? entry.trim() : resolved);
            }
        }
        if (source.isEmpty()) {
            source.addAll(this.plugin.service().groups().asMap().keySet());
        }
        for (String group : source) {
            if (!this.plugin.noIncome(to, to.storageGroup(group)) && !maps.contains(group)) {
                maps.add(group);
            }
        }
        return maps;
    }

    List<String> shortNames(List<String> groups) {
        List<String> out = new ArrayList<>();
        for (String group : groups) {
            out.add(group.endsWith("_group") ? group.substring(0, group.length() - "_group".length()) : group);
        }
        return out;
    }

    /** В хабе: кнопки карт в чате, клик повторяет обмен с картой. / In the hub: map buttons in chat, a click repeats the exchange with the map. */
    void offerMaps(Player player, String label, String[] args, Currency to) {
        List<String> maps = this.creditMaps(to);
        if (maps.isEmpty()) {
            this.plugin.noIncome(player, to, to.storageGroup(this.plugin.service().groupOf(player.getUniqueId())));
            return;
        }
        this.plugin.lang().send(player, "exchange-choose-map", "%to%", to.namePlural(),
                "%map%", this.plugin.groupDisplayName(this.plugin.service().groupOf(player.getUniqueId()), player));
        List<net.md_5.bungee.api.chat.BaseComponent> line = new ArrayList<>();
        for (String map : maps) {
            if (!line.isEmpty()) {
                line.add(new net.md_5.bungee.api.chat.TextComponent(" "));
            }
            String name = this.plugin.groupDisplayName(map, player);
            net.md_5.bungee.api.chat.TextComponent button = new net.md_5.bungee.api.chat.TextComponent(
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(player, "daily-map-button", "%map%", name)));
            String command = "/" + label + " " + args[0] + " " + args[1] + " " + args[2] + " " + this.shortNames(List.of(map)).get(0);
            button.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, command));
            button.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                    new net.md_5.bungee.api.chat.hover.content.Text(this.plugin.lang().get(player, "exchange-map-hover", "%map%", name))));
            line.add(button);
        }
        player.spigot().sendMessage(line.toArray(new net.md_5.bungee.api.chat.BaseComponent[0]));
    }

    public BaseCommand command(String name, List<String> aliases) {
        Exchange exchange = this;
        return new BaseCommand(this.plugin, name, aliases, "ibeconomy.exchange") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length == 0 && com.igrobar.ibeconomy.extra.Windows.show(this.plugin, sender, "exchange", "")) {
                    return; // 1.5.7
                }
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
                // Куда зачислить: 4-й аргумент — карта. В хабе (no-income-maps) доллары не начисляются — игрок выбирает карту в чате.
                // Where to credit: the 4th argument is a map. In the hub (no-income-maps) dollars aren't credited — the player picks a map in chat.
                String here = this.plugin.service().groupOf(player.getUniqueId());
                String target = here;
                if (args.length >= 4) {
                    target = this.plugin.service().groups().resolve(args[3]);
                    if (target == null) {
                        this.send(sender, "unknown-map", "%input%", args[3], "%maps%", String.join(", ", exchange.shortNames(exchange.creditMaps(to))));
                        return;
                    }
                    if (this.plugin.noIncome(player, to, to.storageGroup(target))) {
                        return;
                    }
                    // 1.5.0: обе валюты «по картам» — деньги одной карты на другую не уходят / both currencies are per map — money stays on its map
                    if (from.perWorldGroup() && to.perWorldGroup() && !target.equalsIgnoreCase(here)) {
                        this.send(sender, "exchange-same-map", "%map%", this.plugin.groupDisplayName(here, sender));
                        return;
                    }
                    if (to.perWorldGroup() && !target.equalsIgnoreCase(here) && !exchange.creditMaps(to).contains(target)) {
                        this.send(sender, "unknown-map", "%input%", args[3], "%maps%", String.join(", ", exchange.shortNames(exchange.creditMaps(to))));
                        return;
                    }
                } else if (this.plugin.noIncome(to, to.storageGroup(here))) {
                    if (from.perWorldGroup()) {
                        this.plugin.noIncome(player, to, to.storageGroup(here));
                        return;
                    }
                    exchange.offerMaps(player, label, args, to);
                    return;
                }
                String credit = target;
                this.async(() -> {
                    var accounts = this.plugin.service().accounts();
                    String group = here;
                    EconomyResult taken = accounts.withdraw(player.getUniqueId(), from, group, amount, TxType.EXCHANGE_OUT, player.getName(), null, "exchange to " + to.id());
                    if (!taken.success()) {
                        this.send(sender, "result-not-enough", "%balance%", from.format(taken.balance()));
                        return;
                    }
                    EconomyResult given = accounts.deposit(player.getUniqueId(), to, credit, result, TxType.EXCHANGE_IN, player.getName(), null, "exchange from " + from.id());
                    if (!given.success()) {
                        accounts.deposit(player.getUniqueId(), from, group, amount, TxType.DEPOSIT, "refund", null, "exchange failed");
                        this.send(sender, "result-limit", "%max%", to.maxBalance() == null ? "-" : to.format(to.maxBalance()));
                        return;
                    }
                    if (this.plugin.extras() != null) {
                        this.plugin.extras().treasury().collect("exchange-fee", to, to.storageGroup(credit), to.scale(feeAmount), "exchange fee " + player.getName());
                    }
                    this.send(sender, "exchange-done", "%from%", from.format(amount), "%to%", to.format(result), "%fee%", to.format(to.scale(feeAmount)));
                    if (to.perWorldGroup() && !credit.equalsIgnoreCase(here)) {
                        this.send(sender, "exchange-done-map", "%map%", this.plugin.groupDisplayName(credit, sender));
                    }
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> ids = new ArrayList<>();
                if (args.length <= 2) {
                    ids.addAll(this.currencyIds(sender));
                } else if (args.length == 4) {
                    Currency to = this.plugin.service().currencyManager().get(args[1]);
                    if (to != null && to.perWorldGroup()) {
                        ids.addAll(exchange.shortNames(exchange.creditMaps(to)));
                    }
                }
                return ids;
            }
        };
    }
}

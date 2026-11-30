package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Своя команда валюты, например /rubies: баланс, pay, top и админские give/take/set/reset/history.
 * A currency's own command, e.g. /rubies.
 */
public final class CurrencyCommand extends BaseCommand {
    private final Currency currency;
    private final BalanceCommand balance;

    public CurrencyCommand(IBEconomy plugin, Currency currency) {
        super(plugin, currency.command(), currency.commandAliases(), null);
        this.currency = currency;
        this.balance = new BalanceCommand(plugin, currency.command(), List.of(), currency);
    }

    @Override
    protected void run(CommandSender sender, String label, String[] args) {
        if (!this.canUse(sender, this.currency)) {
            this.send(sender, "no-permission");
            return;
        }
        if (args.length == 0) {
            this.balance.execute(sender, label, args);
            return;
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        String[] rest = Arrays.copyOfRange(args, 1, args.length);
        switch (action) {
            case "pay" -> {
                if (!sender.hasPermission("ibeconomy.pay")) {
                    this.send(sender, "no-permission");
                } else if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                } else if (rest.length < 2) {
                    this.send(sender, "usage-currency-pay", "%label%", label);
                } else {
                    if (rest[0].equals("*")) {
                        PayCommand.payAll(this.plugin, player, rest[1], this.currency);
                    } else {
                        PayCommand.pay(this.plugin, player, rest[0], rest[1], this.currency, false);
                    }
                }
            }
            case "top", "baltop" -> {
                if (!sender.hasPermission("ibeconomy.baltop")) {
                    this.send(sender, "no-permission");
                } else {
                    BaltopCommand.show(this.plugin, sender, rest, this.currency);
                }
            }
            case "give", "add", "take", "remove", "set", "reset", "history" -> {
                if (!sender.hasPermission("ibeconomy.eco") && !(action.equals("history") && sender.hasPermission("ibeconomy.eco.history"))) {
                    this.send(sender, "no-permission");
                } else {
                    EcoCommand.execute(this.plugin, sender, label, args, this.currency);
                }
            }
            case "help" -> this.send(sender, "currency-help", "%label%", label, "%currency%", this.currency.namePlural());
            default -> this.balance.execute(sender, label, args);
        }
    }

    @Override
    protected List<String> complete(CommandSender sender, String[] args) {
        if (args.length == 1) {
            List<String> options = new ArrayList<>(List.of("pay", "top", "help"));
            if (sender.hasPermission("ibeconomy.eco")) {
                options.addAll(List.of("give", "take", "set", "reset", "history"));
            }
            if (sender.hasPermission("ibeconomy.balance.others")) {
                options.addAll(players());
            }
            return options;
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        if (action.equals("pay")) {
            return args.length == 2 ? players() : List.of();
        }
        if (action.equals("top")) {
            return this.plugin.service().groups().names();
        }
        if (sender.hasPermission("ibeconomy.eco")) {
            return EcoCommand.completeEco(this.plugin, sender, args, this.currency);
        }
        return List.of();
    }
}

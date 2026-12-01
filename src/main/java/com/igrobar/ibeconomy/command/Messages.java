package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.currency.Currency;
import org.bukkit.command.CommandSender;

/** Сообщения об ошибках операций. / Messages for failed operations. */
public final class Messages {
    private Messages() {
    }

    public static void result(IBEconomy plugin, CommandSender sender, EconomyResult result, Currency currency) {
        switch (result.status()) {
            case NOT_ENOUGH -> plugin.lang().send(sender, "result-not-enough", "%balance%", currency.format(result.balance()));
            case LIMIT_REACHED -> plugin.lang().send(sender, "result-limit",
                    "%max%", currency.maxBalance() == null ? "-" : currency.format(currency.maxBalance()));
            case CANCELLED -> plugin.lang().send(sender, "result-cancelled");
            case INVALID_AMOUNT -> plugin.lang().send(sender, "invalid-amount", "%input%", result.amount().toPlainString());
            case SAME_ACCOUNT -> plugin.lang().send(sender, "pay-self");
            default -> plugin.lang().send(sender, "result-failed", "%error%", String.valueOf(result.detail()));
        }
    }
}

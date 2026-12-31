package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

/** Вывод истории операций текстом. / Prints the transaction history as text. */
final class History {
    static final int PER_PAGE = 10;

    private History() {
    }

    /** Вызывать в фоне. / Call in background. */
    static void print(IBEconomy plugin, CommandSender sender, UUID uuid, String name, Currency filter, int page) {
        plugin.service().accounts().flush();
        List<Rows.TxEntry> rows;
        try {
            rows = plugin.service().accounts().storage().historyWithIds(uuid, filter == null ? null : filter.id(), PER_PAGE, (page - 1) * PER_PAGE);
        } catch (SQLException exception) {
            plugin.lang().send(sender, "error", "%error%", exception.getMessage());
            return;
        }
        plugin.lang().send(sender, "history-header", "%player%", name, "%page%", String.valueOf(page));
        if (rows.isEmpty()) {
            plugin.lang().sendRaw(sender, "history-empty");
            return;
        }
        SimpleDateFormat format = new SimpleDateFormat("dd.MM HH:mm");
        boolean undo = sender.hasPermission("ibeconomy.eco.undo") && plugin.extras() != null && plugin.extras().undo().enabled();
        for (Rows.TxEntry entry : rows) {
            Rows.Transaction row = entry.tx();
            Currency currency = plugin.service().currencyManager().get(row.currency());
            String amount = currency == null ? row.amount().toPlainString() : currency.format(row.amount());
            String balance = currency == null ? row.balance().toPlainString() : currency.format(row.balance());
            String other = "";
            if (row.other() != null) {
                OfflinePlayer player = Bukkit.getOfflinePlayer(row.other());
                other = player.getName() == null ? row.other().toString().substring(0, 8) : player.getName();
            }
            Object[] placeholders = {"%time%", format.format(new Date(row.time())),
                    "%type%", plugin.lang().raw(plugin.lang().languageOf(sender), "tx-" + row.type().toLowerCase(java.util.Locale.ROOT)),
                    "%amount%", com.igrobar.ibeconomy.account.TxType.colored(row.type(), amount), "%balance%", balance, "%map%", plugin.groupDisplayName(row.group(), sender), "%id%", String.valueOf(entry.id()),
                    "%other%", other, "%reason%", row.reason() == null ? "" : row.reason()};
            if (undo && sender instanceof org.bukkit.entity.Player player) {
                // строка кликабельна: подставляет /eco undo <номер> в чат (не выполняет сразу)
                // the line is clickable: puts /eco undo <id> into the chat (does not run it)
                net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent(
                        net.md_5.bungee.api.chat.TextComponent.fromLegacyText(plugin.lang().get(sender, "history-line", placeholders)));
                line.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.SUGGEST_COMMAND, "/eco undo " + entry.id()));
                line.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                        new net.md_5.bungee.api.chat.hover.content.Text(plugin.lang().get(sender, "undo-hover", "%id%", String.valueOf(entry.id())))));
                plugin.tasks().player(player, () -> player.spigot().sendMessage(line));
            } else {
                plugin.lang().sendRaw(sender, "history-line", placeholders);
            }
        }
        if (undo && sender instanceof org.bukkit.entity.Player player) {
            plugin.tasks().player(player, () -> plugin.lang().sendRaw(player, "undo-hint"));
        } else if (undo) {
            plugin.lang().sendRaw(sender, "undo-hint");
        }
    }
}

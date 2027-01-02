package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * История операций текстом: одного игрока (/eco history) и всех сразу (/eco audit).
 * 1.6.2: в чате одна операция — одна строка без переноса, остальное — в подсказке при наведении.
 * The transaction history as text: of one player (/eco history) and of everyone (/eco audit).
 * 1.6.2: in the chat one operation is one line that doesn't wrap, the rest is in the hover.
 */
public final class History {
    static final int PER_PAGE = 10;
    /** Ширина чата по умолчанию в точках, с запасом. / The default chat width in pixels, with a margin. */
    private static final int WIDTH = 312;
    private static final Pattern TIME = Pattern.compile("(\\d{1,5})(m|h|d|w|м|ч|д|н)");

    private History() {
    }

    /** Вызывать в фоне. / Call in background. */
    static void print(IBEconomy plugin, CommandSender sender, UUID uuid, String name, Currency filter, String kind, int page) {
        boolean undo = sender.hasPermission("ibeconomy.eco.undo") && plugin.extras() != null && plugin.extras().undo().enabled();
        print(plugin, sender, uuid, name, filter, kind, page, undo, false, "/eco history " + name);
    }

    /** Своя история в чате (в фоне): без отмены и без имён админов. / One's own history in the chat (in background): no undo and no admin names. */
    public static void own(IBEconomy plugin, Player player, String command, Currency filter, String kind, int page) {
        print(plugin, player, player.getUniqueId(), player.getName(), filter, kind, page, false, true, "/" + command + " chat");
    }

    private static void print(IBEconomy plugin, CommandSender sender, UUID uuid, String name, Currency filter, String kind, int page, boolean undo, boolean own, String command) {
        plugin.service().accounts().flush();
        List<Rows.TxEntry> rows;
        try {
            rows = plugin.service().accounts().storage().historyWithIds(uuid, filter == null ? null : filter.id(), kind, 0, BigDecimal.ZERO, PER_PAGE + 1, (page - 1) * PER_PAGE);
        } catch (SQLException exception) {
            plugin.lang().send(sender, "error", "%error%", exception.getMessage());
            return;
        }
        plugin.lang().send(sender, "history-header", "%player%", name, "%page%", String.valueOf(page), "%filter%", plugin.lang().get(sender, "hf-" + kind));
        rows(plugin, sender, rows, undo, false, own);
        String tail = filter == null ? "" : " " + filter.id();
        buttons(plugin, sender, page, rows.size() > PER_PAGE, kind, (one, at) -> command + " " + one + " " + at + tail);
        if (own && !rows.isEmpty() && chat(sender)) {
            hint(plugin, sender, "history-hint-own");
        } else if (undo && !rows.isEmpty()) {
            hint(plugin, sender, chat(sender) ? "history-hint" : "undo-hint");
        }
    }

    // ------------------------------------------------------------------ /eco audit

    /** /eco audit [24h] [вид] [&gt;сумма] [валюта] [страница], /eco audit top [24h] [валюта]; порядок любой. / In any order. */
    static void audit(IBEconomy plugin, CommandSender sender, String[] args, Currency fixed) {
        long time = 86_400_000L;
        String shown = "24h";
        String kind = "all";
        BigDecimal least = BigDecimal.ZERO;
        Currency filter = fixed;
        int page = 1;
        boolean top = false;
        for (int i = 1; i < args.length; i++) {
            String arg = args[i].toLowerCase(Locale.ROOT);
            Matcher span = TIME.matcher(arg);
            Currency currency = plugin.service().currencyManager().get(arg);
            BigDecimal sum = arg.startsWith(">") ? com.igrobar.ibeconomy.util.Money.parse(arg.substring(1)) : null;
            if (arg.equals("top")) {
                top = true;
            } else if (span.matches()) {
                time = Long.parseLong(span.group(1)) * switch (span.group(2)) {
                    case "m", "м" -> 60_000L;
                    case "h", "ч" -> 3_600_000L;
                    case "w", "н" -> 604_800_000L;
                    default -> 86_400_000L;
                };
                shown = arg;
            } else if (currency != null) {
                filter = currency;
            } else if (TxType.KINDS.contains(arg)) {
                kind = arg;
            } else if (sum != null) {
                least = sum;
            } else if (arg.matches("\\d{1,6}")) {
                page = Math.max(1, Integer.parseInt(arg));
            } else {
                plugin.lang().send(sender, "audit-usage");
                return;
            }
        }
        plugin.service().accounts().flush();
        long since = System.currentTimeMillis() - time;
        if (top) {
            top(plugin, sender, filter == null ? plugin.service().currencyManager().primary() : filter, since, shown);
            return;
        }
        List<Rows.TxEntry> rows;
        try {
            rows = plugin.service().accounts().storage().historyWithIds(null, filter == null ? null : filter.id(), kind, since, least, PER_PAGE + 1, (page - 1) * PER_PAGE);
        } catch (SQLException exception) {
            plugin.lang().send(sender, "error", "%error%", exception.getMessage());
            return;
        }
        plugin.lang().send(sender, "audit-header", "%time%", shown, "%page%", String.valueOf(page), "%filter%", plugin.lang().get(sender, "hf-" + kind));
        rows(plugin, sender, rows, false, true, false);
        String tail = (least.signum() > 0 ? " >" + least.toPlainString() : "") + (filter == null ? "" : " " + filter.id());
        String span = shown;
        buttons(plugin, sender, page, rows.size() > PER_PAGE, kind, (one, at) -> "/eco audit " + span + " " + one + " " + at + tail);
        if (!rows.isEmpty() && chat(sender)) {
            hint(plugin, sender, "audit-hint");
        }
    }

    /** Кто больше всех получил от сервера. / Who has received the most from the server. */
    private static void top(IBEconomy plugin, CommandSender sender, Currency currency, long since, String shown) {
        List<Rows.Top> rows;
        try {
            rows = plugin.service().accounts().storage().receivedSince(currency.id(), since, PER_PAGE);
        } catch (SQLException exception) {
            plugin.lang().send(sender, "error", "%error%", exception.getMessage());
            return;
        }
        plugin.lang().send(sender, "audit-top-header", "%time%", shown, "%currency%", currency.namePlural());
        if (rows.isEmpty()) {
            plugin.lang().sendRaw(sender, "history-empty");
            return;
        }
        int place = 0;
        for (Rows.Top row : rows) {
            String name = who(plugin, row.uuid());
            line(plugin, sender, plugin.lang().get(sender, "audit-top-line", "%place%", String.valueOf(++place), "%player%", name, "%amount%", currency.format(row.balance())),
                    plugin.lang().get(sender, "audit-open", "%player%", name), ClickEvent.Action.RUN_COMMAND, "/eco history " + name + " " + currency.id());
        }
    }

    // ------------------------------------------------------------------ lines

    /** После строк: они идут через поток игрока. / After the lines: those go through the player's thread. */
    private static void hint(IBEconomy plugin, CommandSender sender, String key) {
        if (sender instanceof Player player) {
            plugin.tasks().player(player, () -> plugin.lang().sendRaw(player, key));
        } else {
            plugin.lang().sendRaw(sender, key);
        }
    }

    private interface Link {
        String to(String kind, int page);
    }

    /** Игрок Java: есть наведение и клик. У Bedrock и консоли — полная строка. / A Java player: hover and click work. Bedrock and the console get the full line. */
    private static boolean chat(CommandSender sender) {
        return sender instanceof Player player && !com.igrobar.ibeconomy.extra.BedrockMenus.bedrock(player.getUniqueId());
    }

    private static String who(IBEconomy plugin, UUID uuid) {
        if (uuid == null) {
            return "";
        }
        String name = plugin.service().nameOf(uuid);
        if (name == null || name.isBlank()) {
            OfflinePlayer player = Bukkit.getOfflinePlayer(uuid);
            name = player.getName();
        }
        return name == null ? uuid.toString().substring(0, 8) : name;
    }

    private static void rows(IBEconomy plugin, CommandSender sender, List<Rows.TxEntry> rows, boolean undo, boolean all, boolean own) {
        if (rows.isEmpty()) {
            plugin.lang().sendRaw(sender, "history-empty");
            return;
        }
        SimpleDateFormat format = new SimpleDateFormat("dd.MM HH:mm");
        SimpleDateFormat full = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
        for (Rows.TxEntry entry : rows.subList(0, Math.min(PER_PAGE, rows.size()))) {
            Rows.Transaction row = entry.tx();
            Currency currency = plugin.service().currencyManager().get(row.currency());
            String type = Text.strip(plugin.lang().raw(plugin.lang().languageOf(sender), "tx-" + row.type().toLowerCase(Locale.ROOT)));
            String amount = TxType.colored(row.type(), currency == null ? row.amount().toPlainString() : currency.format(row.amount()));
            String balance = currency == null ? row.balance().toPlainString() : currency.format(row.balance());
            String owner = all ? who(plugin, row.uuid()) : "";
            String other = who(plugin, row.other());
            String by = own || row.actor() == null ? "" : row.actor();
            // выдал или забрал админ — видно, кто / given or taken by an admin — it is seen by whom
            String from = !other.isEmpty() ? other : !by.isEmpty() && (row.type().startsWith("ADMIN_") || row.type().equals("UNDO")) ? by : "";
            if (!chat(sender)) {
                plugin.lang().sendRaw(sender, "history-line", "%time%", format.format(new Date(row.time())), "%type%", type, "%amount%", amount, "%balance%", balance,
                        "%map%", plugin.groupDisplayName(row.group(), sender), "%id%", String.valueOf(entry.id()), "%other%", all ? owner + (from.isEmpty() ? "" : " ← " + from) : from,
                        "%reason%", row.reason() == null ? "" : row.reason());
                continue;
            }
            String with = all ? owner + (from.isEmpty() ? "" : " ← " + from) : from;
            String hover = full(plugin.lang().get(sender, "history-hover", "%type%", type, "%amount%", amount, "%balance%", balance, "%time%", full.format(new Date(row.time())),
                    "%map%", plugin.groupDisplayName(row.group(), sender), "%other%", all || !other.isEmpty() ? dash(other) : "-", "%by%", dash(by), "%reason%", dash(row.reason()), "%id%", String.valueOf(entry.id())))
                    + (all ? "\n" + plugin.lang().get(sender, "audit-open", "%player%", owner) : undo ? "\n" + plugin.lang().get(sender, "undo-hover", "%id%", String.valueOf(entry.id())) : "");
            String line = fit(plugin, sender, format.format(new Date(row.time())), amount, currency == null ? amount : TxType.colored(row.type(), currency.formatShort(row.amount())), type, with,
                    all ? "" : balance, all || currency == null ? balance : currency.formatShort(row.balance()), all);
            line(plugin, sender, line, hover, all ? ClickEvent.Action.RUN_COMMAND : undo ? ClickEvent.Action.SUGGEST_COMMAND : null, all ? "/eco history " + owner : "/eco undo " + entry.id());
        }
    }

    /** Без строк, в которых пусто. / Without the lines that hold nothing. */
    private static String full(String hover) {
        return java.util.Arrays.stream(hover.split("\n")).filter(line -> !Text.strip(line).matches(".*[:：]\\s*-")).collect(java.util.stream.Collectors.joining("\n"));
    }

    private static String dash(String text) {
        return text == null || text.isBlank() ? "-" : text;
    }

    /**
     * Строка, которая влезает в чат: сначала уходит «с кем», потом баланс становится коротким, потом сумма, потом тип с многоточием.
     * A line that fits the chat: first "with whom" goes, then the balance gets short, then the amount, then the type gets an ellipsis.
     */
    private static String fit(IBEconomy plugin, CommandSender sender, String time, String amount, String amountShort, String type, String with, String balance, String balanceShort, boolean keepWith) {
        String line = row(plugin, sender, time, amount, type, with, balance);
        if (width(line) <= WIDTH) {
            return line;
        }
        String who = keepWith ? with : "";
        line = row(plugin, sender, time, amount, type, who, balance);
        if (width(line) > WIDTH && !balance.isEmpty()) {
            balance = balanceShort;
            line = row(plugin, sender, time, amount, type, who, balance);
        }
        if (width(line) > WIDTH) {
            amount = amountShort;
            line = row(plugin, sender, time, amount, type, who, balance);
        }
        for (int length = type.length() - 1; length >= 4 && width(line) > WIDTH; length--) {
            line = row(plugin, sender, time, amount, type.substring(0, length).trim() + "…", who, balance);
        }
        return line;
    }

    private static String row(IBEconomy plugin, CommandSender sender, String time, String amount, String type, String with, String balance) {
        return plugin.lang().get(sender, "history-row", "%time%", time, "%amount%", amount, "%type%", type, "%other%", with.isEmpty() ? "" : with + " ", "%balance%", balance);
    }

    /** Ширина строки в чате, в точках. / The width of a line in the chat, in pixels. */
    static int width(String text) {
        int width = 0;
        String plain = Text.strip(text);
        for (int i = 0; i < plain.length(); i++) {
            char c = plain.charAt(i);
            width += c > 0x2E80 ? 9 : "i!.,:;'|".indexOf(c) >= 0 ? 2 : c == 'l' || c == '`' ? 3 : " It[]\u00A0\u202F".indexOf(c) >= 0 ? 4 : "fk()<>{}\"".indexOf(c) >= 0 ? 5 : "@~…—ЖФШЩЫЮжмфшщыюДД".indexOf(c) >= 0 ? 7 : 6;
        }
        return width;
    }

    private static void line(IBEconomy plugin, CommandSender sender, String text, String hover, ClickEvent.Action action, String command) {
        if (!chat(sender)) {
            sender.sendMessage(text);
            return;
        }
        Player player = (Player) sender;
        TextComponent line = new TextComponent(TextComponent.fromLegacyText(text));
        if (action != null) {
            line.setClickEvent(new ClickEvent(action, command));
        }
        line.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new net.md_5.bungee.api.chat.hover.content.Text(hover)));
        plugin.tasks().player(player, () -> player.spigot().sendMessage(line));
    }

    /** Под строками: назад, вперёд и что показывать. / Under the lines: back, forward and what to show. */
    private static void buttons(IBEconomy plugin, CommandSender sender, int page, boolean more, String kind, Link link) {
        if (!chat(sender)) {
            return;
        }
        Player player = (Player) sender;
        List<TextComponent> all = new ArrayList<>();
        if (page > 1) {
            all.add(button(plugin.lang().get(sender, "history-back"), link.to(kind, page - 1)));
        }
        if (more) {
            all.add(button(plugin.lang().get(sender, "history-next"), link.to(kind, page + 1)));
        }
        String next = TxType.KINDS.get((TxType.KINDS.indexOf(kind) + 1) % TxType.KINDS.size());
        TextComponent show = button(plugin.lang().get(sender, "history-show", "%filter%", plugin.lang().get(sender, "hf-" + kind)), link.to(next, 1));
        show.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new net.md_5.bungee.api.chat.hover.content.Text(plugin.lang().get(sender, "history-show-next", "%filter%", plugin.lang().get(sender, "hf-" + next)))));
        all.add(show);
        TextComponent out = new TextComponent(" ");
        for (TextComponent one : all) {
            out.addExtra(one);
            out.addExtra("  ");
        }
        plugin.tasks().player(player, () -> player.spigot().sendMessage(out));
    }

    private static TextComponent button(String text, String command) {
        TextComponent button = new TextComponent(TextComponent.fromLegacyText(text));
        button.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command));
        return button;
    }
}

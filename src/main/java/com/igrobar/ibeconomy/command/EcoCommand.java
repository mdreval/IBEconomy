package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.command.CommandSender;

/**
 * /eco give|take|set &lt;игрок&gt; &lt;сумма&gt; [валюта] [карта], /eco reset &lt;игрок&gt; [валюта] [карта],
 * /eco history &lt;игрок&gt; [страница] [валюта]. Работает и для игроков не в сети.
 */
public final class EcoCommand extends BaseCommand {
    private final Currency fixed;

    public EcoCommand(IBEconomy plugin, String name, List<String> aliases, Currency fixed) {
        super(plugin, name, aliases, "ibeconomy.eco");
        this.fixed = fixed;
    }

    @Override
    protected void run(CommandSender sender, String label, String[] args) {
        if (args.length == 0 && sender instanceof org.bukkit.entity.Player player && sender.hasPermission("ibeconomy.admin") && this.plugin.extras() != null
                && this.plugin.getConfig().getBoolean("menu.windows", true)) {
            com.igrobar.ibeconomy.feature.AdminMenu.openPlayers(this.plugin, player); // 1.5.7: игроки кликом: баланс, выдать, снять / players by a click: balance, give, take
            return;
        }
        execute(this.plugin, sender, label, args, this.fixed);
    }

    static void execute(IBEconomy plugin, CommandSender sender, String label, String[] rawArgs, Currency fixed) {
        var lang = plugin.lang();
        // order:<номер> — защита от двойной выдачи доната (магазин может повторить команду).
        // order:<id> — protection against double delivery (a store may repeat the command).
        String order = null;
        List<String> cleaned = new ArrayList<>();
        for (String arg : rawArgs) {
            if (arg.toLowerCase(Locale.ROOT).startsWith("order:") && arg.length() > 6) {
                order = arg.substring(6);
            } else {
                cleaned.add(arg);
            }
        }
        if (cleaned.size() == 1 && cleaned.get(0).equalsIgnoreCase("stats")) {
            cleaned.add("1");
        }
        if (cleaned.size() == 1 && cleaned.get(0).equalsIgnoreCase("audit")) {
            cleaned.add("24h");
        }
        String[] args = cleaned.toArray(new String[0]);
        String orderId = order;
        if (args.length < 2) {
            lang.send(sender, "usage-eco", "%label%", label);
            return;
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        if (action.equals("undo")) {
            // /eco undo <номер операции из истории> / /eco undo <transaction id from the history>
            if (!sender.hasPermission("ibeconomy.eco.undo")) {
                lang.send(sender, "no-permission");
                return;
            }
            if (!plugin.extras().undo().enabled()) {
                lang.send(sender, "feature-disabled");
                return;
            }
            long id;
            try {
                id = Long.parseLong(args[1].replace("#", ""));
            } catch (NumberFormatException exception) {
                // /eco undo <игрок> — показать последние операции игрока с номерами
                // /eco undo <player> — show the player's latest operations with their numbers
                String input = args[1];
                plugin.tasks().async(() -> {
                    EcoService.OfflineTarget target = plugin.service().find(input);
                    if (target == null) {
                        lang.send(sender, "undo-not-found", "%id%", input);
                        lang.sendRaw(sender, "undo-hint");
                        return;
                    }
                    lang.send(sender, "undo-pick", "%player%", target.name());
                    History.print(plugin, sender, target.uuid(), target.name(), null, "all", 1);
                });
                return;
            }
            plugin.tasks().async(() -> plugin.extras().undo().undo(sender, id));
            return;
        }
        if (action.equals("stats")) {
            if (!sender.hasPermission("ibeconomy.eco.stats")) {
                lang.send(sender, "no-permission");
                return;
            }
            if (!plugin.extras().stats().enabled()) {
                lang.send(sender, "feature-disabled");
                return;
            }
            int days = 1;
            try {
                days = Math.max(1, Math.min(365, Integer.parseInt(args[1])));
            } catch (NumberFormatException ignored) {
                // по умолчанию сутки / one day by default
            }
            int chosen = days;
            plugin.tasks().async(() -> plugin.extras().stats().print(sender, chosen));
            return;
        }
        if (action.equals("audit")) { // 1.6.2: операции всех игроков / operations of every player
            if (!sender.hasPermission("ibeconomy.eco.audit")) {
                lang.send(sender, "no-permission");
                return;
            }
            plugin.tasks().async(() -> History.audit(plugin, sender, args, fixed));
            return;
        }
        if (action.equals("history")) {
            if (!sender.hasPermission("ibeconomy.eco.history") && !sender.hasPermission("ibeconomy.eco")) {
                lang.send(sender, "no-permission");
                return;
            }
            int page = 1;
            String kind = "all";
            Currency filter = fixed;
            for (int i = 2; i < args.length; i++) {
                try {
                    page = Math.max(1, Integer.parseInt(args[i]));
                } catch (NumberFormatException exception) {
                    Currency currency = plugin.service().currencyManager().get(args[i]);
                    if (currency != null) {
                        filter = currency;
                    } else if (com.igrobar.ibeconomy.account.TxType.KINDS.contains(args[i].toLowerCase(Locale.ROOT))) {
                        kind = args[i].toLowerCase(Locale.ROOT);
                    }
                }
            }
            String chosenKind = kind;
            int chosenPage = page;
            Currency chosenFilter = filter;
            plugin.tasks().async(() -> {
                EcoService.OfflineTarget target = plugin.service().find(args[1]);
                if (target == null) {
                    lang.send(sender, "player-not-found", "%player%", args[1]);
                    return;
                }
                History.print(plugin, sender, target.uuid(), target.name(), chosenFilter, chosenKind, chosenPage);
            });
            return;
        }
        boolean reset = action.equals("reset");
        if (!List.of("give", "add", "take", "remove", "set", "reset").contains(action)) {
            lang.send(sender, "usage-eco", "%label%", label);
            return;
        }
        if (!reset && args.length < 3) {
            lang.send(sender, "usage-eco", "%label%", label);
            return;
        }
        int next = reset ? 2 : 3;
        Currency currency = fixed;
        if (currency == null) {
            currency = plugin.service().currencyManager().primary();
            if (args.length > next) {
                Currency asked = plugin.service().currencyManager().get(args[next]);
                if (asked != null) {
                    currency = asked;
                    next++;
                }
            }
        }
        String groupInput = args.length > next ? args[next] : null;
        String group = null;
        if (groupInput != null) {
            group = plugin.service().groups().resolve(groupInput);
            if (group == null && !groupInput.equalsIgnoreCase(Currency.GLOBAL_GROUP)) {
                lang.send(sender, "unknown-map", "%input%", groupInput, "%maps%", String.join(", ", plugin.service().groups().names()));
                return;
            }
        }
        BigDecimal amount = null;
        if (!reset) {
            BigDecimal parsed = com.igrobar.ibeconomy.util.Money.parse(args[2]);
            if (parsed == null || (!action.equals("set") && currency.scale(parsed).signum() <= 0)) {
                lang.send(sender, "invalid-amount", "%input%", args[2]);
                return;
            }
            amount = currency.scale(parsed);
        }
        Currency chosen = currency;
        BigDecimal chosenAmount = amount;
        String chosenGroup = group;
        String actor = sender.getName();
        plugin.tasks().async(() -> {
            EcoService service = plugin.service();
            EcoService.OfflineTarget target = service.find(args[1]);
            if (target == null) {
                lang.send(sender, "player-not-found", "%player%", args[1]);
                return;
            }
            if (orderId != null) {
                try {
                    if (!service.accounts().storage().claimOrder(chosen.id() + ":" + orderId)) {
                        lang.send(sender, "order-duplicate", "%order%", orderId);
                        return;
                    }
                } catch (java.sql.SQLException exception) {
                    lang.send(sender, "error", "%error%", exception.getMessage());
                    return;
                }
            }
            String worldGroup = chosenGroup == null ? service.groupOf(target.uuid()) : chosenGroup;
            BigDecimal before = service.accounts().balance(target.uuid(), chosen, worldGroup);
            EconomyResult result = switch (action) {
                case "give", "add" -> service.accounts().deposit(target.uuid(), chosen, worldGroup, chosenAmount,
                        orderId != null ? TxType.DONATE : TxType.ADMIN_GIVE, actor, null, orderId != null ? "order " + orderId : "admin " + actor);
                case "take", "remove" -> service.accounts().withdraw(target.uuid(), chosen, worldGroup, chosenAmount, TxType.ADMIN_TAKE, actor, null, "admin " + actor);
                case "set" -> service.accounts().set(target.uuid(), chosen, worldGroup, chosenAmount, TxType.ADMIN_SET, actor, "admin " + actor);
                default -> service.accounts().set(target.uuid(), chosen, worldGroup,
                        chosen.startingBalance(chosen.storageGroup(worldGroup)), TxType.ADMIN_SET, actor, "admin reset " + actor);
            };
            if (!result.success()) {
                Messages.result(plugin, sender, result, chosen);
                return;
            }
            String map = chosen.perWorldGroup() ? plugin.groupDisplayName(chosen.storageGroup(worldGroup), sender) : "-";
            lang.send(sender, "eco-done", "%player%", target.name(), "%currency%", chosen.namePlural(), "%map%", map,
                    "%before%", chosen.format(before), "%after%", chosen.format(result.balance()));
            plugin.audit(actor + " " + action + " " + target.name() + " " + chosen.id() + "/" + chosen.storageGroup(worldGroup)
                    + " " + (chosenAmount == null ? "" : chosenAmount.toPlainString()) + " (" + before.toPlainString() + " -> " + result.balance().toPlainString() + ")");
        });
    }

    @Override
    protected List<String> complete(CommandSender sender, String[] args) {
        return completeEco(this.plugin, sender, args, this.fixed);
    }

    static List<String> completeEco(IBEconomy plugin, CommandSender sender, String[] args, Currency fixed) {
        if (args.length == 1) {
            return List.of("give", "take", "set", "reset", "history", "audit", "undo", "stats");
        }
        if (args.length >= 2 && args[0].equalsIgnoreCase("audit")) {
            List<String> all = new ArrayList<>(List.of("1h", "24h", "7d", "30d", "top", ">100000"));
            all.addAll(com.igrobar.ibeconomy.account.TxType.KINDS);
            all.addAll(plugin.service().currencyManager().ids());
            return all;
        }
        if (args.length >= 3 && args[0].equalsIgnoreCase("history")) {
            List<String> all = new ArrayList<>(com.igrobar.ibeconomy.account.TxType.KINDS);
            all.addAll(plugin.service().currencyManager().ids());
            return all;
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("stats")) {
            return List.of("1", "7", "30");
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("undo")) {
            return players();
        }
        if (args.length == 2) {
            return players();
        }
        boolean reset = args[0].equalsIgnoreCase("reset");
        int currencyIndex = reset ? 3 : 4;
        List<String> options = new ArrayList<>();
        if (args.length == 3 && !reset && !args[0].equalsIgnoreCase("history")) {
            options.addAll(List.of("100", "1000", "10k"));
        } else if (args.length == currencyIndex && fixed == null) {
            options.addAll(plugin.service().currencyManager().ids());
            options.addAll(plugin.service().groups().names());
        } else if (args.length >= currencyIndex) {
            options.addAll(plugin.service().groups().names());
        }
        return options;
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Перевод своих денег с одной карты на другую по маршрутам из config.yml с комиссией (она идёт в казну).
 * no-return: после перевода A→B обратно B→A этому игроку нельзя. once: по маршруту — только один раз.
 * Moving your own money from one map to another along routes from config.yml with a fee (it goes to the treasury).
 * no-return: after A→B the player can't move B→A. once: each route only once.
 */
public final class MapTransfer extends Feature {
    /** Маршрут: откуда, куда, комиссия %. "*" — любая карта. / A route: from, to, fee %. "*" — any map. */
    record Route(String from, String to, BigDecimal fee) {
    }

    public MapTransfer(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "map-transfer";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Маршруты из config.yml (группы уже найдены). / Routes from config.yml (groups resolved). */
    List<Route> routes() {
        List<Route> routes = new ArrayList<>();
        for (Map<?, ?> entry : this.config.getMapList("routes")) {
            Object from = entry.get("from");
            Object to = entry.get("to");
            if (from == null || to == null) {
                continue;
            }
            Object fee = entry.get("fee-percent");
            BigDecimal percent = fee == null ? BigDecimal.ZERO : com.igrobar.ibeconomy.util.Money.parse(String.valueOf(fee));
            routes.add(new Route(this.resolve(String.valueOf(from)), this.resolve(String.valueOf(to)), percent == null ? BigDecimal.ZERO : percent));
        }
        return routes;
    }

    private String resolve(String input) {
        if (input.equals("*")) {
            return "*";
        }
        String resolved = this.plugin.service().groups().resolve(input);
        return resolved == null ? input.toLowerCase(java.util.Locale.ROOT) : resolved;
    }

    /** Первый подходящий маршрут или null. / The first matching route or null. */
    static Route find(List<Route> routes, String from, String to) {
        if (from.equals(to)) {
            return null;
        }
        for (Route route : routes) {
            if ((route.from().equals("*") || route.from().equals(from)) && (route.to().equals("*") || route.to().equals(to))) {
                return route;
            }
        }
        return null;
    }

    /** Комиссия и сколько придёт. / The fee and what arrives. */
    static BigDecimal[] split(Currency currency, BigDecimal amount, BigDecimal feePercent) {
        BigDecimal fee = currency.scale(percent(amount, feePercent));
        return new BigDecimal[] {fee, amount.subtract(fee)};
    }

    static String key(String from, String to) {
        return "mapmove|" + from + "|" + to;
    }

    @Override
    public List<BaseCommand> commands() {
        MapTransfer feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("mapmoney"), this.commandAliases(List.of("movemoney")), "ibeconomy.mapmoney") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0 && Windows.show(this.plugin, player, "mapmoney", "")) {
                    return; // 1.5.7
                }
                Currency currency = feature.currency();
                if (!currency.perWorldGroup()) {
                    this.send(sender, "mapmoney-global", "%currency%", currency.namePlural());
                    return;
                }
                if (args.length < 2) {
                    feature.showRoutes(player, label);
                    return;
                }
                String from;
                String to;
                String amountText;
                if (args.length >= 3) {
                    from = feature.resolve(args[0]);
                    to = feature.resolve(args[1]);
                    amountText = args[2];
                } else {
                    from = this.plugin.service().groupOf(player.getUniqueId());
                    to = feature.resolve(args[0]);
                    amountText = args[1];
                }
                BigDecimal amount = this.amount(sender, currency, amountText);
                if (amount == null || feature.blocked(player) || !this.plugin.canSendMoney(player)) {
                    return;
                }
                this.async(() -> feature.move(player, currency, from, to, amount));
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length <= 2) {
                    List<String> names = new ArrayList<>();
                    for (String group : this.plugin.service().groups().asMap().keySet()) {
                        names.add(group.endsWith("_group") ? group.substring(0, group.length() - 6) : group);
                    }
                    return filter(names, args[args.length - 1]);
                }
                return List.of();
            }
        });
    }

    void showRoutes(Player player, String label) {
        this.send(player, "mapmoney-routes-title", "%label%", label);
        List<Route> routes = this.routes();
        if (routes.isEmpty()) {
            this.raw(player, "mapmoney-no-routes");
            return;
        }
        for (Route route : routes) {
            this.raw(player, "mapmoney-route", "%from%", this.label(route.from(), player), "%to%", this.label(route.to(), player),
                    "%fee%", route.fee().stripTrailingZeros().toPlainString());
        }
        if (this.config.getBoolean("no-return", true)) {
            this.raw(player, "mapmoney-no-return-note");
        }
    }

    private String label(String group, CommandSender viewer) {
        return group.equals("*") ? this.plugin.lang().get(viewer, "mapmoney-any-map") : this.plugin.groupDisplayName(group, viewer);
    }

    synchronized void move(Player player, Currency currency, String from, String to, BigDecimal amount) {
        UUID uuid = player.getUniqueId();
        Route route = find(this.routes(), from, to);
        if (route == null) {
            this.send(player, "mapmoney-no-route", "%from%", this.label(from, player), "%to%", this.label(to, player));
            return;
        }
        BigDecimal min = this.money("min", "0");
        if (amount.compareTo(min) < 0) {
            this.send(player, "mapmoney-min", "%min%", currency.format(min));
            return;
        }
        if (this.config.getBoolean("no-return", true) && this.data(uuid, key(to, from)) != null) {
            this.send(player, "mapmoney-no-return", "%from%", this.label(from, player), "%to%", this.label(to, player));
            return;
        }
        if (this.config.getBoolean("once", false) && this.data(uuid, key(from, to)) != null) {
            this.send(player, "mapmoney-once", "%from%", this.label(from, player), "%to%", this.label(to, player));
            return;
        }
        BigDecimal dailyLimit = this.money("daily-limit", "0");
        String dayKey = "mapmove-day|" + today();
        BigDecimal today = com.igrobar.ibeconomy.util.Money.parse(String.valueOf(this.data(uuid, dayKey)));
        today = today == null ? BigDecimal.ZERO : today;
        if (dailyLimit.signum() > 0 && today.add(amount).compareTo(dailyLimit) > 0) {
            this.send(player, "mapmoney-daily-limit", "%limit%", currency.format(dailyLimit), "%left%", currency.format(dailyLimit.subtract(today).max(BigDecimal.ZERO)));
            return;
        }
        String fromGroup = currency.storageGroup(from);
        String toGroup = currency.storageGroup(to);
        BigDecimal[] parts = split(currency, amount, route.fee());
        EconomyResult taken = this.accounts().withdraw(uuid, currency, fromGroup, amount, TxType.MAP_OUT, player.getName(), null, "map " + from + " -> " + to);
        if (!taken.success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(uuid, currency, fromGroup)));
            return;
        }
        EconomyResult added = this.accounts().deposit(uuid, currency, toGroup, parts[1], TxType.MAP_IN, player.getName(), null, "map " + from + " -> " + to);
        if (!added.success()) {
            this.accounts().deposit(uuid, currency, fromGroup, amount, TxType.DEPOSIT, "refund", null, "map move refund");
            this.send(player, "mapmoney-failed");
            return;
        }
        this.treasury().collect("map-transfer", currency, fromGroup, parts[0], "map move fee " + player.getName());
        this.data(uuid, key(from, to), String.valueOf(System.currentTimeMillis()));
        this.data(uuid, dayKey, today.add(amount).toPlainString());
        this.send(player, "mapmoney-done", "%amount%", currency.format(amount), "%from%", this.label(from, player), "%to%", this.label(to, player),
                "%received%", currency.format(parts[1]), "%fee%", currency.format(parts[0]));
        if (this.config.getBoolean("no-return", true)) {
            this.send(player, "mapmoney-locked", "%from%", this.label(from, player), "%to%", this.label(to, player));
        }
    }
}

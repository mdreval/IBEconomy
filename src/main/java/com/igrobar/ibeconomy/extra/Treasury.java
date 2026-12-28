package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Казна сервера: налоги, комиссии, проценты по кредитам, доля лотереи и штрафы копятся здесь, а не исчезают.
 * Server treasury: taxes, fees, loan interest, lottery share and fines are kept here instead of disappearing.
 */
public final class Treasury extends Feature {
    public static final UUID ID = UUID.nameUUIDFromBytes("IBEconomy:treasury".getBytes(StandardCharsets.UTF_8));

    public Treasury(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "treasury";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Казна — служебный счёт: без стартового баланса и вне топа. / The treasury is a system account. */
    public void prepare() {
        this.accounts().markNoStartingBalance(ID);
        if (!this.accounts().account(ID).hiddenFromTop()) {
            this.accounts().setHiddenFromTop(ID, true);
        }
    }

    /** Идёт ли этот источник в казну. / Whether this source goes to the treasury. */
    public boolean collects(String source) {
        return this.enabled && this.config.getBoolean("collect." + source, true);
    }

    /** Положить деньги в казну (если она собирает этот источник). Вызывать в фоне. / Put money into the treasury. */
    public void collect(String source, Currency currency, String group, BigDecimal amount, String reason) {
        if (amount == null || currency == null || amount.signum() <= 0 || !this.collects(source)) {
            return;
        }
        this.accounts().deposit(ID, currency, group, amount, TxType.TREASURY_IN, "treasury", null, source + (reason == null ? "" : ": " + reason));
    }

    public BigDecimal balance(Currency currency, String group) {
        return this.accounts().balance(ID, currency, group);
    }

    /** Выплатить игроку из казны. / Pay a player from the treasury. */
    public EconomyResult pay(UUID to, Currency currency, String group, BigDecimal amount, String actor, String reason) {
        return this.pay(to, currency, group, amount, actor, reason, TxType.REWARD);
    }

    /** Выплата из казны с типом операции у игрока. / A treasury payout with the player's operation type. */
    public EconomyResult pay(UUID to, Currency currency, String group, BigDecimal amount, String actor, String reason, TxType type) {
        EconomyResult taken = this.accounts().withdraw(ID, currency, group, amount, TxType.TREASURY_OUT, actor, to, reason);
        if (!taken.success()) {
            return taken;
        }
        EconomyResult given = this.accounts().deposit(to, currency, group, amount, type, actor, ID, reason);
        if (!given.success()) {
            this.accounts().deposit(ID, currency, group, amount, TxType.TREASURY_IN, "refund", to, "refund: " + reason);
        }
        return given;
    }

    /** Все балансы казны: «валюта:карта» → сумма. / All treasury balances. */
    public Map<String, BigDecimal> all() throws SQLException {
        this.accounts().flush();
        return new TreeMap<>(this.storage().loadBalances(ID));
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(this.command(this.commandName("treasury"), this.commandAliases(List.of())));
    }

    /** %ibeco_treasury%, %ibeco_treasury_<валюта>%, %ibeco_treasury_<валюта>_<карта>% (+ _formatted / _short). */
    @Override
    public String placeholder(org.bukkit.OfflinePlayer player, String params) {
        String base = unstyled(params);
        if (!base.equals("treasury") && !base.startsWith("treasury_")) {
            return null;
        }
        String[] parts = base.split("_", 3);
        Currency currency = parts.length > 1 ? this.plugin.service().currencyManager().get(parts[1]) : this.currency();
        if (currency == null) {
            return "";
        }
        String group;
        if (parts.length > 2) {
            String resolved = this.plugin.service().groups().resolve(parts[2]);
            group = resolved == null ? parts[2] : resolved;
        } else {
            group = player == null ? com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP : this.group(player.getUniqueId());
        }
        return style(currency, this.balance(currency, group), params);
    }

    public BaseCommand command(String name, List<String> aliases) {
        Treasury treasury = this;
        return new BaseCommand(this.plugin, name, aliases, "ibeconomy.treasury") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!treasury.enabled) {
                    this.send(sender, "feature-disabled");
                    return;
                }
                if (args.length == 0 && Windows.show(this.plugin, sender, "treasury", "")) {
                    return; // 1.5.7
                }
                String action = args.length == 0 ? "info" : args[0].toLowerCase(Locale.ROOT);
                switch (action) {
                    case "give", "pay" -> this.give(sender, label, args);
                    case "take", "burn" -> this.take(sender, label, args);
                    case "add", "deposit" -> this.add(sender, label, args);
                    default -> this.async(() -> {
                        try {
                            Map<String, BigDecimal> all = treasury.all();
                            this.send(sender, "treasury-header");
                            if (all.isEmpty()) {
                                this.raw(sender, "treasury-empty");
                            }
                            for (Map.Entry<String, BigDecimal> entry : all.entrySet()) {
                                String[] parts = entry.getKey().split(":", 2);
                                Currency currency = this.plugin.service().currencyManager().get(parts[0]);
                                if (currency == null || entry.getValue().signum() == 0) {
                                    continue;
                                }
                                String map = currency.perWorldGroup() && parts.length > 1 ? this.plugin.groupDisplayName(parts[1], sender)
                                        : this.plugin.lang().get(sender, "holo-map-global");
                                this.raw(sender, "treasury-line", "%amount%", currency.format(entry.getValue()), "%map%", map);
                            }
                            this.raw(sender, "usage-treasury", "%label%", label);
                        } catch (SQLException exception) {
                            this.send(sender, "error", "%error%", exception.getMessage());
                        }
                    });
                }
            }

            private void give(CommandSender sender, String label, String[] args) {
                if (!sender.hasPermission("ibeconomy.treasury.manage")) {
                    this.send(sender, "no-permission");
                    return;
                }
                if (args.length < 3) {
                    this.send(sender, "usage-treasury", "%label%", label);
                    return;
                }
                Currency currency = args.length > 3 ? this.plugin.service().currencyManager().get(args[3]) : this.plugin.service().currencyManager().primary();
                if (currency == null) {
                    this.send(sender, "unknown-currency", "%input%", args[3], "%currencies%", String.join(", ", this.currencyIds(sender)));
                    return;
                }
                BigDecimal amount = this.amount(sender, currency, args[2]);
                if (amount == null) {
                    return;
                }
                this.async(() -> {
                    EcoService.OfflineTarget target = this.plugin.service().find(args[1]);
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", args[1]);
                        return;
                    }
                    String group = args.length > 4 ? groupArg(args[4]) : this.plugin.service().groupOf(target.uuid());
                    EconomyResult result = treasury.pay(target.uuid(), currency, group, amount, sender.getName(), "treasury by " + sender.getName());
                    if (!result.success()) {
                        this.send(sender, "treasury-not-enough", "%balance%", currency.format(treasury.balance(currency, group)));
                        return;
                    }
                    this.send(sender, "treasury-given", "%amount%", currency.format(amount), "%player%", target.name());
                    this.plugin.audit(sender.getName() + " paid " + amount.toPlainString() + " " + currency.id() + " from the treasury to " + target.name());
                    Player online = Bukkit.getPlayer(target.uuid());
                    if (online != null) {
                        this.send(online, "treasury-received", "%amount%", currency.format(amount));
                    }
                });
            }

            private void take(CommandSender sender, String label, String[] args) {
                if (!sender.hasPermission("ibeconomy.treasury.manage")) {
                    this.send(sender, "no-permission");
                    return;
                }
                if (args.length < 2) {
                    this.send(sender, "usage-treasury", "%label%", label);
                    return;
                }
                Currency currency = args.length > 2 ? this.plugin.service().currencyManager().get(args[2]) : this.plugin.service().currencyManager().primary();
                if (currency == null) {
                    this.send(sender, "unknown-currency", "%input%", args[2], "%currencies%", String.join(", ", this.currencyIds(sender)));
                    return;
                }
                BigDecimal amount = this.amount(sender, currency, args[1]);
                if (amount == null) {
                    return;
                }
                String group = args.length > 3 ? groupArg(args[3])
                        : sender instanceof Player player ? this.plugin.service().groupOf(player.getUniqueId()) : com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP;
                this.async(() -> {
                    EconomyResult result = treasury.accounts().withdraw(ID, currency, group, amount, TxType.TREASURY_OUT, sender.getName(), null, "removed by " + sender.getName());
                    if (!result.success()) {
                        this.send(sender, "treasury-not-enough", "%balance%", currency.format(treasury.balance(currency, group)));
                        return;
                    }
                    this.send(sender, "treasury-taken", "%amount%", currency.format(amount));
                    this.plugin.audit(sender.getName() + " removed " + amount.toPlainString() + " " + currency.id() + " from the treasury");
                });
            }

            /** Админ кладёт деньги в казну (новые деньги, для призов и тестов). / An admin puts new money into the treasury. */
            private void add(CommandSender sender, String label, String[] args) {
                if (!sender.hasPermission("ibeconomy.treasury.manage")) {
                    this.send(sender, "no-permission");
                    return;
                }
                if (args.length < 2) {
                    this.send(sender, "usage-treasury", "%label%", label);
                    return;
                }
                Currency currency = args.length > 2 ? this.plugin.service().currencyManager().get(args[2]) : this.plugin.service().currencyManager().primary();
                if (currency == null) {
                    this.send(sender, "unknown-currency", "%input%", args[2], "%currencies%", String.join(", ", this.currencyIds(sender)));
                    return;
                }
                BigDecimal amount = this.amount(sender, currency, args[1]);
                if (amount == null) {
                    return;
                }
                String group = args.length > 3 ? groupArg(args[3])
                        : sender instanceof Player player ? this.plugin.service().groupOf(player.getUniqueId()) : com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP;
                this.async(() -> {
                    EconomyResult result = treasury.accounts().deposit(ID, currency, group, amount, TxType.TREASURY_IN, sender.getName(), null, "added by " + sender.getName());
                    if (!result.success()) {
                        this.send(sender, "error", "%error%", result.toString());
                        return;
                    }
                    String map = currency.perWorldGroup() ? this.plugin.groupDisplayName(group, sender) : this.plugin.lang().get(sender, "holo-map-global");
                    this.send(sender, "treasury-added", "%amount%", currency.format(amount), "%map%", map,
                            "%balance%", currency.format(treasury.balance(currency, group)));
                    this.plugin.audit(sender.getName() + " added " + amount.toPlainString() + " " + currency.id() + " to the treasury (" + group + ")");
                });
            }

            private String groupArg(String input) {
                String resolved = this.plugin.service().groups().resolve(input);
                return resolved == null ? input : resolved;
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> options = new ArrayList<>();
                if (args.length == 1) {
                    options.addAll(sender.hasPermission("ibeconomy.treasury.manage") ? List.of("info", "give", "take", "add") : List.of("info"));
                } else if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
                    options.addAll(players());
                } else if (args.length == 2 || args.length == 3 && args[0].equalsIgnoreCase("give")) {
                    options.addAll(List.of("100", "1000", "10k"));
                } else {
                    options.addAll(this.currencyIds(sender));
                    options.addAll(this.plugin.service().groups().names());
                }
                return options;
            }
        };
    }
}

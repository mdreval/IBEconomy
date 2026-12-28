package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.OfflinePlayer;
import org.bukkit.Statistic;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Кредиты: деньги под процент на срок. Просрочка — штраф, запрет переводов, долг списывается с поступлений.
 * Loans: money at interest for a term. Overdue — a fine, no transfers, the debt is taken from income.
 * Запись: amount = остаток долга, extra = "principal;total;fined;treasury". / Record layout.
 */
public final class Loans extends Feature {
    public static final String KIND = "loan";
    private final Set<UUID> overdue = ConcurrentHashMap.newKeySet();

    public Loans(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "loans";
    }

    /** Есть ли у игрока просроченный кредит (переводы запрещены). / Whether the player has an overdue loan. */
    public boolean blocksTransfers(UUID uuid) {
        return this.enabled && this.config.getBoolean("overdue.block-transfers", true) && this.overdue.contains(uuid);
    }

    public Rows.Record loan(UUID uuid) {
        try {
            List<Rows.Record> loans = this.storage().records(KIND, uuid);
            return loans.isEmpty() ? null : loans.get(0);
        } catch (SQLException exception) {
            return null;
        }
    }

    private static String[] parts(Rows.Record record) {
        String[] parts = record.extra() == null ? new String[0] : record.extra().split(";");
        return parts.length >= 4 ? parts : new String[] {record.amount().toPlainString(), record.amount().toPlainString(), "0", "0"};
    }

    public BigDecimal limit(UUID uuid) {
        BigDecimal limit = this.money("max-amount", "5000");
        ConfigurationSection byLevel = this.config.getConfigurationSection("max-by-bank-level");
        if (byLevel != null && this.plugin.settings().bankEnabled && this.plugin.bank() != null) {
            String level = String.valueOf(this.plugin.bank().level(uuid));
            if (byLevel.isSet(level)) {
                limit = this.money(byLevel, level, limit.toPlainString());
            }
        }
        return limit;
    }

    @Override
    public void minute() {
        try {
            List<Rows.Record> due = this.storage().recordsDue(KIND, System.currentTimeMillis());
            this.overdue.clear();
            for (Rows.Record record : due) {
                this.overdue.add(record.uuid());
            }
            if (!this.primary()) {
                return;
            }
            for (Rows.Record record : due) {
                this.collectOverdue(record);
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Loans: " + exception.getMessage());
        }
    }

    private void collectOverdue(Rows.Record record) throws SQLException {
        Currency currency = this.currency(record.currency());
        String[] parts = parts(record);
        BigDecimal debt = record.amount();
        BigDecimal total = new BigDecimal(parts[1]);
        boolean fined = parts[2].equals("1");
        if (!fined) {
            BigDecimal fine = currency.scale(percent(debt, this.money("overdue.fine-percent", "5")));
            BigDecimal newDebt = debt.add(fine);
            String extra = parts[0] + ";" + total.add(fine).toPlainString() + ";1;" + parts[3];
            if (this.storage().updateRecord(record.id(), debt, newDebt, extra, record.until())) {
                this.tell(record.uuid(), "loan-overdue", "%debt%", currency.format(newDebt), "%fine%", currency.format(fine));
                debt = newDebt;
                total = total.add(fine);
                parts = extra.split(";");
            } else {
                return;
            }
        }
        if (!this.config.getBoolean("overdue.auto-collect", true)) {
            return;
        }
        BigDecimal wallet = this.accounts().balance(record.uuid(), currency, record.group());
        BigDecimal take = currency.scale(wallet.min(debt));
        if (take.signum() > 0) {
            this.repay(record, currency, take, parts, total, "auto");
        }
    }

    /** Погасить часть или весь долг. / Repay part or all of the debt. */
    private EconomyResult repay(Rows.Record record, Currency currency, BigDecimal amount, String[] parts, BigDecimal total, String actor) throws SQLException {
        EconomyResult taken = this.accounts().withdraw(record.uuid(), currency, record.group(), amount, TxType.LOAN_REPAY, actor, null, "loan #" + record.id());
        if (!taken.success()) {
            return taken;
        }
        BigDecimal left = record.amount().subtract(amount);
        boolean done = left.signum() <= 0;
        boolean saved = done ? this.storage().deleteRecord(record.id())
                : this.storage().updateRecord(record.id(), record.amount(), left, String.join(";", parts), record.until());
        if (!saved) {
            // кто-то изменил долг одновременно — вернуть деньги / changed at the same time — refund
            this.accounts().deposit(record.uuid(), currency, record.group(), amount, TxType.DEPOSIT, "refund", null, "loan refund");
            return EconomyResult.failed(EconomyResult.Status.FAILED, taken.balance());
        }
        boolean fromTreasury = parts[3].equals("1");
        BigDecimal principal = new BigDecimal(parts[0]);
        BigDecimal share = fromTreasury || total.signum() <= 0 ? amount
                : amount.multiply(total.subtract(principal)).divide(total, 8, RoundingMode.DOWN);
        this.treasury().collect("loans", currency, record.group(), currency.scale(share), "loan #" + record.id());
        if (done) {
            this.overdue.remove(record.uuid());
            this.tell(record.uuid(), "loan-repaid", "%amount%", currency.format(amount));
        } else {
            this.tell(record.uuid(), "loan-paid", "%amount%", currency.format(amount), "%debt%", currency.format(left));
        }
        return taken;
    }

    @Override
    public List<BaseCommand> commands() {
        Loans loans = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("loan"), this.commandAliases(List.of("credit")), "ibeconomy.loan") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length == 0 && Windows.show(this.plugin, sender, "loan", "")) {
                    return; // 1.5.7
                }
                String action = args.length == 0 ? "info" : args[0].toLowerCase(Locale.ROOT);
                switch (action) {
                    case "take" -> this.take(sender, label, args);
                    case "repay", "pay" -> this.repayCommand(sender, label, args);
                    case "forgive" -> this.forgive(sender, label, args);
                    default -> this.info(sender, label, args);
                }
            }

            private void info(CommandSender sender, String label, String[] args) {
                if (args.length > 1 && sender.hasPermission("ibeconomy.loan.admin")) {
                    this.async(() -> {
                        EcoService.OfflineTarget target = this.plugin.service().find(args[1]);
                        if (target == null) {
                            this.send(sender, "player-not-found", "%player%", args[1]);
                            return;
                        }
                        loans.show(sender, target.uuid(), target.name(), label);
                    });
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "usage-loan", "%label%", label);
                    return;
                }
                this.async(() -> loans.show(sender, player.getUniqueId(), player.getName(), label));
            }

            private void take(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length < 2) {
                    this.send(sender, "usage-loan", "%label%", label);
                    return;
                }
                if (loans.blocked(player)) {
                    return;
                }
                Currency currency = loans.currency();
                BigDecimal amount = this.amount(sender, currency, args[1]);
                if (amount == null) {
                    return;
                }
                long needHours = loans.config.getLong("min-playtime-hours", 5);
                int playedHours = loans.hoursPlayed(player);
                if (playedHours < needHours) {
                    this.send(sender, "loan-playtime", "%hours%", String.valueOf(needHours), "%played%", String.valueOf(playedHours));
                    return;
                }
                String group = this.plugin.service().groupOf(player.getUniqueId());
                this.async(() -> {
                    try {
                        loans.take(player, currency, group, amount);
                    } catch (SQLException exception) {
                        this.send(sender, "error", "%error%", exception.getMessage());
                    }
                });
            }

            private void repayCommand(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                this.async(() -> {
                    try {
                        Rows.Record record = loans.loan(player.getUniqueId());
                        if (record == null) {
                            this.send(sender, "loan-none");
                            return;
                        }
                        Currency currency = loans.currency(record.currency());
                        BigDecimal amount;
                        if (args.length < 2 || args[1].equalsIgnoreCase("all")) {
                            amount = record.amount().min(loans.accounts().balance(player.getUniqueId(), currency, record.group()));
                        } else {
                            amount = this.amount(sender, currency, args[1]);
                            if (amount == null) {
                                return;
                            }
                            amount = amount.min(record.amount());
                        }
                        amount = currency.scale(amount);
                        if (amount.signum() <= 0) {
                            this.send(sender, "result-not-enough", "%balance%", currency.format(BigDecimal.ZERO));
                            return;
                        }
                        String[] parts = parts(record);
                        EconomyResult result = loans.repay(record, currency, amount, parts, new BigDecimal(parts[1]), player.getName());
                        if (!result.success()) {
                            this.send(sender, "result-not-enough", "%balance%", currency.format(result.balance()));
                        }
                    } catch (SQLException exception) {
                        this.send(sender, "error", "%error%", exception.getMessage());
                    }
                });
            }

            private void forgive(CommandSender sender, String label, String[] args) {
                if (!sender.hasPermission("ibeconomy.loan.admin")) {
                    this.send(sender, "no-permission");
                    return;
                }
                if (args.length < 2) {
                    this.send(sender, "usage-loan", "%label%", label);
                    return;
                }
                this.async(() -> {
                    EcoService.OfflineTarget target = this.plugin.service().find(args[1]);
                    Rows.Record record = target == null ? null : loans.loan(target.uuid());
                    if (record == null) {
                        this.send(sender, "loan-none");
                        return;
                    }
                    try {
                        loans.storage().deleteRecord(record.id());
                    } catch (SQLException exception) {
                        this.send(sender, "error", "%error%", exception.getMessage());
                        return;
                    }
                    loans.overdue.remove(target.uuid());
                    this.send(sender, "loan-forgiven", "%player%", target.name());
                    this.plugin.audit(sender.getName() + " forgave the loan of " + target.name() + " (" + record.amount().toPlainString() + " " + record.currency() + ")");
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return sender.hasPermission("ibeconomy.loan.admin") ? List.of("info", "take", "repay", "forgive") : List.of("info", "take", "repay");
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("take")) {
                    return List.of("1000", "5000");
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("repay")) {
                    return List.of("all", "1000");
                }
                return args.length == 2 ? players() : List.of();
            }
        });
    }

    int hoursPlayed(Player player) {
        try {
            return player.getStatistic(Statistic.PLAY_ONE_MINUTE) / 72_000;
        } catch (Throwable ignored) {
            return Integer.MAX_VALUE;
        }
    }

    /** Выдать кредит (в фоне). / Give a loan (background). */
    void take(Player player, Currency currency, String group, BigDecimal amount) throws SQLException {
        UUID uuid = player.getUniqueId();
        if (this.loan(uuid) != null) {
            this.send(player, "loan-already");
            return;
        }
        BigDecimal min = this.money("min-amount", "100");
        BigDecimal max = this.limit(uuid);
        if (amount.compareTo(min) < 0 || amount.compareTo(max) > 0) {
            this.send(player, "loan-limits", "%min%", currency.format(min), "%max%", currency.format(max));
            return;
        }
        boolean fromTreasury = this.config.getBoolean("from-treasury", false);
        String storage = currency.storageGroup(group);
        if (this.plugin.noIncome(player, currency, storage)) {
            return; // кредит в долларах — не в хабе / a dollar loan — not in the hub
        }
        if (fromTreasury) {
            EconomyResult paid = this.treasury().pay(uuid, currency, storage, amount, "loan", "loan");
            if (!paid.success()) {
                this.send(player, "loan-treasury-empty");
                return;
            }
        } else if (!this.accounts().deposit(uuid, currency, storage, amount, TxType.LOAN_TAKE, "loan", null, "loan").success()) {
            this.send(player, "result-failed", "%error%", "deposit");
            return;
        }
        BigDecimal interest = currency.scale(percent(amount, this.money("interest-percent", "10")));
        BigDecimal debt = amount.add(interest);
        long days = Math.max(1, this.config.getLong("term-days", 7));
        long due = System.currentTimeMillis() + days * 86_400_000L;
        this.storage().addRecord(KIND, uuid, storage, currency.id(), debt,
                amount.toPlainString() + ";" + debt.toPlainString() + ";0;" + (fromTreasury ? "1" : "0"), due);
        this.send(player, "loan-taken", "%amount%", currency.format(amount), "%debt%", currency.format(debt), "%days%", String.valueOf(days));
    }

    void show(CommandSender sender, UUID uuid, String name, String label) {
        Rows.Record record = this.loan(uuid);
        Currency currency = this.currency();
        if (record == null) {
            this.send(sender, "loan-none");
            this.raw(sender, "loan-offer", "%max%", currency.format(this.limit(uuid)), "%percent%", this.config.getString("interest-percent", "10"),
                    "%days%", String.valueOf(this.config.getLong("term-days", 7)), "%label%", label);
            return;
        }
        Currency loanCurrency = this.currency(record.currency());
        long left = record.until() - System.currentTimeMillis();
        this.send(sender, "loan-info", "%player%", name, "%debt%", loanCurrency.format(record.amount()),
                "%time%", left > 0 ? duration(left) : "-", "%map%", this.mapName(loanCurrency, record.group(), sender));
        if (left <= 0) {
            this.raw(sender, "loan-info-overdue");
        }
        this.raw(sender, "usage-loan", "%label%", label);
    }

    /** %ibeco_loan_debt%, %ibeco_loan_due%, %ibeco_loan_overdue%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("loan_") || player == null) {
            return null;
        }
        Rows.Record record = this.loan(player.getUniqueId());
        String base = unstyled(params);
        return switch (base) {
            case "loan_debt" -> record == null ? style(this.currency(), BigDecimal.ZERO, params) : style(this.currency(record.currency()), record.amount(), params);
            case "loan_due" -> record == null ? "-" : duration(record.until() - System.currentTimeMillis());
            case "loan_overdue" -> String.valueOf(record != null && record.until() <= System.currentTimeMillis());
            default -> null;
        };
    }

    @Override
    public void join(Player player) {
        if (this.overdue.contains(player.getUniqueId())) {
            this.send(player, "loan-overdue-join");
        }
    }
}

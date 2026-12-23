package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Locale;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * 1.5.0: автобаланс (по умолчанию выключен). Раз в день смотрит, на сколько процентов выросла денежная масса, и чуть-чуть
 * двигает доходы: денег печатается слишком много — заработок и цены /sell ниже, слишком мало — выше. Только в заданных пределах.
 * 1.5.0: auto-balance (off by default). Once a day it looks how much the money supply grew and nudges income: too much money is
 * printed — earnings and /sell prices go down, too little — up. Only within the configured limits.
 */
public final class AutoBalance extends Feature {
    private static final String FACTOR = "autobalance.factor";
    private static final String DAY = "autobalance.day";
    private static final String REPORT = "autobalance.report";
    private volatile double factor = 1;
    private boolean loaded;

    public AutoBalance(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "auto-balance";
    }

    @Override
    protected void reloaded() {
        if (!this.loaded) {
            this.loaded = true;
            try {
                String saved = this.storage().getMeta(FACTOR);
                this.factor = saved == null ? 1 : Double.parseDouble(saved);
            } catch (SQLException | RuntimeException exception) {
                this.plugin.getLogger().warning("auto-balance: " + exception.getMessage());
            }
        }
    }

    /** Множитель дохода; 1 — выключено или только отчёт. / The income factor; 1 — off or report only. */
    public double factor(String target) {
        if (!this.enabled || this.config.getBoolean("report-only", false)) {
            return 1;
        }
        List<String> apply = this.list("apply-to");
        return apply.isEmpty() || apply.stream().anyMatch(target::equalsIgnoreCase)
                ? Math.max(this.min(), Math.min(this.max(), this.factor)) : 1;
    }

    private double min() {
        return Math.max(0.05, this.config.getDouble("min-percent", 60) / 100);
    }

    private double max() {
        return Math.max(this.min(), this.config.getDouble("max-percent", 130) / 100);
    }

    /**
     * Новый множитель: рост выше цели + допуска — вниз, ниже — вверх; за раз не больше шага.
     * The new factor: growth above target + tolerance — down, below — up; at most one step at a time.
     */
    static double next(double factor, double growth, double target, double tolerance, double step, double min, double max) {
        double diff = growth - target;
        if (Math.abs(diff) <= tolerance) {
            return factor;
        }
        // чем сильнее отклонение, тем больше шаг, но не больше step / the bigger the deviation the bigger the step, capped
        double part = Math.min(1, Math.abs(diff) / Math.max(0.01, tolerance * 3));
        double changed = factor * (1 - Math.signum(diff) * step / 100 * part);
        return Math.max(min, Math.min(max, changed));
    }

    @Override
    public void minute() {
        if (this.network() != null) {
            // множитель считает один сервер сети, остальные берут готовый / one network server counts the factor, the others take it
            this.loaded = false;
            this.reloaded();
        }
        if (!this.primary() || LocalTime.now().getHour() < Math.max(0, Math.min(23, this.config.getInt("hour", 5)))) {
            return;
        }
        try {
            if (LocalDate.now().toString().equals(this.storage().getMeta(DAY))) {
                return;
            }
            this.run();
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("auto-balance: " + exception.getMessage());
        }
    }

    private synchronized String run() throws SQLException {
        int days = Math.max(1, this.config.getInt("days", 3));
        Currency currency = this.currency();
        this.accounts().flush();
        BigDecimal in = BigDecimal.ZERO;
        BigDecimal out = BigDecimal.ZERO;
        for (Rows.Flow flow : this.storage().flows(System.currentTimeMillis() - days * 86_400_000L)) {
            if (!currency.id().equals(flow.currency())) {
                continue;
            }
            try {
                TxType type = TxType.valueOf(flow.type());
                if (type.isSource()) {
                    in = in.add(flow.sum());
                } else if (type.isSink()) {
                    out = out.add(flow.sum());
                }
            } catch (IllegalArgumentException ignored) {
                // тип из другой версии / a type from another version
            }
        }
        BigDecimal total = this.storage().totalAll(currency.id());
        BigDecimal before = total.subtract(in).add(out).max(BigDecimal.ONE);
        double growth = in.subtract(out).divide(before, 8, RoundingMode.HALF_UP).doubleValue() * 100 / days;
        double old = this.factor;
        // мало данных — не трогаем / too little data — leave it
        if (total.compareTo(this.money("min-money", "10000")) >= 0) {
            this.factor = next(old, growth, this.config.getDouble("target-growth-percent", 1), Math.max(0, this.config.getDouble("tolerance-percent", 0.5)),
                    Math.max(0, this.config.getDouble("max-step-percent", 5)), this.min(), this.max());
        }
        this.storage().setMeta(FACTOR, String.format(Locale.ROOT, "%.5f", this.factor));
        this.storage().setMeta(DAY, LocalDate.now().toString());
        String report = String.format(Locale.ROOT, "%.2f", growth) + ";" + days + ";" + percent(old) + ";" + percent(this.factor) + ";" + in.toPlainString()
                + ";" + out.toPlainString() + ";" + total.toPlainString();
        this.storage().setMeta(REPORT, report.length() > 250 ? null : report);
        this.plugin.audit("auto-balance: money " + String.format(Locale.ROOT, "%+.2f", growth) + "% a day, income " + percent(old) + "% -> " + percent(this.factor) + "%"
                + (this.config.getBoolean("report-only", false) ? " (report only)" : ""));
        if (this.config.getBoolean("notify-admins", true)) {
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.hasPermission("ibeconomy.autobalance")) {
                    this.status(player);
                }
            }
        }
        return report;
    }

    private static String percent(double factor) {
        return String.format(Locale.ROOT, "%.1f", factor * 100);
    }

    private void status(CommandSender sender) {
        try {
            String saved = this.storage().getMeta(REPORT);
            Currency currency = this.currency();
            if (saved == null) {
                this.send(sender, "balance-auto-none", "%factor%", percent(this.factor));
                return;
            }
            String[] p = saved.split(";");
            this.send(sender, "balance-auto-status", "%growth%", p[0], "%days%", p[1], "%old%", p[2], "%factor%", percent(this.factor),
                    "%in%", currency.format(new BigDecimal(p[4])), "%out%", currency.format(new BigDecimal(p[5])), "%total%", currency.format(new BigDecimal(p[6])));
        } catch (SQLException | RuntimeException exception) {
            this.send(sender, "error", "%error%", String.valueOf(exception.getMessage()));
        }
    }

    @Override
    public List<BaseCommand> commands() {
        AutoBalance feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("autobalance"), this.commandAliases(List.of()), "ibeconomy.autobalance") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String action = args.length == 0 ? "status" : args[0].toLowerCase(Locale.ROOT);
                this.async(() -> {
                    try {
                        if (action.equals("run")) {
                            feature.run();
                        } else if (action.equals("reset")) {
                            feature.factor = 1;
                            feature.storage().setMeta(FACTOR, "1");
                            this.plugin.audit(sender.getName() + " reset the auto-balance factor");
                        }
                    } catch (SQLException exception) {
                        this.send(sender, "error", "%error%", exception.getMessage());
                        return;
                    }
                    feature.status(sender);
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("status", "run", "reset") : List.of();
            }
        });
    }

    /** %ibeco_autobalance% — доход в процентах. / income in percent. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        return params.equals("autobalance") ? percent(this.factor) : null;
    }
}

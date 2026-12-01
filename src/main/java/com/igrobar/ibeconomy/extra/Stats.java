package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.command.CommandSender;

/**
 * Статистика экономики: сколько денег на сервере по дням, откуда они появляются и куда уходят.
 * Economy statistics: money on the server per day, where it comes from and where it goes.
 */
public final class Stats extends Feature {

    public Stats(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "stats";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    public void minute() {
        if (!this.primary()) {
            return;
        }
        String day = today();
        try {
            for (Currency currency : this.plugin.service().currencyManager().all()) {
                String key = "stats.day:" + day + ":" + currency.id();
                if (this.storage().getMeta(key) == null) {
                    this.accounts().flush();
                    this.storage().setMeta(key, this.storage().totalAll(currency.id()).toPlainString());
                }
            }
            long keep = Math.max(7, this.config.getLong("keep-days", 200));
            String border = LocalDate.now().minusDays(keep).toString();
            for (String key : this.storage().metaStartingWith("stats.day:").keySet()) {
                String[] parts = key.split(":");
                if (parts.length >= 2 && parts[1].compareTo(border) < 0) {
                    this.storage().setMeta(key, null);
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Stats: " + exception.getMessage());
        }
    }

    /** Итоги по дням для валюты: дата → сумма. / Daily totals for a currency. */
    public Map<String, BigDecimal> daily(Currency currency) throws SQLException {
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : this.storage().metaStartingWith("stats.day:").entrySet()) {
            String[] parts = entry.getKey().split(":");
            if (parts.length == 3 && parts[2].equals(currency.id())) {
                try {
                    result.put(parts[1], new BigDecimal(entry.getValue()));
                } catch (NumberFormatException ignored) {
                    // пропустить / skip
                }
            }
        }
        return result;
    }

    /** Потоки за days дней: тип → сумма. / Flows of the last days. */
    public List<Rows.Flow> flows(int days) throws SQLException {
        return this.storage().flows(System.currentTimeMillis() - days * 86_400_000L);
    }

    /** /eco stats [дни] — вызывать в фоне. / Call in background. */
    public void print(CommandSender sender, int days) {
        try {
            this.accounts().flush();
            List<Rows.Flow> flows = this.flows(days);
            this.send(sender, "stats-header", "%days%", String.valueOf(days));
            for (Currency currency : this.plugin.service().currencyManager().all()) {
                BigDecimal total = this.storage().totalAll(currency.id());
                BigDecimal created = BigDecimal.ZERO;
                BigDecimal destroyed = BigDecimal.ZERO;
                List<Rows.Flow> sources = new ArrayList<>();
                List<Rows.Flow> sinks = new ArrayList<>();
                for (Rows.Flow flow : flows) {
                    if (!flow.currency().equals(currency.id())) {
                        continue;
                    }
                    TxType type;
                    try {
                        type = TxType.valueOf(flow.type());
                    } catch (IllegalArgumentException exception) {
                        continue;
                    }
                    if (type.isSource()) {
                        created = created.add(flow.sum());
                        sources.add(flow);
                    } else if (type.isSink()) {
                        destroyed = destroyed.add(flow.sum());
                        sinks.add(flow);
                    }
                }
                this.raw(sender, "stats-currency", "%currency%", currency.namePlural(), "%total%", currency.format(total),
                        "%created%", currency.format(created), "%destroyed%", currency.format(destroyed), "%change%", currency.format(created.subtract(destroyed)));
                sources.sort(Comparator.comparing(Rows.Flow::sum).reversed());
                sinks.sort(Comparator.comparing(Rows.Flow::sum).reversed());
                for (Rows.Flow flow : sources.subList(0, Math.min(5, sources.size()))) {
                    this.raw(sender, "stats-source", "%type%", this.typeName(sender, flow.type()), "%amount%", currency.format(flow.sum()), "%count%", String.valueOf(flow.count()));
                }
                for (Rows.Flow flow : sinks.subList(0, Math.min(5, sinks.size()))) {
                    this.raw(sender, "stats-sink", "%type%", this.typeName(sender, flow.type()), "%amount%", currency.format(flow.sum()), "%count%", String.valueOf(flow.count()));
                }
            }
        } catch (SQLException exception) {
            this.send(sender, "error", "%error%", exception.getMessage());
        }
    }

    private String typeName(CommandSender sender, String type) {
        return this.plugin.lang().raw(this.plugin.lang().languageOf(sender), "tx-" + type.toLowerCase(java.util.Locale.ROOT));
    }
}

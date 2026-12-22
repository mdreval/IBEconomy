package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * 1.5.1: ежедневный отчёт об экономике в Discord (по умолчанию выключен). /ibe report — показать сейчас.
 * 1.5.1: a daily economy report to Discord (off by default). /ibe report — show it now.
 */
public final class DailyReport extends Feature {
    public DailyReport(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "daily-report";
    }

    @Override
    public void minute() {
        if (!this.primary()) {
            return;
        }
        LocalTime at;
        try {
            String text = this.config.getString("at", "21:00").trim();
            at = LocalTime.parse(text.length() == 4 ? "0" + text : text);
        } catch (RuntimeException exception) {
            at = LocalTime.of(21, 0);
        }
        try {
            if (LocalTime.now().isBefore(at) || today().equals(this.storage().getMeta("report.day"))) {
                return;
            }
            this.storage().setMeta("report.day", today());
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("daily-report: " + exception.getMessage());
            return;
        }
        this.plugin.discord().send(this.text());
    }

    /** Текст отчёта за сутки, не длиннее сообщения Discord. / The last day's report, no longer than a Discord message. */
    public String text() {
        String language = this.plugin.lang().serverLanguage();
        StringBuilder out = new StringBuilder("**").append(this.plugin.lang().raw(language, "rep-title", "%date%",
                java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")))).append("**");
        this.accounts().flush();
        int size = Math.max(1, this.config.getInt("top", 3));
        List<String> only = this.list("currencies");
        try {
            List<Rows.Flow> flows = this.storage().flows(System.currentTimeMillis() - 86_400_000L);
            for (Currency currency : this.plugin.service().currencyManager().all()) {
                if (!only.isEmpty() && only.stream().noneMatch(currency.id()::equalsIgnoreCase)) {
                    continue;
                }
                BigDecimal in = BigDecimal.ZERO;
                BigDecimal outgoing = BigDecimal.ZERO;
                List<Rows.Flow> sources = new ArrayList<>();
                long count = 0;
                for (Rows.Flow flow : flows) {
                    if (!flow.currency().equals(currency.id())) {
                        continue;
                    }
                    count += flow.count();
                    try {
                        TxType type = TxType.valueOf(flow.type());
                        if (type.isSource()) {
                            in = in.add(flow.sum());
                            sources.add(flow);
                        } else if (type.isSink()) {
                            outgoing = outgoing.add(flow.sum());
                        }
                    } catch (IllegalArgumentException ignored) {
                        // тип из другой версии / a type from another version
                    }
                }
                out.append("\n\n").append(this.plugin.lang().raw(language, "rep-currency", "%currency%", currency.namePlural(),
                        "%total%", currency.format(this.storage().totalAll(currency.id())), "%in%", currency.format(in), "%out%", currency.format(outgoing),
                        "%count%", String.valueOf(count)));
                sources.sort(Comparator.comparing(Rows.Flow::sum).reversed());
                if (!sources.isEmpty()) {
                    out.append("\n").append(this.plugin.lang().raw(language, "rep-sources", "%list%", String.join(", ", sources.subList(0, Math.min(3, sources.size())).stream()
                            .map(flow -> this.plugin.lang().raw(language, "tx-" + flow.type().toLowerCase(Locale.ROOT)) + " " + currency.format(flow.sum())).toList())));
                }
                List<String> groups = currency.perWorldGroup() ? this.realMaps() : List.of(Currency.GLOBAL_GROUP);
                for (String group : groups) {
                    List<Rows.Top> top = this.plugin.top().top(currency, group);
                    if (!top.isEmpty()) {
                        List<String> names = new ArrayList<>();
                        for (Rows.Top row : top.subList(0, Math.min(size, top.size()))) {
                            names.add(row.name() + " " + currency.formatShort(row.balance()));
                        }
                        out.append("\n").append(currency.perWorldGroup() ? this.plugin.groupDisplayName(group) + ": " : "").append(String.join(", ", names));
                    }
                }
            }
        } catch (SQLException exception) {
            return "daily-report: " + exception.getMessage();
        }
        String text = Text.strip(Text.color(out.toString()));
        return text.length() > 1900 ? text.substring(0, 1900) + "…" : text;
    }
}

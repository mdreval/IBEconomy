package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Налог на неактивных: кто не заходил after-days дней, у того раз в interval-hours уходит процент в казну.
 * Inactivity tax: players absent for after-days lose a percent to the treasury every interval-hours.
 */
public final class InactiveTax extends Feature {

    public InactiveTax(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "inactive-tax";
    }

    @Override
    public void minute() {
        if (!this.primary()) {
            return;
        }
        long interval = Math.max(1, this.config.getLong("interval-hours", 24)) * 3_600_000L;
        try {
            long last = number(this.storage().getMeta("inactive-tax.last"), 0);
            long now = System.currentTimeMillis();
            if (last == 0) {
                this.storage().setMeta("inactive-tax.last", String.valueOf(now));
                return;
            }
            if (now - last < interval) {
                return;
            }
            this.storage().setMeta("inactive-tax.last", String.valueOf(now));
            this.run();
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Inactivity tax: " + exception.getMessage());
        }
    }

    /** Вызывать в фоне. / Call in background. */
    public int run() throws SQLException {
        long days = Math.max(1, this.config.getLong("after-days", 60));
        BigDecimal percent = this.money("percent", "5");
        BigDecimal minimum = this.money("min-balance", "1000");
        List<String> maps = this.list("maps");
        List<Currency> currencies = new ArrayList<>();
        for (String id : this.list("currencies")) {
            Currency currency = this.plugin.service().currencyManager().get(id);
            if (currency != null) {
                currencies.add(currency);
            }
        }
        if (currencies.isEmpty()) {
            for (Currency currency : this.plugin.service().currencyManager().all()) {
                if (!currency.protectedFromWipes()) {
                    currencies.add(currency);
                }
            }
        }
        this.accounts().flush();
        int count = 0;
        for (UUID uuid : this.storage().playersSeenBefore(System.currentTimeMillis() - days * 86_400_000L)) {
            if (uuid.equals(Treasury.ID) || org.bukkit.Bukkit.getPlayer(uuid) != null) {
                continue;
            }
            for (Currency currency : currencies) {
                for (Map.Entry<String, BigDecimal> entry : this.accounts().balancesByGroup(uuid, currency).entrySet()) {
                    if (entry.getValue().compareTo(minimum) < 0) {
                        continue;
                    }
                    if (!maps.isEmpty() && currency.perWorldGroup() && !this.onMap(maps, entry.getKey())) {
                        continue;
                    }
                    BigDecimal tax = currency.scale(percent(entry.getValue(), percent));
                    if (tax.signum() > 0 && this.accounts().withdraw(uuid, currency, entry.getKey(), tax, TxType.TAX, "inactive-tax", null,
                            "inactivity tax").success()) {
                        this.treasury().collect("inactive-tax", currency, entry.getKey(), tax, null);
                        count++;
                    }
                }
            }
        }
        if (count > 0) {
            this.plugin.getLogger().info("Inactivity tax charged from " + count + " balances.");
        }
        return count;
    }
}

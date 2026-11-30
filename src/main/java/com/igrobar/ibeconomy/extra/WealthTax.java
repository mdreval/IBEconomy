package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/**
 * Налог на богатство: раз в interval-hours процент с суммы сверх порога уходит в казну.
 * Wealth tax: every interval-hours a percent of the amount above the threshold goes to the treasury.
 */
public final class WealthTax extends Feature {

    public WealthTax(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "wealth-tax";
    }

    @Override
    public void minute() {
        if (!this.primary()) {
            return;
        }
        long interval = Math.max(1, this.config.getLong("interval-hours", 24)) * 3_600_000L;
        try {
            long last = number(this.storage().getMeta("wealth-tax.last"), 0);
            long now = System.currentTimeMillis();
            if (last == 0) {
                // первый запуск: отсчёт с этого момента / first start: count from now
                this.storage().setMeta("wealth-tax.last", String.valueOf(now));
                return;
            }
            if (now - last < interval) {
                return;
            }
            this.storage().setMeta("wealth-tax.last", String.valueOf(now));
            this.run();
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Wealth tax: " + exception.getMessage());
        }
    }

    /** Списать налог сейчас (вызывать в фоне). Возвращает число игроков. / Charge the tax now. */
    public int run() throws SQLException {
        BigDecimal threshold = this.money("threshold", "1000000");
        BigDecimal percent = this.money("percent", "0.5");
        List<String> maps = this.list("maps");
        List<String> exempt = new ArrayList<>();
        for (String name : this.list("exempt-players")) {
            exempt.add(name.toLowerCase(Locale.ROOT));
        }
        String permission = "ibeconomy.tax.exempt";
        this.accounts().flush();
        int count = 0;
        for (Currency currency : this.currencies()) {
            for (Rows.Balance row : this.storage().balancesOf(currency.id())) {
                if (row.uuid().equals(Treasury.ID) || row.balance().compareTo(threshold) <= 0) {
                    continue;
                }
                if (!maps.isEmpty() && currency.perWorldGroup() && !this.onMap(maps, row.group())) {
                    continue;
                }
                Player online = Bukkit.getPlayer(row.uuid());
                if (online != null && online.hasPermission(permission)) {
                    continue;
                }
                String name = this.accounts().account(row.uuid()).name();
                if (name != null && exempt.contains(name.toLowerCase(Locale.ROOT))) {
                    continue;
                }
                BigDecimal tax = currency.scale(percent(row.balance().subtract(threshold), percent));
                if (tax.signum() <= 0) {
                    continue;
                }
                if (this.accounts().withdraw(row.uuid(), currency, row.group(), tax, TxType.TAX, "wealth-tax", null, "wealth tax").success()) {
                    this.treasury().collect("wealth-tax", currency, row.group(), tax, null);
                    this.tell(row.uuid(), "tax-wealth-paid", "%amount%", currency.format(tax), "%threshold%", currency.format(threshold));
                    count++;
                }
            }
        }
        if (count > 0) {
            this.plugin.getLogger().info("Wealth tax charged from " + count + " balances.");
        }
        return count;
    }

    private List<Currency> currencies() {
        List<Currency> result = new ArrayList<>();
        for (String id : this.list("currencies")) {
            Currency currency = this.plugin.service().currencyManager().get(id);
            if (currency != null) {
                result.add(currency);
            }
        }
        if (result.isEmpty()) {
            result.add(this.plugin.service().currencyManager().primary());
        }
        return result;
    }
}

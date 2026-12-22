package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/**
 * Подоходный налог: процент с выбранных видов дохода (заработок, продажа, переводы...) уходит в казну.
 * Income tax: a percent of chosen income types (earnings, selling, transfers...) goes to the treasury.
 */
public final class IncomeTax extends Feature {
    public IncomeTax(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "income-tax";
    }

    @Override
    protected boolean enabledByDefault() {
        return false;
    }

    /** Облагается ли этот тип дохода. / Whether this income type is taxed. */
    boolean taxed(TxType type) {
        List<String> types = this.list("types");
        if (types.isEmpty()) {
            return type == TxType.EARN || type == TxType.SELL || type == TxType.SIGN_SELL || type == TxType.JOB || type == TxType.CHEST_SELL;
        }
        for (String entry : types) {
            if (entry.toUpperCase(Locale.ROOT).replace('-', '_').equals(type.name())) {
                return true;
            }
        }
        return false;
    }

    /** Вызывается после каждого изменения баланса. / Called after every balance change. */
    public void changed(UUID uuid, Currency currency, String group, TxType type, BigDecimal oldBalance, BigDecimal newBalance) {
        if (!this.enabled || type == TxType.TAX || newBalance.compareTo(oldBalance) <= 0 || !this.taxed(type)) {
            return;
        }
        String only = this.config.getString("currency", "");
        if (only != null && !only.isBlank() && !only.equalsIgnoreCase(currency.id())) {
            return;
        }
        if (this.onMap(this.list("disabled-maps"), group)) {
            return;
        }
        Player player = Bukkit.getPlayer(uuid);
        if (player != null && player.hasPermission("ibeconomy.tax.exempt")) {
            return;
        }
        BigDecimal income = newBalance.subtract(oldBalance);
        if (income.compareTo(this.money("min-income", "0")) < 0) {
            return;
        }
        BigDecimal tax = currency.scale(percent(income, this.money("percent", "5")));
        if (tax.signum() <= 0) {
            return;
        }
        this.plugin.tasks().async(() -> {
            if (this.accounts().withdraw(uuid, currency, group, tax, TxType.TAX, "income-tax", null, "income tax " + type.name().toLowerCase(Locale.ROOT)).success()) {
                this.treasury().collect("income-tax", currency, group, tax, "income tax");
            }
        });
    }
}

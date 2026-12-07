package com.igrobar.ibeconomy.hook;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;

/**
 * Плейсхолдеры %ibeco_...%. Валюта без указания — основная.
 * %ibeco_balance%, %ibeco_balance_formatted%, %ibeco_balance_short%,
 * %ibeco_balance_<currency>[_formatted|_short]%, %ibeco_balance_<currency>_<group>[_formatted|_short]%,
 * %ibeco_top_<currency>_<n>_name%, %ibeco_top_<currency>_<n>_value[_formatted]%, %ibeco_top_<currency>_position%,
 * %ibeco_currency_<currency>_symbol|name|plural%, %ibeco_group%, %ibeco_server_total_<currency>[_formatted]%, %ibeco_paytoggle%
 */
public final class PlaceholderHook extends PlaceholderExpansion {
    private final IBEconomy plugin;

    public PlaceholderHook(IBEconomy plugin) {
        this.plugin = plugin;
    }

    @Override public String getIdentifier() { return "ibeco"; }
    @Override public String getAuthor() { return "Igrobar"; }
    @Override public String getVersion() { return this.plugin.getDescription().getVersion(); }
    @Override public boolean persist() { return true; }
    @Override public boolean canRegister() { return true; }

    @Override
    public String onRequest(OfflinePlayer player, String params) {
        try {
            return this.resolve(player, params.toLowerCase(Locale.ROOT));
        } catch (RuntimeException exception) {
            return "";
        }
    }

    private String resolve(OfflinePlayer player, String params) {
        return Placeholders.resolve(this.plugin, player, params);
    }
}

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
public final class PlaceholderHook extends PlaceholderExpansion implements me.clip.placeholderapi.expansion.Relational {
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

    /** 1.5.4: %rel_ibeco_rank%, %rel_ibeco_rank_prefix% — на языке того, кто смотрит (TAB). / In the viewer's language (TAB). */
    @Override
    public String onPlaceholderRequest(org.bukkit.entity.Player viewer, org.bukkit.entity.Player target, String params) {
        try {
            String key = params.toLowerCase(Locale.ROOT);
            if (target != null && key.equals("sticker") && this.plugin.extras() != null) {
                return this.plugin.extras().stickers().text(target.getUniqueId(), this.plugin.lang().languageOf(viewer == null ? target : viewer), false);
            }
            return target != null && (key.equals("rank") || key.equals("rank_prefix")) && this.plugin.extras() != null
                    ? this.plugin.extras().ranks().relational(viewer == null ? target : viewer, target, key) : null;
        } catch (RuntimeException exception) {
            return "";
        }
    }

    private String resolve(OfflinePlayer player, String params) {
        return Placeholders.resolve(this.plugin, player, params);
    }
}

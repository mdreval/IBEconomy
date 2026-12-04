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
        var service = this.plugin.service();
        var currencies = service.currencyManager();
        String[] parts = params.split("_");
        String style = "";
        int end = parts.length;
        if (end > 1 && (parts[end - 1].equals("formatted") || parts[end - 1].equals("short"))) {
            style = parts[end - 1];
            end--;
        }
        switch (parts[0]) {
            case "balance": {
                if (player == null) {
                    return "";
                }
                Currency currency = end >= 2 ? currencies.get(parts[1]) : currencies.primary();
                if (currency == null) {
                    return "";
                }
                String group = service.groupOf(player.getUniqueId());
                if (end >= 3) {
                    // карта: группа (survival_group), коротко (survival) или мир / map: group, short name or world
                    String raw = join(parts, 2, end);
                    String resolved = service.groups().resolve(raw);
                    group = resolved == null ? raw : resolved;
                }
                BigDecimal balance = service.accounts().balance(player.getUniqueId(), currency, group);
                return this.style(currency, balance, style);
            }
            case "top": {
                // top_<currency>_<n>_name | top_<currency>_<n>_value | top_<currency>_position
                if (end < 3) {
                    return "";
                }
                Currency currency = currencies.get(parts[1]);
                if (currency == null) {
                    return "";
                }
                String group = player == null ? com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP : service.groupOf(player.getUniqueId());
                if (parts[2].equals("position")) {
                    int position = player == null ? 0 : this.plugin.top().position(currency, group, player.getUniqueId());
                    return position == 0 ? "-" : String.valueOf(position);
                }
                int index = Integer.parseInt(parts[2]) - 1;
                List<Rows.Top> top = this.plugin.top().top(currency, group);
                if (index < 0 || index >= top.size() || end < 4) {
                    return end >= 4 && parts[3].equals("name") ? "-" : "";
                }
                Rows.Top entry = top.get(index);
                return parts[3].equals("name") ? (entry.name() == null ? "?" : entry.name()) : this.style(currency, entry.balance(), style);
            }
            case "currency": {
                Currency currency = end >= 2 ? currencies.get(parts[1]) : currencies.primary();
                if (currency == null || end < 3) {
                    return "";
                }
                return switch (parts[2]) {
                    case "symbol" -> currency.symbol();
                    case "name" -> currency.name();
                    case "plural" -> currency.namePlural();
                    default -> "";
                };
            }
            case "group":
                return player == null ? "" : this.plugin.groupDisplayName(service.groupOf(player.getUniqueId()), player.getPlayer());
            case "server": {
                if (end < 3 || !parts[1].equals("total")) {
                    return "";
                }
                Currency currency = currencies.get(parts[2]);
                if (currency == null) {
                    return "";
                }
                String group = player == null ? com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP : service.groupOf(player.getUniqueId());
                return this.style(currency, this.plugin.top().total(currency, group), style);
            }
            case "bank": {
                // 1.1.5: вклад в банке на карте игрока / bank savings on the player's map
                if (player == null || !this.plugin.settings().bankEnabled || this.plugin.bank() == null) {
                    return "";
                }
                Currency wallet = this.plugin.bank().walletCurrency();
                String group = service.groupOf(player.getUniqueId());
                if (end >= 2) {
                    String raw = join(parts, 1, end);
                    String resolved = service.groups().resolve(raw);
                    group = resolved == null ? raw : resolved;
                }
                BigDecimal saved = service.accounts().balance(player.getUniqueId(), com.igrobar.ibeconomy.feature.Bank.savings(wallet), group);
                return this.style(wallet, saved, style);
            }
            case "paytoggle":
                return player == null ? "" : String.valueOf(!service.accounts().account(player.getUniqueId()).payToggleOff());
            default:
                // функции 1.1: казна, кредиты, лотерея и т. д. / 1.1 features: treasury, loans, lottery...
                return this.plugin.extras() == null ? null : this.plugin.extras().placeholder(player, params);
        }
    }

    private String style(Currency currency, BigDecimal value, String style) {
        return switch (style) {
            case "formatted" -> currency.format(value);
            case "short" -> currency.formatShort(value);
            default -> currency.scale(value).toPlainString();
        };
    }

    private static String join(String[] parts, int from, int to) {
        StringBuilder builder = new StringBuilder();
        for (int i = from; i < to; i++) {
            if (builder.length() > 0) {
                builder.append('_');
            }
            builder.append(parts[i]);
        }
        return builder.toString();
    }
}

package com.igrobar.ibeconomy.hook;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import org.bukkit.OfflinePlayer;

/**
 * Свои плейсхолдеры %ibeco_...% без PlaceholderAPI (для голограмм и торговцев).
 * Own %ibeco_...% placeholders without PlaceholderAPI (for holograms and traders).
 */
public final class Placeholders {
    private Placeholders() {
    }

    /** params — всё после ibeco_. / params — everything after ibeco_. */
    public static String resolve(IBEconomy plugin, OfflinePlayer player, String params) {
        try {
            return new Placeholders.Impl(plugin).resolve(player, params.toLowerCase(Locale.ROOT));
        } catch (RuntimeException exception) {
            return "";
        }
    }

    /** Игроков в сети на каждой карте. / Players online on every map. */
    public static java.util.Map<String, Integer> onlineByMap(IBEconomy plugin) {
        java.util.Map<String, Integer> out = new java.util.HashMap<>();
        for (org.bukkit.entity.Player online : org.bukkit.Bukkit.getOnlinePlayers()) {
            try {
                out.merge(plugin.service().groups().groupOf(online.getWorld().getName()), 1, Integer::sum);
            } catch (RuntimeException ignored) {
                // мир выгружается / the world is unloading
            }
        }
        return out;
    }

    /**
     * Карты с игроками: «Анархия 5 · Вирус 2». Без карт из no-income-maps (хаб). / Maps with players, without no-income maps.
     */
    public static String onlineMaps(IBEconomy plugin) {
        java.util.Map<String, Integer> counts = onlineByMap(plugin);
        java.util.Set<String> skip = new java.util.HashSet<>();
        for (String entry : plugin.getConfig().getStringList("no-income-maps")) {
            String resolved = plugin.service().groups().resolve(entry);
            skip.add(resolved == null ? entry : resolved);
        }
        List<String> parts = new java.util.ArrayList<>();
        for (String group : plugin.service().groups().asMap().keySet()) {
            if (skip.contains(group) || group.equalsIgnoreCase("default")) {
                continue;
            }
            parts.add("&f" + plugin.groupDisplayName(group) + " &a" + counts.getOrDefault(group, 0));
        }
        return String.join(" &8• ", parts);
    }

    private static final class Impl {
        private final IBEconomy plugin;

        Impl(IBEconomy plugin) {
            this.plugin = plugin;
        }

    String resolve(OfflinePlayer player, String params) {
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
            case "online": {
                // 1.4.1: %ibeco_online%, %ibeco_online_maps% (каждая карта), %ibeco_online_<карта>%
                if (end == 1) {
                    return String.valueOf(org.bukkit.Bukkit.getOnlinePlayers().size());
                }
                String map = String.join("_", java.util.Arrays.copyOfRange(parts, 1, end));
                if (map.equals("maps")) {
                    return onlineMaps(this.plugin);
                }
                String group = service.groups().resolve(map);
                return String.valueOf(onlineByMap(this.plugin).getOrDefault(group == null ? map : group, 0));
            }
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
}

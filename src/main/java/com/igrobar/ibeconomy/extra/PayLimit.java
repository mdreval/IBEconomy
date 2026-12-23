package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

/**
 * Лимит переводов в сутки на игрока (против продажи игровых денег за реальные). / Daily transfer limit per player.
 * Данные: player_data "paid:&lt;валюта&gt;" = "день;сумма". / Data: "day;sum".
 */
public final class PayLimit extends Feature {
    private final Map<String, BigDecimal> sent = new ConcurrentHashMap<>();
    private final Map<String, String> days = new ConcurrentHashMap<>();

    public PayLimit(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.sent.keySet().removeIf(key -> key.startsWith(uuid.toString()));
        this.days.keySet().removeIf(key -> key.startsWith(uuid.toString()));
    }

    @Override
    protected String path() {
        return "pay-limit";
    }

    /** Лимит валюты; null — нет. / Currency limit; null — none. */
    BigDecimal limit(Currency currency) {
        String value = this.config.getString("limits." + currency.id());
        BigDecimal limit = value == null ? null : Money.parse(value);
        return limit == null || limit.signum() <= 0 ? null : limit;
    }

    BigDecimal sentToday(UUID uuid, Currency currency) {
        String key = uuid + ":" + currency.id();
        String day = today();
        if (!day.equals(this.days.get(key))) {
            String value = this.data(uuid, "paid:" + currency.id());
            BigDecimal sum = BigDecimal.ZERO;
            if (value != null && value.startsWith(day + ";")) {
                BigDecimal parsed = Money.parse(value.substring(value.indexOf(';') + 1));
                sum = parsed == null ? BigDecimal.ZERO : parsed;
            }
            this.sent.put(key, sum);
            this.days.put(key, day);
        }
        return this.sent.getOrDefault(key, BigDecimal.ZERO);
    }

    /** Можно ли отправить сумму; если нет — сообщение игроку. / Whether the amount may be sent. */
    public boolean allow(Player player, Currency currency, BigDecimal amount) {
        if (!this.enabled || player.hasPermission("ibeconomy.bypass.paylimit")) {
            return true;
        }
        BigDecimal limit = this.limit(currency);
        if (limit == null) {
            return true;
        }
        BigDecimal left = limit.subtract(this.sentToday(player.getUniqueId(), currency));
        if (amount.compareTo(left) <= 0) {
            return true;
        }
        this.send(player, "pay-limit-reached", "%limit%", currency.format(limit), "%left%", currency.format(left.max(BigDecimal.ZERO)));
        return false;
    }

    /** Учесть отправленную сумму. / Count a sent amount. */
    public void add(UUID uuid, Currency currency, BigDecimal amount) {
        if (!this.enabled || this.limit(currency) == null) {
            return;
        }
        String key = uuid + ":" + currency.id();
        BigDecimal total = this.sentToday(uuid, currency).add(amount);
        this.sent.put(key, total);
        String value = today() + ";" + total.toPlainString();
        this.plugin.tasks().async(() -> this.data(uuid, "paid:" + currency.id(), value));
    }

    /** %ibeco_pay_left_<валюта>% (+ _formatted / _short). */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        String base = unstyled(params);
        if (!base.startsWith("pay_left") || player == null) {
            return null;
        }
        Currency currency = base.length() > "pay_left_".length() ? this.plugin.service().currencyManager().get(base.substring("pay_left_".length())) : this.currency();
        if (currency == null) {
            return "";
        }
        BigDecimal limit = this.limit(currency);
        if (limit == null) {
            return "∞";
        }
        return style(currency, limit.subtract(this.sentToday(player.getUniqueId(), currency)).max(BigDecimal.ZERO), params);
    }
}

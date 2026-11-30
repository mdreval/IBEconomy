package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Ежедневная награда с серией: каждый день подряд сумма растёт, пропуск сбрасывает серию.
 * Daily reward with a streak: the amount grows every day in a row, missing a day resets the streak.
 * Данные: player_data "daily" = "время;серия". / Data: "time;streak".
 */
public final class Daily extends Feature {
    private final Map<UUID, long[]> cache = new ConcurrentHashMap<>();

    public Daily(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "daily";
    }

    /** [время последней награды, серия]. / [last claim time, streak]. */
    long[] state(UUID uuid) {
        return this.cache.computeIfAbsent(uuid, key -> {
            String value = this.data(key, "daily");
            if (value == null) {
                return new long[] {0, 0};
            }
            String[] parts = value.split(";");
            return new long[] {number(parts[0], 0), parts.length > 1 ? number(parts[1], 0) : 0};
        });
    }

    long cooldown() {
        return Math.max(1, this.config.getLong("cooldown-hours", 20)) * 3_600_000L;
    }

    long waitLeft(UUID uuid) {
        long[] state = this.state(uuid);
        return state[0] + this.cooldown() - System.currentTimeMillis();
    }

    /** Сколько дадут за серию streak с учётом прав игрока. / Amount for a streak including permissions. */
    BigDecimal amount(Player player, long streak) {
        BigDecimal base = this.money("amount", "100");
        BigDecimal bonus = this.money("streak-bonus", "50");
        long max = Math.max(1, this.config.getLong("max-streak", 7));
        BigDecimal value = base.add(bonus.multiply(BigDecimal.valueOf(Math.min(streak, max) - 1)));
        BigDecimal multiplier = BigDecimal.ONE;
        ConfigurationSection multipliers = this.config.getConfigurationSection("multipliers");
        if (multipliers != null) {
            for (String permission : multipliers.getKeys(true)) {
                if (multipliers.isConfigurationSection(permission) || !player.hasPermission(permission)) {
                    continue;
                }
                BigDecimal candidate = this.money(multipliers, permission, "1");
                if (candidate.compareTo(multiplier) > 0) {
                    multiplier = candidate;
                }
            }
        }
        return value.multiply(multiplier);
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().async(() -> {
            this.cache.remove(player.getUniqueId());
            if (this.config.getBoolean("remind-on-join", true) && this.waitLeft(player.getUniqueId()) <= 0) {
                this.send(player, "daily-ready");
            }
        });
    }

    @Override
    public List<BaseCommand> commands() {
        Daily daily = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("daily"), this.commandAliases(List.of("reward")), "ibeconomy.daily") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                String group = this.plugin.service().groupOf(player.getUniqueId());
                if (daily.onMap(daily.list("disabled-maps"), group)) {
                    this.send(sender, "feature-not-here");
                    return;
                }
                this.async(() -> daily.claim(player, group));
            }
        });
    }

    synchronized void claim(Player player, String group) {
        UUID uuid = player.getUniqueId();
        long left = this.waitLeft(uuid);
        if (left > 0) {
            this.send(player, "daily-wait", "%time%", duration(left));
            return;
        }
        long[] state = this.state(uuid);
        long now = System.currentTimeMillis();
        long reset = Math.max(1, this.config.getLong("reset-after-hours", 48)) * 3_600_000L;
        long streak = state[0] > 0 && now - state[0] <= reset ? state[1] + 1 : 1;
        Currency currency = this.currency();
        BigDecimal amount = currency.scale(this.amount(player, streak));
        if (!this.accounts().deposit(uuid, currency, currency.storageGroup(group), amount, TxType.DAILY, "daily", null, "daily day " + streak).success()) {
            this.send(player, "result-failed", "%error%", "deposit");
            return;
        }
        state[0] = now;
        state[1] = streak;
        this.data(uuid, "daily", now + ";" + streak);
        this.send(player, "daily-claimed", "%amount%", currency.format(amount), "%streak%", String.valueOf(streak));
    }

    /** %ibeco_daily_streak%, %ibeco_daily_ready%, %ibeco_daily_next%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("daily_") || player == null) {
            return null;
        }
        UUID uuid = player.getUniqueId();
        return switch (params) {
            case "daily_streak" -> {
                long[] state = this.state(uuid);
                long reset = Math.max(1, this.config.getLong("reset-after-hours", 48)) * 3_600_000L;
                yield String.valueOf(state[0] > 0 && System.currentTimeMillis() - state[0] <= reset ? state[1] : 0);
            }
            case "daily_ready" -> String.valueOf(this.waitLeft(uuid) <= 0);
            case "daily_next" -> {
                long left = this.waitLeft(uuid);
                yield left <= 0 ? "0m" : duration(left);
            }
            default -> null;
        };
    }
}

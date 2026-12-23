package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

/**
 * Защита от аномалий: если игрок за короткое время получил слишком много (дюп, баг магазина, взлом),
 * админы получают предупреждение, а при freeze: true — игрок «замораживается» (не может переводить,
 * выписывать чеки, менять валюту и снимать из банка), пока админ не разморозит.
 *
 * Anomaly protection: when a player receives too much in a short time (dupe, shop bug, hacked account),
 * admins are warned, and with freeze: true the player is frozen (cannot pay, write banknotes,
 * exchange or withdraw from the bank) until an admin unfreezes them.
 */
public final class Guard {
    /** Эти операции не считаются доходом: деньги админа, свои деньги, импорт. / Not counted as income. */
    private static final Set<TxType> IGNORED = EnumSet.of(TxType.ADMIN_GIVE, TxType.ADMIN_SET, TxType.ADMIN_TAKE, TxType.SET, TxType.RESET,
            TxType.IMPORT, TxType.RESTORE, TxType.BANK_IN, TxType.BANK_OUT, TxType.INTEREST, TxType.EXCHANGE_IN, TxType.DONATE);

    private record Entry(long time, BigDecimal amount) {
    }

    private final IBEconomy plugin;
    private final Map<String, Deque<Entry>> income = new ConcurrentHashMap<>();
    private final Map<UUID, Boolean> frozen = new ConcurrentHashMap<>();
    private final Map<String, Long> lastAlert = new ConcurrentHashMap<>();

    public Guard(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** Загрузить замороженных игроков (в фоне при запуске). / Load frozen players. */
    public void load() {
        try {
            for (UUID uuid : this.plugin.service().accounts().storage().allData("frozen").keySet()) {
                this.frozen.put(uuid, Boolean.TRUE);
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Could not load frozen players: " + exception.getMessage());
        }
    }

    public boolean isFrozen(UUID uuid) {
        return this.frozen.containsKey(uuid);
    }

    public Set<UUID> frozen() {
        return Set.copyOf(this.frozen.keySet());
    }

    /** Заморозить / разморозить (вызывать в фоне). / Freeze or unfreeze (call in background). */
    public void setFrozen(UUID uuid, boolean value, String reason) throws SQLException {
        this.plugin.service().accounts().storage().setData(uuid, "frozen", value ? reason : null);
        if (value) {
            this.frozen.put(uuid, Boolean.TRUE);
        } else {
            this.frozen.remove(uuid);
            this.income.keySet().removeIf(key -> key.startsWith(uuid + ":"));
        }
        if (this.plugin.network() != null) {
            this.plugin.network().freeze(uuid, value);
        }
    }

    /** Заморозка, сделанная на другом сервере сети. / A freeze made on another server of the network. */
    public void applyRemote(UUID uuid, boolean value) {
        if (value) {
            this.frozen.put(uuid, Boolean.TRUE);
        } else {
            this.frozen.remove(uuid);
            this.income.keySet().removeIf(key -> key.startsWith(uuid + ":"));
        }
    }

    /** Вызывается при каждом изменении баланса (любой поток). / Called on every balance change (any thread). */
    public void changed(UUID uuid, Currency currency, TxType type, BigDecimal oldBalance, BigDecimal newBalance, String reason) {
        var settings = this.plugin.settings();
        // Снятие со своего общего счёта — не доход. / Taking money from your own shared account is not income.
        if (!settings.protectionEnabled || IGNORED.contains(type) || currency.id().endsWith("-bank")
                || (reason != null && reason.startsWith("from account "))) {
            return;
        }
        BigDecimal delta = newBalance.subtract(oldBalance);
        if (delta.signum() <= 0) {
            return;
        }
        String limitText = settings.protectionLimits.get(currency.id());
        BigDecimal limit = limitText == null ? null : Money.parse(limitText);
        if (limit == null || limit.signum() <= 0) {
            return;
        }
        long now = System.currentTimeMillis();
        long window = settings.protectionWindowMinutes * 60_000L;
        String key = uuid + ":" + currency.id();
        BigDecimal total = BigDecimal.ZERO;
        Deque<Entry> entries = this.income.computeIfAbsent(key, k -> new ArrayDeque<>());
        synchronized (entries) {
            entries.addLast(new Entry(now, delta));
            while (!entries.isEmpty() && entries.peekFirst().time() < now - window) {
                entries.pollFirst();
            }
            for (Entry entry : entries) {
                total = total.add(entry.amount());
            }
        }
        if (total.compareTo(limit) < 0) {
            return;
        }
        // 1.5.2: взносы в клан — не доход игрока: счёт клана не проверяется и не замораживается
        // 1.5.2: clan deposits are not a player's income: a clan account is neither reported nor frozen
        if (this.plugin.extras() != null && this.plugin.extras().clanSystem() != null && this.plugin.extras().clanSystem().clanAccount(uuid)) {
            return;
        }
        Long last = this.lastAlert.get(key);
        if (last != null && last > now - window) {
            return;
        }
        this.lastAlert.put(key, now);
        OfflinePlayer player = Bukkit.getOfflinePlayer(uuid);
        String name = player.getName() == null ? uuid.toString() : player.getName();
        String amount = currency.format(total);
        boolean freeze = settings.protectionFreeze && !(player.isOnline() && player.getPlayer() != null
                && player.getPlayer().hasPermission("ibeconomy.protection.bypass"));
        this.plugin.audit("PROTECTION: " + name + " received " + total.toPlainString() + " " + currency.id() + " in "
                + settings.protectionWindowMinutes + " min (last: " + type + ")" + (freeze ? " — frozen" : ""));
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online.hasPermission("ibeconomy.protection.alerts")) {
                this.plugin.lang().send(online, freeze ? "protection-alert-frozen" : "protection-alert", "%player%", name, "%amount%", amount,
                        "%minutes%", String.valueOf(settings.protectionWindowMinutes));
            }
        }
        if (freeze) {
            this.frozen.put(uuid, Boolean.TRUE);
            String why = "auto " + total.toPlainString() + " " + currency.id();
            this.plugin.tasks().async(() -> {
                try {
                    this.setFrozen(uuid, true, why);
                } catch (SQLException exception) {
                    this.plugin.getLogger().warning("Could not freeze " + name + ": " + exception.getMessage());
                }
            });
        }
    }

    /** true и сообщение игроку, если он заморожен. / true and a message if the player is frozen. */
    public boolean blocked(Player player) {
        if (this.isFrozen(player.getUniqueId())) {
            this.plugin.lang().send(player, "protection-frozen");
            return true;
        }
        return false;
    }
}

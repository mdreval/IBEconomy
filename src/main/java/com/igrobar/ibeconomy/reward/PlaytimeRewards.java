package com.igrobar.ibeconomy.reward;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.config.Settings;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Награда за время в игре, как в CMI: каждые N минут активной игры — деньги.
 * Если игрок стоит на месте дольше afk-minutes, время не идёт.
 */
public final class PlaytimeRewards implements Listener {
    private final IBEconomy plugin;
    private final Map<UUID, Long> lastActivity = new ConcurrentHashMap<>();
    private final Map<UUID, Integer> activeMinutes = new ConcurrentHashMap<>();

    public PlaytimeRewards(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /**
     * Стоит ли игрок без дела дольше minutes (0 — никогда не AFK).
     * Whether the player has been idle for longer than minutes (0 — never AFK).
     */
    public boolean isAfk(UUID uuid, int minutes) {
        if (minutes <= 0) {
            return false;
        }
        Long last = this.lastActivity.get(uuid);
        return last != null && System.currentTimeMillis() - last > minutes * 60_000L;
    }

    private void touch(Player player) {
        this.lastActivity.put(player.getUniqueId(), System.currentTimeMillis());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(PlayerJoinEvent event) {
        this.touch(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onQuit(PlayerQuitEvent event) {
        this.lastActivity.remove(event.getPlayer().getUniqueId());
        this.activeMinutes.remove(event.getPlayer().getUniqueId());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        Location from = event.getFrom();
        Location to = event.getTo();
        if (to == null) {
            return;
        }
        if (from.getBlockX() != to.getBlockX() || from.getBlockZ() != to.getBlockZ() || from.getBlockY() != to.getBlockY()
                || Math.abs(from.getYaw() - to.getYaw()) > 15 || Math.abs(from.getPitch() - to.getPitch()) > 15) {
            this.touch(event.getPlayer());
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onChat(AsyncPlayerChatEvent event) {
        this.touch(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        this.touch(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onInteract(PlayerInteractEvent event) {
        this.touch(event.getPlayer());
    }

    /** Раз в минуту (в фоне). / Once a minute (in background). */
    public void tick() {
        Settings settings = this.plugin.settings();
        if (!settings.rewardsEnabled || settings.rewards.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        long afk = settings.rewardAfkMinutes * 60_000L;
        for (Player player : Bukkit.getOnlinePlayers()) {
            UUID uuid = player.getUniqueId();
            long last = this.lastActivity.getOrDefault(uuid, now);
            if (afk > 0 && now - last > afk) {
                continue;
            }
            // На выключенных картах (например, хаб) время не идёт. / Time does not count on disabled maps.
            String map = this.plugin.service().groups().groupOf(player.getWorld().getName());
            if (onMap(settings.rewardDisabledMaps, map)) {
                continue;
            }
            int minutes = this.activeMinutes.merge(uuid, 1, Integer::sum);
            if (minutes >= settings.rewardIntervalMinutes) {
                this.activeMinutes.put(uuid, 0);
                this.give(player, settings);
            }
        }
    }

    /** Есть ли карта в списке (имя группы, короткое имя или мир). / Whether the map is in the list. */
    private boolean onMap(List<String> list, String map) {
        for (String entry : list) {
            String resolved = this.plugin.service().groups().resolve(entry);
            if (map.equalsIgnoreCase(resolved == null ? entry : resolved)) {
                return true;
            }
        }
        return false;
    }

    private void give(Player player, Settings settings) {
        String map = this.plugin.service().groups().groupOf(player.getWorld().getName());
        List<Settings.Reward> matching = new ArrayList<>();
        for (Settings.Reward reward : settings.rewards) {
            if (!reward.maps().isEmpty() && !onMap(reward.maps(), map)) {
                continue;
            }
            if (reward.permission() == null || reward.permission().isBlank() || player.hasPermission(reward.permission())) {
                matching.add(reward);
            }
        }
        if (matching.isEmpty()) {
            return;
        }
        if (!settings.rewardAllMatching) {
            Settings.Reward best = matching.get(0);
            BigDecimal bestAmount = amount(best);
            for (Settings.Reward reward : matching) {
                BigDecimal value = amount(reward);
                if (value.compareTo(bestAmount) > 0) {
                    best = reward;
                    bestAmount = value;
                }
            }
            matching = List.of(best);
        }
        for (Settings.Reward reward : matching) {
            Currency currency = reward.currency() == null || reward.currency().isBlank()
                    ? this.plugin.service().currencyManager().primary() : this.plugin.service().currencyManager().get(reward.currency());
            BigDecimal value = amount(reward);
            if (currency != null && value.signum() > 0) {
                EconomyResult result = this.plugin.service().accounts().deposit(player.getUniqueId(), currency,
                        this.plugin.service().groupOf(player.getUniqueId()), value, TxType.REWARD, "playtime", null, "playtime " + reward.id());
                if (result.success()) {
                    this.plugin.lang().send(player, "reward-received", "%amount%", currency.format(currency.scale(value)),
                            "%minutes%", String.valueOf(settings.rewardIntervalMinutes));
                }
            }
            for (String command : reward.commands()) {
                String line = command.replace("%player%", player.getName()).replace("%uuid%", player.getUniqueId().toString());
                this.plugin.tasks().global(() -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), line.startsWith("/") ? line.substring(1) : line));
            }
        }
    }

    private static BigDecimal amount(Settings.Reward reward) {
        BigDecimal value = Money.parse(reward.amount());
        return value == null ? BigDecimal.ZERO : value;
    }
}

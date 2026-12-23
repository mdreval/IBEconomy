package com.igrobar.ibeconomy.listener;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.Account;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/** Загрузка балансов при входе, сохранение при выходе, смена карты. */
public final class PlayerListener implements Listener {
    private final IBEconomy plugin;

    public PlayerListener(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** Все валюты и все карты игрока загружаются ещё до того, как он появится в мире. */
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPreLogin(AsyncPlayerPreLoginEvent event) {
        if (event.getLoginResult() != AsyncPlayerPreLoginEvent.Result.ALLOWED) {
            return;
        }
        try {
            this.plugin.service().accounts().load(event.getUniqueId(), event.getName());
            if (this.plugin.network() != null) {
                // Игрок мог тратить деньги на другом сервере сети. / The player may have spent money on another server.
                this.plugin.service().accounts().refresh(event.getUniqueId());
                if (this.plugin.extras() != null) {
                    this.plugin.extras().forget(event.getUniqueId());
                }
                if (this.plugin.bank() != null) {
                    this.plugin.bank().forget(event.getUniqueId());
                }
            }
        } catch (RuntimeException exception) {
            this.plugin.getLogger().log(Level.SEVERE, "Could not load balances of " + event.getName(), exception);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        var accounts = this.plugin.service().accounts();
        Account account = accounts.account(player.getUniqueId());
        long lastSeen = account.lastSeen();
        accounts.setOnline(player.getUniqueId(), player.getName(), true, this.plugin.service().groupOf(player));
        if (this.plugin.network() != null) {
            this.plugin.network().moved(player.getUniqueId(), this.plugin.service().groupOf(player));
        }
        this.plugin.syncTopExempt(player);
        if (this.plugin.extras() != null) {
            this.plugin.extras().join(player);
        }
        if (this.plugin.settings().offlineIncomeMessage && lastSeen > 0) {
            this.plugin.tasks().async(() -> this.offlineIncome(player, lastSeen));
        }
    }

    private void offlineIncome(Player player, long since) {
        try {
            this.plugin.service().accounts().flush();
            List<Rows.Income> income = this.plugin.service().accounts().storage().incomeSince(player.getUniqueId(), since);
            for (Rows.Income row : income) {
                Currency currency = this.plugin.service().currencyManager().get(row.currency());
                if (currency != null && row.amount().compareTo(BigDecimal.ZERO) > 0) {
                    this.plugin.lang().send(player, "offline-income", "%amount%", currency.format(row.amount()), "%count%", String.valueOf(row.count()));
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().log(Level.FINE, "Offline income query failed", exception);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorldChange(PlayerChangedWorldEvent event) {
        this.plugin.service().accounts().setGroup(event.getPlayer().getUniqueId(), this.plugin.service().groupOf(event.getPlayer()));
        if (this.plugin.network() != null) {
            this.plugin.network().moved(event.getPlayer().getUniqueId(), this.plugin.service().groupOf(event.getPlayer()));
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        this.plugin.service().accounts().setOnline(player.getUniqueId(), player.getName(), false, this.plugin.service().groupOf(player));
        this.plugin.tasks().async(() -> this.plugin.service().accounts().flush());
        if (this.plugin.network() != null) {
            // через секунду, когда всё об игроке записано: новый сервер перечитает его данные
            // in a second, when everything about the player is saved: the new server re-reads their data
            this.plugin.tasks().globalLater(() -> {
                if (this.plugin.network() != null) {
                    this.plugin.network().left(player.getUniqueId());
                }
            }, 20L);
        }
    }
}

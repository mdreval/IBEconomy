package com.igrobar.ibeconomy;

import com.igrobar.ibeconomy.account.Account;
import com.igrobar.ibeconomy.account.AccountManager;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.api.IBEconomyAPI;
import com.igrobar.ibeconomy.config.WorldGroups;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.currency.CurrencyManager;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Collection;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

/** Удобные операции поверх AccountManager для команд, Vault и API. */
public final class EcoService implements IBEconomyAPI {
    private final AccountManager accounts;
    private final CurrencyManager currencies;
    private final WorldGroups groups;

    public EcoService(AccountManager accounts, CurrencyManager currencies, WorldGroups groups) {
        this.accounts = accounts;
        this.currencies = currencies;
        this.groups = groups;
    }

    public AccountManager accounts() {
        return this.accounts;
    }

    public CurrencyManager currencyManager() {
        return this.currencies;
    }

    public WorldGroups groups() {
        return this.groups;
    }

    /** Текущая карта игрока (для игрока не в сети — последняя). / The player's current (or last) map. */
    public String groupOf(UUID uuid) {
        Account cached = this.accounts.cached(uuid);
        if (cached != null && cached.currentGroup() != null) {
            return cached.currentGroup();
        }
        Player player = Bukkit.getPlayer(uuid);
        if (player != null) {
            return this.groups.groupOf(player.getWorld().getName());
        }
        Account account = this.accounts.account(uuid);
        return account.currentGroup() == null ? WorldGroups.DEFAULT_GROUP : account.currentGroup();
    }

    public String groupOf(Player player) {
        return this.groups.groupOf(player.getWorld().getName());
    }

    /** Группа хранения для валюты и карты игрока. / Storage group for the currency and the player's map. */
    public String storageGroup(Currency currency, UUID uuid) {
        return currency.perWorldGroup() ? this.groupOf(uuid) : Currency.GLOBAL_GROUP;
    }

    public BigDecimal balance(UUID uuid, Currency currency) {
        return this.accounts.balance(uuid, currency, this.groupOf(uuid));
    }

    /**
     * Игрок по имени: онлайн, затем база, затем Bukkit. null — ни разу не заходил.
     * Player by name: online, then database, then Bukkit. null — never joined.
     */
    public OfflineTarget find(String name) {
        Player online = Bukkit.getPlayerExact(name);
        if (online != null) {
            return new OfflineTarget(online.getUniqueId(), online.getName());
        }
        try {
            Rows.Player row = this.accounts.storage().findByName(name);
            if (row != null) {
                return new OfflineTarget(row.uuid(), row.name());
            }
        } catch (SQLException ignored) {
            // упадём на Bukkit
        }
        @SuppressWarnings("deprecation")
        OfflinePlayer offline = Bukkit.getOfflinePlayer(name);
        if (offline.hasPlayedBefore() || offline.isOnline()) {
            return new OfflineTarget(offline.getUniqueId(), offline.getName() == null ? name : offline.getName());
        }
        return null;
    }

    /** Найденный игрок. / A found player. */
    public record OfflineTarget(UUID uuid, String name) {
    }

    // ------------------------------------------------------------------ API

    @Override
    public Collection<String> currencies() {
        return this.currencies.ids();
    }

    @Override
    public String primaryCurrency() {
        return this.currencies.primary() == null ? null : this.currencies.primary().id();
    }

    private Currency currency(String id) {
        Currency currency = id == null ? this.currencies.primary() : this.currencies.get(id);
        if (currency == null) {
            throw new IllegalArgumentException("Unknown currency: " + id);
        }
        return currency;
    }

    private String group(UUID player, String group) {
        return group == null ? this.groupOf(player) : group;
    }

    @Override
    public BigDecimal getBalance(UUID player, String currency, String group) {
        return this.accounts.balance(player, this.currency(currency), this.group(player, group));
    }

    @Override
    public boolean deposit(UUID player, String currency, String group, BigDecimal amount, String reason) {
        EconomyResult result = this.accounts.deposit(player, this.currency(currency), this.group(player, group), amount, TxType.DEPOSIT, "api", null, reason);
        return result.success();
    }

    @Override
    public boolean withdraw(UUID player, String currency, String group, BigDecimal amount, String reason) {
        EconomyResult result = this.accounts.withdraw(player, this.currency(currency), this.group(player, group), amount, TxType.WITHDRAW, "api", null, reason);
        return result.success();
    }

    @Override
    public boolean setBalance(UUID player, String currency, String group, BigDecimal amount, String reason) {
        return this.accounts.set(player, this.currency(currency), this.group(player, group), amount, TxType.SET, "api", reason).success();
    }

    @Override
    public String format(String currency, BigDecimal amount) {
        return this.currency(currency).format(amount);
    }

    @Override
    public String groupOfWorld(String world) {
        return this.groups.groupOf(world);
    }
}

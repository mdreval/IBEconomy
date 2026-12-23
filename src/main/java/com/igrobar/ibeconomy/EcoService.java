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
    private java.util.function.Function<UUID, String> elsewhere = uuid -> null;

    /** 1.5.2: где игрок, если он на другом сервере сети. / Where the player is when they are on another server of the network. */
    public void setElsewhere(java.util.function.Function<UUID, String> elsewhere) {
        this.elsewhere = elsewhere;
    }

    public String groupOf(UUID uuid) {
        String there = this.elsewhere.apply(uuid);
        if (there != null) {
            return there;
        }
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

    private final java.util.Map<UUID, String> names = new java.util.concurrent.ConcurrentHashMap<>();

    /** Ник игрока, даже если он заходил только на другой сервер сети; null — неизвестен. / A player's name, even if they only played on another network server. */
    public String nameOf(UUID uuid) {
        if (uuid == null) {
            return null;
        }
        String local = Bukkit.getOfflinePlayer(uuid).getName();
        if (local != null) {
            return local;
        }
        String known = this.names.computeIfAbsent(uuid, key -> {
            try {
                Rows.Player row = this.accounts.storage().loadPlayer(key);
                return row == null || row.name() == null ? "" : row.name();
            } catch (SQLException exception) {
                return "";
            }
        });
        return known.isEmpty() ? null : known;
    }

    /** Игрок по нику: из базы, иначе как ответит сервер. Никогда не null. / A player by name: from the database, else as the server says. Never null. */
    public OfflineTarget named(String name) {
        OfflineTarget found = this.find(name);
        return found != null ? found : new OfflineTarget(Bukkit.getOfflinePlayer(name).getUniqueId(), name);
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

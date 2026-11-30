package com.igrobar.ibeconomy.api;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.UUID;

/**
 * API для других плагинов: Bukkit.getServicesManager().load(IBEconomyAPI.class).
 * API for other plugins. Group may be null: then the player's current (or last) map is used.
 */
public interface IBEconomyAPI {
    Collection<String> currencies();

    String primaryCurrency();

    BigDecimal getBalance(UUID player, String currency, String group);

    boolean deposit(UUID player, String currency, String group, BigDecimal amount, String reason);

    boolean withdraw(UUID player, String currency, String group, BigDecimal amount, String reason);

    boolean setBalance(UUID player, String currency, String group, BigDecimal amount, String reason);

    String format(String currency, BigDecimal amount);

    /** Группа (карта) мира. / Group (map) of a world. */
    String groupOfWorld(String world);
}

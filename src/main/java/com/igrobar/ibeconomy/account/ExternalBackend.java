package com.igrobar.ibeconomy.account;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Основная валюта хранится в другом плагине (CMI, EssentialsX...). Реализация — через его Vault.
 * The primary currency lives in another plugin; implemented through its Vault provider.
 */
public interface ExternalBackend {
    String pluginName();

    BigDecimal balance(UUID uuid);

    /** true — успешно. / true — success. */
    boolean deposit(UUID uuid, BigDecimal amount);

    boolean withdraw(UUID uuid, BigDecimal amount);
}

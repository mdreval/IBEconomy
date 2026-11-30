package com.igrobar.ibeconomy.hook;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.account.Account;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.milkbowl.vault2.economy.AccountPermission;
import net.milkbowl.vault2.economy.Economy;
import net.milkbowl.vault2.economy.EconomyResponse;

/** VaultUnlocked (Vault 2): все валюты, UUID, точные суммы. / All currencies, UUIDs, exact amounts. */
final class VaultUnlockedEconomy implements Economy {
    private final VaultHook hook;

    VaultUnlockedEconomy(VaultHook hook) {
        this.hook = hook;
    }

    private EcoService service() {
        return this.hook.service();
    }

    private Currency currency(String id) {
        Currency currency = id == null || id.isEmpty() ? null : this.service().currencyManager().get(id);
        return currency == null ? this.service().currencyManager().primary() : currency;
    }

    private String group(UUID uuid, String world) {
        return this.hook.group(uuid, world);
    }

    public boolean isEnabled() { return this.hook.enabled(); }
    public String getName() { return "IBEconomy"; }
    public boolean hasSharedAccountSupport() { return false; }
    public boolean hasMultiCurrencySupport() { return true; }
    public int fractionalDigits(String pluginName) { return this.currency(null).decimals(); }
    public String format(BigDecimal amount) { return this.currency(null).format(amount); }
    public String format(String pluginName, BigDecimal amount) { return this.format(amount); }
    public String format(BigDecimal amount, String currency) { return this.currency(currency).format(amount); }
    public String format(String pluginName, BigDecimal amount, String currency) { return this.format(amount, currency); }
    public boolean hasCurrency(String currency) { return this.service().currencyManager().get(currency) != null; }
    public String getDefaultCurrency(String pluginName) { return this.currency(null).id(); }
    public String defaultCurrencyNamePlural(String pluginName) { return this.currency(null).namePlural(); }
    public String defaultCurrencyNameSingular(String pluginName) { return this.currency(null).name(); }
    public Collection<String> currencies() { return this.service().currencyManager().ids(); }

    public boolean createAccount(UUID uuid, String name) { this.service().accounts().load(uuid, name); return true; }
    public boolean createAccount(UUID uuid, String name, boolean player) { return this.createAccount(uuid, name); }
    public boolean createAccount(UUID uuid, String name, String world) { return this.createAccount(uuid, name); }
    public boolean createAccount(UUID uuid, String name, String world, boolean player) { return this.createAccount(uuid, name); }

    public Map<UUID, String> getUUIDNameMap() {
        Map<UUID, String> map = new HashMap<>();
        for (Account account : this.service().accounts().cachedAccounts()) {
            if (account.name() != null) {
                map.put(account.uuid(), account.name());
            }
        }
        return map;
    }

    public Optional<String> getAccountName(UUID uuid) { return Optional.ofNullable(this.service().accounts().account(uuid).name()); }
    public boolean hasAccount(UUID uuid) { return true; }
    public boolean hasAccount(UUID uuid, String world) { return true; }
    public boolean renameAccount(UUID uuid, String name) { this.service().accounts().load(uuid, name); return true; }
    public boolean renameAccount(String plugin, UUID uuid, String name) { return this.renameAccount(uuid, name); }
    public boolean deleteAccount(String plugin, UUID uuid) { return false; }
    public boolean accountSupportsCurrency(String plugin, UUID uuid, String currency) { return this.hasCurrency(currency); }
    public boolean accountSupportsCurrency(String plugin, UUID uuid, String currency, String world) { return this.hasCurrency(currency); }

    public BigDecimal getBalance(String plugin, UUID uuid) { return this.balance(uuid, null, null); }
    public BigDecimal getBalance(String plugin, UUID uuid, String world) { return this.balance(uuid, world, null); }
    public BigDecimal getBalance(String plugin, UUID uuid, String world, String currency) { return this.balance(uuid, world, currency); }

    public boolean has(String plugin, UUID uuid, BigDecimal amount) { return this.balance(uuid, null, null).compareTo(amount) >= 0; }
    public boolean has(String plugin, UUID uuid, String world, BigDecimal amount) { return this.balance(uuid, world, null).compareTo(amount) >= 0; }
    public boolean has(String plugin, UUID uuid, String world, String currency, BigDecimal amount) { return this.balance(uuid, world, currency).compareTo(amount) >= 0; }

    public EconomyResponse withdraw(String plugin, UUID uuid, BigDecimal amount) { return this.withdraw(plugin, uuid, null, null, amount); }
    public EconomyResponse withdraw(String plugin, UUID uuid, String world, BigDecimal amount) { return this.withdraw(plugin, uuid, world, null, amount); }

    public EconomyResponse withdraw(String plugin, UUID uuid, String world, String currencyId, BigDecimal amount) {
        Currency currency = this.currency(currencyId);
        String group = this.group(uuid, world);
        EconomyResult result = this.service().accounts().withdraw(uuid, currency, group, amount, TxType.WITHDRAW, "vault2", null, "vault2: " + plugin);
        if (result.success() && world == null) {
            this.hook.rememberWithdrawal(uuid, group, amount);
        }
        return this.response(result, amount);
    }

    public EconomyResponse deposit(String plugin, UUID uuid, BigDecimal amount) { return this.deposit(plugin, uuid, null, null, amount); }
    public EconomyResponse deposit(String plugin, UUID uuid, String world, BigDecimal amount) { return this.deposit(plugin, uuid, world, null, amount); }

    public EconomyResponse deposit(String plugin, UUID uuid, String world, String currencyId, BigDecimal amount) {
        Currency currency = this.currency(currencyId);
        String group = world == null ? this.hook.senderGroupOr(uuid, amount) : this.group(uuid, world);
        EconomyResult result = this.service().accounts().deposit(uuid, currency, group, amount, TxType.DEPOSIT, "vault2", this.hook.lastSender(), "vault2: " + plugin);
        return this.response(result, amount);
    }

    public EconomyResponse set(String plugin, UUID uuid, BigDecimal amount) { return this.set(plugin, uuid, null, null, amount); }

    public EconomyResponse set(String plugin, UUID uuid, String world, String currencyId, BigDecimal amount) {
        EconomyResult result = this.service().accounts().set(uuid, this.currency(currencyId), this.group(uuid, world), amount, TxType.SET, "vault2", "vault2: " + plugin);
        return this.response(result, amount);
    }

    public boolean createSharedAccount(String plugin, UUID uuid, String name, UUID owner) { return false; }
    public boolean isAccountOwner(String plugin, UUID account, UUID player) { return account.equals(player); }
    public boolean setOwner(String plugin, UUID account, UUID player) { return false; }
    public boolean isAccountMember(String plugin, UUID account, UUID player) { return account.equals(player); }
    public boolean addAccountMember(String plugin, UUID account, UUID player) { return false; }
    public boolean addAccountMember(String plugin, UUID account, UUID player, AccountPermission... permissions) { return false; }
    public boolean removeAccountMember(String plugin, UUID account, UUID player) { return false; }
    public boolean hasAccountPermission(String plugin, UUID account, UUID player, AccountPermission permission) { return account.equals(player); }
    public boolean updateAccountPermission(String plugin, UUID account, UUID player, AccountPermission permission, boolean value) { return false; }

    private BigDecimal balance(UUID uuid, String world, String currency) {
        return this.service().accounts().balance(uuid, this.currency(currency), this.group(uuid, world));
    }

    private EconomyResponse response(EconomyResult result, BigDecimal amount) {
        return new EconomyResponse(amount, result.balance(), result.success() ? EconomyResponse.ResponseType.SUCCESS
                : EconomyResponse.ResponseType.FAILURE, result.success() ? "" : result.status().name());
    }
}

package com.igrobar.ibeconomy.hook;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.OfflinePlayer;

/** Vault 1: основная валюта. / Vault 1: the primary currency. */
@SuppressWarnings("deprecation")
final class VaultEconomy implements Economy {
    private final VaultHook hook;

    VaultEconomy(VaultHook hook) {
        this.hook = hook;
    }

    private EcoService service() {
        return this.hook.service();
    }

    private Currency primary() {
        return this.service().currencyManager().primary();
    }

    @Override public boolean isEnabled() { return this.hook.enabled(); }
    @Override public String getName() { return "IBEconomy"; }
    @Override public boolean hasBankSupport() { return false; }
    @Override public int fractionalDigits() { return this.primary().decimals(); }
    @Override public String format(double amount) { return this.primary().format(BigDecimal.valueOf(amount)); }
    @Override public String currencyNamePlural() { return this.primary().namePlural(); }
    @Override public String currencyNameSingular() { return this.primary().name(); }

    @Override public boolean hasAccount(String playerName) { return this.uuid(playerName) != null; }
    @Override public boolean hasAccount(OfflinePlayer player) { return player != null; }
    @Override public boolean hasAccount(String playerName, String worldName) { return this.hasAccount(playerName); }
    @Override public boolean hasAccount(OfflinePlayer player, String worldName) { return this.hasAccount(player); }

    @Override public double getBalance(String playerName) { return this.balance(this.uuid(playerName), null); }
    @Override public double getBalance(OfflinePlayer player) { return this.balance(player.getUniqueId(), null); }
    @Override public double getBalance(String playerName, String world) { return this.balance(this.uuid(playerName), world); }
    @Override public double getBalance(OfflinePlayer player, String world) { return this.balance(player.getUniqueId(), world); }

    @Override public boolean has(String playerName, double amount) { return this.getBalance(playerName) >= amount; }
    @Override public boolean has(OfflinePlayer player, double amount) { return this.getBalance(player) >= amount; }
    @Override public boolean has(String playerName, String worldName, double amount) { return this.getBalance(playerName, worldName) >= amount; }
    @Override public boolean has(OfflinePlayer player, String worldName, double amount) { return this.getBalance(player, worldName) >= amount; }

    @Override public EconomyResponse withdrawPlayer(String playerName, double amount) { return this.withdraw(this.uuid(playerName), null, amount); }
    @Override public EconomyResponse withdrawPlayer(OfflinePlayer player, double amount) { return this.withdraw(player.getUniqueId(), null, amount); }
    @Override public EconomyResponse withdrawPlayer(String playerName, String worldName, double amount) { return this.withdraw(this.uuid(playerName), worldName, amount); }
    @Override public EconomyResponse withdrawPlayer(OfflinePlayer player, String worldName, double amount) { return this.withdraw(player.getUniqueId(), worldName, amount); }

    @Override public EconomyResponse depositPlayer(String playerName, double amount) { return this.deposit(this.uuid(playerName), null, amount); }
    @Override public EconomyResponse depositPlayer(OfflinePlayer player, double amount) { return this.deposit(player.getUniqueId(), null, amount); }
    @Override public EconomyResponse depositPlayer(String playerName, String worldName, double amount) { return this.deposit(this.uuid(playerName), worldName, amount); }
    @Override public EconomyResponse depositPlayer(OfflinePlayer player, String worldName, double amount) { return this.deposit(player.getUniqueId(), worldName, amount); }

    @Override public boolean createPlayerAccount(String playerName) { return this.uuid(playerName) != null; }
    @Override public boolean createPlayerAccount(OfflinePlayer player) { return player != null; }
    @Override public boolean createPlayerAccount(String playerName, String worldName) { return this.createPlayerAccount(playerName); }
    @Override public boolean createPlayerAccount(OfflinePlayer player, String worldName) { return this.createPlayerAccount(player); }

    private static final String NO_BANKS = "IBEconomy does not support Vault banks";
    @Override public EconomyResponse createBank(String name, String player) { return this.noBank(); }
    @Override public EconomyResponse createBank(String name, OfflinePlayer player) { return this.noBank(); }
    @Override public EconomyResponse deleteBank(String name) { return this.noBank(); }
    @Override public EconomyResponse bankBalance(String name) { return this.noBank(); }
    @Override public EconomyResponse bankHas(String name, double amount) { return this.noBank(); }
    @Override public EconomyResponse bankWithdraw(String name, double amount) { return this.noBank(); }
    @Override public EconomyResponse bankDeposit(String name, double amount) { return this.noBank(); }
    @Override public EconomyResponse isBankOwner(String name, String playerName) { return this.noBank(); }
    @Override public EconomyResponse isBankOwner(String name, OfflinePlayer player) { return this.noBank(); }
    @Override public EconomyResponse isBankMember(String name, String playerName) { return this.noBank(); }
    @Override public EconomyResponse isBankMember(String name, OfflinePlayer player) { return this.noBank(); }
    @Override public List<String> getBanks() { return List.of(); }

    private EconomyResponse noBank() {
        return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, NO_BANKS);
    }

    private UUID uuid(String name) {
        if (name == null) {
            return null;
        }
        EcoService.OfflineTarget target = this.service().find(name);
        return target == null ? null : target.uuid();
    }

    private double balance(UUID uuid, String world) {
        if (uuid == null) {
            return 0;
        }
        return this.service().accounts().balance(uuid, this.primary(), this.hook.group(uuid, world)).doubleValue();
    }

    private EconomyResponse withdraw(UUID uuid, String world, double amount) {
        if (uuid == null) {
            return new EconomyResponse(amount, 0, EconomyResponse.ResponseType.FAILURE, "Unknown player");
        }
        String group = this.hook.group(uuid, world);
        EconomyResult result = this.service().accounts().withdraw(uuid, this.primary(), group, BigDecimal.valueOf(amount),
                TxType.WITHDRAW, "vault", null, this.hook.callerReason());
        if (result.success()) {
            this.hook.rememberWithdrawal(uuid, group, BigDecimal.valueOf(amount));
        }
        return this.response(result, amount);
    }

    private EconomyResponse deposit(UUID uuid, String world, double amount) {
        if (uuid == null) {
            return new EconomyResponse(amount, 0, EconomyResponse.ResponseType.FAILURE, "Unknown player");
        }
        String group = world == null ? this.hook.senderGroupOr(uuid, BigDecimal.valueOf(amount)) : this.hook.group(uuid, world);
        EconomyResult result = this.service().accounts().deposit(uuid, this.primary(), group, BigDecimal.valueOf(amount),
                TxType.DEPOSIT, "vault", this.hook.lastSender(), this.hook.callerReason());
        return this.response(result, amount);
    }

    private EconomyResponse response(EconomyResult result, double amount) {
        return new EconomyResponse(amount, result.balance().doubleValue(),
                result.success() ? EconomyResponse.ResponseType.SUCCESS : EconomyResponse.ResponseType.FAILURE,
                result.success() ? null : result.status().name());
    }
}

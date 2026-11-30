package com.igrobar.ibeconomy.hook;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.account.ExternalBackend;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Supplier;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Регистрация в Vault / VaultUnlocked и связь с чужим плагином экономики.
 * Загружается только если на сервере есть Vault или VaultUnlocked.
 */
public final class VaultHook {
    private static final long TRANSFER_WINDOW_MILLIS = 2000L;

    private final Plugin plugin;
    private final Supplier<EcoService> service;
    private final Logger logger;
    private volatile boolean enabled;
    private volatile boolean routeTransfers = true;
    private VaultEconomy vault1;
    private Object vault2;

    private record Withdrawal(UUID player, String group, BigDecimal amount, long time) {
    }

    private final ThreadLocal<Withdrawal> lastWithdrawal = new ThreadLocal<>();
    private final ThreadLocal<UUID> matchedSender = new ThreadLocal<>();

    public VaultHook(Plugin plugin, Supplier<EcoService> service) {
        this(plugin, service, plugin.getLogger());
    }

    /** Для тестов: plugin может быть null. / For tests: plugin may be null. */
    public VaultHook(Plugin plugin, Supplier<EcoService> service, Logger logger) {
        this.plugin = plugin;
        this.service = service;
        this.logger = logger;
    }

    public static boolean available() {
        try {
            Class.forName("net.milkbowl.vault.economy.Economy");
            return true;
        } catch (ClassNotFoundException exception) {
            return false;
        }
    }

    public static boolean unlockedAvailable() {
        try {
            Class.forName("net.milkbowl.vault2.economy.Economy");
            return true;
        } catch (ClassNotFoundException exception) {
            return false;
        }
    }

    EcoService service() {
        return this.service.get();
    }

    boolean enabled() {
        return this.enabled && this.service.get() != null;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setRouteTransfers(boolean routeTransfers) {
        this.routeTransfers = routeTransfers;
    }

    /** Зарегистрироваться провайдером (вызывать в onLoad, чтобы успеть раньше магазинов). */
    public void register(boolean useVault, boolean useUnlocked) {
        if (useVault && available()) {
            this.vault1 = new VaultEconomy(this);
            Bukkit.getServicesManager().register(net.milkbowl.vault.economy.Economy.class, this.vault1, this.plugin, ServicePriority.Highest);
        }
        if (useUnlocked && unlockedAvailable()) {
            VaultUnlockedEconomy unlocked = new VaultUnlockedEconomy(this);
            this.vault2 = unlocked;
            Bukkit.getServicesManager().register(net.milkbowl.vault2.economy.Economy.class, unlocked, this.plugin, ServicePriority.Highest);
        }
    }

    public void unregister() {
        if (this.vault1 != null) {
            Bukkit.getServicesManager().unregister(net.milkbowl.vault.economy.Economy.class, this.vault1);
            this.vault1 = null;
        }
        if (this.vault2 != null) {
            Bukkit.getServicesManager().unregister(net.milkbowl.vault2.economy.Economy.class, this.vault2);
            this.vault2 = null;
        }
    }

    public boolean registered() {
        return this.vault1 != null || this.vault2 != null;
    }

    /**
     * Чужой провайдер Vault для режима совместимости. name: имя плагина или "auto".
     * Another Vault provider for compatibility mode.
     */
    public ExternalBackend findExternal(String name) {
        if (!available()) {
            return null;
        }
        for (RegisteredServiceProvider<net.milkbowl.vault.economy.Economy> registration
                : Bukkit.getServicesManager().getRegistrations(net.milkbowl.vault.economy.Economy.class)) {
            if (registration.getPlugin() == this.plugin) {
                continue;
            }
            String pluginName = registration.getPlugin().getName();
            String providerName = registration.getProvider().getName();
            if ("auto".equalsIgnoreCase(name) || pluginName.equalsIgnoreCase(name) || (providerName != null && providerName.equalsIgnoreCase(name))
                    || (name.equalsIgnoreCase("Essentials") && pluginName.toLowerCase().startsWith("essentials"))) {
                return new VaultBackend(registration.getProvider(), pluginName);
            }
        }
        return null;
    }

    /** Чтение чужих балансов для импорта. / Reading another plugin's balances for import. */
    public Object findProvider(String name) {
        ExternalBackend backend = this.findExternal(name);
        return backend instanceof VaultBackend vaultBackend ? vaultBackend.economy : null;
    }

    public static double importBalance(Object provider, OfflinePlayer player) {
        return ((net.milkbowl.vault.economy.Economy) provider).getBalance(player);
    }

    public static String providerPlugin(Object provider) {
        return ((net.milkbowl.vault.economy.Economy) provider).getName();
    }

    // ------------------------------------------------------------------ helpers for providers

    String group(UUID uuid, String world) {
        return world == null || world.isEmpty() ? this.service().groupOf(uuid) : this.service().groups().groupOf(world);
    }

    void rememberWithdrawal(UUID player, String group, BigDecimal amount) {
        if (this.routeTransfers) {
            this.lastWithdrawal.set(new Withdrawal(player, group, amount, System.currentTimeMillis()));
        }
    }

    /**
     * Если в этом же потоке только что списали деньги у другого игрока (рынок, магазин),
     * зачисляем на карту отправителя. Иначе — на текущую карту получателя.
     */
    String senderGroupOr(UUID receiver, BigDecimal amount) {
        this.matchedSender.remove();
        Withdrawal withdrawal = this.lastWithdrawal.get();
        if (withdrawal != null) {
            this.lastWithdrawal.remove();
            if (!withdrawal.player().equals(receiver) && System.currentTimeMillis() - withdrawal.time() <= TRANSFER_WINDOW_MILLIS
                    && withdrawal.amount().compareTo(amount) >= 0) {
                this.matchedSender.set(withdrawal.player());
                return withdrawal.group();
            }
        }
        return this.service().groupOf(receiver);
    }

    UUID lastSender() {
        UUID sender = this.matchedSender.get();
        this.matchedSender.remove();
        return sender;
    }

    /** Какой плагин вызвал Vault — для истории. / Which plugin called Vault — for the history. */
    String callerReason() {
        try {
            return StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).walk(frames -> frames
                    .map(StackWalker.StackFrame::getDeclaringClass)
                    .filter(type -> !type.getName().startsWith("com.igrobar.ibeconomy") && !type.getName().startsWith("net.milkbowl")
                            && !type.getName().startsWith("java.") && !type.getName().startsWith("jdk."))
                    .map(type -> {
                        try {
                            return "vault: " + JavaPlugin.getProvidingPlugin(type).getName();
                        } catch (Throwable ignored) {
                            return null;
                        }
                    })
                    .filter(java.util.Objects::nonNull)
                    .findFirst().orElse("vault"));
        } catch (Throwable throwable) {
            return "vault";
        }
    }

    Logger logger() {
        return this.logger;
    }

    /** Основная валюта в чужом плагине через его Vault. */
    private static final class VaultBackend implements ExternalBackend {
        private final net.milkbowl.vault.economy.Economy economy;
        private final String plugin;

        VaultBackend(net.milkbowl.vault.economy.Economy economy, String plugin) {
            this.economy = economy;
            this.plugin = plugin;
        }

        @Override
        public String pluginName() {
            return this.plugin;
        }

        @Override
        public BigDecimal balance(UUID uuid) {
            return BigDecimal.valueOf(this.economy.getBalance(Bukkit.getOfflinePlayer(uuid)));
        }

        @Override
        public boolean deposit(UUID uuid, BigDecimal amount) {
            return this.economy.depositPlayer(Bukkit.getOfflinePlayer(uuid), amount.doubleValue()).transactionSuccess();
        }

        @Override
        public boolean withdraw(UUID uuid, BigDecimal amount) {
            return this.economy.withdrawPlayer(Bukkit.getOfflinePlayer(uuid), amount.doubleValue()).transactionSuccess();
        }
    }
}

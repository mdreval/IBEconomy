package com.igrobar.ibeconomy.config;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;

/** Настройки из config.yml. / Settings from config.yml. */
public final class Settings {

    /** Настройка одной команды. / One command's settings. */
    public record CommandSettings(boolean enabled, String name, List<String> aliases) {
    }

    /** Одна награда за время в игре. / One playtime reward. */
    public record Reward(String id, String permission, String currency, String amount, List<String> commands, List<String> maps) {
    }

    public String language = "en";
    public boolean perPlayerLanguage = true;
    public String provider = "ibeconomy";
    public boolean disableCommandsInExternalMode = true;
    public boolean overrideCommands = true;

    public String storageType = "sqlite";
    public String mysqlHost = "localhost";
    public int mysqlPort = 3306;
    public String mysqlDatabase = "minecraft";
    public String mysqlUser = "root";
    public String mysqlPassword = "";
    public String mysqlParams = "useSSL=false&characterEncoding=utf8";
    public int mysqlPool = 4;
    public String tablePrefix = "ibeco_";

    public int autosaveSeconds = 5;
    public int offlineCacheMinutes = 5;
    public boolean logTransactions = true;
    public int historyDays = 90;

    public String thousandsSeparator = " ";
    public String decimalSeparator = ".";

    public boolean vault = true;
    public boolean vaultUnlocked = true;
    public boolean routeTransfersToSender = true;

    public int topSize = 100;
    public int topRefreshSeconds = 60;
    public boolean topMenu = true;

    public boolean offlineIncomeMessage = true;
    public boolean confirmLargePayments = false;

    public boolean rewardsEnabled = true;
    public int rewardIntervalMinutes = 30;
    public int rewardAfkMinutes = 5;
    public boolean rewardAllMatching = false;
    public final List<Reward> rewards = new ArrayList<>();
    /** Карты, где время не идёт и награды нет. / Maps where time does not count. */
    public final List<String> rewardDisabledMaps = new ArrayList<>();

    public final Map<String, CommandSettings> commands = new LinkedHashMap<>();

    // ------------------------------------------------------------------ этап 2 / stage 2

    /** Уровень банка. / Bank level. */
    public record BankLevel(int level, String capacity, String interestPercent, String maxInterest, String upgradeCost) {
    }

    public boolean banknotesEnabled = true;
    public String banknoteMaterial = "PAPER";
    public boolean banknotesSameMap = true;
    /** Именные чеки: /withdraw <сумма> [валюта] <игрок>. / Personal banknotes. */
    public boolean banknotesPersonal = true;
    public String banknoteMinimum = "1";

    public boolean bankEnabled = true;
    public String bankCurrency = "";
    public int bankInterestMinutes = 60;
    public boolean bankInterestOnlyOnline = true;
    public int bankAfkMinutes = 5;
    public final List<BankLevel> bankLevels = new ArrayList<>();

    public boolean exchangeEnabled = true;
    public String exchangeFeePercent = "0";
    public final Map<String, String> exchangeRates = new LinkedHashMap<>();

    public String payConfirmAbove = "0";
    public boolean payRequests = true;
    public int payMinPlaytimeMinutes = 0;

    public boolean discordEnabled = false;
    public String discordWebhook = "";
    public String discordLargeTransfer = "10000";
    public boolean discordAdminActions = true;

    public int backupHours = 24;
    public int backupKeep = 7;
    public String adminMenuStep = "100";

    // Этап 3 / Stage 3
    public boolean protectionEnabled = true;
    public int protectionWindowMinutes = 10;
    public boolean protectionFreeze = false;
    public final Map<String, String> protectionLimits = new LinkedHashMap<>();
    public boolean sharedEnabled = true;
    public int sharedMaxPerPlayer = 3;
    public boolean webEnabled = false;
    public String webBind = "0.0.0.0";
    public int webPort = 8765;
    public String webToken = "";

    // Сеть серверов / Server network
    public boolean networkEnabled = false;
    public String networkServerName = "";
    public String networkSync = "database";
    public int networkPollMillis = 500;
    /** Выполнять ли общие задачи (налоги, лотерея, вклады) на этом сервере. / Whether this server runs global jobs. */
    public boolean networkRunGlobalTasks = true;
    public String redisHost = "localhost";
    public int redisPort = 6379;
    public String redisUsername = "";
    public String redisPassword = "";
    public String redisChannel = "ibeconomy";

    public void load(FileConfiguration config) {
        this.language = config.getString("language", "en");
        this.perPlayerLanguage = config.getBoolean("use-player-language", true);
        this.provider = config.getString("economy-provider", "ibeconomy").trim();
        this.disableCommandsInExternalMode = config.getBoolean("external-mode.disable-own-balance-commands", true);
        this.overrideCommands = config.getBoolean("commands.override-other-plugins", true);

        this.storageType = config.getString("storage.type", "sqlite").toLowerCase(Locale.ROOT);
        this.mysqlHost = config.getString("storage.mysql.host", "localhost");
        this.mysqlPort = config.getInt("storage.mysql.port", 3306);
        this.mysqlDatabase = config.getString("storage.mysql.database", "minecraft");
        this.mysqlUser = config.getString("storage.mysql.user", "root");
        this.mysqlPassword = config.getString("storage.mysql.password", "");
        this.mysqlParams = config.getString("storage.mysql.parameters", "useSSL=false&characterEncoding=utf8");
        this.mysqlPool = Math.max(1, config.getInt("storage.mysql.pool-size", 4));
        this.tablePrefix = config.getString("storage.table-prefix", "ibeco_");

        this.autosaveSeconds = Math.max(1, config.getInt("storage.autosave-seconds", 5));
        this.offlineCacheMinutes = Math.max(1, config.getInt("storage.offline-cache-minutes", 5));
        this.logTransactions = config.getBoolean("history.enabled", true);
        this.historyDays = config.getInt("history.keep-days", 90);

        this.thousandsSeparator = config.getString("format.thousands-separator", " ");
        this.decimalSeparator = config.getString("format.decimal-separator", ".");

        this.vault = config.getBoolean("hooks.vault", true);
        this.vaultUnlocked = config.getBoolean("hooks.vault-unlocked", true);
        this.routeTransfersToSender = config.getBoolean("hooks.route-transfers-to-sender-group", true);

        this.topSize = Math.max(10, config.getInt("top.size", 100));
        this.topRefreshSeconds = Math.max(10, config.getInt("top.refresh-seconds", 60));
        this.topMenu = config.getBoolean("top.menu", true);

        this.offlineIncomeMessage = config.getBoolean("pay.offline-income-message", true);

        this.rewardsEnabled = config.getBoolean("playtime-rewards.enabled", true);
        this.rewardIntervalMinutes = Math.max(1, config.getInt("playtime-rewards.interval-minutes", 30));
        this.rewardAfkMinutes = Math.max(0, config.getInt("playtime-rewards.afk-minutes", 5));
        this.rewardAllMatching = "all".equalsIgnoreCase(config.getString("playtime-rewards.mode", "highest"));
        this.rewards.clear();
        this.rewardDisabledMaps.clear();
        this.rewardDisabledMaps.addAll(config.getStringList("playtime-rewards.disabled-maps"));
        ConfigurationSection rewardSection = config.getConfigurationSection("playtime-rewards.rewards");
        if (rewardSection != null) {
            for (String id : rewardSection.getKeys(false)) {
                ConfigurationSection reward = rewardSection.getConfigurationSection(id);
                if (reward != null) {
                    this.rewards.add(new Reward(id, reward.getString("permission", ""), reward.getString("currency", ""),
                            reward.getString("amount", "0"), reward.getStringList("commands"), reward.getStringList("maps")));
                }
            }
        }

        this.banknotesEnabled = config.getBoolean("banknotes.enabled", true);
        this.banknoteMaterial = config.getString("banknotes.material", "PAPER");
        this.banknotesSameMap = config.getBoolean("banknotes.same-map-only", true);
        this.banknotesPersonal = config.getBoolean("banknotes.personal", true);
        this.banknoteMinimum = config.getString("banknotes.minimum", "1");

        this.bankEnabled = config.getBoolean("bank.enabled", true);
        this.bankCurrency = config.getString("bank.currency", "");
        this.bankInterestMinutes = Math.max(1, config.getInt("bank.interest-interval-minutes", 60));
        this.bankInterestOnlyOnline = config.getBoolean("bank.interest-only-online", true);
        this.bankAfkMinutes = Math.max(0, config.getInt("bank.afk-minutes", 5));
        this.bankLevels.clear();
        ConfigurationSection levels = config.getConfigurationSection("bank.levels");
        if (levels != null) {
            for (String key : levels.getKeys(false)) {
                ConfigurationSection level = levels.getConfigurationSection(key);
                if (level == null) {
                    continue;
                }
                try {
                    this.bankLevels.add(new BankLevel(Integer.parseInt(key), level.getString("capacity", "10000"),
                            level.getString("interest-percent", "0"), level.getString("max-interest", "0"), level.getString("upgrade-cost", "0")));
                } catch (NumberFormatException ignored) {
                    // уровень должен быть числом
                }
            }
            this.bankLevels.sort(java.util.Comparator.comparingInt(BankLevel::level));
        }

        this.exchangeEnabled = config.getBoolean("exchange.enabled", true);
        this.exchangeFeePercent = config.getString("exchange.fee-percent", "0");
        this.exchangeRates.clear();
        ConfigurationSection rates = config.getConfigurationSection("exchange.rates");
        if (rates != null) {
            for (String key : rates.getKeys(false)) {
                this.exchangeRates.put(key.toLowerCase(Locale.ROOT), rates.getString(key));
            }
        }

        this.payConfirmAbove = config.getString("pay.confirm-above", "0");
        this.payRequests = config.getBoolean("pay.requests", true);
        this.payMinPlaytimeMinutes = Math.max(0, config.getInt("pay.min-playtime-minutes", 0));

        this.discordEnabled = config.getBoolean("discord.enabled", false);
        this.discordWebhook = config.getString("discord.webhook-url", "");
        this.discordLargeTransfer = config.getString("discord.large-transfer", "10000");
        this.discordAdminActions = config.getBoolean("discord.admin-actions", true);

        this.backupHours = Math.max(0, config.getInt("backups.every-hours", 24));
        this.backupKeep = Math.max(1, config.getInt("backups.keep", 7));
        this.adminMenuStep = config.getString("admin-menu.step", "100");

        this.protectionEnabled = config.getBoolean("protection.enabled", true);
        this.protectionWindowMinutes = Math.max(1, config.getInt("protection.window-minutes", 10));
        this.protectionFreeze = config.getBoolean("protection.freeze", false);
        this.protectionLimits.clear();
        ConfigurationSection limits = config.getConfigurationSection("protection.limits");
        if (limits != null) {
            for (String key : limits.getKeys(false)) {
                this.protectionLimits.put(key.toLowerCase(Locale.ROOT), limits.getString(key));
            }
        }
        this.sharedEnabled = config.getBoolean("shared-accounts.enabled", true);
        this.sharedMaxPerPlayer = Math.max(0, config.getInt("shared-accounts.max-per-player", 3));
        this.webEnabled = config.getBoolean("web-panel.enabled", false);
        this.webBind = config.getString("web-panel.bind", "0.0.0.0");
        this.webPort = config.getInt("web-panel.port", 8765);
        this.webToken = config.getString("web-panel.token", "");
        this.networkEnabled = config.getBoolean("network.enabled", false);
        this.networkServerName = config.getString("network.server-name", "");
        this.networkSync = config.getString("network.sync", "database").toLowerCase(Locale.ROOT);
        this.networkPollMillis = Math.max(100, config.getInt("network.poll-millis", 500));
        this.networkRunGlobalTasks = config.getBoolean("network.run-global-tasks", true);
        this.redisHost = config.getString("network.redis.host", "localhost");
        this.redisPort = config.getInt("network.redis.port", 6379);
        this.redisUsername = config.getString("network.redis.username", "");
        this.redisPassword = config.getString("network.redis.password", "");
        this.redisChannel = config.getString("network.redis.channel", "ibeconomy");

        this.commands.clear();
        this.command(config, "balance", "balance", List.of("bal", "money"));
        this.command(config, "pay", "pay", List.of());
        this.command(config, "baltop", "baltop", List.of("balancetop", "moneytop"));
        this.command(config, "paytoggle", "paytoggle", List.of("togglepay"));
        this.command(config, "eco", "eco", List.of("economy"));
        this.command(config, "main", "ibeconomy", List.of("ibe", "ibeco"));
        this.command(config, "withdraw", "withdraw", List.of("banknote"));
        this.command(config, "bank", "bank", List.of());
        this.command(config, "exchange", "exchange", List.of("convert"));
        this.command(config, "account", "account", List.of("sharedaccount"));
        this.command(config, "payrequest", "payrequest", List.of("requestmoney"));
        this.command(config, "history", "history", List.of("transactions"));
    }

    private void command(FileConfiguration config, String key, String defaultName, List<String> defaultAliases) {
        String path = "commands." + key;
        boolean enabled = config.getBoolean(path + ".enabled", true);
        String name = config.getString(path + ".name", defaultName).toLowerCase(Locale.ROOT);
        List<String> aliases = config.isList(path + ".aliases") ? config.getStringList(path + ".aliases") : defaultAliases;
        this.commands.put(key, new CommandSettings(enabled, name, aliases));
    }

    public boolean ownsMoney() {
        return "ibeconomy".equalsIgnoreCase(this.provider) || "ib-economy".equalsIgnoreCase(this.provider)
                || "IBEconomy".equalsIgnoreCase(this.provider);
    }
}

package com.igrobar.ibeconomy;

import com.igrobar.ibeconomy.account.AccountManager;
import com.igrobar.ibeconomy.account.ExternalBackend;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.api.IBBalanceChangeEvent;
import com.igrobar.ibeconomy.api.IBEconomyAPI;
import com.igrobar.ibeconomy.api.IBTransactionEvent;
import com.igrobar.ibeconomy.command.BalanceCommand;
import com.igrobar.ibeconomy.command.BaltopCommand;
import com.igrobar.ibeconomy.command.CommandRegistry;
import com.igrobar.ibeconomy.command.CurrencyCommand;
import com.igrobar.ibeconomy.command.EcoCommand;
import com.igrobar.ibeconomy.command.MainCommand;
import com.igrobar.ibeconomy.command.PayCommand;
import com.igrobar.ibeconomy.command.PayToggleCommand;
import com.igrobar.ibeconomy.config.Lang;
import com.igrobar.ibeconomy.config.Settings;
import com.igrobar.ibeconomy.config.WorldGroups;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.currency.CurrencyManager;
import com.igrobar.ibeconomy.gui.TopMenu;
import com.igrobar.ibeconomy.importer.Importer;
import com.igrobar.ibeconomy.listener.PlayerListener;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.reward.PlaytimeRewards;
import com.igrobar.ibeconomy.storage.Database;
import com.igrobar.ibeconomy.storage.Storage;
import com.igrobar.ibeconomy.util.Money;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.java.JavaPlugin;

/** IB Economy — главный класс. / Main class. */
public final class IBEconomy extends JavaPlugin {
    private final Settings settings = new Settings();
    private final Lang lang = new Lang();
    private final CurrencyManager currencies = new CurrencyManager();
    private final WorldGroups groups = new WorldGroups();
    private final Map<String, String> groupNames = new HashMap<>();
    /** Названия карт на разных языках: группа → язык → название. / Map names per language. */
    private final Map<String, Map<String, String>> groupNamesByLanguage = new HashMap<>();
    private com.igrobar.ibeconomy.extra.Extras extras;
    private Tasks tasks;
    private Storage storage;
    private AccountManager accounts;
    private EcoService service;
    private TopManager top;
    private CommandRegistry commands;
    private PlaytimeRewards rewards;
    private Object vaultHook;
    private com.igrobar.ibeconomy.feature.Banknotes banknotes;
    private com.igrobar.ibeconomy.feature.Bank bank;
    private com.igrobar.ibeconomy.feature.Discord discord;
    private com.igrobar.ibeconomy.feature.Backups backups;
    private com.igrobar.ibeconomy.feature.MysqlFiles mysqlFiles;
    private com.igrobar.ibeconomy.feature.Guard guard;
    private com.igrobar.ibeconomy.feature.WebPanel web;
    private com.igrobar.ibeconomy.network.NetworkSync network;
    private final List<Tasks.Handle> timers = new ArrayList<>();
    private volatile boolean ready;
    /** 1.5.0: config.yml только что создан — подсказать про /ibe setup. / config.yml was just created — hint at /ibe setup. */
    private boolean firstRun;

    // ------------------------------------------------------------------ lifecycle

    /** 1.6.1: config.yml — общий текст, большие разделы лежат в своих файлах (ConfigFiles). / config.yml is one text, its big sections live in their own files. */
    private volatile org.bukkit.configuration.file.YamlConfiguration whole;

    private File configFile() {
        return new File(this.getDataFolder(), "config.yml");
    }

    @Override
    public org.bukkit.configuration.file.FileConfiguration getConfig() {
        if (this.whole == null) {
            this.reloadConfig();
        }
        return this.whole;
    }

    @Override
    public void reloadConfig() {
        org.bukkit.configuration.file.YamlConfiguration fresh = com.igrobar.ibeconomy.config.ConfigFiles.load(this.configFile());
        try (java.io.InputStream defaults = this.getResource("config.yml")) {
            if (defaults != null) {
                fresh.setDefaults(org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(
                        new java.io.InputStreamReader(defaults, java.nio.charset.StandardCharsets.UTF_8)));
            }
        } catch (java.io.IOException exception) {
            this.getLogger().warning("config.yml: " + exception.getMessage());
        }
        this.whole = fresh;
    }

    @Override
    public void saveConfig() {
        try {
            com.igrobar.ibeconomy.config.ConfigFiles.write(this.configFile(), this.getConfig().saveToString());
        } catch (java.io.IOException exception) {
            this.getLogger().log(Level.SEVERE, "Could not save config.yml", exception);
        }
    }

    @Override
    public void saveDefaultConfig() {
        if (!this.configFile().isFile()) {
            try {
                com.igrobar.ibeconomy.config.ConfigFiles.create(this.configFile(), null);
            } catch (java.io.IOException exception) {
                this.getLogger().log(Level.SEVERE, "Could not create config.yml", exception);
            }
        }
    }

    @Override
    public void onLoad() {
        com.igrobar.ibeconomy.feature.FullBackup.files(this.getDataFolder(), this.getLogger()); // 1.6.0: /ibe restore full-….zip
        try (java.io.InputStream defaults = this.getResource("config.yml")) {
            com.igrobar.ibeconomy.config.ConfigFiles.init(this.getDataFolder(), defaults, this.getLogger());
        } catch (java.io.IOException exception) {
            throw new IllegalStateException(exception);
        }
        this.firstRun = !this.configFile().isFile();
        this.saveDefaultConfig();
        this.settings.load(this.getConfig());
        // Регистрируемся в Vault как можно раньше, чтобы магазины и работы нашли нас при своём запуске.
        if (!this.settings.ownsMoney() && !"auto".equalsIgnoreCase(this.settings.provider)) {
            return;
        }
        if (vaultPresent()) {
            com.igrobar.ibeconomy.hook.VaultHook hook = new com.igrobar.ibeconomy.hook.VaultHook(this, () -> this.ready ? this.service : null);
            hook.setRouteTransfers(this.settings.routeTransfersToSender);
            hook.register(this.settings.vault, this.settings.vaultUnlocked);
            this.vaultHook = hook;
        }
    }

    @Override
    public void onEnable() {
        long started = System.nanoTime();
        this.tasks = Tasks.create(this);
        this.loadFiles();
        try {
            this.openStorage();
            com.igrobar.ibeconomy.feature.FullBackup.database(this.getDataFolder(), this.storage, this.getLogger());
        } catch (Exception exception) {
            this.getLogger().log(Level.SEVERE, "Could not open the database, IB Economy is disabled", exception);
            this.getServer().getPluginManager().disablePlugin(this);
            return;
        }
        this.accounts = new AccountManager(this.storage, this.getLogger());
        this.accounts.setLogTransactions(this.settings.logTransactions);
        this.accounts.setOfflineCacheMinutes(this.settings.offlineCacheMinutes);
        this.accounts.setEvents(new BukkitEvents());
        this.service = new EcoService(this.accounts, this.currencies, this.groups);
        this.top = new TopManager(this.accounts, this.getLogger());
        this.top.setNameResolver(uuid -> this.service.nameOf(uuid));
        this.top.setSize(this.settings.topSize);
        this.top.setBackground(this.tasks::async);
        this.startNetwork();

        this.ready = true;
        if (this.vaultHook != null) {
            ((com.igrobar.ibeconomy.hook.VaultHook) this.vaultHook).setEnabled(true);
        }
        Bukkit.getServicesManager().register(IBEconomyAPI.class, this.service, this, ServicePriority.Normal);

        this.getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        this.getServer().getPluginManager().registerEvents(new TopMenu.Clicks(this), this);
        this.getServer().getPluginManager().registerEvents(new com.igrobar.ibeconomy.extra.Heads(this), this);
        this.rewards = new PlaytimeRewards(this);
        this.getServer().getPluginManager().registerEvents(this.rewards, this);
        this.banknotes = new com.igrobar.ibeconomy.feature.Banknotes(this);
        this.getServer().getPluginManager().registerEvents(this.banknotes, this);
        this.bank = new com.igrobar.ibeconomy.feature.Bank(this);
        this.discord = new com.igrobar.ibeconomy.feature.Discord(this);
        this.backups = new com.igrobar.ibeconomy.feature.Backups(this);
        this.mysqlFiles = new com.igrobar.ibeconomy.feature.MysqlFiles(this);
        this.guard = new com.igrobar.ibeconomy.feature.Guard(this);
        this.tasks.async(this.guard::load);
        this.extras = new com.igrobar.ibeconomy.extra.Extras(this);
        this.extras.load(this.getConfig());
        this.extras.prepare();
        if (this.firstRun) {
            this.extras.setup().firstRun();
        }
        this.extras.registerListeners();
        // DiscordSRV подключается к Discord позже нас / DiscordSRV connects after us
        this.tasks.globalLater(this.extras::startLate, 200L);
        // CMI и другие могут занять наши команды уже после запуска — возвращаем их
        // CMI and others may take our commands after startup — take them back
        this.tasks.globalLater(() -> {
            int taken = this.commands.reassert();
            if (taken > 0) {
                this.getLogger().info("Took back " + taken + " command names from other plugins (commands.override-other-plugins: true).");
                this.commands.syncPlayers();
            }
        }, 100L);
        this.startWeb();

        this.commands = new CommandRegistry(this);
        if (this.settings.ownsMoney()) {
            this.registerCommands();
        } else {
            // Плагин экономики, который должен хранить деньги (CMI и др.), может включиться позже нас:
            // выбираем его на первом тике, когда все плагины уже запущены.
            this.tasks.globalLater(() -> {
                this.chooseProvider();
                this.registerCommands();
                this.commands.syncPlayers();
            }, 1L);
        }

        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            try {
                new com.igrobar.ibeconomy.hook.PlaceholderHook(this).register();
            } catch (Throwable throwable) {
                this.getLogger().log(Level.WARNING, "PlaceholderAPI hook failed", throwable);
            }
        }

        // Игроки уже на сервере (после /reload или PlugMan).
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.accounts.setOnline(player.getUniqueId(), player.getName(), true, this.service.groupOf(player));
        }
        this.startTimers();
        this.startMetrics();
        this.warnAboutOtherEconomies();
        String provider = this.accounts.external() == null ? "IB Economy" : this.accounts.external().pluginName();
        if (this.getConfig().getBoolean("startup-banner", true)) {
            this.printBanner(provider, (System.nanoTime() - started) / 1_000_000L);
        } else {
            this.getLogger().info(this.lang.server("log-enabled", "%version%", this.getDescription().getVersion(),
                    "%currencies%", String.join(", ", this.currencies.ids()), "%platform%", this.platformName(), "%provider%", provider));
        }
    }

    /** Логотип и сведения о запуске в консоли. / The logo and startup details in the console. */
    private void printBanner(String provider, long millis) {
        String minecraft = Bukkit.getBukkitVersion().split("-")[0];
        String storage = switch (this.settings.storageType) {
            case "mysql" -> "MySQL";
            case "mariadb" -> "MariaDB";
            default -> "SQLite";
        };
        if (this.network != null) {
            storage += " + network sync";
        }
        int on = 0;
        int total = 0;
        for (com.igrobar.ibeconomy.extra.Feature feature : this.extras.all()) {
            total++;
            if (feature.enabled()) {
                on++;
            }
        }
        List<com.igrobar.ibeconomy.util.StartupBanner.Row> rows = List.of(
                new com.igrobar.ibeconomy.util.StartupBanner.Row("Version", "v" + this.getDescription().getVersion() + "  \u00a78(\u00a7astarted in " + millis + " ms\u00a78)"),
                new com.igrobar.ibeconomy.util.StartupBanner.Row("Server", this.platformName() + " " + minecraft),
                new com.igrobar.ibeconomy.util.StartupBanner.Row("Storage", storage),
                new com.igrobar.ibeconomy.util.StartupBanner.Row("Money", provider + (this.getServer().getPluginManager().getPlugin("Vault") != null ? " (Vault)" : "")),
                new com.igrobar.ibeconomy.util.StartupBanner.Row("Currencies", String.join(", ", this.currencies.ids())),
                new com.igrobar.ibeconomy.util.StartupBanner.Row("Features", on + " of " + total + " on"),
                new com.igrobar.ibeconomy.util.StartupBanner.Row("Language", this.lang.serverLanguage()));
        org.bukkit.command.CommandSender console = Bukkit.getConsoleSender();
        for (String line : com.igrobar.ibeconomy.util.StartupBanner.lines(rows, "github.com/mdreval/IBEconomy")) {
            console.sendMessage(line);
        }
    }

    @Override
    public void onDisable() {
        this.ready = false;
        if (this.metrics != null) {
            this.metrics.shutdown();
            this.metrics = null;
        }
        if (this.web != null) {
            this.web.stop();
            this.web = null;
        }
        for (Tasks.Handle timer : this.timers) {
            timer.cancel();
        }
        this.timers.clear();
        if (this.commands != null) {
            this.commands.unregisterAll();
        }
        if (this.extras != null) {
            this.extras.shutdown();
        }
        if (this.accounts != null) {
            this.accounts.flush();
        }
        // сеть — после функций: они ещё дописывают общие данные / the network goes after the features: they still write shared data
        if (this.network != null) {
            this.network.stop();
            this.network = null;
        }
        this.syncFiles(); // 1.6.0: последними, когда все файлы уже дописаны / the last, when every file is written
        if (this.vaultHook != null) {
            ((com.igrobar.ibeconomy.hook.VaultHook) this.vaultHook).unregister();
        }
        Bukkit.getServicesManager().unregisterAll(this);
        if (this.storage != null) {
            this.storage.close();
        }
        if (this.tasks != null) {
            this.tasks.cancelAll();
        }
    }

    private static boolean vaultPresent() {
        try {
            Class.forName("net.milkbowl.vault.economy.Economy");
            return true;
        } catch (ClassNotFoundException exception) {
            return false;
        }
    }

    /**
     * Дописывает строки сразу после строки sub (например "  floating:") внутри раздела section, если в этом подразделе
     * ещё нет ключа key. Отступы подраздела — 4 пробела. Возвращает true, если дописано.
     * Inserts lines right after the sub line inside section unless the sub-section already has key. Returns true if added.
     */
    public static boolean insertAfter(java.io.File file, String section, String sub, String key, List<String> add) throws java.io.IOException {
        if (!file.isFile()) {
            return false;
        }
        List<String> lines = new java.util.ArrayList<>(List.of(java.nio.file.Files.readString(file.toPath(), java.nio.charset.StandardCharsets.UTF_8).split("\\R", -1)));
        int start = -1;
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).startsWith(section + ":")) {
                start = i;
                break;
            }
        }
        if (start < 0) {
            return false;
        }
        for (int i = start + 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (!line.isEmpty() && !line.startsWith(" ") && !line.startsWith("#")) {
                return false; // раздел кончился / the section ended
            }
            if (line.startsWith(sub) && line.substring(sub.length()).trim().replaceAll("#.*$", "").isEmpty()) {
                int end = i + 1;
                while (end < lines.size() && (lines.get(end).startsWith("    ") || lines.get(end).trim().isEmpty() || lines.get(end).trim().startsWith("#"))) {
                    if (lines.get(end).trim().startsWith(key)) {
                        return false;
                    }
                    if (lines.get(end).trim().isEmpty()) {
                        break;
                    }
                    end++;
                }
                lines.addAll(end, add);
                com.igrobar.ibeconomy.config.ConfigUpgrade.write(file.toPath(), String.join(System.lineSeparator(), lines), java.nio.charset.StandardCharsets.UTF_8);
                return true;
            }
        }
        return false;
    }

    /** Версия config.yml (config-version), до которой доводят разовые обновления. / config.yml version reached by one-time upgrades. */
    /** Номер плагина на bStats.org. / The plugin id on bStats.org. */
    private static final int BSTATS_ID = 35922;
    private com.igrobar.ibeconomy.metrics.Metrics metrics;

    /**
     * Анонимная статистика bStats (сколько серверов, версии). Выключается metrics: false здесь
     * или enabled: false в plugins/bStats/config.yml.
     * Anonymous bStats statistics (server count, versions). Turned off with metrics: false here
     * or enabled: false in plugins/bStats/config.yml.
     */
    private void startMetrics() {
        if (BSTATS_ID <= 0 || !this.getConfig().getBoolean("metrics", true)) {
            return;
        }
        try {
            com.igrobar.ibeconomy.metrics.Metrics stats = new com.igrobar.ibeconomy.metrics.Metrics(this, BSTATS_ID);
            stats.addCustomChart(new com.igrobar.ibeconomy.metrics.Metrics.SimplePie("storage",
                    () -> this.getConfig().getString("storage.type", "sqlite").toLowerCase(java.util.Locale.ROOT)));
            stats.addCustomChart(new com.igrobar.ibeconomy.metrics.Metrics.SimplePie("currencies",
                    () -> String.valueOf(this.currencies.ids().size())));
            stats.addCustomChart(new com.igrobar.ibeconomy.metrics.Metrics.SimplePie("holograms",
                    () -> this.getConfig().getBoolean("holograms.enabled", true) ? "on" : "off"));
            stats.addCustomChart(new com.igrobar.ibeconomy.metrics.Metrics.SimplePie("traders",
                    () -> this.getConfig().getBoolean("traders.enabled", true) ? "on" : "off"));
            stats.addCustomChart(new com.igrobar.ibeconomy.metrics.Metrics.SimplePie("network",
                    () -> this.getConfig().getBoolean("network.enabled", false) ? "on" : "off"));
            com.igrobar.ibeconomy.extra.UsageStats usage = new com.igrobar.ibeconomy.extra.UsageStats(this);
            usage.charts(stats);
            // bStats забирает данные через 3-6 минут после старта, потом раз в 30 минут / bStats takes the data 3-6 minutes after the start, then every 30 minutes
            this.tasks.asyncTimer(usage::refresh, 1200L, 30_000L);
            this.metrics = stats;
        } catch (Throwable throwable) {
            this.getLogger().log(Level.FINE, "bStats: " + throwable.getMessage());
        }
    }

    private static final int CONFIG_VERSION = 54;

    /** 1.4.1: разовая починка config.yml и файлов шаблонов. / A one-time repair of config.yml and the template files. */
    private void repairFiles(File configFile) {
        record Target(String name, String section, boolean fill) {
        }
        List<Target> targets = List.of(new Target("config.yml", null, true), new Target("shop.yml", "shops", false),
                new Target("holograms-templates.yml", "templates", true), new Target("traders-templates.yml", "presets", true),
                new Target("cases-templates.yml", null, false));
        for (Target target : targets) {
            File file = target.name().equals("config.yml") ? configFile : this.file(target.name());
            if (!file.isFile()) {
                continue;
            }
            try {
                byte[] before = java.nio.file.Files.readAllBytes(file.toPath());
                File copy = this.file(target.name() + ".before-1.4.1");
                java.nio.file.Files.write(copy.toPath(), before); // копия до правки / a copy before any change
                List<String> notes;
                try (java.io.InputStream defaults = this.getResource(target.name())) {
                    if (target.name().equals("config.yml")) {
                        // старый раздел coinflip уже перенесён в casino.coinflip / the old coinflip section was moved already
                        org.bukkit.configuration.file.YamlConfiguration yaml = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(file);
                        java.util.Set<String> drop = yaml.isConfigurationSection("casino.coinflip") ? java.util.Set.of("coinflip") : java.util.Set.of();
                        notes = com.igrobar.ibeconomy.config.ConfigUpgrade.repair(defaults, file, drop);
                    } else {
                        notes = com.igrobar.ibeconomy.config.ConfigUpgrade.repairTemplates(defaults, file, target.section(), target.fill());
                    }
                }
                byte[] after = java.nio.file.Files.readAllBytes(file.toPath());
                if (java.util.Arrays.equals(before, after)) {
                    java.nio.file.Files.deleteIfExists(copy.toPath()); // ничего не поменялось / nothing changed
                } else {
                    this.getLogger().info(target.name() + " was checked and repaired (your values are kept, a copy: " + copy.getName() + "): "
                            + String.join("; ", notes));
                }
            } catch (java.io.IOException | RuntimeException exception) {
                this.getLogger().warning("Could not check " + target.name() + ": " + exception.getMessage());
            }
        }
    }


    /**
     * Перенести старый раздел coinflip в casino.coinflip (текстом, комментарии остаются). Если монетка была включена —
     * включается казино, но из игр только монетка. / Move the old coinflip section into casino.coinflip (as text).
     */
    /**
     * 1.3.3: преимущество сервера в краше, минах и башне 4 → 10, только если админ его не менял.
     * 1.3.3: the server's edge in crash, mines and tower 4 → 10, only if the admin kept the old default.
     */
    public static List<String> raiseHouseEdge(File configFile) throws java.io.IOException {
        List<String> lines = new java.util.ArrayList<>(java.nio.file.Files.readAllLines(configFile.toPath(), java.nio.charset.StandardCharsets.UTF_8));
        List<String> changed = new java.util.ArrayList<>();
        boolean casino = false;
        String game = null;
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (!line.isEmpty() && !line.startsWith(" ") && !line.startsWith("#")) {
                casino = line.startsWith("casino:");
                game = null;
                continue;
            }
            if (!casino) {
                continue;
            }
            if (line.startsWith("  ") && !line.startsWith("   ") && line.trim().endsWith(":")) {
                game = line.trim().substring(0, line.trim().length() - 1);
                continue;
            }
            if (game != null && java.util.Set.of("crash", "mines", "tower").contains(game) && line.matches("    house-edge: 4(\\.0)?(\\s+#.*)?")) {
                lines.set(i, line.replaceFirst("house-edge: 4(\\.0)?", "house-edge: 10"));
                changed.add(game);
            }
        }
        if (!changed.isEmpty()) {
            java.nio.file.Files.write(configFile.toPath(), lines, java.nio.charset.StandardCharsets.UTF_8);
        }
        return changed;
    }

    public static List<String> moveCoinflip(File configFile) throws java.io.IOException {
        List<String> moved = new java.util.ArrayList<>();
        String text = java.nio.file.Files.readString(configFile.toPath(), java.nio.charset.StandardCharsets.UTF_8);
        org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
        try {
            yaml.loadFromString(text);
        } catch (org.bukkit.configuration.InvalidConfigurationException exception) {
            return moved;
        }
        org.bukkit.configuration.ConfigurationSection old = yaml.getConfigurationSection("coinflip");
        int casino = text.indexOf("\ncasino:\n");
        if (old == null || casino < 0) {
            return moved;
        }
        int coin = text.indexOf("\n  coinflip:\n", casino);
        int next = coin < 0 ? -1 : text.indexOf("\n  jackpot:\n", coin);
        if (coin < 0 || next < 0) {
            return moved;
        }
        String block = text.substring(coin, next);
        for (String key : List.of("command", "currency", "min", "max", "fee-percent", "expire-seconds")) {
            if (!old.contains(key) || old.isConfigurationSection(key)) {
                continue;
            }
            Object value = old.get(key);
            String rendered = value instanceof String string ? "\"" + string.replace("\"", "\\\"") + "\"" : String.valueOf(value);
            String updated = block.replaceFirst("\n    " + java.util.regex.Pattern.quote(key) + ": [^\n]*",
                    java.util.regex.Matcher.quoteReplacement("\n    " + key + ": " + rendered));
            if (!updated.equals(block)) {
                block = updated;
                moved.add(key);
            }
        }
        if (old.contains("aliases") && old.isList("aliases")) {
            block = block.replaceFirst("\n    aliases: [^\n]*", java.util.regex.Matcher.quoteReplacement("\n    aliases: " + old.getStringList("aliases")));
            moved.add("aliases");
        }
        String result = text.substring(0, coin) + block + text.substring(next);
        if (old.getBoolean("enabled", false)) {
            // включить казино, но из игр только монетку / turn the casino on, but only the coinflip game
            int start = result.indexOf("\ncasino:\n");
            String head = result.substring(0, start);
            String tail = result.substring(start);
            tail = tail.replaceFirst("\n  enabled: false", "\n  enabled: true");
            for (String game : List.of("jackpot", "rps", "crash", "roulette", "mines", "tower", "slots", "blackjack")) {
                tail = tail.replaceFirst("(\n  " + game + ":\n    enabled: )true", "$1false");
            }
            result = head + tail;
            moved.add("enabled");
        }
        if (!result.equals(text)) {
            com.igrobar.ibeconomy.config.ConfigUpgrade.write(configFile.toPath(), result, java.nio.charset.StandardCharsets.UTF_8);
        }
        return moved;
    }

    /** Файл шаблонов кейсов из тестовой сборки: ни у одного кейса нет animation и effect. / A test-build case templates file. */
    public static boolean outdatedCaseTemplates(File file) {
        if (!file.isFile()) {
            return false;
        }
        org.bukkit.configuration.file.YamlConfiguration yaml = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(file);
        org.bukkit.configuration.ConfigurationSection cases = yaml.getConfigurationSection("cases");
        if (cases == null || cases.getKeys(false).isEmpty()) {
            return false;
        }
        for (String id : cases.getKeys(false)) {
            if (cases.contains(id + ".animation") || cases.contains(id + ".effect") || cases.contains(id + ".above") || cases.contains(id + ".hologram")) {
                return false;
            }
        }
        return true;
    }

    /**
     * Один раз: старые строки магазина по умолчанию → ключи-предметы и {t:} тексты; ключи от других кейсов
     * добавляются в свободные слоты. Свои товары и изменённые строки админа не трогаются.
     * Once: the old default shop lines → key items and {t:} texts; keys to the other cases go into free slots.
     * The admin's own goods and changed lines stay.
     */
    public static List<String> upgradeShop(File shopFile) throws java.io.IOException {
        List<String> changes = new java.util.ArrayList<>();
        String text = java.nio.file.Files.readString(shopFile.toPath(), java.nio.charset.StandardCharsets.UTF_8);
        String updated = text.replace("\"ibcase givekey %player% donate 1\"", "\"ibcase givekey %player% donate 1 item\"")
                .replace("'ibcase givekey %player% donate 1'", "'ibcase givekey %player% donate 1 item'")
                .replace("\"&bКлюч от донатного кейса / Donation case key\"", "\"&b{key:donate}\"")
                .replace("\"&8Донат-магазин / Donation shop\"", "\"{t:shop-title}\"")
                .replace("\"&eЦена / Price: &f%price%\"", "\"&e{t:shop-price}: &f%price%\"");
        if (!updated.equals(text)) {
            com.igrobar.ibeconomy.config.ConfigUpgrade.write(shopFile.toPath(), updated, java.nio.charset.StandardCharsets.UTF_8);
            changes.add("the donate key is now a key item, texts follow the player's language");
        }
        org.bukkit.configuration.file.YamlConfiguration shop = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(shopFile);
        org.bukkit.configuration.ConfigurationSection items = shop.getConfigurationSection("items");
        if (items == null) {
            return changes;
        }
        java.util.Set<Integer> used = new java.util.HashSet<>();
        java.util.Set<String> keyed = new java.util.HashSet<>();
        for (String id : items.getKeys(false)) {
            used.add(items.getInt(id + ".slot", -1));
            for (String command : items.getStringList(id + ".commands")) {
                String[] parts = command.trim().toLowerCase(java.util.Locale.ROOT).split("\\s+");
                if (parts.length >= 4 && parts[0].replace("/", "").equals("ibcase") && parts[1].equals("givekey")) {
                    keyed.add(parts[3]);
                }
            }
        }
        int size = Math.max(1, Math.min(6, shop.getInt("rows", 3))) * 9;
        Object[][] keys = {{"common", 500, "dollars", new int[] {12, 10, 9}}, {"rare", 2500, "dollars", new int[] {14, 16, 17}},
                {"donate", 50, "", new int[] {13, 14, 15}}, {"legendary", 200, "", new int[] {16, 17, 18}}};
        boolean added = false;
        for (Object[] key : keys) {
            String id = (String) key[0];
            if (keyed.contains(id) || items.contains("key-" + id)) {
                continue;
            }
            int slot = -1;
            for (int wanted : (int[]) key[3]) {
                if (wanted < size && !used.contains(wanted)) {
                    slot = wanted;
                    break;
                }
            }
            for (int free = 0; slot < 0 && free < size; free++) {
                if (!used.contains(free)) {
                    slot = free;
                }
            }
            if (slot < 0) {
                continue;
            }
            used.add(slot);
            String path = "key-" + id + ".";
            items.set(path + "slot", slot);
            items.set(path + "icon", "TRIPWIRE_HOOK");
            items.set(path + "name", "&b{key:" + id + "}");
            items.set(path + "lore", List.of("{t:shop-key-lore}", "", "&e{t:shop-price}: &f%price%"));
            items.set(path + "price", key[1]);
            items.set(path + "currency", key[2]);
            items.set(path + "commands", List.of("ibcase givekey %player% " + id + " 1 item"));
            items.set(path + "permission", "");
            items.set(path + "once", false);
            changes.add("added key-" + id + " (slot " + slot + ")");
            added = true;
        }
        if (added) {
            shop.save(shopFile);
        }
        return changes;
    }

    /**
     * 1.4.4: защита config.yml. Пропавший или пустой файл (оборванная запись, сбой диска) не превращается в стандартный конфиг:
     * возвращается последняя хорошая копия backups/config/config-last-good.yml. Перед разовым обновлением (config-version)
     * делается копия backups/config/config-v<версия>-<дата>.yml. Хороший файл каждый запуск копируется в config-last-good.yml.
     * 1.4.4: config.yml protection. A missing or empty file (a broken write, a disk failure) does not become the default config:
     * the last good copy backups/config/config-last-good.yml is put back. Before a one-time upgrade (config-version) a copy
     * backups/config/config-v<version>-<date>.yml is made. A good file is copied to config-last-good.yml on every start.
     */
    private void guardConfig() {
        File file = new File(this.getDataFolder(), "config.yml");
        File dir = new File(this.getDataFolder(), "backups" + File.separator + "config");
        File lastGood = new File(dir, "config-last-good.yml");
        try {
            new File(file.getPath() + ".tmp").delete(); // недописанный временный файл / a leftover temp file
            if (!file.isFile()) {
                // файла нет: был хороший — вернуть его, иначе первый запуск / no file: put the good copy back, else a first start
                if (lastGood.isFile() && lastGood.length() > 0) {
                    com.igrobar.ibeconomy.config.ConfigFiles.create(file, java.nio.file.Files.readString(lastGood.toPath(), java.nio.charset.StandardCharsets.UTF_8));
                    this.getLogger().severe("config.yml was MISSING — restored from " + lastGood.getPath() + ". Check your settings.");
                }
                return;
            }
            String text = java.nio.file.Files.readString(file.toPath(), java.nio.charset.StandardCharsets.UTF_8);
            if (text.isBlank()) {
                if (lastGood.isFile() && lastGood.length() > 0) {
                    com.igrobar.ibeconomy.config.ConfigFiles.create(file, java.nio.file.Files.readString(lastGood.toPath(), java.nio.charset.StandardCharsets.UTF_8));
                    this.getLogger().severe("config.yml was EMPTY — restored from " + lastGood.getPath() + ". Check your settings.");
                } else {
                    java.nio.file.Files.move(file.toPath(), new File(file.getPath() + ".empty-" + System.currentTimeMillis()).toPath());
                    this.getLogger().severe("config.yml was EMPTY and there is no backup — a default config.yml is created.");
                }
                return;
            }
            text = com.igrobar.ibeconomy.config.ConfigFiles.read(file);
            org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
            try {
                yaml.loadFromString(text);
            } catch (org.bukkit.configuration.InvalidConfigurationException exception) {
                // ошибка в YAML — ничего не трогаем, админ исправит / a YAML error — touch nothing, the admin fixes it
                this.getLogger().severe("config.yml has a YAML error, nothing is changed in it: " + exception.getMessage());
                return;
            }
            if (!dir.isDirectory() && !dir.mkdirs()) {
                return;
            }
            int version = com.igrobar.ibeconomy.config.ConfigUpgrade.version(file);
            if (version < CONFIG_VERSION) {
                String stamp = new java.text.SimpleDateFormat("yyyyMMdd-HHmmss").format(new java.util.Date());
                java.nio.file.Files.writeString(new File(dir, "config-v" + version + "-" + stamp + ".yml").toPath(), text, java.nio.charset.StandardCharsets.UTF_8);
            }
            com.igrobar.ibeconomy.config.ConfigUpgrade.write(lastGood.toPath(), text);
        } catch (java.io.IOException | RuntimeException exception) {
            this.getLogger().warning("Could not back up config.yml: " + exception.getMessage());
        }
    }

    /** 1.5.1: файл плагина на своём месте (папки shops, cases, holograms, game, data). / A plugin file in its folder. */
    public File file(String name) {
        return com.igrobar.ibeconomy.config.PluginFiles.file(this.getDataFolder(), name);
    }

    /** Файл из jar на своё место. / A bundled file to its place. */
    public void saveFile(String name) {
        try {
            boolean fresh = name.equals("newbie-path.yml") && !this.file(name).isFile();
            com.igrobar.ibeconomy.config.PluginFiles.saveDefault(this.getDataFolder(), name, this::getResource);
            if (fresh && !this.firstRun) {
                // 1.5.7: сервер обновился — путь новичка ждёт, пока его включит админ / an updated server: the newbie path waits for the admin
                java.nio.file.Path path = this.file(name).toPath();
                String text = com.igrobar.ibeconomy.config.ConfigEdit.set(java.nio.file.Files.readString(path), "false", "enabled");
                if (text != null) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.write(path, text);
                }
            }
        } catch (java.io.IOException exception) {
            this.getLogger().warning("Could not create " + name + ": " + exception.getMessage());
        }
    }

    /** 1.5.1: старые файлы из корня — по папкам. Раньше всего остального. / Old root files go to folders, before anything else. */
    private void sortFiles() {
        this.getDataFolder().mkdirs();
        List<String> warnings = new java.util.ArrayList<>();
        List<String> moved = com.igrobar.ibeconomy.config.PluginFiles.migrate(this.getDataFolder(), warnings);
        if (!moved.isEmpty()) {
            this.getLogger().info("Files are sorted into folders now (what is where: FILES.txt): " + String.join(", ", moved));
        }
        warnings.forEach(warning -> this.getLogger().warning("Files: " + warning));
        com.igrobar.ibeconomy.config.PluginFiles.readme(this.getDataFolder());
    }

    private void loadFiles() {
        this.sortFiles();
        this.guardConfig();
        // null — плагин ставится впервые: блоки приватов продаются сразу / null — the first install: private blocks are on sale at once
        java.util.Set<String> privatePrices = null;
        // 1.6.1: обновления идут на рабочей копии общего config.yml, потом он раскладывается по файлам
        // 1.6.1: the upgrades run on a working copy of the whole config.yml, then it is split into its files
        File configFile = new File(this.getDataFolder(), "backups" + File.separator + "config" + File.separator + "config-work.yml");
        String started = null;
        try {
            configFile.getParentFile().mkdirs();
            boolean missing = !this.configFile().isFile();
            if (missing) {
                configFile.delete();
            } else {
                started = com.igrobar.ibeconomy.config.ConfigFiles.read(this.configFile());
                com.igrobar.ibeconomy.config.ConfigUpgrade.write(configFile.toPath(), started);
            }
            if (!this.firstRun || this.extras != null) {
                privatePrices = com.igrobar.ibeconomy.config.ConfigUpgrade.privatePrices(configFile);
            }
            if (missing) {
                this.saveDefaultConfig();
                started = com.igrobar.ibeconomy.config.ConfigFiles.read(this.configFile());
                com.igrobar.ibeconomy.config.ConfigUpgrade.write(configFile.toPath(), started);
            }
        } catch (java.io.IOException exception) {
            this.getLogger().log(Level.SEVERE, "Could not read config.yml", exception);
        }
        try (java.io.InputStream defaults = this.getResource("config.yml")) {
            // Любой удалённый раздел (и из первых версий) возвращается по умолчанию в конец config.yml.
            // Any removed section (from the first versions too) comes back with defaults at the end of config.yml.
            List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.appendMissing(defaults, configFile, null);
            if (!added.isEmpty()) {
                this.getLogger().info("Missing settings were added to the end of config.yml: " + String.join(", ", added));
            }
        } catch (java.io.IOException exception) {
            this.getLogger().warning("Could not update config.yml: " + exception.getMessage());
        }
        // 1.1.4: интервал проверки обновлений в секундах и запасной GitHub / update check interval in seconds and GitHub fallback
        try (java.io.InputStream defaults = this.getResource("config.yml")) {
            List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile,
                    "update-check", java.util.Map.of("interval-seconds", new com.igrobar.ibeconomy.config.ConfigUpgrade.Rename("interval-hours",
                            com.igrobar.ibeconomy.config.ConfigUpgrade::hoursToSeconds)));
            if (!added.isEmpty()) {
                this.getLogger().info("New settings were added to update-check in config.yml: " + String.join(", ", added));
            }
        } catch (java.io.IOException exception) {
            this.getLogger().warning("Could not update config.yml: " + exception.getMessage());
        }
        // 1.1.5: карта награды дня / daily reward map
        try (java.io.InputStream defaults = this.getResource("config.yml")) {
            List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile,
                    "daily", java.util.Map.of());
            if (!added.isEmpty()) {
                this.getLogger().info("New settings were added to daily in config.yml: " + String.join(", ", added));
            }
        } catch (java.io.IOException exception) {
            this.getLogger().warning("Could not update config.yml: " + exception.getMessage());
        }
        // 1.2.0: новые настройки шахт и заработка / new mine and earnings settings
        for (String section : List.of("mines", "earnings")) {
            try (java.io.InputStream defaults = this.getResource("config.yml")) {
                List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile,
                        section, java.util.Map.of());
                if (!added.isEmpty()) {
                    this.getLogger().info("New settings were added to " + section + " in config.yml: " + String.join(", ", added));
                }
            } catch (java.io.IOException exception) {
                this.getLogger().warning("Could not update config.yml: " + exception.getMessage());
            }
        }
        // Разовые обновления по config-version: каждое делается один раз, дальше настройки только у админа.
        // One-time upgrades by config-version: each runs once, after that the settings are the admin's.
        try {
            int version = com.igrobar.ibeconomy.config.ConfigUpgrade.version(configFile);
            // 1.5.7: вид окна выбора карты в магазине приватов; у карт нет рамок — и у него нет / the look of the map choice in the private shop; no frames on maps — none here
            org.bukkit.configuration.ConfigurationSection privates = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getConfigurationSection("private-blocks");
            if (privates != null && !privates.isSet("choose")) {
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    if (com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "private-blocks", "choose", "  maps:")
                            && privates.getKeys(true).stream().noneMatch(key -> key.endsWith(".shop.frame") && !privates.getString(key, "").isBlank())) {
                        com.igrobar.ibeconomy.config.ConfigEdit.set(configFile, "\"\"", "private-blocks", "choose", "frame");
                    }
                }
            }
            // 1.5.7: окна вместо ответа в чате — включены у всех, настройка появляется сама / windows instead of chat answers: on for everyone, the setting appears by itself
            org.bukkit.configuration.ConfigurationSection menus = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getConfigurationSection("menu");
            if (menus != null && !menus.isSet("windows")) {
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "menu", "windows", "  dialog-screens:");
                }
            }
            // 1.5.7: меню main больше нет, а в настройке оно осталось — главное меню теперь hub / the main menu is gone but the setting still names it: hub now
            if (version >= 47 && !new File(this.getDataFolder(), "menus/main.yml").isFile()
                    && "main".equalsIgnoreCase(org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getString("menu.home-menu", "").trim())) {
                com.igrobar.ibeconomy.config.ConfigEdit.set(configFile, "hub", "menu", "home-menu");
                this.getLogger().info("config.yml: menu.home-menu is hub now (the main menu is gone).");
            }
            if (version < 1) {
                // 1.2.2: строки голограммы привата (hologram.lines) в каждую карту, где их нет. Больше ничего не меняется.
                // 1.2.2: privat hologram lines (hologram.lines) into every map that has none. Nothing else is changed.
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile,
                            "private-blocks", "maps", java.util.Set.of("types", "flags", "effects.list"), java.util.Set.of("hologram.lines"));
                    if (!added.isEmpty()) {
                        this.getLogger().info("New settings were added to config.yml: " + String.join(", ", added));
                    }
                }
                // 1.2.2: приваты анархии — куб: у видов с height: 0 ставится height = половина size. Выживание не трогается.
                // 1.2.2: anarchy privates are cubes: types with height: 0 get height = half of size. Survival is not touched.
                int cubes = com.igrobar.ibeconomy.config.ConfigUpgrade.cubeHeights(configFile, "private-blocks", "maps", "anarchy");
                if (cubes > 0) {
                    this.getLogger().info("Anarchy private blocks are now cubes (height = half of size) in config.yml: " + cubes + " types.");
                }
            }
            if (version < 2) {
                // 1.3.0: новые настройки голограмм (анимации, клики, высота...) дописываются в раздел holograms один раз;
                // в старый стандартный список earn-types добавляется TRADER_SELL. Остальное не трогается.
                // 1.3.0: new hologram settings (animations, clicks, height...) are added to the holograms section once;
                // TRADER_SELL is added to the old default earn-types list. Nothing else is touched.
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile, "holograms", java.util.Map.of());
                    if (!added.isEmpty()) {
                        this.getLogger().info("New hologram settings were added to config.yml: " + String.join(", ", added));
                    }
                }
                String text = java.nio.file.Files.readString(configFile.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                String oldEarn = "  earn-types: [DEPOSIT, REWARD, SELL, SIGN_SELL, DAILY, LOTTERY_WIN, COINFLIP_WIN, BOUNTY_WIN, INTEREST, DEATH_GAIN]";
                if (text.contains(oldEarn)) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.write(configFile.toPath(), text.replace(oldEarn,
                            "  earn-types: [DEPOSIT, REWARD, SELL, SIGN_SELL, TRADER_SELL, DAILY, LOTTERY_WIN, COINFLIP_WIN, BOUNTY_WIN, INTEREST, DEATH_GAIN]"),
                            java.nio.charset.StandardCharsets.UTF_8);
                }
            }
            if (version < 3) {
                // 1.3.1: ключ от кейса в shop.yml — встроенные кейсы вместо CrateReloaded. Меняется только старая строка
                // по умолчанию (один раз); свои команды и товары админа не трогаются.
                // 1.3.1: the case key in shop.yml uses the built-in cases instead of CrateReloaded. Only the old default
                // line changes (once); the admin's own commands and goods stay.
                File shopFile = this.file("shop.yml");
                if (shopFile.isFile()) {
                    String shop = java.nio.file.Files.readString(shopFile.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                    String updated = shop.replace("\"crate give %player% donate 1\"", "\"ibcase givekey %player% donate 1\"")
                            .replace("'crate give %player% donate 1'", "'ibcase givekey %player% donate 1'")
                            .replace("\"&bКлюч от кейса / Crate key\"", "\"&bКлюч от донатного кейса / Donation case key\"");
                    if (!updated.equals(shop)) {
                        com.igrobar.ibeconomy.config.ConfigUpgrade.write(shopFile.toPath(), updated, java.nio.charset.StandardCharsets.UTF_8);
                        this.getLogger().info("shop.yml: the case key now gives a key to the built-in donate case (ibcase givekey).");
                    }
                }
            }
            if (version < 4) {
                // 1.3.1: магазин выдаёт ключи-предметы, тексты на языке игрока, ключи от всех кейсов.
                // 1.3.1: the shop gives key items, texts in the player's language, keys to every case.
                File shopFile = this.file("shop.yml");
                if (shopFile.isFile()) {
                    List<String> changes = upgradeShop(shopFile);
                    if (!changes.isEmpty()) {
                        this.getLogger().info("shop.yml: " + String.join("; ", changes));
                    }
                }
            }
            if (version < 6) {
                // 1.3.3: монетка стала частью казино — свои значения старого раздела coinflip переносятся в casino.coinflip.
                // 1.3.3: coinflip became part of the casino — the old coinflip values move to casino.coinflip.
                List<String> moved = moveCoinflip(configFile);
                if (!moved.isEmpty()) {
                    this.getLogger().info("config.yml: coinflip settings moved to casino.coinflip: " + String.join(", ", moved));
                }
            }
            if (version < 5) {
                // 1.3.1: новые настройки кейсов (above, effect, effect-color...) добавляются в раздел cases один раз.
                // 1.3.1: new case settings (above, effect, effect-color...) are added to the cases section once.
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile, "cases", java.util.Map.of());
                    if (!added.isEmpty()) {
                        this.getLogger().info("New case settings were added to config.yml: " + String.join(", ", added));
                    }
                }
                // cases-templates.yml из тестовых сборок 1.3.1 (ещё без animation и effect) меняется на новый один раз,
                // старый остаётся рядом копией. / cases-templates.yml from 1.3.1 test builds (without animation and effect)
                // is replaced with the new one once; the old one stays next to it as a copy.
                File templates = this.file("cases-templates.yml");
                if (outdatedCaseTemplates(templates)) {
                    File copy = this.file("cases-templates.yml.old-" + System.currentTimeMillis());
                    java.nio.file.Files.copy(templates.toPath(), copy.toPath());
                    try (java.io.InputStream fresh = this.getResource("cases-templates.yml")) {
                        if (fresh != null) {
                            java.nio.file.Files.copy(fresh, templates.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                            this.getLogger().info("cases-templates.yml was replaced with the new one (animation, effect for each case); the old file: " + copy.getName());
                        }
                    }
                }
            }
            if (version < 7) {
                // 1.3.3: cases.disabled-maps и casino.disabled-maps (по умолчанию [hub]) дописываются один раз.
                // 1.3.3: cases.disabled-maps and casino.disabled-maps (default [hub]) are added once.
                for (String section : List.of("cases", "casino")) {
                    try (java.io.InputStream defaults = this.getResource("config.yml")) {
                        List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile, section, java.util.Map.of());
                        if (!added.isEmpty()) {
                            this.getLogger().info("New " + section + " settings were added to config.yml: " + String.join(", ", added));
                        }
                    }
                }
            }
            if (version < 10) {
                // 1.3.4: donation-shop.disabled-maps (по умолчанию [hub]) / donation-shop.disabled-maps (default [hub])
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile, "donation-shop", java.util.Map.of());
                    if (!added.isEmpty()) {
                        this.getLogger().info("New donation-shop settings were added to config.yml: " + String.join(", ", added));
                    }
                }
                // 1.3.4: exchange.credit-maps / exchange.credit-maps
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile, "exchange", java.util.Map.of());
                    if (!added.isEmpty()) {
                        this.getLogger().info("New exchange settings were added to config.yml: " + String.join(", ", added));
                    }
                }
            }
            if (version < 9) {
                // 1.3.4: bounty.disabled-maps (по умолчанию [hub]) / bounty.disabled-maps (default [hub])
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile, "bounty", java.util.Map.of());
                    if (!added.isEmpty()) {
                        this.getLogger().info("New bounty settings were added to config.yml: " + String.join(", ", added));
                    }
                }
            }
            if (version < 8) {
                List<String> raised = raiseHouseEdge(configFile);
                if (!raised.isEmpty()) {
                    this.getLogger().info("config.yml: casino house-edge 4 -> 10 in " + String.join(", ", raised));
                }
            }
            if (version < 11) {
                // 1.4.0: sell.floating.per-map и treasury.collect.auction — одна строка в подраздел, если её нет.
                // 1.4.0: sell.floating.per-map and treasury.collect.auction — one line into the sub-section if missing.
                List<String> added = new java.util.ArrayList<>();
                if (insertAfter(configFile, "sell", "  floating:", "per-map:", List.of(
                        "    # 1.4.0: true — у каждой карты своя плавающая цена / every map has its own floating price",
                        "    per-map: true"))) {
                    added.add("sell.floating.per-map");
                }
                if (insertAfter(configFile, "treasury", "  collect:", "auction:", List.of(
                        "    # 1.4.0: налог и сбор аукциона / auction tax and fees",
                        "    auction: true"))) {
                    added.add("treasury.collect.auction");
                }
                if (!added.isEmpty()) {
                    this.getLogger().info("New settings were added to config.yml: " + String.join(", ", added));
                }
            }
            if (version < 12) {
                // 1.4.0: pass.mode/maps/disabled-maps/map-levels, quests.maps, economy-events.click/command/aliases
                for (String section : List.of("pass", "quests", "economy-events")) {
                    try (java.io.InputStream defaults = this.getResource("config.yml")) {
                        List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingKeys(defaults, configFile, section, java.util.Map.of());
                        if (!added.isEmpty()) {
                            this.getLogger().info("New " + section + " settings were added to config.yml: " + String.join(", ", added));
                        }
                    }
                }
            }
            if (version < 13) {
                // 1.4.1: разовая починка всех основных файлов: порядок как в новом файле, недостающие настройки,
                // пропавшие false. Значения админа не меняются; перед правкой — копия *.before-1.4.1.
                // 1.4.1: a one-time repair of the main files: the new file's order, missing settings, lost false values.
                // The admin's values are kept; a *.before-1.4.1 copy is made first.
                this.repairFiles(configFile);
            }
            if (version < 14) {
                // 1.4.4: очистка за неактивность — private-blocks.cleanup и realty.cleanup (с комментариями), если их нет.
                // 1.4.4: inactivity cleanup — private-blocks.cleanup and realty.cleanup (with comments) if missing.
                List<String> added = new java.util.ArrayList<>();
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    if (com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "private-blocks", "cleanup", "  maps:")) {
                        added.add("private-blocks.cleanup");
                    }
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    if (com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "realty", "cleanup", null)) {
                        added.add("realty.cleanup");
                    }
                }
                if (!added.isEmpty()) {
                    this.getLogger().info("config.yml updated: " + String.join(", ", added));
                }
            }
            if (version < 15) {
                // 1.4.4: подписки — налог на приват вместо аренды, примеры выключены (enabled: false). Повтор безопасен.
                // 1.4.4: subscriptions — a privat tax instead of rent, examples are off (enabled: false). Safe to repeat.
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.migrateSubscriptions(defaults, configFile);
                    if (!added.isEmpty()) {
                        this.getLogger().info("config.yml updated: " + String.join(", ", added));
                    }
                }
            }
            if (version < 16) {
                // 1.4.4: menu.home-button — кнопка «Главное меню» в меню-сундуках (с комментарием), если её нет.
                // 1.4.4: menu.home-button — the Main menu button in chest menus (with comments) if missing.
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    if (com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "menu", "home-button", "  # окна и у функций")) {
                        this.getLogger().info("config.yml updated: menu.home-button");
                    }
                }
            }
            if (version < 19) {
                // 1.4.5 (config-version 17–18, всё повторно безопасно / every step is safe to repeat):
                // 1.4.5: join-message.head.wait-seconds и public-top.head-source, если их нет. Значения админа не трогаются.
                // 1.4.5: join-message.head.wait-seconds and public-top.head-source if missing. Admin values are untouched.
                java.util.List<String> added = new java.util.ArrayList<>();
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile,
                            "join-message", null, java.util.Set.of(), java.util.Set.of("head.wait-seconds")));
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile,
                            "public-top", null, java.util.Set.of(), java.util.Set.of("head-source")));
                }
                // 1.4.5: свои меню, бустеры, профессии, статуи — новые разделы целиком; награды за серию /daily,
                // плавающие цены торговцев, кнопки «Профессии» и «Бустеры» в /ibmenu. Значения админа не трогаются.
                // 1.4.5: custom menus, boosters, jobs, statues — whole new sections; /daily streak rewards,
                // trader floating prices, the Jobs and Boosters buttons in /ibmenu. Admin values are untouched.
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.appendMissing(defaults, configFile,
                            java.util.List.of("custom-menus", "boosters", "jobs", "top-statues", "menu-items")));
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile,
                            "daily", null, java.util.Set.of(), java.util.Set.of("milestones")));
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile,
                            "traders", null, java.util.Set.of(), java.util.Set.of("floating-prices")));
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile,
                            "menu", null, java.util.Set.of(), java.util.Set.of("home-menu", "hub-world", "hub-use-command", "buttons.main-menu", "buttons.jobs", "buttons.boosters",
                                    "admin.buttons.statues", "admin.buttons.menus")));
                }
                if (!added.isEmpty()) {
                    this.getLogger().info("New settings were added to config.yml: " + String.join(", ", added));
                }
            }
            if (version < 20) {
                // 1.4.6: наборы при входе (join-kits) — новый раздел целиком, примеры выключены. Значения админа не трогаются.
                // 1.4.6: join kits (join-kits) — a whole new section, the examples are off. Admin values are untouched.
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    java.util.List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.appendMissing(defaults, configFile,
                            java.util.List.of("join-kits"));
                    if (!added.isEmpty()) {
                        this.getLogger().info("New settings were added to config.yml: " + String.join(", ", added));
                    }
                }
            }
            if (version < 21) {
                // 1.4.8: sell.damaged-items (поношенные вещи в /sell), если нет. Значения админа не трогаются.
                // 1.4.8: sell.damaged-items (worn items in /sell) if missing. Admin values are untouched.
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    java.util.List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile,
                            "sell", null, java.util.Set.of(), java.util.Set.of("damaged-items"));
                    // 1.4.7 добавил join-kits.to-treasury, но у тех, кто ставил 1.4.6, строка не появилась — дописываем.
                    // 1.4.7 added join-kits.to-treasury, but servers that had 1.4.6 never got the line — add it now.
                    try (java.io.InputStream again = this.getResource("config.yml")) {
                        added = new java.util.ArrayList<>(added);
                        added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(again, configFile,
                                "join-kits", null, java.util.Set.of(), java.util.Set.of("enabled", "on-world-change", "delay-ticks", "to-treasury")));
                    }
                    if (!added.isEmpty()) {
                        this.getLogger().info("New settings were added to config.yml: " + String.join(", ", added));
                    }
                }
            }
            if (version < 22) {
                // 1.4.8: traders.remote-permission; в /ibmenu «Призы топа» → «Торговцы» (только если кнопку не меняли)
                // 1.4.8: traders.remote-permission; in /ibmenu "Top prizes" → "Traders" (only if the button is unedited)
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    java.util.List<String> added = new java.util.ArrayList<>(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults,
                            configFile, "traders", null, java.util.Set.of(), java.util.Set.of("remote-permission")));
                    // 1.4.8, один раз: кнопки меню экономики /ibmenu (menu.buttons) — снова стандартные (там «Торговцы»).
                    // Старый config.yml сохраняется как config.yml.before-1.4.8.
                    // 1.4.8, once: the economy menu /ibmenu buttons (menu.buttons) are reset to the defaults (with "Traders").
                    // The old config.yml is kept as config.yml.before-1.4.8.
                    String text = java.nio.file.Files.readString(configFile.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                    String unix = text.replace("\r\n", "\n");
                    String stock;
                    try (java.io.InputStream again = this.getResource("config.yml")) {
                        stock = again == null ? "" : new String(again.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8).replace("\r\n", "\n");
                    }
                    String mine = menuButtons(unix);
                    String fresh = menuButtons(stock);
                    if (mine != null && fresh != null && !mine.equals(fresh)) {
                        java.nio.file.Files.copy(configFile.toPath(), this.file("config.yml.before-1.4.8").toPath(),
                                java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                        unix = unix.replace(mine, fresh);
                        java.nio.file.Files.writeString(configFile.toPath(), text.contains("\r\n") ? unix.replace("\n", "\r\n") : unix,
                                java.nio.charset.StandardCharsets.UTF_8);
                        added.add("menu.buttons (reset to the 1.4.8 defaults, old file: config.yml.before-1.4.8)");
                    }
                    if (!added.isEmpty()) {
                        this.getLogger().info("config.yml was updated for 1.4.8: " + String.join(", ", added));
                    }
                }
            }
            if (version < 23) {
                // 1.4.8, один раз: кнопки админ-меню (menu.admin.buttons) — снова стандартные (у «Голограмм» своя иконка).
                // 1.4.8, once: the admin menu buttons (menu.admin.buttons) are reset to the defaults (Holograms get their own icon).
                String text = java.nio.file.Files.readString(configFile.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                String unix = text.replace("\r\n", "\n");
                String stock;
                try (java.io.InputStream again = this.getResource("config.yml")) {
                    stock = again == null ? "" : new String(again.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8).replace("\r\n", "\n");
                }
                String mine = adminButtons(unix);
                String fresh = adminButtons(stock);
                if (mine != null && fresh != null && !mine.equals(fresh)) {
                    File backup = this.file("config.yml.before-1.4.8");
                    if (!backup.isFile()) {
                        java.nio.file.Files.copy(configFile.toPath(), backup.toPath());
                    }
                    unix = unix.replace(mine, fresh);
                    java.nio.file.Files.writeString(configFile.toPath(), text.contains("\r\n") ? unix.replace("\n", "\r\n") : unix,
                            java.nio.charset.StandardCharsets.UTF_8);
                    this.getLogger().info("config.yml was updated for 1.4.8: menu.admin.buttons (reset to the 1.4.8 defaults)");
                }
            }
            if (version < 24) {
                // 1.5.0: зарплата профессий и сундук-скупщик в подоходном налоге; сборы новых функций в казну; кнопки новых функций.
                // Новые разделы (orders, market...) уже дописаны выше: любой недостающий раздел дописывается сам.
                // 1.5.0: job pay and the seller chest in the income tax; treasury fees of the new features; buttons of the new features.
                List<String> added = new ArrayList<>(com.igrobar.ibeconomy.config.ConfigUpgrade.addToList(configFile, "income-tax", "types",
                        List.of("JOB", "CHEST_SELL")));
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "treasury", null,
                            java.util.Set.of(), java.util.Set.of("collect.orders", "collect.commands", "collect.sell-chests")));
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "auction", null,
                            java.util.Set.of("tax", "limits", "price-limits"), java.util.Set.of("price-history")));
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    added.addAll(com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "menu", null,
                            java.util.Set.of(), java.util.Set.of("buttons.orders", "buttons.market", "buttons.findshop", "buttons.sellchest",
                                    "buttons.vote", "admin.buttons.editor")));
                }
                if (!added.isEmpty()) {
                    this.getLogger().info("config.yml was updated for 1.5.0: " + String.join(", ", added));
                }
            }
            if (version < 27) {
                // 1.5.0: серверные таблички в /findshop / server signs in /findshop
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "player-shops", null,
                            java.util.Set.of(), java.util.Set.of("server-signs"));
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "sell-chests", null,
                            java.util.Set.of("daily-limit", "chest.max-per-player"), java.util.Set.of("wand.claims"));
                }
                // 1.5.0: у каждой кнопки меню своя иконка. Меняется только прежняя стандартная иконка, выбранная вами остаётся.
                // 1.5.0: every menu button has its own icon. Only the old stock icon changes, one you picked stays.
                org.bukkit.configuration.file.YamlConfiguration current = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile);
                for (String[] icon : new String[][] {{"menu.buttons.orders", "WRITABLE_BOOK", "LECTERN"}, {"menu.buttons.market", "GOLD_INGOT", "DIAMOND"},
                        {"menu.buttons.vote", "EMERALD", "BELL"}, {"menu.buttons.sellchest", "CHEST", "BARREL"},
                        {"menu.buttons.mapmoney", "COMPASS", "MAP"}, {"menu.buttons.mapmoney", "FILLED_MAP", "MAP"}, {"menu.buttons.deposits", "EXPERIENCE_BOTTLE", "CLOCK"},
                        {"menu.admin.buttons.editor", "WRITABLE_BOOK", "CRAFTING_TABLE"}}) {
                    if (icon[1].equalsIgnoreCase(current.getString(icon[0] + ".icon"))) {
                        try {
                            com.igrobar.ibeconomy.config.ConfigEdit.set(configFile, icon[2], (icon[0] + ".icon").split("\\."));
                        } catch (java.io.IOException exception) {
                            this.getLogger().fine(exception.getMessage()); // раздел в одну строку — оставить / an inline section — leave it
                        }
                    }
                }
            }
            File caseFile = this.file("cases-templates.yml");
            if (version < 30 && caseFile.isFile()) {
                // 1.5.0, один раз: строка maps в каждом кейсе — свои призы карт. Призы, цены и комментарии не меняются.
                // 1.5.0, once: a maps line in every case — a map's own prizes. Prizes, prices and comments stay.
                String stockCases;
                try (java.io.InputStream in = this.getResource("cases-templates.yml")) {
                    stockCases = in == null ? null : new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                }
                String old = java.nio.file.Files.readString(caseFile.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                String fresh = com.igrobar.ibeconomy.config.ConfigUpgrade.addCaseMaps(old, stockCases);
                if (!fresh.equals(old)) {
                    java.nio.file.Files.writeString(this.file("cases-templates.yml.before-1.5.0").toPath(), old,
                            java.nio.charset.StandardCharsets.UTF_8);
                    java.nio.file.Files.writeString(caseFile.toPath(), fresh, java.nio.charset.StandardCharsets.UTF_8);
                    this.getLogger().info("cases-templates.yml: every case got a maps line (own prizes for a map), old file: cases-templates.yml.before-1.5.0");
                }
            }
            if (version < 29) {
                // 1.5.0: обмен только на одной карте / trading on one map only
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "trade", null,
                            java.util.Set.of(), java.util.Set.of("same-map"));
                }
            }
            if (version < 28) {
                // 1.5.0, один раз: кнопки /ibmenu (menu.buttons) и админ-меню (menu.admin.buttons) — снова стандартные: новые функции и
                // своя иконка у каждой. Старый файл сохраняется как config.yml.before-1.5.0.
                // 1.5.0, once: the /ibmenu buttons (menu.buttons) and the admin menu buttons (menu.admin.buttons) are reset to the
                // defaults: new features and an icon of its own for each. The old file is kept as config.yml.before-1.5.0.
                String stock;
                try (java.io.InputStream again = this.getResource("config.yml")) {
                    stock = again == null ? "" : new String(again.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                }
                String text = java.nio.file.Files.readString(configFile.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                String fresh = resetButtons(text, stock);
                if (!fresh.equals(text)) {
                    java.nio.file.Files.copy(configFile.toPath(), this.file("config.yml.before-1.5.0").toPath(),
                            java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    java.nio.file.Files.writeString(configFile.toPath(), fresh, java.nio.charset.StandardCharsets.UTF_8);
                    this.getLogger().info("The buttons of /ibmenu and the admin menu were reset to the 1.5.0 defaults, old file: config.yml.before-1.5.0");
                }
            }
            if (version < 31) {
                // 1.5.1: живой аукцион, подарки, управление с сайта, защита вайпа, новые кнопки /ibmenu. Значения админа не меняются.
                // 1.5.1: the live auction, gifts, managing from the site, wipe safety, new /ibmenu buttons. Admin values are untouched.
                for (String[] add : new String[][] {{"auction", "live"}, {"donation-shop", "gifts"}, {"web-panel", "manage"}, {"seasons", "clear-frozen"},
                        {"menu", "buttons.achievements", "buttons.collections", "buttons.contracts", "buttons.liveauction", "buttons.mystats"}}) {
                    try (java.io.InputStream defaults = this.getResource("config.yml")) {
                        List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, add[0], null, java.util.Set.of(),
                                java.util.Set.copyOf(List.of(add).subList(1, add.length)));
                        if (!added.isEmpty()) {
                            this.getLogger().info("config.yml updated: " + String.join(", ", added));
                        }
                    }
                }
            }
            if (version < 32) {
                // 1.5.2: награды за убийства и онлайн, надписи торговцев, кнопка маркета. На работающем сервере награды сначала выключены:
                // плагин не начинает сам раздавать донатную валюту — включите top-rewards.activity.enabled (или /ibe editor).
                // 1.5.2: kills and playtime rewards, trader labels, the market button. On a running server the rewards start switched off:
                // the plugin never starts giving away donation currency by itself — turn on top-rewards.activity.enabled (or /ibe editor).
                for (String[] add : new String[][] {{"top-rewards", "activity"}, {"auction", "group-items"}, {"traders", "hologram"}, {"menu", "buttons.dmarket"}}) {
                    try (java.io.InputStream defaults = this.getResource("config.yml")) {
                        List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, add[0], null, java.util.Set.of(),
                                java.util.Set.of(add[1]));
                        if (!added.isEmpty()) {
                            this.getLogger().info("config.yml updated: " + String.join(", ", added));
                            if (add[1].equals("activity")) {
                                com.igrobar.ibeconomy.config.ConfigEdit.set(configFile, "false", "top-rewards", "activity", "enabled");
                            }
                        }
                    }
                }
                // прежнее стандартное [dollars, rubies]: рубины теперь на донатном маркете / the old default: rubies have their own market now
                if (List.of("dollars", "rubies").equals(org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getStringList("auction.currencies"))) {
                    com.igrobar.ibeconomy.config.ConfigEdit.set(configFile, "[dollars]", "auction", "currencies");
                }
            }
            if (version < 33) {
                // 1.5.2: кнопка кланов в /ibmenu (сам раздел clan-system дописывается как недостающий) / the clans button in /ibmenu
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "menu", null, java.util.Set.of(), java.util.Set.of("buttons.clan"));
                }
            }
            if (version < 34) {
                // 1.5.2: у каждого вида привата свои source и currency / every private type has its own source and currency
                int types = com.igrobar.ibeconomy.config.ConfigUpgrade.typeSources(configFile, "private-blocks", "maps", List.of(
                        "# source: item — только купленный блок, any — и скрафченный; currency: rubies — цена в рубинах; пусто — как у карты",
                        "# source: item — only a bought block, any — crafted too; currency: rubies — the price in rubies; empty — as the map"));
                if (types > 0) {
                    this.getLogger().info("config.yml: source and currency were added to " + types + " private block types.");
                }
            }
            if (version < 36) {
                // 1.5.2: незерит — за донат-валюту, остальные блоки приватов крафтятся / netherite for the donation currency, the rest is crafted
                String donation = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getString("donation-shop.currency", "rubies");
                boolean known = donation != null && donation.matches("[A-Za-z0-9_-]+") && (new java.io.File(this.getDataFolder(), "currencies/" + donation + ".yml").isFile()
                        || donation.equals("rubies") && !new java.io.File(this.getDataFolder(), "currencies").isDirectory());
                int types = com.igrobar.ibeconomy.config.ConfigUpgrade.privateStandard(configFile, known ? donation : null);
                if (types > 0) {
                    this.getLogger().info("config.yml: private blocks have the new standard now (netherite 71x71 for " + (known ? donation : "money, as before")
                            + ", iron, gold, diamond and emerald are free: crafted, not sold): " + types + " changes.");
                }
            }
            if (version < 37) {
                // 1.5.2: хозяин привата может убрать надпись над своим блоком / a private's owner may remove the label above the block
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "private-blocks", "maps",
                            java.util.Set.of("types", "flags", "effects.list"), java.util.Set.of("hologram.owner-toggle"));
                }
            }
            if (version < 38) {
                // 1.5.2: кнопка «Блоки приватов» в /ibmenu / the "Private blocks" button in /ibmenu
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "menu", null, java.util.Set.of(), java.util.Set.of("buttons.privat-shop"));
                }
            }
            if (version < 39) {
                // 1.5.3: база, задания, усилители, зарплаты, союзы, войны и точки кланов / clan base, tasks, boosters, salaries, alliances, wars, points
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "clan-system", null, java.util.Set.of(),
                            java.util.Set.of("ally-command", "base", "tasks", "boosters", "salaries", "alliances", "wars", "points"));
                }
            }
            if (version < 41) {
                // 1.5.4: кнопка магазина в /ibmenu / the shop button in /ibmenu
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "menu", null, java.util.Set.of(), java.util.Set.of("buttons.store"));
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "join-kits", null, java.util.Set.of(), java.util.Set.of("window"));
                }
                // новые работы и защита стройки / new jobs and the building protection
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "jobs", null, java.util.Set.of(),
                            java.util.Set.of("anti-abuse.no-rebuild", "list.builder", "list.terraformer", "list.weaponsmith", "list.enchanter"));
                }
            }
            if (version < 43 && caseFile.isFile()) {
                // 1.5.4: в стандартные кейсы добавились киты и новые привилегии — у всех, прежний файл остаётся копией
                // 1.5.4: the stock cases got kits and the new privileges — for everyone, the old file is kept
                String stockCases;
                try (java.io.InputStream in = this.getResource("cases-templates.yml")) {
                    stockCases = in == null ? "" : new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                }
                String old = java.nio.file.Files.readString(caseFile.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                String fresh = com.igrobar.ibeconomy.config.ConfigUpgrade.casePrizes(old, stockCases);
                if (!fresh.equals(old)) {
                    java.nio.file.Files.writeString(this.file("cases-templates.yml.before-1.5.4").toPath(), old, java.nio.charset.StandardCharsets.UTF_8);
                    java.nio.file.Files.writeString(caseFile.toPath(), fresh, java.nio.charset.StandardCharsets.UTF_8);
                    this.getLogger().info("cases-templates.yml: kits and new privileges were added to the stock cases, old file: cases-templates.yml.before-1.5.4");
                }
            }
            if (version < 43) {
                // 1.5.4: торговцы в меню открыты всем — право снимается у каждого сервера; нужно снова — впишите его в config.yml
                // 1.5.4: traders in menus are open to everyone — the permission goes on every server; want it back — write it in config.yml
                String remote = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getString("traders.remote-permission", "");
                if (remote != null && !remote.isBlank()) {
                    com.igrobar.ibeconomy.config.ConfigEdit.set(configFile, "\"\"", "traders", "remote-permission");
                }
                // магазин из ранних сборок 1.5.4: железо и алмаз на Анархии были в рубинах / the shop of early 1.5.4 builds: iron and diamond on Anarchy cost rubies
                File serverShop = this.file("server-shops.yml");
                if (serverShop.isFile()) {
                    java.nio.file.Files.copy(serverShop.toPath(), this.file("server-shops.yml.before-1.5.4").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    java.nio.file.Files.delete(serverShop.toPath());
                }
                for (String name : java.util.List.of("traders-templates.yml", "traders.yml")) {
                    File traders = this.file(name);
                    if (traders.isFile()) {
                        String old = java.nio.file.Files.readString(traders.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                        String fresh = com.igrobar.ibeconomy.config.ConfigUpgrade.buyerWindow(old);
                        if (!fresh.equals(old)) {
                            java.nio.file.Files.writeString(traders.toPath(), fresh, java.nio.charset.StandardCharsets.UTF_8);
                        }
                    }
                }
                // 1.5.4: предметы в руке хаба, Анархии и Выживания открывают новые меню / the hand items of the hub, Anarchy and Survival open the new menus
                int items = com.igrobar.ibeconomy.config.ConfigUpgrade.menuItems(configFile);
                if (items > 0) {
                    this.getLogger().info("config.yml: menu-items: the hub, Anarchy and Survival items open the new menus now (" + items + " changes).");
                }
            }
            if (version < 47) {
                // 1.5.5: меню — сундуки по умолчанию; было auto — станет chest, dialog не трогается / menus are chests by default: auto becomes chest, dialog stays
                if ("auto".equalsIgnoreCase(org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getString("menu.style"))) {
                    com.igrobar.ibeconomy.config.ConfigEdit.set(configFile, "chest", "menu", "style");
                    this.getLogger().info("config.yml: menus open as normal chests now (menu.style: chest). Want the dialog windows back — menu.style: auto.");
                }
                // предмет в 9-й ячейке и /ibm на картах без своего меню открывают меню хаба / slot 9 and /ibm on maps without a menu open the hub menu
                String home = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getString("menu.home-menu", "").trim();
                if (home.isBlank() || home.equalsIgnoreCase("main")) {
                    com.igrobar.ibeconomy.config.ConfigEdit.set(configFile, "hub", "menu", "home-menu");
                }
                if (com.igrobar.ibeconomy.config.ConfigUpgrade.hubItem(configFile)) {
                    this.getLogger().info("config.yml: menu-items: the common item in slot 9 opens the hub menu now.");
                }
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "menu", "one-world-preview", "  hub-world:");
                }
            }
            if (version < 48) {
                // 1.5.6: шахты внутри привата / mines inside a claim
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "mines", "open-in-regions", null);
                }
                // 1.5.6: «Продаётся» на гранях дома / "For sale" on the faces of a house
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "realty", "label", null);
                }
                // 1.5.5: предмет меню — часы, его можно двигать и убрать клавишей Q / the menu item is a clock, it can be moved and hidden with Q
                for (String key : java.util.List.of("movable", "hide-on-drop")) {
                    try (java.io.InputStream defaults = this.getResource("config.yml")) {
                        com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "menu-items", key, "  left-click:");
                    }
                }
                if (com.igrobar.ibeconomy.config.ConfigUpgrade.clockItems(configFile)) {
                    this.getLogger().info("config.yml: menu-items: the menu item is a clock now, players can move it and hide it with Q.");
                }
            }
            if (version < 53) {
                // 1.6.0: копия файлов в самой базе MySQL / a copy of the files in the MySQL database itself
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "backups", "files-in-mysql", null);
                }
            }
            if (version < 52) {
                // 1.6.0, один раз: в меню экономики /ibmenu — кнопки боя, событий и всего, чего там не хватало; свои кнопки не трогаются, убрали — не вернутся
                // 1.6.0, once: the economy menu /ibmenu gets the buttons of fights, events and everything that was missing; own buttons stay, removed ones don't come back
                org.bukkit.configuration.ConfigurationSection mine = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getConfigurationSection("menu.buttons");
                java.util.Set<String> wanted = new java.util.LinkedHashSet<>();
                for (String key : java.util.List.of("battleitems", "arena", "duel", "mapevents", "courier", "kits", "ranks", "stickers", "buyer", "storage", "smith", "drinks", "trade", "privats", "moveitems", "helper", "loan", "lend", "promo", "coins", "banknote", "payrequest")) {
                    if (mine != null && mine.getKeys(false).stream().noneMatch(own -> own.equalsIgnoreCase(key) || key.equalsIgnoreCase(mine.getString(own + ".action", "")))) {
                        wanted.add("buttons." + key);
                    }
                }
                if (!wanted.isEmpty()) {
                    try (java.io.InputStream defaults = this.getResource("config.yml")) {
                        List<String> added = com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(defaults, configFile, "menu", null, java.util.Set.of(), wanted);
                        if (!added.isEmpty()) {
                            this.getLogger().info("config.yml updated: menu: " + String.join(", ", added));
                        }
                    }
                }
            }
            if (version < 51) {
                // 1.6.0: окно событий карты и полные копии; ваши значения не трогаются / the window of map events and full copies; your values are left alone
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.appendMissing(defaults, configFile, java.util.List.of("map-events"));
                }
                for (String key : java.util.List.of("full", "full-keep", "history-days")) {
                    try (java.io.InputStream defaults = this.getResource("config.yml")) {
                        com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "backups", key, null);
                    }
                }
            }
            if (version < 50) {
                // 1.5.8: своя команда почты /ibmail: /mail часто занимают CMI и EssentialsX / our own mail command /ibmail: /mail is often taken by CMI and EssentialsX
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    if (com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "auction", "mail-own-command", "  disabled-maps:")) {
                        this.getLogger().info("config.yml was updated for 1.5.8: auction.mail-own-command: ibmail — /ibmail always opens our mail.");
                    }
                }
            }
            if (version < 49) {
                // 1.5.6: предмет, убранный клавишей Q, возвращается при каждом входе на карту / an item hidden with Q comes back on every entry to a map
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingBlock(defaults, configFile, "menu-items", "hidden-until", "  left-click:");
                }
            }
            if (version < 46) {
                // 1.5.4: склад, жители, кузнец, напитки и объявления не работают в хабе / the storage, villagers, smith, drinks and announcements are off in the hub
                for (String name : java.util.List.of("storage.yml", "quest-npcs.yml", "smith.yml", "drinks.yml", "announce.yml")) {
                    File file = this.file(name);
                    if (file.isFile()) {
                        try (java.io.InputStream defaults = this.getResource(name)) {
                            if (!com.igrobar.ibeconomy.config.ConfigUpgrade.appendMissing(defaults, file, java.util.List.of("disabled-maps")).isEmpty()) {
                                this.getLogger().info(name + ": disabled-maps was added, the hub is closed for it.");
                            }
                        }
                    }
                }
            }
            if (version < 45) {
                // 1.5.4: обычная элитра на Выживании — только в «Снаряжении» и за монеты; изменённые вами строки не трогаются
                // 1.5.4: the plain elytra on Survival is only in Gear and costs coins; the lines you changed are left alone
                File serverShop = this.file("server-shops.yml");
                if (serverShop.isFile()) {
                    String old = java.nio.file.Files.readString(serverShop.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                    String fresh = com.igrobar.ibeconomy.config.ConfigUpgrade.survivalElytra(old);
                    if (!fresh.equals(old)) {
                        java.nio.file.Files.writeString(serverShop.toPath(), fresh, java.nio.charset.StandardCharsets.UTF_8);
                        this.getLogger().info("server-shops.yml: the plain elytra on Survival is only in Gear now and costs coins.");
                    }
                }
            }
            if (version < 44) {
                // 1.5.4: донатный маркет на Выживании выключается, если список карт прежний стандартный [hub]; свой список не трогается
                // 1.5.4: the donation market goes off on Survival when the map list is the old stock [hub]; your own list stays
                java.util.List<String> closed = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile).getStringList("donation-market.disabled-maps");
                if (closed.size() == 1 && closed.get(0).equalsIgnoreCase("hub")) {
                    com.igrobar.ibeconomy.config.ConfigEdit.set(configFile, "[hub, survival]", "donation-market", "disabled-maps");
                    this.getLogger().info("config.yml: the donation market is off on Survival now (donation-market.disabled-maps: [hub, survival]). Remove survival to turn it back on.");
                }
            }
            if (version < CONFIG_VERSION) {
                try (java.io.InputStream defaults = this.getResource("config.yml")) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.setVersion(defaults, configFile, CONFIG_VERSION);
                }
            }
            if (privatePrices != null) {
                com.igrobar.ibeconomy.config.ConfigUpgrade.unsoldPrivates(configFile, privatePrices);
            }
        } catch (java.io.IOException exception) {
            this.getLogger().warning("Could not update config.yml: " + exception.getMessage());
        }
        try {
            if (configFile.isFile() && started != null) {
                List<String> split = com.igrobar.ibeconomy.config.ConfigFiles.save(this.configFile(),
                        java.nio.file.Files.readString(configFile.toPath(), java.nio.charset.StandardCharsets.UTF_8));
                if (!split.isEmpty()) {
                    this.getLogger().info("The big sections of config.yml are in their own files now, your values are kept (what is where: FILES.txt, a copy of the old one: backups/config): " + String.join(", ", split));
                }
            }
        } catch (java.io.IOException exception) {
            this.getLogger().warning("config.yml stays one file, everything works as before: " + exception.getMessage());
        }
        configFile.delete();
        this.reloadConfig();
        this.settings.load(this.getConfig());
        Money.configure(this.settings.thousandsSeparator, this.settings.decimalSeparator);
        this.lang.load(this, this.settings.language, this.settings.perPlayerLanguage);
        com.igrobar.ibeconomy.extra.Hints.reset();
        this.groups.load(this.getConfig().getConfigurationSection("world-groups"));
        this.groupNames.clear();
        ConfigurationSection names = this.getConfig().getConfigurationSection("group-names");
        if (names != null) {
            this.groupNamesByLanguage.clear();
            for (String key : names.getKeys(false)) {
                ConfigurationSection perLanguage = names.getConfigurationSection(key);
                if (perLanguage == null) {
                    this.groupNames.put(key.toLowerCase(Locale.ROOT), names.getString(key));
                    continue;
                }
                // group-names: { survival: { en: Survival, ru: Выживание } }
                Map<String, String> translations = new HashMap<>();
                for (String language : perLanguage.getKeys(false)) {
                    translations.put(Lang.normalize(language), perLanguage.getString(language));
                }
                this.groupNamesByLanguage.put(key.toLowerCase(Locale.ROOT), translations);
                String fallback = translations.getOrDefault(Lang.normalize(this.settings.language), translations.getOrDefault("en", translations.values().iterator().next()));
                this.groupNames.put(key.toLowerCase(Locale.ROOT), fallback);
            }
        }
        File folder = new File(this.getDataFolder(), "currencies");
        if (!folder.isDirectory() || folder.list() == null || folder.list().length == 0) {
            for (String file : CurrencyManager.DEFAULT_FILES) {
                this.saveResource("currencies/" + file, false);
            }
        }
        this.currencies.load(folder, this.getLogger());
        if (this.extras != null) {
            this.extras.load(this.getConfig());
        }
    }

    /**
     * Скрыт ли игрок в топе — всегда по праву ibeconomy.top.exempt: выдали — скрыт, забрали — снова виден.
     * Whether a player is hidden from the top always follows ibeconomy.top.exempt: granted hides, removed shows again.
     */
    public PlaytimeRewards rewards() {
        return this.rewards;
    }

    /** Сколько минут игрок наиграл на сервере (статистика Minecraft). / Minutes played on this server (Minecraft statistic). */
    public int minutesPlayed(Player player) {
        try {
            return player.getStatistic(org.bukkit.Statistic.PLAY_ONE_MINUTE) / 1200;
        } catch (Throwable ignored) {
            return Integer.MAX_VALUE;
        }
    }

    /**
     * Может ли игрок отдавать деньги (/pay, чеки, взнос на общий счёт): защита от твинков по pay.min-playtime-minutes.
     * Whether the player may give money away (/pay, banknotes, shared account deposits): alt protection by pay.min-playtime-minutes.
     */
    public boolean canSendMoney(Player player) {
        if (this.extras != null && this.extras.loans().blocksTransfers(player.getUniqueId())) {
            this.lang.send(player, "loan-blocked");
            return false;
        }
        if (this.extras != null && this.extras.playerLoans().blocksTransfers(player.getUniqueId())) {
            this.lang.send(player, "lend-overdue-blocked");
            return false;
        }
        int need = this.settings.payMinPlaytimeMinutes;
        if (need <= 0 || player.hasPermission("ibeconomy.bypass.playtime")) {
            return true;
        }
        int played = this.minutesPlayed(player);
        if (played >= need) {
            return true;
        }
        this.lang.send(player, "pay-min-playtime", "%minutes%", String.valueOf(need), "%played%", String.valueOf(played));
        return false;
    }

    public void syncTopExempt(Player player) {
        // Скрытие командой /ibe hide остаётся как есть. / A hide made with /ibe hide stays as it is.
        this.service.accounts().setHiddenByPermission(player.getUniqueId(), player.hasPermission("ibeconomy.top.exempt"));
    }

    private void openStorage() throws Exception {
        Database database;
        if (this.settings.storageType.equals("mysql") || this.settings.storageType.equals("mariadb")) {
            database = Database.mysql(this.settings.mysqlHost, this.settings.mysqlPort, this.settings.mysqlDatabase,
                    this.settings.mysqlUser, this.settings.mysqlPassword, this.settings.mysqlParams, this.settings.mysqlPool);
        } else {
            this.getDataFolder().mkdirs();
            database = Database.sqlite(new File(this.getDataFolder(), "data.db"));
        }
        this.storage = new Storage(database, this.settings.tablePrefix);
        this.storage.init();
    }

    private void chooseProvider() {
        this.accounts.setExternal(null, null);
        if (this.settings.ownsMoney()) {
            return;
        }
        if (!vaultPresent()) {
            this.getLogger().warning("economy-provider is '" + this.settings.provider + "' but Vault/VaultUnlocked is not installed: using IB Economy.");
            return;
        }
        com.igrobar.ibeconomy.hook.VaultHook finder = this.vaultHook instanceof com.igrobar.ibeconomy.hook.VaultHook existing
                ? existing : new com.igrobar.ibeconomy.hook.VaultHook(this, () -> this.service);
        ExternalBackend backend = finder.findExternal(this.settings.provider);
        if (backend == null) {
            if (!"auto".equalsIgnoreCase(this.settings.provider)) {
                this.getLogger().warning(this.lang.server("log-provider-missing", "%provider%", this.settings.provider));
            }
            return;
        }
        this.accounts.setExternal(backend, this.currencies.primary());
        if (this.vaultHook instanceof com.igrobar.ibeconomy.hook.VaultHook hook) {
            hook.setEnabled(false);
            hook.unregister();
        }
        this.getLogger().info(this.lang.server("log-provider-external", "%provider%", backend.pluginName(),
                "%currency%", this.currencies.primary().id()));
    }

    private void registerCommands() {
        boolean external = this.accounts.external() != null;
        boolean override = this.settings.overrideCommands && !external;
        Map<String, Settings.CommandSettings> commandSettings = this.settings.commands;
        boolean balanceCommands = !external || !this.settings.disableCommandsInExternalMode;
        Settings.CommandSettings balance = commandSettings.get("balance");
        if (balance.enabled() && balanceCommands) {
            this.commands.register(new BalanceCommand(this, balance.name(), balance.aliases(), null), override);
        }
        Settings.CommandSettings pay = commandSettings.get("pay");
        if (pay.enabled() && balanceCommands) {
            this.commands.register(new PayCommand(this, pay.name(), pay.aliases(), null), override);
        }
        Settings.CommandSettings baltop = commandSettings.get("baltop");
        if (baltop.enabled() && balanceCommands) {
            this.commands.register(new BaltopCommand(this, baltop.name(), baltop.aliases(), null), override);
        }
        Settings.CommandSettings paytoggle = commandSettings.get("paytoggle");
        if (paytoggle.enabled() && balanceCommands) {
            this.commands.register(new PayToggleCommand(this, paytoggle.name(), paytoggle.aliases()), override);
        }
        Settings.CommandSettings eco = commandSettings.get("eco");
        if (eco.enabled() && balanceCommands) {
            this.commands.register(new EcoCommand(this, eco.name(), eco.aliases(), null), override);
        }
        // Этап 2: функции, которые работают только когда деньги хранит IB Economy.
        // Stage 2: features that only work when IB Economy holds the money.
        if (balanceCommands) {
            Settings.CommandSettings withdraw = commandSettings.get("withdraw");
            if (this.settings.banknotesEnabled && withdraw.enabled()) {
                this.commands.register(this.banknotes.command(withdraw.name(), withdraw.aliases()), override);
            }
            Settings.CommandSettings bankCommand = commandSettings.get("bank");
            if (this.settings.bankEnabled && bankCommand.enabled()) {
                this.commands.register(this.bank.command(bankCommand.name(), bankCommand.aliases()), override);
            }
            Settings.CommandSettings exchange = commandSettings.get("exchange");
            if (this.settings.exchangeEnabled && exchange.enabled() && !this.settings.exchangeRates.isEmpty()) {
                this.commands.register(new com.igrobar.ibeconomy.feature.Exchange(this).command(exchange.name(), exchange.aliases()), override);
            }
            Settings.CommandSettings request = commandSettings.get("payrequest");
            if (this.settings.payRequests && request.enabled()) {
                this.commands.register(new com.igrobar.ibeconomy.feature.PayRequests(this).command(request.name(), request.aliases()), override);
            }
            Settings.CommandSettings account = commandSettings.get("account");
            if (this.settings.sharedEnabled && account.enabled()) {
                this.commands.register(new com.igrobar.ibeconomy.feature.SharedAccounts(this).command(account.name(), account.aliases()), override);
            }
            Settings.CommandSettings history = commandSettings.get("history");
            if (history.enabled()) {
                this.commands.register(com.igrobar.ibeconomy.feature.HistoryMenu.command(this, history.name(), history.aliases()), override);
            }
            // Версия 1.1: каждая функция включается в config.yml отдельно. / 1.1: each feature is switched on in config.yml.
            this.extras.registerCommands(this.commands, override);
        }
        Settings.CommandSettings main = commandSettings.get("main");
        this.commands.register(new MainCommand(this, main.name(), main.aliases()), true);
        for (Currency currency : this.currencies.all()) {
            if (currency.command() != null) {
                this.commands.register(new CurrencyCommand(this, currency), true);
            }
        }
    }

    private void startTimers() {
        long autosave = this.settings.autosaveSeconds * 20L;
        this.timers.add(this.tasks.asyncTimer(this.accounts::flush, autosave, autosave));
        this.timers.add(this.tasks.asyncTimer(this.accounts::evictIdle, 1200L, 1200L));
        long topPeriod = this.settings.topRefreshSeconds * 20L;
        this.timers.add(this.tasks.asyncTimer(this.top::refreshAll, 100L, topPeriod));
        this.timers.add(this.tasks.globalTimer(this.rewards::tick, 1200L, 1200L));
        if (this.settings.historyDays > 0) {
            this.timers.add(this.tasks.asyncTimer(() -> {
                try {
                    this.storage.purgeTransactions(System.currentTimeMillis() - this.settings.historyDays * 86_400_000L);
                } catch (Exception exception) {
                    this.getLogger().log(Level.FINE, "History cleanup failed", exception);
                }
            }, 6000L, 72_000L));
        }
        if (this.settings.bankEnabled && this.settings.ownsMoney()) {
            long interest = this.settings.bankInterestMinutes * 1200L;
            this.timers.add(this.tasks.asyncTimer(this.bank::payInterest, interest, interest));
        }
        this.timers.add(this.tasks.asyncTimer(() -> {
            // право ibeconomy.top.exempt могли поменять в LuckPerms — обновляем без перезахода
            // ibeconomy.top.exempt may have changed in LuckPerms — apply it without a rejoin
            for (Player online : Bukkit.getOnlinePlayers()) {
                this.syncTopExempt(online);
            }
            this.extras.minute();
        }, 1200L, 1200L));
        // 1.6.0: свежая копия файлов в самой базе MySQL / a fresh copy of the files in the MySQL database itself
        this.timers.add(this.tasks.asyncTimer(this::syncFiles, 1200L, 12_000L));
        if (this.settings.backupHours > 0) {
            // 1.6.0: по времени последней копии, а не от запуска: сервер с ежедневным перезапуском раньше не дожидался 24 часов
            // 1.6.0: by the time of the last copy, not from the start: a server restarted daily never lived up to 24 hours
            long wait = this.settings.backupHours * 3_600_000L;
            this.timers.add(this.tasks.asyncTimer(() -> {
                if (System.currentTimeMillis() - this.backups.lastAt() < wait - 60_000L) {
                    return;
                }
                try {
                    this.backups.export();
                    if (this.backups.fullOn()) {
                        this.backups.full();
                    }
                } catch (Exception exception) {
                    this.getLogger().warning("Backup failed: " + exception.getMessage());
                }
            }, 6000L, 12_000L));
        }
    }

    private void syncFiles() {
        try {
            if (this.mysqlFiles != null && this.mysqlFiles.on()) {
                this.mysqlFiles.sync();
            }
        } catch (Exception exception) {
            this.getLogger().warning("Files were not copied to MySQL: " + exception.getMessage());
        }
    }

    /** /ibeconomy reload: файлы, языки, валюты, команды. База и провайдер не меняются. */
    public void reload() {
        this.accounts.flush();
        this.loadFiles();
        this.accounts.setLogTransactions(this.settings.logTransactions);
        this.accounts.setOfflineCacheMinutes(this.settings.offlineCacheMinutes);
        this.top.setSize(this.settings.topSize);
        this.top.setBackground(this.tasks::async);
        this.top.clear();
        if (this.accounts.external() != null) {
            this.accounts.setExternal(this.accounts.external(), this.currencies.primary());
        }
        for (Tasks.Handle timer : this.timers) {
            timer.cancel();
        }
        this.timers.clear();
        this.startTimers();
        this.commands.unregisterAll();
        this.registerCommands();
        this.commands.syncPlayers();
        this.startWeb();
        this.extras.startLate();
    }

    private void warnAboutOtherEconomies() {
        if (!this.settings.ownsMoney()) {
            return;
        }
        for (String name : List.of("CMI", "Essentials", "EasyEco", "XConomy", "CoinsEngine", "TheNewEconomy", "UltraEconomy")) {
            if (Bukkit.getPluginManager().getPlugin(name) != null) {
                this.getLogger().warning(this.lang.server("log-other-economy", "%plugin%", name));
            }
        }
    }

    // ------------------------------------------------------------------ helpers for commands

    public Settings settings() { return this.settings; }
    public Lang lang() { return this.lang; }
    public Tasks tasks() { return this.tasks; }
    public EcoService service() { return this.service; }
    public TopManager top() { return this.top; }

    public String groupDisplayName(String group) {
        if (group == null) {
            return "-";
        }
        if (WorldGroups.SERVER.equals(group)) {
            return this.lang.server("holo-server");
        }
        return this.groupNames.getOrDefault(group.toLowerCase(Locale.ROOT), group);
    }

    /** Название карты на этом языке. / Map name in this language. */
    public String groupDisplayNameIn(String group, String language) {
        Map<String, String> translations = group == null ? null : this.groupNamesByLanguage.get(group.toLowerCase(Locale.ROOT));
        String name = translations == null || language == null ? null : translations.get(language);
        return name == null ? this.groupDisplayName(group) : name;
    }

    /** Название карты на языке того, кто смотрит. / Map name in the viewer's language. */
    /**
     * Нельзя заработать эту валюту на этой карте (no-income-maps, например хаб): продажа, торговцы, мобы и руда,
     * обмен, кредит, чеки, промокоды. Только валюты с балансом по картам — общая (рубины) не ограничивается.
     * This currency can't be earned on this map (no-income-maps, e.g. the hub): selling, traders, mobs and ore,
     * exchange, loans, banknotes, promo codes. Only per-map currencies — a global one (rubies) is never limited.
     */
    public boolean noIncome(Currency currency, String group) {
        if (currency == null || !currency.perWorldGroup() || group == null) {
            return false;
        }
        for (String entry : this.getConfig().getStringList("no-income-maps")) {
            if (entry == null || entry.isBlank()) {
                continue;
            }
            String resolved = this.service().groups().resolve(entry.trim());
            if (group.equalsIgnoreCase(resolved == null ? entry.trim() : resolved)) {
                return true;
            }
        }
        return false;
    }

    /** Сообщить, что тут не заработать, и вернуть true. / Tell the player no income here and return true. */
    public boolean noIncome(CommandSender sender, Currency currency, String group) {
        if (!this.noIncome(currency, group)) {
            return false;
        }
        this.lang().send(sender, "income-map-off", "%map%", this.groupDisplayName(group, sender));
        return true;
    }

    public String groupDisplayName(String group, CommandSender viewer) {
        if (group == null) {
            return "-";
        }
        if (WorldGroups.SERVER.equals(group) && viewer != null) {
            return this.lang.get(viewer, "holo-server");
        }
        Map<String, String> translations = this.groupNamesByLanguage.get(group.toLowerCase(Locale.ROOT));
        if (translations != null && viewer != null) {
            String name = translations.get(this.lang.languageOf(viewer));
            if (name != null) {
                return name;
            }
        }
        return this.groupDisplayName(group);
    }

    public com.igrobar.ibeconomy.extra.Extras extras() { return this.extras; }
    public com.igrobar.ibeconomy.feature.Banknotes banknotes() { return this.banknotes; }
    public com.igrobar.ibeconomy.feature.Discord discord() { return this.discord; }
    public WorldGroups groups() { return this.groups; }

    /** Общие задачи (налоги, лотерея, вклады) — только на одном сервере сети. / Global jobs run on one network server only. */
    public boolean runsGlobalTasks() {
        if (!this.settings.networkEnabled) {
            return true;
        }
        if (this.network == null) {
            return false; // сеть не запустилась (причина в консоли): общие задачи не трогаем / the network failed to start: leave shared jobs alone
        }
        return this.settings.networkRunGlobalTasks && this.network.leader();
    }

    /** 1.5.2: имя мира для базы: в сети миры разных серверов могут называться одинаково. / A world's name for the database: worlds of different servers may share a name. */
    public String worldKey(String world) {
        return this.network == null ? world : this.network.serverName() + "/" + world;
    }

    /** Мир этого сервера из worldKey или null — мир другого сервера. / This server's world from a worldKey or null — another server's world. */
    public String localWorld(String key) {
        int slash = key.indexOf('/');
        if (slash < 0) {
            return key;
        }
        String world = key.substring(slash + 1);
        return this.network == null || key.substring(0, slash).equalsIgnoreCase(this.network.serverName()) ? world : null;
    }

    /** Общее время: в сети — часы базы. / Shared time: the database clock in a network. */
    public long now() {
        com.igrobar.ibeconomy.network.NetworkSync current = this.network;
        return current == null ? System.currentTimeMillis() : current.now();
    }

    public String platformName() {
        String server = Bukkit.getName();
        return Tasks.isFolia() ? server + " (Folia)" : server;
    }

    /** Записать действие администратора в admin-actions.log. */
    public void audit(String line) {
        this.getLogger().info(line);
        this.notify(Notice.ADMIN, "\uD83D\uDEE1 " + line);
        this.tasks.async(() -> {
            synchronized (this) {
                File file = new File(this.getDataFolder(), "admin-actions.log");
                try (PrintWriter writer = new PrintWriter(new FileWriter(file, StandardCharsets.UTF_8, true))) {
                    writer.println("[" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + "] " + line);
                } catch (IOException exception) {
                    this.getLogger().warning("Could not write admin-actions.log: " + exception.getMessage());
                }
            }
        });
    }

    /** Крупный перевод: на этапе 2 — уведомление в Discord. */
    public void notifyLargeTransfer(String from, String to, Currency currency, BigDecimal amount) {
        String text = "\uD83D\uDCB0 " + this.lang.server("discord-large-transfer", "%from%", from, "%to%", to, "%amount%", currency.format(amount));
        BigDecimal discordLimit = com.igrobar.ibeconomy.util.Money.parse(this.settings.discordLargeTransfer);
        if (this.discord != null && discordLimit != null && discordLimit.signum() > 0 && amount.compareTo(discordLimit) >= 0) {
            this.discord.send(text);
        }
    }

    /** Виды уведомлений для Discord. / Notice kinds for Discord. */
    public enum Notice { ADMIN, BOUNTY, LOTTERY, DONATION, TOP_REWARDS, CASES }

    /** Уведомление в Discord по его настройкам. / Notice to Discord by its settings. */
    public void notify(Notice kind, String text) {
        boolean discordWants = switch (kind) {
            case ADMIN -> this.settings.discordAdminActions;
            case BOUNTY -> this.getConfig().getBoolean("bounty.discord", true);
            case LOTTERY -> this.getConfig().getBoolean("lottery.discord", true);
            case DONATION -> this.getConfig().getBoolean("discord.donations", true);
            case TOP_REWARDS -> this.getConfig().getBoolean("top-rewards.discord", true);
            case CASES -> this.getConfig().getBoolean("cases.discord", true);
        };
        if (this.discord != null && discordWants) {
            this.discord.send(text);
        }
    }

    /** Сетевой режим; null — один сервер. / Network mode; null — single server. */
    public com.igrobar.ibeconomy.network.NetworkSync network() {
        return this.network;
    }

    private void startNetwork() {
        if (!this.settings.networkEnabled) {
            return;
        }
        if (!this.settings.storageType.equals("mysql") && !this.settings.storageType.equals("mariadb")) {
            // SQLite — файл на одном компьютере, другие серверы его не видят. / SQLite is a local file.
            this.getLogger().severe(this.lang.server("log-network-sqlite"));
            return;
        }
        com.igrobar.ibeconomy.network.NetworkSync sync = new com.igrobar.ibeconomy.network.NetworkSync(this);
        if (sync.start()) {
            this.network = sync;
            this.service.setElsewhere(uuid -> this.network == null ? null : this.network.mapOf(uuid));
        }
    }

    public com.igrobar.ibeconomy.feature.Guard guard() {
        return this.guard;
    }

    private void startWeb() {
        if (this.web != null) {
            this.web.stop();
            this.web = null;
        }
        if (this.settings.webEnabled) {
            this.web = new com.igrobar.ibeconomy.feature.WebPanel(this);
            this.web.start();
        }
    }

    public com.igrobar.ibeconomy.feature.Bank bank() {
        return this.bank;
    }

    public com.igrobar.ibeconomy.feature.MysqlFiles mysqlFiles() {
        return this.mysqlFiles;
    }

    public com.igrobar.ibeconomy.feature.Backups backups() {
        return this.backups;
    }

    /** Стартовый баланс валюты на карте; null — вернуть общий. Пишется в currencies/&lt;id&gt;.yml. */
    public void setStartingBalance(Currency currency, String group, BigDecimal value) {
        File file = new File(this.getDataFolder(), "currencies/" + currency.id() + ".yml");
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        yaml.set("starting-balance-per-group." + group, value == null ? null : value.toPlainString());
        try {
            yaml.save(file);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not save " + file.getName(), exception);
        }
        this.currencies.load(new File(this.getDataFolder(), "currencies"), this.getLogger());
        if (this.accounts.external() != null) {
            this.accounts.setExternal(this.accounts.external(), this.currencies.primary());
        }
    }

    /** Чужой провайдер Vault для импорта. / Another Vault provider for import. */
    public Object vaultProvider(String name) {
        if (!vaultPresent()) {
            return null;
        }
        return new com.igrobar.ibeconomy.hook.VaultHook(this, () -> this.service).findProvider(name);
    }

    public List<String> vaultProviderNames() {
        List<String> names = new ArrayList<>();
        if (vaultPresent()) {
            for (var registration : Bukkit.getServicesManager().getRegistrations(net.milkbowl.vault.economy.Economy.class)) {
                if (registration.getPlugin() != this) {
                    names.add(registration.getPlugin().getName());
                }
            }
        }
        return names;
    }

    /** Записать импортированные балансы (вызывать в фоне). / Apply imported balances (call in background). */
    public void applyImport(CommandSender sender, String source, Currency currency, List<Importer.Entry> entries, String group,
                            Map<String, List<String>> copyGroups) {
        if (copyGroups != null && !copyGroups.isEmpty()) {
            for (Map.Entry<String, List<String>> entry : copyGroups.entrySet()) {
                try {
                    com.igrobar.ibeconomy.config.ConfigEdit.set(this.configFile(), "[" + String.join(", ", entry.getValue().stream().map(com.igrobar.ibeconomy.config.ConfigEdit::quote).toList()) + "]", "world-groups", entry.getKey());
                } catch (java.io.IOException exception) {
                    this.getLogger().warning("config.yml: " + exception.getMessage());
                }
            }
            this.reloadConfig();
            this.groups.load(this.getConfig().getConfigurationSection("world-groups"));
        }
        int done = 0;
        for (Importer.Entry entry : entries) {
            String target = group != null ? group : entry.group() != null ? entry.group() : WorldGroups.DEFAULT_GROUP;
            if (entry.name() != null) {
                this.accounts.load(entry.uuid(), entry.name());
            }
            if (this.accounts.set(entry.uuid(), currency, target, entry.balance(), TxType.IMPORT, sender.getName(), "import " + source).success()) {
                done++;
            }
            if (done % 500 == 0) {
                this.accounts.flush();
            }
        }
        this.accounts.flush();
        this.accounts.evictIdle();
        this.lang.send(sender, "import-done", "%count%", String.valueOf(done), "%source%", source, "%currency%", currency.namePlural());
        this.audit(sender.getName() + " imported " + done + " balances from " + source + " into " + currency.id());
    }

    // ------------------------------------------------------------------ events

    /** Передаёт операции в события Bukkit. / Forwards operations to Bukkit events. */
    private final class BukkitEvents implements AccountManager.Events {
        @Override
        public boolean allow(UUID player, Currency currency, String group, TxType type, BigDecimal amount, String actor, String reason) {
            if (IBTransactionEvent.getHandlerList().getRegisteredListeners().length == 0) {
                return true;
            }
            IBTransactionEvent event = new IBTransactionEvent(!Bukkit.isPrimaryThread(), player, currency.id(), group, type.name(), amount, actor, reason);
            Bukkit.getPluginManager().callEvent(event);
            return !event.isCancelled();
        }

        @Override
        public void changed(UUID player, Currency currency, String group, TxType type, BigDecimal oldBalance, BigDecimal newBalance, String actor, String reason) {
            if (IBEconomy.this.guard != null) {
                IBEconomy.this.guard.changed(player, currency, type, oldBalance, newBalance, reason);
            }
            if (IBEconomy.this.extras != null) {
                IBEconomy.this.extras.notifications().changed(player, currency, type, oldBalance, newBalance);
                IBEconomy.this.extras.incomeTax().changed(player, currency, group, type, oldBalance, newBalance);
                IBEconomy.this.extras.clanSystem().earned(player, currency, group, type, oldBalance, newBalance);
                IBEconomy.this.extras.achievements().earned(player, currency, group, type, newBalance.subtract(oldBalance));
            }
            if (IBBalanceChangeEvent.getHandlerList().getRegisteredListeners().length == 0) {
                return;
            }
            Bukkit.getPluginManager().callEvent(new IBBalanceChangeEvent(!Bukkit.isPrimaryThread(), player, currency.id(), group, type.name(),
                    oldBalance, newBalance, actor, reason));
        }
    }

    @SuppressWarnings("unused")
    private static void unregisterListeners(JavaPlugin plugin) {
        HandlerList.unregisterAll(plugin);
    }

    /** 1.5.0: кнопки обоих меню — как в стандартном файле, остальной текст не меняется. / Buttons of both menus as in the stock file. */
    static String resetButtons(String text, String stock) {
        String unix = text.replace("\r\n", "\n");
        String source = stock.replace("\r\n", "\n");
        String mine = menuButtons(unix);
        String fresh = menuButtons(source);
        if (mine != null && fresh != null) {
            unix = unix.replace(mine, fresh);
        }
        mine = adminButtons(unix);
        fresh = adminButtons(source);
        if (mine != null && fresh != null) {
            unix = unix.replace(mine, fresh);
        }
        return text.contains("\r\n") ? unix.replace("\n", "\r\n") : unix;
    }

    /** 1.4.8: блок menu.buttons из текста config.yml (от «  buttons:» до «  admin:»). / The menu.buttons block of config.yml text. */
    static String menuButtons(String text) {
        int menu = text.startsWith("menu:\n") ? 0 : text.indexOf("\nmenu:\n");
        if (menu < 0) {
            return null;
        }
        int start = text.indexOf("\n  buttons:\n", menu);
        int next = text.indexOf("\n", menu + 1);
        java.util.regex.Matcher top = java.util.regex.Pattern.compile("\n[A-Za-z]").matcher(text);
        int end = top.find(next) ? top.start() : text.length();
        if (start < 0 || start > end) {
            return null;
        }
        int admin = text.indexOf("\n  admin:\n", start);
        int stop = admin >= 0 && admin < end ? admin : end;
        return text.substring(start, stop);
    }


    /** 1.4.8: блок menu.admin.buttons из текста config.yml (до конца раздела menu). / The menu.admin.buttons block. */
    static String adminButtons(String text) {
        int menu = text.startsWith("menu:\n") ? 0 : text.indexOf("\nmenu:\n");
        if (menu < 0) {
            return null;
        }
        java.util.regex.Matcher top = java.util.regex.Pattern.compile("\n[A-Za-z]").matcher(text);
        int end = top.find(text.indexOf("\n", menu + 1)) ? top.start() : text.length();
        int admin = text.indexOf("\n  admin:\n", menu);
        if (admin < 0 || admin > end) {
            return null;
        }
        int start = text.indexOf("\n    buttons:\n", admin);
        if (start < 0 || start > end) {
            return null;
        }
        // до первой непустой строки с отступом меньше 6 (следующий ключ) / up to the first non-empty line indented less than 6
        int stop = end;
        int at = text.indexOf("\n", start + 1);
        while (at >= 0 && at < end) {
            int lineEnd = text.indexOf("\n", at + 1);
            String line = text.substring(at + 1, lineEnd < 0 ? text.length() : lineEnd);
            if (!line.isBlank() && !line.startsWith("      ")) {
                stop = at;
                break;
            }
            at = lineEnd;
        }
        return text.substring(start, stop);
    }

}

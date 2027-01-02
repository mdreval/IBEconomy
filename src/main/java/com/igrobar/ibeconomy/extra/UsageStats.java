package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.metrics.Metrics;
import com.igrobar.ibeconomy.storage.Rows;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

/**
 * 1.5.4: подробная анонимная статистика bStats: чем на серверах пользуются на самом деле. Отправляются только числа и названия
 * функций плагина — без ников, IP, названий сервера, карт и валют, без сумм денег. Числа считаются в фоне раз в 25 минут,
 * bStats забирает готовое.
 * 1.5.4: detailed anonymous bStats statistics: what servers really use. Only numbers and names of the plugin's own features are sent —
 * no nicknames, IPs, names of the server, maps or currencies, no amounts of money. Counted in the background every 25 minutes.
 */
public final class UsageStats {
    private static final long WEEK = 7L * 86_400_000L;
    private static final Set<String> LANGUAGES = Set.of("en", "ru", "uk", "de", "es", "fr", "pl", "pt", "tr", "zh");
    /** Соседние плагины, с которыми IB Economy умеет работать. / Neighbour plugins IB Economy can work with. */
    private static final List<String> NEIGHBOURS = List.of("Vault", "VaultUnlocked", "PlaceholderAPI", "WorldGuard", "LuckPerms", "CMI", "Essentials", "DiscordSRV",
            "floodgate", "ViaVersion", "TAB", "Citizens", "FancyNpcs", "AuthMe", "Votifier", "SkinsRestorer", "DeluxeMenus", "ItemJoin", "ShopGUIPlus", "Create");

    /** Группа → типы операций, по которым видно, что функцией пользуются. / A group → operation types that show a feature is used. */
    private static final Map<String, Set<String>> OPERATIONS = Map.ofEntries(
            Map.entry("Transfers", Set.of("PAY_OUT", "PAY_ALL")), Map.entry("Bank", Set.of("BANK_IN", "BANK_OUT")), Map.entry("Banknotes", Set.of("NOTE_OUT")),
            Map.entry("Loans and deposits", Set.of("LOAN_TAKE", "TERM_OPEN", "P2P_LEND")), Map.entry("Exchange", Set.of("EXCHANGE_OUT")),
            Map.entry("Money between maps", Set.of("MAP_OUT")), Map.entry("Playtime reward", Set.of("REWARD")), Map.entry("Daily reward", Set.of("DAILY")),
            Map.entry("Mobs and ore", Set.of("EARN")), Map.entry("Sell to server", Set.of("SELL", "SIGN_SELL")), Map.entry("Blacksmith", Set.of("SMITH")), Map.entry("Items between maps", Set.of("ITEM_MOVE")),
            Map.entry("Drinks", Set.of("DRINK")), Map.entry("Paid announcements", Set.of("ANNOUNCE")), Map.entry("Privileges", Set.of("SALARY")),
            Map.entry("Quests and pass", Set.of("PASS")), Map.entry("Casino", Set.of("CASINO_BET", "HOUSE_BET", "COINFLIP_BET")),
            Map.entry("Lottery", Set.of("LOTTERY_BUY")), Map.entry("Bounties", Set.of("BOUNTY_SET")), Map.entry("Cases", Set.of("CASE_OPEN", "CASE_WIN")),
            Map.entry("Auction", Set.of("AUCTION_BUY", "AUCTION_BID", "AUCTION_SELL")), Map.entry("Buy orders", Set.of("ORDER_LOCK")),
            Map.entry("Market", Set.of("MARKET_BUY", "MARKET_SELL")), Map.entry("NPC traders", Set.of("TRADER_BUY", "TRADER_SELL")),
            Map.entry("Menu shops", Set.of("MENU")), Map.entry("Seller chest", Set.of("CHEST_SELL")),
            Map.entry("Regions", Set.of("REGION_BUY", "REGION_RENT")), Map.entry("Privates", Set.of("PRIVAT")), Map.entry("Clans", Set.of("CLAN_IN", "CLAN_OUT")),
            Map.entry("Paid commands", Set.of("COMMAND")), Map.entry("Votes", Set.of("VOTE")), Map.entry("Donations", Set.of("DONATE")),
            Map.entry("Achievements and collections", Set.of("ACHIEVEMENT", "COLLECTION")), Map.entry("Contracts", Set.of("CONTRACT")),
            Map.entry("Boosters and kits", Set.of("BOOSTER", "KIT")),
            Map.entry("Map events", Set.of("EVENT_PAY", "EVENT_PRIZE")), Map.entry("Courier", Set.of("COURIER")), Map.entry("Arena", Set.of("ARENA_KILL")), Map.entry("Duels", Set.of("DUEL_BET")));

    /** Новые функции живут в своих файлах: файл → название на графике «выключено». / New features have their own files: a file → the name on the "off" chart. */
    private static final Map<String, String> FILES = Map.ofEntries(Map.entry("server-shops.yml", "category-shop"), Map.entry("buyer.yml", "buyer"),
            Map.entry("storage.yml", "personal-storage"), Map.entry("smith.yml", "blacksmith"), Map.entry("drinks.yml", "drinks"), Map.entry("announce.yml", "paid-announcements"),
            Map.entry("ranks.yml", "privileges"), Map.entry("stickers.yml", "stickers"), Map.entry("quest-npcs.yml", "quest-villagers"), Map.entry("zones.yml", "sawmill-and-mine-levels"),
            Map.entry("big-tools.yml", "3x3-tools"), Map.entry("power-blocks.yml", "power-blocks"), Map.entry("tops.yml", "tops-window"), Map.entry("win-screen.yml", "win-screen"), Map.entry("newbie-path.yml", "newbie-path"), Map.entry("item-transfer.yml", "item-transfer"),
            Map.entry("combat.yml", "combat"), Map.entry("arenas.yml", "arenas"), Map.entry("duels.yml", "duels"), Map.entry("airdrop.yml", "airdrop"), Map.entry("secret-trader.yml", "secret-trader"), Map.entry("contests.yml", "contests"),
            Map.entry("boss.yml", "boss"), Map.entry("courier.yml", "courier"), Map.entry("trap.yml", "trap"), Map.entry("battle-items.yml", "battle-items"), Map.entry("death-chest.yml", "death-chest"));

    /**
     * Чем пользовались (название → когда): то, чего не видно по типу операции. Хранится только название функции и время.
     * What was used (a name → when): things the operation type doesn't show. Only the feature's name and the time are kept.
     */
    private static final Map<String, Long> TOUCHED = new java.util.concurrent.ConcurrentHashMap<>();
    private static final String META = "usage:";

    /** Функцией воспользовались. / The feature was used. */
    static void touch(String feature) {
        TOUCHED.put(feature, System.currentTimeMillis());
    }

    /** Готовые числа. / Ready numbers. */
    record Snapshot(Map<String, Integer> used, Map<String, Integer> off, Map<String, Integer> extra, Map<String, Integer> plugins,
            int players, int clans, int holograms, int traders, int operations) {
    }

    private final IBEconomy plugin;
    private volatile Snapshot ready;

    public UsageStats(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** Подключить графики; id должны совпадать с теми, что на bstats.org. / Add the charts; ids must match those on bstats.org. */
    public void charts(Metrics metrics) {
        metrics.addCustomChart(new Metrics.AdvancedPie("features_used", () -> this.map(Snapshot::used)));
        metrics.addCustomChart(new Metrics.AdvancedPie("features_off", () -> this.map(Snapshot::off)));
        metrics.addCustomChart(new Metrics.AdvancedPie("features_extra", () -> this.map(Snapshot::extra)));
        metrics.addCustomChart(new Metrics.AdvancedPie("server_plugins", () -> this.map(Snapshot::plugins)));
        metrics.addCustomChart(new Metrics.SimplePie("maps", () -> range(1, this.plugin.service().groups().names().size(), 1, 2, 3, 4, 5, 10)));
        metrics.addCustomChart(new Metrics.SimplePie("language", () -> {
            String language = this.plugin.settings().language.toLowerCase(Locale.ROOT);
            return LANGUAGES.contains(language) ? language : "other";
        }));
        metrics.addCustomChart(new Metrics.SimplePie("money_provider", () -> this.plugin.service().accounts().external() == null ? "IB Economy" : this.plugin.service().accounts().external().pluginName()));
        metrics.addCustomChart(new Metrics.SimplePie("server_size", () -> this.ready == null || this.ready.players() == 0 ? null : range(0, this.ready.players(), 10, 50, 100, 500, 1000, 5000)));
        metrics.addCustomChart(new Metrics.SingleLineChart("total_players", () -> this.number(Snapshot::players)));
        metrics.addCustomChart(new Metrics.SingleLineChart("total_clans", () -> this.number(Snapshot::clans)));
        metrics.addCustomChart(new Metrics.SingleLineChart("total_holograms", () -> this.number(Snapshot::holograms)));
        metrics.addCustomChart(new Metrics.SingleLineChart("total_traders", () -> this.number(Snapshot::traders)));
        metrics.addCustomChart(new Metrics.SingleLineChart("operations_week", () -> this.number(Snapshot::operations)));
    }

    private Map<String, Integer> map(Function<Snapshot, Map<String, Integer>> part) {
        Snapshot now = this.ready;
        return now == null ? Map.of() : part.apply(now);
    }

    private int number(Function<Snapshot, Integer> part) {
        Snapshot now = this.ready;
        return now == null ? 0 : part.apply(now);
    }

    /** «1», «2», «3-5», «6-10», «11+» по границам. / "1", "2", "3-5", "6-10", "11+" by the limits. */
    static String range(int first, int value, int... limits) {
        int from = first;
        for (int limit : limits) {
            if (value <= limit) {
                return from >= limit ? String.valueOf(limit) : from + "-" + limit;
            }
            from = limit + 1;
        }
        return from + "+";
    }

    /** Пересчитать (в фоне). / Count again (in the background). */
    public void refresh() {
        try {
            this.ready = this.count();
        } catch (Exception | LinkageError exception) {
            this.plugin.getLogger().fine("bStats: " + exception.getMessage());
        }
    }

    Snapshot count() throws Exception {
        Extras extras = this.plugin.extras();
        // в сети база общая: её числа отправляет один сервер, иначе они сложились бы несколько раз
        // on a network the database is shared: one server sends its numbers, or they would add up several times
        boolean main = this.plugin.runsGlobalTasks();
        Map<String, Integer> used = new TreeMap<>();
        long operations = 0;
        for (Rows.Flow flow : this.plugin.service().accounts().storage().flows(System.currentTimeMillis() - WEEK)) {
            operations += flow.count();
            OPERATIONS.forEach((name, types) -> {
                if (types.contains(flow.type())) {
                    used.put(name, 1);
                }
            });
        }
        this.touched().forEach(name -> used.put(name, 1));
        int clans = extras.clanSystem().enabled() ? extras.clanSystem().clans.size() : 0;
        int holograms = extras.holograms().enabled() ? extras.holograms().count() : 0;
        int traders = extras.traders().enabled() ? extras.traders().count() : 0;
        add(used, "Clans", clans);
        add(used, "Holograms", holograms);
        add(used, "NPC traders", traders);
        add(used, "Privates", extras.privateBlocks().enabled() ? extras.privateBlocks().privats.size() : 0);
        add(used, "Mines", extras.mines().enabled() ? extras.mines().count() : 0);
        add(used, "Top statues", extras.statues().enabled() ? extras.statues().count() : 0);
        Map<String, Integer> off = new TreeMap<>();
        Map<String, Integer> extra = new TreeMap<>();
        this.switches(off, extra);
        Map<String, Integer> plugins = NEIGHBOURS.stream().filter(name -> Bukkit.getPluginManager().getPlugin(name) != null)
                .collect(Collectors.toMap(name -> name, name -> 1, (a, b) -> a, TreeMap::new));
        return new Snapshot(used, off, extra, plugins, main ? this.plugin.service().accounts().storage().playerCount() : 0, main ? clans : 0,
                holograms, traders, main ? (int) Math.min(operations, 1_000_000_000L) : 0);
    }

    /** Чем пользовались за неделю; список переживает перезапуск. / What was used this week; the list survives a restart. */
    private Set<String> touched() throws Exception {
        long since = System.currentTimeMillis() - WEEK;
        Set<String> names = new java.util.TreeSet<>();
        var storage = this.plugin.service().accounts().storage();
        for (Map.Entry<String, Long> entry : TOUCHED.entrySet()) {
            if (entry.getValue() >= since) {
                names.add(entry.getKey());
                storage.setMeta(META + entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        for (Map.Entry<String, String> saved : storage.metaStartingWith(META).entrySet()) {
            try {
                if (Long.parseLong(saved.getValue()) >= since) {
                    names.add(saved.getKey().substring(META.length()));
                }
            } catch (NumberFormatException ignored) {
                // повреждённая запись / a broken entry
            }
        }
        return names;
    }

    private static void add(Map<String, Integer> used, String name, int count) {
        if (count > 0) {
            used.put(name, 1);
        }
    }

    /** Что админ выключил и что включил сам, по сравнению с config.yml из плагина. / What the admin turned off or on, compared with the plugin's own config.yml. */
    private void switches(Map<String, Integer> off, Map<String, Integer> extra) throws Exception {
        YamlConfiguration defaults;
        try (Reader reader = new InputStreamReader(this.plugin.getResource("config.yml"), StandardCharsets.UTF_8)) {
            defaults = YamlConfiguration.loadConfiguration(reader);
        }
        for (String section : defaults.getKeys(false)) {
            this.compare(defaults, section, off, extra);
        }
        FILES.forEach((file, name) -> {
            java.io.File own = this.plugin.file(file);
            if (own.isFile() && !YamlConfiguration.loadConfiguration(own).getBoolean("enabled", true)) {
                off.put(name, 1);
            }
        });
        ConfigurationSection clans = defaults.getConfigurationSection("clan-system");
        Collection<String> parts = clans == null || !this.plugin.getConfig().getBoolean("clan-system.enabled", true) ? List.of() : clans.getKeys(false);
        for (String part : parts) {
            this.compare(defaults, "clan-system." + part, off, extra);
        }
    }

    private void compare(YamlConfiguration defaults, String section, Map<String, Integer> off, Map<String, Integer> extra) {
        String key = section + ".enabled";
        if (!defaults.isBoolean(key)) {
            return;
        }
        boolean normal = defaults.getBoolean(key);
        // getConfig без раздела вернёт значение из плагина / without the section getConfig gives the plugin's value
        if (this.plugin.getConfig().getBoolean(key, normal) != normal) {
            (normal ? off : extra).put(section, 1);
        }
    }
}

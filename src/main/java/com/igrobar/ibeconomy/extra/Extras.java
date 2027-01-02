package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.command.CommandRegistry;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

/**
 * Все функции версии 1.1: казна, налоги, кредиты, вклады, лотерея и т. д. Каждая включается в config.yml отдельно.
 * Every 1.1 feature: treasury, taxes, loans, deposits, lottery and more. Each one is switched on in config.yml.
 */
public final class Extras {
    private final IBEconomy plugin;
    private final Treasury treasury;
    private final WealthTax wealthTax;
    private final InactiveTax inactiveTax;
    private final Loans loans;
    private final TermDeposits terms;
    private final Undo undo;
    private final Stats stats;
    private final DeathLoss deathLoss;
    private final Bounties bounties;
    private final Daily daily;
    private final MainMenu mainMenu;
    private CustomMenus customMenus;
    private Boosters boosters;
    private Jobs jobs;
    private TopStatues statues;
    private MenuItems menuItems;
    private JoinKits joinKits;
    private final Lottery lottery;
    private final Casino casino;
    private final SellShop sell;
    private final DonationShop shop;
    private final Subscriptions subscriptions;
    private final Coins coins;
    private final Clans clans;
    private final ClanSystem clanSystem;
    private final DiscordBridge discordBot;
    private final Notifications notifications;
    private final PayLimit payLimit;
    private final Donations donations;
    private final PayMenu payMenu;
    private final Trade trade;
    private final Signs signs;
    private final Holograms holograms;
    private final PublicTop publicTop;
    private final UpdateChecker updateChecker;
    private final Welcome welcome;
    private final AltGuard altGuard;
    private final MapTransfer mapTransfer;
    private final Seasons seasons;
    private final Mines mines;
    private final Earnings earnings;
    private final IncomeTax incomeTax;
    private final Insurance insurance;
    private final PromoCodes promoCodes;
    private final ServerGoals serverGoals;
    private final Referrals referrals;
    private final PlayerLoans playerLoans;
    private final RealtyMarket realty;
    private final BedrockMenus bedrock;
    private final TopRewards topRewards;
    private final PrivateBlocks privateBlocks;
    private final Traders traders;
    private final Cases cases;
    private final ChatInput chatInput;
    private final Windows windows;
    private final Auction auction;
    private final DonationMarket donationMarket;
    private final ActivityTops activityTops;
    private final ActivityRewards activityRewards;
    private final Quests quests;
    private final SeasonPass pass;
    private final EconomyEvents events;
    // 1.5.0
    private final Orders orders;
    private final Market market;
    private final PlayerShops playerShops;
    private final SellChests sellChests;
    private final CommandCosts commandCosts;
    private final Votes votes;
    private final AutoBalance autoBalance;
    private final DupeWatch dupeWatch;
    private final Editor editor;
    private final QuickEdit quickEdit;
    private final SetupWizard setup;
    // 1.5.1
    private final Achievements achievements;
    private final Collections collections;
    private final Contracts contracts;
    private final LiveAuction liveAuction;
    private final MyStats myStats;
    private final Gifts gifts;
    private final DailyReport dailyReport;
    private final WipeSchedule wipeSchedule;
    private final WebManage webManage;
    // 1.5.4
    private final BigTools bigTools;
    private final PowerBlocks powerBlocks;
    private final ServerShop serverShop;
    private final Ranks ranks;
    private final Stickers stickers;
    private final Zones zones;
    private final Buyer buyer;
    private final WinScreen winScreen;
    private final TopsMenu topsMenu;
    private final Helpers helpers;
    private final PersonalStorage storages;
    private final Smith smith;
    private final Announce announce;
    private final Drinks drinks;
    private final NewbiePath newbiePath;
    // 1.5.8
    private final ItemTransfer itemTransfer;
    // 1.6.0
    private final WindowLooks windowLooks;
    private final Combat combat;
    private final Arenas arenas;
    private final Duels duels;
    private final Trap trap;
    private final BattleItems battleItems;
    private final DeathChest deathChest;
    private final Airdrop airdrop;
    private final SecretTrader secretTrader;
    private final Contests contests;
    private final Boss boss;
    private final Courier courier;
    private final LiveEvents liveEvents;
    private final List<Feature> all;
    /** Короткий кэш плейсхолдеров, чтобы скорборды не нагружали базу. / Short placeholder cache. */
    private final Map<String, Object[]> placeholderCache = new ConcurrentHashMap<>();

    public Extras(IBEconomy plugin) {
        this.plugin = plugin;
        this.treasury = new Treasury(plugin);
        this.wealthTax = new WealthTax(plugin);
        this.inactiveTax = new InactiveTax(plugin);
        this.loans = new Loans(plugin);
        this.terms = new TermDeposits(plugin);
        this.undo = new Undo(plugin);
        this.stats = new Stats(plugin);
        this.deathLoss = new DeathLoss(plugin);
        this.bounties = new Bounties(plugin);
        this.daily = new Daily(plugin);
        this.lottery = new Lottery(plugin);
        this.casino = new Casino(plugin);
        this.sell = new SellShop(plugin);
        this.shop = new DonationShop(plugin);
        this.subscriptions = new Subscriptions(plugin);
        this.coins = new Coins(plugin);
        this.clans = new Clans(plugin);
        this.clanSystem = new ClanSystem(plugin);
        this.discordBot = new DiscordBridge(plugin);
        this.notifications = new Notifications(plugin);
        this.payLimit = new PayLimit(plugin);
        this.donations = new Donations(plugin);
        this.payMenu = new PayMenu(plugin);
        this.trade = new Trade(plugin);
        this.signs = new Signs(plugin);
        this.holograms = new Holograms(plugin);
        this.publicTop = new PublicTop(plugin);
        this.updateChecker = new UpdateChecker(plugin);
        this.welcome = new Welcome(plugin);
        this.altGuard = new AltGuard(plugin);
        this.mapTransfer = new MapTransfer(plugin);
        this.seasons = new Seasons(plugin);
        this.mines = new Mines(plugin);
        this.earnings = new Earnings(plugin);
        this.incomeTax = new IncomeTax(plugin);
        this.insurance = new Insurance(plugin);
        this.promoCodes = new PromoCodes(plugin);
        this.serverGoals = new ServerGoals(plugin);
        this.referrals = new Referrals(plugin);
        this.playerLoans = new PlayerLoans(plugin);
        this.realty = new RealtyMarket(plugin);
        this.bedrock = new BedrockMenus(plugin);
        this.topRewards = new TopRewards(plugin);
        this.privateBlocks = new PrivateBlocks(plugin);
        this.traders = new Traders(plugin);
        this.cases = new Cases(plugin);
        this.chatInput = new ChatInput(plugin);
        this.windows = new Windows(plugin);
        this.auction = new Auction(plugin);
        this.donationMarket = new DonationMarket(plugin);
        this.activityTops = new ActivityTops(plugin);
        this.activityRewards = new ActivityRewards(plugin);
        this.quests = new Quests(plugin);
        this.pass = new SeasonPass(plugin);
        this.events = new EconomyEvents(plugin);
        this.mainMenu = new MainMenu(plugin);
        plugin.lang().mail(player -> this.auction.ownMail().isEmpty() || !this.auction.enabled() && !this.itemTransfer().enabled() ? null : "/" + this.auction.ownMail()); // 1.5.8: кнопка «Открыть почту» в чате / the "Open the mail" button in the chat
        this.customMenus = new CustomMenus(plugin);
        this.boosters = new Boosters(plugin);
        this.jobs = new Jobs(plugin);
        this.statues = new TopStatues(plugin);
        this.menuItems = new MenuItems(plugin);
        this.joinKits = new JoinKits(plugin);
        this.orders = new Orders(plugin);
        this.market = new Market(plugin);
        this.playerShops = new PlayerShops(plugin);
        this.sellChests = new SellChests(plugin);
        this.commandCosts = new CommandCosts(plugin);
        this.votes = new Votes(plugin);
        this.autoBalance = new AutoBalance(plugin);
        this.dupeWatch = new DupeWatch(plugin);
        this.editor = new Editor(plugin);
        this.quickEdit = new QuickEdit(plugin);
        this.setup = new SetupWizard(plugin);
        this.achievements = new Achievements(plugin);
        this.collections = new Collections(plugin);
        this.contracts = new Contracts(plugin);
        this.liveAuction = new LiveAuction(plugin);
        this.myStats = new MyStats(plugin);
        this.gifts = new Gifts(plugin);
        this.dailyReport = new DailyReport(plugin);
        this.wipeSchedule = new WipeSchedule(plugin);
        this.webManage = new WebManage(plugin);
        this.bigTools = new BigTools(plugin);
        this.powerBlocks = new PowerBlocks(plugin);
        this.serverShop = new ServerShop(plugin);
        this.ranks = new Ranks(plugin);
        this.stickers = new Stickers(plugin);
        this.zones = new Zones(plugin);
        this.buyer = new Buyer(plugin);
        this.winScreen = new WinScreen(plugin);
        this.topsMenu = new TopsMenu(plugin);
        this.helpers = new Helpers(plugin);
        this.storages = new PersonalStorage(plugin);
        this.smith = new Smith(plugin);
        this.announce = new Announce(plugin);
        this.drinks = new Drinks(plugin);
        this.newbiePath = new NewbiePath(plugin);
        this.itemTransfer = new ItemTransfer(plugin);
        this.windowLooks = new WindowLooks(plugin);
        this.combat = new Combat(plugin);
        this.arenas = new Arenas(plugin);
        this.duels = new Duels(plugin);
        this.trap = new Trap(plugin);
        this.battleItems = new BattleItems(plugin);
        this.deathChest = new DeathChest(plugin);
        this.airdrop = new Airdrop(plugin);
        this.secretTrader = new SecretTrader(plugin);
        this.contests = new Contests(plugin);
        this.boss = new Boss(plugin);
        this.courier = new Courier(plugin);
        this.liveEvents = new LiveEvents(plugin);
        this.all = List.of(this.treasury, this.wealthTax, this.inactiveTax, this.loans, this.terms, this.undo, this.stats, this.deathLoss,
                this.bounties, this.daily, this.lottery, this.casino, this.sell, this.shop, this.subscriptions, this.coins, this.clanSystem, this.clans,
                this.discordBot, this.notifications, this.payLimit, this.donations, this.payMenu, this.trade, this.signs, this.holograms, this.publicTop, this.updateChecker, this.welcome,
                this.altGuard, this.mapTransfer, this.seasons, this.mines, this.earnings, this.incomeTax, this.insurance, this.promoCodes, this.serverGoals, this.referrals, this.playerLoans, this.realty, this.bedrock, this.topRewards, this.privateBlocks, this.traders, this.cases,
                this.auction, this.donationMarket, this.activityTops, this.activityRewards, this.quests, this.pass, this.events, this.mainMenu, this.customMenus, this.boosters, this.jobs, this.statues, this.menuItems, this.joinKits,
                this.orders, this.market, this.playerShops, this.sellChests, this.commandCosts, this.votes, this.autoBalance, this.dupeWatch,
                this.achievements, this.collections, this.contracts, this.liveAuction, this.myStats, this.gifts, this.dailyReport, this.wipeSchedule, this.webManage,
                this.bigTools, this.powerBlocks, this.serverShop, this.ranks, this.stickers, this.zones, this.buyer, this.winScreen, this.topsMenu, this.helpers,
                this.storages, this.smith, this.announce, this.drinks, this.newbiePath, this.itemTransfer,
                this.combat, this.arenas, this.duels, this.airdrop, this.secretTrader, this.contests, this.boss, this.courier, this.liveEvents, this.trap, this.battleItems, this.deathChest);
    }

    /** Прочитать настройки всех функций. / Read every feature's settings. */
    public void load(FileConfiguration config) {
        ProgressBar.load(config.getConfigurationSection("progress-bar"));
        this.windowLooks.load();
        for (Feature feature : this.all) {
            try {
                feature.load(config);
            } catch (RuntimeException exception) {
                this.plugin.getLogger().log(Level.WARNING, "Could not load " + feature.path(), exception);
            }
        }
        this.placeholderCache.clear();
    }

    /** Подготовка после открытия базы. / Preparation after the database is open. */
    public void prepare() {
        this.treasury.prepare();
        this.networkActions();
    }

    /** Слушатели регистрируются один раз; выключенная функция сама ничего не делает. / Listeners are registered once. */
    public void registerListeners() {
        this.plugin.getServer().getPluginManager().registerEvents(this.chatInput, this.plugin);
        this.plugin.getServer().getPluginManager().registerEvents(this.quickEdit, this.plugin);
        this.plugin.getServer().getPluginManager().registerEvents(new Spawners(this.plugin), this.plugin);
        this.plugin.getServer().getPluginManager().registerEvents(new SpecialTnt(this.plugin), this.plugin);
        this.plugin.getServer().getPluginManager().registerEvents(this.clanSystem.vaults, this.plugin);
        this.plugin.getServer().getPluginManager().registerEvents(this.clanSystem.bases, this.plugin);
        this.plugin.getServer().getPluginManager().registerEvents(this.clanSystem.wars, this.plugin);
        this.plugin.getServer().getPluginManager().registerEvents(this.clanSystem.capture, this.plugin);
        for (Feature feature : this.all) {
            if (feature instanceof Listener listener) {
                this.plugin.getServer().getPluginManager().registerEvents(listener, this.plugin);
            }
        }
    }

    public void registerCommands(CommandRegistry registry, boolean override) {
        for (Feature feature : this.all) {
            if (!feature.enabled()) {
                continue;
            }
            try {
                List<BaseCommand> commands = feature.commands();
                feature.registered = commands;
                for (BaseCommand command : commands) {
                    registry.register(command, override);
                }
            } catch (RuntimeException exception) {
                this.plugin.getLogger().log(Level.WARNING, "Could not register commands of " + feature.path(), exception);
            }
        }
    }

    /** Раз в минуту (в фоне). / Once a minute (background). */
    public void minute() {
        for (Feature feature : this.all) {
            if (!feature.enabled()) {
                continue;
            }
            try {
                feature.minute();
            } catch (RuntimeException exception) {
                this.plugin.getLogger().log(Level.WARNING, feature.path() + " failed", exception);
            }
        }
        long border = System.currentTimeMillis() - 60_000L;
        this.placeholderCache.values().removeIf(entry -> (long) entry[1] < border);
    }

    /** 1.5.2: команды призов, которые ждут игрока (сеть): «uuid:номер» → строка очереди. / Prize commands waiting for a player (network). */
    private com.igrobar.ibeconomy.network.SharedMap<String[]> prizes;

    com.igrobar.ibeconomy.network.SharedMap<String[]> prizes() {
        return this.prizes;
    }

    /** 1.5.2: готовые строки от другого сервера сети — всем игрокам. / Ready lines from another network server — to every player. */
    private void networkActions() {
        if (this.plugin.network() != null) {
            this.prizes = this.quests.shared("prize", line -> line[0], (id, text) -> new String[] {text}, () -> {
            });
            this.quests.joinNetwork(null, null, this.prizes);
            this.plugin.network().onAction("contract-done", v -> {
                java.util.UUID uuid = java.util.UUID.fromString(v[0]);
                if (org.bukkit.Bukkit.getPlayer(uuid) != null) {
                    this.plugin.tasks().async(() -> this.achievements.contract(uuid, v[1]));
                }
            });
            this.plugin.network().onAction("progress", v -> {
                java.util.UUID uuid = java.util.UUID.fromString(v[0]);
                if (org.bukkit.Bukkit.getPlayer(uuid) != null) {
                    this.plugin.tasks().async(() -> this.quests.progress(uuid, v[1], null, Long.parseLong(v[2])));
                }
            });
            this.plugin.network().onAction("win", v -> {
                Player winner = org.bukkit.Bukkit.getPlayer(java.util.UUID.fromString(v[0]));
                if (winner != null) {
                    this.winScreen.draw(winner, v[1], v[2]);
                }
            });
            this.plugin.network().onAction("announce", v -> this.announce.all(v[0], v[1]));
            this.plugin.network().onAction("say", lines -> {
                for (Player online : org.bukkit.Bukkit.getOnlinePlayers()) {
                    for (String line : lines) {
                        online.sendMessage(com.igrobar.ibeconomy.util.Text.color(line));
                    }
                }
            });
        }
    }

    /** 1.5.2: другой сервер сети менял данные игрока. / Another network server changed the player's data. */
    public void forget(java.util.UUID uuid) {
        for (Feature feature : this.all) {
            feature.forget(uuid);
        }
    }

    /** 1.5.2: другой сервер положил игроку приз или подарок. / Another server left a prize or a gift for the player. */
    public void parcels(Player player) {
        Prize.arrived(this.plugin, player);
        this.plugin.tasks().playerLater(player, () -> this.gifts.deliver(player), 100L);
    }

    public void join(Player player) {
        this.setup.join(player);
        Prize.arrived(this.plugin, player);
        for (Feature feature : this.all) {
            if (feature.enabled()) {
                try {
                    feature.join(player);
                } catch (RuntimeException exception) {
                    this.plugin.getLogger().log(Level.FINE, feature.path() + " join failed", exception);
                }
            }
        }
    }

    /** %ibeco_...% функций 1.1; null — не наш. / 1.1 placeholders; null — not ours. */
    public String placeholder(OfflinePlayer player, String params) {
        if (params.equals("site")) {
            return Look.site(this.plugin, null); // 1.5.4: server-site
        }
        String key = (player == null ? "-" : player.getUniqueId().toString()) + "|" + params;
        Object[] cached = this.placeholderCache.get(key);
        long now = System.currentTimeMillis();
        // цвет тега клана может бежать — из памяти его не брать / a clan tag's colour may be running — never from memory
        if (cached != null && now - (long) cached[1] < (params.startsWith("arena") || params.startsWith("combat") || params.startsWith("duel") || params.startsWith("boss_") || params.startsWith("courier") ? 1_000L : 5_000L) && !params.startsWith("clan_tag")) {
            return (String) cached[0];
        }
        for (Feature feature : this.all) {
            // %ibeco_balances% работает и без приветствия (для CMI) / works without the greeting too (for CMI)
            if (!feature.enabled() && feature != this.welcome) {
                continue;
            }
            String value = feature.placeholder(player, params);
            if (value != null) {
                this.placeholderCache.put(key, new Object[] {value, now});
                return value;
            }
        }
        return null;
    }

    public void startLate() {
        this.votes.hook();
        this.discordBot.start();
    }

    public void shutdown() {
        this.discordBot.stop();
        this.duels.shutdown(); // ставки — обратно / the stakes go back
        this.trap.shutdown(); // кубы исчезают, всё как было / the cubes go, everything is as it was
        this.battleItems.shutdown();
        this.powerBlocks.shutdown();
        this.deathChest.shutdown();
        this.airdrop.shutdown();
        this.secretTrader.shutdown();
        this.contests.shutdown();
        this.boss.shutdown();
        this.courier.shutdown();
        this.arenas.shutdown();
        this.combat.shutdown();
        this.casino.shutdown();
        this.trade.shutdown();
        this.holograms.shutdown();
        this.quickEdit.shutdown();
        this.publicTop.stop();
        this.earnings.shutdown();
        this.privateBlocks.stop();
        this.traders.shutdown();
        this.cases.shutdown();
        this.jobs.shutdown();
        this.ranks.shutdown();
        this.zones.shutdown();
        this.buyer.shutdown();
        this.itemTransfer.shutdown();
        this.storages.shutdown();
        this.statues.shutdown();
        this.playerShops.shutdown();
        this.market.shutdown();
        this.achievements.flush();
        this.liveAuction.shutdown();
        this.clanSystem.shutdown();
        DataFile.flush(this.plugin);
    }

    public WindowLooks windowLooks() { return this.windowLooks; }
    public Combat combat() { return this.combat; }
    public Arenas arenas() { return this.arenas; }
    public Duels duels() { return this.duels; }
    public BattleItems battleItems() { return this.battleItems; }
    public DeathChest deathChest() { return this.deathChest; }
    public Trap trap() { return this.trap; }
    public Airdrop airdrop() { return this.airdrop; }
    public SecretTrader secretTrader() { return this.secretTrader; }
    public Contests contests() { return this.contests; }
    public Boss boss() { return this.boss; }
    public Courier courier() { return this.courier; }
    public LiveEvents liveEvents() { return this.liveEvents; }

    public ServerShop serverShop() { return this.serverShop; }
    BigTools bigTools() { return this.bigTools; }
    PowerBlocks powerBlocks() { return this.powerBlocks; }
    public Ranks ranks() { return this.ranks; }
    public PersonalStorage storages() { return this.storages; }
    public Smith smith() { return this.smith; }
    public Announce announce() { return this.announce; }
    public Drinks drinks() { return this.drinks; }
    public WinScreen winScreen() { return this.winScreen; }
    public Helpers helpers() { return this.helpers; }
    public TopsMenu topsMenu() { return this.topsMenu; }
    public Buyer buyer() { return this.buyer; }
    public Zones zones() { return this.zones; }
    public Stickers stickers() { return this.stickers; }

    /** 1.5.4: свой файл настроек функции или null (config.yml). / A feature's own settings file or null (config.yml). */
    public String ownFileOf(String path) {
        return this.all.stream().filter(feature -> feature.path().equals(path) && feature.ownFile() != null).map(Feature::ownFile).findFirst().orElse(null);
    }

    public ClanSystem clanSystem() { return this.clanSystem; }
    public Achievements achievements() { return this.achievements; }
    public Collections collections() { return this.collections; }
    public Contracts contracts() { return this.contracts; }
    public LiveAuction liveAuction() { return this.liveAuction; }
    public MyStats myStats() { return this.myStats; }
    public Gifts gifts() { return this.gifts; }
    public DailyReport dailyReport() { return this.dailyReport; }
    public WipeSchedule wipeSchedule() { return this.wipeSchedule; }
    public WebManage webManage() { return this.webManage; }
    public Orders orders() { return this.orders; }
    public Market market() { return this.market; }
    public PlayerShops playerShops() { return this.playerShops; }
    public SellChests sellChests() { return this.sellChests; }
    public CommandCosts commandCosts() { return this.commandCosts; }
    public Votes votes() { return this.votes; }
    public AutoBalance autoBalance() { return this.autoBalance; }
    public DupeWatch dupeWatch() { return this.dupeWatch; }
    public Signs signs() { return this.signs; }
    public Editor editor() { return this.editor; }
    QuickEdit quickEdit() { return this.quickEdit; }
    public SetupWizard setup() { return this.setup; }
    public Treasury treasury() { return this.treasury; }
    public WealthTax wealthTax() { return this.wealthTax; }
    public InactiveTax inactiveTax() { return this.inactiveTax; }
    public Loans loans() { return this.loans; }
    public TermDeposits terms() { return this.terms; }
    public Undo undo() { return this.undo; }
    public Stats stats() { return this.stats; }
    public Daily daily() { return this.daily; }
    public MainMenu mainMenu() { return this.mainMenu; }
    public CustomMenus customMenus() { return this.customMenus; }
    public Boosters boosters() { return this.boosters; }
    public Jobs jobs() { return this.jobs; }
    public TopStatues statues() { return this.statues; }
    public MenuItems menuItems() { return this.menuItems; }
    public JoinKits joinKits() { return this.joinKits; }
    public Lottery lottery() { return this.lottery; }
    public SellShop sell() { return this.sell; }
    public DonationShop shop() { return this.shop; }

    public Auction auction() { return this.auction; }
    public DonationMarket donationMarket() { return this.donationMarket; }
    public ActivityTops activityTops() { return this.activityTops; }
    public ActivityRewards activityRewards() { return this.activityRewards; }

    public Quests quests() { return this.quests; }
    public ItemTransfer itemTransfer() { return this.itemTransfer; }
    public NewbiePath newbiePath() { return this.newbiePath; }

    public SeasonPass pass() { return this.pass; }

    public EconomyEvents events() { return this.events; }
    public Bounties bounties() { return this.bounties; }
    public Notifications notifications() { return this.notifications; }
    public PayLimit payLimit() { return this.payLimit; }
    public List<Feature> all() { return this.all; }

    public PayMenu payMenu() {
        return this.payMenu;
    }

    public Windows windows() {
        return this.windows;
    }

    public ChatInput chatInput() {
        return this.chatInput;
    }

    public Donations donations() {
        return this.donations;
    }

    public Holograms holograms() {
        return this.holograms;
    }

    public UpdateChecker updateChecker() {
        return this.updateChecker;
    }

    public Welcome welcome() {
        return this.welcome;
    }

    public AltGuard altGuard() {
        return this.altGuard;
    }

    public MapTransfer mapTransfer() {
        return this.mapTransfer;
    }

    public Seasons seasons() {
        return this.seasons;
    }

    public Mines mines() {
        return this.mines;
    }

    public Earnings earnings() {
        return this.earnings;
    }

    public IncomeTax incomeTax() {
        return this.incomeTax;
    }

    public Insurance insurance() {
        return this.insurance;
    }

    public Subscriptions subscriptions() {
        return this.subscriptions;
    }

    public Trade trade() {
        return this.trade;
    }

    public PromoCodes promoCodes() {
        return this.promoCodes;
    }

    public ServerGoals serverGoals() {
        return this.serverGoals;
    }

    public Referrals referrals() {
        return this.referrals;
    }

    public PlayerLoans playerLoans() {
        return this.playerLoans;
    }

    public RealtyMarket realty() {
        return this.realty;
    }

    public BedrockMenus bedrock() {
        return this.bedrock;
    }

    public TopRewards topRewards() {
        return this.topRewards;
    }

    public Traders traders() {
        return this.traders;
    }

    public Casino casino() {
        return this.casino;
    }

    public Cases cases() {
        return this.cases;
    }

    public Coins coins() {
        return this.coins;
    }

    public PrivateBlocks privateBlocks() {
        return this.privateBlocks;
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.AccountManager;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Казино: меню /casino и девять игр — монетка, джекпот, камень-ножницы-бумага (между игроками),
 * краш, рулетка, мины, башня, слоты на блоке, блэкджек (против сервера). Всё выключено по умолчанию.
 * Casino: the /casino menu and nine games — coinflip, jackpot, rock-paper-scissors (between players),
 * crash, roulette, mines, tower, slots on a block, blackjack (against the server). Off by default.
 */
public final class Casino extends Feature implements org.bukkit.event.Listener {
    final Map<String, CasinoGame> games = new LinkedHashMap<>();
    private final Map<UUID, Object> locks = new ConcurrentHashMap<>();
    /** Топ по прибыли: игра (или all) → места. / Top by profit: game (or all) → places. */
    private volatile Map<String, List<Map.Entry<String, BigDecimal>>> top = Map.of();

    public Casino(IBEconomy plugin) {
        super(plugin);
        for (CasinoGame game : List.of(new CasinoCoinflip(this), new CasinoJackpot(this), new CasinoRps(this), new CasinoCrash(this),
                new CasinoRoulette(this), new CasinoMines(this), new CasinoTower(this), new CasinoSlots(this), new CasinoBlackjack(this))) {
            this.games.put(game.id, game);
        }
    }

    @Override
    protected String path() {
        return "casino";
    }

    @Override
    protected void reloaded() {
        for (CasinoGame game : this.games.values()) {
            game.load(this.config.getConfigurationSection(game.id));
        }
    }

    public CasinoGame game(String id) {
        return id == null ? null : this.games.get(lower(id).trim());
    }

    public List<String> gameIds() {
        return new ArrayList<>(this.games.keySet());
    }

    // ------------------------------------------------------------------ shared settings

    // ------------------------------------------------------------------ the map of the game

    /** Карта, за которую играет игрок (голограмма/NPC/кнопка карты), и до какого времени. / The map a player plays for. */
    private record PlayMap(String group, long until) {
    }

    private final Map<UUID, PlayMap> playMaps = new java.util.concurrent.ConcurrentHashMap<>();
    private static final long PLAY_MAP_MILLIS = 15 * 60 * 1000L;

    /** Карта, выбранная голограммой/NPC/кнопкой, или null. / The map chosen by a hologram/NPC/button, or null. */
    String playGroup(UUID uuid) {
        PlayMap map = this.playMaps.get(uuid);
        if (map == null) {
            return null;
        }
        if (map.until() < System.currentTimeMillis()) {
            this.playMaps.remove(uuid, map);
            return null;
        }
        return map.group();
    }

    void setPlayGroup(UUID uuid, String group) {
        if (group == null) {
            this.playMaps.remove(uuid);
        } else {
            this.playMaps.put(uuid, new PlayMap(group, System.currentTimeMillis() + PLAY_MAP_MILLIS));
        }
    }

    /** Продлить выбранную карту (игрок ещё играет). / Keep the chosen map while the player plays. */
    void touchPlayGroup(UUID uuid) {
        PlayMap map = this.playMaps.get(uuid);
        if (map != null) {
            this.playMaps.put(uuid, new PlayMap(map.group(), System.currentTimeMillis() + PLAY_MAP_MILLIS));
        }
    }

    /** Карта, на которую идут ставки и выигрыши: выбранная или та, где игрок стоит. / The map bets and wins go to. */
    String effectiveGroup(UUID uuid) {
        String chosen = this.playGroup(uuid);
        return chosen != null ? chosen : this.plugin.service().groupOf(uuid);
    }

    /** Можно ли играть за эту карту (casino.disabled-maps). / Whether the casino works for this map. */
    boolean mapAllowed(String group) {
        for (String entry : this.config.getStringList("disabled-maps")) {
            String resolved = this.plugin.service().groups().resolve(entry);
            if (entry.equalsIgnoreCase(group) || (resolved != null && resolved.equalsIgnoreCase(group))) {
                return false;
            }
        }
        return true;
    }

    /** Проверить карту и сказать игроку, если казино на ней закрыто. / Check the map and tell the player if it is closed. */
    boolean checkMap(Player player) {
        String group = this.effectiveGroup(player.getUniqueId());
        if (this.mapAllowed(group)) {
            return true;
        }
        this.say(player, "casino-map-off", "%map%", this.plugin.groupDisplayName(group, player));
        return false;
    }

    @org.bukkit.event.EventHandler
    public void onWorldChange(org.bukkit.event.player.PlayerChangedWorldEvent event) {
        this.playMaps.remove(event.getPlayer().getUniqueId());
    }

    @org.bukkit.event.EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        this.playMaps.remove(event.getPlayer().getUniqueId());
    }

    boolean allowExtraCurrencies() {
        return this.config.getBoolean("allow-extra-currencies", false);
    }

    BigDecimal dailyLossLimit() {
        return this.money("daily-loss-limit", "0");
    }

    BigDecimal broadcastMin() {
        return this.money("broadcast-win", "10000");
    }

    boolean blockAlts() {
        return this.config.getBoolean("block-alts", true);
    }

    // ------------------------------------------------------------------ helpers for games

    Object lock(UUID uuid) {
        return this.locks.computeIfAbsent(uuid, key -> new Object());
    }

    void say(CommandSender sender, String key, Object... placeholders) {
        this.send(sender, key, placeholders);
    }

    void sayRaw(CommandSender sender, String key, Object... placeholders) {
        this.raw(sender, key, placeholders);
    }

    String text(CommandSender viewer, String key, Object... placeholders) {
        return this.plugin.lang().get(viewer, key, placeholders);
    }

    boolean isBlocked(Player player) {
        return this.blocked(player) || !this.plugin.canSendMoney(player);
    }

    String dataOf(UUID uuid, String key) {
        return this.data(uuid, key);
    }

    void dataSet(UUID uuid, String key, String value) {
        this.data(uuid, key, value);
    }

    AccountManager accountsOf() {
        return this.accounts();
    }

    void collect(String source, Currency currency, String group, BigDecimal amount, String reason) {
        this.treasury().collect(source, currency, group, amount, reason);
    }

    void ask(Player player, String key, Consumer<String> action, Object... placeholders) {
        this.plugin.extras().chatInput().ask(player, key, action, placeholders);
    }

    /** Тот же IP — твинк (если защита включена). / Same IP — an alt (when the guard is on). */
    boolean alts(UUID first, UUID second) {
        if (!this.blockAlts() || first.equals(second)) {
            return first.equals(second);
        }
        AltGuard guard = this.plugin.extras().altGuard();
        return guard != null && guard.sameIp(first, second);
    }

    /** Объявление всем: каждому на своём языке; %game% — id игры. / An announcement in each player's language. */
    void broadcast(String key, Object... placeholders) {
        for (Player online : Bukkit.getOnlinePlayers()) {
            Object[] local = placeholders.clone();
            for (int i = 0; i + 1 < local.length; i += 2) {
                if ("%game%".equals(local[i])) {
                    CasinoGame game = this.games.get(String.valueOf(local[i + 1]));
                    if (game != null) {
                        local[i + 1] = game.name(online);
                    }
                }
            }
            this.plugin.tasks().player(online, () -> this.send(online, key, local));
        }
    }

    /** Сообщение одному игроку, если он в сети. / A message to one player if online. */
    void broadcastTo(UUID uuid, String key, Object... placeholders) {
        Player player = Bukkit.getPlayer(uuid);
        if (player != null) {
            this.plugin.tasks().player(player, () -> this.send(player, key, placeholders));
        }
    }

    BigDecimal lostToday(UUID uuid, Currency currency) {
        String value = this.data(uuid, "casino_loss:" + currency.id());
        if (value == null || !value.startsWith(CasinoGame.today() + ":")) {
            return BigDecimal.ZERO;
        }
        BigDecimal parsed = Money.parse(value.substring(value.indexOf(':') + 1));
        return parsed == null ? BigDecimal.ZERO : parsed;
    }

    /** Чистый проигрыш за сегодня (ставки минус выигрыши). / Net loss today (bets minus wins). */
    void addLoss(UUID uuid, Currency currency, BigDecimal delta) {
        if (this.dailyLossLimit().signum() <= 0) {
            return;
        }
        synchronized (this.lock(uuid)) {
            BigDecimal now = this.lostToday(uuid, currency).add(delta);
            this.data(uuid, "casino_loss:" + currency.id(), CasinoGame.today() + ":" + now.toPlainString());
        }
    }

    /** Статистика: сыграно, побед, поражений, поставлено, прибыль. / Stats: played, won, lost, wagered, profit. */
    record Stats(long played, long won, long lost, BigDecimal wagered, BigDecimal profit) {
        static final Stats EMPTY = new Stats(0, 0, 0, BigDecimal.ZERO, BigDecimal.ZERO);

        static Stats parse(String value) {
            if (value == null) {
                return EMPTY;
            }
            String[] parts = value.split(":");
            try {
                return new Stats(Long.parseLong(parts[0]), Long.parseLong(parts[1]), Long.parseLong(parts[2]),
                        new BigDecimal(parts[3]), new BigDecimal(parts[4]));
            } catch (RuntimeException exception) {
                return EMPTY;
            }
        }

        Stats plus(boolean win, BigDecimal bet, BigDecimal profit) {
            return new Stats(this.played + 1, this.won + (win ? 1 : 0), this.lost + (win ? 0 : 1), this.wagered.add(bet), this.profit.add(profit));
        }

        Stats add(Stats other) {
            return new Stats(this.played + other.played, this.won + other.won, this.lost + other.lost, this.wagered.add(other.wagered),
                    this.profit.add(other.profit));
        }

        String format() {
            return this.played + ":" + this.won + ":" + this.lost + ":" + this.wagered.stripTrailingZeros().toPlainString() + ":"
                    + this.profit.stripTrailingZeros().toPlainString();
        }
    }

    void record(UUID uuid, String game, String group, boolean win, BigDecimal bet, BigDecimal profit) {
        this.plugin.tasks().async(() -> {
            this.plugin.extras().quests().progress(uuid, "casino-play", game, 1);
            if (win) {
                this.plugin.extras().quests().progress(uuid, "casino-win", game, 1);
            }
        });
        synchronized (this.lock(uuid)) {
            Stats stats = Stats.parse(this.data(uuid, "casino_stat:" + game)).plus(win, bet, profit);
            this.data(uuid, "casino_stat:" + game, stats.format());
            if (group != null && !group.isBlank()) {
                // по картам: все игры вместе, для топа карты / per map: all games together, for the map's top
                Stats map = Stats.parse(this.data(uuid, "casino_map:" + group)).plus(win, bet, profit);
                this.data(uuid, "casino_map:" + group, map.format());
            }
        }
    }

    Stats stats(UUID uuid, String game) {
        if (game == null) {
            Stats sum = Stats.EMPTY;
            for (String id : this.games.keySet()) {
                sum = sum.add(Stats.parse(this.data(uuid, "casino_stat:" + id)));
            }
            return sum;
        }
        return Stats.parse(this.data(uuid, "casino_stat:" + game));
    }

    // ------------------------------------------------------------------ timers

    @Override
    public void minute() {
        if (!this.enabled) {
            return;
        }
        for (CasinoGame game : this.games.values()) {
            game.minute();
        }
        this.refreshTop();
    }

    private void refreshTop() {
        try {
            Map<UUID, Stats> all = new ConcurrentHashMap<>();
            Map<String, List<Map.Entry<String, BigDecimal>>> fresh = new LinkedHashMap<>();
            for (String id : this.games.keySet()) {
                Map<UUID, String> rows = this.storage().allData("casino_stat:" + id);
                List<Map.Entry<String, BigDecimal>> list = new ArrayList<>();
                for (Map.Entry<UUID, String> row : rows.entrySet()) {
                    Stats stats = Stats.parse(row.getValue());
                    all.merge(row.getKey(), stats, Stats::add);
                    list.add(Map.entry(nameOf(row.getKey()), stats.profit()));
                }
                list.sort(Comparator.comparing((Map.Entry<String, BigDecimal> e) -> e.getValue()).reversed());
                fresh.put(id, list.size() > 10 ? new ArrayList<>(list.subList(0, 10)) : list);
            }
            List<Map.Entry<String, BigDecimal>> total = new ArrayList<>();
            for (Map.Entry<UUID, Stats> row : all.entrySet()) {
                total.add(Map.entry(nameOf(row.getKey()), row.getValue().profit()));
            }
            total.sort(Comparator.comparing((Map.Entry<String, BigDecimal> e) -> e.getValue()).reversed());
            fresh.put("all", total.size() > 10 ? new ArrayList<>(total.subList(0, 10)) : total);
            Currency primary = this.plugin.service().currencyManager().primary();
            java.util.Set<String> groups = new java.util.LinkedHashSet<>();
            for (String name : this.plugin.service().groups().names()) {
                groups.add(primary.storageGroup(name));
            }
            for (String group : groups) {
                List<Map.Entry<String, BigDecimal>> list = new ArrayList<>();
                for (Map.Entry<UUID, String> row : this.storage().allData("casino_map:" + group).entrySet()) {
                    list.add(Map.entry(nameOf(row.getKey()), Stats.parse(row.getValue()).profit()));
                }
                list.sort(Comparator.comparing((Map.Entry<String, BigDecimal> e) -> e.getValue()).reversed());
                fresh.put("map:" + group, list.size() > 10 ? new ArrayList<>(list.subList(0, 10)) : list);
            }
            this.top = fresh;
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning("casino top: " + exception.getMessage());
        }
    }

    private String nameOf(UUID uuid) {
        String name = this.plugin.service().nameOf(uuid);
        return name == null ? uuid.toString().substring(0, 8) : name;
    }

    @Override
    public void join(Player player) {
        if (this.enabled) {
            for (CasinoGame game : this.games.values()) {
                game.join(player);
            }
        }
    }

    public void shutdown() {
        for (CasinoGame game : this.games.values()) {
            try {
                game.shutdown();
            } catch (RuntimeException exception) {
                this.plugin.getLogger().warning("casino " + game.id + " shutdown: " + exception.getMessage());
            }
        }
    }

    // ------------------------------------------------------------------ slot machines on blocks

    @org.bukkit.event.EventHandler(ignoreCancelled = false)
    public void onSlotInteract(org.bukkit.event.player.PlayerInteractEvent event) {
        if (!this.enabled || event.getClickedBlock() == null || event.getHand() != org.bukkit.inventory.EquipmentSlot.HAND
                || event.getAction() != org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        CasinoSlots slots = (CasinoSlots) this.games.get("slots");
        if (slots.machines.isEmpty() || slots.at(event.getClickedBlock()) == null) {
            return;
        }
        event.setCancelled(true);
        Player player = event.getPlayer();
        String map = slots.mapOf(slots.at(event.getClickedBlock()));
        this.plugin.tasks().player(player, () -> this.open(player, map == null ? "slots" : "slots:" + map));
    }

    @org.bukkit.event.EventHandler(ignoreCancelled = true)
    public void onSlotBreak(org.bukkit.event.block.BlockBreakEvent event) {
        CasinoSlots slots = (CasinoSlots) this.games.get("slots");
        if (!slots.machines.isEmpty() && slots.at(event.getBlock()) != null) {
            event.setCancelled(true);
            this.say(event.getPlayer(), "slots-protected", "%id%", slots.at(event.getBlock()));
        }
    }

    // ------------------------------------------------------------------ menu

    /**
     * Открыть казино снаружи (команда, голограмма, кнопка, NPC): «игра», «игра:карта», «menu:карта» или пусто.
     * С картой ставки и выигрыши идут на неё, даже если игрок в хабе; без карты — карта, где игрок стоит.
     * Open the casino from outside: "game", "game:map", "menu:map" or empty. With a map, bets and wins go to that map.
     */
    public boolean open(Player player, String raw) {
        String id = raw == null ? "" : raw.trim();
        String map = null;
        int colon = id.indexOf(':');
        if (colon >= 0) {
            map = id.substring(colon + 1).trim();
            id = id.substring(0, colon).trim();
        }
        if (!id.isEmpty() && !id.equalsIgnoreCase("menu") && this.game(id) == null) {
            return false;
        }
        if (map != null && !map.isEmpty()) {
            String group = this.plugin.service().groups().resolve(map);
            if (group == null) {
                List<String> names = new ArrayList<>();
                for (String name : this.plugin.service().groups().names()) {
                    names.add(name.endsWith("_group") ? name.substring(0, name.length() - 6) : name);
                }
                this.say(player, "unknown-map", "%input%", map, "%maps%", String.join(", ", names));
                return true;
            }
            this.setPlayGroup(player.getUniqueId(), group);
        } else {
            this.setPlayGroup(player.getUniqueId(), null);
        }
        if (id.isEmpty() || id.equalsIgnoreCase("menu")) {
            this.openMenu(player);
            return true;
        }
        this.openGame(player, id);
        return true;
    }

    /** Открыть игру, не меняя выбранную карту (из меню казино). / Open a game keeping the chosen map. */
    boolean openGame(Player player, String id) {
        CasinoGame game = this.game(id);
        if (game == null) {
            return false;
        }
        if (!this.checkMap(player)) {
            return true;
        }
        if (!this.enabled || !game.enabled()) {
            this.say(player, "casino-game-off", "%game%", game.name(player));
            return true;
        }
        if (!game.allowed(player)) {
            this.say(player, "no-permission");
            return true;
        }
        game.open(player);
        return true;
    }

    public void openMenu(Player player) {
        if (!this.enabled) {
            this.say(player, "feature-disabled");
            return;
        }
        if (!this.checkMap(player)) {
            return;
        }
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            Map<String, Integer> left = new LinkedHashMap<>();
            Map<String, Stats> stats = new LinkedHashMap<>();
            for (CasinoGame game : this.games.values()) {
                left.put(game.id, game.playsLeft(uuid));
                stats.put(game.id, this.stats(uuid, game.id));
            }
            this.plugin.tasks().player(player, () -> this.showMenu(player, left, stats));
        });
    }

    private static final int[] SLOTS = {10, 11, 12, 14, 15, 16, 28, 30, 32, 34};

    private void showMenu(Player player, Map<String, Integer> left, Map<String, Stats> stats) {
        Menu menu = new Menu(5, this.text(player, "casino-menu-title"));
        ItemStackFill.fill(menu, 5);
        int index = 0;
        for (CasinoGame game : this.games.values()) {
            List<String> lore = new ArrayList<>();
            for (String line : this.text(player, "casino-desc-" + game.id).split("\n")) {
                lore.add(line);
            }
            lore.add("");
            Currency currency = game.currency();
            lore.add(this.text(player, "casino-menu-bets", "%min%", currency.format(game.min()),
                    "%max%", game.max().signum() > 0 ? currency.format(game.max()) : "∞"));
            int playsLeft = left.getOrDefault(game.id, -1);
            if (game.house()) {
                lore.add(playsLeft < 0 ? this.text(player, "casino-menu-unlimited")
                        : this.text(player, "casino-menu-plays", "%left%", String.valueOf(playsLeft), "%max%", String.valueOf(game.dailyPlays())));
            }
            Stats s = stats.getOrDefault(game.id, Stats.EMPTY);
            lore.add(this.text(player, "casino-menu-stats", "%played%", String.valueOf(s.played()), "%won%", String.valueOf(s.won()),
                    "%profit%", currency.format(s.profit())));
            lore.add("");
            boolean on = game.enabled() && game.allowed(player);
            lore.add(this.text(player, on ? "casino-menu-click" : "casino-menu-off"));
            Material icon = on ? game.icon() : Material.GRAY_DYE;
            String gameId = game.id;
            menu.set(SLOTS[index++], Menu.item(icon, game.name(player), lore), click -> {
                if (on) {
                    this.plugin.tasks().player(click.player(), () -> this.openGame(click.player(), gameId));
                }
            });
        }
        Stats total = Stats.EMPTY;
        for (Stats s : stats.values()) {
            total = total.add(s);
        }
        Currency primary = this.plugin.service().currencyManager().primary();
        String playing = this.effectiveGroup(player.getUniqueId());
        menu.set(4, Menu.item(Material.MAP, this.text(player, "casino-menu-map", "%map%", this.plugin.groupDisplayName(playing, player)),
                List.of(this.text(player, "casino-menu-map-hint"))), null);
        menu.set(40, Menu.head(player.getUniqueId(), this.text(player, "casino-menu-you"),
                List.of(this.text(player, "casino-menu-stats", "%played%", String.valueOf(total.played()), "%won%", String.valueOf(total.won()),
                        "%profit%", primary.format(total.profit())))), null);
        menu.open(player);
    }

    /** Серое стекло по краям меню. / Grey glass around the menu. */
    static final class ItemStackFill {
        private ItemStackFill() {
        }

        static void fill(Menu menu, int rows) {
            var glass = Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of());
            for (int i = 0; i < rows * 9; i++) {
                int col = i % 9;
                int row = i / 9;
                if (row == 0 || row == rows - 1 || col == 0 || col == 8) {
                    menu.set(i, glass, null);
                }
            }
        }
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        Casino casino = this;
        List<BaseCommand> commands = new ArrayList<>();
        commands.add(new BaseCommand(this.plugin, this.commandName("casino"), this.commandAliases(List.of()), "ibeconomy.casino") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length > 0 && args[0].equalsIgnoreCase("stats")) {
                    casino.showStats(player, args.length > 1 ? args[1] : null);
                    return;
                }
                if (args.length > 0 && casino.game(args[0]) != null) {
                    casino.open(player, args[0] + (args.length > 1 ? ":" + args[1] : ""));
                    return;
                }
                casino.open(player, args.length > 0 ? "menu:" + args[0] : "");
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    List<String> out = new ArrayList<>(casino.gameIds());
                    out.add("stats");
                    return out;
                }
                if (args.length == 2 && !args[0].equalsIgnoreCase("stats")) {
                    return new ArrayList<>(casino.plugin.service().groups().names());
                }
                return args.length == 2 && args[0].equalsIgnoreCase("stats") ? players() : List.of();
            }
        });
        for (CasinoGame game : this.games.values()) {
            commands.addAll(game.commands());
        }
        return commands;
    }

    void showStats(Player viewer, String targetName) {
        OfflinePlayer target = targetName == null ? viewer : Bukkit.getOfflinePlayer(this.plugin.service().named(targetName).uuid());
        String name = target.getName() == null ? String.valueOf(targetName) : target.getName();
        UUID uuid = target.getUniqueId();
        this.plugin.tasks().async(() -> {
            List<Object[]> lines = new ArrayList<>();
            for (CasinoGame game : this.games.values()) {
                Stats s = this.stats(uuid, game.id);
                if (s.played() > 0) {
                    lines.add(new Object[] {game, s});
                }
            }
            this.plugin.tasks().player(viewer, () -> {
                this.say(viewer, "casino-stats-header", "%player%", name);
                if (lines.isEmpty()) {
                    this.sayRaw(viewer, "casino-stats-none");
                }
                for (Object[] line : lines) {
                    CasinoGame game = (CasinoGame) line[0];
                    Stats s = (Stats) line[1];
                    this.sayRaw(viewer, "casino-stats-line", "%game%", game.name(viewer), "%played%", String.valueOf(s.played()),
                            "%won%", String.valueOf(s.won()), "%lost%", String.valueOf(s.lost()), "%profit%", game.currency().format(s.profit()));
                }
            });
        });
    }

    // ------------------------------------------------------------------ placeholders

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        String base = unstyled(params);
        for (CasinoGame game : this.games.values()) {
            String value = game.placeholder(player, params);
            if (value != null) {
                return value;
            }
        }
        if (base.startsWith("casino_top_map_")) {
            // casino_top_map_<map|all>_<n>_name|value: топ одной карты (all — все карты) / one map's top (all — every map)
            String rest = base.substring("casino_top_map_".length());
            int last = rest.lastIndexOf('_');
            int prev = last <= 0 ? -1 : rest.lastIndexOf('_', last - 1);
            if (prev <= 0) {
                return null;
            }
            String map = rest.substring(0, prev);
            int place = (int) number(rest.substring(prev + 1, last), 0);
            String field = rest.substring(last + 1);
            Currency currency = this.plugin.service().currencyManager().primary();
            List<Map.Entry<String, BigDecimal>> list;
            if (map.equals("all")) {
                list = this.top.getOrDefault("all", List.of());
            } else {
                String group = this.plugin.service().groups().resolve(map);
                list = this.top.getOrDefault("map:" + currency.storageGroup(group == null ? map : group), List.of());
            }
            Map.Entry<String, BigDecimal> entry = place >= 1 && place <= list.size() ? list.get(place - 1) : null;
            if (field.equals("name")) {
                return entry == null ? "-" : entry.getKey();
            }
            return field.equals("value") ? (entry == null ? "-" : style(currency, entry.getValue(), params)) : null;
        }
        if (base.startsWith("casino_top_")) {
            // casino_top_<game|all>_<n>_name|value
            String[] parts = base.substring("casino_top_".length()).split("_");
            if (parts.length == 3) {
                List<Map.Entry<String, BigDecimal>> list = this.top.getOrDefault(parts[0], List.of());
                int place = (int) number(parts[1], 0);
                Map.Entry<String, BigDecimal> entry = place >= 1 && place <= list.size() ? list.get(place - 1) : null;
                CasinoGame game = this.games.get(parts[0]);
                Currency currency = game == null ? this.plugin.service().currencyManager().primary() : game.currency();
                if (parts[2].equals("name")) {
                    return entry == null ? "-" : entry.getKey();
                }
                if (parts[2].equals("value")) {
                    return entry == null ? "-" : style(currency, entry.getValue(), params);
                }
            }
            return null;
        }
        if (player == null || !base.startsWith("casino_")) {
            return null;
        }
        // casino_<field> (все игры) или casino_<game>_<field> / all games or one game
        String rest = base.substring("casino_".length());
        CasinoGame game = null;
        for (CasinoGame candidate : this.games.values()) {
            if (rest.startsWith(candidate.id + "_")) {
                game = candidate;
                rest = rest.substring(candidate.id.length() + 1);
                break;
            }
        }
        UUID uuid = player.getUniqueId();
        if (rest.equals("plays_left")) {
            if (game == null) {
                return null;
            }
            int left = game.playsLeft(uuid);
            return left < 0 ? "∞" : String.valueOf(left);
        }
        if (rest.equals("loss_left")) {
            BigDecimal limit = this.dailyLossLimit();
            Currency currency = game == null ? this.plugin.service().currencyManager().primary() : game.currency();
            return limit.signum() <= 0 ? "∞" : style(currency, limit.subtract(this.lostToday(uuid, currency)).max(BigDecimal.ZERO), params);
        }
        Stats s = this.stats(uuid, game == null ? null : game.id);
        Currency currency = game == null ? this.plugin.service().currencyManager().primary() : game.currency();
        return switch (rest) {
            case "played" -> String.valueOf(s.played());
            case "won" -> String.valueOf(s.won());
            case "lost" -> String.valueOf(s.lost());
            case "wagered" -> style(currency, s.wagered(), params);
            case "profit" -> style(currency, s.profit(), params);
            case "winrate" -> s.played() == 0 ? "0" : String.valueOf(Math.round(s.won() * 100.0 / s.played()));
            default -> null;
        };
    }

    /** Карта для плейсхолдера раунда: суффикс _<карта> или карта игрока. / The map for a round placeholder. */
    String mapOf(OfflinePlayer player, String suffix, Currency currency) {
        if (suffix != null && !suffix.isBlank()) {
            String resolved = this.plugin.service().groups().resolve(suffix);
            return currency.storageGroup(resolved == null ? suffix : resolved);
        }
        if (player != null) {
            return currency.storageGroup(this.effectiveGroup(player.getUniqueId()));
        }
        return null;
    }

    static String colorize(String text) {
        return Text.color(text);
    }
}

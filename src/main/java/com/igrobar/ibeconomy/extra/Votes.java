package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

/**
 * 1.5.0: награды за голоса на сайтах мониторинга (через Votifier / NuVotifier): деньги, команды (ключи), серия дней подряд
 * и общая цель сервера. Игрок не в сети — награда ждёт его.
 * 1.5.0: rewards for votes on server lists (through Votifier / NuVotifier): money, commands (keys), a daily streak and a
 * shared server goal. An offline player's reward waits for them.
 */
public final class Votes extends Feature {
    private static final String EVENT = "com.vexsoftware.votifier.model.VotifierEvent";
    private final Map<String, Long> recent = new ConcurrentHashMap<>();
    private boolean hooked;
    /** Кэш плейсхолдера «общая цель». / Cache for the shared goal placeholder. */
    private volatile int party = -1;

    public Votes(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "votes";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Подключиться к Votifier (после запуска всех плагинов). / Hook into Votifier (after every plugin has started). */
    @SuppressWarnings("unchecked")
    void hook() {
        if (this.hooked) {
            return;
        }
        for (String name : List.of("Votifier", "NuVotifier", "VotifierPlus")) {
            var votifier = Bukkit.getPluginManager().getPlugin(name);
            if (votifier == null) {
                continue;
            }
            try {
                Class<? extends Event> type = (Class<? extends Event>) Class.forName(EVENT, true, votifier.getClass().getClassLoader());
                Bukkit.getPluginManager().registerEvent(type, new Listener() {
                }, EventPriority.NORMAL, (listener, event) -> {
                    if (type.isInstance(event)) {
                        this.onVote(event);
                    }
                }, this.plugin);
                this.hooked = true;
                this.plugin.getLogger().info("Votes: connected to " + name);
                return;
            } catch (ReflectiveOperationException | LinkageError exception) {
                this.plugin.getLogger().warning("Votes: could not connect to " + name + ": " + exception);
            }
        }
    }

    /** Есть за что голосовать: стоит Votifier или вписаны сайты — иначе кнопка в меню не нужна. / There is something to vote on. */
    boolean ready() {
        return this.hooked || !this.config.getMapList("sites").isEmpty();
    }

    private void onVote(Object event) {
        if (!this.enabled) {
            return;
        }
        try {
            Object vote = event.getClass().getMethod("getVote").invoke(event);
            String name = String.valueOf(vote.getClass().getMethod("getUsername").invoke(vote)).trim();
            String service = String.valueOf(vote.getClass().getMethod("getServiceName").invoke(vote));
            this.vote(name, service);
        } catch (ReflectiveOperationException exception) {
            this.plugin.getLogger().log(Level.WARNING, "Votes: a vote could not be read", exception);
        }
    }

    /** Новый голос. / A new vote. */
    void vote(String name, String service) {
        if (!name.matches("[A-Za-z0-9_.*-]{1,32}")) {
            return;
        }
        long now = System.currentTimeMillis();
        long gap = Math.max(0, this.config.getLong("same-site-seconds", 60)) * 1000L;
        this.recent.values().removeIf(time -> now - time > 3_600_000L);
        Long last = this.recent.put(name.toLowerCase(Locale.ROOT) + "|" + service, now);
        if (last != null && now - last < gap) {
            return; // сайт прислал один голос дважды / the site sent one vote twice
        }
        this.plugin.tasks().async(() -> {
            EcoService.OfflineTarget target = this.plugin.service().find(name);
            if (target == null) {
                this.plugin.getLogger().info("Votes: " + name + " voted on " + service + " but never joined the server");
                return;
            }
            Player online = Bukkit.getPlayer(target.uuid());
            synchronized (this) {
                if (online == null) {
                    long waiting = number(this.data(target.uuid(), "vote_pending"), 0) + 1;
                    this.data(target.uuid(), "vote_pending", String.valueOf(Math.min(waiting, Math.max(1, this.config.getInt("max-pending", 30)))));
                    if (this.network() != null) {
                        this.network().action("vote", target.uuid()); // игрок может быть на другом сервере / the player may be on another server
                    }
                } else {
                    this.reward(online, 1);
                }
                this.addParty();
            }
            if (this.config.getBoolean("announce", true)) {
                this.sayMap(null, "vote-announce", "%player%", target.name(), "%label%", this.commandName("vote"));
            }
        });
    }

    private static final String TOTAL = "vote_total";
    private static final String STREAK = "vote_streak";

    /** Серия: «день;дней подряд». / The streak: "day;days in a row". */
    static int streak(String stored, LocalDate today) {
        if (stored == null || !stored.contains(";")) {
            return 1;
        }
        try {
            LocalDate day = LocalDate.parse(stored.substring(0, stored.indexOf(';')));
            int streak = Integer.parseInt(stored.substring(stored.indexOf(';') + 1));
            return day.equals(today) ? streak : day.equals(today.minusDays(1)) ? streak + 1 : 1;
        } catch (RuntimeException exception) {
            return 1;
        }
    }

    /** Выдать награду за голоса (фон, под замком). / Give the reward for votes (background, under the lock). */
    private void reward(Player player, int votes) {
        UUID uuid = player.getUniqueId();
        long total = number(this.data(uuid, TOTAL), 0) + votes;
        this.data(uuid, TOTAL, String.valueOf(total));
        String stored = this.data(uuid, STREAK);
        int days = streak(stored, LocalDate.now());
        boolean newDay = stored == null || !stored.startsWith(LocalDate.now() + ";");
        this.data(uuid, STREAK, LocalDate.now() + ";" + days);
        for (int i = 0; i < votes; i++) {
            this.give(player, this.config, "");
        }
        ConfigurationSection streaks = this.config.getConfigurationSection("streak");
        if (newDay && streaks != null) {
            for (String key : streaks.getKeys(false)) {
                if (number(key, -1) == days && streaks.isConfigurationSection(key)) {
                    this.send(player, "vote-streak", "%days%", String.valueOf(days));
                    this.give(player, streaks.getConfigurationSection(key), " streak");
                }
            }
        }
        this.send(player, "vote-thanks", "%total%", String.valueOf(total), "%days%", String.valueOf(days));
    }

    private void give(Player player, ConfigurationSection section, String note) {
        BigDecimal money = this.money(section, "money", "0");
        Currency currency = this.currency(section.getString("currency", ""));
        if (money.signum() > 0) {
            BigDecimal amount = currency.scale(money);
            String group = currency.storageGroup(this.payGroup(player));
            if (this.accounts().deposit(player.getUniqueId(), currency, group, amount, TxType.VOTE, "vote", null, "vote" + note).success()) {
                this.send(player, "vote-money", "%amount%", currency.format(amount));
            }
        }
        for (String command : section.getStringList("commands")) {
            String line = command.replace("%player%", player.getName());
            this.plugin.tasks().global(() -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), line));
        }
    }

    /** Карта для денег: где игрок стоит; в хабе — reward-map или первая игровая. / The map for the money. */
    private String payGroup(Player player) {
        String here = this.group(player.getUniqueId());
        if (!this.plugin.noIncome(this.currency(), this.currency().storageGroup(here))) {
            return here;
        }
        String wanted = MapPick.resolve(this.plugin, this.config.getString("hub-reward-map", ""));
        return wanted != null ? wanted : this.realMaps().stream()
                .filter(map -> !this.plugin.noIncome(this.currency(), this.currency().storageGroup(map))).findFirst().orElse(here);
    }

    private int partyGoal() {
        return this.config.getInt("party.votes", 50);
    }

    private int party() {
        if (this.party < 0 || this.network() != null) {
            try {
                this.party = (int) number(this.storage().getMeta("votes.party"), 0);
            } catch (SQLException exception) {
                return 0;
            }
        }
        return this.party;
    }

    private void addParty() {
        if (!this.config.getBoolean("party.enabled", true) || this.partyGoal() <= 0) {
            return;
        }
        boolean reached;
        try {
            // счётчик общий для сети: каждый голос прибавляется, вечеринку начинает ровно один сервер
            // the counter is shared by the network: every vote adds up and exactly one server starts the party
            int count = this.storage().addMeta("votes.party", BigDecimal.ONE).intValue();
            reached = count >= this.partyGoal() && this.storage().swapMeta("votes.party", String.valueOf(count), "0");
            this.party = reached ? 0 : count;
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("votes: " + exception.getMessage());
            return;
        }
        if (reached) {
            if (this.network() != null) {
                this.network().action("vote-party");
            }
            this.party0();
        }
    }

    @Override
    protected void reloaded() {
        if (this.network() != null) {
            this.network().onAction("vote-party", values -> this.party0());
            this.network().onAction("vote", values -> {
                Player player = values.length == 0 ? null : Bukkit.getPlayer(UUID.fromString(values[0]));
                if (player != null && this.enabled) {
                    this.join(player);
                }
            });
        }
    }

    /** Награда вечеринки игрокам этого сервера. / The party reward for this server's players. */
    private void party0() {
        if (this.enabled && this.config.getBoolean("party.enabled", true)) {
            ConfigurationSection section = this.config.getConfigurationSection("party");
            for (Player player : Bukkit.getOnlinePlayers()) {
                this.send(player, "vote-party", "%votes%", String.valueOf(this.partyGoal()));
                this.give(player, section, " party");
            }
        }
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().playerLater(player, () -> this.plugin.tasks().async(() -> {
            synchronized (this) {
                int waiting = (int) number(this.data(player.getUniqueId(), "vote_pending"), 0);
                if (waiting > 0 && player.isOnline()) {
                    this.data(player.getUniqueId(), "vote_pending", null);
                    this.reward(player, waiting);
                }
            }
        }), 60L);
    }

    // ------------------------------------------------------------------ command and placeholders

    void show(Player player) {
        this.plugin.tasks().async(() -> {
            long total = number(this.data(player.getUniqueId(), TOTAL), 0);
            String stored = this.data(player.getUniqueId(), STREAK);
            this.send(player, "vote-header", "%total%", String.valueOf(total), "%days%", String.valueOf(this.currentStreak(stored)));
            List<Map<?, ?>> sites = this.config.getMapList("sites");
            if (sites.isEmpty()) {
                this.raw(player, "vote-no-sites");
            }
            for (Map<?, ?> site : sites) {
                String url = String.valueOf(site.get("url"));
                TextComponent line = new TextComponent(TextComponent.fromLegacyText(this.plugin.lang().get(player, "vote-site",
                        "%name%", Text.color(String.valueOf(site.get("name"))))));
                if (url.startsWith("http://") || url.startsWith("https://")) {
                    line.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, url));
                }
                player.spigot().sendMessage(line);
            }
            if (this.config.getBoolean("party.enabled", true) && this.partyGoal() > 0) {
                this.raw(player, "vote-party-line", "%votes%", String.valueOf(this.party()), "%goal%", String.valueOf(this.partyGoal()));
            }
        });
    }

    /** Серия на сегодня: пропущен день — ноль. / The streak as of today: a missed day — zero. */
    private int currentStreak(String stored) {
        if (stored == null || stored.compareTo(LocalDate.now().minusDays(1).toString()) < 0) {
            return 0;
        }
        return (int) number(stored.substring(stored.indexOf(';') + 1), 0);
    }

    @Override
    public List<BaseCommand> commands() {
        if (Bukkit.getPluginManager().getPlugin("VotingPlugin") != null) {
            return List.of(); // у него своя /vote / it has its own /vote
        }
        Votes votes = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("vote"), this.commandAliases(List.of()), "ibeconomy.vote") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length > 0 && args[0].equalsIgnoreCase("top")) {
                    this.async(() -> votes.top(sender));
                    return;
                }
                if (args.length > 0 && args[0].equalsIgnoreCase("test")) {
                    if (!sender.hasPermission("ibeconomy.vote.admin")) {
                        this.send(sender, "no-permission");
                        return;
                    }
                    String name = args.length > 1 ? args[1] : sender.getName();
                    votes.vote(name, "test-" + System.nanoTime());
                    this.send(sender, "vote-test", "%player%", name);
                    return;
                }
                if (sender instanceof Player player) {
                    votes.show(player);
                } else {
                    this.send(sender, "players-only");
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? sender.hasPermission("ibeconomy.vote.admin") ? List.of("top", "test") : List.of("top")
                        : args.length == 2 && args[0].equalsIgnoreCase("test") ? null : List.of();
            }
        });
    }

    private void top(CommandSender sender) {
        try {
            List<Map.Entry<UUID, String>> rows = new ArrayList<>(this.storage().allData(TOTAL).entrySet());
            rows.sort((a, b) -> Long.compare(number(b.getValue(), 0), number(a.getValue(), 0)));
            this.send(sender, "vote-top");
            int place = 0;
            for (Map.Entry<UUID, String> row : rows.subList(0, Math.min(10, rows.size()))) {
                this.raw(sender, "vote-top-line", "%place%", String.valueOf(++place), "%player%", Signs.name(row.getKey()), "%votes%", row.getValue());
            }
        } catch (SQLException exception) {
            this.send(sender, "error", "%error%", exception.getMessage());
        }
    }

    /** %ibeco_votes_total%, _streak, _party, _party_goal, _party_left. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        return switch (params) {
            case "votes_total" -> player == null ? "0" : String.valueOf(number(this.data(player.getUniqueId(), TOTAL), 0));
            case "votes_streak" -> player == null ? "0" : String.valueOf(this.currentStreak(this.data(player.getUniqueId(), STREAK)));
            case "votes_party" -> String.valueOf(this.party());
            case "votes_party_goal" -> String.valueOf(this.partyGoal());
            case "votes_party_left" -> String.valueOf(Math.max(0, this.partyGoal() - this.party()));
            default -> null;
        };
    }
}

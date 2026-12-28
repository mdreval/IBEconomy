package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.IsoFields;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Задания (1.4.0): каждый день и каждую неделю игрок получает несколько заданий из пула (продать на сумму, добыть руду,
 * убить мобов, открыть кейсы, торговать на аукционе, играть в казино, забрать /daily). Награда — деньги (на карте, где
 * выполнено), команды и опыт сезонного пропуска. На картах из disabled-maps (хаб) прогресс не идёт.
 * Quests (1.4.0): every day and week a player gets a few quests from the pool. Reward — money (on the map where it was
 * done), commands and season pass XP. No progress on disabled-maps (the hub).
 */
public final class Quests extends Feature {
    /** Задание из пула. / A pool quest. */
    record Quest(String id, String period, String type, String filter, long target, String name, Material icon, List<String> maps,
                 BigDecimal money, String currency, List<String> commands, long xp) {
    }

    /** Состояние игрока за период: id → прогресс; claimed — уже выдано. / Player state for a period. */
    static final class State {
        String period = "";
        final Map<String, Long> progress = new LinkedHashMap<>();
        final java.util.Set<String> done = new java.util.LinkedHashSet<>();
    }

    private final Map<String, Quest> pool = new LinkedHashMap<>();
    private final Map<String, State> cache = new ConcurrentHashMap<>();

    public Quests(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.cache.keySet().removeIf(key -> key.startsWith(uuid + ":"));
    }

    @Override
    protected String path() {
        return "quests";
    }

    @Override
    protected void reloaded() {
        this.pool.clear();
        this.cache.clear();
        ConfigurationSection section = this.config.getConfigurationSection("pool");
        if (section == null) {
            return;
        }
        for (String id : section.getKeys(false)) {
            ConfigurationSection q = section.getConfigurationSection(id);
            if (q == null) {
                continue;
            }
            BigDecimal money = Money.parse(q.getString("reward.money", "0"));
            this.pool.put(id, new Quest(id, q.getString("period", "daily").toLowerCase(Locale.ROOT), q.getString("type", "sell-money").toLowerCase(Locale.ROOT),
                    q.getString("filter", "").toUpperCase(Locale.ROOT), Math.max(1, q.getLong("target", 1)), q.getString("name", id),
                    Menu.material(q.getString("icon"), Material.PAPER), q.getStringList("maps"), money == null ? BigDecimal.ZERO : money,
                    q.getString("reward.currency", ""), q.getStringList("reward.commands"), q.getLong("reward.xp", 0)));
        }
    }

    static String periodId(String period, LocalDate date) {
        return period.equals("weekly") ? date.get(IsoFields.WEEK_BASED_YEAR) + "-W" + date.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR) : date.toString();
    }

    /**
     * Задания игрока на период: count штук из пула, одинаковые весь период (случай от игрока и периода).
     * The player's quests for a period: count from the pool, the same for the whole period (seeded by player and period).
     */
    List<Quest> assigned(UUID uuid, String period, String group) {
        List<Quest> candidates = new ArrayList<>();
        for (Quest quest : this.pool.values()) {
            // у каждой карты свой набор: задание с maps выпадает только на этих картах
            // every map has its own set: a quest with maps is only given on those maps
            if (quest.period().equals(period) && (quest.maps().isEmpty() || this.onMap(quest.maps(), group))) {
                candidates.add(quest);
            }
        }
        int count = this.config.getInt(period + "-count", period.equals("weekly") ? 2 : 3);
        String id = periodId(period, LocalDate.now());
        java.util.Collections.shuffle(candidates, new Random((uuid.toString() + id + group.toLowerCase(Locale.ROOT)).hashCode()));
        return candidates.subList(0, Math.min(count, candidates.size()));
    }

    /** Карты с заданиями: maps (пусто — все), без disabled-maps. / The maps with quests. */
    List<String> questMaps() {
        return MapPick.maps(this.plugin, this.list("maps"), this.list("disabled-maps"));
    }

    static String dataKey(String period, String group) {
        return "quests_" + period + "_" + group.toLowerCase(Locale.ROOT);
    }

    private State state(UUID uuid, String period, String group) {
        String id = periodId(period, LocalDate.now());
        String key = uuid + ":" + period + ":" + group.toLowerCase(Locale.ROOT);
        State state = this.cache.get(key);
        if (state != null && state.period.equals(id)) {
            return state;
        }
        state = decode(this.data(uuid, dataKey(period, group)), id);
        this.cache.put(key, state);
        return state;
    }

    /** "период;id=число;id=число|done1,done2". / The stored form. */
    static State decode(String raw, String period) {
        State state = new State();
        state.period = period;
        if (raw == null || raw.isBlank()) {
            return state;
        }
        String[] halves = raw.split("\\|", 2);
        String[] parts = halves[0].split(";");
        if (!parts[0].equals(period)) {
            return state; // прошлый период — начинаем заново / a past period — start over
        }
        for (int i = 1; i < parts.length; i++) {
            String[] kv = parts[i].split("=", 2);
            if (kv.length == 2) {
                state.progress.put(kv[0], number(kv[1], 0));
            }
        }
        if (halves.length > 1 && !halves[1].isBlank()) {
            state.done.addAll(List.of(halves[1].split(",")));
        }
        return state;
    }

    static String encode(State state) {
        StringBuilder out = new StringBuilder(state.period);
        state.progress.forEach((id, value) -> out.append(';').append(id).append('=').append(value));
        out.append('|').append(String.join(",", state.done));
        return out.toString();
    }

    /**
     * Прогресс: тип (sell-money, mine, kill, case-open, auction-sell, auction-buy, casino-play, daily), деталь (материал,
     * моб) и количество. Вызывать в фоне. / Progress: type, detail (material, mob) and amount. Call in the background.
     */
    public void progress(UUID uuid, String type, String detail, long amount) {
        // 1.5.1: те же события считают достижения (и когда задания выключены) / achievements count the same events (even with quests off)
        this.plugin.extras().achievements().progress(uuid, type, detail, amount);
        this.plugin.extras().clanSystem().event(uuid, this.plugin.service().groupOf(uuid), type, amount); // 1.5.2: опыт клана / clan XP
        this.plugin.extras().newbiePath().progress(uuid, type, detail, amount); // 1.5.7
        if (!this.enabled || amount <= 0) {
            return;
        }
        String group = this.plugin.service().groupOf(uuid);
        if (!MapPick.contains(this.questMaps(), group)) {
            return;
        }
        for (String period : List.of("daily", "weekly")) {
            List<Quest> quests = this.assigned(uuid, period, group);
            boolean changed = false;
            State state;
            synchronized (this) {
                state = this.state(uuid, period, group);
                for (Quest quest : quests) {
                    if (!quest.type().equals(type) || state.done.contains(quest.id())) {
                        continue;
                    }
                    if (!quest.filter().isEmpty() && (detail == null || !detail.toUpperCase(Locale.ROOT).contains(quest.filter()))) {
                        continue;
                    }
                    if (!quest.maps().isEmpty() && !this.onMap(quest.maps(), group)) {
                        continue;
                    }
                    long now = Math.min(quest.target(), state.progress.getOrDefault(quest.id(), 0L) + amount);
                    state.progress.put(quest.id(), now);
                    changed = true;
                    if (now >= quest.target()) {
                        state.done.add(quest.id());
                        this.complete(uuid, quest, group);
                    }
                }
                if (changed) {
                    this.data(uuid, dataKey(period, group), encode(state));
                }
            }
        }
    }

    private void complete(UUID uuid, Quest quest, String group) {
        this.plugin.tasks().async(() -> this.plugin.extras().achievements().progress(uuid, "quest", quest.id(), 1));
        this.plugin.extras().clanSystem().event(uuid, group, "quest", 1);
        PlayerStats.add(this.plugin, "quests", uuid, group); // для топа заданий карты / for the map's quest top
        Player player = Bukkit.getPlayer(uuid);
        String name = player == null ? "?" : this.localize(quest.name(), player);
        if (quest.money().signum() > 0) {
            Currency currency = this.currency(quest.currency().isBlank() ? null : quest.currency());
            UsageStats.touch("Quests and pass");
            this.accounts().deposit(uuid, currency, currency.storageGroup(group), quest.money(), TxType.QUEST, "quests", null, "quest " + quest.id());
        }
        if (!quest.commands().isEmpty() && player != null) {
            String playerName = player.getName();
            this.plugin.tasks().global(() -> {
                for (String command : quest.commands()) {
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command.replace("%player%", playerName).replace("%uuid%", uuid.toString()));
                }
            });
        }
        if (quest.xp() > 0 && this.plugin.extras().pass() != null) {
            // ивент «опыт заданий ×N» / a "quest XP ×N" event
            long xp = Math.round(quest.xp() * this.plugin.extras().events().questXpMultiplier(group));
            this.plugin.extras().pass().addXp(uuid, xp, group);
        }
        if (player != null) {
            this.send(player, "q-done", "%quest%", name, "%reward%", this.rewardText(quest, player));
        }
        this.plugin.audit((player == null ? uuid.toString() : player.getName()) + " completed quest " + quest.id());
    }

    String rewardText(Quest quest, Player player) {
        List<String> parts = new ArrayList<>();
        if (quest.money().signum() > 0) {
            parts.add(this.currency(quest.currency().isBlank() ? null : quest.currency()).format(quest.money()));
        }
        if (quest.xp() > 0) {
            parts.add(this.plugin.lang().get(player, "q-xp", "%xp%", String.valueOf(quest.xp())));
        }
        if (!quest.commands().isEmpty()) {
            parts.add(this.plugin.lang().get(player, "q-bonus"));
        }
        return parts.isEmpty() ? "-" : String.join("&7, &f", parts);
    }

    String localize(String text, Player player) {
        String language = this.plugin.lang().languageOf(player);
        return Text.color(Traders.translate(text, key -> this.plugin.lang().raw(language, key)));
    }

    // ------------------------------------------------------------------ menu

    @Override
    public List<BaseCommand> commands() {
        Quests quests = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("quests"), this.commandAliases(List.of("tasks")), "ibeconomy.quests") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                quests.open(player, args.length >= 1 ? args[0] : null);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> out = new ArrayList<>();
                if (args.length == 1) {
                    for (String map : quests.questMaps()) {
                        out.add(MapPick.shortName(map));
                    }
                }
                return out;
            }
        });
    }

    /**
     * Задания карты (null — карта игрока). В хабе — кнопки карт с заданиями. Задания засчитываются только на самой карте.
     * A map's quests (null — the player's map). In the hub — buttons of the maps with quests. Progress counts only on that map.
     */
    public void open(Player player, String map) {
        UUID uuid = player.getUniqueId();
        String group = map == null ? null : MapPick.resolve(this.plugin, map);
        if (group == null) {
            group = this.plugin.service().groupOf(uuid);
        }
        if (!MapPick.contains(this.questMaps(), group)) {
            this.send(player, "q-map-off", "%map%", this.plugin.groupDisplayName(group, player));
            MapPick.offer(this.plugin, player, this.questMaps(), m -> "/" + this.commandName("quests") + " " + m);
            return;
        }
        String finalGroup = group;
        this.plugin.tasks().async(() -> {
            Map<String, List<Quest>> lists = new LinkedHashMap<>();
            Map<String, State> states = new LinkedHashMap<>();
            for (String period : List.of("daily", "weekly")) {
                lists.put(period, this.assigned(uuid, period, finalGroup));
                synchronized (this) {
                    states.put(period, this.state(uuid, period, finalGroup));
                }
            }
            this.plugin.tasks().player(player, () -> this.show(player, finalGroup, lists, states));
        });
    }

    private void show(Player player, String group, Map<String, List<Quest>> lists, Map<String, State> states) {
        Menu menu = new Menu(4, this.plugin.lang().get(player, "q-title") + Text.color(" &8· ") + this.plugin.groupDisplayName(group, player));
        int row = 0;
        for (String period : List.of("daily", "weekly")) {
            int base = row * 18;
            long left = period.equals("weekly")
                    ? java.time.Duration.between(java.time.LocalDateTime.now(), LocalDate.now().with(java.time.DayOfWeek.MONDAY).plusWeeks(1).atStartOfDay()).toMillis()
                    : java.time.Duration.between(java.time.LocalDateTime.now(), LocalDate.now().plusDays(1).atStartOfDay()).toMillis();
            menu.set(base, Menu.item(period.equals("weekly") ? Material.CLOCK : Material.SUNFLOWER, this.plugin.lang().get(player, "q-" + period),
                    List.of(this.plugin.lang().get(player, "q-reset", "%time%", duration(left)))), click -> {
                    });
            int slot = base + 2;
            State state = states.get(period);
            for (Quest quest : lists.get(period)) {
                long value = state.progress.getOrDefault(quest.id(), 0L);
                boolean done = state.done.contains(quest.id());
                List<String> lore = new ArrayList<>();
                lore.add(this.plugin.lang().get(player, "q-progress", "%value%", String.valueOf(value), "%target%", String.valueOf(quest.target())));
                lore.add(Text.color(bar(value, quest.target())));
                lore.add(this.plugin.lang().get(player, "q-reward", "%reward%", this.rewardText(quest, player)));
                if (!quest.maps().isEmpty()) {
                    List<String> names = new ArrayList<>();
                    for (String map : quest.maps()) {
                        String resolved = this.plugin.service().groups().resolve(map);
                        names.add(this.plugin.groupDisplayName(resolved == null ? map : resolved, player));
                    }
                    lore.add(this.plugin.lang().get(player, "q-maps", "%maps%", String.join(", ", names)));
                }
                if (done) {
                    lore.add(this.plugin.lang().get(player, "q-completed"));
                }
                menu.set(slot++, Menu.item(done ? Material.LIME_DYE : quest.icon(), this.localize(quest.name(), player)
                        .replace("%target%", String.valueOf(quest.target())), lore), click -> {
                        });
            }
            row++;
        }
        if (this.plugin.extras().pass() != null && this.plugin.extras().pass().enabled()) {
            menu.set(35, Menu.item(Material.NETHER_STAR, this.plugin.lang().get(player, "q-open-pass"), List.of()),
                    click -> {
                        this.plugin.extras().mainMenu().cameFrom(click.player(), "act:quests:" + group);
                        this.plugin.extras().pass().open(click.player(), group, 0);
                    });
        }
        menu.open(player);
    }

    static String bar(long value, long target) {
        return ProgressBar.of(value, target);
    }

    // ------------------------------------------------------------------ placeholders

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("quests_") || player == null) {
            return null;
        }
        // quests_daily_done, quests_weekly_total, quests_map — карта игрока; с картой в конце (quests_daily_done_anarchy) — этой карты
        // the player's map; with a map suffix — that map
        String rest = params.substring(7);
        String kind;
        String mapArg = null;
        if (rest.startsWith("map")) {
            kind = "map";
            mapArg = rest.length() > 4 ? rest.substring(4) : null;
        } else {
            String[] parts = rest.split("_", 3);
            if (parts.length < 2 || !List.of("daily", "weekly").contains(parts[0]) || !List.of("done", "total").contains(parts[1])) {
                return null;
            }
            kind = parts[0] + "_" + parts[1];
            mapArg = parts.length == 3 ? parts[2] : null;
        }
        String group = MapPick.resolve(this.plugin, mapArg);
        if (group == null) {
            group = this.plugin.service().groupOf(player.getUniqueId());
        }
        if (kind.equals("map")) {
            return this.plugin.groupDisplayName(group);
        }
        if (!MapPick.contains(this.questMaps(), group)) {
            return "-";
        }
        String period = kind.startsWith("weekly") ? "weekly" : "daily";
        UUID uuid = player.getUniqueId();
        List<Quest> list = this.assigned(uuid, period, group);
        State state;
        synchronized (this) {
            state = this.state(uuid, period, group);
        }
        return kind.endsWith("_done") ? String.valueOf(list.stream().filter(q -> state.done.contains(q.id())).count()) : String.valueOf(list.size());
    }
}

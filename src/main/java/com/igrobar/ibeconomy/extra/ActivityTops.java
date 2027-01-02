package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

/**
 * 1.5.2: топ убийств и топ онлайна — у каждой карты свой, за день, неделю, с последнего вайпа и за всё время.
 * Накрутка не считается: та же жертва подряд, игроки с одного IP, время без движения, хаб.
 * 1.5.2: top kills and top playtime — every map has its own, for the day, the week, since the last wipe and all time.
 * Boosting doesn't count: the same victim again, players on one IP, time spent AFK, the hub.
 */
public final class ActivityTops extends Feature implements Listener {
    static final List<String> KINDS = List.of("kills", "online", "arena", "duels");
    static final List<String> PERIODS = List.of("day", "week", "wipe", "all");
    private static final long HOUR = 3_600_000L;
    private static final long FRESH = 20_000L;

    private record Cached(Object value, long at) {
    }

    private final Map<String, Long> victims = new ConcurrentHashMap<>();
    private final Map<String, Cached> cache = new ConcurrentHashMap<>();
    private long pruned;

    public ActivityTops(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "player-tops";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    boolean counts(String group) {
        return this.realMap(group) && !this.onMap(this.list("disabled-maps"), group);
    }

    List<String> maps() {
        return this.realMaps().stream().filter(this::counts).toList();
    }

    // ------------------------------------------------------------------ counting

    static long hour(long now) {
        return now - Math.floorMod(now, HOUR);
    }

    /** Записать (не в основном потоке). / Write down (off the main thread). */
    void add(String kind, String group, UUID uuid, long amount) {
        try {
            this.storage().addActivity(kind, group, hour(System.currentTimeMillis()), uuid, amount);
            if (!kind.equals("arena") && !kind.equals("duels")) { // убийство на арене уже пришло как обычное / an arena kill has come as a common one already
                this.plugin.extras().clanSystem().event(uuid, group, kind.equals("kills") ? "player-kill" : "online", amount);
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("player-tops: " + exception.getMessage());
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Player killer = victim.getKiller();
        if (killer == null) { // 1.6.2: вышел через несколько секунд после удара — убийство того, с кем дрался / left a few seconds after a hit — the kill goes to the one he fought
            UUID by = this.plugin.extras().combat().killer(victim);
            killer = by == null ? null : org.bukkit.Bukkit.getPlayer(by);
        }
        if (!this.enabled || killer == null || killer.getUniqueId().equals(victim.getUniqueId()) || this.plugin.extras().arenas().counts(victim)) {
            return; // 1.6.0: убийства на арене записывает сама арена, в оба топа / arena kills are written by the arena itself, into both tops
        }
        String group = this.plugin.service().groupOfWorld(victim.getWorld().getName());
        if (!this.counts(group)) {
            return;
        }
        UUID by = killer.getUniqueId();
        UUID who = victim.getUniqueId();
        long now = System.currentTimeMillis();
        long wait = (long) (this.config.getDouble("same-victim-minutes", 30) * 60_000L);
        Long last = this.victims.put(by + "|" + who, now);
        if (last != null && now - last < wait) {
            return;
        }
        boolean sameAddress = killer.getAddress() != null && victim.getAddress() != null && killer.getAddress().getAddress() != null
                && killer.getAddress().getAddress().equals(victim.getAddress().getAddress());
        boolean alts = this.config.getBoolean("count-same-ip", false);
        if (sameAddress && !alts) {
            return;
        }
        this.plugin.tasks().async(() -> {
            if (alts || !this.plugin.extras().altGuard().sameIp(by, who)) {
                this.add("kills", group, by, 1);
            }
        });
    }

    @Override
    public void minute() {
        int afk = this.config.getInt("afk-minutes", 5);
        for (Player player : Bukkit.getOnlinePlayers()) {
            String group = this.plugin.service().groupOfWorld(player.getWorld().getName());
            if (this.counts(group) && (this.plugin.rewards() == null || !this.plugin.rewards().isAfk(player.getUniqueId(), afk))) {
                this.add("online", group, player.getUniqueId(), 1);
            }
        }
        long now = System.currentTimeMillis();
        long wait = (long) (this.config.getDouble("same-victim-minutes", 30) * 60_000L);
        this.victims.values().removeIf(at -> now - at > wait);
        this.cache.values().removeIf(entry -> now - entry.at() > 600_000L);
        if (this.primary() && now - this.pruned > 6 * HOUR) {
            this.pruned = now;
            try {
                this.storage().activityPrune(now - 35L * 24 * HOUR);
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("player-tops: " + exception.getMessage());
            }
        }
    }

    /** Вайп карты: «с вайпа» считается заново. / A map's wipe: "since the wipe" starts over. */
    void wiped(String group) throws SQLException {
        this.storage().activityWiped(group);
        this.cache.clear();
    }

    // ------------------------------------------------------------------ reading

    /** {с, до} в слотах. / {from, to} in slots. */
    static long[] range(String period) {
        return switch (period) {
            case "day" -> new long[] {Holograms.dayStart(), Long.MAX_VALUE};
            case "week" -> new long[] {Holograms.weekStart(), Long.MAX_VALUE};
            case "wipe" -> new long[] {1, 2};
            default -> new long[] {0, 1};
        };
    }

    /** Топ из базы, с никами (не в основном потоке). / The top from the database, with names (off the main thread). */
    List<Rows.Top> top(String kind, String group, long from, long to, int size) throws SQLException {
        for (Player online : Bukkit.getOnlinePlayers()) {
            this.plugin.syncTopExempt(online);
        }
        List<Rows.Top> out = new ArrayList<>();
        for (Rows.Top row : this.storage().activityTop(kind, group, from, to, size)) {
            String name = row.name() != null ? row.name() : this.plugin.service().nameOf(row.uuid());
            out.add(new Rows.Top(row.uuid(), name == null ? row.uuid().toString().substring(0, 8) : name, row.balance()));
        }
        return out;
    }

    List<Rows.Top> top(String kind, String group, String period, int size) {
        try {
            long[] range = range(period);
            return this.top(kind, group, range[0], range[1], size);
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("player-tops: " + exception.getMessage());
            return List.of();
        }
    }

    /** «убийств: 12» или «3 ч 20 мин». / "12 kills" or "3 h 20 min". */
    String amount(String kind, long value, String language) {
        if (kind.equals("online") && value < 60) {
            return this.plugin.lang().raw(language, "pt-min", "%minutes%", String.valueOf(value));
        }
        return !kind.equals("online") ? this.plugin.lang().raw(language, "pt-kills", "%count%", String.valueOf(value))
                : this.plugin.lang().raw(language, "pt-time", "%hours%", String.valueOf(value / 60), "%minutes%", String.valueOf(value % 60));
    }

    static String amount(Rows.Top row) {
        return row.balance().setScale(0, java.math.RoundingMode.DOWN).toPlainString();
    }

    /** Значение для плейсхолдера: из памяти, база спрашивается в фоне. / A placeholder value: from memory, the database is asked in background. */
    @SuppressWarnings("unchecked")
    private <T> T cached(String key, T empty, java.util.concurrent.Callable<T> load) {
        Cached now = this.cache.get(key);
        long time = System.currentTimeMillis();
        if (now == null || time - now.at() > FRESH) {
            this.cache.put(key, new Cached(now == null ? empty : now.value(), time));
            this.plugin.tasks().async(() -> {
                try {
                    this.cache.put(key, new Cached(load.call(), System.currentTimeMillis()));
                } catch (Exception exception) {
                    this.plugin.getLogger().fine("player-tops: " + exception.getMessage());
                }
            });
        }
        return now == null ? empty : (T) now.value();
    }

    /**
     * %ibeco_kills_day%, %ibeco_playtime_week% — свои (day, week, wipe, all; с картой в конце — на ней);
     * 1.6.0: %ibeco_arenakills_week%, %ibeco_toparena_week_1_name% — убийства на PvP-аренах / kills in PvP arenas;
     * %ibeco_duelkills_week%, %ibeco_topduels_week_1_name% — убийства на дуэлях / kills in duels;
     * %ibeco_topkills_week_1_name%, %ibeco_toponline_day_1_value% — место в топе (с картой в конце — той карты).
     */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        boolean top = params.startsWith("topkills_") || params.startsWith("toponline_") || params.startsWith("toparena_") || params.startsWith("topduels_");
        boolean arena = params.startsWith("toparena_") || params.startsWith("arenakills_");
        boolean duels = params.startsWith("topduels_") || params.startsWith("duelkills_");
        if (!top && !params.startsWith("kills_") && !params.startsWith("playtime_") && !arena && !duels) {
            return null;
        }
        String kind = duels ? "duels" : arena ? "arena" : params.startsWith("topkills_") || params.startsWith("kills_") ? "kills" : "online";
        String[] parts = params.substring(params.indexOf('_') + 1).split("_", top ? 4 : 2);
        String period = parts[0];
        if (!PERIODS.contains(period) || top && parts.length < 3) {
            return null;
        }
        String map = parts.length > (top ? 3 : 1) ? parts[top ? 3 : 1] : null;
        String group = map == null ? player == null ? null : this.group(player.getUniqueId())
                : map.equals("server") && this.plugin.service().groups().server(map) ? com.igrobar.ibeconomy.config.WorldGroups.SERVER : MapPick.resolve(this.plugin, map);
        if (group == null) {
            return top ? "-" : "0";
        }
        String language = this.plugin.lang().languageOf(player == null ? null : player.getPlayer());
        long[] range = range(period);
        if (!top) {
            if (player == null) {
                return "0";
            }
            UUID uuid = player.getUniqueId();
            long value = this.cached("own|" + kind + "|" + period + "|" + group + "|" + uuid, 0L, () -> this.storage().activityOf(kind, group, range[0], range[1], uuid));
            return !kind.equals("online") ? String.valueOf(value) : this.amount(kind, value, language);
        }
        int place = (int) number(parts[1], 0);
        List<Rows.Top> rows = this.cached("top|" + kind + "|" + period + "|" + group, List.<Rows.Top>of(), () -> this.top(kind, group, range[0], range[1], 20));
        if (place < 1 || place > rows.size()) {
            return "-";
        }
        Rows.Top row = rows.get(place - 1);
        long value = row.balance().longValue();
        return parts[2].equals("name") ? row.name() : !kind.equals("online") ? String.valueOf(value) : this.amount(kind, value, language);
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        String online = this.config.getString("online-command", "toponline");
        List<BaseCommand> out = new ArrayList<>();
        out.add(this.command(this.commandName("topkills"), this.commandAliases(List.of("killtop")), "kills"));
        if (online != null && !online.isBlank()) {
            out.add(this.command(online.trim().toLowerCase(Locale.ROOT), this.list("online-aliases"), "online"));
        }
        return out;
    }

    private BaseCommand command(String name, List<String> aliases, String kind) {
        ActivityTops feature = this;
        return new BaseCommand(this.plugin, name, aliases, "ibeconomy.playertops") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                feature.show(sender, kind, String.join(":", args));
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? PERIODS : args.length == 2
                        ? java.util.stream.Stream.concat(java.util.stream.Stream.of("server"), feature.maps().stream().map(MapPick::shortName)).toList() : List.of();
            }
        };
    }

    /** /topkills [day|week|wipe|all] [карта]; rest — «week:anarchy», «anarchy», «day». */
    void show(CommandSender sender, String kind, String rest) {
        if (!this.enabled) {
            this.send(sender, "feature-disabled");
            return;
        }
        String period = "all";
        String group = null;
        TopsMenu window = this.plugin.extras().topsMenu();
        if (sender instanceof Player player && this.plugin.extras().windows().on() && window.shows(kind) && !(rest == null ? "" : rest).toLowerCase(Locale.ROOT).matches("(.*[: ])?(server|all[: ]server)")) {
            // 1.5.7: окно топа вместо строк в чате; «весь сервер» и карта с ошибкой — в чате / the top window instead of chat lines; "the whole server" and a wrong map — in the chat
            boolean known = true;
            for (String part : rest == null ? new String[0] : rest.split("[: ]")) {
                if (PERIODS.contains(part.toLowerCase(Locale.ROOT))) {
                    period = part.toLowerCase(Locale.ROOT);
                } else if (!part.isBlank()) {
                    group = MapPick.resolve(this.plugin, part);
                    known &= group != null;
                }
            }
            if (known) {
                String when = period;
                String map = group;
                this.plugin.tasks().player(player, () -> window.open(player, kind, when, map));
                return;
            }
            period = "all";
            group = null;
        }
        for (String part : rest == null ? new String[0] : rest.split("[: ]")) {
            if (part.isBlank()) {
                continue;
            }
            if (PERIODS.contains(part.toLowerCase(Locale.ROOT))) {
                period = part.toLowerCase(Locale.ROOT);
            } else if (this.plugin.service().groups().server(part)) {
                group = com.igrobar.ibeconomy.config.WorldGroups.SERVER; // 1.5.2: /topkills all server — все карты вместе / every map together
            } else if ((group = MapPick.resolve(this.plugin, part)) == null) {
                this.send(sender, "unknown-map", "%input%", part, "%maps%", String.join(", ", this.maps().stream().map(MapPick::shortName).toList()));
                return;
            }
        }
        if (group == null) {
            group = sender instanceof Player player ? this.plugin.service().groupOfWorld(player.getWorld().getName()) : null;
        }
        if (group == null || !group.equals(com.igrobar.ibeconomy.config.WorldGroups.SERVER) && !this.counts(group)) {
            if (sender instanceof Player player) {
                String chosen = period;
                this.send(player, "pt-choose-map");
                MapPick.offer(this.plugin, player, this.maps(), map -> "/" + (kind.equals("kills") ? this.commandName("topkills")
                        : this.config.getString("online-command", "toponline")) + " " + chosen + " " + map);
            } else {
                this.send(sender, "unknown-map", "%input%", "-", "%maps%", String.join(", ", this.maps().stream().map(MapPick::shortName).toList()));
            }
            return;
        }
        String map = group;
        String wanted = period;
        String language = this.plugin.lang().languageOf(sender);
        this.plugin.tasks().async(() -> {
            List<Rows.Top> rows = this.top(kind, map, wanted, Math.max(1, Math.min(50, this.config.getInt("size", 10))));
            this.raw(sender, "pt-title", "%top%", this.plugin.lang().raw(language, "act-top-" + kind), "%period%", this.plugin.lang().raw(language, "pt-" + wanted),
                    "%map%", this.plugin.groupDisplayName(map, sender));
            if (rows.isEmpty()) {
                this.raw(sender, "pt-empty");
            }
            for (int i = 0; i < rows.size(); i++) {
                this.raw(sender, "pt-line", "%place%", String.valueOf(i + 1), "%player%", rows.get(i).name(),
                        "%amount%", this.amount(kind, rows.get(i).balance().longValue(), language));
            }
        });
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.network.SharedMap;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 1.5.3: задания клана: каждую неделю свои на каждой карте, прогресс общий. Награда — в казну карты и опыт клану.
 * 1.5.3: clan tasks: new ones every week on every map, shared progress. The reward goes to the map's bank and to clan XP.
 */
final class ClanTasks {
    record Task(String type, long amount, BigDecimal money, int xp, List<String> maps) {
    }

    static final class State {
        String week = "";
        final Map<String, Long> progress = new ConcurrentHashMap<>();
        final Set<String> done = ConcurrentHashMap.newKeySet();
    }

    private final IBEconomy plugin;
    private final ClanSystem clans;
    final SharedMap<State> states;
    private List<Task> all = List.of();
    /** «клан|карта|тип|игрок» → сколько за минуту. / "clan|map|type|player" → how much during a minute. */
    private final Map<String, Double> pending = new ConcurrentHashMap<>();

    ClanTasks(IBEconomy plugin, ClanSystem clans, Runnable saver) {
        this.plugin = plugin;
        this.clans = clans;
        this.states = clans.shared("clantask", ClanTasks::write, ClanTasks::read, saver);
    }

    static String write(State s) {
        List<Object> out = new ArrayList<>(List.of("week", s.week, "done", String.join(",", s.done)));
        s.progress.forEach((type, value) -> out.addAll(List.of("p." + type, value)));
        return Fields.write(out.toArray());
    }

    static State read(String id, String text) {
        Fields f = Fields.read(text);
        State s = new State();
        s.week = f.get("week", "");
        for (String one : f.get("done", "").split(",")) {
            if (!one.isBlank()) {
                s.done.add(one);
            }
        }
        for (String key : f.keys()) {
            if (key.startsWith("p.")) {
                s.progress.put(key.substring(2), f.number(key));
            }
        }
        return s;
    }

    boolean on() {
        return this.clans.part("tasks");
    }

    void reloaded() {
        List<Task> out = new ArrayList<>();
        for (Map<?, ?> one : this.clans.yml().getMapList("tasks.list")) {
            try {
                List<String> maps = one.get("maps") instanceof List<?> list ? list.stream().map(String::valueOf).toList() : List.of();
                out.add(new Task(String.valueOf(one.get("type")), Math.max(1, Long.parseLong(String.valueOf(one.get("amount")))),
                        one.get("money") == null ? BigDecimal.ZERO : new BigDecimal(String.valueOf(one.get("money"))),
                        one.get("xp") == null ? 0 : Integer.parseInt(String.valueOf(one.get("xp"))), maps));
            } catch (RuntimeException exception) {
                this.plugin.getLogger().warning("clans.yml: bad clan task " + one);
            }
        }
        this.all = List.copyOf(out);
    }

    private static String week() {
        return String.valueOf(Holograms.weekStart());
    }

    /** Задания карты на эту неделю — одни и те же у всех кланов. / The map's tasks of this week — the same for every clan. */
    List<Task> tasks(String group) {
        List<Task> fit = new ArrayList<>(this.all.stream().filter(task -> task.maps().isEmpty() || this.clans.onMap(task.maps(), group)).toList());
        Collections.shuffle(fit, new Random(Holograms.weekStart() / 1000L * 31 + group.toLowerCase(java.util.Locale.ROOT).hashCode()));
        List<Task> out = new ArrayList<>();
        Set<String> types = new HashSet<>();
        for (Task task : fit) {
            if (out.size() < Math.max(1, this.clans.yml().getInt("tasks.per-week", 3)) && types.add(task.type())) {
                out.add(task);
            }
        }
        return out;
    }

    State state(Clan clan, String group) {
        State state = this.states.get(ClanBases.key(clan.id, group));
        return state == null || !state.week.equals(week()) ? new State() : state;
    }

    void event(UUID uuid, String clan, String group, String type, double amount) {
        if (this.on() && this.tasks(group).stream().anyMatch(task -> task.type().equals(type))) {
            this.pending.merge(clan + "|" + group + "|" + type + "|" + uuid, amount, Double::sum);
        }
    }

    /** Записать накопленное и выдать награды (в фоне). / Write down what was collected and give rewards (background). */
    void flush() {
        Map<String, Map<String, Double>> sums = new HashMap<>();
        for (String key : List.copyOf(this.pending.keySet())) {
            Double amount = this.pending.remove(key);
            String[] p = key.split("\\|");
            Clan clan = this.clans.byId(p[0]);
            if (amount != null && clan != null && this.clans.counts(clan, UUID.fromString(p[3]))) {
                sums.computeIfAbsent(p[0] + "|" + p[1], id -> new HashMap<>()).merge(p[2], amount, Double::sum);
            }
        }
        String week = week();
        sums.forEach((where, types) -> {
            int bar = where.indexOf('|');
            Clan clan = this.clans.byId(where.substring(0, bar));
            String group = where.substring(bar + 1);
            if (clan == null) {
                return;
            }
            List<Task> tasks = this.tasks(group);
            List<Task> finished = new ArrayList<>();
            this.states.change(ClanBases.key(clan.id, group), State::new, state -> {
                finished.clear();
                if (!state.week.equals(week)) {
                    state.week = week;
                    state.progress.clear();
                    state.done.clear();
                }
                types.forEach((type, amount) -> state.progress.merge(type, Math.round(amount), Long::sum));
                for (Task task : tasks) {
                    if (state.progress.getOrDefault(task.type(), 0L) >= task.amount() && state.done.add(task.type())) {
                        finished.add(task);
                    }
                }
                return true;
            });
            for (Task task : finished) {
                this.clans.income(clan, group, task.money(), "task", task.type());
                this.clans.addXp(clan, task.xp());
                this.clans.tellClan(clan, "cl-task-done", "%task%", com.igrobar.ibeconomy.network.NetworkSync.task(task.type(), task.amount()),
                        "%money%", this.clans.primary0().format(task.money()), "%xp%", String.valueOf(task.xp()), "%map%", com.igrobar.ibeconomy.network.NetworkSync.map(group));
            }
        });
    }

    void clanGone(String id) {
        for (String key : this.states.ids()) {
            if (key.startsWith(id + ":")) {
                this.states.take(key);
            }
        }
    }
}

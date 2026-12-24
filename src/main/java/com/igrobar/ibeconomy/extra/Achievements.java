package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * 1.5.1: достижения — одноразовые цели на каждой карте отдельно, награда сразу. Список — game/achievements.yml.
 * 1.5.1: achievements — one-time goals, separate on every map, the prize comes at once. The list is in game/achievements.yml.
 */
public final class Achievements extends MapFeature implements Listener {
    record Goal(String id, String type, String filter, long target, String name, Material icon, List<String> maps, Prize prize, String title) {
    }

    static final class State {
        final Map<String, Long> progress = new LinkedHashMap<>();
        final Set<String> done = new LinkedHashSet<>();
        volatile boolean dirty;
    }

    /** Честный заработок: без переводов, торговли между игроками и казино. / Honest income: no transfers, player trades or casino. */
    static final Set<TxType> EARNED = EnumSet.of(TxType.SELL, TxType.SIGN_SELL, TxType.TRADER_SELL, TxType.CHEST_SELL, TxType.EARN, TxType.JOB,
            TxType.QUEST, TxType.PASS, TxType.DAILY, TxType.REWARD, TxType.VOTE, TxType.CONTRACT, TxType.COLLECTION);

    private final Map<String, Goal> goals = new LinkedHashMap<>();
    private final Map<String, State> cache = new ConcurrentHashMap<>();
    private final Map<String, BigDecimal> cents = new ConcurrentHashMap<>();

    public Achievements(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.cache.keySet().removeIf(key -> key.startsWith(uuid + ":"));
    }

    @Override
    protected String path() {
        return "achievements";
    }

    @Override
    protected String label() {
        return this.commandName("achievements");
    }

    @Override
    protected void reloaded() {
        this.flush();
        this.plugin.saveFile("achievements.yml");
        Map<String, Goal> read = new LinkedHashMap<>();
        ConfigurationSection section = YamlConfiguration.loadConfiguration(this.plugin.file("achievements.yml")).getConfigurationSection("achievements");
        if (section != null) {
            for (String id : section.getKeys(false)) {
                ConfigurationSection g = section.getConfigurationSection(id);
                if (g != null && !id.matches(".*[;=|,].*")) {
                    read.put(id, new Goal(id, lower(g.getString("type", "sell-items")), g.getString("filter", "").toUpperCase(Locale.ROOT),
                            Math.max(1, g.getLong("target", 1)), g.getString("name", id), Menu.material(g.getString("icon"), Material.PAPER),
                            g.getStringList("maps"), Prize.read(g.getConfigurationSection("reward")), g.getString("title", "")));
                }
            }
        }
        synchronized (this) {
            this.goals.clear();
            this.goals.putAll(read);
        }
    }

    List<Goal> goals(String group) {
        synchronized (this) {
            return this.goals.values().stream().filter(goal -> goal.maps().isEmpty() || this.onMap(goal.maps(), group)).toList();
        }
    }

    // ------------------------------------------------------------------ state

    private static String key(String group) {
        return "ach_" + group.toLowerCase(Locale.ROOT);
    }

    State state(UUID uuid, String group) {
        return this.cache.computeIfAbsent(uuid + ":" + group.toLowerCase(Locale.ROOT), k -> decode(this.longData(uuid, key(group))));
    }

    static State decode(String raw) {
        State state = new State();
        if (raw == null || raw.isBlank()) {
            return state;
        }
        String[] halves = raw.split("\\|", 2);
        for (String part : halves[0].split(";")) {
            String[] kv = part.split("=", 2);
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
        StringBuilder out = new StringBuilder();
        state.progress.forEach((id, value) -> {
            if (!state.done.contains(id)) {
                out.append(out.isEmpty() ? "" : ";").append(id).append('=').append(value);
            }
        });
        return out + "|" + String.join(",", state.done);
    }

    /** Записать изменённое: раз в минуту, при выходе и выключении. / Write what changed: every minute, on quit and shutdown. */
    void flush() {
        for (Map.Entry<String, State> entry : this.cache.entrySet()) {
            this.write(entry.getKey(), entry.getValue());
        }
    }

    /** Вайп карты: начать достижения всех заново (reset-on-wipe). / A map wipe: everyone starts over (reset-on-wipe). */
    void wiped(String group) {
        if (!this.config.getBoolean("reset-on-wipe", false)) {
            return;
        }
        String low = group.toLowerCase(Locale.ROOT);
        this.cache.keySet().removeIf(k -> k.endsWith(":" + low));
        try {
            for (String kind : List.of("ach_", "title_", "stat_ach_")) {
                for (UUID uuid : this.storage().allData(kind + low).keySet()) {
                    this.data(uuid, kind + low, null);
                }
            }
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning("achievements: " + exception.getMessage());
        }
    }

    private void write(String cacheKey, State state) {
        String text;
        synchronized (state) {
            if (!state.dirty) {
                return;
            }
            state.dirty = false;
            text = encode(state);
        }
        int colon = cacheKey.indexOf(':');
        this.longData(UUID.fromString(cacheKey.substring(0, colon)), "ach_" + cacheKey.substring(colon + 1), text);
    }

    @Override
    public void minute() {
        this.flush();
        this.cache.keySet().removeIf(k -> {
            State state = this.cache.get(k);
            return state != null && !state.dirty && Bukkit.getPlayer(UUID.fromString(k.substring(0, 36))) == null;
        });
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        String prefix = event.getPlayer().getUniqueId() + ":";
        this.cents.keySet().removeIf(k -> k.startsWith(prefix));
        this.plugin.tasks().async(() -> this.cache.forEach((k, state) -> {
            if (k.startsWith(prefix)) {
                this.write(k, state);
            }
        }));
    }

    // ------------------------------------------------------------------ progress

    /** Прогресс на карте игрока; в хабе не засчитывается. В фоне. / Progress on the player's map; nothing counts in the hub. */
    void progress(UUID uuid, String type, String detail, long amount) {
        this.progress(uuid, this.plugin.service().groupOf(uuid), type, detail, amount, false);
    }

    /** Достигнутое значение (серия дней). / A reached value (a streak of days). */
    void reach(UUID uuid, String group, String type, long value) {
        this.progress(uuid, group, type, null, value, true);
    }

    /** Участие в законченном контракте. / Taking part in a finished contract. */
    void contract(UUID uuid, String group) {
        this.progress(uuid, group, "contract", null, 1, false);
    }

    private void progress(UUID uuid, String group, String type, String detail, long amount, boolean highest) {
        if (!this.enabled || amount <= 0 || group == null || !this.mapAllowed(group)) {
            return;
        }
        List<Goal> reached = new ArrayList<>();
        State state = null;
        for (Goal goal : this.goals(group)) {
            if (!goal.type().equals(type) || !goal.filter().isEmpty() && (detail == null || !detail.toUpperCase(Locale.ROOT).contains(goal.filter()))) {
                continue;
            }
            state = state == null ? this.state(uuid, group) : state;
            synchronized (state) {
                if (state.done.contains(goal.id())) {
                    continue;
                }
                long before = state.progress.getOrDefault(goal.id(), 0L);
                long now = Math.min(goal.target(), highest ? Math.max(before, amount) : before + amount);
                state.progress.put(goal.id(), now);
                state.dirty = true;
                if (now >= goal.target()) {
                    state.done.add(goal.id()); // отметка раньше награды: дважды не выдать / marked before the prize: never twice
                    reached.add(goal);
                }
            }
        }
        if (!reached.isEmpty()) {
            this.write(uuid + ":" + group.toLowerCase(Locale.ROOT), state);
            reached.forEach(goal -> this.complete(uuid, group, goal));
        }
    }

    /** Деньги пришли на карту. / Money came to a map. */
    public void earned(UUID uuid, com.igrobar.ibeconomy.currency.Currency currency, String group, TxType type, BigDecimal amount) {
        if (!this.enabled || amount == null || amount.signum() <= 0 || !EARNED.contains(type) || currency != this.plugin.service().currencyManager().primary()
                || uuid.equals(Treasury.ID)) {
            return;
        }
        String map = currency.perWorldGroup() ? group : this.plugin.service().groupOf(uuid);
        // копейки копятся до целого / cents add up to a whole
        long[] whole = new long[1];
        this.cents.compute(uuid + ":" + map, (k, old) -> {
            BigDecimal total = old == null ? amount : old.add(amount);
            whole[0] = total.longValue();
            return total.subtract(BigDecimal.valueOf(whole[0]));
        });
        if (whole[0] <= 0) {
            return;
        }
        this.plugin.tasks().async(() -> this.progress(uuid, map, "earn-money", null, whole[0], false));
    }

    private void complete(UUID uuid, String group, Goal goal) {
        PlayerStats.add(this.plugin, "ach", uuid, group);
        Player player = Bukkit.getPlayer(uuid);
        String known = player == null ? this.plugin.service().nameOf(uuid) : player.getName();
        String name = known == null ? "?" : known;
        goal.prize().give(this.plugin, uuid, name, group, TxType.ACHIEVEMENT, "achievement " + goal.id());
        if (!goal.title().isBlank()) {
            this.data(uuid, "title_" + group.toLowerCase(Locale.ROOT), goal.id());
        }
        this.plugin.getLogger().info(name + " got achievement " + goal.id() + " on " + group);
        if (player == null) {
            return;
        }
        this.plugin.extras().winScreen().show(uuid, "achievement", null, null, this.name(goal, player), 0);
        this.send(player, "ach-done", "%name%", this.name(goal, player), "%map%", this.plugin.groupDisplayName(group, player));
        this.send(player, "ach-done-reward", "%reward%", goal.prize().describe(this.plugin, player));
        if (this.config.getBoolean("broadcast", true)) {
            for (Player other : Bukkit.getOnlinePlayers()) {
                if (other != player && group.equalsIgnoreCase(this.plugin.service().groupOf(other.getUniqueId()))) {
                    this.send(other, "ach-broadcast", "%player%", name, "%name%", this.name(goal, other));
                }
            }
        }
        this.plugin.tasks().player(player, () -> player.playSound(player.getLocation(), "minecraft:ui.toast.challenge_complete", 0.7f, 1f));
    }

    private String name(Goal goal, CommandSender viewer) {
        return this.localize(goal.name(), viewer).replace("%target%", String.format(Locale.ROOT, "%,d", goal.target()).replace(',', ' '));
    }

    // ------------------------------------------------------------------ menu

    @Override
    protected void show(Player player, int page) {
        String group = this.views.of(player);
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            State state = this.state(uuid, group);
            String active = this.data(uuid, "title_" + group.toLowerCase(Locale.ROOT));
            Map<String, Long> progress;
            Set<String> done;
            synchronized (state) {
                progress = new LinkedHashMap<>(state.progress);
                done = new LinkedHashSet<>(state.done);
            }
            this.plugin.tasks().player(player, () -> this.show(player, group, page, progress, done, active == null ? "" : active));
        });
    }

    private void show(Player player, String group, int page, Map<String, Long> progress, Set<String> done, String active) {
        List<Goal> goals = this.goals(group);
        int per = Auction.INNER.length;
        int pages = Math.max(1, (goals.size() + per - 1) / per);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.text(player, "ach-title", "%map%", this.plugin.groupDisplayName(group, player)));
        this.plugin.extras().auction().frame(menu, Material.YELLOW_STAINED_GLASS_PANE);
        menu.set(4, Menu.item(Material.GOLDEN_HELMET, this.text(player, "ach-title", "%map%", this.plugin.groupDisplayName(group, player)),
                this.lines(player, this.views.remote(player) ? "ach-help-remote" : "ach-help", "%done%",
                        String.valueOf(goals.stream().filter(goal -> done.contains(goal.id())).count()), "%total%", String.valueOf(goals.size()))), null);
        for (int i = 0; i < per && at * per + i < goals.size(); i++) {
            Goal goal = goals.get(at * per + i);
            boolean ready = done.contains(goal.id());
            long value = ready ? goal.target() : progress.getOrDefault(goal.id(), 0L);
            List<String> lore = new ArrayList<>();
            lore.add(this.text(player, "q-progress", "%value%", String.valueOf(value), "%target%", String.valueOf(goal.target())));
            lore.add(Text.color(Quests.bar(value, goal.target())));
            lore.add(this.text(player, "q-reward", "%reward%", goal.prize().describe(this.plugin, player)));
            if (!goal.title().isBlank()) {
                lore.add(this.text(player, "ach-title-line", "%title%", this.localize(goal.title(), player)));
                if (ready) {
                    lore.add(this.text(player, active.equals(goal.id()) ? "ach-title-on" : "ach-title-choose"));
                }
            }
            if (ready) {
                lore.add(this.text(player, "q-completed"));
            }
            menu.set(Auction.INNER[i], Menu.item(ready ? Material.LIME_DYE : goal.icon(), this.name(goal, player), lore), click -> {
                if (ready && !goal.title().isBlank()) {
                    this.plugin.tasks().async(() -> {
                        this.data(click.player().getUniqueId(), "title_" + group.toLowerCase(Locale.ROOT), active.equals(goal.id()) ? null : goal.id());
                        this.show(click.player(), at);
                    });
                }
            });
        }
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.show(player, next));
        menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    @Override
    public List<BaseCommand> commands() {
        Achievements self = this;
        return List.of(new BaseCommand(this.plugin, this.label(), this.commandAliases(List.of("ach")), "ibeconomy.achievements") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length >= 2 && args[0].equalsIgnoreCase("reset") && sender.hasPermission("ibeconomy.achievements.admin")) {
                    self.reset(sender, args[1], args.length > 2 ? args[2] : null);
                } else if (sender instanceof Player player) {
                    self.open(player, args.length > 0 ? args[0] : null);
                } else {
                    this.send(sender, "players-only");
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> out = new ArrayList<>();
                boolean admin = sender.hasPermission("ibeconomy.achievements.admin");
                if (args.length == 1) {
                    self.openMaps().forEach(map -> out.add(MapPick.shortName(map)));
                    if (admin) {
                        out.add("reset");
                    }
                } else if (admin && args.length == 2 && args[0].equalsIgnoreCase("reset")) {
                    Bukkit.getOnlinePlayers().forEach(player -> out.add(player.getName()));
                } else if (admin && args.length == 3 && args[0].equalsIgnoreCase("reset")) {
                    self.openMaps().forEach(map -> out.add(MapPick.shortName(map)));
                }
                return out;
            }
        });
    }

    /** Начать достижения игрока заново: /achievements reset <ник> [карта]. / Start a player's achievements over. */
    private void reset(CommandSender sender, String name, String map) {
        String only = MapPick.resolve(this.plugin, map);
        if (map != null && only == null) {
            this.send(sender, "unknown-map", "%input%", map, "%maps%", String.join(", ", this.plugin.service().groups().names()));
            return;
        }
        this.plugin.tasks().async(() -> {
            var target = this.plugin.service().find(name);
            UUID uuid = target == null ? null : target.uuid();
            if (uuid == null) {
                this.send(sender, "player-not-found", "%player%", name);
                return;
            }
            for (String group : only == null ? this.openMaps() : List.of(only)) {
                this.cache.remove(uuid + ":" + group.toLowerCase(Locale.ROOT));
                this.data(uuid, key(group), null);
                this.data(uuid, "title_" + group.toLowerCase(Locale.ROOT), null);
            }
            this.send(sender, "ach-reset", "%player%", name);
        });
    }

    // ------------------------------------------------------------------ holograms, placeholders

    /** Строки топа для голограммы. / Top rows for a hologram. */
    List<String> holoRows(String group, int size) {
        List<String> rows = new ArrayList<>();
        int place = 0;
        for (PlayerStats.Entry entry : PlayerStats.top(this.plugin, "ach", group, false, size)) {
            place++;
            rows.add("&e" + place + ". &f" + entry.name() + " &7— &a" + entry.count() + "&7/" + this.goals(group).size());
        }
        return rows;
    }

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null) {
            return null;
        }
        if (params.equals("title") || params.startsWith("title_")) {
            String group = this.placeholderMap(player, params.length() > 6 ? params.substring(6) : null);
            Goal goal;
            String id = group == null ? null : this.data(player.getUniqueId(), "title_" + group.toLowerCase(Locale.ROOT));
            synchronized (this) {
                goal = id == null ? null : this.goals.get(id);
            }
            return goal == null || goal.title().isBlank() ? "" : this.localize(goal.title(), player.getPlayer());
        }
        if (!params.startsWith("achievements_done") && !params.startsWith("achievements_total")) {
            return null;
        }
        boolean count = params.startsWith("achievements_done");
        int cut = count ? 17 : 18;
        String group = this.placeholderMap(player, params.length() > cut + 1 ? params.substring(cut + 1) : null);
        if (group == null || !this.mapAllowed(group)) {
            return "-";
        }
        List<Goal> list = this.goals(group);
        if (!count) {
            return String.valueOf(list.size());
        }
        State state = this.state(player.getUniqueId(), group);
        synchronized (state) {
            return String.valueOf(list.stream().filter(goal -> state.done.contains(goal.id())).count());
        }
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.util.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.block.Block;
import org.bukkit.block.data.Ageable;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * 1.6.0: соревнования (events/contests.yml): 10 минут вся карта ловит рыбу, копает руду, рубит деревья, бьёт мобов или собирает урожай; вверху экрана время,
 * свой счёт и лидер, первым трём — призы. Записываться не надо. / Contests: for 10 minutes the whole map fishes, mines, chops, hunts or harvests; the
 * time, the own score and the leader are at the top of the screen, prizes go to the first three. No sign-up.
 */
public final class Contests extends MapEvent {
    static final String FILE = "contests.yml";
    static final List<String> TYPES = List.of("fish", "ore", "wood", "mobs", "harvest");

    private static final class Round {
        final String group;
        final String id;
        final String type;
        final String name;
        final long started = System.currentTimeMillis();
        final long ends;
        final Map<UUID, Integer> scores = new ConcurrentHashMap<>();
        /** Кто раньше набрал столько очков, тот выше. / Who reached the score first stands higher. */
        final Map<UUID, Long> since = new ConcurrentHashMap<>();
        final Map<UUID, String> names = new ConcurrentHashMap<>();
        final Map<UUID, BossBar> bars = new ConcurrentHashMap<>();
        com.igrobar.ibeconomy.platform.Tasks.Handle timer;

        Round(String group, String id, String type, String name, long ends) {
            this.group = group;
            this.id = id;
            this.type = type;
            this.name = name;
            this.ends = ends;
        }

        List<UUID> order() {
            List<UUID> all = new ArrayList<>(this.scores.keySet());
            all.sort((a, b) -> {
                int by = Integer.compare(this.scores.getOrDefault(b, 0), this.scores.getOrDefault(a, 0));
                return by != 0 ? by : Long.compare(this.since.getOrDefault(a, 0L), this.since.getOrDefault(b, 0L));
            });
            return all;
        }
    }

    private final Map<String, Round> rounds = new ConcurrentHashMap<>();
    /** Поставленное игроками не считается. / What players placed doesn't count. */
    private final Set<String> placed = java.util.Collections.newSetFromMap(java.util.Collections.synchronizedMap(new java.util.LinkedHashMap<>() {
        @Override
        protected boolean removeEldestEntry(Map.Entry<String, Boolean> eldest) {
            return this.size() > 50_000;
        }
    }));
    private final org.bukkit.NamespacedKey spawner;

    public Contests(IBEconomy plugin) {
        super(plugin);
        this.spawner = new org.bukkit.NamespacedKey(plugin, "contest_spawner");
    }

    @Override
    protected String path() {
        return "contests";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    String kind() {
        return "contest";
    }

    @Override
    boolean live(String group) {
        return this.rounds.containsKey(group);
    }

    @Override
    List<String[]> best(String group, int size) {
        Round round = this.rounds.get(group);
        return round == null ? List.of() : round.order().stream().limit(size).map(uuid -> new String[] {round.names.getOrDefault(uuid, "?"), String.valueOf(round.scores.get(uuid))}).toList();
    }

    @Override
    String now(String group, CommandSender viewer) {
        Round round = this.rounds.get(group);
        return round == null ? null : this.text(viewer, "ct-now", "%name%", this.name(round, viewer), "%time%", Airdrop.clock(round.ends - System.currentTimeMillis()));
    }

    private String name(Round round, CommandSender viewer) {
        return Text.color(this.plugin.extras().shop().localize(round.name, viewer));
    }

    List<String> ids() {
        ConfigurationSection list = this.config.getConfigurationSection("list");
        return list == null ? List.of() : list.getKeys(false).stream().filter(id -> list.getBoolean(id + ".enabled", true)).toList();
    }

    @Override
    void start(String group, String what, CommandSender by) {
        ConfigurationSection list = this.config.getConfigurationSection("list");
        List<String> ids = this.ids();
        String id = what != null && !what.isBlank() && list != null && list.isConfigurationSection(what) ? what : Spot.any(ids);
        if (id == null || this.live(group)) {
            if (id == null && by != null) {
                this.send(by, "cts-none");
            }
            return;
        }
        ConfigurationSection one = list.getConfigurationSection(id);
        long time = Math.max(1, one.getLong("minutes", this.config.getLong("minutes", 10))) * 60_000L;
        Round round = new Round(group, id, lower(one.getString("type", "fish")), one.getString("name", id), System.currentTimeMillis() + time);
        this.rounds.put(group, round);
        String worlds = this.where(group);
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                this.send(online, "ct-start", "%name%", this.name(round, online), "%time%", Look.time(this.plugin, online, time), "%what%", this.text(online, "ct-type-" + round.type));
                if (!worlds.isEmpty()) {
                    this.raw(online, "ct-worlds", "%worlds%", worlds);
                }
                online.sendTitle(this.name(round, online), this.text(online, "ct-type-" + round.type), 10, 50, 10);
            }
        }
        round.timer = this.plugin.tasks().globalTimer(() -> this.tick(round), 20L, 20L);
    }

    /** Миры, где идёт счёт; пусто — во всех мирах карты. / The worlds that count; blank — all worlds of the map. */
    private String where(String group) {
        return String.join(", ", MapEvent.marked(this.plugin, this.list("worlds"), group).stream().map(org.bukkit.World::getName).toList());
    }

    private void tick(Round round) {
        long left = round.ends - System.currentTimeMillis();
        if (left <= 0) {
            this.finish(round, true);
            return;
        }
        if (!this.config.getBoolean("boss-bar", false)) {
            round.bars.values().forEach(BossBar::removeAll); // выключили посреди соревнования / switched off in the middle of a contest
            round.bars.clear();
            return;
        }
        List<UUID> order = round.order();
        double part = Math.max(0, Math.min(1, left / (double) (round.ends - round.started)));
        for (Player online : Bukkit.getOnlinePlayers()) {
            UUID uuid = online.getUniqueId();
            BossBar bar = round.bars.get(uuid);
            if (!round.group.equalsIgnoreCase(this.group(uuid))) {
                if (bar != null) {
                    bar.removeAll();
                    round.bars.remove(uuid);
                }
                continue;
            }
            int place = order.indexOf(uuid);
            String title = this.text(online, "ct-bar", "%name%", this.name(round, online), "%time%", Airdrop.clock(left), "%score%", String.valueOf(round.scores.getOrDefault(uuid, 0)))
                    + (order.isEmpty() ? "" : place == 0 ? this.text(online, "ct-bar-first") : this.text(online, "ct-bar-leader", "%player%", round.names.getOrDefault(order.get(0), "?"), "%best%", String.valueOf(round.scores.get(order.get(0)))));
            if (bar == null) {
                bar = Bukkit.createBossBar(title, color(this.config.getString("bar-color", "YELLOW")), BarStyle.SOLID);
                if (bar == null) {
                    return;
                }
                bar.addPlayer(online);
                round.bars.put(uuid, bar);
            }
            bar.setTitle(title);
            bar.setProgress(part);
        }
    }

    static BarColor color(String name) {
        try {
            return BarColor.valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (RuntimeException exception) {
            return BarColor.YELLOW;
        }
    }

    private void finish(Round round, boolean prizes) {
        if (!this.rounds.remove(round.group, round)) {
            return;
        }
        if (round.timer != null) {
            round.timer.cancel();
        }
        round.bars.values().forEach(BossBar::removeAll);
        if (!prizes) {
            return;
        }
        int least = Math.max(1, this.config.getInt("min-score", 1));
        List<UUID> order = round.order().stream().filter(uuid -> round.scores.get(uuid) >= least).toList();
        if (order.isEmpty()) {
            this.sayMap(round.group, "ct-nobody");
            return;
        }
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (!round.group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                continue;
            }
            this.send(online, "ct-end", "%name%", this.name(round, online));
            for (int i = 0; i < Math.min(3, order.size()); i++) {
                Prize prize = this.prize(i + 1);
                this.raw(online, prize.empty() ? "ct-place" : "ct-place-prize", "%place%", String.valueOf(i + 1), "%player%", round.names.getOrDefault(order.get(i), "?"), "%score%", String.valueOf(round.scores.get(order.get(i))),
                        "%prize%", prize.describe(this.plugin, online));
            }
            int mine = order.indexOf(online.getUniqueId());
            if (mine >= 3) {
                this.raw(online, "ct-your-place", "%place%", String.valueOf(mine + 1), "%score%", String.valueOf(round.scores.get(online.getUniqueId())));
            }
        }
        this.plugin.tasks().async(() -> {
            for (int i = 0; i < Math.min(3, order.size()); i++) {
                UUID uuid = order.get(i);
                this.plugin.extras().quests().progress(uuid, "contest", round.id, 1);
                this.prize(i + 1).give(this.plugin, uuid, round.names.getOrDefault(uuid, "?"), round.group, TxType.EVENT_PRIZE, "contest " + round.id + " place " + (i + 1));
            }
        });
    }

    private Prize prize(int place) {
        return Prize.read(this.config.getConfigurationSection("prizes." + place));
    }

    @Override
    void stop(String group) {
        Round round = this.rounds.get(group);
        if (round != null) {
            this.finish(round, false);
            if (this.plugin.isEnabled()) {
                this.sayMap(group, "cts-stopped");
            }
        }
    }

    // ------------------------------------------------------------------ counting

    /** Очки: только на этой карте, не в креативе. / Points: only on this map, not in creative mode. */
    void score(Player player, String type, int amount) {
        if (this.rounds.isEmpty() || amount <= 0 || player.getGameMode() == GameMode.CREATIVE) {
            return;
        }
        Round round = this.rounds.get(this.group(player.getUniqueId()));
        if (round == null || !round.type.equals(type)) {
            return;
        }
        List<org.bukkit.World> worlds = MapEvent.marked(this.plugin, this.list("worlds"), round.group);
        if (!worlds.isEmpty() && !worlds.contains(player.getWorld())) {
            return; // отмечены другие миры карты / other worlds of the map are marked
        }
        UUID uuid = player.getUniqueId();
        round.names.put(uuid, player.getName());
        round.scores.merge(uuid, amount, Integer::sum);
        round.since.put(uuid, System.currentTimeMillis());
    }

    /** Лесопилка рубит дерево сама: её деревья приходят отсюда. / The sawmill fells trees itself: its trees come from here. */
    void chopped(UUID uuid, int amount) {
        Player player = this.rounds.isEmpty() ? null : Bukkit.getPlayer(uuid);
        if (player != null) {
            this.score(player, "wood", amount * 5);
        }
    }

    private static String at(Block block) {
        Location at = block.getLocation();
        return at.getWorld().getName() + "," + at.getBlockX() + "," + at.getBlockY() + "," + at.getBlockZ();
    }

    private static String kind(Material type) {
        String name = type.name();
        return name.endsWith("_ORE") || name.equals("ANCIENT_DEBRIS") ? "ore" : name.endsWith("_LOG") || name.endsWith("_STEM") || name.endsWith("_WOOD") || name.endsWith("_HYPHAE") ? "wood" : "";
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        if (this.enabled && !this.list("maps").isEmpty() && !kind(event.getBlockPlaced().getType()).isEmpty()) {
            this.placed.add(at(event.getBlockPlaced()));
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (this.rounds.isEmpty()) {
            return;
        }
        Block block = event.getBlock();
        if (block.getBlockData() instanceof Ageable crop && !List.of("SUGAR_CANE", "CACTUS", "KELP", "BAMBOO", "FIRE").contains(block.getType().name())) {
            if (crop.getAge() >= crop.getMaximumAge()) {
                this.score(event.getPlayer(), "harvest", 1);
            }
            return;
        }
        String kind = kind(block.getType());
        if (!kind.isEmpty() && !this.placed.remove(at(block)) && !this.plugin.extras().earnings().placed(block) && !this.plugin.extras().jobs().placed(block)) {
            this.score(event.getPlayer(), kind, 1);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSpawn(CreatureSpawnEvent event) {
        if (!this.rounds.isEmpty() && event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.SPAWNER) {
            event.getEntity().getPersistentDataContainer().set(this.spawner, org.bukkit.persistence.PersistentDataType.BYTE, (byte) 1);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onDeath(EntityDeathEvent event) {
        Player killer = this.rounds.isEmpty() || event.getEntity() instanceof Player ? null : event.getEntity().getKiller();
        if (killer != null && !event.getEntity().getPersistentDataContainer().has(this.spawner, org.bukkit.persistence.PersistentDataType.BYTE)) {
            this.score(killer, "mobs", 1);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onFish(PlayerFishEvent event) {
        if (event.getState() == PlayerFishEvent.State.CAUGHT_FISH) {
            this.score(event.getPlayer(), "fish", 1);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        for (Round round : this.rounds.values()) {
            BossBar bar = round.bars.remove(event.getPlayer().getUniqueId());
            if (bar != null) {
                bar.removeAll();
            }
        }
    }

    // ------------------------------------------------------------------ window, command, placeholders

    void open(Player player) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        String group = this.group(player.getUniqueId());
        if (!this.works(group)) {
            this.plugin.extras().liveEvents().notHere(player, this.eventMaps());
            return;
        }
        WindowLooks looks = this.plugin.extras().windowLooks();
        Menu menu = looks.menu(player, "contest", 4, "cts-title");
        Round round = this.rounds.get(group);
        if (round == null) {
            menu.set(13, new Look(this.plugin, player).gap().text("ct-idle-lore", "%time%", this.nextIn(group, player)).on(Material.CLOCK, this.text(player, "ct-idle")), null);
        } else {
            Look look = new Look(this.plugin, player).gap().text("ct-type-" + round.type);
            if (!this.where(group).isEmpty()) {
                look.text("ct-worlds", "%worlds%", this.where(group));
            }
            menu.set(4, look.text("ct-left", "%time%", Airdrop.clock(round.ends - System.currentTimeMillis()))
                    .text("ct-mine", "%score%", String.valueOf(round.scores.getOrDefault(player.getUniqueId(), 0))).on(icon(round.type), this.name(round, player)), null);
            List<UUID> order = round.order();
            for (int i = 0; i < Math.min(7, order.size()); i++) {
                UUID uuid = order.get(i);
                menu.set(10 + i, Menu.head(uuid, Text.color("&e#" + (i + 1) + " &f") + round.names.getOrDefault(uuid, "?"), List.of(this.text(player, "ct-score", "%score%", String.valueOf(round.scores.get(uuid))))), null);
            }
        }
        for (int i = 1; i <= 3; i++) {
            Prize prize = this.prize(i);
            menu.set(20 + i, new Look(this.plugin, player).gap().text("ct-prize", "%prize%", prize.empty() ? "-" : prize.describe(this.plugin, player)).on(i == 1 ? Material.GOLD_BLOCK : i == 2 ? Material.IRON_BLOCK : Material.COPPER_BLOCK, this.text(player, "ct-prize-place", "%place%", String.valueOf(i))), null);
        }
        looks.open(player, menu, "contest");
    }

    static Material icon(String type) {
        return switch (type) {
            case "ore" -> Material.IRON_PICKAXE;
            case "wood" -> Material.IRON_AXE;
            case "mobs" -> Material.IRON_SWORD;
            case "harvest" -> Material.WHEAT;
            default -> Material.FISHING_ROD;
        };
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("contest"), this.commandAliases(List.of()), "ibeconomy.contest") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    Contests.this.open(player);
                } else {
                    this.send(sender, "players-only");
                }
            }
        });
    }

    /** contest_score, contest_place, contest_top_1_name, contest_top_1_score. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (params.equals("contest_score") || params.equals("contest_place") || params.matches("contest_top_\\d+_(name|score)")) {
            Round round = player == null ? null : this.rounds.get(this.group(player.getUniqueId()));
            if (round == null) {
                return params.endsWith("name") ? "-" : "0";
            }
            List<UUID> order = round.order();
            if (!params.startsWith("contest_top_")) {
                return String.valueOf(params.endsWith("score") ? round.scores.getOrDefault(player.getUniqueId(), 0) : order.indexOf(player.getUniqueId()) + 1);
            }
            String[] parts = params.split("_");
            int place = Integer.parseInt(parts[2]);
            return place < 1 || place > order.size() ? params.endsWith("name") ? "-" : "0" : params.endsWith("name") ? round.names.getOrDefault(order.get(place - 1), "?") : String.valueOf(round.scores.get(order.get(place - 1)));
        }
        return super.placeholder(player, params);
    }
}

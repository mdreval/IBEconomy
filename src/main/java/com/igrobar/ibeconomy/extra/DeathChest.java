package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * 1.6.0: сундук смерти (events/death-chest.yml): появляется на PvP-арене, отсчёт — и берёт тот, кто успел. Устроен как аирдроп.
 * 1.6.0: the death chest (events/death-chest.yml): appears in a PvP arena, a countdown — and whoever is first takes it. Built like the airdrop.
 */
public final class DeathChest extends Airdrop implements ArenaEvent {
    static final String FILE = "death-chest.yml";
    private static final List<String> OWN = List.of("falls", "falls-hidden", "open", "gone", "taken", "no-items");

    public DeathChest(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "deathchest";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    String kind() {
        return "deathchest";
    }

    @Override
    protected String data() {
        return "death-chest-data.yml";
    }

    @Override
    protected void older() {
        // файл новый, переделывать нечего / the file is new, nothing to convert
    }

    @Override
    protected String word(String key) {
        return (OWN.contains(key) ? "dc-" : "ad-") + key;
    }

    @Override
    boolean callable() {
        return false;
    }

    // ------------------------------------------------------------------ arenas

    @Override
    public List<Arenas.Arena> all() {
        return this.plugin.extras().boss().all();
    }

    @Override
    public boolean inArena(String arena) {
        return this.crate(arena) != null;
    }

    private List<Arenas.Arena> marked() {
        List<String> chosen = this.list("arenas");
        boolean every = chosen.stream().anyMatch(EVERY::equalsIgnoreCase);
        return this.enabled ? this.all().stream().filter(arena -> every || chosen.stream().anyMatch(arena.id::equalsIgnoreCase)).toList() : List.of();
    }

    @Override
    boolean works(String group) {
        return this.enabled && group != null && (this.live(group) || this.marked().stream().anyMatch(arena -> group.equalsIgnoreCase(this.plugin.extras().arenas().group(arena))));
    }

    @Override
    long nextAt(String group) {
        return super.nextAt(EVERY);
    }

    @Override
    protected void later(String group, long millis) {
        super.later(EVERY, millis);
    }

    @Override
    public void minute() {
        List<Arenas.Arena> where = this.marked();
        Arenas arenas = this.plugin.extras().arenas();
        if (!this.scheduled() || where.isEmpty() || this.any() || !this.searching.isEmpty() || System.currentTimeMillis() < this.nextAt(EVERY)) {
            return;
        }
        List<Arenas.Arena> ours = where.stream().filter(arena -> this.runsMap(arenas.group(arena)) && !this.plugin.extras().boss().inArena(arena.id)).toList();
        int online = ours.stream().map(arenas::group).distinct().mapToInt(this::onlineOn).sum();
        if (ours.isEmpty() || online < this.config.getInt("min-players", 2) || !open(this.list("days"), this.config.getString("from", "00:00"), this.config.getString("to", "23:59"), LocalDateTime.now())) {
            this.later(EVERY, 120_000L);
            return;
        }
        this.later(EVERY, this.interval());
        List<Arenas.Arena> chosen = lower(this.config.getString("start-on", "random")).equals("random") ? List.of(ours.get(ThreadLocalRandom.current().nextInt(ours.size()))) : ours;
        this.plugin.tasks().global(() -> chosen.forEach(arena -> this.start(arena, "", null)));
    }

    @Override
    void start(String group, String what, CommandSender by) {
        this.marked().stream().filter(arena -> group.equalsIgnoreCase(this.plugin.extras().arenas().group(arena))).forEach(arena -> this.start(arena, what, by));
    }

    private void start(Arenas.Arena arena, String what, CommandSender by) {
        if (this.inArena(arena.id) || !this.searching.add(arena.id)) {
            return;
        }
        this.plugin.extras().arenas().spot(arena, null, at -> {
            this.searching.remove(arena.id);
            if (at == null) {
                if (by != null) {
                    this.send(by, "mx-no-place");
                }
                return;
            }
            this.drop(arena.id, this.plugin.extras().arenas().group(arena), at, what, by);
        });
    }

    @Override
    public void admin(CommandSender sender, List<Arenas.Arena> where, boolean start, String what) {
        if (!this.enabled) {
            this.send(sender, "feature-disabled");
            return;
        }
        List<Arenas.Arena> fit = where.stream().filter(arena -> this.inArena(arena.id) != start).toList();
        if (fit.isEmpty()) {
            this.send(sender, !start ? "mx-not-live" : where.isEmpty() ? "dc-no-arena" : "mx-already");
            return;
        }
        this.plugin.audit(sender.getName() + (start ? " started " : " stopped ") + "death chest in " + String.join(", ", fit.stream().map(arena -> arena.id).toList()));
        this.plugin.tasks().global(() -> fit.forEach(arena -> {
            if (start) {
                this.start(arena, what, sender);
            } else {
                this.end(arena.id);
            }
        }));
        this.send(sender, start ? "dc-started" : "dc-stopped", "%arenas%", Text.strip(String.join(", ", fit.stream().map(arena -> this.plugin.extras().arenas().name(arena, sender)).toList())));
    }

    // ------------------------------------------------------------------ the chest

    @Override
    protected String where(Crate crate, CommandSender viewer) {
        Arenas.Arena arena = this.plugin.extras().arenas().arena(crate.key);
        return arena == null ? Spot.words(crate.at) : this.plugin.extras().arenas().name(arena, viewer);
    }

    /** Сундук на арене: искать не надо, телепорта туда нет. / The chest is in an arena: no search and no teleport there. */
    @Override
    protected void lead(Crate crate) {
        // ничего / nothing
    }

    @Override
    org.bukkit.Location place(String group) {
        return null;
    }

    /** Не выше крыши арены. / Not above the arena's roof. */
    @Override
    protected int height(Crate crate) {
        Arenas.Arena arena = this.plugin.extras().arenas().arena(crate.key);
        return arena == null ? 10 : Math.max(0, Math.min(20, arena.maxY - crate.at.getBlockY() - 1));
    }

    /** Арену убрали или выключили — сундука нет. / The arena is removed or switched off — no chest. */
    @Override
    protected boolean stays(Crate crate) {
        Arenas arenas = this.plugin.extras().arenas();
        Arenas.Arena arena = arenas.arena(crate.key);
        return this.enabled && arena != null && !arena.duel && arenas.open(arena);
    }

    @Override
    protected boolean mayTake(Player player, Crate crate) {
        Arenas.Session session = this.plugin.extras().arenas().session(player.getUniqueId());
        if (session != null && session.arena.id.equals(crate.key)) {
            return true;
        }
        this.send(player, "dc-outside");
        return false;
    }

    @Override
    protected String title() {
        return "dc-title";
    }

    @Override
    protected void got(Player player) {
        // свой счёт не ведётся / nothing is counted
    }

}

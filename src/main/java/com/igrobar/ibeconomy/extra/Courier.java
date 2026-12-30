package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

/**
 * 1.6.0: курьер (events/courier.yml): житель даёт посылку, получатель сам появляется в случайном месте карты, вверху экрана полоска-компас. Донёс вовремя —
 * деньги за расстояние; телепорт и смерть — посылка пропала. / The courier: a villager gives a parcel, the receiver appears by himself at a random place
 * of the map, a compass strip is at the top of the screen. Brought in time — money for the distance; a teleport or death loses the parcel.
 */
public final class Courier extends Feature implements Listener {
    static final String FILE = "courier.yml";
    private static final String[] RECEIVERS = {"FARMER", "LIBRARIAN", "FISHERMAN", "SHEPHERD", "MASON", "FLETCHER", "BUTCHER", "CLERIC"};

    private static final class Run {
        final UUID uuid;
        final String group;
        /** Мир получателя; to = null — игрок туда ещё не пришёл. / The receiver's world; to = null — the player hasn't come there yet. */
        World world;
        /** Где взял посылку. / Where he took the parcel. */
        World from;
        Location to;
        final String receiver;
        int distance;
        BigDecimal pay = BigDecimal.ZERO;
        long started = System.currentTimeMillis();
        long ends = this.started + 900_000L;
        boolean looking;
        /** Взято в хабе карты; arrived — когда вышел в её мир, turn — номер поиска. / Taken in the map's hub; arrived — when he came out in its world, turn — the number of the search. */
        boolean hub;
        /** Мир выбран в настройках: другой не подходит. / The world is chosen in the settings: another one doesn't fit. */
        boolean exact;
        long arrived;
        /** До этого времени телепорт не отнимает посылку: админ нажал свою кнопку. / Until then a teleport doesn't lose the parcel: an admin pressed his button. */
        volatile long free;
        int turn;
        Villager villager;
        BossBar bar;
        com.igrobar.ibeconomy.platform.Tasks.Handle timer;
        boolean over;

        Run(UUID uuid, String group, World world, String receiver) {
            this.uuid = uuid;
            this.group = group;
            this.world = world;
            this.receiver = receiver;
        }
    }

    private final Map<UUID, Run> runs = new ConcurrentHashMap<>();
    private final java.util.Set<UUID> searching = ConcurrentHashMap.newKeySet();
    private final NamespacedKey key;

    public Courier(IBEconomy plugin) {
        super(plugin);
        this.key = new NamespacedKey(plugin, "courier");
    }

    @Override
    protected String path() {
        return "courier";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    boolean works(String group) {
        return this.enabled && this.worksOn(this.list("maps"), group);
    }

    List<String> eventMaps() {
        return this.enabled ? this.workMaps(this.list("maps")) : List.of();
    }

    private String text(CommandSender viewer, String key, Object... values) {
        return this.plugin.lang().get(viewer, key, values);
    }

    private int usedToday(UUID uuid) {
        String raw = this.data(uuid, "courier_day");
        return raw != null && raw.startsWith(today() + ":") ? (int) number(raw.substring(raw.indexOf(':') + 1), 0) : 0;
    }

    // ------------------------------------------------------------------ window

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
        this.plugin.tasks().async(() -> {
            int used = this.usedToday(player.getUniqueId());
            this.plugin.tasks().player(player, () -> this.show(player, group, used));
        });
    }

    private void show(Player player, String group, int used) {
        WindowLooks looks = this.plugin.extras().windowLooks();
        Menu menu = looks.menu(player, "courier", 3, "co-title");
        Run run = this.runs.get(player.getUniqueId());
        int limit = this.config.getInt("per-day", 5);
        Currency currency = this.currency();
        menu.set(11, new Look(this.plugin, player).gap().text("co-help").on(Material.BOOK, this.text(player, "co-help-name")), null);
        if (run != null) {
            Look carry = new Look(this.plugin, player).gap().text("co-carry", "%receiver%", run.receiver, "%distance%", String.valueOf(run.to == null ? 0 : (int) far(player, run.to)), "%time%", Airdrop.clock(run.ends - System.currentTimeMillis()), "%pay%", currency.format(run.pay));
            if (run.to != null && !this.compass()) {
                carry.text("co-where", "%where%", Spot.words(run.to));
            }
            menu.set(13, carry
                    .on(Material.CHEST_MINECART, this.text(player, "co-carry-name")), null);
            menu.set(15, new Look(this.plugin, player).gap().text("co-drop-lore").click("co-drop-click").on(Material.BARRIER, this.text(player, "co-drop")), click -> {
                this.end(run, "co-dropped");
                click.player().closeInventory();
            });
        } else {
            boolean over = limit > 0 && used >= limit;
            Look look = new Look(this.plugin, player).gap().text("co-pay", "%pay%", currency.format(this.pay(this.config.getInt("min-distance", 150))), "%max%", currency.format(this.pay(this.config.getInt("max-distance", 600))));
            if (limit > 0) {
                look.text("co-left", "%left%", String.valueOf(Math.max(0, limit - used)), "%limit%", String.valueOf(limit));
            }
            menu.set(13, look.click(over ? "co-day-over" : "co-take-click").on(over ? Material.GRAY_DYE : Material.CHEST, this.text(player, "co-take")), over ? null : click -> {
                click.player().closeInventory();
                this.take(click.player());
            });
        }
        looks.open(player, menu, "courier");
    }

    private BigDecimal pay(int distance) {
        BigDecimal sum = this.money("pay.base", "100").add(this.money("pay.per-100-blocks", "200").multiply(BigDecimal.valueOf(distance)).divide(BigDecimal.valueOf(100), 8, java.math.RoundingMode.DOWN));
        BigDecimal max = this.money("pay.max", "0");
        return this.currency().scale(max.signum() > 0 ? sum.min(max) : sum);
    }

    // ------------------------------------------------------------------ the way

    void take(Player player) {
        UUID uuid = player.getUniqueId();
        String group = this.group(uuid);
        if (!this.works(group) || this.runs.containsKey(uuid) || !this.searching.add(uuid)) {
            return;
        }
        this.send(player, "co-looking");
        this.plugin.tasks().async(() -> {
            int limit = this.config.getInt("per-day", 5);
            int used = this.usedToday(uuid);
            if (limit > 0 && used >= limit) {
                this.searching.remove(uuid);
                this.send(player, "co-day-over-msg");
                return;
            }
            this.plugin.tasks().player(player, () -> {
                World here = player.getWorld();
                List<World> marked = MapEvent.marked(this.plugin, this.list("worlds"), group);
                World world = marked.isEmpty() ? this.plugin.extras().airdrop().world(group, true, this.list("maps")) : marked.contains(here) ? here : marked.get(ThreadLocalRandom.current().nextInt(marked.size()));
                List<String> names = List.of(this.text(player, "co-names").split(",\\s*"));
                Run run = new Run(uuid, group, world == null || marked.isEmpty() && !this.elsewhere(here, world) ? here : world, names.get(ThreadLocalRandom.current().nextInt(names.size())));
                run.exact = !marked.isEmpty();
                if (run.world.equals(here)) {
                    this.find(player, run, () -> {
                        this.searching.remove(uuid);
                        World next = world == null || world.equals(here) ? this.other(group, here) : world;
                        if (run.to == null && player.isOnline() && next != null && !run.exact) {
                            this.fromHub(player, new Run(uuid, group, next, run.receiver)); // здесь нести некуда (маленький хаб) — получатель будет в мире карты / nowhere to carry here (a small hub) — the receiver is in the map's world
                            return;
                        }
                        if (run.to == null || !player.isOnline()) {
                            this.send(player, "mx-no-place");
                            return;
                        }
                        this.begin(player, run);
                        this.tell(player, run);
                    });
                } else {
                    // взял в хабе карты: получатель появится недалеко от места, где игрок окажется в её мире / taken in the map's hub: the receiver appears near the place where the player comes out in its world
                    this.searching.remove(uuid);
                    this.fromHub(player, run);
                }
            });
        });
    }

    /** Другой обычный мир этой карты. / Another normal world of this map. */
    private World other(String group, World here) {
        return Bukkit.getWorlds().stream().filter(world -> !world.equals(here) && world.getEnvironment() == World.Environment.NORMAL
                && group.equalsIgnoreCase(this.plugin.service().groupOfWorld(world.getName()))).findFirst().orElse(null);
    }

    private void fromHub(Player player, Run run) {
        run.hub = true;
        run.from = player.getWorld();
        this.begin(player, run);
        this.send(player, "co-start-world", "%receiver%", run.receiver, "%world%", run.world.getName());
    }

    /** Посылку взяли в хабе этой карты, а не в её обычном мире. / The parcel was taken in the map's hub, not in its normal world. */
    private boolean elsewhere(World here, World world) {
        String name = here.getName().toLowerCase(java.util.Locale.ROOT);
        return !here.equals(world) && (name.contains("hub") || name.contains("lobby") || name.contains("spawn") || here.getEnvironment() != World.Environment.NORMAL);
    }

    private void find(Player player, Run run, Runnable done) {
        Location from = player.getLocation();
        run.looking = true;
        int turn = ++run.turn;
        MapEvent.search(this.plugin, run.world, from, this.config.getDouble("min-distance", 150), this.config.getDouble("max-distance", 600), at -> WorldGuardBridge.at(at).isEmpty(), place -> {
            if (turn != run.turn) {
                return; // пока искали, игрока унесло в другое место / he was taken to another place meanwhile
            }
            run.looking = false;
            if (place != null) {
                run.distance = (int) Math.max(1, Math.hypot(place.getX() - from.getX(), place.getZ() - from.getZ()));
                run.pay = this.pay(run.distance);
                run.started = System.currentTimeMillis();
                run.ends = run.started + Math.max(30, this.config.getLong("time.base-seconds", 60) + this.config.getLong("time.seconds-per-100-blocks", 30) * run.distance / 100) * 1000L;
                run.to = place;
            }
            done.run();
        });
    }

    private boolean compass() {
        return this.config.getBoolean("compass", true);
    }

    /** Админ телепортируется своей кнопкой: посылка остаётся. / An admin teleports by his button: the parcel stays. */
    void free(UUID uuid) {
        Run run = this.runs.get(uuid);
        if (run != null) {
            run.free = System.currentTimeMillis() + 5000L;
        }
    }

    /** Получатель посылки этого игрока; null — нет. / The receiver of this player's parcel; null — none. */
    Location place(UUID uuid) {
        Run run = this.runs.get(uuid);
        return run == null ? null : run.to;
    }

    /** Ники тех, кто несёт посылку. / Names of those who carry a parcel. */
    List<String> carriers() {
        return this.runs.values().stream().filter(run -> run.to != null).map(run -> Bukkit.getPlayer(run.uuid)).filter(java.util.Objects::nonNull).map(Player::getName).toList();
    }

    private void tell(Player player, Run run) {
        this.appear(run);
        this.send(player, "co-start", "%receiver%", run.receiver, "%distance%", String.valueOf(run.distance), "%time%", Airdrop.clock(run.ends - System.currentTimeMillis()), "%pay%", this.currency().format(run.pay));
        if (!this.compass()) {
            this.send(player, "co-start-place", "%where%", Spot.words(run.to)); // без компаса место видно по координатам / without the compass the coordinates show the place
        }
        if (this.config.getBoolean("admin-teleport", true)) {
            Pointer.offer(this.plugin, run.group, run.to, "courier " + player.getName(), "mx-tp-courier", "%player%", player.getName(), "%receiver%", run.receiver);
        }
    }

    private void begin(Player player, Run run) {
        this.runs.put(run.uuid, run);
        this.plugin.tasks().async(() -> this.data(run.uuid, "courier_day", today() + ":" + (this.usedToday(run.uuid) + 1)));
        run.bar = Bukkit.createBossBar(" ", Contests.color(this.config.getString("bar-color", "GREEN")), BarStyle.SOLID);
        if (run.bar != null) {
            run.bar.setVisible(this.compass());
            run.bar.addPlayer(player);
        }
        run.timer = this.plugin.tasks().globalTimer(() -> this.plugin.tasks().player(player, () -> this.tick(player, run)), 5L, 5L);
    }

    private void appear(Run run) {
        this.plugin.tasks().location(run.to, () -> {
            if (!run.over) {
                run.villager = MapEvent.villager(run.to, Text.color("&a&l" + run.receiver), RECEIVERS[ThreadLocalRandom.current().nextInt(RECEIVERS.length)], this.key, run.uuid.toString());
            }
        });
    }

    static double far(Player player, Location to) {
        return player.getWorld().equals(to.getWorld()) ? Math.hypot(player.getLocation().getX() - to.getX(), player.getLocation().getZ() - to.getZ()) : 0;
    }

    /**
     * Полоска-компас: метка едет по ней, когда игрок поворачивается; за спиной — стрелка с края.
     * The compass strip: the mark moves along it as the player turns; behind the back — an arrow at the edge.
     */
    static String compass(Location from, Location to) {
        double want = Math.toDegrees(Math.atan2(-(to.getX() - from.getX()), to.getZ() - from.getZ()));
        double turn = ((want - from.getYaw()) % 360 + 540) % 360 - 180;
        int half = 9;
        int mark = (int) Math.round(turn / 90 * half);
        if (Math.abs(turn) > 95) {
            String line = "&8" + "·".repeat(half * 2);
            return turn < 0 ? "&e&l◀◀ " + line + "&7" : line + " &e&l▶▶&7";
        }
        mark = Math.max(-half, Math.min(half, mark));
        String sign = Math.abs(mark) <= 1 ? "&a&l▲" : "&e&l◆";
        return "&8" + "·".repeat(half + mark) + sign + "&8" + "·".repeat(half - mark);
    }

    private void tick(Player player, Run run) {
        if (run.over) {
            return;
        }
        if (run.bar != null && run.bar.isVisible() != this.compass()) {
            run.bar.setVisible(this.compass());
        }
        long left = run.ends - System.currentTimeMillis();
        if (left <= 0) {
            this.end(run, "co-late");
            return;
        }
        if (!run.group.equalsIgnoreCase(this.group(run.uuid))) {
            this.end(run, "co-lost");
            return;
        }
        if (run.to == null) {
            World now = player.getWorld();
            if (run.hub && !run.exact && !now.equals(run.world) && !now.equals(run.from) && now.getEnvironment() == World.Environment.NORMAL) {
                run.world = now; // у карты несколько миров: путь начнётся в том, куда он вышел / the map has several worlds: the way starts in the one he came to
            }
            if (now.equals(run.world) && run.arrived == 0) {
                run.arrived = System.currentTimeMillis();
            }
            if (player.getWorld().equals(run.world) && !run.looking && System.currentTimeMillis() - run.arrived >= 3000L) { // случайный телепорт бывает в два прыжка / a random teleport may take two jumps
                this.find(player, run, () -> {
                    if (run.to != null && !run.over) {
                        this.tell(player, run);
                    } else if (!run.over && run.hub) {
                        run.arrived = System.currentTimeMillis() + 7000L; // посреди региона или моря — попробовать позже / in the middle of a region or a sea — try later
                    } else if (!run.over) {
                        this.end(run, "mx-no-place");
                    }
                });
            } else if (run.bar != null) {
                run.bar.setTitle(this.text(player, "co-bar-world", "%world%", run.world.getName(), "%time%", Airdrop.clock(left)));
                run.bar.setProgress(Math.max(0, Math.min(1, left / (double) (run.ends - run.started))));
            }
            return;
        }
        boolean here = player.getWorld().equals(run.to.getWorld());
        double far = far(player, run.to);
        if (run.bar != null) {
            run.bar.setTitle(Text.color(here ? this.text(player, "co-bar", "%receiver%", run.receiver, "%compass%", compass(player.getLocation(), run.to), "%distance%", String.valueOf((int) far), "%time%", Airdrop.clock(left)) : this.text(player, "co-bar-world", "%world%", run.to.getWorld().getName(), "%time%", Airdrop.clock(left))));
            run.bar.setProgress(Math.max(0, Math.min(1, left / (double) (run.ends - run.started))));
        }
        if (here && far < 48 && run.villager != null && !run.villager.isValid()) {
            this.appear(run);
        }
        if (here && far < 2.5 && Math.abs(player.getLocation().getY() - run.to.getY()) < 3) {
            this.deliver(player, run);
        }
    }

    private void deliver(Player player, Run run) {
        if (run.over) {
            return;
        }
        this.end(run, null);
        Currency currency = this.currency();
        this.plugin.tasks().async(() -> {
            this.accounts().deposit(run.uuid, currency, currency.storageGroup(run.group), run.pay, TxType.COURIER, "courier", null, "courier " + run.distance + " blocks");
            this.send(player, "co-done", "%receiver%", run.receiver, "%pay%", currency.format(run.pay));
        });
        MapEvent.effect(run.to.clone().add(0, 1.8, 0), Particle.HEART, 6, 0.4);
        MapEvent.sound(run.to, "entity.villager.yes", 1f);
        this.did(run.uuid, "courier", null);
    }

    /** null — без сообщения. / null — no message. */
    private void end(Run run, String message) {
        if (run.over) {
            return;
        }
        run.over = true;
        this.runs.remove(run.uuid, run);
        if (run.timer != null) {
            run.timer.cancel();
        }
        if (run.bar != null) {
            run.bar.removeAll();
        }
        Villager villager = run.villager;
        if (villager != null && run.to != null) {
            if (this.plugin.isEnabled()) {
                this.plugin.tasks().locationLater(run.to, () -> MapEvent.remove(villager), message == null ? 60L : 1L);
            } else {
                MapEvent.remove(villager);
            }
        }
        Player player = Bukkit.getPlayer(run.uuid);
        if (message != null && player != null) {
            this.send(player, message);
        }
    }

    void shutdown() {
        List.copyOf(this.runs.values()).forEach(run -> this.end(run, null));
    }

    // ------------------------------------------------------------------ listeners

    @EventHandler(priority = EventPriority.LOWEST)
    public void onReceiver(PlayerInteractEntityEvent event) {
        var data = event.getRightClicked().getPersistentDataContainer();
        String owner = data == null ? null : data.get(this.key, org.bukkit.persistence.PersistentDataType.STRING);
        if (owner == null) {
            return;
        }
        event.setCancelled(true);
        Run run = this.runs.get(event.getPlayer().getUniqueId());
        if (run != null && owner.equals(run.uuid.toString())) {
            this.deliver(event.getPlayer(), run);
        } else if (event.getHand() != org.bukkit.inventory.EquipmentSlot.OFF_HAND && !owner.equals(event.getPlayer().getUniqueId().toString())) {
            this.send(event.getPlayer(), "co-not-you");
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        Run run = this.runs.get(event.getPlayer().getUniqueId());
        if (run == null || !this.config.getBoolean("lose-on-teleport", true) || event.getTo() == null || System.currentTimeMillis() < run.free) {
            return;
        }
        boolean same = event.getFrom().getWorld().equals(event.getTo().getWorld());
        if (run.to == null && same) { // ещё в хабе или только вышел из него / still in the hub or has just come out of it
            if (run.arrived > 0) {
                this.again(run);
            }
            return;
        }
        if (same && event.getFrom().distanceSquared(event.getTo()) < 256) {
            return; // жемчуг и лодка на пару блоков — не телепорт / a pearl or a boat for a few blocks is not a teleport
        }
        if (same && run.hub && System.currentTimeMillis() - run.arrived < 60_000L) {
            this.again(run); // из хаба на спавн карты, оттуда /rtp: путь начнётся там, где он окажется / from the hub to the map's spawn, then /rtp: the way starts where he comes out
            return;
        }
        if (!same && run.to == null && run.group.equalsIgnoreCase(this.plugin.service().groupOfWorld(event.getTo().getWorld().getName()))) {
            run.arrived = 0;
            run.turn++;
            run.looking = false;
            return; // из хаба карты в её мир, где ждёт получатель / from the map's hub to its world, where the receiver waits
        }
        this.end(run, "co-lost");
    }

    /** Искать получателя заново, от нового места. / Look for the receiver again, from the new place. */
    private void again(Run run) {
        Villager old = run.villager;
        Location at = run.to;
        run.turn++;
        run.looking = false;
        run.villager = null;
        run.to = null;
        run.arrived = System.currentTimeMillis();
        run.ends = run.arrived + 900_000L;
        if (old != null && at != null) {
            this.plugin.tasks().location(at, () -> MapEvent.remove(old));
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onDeath(PlayerDeathEvent event) {
        Run run = this.runs.get(event.getEntity().getUniqueId());
        if (run != null && this.config.getBoolean("lose-on-death", true)) {
            this.end(run, "co-lost");
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Run run = this.runs.get(event.getPlayer().getUniqueId());
        if (run != null) {
            this.end(run, null);
        }
    }

    // ------------------------------------------------------------------ command, placeholders

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("courier"), this.commandAliases(List.of()), "ibeconomy.courier") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    Courier.this.open(player);
                } else {
                    this.send(sender, "players-only");
                }
            }
        });
    }

    /** courier_distance, courier_time, courier_left. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("courier_")) {
            return null;
        }
        Run run = player == null ? null : this.runs.get(player.getUniqueId());
        return switch (params) {
            case "courier_distance" -> run == null || run.to == null || player.getPlayer() == null ? "-" : String.valueOf((int) far(player.getPlayer(), run.to));
            case "courier_time" -> run == null ? "-" : Airdrop.clock(run.ends - System.currentTimeMillis());
            case "courier_left" -> player == null ? "-" : String.valueOf(Math.max(0, this.config.getInt("per-day", 5) - this.usedToday(player.getUniqueId())));
            default -> null;
        };
    }
}

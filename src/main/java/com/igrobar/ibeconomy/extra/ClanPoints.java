package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.network.SharedMap;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.5.3: точки захвата: клан стоит в круге capture-seconds — точка его и даёт деньги в казну, пока кто-то из клана в сети.
 * 1.5.3: capture points: a clan stays in the circle for capture-seconds — the point is theirs and pays the bank while anyone is online.
 */
final class ClanPoints implements Listener {
    static final class Point {
        String id = "";
        String group = "";
        String world = "";
        double x;
        double y;
        double z;
        double radius = 6;
        String owner = "";
        long since;
    }

    private final IBEconomy plugin;
    private final ClanSystem clans;
    final SharedMap<Point> points;
    private final NamespacedKey key;
    /** Точка → {клан, секунды}. / Point → {clan, seconds}. */
    private final Map<String, Object[]> capture = new ConcurrentHashMap<>();
    private final Map<String, TextDisplay> labels = new ConcurrentHashMap<>();
    /** «клан|карта» → {накоплено, минут}. / "clan|map" → {collected, minutes}. */
    private final Map<String, Object[]> income = new ConcurrentHashMap<>();
    private boolean started;

    ClanPoints(IBEconomy plugin, ClanSystem clans, Runnable saver) {
        this.plugin = plugin;
        this.clans = clans;
        this.key = new NamespacedKey(plugin, "clan_point");
        this.points = clans.shared("clanpoint", ClanPoints::write, ClanPoints::read, saver);
    }

    static String write(Point p) {
        return Fields.write("group", p.group, "world", p.world, "x", p.x, "y", p.y, "z", p.z, "radius", p.radius, "owner", p.owner, "since", p.since);
    }

    static Point read(String id, String text) {
        try {
            Fields f = Fields.read(text);
            Point p = new Point();
            p.id = id;
            p.group = f.get("group");
            p.world = f.get("world");
            p.x = Double.parseDouble(f.get("x"));
            p.y = Double.parseDouble(f.get("y"));
            p.z = Double.parseDouble(f.get("z"));
            p.radius = Double.parseDouble(f.get("radius", "6"));
            p.owner = f.get("owner", "");
            p.since = f.number("since");
            return p;
        } catch (RuntimeException exception) {
            return null;
        }
    }

    boolean on() {
        return this.clans.part("points");
    }

    void reloaded() {
        if (!this.started) {
            this.started = true;
            this.plugin.tasks().globalTimer(this::second, 80L, 20L);
        }
    }

    private int seconds() {
        return Math.max(1, this.clans.yml().getInt("points.capture-seconds", 300));
    }

    private Location center(Point point) {
        String name = this.plugin.localWorld(point.world);
        World world = name == null ? null : Bukkit.getWorld(name);
        return world == null ? null : new Location(world, point.x, point.y, point.z);
    }

    // ------------------------------------------------------------------ admin

    void create(Player player, String id, double radius) {
        String group = this.clans.group(player.getUniqueId());
        if (!this.clans.onMap(this.clans.yml().getStringList("points.maps"), group)) {
            this.clans.send(player, "cl-point-map", "%maps%", String.join(", ", this.clans.yml().getStringList("points.maps")));
            return;
        }
        Location at = player.getLocation();
        Point point = new Point();
        point.id = id;
        point.group = group;
        point.world = this.plugin.worldKey(at.getWorld().getName());
        point.x = at.getBlockX() + 0.5;
        point.y = at.getBlockY();
        point.z = at.getBlockZ() + 0.5;
        point.radius = Math.min(50, Math.max(1, radius));
        this.plugin.tasks().async(() -> this.clans.send(player, this.points.add(id, point) ? "cl-point-created" : "cl-point-exists", "%point%", id,
                "%radius%", String.valueOf(Math.round(point.radius))));
    }

    void delete(org.bukkit.command.CommandSender sender, String id) {
        Point point = this.points.take(id);
        this.clans.send(sender, point == null ? "cl-point-none" : "cl-point-deleted", "%point%", id);
        this.capture.remove(id);
        TextDisplay label = this.labels.remove(id);
        Location center = point == null ? null : this.center(point);
        if (label != null && center != null) {
            this.plugin.tasks().location(center, label::remove);
        }
    }

    // ------------------------------------------------------------------ every second

    private void second() {
        if (!this.on()) {
            return;
        }
        for (Point point : this.points.values()) {
            Location center = this.center(point);
            if (center != null) {
                this.plugin.tasks().location(center, () -> this.tick(point, center));
            }
        }
    }

    private void tick(Point point, Location center) {
        World world = center.getWorld();
        if (!world.isChunkLoaded(center.getBlockX() >> 4, center.getBlockZ() >> 4)) {
            return;
        }
        Set<Player> here = new HashSet<>();
        Set<String> present = new HashSet<>();
        for (Player player : world.getPlayers()) {
            Location at = player.getLocation();
            if (player.isDead() || player.getGameMode() == org.bukkit.GameMode.SPECTATOR || Math.abs(at.getY() - point.y) > 6
                    || Math.pow(at.getX() - point.x, 2) + Math.pow(at.getZ() - point.z, 2) > point.radius * point.radius) {
                continue;
            }
            here.add(player);
            Clan clan = this.clans.clanOf(player.getUniqueId());
            if (clan != null) {
                present.add(clan.id);
            }
        }
        this.step(point, present, here);
        this.ring(point, center, here.isEmpty() ? 12 : 32);
        this.label(point, center);
        for (Player player : here) {
            String text = this.status(point, present, player);
            this.plugin.tasks().player(player, () -> player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(Text.color(text))));
        }
    }

    /** Один шаг захвата: стоит один клан — секунда ему; двое — спор; никого — захват тает. / One step of a capture. */
    void step(Point point, Set<String> present, Set<Player> here) {
        Object[] now = this.capture.get(point.id);
        if (present.size() != 1) {
            if (present.isEmpty() && now != null) {
                int left = (int) now[1] - 2;
                if (left <= 0) {
                    this.capture.remove(point.id);
                } else {
                    this.capture.put(point.id, new Object[] {now[0], left});
                }
            }
            return;
        }
        String id = present.iterator().next();
        if (id.equals(point.owner)) {
            this.capture.remove(point.id);
            return;
        }
        if (this.owned(id, point.group) >= Math.max(1, this.clans.yml().getInt("points.per-clan", 1))) {
            return;
        }
        int have = now != null && now[0].equals(id) ? (int) now[1] + 1 : 1;
        if (have < this.seconds()) {
            this.capture.put(point.id, new Object[] {id, have});
            return;
        }
        this.capture.remove(point.id);
        this.plugin.tasks().async(() -> this.taken(point, id));
    }

    private void taken(Point point, String id) {
        Clan clan = this.clans.byId(id);
        Clan old = this.clans.byId(point.owner);
        String was = point.owner;
        if (clan == null || this.points.change(point.id, p -> {
            if (!p.owner.equals(was)) {
                return false;
            }
            p.owner = id;
            p.since = System.currentTimeMillis();
            return true;
        }) == null) {
            return;
        }
        if (old != null) {
            this.payout(old.id + "|" + point.group);
        }
        this.clans.log(id, "point-taken", "", "", point.group, point.id);
        this.clans.sayMap(point.group, "cl-point-taken", "%clan%", clan.name, "%point%", point.id);
    }

    int owned(String clan, String group) {
        return (int) this.points.values().stream().filter(p -> p.owner.equals(clan) && p.group.equalsIgnoreCase(group)).count();
    }

    private String status(Point point, Set<String> present, Player player) {
        Object[] now = this.capture.get(point.id);
        Clan own = this.clans.clanOf(player.getUniqueId());
        if (own == null) {
            return this.plugin.lang().get(player, "clan-none");
        }
        if (point.owner.equals(own.id) && now == null) {
            return this.plugin.lang().get(player, "cl-point-yours", "%point%", point.id);
        }
        if (present.size() > 1) {
            return this.plugin.lang().get(player, "cl-point-fight");
        }
        if (!point.owner.equals(own.id) && this.owned(own.id, point.group) >= Math.max(1, this.clans.yml().getInt("points.per-clan", 1))) {
            return this.plugin.lang().get(player, "cl-point-limit");
        }
        return this.plugin.lang().get(player, "cl-point-capture", "%bar%", ProgressBar.of(now == null ? 0 : (int) now[1], this.seconds()));
    }

    private void ring(Point point, Location center, int count) {
        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2 * i / count;
            center.getWorld().spawnParticle(Particle.END_ROD, point.x + Math.cos(angle) * point.radius, point.y + 0.3, point.z + Math.sin(angle) * point.radius, 1, 0, 0, 0, 0);
        }
    }

    private void label(Point point, Location center) {
        Clan owner = this.clans.byId(point.owner);
        Object[] now = this.capture.get(point.id);
        Clan taking = now == null ? null : this.clans.byId((String) now[0]);
        String text = Text.color("&6&l⚑ " + point.id + "\n" + (owner == null ? this.plugin.lang().server("cl-point-free")
                : this.clans.tag(owner) + " &f" + owner.name) + (taking == null ? "" : "\n&f" + taking.name + " " + ProgressBar.of((int) now[1], this.seconds())));
        TextDisplay label = this.labels.get(point.id);
        HoloCare.heal(label, "point:" + point.id);
        if (label != null && label.isValid()) {
            label.setText(text);
            return;
        }
        this.labels.put(point.id, center.getWorld().spawn(center.clone().add(0, 3, 0), TextDisplay.class, spawned -> {
            spawned.setPersistent(false);
            spawned.setBillboard(Display.Billboard.CENTER);
            spawned.setAlignment(TextDisplay.TextAlignment.CENTER);
            spawned.setShadowed(true);
            spawned.setLineWidth(300);
            spawned.setText(text);
            spawned.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, point.id);
        }));
    }

    @EventHandler
    public void onChunkLoad(ChunkLoadEvent event) {
        for (Entity entity : event.getChunk().getEntities()) {
            if (entity instanceof TextDisplay display && display.getPersistentDataContainer().has(this.key, PersistentDataType.STRING)
                    && this.labels.get(display.getPersistentDataContainer().get(this.key, PersistentDataType.STRING)) != display) {
                display.remove();
            }
        }
    }

    // ------------------------------------------------------------------ income (once a minute, background)

    void minute() {
        if (!this.on()) {
            return;
        }
        BigDecimal hour = Money.parse(this.clans.yml().getString("points.income-per-hour", "1000"));
        if (hour == null || hour.signum() <= 0) {
            return;
        }
        BigDecimal part = hour.divide(BigDecimal.valueOf(60), 8, java.math.RoundingMode.DOWN);
        for (Point point : this.points.values()) {
            Clan clan = this.clans.byId(point.owner);
            // платит тот сервер, где точка / paid by the server that has the point
            if (clan != null && this.plugin.localWorld(point.world) != null && this.clans.online(clan) > 0) {
                String where = clan.id + "|" + point.group;
                Object[] now = this.income.merge(where, new Object[] {part, 1}, (a, b) -> new Object[] {((BigDecimal) a[0]).add((BigDecimal) b[0]), (int) a[1] + 1});
                if ((int) now[1] >= 60) {
                    this.payout(where);
                }
            }
        }
    }

    private void payout(String where) {
        Object[] sum = this.income.remove(where);
        int bar = where.indexOf('|');
        Clan clan = sum == null ? null : this.clans.byId(where.substring(0, bar));
        if (clan != null) {
            this.clans.income(clan, where.substring(bar + 1), ((BigDecimal) sum[0]).setScale(2, java.math.RoundingMode.HALF_UP), "point", "");
        }
    }

    void clanGone(String id) {
        this.income.keySet().removeIf(where -> where.startsWith(id + "|"));
        for (Point point : this.points.values()) {
            if (point.owner.equals(id)) {
                this.points.change(point.id, p -> {
                    p.owner = "";
                    return true;
                });
            }
        }
    }

    void wiped(List<String> maps) {
        this.income.keySet().removeIf(where -> maps.stream().anyMatch(map -> where.toLowerCase(Locale.ROOT).endsWith("|" + map.toLowerCase(Locale.ROOT))));
        for (Point point : this.points.values()) {
            if (!point.owner.isEmpty() && maps.stream().anyMatch(point.group::equalsIgnoreCase)) {
                this.points.change(point.id, p -> {
                    p.owner = "";
                    return true;
                });
            }
        }
    }

    void shutdown() {
        List.copyOf(this.income.keySet()).forEach(this::payout);
        for (TextDisplay label : this.labels.values()) {
            try {
                label.remove();
            } catch (RuntimeException ignored) {
                // Folia при выключении / Folia while stopping
            }
        }
        this.labels.clear();
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;

/**
 * 1.5.6: Shift+правый клик админа по голограмме, жителю, статуе, кейсу или надписи дома сразу открывает их карточку из /ibe editor.
 * Игра не сообщает серверу о правом клике пустой рукой в воздух, а голограмма для неё — воздух. Поэтому, пока админ держит Shift
 * и смотрит на такую вещь, перед ним стоит невидимая область клика: её видит только он, без Shift её нет.
 * 1.5.6: an admin's Shift+right click on a hologram, a villager, a statue, a case or a house label opens its card from /ibe editor at once.
 * The game doesn't tell the server about a right click into the air with an empty hand, and a hologram is air to it. So while the admin
 * holds Shift and looks at such a thing, an invisible click area stands in front of him: only he has it, and without Shift it is gone.
 */
final class QuickEdit implements Listener {
    static final String PERMISSION = "ibeconomy.quickedit";
    private static final double REACH = 6;
    /** Размер области клика в блоках. / The click area size in blocks. */
    private static final float AREA = 1f;

    private record Hit(double far, Consumer<Player> open) {
    }

    private final IBEconomy plugin;
    /** Когда у игрока уже открылась карточка: один щелчок приходит несколькими событиями. / When a card was opened: one click comes as several events. */
    private final Map<UUID, Long> opened = new ConcurrentHashMap<>();
    /** Админ держит Shift: его область клика. / The admin holds Shift: his click area. */
    private final Map<UUID, Interaction> areas = new ConcurrentHashMap<>();
    private final Set<UUID> aiming = ConcurrentHashMap.newKeySet();

    QuickEdit(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private boolean allowed(Player player) {
        return player.isSneaking() && this.may(player);
    }

    private boolean may(Player player) {
        return this.plugin.getConfig().getBoolean("quick-edit.enabled", true)
                && player.hasPermission(PERMISSION) && player.hasPermission("ibeconomy.admin");
    }

    /** Открыть карточку того, на что смотрит админ; true — щелчок уже занят. / Open the card of what the admin looks at; true — the click is taken. */
    boolean open(Player player) {
        if (!this.allowed(player)) {
            return false;
        }
        long now = System.currentTimeMillis();
        if (now - this.opened.getOrDefault(player.getUniqueId(), 0L) < 500) {
            return true;
        }
        Hit hit = this.find(player);
        if (hit == null) {
            return false;
        }
        this.opened.put(player.getUniqueId(), now);
        this.plugin.tasks().player(player, () -> {
            this.plugin.extras().editor().placed().fromWorld(player);
            hit.open().accept(player);
        });
        return true;
    }

    private Hit find(Player player) {
        Location eye = player.getEyeLocation();
        // за стеной не ищем / nothing behind a wall
        RayTraceResult wall = eye.getWorld().rayTraceBlocks(eye, eye.getDirection(), REACH);
        double reach = wall == null ? REACH : wall.getHitPosition().distance(eye.toVector()) + 0.3;
        PlacedEditor cards = this.plugin.extras().editor().placed();
        Hit best = null;
        if (player.hasPermission("ibeconomy.trader.admin")) {
            Traders traders = this.plugin.extras().traders();
            for (String id : traders.ids()) {
                Traders.Trader trader = traders.get(id);
                if (trader != null) {
                    best = this.nearer(best, eye, trader.location, 0.5, 0, 3.3, reach, who -> cards.trader(who, id, 0));
                }
            }
        }
        if (player.hasPermission("ibeconomy.statues.admin")) {
            for (TopStatues.Statue statue : this.plugin.extras().statues().placed(player)) {
                if (statue.world.equalsIgnoreCase(eye.getWorld().getName())) {
                    best = this.nearer(best, eye, new Location(eye.getWorld(), statue.x, statue.y, statue.z), 0.5, 0, 2.8, reach,
                            who -> this.plugin.extras().editor().statue(who, statue.id, 0));
                }
            }
        }
        if (player.hasPermission("ibeconomy.case.admin")) {
            Cases cases = this.plugin.extras().cases();
            for (String id : cases.placedIds()) {
                Cases.Placed one = cases.placedCase(id);
                if (one != null && one.block != null) {
                    // блок и надпись над ним / the block and the label above it
                    Location middle = one.block.clone().add(one.block.getX() == Math.floor(one.block.getX()) ? 0.5 : 0, 0, one.block.getZ() == Math.floor(one.block.getZ()) ? 0.5 : 0);
                    best = this.nearer(best, eye, middle, 0.5, 0, 2.2, reach, who -> cards.placedCase(who, id, 0));
                }
            }
        }
        if (player.hasPermission("ibeconomy.holo")) {
            Holograms holograms = this.plugin.extras().holograms();
            for (Holograms.Holo holo : holograms.placed(player)) {
                double[] size = holograms.sizeOf(holo);
                best = this.nearer(best, eye, holo.location, size[0], -0.1, size[1], reach, who -> cards.holo(who, holo.id(), 0, true));
            }
        }
        RealtyMarket market = this.plugin.extras().realty();
        if (market.enabled() && player.hasPermission(RealtyEditor.PERMISSION)) {
            Holograms holograms = this.plugin.extras().holograms();
            for (Holograms.Holo holo : holograms.labels(RealtyLabels.PREFIX)) {
                double[] size = holograms.sizeOf(holo);
                long id = Long.parseLong(holo.name.split("#")[1]);
                best = this.nearer(best, eye, holo.location, size[0], -0.1, size[1], reach, who -> cards.realty.card(who, id, 0));
            }
        }
        return best;
    }

    private Hit nearer(Hit best, Location eye, Location at, double half, double from, double height, double reach, Consumer<Player> open) {
        if (at == null || at.getWorld() == null || !at.getWorld().equals(eye.getWorld()) || at.distanceSquared(eye) > 400) {
            return best;
        }
        BoundingBox box = new BoundingBox(at.getX() - half, at.getY() + from, at.getZ() - half, at.getX() + half, at.getY() + height, at.getZ() + half);
        double far = 0;
        if (!box.contains(eye.toVector())) {
            RayTraceResult hit = box.rayTrace(eye.toVector(), eye.getDirection(), reach);
            if (hit == null) {
                return best;
            }
            far = hit.getHitPosition().distance(eye.toVector());
        }
        return best == null || far < best.far() ? new Hit(far, open) : best;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onEntity(PlayerInteractEntityEvent event) {
        if (event.getHand() == EquipmentSlot.HAND && this.open(event.getPlayer()) || event.getRightClicked().equals(this.areas.get(event.getPlayer().getUniqueId()))) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onEntityAt(PlayerInteractAtEntityEvent event) {
        this.onEntity(event);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBlock(PlayerInteractEvent event) {
        if (event.getHand() == EquipmentSlot.HAND && (event.getAction() == Action.RIGHT_CLICK_BLOCK || event.getAction() == Action.RIGHT_CLICK_AIR)
                && event.getPlayer().getInventory().getItemInMainHand().getType().isAir() && this.open(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    // ------------------------------------------------------------------ the click area

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSneak(PlayerToggleSneakEvent event) {
        Player player = event.getPlayer();
        if (event.isSneaking() && this.may(player) && this.aiming.add(player.getUniqueId())) {
            this.plugin.tasks().playerLater(player, () -> this.aim(player), 1L);
        }
    }

    /** Пока держит Shift: смотрит на вещь — область перед глазами, отвёл взгляд — убрать. / While Shift is held: looks at a thing — the area is before the eyes, looks away — it is gone. */
    private void aim(Player player) {
        UUID uuid = player.getUniqueId();
        Hit hit = player.isOnline() && this.allowed(player) ? this.find(player) : null;
        if (hit == null) {
            this.clear(uuid);
        } else {
            this.place(player, hit);
        }
        if (player.isOnline() && this.allowed(player)) {
            this.plugin.tasks().playerLater(player, () -> this.aim(player), 2L);
        } else {
            this.aiming.remove(uuid);
        }
    }

    private void place(Player player, Hit hit) {
        // рядом с глазами: до сущности дотянуться можно только на 3 блока / near the eyes: an entity can only be reached within 3 blocks
        Location at = player.getEyeLocation();
        at.add(at.getDirection().multiply(Math.min(1.5, hit.far()))).subtract(0, AREA / 2, 0);
        at.setYaw(0f);
        at.setPitch(0f);
        Interaction area = this.areas.get(player.getUniqueId());
        if (area != null && area.isValid() && area.getWorld().equals(at.getWorld())) {
            if (area.getLocation().distanceSquared(at) < 0.01) {
                return;
            }
            try {
                area.teleport(at);
                return;
            } catch (UnsupportedOperationException folia) {
                // Folia: ставим заново / Folia: place it anew
            }
        }
        this.clear(player.getUniqueId());
        area = at.getWorld().spawn(at, Interaction.class, spawned -> {
            spawned.setPersistent(false);
            spawned.setVisibleByDefault(false);
            spawned.setResponsive(true);
            spawned.setInteractionWidth(AREA);
            spawned.setInteractionHeight(AREA);
        });
        player.showEntity(this.plugin, area);
        this.areas.put(player.getUniqueId(), area);
    }

    private void clear(UUID uuid) {
        Interaction area = this.areas.remove(uuid);
        if (area != null) {
            this.plugin.tasks().location(area.getLocation(), area::remove);
        }
    }

    void shutdown() {
        for (Interaction area : this.areas.values()) {
            try {
                area.remove();
            } catch (RuntimeException ignored) {
                // чужой поток Folia: область и так не сохраняется / a foreign Folia thread: the area isn't saved anyway
            }
        }
        this.areas.clear();
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.opened.remove(event.getPlayer().getUniqueId());
        this.aiming.remove(event.getPlayer().getUniqueId());
        this.clear(event.getPlayer().getUniqueId());
    }
}

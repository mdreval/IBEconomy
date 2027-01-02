package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.6.2: самоподжигающийся динамит: поджигается сам, когда его ставят; мощный ещё и ломает обсидиан с шансом. Где ставить и взрывать нельзя, решают приваты.
 * 1.6.2: self-igniting TNT: it lights itself when placed; the strong one also breaks obsidian with a chance. Claims decide where it may be placed and explode.
 */
final class SpecialTnt implements Listener {
    private static final double REACH = 3.5;
    private static final List<Material> HARD = List.of(Material.OBSIDIAN, Material.CRYING_OBSIDIAN);
    private final IBEconomy plugin;

    SpecialTnt(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private static NamespacedKey key(IBEconomy plugin) {
        return new NamespacedKey(plugin, "self_tnt");
    }

    static void mark(IBEconomy plugin, ItemMeta meta, int chance) {
        meta.getPersistentDataContainer().set(key(plugin), PersistentDataType.INTEGER, Math.max(0, Math.min(100, chance)));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        ItemMeta meta = event.getItemInHand().getType() == Material.TNT && event.getItemInHand().hasItemMeta() ? event.getItemInHand().getItemMeta() : null;
        Integer chance = meta == null ? null : meta.getPersistentDataContainer().get(key(this.plugin), PersistentDataType.INTEGER);
        if (chance == null) {
            return;
        }
        Block block = event.getBlockPlaced();
        Player player = event.getPlayer();
        Location at = block.getLocation().add(0.5, 0, 0.5);
        this.plugin.tasks().locationLater(block.getLocation(), () -> {
            if (block.getType() != Material.TNT) {
                return;
            }
            block.setType(Material.AIR);
            at.getWorld().spawn(at, TNTPrimed.class, tnt -> {
                tnt.setSource(player);
                tnt.getPersistentDataContainer().set(key(this.plugin), PersistentDataType.INTEGER, chance);
            });
            at.getWorld().playSound(at, "minecraft:entity.tnt.primed", 1f, 1f);
        }, 1);
    }

    /** Обсидиан добавляется первым: приваты следом вычёркивают из взрыва всё чужое. / Obsidian is added first: claims then strike out of the explosion everything that isn't allowed. */
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onExplode(EntityExplodeEvent event) {
        Integer chance = event.getEntity() instanceof TNTPrimed tnt ? tnt.getPersistentDataContainer().get(key(this.plugin), PersistentDataType.INTEGER) : null;
        if (chance == null || chance <= 0) {
            return;
        }
        Location at = event.getLocation();
        Block centre = at.getBlock();
        int reach = (int) Math.ceil(REACH);
        for (int x = -reach; x <= reach; x++) {
            for (int y = -reach; y <= reach; y++) {
                for (int z = -reach; z <= reach; z++) {
                    Block block = x * x + y * y + z * z > REACH * REACH ? null : centre.getRelative(x, y, z);
                    if (block != null && HARD.contains(block.getType()) && ThreadLocalRandom.current().nextInt(100) < chance && !event.blockList().contains(block)
                            && this.plugin.extras().privateBlocks().core(block) == null && this.plugin.extras().clanSystem().bases.heart(block) == null) {
                        event.blockList().add(block);
                    }
                }
            }
        }
    }
}

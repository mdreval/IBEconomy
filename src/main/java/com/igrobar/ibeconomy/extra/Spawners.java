package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.List;
import java.util.Locale;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.5.4: спавнеры из магазина помнят своего моба: моб записан на предмете и ставится вместе с блоком. Купленный спавнер можно
 * забрать киркой с «Шёлковым касанием» (spawners.silk-touch).
 * 1.5.4: shop spawners remember their mob: it is stored on the item and set with the block. A bought spawner can be picked up with a
 * Silk Touch pickaxe (spawners.silk-touch).
 */
final class Spawners implements Listener {
    private final IBEconomy plugin;

    Spawners(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private static NamespacedKey key(IBEconomy plugin) {
        return new NamespacedKey(plugin, "spawner");
    }

    static EntityType type(String name) {
        try {
            return name == null ? null : EntityType.valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException unknown) {
            return null; // нет такого моба на этой версии / no such mob on this version
        }
    }

    /** Предмет-спавнер с мобом; название — на языке сервера («Спавнер: Зомби»). / A spawner item with its mob. */
    static ItemStack create(IBEconomy plugin, EntityType mob, int amount) {
        ItemStack item = new ItemStack(Material.SPAWNER, Math.max(1, amount));
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        try {
            if (meta instanceof BlockStateMeta state && state.getBlockState() instanceof CreatureSpawner spawner) {
                spawner.setSpawnedType(mob);
                state.setBlockState(spawner);
            }
        } catch (RuntimeException ignored) {
            // моб всё равно записан ниже / the mob is stored below anyway
        }
        meta.getPersistentDataContainer().set(key(plugin), PersistentDataType.STRING, mob.name());
        name(meta, plugin, mob);
        item.setItemMeta(meta);
        return item;
    }

    private static void name(ItemMeta meta, IBEconomy plugin, EntityType mob) {
        try {
            // название моба — на языке каждого игрока / the mob's name — in every player's own language
            meta.displayName(net.kyori.adventure.text.Component.translatable("block.minecraft.spawner")
                    .append(net.kyori.adventure.text.Component.text(": ")).append(net.kyori.adventure.text.Component.translatable(mob.translationKey()))
                    .color(net.kyori.adventure.text.format.NamedTextColor.YELLOW).decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
        } catch (Throwable old) {
            meta.setDisplayName(plugin.lang().server("ss-spawner", "%mob%", mob.name().toLowerCase(Locale.ROOT).replace('_', ' ')));
        }
    }

    static EntityType of(IBEconomy plugin, ItemStack item) {
        if (item == null || item.getType() != Material.SPAWNER || !item.hasItemMeta()) {
            return null;
        }
        return type(item.getItemMeta().getPersistentDataContainer().get(key(plugin), PersistentDataType.STRING));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        EntityType mob = of(this.plugin, event.getItemInHand());
        if (mob == null) {
            return;
        }
        Block block = event.getBlockPlaced();
        // на следующем тике: ядро само пишет данные предмета после события / next tick: the server writes the item's data after the event
        this.plugin.tasks().locationLater(block.getLocation(), () -> {
            if (block.getState() instanceof CreatureSpawner spawner) {
                spawner.setSpawnedType(mob);
                spawner.getPersistentDataContainer().set(key(this.plugin), PersistentDataType.STRING, mob.name());
                spawner.update(true, false);
            }
        }, 1L);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (event.getBlock().getType() != Material.SPAWNER || !(event.getBlock().getState() instanceof CreatureSpawner spawner)) {
            return;
        }
        EntityType mob = type(spawner.getPersistentDataContainer().get(key(this.plugin), PersistentDataType.STRING));
        Player player = event.getPlayer();
        if (mob == null || player.getGameMode() == GameMode.CREATIVE || !this.plugin.extras().serverShop().config.getBoolean("spawners.silk-touch", true)) {
            return;
        }
        ItemStack tool = player.getInventory().getItemInMainHand();
        org.bukkit.enchantments.Enchantment silk = CustomMenus.enchantment("silk_touch");
        if (silk == null || !tool.getType().name().endsWith("_PICKAXE") || tool.getEnchantmentLevel(silk) <= 0) {
            return;
        }
        // CMI сам отдаёт спавнер тем, у кого есть право: второй не выдаём / CMI hands the spawner over itself: no second one
        if (org.bukkit.Bukkit.getPluginManager().isPluginEnabled("CMI") && player.hasPermission("cmi.dropspawner")) {
            return;
        }
        event.setExpToDrop(0);
        event.setDropItems(false);
        EntityType now = spawner.getSpawnedType() == null ? mob : spawner.getSpawnedType();
        event.getBlock().getWorld().dropItemNaturally(event.getBlock().getLocation(), create(this.plugin, now, 1));
    }

    static List<String> known() {
        return java.util.Arrays.stream(EntityType.values()).filter(type -> type.isAlive() && type.isSpawnable()).map(type -> type.name().toLowerCase(Locale.ROOT)).toList();
    }
}

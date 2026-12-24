package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.gui.MenuHolder;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/** Меню подтверждения: зелёная — да, красная — нет. / Confirmation menu: green — yes, red — no. */
public final class ConfirmMenu implements MenuHolder {
    private final Runnable onConfirm;
    private Inventory inventory;

    private final Runnable onGift;

    private ConfirmMenu(Runnable onConfirm, Runnable onGift) {
        this.onConfirm = onConfirm;
        this.onGift = onGift;
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    /** Открыть в потоке игрока. / Open on the player's thread. */
    public static void open(IBEconomy plugin, Player player, String description, Runnable onConfirm) {
        open(plugin, player, description, onConfirm, null);
    }

    /** onGift — кнопка «Подарить другу» (null — нет). / onGift — the "Give to a friend" button (null — none). */
    public static void open(IBEconomy plugin, Player player, String description, Runnable onConfirm, Runnable onGift) {
        plugin.tasks().player(player, () -> {
            ConfirmMenu menu = new ConfirmMenu(onConfirm, onGift);
            menu.inventory = Bukkit.createInventory(menu, 27, plugin.lang().get(player, "menu-confirm-title"));
            menu.inventory.setItem(11, item(Material.LIME_WOOL, plugin.lang().get(player, "menu-confirm-yes"), List.of(description)));
            menu.inventory.setItem(13, item(Material.PAPER, description, List.of("§7" + plugin.lang().get(player, "ht-confirm"))));
            menu.inventory.setItem(15, item(Material.RED_WOOL, plugin.lang().get(player, "menu-confirm-no"), List.of()));
            if (onGift != null) {
                menu.inventory.setItem(22, item(Material.CAKE, plugin.lang().get(player, "gift-button"), List.of(plugin.lang().get(player, "gift-button-lore").split("\n"))));
            }
            com.igrobar.ibeconomy.extra.Look.dress(menu.inventory, 0);
            player.openInventory(menu.inventory);
        });
    }

    private static ItemStack item(Material material, String name, List<String> lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }

    @Override
    public void click(IBEconomy plugin, Player player, int slot, boolean shift, boolean right) {
        if (slot == 11) {
            player.closeInventory();
            plugin.tasks().async(this.onConfirm);
        } else if (slot == 22 && this.onGift != null) {
            this.onGift.run();
        } else if (slot == 15) {
            player.closeInventory();
            plugin.lang().send(player, "confirm-cancelled");
        }
    }
}

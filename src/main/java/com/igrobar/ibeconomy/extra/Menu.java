package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.gui.MenuHolder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

/** Простое меню: предмет в ячейке + действие по клику. / Simple menu: item in a slot + click action. */
public final class Menu implements MenuHolder {

    /** Клик игрока. / A player's click. */
    public record Click(Player player, boolean right, boolean shift) {
    }

    private final Inventory inventory;
    private final Map<Integer, Consumer<Click>> actions = new HashMap<>();
    private Consumer<Player> onClose;
    /** 1.4.4: кнопка «Главное меню» внизу слева, если ячейка свободна. / The Main menu button bottom-left if the slot is free. */
    private boolean home = true;

    public Menu(int rows, String title) {
        String cut = title.length() > 64 ? title.substring(0, 64) : title;
        this.inventory = Bukkit.createInventory(this, Math.max(1, Math.min(6, rows)) * 9, cut);
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    public int size() {
        return this.inventory.getSize();
    }

    public Menu set(int slot, ItemStack item, Consumer<Click> action) {
        if (slot < 0 || slot >= this.inventory.getSize()) {
            return this;
        }
        this.inventory.setItem(slot, item);
        if (action == null) {
            this.actions.remove(slot);
        } else {
            this.actions.put(slot, action);
        }
        return this;
    }

    /** Без кнопки «Главное меню» (само главное меню). / Without the Main menu button (the main menu itself). */
    public Menu noHome() {
        this.home = false;
        return this;
    }

    public void open(Player player) {
        if (this.home && this.inventory.getSize() >= 18) {
            int slot = this.inventory.getSize() - 9;
            ItemStack current = this.inventory.getItem(slot);
            if ((current == null || current.getType() == Material.AIR) && !this.actions.containsKey(slot)) {
                IBEconomy plugin = org.bukkit.plugin.java.JavaPlugin.getPlugin(IBEconomy.class);
                ItemStack item = MainMenu.homeItem(plugin, player);
                if (item != null) {
                    this.set(slot, item, click -> MainMenu.goHome(plugin, click.player()));
                }
            }
        }
        player.openInventory(this.inventory);
    }

    /** Что сделать, когда игрок закрыл меню. / What to do when the player closes the menu. */
    public Menu onClose(Consumer<Player> action) {
        this.onClose = action;
        return this;
    }

    /** Вызывается слушателем при закрытии. / Called by the listener on close. */
    public void closed(Player player) {
        Consumer<Player> action = this.onClose;
        if (action != null) {
            this.onClose = null;
            action.accept(player);
        }
    }

    @Override
    public void click(IBEconomy plugin, Player player, int slot, boolean shift, boolean right) {
        Consumer<Click> action = this.actions.get(slot);
        if (action != null) {
            action.accept(new Click(player, right, shift));
        }
    }

    // ------------------------------------------------------------------ items

    public static ItemStack item(Material material, String name, List<String> lore) {
        ItemStack item = new ItemStack(material == null ? Material.PAPER : material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            if (lore != null && !lore.isEmpty()) {
                meta.setLore(lore);
            }
            item.setItemMeta(meta);
        }
        return item;
    }

    public static ItemStack head(UUID owner, String name, List<String> lore) {
        ItemStack item = item(Material.PLAYER_HEAD, name, lore);
        if (owner != null && item.getItemMeta() instanceof SkullMeta skull) {
            try {
                skull.setOwningPlayer(Bukkit.getOfflinePlayer(owner));
                item.setItemMeta(skull);
            } catch (Throwable ignored) {
                // голова без скина / head without a skin
            }
        }
        return item;
    }

    public static Material material(String name, Material fallback) {
        Material material = name == null ? null : Material.matchMaterial(name);
        return material == null ? fallback : material;
    }
}

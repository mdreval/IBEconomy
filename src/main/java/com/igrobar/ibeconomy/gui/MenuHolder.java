package com.igrobar.ibeconomy.gui;

import com.igrobar.ibeconomy.IBEconomy;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;

/** Меню плагина с обработкой кликов. / Plugin menu that handles clicks. */
public interface MenuHolder extends InventoryHolder {
    void click(IBEconomy plugin, Player player, int slot, boolean shift, boolean right);

    /** 1.4.5: клик с видом (средняя кнопка, Q...). / A click with its type (middle button, Q...). */
    default void click(IBEconomy plugin, Player player, int slot, org.bukkit.event.inventory.ClickType type) {
        this.click(plugin, player, slot, type.isShiftClick(), type.isRightClick());
    }
}

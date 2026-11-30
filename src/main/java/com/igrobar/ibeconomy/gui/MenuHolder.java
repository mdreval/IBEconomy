package com.igrobar.ibeconomy.gui;

import com.igrobar.ibeconomy.IBEconomy;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;

/** Меню плагина с обработкой кликов. / Plugin menu that handles clicks. */
public interface MenuHolder extends InventoryHolder {
    void click(IBEconomy plugin, Player player, int slot, boolean shift, boolean right);
}

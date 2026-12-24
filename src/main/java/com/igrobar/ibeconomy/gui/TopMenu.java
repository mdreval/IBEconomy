package com.igrobar.ibeconomy.gui;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

/** Меню топа с головами игроков. / Top menu with player heads. */
public final class TopMenu implements InventoryHolder {
    private static final int PER_PAGE = 45;
    private final Currency currency;
    private final String group;
    private final int page;
    private Inventory inventory;

    private TopMenu(Currency currency, String group, int page) {
        this.currency = currency;
        this.group = group;
        this.page = page;
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    public static void open(IBEconomy plugin, Player player, Currency currency, String group, int requestedPage) {
        List<Rows.Top> top = plugin.top().top(currency, group);
        int pages = Math.max(1, (top.size() + PER_PAGE - 1) / PER_PAGE);
        int page = Math.max(0, Math.min(requestedPage, pages - 1));
        TopMenu menu = new TopMenu(currency, group, page);
        String map = currency.perWorldGroup() ? plugin.groupDisplayName(currency.storageGroup(group), player) : "-";
        String title = plugin.lang().get(player, "menu-top-title", "%currency%", currency.namePlural(), "%map%", map,
                "%page%", String.valueOf(page + 1), "%pages%", String.valueOf(pages));
        Inventory inventory = Bukkit.createInventory(menu, 54, title.length() > 64 ? title.substring(0, 64) : title);
        menu.inventory = inventory;
        for (int i = 0; i < PER_PAGE; i++) {
            int index = page * PER_PAGE + i;
            if (index >= top.size()) {
                break;
            }
            Rows.Top entry = top.get(index);
            ItemStack head = new ItemStack(Material.PLAYER_HEAD);
            ItemMeta meta = head.getItemMeta();
            if (meta instanceof SkullMeta skull) {
                try {
                    skull.setOwningPlayer(Bukkit.getOfflinePlayer(entry.uuid()));
                } catch (Throwable ignored) {
                    // голова без скина
                }
            }
            if (meta != null) {
                meta.setDisplayName(plugin.lang().get(player, "menu-top-entry", "%position%", String.valueOf(index + 1),
                        "%player%", entry.name() == null ? "?" : entry.name()));
                List<String> lore = new ArrayList<>();
                lore.add(plugin.lang().get(player, "menu-top-entry-lore", "%amount%", currency.format(entry.balance())));
                meta.setLore(lore);
                head.setItemMeta(meta);
            }
            inventory.setItem(i, head);
        }
        if (page > 0) {
            inventory.setItem(45, button(Material.ARROW, plugin.lang().get(player, "menu-previous")));
        }
        if (page < pages - 1) {
            inventory.setItem(53, button(Material.ARROW, plugin.lang().get(player, "menu-next")));
        }
        int position = plugin.top().position(currency, group, player.getUniqueId());
        Material icon = Material.matchMaterial(currency.icon());
        ItemStack info = button(icon == null ? Material.GOLD_INGOT : icon, plugin.lang().get(player, "menu-top-you",
                "%amount%", com.igrobar.ibeconomy.config.WorldGroups.SERVER.equals(group) && currency.perWorldGroup()
                        // весь сервер: сумма из топа, отдельного счёта «*» нет / the whole server: the sum from the top, there is no "*" account
                        ? position == 0 ? "-" : currency.format(top.get(position - 1).balance())
                        : currency.format(plugin.service().accounts().balance(player.getUniqueId(), currency, group)),
                "%position%", position == 0 ? "-" : String.valueOf(position)));
        inventory.setItem(49, info);
        ItemStack home = com.igrobar.ibeconomy.extra.MainMenu.homeItem(plugin, player);
        if (home != null) {
            inventory.setItem(46, home); // 1.5.1: назад / back
        }
        com.igrobar.ibeconomy.extra.Look.dress(inventory, 0);
        player.openInventory(inventory);
    }

    private static ItemStack button(Material material, String name) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            item.setItemMeta(meta);
        }
        return item;
    }

    /** Слушатель кликов по всем меню плагина. / Click listener for all plugin menus. */
    public static final class Clicks implements Listener {
        private final IBEconomy plugin;

        public Clicks(IBEconomy plugin) {
            this.plugin = plugin;
        }

        /** Запретить клик целиком, со всеми переносами. / Deny the click with every kind of move. */
        private static void deny(InventoryClickEvent event) {
            event.setCancelled(true);
            event.setResult(org.bukkit.event.Event.Result.DENY);
        }

        /**
         * 1.5.3: действие кнопки — на следующем тике, а не внутри клика: если меню закрыть прямо в клике, при Shift значок
         * мог остаться в инвентаре. Если предмет меню всё же попал к игроку, он убирается до действия.
         * 1.5.3: the button acts on the next tick, not inside the click: closing the menu right in the click could leave the
         * icon in the inventory on Shift. If a menu item still got to the player, it is removed before the action.
         */
        private void later(Player player, InventoryHolder holder, ItemStack icon, Runnable action) {
            ItemStack look = icon == null || icon.getType().isAir() || !icon.hasItemMeta() ? null : icon.clone();
            int had = look == null ? 0 : count(player, look);
            this.plugin.tasks().playerLater(player, () -> {
                if (!player.isOnline()) {
                    return;
                }
                if (look != null) {
                    int extra = count(player, look) - had;
                    if (extra > 0) {
                        take(player, look, extra);
                        this.plugin.getLogger().info("Menu item taken back from " + player.getName() + ": " + look.getType() + " x" + extra);
                    }
                }
                if (player.getOpenInventory().getTopInventory().getHolder() == holder) {
                    action.run();
                }
                player.updateInventory(); // убрать «призрак» предмета на экране / clear a ghost item on the screen
            }, 1L);
        }

        private static int count(Player player, ItemStack look) {
            int sum = 0;
            for (ItemStack item : player.getInventory().getContents()) {
                sum += item != null && item.isSimilar(look) ? item.getAmount() : 0;
            }
            ItemStack cursor = player.getItemOnCursor();
            return sum + (cursor != null && cursor.isSimilar(look) ? cursor.getAmount() : 0);
        }

        private static void take(Player player, ItemStack look, int extra) {
            int left = extra;
            ItemStack cursor = player.getItemOnCursor();
            if (cursor != null && cursor.isSimilar(look)) {
                int part = Math.min(left, cursor.getAmount());
                ItemStack rest = cursor.clone();
                rest.setAmount(cursor.getAmount() - part);
                player.setItemOnCursor(rest.getAmount() > 0 ? rest : null);
                left -= part;
            }
            ItemStack[] own = player.getInventory().getContents();
            for (int i = own.length - 1; i >= 0 && left > 0; i--) {
                if (own[i] == null || !own[i].isSimilar(look)) {
                    continue;
                }
                int part = Math.min(left, own[i].getAmount());
                ItemStack rest = own[i].clone();
                rest.setAmount(own[i].getAmount() - part);
                player.getInventory().setItem(i, rest.getAmount() > 0 ? rest : null);
                left -= part;
            }
        }

        @EventHandler(ignoreCancelled = true)
        public void onClick(InventoryClickEvent event) {
            InventoryHolder holder = event.getInventory().getHolder();
            if (holder instanceof MenuHolder) {
                deny(event);
                if (event.getWhoClicked() instanceof Player player && event.getClickedInventory() == event.getInventory()) {
                    int slot = event.getRawSlot();
                    org.bukkit.event.inventory.ClickType type = event.getClick();
                    this.later(player, holder, event.getCurrentItem(), () -> ((MenuHolder) holder).click(this.plugin, player, slot, type));
                } else if (event.getWhoClicked() instanceof Player player && event.getClickedInventory() != null
                        && event.getClick() != org.bukkit.event.inventory.ClickType.DOUBLE_CLICK
                        && holder instanceof com.igrobar.ibeconomy.extra.Menu menu) {
                    ItemStack item = event.getCurrentItem() == null ? null : event.getCurrentItem().clone();
                    this.later(player, holder, null, () -> menu.inventoryClick(item)); // 1.5.1: вещь из своего инвентаря / an item of the own inventory
                }
                return;
            }
            if (!(holder instanceof TopMenu menu)) {
                return;
            }
            deny(event);
            if (!(event.getWhoClicked() instanceof Player player)) {
                return;
            }
            int slot = event.getRawSlot();
            boolean home = slot == 46 && event.getInventory().getItem(46) != null;
            this.later(player, holder, event.getClickedInventory() == event.getInventory() ? event.getCurrentItem() : null, () -> this.topClick(player, menu, slot, home));
        }

        private void topClick(Player player, TopMenu menu, int slot, boolean home) {
            if (slot == 45 && menu.page > 0) {
                this.plugin.tasks().player(player, () -> open(this.plugin, player, menu.currency, menu.group, menu.page - 1));
            } else if (home) {
                com.igrobar.ibeconomy.extra.MainMenu.goHome(this.plugin, player);
            } else if (slot == 53) {
                this.plugin.tasks().player(player, () -> open(this.plugin, player, menu.currency, menu.group, menu.page + 1));
            }
        }

        /**
         * 1.5.0: меню открыто на одной карте — на другой оно закрывается, чтобы не купить и не продать «по старой карте».
         * 1.5.0: a menu opened on one map closes on another, so nothing is bought or sold "on the old map".
         */
        @EventHandler(priority = org.bukkit.event.EventPriority.LOWEST)
        public void onWorld(org.bukkit.event.player.PlayerChangedWorldEvent event) {
            Player player = event.getPlayer();
            InventoryHolder holder = player.getOpenInventory().getTopInventory().getHolder();
            if ((holder instanceof TopMenu || holder instanceof MenuHolder) && !this.plugin.service().groupOfWorld(event.getFrom().getName())
                    .equalsIgnoreCase(this.plugin.service().groupOf(player))) {
                player.closeInventory();
            }
            com.igrobar.ibeconomy.extra.Prize.arrived(this.plugin, player); // 1.5.1: призы этой карты / this map's prizes
        }

        @EventHandler
        public void onClose(org.bukkit.event.inventory.InventoryCloseEvent event) {
            if (event.getInventory().getHolder() instanceof com.igrobar.ibeconomy.extra.Menu menu && event.getPlayer() instanceof Player player) {
                menu.closed(player);
            }
        }

        @EventHandler(ignoreCancelled = true)
        public void onDrag(InventoryDragEvent event) {
            InventoryHolder holder = event.getInventory().getHolder();
            if (holder instanceof TopMenu || holder instanceof MenuHolder) {
                event.setCancelled(true);
            }
        }
    }
}

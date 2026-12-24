package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.4.5: предметы-меню (как ItemJoin): на каждой карте свой предмет в хотбаре (обычно звезда в 9-й ячейке), клик — открыть
 * своё меню из menus/ или любое действие. Выдаётся при входе, смене мира и возрождении, не выпадает, не перекладывается.
 * 1.4.5: menu items (like ItemJoin): every map gets its own hotbar item (usually a star in slot 9), a click opens a custom
 * menu from menus/ or any action. Given on join, world change and respawn; it can't be dropped or moved.
 */
public final class MenuItems extends Feature implements Listener {

    private final NamespacedKey key;

    public MenuItems(IBEconomy plugin) {
        super(plugin);
        this.key = new NamespacedKey(plugin, "menu_item");
    }

    @Override
    protected String path() {
        return "menu-items";
    }

    @Override
    protected void reloaded() {
        // после /ibeconomy reload — обновить у всех в сети / after a reload — refresh everyone online
        for (Player player : this.plugin.getServer().getOnlinePlayers()) {
            this.plugin.tasks().playerLater(player, () -> this.refresh(player), 20L);
        }
    }

    // ------------------------------------------------------------------ which item for which world

    /** Предметы для этого мира: сначала с явным списком миров, "*" — только если ячейка ещё свободна. */
    private List<ConfigurationSection> itemsFor(Player player) {
        String world = player.getWorld().getName();
        List<ConfigurationSection> group = new ArrayList<>();
        List<ConfigurationSection> exact = new ArrayList<>();
        List<ConfigurationSection> fallback = new ArrayList<>();
        ConfigurationSection items = this.config.getConfigurationSection("items");
        if (items == null) {
            return exact;
        }
        for (String id : items.getKeys(false)) {
            ConfigurationSection item = items.getConfigurationSection(id);
            if (item == null || !item.getBoolean("enabled", true)) {
                continue;
            }
            List<String> worlds = item.getStringList("worlds");
            boolean any = worlds.isEmpty() || worlds.contains("*");
            boolean listed = worlds.stream().anyMatch(w -> w.equalsIgnoreCase(world));
            boolean excluded = item.getStringList("except-worlds").stream().anyMatch(w -> w.equalsIgnoreCase(world));
            if (excluded) {
                continue;
            }
            if (listed) {
                exact.add(item);
            } else if (!any && this.here(player, worlds)) {
                group.add(item); // 1.5.4: карта целиком: Ад, Энд и её хаб / the whole map: its nether, end and hub
            } else if (any) {
                fallback.add(item);
            }
        }
        // точный мир важнее карты, карта важнее "*" / an exact world beats a map, a map beats "*"
        for (ConfigurationSection item : group) {
            int slot = item.getInt("slot", 8);
            if (exact.stream().noneMatch(e -> e.getInt("slot", 8) == slot)) {
                exact.add(item);
            }
        }
        // 1.5.4: у карты своё меню (maps + hand-item), а предмета с её миром нет — берём предмет, который это меню открывает
        // the map has its own menu but no item names its world — take the item that opens that menu
        String own = exact.isEmpty() ? this.plugin.extras().customMenus().handMenu(player) : null;
        if (own != null) {
            for (String key : items.getKeys(false)) {
                ConfigurationSection item = items.getConfigurationSection(key);
                if (item != null && own.equalsIgnoreCase(item.getString("open", ""))) {
                    exact.add(item);
                    break;
                }
            }
        }
        // "*" — только для ячеек, где нет предмета с явным миром / "*" only for slots without an explicit-world item
        for (ConfigurationSection item : fallback) {
            int slot = item.getInt("slot", 8);
            if (exact.stream().noneMatch(e -> e.getInt("slot", 8) == slot)) {
                exact.add(item);
            }
        }
        return exact;
    }

    String idOf(ItemStack stack) {
        if (stack == null || !stack.hasItemMeta()) {
            return null;
        }
        ItemMeta meta = stack.getItemMeta();
        return meta == null ? null : meta.getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
    }

    private ItemStack build(Player player, ConfigurationSection item) {
        CustomMenus menus = this.plugin.extras().customMenus();
        String material = item.getString("material", "NETHER_STAR");
        ItemStack stack = menus.material(player, material);
        ItemMeta meta = stack.getItemMeta();
        if (meta == null) {
            return stack;
        }
        meta.setDisplayName(menus.text(player, item.getString("name", "&e" + item.getName())));
        List<String> lore = new ArrayList<>();
        for (String line : item.getStringList("lore")) {
            for (String part : menus.text(player, line).split("\\n")) {
                lore.add(part);
            }
        }
        meta.setLore(lore);
        if (item.getBoolean("glow", false)) {
            org.bukkit.enchantments.Enchantment glow = CustomMenus.enchantment("unbreaking");
            if (glow != null) {
                meta.addEnchant(glow, 1, true);
            }
        }
        int model = item.getInt("model-data", 0);
        if (model > 0) {
            try {
                meta.setCustomModelData(model);
            } catch (Throwable ignored) {
                // старое ядро / old server
            }
        }
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ATTRIBUTES);
        meta.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, item.getName());
        stack.setItemMeta(meta);
        return stack;
    }

    /** Убрать наши предметы и выдать нужные для текущего мира. / Remove ours and give the current world's items. */
    public void refresh(Player player) {
        if (!this.enabled || !player.isOnline()) {
            return;
        }
        PlayerInventory inventory = player.getInventory();
        ItemStack[] contents = inventory.getContents();
        for (int i = 0; i < contents.length; i++) {
            if (this.idOf(contents[i]) != null) {
                inventory.setItem(i, null);
            }
        }
        if (this.config.getStringList("disabled-gamemodes").stream().anyMatch(g -> g.equalsIgnoreCase(player.getGameMode().name()))) {
            return;
        }
        for (ConfigurationSection item : this.itemsFor(player)) {
            String permission = item.getString("permission", "");
            if (!permission.isBlank() && !player.hasPermission(permission)) {
                continue;
            }
            ItemStack stack = this.build(player, item);
            int slot = Math.max(0, Math.min(35, item.getInt("slot", 8)));
            ItemStack current = inventory.getItem(slot);
            if (current == null || current.getType() == Material.AIR || this.foreign(current, stack)) {
                inventory.setItem(slot, stack);
            } else {
                int free = inventory.firstEmpty();
                if (free >= 0) {
                    // ячейка занята вещью игрока — кладём в свободную, его вещь не трогаем / the slot holds the player's item
                    inventory.setItem(free, stack);
                }
            }
        }
        int held = this.config.getInt("held-slot", -1);
        if (held >= 0 && held <= 8) {
            player.getInventory().setHeldItemSlot(held);
        }
    }

    /**
     * Старый предмет другого плагина меню (ItemJoin): тот же материал и своё название — заменяем.
     * An old item of another menu plugin (ItemJoin): same material and a custom name — replace it.
     */
    private boolean foreign(ItemStack current, ItemStack ours) {
        if (!this.config.getBoolean("replace-old-items", true) || current.getType() != ours.getType() || !current.hasItemMeta()) {
            return false;
        }
        ItemMeta meta = current.getItemMeta();
        return meta != null && meta.hasDisplayName();
    }

    private void later(Player player) {
        long delay = Math.max(1, this.config.getLong("delay-ticks", 4));
        this.plugin.tasks().playerLater(player, () -> this.refresh(player), delay);
    }

    // ------------------------------------------------------------------ when to give

    @Override
    public void join(Player player) {
        if (this.enabled && this.on("join")) {
            this.later(player);
        }
    }

    private boolean on(String trigger) {
        List<String> list = this.config.getStringList("give-on");
        return list.isEmpty() || list.stream().anyMatch(t -> t.equalsIgnoreCase(trigger));
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorld(PlayerChangedWorldEvent event) {
        if (this.enabled && this.on("world-change")) {
            this.later(event.getPlayer());
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onRespawn(PlayerRespawnEvent event) {
        if (this.enabled && this.on("respawn")) {
            this.later(event.getPlayer());
        }
    }

    // ------------------------------------------------------------------ click

    @EventHandler(priority = EventPriority.HIGH)
    public void onUse(PlayerInteractEvent event) {
        if (!this.enabled || event.getAction() == Action.PHYSICAL || event.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        String id = this.idOf(event.getItem());
        if (id == null) {
            return;
        }
        event.setCancelled(true);
        boolean left = event.getAction() == Action.LEFT_CLICK_AIR || event.getAction() == Action.LEFT_CLICK_BLOCK;
        if (left && !this.config.getBoolean("left-click", true)) {
            return;
        }
        this.use(event.getPlayer(), id);
    }

    private void use(Player player, String id) {
        ConfigurationSection item = this.config.getConfigurationSection("items." + id);
        if (item == null) {
            return;
        }
        String open = item.getString("open", "");
        String action = item.getString("action", "");
        this.plugin.tasks().player(player, () -> {
            if (!open.isBlank()) {
                // 1.5.4: главное меню на картах со своим меню само открывает меню карты / on maps with their own menu the main one opens it
                this.plugin.extras().mainMenu().forget(player);
                this.plugin.extras().customMenus().open(player, open, false, false);
            } else if (action.equalsIgnoreCase("menu") && this.plugin.extras().customMenus().handMenu(player) != null) {
                // общий предмет на карте со своим меню открывает её меню / the common item opens the map's own menu there
                this.plugin.extras().customMenus().open(player, this.plugin.extras().customMenus().handMenu(player), false, false);
            } else if (!action.isBlank()) {
                if (!Actions.run(this.plugin, player, action)) {
                    this.send(player, "holo-click-unknown", "%action%", action);
                }
            }
        });
    }

    // ------------------------------------------------------------------ protection

    private boolean ours(ItemStack stack) {
        return this.enabled && this.idOf(stack) != null;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onClick(InventoryClickEvent event) {
        if (!this.enabled || !this.config.getBoolean("protect", true)) {
            return;
        }
        ItemStack hotbar = null;
        if (event.getHotbarButton() >= 0 && event.getWhoClicked() instanceof Player player) {
            hotbar = player.getInventory().getItem(event.getHotbarButton());
        }
        if (this.ours(event.getCurrentItem()) || this.ours(event.getCursor()) || this.ours(hotbar)) {
            event.setCancelled(true);
            // клик по предмету в инвентаре тоже открывает меню / clicking the item in the inventory opens the menu too
            String id = this.idOf(event.getCurrentItem());
            if (id != null && event.getWhoClicked() instanceof Player player && this.config.getBoolean("open-from-inventory", true)) {
                // не внутри клика, иначе при Shift предмет может раздвоиться / not inside the click, or the item may double on Shift
                this.plugin.tasks().playerLater(player, () -> {
                    if (player.isOnline()) {
                        player.closeInventory();
                        this.use(player, id);
                    }
                }, 1L);
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDrag(InventoryDragEvent event) {
        if (this.config.getBoolean("protect", true) && this.ours(event.getOldCursor())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDrop(PlayerDropItemEvent event) {
        if (this.config.getBoolean("protect", true) && this.ours(event.getItemDrop().getItemStack())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onSwap(PlayerSwapHandItemsEvent event) {
        if (this.config.getBoolean("protect", true) && (this.ours(event.getMainHandItem()) || this.ours(event.getOffHandItem()))) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        if (this.ours(event.getItemInHand())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDeath(PlayerDeathEvent event) {
        if (this.enabled) {
            event.getDrops().removeIf(this::ours); // не выпадает; вернётся при возрождении / not dropped; given back on respawn
        }
    }
}

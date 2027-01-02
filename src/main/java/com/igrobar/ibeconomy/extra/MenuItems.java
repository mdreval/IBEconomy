package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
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
import org.bukkit.event.entity.ItemSpawnEvent;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.4.5: предметы-меню (как ItemJoin): на каждой карте свой предмет в хотбаре (обычно часы в 9-й ячейке), клик — открыть
 * своё меню из menus/ или любое действие. Выдаётся при входе, смене мира и возрождении. 1.5.5: предмет можно двигать по своему
 * инвентарю, а клавиша Q убирает его (на землю ничего не падает). 1.5.6: убранный предмет возвращается при каждом входе на карту.
 * 1.4.5: menu items (like ItemJoin): every map gets its own hotbar item (usually a clock in slot 9), a click opens a custom
 * menu from menus/ or any action. Given on join, world change and respawn. 1.5.5: it can be moved around the player's own inventory,
 * and the Q key hides it (nothing falls to the ground). 1.5.6: a hidden item comes back on every entry to a map.
 */
public final class MenuItems extends Feature implements Listener {

    private final NamespacedKey key;
    /** Ячейки (slot из настроек), предмет которых игрок убрал клавишей Q, — до смены карты или выхода. / Cells whose item was hidden with Q — until a world change or a quit. */
    private final Map<UUID, Set<Integer>> hidden = new ConcurrentHashMap<>();
    /** Где лежал предмет в момент смерти: ячейка из настроек → где лежал. / Where the item was at death: the configured slot → its place. */
    private final Map<UUID, Map<Integer, Integer>> places = new ConcurrentHashMap<>();
    /** Инвентарь полон, предмет ждёт свободной ячейки. / The inventory is full, the item waits for a free slot. */
    private final Set<UUID> waiting = ConcurrentHashMap.newKeySet();
    /** Номер последней выдачи: старые проверки сами останавливаются. / The number of the last giving: older checks stop by themselves. */
    private final Map<UUID, Integer> runs = new ConcurrentHashMap<>();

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
        String material = item.getString("material", "CLOCK");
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
        if (this.hides() && item.getStringList("lore").contains("{t:mi-click}")) {
            lore.add(this.plugin.lang().get(player, this.untilJoin() ? "mi-drop" : "mi-drop-world"));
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
        if (!this.enabled || !player.isOnline() || this.plugin.extras().duels().kitted(player.getUniqueId())) {
            return; // с китом дуэли — только кит; предмет меню вернётся вместе со своими вещами / a duel kit only; the menu item comes back with own things
        }
        PlayerInventory inventory = player.getInventory();
        // 1.5.5: предмет уже есть — новый не выдаётся, он остаётся там, куда его положил игрок / the item is there already — it stays where the player put it
        Map<Integer, Integer> place = this.placesOf(player);
        Map<Integer, Integer> dead = this.places.remove(player.getUniqueId());
        if (dead != null) {
            dead.forEach(place::putIfAbsent);
        }
        ItemStack[] contents = inventory.getContents();
        for (int i = 0; i < contents.length; i++) {
            if (this.idOf(contents[i]) != null) {
                inventory.setItem(i, null);
            }
        }
        if (this.idOf(player.getItemOnCursor()) != null) {
            player.setItemOnCursor(null);
        }
        if (this.closedMode(player.getGameMode())) {
            if (!place.isEmpty()) {
                this.places.put(player.getUniqueId(), place); // вернётся туда же / it comes back to the same place
            }
            this.waiting.remove(player.getUniqueId());
            return;
        }
        ConfigurationSection full = null;
        for (ConfigurationSection item : this.wanted(player)) {
            int cell = cell(item);
            ItemStack stack = this.build(player, item);
            int slot = this.movable() ? place.getOrDefault(cell, cell) : cell;
            ItemStack current = inventory.getItem(slot);
            if (current == null || current.getType() == Material.AIR || this.foreign(current, stack)) {
                inventory.setItem(slot, stack);
            } else {
                int free = inventory.firstEmpty();
                if (free >= 0) {
                    // ячейка занята вещью игрока — кладём в свободную, его вещь не трогаем / the slot holds the player's item
                    inventory.setItem(free, stack);
                } else {
                    full = item;
                }
            }
        }
        if (full == null) {
            this.waiting.remove(player.getUniqueId());
        } else if (this.waiting.add(player.getUniqueId())) {
            // всё занято: вещи не трогаем, игроку одно сообщение, предмет появится сам / all full: nothing is touched, one message, the item appears by itself
            this.send(player, opensMenu(full) && this.plugin.extras().mainMenu().enabled() ? "mi-full" : "mi-full-item");
        }
        int held = this.config.getInt("held-slot", -1);
        if (held >= 0 && held <= 8) {
            player.getInventory().setHeldItemSlot(held);
        }
    }

    /**
     * Старый предмет другого плагина меню (ItemJoin): тот же материал (или звезда), своё название и описание — заменяем.
     * An old item of another menu plugin (ItemJoin): same material (or a star), a custom name and lore — replace it.
     */
    private boolean foreign(ItemStack current, ItemStack ours) {
        if (!this.config.getBoolean("replace-old-items", true) || current.getType() != ours.getType() && current.getType() != Material.NETHER_STAR || !current.hasItemMeta()) {
            return false;
        }
        ItemMeta meta = current.getItemMeta();
        // только с описанием: часы, которые игрок сам назвал на наковальне, не трогаются / with a lore only: a clock the player renamed in an anvil stays
        return meta != null && meta.hasDisplayName() && meta.hasLore();
    }

    /** Предметы, которые должны быть у игрока сейчас: по карте, праву и без убранных клавишей Q. / The items the player should have now. */
    private List<ConfigurationSection> wanted(Player player) {
        Set<Integer> gone = this.hides() ? this.hidden.getOrDefault(player.getUniqueId(), Set.of()) : Set.of();
        List<ConfigurationSection> result = new ArrayList<>();
        for (ConfigurationSection item : this.itemsFor(player)) {
            String permission = item.getString("permission", "");
            if ((permission.isBlank() || player.hasPermission(permission)) && !gone.contains(cell(item))) {
                result.add(item);
            }
        }
        return result;
    }

    /** У игрока ровно те предметы, что нужны. / The player has exactly the items needed. */
    private boolean complete(Player player) {
        List<String> need = new ArrayList<>();
        if (!this.closedMode(player.getGameMode())) {
            this.wanted(player).forEach(item -> need.add(item.getName()));
        }
        List<String> have = new ArrayList<>();
        for (ItemStack stack : player.getInventory().getContents()) {
            String id = this.idOf(stack);
            if (id != null) {
                have.add(id);
            }
        }
        String cursor = this.idOf(player.getItemOnCursor());
        if (cursor != null) {
            have.add(cursor);
        }
        java.util.Collections.sort(need);
        java.util.Collections.sort(have);
        return need.equals(have);
    }

    private boolean closedMode(org.bukkit.GameMode mode) {
        return this.config.getStringList("disabled-gamemodes").stream().anyMatch(name -> name.equalsIgnoreCase(mode.name()));
    }

    private static boolean opensMenu(ConfigurationSection item) {
        return !item.getString("open", "").isBlank() || "menu".equalsIgnoreCase(item.getString("action", ""));
    }

    private static int cell(ConfigurationSection item) {
        return Math.max(0, Math.min(35, item.getInt("slot", 8)));
    }

    /** Предмет можно двигать по своему инвентарю. / The item can be moved around the player's own inventory. */
    private boolean movable() {
        return !this.config.getBoolean("protect", true) || this.config.getBoolean("movable", true);
    }

    /** Q убирает предмет. / Q hides the item. */
    private boolean hides() {
        return this.config.getBoolean("hide-on-drop", true);
    }

    /** 1.5.6: убранный предмет возвращается только при новом входе на сервер, а не на каждой карте. / A hidden item comes back only on the next join, not on every map. */
    private boolean untilJoin() {
        return "join".equalsIgnoreCase(this.config.getString("hidden-until", "world-change"));
    }

    /** Где сейчас наши предметы: ячейка из настроек → ячейка инвентаря. / Where our items are now: the configured slot → the inventory slot. */
    private Map<Integer, Integer> placesOf(Player player) {
        Map<Integer, Integer> result = new java.util.HashMap<>();
        ItemStack[] contents = player.getInventory().getContents();
        for (int i = 0; i < Math.min(36, contents.length); i++) {
            String id = this.idOf(contents[i]);
            if (id != null) {
                ConfigurationSection item = this.config.getConfigurationSection("items." + id);
                result.putIfAbsent(item == null ? 8 : cell(item), i);
            }
        }
        return result;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.hidden.remove(event.getPlayer().getUniqueId());
        this.places.remove(event.getPlayer().getUniqueId());
        this.waiting.remove(event.getPlayer().getUniqueId());
        this.runs.remove(event.getPlayer().getUniqueId());
    }

    private void later(Player player) {
        long delay = Math.max(1, this.config.getLong("delay-ticks", 4));
        int run = this.runs.merge(player.getUniqueId(), 1, Integer::sum);
        this.waiting.remove(player.getUniqueId());
        this.plugin.tasks().playerLater(player, () -> this.refresh(player), delay);
        this.plugin.tasks().playerLater(player, () -> this.check(player, run, 2), delay + 20);
    }

    /**
     * 1.5.6: плагин со своим инвентарём на каждой карте мог подменить вещи уже после выдачи — проверяем ещё через 1 и 3 секунды.
     * Инвентарь был полон — проверяем раз в 2 секунды, пока не освободится ячейка.
     * 1.5.6: a per-world inventory plugin may swap the items after ours are given — check again in 1 and 3 seconds.
     * The inventory was full — check every 2 seconds until a slot is free.
     */
    private void check(Player player, int run, int left) {
        if (!this.enabled || !player.isOnline() || this.runs.getOrDefault(player.getUniqueId(), 0) != run) {
            return;
        }
        boolean waits = this.waiting.contains(player.getUniqueId());
        if (!player.isDead() && (!waits || player.getInventory().firstEmpty() >= 0) && !this.complete(player)) {
            this.refresh(player);
        }
        if (left > 1 || this.waiting.contains(player.getUniqueId())) {
            this.plugin.tasks().playerLater(player, () -> this.check(player, run, Math.max(0, left - 1)), 40L);
        }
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
        if (!this.untilJoin()) {
            this.hidden.remove(event.getPlayer().getUniqueId()); // вход на карту возвращает убранный предмет / entering a map brings a hidden item back
        }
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

    /** 1.5.6: вышел из режима, где предмет не выдаётся (наблюдатель), — предмет возвращается. / Left a mode without items (spectator) — the item is back. */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMode(org.bukkit.event.player.PlayerGameModeChangeEvent event) {
        if (this.enabled && this.closedMode(event.getNewGameMode()) != this.closedMode(event.getPlayer().getGameMode())) {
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
            // 1.5.5: общий предмет ("*") открывает хаб; на карте со своим меню — его; файла меню нет — меню экономики
            // 1.5.5: the common item ("*") opens the hub; on a map with its own menu — that one; no such menu file — the economy menu
            String own = item.getStringList("worlds").contains("*") ? this.plugin.extras().customMenus().handMenu(player) : null;
            if (!open.isBlank() && (own != null || item.getStringList("worlds").contains("*") && !this.plugin.extras().customMenus().exists(open))) {
                this.plugin.extras().mainMenu().forget(player);
                if (own != null) {
                    this.plugin.extras().customMenus().open(player, own, false, false);
                } else {
                    this.plugin.extras().mainMenu().open(player, false);
                }
            } else if (!open.isBlank()) {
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

    boolean ours(ItemStack stack) {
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
        if (event.getClick() == ClickType.SWAP_OFFHAND && this.ours(event.getWhoClicked().getInventory().getItemInOffHand())) {
            event.setCancelled(true);
            return;
        }
        if (this.ours(event.getCurrentItem()) || this.ours(event.getCursor()) || this.ours(hotbar)) {
            String id = this.idOf(event.getCurrentItem());
            // 1.5.5: по своему инвентарю предмет двигается, правый клик открывает меню / it moves around the own inventory, a right click opens the menu
            boolean opens = !this.movable() || event.getClick() == ClickType.RIGHT && empty(event.getCursor());
            if (this.movable() && !(opens && id != null && this.config.getBoolean("open-from-inventory", true)) && this.mayMove(event)) {
                return;
            }
            event.setCancelled(true);
            // клик по предмету в инвентаре тоже открывает меню / clicking the item in the inventory opens the menu too
            if (opens && id != null && event.getWhoClicked() instanceof Player player && this.config.getBoolean("open-from-inventory", true)) {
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
            int top = event.getInventory().getSize();
            boolean own = event.getRawSlots().stream().allMatch(slot -> slot >= top) && event.getInventorySlots().stream().allMatch(slot -> slot >= 0 && slot < 36);
            if (!this.movable() || !own) {
                event.setCancelled(true);
            }
        }
    }

    private static boolean empty(ItemStack stack) {
        return stack == null || stack.getType() == Material.AIR;
    }

    /** Предмет остаётся в 36 ячейках самого игрока (или его выбрасывают). / The item stays in the player's own 36 slots (or is being dropped). */
    private boolean mayMove(InventoryClickEvent event) {
        ClickType click = event.getClick();
        if (event.getSlot() < 0 && event.getClickedInventory() == null) {
            return true; // за окно — это выброс, его обрабатывает onDrop / outside the window — a drop, onDrop handles it
        }
        if (!(event.getClickedInventory() instanceof PlayerInventory) || event.getSlot() < 0 || event.getSlot() > 35
                || click == ClickType.SWAP_OFFHAND || click == ClickType.MIDDLE) {
            return false;
        }
        for (ItemStack stack : new ItemStack[] {event.getCurrentItem(), event.getCursor()}) {
            if (stack != null && stack.getType().name().endsWith("BUNDLE")) {
                return false; // не в мешок / not into a bundle
            }
        }
        if (click.isShiftClick()) {
            // в открытый сундук нельзя; голову или шлем Shift надел бы / not into an open chest; Shift would put a head or a helmet on
            InventoryType top = event.getInventory().getType();
            return (top == InventoryType.CRAFTING || top == InventoryType.CREATIVE || top == InventoryType.PLAYER)
                    && (event.getCurrentItem() == null || event.getCurrentItem().getType().getEquipmentSlot() == EquipmentSlot.HAND);
        }
        return true;
    }

    /** 1.5.5: Q — предмет исчезает до входа на другую карту (hidden-until), на землю ничего не падает. / Q — the item is gone until another map is entered, nothing falls. */
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDrop(PlayerDropItemEvent event) {
        String id = this.enabled ? this.idOf(event.getItemDrop().getItemStack()) : null;
        if (id == null) {
            return;
        }
        if (!this.hides()) {
            if (this.config.getBoolean("protect", true)) {
                event.setCancelled(true);
            }
            return;
        }
        event.getItemDrop().remove();
        Player player = event.getPlayer();
        ConfigurationSection item = this.config.getConfigurationSection("items." + id);
        this.hidden.computeIfAbsent(player.getUniqueId(), uuid -> ConcurrentHashMap.newKeySet()).add(item == null ? 8 : cell(item));
        boolean menu = item != null && opensMenu(item);
        this.send(player, (menu && this.plugin.extras().mainMenu().enabled() ? "mi-hidden" : "mi-hidden-item") + (this.untilJoin() ? "" : "-world"));
    }

    /** Страховка: предмет меню никогда не появляется на земле. / A safeguard: a menu item never appears on the ground. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onSpawn(ItemSpawnEvent event) {
        if (this.hides() && this.ours(event.getEntity().getItemStack())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onSwap(PlayerSwapHandItemsEvent event) {
        if (this.config.getBoolean("protect", true) && (this.ours(event.getMainHandItem()) || this.ours(event.getOffHandItem()))) {
            event.setCancelled(true);
        }
    }

    /** 1.5.5: не в рамку, не тихоне и не на стойку для брони / not into an item frame, to an allay or onto an armour stand. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntity(org.bukkit.event.player.PlayerInteractEntityEvent event) {
        ItemStack held = event.getHand() == EquipmentSlot.OFF_HAND ? event.getPlayer().getInventory().getItemInOffHand() : event.getPlayer().getInventory().getItemInMainHand();
        if ((event.getRightClicked() instanceof org.bukkit.entity.ItemFrame || event.getRightClicked().getType().name().equals("ALLAY")) && this.ours(held)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onStand(org.bukkit.event.player.PlayerArmorStandManipulateEvent event) {
        if (this.ours(event.getPlayerItem())) {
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
            this.places.put(event.getEntity().getUniqueId(), this.placesOf(event.getEntity()));
            event.getDrops().removeIf(this::ours); // не выпадает; вернётся при возрождении / not dropped; given back on respawn
        }
    }
}

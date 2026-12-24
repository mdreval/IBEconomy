package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.4: личный склад /storage (shops/storage.yml): страницы по 45 ячеек, следующие покупаются за монеты или рубины. На каждой карте свой.
 * Вещи лежат в базе плагина; пока страница открыта, её строка занята этим игроком, поэтому вещи не двоятся и в сети серверов.
 * 1.5.4: a personal storage /storage (shops/storage.yml): pages of 45 cells, more pages are bought for coins or rubies. Every map has its own.
 * Items live in the plugin's database; while a page is open its row belongs to that player, so items can't double even in a network.
 */
public final class PersonalStorage extends Feature implements Listener {
    private static final String FILE = "storage.yml";
    private static final String KIND = "pstore";
    private static final int CELLS = 45;
    private static final long LOCK = 180_000L;

    private record Price(BigDecimal amount, String currency) {
    }

    static final class Window implements InventoryHolder {
        final String id;
        final String group;
        final String token;
        final int page;
        final Map<Integer, String> before = new LinkedHashMap<>();
        private Inventory inventory;
        private boolean closed;

        Window(String id, String group, String token, int page) {
            this.id = id;
            this.group = group;
            this.token = token;
            this.page = page;
        }

        @Override
        public Inventory getInventory() {
            return this.inventory;
        }
    }

    private record Pending(Window window, Map<Integer, String> items) {
    }

    private final List<Price> prices = new ArrayList<>();
    /** «uuid|карта» → куплено страниц. / "uuid|map" → pages bought. */
    private final Map<String, Integer> bought = new ConcurrentHashMap<>();
    private final Map<UUID, Window> open = new ConcurrentHashMap<>();
    /** Закрыто, но ещё не записано в базу. / Closed but not written to the database yet. */
    private final Map<String, Pending> unsaved = new ConcurrentHashMap<>();
    private final Set<UUID> opening = ConcurrentHashMap.newKeySet();

    public PersonalStorage(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "personal-storage";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void reloaded() {
        this.prices.clear();
        for (Map<?, ?> page : this.config.getMapList("pages")) {
            Object currency = page.get("currency");
            this.prices.add(new Price(Goods.money(String.valueOf(page.get("price"))), currency == null ? "" : currency.toString()));
        }
    }

    @Override
    protected void forget(UUID uuid) {
        this.bought.keySet().removeIf(key -> key.startsWith(uuid.toString()));
    }

    // ------------------------------------------------------------------ pages

    private int most() {
        return Math.max(1, Math.min(54, this.prices.size()));
    }

    /** Сколько страниц доступно: первые бесплатные, купленные и подарок привилегии. / Pages available: free, bought and a privilege's gift. */
    private int pages(Player player, String group) {
        int free = 0;
        while (free < this.prices.size() && this.prices.get(free).amount().signum() <= 0) {
            free++;
        }
        int gift = (int) Math.round(Auction.ladderValue(Auction.ladder(this.config.getConfigurationSection("gift-pages")), player::hasPermission, true, 0));
        return Math.min(this.most(), Math.max(1, free) + gift + this.owned(player.getUniqueId(), group));
    }

    private int owned(UUID uuid, String group) {
        return this.bought.computeIfAbsent(uuid + "|" + group.toLowerCase(Locale.ROOT), key -> (int) number(this.data(uuid, "storage_" + group.toLowerCase(Locale.ROOT)), 0));
    }

    /** page = 0 — последняя открытая страница. / page = 0 — the last opened page. */
    void open(Player player, int page) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        if (!this.hereOrPreview(player, this.list("maps"), FILE)) {
            this.onlyHere(player, this.list("maps"), FILE);
            return;
        }
        if (this.offHere(player, FILE)) {
            return;
        }
        if (this.blocked(player) || !this.opening.add(player.getUniqueId())) {
            return;
        }
        String group = this.group(player.getUniqueId());
        this.plugin.tasks().async(() -> {
            boolean done = false;
            try {
                int all = this.pages(player, group);
                int shown = Math.max(1, Math.min(page, all));
                done = this.acquire(player, group, shown, all);
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("storage: " + exception.getMessage());
            } finally {
                if (!done) {
                    this.opening.remove(player.getUniqueId());
                }
            }
        });
    }

    private boolean acquire(Player player, String group, int page, int all) throws SQLException {
        String id = player.getUniqueId() + ":" + group.toLowerCase(Locale.ROOT) + ":" + page;
        for (int i = 0; i < 40 && this.unsaved.containsKey(id); i++) {
            try {
                Thread.sleep(50); // прошлое окно ещё дописывается / the previous window is still being written
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.unsaved.containsKey(id)) {
            this.send(player, "ps-busy");
            return false;
        }
        String token = player.getUniqueId() + "@" + (this.plugin.network() == null ? "-" : this.plugin.network().serverName());
        for (int i = 0; i < 5; i++) {
            Rows.Shared row = this.storage().sharedGet(KIND, id);
            ClanVaults.Vault vault = row == null ? new ClanVaults.Vault() : ClanVaults.read(id, row.data());
            if (vault == null) {
                this.plugin.getLogger().severe("storage: page " + id + " is broken, it is left untouched");
                this.send(player, "ps-broken");
                return false;
            }
            long now = this.plugin.now();
            if (vault.busy(token, now)) {
                this.send(player, "ps-busy");
                return false;
            }
            vault.editor = token;
            vault.editorName = player.getName();
            vault.until = now + LOCK;
            String text = ClanVaults.write(vault);
            if (row == null ? this.storage().sharedInsert(KIND, id, 1, text) : this.storage().sharedUpdate(KIND, id, row.version(), row.version() + 1, text)) {
                Window window = new Window(id, group, token, page);
                window.before.putAll(vault.items);
                this.plugin.tasks().player(player, () -> {
                    this.opening.remove(player.getUniqueId());
                    this.show(player, window, all);
                });
                return true;
            }
        }
        return false;
    }

    private void show(Player player, Window window, int all) {
        if (!player.isOnline() || !window.group.equalsIgnoreCase(this.group(player.getUniqueId()))) {
            this.queue(window, new LinkedHashMap<>(window.before));
            return;
        }
        window.inventory = Bukkit.createInventory(window, 54, Menu.fit(this.plugin.lang().get(player, "ps-title", "%page%", String.valueOf(window.page), "%pages%", String.valueOf(all),
                "%map%", this.plugin.groupDisplayName(window.group, player))));
        window.before.forEach((slot, item) -> {
            if (slot < CELLS) {
                window.inventory.setItem(slot, Signs.decode(item));
            }
        });
        for (int slot = CELLS; slot < 54; slot++) {
            window.inventory.setItem(slot, Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of()));
        }
        if (window.page > 1) {
            window.inventory.setItem(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-prev"), List.of()));
        }
        window.inventory.setItem(48, MainMenu.homeItem(this.plugin, player));
        window.inventory.setItem(49, new Look(this.plugin, player).gap().text("ps-lore", "%page%", String.valueOf(window.page), "%pages%", String.valueOf(all), "%max%", String.valueOf(this.most()))
                .on(Material.ENDER_CHEST, this.plugin.lang().get(player, "ps-name")));
        if (window.page < all) {
            window.inventory.setItem(53, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-next"), List.of()));
        } else if (all < this.most()) {
            Price price = this.prices.get(all);
            Currency currency = this.currency(price.currency().isBlank() ? null : price.currency());
            window.inventory.setItem(53, new Look(this.plugin, player).gap().text("ps-buy-lore").gap().price("look-price", currency, currency.scale(price.amount()))
                    .balance(currency, window.group, currency.scale(price.amount())).click("look-buy").on(Material.LIME_DYE, this.plugin.lang().get(player, "ps-buy", "%page%", String.valueOf(all + 1))));
        }
        Look.dress(window.inventory, CELLS);
        player.openInventory(window.inventory);
        if (window(player.getOpenInventory().getTopInventory()) == window) {
            this.open.put(player.getUniqueId(), window);
        } else {
            window.closed = true; // другой плагин не дал открыть / another plugin refused to open it
            this.queue(window, new LinkedHashMap<>(window.before));
        }
    }

    private void buy(Player player, Window window) {
        int all = this.pages(player, window.group);
        if (window.page != all || all >= this.most() || this.blocked(player) || this.closed(player)) {
            return;
        }
        Price price = this.prices.get(all);
        UUID uuid = player.getUniqueId();
        Currency currency = this.currency(price.currency().isBlank() ? null : price.currency());
        String group = currency.storageGroup(window.group);
        BigDecimal cost = currency.scale(price.amount());
        if (!this.accounts().withdraw(uuid, currency, group, cost, TxType.STORAGE, "storage", null, "storage page " + (all + 1)).success()) {
            Look.poor(this.plugin, player, currency, cost, window.group);
            return;
        }
        int now = this.owned(uuid, window.group) + 1;
        this.bought.put(uuid + "|" + window.group.toLowerCase(Locale.ROOT), now);
        this.plugin.tasks().async(() -> {
            this.data(uuid, "storage_" + window.group.toLowerCase(Locale.ROOT), String.valueOf(now));
            this.treasury().collect("shop", currency, group, cost, "storage page " + (all + 1));
        });
        this.send(player, "ps-bought", "%page%", String.valueOf(all + 1), "%price%", currency.format(cost));
        CustomMenus.playSound(player, "ENTITY_PLAYER_LEVELUP");
        this.turn(player, window.page + 1);
    }

    /** Другая страница: сначала закрыть эту (запишется), потом открыть. / Another page: close this one first (it is written), then open. */
    private void turn(Player player, int page) {
        this.plugin.tasks().player(player, () -> {
            player.closeInventory();
            this.open(player, page);
        });
    }

    // ------------------------------------------------------------------ the window

    private static Window window(Inventory inventory) {
        return inventory != null && inventory.getHolder() instanceof Window window ? window : null;
    }

    private boolean refused(ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            return false;
        }
        if (item.hasItemMeta()) {
            var data = item.getItemMeta().getPersistentDataContainer();
            if (data != null && data.has(new NamespacedKey(this.plugin, "menu_item"))) {
                return true;
            }
        }
        return this.config.getStringList("blocked").stream().anyMatch(name -> item.getType().name().matches(name.trim().toUpperCase(Locale.ROOT).replace("*", ".*")));
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onClick(InventoryClickEvent event) {
        Window window = window(event.getView().getTopInventory());
        if (window == null) {
            return;
        }
        Player player = (Player) event.getWhoClicked();
        int raw = event.getRawSlot();
        if (window.closed) {
            event.setCancelled(true);
            return;
        }
        if (raw >= CELLS && raw < 54) {
            event.setCancelled(true);
            ItemStack button = window.inventory.getItem(raw);
            if (raw == 48 && button != null && !button.getType().isAir()) {
                MainMenu.goHome(this.plugin, player);
            } else if (raw == 45 && window.page > 1) {
                this.turn(player, window.page - 1);
            } else if (raw == 53 && button != null && button.getType() == Material.ARROW) {
                this.turn(player, window.page + 1);
            } else if (raw == 53 && button != null && button.getType() == Material.LIME_DYE) {
                this.buy(player, window);
            }
            return;
        }
        ItemStack hotbar = event.getHotbarButton() >= 0 ? player.getInventory().getItem(event.getHotbarButton()) : null;
        ItemStack offhand = event.getClick().name().equals("SWAP_OFFHAND") ? player.getInventory().getItemInOffHand() : null;
        if (this.refused(raw < CELLS ? event.getCursor() : event.getCurrentItem()) || this.refused(hotbar) || this.refused(offhand)) {
            event.setCancelled(true);
            this.send(player, "ps-refused");
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDrag(InventoryDragEvent event) {
        Window window = window(event.getView().getTopInventory());
        if (window != null && (window.closed || this.refused(event.getOldCursor()) || event.getRawSlots().stream().anyMatch(slot -> slot >= CELLS && slot < 54))) {
            event.setCancelled(true);
        }
    }

    /** Вещи карты остаются на карте. / The map's items stay on the map. */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onTeleport(PlayerTeleportEvent event) {
        if (this.open.containsKey(event.getPlayer().getUniqueId()) && event.getTo() != null && event.getFrom().getWorld() != event.getTo().getWorld()) {
            event.getPlayer().closeInventory();
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onClose(InventoryCloseEvent event) {
        Window window = window(event.getInventory());
        if (window != null) {
            this.open.remove(event.getPlayer().getUniqueId(), window);
            this.finish((Player) event.getPlayer(), window);
        }
    }

    private Pending finish(Player player, Window window) {
        if (window.closed) {
            return null;
        }
        window.closed = true;
        Map<Integer, String> items = new LinkedHashMap<>();
        for (int slot = 0; slot < CELLS; slot++) {
            ItemStack item = window.inventory.getItem(slot);
            if (item != null && item.getType() != Material.AIR) {
                items.put(slot, Signs.encode(item));
            }
        }
        if (!items.equals(window.before)) {
            try {
                player.saveData(); // инвентарь и склад записаны вместе: после падения сервера вещь не окажется в двух местах / both are saved together
            } catch (RuntimeException ignored) {
                // не страшно: сохранит сам сервер / the server will save it itself
            }
        }
        return this.queue(window, items);
    }

    private Pending queue(Window window, Map<Integer, String> items) {
        Pending pending = new Pending(window, items);
        this.unsaved.put(window.id, pending);
        this.plugin.tasks().async(() -> this.store(pending));
        return pending;
    }

    private synchronized void store(Pending pending) {
        Window window = pending.window();
        if (this.unsaved.get(window.id) != pending) {
            return; // уже записано / already written
        }
        UsageStats.touch("Personal storage");
        try {
            for (int i = 0; i < 5; i++) {
                Rows.Shared row = this.storage().sharedGet(KIND, window.id);
                ClanVaults.Vault vault = row == null ? null : ClanVaults.read(window.id, row.data());
                if (vault == null || !vault.editor.equals(window.token)) {
                    // строка ушла другому (сервер завис дольше замка): чужое не затираем / the row was taken by someone else: don't overwrite it
                    this.plugin.getLogger().severe("storage: page " + window.id + " was taken over by another server, the last changes are not saved");
                    this.unsaved.remove(window.id, pending);
                    return;
                }
                vault.items.clear();
                vault.items.putAll(pending.items());
                vault.editor = "";
                vault.until = 0;
                if (this.storage().sharedUpdate(KIND, window.id, row.version(), row.version() + 1, ClanVaults.write(vault))) {
                    this.unsaved.remove(window.id, pending);
                    return;
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().severe("storage: page " + window.id + " could not be saved, it will be retried every minute: " + exception.getMessage());
        }
    }

    @Override
    public void minute() {
        List.copyOf(this.unsaved.values()).forEach(this::store);
        for (Window window : this.open.values()) {
            try {
                Rows.Shared row = this.storage().sharedGet(KIND, window.id);
                ClanVaults.Vault vault = row == null ? null : ClanVaults.read(window.id, row.data());
                if (vault != null && vault.editor.equals(window.token)) {
                    vault.until = this.plugin.now() + LOCK;
                    this.storage().sharedUpdate(KIND, window.id, row.version(), row.version() + 1, ClanVaults.write(vault));
                }
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("storage: " + exception.getMessage());
            }
        }
    }

    void shutdown() {
        this.open.forEach((uuid, window) -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                this.finish(player, window);
                try {
                    player.closeInventory();
                } catch (Throwable folia) {
                    // сервер уже выключается / the server is stopping
                }
            }
        });
        this.open.clear();
        List.copyOf(this.unsaved.values()).forEach(this::store);
    }

    /** Вайп карты: clear-on-wipe: true — очистить склады этой карты. / A map wipe: clear-on-wipe: true — empty this map's storages. */
    void wiped(String group) {
        if (!this.enabled || !this.config.getBoolean("clear-on-wipe", false)) {
            return;
        }
        String part = ":" + group.toLowerCase(Locale.ROOT) + ":";
        for (Window window : this.open.values()) {
            if (window.group.equalsIgnoreCase(group)) {
                window.closed = true;
            }
        }
        this.unsaved.keySet().removeIf(id -> id.contains(part));
        try {
            for (Map.Entry<String, Rows.Shared> row : this.storage().sharedAll(KIND).entrySet()) {
                if (row.getKey().contains(part)) {
                    this.storage().sharedDelete(KIND, row.getKey(), row.getValue().version());
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("storage: " + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------ commands, placeholders

    /** storage_pages — страниц у игрока на этой карте, storage_max — сколько всего бывает. / storage_pages — the player's pages here, storage_max — the most. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (params.equals("storage_max")) {
            return String.valueOf(this.most());
        }
        return params.equals("storage_pages") && player != null && player.getPlayer() != null ? String.valueOf(this.pages(player.getPlayer(), this.group(player.getUniqueId()))) : null;
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("storage"), this.commandAliases(List.of()), "ibeconomy.storage") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                PersonalStorage.this.open(player, args.length == 0 ? 1 : (int) Math.max(1, Math.min(54, number(args[0], 1))));
            }
        });
    }
}

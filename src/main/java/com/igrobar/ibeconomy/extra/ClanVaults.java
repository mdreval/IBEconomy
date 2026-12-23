package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.network.SharedMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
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
 * 1.5.2: склад клана — общий сундук, свой на каждой карте. Менять вещи одновременно может один человек (на всей сети),
 * остальные в этот момент только смотрят, поэтому вещи не двоятся.
 * 1.5.2: clan storage — a shared chest, one per map. One person at a time (in the whole network) can move items, the others
 * only look meanwhile, so items can't be duplicated.
 */
final class ClanVaults implements Listener {
    private static final long LOCK = 180_000L;

    /** Содержимое и кто сейчас меняет. / The contents and who is editing now. */
    static final class Vault {
        final Map<Integer, String> items = new ConcurrentHashMap<>();
        volatile String editor = "";
        volatile String editorName = "";
        volatile long until;

        boolean busy(String token, long now) {
            return !this.editor.isEmpty() && !this.editor.equals(token) && this.until > now;
        }
    }

    /** Открытое окно склада. / An open storage window. */
    static final class Window implements InventoryHolder {
        final String id;
        final String clan;
        final String group;
        final String token;
        final boolean edit;
        final Map<Integer, String> before = new LinkedHashMap<>();
        Inventory inventory;
        long refreshed;
        boolean closed;

        Window(String id, String clan, String group, String token, boolean edit) {
            this.id = id;
            this.clan = clan;
            this.group = group;
            this.token = token;
            this.edit = edit;
        }

        @Override
        public Inventory getInventory() {
            return this.inventory;
        }
    }

    private record Pending(Window window, Map<Integer, String> items) {
    }

    private final IBEconomy plugin;
    private final ClanSystem clans;
    final SharedMap<Vault> vaults;
    private final Map<UUID, Window> open = new ConcurrentHashMap<>();
    /** База сети была недоступна при закрытии: записать позже. / The network database was down on close: write later. */
    private final Map<String, Pending> unsaved = new ConcurrentHashMap<>();
    /** Записываются прямо сейчас. / Being written right now. */
    private final java.util.Set<String> saving = ConcurrentHashMap.newKeySet();

    ClanVaults(IBEconomy plugin, ClanSystem clans, SharedMap<Vault> vaults) {
        this.plugin = plugin;
        this.clans = clans;
        this.vaults = vaults;
    }

    static String write(Vault vault) {
        List<Object> out = new ArrayList<>(List.of("editor", vault.editor, "name", vault.editorName, "until", vault.until));
        vault.items.forEach((slot, item) -> out.addAll(List.of("s" + slot, item)));
        return Fields.write(out.toArray());
    }

    static Vault read(String id, String text) {
        try {
            Fields fields = Fields.read(text);
            Vault vault = new Vault();
            vault.editor = fields.get("editor", "");
            vault.editorName = fields.get("name", "");
            vault.until = fields.number("until");
            for (String key : fields.keys()) {
                if (key.matches("s\\d+")) {
                    vault.items.put(Integer.parseInt(key.substring(1)), fields.get(key));
                }
            }
            return vault;
        } catch (RuntimeException exception) {
            return null;
        }
    }

    static String key(String clan, String group) {
        return clan + ":" + group;
    }

    /** Нельзя на склад: чеки, ключи, список blocked. / Not allowed: banknotes, keys, the blocked list. */
    boolean blocked(ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            return false;
        }
        if (item.hasItemMeta()) {
            var data = item.getItemMeta().getPersistentDataContainer();
            for (String key : List.of("note_id", "ibcase_key", "menu_item")) {
                if (data != null && data.has(new org.bukkit.NamespacedKey(this.plugin, key))) {
                    return true;
                }
            }
        }
        for (String name : this.clans.yml().getStringList("vault.blocked")) {
            if (name.equalsIgnoreCase(item.getType().name())) {
                return true;
            }
        }
        return false;
    }

    /** Открыть (в фоне). look — только посмотреть. / Open (in background). look — only look. */
    void show(Player player, Clan clan, String group, boolean look) {
        String id = key(clan.id, group);
        int size = Math.max(9, Math.min(54, this.clans.level(clan).vault() / 9 * 9));
        String token = player.getUniqueId() + "@" + (this.plugin.network() == null ? "-" : this.plugin.network().serverName());
        long now = this.plugin.now();
        Vault vault;
        for (int i = 0; i < 40 && this.saving.contains(id); i++) {
            try {
                Thread.sleep(50); // прошлое окно ещё дописывается / the previous window is still being written
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.open.containsKey(player.getUniqueId())) {
            return;
        }
        boolean edit = !look && !this.unsaved.containsKey(id) && !this.saving.contains(id);
        if (edit) {
            String name = player.getName();
            vault = this.vaults.change(id, Vault::new, v -> {
                if (v.busy(token, now)) {
                    return false;
                }
                v.editor = token;
                v.editorName = name;
                v.until = now + LOCK;
                return true;
            });
            if (vault == null) {
                edit = false;
                Vault busy = this.vaults.get(id);
                this.clans.send(player, "cl-vault-busy", "%player%", busy == null || busy.editorName.isEmpty() ? "?" : busy.editorName);
            }
        } else {
            vault = null;
        }
        if (vault == null) {
            this.vaults.refresh(id);
            vault = this.vaults.get(id);
        }
        Map<Integer, String> items = vault == null ? Map.of() : new LinkedHashMap<>(vault.items);
        // вещи за пределами размера (уровень понизили) всё равно показать / items beyond the size (the level was lowered) are still shown
        int rows = Math.max(size, items.keySet().stream().mapToInt(slot -> slot / 9 * 9 + 9).max().orElse(9));
        Window window = new Window(id, clan.id, group, token, edit);
        window.refreshed = System.currentTimeMillis();
        window.before.putAll(items);
        this.plugin.tasks().player(player, () -> {
            if (!player.isOnline() || this.open.containsKey(player.getUniqueId()) || window.edit && !group.equalsIgnoreCase(this.plugin.service().groupOf(player.getUniqueId()))) {
                this.release(window);
                return;
            }
            Inventory inventory = Bukkit.createInventory(window, Math.min(54, rows), Menu.fit(this.clans.text(player,
                    window.edit ? "cl-vault-name" : "cl-vault-view", "%clan%", clan.name, "%map%", this.plugin.groupDisplayName(group, player))));
            window.inventory = inventory;
            window.before.forEach((slot, item) -> {
                if (slot < inventory.getSize()) {
                    inventory.setItem(slot, Signs.decode(item));
                }
            });
            this.open.put(player.getUniqueId(), window);
            player.openInventory(inventory);
        });
    }

    private void release(Window window) {
        if (window.edit) {
            this.plugin.tasks().async(() -> this.vaults.change(window.id, v -> {
                if (!v.editor.equals(window.token)) {
                    return false;
                }
                v.editor = "";
                v.until = 0;
                return true;
            }));
        }
    }

    private static Window window(Inventory inventory) {
        return inventory != null && inventory.getHolder() instanceof Window window ? window : null;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onClick(InventoryClickEvent event) {
        Window window = window(event.getView().getTopInventory());
        if (window == null) {
            return;
        }
        if (!window.edit) {
            event.setCancelled(true);
            return;
        }
        Player player = (Player) event.getWhoClicked();
        ItemStack hotbar = event.getHotbarButton() >= 0 ? player.getInventory().getItem(event.getHotbarButton()) : null;
        boolean top = event.getClickedInventory() != null && event.getClickedInventory().equals(event.getView().getTopInventory());
        ItemStack offhand = event.getClick().name().equals("SWAP_OFFHAND") ? player.getInventory().getItemInOffHand() : null;
        if (this.blocked(top ? event.getCursor() : event.getCurrentItem()) || this.blocked(hotbar) || this.blocked(offhand)) {
            event.setCancelled(true);
            this.clans.send(player, "cl-vault-blocked");
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDrag(InventoryDragEvent event) {
        Window window = window(event.getView().getTopInventory());
        if (window != null && (!window.edit || this.blocked(event.getOldCursor()))) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onTeleport(PlayerTeleportEvent event) {
        // вещи карты остаются на карте / the map's items stay on the map
        if (this.open.containsKey(event.getPlayer().getUniqueId()) && event.getTo() != null && event.getFrom().getWorld() != event.getTo().getWorld()) {
            event.getPlayer().closeInventory();
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onClose(InventoryCloseEvent event) {
        Window window = window(event.getInventory());
        if (window != null) {
            this.open.remove(event.getPlayer().getUniqueId(), window);
            this.finish(window, (Player) event.getPlayer(), true);
        }
    }

    private void finish(Window window, Player player, boolean async) {
        if (!window.edit || window.closed) {
            return;
        }
        window.closed = true;
        Map<Integer, String> items = new LinkedHashMap<>();
        ItemStack[] contents = window.inventory.getContents();
        for (int i = 0; i < contents.length; i++) {
            if (contents[i] != null && contents[i].getType() != Material.AIR) {
                items.put(i, Signs.encode(contents[i]));
            }
        }
        String name = player.getName();
        Map<String, Integer> moved = difference(window.before, contents);
        Runnable save = () -> {
            this.store(window, items);
            moved.forEach((item, amount) -> this.clans.log(window.clan, amount > 0 ? "vault-in" : "vault-out", name, item + " x" + Math.abs(amount), window.group, ""));
        };
        if (async) {
            this.saving.add(window.id);
            this.plugin.tasks().async(() -> {
                try {
                    save.run();
                } finally {
                    this.saving.remove(window.id);
                }
            });
        } else {
            save.run();
        }
    }

    /** Что добавили (+) и забрали (-). / What was added (+) and taken (-). */
    private static Map<String, Integer> difference(Map<Integer, String> before, ItemStack[] after) {
        Map<String, Integer> out = new LinkedHashMap<>();
        for (String text : before.values()) {
            ItemStack item = Signs.decode(text);
            if (item != null) {
                out.merge(item.getType().name(), -item.getAmount(), Integer::sum);
            }
        }
        for (ItemStack item : after) {
            if (item != null && item.getType() != Material.AIR) {
                out.merge(item.getType().name(), item.getAmount(), Integer::sum);
            }
        }
        out.values().removeIf(amount -> amount == 0);
        return out;
    }

    private void store(Window window, Map<Integer, String> items) {
        Vault done = this.vaults.change(window.id, Vault::new, v -> {
            v.items.clear();
            v.items.putAll(items);
            if (v.editor.equals(window.token)) {
                v.editor = "";
                v.until = 0;
            }
            return true;
        });
        if (done == null) {
            this.unsaved.put(window.id, new Pending(window, items));
            this.plugin.getLogger().severe("Clan storage " + window.id + " could not be saved, it will be retried every minute.");
        } else {
            this.unsaved.remove(window.id);
        }
    }

    void minute() {
        for (Pending pending : List.copyOf(this.unsaved.values())) {
            this.store(pending.window(), pending.items());
        }
        long now = this.plugin.now();
        for (Window window : this.open.values()) {
            if (window.edit) {
                this.vaults.change(window.id, v -> {
                    if (!v.editor.equals(window.token)) {
                        return false;
                    }
                    v.until = now + LOCK;
                    return true;
                });
            }
        }
    }

    /** Закрыть всем окна этого склада (вайп, роспуск). / Close this storage's windows (a wipe, a disband). */
    void closeAll(String id) {
        this.open.forEach((uuid, window) -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null && window.id.equals(id)) {
                window.closed = true; // содержимое этого окна больше не действует / this window's contents no longer count
                this.plugin.tasks().player(player, player::closeInventory);
            }
        });
    }

    void shutdown() {
        this.open.forEach((uuid, window) -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                this.finish(window, player, false);
                try {
                    player.closeInventory();
                } catch (RuntimeException ignored) {
                    // сервер уже выключается / the server is stopping
                }
            }
        });
        this.open.clear();
    }
}

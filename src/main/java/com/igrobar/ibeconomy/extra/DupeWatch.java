package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.util.Text;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.BlockState;
import org.bukkit.block.Container;
import org.bukkit.block.DoubleChest;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.BundleMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.5.0: поиск дюпа. Раз в пару минут считает у игроков ценные предметы (инвентарь, эндер-сундук, шалкеры, мешки). Прибавка,
 * которую не объясняют подбор с земли, сундуки и покупки в плагине, — тревога админам. Сам ничего не отбирает.
 * По желанию ставит на нестакающиеся ценности скрытый номер: два предмета с одним номером — это точно дюп.
 * 1.5.0: dupe watch. Every couple of minutes it counts players' valuables (inventory, ender chest, shulkers, bundles). An
 * increase not explained by pickups, chests and plugin purchases alerts the staff. It never takes anything away.
 * Optionally it puts a hidden number on unstackable valuables: two items with one number are certainly a dupe.
 */
public final class DupeWatch extends Feature implements Listener {
    private static NamespacedKey mark;
    /** Предмет → [семья, вес]: блок алмазов = 9 алмазов. / Item → [family, weight]: a diamond block = 9 diamonds. */
    private static final Map<Material, Object[]> FAMILY = new HashMap<>();

    static {
        family("DIAMOND", "DIAMOND_BLOCK");
        family("EMERALD", "EMERALD_BLOCK");
        family("NETHERITE_INGOT", "NETHERITE_BLOCK");
        family("GOLD_INGOT", "GOLD_BLOCK");
        family("IRON_INGOT", "IRON_BLOCK");
    }

    private static void family(String item, String block) {
        FAMILY.put(Material.valueOf(block), new Object[] {Material.valueOf(item), 9});
    }

    /** Последний подсчёт игрока. / A player's last count. */
    private static final class Snapshot {
        String group;
        Map<Material, Integer> counts;
    }

    private final Map<Material, Integer> watched = new ConcurrentHashMap<>();
    private final Map<UUID, Snapshot> snapshots = new ConcurrentHashMap<>();
    /** Откуда законно пришло: uuid → предмет → штук. / Legit income: uuid → item → count. */
    private final Map<UUID, Map<Material, Integer>> explained = new ConcurrentHashMap<>();
    /** Содержимое открытого сундука. / The opened container's contents. */
    private final Map<UUID, Map<Material, Integer>> opened = new ConcurrentHashMap<>();
    private final Map<UUID, Long> alerted = new ConcurrentHashMap<>();
    private final Deque<String> log = new ArrayDeque<>();
    private int minutes;

    public DupeWatch(IBEconomy plugin) {
        super(plugin);
        mark = new NamespacedKey(plugin, "item_id");
    }

    @Override
    protected String path() {
        return "dupe-watch";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected void reloaded() {
        this.watched.clear();
        ConfigurationSection items = this.config.getConfigurationSection("items");
        if (items != null) {
            for (String key : items.getKeys(false)) {
                Material material = Material.matchMaterial(key);
                if (material != null && items.getInt(key) > 0) {
                    this.watched.put(material, items.getInt(key));
                }
            }
        }
        if (!this.enabled) {
            this.snapshots.clear();
            this.explained.clear();
            this.opened.clear();
        }
    }

    // ------------------------------------------------------------------ counting

    private void add(Map<Material, Integer> counts, ItemStack item, int depth) {
        if (item == null || item.getType().isAir() || depth > 3) {
            return;
        }
        Object[] family = FAMILY.get(item.getType());
        Material material = family == null ? item.getType() : (Material) family[0];
        if (this.watched.containsKey(material)) {
            counts.merge(material, item.getAmount() * (family == null ? 1 : (int) family[1]), Integer::sum);
        } else if (family != null && this.watched.containsKey(item.getType())) {
            counts.merge(item.getType(), item.getAmount(), Integer::sum);
        }
        if (!item.hasItemMeta()) {
            return;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta instanceof BlockStateMeta state && state.hasBlockState() && state.getBlockState() instanceof Container box) {
            for (ItemStack inside : box.getInventory().getContents()) {
                this.add(counts, inside, depth + 1);
            }
        } else if (meta instanceof BundleMeta bundle && bundle.hasItems()) {
            for (ItemStack inside : bundle.getItems()) {
                this.add(counts, inside, depth + 1);
            }
        }
    }

    private Map<Material, Integer> count(Inventory... inventories) {
        Map<Material, Integer> counts = new HashMap<>();
        for (Inventory inventory : inventories) {
            for (ItemStack item : inventory.getContents()) {
                this.add(counts, item, 0);
            }
        }
        return counts;
    }

    private Map<Material, Integer> count(Player player) {
        Map<Material, Integer> counts = this.count(player.getInventory(), player.getEnderChest());
        this.add(counts, player.getItemOnCursor(), 0);
        return counts;
    }

    /** Законная выдача предмета плагином. / A legit item given by the plugin. */
    public void explain(UUID uuid, ItemStack item) {
        if (this.enabled && item != null) {
            Map<Material, Integer> counts = new HashMap<>();
            this.add(counts, item, 0);
            counts.forEach((material, n) -> this.explained.computeIfAbsent(uuid, k -> new ConcurrentHashMap<>()).merge(material, n, Integer::sum));
        }
    }

    void explain(UUID uuid, ItemStack item, int amount) {
        if (this.enabled && item != null) {
            Map<Material, Integer> counts = new HashMap<>();
            ItemStack one = item.clone();
            one.setAmount(1);
            this.add(counts, one, 0);
            counts.forEach((material, n) -> this.explained.computeIfAbsent(uuid, k -> new ConcurrentHashMap<>()).merge(material, n * amount, Integer::sum));
        }
    }

    // ------------------------------------------------------------------ events

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPickup(EntityPickupItemEvent event) {
        if (this.enabled && event.getEntity() instanceof Player player) {
            this.explain(player.getUniqueId(), event.getItem().getItemStack());
        }
    }

    /** Сундук, бочка, воронка, повозка, эндер-сундук — но не меню плагинов. / A real container, not a plugin menu. */
    private static boolean real(Inventory inventory) {
        Object holder = inventory.getHolder();
        // 1.5.5: личный склад и склад клана — тоже настоящие вещи / the personal and the clan storage hold real items too
        return holder instanceof PersonalStorage.Window || holder instanceof ClanVaults.Window || holder instanceof BlockState || holder instanceof DoubleChest || holder instanceof org.bukkit.entity.Entity && !(holder instanceof Player);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onOpen(InventoryOpenEvent event) {
        if (this.enabled && real(event.getInventory())) {
            this.opened.put(event.getPlayer().getUniqueId(), this.count(event.getInventory()));
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onClose(InventoryCloseEvent event) {
        this.settle(event.getPlayer().getUniqueId(), event.getInventory(), true);
    }

    /** Что игрок забрал из сундука, то объяснено. / What the player took from a container is explained. */
    private void settle(UUID uuid, Inventory inventory, boolean close) {
        Map<Material, Integer> before = close ? this.opened.remove(uuid) : this.opened.get(uuid);
        if (before == null || !this.enabled) {
            return;
        }
        Map<Material, Integer> now = this.count(inventory);
        before.forEach((material, n) -> {
            int taken = n - now.getOrDefault(material, 0);
            if (taken > 0) {
                this.explained.computeIfAbsent(uuid, k -> new ConcurrentHashMap<>()).merge(material, taken, Integer::sum);
            }
        });
        if (!close) {
            this.opened.put(uuid, now);
        }
    }

    @EventHandler
    public void onWorld(PlayerChangedWorldEvent event) {
        this.forgetPlayer(event.getPlayer().getUniqueId()); // у карты может быть свой инвентарь / a map may have its own inventory
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.forgetPlayer(event.getPlayer().getUniqueId());
        this.opened.remove(event.getPlayer().getUniqueId());
    }

    private void forgetPlayer(UUID uuid) {
        this.snapshots.remove(uuid);
        this.explained.remove(uuid);
    }

    // ------------------------------------------------------------------ checking

    @Override
    public void minute() {
        if (++this.minutes % Math.max(1, this.config.getInt("interval-minutes", 2)) != 0) {
            return;
        }
        Map<String, String> seen = new ConcurrentHashMap<>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.plugin.tasks().player(player, () -> this.check(player, seen));
        }
    }

    private void check(Player player, Map<String, String> seen) {
        if (!player.isOnline() || player.getGameMode() == GameMode.CREATIVE || player.hasPermission("ibeconomy.dupewatch.bypass")
                || this.onMap(this.list("disabled-maps"), this.group(player.getUniqueId()))) {
            this.forgetPlayer(player.getUniqueId());
            return;
        }
        UUID uuid = player.getUniqueId();
        if (this.opened.containsKey(uuid)) {
            this.settle(uuid, player.getOpenInventory().getTopInventory(), false);
        }
        Snapshot last = this.snapshots.get(uuid);
        Snapshot now = new Snapshot();
        now.group = this.group(uuid);
        now.counts = this.count(player);
        this.snapshots.put(uuid, now);
        Map<Material, Integer> legit = this.explained.remove(uuid);
        if (last != null && last.group.equalsIgnoreCase(now.group)) {
            for (Map.Entry<Material, Integer> entry : now.counts.entrySet()) {
                int extra = entry.getValue() - last.counts.getOrDefault(entry.getKey(), 0) - (legit == null ? 0 : legit.getOrDefault(entry.getKey(), 0));
                int limit = this.watched.getOrDefault(entry.getKey(), Integer.MAX_VALUE);
                if (extra >= limit) {
                    this.alert(player, "dupe-alert", entry.getKey(), extra, entry.getValue());
                }
            }
        }
        if (this.config.getBoolean("mark-items.enabled", false)) {
            this.marks(player, seen);
        }
    }

    /** Номера на нестакающихся ценностях. / Numbers on unstackable valuables. */
    private void marks(Player player, Map<String, String> seen) {
        Set<String> kinds = new HashSet<>(this.list("mark-items.items").stream().map(name -> name.toUpperCase(Locale.ROOT)).toList());
        for (Inventory inventory : new Inventory[] {player.getInventory(), player.getEnderChest()}) {
            for (int slot = 0; slot < inventory.getSize(); slot++) {
                ItemStack item = inventory.getItem(slot);
                if (item == null || item.getMaxStackSize() != 1 || !kinds.contains(item.getType().name())) {
                    continue;
                }
                ItemMeta meta = item.getItemMeta();
                String id = meta.getPersistentDataContainer().get(mark, PersistentDataType.STRING);
                if (id == null) {
                    meta.getPersistentDataContainer().set(mark, PersistentDataType.STRING, UUID.randomUUID().toString().substring(0, 18));
                    item.setItemMeta(meta);
                    inventory.setItem(slot, item);
                    continue;
                }
                String other = seen.putIfAbsent(id, player.getName());
                if (other != null) {
                    this.alert(player, "dupe-alert-mark", item.getType(), 2, 0, "%other%", other);
                }
            }
        }
    }

    /** Предмет без метки — для сравнения. / The item without the mark — for comparing. */
    static ItemStack clean(ItemStack item) {
        if (mark != null && item != null && item.hasItemMeta()) {
            ItemMeta meta = item.getItemMeta();
            if (meta.getPersistentDataContainer().has(mark, PersistentDataType.STRING)) {
                meta.getPersistentDataContainer().remove(mark);
                item.setItemMeta(meta);
            }
        }
        return item;
    }

    private void alert(Player player, String key, Material material, int extra, int total, Object... more) {
        List<Object> values = new ArrayList<>(List.of("%player%", player.getName(), "%item%", material.name().toLowerCase(Locale.ROOT), "%count%", String.valueOf(extra),
                "%total%", String.valueOf(total), "%x%", String.valueOf(player.getLocation().getBlockX()), "%y%", String.valueOf(player.getLocation().getBlockY()),
                "%z%", String.valueOf(player.getLocation().getBlockZ()), "%world%", player.getWorld().getName()));
        values.addAll(List.of(more));
        Object[] placeholders = values.toArray();
        String text = Text.strip(this.plugin.lang().server(key, placeholders));
        synchronized (this.log) {
            this.log.addFirst(new SimpleDateFormat("dd.MM HH:mm").format(new Date()) + " " + text);
            while (this.log.size() > 50) {
                this.log.removeLast();
            }
        }
        this.plugin.audit("DUPE? " + text);
        long now = System.currentTimeMillis();
        Long last = this.alerted.put(player.getUniqueId(), now);
        if (last != null && now - last < 30_000L) {
            return;
        }
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online.hasPermission("ibeconomy.protection.alerts")) {
                this.send(online, key, placeholders);
            }
        }
        if (this.config.getBoolean("freeze", false) && this.plugin.guard() != null) {
            this.plugin.tasks().async(() -> {
                try {
                    this.plugin.guard().setFrozen(player.getUniqueId(), true, "dupe-watch: " + extra + " " + material);
                } catch (java.sql.SQLException exception) {
                    this.plugin.getLogger().warning("dupe-watch: " + exception.getMessage());
                }
            });
        }
    }

    @Override
    public List<BaseCommand> commands() {
        DupeWatch watch = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("dupecheck"), this.commandAliases(List.of()), "ibeconomy.dupewatch") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length == 0) {
                    List<String> lines;
                    synchronized (watch.log) {
                        lines = new ArrayList<>(watch.log);
                    }
                    this.send(sender, lines.isEmpty() ? "dupe-log-empty" : "dupe-log", "%label%", label);
                    lines.stream().limit(10).forEach(line -> sender.sendMessage(Text.color("&7" + line)));
                    return;
                }
                Player target = Bukkit.getPlayerExact(args[0]);
                if (target == null) {
                    this.send(sender, "player-not-found", "%player%", args[0]);
                    return;
                }
                this.plugin.tasks().player(target, () -> {
                    Map<Material, Integer> counts = watch.count(target);
                    this.send(sender, "dupe-player", "%player%", target.getName());
                    counts.entrySet().stream().sorted(Map.Entry.<Material, Integer>comparingByValue().reversed())
                            .forEach(entry -> sender.sendMessage(Text.color(" &7" + entry.getKey().name().toLowerCase(Locale.ROOT) + ": &f" + entry.getValue())));
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? players() : List.of();
            }
        });
    }
}

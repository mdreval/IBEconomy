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
    /** 1.4.4: кнопки возврата внизу слева, если есть место. / The way-back buttons bottom-left if there is room. */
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
        this.glass.remove(slot);
        this.inventory.setItem(slot, Look.named(this.site ? Look.signed(item) : item));
        if (action == null) {
            this.actions.remove(slot);
        } else {
            this.actions.put(slot, action);
        }
        return this;
    }

    /** 1.5.8: клетки рамки и заливки: кнопка возврата встаёт на их место. / Cells of the frame and the fill: a way-back button takes their place. */
    private final java.util.Set<Integer> glass = new java.util.HashSet<>();

    Menu glass(int slot, ItemStack item) {
        this.inventory.setItem(slot, item);
        this.glass.add(slot);
        return this;
    }

    private boolean site = true;

    /** 1.5.4: без строки с сайтом: здесь лежат вещи игроков. / No site line: players' own items are shown here. */
    public Menu noSite() {
        this.site = false;
        return this;
    }

    private final Map<Integer, Consumer<ItemMeta>> live = new HashMap<>();

    /** 1.5.2: предмет меняется, пока меню открыто (бегущий тег). / An item that keeps changing while the menu is open (a running tag). */
    public Menu live(int slot, Consumer<ItemMeta> change) {
        this.live.put(slot, change);
        return this;
    }

    private final Map<Integer, List<Material>> turns = new HashMap<>();
    private int frame;

    /** 1.6.2: значок сменяется каждую секунду, остальное у него то же (мультиинструмент). / The icon changes every second, all the rest of it stays (the multi-tool). */
    public Menu turns(int slot, List<Material> icons) {
        if (icons.size() > 1) {
            this.turns.put(slot, icons);
        }
        return this;
    }

    private void turn() {
        if (++this.frame % 5 != 0) {
            return;
        }
        this.turns.forEach((slot, icons) -> {
            ItemStack item = this.inventory.getItem(slot);
            if (item != null && icons.contains(item.getType())) {
                item.setType(icons.get((icons.indexOf(item.getType()) + 1) % icons.size()));
                this.inventory.setItem(slot, item);
            }
        });
    }

    /** Следующий кадр живых предметов (поток игрока). / The next frame of the live items (the player's thread). */
    void animate(IBEconomy plugin, Player player) {
        if (this.live.isEmpty() && this.turns.isEmpty()) {
            return;
        }
        plugin.tasks().playerLater(player, () -> {
            org.bukkit.inventory.InventoryView view = player.isOnline() ? player.getOpenInventory() : null;
            if (view == null || view.getTopInventory().getHolder() != this) {
                return;
            }
            this.live.forEach((slot, change) -> {
                ItemStack item = this.inventory.getItem(slot);
                ItemMeta meta = item == null ? null : item.getItemMeta();
                if (meta != null) {
                    change.accept(meta);
                    item.setItemMeta(meta);
                    this.inventory.setItem(slot, item);
                }
            });
            this.turn();
            this.animate(plugin, player);
        }, 4L);
    }

    /** Без кнопки «Главное меню» (само главное меню). / Without the Main menu button (the main menu itself). */
    public Menu noHome() {
        this.home = false;
        return this;
    }

    private boolean framed;
    private boolean admin;
    private int[] backSlots;

    /** 1.5.1: рамка из стекла — кнопки возврата встают на её место внизу. / A glass frame — the way-back buttons replace its bottom row. */
    public Menu framed() {
        this.framed = true;
        return this;
    }

    /** 1.5.1: меню админа — назад в раздел админа. / An admin menu — back to the admin section. */
    public Menu admin() {
        this.admin = true;
        return this;
    }

    /** 1.5.1: свои места для кнопок возврата. / Own slots for the way-back buttons. */
    public Menu backAt(int... slots) {
        this.backSlots = slots;
        return this;
    }

    private boolean free(int slot) {
        ItemStack current = this.inventory.getItem(slot);
        if (this.glass.contains(slot)) {
            return true;
        }
        return current == null || current.getType() == Material.AIR ? !this.actions.containsKey(slot)
                : this.framed && current.getType().name().endsWith("_STAINED_GLASS_PANE");
    }

    /** Есть своя «Назад» — это подменю. / It has its own Back — a submenu. */
    private boolean submenu(IBEconomy plugin, Player player) {
        List<String> names = List.of(plugin.lang().get(player, "ah-back"), plugin.lang().get(player, "menu-back"));
        for (ItemStack item : this.inventory.getContents()) {
            if (item != null && item.hasItemMeta() && item.getItemMeta().hasDisplayName() && names.contains(item.getItemMeta().getDisplayName())) {
                return true;
            }
        }
        return false;
    }

    private void ways(Player player) {
        IBEconomy plugin = org.bukkit.plugin.java.JavaPlugin.getPlugin(IBEconomy.class);
        if (this.submenu(plugin, player)) {
            return;
        }
        int first = this.inventory.getSize() - 9;
        int[] slots = this.backSlots != null ? this.backSlots : this.framed ? java.util.stream.IntStream.range(first, first + 9).toArray() : new int[] {first};
        int next = 0;
        for (MainMenu.Way way : MainMenu.ways(plugin, player, this.admin)) {
            while (next < slots.length && !this.free(slots[next])) {
                next++;
            }
            if (next >= slots.length) {
                return;
            }
            this.set(slots[next++], way.item(), click -> MainMenu.go(plugin, click.player(), way));
        }
    }

    private Consumer<ItemStack> onInventory;

    /** 1.5.1: клик по вещи в своём инвентаре (сама вещь остаётся). / A click on an item in the player's own inventory (it stays). */
    public Menu onInventory(Consumer<ItemStack> action) {
        this.onInventory = action;
        return this;
    }

    public void inventoryClick(ItemStack item) {
        if (this.onInventory != null && item != null && !item.getType().isAir()) {
            this.onInventory.accept(item);
        }
    }

    /** 1.5.2: заголовок не вылезает за окно: лишнее — «…». / A title never sticks out of the window: the rest becomes "…". */
    static String fit(String title) {
        int width = 0;
        for (int i = 0; i < title.length(); i++) {
            char c = title.charAt(i);
            if (c == '§') {
                i++;
                continue;
            }
            width += "i!.,:;|'·".indexOf(c) >= 0 ? 2 : c == 'l' ? 3 : " It[]".indexOf(c) >= 0 ? 4 : "fk()".indexOf(c) >= 0 ? 5 : "ЖШЩЮЫФМДжшщюыфмд".indexOf(c) >= 0 ? 7 : c > 0x2E80 ? 9 : 6;
            if (width > 160) {
                return title.substring(0, Math.max(0, i - 1)).stripTrailing() + "…";
            }
        }
        return title;
    }

    /** Свечение, как у зачарованного. / A glow, like an enchanted item. */
    public static ItemStack glow(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        // 1.5.4: зачарованный предмет блестит сам — его чары не прячем и не меняем / an enchanted item glints by itself: its enchantments stay visible
        if (meta != null && !meta.hasEnchants()) {
            org.bukkit.enchantments.Enchantment any = org.bukkit.enchantments.Enchantment.getByKey(org.bukkit.NamespacedKey.minecraft("unbreaking"));
            if (any != null) {
                meta.addEnchant(any, 1, true);
            }
            meta.addItemFlags(org.bukkit.inventory.ItemFlag.HIDE_ENCHANTS, org.bukkit.inventory.ItemFlag.HIDE_ATTRIBUTES);
            item.setItemMeta(meta);
        }
        return item;
    }

    public void open(Player player) {
        if (this.home && this.inventory.getSize() >= 18) {
            this.ways(player);
        }
        player.openInventory(this.inventory);
        if (!this.turns.isEmpty()) {
            this.animate(org.bukkit.plugin.java.JavaPlugin.getPlugin(IBEconomy.class), player);
        }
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
            meta.addItemFlags(org.bukkit.inventory.ItemFlag.HIDE_ATTRIBUTES); // без «Урон 8» на значках / no "8 Attack Damage" on icons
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

    /**
     * 1.5.5: предмет из другой версии Minecraft (или опечатка): на этом сервере такого нет. Такие товары, призы и строки не показываются,
     * а на версии, где предмет есть, появляются сами.
     * 1.5.5: an item of another Minecraft version (or a typo): this server has no such item. Such goods, prizes and lines are hidden and
     * appear by themselves on a version that has the item.
     */
    static boolean missing(Object spec) {
        if (!(spec instanceof String text)) {
            return false;
        }
        String name = text.trim().replaceFirst("(?i)^minecraft:", "").replaceFirst(":\\d+$", "");
        return name.matches("[A-Za-z][A-Za-z0-9_]*") && Material.matchMaterial(name) == null && Material.matchMaterial("STONE") != null;
    }

    public static Material material(String name, Material fallback) {
        Material material = name == null ? null : Material.matchMaterial(name);
        return material == null ? fallback : material;
    }
}

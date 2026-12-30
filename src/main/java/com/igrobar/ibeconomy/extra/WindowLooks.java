package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * 1.6.0: вид окон арены, дуэлей и событий: заголовок, цвет, рамка, заливка и надписи (game/windows.yml), меняются в /ibe editor → «Меню».
 * 1.6.0: the look of the arena, duel and event windows: the title, colour, frame, fill and texts (game/windows.yml), edited in /ibe editor → "Menus".
 */
public final class WindowLooks {
    static final String FILE = "windows.yml";
    /** Окна по порядку: id, значок, название по умолчанию. / Windows in order: id, icon, the default title. */
    static final Object[][] ALL = {{"arena", Material.IRON_SWORD, "ar-title"}, {"duel", Material.DIAMOND_SWORD, "du-title"}, {"events", Material.FIREWORK_ROCKET, "mx-title"}, {"airdrop", Material.CHEST, "ad-title"},
            {"trader", Material.WANDERING_TRADER_SPAWN_EGG, "sc-title"}, {"contest", Material.GOLDEN_HELMET, "cts-title"}, {"courier", Material.LEATHER_BOOTS, "co-title"}, {"boss", Material.WITHER_SKELETON_SKULL, "bo-title"}};

    private final IBEconomy plugin;
    private YamlConfiguration yaml = new YamlConfiguration();

    WindowLooks(IBEconomy plugin) {
        this.plugin = plugin;
    }

    void load() {
        this.plugin.saveFile(FILE);
        YamlConfiguration fresh = new YamlConfiguration();
        try {
            fresh.load(this.plugin.file(FILE));
            this.yaml = fresh;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning(FILE + ": " + exception.getMessage());
        }
    }

    private ConfigurationSection section(String id) {
        ConfigurationSection one = this.yaml.getConfigurationSection(id);
        return one == null ? new YamlConfiguration() : one;
    }

    String title(Player player, String id, String key, Object... values) {
        ConfigurationSection look = this.section(id);
        String own = look.getString("title", "");
        String title = own == null || own.isBlank() ? this.plugin.lang().get(player, key, values) : this.plugin.extras().customMenus().text(player, own);
        return Menu.fit(PrivatWindow.tint(title, look.getString("title-color", "")));
    }

    Menu menu(Player player, String id, int rows, String key, Object... values) {
        return new Menu(rows, this.title(player, id, key, values));
    }

    /** Рамка и заливка пустых клеток, потом открыть. / The frame and the fill of empty cells, then open. */
    void open(Player player, Menu menu, String id) {
        int size = menu.getInventory().getSize();
        Set<Integer> used = new HashSet<>();
        for (int slot = 0; slot < size; slot++) {
            org.bukkit.inventory.ItemStack item = menu.getInventory().getItem(slot);
            if (item != null && item.getType() != Material.AIR) {
                used.add(slot);
            }
        }
        PrivatWindow.decorate(this.plugin, player, menu, PrivatWindow.look(this.section(id)), size / 9, used);
        menu.open(player);
    }

    /** Стекло для клетки обычного окна; null — пусто. / The pane for a cell of a plain window; null — empty. */
    org.bukkit.inventory.ItemStack pane(Player player, String id, int slot, int rows) {
        return PrivatWindow.pane(this.plugin, player, PrivatWindow.look(this.section(id)), slot, rows);
    }

    static YamlCards.Book book(String id, Material icon) {
        return new YamlCards.Book("win-" + id, FILE, List.of("-"), icon, List.of(), YamlCards.look(), List.of(id), java.util.Map.of(), false, false);
    }

    static String plain(String text) {
        return Text.strip(Text.color(text));
    }
}

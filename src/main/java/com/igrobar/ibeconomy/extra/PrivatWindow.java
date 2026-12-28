package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * 1.5.7: вид окна «Блоки привата»: ряды, рамка, заливка, место каждого блока (private-blocks.maps.карта.shop и types.вид.slot) и карты по группам.
 * Ничего не записано — окно прежнее: блоки подряд, рядов сколько нужно.
 * 1.5.7: the look of the private block window: rows, frame, fill, every block's place (private-blocks.maps.map.shop and types.type.slot) and maps by group.
 * Nothing is written — the window is as before: blocks in a row, as many rows as needed.
 */
final class PrivatWindow {
    private static final int WIDE = 7;

    private PrivatWindow() {
    }

    static boolean framed(ConfigurationSection cfg) {
        return cfg != null && !cfg.getString("shop.frame", "").isBlank();
    }

    private static int room(int rows, boolean framed) {
        return framed && rows >= 3 ? (rows - 2) * WIDE : rows * 9;
    }

    /** Рядов в окне: shop.rows, 0 — сколько нужно; если блоки не помещаются — больше. / Rows of the window: shop.rows, 0 — as many as needed; more when the blocks don't fit. */
    static int rows(ConfigurationSection cfg, int count) {
        int asked = cfg == null ? 0 : Math.max(0, Math.min(6, cfg.getInt("shop.rows", 0)));
        boolean framed = framed(cfg);
        int rows = asked > 0 ? asked : framed ? 3 : 1;
        while (rows < 6 && room(rows, framed) < count) {
            rows++;
        }
        return rows;
    }

    /** Место каждого: записанное, остальные — в свободные клетки внутри рамки, по центру. / Everyone's place: the written one, the rest go to free cells inside the frame, centred. */
    static <T> Map<T, Integer> places(List<T> all, Function<T, Integer> written, int rows, boolean framed) {
        Map<T, Integer> places = new LinkedHashMap<>();
        Set<Integer> taken = new LinkedHashSet<>();
        for (T one : all) {
            int slot = written.apply(one);
            if (slot >= 0 && slot < rows * 9 && taken.add(slot)) {
                places.put(one, slot);
            }
        }
        List<T> left = all.stream().filter(one -> !places.containsKey(one)).toList();
        List<Integer> free = new ArrayList<>();
        if (framed && rows >= 3) {
            if (taken.isEmpty() && left.size() <= room(rows, true)) {
                int lines = (left.size() + WIDE - 1) / WIDE;
                int first = 1 + (rows - 2 - lines) / 2;
                for (int i = 0; i < left.size(); i++) {
                    int inLine = Math.min(WIDE, left.size() - i / WIDE * WIDE);
                    places.put(left.get(i), (first + i / WIDE) * 9 + 1 + (WIDE - inLine) / 2 + i % WIDE);
                }
                return places;
            }
            for (int slot = 9; slot < (rows - 1) * 9; slot++) {
                if (slot % 9 != 0 && slot % 9 != 8) {
                    free.add(slot);
                }
            }
        }
        for (int slot = 0; slot < rows * 9; slot++) {
            if (!free.contains(slot)) {
                free.add(slot);
            }
        }
        free.removeAll(taken);
        for (int i = 0; i < left.size() && i < free.size(); i++) {
            places.put(left.get(i), free.get(i));
        }
        return places;
    }

    /** Стекло на пустые клетки: рамка по краям, заливка внутри. null — клетка пустая. / Glass on empty cells: the frame on the edges, the fill inside. null — an empty cell. */
    static Material glass(ConfigurationSection cfg, int slot, int rows) {
        if (cfg == null) {
            return null;
        }
        boolean edge = rows < 3 || slot < 9 || slot >= (rows - 1) * 9 || slot % 9 == 0 || slot % 9 == 8;
        String name = edge && framed(cfg) ? cfg.getString("shop.frame", "") : cfg.getString("shop.fill", "");
        Material glass = name == null || name.isBlank() ? null : Material.matchMaterial(name.trim());
        return glass == null || glass.isAir() ? null : glass;
    }

    /** 1.5.8: цвета заголовка: те же имена, что у стекла; тёмные, чтобы читались на сером окне. / Title colours: the names are those of the glass; dark ones, readable on the grey window. */
    static final Map<String, String> INKS = inks();

    private static Map<String, String> inks() {
        Map<String, String> all = new LinkedHashMap<>();
        String[] codes = {"&f", "&7", "&8", "&0", "&#7A4A21", "&#B81414", "&#D96400", "&#D9A300", "&#4FA800", "&#1B6E1B", "&3", "&#2478C2", "&#2233B0", "&5", "&#B02FA8", "&#E0609A"};
        List<String> panes = glasses(); // GLASS ниже, ещё пуст / GLASS stands below, still empty
        for (int i = 0; i < codes.length; i++) {
            all.put(codes[i], panes.get(i + 1));
        }
        return java.util.Collections.unmodifiableMap(all);
    }

    static final List<String> COLOURS = new ArrayList<>(INKS.keySet());

    /** Готовый заголовок другим цветом: слова, переводы и жирность прежние; пусто — как есть. / A ready title in another colour: the words, translations and boldness stay; empty — as it is. */
    static String tint(String title, String colour) {
        return colour == null || colour.isBlank() ? title : com.igrobar.ibeconomy.util.Text.color(colour.trim()) + (title.contains("\u00a7l") ? "\u00a7l" : "") + com.igrobar.ibeconomy.util.Text.strip(title);
    }

    static boolean edge(ConfigurationSection cfg, int slot, int rows) {
        return framed(cfg) && (rows < 3 || slot < 9 || slot >= (rows - 1) * 9 || slot % 9 == 0 || slot % 9 == 8);
    }

    /** 1.5.8: вид окна из своего раздела: frame, fill, frame-lore, fill-lore. / A window's look from its own section. */
    static ConfigurationSection look(ConfigurationSection from) {
        ConfigurationSection cfg = new org.bukkit.configuration.file.YamlConfiguration();
        for (String key : List.of("frame", "fill", "frame-lore", "fill-lore")) {
            cfg.set("shop." + key, from == null ? null : from.get(key));
        }
        return cfg;
    }

    /** Стекло клетки вместе с надписью; null — клетка пустая. / A cell's glass with its text; null — an empty cell. */
    static org.bukkit.inventory.ItemStack pane(IBEconomy plugin, Player player, ConfigurationSection cfg, int slot, int rows) {
        Material glass = glass(cfg, slot, rows);
        return glass == null ? null : plugin.extras().customMenus().pane(player, glass, CustomMenus.strings(cfg, edge(cfg, slot, rows) ? "shop.frame-lore" : "shop.fill-lore"));
    }

    static void decorate(IBEconomy plugin, Player player, Menu menu, ConfigurationSection cfg, int rows, Set<Integer> used) {
        for (int slot = 0; slot < rows * 9; slot++) {
            org.bukkit.inventory.ItemStack glass = used.contains(slot) ? null : pane(plugin, player, cfg, slot, rows);
            if (glass != null) {
                menu.glass(slot, glass);
            }
        }
        if (framed(cfg)) {
            menu.framed(); // «Главное меню» встаёт на место стекла / the way home takes the place of the glass
        }
    }

    /**
     * Кнопка внизу по центру, чтобы не портить рамку: «Назад» — если пришли из другого окна, «Закрыть» — если открыли жителем, голограммой или командой.
     * The button at the bottom centre, so the frame stays whole: Back when the player came from another window, Close when a villager, a
     * hologram or a command opened it.
     */
    static void leave(IBEconomy plugin, Player player, Menu menu, int rows, Set<Integer> used, java.util.function.Consumer<Player> back) {
        int row = (rows - 1) * 9;
        int slot = java.util.stream.IntStream.of(4, 0, 8, 3, 5, 2, 6, 1, 7).map(cell -> row + cell).filter(cell -> !used.contains(cell)).findFirst().orElse(-1);
        if (slot < 0) {
            return;
        }
        menu.noHome();
        MainMenu trail = plugin.extras().mainMenu();
        if (back != null || trail.hasBack(player)) {
            menu.set(slot, Menu.item(Material.ARROW, plugin.lang().get(player, "ah-back"), List.of()), click -> {
                if (back != null) {
                    back.accept(click.player());
                } else {
                    trail.back(click.player());
                }
            });
        } else {
            menu.set(slot, Menu.item(Material.BARRIER, plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        }
    }

    /** anarchy_group, anarchy-2, Anarchy 10 → anarchy: одинаковые карты стоят под одной кнопкой. / Maps of one kind stand under one button. */
    static String family(String name) {
        String base = name.toLowerCase(Locale.ROOT).replaceFirst("_group$", "").replaceFirst("[ _-]*\\d+$", "").trim();
        return base.isEmpty() ? name.toLowerCase(Locale.ROOT) : base;
    }

    /** «Анархия 1» → «Анархия». / "Anarchy 1" → "Anarchy". */
    static String familyTitle(String title) {
        String base = title.replaceFirst("[ _#№-]*\\d+$", "").trim();
        return base.isEmpty() ? title : base;
    }

    static final List<String> GLASS = glasses();

    private static List<String> glasses() {
        List<String> all = new ArrayList<>(List.of(""));
        for (String colour : List.of("WHITE", "LIGHT_GRAY", "GRAY", "BLACK", "BROWN", "RED", "ORANGE", "YELLOW", "LIME", "GREEN", "CYAN", "LIGHT_BLUE", "BLUE", "PURPLE", "MAGENTA", "PINK")) {
            all.add(colour + "_STAINED_GLASS_PANE");
        }
        return List.copyOf(all);
    }
}

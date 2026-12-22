package com.igrobar.ibeconomy.extra;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

/**
 * 1.5.1: перенос магазинов из ShopGUI+ и EconomyShopGUI: каждый их раздел становится меню в menus/. Их файлы только читаются,
 * prices.yml и торговцы не меняются. / 1.5.1: shops from ShopGUI+ and EconomyShopGUI: every section becomes a menu in menus/.
 */
public final class ShopImport {
    /** Товар; цены — за одну штуку. / A good; prices are for one item. */
    public record Good(String material, BigDecimal buy, BigDecimal sell) {
    }

    public record Category(String id, String title, String icon, List<Good> goods) {
    }

    /** Что нашли: разделы, пропущенные товары, товары, которые продаются дороже, чем покупаются. / What was found. */
    public static final class Result {
        public final List<Category> categories = new ArrayList<>();
        public final List<String> skipped = new ArrayList<>();
        public final List<String> loops = new ArrayList<>();

        public int goods() {
            return this.categories.stream().mapToInt(c -> c.goods().size()).sum();
        }
    }

    private ShopImport() {
    }

    public static Result shopGui(File plugin) {
        Result result = new Result();
        for (File file : files(new File(plugin, "shops"))) {
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
            for (String id : yaml.getKeys(false)) {
                ConfigurationSection shop = yaml.getConfigurationSection(id);
                ConfigurationSection items = shop == null ? null : shop.getConfigurationSection("items");
                if (items == null) {
                    continue;
                }
                List<Good> goods = new ArrayList<>();
                for (String key : items.getKeys(false)) {
                    ConfigurationSection item = items.getConfigurationSection(key);
                    if (item == null) {
                        continue;
                    }
                    String type = item.getString("type", "item").toLowerCase(Locale.ROOT);
                    if (List.of("dummy", "special", "shoplink", "shop_link").contains(type)) {
                        continue; // украшение или кнопка / a decoration or a button
                    }
                    ConfigurationSection stack = item.getConfigurationSection("item");
                    String name = stack == null ? null : stack.getString("material", stack.getString("id"));
                    boolean plain = type.equals("item") && stack != null && stack.get("enchantments") == null && stack.get("name") == null && stack.get("lore") == null
                            && stack.get("potion") == null && stack.get("skin") == null && stack.get("model") == null && stack.get("customModelData") == null;
                    add(result, goods, id, key, plain ? name : null, name == null ? type : name, price(item, "buyPrice"), price(item, "sellPrice"),
                            stack == null ? 1 : Math.max(1, stack.getInt("quantity", stack.getInt("amount", 1))));
                }
                category(result, id, shop.getString("name", id), goods);
            }
        }
        return result;
    }

    public static Result economyShopGui(File plugin) {
        Result result = new Result();
        for (File file : files(new File(plugin, "shops"))) {
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
            String id = file.getName().substring(0, file.getName().length() - 4);
            ConfigurationSection pages = yaml.getConfigurationSection("pages");
            if (pages == null) {
                continue;
            }
            List<Good> goods = new ArrayList<>();
            for (String page : pages.getKeys(false)) {
                ConfigurationSection items = pages.getConfigurationSection(page + ".items");
                if (items == null) {
                    continue;
                }
                for (String key : items.getKeys(false)) {
                    ConfigurationSection item = items.getConfigurationSection(key);
                    if (item == null || item.getString("material") == null) {
                        continue;
                    }
                    BigDecimal buy = price(item, "buy");
                    BigDecimal sell = price(item, "sell");
                    if (buy.signum() == 0 && sell.signum() == 0) {
                        continue; // украшение / a decoration
                    }
                    String name = item.getString("material");
                    boolean plain = item.get("enchantments") == null && item.get("displayname") == null && item.get("name") == null && item.get("lore") == null
                            && item.get("potiontypes") == null && item.get("spawnertype") == null && item.get("action") == null;
                    // buy и sell там — цена одной штуки, какой бы ни была пачка / their buy and sell are per item whatever the stack
                    add(result, goods, id, page + "." + key, plain ? name : null, name, buy, sell, 1);
                }
            }
            File section = new File(plugin, "sections/" + file.getName());
            YamlConfiguration look = section.isFile() ? YamlConfiguration.loadConfiguration(section) : new YamlConfiguration();
            category(result, id, look.getString("title", look.getString("display-item.displayname", yaml.getString("title", id))), goods);
        }
        return result;
    }

    private static List<File> files(File folder) {
        File[] list = folder.listFiles((dir, name) -> name.toLowerCase(Locale.ROOT).endsWith(".yml"));
        if (list == null) {
            return List.of();
        }
        Arrays.sort(list);
        return List.of(list);
    }

    private static BigDecimal price(ConfigurationSection section, String key) {
        try {
            BigDecimal value = new BigDecimal(section.getString(key, "0").replace(",", "."));
            return value.signum() < 0 ? BigDecimal.ZERO : value;
        } catch (NumberFormatException exception) {
            return BigDecimal.ZERO; // цена-формула или по сезонам / a formula or a seasonal price
        }
    }

    private static void add(Result result, List<Good> goods, String category, String key, String material, String shown, BigDecimal buy, BigDecimal sell, int quantity) {
        Material found = material == null ? null : material(material);
        if (found == null || buy.signum() == 0 && sell.signum() == 0) {
            result.skipped.add(category + "." + key + " (" + shown + ")");
            return;
        }
        // округление не в пользу игрока, чтобы дробная цена не стала петлёй / rounded against the player: no loop from fractions
        BigDecimal one = buy.divide(BigDecimal.valueOf(quantity), 2, RoundingMode.UP);
        BigDecimal back = sell.divide(BigDecimal.valueOf(quantity), 2, RoundingMode.DOWN);
        if (one.signum() > 0 && back.compareTo(one) > 0) {
            result.loops.add(category + ": " + found.name() + " (" + one.toPlainString() + " → " + back.toPlainString() + ")");
        }
        goods.add(new Good(found.name(), one, back));
    }

    private static Material material(String name) {
        String key = name.trim().toUpperCase(Locale.ROOT).replace("MINECRAFT:", "");
        Material material = Material.getMaterial(key);
        if (material == null) {
            try {
                material = Material.getMaterial(key, true); // имена 1.12 / 1.12 names
            } catch (RuntimeException | LinkageError exception) {
                return null;
            }
        }
        return material == null || material.isLegacy() || material == Material.AIR ? null : material;
    }

    private static void category(Result result, String id, String title, List<Good> goods) {
        if (!goods.isEmpty()) {
            String clean = id.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "-");
            result.categories.add(new Category(clean.isBlank() ? "shop" + result.categories.size() : clean, title.replace("%page%", "").replace("\n", " ").trim(),
                    goods.get(0).material(), goods));
        }
    }

    // ------------------------------------------------------------------ menus

    private static final int PER_PAGE = 28;

    /** Меню раздела: 28 товаров на странице. / A section's menu: 28 goods a page. */
    static String menu(Category category, String index) {
        StringBuilder out = new StringBuilder("# IB Economy: перенесено командой /ibe import / imported with /ibe import\n"
                + "# Цены — за одну штуку. Формат — в shop-example.yml. / Prices are for one item. The format is in shop-example.yml.\n");
        out.append("title: ").append(quote(category.title() + " &8({page}/{pages})")).append("\npermission: \"\"\nrows: 6\nframe: GREEN_STAINED_GLASS_PANE\nitems:\n");
        int i = 0;
        for (Good good : category.goods()) {
            int slot = 10 + (i % PER_PAGE) / 7 * 9 + (i % PER_PAGE) % 7;
            out.append("  g").append(i + 1).append(":\n    page: ").append(i / PER_PAGE + 1).append("\n    slot: ").append(slot).append("\n    material: ").append(good.material())
                    .append("\n    shop: {buy: ").append(good.buy().stripTrailingZeros().toPlainString()).append(", sell: ").append(good.sell().stripTrailingZeros().toPlainString()).append("}\n");
            i++;
        }
        button(out, "prev", 45, "ARROW", "&e« {t:cmx-prev}", "[prev-page]");
        button(out, "close", 49, "BARRIER", "&c&l{t:cmx-close}", "[close]");
        button(out, "back", 50, "OAK_DOOR", "&e{t:cmx-back}", "[openmenu] " + index);
        button(out, "next", 53, "SPECTRAL_ARROW", "&e{t:cmx-next} »", "[next-page]");
        return out.toString();
    }

    private static void button(StringBuilder out, String id, int slot, String material, String name, String action) {
        out.append("  ").append(id).append(":\n    page: 0\n    slot: ").append(slot).append("\n    material: ").append(material).append("\n    name: ").append(quote(name))
                .append("\n    actions:\n      any: [\"[sound] UI_BUTTON_CLICK\", \"").append(action).append("\"]\n");
    }

    /** Меню со всеми разделами. / The menu with every section. */
    static String index(String prefix, List<Category> categories) {
        StringBuilder out = new StringBuilder("# IB Economy: перенесённые магазины — все разделы / the imported shops — every section\n"
                + "# command: shop — и меню откроется командой /shop / command: shop — and /shop opens this menu\n");
        out.append("title: \"{t:cmx-shop-title} &8({page}/{pages})\"\npermission: \"\"\nrows: 6\nframe: BLACK_STAINED_GLASS_PANE\nitems:\n");
        int i = 0;
        for (Category category : categories) {
            int slot = 10 + (i % PER_PAGE) / 7 * 9 + (i % PER_PAGE) % 7;
            out.append("  c").append(i + 1).append(":\n    page: ").append(i / PER_PAGE + 1).append("\n    slot: ").append(slot).append("\n    material: ").append(category.icon())
                    .append("\n    name: ").append(quote(category.title())).append("\n    actions:\n      any: [\"[sound] UI_BUTTON_CLICK\", \"[openmenu] ")
                    .append(prefix).append("-").append(category.id()).append("\"]\n");
            i++;
        }
        button(out, "prev", 45, "ARROW", "&e« {t:cmx-prev}", "[prev-page]");
        button(out, "close", 49, "BARRIER", "&c&l{t:cmx-close}", "[close]");
        button(out, "next", 53, "SPECTRAL_ARROW", "&e{t:cmx-next} »", "[next-page]");
        return out.toString();
    }

    private static String quote(String text) {
        return com.igrobar.ibeconomy.config.ConfigEdit.quote(text);
    }

    /** Имя файла → текст; prefix — shopgui или eshop. / File name → text. */
    public static Map<String, String> menus(String prefix, Result result) {
        Map<String, String> out = new LinkedHashMap<>();
        out.put(prefix + ".yml", index(prefix, result.categories));
        for (Category category : result.categories) {
            out.put(prefix + "-" + category.id() + ".yml", menu(category, prefix));
        }
        return out;
    }

    /** Записать меню; прежние файлы с теми же именами — рядом с пометкой .old. / Write the menus; same-named files are kept as .old. */
    public static void write(File menus, Map<String, String> files) throws IOException {
        Files.createDirectories(menus.toPath());
        for (Map.Entry<String, String> file : files.entrySet()) {
            File target = new File(menus, file.getKey());
            if (target.isFile()) {
                Files.move(target.toPath(), new File(menus, file.getKey() + ".old").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
            Files.writeString(target.toPath(), file.getValue(), StandardCharsets.UTF_8);
        }
    }
}

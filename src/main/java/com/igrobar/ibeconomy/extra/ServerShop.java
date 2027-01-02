package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.4: магазин сервера по категориям (shops/server-shops.yml): у каждой карты свой. Категория «auto» собирает предметы сама: цена
 * покупки — цена /sell × markup, продажа — как /sell, с тем же дневным пределом. Свои товары — с чарами, книги, зелья, спавнеры, инструменты.
 * 1.5.4: the server shop by category (shops/server-shops.yml), one per map. An "auto" category collects its items by itself: the buy price
 * is the /sell price × markup, selling works as /sell with the same daily limit. Own goods: enchanted gear, books, potions, spawners, tools.
 */
public final class ServerShop extends Feature {
    static final String FILE = "server-shops.yml";

    /** Категория или вкладка. / A category or a tab. */
    static final class Category {
        String id;
        int slot;
        Material icon;
        String name;
        List<String> lore = List.of();
        String currency = "";
        String action = "";
        String permission = "";
        boolean glow;
        boolean auto;
        boolean sell = true;
        double markup = 5;
        List<Material> materials = List.of();
        ConfigurationSection prices;
        /** 1.6.0: эта же вещь есть в магазине своим товаром — цена за штуку берётся оттуда. / The same item is an own good of the shop — its price per piece is used. */
        final Map<Material, BigDecimal> same = new HashMap<>();
        List<Goods.Good> goods = List.of();
        final Map<String, Category> tabs = new LinkedHashMap<>();
    }

    private static final class Shop {
        String id;
        List<String> maps;
        String title;
        int rows;
        Material frame;
        Material corner;
        final Map<String, Category> categories = new LinkedHashMap<>();
    }

    private final Map<String, Shop> shops = new LinkedHashMap<>();
    private final Map<Material, BigDecimal> minimum = new HashMap<>();

    public ServerShop(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "server-shop";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    // ------------------------------------------------------------------ load

    @Override
    protected void reloaded() {
        this.shops.clear();
        this.minimum.clear();
        this.samePrices();
        this.multiTools();
        this.specialTabs();
        this.powerCategory();
        this.vapes();
        ConfigurationSection shops = this.config.getConfigurationSection("shops");
        if (!this.enabled || shops == null) {
            return;
        }
        ConfigurationSection least = this.config.getConfigurationSection("min-buy");
        if (least != null) {
            for (String key : least.getKeys(false)) {
                Material material = Material.matchMaterial(key);
                if (material != null) {
                    this.minimum.put(material, Goods.money(least.getString(key)));
                }
            }
        }
        Map<Material, String> all = ShopCatalog.all();
        for (String id : shops.getKeys(false)) {
            ConfigurationSection section = shops.getConfigurationSection(id);
            if (section == null || !section.getBoolean("enabled", true)) {
                continue;
            }
            Shop shop = new Shop();
            shop.id = id;
            shop.maps = section.getStringList("maps");
            shop.title = section.getString("title", "&8{t:ss-title}");
            shop.rows = Math.max(3, Math.min(6, section.getInt("rows", 5)));
            shop.frame = Menu.material(section.getString("frame", ""), null);
            shop.corner = Menu.material(section.getString("corner", ""), shop.frame);
            String currency = section.getString("currency", "");
            double markup = section.getDouble("markup", 5);
            ConfigurationSection categories = section.getConfigurationSection("categories");
            if (categories != null) {
                for (String key : categories.getKeys(false)) {
                    Category category = this.category(key, categories.getConfigurationSection(key), currency, markup, all, id);
                    if (category != null) {
                        shop.categories.put(key, category);
                    }
                }
            }
            this.onePrice(shop.categories.values());
            this.shops.put(id.toLowerCase(Locale.ROOT), shop);
        }
    }

    private boolean checked;

    /** 1.6.0: три вещи стояли в «Снаряжении» Анархии чуть дороже, чем в «Ценных вещах», а яблоки были дороги в рубинах; строки, которые правил админ, не трогаются. / Three goods cost a little more in Anarchy's Gear than in Valuables; lines the admin has edited stay. */
    private void samePrices() {
        if (this.checked) {
            return;
        }
        this.checked = true;
        java.io.File file = this.plugin.file(FILE);
        try {
            String old = file.isFile() ? DataFile.read(file) : "";
            String fresh = old
                .replace("apples: {slot: 10, item: GOLDEN_APPLE, amount: 8, price: 3300}", "apples: {slot: 10, item: GOLDEN_APPLE, amount: 8, price: 3250}")
                .replace("tnt: {slot: 22, item: TNT, amount: 16, price: 1400}", "tnt: {slot: 22, item: TNT, amount: 16, price: 1375}")
                .replace("wind: {slot: 21, item: WIND_CHARGE, amount: 32, price: 1700}", "wind: {slot: 21, item: WIND_CHARGE, amount: 32, price: 1650}")
                .replace("apples: {item: GOLDEN_APPLE, amount: 16, price: 60, currency: rubies,", "apples: {item: GOLDEN_APPLE, amount: 16, price: 20, currency: rubies,")
                .replace("god-apple: {item: ENCHANTED_GOLDEN_APPLE, amount: 1, price: 90, currency: rubies,", "god-apple: {item: ENCHANTED_GOLDEN_APPLE, amount: 1, price: 20, currency: rubies,")
                .replace("god-apple: {slot: 11, item: ENCHANTED_GOLDEN_APPLE, amount: 1, price: 90, currency: rubies}", "god-apple: {slot: 11, item: ENCHANTED_GOLDEN_APPLE, amount: 1, price: 20, currency: rubies}");
            int anarchy = fresh.indexOf("\n  anarchy:");
            if (anarchy >= 0) { // «Для боя»: две цены на выбор, как в «Ценных вещах» / "For fights": two prices to choose from, as in Valuables
                fresh = fresh.substring(0, anarchy) + fresh.substring(anarchy)
                    .replace("apples: {slot: 10, item: GOLDEN_APPLE, amount: 8, price: 3250}", "apples: {slot: 10, item: GOLDEN_APPLE, amount: 8, price: 3250, price2: 10, currency2: rubies}")
                    .replace("god-apple: {slot: 11, item: ENCHANTED_GOLDEN_APPLE, amount: 1, price: 20, currency: rubies}", "god-apple: {slot: 11, item: ENCHANTED_GOLDEN_APPLE, amount: 1, price: 20, currency: rubies, price2: 10000, currency2: dollars}")
                    .replace("totem: {slot: 12, item: TOTEM_OF_UNDYING, amount: 1, price: 60, currency: rubies}", "totem: {slot: 12, item: TOTEM_OF_UNDYING, amount: 1, price: 60, currency: rubies, price2: 6500, currency2: dollars}")
                    .replace("pearls: {slot: 13, item: ENDER_PEARL, amount: 16, price: 2200}", "pearls: {slot: 13, item: ENDER_PEARL, amount: 16, price: 2200, price2: 20, currency2: rubies}")
                    .replace("crystals: {slot: 15, item: END_CRYSTAL, amount: 16, price: 5000}", "crystals: {slot: 15, item: END_CRYSTAL, amount: 16, price: 5000, price2: 45, currency2: rubies}")
                    .replace("wind: {slot: 21, item: WIND_CHARGE, amount: 32, price: 1650}", "wind: {slot: 21, item: WIND_CHARGE, amount: 32, price: 1650, price2: 15, currency2: rubies}")
                    .replace("tnt: {slot: 22, item: TNT, amount: 16, price: 1375}", "tnt: {slot: 22, item: TNT, amount: 16, price: 1375, price2: 12, currency2: rubies}")
                    .replace("obsidian: {slot: 23, item: OBSIDIAN, amount: 64, price: 2600}", "obsidian: {slot: 23, item: OBSIDIAN, amount: 64, price: 2600, price2: 24, currency2: rubies}")
                    .replace("exp: {slot: 25, item: EXPERIENCE_BOTTLE, amount: 64, price: 4000}", "exp: {slot: 25, item: EXPERIENCE_BOTTLE, amount: 64, price: 4000, price2: 36, currency2: rubies}");
            }
            if (!fresh.equals(old)) {
                DataFile.save(this.plugin, file, fresh);
                this.config = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(new java.io.StringReader(fresh));
                this.plugin.getLogger().info(FILE + ": golden apples, TNT and wind charges cost the same everywhere in the Anarchy shop now, apples cost 20 rubies, and the goods for fights have a price in dollars and in rubies.");
            }
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning(FILE + ": " + exception.getMessage());
        }
    }

    private static final String MULTI = "# 1.6.2: + multi-tools";

    /**
     * 1.6.2, один раз: мультиинструменты в магазине Анархии: в «Снаряжении» вместо трёх инструментов 3×3, в «Инструментах 3×3» — рядом с ними. Строки, которые правил админ, не трогаются.
     * 1.6.2, once: multi-tools in the Anarchy shop: in Gear instead of the three 3×3 tools, in 3×3 tools next to them. Lines the admin has edited stay.
     */
    private void multiTools() {
        java.io.File file = this.plugin.file(FILE);
        try {
            String old = file.isFile() ? DataFile.read(file) : "";
            int anarchy = old.indexOf("\n  anarchy:");
            if (old.contains(MULTI) || anarchy < 0) {
                return;
            }
            String end = old.contains("\r\n") ? "\r\n" : "\n";
            String shop = old.substring(anarchy);
            String gear = "              drill: {slot: 23, item: NETHERITE_PICKAXE, tool: drill, price: 760, currency: rubies, glow: true}" + end
                    + "              drill-silk: {slot: 24, item: NETHERITE_PICKAXE, tool: \"drill-silk\", price: 760, currency: rubies, glow: true}" + end
                    + "              excavator: {slot: 25, item: NETHERITE_SHOVEL, tool: excavator, price: 480, currency: rubies, glow: true}" + end;
            String last = "          excavator: {slot: 15, item: NETHERITE_SHOVEL, tool: excavator, price: 480, currency: rubies, glow: true}" + end;
            if (!shop.contains("tool: multi")) {
                shop = shop.replace(gear, good("              ", "multi", 23, 199, end) + good("              ", "multi-3x3", 24, 879, end));
                shop = shop.replace(end + last, end + last + good("          ", "multi", 21, 199, end) + good("          ", "multi-3x3", 23, 879, end));
            }
            String fresh = (old.substring(0, anarchy) + shop).stripTrailing() + end + MULTI + end;
            org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
            yaml.loadFromString(fresh);
            DataFile.save(this.plugin, file, fresh);
            this.config = yaml;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning(FILE + ": " + exception.getMessage());
        }
    }

    private static final String SPECIAL = "# 1.6.2: + runes, totems, special";
    /** Начало строки, старая цена, новая: вещи слабее новых не стоят дороже их. / The line's start, the old price, the new one: goods weaker than the new ones don't cost more. */
    private static final String[][] CHEAPER = {
            {"netherite-helmet: {slot: 12, item: NETHERITE_HELMET, color: red,", "390", "160"},
            {"netherite-chestplate: {slot: 21, item: NETHERITE_CHESTPLATE, color: red,", "440", "180"},
            {"netherite-leggings: {slot: 30, item: NETHERITE_LEGGINGS, color: red,", "420", "170"},
            {"netherite-boots: {slot: 39, item: NETHERITE_BOOTS, color: red,", "390", "160"},
            {"elytra-plain: {slot: 23, item: ELYTRA, color: yellow,", "300", "150"},
            {"elytra-strong: {slot: 24, item: ELYTRA, color: red,", "330", "180"},
            {"elytra-best: {slot: 25, item: ELYTRA, color: red,", "380", "210"},
            {"netherite-sword: {slot: 12, item: NETHERITE_SWORD, color: red,", "420", "290"},
            {"netherite-axe: {slot: 21, item: NETHERITE_AXE, color: red,", "390", "120"},
            {"netherite-spear: {slot: 30, item: NETHERITE_SPEAR, color: red,", "420", "300"},
            {"bow-best: {slot: 16, item: BOW, color: red,", "110", "65"},
            {"crossbow-best: {slot: 24, item: CROSSBOW, color: red,", "120", "70"},
            {"trident: {slot: 25, item: TRIDENT, color: red,", "360", "150"},
            {"netherite-pickaxe: {slot: 12, item: NETHERITE_PICKAXE, color: red,", "460", "95"},
            {"netherite-pickaxe-silk: {slot: 21, item: NETHERITE_PICKAXE, color: red,", "430", "95"},
            {"netherite-shovel: {slot: 30, item: NETHERITE_SHOVEL, color: red,", "270", "70"},
            {"netherite-hoe: {slot: 39, item: NETHERITE_HOE, color: red,", "250", "60"},
            {"tool: drill,", "760", "320"},
            {"tool: \"drill-silk\",", "760", "320"},
            {"tool: excavator,", "480", "260"},
            {"tool: multi,", "690", "199"},
            {"tool: multi-3x3,", "1490", "879"}};

    /**
     * 1.6.2, один раз: в «Снаряжении» Анархии — «Руны и тотемы» и «Особое» после оружия, щиты в «Броне»; фейерверки и броня волка — в «Для боя». Строки и цены, которые правил админ, не трогаются.
     * 1.6.2, once: in Anarchy's Gear — Runes and totems and Special after the weapons, shields in Armour; fireworks and wolf armour go to For fights. Lines and prices edited by the admin stay.
     */
    private void specialTabs() {
        java.io.File file = this.plugin.file(FILE);
        try (java.io.InputStream in = this.plugin.getResource(FILE)) {
            String old = file.isFile() ? DataFile.read(file).replace("\r\n", "\n") : "";
            int anarchy = old.indexOf("\n  anarchy:");
            if (in == null || anarchy < 0 || old.contains(SPECIAL)) {
                return;
            }
            String sample = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8).replace("\r\n", "\n");
            sample = sample.substring(sample.indexOf("\n  anarchy:"));
            String shop = old.substring(anarchy);
            for (String[] one : CHEAPER) {
                shop = shop.replace(one[0] + " price: " + one[1] + ", currency: rubies", one[0] + " price: " + one[2] + ", currency: rubies");
            }
            shop = shop.replace("item: TOTEM_OF_UNDYING, amount: 1, price: 60, currency: rubies, price2: 6500, currency2: dollars", "item: TOTEM_OF_UNDYING, amount: 1, price: 40, currency: rubies, price2: 4300, currency2: dollars");
            String tools = "\n          tools:\n            slot: 49\n";
            String battle = "\n          battle:\n            slot: 50\n";
            String potions = "\n          potions:\n            slot: 51\n";
            if (shop.contains(tools) && shop.contains(battle) && shop.contains(potions) && !shop.contains("\n          runes:") && !shop.contains("\n          special:")) {
                String fresh = sample.substring(sample.indexOf("\n          runes:"), sample.indexOf("\n          tools:"));
                shop = shop.replace(tools, fresh + tools.replace("49", "51")).replace(battle, battle.replace("50", "52")).replace(potions, potions.replace("51", "53"));
                String space = "\n              ";
                String rockets = space + "rockets: {slot: 33, item: FIREWORK_ROCKET, amount: 64, price: 2200}";
                String wolf = space + "wolf: {slot: 34, item: WOLF_ARMOR, color: green, price: 400, lore: [\"{t:ss-wolf}\"]}";
                String exp = space + "exp: {slot: 25, item: EXPERIENCE_BOTTLE, amount: 64, price: 4000, price2: 36, currency2: rubies}";
                String turtle = space + "turtle: {slot: 16, item: TURTLE_HELMET,";
                if (shop.contains(rockets) && shop.contains(wolf) && shop.contains(exp) && shop.contains(turtle)) {
                    shop = shop.replace(rockets, "").replace(wolf, "").replace(exp, exp + rockets.replace("33", "28") + wolf.replace("34", "29"));
                    String shields = sample.substring(sample.indexOf(space + "shield-solid:"), sample.indexOf("\n", sample.indexOf(space + "shield-hunter:") + 2));
                    shop = shop.replace(turtle, shields + turtle);
                }
            }
            String fresh = (old.substring(0, anarchy) + shop).stripTrailing() + "\n" + SPECIAL + "\n";
            org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
            yaml.loadFromString(fresh);
            DataFile.save(this.plugin, file, fresh);
            this.config = yaml;
            this.plugin.getLogger().info(FILE + ": the Anarchy shop has runes, totems, special goods and new shields now; weaker goods cost less.");
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning(FILE + ": " + exception.getMessage());
        }
    }

    private static final String POWER = "# 1.6.2: + power-blocks";

    /** 1.6.2, один раз: категория «Прокачанные блоки» в магазине Анархии, между стикерами и китами; место занято — на первое свободное. Удалили — не вернётся. / Once: the category "Upgraded blocks" in the Anarchy shop. Deleted — it doesn't come back. */
    private void powerCategory() {
        java.io.File file = this.plugin.file(FILE);
        try (java.io.InputStream in = this.plugin.getResource(FILE)) {
            String old = file.isFile() ? DataFile.read(file).replace("\r\n", "\n") : "";
            ConfigurationSection mine = this.config.getConfigurationSection("shops.anarchy.categories");
            if (in == null || old.isEmpty() || old.contains(POWER) || mine == null) {
                return;
            }
            String text = old;
            int anarchy = old.indexOf("\n  anarchy:");
            int list = anarchy < 0 ? -1 : old.indexOf("\n    categories:\n", anarchy);
            if (list >= 0 && !mine.contains("power-blocks")) {
                String sample = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8).replace("\r\n", "\n");
                int from = sample.indexOf("\n      power-blocks:\n");
                String fresh = sample.substring(from, sample.indexOf("\n      kits:\n", from));
                java.util.Set<Integer> taken = new java.util.HashSet<>();
                mine.getKeys(false).forEach(key -> taken.add(mine.getInt(key + ".slot", -1)));
                int slot = 31;
                for (int next = 10; taken.contains(slot) && next < this.config.getInt("shops.anarchy.rows", 6) * 9 - 9; next++) {
                    slot = next % 9 == 0 || next % 9 == 8 ? slot : next;
                }
                int kits = old.indexOf("\n      kits:\n", list);
                int at = kits >= 0 ? kits : list + "\n    categories:".length();
                text = old.substring(0, at) + fresh.replace("\n        slot: 31\n", "\n        slot: " + slot + "\n") + old.substring(at);
            }
            if (anarchy >= 0) { // обычная наковальня не дороже нерушимой / an ordinary anvil doesn't cost more than the everlasting one
                text = text.substring(0, anarchy) + text.substring(anarchy).replace("anvil: {item: ANVIL, amount: 1, price: 18, currency: rubies, price2: 2000, currency2: dollars}",
                        "anvil: {item: ANVIL, amount: 1, price: 6, currency: rubies, price2: 650, currency2: dollars}");
            }
            text = text.stripTrailing() + "\n" + POWER + "\n";
            org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
            yaml.loadFromString(text);
            DataFile.save(this.plugin, file, text);
            this.config = yaml;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning(FILE + ": " + exception.getMessage());
        }
    }

    private static String good(String space, String tool, int slot, int price, String end) {
        return space + tool + ": {slot: " + slot + ", item: NETHERITE_PICKAXE, tool: " + tool + ", price: " + price + ", currency: rubies, glow: true}" + end;
    }

    private static final String VAPES = "# 1.6.0: + vapes category";
    private static final List<String> FLAVOURS = List.of("mint", "mango", "berry", "ice", "cherry");

    /**
     * 1.6.0, один раз: категория «Вейпы» в магазине Выживания. Видна, только когда вейпы включены (shops/drinks.yml). Удалили — не вернётся.
     * 1.6.0, once: the category "Vapes" in the Survival shop. Seen only when vapes are on (shops/drinks.yml). Deleted — it doesn't come back.
     */
    private void vapes() {
        java.io.File file = this.plugin.file(FILE);
        try {
            String text = file.isFile() ? DataFile.read(file) : "";
            ConfigurationSection shops = this.config.getConfigurationSection("shops");
            if (shops == null || text.contains(VAPES)) {
                return;
            }
            boolean test = text.contains("# 1.6.0: + vapes"); // пробная сборка: вейпы лежали в «Особых зельях» / a test build: vapes were in Special potions
            text = text.replace("# 1.6.0: + vapes", "").stripTrailing();
            for (String id : shops.getKeys(false)) {
                ConfigurationSection potions = shops.getConfigurationSection(id + ".categories.potions.items");
                for (String key : potions == null ? List.<String>of() : new ArrayList<>(potions.getKeys(false))) {
                    if (test && key.startsWith("vape-") && text != null) {
                        text = YamlCards.set(text, null, List.of("shops", id, "categories", "potions", "items", key));
                    }
                }
            }
            ConfigurationSection categories = shops.getConfigurationSection("survival.categories");
            ConfigurationSection fresh = this.sample(FILE).getConfigurationSection("shops.survival.categories.vapes");
            if (categories != null && fresh != null && !categories.contains("vapes")) {
                java.util.Set<Integer> taken = new java.util.HashSet<>();
                categories.getKeys(false).forEach(key -> taken.add(categories.getInt(key + ".slot", -1)));
                int slot = fresh.getInt("slot");
                for (int next = 10; taken.contains(slot) && next < shops.getInt("survival.rows", 5) * 9 - 9; next++) {
                    slot = next % 9 == 0 || next % 9 == 8 ? slot : next;
                }
                for (String key : List.of("slot", "icon", "name", "lore")) {
                    text = text == null ? null : YamlCards.set(text, key.equals("slot") ? (Object) slot : fresh.get(key), List.of("shops", "survival", "categories", "vapes", key));
                }
                for (String kind : FLAVOURS) {
                    for (String key : List.of("item", "vape", "price")) {
                        text = text == null ? null : YamlCards.set(text, fresh.get("items.vape-" + kind + "." + key), List.of("shops", "survival", "categories", "vapes", "items", "vape-" + kind, key));
                    }
                }
            }
            if (text == null) {
                return;
            }
            text = text.stripTrailing() + "\n" + VAPES + "\n";
            org.bukkit.configuration.file.YamlConfiguration yaml = new org.bukkit.configuration.file.YamlConfiguration();
            yaml.loadFromString(text);
            this.flavours(test);
            DataFile.save(this.plugin, file, text);
            this.config = yaml;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning(FILE + ": " + exception.getMessage());
        }
    }

    private org.bukkit.configuration.file.YamlConfiguration sample(String name) throws java.io.IOException {
        try (java.io.InputStream in = this.plugin.getResource(name)) {
            return in == null ? new org.bukkit.configuration.file.YamlConfiguration() : org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(new java.io.InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8));
        }
    }

    /** Новые виды — в drinks.yml; кто вейпами не пользовался, у того их нет и в /drinks. / The new kinds go to drinks.yml; whoever didn't use vapes doesn't get them in /drinks. */
    private void flavours(boolean test) throws java.io.IOException, org.bukkit.configuration.InvalidConfigurationException {
        this.plugin.saveFile("drinks.yml");
        java.io.File file = this.plugin.file("drinks.yml");
        String text = DataFile.read(file);
        ConfigurationSection vapes = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(file).getConfigurationSection("sections.vapes");
        ConfigurationSection fresh = this.sample("drinks.yml").getConfigurationSection("sections.vapes");
        if (vapes == null || fresh == null) {
            return;
        }
        String next = text;
        if (!vapes.isSet("in-drinks") && (test || !vapes.getBoolean("enabled", false))) {
            next = YamlCards.set(next, false, List.of("sections", "vapes", "in-drinks"));
        }
        if (test && !vapes.getBoolean("enabled", false)) {
            next = next == null ? null : YamlCards.set(next, true, List.of("sections", "vapes", "enabled"));
        }
        for (String kind : FLAVOURS) {
            ConfigurationSection one = fresh.getConfigurationSection("items." + kind);
            for (String key : one == null ? List.<String>of() : new ArrayList<>(one.getKeys(false))) {
                if (vapes.isConfigurationSection("items." + kind) ? key.equals("puffs") && !vapes.isSet("items." + kind + ".puffs") : true) {
                    next = next == null ? null : YamlCards.set(next, one.get(key), List.of("sections", "vapes", "items", kind, key));
                }
            }
        }
        if (next != null && !next.equals(text)) {
            new org.bukkit.configuration.file.YamlConfiguration().loadFromString(next);
            com.igrobar.ibeconomy.config.ConfigUpgrade.write(file.toPath(), next); // сразу: напитки читают файл следом / at once: the drinks read the file next
        }
    }

    /** 1.6.0: одна вещь — одна цена во всём магазине: и в «Еде», и в «Снаряжении». / One item — one price in the whole shop: in Food as well as in Gear. */
    private void onePrice(java.util.Collection<Category> categories) {
        List<Category> all = new ArrayList<>(categories);
        categories.forEach(category -> all.addAll(category.tabs.values()));
        java.util.Set<Material> sold = new java.util.HashSet<>();
        all.forEach(category -> category.goods.stream().filter(good -> good.item() != null && !good.item().hasItemMeta()).forEach(good -> sold.add(good.item().getType())));
        for (Category category : all) {
            for (Material material : category.auto ? category.materials : List.<Material>of()) {
                BigDecimal price = null;
                for (Category other : sold.contains(material) ? all : List.<Category>of()) {
                    price = this.least(price, other, material, this.money(category.currency));
                }
                if (price != null) {
                    category.same.put(material, price);
                }
            }
        }
    }

    private Category category(String id, ConfigurationSection section, String currency, double markup, Map<Material, String> all, String shop) {
        if (section == null || !section.getBoolean("enabled", true)) {
            return null;
        }
        Category category = new Category();
        category.id = id;
        category.slot = section.getInt("slot", -1);
        category.icon = Menu.material(section.getString("icon"), Material.CHEST);
        category.name = section.getString("name", id);
        category.lore = section.getStringList("lore");
        category.currency = section.getString("currency", currency);
        category.action = section.getString("action", "");
        category.permission = section.getString("permission", "");
        category.glow = section.getBoolean("glow", false);
        category.sell = section.getBoolean("sell", true);
        category.markup = Math.max(1, section.getDouble("markup", markup));
        category.prices = section.getConfigurationSection("prices");
        String auto = section.getString("auto", "");
        List<String> only = section.getStringList("only");
        if (!auto.isBlank() || !only.isEmpty()) {
            category.auto = true;
            List<Material> materials = new ArrayList<>();
            for (String name : only) {
                add(materials, name);
            }
            for (String group : auto.split("[, ]+")) {
                if (!group.isBlank() && !ShopCatalog.GROUPS.contains(group)) {
                    this.plugin.getLogger().warning(FILE + ": " + shop + "." + id + ": auto: " + group + "? (" + String.join(", ", ShopCatalog.GROUPS) + ")");
                }
                materials.addAll(ShopCatalog.of(all, group));
            }
            for (String name : section.getStringList("add")) {
                add(materials, name);
            }
            for (String name : section.getStringList("remove")) {
                materials.remove(Material.matchMaterial(name));
            }
            category.materials = materials;
        }
        ConfigurationSection items = section.getConfigurationSection("items");
        if (items != null) {
            List<Goods.Good> goods = new ArrayList<>();
            for (String key : items.getKeys(false)) {
                ConfigurationSection good = items.getConfigurationSection(key);
                Goods.Good read = good == null ? null : Goods.read(this.plugin, key, good, category.currency);
                if (read != null) {
                    goods.add(read);
                }
            }
            category.goods = goods;
        }
        ConfigurationSection tabs = section.getConfigurationSection("tabs");
        if (tabs != null) {
            for (String key : tabs.getKeys(false)) {
                Category tab = this.category(key, tabs.getConfigurationSection(key), category.currency, category.markup, all, shop + "." + id);
                if (tab != null) {
                    category.tabs.put(key, tab);
                }
            }
        }
        return category;
    }

    /** 1.6.0: категория прямо из файла, для редактора: ещё не перечитана плагином. / A category right from the file, for the editor: not reloaded by the plugin yet. */
    Category draft(ConfigurationSection shop, String shopId, List<String> keys) {
        ConfigurationSection at = shop;
        String currency = shop.getString("currency", "");
        double markup = shop.getDouble("markup", 5);
        for (int i = 0; i < keys.size(); i++) {
            at = at == null ? null : at.getConfigurationSection((i == 0 ? "categories." : "tabs.") + keys.get(i));
            if (at != null && i < keys.size() - 1) {
                currency = at.getString("currency", currency);
                markup = at.getDouble("markup", markup);
            }
        }
        if (at == null) {
            return null;
        }
        ConfigurationSection open = at;
        if (!at.getBoolean("enabled", true)) {
            open = new org.bukkit.configuration.file.YamlConfiguration().createSection("one", YamlCards.deep(at));
            open.set("enabled", true);
        }
        Map<Material, String> catalog = ShopCatalog.all();
        Category result = this.category(keys.get(keys.size() - 1), open, currency, markup, catalog, shopId);
        ConfigurationSection others = shop.getConfigurationSection("categories");
        if (result != null && result.auto && others != null) {
            List<Category> all = new ArrayList<>(List.of(result));
            for (String key : others.getKeys(false)) {
                Category one = this.category(key, others.getConfigurationSection(key), shop.getString("currency", ""), shop.getDouble("markup", 5), catalog, shopId);
                if (one != null) {
                    all.add(one);
                }
            }
            this.onePrice(all);
        }
        return result;
    }

    /**
     * 1.6.0: за сколько эту вещь продаёт магазин карты по своей цене (items или prices), за штуку; null — такой нет. Дешевле биржа не продаёт.
     * 1.6.0: what the map's shop sells this item for at its own price (items or prices), per piece; null — none. The market never sells cheaper.
     */
    BigDecimal offer(Material material, String group, Currency currency) {
        if (!this.enabled || this.onMap(this.list("disabled-maps"), group)) {
            return null;
        }
        List<Shop> here = this.shops.values().stream().filter(shop -> this.onMap(shop.maps, group)).toList();
        BigDecimal least = null;
        for (Shop shop : here.isEmpty() ? this.shops.values().stream().filter(shop -> shop.maps.isEmpty()).limit(1).toList() : here) {
            for (Category category : shop.categories.values()) {
                least = this.least(least, category, material, currency);
                for (Category tab : category.tabs.values()) {
                    least = this.least(least, tab, material, currency);
                }
            }
        }
        return least;
    }

    /** 1.6.0: самая низкая цена этой вещи в магазине карты, и там, где она считается сама; null — не продаётся. / The lowest price of the item in the map's shop, automatic prices too; null — not for sale. */
    BigDecimal cheapest(Player player, Material material, String group, Currency currency) {
        BigDecimal least = this.offer(material, group, currency);
        if (!this.enabled || this.onMap(this.list("disabled-maps"), group)) {
            return null;
        }
        for (Shop shop : this.shops.values()) {
            if (!this.onMap(shop.maps, group)) {
                continue;
            }
            for (Category category : shop.categories.values()) {
                List<Category> all = new ArrayList<>(List.of(category));
                all.addAll(category.tabs.values());
                for (Category one : all) {
                    if (one.auto && one.permission.isBlank() && one.materials.contains(material) && this.currencyOf(one, material).id().equals(currency.id())) {
                        BigDecimal price = this.buyPrice(player, one, material, group);
                        least = price != null && (least == null || price.compareTo(least) < 0) ? price : least;
                    }
                }
            }
        }
        return least;
    }

    private BigDecimal least(BigDecimal least, Category category, Material material, Currency currency) {
        if (!category.permission.isBlank()) {
            return least;
        }
        List<BigDecimal> all = new ArrayList<>();
        for (Goods.Good good : category.goods) {
            if (good.item() == null || good.item().getType() != material || good.item().hasItemMeta() || !good.permission().isBlank()) {
                continue;
            }
            BigDecimal count = BigDecimal.valueOf(good.item().getAmount());
            if (this.money(good.currency()).id().equals(currency.id())) {
                all.add(good.price().divide(count, 4, java.math.RoundingMode.UP));
            }
            if (good.price2().signum() > 0 && this.money(good.currency2()).id().equals(currency.id())) {
                all.add(good.price2().divide(count, 4, java.math.RoundingMode.UP));
            }
        }
        if (category.auto && category.materials.contains(material) && category.prices != null && category.prices.isSet(material.name()) && this.currencyOf(category, material).id().equals(currency.id())) {
            ConfigurationSection own = category.prices.getConfigurationSection(material.name());
            all.add(Goods.money(own != null ? own.getString("buy") : category.prices.getString(material.name())));
        }
        for (BigDecimal one : all) {
            if (one.signum() > 0 && (least == null || one.compareTo(least) < 0)) {
                least = one;
            }
        }
        return least;
    }

    /** 1.6.0: дороже, чем эту вещь примет биржа: купить здесь и сдать туда с прибылью нельзя. / Above what the market pays: no buying here to sell there at a profit. */
    private BigDecimal aboveMarket(Material material, String group, Currency currency, BigDecimal price) {
        BigDecimal top = this.plugin.extras().market().top(material, group, currency);
        return top == null ? price : price.max(top);
    }

    private static void add(List<Material> materials, String name) {
        Material material = Material.matchMaterial(name);
        if (material != null && material.isItem() && !materials.contains(material)) {
            materials.add(material);
        }
    }

    // ------------------------------------------------------------------ prices

    Currency money(String id) {
        Currency currency = id == null || id.isBlank() ? null : this.plugin.service().currencyManager().get(id);
        return currency == null ? this.plugin.service().currencyManager().primary() : currency;
    }

    /** Цена покупки 1 штуки в auto-категории; null — не продаётся. / The buy price of 1 item in an auto category; null — not for sale. */
    BigDecimal buyPrice(Player player, Category category, Material material, String group) {
        ConfigurationSection own = category.prices == null ? null : category.prices.getConfigurationSection(material.name());
        String fixed = own != null ? own.getString("buy") : category.prices == null ? null : category.prices.getString(material.name());
        Currency currency = this.money(own == null ? category.currency : own.getString("currency", category.currency));
        BigDecimal price = this.plugin.extras().sell().price(material, group);
        BigDecimal buy;
        if (fixed != null) {
            buy = Goods.money(fixed);
            if (buy.signum() <= 0) {
                return null; // 0 — этот предмет здесь не продаётся / 0 — not for sale here
            }
        } else if (category.same.containsKey(material)) {
            buy = category.same.get(material);
        } else if (price == null || price.signum() <= 0) {
            return null;
        } else {
            buy = price.multiply(BigDecimal.valueOf(category.markup));
        }
        BigDecimal least = this.minimum.get(material);
        if (least != null) {
            buy = buy.max(least);
        }
        // не дешевле, чем за него дадут прямо сейчас (торговцы ×1.3, бустеры, ивенты) / never cheaper than what it brings right now
        if (price != null && currency.id().equals(this.plugin.extras().sell().currency().id())) {
            buy = buy.max(price.multiply(BigDecimal.valueOf(this.plugin.extras().sell().bonus(player.getUniqueId(), group)
                    * (1 + this.plugin.extras().cases().sellBonus(player) / 100.0) * this.config.getDouble("guard", 1.4))));
        }
        BigDecimal scaled = currency.scale(this.aboveMarket(material, group, currency, buy));
        return scaled.signum() > 0 ? scaled : smallest(currency);
    }

    /** Самая мелкая монета валюты. / The smallest coin of a currency. */
    private static BigDecimal smallest(Currency currency) {
        BigDecimal unit = BigDecimal.ONE.movePointLeft(currency.scale(BigDecimal.ONE).scale());
        BigDecimal scaled = currency.scale(unit);
        return scaled.signum() > 0 ? scaled : BigDecimal.ONE;
    }

    Currency currencyOf(Category category, Material material) {
        ConfigurationSection own = category.prices == null ? null : category.prices.getConfigurationSection(material.name());
        return this.money(own == null ? category.currency : own.getString("currency", category.currency));
    }

    /** Сколько дадут за 1 штуку сейчас; null — не скупается. / What 1 item brings now; null — not bought. */
    BigDecimal sellPrice(Player player, Category category, Material material, String group) {
        SellShop sell = this.plugin.extras().sell();
        BigDecimal price = category.sell ? sell.price(material, group) : null;
        if (price == null || price.signum() <= 0) {
            return null;
        }
        return price.multiply(BigDecimal.valueOf(sell.multiplier(material, group, 0) * sell.bonus(player.getUniqueId(), group)));
    }

    // ------------------------------------------------------------------ menus

    /** 1.5.7: откроется ли магазин по категориям на карте; id — его имя, пусто — любой. / Whether the category shop opens on a map; id — its name, empty — any. */
    boolean shopOn(Player player, String id, String group) {
        Shop named = this.shops.get(id.toLowerCase(Locale.ROOT));
        return !this.onMap(this.list("disabled-maps"), group) && (this.plugin.extras().customMenus().preview()
                || (named == null ? new ArrayList<>(this.shops.values()) : List.of(named)).stream()
                .anyMatch(shop -> shop.maps.isEmpty() || this.onMap(shop.maps, group) || this.here(player, shop.maps)));
    }

    private Shop shopFor(Player player, String wanted) {
        if (wanted != null && !wanted.isBlank()) {
            Shop named = this.shops.get(wanted.toLowerCase(Locale.ROOT));
            if (named != null) {
                return named;
            }
        }
        Shop everywhere = null;
        for (Shop shop : this.shops.values()) {
            if (shop.maps.isEmpty()) {
                everywhere = everywhere == null ? shop : everywhere;
            } else if (this.here(player, shop.maps)) {
                return shop;
            }
        }
        if (everywhere == null && this.plugin.extras().customMenus().preview()) {
            // 1.5.5: один мир на сервере: магазин карты, чьё меню смотрели, иначе первый / one world: the shop of the map viewed last, else the first
            for (Shop shop : this.shops.values()) {
                if (everywhere == null || this.plugin.extras().customMenus().viewed(player, shop.maps)) {
                    everywhere = shop;
                }
            }
        }
        return everywhere;
    }

    /** store, store:<категория>, store:<магазин>, store:<магазин>:<категория>. / store, store:<category>, store:<shop>, store:<shop>:<category>. */
    public void open(Player player, String target) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        String[] parts = target == null || target.isBlank() ? new String[0] : target.trim().split("[: ]+");
        String group = this.group(player.getUniqueId());
        boolean named = parts.length > 0 && this.shops.containsKey(parts[0].toLowerCase(Locale.ROOT));
        Shop shop = this.shopFor(player, named ? parts[0] : null);
        // магазин другой карты смотреть нельзя: деньги у карт разные / another map's shop can't be used: maps have separate money
        if (shop == null || this.onMap(this.list("disabled-maps"), group) || !this.hereOrPreview(player, shop.maps, "shops/" + FILE)) {
            List<String> maps = new ArrayList<>();
            this.shops.values().stream().filter(one -> shop == null || one == shop).forEach(one -> maps.addAll(one.maps));
            if (maps.isEmpty()) {
                this.send(player, "feature-not-here");
            } else {
                this.onlyHere(player, maps, "shops/" + FILE);
            }
            return;
        }
        String wanted = parts.length > (named ? 1 : 0) ? parts[named ? 1 : 0] : null;
        Category category = wanted == null ? null : shop.categories.get(wanted.toLowerCase(Locale.ROOT));
        if (category != null) {
            if (this.plugin.extras().mainMenu().hasBack(player)) {
                this.direct.add(player.getUniqueId());
            } else {
                this.direct.remove(player.getUniqueId());
            }
            this.enter(player, shop, category);
        } else {
            this.root(player, shop);
        }
    }

    private boolean empty(Category category) {
        return category.action.isBlank() && category.materials.isEmpty() && category.goods.isEmpty() && category.tabs.values().stream().allMatch(this::empty);
    }

    /** Категорию открыли прямо из меню карты (store:gear) — «Назад» ведёт в него. / Opened right from the map's menu — Back leads there. */
    private final java.util.Set<java.util.UUID> direct = java.util.concurrent.ConcurrentHashMap.newKeySet();

    private void up(Player player, Shop shop) {
        if (this.direct.remove(player.getUniqueId()) && this.plugin.extras().mainMenu().hasBack(player)) {
            MainMenu.goHome(this.plugin, player);
        } else {
            this.root(player, shop);
        }
    }

    private void root(Player player, Shop shop) {
        this.direct.remove(player.getUniqueId());
        this.plugin.extras().mainMenu().arrived(player, "store:" + shop.id);
        Menu menu = new Menu(shop.rows, Look.text(this.plugin, player, shop.title));
        if (shop.frame != null) {
            for (int slot = 0; slot < menu.size(); slot++) {
                int row = slot / 9;
                int column = slot % 9;
                if (row == 0 || row == shop.rows - 1 || column == 0 || column == 8) {
                    boolean corner = (row == 0 || row == shop.rows - 1) && (column < 2 || column > 6) || (column == 0 || column == 8) && (row == 1 || row == shop.rows - 2);
                    menu.set(slot, CustomMenus.blank(corner ? shop.corner : shop.frame), null);
                }
            }
            menu.framed();
        }
        for (Category category : shop.categories.values()) {
            if (category.slot < 0 || this.empty(category) || !category.permission.isBlank() && !player.hasPermission(category.permission)
                    || !category.action.isBlank() && !MainMenu.available(this.plugin, category.action)) {
                continue;
            }
            Look look = new Look(this.plugin, player).gap();
            for (String line : category.lore) {
                look.raw(Look.text(this.plugin, player, line));
            }
            if (category.auto) {
                look.text("ss-count", "%count%", String.valueOf(this.goodsOf(player, category).size()));
            }
            ItemStack icon = look.click("look-open").on(category.icon, Look.text(this.plugin, player, category.name));
            if (category.glow) {
                Menu.glow(icon);
            }
            menu.set(category.slot, icon, click -> this.enter(click.player(), shop, category));
        }
        menu.open(player);
    }

    private void enter(Player player, Shop shop, Category category) {
        if (!category.permission.isBlank() && !player.hasPermission(category.permission)) {
            this.send(player, "no-permission");
        } else if (!category.action.isBlank()) {
            this.plugin.extras().mainMenu().cameFrom(player, "store:" + shop.id); // «Назад» — в магазин / Back — to the shop
            Actions.run(this.plugin, player, category.action);
        } else if (!category.tabs.isEmpty()) {
            this.tabs(player, shop, category, category.tabs.values().iterator().next());
        } else {
            this.page(player, shop, category, 0);
        }
    }

    private String title(Player player, Shop shop, Category category, int page, int pages) {
        return Menu.fit(Look.text(this.plugin, player, "&8{t:ss-title}") + " » " + Text.strip(Look.text(this.plugin, player, category.name))
                + (pages > 1 ? " (" + (page + 1) + "/" + pages + ")" : ""));
    }

    /** Что показать: предметы auto, у которых есть цена, потом свои товары. / What to show: auto items with a price, then own goods. */
    private List<Object> goodsOf(Player player, Category category) {
        String group = this.group(player.getUniqueId());
        List<Object> result = new ArrayList<>();
        for (Material material : category.materials) {
            if (this.buyPrice(player, category, material, group) != null || this.sellPrice(player, category, material, group) != null) {
                result.add(material);
            }
        }
        for (Goods.Good good : category.goods) {
            if (good.permission().isBlank() || player.hasPermission(good.permission())) {
                result.add(good);
            }
        }
        return result;
    }

    private static ItemStack arrow(Material material, String name) {
        return Menu.item(material, name, List.of());
    }

    private void page(Player player, Shop shop, Category category, int wanted) {
        List<Object> goods = this.goodsOf(player, category);
        boolean placed = !category.auto && category.goods.stream().anyMatch(good -> good.slot() >= 0);
        int size = 45;
        int pages = placed ? 1 : Math.max(1, (goods.size() + size - 1) / size);
        int page = Math.max(0, Math.min(pages - 1, wanted));
        // короткий список — окно пониже, товары не прижаты к верху / a short list — a lower window
        int last = category.goods.stream().mapToInt(Goods.Good::slot).max().orElse(0);
        int rows = placed ? Math.max(3, Math.min(6, last / 9 + 3)) : goods.size() > 36 ? 6 : Math.max(3, (goods.size() + 8) / 9 + 1);
        Menu menu = new Menu(rows, this.title(player, shop, category, page, pages));
        Runnable[] refresh = new Runnable[1];
        refresh[0] = () -> {
            int next = 0;
            for (int i = page * size; i < goods.size() && next < size; i++) {
                Object good = goods.get(i);
                int slot = placed ? ((Goods.Good) good).slot() : next;
                next++;
                this.put(player, menu, category, good, slot, refresh);
            }
        };
        refresh[0].run();
        int bottom = (rows - 1) * 9;
        menu.set(bottom, arrow(Material.ARROW, this.plugin.lang().get(player, "menu-back")), click -> this.up(click.player(), shop));
        if (page > 0) {
            menu.set(bottom + 3, arrow(Material.SPECTRAL_ARROW, this.plugin.lang().get(player, "ss-prev")), click -> this.page(click.player(), shop, category, page - 1));
        }
        if (pages > 1) {
            menu.set(bottom + 4, Menu.item(Material.PAPER, this.plugin.lang().get(player, "ss-page", "%page%", String.valueOf(page + 1), "%pages%", String.valueOf(pages)), List.of()), null);
        }
        if (page < pages - 1) {
            menu.set(bottom + 5, arrow(Material.SPECTRAL_ARROW, this.plugin.lang().get(player, "ss-next")), click -> this.page(click.player(), shop, category, page + 1));
        }
        menu.open(player);
    }

    /** Снаряжение: окно с вкладками внизу. / Gear: a window with tabs at the bottom. */
    private void tabs(Player player, Shop shop, Category category, Category tab) {
        Menu menu = new Menu(6, this.title(player, shop, tab, 0, 1));
        Runnable[] refresh = new Runnable[1];
        refresh[0] = () -> {
            int next = 0;
            for (Object good : this.goodsOf(player, tab)) {
                int slot = good instanceof Goods.Good own && own.slot() >= 0 ? own.slot() : next++;
                if (slot < 45) {
                    this.put(player, menu, tab, good, slot, refresh);
                }
            }
        };
        refresh[0].run();
        menu.set(45, arrow(Material.ARROW, this.plugin.lang().get(player, "menu-back")), click -> this.up(click.player(), shop));
        int slot = 47;
        for (Category other : category.tabs.values()) {
            int place = other.slot >= 45 && other.slot < 54 ? other.slot : slot++;
            Look look = new Look(this.plugin, player).gap();
            for (String line : other.lore) {
                look.raw(Look.text(this.plugin, player, line));
            }
            ItemStack icon = look.click(other == tab ? "ss-tab-now" : "look-choose").on(other.icon, Look.text(this.plugin, player, other.name));
            menu.set(place, other == tab ? Menu.glow(icon) : icon, other == tab ? null : click -> this.tabs(click.player(), shop, category, other));
        }
        menu.open(player);
    }

    private void put(Player player, Menu menu, Category category, Object good, int slot, Runnable[] refresh) {
        if (good instanceof Material material) {
            menu.set(slot, this.look(player, category, material), click -> {
                this.click(click, category, material);
                refresh[0].run();
            });
        } else if (good instanceof Goods.Good own) {
            menu.turns(slot, this.plugin.extras().bigTools().modes(own.item()));
            menu.set(slot, this.look(player, own), click -> {
                this.click(click, category, own);
                refresh[0].run();
            });
        }
    }

    private ItemStack look(Player player, Category category, Material material) {
        String group = this.group(player.getUniqueId());
        Currency currency = this.currencyOf(category, material);
        BigDecimal buy = this.buyPrice(player, category, material, group);
        BigDecimal sell = this.sellPrice(player, category, material, group);
        int stack = material.getMaxStackSize();
        Look look = new Look(this.plugin, player).gap();
        if (buy != null) {
            look.price("look-price", currency, buy);
        }
        if (sell != null) {
            Currency payout = this.plugin.extras().sell().currency();
            look.price("look-sell-price", payout, payout.scale(sell));
        }
        look.balance(currency, group, buy).gap();
        if (buy != null) {
            look.text("ss-buy-one");
            if (stack > 1) {
                look.text("ss-buy-stack", "%amount%", String.valueOf(stack), "%price%", currency.format(buy.multiply(BigDecimal.valueOf(stack))));
            }
        }
        if (buy == null && sell != null) {
            // цена выкупа не должна выглядеть ценой покупки / the price we pay must not look like a price to buy
            look.text("ss-only-sell");
        }
        if (sell != null) {
            look.text("ss-sell-one").text("ss-sell-all", "%count%", String.valueOf(CustomMenus.count(player, material)));
        }
        return look.on(material, null);
    }

    private ItemStack look(Player player, Goods.Good good) {
        String group = this.group(player.getUniqueId());
        Currency currency = this.money(good.currency());
        Look look = new Look(this.plugin, player);
        for (String line : good.lore()) {
            look.raw(Look.text(this.plugin, player, line));
        }
        ItemStack icon = good.look();
        if (icon.hasItemMeta() && icon.getItemMeta().hasLore()) {
            look.raw(icon.getItemMeta().getLore());
        }
        look.gap().price("look-price", currency, this.priceOf(player, good, good.price(), currency));
        look.balance(currency, group, this.priceOf(player, good, good.price(), currency));
        if (good.price2().signum() > 0) {
            Currency second = this.money(good.currency2());
            BigDecimal price = this.priceOf(player, good, good.price2(), second);
            look.gap().price("look-price-or", second, price).balance(second, group, price);
            look.click("ss-buy-two", "%first%", currency.format(this.priceOf(player, good, good.price(), currency)), "%second%", second.format(price));
        } else {
            look.click("look-buy");
        }
        ItemStack done = look.on(icon, good.name() == null ? null : Look.text(this.plugin, player, good.name()));
        org.bukkit.inventory.meta.ItemMeta meta = done.getItemMeta();
        if (meta != null && meta.hasAttributeModifiers()) { // 1.6.2: «Во второй руке: +30% урона» — игра сама пишет это на языке игрока / the game itself writes it in the player's language
            meta.removeItemFlags(org.bukkit.inventory.ItemFlag.HIDE_ATTRIBUTES);
            done.setItemMeta(meta);
        }
        return done;
    }

    /** Цена своего товара: незачарованный предмет не дешевле скупки. / An own good's price: a plain item never below what it sells for. */
    private BigDecimal priceOf(Player player, Goods.Good good, BigDecimal price, Currency currency) {
        SellShop sell = this.plugin.extras().sell();
        if (good.item() == null || !currency.id().equals(sell.currency().id())) {
            return currency.scale(price);
        }
        String group = this.group(player.getUniqueId());
        if (!good.item().hasItemMeta()) {
            BigDecimal count = BigDecimal.valueOf(good.item().getAmount());
            price = price.max(this.aboveMarket(good.item().getType(), group, currency, BigDecimal.ZERO).multiply(count));
        }
        BigDecimal back = sell.price(good.item().getType(), group);
        if (back == null || !sell.sellable(good.item(), group)) {
            return currency.scale(price);
        }
        return currency.scale(price.max(back.multiply(BigDecimal.valueOf(good.item().getAmount() * sell.bonus(player.getUniqueId(), group)
                * (1 + this.plugin.extras().cases().sellBonus(player) / 100.0) * this.config.getDouble("guard", 1.4)))));
    }

    // ------------------------------------------------------------------ clicks

    private void click(Menu.Click click, Category category, Material material) {
        Player player = click.player();
        String group = this.group(player.getUniqueId());
        if (click.right()) {
            if (this.sellPrice(player, category, material, group) == null) {
                this.send(player, "cm-shop-not-bought");
                return;
            }
            if (CustomMenus.count(player, material) <= 0) {
                Look.item(this.plugin, player, "ss-no-items", new ItemStack(material));
                CustomMenus.playSound(player, "ENTITY_VILLAGER_NO");
                return;
            }
            if (this.plugin.extras().sell().sell(player, material.name(), click.shift() ? Integer.MAX_VALUE : 1) > 0) {
                CustomMenus.playSound(player, this.config.getString("sell-sound", "ENTITY_EXPERIENCE_ORB_PICKUP"));
            }
            return;
        }
        BigDecimal unit = this.buyPrice(player, category, material, group);
        if (unit == null) {
            this.send(player, "cm-shop-not-sold");
            return;
        }
        ItemStack sample = new ItemStack(material);
        int amount = click.shift() ? material.getMaxStackSize() : 1;
        this.pay(player, this.currencyOf(category, material), unit.multiply(BigDecimal.valueOf(amount)), sample, amount, category.id + " " + material.name() + " x" + amount, null);
    }

    private void click(Menu.Click click, Category category, Goods.Good good) {
        Player player = click.player();
        boolean second = click.right() && good.price2().signum() > 0;
        Currency currency = this.money(second ? good.currency2() : good.currency());
        BigDecimal price = this.priceOf(player, good, second ? good.price2() : good.price(), currency);
        if (price.signum() <= 0 || (second ? good.price2() : good.price()).signum() <= 0) {
            this.send(player, "cm-shop-not-sold"); // цена 0 — ошибка в файле, даром не отдаём / price 0 is a mistake in the file, nothing is free
            return;
        }
        this.pay(player, currency, price, good.item(), good.item() == null ? 0 : good.item().getAmount(), category.id + " " + good.id(), good);
    }

    /** Списать деньги и отдать товар (поток игрока). / Take the money and hand the goods over (the player's thread). */
    private void pay(Player player, Currency currency, BigDecimal price, ItemStack sample, int amount, String what, Goods.Good good) {
        String group = this.group(player.getUniqueId());
        if (player.getGameMode() == GameMode.SPECTATOR || this.blocked(player)) {
            return;
        }
        if (sample != null && !Traders.fits(player, sample, amount)) {
            this.send(player, "trader-inventory-full");
            CustomMenus.playSound(player, "ENTITY_VILLAGER_NO");
            return;
        }
        BigDecimal total = currency.scale(price);
        String storage = currency.storageGroup(group);
        if (!this.accounts().withdraw(player.getUniqueId(), currency, storage, total, TxType.SHOP_BUY, "shop", null, "shop " + what).success()) {
            Look.poor(this.plugin, player, currency, total, group);
            CustomMenus.playSound(player, "ENTITY_VILLAGER_NO");
            return;
        }
        UsageStats.touch("Shop by categories");
        this.plugin.tasks().async(() -> this.treasury().collect("shop", currency, storage, total, "shop " + what));
        this.did(player.getUniqueId(), "shop-buy", sample == null ? good.id() : sample.getType().name());
        if (sample != null) {
            Goods.give(this.plugin, player, sample, amount);
            Look.item(this.plugin, player, "ss-bought", good == null || good.name() == null ? sample : named(sample, Look.text(this.plugin, player, good.name())),
                    "%amount%", String.valueOf(amount), "%price%", currency.format(total));
        } else {
            if (good.levels() > 0) {
                player.giveExpLevels(good.levels());
            }
            Goods.run(player, this.plugin, good.commands());
            this.send(player, "ss-bought-service", "%item%", Look.text(this.plugin, player, good.name() == null ? good.id() : good.name()), "%price%", currency.format(total));
        }
        CustomMenus.playSound(player, this.config.getString("buy-sound", "ENTITY_EXPERIENCE_ORB_PICKUP"));
    }

    private static ItemStack named(ItemStack item, String name) {
        ItemStack copy = item.clone();
        org.bukkit.inventory.meta.ItemMeta meta = copy.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            copy.setItemMeta(meta);
        }
        return copy;
    }

    // ------------------------------------------------------------------ commands

    /** Для Tab и кнопок: store:<магазин>:<категория>. / For Tab and buttons. */
    /** survival:food, food → категория; null — нет такой. / survival:food, food → the category; null — none. */
    private Category find(String target) {
        String[] parts = target.toLowerCase(Locale.ROOT).trim().split("[: ]+");
        Shop shop = this.shops.get(parts[0]);
        if (shop != null) {
            return parts.length > 1 ? shop.categories.get(parts[1]) : null;
        }
        return this.shops.values().stream().map(one -> one.categories.get(parts[0])).filter(java.util.Objects::nonNull).findFirst().orElse(null);
    }

    /** 1.5.6: название раздела магазина для кнопок-голограмм. / A shop section's name for button holograms. */
    String titleOf(String target) {
        Category category = this.find(target);
        return category == null ? null : category.name;
    }

    /** 1.5.8: его значок. / Its icon. */
    Material iconOf(String target) {
        Category category = this.find(target);
        return category == null ? null : category.icon;
    }

    /** 1.5.6: его описание из файла. / Its description from the file. */
    List<String> loreOf(String target) {
        Category category = this.find(target);
        return category == null ? List.of() : category.lore;
    }

    List<String> targets() {
        List<String> list = new ArrayList<>();
        this.shops.forEach((id, shop) -> {
            list.add(id);
            shop.categories.keySet().forEach(category -> list.add(id + ":" + category));
        });
        return list;
    }

    @Override
    public List<BaseCommand> commands() {
        ServerShop self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("shop"), this.commandAliases(List.of("store")), "ibeconomy.shop.use") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    self.open(player, args.length > 0 ? String.join(":", args) : "");
                } else {
                    this.send(sender, "players-only");
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length != 1 || !(sender instanceof Player player)) {
                    return List.of();
                }
                Shop shop = self.shopFor(player, null);
                return shop == null ? List.of() : new ArrayList<>(shop.categories.keySet());
            }
        });
    }
}

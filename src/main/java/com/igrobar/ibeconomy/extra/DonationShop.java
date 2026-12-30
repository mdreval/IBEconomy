package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.feature.ConfirmMenu;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;

/**
 * Магазин за донат-валюту: меню из shop.yml, покупка выполняет консольные команды (префикс, ключ, набор).
 * У каждой карты может быть свой магазин (shops.&lt;карта&gt;), shops.default — для карт без своего;
 * привилегии — отдельно, в Ranks. В хабе сначала выбирают карту. Магазин карты можно открыть и из хаба (кнопка shop:virus): деньги списываются на той карте, а товар с
 * доставкой «на карту» ждёт, пока игрок туда зайдёт.
 * Donation shop: a menu from shop.yml, a purchase runs console commands (prefix, key, kit). Every map can have its own
 * shop (shops.&lt;map&gt;), shops.default serves maps without one; privileges are apart, in Ranks. In the hub a map is chosen first. A map's shop can be
 * opened from the hub (a shop:virus button): the money is taken on that map, and goods delivered "to the map" wait
 * until the player enters it.
 */
public final class DonationShop extends Feature implements Listener {
    private YamlConfiguration shop = new YamlConfiguration();

    record Offer(String id, int slot, Material icon, String name, List<String> lore, BigDecimal price, String currency, List<String> commands,
                 String permission, String permissionName, String ownedPermission, Map<String, Integer> discounts, boolean once, boolean onMap,
                 int salePercent, long saleUntil, int stock) {
    }

    /** "2026-12-31 23:59" → миллисекунды (0 — без срока). / "2026-12-31 23:59" → millis (0 — no end). */
    static long parseUntil(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }
        try {
            String t = text.trim().replace('T', ' ');
            java.time.LocalDateTime time = t.length() <= 10 ? java.time.LocalDate.parse(t).atTime(23, 59)
                    : java.time.LocalDateTime.parse(t.length() == 16 ? t.replace(' ', 'T') + ":00" : t.replace(' ', 'T'));
            return time.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
        } catch (RuntimeException exception) {
            return 0;
        }
    }

    /** Ключ счётчика «осталось N штук» (общий на сервер). / The "N left" counter key (server-wide). */
    static String stockKey(Shop shop, Offer offer) {
        return "shopstock:" + (shop.legacy() ? "" : shop.key().toLowerCase(Locale.ROOT)) + ":" + offer.id();
    }

    /** Товар дня магазина: один товар на сегодня, одинаковый для всех. / The shop's item of the day. */
    static String dealOfDay(Shop shop, List<Offer> offers) {
        if (offers.isEmpty() || shop.section().getInt("daily-deal.percent", 0) <= 0) {
            return null;
        }
        java.util.Random random = new java.util.Random((shop.key() + java.time.LocalDate.now()).hashCode());
        return offers.get(random.nextInt(offers.size())).id();
    }

    /**
     * Магазин: ключ раздела ("" — старый файл без shops), раздел, карта (чьи деньги и где выдавать), named — магазин с именем
     * (shops.vip), а не магазин карты. / A shop: section key ("" — an old file), the section, the map (whose money, where to
     * give), named — a shop with a name (shops.vip), not a map's shop.
     */
    record Shop(String key, ConfigurationSection section, String group, boolean named) {
        Shop(String key, ConfigurationSection section, String group) {
            this(key, section, group, false);
        }

        boolean legacy() {
            return this.key.isEmpty();
        }
    }

    private static final String PENDING = "shop_pending";

    public DonationShop(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "donation-shop";
    }

    @Override
    protected void reloaded() {
        File file = this.plugin.file("shop.yml");
        // старый shop.yml (до 1.3.4) переводится в магазины по картам один раз / an old shop.yml becomes per-map shops once
        if (file.isFile()) {
            try (java.io.InputStream defaults = this.plugin.getResource("shop.yml")) {
                String template = defaults == null ? null : new String(defaults.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                if (template != null && migrate(file, template)) {
                    this.plugin.getLogger().info("shop.yml was moved to per-map shops (shops.hub, shops.default); your items are in shops.default, "
                            + "the old file is saved as shop-old.yml");
                }
                List<String> added = template == null ? List.of() : addExamples(file, template);
                File ranks = this.plugin.file("ranks.yml");
                File cases = this.plugin.file("cases-templates.yml");
                boolean daily = !cases.isFile() || YamlConfiguration.loadConfiguration(cases).isConfigurationSection("cases.daily");
                List<String> merged = template == null ? List.of() : oneShop(file, template, ranks.isFile() ? YamlConfiguration.loadConfiguration(ranks)
                        : YamlConfiguration.loadConfiguration(new java.io.InputStreamReader(this.plugin.getResource("ranks.yml"), java.nio.charset.StandardCharsets.UTF_8)), daily);
                if (cases.isFile() && daily && merged.stream().anyMatch(line -> line.contains("daily case key"))) {
                    // ключ от ежедневного кейса должен его открывать / the daily case key has to open the daily case
                    String text = java.nio.file.Files.readString(cases.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                    String next = YamlConfiguration.loadConfiguration(cases).getBoolean("cases.daily.key", true) ? null : YamlCards.set(text, true, List.of("cases", "daily", "key"));
                    if (next != null) {
                        com.igrobar.ibeconomy.config.ConfigUpgrade.write(cases.toPath(), next);
                    }
                }
                if (template != null) {
                    battle(file, template);
                }
                if (!merged.isEmpty()) {
                    this.plugin.getLogger().info("shop.yml updated for 1.5.7: " + String.join("; ", merged) + " (a copy of the old file: shop-before-1.5.7.yml)");
                }
                if (!added.isEmpty()) {
                    this.plugin.getLogger().info("shop.yml updated for 1.3.5: " + String.join(", ", added) + " (edit or delete them as you like)");
                }
            } catch (Exception exception) {
                this.plugin.getLogger().warning("Could not update shop.yml: " + exception.getMessage());
            }
        }
        if (!this.enabled) {
            this.shop = new YamlConfiguration();
            return;
        }
        if (!file.exists() && this.plugin.getResource("shop.yml") != null) {
            this.plugin.saveFile("shop.yml");
        }
        this.shop = YamlConfiguration.loadConfiguration(file);
    }

    /**
     * Старый shop.yml (title/rows/items сверху) → новый: шапка и магазин хаба из шаблона, свои товары — в shops.default
     * (название карты в заголовке, выдача на карте). Старый файл сохраняется как shop-old.yml. false — переводить нечего.
     * An old shop.yml (title/rows/items at the top) → the new one: the header and the hub shop come from the template,
     * the admin's items go to shops.default (map name in the title, given on the map). The old file is kept as shop-old.yml.
     */
    public static boolean migrate(File file, String template) throws java.io.IOException {
        YamlConfiguration old = YamlConfiguration.loadConfiguration(file);
        ConfigurationSection items = old.getConfigurationSection("items");
        if (old.isConfigurationSection("shops") || items == null) {
            return false;
        }
        int start = template.indexOf("\n  default:\n");
        int itemsAt = start < 0 ? -1 : template.indexOf("    items:\n", start);
        int end = template.indexOf("\n  # ", itemsAt < 0 ? 0 : itemsAt);
        if (start < 0 || itemsAt < 0) {
            return false;
        }
        YamlConfiguration own = new YamlConfiguration();
        for (String id : items.getKeys(false)) {
            // стандартный VIP из старого файла теперь в магазине хаба / the stock VIP of the old file now lives in the hub shop
            if (id.equals("vip") && items.getStringList(id + ".commands").equals(List.of("lp user %player% parent addtemp vip 30d"))
                    && items.getInt(id + ".price") == 300 && items.getString(id + ".name", "").startsWith("&6VIP (30")) {
                continue;
            }
            own.set(id, items.get(id));
        }
        StringBuilder body = new StringBuilder();
        for (String line : own.saveToString().split("\n")) {
            if (!line.isBlank()) {
                body.append("      ").append(line).append('\n');
            }
        }
        String title = old.getString("title", "{t:shop-title}");
        if (title.equals("{t:shop-title}")) {
            title = "{t:shop-title-map}";
        } else if (!title.contains("%map%")) {
            title = title + " &8· %map%";
        }
        String head = "  default:\n    title: \"" + title.replace("\\", "\\\\").replace("\"", "\\\"") + "\"\n    rows: "
                + Math.max(1, Math.min(6, old.getInt("rows", 3))) + "\n    delivery: map\n    items:\n";
        String updated = template.substring(0, start + 1) + head + body + (end < 0 ? "" : template.substring(end + 1));
        java.nio.file.Files.copy(file.toPath(), com.igrobar.ibeconomy.config.PluginFiles.file(file.getParentFile().getParentFile(), "shop-old.yml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        java.nio.file.Files.writeString(file.toPath(), updated, java.nio.charset.StandardCharsets.UTF_8);
        return true;
    }

    private static final String EXAMPLES = "  # ---------------------------------------------------------------- примеры магазинов с именем";

    /**
     * Один раз (shop-version &lt; 2) дописывает в shop.yml примеры магазинов с именем (vip, legend, mixed), которых там нет.
     * Удалённые потом примеры не возвращаются. Возвращает имена добавленных.
     * Once (shop-version &lt; 2) adds the named shop examples (vip, legend, mixed) missing in shop.yml.
     * Examples deleted later don't come back. Returns the names added.
     */
    public static List<String> addExamples(File file, String template) throws java.io.IOException {
        List<String> added = new ArrayList<>();
        YamlConfiguration own = YamlConfiguration.loadConfiguration(file);
        ConfigurationSection shops = own.getConfigurationSection("shops");
        int at = template.indexOf(EXAMPLES);
        if (shops == null || own.getInt("shop-version", 1) >= 2 || at < 0) {
            return added;
        }
        // блоки примеров: комментарии + раздел «  имя:» / example blocks: comments + the "  name:" section
        List<String> lines = List.of(template.substring(at).split("\n", -1));
        StringBuilder append = new StringBuilder();
        StringBuilder block = new StringBuilder();
        String key = null;
        for (String line : lines) {
            java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("^  ([A-Za-z0-9_-]+):\\s*$").matcher(line);
            boolean comment = line.startsWith("  #") || line.isBlank();
            if (matcher.matches()) {
                key = matcher.group(1);
                block.append(line).append('\n');
            } else if (comment && key != null) {
                // конец предыдущего раздела / the end of the previous section
                if (!shops.contains(key)) {
                    append.append(block);
                    added.add(key);
                }
                block.setLength(0);
                key = null;
                block.append(line).append('\n');
            } else {
                block.append(line).append('\n');
            }
        }
        if (key != null && !shops.contains(key)) {
            append.append(block);
            added.add(key);
        }
        List<String> text = new ArrayList<>(List.of(java.nio.file.Files.readString(file.toPath(), java.nio.charset.StandardCharsets.UTF_8).split("\\R", -1)));
        int shopsLine = -1;
        for (int i = 0; i < text.size(); i++) {
            if (text.get(i).startsWith("shops:")) {
                shopsLine = i;
                break;
            }
        }
        if (shopsLine < 0) {
            return List.of();
        }
        // вставить в конец раздела shops (до следующего ключа верхнего уровня) / at the end of shops (before the next top-level key)
        int insert = text.size();
        for (int i = shopsLine + 1; i < text.size(); i++) {
            if (!text.get(i).isEmpty() && Character.isLetter(text.get(i).charAt(0))) {
                insert = i;
                break;
            }
        }
        while (insert > shopsLine + 1 && text.get(insert - 1).isBlank()) {
            insert--;
        }
        if (!added.isEmpty()) {
            List<String> block2 = new ArrayList<>(List.of(("\n" + append.toString().stripTrailing()).split("\n", -1)));
            text.addAll(insert, block2);
        }
        added.addAll(upgradeHub(text, shopsLine));
        // версия файла / the file version
        boolean versioned = false;
        for (int i = 0; i < text.size(); i++) {
            if (text.get(i).startsWith("shop-version:")) {
                text.set(i, "shop-version: 2");
                versioned = true;
            }
        }
        if (!versioned) {
            text.add(shopsLine, "shop-version: 2");
            text.add(shopsLine + 1, "");
        }
        java.nio.file.Files.writeString(file.toPath(), String.join("\n", text), java.nio.charset.StandardCharsets.UTF_8);
        return added;
    }

    /** Товары общего магазина из коробки до 1.5.7. / The stock goods of the common shop before 1.5.7. */
    private static final Map<String, Integer> STOCK = Map.of("key-common", 500, "key-rare", 2500, "key-donate", 50, "key-legendary", 200, "starter", 20);

    /**
     * 1.5.7, один раз (shop-version &lt; 4). Магазин хаба продавал те же привилегии, что и окно «Привилегии», только старые шесть: если там они и по
     * тем же ценам, раздел убирается — привилегии в /ranks. Общий магазин из коробки получает наборы и ключ. Свои цены и товары не трогаются.
     * 1.5.7, once (shop-version &lt; 4). The hub shop sold the same privileges as the "Privileges" window, only the old six: if they are there at the
     * same prices, the section goes — privileges are in /ranks. The stock common shop gets the sets and the key. Own prices and goods are left alone.
     */
    static List<String> oneShop(File file, String template, YamlConfiguration ranks, boolean dailyCase) throws java.io.IOException {
        String before = java.nio.file.Files.readString(file.toPath(), java.nio.charset.StandardCharsets.UTF_8);
        YamlConfiguration own = YamlConfiguration.loadConfiguration(file);
        ConfigurationSection shops = own.getConfigurationSection("shops");
        if (shops == null || own.getInt("shop-version", 1) >= 4) {
            return List.of();
        }
        List<String> done = new ArrayList<>();
        String text = before;
        ConfigurationSection hub = shops.getConfigurationSection("hub.items");
        if (hub != null && (samePrivileges(hub, ranks) || hub.getKeys(false).isEmpty() && "ranks".equalsIgnoreCase(shops.getString("hub.window")))) {
            String next = YamlCards.set(text, null, List.of("shops", "hub"));
            if (next != null) {
                text = next;
                done.add("the hub shop sold the same privileges as /ranks and is gone, the donation shop in the hub offers keys and sets");
            }
        }
        ConfigurationSection common = shops.getConfigurationSection("default.items");
        ConfigurationSection fresh = YamlConfiguration.loadConfiguration(new java.io.StringReader(template)).getConfigurationSection("shops.default.items");
        if (common != null && fresh != null && common.getKeys(false).containsAll(STOCK.keySet()) && fresh.getKeys(false).containsAll(common.getKeys(false)) && STOCK.entrySet().stream().allMatch(one -> common.getDouble(one.getKey() + ".price") == one.getValue())) {
            java.util.Set<Integer> taken = new java.util.HashSet<>();
            common.getKeys(false).forEach(id -> taken.add(common.getInt(id + ".slot", -1)));
            boolean sets = common.contains("set-miner"); // ранняя сборка 1.5.7: наборы уже есть / an early 1.5.7 build: the sets are there
            boolean untouched = taken.equals(java.util.Set.of(12, 13, 14, 15, 16)) || sets && taken.equals(java.util.Set.of(10, 12, 14, 16, 20, 21, 22, 23, 24));
            int rows = Math.max(4, shops.getInt("default.rows", 3));
            Map<List<String>, Object> all = new LinkedHashMap<>();
            all.put(List.of("shops", "default", "rows"), rows);
            taken.clear();
            all.put(List.of("shops", "default", "items", "starter", "price"), 0); // стартовый набор — бесплатный, один раз / the starter set is free, once
            if (common.getStringList("starter.commands").equals(List.of("give %player% iron_sword 1", "give %player% bread 32"))) {
                for (String key : List.of("name", "lore", "commands")) {
                    all.put(List.of("shops", "default", "items", "starter", key), fresh.get("starter." + key));
                }
            }
            for (String id : fresh.getKeys(false)) {
                ConfigurationSection one = fresh.getConfigurationSection(id);
                if (common.contains(id) && !untouched) {
                    taken.add(common.getInt(id + ".slot", -1));
                } else if (common.contains(id)) {
                    all.put(List.of("shops", "default", "items", id, "slot"), one.getInt("slot"));
                }
            }
            for (String id : fresh.getKeys(false)) {
                ConfigurationSection one = fresh.getConfigurationSection(id);
                if (common.contains(id) || sets && !id.startsWith("key-") || id.equals("key-daily") && !dailyCase) {
                    continue;
                }
                int slot = one.getInt("slot");
                for (int next = 0; taken.contains(slot) && next < rows * 9; next++) {
                    slot = next;
                }
                taken.add(slot);
                for (String key : one.getKeys(false)) {
                    all.put(List.of("shops", "default", "items", id, key), key.equals("slot") ? (Object) slot : one.get(key));
                }
            }
            String next = text;
            for (Map.Entry<List<String>, Object> one : all.entrySet()) {
                next = next == null ? null : YamlCards.set(next, one.getValue(), one.getKey());
            }
            if (next != null) {
                text = next;
                done.add("sets and the daily case key were added to the common shop, the starter set is free");
            }
        }
        String versioned = YamlCards.set(text, 4, List.of("shop-version"));
        YamlConfiguration check = new YamlConfiguration();
        try {
            check.loadFromString(versioned == null ? "" : versioned);
        } catch (org.bukkit.configuration.InvalidConfigurationException broken) {
            return List.of();
        }
        if (check.getConfigurationSection("shops") == null) {
            return List.of();
        }
        if (!done.isEmpty()) {
            java.nio.file.Files.writeString(new File(file.getParentFile(), "shop-before-1.5.7.yml").toPath(), before, java.nio.charset.StandardCharsets.UTF_8);
        }
        com.igrobar.ibeconomy.config.ConfigUpgrade.write(file.toPath(), versioned);
        return done;
    }

    /**
     * 1.6.0, один раз (shop-version &lt; 9): окно «Предметы для боя» и кнопка к нему в магазинах карт. Видны только там, где предметы включены.
     * 1.6.0, once (shop-version &lt; 9): the window "Battle items" and a button to it in the maps' shops. Seen only where the items are on.
     */
    static void battle(File file, String template) throws java.io.IOException {
        YamlConfiguration own = YamlConfiguration.loadConfiguration(file);
        ConfigurationSection shops = own.getConfigurationSection("shops");
        ConfigurationSection button = YamlConfiguration.loadConfiguration(new java.io.StringReader(template)).getConfigurationSection("shops.default.items.battle");
        if (shops == null || button == null || own.getInt("shop-version", 1) >= 9) {
            return;
        }
        String text = java.nio.file.Files.readString(file.toPath(), java.nio.charset.StandardCharsets.UTF_8).replace("\r\n", "\n");
        String price = null;
        for (String key : shops.getKeys(false)) {
            ConfigurationSection shop = shops.getConfigurationSection(key);
            ConfigurationSection items = shop == null ? null : shop.getConfigurationSection("items");
            if (items != null && own.getInt("shop-version", 1) == 6 && "battle".equals(items.getString("battle.open"))) { // пробная сборка: кнопка стояла сбоку / a test build: the button was at the side
                int top = above(items, button.getInt("slot"));
                text = text == null || top < 0 ? text : YamlCards.set(text, top, List.of("shops", key, "items", "battle", "slot"));
            }
            if (key.equals("battle")) { // само окно: вместо кнопки в себя же — кнопка к крафтам / the window itself: a button to the recipes instead of one to itself
                ConfigurationSection craft = YamlConfiguration.loadConfiguration(new java.io.StringReader(template)).getConfigurationSection("shops.battle.items.recipes");
                boolean own7 = items != null && "battle".equals(items.getString("battle.open"));
                if (own7) {
                    text = text == null ? null : YamlCards.set(text, null, List.of("shops", key, "items", "battle"));
                }
                if (items != null && craft != null && !items.contains("recipes") && items.getKeys(false).stream().filter(id -> !own7 || !id.equals("battle")).noneMatch(id -> items.getInt(id + ".slot", -1) == craft.getInt("slot"))) {
                    for (String field : new ArrayList<>(craft.getKeys(false))) {
                        text = text == null ? null : YamlCards.set(text, craft.get(field), List.of("shops", key, "items", "recipes", field));
                    }
                }
                ConfigurationSection trap = YamlConfiguration.loadConfiguration(new java.io.StringReader(template)).getConfigurationSection("shops.battle.items.trap");
                if (items != null && trap != null && !items.contains("trap") && own.getInt("shop-version", 1) >= 6) { // пробная сборка убрала трапку и отсюда / a test build removed the trap from here too
                    java.util.Set<Integer> taken = new java.util.HashSet<>();
                    items.getKeys(false).forEach(id -> taken.add(items.getInt(id + ".slot", -1)));
                    int place = java.util.stream.IntStream.concat(java.util.stream.IntStream.of(trap.getInt("slot")), java.util.stream.IntStream.range(0, Math.max(1, shop.getInt("rows", 4)) * 9)).filter(one -> !taken.contains(one)).findFirst().orElse(-1);
                    for (String field : place < 0 ? List.<String>of() : new ArrayList<>(trap.getKeys(false))) {
                        text = text == null ? null : YamlCards.set(text, field.equals("slot") ? (Object) place : trap.get(field), List.of("shops", key, "items", "trap", field));
                    }
                }
                continue;
            }
            if (own.getInt("shop-version", 1) == 8) {
                continue; // кнопка в магазинах карт уже стоит или убрана админом / the button in the maps' shops stands already or was removed by the admin
            }
            if (items == null || items.contains("battle") || key.equals("hub") || shop.isSet("map") || !shop.getString("permission", "").isBlank()) {
                continue;
            }
            int top = above(items, button.getInt("slot"));
            Integer slot = top < 0 ? null : top;
            if ("trap".equals(items.getString("trap.feature"))) { // пробная сборка: трапка лежала прямо в магазине / a test build: the trap was right in the shop
                price = items.getString("trap.price");
                text = text == null ? null : YamlCards.set(text, null, List.of("shops", key, "items", "trap"));
            }
            if (slot == null) {
                java.util.Set<Integer> taken = new java.util.HashSet<>();
                items.getKeys(false).forEach(id -> taken.add(items.getInt(id + ".slot", -1)));
                int rows = Math.max(1, Math.min(6, shop.getInt("rows", 3)));
                List<Integer> places = new ArrayList<>(List.of(button.getInt("slot")));
                for (int one = 9; one < rows * 9 - 9; one++) {
                    if (one % 9 > 0 && one % 9 < 8) {
                        places.add(one);
                    }
                }
                slot = places.stream().filter(one -> one < rows * 9 && !taken.contains(one)).findFirst().orElse(null);
            }
            for (String field : slot == null ? List.<String>of() : new ArrayList<>(button.getKeys(false))) {
                text = text == null ? null : YamlCards.set(text, field.equals("slot") ? (Object) slot : button.get(field), List.of("shops", key, "items", "battle", field));
            }
        }
        java.util.regex.Matcher block = java.util.regex.Pattern.compile("(?m)^  battle:\\n(?:(?:    .*|[ ]*)\\n)+").matcher(template.replace("\r\n", "\n"));
        java.util.regex.Matcher head = text == null ? null : java.util.regex.Pattern.compile("(?m)^shops:[^\\n]*\\n").matcher(text);
        if (!shops.contains("battle") && head != null && head.find() && block.find()) {
            text = text.substring(0, head.end()) + block.group().stripTrailing() + "\n\n" + text.substring(head.end());
            if (price != null) {
                text = YamlCards.set(text, price, List.of("shops", "battle", "items", "trap", "price"));
            }
        }
        String versioned = text == null ? null : YamlCards.set(text, 9, List.of("shop-version"));
        try {
            new YamlConfiguration().loadFromString(versioned == null ? "" : versioned);
        } catch (org.bukkit.configuration.InvalidConfigurationException broken) {
            return;
        }
        if (versioned != null) {
            com.igrobar.ibeconomy.config.ConfigUpgrade.write(file.toPath(), versioned);
        }
    }

    /** Место кнопки — в верхнем ряду, над редким ключом; занято — -1. / The button's place: the top row, above the rare key; taken — -1. */
    private static int above(ConfigurationSection items, int usual) {
        java.util.Set<Integer> taken = new java.util.HashSet<>();
        items.getKeys(false).stream().filter(id -> !id.equals("battle")).forEach(id -> taken.add(items.getInt(id + ".slot", -1)));
        int over = items.getInt("key-rare.slot", -1) - 9;
        return over >= 0 && !taken.contains(over) ? over : taken.contains(usual) ? -1 : usual;
    }

    /** В хабе только привилегии, и каждая есть в ranks.yml по той же цене. / The hub has privileges only, and each one is in ranks.yml at the same price. */
    private static boolean samePrivileges(ConfigurationSection hub, YamlConfiguration ranks) {
        ConfigurationSection all = ranks.getConfigurationSection("ranks");
        if (all == null || !ranks.getBoolean("enabled", true) || hub.getKeys(false).isEmpty()) {
            return false;
        }
        for (String id : hub.getKeys(false)) {
            List<String> commands = hub.getStringList(id + ".commands");
            java.util.regex.Matcher group = commands.size() == 1 ? RANK.matcher(commands.get(0)) : null;
            if (group == null || !group.find()) {
                return false;
            }
            String name = group.group(1);
            String currency = hub.getString(id + ".currency", "");
            if (all.getKeys(false).stream().noneMatch(rank -> all.getString(rank + ".group", rank).equalsIgnoreCase(name) && all.getDouble(rank + ".price") == hub.getDouble(id + ".price")
                    && (currency == null || currency.isBlank() || currency.equalsIgnoreCase(all.getString(rank + ".currency", "rubies"))))) {
                return false;
            }
        }
        return true;
    }

    private static final java.util.regex.Pattern RANK = java.util.regex.Pattern.compile("parent\\s+(?:addtemp|add)\\s+([A-Za-z0-9_-]+)");
    private static final List<String> STOCK_RANKS = List.of("vip", "vipplus", "premium", "deluxe", "legend", "ultra");

    /**
     * Магазин хаба из 1.3.4: у рангов, выдаваемых командой «lp … parent addtemp|add &lt;группа&gt;», дописывается
     * owned-permission: "group.&lt;группа&gt;" («✔ У вас уже есть»); если в хабе стандартные ранги и своих скидок нет —
     * скидка на следующий ранг. Свои значения не трогаются. / The 1.3.4 hub shop: ranks given by "lp … parent addtemp|add
     * &lt;group&gt;" get owned-permission: "group.&lt;group&gt;"; with the stock ranks and no own discounts — a next-rank discount.
     */
    static List<String> upgradeHub(List<String> text, int shopsLine) {
        List<String> done = new ArrayList<>();
        int hub = -1;
        for (int i = shopsLine + 1; i < text.size(); i++) {
            if (!text.get(i).isEmpty() && Character.isLetter(text.get(i).charAt(0))) {
                break;
            }
            if (text.get(i).matches("^  hub:\\s*$")) {
                hub = i;
                break;
            }
        }
        if (hub < 0) {
            return done;
        }
        int end = text.size();
        for (int i = hub + 1; i < text.size(); i++) {
            String line = text.get(i);
            if (line.matches("^  [A-Za-z0-9_-]+:.*") || (!line.isEmpty() && Character.isLetter(line.charAt(0)))) {
                end = i;
                break;
            }
        }
        boolean hasDiscounts = false;
        int items = -1;
        for (int i = hub + 1; i < end; i++) {
            if (text.get(i).startsWith("    discounts:")) {
                hasDiscounts = true;
            }
            if (text.get(i).startsWith("    items:")) {
                items = i;
            }
        }
        if (items < 0) {
            return done;
        }
        // товары хаба: «      id:» … до следующего / hub items: "      id:" … up to the next one
        java.util.Set<String> ranks = new java.util.HashSet<>();
        int i = items + 1;
        while (i < end) {
            if (!text.get(i).matches("^      [A-Za-z0-9_-]+:\\s*$")) {
                i++;
                continue;
            }
            int start = i;
            int stop = i + 1;
            while (stop < end && !text.get(stop).matches("^      [A-Za-z0-9_-]+:\\s*$")) {
                stop++;
            }
            String rank = null;
            boolean owned = false;
            int permissionLine = -1;
            for (int k = start + 1; k < stop; k++) {
                String line = text.get(k);
                java.util.regex.Matcher matcher = RANK.matcher(line);
                if (rank == null && line.trim().startsWith("- ") && matcher.find()) {
                    rank = matcher.group(1).toLowerCase(Locale.ROOT);
                }
                if (line.startsWith("        owned-permission:")) {
                    owned = true;
                }
                if (line.startsWith("        permission:")) {
                    permissionLine = k;
                }
            }
            if (rank != null) {
                ranks.add(rank);
                if (!owned) {
                    int at = permissionLine >= 0 ? permissionLine + 1 : start + 1;
                    text.add(at, "        owned-permission: \"group." + rank + "\"");
                    stop++;
                    end++;
                    if (!done.contains("hub owned-permission")) {
                        done.add("hub owned-permission");
                    }
                }
            }
            i = stop;
        }
        long stock = ranks.stream().filter(STOCK_RANKS::contains).count();
        if (!hasDiscounts && stock >= 2) {
            int at = hub + 1;
            for (int k = hub + 1; k < items; k++) {
                if (text.get(k).startsWith("    delivery:")) {
                    at = k + 1;
                }
            }
            List<String> block = new ArrayList<>();
            block.add("    # скидка на следующий ранг тем, у кого уже есть ранг ниже / a discount on the next rank for players with a lower one");
            block.add("    discounts:");
            for (String rank : List.of("vip", "vipplus", "premium", "deluxe", "legend")) {
                if (ranks.contains(rank)) {
                    block.add("      \"group." + rank + "\": " + (5 * (STOCK_RANKS.indexOf(rank) + 1)));
                }
            }
            text.addAll(at, block);
            done.add("hub discounts");
        }
        return done;
    }

    // ------------------------------------------------------------------ which shop

    /** Закрыт ли магазин на этой карте без своего раздела (donation-shop.disabled-maps). / Closed here without own section. */
    boolean mapDisabled(String group) {
        return this.onMap(this.list("disabled-maps"), group);
    }

    /**
     * Раздел — магазин с именем (shops.vip): у него есть map: или ключ не карта (кроме default и hub).
     * The section is a named shop (shops.vip): it has map: or its key is not a map (except default and hub).
     */
    boolean named(String key, ConfigurationSection section) {
        if (key.equalsIgnoreCase("default") || key.equalsIgnoreCase("hub")) {
            return false;
        }
        return section.contains("map") || this.plugin.service().groups().resolve(key) == null;
    }

    /** Раздел магазина с именем или null. / A named shop's section or null. */
    ConfigurationSection namedSection(String name) {
        ConfigurationSection shops = this.shop.getConfigurationSection("shops");
        if (shops == null || name == null) {
            return null;
        }
        for (String key : shops.getKeys(false)) {
            if (key.equalsIgnoreCase(name) && shops.isConfigurationSection(key) && this.named(key, shops.getConfigurationSection(key))) {
                return shops.getConfigurationSection(key);
            }
        }
        return null;
    }

    /**
     * Магазины с именем в файле shop.yml (без загрузки магазина) — для шаблонов голограмм.
     * Named shops in a shop.yml file (without loading the shop) — for hologram templates.
     */
    public static List<String> namedIn(YamlConfiguration file, java.util.function.Function<String, String> resolve) {
        List<String> names = new ArrayList<>();
        ConfigurationSection shops = file.getConfigurationSection("shops");
        if (shops == null) {
            return names;
        }
        for (String key : shops.getKeys(false)) {
            ConfigurationSection section = shops.getConfigurationSection(key);
            if (section == null || key.equalsIgnoreCase("default") || key.equalsIgnoreCase("hub")) {
                continue;
            }
            if (section.contains("map") || resolve.apply(key) == null) {
                names.add(key);
            }
        }
        return names;
    }

    /** Название магазина для голограммы: title без %map% и цветов. / The shop name for a hologram: title without %map% and colours. */
    public String holoTitle(String name, String language) {
        ConfigurationSection section = this.namedSection(name);
        if (section == null) {
            return name;
        }
        String title = Traders.translate(section.getString("title", name), key -> this.plugin.lang().raw(language, key));
        String plain = Text.strip(Text.color(title.replace("%map%", ""))).trim();
        while (!plain.isEmpty() && "·-|:•".indexOf(plain.charAt(plain.length() - 1)) >= 0) {
            plain = plain.substring(0, plain.length() - 1).trim();
        }
        return plain.isEmpty() ? name : plain;
    }

    /** Карта магазина для голограммы ("" — карта игрока). / The shop's map for a hologram ("" — the player's map). */
    public String holoMap(String name) {
        ConfigurationSection section = this.namedSection(name);
        String map = section == null ? "" : section.getString("map", "");
        String group = map.isBlank() ? null : this.plugin.service().groups().resolve(map);
        return group == null ? "" : this.plugin.groupDisplayName(group);
    }

    /** Имена магазинов с именем (все или только те, что может открыть sender). / Named shops (all, or the ones sender may open). */
    public List<String> namedShops(CommandSender sender) {
        List<String> names = new ArrayList<>();
        ConfigurationSection shops = this.shop.getConfigurationSection("shops");
        if (shops == null) {
            return names;
        }
        for (String key : shops.getKeys(false)) {
            ConfigurationSection section = shops.getConfigurationSection(key);
            if (section != null && this.named(key, section)) {
                String permission = section.getString("permission", "");
                if (sender == null || permission.isBlank() || sender.hasPermission(permission)) {
                    names.add(key);
                }
            }
        }
        return names;
    }

    /**
     * Магазин для карты: свой раздел shops.&lt;карта&gt;, иначе shops.default (если карта не в disabled-maps),
     * для старого файла без shops — общий список items. null — здесь магазина нет. Магазины с именем сюда не входят.
     * The shop for a map: its own shops.&lt;map&gt;, else shops.default (unless the map is in disabled-maps); an old file
     * without shops — the common items list. null — no shop here. Named shops are not map shops.
     */
    Shop shopFor(String group) {
        ConfigurationSection shops = this.shop.getConfigurationSection("shops");
        if (shops == null) {
            return this.mapDisabled(group) || this.shop.getConfigurationSection("items") == null ? null : new Shop("", this.shop, group);
        }
        for (String key : shops.getKeys(false)) {
            if (key.equalsIgnoreCase("default") || !shops.isConfigurationSection(key) || this.named(key, shops.getConfigurationSection(key))) {
                continue;
            }
            String resolved = this.plugin.service().groups().resolve(key);
            if (key.equalsIgnoreCase(group) || (resolved != null && resolved.equalsIgnoreCase(group))) {
                return new Shop(key, shops.getConfigurationSection(key), group);
            }
        }
        ConfigurationSection fallback = shops.getConfigurationSection("default");
        return fallback == null || this.mapDisabled(group) ? null : new Shop("default", fallback, group);
    }

    /** У карты свой раздел магазина. / The map has a shop section of its own. */
    boolean ownShop(String group) {
        Shop shop = this.shopFor(group);
        return shop != null && !shop.key().isEmpty() && !shop.key().equalsIgnoreCase("default");
    }

    /** Карты, где есть магазин (для подсказок Tab). / Maps that have a shop (for Tab hints). */
    public List<String> shopMaps() {
        List<String> maps = new ArrayList<>();
        for (String name : this.plugin.service().groups().names()) {
            String group = this.plugin.service().groups().resolve(name);
            // default — миры вне групп, не карта / default — worlds outside groups, not a map
            if ("default".equalsIgnoreCase(name) || "default".equalsIgnoreCase(group)) {
                continue;
            }
            if (this.shopFor(group == null ? name : group) != null) {
                maps.add(name.endsWith("_group") ? name.substring(0, name.length() - 6) : name);
            }
        }
        return maps;
    }

    /** Карты и магазины с именем — для Tab. / Maps and named shops — for Tab. */
    public List<String> shopTargets(CommandSender sender) {
        List<String> all = new ArrayList<>(this.shopMaps());
        all.addAll(this.namedShops(sender));
        return all;
    }

    /** permission → скидка %: "group.vip: 10". / permission → discount %. */
    static Map<String, Integer> discounts(ConfigurationSection section) {
        Map<String, Integer> out = new LinkedHashMap<>();
        ConfigurationSection discounts = section == null ? null : section.getConfigurationSection("discounts");
        if (discounts != null) {
            // точка в праве (group.vip) — для Bukkit это вложенный раздел, поэтому берём все листья
            // a dot in the permission (group.vip) is a nested section for Bukkit, so take every leaf
            for (String permission : discounts.getKeys(true)) {
                if (!discounts.isConfigurationSection(permission)) {
                    out.put(permission, Math.max(0, Math.min(100, discounts.getInt(permission))));
                }
            }
        }
        return out;
    }

    List<Offer> offers(Shop shop) {
        List<Offer> offers = new ArrayList<>();
        ConfigurationSection items = shop.section().getConfigurationSection("items");
        if (items == null) {
            return offers;
        }
        // доставка: map — товар выдаётся на карте магазина, now — сразу (привилегии). Старый файл тоже map:
        // купил из хаба для survival — ключ ждёт на survival. / delivery: map — goods are given on the shop's map,
        // now — at once (privileges). An old file is map too: bought from the hub for survival — the key waits there.
        String delivery = shop.section().getString("delivery", "map");
        Map<String, Integer> shopDiscounts = discounts(shop.section());
        int next = 0;
        for (String id : items.getKeys(false)) {
            ConfigurationSection item = items.getConfigurationSection(id);
            if (item == null || !shop.group().isEmpty() && !this.plugin.extras().battleItems().offered(item.getString("feature", ""), shop.group())) { // в редакторе (карты нет) видно всё / the editor (no map) shows everything
                continue; // 1.6.0: трапка и предметы для боя — только там, где они работают / the trap and battle items — only where they work
            }
            BigDecimal price = Money.parse(item.getString("price", "0"));
            boolean onMap = "map".equalsIgnoreCase(item.getString("delivery", delivery));
            // скидки товара заменяют скидки магазина / item discounts replace the shop's
            Map<String, Integer> own = item.isConfigurationSection("discounts") ? discounts(item) : shopDiscounts;
            offers.add(new Offer(id, item.getInt("slot", next), Menu.material(item.getString("icon"), Material.CHEST), item.getString("name", id),
                    this.plugin.extras().battleItems().shopLore(item.getString("feature", ""), item.getStringList("lore")), price == null ? BigDecimal.ZERO : price, item.getString("currency", ""), item.getStringList("commands"),
                    item.getString("permission", ""), item.getString("permission-name", ""), item.getString("owned-permission", ""), own,
                    item.getBoolean("once", false), onMap, Math.max(0, Math.min(100, item.getInt("sale.percent", 0))), parseUntil(item.getString("sale.until", "")),
                    Math.max(0, item.getInt("stock", 0))));
            next++;
        }
        return offers;
    }

    /** Все товары всех магазинов (для проверок). / Every offer of every shop (for checks). */
    List<Offer> offers() {
        ConfigurationSection shops = this.shop.getConfigurationSection("shops");
        if (shops == null) {
            return this.offers(new Shop("", this.shop, ""));
        }
        List<Offer> all = new ArrayList<>();
        for (String key : shops.getKeys(false)) {
            if (shops.isConfigurationSection(key)) {
                all.addAll(this.offers(new Shop(key, shops.getConfigurationSection(key), key)));
            }
        }
        return all;
    }

    @Override
    public List<BaseCommand> commands() {
        DonationShop donation = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("donateshop"), this.commandAliases(List.of("dshop")), "ibeconomy.shop") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                // /donateshop Igrobar anarchy — магазин с именем на карте / a named shop on a map
                donation.open(player, args.length > 1 ? args[0] + ":" + args[1] : args.length > 0 ? args[0] : null);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 2 && donation.namedSection(args[0]) != null) {
                    return new ArrayList<>(donation.plugin.service().groups().names());
                }
                return args.length == 1 ? donation.shopTargets(sender) : List.of();
            }
        });
    }

    private static final java.util.regex.Pattern KEY_TOKEN = java.util.regex.Pattern.compile("\\{key:([A-Za-z0-9_-]+)}");

    /**
     * Текст на языке игрока: {t:ключ} — строка из lang, {key:шаблон} — название ключа от кейса.
     * Text in the player's language: {t:key} — a lang line, {key:template} — the case key name.
     */
    String localize(String text, CommandSender player) {
        if (text == null) {
            return "";
        }
        String out = text;
        if (out.contains("{key:")) {
            Cases cases = this.plugin.extras() == null ? null : this.plugin.extras().cases();
            java.util.regex.Matcher matcher = KEY_TOKEN.matcher(out);
            StringBuilder built = new StringBuilder();
            while (matcher.find()) {
                String id = matcher.group(1);
                matcher.appendReplacement(built, java.util.regex.Matcher.quoteReplacement(cases == null ? id : cases.keyName(id, player)));
            }
            matcher.appendTail(built);
            out = built.toString();
        }
        String language = this.plugin.lang().languageOf(player);
        return Text.color(Traders.translate(out, key -> this.plugin.lang().raw(language, key)));
    }

    public void open(Player player) {
        this.open(player, null);
    }

    /**
     * Открыть магазин: магазин с именем (vip), магазин карты (virus) или null — карта, где стоит игрок.
     * Open a shop: a named shop (vip), a map's shop (virus) or null — the map the player stands on.
     */
    public void open(Player player, String target) {
        String here = this.plugin.service().groupOf(player.getUniqueId());
        Shop shop;
        // Igrobar:anarchy — магазин с именем на карте Анархия (кнопка, голограмма с картой, /donateshop Igrobar anarchy)
        // Igrobar:anarchy — a named shop on the Anarchy map (a button, a hologram with a map, /donateshop Igrobar anarchy)
        String forcedMap = "";
        if (target != null && target.contains(":")) {
            forcedMap = target.substring(target.indexOf(':') + 1).trim();
            target = target.substring(0, target.indexOf(':'));
        }
        ConfigurationSection namedSection = target == null || target.isBlank() ? null : this.namedSection(target.trim());
        if (namedSection == null && "maps".equalsIgnoreCase(target) && this.plugin.service().groups().resolve("maps") == null) {
            this.maps(player, null);
            return;
        }
        if (namedSection != null) {
            // магазин с именем: map: — его карта, пусто — карта, где стоит игрок / a named shop: map: — its map, empty — the player's map
            String mapName = namedSection.getString("map", "").isBlank() ? forcedMap : namedSection.getString("map", "");
            String group = mapName.isBlank() ? here : this.plugin.service().groups().resolve(mapName);
            if (group == null) {
                group = here;
            }
            if (mapName.isBlank() && this.mapDisabled(group)) {
                this.send(player, "shop-not-here", "%map%", this.plugin.groupDisplayName(group, player));
                return;
            }
            shop = new Shop(namedSection.getName(), namedSection, group, true);
        } else {
            String group;
            if (target != null && !target.isBlank()) {
                group = this.plugin.service().groups().resolve(target.trim());
                if (group == null) {
                    this.send(player, "unknown-map", "%input%", target, "%maps%", String.join(", ", this.shopTargets(player)));
                    return;
                }
            } else {
                group = here;
            }
            shop = this.shopFor(group);
            if (shop == null && this.plugin.noIncome(this.plugin.service().currencyManager().primary(), group)) {
                this.maps(player, null); // хаб: сначала карта, куда придёт покупка / the hub: first the map the purchase goes to
                return;
            }
            if (shop == null) {
                this.send(player, "shop-not-here", "%map%", this.plugin.groupDisplayName(group, player));
                return;
            }
        }
        // право на весь магазин / a permission for the whole shop
        String permission = shop.section().getString("permission", "");
        if (!permission.isBlank() && !player.hasPermission(permission)) {
            this.send(player, "shop-no-access", "%rank%", this.rankName(shop.section().getString("permission-name", ""), permission, player));
            return;
        }
        List<Offer> offers = this.offers(shop);
        if (offers.isEmpty() && shop.section().isSet("feature")) { // «Предметы для боя» здесь не работают / battle items don't work here
            this.send(player, "shop-not-here", "%map%", this.plugin.groupDisplayName(shop.group(), player));
            return;
        }
        java.util.UUID uuid = player.getUniqueId();
        // что уже куплено (once) — из базы, в фоне / what was bought (once) — from the database, in the background
        this.plugin.tasks().async(() -> {
            java.util.Set<String> bought = new java.util.HashSet<>();
            Map<String, Integer> left = new java.util.HashMap<>();
            for (Offer offer : offers) {
                if (offer.once() && this.data(uuid, onceKey(shop, offer)) != null) {
                    bought.add(offer.id());
                }
                if (offer.stock() > 0) {
                    left.put(offer.id(), Math.max(0, offer.stock() - this.soldCount(shop, offer)));
                }
            }
            this.plugin.tasks().player(player, () -> this.show(player, shop, offers, bought, left));
        });
    }

    /** Цена; 0 — «бесплатно». / The price; 0 — "free". */
    private String priceText(Player player, Currency currency, BigDecimal price) {
        return price.signum() > 0 ? currency.format(price) : this.plugin.lang().get(player, "shop-free");
    }

    // ------------------------------------------------------------------ 1.5.7: the hub: whose shop

    /**
     * Ключи и наборы из хаба: выбрать карту, куда придёт товар. На карте с магазином и на сервере с одной картой — сразу он.
     * Keys and sets from the hub: choose the map the goods go to. On a map with a shop, or with a single map — that shop at once.
     */
    static final String CHOOSE_FRAME = "LIME_STAINED_GLASS_PANE";

    private void maps(Player player, List<String> only) {
        String here = this.plugin.service().groupOf(player.getUniqueId());
        List<String> all = only != null ? only : this.shopFor(here) != null ? List.of(here) : this.realMaps().stream().filter(group -> this.shopFor(group) != null)
                .filter(group -> !this.plugin.noIncome(this.plugin.service().currencyManager().primary(), group)).toList();
        if (all.isEmpty()) {
            this.send(player, "shop-not-here", "%map%", this.plugin.groupDisplayName(here, player));
            return;
        }
        if (all.size() == 1) {
            this.open(player, all.get(0));
            return;
        }
        Map<String, List<String>> families = new LinkedHashMap<>();
        all.forEach(group -> families.computeIfAbsent(only != null ? group : PrivatWindow.family(group), key -> new ArrayList<>()).add(group));
        List<List<String>> shown = families.values().stream().limit(28).toList();
        int rows = Math.max(3, Math.min(6, (shown.size() + 6) / 7 + 2));
        // 1.5.8: свой вид окна — раздел choose; не записан — прежняя салатовая рамка / the window's own look is the choose section; not written — the former lime frame
        ConfigurationSection choose = this.shop.getConfigurationSection("choose");
        ConfigurationSection look = PrivatWindow.look(choose);
        if (choose == null || !choose.isSet("frame")) {
            look.set("shop.frame", CHOOSE_FRAME);
        }
        String own = choose == null ? "" : choose.getString("title", "");
        Menu menu = new Menu(rows, PrivatWindow.tint(own == null || own.isBlank() ? this.plugin.lang().get(player, "shop-maps-title") : Menu.fit(this.localize(own, player)), choose == null ? "" : choose.getString("title-color", "")));
        Map<List<String>, Integer> places = PrivatWindow.places(shown, one -> -1, rows, true);
        PrivatWindow.decorate(this.plugin, player, menu, look, rows, new java.util.HashSet<>(places.values()));
        places.forEach((one, slot) -> {
            String name = Text.strip(Text.color(this.plugin.groupDisplayName(one.get(0), player)));
            name = one.size() > 1 ? PrivatWindow.familyTitle(name) : name;
            List<String> lore = List.of(this.plugin.lang().get(player, "shop-maps-lore", "%map%", name).split("\n"));
            menu.set(slot, Menu.item(this.plugin.extras().customMenus().mapIcon(MapPick.shortName(one.get(0)), Material.TRIPWIRE_HOOK), Text.color("&e&l") + name, lore), click -> {
                if (one.size() > 1) {
                    this.maps(click.player(), one);
                } else {
                    this.plugin.extras().mainMenu().cameFrom(click.player(), "act:shop:maps"); // «Назад» — сюда / Back leads here
                    this.open(click.player(), one.get(0));
                }
            });
        });
        PrivatWindow.leave(this.plugin, player, menu, rows, new java.util.HashSet<>(places.values()), null);
        menu.open(player);
    }

    /** Название привилегии для «Только для …»: permission-name или хвост права (group.vip → vip). / The rank name. */
    String rankName(String name, String permission, Player player) {
        if (name != null && !name.isBlank()) {
            return this.localize(name, player);
        }
        int dot = permission.lastIndexOf('.');
        return dot >= 0 ? permission.substring(dot + 1) : permission;
    }

    /** Скидка игрока в процентах: самая большая из тех, на которые у него есть право. / The player's best discount %. */
    static int discount(Player player, Map<String, Integer> discounts) {
        int best = 0;
        for (Map.Entry<String, Integer> entry : discounts.entrySet()) {
            if (entry.getValue() > best && player.hasPermission(entry.getKey())) {
                best = entry.getValue();
            }
        }
        return best;
    }

    static BigDecimal discounted(Currency currency, BigDecimal price, int percent) {
        if (percent <= 0) {
            return price;
        }
        return currency.scale(price.multiply(BigDecimal.valueOf(100 - percent)).divide(BigDecimal.valueOf(100), 8, java.math.RoundingMode.HALF_UP));
    }

    /** Сколько продано товара с лимитом (stock). / How many of a stock-limited item were sold. */
    int soldCount(Shop shop, Offer offer) {
        try {
            String raw = this.storage().getMeta(stockKey(shop, offer));
            return raw == null ? 0 : (int) number(raw, 0);
        } catch (java.sql.SQLException exception) {
            return 0;
        }
    }

    /**
     * Лучшая скидка товара для игрока: скидка по правам, акция (sale, пока идёт), товар дня, ивент. Берётся самая большая.
     * The best discount for a player: rank discount, a running sale, the item of the day, an event. The biggest counts.
     */
    int bestDiscount(Player player, Shop shop, Offer offer, String deal) {
        int percent = discount(player, offer.discounts());
        if (offer.salePercent() > 0 && (offer.saleUntil() == 0 || offer.saleUntil() > System.currentTimeMillis())) {
            percent = Math.max(percent, offer.salePercent());
        }
        if (offer.id().equals(deal)) {
            percent = Math.max(percent, shop.section().getInt("daily-deal.percent", 0));
        }
        if (this.plugin.extras().events() != null) {
            percent = Math.max(percent, this.plugin.extras().events().shopDiscount(shop.group()));
        }
        return Math.max(0, Math.min(100, percent));
    }

    private void show(Player player, Shop shop, List<Offer> offers, java.util.Set<String> bought, Map<String, Integer> left) {
        String deal = dealOfDay(shop, offers);
        if (!player.isOnline()) {
            return;
        }
        String mapName = this.plugin.groupDisplayName(shop.group(), player);
        int rows = Math.max(1, Math.min(6, shop.section().getInt("rows", 3)));
        String title = shop.section().getString("title", "{t:shop-title-map}");
        // старый файл: «Донат-магазин» → «Донат-магазин · карта» / an old file: the title gets the map name too
        if (shop.legacy() && (title.equals("{t:shop-title}") || !title.contains("%map%"))) {
            title = title.equals("{t:shop-title}") ? "{t:shop-title-map}" : title + " &8· %map%";
        }
        // hide-locked: true — товары без права не показываются / items the player can't buy are not shown
        boolean hideLocked = shop.section().getBoolean("hide-locked", false);
        java.util.Set<Integer> used = new java.util.HashSet<>();
        Menu menu = new Menu(rows, PrivatWindow.tint(this.localize(title, player).replace("%map%", Text.color(mapName)), shop.section().getString("title-color", "")));
        for (Offer offer : offers) {
            boolean locked = !offer.permission().isBlank() && !player.hasPermission(offer.permission());
            if (locked && hideLocked) {
                continue;
            }
            boolean owned = !offer.ownedPermission().isBlank() && player.hasPermission(offer.ownedPermission());
            boolean done = bought.contains(offer.id());
            Currency currency = this.currency(offer.currency().isBlank() ? null : offer.currency());
            int percent = this.bestDiscount(player, shop, offer, deal);
            Integer stockLeft = left.get(offer.id());
            boolean soldOut = stockLeft != null && stockLeft <= 0;
            BigDecimal price = discounted(currency, offer.price(), percent);
            String priceText = percent > 0
                    ? this.plugin.lang().get(player, "shop-price-discount", "%old%", currency.format(offer.price()), "%price%", currency.format(price),
                            "%percent%", String.valueOf(percent))
                    : this.priceText(player, currency, price);
            List<String> lore = new ArrayList<>();
            for (String line : offer.lore()) {
                for (String part : this.localize(line.replace("%price%", priceText).replace("%map%", mapName), player).split("\n", -1)) {
                    lore.add(part);
                }
            }
            String rank = this.rankName(offer.permissionName(), offer.permission(), player);
            // акции: товар дня, срок акции, остаток / promotions: item of the day, sale end, stock left
            if (offer.id().equals(deal)) {
                lore.add(this.plugin.lang().get(player, "shop-deal-lore", "%percent%", String.valueOf(shop.section().getInt("daily-deal.percent", 0))));
            }
            if (offer.salePercent() > 0 && offer.saleUntil() > System.currentTimeMillis()) {
                lore.add(this.plugin.lang().get(player, "shop-sale-lore", "%percent%", String.valueOf(offer.salePercent()),
                        "%time%", duration(offer.saleUntil() - System.currentTimeMillis())));
            }
            if (stockLeft != null) {
                lore.add(this.plugin.lang().get(player, soldOut ? "shop-sold-out" : "shop-stock-lore", "%left%", String.valueOf(stockLeft),
                        "%total%", String.valueOf(offer.stock())));
            }
            if (locked) {
                lore.add(this.plugin.lang().get(player, "shop-locked-lore", "%rank%", rank));
            } else if (owned) {
                lore.add(this.plugin.lang().get(player, "shop-owned-lore"));
            } else if (done) {
                lore.add(this.plugin.lang().get(player, "shop-bought-lore"));
            }
            Gifts gifts = this.plugin.extras().gifts();
            boolean gift = !soldOut && !locked && price.signum() > 0 && gifts.allowed(offer.id()); // бесплатное не дарят / free goods are not gifts
            if (gift) {
                lore.add(this.plugin.lang().get(player, "gift-lore"));
            }
            String door = shop.section().getString("items." + offer.id() + ".open", ""); // 1.6.0: кнопка в другой магазин с именем / a button to another named shop
            String action = shop.section().getString("items." + offer.id() + ".action", ""); // 1.6.0: кнопка-действие, как в меню / an action button, as in menus
            menu.set(offer.slot(), Menu.item(offer.icon(), this.localize(offer.name(), player), lore), click -> {
                if (!action.isBlank()) {
                    this.plugin.extras().mainMenu().cameFrom(click.player(), "act:shop:" + (shop.named() ? shop.key() + ":" : "") + MapPick.shortName(shop.group()));
                    Actions.run(this.plugin, click.player(), action);
                    return;
                }
                if (!door.isBlank()) {
                    this.plugin.extras().mainMenu().cameFrom(click.player(), "act:shop:" + MapPick.shortName(shop.group()));
                    this.open(click.player(), door + ":" + MapPick.shortName(shop.group()));
                    return;
                }
                if (gift && click.right()) {
                    gifts.choose(click.player(), shop, offer, price, 0);
                    return;
                }
                if (soldOut) {
                    this.send(click.player(), "shop-sold-out-msg");
                } else if (locked) {
                    this.send(click.player(), "shop-item-locked", "%rank%", rank);
                } else if (owned) {
                    this.send(click.player(), "shop-owned");
                } else if (done) {
                    this.send(click.player(), "shop-once");
                } else {
                    this.buy(click.player(), shop, offer, price);
                }
            });
            used.add(offer.slot());
        }
        PrivatWindow.decorate(this.plugin, player, menu, PrivatWindow.look(shop.section()), rows, used);
        menu.open(player);
    }

    void buy(Player player, Shop shop, Offer offer, BigDecimal price) {
        if (!offer.permission().isBlank() && !player.hasPermission(offer.permission())) {
            this.send(player, "no-permission");
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        Currency currency = this.currency(offer.currency().isBlank() ? null : offer.currency());
        String description = this.plugin.lang().get(player, price.signum() > 0 ? "shop-confirm" : "shop-confirm-free", "%item%", this.localize(offer.name(), player), "%price%", this.priceText(player, currency, price));
        player.closeInventory();
        // 1.5.1: рядом с «да» — кнопка «Подарить другу» / next to "yes" — the "Give to a friend" button
        Gifts gifts = this.plugin.extras().gifts();
        ConfirmMenu.open(this.plugin, player, description, () -> this.plugin.tasks().async(() -> this.pay(player, shop, offer, currency, price)),
                price.signum() > 0 && gifts.allowed(offer.id()) ? () -> this.plugin.tasks().player(player, () -> gifts.choose(player, shop, offer, price, 0)) : null);
    }

    /**
     * Ключ «куплено один раз»: в старом файле общий, в магазинах карт — свой у каждой карты, у магазина с именем — по имени.
     * The "bought once" key: common in an old file, per map in map shops, by name in named shops.
     */
    static String onceKey(Shop shop, Offer offer) {
        if (shop.legacy()) {
            return "shop:" + offer.id();
        }
        return "shop:" + (shop.named() ? "@" + shop.key() : shop.group()).toLowerCase(Locale.ROOT) + ":" + offer.id();
    }

    /** Занять одну штуку; false — раскупили. Верно и для сети серверов. / Take one unit; false — sold out. Correct for a network too. */
    boolean takeStock(Shop shop, Offer offer) {
        try {
            if (this.storage().addMeta(stockKey(shop, offer), BigDecimal.ONE).longValue() <= offer.stock()) {
                return true;
            }
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning("shop stock: " + exception.getMessage());
            return false;
        }
        this.returnStock(shop, offer);
        return false;
    }

    void returnStock(Shop shop, Offer offer) {
        try {
            this.storage().addMeta(stockKey(shop, offer), BigDecimal.ONE.negate());
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning("shop stock: " + exception.getMessage());
        }
    }

    void pay(Player player, Shop shop, Offer offer, Currency currency, BigDecimal price) {
        String once = onceKey(shop, offer);
        if (offer.once() && this.data(player.getUniqueId(), once) != null) {
            this.send(player, "shop-once");
            return;
        }
        // лимит штук на весь сервер: занять одну до оплаты / a server-wide stock: take one before paying
        if (offer.stock() > 0) {
            if (!this.takeStock(shop, offer)) {
                this.send(player, "shop-sold-out-msg");
                return;
            }
        }
        // деньги — на карте магазина (для общей валюты это всё равно один баланс) / money on the shop's map
        String group = currency.storageGroup(shop.group());
        if (price.signum() > 0 && !this.accounts().withdraw(player.getUniqueId(), currency, group, price, TxType.SHOP_BUY, player.getName(), null, "shop " + offer.id()).success()) {
            if (offer.stock() > 0) {
                this.returnStock(shop, offer); // вернуть штуку / give the unit back
            }
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group)));
            return;
        }
        UsageStats.touch("Donation shop");
        if (offer.once()) {
            this.data(player.getUniqueId(), once, String.valueOf(System.currentTimeMillis()));
        }
        if (price.signum() > 0) {
            this.treasury().collect("shop", currency, group, price, offer.id());
        }
        String name = player.getName();
        String item = this.localize(offer.name(), player);
        this.send(player, price.signum() > 0 ? "shop-bought" : "shop-taken", "%item%", item, "%price%", this.priceText(player, currency, price));
        this.plugin.audit(name + " bought " + offer.id() + " for " + price.toPlainString() + " " + currency.id() + " (" + shop.group() + ")");
        String here = this.plugin.service().groupOf(player.getUniqueId());
        if (offer.onMap() && !shop.group().equalsIgnoreCase(here)) {
            // игрок не на карте магазина (купил из хаба) — товар ждёт его там / not on the shop's map — the goods wait there
            this.addPending(player.getUniqueId(), shop.group(), offer.name(), offer.commands());
            this.send(player, "shop-pending", "%item%", item, "%map%", this.plugin.groupDisplayName(shop.group(), player));
            return;
        }
        this.run(name, player.getUniqueId(), offer.commands());
    }

    void run(String name, java.util.UUID uuid, List<String> commands) {
        ConsoleLine.run(this.plugin, commands, name, uuid);
    }

    // ------------------------------------------------------------------ waiting goods

    /**
     * Ожидающие товары: строки «карта TAB название TAB команда␟команда». Хранятся в базе, переживают перезапуск.
     * Waiting goods: lines "map TAB name TAB command␟command", kept in the database across restarts.
     */
    static String encode(String group, String name, List<String> commands) {
        return group + "\t" + name.replace("\t", " ").replace("\n", " ") + "\t" + String.join("\u001F", commands).replace("\n", " ");
    }

    static Map<String, List<String[]>> decode(String raw) {
        Map<String, List<String[]>> out = new LinkedHashMap<>();
        if (raw == null || raw.isBlank()) {
            return out;
        }
        for (String line : raw.split("\n")) {
            String[] parts = line.split("\t", 3);
            if (parts.length == 3) {
                out.computeIfAbsent(parts[0].toLowerCase(Locale.ROOT), key -> new ArrayList<>()).add(parts);
            }
        }
        return out;
    }

    private void addPending(java.util.UUID uuid, String group, String name, List<String> commands) {
        synchronized (this) {
            String raw = this.data(uuid, PENDING);
            String line = encode(group, name, commands);
            this.data(uuid, PENDING, raw == null || raw.isBlank() ? line : raw + "\n" + line);
        }
    }

    /** Выдать то, что ждёт игрока на карте, где он сейчас. / Give what waits for the player on the map they are on now. */
    private void deliver(Player player) {
        if (!this.enabled) {
            return;
        }
        java.util.UUID uuid = player.getUniqueId();
        String name = player.getName();
        String group = this.plugin.service().groupOf(uuid);
        this.plugin.tasks().async(() -> {
            List<String[]> ready;
            synchronized (this) {
                String raw = this.data(uuid, PENDING);
                if (raw == null || raw.isBlank()) {
                    return;
                }
                Map<String, List<String[]>> all = decode(raw);
                ready = all.remove(group.toLowerCase(Locale.ROOT));
                if (ready == null) {
                    return;
                }
                List<String> rest = new ArrayList<>();
                all.values().forEach(list -> list.forEach(parts -> rest.add(String.join("\t", parts))));
                this.data(uuid, PENDING, rest.isEmpty() ? "" : String.join("\n", rest));
            }
            for (String[] parts : ready) {
                this.run(name, uuid, List.of(parts[2].split("\u001F")));
                this.plugin.tasks().player(player, () -> this.send(player, "shop-delivered", "%item%", this.localize(parts[1], player),
                        "%map%", this.plugin.groupDisplayName(group, player)));
            }
        });
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().playerLater(player, () -> this.deliver(player), 40L);
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent event) {
        Player player = event.getPlayer();
        this.plugin.tasks().playerLater(player, () -> this.deliver(player), 20L);
    }
}

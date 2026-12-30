package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.config.WorldGroups;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Merchant;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * Свои торговцы без других плагинов: моб (житель любой профессии, странник, пиглин...) с голограммой над головой.
 * Режимы: shop — меню: покупает и продаёт за деньги (запас, пополнение, дневной лимит, плавающая цена, права);
 * merchant — окно жителя, обмен вещь на вещь (и на монеты IB Economy); action — «служащий»: банкир, меняла, риелтор...
 * Own traders without other plugins: a mob (a villager of any profession, wandering trader, piglin...) with a hologram.
 * Modes: shop — a menu that buys and sells for money (stock, restock, daily limit, floating price, permissions);
 * merchant — the villager trade window, item for item (and for IB Economy coins); action — a "clerk": banker, exchanger...
 */
public final class Traders extends Feature implements Listener {
    public static final List<String> MODES = List.of("shop", "merchant", "action");

    /** Товар меню. / A shop offer. */
    static final class Offer {
        ItemStack item;
        /** 1.5.5: предмет, которого нет в версии сервера: товар скрыт, но остаётся в файле. / An item this version doesn't have: hidden, but kept in the file. */
        String missing = "";
        int amount = 1;
        BigDecimal buy = BigDecimal.ZERO;
        BigDecimal sell = BigDecimal.ZERO;
        int stock = -1;
        int restockMinutes = 60;
        int dailyLimit;
        String permission = "";
        List<String> commands = new ArrayList<>();
        String name = "";
        double dropPercent;
        int dropStep = 64;
        double minPercent = 50;
        /** 1.4.5: цена продажи растёт, когда раскупают. / 1.4.5: the buy price rises when bought a lot. */
        double risePercent;
        int riseStep = 64;
        double maxPercent = 200;
    }

    /** Сделка окна жителя. / A trade-window recipe. */
    static final class Recipe {
        ItemStack result;
        /** 1.5.5: как у товара / as for an offer. */
        String missing = "";
        String cost1 = "";
        String cost2 = "";
        int maxUses;
    }

    /** Торговец. / A trader. */
    static final class Trader {
        String id;
        String name = "";
        Location location;
        String entity = "VILLAGER";
        String profession = "NONE";
        String villagerType = "PLAINS";
        boolean baby;
        boolean look = true;
        String mode = "shop";
        String action = "";
        String currency = "";
        boolean hologram = true;
        /** 1.5.2: без голограммы — и без имени над головой. / 1.5.2: no hologram — and no name above the head either. */
        boolean nameless;
        /** 1.5.6: только имя, но как в надписи: переливы, фон, стиль. / The name only, but as in the label: shimmer, background, style. */
        boolean titleOnly;
        /** 1.5.2: свой вид надписи: height, scale, text… / Own label look. */
        final Map<String, String> holo = new LinkedHashMap<>();
        /** 1.4.1: шаблон надписи ('' — общий traders.label-template); подсказка: '' — обычная, off, свой текст. */
        String label = "";
        String hint = "";
        List<String> subtitle = new ArrayList<>();
        List<Offer> offers = new ArrayList<>();
        List<Recipe> recipes = new ArrayList<>();
        /** 1.4.8: заготовка-магазин, на которую ссылается торговец ('' — свои товары). / The linked preset shop ('' — own offers). */
        String shop = "";
    }

    /** Состояние на сервере: сущности, запас, проданное. / Runtime state. */
    static final class State {
        LivingEntity entity;
        TextDisplay label;
        String applied;
        volatile boolean watched;
        final Map<Integer, Integer> stock = new ConcurrentHashMap<>();
        final Map<Integer, Long> restocked = new ConcurrentHashMap<>();
        final Map<Integer, Integer> sold = new ConcurrentHashMap<>();
        final Map<Integer, Integer> bought = new ConcurrentHashMap<>();
    }

    private final NamespacedKey key;
    /** Существа событий и курьера: их спавн тоже нельзя отменять. / Creatures of events and the courier: their spawn mustn't be cancelled either. */
    private final NamespacedKey eventKey;
    private final NamespacedKey courierKey;
    private final Map<String, Trader> traders = new LinkedHashMap<>();
    private final Map<String, State> states = new ConcurrentHashMap<>();
    private final Map<UUID, Boolean> sellMode = new ConcurrentHashMap<>();
    private final Map<UUID, Long> lastClick = new ConcurrentHashMap<>();
    private YamlConfiguration presets = new YamlConfiguration();
    private Tasks.Handle secondTask;
    private Tasks.Handle frameTask;
    private volatile long frame;
    private File file;
    private File templatesFile;
    /** 1.4.8: общие товары заготовок — один магазин на все NPC, кнопки и голограммы. / Shared preset offers — one shop for all. */
    private final Map<String, List<Offer>> shared = new ConcurrentHashMap<>();
    private final Map<String, String> sharedHash = new ConcurrentHashMap<>();
    /** 1.4.8: из какого своего меню открыли торговца — кнопка «Назад». / Which custom menu opened the trader — the "Back" button. */
    private final Map<UUID, String> returnTo = new ConcurrentHashMap<>();
    private final Map<UUID, String> pendingReturn = new ConcurrentHashMap<>();
    private File stateFile;
    private long lastHour;

    public Traders(IBEconomy plugin) {
        super(plugin);
        this.key = new NamespacedKey(plugin, "trader");
        this.eventKey = new NamespacedKey(plugin, "map_event");
        this.courierKey = new NamespacedKey(plugin, "courier");
    }

    @Override
    protected String path() {
        return "traders";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    // ------------------------------------------------------------------ loading and saving

    @Override
    protected void reloaded() {
        this.file = this.plugin.file("traders.yml");
        this.templatesFile = this.plugin.file("traders-templates.yml");
        this.stateFile = this.plugin.file("traders-state.yml");
        this.despawnAll();
        this.migrate();
        if (!this.templatesFile.isFile() && this.plugin.getResource("traders-templates.yml") != null) {
            this.plugin.saveFile("traders-templates.yml");
        }
        // новые заготовки из плагина (1.4.0: аукционист, почтальон…) дописываются в файл админа, его правки не трогаются
        // new presets from the plugin (1.4.0: auctioneer, postman…) are added to the admin's file, edits stay
        if (this.templatesFile.isFile()) {
            try (var stream = this.plugin.getResource("traders-templates.yml")) {
                if (stream != null && Holograms.appendMissingEntries(this.templatesFile,
                        new java.io.BufferedReader(new java.io.InputStreamReader(stream, java.nio.charset.StandardCharsets.UTF_8)).lines().toList(), "presets")) {
                    this.plugin.getLogger().info("New trader presets were added to traders-templates.yml");
                }
            } catch (java.io.IOException exception) {
                this.plugin.getLogger().warning("traders-templates.yml: " + exception.getMessage());
            }
        }
        if (!this.file.isFile() && this.plugin.getResource("traders.yml") != null) {
            this.plugin.saveFile("traders.yml");
        }
        this.reprice148();
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file);
        YamlConfiguration builtIn = this.resource("traders-templates.yml");
        YamlConfiguration own = YamlConfiguration.loadConfiguration(this.templatesFile);
        this.presets = new YamlConfiguration();
        for (YamlConfiguration source : List.of(builtIn, own)) {
            ConfigurationSection section = source.getConfigurationSection("presets");
            if (section != null) {
                for (String id : section.getKeys(false)) {
                    this.presets.set(id.toLowerCase(Locale.ROOT), section.getConfigurationSection(id));
                }
            }
        }
        this.shared.clear();
        this.sharedHash.clear();
        this.link148(yaml);
        synchronized (this.traders) {
            this.traders.clear();
            ConfigurationSection section = yaml.getConfigurationSection("traders");
            if (section != null) {
                for (String id : section.getKeys(false)) {
                    ConfigurationSection entry = section.getConfigurationSection(id);
                    World world = entry == null ? null : Bukkit.getWorld(entry.getString("world", ""));
                    if (world == null) {
                        continue;
                    }
                    Trader trader = this.read(id.toLowerCase(Locale.ROOT), entry);
                    trader.location = new Location(world, entry.getDouble("x"), entry.getDouble("y"), entry.getDouble("z"),
                            (float) entry.getDouble("yaw"), 0f);
                    this.traders.put(trader.id, trader);
                }
            }
        }
        this.loadState();
        if (this.secondTask != null) {
            this.secondTask.cancel();
            this.secondTask = null;
        }
        if (this.frameTask != null) {
            this.frameTask.cancel();
            this.frameTask = null;
        }
        if (this.enabled) {
            this.secondTask = this.plugin.tasks().asyncTimer(this::second, 40L, 20L);
            this.frameTask = this.plugin.tasks().globalTimer(this::frame, 43L, 3L);
        }
    }

    /** Файл из jar (пустой, если его нет). / A file from the jar (empty if missing). */
    /** 1.4.8: скупщики платят ×1.3 от цены /sell. / 1.4.8: buyers pay ×1.3 of the /sell price. */
    private static final double BUYBACK = 1.3;

    /**
     * 1.4.8, один раз (prices-version: 2): единая экономика — цены у всех заготовок и всех поставленных торговцев
     * пересчитываются от prices.yml: скупка = цена /sell × 1.3, продажа игроку — не дешевле цены /sell × 2.
     * Заготовки из плагина получают его новые товары целиком. Старые файлы сохраняются как *.before-1.4.8.
     * 1.4.8, once (prices-version: 2): one economy — prices of every preset and every placed trader are recalculated
     * from prices.yml: buy-back = /sell price × 1.3, sale to players — never below /sell price × 2.
     * Presets from the plugin get its new offers as a whole. The old files are kept as *.before-1.4.8.
     */
    private void reprice148() {
        YamlConfiguration bundledPrices = this.resource("prices.yml");
        ConfigurationSection defaults = bundledPrices.getConfigurationSection("default");
        if (defaults == null) {
            return;
        }
        Map<Material, Double> prices = new HashMap<>();
        for (String key : defaults.getKeys(false)) {
            Material material = Material.matchMaterial(key);
            if (material != null && defaults.getDouble(key) > 0) {
                prices.put(material, defaults.getDouble(key));
            }
        }
        YamlConfiguration bundled = this.resource("traders-templates.yml");
        int changed = 0;
        for (File target : List.of(this.templatesFile, this.file)) {
            if (!target.isFile()) {
                continue;
            }
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(target);
            if (yaml.getInt("prices-version", 1) >= 2) {
                continue;
            }
            boolean templates = target.equals(this.templatesFile);
            ConfigurationSection section = yaml.getConfigurationSection(templates ? "presets" : "traders");
            if (section != null) {
                for (String id : section.getKeys(false)) {
                    ConfigurationSection entry = section.getConfigurationSection(id);
                    if (entry == null || entry.getMapList("offers").isEmpty()) {
                        continue;
                    }
                    List<Map<?, ?>> own = bundled.getMapList("presets." + id + ".offers");
                    List<Map<?, ?>> offers = templates && !own.isEmpty() ? own : entry.getMapList("offers");
                    entry.set("offers", reprice(offers, prices));
                    changed++;
                }
            }
            yaml.set("prices-version", 2);
            try {
                java.nio.file.Files.copy(target.toPath(), this.plugin.file(target.getName() + ".before-1.4.8").toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                yaml.save(target);
            } catch (IOException exception) {
                this.plugin.getLogger().warning(target.getName() + ": " + exception.getMessage());
            }
        }
        if (changed > 0) {
            this.plugin.getLogger().info("Trader prices were recalculated from prices.yml for " + changed
                    + " presets and traders (buy-back = /sell price x 1.3). Old files: *.before-1.4.8");
        }
    }

    /**
     * 1.4.8, один раз (shops-version: 1): поставленные раньше NPC с теми же товарами, что у заготовки, привязываются к ней —
     * один общий магазин вместо копии. NPC со своими товарами остаются как есть.
     * 1.4.8, once (shops-version: 1): NPCs placed earlier with the same offers as a preset are linked to it — one shared shop
     * instead of a copy. NPCs with their own offers stay as they are.
     */
    private void link148(YamlConfiguration yaml) {
        if (yaml.getInt("shops-version", 0) >= 1) {
            return;
        }
        ConfigurationSection section = yaml.getConfigurationSection("traders");
        int linked = 0;
        if (section != null) {
            for (String id : section.getKeys(false)) {
                ConfigurationSection entry = section.getConfigurationSection(id);
                if (entry == null || !entry.getString("shop", "").isEmpty() || entry.getMapList("offers").isEmpty()) {
                    continue;
                }
                String mine = signature(entry.getMapList("offers"));
                String match = null;
                for (String preset : this.presets.getKeys(false)) {
                    ConfigurationSection candidate = this.presets.getConfigurationSection(preset);
                    if (candidate != null && "shop".equalsIgnoreCase(candidate.getString("mode", "shop"))
                            && !candidate.getMapList("offers").isEmpty() && mine.equals(signature(candidate.getMapList("offers")))) {
                        match = match == null ? preset : "";
                    }
                }
                if (match != null && !match.isEmpty()) {
                    entry.set("shop", match);
                    entry.set("offers", null);
                    linked++;
                }
            }
        }
        yaml.set("shops-version", 1);
        try {
            if (linked > 0) {
                java.nio.file.Files.copy(this.file.toPath(), this.plugin.file("traders.yml.before-shops").toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                this.plugin.getLogger().info(linked + " traders were linked to their presets: an NPC, a menu button and a hologram"
                        + " now open one shared shop (old file: traders.yml.before-shops)");
            }
            yaml.save(this.file);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("traders.yml: " + exception.getMessage());
        }
    }

    /** Состав товаров: предмет и количество по порядку. / The offers' items and amounts in order. */
    private static String signature(List<Map<?, ?>> offers) {
        StringBuilder text = new StringBuilder();
        for (Map<?, ?> offer : offers) {
            Object item = offer.get("item");
            Object amount = offer.get("amount");
            text.append(item instanceof String name ? name.toUpperCase(Locale.ROOT) : String.valueOf(item))
                    .append('x').append(amount == null ? "1" : String.valueOf(amount)).append(';');
        }
        return text.toString();
    }

    private static List<Map<String, Object>> reprice(List<Map<?, ?>> offers, Map<Material, Double> prices) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map<?, ?> map : offers) {
            Map<String, Object> offer = new LinkedHashMap<>();
            map.forEach((k, v) -> offer.put(String.valueOf(k), v));
            Material material = offer.get("item") instanceof String name ? Material.matchMaterial(name) : null;
            Double price = material == null ? null : prices.get(material);
            if (price != null && offer.get("commands") == null) {
                int amount = Math.max(1, offer.get("amount") instanceof Number number ? number.intValue() : 1);
                double value = price * amount;
                if (number(offer.get("sell")) > 0) {
                    offer.put("sell", Math.max(0.01, Math.round(value * BUYBACK * 100) / 100.0));
                }
                double buy = number(offer.get("buy"));
                if (buy > 0 && buy < value * 2) {
                    offer.put("buy", Math.ceil(value * 2 * 100) / 100.0);
                }
            }
            result.add(offer);
        }
        return result;
    }

    private static double number(Object value) {
        if (value instanceof Number number) {
            return number.doubleValue();
        }
        try {
            return value == null ? 0 : Double.parseDouble(String.valueOf(value));
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    private YamlConfiguration resource(String name) {
        YamlConfiguration yaml = new YamlConfiguration();
        try (var stream = this.plugin.getResource(name)) {
            if (stream != null) {
                yaml.loadFromString(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
            }
        } catch (IOException | org.bukkit.configuration.InvalidConfigurationException ignored) {
            // нет в jar / not in the jar
        }
        return yaml;
    }

    private static final java.util.regex.Pattern TOKEN = java.util.regex.Pattern.compile("\\{t:([a-z0-9_.-]+)}");

    /** {t:ключ} → текст из lang на нужном языке. / {t:key} → a lang text in the given language. */
    static String translate(String text, java.util.function.Function<String, String> lookup) {
        if (text == null || !text.contains("{t:")) {
            return text;
        }
        java.util.regex.Matcher matcher = TOKEN.matcher(text);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            matcher.appendReplacement(out, java.util.regex.Matcher.quoteReplacement(lookup.apply(matcher.group(1))));
        }
        matcher.appendTail(out);
        return out.toString();
    }

    /** Текст торговца на языке сервера (табличка, голограмма). / Trader text in the server language (name tag, hologram). */
    private String text(String text) {
        return this.text(text, this.plugin.lang().serverLanguage());
    }

    private String text(String text, String language) {
        String done = translate(text, key -> this.plugin.lang().raw(language, key));
        if (done == null || !done.contains("{map:")) {
            return done;
        }
        java.util.regex.Matcher map = MAP_NAME.matcher(done); // 1.6.0: {map:anarchy} — название карты / the map's name
        return map.replaceAll(one -> java.util.regex.Matcher.quoteReplacement(Text.strip(Text.color(this.plugin.groupDisplayNameIn(one.group(1), language)))));
    }

    private static final java.util.regex.Pattern MAP_NAME = java.util.regex.Pattern.compile("\\{map:([^}]+)}");

    /** Текст торговца на языке того, кто смотрит (меню, чат). / Trader text in the viewer's language (menus, chat). */
    String text(String text, CommandSender viewer) {
        return this.text(text, this.plugin.lang().languageOf(viewer));
    }

    /**
     * 1.3.1: заготовки переехали из traders.yml в traders-templates.yml. Старый traders.yml делится на два файла
     * один раз: поставленные торговцы остаются в traders.yml, изменённые и свои заготовки уходят в traders-templates.yml,
     * копия старого файла сохраняется как traders.yml.1.3.0.bak.
     * 1.3.1: presets moved from traders.yml to traders-templates.yml. An old traders.yml is split once: placed traders
     * stay in traders.yml, changed and own presets go to traders-templates.yml, a copy of the old file is kept as
     * traders.yml.1.3.0.bak.
     */
    private void migrate() {
        if (!this.file.isFile()) {
            return;
        }
        YamlConfiguration old = YamlConfiguration.loadConfiguration(this.file);
        if (!old.contains("presets")) {
            return;
        }
        try {
            java.nio.file.Files.copy(this.file.toPath(), this.plugin.file("traders.yml.1.3.0.bak").toPath(),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            YamlConfiguration defaults = this.resource("traders-templates.yml");
            YamlConfiguration templates = this.templatesFile.isFile() ? YamlConfiguration.loadConfiguration(this.templatesFile)
                    : this.resource("traders-templates.yml");
            YamlConfiguration placed = this.resource("traders.yml");
            Map<String, java.util.Set<String>> known = new HashMap<>();
            ConfigurationSection ids = defaults.getConfigurationSection("presets");
            List<Map<String, String>> bundled = new ArrayList<>();
            for (String language : com.igrobar.ibeconomy.config.Lang.LANGUAGES) {
                bundled.add(com.igrobar.ibeconomy.config.Lang.defaults(language));
            }
            if (ids != null) {
                for (String id : ids.getKeys(false)) {
                    for (String key : List.of("trader-preset-" + id, "trader-sub-" + id)) {
                        java.util.Set<String> texts = known.computeIfAbsent(key, k -> new java.util.HashSet<>());
                        for (int i = 0; i < bundled.size(); i++) {
                            String text = bundled.get(i).get(key);
                            if (text != null) {
                                texts.add(text);
                            }
                            texts.add(this.plugin.lang().raw(com.igrobar.ibeconomy.config.Lang.LANGUAGES.get(i), key));
                        }
                    }
                }
            }
            Map<String, String> english = bundled.get(0);
            int[] moved = split(old, defaults, templates, placed, known, key -> english.getOrDefault(key, key));
            templates.save(this.templatesFile);
            placed.save(this.file);
            this.plugin.getLogger().info("traders.yml split: " + moved[0] + " traders stay in traders.yml, " + moved[1]
                    + " own or changed presets moved to traders-templates.yml (old file: traders.yml.1.3.0.bak)");
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not split traders.yml: " + exception.getMessage());
        }
    }

    /**
     * Разделить старый traders.yml (для тестов без сервера). / Split an old traders.yml (testable without a server).
     * @param known ключ → все его тексты на всех языках / key → all its texts in every language
     * @param english ключ → английский текст 1.3.0 / key → the 1.3.0 English text
     * @return {торговцев, заготовок перенесено} / {traders, presets moved}
     */
    static int[] split(YamlConfiguration old, YamlConfiguration defaults, YamlConfiguration templates, YamlConfiguration placed,
            Map<String, java.util.Set<String>> known, java.util.function.Function<String, String> english) {
        int presetsMoved = 0;
        ConfigurationSection oldPresets = old.getConfigurationSection("presets");
        if (oldPresets != null) {
            for (String id : oldPresets.getKeys(false)) {
                ConfigurationSection mine = oldPresets.getConfigurationSection(id);
                if (mine == null) {
                    continue;
                }
                ConfigurationSection base = defaults.getConfigurationSection("presets." + id);
                if (base == null) {
                    templates.set("presets." + id, mine); // своя заготовка — как есть / an own preset — as it is
                    presetsMoved++;
                    continue;
                }
                // встроенная заготовка: название и подпись теперь из lang (ключи), а свой текст этой заготовки
                // запоминается, чтобы узнать по нему поставленных из неё торговцев
                // a built-in preset: name and subtitle now come from lang (keys); its own text is remembered
                // to recognise traders placed from it
                known.computeIfAbsent("trader-preset-" + id, k -> new java.util.HashSet<>()).add(mine.getString("name", ""));
                for (String line : mine.getStringList("subtitle")) {
                    known.computeIfAbsent("trader-sub-" + id, k -> new java.util.HashSet<>()).add(line);
                }
                YamlConfiguration kept = new YamlConfiguration();
                for (String key : mine.getKeys(false)) {
                    kept.set(key, mine.get(key));
                }
                kept.set("name", "{t:trader-preset-" + id + "}");
                kept.set("subtitle", List.of("{t:trader-sub-" + id + "}"));
                if (canon(kept).equals(canon(base))) {
                    continue; // товары не менялись — берётся новая / goods unchanged — the new one is used
                }
                templates.set("presets." + id, kept); // свои цены и товары остаются / own prices and goods stay
                presetsMoved++;
            }
        }
        int tradersMoved = 0;
        ConfigurationSection oldTraders = old.getConfigurationSection("traders");
        if (oldTraders != null) {
            for (String id : oldTraders.getKeys(false)) {
                ConfigurationSection trader = oldTraders.getConfigurationSection(id);
                if (trader == null) {
                    continue;
                }
                placed.set("traders." + id, trader);
                // торговец из встроенной заготовки — название и подпись принудительно ключами (переводятся);
                // место, моб, товары и остальное не трогаем. Свой торговец (не из заготовки) остаётся как есть.
                // a trader from a built-in preset gets key name and subtitle (translated) by force;
                // position, mob, goods and the rest stay. An own trader (not from a preset) stays as it is.
                String preset = keyOf(known, "trader-preset-", trader.getString("name", ""));
                preset = preset != null ? preset.substring("trader-preset-".length()) : presetOf(trader, oldPresets, defaults);
                if (preset != null) {
                    placed.set("traders." + id + ".name", "{t:trader-preset-" + preset + "}");
                    placed.set("traders." + id + ".subtitle", List.of("{t:trader-sub-" + preset + "}"));
                } else {
                    List<String> subtitle = trader.getStringList("subtitle");
                    if (subtitle.size() == 1) {
                        String subKey = keyOf(known, "trader-sub-", subtitle.get(0));
                        if (subKey != null) {
                            placed.set("traders." + id + ".subtitle", List.of("{t:" + subKey + "}"));
                        }
                    }
                }
                tradersMoved++;
            }
        }
        return new int[] {tradersMoved, presetsMoved};
    }

    /** Из какой встроенной заготовки поставлен торговец (режим, действие, товары). / Which built-in preset a trader came from. */
    private static String presetOf(ConfigurationSection trader, ConfigurationSection oldPresets, YamlConfiguration defaults) {
        ConfigurationSection builtIn = defaults.getConfigurationSection("presets");
        if (builtIn == null) {
            return null;
        }
        for (String id : builtIn.getKeys(false)) {
            List<ConfigurationSection> candidates = new ArrayList<>();
            candidates.add(builtIn.getConfigurationSection(id));
            if (oldPresets != null && oldPresets.getConfigurationSection(id) != null) {
                candidates.add(oldPresets.getConfigurationSection(id));
            }
            for (ConfigurationSection preset : candidates) {
                if (preset == null) {
                    continue;
                }
                boolean same = preset.getString("mode", "shop").equalsIgnoreCase(trader.getString("mode", "shop"))
                        && preset.getString("action", "").equalsIgnoreCase(trader.getString("action", ""))
                        && preset.getString("entity", "VILLAGER").equalsIgnoreCase(trader.getString("entity", "VILLAGER"))
                        && canon(preset.get("offers")).equals(canon(trader.get("offers")))
                        && canon(preset.get("trades")).equals(canon(trader.get("trades")));
                if (same) {
                    return id;
                }
            }
        }
        return null;
    }

    private static String keyOf(Map<String, java.util.Set<String>> known, String prefix, String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        String wanted = plainText(text);
        for (Map.Entry<String, java.util.Set<String>> entry : known.entrySet()) {
            if (!entry.getKey().startsWith(prefix)) {
                continue;
            }
            for (String each : entry.getValue()) {
                if (each != null && !each.isBlank() && plainText(each).equals(wanted)) {
                    return entry.getKey();
                }
            }
        }
        return null;
    }

    /** Текст без цветов, пробелов по краям и регистра. / Text without colours, outer spaces and case. */
    private static String plainText(String text) {
        return text.replaceAll("(?i)[&§]x([&§][0-9a-f]){6}|[&§]#[0-9a-f]{6}|[&§][0-9a-fk-or]", "").trim().toLowerCase(Locale.ROOT);
    }

    /** Значение в одном виде для сравнения. / A value in one shape for comparison. */
    private static Object canon(Object value) {
        if (value instanceof ConfigurationSection section) {
            Map<String, Object> map = new java.util.TreeMap<>();
            for (String key : section.getKeys(false)) {
                map.put(key, canon(section.get(key)));
            }
            return map;
        }
        if (value instanceof Map<?, ?> source) {
            Map<String, Object> map = new java.util.TreeMap<>();
            source.forEach((k, v) -> map.put(String.valueOf(k), canon(v)));
            return map;
        }
        if (value instanceof List<?> list) {
            List<Object> out = new ArrayList<>();
            for (Object each : list) {
                out.add(canon(each));
            }
            return out;
        }
        return String.valueOf(value);
    }

    /** Торговец из раздела traders.yml (или из заготовки). / A trader from a traders.yml section (or a preset). */
    private Trader read(String id, ConfigurationSection entry) {
        Trader trader = new Trader();
        trader.id = id;
        trader.name = entry.getString("name", id);
        trader.entity = entry.getString("entity", "VILLAGER").toUpperCase(Locale.ROOT);
        trader.profession = entry.getString("profession", "NONE").toUpperCase(Locale.ROOT);
        trader.villagerType = entry.getString("villager-type", "PLAINS").toUpperCase(Locale.ROOT);
        trader.baby = entry.getBoolean("baby", false);
        trader.look = entry.getBoolean("look-at-players", this.config.getBoolean("look-at-players", true));
        trader.mode = entry.getString("mode", "shop").toLowerCase(Locale.ROOT);
        trader.action = entry.getString("action", "");
        trader.currency = entry.getString("currency", "");
        // true — надпись, false — только имя (как было раньше), none — ничего (1.5.2)
        // true — the label, false — the name only (as before), none — nothing (1.5.2)
        trader.nameless = "none".equalsIgnoreCase(entry.getString("hologram", ""));
        trader.hologram = !trader.nameless && entry.getBoolean("hologram", true);
        trader.titleOnly = "title".equalsIgnoreCase(entry.getString("hologram", "")); // 1.5.6: одно красивое имя / the styled name alone
        trader.holo.putAll(LabelLook.read(entry.getConfigurationSection("holo")));
        trader.subtitle = new ArrayList<>(entry.getStringList("subtitle"));
        trader.label = entry.getString("label", "");
        trader.hint = entry.getString("hint", "");
        for (Map<?, ?> map : entry.getMapList("offers")) {
            YamlConfiguration one = new YamlConfiguration();
            map.forEach((k, v) -> one.set(String.valueOf(k), v));
            Offer offer = new Offer();
            offer.item = this.item(one.get("item"));
            offer.amount = Math.max(1, one.getInt("amount", offer.item == null ? 1 : offer.item.getAmount()));
            offer.buy = nonNegative(one.getString("buy", "0"));
            offer.sell = nonNegative(one.getString("sell", "0"));
            offer.stock = one.getInt("stock", -1);
            offer.restockMinutes = Math.max(1, one.getInt("restock-minutes", 60));
            offer.dailyLimit = Math.max(0, one.getInt("daily-limit", 0));
            offer.permission = one.getString("permission", "");
            offer.commands = new ArrayList<>(one.getStringList("commands"));
            offer.name = one.getString("name", "");
            offer.dropPercent = Math.max(0, one.getDouble("price-drop-percent", 0));
            offer.dropStep = Math.max(1, one.getInt("price-drop-step", 64));
            offer.minPercent = Math.max(1, Math.min(100, one.getDouble("price-min-percent", 50)));
            offer.risePercent = Math.max(0, one.getDouble("price-rise-percent", 0));
            offer.riseStep = Math.max(1, one.getInt("price-rise-step", 64));
            offer.maxPercent = Math.max(100, one.getDouble("price-max-percent", 200));
            if (offer.item == null) {
                offer.missing = offer.commands.isEmpty() && Menu.missing(one.get("item")) ? one.getString("item", "") : "";
                offer.item = new ItemStack(Material.PAPER);
            }
            trader.offers.add(offer);
        }
        // 1.4.8: торговец из заготовки — товары общие с ней (без копий) / a preset trader — offers shared with the preset
        trader.shop = entry.getString("shop", "").toLowerCase(Locale.ROOT).trim();
        if (!trader.shop.isEmpty()) {
            List<Offer> base = this.sharedOffers(trader.shop);
            if (base != null) {
                trader.offers = base;
            } else {
                trader.shop = "";
            }
        }
        for (Map<?, ?> map : entry.getMapList("trades")) {
            YamlConfiguration one = new YamlConfiguration();
            map.forEach((k, v) -> one.set(String.valueOf(k), v));
            Recipe recipe = new Recipe();
            recipe.result = this.item(one.get("result"));
            recipe.cost1 = one.getString("cost", one.getString("cost1", ""));
            recipe.cost2 = one.getString("cost2", "");
            recipe.maxUses = Math.max(0, one.getInt("max-uses", 0));
            if (recipe.result == null && Menu.missing(one.get("result"))) {
                recipe.missing = one.getString("result", "");
            }
            if ((recipe.result != null || !recipe.missing.isEmpty()) && !recipe.cost1.isBlank()) {
                trader.recipes.add(recipe);
            }
        }
        return trader;
    }

    /** Предмет: "DIAMOND", "DIAMOND:16" или сохранённый целиком (с названием, чарами). / An item: material, material:amount or a saved stack. */
    private ItemStack item(Object value) {
        if (value instanceof ItemStack stack) {
            return stack.clone();
        }
        if (value instanceof ConfigurationSection section) {
            ItemStack stack = section.getItemStack("stack");
            return stack == null ? null : stack.clone();
        }
        if (value instanceof Map<?, ?> map && map.containsKey("v") || value instanceof Map<?, ?> m2 && m2.containsKey("type")) {
            try {
                @SuppressWarnings("unchecked")
                Map<String, Object> raw = (Map<String, Object>) value;
                return ItemStack.deserialize(raw);
            } catch (RuntimeException exception) {
                return null;
            }
        }
        if (value == null) {
            return null;
        }
        String text = String.valueOf(value).trim();
        int amount = 1;
        int colon = text.lastIndexOf(':');
        if (colon > 0 && text.substring(colon + 1).matches("\\d+")) {
            amount = Integer.parseInt(text.substring(colon + 1));
            text = text.substring(0, colon);
        }
        Material material = Material.matchMaterial(text);
        return material == null || material.isAir() ? null : new ItemStack(material, Math.max(1, Math.min(material.getMaxStackSize(), amount)));
    }

    private static BigDecimal nonNegative(String text) {
        BigDecimal value = Money.parse(text);
        return value == null || value.signum() < 0 ? BigDecimal.ZERO : value;
    }

    private void write(ConfigurationSection section, Trader trader) {
        section.set("name", trader.name);
        if (trader.location != null) {
            section.set("world", trader.location.getWorld().getName());
            section.set("x", trader.location.getX());
            section.set("y", trader.location.getY());
            section.set("z", trader.location.getZ());
            section.set("yaw", trader.location.getYaw());
        }
        section.set("entity", trader.entity);
        section.set("profession", trader.profession);
        section.set("villager-type", trader.villagerType);
        section.set("baby", trader.baby);
        section.set("look-at-players", trader.look);
        section.set("mode", trader.mode);
        section.set("action", trader.action.isEmpty() ? null : trader.action);
        section.set("currency", trader.currency.isEmpty() ? null : trader.currency);
        section.set("hologram", trader.nameless ? "none" : trader.hologram && trader.titleOnly ? "title" : (Object) trader.hologram);
        section.set("holo", LabelLook.forFile(trader.holo));
        section.set("subtitle", trader.subtitle.isEmpty() ? null : new ArrayList<>(trader.subtitle));
        section.set("label", trader.label.isEmpty() ? null : trader.label);
        section.set("hint", trader.hint.isEmpty() ? null : trader.hint);
        section.set("shop", trader.shop.isEmpty() ? null : trader.shop);
        List<Map<String, Object>> offers = trader.shop.isEmpty() ? offerMaps(trader.offers) : List.of();
        section.set("offers", offers.isEmpty() ? null : offers);
        List<Map<String, Object>> trades = new ArrayList<>();
        for (Recipe recipe : trader.recipes) {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("result", !recipe.missing.isEmpty() ? recipe.missing : plain(recipe.result) ? recipe.result.getType().name() + ":" + recipe.result.getAmount() : recipe.result);
            map.put("cost", recipe.cost1);
            if (!recipe.cost2.isEmpty()) {
                map.put("cost2", recipe.cost2);
            }
            if (recipe.maxUses > 0) {
                map.put("max-uses", recipe.maxUses);
            }
            trades.add(map);
        }
        section.set("trades", trades.isEmpty() ? null : trades);
    }

    /** Товары в виде для файла. / Offers as written to a file. */
    private static List<Map<String, Object>> offerMaps(List<Offer> list) {
        List<Map<String, Object>> offers = new ArrayList<>();
        for (Offer offer : list) {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("item", !offer.missing.isEmpty() ? offer.missing : plain(offer.item) ? offer.item.getType().name() : offer.item);
            map.put("amount", offer.amount);
            map.put("buy", offer.buy.toPlainString());
            map.put("sell", offer.sell.toPlainString());
            if (offer.stock >= 0) {
                map.put("stock", offer.stock);
                map.put("restock-minutes", offer.restockMinutes);
            }
            if (offer.dailyLimit > 0) {
                map.put("daily-limit", offer.dailyLimit);
            }
            if (!offer.permission.isEmpty()) {
                map.put("permission", offer.permission);
            }
            if (!offer.commands.isEmpty()) {
                map.put("commands", offer.commands);
            }
            if (!offer.name.isEmpty()) {
                map.put("name", offer.name);
            }
            if (offer.dropPercent > 0) {
                map.put("price-drop-percent", offer.dropPercent);
                map.put("price-drop-step", offer.dropStep);
                map.put("price-min-percent", offer.minPercent);
            }
            if (offer.risePercent > 0) {
                map.put("price-rise-percent", offer.risePercent);
                map.put("price-rise-step", offer.riseStep);
                map.put("price-max-percent", offer.maxPercent);
            }
            offers.add(map);
        }
        return offers;
    }

    /** Простой предмет без названия и чар. / A plain item without a name or enchantments. */
    static boolean plain(ItemStack item) {
        if (item == null) {
            return true;
        }
        ItemMeta meta = item.getItemMeta();
        return meta == null || !meta.hasDisplayName() && !meta.hasLore() && !meta.hasEnchants() && !meta.hasCustomModelData();
    }

    private void save() {
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file);
        // торговцы миров, которые ещё не загружены, остаются в файле как есть
        // traders of worlds that are not loaded yet stay in the file as they are
        Map<String, ConfigurationSection> waiting = new LinkedHashMap<>();
        ConfigurationSection saved = yaml.getConfigurationSection("traders");
        if (saved != null) {
            for (String id : saved.getKeys(false)) {
                ConfigurationSection entry = saved.getConfigurationSection(id);
                if (entry != null && Bukkit.getWorld(entry.getString("world", "")) == null && this.get(id) == null) {
                    waiting.put(id, entry);
                }
            }
        }
        yaml.set("traders", null);
        waiting.forEach((id, entry) -> yaml.set("traders." + id, entry));
        synchronized (this.traders) {
            for (Trader trader : this.traders.values()) {
                this.write(yaml.createSection("traders." + trader.id), trader);
            }
        }
        try {
            yaml.save(this.file);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not save traders.yml: " + exception.getMessage());
        }
        // 1.4.8: правки товаров у NPC из заготовки — это правки общего магазина (traders-templates.yml)
        // 1.4.8: editing the offers of a preset NPC edits the shared shop (traders-templates.yml)
        YamlConfiguration templates = null;
        for (Map.Entry<String, List<Offer>> entry : this.shared.entrySet()) {
            List<Map<String, Object>> maps;
            synchronized (entry.getValue()) {
                maps = offerMaps(entry.getValue());
            }
            String hash = String.valueOf(maps);
            if (hash.equals(this.sharedHash.get(entry.getKey()))) {
                continue;
            }
            if (templates == null) {
                templates = YamlConfiguration.loadConfiguration(this.templatesFile);
            }
            templates.set("presets." + entry.getKey() + ".offers", maps);
            this.presets.set(entry.getKey() + ".offers", maps);
            this.sharedHash.put(entry.getKey(), hash);
        }
        if (templates != null) {
            try {
                templates.save(this.templatesFile);
            } catch (IOException exception) {
                this.plugin.getLogger().warning("Could not save traders-templates.yml: " + exception.getMessage());
            }
        }
    }

    private void loadState() {
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.stateFile);
        this.states.clear();
        for (String id : yaml.getKeys(false)) {
            ConfigurationSection section = yaml.getConfigurationSection(id);
            if (section == null) {
                continue;
            }
            State state = this.state(id);
            for (String key : section.getKeys(false)) {
                String[] parts = key.split("-", 2);
                if (parts.length < 2) {
                    continue;
                }
                int index = (int) number(parts[1], -1);
                switch (parts[0]) {
                    case "stock" -> state.stock.put(index, section.getInt(key));
                    case "restocked" -> state.restocked.put(index, section.getLong(key));
                    case "sold" -> state.sold.put(index, section.getInt(key));
                    case "bought" -> state.bought.put(index, section.getInt(key));
                    default -> {
                    }
                }
            }
        }
    }

    private void saveState() {
        YamlConfiguration yaml = new YamlConfiguration();
        for (Map.Entry<String, State> entry : this.states.entrySet()) {
            State state = entry.getValue();
            state.stock.forEach((i, v) -> yaml.set(entry.getKey() + ".stock-" + i, v));
            state.restocked.forEach((i, v) -> yaml.set(entry.getKey() + ".restocked-" + i, v));
            state.sold.forEach((i, v) -> yaml.set(entry.getKey() + ".sold-" + i, v));
            state.bought.forEach((i, v) -> yaml.set(entry.getKey() + ".bought-" + i, v));
        }
        try {
            yaml.save(this.stateFile);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not save traders-state.yml: " + exception.getMessage());
        }
    }

    private State state(String id) {
        return this.states.computeIfAbsent(id, key -> new State());
    }

    public List<String> ids() {
        synchronized (this.traders) {
            return new ArrayList<>(this.traders.keySet());
        }
    }

    Trader get(String id) {
        synchronized (this.traders) {
            return id == null ? null : this.traders.get(id.toLowerCase(Locale.ROOT));
        }
    }

    /** Имя торговца для кнопок-голограмм. / Trader name for hologram buttons. */
    public String displayName(String id) {
        return this.displayName(id, this.plugin.lang().serverLanguage());
    }

    String displayName(String id, String language) {
        Trader trader = this.get(id);
        if (trader == null && id != null && this.presets != null) {
            // 1.4.8: заготовка без NPC (trader:builder) — её название / a preset without an NPC — its name
            String name = this.presets.getString(id.toLowerCase(Locale.ROOT).replaceFirst("^preset:", "") + ".name");
            return name == null ? null : this.text(name, language);
        }
        return trader == null ? null : this.text(trader.name, language);
    }

    /** 1.5.0, редактор: товары торговца или заготовки (null — не магазин). / The editor: a trader's or preset's offers. */
    List<Offer> offersOf(String id, boolean preset) {
        if (preset) {
            return this.sharedOffers(id);
        }
        Trader trader = this.get(id);
        return trader == null || !trader.mode.equals("shop") ? null : trader.offers;
    }

    /** Название торговца или заготовки на языке игрока. / A trader's or preset's name in the player's language. */
    String nameIn(String id, boolean preset, Player viewer) {
        Trader trader = preset ? null : this.get(id);
        String name = preset ? this.presets.getString(id.toLowerCase(Locale.ROOT) + ".name", id) : trader == null ? id : trader.name;
        name = name == null || !preset ? name : name.replace("{map}", "{map:" + this.plugin.service().groupOf(viewer.getUniqueId()) + "}");
        name = com.igrobar.ibeconomy.util.Text.color(this.text(name == null || name.isBlank() ? id : name, viewer));
        return name.startsWith("\u00a7") ? name : "\u00a7e" + name;
    }

    /** 1.5.6: каким был торговец — для «Вернуть». / How a trader was — for undo. */
    private ConfigurationSection snapshot(Trader trader) {
        ConfigurationSection section = new YamlConfiguration().createSection("trader");
        this.write(section, trader);
        return section;
    }

    // ------------------------------------------------------------------ 1.5.7: copying a map

    /** Все торговцы мира; товары пишутся и у тех, кто торгует из заготовки: на другом сервере её может не быть. / Every trader of a world; offers are written for preset ones too: another server may lack the preset. */
    void copyOut(String world, ConfigurationSection into) {
        List<Trader> list;
        synchronized (this.traders) {
            list = this.traders.values().stream().filter(one -> one.location != null && one.location.getWorld().getName().equals(world)).toList();
        }
        for (Trader trader : list) {
            ConfigurationSection section = into.createSection(trader.id);
            this.write(section, trader);
            if (!trader.shop.isEmpty()) {
                section.set("offers", offerMaps(trader.offers));
            }
        }
    }

    /** Имя нового торговца; "" — такой здесь уже стоит. / The new trader's name; "" — it stands here already. */
    String copyIn(String name, ConfigurationSection section, World world) {
        Location at = new Location(world, section.getDouble("x"), section.getDouble("y"), section.getDouble("z"), (float) section.getDouble("yaw"), 0f);
        Trader trader;
        synchronized (this.traders) {
            if (this.traders.values().stream().anyMatch(one -> one.location != null && one.location.getWorld() == world && one.location.distanceSquared(at) < 0.04)) {
                return "";
            }
            String as = name;
            for (int number = 2; this.get(as) != null; number++) {
                as = name.replaceFirst("-\\d+$", "") + "-" + number;
            }
            trader = this.read(as, section);
            trader.location = at;
            this.traders.put(as, trader);
        }
        return trader.id;
    }

    void copyDone(java.util.Collection<String> gone) {
        for (String name : gone) {
            Trader now = this.get(name);
            if (now != null) {
                this.despawn(now);
                synchronized (this.traders) {
                    this.traders.remove(now.id);
                }
            }
        }
        this.save();
    }

    /** before = null — торговца не было. / before = null — there was no trader. */
    private void remember(CommandSender who, String what, String name, ConfigurationSection before) {
        this.plugin.extras().editor().undo().push(who, what, "trader", name, this.back(what, name, before), () -> {
            Trader present = this.get(name);
            return this.back("edit", name, present == null ? null : this.snapshot(present));
        });
    }

    private java.util.function.Supplier<String> back(String what, String name, ConfigurationSection before) {
        State kept = this.states.get(name);
        return () -> {
            Trader now = this.get(name);
            if (before == null) {
                this.delete(name);
                return name;
            }
            World world = Bukkit.getWorld(before.getString("world", ""));
            if (world == null) {
                return null;
            }
            String as = name;
            for (int number = 2; what.equals("delete") && this.get(as) != null; number++) {
                as = name + "-" + number;
            }
            Trader old = this.read(as, before);
            old.location = new Location(world, before.getDouble("x"), before.getDouble("y"), before.getDouble("z"), (float) before.getDouble("yaw"), 0f);
            if (now != null && as.equals(name)) {
                this.despawn(now);
                if (now.shop.equals(old.shop)) {
                    // товары правят отдельно — их не откатываем / goods are edited apart — they are not rolled back
                    old.offers = now.offers;
                    old.recipes = now.recipes;
                }
            }
            synchronized (this.traders) {
                this.traders.put(as, old);
            }
            if (kept != null && (now == null || !as.equals(name))) {
                // запас и дневные лимиты — как были / the stock and the daily limits as they were
                State state = this.state(as);
                state.stock.putAll(kept.stock);
                state.restocked.putAll(kept.restocked);
                state.sold.putAll(kept.sold);
                state.bought.putAll(kept.bought);
                this.saveState();
            }
            this.save();
            return as;
        };
    }

    boolean delete(CommandSender who, String id) {
        Trader trader = this.get(id);
        if (trader != null) {
            this.remember(who, "delete", trader.id, this.snapshot(trader));
        }
        return this.delete(id);
    }

    /** 1.5.6: одна настройка из редактора — то же, что /ibtrader set. / One setting from the editor — the same as /ibtrader set. */
    void change(Player player, Trader trader, String what, String value) {
        this.set(player, this.commandName("ibtrader"), new String[] {"set", trader.id, what, value});
    }

    /** 1.5.6: переставить туда, где стоит игрок. / Move to where the player stands. */
    void moveHere(Player player, Trader trader) {
        this.remember(player, "move", trader.id, this.snapshot(trader));
        this.despawn(trader);
        Location location = player.getLocation().clone();
        location.setPitch(0);
        trader.location = location;
        this.save();
    }

    /** 1.5.6: подпись из заготовки этого торговца, none — нет. / The subtitle of this trader's preset, none — there is none. */
    String presetSubtitle(Trader trader) {
        String preset = trader.shop.isEmpty() ? trader.id.replaceAll("-\\d+$", "") : trader.shop;
        List<String> lines = this.presets.getStringList(preset + ".subtitle");
        return lines.isEmpty() ? "none" : String.join("\\n", lines);
    }

    /** 1.5.6: режим и действие заготовки: {shop|action|merchant, действие}. / A preset's mode and action. */
    String[] presetKind(String id) {
        return new String[] {this.presets.getString(id + ".mode", "shop").toLowerCase(Locale.ROOT), this.presets.getString(id + ".action", "")};
    }

    /** 1.5.6: поставить заготовку там, где стоит игрок; имя свободное: farmer-1, farmer-2. / Place a preset where the player stands, under a free name. */
    void place(Player player, String preset, String map) {
        int number = 1;
        while (this.get(preset + "-" + number) != null) {
            number++;
        }
        List<String> args = new ArrayList<>(List.of("create", preset + "-" + number, preset));
        String[] kind = this.presetKind(preset);
        if (!map.isEmpty() && kind[0].equals("action") && Actions.withMap(kind[1], map) != null) {
            args.add(map);
        }
        this.handle(player, this.commandName("ibtrader"), args.toArray(new String[0]));
    }

    /** 1.6.0: житель с готовым действием точнее заготовки: arena:pvp-1. / A villager with an action more exact than the preset's: arena:pvp-1. */
    void place(Player player, String preset, String map, String action) {
        java.util.Set<String> before = new java.util.HashSet<>(this.ids());
        this.place(player, preset, map);
        this.ids().stream().filter(id -> !before.contains(id)).findFirst().map(this::get).filter(one -> !action.isEmpty()).ifPresent(one -> {
            one.action = action;
            this.save();
        });
    }

    /** 1.5.8: группы карт, где стоят жители с этим действием. / The map groups where villagers with this action stand. */
    java.util.Set<String> maps(String action) {
        java.util.Set<String> all = new java.util.HashSet<>();
        synchronized (this.traders) {
            for (Trader one : this.traders.values()) {
                if (one.mode.equals("action") && one.action.split(":", 2)[0].equalsIgnoreCase(action) && one.location != null && one.location.getWorld() != null) {
                    all.add(this.plugin.service().groups().groupOf(one.location.getWorld().getName()).toLowerCase(Locale.ROOT));
                }
            }
        }
        return all;
    }

    /** 1.5.4: убрать торговца с карты и из файла. / Remove a trader from the map and the file. */
    boolean delete(String id) {
        Trader trader = this.get(id);
        if (trader == null) {
            return false;
        }
        this.despawn(trader);
        synchronized (this.traders) {
            this.traders.remove(trader.id);
        }
        this.states.remove(trader.id);
        this.save();
        this.saveState();
        return true;
    }

    /** Товары изменены в редакторе: сохранить; removed — номера сдвинулись. / Offers were edited: save; removed — numbers shifted. */
    void edited(String id, boolean preset, boolean removed) {
        if (removed) {
            this.states.computeIfPresent(preset ? "preset-" + id.toLowerCase(Locale.ROOT) : id.toLowerCase(Locale.ROOT), (key, state) -> {
                state.stock.clear();
                state.restocked.clear();
                state.sold.clear();
                state.bought.clear();
                return state;
            });
        }
        this.save();
    }

    /** 1.5.7: заготовка меняет вещи на монеты плагина. / The preset trades for the plugin's coins. */
    boolean presetCoins(String id) {
        ConfigurationSection section = this.presets.getConfigurationSection(id.toLowerCase(Locale.ROOT));
        return section != null && usesCoins(this.read(id, section));
    }

    List<String> presetIds() {
        return new ArrayList<>(this.presets.getKeys(false));
    }

    // ------------------------------------------------------------------ entities

    private boolean loaded(Location location) {
        return location.getWorld() != null && location.getWorld().isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }

    /** Раз в секунду: пополнение запаса, кто рядом, сущности на месте. / Once a second: restock, who is near, entities. */
    private void second() {
        List<Trader> list;
        synchronized (this.traders) {
            list = new ArrayList<>(this.traders.values());
        }
        long now = System.currentTimeMillis();
        boolean hour = now / 3_600_000L != this.lastHour;
        if (hour) {
            this.lastHour = now / 3_600_000L;
        }
        boolean changed = false;
        // 1.4.8: общий магазин пополняется один раз, даже без NPC / a shared shop restocks once, even without an NPC
        Map<String, List<Offer>> shops = new LinkedHashMap<>();
        for (Trader trader : list) {
            shops.putIfAbsent(this.key(trader), trader.offers);
        }
        this.shared.forEach((preset, offers) -> shops.putIfAbsent("preset-" + preset, offers));
        for (Map.Entry<String, List<Offer>> shop : shops.entrySet()) {
            State state = this.state(shop.getKey());
            List<Offer> offersList = new ArrayList<>(shop.getValue());
            for (int i = 0; i < offersList.size(); i++) {
                Offer offer = offersList.get(i);
                if (offer.stock >= 0) {
                    long last = state.restocked.getOrDefault(i, 0L);
                    if (now - last >= offer.restockMinutes * 60_000L) {
                        state.stock.put(i, offer.stock);
                        state.restocked.put(i, now);
                        changed = true;
                    }
                }
                if (hour && offer.dropPercent > 0 && state.sold.getOrDefault(i, 0) > 0) {
                    // цены восстанавливаются каждый час / prices recover every hour
                    state.sold.put(i, Math.max(0, state.sold.get(i) - offer.dropStep));
                    changed = true;
                }
                if (hour && offer.risePercent > 0 && state.bought.getOrDefault(i, 0) > 0) {
                    state.bought.put(i, Math.max(0, state.bought.get(i) - offer.riseStep));
                    changed = true;
                }
            }
        }
        for (Trader trader : list) {
            State state = this.state(trader.id);
            boolean watched = false;
            for (Player player : Bukkit.getOnlinePlayers()) {
                Location at = player.getLocation();
                if (at.getWorld() != null && at.getWorld().equals(trader.location.getWorld()) && at.distanceSquared(trader.location) < 48 * 48) {
                    watched = true;
                    break;
                }
            }
            state.watched = watched;
            this.plugin.tasks().location(trader.location, () -> this.sync(trader, state));
        }
        if (changed) {
            this.saveState();
        }
    }

    private void frame() {
        this.frame++;
        List<Trader> list;
        synchronized (this.traders) {
            list = new ArrayList<>(this.traders.values());
        }
        for (Trader trader : list) {
            State state = this.states.get(trader.id);
            if (state != null && state.watched && this.labelled(trader) && this.config.getBoolean("animations", true)) {
                this.plugin.tasks().location(trader.location, () -> this.applyLabel(trader, state));
            }
        }
    }

    private void sync(Trader trader, State state) {
        if (!this.enabled || !this.loaded(trader.location)) {
            return;
        }
        synchronized (this.traders) {
            if (this.traders.get(trader.id) != trader) {
                return;
            }
        }
        HoloCare.heal(state.entity, "npc:" + trader.id);
        if (state.entity == null || !state.entity.isValid()) {
            state.entity = this.find(trader.location, trader.id, LivingEntity.class);
            if (state.entity == null) {
                state.entity = this.spawn(trader);
            }
        }
        if (state.entity == null) {
            return;
        }
        if (state.entity.getLocation().distanceSquared(trader.location) > 0.5) {
            state.entity.teleport(trader.location);
        }
        if (trader.look) {
            Player nearest = null;
            double best = 8 * 8;
            for (Player player : state.entity.getWorld().getPlayers()) {
                double distance = player.getLocation().distanceSquared(state.entity.getLocation());
                if (distance < best) {
                    best = distance;
                    nearest = player;
                }
            }
            if (nearest != null) {
                Location from = state.entity.getEyeLocation();
                Location to = nearest.getEyeLocation();
                double dx = to.getX() - from.getX();
                double dz = to.getZ() - from.getZ();
                double dy = to.getY() - from.getY();
                float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
                float pitch = (float) -Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));
                state.entity.setRotation(yaw, Math.max(-40, Math.min(40, pitch)));
            }
        }
        if (this.labelled(trader) && this.templateLabel(trader, state)) {
            // надпись по шаблону голограммы — простая не нужна / a label from a hologram template — no simple one
            if (state.label != null) {
                if (state.label.isValid()) {
                    state.label.remove();
                }
                state.label = null;
            }
        } else if (this.labelled(trader)) {
            Location at = LabelLook.shift(trader.location.clone().add(0, state.entity.getHeight() + 0.25, 0), trader.holo);
            if (state.label != null && state.label.isValid() && !at.getWorld().equals(state.label.getWorld())) {
                state.label.remove();
            }
            HoloCare.heal(state.label, "npc-label:" + trader.id);
            if (state.label == null || !state.label.isValid()) {
                state.label = this.find(trader.location, trader.id + "#label", TextDisplay.class);
            }
            if (state.label == null || !state.label.isValid()) {
                state.label = trader.location.getWorld().spawn(at, TextDisplay.class, spawned -> {
                    spawned.setPersistent(false);
                    spawned.setBillboard(Display.Billboard.CENTER);
                    spawned.setAlignment(TextDisplay.TextAlignment.CENTER);
                    spawned.setShadowed(true);
                    spawned.setDefaultBackground(false);
                    spawned.setBackgroundColor(Holograms.argb(this.config.getString("label-background", "#90101018")));
                    spawned.setLineWidth(220);
                    spawned.setText(" ");
                    LabelLook.apply(spawned, trader.holo);
                    spawned.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, trader.id + "#label");
                });
                state.applied = null;
            } else if (state.label.getLocation().distanceSquared(at) > 0.04) {
                state.label.teleport(at);
            }
            HoloCare.uncover(state.label);
            this.applyLabel(trader, state);
        } else if (state.label != null) {
            if (state.label.isValid()) {
                state.label.remove();
            }
            state.label = null;
        }
        if (!this.labelled(trader)) {
            this.dropTemplateLabel(trader.id);
        }
    }

    /** 1.5.2: traders.hologram: true — как у каждого торговца, name — у всех только имя, none — ни у кого ничего. / for every trader at once. */
    private boolean labelled(Trader trader) {
        return trader.hologram && this.allLabels().equals("true");
    }

    private boolean named(Trader trader) {
        return !this.labelled(trader) && !trader.nameless && !this.allLabels().equals("none");
    }

    private String allLabels() {
        String value = lower(this.config.getString("hologram", "true"));
        return value.equals("name") || value.equals("false") ? "name" : value.equals("none") || value.equals("off") ? "none" : "true";
    }

    /** Шаблон надписи торговца: свой или общий ('' — простая надпись). / The trader's label template: own or shared. */
    String labelTemplate(Trader trader) {
        if (!trader.label.isBlank()) {
            return trader.label.equalsIgnoreCase("none") || trader.label.equalsIgnoreCase("off") ? "" : trader.label;
        }
        return this.config.getString("label-template", "trader");
    }

    /** Надпись рисует шаблон голограммы: у неё есть стиль и фон. / The label is drawn by a hologram template: it has a style and a background. */
    boolean templated(Trader trader) {
        Holograms holograms = this.plugin.extras().holograms();
        return !this.labelTemplate(trader).isBlank() && holograms != null && holograms.hasTemplate(this.labelTemplate(trader)) && this.allLabels().equals("true");
    }

    /** Надпись по шаблону голограммы; false — шаблона нет или голограммы выключены. / A label from a hologram template. */
    private boolean templateLabel(Trader trader, State state) {
        String template = this.labelTemplate(trader);
        Holograms holograms = this.plugin.extras().holograms();
        if (template.isBlank() || holograms == null || state.entity == null) {
            this.dropTemplateLabel(trader.id);
            return false;
        }
        String language = this.plugin.lang().serverLanguage();
        String title = this.text(trader.name, language);
        List<String> sub = new ArrayList<>();
        for (String line : trader.subtitle) {
            sub.add(this.text(line, language));
        }
        Map<String, String> vars = new LinkedHashMap<>();
        // без переливов — имя своими цветами / no shimmer — the name in its own colours
        vars.put("trader-name-plain", "none".equalsIgnoreCase(trader.holo.get("title-style")) ? title : Text.strip(Text.color(title)));
        vars.put("trader-name", title);
        vars.put("trader-subtitle", trader.titleOnly ? "" : String.join("\n", sub));
        vars.put("trader-hint", trader.titleOnly ? "" : this.hintText(trader, language));
        vars.put("trader-id", trader.id);
        Location at = LabelLook.shift(trader.location.clone().add(0, state.entity.getHeight() + 0.25, 0), trader.holo);
        boolean shown = holograms.traderLabel(trader.id, at, template, vars, trader.holo);
        if (!shown) {
            this.dropTemplateLabel(trader.id);
        }
        return shown;
    }

    private void dropTemplateLabel(String id) {
        Holograms holograms = this.plugin.extras().holograms();
        if (holograms != null) {
            holograms.removeTraderLabel(id);
        }
    }

    /** Подсказка внизу надписи: обычная по режиму, off — нет, или свой текст. / The hint: by mode, off, or own text. */
    private String hintText(Trader trader, String language) {
        if (trader.hint.equalsIgnoreCase("off") || trader.hint.equalsIgnoreCase("none")) {
            return "";
        }
        if (!trader.hint.isBlank()) {
            return this.text(trader.hint, language);
        }
        String key = switch (trader.mode) {
            case "merchant" -> "trader-hint-merchant";
            case "action" -> "trader-hint-action";
            default -> "trader-hint-shop";
        };
        return this.plugin.lang().raw(language, key);
    }

    private String label(Trader trader) {
        String language = this.plugin.lang().serverLanguage();
        List<String> own = LabelLook.lines(trader.holo);
        if (!own.isEmpty()) {
            return this.text(String.join("\n", own), language).replace("{trader-name-plain}", Text.strip(Text.color(this.text(trader.name, language))))
                    .replace("{trader-name}", this.text(trader.name, language))
                    .replace("{trader-subtitle}", this.text(String.join("\n", trader.subtitle), language))
                    .replace("{trader-hint}", this.hintText(trader, language)).replace("{trader-id}", trader.id);
        }
        StringBuilder out = new StringBuilder();
        String title = this.text(trader.name, language);
        String name = Text.strip(Text.color(title));
        String style = this.config.getString("name-animation", "shimmer,#FFD36E,#FFFFFF,bold");
        out.append(style.isBlank() || style.equalsIgnoreCase("none") ? title : "{anim:" + style + ":" + name + "}");
        for (String line : trader.subtitle) {
            out.append('\n').append(this.text(line, language));
        }
        String hint = this.hintText(trader, language);
        if (!hint.isEmpty()) {
            out.append('\n').append("{anim:pulse,#9CA3AF,#FFFFFF:").append(hint).append('}');
        }
        return out.toString();
    }

    private void applyLabel(Trader trader, State state) {
        if (state.label == null || !state.label.isValid()) {
            return;
        }
        String text = Text.color(HoloAnim.render(this.label(trader), this.frame, !this.config.getBoolean("animations", true)));
        if (!text.equals(state.applied)) {
            state.label.setText(text);
            state.applied = text;
        }
    }

    /** Боссы и служебные сущности торговцами не бывают. / Bosses and technical entities can't be traders. */
    private static final java.util.Set<String> NOT_TRADERS = java.util.Set.of("ENDER_DRAGON", "WITHER", "ARMOR_STAND", "PLAYER", "GIANT");

    /** Этот моб может быть торговцем. / This mob can be a trader. */
    static boolean mobAllowed(EntityType type) {
        return type != null && type.getEntityClass() != null && LivingEntity.class.isAssignableFrom(type.getEntityClass())
                && type.isSpawnable() && !NOT_TRADERS.contains(type.name());
    }

    /** Все мобы для торговцев, по алфавиту. / Every mob a trader can be, sorted. */
    static List<String> mobs() {
        List<String> out = new ArrayList<>();
        for (EntityType type : EntityType.values()) {
            if (mobAllowed(type)) {
                out.add(type.name().toLowerCase(Locale.ROOT));
            }
        }
        java.util.Collections.sort(out);
        return out;
    }

    /**
     * Торговец не горит на солнце, не превращается (зомби в утопленника, пиглин в зомби, житель в ведьму от молнии)
     * и не телепортируется (эндермен, шалкер). / A trader doesn't burn in the sun, doesn't turn into another mob
     * and doesn't teleport.
     */
    private static void calm(LivingEntity living) {
        living.setFireTicks(0);
        for (String method : List.of("setShouldBurnInDay", "setImmuneToZombification")) {
            try {
                living.getClass().getMethod(method, boolean.class).invoke(living, method.equals("setImmuneToZombification"));
            } catch (ReflectiveOperationException | RuntimeException ignored) {
                // у этого моба такого нет / this mob has no such thing
            }
        }
    }

    private boolean isTrader(Entity entity) {
        return entity != null && entity.getPersistentDataContainer().has(this.key, PersistentDataType.STRING);
    }

    @EventHandler(ignoreCancelled = true)
    public void onCombust(org.bukkit.event.entity.EntityCombustEvent event) {
        if (this.isTrader(event.getEntity())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTransform(org.bukkit.event.entity.EntityTransformEvent event) {
        if (this.isTrader(event.getEntity())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTeleport(org.bukkit.event.entity.EntityTeleportEvent event) {
        if (this.isTrader(event.getEntity())) {
            event.setCancelled(true);
        }
    }

    private LivingEntity spawn(Trader trader) {
        EntityType type;
        try {
            type = EntityType.valueOf(trader.entity);
        } catch (IllegalArgumentException exception) {
            type = EntityType.VILLAGER;
        }
        if (!mobAllowed(type)) {
            type = EntityType.VILLAGER;
        }
        // метка ставится ДО события спавна — по ней onSpawn разрешает торговца даже там, где мобов запрещает WorldGuard
        // the tag is set BEFORE the spawn event — onSpawn lets the trader in even where WorldGuard forbids mobs
        @SuppressWarnings("unchecked")
        Class<Entity> entityClass = (Class<Entity>) type.getEntityClass();
        Entity spawned = trader.location.getWorld().spawn(trader.location, entityClass,
                entity -> entity.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, trader.id));
        if (!spawned.isValid()) {
            // не дали заспавнить (другой плагин отменил после нас) / the spawn was refused (cancelled after us)
            spawned.remove();
            return null;
        }
        if (!(spawned instanceof LivingEntity living)) {
            spawned.remove();
            return null;
        }
        living.setPersistent(false); // создаётся заново / respawned
        living.setRemoveWhenFarAway(false);
        living.setAI(false);
        living.setInvulnerable(true);
        living.setSilent(true);
        living.setCollidable(false);
        living.setCanPickupItems(false);
        living.setGravity(false);
        living.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, trader.id);
        calm(living);
        if (this.named(trader)) {
            living.setCustomName(Text.color(this.text(trader.name)));
            living.setCustomNameVisible(true);
        }
        if (living instanceof org.bukkit.entity.Ageable ageable) {
            if (trader.baby) {
                ageable.setBaby();
            } else {
                ageable.setAdult();
            }
        }
        if (living instanceof Villager villager) {
            dressUp(villager, trader.profession);
            try {
                villager.setVillagerType(org.bukkit.Registry.VILLAGER_TYPE.get(org.bukkit.NamespacedKey.minecraft(trader.villagerType.toLowerCase(Locale.ROOT))));
            } catch (RuntimeException ignored) {
                // неизвестный тип / unknown type
            }
            villager.setVillagerLevel(5);
        }
        return living;
    }

    private <T extends Entity> T find(Location location, String tag, Class<T> type) {
        if (!this.loaded(location)) {
            return null;
        }
        T found = null;
        for (Entity entity : location.getWorld().getNearbyEntities(location, 3, 4, 3)) {
            if (type.isInstance(entity) && tag.equals(entity.getPersistentDataContainer().get(this.key, PersistentDataType.STRING))) {
                if (found == null && entity.isValid()) {
                    found = type.cast(entity);
                } else {
                    entity.remove();
                }
            }
        }
        return found;
    }

    private void despawn(Trader trader) {
        this.dropTemplateLabel(trader.id);
        State state = this.states.get(trader.id);
        Location location = trader.location;
        this.plugin.tasks().location(location, () -> {
            if (state != null) {
                if (state.entity != null && state.entity.isValid()) {
                    state.entity.remove();
                }
                if (state.label != null && state.label.isValid()) {
                    state.label.remove();
                }
                state.entity = null;
                state.label = null;
            }
            if (this.loaded(location)) {
                for (Entity entity : location.getWorld().getNearbyEntities(location, 3, 4, 3)) {
                    String tag = entity.getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
                    if (tag != null && (tag.equals(trader.id) || tag.startsWith(trader.id + "#"))) {
                        entity.remove();
                    }
                }
            }
        });
    }

    private void despawnAll() {
        List<Trader> list;
        synchronized (this.traders) {
            list = new ArrayList<>(this.traders.values());
        }
        list.forEach(this::despawn);
    }

    public void shutdown() {
        if (this.secondTask != null) {
            this.secondTask.cancel();
        }
        if (this.frameTask != null) {
            this.frameTask.cancel();
        }
        this.saveState();
        if (Tasks.isFolia()) {
            return;
        }
        for (State state : this.states.values()) {
            try {
                if (state.entity != null && state.entity.isValid()) {
                    state.entity.remove();
                }
                if (state.label != null && state.label.isValid()) {
                    state.label.remove();
                }
            } catch (RuntimeException ignored) {
                // мир выгружен / the world is unloaded
            }
        }
    }

    @EventHandler
    public void onEntitiesLoad(org.bukkit.event.world.EntitiesLoadEvent event) {
        for (Entity entity : event.getEntities()) {
            String tag = entity.getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
            if (tag == null) {
                continue;
            }
            String id = tag.contains("#") ? tag.substring(0, tag.indexOf('#')) : tag;
            State state = this.states.get(id);
            boolean tracked = state != null && (state.entity == entity || state.label == entity);
            if (!this.enabled || this.get(id) == null || !tracked) {
                entity.remove();
            }
        }
    }

    /**
     * Наши торговцы появляются везде: защита (WorldGuard mob-spawning, CMI...) отменяет спавн мобов — возвращаем.
     * Our traders appear everywhere: protections (WorldGuard mob-spawning, CMI...) cancel mob spawns — we undo it.
     */
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onSpawn(org.bukkit.event.entity.CreatureSpawnEvent event) {
        this.allow(event);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onSpawn(org.bukkit.event.entity.EntitySpawnEvent event) {
        this.allow(event);
    }

    private void allow(org.bukkit.event.entity.EntitySpawnEvent event) {
        if (event.isCancelled() && (this.enabled && event.getEntity().getPersistentDataContainer().has(this.key, PersistentDataType.STRING)
                || event.getEntity().getPersistentDataContainer().has(this.eventKey, PersistentDataType.STRING) || event.getEntity().getPersistentDataContainer().has(this.courierKey, PersistentDataType.STRING))) {
            event.setCancelled(false);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        if (event.getEntity().getPersistentDataContainer().has(this.key, PersistentDataType.STRING)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetEvent event) {
        if (event.getEntity().getPersistentDataContainer().has(this.key, PersistentDataType.STRING)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onClick(PlayerInteractEntityEvent event) {
        String tag = event.getRightClicked().getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
        if (tag == null || tag.contains("#")) {
            return;
        }
        event.setCancelled(true); // своё окно вместо обычной торговли жителя / our window instead of the villager's
        if (event.getHand() != org.bukkit.inventory.EquipmentSlot.HAND) {
            return;
        }
        Player player = event.getPlayer();
        if (this.plugin.extras().quickEdit().open(player)) {
            return; // Shift+клик админа — карточка редактора / an admin's Shift+click — the editor card
        }
        long now = System.currentTimeMillis();
        Long last = this.lastClick.put(player.getUniqueId(), now);
        if (last != null && now - last < 400) {
            return;
        }
        if (!player.hasPermission("ibeconomy.trader.use")) {
            this.send(player, "no-permission");
            return;
        }
        this.plugin.tasks().player(player, () -> this.open(player, tag));
    }

    // ------------------------------------------------------------------ opening

    /** Открыть торговца игроку (клик, голограмма, /ibe open). / Open a trader for a player. */
    /** 1.4.8: следующий торговец открывается из меню menu — в нём будет «Назад». / The next trader opens from this menu. */
    public void openedFrom(Player player, String menu) {
        if (menu == null || menu.isBlank()) {
            this.pendingReturn.remove(player.getUniqueId());
        } else {
            this.pendingReturn.put(player.getUniqueId(), menu);
        }
    }

    public boolean open(Player player, String id) {
        String back = this.pendingReturn.remove(player.getUniqueId());
        if (back == null) {
            this.returnTo.remove(player.getUniqueId());
        } else {
            this.returnTo.put(player.getUniqueId(), back);
        }
        Trader trader = this.get(id);
        if (trader == null && this.enabled && id != null) {
            trader = this.virtual(player, id);
        }
        if (trader == null || !this.enabled) {
            return false;
        }
        switch (trader.mode) {
            case "action" -> {
                if (!Actions.run(this.plugin, player, trader.action)) {
                    this.send(player, "holo-click-unknown", "%action%", trader.action);
                }
            }
            case "merchant" -> this.openMerchant(player, trader);
            default -> this.openShop(player, trader, 0);
        }
        try {
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_TRADE, 0.6f, 1.1f);
        } catch (RuntimeException ignored) {
            // нет звука / no sound
        }
        return true;
    }

    /**
     * 1.4.5: trader:&lt;заготовка&gt; без NPC — магазин заготовки (ore-buyer, farmer...) на карте, где стоит игрок.
     * Удобно для кнопок своих меню. Товары и цены — из traders-templates.yml.
     * 1.4.5: trader:&lt;preset&gt; without an NPC — the preset's shop on the player's map. Handy for custom menu buttons.
     */
    private Trader virtual(Player player, String id) {
        String key = id.toLowerCase(Locale.ROOT).trim();
        if (key.startsWith("preset:")) {
            key = key.substring(7);
        }
        ConfigurationSection preset = this.presets.getConfigurationSection(key);
        if (preset == null) {
            return null;
        }
        Trader trader = this.read("preset-" + key, preset);
        List<Offer> base = this.sharedOffers(key);
        if (base != null) {
            trader.shop = key;
            trader.offers = base;
        }
        trader.location = player.getLocation().clone();
        return trader;
    }

    /** 1.4.8: ключ магазина — общий у заготовки и всех её NPC. / The shop key — shared by a preset and all its NPCs. */
    private String key(Trader trader) {
        return trader.shop == null || trader.shop.isEmpty() ? trader.id : "preset-" + trader.shop;
    }

    /** 1.4.8: общие товары заготовки (null — нет такой заготовки-магазина). / A preset's shared offers (null — no such shop preset). */
    private List<Offer> sharedOffers(String preset) {
        String id = preset.toLowerCase(Locale.ROOT).trim();
        List<Offer> list = this.shared.get(id);
        if (list != null) {
            return list;
        }
        ConfigurationSection section = this.presets == null ? null : this.presets.getConfigurationSection(id);
        if (section == null || section.getMapList("offers").isEmpty()
                || !"shop".equalsIgnoreCase(section.getString("mode", "shop"))) {
            return null;
        }
        list = java.util.Collections.synchronizedList(this.read("preset-" + id, section).offers);
        this.shared.put(id, list);
        this.sharedHash.put(id, String.valueOf(offerMaps(list)));
        return list;
    }

    /**
     * 1.4.8: открыть торговца из меню (не у NPC и не у голограммы) — только с правом traders.remote-permission
     * или его вариантом для одного магазина (.ore-buyer). Пусто — всем.
     * 1.4.8: opening a trader from a menu (not at an NPC or hologram) needs traders.remote-permission
     * or its per-shop form (.ore-buyer). Empty — everyone.
     */
    public boolean remoteAllowed(Player player, String id) {
        String permission = this.config.getString("remote-permission", "");
        if (permission == null || permission.isBlank()) {
            return true;
        }
        String key = id == null ? "" : id.toLowerCase(Locale.ROOT).trim().replaceFirst("^preset:", "");
        Trader placed = this.get(key);
        String shop = placed != null && !placed.shop.isEmpty() ? placed.shop : key;
        return player.hasPermission(permission) || player.hasPermission(permission + "." + shop)
                || !key.equals(shop) && player.hasPermission(permission + "." + key);
    }

    private Currency currencyOf(Trader trader) {
        return this.currency(trader.currency.isBlank() ? null : trader.currency);
    }

    private String groupOf(Trader trader, Currency currency) {
        String group = this.plugin.service().groups().groupOf(trader.location.getWorld().getName());
        return currency.storageGroup(group == null ? WorldGroups.DEFAULT_GROUP : group);
    }

    /** Цена продажи игроком с учётом «плавающей» цены. / The player's sell price with the floating price applied. */
    private BigDecimal sellPrice(Trader trader, int index) {
        Offer offer = trader.offers.get(index);
        if (offer.dropPercent <= 0 || offer.sell.signum() <= 0 || !this.config.getBoolean("floating-prices", true)) {
            return offer.sell;
        }
        int sold = this.state(this.key(trader)).sold.getOrDefault(index, 0);
        double factor = Math.max(offer.minPercent / 100.0, 1 - (sold / offer.dropStep) * offer.dropPercent / 100.0);
        return offer.sell.multiply(BigDecimal.valueOf(factor)).setScale(2, RoundingMode.DOWN);
    }

    /** 1.4.5: цена покупки игроком с учётом роста. / 1.4.5: the player's buy price with the rise applied. */
    BigDecimal buyPrice(Trader trader, int index) {
        Offer offer = trader.offers.get(index);
        if (offer.risePercent <= 0 || offer.buy.signum() <= 0 || !this.config.getBoolean("floating-prices", true)) {
            return offer.buy;
        }
        int bought = this.state(this.key(trader)).bought.getOrDefault(index, 0);
        double factor = Math.min(offer.maxPercent / 100.0, 1 + (bought / offer.riseStep) * offer.risePercent / 100.0);
        return offer.buy.multiply(BigDecimal.valueOf(factor)).setScale(2, RoundingMode.UP);
    }

    private void openShop(Player player, Trader trader, int page) {
        Currency currency = this.currencyOf(trader);
        // 1.5.4: переключателя «покупка / продажа» нет: левый клик покупает, правый продаёт. Он остался только игрокам Bedrock — у них нет
        // правого клика в окне. / No buy / sell switch: left click buys, right click sells. Only Bedrock players keep it: they have no right click.
        boolean both = BedrockMenus.bedrock(player.getUniqueId()) && trader.offers.stream().anyMatch(offer -> offer.buy.signum() > 0 && offer.sell.signum() > 0);
        boolean selling = both && this.sellMode.getOrDefault(player.getUniqueId(), false);
        int perPage = 45;
        List<Integer> shown = java.util.stream.IntStream.range(0, trader.offers.size()).filter(i -> trader.offers.get(i).missing.isEmpty()).boxed().toList();
        int pages = Math.max(1, (shown.size() + perPage - 1) / perPage);
        int current = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, Text.color(this.text(trader.name, player)));
        State state = this.state(this.key(trader));
        for (int slot = 0; slot < perPage; slot++) {
            if (current * perPage + slot >= shown.size()) {
                break;
            }
            int index = shown.get(current * perPage + slot);
            Offer offer = trader.offers.get(index);
            ItemStack icon = offer.item.clone();
            icon.setAmount(Math.max(1, Math.min(icon.getMaxStackSize(), offer.amount)));
            ItemMeta meta = icon.getItemMeta();
            if (meta != null) {
                if (!offer.name.isEmpty()) {
                    meta.setDisplayName(Text.color(offer.name));
                }
                List<String> lore = meta.hasLore() && meta.getLore() != null ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
                lore.add("");
                if (offer.buy.signum() > 0) {
                    lore.add(this.plugin.lang().get(player, offer.sell.signum() > 0 ? "trader-lore-buy" : "trader-lore-buy-only", "%price%", currency.format(this.buyPrice(trader, index)), "%amount%", String.valueOf(offer.amount)));
                }
                BigDecimal sell = this.sellPrice(trader, index);
                if (sell.signum() > 0) {
                    lore.add(this.plugin.lang().get(player, offer.buy.signum() > 0 ? "trader-lore-sell" : "trader-lore-sell-only", "%price%", currency.format(sell), "%amount%", String.valueOf(offer.amount)));
                }
                if (offer.stock >= 0) {
                    lore.add(this.plugin.lang().get(player, "trader-lore-stock", "%stock%", String.valueOf(state.stock.getOrDefault(index, offer.stock)),
                            "%max%", String.valueOf(offer.stock)));
                }
                if (offer.dailyLimit > 0) {
                    lore.add(this.plugin.lang().get(player, "trader-lore-limit", "%left%", String.valueOf(this.limitLeft(player, trader, index)),
                            "%limit%", String.valueOf(offer.dailyLimit)));
                }
                if (!offer.permission.isEmpty() && !player.hasPermission(offer.permission)) {
                    lore.add(this.plugin.lang().get(player, "trader-lore-locked"));
                }
                lore.add(this.plugin.lang().get(player, offer.buy.signum() > 0 && offer.sell.signum() > 0 && !both ? "trader-lore-click-both"
                        : sells(offer, selling) ? "trader-lore-click-sell" : "trader-lore-click-buy"));
                meta.setLore(lore);
                icon.setItemMeta(meta);
            }
            int at = index;
            menu.set(slot, icon, click -> {
                boolean sellClick = sells(offer, selling || click.right());
                if (sellClick) {
                    this.sell(click.player(), trader, at, click.shift());
                } else {
                    this.buy(click.player(), trader, at, click.shift() ? 8 : 1);
                }
                this.plugin.tasks().playerLater(click.player(), () -> this.openShop(click.player(), trader, current), 1L);
            });
        }
        ItemStack filler = Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of());
        for (int slot = 45; slot < 54; slot++) {
            menu.set(slot, filler, null);
        }
        if (current > 0) {
            menu.set(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-previous"), List.of()),
                    click -> this.openShop(click.player(), trader, current - 1));
        }
        if (current < pages - 1) {
            menu.set(53, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-next"), List.of()),
                    click -> this.openShop(click.player(), trader, current + 1));
        }
        if (both) {
            menu.set(48, Menu.item(selling ? Material.HOPPER : Material.EMERALD,
                    this.plugin.lang().get(player, selling ? "trader-mode-sell" : "trader-mode-buy"),
                    List.of(this.plugin.lang().get(player, "trader-mode-switch"))), click -> {
                        this.sellMode.put(click.player().getUniqueId(), !this.sellMode.getOrDefault(click.player().getUniqueId(), false));
                        this.openShop(click.player(), trader, current);
                    });
        }
        String back = this.returnTo.get(player.getUniqueId());
        if (back != null && this.plugin.extras().customMenus().exists(back)) {
            menu.set(49, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()),
                    click -> this.plugin.extras().customMenus().open(click.player(), back, false, true));
        }
        String group = this.groupOf(trader, currency);
        menu.set(50, Menu.item(Material.GOLD_NUGGET, this.plugin.lang().get(player, "trader-balance",
                "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group))), List.of()), null);
        menu.open(player);
    }

    /** Клик продаёт товар торговцу: по режиму, а если товар только скупают или только продают — как можно. / Whether a click sells. */
    static boolean sells(Offer offer, boolean wanted) {
        boolean canSell = offer.sell.signum() > 0;
        return canSell && offer.buy.signum() > 0 ? wanted : canSell;
    }

    private String limitKey(Trader trader, int index) {
        return "trader:" + this.key(trader) + ":" + index;
    }

    private int limitUsed(Player player, Trader trader, int index) {
        String value = this.data(player.getUniqueId(), this.limitKey(trader, index));
        if (value == null || !value.startsWith(today() + ":")) {
            return 0;
        }
        return (int) number(value.substring(value.indexOf(':') + 1), 0);
    }

    private int limitLeft(Player player, Trader trader, int index) {
        Offer offer = trader.offers.get(index);
        return Math.max(0, offer.dailyLimit - this.limitUsed(player, trader, index));
    }

    private void countLimit(Player player, Trader trader, int index, int lots) {
        if (trader.offers.get(index).dailyLimit <= 0) {
            return;
        }
        this.data(player.getUniqueId(), this.limitKey(trader, index), today() + ":" + (this.limitUsed(player, trader, index) + lots));
    }

    /** Поместится ли предмет в инвентарь. / Whether the items fit into the inventory. */
    static boolean fits(Player player, ItemStack item, int count) {
        int left = count;
        for (ItemStack slot : player.getInventory().getStorageContents()) {
            if (slot == null || slot.getType().isAir()) {
                left -= item.getMaxStackSize();
            } else if (slot.isSimilar(item)) {
                left -= Math.max(0, slot.getMaxStackSize() - slot.getAmount());
            }
            if (left <= 0) {
                return true;
            }
        }
        return left <= 0;
    }

    /** Игрок покупает lots лотов. / The player buys lots of an offer. */
    void buy(Player player, Trader trader, int index, int wanted) {
        Offer offer = trader.offers.get(index);
        if (offer.buy.signum() <= 0 || !offer.missing.isEmpty()) {
            // скупщик: этот товар он только покупает у игроков / a buyer: this item is only bought from players
            this.send(player, offer.sell.signum() > 0 ? "trader-only-buys" : "trader-not-selling");
            return;
        }
        if (!offer.permission.isEmpty() && !player.hasPermission(offer.permission)) {
            this.send(player, "no-permission");
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        State state = this.state(this.key(trader));
        int lots = Math.max(1, wanted);
        if (offer.stock >= 0) {
            lots = Math.min(lots, state.stock.getOrDefault(index, offer.stock));
            if (lots <= 0) {
                this.send(player, "trader-out-of-stock");
                return;
            }
        }
        if (offer.dailyLimit > 0) {
            lots = Math.min(lots, this.limitLeft(player, trader, index));
            if (lots <= 0) {
                this.send(player, "trader-limit-reached", "%limit%", String.valueOf(offer.dailyLimit));
                return;
            }
        }
        boolean giveItem = offer.commands.isEmpty();
        if (giveItem) {
            while (lots > 0 && !fits(player, offer.item, offer.amount * lots)) {
                lots--;
            }
            if (lots <= 0) {
                this.send(player, "trader-inventory-full");
                return;
            }
        }
        Currency currency = this.currencyOf(trader);
        String group = this.groupOf(trader, currency);
        BigDecimal price = this.buyPrice(trader, index).multiply(BigDecimal.valueOf(lots));
        EconomyResult result = this.accounts().withdraw(player.getUniqueId(), currency, group, price, TxType.TRADER_BUY, player.getName(), null,
                Text.strip(Text.color(this.text(trader.name))) + ": " + offer.amount * lots + " " + offer.item.getType().name().toLowerCase(Locale.ROOT));
        if (!result.success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group)));
            return;
        }
        if (this.config.getBoolean("buy-to-treasury", true)) {
            int finalLots = lots;
            this.plugin.tasks().async(() -> this.treasury().collect("trader", currency, group, price, trader.id + " x" + finalLots));
        }
        if (offer.stock >= 0) {
            state.stock.merge(index, -lots, Integer::sum);
        }
        if (offer.risePercent > 0) {
            state.bought.merge(index, lots * offer.amount, Integer::sum);
        }
        this.countLimit(player, trader, index, lots);
        if (giveItem) {
            int total = offer.amount * lots;
            while (total > 0) {
                ItemStack give = offer.item.clone();
                int stack = Math.min(total, give.getMaxStackSize());
                give.setAmount(stack);
                this.plugin.extras().dupeWatch().explain(player.getUniqueId(), give);
                for (ItemStack rest : player.getInventory().addItem(give).values()) {
                    player.getWorld().dropItemNaturally(player.getLocation(), rest);
                }
                total -= stack;
            }
        } else {
            for (int lot = 0; lot < lots; lot++) {
                ConsoleLine.run(this.plugin, offer.commands, player.getName(), player.getUniqueId());
            }
        }
        this.did(player.getUniqueId(), "shop-buy", offer.item == null ? offer.name : offer.item.getType().name());
        this.send(player, "trader-bought", "%amount%", String.valueOf(offer.amount * lots), "%item%", this.itemName(offer),
                "%price%", currency.format(price));
        try {
            player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.6f, 1.2f);
        } catch (RuntimeException ignored) {
            // нет звука / no sound
        }
    }

    private String itemName(Offer offer) {
        if (!offer.missing.isEmpty()) {
            return offer.missing; // нет в версии сервера / not on this version
        }
        if (!offer.name.isEmpty()) {
            return Text.color(offer.name);
        }
        ItemMeta meta = offer.item.getItemMeta();
        if (meta != null && meta.hasDisplayName()) {
            return meta.getDisplayName();
        }
        return offer.item.getType().name().toLowerCase(Locale.ROOT).replace('_', ' ');
    }

    private boolean matches(Offer offer, ItemStack item) {
        if (item == null || item.getType() != offer.item.getType()) {
            return false;
        }
        return plain(offer.item) ? plain(item) : item.isSimilar(offer.item);
    }

    /** Игрок продаёт торговцу (shift — всё, что есть). / The player sells to the trader (shift — everything). */
    void sell(Player player, Trader trader, int index, boolean all) {
        Offer offer = trader.offers.get(index);
        BigDecimal unit = this.sellPrice(trader, index);
        if (unit.signum() <= 0 || !offer.missing.isEmpty()) {
            this.send(player, offer.buy.signum() > 0 ? "trader-only-sells" : "trader-not-buying");
            return;
        }
        if (!offer.permission.isEmpty() && !player.hasPermission(offer.permission)) {
            this.send(player, "no-permission");
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        int have = 0;
        for (ItemStack item : player.getInventory().getStorageContents()) {
            if (this.matches(offer, item)) {
                have += item.getAmount();
            }
        }
        int lots = have / offer.amount;
        if (lots <= 0) {
            this.send(player, "trader-nothing-to-sell", "%amount%", String.valueOf(offer.amount), "%item%", this.itemName(offer));
            return;
        }
        if (!all) {
            lots = 1;
        }
        if (offer.dailyLimit > 0) {
            lots = Math.min(lots, this.limitLeft(player, trader, index));
            if (lots <= 0) {
                this.send(player, "trader-limit-reached", "%limit%", String.valueOf(offer.dailyLimit));
                return;
            }
        }
        Currency currency = this.currencyOf(trader);
        String group = this.groupOf(trader, currency);
        if (this.plugin.noIncome(player, currency, group)) {
            return; // торговец без карты в хабе не скупает за доллары хаба / a map-less trader in the hub doesn't pay hub dollars
        }
        BigDecimal money = unit.multiply(BigDecimal.valueOf(lots));
        boolean fromTreasury = this.config.getBoolean("sell-from-treasury", false);
        if (fromTreasury && this.treasury().balance(currency, group).compareTo(money) < 0) {
            this.send(player, "trader-treasury-empty");
            return;
        }
        int remove = lots * offer.amount;
        ItemStack[] contents = player.getInventory().getStorageContents();
        for (int i = 0; i < contents.length && remove > 0; i++) {
            ItemStack item = contents[i];
            if (this.matches(offer, item)) {
                int take = Math.min(remove, item.getAmount());
                item.setAmount(item.getAmount() - take);
                contents[i] = item.getAmount() <= 0 ? null : item;
                remove -= take;
            }
        }
        player.getInventory().setStorageContents(contents);
        String reason = Text.strip(Text.color(this.text(trader.name))) + ": " + lots * offer.amount + " " + offer.item.getType().name().toLowerCase(Locale.ROOT);
        EconomyResult result = fromTreasury
                ? this.treasury().pay(player.getUniqueId(), currency, group, money, player.getName(), reason, TxType.TRADER_SELL)
                : this.accounts().deposit(player.getUniqueId(), currency, group, money, TxType.TRADER_SELL, player.getName(), null, reason);
        if (!result.success()) {
            // вернуть предметы / give the items back
            ItemStack back = offer.item.clone();
            int total = lots * offer.amount;
            while (total > 0) {
                int stack = Math.min(total, back.getMaxStackSize());
                ItemStack give = back.clone();
                give.setAmount(stack);
                player.getInventory().addItem(give).values().forEach(rest -> player.getWorld().dropItemNaturally(player.getLocation(), rest));
                total -= stack;
            }
            this.send(player, "error", "%error%", result.toString());
            return;
        }
        if (offer.dropPercent > 0) {
            this.state(this.key(trader)).sold.merge(index, lots * offer.amount, Integer::sum);
        }
        this.countLimit(player, trader, index, lots);
        this.send(player, "trader-sold", "%amount%", String.valueOf(lots * offer.amount), "%item%", this.itemName(offer),
                "%price%", currency.format(money));
        try {
            player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.6f, 0.9f);
        } catch (RuntimeException ignored) {
            // нет звука / no sound
        }
    }

    // ------------------------------------------------------------------ villager window

    /** Цена в окне жителя: "DIAMOND:2" или "coin:10x5" (монеты IB Economy). / A cost: material:amount or coin:value x count. */
    private ItemStack cost(Player viewer, Trader trader, String spec) {
        if (spec == null || spec.isBlank()) {
            return null;
        }
        String text = spec.trim();
        if (text.toLowerCase(Locale.ROOT).startsWith("coin:")) {
            Coins coins = this.plugin.extras().coins();
            if (!coins.enabled()) {
                return null;
            }
            String body = text.substring(5).toLowerCase(Locale.ROOT);
            int count = 1;
            int x = body.indexOf('x');
            if (x > 0) {
                count = (int) number(body.substring(x + 1), 1);
                body = body.substring(0, x);
            }
            BigDecimal value = Money.parse(body);
            if (value == null) {
                return null;
            }
            Material material = null;
            for (Map.Entry<BigDecimal, Material> entry : coins.denominations().entrySet()) {
                if (entry.getKey().compareTo(value) == 0) {
                    material = entry.getValue();
                }
            }
            if (material == null) {
                return null;
            }
            Currency currency = coins.currency();
            String group = currency.storageGroup(this.plugin.service().groups().groupOf(trader.location.getWorld().getName()));
            return coins.coin(viewer, currency, group == null ? WorldGroups.DEFAULT_GROUP : group, value, material, Math.max(1, Math.min(64, count)));
        }
        return this.item(text);
    }

    /** Есть ли в окне сделки за монеты IB Economy. / Whether the window has trades for IB Economy coins. */
    static boolean usesCoins(Trader trader) {
        for (Recipe recipe : trader.recipes) {
            if (isCoinCost(recipe.cost1) || isCoinCost(recipe.cost2)) {
                return true;
            }
        }
        return false;
    }

    static boolean isCoinCost(String spec) {
        return spec != null && spec.trim().toLowerCase(Locale.ROOT).startsWith("coin:");
    }

    /**
     * 1.4.1: торговец за монеты меняет только монеты своей карты. На картах без дохода (хаб) и с выключенными
     * монетами такие сделки не работают — ключ сообщения, иначе null.
     * 1.4.1: a coin merchant trades only the coins of its own map. On no-income maps (the hub) and with coins off
     * those trades don't work — the message key, otherwise null.
     */
    String coinBlock(org.bukkit.World world) {
        Coins coins = this.plugin.extras().coins();
        if (coins == null || !coins.enabled()) {
            return "trader-coins-off";
        }
        Currency currency = coins.currency();
        String group = currency.storageGroup(this.plugin.service().groups().groupOf(world.getName()));
        return this.plugin.noIncome(currency, group) ? "trader-coins-here" : null;
    }

    /** Карты, где монеты работают (все, кроме no-income-maps). / Maps where coins work (all but no-income-maps). */
    private String coinMaps(CommandSender viewer) {
        List<String> names = new ArrayList<>();
        for (String group : MapPick.maps(this.plugin, List.of(), this.plugin.getConfig().getStringList("no-income-maps"))) {
            names.add(this.plugin.groupDisplayName(group, viewer));
        }
        return names.isEmpty() ? "-" : String.join(", ", names);
    }

    /** {номинал, сколько} из "coin:10x5"; null — не монеты. / {value, count} of "coin:10x5"; null — not coins. */
    static BigDecimal[] coinSpec(String spec) {
        if (!isCoinCost(spec)) {
            return null;
        }
        String[] parts = spec.trim().substring(5).toLowerCase(Locale.ROOT).split("x", 2);
        BigDecimal value = Money.parse(parts[0]);
        return value == null || value.signum() <= 0 ? null : new BigDecimal[] {value, BigDecimal.valueOf(parts.length > 1 ? Math.max(1, Math.min(64, (int) number(parts[1], 1))) : 1)};
    }

    /**
     * 1.6.0: за монеты не дешевле, чем в /shop карты торговца: иначе монеты делают из своих денег и берут у него то, что в магазине дороже.
     * 1.6.0: for coins never cheaper than in the /shop of the trader's map: otherwise players turn their money into coins and buy past the shop.
     */
    private String[] fairCosts(Player player, Trader trader, Recipe recipe) {
        String[] costs = {recipe.cost1, recipe.cost2};
        BigDecimal[] one = coinSpec(recipe.cost1);
        boolean free = recipe.cost2 == null || recipe.cost2.isBlank();
        BigDecimal[] two = coinSpec(recipe.cost2);
        if (!this.config.getBoolean("shop-floor", true) || one == null || !free && two == null || recipe.result == null || recipe.result.hasItemMeta()) {
            return costs; // вещь в придачу к монетам или особый предмет: цену выбрал админ / an item on top of the coins or a special item: the admin chose the price
        }
        Coins coins = this.plugin.extras().coins();
        String group = this.plugin.service().groups().groupOf(trader.location.getWorld().getName());
        BigDecimal unit = this.plugin.extras().serverShop().cheapest(player, recipe.result.getType(), group, coins.currency());
        if (unit == null) {
            return costs;
        }
        BigDecimal need = unit.multiply(BigDecimal.valueOf(recipe.result.getAmount()));
        BigDecimal now = one[0].multiply(one[1]).add(two == null ? BigDecimal.ZERO : two[0].multiply(two[1]));
        String[] more = now.compareTo(need) >= 0 ? null : inCoins(need, coins.denominations().keySet());
        return more == null ? costs : more;
    }

    /** Сумма двумя стопками монет: переплата до 2%, зато монет поменьше; null — столько не влезет. / A sum as two stacks of coins: up to 2% over for fewer coins; null — doesn't fit. */
    static String[] inCoins(BigDecimal sum, java.util.Collection<BigDecimal> values) {
        String[] best = null;
        BigDecimal least = null;
        int fewest = 0;
        for (BigDecimal big : values) {
            int whole = sum.divide(big, 0, java.math.RoundingMode.DOWN).min(BigDecimal.valueOf(64)).intValue();
            for (int count : new int[] {whole, whole + 1}) {
                BigDecimal rest = sum.subtract(big.multiply(BigDecimal.valueOf(count)));
                if (count < 1 || count > 64) {
                    continue;
                }
                for (BigDecimal small : rest.signum() > 0 ? values : List.of(BigDecimal.ONE)) {
                    int extra = rest.signum() > 0 ? rest.divide(small, 0, java.math.RoundingMode.UP).min(BigDecimal.valueOf(1000)).intValue() : 0;
                    if (extra > 64 || extra > 0 && small.compareTo(big) >= 0) {
                        continue;
                    }
                    BigDecimal over = small.multiply(BigDecimal.valueOf(extra)).subtract(rest);
                    over = over.multiply(BigDecimal.valueOf(50)).compareTo(sum) <= 0 ? BigDecimal.ZERO : over;
                    if (least == null || over.compareTo(least) < 0 || over.compareTo(least) == 0 && count + extra < fewest) {
                        least = over;
                        fewest = count + extra;
                        best = new String[] {"coin:" + big.toPlainString() + "x" + count, extra == 0 ? "" : "coin:" + small.toPlainString() + "x" + extra};
                    }
                }
            }
        }
        return best;
    }

    private void openMerchant(Player player, Trader trader) {
        List<MerchantRecipe> recipes = new ArrayList<>();
        String coinBlock = usesCoins(trader) ? this.coinBlock(trader.location.getWorld()) : null;
        for (Recipe recipe : trader.recipes) {
            if (coinBlock != null && (isCoinCost(recipe.cost1) || isCoinCost(recipe.cost2))) {
                continue; // монеты здесь не работают / coins don't work here
            }
            String[] costs = this.fairCosts(player, trader, recipe);
            ItemStack first = this.cost(player, trader, costs[0]);
            if (first == null || recipe.result == null) {
                continue;
            }
            MerchantRecipe trade = new MerchantRecipe(recipe.result.clone(), 0, recipe.maxUses <= 0 ? Integer.MAX_VALUE : recipe.maxUses, false);
            trade.addIngredient(first);
            ItemStack second = this.cost(player, trader, costs[1]);
            if (second != null) {
                trade.addIngredient(second);
            }
            recipes.add(trade);
        }
        if (recipes.isEmpty()) {
            if (coinBlock != null) {
                this.send(player, coinBlock, "%maps%", this.coinMaps(player));
            } else {
                this.send(player, "trader-no-trades");
            }
            return;
        }
        Merchant merchant = Bukkit.createMerchant(Text.color(this.text(trader.name, player)));
        merchant.setRecipes(recipes);
        player.openMerchant(merchant, true);
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        Traders feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("ibtrader"), this.commandAliases(List.of("ibnpc", "traders")), "ibeconomy.trader.admin") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                feature.handle(sender, label, args);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return feature.complete(args);
            }
        });
    }

    List<String> complete(String[] args) {
        if (args.length == 1) {
            return List.of("create", "presets", "list", "info", "set", "additem", "addcommand", "removeitem", "items", "addtrade", "removetrade", "holo",
                    "move", "open", "delete");
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        if (action.equals("holo")) {
            if (args.length == 2) {
                List<String> all = new ArrayList<>(this.ids());
                all.add("all");
                return all;
            }
            if (args.length == 3) {
                List<String> keys = new ArrayList<>(List.of("on", "name", "off", "default", "height", "x", "z", "text"));
                keys.addAll(Holograms.LOOK);
                return keys;
            }
            String key = args[2].toLowerCase(Locale.ROOT);
            Holograms holograms = this.plugin.extras().holograms();
            return args.length > 4 ? List.of() : Holograms.LOOK.contains(key) && holograms != null ? holograms.complete(new String[] {"set", "-", key, args[3]}) : LabelLook.complete(key);
        }
        if (args.length == 2 && !action.equals("create") && !action.equals("presets") && !action.equals("list")) {
            return this.ids();
        }
        if (action.equals("create") && args.length == 4) {
            return new ArrayList<>(this.plugin.service().groups().names());
        }
        if (action.equals("create") && args.length == 3) {
            List<String> options = new ArrayList<>(this.presetIds());
            options.addAll(mobs());
            return options;
        }
        if (action.equals("set")) {
            if (args.length == 3) {
                return List.of("name", "entity", "profession", "villager-type", "baby", "look", "mode", "action", "currency", "hologram", "subtitle",
                        "label", "hint");
            }
            if (args.length == 4) {
                return switch (args[2].toLowerCase(Locale.ROOT)) {
                    case "entity" -> mobs();
                    case "profession" -> List.of("NONE", "ARMORER", "BUTCHER", "CARTOGRAPHER", "CLERIC", "FARMER", "FISHERMAN", "FLETCHER",
                            "LEATHERWORKER", "LIBRARIAN", "MASON", "NITWIT", "SHEPHERD", "TOOLSMITH", "WEAPONSMITH");
                    case "villager-type" -> List.of("PLAINS", "DESERT", "JUNGLE", "SAVANNA", "SNOW", "SWAMP", "TAIGA");
                    case "baby", "look" -> List.of("on", "off");
                    case "hologram" -> List.of("on", "title", "name", "off");
                    case "label" -> {
                        List<String> templates = new ArrayList<>(List.of("default", "off"));
                        Holograms holograms = this.plugin.extras().holograms();
                        if (holograms != null) {
                            templates.addAll(holograms.templateIds());
                        }
                        yield templates;
                    }
                    case "hint" -> List.of("on", "off");
                    case "mode" -> MODES;
                    case "action" -> Actions.complete(this.plugin, args[3]);
                    case "currency" -> this.plugin.service().currencyManager().ids();
                    default -> List.of();
                };
            }
        }
        if (action.equals("additem")) {
            return switch (args.length) {
                case 3 -> List.of("<buy-price>", "0", "100");
                case 4 -> List.of("<sell-price>", "0", "50");
                case 5 -> List.of("<amount>", "1", "16", "64");
                case 6 -> List.of("<stock>", "-1", "64");
                default -> List.of();
            };
        }
        if (action.equals("addtrade")) {
            return args.length <= 4 ? List.of("DIAMOND:2", "EMERALD:5", "coin:10x5", "coin:100") : List.of("0", "16");
        }
        return List.of();
    }

    private Trader need(CommandSender sender, String id) {
        Trader trader = this.get(id);
        if (trader == null) {
            this.send(sender, "trader-not-found", "%name%", id);
        }
        return trader;
    }

    private void changed(Trader trader) {
        this.despawn(trader);
        this.save();
    }

    public void handle(CommandSender sender, String label, String[] args) {
        if (!this.enabled) {
            this.send(sender, "trader-disabled");
            return;
        }
        String action = args.length == 0 ? "help" : args[0].toLowerCase(Locale.ROOT);
        String id = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "";
        switch (action) {
            case "create" -> {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (id.isEmpty() || !id.matches("[a-z0-9_-]+")) {
                    this.send(sender, "trader-usage", "%label%", label);
                    return;
                }
                if (this.get(id) != null) {
                    this.send(sender, "trader-exists", "%name%", id);
                    return;
                }
                String kind = args.length > 2 ? args[2].toLowerCase(Locale.ROOT) : "";
                Trader trader;
                ConfigurationSection preset = kind.isEmpty() ? null : this.presets.getConfigurationSection(kind);
                if (preset != null) {
                    // название и подпись остаются ключами {t:...} — говорят на языке сервера
                    // name and subtitle stay {t:...} keys — they speak the server language
                    trader = this.read(id, preset);
                    trader.name = trader.name == null ? null : trader.name.replace("{map}", "{map:" + this.plugin.service().groupOfWorld(player.getWorld().getName()) + "}");
                    // 1.4.8: NPC-магазин не копирует товары, а ссылается на заготовку — один магазин на всех
                    // 1.4.8: a shop NPC does not copy the offers, it links to the preset — one shop for all
                    List<Offer> base = this.sharedOffers(kind);
                    if (base != null) {
                        trader.shop = kind;
                        trader.offers = base;
                    }
                } else {
                    trader = new Trader();
                    trader.id = id;
                    trader.name = "&e" + args[1];
                    if (!kind.isEmpty()) {
                        try {
                            if (!mobAllowed(EntityType.valueOf(kind.toUpperCase(Locale.ROOT)))) {
                                throw new IllegalArgumentException();
                            }
                            trader.entity = kind.toUpperCase(Locale.ROOT);
                        } catch (IllegalArgumentException exception) {
                            this.send(sender, "trader-unknown-kind", "%input%", kind, "%presets%", String.join(", ", this.presetIds()));
                            return;
                        }
                    }
                }
                // /ibtrader create <id> <заготовка> <карта> — служащий открывает меню этой карты (auction:anarchy…)
                // /ibtrader create <id> <preset> <map> — the clerk opens that map's menu
                if (args.length > 3) {
                    String map = this.plugin.service().groups().resolve(args[3]);
                    if (map == null) {
                        this.send(sender, "unknown-map", "%input%", args[3], "%maps%", String.join(", ", this.plugin.service().groups().names()));
                        return;
                    }
                    String mapped = trader.mode.equals("action") ? Actions.withMap(trader.action, MapPick.shortName(map)) : null;
                    if (mapped == null) {
                        this.send(sender, trader.mode.equals("merchant") && usesCoins(trader) ? "trader-coins-map-ignored" : "trader-map-ignored", "%name%", id);
                    } else {
                        trader.action = mapped;
                    }
                }
                Location location = player.getLocation().clone();
                location.setPitch(0);
                trader.location = location;
                synchronized (this.traders) {
                    this.traders.put(id, trader);
                }
                this.save();
                this.remember(sender, "create", id, null);
                this.send(sender, "trader-created", "%name%", id, "%mode%", trader.mode, "%label%", label);
                if (trader.mode.equals("action") && trader.action.split(":", 2)[0].equals("moveitems")) {
                    this.plugin.extras().editor().movesFrom(player); // 1.5.8: карта жителя сама попадает в список переноса / the villager's map joins the list by itself
                }
                // 1.4.1: торговец за монеты в хабе — предупредить / a coin merchant in the hub — warn
                if (trader.mode.equals("merchant") && usesCoins(trader)) {
                    String block = this.coinBlock(location.getWorld());
                    if (block != null) {
                        this.send(sender, "trader-coins-warn", "%name%", id, "%maps%", this.coinMaps(sender));
                    }
                }
            }
            case "presets" -> this.send(sender, "trader-presets", "%presets%", String.join(", ", this.presetIds()));
            case "list" -> {
                List<String> ids = this.ids();
                if (ids.isEmpty()) {
                    this.send(sender, "trader-none", "%label%", label);
                    return;
                }
                for (String each : ids) {
                    Trader trader = this.get(each);
                    Location l = trader.location;
                    this.raw(sender, "trader-list-line", "%name%", each, "%title%", Text.color(this.text(trader.name, sender)), "%mode%", trader.mode,
                            "%where%", l.getWorld().getName() + " " + l.getBlockX() + " " + l.getBlockY() + " " + l.getBlockZ());
                }
            }
            case "info", "items" -> {
                Trader trader = this.need(sender, id);
                if (trader == null) {
                    return;
                }
                this.raw(sender, "trader-info", "%name%", trader.id, "%title%", Text.color(this.text(trader.name, sender)), "%mode%", trader.mode,
                        "%entity%", trader.entity, "%action%", trader.action.isEmpty() ? "-" : trader.action);
                Currency currency = this.currencyOf(trader);
                for (int i = 0; i < trader.offers.size(); i++) {
                    Offer offer = trader.offers.get(i);
                    this.raw(sender, "trader-item-line", "%n%", String.valueOf(i + 1), "%item%", this.itemName(offer), "%amount%",
                            String.valueOf(offer.amount), "%buy%", offer.buy.signum() > 0 ? currency.format(offer.buy) : "-",
                            "%sell%", offer.sell.signum() > 0 ? currency.format(offer.sell) : "-");
                }
                for (int i = 0; i < trader.recipes.size(); i++) {
                    Recipe recipe = trader.recipes.get(i);
                    this.raw(sender, "trader-trade-line", "%n%", String.valueOf(i + 1), "%result%",
                            recipe.result == null ? recipe.missing : recipe.result.getType().name().toLowerCase(Locale.ROOT) + " x" + recipe.result.getAmount(),
                            "%cost%", recipe.cost1 + (recipe.cost2.isEmpty() ? "" : " + " + recipe.cost2));
                }
            }
            case "delete", "remove" -> {
                Trader trader = this.need(sender, id);
                if (trader == null) {
                    return;
                }
                this.send(sender, "trader-deleted", "%name%", trader.id);
                this.delete(sender, trader.id);
            }
            case "move", "movehere" -> {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                Trader trader = this.need(sender, id);
                if (trader == null) {
                    return;
                }
                this.moveHere(player, trader);
                this.send(sender, "trader-moved", "%name%", trader.id);
            }
            case "open" -> {
                Player target = args.length > 2 ? Bukkit.getPlayerExact(args[2]) : sender instanceof Player p ? p : null;
                if (target == null) {
                    this.send(sender, "players-only");
                    return;
                }
                if (!this.open(target, id)) {
                    this.send(sender, "trader-not-found", "%name%", id);
                }
            }
            case "set" -> this.set(sender, label, args);
            case "holo", "hologram" -> this.holo(sender, label, args);
            case "additem" -> this.addItem(sender, label, args);
            case "addcommand" -> this.addCommand(sender, label, args);
            case "removeitem", "removetrade" -> {
                Trader trader = this.need(sender, id);
                if (trader == null) {
                    return;
                }
                int index = args.length > 2 ? (int) number(args[2], 0) - 1 : -1;
                List<?> list = action.equals("removeitem") ? trader.offers : trader.recipes;
                if (index < 0 || index >= list.size()) {
                    this.send(sender, "trader-usage", "%label%", label);
                    return;
                }
                list.remove(index);
                if (action.equals("removeitem")) {
                    this.states.remove(trader.id); // номера товаров сдвинулись / offer numbers shifted
                }
                this.save();
                this.send(sender, "trader-changed", "%name%", trader.id);
            }
            case "addtrade" -> {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                Trader trader = this.need(sender, id);
                if (trader == null) {
                    return;
                }
                ItemStack hand = player.getInventory().getItemInMainHand();
                if (hand.getType().isAir() || args.length < 3) {
                    this.send(sender, "trader-addtrade-usage", "%label%", label);
                    return;
                }
                Recipe recipe = new Recipe();
                recipe.result = hand.clone();
                recipe.cost1 = args[2];
                int next = 3;
                if (args.length > 3 && !args[3].matches("\\d+")) {
                    recipe.cost2 = args[3];
                    next = 4;
                }
                recipe.maxUses = args.length > next ? (int) number(args[next], 0) : 0;
                if (this.cost(player, trader, recipe.cost1) == null || !recipe.cost2.isEmpty() && this.cost(player, trader, recipe.cost2) == null) {
                    this.send(sender, "trader-bad-cost", "%input%", recipe.cost2.isEmpty() || this.cost(player, trader, recipe.cost1) == null
                            ? recipe.cost1 : recipe.cost2);
                    return;
                }
                trader.recipes.add(recipe);
                if (!trader.mode.equals("merchant")) {
                    trader.mode = "merchant";
                }
                this.save();
                this.send(sender, "trader-trade-added", "%name%", trader.id, "%n%", String.valueOf(trader.recipes.size()));
            }
            default -> this.send(sender, "trader-usage", "%label%", label);
        }
    }

    private void addItem(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        Trader trader = this.need(sender, args.length > 1 ? args[1] : "");
        if (trader == null) {
            return;
        }
        ItemStack hand = player.getInventory().getItemInMainHand();
        BigDecimal buy = args.length > 2 ? Money.parse(args[2]) : null;
        BigDecimal sell = args.length > 3 ? Money.parse(args[3]) : BigDecimal.ZERO;
        if (hand.getType().isAir() || buy == null || sell == null || buy.signum() < 0 || sell.signum() < 0 || buy.signum() == 0 && sell.signum() == 0) {
            this.send(sender, "trader-additem-usage", "%label%", label);
            return;
        }
        Offer offer = new Offer();
        offer.item = hand.clone();
        offer.item.setAmount(1);
        offer.amount = args.length > 4 ? (int) Math.max(1, number(args[4], hand.getAmount())) : hand.getAmount();
        offer.buy = buy;
        offer.sell = sell;
        offer.stock = args.length > 5 ? (int) number(args[5], -1) : -1;
        trader.offers.add(offer);
        if (!trader.mode.equals("shop")) {
            trader.mode = "shop";
        }
        this.save();
        this.send(sender, "trader-item-added", "%name%", trader.id, "%n%", String.valueOf(trader.offers.size()));
    }

    /** /ibtrader addcommand &lt;id&gt; &lt;цена&gt; &lt;команда консоли с %player%&gt; — товар-команда (значок — предмет в руке). */
    private void addCommand(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        Trader trader = this.need(sender, args.length > 1 ? args[1] : "");
        if (trader == null) {
            return;
        }
        BigDecimal price = args.length > 2 ? Money.parse(args[2]) : null;
        if (price == null || price.signum() <= 0 || args.length < 4) {
            this.send(sender, "trader-addcommand-usage", "%label%", label);
            return;
        }
        ItemStack hand = player.getInventory().getItemInMainHand();
        Offer offer = new Offer();
        offer.item = hand.getType().isAir() ? new ItemStack(Material.PAPER) : hand.clone();
        offer.item.setAmount(1);
        offer.buy = price;
        offer.commands = new ArrayList<>(List.of(String.join(" ", Arrays.asList(args).subList(3, args.length))));
        trader.offers.add(offer);
        trader.mode = "shop";
        this.save();
        this.send(sender, "trader-item-added", "%name%", trader.id, "%n%", String.valueOf(trader.offers.size()));
    }

    private void set(CommandSender sender, String label, String[] args) {
        Trader trader = this.need(sender, args.length > 1 ? args[1] : "");
        if (trader == null) {
            return;
        }
        if (args.length < 4) {
            this.send(sender, "trader-set-usage", "%label%", label);
            return;
        }
        String what = args[2].toLowerCase(Locale.ROOT);
        String value = String.join(" ", Arrays.asList(args).subList(3, args.length));
        boolean on = value.equalsIgnoreCase("on") || value.equalsIgnoreCase("true") || value.equalsIgnoreCase("yes");
        ConfigurationSection before = this.snapshot(trader);
        switch (what) {
            case "name" -> trader.name = value;
            case "entity", "type" -> {
                try {
                    EntityType type = EntityType.valueOf(value.toUpperCase(Locale.ROOT));
                    if (!mobAllowed(type)) {
                        throw new IllegalArgumentException();
                    }
                    trader.entity = type.name();
                } catch (IllegalArgumentException exception) {
                    this.send(sender, "trader-unknown-kind", "%input%", value, "%presets%", String.join(", ", this.presetIds()));
                    return;
                }
            }
            case "profession" -> trader.profession = value.toUpperCase(Locale.ROOT);
            case "villager-type", "biome" -> trader.villagerType = value.toUpperCase(Locale.ROOT);
            case "baby" -> trader.baby = on;
            case "look" -> trader.look = on;
            case "hologram" -> {
                // on — надпись, name — только имя, off — ничего / on — the label, name — the name only, off — nothing
                // title — только имя с переливом и фоном / the name only, with its shimmer and background
                trader.titleOnly = value.equalsIgnoreCase("title");
                trader.hologram = on || trader.titleOnly;
                trader.nameless = !trader.hologram && !value.equalsIgnoreCase("name");
            }
            case "mode" -> {
                if (!MODES.contains(value.toLowerCase(Locale.ROOT))) {
                    this.send(sender, "trader-set-usage", "%label%", label);
                    return;
                }
                trader.mode = value.toLowerCase(Locale.ROOT);
            }
            case "action" -> {
                if (!Actions.valid(value)) {
                    this.send(sender, "holo-unknown-arg", "%input%", value, "%options%", String.join(", ", Actions.NAMES));
                    return;
                }
                trader.action = value;
                trader.mode = "action";
                // NPC кейса с именем по умолчанию получает название кейса (переводится) / a case NPC with the default name takes the case name
                if (Actions.base(value).equals("case") && trader.name.equalsIgnoreCase("&e" + trader.id)) {
                    Cases.Template template = this.plugin.extras().cases().template(value.substring(value.indexOf(':') + 1).split(":")[0].trim());
                    if (template != null) {
                        trader.name = template.name;
                    }
                }
                // NPC игры казино получает её название (переводится) / a casino game NPC takes the game's name (translated)
                if (Actions.base(value).equals("casino") && value.contains(":")
                        && (trader.name.equalsIgnoreCase("&e" + trader.id) || trader.name.equals("{t:trader-preset-croupier}") || trader.name.startsWith("{t:casino-game-"))
                        && this.plugin.extras().casino().game(value.substring(value.indexOf(':') + 1).split(":")[0]) != null) {
                    trader.name = "{t:casino-game-" + value.substring(value.indexOf(':') + 1).split(":")[0].trim().toLowerCase(java.util.Locale.ROOT) + "}";
                }
            }
            case "currency" -> {
                var currency = this.plugin.service().currencyManager().get(value);
                if (currency == null) {
                    this.send(sender, "unknown-currency", "%input%", value, "%currencies%", String.join(", ", this.plugin.service().currencyManager().ids()));
                    return;
                }
                trader.currency = currency.id();
            }
            case "subtitle" -> trader.subtitle = value.equalsIgnoreCase("none") ? new ArrayList<>() : new ArrayList<>(List.of(value.split("\\\\n")));
            case "label" -> {
                // шаблон голограммы для надписи: default — общий, off — простая надпись
                // a hologram template for the label: default — the shared one, off — the simple label
                String chosen = value.toLowerCase(Locale.ROOT);
                Holograms holograms = this.plugin.extras().holograms();
                if (chosen.equals("default") || chosen.equals("on")) {
                    trader.label = "";
                } else if (chosen.equals("off") || chosen.equals("none")) {
                    trader.label = "off";
                } else if (holograms != null && holograms.hasTemplate(chosen)) {
                    trader.label = chosen;
                } else {
                    this.send(sender, "holo-unknown-template", "%input%", value, "%label%", "ibholo",
                            "%templates%", holograms == null ? "-" : String.join(", ", holograms.templateIds()));
                    return;
                }
            }
            case "hint" -> trader.hint = value.equalsIgnoreCase("on") || value.equalsIgnoreCase("default") ? ""
                    : value.equalsIgnoreCase("none") ? "off" : value;
            case "title-style", "background", "background-mode", "scale", "line-spacing", "padding", "padding-top", "padding-bottom", "facing", "two-sided" -> {
                // вид надписи из редактора — то же, что /ibtrader holo <id> … / the label's look from the editor, same as /ibtrader holo <id> …
                Holograms holograms = this.plugin.extras().holograms();
                String checked = value.equalsIgnoreCase("default") || holograms == null ? value : holograms.checkLook(sender, what, value);
                if (checked == null) {
                    return;
                }
                if (value.equalsIgnoreCase("default")) {
                    trader.holo.remove(what);
                } else {
                    trader.holo.put(what, checked);
                }
                this.despawn(trader);
            }
            default -> {
                this.send(sender, "trader-set-usage", "%label%", label);
                return;
            }
        }
        this.changed(trader);
        this.remember(sender, "edit", trader.id, before);
        this.send(sender, "trader-changed", "%name%", trader.id);
    }

    /**
     * 1.5.2: /ibtrader holo <id|all> <настройка> <значение> — надпись одного NPC (или всех), даже если он давно стоит.
     * 1.5.2: /ibtrader holo <id|all> <setting> <value> — the label of one NPC (or all), even one placed long ago.
     */
    private void holo(CommandSender sender, String label, String[] args) {
        List<Trader> targets = new ArrayList<>();
        if (args.length > 1 && args[1].equalsIgnoreCase("all")) {
            synchronized (this.traders) {
                targets.addAll(this.traders.values());
            }
        } else {
            Trader one = this.need(sender, args.length > 1 ? args[1] : "");
            if (one == null) {
                return;
            }
            targets.add(one);
        }
        String key = args.length > 2 ? args[2].toLowerCase(Locale.ROOT) : "";
        String value = args.length > 3 ? String.join(" ", Arrays.asList(args).subList(3, args.length)) : "";
        if (key.isEmpty()) {
            for (Trader trader : targets) {
                this.send(sender, "label-now", "%name%", trader.id, "%value%", trader.nameless ? "off" : trader.hologram ? (trader.titleOnly ? "title, " : "") + LabelLook.describe(trader.holo) : "name");
            }
            this.send(sender, "label-usage", "%label%", label + " holo", "%keys%", "on, title, name, off, default, height, x, z, text, " + String.join(", ", Holograms.LOOK));
            return;
        }
        boolean reset = value.equalsIgnoreCase("default");
        if (Holograms.LOOK.contains(key)) {
            Holograms holograms = this.plugin.extras().holograms();
            String checked = value.isEmpty() ? null : reset || holograms == null ? value : holograms.checkLook(sender, key, value);
            if (checked == null) {
                if (value.isEmpty()) {
                    this.send(sender, "label-usage", "%label%", label + " holo", "%keys%", key);
                }
                return;
            }
            for (Trader trader : targets) {
                if (reset) {
                    trader.holo.remove(key);
                } else {
                    trader.holo.put(key, checked);
                }
                this.despawn(trader);
            }
        } else {
            boolean single = List.of("on", "off", "name", "title", "default", "reset").contains(key);
            String wrong = single ? null : LabelLook.change(new LinkedHashMap<>(), key, value);
            if (wrong != null) {
                this.send(sender, "label-usage", "%label%", label + " holo", "%keys%", wrong.isEmpty()
                        ? "on, title, name, off, default, height, x, z, text, " + String.join(", ", Holograms.LOOK) : key + ": " + wrong);
                return;
            }
            for (Trader trader : targets) {
                if (single) {
                    trader.hologram = !key.equals("off") && !key.equals("name");
                    trader.titleOnly = key.equals("title");
                    trader.nameless = key.equals("off");
                    if (key.equals("default") || key.equals("reset")) {
                        trader.holo.clear();
                    }
                } else {
                    LabelLook.change(trader.holo, key, value);
                }
                this.despawn(trader);
            }
        }
        this.save();
        this.send(sender, "label-changed", "%name%", targets.size() == 1 ? targets.get(0).id : "all (" + targets.size() + ")", "%value%",
                (key + " " + value).trim());
        if (!this.allLabels().equals("true")) {
            this.send(sender, "label-all-off", "%path%", "traders.hologram");
        }
    }

    /** Сколько торговцев (для тестов). / Trader count. */
    public int count() {
        synchronized (this.traders) {
            return this.traders.size();
        }
    }

    /** Для тестов: цена продажи с плавающей ценой. / For tests. */
    BigDecimal testSellPrice(String id, int index) {
        return this.sellPrice(this.get(id), index);
    }

    /** Для тестов: отметить проданное. / For tests. */
    void testSold(String id, int index, int count) {
        this.state(id).sold.merge(index, count, Integer::sum);
    }

    /** Заготовки (для тестов). / Presets (for tests). */
    Map<String, Integer> presetOfferCounts() {
        Map<String, Integer> counts = new HashMap<>();
        for (String id : this.presetIds()) {
            ConfigurationSection section = this.presets.getConfigurationSection(id);
            counts.put(id, section == null ? 0 : section.getMapList("offers").size() + section.getMapList("trades").size());
        }
        return counts;
    }

    static void dressUp(Villager villager, String profession) {
        try {
            villager.setProfession(org.bukkit.Registry.VILLAGER_PROFESSION.get(org.bukkit.NamespacedKey.minecraft(profession.toLowerCase(Locale.ROOT))));
            villager.setVillagerLevel(5);
        } catch (RuntimeException ignored) {
            // неизвестная профессия / unknown profession
        }
    }
}

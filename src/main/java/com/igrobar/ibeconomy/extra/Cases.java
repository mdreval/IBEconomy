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
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

/**
 * Кейсы без других плагинов: блок на карте (или меню из NPC, голограммы, /ibe open) с призами по шансам.
 * Открытие ключом (предмет или виртуальный), за деньги карты или донат-валюту, бесплатно раз в N часов; гарантия
 * редкого приза, дневной лимит, привилегии LuckPerms на время (ниже имеющейся — перекрут или возврат), магические
 * тотемы со сроком. Анимация над блоком или рулетка в меню. Шаблоны — cases-templates.yml, поставленные — cases.yml.
 * Cases without other plugins: a block on the map (or a menu from an NPC, hologram, /ibe open) with prizes by chance.
 * Opened with a key (item or virtual), for map money or donation currency, free every N hours; a rare-prize guarantee,
 * a daily limit, timed LuckPerms ranks (lower than owned — re-roll or refund), magic totems with a time limit.
 * Animation above the block or a roulette menu. Templates — cases-templates.yml, placed ones — cases.yml.
 */
public final class Cases extends Feature implements Listener {

    /** Редкость. / A rarity. */
    record Rarity(String id, String name, String color, boolean broadcast, int order) {
    }

    /** Привилегия. / A rank. */
    record Rank(String id, String name, int weight, String group, String give, String forever) {
    }

    /** Магический тотем. / A magic totem. */
    static final class Totem {
        String id;
        String name = "";
        Material item = Material.SUNFLOWER;
        int days = 3;
        final List<String> effects = new ArrayList<>();
        double sellBonus;
        boolean keep;
    }

    /** Приз. / A reward. */
    static final class Reward {
        int index;
        String rarity = "common";
        int weight = 1;
        ItemStack item;
        BigDecimal money;
        String currency = "";
        String rank = "";
        String time = "";
        String key = "";
        int amount = 1;
        String totem = "";
        String kit = "";
        int days;
        int xp;
        final List<String> commands = new ArrayList<>();
        String name = "";
        String icon = "";
        String itemSpec = "";
    }

    /** Шаблон кейса. / A case template. */
    static final class Template {
        String id;
        String name = "";
        Material icon = Material.CHEST;
        boolean key = true;
        BigDecimal price = BigDecimal.ZERO;
        String currency = "";
        int freeHours;
        int dailyLimit;
        int pityEvery;
        String pityRarity = "epic";
        /** Эффект частиц вокруг кейса (пусто — из config.yml). / The particle effect (empty — config.yml). */
        String effect = "";
        String effectColor = "";
        /** Анимация открытия (пусто — из config.yml). / The opening animation (empty — config.yml). */
        String animation = "";
        /** Что над кейсом: none, key, preview (пусто — из config.yml). / What floats above: none, key, preview. */
        String above = "";
        /** Голограмма над кейсом (null — из config.yml). / The hologram above the case (null — config.yml). */
        Boolean hologram;
        final List<Reward> rewards = new ArrayList<>();
        /** 1.5.0: свои призы карт: имя карты из файла → призы. / A map's own prizes: the map name from the file → prizes. */
        final Map<String, List<Reward>> maps = new LinkedHashMap<>();
        /** Шаблон, от которого сделан этот вид для карты (null — сам шаблон). / The template this per-map view comes from. */
        Template root;

        /** Тот же кейс с другими призами: ключ, цена и вид общие. / The same case with other prizes: key, price and look are shared. */
        Template with(List<Reward> prizes) {
            Template copy = new Template();
            copy.id = this.id;
            copy.name = this.name;
            copy.icon = this.icon;
            copy.key = this.key;
            copy.price = this.price;
            copy.currency = this.currency;
            copy.freeHours = this.freeHours;
            copy.dailyLimit = this.dailyLimit;
            copy.pityEvery = this.pityEvery;
            copy.pityRarity = this.pityRarity;
            copy.effect = this.effect;
            copy.effectColor = this.effectColor;
            copy.animation = this.animation;
            copy.above = this.above;
            copy.hologram = this.hologram;
            copy.rewards.addAll(prizes);
            copy.maps.putAll(this.maps);
            copy.root = this;
            return copy;
        }
    }

    /**
     * Номера призов карты начинаются отсюда, чтобы ждущий приз из общего списка не спутался с призом карты.
     * Indexes of a map's prizes start here, so a waiting prize of the common list is never mixed up with a map's prize.
     */
    static final int MAP_INDEX = 10_000;

    /** Эффекты частиц. / Particle effects. */
    static final List<String> EFFECTS = List.of("helix", "ring", "vortex", "beacon", "sparkle", "flame", "none");
    /** Что над кейсом. / What floats above a case. */
    static final List<String> ABOVE = List.of("none", "key", "preview", "icon");

    /** Поставленный кейс. / A placed case. */
    static final class Placed {
        String id;
        String template;
        Location block;
        /** Карта, на которую идут цена и деньги-призы (null — карта, где стоит кейс). / The map the price and money prizes go to. */
        String map;
        /** 1.5.2: своя надпись этого блока. / This block's own label look. */
        final Map<String, String> holo = new LinkedHashMap<>();
    }

    /** Сущности над блоком. / Entities above the block. */
    static final class View {
        TextDisplay label;
        ItemDisplay icon;
        org.bukkit.entity.Interaction area;
        String applied;
        volatile boolean watched;
        volatile boolean busy;
        volatile String prize;
        float angle;
        int preview;
        int effectStep;
    }

    /** Чем заплачено. / How it was paid. */
    enum Paid { KEY_VIRTUAL, KEY_ITEM, MONEY, FREE, ADMIN }

    private final NamespacedKey tag;
    private final NamespacedKey keyTag;
    private final NamespacedKey totemTag;
    private final NamespacedKey untilTag;
    private final Map<String, Rarity> rarities = new LinkedHashMap<>();
    private final Map<String, Rank> ranks = new LinkedHashMap<>();
    private final Map<String, Totem> totems = new LinkedHashMap<>();
    private final Map<String, Template> templates = new LinkedHashMap<>();
    private final Map<String, Placed> placed = new LinkedHashMap<>();
    private final Map<String, View> views = new ConcurrentHashMap<>();
    private final Map<UUID, Long> opening = new ConcurrentHashMap<>();
    /** Карта текущего открытия (для выдачи приза в конце анимации). / The map of the current opening (for the prize at the end). */
    private final Map<UUID, String> openMaps = new ConcurrentHashMap<>();
    private final Map<UUID, Long> lastClick = new ConcurrentHashMap<>();
    private final Map<UUID, Object> locks = new ConcurrentHashMap<>();
    /** Ключи-предметы в инвентаре для плейсхолдеров (считаются в потоке игрока). / Key items for placeholders (counted on the player's thread). */
    private final Map<UUID, Map<String, Integer>> itemKeyCache = new ConcurrentHashMap<>();
    private final Map<UUID, Long> itemKeyCounted = new ConcurrentHashMap<>();
    private Tasks.Handle secondTask;
    private Tasks.Handle frameTask;
    private Tasks.Handle totemTask;
    private volatile long frame;
    private long totemTicks;
    private File file;
    private File templatesFile;

    public Cases(IBEconomy plugin) {
        super(plugin);
        this.tag = new NamespacedKey(plugin, "ibcase");
        this.keyTag = new NamespacedKey(plugin, "ibcase_key");
        this.totemTag = new NamespacedKey(plugin, "ibcase_totem");
        this.untilTag = new NamespacedKey(plugin, "ibcase_until");
    }

    @Override
    protected String path() {
        return "cases";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    // ------------------------------------------------------------------ loading

    @Override
    protected void reloaded() {
        this.file = this.plugin.file("cases.yml");
        this.templatesFile = this.plugin.file("cases-templates.yml");
        this.despawnAll();
        if (!this.templatesFile.isFile() && this.plugin.getResource("cases-templates.yml") != null) {
            this.plugin.saveFile("cases-templates.yml");
        }
        if (!this.file.isFile() && this.plugin.getResource("cases.yml") != null) {
            this.plugin.saveFile("cases.yml");
        }
        YamlConfiguration builtIn = this.resource("cases-templates.yml");
        YamlConfiguration own = YamlConfiguration.loadConfiguration(this.templatesFile);
        // имена items и total заняты плейсхолдерами — такой кейс переименовывается (items → items1)
        // the names items and total belong to the placeholders — such a case is renamed (items → items1)
        Map<String, String> renamed = renameReserved(own);
        if (!renamed.isEmpty()) {
            try {
                own.save(this.templatesFile);
            } catch (IOException exception) {
                this.plugin.getLogger().warning("Could not save cases-templates.yml: " + exception.getMessage());
            }
            renamed.forEach((from, to) -> this.plugin.getLogger().warning("cases-templates.yml: the case name '" + from
                    + "' is taken by placeholders, the case was renamed to '" + to + "'."));
        }
        this.rarities.clear();
        this.ranks.clear();
        this.totems.clear();
        this.templates.clear();
        for (YamlConfiguration source : List.of(builtIn, own)) {
            ConfigurationSection section = source.getConfigurationSection("rarities");
            if (section != null) {
                for (String id : section.getKeys(false)) {
                    ConfigurationSection r = section.getConfigurationSection(id);
                    if (r != null) {
                        String key = lower(id);
                        this.rarities.put(key, new Rarity(key, r.getString("name", id), r.getString("color", "&7"),
                                r.getBoolean("broadcast", false), r.getInt("order", 1)));
                    }
                }
            }
            section = source.getConfigurationSection("ranks");
            if (section != null) {
                for (String id : section.getKeys(false)) {
                    ConfigurationSection r = section.getConfigurationSection(id);
                    if (r != null) {
                        String key = lower(id);
                        this.ranks.put(key, new Rank(key, r.getString("name", id), r.getInt("weight", 0), r.getString("group", key),
                                r.getString("give", ""), r.getString("give-forever", "")));
                    }
                }
            }
            section = source.getConfigurationSection("totems");
            if (section != null) {
                for (String id : section.getKeys(false)) {
                    ConfigurationSection t = section.getConfigurationSection(id);
                    if (t != null) {
                        Totem totem = new Totem();
                        totem.id = lower(id);
                        totem.name = t.getString("name", id);
                        totem.item = Menu.material(t.getString("item"), Material.SUNFLOWER);
                        totem.days = Math.max(0, t.getInt("days", 3));
                        totem.effects.addAll(t.getStringList("effects"));
                        totem.sellBonus = Math.max(0, t.getDouble("sell-bonus", 0));
                        totem.keep = t.getBoolean("keep-inventory", false);
                        this.totems.put(totem.id, totem);
                    }
                }
            }
            section = source.getConfigurationSection("cases");
            if (section != null) {
                for (String id : section.getKeys(false)) {
                    ConfigurationSection c = section.getConfigurationSection(id);
                    if (c != null) {
                        this.templates.put(lower(id), readTemplate(lower(id), c));
                    }
                }
            }
        }
        for (Template template : this.templates.values()) {
            for (String map : template.maps.keySet()) {
                if (this.plugin.service() != null && this.plugin.service().groups().resolve(map.trim()) == null) {
                    this.plugin.getLogger().warning("cases-templates.yml: " + template.id + " -> maps: no map '" + map
                            + "' in world-groups, its prizes are not used. Maps: " + String.join(", ", this.plugin.service().groups().names()));
                }
            }
        }
        synchronized (this.placed) {
            this.placed.clear();
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file);
            ConfigurationSection section = yaml.getConfigurationSection("cases");
            if (section != null) {
                for (String id : section.getKeys(false)) {
                    ConfigurationSection entry = section.getConfigurationSection(id);
                    World world = entry == null ? null : Bukkit.getWorld(entry.getString("world", ""));
                    if (world == null) {
                        continue;
                    }
                    Placed one = new Placed();
                    one.id = lower(id);
                    one.template = lower(entry.getString("template", ""));
                    one.template = renamed.getOrDefault(one.template, one.template);
                    one.block = new Location(world, entry.getInt("x"), entry.getInt("y"), entry.getInt("z"));
                    String map = entry.getString("map", "");
                    one.map = map.isBlank() ? null : map;
                    one.holo.putAll(LabelLook.read(entry.getConfigurationSection("holo")));
                    this.placed.put(one.id, one);
                }
            }
        }
        if (!renamed.isEmpty()) {
            this.savePlaced();
        }
        this.cancelTasks();
        if (this.enabled) {
            this.secondTask = this.plugin.tasks().asyncTimer(this::second, 40L, 20L);
            this.frameTask = this.plugin.tasks().globalTimer(this::frame, 45L, 2L);
            this.totemTask = this.plugin.tasks().globalTimer(this::totemTick, 60L, 40L);
        }
    }

    private void cancelTasks() {
        for (Tasks.Handle handle : new Tasks.Handle[] {this.secondTask, this.frameTask, this.totemTask}) {
            if (handle != null) {
                handle.cancel();
            }
        }
        this.secondTask = null;
        this.frameTask = null;
        this.totemTask = null;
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

    static Template readTemplate(String id, ConfigurationSection c) {
        return readTemplate(id, c, null);
    }

    /** Глубокая копия раздела в обычные Map. / A deep copy of a section into plain maps. */
    static Map<String, Object> deepCopy(ConfigurationSection section) {
        Map<String, Object> out = new LinkedHashMap<>();
        if (section == null) {
            return out;
        }
        for (String key : section.getKeys(false)) {
            Object value = section.get(key);
            out.put(key, value instanceof ConfigurationSection inner ? deepCopy(inner) : copyValue(value));
        }
        return out;
    }

    /** Копия списков и Map, иначе в yml появятся ссылки &id001. / A copy of lists and maps, or yml would get &id001 links. */
    static Object copyValue(Object value) {
        if (value instanceof List<?> list) {
            List<Object> out = new ArrayList<>();
            list.forEach(each -> out.add(copyValue(each)));
            return out;
        }
        if (value instanceof Map<?, ?> map) {
            Map<Object, Object> out = new LinkedHashMap<>();
            map.forEach((key, each) -> out.put(key, copyValue(each)));
            return out;
        }
        return value instanceof ItemStack stack ? stack.clone() : value;
    }

    /** Имена, занятые плейсхолдерами (%ibeco_case_keys_items%, _total%). / Names taken by the placeholders. */
    static final List<String> RESERVED = List.of("items", "total");

    /** Годится ли имя для нового кейса. / Whether a name fits a new case. */
    static boolean validTemplateId(String id) {
        return id != null && id.matches("[a-z0-9_-]{1,32}") && !RESERVED.contains(id);
    }

    /**
     * Переименовать кейсы с занятыми именами: items → items1 (или items2, если items1 уже есть).
     * Rename cases with taken names: items → items1 (or items2 if items1 exists). Returns old → new.
     */
    static Map<String, String> renameReserved(YamlConfiguration yaml) {
        Map<String, String> renamed = new LinkedHashMap<>();
        ConfigurationSection cases = yaml.getConfigurationSection("cases");
        if (cases == null) {
            return renamed;
        }
        for (String id : new ArrayList<>(cases.getKeys(false))) {
            if (!RESERVED.contains(lower(id))) {
                continue;
            }
            int n = 1;
            while (cases.contains(lower(id) + n)) {
                n++;
            }
            String to = lower(id) + n;
            cases.createSection(to, deepCopy(cases.getConfigurationSection(id)));
            cases.set(id, null);
            renamed.put(lower(id), to);
        }
        return renamed;
    }

    /**
     * base — встроенный шаблон с тем же именем: из него берутся настройки, которых нет в файле сервера
     * (effect, effect-color, above, hologram), — старый файл получает их без правок.
     * base — the built-in template of the same name: settings missing from the server's file come from it.
     */
    static Template readTemplate(String id, ConfigurationSection c, ConfigurationSection base) {
        Template template = new Template();
        template.id = id;
        template.name = c.getString("name", id);
        template.icon = material(c.getString("icon"), Material.CHEST);
        // своя настройка шаблона важнее config.yml; нет строки или неизвестное значение — из config.yml
        // the template's own setting wins over config.yml; no line or an unknown value — from config.yml
        String effect = lower(c.getString("effect", base == null ? "" : base.getString("effect", ""))).trim();
        template.effect = EFFECTS.contains(effect) ? effect : "";
        template.effectColor = c.getString("effect-color", base == null ? "" : base.getString("effect-color", "")).trim();
        String animation = lower(c.getString("animation", base == null ? "" : base.getString("animation", ""))).trim();
        if (animation.equals("block")) {
            animation = "circle";
        }
        template.animation = BLOCK_ANIMATIONS.contains(animation) ? animation : "";
        String above = lower(c.getString("above", base == null ? "" : base.getString("above", ""))).trim();
        template.above = ABOVE.contains(above) ? above : "";
        if (c.contains("hologram")) {
            template.hologram = c.getBoolean("hologram");
        } else if (base != null && base.contains("hologram")) {
            template.hologram = base.getBoolean("hologram");
        }
        template.key = c.getBoolean("key", true);
        template.price = nonNegative(c.getString("price", "0"));
        template.currency = c.getString("currency", "");
        template.freeHours = Math.max(0, c.getInt("free-every-hours", 0));
        template.dailyLimit = Math.max(0, c.getInt("daily-limit", 0));
        ConfigurationSection pity = c.getConfigurationSection("pity");
        if (pity != null) {
            template.pityEvery = Math.max(0, pity.getInt("every", 0));
            template.pityRarity = lower(pity.getString("rarity", "epic"));
        }
        template.rewards.addAll(readRewards(c.getMapList("rewards"), 0));
        ConfigurationSection maps = c.getConfigurationSection("maps");
        if (maps != null) {
            for (String map : maps.getKeys(false)) {
                // maps: {anarchy: {rewards: [...]}} или сразу список / or a list right away
                List<Map<?, ?>> list = maps.isList(map) ? maps.getMapList(map) : maps.getMapList(map + ".rewards");
                template.maps.put(map, readRewards(list, MAP_INDEX));
            }
        }
        return template;
    }

    private static List<Reward> readRewards(List<Map<?, ?>> list, int first) {
        List<Reward> rewards = new ArrayList<>();
        int index = first;
        for (Map<?, ?> map : list) {
            YamlConfiguration one = new YamlConfiguration();
            map.forEach((k, v) -> one.set(String.valueOf(k), v));
            Reward reward = new Reward();
            reward.index = index++;
            reward.rarity = lower(one.getString("rarity", "common"));
            reward.weight = Math.max(0, one.getInt("weight", 1));
            reward.item = safeItem(one.get("item"));
            reward.itemSpec = one.contains("item") ? String.valueOf(one.get("item")) : "";
            if (one.contains("money")) {
                reward.money = nonNegative(one.getString("money", "0"));
            }
            reward.currency = one.getString("currency", "");
            reward.rank = lower(one.getString("rank", ""));
            reward.time = one.getString("time", "");
            reward.key = lower(one.getString("key", ""));
            reward.amount = Math.max(1, one.getInt("amount", 1));
            reward.totem = lower(one.getString("totem", ""));
            reward.kit = lower(one.getString("kit", ""));
            reward.days = Math.max(0, one.getInt("days", 0));
            reward.xp = Math.max(0, one.getInt("xp", 0));
            reward.commands.addAll(one.getStringList("commands"));
            if (one.isString("command")) {
                reward.commands.add(one.getString("command"));
            }
            reward.name = one.getString("name", "");
            reward.icon = one.getString("icon", "");
            if (reward.item == null && absent(reward)) {
                reward.weight = 0; // 1.5.5: приза нет в версии сервера — не показывается и не выпадает / not on this version: neither shown nor won
            }
            rewards.add(reward);
        }
        return rewards;
    }

    /** Приз — только предмет, которого в этой версии нет. / The prize is only an item this version doesn't have. */
    private static boolean absent(Reward reward) {
        try {
            return Menu.missing(reward.itemSpec) && reward.money == null && reward.rank.isEmpty() && reward.key.isEmpty() && reward.totem.isEmpty()
                    && reward.kit.isEmpty() && reward.xp <= 0 && reward.commands.isEmpty();
        } catch (Throwable exception) {
            return false; // тесты без сервера / tests without a server
        }
    }

    /** Предмет или null, если реестр предметов недоступен (тесты без сервера). / An item or null without a registry. */
    static ItemStack safeItem(Object value) {
        try {
            return item(value);
        } catch (Throwable exception) {
            return null;
        }
    }

    private static Material material(String name, Material fallback) {
        try {
            return Menu.material(name, fallback);
        } catch (Throwable exception) {
            return fallback;
        }
    }

    private static BigDecimal nonNegative(String text) {
        BigDecimal value = Money.parse(text);
        return value == null || value.signum() < 0 ? BigDecimal.ZERO : value;
    }

    /** Предмет: "DIAMOND", "DIAMOND:16" или сохранённый целиком. / An item: material, material:amount or a saved stack. */
    static ItemStack item(Object value) {
        if (value instanceof ItemStack stack) {
            return stack.clone();
        }
        if (value instanceof ConfigurationSection section) {
            ItemStack stack = section.getItemStack("stack");
            return stack == null ? null : stack.clone();
        }
        if (value instanceof Map<?, ?> map && (map.containsKey("v") || map.containsKey("type"))) {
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
        if (text.startsWith("data:")) { // 1.6.0: вещь целиком из редактора / a whole item from the editor
            return Signs.decode(text.substring(5));
        }
        int amount = 1;
        int colon = text.lastIndexOf(':');
        if (colon > 0 && text.substring(colon + 1).matches("\\d+")) {
            amount = Integer.parseInt(text.substring(colon + 1));
            text = text.substring(0, colon);
        }
        Material material = Material.matchMaterial(text);
        return material == null || material.isAir() ? null : new ItemStack(material, Math.max(1, Math.min(material.getMaxStackSize(), amount)));
    }

    private void savePlaced() {
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file);
        Map<String, ConfigurationSection> waiting = new LinkedHashMap<>();
        ConfigurationSection saved = yaml.getConfigurationSection("cases");
        if (saved != null) {
            for (String id : saved.getKeys(false)) {
                ConfigurationSection entry = saved.getConfigurationSection(id);
                if (entry != null && Bukkit.getWorld(entry.getString("world", "")) == null && this.placedCase(id) == null) {
                    waiting.put(id, entry); // мир ещё не загружен / the world is not loaded yet
                }
            }
        }
        yaml.set("cases", null);
        waiting.forEach((id, entry) -> yaml.set("cases." + id, entry));
        synchronized (this.placed) {
            for (Placed one : this.placed.values()) {
                String base = "cases." + one.id;
                yaml.set(base + ".world", one.block.getWorld().getName());
                yaml.set(base + ".x", one.block.getBlockX());
                yaml.set(base + ".y", one.block.getBlockY());
                yaml.set(base + ".z", one.block.getBlockZ());
                yaml.set(base + ".template", one.template);
                yaml.set(base + ".map", one.map);
                yaml.set(base + ".holo", LabelLook.forFile(one.holo));
            }
        }
        if (yaml.getConfigurationSection("cases") == null) {
            yaml.createSection("cases");
        }
        try {
            yaml.save(this.file);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not save cases.yml: " + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------ lookups

    Placed placedCase(String id) {
        synchronized (this.placed) {
            return id == null ? null : this.placed.get(lower(id));
        }
    }

    private Placed at(Block block) {
        synchronized (this.placed) {
            for (Placed one : this.placed.values()) {
                if (one.block.getWorld().equals(block.getWorld()) && one.block.getBlockX() == block.getX()
                        && one.block.getBlockY() == block.getY() && one.block.getBlockZ() == block.getZ()) {
                    return one;
                }
            }
        }
        return null;
    }

    // ------------------------------------------------------------------ 1.5.1: для редактора мышкой / for the mouse editor

    List<String> rarityIds() {
        return new ArrayList<>(this.rarities.keySet());
    }

    List<String> rankIds() {
        return new ArrayList<>(this.ranks.keySet());
    }

    List<String> totemIds() {
        return new ArrayList<>(this.totems.keySet());
    }

    Material totemIcon(String id) {
        Totem totem = this.totems.get(lower(id));
        return totem == null ? Material.SUNFLOWER : totem.item;
    }

    String rarityName(String id, CommandSender viewer) {
        Rarity rarity = this.rarity(id);
        return Text.color(rarity.color() + this.text(rarity.name(), viewer));
    }

    String prizeName(Reward reward, CommandSender viewer) {
        return Text.color(this.rarity(reward.rarity).color() + this.rewardName(reward, this.plugin.lang().languageOf(viewer)));
    }

    /** Изменить шаблон в файле и перечитать его. / Change a template in the file and re-read it. */
    boolean edit(String id, java.util.function.Consumer<YamlConfiguration> change) {
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.templatesFile);
        this.copyBuiltIn(yaml, id);
        change.accept(yaml);
        return this.saveTemplates(yaml, id);
    }

    /** Изменить список призов: group — карта, null — общие. / Change a prize list: group — the map, null — the common ones. */
    boolean editPrizes(String id, String group, java.util.function.Consumer<List<Map<?, ?>>> change) {
        Template template = this.template(id);
        return template != null && this.edit(id, yaml -> {
            String path = this.rewardsPath(template, group);
            List<Map<?, ?>> list = prizes(yaml, path);
            change.accept(list);
            yaml.set(path, list);
        });
    }

    boolean hasRank(String id) {
        return this.ranks.containsKey(lower(id));
    }

    boolean hasTotem(String id) {
        return this.totems.containsKey(lower(id));
    }

    Template template(String id) {
        return id == null ? null : this.templates.get(lower(id));
    }

    public List<String> templateIds() {
        return new ArrayList<>(this.templates.keySet());
    }

    public List<String> placedIds() {
        synchronized (this.placed) {
            return new ArrayList<>(this.placed.keySet());
        }
    }

    /** {t:ключ} → текст на языке. / {t:key} → a text in the language. */
    private String text(String text, String language) {
        return Traders.translate(text, key -> this.plugin.lang().raw(language, key));
    }

    private String text(String text, CommandSender viewer) {
        return this.text(text, this.plugin.lang().languageOf(viewer));
    }

    private String serverText(String text) {
        return this.text(text, this.plugin.lang().serverLanguage());
    }

    /** Название шаблона для кнопок и голограмм. / Template name for buttons and holograms. */
    public String displayName(String id, CommandSender viewer) {
        Template template = this.template(id);
        return template == null ? null : Text.color(this.text(template.name, viewer));
    }

    private Rarity rarity(String id) {
        Rarity rarity = this.rarities.get(lower(id));
        return rarity == null ? new Rarity(lower(id), id, "&7", false, 1) : rarity;
    }

    private Currency currencyOf(String id) {
        return this.currency(id == null || id.isBlank() ? null : id);
    }

    /**
     * Карта кейса: своя (/ibcase create … <карта>), иначе карта мира кейса; без кейса — карта игрока.
     * The case's map: its own, else the map of its world; without a placed case — the player's map.
     */
    String mapOf(Placed one, Player player) {
        if (one == null && player != null) {
            PlayMap chosen = this.playMaps.get(player.getUniqueId());
            if (chosen != null && chosen.until() >= System.currentTimeMillis()) {
                return chosen.group();
            }
        }
        String group = one == null ? this.plugin.service().groupOf(player.getUniqueId())
                : one.map != null ? one.map : this.plugin.service().groups().groupOf(one.block.getWorld().getName());
        return group == null ? WorldGroups.DEFAULT_GROUP : group;
    }

    /** Работают ли кейсы за эту карту (cases.disabled-maps). / Whether cases work for this map. */
    boolean mapAllowed(String group) {
        for (String entry : this.config.getStringList("disabled-maps")) {
            String resolved = this.plugin.service().groups().resolve(entry);
            if (entry.equalsIgnoreCase(group) || (resolved != null && resolved.equalsIgnoreCase(group))) {
                return false;
            }
        }
        return true;
    }

    /** Сказать, что кейс за эту карту не работает (админу — как поставить заново). / Tell the case is closed for this map. */
    private boolean checkMap(Player player, Placed one) {
        String group = this.mapOf(one, player);
        if (this.mapAllowed(group)) {
            return true;
        }
        this.send(player, "case-map-off", "%map%", this.plugin.groupDisplayName(group, player));
        if (one != null && player.hasPermission("ibeconomy.case.admin")) {
            this.send(player, "case-map-off-admin", "%label%", this.commandName("ibcase"), "%name%", one.id, "%case%", one.template);
        }
        return false;
    }

    private String groupAt(Location location, Currency currency, Player player) {
        String group = location == null ? this.group(player.getUniqueId())
                : this.plugin.service().groups().groupOf(location.getWorld().getName());
        return currency.storageGroup(group == null ? WorldGroups.DEFAULT_GROUP : group);
    }

    // ------------------------------------------------------------------ reward texts and icons

    /** Название приза на языке. / Reward name in a language. */
    String rewardName(Reward reward, String language) {
        if (!reward.name.isBlank()) {
            return this.text(reward.name, language);
        }
        List<String> parts = new ArrayList<>();
        if (reward.item != null) {
            ItemMeta meta = reward.item.getItemMeta();
            String name = meta != null && meta.hasDisplayName() ? meta.getDisplayName() : pretty(reward.item.getType());
            parts.add(name + (reward.item.getAmount() > 1 ? " x" + reward.item.getAmount() : ""));
        }
        if (reward.money != null && reward.money.signum() > 0) {
            parts.add(this.currencyOf(reward.currency).format(reward.money));
        }
        if (!reward.rank.isEmpty()) {
            Rank rank = this.ranks.get(reward.rank);
            String name = rank == null ? reward.rank : this.text(rank.name(), language);
            parts.add(name + " &7(" + (reward.time.isBlank() ? this.plugin.lang().raw(language, "case-forever") : reward.time) + "&7)");
        }
        if (!reward.key.isEmpty()) {
            Template other = this.template(reward.key);
            parts.add(this.plugin.lang().raw(language, "case-reward-key", "%amount%", String.valueOf(reward.amount),
                    "%case%", other == null ? reward.key : this.text(other.name, language)));
        }
        if (!reward.totem.isEmpty()) {
            Totem totem = this.totems.get(reward.totem);
            int days = reward.days > 0 ? reward.days : totem == null ? 0 : totem.days;
            parts.add((totem == null ? reward.totem : this.text(totem.name, language)) + " &7(" + days + "d)");
        }
        if (!reward.kit.isEmpty()) {
            parts.add(this.plugin.lang().raw(language, "case-reward-kit", "%kit%", this.plugin.extras().joinKits().nameIn(reward.kit, language)));
        }
        if (reward.xp > 0) {
            parts.add(this.plugin.lang().raw(language, "case-reward-xp", "%levels%", String.valueOf(reward.xp)));
        }
        if (parts.isEmpty()) {
            parts.add("?");
        }
        return String.join(" &7+ &r", parts);
    }

    private static String pretty(Material material) {
        String name = material.name().toLowerCase(Locale.ROOT).replace('_', ' ');
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    /** Значок приза. / The reward icon. */
    ItemStack icon(Reward reward) {
        if (!reward.icon.isBlank()) {
            return new ItemStack(Menu.material(reward.icon, Material.PAPER));
        }
        if (reward.item != null) {
            return reward.item.clone();
        }
        if (!reward.rank.isEmpty()) {
            return new ItemStack(Material.NAME_TAG);
        }
        if (!reward.totem.isEmpty()) {
            Totem totem = this.totems.get(reward.totem);
            return new ItemStack(totem == null ? Material.TOTEM_OF_UNDYING : totem.item);
        }
        if (!reward.kit.isEmpty()) {
            return new ItemStack(this.plugin.extras().joinKits().iconOf(reward.kit));
        }
        if (!reward.key.isEmpty()) {
            return new ItemStack(Material.TRIPWIRE_HOOK);
        }
        if (reward.money != null) {
            return new ItemStack(this.currencyOf(reward.currency).id().equalsIgnoreCase("rubies") ? Material.EMERALD : Material.GOLD_INGOT);
        }
        if (reward.xp > 0) {
            return new ItemStack(Material.EXPERIENCE_BOTTLE);
        }
        return new ItemStack(Material.PAPER);
    }

    // ------------------------------------------------------------------ 1.5.0: a map's own prizes

    /** Имя карты в разделе maps шаблона (null — у карты нет своего списка). / The map's key in maps (null — no own list). */
    String mapKey(Template template, String group) {
        if (template == null || group == null) {
            return null;
        }
        for (String key : template.maps.keySet()) {
            String resolved = this.plugin.service().groups().resolve(key.trim());
            if (group.equalsIgnoreCase(resolved == null ? key.trim() : resolved)) {
                return key;
            }
        }
        return null;
    }

    /**
     * Кейс для карты: со своими призами, если они заданы (maps), иначе общий. Пустой список карты не считается.
     * The case for a map: with its own prizes when set (maps), otherwise the common ones. An empty map list doesn't count.
     */
    Template forMap(Template template, String group) {
        if (template == null) {
            return null;
        }
        Template root = template.root == null ? template : template.root;
        String key = this.mapKey(root, group);
        List<Reward> own = key == null ? null : root.maps.get(key);
        return own == null || own.stream().noneMatch(reward -> reward.weight > 0) ? root : root.with(own);
    }

    /** Приз по записи из ожидания. / The prize of a pending entry. */
    private Reward pendingReward(Template template, int index, String map) {
        if (template == null || index < 0) {
            return null;
        }
        String key = index >= MAP_INDEX ? this.mapKey(template, map) : null;
        List<Reward> list = index >= MAP_INDEX ? key == null ? List.of() : template.maps.get(key) : template.rewards;
        int at = index >= MAP_INDEX ? index - MAP_INDEX : index;
        return at < list.size() ? list.get(at) : null;
    }

    /** Номер приза для людей, с 1. / The prize number for people, from 1. */
    static int number(Reward reward) {
        return reward.index % MAP_INDEX + 1;
    }

    /** Шанс приза в процентах. / The reward chance in percent. */
    static double chance(Template template, Reward reward) {
        long total = 0;
        for (Reward each : template.rewards) {
            total += each.weight;
        }
        return total <= 0 ? 0 : reward.weight * 100.0 / total;
    }

    // ------------------------------------------------------------------ choosing a reward

    /** Старшая привилегия игрока (вес). / The player's highest rank weight. */
    int rankWeight(Player player) {
        int best = Integer.MIN_VALUE;
        for (Rank rank : this.ranks.values()) {
            String permission = "group." + rank.group();
            if (player.isPermissionSet(permission) && player.hasPermission(permission)) {
                best = Math.max(best, rank.weight());
            }
        }
        return best;
    }

    /**
     * Приз-привилегия, которая игроку не нужна: такая же, как у него (уже есть), или ниже. Повторно не выдаётся.
     * A rank reward the player doesn't need: the same as theirs (already owned) or lower. Never given again.
     */
    boolean lower(Reward reward, int ownWeight) {
        if (reward.rank.isEmpty() || ownWeight == Integer.MIN_VALUE) {
            return false;
        }
        Rank rank = this.ranks.get(reward.rank);
        return rank != null && rank.weight() <= ownWeight;
    }

    /**
     * Выбрать приз по весам. minOrder — гарантия (не ниже этой редкости), ownWeight — привилегия игрока: призы-привилегии
     * ниже неё не выпадают (перекрут). null — выбрать нечего.
     * Pick a reward by weight. minOrder — the guarantee (not below this rarity), ownWeight — the player's rank: lower
     * rank rewards are skipped (re-roll). null — nothing to pick.
     */
    Reward pick(Template template, int minOrder, int ownWeight, boolean skipLower) {
        return pick(template.rewards, id -> this.rarity(id).order(), reward -> skipLower && this.lower(reward, ownWeight), minOrder);
    }

    /** Выбор по весам без сервера (для тестов тоже). / Weighted pick without a server (tests too). */
    static Reward pick(List<Reward> rewards, java.util.function.ToIntFunction<String> order,
            java.util.function.Predicate<Reward> skip, int minOrder) {
        List<Reward> pool = new ArrayList<>();
        for (Reward reward : rewards) {
            if (reward.weight <= 0 || order.applyAsInt(reward.rarity) < minOrder || skip.test(reward)) {
                continue;
            }
            pool.add(reward);
        }
        if (pool.isEmpty()) {
            return minOrder > 0 ? pick(rewards, order, skip, 0) : null;
        }
        long total = 0;
        for (Reward reward : pool) {
            total += reward.weight;
        }
        long roll = ThreadLocalRandom.current().nextLong(total);
        for (Reward reward : pool) {
            roll -= reward.weight;
            if (roll < 0) {
                return reward;
            }
        }
        return pool.get(pool.size() - 1);
    }

    // ------------------------------------------------------------------ keys

    /** Ключ-предмет на языке сервера. / A key item in the server language. */
    public ItemStack keyItem(String templateId, int amount) {
        return this.keyItem(templateId, amount, null);
    }

    /** Название ключа на языке игрока (null — сервера). / The key name in the player's language (null — the server's). */
    public String keyName(String templateId, CommandSender viewer) {
        Template template = this.template(templateId);
        String language = viewer == null ? this.plugin.lang().serverLanguage() : this.plugin.lang().languageOf(viewer);
        String name = template == null ? templateId : this.text(template.name, language);
        return Text.color(this.plugin.lang().raw(language, "case-key-name", "%case%", Text.color(name)));
    }

    /** Ключ-предмет на языке того, кто его получает. / A key item in the language of whoever receives it. */
    public ItemStack keyItem(String templateId, int amount, CommandSender viewer) {
        String language = viewer == null ? this.plugin.lang().serverLanguage() : this.plugin.lang().languageOf(viewer);
        ItemStack key = new ItemStack(Menu.material(this.config.getString("key-item", "TRIPWIRE_HOOK"), Material.TRIPWIRE_HOOK),
                Math.max(1, Math.min(64, amount)));
        ItemMeta meta = key.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(this.keyName(templateId, viewer));
            List<String> lore = new ArrayList<>();
            for (String line : Text.color(this.plugin.lang().raw(language, "case-key-lore")).split("\n")) {
                lore.add(line);
            }
            meta.setLore(lore);
            try {
                meta.setEnchantmentGlintOverride(true);
            } catch (Throwable ignored) {
                // старое ядро / an old core
            }
            meta.getPersistentDataContainer().set(this.keyTag, PersistentDataType.STRING, lower(templateId));
            key.setItemMeta(meta);
        }
        return key;
    }

    private String keyOf(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return null;
        }
        return item.getItemMeta().getPersistentDataContainer().get(this.keyTag, PersistentDataType.STRING);
    }

    int virtualKeys(UUID uuid, String templateId) {
        return (int) number(this.data(uuid, "case_keys:" + lower(templateId)), 0);
    }

    /** Замок игрока: ключи меняются по очереди. / A per-player lock: keys change one at a time. */
    private Object lock(UUID uuid) {
        return this.locks.computeIfAbsent(uuid, key -> new Object());
    }

    void addVirtualKeys(UUID uuid, String templateId, int delta) {
        synchronized (this.lock(uuid)) {
            int now = Math.max(0, this.virtualKeys(uuid, templateId) + delta);
            this.data(uuid, "case_keys:" + lower(templateId), now == 0 ? null : String.valueOf(now));
        }
    }

    /** Списать один виртуальный ключ, если он есть. / Take one virtual key if there is one. */
    boolean takeVirtualKey(UUID uuid, String templateId) {
        synchronized (this.lock(uuid)) {
            int have = this.virtualKeys(uuid, templateId);
            if (have <= 0) {
                return false;
            }
            this.data(uuid, "case_keys:" + lower(templateId), have == 1 ? null : String.valueOf(have - 1));
            return true;
        }
    }

    private int itemKeys(Player player, String templateId) {
        int count = 0;
        for (ItemStack item : player.getInventory().getContents()) {
            if (lower(templateId).equals(this.keyOf(item))) {
                count += item.getAmount();
            }
        }
        return count;
    }

    private boolean takeItemKey(Player player, String templateId) {
        PlayerInventory inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            if (lower(templateId).equals(this.keyOf(item))) {
                if (item.getAmount() > 1) {
                    item.setAmount(item.getAmount() - 1);
                } else {
                    inventory.setItem(slot, null);
                }
                return true;
            }
        }
        return false;
    }

    private void giveItem(Player player, ItemStack item) {
        this.plugin.extras().dupeWatch().explain(player.getUniqueId(), item);
        for (ItemStack left : player.getInventory().addItem(item).values()) {
            player.getWorld().dropItemNaturally(player.getLocation(), left);
        }
    }

    // ------------------------------------------------------------------ totems

    /** Тотем-предмет со сроком. / A totem item with a time limit. */
    public ItemStack totemItem(String totemId, int days) {
        Totem totem = this.totems.get(lower(totemId));
        if (totem == null) {
            return null;
        }
        int length = days > 0 ? days : totem.days;
        long until = length <= 0 ? 0 : System.currentTimeMillis() + length * 86_400_000L;
        ItemStack item = new ItemStack(totem.item);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(Text.color(this.serverText(totem.name)));
            List<String> lore = new ArrayList<>();
            for (String effect : totem.effects) {
                lore.add(Text.color("&7• &f" + pretty(effect)));
            }
            if (totem.sellBonus > 0) {
                lore.add(this.plugin.lang().server("case-totem-lore-sell", "%percent%", String.valueOf(Math.round(totem.sellBonus))));
            }
            if (totem.keep) {
                lore.add(this.plugin.lang().server("case-totem-lore-keep"));
            }
            if (until > 0) {
                lore.add(this.plugin.lang().server("case-totem-lore-until", "%date%", new SimpleDateFormat("dd.MM.yyyy HH:mm").format(new Date(until))));
            }
            lore.add(this.plugin.lang().server(totem.keep ? "case-totem-lore-hint-keep" : "case-totem-lore-hint"));
            meta.setLore(lore);
            try {
                meta.setEnchantmentGlintOverride(true);
            } catch (Throwable ignored) {
                // старое ядро / an old core
            }
            meta.getPersistentDataContainer().set(this.totemTag, PersistentDataType.STRING, totem.id);
            meta.getPersistentDataContainer().set(this.untilTag, PersistentDataType.LONG, until);
            item.setItemMeta(meta);
        }
        return item;
    }

    private static String pretty(String effect) {
        String[] parts = effect.split(":", 2);
        String name = parts[0].toLowerCase(Locale.ROOT).replace('_', ' ');
        name = Character.toUpperCase(name.charAt(0)) + name.substring(1);
        return parts.length > 1 ? name + " " + roman(parts[1].trim()) : name;
    }

    private static String roman(String level) {
        return switch (level) {
            case "1" -> "I";
            case "2" -> "II";
            case "3" -> "III";
            case "4" -> "IV";
            case "5" -> "V";
            default -> level;
        };
    }

    private Totem totemOf(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return null;
        }
        String id = item.getItemMeta().getPersistentDataContainer().get(this.totemTag, PersistentDataType.STRING);
        return id == null ? null : this.totems.get(id);
    }

    private boolean expired(ItemStack item) {
        Long until = item.getItemMeta().getPersistentDataContainer().get(this.untilTag, PersistentDataType.LONG);
        return until != null && until > 0 && until < System.currentTimeMillis();
    }

    /** Бонус к /sell от тотема во второй руке, %. / The /sell bonus from the off-hand totem, %. */
    public double sellBonus(Player player) {
        if (!this.enabled || player == null) {
            return 0;
        }
        ItemStack off = player.getInventory().getItemInOffHand();
        Totem totem = this.totemOf(off);
        return totem == null || this.expired(off) ? 0 : totem.sellBonus;
    }

    private static PotionEffectType effectType(String name) {
        String key = name.trim().toLowerCase(Locale.ROOT);
        try {
            PotionEffectType type = org.bukkit.Registry.EFFECT.get(NamespacedKey.minecraft(key));
            if (type != null) {
                return type;
            }
        } catch (Throwable ignored) {
            // старый реестр / an old registry
        }
        @SuppressWarnings("deprecation")
        PotionEffectType old = PotionEffectType.getByName(name.trim().toUpperCase(Locale.ROOT));
        return old;
    }

    /** Раз в 2 секунды: эффекты тотема во второй руке, просроченные тотемы исчезают. / Every 2 s: totem effects, expiry. */
    private void totemTick() {
        if (this.totems.isEmpty()) {
            return;
        }
        boolean scan = ++this.totemTicks % 15 == 0; // раз в 30 секунд весь инвентарь / the whole inventory every 30 s
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.plugin.tasks().player(player, () -> this.totemFor(player, scan));
        }
    }

    private void totemFor(Player player, boolean scanAll) {
        PlayerInventory inventory = player.getInventory();
        ItemStack off = inventory.getItemInOffHand();
        Totem totem = this.totemOf(off);
        if (totem != null) {
            if (this.expired(off)) {
                inventory.setItemInOffHand(null);
                this.send(player, "case-totem-expired", "%totem%", Text.color(this.text(totem.name, player)));
            } else {
                for (String spec : totem.effects) {
                    String[] parts = spec.split(":", 2);
                    PotionEffectType type = effectType(parts[0]);
                    int level = parts.length > 1 ? (int) number(parts[1], 1) : 1;
                    if (type != null) {
                        player.addPotionEffect(new PotionEffect(type, 70, Math.max(0, level - 1), true, false, true));
                    }
                }
            }
        }
        if (scanAll) {
            for (int slot = 0; slot < inventory.getSize(); slot++) {
                ItemStack item = inventory.getItem(slot);
                Totem each = this.totemOf(item);
                if (each != null && this.expired(item)) {
                    inventory.setItem(slot, null);
                    this.send(player, "case-totem-expired", "%totem%", Text.color(this.text(each.name, player)));
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDeath(PlayerDeathEvent event) {
        if (!this.enabled || event.getKeepInventory()) {
            return;
        }
        Player player = event.getEntity();
        PlayerInventory inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            Totem totem = this.totemOf(item);
            if (totem != null && totem.keep && !this.expired(item)) {
                event.setKeepInventory(true);
                event.setKeepLevel(true);
                event.getDrops().clear();
                event.setDroppedExp(0);
                if (item.getAmount() > 1) {
                    item.setAmount(item.getAmount() - 1);
                } else {
                    inventory.setItem(slot, null);
                }
                this.send(player, "case-totem-saved", "%totem%", Text.color(this.text(totem.name, player)));
                return;
            }
        }
    }

    // ------------------------------------------------------------------ entities above the block

    private boolean loaded(Location location) {
        return location.getWorld() != null && location.getWorld().isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }

    View view(String id) {
        return this.views.computeIfAbsent(id, key -> new View());
    }

    private void second() {
        List<Placed> list;
        synchronized (this.placed) {
            list = new ArrayList<>(this.placed.values());
        }
        int distance = Math.max(8, this.config.getInt("view-distance", 48));
        for (Placed one : list) {
            View view = this.view(one.id);
            boolean watched = false;
            for (Player player : Bukkit.getOnlinePlayers()) {
                Location at = player.getLocation();
                if (at.getWorld() != null && at.getWorld().equals(one.block.getWorld()) && at.distanceSquared(one.block) < (double) distance * distance) {
                    watched = true;
                    break;
                }
            }
            view.watched = watched;
            this.plugin.tasks().location(one.block, () -> this.sync(one, view));
        }
    }

    private void frame() {
        this.frame++;
        boolean animations = this.config.getBoolean("animations", true);
        boolean effects = true;
        List<Placed> list;
        synchronized (this.placed) {
            list = new ArrayList<>(this.placed.values());
        }
        for (Placed one : list) {
            View view = this.views.get(one.id);
            if (view != null && view.watched) {
                this.plugin.tasks().location(one.block, () -> {
                    if (animations) {
                        this.animate(one, view);
                    }
                    if (effects && !view.busy) {
                        this.idleEffect(one, this.template(one.template), view);
                    }
                });
            }
        }
    }

    private void animate(Placed one, View view) {
        Template template = this.template(one.template);
        if (!view.busy && template != null && this.frame % 20 == 0 && this.aboveMode(template).equals("preview")
                && view.icon != null && view.icon.isValid()) {
            view.preview++;
            ItemStack next = this.aboveItem(this.forMap(template, this.mapOf(one, null)), view);
            if (next != null) {
                view.icon.setItemStack(next);
            }
        }
        if (view.icon != null && view.icon.isValid()) {
            view.angle += view.busy ? 0.9f : 0.25f;
            view.icon.setInterpolationDelay(0);
            view.icon.setInterpolationDuration(2);
            float bob = (float) Math.sin(this.frame / 6.0) * 0.06f;
            DisplayUtil.transform(view.icon, bob, view.angle, 0.8f);
        }
        if (this.frame % 2 == 0) {
            this.applyLabel(one, view);
        }
    }

    private Location labelAt(Placed one) {
        return LabelLook.shift(one.block.clone().add(0.5, 1.0 + this.config.getDouble("hologram-height", 1.15), 0.5), one.holo);
    }

    private Location iconAt(Placed one) {
        return one.block.clone().add(0.5, 1.0 + this.config.getDouble("icon-height", 0.45), 0.5);
    }

    private void sync(Placed one, View view) {
        if (!this.enabled || !this.loaded(one.block)) {
            return;
        }
        synchronized (this.placed) {
            if (this.placed.get(one.id) != one) {
                return;
            }
        }
        if (view.area != null && view.area.isValid() && !this.sameBlock(view.area.getLocation().add(0, 0.5, 0), one.block)) {
            view.area.remove(); // кейс переставили / the case was moved
        }
        if (view.area == null || !view.area.isValid()) {
            view.area = this.find(one.block, one.id + "#click", org.bukkit.entity.Interaction.class);
        }
        if (view.area == null || !view.area.isValid()) {
            view.area = DisplayUtil.clickBox(one.block, this.tag, one.id + "#click");
        }
        Template template = this.template(one.template);
        if (LabelLook.shown(one.holo) == null ? this.hologramOn(template) : LabelLook.shown(one.holo)) {
            Location at = this.labelAt(one);
            if (view.label != null && view.label.isValid() && !at.getWorld().equals(view.label.getWorld())) {
                view.label.remove(); // кейс с тем же именем теперь в другом мире / a case of the same name is in another world now
            }
            HoloCare.heal(view.label, "case:" + one.id);
            if (view.label == null || !view.label.isValid()) {
                view.label = this.find(one.block, one.id + "#label", TextDisplay.class);
            }
            if (view.label == null || !view.label.isValid()) {
                view.label = one.block.getWorld().spawn(at, TextDisplay.class, spawned -> {
                    spawned.setPersistent(false);
                    spawned.setBillboard(Display.Billboard.CENTER);
                    spawned.setAlignment(TextDisplay.TextAlignment.CENTER);
                    spawned.setShadowed(true);
                    spawned.setDefaultBackground(false);
                    spawned.setBackgroundColor(Holograms.argb(this.config.getString("label-background", "#90101018")));
                    spawned.setLineWidth(220);
                    spawned.setText(" ");
                    LabelLook.apply(spawned, one.holo);
                    spawned.getPersistentDataContainer().set(this.tag, PersistentDataType.STRING, one.id + "#label");
                });
                view.applied = null;
            } else if (view.label.getLocation().distanceSquared(at) > 0.04) {
                view.label.teleport(at);
            }
            HoloCare.uncover(view.label);
            this.applyLabel(one, view);
        } else if (view.label != null) {
            if (view.label.isValid()) {
                view.label.remove();
            }
            view.label = null;
        }
        if (!view.busy) {
            // над кейсом: ничего, ключ или призы по очереди / above the case: nothing, the key or prizes in turn
            ItemStack above = template == null ? null : this.aboveItem(this.forMap(template, this.mapOf(one, null)), view);
            if (above == null) {
                if (view.icon == null) {
                    view.icon = this.find(one.block, one.id + "#icon", ItemDisplay.class);
                }
                if (view.icon != null) {
                    view.icon.remove();
                    view.icon = null;
                }
            } else {
                ItemDisplay icon = this.ensureIcon(one, view, above);
                if (icon.getItemStack() == null || icon.getItemStack().getType() != above.getType()) {
                    icon.setItemStack(above);
                }
            }
        }
    }

    /** Видна ли надпись над этим кейсом: своё или как у вида. / Whether this case shows its label: its own setting or the kind's. */
    boolean labelShown(Placed one) {
        Boolean own = LabelLook.shown(one.holo);
        return own == null ? this.hologramOn(this.template(one.template)) : own;
    }

    /** Включить или выключить надпись над одним кейсом. / Switch one case's label on or off. */
    void switchLabel(Player player, Placed one) {
        boolean shown = this.labelShown(one);
        this.remember(player, "edit", one.id, copy(one));
        LabelLook.change(one.holo, shown ? "off" : "on", "");
        this.savePlaced();
    }

    /** Надпись вида выключают: и у кейсов, где она включена отдельно. / The kind's label is switched off: also at the cases where it is on by itself. */
    void labelsLikeKind(String template) {
        synchronized (this.placed) {
            this.placed.values().stream().filter(one -> template.equalsIgnoreCase(one.template) && Boolean.TRUE.equals(LabelLook.shown(one.holo))).forEach(one -> one.holo.remove("show")); // высота и размер надписи остаются / the label's height and size stay
        }
        this.savePlaced();
    }

    /** Голограмма над кейсом: настройка шаблона или config.yml. / The hologram: the template setting or config.yml. */
    boolean labelOn(Template template) {
        return this.hologramOn(template);
    }

    private boolean hologramOn(Template template) {
        return template != null && template.hologram != null ? template.hologram : this.config.getBoolean("hologram", true);
    }

    /** Что над кейсом: none, key, preview, icon. / What floats above: none, key, preview, icon. */
    private String aboveMode(Template template) {
        String mode = template != null && !template.above.isEmpty() ? template.above : lower(this.config.getString("above", "none"));
        return ABOVE.contains(mode) ? mode : "none";
    }

    private ItemStack aboveItem(Template template, View view) {
        return switch (this.aboveMode(template)) {
            case "key" -> new ItemStack(Menu.material(this.config.getString("key-item", "TRIPWIRE_HOOK"), Material.TRIPWIRE_HOOK));
            case "preview" -> {
                if (template.rewards.isEmpty()) {
                    yield null;
                }
                ItemStack item = this.icon(template.rewards.get(Math.floorMod(view.preview, template.rewards.size()))).clone();
                item.setAmount(1);
                yield item;
            }
            case "icon" -> new ItemStack(template.icon);
            default -> null;
        };
    }

    /** Предмет над кейсом (создаётся при надобности). / The item above the case (created when needed). */
    private ItemDisplay ensureIcon(Placed one, View view, ItemStack item) {
        Location iconAt = this.iconAt(one);
        if (view.icon == null || !view.icon.isValid()) {
            view.icon = this.find(one.block, one.id + "#icon", ItemDisplay.class);
        }
        if (view.icon == null || !view.icon.isValid()) {
            view.icon = one.block.getWorld().spawn(iconAt, ItemDisplay.class, spawned -> {
                spawned.setPersistent(false);
                spawned.setBillboard(Display.Billboard.FIXED);
                spawned.setItemStack(item);
                spawned.getPersistentDataContainer().set(this.tag, PersistentDataType.STRING, one.id + "#icon");
            });
            DisplayUtil.transform(view.icon, 0f, 0f, 0.8f);
        } else if (view.icon.getLocation().distanceSquared(iconAt) > 0.04) {
            view.icon.teleport(iconAt);
        }
        return view.icon;
    }

    /** После анимации вернуть то, что было над кейсом. / After an animation put back what floats above. */
    private void restoreAbove(Placed one, View view) {
        Template template = this.template(one.template);
        ItemStack above = template == null ? null : this.aboveItem(this.forMap(template, this.mapOf(one, null)), view);
        if (view.icon != null && view.icon.isValid()) {
            if (above == null) {
                view.icon.remove();
                view.icon = null;
            } else {
                view.icon.setItemStack(above);
            }
        }
        this.lid(one, false);
    }

    /** Открыть или закрыть крышку сундука, эндер-сундука, шалкера, бочки. / Open or close a chest, shulker or barrel lid. */
    private void lid(Placed one, boolean open) {
        try {
            org.bukkit.block.BlockState state = one.block.getBlock().getState();
            if (state instanceof org.bukkit.block.Lidded lidded) {
                if (open) {
                    lidded.open();
                } else {
                    lidded.close();
                }
            }
        } catch (Throwable ignored) {
            // ядро без крышек / a core without lids
        }
    }

    /** Эффект частиц вокруг кейса, пока он стоит. / The particle effect around an idle case. */
    /** Эффект частиц: свой у шаблона, иначе из config.yml. / The particle effect: the template's own, else config.yml. */
    String effectOf(Template template) {
        if (template != null && !template.effect.isEmpty()) {
            return template.effect;
        }
        String configured = lower(this.config.getString("effect", "ring")).trim();
        return EFFECTS.contains(configured) ? configured : "none";
    }

    private String effectColor(Template template) {
        return template != null && !template.effectColor.isBlank() ? template.effectColor : this.config.getString("effect-color", "").trim();
    }

    private void idleEffect(Placed one, Template template, View view) {
        String effect = this.effectOf(template);
        if (template == null || effect.equals("none")) {
            return;
        }
        String color = this.effectColor(template);
        int step = view.effectStep++;
        Location center = one.block.clone().add(0.5, 0, 0.5);
        switch (effect) {
            case "ring" -> {
                for (int k = 0; k < 2; k++) {
                    double angle = step * 0.35 + k * Math.PI;
                    this.dust(color, center.clone().add(Math.cos(angle) * 0.85, 0.15, Math.sin(angle) * 0.85), template, "#FFFFFF");
                }
            }
            case "helix" -> {
                double y = (step % 25) / 25.0 * 1.3 + 0.1;
                for (int k = 0; k < 2; k++) {
                    double angle = step * 0.4 + k * Math.PI;
                    this.dust(color, center.clone().add(Math.cos(angle) * 0.6, y, Math.sin(angle) * 0.6), template, "#B04DFF");
                }
            }
            case "vortex" -> {
                for (int k = 0; k < 3; k++) {
                    double t = ((step + k * 8) % 24) / 24.0;
                    double radius = 0.9 * (1 - t);
                    double angle = step * 0.5 + k * 2.1;
                    this.dust(color, center.clone().add(Math.cos(angle) * radius, t * 1.4 + 0.1, Math.sin(angle) * radius), template, "#4FC3F7");
                }
            }
            case "beacon" -> {
                this.dust(color, center.clone().add(0, (step % 15) / 15.0 * 1.6 + 0.3, 0), template, "#FFC93C");
                if (step % 15 == 0) {
                    for (int k = 0; k < 6; k++) {
                        double angle = k * Math.PI / 3;
                        this.dust(color, center.clone().add(Math.cos(angle) * 0.35, 1.9, Math.sin(angle) * 0.35), template, "#FFC93C");
                    }
                }
            }
            case "sparkle" -> {
                if (step % 2 == 0) {
                    ThreadLocalRandom random = ThreadLocalRandom.current();
                    Location at = center.clone().add(random.nextDouble(-0.7, 0.7), random.nextDouble(0.2, 1.3), random.nextDouble(-0.7, 0.7));
                    if (color.isBlank()) {
                        this.particles(at, Particle.HAPPY_VILLAGER, 1, 0, 0);
                    } else {
                        this.dust(color, at, template, "#7CFC7C");
                    }
                }
            }
            case "flame" -> {
                if (step % 2 == 0) {
                    int corner = (step / 2) % 4;
                    double dx = corner < 2 ? 0.45 : -0.45;
                    double dz = corner % 2 == 0 ? 0.45 : -0.45;
                    this.particles(center.clone().add(dx, 0.2, dz), Particle.FLAME, 1, 0.02, 0.01);
                }
            }
            default -> {
            }
        }
    }

    private void dust(String color, Location at, Template template, String fallback) {
        try {
            org.bukkit.Color rgb;
            try {
                String hex = (color.isBlank() ? fallback : color).replace("#", "").trim();
                rgb = org.bukkit.Color.fromRGB(Integer.parseInt(hex, 16) & 0xFFFFFF);
            } catch (NumberFormatException exception) {
                rgb = org.bukkit.Color.WHITE;
            }
            at.getWorld().spawnParticle(Particle.DUST, at, 1, 0, 0, 0, 0, new Particle.DustOptions(rgb, 0.9f));
        } catch (Throwable ignored) {
            // старое ядро без частицы / an old core without the particle
        }
    }

    private String label(Placed one, View view) {
        String language = this.plugin.lang().serverLanguage();
        Template template = this.template(one.template);
        if (template == null) {
            return "&c?" + one.template;
        }
        StringBuilder out = new StringBuilder();
        String name = Text.strip(Text.color(this.text(template.name, language)));
        String style = this.config.getString("name-animation", "gradient,#FFB347,#FF5E62,bold");
        out.append(style.isBlank() || style.equalsIgnoreCase("none") ? this.text(template.name, language) : "{anim:" + style + ":" + name + "}");
        if (view.prize != null) {
            out.append('\n').append(view.prize);
            return out.toString();
        }
        List<String> own = LabelLook.lines(one.holo);
        if (!own.isEmpty()) {
            return this.text(String.join("\n", own), language).replace("{name}", this.text(template.name, language)); // 1.5.2: свой текст / own text
        }
        if (template.price.signum() > 0) {
            out.append('\n').append(this.plugin.lang().raw(language, "case-label-price", "%price%",
                    this.currencyOf(template.currency).format(template.price)));
        }
        if (template.freeHours > 0) {
            out.append('\n').append(this.plugin.lang().raw(language, "case-label-free", "%hours%", String.valueOf(template.freeHours)));
        }
        if (template.key) {
            out.append('\n').append(this.plugin.lang().raw(language, "case-label-key"));
        }
        out.append('\n').append("{anim:pulse,#9CA3AF,#FFFFFF:").append(this.plugin.lang().raw(language, "case-hint")).append('}');
        return out.toString();
    }

    private void applyLabel(Placed one, View view) {
        if (view.label == null || !view.label.isValid()) {
            return;
        }
        String text = Text.color(HoloAnim.render(this.label(one, view), this.frame, !this.config.getBoolean("animations", true)));
        if (!text.equals(view.applied)) {
            view.label.setText(text);
            view.applied = text;
        }
    }

    private <T extends Entity> T find(Location location, String wanted, Class<T> type) {
        if (!this.loaded(location)) {
            return null;
        }
        T found = null;
        for (Entity entity : location.getWorld().getNearbyEntities(location.clone().add(0.5, 1.5, 0.5), 2, 3, 2)) {
            if (type.isInstance(entity) && wanted.equals(entity.getPersistentDataContainer().get(this.tag, PersistentDataType.STRING))) {
                if (found == null && entity.isValid()) {
                    found = type.cast(entity);
                } else {
                    entity.remove();
                }
            }
        }
        return found;
    }

    private boolean sameBlock(Location at, Location block) {
        return at.getWorld().equals(block.getWorld()) && at.getBlockX() == block.getBlockX() && at.getBlockY() == block.getBlockY() && at.getBlockZ() == block.getBlockZ();
    }

    private void removeView(View view) {
        if (view.area != null && view.area.isValid()) {
            view.area.remove();
        }
        view.area = null;
        if (view.label != null && view.label.isValid()) {
            view.label.remove();
        }
        if (view.icon != null && view.icon.isValid()) {
            view.icon.remove();
        }
        view.label = null;
        view.icon = null;
        view.applied = null;
    }

    private void despawn(Placed one) {
        View view = this.views.remove(one.id);
        Location location = one.block;
        this.plugin.tasks().location(location, () -> {
            if (view != null) {
                this.removeView(view);
            }
            if (this.loaded(location)) {
                for (Entity entity : location.getWorld().getNearbyEntities(location.clone().add(0.5, 1.5, 0.5), 2, 3, 2)) {
                    String value = entity.getPersistentDataContainer().get(this.tag, PersistentDataType.STRING);
                    if (value != null && value.startsWith(one.id + "#")) {
                        entity.remove();
                    }
                }
            }
        });
    }

    private void despawnAll() {
        List<Placed> list;
        synchronized (this.placed) {
            list = new ArrayList<>(this.placed.values());
        }
        list.forEach(this::despawn);
    }

    public void shutdown() {
        this.cancelTasks();
        if (Tasks.isFolia()) {
            return;
        }
        for (View view : this.views.values()) {
            try {
                this.removeView(view);
            } catch (RuntimeException ignored) {
                // мир выгружен / the world is unloaded
            }
        }
    }

    @EventHandler
    public void onEntitiesLoad(org.bukkit.event.world.EntitiesLoadEvent event) {
        for (Entity entity : event.getEntities()) {
            String value = entity.getPersistentDataContainer().get(this.tag, PersistentDataType.STRING);
            if (value == null) {
                continue;
            }
            String id = value.contains("#") ? value.substring(0, value.indexOf('#')) : value;
            View view = this.views.get(id);
            boolean tracked = view != null && (view.label == entity || view.icon == entity);
            if (!this.enabled || this.placedCase(id) == null || !tracked) {
                entity.remove();
            }
        }
    }

    // ------------------------------------------------------------------ block protection and clicks

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInteract(PlayerInteractEvent event) {
        if (!this.enabled) {
            return;
        }
        ItemStack hand = event.getItem();
        if (hand != null && this.totemOf(hand) != null && (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK)) {
            event.setCancelled(true); // тотем не бросается и не ставится / a totem is not thrown or placed
        }
        Block block = event.getClickedBlock();
        if (block == null || event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.LEFT_CLICK_BLOCK) {
            return;
        }
        Placed one = this.at(block);
        if (one == null) {
            return;
        }
        event.setCancelled(true);
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        this.click(event.getPlayer(), one, hand, event.getAction() == Action.RIGHT_CLICK_BLOCK);
    }

    /** Клик по невидимой области поверх кейса. / A click on the invisible area over a case. */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onArea(org.bukkit.event.player.PlayerInteractEntityEvent event) {
        Placed one = this.byArea(event.getRightClicked());
        if (one != null) {
            event.setCancelled(true);
            if (event.getHand() == EquipmentSlot.HAND) {
                this.click(event.getPlayer(), one, event.getPlayer().getInventory().getItemInMainHand(), true);
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onArea(org.bukkit.event.entity.EntityDamageByEntityEvent event) {
        Placed one = this.byArea(event.getEntity());
        if (one != null) {
            event.setCancelled(true);
            if (event.getDamager() instanceof Player player) {
                this.click(player, one, player.getInventory().getItemInMainHand(), false);
            }
        }
    }

    private Placed byArea(org.bukkit.entity.Entity entity) {
        if (!this.enabled || !(entity instanceof org.bukkit.entity.Interaction)) {
            return null;
        }
        String id = entity.getPersistentDataContainer().get(this.tag, PersistentDataType.STRING);
        return id == null || !id.endsWith("#click") ? null : this.at(entity.getLocation().add(0, 0.5, 0).getBlock());
    }

    private void click(Player player, Placed one, ItemStack hand, boolean right) {
        if (right && this.plugin.extras().quickEdit().open(player)) {
            return; // Shift+клик админа — карточка редактора / an admin's Shift+click — the editor card
        }
        if (!right && player.hasPermission("ibeconomy.case.admin") && player.isSneaking()) {
            return; // админ может ломать блок через /ibcase delete / admins use /ibcase delete
        }
        long now = System.currentTimeMillis();
        Long last = this.lastClick.put(player.getUniqueId(), now);
        if (last != null && now - last < 400) {
            return;
        }
        if (!player.hasPermission("ibeconomy.case.use")) {
            this.send(player, "no-permission");
            return;
        }
        Template template = this.template(one.template);
        if (template == null) {
            this.send(player, "case-template-unknown", "%name%", one.template, "%templates%", String.join(", ", this.templateIds()));
            return;
        }
        if (!this.checkMap(player, one)) {
            return;
        }
        // ПКМ с ключом в руке — сразу открыть; иначе меню с призами и шансами
        // right click with the key in hand opens at once; otherwise the menu with prizes and chances
        if (right && template.key && template.id.equals(this.keyOf(hand))) {
            this.plugin.tasks().player(player, () -> this.open(player, template, one, Paid.KEY_ITEM));
            return;
        }
        this.plugin.tasks().player(player, () -> this.openMenu(player, template, one));
    }

    @EventHandler(ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (this.enabled && this.at(event.getBlock()) != null) {
            event.setCancelled(true);
            this.send(event.getPlayer(), "case-protected");
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();
        if (this.keyOf(item) != null || this.totemOf(item) != null) {
            event.setCancelled(true); // ключ и тотем не ставятся / keys and totems are not placed
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onExplode(EntityExplodeEvent event) {
        event.blockList().removeIf(block -> this.at(block) != null);
    }

    @EventHandler(ignoreCancelled = true)
    public void onExplode(BlockExplodeEvent event) {
        event.blockList().removeIf(block -> this.at(block) != null);
    }

    // ------------------------------------------------------------------ menu

    /** Открыть меню кейса без блока (голограмма, NPC, /ibe open case:&lt;шаблон&gt;). / Open a case menu without a block. */
    /**
     * Кнопка/NPC/команда: «кейс» или «кейс:карта». С картой цена и призы идут на неё, даже если игрок в хабе.
     * A button/NPC/command: "case" or "case:map". With a map the price and prizes go to that map, even in the hub.
     */
    public boolean openMenu(Player player, String raw) {
        String templateId = raw == null ? "" : raw.trim();
        String map = null;
        int colon = templateId.indexOf(':');
        if (colon >= 0) {
            map = templateId.substring(colon + 1).trim();
            templateId = templateId.substring(0, colon).trim();
        }
        Template template = this.template(templateId);
        if (template == null || !this.enabled) {
            return false;
        }
        if (map != null && !map.isEmpty()) {
            String group = this.plugin.service().groups().resolve(map);
            if (group == null) {
                this.send(player, "unknown-map", "%input%", map, "%maps%", String.join(", ", this.plugin.service().groups().names()));
                return true;
            }
            this.playMaps.put(player.getUniqueId(), new PlayMap(group, System.currentTimeMillis() + PLAY_MAP_MILLIS));
        } else {
            this.playMaps.remove(player.getUniqueId());
        }
        if (!this.checkMap(player, null)) {
            return true;
        }
        this.openMenu(player, template, null);
        return true;
    }

    /** Карта, выбранная кнопкой/NPC (case:кейс:карта), и до какого времени. / The map chosen by a button/NPC. */
    private record PlayMap(String group, long until) {
    }

    private final Map<UUID, PlayMap> playMaps = new java.util.concurrent.ConcurrentHashMap<>();
    private static final long PLAY_MAP_MILLIS = 15 * 60 * 1000L;

    @EventHandler
    public void onCaseWorldChange(org.bukkit.event.player.PlayerChangedWorldEvent event) {
        this.playMaps.remove(event.getPlayer().getUniqueId());
        // зашёл на карту — выдать призы, которые ждали её / entered a map — give the prizes waiting for it
        this.join(event.getPlayer());
    }

    @EventHandler
    public void onCaseQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        this.playMaps.remove(event.getPlayer().getUniqueId());
        this.openMaps.remove(event.getPlayer().getUniqueId());
    }

    private void openMenu(Player player, Template raw, Placed one) {
        Template template = this.forMap(raw, this.mapOf(one, player));
        String title = Text.color(this.text(template.name, player));
        Menu menu = new Menu(6, title);
        List<Reward> sorted = new ArrayList<>(template.rewards);
        sorted.sort(Comparator.comparingInt((Reward r) -> -this.rarity(r.rarity).order()).thenComparingInt(r -> -r.weight));
        String language = this.plugin.lang().languageOf(player);
        int own = this.rankWeight(player);
        boolean compensate = "compensate".equalsIgnoreCase(this.config.getString("lower-rank", "reroll"));
        int slot = 0;
        for (Reward reward : sorted) {
            if (slot >= 45 || reward.weight <= 0) {
                continue;
            }
            Rarity rarity = this.rarity(reward.rarity);
            ItemStack icon = this.icon(reward);
            ItemMeta meta = icon.getItemMeta();
            if (meta != null) {
                meta.setDisplayName(Text.color(rarity.color() + this.rewardName(reward, language)));
                List<String> lore = new ArrayList<>();
                lore.add(this.plugin.lang().get(player, "case-menu-rarity", "%rarity%", Text.color(rarity.color() + this.text(rarity.name(), language))));
                if (this.config.getBoolean("show-chances", true)) {
                    lore.add(this.plugin.lang().get(player, "case-menu-chance", "%chance%", String.format(Locale.ROOT, "%.2f", chance(template, reward))));
                }
                if (this.lower(reward, own)) {
                    // привилегия уже есть или есть выше — повторно не выпадет / the rank is owned or a higher one is — won't drop again
                    Rank rank = this.ranks.get(reward.rank);
                    lore.add("");
                    lore.add(this.plugin.lang().get(player, rank != null && rank.weight() == own ? "case-menu-owned" : "case-menu-higher"));
                    lore.add(this.plugin.lang().get(player, compensate ? "case-menu-refund" : "case-menu-reroll"));
                }
                if (player.hasPermission("ibeconomy.case.admin")) {
                    // номер приза для /ibcase template removeitem / the prize number for /ibcase template removeitem
                    lore.add(this.plugin.lang().get(player, "case-menu-number", "%number%", String.valueOf(number(reward)), "%template%", template.id)
                            + (reward.index >= MAP_INDEX ? Text.color("&8 @" + MapPick.shortName(this.mapOf(one, player))) : ""));
                }
                meta.setLore(lore);
                icon.setItemMeta(meta);
            }
            menu.set(slot++, icon, null);
        }
        for (int i = 45; i < 54; i++) {
            menu.set(i, Menu.item(Material.GRAY_STAINED_GLASS_PANE, " ", List.of()), null);
        }
        menu.open(player);
        UUID uuid = player.getUniqueId();
        int keysInHand = this.itemKeys(player, template.id);
        this.plugin.tasks().async(() -> {
            int virtual = this.virtualKeys(uuid, template.id);
            long freeAt = number(this.data(uuid, "case_free:" + template.id), 0) + template.freeHours * 3_600_000L;
            int pity = (int) number(this.data(uuid, "case_pity:" + template.id), 0);
            this.plugin.tasks().player(player, () -> {
                List<String> info = new ArrayList<>();
                if (template.key) {
                    info.add(this.plugin.lang().get(player, "case-menu-keys", "%virtual%", String.valueOf(virtual), "%items%", String.valueOf(keysInHand)));
                }
                if (template.pityEvery > 0) {
                    info.add(this.plugin.lang().get(player, "case-menu-pity", "%left%", String.valueOf(Math.max(1, template.pityEvery - pity)),
                            "%rarity%", Text.color(this.rarity(template.pityRarity).color() + this.text(this.rarity(template.pityRarity).name(), player))));
                }
                if (template.dailyLimit > 0) {
                    info.add(this.plugin.lang().get(player, "case-menu-limit", "%limit%", String.valueOf(template.dailyLimit)));
                }
                menu.set(45, Menu.item(Material.BOOK, this.plugin.lang().get(player, "case-menu-info"), info), null);
                if (template.key) {
                    menu.set(47, Menu.item(Material.TRIPWIRE_HOOK, this.plugin.lang().get(player, "case-menu-open-key"),
                            List.of(this.plugin.lang().get(player, "case-menu-open-key-lore", "%count%", String.valueOf(virtual + keysInHand)))),
                            click -> this.plugin.tasks().player(click.player(),
                                    () -> this.open(click.player(), template, one, virtual > 0 ? Paid.KEY_VIRTUAL : Paid.KEY_ITEM)));
                }
                if (template.price.signum() > 0) {
                    menu.set(49, Menu.item(Material.GOLD_INGOT, this.plugin.lang().get(player, "case-menu-open-money"),
                            List.of(this.plugin.lang().get(player, "case-menu-open-money-lore", "%price%",
                                    this.currencyOf(template.currency).format(template.price)))),
                            click -> this.plugin.tasks().player(click.player(), () -> this.open(click.player(), template, one, Paid.MONEY)));
                }
                if (template.freeHours > 0) {
                    long left = freeAt - System.currentTimeMillis();
                    menu.set(51, Menu.item(left <= 0 ? Material.LIME_DYE : Material.GRAY_DYE, this.plugin.lang().get(player, "case-menu-open-free"),
                            List.of(left <= 0 ? this.plugin.lang().get(player, "case-menu-free-ready")
                                    : this.plugin.lang().get(player, "case-menu-free-wait", "%time%", duration(left)))),
                            click -> this.plugin.tasks().player(click.player(), () -> this.open(click.player(), template, one, Paid.FREE)));
                }
                menu.set(53, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "case-menu-close"), List.of()),
                        click -> this.plugin.tasks().player(click.player(), () -> click.player().closeInventory()));
            });
        });
    }

    // ------------------------------------------------------------------ opening

    /**
     * Открыть кейс: проверки и оплата, выбор приза, анимация, выдача. Вызывается в потоке игрока.
     * Open a case: checks and payment, the pick, the animation, the reward. Called on the player's thread.
     */
    void open(Player player, Template raw, Placed one, Paid paid) {
        Template template = this.forMap(raw, this.mapOf(one, player));
        UUID uuid = player.getUniqueId();
        if (!this.checkMap(player, one)) {
            return;
        }
        if (template.rewards.stream().noneMatch(r -> r.weight > 0)) {
            this.send(player, "case-empty", "%case%", Text.color(this.text(template.name, player)));
            return;
        }
        Long since = this.opening.get(uuid);
        if (since != null && System.currentTimeMillis() - since < 15_000L) {
            this.send(player, "case-wait");
            return;
        }
        String animation = this.animationFor(one, template);
        boolean blockAnimation = one != null && usesBlock(animation);
        View view = one == null ? null : this.view(one.id);
        if (blockAnimation) {
            synchronized (view) {
                if (view.busy) {
                    this.send(player, "case-busy");
                    return;
                }
                view.busy = true; // занято сразу, до оплаты / taken at once, before the payment
            }
        }
        if (paid == Paid.KEY_ITEM) {
            if (!template.key || !this.takeItemKey(player, template.id)) {
                this.release(uuid, one, blockAnimation);
                this.send(player, "case-no-key", "%case%", Text.color(this.text(template.name, player)));
                return;
            }
        }
        this.opening.put(uuid, System.currentTimeMillis());
        player.closeInventory();
        Progress progress = new Progress();
        progress.paid = paid == Paid.KEY_ITEM; // ключ-предмет уже забран / the key item is already taken
        this.plugin.tasks().async(() -> {
            try {
                this.payAndPick(player, template, one, paid, progress, blockAnimation, animation);
            } catch (RuntimeException exception) {
                this.release(uuid, one, blockAnimation);
                if (progress.paid && !progress.pending) {
                    // оплачено, но приз не записан — вернуть потраченное / paid but no prize recorded — give it back
                    Currency currency = this.currencyOf(template.currency);
                    this.refund(player, template, paid, currency, currency.storageGroup(this.mapOf(one, player)));
                }
                this.plugin.getLogger().warning("Case " + template.id + ": " + exception);
            }
        });
    }

    /** Что уже сделано при открытии. / What is already done while opening. */
    private static final class Progress {
        volatile boolean paid;
        volatile boolean pending;
    }

    /** Открытие закончилось без анимации: снять «занято». / Opening ended without an animation: clear "busy". */
    private void release(UUID uuid, Placed one, boolean blockAnimation) {
        this.opening.remove(uuid);
        if (blockAnimation && one != null) {
            this.view(one.id).busy = false;
        }
    }

    /** Оплата и выбор приза (в фоне). / Payment and the pick (background). */
    private void payAndPick(Player player, Template raw, Placed one, Paid paid, Progress progress, boolean blockAnimation,
            String animation) {
        String map = this.mapOf(one, player);
        Template template = this.forMap(raw, map); // призы той же карты, куда пойдут деньги / prizes of the same map the money goes to
        UUID uuid = player.getUniqueId();
        String today = today();
        String dayValue = this.data(uuid, "case_day:" + template.id);
        int usedToday = dayValue != null && dayValue.startsWith(today + ":") ? (int) number(dayValue.substring(today.length() + 1), 0) : 0;
        if (template.dailyLimit > 0 && usedToday >= template.dailyLimit) {
            this.refundKey(uuid, template, paid);
            this.release(uuid, one, blockAnimation);
            this.send(player, "case-daily-limit", "%limit%", String.valueOf(template.dailyLimit));
            return;
        }
        Currency currency = this.currencyOf(template.currency);
        String group = currency.storageGroup(map);
        this.data(uuid, "case_map", map); // деньги-призы этого открытия идут сюда / money prizes of this opening go here
        this.openMaps.put(uuid, map);
        switch (paid) {
            case KEY_VIRTUAL -> {
                if (!template.key || !this.takeVirtualKey(uuid, template.id)) {
                    this.release(uuid, one, blockAnimation);
                    // виртуальных нет — пробуем ключ-предмет / no virtual keys — try a key item
                    this.plugin.tasks().player(player, () -> this.open(player, template, one, Paid.KEY_ITEM));
                    return;
                }
                progress.paid = true;
            }
            case MONEY -> {
                if (template.price.signum() <= 0) {
                    this.release(uuid, one, blockAnimation);
                    return;
                }
                EconomyResult result = this.accounts().withdraw(uuid, currency, group, template.price, TxType.CASE_OPEN, player.getName(), null,
                        "case " + template.id);
                if (!result.success()) {
                    this.release(uuid, one, blockAnimation);
                    this.send(player, "case-not-enough", "%price%", currency.format(template.price),
                            "%balance%", currency.format(this.accounts().balance(uuid, currency, group)));
                    return;
                }
                progress.paid = true;
            }
            case FREE -> {
                if (template.freeHours <= 0) {
                    this.release(uuid, one, blockAnimation);
                    return;
                }
                long last = number(this.data(uuid, "case_free:" + template.id), 0);
                long left = last + template.freeHours * 3_600_000L - System.currentTimeMillis();
                if (left > 0) {
                    this.release(uuid, one, blockAnimation);
                    this.send(player, "case-free-wait", "%time%", duration(left));
                    return;
                }
                this.data(uuid, "case_free:" + template.id, String.valueOf(System.currentTimeMillis()));
                progress.paid = true;
            }
            default -> {
            }
        }
        // гарантия / the guarantee
        int pity = (int) number(this.data(uuid, "case_pity:" + template.id), 0);
        int pityOrder = template.pityEvery > 0 ? this.rarity(template.pityRarity).order() : Integer.MAX_VALUE;
        int minOrder = template.pityEvery > 0 && pity + 1 >= template.pityEvery ? pityOrder : 0;
        int own = this.rankWeight(player);
        boolean compensate = "compensate".equalsIgnoreCase(this.config.getString("lower-rank", "reroll"));
        Reward reward = this.pick(template, minOrder, own, false);
        if (reward != null && this.lower(reward, own)) {
            reward = compensate ? null : this.pick(template, minOrder, own, true);
        }
        if (reward == null) {
            // возврат потраченного, чтобы можно было открыть ещё раз / give back what was spent to open again
            this.refund(player, template, paid, currency, group);
            this.release(uuid, one, blockAnimation);
            return;
        }
        // приз записан до анимации; лимит и счётчик — только за настоящее открытие
        // the prize is recorded before the animation; the limit and counter only for a real open
        this.addPending(uuid, template.id, reward.index, map);
        this.plugin.tasks().async(() -> this.plugin.extras().quests().progress(uuid, "case-open", template.id, 1));
        progress.pending = true;
        this.data(uuid, "case_day:" + template.id, today + ":" + (usedToday + 1));
        this.data(uuid, "case_opened", String.valueOf(number(this.data(uuid, "case_opened"), 0) + 1));
        this.data(uuid, "case_pity:" + template.id, this.rarity(reward.rarity).order() >= pityOrder ? null : String.valueOf(pity + 1));
        String language = this.plugin.lang().languageOf(player);
        this.history(uuid, template, Text.strip(Text.color(this.rewardName(reward, language))));
        Reward prize = reward;
        switch (animation) {
            case "spin" -> this.plugin.tasks().location(one.block, () -> this.blockAnimation(player, template, one, prize));
            case "circle" -> this.plugin.tasks().location(one.block, () -> this.circleAnimation(player, template, one, prize));
            case "beam" -> this.plugin.tasks().location(one.block, () -> this.beamAnimation(player, template, one, prize));
            case "quad" -> {
                if (one == null) {
                    this.plugin.tasks().player(player, () -> this.quadAnimation(player, template, null, prize));
                } else {
                    this.plugin.tasks().location(one.block, () -> this.quadAnimation(player, template, one, prize));
                }
            }
            case "wheel" -> this.plugin.tasks().player(player, () -> this.wheel(player, template, prize));
            case "blind" -> this.plugin.tasks().player(player, () -> this.blind(player, template, prize));
            default -> this.plugin.tasks().player(player, () -> this.roulette(player, template, prize));
        }
    }

    /** Анимации для кейса на блоке и без блока (меню, NPC, голограмма). / Animations for a block case and without a block. */
    static final List<String> BLOCK_ANIMATIONS = List.of("circle", "spin", "beam", "quad", "roulette", "wheel", "blind");
    static final List<String> MENU_ANIMATIONS = List.of("roulette", "wheel", "blind", "quad");

    /** Какая анимация: animation — кейс на блоке, menu-animation — без блока. / Which animation to use. */
    String animationFor(Placed one) {
        return this.animationFor(one, one == null ? null : this.template(one.template));
    }

    /**
     * Анимация: своя у шаблона, иначе из config.yml. Из меню — анимация шаблона, если она идёт в меню, иначе menu-animation.
     * The animation: the template's own, else config.yml. From the menu — the template's one if it works there, else menu-animation.
     */
    String animationFor(Placed one, Template template) {
        return pickAnimation(template == null ? "" : template.animation, this.config.getString("animation", "circle"),
                this.config.getString("menu-animation", "roulette"), one != null);
    }

    static String pickAnimation(String own, String configured, String menuConfigured, boolean onBlock) {
        if (own != null && !own.isBlank() && (onBlock ? BLOCK_ANIMATIONS : MENU_ANIMATIONS).contains(lower(own))) {
            return lower(own);
        }
        return chooseAnimation(onBlock ? configured : menuConfigured, onBlock);
    }

    /** Анимация из настройки (неизвестная — по умолчанию). / The animation from the setting (unknown — the default). */
    static String chooseAnimation(String configured, boolean onBlock) {
        String chosen = lower(configured).trim();
        if (chosen.equals("block")) {
            chosen = "circle"; // старое имя из ранней сборки 1.3.1 / an old name from an early 1.3.1 build
        }
        List<String> allowed = onBlock ? BLOCK_ANIMATIONS : MENU_ANIMATIONS;
        return allowed.contains(chosen) ? chosen : onBlock ? "circle" : "roulette";
    }

    /** Анимация идёт над блоком кейса (блок занят на время). / The animation runs above the case block (the block is busy). */
    static boolean usesBlock(String animation) {
        return animation.equals("circle") || animation.equals("spin") || animation.equals("beam") || animation.equals("quad");
    }

    private void refundKey(UUID uuid, Template template, Paid paid) {
        if (paid == Paid.KEY_ITEM) {
            this.addVirtualKeys(uuid, template.id, 1);
        }
    }

    /** Вернуть потраченное (ключ или деньги). / Give back what was spent (a key or money). */
    private void refund(Player player, Template template, Paid paid, Currency currency, String group) {
        UUID uuid = player.getUniqueId();
        String what;
        switch (paid) {
            case KEY_ITEM, KEY_VIRTUAL -> {
                this.addVirtualKeys(uuid, template.id, 1);
                what = this.plugin.lang().get(player, "case-reward-key", "%amount%", "1", "%case%", Text.color(this.text(template.name, player)));
            }
            case MONEY -> {
                this.accounts().deposit(uuid, currency, group, template.price, TxType.CASE_REFUND, "case", null, "case " + template.id);
                what = currency.format(template.price);
            }
            case FREE -> {
                this.data(uuid, "case_free:" + template.id, null);
                what = this.plugin.lang().get(player, "case-menu-open-free");
            }
            default -> what = "-";
        }
        this.send(player, "case-compensated", "%what%", what);
    }

    // ------------------------------------------------------------------ pending rewards and history

    /** Запись ожидающего приза: кейс|номер|карта. / A pending prize entry: case|index|map. */
    private synchronized void addPending(UUID uuid, String templateId, int index, String map) {
        this.addPending(uuid, templateId, index, map, false, false);
    }

    /**
     * rankGiven — ранг из приза уже выдан (он общий на сервер), при выдаче на карте его не повторять;
     * waits — приз ждёт свою карту (для сообщения при выдаче). Флаги: r, w.
     * rankGiven — the prize's rank was already given (server-wide), don't repeat it; waits — the prize waits for its map.
     */
    private synchronized void addPending(UUID uuid, String templateId, int index, String map, boolean rankGiven, boolean waits) {
        String old = this.data(uuid, "case_pending");
        String flags = (rankGiven ? "r" : "") + (waits ? "w" : "");
        String entry = templateId + "|" + index + (map == null || map.isBlank() ? "" : "|" + map + (flags.isEmpty() ? "" : "|" + flags));
        this.data(uuid, "case_pending", old == null || old.isBlank() ? entry : old + ";" + entry);
    }

    private synchronized boolean removePending(UUID uuid, String templateId, int index) {
        String old = this.data(uuid, "case_pending");
        if (old == null || old.isBlank()) {
            return false;
        }
        List<String> parts = new ArrayList<>(List.of(old.split(";")));
        boolean removed = false;
        for (int i = 0; i < parts.size(); i++) {
            String entry = parts.get(i);
            if (entry.equals(templateId + "|" + index) || entry.startsWith(templateId + "|" + index + "|")) {
                parts.remove(i);
                removed = true;
                break;
            }
        }
        this.data(uuid, "case_pending", parts.isEmpty() ? null : String.join(";", parts));
        return removed;
    }

    @Override
    public void join(Player player) {
        UUID uuid = player.getUniqueId();
        Long since = this.opening.get(uuid);
        if (since != null && System.currentTimeMillis() - since < 20_000L) {
            // кейс ещё крутится — приз выдаст его конец, а ожидающие проверим позже
            // a case is still spinning — its end gives the prize; pending ones are checked later
            this.plugin.tasks().playerLater(player, () -> this.join(player), 400L);
            return;
        }
        this.plugin.tasks().async(() -> {
            String pending = this.data(uuid, "case_pending");
            if (pending == null || pending.isBlank()) {
                return;
            }
            List<String[]> list = new ArrayList<>();
            for (String entry : pending.split(";")) {
                String[] parts = entry.split("\\|", 4);
                if (parts.length >= 2) {
                    list.add(parts);
                }
            }
            // каждый приз снимается с ожидания только после выдачи; неизвестные остаются
            // each prize leaves the pending list only once given; unknown ones stay
            this.plugin.tasks().playerLater(player, () -> {
                int given = 0;
                int waited = 0;
                String here = this.plugin.service().groupOf(uuid);
                for (String[] parts : list) {
                    Template template = this.template(parts[0]);
                    int index = (int) number(parts[1], -1);
                    Reward prize = this.pendingReward(template, index, parts.length > 2 ? parts[2] : null);
                    if (prize == null) {
                        continue;
                    }
                    // приз для другой карты молча ждёт её / a prize for another map waits for it quietly
                    if (parts.length > 2 && !parts[2].isBlank() && !parts[2].equalsIgnoreCase(here) && physical(prize)) {
                        continue;
                    }
                    if (this.grant(player, template, prize, true, parts.length > 2 ? parts[2] : null,
                            parts.length > 3 && parts[3].contains("r"))) {
                        if (parts.length > 3 && parts[3].contains("w")) {
                            waited++; // ждал карту / waited for the map
                        } else {
                            given++; // открылся, пока игрока не было / opened while the player was away
                        }
                    }
                }
                if (given > 0) {
                    this.send(player, "case-pending", "%count%", String.valueOf(given));
                }
                if (waited > 0) {
                    this.send(player, "case-map-delivered", "%count%", String.valueOf(waited), "%map%", this.plugin.groupDisplayName(here, player));
                }
            }, 60L);
        });
    }

    private void history(UUID uuid, Template template, String rewardText) {
        String old = this.data(uuid, "case_history");
        List<String> lines = new ArrayList<>();
        lines.add(System.currentTimeMillis() + "|" + template.id + "|" + rewardText.replace("\n", " ").replace(";", ","));
        if (old != null && !old.isBlank()) {
            lines.addAll(List.of(old.split(";")));
        }
        int keep = Math.max(1, this.config.getInt("history-size", 20));
        this.data(uuid, "case_history", String.join(";", lines.subList(0, Math.min(keep, lines.size()))));
    }

    // ------------------------------------------------------------------ animations

    private List<ItemStack> strip(Template template, int length) {
        List<ItemStack> icons = new ArrayList<>();
        List<Reward> rewards = template.rewards;
        for (int i = 0; i < length; i++) {
            icons.add(this.icon(rewards.get(ThreadLocalRandom.current().nextInt(rewards.size()))));
        }
        return icons;
    }

    /** Анимация над блоком: предметы меняются всё медленнее и останавливаются на призе. / Above-the-block animation. */
    private void blockAnimation(Player player, Template template, Placed one, Reward prize) {
        View view = this.view(one.id);
        view.busy = true;
        this.ensureIcon(one, view, new ItemStack(Material.AIR));
        this.lid(one, true);
        List<ItemStack> icons = this.strip(template, 22);
        icons.add(this.icon(prize));
        this.blockStep(player, template, one, view, icons, 0, prize);
    }

    private void blockStep(Player player, Template template, Placed one, View view, List<ItemStack> icons, int step, Reward prize) {
        if (step < icons.size()) {
            if (view.icon != null && view.icon.isValid()) {
                ItemStack shown = icons.get(step).clone();
                shown.setAmount(1);
                view.icon.setItemStack(shown);
            }
            try {
                one.block.getWorld().playSound(one.block.clone().add(0.5, 1, 0.5), Sound.BLOCK_NOTE_BLOCK_HAT, 0.7f, 0.8f + step * 0.05f);
            } catch (RuntimeException ignored) {
                // нет звука / no sound
            }
            long delay = 2L + step / 4;
            this.plugin.tasks().locationLater(one.block, () -> this.blockStep(player, template, one, view, icons, step + 1, prize), delay);
            return;
        }
        Rarity rarity = this.rarity(prize.rarity);
        view.prize = rarity.color() + "&l" + this.rewardName(prize, this.plugin.lang().serverLanguage());
        view.applied = null;
        this.applyLabel(one, view);
        this.effects(one.block.clone().add(0.5, 1.4, 0.5), rarity);
        this.plugin.tasks().player(player, () -> this.finish(player, template, prize));
        this.plugin.tasks().locationLater(one.block, () -> {
            view.prize = null;
            view.busy = false;
            view.applied = null;
            this.restoreAbove(one, view);
            this.applyLabel(one, view);
        }, 60L);
    }

    private void effects(Location at, Rarity rarity) {
        try {
            World world = at.getWorld();
            world.playSound(at, rarity.order() >= 3 ? Sound.UI_TOAST_CHALLENGE_COMPLETE : Sound.ENTITY_PLAYER_LEVELUP, 0.8f, 1.0f);
            world.spawnParticle(rarity.order() >= 4 ? Particle.TOTEM_OF_UNDYING : Particle.HAPPY_VILLAGER, at, rarity.order() >= 3 ? 60 : 15,
                    0.4, 0.4, 0.4, 0.2);
            if (rarity.order() >= 3 && this.config.getBoolean("fireworks", true)) {
                org.bukkit.entity.Firework firework = world.spawn(at, org.bukkit.entity.Firework.class, spawned -> {
                    org.bukkit.inventory.meta.FireworkMeta meta = spawned.getFireworkMeta();
                    meta.addEffect(org.bukkit.FireworkEffect.builder().with(org.bukkit.FireworkEffect.Type.BALL_LARGE)
                            .withColor(rarity.order() >= 4 ? org.bukkit.Color.ORANGE : org.bukkit.Color.PURPLE).withFlicker().build());
                    meta.setPower(0);
                    spawned.setFireworkMeta(meta);
                    spawned.getPersistentDataContainer().set(this.tag, PersistentDataType.STRING, "firework");
                });
                firework.detonate();
            }
        } catch (RuntimeException ignored) {
            // старое ядро без частицы / an old core without the particle
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onFireworkDamage(org.bukkit.event.entity.EntityDamageByEntityEvent event) {
        if ("firework".equals(event.getDamager().getPersistentDataContainer().get(this.tag, PersistentDataType.STRING))) {
            event.setCancelled(true); // салют кейса не ранит / the case firework does no damage
        }
    }

    /** Рулетка в меню: ряд предметов едет и останавливается на призе под стрелкой. / The roulette menu. */
    private void roulette(Player player, Template template, Reward prize) {
        Menu menu = new Menu(3, this.plugin.lang().get(player, "case-roulette-title", "%case%", Text.color(this.text(template.name, player))));
        for (int i = 0; i < 27; i++) {
            menu.set(i, Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of()), null);
        }
        menu.set(4, Menu.item(Material.HOPPER, this.plugin.lang().get(player, "case-roulette-arrow"), List.of()), null);
        menu.set(22, Menu.item(Material.HOPPER, this.plugin.lang().get(player, "case-roulette-arrow"), List.of()), null);
        List<ItemStack> icons = this.strip(template, 35); // шаги 0..26 читают до индекса 34 / steps 0..26 read up to index 34
        icons.set(30, this.icon(prize)); // приз окажется в центре (ячейка 13) на последнем шаге / the prize ends in the middle
        menu.open(player);
        this.rouletteStep(player, template, menu, icons, 0, prize);
    }

    private void rouletteStep(Player player, Template template, Menu menu, List<ItemStack> icons, int step, Reward prize) {
        int steps = 26;
        if (step <= steps) {
            for (int i = 0; i < 9; i++) {
                ItemStack shown = icons.get(step + i).clone();
                menu.set(9 + i, shown, null);
            }
            try {
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 0.6f, 0.9f + step * 0.04f);
            } catch (RuntimeException ignored) {
                // нет звука / no sound
            }
            long delay = 1L + step * step / 90L;
            this.plugin.tasks().playerLater(player, () -> this.rouletteStep(player, template, menu, icons, step + 1, prize), delay);
            return;
        }
        Rarity rarity = this.rarity(prize.rarity);
        ItemStack shown = this.icon(prize);
        ItemMeta meta = shown.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(Text.color(rarity.color() + "&l" + this.rewardName(prize, this.plugin.lang().languageOf(player))));
            shown.setItemMeta(meta);
        }
        menu.set(13, shown, null);
        this.effects(player.getLocation().clone().add(0, 1, 0), rarity);
        this.finish(player, template, prize);
        this.plugin.tasks().playerLater(player, () -> {
            if (player.getOpenInventory().getTopInventory().getHolder() == menu) {
                player.closeInventory();
            }
        }, 40L);
    }

    // ------------------------------------------------------------------ more animations

    /** Тег временной сущности анимации. / Tag of a temporary animation entity. */
    private <T extends Entity> T animEntity(Location at, Class<T> type, String owner, java.util.function.Consumer<T> setup) {
        return at.getWorld().spawn(at, type, spawned -> {
            spawned.setPersistent(false);
            spawned.getPersistentDataContainer().set(this.tag, PersistentDataType.STRING, owner + "#anim");
            setup.accept(spawned);
        });
    }

    private static void teleportSmooth(Display display, Location to, int ticks) {
        try {
            display.setTeleportDuration(ticks);
        } catch (Throwable ignored) {
            // старое ядро — без плавности / an old core — no smoothing
        }
        display.teleport(to);
    }

    private void sound(Location at, Sound sound, float volume, float pitch) {
        try {
            at.getWorld().playSound(at, sound, volume, pitch);
        } catch (RuntimeException ignored) {
            // нет звука / no sound
        }
    }

    private void particles(Location at, Particle particle, int count, double spread, double speed) {
        try {
            at.getWorld().spawnParticle(particle, at, count, spread, spread, spread, speed);
        } catch (RuntimeException ignored) {
            // нет частицы / no particle
        }
    }

    private void hideIcon(View view) {
        if (view.icon != null && view.icon.isValid()) {
            view.icon.setItemStack(new ItemStack(Material.AIR));
        }
    }

    /** Конец анимации над блоком: приз в голограмме, эффекты, выдача, через 3 с всё как было. / End of a block animation. */
    private void endOnBlock(Player player, Template template, Placed one, View view, Reward prize, List<Entity> temporary) {
        Rarity rarity = this.rarity(prize.rarity);
        view.prize = rarity.color() + "&l" + this.rewardName(prize, this.plugin.lang().serverLanguage());
        view.applied = null;
        this.applyLabel(one, view);
        this.effects(one.block.clone().add(0.5, 1.6, 0.5), rarity);
        this.plugin.tasks().player(player, () -> this.finish(player, template, prize));
        this.plugin.tasks().locationLater(one.block, () -> {
            for (Entity entity : temporary) {
                if (entity.isValid()) {
                    entity.remove();
                }
            }
            view.prize = null;
            view.busy = false;
            view.applied = null;
            this.restoreAbove(one, view);
            this.applyLabel(one, view);
        }, 60L);
    }

    /**
     * Круг (по умолчанию): призы кружат над блоком и по одному исчезают, остаётся выпавший — он поднимается в центр.
     * Circle (default): prizes orbit above the block and vanish one by one; the one left rises to the middle.
     */
    private void circleAnimation(Player player, Template template, Placed one, Reward prize) {
        View view = this.view(one.id);
        view.busy = true;
        this.lid(one, true);
        this.hideIcon(view);
        Location center = one.block.clone().add(0.5, 1.45, 0.5);
        int count = 8;
        List<ItemStack> icons = this.strip(template, count - 1);
        int prizeAt = ThreadLocalRandom.current().nextInt(count);
        icons.add(prizeAt, this.icon(prize));
        List<ItemDisplay> items = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            ItemStack shown = icons.get(i).clone();
            shown.setAmount(1);
            Location at = orbit(center, 1.15, Math.PI * 2 * i / count);
            ItemDisplay item = this.animEntity(at, ItemDisplay.class, one.id, spawned -> {
                spawned.setBillboard(Display.Billboard.CENTER);
                spawned.setItemStack(shown);
            });
            DisplayUtil.transform(item, 0f, 0f, 0.55f);
            items.add(item);
        }
        this.sound(center, Sound.BLOCK_BEACON_ACTIVATE, 0.6f, 1.6f);
        this.circleStep(player, template, one, view, center, items, prizeAt, 0, prize);
    }

    private static Location orbit(Location center, double radius, double angle) {
        return center.clone().add(Math.cos(angle) * radius, Math.sin(angle * 2) * 0.08, Math.sin(angle) * radius);
    }

    private void circleStep(Player player, Template template, Placed one, View view, Location center, List<ItemDisplay> items,
            int prizeAt, int step, Reward prize) {
        int count = items.size();
        double turn = step * 0.22;
        int alive = 0;
        for (int i = 0; i < count; i++) {
            ItemDisplay item = items.get(i);
            if (item.isValid()) {
                alive++;
                teleportSmooth(item, orbit(center, 1.15, turn + Math.PI * 2 * i / count), 2);
            }
        }
        if (alive > 1) {
            if (step > 10 && step % 5 == 0) {
                // убрать случайный не-призовой / remove a random non-prize one
                List<Integer> others = new ArrayList<>();
                for (int i = 0; i < count; i++) {
                    if (i != prizeAt && items.get(i).isValid()) {
                        others.add(i);
                    }
                }
                ItemDisplay gone = items.get(others.get(ThreadLocalRandom.current().nextInt(others.size())));
                this.particles(gone.getLocation(), Particle.CLOUD, 6, 0.1, 0.02);
                gone.remove();
                this.sound(center, Sound.ENTITY_ITEM_PICKUP, 0.6f, 0.7f + step * 0.02f);
            } else {
                this.sound(center, Sound.BLOCK_NOTE_BLOCK_HAT, 0.35f, 1.2f);
            }
            this.plugin.tasks().locationLater(one.block, () -> this.circleStep(player, template, one, view, center, items, prizeAt, step + 1, prize), 2L);
            return;
        }
        ItemDisplay winner = items.get(prizeAt);
        teleportSmooth(winner, center.clone().add(0, 0.35, 0), 10);
        DisplayUtil.transform(winner, 0f, 0f, 0.85f);
        List<Entity> temporary = new ArrayList<>(items);
        this.plugin.tasks().locationLater(one.block, () -> this.endOnBlock(player, template, one, view, prize, temporary), 10L);
    }

    /**
     * Луч: из кейса поднимается столб света, затем приз вылетает вверх со вспышкой.
     * Beam: a column of light rises from the case, then the prize flies up with a burst.
     */
    private void beamAnimation(Player player, Template template, Placed one, Reward prize) {
        View view = this.view(one.id);
        view.busy = true;
        this.lid(one, true);
        this.hideIcon(view);
        Location base = one.block.clone().add(0.5, 1.0, 0.5);
        this.sound(base, Sound.BLOCK_BEACON_POWER_SELECT, 0.8f, 1.2f);
        this.beamStep(player, template, one, view, base, 0, prize);
    }

    private void beamStep(Player player, Template template, Placed one, View view, Location base, int step, Reward prize) {
        if (step < 24) {
            double height = Math.min(3.2, step * 0.16);
            for (double y = 0; y <= height; y += 0.2) {
                this.particles(base.clone().add(0, y, 0), Particle.END_ROD, 1, 0.03, 0.0);
            }
            this.particles(base.clone().add(0, 0.1, 0), Particle.ENCHANT, 8, 0.4, 0.6);
            if (step % 4 == 0) {
                this.sound(base, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0.7f, 0.6f + step * 0.05f);
            }
            this.plugin.tasks().locationLater(one.block, () -> this.beamStep(player, template, one, view, base, step + 1, prize), 2L);
            return;
        }
        ItemStack shown = this.icon(prize).clone();
        shown.setAmount(1);
        ItemDisplay item = this.animEntity(base.clone().add(0, 0.2, 0), ItemDisplay.class, one.id, spawned -> {
            spawned.setBillboard(Display.Billboard.CENTER);
            spawned.setItemStack(shown);
        });
        DisplayUtil.transform(item, 0f, 0f, 0.8f);
        teleportSmooth(item, base.clone().add(0, 0.95, 0), 12);
        this.plugin.tasks().locationLater(one.block, () -> {
            this.particles(base.clone().add(0, 0.95, 0), Particle.FIREWORK, 40, 0.3, 0.15);
            this.sound(base, Sound.ENTITY_FIREWORK_ROCKET_BLAST, 0.8f, 1.0f);
            this.endOnBlock(player, template, one, view, prize, List.of(item));
        }, 12L);
    }

    /**
     * Четыре сундука появляются вокруг кейса (1.5.4; открыт без блока — вокруг игрока) и открываются по очереди; в последнем,
     * ближнем к игроку, — приз. / Four chests appear around the case (1.5.4; opened without a block — around the player) and open one after
     * another; the last one, the nearest to the player, holds the prize.
     */
    void quadAnimation(Player player, Template template, Placed one, Reward prize) {
        Location middle = (one == null ? player.getLocation().getBlock().getLocation() : one.block.clone()).add(0.5, 0, 0.5);
        String owner = one == null ? "anim-" + player.getUniqueId() : one.id;
        Location eyes = player.getLocation();
        boolean near = one != null && eyes.getWorld() == middle.getWorld();
        double dx = near ? eyes.getX() - middle.getX() : 0;
        double dz = near ? eyes.getZ() - middle.getZ() : 1;
        List<double[]> spots = quadSpots(dx, dz, one == null);
        org.bukkit.block.BlockFace front = Math.abs(dx) > Math.abs(dz) ? dx > 0 ? org.bukkit.block.BlockFace.EAST : org.bukkit.block.BlockFace.WEST
                : dz > 0 ? org.bukkit.block.BlockFace.SOUTH : org.bukkit.block.BlockFace.NORTH;
        List<Entity> temporary = new ArrayList<>();
        List<Location> tops = new ArrayList<>();
        for (double[] spot : spots) {
            Location at = middle.clone().add(spot[0] - 0.5, 0, spot[1] - 0.5);
            org.bukkit.block.data.BlockData data = Material.CHEST.createBlockData();
            if (data instanceof org.bukkit.block.data.Directional directional) {
                // замком к игроку / the lock towards the player
                directional.setFacing(one != null ? front : spot[0] > 0.5 ? org.bukkit.block.BlockFace.WEST : spot[0] < -0.5 ? org.bukkit.block.BlockFace.EAST
                        : spot[1] > 0 ? org.bukkit.block.BlockFace.NORTH : org.bukkit.block.BlockFace.SOUTH);
            }
            temporary.add(this.animEntity(at, org.bukkit.entity.BlockDisplay.class, owner, spawned -> spawned.setBlock(data)));
            tops.add(at.clone().add(0.5, 1.4, 0.5));
            this.particles(at.clone().add(0.5, 0.5, 0.5), Particle.CLOUD, 10, 0.3, 0.02);
        }
        this.sound(middle, Sound.BLOCK_CHEST_LOCKED, 0.8f, 1.0f);
        this.quadStep(player, template, one, prize, middle, tops, temporary, 0);
    }

    /**
     * Где встанут сундуки: крестом или по углам — как дальше от игрока, чтобы ни один не оказался на нём; ближний — последним.
     * Where the chests stand: a cross or the corners — whichever is farther from the player; the nearest comes last.
     */
    static List<double[]> quadSpots(double dx, double dz, boolean around) {
        double[][] cross = {{2, 0}, {0, 2}, {-2, 0}, {0, -2}};
        if (around) {
            return List.of(cross);
        }
        double[][] corners = {{1.5, 1.5}, {-1.5, 1.5}, {-1.5, -1.5}, {1.5, -1.5}};
        java.util.function.ToDoubleFunction<double[]> far = spot -> Math.hypot(spot[0] - dx, spot[1] - dz);
        double[][] best = java.util.Arrays.stream(corners).mapToDouble(far).min().orElse(0) + 0.01 >= java.util.Arrays.stream(cross).mapToDouble(far).min().orElse(0) ? corners : cross;
        List<double[]> spots = new ArrayList<>(List.of(best));
        spots.sort(java.util.Comparator.comparingDouble(far).reversed());
        return spots;
    }

    private void quadStep(Player player, Template template, Placed one, Reward prize, Location middle, List<Location> tops, List<Entity> temporary, int index) {
        if (!player.isOnline()) {
            temporary.forEach(Entity::remove);
            this.release(player.getUniqueId(), one, one != null);
            this.finish(player, template, prize); // приз остаётся в ожидании / the prize stays pending
            return;
        }
        if (index < tops.size()) {
            Location top = tops.get(index);
            boolean last = index == tops.size() - 1;
            ItemStack shown = (last ? this.icon(prize) : this.strip(template, 1).get(0)).clone();
            shown.setAmount(1);
            ItemDisplay item = this.animEntity(top, ItemDisplay.class, one == null ? "anim-" + player.getUniqueId() : one.id, spawned -> {
                spawned.setBillboard(Display.Billboard.CENTER);
                spawned.setItemStack(shown);
            });
            DisplayUtil.transform(item, 0f, 0f, last ? 0.8f : 0.5f);
            temporary.add(item);
            this.sound(top, Sound.BLOCK_CHEST_OPEN, 0.8f, 0.9f + index * 0.1f);
            this.particles(top, last ? Particle.TOTEM_OF_UNDYING : Particle.WITCH, last ? 30 : 10, 0.3, 0.1);
            this.plugin.tasks().locationLater(middle, () -> this.quadStep(player, template, one, prize, middle, tops, temporary, index + 1), last ? 6L : 16L);
            return;
        }
        this.effects(tops.get(tops.size() - 1), this.rarity(prize.rarity));
        this.plugin.tasks().player(player, () -> this.finish(player, template, prize));
        this.plugin.tasks().locationLater(middle, () -> {
            temporary.forEach(entity -> {
                if (entity.isValid()) {
                    entity.remove();
                }
            });
            if (one != null) {
                this.view(one.id).busy = false;
            }
        }, 60L);
    }

    /** Кольцо ячеек колеса в меню на 5 рядов. / The wheel ring of slots in a 5-row menu. */
    private static final int[] WHEEL = {1, 2, 3, 4, 5, 6, 7, 16, 25, 34, 43, 42, 41, 40, 39, 38, 37, 28, 19, 10};

    /**
     * Колесо: призы стоят кругом в меню, подсветка бежит по кругу, замедляется и останавливается на призе.
     * Wheel: prizes stand in a ring in the menu, a highlight runs around, slows down and stops on the prize.
     */
    private void wheel(Player player, Template template, Reward prize) {
        Menu menu = new Menu(5, this.plugin.lang().get(player, "case-roulette-title", "%case%", Text.color(this.text(template.name, player))));
        for (int i = 0; i < 45; i++) {
            menu.set(i, Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of()), null);
        }
        List<ItemStack> icons = this.strip(template, WHEEL.length);
        int target = ThreadLocalRandom.current().nextInt(WHEEL.length);
        icons.set(target, this.icon(prize));
        for (int i = 0; i < WHEEL.length; i++) {
            ItemStack shown = icons.get(i).clone();
            shown.setAmount(1);
            menu.set(WHEEL[i], shown, null);
        }
        menu.set(22, Menu.item(Material.NETHER_STAR, this.plugin.lang().get(player, "case-roulette-arrow"), List.of()), null);
        menu.open(player);
        int total = WHEEL.length * 2 + target;
        this.wheelStep(player, template, menu, icons, 0, total, prize);
    }

    private void wheelStep(Player player, Template template, Menu menu, List<ItemStack> icons, int step, int total, Reward prize) {
        int current = step % WHEEL.length;
        int previous = (step - 1 + WHEEL.length) % WHEEL.length;
        ItemStack before = icons.get(previous).clone();
        before.setAmount(1);
        menu.set(WHEEL[previous], before, null);
        ItemStack lit = icons.get(current).clone();
        lit.setAmount(1);
        ItemMeta meta = lit.getItemMeta();
        if (meta != null) {
            try {
                meta.setEnchantmentGlintOverride(true);
            } catch (Throwable ignored) {
                // старое ядро / an old core
            }
            lit.setItemMeta(meta);
        }
        menu.set(WHEEL[current], lit, null);
        try {
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.4f, 0.8f + (float) step / total);
        } catch (RuntimeException ignored) {
            // нет звука / no sound
        }
        if (step < total) {
            long delay = 1L + (long) Math.pow((double) step / total, 3) * 10L;
            this.plugin.tasks().playerLater(player, () -> this.wheelStep(player, template, menu, icons, step + 1, total, prize), delay);
            return;
        }
        Rarity rarity = this.rarity(prize.rarity);
        ItemStack shown = this.icon(prize);
        ItemMeta prizeMeta = shown.getItemMeta();
        if (prizeMeta != null) {
            prizeMeta.setDisplayName(Text.color(rarity.color() + "&l" + this.rewardName(prize, this.plugin.lang().languageOf(player))));
            shown.setItemMeta(prizeMeta);
        }
        menu.set(22, shown, null);
        this.effects(player.getLocation().clone().add(0, 1, 0), rarity);
        this.finish(player, template, prize);
        this.closeLater(player, menu);
    }

    private void closeLater(Player player, Menu menu) {
        this.plugin.tasks().playerLater(player, () -> {
            if (player.getOpenInventory().getTopInventory().getHolder() == menu) {
                player.closeInventory();
            }
        }, 50L);
    }

    /**
     * Вслепую: 7 закрытых карт, игрок выбирает одну; через 20 секунд без выбора карта открывается сама.
     * Blind pick: 7 closed cards, the player picks one; without a pick in 20 seconds one opens by itself.
     */
    private void blind(Player player, Template template, Reward prize) {
        Menu menu = new Menu(3, this.plugin.lang().get(player, "case-blind-title", "%case%", Text.color(this.text(template.name, player))));
        for (int i = 0; i < 27; i++) {
            menu.set(i, Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of()), null);
        }
        java.util.concurrent.atomic.AtomicBoolean done = new java.util.concurrent.atomic.AtomicBoolean();
        for (int slot = 10; slot <= 16; slot++) {
            int chosen = slot;
            menu.set(slot, Menu.item(Material.PURPLE_STAINED_GLASS_PANE, this.plugin.lang().get(player, "case-blind-card"),
                    List.of(this.plugin.lang().get(player, "case-blind-hint"))), click -> this.reveal(player, template, menu, chosen, prize, done));
        }
        menu.open(player);
        try {
            player.playSound(player.getLocation(), Sound.ITEM_BOOK_PAGE_TURN, 0.8f, 1.0f);
        } catch (RuntimeException ignored) {
            // нет звука / no sound
        }
        this.plugin.tasks().playerLater(player, () -> this.reveal(player, template, menu, 13, prize, done), 400L);
    }

    private void reveal(Player player, Template template, Menu menu, int chosen, Reward prize, java.util.concurrent.atomic.AtomicBoolean done) {
        if (!done.compareAndSet(false, true)) {
            return;
        }
        Rarity rarity = this.rarity(prize.rarity);
        List<ItemStack> others = this.strip(template, 7);
        for (int slot = 10; slot <= 16; slot++) {
            ItemStack shown;
            if (slot == chosen) {
                shown = this.icon(prize);
                ItemMeta meta = shown.getItemMeta();
                if (meta != null) {
                    meta.setDisplayName(Text.color(rarity.color() + "&l" + this.rewardName(prize, this.plugin.lang().languageOf(player))));
                    try {
                        meta.setEnchantmentGlintOverride(true);
                    } catch (Throwable ignored) {
                        // старое ядро / an old core
                    }
                    shown.setItemMeta(meta);
                }
            } else {
                shown = others.get(slot - 10).clone();
                shown.setAmount(1);
            }
            menu.set(slot, shown, null);
        }
        menu.set(chosen - 9, Menu.item(Material.LIME_STAINED_GLASS_PANE, " ", List.of()), null);
        menu.set(chosen + 9, Menu.item(Material.LIME_STAINED_GLASS_PANE, " ", List.of()), null);
        if (player.isOnline()) {
            this.effects(player.getLocation().clone().add(0, 1, 0), rarity);
        }
        this.finish(player, template, prize);
        this.closeLater(player, menu);
    }

    /** Конец анимации: выдать приз и объявить. / The end of the animation: give the prize and announce it. */
    private void finish(Player player, Template template, Reward prize) {
        this.opening.remove(player.getUniqueId());
        this.grant(player, template, prize, true, this.openMaps.remove(player.getUniqueId()));
    }

    // ------------------------------------------------------------------ giving the reward

    /** Выдать приз (поток игрока). / Give the reward (player's thread). */
    boolean grant(Player player, Template template, Reward reward, boolean fromPending) {
        return this.grant(player, template, reward, fromPending, null);
    }

    /**
     * Есть ли в призе вещи для инвентаря карты (предмет, тотем, опыт, команды). Ранг общий на весь сервер — не считается.
     * Whether the prize has things for the map inventory (item, totem, xp, commands). A rank is server-wide — not counted.
     */
    private static boolean physical(Reward reward) {
        return reward.item != null || !reward.kit.isEmpty() || !reward.totem.isEmpty() || reward.xp > 0 || !reward.commands.isEmpty();
    }

    /** Команда выдачи ранга из приза ("" — нет ранга). / The rank command of a prize ("" — no rank). */
    private String rankCommand(Reward reward) {
        if (reward.rank.isEmpty()) {
            return "";
        }
        Rank rank = this.ranks.get(reward.rank);
        if (rank == null) {
            return "";
        }
        return reward.time.isBlank() ? rank.forever() : rank.give().replace("%time%", reward.time);
    }

    /**
     * map — карта открытия. Кейс за другую карту (открыт в хабе): предмет, тотем, опыт и команды ждут, пока игрок
     * зайдёт на ту карту (инвентари карт разные); деньги — на ту карту. / map — the map of the opening. A case for
     * another map (opened in the hub): item, totem, xp and commands wait until the player enters that map.
     */
    boolean grant(Player player, Template template, Reward reward, boolean fromPending, String map) {
        return this.grant(player, template, reward, fromPending, map, false);
    }

    boolean grant(Player player, Template template, Reward reward, boolean fromPending, String map, boolean rankGiven) {
        UUID uuid = player.getUniqueId();
        if (!player.isOnline() || Bukkit.getPlayer(uuid) != player) {
            return false; // вышел или перезашёл — приз в ожидании, выдастся при входе / left or relogged — stays pending
        }
        if (map != null && !map.isBlank() && physical(reward) && !map.equalsIgnoreCase(this.plugin.service().groupOf(uuid))) {
            String waiting = map;
            String rankLine = rankGiven ? "" : this.rankCommand(reward);
            if (!rankLine.isBlank()) {
                // ранг общий на сервер — выдаётся сразу, остальное ждёт карту / a rank is server-wide — given now, the rest waits
                ConsoleLine.run(this.plugin, List.of(rankLine), player.getName(), uuid);
            }
            boolean markRank = rankGiven || !rankLine.isBlank();
            this.plugin.tasks().async(() -> {
                if (fromPending) {
                    this.removePending(uuid, template.id, reward.index);
                }
                this.addPending(uuid, template.id, reward.index, waiting, markRank, true);
            });
            String language = this.plugin.lang().languageOf(player);
            this.send(player, "case-prize-waits", "%reward%", Text.color(this.rarity(reward.rarity).color() + this.rewardName(reward, language)),
                    "%map%", this.plugin.groupDisplayName(map, player));
            return false;
        }
        if (fromPending) {
            this.plugin.tasks().async(() -> this.removePending(uuid, template.id, reward.index));
        }
        if (reward.item != null) {
            this.giveItem(player, reward.item.clone());
        }
        if (!reward.totem.isEmpty()) {
            ItemStack totem = this.totemItem(reward.totem, reward.days);
            if (totem != null) {
                this.giveItem(player, totem);
            }
        }
        if (!reward.kit.isEmpty()) {
            this.plugin.extras().joinKits().prize(player, reward.kit);
        }
        if (reward.xp > 0) {
            player.giveExpLevels(reward.xp);
        }
        List<String> commands = new ArrayList<>(reward.commands);
        if (!reward.rank.isEmpty() && !rankGiven) {
            Rank rank = this.ranks.get(reward.rank);
            if (rank != null) {
                String command = reward.time.isBlank() ? rank.forever() : rank.give().replace("%time%", reward.time);
                if (!command.isBlank()) {
                    commands.add(command);
                }
            }
        }
        if (!commands.isEmpty()) {
            ConsoleLine.run(this.plugin, commands, player.getName(), uuid);
        }
        BigDecimal money = reward.money;
        String key = reward.key;
        int amount = reward.amount;
        Location where = player.getLocation();
        this.plugin.tasks().async(() -> {
            if (money != null && money.signum() > 0) {
                Currency currency = this.currencyOf(reward.currency);
                String target = map != null && !map.isBlank() ? map : this.data(uuid, "case_map");
                String group = target == null || target.isBlank() ? this.groupAt(where, currency, player) : currency.storageGroup(target);
                this.accounts().deposit(uuid, currency, group, money, TxType.CASE_WIN, "case", null, "case " + template.id);
            }
            if (!key.isEmpty() && this.template(key) != null) {
                this.addVirtualKeys(uuid, key, amount);
            }
        });
        String language = this.plugin.lang().languageOf(player);
        Rarity rarity = this.rarity(reward.rarity);
        boolean cash = money != null && money.signum() > 0;
        if (!this.plugin.extras().winScreen().show(uuid, "case", cash ? this.currencyOf(reward.currency) : null, cash ? money : null, rarity.color() + this.rewardName(reward, language), rarity.order())) {
            this.send(player, "case-won", "%reward%", Text.color(rarity.color() + this.rewardName(reward, language)), "%case%", Text.color(this.text(template.name, player)));
        }
        if (!key.isEmpty()) {
            // виртуальный ключ не виден в инвентаре — подсказать, где он / a virtual key is not in the inventory — say where it is
            this.raw(player, "case-key-virtual-hint", "%label%", this.config.getString("command", "ibcase"));
        }
        if (rarity.broadcast() && this.config.getBoolean("broadcast", true)) {
            for (Player online : Bukkit.getOnlinePlayers()) {
                String lang = this.plugin.lang().languageOf(online);
                this.send(online, "case-broadcast", "%player%", player.getName(),
                        "%reward%", Text.color(rarity.color() + this.rewardName(reward, lang)), "%case%", Text.color(this.text(template.name, lang)));
            }
            this.plugin.notify(IBEconomy.Notice.CASES, "🎁 " + Text.strip(this.plugin.lang().server("case-broadcast",
                    "%player%", player.getName(), "%reward%", Text.color(this.rewardName(reward, this.plugin.lang().serverLanguage())),
                    "%case%", Text.color(this.serverText(template.name)))));
        }
        return true;
    }

    // ------------------------------------------------------------------ placeholders

    @Override
    public String placeholder(org.bukkit.OfflinePlayer player, String params) {
        if (player == null) {
            return null;
        }
        if (params.equals("cases_opened")) {
            return String.valueOf(number(this.data(player.getUniqueId(), "case_opened"), 0));
        }
        // case_keys — все виртуальные, case_keys_items — все ключи-предметы, case_keys_total — всё вместе;
        // с _<шаблон> в конце — только для этого кейса.
        // case_keys — all virtual, case_keys_items — all key items, case_keys_total — both; with _<template> — one case only.
        if (params.equals("case_keys") || params.startsWith("case_keys_")) {
            String rest = params.equals("case_keys") ? "" : params.substring("case_keys_".length());
            String kind = "virtual";
            if (rest.equals("items") || rest.startsWith("items_")) {
                kind = "items";
                rest = rest.equals("items") ? "" : rest.substring("items_".length());
            } else if (rest.equals("total") || rest.startsWith("total_")) {
                kind = "total";
                rest = rest.equals("total") ? "" : rest.substring("total_".length());
            }
            if (!rest.isEmpty() && this.template(rest) == null) {
                return null;
            }
            List<String> ids = rest.isEmpty() ? this.templateIds() : List.of(lower(rest));
            UUID uuid = player.getUniqueId();
            int virtual = 0;
            int items = 0;
            if (!kind.equals("items")) {
                for (String id : ids) {
                    virtual += this.virtualKeys(uuid, id);
                }
            }
            if (!kind.equals("virtual")) {
                Map<String, Integer> counted = this.itemKeyCounts(player.getPlayer());
                for (String id : ids) {
                    items += counted.getOrDefault(id, 0);
                }
            }
            return String.valueOf(kind.equals("virtual") ? virtual : kind.equals("items") ? items : virtual + items);
        }
        return null;
    }

    /**
     * Ключи-предметы игрока по шаблонам. Инвентарь читается только в потоке игрока: плейсхолдеры часто
     * спрашивают из другого потока (TAB), тогда отдаётся число, посчитанное не больше секунды назад.
     * A player's key items per template. The inventory is read on the player's thread only: placeholders are often
     * asked from another thread (TAB), then a count made at most a second ago is returned.
     */
    Map<String, Integer> itemKeyCounts(Player player) {
        if (player == null || !player.isOnline()) {
            return Map.of();
        }
        UUID uuid = player.getUniqueId();
        boolean here;
        try {
            here = Bukkit.isOwnedByCurrentRegion(player);
        } catch (Throwable old) {
            here = Bukkit.isPrimaryThread(); // ядро без регионов / a core without regions
        }
        if (here) {
            Map<String, Integer> counted = this.countItemKeys(player);
            this.itemKeyCache.put(uuid, counted);
            this.itemKeyCounted.put(uuid, System.currentTimeMillis());
            return counted;
        }
        long at = this.itemKeyCounted.getOrDefault(uuid, 0L);
        if (System.currentTimeMillis() - at > 1000L) {
            this.itemKeyCounted.put(uuid, System.currentTimeMillis());
            this.plugin.tasks().player(player, () -> {
                if (player.isOnline()) {
                    this.itemKeyCache.put(uuid, this.countItemKeys(player));
                }
            });
        }
        return this.itemKeyCache.getOrDefault(uuid, Map.of());
    }

    private Map<String, Integer> countItemKeys(Player player) {
        Map<String, Integer> counted = new java.util.HashMap<>();
        for (ItemStack item : player.getInventory().getContents()) {
            String id = this.keyOf(item);
            if (id != null) {
                counted.merge(id, item.getAmount(), Integer::sum);
            }
        }
        return counted;
    }

    @EventHandler
    public void onQuitKeys(org.bukkit.event.player.PlayerQuitEvent event) {
        this.itemKeyCache.remove(event.getPlayer().getUniqueId());
        this.itemKeyCounted.remove(event.getPlayer().getUniqueId());
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        Cases feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("ibcase"), this.commandAliases(List.of("cases", "crates")), null) {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                feature.handle(sender, label, args);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return feature.complete(sender, args);
            }
        });
    }

    private List<String> mapWords(String prefix, boolean all) {
        List<String> words = new ArrayList<>(List.of(prefix + "here"));
        if (all) {
            words.add(prefix + "all");
        }
        for (String group : this.plugin.service().groups().asMap().keySet()) {
            if (this.mapAllowed(group)) {
                words.add(prefix + MapPick.shortName(group));
            }
        }
        return words;
    }

    List<String> complete(CommandSender sender, String[] args) {
        boolean admin = sender.hasPermission("ibeconomy.case.admin");
        if (args.length == 1) {
            List<String> list = new ArrayList<>(List.of("keys", "history"));
            if (this.config.getBoolean("command-open", false) || admin) {
                list.add("open");
            }
            if (admin) {
                list.addAll(List.of("create", "delete", "list", "templates", "template", "holo", "givekey", "takekey", "givetotem", "additem", "addprize"));
            }
            return list;
        }
        String action = lower(args[0]);
        if (action.equals("holo") && admin) {
            List<String> ids = new ArrayList<>(this.placedIds());
            ids.add("all");
            return args.length == 2 ? ids : args.length == 3 ? LabelLook.KEYS : args.length == 4 ? LabelLook.complete(lower(args[2])) : List.of();
        }
        boolean prizes = action.equals("addprize") || action.equals("additem")
                || action.equals("template") && args.length > 3 && List.of("removeitem", "info").contains(lower(args[1]));
        if (admin && prizes && args.length > 3 && args[args.length - 1].startsWith("@")) {
            return this.mapWords("@", true);
        }
        if (action.equals("addprize") && admin && args.length > 4) {
            if (args.length == 5) {
                return PRIZES;
            }
            boolean value = args.length == 6;
            return switch (lower(args[4])) {
                case "money" -> value ? List.of("500", "1000", "5000") : args.length == 7
                        ? new ArrayList<>(this.plugin.service().currencyManager().ids()) : this.mapWords("@", true);
                case "item" -> value ? List.of("DIAMOND:3", "NETHERITE_INGOT:1", "GOLDEN_APPLE:4") : this.mapWords("@", true);
                case "rank" -> value ? new ArrayList<>(this.ranks.keySet()) : args.length == 7 ? List.of("1d", "7d", "30d") : this.mapWords("@", true);
                case "key" -> value ? this.templateIds() : args.length == 7 ? List.of("1", "3") : this.mapWords("@", true);
                case "totem" -> value ? new ArrayList<>(this.totems.keySet()) : args.length == 7 ? List.of("3", "7") : this.mapWords("@", true);
                case "kit" -> value ? this.plugin.extras().joinKits().ids() : this.mapWords("@", true);
                case "xp" -> value ? List.of("5", "15", "30") : this.mapWords("@", true);
                default -> List.of();
            };
        }
        if (action.equals("additem") && admin && args.length == 5) {
            return this.mapWords("@", true);
        }
        if (action.equals("template") && admin && args.length == 5 && lower(args[1]).equals("map")) {
            return List.of("copy", "empty", "reset");
        }
        if (action.equals("template") && admin && (args.length == 5 && lower(args[1]).equals("removeitem") || args.length == 4 && lower(args[1]).equals("info"))) {
            return this.mapWords("@", true);
        }
        if (action.equals("template") && admin) {
            String sub = args.length > 1 ? lower(args[1]) : "";
            if (args.length == 2) {
                return List.of("create", "set", "map", "removeitem", "delete", "info");
            }
            if (args.length == 3) {
                return sub.equals("create") ? List.of("<id>") : this.templateIds();
            }
            if (args.length == 4) {
                return switch (sub) {
                    case "create" -> this.templateIds();
                    case "set" -> TEMPLATE_FIELDS;
                    case "map" -> this.mapWords("", false);
                    case "removeitem" -> {
                        Template t = this.template(args[2]);
                        List<String> numbers = new ArrayList<>();
                        for (int i = 1; t != null && i <= t.rewards.size(); i++) {
                            numbers.add(String.valueOf(i));
                        }
                        yield numbers;
                    }
                    default -> List.of();
                };
            }
            if (args.length == 5 && sub.equals("set")) {
                return switch (lower(args[3])) {
                    case "key" -> List.of("true", "false");
                    case "hologram" -> List.of("true", "false", "default");
                    case "animation" -> withDefault(BLOCK_ANIMATIONS);
                    case "effect" -> withDefault(EFFECTS);
                    case "above" -> withDefault(ABOVE);
                    case "effect-color" -> List.of("#FFC93C", "#B04DFF", "#4FC3F7", "default");
                    case "currency" -> List.of("dollars", "rubies");
                    case "icon" -> List.of("CHEST", "ENDER_CHEST", "BARREL", "PURPLE_SHULKER_BOX", "YELLOW_SHULKER_BOX");
                    default -> List.of();
                };
            }
            return List.of();
        }
        if (args.length == 2) {
            return switch (action) {
                case "open", "additem", "addprize" -> this.templateIds();
                case "delete" -> this.placedIds();
                case "givekey", "takekey", "givetotem" -> {
                    List<String> names = new ArrayList<>();
                    for (Player online : Bukkit.getOnlinePlayers()) {
                        names.add(online.getName());
                    }
                    yield names;
                }
                default -> List.of();
            };
        }
        if (args.length == 3) {
            return switch (action) {
                case "create", "givekey", "takekey" -> this.templateIds();
                case "givetotem" -> new ArrayList<>(this.totems.keySet());
                case "additem", "addprize" -> new ArrayList<>(this.rarities.keySet());
                default -> List.of();
            };
        }
        if (args.length == 4) {
            return switch (action) {
                case "create" -> new ArrayList<>(this.plugin.service().groups().names());
                case "givekey", "takekey" -> List.of("1", "5", "10");
                case "givetotem" -> List.of("1", "3", "7");
                case "additem", "addprize" -> List.of("1", "5", "10", "25");
                default -> List.of();
            };
        }
        if (args.length == 5 && action.equals("givekey")) {
            return List.of("virtual", "item");
        }
        return List.of();
    }

    void handle(CommandSender sender, String label, String[] args) {
        if (!this.enabled) {
            this.send(sender, "feature-disabled");
            return;
        }
        String action = args.length == 0 ? "keys" : lower(args[0]);
        boolean admin = sender.hasPermission("ibeconomy.case.admin");
        switch (action) {
            case "keys" -> this.showKeys(sender);
            case "history" -> this.showHistory(sender);
            case "open" -> {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (!admin && !this.config.getBoolean("command-open", false)) {
                    this.send(sender, "no-permission");
                    return;
                }
                if (args.length < 2 || !this.openMenu(player, args[1])) {
                    this.send(sender, "case-template-unknown", "%name%", args.length < 2 ? "?" : args[1], "%templates%", String.join(", ", this.templateIds()));
                }
            }
            default -> {
                if (!admin) {
                    this.send(sender, "case-help", "%label%", label);
                    return;
                }
                this.admin(sender, label, action, args);
            }
        }
    }

    private void showKeys(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        Map<String, Integer> items = new HashMap<>();
        for (Template template : this.templates.values()) {
            if (template.key) {
                items.put(template.id, this.itemKeys(player, template.id));
            }
        }
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            boolean any = false;
            for (Template template : this.templates.values()) {
                if (!template.key) {
                    continue;
                }
                int virtual = this.virtualKeys(uuid, template.id);
                int inHand = items.getOrDefault(template.id, 0);
                if (virtual + inHand > 0) {
                    any = true;
                    this.raw(player, "case-keys-line", "%case%", Text.color(this.text(template.name, player)),
                            "%virtual%", String.valueOf(virtual), "%items%", String.valueOf(inHand));
                }
            }
            if (!any) {
                this.send(player, "case-keys-none");
            }
        });
    }

    private void showHistory(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            String history = this.data(uuid, "case_history");
            if (history == null || history.isBlank()) {
                this.send(player, "case-history-empty");
                return;
            }
            SimpleDateFormat format = new SimpleDateFormat("dd.MM HH:mm");
            for (String line : history.split(";")) {
                String[] parts = line.split("\\|", 3);
                if (parts.length < 3) {
                    continue;
                }
                Template template = this.template(parts[1]);
                this.raw(player, "case-history-line", "%time%", format.format(new Date(number(parts[0], 0))),
                        "%case%", Text.color(template == null ? parts[1] : this.text(template.name, player)), "%reward%", parts[2]);
            }
        });
    }

    /** Команда скопирована из гайда вместе с пояснением «# …» — оно отбрасывается. / A command copied with its "# …" comment. */
    static String[] withoutComment(String[] args) {
        for (int i = 1; i < args.length; i++) {
            if (args[i].equals("#") && !(args.length > 3 && args[0].equalsIgnoreCase("template") && args[1].equalsIgnoreCase("set"))) {
                return java.util.Arrays.copyOf(args, i);
            }
        }
        return args;
    }

    private static Placed copy(Placed from) {
        Placed to = new Placed();
        to.id = from.id;
        to.template = from.template;
        to.block = from.block.clone();
        to.map = from.map;
        to.holo.putAll(from.holo);
        return to;
    }

    // ------------------------------------------------------------------ 1.5.7: copying a map

    void copyOut(String world, ConfigurationSection into) {
        synchronized (this.placed) {
            for (Placed one : this.placed.values()) {
                if (one.block.getWorld() != null && one.block.getWorld().getName().equals(world)) {
                    ConfigurationSection section = into.createSection(one.id);
                    section.set("x", one.block.getBlockX());
                    section.set("y", one.block.getBlockY());
                    section.set("z", one.block.getBlockZ());
                    section.set("template", one.template);
                    section.set("map", one.map);
                    section.set("holo", LabelLook.forFile(one.holo));
                }
            }
        }
    }

    /** Имя нового кейса; "" — на этом блоке уже кейс; null — нет такого вида кейса. / The new case's name; "" — a case is on that block already; null — no such case kind. */
    String copyIn(ConfigurationSection section, World world) {
        String template = section.getString("template", "");
        if (this.template(template) == null) {
            return null;
        }
        Placed one = new Placed();
        one.block = new Location(world, section.getInt("x"), section.getInt("y"), section.getInt("z"));
        if (this.at(one.block.getBlock()) != null) {
            return "";
        }
        one.id = this.freeCase(template);
        one.template = template;
        one.map = section.getString("map");
        one.holo.putAll(LabelLook.read(section.getConfigurationSection("holo")));
        synchronized (this.placed) {
            this.placed.put(one.id, one);
        }
        return one.id;
    }

    void copyDone(java.util.Collection<String> gone) {
        for (String name : gone) {
            Placed now = this.placedCase(name);
            if (now != null) {
                synchronized (this.placed) {
                    this.placed.remove(now.id);
                }
                this.despawn(now);
            }
        }
        this.savePlaced();
    }

    /** 1.5.6: для «Вернуть»; before = null — кейса не было. / For undo; before = null — there was no case. */
    private void remember(CommandSender who, String what, String name, Placed before) {
        this.plugin.extras().editor().undo().push(who, what, "case", name, this.back(what, name, before), () -> this.back("edit", name, this.placedCase(name)));
    }

    /** Вернуть кейс таким; before = null — убрать. / Put the case back like this; before = null — take it away. */
    private java.util.function.Supplier<String> back(String what, String name, Placed before) {
        Placed kept = before == null ? null : copy(before);
        return () -> {
            Placed now = this.placedCase(name);
            if (kept == null) {
                if (now != null) {
                    this.unplace(now);
                }
                return name;
            }
            Placed there = this.at(kept.block.getBlock());
            if (there != null && there != now || what.equals("delete") && there != null) {
                return null; // на этом блоке уже другой кейс / another case is on that block already
            }
            Placed old = copy(kept);
            if (what.equals("delete") && now != null) {
                old.id = this.freeCase(kept.template);
            } else if (now != null) {
                this.unplace(now);
            }
            synchronized (this.placed) {
                this.placed.put(old.id, old);
            }
            this.savePlaced();
            return old.id;
        };
    }

    private void unplace(Placed one) {
        synchronized (this.placed) {
            this.placed.remove(one.id);
        }
        this.despawn(one);
        this.savePlaced();
    }

    /** Свободное имя: donate-1, donate-2. / A free name. */
    private String freeCase(String template) {
        int number = 1;
        while (this.placedCase(template + "-" + number) != null) {
            number++;
        }
        return template + "-" + number;
    }

    /** 1.5.6: поставить кейс на блок, на который смотрит игрок. / Put a case on the block the player looks at. */
    void place(Player player, String template, String map) {
        String[] args = map.isEmpty() ? new String[] {"create", this.freeCase(template), template} : new String[] {"create", this.freeCase(template), template, map};
        this.admin(player, Actions.label(this, "ibcase"), "create", args);
    }

    void unplace(Player player, Placed one) {
        this.remember(player, "delete", one.id, one);
        this.unplace(one);
    }

    /** 1.5.6: перенести кейс на блок, на который смотрит игрок; false — нельзя, причина в чате. / Move a case to the block looked at; false — no, the reason is in the chat. */
    boolean moveTo(Player player, Placed one) {
        Block block = player.getTargetBlockExact(6);
        if (block == null || block.getType().isAir()) {
            this.send(player, "case-look-at-block");
            return false;
        }
        if (this.at(block) != null) {
            this.send(player, "case-exists", "%name%", this.at(block).id);
            return false;
        }
        Placed moved = copy(one);
        moved.block = block.getLocation();
        return this.replace(player, "move", one, moved);
    }

    /** 1.5.6: другой шаблон или карта у поставленного кейса ('' — карта, где он стоит). / Another template or map of a placed case ('' — the map it stands on). */
    boolean change(Player player, Placed one, String template, String map) {
        Placed changed = copy(one);
        changed.template = template;
        changed.map = map.isEmpty() ? null : this.plugin.service().groups().resolve(map);
        return this.replace(player, "edit", one, changed);
    }

    private boolean replace(Player player, String what, Placed one, Placed next) {
        String map = this.mapOf(next, player);
        if (!this.mapAllowed(map)) {
            this.send(player, "case-map-create", "%map%", this.plugin.groupDisplayName(map, player), "%label%", Actions.label(this, "ibcase"), "%name%", next.id,
                    "%case%", next.template);
            return false;
        }
        this.remember(player, what, one.id, one);
        this.unplace(one);
        synchronized (this.placed) {
            this.placed.put(next.id, next);
        }
        this.savePlaced();
        return true;
    }

    private void admin(CommandSender sender, String label, String action, String[] raw) {
        String[] args = withoutComment(raw);
        String id = args.length > 1 ? lower(args[1]) : "";
        if (action.equals("additem") || action.equals("addprize")) {
            this.addCommand(sender, label, action, args);
            return;
        }
        switch (action) {
            case "create" -> {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (id.isEmpty() || !id.matches("[a-z0-9_-]+") || args.length < 3) {
                    this.send(sender, "case-help", "%label%", label);
                    return;
                }
                Template template = this.template(args[2]);
                if (template == null) {
                    this.send(sender, "case-template-unknown", "%name%", args[2], "%templates%", String.join(", ", this.templateIds()));
                    return;
                }
                if (this.placedCase(id) != null) {
                    this.send(sender, "case-exists", "%name%", id);
                    return;
                }
                Block block = player.getTargetBlockExact(6);
                if (block == null || block.getType().isAir()) {
                    this.send(sender, "case-look-at-block");
                    return;
                }
                if (this.at(block) != null) {
                    this.send(sender, "case-exists", "%name%", this.at(block).id);
                    return;
                }
                Placed one = new Placed();
                one.id = id;
                one.template = template.id;
                one.block = block.getLocation();
                if (args.length > 3) {
                    String map = this.plugin.service().groups().resolve(args[3]);
                    if (map == null) {
                        this.send(sender, "unknown-map", "%input%", args[3], "%maps%", String.join(", ", this.plugin.service().groups().names()));
                        return;
                    }
                    one.map = map;
                }
                if (!this.labelShown(one)) {
                    LabelLook.change(one.holo, "on", ""); // новый кейс всегда с надписью, даже если у вида её когда-то выключили / a new case always has its label, even if the kind's one was switched off once
                }
                String map = this.mapOf(one, player);
                if (!this.mapAllowed(map)) {
                    this.send(sender, "case-map-create", "%map%", this.plugin.groupDisplayName(map, player), "%label%", label, "%name%", id,
                            "%case%", template.id);
                    return;
                }
                synchronized (this.placed) {
                    this.placed.put(id, one);
                }
                this.savePlaced();
                this.remember(sender, "create", id, null);
                this.send(sender, "case-created", "%name%", id, "%case%", Text.color(this.text(template.name, sender)));
            }
            case "delete" -> {
                Placed one = this.placedCase(id);
                if (one == null) {
                    this.send(sender, "case-not-found", "%name%", id);
                    return;
                }
                this.send(sender, "case-deleted", "%name%", one.id);
                this.remember(sender, "delete", one.id, one);
                this.unplace(one);
            }
            case "list" -> {
                List<String> ids = this.placedIds();
                if (ids.isEmpty()) {
                    this.send(sender, "case-none", "%label%", label);
                    return;
                }
                for (String each : ids) {
                    Placed one = this.placedCase(each);
                    Location l = one.block;
                    this.raw(sender, "case-list-line", "%name%", each, "%template%", one.template,
                            "%where%", l.getWorld().getName() + " " + l.getBlockX() + " " + l.getBlockY() + " " + l.getBlockZ()
                                    + " → " + Text.strip(Text.color(this.plugin.groupDisplayName(this.mapOf(one, null), sender))));
                }
            }
            case "template" -> this.templateCommand(sender, label, args);
            case "holo", "hologram" -> this.holoCommand(sender, label, raw);
            case "templates" -> {
                List<String> names = new ArrayList<>();
                for (Template template : this.templates.values()) {
                    names.add(template.id + " (" + Text.strip(Text.color(this.text(template.name, sender))) + ")");
                }
                this.send(sender, "case-templates", "%templates%", String.join(", ", names));
            }
            case "givekey", "takekey" -> {
                if (args.length < 3) {
                    this.send(sender, "case-help", "%label%", label);
                    return;
                }
                Template template = this.template(args[2]);
                if (template == null) {
                    this.send(sender, "case-template-unknown", "%name%", args[2], "%templates%", String.join(", ", this.templateIds()));
                    return;
                }
                int amount = (int) Math.max(1, Math.min(10_000, args.length > 3 ? number(args[3], 1) : 1));
                boolean asItem = args.length > 4 && lower(args[4]).equals("item");
                var known = this.plugin.service().find(args[1]);
                org.bukkit.OfflinePlayer target = known == null ? null : Bukkit.getOfflinePlayer(known.uuid());
                if (target == null) {
                    this.send(sender, "player-not-found", "%player%", args[1]);
                    return;
                }
                UUID uuid = target.getUniqueId();
                String caseName = Text.color(this.text(template.name, sender));
                if (action.equals("takekey")) {
                    this.plugin.tasks().async(() -> {
                        this.addVirtualKeys(uuid, template.id, -amount);
                        this.send(sender, "case-key-taken", "%player%", args[1], "%amount%", String.valueOf(amount), "%case%", caseName);
                    });
                    return;
                }
                Player online = target.getPlayer();
                if (asItem && online != null) {
                    this.plugin.tasks().player(online, () -> {
                        int left = amount;
                        while (left > 0) {
                            int part = Math.min(64, left);
                            this.giveItem(online, this.keyItem(template.id, part, online));
                            left -= part;
                        }
                    });
                } else {
                    this.plugin.tasks().async(() -> this.addVirtualKeys(uuid, template.id, amount));
                }
                this.send(sender, "case-key-given", "%player%", args[1], "%amount%", String.valueOf(amount), "%case%", caseName);
                if (online != null) {
                    this.send(online, "case-key-received", "%amount%", String.valueOf(amount), "%case%", Text.color(this.text(template.name, online)));
                }
            }
            case "givetotem" -> {
                if (args.length < 3) {
                    this.send(sender, "case-help", "%label%", label);
                    return;
                }
                Player online = Bukkit.getPlayerExact(args[1]);
                if (online == null) {
                    this.send(sender, "player-not-found", "%player%", args[1]);
                    return;
                }
                int days = args.length > 3 ? (int) number(args[3], 0) : 0;
                ItemStack totem = this.totemItem(args[2], days);
                if (totem == null) {
                    this.send(sender, "case-totem-unknown", "%name%", args[2], "%totems%", String.join(", ", this.totems.keySet()));
                    return;
                }
                this.plugin.tasks().player(online, () -> this.giveItem(online, totem));
                this.send(sender, "case-totem-given", "%player%", online.getName(), "%totem%", String.valueOf(totem.getItemMeta().getDisplayName()));
            }
            default -> this.send(sender, "case-help", "%label%", label);
        }
    }

    // ------------------------------------------------------------------ prizes by commands (1.5.0)

    /** Какие призы меняет команда: common — общие, иначе карта. / Which prizes a command changes: common or a map's. */
    private record Target(boolean ok, String group, String[] args) {
    }

    /**
     * Слово @карта в команде: @anarchy, @here — карта, где стоит админ, @all — общие призы. Без него: если у карты админа
     * уже есть свой список призов, меняется он, иначе общий.
     * The word @map in a command: @anarchy, @here — the admin's map, @all — the common prizes. Without it: the admin's map
     * list when that map already has its own, otherwise the common one.
     */
    private Target target(CommandSender sender, Template template, String[] args) {
        List<String> rest = new ArrayList<>();
        String word = null;
        for (int i = 0; i < args.length; i++) {
            // @ внутри команды-приза (/say @a) не трогаем: карта — третье слово с конца разбора ниже / see addCommand for commands
            if (word == null && args[i].length() > 1 && args[i].startsWith("@") && !args[i].matches("@[aeprsn](\\[.*)?")) {
                word = args[i].substring(1);
            } else {
                rest.add(args[i]);
            }
        }
        String[] left = rest.toArray(new String[0]);
        Player player = sender instanceof Player p ? p : null;
        if (word == null) {
            String here = player == null ? null : this.plugin.service().groupOf(player);
            return new Target(true, this.mapKey(template, here) == null ? null : here, left);
        }
        if (word.equalsIgnoreCase("all")) {
            return new Target(true, null, left);
        }
        return this.mapTarget(sender, word, left);
    }

    private Target mapTarget(CommandSender sender, String word, String[] left) {
        String group;
        if (word.equalsIgnoreCase("here")) {
            if (!(sender instanceof Player player)) {
                this.send(sender, "players-only");
                return new Target(false, null, left);
            }
            group = this.plugin.service().groupOf(player);
        } else {
            group = this.plugin.service().groups().resolve(word);
        }
        if (group == null) {
            this.send(sender, "unknown-map", "%input%", word, "%maps%", String.join(", ", this.plugin.service().groups().names()));
            return new Target(false, null, left);
        }
        if (!this.mapAllowed(group)) {
            this.send(sender, "case-map-off", "%map%", this.plugin.groupDisplayName(group, sender));
            return new Target(false, null, left);
        }
        return new Target(true, group, left);
    }

    private String targetName(String group, CommandSender viewer) {
        return group == null ? this.plugin.lang().get(viewer, "case-maps-common") : this.plugin.groupDisplayName(group, viewer);
    }

    /** Путь списка призов в файле. / The path of the prize list in the file. */
    private String rewardsPath(Template template, String group) {
        String base = "cases." + template.id;
        if (group == null) {
            return base + ".rewards";
        }
        String key = this.mapKey(template, group);
        return base + ".maps." + (key == null ? MapPick.shortName(group) : key) + ".rewards";
    }

    /** Список из файла; форма «maps: {карта: [призы]}» тоже понимается. / The list from the file; "maps: {map: [prizes]}" works too. */
    private static List<Map<?, ?>> prizes(YamlConfiguration yaml, String path) {
        String parent = path.substring(0, path.length() - ".rewards".length());
        return new ArrayList<>(path.contains(".maps.") && yaml.isList(parent) ? yaml.getMapList(parent) : yaml.getMapList(path));
    }

    /** /ibcase additem — из руки; /ibcase addprize — деньги, рубины, привилегия, ключ, тотем, опыт, предмет, команда. */
    private void addCommand(CommandSender sender, String label, String action, String[] raw) {
        String id = raw.length > 1 ? lower(raw[1]) : "";
        Template template = this.template(id);
        if (template == null) {
            this.send(sender, "case-template-unknown", "%name%", id, "%templates%", String.join(", ", this.templateIds()));
            return;
        }
        Target target = this.target(sender, template, raw);
        if (!target.ok()) {
            return;
        }
        String[] args = target.args();
        boolean hand = action.equals("additem");
        if (args.length < (hand ? 4 : 6)) {
            this.send(sender, hand ? "case-help" : "case-addprize-help", "%label%", label);
            return;
        }
        String rarity = lower(args[2]);
        if (!this.rarities.containsKey(rarity)) {
            this.send(sender, "case-rarity-unknown", "%name%", args[2], "%rarities%", String.join(", ", this.rarities.keySet()));
            return;
        }
        int weight = (int) Math.max(1, number(args[3], 1));
        Map<String, Object> reward = new LinkedHashMap<>();
        reward.put("rarity", rarity);
        reward.put("weight", weight);
        if (hand) {
            if (!(sender instanceof Player player)) {
                this.send(sender, "players-only");
                return;
            }
            ItemStack item = player.getInventory().getItemInMainHand();
            if (item == null || item.getType().isAir()) {
                this.send(sender, "case-hand-empty");
                return;
            }
            item = item.clone();
            reward.put("item", item.isSimilar(new ItemStack(item.getType())) ? item.getType().name() + ":" + item.getAmount() : item);
        } else {
            String problem = this.prize(reward, lower(args[4]), java.util.Arrays.copyOfRange(args, 5, args.length));
            if (problem != null) {
                this.send(sender, "case-template-bad-value", "%field%", lower(args[4]), "%value%", args[5], "%hint%", problem);
                return;
            }
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.templatesFile);
        this.copyBuiltIn(yaml, id);
        String path = this.rewardsPath(template, target.group());
        boolean first = target.group() != null && this.mapKey(template, target.group()) == null;
        List<Map<?, ?>> rewards = prizes(yaml, path);
        rewards.add(reward);
        yaml.set(path, rewards);
        if (!this.saveTemplates(yaml, id)) {
            return;
        }
        Reward added = readRewards(List.of(reward), 0).get(0);
        String language = this.plugin.lang().languageOf(sender);
        this.send(sender, "case-prize-added", "%reward%", Text.color(this.rarity(rarity).color() + this.rewardName(added, language)),
                "%case%", Text.color(this.text(template.name, sender)), "%map%", this.targetName(target.group(), sender),
                "%rarity%", rarity, "%weight%", String.valueOf(weight));
        if (first) {
            this.send(sender, "case-maps-started", "%map%", this.targetName(target.group(), sender), "%label%", label, "%name%", id,
                    "%short%", MapPick.shortName(target.group()));
        }
    }

    static final List<String> PRIZES = List.of("money", "item", "rank", "key", "totem", "kit", "xp", "command");

    /** Записать приз; null — всё верно, иначе подсказка. / Fill in the prize; null — fine, otherwise a hint. */
    String prize(Map<String, Object> reward, String type, String[] v) {
        switch (type) {
            case "money" -> {
                BigDecimal amount = Money.parse(v[0]);
                Currency currency = v.length > 1 ? this.plugin.service().currencyManager().get(v[1]) : this.currencyOf("");
                if (amount == null || amount.signum() <= 0 || currency == null) {
                    return "500 " + String.join(" | 500 ", this.plugin.service().currencyManager().ids());
                }
                reward.put("money", amount.stripTrailingZeros().toPlainString());
                reward.put("currency", currency.id());
            }
            case "item" -> {
                ItemStack item = safeItem(v[0]);
                if (item == null) {
                    return "DIAMOND:3, NETHERITE_INGOT";
                }
                reward.put("item", item.getType().name() + ":" + item.getAmount());
            }
            case "rank" -> {
                if (!this.ranks.containsKey(lower(v[0]))) {
                    return String.join(", ", this.ranks.keySet());
                }
                if (v.length > 1 && !v[1].matches("\\d+(s|m|h|d|w|mo|y)")) {
                    return lower(v[0]) + " 7d";
                }
                reward.put("rank", lower(v[0]));
                if (v.length > 1) {
                    reward.put("time", v[1]);
                }
            }
            case "key" -> {
                if (this.template(v[0]) == null) {
                    return String.join(", ", this.templateIds());
                }
                reward.put("key", lower(v[0]));
                reward.put("amount", (int) Math.max(1, v.length > 1 ? number(v[1], 1) : 1));
            }
            case "totem" -> {
                if (!this.totems.containsKey(lower(v[0]))) {
                    return String.join(", ", this.totems.keySet());
                }
                reward.put("totem", lower(v[0]));
                if (v.length > 1 && number(v[1], 0) > 0) {
                    reward.put("days", (int) number(v[1], 0));
                }
            }
            case "kit" -> {
                JoinKits kits = this.plugin.extras().joinKits();
                if (kits.kit(lower(v[0])) == null) {
                    return String.join(", ", kits.ids());
                }
                reward.put("kit", lower(v[0]));
            }
            case "xp" -> {
                if (!v[0].matches("[1-9]\\d{0,3}")) {
                    return "15";
                }
                reward.put("xp", Integer.parseInt(v[0]));
            }
            case "command" -> {
                // после | — название приза в меню / after | — the prize name in the menu
                String[] parts = String.join(" ", v).split("\\|", 2);
                String line = parts[0].trim();
                if (line.isEmpty()) {
                    return "give %player% diamond 1 | &bDiamond";
                }
                reward.put("commands", List.of(line.startsWith("/") ? line.substring(1) : line));
                reward.put("name", parts.length > 1 && !parts[1].isBlank() ? parts[1].trim() : "/" + line.split(" ")[0]);
            }
            default -> {
                return String.join(", ", PRIZES);
            }
        }
        return null;
    }

    /** /ibcase template map <кейс> <here|карта> <copy|empty|reset>. / A map's own prize list: copy the common one, start empty, drop. */
    private void mapCommand(CommandSender sender, String label, Template template, String[] args) {
        String how = args.length > 4 ? lower(args[4]) : "copy";
        if (args.length < 4 || !List.of("copy", "empty", "reset").contains(how)) {
            this.send(sender, "case-maps-help", "%label%", label, "%name%", template.id);
            return;
        }
        Target target = this.mapTarget(sender, args[3].startsWith("@") ? args[3].substring(1) : args[3], args);
        if (!target.ok()) {
            return;
        }
        String group = target.group();
        String key = this.mapKey(template, group);
        String map = this.targetName(group, sender);
        if (how.equals("copy") && key != null && !template.maps.get(key).isEmpty()) {
            this.send(sender, "case-maps-exists", "%map%", map, "%label%", label, "%name%", template.id, "%short%", MapPick.shortName(group));
            return;
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.templatesFile);
        this.copyBuiltIn(yaml, template.id);
        String path = this.rewardsPath(template, group);
        if (how.equals("reset")) {
            yaml.set(path.substring(0, path.length() - ".rewards".length()), null);
        } else {
            yaml.set(path, how.equals("copy") ? copyValue(yaml.getMapList("cases." + template.id + ".rewards")) : new ArrayList<>());
        }
        if (this.saveTemplates(yaml, template.id)) {
            this.send(sender, "case-maps-" + how, "%map%", map, "%label%", label, "%name%", template.id, "%short%", MapPick.shortName(group));
        }
    }

    /** 1.5.2: /ibcase holo <кейс|all> <настройка> <значение> — надпись одного поставленного блока. / The label of one placed block. */
    private void holoCommand(CommandSender sender, String label, String[] args) {
        List<Placed> targets = new ArrayList<>();
        if (args.length > 1 && args[1].equalsIgnoreCase("all")) {
            synchronized (this.placed) {
                targets.addAll(this.placed.values());
            }
        } else {
            Placed one = this.placedCase(args.length > 1 ? args[1] : "");
            if (one == null) {
                this.send(sender, "case-not-found", "%name%", args.length > 1 ? args[1] : "-");
                return;
            }
            targets.add(one);
        }
        String key = args.length > 2 ? lower(args[2]) : "";
        String value = args.length > 3 ? String.join(" ", java.util.Arrays.asList(args).subList(3, args.length)) : "";
        String wrong = key.isEmpty() ? "" : LabelLook.change(new LinkedHashMap<>(), key, value);
        if (wrong != null) {
            if (key.isEmpty()) {
                targets.forEach(one -> this.send(sender, "label-now", "%name%", one.id, "%value%", LabelLook.describe(one.holo)));
            }
            this.send(sender, "label-usage", "%label%", label + " holo", "%keys%", wrong.isEmpty() ? String.join(", ", LabelLook.KEYS) : key + ": " + wrong);
            return;
        }
        for (Placed one : targets) {
            LabelLook.change(one.holo, key, value);
            View view = this.views.get(one.id);
            this.plugin.tasks().location(one.block, () -> {
                if (view != null && view.label != null && view.label.isValid()) {
                    view.label.remove(); // появится заново в новом виде / comes back with the new look
                }
            });
        }
        this.savePlaced();
        this.send(sender, "label-changed", "%name%", targets.size() == 1 ? targets.get(0).id : "all (" + targets.size() + ")", "%value%", (key + " " + value).trim());
    }

    // ------------------------------------------------------------------ /ibcase template

    private static List<String> withDefault(List<String> values) {
        List<String> out = new ArrayList<>(values);
        out.add("default");
        return out;
    }

    static final List<String> TEMPLATE_FIELDS = List.of("name", "icon", "price", "currency", "key", "free-every-hours", "daily-limit",
            "animation", "effect", "effect-color", "above", "hologram");

    /**
     * Свои кейсы командами: create, set, removeitem, delete, info. Всё пишется в cases-templates.yml.
     * Own cases by commands: create, set, removeitem, delete, info. Everything is written to cases-templates.yml.
     */
    private void templateCommand(CommandSender sender, String label, String[] args) {
        String sub = args.length > 1 ? lower(args[1]) : "";
        String id = args.length > 2 ? lower(args[2]) : "";
        if (sub.isEmpty() || id.isEmpty()) {
            this.send(sender, "case-template-help", "%label%", label);
            return;
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.templatesFile);
        String path = "cases." + id;
        if (List.of("map", "removeitem", "info").contains(sub) && this.template(id) == null) {
            this.send(sender, "case-template-unknown", "%name%", id, "%templates%", String.join(", ", this.templateIds()));
            return;
        }
        String group = null; // карта, чьи призы показать или изменить (null — общие) / the map whose prizes are meant (null — common)
        if (sub.equals("removeitem") || sub.equals("info")) {
            Target target = this.target(sender, this.template(id), args);
            if (!target.ok()) {
                return;
            }
            group = target.group();
            args = target.args();
        }
        switch (sub) {
            case "map" -> this.mapCommand(sender, label, this.template(id), args);
            case "create" -> {
                if (!validTemplateId(id)) {
                    this.send(sender, RESERVED.contains(id) ? "case-template-reserved" : "case-template-bad-name", "%name%", id);
                    return;
                }
                if (this.template(id) != null || yaml.contains(path)) {
                    this.send(sender, "case-template-exists", "%name%", id);
                    return;
                }
                if (args.length > 3) {
                    String from = lower(args[3]);
                    ConfigurationSection source = yaml.getConfigurationSection("cases." + from);
                    if (source == null) {
                        source = this.resource("cases-templates.yml").getConfigurationSection("cases." + from);
                    }
                    if (source == null) {
                        this.send(sender, "case-template-unknown", "%name%", from, "%templates%", String.join(", ", this.templateIds()));
                        return;
                    }
                    yaml.createSection(path, deepCopy(source));
                    yaml.set(path + ".name", "&e" + id);
                } else {
                    yaml.set(path + ".name", "&e" + id);
                    yaml.set(path + ".icon", "CHEST");
                    yaml.set(path + ".key", true);
                    yaml.set(path + ".price", 0);
                    yaml.set(path + ".rewards", new ArrayList<>());
                }
                if (this.saveTemplates(yaml, id)) {
                    this.send(sender, args.length > 3 ? "case-template-copied" : "case-template-created", "%name%", id,
                            "%from%", args.length > 3 ? lower(args[3]) : "", "%label%", label);
                }
            }
            case "set" -> {
                if (this.template(id) == null) {
                    this.send(sender, "case-template-unknown", "%name%", id, "%templates%", String.join(", ", this.templateIds()));
                    return;
                }
                String field = args.length > 3 ? lower(args[3]) : "";
                String value = args.length > 4 ? String.join(" ", java.util.Arrays.copyOfRange(args, 4, args.length)).trim() : "";
                if (!TEMPLATE_FIELDS.contains(field) || value.isEmpty()) {
                    this.send(sender, "case-template-fields", "%fields%", String.join(", ", TEMPLATE_FIELDS));
                    return;
                }
                Object stored = templateValue(field, value);
                if (stored == null) {
                    this.send(sender, "case-template-bad-value", "%field%", field, "%value%", value, "%hint%", templateHint(field));
                    return;
                }
                this.copyBuiltIn(yaml, id);
                yaml.set(path + "." + field, stored.equals(DEFAULT) ? null : stored);
                if (this.saveTemplates(yaml, id)) {
                    this.send(sender, "case-template-set", "%name%", id, "%field%", field,
                            "%value%", stored.equals(DEFAULT) ? "cases-settings.yml" : value);
                }
            }
            case "removeitem" -> {
                Template template = this.template(id);
                if (template == null) {
                    this.send(sender, "case-template-unknown", "%name%", id, "%templates%", String.join(", ", this.templateIds()));
                    return;
                }
                this.copyBuiltIn(yaml, id);
                String rewardsPath = this.rewardsPath(template, group);
                List<Map<?, ?>> rewards = prizes(yaml, rewardsPath);
                int number = args.length > 3 ? (int) number(args[3], 0) : 0;
                if (number < 1 || number > rewards.size()) {
                    this.send(sender, "case-template-bad-number", "%max%", String.valueOf(rewards.size()), "%name%", id, "%label%", label);
                    return;
                }
                rewards.remove(number - 1);
                yaml.set(rewardsPath, rewards);
                if (this.saveTemplates(yaml, id)) {
                    this.send(sender, "case-template-item-removed", "%number%", String.valueOf(number),
                            "%name%", id + " · " + this.targetName(group, sender));
                }
            }
            case "delete" -> {
                if (this.template(id) == null && !yaml.contains(path)) {
                    this.send(sender, "case-template-unknown", "%name%", id, "%templates%", String.join(", ", this.templateIds()));
                    return;
                }
                List<String> using = new ArrayList<>();
                synchronized (this.placed) {
                    for (Placed one : this.placed.values()) {
                        if (one.template.equals(id)) {
                            using.add(one.id);
                        }
                    }
                }
                if (!using.isEmpty()) {
                    this.send(sender, "case-template-in-use", "%name%", id, "%cases%", String.join(", ", using), "%label%", label);
                    return;
                }
                yaml.set(path, null);
                try {
                    yaml.save(this.templatesFile);
                } catch (IOException exception) {
                    this.send(sender, "error", "%error%", exception.getMessage());
                    return;
                }
                this.templates.remove(id);
                this.send(sender, "case-template-deleted", "%name%", id);
            }
            case "info" -> {
                Template template = this.template(id);
                if (template == null) {
                    this.send(sender, "case-template-unknown", "%name%", id, "%templates%", String.join(", ", this.templateIds()));
                    return;
                }
                String language = this.plugin.lang().languageOf(sender);
                this.raw(sender, "case-template-info", "%name%", id, "%title%", Text.color(this.text(template.name, sender)),
                        "%icon%", template.icon.name(), "%price%", template.price.toPlainString() + (template.currency.isEmpty() ? "" : " " + template.currency),
                        "%key%", String.valueOf(template.key),
                        "%animation%", template.animation.isEmpty() ? "cases-settings.yml" : template.animation,
                        "%effect%", template.effect.isEmpty() ? "cases-settings.yml" : template.effect);
                String key = this.mapKey(template, group);
                List<Reward> shown = key == null ? template.rewards : template.maps.get(key);
                List<String> own = new ArrayList<>();
                for (String map : template.maps.keySet()) {
                    String resolved = this.plugin.service().groups().resolve(map);
                    own.add(resolved == null ? map : this.plugin.groupDisplayName(resolved, sender));
                }
                this.raw(sender, "case-maps-info", "%map%", this.targetName(key == null ? null : group, sender),
                        "%maps%", own.isEmpty() ? "-" : String.join(", ", own));
                for (Reward reward : shown) {
                    this.raw(sender, "case-template-info-line", "%number%", String.valueOf(number(reward)),
                            "%reward%", Text.color(this.rarity(reward.rarity).color() + this.rewardName(reward, language)),
                            "%rarity%", reward.rarity, "%weight%", String.valueOf(reward.weight));
                }
                if (shown.isEmpty()) {
                    this.raw(sender, "case-template-info-empty", "%name%", id, "%label%", label);
                }
            }
            default -> this.send(sender, "case-template-help", "%label%", label);
        }
    }

    /** «Вернуть как в config.yml» — строка удаляется. / "Back to config.yml" — the line is removed. */
    static final String DEFAULT = "\u0000default";

    /** Значение для cases-templates.yml или null, если оно не подходит. / A value for the file, or null if it does not fit. */
    static Object templateValue(String field, String value) {
        String v = value.trim();
        String low = lower(v);
        boolean reset = low.equals("default") || low.equals("config");
        switch (field) {
            case "name":
                return v;
            case "icon": {
                Material m;
                try {
                    m = Material.matchMaterial(v);
                } catch (Throwable noServer) {
                    m = null;
                }
                if (m == null && v.toUpperCase(Locale.ROOT).matches("[A-Z0-9_]+") && noRegistry()) {
                    return v.toUpperCase(Locale.ROOT); // тесты без сервера / tests without a server
                }
                if (m == null) {
                    return null;
                }
                boolean item;
                try {
                    item = m.isItem();
                } catch (Throwable noServer) {
                    item = !m.name().endsWith("_WALL_SIGN"); // тесты без сервера / tests without a server
                }
                return item ? m.name() : null;
            }
            case "price": {
                BigDecimal price = nonNegative(v);
                return price == null || (price.signum() == 0 && !v.matches("0+([.,]0+)?")) ? null : price.stripTrailingZeros().toPlainString();
            }
            case "currency":
                return v.matches("[A-Za-z0-9_-]+") ? v : null;
            case "key":
            case "hologram":
                if (reset && field.equals("hologram")) {
                    return DEFAULT;
                }
                return low.equals("true") || low.equals("on") || low.equals("yes") ? Boolean.TRUE
                        : low.equals("false") || low.equals("off") || low.equals("no") ? Boolean.FALSE : null;
            case "free-every-hours":
            case "daily-limit":
                return v.matches("\\d{1,5}") ? Integer.parseInt(v) : null;
            case "animation":
                return reset ? DEFAULT : BLOCK_ANIMATIONS.contains(low) ? low : null;
            case "effect":
                return reset ? DEFAULT : EFFECTS.contains(low) ? low : null;
            case "above":
                return reset ? DEFAULT : ABOVE.contains(low) ? low : null;
            case "effect-color":
                return reset ? DEFAULT : v.matches("#?[0-9A-Fa-f]{6}") ? (v.startsWith("#") ? v : "#" + v).toUpperCase(Locale.ROOT) : null;
            default:
                return null;
        }
    }

    private static boolean noRegistry() {
        try {
            Material.matchMaterial("STONE");
            return false;
        } catch (Throwable noServer) {
            return true;
        }
    }

    /** Подсказка с допустимыми значениями. / A hint with the allowed values. */
    static String templateHint(String field) {
        return switch (field) {
            case "icon" -> "DIAMOND, CHEST, PURPLE_SHULKER_BOX...";
            case "price", "free-every-hours", "daily-limit" -> "0, 50, 500...";
            case "currency" -> "dollars, rubies...";
            case "key" -> "true / false";
            case "hologram" -> "true / false / default";
            case "animation" -> String.join(", ", BLOCK_ANIMATIONS) + ", default";
            case "effect" -> String.join(", ", EFFECTS) + ", default";
            case "above" -> String.join(", ", ABOVE) + ", default";
            case "effect-color" -> "#FF55FF, default";
            default -> "";
        };
    }

    /** Встроенный шаблон, которого ещё нет в файле, копируется туда. / A built-in template missing from the file is copied there. */
    private void copyBuiltIn(YamlConfiguration yaml, String id) {
        String path = "cases." + id;
        if (!yaml.isConfigurationSection(path)) {
            ConfigurationSection builtIn = this.resource("cases-templates.yml").getConfigurationSection(path);
            if (builtIn != null) {
                yaml.createSection(path, deepCopy(builtIn));
            }
        }
    }

    /** Сохранить файл и перечитать один шаблон. / Save the file and re-read one template. */
    private boolean saveTemplates(YamlConfiguration yaml, String id) {
        try {
            yaml.save(this.templatesFile);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not save cases-templates.yml: " + exception.getMessage());
            return false;
        }
        ConfigurationSection section = yaml.getConfigurationSection("cases." + id);
        if (section != null) {
            this.templates.put(id, readTemplate(id, section));
        }
        // надписи и частицы поставленных кейсов обновятся сами / labels and particles of placed cases refresh by themselves
        synchronized (this.placed) {
            for (Placed one : this.placed.values()) {
                if (one.template.equals(id)) {
                    View view = this.views.get(one.id);
                    if (view != null) {
                        view.applied = null;
                    }
                }
            }
        }
        return true;
    }

    // ------------------------------------------------------------------ tests

    /** Для тестов: загрузить шаблоны из файла без сервера. / For tests: load templates from a file without a server. */
    static Map<String, Integer> testRewardCounts(YamlConfiguration yaml) {
        Map<String, Integer> counts = new HashMap<>();
        ConfigurationSection cases = yaml.getConfigurationSection("cases");
        if (cases != null) {
            for (String id : cases.getKeys(false)) {
                counts.put(id, cases.getMapList(id + ".rewards").size());
            }
        }
        return counts;
    }
}

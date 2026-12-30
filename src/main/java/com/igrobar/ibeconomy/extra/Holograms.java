package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.config.WorldGroups;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

/**
 * Встроенные голограммы (TextDisplay, без других плагинов) из шаблонов holograms-templates.yml:
 * топы, шахты, цели, лотерея, призы, зал славы, головы, казна, экономика, курсы, недвижимость, ивенты, инфо-доски,
 * личные (у каждого свои цифры), кнопки. Анимации текста, значок над текстом, масштаб, фон, клик.
 * Built-in holograms (TextDisplay, no other plugin) from holograms-templates.yml templates: tops, mines, goals, lottery,
 * prizes, hall of fame, bounties, treasury, economy, rates, real estate, events, info boards, personal ones (each player
 * sees own numbers) and buttons. Text animations, an icon above the text, scale, background, click.
 */
public final class Holograms extends Feature implements Listener {
    /** Виды топа (веб-страница топа). / Top kinds (public top page). */
    public static final List<String> KINDS = List.of("top", "week", "day");
    private static final List<String> DEFAULT_EARN = List.of("DEPOSIT", "REWARD", "SELL", "SIGN_SELL", "DAILY", "LOTTERY_WIN", "COINFLIP_WIN",
            "BOUNTY_WIN", "INTEREST", "DEATH_GAIN", "EARN", "REFERRAL", "TRADER_SELL");
    private static final Pattern TOKEN = Pattern.compile("\\{(t|rows|bounties|prizes|stats|market|orders|contracts|achievements|live|awards|clans|clanwars|event):([^}]*)}");
    private static final Pattern OWN = Pattern.compile("%ibeco_([A-Za-z0-9_.-]+)%");
    private static final Pattern BAR = Pattern.compile("\\{bar:([^}]*)}");
    private static final List<String> NEEDS = List.of("none", "mine", "goal", "map", "time", "action", "text");

    /** Шаблон. / A template. */
    record Tpl(String id, String needs, boolean personal, String click, String icon, String motion, double scale, String background,
            int width, int refreshSeconds, int pageSeconds, List<List<String>> pages, HoloBox box, double iconOffset,
            String backgroundMode, double lineSpacing, String facing) {
        Tpl(String id, String needs, boolean personal, String click, String icon, String motion, double scale, String background,
            int width, int refreshSeconds, int pageSeconds, List<List<String>> pages, HoloBox box, double iconOffset) {
            this(id, needs, personal, click, icon, motion, scale, background, width, refreshSeconds, pageSeconds, pages, box, iconOffset, "block", 0.1, "player");
        }
    }

    /** 1.4.1: фон: block — один под всем текстом, lines — у каждой строки свой, none — без фона. / Background modes. */
    static final List<String> BACKGROUND_MODES = List.of("block", "lines", "none");
    /** Высота одной строки текста в блоках при масштабе 1. / One text line's height in blocks at scale 1. */
    static final float LINE = 0.25f;

    /** Голограмма из holograms.yml. / A hologram from holograms.yml. */
    static final class Holo {
        String name;
        Location location;
        String template;
        String arg = "";
        String currency = "";
        String map = "";
        int size;
        Boolean animation;
        Double scale;
        String background;
        String icon;
        String motion;
        String click;
        Integer width;
        Integer boxWidth;
        Integer boxRows;
        Integer padding;
        Double paddingTop;
        Double paddingBottom;
        String backgroundMode;
        Double lineSpacing;
        /** 1.4.2: player — поворачивается к игроку, vertical — только по горизонтали, fixed — стоит как поставили (yaw). */
        String facing;
        /** 1.5.6: стиль заголовка: название из TITLE_STYLES или своя анимация; null — как в шаблоне. / A title style: a name or an own animation. */
        String titleStyle;
        /** 1.5.6: строка «нажмите, чтобы открыть»: false — скрыта, null — как в шаблоне. / The "click to open" line: false — hidden, null — as in the template. */
        Boolean hint;
        /** 1.5.6: неподвижная голограмма читается с двух сторон; null — нет. / A still hologram is readable from both sides; null — no. */
        Boolean twoSided;
        /** У обратной стороны — настройки лицевой, с которых она сделана. / The back side keeps the front's settings it was made from. */
        String mirror;
        Float yaw;
        Double iconOffset;
        /** 1.4.5: true — каждый игрок видит своё (свои плейсхолдеры, язык, голову); null — как в шаблоне. */
        Boolean personal;
        String title = "";
        List<String> text = new ArrayList<>();
        long time;
        /** 1.4.1: надпись торговца — не сохраняется и не видна в /ibholo. / A trader label — not saved, not in /ibholo. */
        boolean managed;
        Map<String, String> vars = Map.of();
        /** 1.5.2: свой вид надписи этого торговца. / This trader's own label look. */
        Map<String, String> look = Map.of();
        String source = "";

        String id() {
            return this.name.toLowerCase(Locale.ROOT);
        }
    }

    /** Сущности и тексты одной голограммы. / Entities and texts of one hologram. */
    static final class View {
        TextDisplay text;
        ItemDisplay icon;
        Interaction hitbox;
        final Map<UUID, TextDisplay> personal = new ConcurrentHashMap<>();
        /** 1.4.5: голова игрока над личной голограммой — своя у каждого. / The viewer's own head above a personal hologram. */
        final Map<UUID, ItemDisplay> heads = new ConcurrentHashMap<>();
        volatile String resolved;
        final Map<UUID, String> resolvedFor = new ConcurrentHashMap<>();
        volatile long lastRefresh;
        volatile int page = -1;
        volatile boolean watched;
        volatile boolean dirty = true;
        String applied;
        final Map<UUID, String> appliedFor = new HashMap<>();
        int motionStep;
        int lines = 1;
        int chars = 10;
        /** 1.4.1: строки со своим фоном и общий фон с дробным отступом. / Lines with own backgrounds and the one background with fractional padding. */
        final List<TextDisplay> rows = new ArrayList<>();
        final List<String> rowsApplied = new ArrayList<>();
        TextDisplay panel;
        String panelApplied;
        /** 1.4.2: у личных голограмм фон свой у каждого игрока. / Personal holograms have an own background for every player. */
        final Map<UUID, TextDisplay> panelFor = new ConcurrentHashMap<>();
        final Map<UUID, String> panelAppliedFor = new HashMap<>();
    }

    private final NamespacedKey key;
    private final NamespacedKey clickKey;
    private final Map<String, Holo> holos = new LinkedHashMap<>();
    /** 1.5.6: голограммы миров, которые сейчас не загружены: в файле остаются. / Holograms of worlds not loaded now: they stay in the file. */
    private final Map<String, ConfigurationSection> asleep = new LinkedHashMap<>();
    private final Map<String, View> views = new ConcurrentHashMap<>();
    private final Map<String, Tpl> templates = new LinkedHashMap<>();
    private List<String> rowFormat = List.of("&e#%place% &f%player% &7— &a%amount%");
    private final Map<UUID, Long> lastClick = new ConcurrentHashMap<>();
    private volatile long frame;
    private Tasks.Handle secondTask;
    private Tasks.Handle frameTask;
    private File file;

    public Holograms(IBEconomy plugin) {
        super(plugin);
        this.key = new NamespacedKey(plugin, "hologram");
        this.clickKey = new NamespacedKey(plugin, "hologram_click");
    }

    @Override
    protected String path() {
        return "holograms";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    // ------------------------------------------------------------------ loading

    @Override
    protected void reloaded() {
        this.loadTemplates();
        this.file = this.plugin.file("holograms.yml");
        this.removeAll();
        synchronized (this.holos) {
            this.holos.clear();
            this.asleep.clear();
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file);
            for (String name : yaml.getKeys(false)) {
                ConfigurationSection section = yaml.getConfigurationSection(name);
                if (section == null) {
                    continue;
                }
                World world = Bukkit.getWorld(section.getString("world", ""));
                if (world == null) {
                    this.asleep.put(name, section);
                    continue; // мир ещё не загружен / the world is not loaded yet
                }
                Holo holo = this.read(name, section, world);
                this.holos.put(holo.id(), holo);
            }
        }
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
            long ticks = Math.max(1, this.config.getInt("animation-ticks", 2));
            this.frameTask = this.plugin.tasks().globalTimer(this::frame, 45L, ticks);
        }
    }

    private Holo read(String name, ConfigurationSection section, World world) {
        Holo holo = new Holo();
        holo.name = name;
        holo.location = new Location(world, section.getDouble("x"), section.getDouble("y"), section.getDouble("z"));
        holo.template = section.getString("template", section.getString("type", "top")).toLowerCase(Locale.ROOT);
        holo.arg = section.getString("arg", "");
        holo.currency = section.getString("currency", "");
        holo.map = section.getString("map", "");
        holo.size = section.getInt("size", this.config.getInt("size", 10));
        holo.animation = section.contains("animation") ? section.getBoolean("animation") : null;
        holo.scale = section.contains("scale") ? section.getDouble("scale") : null;
        holo.background = section.getString("background", null);
        holo.icon = section.getString("icon", null);
        holo.motion = section.getString("icon-motion", null);
        holo.click = section.getString("click", null);
        holo.width = section.contains("width") ? section.getInt("width") : null;
        holo.boxWidth = section.contains("box-width") ? section.getInt("box-width") : null;
        holo.boxRows = section.contains("box-rows") ? section.getInt("box-rows") : null;
        holo.padding = section.contains("padding") ? section.getInt("padding") : null;
        holo.paddingTop = section.contains("padding-top") ? section.getDouble("padding-top") : null;
        holo.paddingBottom = section.contains("padding-bottom") ? section.getDouble("padding-bottom") : null;
        holo.backgroundMode = section.getString("background-mode", null);
        holo.lineSpacing = section.contains("line-spacing") ? section.getDouble("line-spacing") : null;
        holo.facing = section.getString("facing", null);
        holo.titleStyle = section.getString("title-style", null);
        holo.hint = section.contains("hint") ? section.getBoolean("hint") : null;
        holo.twoSided = section.contains("two-sided") ? section.getBoolean("two-sided") : null;
        holo.yaw = section.contains("yaw") ? (float) section.getDouble("yaw") : null;
        holo.iconOffset = section.contains("icon-offset") ? section.getDouble("icon-offset") : null;
        holo.personal = section.contains("personal") ? section.getBoolean("personal") : null;
        holo.title = section.getString("title", "");
        holo.text = new ArrayList<>(section.getStringList("text"));
        holo.time = section.getLong("time", 0L);
        return holo;
    }

    /**
     * 1.3.0: в старый holograms-templates.yml дописать в каждый шаблон box-width, box-rows, padding, padding-top,
     * padding-bottom, icon-offset (все 0) — один раз, правки админа не трогаются.
     * 1.3.0: add box-width, box-rows, padding, padding-top, padding-bottom, icon-offset (all 0) to every template of an old
     * holograms-templates.yml — once, the admin's edits stay as they are.
     */
    private void addBoxKeys(File file) {
        try {
            List<String> lines = new ArrayList<>(java.nio.file.Files.readAllLines(file.toPath(), StandardCharsets.UTF_8));
            List<String> out = new ArrayList<>();
            boolean changed = false;
            boolean inTemplates = false;
            int start = -1;
            for (int i = 0; i <= lines.size(); i++) {
                String line = i < lines.size() ? lines.get(i) : null;
                boolean templateStart = line != null && inTemplates && line.matches("  [^ #][^:]*:\\s*");
                boolean end = line == null || (line.matches("[^ #].*") && !line.startsWith("templates:"));
                if ((templateStart || end) && start >= 0) {
                    changed |= this.addBoxKeys(out, start);
                    start = -1;
                }
                if (line == null) {
                    break;
                }
                if (line.startsWith("templates:")) {
                    inTemplates = true;
                } else if (end) {
                    inTemplates = false;
                }
                out.add(line);
                if (templateStart) {
                    start = out.size() - 1;
                }
            }
            if (changed) {
                java.nio.file.Files.write(file.toPath(), out, StandardCharsets.UTF_8);
            }
        } catch (IOException exception) {
            this.plugin.getLogger().warning("holograms-templates.yml: " + exception.getMessage());
        }
    }

    /**
     * 1.4.2: каждому шаблону без facing дописывается "facing: player" (как было: следит за игроком), чтобы админ видел,
     * где менять. / Every template without facing gets "facing: player" (as before: follows the player), so admins see it.
     */
    static boolean addFacingKeys(File file) throws IOException {
        List<String> lines = java.nio.file.Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
        List<String> out = new ArrayList<>();
        boolean inTemplates = false;
        boolean changed = false;
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            out.add(line);
            if (line.startsWith("templates:")) {
                inTemplates = true;
                continue;
            }
            if (!line.isEmpty() && !line.startsWith(" ") && !line.startsWith("#")) {
                inTemplates = false;
            }
            if (!inTemplates || !line.matches("  [^ #][^:]*:\\s*")) {
                continue;
            }
            boolean has = false;
            for (int j = i + 1; j < lines.size(); j++) {
                String next = lines.get(j);
                if (next.matches("  [^ #].*") || next.matches("[^ #].*")) {
                    break;
                }
                if (next.startsWith("    facing:")) {
                    has = true;
                    break;
                }
            }
            if (!has) {
                out.add("    facing: player");
                changed = true;
            }
        }
        if (changed) {
            java.nio.file.Files.write(file.toPath(), out, StandardCharsets.UTF_8);
        }
        return changed;
    }

    /** Дописать ключи рамки в шаблон, что начинается со строки start. / Add the box keys to the template starting at start. */
    private boolean addBoxKeys(List<String> out, int start) {
        int at = start + 1; // нет width — сразу после строки шаблона / no width — right after the template line
        for (int i = start + 1; i < out.size(); i++) {
            String line = out.get(i);
            if (line.startsWith("    box-width:")) {
                return false;
            }
            if (line.startsWith("    width:")) {
                at = i + 1;
            }
        }
        out.addAll(at, List.of("    box-width: 0", "    box-rows: 0", "    padding: 0", "    padding-top: 0", "    padding-bottom: 0",
                "    icon-offset: 0.0"));
        return true;
    }

    /**
     * Дописать в holograms-templates.yml админа шаблоны из плагина, которых там нет (например, казино 1.3.3), вместе с их
     * заголовком-комментарием. Шаблоны и правки админа не трогаются. Удалённый админом шаблон и так берётся из плагина,
     * поэтому возвращается в файл с текстом по умолчанию.
     * Add to the admin's holograms-templates.yml the plugin's templates it lacks (e.g. the 1.3.3 casino ones) with their
     * header comment. The admin's templates and edits stay as they are. A template the admin deleted is taken from the
     * plugin anyway, so it comes back into the file with the default text.
     */
    private boolean addMissingTemplates(File file, List<String> builtIn) {
        try {
            return appendMissingEntries(file, builtIn, "templates");
        } catch (IOException exception) {
            this.plugin.getLogger().warning("holograms-templates.yml: " + exception.getMessage());
            return false;
        }
    }

    /**
     * Дописать в файл админа записи раздела section (templates:, presets:), которых там нет, с их комментарием-заголовком.
     * Свои записи и правки админа не трогаются. Используется для шаблонов голограмм и заготовок торговцев.
     * Add to the admin's file the entries of section (templates:, presets:) it lacks, with their header comment.
     * The admin's entries and edits stay. Used for hologram templates and trader presets.
     */
    static boolean appendMissingEntries(File file, List<String> builtIn, String section) throws IOException {
        List<String> own = new ArrayList<>(java.nio.file.Files.readAllLines(file.toPath(), StandardCharsets.UTF_8));
        java.util.Set<String> ownIds = new java.util.HashSet<>();
        int templatesAt = -1;
        int lastTemplateLine = -1;
        boolean inTemplates = false;
        for (int i = 0; i < own.size(); i++) {
            String line = own.get(i);
            if (line.startsWith(section + ":")) {
                inTemplates = true;
                templatesAt = i;
                lastTemplateLine = i;
                continue;
            }
            if (line.matches("[^ #].*")) {
                inTemplates = false;
            }
            if (inTemplates) {
                if (line.matches("  [^ #][^:]*:\\s*(#.*)?")) {
                    ownIds.add(line.trim().substring(0, line.trim().indexOf(':')).toLowerCase(Locale.ROOT));
                }
                if (!line.isBlank()) {
                    lastTemplateLine = i;
                }
            }
        }
        // шаблоны плагина: id → строки (с комментарием-заголовком перед ним) / plugin templates: id → lines (with the header comment)
        java.util.Map<String, List<String>> missing = new java.util.LinkedHashMap<>();
        List<String> header = new ArrayList<>();
        String current = null;
        inTemplates = false;
        for (String line : builtIn) {
            if (line.startsWith(section + ":")) {
                inTemplates = true;
                continue;
            }
            if (!inTemplates) {
                continue;
            }
            if (line.matches("[^ #].*")) {
                break;
            }
            if (line.matches("  [^ #][^:]*:\\s*(#.*)?")) {
                String id = line.trim().substring(0, line.trim().indexOf(':')).toLowerCase(Locale.ROOT);
                current = ownIds.contains(id) ? null : id;
                if (current != null) {
                    List<String> block = new ArrayList<>(header);
                    block.add(line);
                    missing.put(current, block);
                }
                header.clear();
            } else if (line.startsWith("  #")) {
                // все строки пояснения, на обоих языках / every line of the comment, in both languages
                header.add(line);
                current = null;
            } else if (line.isBlank()) {
                header.clear();
            } else if (current != null && !line.isBlank()) {
                missing.get(current).add(line);
            }
        }
        if (missing.isEmpty()) {
            return false;
        }
        List<String> add = new ArrayList<>();
        missing.values().forEach(add::addAll);
        if (templatesAt < 0) {
            if (!own.isEmpty() && !own.get(own.size() - 1).isBlank()) {
                own.add("");
            }
            own.add(section + ":");
            own.addAll(add);
        } else {
            own.addAll(lastTemplateLine + 1, add);
        }
        java.nio.file.Files.write(file.toPath(), own, StandardCharsets.UTF_8);
        return true;
    }

    /** Описание шаблона; у созданных для магазинов — «магазин X из shop.yml». / A template description. */
    private String templateDescription(String language, String id) {
        String text = this.plugin.lang().raw(language, "ht-desc-" + id);
        if (text.equals("ht-desc-" + id) && id.startsWith("shop-")) {
            return this.plugin.lang().raw(language, "ht-desc-shop-named", "%shop%", id.substring(5));
        }
        return text;
    }

    private static final java.util.regex.Pattern SHOP_TOKEN = java.util.regex.Pattern.compile("\\{shop-(title|map)(:[A-Za-z0-9_-]+)?}");

    /**
     * Для каждого нового магазина с именем из shop.yml дописывает шаблон голограммы shop-&lt;имя&gt; (клик — этот магазин).
     * Шаблон делается один раз: удалённый не возвращается (список — shop-templates-made). Возвращает имена новых.
     * For each new named shop in shop.yml adds a shop-&lt;name&gt; hologram template (click — that shop). Made once:
     * a deleted one doesn't come back (the list — shop-templates-made). Returns the new names.
     */
    public static List<String> addShopTemplates(File file, File shopFile, java.util.Set<String> builtInIds,
                                                java.util.function.Function<String, String> resolve) throws IOException {
        List<String> made = new ArrayList<>();
        if (!file.isFile() || !shopFile.isFile()) {
            return made;
        }
        {
            List<String> names = DonationShop.namedIn(YamlConfiguration.loadConfiguration(shopFile), resolve);
            YamlConfiguration current = YamlConfiguration.loadConfiguration(file);
            List<String> done = new ArrayList<>(current.getStringList("shop-templates-made"));
            ConfigurationSection templates = current.getConfigurationSection("templates");
            List<String> add = new ArrayList<>();
            for (String name : names) {
                String id = "shop-" + name.toLowerCase(Locale.ROOT);
                if (builtInIds.contains(id) || (templates != null && templates.contains(id)) || done.contains(name.toLowerCase(Locale.ROOT))) {
                    continue;
                }
                add.add("  # магазин " + name + " из shop.yml — шаблон создан сам, меняйте как хотите / shop " + name
                        + " from shop.yml — made by itself, change it as you like");
                add.add("  " + id + ":");
                add.add("    needs: none");
                add.add("    icon: EMERALD");
                add.add("    icon-motion: spin");
                add.add("    background: \"#A0145028\"");
                add.add("    width: 240");
                add.add("    box-width: 0");
                add.add("    box-rows: 0");
                add.add("    padding: 0");
                add.add("    padding-top: 0");
                add.add("    padding-bottom: 0");
                add.add("    icon-offset: -0.6");
                add.add("    refresh-seconds: 60");
                add.add("    click: shop:" + name);
                add.add("    lines:");
                add.add("      - \"{anim:shimmer,#50C878,#FFFFFF,bold:✦ {shop-title:" + name + "} ✦}\"");
                add.add("      - \"&7{shop-map:" + name + "}\"");
                add.add("      - \"{line}\"");
                add.add("      - \"&7{t:ht-shop-line}\"");
                add.add("      - \"{line}\"");
                add.add("      - \"{anim:blink,&a:{t:ht-shop-hint}}\"");
                done.add(name.toLowerCase(Locale.ROOT));
                made.add(id);
            }
            if (made.isEmpty()) {
                return made;
            }
            List<String> own = new ArrayList<>(java.nio.file.Files.readAllLines(file.toPath(), StandardCharsets.UTF_8));
            int last = -1;
            boolean in = false;
            for (int i = 0; i < own.size(); i++) {
                String line = own.get(i);
                if (line.startsWith("templates:")) {
                    in = true;
                    last = i;
                    continue;
                }
                if (line.matches("[^ #].*")) {
                    in = false;
                }
                if (in && !line.isBlank()) {
                    last = i;
                }
            }
            if (last < 0) {
                own.add("templates:");
                own.addAll(add);
            } else {
                own.addAll(last + 1, add);
            }
            String list = "shop-templates-made: [" + String.join(", ", done) + "]";
            boolean replaced = false;
            for (int i = 0; i < own.size(); i++) {
                if (own.get(i).startsWith("shop-templates-made:")) {
                    own.set(i, list);
                    replaced = true;
                }
            }
            if (!replaced) {
                own.add("");
                own.add("# Магазины из shop.yml, для которых шаблон уже создан (удалите имя — шаблон сделается снова).");
                own.add("# Shops from shop.yml that already got a template (remove a name — the template is made again).");
                own.add(list);
            }
            java.nio.file.Files.write(file.toPath(), own, StandardCharsets.UTF_8);
        }
        return made;
    }

    private static final java.util.regex.Pattern BATTLE = java.util.regex.Pattern.compile("(?m)^  shop-battle:\\n(?:    .*(?:\\n|\\z))+");

    /**
     * 1.6.0: в пробной сборке голограмма «Предметы для боя» была как у обычного магазина: «Ключи от кейсов и наборы». Меняется, только если её текст не правили.
     * In a test build the "Battle items" hologram had the text of a usual shop: "Case keys and sets". Replaced only when its text was left as it was.
     */
    static void battleTemplate(File own, String shipped) throws IOException {
        String text = java.nio.file.Files.readString(own.toPath(), StandardCharsets.UTF_8).replace("\r\n", "\n");
        java.util.regex.Matcher mine = BATTLE.matcher(text);
        java.util.regex.Matcher fresh = BATTLE.matcher(shipped);
        if (mine.find() && mine.group().contains("{shop-title:battle}") && mine.group().contains("{t:ht-shop-line}") && fresh.find()) {
            com.igrobar.ibeconomy.config.ConfigUpgrade.write(own.toPath(), text.substring(0, mine.start()) + fresh.group() + text.substring(mine.end()));
        }
    }

    private void loadTemplates() {
        YamlConfiguration builtIn = new YamlConfiguration();
        try (var stream = this.plugin.getResource("holograms-templates.yml")) {
            if (stream != null) {
                builtIn = YamlConfiguration.loadConfiguration(new InputStreamReader(stream, StandardCharsets.UTF_8));
            }
        } catch (IOException ignored) {
            // нет в jar — только свои / not in the jar — own templates only
        }
        File own = this.plugin.file("holograms-templates.yml");
        if (!own.isFile() && this.plugin.getResource("holograms-templates.yml") != null) {
            this.plugin.saveFile("holograms-templates.yml");
        }
        if (own.isFile()) {
            this.addBoxKeys(own);
            try {
                if (addFacingKeys(own)) {
                    this.plugin.getLogger().info("holograms-templates.yml: every template got 'facing: player' (change it to north, fixed degrees...).");
                }
            } catch (IOException exception) {
                this.plugin.getLogger().warning("holograms-templates.yml: " + exception.getMessage());
            }
            try (var stream = this.plugin.getResource("holograms-templates.yml")) {
                if (stream != null) {
                    List<String> shipped = new java.io.BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).lines().toList();
                    if (refreshHeader(own, shipped)) {
                        this.plugin.getLogger().info("holograms-templates.yml: the description at the top was updated (every setting and ready-to-copy examples).");
                    }
                    battleTemplate(own, String.join("\n", shipped) + "\n");
                    this.addMissingTemplates(own, shipped);
                }
            } catch (IOException ignored) {
                // нет в jar — дописывать нечего / not in the jar — nothing to add
            }
            ConfigurationSection shipped = builtIn.getConfigurationSection("templates");
            try {
                List<String> made = addShopTemplates(own, this.plugin.file("shop.yml"),
                        shipped == null ? java.util.Set.of() : shipped.getKeys(false), key -> this.plugin.service().groups().resolve(key));
                if (!made.isEmpty()) {
                    this.plugin.getLogger().info("New hologram templates for shops in shop.yml: " + String.join(", ", made)
                            + " (/ibholo create " + made.get(0) + ")");
                }
            } catch (IOException exception) {
                this.plugin.getLogger().warning("holograms-templates.yml: " + exception.getMessage());
            }
        }
        fixClanClicks(own, this.plugin);
        YamlConfiguration custom = own.isFile() ? YamlConfiguration.loadConfiguration(own) : new YamlConfiguration();
        synchronized (this.templates) {
            this.templates.clear();
            for (YamlConfiguration source : List.of(builtIn, custom)) {
                ConfigurationSection section = source.getConfigurationSection("templates");
                if (section == null) {
                    continue;
                }
                for (String id : section.getKeys(false)) {
                    ConfigurationSection tpl = section.getConfigurationSection(id);
                    if (tpl != null) {
                        this.templates.put(id.toLowerCase(Locale.ROOT), this.template(id.toLowerCase(Locale.ROOT), tpl));
                    }
                }
            }
        }
        List<String> rows = custom.isList("row-format") ? custom.getStringList("row-format") : builtIn.getStringList("row-format");
        if (!rows.isEmpty()) {
            this.rowFormat = rows;
        }
    }

    private Tpl template(String id, ConfigurationSection section) {
        List<List<String>> pages = new ArrayList<>();
        if (section.isList("pages")) {
            for (Object page : section.getList("pages", List.of())) {
                if (page instanceof List<?> lines) {
                    List<String> strings = new ArrayList<>();
                    lines.forEach(line -> strings.add(String.valueOf(line)));
                    pages.add(strings);
                }
            }
        }
        if (pages.isEmpty()) {
            pages.add(section.getStringList("lines"));
        }
        return new Tpl(id, section.getString("needs", "none").toLowerCase(Locale.ROOT), section.getBoolean("personal", false),
                section.getString("click", ""), section.getString("icon", "none"), section.getString("icon-motion", "none"),
                section.getDouble("scale", 1.0), section.getString("background", "default"), section.getInt("width", 260),
                Math.max(1, section.getInt("refresh-seconds", 5)), Math.max(2, section.getInt("page-seconds", 8)), pages,
                new HoloBox(Math.max(0, section.getInt("box-width", 0)), Math.max(0, section.getInt("box-rows", 0)),
                        Math.max(0, section.getInt("padding", 0)), Math.max(0, section.getDouble("padding-top", 0)),
                        Math.max(0, section.getDouble("padding-bottom", 0))),
                section.getDouble("icon-offset", 0.0), backgroundMode(section.getString("background-mode", "block")),
                Math.max(0, Math.min(2, section.getDouble("line-spacing", 0.1))), section.getString("facing", "player").toLowerCase(Locale.ROOT));
    }

    /** Рамка: своя у голограммы или из шаблона. / The box: the hologram's own or the template's. */
    static HoloBox box(Holo holo, Tpl tpl) {
        HoloBox base = tpl.box();
        return new HoloBox(holo.boxWidth != null ? holo.boxWidth : base.width(), holo.boxRows != null ? holo.boxRows : base.rows(),
                holo.padding != null ? holo.padding : base.padding(), holo.paddingTop != null ? holo.paddingTop : base.top(),
                holo.paddingBottom != null ? holo.paddingBottom : base.bottom());
    }

    /** Сторона света или градусы → поворот; null — не сторона света. / A compass side or degrees → yaw; null — not one. */
    static Float compassYaw(String value) {
        if (value == null) {
            return null;
        }
        return switch (value.toLowerCase(Locale.ROOT)) {
            case "north" -> 180f;
            case "south" -> 0f;
            case "east" -> -90f;
            case "west" -> 90f;
            case "player", "vertical", "fixed", "" -> null;
            default -> {
                try {
                    float degrees = Float.parseFloat(value.replace(',', '.'));
                    yield ((degrees % 360f) + 540f) % 360f - 180f;
                } catch (NumberFormatException exception) {
                    yield null;
                }
            }
        };
    }

    /**
     * 1.4.2: шапка holograms-templates.yml (описание настроек и примеры) заменяется новой, если она от старой версии.
     * Шаблоны и всё ниже шапки не трогаются. / The holograms-templates.yml header (settings and examples) is replaced
     * with the new one when it is from an older version. Templates and everything below the header are not touched.
     */
    static boolean refreshHeader(File file, List<String> builtIn) throws IOException {
        List<String> own = new ArrayList<>(List.of(java.nio.file.Files.readString(file.toPath(), StandardCharsets.UTF_8).split("\\R", -1)));
        int ownFirst = firstKey(own);
        int builtInFirst = firstKey(builtIn);
        if (ownFirst < 0 || builtInFirst < 0) {
            return false;
        }
        List<String> fresh = builtIn.subList(0, builtInFirst);
        List<String> old = own.subList(0, ownFirst);
        String marker = fresh.size() > 1 ? fresh.get(1).trim() : "";
        if (old.equals(fresh) || marker.isEmpty() || old.stream().anyMatch(line -> line.trim().equals(marker))) {
            return false; // уже новая шапка / already the new header
        }
        List<String> out = new ArrayList<>(fresh);
        out.addAll(own.subList(ownFirst, own.size()));
        java.nio.file.Files.writeString(file.toPath(), String.join(System.lineSeparator(), out), StandardCharsets.UTF_8);
        return true;
    }

    private static int firstKey(List<String> lines) {
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (!line.isEmpty() && !line.startsWith("#") && !line.startsWith(" ")) {
                return i;
            }
        }
        return -1;
    }

    /** Шаблон надписи торговца ({trader-...}) — вручную не ставится. / A trader label template — not placed by hand. */
    static boolean traderOnly(Tpl tpl) {
        for (List<String> page : tpl.pages()) {
            for (String line : page) {
                if (line.contains("{trader-") || line.contains("{realty-")) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Число с дробью (0.5 или 0,5). / A decimal number (0.5 or 0,5). */
    static double decimal(String value, double fallback) {
        try {
            return Double.parseDouble(value.trim().replace(',', '.'));
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    static String backgroundMode(String value) {
        String mode = value == null ? "block" : value.toLowerCase(Locale.ROOT);
        return BACKGROUND_MODES.contains(mode) ? mode : "block";
    }

    /** Режим фона голограммы (личные — только block или none). / The background mode (personal ones — block or none). */
    static String mode(Holo holo, Tpl tpl) {
        String mode = holo.backgroundMode != null ? backgroundMode(holo.backgroundMode) : tpl.backgroundMode();
        return tpl.personal() && mode.equals("lines") ? "block" : mode;
    }

    static double spacing(Holo holo, Tpl tpl) {
        return holo.lineSpacing != null ? holo.lineSpacing : tpl.lineSpacing();
    }

    static int wrapWidth(Holo holo, Tpl tpl) {
        return holo.width != null ? holo.width : tpl.width();
    }

    Tpl tpl(Holo holo) {
        Tpl tpl;
        synchronized (this.templates) {
            tpl = this.templates.get(holo.template);
            if (tpl == null) {
                tpl = this.templates.getOrDefault("top", new Tpl("top", "none", false, "", "none", "none", 1.0, "default",
                        260, 60, 8, List.of(List.of("{rows:top}")), HoloBox.NONE, 0.0));
            }
        }
        if (holo.personal != null && holo.personal != tpl.personal()) {
            // 1.4.5: /ibholo set <имя> personal on|off — своя настройка голограммы / the hologram's own setting
            tpl = new Tpl(tpl.id(), tpl.needs(), holo.personal, tpl.click(), tpl.icon(), tpl.motion(), tpl.scale(), tpl.background(),
                    tpl.width(), tpl.refreshSeconds(), tpl.pageSeconds(), tpl.pages(), tpl.box(), tpl.iconOffset(), tpl.backgroundMode(),
                    tpl.lineSpacing(), tpl.facing());
        }
        return tpl;
    }

    public List<String> templateIds() {
        synchronized (this.templates) {
            return new ArrayList<>(this.templates.keySet());
        }
    }

    private static void write(ConfigurationSection section, Holo holo) {
        section.set("world", holo.location.getWorld().getName());
        section.set("x", holo.location.getX());
        section.set("y", holo.location.getY());
        section.set("z", holo.location.getZ());
        section.set("template", holo.template);
        section.set("arg", holo.arg.isEmpty() ? null : holo.arg);
        section.set("currency", holo.currency);
        section.set("map", holo.map);
        section.set("size", holo.size);
        section.set("animation", holo.animation);
        section.set("scale", holo.scale);
        section.set("background", holo.background);
        section.set("icon", holo.icon);
        section.set("icon-motion", holo.motion);
        section.set("click", holo.click);
        section.set("width", holo.width);
        section.set("box-width", holo.boxWidth);
        section.set("box-rows", holo.boxRows);
        section.set("padding", holo.padding);
        section.set("padding-top", holo.paddingTop);
        section.set("padding-bottom", holo.paddingBottom);
        section.set("background-mode", holo.backgroundMode);
        section.set("line-spacing", holo.lineSpacing);
        section.set("facing", holo.facing);
        section.set("title-style", holo.titleStyle);
        section.set("hint", holo.hint);
        section.set("two-sided", holo.twoSided);
        section.set("yaw", holo.yaw);
        section.set("icon-offset", holo.iconOffset);
        section.set("personal", holo.personal);
        section.set("title", holo.title.isEmpty() ? null : holo.title);
        section.set("text", holo.text.isEmpty() ? null : new ArrayList<>(holo.text));
        section.set("time", holo.time == 0 ? null : holo.time);
    }

    private void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        synchronized (this.holos) {
            for (Holo holo : this.holos.values()) {
                if (holo.managed) {
                    continue;
                }
                write(yaml.createSection(holo.name), holo);
            }
            this.asleep.forEach((name, section) -> {
                if (!yaml.contains(name)) {
                    yaml.set(name, section);
                }
            });
        }
        try {
            yaml.save(this.file);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not save holograms.yml: " + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------ data helpers

    private Currency currencyOf(Holo holo) {
        return this.currency(holo.currency.isBlank() ? null : holo.currency);
    }

    private String groupOf(Holo holo, Currency currency) {
        String group;
        if (!holo.map.isBlank()) {
            String resolved = this.resolveMap(holo.map);
            group = resolved == null ? holo.map : resolved;
        } else {
            group = this.plugin.service().groups().groupOf(holo.location.getWorld().getName());
        }
        return currency.storageGroup(group == null ? WorldGroups.DEFAULT_GROUP : group);
    }

    /**
     * Карта по вводу: id группы, короткое имя (anarchy → anarchy_group), мир или отображаемое имя из group-names.
     * Map from input: group id, short name (anarchy → anarchy_group), a world or the display name from group-names.
     */
    String resolveMap(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }
        String resolved = this.plugin.service().groups().resolve(input);
        if (resolved != null) {
            return resolved;
        }
        String wanted = input.replace("_", " ").trim();
        for (String group : this.plugin.service().groups().names()) {
            String shown = Text.strip(this.plugin.groupDisplayName(group)).trim();
            if (shown.equalsIgnoreCase(wanted) || shown.replace(" ", "").equalsIgnoreCase(wanted.replace(" ", ""))) {
                return group;
            }
        }
        return null;
    }

    /** Свободное имя: top-1, top-2... / A free name: top-1, top-2... */
    String freeName(String kind) {
        synchronized (this.holos) {
            for (int i = 1; ; i++) {
                String candidate = kind + "-" + i;
                if (!this.holos.containsKey(candidate)) {
                    return candidate;
                }
            }
        }
    }

    /** Короткие имена карт для Tab. / Short map names for Tab. */
    List<String> mapNames() {
        List<String> names = new ArrayList<>();
        for (String group : this.plugin.service().groups().names()) {
            names.add(group.endsWith("_group") ? group.substring(0, group.length() - 6) : group);
        }
        return names;
    }

    /**
     * 1.5.2: можно ли показать этот шаблон по всему серверу (all): топ денег, убийств, онлайна.
     * 1.5.2: whether the template can show the whole server (all): top money, kills, playtime.
     */
    static boolean serverWide(Tpl tpl) {
        String all = tpl.pages().toString();
        if (all.contains("{clans:") || all.contains("{clanwars:")) {
            return true;
        }
        return (all.contains("{rows:") || all.contains("{stats:kills") || all.contains("{stats:online") || all.contains("{stats:arena") || all.contains("{stats:duels"))
                && !all.replace("{stats:kills", "").replace("{stats:online", "").replace("{stats:arena", "").replace("{stats:duels", "").contains("{stats:") && !all.contains("{treasury}") && !all.contains("{earned-today}");
    }

    /** 1.5.7: показывает данные только одной карты, для всего сервера не годится. / Shows one map's data only, no good for the whole server. */
    static boolean oneMap(Tpl tpl) {
        String all = tpl.pages().toString();
        return !serverWide(tpl) && !tpl.id().equals("shop") && (tpl.needs().equals("map") || all.contains("map}") || all.contains("{rows:") || all.contains("{stats:")
                || all.contains("{prizes:") || all.contains("{treasury}") || all.contains("{earned-today}") || all.contains("{total}") || all.contains("{richest}"));
    }

    String sourceName(Holo holo) {
        Currency currency = this.currencyOf(holo);
        if (!currency.perWorldGroup()) {
            return this.plugin.lang().raw(this.plugin.lang().serverLanguage(), "holo-map-global");
        }
        String name = this.plugin.groupDisplayName(this.groupOf(holo, currency));
        return holo.map.isBlank() ? this.plugin.lang().raw(this.plugin.lang().serverLanguage(), "holo-map-here", "%map%", name) : name;
    }

    private String mapList() {
        return String.join(", ", this.mapNames());
    }

    /** Строки топа для голограммы или веб-страницы. / Top rows for a hologram or the web page. */
    public List<Rows.Top> rows(String kind, Currency currency, String group, int size) {
        try {
            if (kind.equals("top")) {
                for (Player online : Bukkit.getOnlinePlayers()) {
                    this.plugin.syncTopExempt(online);
                }
                this.plugin.top().refresh(currency, group);
                List<Rows.Top> top = this.plugin.top().top(currency, group);
                return top.size() > size ? new ArrayList<>(top.subList(0, size)) : top;
            }
            long since = kind.equals("week") ? weekStart() : dayStart();
            return this.storage().earnedTop(currency.id(), group, since, this.earnTypes(), size);
        } catch (Exception exception) {
            this.plugin.getLogger().warning("holograms: " + exception.getMessage());
            return List.of();
        }
    }

    public List<String> earnTypes() {
        return this.config.isList("earn-types") ? this.config.getStringList("earn-types") : DEFAULT_EARN;
    }

    public static long dayStart() {
        return LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static long weekStart() {
        return LocalDate.now().with(java.time.DayOfWeek.MONDAY).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    // ------------------------------------------------------------------ text building

    /** Кэш на одно обновление: одинаковые запросы к базе делаются один раз. / Per-refresh cache. */
    private final Map<String, Object> cycle = new ConcurrentHashMap<>();

    private String separator() {
        return this.config.getString("separator", "&8&m                                        ") + "&r";
    }

    /**
     * Текст голограммы (страница page) для зрителя (null — общий), анимации ещё не применены.
     * The hologram text (page) for a viewer (null — shared), animations not applied yet.
     */
    String build(Holo holo, Tpl tpl, Player viewer, int page) {
        List<String> lines = tpl.pages().get(Math.floorMod(page, tpl.pages().size()));
        // свой заголовок и свои строки у любой голограммы (/ibholo text <имя> title|add): заголовок заменяет первую
        // строку шаблона, строки встают под ней. У инфо-досок и ивентов — как раньше ({title}, {text}).
        // An own title and lines for any hologram: the title replaces the template's first line, the lines go under it.
        boolean board = lines.stream().anyMatch(l -> l.contains("{title}") || l.contains("{text}"));
        boolean ownTitle = holo.title != null && !holo.title.isBlank();
        if (!board && (ownTitle || !holo.text.isEmpty()) && !lines.isEmpty()) {
            lines = new ArrayList<>(lines);
            if (ownTitle) {
                // 1.5.6: переливы шаблона остаются и у своего заголовка / an own title keeps the template's animation
                lines.set(0, styled(lines.get(0), holo.title, holo.titleStyle));
            }
            lines.addAll(1, holo.text);
        }
        if (holo.titleStyle != null && !lines.isEmpty() && (board || !ownTitle) && !(lines.get(0).trim().equals("{title}") && !ownTitle)) {
            lines = new ArrayList<>(lines);
            lines.set(0, styled(lines.get(0), null, holo.titleStyle));
        }
        String language = viewer == null ? this.plugin.lang().serverLanguage() : this.plugin.lang().languageOf(viewer);
        Currency currency = this.currencyOf(holo);
        String group = this.groupOf(holo, currency);
        StringBuilder out = new StringBuilder();
        for (String raw : lines) {
            if (Boolean.FALSE.equals(holo.hint) && HINT.matcher(raw).find()) {
                continue; // подсказка выключена, клик работает / the hint is off, the click still works
            }
            String line = this.line(holo, raw, viewer, language, currency, group);
            if (line == null) {
                continue;
            }
            if (out.length() > 0) {
                out.append('\n');
            }
            out.append(line);
        }
        return out.toString();
    }

    /** 1.5.6: стили заголовка из редактора; своё — /ibholo set <имя> title-style shimmer,#FFD36E,#FFFFFF,bold. / Title styles of the editor. */
    static final Map<String, String> TITLE_STYLES = new LinkedHashMap<>();

    static {
        TITLE_STYLES.put("gold", "shimmer,#FFC93C,#FFF7D1,bold");
        TITLE_STYLES.put("ice", "shimmer,#4FC3F7,#E1F5FE,bold");
        TITLE_STYLES.put("emerald", "shimmer,#34D399,#EAFFEF,bold");
        TITLE_STYLES.put("ruby", "shimmer,#FF4040,#FFE0E0,bold");
        TITLE_STYLES.put("violet", "shimmer,#C084FC,#FFFFFF,bold");
        TITLE_STYLES.put("pink", "shimmer,#F472B6,#FFFFFF,bold");
        TITLE_STYLES.put("silver", "shimmer,#9CA3AF,#FFFFFF,bold");
        TITLE_STYLES.put("fire", "gradient,#FF5E62,#FFB347,bold");
        TITLE_STYLES.put("ocean", "gradient,#34D399,#60A5FA,bold");
        TITLE_STYLES.put("sunset", "gradient,#F472B6,#60A5FA,bold");
        TITLE_STYLES.put("wave", "wave,#C084FC,#F0ABFC,bold");
        TITLE_STYLES.put("alarm", "pulse,#8B0000,#FF3B3B,bold");
        TITLE_STYLES.put("rainbow", "rainbow,bold");
    }

    /**
     * 1.5.6: обычная строка в стиле: none — белая, default — как написана, gold, ice… — переливы (без жирного: жирный только заголовок).
     * An ordinary line in a style: none — white, default — as written, gold, ice… — a shimmer (not bold: only the title is bold).
     */
    static String lineStyled(String text, String style) {
        if (style == null || style.isBlank() || style.equals("default")) {
            return text;
        }
        String plain = plainLine(text);
        String spec = TITLE_STYLES.get(style);
        return spec == null ? "&f" + plain : "{anim:" + spec.replace(",bold", "") + ":" + plain + "}";
    }

    /** Текст строки без её стиля и цветов. / The text of a line without its style and colours. */
    static String plainLine(String text) {
        Matcher matcher = STYLED.matcher(text.trim());
        return Text.strip(Text.color(matcher.matches() ? matcher.group(2) : text));
    }

    /** Какой стиль у строки: имя, none — просто белая, default — свои цвета. / A line's style: a name, none — plain white, default — own colours. */
    static String lineStyle(String text) {
        Matcher matcher = STYLED.matcher(text.trim());
        if (matcher.matches()) {
            for (Map.Entry<String, String> one : TITLE_STYLES.entrySet()) {
                if (one.getValue().replace(",bold", "").equals(matcher.group(1).replace(",bold", ""))) {
                    return one.getKey();
                }
            }
            return "default";
        }
        return text.startsWith("&f") && plainLine(text).equals(text.substring(2)) ? "none" : "default";
    }

    /** Строка-подсказка шаблона: {t:ht-click}, {t:ht-click-top}, {t:ht-realty-hint}. / A template's hint line. */
    static final Pattern HINT = Pattern.compile("\\{t:ht-(click(-[a-z]+)?|[a-z]+-hint)}");
    private static final Pattern STYLED = Pattern.compile("^\\{anim:([^:}]*):(.*)}$");
    private static final Pattern ORNAMENT = Pattern.compile("^([^\\p{L}\\p{N}{&%]*)(.*?)([^\\p{L}\\p{N}}%]*)$");

    /**
     * Первая строка шаблона со своим текстом (own, null — текст шаблона) и стилем (null — как в шаблоне, none — без переливов).
     * Свои цвета (&) в заголовке важнее стиля шаблона. / The template's first line with an own text and a style; own colours beat the template's style.
     */
    static String styled(String first, String own, String style) {
        Matcher matcher = STYLED.matcher(first.trim());
        String spec = matcher.matches() ? matcher.group(1) : null;
        String inner = spec == null ? first : matcher.group(2);
        if (own != null) {
            boolean colored = own.contains("&") || own.contains("§") || own.contains("{anim:") || own.contains("<");
            if (colored && (style == null || style.equalsIgnoreCase("none"))) {
                return own;
            }
            String text = colored ? Text.strip(Text.color(HoloAnim.render(own, 0, true))) : own;
            // значки по краям (★ … ★) остаются, если своих нет / the signs at the edges stay unless the text has its own
            Matcher edges = ORNAMENT.matcher(inner);
            boolean plain = !text.isEmpty() && (Character.isLetterOrDigit(text.codePointAt(0)) || text.charAt(0) == '%' || text.charAt(0) == '{');
            inner = plain && edges.matches() ? edges.group(1) + text + edges.group(3) : text;
        }
        String wanted = style == null ? spec : style.equalsIgnoreCase("none") ? null : TITLE_STYLES.getOrDefault(style.toLowerCase(Locale.ROOT), style);
        return wanted == null ? (style == null || inner.contains("&") ? inner : "&f&l" + inner) : "{anim:" + wanted + ":" + inner + "}";
    }

    private static final Pattern HOF_PLACE = Pattern.compile("%ibeco_(hof_all_(?:[2-9]|\\d\\d)_name)%");

    private String line(Holo holo, String raw, Player viewer, String language, Currency currency, String group) {
        String line = raw;
        if (!holo.vars.isEmpty()) {
            for (Map.Entry<String, String> var : holo.vars.entrySet()) {
                line = line.replace("{" + var.getKey() + "}", var.getValue());
            }
            // строка только из пустого значения торговца (нет подписи, подсказка выключена) — не показывать
            // a line made only of an empty trader value (no subtitle, the hint is off) — not shown
            if ((raw.contains("{trader-") || raw.contains("{realty-")) && Text.strip(Text.color(HoloAnim.render(line, 0, true))).isBlank()) {
                return null;
            }
        }
        String mapName = currency.perWorldGroup() ? this.plugin.groupDisplayName(group) : this.plugin.lang().raw(language, "holo-map-global");
        String title = holo.title == null || holo.title.isBlank()
                ? holo.template.equals("event") || holo.template.equals("info")
                        ? this.plugin.lang().raw(language, holo.template.equals("event") ? "ht-event-title" : "ht-info-title") : ""
                : holo.title;
        String scope = holo.map == null || holo.map.isBlank() ? this.plugin.lang().raw(language, "holo-all-maps") : this.plugin.groupDisplayName(holo.map);
        // зал славы сервера: пустые места после первого не показываем / the server's hall of fame: empty places after the first aren't shown
        Matcher place = HOF_PLACE.matcher(raw);
        if (place.find()) {
            String name = com.igrobar.ibeconomy.hook.Placeholders.resolve(this.plugin, viewer, place.group(1));
            if (name == null || name.isBlank() || name.equals("-")) {
                return null;
            }
        }
        if (raw.trim().equals("{title}") && title.isBlank()) {
            return null; // своя голограмма без заголовка / an own hologram without a title
        }
        line = line.replace("{arg}", holo.arg)
                .replace("{scope}", scope)
                .replace("{mapkey}", holo.map == null || holo.map.isBlank() || holo.map.equals(WorldGroups.SERVER) ? "all" : holo.map)
                .replace("{map}", mapName)
                .replace("{currency}", currency.namePlural())
                .replace("{player}", viewer == null ? "" : viewer.getName())
                .replace("{online}", String.valueOf(Bukkit.getOnlinePlayers().size()))
                .replace("{title}", title)
                .replace("{line}", this.separator());
        if (line.contains("{action-title}")) {
            line = line.replace("{action-title}", this.actionTitle(holo.arg, language));
        }
        // {shop-title:имя} и {shop-map:имя} — название и карта магазина из shop.yml / the shop's name and map from shop.yml
        if (line.contains("{shop-")) {
            java.util.regex.Matcher matcher = SHOP_TOKEN.matcher(line);
            StringBuilder built = new StringBuilder();
            while (matcher.find()) {
                String name = matcher.group(2) == null || matcher.group(2).isEmpty() ? holo.arg : matcher.group(2).substring(1);
                String value = matcher.group(1).equals("title") ? this.plugin.extras().shop().holoTitle(name, language)
                        : this.plugin.extras().shop().holoMap(name);
                if (matcher.group(1).equals("map") && value.isEmpty() && !holo.map.isBlank()) {
                    // у магазина нет своей карты — карта голограммы / the shop has no map — the hologram's map
                    String shopGroup = this.resolveMap(holo.map);
                    value = this.plugin.groupDisplayName(shopGroup == null ? holo.map : shopGroup);
                }
                matcher.appendReplacement(built, java.util.regex.Matcher.quoteReplacement(value));
            }
            matcher.appendTail(built);
            line = built.toString();
        }
        if (line.contains("{treasury}")) {
            line = line.replace("{treasury}", currency.format(this.treasury().balance(currency, group)));
        }
        if (line.contains("{total}")) {
            line = line.replace("{total}", currency.format(this.plugin.top().total(currency, group)));
        }
        if (line.contains("{richest}")) {
            List<Rows.Top> top = this.cachedRows("top", currency, group, 1);
            line = line.replace("{richest}", top.isEmpty() ? "-" : (top.get(0).name() == null ? "?" : top.get(0).name()) + " &7("
                    + currency.format(top.get(0).balance()) + "&7)");
        }
        if (line.contains("{earned-today}")) {
            line = line.replace("{earned-today}", currency.format(this.earnedToday(currency, group)));
        }
        if (line.contains("{countdown}")) {
            line = line.replace("{countdown}", this.countdown(holo, language));
        }
        if (line.contains("{text}")) {
            line = line.replace("{text}", holo.text.isEmpty() ? "&7" + this.plugin.lang().raw(language, "ht-info-empty") : String.join("\n", holo.text));
        }
        if (line.contains("{rates}")) {
            line = line.replace("{rates}", this.rates());
        }
        if (line.contains("{balances}")) {
            line = line.replace("{balances}", viewer == null ? "" : this.balances(viewer));
        }
        Matcher tokens = TOKEN.matcher(line);
        StringBuilder buffer = new StringBuilder();
        while (tokens.find()) {
            String value = switch (tokens.group(1)) {
                case "t" -> {
                    // заголовок окна тёмно-серый — на табло его не видно / a window title is dark grey — invisible on a board
                    String shown = this.plugin.lang().raw(language, tokens.group(2).trim());
                    yield shown.startsWith("&8") ? shown.substring(2) : shown;
                }
                case "rows" -> this.rowsText(holo, tokens.group(2).trim(), currency, group, language);
                case "bounties" -> this.bountiesText((int) number(tokens.group(2).trim(), 5), currency, group, language);
                case "prizes" -> this.prizes(tokens.group(2).trim(), currency);
                case "stats" -> this.statsText(holo, tokens.group(2).trim(), language);
                case "market" -> this.marketText(holo, tokens.group(2).trim(), language);
                case "orders" -> this.ordersText(holo, tokens.group(2).trim(), language);
                case "contracts" -> this.contractsText(holo, tokens.group(2).trim(), language);
                case "achievements" -> this.achievementsText(holo, tokens.group(2).trim(), language);
                case "awards" -> String.join("\n", this.plugin.extras().activityRewards().board(language, (int) number(tokens.group(2).trim(), 1)));
                case "event" -> this.eventText(holo, tokens.group(2).trim(), language);
                case "clanwars" -> this.warsText(holo, tokens.group(2).trim(), language);
                case "clans" -> this.clansText(holo, tokens.group(2).trim(), language);
                case "live" -> this.liveText(tokens.group(2).trim(), viewer, language);
                default -> "";
            };
            tokens.appendReplacement(buffer, Matcher.quoteReplacement(value));
        }
        tokens.appendTail(buffer);
        line = this.placeholders(viewer, buffer.toString());
        line = this.conditions(line);
        Matcher bars = BAR.matcher(line);
        buffer = new StringBuilder();
        while (bars.find()) {
            bars.appendReplacement(buffer, Matcher.quoteReplacement(bar(bars.group(1))));
        }
        bars.appendTail(buffer);
        return buffer.toString();
    }

    /** Свои плейсхолдеры и (если есть) PlaceholderAPI. / Own placeholders and PlaceholderAPI when present. */
    private String placeholders(Player viewer, String text) {
        if (text.indexOf('%') < 0) {
            return text;
        }
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            try {
                return Papi.apply(viewer, text);
            } catch (Throwable ignored) {
                // старая версия PlaceholderAPI — только свои / old PlaceholderAPI — own ones only
            }
        }
        Matcher own = OWN.matcher(text);
        StringBuilder buffer = new StringBuilder();
        while (own.find()) {
            String value = com.igrobar.ibeconomy.hook.Placeholders.resolve(this.plugin, viewer, own.group(1));
            own.appendReplacement(buffer, Matcher.quoteReplacement(value == null ? "" : value));
        }
        own.appendTail(buffer);
        return buffer.toString();
    }

    /** Вызов PlaceholderAPI; класс грузится только при наличии плагина. / PlaceholderAPI call, loaded only when present. */
    private static final class Papi {
        static String apply(OfflinePlayer player, String text) {
            return me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, text);
        }
    }

    /** {if:ЗНАЧЕНИЕ?ДА|НЕТ} (вложенные скобки внутри ДА/НЕТ разрешены). / Nested braces in YES/NO are allowed. */
    static String conditions(String text) {
        int start = text.indexOf("{if:");
        int guard = 0;
        while (start >= 0 && guard++ < 20) {
            int depth = 0;
            int end = -1;
            for (int i = start; i < text.length(); i++) {
                char c = text.charAt(i);
                if (c == '{') {
                    depth++;
                } else if (c == '}') {
                    depth--;
                    if (depth == 0) {
                        end = i;
                        break;
                    }
                }
            }
            if (end < 0) {
                break;
            }
            String body = text.substring(start + 4, end);
            int question = body.indexOf('?');
            String value = question < 0 ? body : body.substring(0, question);
            String rest = question < 0 ? "" : body.substring(question + 1);
            int bar = topLevelBar(rest);
            String yes = bar < 0 ? rest : rest.substring(0, bar);
            String no = bar < 0 ? "" : rest.substring(bar + 1);
            String v = Text.strip(Text.color(value)).trim().toLowerCase(Locale.ROOT);
            boolean truth = v.equals("true") || v.equals("yes") || v.equals("1") || v.equals("да");
            text = text.substring(0, start) + (truth ? yes : no) + text.substring(end + 1);
            start = text.indexOf("{if:");
        }
        return text;
    }

    private static int topLevelBar(String text) {
        int depth = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '{') {
                depth++;
            } else if (c == '}') {
                depth--;
            } else if (c == '|' && depth == 0) {
                return i;
            }
        }
        return -1;
    }

    /** Полоса заполнения на 20 делений. / A 20-cell progress bar. */
    static String bar(String input) {
        double percent;
        try {
            String value = Text.strip(Text.color(input)).replace("%", "").replace(",", ".").trim();
            if (value.contains("/")) {
                String[] parts = value.split("/", 2);
                double max = Double.parseDouble(parts[1].replaceAll("[^0-9.]", ""));
                percent = max <= 0 ? 0 : Double.parseDouble(parts[0].replaceAll("[^0-9.]", "")) * 100 / max;
            } else {
                percent = Double.parseDouble(value.replaceAll("[^0-9.]", ""));
            }
        } catch (NumberFormatException exception) {
            percent = 0;
        }
        percent = Math.max(0, Math.min(100, percent));
        String color = percent >= 66 ? "&#4ADE80" : percent >= 33 ? "&#FACC15" : "&#F87171";
        return ProgressBar.of(percent / 100, color, false) + " &f" + Math.round(percent) + "%";
    }

    @SuppressWarnings("unchecked")
    private List<Rows.Top> cachedRows(String kind, Currency currency, String group, int size) {
        String cacheKey = "rows|" + kind + "|" + currency.id() + "|" + group + "|" + size;
        Object cached = this.cycle.get(cacheKey);
        if (cached != null) {
            return (List<Rows.Top>) cached;
        }
        List<Rows.Top> rows = this.rows(kind, currency, group, size);
        this.cycle.put(cacheKey, rows);
        return rows;
    }

    private String rowsText(Holo holo, String kind, Currency currency, String group, String language) {
        String what = kind.contains(":") ? kind.substring(0, kind.indexOf(':')) : kind;
        int size = kind.contains(":") ? (int) number(kind.substring(kind.indexOf(':') + 1), holo.size) : holo.size;
        if (!KINDS.contains(what)) {
            what = "top";
        }
        List<Rows.Top> rows = this.cachedRows(what, currency, group, Math.max(1, size));
        if (rows.isEmpty()) {
            return "&7" + this.plugin.lang().raw(language, "holo-empty");
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < rows.size(); i++) {
            Rows.Top row = rows.get(i);
            String format = this.rowFormat.get(Math.min(i, this.rowFormat.size() - 1));
            String name = row.name() == null ? row.uuid().toString().substring(0, 8) : row.name();
            if (out.length() > 0) {
                out.append('\n');
            }
            out.append(format.replace("%place%", String.valueOf(i + 1)).replace("%player%", name).replace("%amount%", currency.format(row.balance())));
        }
        return out.toString();
    }

    /**
     * {stats:quests-month:5} / {stats:auction-all:10} — топ карты голограммы: выполненные задания или проданные лоты
     * за месяц или за всё время. Карта — из /ibholo create ... <карта> или мир голограммы.
     * The hologram map's top: quests done or lots sold this month or all time.
     */
    private String statsText(Holo holo, String arg, String language) {
        String[] parts = arg.split(":");
        String base = parts[0].contains("-") ? parts[0].substring(0, parts[0].indexOf('-')) : parts[0];
        String kind = base.equals("auction") || base.equals("dmarket") ? base : "quests";
        boolean monthly = !parts[0].endsWith("-all");
        int size = parts.length > 1 ? (int) number(parts[1], 5) : holo.size;
        String group;
        if (!holo.map.isBlank()) {
            String resolved = this.resolveMap(holo.map);
            group = resolved == null ? holo.map : resolved;
        } else {
            group = this.plugin.service().groups().groupOf(holo.location.getWorld().getName());
        }
        if (ActivityTops.KINDS.contains(base)) {
            return this.activityText(base, parts[0].contains("-") ? parts[0].substring(parts[0].indexOf('-') + 1) : "all", group, Math.max(1, size), language);
        }
        if (WorldGroups.SERVER.equals(group)) {
            return ""; // задания и продажи считаются только по картам / quests and sales are per map only
        }
        String cacheKey = "stats|" + kind + "|" + monthly + "|" + group + "|" + size;
        @SuppressWarnings("unchecked")
        List<PlayerStats.Entry> rows = (List<PlayerStats.Entry>) this.cycle.computeIfAbsent(cacheKey, k -> PlayerStats.top(this.plugin, kind, group, monthly, Math.max(1, size)));
        if (rows.isEmpty()) {
            return "&7" + this.plugin.lang().raw(language, "holo-empty");
        }
        String unit = this.plugin.lang().raw(language, !kind.equals("quests") ? "ht-unit-sold" : "ht-unit-quests");
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < rows.size(); i++) {
            PlayerStats.Entry row = rows.get(i);
            String format = this.rowFormat.get(Math.min(i, this.rowFormat.size() - 1));
            if (out.length() > 0) {
                out.append('\n');
            }
            out.append(format.replace("%place%", String.valueOf(i + 1)).replace("%player%", row.name())
                    .replace("%amount%", row.count() + " " + unit));
        }
        return out.toString();
    }

    /** Карта топа кланов этой голограммы или весь сервер. / The map of this hologram's clan top or the whole server. */
    private String clanGroup(Holo holo, String kind) {
        String asked = holo.map.isBlank() ? this.plugin.service().groups().groupOf(holo.location.getWorld().getName()) : this.resolveMap(holo.map);
        return asked == null || kind.equals("level") || !asked.equals(WorldGroups.SERVER) && !this.plugin.extras().clanSystem().mapOk(asked) ? WorldGroups.SERVER : asked;
    }

    /**
     * 1.6.0: {event:airdrop}, {event:trader}, {event:contest}, {event:boss} — что идёт сейчас или когда следующее; {event:contest:top:3}, {event:boss:top:3} — лучшие;
     * {event:arena} — сколько бойцов на аренах карты. / What is on now or when the next one is; the best ones; how many fighters are in the map's arenas.
     */
    private String eventText(Holo holo, String arg, String language) {
        String[] parts = arg.split(":");
        String asked = holo.map.isBlank() ? null : this.resolveMap(holo.map);
        String group = asked == null || asked.equals(WorldGroups.SERVER) ? this.plugin.service().groups().groupOf(holo.location.getWorld().getName()) : asked;
        Extras extras = this.plugin.extras();
        if (parts[0].equals("arena")) {
            int fighters = extras.arenas().all().values().stream().filter(arena -> !arena.duel && extras.arenas().group(arena).equalsIgnoreCase(group)).mapToInt(extras.arenas()::fighters).sum();
            return this.plugin.lang().raw(language, "ar-count", "%count%", String.valueOf(fighters));
        }
        MapEvent event = extras.liveEvents().one(parts[0]);
        if (event == null || !event.works(group)) {
            return parts.length > 1 ? "" : "&7" + this.plugin.lang().raw(language, "mx-off-here");
        }
        if (parts.length > 1 && parts[1].equals("top")) {
            List<String[]> rows = event.best(group, Math.max(1, parts.length > 2 ? (int) number(parts[2], 3) : 3));
            StringBuilder out = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                out.append(i == 0 ? "" : "\n").append(this.rowFormat.get(Math.min(i, this.rowFormat.size() - 1)).replace("%place%", String.valueOf(i + 1)).replace("%player%", rows.get(i)[0]).replace("%amount%", rows.get(i)[1]));
            }
            return out.toString();
        }
        org.bukkit.command.CommandSender viewer = org.bukkit.Bukkit.getConsoleSender();
        String now = event.now(group, viewer);
        return now != null ? now : this.plugin.lang().raw(language, "mx-next", "%time%", event.nextIn(group, viewer));
    }

    /** 1.5.3: {clanwars:5} — идущие войны кланов. / Current clan wars. */
    private String warsText(Holo holo, String arg, String language) {
        List<String> rows = this.plugin.extras().clanSystem().wars.lines(this.clanGroup(holo, "wars"), Math.max(1, (int) number(arg, 5)), language);
        return rows.isEmpty() ? "&7" + this.plugin.lang().raw(language, "cl-war-quiet") : String.join("\n", rows);
    }

    /** 1.5.2: {clans:level:10}, {clans:money:10}, {clans:kills:10} — топ кланов карты или всего сервера. / Clan tops of a map or the server. */
    @SuppressWarnings("unchecked")
    private String clansText(Holo holo, String arg, String language) {
        String[] parts = arg.split(":");
        int size = Math.max(1, parts.length > 1 ? (int) number(parts[1], 10) : holo.size);
        ClanSystem clans = this.plugin.extras().clanSystem();
        String group = this.clanGroup(holo, parts[0]);
        List<String[]> rows = (List<String[]>) this.cycle.computeIfAbsent("clans|" + parts[0] + "|" + group + "|" + size + "|" + language, k -> clans.holoRows(parts[0], group, size, language));
        if (rows.isEmpty()) {
            return "&7" + this.plugin.lang().raw(language, "holo-empty");
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < rows.size(); i++) {
            String format = this.rowFormat.get(Math.min(i, this.rowFormat.size() - 1));
            out.append(i == 0 ? "" : "\n").append(format.replace("%place%", String.valueOf(i + 1)).replace("%player%", rows.get(i)[0]).replace("%amount%", rows.get(i)[1]));
        }
        return out.toString();
    }

    /** 1.5.2: {stats:kills-week:10}, {stats:online-day:10} — день, неделя, wipe (с вайпа), all. / Day, week, wipe (since the wipe), all. */
    @SuppressWarnings("unchecked")
    private String activityText(String kind, String period, String group, int size, String language) {
        ActivityTops tops = this.plugin.extras().activityTops();
        String wanted = ActivityTops.PERIODS.contains(period) ? period : "all";
        List<Rows.Top> rows = (List<Rows.Top>) this.cycle.computeIfAbsent("activity|" + kind + "|" + wanted + "|" + group + "|" + size, k -> tops.top(kind, group, wanted, size));
        if (rows.isEmpty()) {
            return "&7" + this.plugin.lang().raw(language, "holo-empty");
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < rows.size(); i++) {
            String format = this.rowFormat.get(Math.min(i, this.rowFormat.size() - 1));
            out.append(i == 0 ? "" : "\n").append(format.replace("%place%", String.valueOf(i + 1)).replace("%player%", rows.get(i).name())
                    .replace("%amount%", tops.amount(kind, rows.get(i).balance().longValue(), language)));
        }
        return out.toString();
    }

    /**
     * 1.5.0: {market:map} — название карты, {market:DIAMOND,COAL} или {market:5} — цены биржи этой карты (купить / продать, за сутки).
     * 1.5.0: {market:map} — the map's name, {market:DIAMOND,COAL} or {market:5} — that map's market prices (buy / sell, over a day).
     */
    private String marketText(Holo holo, String arg, String language) {
        Market market = this.plugin.extras().market();
        String group = this.shownMap(holo, true);
        if (arg.equalsIgnoreCase("map")) {
            return group == null ? "" : this.plugin.groupDisplayName(group);
        }
        List<String> rows = group == null ? List.of() : market.holoRows(arg, group, material -> this.itemName(new ItemStack(material), language));
        return rows.isEmpty() ? "&7" + this.plugin.lang().raw(language, "holo-empty") : String.join("\n", rows);
    }

    /** Карта, которую показывает голограмма биржи или заявок: своя, мира или (хаб) первая открытая. / The map a market or orders hologram shows. */
    private String shownMap(Holo holo, boolean market) {
        String asked = holo.map == null || holo.map.isBlank() ? null : this.resolveMap(holo.map);
        if (asked == null) {
            asked = holo.location.getWorld() == null ? "default" : this.plugin.service().groups().groupOf(holo.location.getWorld().getName());
        }
        return market ? this.plugin.extras().market().showMap(asked) : this.plugin.extras().orders().showMap(asked);
    }

    /** 1.5.1: то же для достижений, коллекций и контрактов. / The same for achievements, collections and contracts. */
    private String shownMap(Holo holo, MapFeature feature) {
        String asked = holo.map == null || holo.map.isBlank() ? null : this.resolveMap(holo.map);
        if (asked == null) {
            asked = holo.location.getWorld() == null ? "default" : this.plugin.service().groups().groupOf(holo.location.getWorld().getName());
        }
        return feature.showMap(asked);
    }

    private MapFeature mapFeature(String action) {
        return switch (Actions.base(action)) {
            case "achievements" -> this.plugin.extras().achievements();
            case "collections" -> this.plugin.extras().collections();
            case "contracts" -> this.plugin.extras().contracts();
            default -> null;
        };
    }

    /** {contracts:3} — идущие контракты карты, {contracts:map} — её название. / {contracts:3} — running contracts, {contracts:map} — the map. */
    private String contractsText(Holo holo, String arg, String language) {
        Contracts contracts = this.plugin.extras().contracts();
        String group = this.shownMap(holo, contracts);
        if (arg.equalsIgnoreCase("map")) {
            return group == null ? "" : this.plugin.groupDisplayName(group);
        }
        List<String> rows = group == null ? List.of() : contracts.holoRows(group, (int) number(arg, 3), this.plugin.lang().raw(language, "ht-contracts-row"),
                item -> this.itemName(item, language));
        return rows.isEmpty() ? "&7" + this.plugin.lang().raw(language, "ht-contracts-none") : String.join("\n", rows);
    }

    /** {achievements:5} — у кого больше достижений на карте, {achievements:map}. / Who has the most achievements on the map. */
    private String achievementsText(Holo holo, String arg, String language) {
        Achievements achievements = this.plugin.extras().achievements();
        String group = this.shownMap(holo, achievements);
        if (arg.equalsIgnoreCase("map")) {
            return group == null ? "" : this.plugin.groupDisplayName(group);
        }
        List<String> rows = group == null ? List.of() : achievements.holoRows(group, (int) number(arg, 5));
        return rows.isEmpty() ? "&7" + this.plugin.lang().raw(language, "holo-empty") : String.join("\n", rows);
    }

    /** {live:info} — лот, цена, лидер и время или когда следующий; {live:item|price|player|time|map|next}. / The live auction. */
    private String liveText(String arg, Player viewer, String language) {
        LiveAuction live = this.plugin.extras().liveAuction();
        if (!live.enabled()) {
            return "-";
        }
        if (!arg.equalsIgnoreCase("info")) {
            String value = live.field(arg.toLowerCase(Locale.ROOT), viewer);
            return value == null ? "" : value;
        }
        String text = this.plugin.lang().raw(language, live.field("active", viewer).equals("yes") ? "ht-live-now" : "ht-live-next");
        for (String field : List.of("item", "price", "player", "time", "map", "next")) {
            text = text.replace("%" + field + "%", live.field(field, viewer));
        }
        return text;
    }

    private String itemName(ItemStack item, String language) {
        String key = "ht-item-" + item.getType().name().toLowerCase(Locale.ROOT);
        String text = item.hasItemMeta() ? key : this.plugin.lang().raw(language, key);
        return text.equals(key) ? Text.strip(Auction.itemName(item)) : text;
    }

    /**
     * 1.5.0: {orders:5} — пять самых дорогих заявок карты, {orders:total} — сколько их всего, {orders:map} — название карты.
     * 1.5.0: {orders:5} — the map's five most valuable orders, {orders:total} — how many there are, {orders:map} — the map's name.
     */
    private String ordersText(Holo holo, String arg, String language) {
        String group = this.shownMap(holo, false);
        Orders orders = this.plugin.extras().orders();
        if (arg.equalsIgnoreCase("map")) {
            return group == null ? "" : this.plugin.groupDisplayName(group);
        }
        if (arg.equalsIgnoreCase("total")) {
            return group == null ? "0" : String.valueOf(orders.total(group));
        }
        List<String> rows = group == null ? List.of() : orders.holoRows(group, (int) number(arg, 5), this.plugin.lang().raw(language, "ht-orders-row"),
                item -> this.itemName(item, language));
        return rows.isEmpty() ? "&7" + this.plugin.lang().raw(language, "ht-orders-none") : String.join("\n", rows);
    }

    private String bountiesText(int size, Currency currency, String group, String language) {
        Map<UUID, BigDecimal> totals = new HashMap<>();
        for (Rows.Record record : this.plugin.extras().bounties().all()) {
            if (record.group().equals(group) && (record.currency() == null || record.currency().equalsIgnoreCase(currency.id()))) {
                totals.merge(record.uuid(), record.amount(), BigDecimal::add);
            }
        }
        if (totals.isEmpty()) {
            return "&7" + this.plugin.lang().raw(language, "ht-bounties-empty");
        }
        List<Map.Entry<UUID, BigDecimal>> sorted = new ArrayList<>(totals.entrySet());
        sorted.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < Math.min(size, sorted.size()); i++) {
            String name = this.plugin.service().nameOf(sorted.get(i).getKey());
            if (out.length() > 0) {
                out.append('\n');
            }
            out.append("&#FF5A5A&l").append(i + 1).append(". &f").append(name == null ? "?" : name).append(" &8» &#FFD166")
                    .append(currency.format(sorted.get(i).getValue()));
        }
        return out.toString();
    }

    private String prizes(String period, Currency currency) {
        for (TopRewards.Period entry : this.plugin.extras().topRewards().periods()) {
            if (entry.id().equalsIgnoreCase(period)) {
                List<String> parts = new ArrayList<>();
                String[] colors = {"&#FFD700", "&#E6E6E6", "&#E8A46A"};
                for (int i = 0; i < entry.prizes().size(); i++) {
                    parts.add((i < colors.length ? colors[i] : "&f") + currency.format(entry.prizes().get(i)));
                }
                return String.join(" &8· ", parts);
            }
        }
        return "-";
    }

    private String rates() {
        List<String> lines = new ArrayList<>();
        for (Map.Entry<String, String> entry : this.plugin.settings().exchangeRates.entrySet()) {
            String[] pair = entry.getKey().split("-", 2);
            Currency from = this.plugin.service().currencyManager().get(pair[0]);
            Currency to = pair.length > 1 ? this.plugin.service().currencyManager().get(pair[1]) : null;
            BigDecimal rate = com.igrobar.ibeconomy.util.Money.parse(entry.getValue());
            if (from != null && to != null && rate != null) {
                lines.add("&f" + from.format(BigDecimal.ONE) + " &8→ &a" + to.format(rate));
            }
        }
        return lines.isEmpty() ? "&7-" : String.join("\n", lines);
    }

    private String balances(Player viewer) {
        List<String> lines = new ArrayList<>();
        Currency primary = this.plugin.service().currencyManager().primary();
        List<String> maps = this.plugin.extras().welcome().maps();
        if (primary.perWorldGroup()) {
            for (String group : maps) {
                String storage = primary.storageGroup(group);
                lines.add("&7" + this.plugin.groupDisplayName(storage, viewer) + " &8» &a"
                        + primary.format(this.accounts().balance(viewer.getUniqueId(), primary, storage)));
            }
        } else {
            lines.add("&7" + primary.namePlural() + " &8» &a"
                    + primary.format(this.accounts().balance(viewer.getUniqueId(), primary, primary.storageGroup(WorldGroups.DEFAULT_GROUP))));
        }
        for (Currency currency : this.plugin.service().currencyManager().all()) {
            if (currency != primary && !currency.perWorldGroup()) {
                lines.add("&7" + currency.namePlural() + " &8» &d"
                        + currency.format(this.accounts().balance(viewer.getUniqueId(), currency, currency.storageGroup(WorldGroups.DEFAULT_GROUP))));
            }
        }
        return String.join("\n", lines);
    }

    private BigDecimal earnedToday(Currency currency, String group) {
        String cacheKey = "earned|" + currency.id() + "|" + group;
        Object cached = this.cycle.get(cacheKey);
        if (cached instanceof BigDecimal value) {
            return value;
        }
        BigDecimal total = BigDecimal.ZERO;
        try {
            for (Rows.Top row : this.storage().earnedTop(currency.id(), group, dayStart(), this.earnTypes(), 100000)) {
                total = total.add(row.balance());
            }
        } catch (Exception exception) {
            // нет данных / no data
        }
        this.cycle.put(cacheKey, total);
        return total;
    }

    private String countdown(Holo holo, String language) {
        long left = holo.time - System.currentTimeMillis();
        if (holo.time <= 0) {
            return "&7" + this.plugin.lang().raw(language, "ht-event-no-time");
        }
        if (left <= 0) {
            return "{anim:blink,&a&l:" + this.plugin.lang().raw(language, "ht-event-now") + "}";
        }
        long seconds = left / 1000;
        long days = seconds / 86400;
        String clock = String.format(Locale.ROOT, "%02d:%02d:%02d", (seconds % 86400) / 3600, (seconds % 3600) / 60, seconds % 60);
        return "&7" + this.plugin.lang().raw(language, "ht-event-starts") + " &#FFD166&l" + (days > 0 ? days + "d " : "") + clock;
    }

    /** « · Анархия» для кнопки за карту (case:донат:anarchy, casino:crash:anarchy). / " · Anarchy" for a map button. */
    private String mapSuffix(String action) {
        String[] parts = action.split(":");
        if (parts.length < 3 || parts[2].isBlank()) {
            return "";
        }
        String group = this.plugin.service().groups().resolve(parts[2].trim());
        return group == null ? "" : " · " + Text.strip(Text.color(this.plugin.groupDisplayName(group)));
    }

    private static String part(String whole, String name) {
        return name == null ? null : whole + ": " + name;
    }

    String actionTitle(String action, String language) {
        if (action != null && Actions.base(action).equals("trader")) {
            String name = this.plugin.extras().traders().displayName(action.substring(action.indexOf(':') + 1), language);
            if (name != null) {
                return Text.strip(Text.color(name));
            }
        }
        if (action != null && Actions.base(action).equals("case")) {
            // кнопка кейса показывает его название (Обычный кейс, Донатный кейс...) / a case button shows the case name
            String id = action.substring(action.indexOf(':') + 1).split(":")[0].trim();
            com.igrobar.ibeconomy.extra.Cases.Template template = this.plugin.extras().cases().template(id);
            if (template != null) {
                return Text.strip(Text.color(com.igrobar.ibeconomy.extra.Traders.translate(template.name,
                        key -> this.plugin.lang().raw(language, key)))) + this.mapSuffix(action);
            }
        }
        // 1.5.6: open:<меню> и job:<профессия> показывают своё название / show their own names
        String own = action == null || !action.contains(":") ? null : switch (Actions.base(action)) {
            case "open" -> this.plugin.extras().customMenus().titleOf(action.substring(action.indexOf(':') + 1).trim());
            case "job" -> this.plugin.extras().jobs().titleOf(action.substring(action.indexOf(':') + 1).trim());
            case "helper" -> this.plugin.extras().helpers().titleOf(action.substring(action.indexOf(':') + 1).trim());
            // «Скупщик: Рыба и море», «Магазин: Еда» / "Buyer: Fish and sea", "Shop: Food"
            case "buyer" -> part("{t:action-buyer}", this.plugin.extras().buyer().titleOf(action.substring(action.indexOf(':') + 1).trim()));
            case "store" -> part("{t:action-store-one}", this.plugin.extras().serverShop().titleOf(action.substring(action.indexOf(':') + 1).trim()));
            default -> null;
        };
        if (own != null) {
            return Text.strip(Text.color(com.igrobar.ibeconomy.extra.Traders.translate(own, key -> this.plugin.lang().raw(language, key)))).trim();
        }
        if (action != null && Actions.base(action).equals("casino") && action.contains(":")) {
            // кнопка игры показывает её название / a game button shows the game's name
            CasinoGame game = this.plugin.extras().casino().game(action.substring(action.indexOf(':') + 1).split(":")[0]);
            if (game != null) {
                return Text.strip(game.name(language)) + this.mapSuffix(action);
            }
        }
        if (action != null && Actions.base(action).equals("shop") && action.contains(":")
                && this.plugin.extras().shop().namedSection(action.substring(action.indexOf(':') + 1).split(":")[0]) != null) {
            // кнопка магазина с именем показывает его название (и карту, если указана) / a named shop button shows its name (and map)
            return this.plugin.extras().shop().holoTitle(action.substring(action.indexOf(':') + 1).split(":")[0], language) + this.mapSuffix(action);
        }
        if (action != null && java.util.Set.of("auction", "dmarket", "quests", "pass", "market", "orders", "achievements", "collections", "contracts", "privat-shop", "lottery").contains(Actions.base(action)) && action.contains(":")) {
            // auction:anarchy → «Аукцион · Анархия» / "Auction · Anarchy"
            String group = this.plugin.service().groups().resolve(action.substring(action.indexOf(':') + 1).trim());
            if (group != null) {
                return this.plugin.lang().raw(language, Actions.titleKey(action)) + " · " + Text.strip(Text.color(this.plugin.groupDisplayName(group)));
            }
        }
        return this.plugin.lang().raw(language, Actions.titleKey(action));
    }

    // ------------------------------------------------------------------ timers

    /**
     * 1.4.5: движение значка зависит только от icon-motion (и общего animations), а не от animation голограммы:
     * можно выключить переливы текста и оставить значок двигаться. / Icon motion depends only on icon-motion (and the
     * global animations), not on the hologram's animation: text effects can be off while the icon still moves.
     */
    private boolean iconMoves(Holo holo, String motion) {
        return this.config.getBoolean("animations", true) && !motion.equals("none");
    }

    private boolean animate(Holo holo) {
        return holo.animation == null ? this.config.getBoolean("animations", true) : holo.animation;
    }

    private int page(Tpl tpl) {
        return tpl.pages().size() <= 1 ? 0 : (int) ((System.currentTimeMillis() / 1000 / tpl.pageSeconds()) % tpl.pages().size());
    }

    private double viewDistance() {
        return Math.max(8, this.config.getInt("view-distance", 48));
    }

    /** Раз в секунду (фон): пересчитать тексты, кто рядом; затем в потоке региона — сущности. / Once a second (background). */
    /** Куда смотрит: player, vertical, сторона света или fixed — по записанному значению. / Where it looks, from the stored value. */
    static String side(String stored) {
        if (stored == null || stored.equalsIgnoreCase("default") || stored.equalsIgnoreCase("player")) {
            return "player";
        }
        if (stored.equalsIgnoreCase("vertical")) {
            return "vertical";
        }
        Float yaw = compassYaw(stored);
        for (String side : List.of("north", "south", "east", "west")) {
            if (yaw != null && Math.abs(((yaw - compassYaw(side)) % 360f + 540f) % 360f - 180f) < 0.5f) {
                return side;
            }
        }
        return "fixed";
    }

    /**
     * «Неподвижно» ровно по стороне света — на градус в сторону (глазу не видно): иначе редактор принял бы его за «на запад» и дальше не переключался.
     * "Still" exactly along the compass — one degree aside (not visible): otherwise the editor took it for "west" and got stuck there.
     */
    private static Float beside(float yaw) {
        for (String side : List.of("north", "south", "east", "west")) {
            if (Math.abs(((yaw - compassYaw(side)) % 360f + 540f) % 360f - 180f) < 1f) {
                return compassYaw(side) + 1f;
            }
        }
        return yaw;
    }

    /** Поворот неподвижной голограммы; null — она поворачивается к игроку. / The yaw of a still hologram; null — it turns to the player. */
    private Float still(Holo holo) {
        if (holo.facing != null) {
            return holo.facing.equals("fixed") ? holo.yaw == null ? 0f : holo.yaw : null;
        }
        Tpl tpl = this.tpl(holo);
        return tpl == null ? null : compassYaw(tpl.facing());
    }

    /**
     * 1.5.6: обратная сторона: Minecraft не рисует текст сзади, поэтому на том же месте стоит вторая такая же голограмма лицом в другую сторону.
     * 1.5.6: the back side: Minecraft draws no text from behind, so a second hologram stands at the same place facing the other way.
     */
    private void backs() {
        List<Holo> all;
        synchronized (this.holos) {
            all = new ArrayList<>(this.holos.values());
        }
        Map<String, Holo> wanted = new HashMap<>();
        for (Holo front : all) {
            Float yaw = front.mirror != null || !Boolean.TRUE.equals(front.twoSided) ? null : this.still(front);
            if (yaw == null) {
                continue;
            }
            ConfigurationSection section = snapshot(front);
            String mirror = section.getValues(false).toString() + front.vars;
            String name = front.name + "#back";
            Holo now = all.stream().filter(one -> one.name.equals(name)).findFirst().orElse(null);
            if (now != null && mirror.equals(now.mirror)) {
                wanted.put(now.id(), now);
                continue;
            }
            Holo back = this.read(name, section, front.location.getWorld());
            back.managed = true;
            back.vars = front.vars; // у надписей жителей / villagers' labels have them
            back.mirror = mirror;
            back.twoSided = null;
            back.facing = "fixed";
            back.yaw = ((yaw + 180f) % 360f + 540f) % 360f - 180f;
            back.icon = "none"; // значок виден с обеих сторон и так / the item is visible from both sides anyway
            back.click = ""; // нажимается лицевая, у неё область на обе стороны / the front one is clicked, its area works from both sides
            wanted.put(back.id(), back);
        }
        for (Holo old : all) {
            if (old.mirror != null && wanted.get(old.id()) != old) {
                this.remove(old);
                synchronized (this.holos) {
                    this.holos.remove(old.id(), old);
                }
            }
        }
        synchronized (this.holos) {
            wanted.forEach(this.holos::putIfAbsent);
        }
    }

    private void second() {
        this.backs();
        List<Holo> list;
        synchronized (this.holos) {
            list = new ArrayList<>(this.holos.values());
        }
        this.cycle.clear();
        long now = System.currentTimeMillis();
        double distance = this.viewDistance();
        for (Holo holo : list) {
            try {
                View view = this.views.computeIfAbsent(holo.id(), id -> new View());
                Tpl tpl = this.tpl(holo);
                List<Player> near = new ArrayList<>();
                for (Player player : Bukkit.getOnlinePlayers()) {
                    Location at = player.getLocation();
                    if (at.getWorld() != null && at.getWorld().equals(holo.location.getWorld()) && at.distanceSquared(holo.location) <= distance * distance) {
                        near.add(player);
                    }
                }
                view.watched = !near.isEmpty();
                int page = this.page(tpl);
                boolean due = view.dirty || page != view.page || now - view.lastRefresh >= tpl.refreshSeconds() * 1000L;
                if (tpl.personal()) {
                    for (Player player : near) {
                        if (due || !view.resolvedFor.containsKey(player.getUniqueId())) {
                            view.resolvedFor.put(player.getUniqueId(), this.build(holo, tpl, player, page));
                        }
                    }
                    view.resolvedFor.keySet().removeIf(uuid -> near.stream().noneMatch(p -> p.getUniqueId().equals(uuid)));
                    view.resolved = view.resolvedFor.isEmpty() ? this.build(holo, tpl, null, page) : view.resolvedFor.values().iterator().next();
                } else if (due && (view.watched || view.resolved == null)) {
                    view.resolved = this.build(holo, tpl, null, page);
                }
                if (due) {
                    view.lastRefresh = now;
                    view.page = page;
                    view.dirty = false;
                }
                List<Player> viewers = near;
                this.plugin.tasks().location(holo.location, () -> this.sync(holo, tpl, view, viewers));
            } catch (RuntimeException exception) {
                this.plugin.getLogger().warning("hologram " + holo.name + ": " + exception.getMessage());
            }
        }
    }

    /** Кадр анимации. / An animation frame. */
    private void frame() {
        this.frame++;
        List<Holo> list;
        synchronized (this.holos) {
            list = new ArrayList<>(this.holos.values());
        }
        for (Holo holo : list) {
            View view = this.views.get(holo.id());
            if (view == null || !view.watched || !this.animate(holo)) {
                continue;
            }
            String resolved = view.resolved;
            if (resolved == null || !HoloAnim.animated(resolved) && view.resolvedFor.values().stream().noneMatch(HoloAnim::animated)) {
                continue;
            }
            this.plugin.tasks().location(holo.location, () -> this.applyText(holo, view));
        }
    }

    private boolean loaded(Location location) {
        return location.getWorld() != null && location.getWorld().isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }

    private String tag(Holo holo, String role) {
        return role.isEmpty() ? holo.id() : holo.id() + "#" + role;
    }

    /** Сущности на месте, позиции, значок, личные копии, текст (поток региона). / Entities, icon, personal copies, text. */
    private void sync(Holo holo, Tpl tpl, View view, List<Player> viewers) {
        if (!this.enabled || !this.loaded(holo.location)) {
            return;
        }
        synchronized (this.holos) {
            if (this.holos.get(holo.id()) != holo) {
                return; // голограмму удалили или заменили / the hologram was deleted or replaced
            }
        }
        if (!tpl.personal() && HoloCare.heal(view.text != null ? view.text : view.rows.isEmpty() ? null : view.rows.get(0), "holo:" + holo.id())) {
            this.entities(view).stream().filter(Entity::isValid).forEach(Entity::remove); // всё заново: текст, предмет, полосы / everything anew: the text, the item, the strips
        }
        String sample = view.resolved == null ? "" : view.resolved;
        HoloBox box = box(holo, tpl);
        String[] lines = Text.strip(Text.color(HoloAnim.render(sample, 0, true))).split("\n", -1);
        // длинные строки переносятся по ширине — считаем и их, чтобы значок не наезжал на текст
        // long lines wrap at the width — count them too, so the icon does not cover the text
        int widthPx = Math.max(40, holo.width != null ? holo.width : tpl.width());
        int wrapped = 0;
        int longest = 1;
        for (String line : lines) {
            int px = (int) Math.ceil(line.length() * 6.2);
            wrapped += Math.max(1, (px + widthPx - 1) / widthPx);
            longest = Math.max(longest, Math.min(line.length(), widthPx / 6));
        }
        view.lines = Math.max(1, wrapped);
        view.chars = longest;
        if (box.active()) {
            // рамка: строк ровно столько, сколько после раскладки / the box: exactly the laid-out line count
            String laid = box.layout(Text.color(HoloAnim.render(sample, 0, true)), widthPx);
            view.lines = HoloBox.count(laid);
            view.chars = Math.max(1, HoloBox.widest(laid) / 6);
        }
        float scale = (float) (holo.scale != null ? holo.scale : tpl.scale());
        float height = view.lines * LINE * scale + 0.1f;
        String mode = mode(holo, tpl);
        if (mode.equals("lines")) {
            // каждая строка — своя сущность со своим фоном / every line is its own entity with its own background
            if (view.text != null && view.text.isValid()) {
                view.text.remove();
            }
            view.text = null;
            this.removePanel(view);
            List<String> rows = this.rowTexts(holo, tpl, sample, 0, true);
            float stride = (float) (LINE * Math.max(1.1, 1 + spacing(holo, tpl)) * scale); // фон строки выше неё на точку: ближе они заходят друг на друга тёмной линией / a line's background is a pixel higher than it: closer they overlap with a dark line
            while (view.rows.size() > rows.size()) {
                TextDisplay extra = view.rows.remove(view.rows.size() - 1);
                if (extra.isValid()) {
                    extra.remove();
                }
            }
            for (int i = 0; i < rows.size(); i++) {
                TextDisplay row = i < view.rows.size() ? view.rows.get(i) : null;
                if (row == null || !row.isValid()) {
                    row = this.spawnText(holo, tpl, this.tag(holo, "r" + i), scale, false);
                    row.setLineWidth(4000); // свои переносы уже сделаны / own wrapping is done already
                    if (i < view.rows.size()) {
                        view.rows.set(i, row);
                    } else {
                        view.rows.add(row);
                    }
                }
                // сверху вниз: первая строка выше всех / top down: the first line is the highest
                DisplayUtil.transformY(row, (rows.size() - 1 - i) * stride, scale, scale);
            }
            view.rowsApplied.clear();
            height = rows.size() * stride + 0.1f;
        } else {
            this.removeRows(view);
        }
        if (mode.equals("lines")) {
            // ничего — строки уже на месте / nothing — the lines are in place
        } else if (tpl.personal()) {
            if (view.text != null && view.text.isValid()) {
                view.text.remove();
            }
            view.text = null;
            for (Player player : viewers) {
                TextDisplay copy = view.personal.get(player.getUniqueId());
                if (copy == null || !copy.isValid()) {
                    copy = this.spawnText(holo, tpl, this.tag(holo, "p"), scale, true);
                    player.showEntity(this.plugin, copy);
                    view.personal.put(player.getUniqueId(), copy);
                    view.appliedFor.remove(player.getUniqueId());
                }
            }
            for (Map.Entry<UUID, TextDisplay> entry : new ArrayList<>(view.personal.entrySet())) {
                if (viewers.stream().noneMatch(p -> p.getUniqueId().equals(entry.getKey()))) {
                    if (entry.getValue().isValid()) {
                        entry.getValue().remove();
                    }
                    view.personal.remove(entry.getKey());
                    view.appliedFor.remove(entry.getKey());
                }
            }
        } else if (view.text == null || !view.text.isValid()) {
            view.text = this.find(holo.location, this.tag(holo, ""), TextDisplay.class);
            if (view.text == null) {
                view.text = this.spawnText(holo, tpl, this.tag(holo, ""), scale, false);
            }
            view.applied = null;
        }
        boolean fraction = box.topFraction() > 0.001 || box.bottomFraction() > 0.001;
        if (!mode.equals("lines") && !tpl.personal() && fraction) {
            if (view.panel == null || !view.panel.isValid()) {
                view.panel = this.spawnText(holo, tpl, this.tag(holo, "bg"), scale, false);
                view.panelApplied = null;
            }
            stretch(view.panel, view.lines, box, scale);
            height += (float) (LINE * scale * box.topFraction());
        } else {
            this.removePanel(view);
        }
        if (view.text != null && view.text.isValid()) {
            this.paint(holo, tpl, view.text, view.panel != null);
        }
        if (tpl.personal() && !mode.equals("lines") && fraction) {
            for (Player player : viewers) {
                TextDisplay panel = view.panelFor.get(player.getUniqueId());
                if (panel == null || !panel.isValid()) {
                    panel = this.spawnText(holo, tpl, this.tag(holo, "pbg"), scale, true);
                    player.showEntity(this.plugin, panel);
                    view.panelFor.put(player.getUniqueId(), panel);
                    view.panelAppliedFor.remove(player.getUniqueId());
                }
                stretch(panel, view.lines, box, scale);
            }
            this.removePersonalPanels(view, viewers);
            height += (float) (LINE * scale * box.topFraction());
        } else {
            this.removePersonalPanels(view, null);
        }
        view.personal.forEach((uuid, copy) -> {
            if (copy.isValid()) {
                this.paint(holo, tpl, copy, view.panelFor.containsKey(uuid));
            }
        });
        if (view.text != null && view.text.isValid()) {
            HoloCare.uncover(view.text);
        }
        if (view.panel != null) {
            HoloCare.uncover(view.panel);
        }
        view.panelFor.values().stream().filter(TextDisplay::isValid).forEach(HoloCare::uncover);
        view.rows.stream().filter(TextDisplay::isValid).forEach(HoloCare::uncover);
        view.personal.values().stream().filter(TextDisplay::isValid).forEach(HoloCare::uncover);
        this.syncIcon(holo, tpl, view, scale, height, viewers);
        this.syncHitbox(holo, tpl, view, scale, height);
        this.applyText(holo, view);
    }

    /** Строки для режима lines: свой перенос и боковой отступ у каждой. / Lines for the lines mode: own wrap and side padding. */
    private List<String> rowTexts(Holo holo, Tpl tpl, String resolved, long frame, boolean still) {
        HoloBox side = new HoloBox(0, 0, Math.max(1, box(holo, tpl).padding()), 0, 0);
        List<String> out = new ArrayList<>();
        for (String line : Text.color(HoloAnim.render(resolved, frame, still)).split("\n", -1)) {
            if (Text.strip(line).isBlank()) {
                continue; // пустая строка — без полосы фона / an empty line — no background strip
            }
            out.addAll(List.of(side.layout(line, wrapWidth(holo, tpl)).split("\n", -1)));
        }
        return out;
    }

    /**
     * Дробный отступ сверху и снизу (0.5 строки): один общий фон за текстом, растянутый на всю высоту вместе с отступами. Отдельные полосы над и под текстом
     * заходили на его фон, и на стыке была видна тёмная линия. Фон — тот же текст, только невидимый, поэтому ширина всегда та же.
     * Fractional top and bottom padding (0.5 of a line): one background behind the text, stretched to the whole height with the padding. Separate strips above and
     * below overlapped the text's background, and a dark line was seen at the joint. The background is the same text, only invisible, so the width is always the same.
     */
    private static void stretch(TextDisplay panel, int lines, HoloBox box, float scale) {
        panel.setTextOpacity((byte) 5); // меньше 26 — клиент не рисует буквы, а фон рисует / below 26 the client doesn't draw letters but draws the background
        DisplayUtil.transformY(panel, (float) (-LINE * scale * box.bottomFraction()), -0.01f, scale, scale * stretched(lines, box.topFraction() + box.bottomFraction()));
    }

    /** Во сколько раз растянуть фон: у клиента строка — 10 точек и ещё одна на весь фон. / How much to stretch: a line is 10 pixels in the client plus one for the whole background. */
    static float stretched(int lines, double extra) {
        double own = lines * 10 + 1;
        return (float) ((own + extra * 10) / own);
    }

    /** Свой фон текста или прозрачный, когда за ним общий. / The text's own background, or a clear one when the common one is behind. */
    private void paint(Holo holo, Tpl tpl, TextDisplay text, boolean clear) {
        String background = holo.background != null ? holo.background : tpl.background();
        if (clear || mode(holo, tpl).equals("none")) {
            background = "none";
        }
        boolean common = background == null || background.equalsIgnoreCase("default");
        if (text.isDefaultBackground() != common) {
            text.setDefaultBackground(common);
        }
        if (!common) {
            Color color = argb(background);
            if (!color.equals(text.getBackgroundColor())) {
                text.setBackgroundColor(color);
            }
        }
    }

    /** Убрать личный фон ушедших игроков (null — всех). / Remove the personal background of players who left (null — all). */
    private void removePersonalPanels(View view, List<Player> keep) {
        for (Map.Entry<UUID, TextDisplay> entry : new ArrayList<>(view.panelFor.entrySet())) {
            if (keep == null || keep.stream().noneMatch(p -> p.getUniqueId().equals(entry.getKey()))) {
                if (entry.getValue().isValid()) {
                    entry.getValue().remove();
                }
                view.panelFor.remove(entry.getKey());
                view.panelAppliedFor.remove(entry.getKey());
            }
        }
    }

    private void removePanel(View view) {
        if (view.panel != null && view.panel.isValid()) {
            view.panel.remove();
        }
        view.panel = null;
        view.panelApplied = null;
    }

    private void removeRows(View view) {
        for (TextDisplay row : view.rows) {
            if (row.isValid()) {
                row.remove();
            }
        }
        view.rows.clear();
        view.rowsApplied.clear();
    }

    private TextDisplay spawnText(Holo holo, Tpl tpl, String tag, float scale, boolean hidden) {
        return holo.location.getWorld().spawn(holo.location, TextDisplay.class, spawned -> {
            if (hidden) {
                spawned.setVisibleByDefault(false); // личная: видит только свой игрок / personal: only its player sees it
            }
            spawned.setPersistent(false); // не сохраняется в мир, создаётся заново / not saved to the world, respawned
            String facing = holo.facing != null ? holo.facing : "player";
            Float yaw = holo.yaw;
            if (holo.facing == null) {
                // поворот из шаблона: player, vertical, north/south/east/west или градусы / facing from the template
                facing = tpl.facing();
                yaw = compassYaw(facing);
                if (yaw != null) {
                    facing = "fixed";
                }
            }
            if (facing.equals("fixed")) {
                spawned.setBillboard(Display.Billboard.FIXED); // стоит как поставили / stays as placed
                spawned.setRotation(yaw == null ? 0f : yaw, 0f);
            } else {
                spawned.setBillboard(facing.equals("vertical") ? Display.Billboard.VERTICAL : Display.Billboard.CENTER);
            }
            spawned.setAlignment(TextDisplay.TextAlignment.CENTER);
            spawned.setShadowed(true);
            spawned.setSeeThrough(false);
            HoloBox frameBox = box(holo, tpl);
            spawned.setLineWidth(frameBox.active() ? frameBox.lineWidth(wrapWidth(holo, tpl)) : wrapWidth(holo, tpl));
            this.paint(holo, tpl, spawned, false);
            if (Math.abs(scale - 1f) > 0.001f) {
                DisplayUtil.transform(spawned, 0f, 0f, scale);
            }
            spawned.setText(" ");
            spawned.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, tag);
        });
    }

    static Color argb(String value) {
        String hex = value.trim();
        if (hex.equalsIgnoreCase("none") || hex.equalsIgnoreCase("transparent")) {
            return Color.fromARGB(0, 0, 0, 0);
        }
        try {
            if (hex.startsWith("#")) {
                hex = hex.substring(1);
            }
            long number = Long.parseLong(hex, 16);
            if (hex.length() <= 6) {
                number |= 0x80000000L;
            }
            return Color.fromARGB((int) (number >> 24 & 0xFF), (int) (number >> 16 & 0xFF), (int) (number >> 8 & 0xFF), (int) (number & 0xFF));
        } catch (NumberFormatException exception) {
            return Color.fromARGB(0x40, 0, 0, 0);
        }
    }

    private Material iconOf(Holo holo, Tpl tpl) {
        String icon = holo.icon != null ? holo.icon : tpl.icon();
        if (icon == null || icon.isBlank() || icon.equalsIgnoreCase("none")) {
            return null;
        }
        if (icon.equalsIgnoreCase("auto")) {
            if (tpl.id().startsWith("clans-")) {
                // 1.5.2: значок клана, который сейчас первый / the icon of the clan in first place
                String kind = tpl.id().substring("clans-".length()).equals("top") ? "level" : tpl.id().substring("clans-".length());
                return this.plugin.extras().clanSystem().topIcon(kind, this.clanGroup(holo, kind));
            }
            return Actions.icon(holo.arg);
        }
        Material material = Material.matchMaterial(icon.trim());
        return material == null || material.isAir() ? null : material;
    }

    static boolean centered(Material material) {
        String name = material.name();
        return name.equals("SHIELD") || name.equals("BOW") || name.equals("CROSSBOW") || name.equals("TRIDENT") || name.equals("SPYGLASS")
                || name.equals("FISHING_ROD") || name.equals("MACE");
    }

    private void syncIcon(Holo holo, Tpl tpl, View view, float scale, float height, List<Player> viewers) {
        Material material = this.iconOf(holo, tpl);
        if (material == Material.PLAYER_HEAD && tpl.personal()) {
            // 1.4.5: каждый игрок видит над голограммой свою голову / every player sees their own head above the hologram
            if (view.icon != null && view.icon.isValid()) {
                view.icon.remove();
            }
            view.icon = null;
            this.syncHeads(holo, tpl, view, scale, height, viewers);
            return;
        }
        this.removeHeads(view, null);
        if (material == null) {
            if (view.icon != null && view.icon.isValid()) {
                view.icon.remove();
            }
            view.icon = null;
            return;
        }
        // icon-offset: выше (+) или ниже (-) в блоках / higher (+) or lower (-) in blocks
        double lift = holo.iconOffset != null ? holo.iconOffset : tpl.iconOffset();
        Location at = holo.location.clone().add(0, height + 0.55 * scale + lift, 0);
        if (view.icon == null || !view.icon.isValid()) {
            view.icon = this.find(holo.location, this.tag(holo, "icon"), ItemDisplay.class, 8);
        }
        if (view.icon == null || !view.icon.isValid()) {
            view.icon = holo.location.getWorld().spawn(at, ItemDisplay.class, spawned -> {
                spawned.setPersistent(false);
                spawned.setBillboard(Display.Billboard.FIXED);
                if (centered(material)) {
                    // щит, лук, трезубец: модель «в руке» смещена — рисуем как в рамке, по центру
                    // shield, bow, trident: the in-hand model is offset — draw it like in a frame, centered
                    spawned.setItemDisplayTransform(ItemDisplay.ItemDisplayTransform.FIXED);
                }
                spawned.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, this.tag(holo, "icon"));
            });
        }
        ItemDisplay icon = view.icon;
        if (icon.getItemStack() == null || icon.getItemStack().getType() != material) {
            icon.setItemStack(new ItemStack(material));
            icon.setItemDisplayTransform(centered(material) ? ItemDisplay.ItemDisplayTransform.FIXED : ItemDisplay.ItemDisplayTransform.NONE);
        }
        if (icon.getLocation().distanceSquared(at) > 0.01) {
            icon.teleport(at);
        }
        String motion = (holo.motion != null ? holo.motion : tpl.motion()).toLowerCase(Locale.ROOT);
        boolean move = this.iconMoves(holo, motion);
        float size = (centered(material) ? 1.3f : 0.7f) * scale;
        int step = view.motionStep++;
        float angle = 0f;
        float offset = 0f;
        if (move) {
            switch (motion) {
                case "spin" -> angle = (float) (step % 4 * Math.PI / 2);
                case "bob" -> {
                    offset = step % 2 == 0 ? 0.12f : -0.02f;
                    angle = (float) (step % 8 * Math.PI / 4) * 0.25f;
                }
                case "swing" -> angle = step % 2 == 0 ? 0.6f : -0.6f;
                default -> {
                }
            }
            icon.setInterpolationDelay(0);
            icon.setInterpolationDuration(20);
        }
        DisplayUtil.transform(icon, offset, angle, size);
    }

    /** Личные головы: своя голова у каждого игрока рядом, видит только он. / Personal heads: only the owner sees their head. */
    private void syncHeads(Holo holo, Tpl tpl, View view, float scale, float height, List<Player> viewers) {
        double lift = holo.iconOffset != null ? holo.iconOffset : tpl.iconOffset();
        Location at = holo.location.clone().add(0, height + 0.55 * scale + lift, 0);
        String motion = (holo.motion != null ? holo.motion : tpl.motion()).toLowerCase(Locale.ROOT);
        boolean move = this.iconMoves(holo, motion);
        int step = view.motionStep++;
        float angle = 0f;
        float offset = 0f;
        if (move) {
            switch (motion) {
                case "spin" -> angle = (float) (step % 4 * Math.PI / 2);
                case "bob" -> {
                    offset = step % 2 == 0 ? 0.12f : -0.02f;
                    angle = (float) (step % 8 * Math.PI / 4) * 0.25f;
                }
                case "swing" -> angle = step % 2 == 0 ? 0.6f : -0.6f;
                default -> {
                }
            }
        }
        for (Player player : viewers) {
            ItemDisplay head = view.heads.get(player.getUniqueId());
            if (head == null || !head.isValid()) {
                ItemStack skull = new ItemStack(Material.PLAYER_HEAD);
                if (skull.getItemMeta() instanceof org.bukkit.inventory.meta.SkullMeta meta) {
                    try {
                        // профиль игрока в сети уже со скином (и на оффлайн-сервере со SkinsRestorer/CMI)
                        // the online player's profile already carries the skin (also on offline servers with SkinsRestorer/CMI)
                        meta.setOwnerProfile(player.getPlayerProfile());
                    } catch (Throwable old) {
                        meta.setOwningPlayer(player);
                    }
                    skull.setItemMeta(meta);
                }
                head = holo.location.getWorld().spawn(at, ItemDisplay.class, spawned -> {
                    spawned.setPersistent(false);
                    spawned.setVisibleByDefault(false);
                    spawned.setBillboard(Display.Billboard.FIXED);
                    spawned.setItemStack(skull);
                    spawned.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, this.tag(holo, "head"));
                });
                player.showEntity(this.plugin, head);
                view.heads.put(player.getUniqueId(), head);
            }
            if (head.getLocation().distanceSquared(at) > 0.01) {
                head.teleport(at);
            }
            if (move) {
                head.setInterpolationDelay(0);
                head.setInterpolationDuration(20);
            }
            DisplayUtil.transform(head, offset, angle, 0.7f * scale);
        }
        this.removeHeads(view, viewers);
    }

    /** Убрать головы ушедших (null — все). / Remove the heads of players who left (null — all). */
    private void removeHeads(View view, List<Player> keep) {
        for (Map.Entry<UUID, ItemDisplay> entry : new ArrayList<>(view.heads.entrySet())) {
            if (keep == null || keep.stream().noneMatch(p -> p.getUniqueId().equals(entry.getKey()))) {
                if (entry.getValue().isValid()) {
                    entry.getValue().remove();
                }
                view.heads.remove(entry.getKey());
            }
        }
    }

    /**
     * 1.5.3: в первых сборках clan-wars открывала меню клана, а clans-fame — топ. Меняются только нетронутые строки.
     * 1.5.3: early builds opened the clan menu from clan-wars and the top from clans-fame. Only untouched lines change.
     */
    private static void fixClanClicks(File file, IBEconomy plugin) {
        if (!file.isFile()) {
            return;
        }
        try {
            String before = java.nio.file.Files.readString(file.toPath(), StandardCharsets.UTF_8);
            String text = before;
            for (String[] one : new String[][] {{"clan-wars", "clan", "clan:wars", "ht-click-wars"}, {"clans-fame", "clantop:level", "clan:fame", "ht-click-fame"}}) {
                java.util.regex.Matcher block = java.util.regex.Pattern.compile("(?m)^  " + one[0] + ":[ \\t]*\\R(?:(?:    .*|[ \\t]*)(?:\\R|\\z))+").matcher(text);
                if (block.find() && block.group().contains("    click: \"" + one[1] + "\"")) {
                    text = text.substring(0, block.start()) + block.group().replace("    click: \"" + one[1] + "\"", "    click: \"" + one[2] + "\"")
                            .replace("{t:ht-click-clan}", "{t:" + one[3] + "}") + text.substring(block.end());
                }
            }
            if (!text.equals(before)) {
                java.nio.file.Files.writeString(file.toPath(), text, StandardCharsets.UTF_8);
            }
        } catch (IOException exception) {
            plugin.getLogger().warning("holograms-templates.yml: " + exception.getMessage());
        }
    }

    /** Что сделает клик по голограмме; null — не кликается. / What a click on the hologram does; null — not clickable. */
    /** 1.5.6: меняет ли карта голограммы то, что открывает кнопка; банк, продажа, работы — всегда карта игрока. / Whether a hologram's map matters for a button. */
    static boolean mapMatters(String action) {
        return Actions.withMap(action, "map") != null || java.util.Set.of("top", "halloffame", "lottery", "clantop").contains(Actions.base(action));
    }

    String clickOf(Holo holo, Tpl tpl) {
        String click = holo.click != null ? holo.click : tpl.click();
        if (tpl.needs().equals("action") && (click == null || click.isBlank())) {
            click = holo.arg;
        }
        boolean clickable = click != null && !click.isBlank() && this.config.getBoolean("clicks", true);
        if (clickable && !click.contains(":")) {
            // клик знает карту и валюту голограммы: топ анархии на хабе открывает топ анархии
            // the click knows the hologram's map and currency: the Anarchy top in the hub opens the Anarchy top
            String base = Actions.base(click);
            if (base.equals("top") || base.equals("halloffame")) {
                Currency currency = this.currencyOf(holo);
                String group = this.groupOf(holo, currency);
                click = base.equals("top") ? "top:" + currency.id() + ":" + group : "halloffame:" + group;
            } else if (base.equals("goals") && tpl.needs().equals("goal") && holo.arg != null && !holo.arg.isBlank()) {
                click = "goals:" + holo.arg;
            }
        }
        // казино с картой: играют за карту голограммы, даже в хабе / a casino with a map plays for the hologram's map, even in the hub
        // донат-магазин с картой: магазин этой карты / a donation shop with a map: that map's shop
        if (clickable && Actions.base(click).equals("shop") && !click.contains(":") && holo.arg != null && !holo.arg.isBlank()) {
            click = "shop:" + holo.arg; // магазин с именем (/ibholo create shop vip) / a named shop
        } else if (clickable && Actions.base(click).equals("shop") && !click.contains(":") && holo.map != null && !holo.map.isBlank()) {
            click = "shop:" + holo.map;
        }
        // аукцион, задания, пропуск с картой: меню этой карты, даже в хабе / with a map: that map's menu, even in the hub
        // 1.5.0: биржа и заявки на хабе без карты — та карта, чьи цены видны / the market and orders in the hub without a map — the map shown
        if (clickable && (click.equalsIgnoreCase("market") || click.equalsIgnoreCase("orders"))) {
            String shown = this.shownMap(holo, click.equalsIgnoreCase("market"));
            click = shown == null ? click : click + ":" + shown;
        }
        MapFeature own = clickable && !click.contains(":") ? this.mapFeature(click) : null;
        if (own != null) {
            String shown = this.shownMap(holo, own); // 1.5.1: в хабе — меню той карты, что на голограмме / in the hub — the shown map's menu
            click = shown == null ? click : click + ":" + shown;
        }
        if (clickable && java.util.Set.of("lottery", "auction", "dmarket", "topkills", "toponline", "quests", "pass").contains(Actions.base(click)) && !click.contains(":")
                && holo.map != null && !holo.map.isBlank()) {
            click = Actions.base(click) + ":" + holo.map;
        }
        // 1.5.6: toponline:week, topkills:day — тот же период и карта голограммы / the same period and the hologram's map
        if (clickable && click.matches("(?i)(topkills|toponline):(day|week|wipe|all)") && holo.map != null && !holo.map.isBlank()) {
            click += ":" + holo.map;
        }
        // магазин с картой голограммы: shop → shop:<карта>, shop:Igrobar → shop:Igrobar:<карта> (магазин без своей map:)
        // a shop with the hologram's map: shop → shop:<map>, shop:Igrobar → shop:Igrobar:<map> (a shop without its own map:)
        if (clickable && Actions.base(click).equals("shop") && holo.map != null && !holo.map.isBlank()) {
            String rest = click.contains(":") ? click.substring(click.indexOf(':') + 1).trim() : "";
            if (rest.isEmpty()) {
                click = "shop:" + holo.map;
            } else if (!rest.contains(":") && this.plugin.extras().shop().namedSection(rest) != null
                    && this.plugin.extras().shop().namedSection(rest).getString("map", "").isBlank()) {
                click = "shop:" + rest + ":" + holo.map;
            }
        }
        if (clickable && Actions.base(click).equals("casino") && holo.map != null && !holo.map.isBlank()) {
            String rest = click.contains(":") ? click.substring(click.indexOf(':') + 1).trim() : "";
            if (!rest.contains(":")) {
                click = "casino:" + (rest.isEmpty() ? "menu" : rest) + ":" + holo.map;
            }
        }
        // 1.5.6: кейс и магазин приватов — тоже за карту голограммы / a case and the private shop — for the hologram's map too
        if (clickable && holo.map != null && !holo.map.isBlank() && !this.plugin.service().groups().server(holo.map)
                && (click.matches("(?i)case:[^:]+") || click.equalsIgnoreCase("privat-shop"))) {
            click = Actions.withMap(click, holo.map);
        }
        // 1.5.3: топ и зал славы кланов — той карты, что на голограмме / the clan top and hall of fame of the shown map
        if (clickable && click.matches("(?i)clantop:(money|kills|wins)")) {
            click += ":" + this.clanGroup(holo, click.substring(click.indexOf(':') + 1).toLowerCase(Locale.ROOT));
        } else if (clickable && click.equalsIgnoreCase("clan:fame") && holo.map != null && !holo.map.isBlank()) {
            click += ":" + holo.map;
        }
        return clickable ? click : null;
    }

    private void syncHitbox(Holo holo, Tpl tpl, View view, float scale, float height) {
        String click = this.clickOf(holo, tpl);
        if (click == null) {
            if (view.hitbox != null && view.hitbox.isValid()) {
                view.hitbox.remove();
            }
            view.hitbox = null;
            return;
        }
        HoloBox clickBox = box(holo, tpl);
        float width = clickBox.active()
                ? Math.max(1.2f, view.chars * 6 / 40f * scale) // рамка: по ширине фона / the box: the background width
                : Math.max(1.2f, Math.min((holo.width != null ? holo.width : tpl.width()) / 40f, view.chars * 0.15f) * scale);
        if (view.hitbox == null || !view.hitbox.isValid()) {
            view.hitbox = this.find(holo.location, this.tag(holo, "click"), Interaction.class);
        }
        if (view.hitbox == null || !view.hitbox.isValid()) {
            view.hitbox = holo.location.getWorld().spawn(holo.location, Interaction.class, spawned -> {
                spawned.setPersistent(false);
                spawned.setResponsive(true);
                spawned.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, this.tag(holo, "click"));
            });
        }
        view.hitbox.getPersistentDataContainer().set(this.clickKey, PersistentDataType.STRING, click);
        if (Math.abs(view.hitbox.getInteractionWidth() - width) > 0.05f) {
            view.hitbox.setInteractionWidth(width);
        }
        if (Math.abs(view.hitbox.getInteractionHeight() - height) > 0.05f) {
            view.hitbox.setInteractionHeight(height);
        }
    }

    /** Показать текущий кадр (поток региона). / Show the current frame (region thread). */
    private void applyText(Holo holo, View view) {
        boolean still = !this.animate(holo);
        long frame = this.frame;
        Tpl tpl = this.tpl(holo);
        HoloBox box = box(holo, tpl);
        int wrap = wrapWidth(holo, tpl);
        if (!view.rows.isEmpty() && view.resolved != null) {
            List<String> rows = this.rowTexts(holo, tpl, view.resolved, frame, still);
            if (rows.size() != view.rows.size()) {
                view.dirty = true; // число строк поменялось — пересоберёт sync / the line count changed — sync rebuilds
            }
            for (int i = 0; i < Math.min(rows.size(), view.rows.size()); i++) {
                TextDisplay row = view.rows.get(i);
                String text = rows.get(i);
                if (row.isValid() && (i >= view.rowsApplied.size() || !text.equals(view.rowsApplied.get(i)))) {
                    row.setText(text);
                    while (view.rowsApplied.size() <= i) {
                        view.rowsApplied.add("");
                    }
                    view.rowsApplied.set(i, text);
                }
            }
        }
        if (view.text != null && view.text.isValid() && view.resolved != null) {
            String text = box.layout(Text.color(HoloAnim.render(view.resolved, frame, still)), wrap);
            if (!text.equals(view.applied)) {
                view.text.setText(text);
                view.applied = text;
            }
            if (view.panel != null && view.panel.isValid() && !text.equals(view.panelApplied)) {
                view.panel.setText(text);
                view.panelApplied = text;
            }
        }
        for (Map.Entry<UUID, TextDisplay> entry : view.personal.entrySet()) {
            String resolved = view.resolvedFor.get(entry.getKey());
            if (resolved == null || !entry.getValue().isValid()) {
                continue;
            }
            String text = box.layout(Text.color(HoloAnim.render(resolved, frame, still)), wrap);
            if (!text.equals(view.appliedFor.get(entry.getKey()))) {
                entry.getValue().setText(text);
                view.appliedFor.put(entry.getKey(), text);
            }
            TextDisplay panel = view.panelFor.get(entry.getKey());
            if (panel != null && panel.isValid() && !text.equals(view.panelAppliedFor.get(entry.getKey()))) {
                panel.setText(text);
                view.panelAppliedFor.put(entry.getKey(), text);
            }
        }
    }

    private <T extends Entity> T find(Location location, String tag, Class<T> type) {
        return this.find(location, tag, type, 2.5);
    }

    /** Найти свою сущность рядом; лишние копии убрать. / Find our entity nearby; extra copies are removed. */
    private <T extends Entity> T find(Location location, String tag, Class<T> type, double radius) {
        T found = null;
        for (Entity entity : location.getWorld().getNearbyEntities(location, radius, radius, radius)) {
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

    /** Убрать все сущности голограммы. / Remove all of a hologram's entities. */
    private void remove(Holo holo) {
        View view = this.views.remove(holo.id());
        Location location = holo.location;
        this.plugin.tasks().location(location, () -> {
            if (view != null) {
                for (Entity entity : this.entities(view)) {
                    if (entity.isValid()) {
                        entity.remove();
                    }
                }
            }
            if (this.loaded(location)) {
                for (Entity entity : location.getWorld().getNearbyEntities(location, 8, 8, 8)) {
                    String tag = entity.getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
                    if (tag != null && (tag.equals(holo.id()) || tag.startsWith(holo.id() + "#"))) {
                        entity.remove();
                    }
                }
            }
        });
    }

    private List<Entity> entities(View view) {
        List<Entity> list = new ArrayList<>();
        if (view.text != null) {
            list.add(view.text);
        }
        if (view.icon != null) {
            list.add(view.icon);
        }
        if (view.hitbox != null) {
            list.add(view.hitbox);
        }
        list.addAll(view.rows);
        list.addAll(view.panelFor.values());
        if (view.panel != null) {
            list.add(view.panel);
        }
        list.addAll(view.personal.values());
        list.addAll(view.heads.values());
        return list;
    }

    private void removeAll() {
        List<Holo> list;
        synchronized (this.holos) {
            list = new ArrayList<>(this.holos.values());
        }
        for (Holo holo : list) {
            this.remove(holo);
        }
        this.views.clear();
    }

    /** При выключении плагина. / On plugin disable. */
    public void shutdown() {
        if (this.secondTask != null) {
            this.secondTask.cancel();
        }
        if (this.frameTask != null) {
            this.frameTask.cancel();
        }
        if (Tasks.isFolia()) {
            return; // на Folia сущности без сохранения исчезнут сами / non-persistent entities vanish by themselves
        }
        for (View view : this.views.values()) {
            for (Entity entity : this.entities(view)) {
                try {
                    if (entity.isValid()) {
                        entity.remove();
                    }
                } catch (RuntimeException ignored) {
                    // мир уже выгружен / the world is already unloaded
                }
            }
        }
        this.views.clear();
    }

    /** Убрать сущности удалённых голограмм и лишние копии. / Remove entities of deleted holograms and extra copies. */
    @EventHandler
    public void onEntitiesLoad(org.bukkit.event.world.EntitiesLoadEvent event) {
        for (Entity entity : event.getEntities()) {
            String tag = entity.getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
            if (tag == null) {
                continue;
            }
            String id = tag.contains("#") ? tag.substring(0, tag.indexOf('#')) : tag;
            View view = this.views.get(id);
            boolean known;
            synchronized (this.holos) {
                known = this.holos.containsKey(id);
            }
            boolean tracked = view != null && this.entities(view).contains(entity);
            if (!this.enabled || !known || !tracked) {
                entity.remove();
            }
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        this.lastClick.remove(uuid);
        for (Map.Entry<String, View> entry : this.views.entrySet()) {
            TextDisplay copy = entry.getValue().personal.remove(uuid);
            ItemDisplay head = entry.getValue().heads.remove(uuid);
            if (head != null) {
                this.plugin.tasks().location(head.getLocation(), () -> {
                    if (head.isValid()) {
                        head.remove();
                    }
                });
            }
            entry.getValue().resolvedFor.remove(uuid);
            entry.getValue().panelAppliedFor.remove(uuid);
            for (TextDisplay gone : new TextDisplay[] {copy, entry.getValue().panelFor.remove(uuid)}) {
                if (gone != null) {
                    this.plugin.tasks().location(gone.getLocation(), () -> {
                        if (gone.isValid()) {
                            gone.remove();
                        }
                    });
                }
            }
        }
    }

    /** Клик по голограмме. / A click on a hologram. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onClick(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof Interaction hitbox)) {
            return;
        }
        String action = hitbox.getPersistentDataContainer().get(this.clickKey, PersistentDataType.STRING);
        if (action == null) {
            return;
        }
        event.setCancelled(true);
        Player player = event.getPlayer();
        if (this.plugin.extras().quickEdit().open(player)) {
            return; // Shift+клик админа — карточка редактора / an admin's Shift+click — the editor card
        }
        long now = System.currentTimeMillis();
        Long last = this.lastClick.get(player.getUniqueId());
        if (last != null && now - last < Math.max(200, this.config.getInt("click-cooldown-ms", 600))) {
            return;
        }
        this.lastClick.put(player.getUniqueId(), now);
        try {
            player.playSound(player.getLocation(), org.bukkit.Sound.UI_BUTTON_CLICK, 0.6f, 1.4f);
        } catch (RuntimeException ignored) {
            // нет звука / no sound
        }
        if (!Actions.run(this.plugin, player, action)) {
            this.send(player, "holo-click-unknown", "%action%", action);
        }
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        Holograms feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("ibholo"), this.commandAliases(List.of("ibhologram")), "ibeconomy.holo") {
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

    private List<String> names() {
        synchronized (this.holos) {
            List<String> names = new ArrayList<>();
            this.holos.values().stream().filter(holo -> !holo.managed).forEach(holo -> names.add(holo.name));
            return names;
        }
    }

    List<String> argOptions(String needs) {
        return this.argOptions(needs, "");
    }

    private List<String> argOptions(String needs, String typed) {
        return switch (needs) {
            case "mine" -> this.plugin.extras().mines().names();
            case "goal" -> this.plugin.extras().serverGoals().ids();
            case "map" -> this.mapNames();
            case "action" -> Actions.complete(this.plugin, typed);
            case "time" -> List.of("20:00", "+1h", "+30m", LocalDate.now().plusDays(1) + " 18:00");
            case "text" -> List.of("<title>");
            default -> {
                List<String> options = new ArrayList<>(this.mapNames());
                this.plugin.service().currencyManager().all().forEach(currency -> options.add(currency.id()));
                yield options;
            }
        };
    }

    public List<String> complete(String[] args) {
        if (args.length == 1) {
            return List.of("create", "templates", "set", "text", "move", "delete", "list", "menu", "refresh");
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        if (action.equals("create")) {
            List<String> ids = this.templateIds();
            if (args.length == 2) {
                return ids;
            }
            String first = args[1].toLowerCase(Locale.ROOT);
            if (args.length == 3 && !ids.contains(first)) {
                return ids;
            }
            String template = ids.contains(first) && !(args.length > 2 && ids.contains(args[2].toLowerCase(Locale.ROOT))) ? first : args[2].toLowerCase(Locale.ROOT);
            Tpl tpl;
            synchronized (this.templates) {
                tpl = this.templates.get(template);
            }
            if (tpl != null && tpl.id().equals("shop")) {
                List<String> options = new ArrayList<>(this.mapNames());
                options.addAll(this.plugin.extras().shop().namedShops(null)); // магазины с именем / named shops
                return options;
            }
            List<String> hints = tpl == null ? List.of() : this.argOptions(tpl.needs(), args[args.length - 1]);
            if (tpl != null && (serverWide(tpl) || tpl.id().equals("halloffame"))) {
                hints = new ArrayList<>(hints);
                hints.add("all"); // весь сервер / the whole server
            }
            return hints;
        }
        if (args.length == 2) {
            return this.names();
        }
        if (action.equals("text")) {
            return args.length == 3 ? List.of("add", "set", "remove", "clear", "title") : List.of();
        }
        if (action.equals("set")) {
            if (args.length == 3) {
                return List.of("template", "arg", "map", "currency", "size", "animation", "scale", "background", "icon", "motion", "click",
                        "width", "box-width", "box-rows", "padding", "padding-top", "padding-bottom", "icon-offset", "time",
                        "background-mode", "line-spacing", "facing", "personal", "title-style", "hint", "two-sided");
            }
            if (args.length == 4) {
                return switch (args[2].toLowerCase(Locale.ROOT)) {
                    case "map" -> {
                        List<String> maps = new ArrayList<>(this.mapNames());
                        maps.add("here");
                        yield maps;
                    }
                    case "currency" -> {
                        List<String> ids = new ArrayList<>(this.plugin.service().currencyManager().ids());
                        ids.add("default");
                        yield ids;
                    }
                    case "template", "type" -> this.templateIds();
                    case "size" -> List.of("5", "10", "15");
                    case "animation" -> List.of("on", "off", "default");
                    case "scale" -> List.of("0.8", "1.0", "1.2", "1.5", "2.0");
                    case "background" -> List.of("default", "none", "#A0000000", "#B0102030");
                    case "icon" -> List.of("none", "auto", "DIAMOND", "GOLD_BLOCK", "EMERALD", "NETHER_STAR");
                    case "motion" -> List.of("spin", "bob", "swing", "none");
                    case "click" -> {
                        List<String> actions = new ArrayList<>(Actions.complete(this.plugin, args[args.length - 1]));
                        actions.add("none");
                        yield actions;
                    }
                    case "width" -> List.of("200", "260", "320");
                    case "box-width" -> List.of("0", "240", "300", "360", "default");
                    case "box-rows" -> List.of("0", "4", "6", "8", "default");
                    case "padding" -> List.of("0", "8", "12", "20", "default");
                    case "padding-top", "padding-bottom" -> List.of("0", "0.3", "0.5", "1", "1.5", "default");
                    case "background-mode", "bg-mode" -> List.of("block", "lines", "none", "default");
                    case "line-spacing" -> List.of("0.1", "0.15", "0.2", "0.3", "0.4", "0.5", "0.6", "default");
                    case "hint", "two-sided" -> List.of("on", "off");
                    case "facing", "face" -> List.of("fixed", "player", "vertical", "north", "south", "east", "west");
                    case "personal" -> List.of("on", "off", "default");
                    case "title-style" -> {
                        List<String> styles = new ArrayList<>(List.of("default", "none"));
                        styles.addAll(TITLE_STYLES.keySet());
                        yield styles;
                    }
                    case "icon-offset" -> List.of("0", "0.3", "-0.3", "1", "default");
                    case "time" -> List.of("20:00", "+1h", LocalDate.now().plusDays(1) + " 18:00");
                    default -> List.of();
                };
            }
        }
        return List.of();
    }

    /** Время ивента: 2026-12-31 20:00, 20:00 (ближайшее), +1h30m, +2d. / Event time. */
    static long parseTime(String input) {
        String text = input.trim();
        try {
            if (text.startsWith("+")) {
                Matcher matcher = Pattern.compile("(\\d+)([dhm])").matcher(text.substring(1).toLowerCase(Locale.ROOT));
                long millis = 0;
                boolean any = false;
                while (matcher.find()) {
                    any = true;
                    long value = Long.parseLong(matcher.group(1));
                    millis += switch (matcher.group(2)) {
                        case "d" -> value * 86_400_000L;
                        case "h" -> value * 3_600_000L;
                        default -> value * 60_000L;
                    };
                }
                return any ? System.currentTimeMillis() + millis : -1;
            }
            if (text.matches("\\d{1,2}:\\d{2}")) {
                LocalTime time = LocalTime.parse(text.length() == 4 ? "0" + text : text);
                LocalDateTime at = LocalDate.now().atTime(time);
                if (at.isBefore(LocalDateTime.now())) {
                    at = at.plusDays(1);
                }
                return at.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            }
            LocalDateTime at = LocalDateTime.parse(text.replace('T', ' '), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            return at.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        } catch (RuntimeException exception) {
            return -1;
        }
    }

    private Holo find(CommandSender sender, String name, String label) {
        Holo holo;
        synchronized (this.holos) {
            holo = this.holos.get(name.toLowerCase(Locale.ROOT));
        }
        if (holo != null && holo.managed) {
            holo = null;
        }
        if (holo == null) {
            this.send(sender, name.isEmpty() ? "holo-usage" : "holo-not-found", "%name%", name, "%label%", label);
        }
        return holo;
    }

    // ------------------------------------------------------------------ 1.5.6: the list in the editor

    /** Голограммы админа: сначала карта игрока, ближние выше. / The admin's holograms: the player's world first, the nearest on top. */
    List<Holo> placed(Player player) {
        Location here = player.getLocation();
        List<Holo> list = new ArrayList<>();
        synchronized (this.holos) {
            this.holos.values().stream().filter(holo -> !holo.managed).forEach(list::add);
        }
        Map<Holo, Double> far = new HashMap<>();
        for (Holo holo : list) {
            far.put(holo, distance(here, holo));
        }
        list.sort(java.util.Comparator.<Holo>comparingDouble(far::get).thenComparing(holo -> holo.location.getWorld().getName()).thenComparing(Holo::id));
        return list;
    }

    /** Расстояние в блоках; другой мир — бесконечность. / The distance in blocks; another world — infinity. */
    static double distance(Location here, Holo holo) {
        Location at = holo.location;
        return here.getWorld() == null || at.getWorld() == null || !here.getWorld().getName().equals(at.getWorld().getName()) ? Double.POSITIVE_INFINITY
                : Math.sqrt(Math.pow(here.getX() - at.getX(), 2) + Math.pow(here.getY() - at.getY(), 2) + Math.pow(here.getZ() - at.getZ(), 2));
    }

    /** 1.5.6: половина ширины и высота голограммы в блоках. / Half the width and the height of a hologram in blocks. */
    double[] sizeOf(Holo holo) {
        View view = this.views.get(holo.id());
        Tpl tpl = this.tpl(holo);
        double scale = holo.scale != null ? holo.scale : tpl == null ? 1 : tpl.scale();
        int lines = view == null ? 4 : Math.max(view.lines, view.rows.size());
        int chars = view == null ? 20 : view.chars;
        double half = Math.max(0.5, Math.min(4, chars * 6 * 0.025 * scale / 2));
        return new double[] {holo.yaw == null ? Math.min(half, 1.5) : half, Math.max(0.6, lines * LINE * scale * 1.2 + 0.3)};
    }

    Holo placed(String id) {
        synchronized (this.holos) {
            Holo holo = this.holos.get(id);
            return holo == null || holo.managed ? null : holo;
        }
    }

    /** Что показывает: описание шаблона, у своего текста — первая строка. / What it shows: the template's description, the first line of an own text. */
    String about(Player player, Holo holo) {
        String own = !holo.title.isBlank() ? holo.title : holo.text.isEmpty() ? "" : holo.text.get(0);
        String text = Text.strip(Text.color(own)).trim();
        if (text.isEmpty()) {
            text = Text.strip(this.templateDescription(this.plugin.lang().languageOf(player), holo.template)).trim();
            if (text.startsWith("ht-desc-")) {
                text = holo.template;
            }
        }
        return text.length() > 45 ? text.substring(0, 44) + "…" : text;
    }

    /** 1.5.6: как голограмма выглядела — для «Вернуть». / How a hologram looked — for undo. */
    private static ConfigurationSection snapshot(Holo holo) {
        ConfigurationSection section = new YamlConfiguration().createSection("holo");
        write(section, holo);
        return section;
    }

    // ------------------------------------------------------------------ 1.5.7: copying a map

    /** Все голограммы мира — в раздел файла копии. / Every hologram of a world into a section of the copy file. */
    void copyOut(String world, ConfigurationSection into) {
        List<Holo> list;
        synchronized (this.holos) {
            list = this.holos.values().stream().filter(holo -> !holo.managed && holo.location.getWorld().getName().equals(world)).toList();
        }
        list.forEach(holo -> write(into.createSection(holo.name), holo));
    }

    /** Поставить голограмму из копии: имя новой; "" — такая здесь уже стоит; null — нет такого шаблона. / Place a hologram of a copy: its new name; "" — it stands here already; null — no such template. */
    String copyIn(String name, ConfigurationSection section, World world) {
        Holo holo = this.read(name, section, world);
        if (!this.hasTemplate(holo.template)) {
            return null;
        }
        synchronized (this.holos) {
            if (this.holos.values().stream().anyMatch(one -> !one.managed && one.template.equals(holo.template) && one.arg.equals(holo.arg)
                    && one.location.getWorld() == world && one.location.distanceSquared(holo.location) < 0.04)) {
                return "";
            }
        }
        holo.name = this.placed(name.toLowerCase(Locale.ROOT)) == null ? name : this.freeName(name.replaceFirst("-\\d+$", ""));
        synchronized (this.holos) {
            this.holos.put(holo.id(), holo);
        }
        return holo.name;
    }

    /** Убрать голограммы, поставленные копией; пустой список — только записать файл. / Remove the holograms a copy placed; an empty list — only write the file. */
    void copyDone(java.util.Collection<String> gone) {
        for (String name : gone) {
            Holo now = this.placed(name.toLowerCase(Locale.ROOT));
            if (now != null) {
                this.remove(now);
                synchronized (this.holos) {
                    this.holos.remove(now.id());
                }
            }
        }
        this.save();
    }

    /** before = null — голограммы не было. / before = null — there was no hologram. */
    private void remember(CommandSender who, String what, String name, ConfigurationSection before) {
        this.plugin.extras().editor().undo().push(who, what, "holo", name, this.back(what, name, before), () -> {
            Holo present = this.placed(name.toLowerCase(Locale.ROOT));
            return this.back("edit", name, present == null ? null : snapshot(present));
        });
    }

    private java.util.function.Supplier<String> back(String what, String name, ConfigurationSection before) {
        return () -> {
            Holo now = this.placed(name.toLowerCase(Locale.ROOT));
            if (before == null) {
                if (now != null) {
                    this.delete(now);
                }
                return name;
            }
            World world = Bukkit.getWorld(before.getString("world", ""));
            if (world == null) {
                return null;
            }
            // имя уже занято новой голограммой — вернём под свободным / the name is taken by a new hologram — come back under a free one
            String as = what.equals("delete") && now != null ? this.freeName(before.getString("template", "holo")) : name;
            if (now != null && as.equals(name)) {
                this.remove(now);
            }
            this.changed(this.read(as, before, world));
            return as;
        };
    }

    /** 1.5.6: одна настройка из редактора; false — значение не подошло, причина уже в чате. / One setting from the editor; false — a bad value, the reason is in the chat. */
    boolean change(Player player, Holo holo, String what, String value) {
        ConfigurationSection before = snapshot(holo);
        if (!this.edit(player, this.commandName("ibholo"), holo, what, value)) {
            return false;
        }
        this.remember(player, "edit", holo.name, before);
        this.changed(holo);
        return true;
    }

    /** 1.5.6: изменить строки или заголовок. / Change the lines or the title. */
    void rewrite(Player player, Holo holo, java.util.function.Consumer<Holo> change) {
        this.remember(player, "edit", holo.name, snapshot(holo));
        change.accept(holo);
        this.changed(holo);
    }

    /** Что показано сейчас: своё или из шаблона. / What is in force now: its own value or the template's. */
    String now(Holo holo, String what) {
        Tpl tpl = this.tpl(holo);
        return switch (what) {
            case "scale" -> String.valueOf(holo.scale != null ? holo.scale : tpl == null ? 1.0 : tpl.scale());
            case "icon" -> holo.icon != null ? holo.icon : tpl == null ? "none" : tpl.icon();
            case "click" -> holo.click != null ? holo.click : tpl == null ? "" : tpl.needs().equals("action") ? holo.arg : tpl.click();
            case "facing" -> {
                String face = holo.facing != null ? holo.facing : tpl == null ? "player" : tpl.facing();
                if (face.equals("fixed") && holo.yaw != null) {
                    for (String side : List.of("north", "south", "east", "west")) {
                        float off = Math.abs(((holo.yaw - compassYaw(side)) % 360f + 540f) % 360f - 180f);
                        face = off < 0.5f ? side : face;
                    }
                }
                yield face;
            }
            case "title-style" -> holo.titleStyle == null ? "default" : holo.titleStyle;
            // "" — в шаблоне такой строки нет / the template has no such line
            case "hint" -> tpl == null || tpl.pages().stream().flatMap(List::stream).noneMatch(line -> HINT.matcher(line).find()) ? ""
                    : Boolean.FALSE.equals(holo.hint) ? "off" : "on";
            case "padding" -> String.valueOf(tpl == null ? 0 : box(holo, tpl).padding());
            case "padding-top" -> String.valueOf(tpl == null ? 0 : box(holo, tpl).top());
            case "padding-bottom" -> String.valueOf(tpl == null ? 0 : box(holo, tpl).bottom());
            // "" — голограмма сама поворачивается к игроку / the hologram turns to the player by itself
            case "two-sided" -> this.still(holo) == null ? "" : Boolean.TRUE.equals(holo.twoSided) ? "on" : "off";
            case "line-spacing" -> String.valueOf(holo.lineSpacing != null ? holo.lineSpacing : tpl == null ? 0.1 : tpl.lineSpacing());
            case "background" -> holo.background != null ? holo.background : tpl == null ? "default" : tpl.background();
            case "background-mode" -> holo.backgroundMode != null ? backgroundMode(holo.backgroundMode) : tpl == null ? "block" : tpl.backgroundMode();
            case "motion" -> holo.motion != null ? holo.motion : tpl == null ? "none" : tpl.motion();
            case "needs" -> tpl == null ? "none" : tpl.needs();
            case "wide" -> String.valueOf(tpl != null && serverWide(tpl));
            default -> "";
        };
    }

    void delete(Player player, Holo holo) {
        this.remember(player, "delete", holo.name, snapshot(holo));
        this.delete(holo);
    }

    void delete(Holo holo) {
        this.remove(holo);
        synchronized (this.holos) {
            this.holos.remove(holo.id());
        }
        this.save();
    }

    void moveHere(Player player, Holo holo) {
        this.remember(player, "move", holo.name, snapshot(holo));
        this.remove(holo);
        holo.location = this.placeAt(player);
        this.changed(holo);
    }

    /** 1.5.6: что можно поставить из редактора: шаблон и его значение (шахта, цель, действие кнопки). / What the editor can place: a template and its value. */
    record Stock(String template, String arg, String needs, Material icon, boolean wide, boolean oneMap) {
    }

    /** buttons — кнопки, иначе голограммы; надписи торговцев ставятся сами. / buttons — the buttons, else holograms; trader labels place themselves. */
    List<Stock> stock(boolean buttons) {
        List<Stock> list = new ArrayList<>();
        List<Tpl> all;
        synchronized (this.templates) {
            all = new ArrayList<>(this.templates.values());
        }
        for (Tpl tpl : all) {
            if (traderOnly(tpl) || tpl.needs().equals("action") != buttons) {
                continue;
            }
            if (buttons) {
                java.util.Set<String> seen = new java.util.LinkedHashSet<>(Actions.complete(this.plugin));
                for (String action : seen) {
                    if (!action.endsWith(":") && !action.equals("helper")) {
                        list.add(new Stock(tpl.id(), action, "action", Material.OAK_BUTTON, false, false));
                    }
                }
                continue;
            }
            Material icon = tpl.icon() == null ? null : tpl.icon().equalsIgnoreCase("auto") ? Material.WHITE_BANNER : Material.matchMaterial(tpl.icon().trim());
            icon = icon == null || !icon.isItem() || icon.isAir() ? Material.NAME_TAG : icon;
            List<String> values = tpl.needs().equals("mine") || tpl.needs().equals("goal") ? this.argOptions(tpl.needs()) : List.of("");
            for (String value : values.isEmpty() ? List.of("") : values) {
                list.add(new Stock(tpl.id(), value, tpl.needs(), icon, serverWide(tpl), oneMap(tpl)));
            }
        }
        return list;
    }

    /** Поставить туда, где стоит игрок; имя подбирается само: top-1, top-2, button-bank-1. / Place where the player stands; the name is made up. */
    void place(Player player, Stock stock, String map, String extra) {
        String kind = stock.needs().equals("action") ? stock.template() + "-" + stock.arg().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]+", "-") : stock.template();
        List<String> args = new ArrayList<>(List.of("create", this.freeName(kind), stock.template()));
        if (!stock.arg().isEmpty()) {
            args.add(stock.arg());
        }
        if (!extra.isBlank()) {
            args.addAll(List.of(extra.trim().split("\\s+")));
        }
        boolean own = List.of("action", "time", "text").contains(stock.needs());
        boolean all = !map.isEmpty() && this.plugin.service().groups().server(map);
        if (!map.isEmpty() && !own && (!all || stock.wide())) {
            args.add(map);
        } else if (stock.needs().equals("map")) {
            args.add(String.valueOf(this.plugin.service().groupOfWorld(player.getWorld().getName())));
        }
        this.create(player, this.commandName("ibholo"), args.toArray(new String[0]));
    }

    /** 1.5.6: понятное название шаблона: «Шахта», «Самые богатые». / A plain name of a template: "Mine", "The richest". */
    String templateName(Player player, String id) {
        String language = this.plugin.lang().languageOf(player);
        String key = "ht-name-" + id;
        String name = this.plugin.lang().raw(language, key);
        if (!name.equals(key)) {
            return name;
        }
        return id.startsWith("shop-") ? this.plugin.lang().raw(language, "ht-name-shop-named", "%shop%", id.substring(5)) : id;
    }

    /** Название поставленной: кнопка — куда ведёт, своя — её текст, остальные — вид. / A placed one's name: a button — where it leads, an own one — its text, others — the kind. */
    String title(Player player, Holo holo) {
        String own = Text.strip(Text.color(!holo.title.isBlank() ? holo.title : holo.template.equals("custom") || holo.template.equals("info") ? this.about(player, holo) : "")).trim();
        if (!own.isEmpty()) {
            return own.length() > 40 ? own.substring(0, 39) + "…" : own;
        }
        String name = this.templateName(player, holo.template);
        if (holo.template.equals("button") && !holo.arg.isBlank()) {
            return name + ": " + this.actionTitle(holo.arg, this.plugin.lang().languageOf(player));
        }
        return name + (holo.arg.isBlank() || holo.template.equals("event") ? "" : ": " + holo.arg);
    }

    String stockAbout(Player player, String template) {
        return this.templateDescription(this.plugin.lang().languageOf(player), template);
    }

    /** Встать под голограмму, как при её создании. / Stand under the hologram, as when it was created. */
    void visit(Player player, Holo holo) {
        Location to = holo.location.clone().subtract(0.5, this.config.getDouble("height", 1.2), 0.5);
        to.setYaw(player.getLocation().getYaw());
        to.setPitch(player.getLocation().getPitch());
        Actions.teleport(player, to);
    }

    private void changed(Holo holo) {
        this.remove(holo);
        synchronized (this.holos) {
            this.holos.put(holo.id(), holo);
        }
        this.save();
    }

    public void handle(CommandSender sender, String label, String[] args) {
        if (!sender.hasPermission("ibeconomy.holo")) {
            this.send(sender, "no-permission");
            return;
        }
        if (!this.enabled) {
            this.send(sender, "holo-disabled");
            return;
        }
        String action = args.length == 0 ? "list" : args[0].toLowerCase(Locale.ROOT);
        switch (action) {
            case "create" -> this.create(sender, label, args);
            case "templates", "template" -> {
                String language = this.plugin.lang().languageOf(sender);
                this.send(sender, "holo-templates-header");
                for (String id : this.templateIds()) {
                    Tpl tpl;
                    synchronized (this.templates) {
                        tpl = this.templates.get(id);
                    }
                    String needs = tpl.needs().equals("none") ? "" : " <" + tpl.needs() + ">";
                    if (sender instanceof Player player && !traderOnly(tpl)) {
                        // 1.4.3: клик по строке — команда создания в строке чата, остаётся нажать Enter
                        // 1.4.3: a click on the line puts the create command into the chat line, then just Enter
                        String line = this.plugin.lang().get(player, "holo-template-line", "%id%", id, "%needs%", needs, "%description%",
                                this.templateDescription(language, id), "%personal%",
                                tpl.personal() ? this.plugin.lang().raw(language, "holo-personal-mark") : "");
                        String command = "/" + label + " create " + id + (tpl.needs().equals("none") ? "" : " ");
                        net.md_5.bungee.api.chat.TextComponent part = new net.md_5.bungee.api.chat.TextComponent(
                                net.md_5.bungee.api.chat.TextComponent.fromLegacyText(line));
                        part.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.SUGGEST_COMMAND, command));
                        part.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                                new net.md_5.bungee.api.chat.hover.content.Text(this.plugin.lang().get(player, "suggest-hover", "%command%", command.trim()))));
                        player.spigot().sendMessage(part);
                        continue;
                    }
                    this.raw(sender, "holo-template-line", "%id%", id, "%needs%", needs, "%description%",
                            this.templateDescription(language, id), "%personal%",
                            tpl.personal() ? this.plugin.lang().raw(language, "holo-personal-mark") : "");
                }
                this.send(sender, "holo-templates-footer", "%label%", label);
            }
            case "delete", "remove" -> {
                Holo holo = this.find(sender, args.length > 1 ? args[1] : "", label);
                if (holo == null) {
                    return;
                }
                this.send(sender, "holo-deleted", "%name%", holo.name);
                this.remember(sender, "delete", holo.name, snapshot(holo));
                this.delete(holo);
            }
            case "move", "movehere" -> {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                Holo holo = this.find(sender, args.length > 1 ? args[1] : "", label);
                if (holo == null) {
                    return;
                }
                this.moveHere(player, holo);
                this.send(sender, "holo-moved", "%name%", holo.name);
            }
            case "menu" -> {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                this.plugin.extras().editor().holos(player, 0, false);
            }
            case "text" -> this.text(sender, label, args);
            case "set", "edit" -> this.set(sender, label, args);
            case "refresh", "update" -> {
                this.views.values().forEach(view -> view.dirty = true);
                this.send(sender, "holo-refreshed");
            }
            default -> {
                synchronized (this.holos) {
                    if (this.holos.values().stream().allMatch(holo -> holo.managed)) {
                        this.send(sender, "holo-none", "%label%", label);
                        return;
                    }
                    for (Holo holo : this.holos.values()) {
                        if (holo.managed) {
                            continue;
                        }
                        Location l = holo.location;
                        String[] about = {"%name%", holo.name, "%type%", holo.template + (holo.arg.isEmpty() ? "" : " " + holo.arg),
                                "%currency%", holo.currency.isBlank() ? "-" : holo.currency, "%map%", this.sourceName(holo), "%where%",
                                l.getWorld().getName() + " " + l.getBlockX() + " " + l.getBlockY() + " " + l.getBlockZ()};
                        if (sender instanceof Player player) {
                            // 1.5.6: кнопка в конце строки ставит в чат команду удаления, остаётся нажать Enter
                            // 1.5.6: a button at the end of the line puts the delete command into the chat, then just Enter
                            String command = "/" + label + " delete " + holo.name;
                            net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent(
                                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(player, "holo-list-line", about) + " "));
                            net.md_5.bungee.api.chat.TextComponent button = new net.md_5.bungee.api.chat.TextComponent(
                                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(player, "holo-list-delete")));
                            button.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.SUGGEST_COMMAND, command));
                            button.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                                    new net.md_5.bungee.api.chat.hover.content.Text(this.plugin.lang().get(player, "suggest-hover", "%command%", command))));
                            line.addExtra(button);
                            player.spigot().sendMessage(line);
                            continue;
                        }
                        this.raw(sender, "holo-list-line", about);
                    }
                }
            }
        }
    }

    private Location placeAt(Player player) {
        Location location = player.getLocation().clone().add(0, this.config.getDouble("height", 1.2), 0);
        location.setYaw(0);
        location.setPitch(0);
        return location;
    }

    /** «button dmarket» — кнопка, а не голограмма dmarket с именем button. / "button dmarket" is a button, not a dmarket hologram named button. */
    private boolean buttonOf(String template, String value) {
        synchronized (this.templates) {
            Tpl tpl = this.templates.get(template);
            return tpl != null && tpl.needs().equals("action") && Actions.valid(value);
        }
    }

    private void create(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        if (args.length < 2) {
            this.send(sender, "holo-usage", "%label%", label);
            return;
        }
        List<String> ids = this.templateIds();
        // /ibholo create <шаблон> [...] — имя придумывается само; /ibholo create <имя> <шаблон> [...] — своё имя
        // /ibholo create <template> [...] — the name is made up; /ibholo create <name> <template> [...] — own name
        String first = args[1].toLowerCase(Locale.ROOT);
        String name;
        String template;
        int next;
        if (ids.contains(first) && (args.length == 2 || !ids.contains(args[2].toLowerCase(Locale.ROOT)) || this.buttonOf(first, args[2]))) {
            template = first;
            name = this.freeName(template);
            next = 2;
        } else {
            name = args[1];
            template = args.length > 2 ? args[2].toLowerCase(Locale.ROOT) : "";
            next = 3;
        }
        Tpl tpl;
        synchronized (this.templates) {
            tpl = this.templates.get(template);
        }
        if (tpl != null && traderOnly(tpl)) {
            // 1.4.3: надпись торговца ставится сама над NPC / a trader label is placed above the NPC by itself
            this.send(sender, "holo-template-trader-only", "%template%", template);
            return;
        }
        // /ibholo create halloffame all — зал славы всего сервера: у него свой шаблон / the whole server's hall of fame has its own template
        if (template.equals("halloffame") && args.length > next && this.plugin.service().groups().server(args[next]) && this.hasTemplate("halloffame-server")) {
            template = "halloffame-server";
            next++;
            synchronized (this.templates) {
                tpl = this.templates.get(template);
            }
        }
        if (tpl == null) {
            this.send(sender, "holo-unknown-template", "%input%", template.isEmpty() ? name : template, "%templates%", String.join(", ", ids),
                    "%label%", label);
            return;
        }
        synchronized (this.holos) {
            if (this.holos.containsKey(name.toLowerCase(Locale.ROOT))) {
                // имя занято — старую не трогаем, новая получает свободное имя (одинаковых голограмм сколько угодно)
                // name taken — the old one stays, the new one gets a free name (any number of the same holograms)
                String free = this.freeName(name.toLowerCase(Locale.ROOT).replaceAll("-\\d+$", ""));
                this.send(sender, "holo-name-taken", "%name%", name, "%free%", free, "%label%", label);
                name = free;
            }
        }
        Holo holo = new Holo();
        holo.name = name;
        holo.template = template;
        holo.size = this.config.getInt("size", 10);
        holo.location = this.placeAt(player);
        List<String> rest = new ArrayList<>(Arrays.asList(args).subList(Math.min(next, args.length), args.length));
        switch (tpl.needs()) {
            case "mine", "goal", "action", "map" -> {
                if (rest.isEmpty()) {
                    this.send(sender, "holo-needs-" + tpl.needs(), "%label%", label, "%template%", template, "%options%",
                            String.join(", ", this.argOptions(tpl.needs())));
                    return;
                }
                String value = rest.remove(0);
                if (tpl.needs().equals("mine") && !this.plugin.extras().mines().names().contains(value.toLowerCase(Locale.ROOT))) {
                    this.send(sender, "holo-unknown-arg", "%input%", value, "%options%", String.join(", ", this.argOptions("mine")));
                    return;
                }
                if (tpl.needs().equals("goal") && this.plugin.extras().serverGoals().ids().stream().noneMatch(value::equalsIgnoreCase)) {
                    this.send(sender, "holo-unknown-arg", "%input%", value, "%options%", String.join(", ", this.argOptions("goal")));
                    return;
                }
                if (tpl.needs().equals("action") && !Actions.valid(value)) {
                    this.send(sender, "holo-unknown-arg", "%input%", value, "%options%", String.join(", ", Actions.NAMES));
                    return;
                }
                if (tpl.needs().equals("map")) {
                    String map = this.resolveMap(value);
                    if (map == null) {
                        this.send(sender, "unknown-map", "%input%", value, "%maps%", this.mapList());
                        return;
                    }
                    holo.map = map;
                }
                holo.arg = tpl.needs().equals("action") ? value : value.toLowerCase(Locale.ROOT);
                if (tpl.needs().equals("action")) {
                    holo.arg = String.join(" ", rest.isEmpty() ? List.of(value) : prepend(value, rest));
                    rest.clear();
                }
            }
            case "time" -> {
                if (rest.isEmpty()) {
                    this.send(sender, "holo-needs-time", "%label%", label, "%template%", template);
                    return;
                }
                long time = -1;
                int used = 1;
                if (rest.size() >= 2) {
                    time = parseTime(rest.get(0) + " " + rest.get(1));
                    used = 2;
                }
                if (time < 0) {
                    time = parseTime(rest.get(0));
                    used = 1;
                }
                if (time < 0) {
                    this.send(sender, "holo-needs-time", "%label%", label, "%template%", template);
                    return;
                }
                holo.time = time;
                rest = new ArrayList<>(rest.subList(used, rest.size()));
                holo.title = String.join(" ", rest);
                rest.clear();
            }
            case "text" -> {
                holo.title = String.join(" ", rest);
                rest.clear();
            }
            default -> {
            }
        }
        // дальше в любом порядке: валюта и/или карта / then in any order: currency and/or map
        for (String option : rest) {
            if (template.equals("shop") && (holo.arg == null || holo.arg.isEmpty()) && this.plugin.extras().shop().namedSection(option) != null) {
                holo.arg = this.plugin.extras().shop().namedSection(option).getName(); // магазин с именем / a named shop
            } else if (holo.currency.isEmpty() && this.plugin.service().currencyManager().get(option) != null) {
                holo.currency = this.plugin.service().currencyManager().get(option).id();
            } else if (holo.map.isEmpty() && this.plugin.service().groups().server(option) && serverWide(tpl)) {
                holo.map = WorldGroups.SERVER;
            } else if (holo.map.isEmpty() && this.resolveMap(option) != null) {
                holo.map = this.resolveMap(option);
            } else {
                this.send(sender, "holo-unknown-option", "%input%", option, "%maps%", this.mapList(),
                        "%currencies%", String.join(", ", this.plugin.service().currencyManager().ids()));
                return;
            }
        }
        // казино нельзя ставить за карту, где оно закрыто (casino.disabled-maps) / no casino holograms for closed maps
        if (java.util.Set.of("casino", "coinflip", "jackpot", "crash", "roulette").contains(template) && !holo.map.isBlank()
                && !this.plugin.extras().casino().mapAllowed(this.resolveMap(holo.map) == null ? holo.map : this.resolveMap(holo.map))) {
            this.send(sender, "casino-map-off", "%map%", this.plugin.groupDisplayName(this.resolveMap(holo.map) == null ? holo.map : this.resolveMap(holo.map)));
            return;
        }
        synchronized (this.holos) {
            this.holos.put(holo.id(), holo);
        }
        this.save();
        this.remember(sender, "create", holo.name, null);
        this.send(sender, "holo-created", "%name%", name, "%type%", template);
        if (tpl.needs().equals("text")) {
            this.send(sender, "holo-text-hint", "%label%", label, "%name%", name);
        }
        if (KINDS.contains(template) || template.equals("tops")) {
            this.send(sender, "holo-source", "%name%", name, "%map%", this.sourceName(holo));
        }
    }

    private static List<String> prepend(String first, List<String> rest) {
        List<String> all = new ArrayList<>();
        all.add(first);
        all.addAll(rest);
        return all;
    }

    /** /ibholo text <имя> add|set <n>|remove <n>|clear|title ... / Info board lines. */
    private void text(CommandSender sender, String label, String[] args) {
        Holo holo = this.find(sender, args.length > 1 ? args[1] : "", label);
        if (holo == null) {
            return;
        }
        String what = args.length > 2 ? args[2].toLowerCase(Locale.ROOT) : "";
        String value = args.length > 3 ? String.join(" ", Arrays.asList(args).subList(3, args.length)) : "";
        ConfigurationSection before = snapshot(holo);
        switch (what) {
            case "add" -> {
                if (value.isEmpty()) {
                    this.send(sender, "holo-text-usage", "%label%", label);
                    return;
                }
                // 1.4.2: несколько строк сразу через \n / several lines at once with \n
                for (String part : value.split("\\\\n")) {
                    if (!part.isBlank()) {
                        holo.text.add(part.strip());
                    }
                }
            }
            case "set" -> {
                int line = args.length > 3 ? (int) number(args[3], -1) : -1;
                if (line < 1 || line > holo.text.size() || args.length < 5) {
                    this.send(sender, "holo-text-usage", "%label%", label);
                    return;
                }
                holo.text.set(line - 1, String.join(" ", Arrays.asList(args).subList(4, args.length)));
            }
            case "remove" -> {
                int line = args.length > 3 ? (int) number(args[3], -1) : -1;
                if (line < 1 || line > holo.text.size()) {
                    this.send(sender, "holo-text-usage", "%label%", label);
                    return;
                }
                holo.text.remove(line - 1);
            }
            case "clear" -> holo.text.clear();
            case "title" -> holo.title = value;
            default -> {
                this.send(sender, "holo-text-usage", "%label%", label);
                for (int i = 0; i < holo.text.size(); i++) {
                    this.raw(sender, "holo-text-line", "%n%", String.valueOf(i + 1), "%text%", holo.text.get(i));
                }
                return;
            }
        }
        this.remember(sender, "edit", holo.name, before);
        this.save();
        View view = this.views.get(holo.id());
        if (view != null) {
            view.dirty = true;
        }
        this.send(sender, "holo-changed-simple", "%name%", holo.name);
    }

    /** Ключи /ibholo set — для нескольких настроек одной командой. / /ibholo set keys — for several settings at once. */
    static final java.util.Set<String> SET_KEYS = java.util.Set.of("template", "type", "arg", "map", "currency", "size", "animation", "scale",
            "background", "bg", "icon", "motion", "icon-motion", "click", "width", "box-width", "box-rows", "padding", "padding-top",
            "padding-bottom", "icon-offset", "time", "background-mode", "bg-mode", "line-spacing", "facing", "face", "personal", "title-style", "hint", "two-sided");
    private boolean batch;

    private void set(CommandSender sender, String label, String[] args) {
        Holo holo = this.find(sender, args.length > 1 ? args[1] : "", label);
        if (holo == null) {
            return;
        }
        if (args.length < 4) {
            this.send(sender, "holo-set-usage", "%label%", label);
            return;
        }
        // 1.4.2: несколько настроек одной командой: /ibholo set virus width 340 padding 6 padding-top 0.3
        // 1.4.2: several settings in one command
        if (args.length > 5 && (args.length - 2) % 2 == 0 && !this.batch) {
            boolean pairs = true;
            for (int i = 2; i < args.length; i += 2) {
                pairs &= SET_KEYS.contains(args[i].toLowerCase(Locale.ROOT));
            }
            if (pairs) {
                this.remember(sender, "edit", holo.name, snapshot(holo));
                this.batch = true;
                try {
                    for (int i = 2; i < args.length; i += 2) {
                        this.set(sender, label, new String[] {args[0], args[1], args[i], args[i + 1]});
                    }
                } finally {
                    this.batch = false;
                }
                this.send(sender, "holo-changed-simple", "%name%", holo.name);
                return;
            }
        }
        String what = args[2].toLowerCase(Locale.ROOT);
        String value = String.join(" ", Arrays.asList(args).subList(3, args.length));
        ConfigurationSection before = snapshot(holo);
        if (!this.edit(sender, label, holo, what, value)) {
            return;
        }
        this.changed(holo);
        if (!this.batch) {
            this.remember(sender, "edit", holo.name, before);
            this.send(sender, "holo-changed", "%name%", holo.name, "%map%", this.sourceName(holo));
        }
    }

    private void say(CommandSender sender, String key, Object... placeholders) {
        if (sender != null) {
            this.send(sender, key, placeholders);
        }
    }

    /** Одна настройка голограммы; false — значение не подошло (sender узнаёт почему). / One setting; false — a bad value. */
    private boolean edit(CommandSender sender, String label, Holo holo, String what, String value) {
        boolean reset = value.equalsIgnoreCase("default");
        switch (what) {
            case "facing", "face" -> {
                // player — следит за игроком (как раньше), vertical — только вокруг вертикали, fixed — смотрит туда,
                // где стоит админ, north/south/east/west или число — по стороне света
                // player — follows the player (as before), vertical — only around the vertical axis, fixed — faces the admin,
                // north/south/east/west or a number — by the compass
                String face = value.toLowerCase(Locale.ROOT);
                Float yaw = face.equals("fixed") || face.equals("freeze") || face.equals("here")
                        ? (sender instanceof Player player ? beside(player.getLocation().getYaw() + 180f) : beside(0f)) : compassYaw(face);
                if (reset || face.equals("player")) {
                    Tpl own = this.tpl(holo);
                    // в шаблоне другой поворот — запомнить «на игрока» явно / the template turns otherwise — keep "player" explicitly
                    holo.facing = reset || own == null || own.facing().equals("player") ? null : "player";
                    holo.yaw = null;
                } else if (face.equals("vertical")) {
                    holo.facing = "vertical";
                    holo.yaw = null;
                } else if (yaw != null) {
                    holo.facing = "fixed";
                    holo.yaw = ((yaw % 360f) + 540f) % 360f - 180f;
                } else {
                    this.say(sender, "holo-unknown-arg", "%input%", value, "%options%", "player, vertical, fixed, north, south, east, west, 0-360");
                    return false;
                }
            }
            case "map" -> {
                String map = value.equalsIgnoreCase("here") || value.equalsIgnoreCase("auto") ? ""
                        : this.plugin.service().groups().server(value) && serverWide(this.tpl(holo)) ? WorldGroups.SERVER : this.resolveMap(value);
                if (map == null) {
                    this.say(sender, "unknown-map", "%input%", value, "%maps%", this.mapList());
                    return false;
                }
                holo.map = map;
            }
            case "currency" -> {
                if (reset) {
                    holo.currency = "";
                } else {
                    var found = this.plugin.service().currencyManager().get(value);
                    if (found == null) {
                        this.say(sender, "unknown-currency", "%input%", value, "%currencies%",
                                String.join(", ", this.plugin.service().currencyManager().ids()));
                        return false;
                    }
                    holo.currency = found.id();
                }
            }
            case "template", "type" -> {
                if (!this.templateIds().contains(value.toLowerCase(Locale.ROOT))) {
                    this.say(sender, "holo-unknown-template", "%input%", value, "%templates%", String.join(", ", this.templateIds()), "%label%", label);
                    return false;
                }
                holo.template = value.toLowerCase(Locale.ROOT);
            }
            case "arg" -> holo.arg = value;
            case "size" -> holo.size = (int) Math.max(1, Math.min(30, number(value, holo.size)));
            case "animation", "animations" -> holo.animation = reset ? null : value.equalsIgnoreCase("on") || value.equalsIgnoreCase("true");
            case "scale" -> {
                try {
                    holo.scale = reset ? null : Math.max(0.3, Math.min(5.0, Double.parseDouble(value.replace(',', '.'))));
                } catch (NumberFormatException exception) {
                    this.say(sender, "holo-set-usage", "%label%", label);
                    return false;
                }
            }
            case "background", "bg" -> holo.background = reset ? null : value;
            case "icon" -> {
                if (!reset && !value.equalsIgnoreCase("none") && !value.equalsIgnoreCase("auto") && Material.matchMaterial(value) == null) {
                    this.say(sender, "holo-unknown-arg", "%input%", value, "%options%", "none, auto, DIAMOND, GOLD_BLOCK...");
                    return false;
                }
                holo.icon = reset ? null : value;
            }
            case "motion", "icon-motion" -> holo.motion = reset ? null : value.toLowerCase(Locale.ROOT);
            case "click" -> {
                if (!reset && !value.equalsIgnoreCase("none") && !Actions.valid(value)) {
                    this.say(sender, "holo-unknown-arg", "%input%", value, "%options%", String.join(", ", Actions.NAMES));
                    return false;
                }
                holo.click = reset ? null : value.equalsIgnoreCase("none") ? "" : value;
            }
            case "width" -> holo.width = reset ? null : (int) Math.max(50, Math.min(1000, number(value, 260)));
            case "box-width" -> holo.boxWidth = reset ? null : (int) Math.max(0, Math.min(1000, number(value, 0)));
            case "box-rows" -> holo.boxRows = reset ? null : (int) Math.max(0, Math.min(30, number(value, 0)));
            case "padding" -> holo.padding = reset ? null : (int) Math.max(0, Math.min(200, number(value, 0)));
            case "padding-top" -> holo.paddingTop = reset ? null : Math.max(0, Math.min(10, decimal(value, 0)));
            case "padding-bottom" -> holo.paddingBottom = reset ? null : Math.max(0, Math.min(10, decimal(value, 0)));
            case "background-mode", "bg-mode" -> {
                if (!reset && !BACKGROUND_MODES.contains(value.toLowerCase(Locale.ROOT))) {
                    this.say(sender, "holo-unknown-arg", "%input%", value, "%options%", String.join(", ", BACKGROUND_MODES));
                    return false;
                }
                holo.backgroundMode = reset ? null : value.toLowerCase(Locale.ROOT);
            }
            case "title-style" -> {
                String style = value.toLowerCase(Locale.ROOT);
                if (!reset && !style.equals("none") && !TITLE_STYLES.containsKey(style) && !style.matches("(shimmer|gradient|wave|rainbow|pulse|blink|type|scroll)(,[^:{}]*)?")) {
                    this.say(sender, "holo-unknown-arg", "%input%", value, "%options%", "default, none, " + String.join(", ", TITLE_STYLES.keySet()));
                    return false;
                }
                holo.titleStyle = reset ? null : style.contains(",") ? value : style;
            }
            case "two-sided" -> holo.twoSided = !reset && (value.equalsIgnoreCase("on") || value.equalsIgnoreCase("true")) ? Boolean.TRUE : null;
            case "hint" -> holo.hint = reset || value.equalsIgnoreCase("on") || value.equalsIgnoreCase("true") ? null : Boolean.FALSE;
            case "line-spacing" -> holo.lineSpacing = reset ? null : Math.max(0, Math.min(2, decimal(value, 0.1)));
            case "personal" -> holo.personal = reset ? null : value.equalsIgnoreCase("on") || value.equalsIgnoreCase("true");
            case "icon-offset" -> {
                double offset;
                try {
                    offset = Double.parseDouble(value.replace(',', '.'));
                } catch (NumberFormatException exception) {
                    offset = 0;
                }
                holo.iconOffset = reset ? null : Math.max(-5.0, Math.min(5.0, offset));
            }
            case "time" -> {
                long time = parseTime(value);
                if (time < 0) {
                    this.say(sender, "holo-needs-time", "%label%", label, "%template%", holo.template);
                    return false;
                }
                holo.time = time;
            }
            default -> {
                this.say(sender, "holo-set-usage", "%label%", label);
                return false;
            }
        }
        return true;
    }

    /** Есть ли голограммы (для тестов и /ibe info). / Hologram count. */
    public int count() {
        synchronized (this.holos) {
            return (int) this.holos.values().stream().filter(holo -> !holo.managed).count();
        }
    }

    // ------------------------------------------------------------------ 1.4.1: надписи торговцев / trader labels

    /** Есть ли такой шаблон. / Whether the template exists. */
    public boolean hasTemplate(String id) {
        synchronized (this.templates) {
            return id != null && this.templates.containsKey(id.toLowerCase(Locale.ROOT));
        }
    }

    /**
     * Надпись над торговцем по шаблону голограммы: создать или обновить. false — голограммы выключены или шаблона нет
     * (торговец показывает свою простую надпись). Клик по надписи открывает торговца.
     * A label above a trader from a hologram template: create or update. false — holograms are off or there is no such
     * template (the trader shows its simple label). A click on the label opens the trader.
     */
    public boolean traderLabel(String traderId, Location at, String template, Map<String, String> vars) {
        return this.traderLabel(traderId, at, template, vars, Map.of());
    }

    /** 1.5.2: настройки одной надписи, как в /ibholo set. / 1.5.2: one label's settings, as in /ibholo set. */
    static final List<String> LOOK = List.of("scale", "background", "background-mode", "width", "box-width", "box-rows", "padding", "padding-top",
            "padding-bottom", "line-spacing", "facing", "icon", "motion", "icon-offset", "animation", "click", "personal", "title-style", "two-sided");

    /** Подходит ли значение (sender узнаёт, если нет); «fixed» становится числом. / Checks a value; "fixed" becomes a number. null — bad. */
    String checkLook(CommandSender sender, String key, String value) {
        Holo probe = new Holo();
        probe.name = "probe";
        probe.template = "trader";
        if (!this.edit(sender, "ibholo", probe, key, value)) {
            return null;
        }
        return key.equals("facing") && probe.yaw != null ? String.valueOf(Math.round(((probe.yaw % 360f) + 360f) % 360f)) : value;
    }

    public boolean traderLabel(String traderId, Location at, String template, Map<String, String> vars, Map<String, String> look) {
        return this.label("trader#" + traderId.toLowerCase(Locale.ROOT), at, template, vars, look, "trader:" + traderId);
    }

    /** 1.5.6: стоит ли такая надпись плагина. / Whether such a label of the plugin exists. */
    boolean labelled(String id) {
        synchronized (this.holos) {
            return this.holos.containsKey(id);
        }
    }

    /** Надписи плагина, чьё имя начинается с prefix. / The plugin's labels whose name starts with prefix. */
    List<Holo> labels(String prefix) {
        synchronized (this.holos) {
            return this.holos.values().stream().filter(holo -> holo.managed && holo.mirror == null && holo.name.startsWith(prefix)).toList();
        }
    }

    void dropLabel(String id) {
        Holo holo;
        synchronized (this.holos) {
            holo = this.holos.remove(id);
        }
        if (holo != null) {
            this.remove(holo);
        }
    }

    /** Убрать надписи с prefix, кроме keep. / Remove labels with the prefix except keep. */
    void dropLabels(String prefix, java.util.Set<String> keep) {
        for (Holo holo : this.labels(prefix)) {
            if (!keep.contains(holo.name)) {
                this.dropLabel(holo.name);
            }
        }
    }

    /** 1.5.6: надпись плагина по шаблону: житель, дом. id — строчными. / A plugin label from a template: a villager, a house. id in lower case. */
    boolean label(String id, Location at, String template, Map<String, String> vars, Map<String, String> look, String click) {
        if (!this.enabled || !this.hasTemplate(template)) {
            return false;
        }
        String tpl = template.toLowerCase(Locale.ROOT);
        Holo old;
        synchronized (this.holos) {
            old = this.holos.get(id);
        }
        if (old != null && old.source.equals(tpl) && old.click.equals(click) && old.location.getWorld() == at.getWorld() && old.location.distanceSquared(at) <= 0.0004
                && old.look.equals(look)) {
            if (!old.vars.equals(vars)) {
                // поменялся только текст — пересобрать / only the text changed — rebuild
                old.vars = Map.copyOf(vars);
                View view = this.views.get(old.id());
                if (view != null) {
                    view.dirty = true;
                }
            }
            return true;
        }
        if (old != null) {
            this.remove(old);
            this.views.remove(old.id());
        }
        Holo holo = new Holo();
        holo.name = id;
        holo.location = at.clone();
        holo.template = tpl;
        holo.click = click;
        holo.managed = true;
        holo.vars = Map.copyOf(vars);
        holo.look = Map.copyOf(look);
        look.forEach((key, value) -> {
            if (LOOK.contains(key)) {
                this.edit(null, "", holo, key, value);
            }
        });
        // свой текст вместо строк шаблона; {trader-name}, {trader-subtitle}, {trader-hint} работают и здесь
        // own text instead of the template's lines; {trader-name}, {trader-subtitle}, {trader-hint} work here too
        List<String> own = LabelLook.lines(look);
        if (!own.isEmpty() && this.hasTemplate("custom")) {
            holo.template = "custom";
            for (String line : own) {
                for (Map.Entry<String, String> var : vars.entrySet()) {
                    line = line.replace("{" + var.getKey() + "}", var.getValue());
                }
                holo.text.add(line);
            }
        }
        holo.source = tpl;
        synchronized (this.holos) {
            this.holos.put(holo.id(), holo);
        }
        return true;
    }

    /** Убрать надпись торговца. / Remove a trader's label. */
    public void removeTraderLabel(String traderId) {
        Holo holo;
        synchronized (this.holos) {
            holo = this.holos.remove("trader#" + traderId.toLowerCase(Locale.ROOT));
        }
        if (holo != null) {
            this.remove(holo);
            this.views.remove(holo.id());
        }
    }
}

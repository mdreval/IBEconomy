package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.config.WorldGroups;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.persistence.PersistentDataType;

/**
 * Встроенные голограммы топа (TextDisplay, без других плагинов): top — богачи, week/day — кто больше заработал за неделю/день.
 * Built-in top holograms (TextDisplay, no other plugin): top — richest, week/day — who earned the most this week/day.
 * /ibholo create <имя> <top|week|day> [валюта] [карта] · set <имя> map|currency|type|size <значение> · delete · move · list · refresh
 * Карта может быть любой: голограмма в хабе может показывать топ анархии. / Any map: a hologram in the hub can show the anarchy top.
 */
public final class Holograms extends Feature implements Listener {
    public static final List<String> KINDS = List.of("top", "week", "day");
    private static final List<String> DEFAULT_EARN = List.of("DEPOSIT", "REWARD", "SELL", "SIGN_SELL", "DAILY", "LOTTERY_WIN", "COINFLIP_WIN",
            "BOUNTY_WIN", "INTEREST", "DEATH_GAIN", "EARN", "REFERRAL");

    record Holo(String name, Location location, String kind, String currency, String map, int size) {
    }

    private final NamespacedKey key;
    private final Map<String, Holo> holos = new LinkedHashMap<>();
    /** Голограмма → её сущность (ссылка, а не UUID: на гибридных ядрах поиск по UUID ненадёжен). / Hologram → its entity. */
    private final Map<String, TextDisplay> entities = new ConcurrentHashMap<>();
    private final Map<String, String> texts = new ConcurrentHashMap<>();
    private File file;

    public Holograms(IBEconomy plugin) {
        super(plugin);
        this.key = new NamespacedKey(plugin, "hologram");
    }

    @Override
    protected String path() {
        return "holograms";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected void reloaded() {
        this.file = new File(this.plugin.getDataFolder(), "holograms.yml");
        synchronized (this.holos) {
            this.holos.clear();
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file);
            for (String name : yaml.getKeys(false)) {
                ConfigurationSection section = yaml.getConfigurationSection(name);
                if (section == null) {
                    continue;
                }
                World world = Bukkit.getWorld(section.getString("world", ""));
                if (world == null) {
                    continue; // мир ещё не загружен / the world is not loaded yet
                }
                Location location = new Location(world, section.getDouble("x"), section.getDouble("y"), section.getDouble("z"));
                this.holos.put(name.toLowerCase(Locale.ROOT), new Holo(name, location, section.getString("type", "top"), section.getString("currency", ""),
                        section.getString("map", ""), section.getInt("size", this.config.getInt("size", 10))));
            }
        }
        if (this.enabled) {
            this.plugin.tasks().async(this::refreshAll);
        } else {
            this.removeAll();
        }
    }

    private void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        synchronized (this.holos) {
            for (Holo holo : this.holos.values()) {
                ConfigurationSection section = yaml.createSection(holo.name());
                section.set("world", holo.location().getWorld().getName());
                section.set("x", holo.location().getX());
                section.set("y", holo.location().getY());
                section.set("z", holo.location().getZ());
                section.set("type", holo.kind());
                section.set("currency", holo.currency());
                section.set("map", holo.map());
                section.set("size", holo.size());
            }
        }
        try {
            yaml.save(this.file);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not save holograms.yml: " + exception.getMessage());
        }
    }

    @Override
    public void minute() {
        long period = Math.max(1, this.config.getInt("refresh-minutes", 1));
        if ((System.currentTimeMillis() / 60_000L) % period == 0) {
            this.refreshAll();
        }
    }

    // ------------------------------------------------------------------ text

    private Currency currencyOf(Holo holo) {
        return this.currency(holo.currency().isBlank() ? null : holo.currency());
    }

    private String groupOf(Holo holo, Currency currency) {
        String group;
        if (!holo.map().isBlank()) {
            String resolved = this.resolveMap(holo.map());
            group = resolved == null ? holo.map() : resolved;
        } else {
            group = this.plugin.service().groups().groupOf(holo.location().getWorld().getName());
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
            String shown = com.igrobar.ibeconomy.util.Text.strip(this.plugin.groupDisplayName(group)).trim();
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

    /** Чья карта показывается: выбранная или «где стоит». / Which map is shown: the chosen one or "where it stands". */
    String sourceName(Holo holo) {
        Currency currency = this.currencyOf(holo);
        if (!currency.perWorldGroup()) {
            return this.plugin.lang().raw(this.plugin.lang().serverLanguage(), "holo-map-global");
        }
        String name = this.plugin.groupDisplayName(this.groupOf(holo, currency));
        return holo.map().isBlank() ? this.plugin.lang().raw(this.plugin.lang().serverLanguage(), "holo-map-here", "%map%", name) : name;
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
            List<String> types = this.config.isList("earn-types") ? this.config.getStringList("earn-types") : DEFAULT_EARN;
            return this.storage().earnedTop(currency.id(), group, since, types, size);
        } catch (Exception exception) {
            this.plugin.getLogger().warning("holograms: " + exception.getMessage());
            return List.of();
        }
    }

    public List<String> earnTypes() {
        return this.config.isList("earn-types") ? this.config.getStringList("earn-types") : DEFAULT_EARN;
    }

    public static long dayStart() {
        return java.time.LocalDate.now().atStartOfDay(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static long weekStart() {
        return java.time.LocalDate.now().with(java.time.DayOfWeek.MONDAY).atStartOfDay(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    private String text(Holo holo) {
        Currency currency = this.currencyOf(holo);
        String group = this.groupOf(holo, currency);
        String language = this.plugin.lang().serverLanguage();
        String map = currency.perWorldGroup() ? this.plugin.groupDisplayName(group) : "";
        StringBuilder text = new StringBuilder(this.plugin.lang().raw(language, "holo-title-" + holo.kind(), "%currency%", currency.namePlural(), "%map%", map));
        if (currency.perWorldGroup() && !map.isBlank()) {
            text.append('\n').append(this.plugin.lang().raw(language, "holo-map", "%map%", map));
        }
        Map<String, List<Rows.Top>> cache = this.cycle;
        String cacheKey = holo.kind() + "|" + currency.id() + "|" + group + "|" + holo.size();
        List<Rows.Top> rows = cache == null ? null : cache.get(cacheKey);
        if (rows == null) {
            rows = this.rows(holo.kind(), currency, group, holo.size());
            if (cache != null) {
                cache.put(cacheKey, rows);
            }
        }
        for (int i = 0; i < rows.size(); i++) {
            Rows.Top row = rows.get(i);
            String name = row.name() == null ? row.uuid().toString().substring(0, 8) : row.name();
            text.append('\n').append(this.plugin.lang().raw(language, "holo-line", "%place%", String.valueOf(i + 1), "%player%", name,
                    "%amount%", currency.format(row.balance())));
        }
        if (rows.isEmpty()) {
            text.append('\n').append(this.plugin.lang().raw(language, "holo-empty"));
        }
        if (!holo.kind().equals("top")) {
            text.append('\n').append(this.plugin.lang().raw(language, "holo-footer-" + holo.kind()));
        }
        return com.igrobar.ibeconomy.util.Text.color(text.toString());
    }

    // ------------------------------------------------------------------ entities

    /** Строки, уже посчитанные в этом обновлении: одинаковые голограммы делают один запрос. / Rows already counted in this refresh. */
    private volatile Map<String, List<Rows.Top>> cycle;

    synchronized void refreshAll() {
        List<Holo> list;
        synchronized (this.holos) {
            list = new ArrayList<>(this.holos.values());
        }
        this.cycle = new java.util.HashMap<>();
        try {
            for (Holo holo : list) {
                try {
                    this.refresh(holo);
                } catch (RuntimeException exception) {
                    this.plugin.getLogger().warning("hologram " + holo.name() + ": " + exception.getMessage());
                }
            }
        } finally {
            this.cycle = null;
        }
    }

    /** Посчитать текст в фоне и показать в потоке региона. / Build the text in background, show it on the region thread. */
    void refresh(Holo holo) {
        String text = this.text(holo);
        this.texts.put(holo.name().toLowerCase(Locale.ROOT), text);
        this.plugin.tasks().location(holo.location(), () -> this.show(holo, text));
    }

    private void show(Holo holo, String text) {
        Location location = holo.location();
        if (location.getWorld() == null || !location.getWorld().isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4)) {
            return; // покажем при загрузке чанка / shown when the chunk loads
        }
        String id = holo.name().toLowerCase(Locale.ROOT);
        TextDisplay display = this.entities.get(id);
        if (display == null || !display.isValid() || !display.getWorld().equals(location.getWorld())
                || display.getLocation().distanceSquared(location) > 0.25) {
            display = this.find(location, id);
        }
        if (display != null) {
            display.setText(text);
            this.entities.put(id, display);
            return;
        }
        display = location.getWorld().spawn(location, TextDisplay.class, spawned -> {
            spawned.setPersistent(false); // не сохраняется в мир, создаётся заново / not saved to the world, respawned
            spawned.setBillboard(Display.Billboard.CENTER);
            spawned.setAlignment(TextDisplay.TextAlignment.CENTER);
            spawned.setShadowed(true);
            spawned.setLineWidth(400);
            spawned.setText(text);
            spawned.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, id);
        });
        this.entities.put(id, display);
    }

    /**
     * Найти уже стоящую голограмму с этим именем рядом с местом; лишние копии убрать.
     * Find the hologram with this name standing at the place; extra copies are removed.
     */
    private TextDisplay find(Location location, String id) {
        TextDisplay found = null;
        for (Entity entity : location.getWorld().getNearbyEntities(location, 1.5, 1.5, 1.5)) {
            if (entity instanceof TextDisplay display && id.equals(display.getPersistentDataContainer().get(this.key, PersistentDataType.STRING))) {
                if (found == null && display.isValid()) {
                    found = display;
                } else {
                    display.remove();
                }
            }
        }
        return found;
    }

    /** Убрать сущность голограммы (по ссылке и по месту). / Remove a hologram's entity (by reference and by place). */
    private void remove(String id) {
        TextDisplay display = this.entities.remove(id);
        Holo holo;
        synchronized (this.holos) {
            holo = this.holos.get(id);
        }
        Location location = holo != null ? holo.location() : display != null ? display.getLocation() : null;
        if (location == null) {
            return;
        }
        this.plugin.tasks().location(location, () -> {
            if (display != null && display.isValid()) {
                display.remove();
            }
            if (location.getWorld() != null && location.getWorld().isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4)) {
                TextDisplay left = this.find(location, id);
                if (left != null) {
                    left.remove();
                }
            }
        });
    }

    private void removeAll() {
        for (String id : new ArrayList<>(this.entities.keySet())) {
            this.remove(id);
        }
    }

    /** При выключении плагина. / On plugin disable. */
    public void shutdown() {
        if (com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
            return; // на Folia сущности без сохранения исчезнут сами / non-persistent entities vanish by themselves
        }
        for (TextDisplay display : this.entities.values()) {
            try {
                if (display.isValid()) {
                    display.remove();
                }
            } catch (RuntimeException ignored) {
                // мир уже выгружен / the world is already unloaded
            }
        }
        this.entities.clear();
    }

    /** Убрать голограммы, которых больше нет в holograms.yml, и лишние копии. / Remove deleted holograms and extra copies. */
    @EventHandler
    public void onEntitiesLoad(org.bukkit.event.world.EntitiesLoadEvent event) {
        if (!this.enabled) {
            return;
        }
        for (Entity entity : event.getEntities()) {
            if (!(entity instanceof TextDisplay display)) {
                continue;
            }
            String id = display.getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
            if (id == null) {
                continue;
            }
            boolean known;
            synchronized (this.holos) {
                known = this.holos.containsKey(id);
            }
            TextDisplay tracked = this.entities.get(id);
            if (!known || (tracked != null && tracked != display && tracked.isValid())) {
                display.remove();
            }
        }
    }

    @EventHandler
    public void onChunkLoad(ChunkLoadEvent event) {
        if (!this.enabled) {
            return;
        }
        Chunk chunk = event.getChunk();
        List<Holo> list;
        synchronized (this.holos) {
            list = new ArrayList<>(this.holos.values());
        }
        for (Holo holo : list) {
            Location location = holo.location();
            if (location.getWorld().equals(chunk.getWorld()) && location.getBlockX() >> 4 == chunk.getX() && location.getBlockZ() >> 4 == chunk.getZ()) {
                String text = this.texts.get(holo.name().toLowerCase(Locale.ROOT));
                if (text != null) {
                    this.plugin.tasks().location(location, () -> this.show(holo, text));
                } else {
                    this.plugin.tasks().async(() -> this.refresh(holo));
                }
            }
        }
    }

    // ------------------------------------------------------------------ command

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

    public List<String> complete(String[] args) {
        if (args.length == 1) {
            return List.of("create", "set", "move", "delete", "list", "refresh");
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        if (args.length == 2 && !action.equals("create")) {
            synchronized (this.holos) {
                List<String> names = new ArrayList<>();
                this.holos.values().forEach(holo -> names.add(holo.name()));
                return names;
            }
        }
        if (args.length == 2) {
            return List.of("top", "week", "day");
        }
        if (action.equals("create")) {
            if (args.length == 3 && !KINDS.contains(args[1].toLowerCase(Locale.ROOT))) {
                return KINDS;
            }
            List<String> options = new ArrayList<>(this.mapNames());
            this.plugin.service().currencyManager().all().forEach(currency -> options.add(currency.id()));
            return options;
        }
        if (action.equals("set")) {
            if (args.length == 3) {
                return List.of("map", "currency", "type", "size");
            }
            if (args.length == 4) {
                return switch (args[2].toLowerCase(Locale.ROOT)) {
                    case "map" -> {
                        List<String> maps = new ArrayList<>(this.mapNames());
                        maps.add("here");
                        yield maps;
                    }
                    case "currency" -> {
                        List<String> ids = new ArrayList<>();
                        this.plugin.service().currencyManager().all().forEach(currency -> ids.add(currency.id()));
                        ids.add("default");
                        yield ids;
                    }
                    case "type" -> KINDS;
                    case "size" -> List.of("5", "10", "15");
                    default -> List.of();
                };
            }
        }
        return List.of();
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
            case "create" -> {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length < 2) {
                    this.send(sender, "holo-usage", "%label%", label);
                    return;
                }
                // /ibholo create <тип> [...] — имя придумывается само (top-1, top-2...);
                // /ibholo create <имя> <тип> [...] — своё имя / own name
                String name;
                String kind;
                int options;
                String first = args[1].toLowerCase(Locale.ROOT);
                if (KINDS.contains(first) && (args.length == 2 || !KINDS.contains(args[2].toLowerCase(Locale.ROOT)))) {
                    kind = first;
                    name = this.freeName(kind);
                    options = 2;
                } else {
                    name = args[1];
                    kind = args.length > 2 ? args[2].toLowerCase(Locale.ROOT) : "";
                    options = 3;
                }
                if (!KINDS.contains(kind)) {
                    this.send(sender, "holo-usage", "%label%", label);
                    return;
                }
                synchronized (this.holos) {
                    if (this.holos.containsKey(name.toLowerCase(Locale.ROOT))) {
                        // имя занято — не трогаем чужую голограмму / name taken — the other hologram is not touched
                        this.send(sender, "holo-name-taken", "%name%", name, "%free%", this.freeName(kind), "%label%", label);
                        return;
                    }
                }
                // дальше в любом порядке: валюта и/или карта / then in any order: currency and/or map
                String currency = "";
                String map = "";
                for (int i = options; i < args.length; i++) {
                    if (currency.isEmpty() && this.plugin.service().currencyManager().get(args[i]) != null) {
                        currency = this.plugin.service().currencyManager().get(args[i]).id();
                    } else if (map.isEmpty() && this.resolveMap(args[i]) != null) {
                        map = this.resolveMap(args[i]);
                    } else {
                        this.send(sender, "holo-unknown-option", "%input%", args[i], "%maps%", this.mapList(),
                                "%currencies%", String.join(", ", this.plugin.service().currencyManager().ids()));
                        return;
                    }
                }
                Location location = player.getLocation().clone().add(0, 2.2, 0);
                location.setYaw(0);
                location.setPitch(0);
                Holo holo = new Holo(name, location, kind, currency, map, this.config.getInt("size", 10));
                String id = name.toLowerCase(Locale.ROOT);
                synchronized (this.holos) {
                    this.holos.put(id, holo);
                }
                this.save();
                this.plugin.tasks().async(() -> this.refresh(holo));
                this.send(sender, "holo-created", "%name%", name, "%type%", kind);
                this.send(sender, "holo-source", "%name%", name, "%map%", this.sourceName(holo));
            }
            case "delete", "remove" -> {
                String id = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "";
                Holo holo;
                synchronized (this.holos) {
                    holo = this.holos.get(id);
                }
                if (holo == null) {
                    this.send(sender, "holo-not-found", "%name%", id);
                    return;
                }
                this.remove(id);
                synchronized (this.holos) {
                    this.holos.remove(id);
                }
                this.texts.remove(id);
                this.save();
                this.send(sender, "holo-deleted", "%name%", holo.name());
            }
            case "move", "movehere" -> {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                String id = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "";
                Holo old;
                synchronized (this.holos) {
                    old = this.holos.get(id);
                }
                if (old == null) {
                    this.send(sender, "holo-not-found", "%name%", id);
                    return;
                }
                this.remove(id);
                Location location = player.getLocation().clone().add(0, 2.2, 0);
                Holo holo = new Holo(old.name(), location, old.kind(), old.currency(), old.map(), old.size());
                synchronized (this.holos) {
                    this.holos.put(id, holo);
                }
                this.save();
                this.plugin.tasks().async(() -> this.refresh(holo));
                this.send(sender, "holo-moved", "%name%", holo.name());
            }
            case "set", "edit" -> {
                // /ibholo set <имя> map|currency|type|size <значение>
                String id = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "";
                Holo old;
                synchronized (this.holos) {
                    old = this.holos.get(id);
                }
                if (old == null) {
                    this.send(sender, args.length > 1 ? "holo-not-found" : "holo-usage", "%name%", id, "%label%", label);
                    return;
                }
                if (args.length < 4) {
                    this.send(sender, "holo-set-usage", "%label%", label);
                    return;
                }
                String what = args[2].toLowerCase(Locale.ROOT);
                String value = args[3];
                Holo holo;
                switch (what) {
                    case "map" -> {
                        String map = value.equalsIgnoreCase("here") || value.equalsIgnoreCase("auto") ? "" : this.resolveMap(value);
                        if (map == null) {
                            this.send(sender, "unknown-map", "%input%", value, "%maps%", this.mapList());
                            return;
                        }
                        holo = new Holo(old.name(), old.location(), old.kind(), old.currency(), map, old.size());
                    }
                    case "currency" -> {
                        String currency = value.equalsIgnoreCase("default") ? "" : null;
                        if (currency == null) {
                            var found = this.plugin.service().currencyManager().get(value);
                            if (found == null) {
                                this.send(sender, "unknown-currency", "%input%", value, "%currencies%",
                                        String.join(", ", this.plugin.service().currencyManager().ids()));
                                return;
                            }
                            currency = found.id();
                        }
                        holo = new Holo(old.name(), old.location(), old.kind(), currency, old.map(), old.size());
                    }
                    case "type" -> {
                        String kind = value.toLowerCase(Locale.ROOT);
                        if (!KINDS.contains(kind)) {
                            this.send(sender, "holo-set-usage", "%label%", label);
                            return;
                        }
                        holo = new Holo(old.name(), old.location(), kind, old.currency(), old.map(), old.size());
                    }
                    case "size" -> {
                        int size;
                        try {
                            size = Math.max(1, Math.min(30, Integer.parseInt(value)));
                        } catch (NumberFormatException exception) {
                            this.send(sender, "holo-set-usage", "%label%", label);
                            return;
                        }
                        holo = new Holo(old.name(), old.location(), old.kind(), old.currency(), old.map(), size);
                    }
                    default -> {
                        this.send(sender, "holo-set-usage", "%label%", label);
                        return;
                    }
                }
                synchronized (this.holos) {
                    this.holos.put(id, holo);
                }
                this.save();
                this.plugin.tasks().async(() -> this.refresh(holo));
                this.send(sender, "holo-changed", "%name%", holo.name(), "%map%", this.sourceName(holo));
            }
            case "refresh", "update" -> {
                this.plugin.tasks().async(this::refreshAll);
                this.send(sender, "holo-refreshed");
            }
            default -> {
                synchronized (this.holos) {
                    if (this.holos.isEmpty()) {
                        this.send(sender, "holo-none", "%label%", label);
                        return;
                    }
                    for (Holo holo : this.holos.values()) {
                        Location l = holo.location();
                        this.raw(sender, "holo-list-line", "%name%", holo.name(), "%type%", holo.kind(),
                                "%currency%", holo.currency().isBlank() ? "-" : holo.currency(), "%map%", this.sourceName(holo), "%where%",
                                l.getWorld().getName() + " " + l.getBlockX() + " " + l.getBlockY() + " " + l.getBlockZ());
                    }
                }
            }
        }
    }
}

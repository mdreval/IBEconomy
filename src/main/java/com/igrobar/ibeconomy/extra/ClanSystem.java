package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.network.SharedMap;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * 1.5.2: кланы. Клан один на весь сервер (состав, роли, уровень, донат-валюта), казна, склад и дома у каждой карты свои.
 * Включаются целиком: clan-system.enabled в config.yml; все подробности — в clans/clans.yml.
 * Меню — ClanMenus, склад — ClanVaults.
 * 1.5.2: clans. A clan is one for the whole server (members, roles, level, donation currency); the bank, storage and homes are
 * per map. Switched as a whole: clan-system.enabled in config.yml; all the details are in clans/clans.yml.
 */
public final class ClanSystem extends Feature implements Listener {
    /** Уровень клана. / A clan level. */
    record Level(int number, long xp, int members, int vault, BigDecimal bank, int homes) {
    }

    /** Стиль тега. / A tag style. */
    record Style(String id, String name, String format, BigDecimal price, String permission) {
    }

    /** Строка топа. / A top row. */
    record Row(Clan clan, BigDecimal value) {
    }

    static final List<String> TOPS = List.of("level", "money", "kills", "wins");
    /** 1.5.3: части со своими выключателями: clan-system.<часть>.enabled. / Parts with their own switches. */
    static final List<String> PARTS = List.of("base", "tasks", "boosters", "salaries", "alliances", "wars", "points");
    private static final long DAY = 86_400_000L;
    private static final int LOG = 300;

    final SharedMap<Clan> clans = this.shared("clan", Clan::write, Clan::read, this::saveClans);
    private final SharedMap<ClanVaults.Vault> vaultData = this.shared("clanvault", ClanVaults::write, ClanVaults::read, this::saveVaults);
    /** Журнал: новые строки в конце. / The journal: new lines at the end. */
    private final SharedMap<List<String>> logs = this.shared("clanlog", list -> String.join("\n", list), (id, text) -> new ArrayList<>(List.of(text.split("\n"))), this::saveLogs);
    final ClanVaults vaults = new ClanVaults(this.plugin, this, this.vaultData);
    final ClanMenus menus = new ClanMenus(this.plugin, this);
    // 1.5.3
    final ClanBases bases = new ClanBases(this.plugin, this, this::saveBases);
    final ClanTasks tasks = new ClanTasks(this.plugin, this, this::saveTasks);
    final ClanWars wars = new ClanWars(this.plugin, this, this::saveWars);
    final ClanPoints capture = new ClanPoints(this.plugin, this, this::savePoints);
    /** Зал славы: «карта:время» → {карта, время, название, тег, сумма, …}. / Hall of fame: "map:time" → {map, time, name, tag, amount, …}. */
    final SharedMap<String[]> fame = this.shared("clanfame", row -> String.join("\n", row), (id, text) -> text.split("\n", -1), this::saveFame);
    final ClanMore more = new ClanMore(this.plugin, this);

    private YamlConfiguration yml = new YamlConfiguration();
    private List<Level> levels = List.of(new Level(1, 0, 5, 9, BigDecimal.valueOf(-1), 1));
    private final Map<String, Style> styles = new LinkedHashMap<>();
    private boolean loaded;
    private volatile boolean active;

    private final Map<UUID, String> clanOf = new ConcurrentHashMap<>();
    /** Состав, каким его видели в прошлый раз: клан → «игрок:роль». / The membership seen last time: clan → "player:role". */
    private final Map<String, Set<String>> seen = new ConcurrentHashMap<>();
    private final Set<UUID> chatMode = ConcurrentHashMap.newKeySet();
    private final Set<UUID> spies = ConcurrentHashMap.newKeySet();
    private final Map<UUID, Long> homeUsed = new ConcurrentHashMap<>();
    private final Map<UUID, Long> homeWait = new ConcurrentHashMap<>();
    private final Map<UUID, String> confirm = new ConcurrentHashMap<>();
    /** Накоплено за минуту: игрок|что → сколько. / Collected during a minute: player|what → how much. */
    private final Map<String, Double> points = new ConcurrentHashMap<>();
    private final Map<String, Long> kills = new ConcurrentHashMap<>();
    private final Map<String, BigDecimal> percents = new ConcurrentHashMap<>();
    private final Map<String, Object[]> tops = new ConcurrentHashMap<>();
    private final Map<String, String> first = new ConcurrentHashMap<>();
    private long lastInactive;

    public ClanSystem(IBEconomy plugin) {
        super(plugin);
        this.clans.listen((id, old, now, remote) -> this.changed(id, now));
    }

    @Override
    protected String path() {
        return "clan-system";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    // ------------------------------------------------------------------ settings and files

    YamlConfiguration yml() {
        return this.yml;
    }

    @Override
    protected void reloaded() {
        String foreign = this.foreign();
        boolean was = this.active;
        this.active = this.enabled && foreign == null;
        if (was != this.active && this.plugin.extras() != null) {
            // кланы включили или выключили на ходу: доступ клана к приватам — вслед за ними / switched while running: access to privates follows
            this.plugin.tasks().globalLater(() -> this.clans.ids().forEach(id -> this.plugin.extras().privateBlocks().clanChanged(id)), 20L);
        }
        if (!this.active) {
            if (this.enabled) {
                this.plugin.getLogger().info("Clans: " + foreign + " is used, IB Economy's own clans stay off (clan-system.provider in config.yml).");
            }
            this.vaults.shutdown();
            this.enabled = false;
            return;
        }
        this.plugin.saveFile("clans.yml");
        File file = this.plugin.file("clans.yml");
        YamlConfiguration read = new YamlConfiguration();
        try {
            read.load(file);
            this.yml = read;
        } catch (Exception exception) {
            this.plugin.getLogger().severe("clans/clans.yml has an error, the previous settings stay: " + exception.getMessage());
        }
        try (java.io.InputStream in = this.plugin.getResource("clans.yml")) {
            if (in != null) {
                this.yml.setDefaults(YamlConfiguration.loadConfiguration(new java.io.InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8)));
            }
        } catch (java.io.IOException ignored) {
            // без умолчаний / without defaults
        }
        this.upgradeFile(file);
        this.readLevels();
        this.styles.clear();
        ConfigurationSection list = this.yml.getConfigurationSection("tag-styles");
        for (String id : list == null ? Set.<String>of() : list.getKeys(false)) {
            ConfigurationSection one = list.getConfigurationSection(id);
            if (one != null) {
                this.styles.put(id.toLowerCase(Locale.ROOT), new Style(id.toLowerCase(Locale.ROOT), one.getString("name", id), one.getString("format", "&8[&f%tag%&8]"),
                        this.money(one, "price", "0"), one.getString("permission", "")));
            }
        }
        if (this.styles.isEmpty()) {
            this.styles.put("plain", new Style("plain", "&fTag", "&8[&f%tag%&8]", BigDecimal.ZERO, ""));
        }
        this.tasks.reloaded();
        if (!this.loaded) {
            this.loaded = true;
            this.loadData();
        }
        this.bases.reloaded();
        this.capture.reloaded();
    }

    /** 1.5.3: новые разделы — в файл админа, его значения не трогаем. / New sections go into the admin's file, own values stay. */
    private void upgradeFile(File file) {
        try (java.io.InputStream in = this.plugin.getResource("clans.yml")) {
            // новые строки базы в уже готовом разделе / new base settings in an existing section
            List<String> base = in == null ? List.of() : com.igrobar.ibeconomy.config.ConfigUpgrade.addMissingNested(in, file, "base", null, Set.of(),
                    Set.of("closed-on-raid-maps", "pvp-on-raid-maps", "shield.mode", "shield.refill-hours", "shield.min-pause-hours", "shield.closes-entry",
                            "label", "label.own-lines", "label.line-length", "label.can-hide", "label.styles", "label.can-turn"));
            if (!base.isEmpty()) {
                YamlConfiguration read = YamlConfiguration.loadConfiguration(file);
                read.setDefaults(this.yml.getDefaults() == null ? new YamlConfiguration() : this.yml.getDefaults());
                this.yml = read;
                this.plugin.getLogger().info("clans/clans.yml: added " + String.join(", ", base));
            }
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning("clans/clans.yml: " + exception.getMessage());
        }
        try (java.io.InputStream in = this.plugin.getResource("clans.yml")) {
            List<String> added = in == null ? List.of() : com.igrobar.ibeconomy.config.ConfigUpgrade.appendMissing(in, file, null);
            if (added.isEmpty()) {
                return;
            }
            YamlConfiguration read = YamlConfiguration.loadConfiguration(file);
            List<String> perms = new ArrayList<>(read.getStringList("roles.deputy.perms"));
            if (added.contains("base") && read.isList("roles.deputy.perms") && !perms.contains("upgrade")) {
                perms.add("upgrade"); // зам управляет базой и войнами / a deputy manages the base and wars
                com.igrobar.ibeconomy.config.ConfigEdit.set(file, "[" + String.join(", ", perms) + "]", "roles", "deputy", "perms");
                read = YamlConfiguration.loadConfiguration(file);
            }
            read.setDefaults(this.yml.getDefaults() == null ? new YamlConfiguration() : this.yml.getDefaults());
            this.yml = read;
            this.plugin.getLogger().info("clans/clans.yml: added " + String.join(", ", added));
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning("clans.yml: " + exception.getMessage());
        }
    }

    /** Включена ли часть кланов. / Whether a part of clans is on. */
    boolean part(String part) {
        return this.active() && this.config.getBoolean(part + ".enabled", true);
    }

    private void readLevels() {
        List<Level> out = new ArrayList<>();
        for (Map<?, ?> one : this.yml.getMapList("levels")) {
            try {
                out.add(new Level(0, Long.parseLong(String.valueOf(one.get("xp"))), Integer.parseInt(String.valueOf(one.get("members"))),
                        Integer.parseInt(String.valueOf(one.get("vault"))), new BigDecimal(String.valueOf(one.get("bank"))),
                        one.get("homes") == null ? 1 : Integer.parseInt(String.valueOf(one.get("homes")))));
            } catch (RuntimeException exception) {
                this.plugin.getLogger().warning("clans.yml: bad level " + one);
            }
        }
        if (out.isEmpty()) {
            return;
        }
        out.sort(Comparator.comparingLong(Level::xp));
        List<Level> numbered = new ArrayList<>();
        for (Level level : out) {
            numbered.add(new Level(numbered.size() + 1, level.xp(), level.members(), level.vault(), level.bank(), level.homes()));
        }
        this.levels = List.copyOf(numbered);
    }

    /** Чужой плагин кланов или null. / Another clan plugin or null. */
    private String foreign() {
        String provider = this.config.getString("provider", "auto");
        if ("own".equalsIgnoreCase(provider)) {
            return null;
        }
        if ("other".equalsIgnoreCase(provider)) {
            return "provider: other";
        }
        List<String> names = this.config.isList("other-plugins") ? this.list("other-plugins")
                : List.of("SimpleClans", "UltimateClans", "Factions", "FactionsX", "SaberFactions", "Towny", "Lands", "ClansFree", "ClansPro");
        for (String name : names) {
            var other = Bukkit.getPluginManager().getPlugin(name);
            if (other != null) {
                return name;
            }
        }
        return null;
    }

    /** Работают ли свои кланы. / Whether the plugin's own clans work. */
    public boolean active() {
        return this.active && this.enabled;
    }

    private void loadData() {
        if (this.joinNetwork(this.plugin.file("clans-data.yml"), () -> {
            this.read(this.moved, "clans", (id, text) -> {
                Clan clan = Clan.read(id, text);
                if (clan != null) {
                    this.clans.keep(id, clan);
                }
            });
            this.moveFile("clans-vaults.yml", "vaults", (id, text) -> this.vaultData.keep(id, ClanVaults.read(id, text)));
            this.moveFile("clans-log.yml", "logs", (id, text) -> this.logs.keep(id, new ArrayList<>(List.of(text.split("\n")))));
            this.moveFile("clans-bases.yml", "bases", (id, text) -> this.bases.bases.keep(id, ClanBases.read(id, text)));
            this.moveFile("clans-tasks.yml", "tasks", (id, text) -> this.tasks.states.keep(id, ClanTasks.read(id, text)));
            this.moveFile("clans-wars.yml", "wars", (id, text) -> this.wars.wars.keep(id, ClanWars.read(id, text)));
            this.moveFile("clans-points.yml", "points", (id, text) -> this.capture.points.keep(id, ClanPoints.read(id, text)));
            this.moveFile("clans-fame.yml", "fame", (id, text) -> this.fame.keep(id, text.split("\n", -1)));
        }, this.clans, this.vaultData, this.logs, this.bases.bases, this.tasks.states, this.wars.wars, this.capture.points, this.fame)) {
            this.network().onAction("clan-chat", v -> this.chatHere(v[0], v[1], v[2], v[3]));
            this.network().onAction("ally-chat", v -> this.allyHere(v[0], v[1], v[2]));
            return;
        }
        this.read(this.plugin.file("clans-data.yml"), "clans", (id, text) -> {
            Clan clan = Clan.read(id, text);
            if (clan == null) {
                this.plugin.getLogger().warning("clans-data.yml: bad clan " + id);
            } else {
                this.clans.fill(id, clan);
            }
        });
        this.read(this.plugin.file("clans-vaults.yml"), "vaults", (id, text) -> {
            ClanVaults.Vault vault = ClanVaults.read(id, text);
            if (vault != null) {
                vault.editor = ""; // после перезапуска окно уже закрыто / after a restart the window is closed
                this.vaultData.fill(id, vault);
            }
        });
        this.read(this.plugin.file("clans-log.yml"), "logs", (id, text) -> this.logs.fill(id, new ArrayList<>(List.of(text.split("\n")))));
        this.read(this.plugin.file("clans-bases.yml"), "bases", (id, text) -> fill(this.bases.bases, id, ClanBases.read(id, text)));
        this.read(this.plugin.file("clans-tasks.yml"), "tasks", (id, text) -> fill(this.tasks.states, id, ClanTasks.read(id, text)));
        this.read(this.plugin.file("clans-wars.yml"), "wars", (id, text) -> fill(this.wars.wars, id, ClanWars.read(id, text)));
        this.read(this.plugin.file("clans-points.yml"), "points", (id, text) -> fill(this.capture.points, id, ClanPoints.read(id, text)));
        this.read(this.plugin.file("clans-fame.yml"), "fame", (id, text) -> this.fame.fill(id, text.split("\n", -1)));
    }

    private static <T> void fill(SharedMap<T> map, String id, T value) {
        if (value != null) {
            map.fill(id, value);
        }
    }

    private void saveBases() {
        this.save("clans-bases.yml", "bases", this.bases.bases, ClanBases::write);
    }

    private void saveTasks() {
        this.save("clans-tasks.yml", "tasks", this.tasks.states, ClanTasks::write);
    }

    private void saveWars() {
        this.save("clans-wars.yml", "wars", this.wars.wars, ClanWars::write);
    }

    private void savePoints() {
        this.save("clans-points.yml", "points", this.capture.points, ClanPoints::write);
    }

    private void saveFame() {
        this.save("clans-fame.yml", "fame", this.fame, row -> String.join("\n", row));
    }

    private void moveFile(String name, String section, java.util.function.BiConsumer<String, String> each) {
        File file = this.plugin.file(name);
        File done = new File(file.getParentFile(), name + ".moved-to-mysql");
        if (file.isFile() && !done.exists() && file.renameTo(done)) {
            this.read(done, section, each);
        }
    }

    private void read(File file, String section, java.util.function.BiConsumer<String, String> each) {
        if (!file.isFile()) {
            return;
        }
        ConfigurationSection list = YamlConfiguration.loadConfiguration(file).getConfigurationSection(section);
        for (String id : list == null ? Set.<String>of() : list.getKeys(false)) {
            each.accept(id.replace('/', ':'), list.getString(id, ""));
        }
    }

    private <T> void save(String name, String section, SharedMap<T> map, java.util.function.Function<T, String> write) {
        YamlConfiguration yaml = new YamlConfiguration();
        for (String id : map.ids()) {
            T value = map.get(id);
            if (value != null) {
                yaml.set(section + "." + id.replace(':', '/'), write.apply(value));
            }
        }
        DataFile.save(this.plugin, this.plugin.file(name), yaml.saveToString());
    }

    private void saveClans() {
        this.save("clans-data.yml", "clans", this.clans, Clan::write);
    }

    private void saveVaults() {
        this.save("clans-vaults.yml", "vaults", this.vaultData, ClanVaults::write);
    }

    private void saveLogs() {
        this.save("clans-log.yml", "logs", this.logs, list -> {
            synchronized (list) {
                return String.join("\n", list);
            }
        });
    }

    // ------------------------------------------------------------------ who is where

    private void changed(String id, Clan now) {
        Set<String> fresh = new HashSet<>();
        if (now != null) {
            now.members.forEach((uuid, member) -> fresh.add(uuid + ":" + member.role));
        }
        Set<String> old = this.seen.getOrDefault(id, Set.of());
        if (old.equals(fresh)) {
            return;
        }
        for (String one : old) {
            UUID uuid = UUID.fromString(one.substring(0, 36));
            if (now == null || !now.members.containsKey(uuid)) {
                this.clanOf.remove(uuid, id);
            }
        }
        for (String one : fresh) {
            this.clanOf.put(UUID.fromString(one.substring(0, 36)), id);
        }
        if (now == null) {
            this.seen.remove(id);
        } else {
            this.seen.put(id, fresh);
        }
        this.tops.clear();
        if (this.plugin.extras() != null) {
            this.plugin.extras().privateBlocks().clanChanged(id);
        }
    }

    public Clan clanOf(UUID uuid) {
        String id = uuid == null || !this.active() ? null : this.clanOf.get(uuid);
        return id == null ? null : this.clans.get(id);
    }

    Clan byId(String id) {
        return id == null || !this.active() ? null : this.clans.get(id);
    }

    /** По названию или тегу. / By name or tag. */
    Clan find(String input) {
        String wanted = norm(input);
        Clan byName = null;
        for (Clan clan : this.clans.values()) {
            if (norm(clan.tag).equals(wanted)) {
                return clan;
            }
            if (norm(clan.name).equals(wanted)) {
                byName = clan;
            }
        }
        return byName;
    }

    /** Одинаково выглядящие буквы — одна буква. / Look-alike letters become one letter. */
    static String norm(String text) {
        String lower = java.text.Normalizer.normalize(text == null ? "" : Text.strip(text), java.text.Normalizer.Form.NFKC).toLowerCase(Locale.ROOT);
        String from = "аеёорсухкмтвніїі01l|";
        String to = "aeeopcyxkmtbhiiioiii";
        StringBuilder out = new StringBuilder();
        for (char c : lower.toCharArray()) {
            int at = from.indexOf(c);
            char mapped = at < 0 ? c : to.charAt(at);
            if (Character.isLetterOrDigit(mapped)) {
                out.append(mapped);
            }
        }
        return out.toString();
    }

    Level level(Clan clan) {
        Level found = this.levels.get(0);
        for (Level level : this.levels) {
            if (clan.xp >= level.xp()) {
                found = level;
            }
        }
        return found;
    }

    List<Level> levels() {
        return this.levels;
    }

    Map<String, Style> styles() {
        return this.styles;
    }

    // ------------------------------------------------------------------ rights

    boolean allowed(Clan clan, UUID uuid, String perm) {
        Clan.Member member = clan == null ? null : clan.member(uuid);
        if (member == null) {
            return false;
        }
        return uuid.equals(clan.leader) || this.roleAllowed(clan, member.role, perm);
    }

    boolean roleAllowed(Clan clan, String role, String perm) {
        if (role.equals("leader")) {
            return true;
        }
        Boolean own = clan.perms.get(role + "." + perm);
        return own != null ? own : this.yml.getStringList("roles." + role + ".perms").contains(perm);
    }

    /** Лимит снятия за день на карте; -1 — без лимита. / Daily withdraw limit per map; -1 — none. */
    BigDecimal limit(Clan clan, String role) {
        if (role.equals("leader")) {
            return BigDecimal.valueOf(-1);
        }
        BigDecimal own = clan.limits.get(role);
        return own != null ? own : this.money(this.yml, "roles." + role + ".withdraw-per-day", "0");
    }

    String roleName(Clan clan, String role, CommandSender viewer) {
        String own = clan == null ? null : clan.roleNames.get(role);
        return own == null || own.isBlank() ? this.plugin.lang().get(viewer, "cl-role-" + role) : own;
    }

    String text(CommandSender viewer, String key, Object... placeholders) {
        return this.plugin.lang().get(viewer, key, placeholders);
    }

    /**
     * Карты по слову: если карты с точным именем нет, "anarchy" подходит и к anarchy1, anarchy_2, my-anarchy (но не к anarchy_hub).
     * Maps by a word: without a map of that exact name "anarchy" also fits anarchy1, anarchy_2, my-anarchy (but not anarchy_hub).
     */
    @Override
    protected boolean onMap(List<String> maps, String group) {
        if (super.onMap(maps, group)) {
            return true;
        }
        if (maps == null || group == null) {
            return false;
        }
        String name = group.toLowerCase(Locale.ROOT);
        for (String entry : maps) {
            String word = entry == null ? "" : entry.trim().toLowerCase(Locale.ROOT);
            if (word.isEmpty() || this.plugin.service().groups().names().stream().anyMatch(n -> n.equalsIgnoreCase(word) || n.equalsIgnoreCase(word + "_group"))
                    || !name.matches(".*(?<![a-zа-яё])" + java.util.regex.Pattern.quote(word) + "(?![a-zа-яё]).*")) {
                continue;
            }
            boolean lobby = name.matches(".*(hub|lobby|spawn).*") && !word.matches("hub|lobby|spawn");
            if (!lobby) {
                return true;
            }
        }
        return false;
    }

    boolean mapOk(String group) {
        return this.realMap(group) && !this.onMap(this.yml.getStringList("disabled-maps"), group);
    }

    List<String> maps() {
        return this.realMaps().stream().filter(this::mapOk).toList();
    }

    Currency rubies() {
        return this.yml.getBoolean("rubies.enabled", true) ? this.plugin.service().currencyManager().get(this.yml.getString("rubies.currency", "rubies")) : null;
    }

    // ------------------------------------------------------------------ the tag

    /** Тег в стиле клана. / The tag in the clan's style. */
    String tag(Clan clan) {
        Style style = this.styles.get(clan.style);
        if (style == null) {
            style = this.styles.values().iterator().next();
        }
        return styled(style.format(), clan.tag);
    }

    /** Тег для голограммы: бегущие стили двигаются в каждом кадре. / The tag for a hologram: running styles move every frame. */
    String holoTag(Clan clan) {
        Style style = this.styles.get(clan.style);
        return style == null || !running(style) ? this.tag(clan)
                : PAINT.matcher(style.format()).replaceAll(found -> java.util.regex.Matcher.quoteReplacement(
                        found.group(1).equals("wave") ? "{anim:cycle," + found.group(2) + ":" + clan.tag + "}" : found.group())).replace("%tag%", clan.tag);
    }

    /** У клана бегущий тег. / The clan has a running tag. */
    boolean runs(Clan clan) {
        Style style = this.styles.get(clan.style);
        return style != null && running(style);
    }

    /** Цвета стиля бегут. / The colours of the style run. */
    static boolean running(Style style) {
        return style.format().contains("{wave:");
    }

    private static final java.util.regex.Pattern PAINT = java.util.regex.Pattern.compile("\\{(gradient|wave):([#0-9A-Fa-f,]+)}(%tag%)");

    static String styled(String format, String tag) {
        java.util.regex.Matcher matcher = PAINT.matcher(format);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            double shift = matcher.group(1).equals("wave") ? System.currentTimeMillis() % 4000 / 4000.0 : -1;
            matcher.appendReplacement(out, java.util.regex.Matcher.quoteReplacement(paint(tag, matcher.group(2).split(","), shift)));
        }
        matcher.appendTail(out);
        return Text.color(out.toString().replace("%tag%", tag));
    }

    /** Буквы от первого цвета к последнему; shift ≥ 0 — цвета бегут по кругу. / Letters from the first colour to the last; shift ≥ 0 — running. */
    static String paint(String text, String[] colors, double shift) {
        int[] rgb = new int[colors.length];
        for (int i = 0; i < colors.length; i++) {
            try {
                rgb[i] = Integer.parseInt(colors[i].replace("#", ""), 16);
            } catch (NumberFormatException exception) {
                rgb[i] = 0xFFFFFF;
            }
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            double at;
            int count = rgb.length;
            if (shift >= 0) {
                at = ((double) i / Math.max(4, text.length()) + shift) % 1.0 * count;
            } else {
                at = text.length() < 2 ? 0 : (double) i / (text.length() - 1) * (count - 1);
            }
            int first = (int) at % count;
            int second = shift >= 0 ? (first + 1) % count : Math.min(count - 1, first + 1);
            double part = at - Math.floor(at);
            int color = 0;
            for (int bits = 16; bits >= 0; bits -= 8) {
                int a = rgb[first] >> bits & 255;
                int b = rgb[second] >> bits & 255;
                color |= (int) Math.round(a + (b - a) * part) << bits;
            }
            out.append("&#").append(String.format(Locale.ROOT, "%06X", color)).append(text.charAt(i));
        }
        return out.toString();
    }

    // ------------------------------------------------------------------ messages and the journal

    /** Всем в клане, кто в сети. / Everyone in the clan who is online. */
    void tellClan(Clan clan, String key, Object... placeholders) {
        for (UUID uuid : clan.members.keySet()) {
            this.tell(uuid, key, placeholders);
        }
    }

    /** Записать в журнал (в фоне). / Write to the journal (background). */
    void log(String clan, String kind, String player, String amount, String group, String extra) {
        String line = String.join("|", String.valueOf(System.currentTimeMillis()), kind, clean(player), clean(amount), group == null ? "" : group, clean(extra));
        this.logs.change(clan, ArrayList::new, list -> {
            synchronized (list) {
                list.add(line);
                while (list.size() > LOG) {
                    list.remove(0);
                }
            }
            return true;
        });
    }

    private static String clean(String text) {
        return text == null ? "" : text.replace("|", "/").replace("\n", " ");
    }

    /** Новые сверху: {время, что, кто, сколько, карта, примечание}. / Newest first. */
    List<String[]> journal(String clan, Predicate<String> kind) {
        List<String> list = this.logs.get(clan);
        List<String[]> out = new ArrayList<>();
        if (list != null) {
            synchronized (list) {
                for (int i = list.size() - 1; i >= 0; i--) {
                    String[] parts = list.get(i).split("\\|", -1);
                    if (parts.length >= 6 && kind.test(parts[1])) {
                        out.add(parts);
                    }
                }
            }
        }
        return out;
    }

    String logLine(CommandSender viewer, String[] p) {
        String when = java.time.format.DateTimeFormatter.ofPattern("dd.MM HH:mm").format(java.time.Instant.ofEpochMilli(Long.parseLong(p[0])).atZone(java.time.ZoneId.systemDefault()));
        return this.text(viewer, "cl-log-line", "%time%", when, "%what%", this.text(viewer, "cl-log-" + p[1]), "%player%", p[2], "%amount%", p[3],
                "%map%", p[4].isEmpty() ? "" : "(" + this.plugin.groupDisplayName(p[4], viewer) + ")");
    }

    // ------------------------------------------------------------------ creating and leaving

    /** Почему название не подходит: ключ сообщения или null. / Why a name doesn't fit: a message key or null. */
    private String badName(String text, String what) {
        String clean = text.trim();
        if (clean.length() < this.yml.getInt("create." + what + "-min", 2) || clean.length() > this.yml.getInt("create." + what + "-max", 16)
                || !clean.matches(this.yml.getString("create." + what + "-pattern", "[\\p{L}\\p{N} _-]+")) || norm(clean).isEmpty()) {
            return "cl-bad-" + what;
        }
        for (String word : this.yml.getStringList("create.banned-words")) {
            if (!norm(word).isEmpty() && norm(clean).contains(norm(word))) {
                return "cl-banned-word";
            }
        }
        return null;
    }

    /** Занять название на всю сеть. / Claim a name for the whole network. */
    private boolean claim(String key, String id) {
        try {
            String now = this.storage().getMeta(key);
            if (now != null) {
                String[] parts = now.split(";");
                if (parts[0].equals(id)) {
                    return true;
                }
                this.clans.refresh(parts[0]);
                if (this.clans.get(parts[0]) != null || System.currentTimeMillis() - (parts.length > 1 ? number(parts[1], 0) : 0) < 60_000L) {
                    return false;
                }
            }
            return this.storage().swapMeta(key, now, id + ";" + System.currentTimeMillis());
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("clans: " + exception.getMessage());
            return false;
        }
    }

    private void free(String key) {
        try {
            this.storage().setMeta(key, null);
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("clans: " + exception.getMessage());
        }
    }

    private static String nameKey(String name) {
        return "clan-name:" + norm(name);
    }

    private static String tagKey(String tag) {
        return "clan-tag:" + norm(tag);
    }

    /** Сколько ещё нельзя вступать, мс. / How long joining is still closed, ms. */
    long waiting(UUID uuid) {
        long left = number(this.data(uuid, "clan-left"), 0);
        return Math.max(0, left + (long) (this.yml.getDouble("rejoin-hours", 24) * 3_600_000L) - System.currentTimeMillis());
    }

    private final Object joining = new Object();

    /** Создать клан (в фоне). / Create a clan (background). */
    boolean create(Player player, String name, String tag) {
        UUID uuid = player.getUniqueId();
        name = name.trim();
        tag = tag.trim();
        String bad = this.badName(name, "name");
        bad = bad == null ? this.badName(tag, "tag") : bad;
        if (bad != null) {
            this.send(player, bad, "%min%", this.yml.getString("create." + (bad.endsWith("tag") ? "tag" : "name") + "-min"),
                    "%max%", this.yml.getString("create." + (bad.endsWith("tag") ? "tag" : "name") + "-max"));
            return false;
        }
        if (this.clanOf(uuid) != null) {
            this.send(player, "cl-already");
            return false;
        }
        long wait = this.waiting(uuid);
        if (wait > 0) {
            this.send(player, "cl-wait", "%time%", duration(wait));
            return false;
        }
        String group = this.group(uuid);
        if (!this.mapOk(group)) {
            this.notHere(player);
            return false;
        }
        if (this.blocked(player)) {
            return false;
        }
        Currency currency = this.plugin.service().currencyManager().primary();
        BigDecimal price = currency.scale(this.money(this.yml, "create.price", "10000"));
        String id = Long.toString(System.currentTimeMillis(), 36) + Integer.toString(java.util.concurrent.ThreadLocalRandom.current().nextInt(36 * 36), 36);
        synchronized (this.joining) {
            if (this.clanOf(uuid) != null) {
                return false;
            }
            if (!this.claim(nameKey(name), id)) {
                this.send(player, "cl-name-taken", "%name%", name);
                return false;
            }
            if (!this.claim(tagKey(tag), id)) {
                this.free(nameKey(name));
                this.send(player, "cl-name-taken", "%name%", tag);
                return false;
            }
            if (price.signum() > 0 && !this.accounts().withdraw(uuid, currency, currency.storageGroup(group), price, TxType.CLAN_IN, player.getName(), null, "clan create " + name).success()) {
                this.free(nameKey(name));
                this.free(tagKey(tag));
                this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(uuid, currency, currency.storageGroup(group))));
                return false;
            }
            Clan clan = new Clan();
            clan.id = id;
            clan.name = name;
            clan.tag = tag;
            clan.leader = uuid;
            clan.created = System.currentTimeMillis();
            clan.style = this.styles.keySet().iterator().next();
            Clan.Member member = new Clan.Member();
            member.name = player.getName();
            member.role = "leader";
            member.joined = clan.created;
            member.seen = clan.created;
            clan.members.put(uuid, member);
            if (!this.clans.add(id, clan)) {
                this.free(nameKey(name));
                this.free(tagKey(tag));
                this.accounts().deposit(uuid, currency, currency.storageGroup(group), price, TxType.DEPOSIT, "clans", null, "clan create refund");
                this.send(player, "cl-error");
                return false;
            }
            if (price.signum() > 0) {
                this.treasury().collect("clans", currency, currency.storageGroup(group), price, "clan create " + player.getName());
            }
            this.prepare(clan);
            this.forgetRequests(uuid, id);
            this.log(id, "create", player.getName(), "", "", "");
            this.plugin.audit(player.getName() + " created clan " + name + " [" + tag + "] " + id);
            if (this.yml.getBoolean("create.announce", true)) {
                this.sayMap(null, "cl-created-all", "%player%", player.getName(), "%clan%", name, "%tag%", this.tag(clan));
            } else {
                this.did(player.getUniqueId(), "clan-join", name);
                this.send(player, "cl-created", "%clan%", name, "%tag%", this.tag(clan));
            }
        }
        return true;
    }

    void prepare(Clan clan) {
        UUID id = clan.account();
        this.accounts().markNoStartingBalance(id);
        if (!this.accounts().account(id).hiddenFromTop()) {
            this.accounts().setHiddenFromTop(id, true);
        }
        this.accounts().setOnline(id, "[" + clan.tag + "]", false, null);
    }

    void notHere(Player player) {
        this.send(player, "cl-not-here", "%maps%", String.join(", ", this.maps().stream().map(map -> this.plugin.groupDisplayName(map, player)).toList()));
    }

    /** Убрать заявки игрока в другие кланы. / Drop the player's requests to other clans. */
    private void forgetRequests(UUID uuid, String except) {
        for (Clan clan : this.clans.values()) {
            if (!clan.id.equals(except) && (clan.requests.containsKey(uuid) || clan.invites.containsKey(uuid))) {
                this.clans.change(clan.id, c -> c.requests.remove(uuid) != null | c.invites.remove(uuid) != null);
            }
        }
    }

    /** Добавить в клан: null — готово, иначе ключ причины. / Add to the clan: null — done, otherwise the reason's key. */
    String add(String clanId, UUID uuid, String name) {
        synchronized (this.joining) {
            if (this.clanOf(uuid) != null) {
                return "cl-other-clan";
            }
            if (this.waiting(uuid) > 0) {
                return "cl-other-wait";
            }
            String[] reason = {"cl-error"};
            Clan done = this.clans.change(clanId, clan -> {
                if (clan.members.containsKey(uuid)) {
                    reason[0] = "cl-other-clan";
                    return false;
                }
                if (clan.members.size() >= this.level(clan).members()) {
                    reason[0] = "cl-full";
                    return false;
                }
                Clan.Member member = new Clan.Member();
                member.name = name;
                member.joined = System.currentTimeMillis();
                member.seen = member.joined;
                clan.members.put(uuid, member);
                clan.requests.remove(uuid);
                clan.invites.remove(uuid);
                return true;
            });
            if (done == null) {
                return reason[0];
            }
            this.forgetRequests(uuid, clanId);
            this.log(clanId, "join", name, "", "", "");
            this.did(uuid, "clan-join", done.name);
            this.tellClan(done, "cl-joined", "%player%", name, "%clan%", done.name);
            Player newcomer = Bukkit.getPlayer(uuid);
            if (newcomer != null && !done.rules.isBlank()) {
                this.showRules(newcomer, done); // 1.5.4: новичок сразу видит правила / a newcomer sees the rules at once
            }
            return null;
        }
    }

    /** Вступить, подать заявку или принять приглашение (в фоне). / Join, request or accept an invitation (background). */
    void join(Player player, Clan clan) {
        UUID uuid = player.getUniqueId();
        if (this.clanOf(uuid) != null) {
            this.send(player, "cl-already");
            return;
        }
        long wait = this.waiting(uuid);
        if (wait > 0) {
            this.send(player, "cl-wait", "%time%", duration(wait));
            return;
        }
        boolean invited = clan.invites.getOrDefault(uuid, 0L) > System.currentTimeMillis();
        if (invited || clan.join.equals("open")) {
            String reason = this.add(clan.id, uuid, player.getName());
            if (reason != null) {
                this.send(player, reason, "%player%", player.getName(), "%clan%", clan.name);
            }
            return;
        }
        if (clan.join.equals("invite")) {
            this.send(player, "cl-invite-only", "%clan%", clan.name);
            return;
        }
        Clan done = this.clans.change(clan.id, c -> c.requests.size() < 50 && c.requests.put(uuid, player.getName()) == null);
        this.send(player, done == null ? "cl-request-already" : "cl-request-sent", "%clan%", clan.name);
        if (done != null) {
            for (UUID one : done.members.keySet()) {
                if (this.allowed(done, one, "invite")) {
                    this.tell(one, "cl-request-new", "%player%", player.getName());
                }
            }
        }
    }

    /** Убрать из клана (сам вышел или выгнали). / Remove from the clan (left or kicked). */
    boolean remove(Clan clan, UUID uuid, String by) {
        Clan.Member member = clan.member(uuid);
        if (member == null || uuid.equals(clan.leader)) {
            return false;
        }
        String name = member.name;
        Clan done = this.clans.change(clan.id, c -> !uuid.equals(c.leader) && c.members.remove(uuid) != null);
        if (done == null) {
            return false;
        }
        this.data(uuid, "clan-left", String.valueOf(System.currentTimeMillis()));
        this.chatMode.remove(uuid);
        this.log(clan.id, by == null ? "leave" : "kick", name, "", "", by);
        this.tellClan(done, by == null ? "cl-left" : "cl-kicked", "%player%", name, "%by%", by == null ? "" : by);
        this.tell(uuid, by == null ? "cl-you-left" : "cl-you-kicked", "%clan%", done.name);
        return true;
    }

    /** Распустить: казна — по вкладам, вещи — лидеру на почту. / Disband: the bank by contributions, items to the leader's mail. */
    void disband(String id, String by) {
        this.wars.clanGone(id); // война проиграна, пока казна ещё есть / the war is lost while the bank still exists
        this.bases.clanGone(id);
        this.capture.clanGone(id);
        this.tasks.clanGone(id);
        Clan clan = this.clans.take(id);
        if (clan == null) {
            return;
        }
        this.free(nameKey(clan.name));
        this.free(tagKey(clan.tag));
        Currency money = this.plugin.service().currencyManager().primary();
        Set<String> groups = new HashSet<>();
        for (String map : this.realMaps()) {
            groups.add(money.storageGroup(map));
        }
        for (String group : groups) {
            this.share(clan, money, group, group, false);
        }
        Currency rubies = this.rubies();
        if (rubies != null) {
            this.share(clan, rubies, rubies.storageGroup(this.realMaps().get(0)), "*", "burn".equalsIgnoreCase(this.yml.getString("rubies.on-disband", "return")));
        }
        for (String map : this.realMaps()) {
            String key = ClanVaults.key(id, map);
            this.vaults.closeAll(key);
            ClanVaults.Vault vault = this.vaultData.take(key);
            if (vault != null) {
                vault.items.values().forEach(item -> this.plugin.extras().auction().addMail(clan.leader, map, item, clan.name, "clan"));
            }
        }
        this.logs.take(id);
        this.tellClan(clan, "cl-disbanded", "%clan%", clan.name, "%by%", by);
        this.plugin.audit(by + " disbanded clan " + clan.name + " [" + clan.tag + "] " + id);
    }

    private void share(Clan clan, Currency currency, String group, String key, boolean burn) {
        UUID account = clan.account();
        BigDecimal all = this.accounts().balance(account, currency, group);
        if (all.signum() <= 0 || !this.accounts().withdraw(account, currency, group, all, TxType.WITHDRAW, "clans", null, "clan disband").success() || burn) {
            return;
        }
        BigDecimal sum = BigDecimal.ZERO;
        for (Clan.Member member : clan.members.values()) {
            sum = sum.add(member.given.getOrDefault(key, BigDecimal.ZERO));
        }
        BigDecimal rest = all;
        if (sum.signum() > 0) {
            for (Map.Entry<UUID, Clan.Member> entry : clan.members.entrySet()) {
                BigDecimal part = currency.scale(all.multiply(entry.getValue().given.getOrDefault(key, BigDecimal.ZERO)).divide(sum, 8, java.math.RoundingMode.DOWN)).min(rest);
                if (part.signum() > 0) {
                    rest = rest.subtract(part);
                    this.accounts().deposit(entry.getKey(), currency, group, part, TxType.CLAN_OUT, "clans", account, "clan disband " + clan.name);
                    this.tell(entry.getKey(), "cl-share", "%amount%", currency.format(part), "%clan%", clan.name);
                }
            }
        }
        if (rest.signum() > 0) {
            this.accounts().deposit(clan.leader, currency, group, rest, TxType.CLAN_OUT, "clans", account, "clan disband " + clan.name);
        }
    }

    // ------------------------------------------------------------------ the bank

    BigDecimal bank(Clan clan, String group) {
        Currency currency = this.plugin.service().currencyManager().primary();
        return this.accounts().balance(clan.account(), currency, currency.storageGroup(group));
    }

    BigDecimal rubies(Clan clan) {
        Currency currency = this.rubies();
        return currency == null ? BigDecimal.ZERO : this.accounts().balance(clan.account(), currency, currency.storageGroup(this.realMaps().get(0)));
    }

    /** Сколько ещё войдёт в казну; null — сколько угодно. / How much more fits into the bank; null — any amount. */
    BigDecimal room(Clan clan, String group) {
        BigDecimal cap = this.level(clan).bank();
        return cap.signum() < 0 ? null : cap.subtract(this.bank(clan, group)).max(BigDecimal.ZERO);
    }

    /** Положить (в фоне). / Deposit (background). */
    void deposit(Player player, BigDecimal amount) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        String group = this.group(uuid);
        if (!this.bankReady(player, clan, group) || !this.plugin.canSendMoney(player)) {
            return;
        }
        BigDecimal room = this.room(clan, group);
        if (room != null && amount.compareTo(room) > 0) {
            this.send(player, "cl-bank-full", "%room%", this.primary0().format(room));
            return;
        }
        Currency currency = this.primary0();
        if (this.put(clan, uuid, player.getName(), currency, currency.storageGroup(group), amount, "bank-in", group)) {
            this.send(player, "clan-deposited", "%amount%", currency.format(amount), "%clan%", clan.name, "%balance%", currency.format(this.bank(clan, group)));
        } else {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(uuid, currency, currency.storageGroup(group))));
        }
    }

    /** 1.5.3: клан платит из казны карты; false — денег нет. Деньги идут в казну сервера, кроме ставок. / The clan pays from the map's bank. */
    boolean spend(Clan clan, String group, BigDecimal price, String who, String kind, String extra) {
        Currency currency = this.primary0();
        BigDecimal amount = currency.scale(price);
        if (amount.signum() <= 0) {
            return true;
        }
        String storage = currency.storageGroup(group);
        this.prepare(clan);
        if (clan.frozen || !this.accounts().withdraw(clan.account(), currency, storage, amount, TxType.WITHDRAW, who.isEmpty() ? "clans" : who, null, "clan " + kind).success()) {
            return false;
        }
        if (!kind.equals("war-stake")) {
            this.treasury().collect("clans", currency, storage, amount, kind + " " + clan.name);
        }
        this.log(clan.id, kind, who, "-" + Text.strip(currency.format(amount)) + (extra.isEmpty() ? "" : " " + extra), group, "");
        this.dropTops();
        return true;
    }

    /** Деньги в казну карты: награды, ставки, доход (потолок не мешает). / Money into the map's bank: rewards, stakes, income (no ceiling). */
    void income(Clan clan, String group, BigDecimal value, String kind, String extra) {
        Currency currency = this.primary0();
        BigDecimal amount = currency.scale(value);
        if (amount.signum() <= 0) {
            return;
        }
        this.prepare(clan);
        this.accounts().deposit(clan.account(), currency, currency.storageGroup(group), amount, TxType.DEPOSIT, "clans", null, "clan " + kind);
        this.log(clan.id, kind, "", "+" + Text.strip(currency.format(amount)) + (extra.isEmpty() ? "" : " " + extra), group, "");
        this.dropTops();
    }

    void dropTops() {
        this.tops.clear();
    }

    /** Опыт клану за задания: дневной лимит игроков его не касается. / Clan XP for tasks: players' daily limits don't matter. */
    void addXp(Clan clan, int xp) {
        if (xp <= 0) {
            return;
        }
        int before = this.level(clan).number();
        Clan done = this.clans.change(clan.id, c -> (c.xp += xp) > 0);
        this.levelUp(done, before);
    }

    private void levelUp(Clan done, int before) {
        if (done != null && this.level(done).number() > before) {
            this.log(done.id, "level", "", String.valueOf(this.level(done).number()), "", "");
            this.sayMap(null, "cl-level-up", "%clan%", done.name, "%level%", String.valueOf(this.level(done).number()));
        }
    }

    /** Из участников с одного IP считается один — кто принёс больше опыта. / Of members on one IP only the one with more XP counts. */
    boolean counts(Clan clan, UUID uuid) {
        if (this.yml.getBoolean("xp.count-same-ip", false)) {
            return true;
        }
        long own = clan.member(uuid) == null ? 0 : clan.member(uuid).xp;
        for (Map.Entry<UUID, Clan.Member> other : clan.members.entrySet()) {
            boolean older = other.getValue().xp > own || other.getValue().xp == own && other.getKey().compareTo(uuid) < 0;
            if (!other.getKey().equals(uuid) && older && this.plugin.extras().altGuard().sameIp(uuid, other.getKey())) {
                return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------ 1.5.3: boosters and salaries

    /** Множитель усилителя клана на карте игрока. / The clan booster's multiplier on the player's map. */
    public double boost(UUID uuid) {
        Clan clan = uuid == null || !this.part("boosters") ? null : this.clanOf(uuid);
        return clan == null || clan.boosts.isEmpty() ? 1 : boost(clan, this.group(uuid));
    }

    static double boost(Clan clan, String group) {
        String text = clan.boosts.get(group);
        int cut = text == null ? -1 : text.indexOf(';');
        return cut > 0 && Long.parseLong(text.substring(cut + 1)) > System.currentTimeMillis() ? Double.parseDouble(text.substring(0, cut)) : 1;
    }

    static long boostEnds(Clan clan, String group) {
        String text = clan.boosts.get(group);
        return text == null ? 0 : Long.parseLong(text.substring(text.indexOf(';') + 1));
    }

    /** Купить усилитель клану (в фоне). / Buy a booster for the clan (background). */
    void buyBoost(Player player, String id) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        ConfigurationSection one = this.yml.getConfigurationSection("boosters.list." + id);
        String group = this.group(uuid);
        if (clan == null || one == null || !this.part("boosters")) {
            this.send(player, clan == null ? "clan-none" : "feature-disabled");
            return;
        }
        if (!this.mapOk(group)) {
            this.notHere(player);
            return;
        }
        boolean donate = !one.getString("currency", "").isBlank();
        if (!donate && !this.allowed(clan, uuid, "upgrade")) {
            this.send(player, "cl-no-right");
            return;
        }
        double times = Math.max(1, one.getDouble("multiplier", 1.25));
        long length = Math.max(1, one.getLong("minutes", 60)) * 60_000L;
        long most = Math.max(1, this.yml.getLong("boosters.max-hours", 24)) * 3_600_000L;
        Predicate<Clan> apply = c -> {
            long now = System.currentTimeMillis();
            long ends = boostEnds(c, group);
            double have = boost(c, group);
            if (ends > now && have != times || Math.max(now, ends) + length > now + most) {
                return false;
            }
            c.boosts.put(group, times + ";" + (Math.max(now, ends) + length));
            return true;
        };
        if (boostEnds(clan, group) > System.currentTimeMillis() && boost(clan, group) != times) {
            this.send(player, "cl-boost-other", "%multiplier%", Boosters.format(boost(clan, group)), "%time%", duration(boostEnds(clan, group) - System.currentTimeMillis()));
            return;
        }
        BigDecimal price = this.money(one, "price", "0");
        if (donate) {
            if (!this.buy(player, price, "boost", apply)) {
                return;
            }
        } else {
            if (!this.spend(clan, group, price, player.getName(), "boost", "x" + Boosters.format(times))) {
                this.send(player, "clan-not-enough", "%balance%", this.primary0().format(this.bank(clan, group)));
                return;
            }
            if (this.clans.change(clan.id, apply) == null) {
                this.income(clan, group, price, "refund", "");
                this.send(player, "cl-boost-long", "%hours%", String.valueOf(most / 3_600_000L));
                return;
            }
        }
        this.tellClan(clan, "cl-boost-on", "%player%", player.getName(), "%multiplier%", Boosters.format(times), "%time%", (length / 60_000L) + "m",
                "%map%", com.igrobar.ibeconomy.network.NetworkSync.map(group));
    }

    /** Зарплата роли на этой карте; 0 — убрать. / A role's salary on this map; 0 — none. */
    void setSalary(Player player, String role, BigDecimal value) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        String group = this.group(uuid);
        BigDecimal max = this.money(this.yml, "salaries.max", "50000");
        if (clan == null || !this.part("salaries") || !uuid.equals(clan.leader)) {
            this.send(player, clan == null ? "clan-none" : !uuid.equals(clan.leader) ? "cl-leader-only" : "feature-disabled");
            return;
        }
        if (!this.mapOk(group)) {
            this.notHere(player);
            return;
        }
        Currency currency = this.primary0();
        BigDecimal amount = currency.scale(value.max(BigDecimal.ZERO));
        if (amount.compareTo(max) > 0) {
            this.send(player, "cl-salary-max", "%max%", currency.format(max));
            return;
        }
        long next = System.currentTimeMillis() + Math.max(1, this.yml.getLong("salaries.every-days", 7)) * DAY;
        this.plugin.tasks().async(() -> {
            this.clans.change(clan.id, c -> {
                if (amount.signum() == 0) {
                    c.salaries.remove(group + "#" + role);
                } else {
                    c.salaries.put(group + "#" + role, amount);
                    c.payday.putIfAbsent(group, next);
                }
                return true;
            });
            this.tellClan(clan, "cl-salary-set", "%role%", Text.strip(this.roleName(clan, role, player)), "%amount%", currency.format(amount), "%map%",
                    com.igrobar.ibeconomy.network.NetworkSync.map(group));
        });
    }

    private void paySalaries() {
        if (!this.part("salaries") || !this.primary()) {
            return;
        }
        long now = System.currentTimeMillis();
        long every = Math.max(1, this.yml.getLong("salaries.every-days", 7)) * DAY;
        long away = Math.max(1, this.yml.getLong("salaries.away-days", 7)) * DAY;
        Currency currency = this.primary0();
        for (Clan clan : this.clans.values()) {
            for (Map.Entry<String, Long> day : clan.payday.entrySet()) {
                String group = day.getKey();
                if (day.getValue() > now) {
                    continue;
                }
                Map<UUID, BigDecimal> list = new LinkedHashMap<>();
                BigDecimal sum = BigDecimal.ZERO;
                for (Map.Entry<UUID, Clan.Member> member : clan.members.entrySet()) {
                    BigDecimal amount = clan.salaries.get(group + "#" + (member.getKey().equals(clan.leader) ? "leader" : member.getValue().role));
                    if (amount != null && (now - member.getValue().seen < away || Bukkit.getPlayer(member.getKey()) != null)) {
                        list.put(member.getKey(), amount);
                        sum = sum.add(amount);
                    }
                }
                boolean rich = this.bank(clan, group).compareTo(sum) >= 0;
                long was = day.getValue();
                // сначала срок, потом деньги: сбой не заплатит дважды / the date first: a crash won't pay twice
                if (this.clans.change(clan.id, c -> {
                    if (c.payday.getOrDefault(group, 0L) != was) {
                        return false;
                    }
                    if (list.isEmpty() && c.salaries.keySet().stream().noneMatch(key -> key.startsWith(group + "#"))) {
                        c.payday.remove(group);
                    } else {
                        c.payday.put(group, rich ? now + every : now + DAY);
                    }
                    return true;
                }) == null) {
                    continue;
                }
                if (!rich) {
                    this.tell(clan.leader, "cl-salary-poor", "%amount%", currency.format(sum), "%map%", com.igrobar.ibeconomy.network.NetworkSync.map(group));
                    continue;
                }
                String storage = currency.storageGroup(group);
                list.forEach((uuid, amount) -> {
                    if (!clan.frozen && this.accounts().withdraw(clan.account(), currency, storage, amount, TxType.WITHDRAW, "clans", uuid, "clan salary").success()) {
                        this.accounts().deposit(uuid, currency, storage, amount, TxType.CLAN_OUT, "clans", clan.account(), "clan salary " + clan.name);
                        this.log(clan.id, "salary", clan.member(uuid) == null ? "" : clan.member(uuid).name, Text.strip(currency.format(amount)), group, "");
                        this.tell(uuid, "cl-salary-got", "%amount%", currency.format(amount), "%map%", com.igrobar.ibeconomy.network.NetworkSync.map(group));
                    }
                });
                this.dropTops();
            }
        }
    }

    /** Премия каждому, кроме себя: из дневного лимита снятия (в фоне). / A bonus to everyone else: counts towards the daily limit (background). */
    void bonus(Player player, BigDecimal amount) {
        Clan clan = this.clanOf(player.getUniqueId());
        if (clan != null) {
            for (UUID uuid : List.copyOf(clan.members.keySet())) {
                if (!uuid.equals(player.getUniqueId())) {
                    this.withdraw(player, amount, uuid);
                }
            }
        }
    }

    // ------------------------------------------------------------------ 1.5.3: the alliance chat and the hall of fame

    void allyChat(Player player, String message) {
        Clan clan = this.clanOf(player.getUniqueId());
        if (clan == null || !this.part("alliances")) {
            this.send(player, clan == null ? "clan-none" : "feature-disabled");
            return;
        }
        if (this.wars.circle(clan).size() < 2) {
            this.send(player, "cl-ally-none");
            return;
        }
        String clean = Text.strip(message).replace("§", "");
        this.allyHere(clan.id, player.getName(), clean);
        if (this.network() != null) {
            this.network().action("ally-chat", clan.id, player.getName(), clean);
        }
    }

    private void allyHere(String id, String name, String message) {
        Clan clan = this.clans.get(id);
        if (clan == null) {
            return;
        }
        String line = Text.color(this.yml.getString("alliances.chat-format", "&8[&dAlly&8] [%tag%&8] &f%player%&8: &d%message%").replace("%tag%", "&f" + clan.tag)
                .replace("%player%", name)).replace("%message%", message);
        Set<UUID> hear = new HashSet<>();
        this.wars.circle(clan).forEach(one -> hear.addAll(one.members.keySet()));
        for (Player online : Bukkit.getOnlinePlayers()) {
            boolean own = hear.contains(online.getUniqueId());
            if (own || this.spies.contains(online.getUniqueId())) {
                online.sendMessage((own ? "" : "§8[spy] ") + line);
            }
        }
    }

    /** Прошлые сезоны, новые сверху; group "*" — все карты. / Past seasons, newest first; group "*" — every map. */
    List<String[]> fame(String group) {
        return this.fame.values().stream().filter(row -> row.length >= 5 && ("*".equals(group) || row[0].equalsIgnoreCase(group)))
                .sorted(Comparator.comparingLong((String[] row) -> Long.parseLong(row[1])).reversed()).toList();
    }

    private void crownSeason(String map, String storage, Map<String, BigDecimal> before) {
        if (!this.yml.getBoolean("fame.enabled", true)) {
            return;
        }
        List<Map.Entry<String, BigDecimal>> best = before.entrySet().stream().filter(e -> e.getValue().signum() > 0 && this.clans.get(e.getKey()) != null)
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed()).limit(3).toList();
        if (best.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        List<String> row = new ArrayList<>(List.of(map, String.valueOf(now)));
        List<?> prizes = this.yml.getList("fame.prizes", List.of());
        Currency currency = this.primary0();
        for (int i = 0; i < best.size(); i++) {
            Clan clan = this.clans.get(best.get(i).getKey());
            row.addAll(List.of(clan.name, clan.tag, best.get(i).getValue().toPlainString()));
            BigDecimal prize = i < prizes.size() ? com.igrobar.ibeconomy.util.Money.parse(String.valueOf(prizes.get(i))) : null;
            if (prize != null && prize.signum() > 0) {
                this.income(clan, map, prize, "fame", "#" + (i + 1));
            }
            this.tellClan(clan, "cl-fame-place", "%place%", String.valueOf(i + 1), "%map%", com.igrobar.ibeconomy.network.NetworkSync.map(map),
                    "%prize%", currency.format(prize == null ? BigDecimal.ZERO : prize));
        }
        this.fame.keep(map + ":" + now, row.toArray(new String[0]));
    }

    /** Строки голограммы {clans:fame:5}. / Rows of the hologram {clans:fame:5}. */
    private List<String[]> fameRows(String group, int size) {
        List<String[]> out = new ArrayList<>();
        for (String[] row : this.fame(group)) {
            for (int i = 2; i + 2 < row.length && out.size() < size; i += 3) {
                out.add(new String[] {"&8[&f" + row[i + 1] + "&8] &f" + row[i], this.primary0().format(new BigDecimal(row[i + 2]))});
            }
            break; // последний сезон / the last season
        }
        return out;
    }

    Currency primary0() {
        return this.plugin.service().currencyManager().primary();
    }

    private boolean put(Clan clan, UUID uuid, String name, Currency currency, String storage, BigDecimal amount, String kind, String group) {
        UUID account = clan.account();
        this.prepare(clan);
        if (!this.accounts().withdraw(uuid, currency, storage, amount, TxType.CLAN_IN, name, account, "clan " + clan.name).success()) {
            return false;
        }
        this.accounts().deposit(account, currency, storage, amount, TxType.DEPOSIT, name, uuid, "clan " + kind);
        String key = kind.equals("rubies-in") ? "*" : storage;
        this.clans.change(clan.id, c -> {
            Clan.Member member = c.member(uuid);
            if (member == null) {
                return false;
            }
            member.given.merge(key, amount, BigDecimal::add);
            return true;
        });
        this.log(clan.id, kind, name, Text.strip(currency.format(amount)), group, "");
        this.tops.clear();
        return true;
    }

    private boolean bankReady(Player player, Clan clan, String group) {
        if (clan == null) {
            this.send(player, "clan-none");
            return false;
        }
        if (!this.yml.getBoolean("bank.enabled", true)) {
            this.send(player, "feature-disabled");
            return false;
        }
        if (!this.mapOk(group)) {
            this.notHere(player);
            return false;
        }
        return !this.blocked(player);
    }

    /** Снять (в фоне); to — кому, null — себе. / Withdraw (background); to — to whom, null — to oneself. */
    void withdraw(Player player, BigDecimal amount, UUID to) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        String group = this.group(uuid);
        if (!this.bankReady(player, clan, group)) {
            return;
        }
        if (!this.allowed(clan, uuid, "withdraw")) {
            this.send(player, "cl-no-right");
            return;
        }
        if (clan.frozen) {
            this.send(player, "cl-frozen");
            return;
        }
        UUID target = to == null ? uuid : to;
        if (clan.member(target) == null) {
            this.send(player, "cl-not-member");
            return;
        }
        Currency currency = this.primary0();
        String storage = currency.storageGroup(group);
        boolean limited = this.yml.getBoolean("bank.count-pay-limit", true) && this.plugin.extras().payLimit().enabled();
        if (limited && !this.plugin.extras().payLimit().allow(player, currency, amount)) {
            return;
        }
        BigDecimal[] left = {null};
        Clan reserved = this.clans.change(clan.id, c -> {
            Clan.Member member = c.member(uuid);
            if (member == null || c.frozen || !this.allowed(c, uuid, "withdraw")) {
                return false;
            }
            BigDecimal limit = this.limit(c, uuid.equals(c.leader) ? "leader" : member.role);
            BigDecimal took = member.tookDay.equals(today()) ? member.took.getOrDefault(storage, BigDecimal.ZERO) : BigDecimal.ZERO;
            if (limit.signum() >= 0 && took.add(amount).compareTo(limit) > 0) {
                left[0] = limit.subtract(took).max(BigDecimal.ZERO);
                return false;
            }
            if (!member.tookDay.equals(today())) {
                member.took.clear();
                member.tookDay = today();
            }
            member.took.put(storage, took.add(amount));
            return true;
        });
        if (reserved == null) {
            this.send(player, left[0] == null ? "cl-no-right" : "cl-day-limit", "%left%", left[0] == null ? "" : currency.format(left[0]));
            return;
        }
        UUID account = clan.account();
        if (!this.accounts().withdraw(account, currency, storage, amount, TxType.WITHDRAW, player.getName(), target, "clan " + clan.name).success()) {
            this.clans.change(clan.id, c -> {
                Clan.Member member = c.member(uuid);
                if (member == null || !member.took.containsKey(storage)) {
                    return false;
                }
                member.took.put(storage, member.took.get(storage).subtract(amount).max(BigDecimal.ZERO));
                return true;
            });
            this.send(player, "clan-not-enough", "%balance%", currency.format(this.bank(clan, group)));
            return;
        }
        this.accounts().deposit(target, currency, storage, amount, TxType.CLAN_OUT, player.getName(), account, "clan " + clan.name);
        if (limited) {
            this.plugin.extras().payLimit().add(uuid, currency, amount);
        }
        this.tops.clear();
        String name = clan.member(target).name;
        this.log(clan.id, to == null ? "bank-out" : "bank-pay", player.getName(), Text.strip(currency.format(amount)) + (to == null ? "" : " → " + name), group, "");
        if (to == null) {
            this.send(player, "clan-withdrawn", "%amount%", currency.format(amount), "%clan%", clan.name, "%balance%", currency.format(this.bank(clan, group)));
        } else {
            this.send(player, "cl-paid", "%player%", name, "%amount%", currency.format(amount));
            this.tell(target, "cl-got-paid", "%player%", player.getName(), "%amount%", currency.format(amount), "%map%", com.igrobar.ibeconomy.network.NetworkSync.map(group));
        }
    }

    /** Донат-валюта в клан: обратно её не снять. / Donation currency into the clan: it can't be taken back. */
    void giveRubies(Player player, BigDecimal amount) {
        Clan clan = this.clanOf(player.getUniqueId());
        Currency currency = this.rubies();
        if (clan == null || currency == null) {
            this.send(player, clan == null ? "clan-none" : "feature-disabled");
            return;
        }
        if (this.blocked(player) || !this.plugin.canSendMoney(player)) {
            return;
        }
        String storage = currency.storageGroup(this.realMaps().get(0));
        if (this.put(clan, player.getUniqueId(), player.getName(), currency, storage, amount, "rubies-in", "")) {
            this.tellClan(clan, "cl-rubies-given", "%player%", player.getName(), "%amount%", currency.format(amount));
        } else {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, storage)));
        }
    }

    /** Покупка клана за донат-валюту: apply меняет клан, если ещё можно. / A clan purchase: apply changes the clan while still possible. */
    boolean buy(Player player, BigDecimal price, String what, Predicate<Clan> apply) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        Currency currency = this.rubies();
        if (clan == null || !uuid.equals(clan.leader)) {
            this.send(player, "cl-leader-only");
            return false;
        }
        if (currency == null) {
            this.send(player, "feature-disabled");
            return false;
        }
        String storage = currency.storageGroup(this.realMaps().get(0));
        BigDecimal cost = currency.scale(price);
        this.prepare(clan);
        if (cost.signum() > 0 && !this.accounts().withdraw(clan.account(), currency, storage, cost, TxType.WITHDRAW, player.getName(), null, "clan buy " + what).success()) {
            this.send(player, "cl-rubies-short", "%price%", currency.format(cost), "%balance%", currency.format(this.rubies(clan)));
            return false;
        }
        Clan done = this.clans.change(clan.id, apply);
        if (done == null) {
            if (cost.signum() > 0) {
                this.accounts().deposit(clan.account(), currency, storage, cost, TxType.DEPOSIT, "clans", null, "clan buy refund");
            }
            this.send(player, "cl-error");
            return false;
        }
        if (cost.signum() > 0) {
            this.log(clan.id, "rubies-out", player.getName(), Text.strip(currency.format(cost)) + " " + what, "", "");
        }
        this.tellClan(done, "cl-bought", "%player%", player.getName(), "%price%", currency.format(cost));
        return true;
    }

    /** Поменять стиль тега (купить, если ещё не куплен). / Change the tag style (buying it if it isn't owned yet). */
    void style(Player player, Style style) {
        Clan clan = this.clanOf(player.getUniqueId());
        if (clan == null || !player.getUniqueId().equals(clan.leader)) {
            this.send(player, clan == null ? "clan-none" : "cl-leader-only");
            return;
        }
        if (!style.permission().isBlank() && !player.hasPermission(style.permission())) {
            this.send(player, "no-permission");
            return;
        }
        if (style.price().signum() <= 0 || clan.owned.contains("style:" + style.id())) {
            Clan done = this.clans.change(clan.id, c -> {
                c.style = style.id();
                return true;
            });
            if (done != null) {
                this.send(player, "cl-style-set", "%tag%", this.tag(done));
            }
            return;
        }
        this.buy(player, style.price(), "tag " + style.id(), c -> {
            c.owned.add("style:" + style.id());
            c.style = style.id();
            return true;
        });
    }

    /** Переименовать: лидер — за донат-валюту, админ — бесплатно. / Rename: the leader for donation currency, an admin for free. */
    boolean rename(CommandSender sender, Clan clan, String name, String tag, boolean free) {
        String bad = this.badName(name, "name");
        bad = bad == null ? this.badName(tag, "tag") : bad;
        if (bad != null && !free) {
            this.send(sender, bad, "%min%", this.yml.getString("create." + (bad.endsWith("tag") ? "tag" : "name") + "-min"),
                    "%max%", this.yml.getString("create." + (bad.endsWith("tag") ? "tag" : "name") + "-max"));
            return false;
        }
        String oldName = clan.name;
        String oldTag = clan.tag;
        if (!this.claim(nameKey(name), clan.id)) {
            this.send(sender, "cl-name-taken", "%name%", name);
            return false;
        }
        if (!this.claim(tagKey(tag), clan.id)) {
            if (!norm(oldName).equals(norm(name))) {
                this.free(nameKey(name));
            }
            this.send(sender, "cl-name-taken", "%name%", tag);
            return false;
        }
        Predicate<Clan> apply = c -> {
            c.name = name.trim();
            c.tag = tag.trim();
            return true;
        };
        boolean done = free ? this.clans.change(clan.id, apply) != null
                : this.buy((Player) sender, this.money(this.yml, "rubies.rename-price", "100"), "rename", apply);
        // занятое, но больше не нужное имя освобождается / the name that is no longer used is freed
        String unusedName = done ? oldName : name;
        String unusedTag = done ? oldTag : tag;
        if (!norm(oldName).equals(norm(name))) {
            this.free(nameKey(unusedName));
        }
        if (!norm(oldTag).equals(norm(tag))) {
            this.free(tagKey(unusedTag));
        }
        if (done) {
            this.log(clan.id, "rename", sender.getName(), oldName + " → " + name, "", "");
            this.prepare(this.clans.get(clan.id));
        }
        return done;
    }

    // ------------------------------------------------------------------ XP, kills, percent of earnings

    /** Событие игрока: продажа, руда, убийство, задание, минута в игре. / A player's event: a sale, ore, a kill, a quest, a minute online. */
    void event(UUID uuid, String group, String type, double amount) {
        if (!this.active() || amount <= 0 || !this.clanOf.containsKey(uuid) || !this.mapOk(group)) {
            return;
        }
        ConfigurationSection source = this.yml.getConfigurationSection("xp.sources." + type);
        if (source != null) {
            double xp = amount / Math.max(0.001, source.getDouble("each", 1)) * source.getDouble("xp", 1);
            this.points.merge(uuid.toString(), xp, Double::sum);
        }
        this.tasks.event(uuid, this.clanOf.get(uuid), group, type, amount);
        if (type.equals("player-kill")) {
            this.kills.merge(this.clanOf.get(uuid) + "|" + group, (long) amount, Long::sum);
        }
    }

    /** Игрок что-то заработал: процент — в казну. / The player earned something: a percent goes to the bank. */
    public void earned(UUID uuid, Currency currency, String group, TxType type, BigDecimal oldBalance, BigDecimal newBalance) {
        if (!this.active() || newBalance.compareTo(oldBalance) <= 0 || currency != this.primary0() || !this.yml.getBoolean("bank.percent.enabled", true)) {
            return;
        }
        Clan clan = this.clanOf(uuid);
        if (clan == null || clan.percent <= 0 || !this.yml.getStringList("bank.percent.types").contains(type.name())) {
            return;
        }
        int percent = Math.min(clan.percent, this.yml.getInt("bank.percent.max", 10));
        this.percents.merge(uuid + "|" + group, percent(newBalance.subtract(oldBalance), BigDecimal.valueOf(percent)), BigDecimal::add);
    }

    /** Записать накопленное (раз в минуту и при выключении). / Write down what was collected (every minute and on shutdown). */
    void flush() {
        Currency currency = this.primary0();
        for (String key : List.copyOf(this.percents.keySet())) {
            BigDecimal amount = currency.scale(this.percents.getOrDefault(key, BigDecimal.ZERO));
            if (amount.signum() <= 0) {
                continue;
            }
            this.percents.remove(key);
            UUID uuid = UUID.fromString(key.substring(0, 36));
            String group = key.substring(37);
            Clan clan = this.clanOf(uuid);
            BigDecimal room = clan == null ? null : this.room(clan, group);
            if (clan != null && (room == null || room.signum() > 0)) {
                this.put(clan, uuid, clan.member(uuid).name, currency, group, room == null ? amount : amount.min(room), "percent", group);
            }
        }
        this.tasks.flush();
        Map<String, Map<UUID, Integer>> gained = new HashMap<>();
        for (String key : List.copyOf(this.points.keySet())) {
            double have = this.points.getOrDefault(key, 0.0);
            int whole = (int) have;
            UUID uuid = UUID.fromString(key);
            String clan = this.clanOf.get(uuid);
            if (clan == null) {
                this.points.remove(key);
            } else if (whole > 0) {
                this.points.merge(key, -(double) whole, Double::sum);
                gained.computeIfAbsent(clan, id -> new HashMap<>()).put(uuid, whole);
            }
        }
        Map<String, Map<String, Long>> killed = new HashMap<>();
        for (String key : List.copyOf(this.kills.keySet())) {
            Long count = this.kills.remove(key);
            int bar = key.indexOf('|');
            if (count != null) {
                killed.computeIfAbsent(key.substring(0, bar), id -> new HashMap<>()).put(key.substring(bar + 1), count);
            }
        }
        Set<String> touched = new HashSet<>(gained.keySet());
        touched.addAll(killed.keySet());
        int cap = this.yml.getInt("xp.daily-limit-per-player", 100);
        for (String id : touched) {
            Clan known = this.clans.get(id);
            if (known == null) {
                continue;
            }
            Map<UUID, Integer> xp = new HashMap<>(gained.getOrDefault(id, Map.of()));
            xp.keySet().removeIf(uuid -> !this.counts(known, uuid)); // с одного IP опыт приносит один / of players on one IP only one counts
            int before = this.level(known).number();
            Clan done = this.clans.change(id, clan -> {
                boolean changed = false;
                for (Map.Entry<UUID, Integer> entry : xp.entrySet()) {
                    Clan.Member member = clan.member(entry.getKey());
                    if (member == null) {
                        continue;
                    }
                    if (!member.xpDay.equals(today())) {
                        member.xpDay = today();
                        member.xpToday = 0;
                    }
                    int add = cap <= 0 ? entry.getValue() : Math.min(entry.getValue(), cap - member.xpToday);
                    if (add > 0) {
                        member.xpToday += add;
                        member.xp += add;
                        clan.xp += add;
                        changed = true;
                    }
                }
                for (Map.Entry<String, Long> entry : killed.getOrDefault(id, Map.of()).entrySet()) {
                    clan.kills.merge(entry.getKey(), entry.getValue(), Long::sum);
                    changed = true;
                }
                return changed;
            });
            this.levelUp(done, before);
        }
    }

    @Override
    public void minute() {
        if (!this.active()) {
            return;
        }
        this.flush();
        this.vaults.minute();
        this.fees();
        this.bases.minute();
        this.wars.minute();
        this.capture.minute();
        this.paySalaries();
        long now = System.currentTimeMillis();
        long novice = (long) (this.yml.getDouble("novice-days", 3) * DAY);
        if (now - this.lastInactive < 3_600_000L || !this.primary()) {
            return;
        }
        this.lastInactive = now;
        long leaderDays = this.yml.getLong("inactive.leader-days", 30);
        long disbandDays = this.yml.getLong("inactive.disband-days", 0);
        for (Clan clan : this.clans.values()) {
            // игрок вдруг оказался в двух кланах (сеть) — остаётся в том, где он раньше / a player in two clans (network) stays in the older one
            for (UUID uuid : List.copyOf(clan.members.keySet())) {
                String other = this.clanOf.get(uuid);
                Clan second = other == null || other.equals(clan.id) ? null : this.clans.get(other);
                if (second != null && second.member(uuid) != null && !uuid.equals(clan.leader)
                        && (uuid.equals(second.leader) || second.member(uuid).joined <= clan.member(uuid).joined)) {
                    this.clans.change(clan.id, c -> c.members.remove(uuid) != null);
                }
            }
            for (UUID online : clan.members.keySet()) {
                if (Bukkit.getPlayer(online) != null) {
                    clan.member(online).seen = now;
                }
            }
            long last = clan.members.values().stream().mapToLong(m -> m.seen).max().orElse(now);
            if (disbandDays > 0 && now - last > disbandDays * DAY) {
                this.disband(clan.id, "inactive");
                continue;
            }
            this.clans.change(clan.id, c -> {
                boolean changed = c.invites.values().removeIf(until -> until < now);
                if (novice > 0) {
                    for (Clan.Member member : c.members.values()) {
                        if (member.role.equals("novice") && now - member.joined > novice) {
                            member.role = "member";
                            changed = true;
                        }
                    }
                }
                Clan.Member leader = c.member(c.leader);
                if (leaderDays > 0 && (leader == null || now - leader.seen > leaderDays * DAY)) {
                    UUID next = c.members.entrySet().stream().filter(e -> !e.getKey().equals(c.leader) && now - e.getValue().seen < leaderDays * DAY)
                            .max(Comparator.comparingInt((Map.Entry<UUID, Clan.Member> e) -> Clan.rank(e.getValue().role)).thenComparingLong(e -> e.getValue().xp))
                            .map(Map.Entry::getKey).orElse(null);
                    if (next != null) {
                        this.crown(c, next);
                        this.plugin.audit("Clan " + c.name + ": the leader is away, " + c.member(next).name + " leads now");
                        changed = true;
                    }
                }
                return changed;
            });
        }
    }

    void crown(Clan clan, UUID next) {
        Clan.Member old = clan.member(clan.leader);
        if (old != null) {
            old.role = "deputy";
        }
        clan.leader = next;
        clan.member(next).role = "leader";
    }

    /** Взносы участников, которые сейчас на картах. / Fees of members who are on the maps now. */
    private void fees() {
        if (!this.yml.getBoolean("bank.fee.enabled", true)) {
            return;
        }
        Currency currency = this.primary0();
        long now = System.currentTimeMillis();
        long every = Math.max(1, this.yml.getLong("bank.fee.every-days", 7)) * DAY;
        for (Player player : Bukkit.getOnlinePlayers()) {
            UUID uuid = player.getUniqueId();
            Clan clan = this.clanOf(uuid);
            String group = this.group(uuid);
            BigDecimal amount = clan == null || !this.mapOk(group) ? null : clan.fees.get(group);
            Clan.Member member = clan == null ? null : clan.member(uuid);
            if (amount == null || amount.signum() <= 0 || member == null || member.fee.getOrDefault(group, 0L) > now) {
                continue;
            }
            boolean first = !member.fee.containsKey(group);
            this.clans.change(clan.id, c -> c.member(uuid) != null && c.member(uuid).fee.put(group, now + every) != Long.valueOf(-1));
            if (first) {
                this.send(player, "cl-fee-soon", "%amount%", currency.format(amount), "%days%", String.valueOf(every / DAY));
                continue;
            }
            BigDecimal room = this.room(clan, group);
            if (room != null && room.compareTo(amount) < 0) {
                continue;
            }
            this.send(player, this.put(clan, uuid, player.getName(), currency, currency.storageGroup(group), currency.scale(amount), "fee", group)
                    ? "clan-tax-paid" : "clan-tax-failed", "%amount%", currency.format(amount), "%clan%", clan.name);
        }
    }

    // ------------------------------------------------------------------ homes

    int homesAllowed(Clan clan) {
        return this.level(clan).homes() + (clan.owned.contains("home") ? 1 : 0);
    }

    void setHome(Player player, int number) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        String group = this.group(uuid);
        if (clan == null || !this.yml.getBoolean("home.enabled", true)) {
            this.send(player, clan == null ? "clan-none" : "feature-disabled");
            return;
        }
        if (!this.allowed(clan, uuid, "sethome")) {
            this.send(player, "cl-no-right");
            return;
        }
        if (!this.mapOk(group)) {
            this.notHere(player);
            return;
        }
        if (number < 1 || number > this.homesAllowed(clan)) {
            this.send(player, "cl-home-number", "%count%", String.valueOf(this.homesAllowed(clan)));
            return;
        }
        Location at = player.getLocation();
        String point = String.format(Locale.ROOT, "%s;%.2f;%.2f;%.2f;%.1f;%.1f", this.plugin.worldKey(at.getWorld().getName()), at.getX(), at.getY(), at.getZ(), at.getYaw(), at.getPitch());
        this.plugin.tasks().async(() -> {
            if (this.clans.change(clan.id, c -> c.homes.put(group + "#" + number, point) != point) != null) {
                this.log(clan.id, "home", player.getName(), String.valueOf(number), group, "");
                this.send(player, "cl-home-set", "%map%", this.plugin.groupDisplayName(group, player));
            }
        });
    }

    void delHome(Player player, int number) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        if (clan == null || !this.allowed(clan, uuid, "sethome")) {
            this.send(player, clan == null ? "clan-none" : "cl-no-right");
            return;
        }
        String key = this.group(uuid) + "#" + number;
        this.plugin.tasks().async(() -> this.send(player, this.clans.change(clan.id, c -> c.homes.remove(key) != null) == null ? "cl-home-none" : "cl-home-deleted"));
    }

    void home(Player player, int number) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        if (clan == null || !this.yml.getBoolean("home.enabled", true)) {
            this.send(player, clan == null ? "clan-none" : "feature-disabled");
            return;
        }
        if (this.plugin.extras().combat().stop(player)) {
            return;
        }
        String group = this.group(uuid);
        if (!this.mapOk(group)) {
            this.notHere(player);
            return;
        }
        String point = clan.homes.get(group + "#" + number);
        String[] parts = point == null ? new String[0] : point.split(";");
        String worldName = parts.length < 6 ? null : this.plugin.localWorld(parts[0]);
        World world = worldName == null ? null : Bukkit.getWorld(worldName);
        if (world == null) {
            this.send(player, "cl-home-none");
            return;
        }
        long now = System.currentTimeMillis();
        long ready = this.homeUsed.getOrDefault(uuid, 0L) + this.yml.getLong("home.cooldown-seconds", 60) * 1000L;
        if (ready > now && !player.hasPermission("ibeconomy.clan.admin")) {
            this.send(player, "privat-home-cooldown", "%time%", PrivateBlocks.clock(ready - now));
            return;
        }
        Location target = new Location(world, Double.parseDouble(parts[1]), Double.parseDouble(parts[2]), Double.parseDouble(parts[3]),
                Float.parseFloat(parts[4]), Float.parseFloat(parts[5]));
        int warmup = Math.max(0, this.yml.getInt("home.warmup-seconds", 5));
        Location start = player.getLocation();
        this.homeWait.put(uuid, now);
        if (warmup > 0) {
            this.send(player, "privat-home-wait", "%seconds%", String.valueOf(warmup));
        }
        this.plugin.tasks().playerLater(player, () -> {
            Location here = player.getLocation();
            boolean stays = Long.valueOf(now).equals(this.homeWait.get(uuid)) && here.getWorld() == start.getWorld() && here.distanceSquared(start) <= 1.0;
            this.homeWait.remove(uuid, now);
            if (warmup > 0 && !stays || this.clanOf(uuid) == null) {
                this.send(player, "privat-home-cancelled");
                return;
            }
            if (this.plugin.extras().combat().stop(player)) {
                return;
            }
            this.homeUsed.put(uuid, System.currentTimeMillis());
            ClanBases.Base heart = this.bases.heartAt(target);
            if (heart != null) {
                this.bases.beside(player, heart, world);
            } else {
                PrivateBlocks.teleport(player, target);
            }
            this.send(player, "cl-home-done");
        }, Math.max(1L, warmup * 20L));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player player) {
            this.homeWait.remove(player.getUniqueId());
        }
    }

    // ------------------------------------------------------------------ friendly fire, chat, joins

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!this.active() || !(event.getEntity() instanceof Player victim) || !this.yml.getBoolean("friendly-fire.protect", true)) {
            return;
        }
        Player attacker = event.getDamager() instanceof Player one ? one
                : event.getDamager() instanceof Projectile projectile && projectile.getShooter() instanceof Player shooter ? shooter : null;
        if (attacker == null || attacker.getUniqueId().equals(victim.getUniqueId())) {
            return;
        }
        Clan clan = this.clanOf(attacker.getUniqueId());
        if (clan != null && this.wars.allied(clan, this.clanOf(victim.getUniqueId()))) {
            event.setCancelled(true); // союзники не ранят друг друга / allies don't hurt each other
            return;
        }
        if (clan != null && clan.members.containsKey(victim.getUniqueId()) && !(clan.friendlyFire && this.yml.getBoolean("friendly-fire.allow-toggle", true))) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onChat(AsyncPlayerChatEvent event) {
        if (!this.active()) {
            return;
        }
        Player player = event.getPlayer();
        Clan clan = this.clanOf(player.getUniqueId());
        if (clan == null) {
            return;
        }
        if (this.chatMode.contains(player.getUniqueId()) && this.yml.getBoolean("chat.enabled", true)) {
            event.setCancelled(true);
            this.chat(player, event.getMessage());
        } else if (this.yml.getBoolean("tag.in-chat", false)) {
            event.setFormat(this.tag(clan).replace("%", "%%") + " §r" + event.getFormat());
        }
    }

    /** 1.5.3: табличка с [Clan] в первой строке показывает тег, название и уровень клана. / A sign with [Clan] on the first line shows the clan. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onSign(org.bukkit.event.block.SignChangeEvent event) {
        String first = event.getLine(0);
        if (first == null || !Text.strip(first).trim().equalsIgnoreCase("[clan]") || !this.active()) {
            return;
        }
        Clan clan = this.clanOf(event.getPlayer().getUniqueId());
        if (clan == null) {
            this.send(event.getPlayer(), "clan-none");
            event.setCancelled(true);
            return;
        }
        event.setLine(0, this.tag(clan));
        event.setLine(1, Text.color("&l" + clan.name));
        event.setLine(2, this.text(event.getPlayer(), "cl-level-short", "%level%", String.valueOf(this.level(clan).number()), "%xp%", String.valueOf(clan.xp)));
        event.setLine(3, clan.leaderName());
    }

    void chat(Player player, String message) {
        Clan clan = this.clanOf(player.getUniqueId());
        if (clan == null || !this.yml.getBoolean("chat.enabled", true)) {
            this.send(player, clan == null ? "clan-none" : "feature-disabled");
            return;
        }
        long muted = clan.member(player.getUniqueId()).muted - System.currentTimeMillis();
        if (muted > 0) {
            this.send(player, "cl-muted", "%time%", Look.time(this.plugin, player, muted));
            return;
        }
        String clean = Text.strip(message).replace("§", "");
        String role = player.getUniqueId().equals(clan.leader) ? "leader" : clan.member(player.getUniqueId()).role;
        this.chatHere(clan.id, role, player.getName(), clean);
        if (this.network() != null) {
            this.network().action("clan-chat", clan.id, role, player.getName(), clean);
        }
    }

    private void chatHere(String id, String role, String name, String message) {
        Clan clan = this.clans.get(id);
        if (clan == null) {
            return;
        }
        String format = this.yml.getString("chat.format", "&8[%tag%&8] &7%role% &f%player%&8: &a%message%");
        for (Player online : Bukkit.getOnlinePlayers()) {
            boolean own = clan.members.containsKey(online.getUniqueId());
            if (own || this.spies.contains(online.getUniqueId())) {
                online.sendMessage((own ? "" : "§8[spy] ") + Text.color(format.replace("%tag%", clan.tag).replace("%role%", this.roleName(clan, role, online))
                        .replace("%player%", name)).replace("%message%", message));
            }
        }
    }

    /** Переключить режим чата; true — теперь пишет в клан. / Toggle chat mode; true — now writes to the clan. */
    boolean toggleChat(Player player) {
        UUID uuid = player.getUniqueId();
        boolean on = !this.chatMode.remove(uuid) && this.chatMode.add(uuid);
        this.send(player, on ? "cl-chat-on" : "cl-chat-off");
        return on;
    }

    @Override
    public void join(Player player) {
        if (!this.active()) {
            return;
        }
        UUID uuid = player.getUniqueId();
        String name = player.getName();
        this.plugin.tasks().async(() -> {
            Clan clan = this.clanOf(uuid);
            if (clan == null) {
                for (Clan one : this.clans.values()) {
                    if (one.invites.getOrDefault(uuid, 0L) > System.currentTimeMillis()) {
                        this.invitation(player, one);
                    }
                }
                return;
            }
            Clan done = this.clans.change(clan.id, c -> {
                Clan.Member member = c.member(uuid);
                if (member == null) {
                    return false;
                }
                member.seen = System.currentTimeMillis();
                member.name = name;
                return true;
            });
            if (done != null && !done.requests.isEmpty() && this.allowed(done, uuid, "invite")) {
                this.send(player, "cl-requests-wait", "%count%", String.valueOf(done.requests.size()));
            }
        });
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        this.confirm.remove(uuid);
        this.homeWait.remove(uuid);
        this.spies.remove(uuid);
        this.chatMode.remove(uuid);
        if (this.active() && this.clanOf.containsKey(uuid)) {
            String id = this.clanOf.get(uuid);
            this.plugin.tasks().async(() -> this.clans.change(id, c -> {
                Clan.Member member = c.member(uuid);
                if (member == null) {
                    return false;
                }
                member.seen = System.currentTimeMillis();
                return true;
            }));
        }
    }

    /** Приглашение с кнопкой. / An invitation with a button. */
    private void invitation(Player player, Clan clan) {
        this.send(player, "cl-invited", "%clan%", clan.name, "%tag%", this.tag(clan));
        Actions.suggest(this.plugin, player, List.<String[]>of(new String[] {this.text(player, "cl-btn-join"), "/" + this.commandName("clan") + " join " + clan.tag}));
    }

    // ------------------------------------------------------------------ wipe

    /** До обнуления: сколько было в казнах карты. / Before the reset: what the map's banks held. */
    Map<String, BigDecimal> beforeWipe(Currency currency, String group) {
        Map<String, BigDecimal> out = new HashMap<>();
        if (this.active() && currency == this.primary0()) {
            this.flush();
            this.wars.wiped(this.mapsOf(currency, group)); // ставки — обратно в казну / stakes go back to the banks
            for (Clan clan : this.clans.values()) {
                out.put(clan.id, this.accounts().balance(clan.account(), currency, group));
            }
        }
        return out;
    }

    private List<String> mapsOf(Currency currency, String group) {
        return this.realMaps().stream().filter(map -> currency.storageGroup(map).equalsIgnoreCase(group)).toList();
    }

    void afterWipe(Currency currency, String group, Map<String, BigDecimal> before) {
        if (!this.active() || currency != this.primary0()) {
            return;
        }
        BigDecimal keep = this.money(this.yml, "wipe.keep-bank-percent", "0");
        before.forEach((id, amount) -> {
            Clan clan = this.clans.get(id);
            if (clan != null) {
                this.accounts().set(clan.account(), currency, group, currency.scale(percent(amount, keep)), TxType.RESET, "wipe", "clan bank wipe");
            }
        });
        boolean vault = this.yml.getBoolean("wipe.clear-vault", true);
        boolean homes = this.yml.getBoolean("wipe.clear-homes", true);
        List<String> maps = this.mapsOf(currency, group);
        if (this.yml.getBoolean("wipe.clear-base", true)) {
            this.bases.wiped(maps);
        }
        this.capture.wiped(maps);
        YamlConfiguration copy = new YamlConfiguration();
        for (Clan clan : this.clans.values()) {
            for (String map : maps) {
                if (vault) {
                    String key = ClanVaults.key(clan.id, map);
                    this.vaults.closeAll(key);
                    ClanVaults.Vault old = this.vaultData.take(key);
                    if (old != null && !old.items.isEmpty()) {
                        copy.set(clan.name + "." + clan.id + "." + map, ClanVaults.write(old));
                    }
                }
            }
            this.clans.change(clan.id, c -> {
                boolean changed = homes && c.homes.keySet().removeIf(key -> maps.contains(key.substring(0, Math.max(0, key.lastIndexOf('#')))));
                for (Clan.Member member : c.members.values()) {
                    changed |= member.given.remove(group) != null | member.took.remove(group) != null;
                }
                return changed;
            });
            this.log(clan.id, "wipe", "", "", maps.isEmpty() ? "" : maps.get(0), "");
        }
        if (!maps.isEmpty()) {
            this.crownSeason(maps.get(0), group, before);
        }
        if (!copy.getKeys(false).isEmpty()) {
            File dir = new File(this.plugin.getDataFolder(), "backups" + File.separator + "clans");
            dir.mkdirs();
            try {
                copy.save(new File(dir, "vaults-" + group.replaceAll("[^\\w-]", "_") + "-" + java.time.LocalDateTime.now().withNano(0).toString().replace(':', '-') + ".yml"));
            } catch (java.io.IOException exception) {
                this.plugin.getLogger().warning("clans: " + exception.getMessage());
            }
        }
        this.tops.clear();
    }

    public void shutdown() {
        if (this.active()) {
            this.vaults.shutdown();
            this.flush();
            this.capture.shutdown();
            this.bases.shutdown();
        }
    }

    // ------------------------------------------------------------------ tops

    /** Значок клана на первом месте; топ берётся готовый, без базы. / The icon of the first clan; only a ready top is used, no database. */
    org.bukkit.Material topIcon(String kind, String group) {
        Object[] cached = this.tops.get(kind + "|" + group);
        @SuppressWarnings("unchecked")
        List<Row> rows = cached == null ? List.of() : (List<Row>) cached[0];
        if (!rows.isEmpty()) {
            this.first.put(kind + "|" + group, rows.get(0).clan().id);
        }
        String id = this.first.get(kind + "|" + group); // топ пересчитывается — помним прошлого первого / the top is being recounted — keep the last one
        Clan clan = id == null ? null : this.clans.get(id);
        org.bukkit.Material own = clan == null || clan.icon.isBlank() ? null : org.bukkit.Material.matchMaterial(clan.icon);
        return own != null ? own : switch (kind) {
            case "money" -> org.bukkit.Material.GOLD_BLOCK;
            case "kills" -> org.bukkit.Material.NETHERITE_SWORD;
            case "wins" -> org.bukkit.Material.CROSSBOW;
            default -> org.bukkit.Material.GOLDEN_HELMET;
        };
    }

    /** Топ кланов: level, money, kills; group — карта или "*" (весь сервер). В фоне. / Clan top; group — a map or "*". Background. */
    List<Row> top(String kind, String group) {
        String key = kind + "|" + group;
        Object[] cached = this.tops.get(key);
        long now = System.currentTimeMillis();
        if (cached != null && now - (long) cached[1] < 30_000L) {
            @SuppressWarnings("unchecked")
            List<Row> rows = (List<Row>) cached[0];
            return rows;
        }
        Currency currency = this.primary0();
        Set<String> storages = new HashSet<>();
        for (String map : group.equals("*") ? this.realMaps() : List.of(group)) {
            storages.add(currency.storageGroup(map));
        }
        List<Row> rows = new ArrayList<>();
        for (Clan clan : this.clans.values()) {
            BigDecimal value;
            if (kind.equals("money")) {
                value = BigDecimal.ZERO;
                for (String storage : storages) {
                    value = value.add(this.accounts().balance(clan.account(), currency, storage));
                }
            } else {
                value = BigDecimal.valueOf(kind.equals("kills") ? clan.kills(group) : kind.equals("wins") ? clan.wins(group) : clan.xp);
            }
            if (value.signum() > 0 || kind.equals("level")) {
                rows.add(new Row(clan, value));
            }
        }
        rows.sort(Comparator.comparing(Row::value).reversed().thenComparingLong(row -> row.clan().created));
        this.tops.put(key, new Object[] {List.copyOf(rows), now});
        return List.copyOf(rows);
    }

    String topValue(String kind, Row row, String language) {
        return switch (kind) {
            case "money" -> this.primary0().format(row.value());
            case "wins" -> this.plugin.lang().raw(language, "cl-wins-short", "%count%", row.value().toPlainString());
            case "kills" -> this.plugin.lang().raw(language, "pt-kills", "%count%", row.value().toPlainString());
            default -> this.plugin.lang().raw(language, "cl-level-short", "%level%", String.valueOf(this.level(row.clan()).number()), "%xp%", row.value().toPlainString());
        };
    }

    /** Строки для голограммы {clans:money:10}. / Rows for a hologram {clans:money:10}. */
    List<String[]> holoRows(String kind, String group, int size, String language) {
        List<String[]> out = new ArrayList<>();
        if (this.active() && kind.equals("fame")) {
            return this.fameRows(group, size);
        }
        if (this.active()) {
            for (Row row : this.top(TOPS.contains(kind) ? kind : "level", group)) {
                if (out.size() >= size) {
                    break;
                }
                out.add(new String[] {this.holoTag(row.clan()) + " &f" + row.clan().name, this.topValue(kind, row, language)});
            }
        }
        return out;
    }

    // ------------------------------------------------------------------ placeholders

    /**
     * %ibeco_clan_tag%, _tag_, _tag_plain, _name, _role, _level, _members, _online, _xp, _rubies, _kills, _place, _balance[_formatted|_short];
     * %ibeco_clantop_money_1_name% (+ _tag, _value; с картой в конце или all) — топ кланов.
     */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!this.active()) {
            return null;
        }
        if (params.startsWith("clantop_")) {
            String[] p = params.split("_", 5);
            int place = p.length < 4 ? 0 : (int) number(p[2], 0);
            if (place < 1 || !TOPS.contains(p[1])) {
                return "";
            }
            String group = p.length < 5 || this.plugin.service().groups().server(p[4]) ? "*" : MapPick.resolve(this.plugin, p[4]);
            Object[] cached = this.tops.get(p[1] + "|" + group);
            if (group != null && (cached == null || System.currentTimeMillis() - (long) cached[1] > 25_000L)) {
                this.plugin.tasks().async(() -> this.top(p[1], group));
            }
            @SuppressWarnings("unchecked")
            List<Row> rows = cached == null ? List.of() : (List<Row>) cached[0];
            if (place > rows.size()) {
                return p[3].equals("name") || p[3].equals("tag") ? "-" : "";
            }
            Row row = rows.get(place - 1);
            return switch (p[3]) {
                case "name" -> row.clan().name;
                case "tag" -> this.tag(row.clan());
                default -> this.topValue(p[1], row, this.plugin.lang().languageOf(player == null ? null : player.getPlayer()));
            };
        }
        if (!params.startsWith("clan_") || player == null) {
            return null;
        }
        Clan clan = this.clanOf(player.getUniqueId());
        String what = params.substring(5);
        Currency currency = this.primary0();
        if (clan == null) {
            return switch (unstyled(what)) {
                case "balance" -> style(currency, BigDecimal.ZERO, params);
                case "level", "members", "online", "xp", "rubies", "kills", "place", "wins", "losses", "allies", "base_level", "points" -> "0";
                case "war", "war_score", "booster", "base_hp" -> "";
                case "tag" -> Text.color(this.yml.getString("tag.none", ""));
                case "tag_", "tag_plain", "name", "role" -> "";
                default -> null;
            };
        }
        return switch (unstyled(what)) {
            case "tag" -> this.tag(clan);
            case "tag_" -> this.tag(clan) + " §r";
            case "tag_plain" -> clan.tag;
            case "name" -> clan.name;
            case "role" -> Text.strip(this.roleName(clan, player.getUniqueId().equals(clan.leader) ? "leader" : clan.member(player.getUniqueId()).role, player.getPlayer()));
            case "level" -> String.valueOf(this.level(clan).number());
            case "members" -> String.valueOf(clan.members.size());
            case "online" -> String.valueOf(this.online(clan));
            case "xp" -> String.valueOf(clan.xp);
            case "rubies" -> this.rubies() == null ? "0" : this.rubies().scale(this.rubies(clan)).toPlainString();
            case "kills" -> String.valueOf(clan.kills("*"));
            case "wins" -> String.valueOf(clan.wins("*"));
            case "losses" -> String.valueOf(clan.losses.values().stream().mapToLong(Long::longValue).sum());
            case "allies" -> String.valueOf(clan.allies.size());
            case "war", "war_score" -> {
                ClanWars.War war = this.wars.current(clan.id, null);
                yield war == null ? "" : unstyled(what).equals("war") ? war.enemyName(clan.id) : war.score(clan.id) + ":" + war.against(clan.id);
            }
            case "booster" -> {
                double boost = boost(clan, this.group(player.getUniqueId()));
                yield boost > 1 ? "x" + Boosters.format(boost) : "";
            }
            case "base_level", "base_hp" -> {
                ClanBases.Base base = this.bases.of(clan, this.group(player.getUniqueId()));
                yield base == null ? unstyled(what).equals("base_hp") ? "" : "0" : unstyled(what).equals("base_hp")
                        ? ClanBases.points(base.hp) + "/" + this.bases.level(base).hp() : String.valueOf(base.level);
            }
            case "points" -> String.valueOf(this.capture.points.values().stream().filter(p -> p.owner.equals(clan.id)).count());
            case "place" -> String.valueOf(1 + (int) this.clans.values().stream().filter(other -> other.xp > clan.xp).count());
            case "balance" -> style(currency, this.bank(clan, this.group(player.getUniqueId())), params);
            default -> null;
        };
    }

    int online(Clan clan) {
        return (int) clan.members.keySet().stream().filter(uuid -> Bukkit.getPlayer(uuid) != null || this.network() != null && this.network().mapOf(uuid) != null).count();
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        if (!this.active()) {
            return List.of();
        }
        List<BaseCommand> out = new ArrayList<>();
        ClanSystem self = this;
        out.add(new BaseCommand(this.plugin, this.commandName("clan"), this.commandAliases(List.of("clans", "c")), "ibeconomy.clan") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                self.command(sender, label, args);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return self.complete(sender, args);
            }
        });
        String chat = this.config.getString("chat-command", "cc");
        if (chat != null && !chat.isBlank()) {
            out.add(new BaseCommand(this.plugin, chat.trim().toLowerCase(Locale.ROOT), List.of("clanchat"), "ibeconomy.clan") {
                @Override
                protected void run(CommandSender sender, String label, String[] args) {
                    if (!(sender instanceof Player player)) {
                        this.send(sender, "players-only");
                    } else if (self.clanOf(player.getUniqueId()) == null) {
                        this.send(sender, "clan-none");
                    } else if (args.length == 0) {
                        self.toggleChat(player);
                    } else {
                        self.chat(player, String.join(" ", args));
                    }
                }
            });
        }
        String ally = this.config.getString("ally-command", "ac");
        if (ally != null && !ally.isBlank() && this.part("alliances")) {
            out.add(new BaseCommand(this.plugin, ally.trim().toLowerCase(Locale.ROOT), List.of("allychat"), "ibeconomy.clan") {
                @Override
                protected void run(CommandSender sender, String label, String[] args) {
                    if (!(sender instanceof Player player)) {
                        this.send(sender, "players-only");
                    } else if (args.length == 0) {
                        this.send(sender, "cl-ally-usage", "%label%", label);
                    } else {
                        self.allyChat(player, String.join(" ", args));
                    }
                }
            });
        }
        String admin = this.config.getString("admin-command", "clanadmin");
        if (admin != null && !admin.isBlank()) {
            out.add(new BaseCommand(this.plugin, admin.trim().toLowerCase(Locale.ROOT), List.of(), "ibeconomy.clan.admin") {
                @Override
                protected void run(CommandSender sender, String label, String[] args) {
                    self.admin(sender, label, args);
                }

                @Override
                protected List<String> complete(CommandSender sender, String[] args) {
                    return args.length == 1 ? ADMIN : args[0].equals("point") ? args.length == 2 ? List.of("create", "delete", "list")
                            : args.length == 3 && args[1].equals("delete") ? List.copyOf(self.capture.points.ids()) : args.length == 4 ? List.of("5", "6", "10") : List.of()
                            : args.length == 3 && args[0].equals("base") ? List.of("remove") : args.length == 4 && args[0].equals("base") ? self.maps().stream().map(MapPick::shortName).toList() : args.length == 2 && !args[0].equals("spy") ? self.clans.values().stream().map(clan -> clan.tag).toList()
                            : args.length == 3 && args[0].equals("vault") ? self.maps().stream().map(MapPick::shortName).toList()
                            : args.length == 3 && args[0].equals("bank") ? List.of("add", "take", "set")
                            : args.length == 5 && args[0].equals("bank") ? self.maps().stream().map(MapPick::shortName).toList()
                            : args.length == 3 && args[0].equals("delete") ? List.of("confirm") : args.length == 3 ? players() : List.of();
                }
            });
        }
        return out;
    }

    private static final List<String> ADMIN = List.of("list", "info", "rename", "leader", "kick", "xp", "bank", "vault", "log", "freeze", "delete", "spy", "base", "point");
    private static final List<String> ACTIONS = List.of("create", "info", "list", "top", "join", "leave", "invite", "accept", "deny", "kick", "role", "transfer",
            "bank", "chest", "home", "sethome", "delhome", "chat", "tag", "shop", "levels", "settings", "rename", "desc", "rules", "mute", "unmute", "kit", "log", "disband", "help",
            "base", "tasks", "boost", "salary", "bonus", "ally", "unally", "war", "fame");

    private List<String> complete(CommandSender sender, String[] args) {
        Clan clan = sender instanceof Player player ? this.clanOf(player.getUniqueId()) : null;
        List<String> members = clan == null ? List.of() : clan.members.values().stream().map(m -> m.name).toList();
        if (args.length == 1) {
            return ACTIONS;
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        if (args.length == 2) {
            return switch (action) {
                case "ally", "unally" -> this.clans.values().stream().filter(c -> c != clan).map(c -> c.tag).toList();
                case "war" -> java.util.stream.Stream.concat(java.util.stream.Stream.of("surrender"), this.clans.values().stream().filter(c -> c != clan).map(c -> c.tag)).toList();
                case "salary" -> List.of("novice", "member", "officer", "deputy", "leader");
                case "bonus" -> List.of("100", "1000", "5000");
                case "fame" -> this.maps().stream().map(MapPick::shortName).toList();
                case "info", "join" -> this.clans.values().stream().map(c -> c.tag).toList();
                case "invite" -> Bukkit.getOnlinePlayers().stream().map(Player::getName).filter(name -> !members.contains(name)).toList();
                case "accept", "deny" -> clan == null ? List.of() : List.copyOf(clan.requests.values());
                case "kick", "role", "transfer", "mute", "unmute" -> members;
                case "bank" -> List.of("deposit", "withdraw", "pay", "fee", "percent", "rubies", "log");
                case "home", "sethome", "delhome" -> List.of("1", "2");
                case "top" -> TOPS;
                default -> List.of();
            };
        }
        if (args.length == 3 && action.equals("war")) {
            return List.of(this.wars.money("min-stake", "10000").toPlainString(), "50000", "100000");
        }
        if (args.length == 3 && action.equals("salary")) {
            return List.of("0", "1000", "5000", "10000");
        }
        if (args.length == 3 && action.equals("role")) {
            return Clan.ROLES.subList(0, 4);
        }
        if (args.length == 3 && action.equals("top")) {
            return java.util.stream.Stream.concat(java.util.stream.Stream.of("all"), this.maps().stream().map(MapPick::shortName)).toList();
        }
        if (action.equals("bank") && args.length == 3) {
            return switch (args[1].toLowerCase(Locale.ROOT)) {
                case "pay" -> members;
                case "rubies" -> List.of("5", "10", "50", "100", "500"); // подсказки; можно любое число / hints; any number works
                case "percent" -> List.of("0", "3", "5", "10");
                case "fee" -> List.of("0", "100", "500", "1000");
                case "deposit", "withdraw" -> List.of("100", "1000", "10000");
                default -> List.of();
            };
        }
        return action.equals("bank") && args.length == 4 && args[1].equalsIgnoreCase("pay") ? List.of("100", "1000", "10000") : List.of();
    }

    /** Счёт клана, а не игрок (для защиты от накрутки). / A clan account, not a player (for the income guard). */
    public boolean clanAccount(UUID uuid) {
        return this.clans.values().stream().anyMatch(clan -> clan.account().equals(uuid));
    }

    /** Открыть меню (кнопки, голограммы, NPC). / Open the menu (buttons, holograms, NPCs). */
    void open(Player player) {
        if (!this.active()) {
            this.send(player, "feature-disabled");
            return;
        }
        this.menus.main(player);
    }

    /** clan:wars, clan:fame:anarchy, clan:base, clan:tasks, clan:boost, clan:salary, clan:ally; false — нет такого окна / no such window. */
    boolean openPart(Player player, String part, String rest) {
        if (!this.active()) {
            this.send(player, "feature-disabled");
            return true;
        }
        switch (part) {
            case "wars", "war" -> this.more.wars(player);
            case "fame" -> this.more.fame(player, rest.isEmpty() ? "*" : java.util.Objects.requireNonNullElse(MapPick.resolve(this.plugin, rest), "*"));
            case "base", "tasks", "boost", "salary", "ally" -> this.command(player, "clan", new String[] {part});
            default -> {
                return false;
            }
        }
        return true;
    }

    /** clantop, clantop:money, clantop:kills:anarchy. */
    void openTop(Player player, String rest) {
        if (!this.active()) {
            this.send(player, "feature-disabled");
            return;
        }
        String[] parts = rest == null || rest.isBlank() ? new String[0] : rest.toLowerCase(Locale.ROOT).split(":");
        String kind = parts.length > 0 && TOPS.contains(parts[0]) ? parts[0] : "level";
        String group = parts.length > 1 ? MapPick.resolve(this.plugin, parts[1]) : null;
        this.menus.top(player, kind, group == null || kind.equals("level") ? "*" : group);
    }

    void command(CommandSender sender, String label, String[] args) {
        if (!this.active()) {
            this.send(sender, "feature-disabled");
            return;
        }
        String action = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
        if (action.equals("top")) {
            this.showTop(sender, args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "level", args.length > 2 ? args[2] : "all");
            return;
        }
        if (action.equals("help")) {
            this.raw(sender, "cl-help", "%label%", label);
            return;
        }
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        String rest = args.length < 2 ? "" : String.join(" ", List.of(args).subList(1, args.length)).trim();
        if (clan == null && List.of("leave", "invite", "accept", "deny", "kick", "role", "transfer", "bank", "chest", "vault", "home", "sethome", "delhome", "chat",
                "tag", "shop", "settings", "rename", "desc", "rules", "mute", "unmute", "kit", "log", "disband", "base", "tasks", "boost", "salary", "bonus", "ally", "unally", "war").contains(action)) {
            this.send(player, "clan-none");
            return;
        }
        switch (action) {
            case "" -> this.menus.main(player);
            case "create" -> {
                if (args.length < 3) {
                    this.menus.askCreate(player);
                    return;
                }
                String name = String.join(" ", List.of(args).subList(1, args.length - 1));
                String tag = args[args.length - 1];
                this.plugin.tasks().async(() -> {
                    if (this.create(player, name, tag)) {
                        this.menus.main(player);
                    }
                });
            }
            case "info" -> this.info(player, rest.isEmpty() ? clan : this.find(rest), rest);
            case "list" -> this.menus.list(player, 0);
            case "levels" -> this.menus.levels(player);
            case "join" -> {
                Clan wanted = rest.isEmpty() ? null : this.find(rest);
                if (rest.isEmpty()) {
                    this.menus.list(player, 0);
                } else if (wanted == null) {
                    this.send(player, "cl-not-found", "%clan%", rest);
                } else {
                    this.plugin.tasks().async(() -> this.join(player, wanted));
                }
            }
            case "leave" -> {
                if (uuid.equals(clan.leader)) {
                    this.send(player, "cl-leader-leave", "%label%", label);
                } else if (this.confirmed(player, "leave", label + " leave")) {
                    this.plugin.tasks().async(() -> this.remove(clan, uuid, null));
                }
            }
            case "invite" -> {
                if (rest.isEmpty()) {
                    this.menus.invite(player, 0);
                } else {
                    this.invite(player, rest);
                }
            }
            case "accept", "deny" -> {
                UUID asked = clan.requests.entrySet().stream().filter(e -> e.getValue().equalsIgnoreCase(rest)).map(Map.Entry::getKey).findFirst().orElse(null);
                if (asked == null) {
                    this.menus.requests(player, 0);
                } else {
                    this.answer(player, asked, action.equals("accept"));
                }
            }
            case "kick" -> this.withMember(player, clan, rest, target -> this.kick(player, target));
            case "role" -> {
                if (args.length < 3 || !Clan.ROLES.subList(0, 4).contains(args[2].toLowerCase(Locale.ROOT))) {
                    this.send(player, "cl-role-usage", "%label%", label, "%roles%", String.join(", ", Clan.ROLES.subList(0, 4)));
                } else {
                    this.withMember(player, clan, args[1], target -> this.role(player, target, args[2].toLowerCase(Locale.ROOT)));
                }
            }
            case "transfer" -> this.withMember(player, clan, rest, target -> this.transfer(player, target, label));
            case "bank" -> this.bankCommand(player, label, args);
            case "chest", "vault" -> this.vault(player);
            case "home" -> this.home(player, Math.max(1, (int) number(rest, 1)));
            case "sethome" -> this.setHome(player, Math.max(1, (int) number(rest, 1)));
            case "delhome" -> this.delHome(player, Math.max(1, (int) number(rest, 1)));
            case "chat" -> this.toggleChat(player);
            case "tag", "shop" -> this.menus.shop(player);
            case "settings" -> this.menus.settings(player);
            case "log" -> this.showLog(player, clan, kind -> true);
            case "base" -> this.more.base(player);
            case "tasks" -> this.more.tasks(player);
            case "boost" -> this.more.boosters(player);
            case "fame" -> this.more.fame(player, rest.isEmpty() ? "*" : java.util.Objects.requireNonNullElse(MapPick.resolve(this.plugin, rest), "*"));
            case "salary" -> {
                BigDecimal amount = args.length < 3 ? null : com.igrobar.ibeconomy.util.Money.parse(args[2]);
                if (amount == null || !Clan.ROLES.contains(args[1].toLowerCase(Locale.ROOT))) {
                    this.more.salaries(player);
                } else {
                    this.setSalary(player, args[1].toLowerCase(Locale.ROOT), amount);
                }
            }
            case "bonus" -> {
                BigDecimal amount = com.igrobar.ibeconomy.util.Money.parse(rest);
                if (amount == null || amount.signum() <= 0) {
                    this.send(player, "cl-bonus-usage", "%label%", label);
                } else {
                    this.plugin.tasks().async(() -> this.bonus(player, this.primary0().scale(amount)));
                }
            }
            case "ally", "unally" -> {
                Clan other = rest.isEmpty() ? null : this.find(rest);
                if (rest.isEmpty()) {
                    this.more.allies(player);
                } else if (other == null) {
                    this.send(player, "cl-not-found", "%clan%", rest);
                } else if (action.equals("ally")) {
                    this.plugin.tasks().async(() -> this.wars.ally(player, other));
                } else {
                    this.plugin.tasks().async(() -> this.wars.unally(player, other));
                }
            }
            case "war" -> {
                BigDecimal stake = args.length < 3 ? null : com.igrobar.ibeconomy.util.Money.parse(args[args.length - 1]);
                if (rest.equalsIgnoreCase("surrender")) {
                    this.wars.surrender(player);
                } else if (stake == null) {
                    this.more.wars(player);
                } else {
                    String name = String.join(" ", List.of(args).subList(1, args.length - 1));
                    Clan other = this.find(name);
                    if (other == null) {
                        this.send(player, "cl-not-found", "%clan%", name);
                    } else {
                        this.plugin.tasks().async(() -> this.wars.challenge(player, other, stake));
                    }
                }
            }
            case "rename" -> {
                if (args.length < 3) {
                    this.menus.askRename(player);
                } else {
                    String name = String.join(" ", List.of(args).subList(1, args.length - 1));
                    this.plugin.tasks().async(() -> this.rename(player, clan, name, args[args.length - 1], false));
                }
            }
            case "desc" -> {
                if (!this.allowed(clan, uuid, "settings")) {
                    this.send(player, "cl-no-right");
                    return;
                }
                String text = Text.strip(rest);
                this.plugin.tasks().async(() -> {
                    this.clans.change(clan.id, c -> {
                        c.desc = text.length() > 100 ? text.substring(0, 100) : text;
                        return true;
                    });
                    this.send(player, "cl-saved");
                });
            }
            case "rules" -> {
                if (rest.isEmpty()) {
                    this.showRules(player, clan);
                } else if (!this.allowed(clan, uuid, "settings")) {
                    this.send(player, "cl-no-right");
                } else {
                    String text = rest.equals("-") ? "" : Text.strip(rest);
                    this.plugin.tasks().async(() -> {
                        Clan done = this.clans.change(clan.id, c -> {
                            c.rules = text.length() > 400 ? text.substring(0, 400) : text;
                            return true;
                        });
                        this.send(player, "cl-saved");
                        if (done != null && !done.rules.isBlank()) {
                            this.tellClan(done, "cl-rules-changed", "%player%", player.getName(), "%label%", label);
                        }
                    });
                }
            }
            case "mute", "unmute" -> {
                long minutes = action.equals("unmute") ? 0 : args.length > 2 ? Math.max(1, Math.min(10_080, number(args[2], 60))) : 60;
                if (args.length < 2) {
                    this.send(player, "cl-mute-usage", "%label%", label);
                } else {
                    this.withMember(player, clan, args[1], target -> this.mute(player, target, minutes));
                }
            }
            case "kit" -> this.kit(player);
            case "disband" -> {
                if (!uuid.equals(clan.leader)) {
                    this.send(player, "cl-leader-only");
                } else if (this.confirmed(player, "disband", label + " disband")) {
                    this.plugin.tasks().async(() -> this.disband(clan.id, player.getName()));
                }
            }
            default -> this.raw(player, "cl-help", "%label%", label);
        }
    }

    /** Опасное — только со второго раза за минуту. / Dangerous things need a second try within a minute. */
    boolean confirmed(Player player, String what, String command) {
        // подтверждается ровно та же команда: другой игрок в /clan transfer — новый вопрос / only the very same command confirms
        String key = (what + " " + command).toLowerCase(Locale.ROOT) + ";";
        String until = this.confirm.remove(player.getUniqueId());
        if (until != null && until.startsWith(key) && Long.parseLong(until.substring(key.length())) > System.currentTimeMillis()) {
            return true;
        }
        this.confirm.put(player.getUniqueId(), key + (System.currentTimeMillis() + 60_000L));
        this.send(player, "cl-confirm-" + what, "%command%", "/" + command);
        return false;
    }

    private void withMember(Player player, Clan clan, String name, java.util.function.Consumer<UUID> action) {
        UUID target = clan.members.entrySet().stream().filter(e -> e.getValue().name.equalsIgnoreCase(name)).map(Map.Entry::getKey).findFirst().orElse(null);
        if (target == null) {
            this.send(player, "cl-not-member");
        } else {
            action.accept(target);
        }
    }

    void invite(Player player, String name) {
        Clan clan = this.clanOf(player.getUniqueId());
        if (clan == null || !this.allowed(clan, player.getUniqueId(), "invite")) {
            this.send(player, clan == null ? "clan-none" : "cl-no-right");
            return;
        }
        this.plugin.tasks().async(() -> {
            var found = this.plugin.service().find(name);
            if (found == null) {
                this.send(player, "player-not-found", "%player%", name);
                return;
            }
            UUID target = found.uuid();
            if (this.clanOf(target) != null) {
                this.send(player, "cl-other-clan", "%player%", found.name());
                return;
            }
            if (clan.requests.containsKey(target)) {
                this.answer(player, target, true);
                return;
            }
            long until = System.currentTimeMillis() + (long) (this.yml.getDouble("invite-hours", 48) * 3_600_000L);
            Clan done = this.clans.change(clan.id, c -> {
                c.invites.put(target, until);
                return true;
            });
            if (done != null) {
                this.send(player, "cl-invite-sent", "%player%", found.name());
                Player online = Bukkit.getPlayer(target);
                if (online != null) {
                    this.invitation(online, done);
                } else {
                    this.tell(target, "cl-invited", "%clan%", done.name, "%tag%", this.tag(done));
                }
            }
        });
    }

    void answer(Player player, UUID asked, boolean yes) {
        Clan clan = this.clanOf(player.getUniqueId());
        if (clan == null || !this.allowed(clan, player.getUniqueId(), "invite")) {
            this.send(player, "cl-no-right");
            return;
        }
        this.plugin.tasks().async(() -> {
            String name = clan.requests.get(asked);
            if (name == null) {
                return;
            }
            if (yes) {
                String reason = this.add(clan.id, asked, name);
                if (reason == null) {
                    return;
                }
                this.send(player, reason, "%player%", name, "%clan%", clan.name);
                if (reason.equals("cl-full")) {
                    return;
                }
            }
            this.clans.change(clan.id, c -> c.requests.remove(asked) != null);
            if (!yes) {
                this.send(player, "cl-denied", "%player%", name);
                this.tell(asked, "cl-you-denied", "%clan%", clan.name);
            }
        });
    }

    void kick(Player player, UUID target) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        if (clan == null || !this.allowed(clan, uuid, "kick") || clan.rank(target) >= clan.rank(uuid)) {
            this.send(player, "cl-no-right");
            return;
        }
        this.plugin.tasks().async(() -> this.remove(clan, target, player.getName()));
    }

    /** 1.5.4: молчанка в чате клана; minutes = 0 — снять. / A mute in the clan chat; minutes = 0 — lift it. */
    void mute(Player player, UUID target, long minutes) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        if (clan == null || !this.allowed(clan, uuid, "kick") || clan.rank(target) >= clan.rank(uuid)) {
            this.send(player, "cl-no-right");
            return;
        }
        this.plugin.tasks().async(() -> {
            Clan done = this.clans.change(clan.id, c -> {
                Clan.Member member = c.member(target);
                if (member == null) {
                    return false;
                }
                member.muted = minutes <= 0 ? 0 : System.currentTimeMillis() + minutes * 60_000L;
                return true;
            });
            if (done == null) {
                return;
            }
            String name = done.member(target).name;
            this.log(clan.id, minutes > 0 ? "mute" : "unmute", player.getName(), name, "", minutes > 0 ? String.valueOf(minutes) : "");
            this.send(player, minutes > 0 ? "cl-mute-done" : "cl-unmute-done", "%player%", name, "%minutes%", String.valueOf(minutes));
            this.tell(target, minutes > 0 ? "cl-mute-you" : "cl-unmute-you", "%player%", player.getName(), "%minutes%", String.valueOf(minutes));
        });
    }

    /** 1.5.4: правила клана в чат. / The clan rules in the chat. */
    void showRules(Player player, Clan clan) {
        if (clan.rules.isBlank()) {
            this.send(player, "cl-rules-none", "%label%", this.commandName("clan"));
            return;
        }
        this.raw(player, "cl-rules-title", "%clan%", clan.name);
        int number = 1;
        for (String line : clan.rules.split(";")) {
            if (!line.isBlank()) {
                player.sendMessage(Text.color("&e" + number++ + ". &f") + line.trim());
            }
        }
    }

    /** 1.5.4: набор клана: какой уровень — такой и набор. / The clan kit: the level decides which one. */
    ConfigurationSection kitOf(Clan clan) {
        return this.kitOf(this.level(clan).number());
    }

    /** Самый низкий уровень с набором; 0 — наборов нет. / The lowest level with a kit; 0 — no kits. */
    int firstKit() {
        ConfigurationSection levels = this.yml.getBoolean("kit.enabled", true) ? this.yml.getConfigurationSection("kit.levels") : null;
        return levels == null ? 0 : levels.getKeys(false).stream().mapToInt(key -> (int) number(key, 0)).filter(level -> level > 0).min().orElse(0);
    }

    /** Набор клана такого уровня или null. / The kit of a clan of this level, or null. */
    ConfigurationSection kitOf(int level) {
        ConfigurationSection levels = this.yml.getBoolean("kit.enabled", true) ? this.yml.getConfigurationSection("kit.levels") : null;
        String best = levels == null ? null : levels.getKeys(false).stream().filter(key -> number(key, 99) <= level)
                .max(java.util.Comparator.comparingLong(key -> number(key, 0))).orElse(null);
        return best == null ? null : levels.getConfigurationSection(best);
    }

    List<org.bukkit.inventory.ItemStack> kitItems(ConfigurationSection kit) {
        List<org.bukkit.inventory.ItemStack> out = new ArrayList<>();
        for (Map<?, ?> one : kit.getMapList("items")) {
            YamlConfiguration line = new YamlConfiguration();
            one.forEach((key, value) -> line.set(String.valueOf(key), value));
            org.bukkit.inventory.ItemStack item = Goods.item(this.plugin, line);
            if (item != null) {
                out.add(item);
            }
        }
        return out;
    }

    /** Сколько мс ждать набор на этой карте; 0 — можно. / Milliseconds until the kit on this map; 0 — now. */
    long kitWait(UUID uuid, String group) {
        return Math.max(0, number(this.data(uuid, "clan_kit_" + group.toLowerCase(Locale.ROOT)), 0) + this.yml.getLong("kit.every-hours", 24) * 3_600_000L - System.currentTimeMillis());
    }

    void kit(Player player) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        ConfigurationSection kit = clan == null ? null : this.kitOf(clan);
        String group = this.group(uuid);
        if (kit == null || !this.mapOk(group) || !this.yml.getStringList("kit.maps").isEmpty() && !this.onMap(this.yml.getStringList("kit.maps"), group)) {
            this.send(player, clan == null ? "clan-none" : kit == null ? "cl-kit-none" : "feature-not-here");
            return;
        }
        long stay = clan.member(uuid).joined + this.yml.getLong("kit.member-hours", 24) * 3_600_000L - System.currentTimeMillis();
        if (stay > 0) {
            this.send(player, "cl-kit-new", "%time%", Look.time(this.plugin, player, stay));
            return;
        }
        long wait = this.kitWait(uuid, group);
        if (wait > 0) {
            this.send(player, "cl-kit-wait", "%time%", Look.time(this.plugin, player, wait));
            return;
        }
        this.data(uuid, "clan_kit_" + group.toLowerCase(Locale.ROOT), String.valueOf(System.currentTimeMillis()));
        for (org.bukkit.inventory.ItemStack item : this.kitItems(kit)) {
            Goods.give(this.plugin, player, item, item.getAmount());
        }
        this.send(player, "cl-kit-done");
        CustomMenus.playSound(player, "ENTITY_ITEM_PICKUP");
    }

    void role(Player player, UUID target, String role) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        if (clan == null || !this.allowed(clan, uuid, "roles") || clan.rank(target) >= clan.rank(uuid) || Clan.rank(role) >= clan.rank(uuid)) {
            this.send(player, "cl-no-right");
            return;
        }
        this.plugin.tasks().async(() -> {
            Clan done = this.clans.change(clan.id, c -> {
                Clan.Member member = c.member(target);
                if (member == null || target.equals(c.leader) || member.role.equals(role)) {
                    return false;
                }
                member.role = role;
                return true;
            });
            if (done != null) {
                this.log(clan.id, "role", player.getName(), done.member(target).name + " → " + role, "", "");
                this.send(player, "cl-role-set", "%player%", done.member(target).name, "%role%", this.roleName(done, role, player));
                Player online = Bukkit.getPlayer(target);
                this.tell(target, "cl-your-role", "%role%", this.roleName(done, role, online == null ? player : online));
            }
        });
    }

    void transfer(Player player, UUID target, String label) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        if (clan == null || !uuid.equals(clan.leader) || target.equals(uuid)) {
            this.send(player, "cl-leader-only");
            return;
        }
        if (!this.confirmed(player, "transfer", label + " transfer " + clan.member(target).name)) {
            return;
        }
        this.plugin.tasks().async(() -> {
            Clan done = this.clans.change(clan.id, c -> {
                if (!uuid.equals(c.leader) || c.member(target) == null) {
                    return false;
                }
                this.crown(c, target);
                return true;
            });
            if (done != null) {
                this.log(clan.id, "leader", player.getName(), done.member(target).name, "", "");
                this.tellClan(done, "cl-new-leader", "%player%", done.member(target).name);
            }
        });
    }

    void vault(Player player) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        String group = this.group(uuid);
        if (clan == null || !this.yml.getBoolean("vault.enabled", true)) {
            this.send(player, clan == null ? "clan-none" : "feature-disabled");
        } else if (!this.mapOk(group)) {
            this.notHere(player);
        } else {
            boolean creative = player.getGameMode() == org.bukkit.GameMode.CREATIVE || player.getGameMode() == org.bukkit.GameMode.SPECTATOR;
            boolean look = clan.frozen || creative || !this.allowed(clan, uuid, "vault") || this.plugin.guard() != null && this.plugin.guard().blocked(player);
            if (clan.frozen || creative || !this.allowed(clan, uuid, "vault")) {
                this.send(player, clan.frozen ? "cl-frozen" : creative ? "cl-vault-creative" : "cl-vault-role"); // почему только смотреть / why it is look-only
            }
            this.plugin.tasks().async(() -> this.vaults.show(player, clan, group, look));
        }
    }

    private void bankCommand(Player player, String label, String[] args) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clanOf(uuid);
        String action = args.length < 2 ? "" : args[1].toLowerCase(Locale.ROOT);
        Currency currency = this.primary0();
        BigDecimal amount = args.length < 3 ? null : Money.parse(args[args.length - 1]);
        switch (action) {
            case "" -> this.menus.bank(player);
            case "log" -> this.showLog(player, clan, kind -> kind.startsWith("bank") || kind.equals("fee") || kind.equals("percent") || kind.startsWith("rubies"));
            case "deposit", "withdraw", "pay", "rubies" -> {
                Currency used = action.equals("rubies") ? this.rubies() : currency;
                if (used == null) {
                    this.send(player, "feature-disabled");
                    return;
                }
                if (amount == null || used.scale(amount).signum() <= 0 || action.equals("pay") && args.length < 4) {
                    this.raw(player, "cl-bank-usage", "%label%", label);
                    return;
                }
                BigDecimal value = used.scale(amount);
                if (action.equals("rubies")) {
                    // окно «Да / Нет»: забрать рубины обратно нельзя / a Yes / No window: rubies can't be taken back
                    this.menus.confirm(player, "cl-rubies-confirm", () -> this.plugin.tasks().async(() -> this.giveRubies(player, value)), "%amount%", used.format(value));
                } else if (action.equals("pay")) {
                    this.withMember(player, clan, args[2], target -> this.plugin.tasks().async(() -> this.withdraw(player, value, target)));
                } else {
                    this.plugin.tasks().async(() -> {
                        if (action.equals("deposit")) {
                            this.deposit(player, value);
                        } else {
                            this.withdraw(player, value, null);
                        }
                    });
                }
            }
            case "fee" -> this.setFee(player, amount);
            case "percent" -> this.setPercent(player, amount == null ? -1 : amount.intValue());
            default -> this.raw(player, "cl-bank-usage", "%label%", label);
        }
    }

    void setFee(Player player, BigDecimal amount) {
        Clan clan = this.clanOf(player.getUniqueId());
        String group = this.group(player.getUniqueId());
        if (clan == null || !player.getUniqueId().equals(clan.leader)) {
            this.send(player, "cl-leader-only");
            return;
        }
        BigDecimal max = this.money(this.yml, "bank.fee.max", "100000");
        if (!this.yml.getBoolean("bank.fee.enabled", true) || !this.mapOk(group)) {
            this.notHere(player);
            return;
        }
        if (amount == null || amount.signum() < 0 || amount.compareTo(max) > 0) {
            this.send(player, "cl-fee-range", "%max%", this.primary0().format(max));
            return;
        }
        this.plugin.tasks().async(() -> {
            Clan done = this.clans.change(clan.id, c -> {
                if (amount.signum() == 0) {
                    c.fees.remove(group);
                } else {
                    c.fees.put(group, amount);
                }
                return true;
            });
            if (done != null) {
                this.tellClan(done, "cl-fee-set", "%amount%", this.primary0().format(amount), "%map%", com.igrobar.ibeconomy.network.NetworkSync.map(group),
                        "%days%", this.yml.getString("bank.fee.every-days", "7"));
            }
        });
    }

    void setPercent(Player player, int percent) {
        Clan clan = this.clanOf(player.getUniqueId());
        int max = this.yml.getInt("bank.percent.max", 10);
        if (clan == null || !player.getUniqueId().equals(clan.leader)) {
            this.send(player, "cl-leader-only");
        } else if (!this.yml.getBoolean("bank.percent.enabled", true) || percent < 0 || percent > max) {
            this.send(player, "cl-percent-range", "%max%", String.valueOf(max));
        } else {
            this.plugin.tasks().async(() -> {
                Clan done = this.clans.change(clan.id, c -> {
                    c.percent = percent;
                    return true;
                });
                if (done != null) {
                    this.tellClan(done, "cl-percent-set", "%percent%", String.valueOf(percent));
                }
            });
        }
    }

    void showLog(CommandSender sender, Clan clan, Predicate<String> kind) {
        this.raw(sender, "cl-log-title", "%clan%", clan.name);
        List<String[]> lines = this.journal(clan.id, kind);
        lines.stream().limit(15).forEach(line -> sender.sendMessage(this.logLine(sender, line)));
        if (lines.isEmpty()) {
            this.raw(sender, "pt-empty");
        }
    }

    private void info(CommandSender sender, Clan clan, String asked) {
        if (clan == null) {
            this.send(sender, asked.isEmpty() ? "clan-none" : "cl-not-found", "%clan%", asked);
            return;
        }
        Level level = this.level(clan);
        this.raw(sender, "cl-info", "%tag%", this.tag(clan), "%clan%", clan.name, "%leader%", clan.leaderName(), "%level%", String.valueOf(level.number()),
                "%members%", String.valueOf(clan.members.size()), "%max%", String.valueOf(level.members()), "%online%", String.valueOf(this.online(clan)),
                "%kills%", String.valueOf(clan.kills("*")), "%percent%", String.valueOf(clan.percent), "%desc%", clan.desc.isEmpty() ? "-" : clan.desc,
                "%names%", String.join(", ", clan.members.values().stream().map(m -> m.name).sorted().toList()));
    }

    void showTop(CommandSender sender, String kind, String map) {
        String wanted = TOPS.contains(kind) ? kind : "level";
        String group = this.plugin.service().groups().server(map) ? "*" : MapPick.resolve(this.plugin, map);
        String chosen = group == null || wanted.equals("level") ? "*" : group;
        String language = this.plugin.lang().languageOf(sender);
        this.plugin.tasks().async(() -> {
            this.raw(sender, "cl-top-title", "%top%", this.text(sender, "cl-top-" + wanted), "%map%", chosen.equals("*") ? this.text(sender, "holo-server") : this.plugin.groupDisplayName(chosen, sender));
            List<Row> rows = this.top(wanted, chosen);
            if (rows.isEmpty()) {
                this.raw(sender, "pt-empty");
            }
            for (int i = 0; i < Math.min(10, rows.size()); i++) {
                this.raw(sender, "pt-line", "%place%", String.valueOf(i + 1), "%player%", this.tag(rows.get(i).clan()) + " §f" + rows.get(i).clan().name,
                        "%amount%", this.topValue(wanted, rows.get(i), language));
            }
        });
    }

    // ------------------------------------------------------------------ admin

    private void admin(CommandSender sender, String label, String[] args) {
        if (!this.active()) {
            this.send(sender, "feature-disabled");
            return;
        }
        String action = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
        if (action.equals("list")) {
            this.raw(sender, "cl-admin-list", "%count%", String.valueOf(this.clans.size()));
            this.clans.values().stream().sorted(Comparator.comparing(c -> c.name)).forEach(clan -> this.raw(sender, "cl-admin-line", "%tag%", clan.tag, "%clan%", clan.name,
                    "%leader%", clan.leaderName(), "%members%", String.valueOf(clan.members.size()), "%level%", String.valueOf(this.level(clan).number())));
            return;
        }
        if (action.equals("spy") && sender instanceof Player player) {
            boolean on = !this.spies.remove(player.getUniqueId()) && this.spies.add(player.getUniqueId());
            this.send(sender, on ? "cl-spy-on" : "cl-spy-off");
            return;
        }
        if (action.equals("point")) {
            this.adminPoint(sender, label, args);
            return;
        }
        Clan clan = args.length < 2 ? null : this.find(args[1]);
        if (!ADMIN.contains(action) || args.length < 2) {
            this.raw(sender, "cl-admin-help", "%label%", label);
            return;
        }
        if (clan == null) {
            this.send(sender, "cl-not-found", "%clan%", args[1]);
            return;
        }
        String third = args.length > 2 ? args[2] : "";
        UUID member = clan.members.entrySet().stream().filter(e -> e.getValue().name.equalsIgnoreCase(third)).map(Map.Entry::getKey).findFirst().orElse(null);
        Currency currency = this.primary0();
        switch (action) {
            case "base" -> {
                String map = args.length > 3 ? MapPick.resolve(this.plugin, args[3]) : sender instanceof Player player ? this.group(player.getUniqueId()) : null;
                ClanBases.Base base = this.bases.of(clan, map);
                if (base == null) {
                    this.send(sender, "cl-base-none");
                } else if (third.equalsIgnoreCase("remove")) {
                    this.plugin.tasks().async(() -> {
                        this.bases.bases.take(base.key());
                        this.plugin.audit(sender.getName() + " removed the base of clan " + clan.name + " on " + map);
                        this.send(sender, "cl-base-removed", "%player%", sender.getName());
                    });
                } else {
                    this.raw(sender, "cl-base-admin", "%clan%", clan.name, "%coords%", this.plugin.localWorld(base.world) + " " + base.x + " " + base.y + " " + base.z,
                            "%level%", String.valueOf(base.level), "%hp%", ClanBases.points(base.hp));
                }
            }
            case "info" -> {
                this.info(sender, clan, args[1]);
                for (String map : this.maps()) {
                    this.raw(sender, "clan-info", "%clan%", this.plugin.groupDisplayName(map, sender), "%balance%", currency.format(this.bank(clan, map)));
                }
                if (this.rubies() != null) {
                    this.raw(sender, "clan-info", "%clan%", this.rubies().namePlural(), "%balance%", this.rubies().format(this.rubies(clan)));
                }
            }
            case "log" -> this.showLog(sender, clan, kind -> true);
            case "vault" -> {
                String map = args.length > 2 ? MapPick.resolve(this.plugin, third) : sender instanceof Player player ? this.group(player.getUniqueId()) : null;
                if (sender instanceof Player player && map != null) {
                    this.plugin.tasks().async(() -> this.vaults.show(player, clan, map, true));
                }
            }
            case "rename" -> {
                if (args.length < 4) {
                    this.raw(sender, "cl-admin-help", "%label%", label);
                    return;
                }
                String name = String.join(" ", List.of(args).subList(2, args.length - 1));
                this.plugin.tasks().async(() -> {
                    if (this.rename(sender, clan, name, args[args.length - 1], true)) {
                        this.send(sender, "cl-saved");
                    }
                });
            }
            case "freeze" -> this.edit(sender, clan, c -> {
                c.frozen = !c.frozen;
                return true;
            }, c -> c.frozen ? "cl-admin-frozen" : "cl-admin-unfrozen");
            case "leader", "kick" -> {
                if (member == null) {
                    this.send(sender, "cl-not-member");
                } else if (action.equals("leader")) {
                    this.edit(sender, clan, c -> {
                        this.crown(c, member);
                        return true;
                    }, c -> "cl-saved");
                } else {
                    this.plugin.tasks().async(() -> this.send(sender, this.remove(clan, member, sender.getName()) ? "cl-saved" : "cl-error"));
                }
            }
            case "xp" -> {
                long amount = number(third, Long.MIN_VALUE);
                if (amount == Long.MIN_VALUE) {
                    this.raw(sender, "cl-admin-help", "%label%", label);
                    return;
                }
                this.edit(sender, clan, c -> {
                    c.xp = Math.max(0, c.xp + amount);
                    return true;
                }, c -> "cl-saved");
            }
            case "bank" -> {
                BigDecimal amount = args.length < 4 ? null : Money.parse(args[3]);
                String map = args.length > 4 ? MapPick.resolve(this.plugin, args[4]) : sender instanceof Player player ? this.group(player.getUniqueId()) : null;
                if (amount == null || amount.signum() < 0 || map == null || !this.mapOk(map) || !List.of("add", "take", "set").contains(third)) {
                    this.raw(sender, "cl-admin-help", "%label%", label);
                    return;
                }
                this.plugin.tasks().async(() -> {
                    this.prepare(clan);
                    BigDecimal now = this.bank(clan, map);
                    BigDecimal value = third.equals("set") ? amount : third.equals("add") ? now.add(amount) : now.subtract(amount).max(BigDecimal.ZERO);
                    this.accounts().set(clan.account(), currency, currency.storageGroup(map), currency.scale(value), TxType.ADMIN_SET, sender.getName(), "clan bank " + clan.name);
                    this.log(clan.id, "admin", sender.getName(), Text.strip(currency.format(value)), map, "");
                    this.raw(sender, "clan-info", "%clan%", clan.name, "%balance%", currency.format(this.bank(clan, map)));
                    this.tops.clear();
                });
            }
            case "delete" -> {
                if (!third.equalsIgnoreCase("confirm")) {
                    this.send(sender, "cl-admin-delete", "%clan%", clan.name, "%command%", "/" + label + " delete " + clan.tag + " confirm");
                } else {
                    this.plugin.tasks().async(() -> {
                        this.disband(clan.id, sender.getName());
                        this.send(sender, "cl-saved");
                    });
                }
            }
            default -> this.raw(sender, "cl-admin-help", "%label%", label);
        }
    }

    /** Поменять клан в фоне и ответить. / Change the clan in background and answer. */
    private void adminPoint(CommandSender sender, String label, String[] args) {
        String what = args.length < 2 ? "" : args[1].toLowerCase(Locale.ROOT);
        if (!this.part("points")) {
            this.send(sender, "feature-disabled");
        } else if (what.equals("create") && args.length > 2 && args[2].matches("[\\p{L}\\p{N}_-]{1,24}") && sender instanceof Player player) {
            double radius = this.yml.getDouble("points.radius", 6);
            try {
                radius = args.length > 3 ? Double.parseDouble(args[3]) : radius;
            } catch (NumberFormatException ignored) {
                // не число — радиус из настроек / not a number — the radius from the settings
            }
            this.capture.create(player, args[2], radius);
        } else if (what.equals("delete") && args.length > 2) {
            this.plugin.tasks().async(() -> this.capture.delete(sender, args[2]));
        } else if (what.equals("list")) {
            for (ClanPoints.Point point : this.capture.points.values()) {
                Clan owner = this.byId(point.owner);
                this.raw(sender, "cl-point-line", "%point%", point.id, "%map%", this.plugin.groupDisplayName(point.group, sender), "%coords%", (int) point.x + " " + (int) point.y + " " + (int) point.z,
                        "%clan%", owner == null ? "-" : owner.name);
            }
            if (this.capture.points.size() == 0) {
                this.raw(sender, "cl-point-usage", "%label%", label);
            }
        } else {
            this.raw(sender, "cl-point-usage", "%label%", label);
        }
    }

    void edit(CommandSender sender, Clan clan, Predicate<Clan> change, java.util.function.Function<Clan, String> answer) {
        this.plugin.tasks().async(() -> {
            Clan done = this.clans.change(clan.id, change);
            this.send(sender, done == null ? "cl-error" : answer.apply(done), "%clan%", clan.name);
            if (done != null) {
                this.plugin.audit(sender.getName() + " changed clan " + clan.name);
            }
        });
    }

    /** Названия карт — на языке игрока. / Map names in the player's language. */
    @Override
    protected void tell(UUID uuid, String key, Object... placeholders) {
        Player player = Bukkit.getPlayer(uuid);
        if (player != null) {
            this.send(player, key, com.igrobar.ibeconomy.network.NetworkSync.localize(this.plugin, player, placeholders));
        } else {
            super.tell(uuid, key, placeholders);
        }
    }

    @Override
    protected void send(CommandSender sender, String key, Object... placeholders) {
        super.send(sender, key, placeholders);
    }
}

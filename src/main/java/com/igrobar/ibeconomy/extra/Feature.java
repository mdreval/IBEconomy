package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.AccountManager;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Storage;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * Основа функций версии 1.1: свой раздел в config.yml, enabled: true/false, общие помощники.
 * Base of the 1.1 features: own section in config.yml, enabled: true/false, shared helpers.
 */
public abstract class Feature {
    protected final IBEconomy plugin;
    protected ConfigurationSection config = new YamlConfiguration();
    protected boolean enabled;

    protected Feature(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** Раздел в config.yml. / Section in config.yml. */
    protected abstract String path();

    /** Включена ли функция, если в config.yml нет строки enabled. / Enabled when config.yml has no enabled line. */
    protected boolean enabledByDefault() {
        return false;
    }

    /** Включена ли функция, если раздела нет в config.yml совсем. / Enabled when config.yml has no such section at all. */
    protected boolean enabledWithoutSection() {
        return false;
    }

    /**
     * 1.5.4: свой файл настроек вместо раздела в config.yml ("big-tools.yml"); папку знает PluginFiles. null — раздел config.yml.
     * 1.5.4: an own settings file instead of a config.yml section ("big-tools.yml"); PluginFiles knows its folder. null — config.yml.
     */
    protected String ownFile() {
        return null;
    }

    public void load(FileConfiguration root) {
        if (this.ownFile() != null) {
            this.plugin.saveFile(this.ownFile());
            YamlConfiguration yaml = new YamlConfiguration();
            try {
                yaml.load(this.plugin.file(this.ownFile()));
            } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
                // ошибка в файле: функция выключена, файл не тронут / a broken file: the feature is off, the file is untouched
                this.plugin.getLogger().warning(com.igrobar.ibeconomy.config.PluginFiles.folder(this.ownFile()) + "/" + this.ownFile() + ": " + exception.getMessage());
                yaml.set("enabled", false);
            }
            this.config = yaml;
            this.enabled = yaml.getBoolean("enabled", true);
            this.reloaded();
            return;
        }
        ConfigurationSection section = root.getConfigurationSection(this.path());
        this.config = section == null ? new YamlConfiguration() : section;
        this.enabled = this.config.getBoolean("enabled", section == null ? this.enabledWithoutSection() : this.enabledByDefault());
        this.reloaded();
    }

    /** После загрузки настроек. / After the settings are loaded. */
    protected void reloaded() {
    }

    public boolean enabled() {
        return this.enabled;
    }

    // ------------------------------------------------------------------ hooks for the manager

    /** Команды функции (только если она включена). / Feature commands (only when enabled). */
    public List<com.igrobar.ibeconomy.command.BaseCommand> commands() {
        return List.of();
    }

    /** Раз в минуту в фоне (только если включена). / Once a minute in background (only when enabled). */
    public void minute() {
    }

    /**
     * Плейсхолдер %ibeco_...%: null — не наш. / Placeholder %ibeco_...%: null — not ours.
     * params — всё после ibeco_, в нижнем регистре.
     */
    public String placeholder(org.bukkit.OfflinePlayer player, String params) {
        return null;
    }

    /** Игрок зашёл (главный поток игрока). / A player joined (player's thread). */
    public void join(Player player) {
    }

    /** 1.5.2: данные игрока менял другой сервер сети: забыть копию в памяти. / Another network server changed the player's data: drop the copy. */
    protected void forget(UUID uuid) {
    }

    /** 1.5.2: сеть серверов или null. / The server network or null. */
    protected com.igrobar.ibeconomy.network.NetworkSync network() {
        return this.plugin.network();
    }

    /** 1.5.2: общие данные; один сервер — после изменений вызывается saver. / Shared data; on a single server saver runs after changes. */
    protected <T> com.igrobar.ibeconomy.network.SharedMap<T> shared(String kind, java.util.function.Function<T, String> write,
                                                                    java.util.function.BiFunction<String, String, T> read, Runnable saver) {
        return new com.igrobar.ibeconomy.network.SharedMap<>(kind, this.plugin::network, write, read, saver);
    }

    /**
     * 1.5.2: загрузить общие данные сети; false — сервер один, читайте файл. Старый файл переносится в базу один раз.
     * Load the network's shared data; false — a single server, read the file. An old file moves into the database once.
     */
    protected boolean joinNetwork(java.io.File file, Runnable importer, com.igrobar.ibeconomy.network.SharedMap<?>... maps) {
        if (this.network() == null) {
            return false;
        }
        try {
            for (com.igrobar.ibeconomy.network.SharedMap<?> map : maps) {
                this.network().register(map);
            }
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().log(java.util.logging.Level.SEVERE, this.path() + ": could not load network data", exception);
            return true;
        }
        if (file != null && file.isFile() && importer != null) {
            // сначала переименовать: повторный запуск не перенесёт те же вещи второй раз / rename first: a second start won't import the same items twice
            java.io.File done = new java.io.File(file.getParentFile(), file.getName() + ".moved-to-mysql");
            if (done.exists()) {
                done = new java.io.File(file.getParentFile(), file.getName() + "." + System.currentTimeMillis() + ".moved-to-mysql");
            }
            if (file.renameTo(done)) {
                this.moved = done;
                importer.run();
                this.plugin.getLogger().info(this.plugin.lang().server("log-network-moved", "%file%", file.getName(), "%kept%", done.getName()));
            }
        }
        return true;
    }

    /** Файл, который переносится в базу. / The file being moved into the database. */
    protected java.io.File moved;

    /** 1.5.2: объявление игрокам карты на всех серверах сети; group = null — всем. / An announcement on every server; group = null — everyone. */
    protected void sayMap(String group, String key, Object... placeholders) {
        for (Player online : org.bukkit.Bukkit.getOnlinePlayers()) {
            if (group == null || group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                this.send(online, key, com.igrobar.ibeconomy.network.NetworkSync.localize(this.plugin, online, placeholders));
            }
        }
        if (this.network() != null) {
            this.network().announce(group, key, placeholders);
        }
    }

    /** 1.5.2: игроков на карте на всех серверах. / Players on a map on every server. */
    protected int onlineOn(String group) {
        int here = (int) org.bukkit.Bukkit.getOnlinePlayers().stream().filter(p -> group.equalsIgnoreCase(this.group(p.getUniqueId()))).count();
        return this.network() == null ? here : here + this.network().online(group);
    }

    /**
     * 1.5.2: вести карту (начинать контракты, торги) должен этот сервер: её миры здесь, и только один такой сервер сети.
     * This server runs the map (starts contracts, auctions): its worlds are here, and only one such server of the network.
     */
    protected boolean runsMap(String group) {
        return this.network() == null || this.network().hosts(group) && this.network().lease(this.path() + ":" + group.toLowerCase(Locale.ROOT), 90_000L);
    }

    /** Имя команды и алиасы из раздела (command / aliases). / Command name and aliases from the section. */
    /** Зарегистрированные команды функции (для кнопок и голограмм). / The feature's registered commands (buttons, holograms). */
    java.util.List<com.igrobar.ibeconomy.command.BaseCommand> registered = java.util.List.of();

    protected String commandName(String fallback) {
        String name = this.config.getString("command", fallback);
        return name == null || name.isBlank() ? fallback : name.trim().toLowerCase(Locale.ROOT);
    }

    protected List<String> commandAliases(List<String> fallback) {
        return this.config.isList("aliases") ? this.list("aliases") : fallback;
    }

    /**
     * Общие задачи (налоги, розыгрыши) выполняет один сервер сети. / Shared jobs run on one server of a network.
     */
    protected boolean primary() {
        return this.plugin.runsGlobalTasks();
    }

    /** 1.5.7: событие для заданий и пути новичка. / An event for quests and the newbie path. */
    protected void did(UUID uuid, String type, String detail) {
        this.plugin.tasks().async(() -> this.plugin.extras().quests().progress(uuid, type, detail, 1));
    }

    protected Treasury treasury() {
        return this.plugin.extras().treasury();
    }

    protected String data(UUID uuid, String key) {
        try {
            return this.storage().getData(uuid, key);
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning(this.path() + ": " + exception.getMessage());
            return null;
        }
    }

    protected void data(UUID uuid, String key, String value) {
        try {
            this.storage().setData(uuid, key, value);
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning(this.path() + ": " + exception.getMessage());
        }
    }

    protected static long number(String text, long fallback) {
        try {
            return text == null ? fallback : Long.parseLong(text.trim());
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    protected static String today() {
        return java.time.LocalDate.now().toString();
    }

    /** Сколько осталось: 2d 4h, 3h 10m, 5m. / Time left. */
    protected static String duration(long millis) {
        long minutes = Math.max(0, millis) / 60_000L;
        long days = minutes / 1440;
        long hours = (minutes % 1440) / 60;
        long mins = minutes % 60;
        if (days > 0) {
            return days + "d " + hours + "h";
        }
        if (hours > 0) {
            return hours + "h " + mins + "m";
        }
        return Math.max(mins, 0) + "m";
    }

    /** Сообщение игроку, если он в сети (в его потоке). / Message to a player if online. */
    protected void tell(UUID uuid, String key, Object... placeholders) {
        Player player = org.bukkit.Bukkit.getPlayer(uuid);
        if (player != null) {
            this.send(player, key, placeholders);
        } else if (this.network() != null) {
            this.network().notify(uuid, key, placeholders); // игрок может быть на другом сервере / the player may be on another server
        }
    }

    /** Число для плейсхолдера: plain, formatted, short. / Number for a placeholder. */
    protected static String style(Currency currency, BigDecimal value, String params) {
        if (params.endsWith("_formatted")) {
            return currency.format(value);
        }
        if (params.endsWith("_short")) {
            return currency.formatShort(value);
        }
        return currency.scale(value).toPlainString();
    }

    protected static String unstyled(String params) {
        return params.replaceAll("_(formatted|short)$", "");
    }

    protected Currency currency(String id) {
        Currency currency = id == null ? null : this.plugin.service().currencyManager().get(id);
        return currency == null ? this.currency() : currency;
    }

    // ------------------------------------------------------------------ helpers

    protected AccountManager accounts() {
        return this.plugin.service().accounts();
    }

    protected Storage storage() {
        return this.accounts().storage();
    }

    /** Валюта функции: currency из раздела, пусто — основная. / Feature currency: currency key, empty — primary. */
    protected Currency currency() {
        String id = this.config.getString("currency", "");
        Currency currency = id == null || id.isBlank() ? null : this.plugin.service().currencyManager().get(id);
        return currency == null ? this.plugin.service().currencyManager().primary() : currency;
    }

    protected BigDecimal money(String key, String fallback) {
        BigDecimal value = Money.parse(this.config.getString(key, fallback));
        return value == null ? Money.parse(fallback) : value;
    }

    protected BigDecimal money(ConfigurationSection section, String key, String fallback) {
        BigDecimal value = Money.parse(section == null ? fallback : section.getString(key, fallback));
        return value == null ? Money.parse(fallback) : value;
    }

    protected static BigDecimal percent(BigDecimal amount, BigDecimal percent) {
        if (amount == null || percent == null || percent.signum() <= 0) {
            return BigDecimal.ZERO;
        }
        return amount.multiply(percent).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN);
    }

    protected String group(UUID uuid) {
        return this.plugin.service().groupOf(uuid);
    }

    protected String mapName(Currency currency, String group, CommandSender viewer) {
        return this.plugin.groupDisplayName(currency.storageGroup(group), viewer);
    }

    /**
     * 1.5.0: игровая карта. Миры вне групп — «default»; если групп в world-groups нет вовсе, карта на сервере одна и это она.
     * 1.5.0: a game map. Worlds outside groups are "default"; with no groups in world-groups at all it is the server's only map.
     */
    protected boolean realMap(String group) {
        return group != null && (!"default".equalsIgnoreCase(group) || this.plugin.service().groups().asMap().isEmpty());
    }

    protected List<String> realMaps() {
        java.util.Map<String, List<String>> groups = this.plugin.service().groups().asMap();
        return groups.isEmpty() ? List.of("default") : new ArrayList<>(groups.keySet());
    }

    /** Есть ли карта игрока в списке (группа, коротко или мир). / Whether the map is in the list. */
    protected boolean onMap(List<String> maps, String group) {
        if (maps == null || maps.isEmpty()) {
            return false;
        }
        for (String entry : maps) {
            String resolved = this.plugin.service().groups().resolve(entry);
            if (group.equalsIgnoreCase(resolved == null ? entry : resolved)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 1.6.0: «Где работает»: отмечена ли карта. Пока карты не собраны в world-groups, в списке стоят названия миров, а деньги у них общие
     * (карта default): отмечен любой её мир — работает. / 1.6.0: "Where it works": whether the map is marked. Until the maps are put into
     * world-groups the list holds world names, while they all share one map, default: any of its worlds is marked — it works.
     */
    protected boolean worksOn(List<String> maps, String group) {
        return group != null && maps != null && (this.onMap(maps, group) || "default".equalsIgnoreCase(group)
                && maps.stream().anyMatch(map -> org.bukkit.Bukkit.getWorld(map.trim()) != null && group.equalsIgnoreCase(this.plugin.service().groups().groupOf(map.trim()))));
    }

    /** То же для игрока: отмечен только мир — работает только в нём, в его Аде и Энде. / The same for a player: only a world is marked — it works in it only, in its nether and end. */
    protected boolean worksOn(Player player, List<String> maps) {
        String group = this.group(player.getUniqueId());
        return maps != null && !maps.isEmpty() && (this.onMap(maps, group) || "default".equalsIgnoreCase(group) && this.here(player, maps));
    }

    /** Все отмеченные карты. / Every marked map. */
    protected List<String> workMaps(List<String> maps) {
        return this.everyMap().stream().filter(map -> this.worksOn(maps, map)).toList();
    }

    /** Карты вместе с default: там миры, не вошедшие в world-groups. / The maps along with default: the worlds outside world-groups are there. */
    protected List<String> everyMap() {
        List<String> all = new ArrayList<>(this.realMaps());
        if (!all.contains("default")) {
            all.add("default");
        }
        return all;
    }

    /** Они же для сообщения игроку: без world-groups — названия миров. / The same for a message to a player: without world-groups — world names. */
    protected List<String> workNames(List<String> maps) {
        return this.plugin.service().groups().asMap().isEmpty() && !maps.contains("default") ? maps : this.workMaps(maps);
    }

    /**
     * 1.5.4: игрок на одной из этих карт. Группа из world-groups — все её миры (Ад и Энд тоже), название мира — только этот мир; [] — везде.
     * 1.5.4: the player is on one of these maps. A group from world-groups means all its worlds (nether and end too), a world name — that
     * world only; [] — everywhere.
     */
    boolean here(Player player, List<String> maps) {
        if (maps == null || maps.isEmpty()) {
            return true;
        }
        String group = this.group(player.getUniqueId());
        String world = player.getWorld().getName();
        for (String entry : maps) {
            String own = this.groupNamed(entry);
            if (own != null ? own.equalsIgnoreCase(group) : world.equalsIgnoreCase(entry.trim())) {
                return true;
            }
            // карты не собраны в группы: Ад, Энд и хаб карты — вместе с ней / no map groups: the nether, the end and the hub go with their map
            if (own == null && group.equals("default") && java.util.stream.Stream.of("_nether", "_the_end", "_hub").anyMatch(end -> world.equalsIgnoreCase(entry.trim() + end))) {
                return true;
            }
        }
        return false;
    }

    /** Группа с таким названием; null — это не группа (мир или опечатка). / The group of that name; null — not a group (a world or a typo). */
    String groupNamed(String entry) {
        String lower = entry.trim().toLowerCase(Locale.ROOT);
        java.util.Set<String> groups = this.plugin.service().groups().asMap().keySet();
        for (String group : groups) {
            if (group.equalsIgnoreCase(lower) || group.equalsIgnoreCase(lower + "_group")) {
                return group;
            }
        }
        return lower.equals("default") ? lower : null;
    }

    /**
     * 1.5.4: «работает только на картах: …»; админу — в каком файле дописать карту.
     * 1.5.4: "works only on the maps: …"; an admin also sees which file to add the map to.
     */
    /** 1.5.4: функция выключена на этой карте (disabled-maps файла) — игроку пишется почему. / Off on this map (the file's disabled-maps). */
    boolean offHere(Player player, String file) {
        if (!this.onMap(this.list("disabled-maps"), this.group(player.getUniqueId()))) {
            return false;
        }
        this.send(player, "feature-not-here");
        if (player.hasPermission("ibeconomy.admin")) {
            this.raw(player, "not-here-admin", "%file%", file, "%map%", this.group(player.getUniqueId()));
        }
        return true;
    }

    /** 1.5.7: работает ли функция на карте: maps и disabled-maps её файла. / Whether it works on a map: its file's maps and disabled-maps. */
    boolean opensOn(Player player, String group) {
        List<String> maps = this.list("maps");
        return !this.onMap(this.list("disabled-maps"), group) && (maps.isEmpty() || this.onMap(maps, group)
                || group.equalsIgnoreCase(this.plugin.service().groupOfWorld(player.getWorld().getName())) && this.here(player, maps)
                || this.plugin.extras().customMenus().preview());
    }

    /**
     * 1.5.5: here(), а на сервере с одним миром, где карты ещё не настроены, — тоже да, с подсказкой в чате (menu.one-world-preview).
     * 1.5.5: here(); on a one-world server without maps set up — yes too, with a hint in the chat (menu.one-world-preview).
     */
    boolean hereOrPreview(Player player, List<String> maps, String file) {
        if (this.here(player, maps)) {
            return true;
        }
        if (!this.plugin.extras().customMenus().preview()) {
            return false;
        }
        this.plugin.extras().customMenus().previewNotice(player, maps, file);
        return true;
    }

    void onlyHere(Player player, List<String> maps, String file) {
        List<String> names = new ArrayList<>();
        for (String entry : maps) {
            String own = this.groupNamed(entry);
            if (own == null && org.bukkit.Bukkit.getWorld(entry.trim()) == null && maps.size() > 1) {
                continue; // такой карты на этом сервере нет / no such map on this server
            }
            String name = com.igrobar.ibeconomy.util.Text.strip(com.igrobar.ibeconomy.util.Text.color(own == null ? entry : this.plugin.groupDisplayName(own, player)));
            if (!names.contains(name)) {
                names.add(name);
            }
        }
        this.send(player, "only-on-maps", "%maps%", names.isEmpty() ? String.join(", ", new java.util.LinkedHashSet<>(maps)) : String.join(", ", names));
        if (player.hasPermission("ibeconomy.admin")) {
            this.raw(player, "only-on-maps-admin", "%file%", file, "%map%", this.group(player.getUniqueId()));
        }
    }

    protected List<String> list(String key) {
        List<String> values = new ArrayList<>();
        for (String value : this.config.getStringList(key)) {
            if (value != null && !value.isBlank()) {
                values.add(value.trim());
            }
        }
        return values;
    }

    protected void send(CommandSender sender, String key, Object... placeholders) {
        this.plugin.lang().send(sender, key, placeholders);
    }

    protected void raw(CommandSender sender, String key, Object... placeholders) {
        this.plugin.lang().sendRaw(sender, key, placeholders);
    }

    boolean closed(Player player) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return true;
        }
        if (this.onMap(this.list("disabled-maps"), this.group(player.getUniqueId()))) {
            this.send(player, "feature-not-here");
            return true;
        }
        return false;
    }

    protected boolean blocked(Player player) {
        return this.plugin.guard() != null && this.plugin.guard().blocked(player);
    }

    protected static String lower(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }
}

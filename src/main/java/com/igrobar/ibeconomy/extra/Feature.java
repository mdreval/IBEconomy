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

    public void load(FileConfiguration root) {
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

    protected boolean blocked(Player player) {
        return this.plugin.guard() != null && this.plugin.guard().blocked(player);
    }

    protected static String lower(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }
}

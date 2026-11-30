package com.igrobar.ibeconomy.currency;

import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

/** Загружает валюты из папки currencies. / Loads currencies from the currencies folder. */
public final class CurrencyManager {
    public static final Pattern ID = Pattern.compile("[a-z0-9-]{1,32}");
    public static final List<String> DEFAULT_FILES = List.of("dollars.yml", "rubies.yml");

    private final Map<String, Currency> currencies = new LinkedHashMap<>();
    private final Map<String, Currency> byAlias = new HashMap<>();
    private Currency primary;

    public void load(File folder, Logger logger) {
        Map<String, Currency> loaded = new LinkedHashMap<>();
        File[] files = folder.listFiles((dir, name) -> name.toLowerCase(Locale.ROOT).endsWith(".yml"));
        if (files != null) {
            java.util.Arrays.sort(files);
            for (File file : files) {
                String id = file.getName().substring(0, file.getName().length() - 4).toLowerCase(Locale.ROOT);
                if (!ID.matcher(id).matches()) {
                    logger.warning("Currency file " + file.getName() + " skipped: the name may contain only a-z, 0-9 and '-'.");
                    continue;
                }
                YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
                if (!yaml.getBoolean("enabled", true)) {
                    continue;
                }
                loaded.put(id, read(id, yaml));
            }
        }
        this.apply(loaded, logger);
    }

    /** Для тестов и для перезагрузки. / For tests and reloads. */
    public void apply(Map<String, Currency> loaded, Logger logger) {
        this.currencies.clear();
        this.byAlias.clear();
        this.primary = null;
        for (Currency currency : loaded.values()) {
            if (currency.primary()) {
                if (this.primary == null) {
                    this.primary = currency;
                } else if (logger != null) {
                    logger.warning("Currency " + currency.id() + " is also marked primary; only " + this.primary.id() + " is used as primary.");
                }
            }
            this.currencies.put(currency.id(), currency);
        }
        if (this.primary == null && !this.currencies.isEmpty()) {
            this.primary = this.currencies.values().iterator().next();
            if (logger != null) {
                logger.warning("No currency has primary: true, using " + this.primary.id() + " as primary.");
            }
        }
        for (Currency currency : this.currencies.values()) {
            this.byAlias.put(currency.id(), currency);
            if (currency.command() != null) {
                this.byAlias.putIfAbsent(currency.command().toLowerCase(Locale.ROOT), currency);
            }
            for (String alias : currency.commandAliases()) {
                this.byAlias.putIfAbsent(alias.toLowerCase(Locale.ROOT), currency);
            }
        }
    }

    static Currency read(String id, ConfigurationSection yaml) {
        Map<String, BigDecimal> byGroup = new HashMap<>();
        ConfigurationSection groups = yaml.getConfigurationSection("starting-balance-per-group");
        if (groups != null) {
            for (String key : groups.getKeys(false)) {
                byGroup.put(key.toLowerCase(Locale.ROOT), decimal(groups.getString(key), BigDecimal.ZERO));
            }
        }
        String max = yaml.getString("max-balance", "");
        int decimals = Math.max(0, Math.min(8, yaml.getInt("decimals", 2)));
        boolean negative = yaml.getBoolean("allow-negative", false);
        BigDecimal min = negative ? decimal(yaml.getString("min-balance"), BigDecimal.valueOf(-1_000_000)) : BigDecimal.ZERO;
        String permission = yaml.getString("permission", "");
        String command = yaml.getString("command.name", "");
        return new Currency(id,
                yaml.getString("name", id),
                yaml.getString("name-plural", yaml.getString("name", id)),
                yaml.getString("symbol", ""),
                yaml.getString("format", "{amount}{symbol}"),
                decimals,
                decimal(yaml.getString("starting-balance"), BigDecimal.ZERO),
                byGroup,
                min,
                max == null || max.isBlank() || max.equals("-1") ? null : decimal(max, null),
                yaml.getBoolean("per-world-group", true),
                yaml.getBoolean("primary", false),
                yaml.getBoolean("pay.enabled", true),
                decimal(yaml.getString("pay.tax-percent"), BigDecimal.ZERO),
                decimal(yaml.getString("pay.minimum"), BigDecimal.ZERO),
                Math.max(0, yaml.getInt("pay.cooldown-seconds", 0)),
                yaml.getBoolean("protected-from-wipes", false),
                permission == null || permission.isBlank() ? null : permission,
                command == null || command.isBlank() ? null : command.toLowerCase(Locale.ROOT),
                yaml.getStringList("command.aliases"),
                yaml.getString("icon", "GOLD_INGOT"),
                yaml.getBoolean("show-in-top", true));
    }

    private static BigDecimal decimal(String value, BigDecimal fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        try {
            return new BigDecimal(value.trim().replace(',', '.'));
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    public Currency primary() {
        return this.primary;
    }

    /** По id, команде или алиасу. / By id, command or alias. */
    public Currency get(String idOrAlias) {
        return idOrAlias == null ? null : this.byAlias.get(idOrAlias.toLowerCase(Locale.ROOT));
    }

    public Collection<Currency> all() {
        return Collections.unmodifiableCollection(this.currencies.values());
    }

    public List<String> ids() {
        return new ArrayList<>(this.currencies.keySet());
    }
}

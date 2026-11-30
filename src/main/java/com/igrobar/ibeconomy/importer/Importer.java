package com.igrobar.ibeconomy.importer;

import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

/**
 * Чтение балансов из других плагинов экономики. Только чтение — их файлы не меняются.
 * Reads balances from other economy plugins. Read-only: their files are not changed.
 */
public final class Importer {

    /** Одна запись: игрок, карта (null — по умолчанию), сумма. */
    public record Entry(UUID uuid, String name, String group, BigDecimal balance) {
    }

    private Importer() {
    }

    /** EasyEco: easyeco_balances(uuid, world_group, currency, balance). */
    public static List<Entry> easyEco(File database, String easyEcoCurrency) throws SQLException {
        List<Entry> entries = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database.getAbsolutePath());
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT uuid, world_group, balance FROM easyeco_balances WHERE currency = ?")) {
            statement.setString(1, easyEcoCurrency);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    UUID uuid = parse(result.getString(1));
                    if (uuid != null) {
                        entries.add(new Entry(uuid, null, result.getString(2).toLowerCase(Locale.ROOT), result.getBigDecimal(3)));
                    }
                }
            }
        }
        return entries;
    }

    /** Валюты, которые есть в базе EasyEco. / Currencies present in the EasyEco database. */
    public static List<String> easyEcoCurrencies(File database) throws SQLException {
        List<String> currencies = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database.getAbsolutePath());
             PreparedStatement statement = connection.prepareStatement("SELECT DISTINCT currency FROM easyeco_balances");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                currencies.add(result.getString(1));
            }
        }
        return currencies;
    }

    /** Группы миров из config.yml EasyEco. / World groups from EasyEco's config.yml. */
    public static Map<String, List<String>> easyEcoGroups(File config) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        if (!config.isFile()) {
            return groups;
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(config);
        ConfigurationSection section = yaml.getConfigurationSection("economy.world-economy.groups");
        if (section != null) {
            for (String group : section.getKeys(false)) {
                groups.put(group.toLowerCase(Locale.ROOT), section.getStringList(group + ".worlds"));
            }
        }
        return groups;
    }

    /** EssentialsX: userdata/&lt;uuid&gt;.yml, поле money. */
    public static List<Entry> essentials(File userdata) {
        List<Entry> entries = new ArrayList<>();
        File[] files = userdata.listFiles((dir, name) -> name.endsWith(".yml"));
        if (files == null) {
            return entries;
        }
        for (File file : files) {
            UUID uuid = parse(file.getName().substring(0, file.getName().length() - 4));
            if (uuid == null) {
                continue;
            }
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
            String money = yaml.getString("money");
            if (money == null) {
                continue;
            }
            try {
                entries.add(new Entry(uuid, yaml.getString("last-account-name"), null, new BigDecimal(money)));
            } catch (NumberFormatException ignored) {
                // повреждённый файл
            }
        }
        return entries;
    }

    /** PlayerPoints (SQLite): ищет таблицу с колонками uuid и points. */
    public static List<Entry> playerPoints(File database) throws SQLException {
        List<Entry> entries = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database.getAbsolutePath())) {
            String table = null;
            String uuidColumn = null;
            String pointsColumn = null;
            DatabaseMetaData meta = connection.getMetaData();
            try (ResultSet tables = meta.getTables(null, null, "%", new String[]{"TABLE"})) {
                while (tables.next() && table == null) {
                    String name = tables.getString("TABLE_NAME");
                    String foundUuid = null;
                    String foundPoints = null;
                    try (ResultSet columns = meta.getColumns(null, null, name, "%")) {
                        while (columns.next()) {
                            String column = columns.getString("COLUMN_NAME");
                            String lower = column.toLowerCase(Locale.ROOT);
                            if (lower.equals("uuid") || lower.equals("playeruuid") || lower.equals("player_uuid")) {
                                foundUuid = column;
                            } else if (lower.equals("points")) {
                                foundPoints = column;
                            }
                        }
                    }
                    if (foundUuid != null && foundPoints != null) {
                        table = name;
                        uuidColumn = foundUuid;
                        pointsColumn = foundPoints;
                    }
                }
            }
            if (table == null) {
                throw new SQLException("No table with uuid/points columns found");
            }
            try (PreparedStatement statement = connection.prepareStatement("SELECT " + uuidColumn + ", " + pointsColumn + " FROM " + table);
                 ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    UUID uuid = parse(result.getString(1));
                    if (uuid != null) {
                        entries.add(new Entry(uuid, null, null, BigDecimal.valueOf(result.getLong(2))));
                    }
                }
            }
        }
        return entries;
    }

    private static UUID parse(String value) {
        try {
            return value == null ? null : UUID.fromString(value.trim());
        } catch (IllegalArgumentException exception) {
            return null;
        }
    }
}

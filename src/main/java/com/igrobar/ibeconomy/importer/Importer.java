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

    /** Результат автоопределения: записи и откуда их взяли. / Auto-detection result: entries and where they came from. */
    public record Detected(List<Entry> entries, String where) {
    }

    /** Файлы SQLite в папке плагина (без H2 .mv.db). / SQLite files in a plugin folder (H2 .mv.db skipped). */
    public static List<File> sqliteFiles(File folder) {
        List<File> files = new ArrayList<>();
        collect(folder, files, 0);
        files.sort((a, b) -> Long.compare(b.length(), a.length()));
        return files;
    }

    private static void collect(File folder, List<File> files, int depth) {
        File[] list = folder.listFiles();
        if (list == null || depth > 3) {
            return;
        }
        for (File file : list) {
            String name = file.getName().toLowerCase(Locale.ROOT);
            if (file.isDirectory()) {
                if (!name.equals("backup") && !name.equals("backups") && !name.equals("logs")) {
                    collect(file, files, depth + 1);
                }
            } else if ((name.endsWith(".db") || name.endsWith(".sqlite") || name.endsWith(".sqlite3")) && !name.endsWith(".mv.db") && file.length() > 0) {
                files.add(file);
            }
        }
    }

    /**
     * Найти в базе SQLite таблицу с UUID игроков и балансом (CMI, XConomy, TheNewEconomy и другие).
     * preferredTables — сначала эти таблицы; currencyFilter — значение колонки валюты, если она есть.
     * Find a table with player UUIDs and balances in an SQLite database (CMI, XConomy, TheNewEconomy and others).
     */
    public static Detected detect(File database, List<String> preferredTables, String currencyFilter) throws SQLException {
        Detected best = null;
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database.getAbsolutePath())) {
            DatabaseMetaData meta = connection.getMetaData();
            List<String> tables = new ArrayList<>();
            try (ResultSet result = meta.getTables(null, null, "%", new String[]{"TABLE"})) {
                while (result.next()) {
                    tables.add(result.getString("TABLE_NAME"));
                }
            }
            tables.sort((a, b) -> Boolean.compare(!preferred(a, preferredTables), !preferred(b, preferredTables)));
            for (String table : tables) {
                String uuidColumn = null;
                String balanceColumn = null;
                String nameColumn = null;
                String currencyColumn = null;
                String worldColumn = null;
                try (ResultSet columns = meta.getColumns(null, null, table, "%")) {
                    while (columns.next()) {
                        String column = columns.getString("COLUMN_NAME");
                        String lower = column.toLowerCase(Locale.ROOT).replace("_", "");
                        if (uuidColumn == null && (lower.contains("uuid") || lower.equals("uid") || lower.equals("holdingsaccount") || lower.equals("accountid"))) {
                            uuidColumn = column;
                        } else if (lower.equals("balance") || lower.equals("money") || lower.equals("holdings") || lower.equals("holdingsamount")
                                || lower.equals("amount") || (balanceColumn == null && lower.endsWith("balance"))) {
                            balanceColumn = column;
                        } else if (nameColumn == null && (lower.equals("username") || lower.equals("player") || lower.equals("playername")
                                || lower.equals("name") || lower.equals("displayname"))) {
                            nameColumn = column;
                        } else if (currencyColumn == null && lower.contains("currency")) {
                            currencyColumn = column;
                        } else if (worldColumn == null && (lower.contains("world") || lower.contains("region") || lower.contains("server"))) {
                            worldColumn = column;
                        }
                    }
                }
                if (uuidColumn == null || balanceColumn == null) {
                    continue;
                }
                String filter = currencyFilter;
                if (currencyColumn != null && (filter == null || filter.isBlank())) {
                    // несколько валют в одной таблице — берём самую частую / several currencies in one table — take the most common
                    try (PreparedStatement statement = connection.prepareStatement("SELECT " + q(currencyColumn) + ", COUNT(*) FROM " + q(table)
                            + " GROUP BY " + q(currencyColumn) + " ORDER BY 2 DESC LIMIT 1"); ResultSet result = statement.executeQuery()) {
                        filter = result.next() ? result.getString(1) : null;
                    }
                }
                final String currencyFilterUsed = filter;
                String sql = "SELECT " + q(uuidColumn) + ", " + q(balanceColumn) + (nameColumn == null ? "" : ", " + q(nameColumn)) + " FROM " + q(table)
                        + (currencyColumn != null && currencyFilterUsed != null && !currencyFilterUsed.isBlank() ? " WHERE " + q(currencyColumn) + " = ?" : "");
                List<Entry> entries = new ArrayList<>();
                java.util.Map<UUID, Integer> seen = new java.util.HashMap<>();
                try (PreparedStatement statement = connection.prepareStatement(sql)) {
                    if (sql.endsWith("= ?")) {
                        statement.setString(1, currencyFilterUsed);
                    }
                    try (ResultSet result = statement.executeQuery()) {
                        while (result.next()) {
                            UUID uuid = parse(result.getString(1));
                            BigDecimal balance;
                            try {
                                balance = result.getBigDecimal(2);
                            } catch (SQLException | NumberFormatException exception) {
                                String raw = result.getString(2);
                                try {
                                    balance = raw == null ? null : new BigDecimal(raw.trim());
                                } catch (NumberFormatException ignored) {
                                    balance = null;
                                }
                            }
                            if (uuid == null || balance == null) {
                                continue;
                            }
                            String name = nameColumn == null ? null : result.getString(3);
                            Integer index = seen.get(uuid);
                            if (index != null) {
                                // несколько строк на игрока (миры/валюты) — складываем / several rows per player — summed
                                Entry old = entries.get(index);
                                entries.set(index, new Entry(uuid, old.name(), null, old.balance().add(balance)));
                            } else {
                                seen.put(uuid, entries.size());
                                entries.add(new Entry(uuid, name, null, balance));
                            }
                        }
                    }
                }
                String where = database.getName() + " → " + table + "." + balanceColumn + (currencyColumn != null && currencyFilterUsed != null
                        && !currencyFilterUsed.isBlank() ? " [" + currencyColumn + "=" + currencyFilterUsed + "]" : "");
                if (!entries.isEmpty() && (best == null || entries.size() > best.entries().size()
                        || (preferred(table, preferredTables) && entries.size() * 2 >= best.entries().size()))) {
                    best = new Detected(entries, where);
                    if (preferred(table, preferredTables)) {
                        break;
                    }
                }
            }
        }
        return best;
    }

    private static boolean preferred(String table, List<String> preferredTables) {
        for (String name : preferredTables) {
            if (table.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    private static String q(String name) {
        return "\"" + name.replace("\"", "") + "\"";
    }

    private static UUID parse(String value) {
        try {
            return value == null ? null : UUID.fromString(value.trim());
        } catch (IllegalArgumentException exception) {
            return null;
        }
    }
}

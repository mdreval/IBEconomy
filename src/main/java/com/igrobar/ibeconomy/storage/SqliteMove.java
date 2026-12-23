package com.igrobar.ibeconomy.storage;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * 1.5.2: перенос всего из data.db (SQLite) в MySQL: балансы, история, вклады, кредиты, приваты, прогресс. Одной транзакцией:
 * либо перенесено всё, либо ничего. У игрока уже есть баланс в MySQL — остаётся больший.
 * 1.5.2: moves everything from data.db (SQLite) into MySQL: balances, history, deposits, loans, privates, progress. In one
 * transaction: either everything is moved or nothing. If the player already has a balance in MySQL, the bigger one stays.
 */
public final class SqliteMove {
    private static final int BATCH = 500;

    private SqliteMove() {
    }

    /** Таблица → сколько строк перенесено. / Table → how many rows were moved. */
    public static Map<String, Integer> run(File file, String prefix, Storage target) throws SQLException {
        Map<String, Integer> moved = new LinkedHashMap<>();
        String to = target.prefix();
        try (Database source = Database.sqlite(file)) {
            new Storage(source, prefix).init(); // старая база без новых таблиц / an old database without the newer tables
            source.with(from -> target.database().with(into -> {
                into.setAutoCommit(false);
                try {
                    Map<Long, Long> ids = new HashMap<>();
                    for (String table : List.of("players", "balances", "player_data", "notes", "orders", "transactions", "records", "meta", "activity")) {
                        moved.put(table, copy(from, into, prefix + table, to + table, table, ids));
                    }
                    into.commit();
                } catch (SQLException exception) {
                    into.rollback();
                    throw exception;
                } finally {
                    into.setAutoCommit(true);
                }
                return null;
            }));
        }
        return moved;
    }

    private static int copy(Connection from, Connection into, String source, String target, String table, Map<Long, Long> ids) throws SQLException {
        boolean numbered = table.equals("transactions") || table.equals("records");
        boolean empty = true;
        if (numbered) {
            try (Statement statement = into.createStatement(); ResultSet rows = statement.executeQuery("SELECT COUNT(*) FROM " + target)) {
                empty = rows.next() && rows.getLong(1) == 0;
            }
        }
        int count = 0;
        try (Statement statement = from.createStatement(); ResultSet rows = statement.executeQuery("SELECT * FROM " + source)) {
            ResultSetMetaData info = rows.getMetaData();
            List<String> columns = new ArrayList<>();
            int id = -1;
            for (int i = 1; i <= info.getColumnCount(); i++) {
                String name = info.getColumnName(i).toLowerCase(Locale.ROOT);
                if (numbered && name.equals("id")) {
                    id = i;
                    if (!empty) {
                        continue; // номера уже заняты — MySQL даст новые / the numbers are taken — MySQL gives new ones
                    }
                }
                columns.add(name);
            }
            boolean renumber = id > 0 && !empty && table.equals("records");
            String sql = "INSERT " + (table.equals("balances") ? "" : "IGNORE ") + "INTO " + target + " (" + String.join(", ", columns) + ") VALUES ("
                    + String.join(", ", java.util.Collections.nCopies(columns.size(), "?")) + ")"
                    + (table.equals("balances") ? " ON DUPLICATE KEY UPDATE balance = GREATEST(balance, VALUES(balance))" : "");
            try (PreparedStatement insert = renumber ? into.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS) : into.prepareStatement(sql)) {
                int waiting = 0;
                while (rows.next()) {
                    int at = 1;
                    for (String column : columns) {
                        String value = rows.getString(column);
                        if (table.equals("meta") && column.equals("meta_key") && value != null) {
                            value = renumbered(value, ids);
                        }
                        insert.setString(at++, value);
                    }
                    count++;
                    if (renumber) {
                        insert.executeUpdate();
                        try (ResultSet keys = insert.getGeneratedKeys()) {
                            if (keys.next()) {
                                ids.put(rows.getLong(id), keys.getLong(1));
                            }
                        }
                    } else {
                        insert.addBatch();
                        if (++waiting >= BATCH) {
                            insert.executeBatch();
                            waiting = 0;
                        }
                    }
                }
                if (waiting > 0) {
                    insert.executeBatch();
                }
            }
        }
        return count;
    }

    /** «privat-eff:12» ссылается на номер записи — подставить новый. / "privat-eff:12" refers to a record number — put the new one. */
    static String renumbered(String key, Map<Long, Long> ids) {
        int colon = key.indexOf(':');
        if (colon > 0 && key.startsWith("privat-") && !ids.isEmpty()) {
            try {
                Long now = ids.get(Long.parseLong(key.substring(colon + 1)));
                return now == null ? key : key.substring(0, colon + 1) + now;
            } catch (NumberFormatException exception) {
                return key;
            }
        }
        return key;
    }
}

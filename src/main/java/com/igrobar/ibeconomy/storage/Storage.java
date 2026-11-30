package com.igrobar.ibeconomy.storage;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/** Все запросы к базе. / All database queries. */
public final class Storage implements AutoCloseable {
    private final Database database;
    private final String p;

    public Storage(Database database, String tablePrefix) {
        this.database = database;
        this.p = tablePrefix == null ? "ibeco_" : tablePrefix.replaceAll("[^A-Za-z0-9_]", "");
    }

    public Database database() {
        return this.database;
    }

    private boolean mysql() {
        return this.database.type() == Database.Type.MYSQL;
    }

    public void init() throws SQLException {
        String autoId = this.mysql() ? "BIGINT PRIMARY KEY AUTO_INCREMENT" : "INTEGER PRIMARY KEY AUTOINCREMENT";
        String money = "DECIMAL(36,8)";
        this.database.with(connection -> {
            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "players (uuid VARCHAR(36) NOT NULL PRIMARY KEY, "
                        + "name VARCHAR(32), name_lower VARCHAR(32), last_seen BIGINT NOT NULL DEFAULT 0, last_group VARCHAR(64), "
                        + "pay_toggle_off INT NOT NULL DEFAULT 0, hidden_top INT NOT NULL DEFAULT 0)");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "balances (uuid VARCHAR(36) NOT NULL, "
                        + "currency VARCHAR(32) NOT NULL, wgroup VARCHAR(64) NOT NULL, balance " + money + " NOT NULL, "
                        + "PRIMARY KEY (uuid, currency, wgroup))");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "transactions (id " + autoId + ", time BIGINT NOT NULL, "
                        + "uuid VARCHAR(36) NOT NULL, currency VARCHAR(32) NOT NULL, wgroup VARCHAR(64) NOT NULL, type VARCHAR(24) NOT NULL, "
                        + "amount " + money + " NOT NULL, balance " + money + " NOT NULL, actor VARCHAR(64), other VARCHAR(36), reason VARCHAR(255))");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "orders (order_id VARCHAR(128) NOT NULL PRIMARY KEY, time BIGINT NOT NULL)");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "meta (meta_key VARCHAR(64) NOT NULL PRIMARY KEY, meta_value VARCHAR(255))");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "player_data (uuid VARCHAR(36) NOT NULL, data_key VARCHAR(64) NOT NULL, "
                        + "data_value VARCHAR(255), PRIMARY KEY (uuid, data_key))");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "notes (note_id VARCHAR(36) NOT NULL PRIMARY KEY, currency VARCHAR(32) NOT NULL, "
                        + "amount " + money + " NOT NULL, created_by VARCHAR(36), created_at BIGINT NOT NULL, redeemed_by VARCHAR(36), redeemed_at BIGINT)");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "sync (id " + autoId + ", created BIGINT NOT NULL, "
                        + "origin VARCHAR(64) NOT NULL, payload VARCHAR(1024) NOT NULL)");
                this.index(statement, "idx_" + this.p + "tx_uuid", this.p + "transactions", "uuid, time");
                this.index(statement, "idx_" + this.p + "bal_top", this.p + "balances", "currency, wgroup, balance");
                this.index(statement, "idx_" + this.p + "players_name", this.p + "players", "name_lower");
            }
            return null;
        });
    }

    private void index(Statement statement, String name, String table, String columns) throws SQLException {
        if (this.mysql()) {
            try {
                statement.executeUpdate("CREATE INDEX " + name + " ON " + table + " (" + columns + ")");
            } catch (SQLException exception) {
                // индекс уже есть / index already exists
            }
        } else {
            statement.executeUpdate("CREATE INDEX IF NOT EXISTS " + name + " ON " + table + " (" + columns + ")");
        }
    }

    // ------------------------------------------------------------------ players

    public Rows.Player loadPlayer(UUID uuid) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT name, last_seen, last_group, pay_toggle_off, hidden_top FROM "
                    + this.p + "players WHERE uuid = ?")) {
                statement.setString(1, uuid.toString());
                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        return null;
                    }
                    return new Rows.Player(uuid, result.getString(1), result.getLong(2), result.getString(3),
                            result.getInt(4) != 0, result.getInt(5));
                }
            }
        });
    }

    public void savePlayers(Collection<Rows.Player> players) throws SQLException {
        if (players.isEmpty()) {
            return;
        }
        String sql = this.mysql()
                ? "INSERT INTO " + this.p + "players (uuid, name, name_lower, last_seen, last_group, pay_toggle_off, hidden_top) VALUES (?, ?, ?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE name = VALUES(name), name_lower = VALUES(name_lower), last_seen = VALUES(last_seen), "
                + "last_group = VALUES(last_group), pay_toggle_off = VALUES(pay_toggle_off), hidden_top = VALUES(hidden_top)"
                : "INSERT INTO " + this.p + "players (uuid, name, name_lower, last_seen, last_group, pay_toggle_off, hidden_top) VALUES (?, ?, ?, ?, ?, ?, ?) "
                + "ON CONFLICT(uuid) DO UPDATE SET name = excluded.name, name_lower = excluded.name_lower, last_seen = excluded.last_seen, "
                + "last_group = excluded.last_group, pay_toggle_off = excluded.pay_toggle_off, hidden_top = excluded.hidden_top";
        this.database.with(connection -> this.batch(connection, sql, players, (statement, row) -> {
            statement.setString(1, row.uuid().toString());
            statement.setString(2, row.name());
            statement.setString(3, row.name() == null ? null : row.name().toLowerCase(Locale.ROOT));
            statement.setLong(4, row.lastSeen());
            statement.setString(5, row.lastGroup());
            statement.setInt(6, row.payToggleOff() ? 1 : 0);
            statement.setInt(7, row.hiddenTop());
        }));
    }

    /** Точное имя (без учёта регистра) → UUID. Последний заходивший, если имён несколько. */
    public Rows.Player findByName(String name) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT uuid, name, last_seen, last_group, pay_toggle_off, hidden_top FROM "
                    + this.p + "players WHERE name_lower = ? ORDER BY last_seen DESC")) {
                statement.setString(1, name.toLowerCase(Locale.ROOT));
                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        return null;
                    }
                    return new Rows.Player(UUID.fromString(result.getString(1)), result.getString(2), result.getLong(3),
                            result.getString(4), result.getInt(5) != 0, result.getInt(6));
                }
            }
        });
    }

    public List<String> namesStartingWith(String prefix, int limit) throws SQLException {
        return this.database.with(connection -> {
            List<String> names = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT name FROM " + this.p + "players WHERE name_lower LIKE ? ORDER BY last_seen DESC LIMIT ?")) {
                statement.setString(1, prefix.toLowerCase(Locale.ROOT).replace("%", "") + "%");
                statement.setInt(2, limit);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        names.add(result.getString(1));
                    }
                }
            }
            return names;
        });
    }

    // ------------------------------------------------------------------ balances

    /** Ключ: currency + ":" + group. / Key: currency + ":" + group. */
    public Map<String, BigDecimal> loadBalances(UUID uuid) throws SQLException {
        return this.database.with(connection -> {
            Map<String, BigDecimal> balances = new HashMap<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT currency, wgroup, balance FROM " + this.p + "balances WHERE uuid = ?")) {
                statement.setString(1, uuid.toString());
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        balances.put(result.getString(1) + ":" + result.getString(2), result.getBigDecimal(3));
                    }
                }
            }
            return balances;
        });
    }

    public void saveBalances(Collection<Rows.Balance> rows) throws SQLException {
        if (rows.isEmpty()) {
            return;
        }
        String sql = this.mysql()
                ? "INSERT INTO " + this.p + "balances (uuid, currency, wgroup, balance) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE balance = VALUES(balance)"
                : "INSERT INTO " + this.p + "balances (uuid, currency, wgroup, balance) VALUES (?, ?, ?, ?) ON CONFLICT(uuid, currency, wgroup) DO UPDATE SET balance = excluded.balance";
        this.database.with(connection -> this.batch(connection, sql, rows, (statement, row) -> {
            statement.setString(1, row.uuid().toString());
            statement.setString(2, row.currency());
            statement.setString(3, row.group());
            statement.setBigDecimal(4, row.balance());
        }));
    }

    /** UUID всех, у кого есть запись этой валюты в группе. / Everyone with a row of this currency in the group. */
    public List<UUID> holders(String currency, String group) throws SQLException {
        return this.database.with(connection -> {
            List<UUID> uuids = new ArrayList<>();
            String sql = "SELECT uuid FROM " + this.p + "balances WHERE currency = ?" + (group == null ? "" : " AND wgroup = ?");
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, currency);
                if (group != null) {
                    statement.setString(2, group);
                }
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        uuids.add(UUID.fromString(result.getString(1)));
                    }
                }
            }
            return uuids;
        });
    }

    /** Поставить сумму всем записям валюты в группе (вайп). Возвращает число изменённых строк. */
    public int setAll(String currency, String group, BigDecimal amount) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("UPDATE " + this.p + "balances SET balance = ? WHERE currency = ? AND wgroup = ?")) {
                statement.setBigDecimal(1, amount);
                statement.setString(2, currency);
                statement.setString(3, group);
                return statement.executeUpdate();
            }
        });
    }

    public List<String> groupsOf(String currency) throws SQLException {
        return this.database.with(connection -> {
            List<String> groups = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT DISTINCT wgroup FROM " + this.p + "balances WHERE currency = ?")) {
                statement.setString(1, currency);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        groups.add(result.getString(1));
                    }
                }
            }
            return groups;
        });
    }

    public List<Rows.Top> top(String currency, String group, int limit) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Top> top = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT b.uuid, p.name, b.balance FROM " + this.p + "balances b LEFT JOIN "
                    + this.p + "players p ON p.uuid = b.uuid WHERE b.currency = ? AND b.wgroup = ? AND (p.hidden_top IS NULL OR p.hidden_top = 0) "
                    + "ORDER BY b.balance DESC LIMIT ?")) {
                statement.setString(1, currency);
                statement.setString(2, group);
                statement.setInt(3, limit);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        top.add(new Rows.Top(UUID.fromString(result.getString(1)), result.getString(2), result.getBigDecimal(3)));
                    }
                }
            }
            return top;
        });
    }

    public BigDecimal total(String currency, String group) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT SUM(balance) FROM " + this.p + "balances WHERE currency = ? AND wgroup = ?")) {
                statement.setString(1, currency);
                statement.setString(2, group);
                try (ResultSet result = statement.executeQuery()) {
                    BigDecimal value = result.next() ? result.getBigDecimal(1) : null;
                    return value == null ? BigDecimal.ZERO : value;
                }
            }
        });
    }

    // ------------------------------------------------------------------ transactions

    public void logTransactions(Collection<Rows.Transaction> rows) throws SQLException {
        if (rows.isEmpty()) {
            return;
        }
        String sql = "INSERT INTO " + this.p + "transactions (time, uuid, currency, wgroup, type, amount, balance, actor, other, reason) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        this.database.with(connection -> this.batch(connection, sql, rows, (statement, row) -> {
            statement.setLong(1, row.time());
            statement.setString(2, row.uuid().toString());
            statement.setString(3, row.currency());
            statement.setString(4, row.group());
            statement.setString(5, row.type());
            statement.setBigDecimal(6, row.amount());
            statement.setBigDecimal(7, row.balance());
            statement.setString(8, cut(row.actor(), 64));
            statement.setString(9, row.other() == null ? null : row.other().toString());
            statement.setString(10, cut(row.reason(), 255));
        }));
    }

    public List<Rows.Transaction> history(UUID uuid, String currency, int limit, int offset) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Transaction> rows = new ArrayList<>();
            String sql = "SELECT time, currency, wgroup, type, amount, balance, actor, other, reason FROM " + this.p + "transactions WHERE uuid = ?"
                    + (currency == null ? "" : " AND currency = ?") + " ORDER BY id DESC LIMIT ? OFFSET ?";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                int index = 1;
                statement.setString(index++, uuid.toString());
                if (currency != null) {
                    statement.setString(index++, currency);
                }
                statement.setInt(index++, limit);
                statement.setInt(index, offset);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        String other = result.getString(8);
                        rows.add(new Rows.Transaction(result.getLong(1), uuid, result.getString(2), result.getString(3), result.getString(4),
                                result.getBigDecimal(5), result.getBigDecimal(6), result.getString(7),
                                other == null ? null : UUID.fromString(other), result.getString(9)));
                    }
                }
            }
            return rows;
        });
    }

    /** Сколько игрок получил от других с момента since (для сообщения при входе). */
    public List<Rows.Income> incomeSince(UUID uuid, long since) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Income> rows = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT currency, SUM(amount), COUNT(*) FROM " + this.p
                    + "transactions WHERE uuid = ? AND time > ? AND type IN ('PAY_IN', 'DEPOSIT') GROUP BY currency")) {
                statement.setString(1, uuid.toString());
                statement.setLong(2, since);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        rows.add(new Rows.Income(result.getString(1), result.getBigDecimal(2), result.getInt(3)));
                    }
                }
            }
            return rows;
        });
    }

    public int purgeTransactions(long olderThan) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("DELETE FROM " + this.p + "transactions WHERE time < ?")) {
                statement.setLong(1, olderThan);
                return statement.executeUpdate();
            }
        });
    }

    /** true — номер заказа новый и записан; false — уже был. / true — new order id recorded; false — already seen. */
    public boolean claimOrder(String orderId) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("INSERT INTO " + this.p + "orders (order_id, time) VALUES (?, ?)")) {
                statement.setString(1, cut(orderId, 128));
                statement.setLong(2, System.currentTimeMillis());
                statement.executeUpdate();
                return true;
            } catch (SQLException exception) {
                String state = exception.getSQLState();
                String message = String.valueOf(exception.getMessage()).toLowerCase(Locale.ROOT);
                if ((state != null && state.startsWith("23")) || message.contains("unique") || message.contains("duplicate") || message.contains("constraint")) {
                    return false;
                }
                throw exception;
            }
        });
    }

    // ------------------------------------------------------------------ player data (bank level etc.)

    public String getData(UUID uuid, String key) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT data_value FROM " + this.p + "player_data WHERE uuid = ? AND data_key = ?")) {
                statement.setString(1, uuid.toString());
                statement.setString(2, key);
                try (ResultSet result = statement.executeQuery()) {
                    return result.next() ? result.getString(1) : null;
                }
            }
        });
    }

    public void setData(UUID uuid, String key, String value) throws SQLException {
        String sql = this.mysql()
                ? "INSERT INTO " + this.p + "player_data (uuid, data_key, data_value) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE data_value = VALUES(data_value)"
                : "INSERT INTO " + this.p + "player_data (uuid, data_key, data_value) VALUES (?, ?, ?) ON CONFLICT(uuid, data_key) DO UPDATE SET data_value = excluded.data_value";
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, uuid.toString());
                statement.setString(2, key);
                statement.setString(3, value);
                statement.executeUpdate();
            }
            return null;
        });
    }

    // ------------------------------------------------------------------ network mode: atomic balances

    /** Создать строку баланса, если её нет. / Create a balance row if it does not exist. */
    public void ensureBalance(UUID uuid, String currency, String group, BigDecimal start) throws SQLException {
        String sql = (this.mysql() ? "INSERT IGNORE INTO " : "INSERT OR IGNORE INTO ") + this.p
                + "balances (uuid, currency, wgroup, balance) VALUES (?, ?, ?, ?)";
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, uuid.toString());
                statement.setString(2, currency);
                statement.setString(3, group);
                statement.setBigDecimal(4, start);
                statement.executeUpdate();
            }
            return null;
        });
    }

    /** Баланс прямо из базы; null — строки нет. / Balance straight from the database; null — no row. */
    public BigDecimal readBalance(UUID uuid, String currency, String group) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT balance FROM " + this.p
                    + "balances WHERE uuid = ? AND currency = ? AND wgroup = ?")) {
                statement.setString(1, uuid.toString());
                statement.setString(2, currency);
                statement.setString(3, group);
                try (ResultSet result = statement.executeQuery()) {
                    return result.next() ? result.getBigDecimal(1) : null;
                }
            }
        });
    }

    /**
     * Атомарно прибавить delta (может быть отрицательной), только если результат в пределах min..max.
     * Это одна команда UPDATE, поэтому два сервера не могут потерять изменения друг друга.
     * Atomically add delta (may be negative) only if the result stays within min..max.
     * It is one UPDATE statement, so two servers cannot lose each other's changes.
     */
    public boolean addBalance(UUID uuid, String currency, String group, BigDecimal delta, BigDecimal min, BigDecimal max) throws SQLException {
        // Числа явно приводятся к DECIMAL, чтобы MySQL и SQLite сравнивали их как числа, а не как текст.
        // Values are cast to DECIMAL explicitly so that MySQL and SQLite compare numbers, not text.
        String value = "CAST(? AS DECIMAL(36,8))";
        boolean subtract = delta.signum() < 0;
        String limit = subtract ? " AND balance + " + value + " >= " + value
                : max == null ? "" : " AND balance + " + value + " <= " + value;
        String sql = "UPDATE " + this.p + "balances SET balance = balance + " + value + " WHERE uuid = ? AND currency = ? AND wgroup = ?" + limit;
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setBigDecimal(1, delta);
                statement.setString(2, uuid.toString());
                statement.setString(3, currency);
                statement.setString(4, group);
                if (subtract) {
                    statement.setBigDecimal(5, delta);
                    statement.setBigDecimal(6, min);
                } else if (max != null) {
                    statement.setBigDecimal(5, delta);
                    statement.setBigDecimal(6, max);
                }
                return statement.executeUpdate() > 0;
            }
        });
    }

    /** Сообщение для других серверов сети. / A message for the other servers of the network. */
    public void syncPublish(String origin, String payload) throws SQLException {
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("INSERT INTO " + this.p
                    + "sync (created, origin, payload) VALUES (?, ?, ?)")) {
                statement.setLong(1, System.currentTimeMillis());
                statement.setString(2, origin);
                statement.setString(3, payload.length() > 1024 ? payload.substring(0, 1024) : payload);
                statement.executeUpdate();
            }
            return null;
        });
    }

    /** Сообщения после id (по возрастанию). / Messages after id (ascending). */
    public List<Rows.SyncMessage> syncPoll(long afterId, int limit) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.SyncMessage> messages = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT id, origin, payload FROM " + this.p
                    + "sync WHERE id > ? ORDER BY id LIMIT " + Math.max(1, limit))) {
                statement.setLong(1, afterId);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        messages.add(new Rows.SyncMessage(result.getLong(1), result.getString(2), result.getString(3)));
                    }
                }
            }
            return messages;
        });
    }

    public long syncMaxId() throws SQLException {
        return this.database.with(connection -> {
            try (Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery("SELECT MAX(id) FROM " + this.p + "sync")) {
                return result.next() ? result.getLong(1) : 0L;
            }
        });
    }

    public void syncPurge(long olderThan) throws SQLException {
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("DELETE FROM " + this.p + "sync WHERE created < ?")) {
                statement.setLong(1, olderThan);
                statement.executeUpdate();
            }
            return null;
        });
    }

    /** Все игроки, у которых есть значение ключа. / Every player that has a value for the key. */
    public Map<UUID, String> allData(String key) throws SQLException {
        return this.database.with(connection -> {
            Map<UUID, String> result = new java.util.LinkedHashMap<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT uuid, data_value FROM " + this.p + "player_data WHERE data_key = ? AND data_value IS NOT NULL")) {
                statement.setString(1, key);
                try (ResultSet rows = statement.executeQuery()) {
                    while (rows.next()) {
                        try {
                            result.put(UUID.fromString(rows.getString(1)), rows.getString(2));
                        } catch (IllegalArgumentException ignored) {
                            // плохой uuid
                        }
                    }
                }
            }
            return result;
        });
    }

    // ------------------------------------------------------------------ banknotes

    public void createNote(UUID id, String currency, BigDecimal amount, UUID createdBy) throws SQLException {
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("INSERT INTO " + this.p
                    + "notes (note_id, currency, amount, created_by, created_at) VALUES (?, ?, ?, ?, ?)")) {
                statement.setString(1, id.toString());
                statement.setString(2, currency);
                statement.setBigDecimal(3, amount);
                statement.setString(4, createdBy == null ? null : createdBy.toString());
                statement.setLong(5, System.currentTimeMillis());
                statement.executeUpdate();
            }
            return null;
        });
    }

    /**
     * Погасить банкноту: true — только что погашена, false — нет такой или уже погашена (дюп).
     * Redeem a banknote: true — redeemed now, false — unknown or already redeemed (dupe).
     */
    public boolean redeemNote(UUID id, String currency, BigDecimal amount, UUID by) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("UPDATE " + this.p
                    + "notes SET redeemed_by = ?, redeemed_at = ? WHERE note_id = ? AND currency = ? AND amount = ? AND redeemed_at IS NULL")) {
                statement.setString(1, by.toString());
                statement.setLong(2, System.currentTimeMillis());
                statement.setString(3, id.toString());
                statement.setString(4, currency);
                statement.setBigDecimal(5, amount);
                return statement.executeUpdate() == 1;
            }
        });
    }

    // ------------------------------------------------------------------ backups

    public List<Rows.Balance> allBalances() throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Balance> rows = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT uuid, currency, wgroup, balance FROM " + this.p + "balances");
                 ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    rows.add(new Rows.Balance(UUID.fromString(result.getString(1)), result.getString(2), result.getString(3), result.getBigDecimal(4)));
                }
            }
            return rows;
        });
    }

    // ------------------------------------------------------------------ helpers

    @FunctionalInterface
    private interface Binder<T> {
        void bind(PreparedStatement statement, T row) throws SQLException;
    }

    private <T> Void batch(Connection connection, String sql, Collection<T> rows, Binder<T> binder) throws SQLException {
        boolean auto = connection.getAutoCommit();
        connection.setAutoCommit(false);
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            int count = 0;
            for (T row : rows) {
                binder.bind(statement, row);
                statement.addBatch();
                if (++count % 500 == 0) {
                    statement.executeBatch();
                }
            }
            statement.executeBatch();
            connection.commit();
        } catch (SQLException exception) {
            connection.rollback();
            throw exception;
        } finally {
            connection.setAutoCommit(auto);
        }
        return null;
    }

    private static String cut(String value, int max) {
        return value == null || value.length() <= max ? value : value.substring(0, max);
    }

    @Override
    public void close() {
        this.database.close();
    }
}

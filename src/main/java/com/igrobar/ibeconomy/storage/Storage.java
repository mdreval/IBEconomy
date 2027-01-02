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

    public String prefix() {
        return this.p;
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
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "records (id " + autoId + ", kind VARCHAR(24) NOT NULL, "
                        + "uuid VARCHAR(36) NOT NULL, wgroup VARCHAR(64) NOT NULL, currency VARCHAR(32) NOT NULL, amount " + money + " NOT NULL, "
                        + "extra VARCHAR(255), created BIGINT NOT NULL, until_time BIGINT NOT NULL DEFAULT 0)");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "shared (kind VARCHAR(24) NOT NULL, id VARCHAR(120) NOT NULL, "
                        + "version BIGINT NOT NULL, data " + (this.mysql() ? "MEDIUMTEXT" : "TEXT") + " NOT NULL, PRIMARY KEY (kind, id))"
                        + (this.mysql() ? " ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_bin" : ""));
                // 1.5.2: убийства и онлайн: slot — начало часа (мс), 0 — за всё время, 1 — с последнего вайпа карты
                // 1.5.2: kills and playtime: slot — the start of an hour (ms), 0 — all time, 1 — since the map's last wipe
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS " + this.p + "activity (kind VARCHAR(16) NOT NULL, wgroup VARCHAR(64) NOT NULL, "
                        + "slot BIGINT NOT NULL, uuid VARCHAR(36) NOT NULL, amount BIGINT NOT NULL DEFAULT 0, PRIMARY KEY (kind, wgroup, slot, uuid))");
                this.unicode(statement);
                this.index(statement, "idx_" + this.p + "records_kind", this.p + "records", "kind, uuid");
                this.index(statement, "idx_" + this.p + "tx_uuid", this.p + "transactions", "uuid, time");
                this.index(statement, "idx_" + this.p + "bal_top", this.p + "balances", "currency, wgroup, balance");
                this.index(statement, "idx_" + this.p + "players_name", this.p + "players", "name_lower");
                this.index(statement, "idx_" + this.p + "tx_time", this.p + "transactions", "time");
            }
            return null;
        });
    }

    /**
     * 1.5.2: MariaDB и старый MySQL создают таблицы в latin1 — кириллица и смайлы в них не помещаются. Переводим в utf8mb4 (один раз).
     * 1.5.2: MariaDB and old MySQL create tables in latin1 — Cyrillic and emoji don't fit there. Converted to utf8mb4 (once).
     */
    private void unicode(Statement statement) throws SQLException {
        if (!this.mysql()) {
            return;
        }
        List<String> old = new ArrayList<>();
        try (ResultSet rows = statement.executeQuery("SELECT TABLE_NAME, TABLE_COLLATION FROM information_schema.TABLES WHERE TABLE_SCHEMA = DATABASE()")) {
            while (rows.next()) {
                String collation = rows.getString(2);
                if (rows.getString(1) != null && collation != null && !collation.startsWith("utf8")
                        && TABLES.stream().anyMatch(name -> (this.p + name).equalsIgnoreCase(name(rows)))) {
                    old.add(rows.getString(1));
                }
            }
        }
        for (String table : old) {
            try {
                statement.executeUpdate("ALTER TABLE " + table + " CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci");
            } catch (SQLException exception) {
                // другой сервер сети уже переводит таблицу / another network server is converting it already
            }
        }
    }

    private static String name(ResultSet rows) {
        try {
            return rows.getString(1);
        } catch (SQLException exception) {
            return "";
        }
    }

    /** Все таблицы плагина. / All tables of the plugin. */
    public static final List<String> TABLES = List.of("players", "balances", "transactions", "orders", "meta", "player_data", "notes", "sync", "records", "shared", "activity");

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

    /**
     * 1.5.2: топ всего сервера: деньги игрока на всех картах вместе. Служебная «default» не считается, если есть обычные карты.
     * 1.5.2: the whole server's top: a player's money on all maps together. The service "default" is left out when there are real maps.
     */
    private List<Rows.Top> serverTop(String currency, int limit) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Top> top = new ArrayList<>();
            for (boolean service : new boolean[] {false, true}) {
                try (PreparedStatement statement = connection.prepareStatement("SELECT b.uuid, MAX(p.name), SUM(b.balance) AS total FROM " + this.p + "balances b LEFT JOIN "
                        + this.p + "players p ON p.uuid = b.uuid WHERE b.currency = ? " + (service ? "" : "AND b.wgroup <> 'default' ")
                        + "AND (p.hidden_top IS NULL OR p.hidden_top = 0) GROUP BY b.uuid ORDER BY total DESC LIMIT ?")) {
                    statement.setString(1, currency);
                    statement.setInt(2, limit);
                    try (ResultSet result = statement.executeQuery()) {
                        while (result.next()) {
                            top.add(new Rows.Top(UUID.fromString(result.getString(1)), result.getString(2), result.getBigDecimal(3)));
                        }
                    }
                }
                if (!top.isEmpty()) {
                    break;
                }
            }
            return top;
        });
    }

    private static boolean server(String group) {
        return com.igrobar.ibeconomy.config.WorldGroups.SERVER.equals(group);
    }

    public List<Rows.Top> top(String currency, String group, int limit) throws SQLException {
        if (server(group)) {
            return this.serverTop(currency, limit);
        }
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
            try (PreparedStatement statement = connection.prepareStatement("SELECT SUM(balance) FROM " + this.p + "balances WHERE currency = ?"
                    + (server(group) ? "" : " AND wgroup = ?"))) {
                statement.setString(1, currency);
                if (!server(group)) {
                    statement.setString(2, group);
                }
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
        return this.history(uuid, currency, "all", limit, offset);
    }

    /** kind — вид из TxType.KINDS, all — все. / kind — one of TxType.KINDS, all — everything. */
    public List<Rows.Transaction> history(UUID uuid, String currency, String kind, int limit, int offset) throws SQLException {
        // названия типов — наши константы, в запрос можно вписать прямо / type names are our constants, safe to put into the query
        String types = java.util.Arrays.stream(com.igrobar.ibeconomy.account.TxType.values()).filter(type -> type.kind().equals(kind))
                .map(type -> "'" + type.name() + "'").collect(java.util.stream.Collectors.joining(","));
        return this.database.with(connection -> {
            List<Rows.Transaction> rows = new ArrayList<>();
            String sql = "SELECT time, currency, wgroup, type, amount, balance, actor, other, reason FROM " + this.p + "transactions WHERE uuid = ?"
                    + (currency == null ? "" : " AND currency = ?") + (types.isEmpty() ? "" : " AND type IN (" + types + ")") + " ORDER BY id DESC LIMIT ? OFFSET ?";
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
                if (duplicate(exception)) {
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

    /** Последняя строка остаётся: иначе старый MySQL после перезапуска начал бы номера заново. / The last row stays: an old MySQL would restart ids. */
    public void syncPurge(long olderThan) throws SQLException {
        long last = this.syncMaxId();
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("DELETE FROM " + this.p + "sync WHERE created < ? AND id < ?")) {
                statement.setLong(1, olderThan);
                statement.setLong(2, last);
                statement.executeUpdate();
            }
            return null;
        });
    }

    /** Сообщения с этими номерами (появились позже соседей). / Messages with these ids (they appeared after their neighbours). */
    public List<Rows.SyncMessage> syncByIds(Collection<Long> ids) throws SQLException {
        if (ids.isEmpty()) {
            return List.of();
        }
        String in = String.join(",", ids.stream().map(String::valueOf).toList());
        return this.database.with(connection -> {
            List<Rows.SyncMessage> messages = new ArrayList<>();
            try (Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery("SELECT id, origin, payload FROM " + this.p + "sync WHERE id IN (" + in + ") ORDER BY id")) {
                while (result.next()) {
                    messages.add(new Rows.SyncMessage(result.getLong(1), result.getString(2), result.getString(3)));
                }
            }
            return messages;
        });
    }

    // ------------------------------------------------------------------ shared data of a network (1.5.2)

    /** Часы базы (мс) — одни на всю сеть. / The database clock (ms) — one for the whole network. */
    public long clock() throws SQLException {
        if (!this.mysql()) {
            return System.currentTimeMillis();
        }
        return this.database.with(connection -> {
            try (Statement statement = connection.createStatement(); ResultSet result = statement.executeQuery("SELECT UNIX_TIMESTAMP(NOW(3)) * 1000")) {
                return result.next() ? result.getBigDecimal(1).longValue() : System.currentTimeMillis();
            }
        });
    }

    /** Все строки вида: id → [версия, данные]. / All rows of a kind: id → [version, data]. */
    public Map<String, Rows.Shared> sharedAll(String kind) throws SQLException {
        return this.database.with(connection -> {
            Map<String, Rows.Shared> result = new java.util.LinkedHashMap<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT id, version, data FROM " + this.p + "shared WHERE kind = ?")) {
                statement.setString(1, kind);
                try (ResultSet rows = statement.executeQuery()) {
                    while (rows.next()) {
                        result.put(rows.getString(1), new Rows.Shared(rows.getLong(2), rows.getString(3)));
                    }
                }
            }
            return result;
        });
    }

    /** Только версии — дёшево сверить память с базой. / Versions only — a cheap way to compare memory with the database. */
    public Map<String, Long> sharedVersions(String kind) throws SQLException {
        return this.database.with(connection -> {
            Map<String, Long> result = new HashMap<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT id, version FROM " + this.p + "shared WHERE kind = ?")) {
                statement.setString(1, kind);
                try (ResultSet rows = statement.executeQuery()) {
                    while (rows.next()) {
                        result.put(rows.getString(1), rows.getLong(2));
                    }
                }
            }
            return result;
        });
    }

    public Rows.Shared sharedGet(String kind, String id) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT version, data FROM " + this.p + "shared WHERE kind = ? AND id = ?")) {
                statement.setString(1, kind);
                statement.setString(2, id);
                try (ResultSet rows = statement.executeQuery()) {
                    return rows.next() ? new Rows.Shared(rows.getLong(1), rows.getString(2)) : null;
                }
            }
        });
    }

    /** Добавить; false — такая строка уже есть. / Insert; false — the row already exists. */
    public boolean sharedInsert(String kind, String id, long version, String data) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("INSERT INTO " + this.p + "shared (kind, id, version, data) VALUES (?, ?, ?, ?)")) {
                statement.setString(1, kind);
                statement.setString(2, id);
                statement.setLong(3, version);
                statement.setString(4, data);
                return statement.executeUpdate() > 0;
            } catch (SQLException exception) {
                if (duplicate(exception)) {
                    return false;
                }
                throw exception;
            }
        });
    }

    /** Заменить, только если версия всё ещё та же; false — кто-то успел раньше. / Replace only while the version is the same. */
    public boolean sharedUpdate(String kind, String id, long version, long next, String data) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("UPDATE " + this.p + "shared SET version = ?, data = ? WHERE kind = ? AND id = ? AND version = ?")) {
                statement.setLong(1, next);
                statement.setString(2, data);
                statement.setString(3, kind);
                statement.setString(4, id);
                statement.setLong(5, version);
                return statement.executeUpdate() > 0;
            }
        });
    }

    /** Забрать (удалить) строку этой версии; true — только у одного сервера. / Take (delete) a row of this version; true on one server only. */
    public boolean sharedDelete(String kind, String id, long version) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("DELETE FROM " + this.p + "shared WHERE kind = ? AND id = ? AND version = ?")) {
                statement.setString(1, kind);
                statement.setString(2, id);
                statement.setLong(3, version);
                return statement.executeUpdate() > 0;
            }
        });
    }

    private static boolean duplicate(SQLException exception) {
        String state = exception.getSQLState();
        String message = String.valueOf(exception.getMessage()).toLowerCase(Locale.ROOT);
        return state != null && state.startsWith("23") || message.contains("unique") || message.contains("duplicate") || message.contains("constraint");
    }

    /**
     * Заменить значение meta, только если оно всё ещё expected (null — ещё нет); false — его уже изменил другой сервер.
     * Replace a meta value only while it is still expected (null — absent); false — another server has changed it.
     */
    public boolean swapMeta(String key, String expected, String value) throws SQLException {
        if (expected != null && expected.equals(value)) {
            return true;
        }
        return this.database.with(connection -> {
            String sql = expected == null ? "INSERT INTO " + this.p + "meta (meta_value, meta_key) VALUES (?, ?)"
                    : value == null ? "DELETE FROM " + this.p + "meta WHERE meta_key = ? AND meta_value = ?"
                    : "UPDATE " + this.p + "meta SET meta_value = ? WHERE meta_key = ? AND meta_value = ?";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                int at = 1;
                if (value != null) {
                    statement.setString(at++, cut(value, 255));
                } else if (expected == null) {
                    return true; // нет и не нужно / absent and not wanted
                }
                statement.setString(at++, cut(key, 64));
                if (expected != null) {
                    statement.setString(at, expected);
                }
                return statement.executeUpdate() > 0;
            } catch (SQLException exception) {
                if (expected == null && duplicate(exception)) {
                    return false;
                }
                throw exception;
            }
        });
    }

    /** Прибавить к числу в meta, не теряя изменений других серверов; возвращает итог. / Add to a meta number without losing other servers' changes. */
    public BigDecimal addMeta(String key, BigDecimal delta) throws SQLException {
        for (int i = 0; i < 200; i++) {
            String now = this.getMeta(key);
            BigDecimal next;
            try {
                next = (now == null ? BigDecimal.ZERO : new BigDecimal(now)).add(delta);
            } catch (NumberFormatException exception) {
                next = delta;
            }
            if (this.swapMeta(key, now, next.toPlainString())) {
                return next;
            }
        }
        throw new SQLException("meta " + key + " is too busy");
    }

    /** Забрать значение meta: достаётся только одному серверу. / Take a meta value: only one server gets it. */
    public String takeMeta(String key) throws SQLException {
        for (int i = 0; i < 200; i++) {
            String now = this.getMeta(key);
            if (now == null || this.swapMeta(key, now, null)) {
                return now;
            }
        }
        throw new SQLException("meta " + key + " is too busy");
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

    // ------------------------------------------------------------------ 1.1.0: meta, ids, statistics

    public String getMeta(String key) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT meta_value FROM " + this.p + "meta WHERE meta_key = ?")) {
                statement.setString(1, cut(key, 64));
                try (ResultSet result = statement.executeQuery()) {
                    return result.next() ? result.getString(1) : null;
                }
            }
        });
    }

    public void setMeta(String key, String value) throws SQLException {
        String sql = value == null ? "DELETE FROM " + this.p + "meta WHERE meta_key = ?" : this.mysql()
                ? "INSERT INTO " + this.p + "meta (meta_key, meta_value) VALUES (?, ?) ON DUPLICATE KEY UPDATE meta_value = VALUES(meta_value)"
                : "INSERT INTO " + this.p + "meta (meta_key, meta_value) VALUES (?, ?) ON CONFLICT(meta_key) DO UPDATE SET meta_value = excluded.meta_value";
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, cut(key, 64));
                if (value != null) {
                    statement.setString(2, cut(value, 255));
                }
                statement.executeUpdate();
            }
            return null;
        });
    }

    /** Все значения meta, ключ которых начинается с prefix. / All meta values whose key starts with prefix. */
    public Map<String, String> metaStartingWith(String prefix) throws SQLException {
        return this.database.with(connection -> {
            Map<String, String> result = new java.util.TreeMap<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT meta_key, meta_value FROM " + this.p + "meta WHERE meta_key LIKE ?")) {
                statement.setString(1, prefix.replace("%", "") + "%");
                try (ResultSet rows = statement.executeQuery()) {
                    while (rows.next()) {
                        result.put(rows.getString(1), rows.getString(2));
                    }
                }
            }
            return result;
        });
    }

    private static Rows.TxEntry entry(ResultSet result) throws SQLException {
        String other = result.getString(10);
        return new Rows.TxEntry(result.getLong(1), new Rows.Transaction(result.getLong(2), UUID.fromString(result.getString(3)), result.getString(4),
                result.getString(5), result.getString(6), result.getBigDecimal(7), result.getBigDecimal(8), result.getString(9),
                other == null ? null : UUID.fromString(other), result.getString(11)));
    }

    private static final String TX_COLUMNS = "id, time, uuid, currency, wgroup, type, amount, balance, actor, other, reason";

    /** История с номерами операций (для /eco history и /eco undo). / History with operation ids. */
    public List<Rows.TxEntry> historyWithIds(UUID uuid, String currency, int limit, int offset) throws SQLException {
        return this.historyWithIds(uuid, currency, "all", 0, BigDecimal.ZERO, limit, offset);
    }

    /** 1.6.2: uuid = null — все игроки; kind — вид из TxType.KINDS; since — с какого времени; least — от какой суммы. / uuid = null — every player; kind — one of TxType.KINDS; since — from when; least — from what amount. */
    public List<Rows.TxEntry> historyWithIds(UUID uuid, String currency, String kind, long since, BigDecimal least, int limit, int offset) throws SQLException {
        String types = types(type -> type.kind().equals(kind));
        List<Object> values = new ArrayList<>();
        StringBuilder where = new StringBuilder("1 = 1");
        if (uuid != null) {
            where.append(" AND uuid = ?");
            values.add(uuid.toString());
        }
        if (currency != null) {
            where.append(" AND currency = ?");
            values.add(currency);
        }
        if (since > 0) {
            where.append(" AND time >= ?");
            values.add(since);
        }
        if (least.signum() > 0) {
            where.append(" AND amount >= ?");
            values.add(least);
        }
        if (!types.isEmpty()) {
            where.append(" AND type IN (").append(types).append(")");
        }
        return this.database.with(connection -> {
            List<Rows.TxEntry> rows = new ArrayList<>();
            String sql = "SELECT " + TX_COLUMNS + " FROM " + this.p + "transactions WHERE " + where + " ORDER BY id DESC LIMIT ? OFFSET ?";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                int index = 1;
                for (Object value : values) {
                    if (value instanceof BigDecimal number) {
                        statement.setBigDecimal(index++, number);
                    } else {
                        statement.setObject(index++, value);
                    }
                }
                statement.setInt(index++, limit);
                statement.setInt(index, offset);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        rows.add(entry(result));
                    }
                }
            }
            return rows;
        });
    }

    /** Типы операций для запроса: это наши константы, в запрос можно вписать прямо. / Operation types for a query: our own constants, safe to put into it. */
    private static String types(java.util.function.Predicate<com.igrobar.ibeconomy.account.TxType> which) {
        return java.util.Arrays.stream(com.igrobar.ibeconomy.account.TxType.values()).filter(which).map(type -> "'" + type.name() + "'").collect(java.util.stream.Collectors.joining(","));
    }

    /** 1.6.2: кто сколько получил от сервера и других плагинов с момента since. / Who has received how much from the server and other plugins since then. */
    public List<Rows.Top> receivedSince(String currency, long since, int limit) throws SQLException {
        String types = types(type -> type.isSource() || type == com.igrobar.ibeconomy.account.TxType.DEPOSIT);
        return this.database.with(connection -> {
            List<Rows.Top> rows = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT uuid, SUM(amount) AS total FROM " + this.p + "transactions WHERE time >= ? AND currency = ? AND type IN (" + types
                    + ") GROUP BY uuid ORDER BY total DESC LIMIT ?")) {
                statement.setLong(1, since);
                statement.setString(2, currency);
                statement.setInt(3, limit);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        rows.add(new Rows.Top(UUID.fromString(result.getString(1)), "", result.getBigDecimal(2)));
                    }
                }
            }
            return rows;
        });
    }

    public Rows.TxEntry transaction(long id) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT " + TX_COLUMNS + " FROM " + this.p + "transactions WHERE id = ?")) {
                statement.setLong(1, id);
                try (ResultSet result = statement.executeQuery()) {
                    return result.next() ? entry(result) : null;
                }
            }
        });
    }

    /**
     * Вторая половина перевода: PAY_OUT ↔ PAY_IN у второго игрока, записанная почти одновременно (ближайшая по номеру).
     * The other half of a transfer: PAY_OUT ↔ PAY_IN of the other player written almost at the same time (closest id).
     */
    public Rows.TxEntry counterpart(Rows.TxEntry entry, String otherType) throws SQLException {
        Rows.Transaction tx = entry.tx();
        if (tx.other() == null) {
            return null;
        }
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT " + TX_COLUMNS + " FROM " + this.p + "transactions "
                    + "WHERE uuid = ? AND other = ? AND type = ? AND currency = ? AND time BETWEEN ? AND ? ORDER BY id")) {
                // сумма может отличаться на налог перевода / the amount may differ by the transfer tax
                statement.setString(1, tx.other().toString());
                statement.setString(2, tx.uuid().toString());
                statement.setString(3, otherType);
                statement.setString(4, tx.currency());
                statement.setLong(5, tx.time() - 5000);
                statement.setLong(6, tx.time() + 5000);
                Rows.TxEntry best = null;
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        Rows.TxEntry candidate = entry(result);
                        if (best == null || Math.abs(candidate.id() - entry.id()) < Math.abs(best.id() - entry.id())) {
                            best = candidate;
                        }
                    }
                }
                return best;
            }
        });
    }

    /** Суммы операций по валютам и типам с момента since. / Sums of operations by currency and type since a moment. */
    /**
     * Кто больше всех заработал с момента since (сумма операций указанных типов).
     * Who earned the most since a moment (sum of operations of the given types).
     */
    public List<Rows.Top> earnedTop(String currency, String group, long since, java.util.Collection<String> types, int limit) throws SQLException {
        if (types.isEmpty()) {
            return new ArrayList<>();
        }
        return this.database.with(connection -> {
            List<Rows.Top> top = new ArrayList<>();
            String marks = String.join(", ", java.util.Collections.nCopies(types.size(), "?"));
            try (PreparedStatement statement = connection.prepareStatement("SELECT t.uuid, MAX(p.name), SUM(t.amount) AS earned FROM " + this.p
                    + "transactions t LEFT JOIN " + this.p + "players p ON p.uuid = t.uuid WHERE t.time >= ? AND t.currency = ? " + (server(group) ? "" : "AND t.wgroup = ? ")
                    + "AND t.type IN (" + marks + ") AND (p.hidden_top IS NULL OR p.hidden_top = 0) GROUP BY t.uuid ORDER BY earned DESC LIMIT ?")) {
                int index = 1;
                statement.setLong(index++, since);
                statement.setString(index++, currency);
                if (!server(group)) {
                    statement.setString(index++, group);
                }
                for (String type : types) {
                    statement.setString(index++, type);
                }
                statement.setInt(index, limit);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        BigDecimal sum = result.getBigDecimal(3);
                        if (sum != null && sum.signum() > 0) {
                            top.add(new Rows.Top(UUID.fromString(result.getString(1)), result.getString(2), sum));
                        }
                    }
                }
            }
            return top;
        });
    }

    /** 1.5.2: прибавить убийства или минуты онлайна. / Add kills or minutes online. */
    public void addActivity(String kind, String group, long slot, UUID uuid, long amount) throws SQLException {
        String insert = "INSERT INTO " + this.p + "activity (kind, wgroup, slot, uuid, amount) VALUES (?, ?, ?, ?, ?) ";
        String sql = insert + (this.mysql() ? "ON DUPLICATE KEY UPDATE amount = amount + VALUES(amount)"
                : "ON CONFLICT(kind, wgroup, slot, uuid) DO UPDATE SET amount = amount + excluded.amount");
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                for (long one : new long[] {slot, 0L, 1L}) {
                    statement.setString(1, kind);
                    statement.setString(2, group);
                    statement.setLong(3, one);
                    statement.setString(4, uuid.toString());
                    statement.setLong(5, amount);
                    statement.executeUpdate();
                }
            }
            return null;
        });
    }

    /** Лучшие по сумме слотов [from, to); скрытые из топа не попадают. / The best over slots [from, to); hidden players are left out. */
    public List<Rows.Top> activityTop(String kind, String group, long from, long to, int limit) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Top> top = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT a.uuid, MAX(p.name), SUM(a.amount) AS total FROM " + this.p
                    + "activity a LEFT JOIN " + this.p + "players p ON p.uuid = a.uuid WHERE a.kind = ? " + (server(group) ? "" : "AND a.wgroup = ? ") + "AND a.slot >= ? AND a.slot < ? "
                    + "AND (p.hidden_top IS NULL OR p.hidden_top = 0) GROUP BY a.uuid ORDER BY total DESC, a.uuid LIMIT ?")) {
                int index = 1;
                statement.setString(index++, kind);
                if (!server(group)) {
                    statement.setString(index++, group);
                }
                statement.setLong(index++, from);
                statement.setLong(index++, to);
                statement.setInt(index, limit);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        long sum = result.getLong(3);
                        if (sum > 0) {
                            top.add(new Rows.Top(UUID.fromString(result.getString(1)), result.getString(2), BigDecimal.valueOf(sum)));
                        }
                    }
                }
            }
            return top;
        });
    }

    public long activityOf(String kind, String group, long from, long to, UUID uuid) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT SUM(amount) FROM " + this.p
                    + "activity WHERE kind = ? " + (server(group) ? "" : "AND wgroup = ? ") + "AND slot >= ? AND slot < ? AND uuid = ?")) {
                int index = 1;
                statement.setString(index++, kind);
                if (!server(group)) {
                    statement.setString(index++, group);
                }
                statement.setLong(index++, from);
                statement.setLong(index++, to);
                statement.setString(index, uuid.toString());
                try (ResultSet result = statement.executeQuery()) {
                    return result.next() ? result.getLong(1) : 0L;
                }
            }
        });
    }

    /** Новый вайп карты: счёт «с вайпа» с нуля. / A map's wipe: the "since the wipe" count starts over. */
    public void activityWiped(String group) throws SQLException {
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("DELETE FROM " + this.p + "activity WHERE wgroup = ? AND slot = 1")) {
                statement.setString(1, group);
                statement.executeUpdate();
            }
            return null;
        });
    }

    /** Старые часы не нужны: «за всё время» хранится отдельно. / Old hours are not needed: the all-time count is kept separately. */
    public void activityPrune(long before) throws SQLException {
        this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("DELETE FROM " + this.p + "activity WHERE slot > 1 AND slot < ?")) {
                statement.setLong(1, before);
                statement.executeUpdate();
            }
            return null;
        });
    }

    /**
     * Суммы по интервалам (час, день): номер интервала → тип → сумма. offset — сдвиг часового пояса в мс.
     * Sums per interval (hour, day): bucket number → type → sum. offset — time zone shift in ms.
     */
    public java.util.TreeMap<Long, Map<String, BigDecimal>> bucketFlows(String currency, long since, long bucket, long offset) throws SQLException {
        return this.database.with(connection -> {
            java.util.TreeMap<Long, Map<String, BigDecimal>> buckets = new java.util.TreeMap<>();
            String expression = this.mysql() ? "(time + ?) DIV ?" : "(time + ?) / ?";
            try (PreparedStatement statement = connection.prepareStatement("SELECT " + expression + " AS b, type, SUM(amount) FROM " + this.p
                    + "transactions WHERE time >= ? AND currency = ? GROUP BY b, type")) {
                statement.setLong(1, offset);
                statement.setLong(2, bucket);
                statement.setLong(3, since);
                statement.setString(4, currency);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        BigDecimal amount = result.getBigDecimal(3);
                        if (amount != null) {
                            buckets.computeIfAbsent(result.getLong(1), key -> new java.util.HashMap<>()).merge(result.getString(2), amount, BigDecimal::add);
                        }
                    }
                }
            }
            return buckets;
        });
    }

    /** 1.5.1: движения одного игрока по типам. / 1.5.1: one player's flows by type. */
    public Map<String, BigDecimal> playerFlows(UUID uuid, String currency, String group, long from, long to) throws SQLException {
        return this.database.with(connection -> {
            Map<String, BigDecimal> rows = new java.util.HashMap<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT type, SUM(amount) FROM " + this.p
                    + "transactions WHERE uuid = ? AND time >= ? AND time < ? AND currency = ? AND wgroup = ? GROUP BY type")) {
                statement.setString(1, uuid.toString());
                statement.setLong(2, from);
                statement.setLong(3, to);
                statement.setString(4, currency);
                statement.setString(5, group);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        BigDecimal sum = result.getBigDecimal(2);
                        rows.put(result.getString(1), sum == null ? BigDecimal.ZERO : sum);
                    }
                }
            }
            return rows;
        });
    }

    /** 1.5.1: когда выписан чек (0 — не найден). / 1.5.1: when a banknote was written (0 — not found). */
    public long noteCreated(UUID id) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT created_at FROM " + this.p + "notes WHERE note_id = ?")) {
                statement.setString(1, id.toString());
                try (ResultSet result = statement.executeQuery()) {
                    return result.next() ? result.getLong(1) : 0L;
                }
            }
        });
    }

    /** 1.5.4: сколько игроков знает плагин; счёт клана («[WOLF]») и казна — не игроки. / How many players; clan accounts and the treasury aren't players. */
    public int playerCount() throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT COUNT(*) FROM " + this.p + "players WHERE last_seen > 0 AND name IS NOT NULL AND name NOT LIKE '[%'");
                    ResultSet result = statement.executeQuery()) {
                return result.next() ? result.getInt(1) : 0;
            }
        });
    }

    public List<Rows.Flow> flows(long since) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Flow> rows = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT currency, type, SUM(amount), COUNT(*) FROM " + this.p
                    + "transactions WHERE time >= ? GROUP BY currency, type")) {
                statement.setLong(1, since);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        BigDecimal sum = result.getBigDecimal(3);
                        rows.add(new Rows.Flow(result.getString(1), result.getString(2), sum == null ? BigDecimal.ZERO : sum, result.getLong(4)));
                    }
                }
            }
            return rows;
        });
    }

    /** Игроки, которые не заходили с момента before. / Players who have not joined since a moment. */
    public List<UUID> playersSeenBefore(long before) throws SQLException {
        return this.database.with(connection -> {
            List<UUID> rows = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT uuid FROM " + this.p + "players WHERE last_seen > 0 AND last_seen < ?")) {
                statement.setLong(1, before);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        try {
                            rows.add(UUID.fromString(result.getString(1)));
                        } catch (IllegalArgumentException ignored) {
                            // плохой uuid
                        }
                    }
                }
            }
            return rows;
        });
    }

    /** Сумма всех балансов валюты (все карты). / Sum of all balances of a currency (all maps). */
    public BigDecimal totalAll(String currency) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT SUM(balance) FROM " + this.p + "balances WHERE currency = ?")) {
                statement.setString(1, currency);
                try (ResultSet result = statement.executeQuery()) {
                    BigDecimal value = result.next() ? result.getBigDecimal(1) : null;
                    return value == null ? BigDecimal.ZERO : value;
                }
            }
        });
    }

    /**
     * 1.5.0: есть ли у других игроков заработанные деньги (не ноль и не нетронутый стартовый баланс) — для /ibe setup.
     * 1.5.0: whether other players have earned money (not zero and not an untouched starting balance) — for /ibe setup.
     */
    public boolean othersHaveMoney(String currency, UUID except, BigDecimal starting) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT balance FROM " + this.p + "balances WHERE currency = ? AND uuid <> ?")) {
                statement.setString(1, currency);
                statement.setString(2, except.toString());
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        BigDecimal value = result.getBigDecimal(1);
                        if (value != null && value.signum() != 0 && value.compareTo(starting) != 0) {
                            return true;
                        }
                    }
                    return false;
                }
            }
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

    // ------------------------------------------------------------------ 1.1.0: records (loans, deposits, bounties, lottery)

    private static final String RECORD_COLUMNS = "id, kind, uuid, wgroup, currency, amount, extra, created, until_time";

    private static Rows.Record record(ResultSet result) throws SQLException {
        return new Rows.Record(result.getLong(1), result.getString(2), UUID.fromString(result.getString(3)), result.getString(4),
                result.getString(5), result.getBigDecimal(6), result.getString(7), result.getLong(8), result.getLong(9));
    }

    /** Новая запись; возвращает её номер. / New record; returns its id. */
    public long addRecord(String kind, UUID uuid, String group, String currency, BigDecimal amount, String extra, long until) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("INSERT INTO " + this.p + "records (kind, uuid, wgroup, currency, amount, extra, created, until_time) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)", java.sql.Statement.RETURN_GENERATED_KEYS)) {
                statement.setString(1, kind);
                statement.setString(2, uuid.toString());
                statement.setString(3, group);
                statement.setString(4, currency);
                statement.setBigDecimal(5, amount);
                statement.setString(6, extra == null ? null : cut(extra, 255));
                statement.setLong(7, System.currentTimeMillis());
                statement.setLong(8, until);
                statement.executeUpdate();
                try (ResultSet keys = statement.getGeneratedKeys()) {
                    return keys.next() ? keys.getLong(1) : -1L;
                }
            }
        });
    }

    /** Записи одного вида (uuid == null — всех игроков). / Records of one kind (uuid == null — every player). */
    public List<Rows.Record> records(String kind, UUID uuid) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Record> rows = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT " + RECORD_COLUMNS + " FROM " + this.p + "records WHERE kind = ?"
                    + (uuid == null ? "" : " AND uuid = ?") + " ORDER BY id")) {
                statement.setString(1, kind);
                if (uuid != null) {
                    statement.setString(2, uuid.toString());
                }
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        rows.add(record(result));
                    }
                }
            }
            return rows;
        });
    }

    /** Записи, срок которых наступил. / Records whose time has come. */
    public List<Rows.Record> recordsDue(String kind, long now) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Record> rows = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT " + RECORD_COLUMNS + " FROM " + this.p + "records "
                    + "WHERE kind = ? AND until_time > 0 AND until_time <= ? ORDER BY id")) {
                statement.setString(1, kind);
                statement.setLong(2, now);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        rows.add(record(result));
                    }
                }
            }
            return rows;
        });
    }

    public Rows.Record recordById(long id) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("SELECT " + RECORD_COLUMNS + " FROM " + this.p + "records WHERE id = ?")) {
                statement.setLong(1, id);
                try (ResultSet result = statement.executeQuery()) {
                    return result.next() ? record(result) : null;
                }
            }
        });
    }

    /**
     * Удалить запись. true — удалили именно мы (защита от двойной выплаты, в том числе в сети серверов).
     * Delete a record. true — this call deleted it (protects from double payouts, also in server networks).
     */
    /** Сменить карту записи (для приватов — мир), если она всё ещё old. / Change a record's map (for privates — the world) while it is still old. */
    public boolean moveRecord(long id, String old, String now) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("UPDATE " + this.p + "records SET wgroup = ? WHERE id = ? AND wgroup = ?")) {
                statement.setString(1, cut(now, 64));
                statement.setLong(2, id);
                statement.setString(3, old);
                return statement.executeUpdate() > 0;
            }
        });
    }

    public boolean deleteRecord(long id) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("DELETE FROM " + this.p + "records WHERE id = ?")) {
                statement.setLong(1, id);
                return statement.executeUpdate() > 0;
            }
        });
    }

    /** Изменить сумму, доп. данные и срок; expectedAmount защищает от гонки. / Update amount, extra and time. */
    /** 1.5.6: переписать запись целиком (и валюту), если её никто не менял: extra ещё прежний. / Rewrite a record (currency too) if nobody changed it. */
    public boolean rewriteRecord(long id, String expectedExtra, String group, String currency, BigDecimal amount, String extra, long until) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("UPDATE " + this.p + "records SET wgroup = ?, currency = ?, amount = ?, extra = ?, until_time = ? "
                    + "WHERE id = ? AND extra = ?")) {
                statement.setString(1, group);
                statement.setString(2, currency);
                statement.setBigDecimal(3, amount);
                statement.setString(4, cut(extra, 255));
                statement.setLong(5, until);
                statement.setLong(6, id);
                statement.setString(7, expectedExtra);
                return statement.executeUpdate() > 0;
            }
        });
    }

    public boolean updateRecord(long id, BigDecimal expectedAmount, BigDecimal amount, String extra, long until) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("UPDATE " + this.p + "records SET amount = ?, extra = ?, until_time = ? "
                    + "WHERE id = ? AND amount = CAST(? AS DECIMAL(36,8))")) {
                statement.setBigDecimal(1, amount);
                statement.setString(2, extra == null ? null : cut(extra, 255));
                statement.setLong(3, until);
                statement.setLong(4, id);
                statement.setString(5, expectedAmount.toPlainString());
                return statement.executeUpdate() > 0;
            }
        });
    }

    public int deleteRecords(String kind) throws SQLException {
        return this.database.with(connection -> {
            try (PreparedStatement statement = connection.prepareStatement("DELETE FROM " + this.p + "records WHERE kind = ?")) {
                statement.setString(1, kind);
                return statement.executeUpdate();
            }
        });
    }

    /** Балансы всех счетов одной валюты. / Balances of every account of one currency. */
    public List<Rows.Balance> balancesOf(String currency) throws SQLException {
        return this.database.with(connection -> {
            List<Rows.Balance> rows = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement("SELECT uuid, currency, wgroup, balance FROM " + this.p + "balances WHERE currency = ?")) {
                statement.setString(1, currency);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        try {
                            rows.add(new Rows.Balance(UUID.fromString(result.getString(1)), result.getString(2), result.getString(3), result.getBigDecimal(4)));
                        } catch (IllegalArgumentException ignored) {
                            // плохой uuid
                        }
                    }
                }
            }
            return rows;
        });
    }
}

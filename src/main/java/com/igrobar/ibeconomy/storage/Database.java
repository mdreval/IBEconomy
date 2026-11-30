package com.igrobar.ibeconomy.storage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Соединения с SQLite (одно, по очереди) или MySQL/MariaDB (небольшой пул).
 * Драйверы уже есть в Spigot/Paper, поэтому плагин их не тащит.
 */
public final class Database implements AutoCloseable {
    public enum Type { SQLITE, MYSQL }

    @FunctionalInterface
    public interface Work<T> {
        T run(Connection connection) throws SQLException;
    }

    private final Type type;
    private final String url;
    private final String user;
    private final String password;
    private final ReentrantLock sqliteLock = new ReentrantLock();
    private final BlockingQueue<Connection> pool;
    private Connection sqlite;
    private volatile boolean closed;

    public Database(Type type, String url, String user, String password, int poolSize) {
        this.type = type;
        this.url = url;
        this.user = user;
        this.password = password;
        this.pool = new ArrayBlockingQueue<>(Math.max(1, poolSize));
    }

    public static Database sqlite(java.io.File file) {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException ignored) {
            // драйвер найдёт DriverManager
        }
        return new Database(Type.SQLITE, "jdbc:sqlite:" + file.getAbsolutePath(), null, null, 1);
    }

    public static Database mysql(String host, int port, String database, String user, String password, String params, int poolSize) {
        for (String driver : new String[]{"com.mysql.cj.jdbc.Driver", "com.mysql.jdbc.Driver", "org.mariadb.jdbc.Driver"}) {
            try {
                Class.forName(driver);
                break;
            } catch (ClassNotFoundException ignored) {
                // пробуем следующий
            }
        }
        String url = "jdbc:mysql://" + host + ":" + port + "/" + database + (params == null || params.isBlank() ? "" : "?" + params);
        return new Database(Type.MYSQL, url, user, password, poolSize);
    }

    public Type type() {
        return this.type;
    }

    public <T> T with(Work<T> work) throws SQLException {
        if (this.closed) {
            throw new SQLException("Database is closed");
        }
        if (this.type == Type.SQLITE) {
            this.sqliteLock.lock();
            try {
                if (this.sqlite == null || this.sqlite.isClosed()) {
                    this.sqlite = DriverManager.getConnection(this.url);
                    try (var statement = this.sqlite.createStatement()) {
                        statement.execute("PRAGMA journal_mode=WAL");
                        statement.execute("PRAGMA synchronous=NORMAL");
                        statement.execute("PRAGMA busy_timeout=5000");
                    }
                }
                return work.run(this.sqlite);
            } finally {
                this.sqliteLock.unlock();
            }
        }
        Connection connection = this.pool.poll();
        try {
            if (connection == null || connection.isClosed() || !connection.isValid(2)) {
                if (connection != null) {
                    try {
                        connection.close();
                    } catch (SQLException ignored) {
                        // уже закрыто
                    }
                }
                connection = DriverManager.getConnection(this.url, this.user, this.password);
            }
            return work.run(connection);
        } finally {
            if (connection != null) {
                try {
                    if (!connection.getAutoCommit()) {
                        connection.rollback();
                        connection.setAutoCommit(true);
                    }
                    if (this.closed || !this.pool.offer(connection, 1, TimeUnit.SECONDS)) {
                        connection.close();
                    }
                } catch (SQLException | InterruptedException ignored) {
                    // соединение будет пересоздано
                }
            }
        }
    }

    @Override
    public void close() {
        this.closed = true;
        this.sqliteLock.lock();
        try {
            if (this.sqlite != null) {
                this.sqlite.close();
            }
        } catch (SQLException ignored) {
            // закрываемся
        } finally {
            this.sqliteLock.unlock();
        }
        Connection connection;
        while ((connection = this.pool.poll()) != null) {
            try {
                connection.close();
            } catch (SQLException ignored) {
                // закрываемся
            }
        }
    }
}

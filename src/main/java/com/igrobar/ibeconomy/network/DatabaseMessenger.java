package com.igrobar.ibeconomy.network;

import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.storage.Storage;
import java.sql.SQLException;
import java.util.List;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Сообщения через общую базу MySQL: таблица ibeco_sync, каждый сервер читает новые строки раз в poll-millis.
 * Ничего, кроме MySQL, не нужно.
 * Messages through the shared MySQL database: the ibeco_sync table, each server reads new rows every poll-millis.
 * Nothing but MySQL is needed.
 */
public final class DatabaseMessenger implements Messenger {
    private static final long KEEP_MILLIS = 10 * 60_000L;
    private final Storage storage;
    private final String origin;
    private final long pollMillis;
    private final Logger logger;
    private volatile boolean running;
    private Thread thread;
    private long lastId;

    public DatabaseMessenger(Storage storage, String origin, long pollMillis, Logger logger) {
        this.storage = storage;
        this.origin = origin;
        this.pollMillis = Math.max(100, pollMillis);
        this.logger = logger;
    }

    @Override
    public void start(Consumer<String> handler, Runnable resync) throws SQLException {
        this.lastId = this.storage.syncMaxId();
        this.running = true;
        this.thread = new Thread(() -> this.loop(handler, resync), "IBEconomy-Sync");
        this.thread.setDaemon(true);
        this.thread.start();
    }

    private void loop(Consumer<String> handler, Runnable resync) {
        long nextPurge = 0;
        boolean failed = false;
        while (this.running) {
            try {
                List<Rows.SyncMessage> messages = this.storage.syncPoll(this.lastId, 1000);
                if (failed) {
                    failed = false;
                    resync.run();
                }
                for (Rows.SyncMessage message : messages) {
                    this.lastId = message.id();
                    if (!this.origin.equals(message.origin())) {
                        try {
                            handler.accept(message.payload());
                        } catch (RuntimeException exception) {
                            this.logger.log(Level.WARNING, "Bad network message: " + message.payload(), exception);
                        }
                    }
                }
                long now = System.currentTimeMillis();
                if (now > nextPurge) {
                    nextPurge = now + 60_000L;
                    this.storage.syncPurge(now - KEEP_MILLIS);
                }
                if (messages.size() < 1000) {
                    Thread.sleep(this.pollMillis);
                }
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                return;
            } catch (Exception exception) {
                if (!failed) {
                    this.logger.warning("Network sync (database) failed: " + exception.getMessage());
                }
                failed = true;
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    @Override
    public void publish(String message) {
        try {
            this.storage.syncPublish(this.origin, message);
        } catch (SQLException exception) {
            this.logger.warning("Could not publish a network message: " + exception.getMessage());
        }
    }

    @Override
    public void stop() {
        this.running = false;
        if (this.thread != null) {
            this.thread.interrupt();
        }
    }

    @Override
    public String name() {
        return "database";
    }
}

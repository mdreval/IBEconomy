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
    /** Пропущенные номера → до какого времени ждать. / Skipped ids → wait until. */
    private final java.util.Map<Long, Long> missing = new java.util.TreeMap<>();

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

    private List<Rows.SyncMessage> late() throws SQLException {
        long now = System.currentTimeMillis();
        this.missing.values().removeIf(until -> until < now);
        if (this.missing.isEmpty()) {
            return List.of();
        }
        List<Rows.SyncMessage> found = this.storage.syncByIds(this.missing.keySet());
        found.forEach(message -> this.missing.remove(message.id()));
        return found;
    }

    private void loop(Consumer<String> handler, Runnable resync) {
        long nextPurge = 0;
        boolean failed = false;
        while (this.running) {
            try {
                if (failed) {
                    // база перезапускалась: старый MySQL мог начать номера заново / the database restarted: old MySQL may restart ids
                    this.lastId = Math.min(this.lastId, this.storage.syncMaxId());
                    this.missing.clear();
                    failed = false;
                    resync.run();
                }
                List<Rows.SyncMessage> messages = new java.util.ArrayList<>(this.late());
                List<Rows.SyncMessage> fresh = this.storage.syncPoll(this.lastId, 1000);
                for (Rows.SyncMessage message : fresh) {
                    // номер пропущен — соседняя запись ещё не дошла до базы, проверим её чуть позже
                    // a skipped number — its neighbour hasn't reached the database yet, look again a bit later
                    for (long id = Math.max(this.lastId + 1, message.id() - 200); this.lastId > 0 && id < message.id(); id++) {
                        this.missing.put(id, System.currentTimeMillis() + 10_000L);
                    }
                    this.lastId = message.id();
                }
                messages.addAll(fresh);
                for (Rows.SyncMessage message : messages) {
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
                if (fresh.size() < 1000) {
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

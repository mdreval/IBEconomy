package com.igrobar.ibeconomy;

import com.igrobar.ibeconomy.account.AccountManager;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Топ богачей по валюте и карте. Считается в фоне раз в N секунд, читается из памяти.
 * Richest players per currency and map. Computed in background every N seconds, read from memory.
 */
public final class TopManager {
    private static final long IDLE_MILLIS = 10 * 60_000L;

    private final AccountManager accounts;
    private final Logger logger;
    private final Map<String, List<Rows.Top>> cache = new ConcurrentHashMap<>();
    private final Map<String, BigDecimal> totals = new ConcurrentHashMap<>();
    private final Map<String, Long> requested = new ConcurrentHashMap<>();
    private volatile int size = 100;
    private volatile Function<UUID, String> names = uuid -> null;
    /** 1.5.7: топ, который спросили впервые, считается сразу, а не через минуту. / A top asked for the first time is counted at once, not in a minute. */
    private volatile java.util.function.Consumer<Runnable> background;
    private final Map<String, Long> hurried = new ConcurrentHashMap<>();

    public TopManager(AccountManager accounts, Logger logger) {
        this.accounts = accounts;
        this.logger = logger;
    }

    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Где искать ник, если в базе его нет (игрок ещё не заходил с плагином).
     * Where to look up a name the database does not have (player has not joined since install).
     */
    public void setNameResolver(Function<UUID, String> names) {
        this.names = names == null ? uuid -> null : names;
    }

    public void setBackground(java.util.function.Consumer<Runnable> background) {
        this.background = background;
    }

    /** Топ уже посчитан (пустой — значит, никого нет). / The top has been counted already (empty means nobody). */
    public boolean ready(Currency currency, String group) {
        return this.cache.containsKey(key(currency, group));
    }

    /** Пересчитать в фоне, не дожидаясь таймера: поставили статую — она сразу показывает свежий топ. / Recount in the background without waiting for the timer: a placed statue shows the fresh top at once. */
    public void soon(Currency currency, String group) {
        String key = key(currency, group);
        this.requested.put(key, System.currentTimeMillis());
        this.hurried.remove(key);
        this.hurry(key);
    }

    private void hurry(String key) {
        java.util.function.Consumer<Runnable> run = this.background;
        long now = System.currentTimeMillis();
        if (run == null || now - this.hurried.getOrDefault(key, 0L) < 20_000L) {
            return;
        }
        this.hurried.put(key, now);
        run.accept(() -> {
            this.accounts.flush();
            this.compute(key);
        });
    }

    private static String key(Currency currency, String group) {
        return currency.id() + ":" + currency.storageGroup(group);
    }

    /** Топ из памяти; если его ещё нет — пустой, обновится при следующем пересчёте. */
    public List<Rows.Top> top(Currency currency, String group) {
        String key = key(currency, group);
        this.requested.put(key, System.currentTimeMillis());
        List<Rows.Top> top = this.cache.get(key);
        if (top == null) {
            this.hurry(key);
            return List.of();
        }
        return top;
    }

    public BigDecimal total(Currency currency, String group) {
        String key = key(currency, group);
        this.requested.put(key, System.currentTimeMillis());
        return this.totals.getOrDefault(key, BigDecimal.ZERO);
    }

    /** Место игрока (1..size) или 0, если он не в топе. / Player position (1..size) or 0. */
    public int position(Currency currency, String group, UUID uuid) {
        List<Rows.Top> top = this.top(currency, group);
        for (int i = 0; i < top.size(); i++) {
            if (top.get(i).uuid().equals(uuid)) {
                return i + 1;
            }
        }
        return 0;
    }

    /** Пересчитать сразу (в фоне). / Recompute now (in background). */
    public void refresh(Currency currency, String group) {
        // сначала записать свежие балансы, иначе топ покажет старые суммы
        // write fresh balances first, otherwise the top shows old amounts
        this.accounts.flush();
        String key = key(currency, group);
        this.requested.put(key, System.currentTimeMillis());
        this.compute(key);
    }

    /** Вызывается по таймеру в фоне. / Called by a background timer. */
    public void refreshAll() {
        this.accounts.flush();
        long border = System.currentTimeMillis() - IDLE_MILLIS;
        this.requested.entrySet().removeIf(entry -> entry.getValue() < border);
        for (String key : this.requested.keySet()) {
            this.compute(key);
        }
    }

    private void compute(String key) {
        int split = key.indexOf(':');
        String currency = key.substring(0, split);
        String group = key.substring(split + 1);
        try {
            int limit = this.size;
            List<Rows.Top> rows = this.accounts.storage().top(currency, group, limit + 20);
            List<Rows.Top> named = new ArrayList<>(Math.min(rows.size(), limit));
            for (Rows.Top row : rows) {
                if (named.size() >= limit) {
                    break;
                }
                String name = row.name();
                if (name == null) {
                    try {
                        name = this.names.apply(row.uuid());
                    } catch (RuntimeException ignored) {
                        name = null;
                    }
                }
                // Счета без ника — технические (NPC, другие плагины через Vault). В топ их не берём.
                // Accounts without any name are technical (NPCs, other plugins via Vault); keep them out of the top.
                if (name != null) {
                    named.add(name.equals(row.name()) ? row : new Rows.Top(row.uuid(), name, row.balance()));
                }
            }
            this.cache.put(key, List.copyOf(named));
            this.totals.put(key, this.accounts.storage().total(currency, group));
        } catch (SQLException exception) {
            this.logger.log(Level.WARNING, "Could not compute top for " + key, exception);
        }
    }

    public void clear() {
        this.cache.clear();
        this.totals.clear();
        this.hurried.clear();
    }
}

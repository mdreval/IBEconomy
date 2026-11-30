package com.igrobar.ibeconomy.account;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Балансы одного игрока в памяти. / One player's balances in memory. */
public final class Account {
    final UUID uuid;
    final Map<String, BigDecimal> balances = new ConcurrentHashMap<>();
    final Set<String> dirty = ConcurrentHashMap.newKeySet();
    volatile String name;
    volatile boolean online;
    volatile long lastAccess = System.currentTimeMillis();
    volatile long lastSeen;
    volatile String currentGroup;
    volatile boolean payToggleOff;
    /** 0 — виден, 1 — скрыт командой, 2 — скрыт правом ibeconomy.top.exempt. / 0 visible, 1 hidden by command, 2 hidden by permission. */
    volatile int hiddenTop;
    volatile boolean playerDirty;

    Account(UUID uuid) {
        this.uuid = uuid;
    }

    public UUID uuid() {
        return this.uuid;
    }

    public String name() {
        return this.name;
    }

    public boolean online() {
        return this.online;
    }

    /** Текущая группа мира (или последняя для игрока не в сети). / Current world group (or last one if offline). */
    public String currentGroup() {
        return this.currentGroup;
    }

    public boolean payToggleOff() {
        return this.payToggleOff;
    }

    public boolean hiddenFromTop() {
        return this.hiddenTop != 0;
    }

    public boolean hiddenByPermission() {
        return this.hiddenTop == 2;
    }

    public long lastSeen() {
        return this.lastSeen;
    }

    static String key(String currency, String group) {
        return currency + ":" + group;
    }
}

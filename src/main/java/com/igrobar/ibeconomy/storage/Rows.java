package com.igrobar.ibeconomy.storage;

import java.math.BigDecimal;
import java.util.UUID;

/** Простые записи для обмена с базой. / Plain records for the database. */
public final class Rows {
    private Rows() {
    }

    public record Balance(UUID uuid, String currency, String group, BigDecimal balance) {
    }

    public record Player(UUID uuid, String name, long lastSeen, String lastGroup, boolean payToggleOff, int hiddenTop) {
    }

    public record Transaction(long time, UUID uuid, String currency, String group, String type, BigDecimal amount,
                              BigDecimal balance, String actor, UUID other, String reason) {
    }

    public record Top(UUID uuid, String name, BigDecimal balance) {
    }

    public record Income(String currency, BigDecimal amount, int count) {
    }

    /** Сообщение синхронизации сети. / A network sync message. */
    public record SyncMessage(long id, String origin, String payload) {
    }
}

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

    /** Операция с номером из базы. / A transaction with its database id. */
    public record TxEntry(long id, Transaction tx) {
    }

    /**
     * Запись функций 1.1: кредит, вклад, награда за голову, билеты лотереи...
     * A 1.1 feature record: loan, term deposit, bounty, lottery tickets...
     */
    public record Record(long id, String kind, UUID uuid, String group, String currency, BigDecimal amount, String extra, long created, long until) {
    }

    /** Сумма операций одного типа (статистика). / Sum of one operation type (statistics). */
    public record Flow(String currency, String type, BigDecimal sum, long count) {
    }

    /** Сообщение синхронизации сети. / A network sync message. */
    public record SyncMessage(long id, String origin, String payload) {
    }

    /** Строка общих данных сети: версия и содержимое. / A shared network row: the version and the content. */
    public record Shared(long version, String data) {
    }
}

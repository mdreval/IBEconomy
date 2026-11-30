package com.igrobar.ibeconomy.account;

import java.math.BigDecimal;

/** Результат операции с деньгами. / Result of a money operation. */
public record EconomyResult(Status status, BigDecimal amount, BigDecimal balance, String detail) {

    public enum Status {
        SUCCESS, INVALID_AMOUNT, NOT_ENOUGH, LIMIT_REACHED, CANCELLED, FAILED, SAME_ACCOUNT
    }

    public boolean success() {
        return this.status == Status.SUCCESS;
    }

    static EconomyResult ok(BigDecimal amount, BigDecimal balance) {
        return new EconomyResult(Status.SUCCESS, amount, balance, null);
    }

    static EconomyResult fail(Status status, BigDecimal amount, BigDecimal balance) {
        return new EconomyResult(status, amount, balance, null);
    }

    /** Неудача для внешнего кода. / A failure for outside code. */
    public static EconomyResult failed(Status status, BigDecimal balance) {
        return new EconomyResult(status, BigDecimal.ZERO, balance == null ? BigDecimal.ZERO : balance, null);
    }

    static EconomyResult fail(Status status, String detail) {
        return new EconomyResult(status, BigDecimal.ZERO, BigDecimal.ZERO, detail);
    }
}

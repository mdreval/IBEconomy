package com.igrobar.ibeconomy.api;

import java.math.BigDecimal;
import java.util.UUID;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/** После изменения баланса. / Fired after a balance change. */
public final class IBBalanceChangeEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID player;
    private final String currency;
    private final String group;
    private final String type;
    private final BigDecimal oldBalance;
    private final BigDecimal newBalance;
    private final String actor;
    private final String reason;

    public IBBalanceChangeEvent(boolean async, UUID player, String currency, String group, String type,
                                BigDecimal oldBalance, BigDecimal newBalance, String actor, String reason) {
        super(async);
        this.player = player;
        this.currency = currency;
        this.group = group;
        this.type = type;
        this.oldBalance = oldBalance;
        this.newBalance = newBalance;
        this.actor = actor;
        this.reason = reason;
    }

    public UUID getPlayer() { return this.player; }
    public String getCurrency() { return this.currency; }
    public String getGroup() { return this.group; }
    public String getType() { return this.type; }
    public BigDecimal getOldBalance() { return this.oldBalance; }
    public BigDecimal getNewBalance() { return this.newBalance; }
    public String getActor() { return this.actor; }
    public String getReason() { return this.reason; }

    @Override
    public HandlerList getHandlers() { return HANDLERS; }

    public static HandlerList getHandlerList() { return HANDLERS; }
}

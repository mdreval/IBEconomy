package com.igrobar.ibeconomy.api;

import java.math.BigDecimal;
import java.util.UUID;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * Перед изменением баланса; можно отменить. Содержит валюту, группу (карту) и причину.
 * Fired before a balance change; cancellable. Carries currency, group (map) and reason.
 */
public final class IBTransactionEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID player;
    private final String currency;
    private final String group;
    private final String type;
    private final BigDecimal amount;
    private final String actor;
    private final String reason;
    private boolean cancelled;

    public IBTransactionEvent(boolean async, UUID player, String currency, String group, String type, BigDecimal amount, String actor, String reason) {
        super(async);
        this.player = player;
        this.currency = currency;
        this.group = group;
        this.type = type;
        this.amount = amount;
        this.actor = actor;
        this.reason = reason;
    }

    public UUID getPlayer() { return this.player; }
    public String getCurrency() { return this.currency; }
    public String getGroup() { return this.group; }
    public String getType() { return this.type; }
    public BigDecimal getAmount() { return this.amount; }
    public String getActor() { return this.actor; }
    public String getReason() { return this.reason; }

    @Override
    public boolean isCancelled() { return this.cancelled; }

    @Override
    public void setCancelled(boolean cancel) { this.cancelled = cancel; }

    @Override
    public HandlerList getHandlers() { return HANDLERS; }

    public static HandlerList getHandlerList() { return HANDLERS; }
}

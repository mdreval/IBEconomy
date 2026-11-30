package com.igrobar.ibeconomy.currency;

import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/** Одна валюта из файла currencies/&lt;id&gt;.yml. / One currency from currencies/&lt;id&gt;.yml. */
public final class Currency {
    public static final String GLOBAL_GROUP = "global";

    private final String id;
    private final String name;
    private final String namePlural;
    private final String symbol;
    private final String format;
    private final int decimals;
    private final BigDecimal startingBalance;
    private final Map<String, BigDecimal> startingByGroup;
    private final BigDecimal minBalance;
    private final BigDecimal maxBalance;
    private final boolean perWorldGroup;
    private final boolean primary;
    private final boolean transferable;
    private final BigDecimal payTaxPercent;
    private final BigDecimal payMinimum;
    private final int payCooldownSeconds;
    private final boolean protectedFromWipes;
    private final String permission;
    private final String command;
    private final List<String> commandAliases;
    private final String icon;
    private final boolean showInTop;

    public Currency(String id, String name, String namePlural, String symbol, String format, int decimals,
                    BigDecimal startingBalance, Map<String, BigDecimal> startingByGroup, BigDecimal minBalance,
                    BigDecimal maxBalance, boolean perWorldGroup, boolean primary, boolean transferable,
                    BigDecimal payTaxPercent, BigDecimal payMinimum, int payCooldownSeconds, boolean protectedFromWipes,
                    String permission, String command, List<String> commandAliases, String icon, boolean showInTop) {
        this.id = id;
        this.name = name;
        this.namePlural = namePlural;
        this.symbol = symbol;
        this.format = format;
        this.decimals = decimals;
        this.startingBalance = startingBalance;
        this.startingByGroup = startingByGroup;
        this.minBalance = minBalance;
        this.maxBalance = maxBalance;
        this.perWorldGroup = perWorldGroup;
        this.primary = primary;
        this.transferable = transferable;
        this.payTaxPercent = payTaxPercent;
        this.payMinimum = payMinimum;
        this.payCooldownSeconds = payCooldownSeconds;
        this.protectedFromWipes = protectedFromWipes;
        this.permission = permission;
        this.command = command;
        this.commandAliases = commandAliases == null ? List.of() : List.copyOf(commandAliases);
        this.icon = icon;
        this.showInTop = showInTop;
    }

    public String id() { return this.id; }
    public String name() { return this.name; }
    public String namePlural() { return this.namePlural; }
    public String symbol() { return this.symbol; }
    public int decimals() { return this.decimals; }
    public BigDecimal minBalance() { return this.minBalance; }
    /** null — без ограничения. / null — unlimited. */
    public BigDecimal maxBalance() { return this.maxBalance; }
    public boolean perWorldGroup() { return this.perWorldGroup; }
    public boolean primary() { return this.primary; }
    public boolean transferable() { return this.transferable; }
    public BigDecimal payTaxPercent() { return this.payTaxPercent; }
    public BigDecimal payMinimum() { return this.payMinimum; }
    public int payCooldownSeconds() { return this.payCooldownSeconds; }
    public boolean protectedFromWipes() { return this.protectedFromWipes; }
    /** null — доступна всем. / null — available to everyone. */
    public String permission() { return this.permission; }
    public String command() { return this.command; }
    public List<String> commandAliases() { return this.commandAliases; }
    public String icon() { return this.icon; }
    public boolean showInTop() { return this.showInTop; }
    public Map<String, BigDecimal> startingByGroup() { return Collections.unmodifiableMap(this.startingByGroup); }

    /** Группа хранения для группы мира. / Storage group for a world group. */
    public String storageGroup(String worldGroup) {
        return this.perWorldGroup ? worldGroup : GLOBAL_GROUP;
    }

    public BigDecimal startingBalance(String storageGroup) {
        return this.startingByGroup.getOrDefault(storageGroup, this.startingBalance);
    }

    public BigDecimal defaultStartingBalance() {
        return this.startingBalance;
    }

    public BigDecimal scale(BigDecimal value) {
        return Money.scale(value, this.decimals);
    }

    /** Отформатированная сумма: "1 250.50$". / Formatted amount. */
    public String format(BigDecimal amount) {
        String number = Money.plain(amount, this.decimals);
        return this.format.replace("{amount}", number).replace("{symbol}", this.symbol)
                .replace("{name}", amount.compareTo(BigDecimal.ONE) == 0 ? this.name : this.namePlural);
    }

    public String formatShort(BigDecimal amount) {
        return this.format.replace("{amount}", Money.shortForm(amount)).replace("{symbol}", this.symbol)
                .replace("{name}", this.namePlural);
    }
}

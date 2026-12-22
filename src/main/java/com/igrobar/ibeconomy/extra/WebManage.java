package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;

/**
 * 1.5.1: правка через веб-панель (по умолчанию выключена): деньги, цены /sell, включение функций. Страницы — в WebPanel.
 * 1.5.1: changes through the web panel (off by default): money, /sell prices, switching features. The pages are in WebPanel.
 */
public final class WebManage extends Feature {
    public WebManage(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "web-panel.manage";
    }

    /** money, prices, features. */
    public boolean allows(String part) {
        return this.enabled && this.config.getBoolean(part, true);
    }

    /** Больше этой суммы за раз с сайта не выдать (0 — без ограничения). / The most one action may give (0 — no limit). */
    public java.math.BigDecimal maxAmount() {
        return this.money("max-amount", "1000000");
    }
}

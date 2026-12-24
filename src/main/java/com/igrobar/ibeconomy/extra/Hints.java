package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.Lang;
import com.igrobar.ibeconomy.util.Text;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 1.5.4: описание для кнопок, у которых его не было («Назад», «Закрыть», «Ставка 100»…): узнаём кнопку по её названию из lang-файла
 * и берём текст ht-* на том же языке. Своё описание у кнопки есть — не трогаем.
 * 1.5.4: a description for buttons that had none (Back, Close, "Bet 100"...): the button is recognised by its name from the language file and
 * gets the ht-* text of the same language. A button with its own description is left alone.
 */
public final class Hints {

    /** Название кнопки = описание. / A button's name = its description. */
    private static final String[] PAIRS = {
            "menu-back=ht-back", "casino-back=ht-back", "cmx-back=ht-back", "ah-back=ht-step", "ah-prev=ht-step",
            "menu-close=ht-close", "ah-close=ht-close", "cmx-close=ht-close", "paymenu-close=ht-close", "case-menu-close=ht-close",
            "menu-next=ht-next", "ah-next=ht-next", "menu-previous=ht-prev", "ss-page=ht-page", "ah-page=ht-page",
            "cf-refresh=ht-refresh", "ah-search=ht-search", "casino-bet-custom=ht-custom", "trade-custom=ht-custom",
            "menu-bank-deposit=ht-bank-in", "menu-bank-withdraw=ht-bank-out", "menu-bank-upgrade=ht-bank-up", "menu-bank-max=ht-bank-max",
            "casino-play=ht-play", "casino-again=ht-again", "bj-again=ht-again", "casino-bet-button=ht-bet",
            "crash-button-cashout=ht-cashout", "mines-cashout=ht-cashout", "slots-spin=ht-spin", "jp-add=ht-jackpot",
            "cf-cancel-all=ht-cf-cancel", "cf-empty=ht-cf-empty", "bj-rules=ht-bj-rules", "bj-hit=ht-bj-hit", "bj-stand=ht-bj-stand", "bj-double=ht-bj-double",
            "rps-nobody=ht-rps", "ah-mail-all=ht-mail-all", "menu-bounty-empty=ht-bounty",
            "ms-day=ht-period", "ms-week=ht-period", "ms-month=ht-period", "ms-all=ht-period", "ms-from=ht-in", "ms-to=ht-out",
            "ms-currency=ht-currency", "ms-map=ht-map", "action-history=ht-history", "menu-admin-history=ht-history-all", "action-myshops=ht-shops-my", "shops-my=ht-shops-my",
            "menu-top-you=ht-me", "market-point=ht-point", "action-auction=ml-auction", "kits-next=ht-kit", "kits-prev=ht-kit", "ss-next=ht-next", "ss-prev=ht-prev",
            "cl-top-level=ht-clan-top", "cl-top-money=ht-clan-top", "cl-top-kills=ht-clan-top", "cl-top-wins=ht-clan-top", "cl-btn-invite=ht-clan-invite",
            "cl-menu-disband=ht-clan-disband", "cl-set-tag=ht-clan-shop", "cl-war-quiet=ht-war-quiet", "ah-hist-empty=ht-hist-empty", "market-buy=ht-buy", "market-sell=ht-sell", "market-sell-all=ht-sell",
            "menu-confirm-no=ht-no", "cl-no=ht-no", "menu-confirm-yes=ht-yes", "cl-yes=ht-yes", "trade-cancel=ht-trade-cancel", "order-empty=ht-order"};

    private record Shape(Pattern name, String text) {
    }

    private static volatile Map<String, String> exact;
    private static volatile List<Shape> shapes = List.of();
    private static final Map<String, String> SEEN = new ConcurrentHashMap<>();

    private Hints() {
    }

    /** После /ibe reload тексты могли поменяться. / The texts may have changed after /ibe reload. */
    public static void reset() {
        exact = null;
        SEEN.clear();
    }

    /** Описание по названию кнопки; пусто — такой не знаем. / The description by a button's name; empty — unknown. */
    static List<String> of(IBEconomy plugin, String name) {
        if (exact == null) {
            build(plugin.lang());
        }
        String clean = clean(name);
        if (clean.isEmpty()) {
            return List.of();
        }
        String text = SEEN.get(clean);
        if (text == null) {
            text = exact.get(clean);
            for (Shape shape : text == null ? shapes : List.<Shape>of()) {
                if (shape.name.matcher(clean).matches()) {
                    text = shape.text;
                    break;
                }
            }
            if (SEEN.size() > 2000) {
                SEEN.clear();
            }
            SEEN.put(clean, text == null ? "" : text);
        }
        if (text == null || text.isEmpty()) {
            return List.of();
        }
        List<String> lore = new ArrayList<>();
        for (String line : text.split("\\n")) {
            lore.add(Text.color("&7" + line));
        }
        return lore;
    }

    private static synchronized void build(Lang lang) {
        Map<String, String> names = new HashMap<>();
        List<Shape> list = new ArrayList<>();
        for (String language : Lang.LANGUAGES) {
            for (String pair : PAIRS) {
                String key = pair.substring(0, pair.indexOf('='));
                String hint = pair.substring(pair.indexOf('=') + 1);
                String name = clean(lang.raw(language, key));
                String text = lang.raw(language, hint);
                if (name.isEmpty() || name.equals(key) || text == null || text.isBlank() || text.equals(hint)) {
                    continue;
                }
                if (!name.contains("%")) {
                    names.putIfAbsent(name, text);
                    continue;
                }
                StringBuilder regex = new StringBuilder();
                Matcher holes = Pattern.compile("%[a-z_]+%").matcher(name);
                int from = 0;
                while (holes.find()) {
                    regex.append(Pattern.quote(name.substring(from, holes.start()))).append(".+");
                    from = holes.end();
                }
                regex.append(Pattern.quote(name.substring(from)));
                if (key.startsWith("kits-") || name.replaceAll("%[a-z_]+%", "").replaceAll("[^\\p{L}]", "").length() > 1) {
                    list.add(new Shape(Pattern.compile(regex.toString(), Pattern.DOTALL), text));
                }
            }
        }
        SEEN.clear();
        shapes = list;
        exact = names;
    }

    private static String clean(String name) {
        String plain = name == null ? "" : Text.strip(Text.color(name)).trim();
        return plain.startsWith("▶ ") ? plain.substring(2).trim() : plain;
    }
}

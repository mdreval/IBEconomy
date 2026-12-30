package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import java.util.List;
import java.util.Locale;
import org.bukkit.entity.Player;

/**
 * 1.5.7: есть ли смысл ставить здесь жителя или кнопку: в хабе нет денег, аукциона, кейсов и склада, и редактор показывает такие серыми.
 * 1.5.7: whether a villager or a button is of any use here: the hub has no money, auction, cases or storage, and the editor shows those grey.
 */
final class Works {
    private Works() {
    }

    enum Fit {
        /** Работает. / Works. */
        YES,
        /** Заработает, если выбрать карту. / Works once a map is chosen. */
        MAP,
        /** Работает, только если стоит на самой карте. / Works only when it stands on the map itself. */
        THERE
    }

    static Fit preset(IBEconomy plugin, Player player, String id, String map) {
        Traders traders = plugin.extras().traders();
        String[] kind = traders.presetKind(id);
        if (kind[0].equals("action")) {
            return action(plugin, player, kind[1], map);
        }
        String here = plugin.service().groupOfWorld(player.getWorld().getName());
        // вещи и деньги у торговца той карты, где он стоит / a trader deals in the goods and money of the map it stands on
        return kind[0].equals("merchant") ? traders.presetCoins(id) && traders.coinBlock(player.getWorld()) != null ? Fit.THERE : Fit.YES
                : money(plugin, here) ? Fit.YES : Fit.THERE;
    }

    static Fit action(IBEconomy plugin, Player player, String action, String map) {
        if (Actions.base(action).equals("trader")) {
            String id = action.substring(action.indexOf(':') + 1).trim().toLowerCase(Locale.ROOT);
            return plugin.extras().traders().presetIds().contains(id) ? preset(plugin, player, id, "") == Fit.YES ? Fit.YES : Fit.THERE : Fit.YES;
        }
        String here = plugin.service().groupOfWorld(player.getWorld().getName());
        boolean any = Actions.withMap(action, "x") != null;
        String group = here;
        if (any && !map.isEmpty()) {
            String resolved = plugin.service().groups().resolve(map);
            group = resolved == null ? map : resolved;
        } else if (any && action.contains(":")) {
            // auction:anarchy — карта уже указана / the map is already there
            String own = plugin.service().groups().resolve(action.substring(action.lastIndexOf(':') + 1).trim());
            group = own == null ? here : own;
        }
        return works(plugin, player, action, group) ? Fit.YES : any ? Fit.MAP : Fit.THERE;
    }

    private static boolean money(IBEconomy plugin, String group) {
        Currency currency = plugin.service().currencyManager().primary();
        return currency == null || !plugin.noIncome(currency, currency.storageGroup(group));
    }

    private static boolean works(IBEconomy plugin, Player player, String action, String group) {
        Extras x = plugin.extras();
        String base = Actions.base(action);
        String first = action.contains(":") ? action.substring(action.indexOf(':') + 1).split(":")[0].trim() : "";
        return switch (base) {
            case "bank", "deposits", "loan", "coins", "sell", "lottery", "insurance", "goals" -> money(plugin, group);
            case "auction" -> x.auction().mapAllowed(group, false);
            case "dmarket" -> x.auction().mapAllowed(group, true);
            case "quests" -> listed(plugin, x.quests().questMaps(), group);
            case "pass" -> listed(plugin, x.pass().passMaps(), group);
            case "case" -> x.cases().mapAllowed(group);
            case "casino" -> x.casino().mapAllowed(group);
            case "achievements" -> x.achievements().mapAllowed(group);
            case "collections" -> x.collections().mapAllowed(group);
            case "contracts" -> x.contracts().mapAllowed(group);
            case "market" -> x.market().mapAllowed(group);
            case "orders" -> x.orders().mapAllowed(group);
            case "store" -> x.serverShop().shopOn(player, first, group);
            case "liveauction" -> x.liveAuction().mapAllowed(group);
            case "shop" -> x.shop().namedSection(first) != null || x.shop().shopFor(group) != null || !money(plugin, group); // в хабе спросит карту / the hub asks for a map
            case "storage" -> x.storages().opensOn(player, group);
            case "smith" -> x.smith().opensOn(player, group);
            case "arena", "arenaleave" -> !x.arenas().on(group, false).isEmpty();
            case "duel" -> x.duels().works(group);
            case "contest" -> x.contests().works(group);
            case "boss" -> x.boss().works(group);
            case "courier" -> x.courier().works(group);
            case "battleitems" -> x.battleItems().works(group) || x.trap().works(group);
            case "mapevents" -> x.liveEvents().all().stream().anyMatch(event -> event.works(group));
            case "moveitems" -> x.itemTransfer().listed(group);
            case "drinks" -> x.drinks().opensOn(player, group);
            case "bounty" -> x.bounties().opensOn(player, group);
            case "buyer" -> x.buyer().opensOn(player, group) && money(plugin, group);
            case "helper" -> x.helpers().opensOn(player, group) && money(plugin, group);
            default -> true;
        };
    }

    /** Карты не настроены — функция работает везде. / No maps set up — it works everywhere. */
    private static boolean listed(IBEconomy plugin, List<String> maps, String group) {
        return plugin.service().groups().asMap().isEmpty() || MapPick.contains(maps, group);
    }
}

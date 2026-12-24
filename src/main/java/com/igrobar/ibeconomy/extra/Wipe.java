package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.command.CommandSender;

/**
 * Вайп денег карты — один и тот же для /ibe reset и для расписания (1.5.1): копия, сезон в зал славы, возврат замороженных денег,
 * обнуление. Миры и вещи не трогаются. Вызывать в фоне.
 * A map's money wipe — the same for /ibe reset and the schedule (1.5.1): a backup, the season for the hall of fame, frozen money
 * returned, balances reset. Worlds and items are not touched. Call in the background.
 */
public final class Wipe {
    private Wipe() {
    }

    /** Возвращает топ каждой карты до обнуления; null — не получилось. / Returns every map's top before the reset; null — failed. */
    public static Map<String, List<Rows.Top>> run(IBEconomy plugin, CommandSender sender, String actor, Currency currency, Collection<String> groups, BigDecimal amount) {
        int total = 0;
        Map<String, List<Rows.Top>> tops = new LinkedHashMap<>();
        Extras extras = plugin.extras();
        Seasons seasons = extras.seasons();
        plugin.service().accounts().flush();
        if (seasons.enabled()) {
            String backup = seasons.backupBeforeWipe();
            if (backup != null) {
                plugin.lang().send(sender, "reset-backup", "%file%", backup);
            }
        }
        boolean release = seasons.config.getBoolean("clear-frozen", true);
        for (String group : groups) {
            if (release) {
                release(plugin, currency, group); // до топа: деньги из заявок и ставок — тоже деньги игрока / before the top
            }
            plugin.service().accounts().flush();
            plugin.top().refresh(currency, group);
            tops.put(group, List.copyOf(plugin.top().top(currency, group)));
            int season = seasons.archive(currency, group);
            if (season > 0) {
                plugin.lang().send(sender, "reset-season", "%map%", plugin.groupDisplayName(group, sender), "%season%", String.valueOf(season));
            }
        }
        // 1.5.2: лучшие по убийствам и онлайну с прошлого вайпа — запомнить до обнуления / the best by kills and playtime — before the reset
        boolean season = currency == plugin.service().currencyManager().primary();
        Map<String, Map<String, List<Rows.Top>>> best = season ? extras.activityRewards().beforeWipe(groups) : Map.of();
        Map<String, Map<String, BigDecimal>> banks = new LinkedHashMap<>(); // 1.5.2: казны кланов / clan banks
        for (String group : groups) {
            banks.put(group, extras.clanSystem().beforeWipe(currency, group));
        }
        try {
            for (String group : groups) {
                total += plugin.service().accounts().resetGroup(currency, group, amount, actor);
                if (release) {
                    plugin.service().accounts().storage().setMeta(noteKey(currency, group), String.valueOf(System.currentTimeMillis()));
                }
                extras.clanSystem().afterWipe(currency, group, banks.get(group));
                if (currency == plugin.service().currencyManager().primary()) {
                    extras.storages().wiped(group);
                }
                plugin.top().refresh(currency, group);
                // Вклады в банке этой валюты тоже обнуляются. / Bank savings of this currency are wiped too.
                if (plugin.settings().bankEnabled && plugin.bank() != null && plugin.bank().walletCurrency().id().equals(currency.id())) {
                    plugin.service().accounts().resetGroup(com.igrobar.ibeconomy.feature.Bank.savings(currency), group, BigDecimal.ZERO, actor);
                }
                if (currency == plugin.service().currencyManager().primary() && currency.perWorldGroup()) {
                    extras.achievements().wiped(group);
                    extras.collections().wiped(group);
                }
            }
        } catch (SQLException exception) {
            plugin.lang().send(sender, "error", "%error%", exception.getMessage());
            return null;
        }
        if (season) {
            extras.activityRewards().afterWipe(groups, best); // призы — после обнуления, чтобы не сгорели / prizes after the reset, so they stay
        }
        plugin.lang().send(sender, "reset-done", "%currency%", currency.namePlural(), "%amount%", currency.format(amount), "%count%", String.valueOf(total));
        plugin.audit(actor + " reset " + currency.id() + " " + groups + " to " + amount.toPlainString() + " (" + total + " players)");
        return tops;
    }

    /** Деньги в заявках, ставках, срочных вкладах и наградах за голову возвращаются владельцам. / Money frozen elsewhere goes back. */
    private static void release(IBEconomy plugin, Currency currency, String group) {
        Extras extras = plugin.extras();
        extras.orders().closeAll(currency, group);
        extras.auction().releaseBids(currency, group);
        LiveAuction live = extras.liveAuction();
        for (String map : live.realMaps()) {
            if (live.on(map) && currency.storageGroup(map).equalsIgnoreCase(group)) {
                live.cancel("wipe");
            }
        }
        var storage = plugin.service().accounts().storage();
        try {
            for (Rows.Record record : storage.records(TermDeposits.KIND, null)) {
                if (currency.id().equals(record.currency()) && group.equalsIgnoreCase(record.group())) {
                    extras.terms().close(record, false);
                }
            }
            for (Rows.Record record : storage.records(Bounties.KIND, null)) {
                if (currency.id().equals(record.currency()) && group.equalsIgnoreCase(record.group()) && storage.deleteRecord(record.id())) {
                    try {
                        plugin.service().accounts().deposit(UUID.fromString(record.extra().split(";")[0]), currency, group, record.amount(),
                                com.igrobar.ibeconomy.account.TxType.DEPOSIT, "wipe", null, "bounty #" + record.id());
                    } catch (RuntimeException ignored) {
                        // автор неизвестен — награда просто исчезает / the author is unknown — the bounty just disappears
                    }
                }
            }
        } catch (SQLException exception) {
            plugin.getLogger().warning("Wipe: " + exception.getMessage());
        }
    }

    private static String noteKey(Currency currency, String group) {
        return "wiped:" + currency.id() + ":" + group;
    }

    /** Чек выписан до вайпа своей карты. / A banknote written before its map's wipe. */
    public static boolean noteWiped(IBEconomy plugin, UUID id, Currency currency, String group) throws SQLException {
        String at = group == null ? null : plugin.service().accounts().storage().getMeta(noteKey(currency, group));
        if (at == null) {
            return false;
        }
        long created = plugin.service().accounts().storage().noteCreated(id);
        return created > 0 && created < Long.parseLong(at);
    }
}

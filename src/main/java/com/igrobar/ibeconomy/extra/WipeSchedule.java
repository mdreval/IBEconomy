package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.sql.SQLException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * 1.5.1: вайп денег по расписанию (по умолчанию выключен): предупреждения заранее, тот же вайп, что /ibe reset, и награды лучшим
 * после обнуления. / 1.5.1: a scheduled money wipe (off by default): early warnings, the same wipe as /ibe reset, prizes afterwards.
 */
public final class WipeSchedule extends Feature {
    /** Сервер был выключен в назначенный час: вайп ещё можно сделать в течение 6 часов. / Missed: still done within 6 hours. */
    private static final long LATE = 6 * 3_600_000L;
    private boolean warnedBad;
    private boolean forget;

    public WipeSchedule(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "wipe-schedule";
    }

    @Override
    protected void reloaded() {
        this.warnedBad = false;
        this.forget |= !this.enabled; // включили заново — старый срок не действует / switched on again — the old date is void
    }

    /**
     * "monthly 1 18:00", "weekly friday 18:00", "once 2027-01-15 18:00" → ближайшее время после after; null — не понято или прошло.
     * → the next time after "after"; null — not understood or already past.
     */
    static LocalDateTime next(String when, LocalDateTime after) {
        try {
            String[] parts = when.trim().toLowerCase(Locale.ROOT).split("\\s+");
            LocalTime time = LocalTime.parse(parts[2].length() == 4 ? "0" + parts[2] : parts[2]);
            switch (parts[0]) {
                case "monthly" -> {
                    int day = Integer.parseInt(parts[1]);
                    LocalDate month = after.toLocalDate().withDayOfMonth(1);
                    for (int i = 0; i < 3; i++) {
                        LocalDateTime at = month.withDayOfMonth(Math.max(1, Math.min(day, month.lengthOfMonth()))).atTime(time);
                        if (at.isAfter(after)) {
                            return at;
                        }
                        month = month.plusMonths(1);
                    }
                }
                case "weekly" -> {
                    LocalDateTime at = after.toLocalDate().with(TemporalAdjusters.nextOrSame(DayOfWeek.valueOf(parts[1].toUpperCase(Locale.ROOT)))).atTime(time);
                    return at.isAfter(after) ? at : at.plusWeeks(1);
                }
                case "once" -> {
                    LocalDateTime at = LocalDate.parse(parts[1]).atTime(time);
                    return at.isAfter(after) ? at : null;
                }
                default -> {
                }
            }
        } catch (RuntimeException exception) {
            return null;
        }
        return null;
    }

    private static long millis(LocalDateTime at) {
        return at.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /** Время ближайшего вайпа (0 — нет). / The time of the next wipe (0 — none). */
    long planned() {
        LocalDateTime at = this.enabled ? next(this.config.getString("when", ""), LocalDateTime.now()) : null;
        return at == null ? 0 : millis(at);
    }

    private List<String> groups(Currency currency) {
        if (!currency.perWorldGroup()) {
            return List.of(Currency.GLOBAL_GROUP);
        }
        List<String> out = new ArrayList<>();
        for (String map : this.list("maps")) {
            String group = this.plugin.service().groups().resolve(map);
            if (group != null && !out.contains(group)) {
                out.add(group);
            }
        }
        return out;
    }

    @Override
    public void minute() {
        if (!this.primary()) {
            return;
        }
        String when = this.config.getString("when", "").trim();
        Currency currency = this.currency();
        List<String> groups = this.groups(currency);
        long now = System.currentTimeMillis();
        LocalDateTime upcoming = next(when, LocalDateTime.now());
        try {
            // в базе: правило|время — срок не теряется при перезапуске / in the database: rule|time — survives a restart
            if (this.forget) {
                this.forget = false;
                this.storage().setMeta("wipe.next", null);
            }
            String saved = this.storage().getMeta("wipe.next");
            String[] parts = saved == null ? new String[0] : saved.split("\\|", 2);
            boolean same = parts.length == 2 && parts[0].equals(when);
            long due = same ? number(parts[1], 0) : 0;
            if (due == 0) {
                if (upcoming == null || groups.isEmpty()) {
                    if (!this.warnedBad && (!same || groups.isEmpty())) {
                        this.warnedBad = true;
                        this.plugin.getLogger().warning("wipe-schedule: check \"when\" (" + when + ") and \"maps\" — no wipe is planned");
                    }
                    return;
                }
                due = millis(upcoming);
                this.storage().setMeta("wipe.next", when + "|" + due);
            }
            if (now >= due) {
                // сначала записать следующий срок: сбой не повторит вайп / the next date first: a failure never repeats the wipe
                this.storage().setMeta("wipe.next", when + "|" + (upcoming == null ? "0" : String.valueOf(millis(upcoming))));
                if (upcoming == null) {
                    this.warnedBad = true;
                }
                if (now - due > LATE) {
                    this.plugin.getLogger().warning("wipe-schedule: the server was off at the time of the wipe — skipped, the next one is planned");
                } else {
                    this.wipe(currency, groups);
                }
                return;
            }
            long left = (due - now + 59_999) / 60_000L;
            for (int mark : this.config.getIntegerList("warn-minutes")) {
                if (left == mark) {
                    this.warn(currency, groups, mark);
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("wipe-schedule: " + exception.getMessage());
        }
    }

    private String maps(List<String> groups, Player viewer) {
        return String.join(", ", groups.stream().map(group -> this.plugin.groupDisplayName(group, viewer)).toList());
    }

    private void warn(Currency currency, List<String> groups, int minutes) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.send(player, "ws-warn", "%time%", duration(minutes * 60_000L), "%maps%", this.maps(groups, player), "%currency%", currency.namePlural());
        }
        if (this.network() != null) {
            this.network().announce(null, "ws-warn", "%time%", duration(minutes * 60_000L), "%maps%", this.maps(groups, null), "%currency%", currency.namePlural());
        }
    }

    private void wipe(Currency currency, List<String> groups) {
        Map<String, List<Rows.Top>> tops = Wipe.run(this.plugin, Bukkit.getConsoleSender(), "schedule", currency, groups, currency.scale(this.money("amount", "0")));
        if (tops == null) {
            return;
        }
        ConfigurationSection rewards = this.config.getConfigurationSection("rewards");
        for (Map.Entry<String, List<Rows.Top>> top : tops.entrySet()) {
            int place = 0;
            for (Rows.Top row : top.getValue()) {
                place++;
                Prize prize = Prize.read(rewards == null ? null : rewards.getConfigurationSection(String.valueOf(place)));
                if (prize.empty()) {
                    continue;
                }
                OfflinePlayer winner = Bukkit.getOfflinePlayer(row.uuid());
                String name = row.name() == null ? String.valueOf(this.plugin.service().nameOf(row.uuid())) : row.name();
                prize.give(this.plugin, row.uuid(), name, top.getKey(), TxType.WIPE_PRIZE, "season prize, place " + place);
                this.tell(row.uuid(), "ws-prize", "%place%", String.valueOf(place), "%map%", this.plugin.groupDisplayName(top.getKey()),
                        "%reward%", prize.describe(this.plugin, winner.getPlayer()));
            }
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.send(player, "ws-done", "%maps%", this.maps(groups, player), "%currency%", currency.namePlural());
        }
        if (this.network() != null) {
            this.network().announce(null, "ws-done", "%maps%", this.maps(groups, null), "%currency%", currency.namePlural());
        }
    }

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.equals("wipe_time") && !params.equals("wipe_date")) {
            return null;
        }
        long at = this.planned();
        return at == 0 ? "-" : params.equals("wipe_time") ? duration(at - System.currentTimeMillis())
                : new java.text.SimpleDateFormat("dd.MM.yyyy HH:mm").format(new java.util.Date(at));
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * 1.5.2: награды за топ убийств и топ онлайна: за день (в полночь), за неделю (в ночь на понедельник) и в конце вайпа карты —
 * по расписанию или по /ibe reset. У каждого срока свои призы и своя валюта.
 * 1.5.2: rewards for top kills and top playtime: for the day (at midnight), the week (Sunday to Monday night) and at the end of a
 * map's wipe — scheduled or by /ibe reset. Every period has its own prizes and currency.
 */
public final class ActivityRewards extends Feature {
    static final List<String> PERIODS = List.of("day", "week", "wipe");

    public ActivityRewards(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "top-rewards.activity";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    private ConfigurationSection period(String id) {
        ConfigurationSection section = this.config.getConfigurationSection(id);
        return section != null && section.getBoolean("enabled", true) ? section : null;
    }

    List<BigDecimal> prizes(String period, String kind) {
        List<BigDecimal> out = new ArrayList<>();
        ConfigurationSection section = this.period(period);
        if (section != null) {
            for (Object value : section.getList(kind, List.of())) {
                BigDecimal prize = Money.parse(String.valueOf(value));
                out.add(prize == null || prize.signum() < 0 ? BigDecimal.ZERO : prize);
            }
        }
        return out;
    }

    private Currency currency(ConfigurationSection section) {
        return this.currency(section.getString("currency", ""));
    }

    /** Валюта призов есть на сервере (опечатка не превратит рубины в доллары). / The prize currency exists (a typo never turns rubies into dollars). */
    private boolean known(ConfigurationSection section) {
        String id = section.getString("currency", "");
        return id == null || id.isBlank() || this.plugin.service().currencyManager().get(id) != null;
    }

    private List<String> maps() {
        List<String> skip = this.list("skip-maps");
        return this.plugin.extras().activityTops().maps().stream().filter(map -> !this.onMap(skip, map)).toList();
    }

    private boolean ready() {
        return this.enabled && this.plugin.extras().activityTops().enabled();
    }

    static String metaKey(String period, String group) {
        String key = "act-paid:" + period + ":" + group;
        return key.length() > 64 ? key.substring(0, 64) : key;
    }

    // ------------------------------------------------------------------ day and week

    @Override
    public void minute() {
        if (!this.primary() || !this.ready()) {
            return;
        }
        for (String period : List.of("day", "week")) {
            long start = period.equals("day") ? Holograms.dayStart() : Holograms.weekStart();
            for (String group : this.maps()) {
                try {
                    String key = metaKey(period, group);
                    long from = number(this.storage().getMeta(key), 0L);
                    if (from <= 0) {
                        this.storage().setMeta(key, String.valueOf(start)); // первый запуск: идёт первый период / the first run: the first period is on
                    } else if (from < start) {
                        this.storage().setMeta(key, String.valueOf(start)); // сначала срок: сбой не выдаст призы дважды / the date first: never paid twice
                        if (this.period(period) != null) {
                            this.pay(period, group, from, start, null);
                        }
                    }
                } catch (SQLException exception) {
                    this.plugin.getLogger().warning("top-rewards.activity: " + exception.getMessage());
                }
            }
        }
    }

    private void pay(String period, String group, long from, long to, CommandSender by) throws SQLException {
        for (String kind : ActivityTops.KINDS) {
            int places = this.prizes(period, kind).size();
            if (places > 0) {
                this.award(period, kind, group, this.best(kind, group, from, to, places), by);
            }
        }
    }

    private List<Rows.Top> best(String kind, String group, long from, long to, int places) throws SQLException {
        long least = kind.equals("kills") ? this.config.getLong("min-kills", 1) : this.config.getLong("min-minutes", 30);
        return this.plugin.extras().activityTops().top(kind, group, from, to, places).stream().filter(row -> row.balance().longValue() >= least).toList();
    }

    // ------------------------------------------------------------------ wipe

    /** Лучшие с прошлого вайпа: карта → вид → топ. / The best since the last wipe: map → kind → top. */
    Map<String, Map<String, List<Rows.Top>>> beforeWipe(Collection<String> groups) {
        Map<String, Map<String, List<Rows.Top>>> out = new LinkedHashMap<>();
        if (!this.ready() || this.period("wipe") == null) {
            return out;
        }
        List<String> maps = this.maps();
        for (String group : groups) {
            if (maps.stream().noneMatch(group::equalsIgnoreCase)) {
                continue;
            }
            Map<String, List<Rows.Top>> best = new LinkedHashMap<>();
            for (String kind : ActivityTops.KINDS) {
                try {
                    best.put(kind, this.best(kind, group, 1, 2, this.prizes("wipe", kind).size()));
                } catch (SQLException exception) {
                    this.plugin.getLogger().warning("top-rewards.activity: " + exception.getMessage());
                }
            }
            out.put(group, best);
        }
        return out;
    }

    void afterWipe(Collection<String> groups, Map<String, Map<String, List<Rows.Top>>> best) {
        for (String group : groups) {
            try {
                this.plugin.extras().activityTops().wiped(group); // сначала счёт с нуля, потом призы / first the count starts over, then the prizes
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("top-rewards.activity: " + exception.getMessage());
                continue;
            }
            best.getOrDefault(group, Map.of()).forEach((kind, rows) -> this.award("wipe", kind, group, rows, null));
        }
    }

    // ------------------------------------------------------------------ prizes

    private void award(String period, String kind, String group, List<Rows.Top> rows, CommandSender by) {
        ConfigurationSection section = this.period(period);
        List<BigDecimal> prizes = this.prizes(period, kind);
        if (section == null || prizes.isEmpty()) {
            return;
        }
        String map = this.plugin.groupDisplayName(group);
        if (rows.isEmpty()) {
            if (by != null) {
                this.send(by, "toprewards-nobody", "%period%", this.text(by, "act-period-" + period), "%map%", map);
            }
            return;
        }
        if (!this.known(section)) {
            this.plugin.getLogger().warning("top-rewards.activity." + period + ".currency: no currency '" + section.getString("currency") + "' — no prizes were paid");
            return;
        }
        Currency currency = this.currency(section);
        String storage = currency.storageGroup(group);
        boolean fromTreasury = section.getBoolean("from-treasury", false);
        List<?> commands = section.getList("commands." + kind, List.of());
        String server = this.plugin.lang().serverLanguage();
        List<String> lines = new ArrayList<>();
        for (int place = 0; place < rows.size() && place < prizes.size(); place++) {
            Rows.Top winner = rows.get(place);
            BigDecimal prize = currency.scale(prizes.get(place));
            if (fromTreasury && prize.signum() > 0) {
                prize = prize.min(this.treasury().balance(currency, storage)).max(BigDecimal.ZERO);
            }
            String reason = "top " + kind + " " + period + " #" + (place + 1);
            if (prize.signum() > 0) {
                EconomyResult result = fromTreasury ? this.treasury().pay(winner.uuid(), currency, storage, prize, "top-rewards", reason, TxType.TOP_PRIZE)
                        : this.accounts().deposit(winner.uuid(), currency, storage, prize, TxType.TOP_PRIZE, "top-rewards", null, reason);
                if (!result.success()) {
                    prize = BigDecimal.ZERO;
                }
            }
            if (place < commands.size()) {
                Object own = commands.get(place);
                for (Object command : own instanceof List<?> list ? list : List.of(own)) {
                    String line = String.valueOf(command).replace("%player%", String.valueOf(winner.name())).replace("%place%", String.valueOf(place + 1));
                    if (!line.isBlank()) {
                        this.plugin.tasks().global(() -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), line));
                    }
                }
            }
            if (prize.signum() > 0) {
                this.plugin.extras().winScreen().money(winner.uuid(), "top", currency, prize);
            }
            lines.add(this.plugin.lang().server("act-line", "%place%", String.valueOf(place + 1), "%player%", String.valueOf(winner.name()),
                    "%amount%", currency.format(prize), "%result%", this.plugin.extras().activityTops().amount(kind, winner.balance().longValue(), server)));
            this.tell(winner.uuid(), "act-won", "%place%", String.valueOf(place + 1), "%top%", this.plugin.lang().server("act-top-" + kind),
                    "%period%", this.plugin.lang().server("act-period-" + period), "%amount%", currency.format(prize), "%map%", map);
        }
        String title = this.plugin.lang().server("act-title", "%top%", this.plugin.lang().server("act-top-" + kind),
                "%period%", this.plugin.lang().server("act-period-" + period), "%map%", map);
        if (this.config.getBoolean("broadcast", true)) {
            List<String> text = new ArrayList<>(lines);
            text.add(0, title);
            if (this.network() != null) {
                this.network().action("say", text.toArray());
            }
            this.plugin.tasks().global(() -> {
                for (Player online : Bukkit.getOnlinePlayers()) {
                    text.forEach(line -> online.sendMessage(Text.color(line)));
                }
            });
        }
        if (this.config.getBoolean("discord", true)) {
            this.plugin.notify(IBEconomy.Notice.TOP_REWARDS, "🏆 " + Text.strip(Text.color(title)) + "\n" + Text.strip(Text.color(String.join("\n", lines))));
        }
        this.plugin.audit("top " + kind + " " + period + " " + group + ": " + rows.size() + " winners, " + currency.id());
        if (by != null) {
            this.send(by, "toprewards-paid", "%period%", this.text(by, "act-period-" + period), "%map%", map);
        }
    }

    private String text(CommandSender viewer, String key) {
        String text = this.plugin.lang().get(viewer, key); // внутри фразы — с маленькой буквы / lower case inside a sentence
        return text.isEmpty() ? text : Character.toLowerCase(text.charAt(0)) + text.substring(1);
    }

    // ------------------------------------------------------------------ /toprewards

    List<String> ids() {
        return this.enabled ? List.of("activity-day", "activity-week") : List.of();
    }

    /** /toprewards payout activity-day — выдать сейчас; true — это наш срок. / Pay now; true — it was one of ours. */
    boolean payNow(CommandSender sender, String id) {
        if (!this.ids().contains(id)) {
            return false;
        }
        String period = id.substring("activity-".length());
        long now = System.currentTimeMillis();
        for (String group : this.maps()) {
            try {
                String key = metaKey(period, group);
                long from = number(this.storage().getMeta(key), 0L);
                // следующий срок считается с начала следующего часа / the next period counts from the start of the next hour
                this.storage().setMeta(key, String.valueOf(ActivityTops.hour(now) + 3_600_000L));
                this.pay(period, group, from <= 0 ? period.equals("day") ? Holograms.dayStart() : Holograms.weekStart() : from, Long.MAX_VALUE, sender);
            } catch (SQLException exception) {
                this.send(sender, "error", "%error%", exception.getMessage());
            }
        }
        return true;
    }

    // ------------------------------------------------------------------ the board

    /**
     * Табло призов: по сроку — заголовок и две строки; places — сколько мест показать (1 — только первое).
     * The prize board: a title and two lines per period; places — how many places to show (1 — the first only).
     */
    List<String> board(String language, int places) {
        List<String> out = new ArrayList<>();
        if (!this.ready()) {
            out.add(this.plugin.lang().raw(language, "act-off"));
            return out;
        }
        for (String period : PERIODS) {
            ConfigurationSection section = this.period(period);
            if (section == null || !this.known(section)) {
                continue;
            }
            Currency currency = this.currency(section);
            List<String> lines = new ArrayList<>();
            for (String kind : ActivityTops.KINDS) {
                List<String> amounts = new ArrayList<>();
                for (BigDecimal prize : this.prizes(period, kind)) {
                    if (amounts.size() < Math.max(1, places) && prize.signum() > 0) {
                        amounts.add(currency.format(currency.scale(prize)).replaceFirst("[.,]0+(?=\\D*$)", "")); // 10 000$, а не 10 000.00$ / not 10 000.00$
                    }
                }
                if (!amounts.isEmpty()) {
                    lines.add(this.plugin.lang().raw(language, "act-board-line", "%top%", this.plugin.lang().raw(language, "act-top-" + kind),
                            "%prize%", String.join(" &8/ &a", amounts)));
                }
            }
            if (!lines.isEmpty()) {
                if (!out.isEmpty()) {
                    out.add("&r ");
                }
                out.add(this.plugin.lang().raw(language, "act-board-period", "%period%", this.plugin.lang().raw(language, "act-period-" + period)));
                out.addAll(lines);
            }
        }
        return out;
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Награды за топ: раз в days дней лучшим игрокам периода (1, 2, 3 место...) выплачиваются призы — из казны или новыми деньгами.
 * Считается заработок за период (by: earned) или баланс в конце (by: balance). На каждой карте свой топ и свой приз.
 * Top rewards: every days days the best players of the period (1st, 2nd, 3rd...) get prizes — from the treasury or as new money.
 * Ranked by money earned in the period (by: earned) or by balance at the end (by: balance). Every map has its own top and prizes.
 */
public final class TopRewards extends Feature {
    static final List<String> DEFAULT_EARN = List.of("DEPOSIT", "REWARD", "SELL", "SIGN_SELL", "TRADER_SELL", "DAILY", "EARN", "LOTTERY_WIN", "COINFLIP_WIN",
            "BOUNTY_WIN", "INTEREST", "DEATH_GAIN", "REFERRAL");

    /** Период наград. / A reward period. */
    record Period(String id, int days, List<BigDecimal> prizes, List<List<String>> commands) {
    }

    public TopRewards(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "top-rewards";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    List<Period> periods() {
        List<Period> periods = new ArrayList<>();
        ConfigurationSection section = this.config.getConfigurationSection("periods");
        if (section == null) {
            return periods;
        }
        for (String id : section.getKeys(false)) {
            ConfigurationSection period = section.getConfigurationSection(id);
            if (period == null || !period.getBoolean("enabled", true)) {
                continue;
            }
            List<BigDecimal> prizes = new ArrayList<>();
            for (Object value : period.getList("rewards", List.of())) {
                BigDecimal prize = Money.parse(String.valueOf(value));
                prizes.add(prize == null ? BigDecimal.ZERO : prize);
            }
            List<List<String>> commands = new ArrayList<>();
            for (Object value : period.getList("commands", List.of())) {
                List<String> place = new ArrayList<>();
                if (value instanceof List<?> list) {
                    list.forEach(item -> place.add(String.valueOf(item)));
                } else if (value != null && !String.valueOf(value).isBlank()) {
                    place.add(String.valueOf(value));
                }
                commands.add(place);
            }
            int days = Math.max(1, period.getInt("days", 7));
            if (!prizes.isEmpty()) {
                periods.add(new Period(id.toLowerCase(Locale.ROOT), days, prizes, commands));
            }
        }
        return periods;
    }

    /** Карты, на которых разыгрываются награды. / Maps that get rewards. */
    List<String> groups(Currency currency) {
        Set<String> groups = new LinkedHashSet<>();
        if (!currency.perWorldGroup()) {
            groups.add(currency.storageGroup(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP));
            return new ArrayList<>(groups);
        }
        List<String> maps = this.list("maps");
        if (maps.isEmpty()) {
            maps = new ArrayList<>(this.plugin.service().groups().asMap().keySet());
        }
        for (String map : maps) {
            String group = this.plugin.service().groups().resolve(map);
            if (group != null && !this.onMap(this.list("skip-maps"), group)) {
                groups.add(currency.storageGroup(group));
            }
        }
        return new ArrayList<>(groups);
    }

    static String metaKey(Period period, Currency currency, String group) {
        return "top-rewards:" + period.id() + ":" + currency.id() + ":" + group;
    }

    long periodStart(Period period, Currency currency, String group) {
        try {
            return number(this.storage().getMeta(metaKey(period, currency, group)), 0L);
        } catch (SQLException exception) {
            return 0L;
        }
    }

    /** Когда следующая выдача. / When the next payout happens. */
    static long nextPayout(long start, int days) {
        return start + days * 86_400_000L;
    }

    /** Раз в минуту: закончился период — выдать призы и начать новый. / Once a minute: pay out finished periods. */
    @Override
    public void minute() {
        if (!this.primary()) {
            return;
        }
        Currency currency = this.currency();
        long now = System.currentTimeMillis();
        for (Period period : this.periods()) {
            for (String group : this.groups(currency)) {
                long start = this.periodStart(period, currency, group);
                try {
                    if (start <= 0) {
                        // Первый запуск: период начинается сейчас. / First run: the period starts now.
                        this.storage().setMeta(metaKey(period, currency, group), String.valueOf(now));
                    } else if (now >= nextPayout(start, period.days())) {
                        this.storage().setMeta(metaKey(period, currency, group), String.valueOf(now));
                        this.payout(period, currency, group, start, null);
                    }
                } catch (SQLException exception) {
                    this.plugin.getLogger().warning("top-rewards: " + exception.getMessage());
                }
            }
        }
    }

    List<Rows.Top> ranking(Currency currency, String group, long since, int size) throws SQLException {
        // Админы с ibeconomy.top.exempt в топ не попадают. / Admins with ibeconomy.top.exempt are not ranked.
        for (Player online : Bukkit.getOnlinePlayers()) {
            this.plugin.syncTopExempt(online);
        }
        if ("balance".equalsIgnoreCase(this.config.getString("by", "earned"))) {
            this.plugin.top().refresh(currency, group);
            List<Rows.Top> top = this.plugin.top().top(currency, group);
            return top.size() > size ? new ArrayList<>(top.subList(0, size)) : top;
        }
        return this.earned(currency, group, since, size);
    }

    /** Кто больше заработал с этого времени. / Who has earned the most since then. */
    List<Rows.Top> earned(Currency currency, String group, long since, int size) throws SQLException {
        this.accounts().flush();
        List<String> types = this.config.isList("earn-types") ? this.config.getStringList("earn-types") : DEFAULT_EARN;
        return this.storage().earnedTop(currency.id(), group, since, types, size);
    }

    /** Выдать призы периода. by != null — запуск вручную. / Pay a period's prizes; by != null — run by hand. */
    void payout(Period period, Currency currency, String group, long since, CommandSender by) throws SQLException {
        List<Rows.Top> top = this.ranking(currency, group, since, period.prizes().size());
        String map = currency.perWorldGroup() ? this.plugin.groupDisplayName(group) : "";
        if (top.isEmpty()) {
            if (by != null) {
                this.send(by, "toprewards-nobody", "%period%", period.id(), "%map%", map);
            }
            return;
        }
        boolean fromTreasury = this.config.getBoolean("from-treasury", true);
        Treasury treasury = this.plugin.extras().treasury();
        List<String> lines = new ArrayList<>();
        for (int place = 0; place < top.size(); place++) {
            Rows.Top winner = top.get(place);
            BigDecimal prize = currency.scale(period.prizes().get(place));
            if (fromTreasury && prize.signum() > 0) {
                // Не хватает денег в казне — приз урезается до того, что есть. / Not enough in the treasury — the prize shrinks.
                prize = prize.min(treasury.balance(currency, group)).max(BigDecimal.ZERO);
            }
            String reason = "top " + period.id() + " #" + (place + 1);
            if (prize.signum() > 0) {
                EconomyResult result = fromTreasury
                        ? treasury.pay(winner.uuid(), currency, group, prize, "top-rewards", reason, TxType.TOP_PRIZE)
                        : this.accounts().deposit(winner.uuid(), currency, group, prize, TxType.TOP_PRIZE, "top-rewards", null, reason);
                if (!result.success()) {
                    prize = BigDecimal.ZERO;
                }
            }
            if (place < period.commands().size()) {
                for (String command : period.commands().get(place)) {
                    String line = command.replace("%player%", String.valueOf(winner.name())).replace("%place%", String.valueOf(place + 1));
                    this.plugin.tasks().global(() -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), line));
                }
            }
            if (prize.signum() > 0) {
                this.plugin.extras().winScreen().money(winner.uuid(), "top", currency, prize);
            }
            lines.add(this.plugin.lang().server("toprewards-line", "%place%", String.valueOf(place + 1), "%player%", String.valueOf(winner.name()),
                    "%amount%", currency.format(prize), "%earned%", currency.format(winner.balance())));
            this.tell(winner.uuid(), "toprewards-you", "%place%", String.valueOf(place + 1), "%period%", this.periodName(period, null),
                    "%amount%", currency.format(prize), "%map%", map);
        }
        String title = this.plugin.lang().server("toprewards-title", "%period%", this.periodName(period, null), "%map%", map);
        if (this.config.getBoolean("broadcast", true)) {
            if (this.network() != null) {
                List<String> text = new ArrayList<>(lines);
                text.add(0, title);
                this.network().action("say", text.toArray());
            }
            this.plugin.tasks().global(() -> {
                for (Player online : Bukkit.getOnlinePlayers()) {
                    online.sendMessage(Text.color(this.plugin.lang().get(online, "toprewards-title", "%period%", this.periodName(period, online), "%map%", map)));
                    for (String line : lines) {
                        online.sendMessage(Text.color(line));
                    }
                }
            });
        }
        if (this.config.getBoolean("discord", true)) {
            this.plugin.notify(IBEconomy.Notice.TOP_REWARDS, "🏆 " + Text.strip(Text.color(title)) + "\n" + Text.strip(Text.color(String.join("\n", lines))));
        }
        this.plugin.audit("top rewards " + period.id() + " " + currency.id() + " " + group + ": " + top.size() + " winners");
        if (by != null) {
            this.send(by, "toprewards-paid", "%period%", period.id(), "%map%", map);
        }
    }

    String periodName(Period period, CommandSender viewer) {
        String key = "toprewards-period-" + period.id();
        String name = viewer == null ? this.plugin.lang().server(key) : this.plugin.lang().get(viewer, key);
        return name == null || name.equals(key) || name.isBlank() ? period.id() : name;
    }

    @Override
    public List<BaseCommand> commands() {
        TopRewards feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("toprewards"), this.commandAliases(List.of("topprizes")), "ibeconomy.toprewards") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length == 0 && Windows.show(this.plugin, sender, "toprewards", "")) {
                    return; // 1.5.7
                }
                String action = args.length == 0 ? "info" : args[0].toLowerCase(Locale.ROOT);
                if (action.equals("payout") || action.equals("now")) {
                    if (!sender.hasPermission("ibeconomy.toprewards.admin")) {
                        this.send(sender, "no-permission");
                        return;
                    }
                    String id = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "week";
                    this.async(() -> feature.payNow(sender, id));
                    return;
                }
                this.async(() -> feature.info(sender));
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return filter(sender.hasPermission("ibeconomy.toprewards.admin") ? List.of("info", "payout") : List.of("info"), args[0]);
                }
                if (args.length == 2) {
                    List<String> ids = new ArrayList<>();
                    feature.periods().forEach(period -> ids.add(period.id()));
                    ids.addAll(this.plugin.extras().activityRewards().ids());
                    return filter(ids, args[1]);
                }
                return List.of();
            }
        });
    }

    void info(CommandSender sender) {
        Currency currency = this.currency();
        List<Period> periods = this.periods();
        boolean activity = this.plugin.extras().activityRewards().enabled();
        if (periods.isEmpty() && !activity) {
            this.send(sender, "toprewards-none");
            return;
        }
        this.send(sender, "toprewards-info-title");
        long now = System.currentTimeMillis();
        String group = sender instanceof Player player ? currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId())) : null;
        for (Period period : periods) {
            List<String> prizes = new ArrayList<>();
            for (BigDecimal prize : period.prizes()) {
                prizes.add(currency.format(prize));
            }
            String target = group != null && this.groups(currency).contains(group) ? group : this.groups(currency).isEmpty() ? null : this.groups(currency).get(0);
            long start = target == null ? 0 : this.periodStart(period, currency, target);
            String left = start <= 0 ? "-" : duration(Math.max(0, nextPayout(start, period.days()) - now));
            this.raw(sender, "toprewards-info-line", "%period%", this.periodName(period, sender), "%days%", String.valueOf(period.days()),
                    "%prizes%", String.join(" / ", prizes), "%left%", left);
        }
        if (activity) {
            for (String line : this.plugin.extras().activityRewards().board(this.plugin.lang().languageOf(sender), 3)) {
                sender.sendMessage(Text.color(line));
            }
        }
    }

    void payNow(CommandSender sender, String id) {
        if (this.plugin.extras().activityRewards().payNow(sender, id)) {
            return; // 1.5.2: activity-day, activity-week, activity-wipe — убийства и онлайн / kills and playtime
        }
        Currency currency = this.currency();
        for (Period period : this.periods()) {
            if (!period.id().equals(id)) {
                continue;
            }
            long now = System.currentTimeMillis();
            for (String group : this.groups(currency)) {
                try {
                    long start = this.periodStart(period, currency, group);
                    this.storage().setMeta(metaKey(period, currency, group), String.valueOf(now));
                    this.payout(period, currency, group, start <= 0 ? now - period.days() * 86_400_000L : start, sender);
                } catch (SQLException exception) {
                    this.send(sender, "error", "%error%", exception.getMessage());
                }
            }
            return;
        }
        this.send(sender, "toprewards-unknown", "%period%", id);
    }

    /** %ibeco_toprewards_<период>_left% — сколько осталось до выдачи (на карте игрока). / Time to the next payout. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("toprewards_") || !params.endsWith("_left")) {
            return null;
        }
        String id = params.substring("toprewards_".length(), params.length() - "_left".length());
        Currency currency = this.currency();
        for (Period period : this.periods()) {
            if (period.id().equals(id)) {
                String group = player == null ? null : currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
                List<String> groups = this.groups(currency);
                if (group == null || !groups.contains(group)) {
                    group = groups.isEmpty() ? null : groups.get(0);
                }
                long start = group == null ? 0 : this.periodStart(period, currency, group);
                return start <= 0 ? "-" : duration(Math.max(0, nextPayout(start, period.days()) - System.currentTimeMillis()));
            }
        }
        return "";
    }
}

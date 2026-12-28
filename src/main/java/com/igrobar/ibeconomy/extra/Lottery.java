package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Лотерея: билеты копят банк, раз в N часов случайный победитель (шанс по числу билетов) забирает всё.
 * Lottery: tickets fill the pot, every N hours a random winner (chance by tickets) takes it all.
 * Билеты — записи "ticket" (amount = число билетов), банк — meta "lottery.pot:<карта>". / Tickets are records, the pot is meta.
 */
public final class Lottery extends Feature {
    public static final String KIND = "ticket";
    private final SecureRandom random = new SecureRandom();

    public Lottery(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "lottery";
    }

    BigDecimal pot(String group) {
        try {
            String value = this.storage().getMeta("lottery.pot:" + group);
            return value == null ? BigDecimal.ZERO : new BigDecimal(value);
        } catch (SQLException | NumberFormatException exception) {
            return BigDecimal.ZERO;
        }
    }

    long next() {
        try {
            long next = number(this.storage().getMeta("lottery.next"), 0);
            // розыгрыш ещё не назначен (первый запуск) — показываем полный срок / not scheduled yet — show the full period
            return next == 0 ? System.currentTimeMillis() + this.interval() : next;
        } catch (SQLException exception) {
            return System.currentTimeMillis() + this.interval();
        }
    }

    long interval() {
        return Math.max(1, this.config.getLong("draw-every-hours", 24)) * 3_600_000L;
    }

    Rows.Record ticket(UUID uuid, String group) {
        try {
            for (Rows.Record record : this.storage().records(KIND, uuid)) {
                if (record.group().equals(group)) {
                    return record;
                }
            }
        } catch (SQLException ignored) {
            // нет / none
        }
        return null;
    }

    @Override
    public void minute() {
        if (!this.primary()) {
            return;
        }
        long now = System.currentTimeMillis();
        try {
            long next = number(this.storage().getMeta("lottery.next"), 0);
            if (next == 0) {
                this.storage().setMeta("lottery.next", String.valueOf(now + this.interval()));
                return;
            }
            if (now >= next) {
                this.storage().setMeta("lottery.next", String.valueOf(now + this.interval()));
                this.draw();
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Lottery: " + exception.getMessage());
        }
    }

    /** Розыгрыш на всех картах (в фоне). / Draw on every map (background). */
    /** @return карты, перенесённые из-за нехватки участников / maps carried over for too few players */
    public synchronized List<String> draw() throws SQLException {
        List<String> carried = new ArrayList<>();
        Map<String, List<Rows.Record>> byGroup = new HashMap<>();
        for (Rows.Record record : this.storage().records(KIND, null)) {
            byGroup.computeIfAbsent(record.group(), key -> new ArrayList<>()).add(record);
        }
        int minPlayers = Math.max(1, this.config.getInt("min-players", 2));
        for (Map.Entry<String, List<Rows.Record>> entry : byGroup.entrySet()) {
            List<Rows.Record> tickets = entry.getValue();
            String group = entry.getKey();
            if (tickets.size() < minPlayers) {
                // мало участников — билеты и банк переходят на следующий розыгрыш / too few players — carried over
                carried.add(this.plugin.groupDisplayName(group));
                for (Rows.Record record : tickets) {
                    Player owner = Bukkit.getPlayer(record.uuid());
                    if (owner == null) {
                        continue;
                    }
                    Currency own = this.currency(record.currency());
                    this.send(owner, "lottery-carried", "%min%", String.valueOf(minPlayers),
                            "%pot%", own.format(this.pot(group)), "%map%", this.mapName(own, group, owner));
                }
                continue;
            }
            long total = 0;
            for (Rows.Record record : tickets) {
                total += record.amount().longValue();
            }
            long pick = total <= 0 ? 0 : (long) (this.random.nextDouble() * total);
            Rows.Record winner = tickets.get(0);
            for (Rows.Record record : tickets) {
                pick -= record.amount().longValue();
                if (pick < 0) {
                    winner = record;
                    break;
                }
            }
            Currency currency = this.currency(winner.currency());
            for (Rows.Record record : tickets) {
                this.storage().deleteRecord(record.id());
            }
            // банк забирается одним действием: билет, купленный в эту секунду на другом сервере, не пропадёт
            // the pot is taken in one step: a ticket bought this second on another server isn't lost
            String taken = this.storage().takeMeta("lottery.pot:" + group);
            BigDecimal pot = taken == null ? BigDecimal.ZERO : new BigDecimal(taken);
            if (pot.signum() <= 0) {
                continue;
            }
            this.accounts().deposit(winner.uuid(), currency, group, pot, TxType.LOTTERY_WIN, "lottery", null, "lottery");
            this.plugin.extras().winScreen().money(winner.uuid(), "lottery", currency, pot);
            String known = this.plugin.service().nameOf(winner.uuid());
            String name = known == null ? "?" : known;
            String amount = currency.format(pot);
            if (this.config.getBoolean("broadcast", true)) {
                this.sayMap(null, "lottery-won", "%player%", name, "%amount%", amount, "%map%",
                        com.igrobar.ibeconomy.network.NetworkSync.map(currency.storageGroup(group)), "%tickets%", String.valueOf(total));
            }
            this.plugin.notify(IBEconomy.Notice.LOTTERY, "\uD83C\uDF9F " + name + " — " + com.igrobar.ibeconomy.util.Text.strip(amount));
        }
        return carried;
    }

    @Override
    public List<BaseCommand> commands() {
        Lottery lottery = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("lottery"), this.commandAliases(List.of("lotto")), "ibeconomy.lottery") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length == 0 && Windows.show(this.plugin, sender, "lottery", "")) {
                    return; // 1.5.7
                }
                String action = args.length == 0 ? "info" : args[0].toLowerCase(Locale.ROOT);
                if (action.equals("draw")) {
                    if (!sender.hasPermission("ibeconomy.lottery.admin")) {
                        this.send(sender, "no-permission");
                        return;
                    }
                    this.async(() -> {
                        try {
                            lottery.storage().setMeta("lottery.next", String.valueOf(System.currentTimeMillis() + lottery.interval()));
                            List<String> carried = lottery.draw();
                            this.send(sender, carried.isEmpty() ? "lottery-drawn" : "lottery-drawn-carried",
                                    "%min%", String.valueOf(Math.max(1, lottery.config.getInt("min-players", 2))),
                                    "%maps%", String.join(", ", carried));
                        } catch (SQLException exception) {
                            this.send(sender, "error", "%error%", exception.getMessage());
                        }
                    });
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                Currency currency = lottery.currency();
                // 1.5.3: /lottery info anarchy, /lottery buy 5 anarchy — лотерея этой карты, даже из хаба / that map's lottery, even from the hub
                String asked = action.equals("buy") ? args.length > 2 ? args[2] : null : args.length > 1 ? args[1] : null;
                String map = asked == null ? this.plugin.service().groupOf(player.getUniqueId()) : MapPick.resolve(this.plugin, asked);
                if (map == null) {
                    this.send(sender, "unknown-map", "%input%", asked, "%maps%", String.join(", ", this.plugin.service().groups().names().stream().map(MapPick::shortName).toList()));
                    return;
                }
                String group = currency.storageGroup(map);
                if (action.equals("buy")) {
                    long count = args.length > 1 ? number(args[1], -1) : 1;
                    if (count <= 0) {
                        this.send(sender, "invalid-amount", "%input%", args.length > 1 ? args[1] : "?");
                        return;
                    }
                    if (lottery.blocked(player)) {
                        return;
                    }
                    this.async(() -> lottery.buy(player, currency, group, count));
                    return;
                }
                this.async(() -> {
                    Rows.Record ticket = lottery.ticket(player.getUniqueId(), group);
                    this.send(sender, "lottery-info", "%map%", lottery.mapName(currency, group, sender), "%pot%", currency.format(lottery.pot(group)),
                            "%tickets%", ticket == null ? "0" : ticket.amount().toBigInteger().toString(),
                            "%price%", currency.format(lottery.money("ticket-price", "100")),
                            "%time%", duration(lottery.next() - System.currentTimeMillis()), "%label%", label);
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return sender.hasPermission("ibeconomy.lottery.admin") ? List.of("info", "buy", "draw") : List.of("info", "buy");
                }
                List<String> maps = this.plugin.service().groups().names().stream().map(MapPick::shortName).toList();
                boolean buy = args[0].equalsIgnoreCase("buy");
                return args.length == 2 ? buy ? List.of("1", "5", "10") : maps : args.length == 3 && buy ? maps : List.of();
            }
        });
    }

    synchronized void buy(Player player, Currency currency, String group, long count) {
        UUID uuid = player.getUniqueId();
        long max = Math.max(1, this.config.getLong("max-tickets", 10));
        Rows.Record ticket = this.ticket(uuid, group);
        long have = ticket == null ? 0 : ticket.amount().longValue();
        if (have + count > max) {
            this.send(player, "lottery-max", "%max%", String.valueOf(max), "%have%", String.valueOf(have));
            return;
        }
        BigDecimal price = this.money("ticket-price", "100");
        BigDecimal cost = currency.scale(price.multiply(BigDecimal.valueOf(count)));
        if (!this.accounts().withdraw(uuid, currency, group, cost, TxType.LOTTERY_BUY, player.getName(), null, "lottery x" + count).success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(uuid, currency, group)));
            return;
        }
        BigDecimal fee = currency.scale(percent(cost, this.money("treasury-percent", "10")));
        try {
            if (ticket == null) {
                this.storage().addRecord(KIND, uuid, group, currency.id(), BigDecimal.valueOf(count), null, 0);
            } else {
                if (!this.storage().updateRecord(ticket.id(), ticket.amount(), BigDecimal.valueOf(have + count), null, 0)) {
                    // розыгрыш на другом сервере только что забрал старые билеты / a draw on another server has just taken the old tickets
                    this.storage().addRecord(KIND, uuid, group, currency.id(), BigDecimal.valueOf(count), null, 0);
                }
            }
            this.storage().addMeta("lottery.pot:" + group, cost.subtract(fee));
        } catch (SQLException exception) {
            this.accounts().deposit(uuid, currency, group, cost, TxType.DEPOSIT, "refund", null, "lottery failed");
            this.send(player, "error", "%error%", exception.getMessage());
            return;
        }
        this.treasury().collect("lottery", currency, group, fee, null);
        this.send(player, "lottery-bought", "%count%", String.valueOf(count), "%cost%", currency.format(cost), "%pot%", currency.format(this.pot(group)));
    }

    /** %ibeco_lottery_pot%, %ibeco_lottery_tickets%, %ibeco_lottery_next%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("lottery_")) {
            return null;
        }
        Currency currency = this.currency();
        String group = currency.storageGroup(player == null ? com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP : this.group(player.getUniqueId()));
        String base = unstyled(params);
        return switch (base) {
            case "lottery_pot" -> style(currency, this.pot(group), params);
            case "lottery_tickets" -> {
                Rows.Record ticket = player == null ? null : this.ticket(player.getUniqueId(), group);
                yield ticket == null ? "0" : ticket.amount().toBigInteger().toString();
            }
            case "lottery_next" -> duration(this.next() - System.currentTimeMillis());
            default -> null;
        };
    }
}

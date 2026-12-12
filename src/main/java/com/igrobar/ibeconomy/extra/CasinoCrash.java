package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Краш: множитель растёт ×1.00, ×1.50, ×3.00… и в случайный момент обваливается. Успел забрать — получил ставку × множитель.
 * Точка обвала: (1 − преимущество) / (1 − u), не больше max-multiplier.
 * Crash: the multiplier rises and crashes at a random moment. Cash out in time — get the bet × the multiplier.
 */
final class CasinoCrash extends CasinoGame {
    private final SecureRandom random = new SecureRandom();
    final Map<String, Round> rounds = new ConcurrentHashMap<>();
    private final Deque<Double> history = new LinkedList<>();
    private Tasks.Handle timer;

    static final class Bet {
        final Stake stake;
        final double auto;
        volatile boolean cashed;

        Bet(Stake stake, double auto) {
            this.stake = stake;
            this.auto = auto;
        }
    }

    static final class Round {
        final String group;
        final Currency currency;
        final Map<UUID, Bet> bets = new ConcurrentHashMap<>();
        final long bettingEnds;
        final double crashAt;
        volatile long startedAt;
        volatile double multiplier = 1.0;
        volatile boolean crashed;

        Round(String group, Currency currency, long bettingEnds, double crashAt) {
            this.group = group;
            this.currency = currency;
            this.bettingEnds = bettingEnds;
            this.crashAt = crashAt;
        }

        boolean running() {
            return this.startedAt > 0 && !this.crashed;
        }
    }

    CasinoCrash(Casino casino) {
        super(casino, "crash");
    }

    @Override
    boolean house() {
        return true;
    }

    @Override
    Material icon() {
        return Material.FIREWORK_ROCKET;
    }

    @Override
    void reloaded() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        if (this.casino.enabled() && this.cfg.getBoolean("enabled", true)) {
            this.timer = this.plugin.tasks().globalTimer(this::tick, 2L, 2L);
        }
    }

    /** Точка обвала с преимуществом сервера. / The crash point with the house edge. */
    static double crashPoint(double u, double edgePercent, double max) {
        double point = (1 - edgePercent / 100.0) / (1 - Math.min(u, 0.999999));
        point = Math.floor(point * 100) / 100.0;
        return Math.max(1.0, Math.min(max, point));
    }

    /** Множитель через t секунд. / The multiplier after t seconds. */
    double multiplierAt(double seconds) {
        double speed = Math.max(0.01, this.cfg.getDouble("speed", 0.08));
        return Math.floor(Math.exp(speed * seconds) * 100) / 100.0;
    }

    void place(Player player, BigDecimal amount, double auto) {
        String group = this.group(player.getUniqueId());
        Round current = this.rounds.get(group);
        if (current != null && System.currentTimeMillis() >= current.bettingEnds) {
            this.casino.say(player, "crash-too-late");
            return;
        }
        if (current != null && current.bets.containsKey(player.getUniqueId())) {
            this.casino.say(player, "crash-already");
            return;
        }
        this.bet(player, amount, stake -> {
            Round round = this.rounds.computeIfAbsent(stake.group(), key -> new Round(key, stake.currency(),
                    System.currentTimeMillis() + Math.max(3, this.cfg.getLong("betting-seconds", 10)) * 1000L,
                    crashPoint(this.random.nextDouble(), this.edge(), Math.max(1.1, this.cfg.getDouble("max-multiplier", 50)))));
            if (System.currentTimeMillis() >= round.bettingEnds || round.bets.putIfAbsent(stake.uuid(), new Bet(stake, auto)) != null) {
                this.refund(stake, false);
                return;
            }
            long left = Math.max(0, (round.bettingEnds - System.currentTimeMillis()) / 1000);
            this.casino.say(player, "crash-placed", "%amount%", stake.currency().format(stake.amount()), "%seconds%", String.valueOf(left),
                    "%auto%", auto > 1 ? "×" + mult(auto) : "-");
        });
    }

    void cashout(Player player) {
        Round round = this.rounds.get(this.group(player.getUniqueId()));
        Bet bet = round == null ? null : round.bets.get(player.getUniqueId());
        if (bet == null || bet.cashed) {
            this.casino.say(player, "crash-no-bet");
            return;
        }
        if (!round.running()) {
            this.casino.say(player, round.crashed ? "crash-too-late" : "crash-not-started");
            return;
        }
        this.settle(round, bet, round.multiplier);
    }

    private void settle(Round round, Bet bet, double multiplier) {
        synchronized (bet) {
            if (bet.cashed) {
                return;
            }
            bet.cashed = true;
        }
        BigDecimal payout = bet.stake.amount().multiply(BigDecimal.valueOf(multiplier)).setScale(8, RoundingMode.DOWN);
        this.win(bet.stake, payout, true);
        this.casino.broadcastTo(bet.stake.uuid(), "crash-cashed", "%amount%", bet.stake.currency().format(bet.stake.currency().scale(payout)),
                "%mult%", mult(multiplier));
    }

    private void tick() {
        long now = System.currentTimeMillis();
        for (Round round : List.copyOf(this.rounds.values())) {
            if (round.crashed) {
                continue;
            }
            if (round.startedAt == 0) {
                if (now >= round.bettingEnds) {
                    round.startedAt = now;
                    this.actionBar(round, "crash-started", "%mult%", "1.00");
                }
                continue;
            }
            double m = this.multiplierAt((now - round.startedAt) / 1000.0);
            if (m >= round.crashAt) {
                round.multiplier = round.crashAt;
                for (Bet bet : round.bets.values()) {
                    if (!bet.cashed && bet.auto > 1 && bet.auto <= round.crashAt) {
                        this.settle(round, bet, bet.auto);
                    }
                }
                this.crash(round);
                continue;
            }
            round.multiplier = m;
            for (Bet bet : round.bets.values()) {
                if (!bet.cashed && bet.auto > 1 && m >= bet.auto) {
                    this.settle(round, bet, bet.auto);
                }
            }
            this.actionBar(round, "crash-actionbar", "%mult%", mult(m));
        }
        this.refreshWatchers((player, menu) -> menu.set(4, this.stateItem(player), null));
    }

    private void crash(Round round) {
        round.crashed = true;
        this.rounds.remove(round.group, round);
        synchronized (this.history) {
            this.history.addFirst(round.crashAt);
            while (this.history.size() > 10) {
                this.history.removeLast();
            }
        }
        for (Bet bet : round.bets.values()) {
            synchronized (bet) {
                if (bet.cashed) {
                    continue;
                }
                bet.cashed = true;
            }
            this.lose(bet.stake, true);
            this.casino.broadcastTo(bet.stake.uuid(), "crash-lost", "%mult%", mult(round.crashAt),
                    "%amount%", bet.stake.currency().format(bet.stake.amount()));
        }
    }

    private void actionBar(Round round, String key, Object... placeholders) {
        for (Bet bet : round.bets.values()) {
            if (bet.cashed) {
                continue;
            }
            Player player = Bukkit.getPlayer(bet.stake.uuid());
            if (player != null) {
                this.plugin.tasks().player(player, () -> player.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                        TextComponent.fromLegacyText(this.casino.text(player, key, placeholders))));
            }
        }
    }

    @Override
    void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        // незабранные ставки идущего раунда возвращаются / open bets of a running round are refunded
        for (Round round : List.copyOf(this.rounds.values())) {
            this.rounds.remove(round.group, round);
            for (Bet bet : round.bets.values()) {
                if (!bet.cashed) {
                    bet.cashed = true;
                    this.casino.accountsOf().deposit(bet.stake.uuid(), bet.stake.currency(), bet.stake.group(), bet.stake.amount(),
                            com.igrobar.ibeconomy.account.TxType.CASINO_REFUND, "casino", null, "crash refund");
                    this.casino.dataSet(bet.stake.uuid(), "casino_open:" + this.id, null);
                }
            }
        }
    }

    // ------------------------------------------------------------------ menu

    @Override
    void open(Player player) {
        Currency currency = this.currency();
        Menu menu = new Menu(3, this.casino.text(player, "crash-title"));
        Casino.ItemStackFill.fill(menu, 3);
        menu.set(4, this.stateItem(player), null);
        int slot = 10;
        for (BigDecimal amount : this.quickBets()) {
            if (slot > 13) {
                break;
            }
            menu.set(slot++, Menu.item(Material.GOLD_INGOT, this.casino.text(player, "casino-bet-button", "%amount%", currency.format(amount)), List.of()),
                    click -> this.plugin.tasks().player(click.player(), () -> this.place(click.player(), amount, 0)));
        }
        menu.set(14, Menu.item(Material.NAME_TAG, this.casino.text(player, "casino-bet-custom"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    click.player().closeInventory();
                    this.askAmount(click.player(), amount -> {
                        this.place(click.player(), amount, 0);
                        this.open(click.player());
                    });
                }));
        menu.set(16, Menu.item(Material.LIME_CONCRETE, this.casino.text(player, "crash-button-cashout"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.cashout(click.player())));
        menu.set(18, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        menu.open(player);
        this.watch(player, menu);
    }

    /** Ракета: состояние раунда, ставка игрока, последние результаты. / The round state, own bet, history. */
    private org.bukkit.inventory.ItemStack stateItem(Player player) {
        Round round = this.rounds.get(this.group(player.getUniqueId()));
        List<String> lore = new ArrayList<>();
        Bet bet = round == null ? null : round.bets.get(player.getUniqueId());
        if (bet != null) {
            lore.add(this.casino.text(player, "casino-bet-current", "%amount%", bet.stake.currency().format(bet.stake.amount())));
            if (round.running() && !bet.cashed) {
                BigDecimal now = bet.stake.amount().multiply(BigDecimal.valueOf(round.multiplier)).setScale(8, RoundingMode.DOWN);
                lore.add(this.casino.text(player, "crash-button-cashout") + " " + Casino.colorize("&f" + bet.stake.currency().format(bet.stake.currency().scale(now))));
            }
        }
        lore.add(this.casino.text(player, "crash-history", "%history%", this.historyText()));
        return Menu.item(Material.FIREWORK_ROCKET, this.state(player, round), lore);
    }

    private String state(CommandSender viewer, Round round) {
        if (round == null) {
            return this.casino.text(viewer, "crash-state-idle");
        }
        if (round.crashed) {
            return this.casino.text(viewer, "crash-state-crashed", "%mult%", mult(round.crashAt));
        }
        if (round.startedAt == 0) {
            return this.casino.text(viewer, "crash-state-betting", "%seconds%", String.valueOf(Math.max(0, (round.bettingEnds - System.currentTimeMillis()) / 1000)));
        }
        return this.casino.text(viewer, "crash-state-running", "%mult%", mult(round.multiplier));
    }

    String historyText() {
        StringBuilder out = new StringBuilder();
        synchronized (this.history) {
            for (double value : this.history) {
                if (out.length() > 0) {
                    out.append(" ");
                }
                out.append(value >= 2 ? "&a" : "&c").append("×").append(mult(value));
            }
        }
        return out.length() == 0 ? "-" : Casino.colorize(out.toString());
    }

    @Override
    List<BaseCommand> commands() {
        CasinoCrash game = this;
        return List.of(new BaseCommand(this.plugin, this.commandName(), this.commandAliases(List.of()), null) {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (!game.enabled() || !game.allowed(player)) {
                    this.send(sender, game.enabled() ? "no-permission" : "casino-game-off", "%game%", game.name(sender));
                    return;
                }
                if (args.length == 0) {
                    game.open(player);
                    return;
                }
                if (args[0].equalsIgnoreCase("cashout") || args[0].equalsIgnoreCase("out")) {
                    game.cashout(player);
                    return;
                }
                BigDecimal amount = Money.parse(args[0]);
                if (amount == null) {
                    this.send(sender, "crash-help", "%label%", label);
                    return;
                }
                double auto = 0;
                if (args.length > 1) {
                    try {
                        auto = Double.parseDouble(args[1].replace("x", "").replace("×", "").replace(',', '.'));
                    } catch (NumberFormatException exception) {
                        this.send(sender, "crash-help", "%label%", label);
                        return;
                    }
                }
                game.place(player, amount, auto);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return List.of("cashout", "100", "1000");
                }
                return args.length == 2 ? List.of("1.5", "2", "5") : List.of();
            }
        });
    }

    // ------------------------------------------------------------------ placeholders

    @Override
    String placeholder(OfflinePlayer player, String params) {
        String base = Feature.unstyled(params);
        if (!base.startsWith("crash_")) {
            return null;
        }
        String rest = base.substring("crash_".length());
        if (rest.equals("history")) {
            return this.historyText();
        }
        if (rest.equals("last")) {
            synchronized (this.history) {
                return this.history.isEmpty() ? "-" : "×" + mult(this.history.peekFirst());
            }
        }
        String field = rest;
        String map = null;
        for (String known : List.of("multiplier", "state", "players", "left")) {
            if (rest.startsWith(known + "_")) {
                field = known;
                map = rest.substring(known.length() + 1);
            }
        }
        String group = this.casino.mapOf(player, map, this.currency());
        Round round = group == null ? this.rounds.values().stream().findFirst().orElse(null) : this.rounds.get(group);
        return switch (field) {
            case "multiplier" -> round == null ? "1.00" : mult(round.running() ? round.multiplier : 1.0);
            case "state" -> round == null ? "idle" : round.crashed ? "crashed" : round.startedAt == 0 ? "betting" : "running";
            case "players" -> String.valueOf(round == null ? 0 : round.bets.size());
            case "left" -> round == null || round.startedAt > 0 ? "-" : String.valueOf(Math.max(0, (round.bettingEnds - System.currentTimeMillis()) / 1000));
            default -> null;
        };
    }

    List<Double> historyList() {
        synchronized (this.history) {
            return new ArrayList<>(this.history);
        }
    }
}

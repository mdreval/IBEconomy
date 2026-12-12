package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Джекпот: игроки кладут деньги в общий банк, шанс — доля вклада. Раунд начинается, когда игроков двое,
 * и длится duration-seconds. Победитель забирает банк минус налог.
 * Jackpot: players put money into a shared pot, the chance is the share. A round starts with two players
 * and lasts duration-seconds. The winner takes the pot minus the tax.
 */
final class CasinoJackpot extends CasinoGame {
    private final SecureRandom random = new SecureRandom();
    /** Раунды по картам (группа хранения валюты). / Rounds per map (the currency storage group). */
    final Map<String, Round> rounds = new ConcurrentHashMap<>();
    private volatile String lastWinner = "-";
    private volatile BigDecimal lastPot = BigDecimal.ZERO;
    private Tasks.Handle timer;

    static final class Round {
        final String group;
        final Currency currency;
        final Map<UUID, List<Stake>> entries = new LinkedHashMap<>();
        final long created = System.currentTimeMillis();
        volatile long endsAt;
        volatile boolean drawing;

        Round(String group, Currency currency) {
            this.group = group;
            this.currency = currency;
        }

        synchronized BigDecimal pot() {
            BigDecimal sum = BigDecimal.ZERO;
            for (List<Stake> list : this.entries.values()) {
                for (Stake stake : list) {
                    sum = sum.add(stake.amount());
                }
            }
            return sum;
        }

        synchronized BigDecimal of(UUID uuid) {
            BigDecimal sum = BigDecimal.ZERO;
            for (Stake stake : this.entries.getOrDefault(uuid, List.of())) {
                sum = sum.add(stake.amount());
            }
            return sum;
        }
    }

    CasinoJackpot(Casino casino) {
        super(casino, "jackpot");
    }

    @Override
    boolean house() {
        return false;
    }

    @Override
    Material icon() {
        return Material.GOLD_BLOCK;
    }

    @Override
    void reloaded() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        if (this.casino.enabled() && this.cfg.getBoolean("enabled", true)) {
            this.timer = this.plugin.tasks().globalTimer(this::tick, 20L, 20L);
        }
    }

    long duration() {
        return Math.max(10, this.cfg.getLong("duration-seconds", 60)) * 1000L;
    }

    private void tick() {
        long now = System.currentTimeMillis();
        long wait = Math.max(1, this.cfg.getLong("wait-minutes", 5)) * 60_000L;
        for (Round round : List.copyOf(this.rounds.values())) {
            if (round.drawing) {
                continue;
            }
            if (round.endsAt > 0 && now >= round.endsAt) {
                round.drawing = true;
                this.plugin.tasks().async(() -> this.draw(round));
            } else if (round.endsAt == 0 && now - round.created > wait && this.rounds.remove(round.group, round)) {
                // никто не пришёл — вернуть / nobody came — refund
                synchronized (round) {
                    for (List<Stake> list : round.entries.values()) {
                        for (Stake stake : list) {
                            this.refund(stake, false);
                        }
                    }
                }
            }
        }
    }

    void deposit(Player player, BigDecimal amount) {
        String group = this.group(player.getUniqueId());
        Round current = this.rounds.get(group);
        if (current != null && current.drawing) {
            this.casino.say(player, "jp-drawing");
            return;
        }
        int maxPlayers = Math.max(2, this.cfg.getInt("max-players", 20));
        if (current != null && !current.entries.containsKey(player.getUniqueId()) && current.entries.size() >= maxPlayers) {
            this.casino.say(player, "jp-full", "%max%", String.valueOf(maxPlayers));
            return;
        }
        if (current != null) {
            for (UUID other : current.entries.keySet()) {
                if (!other.equals(player.getUniqueId()) && this.casino.alts(player.getUniqueId(), other)) {
                    this.casino.say(player, "casino-alt");
                    return;
                }
            }
        }
        this.bet(player, amount, stake -> {
            Round round = this.rounds.computeIfAbsent(stake.group(), key -> new Round(key, stake.currency()));
            if (round.drawing) {
                this.refund(stake, false);
                return;
            }
            boolean started;
            synchronized (round) {
                round.entries.computeIfAbsent(stake.uuid(), key -> new ArrayList<>()).add(stake);
                started = round.endsAt == 0 && round.entries.size() >= 2;
                if (started) {
                    round.endsAt = System.currentTimeMillis() + this.duration();
                }
            }
            BigDecimal pot = round.pot();
            this.casino.say(player, "jp-joined", "%amount%", stake.currency().format(stake.amount()),
                    "%chance%", chance(round.of(stake.uuid()), pot));
            if (round.entries.size() == 1 && round.entries.get(stake.uuid()).size() == 1) {
                this.casino.broadcast("jp-opened", "%player%", player.getName(), "%amount%", stake.currency().format(stake.amount()));
            }
            if (started) {
                this.casino.broadcast("jp-started", "%seconds%", String.valueOf(this.duration() / 1000), "%pot%", stake.currency().format(pot));
            }
        });
    }

    static String chance(BigDecimal part, BigDecimal pot) {
        if (pot.signum() <= 0) {
            return "0";
        }
        return part.multiply(BigDecimal.valueOf(100)).divide(pot, 1, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
    }

    /** Победитель — с вероятностью доли банка. / The winner — with the probability of the pot share. */
    static UUID pickWinner(Map<UUID, BigDecimal> shares, double roll) {
        BigDecimal total = BigDecimal.ZERO;
        for (BigDecimal value : shares.values()) {
            total = total.add(value);
        }
        double target = roll * total.doubleValue();
        double sum = 0;
        UUID last = null;
        for (Map.Entry<UUID, BigDecimal> entry : shares.entrySet()) {
            sum += entry.getValue().doubleValue();
            last = entry.getKey();
            if (target < sum) {
                return entry.getKey();
            }
        }
        return last;
    }

    private void draw(Round round) {
        this.rounds.remove(round.group, round);
        Map<UUID, BigDecimal> shares = new LinkedHashMap<>();
        Map<UUID, String> names = new LinkedHashMap<>();
        synchronized (round) {
            for (Map.Entry<UUID, List<Stake>> entry : round.entries.entrySet()) {
                shares.put(entry.getKey(), round.of(entry.getKey()));
                names.put(entry.getKey(), entry.getValue().get(0).name());
            }
        }
        BigDecimal pot = round.pot();
        UUID winner = pickWinner(shares, this.random.nextDouble());
        BigDecimal prize = this.taxPot(round.currency, round.group, pot);
        for (Map.Entry<UUID, BigDecimal> share : shares.entrySet()) {
            Stake total = new Stake(share.getKey(), names.get(share.getKey()), round.currency, round.group, share.getValue());
            if (share.getKey().equals(winner)) {
                this.win(total, prize, true);
            } else {
                this.lose(total, true);
            }
        }
        String winnerName = names.get(winner);
        String chance = chance(shares.get(winner), pot);
        this.lastWinner = winnerName;
        this.lastPot = prize;
        List<UUID> order = new ArrayList<>(shares.keySet());
        for (UUID uuid : order) {
            Player viewer = Bukkit.getPlayer(uuid);
            if (viewer != null) {
                this.plugin.tasks().player(viewer, () -> this.spin(viewer, order, names, winner));
            }
        }
        this.plugin.tasks().globalLater(() -> this.casino.broadcast("jp-winner", "%player%", winnerName,
                "%amount%", round.currency.format(prize), "%chance%", chance), 70L);
    }

    /** Колесо из голов участников, останавливается на победителе. / A wheel of heads stopping on the winner. */
    private void spin(Player viewer, List<UUID> order, Map<UUID, String> names, UUID winner) {
        Menu menu = new Menu(3, this.casino.text(viewer, "jp-title"));
        Casino.ItemStackFill.fill(menu, 3);
        menu.set(4, Menu.item(Material.HOPPER, " ", List.of()), null);
        menu.open(viewer);
        int frames = 30;
        int winnerIndex = order.indexOf(winner);
        int start = Math.floorMod(winnerIndex - frames + 1, order.size());
        long delay = 0;
        for (int i = 0; i < frames; i++) {
            int index = start + i;
            boolean last = i == frames - 1;
            delay += 1 + i / 6;
            this.plugin.tasks().playerLater(viewer, () -> {
                if (!viewer.isOnline()) {
                    return;
                }
                for (int col = 0; col < 7; col++) {
                    UUID shown = order.get(Math.floorMod(index - 3 + col, order.size()));
                    menu.set(10 + col, Menu.head(shown, Casino.colorize("&e" + names.get(shown)), List.of()), null);
                }
                try {
                    viewer.playSound(viewer.getLocation(), last ? Sound.UI_TOAST_CHALLENGE_COMPLETE : Sound.BLOCK_NOTE_BLOCK_HAT, 0.5f, 1.5f);
                } catch (Throwable ignored) {
                    // нет звука / no sound
                }
                if (last) {
                    this.endButtons(viewer, menu, 18, 26);
                    this.casino.say(viewer, viewer.getUniqueId().equals(winner) ? "jp-you-won" : "jp-you-lost", "%player%", names.get(winner));
                }
            }, delay);
        }
    }

    @Override
    void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        for (Round round : List.copyOf(this.rounds.values())) {
            this.rounds.remove(round.group, round);
            for (List<Stake> list : round.entries.values()) {
                for (Stake stake : list) {
                    this.casino.accountsOf().deposit(stake.uuid(), stake.currency(), stake.group(), stake.amount(), TxType.CASINO_REFUND,
                            "casino", null, "jackpot refund");
                }
            }
        }
    }

    // ------------------------------------------------------------------ menu

    @Override
    void open(Player player) {
        String group = this.group(player.getUniqueId());
        Round round = this.rounds.get(group);
        Currency currency = this.currency();
        Menu menu = new Menu(6, this.casino.text(player, "jp-title"));
        BigDecimal pot = round == null ? BigDecimal.ZERO : round.pot();
        String left = round == null || round.endsAt == 0 ? this.casino.text(player, "jp-waiting")
                : Math.max(0, (round.endsAt - System.currentTimeMillis()) / 1000) + "s";
        menu.set(4, Menu.item(Material.GOLD_BLOCK, this.casino.text(player, "jp-pot", "%pot%", currency.format(pot)),
                List.of(this.casino.text(player, "jp-pot-lore", "%players%", String.valueOf(round == null ? 0 : round.entries.size()), "%left%", left))), null);
        int slot = 9;
        if (round != null) {
            synchronized (round) {
                for (Map.Entry<UUID, List<Stake>> entry : round.entries.entrySet()) {
                    if (slot >= 45) {
                        break;
                    }
                    BigDecimal part = round.of(entry.getKey());
                    menu.set(slot++, Menu.head(entry.getKey(), Casino.colorize("&e" + entry.getValue().get(0).name()),
                            List.of(this.casino.text(player, "jp-entry-lore", "%amount%", currency.format(part), "%chance%", chance(part, pot)))), null);
                }
            }
        }
        var glass = Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of());
        for (int i = 45; i < 54; i++) {
            menu.set(i, glass, null);
        }
        menu.set(45, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        int s = 47;
        for (BigDecimal amount : this.quickBets()) {
            if (s > 50) {
                break;
            }
            menu.set(s++, Menu.item(Material.GOLD_INGOT, this.casino.text(player, "jp-add", "%amount%", currency.format(amount)), List.of()),
                    click -> this.plugin.tasks().player(click.player(), () -> {
                        click.player().closeInventory();
                        this.deposit(click.player(), amount);
                    }));
        }
        menu.set(51, Menu.item(Material.NAME_TAG, this.casino.text(player, "casino-bet-custom"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    click.player().closeInventory();
                    this.askAmount(click.player(), amount -> this.deposit(click.player(), amount));
                }));
        menu.set(53, Menu.item(Material.CLOCK, this.casino.text(player, "cf-refresh"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.open(click.player())));
        menu.open(player);
    }

    @Override
    List<BaseCommand> commands() {
        CasinoJackpot game = this;
        return List.of(new BaseCommand(this.plugin, this.commandName(), this.commandAliases(List.of("jp")), null) {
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
                BigDecimal amount = Money.parse(args[0]);
                if (amount == null) {
                    this.send(sender, "jp-help", "%label%", label);
                    return;
                }
                game.deposit(player, amount);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("100", "1000", "10000") : List.of();
            }
        });
    }

    // ------------------------------------------------------------------ placeholders

    @Override
    String placeholder(OfflinePlayer player, String params) {
        String base = Feature.unstyled(params);
        if (!base.startsWith("jackpot_")) {
            return null;
        }
        String rest = base.substring("jackpot_".length());
        if (rest.equals("last_winner")) {
            return this.lastWinner;
        }
        if (rest.equals("last_pot")) {
            return Feature.style(this.currency(), this.lastPot, params);
        }
        String field = rest;
        String map = null;
        for (String known : List.of("pot", "players", "left", "chance")) {
            if (rest.startsWith(known + "_")) {
                field = known;
                map = rest.substring(known.length() + 1);
            }
        }
        String group = this.casino.mapOf(player, map, this.currency());
        Round round = group == null ? this.busiest() : this.rounds.get(group);
        return switch (field) {
            case "pot" -> Feature.style(this.currency(), round == null ? BigDecimal.ZERO : round.pot(), params);
            case "players" -> String.valueOf(round == null ? 0 : round.entries.size());
            case "left" -> round == null || round.endsAt == 0 ? "-" : String.valueOf(Math.max(0, (round.endsAt - System.currentTimeMillis()) / 1000));
            case "chance" -> player == null || round == null ? "0" : chance(round.of(player.getUniqueId()), round.pot());
            default -> null;
        };
    }

    private Round busiest() {
        Round best = null;
        for (Round round : this.rounds.values()) {
            if (best == null || round.entries.size() > best.entries.size()) {
                best = round;
            }
        }
        return best;
    }

    static String percent(double value) {
        return String.format(Locale.ROOT, "%.1f", value);
    }
}

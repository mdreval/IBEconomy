package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Рулетка: колесо из 15 ячеек — 0 зелёная, 1–7 красные, 8–14 чёрные. Раунд крутится через round-seconds после первой ставки.
 * Roulette: a wheel of 15 cells — 0 green, 1–7 red, 8–14 black. A round spins round-seconds after the first bet.
 */
final class CasinoRoulette extends CasinoGame {
    private final SecureRandom random = new SecureRandom();
    final Map<String, Round> rounds = new ConcurrentHashMap<>();
    private final Deque<Integer> history = new LinkedList<>();
    private Tasks.Handle timer;

    record Bet(Stake stake, String color) {
    }

    static final class Round {
        final String group;
        final List<Bet> bets = new CopyOnWriteArrayList<>();
        final long spinAt;
        volatile boolean spinning;

        Round(String group, long spinAt) {
            this.group = group;
            this.spinAt = spinAt;
        }
    }

    CasinoRoulette(Casino casino) {
        super(casino, "roulette");
    }

    @Override
    boolean house() {
        return true;
    }

    @Override
    Material icon() {
        return Material.RED_CONCRETE;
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

    static String colorOf(int number) {
        return number == 0 ? "green" : number <= 7 ? "red" : "black";
    }

    double payout(String color) {
        return switch (color) {
            case "green" -> this.cfg.getDouble("payout-green", 14);
            case "red" -> this.cfg.getDouble("payout-red", 2);
            default -> this.cfg.getDouble("payout-black", 2);
        };
    }

    static String normalize(String text) {
        String lower = text == null ? "" : text.toLowerCase(java.util.Locale.ROOT);
        if (lower.startsWith("r") || lower.startsWith("к")) {
            return "red";
        }
        if (lower.startsWith("b") || lower.startsWith("ч")) {
            return "black";
        }
        if (lower.startsWith("g") || lower.startsWith("з") || lower.equals("0")) {
            return "green";
        }
        return null;
    }

    void place(Player player, BigDecimal amount, String color) {
        Round current = this.rounds.get(this.group(player.getUniqueId()));
        if (current != null && current.spinning) {
            this.casino.say(player, "rl-closed");
            return;
        }
        this.bet(player, amount, stake -> {
            Round round = this.rounds.computeIfAbsent(stake.group(), key -> new Round(key,
                    System.currentTimeMillis() + Math.max(5, this.cfg.getLong("round-seconds", 30)) * 1000L));
            if (round.spinning) {
                this.refund(stake, false);
                return;
            }
            round.bets.add(new Bet(stake, color));
            Menu open = this.watching.get(player.getUniqueId());
            if (open != null) {
                open.set(4, this.clockItem(player), null);
            }
            this.casino.say(player, "rl-placed", "%amount%", stake.currency().format(stake.amount()), "%color%", this.casino.text(player, "rl-" + color),
                    "%seconds%", String.valueOf(Math.max(0, (round.spinAt - System.currentTimeMillis()) / 1000)));
        });
    }

    private void tick() {
        long now = System.currentTimeMillis();
        for (Round round : List.copyOf(this.rounds.values())) {
            if (!round.spinning && now >= round.spinAt) {
                round.spinning = true;
                this.spin(round);
            }
        }
        this.refreshWatchers((player, menu) -> menu.set(4, this.clockItem(player), null));
    }

    private void spin(Round round) {
        int result = this.random.nextInt(15);
        String color = colorOf(result);
        for (Bet bet : round.bets) {
            if (bet.color().equals(color)) {
                this.win(bet.stake(), bet.stake().amount().multiply(BigDecimal.valueOf(this.payout(color))), true);
            } else {
                this.lose(bet.stake(), true);
            }
        }
        List<UUID> seen = new ArrayList<>();
        for (Bet bet : round.bets) {
            UUID uuid = bet.stake().uuid();
            if (seen.contains(uuid)) {
                continue;
            }
            seen.add(uuid);
            Player viewer = Bukkit.getPlayer(uuid);
            if (viewer != null) {
                BigDecimal won = BigDecimal.ZERO;
                BigDecimal staked = BigDecimal.ZERO;
                Currency currency = bet.stake().currency();
                for (Bet mine : round.bets) {
                    if (mine.stake().uuid().equals(uuid)) {
                        staked = staked.add(mine.stake().amount());
                        if (mine.color().equals(color)) {
                            won = won.add(mine.stake().amount().multiply(BigDecimal.valueOf(this.payout(color))));
                        }
                    }
                }
                BigDecimal finalWon = won;
                BigDecimal finalStaked = staked;
                this.plugin.tasks().player(viewer, () -> this.animate(viewer, result, () -> this.casino.say(viewer, finalWon.signum() > 0 ? "rl-won" : "rl-lost",
                        "%color%", this.casino.text(viewer, "rl-" + color), "%number%", String.valueOf(result),
                        "%amount%", currency.format(currency.scale(finalWon.signum() > 0 ? finalWon : finalStaked)))));
            }
        }
        this.plugin.tasks().globalLater(() -> {
            this.rounds.remove(round.group, round);
            synchronized (this.history) {
                this.history.addFirst(result);
                while (this.history.size() > 10) {
                    this.history.removeLast();
                }
            }
        }, 80L);
    }

    /** Лента цветов едет и останавливается на выпавшем числе. / A colour strip slides and stops on the result. */
    private void animate(Player viewer, int result, Runnable done) {
        Menu menu = new Menu(3, this.casino.text(viewer, "rl-title"));
        Casino.ItemStackFill.fill(menu, 3);
        menu.set(4, Menu.item(Material.HOPPER, " ", List.of()), null);
        menu.set(22, Menu.item(Material.HOPPER, " ", List.of()), null);
        menu.open(viewer);
        int frames = 40;
        long delay = 0;
        for (int i = 0; i < frames; i++) {
            int center = Math.floorMod(result - (frames - 1 - i), 15);
            boolean last = i == frames - 1;
            delay += 1 + i / 8;
            this.plugin.tasks().playerLater(viewer, () -> {
                if (!viewer.isOnline()) {
                    return;
                }
                for (int col = 0; col < 7; col++) {
                    int number = Math.floorMod(center - 3 + col, 15);
                    menu.set(10 + col, this.cell(viewer, number), null);
                }
                try {
                    viewer.playSound(viewer.getLocation(), last ? Sound.ENTITY_PLAYER_LEVELUP : Sound.UI_BUTTON_CLICK, 0.4f, 1.6f);
                } catch (Throwable ignored) {
                    // нет звука / no sound
                }
                if (last) {
                    this.endButtons(viewer, menu, 18, 26);
                    done.run();
                }
            }, delay);
        }
    }

    private org.bukkit.inventory.ItemStack cell(CommandSender viewer, int number) {
        String color = colorOf(number);
        Material material = switch (color) {
            case "green" -> Material.LIME_STAINED_GLASS_PANE;
            case "red" -> Material.RED_STAINED_GLASS_PANE;
            default -> Material.BLACK_STAINED_GLASS_PANE;
        };
        return Menu.item(material, Casino.colorize(this.casino.text(viewer, "rl-" + color) + " &f" + number), List.of());
    }

    @Override
    void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        for (Round round : List.copyOf(this.rounds.values())) {
            this.rounds.remove(round.group, round);
            if (round.spinning) {
                continue;
            }
            for (Bet bet : round.bets) {
                this.casino.accountsOf().deposit(bet.stake().uuid(), bet.stake().currency(), bet.stake().group(), bet.stake().amount(),
                        TxType.CASINO_REFUND, "casino", null, "roulette refund");
                this.casino.dataSet(bet.stake().uuid(), "casino_open:" + this.id, null);
            }
        }
    }

    // ------------------------------------------------------------------ menu

    private final Map<UUID, BigDecimal> chosen = new ConcurrentHashMap<>();

    @Override
    void open(Player player) {
        Currency currency = this.currency();
        List<BigDecimal> bets = this.quickBets();
        BigDecimal amount = this.chosen.getOrDefault(player.getUniqueId(), bets.get(0));
        Round round = this.rounds.get(this.group(player.getUniqueId()));
        Menu menu = new Menu(3, this.casino.text(player, "rl-title"));
        Casino.ItemStackFill.fill(menu, 3);
        String left = round == null ? "-" : String.valueOf(Math.max(0, (round.spinAt - System.currentTimeMillis()) / 1000));
        menu.set(4, this.clockItem(player), null);
        String[] colors = {"red", "green", "black"};
        Material[] icons = {Material.RED_CONCRETE, Material.LIME_CONCRETE, Material.BLACK_CONCRETE};
        for (int i = 0; i < 3; i++) {
            String color = colors[i];
            menu.set(11 + i * 2, Menu.item(icons[i], Casino.colorize(this.casino.text(player, "rl-" + color) + " &7×" + mult(this.payout(color))),
                    List.of(this.casino.text(player, "rl-bet-on", "%amount%", currency.format(amount)))),
                    click -> this.plugin.tasks().player(click.player(),
                            () -> this.place(click.player(), this.chosen.getOrDefault(click.player().getUniqueId(), bets.get(0)), color)));
        }
        menu.set(22, Menu.item(Material.GOLD_INGOT, this.casino.text(player, "casino-bet-current", "%amount%", currency.format(amount)),
                List.of(this.casino.text(player, "casino-bet-change"))), click -> this.plugin.tasks().player(click.player(), () -> {
                    int index = bets.indexOf(this.chosen.getOrDefault(click.player().getUniqueId(), bets.get(0)));
                    this.chosen.put(click.player().getUniqueId(), bets.get(Math.floorMod(index + (click.right() ? -1 : 1), bets.size())));
                    this.open(click.player());
                }));
        menu.set(18, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        menu.open(player);
        this.watch(player, menu);
    }

    /** Часы: сколько до вращения, ставки игрока в этом раунде, последние цвета. / Time to the spin, own bets, history. */
    private org.bukkit.inventory.ItemStack clockItem(Player player) {
        Round round = this.rounds.get(this.group(player.getUniqueId()));
        String left = round == null ? "-" : String.valueOf(Math.max(0, (round.spinAt - System.currentTimeMillis()) / 1000));
        List<String> lore = new ArrayList<>();
        if (round != null) {
            for (Bet bet : round.bets) {
                if (bet.stake().uuid().equals(player.getUniqueId())) {
                    lore.add(Casino.colorize(this.casino.text(player, "rl-" + bet.color()) + " &f" + bet.stake().currency().format(bet.stake().amount())));
                }
            }
        }
        lore.add(this.casino.text(player, "rl-history", "%history%", this.historyText(player)));
        return Menu.item(Material.CLOCK, this.casino.text(player, "rl-next", "%seconds%", left), lore);
    }

    String historyText(CommandSender viewer) {
        StringBuilder out = new StringBuilder();
        synchronized (this.history) {
            for (int number : this.history) {
                String color = colorOf(number);
                out.append(color.equals("green") ? "&a" : color.equals("red") ? "&c" : "&8").append("● ");
            }
        }
        return out.length() == 0 ? "-" : Casino.colorize(out.toString().trim());
    }

    @Override
    List<BaseCommand> commands() {
        CasinoRoulette game = this;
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
                if (args.length < 2) {
                    this.send(sender, "rl-help", "%label%", label);
                    return;
                }
                String color = normalize(args[0]);
                BigDecimal amount = Money.parse(args[1]);
                if (color == null || amount == null) {
                    this.send(sender, "rl-help", "%label%", label);
                    return;
                }
                game.place(player, amount, color);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("red", "black", "green") : args.length == 2 ? List.of("100", "1000") : List.of();
            }
        });
    }

    @Override
    String placeholder(OfflinePlayer player, String params) {
        String base = Feature.unstyled(params);
        if (!base.startsWith("roulette_")) {
            return null;
        }
        String rest = base.substring("roulette_".length());
        if (rest.equals("history")) {
            return this.historyText(player == null ? null : player.getPlayer());
        }
        if (rest.equals("last")) {
            synchronized (this.history) {
                return this.history.isEmpty() ? "-" : String.valueOf(this.history.peekFirst());
            }
        }
        if (rest.equals("last_color")) {
            synchronized (this.history) {
                return this.history.isEmpty() ? "-" : colorOf(this.history.peekFirst());
            }
        }
        String field = rest;
        String map = null;
        for (String known : List.of("left", "players")) {
            if (rest.startsWith(known + "_")) {
                field = known;
                map = rest.substring(known.length() + 1);
            }
        }
        String group = this.casino.mapOf(player, map, this.currency());
        Round round = group == null ? this.rounds.values().stream().findFirst().orElse(null) : this.rounds.get(group);
        return switch (field) {
            case "left" -> round == null ? "-" : String.valueOf(Math.max(0, (round.spinAt - System.currentTimeMillis()) / 1000));
            case "players" -> String.valueOf(round == null ? 0 : round.bets.stream().map(b -> b.stake().uuid()).distinct().count());
            default -> null;
        };
    }
}

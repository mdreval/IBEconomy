package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Блэкджек против сервера: ещё, хватит, удвоить. Дилер берёт до 17. Блэкджек платит 3:2, победа 1:1, ничья — возврат.
 * Blackjack against the server: hit, stand, double. The dealer draws to 17. Blackjack pays 3:2, a win 1:1, a push refunds.
 */
final class CasinoBlackjack extends CasinoGame {
    private final SecureRandom random = new SecureRandom();
    final Map<UUID, Hand> hands = new ConcurrentHashMap<>();
    private final Map<UUID, BigDecimal> chosenBet = new ConcurrentHashMap<>();
    static final String[] SUITS = {"♠", "♥", "♦", "♣"};

    static final class Hand {
        Stake stake;
        final List<Integer> player = new ArrayList<>();
        final List<Integer> dealer = new ArrayList<>();
        volatile boolean over;
        volatile boolean doubled;
        Menu menu;

        Hand(Stake stake) {
            this.stake = stake;
        }
    }

    CasinoBlackjack(Casino casino) {
        super(casino, "blackjack");
    }

    @Override
    boolean house() {
        return true;
    }

    @Override
    Material icon() {
        return Material.PAPER;
    }

    /** Карта: 0..51 — ранг (0 туз … 12 король) и масть. / A card 0..51. */
    int draw() {
        return this.random.nextInt(52);
    }

    static int rank(int card) {
        return card % 13;
    }

    /** Очки руки: туз 1 или 11. / Hand points: an ace is 1 or 11. */
    static int points(List<Integer> cards) {
        int sum = 0;
        int aces = 0;
        for (int card : cards) {
            int rank = rank(card);
            if (rank == 0) {
                aces++;
                sum += 11;
            } else {
                sum += Math.min(10, rank + 1);
            }
        }
        while (sum > 21 && aces > 0) {
            sum -= 10;
            aces--;
        }
        return sum;
    }

    static boolean blackjack(List<Integer> cards) {
        return cards.size() == 2 && points(cards) == 21;
    }

    static String label(int card) {
        int rank = rank(card);
        String name = switch (rank) {
            case 0 -> "A";
            case 10 -> "J";
            case 11 -> "Q";
            case 12 -> "K";
            default -> String.valueOf(rank + 1);
        };
        int suit = card / 13;
        return (suit == 1 || suit == 2 ? "&c" : "&f") + name + SUITS[suit];
    }

    /** Итог: множитель возврата (0 — проигрыш, 1 — ничья, 2 — победа, 2.5 — блэкджек). / The return multiplier. */
    static double result(List<Integer> player, List<Integer> dealer) {
        int p = points(player);
        int d = points(dealer);
        if (p > 21) {
            return 0;
        }
        if (blackjack(player) && !blackjack(dealer)) {
            return 2.5;
        }
        if (blackjack(dealer) && !blackjack(player)) {
            return 0;
        }
        if (d > 21 || p > d) {
            return 2;
        }
        return p == d ? 1 : 0;
    }

    void start(Player player, BigDecimal amount) {
        if (this.hands.containsKey(player.getUniqueId())) {
            this.casino.say(player, "casino-busy");
            return;
        }
        this.bet(player, amount, stake -> {
            Hand hand = new Hand(stake);
            hand.player.add(this.draw());
            hand.dealer.add(this.draw());
            hand.player.add(this.draw());
            hand.dealer.add(this.draw());
            this.hands.put(player.getUniqueId(), hand);
            this.table(player, hand);
            if (blackjack(hand.player) || blackjack(hand.dealer)) {
                this.stand(player, hand);
            }
        });
    }

    private void table(Player player, Hand hand) {
        Menu menu = new Menu(6, this.casino.text(player, "bj-title"));
        hand.menu = menu;
        var felt = Menu.item(Material.GREEN_STAINED_GLASS_PANE, " ", List.of());
        for (int i = 0; i < 54; i++) {
            menu.set(i, felt, null);
        }
        this.draw(player, hand);
        menu.onClose(closer -> this.plugin.tasks().player(closer, () -> {
            if (!hand.over && hand.menu == menu) {
                this.stand(closer, hand);
            }
        }));
        menu.open(player);
    }

    private void draw(Player player, Hand hand) {
        Menu menu = hand.menu;
        boolean hidden = !hand.over;
        for (int i = 0; i < 7; i++) {
            menu.set(10 + i, i < hand.dealer.size() ? (hidden && i == 1 ? Menu.item(Material.MAP, Casino.colorize("&8?"), List.of())
                    : Menu.item(Material.PAPER, Casino.colorize(label(hand.dealer.get(i))), List.of()))
                    : Menu.item(Material.GREEN_STAINED_GLASS_PANE, " ", List.of()), null);
            menu.set(28 + i, i < hand.player.size() ? Menu.item(Material.PAPER, Casino.colorize(label(hand.player.get(i))), List.of())
                    : Menu.item(Material.GREEN_STAINED_GLASS_PANE, " ", List.of()), null);
        }
        int dealerShown = hidden ? points(List.of(hand.dealer.get(0))) : points(hand.dealer);
        menu.set(4, Menu.item(Material.SKELETON_SKULL, this.casino.text(player, "bj-dealer", "%points%", hidden ? dealerShown + "+?" : String.valueOf(dealerShown)),
                List.of()), null);
        menu.set(40, Menu.head(player.getUniqueId(), this.casino.text(player, "bj-you", "%points%", String.valueOf(points(hand.player))),
                List.of(this.casino.text(player, "casino-bet-current", "%amount%", hand.stake.currency().format(hand.stake.amount())))), null);
        if (hand.over) {
            for (int slot : new int[] {47, 49, 51}) {
                menu.set(slot, Menu.item(Material.GREEN_STAINED_GLASS_PANE, " ", List.of()), null);
            }
            menu.set(49, Menu.item(Material.LIME_CONCRETE, this.casino.text(player, "bj-again"), List.of()),
                    click -> this.plugin.tasks().player(click.player(), () -> this.start(click.player(), hand.stake.amount().divide(
                            BigDecimal.valueOf(hand.doubled ? 2 : 1)))));
            this.endButtons(player, menu, 45, -1);
            return;
        }
        menu.set(47, Menu.item(Material.LIME_DYE, this.casino.text(player, "bj-hit"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.hit(click.player(), hand)));
        menu.set(49, Menu.item(Material.RED_DYE, this.casino.text(player, "bj-stand"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.stand(click.player(), hand)));
        if (hand.player.size() == 2 && !hand.doubled) {
            menu.set(51, Menu.item(Material.GOLD_NUGGET, this.casino.text(player, "bj-double"), List.of()),
                    click -> this.plugin.tasks().player(click.player(), () -> this.doubleDown(click.player(), hand)));
        }
    }

    private void hit(Player player, Hand hand) {
        if (hand.over) {
            return;
        }
        hand.player.add(this.draw());
        try {
            player.playSound(player.getLocation(), Sound.ITEM_BOOK_PAGE_TURN, 0.7f, 1.2f);
        } catch (Throwable ignored) {
            // нет звука / no sound
        }
        if (points(hand.player) >= 21) {
            this.stand(player, hand);
        } else {
            this.draw(player, hand);
        }
    }

    private void doubleDown(Player player, Hand hand) {
        if (hand.over || hand.doubled || hand.player.size() != 2) {
            return;
        }
        Stake stake = hand.stake;
        this.plugin.tasks().async(() -> {
            boolean paid = this.casino.accountsOf().withdraw(stake.uuid(), stake.currency(), stake.group(), stake.amount(), TxType.HOUSE_BET,
                    stake.name(), null, "casino blackjack double").success();
            this.plugin.tasks().player(player, () -> {
                if (!paid) {
                    this.casino.say(player, "result-not-enough", "%balance%", stake.currency().format(
                            this.casino.accountsOf().balance(stake.uuid(), stake.currency(), stake.group())));
                    return;
                }
                hand.doubled = true;
                hand.stake = new Stake(stake.uuid(), stake.name(), stake.currency(), stake.group(), stake.amount().add(stake.amount()));
                this.casino.dataSet(stake.uuid(), "casino_open:" + this.id, stake.currency().id() + "|" + stake.group() + "|" + hand.stake.amount().toPlainString());
                hand.player.add(this.draw());
                this.stand(player, hand);
            });
        });
    }

    private void stand(Player player, Hand hand) {
        if (hand.over) {
            return;
        }
        hand.over = true;
        this.hands.remove(hand.stake.uuid(), hand);
        if (points(hand.player) <= 21 && !blackjack(hand.player)) {
            while (points(hand.dealer) < 17) {
                hand.dealer.add(this.draw());
            }
        }
        double back = result(hand.player, hand.dealer);
        if (back == 1) {
            this.refund(hand.stake, true);
            this.casino.say(player, "bj-push");
        } else if (back > 0) {
            this.win(hand.stake, hand.stake.amount().multiply(BigDecimal.valueOf(back)), false);
            if (back > 2) {
                this.casino.say(player, "bj-blackjack");
            }
        } else {
            this.lose(hand.stake, false);
        }
        if (player.isOnline() && hand.menu != null) {
            this.draw(player, hand);
        }
    }

    @Override
    void shutdown() {
        for (Hand hand : List.copyOf(this.hands.values())) {
            hand.over = true;
            this.hands.remove(hand.stake.uuid(), hand);
            this.casino.accountsOf().deposit(hand.stake.uuid(), hand.stake.currency(), hand.stake.group(), hand.stake.amount(), TxType.CASINO_REFUND,
                    "casino", null, "blackjack refund");
            this.casino.dataSet(hand.stake.uuid(), "casino_open:" + this.id, null);
        }
    }

    @Override
    void open(Player player) {
        Hand running = this.hands.get(player.getUniqueId());
        if (running != null) {
            this.table(player, running);
            return;
        }
        Currency currency = this.currency();
        List<BigDecimal> bets = this.quickBets();
        BigDecimal amount = this.chosenBet.getOrDefault(player.getUniqueId(), bets.get(0));
        Menu menu = new Menu(3, this.casino.text(player, "bj-title"));
        Casino.ItemStackFill.fill(menu, 3);
        menu.set(11, Menu.item(Material.GOLD_INGOT, this.casino.text(player, "casino-bet-current", "%amount%", currency.format(amount)),
                List.of(this.casino.text(player, "casino-bet-change"))), click -> this.plugin.tasks().player(click.player(), () -> {
                    int index = bets.indexOf(this.chosenBet.getOrDefault(click.player().getUniqueId(), bets.get(0)));
                    this.chosenBet.put(click.player().getUniqueId(), bets.get(Math.floorMod(index + (click.right() ? -1 : 1), bets.size())));
                    this.open(click.player());
                }));
        menu.set(13, Menu.item(Material.BOOK, this.casino.text(player, "bj-rules"), List.of()), null);
        menu.set(15, Menu.item(Material.LIME_CONCRETE, this.casino.text(player, "casino-play"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.start(click.player(),
                        this.chosenBet.getOrDefault(click.player().getUniqueId(), bets.get(0)))));
        menu.set(18, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        menu.open(player);
    }

    @Override
    List<BaseCommand> commands() {
        CasinoBlackjack game = this;
        return List.of(new BaseCommand(this.plugin, this.commandName(), this.commandAliases(List.of("bj")), null) {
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
                    this.send(sender, "bj-help", "%label%", label);
                    return;
                }
                game.start(player, amount);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("100", "1000") : List.of();
            }
        });
    }
}

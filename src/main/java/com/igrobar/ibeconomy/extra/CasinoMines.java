package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Мины: поле 5×5, под частью клеток мины. Каждая безопасная клетка поднимает множитель, забрать можно в любой момент.
 * Mines: a 5×5 field with hidden mines. Every safe cell raises the multiplier; cash out at any moment.
 */
final class CasinoMines extends CasinoGame {
    private final SecureRandom random = new SecureRandom();
    final Map<UUID, Session> sessions = new ConcurrentHashMap<>();
    private final Map<UUID, Integer> chosenMines = new ConcurrentHashMap<>();
    private final Map<UUID, BigDecimal> chosenBet = new ConcurrentHashMap<>();

    static final class Session {
        final Stake stake;
        final int mines;
        final Set<Integer> bombs;
        final Set<Integer> opened = new HashSet<>();
        volatile boolean over;
        Menu menu;

        Session(Stake stake, int mines, Set<Integer> bombs) {
            this.stake = stake;
            this.mines = mines;
            this.bombs = bombs;
        }
    }

    CasinoMines(Casino casino) {
        super(casino, "mines");
    }

    @Override
    boolean house() {
        return true;
    }

    @Override
    Material icon() {
        return Material.TNT;
    }

    /** Честный множитель после k безопасных клеток при m минах на 25 клетках. / The fair multiplier after k safe picks. */
    static double fair(int mines, int picks) {
        double value = 1;
        for (int i = 0; i < picks; i++) {
            value *= (25.0 - i) / (25.0 - mines - i);
        }
        return value;
    }

    double multiplier(int mines, int picks) {
        return picks == 0 ? 1 : Math.floor(this.withEdge(fair(mines, picks)) * 100) / 100.0;
    }

    void start(Player player, BigDecimal amount, int mines) {
        if (this.sessions.containsKey(player.getUniqueId())) {
            this.casino.say(player, "casino-busy");
            return;
        }
        int count = Math.max(1, Math.min(24, mines));
        this.bet(player, amount, stake -> {
            List<Integer> cells = new ArrayList<>();
            for (int i = 0; i < 25; i++) {
                cells.add(i);
            }
            Collections.shuffle(cells, this.random);
            Session session = new Session(stake, count, new HashSet<>(cells.subList(0, count)));
            this.sessions.put(player.getUniqueId(), session);
            this.board(player, session);
        });
    }

    static int slot(int cell) {
        return (cell / 5) * 9 + 1 + cell % 5;
    }

    private void board(Player player, Session session) {
        Menu menu = new Menu(5, this.casino.text(player, "mines-title", "%mines%", String.valueOf(session.mines)));
        session.menu = menu;
        var hidden = Menu.item(Material.LIGHT_GRAY_STAINED_GLASS_PANE, this.casino.text(player, "mines-cell"), List.of());
        for (int cell = 0; cell < 25; cell++) {
            int target = cell;
            menu.set(slot(cell), hidden, click -> this.pick(click.player(), session, target));
        }
        this.refreshSide(player, session);
        menu.onClose(closer -> this.plugin.tasks().player(closer, () -> {
            if (!session.over && session.menu == menu) {
                this.finish(closer, session, true);
            }
        }));
        menu.open(player);
    }

    private void refreshSide(Player player, Session session) {
        Currency currency = session.stake.currency();
        double now = this.multiplier(session.mines, session.opened.size());
        double next = this.multiplier(session.mines, session.opened.size() + 1);
        BigDecimal value = session.stake.amount().multiply(BigDecimal.valueOf(now)).setScale(8, RoundingMode.DOWN);
        session.menu.set(16, Menu.item(Material.EMERALD, this.casino.text(player, "mines-cashout", "%amount%", currency.format(currency.scale(value)),
                "%mult%", mult(now)), List.of(this.casino.text(player, "mines-next", "%mult%", mult(next)))),
                click -> this.plugin.tasks().player(click.player(), () -> this.finish(click.player(), session, true)));
        session.menu.set(25, Menu.item(Material.TNT, this.casino.text(player, "mines-count", "%mines%", String.valueOf(session.mines)),
                List.of(this.casino.text(player, "casino-bet-current", "%amount%", currency.format(session.stake.amount())))), null);
    }

    private void pick(Player player, Session session, int cell) {
        if (session.over || session.opened.contains(cell)) {
            return;
        }
        if (session.bombs.contains(cell)) {
            session.over = true;
            this.sessions.remove(player.getUniqueId(), session);
            this.lose(session.stake, false);
            this.plugin.tasks().player(player, () -> {
                this.reveal(player, session);
                try {
                    player.playSound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.6f, 1f);
                } catch (Throwable ignored) {
                    // нет звука / no sound
                }
            });
            return;
        }
        session.opened.add(cell);
        this.plugin.tasks().player(player, () -> {
            session.menu.set(slot(cell), Menu.item(Material.LIME_STAINED_GLASS_PANE, this.casino.text(player, "mines-safe"), List.of()), null);
            this.refreshSide(player, session);
            try {
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.5f, 1.2f + session.opened.size() * 0.03f);
            } catch (Throwable ignored) {
                // нет звука / no sound
            }
            if (session.opened.size() >= 25 - session.mines) {
                this.finish(player, session, true);
            }
        });
    }

    private void reveal(Player player, Session session) {
        for (int cell = 0; cell < 25; cell++) {
            if (session.bombs.contains(cell)) {
                session.menu.set(slot(cell), Menu.item(Material.TNT, this.casino.text(player, "mines-boom"), List.of()), null);
            }
        }
        session.menu.set(16, Menu.item(Material.BARRIER, this.casino.text(player, "mines-lost"), List.of()), null);
        session.menu.set(25, Menu.item(Material.GRAY_STAINED_GLASS_PANE, " ", List.of()), null);
        this.endButtons(player, session.menu, 34, 43);
    }

    /** Забрать выигрыш (без открытых клеток — вернуть ставку). / Cash out (no picks — refund). */
    void finish(Player player, Session session, boolean show) {
        if (session.over) {
            return;
        }
        session.over = true;
        this.sessions.remove(session.stake.uuid(), session);
        if (session.opened.isEmpty()) {
            this.refund(session.stake, false);
            return;
        }
        double multiplier = this.multiplier(session.mines, session.opened.size());
        this.win(session.stake, session.stake.amount().multiply(BigDecimal.valueOf(multiplier)), false);
        if (show && player != null && player.isOnline()) {
            this.reveal(player, session);
            session.menu.set(16, Menu.item(Material.EMERALD_BLOCK, this.casino.text(player, "mines-won", "%mult%", mult(multiplier)), List.of()), null);
        }
    }

    @Override
    void shutdown() {
        for (Session session : List.copyOf(this.sessions.values())) {
            this.finish(null, session, false);
        }
    }

    // ------------------------------------------------------------------ setup menu

    @Override
    void open(Player player) {
        Session running = this.sessions.get(player.getUniqueId());
        if (running != null) {
            this.board(player, running);
            return;
        }
        Currency currency = this.currency();
        List<BigDecimal> bets = this.quickBets();
        BigDecimal amount = this.chosenBet.getOrDefault(player.getUniqueId(), bets.get(0));
        int mines = this.chosenMines.getOrDefault(player.getUniqueId(), Math.max(1, Math.min(24, this.cfg.getInt("default-mines", 3))));
        Menu menu = new Menu(3, this.casino.text(player, "mines-setup-title"));
        Casino.ItemStackFill.fill(menu, 3);
        menu.set(11, Menu.item(Material.GOLD_INGOT, this.casino.text(player, "casino-bet-current", "%amount%", currency.format(amount)),
                List.of(this.casino.text(player, "casino-bet-change"))), click -> this.plugin.tasks().player(click.player(), () -> {
                    int index = bets.indexOf(this.chosenBet.getOrDefault(click.player().getUniqueId(), bets.get(0)));
                    this.chosenBet.put(click.player().getUniqueId(), bets.get(Math.floorMod(index + (click.right() ? -1 : 1), bets.size())));
                    this.open(click.player());
                }));
        menu.set(13, Menu.item(Material.TNT, this.casino.text(player, "mines-count", "%mines%", String.valueOf(mines)),
                List.of(this.casino.text(player, "mines-count-hint"), this.casino.text(player, "mines-next", "%mult%", mult(this.multiplier(mines, 1))))),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    int now = this.chosenMines.getOrDefault(click.player().getUniqueId(), mines);
                    this.chosenMines.put(click.player().getUniqueId(), Math.max(1, Math.min(24, now + (click.right() ? -1 : 1) * (click.shift() ? 5 : 1))));
                    this.open(click.player());
                }));
        menu.set(15, Menu.item(Material.LIME_CONCRETE, this.casino.text(player, "casino-play"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    click.player().closeInventory();
                    this.start(click.player(), this.chosenBet.getOrDefault(click.player().getUniqueId(), bets.get(0)),
                            this.chosenMines.getOrDefault(click.player().getUniqueId(), mines));
                }));
        menu.set(18, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        menu.open(player);
    }

    @Override
    List<BaseCommand> commands() {
        CasinoMines game = this;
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
                BigDecimal amount = Money.parse(args[0]);
                if (amount == null) {
                    this.send(sender, "mines-help", "%label%", label);
                    return;
                }
                int mines = args.length > 1 ? (int) Feature.number(args[1], 3) : game.cfg.getInt("default-mines", 3);
                game.start(player, amount, mines);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("100", "1000") : args.length == 2 ? List.of("1", "3", "5", "10", "24") : List.of();
            }
        });
    }
}

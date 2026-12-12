package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Башня: 5 этажей, на каждом одна плитка из N — ловушка. Каждый этаж увеличивает выигрыш, забрать можно на любом этаже.
 * Режимы: easy — 4 плитки, medium — 3, hard — 2.
 * Tower: 5 floors, one tile out of N on each is a trap. Every floor raises the prize; cash out on any floor.
 */
final class CasinoTower extends CasinoGame {
    static final int FLOORS = 5;
    private final SecureRandom random = new SecureRandom();
    final Map<UUID, Session> sessions = new ConcurrentHashMap<>();
    private final Map<UUID, BigDecimal> chosenBet = new ConcurrentHashMap<>();
    private final Map<UUID, String> chosenMode = new ConcurrentHashMap<>();

    static final class Session {
        final Stake stake;
        final int tiles;
        final int[] traps = new int[FLOORS];
        volatile int floor;
        volatile boolean over;
        Menu menu;

        Session(Stake stake, int tiles) {
            this.stake = stake;
            this.tiles = tiles;
        }
    }

    CasinoTower(Casino casino) {
        super(casino, "tower");
    }

    @Override
    boolean house() {
        return true;
    }

    @Override
    Material icon() {
        return Material.LADDER;
    }

    static int tilesOf(String mode) {
        return switch (mode == null ? "" : mode.toLowerCase(java.util.Locale.ROOT)) {
            case "easy" -> 4;
            case "hard" -> 2;
            default -> 3;
        };
    }

    /** Честный множитель после k этажей. / The fair multiplier after k floors. */
    static double fair(int tiles, int floors) {
        return Math.pow(tiles / (double) (tiles - 1), floors);
    }

    double multiplier(int tiles, int floors) {
        return floors == 0 ? 1 : Math.floor(this.withEdge(fair(tiles, floors)) * 100) / 100.0;
    }

    void start(Player player, BigDecimal amount, String mode) {
        if (this.sessions.containsKey(player.getUniqueId())) {
            this.casino.say(player, "casino-busy");
            return;
        }
        int tiles = tilesOf(mode);
        this.bet(player, amount, stake -> {
            Session session = new Session(stake, tiles);
            for (int i = 0; i < FLOORS; i++) {
                session.traps[i] = this.random.nextInt(tiles);
            }
            this.sessions.put(player.getUniqueId(), session);
            this.board(player, session);
        });
    }

    /** Ячейка плитки: этаж 0 — нижний ряд. / A tile slot: floor 0 is the bottom row. */
    static int slot(int floor, int tile, int tiles) {
        int row = FLOORS - 1 - floor;
        int start = 4 - tiles + 1;
        return row * 9 + start + tile * 2 - (tiles == 4 ? 1 : 0);
    }

    private void board(Player player, Session session) {
        Menu menu = new Menu(FLOORS, this.casino.text(player, "tower-title"));
        session.menu = menu;
        this.draw(player, session);
        menu.onClose(closer -> this.plugin.tasks().player(closer, () -> {
            if (!session.over && session.menu == menu) {
                this.finish(closer, session, false);
            }
        }));
        menu.open(player);
    }

    private void draw(Player player, Session session) {
        Currency currency = session.stake.currency();
        for (int floor = 0; floor < FLOORS; floor++) {
            double floorMult = this.multiplier(session.tiles, floor + 1);
            for (int tile = 0; tile < session.tiles; tile++) {
                int f = floor;
                int t = tile;
                Material material;
                String name;
                if (floor < session.floor) {
                    material = tile == session.traps[floor] ? Material.GRAY_STAINED_GLASS_PANE : Material.LIME_STAINED_GLASS_PANE;
                    name = this.casino.text(player, "tower-passed");
                } else if (floor == session.floor && !session.over) {
                    material = Material.YELLOW_STAINED_GLASS_PANE;
                    name = this.casino.text(player, "tower-tile", "%mult%", mult(floorMult));
                } else {
                    material = Material.LIGHT_GRAY_STAINED_GLASS_PANE;
                    name = this.casino.text(player, "tower-floor", "%floor%", String.valueOf(floor + 1), "%mult%", mult(floorMult));
                }
                session.menu.set(slot(floor, tile, session.tiles), Menu.item(material, name, List.of()),
                        click -> this.climb(click.player(), session, f, t));
            }
        }
        double now = this.multiplier(session.tiles, session.floor);
        BigDecimal value = session.stake.amount().multiply(BigDecimal.valueOf(now)).setScale(8, RoundingMode.DOWN);
        session.menu.set(8, Menu.item(Material.EMERALD, this.casino.text(player, "mines-cashout", "%amount%", currency.format(currency.scale(value)),
                "%mult%", mult(now)), List.of()), click -> this.plugin.tasks().player(click.player(), () -> this.finish(click.player(), session, true)));
    }

    private void climb(Player player, Session session, int floor, int tile) {
        if (session.over || floor != session.floor) {
            return;
        }
        if (tile == session.traps[floor]) {
            session.over = true;
            this.sessions.remove(player.getUniqueId(), session);
            this.lose(session.stake, false);
            this.plugin.tasks().player(player, () -> {
                for (int f = 0; f < FLOORS; f++) {
                    session.menu.set(slot(f, session.traps[f], session.tiles), Menu.item(Material.MAGMA_BLOCK, this.casino.text(player, "tower-trap"), List.of()), null);
                }
                session.menu.set(8, Menu.item(Material.BARRIER, this.casino.text(player, "mines-lost"), List.of()), null);
                this.endButtons(player, session.menu, 44, 35);
                try {
                    player.playSound(player.getLocation(), Sound.ENTITY_BLAZE_HURT, 0.6f, 0.8f);
                } catch (Throwable ignored) {
                    // нет звука / no sound
                }
            });
            return;
        }
        session.floor++;
        this.plugin.tasks().player(player, () -> {
            try {
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.5f, 1.0f + session.floor * 0.15f);
            } catch (Throwable ignored) {
                // нет звука / no sound
            }
            if (session.floor >= FLOORS) {
                this.finish(player, session, true);
            } else {
                this.draw(player, session);
            }
        });
    }

    void finish(Player player, Session session, boolean show) {
        if (session.over) {
            return;
        }
        session.over = true;
        this.sessions.remove(session.stake.uuid(), session);
        if (session.floor == 0) {
            this.refund(session.stake, false);
            return;
        }
        double multiplier = this.multiplier(session.tiles, session.floor);
        this.win(session.stake, session.stake.amount().multiply(BigDecimal.valueOf(multiplier)), false);
        if (show && player != null && player.isOnline()) {
            session.menu.set(8, Menu.item(Material.EMERALD_BLOCK, this.casino.text(player, "mines-won", "%mult%", mult(multiplier)), List.of()), null);
            this.endButtons(player, session.menu, 44, 35);
        }
    }

    @Override
    void shutdown() {
        for (Session session : List.copyOf(this.sessions.values())) {
            this.finish(null, session, false);
        }
    }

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
        String mode = this.chosenMode.getOrDefault(player.getUniqueId(), this.cfg.getString("default-mode", "medium"));
        Menu menu = new Menu(3, this.casino.text(player, "tower-setup-title"));
        Casino.ItemStackFill.fill(menu, 3);
        menu.set(11, Menu.item(Material.GOLD_INGOT, this.casino.text(player, "casino-bet-current", "%amount%", currency.format(amount)),
                List.of(this.casino.text(player, "casino-bet-change"))), click -> this.plugin.tasks().player(click.player(), () -> {
                    int index = bets.indexOf(this.chosenBet.getOrDefault(click.player().getUniqueId(), bets.get(0)));
                    this.chosenBet.put(click.player().getUniqueId(), bets.get(Math.floorMod(index + (click.right() ? -1 : 1), bets.size())));
                    this.open(click.player());
                }));
        List<String> modes = List.of("easy", "medium", "hard");
        int tiles = tilesOf(mode);
        menu.set(13, Menu.item(Material.LADDER, this.casino.text(player, "tower-mode-" + mode),
                List.of(this.casino.text(player, "tower-mode-hint", "%tiles%", String.valueOf(tiles), "%top%", mult(this.multiplier(tiles, FLOORS))))),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    int index = modes.indexOf(this.chosenMode.getOrDefault(click.player().getUniqueId(), mode));
                    this.chosenMode.put(click.player().getUniqueId(), modes.get(Math.floorMod(index + 1, modes.size())));
                    this.open(click.player());
                }));
        menu.set(15, Menu.item(Material.LIME_CONCRETE, this.casino.text(player, "casino-play"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    click.player().closeInventory();
                    this.start(click.player(), this.chosenBet.getOrDefault(click.player().getUniqueId(), bets.get(0)),
                            this.chosenMode.getOrDefault(click.player().getUniqueId(), mode));
                }));
        menu.set(18, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        menu.open(player);
    }

    @Override
    List<BaseCommand> commands() {
        CasinoTower game = this;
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
                    this.send(sender, "tower-help", "%label%", label);
                    return;
                }
                game.start(player, amount, args.length > 1 ? args[1] : game.cfg.getString("default-mode", "medium"));
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("100", "1000") : args.length == 2 ? List.of("easy", "medium", "hard") : List.of();
            }
        });
    }
}

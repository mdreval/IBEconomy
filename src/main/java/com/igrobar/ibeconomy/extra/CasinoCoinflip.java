package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Монетка 2.0: доска открытых ставок (любой может принять), вызов конкретного игрока, анимация броска.
 * Coinflip 2.0: a board of open bets (anyone may take one), a challenge to a given player, a flip animation.
 */
final class CasinoCoinflip extends CasinoGame {
    private final SecureRandom random = new SecureRandom();
    /** Открытые ставки и вызовы. / Open bets and challenges. */
    final Map<UUID, Open> open = new ConcurrentHashMap<>();
    /** Сторона, которую выбрал игрок в меню. / The side a player picked in the menu. */
    private final Map<UUID, Boolean> sideChoice = new ConcurrentHashMap<>();

    /** heads — орёл; target — кого вызвали (null — открытая ставка). / heads; target — who was challenged (null — public). */
    record Open(UUID id, Stake stake, boolean heads, UUID target, long expires) {
    }

    CasinoCoinflip(Casino casino) {
        super(casino, "coinflip");
    }

    @Override
    boolean house() {
        return false;
    }

    @Override
    Material icon() {
        return Material.GOLD_NUGGET;
    }

    @Override
    boolean allowed(CommandSender sender) {
        return sender.hasPermission(this.permission()) || sender.hasPermission("ibeconomy.coinflip");
    }

    @Override
    void open(Player player) {
        this.board(player);
    }

    // ------------------------------------------------------------------ lifecycle

    @Override
    void minute() {
        long now = System.currentTimeMillis();
        for (Open bet : List.copyOf(this.open.values())) {
            if (bet.expires() <= now && this.open.remove(bet.id(), bet)) {
                this.refund(bet.stake(), true);
                Player owner = Bukkit.getPlayer(bet.stake().uuid());
                if (owner != null) {
                    this.plugin.tasks().player(owner, () -> this.casino.say(owner, "coinflip-expired",
                            "%amount%", bet.stake().currency().format(bet.stake().amount())));
                }
            }
        }
    }

    @Override
    void shutdown() {
        for (Open bet : List.copyOf(this.open.values())) {
            if (this.open.remove(bet.id(), bet)) {
                this.casino.accountsOf().deposit(bet.stake().uuid(), bet.stake().currency(), bet.stake().group(), bet.stake().amount(),
                        com.igrobar.ibeconomy.account.TxType.CASINO_REFUND, "casino", null, "coinflip refund");
            }
        }
    }

    int openOf(UUID uuid) {
        int count = 0;
        for (Open bet : this.open.values()) {
            if (bet.stake().uuid().equals(uuid)) {
                count++;
            }
        }
        return count;
    }

    // ------------------------------------------------------------------ create, join, cancel

    void create(Player player, BigDecimal amount, boolean heads, Player target) {
        int maxOpen = Math.max(1, this.cfg.getInt("max-open", 3));
        if (this.openOf(player.getUniqueId()) >= maxOpen) {
            this.casino.say(player, "cf-max-open", "%max%", String.valueOf(maxOpen));
            return;
        }
        if (target != null) {
            if (target.equals(player)) {
                this.casino.say(player, "player-not-found", "%player%", target.getName());
                return;
            }
            if ("1".equals(this.casino.dataOf(target.getUniqueId(), "casino_cf_ignore"))) {
                this.casino.say(player, "cf-ignoring", "%player%", target.getName());
                return;
            }
            if (!this.group(target.getUniqueId()).equals(this.group(player.getUniqueId()))) {
                this.casino.say(player, "coinflip-other-map", "%player%", target.getName());
                return;
            }
            if (this.casino.alts(player.getUniqueId(), target.getUniqueId())) {
                this.casino.say(player, "casino-alt");
                return;
            }
        }
        this.bet(player, amount, stake -> {
            long life = target == null ? Math.max(1, this.cfg.getLong("expire-minutes", 10)) * 60_000L
                    : Math.max(10, this.cfg.getLong("expire-seconds", 60)) * 1000L;
            Open bet = new Open(UUID.randomUUID(), stake, heads, target == null ? null : target.getUniqueId(), System.currentTimeMillis() + life);
            this.open.put(bet.id(), bet);
            String formatted = stake.currency().format(stake.amount());
            if (target == null) {
                this.casino.say(player, "cf-created", "%amount%", formatted, "%side%", this.side(player, heads));
                BigDecimal loud = this.money("broadcast-bet", "10000");
                if (loud.signum() > 0 && stake.amount().compareTo(loud) >= 0) {
                    this.casino.broadcast("cf-broadcast", "%player%", player.getName(), "%amount%", formatted);
                }
                return;
            }
            this.casino.say(player, "coinflip-sent", "%player%", target.getName(), "%amount%", formatted);
            String label = this.commandName();
            this.plugin.tasks().player(target, () -> {
                this.casino.say(target, "coinflip-received", "%player%", player.getName(), "%amount%", formatted,
                        "%seconds%", String.valueOf(life / 1000));
                TextComponent accept = new TextComponent(TextComponent.fromLegacyText(this.casino.text(target, "coinflip-button-accept")));
                accept.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " accept " + player.getName()));
                TextComponent deny = new TextComponent(TextComponent.fromLegacyText(this.casino.text(target, "coinflip-button-deny")));
                deny.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " deny " + player.getName()));
                target.spigot().sendMessage(accept, new TextComponent("  "), deny);
            });
        });
    }

    /** Принять ставку. / Take a bet. */
    void join(Player player, UUID betId) {
        Open bet = this.open.get(betId);
        if (bet == null) {
            this.casino.say(player, "cf-gone");
            return;
        }
        if (bet.stake().uuid().equals(player.getUniqueId())) {
            this.cancel(player, betId);
            return;
        }
        if (bet.target() != null && !bet.target().equals(player.getUniqueId())) {
            this.casino.say(player, "cf-gone");
            return;
        }
        if (!this.group(player.getUniqueId()).equals(bet.stake().group())) {
            this.casino.say(player, "coinflip-other-map", "%player%", bet.stake().name());
            return;
        }
        if (this.casino.alts(player.getUniqueId(), bet.stake().uuid())) {
            this.casino.say(player, "casino-alt");
            return;
        }
        if (!this.open.remove(betId, bet)) {
            this.casino.say(player, "cf-gone");
            return;
        }
        this.bet(player, bet.stake().amount(), stake -> this.flip(bet, stake), () -> this.open.put(bet.id(), bet));
    }

    void cancel(Player player, UUID betId) {
        Open bet = betId == null ? null : this.open.get(betId);
        int count = 0;
        for (Open candidate : List.copyOf(this.open.values())) {
            if (candidate.stake().uuid().equals(player.getUniqueId()) && (bet == null || candidate.equals(bet)) && this.open.remove(candidate.id(), candidate)) {
                this.refund(candidate.stake(), true);
                count++;
            }
        }
        this.casino.say(player, "cf-cancelled", "%count%", String.valueOf(count));
    }

    /** Бросок: победитель получает банк минус налог, затем анимация у обоих. / The flip, then the animation for both. */
    private void flip(Open bet, Stake joiner) {
        boolean coinHeads = this.random.nextBoolean();
        boolean creatorWins = coinHeads == bet.heads();
        Stake winner = creatorWins ? bet.stake() : joiner;
        Stake loser = creatorWins ? joiner : bet.stake();
        BigDecimal pot = bet.stake().amount().add(joiner.amount());
        BigDecimal prize = this.taxPot(winner.currency(), winner.group(), pot);
        this.win(winner, prize, true);
        this.lose(loser, true);
        String prizeText = winner.currency().format(prize);
        BigDecimal loud = this.money("broadcast-bet", "10000");
        if (loud.signum() > 0 && bet.stake().amount().compareTo(loud) >= 0) {
            this.casino.broadcast("cf-broadcast-result", "%winner%", winner.name(), "%loser%", loser.name(), "%amount%", prizeText);
        }
        for (Stake side : List.of(bet.stake(), joiner)) {
            Player viewer = Bukkit.getPlayer(side.uuid());
            if (viewer == null) {
                continue;
            }
            this.plugin.tasks().player(viewer, () -> this.animate(viewer, bet.stake(), joiner, winner, () -> {
                if (side == winner) {
                    this.casino.say(viewer, "coinflip-won", "%player%", loser.name(), "%amount%", prizeText);
                } else {
                    this.casino.say(viewer, "coinflip-lost", "%player%", winner.name(), "%amount%", side.currency().format(side.amount()));
                }
            }));
        }
    }

    /** Монета крутится между головами двух игроков и останавливается на победителе. / The coin spins between two heads. */
    private void animate(Player viewer, Stake first, Stake second, Stake winner, Runnable done) {
        Menu menu = new Menu(3, this.casino.text(viewer, "cf-flip-title"));
        Casino.ItemStackFill.fill(menu, 3);
        var a = Menu.head(first.uuid(), Casino.colorize("&e" + first.name()), List.of());
        var b = Menu.head(second.uuid(), Casino.colorize("&b" + second.name()), List.of());
        menu.set(11, a, null);
        menu.set(15, b, null);
        menu.open(viewer);
        int frames = 16;
        long delay = 0;
        for (int i = 0; i < frames; i++) {
            boolean last = i == frames - 1;
            boolean showFirst = last ? winner == first : i % 2 == 0;
            delay += 2 + i / 3;
            this.plugin.tasks().playerLater(viewer, () -> {
                if (!viewer.isOnline()) {
                    return;
                }
                menu.set(13, Menu.head((showFirst ? first : second).uuid(), Casino.colorize(showFirst ? "&e" + first.name() : "&b" + second.name()),
                        List.of()), null);
                try {
                    viewer.playSound(viewer.getLocation(), last ? Sound.ENTITY_PLAYER_LEVELUP : Sound.BLOCK_NOTE_BLOCK_HAT, 0.6f, last ? 1.2f : 1.6f);
                } catch (Throwable ignored) {
                    // звук не найден / no such sound
                }
                if (last) {
                    var gold = Menu.item(Material.YELLOW_STAINED_GLASS_PANE, " ", List.of());
                    for (int slot : new int[] {3, 4, 5, 12, 14, 21, 22, 23}) {
                        menu.set(slot, gold, null);
                    }
                    this.endButtons(viewer, menu, 18, 26);
                    done.run();
                }
            }, delay);
        }
    }

    String side(CommandSender viewer, boolean heads) {
        return this.casino.text(viewer, heads ? "cf-side-heads" : "cf-side-tails");
    }

    // ------------------------------------------------------------------ board

    void board(Player player) {
        Menu menu = new Menu(6, this.casino.text(player, "cf-board-title"));
        List<Open> bets = new ArrayList<>();
        for (Open bet : this.open.values()) {
            if (bet.target() == null || bet.target().equals(player.getUniqueId()) || bet.stake().uuid().equals(player.getUniqueId())) {
                bets.add(bet);
            }
        }
        bets.sort(Comparator.comparing((Open o) -> o.stake().amount()).reversed());
        long now = System.currentTimeMillis();
        int slot = 0;
        for (Open bet : bets) {
            if (slot >= 45) {
                break;
            }
            boolean own = bet.stake().uuid().equals(player.getUniqueId());
            List<String> lore = new ArrayList<>();
            for (String line : this.casino.text(player, "cf-bet-lore", "%amount%", bet.stake().currency().format(bet.stake().amount()),
                    "%side%", this.side(player, bet.heads()), "%left%", Feature.duration(bet.expires() - now)).split("\n")) {
                lore.add(line);
            }
            lore.add(this.casino.text(player, own ? "cf-own-click" : "cf-join-click"));
            UUID id = bet.id();
            menu.set(slot++, Menu.head(bet.stake().uuid(), this.casino.text(player, "cf-bet-name", "%player%", bet.stake().name()), lore),
                    click -> this.plugin.tasks().player(click.player(), () -> {
                        click.player().closeInventory();
                        this.join(click.player(), id);
                    }));
        }
        if (bets.isEmpty()) {
            menu.set(22, Menu.item(Material.PAPER, this.casino.text(player, "cf-empty"), List.of()), null);
        }
        var glass = Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of());
        for (int i = 45; i < 54; i++) {
            menu.set(i, glass, null);
        }
        boolean heads = this.sideChoice.getOrDefault(player.getUniqueId(), true);
        Currency currency = this.currency();
        menu.set(45, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        int s = 46;
        for (BigDecimal amount : this.quickBets()) {
            if (s > 49) {
                break;
            }
            menu.set(s++, Menu.item(Material.GOLD_INGOT, this.casino.text(player, "cf-create", "%amount%", currency.format(amount)),
                    List.of(this.casino.text(player, "cf-create-lore", "%side%", this.side(player, heads)))),
                    click -> this.plugin.tasks().player(click.player(), () -> {
                        click.player().closeInventory();
                        this.create(click.player(), amount, this.sideChoice.getOrDefault(click.player().getUniqueId(), true), null);
                    }));
        }
        menu.set(50, Menu.item(Material.NAME_TAG, this.casino.text(player, "casino-bet-custom"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    click.player().closeInventory();
                    this.askAmount(click.player(), amount -> this.create(click.player(), amount,
                            this.sideChoice.getOrDefault(click.player().getUniqueId(), true), null));
                }));
        menu.set(51, Menu.item(heads ? Material.SUNFLOWER : Material.FLOWER_POT, this.casino.text(player, "cf-side-button",
                "%side%", this.side(player, heads)), List.of(this.casino.text(player, "cf-side-hint"))),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    this.sideChoice.put(click.player().getUniqueId(), !this.sideChoice.getOrDefault(click.player().getUniqueId(), true));
                    this.board(click.player());
                }));
        menu.set(52, Menu.item(Material.BARRIER, this.casino.text(player, "cf-cancel-all"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    click.player().closeInventory();
                    this.cancel(click.player(), null);
                }));
        menu.set(53, Menu.item(Material.CLOCK, this.casino.text(player, "cf-refresh"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.board(click.player())));
        menu.open(player);
    }

    // ------------------------------------------------------------------ commands

    @Override
    List<BaseCommand> commands() {
        CasinoCoinflip game = this;
        return List.of(new BaseCommand(this.plugin, this.commandName(), this.commandAliases(List.of("cf")), null) {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (!game.enabled()) {
                    this.send(sender, "casino-game-off", "%game%", game.name(sender));
                    return;
                }
                if (!game.allowed(player)) {
                    this.send(sender, "no-permission");
                    return;
                }
                if (args.length == 0) {
                    game.board(player);
                    return;
                }
                String action = lower(args[0]);
                switch (action) {
                    case "accept", "deny" -> {
                        if (args.length < 2) {
                            this.send(sender, "usage-coinflip", "%label%", label);
                            return;
                        }
                        Open found = null;
                        for (Open bet : game.open.values()) {
                            if (player.getUniqueId().equals(bet.target()) && bet.stake().name().equalsIgnoreCase(args[1])) {
                                found = bet;
                            }
                        }
                        if (found == null) {
                            this.send(sender, "coinflip-none", "%player%", args[1]);
                            return;
                        }
                        if (action.equals("deny")) {
                            if (game.open.remove(found.id(), found)) {
                                game.refund(found.stake(), true);
                                this.send(sender, "coinflip-you-denied", "%player%", found.stake().name());
                                game.casino.broadcastTo(found.stake().uuid(), "coinflip-denied", "%amount%",
                                        found.stake().currency().format(found.stake().amount()));
                            }
                            return;
                        }
                        game.join(player, found.id());
                    }
                    case "cancel" -> game.cancel(player, null);
                    case "toggle" -> {
                        UUID uuid = player.getUniqueId();
                        game.plugin.tasks().async(() -> {
                            boolean ignoring = "1".equals(game.casino.dataOf(uuid, "casino_cf_ignore"));
                            game.casino.dataSet(uuid, "casino_cf_ignore", ignoring ? null : "1");
                            game.plugin.tasks().player(player, () -> this.send(player, ignoring ? "cf-toggle-on" : "cf-toggle-off"));
                        });
                    }
                    case "stats" -> game.casino.showStats(player, args.length > 1 ? args[1] : null);
                    default -> {
                        // /cf <сумма> [heads|tails] или /cf <игрок> <сумма> [heads|tails]
                        BigDecimal amount = Money.parse(args[0]);
                        if (amount != null) {
                            game.create(player, amount, args.length < 2 || !isTails(args[1]), null);
                            return;
                        }
                        Player target = Bukkit.getPlayerExact(args[0]);
                        if (target == null || args.length < 2) {
                            this.send(sender, target == null ? "player-not-found" : "usage-coinflip", "%player%", args[0], "%label%", label);
                            return;
                        }
                        BigDecimal bet = Money.parse(args[1]);
                        if (bet == null) {
                            this.send(sender, "invalid-amount", "%input%", args[1]);
                            return;
                        }
                        game.create(player, bet, args.length < 3 || !isTails(args[2]), target);
                    }
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    List<String> out = new ArrayList<>(List.of("1000", "accept", "deny", "cancel", "toggle", "stats"));
                    out.addAll(players());
                    return out;
                }
                if (args.length == 2) {
                    return Money.parse(args[0]) != null ? List.of("heads", "tails") : List.of("100", "1000", "10000");
                }
                return args.length == 3 ? List.of("heads", "tails") : List.of();
            }
        });
    }

    static boolean isTails(String text) {
        String lower = lower(text);
        return lower.startsWith("t") || lower.startsWith("р") || lower.equals("решка");
    }

    static String lower(String text) {
        return text == null ? "" : text.toLowerCase(java.util.Locale.ROOT);
    }

    // ------------------------------------------------------------------ placeholders

    @Override
    String placeholder(OfflinePlayer player, String params) {
        String base = Feature.unstyled(params);
        if (base.equals("coinflip_open")) {
            int count = 0;
            for (Open bet : this.open.values()) {
                if (bet.target() == null) {
                    count++;
                }
            }
            return String.valueOf(count);
        }
        if (base.equals("coinflip_biggest")) {
            BigDecimal max = BigDecimal.ZERO;
            for (Open bet : this.open.values()) {
                if (bet.target() == null && bet.stake().amount().compareTo(max) > 0) {
                    max = bet.stake().amount();
                }
            }
            return Feature.style(this.currency(), max, params);
        }
        return null;
    }
}

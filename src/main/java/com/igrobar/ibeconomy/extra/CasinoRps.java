package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Камень-ножницы-бумага на ставку: вызов, оба выбирают в меню, ничья — ставки возвращаются.
 * Rock-paper-scissors for a bet: a challenge, both pick in a menu, a tie — both bets come back.
 */
final class CasinoRps extends CasinoGame {
    private final SecureRandom random = new SecureRandom();
    /** Вызовы: id → вызов. / Challenges. */
    private final Map<UUID, Duel> duels = new ConcurrentHashMap<>();

    static final int ROCK = 0;
    static final int PAPER = 1;
    static final int SCISSORS = 2;

    static final class Duel {
        final UUID id = UUID.randomUUID();
        final Stake first;
        final UUID target;
        final String targetName;
        final long expires;
        volatile Stake second;
        volatile int firstPick = -1;
        volatile int secondPick = -1;
        volatile boolean done;

        Duel(Stake first, UUID target, String targetName, long expires) {
            this.first = first;
            this.target = target;
            this.targetName = targetName;
            this.expires = expires;
        }
    }

    CasinoRps(Casino casino) {
        super(casino, "rps");
    }

    @Override
    boolean house() {
        return false;
    }

    @Override
    Material icon() {
        return Material.SHEARS;
    }

    /** Меню: головы игроков этой карты → ставка → вызов. / Menu: heads of players on this map → bet → challenge. */
    @Override
    void open(Player player) {
        Menu menu = new Menu(6, this.casino.text(player, "rps-pick-title"));
        String group = this.group(player.getUniqueId());
        int slot = 0;
        for (Player other : Bukkit.getOnlinePlayers()) {
            if (slot >= 45) {
                break;
            }
            if (other.equals(player) || !this.group(other.getUniqueId()).equals(group)) {
                continue;
            }
            Player target = other;
            menu.set(slot++, Menu.head(other.getUniqueId(), Casino.colorize("&e" + other.getName()), List.of(this.casino.text(player, "rps-pick-hint"))),
                    click -> this.plugin.tasks().player(click.player(), () -> this.amountMenu(click.player(), target)));
        }
        if (slot == 0) {
            menu.set(22, Menu.item(Material.BARRIER, this.casino.text(player, "rps-nobody"), List.of()), null);
        }
        var glass = Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of());
        for (int i = 45; i < 54; i++) {
            menu.set(i, glass, null);
        }
        menu.set(45, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        if (!this.plugin.extras().windows().on()) {
            menu.set(49, Menu.item(Material.WRITABLE_BOOK, this.casino.text(player, "rps-chat"), List.of(this.casino.text(player, "rps-help",
                    "%label%", this.commandName()))), click -> this.plugin.tasks().player(click.player(), () -> {
                        click.player().closeInventory();
                        this.suggest(click.player());
                    }));
        }
        menu.open(player);
    }

    /** Кликабельная строка: нажал — команда появилась в строке чата. / A clickable line that puts the command into the chat box. */
    void suggest(Player player) {
        String label = this.commandName();
        TextComponent line = new TextComponent(TextComponent.fromLegacyText(this.casino.text(player, "rps-chat-line", "%label%", label)));
        line.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/" + label + " "));
        try {
            line.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                    new net.md_5.bungee.api.chat.hover.content.Text("/" + label + " <player> <amount>")));
        } catch (Throwable ignored) {
            // старый API без подсказки / an old API without hover
        }
        player.spigot().sendMessage(line);
    }

    private void amountMenu(Player player, Player target) {
        var currency = this.currency();
        Menu menu = new Menu(3, this.casino.text(player, "rps-amount-title", "%player%", target.getName()));
        Casino.ItemStackFill.fill(menu, 3);
        menu.set(4, Menu.head(target.getUniqueId(), Casino.colorize("&e" + target.getName()), List.of()), null);
        int slot = 10;
        for (BigDecimal amount : this.quickBets()) {
            if (slot > 13) {
                break;
            }
            menu.set(slot++, Menu.item(Material.GOLD_INGOT, this.casino.text(player, "casino-bet-button", "%amount%", currency.format(amount)), List.of()),
                    click -> this.plugin.tasks().player(click.player(), () -> {
                        click.player().closeInventory();
                        this.challenge(click.player(), target, amount);
                    }));
        }
        menu.set(15, Menu.item(Material.NAME_TAG, this.casino.text(player, "casino-bet-custom"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> {
                    click.player().closeInventory();
                    this.askAmount(click.player(), amount -> this.challenge(click.player(), target, amount));
                }));
        menu.set(18, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.open(click.player())));
        menu.open(player);
    }

    /** 1 — победил первый, -1 — второй, 0 — ничья. / 1 — the first wins, -1 — the second, 0 — a tie. */
    static int beats(int first, int second) {
        if (first == second) {
            return 0;
        }
        return (first == ROCK && second == SCISSORS) || (first == PAPER && second == ROCK) || (first == SCISSORS && second == PAPER) ? 1 : -1;
    }

    @Override
    void minute() {
        long now = System.currentTimeMillis();
        for (Duel duel : List.copyOf(this.duels.values())) {
            if (duel.second == null && duel.expires <= now && this.duels.remove(duel.id, duel)) {
                this.refund(duel.first, false);
            }
        }
    }

    @Override
    void shutdown() {
        for (Duel duel : List.copyOf(this.duels.values())) {
            if (this.duels.remove(duel.id, duel)) {
                for (Stake stake : new Stake[] {duel.first, duel.second}) {
                    if (stake != null) {
                        this.casino.accountsOf().deposit(stake.uuid(), stake.currency(), stake.group(), stake.amount(), TxType.CASINO_REFUND,
                                "casino", null, "rps refund");
                    }
                }
            }
        }
    }

    void challenge(Player player, Player target, BigDecimal amount) {
        if (target.equals(player) || !target.isOnline()) {
            this.casino.say(player, "player-not-found", "%player%", target.getName());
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
        for (Duel duel : this.duels.values()) {
            if (duel.first.uuid().equals(player.getUniqueId()) && duel.target.equals(target.getUniqueId())) {
                this.casino.say(player, "coinflip-already", "%player%", target.getName());
                return;
            }
        }
        this.bet(player, amount, stake -> {
            long seconds = Math.max(10, this.cfg.getLong("expire-seconds", 60));
            Duel duel = new Duel(stake, target.getUniqueId(), target.getName(), System.currentTimeMillis() + seconds * 1000L);
            this.duels.put(duel.id, duel);
            String formatted = stake.currency().format(stake.amount());
            this.casino.say(player, "rps-sent", "%player%", target.getName(), "%amount%", formatted);
            String label = this.commandName();
            this.plugin.tasks().player(target, () -> {
                this.casino.say(target, "rps-received", "%player%", player.getName(), "%amount%", formatted, "%seconds%", String.valueOf(seconds));
                TextComponent accept = new TextComponent(TextComponent.fromLegacyText(this.casino.text(target, "coinflip-button-accept")));
                accept.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " accept " + player.getName()));
                TextComponent deny = new TextComponent(TextComponent.fromLegacyText(this.casino.text(target, "coinflip-button-deny")));
                deny.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " deny " + player.getName()));
                target.spigot().sendMessage(accept, new TextComponent("  "), deny);
            });
        });
    }

    Duel find(Player target, String challenger) {
        for (Duel duel : this.duels.values()) {
            if (duel.target.equals(target.getUniqueId()) && duel.second == null && duel.first.name().equalsIgnoreCase(challenger)) {
                return duel;
            }
        }
        return null;
    }

    void accept(Player player, Duel duel) {
        if (duel.expires <= System.currentTimeMillis()) {
            if (this.duels.remove(duel.id, duel)) {
                this.refund(duel.first, false);
            }
            this.casino.say(player, "coinflip-none", "%player%", duel.first.name());
            return;
        }
        this.bet(player, duel.first.amount(), stake -> {
            if (!this.duels.containsKey(duel.id) || duel.second != null) {
                this.refund(stake, false);
                return;
            }
            duel.second = stake;
            long pickSeconds = Math.max(5, this.cfg.getLong("pick-seconds", 20));
            for (UUID uuid : List.of(duel.first.uuid(), stake.uuid())) {
                Player viewer = Bukkit.getPlayer(uuid);
                if (viewer != null) {
                    this.plugin.tasks().player(viewer, () -> this.choose(viewer, duel));
                }
            }
            // кто не выбрал — случайный выбор / whoever did not pick gets a random pick
            this.plugin.tasks().globalLater(() -> {
                if (duel.firstPick < 0) {
                    duel.firstPick = this.random.nextInt(3);
                }
                if (duel.secondPick < 0) {
                    duel.secondPick = this.random.nextInt(3);
                }
                this.resolve(duel);
            }, pickSeconds * 20L);
        });
    }

    private void choose(Player viewer, Duel duel) {
        Menu menu = new Menu(3, this.casino.text(viewer, "rps-choose-title"));
        Casino.ItemStackFill.fill(menu, 3);
        Material[] icons = {Material.COBBLESTONE, Material.PAPER, Material.SHEARS};
        String[] keys = {"rps-rock", "rps-paper", "rps-scissors"};
        for (int i = 0; i < 3; i++) {
            int pick = i;
            menu.set(11 + i * 2, Menu.item(icons[i], this.casino.text(viewer, keys[i]), List.of()), click -> {
                boolean first = click.player().getUniqueId().equals(duel.first.uuid());
                if (first && duel.firstPick < 0) {
                    duel.firstPick = pick;
                } else if (!first && duel.secondPick < 0) {
                    duel.secondPick = pick;
                } else {
                    return;
                }
                this.plugin.tasks().player(click.player(), () -> {
                    click.player().closeInventory();
                    this.casino.say(click.player(), "rps-waiting");
                });
                if (duel.firstPick >= 0 && duel.secondPick >= 0) {
                    this.plugin.tasks().global(() -> this.resolve(duel));
                }
            });
        }
        menu.open(viewer);
    }

    private synchronized void resolve(Duel duel) {
        if (duel.done || duel.second == null || !this.duels.remove(duel.id, duel)) {
            return;
        }
        duel.done = true;
        int result = beats(duel.firstPick, duel.secondPick);
        String[] keys = {"rps-rock", "rps-paper", "rps-scissors"};
        for (Stake stake : List.of(duel.first, duel.second)) {
            boolean first = stake == duel.first;
            Player viewer = Bukkit.getPlayer(stake.uuid());
            if (viewer != null) {
                String you = keys[first ? duel.firstPick : duel.secondPick];
                String them = keys[first ? duel.secondPick : duel.firstPick];
                String other = first ? duel.second.name() : duel.first.name();
                this.plugin.tasks().player(viewer, () -> this.casino.say(viewer, "rps-result", "%you%", this.casino.text(viewer, you),
                        "%them%", this.casino.text(viewer, them), "%player%", other));
            }
        }
        if (result == 0) {
            this.refund(duel.first, true);
            this.refund(duel.second, true);
            this.casino.broadcastTo(duel.first.uuid(), "rps-tie");
            this.casino.broadcastTo(duel.second.uuid(), "rps-tie");
            return;
        }
        Stake winner = result > 0 ? duel.first : duel.second;
        Stake loser = result > 0 ? duel.second : duel.first;
        BigDecimal prize = this.taxPot(winner.currency(), winner.group(), winner.amount().add(loser.amount()));
        this.win(winner, prize, true);
        this.lose(loser, true);
        this.casino.broadcastTo(winner.uuid(), "coinflip-won", "%player%", loser.name(), "%amount%", winner.currency().format(prize));
        this.casino.broadcastTo(loser.uuid(), "coinflip-lost", "%player%", winner.name(), "%amount%", loser.currency().format(loser.amount()));
    }

    @Override
    List<BaseCommand> commands() {
        CasinoRps game = this;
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
                if (args.length >= 2 && (args[0].equalsIgnoreCase("accept") || args[0].equalsIgnoreCase("deny"))) {
                    Duel duel = game.find(player, args[1]);
                    if (duel == null) {
                        this.send(sender, "coinflip-none", "%player%", args[1]);
                        return;
                    }
                    if (args[0].equalsIgnoreCase("deny")) {
                        if (game.duels.remove(duel.id, duel)) {
                            game.refund(duel.first, true);
                            this.send(sender, "coinflip-you-denied", "%player%", duel.first.name());
                            game.casino.broadcastTo(duel.first.uuid(), "coinflip-denied");
                        }
                        return;
                    }
                    game.accept(player, duel);
                    return;
                }
                if (args.length == 0 && this.plugin.extras().windows().on()) {
                    this.plugin.tasks().player(player, () -> game.open(player)); // 1.5.7
                    return;
                }
                if (args.length < 2) {
                    this.send(sender, "rps-help", "%label%", label);
                    return;
                }
                Player target = Bukkit.getPlayerExact(args[0]);
                BigDecimal amount = Money.parse(args[1]);
                if (target == null) {
                    this.send(sender, "player-not-found", "%player%", args[0]);
                    return;
                }
                if (amount == null) {
                    this.send(sender, "invalid-amount", "%input%", args[1]);
                    return;
                }
                game.challenge(player, target, amount);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    List<String> out = new ArrayList<>(players());
                    out.add("accept");
                    out.add("deny");
                    return out;
                }
                return args.length == 2 && !args[0].equalsIgnoreCase("accept") && !args[0].equalsIgnoreCase("deny")
                        ? List.of("100", "1000") : players();
            }
        });
    }
}

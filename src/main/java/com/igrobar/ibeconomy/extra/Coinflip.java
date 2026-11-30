package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Монетка: два игрока ставят одинаковую сумму, победитель забирает банк (минус комиссия в казну).
 * Coinflip: two players bet the same amount, the winner takes the pot (minus a fee to the treasury).
 * Ставка вызывающего списывается сразу и возвращается при отказе или по истечении времени.
 */
public final class Coinflip extends Feature {
    private final SecureRandom random = new SecureRandom();
    /** Вызовы: цель → (вызывающий → ставка). / Challenges: target → (challenger → bet). */
    private final Map<UUID, Map<UUID, Bet>> challenges = new ConcurrentHashMap<>();

    record Bet(UUID challenger, String challengerName, UUID target, Currency currency, String group, BigDecimal amount, long expires) {
    }

    public Coinflip(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "coinflip";
    }

    @Override
    public void minute() {
        long now = System.currentTimeMillis();
        for (Map<UUID, Bet> bets : this.challenges.values()) {
            for (Bet bet : List.copyOf(bets.values())) {
                if (bet.expires() <= now && bets.remove(bet.challenger(), bet)) {
                    this.refund(bet, "coinflip-expired");
                }
            }
        }
    }

    /** Вернуть все ставки (выключение плагина). / Refund every bet (plugin shutdown). */
    public void refundAll() {
        for (Map<UUID, Bet> bets : this.challenges.values()) {
            for (Bet bet : List.copyOf(bets.values())) {
                if (bets.remove(bet.challenger(), bet)) {
                    this.refund(bet, null);
                }
            }
        }
    }

    private void refund(Bet bet, String message) {
        this.accounts().deposit(bet.challenger(), bet.currency(), bet.group(), bet.amount(), TxType.DEPOSIT, "coinflip", bet.target(), "coinflip refund");
        if (message != null) {
            this.tell(bet.challenger(), message, "%amount%", bet.currency().format(bet.amount()));
        }
    }

    @Override
    public List<BaseCommand> commands() {
        Coinflip coinflip = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("coinflip"), this.commandAliases(List.of("cf")), "ibeconomy.coinflip") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0) {
                    this.send(sender, "usage-coinflip", "%label%", label);
                    return;
                }
                String action = args[0].toLowerCase(Locale.ROOT);
                if ((action.equals("accept") || action.equals("deny")) && args.length > 1) {
                    this.answer(player, args[1], action.equals("accept"));
                    return;
                }
                if (args.length < 2) {
                    this.send(sender, "usage-coinflip", "%label%", label);
                    return;
                }
                this.challenge(player, label, args[0], args[1]);
            }

            private void challenge(Player player, String label, String targetName, String amountText) {
                Player target = Bukkit.getPlayerExact(targetName);
                if (target == null || target.equals(player)) {
                    this.send(player, "player-not-found", "%player%", targetName);
                    return;
                }
                if (coinflip.blocked(player) || !this.plugin.canSendMoney(player)) {
                    return;
                }
                Currency currency = coinflip.currency();
                BigDecimal amount = this.amount(player, currency, amountText);
                if (amount == null) {
                    return;
                }
                BigDecimal min = coinflip.money("min", "10");
                BigDecimal max = coinflip.money("max", "100000");
                if (amount.compareTo(min) < 0 || max.signum() > 0 && amount.compareTo(max) > 0) {
                    this.send(player, "coinflip-limits", "%min%", currency.format(min), "%max%", max.signum() > 0 ? currency.format(max) : "∞");
                    return;
                }
                String group = currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
                if (!currency.storageGroup(this.plugin.service().groupOf(target.getUniqueId())).equals(group)) {
                    this.send(player, "coinflip-other-map", "%player%", target.getName());
                    return;
                }
                this.async(() -> {
                    Map<UUID, Bet> bets = coinflip.challenges.computeIfAbsent(target.getUniqueId(), key -> new ConcurrentHashMap<>());
                    if (bets.containsKey(player.getUniqueId())) {
                        this.send(player, "coinflip-already", "%player%", target.getName());
                        return;
                    }
                    if (!coinflip.accounts().withdraw(player.getUniqueId(), currency, group, amount, TxType.COINFLIP_BET, player.getName(), target.getUniqueId(),
                            "coinflip vs " + target.getName()).success()) {
                        this.send(player, "result-not-enough", "%balance%", currency.format(coinflip.accounts().balance(player.getUniqueId(), currency, group)));
                        return;
                    }
                    long seconds = Math.max(10, coinflip.config.getLong("expire-seconds", 60));
                    bets.put(player.getUniqueId(), new Bet(player.getUniqueId(), player.getName(), target.getUniqueId(), currency, group, amount,
                            System.currentTimeMillis() + seconds * 1000L));
                    this.send(player, "coinflip-sent", "%player%", target.getName(), "%amount%", currency.format(amount));
                    this.plugin.tasks().player(target, () -> {
                        this.send(target, "coinflip-received", "%player%", player.getName(), "%amount%", currency.format(amount), "%seconds%", String.valueOf(seconds));
                        TextComponent accept = new TextComponent(TextComponent.fromLegacyText(this.plugin.lang().get(target, "coinflip-button-accept")));
                        accept.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " accept " + player.getName()));
                        TextComponent deny = new TextComponent(TextComponent.fromLegacyText(this.plugin.lang().get(target, "coinflip-button-deny")));
                        deny.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " deny " + player.getName()));
                        target.spigot().sendMessage(accept, new TextComponent("  "), deny);
                    });
                });
            }

            private void answer(Player player, String challengerName, boolean accept) {
                Map<UUID, Bet> bets = coinflip.challenges.get(player.getUniqueId());
                Bet bet = null;
                if (bets != null) {
                    for (Bet candidate : bets.values()) {
                        if (candidate.challengerName().equalsIgnoreCase(challengerName)) {
                            bet = candidate;
                        }
                    }
                }
                if (bet == null || !bets.remove(bet.challenger(), bet)) {
                    this.send(player, "coinflip-none", "%player%", challengerName);
                    return;
                }
                Bet chosen = bet;
                if (!accept || chosen.expires() <= System.currentTimeMillis()) {
                    this.async(() -> coinflip.refund(chosen, accept ? "coinflip-expired" : "coinflip-denied"));
                    if (!accept) {
                        this.send(player, "coinflip-you-denied", "%player%", chosen.challengerName());
                    }
                    return;
                }
                if (coinflip.blocked(player) || !this.plugin.canSendMoney(player)) {
                    this.async(() -> coinflip.refund(chosen, "coinflip-denied"));
                    return;
                }
                this.async(() -> coinflip.play(player, chosen));
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    List<String> options = new ArrayList<>(players());
                    options.add("accept");
                    options.add("deny");
                    return options;
                }
                return args.length == 2 && !args[0].equalsIgnoreCase("accept") && !args[0].equalsIgnoreCase("deny") ? List.of("100", "1000") : players();
            }
        });
    }

    void play(Player player, Bet bet) {
        Currency currency = bet.currency();
        if (!this.accounts().withdraw(player.getUniqueId(), currency, bet.group(), bet.amount(), TxType.COINFLIP_BET, player.getName(), bet.challenger(),
                "coinflip vs " + bet.challengerName()).success()) {
            this.refund(bet, "coinflip-denied");
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, bet.group())));
            return;
        }
        BigDecimal pot = bet.amount().add(bet.amount());
        BigDecimal fee = currency.scale(percent(pot, this.money("fee-percent", "5")));
        BigDecimal prize = pot.subtract(fee);
        boolean challengerWins = this.random.nextBoolean();
        UUID winner = challengerWins ? bet.challenger() : player.getUniqueId();
        UUID loser = challengerWins ? player.getUniqueId() : bet.challenger();
        String winnerName = challengerWins ? bet.challengerName() : player.getName();
        String loserName = challengerWins ? player.getName() : bet.challengerName();
        this.accounts().deposit(winner, currency, bet.group(), prize, TxType.COINFLIP_WIN, "coinflip", loser, "coinflip vs " + loserName);
        this.treasury().collect("coinflip", currency, bet.group(), fee, null);
        String amount = currency.format(prize);
        this.tell(winner, "coinflip-won", "%player%", loserName, "%amount%", amount);
        this.tell(loser, "coinflip-lost", "%player%", winnerName, "%amount%", currency.format(bet.amount()));
    }
}

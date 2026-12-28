package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.Account;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/** /pay &lt;игрок&gt; &lt;сумма&gt; [валюта]. Деньги приходят на карту, откуда их отправили. */
public final class PayCommand extends BaseCommand {
    private static final Map<String, Long> COOLDOWNS = new ConcurrentHashMap<>();
    private final Currency fixed;

    public PayCommand(IBEconomy plugin, String name, List<String> aliases, Currency fixed) {
        super(plugin, name, aliases, "ibeconomy.pay");
        this.fixed = fixed;
    }

    @Override
    protected void run(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        if (args.length < 2 && this.plugin.extras() != null && this.plugin.extras().payMenu().enabled()
                && (args.length == 0 || !args[0].equals("*"))) {
            if (args.length == 0) {
                this.plugin.extras().payMenu().openPlayers(player, this.fixed, 0);
                return;
            }
            Player target = Bukkit.getPlayerExact(args[0]);
            if (target != null && !target.equals(player)) {
                this.plugin.extras().payMenu().openAmounts(player, target.getName(), target.getUniqueId(), this.fixed, 0);
                return;
            }
        }
        if (args.length < 2) {
            this.send(sender, this.fixed == null ? "usage-pay" : "usage-pay-currency", "%label%", label);
            return;
        }
        Currency currency = this.fixed;
        if (currency == null) {
            currency = args.length >= 3 ? this.plugin.service().currencyManager().get(args[2]) : this.plugin.service().currencyManager().primary();
            if (currency == null) {
                this.send(sender, "unknown-currency", "%input%", args[2], "%currencies%", String.join(", ", this.currencyIds(sender)));
                return;
            }
        }
        if (args[0].equals("*")) {
            payAll(this.plugin, player, args[1], currency);
            return;
        }
        pay(this.plugin, player, args[0], args[1], currency, false);
    }

    /** /pay * &lt;сумма&gt; — каждому игроку онлайн. / To every online player. */
    static void payAll(IBEconomy plugin, Player player, String amountInput, Currency currency) {
        var lang = plugin.lang();
        if (!player.hasPermission("ibeconomy.pay.all")) {
            lang.send(player, "no-permission");
            return;
        }
        if (plugin.guard() != null && plugin.guard().blocked(player)) {
            return;
        }
        if (!plugin.canSendMoney(player)) {
            return;
        }
        if (!currency.transferable() || !(currency.permission() == null || player.hasPermission(currency.permission()))) {
            lang.send(player, "pay-disabled", "%currency%", currency.namePlural());
            return;
        }
        BigDecimal value = com.igrobar.ibeconomy.util.Money.parse(amountInput);
        if (value == null || currency.scale(value).signum() <= 0) {
            lang.send(player, "invalid-amount", "%input%", amountInput);
            return;
        }
        BigDecimal amount = currency.scale(value);
        java.util.List<Player> targets = new java.util.ArrayList<>(Bukkit.getOnlinePlayers());
        targets.remove(player);
        if (targets.isEmpty()) {
            lang.send(player, "pay-all-nobody");
            return;
        }
        BigDecimal total = amount.multiply(BigDecimal.valueOf(targets.size()));
        if (plugin.extras() != null && !plugin.extras().payLimit().allow(player, currency, total)) {
            return;
        }
        Runnable action = () -> {
            EcoService service = plugin.service();
            String group = service.groupOf(player.getUniqueId());
            if (service.accounts().balance(player.getUniqueId(), currency, group).compareTo(total) < 0) {
                lang.send(player, "result-not-enough", "%balance%", currency.format(service.accounts().balance(player.getUniqueId(), currency, group)));
                return;
            }
            int paid = 0;
            for (Player target : targets) {
                if (service.accounts().account(target.getUniqueId()).payToggleOff()) {
                    continue;
                }
                if (plugin.extras() != null && !plugin.extras().altGuard().allow(player, target.getUniqueId(), target.getName(), "pay")) {
                    continue;
                }
                if (service.accounts().transfer(player.getUniqueId(), target.getUniqueId(), currency, group, group, amount, BigDecimal.ZERO,
                        "pay * " + player.getName()).success()) {
                    paid++;
                    if (plugin.extras() != null) {
                        plugin.extras().payLimit().add(player.getUniqueId(), currency, amount);
                plugin.extras().quests().progress(player.getUniqueId(), "pay", null, 1); // 1.5.7
                    }
                    lang.send(target, "pay-received", "%amount%", currency.format(amount), "%player%", player.getName());
                }
            }
            lang.send(player, "pay-all-done", "%amount%", currency.format(amount), "%count%", String.valueOf(paid),
                    "%total%", currency.format(amount.multiply(BigDecimal.valueOf(paid))));
        };
        com.igrobar.ibeconomy.feature.ConfirmMenu.open(plugin, player, lang.get(player, "pay-all-confirm", "%amount%", currency.format(amount),
                "%count%", String.valueOf(targets.size()), "%total%", currency.format(total)), action);
    }

    /** Общая логика перевода (используется и командой валюты). / Shared transfer logic. */
    public static void pay(IBEconomy plugin, Player player, String targetName, String amountInput, Currency currency, boolean confirmed) {
        if (plugin.guard() != null && plugin.guard().blocked(player)) {
            return;
        }
        if (!plugin.canSendMoney(player)) {
            return;
        }
        var lang = plugin.lang();
        if (!(currency.permission() == null || player.hasPermission(currency.permission()))) {
            lang.send(player, "no-permission");
            return;
        }
        if (!currency.transferable()) {
            lang.send(player, "pay-disabled", "%currency%", currency.namePlural());
            return;
        }
        BigDecimal value = com.igrobar.ibeconomy.util.Money.parse(amountInput);
        if (value == null || currency.scale(value).signum() <= 0) {
            lang.send(player, "invalid-amount", "%input%", amountInput);
            return;
        }
        BigDecimal amount = currency.scale(value);
        if (amount.compareTo(currency.payMinimum()) < 0) {
            lang.send(player, "pay-minimum", "%amount%", currency.format(currency.payMinimum()));
            return;
        }
        String cooldownKey = player.getUniqueId() + ":" + currency.id();
        if (currency.payCooldownSeconds() > 0 && !player.hasPermission("ibeconomy.bypass.cooldown")) {
            long until = COOLDOWNS.getOrDefault(cooldownKey, 0L);
            long left = until - System.currentTimeMillis();
            if (left > 0) {
                lang.send(player, "pay-cooldown", "%seconds%", String.valueOf((left + 999) / 1000));
                return;
            }
        }
        plugin.tasks().async(() -> {
            EcoService service = plugin.service();
            EcoService.OfflineTarget target = service.find(targetName);
            if (target == null) {
                lang.send(player, "player-not-found", "%player%", targetName);
                return;
            }
            if (target.uuid().equals(player.getUniqueId())) {
                lang.send(player, "pay-self");
                return;
            }
            Account receiver = service.accounts().account(target.uuid());
            if (receiver.payToggleOff()) {
                lang.send(player, "pay-target-disabled", "%player%", target.name());
                return;
            }
            if (plugin.extras() != null && !plugin.extras().altGuard().allow(player, target.uuid(), target.name(), "pay")) {
                return;
            }
            BigDecimal confirmAbove = com.igrobar.ibeconomy.util.Money.parse(plugin.settings().payConfirmAbove);
            if (!confirmed && confirmAbove != null && confirmAbove.signum() > 0 && amount.compareTo(confirmAbove) >= 0) {
                com.igrobar.ibeconomy.feature.ConfirmMenu.open(plugin, player, lang.get(player, "pay-confirm", "%amount%", currency.format(amount),
                        "%player%", target.name()), () -> pay(plugin, player, target.name(), amount.toPlainString(), currency, true));
                return;
            }
            if (plugin.extras() != null && !plugin.extras().payLimit().allow(player, currency, amount)) {
                return;
            }
            BigDecimal tax = BigDecimal.ZERO;
            if (currency.payTaxPercent().signum() > 0 && !player.hasPermission("ibeconomy.bypass.tax")) {
                tax = currency.scale(amount.multiply(currency.payTaxPercent()).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN));
            }
            String group = service.groupOf(player.getUniqueId());
            EconomyResult result = service.accounts().transfer(player.getUniqueId(), target.uuid(), currency, group, group, amount, tax,
                    "pay " + player.getName() + " -> " + target.name());
            if (!result.success()) {
                Messages.result(plugin, player, result, currency);
                return;
            }
            if (plugin.extras() != null) {
                plugin.extras().payLimit().add(player.getUniqueId(), currency, amount);
                plugin.extras().quests().progress(player.getUniqueId(), "pay", null, 1); // 1.5.7
                // налог с перевода идёт в казну сервера / the transfer tax goes to the server treasury
                plugin.extras().treasury().collect("pay-tax", currency, currency.storageGroup(group), tax, "pay tax " + player.getName());
            }
            if (currency.payCooldownSeconds() > 0) {
                COOLDOWNS.put(cooldownKey, System.currentTimeMillis() + currency.payCooldownSeconds() * 1000L);
            }
            String map = plugin.groupDisplayName(currency.storageGroup(group), player);
            if (tax.signum() > 0) {
                lang.send(player, "pay-sent-tax", "%amount%", currency.format(amount), "%player%", target.name(), "%tax%", currency.format(tax),
                        "%balance%", currency.format(result.balance()), "%map%", map);
            } else {
                lang.send(player, "pay-sent", "%amount%", currency.format(amount), "%player%", target.name(),
                        "%balance%", currency.format(result.balance()), "%map%", map);
            }
            Player online = Bukkit.getPlayer(target.uuid());
            if (online != null) {
                lang.send(online, currency.perWorldGroup() ? "pay-received-map" : "pay-received", "%amount%", currency.format(amount),
                        "%player%", player.getName(), "%map%", map);
            } else if (plugin.network() != null) {
                // Получатель на другом сервере сети. / The receiver is on another server of the network.
                plugin.network().notify(target.uuid(), currency.perWorldGroup() ? "pay-received-map" : "pay-received",
                        "%amount%", currency.format(amount), "%player%", player.getName(), "%map%", map);
            }
            plugin.notifyLargeTransfer(player.getName(), target.name(), currency, amount);
        });
    }

    @Override
    protected List<String> complete(CommandSender sender, String[] args) {
        if (args.length == 1) {
            return players();
        }
        if (args.length == 3 && this.fixed == null) {
            return this.currencyIds(sender);
        }
        return List.of();
    }

}

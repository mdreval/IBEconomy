package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/** /balance [игрок] [валюта]. / /balance [player] [currency]. */
public final class BalanceCommand extends BaseCommand {
    private final Currency fixed;

    public BalanceCommand(IBEconomy plugin, String name, List<String> aliases, Currency fixed) {
        super(plugin, name, aliases, "ibeconomy.balance");
        this.fixed = fixed;
    }

    @Override
    protected void run(CommandSender sender, String label, String[] args) {
        Currency currency = this.fixed;
        String targetName = null;
        for (String arg : args) {
            Currency asCurrency = this.plugin.service().currencyManager().get(arg);
            if (currency == null && asCurrency != null && this.canUse(sender, asCurrency)) {
                currency = asCurrency;
            } else if (targetName == null) {
                targetName = arg;
            }
        }
        if (targetName == null && !(sender instanceof Player)) {
            this.send(sender, "usage-balance", "%label%", label);
            return;
        }
        if (targetName != null && !sender.hasPermission("ibeconomy.balance.others")
                && !(sender instanceof Player player && player.getName().equalsIgnoreCase(targetName))) {
            this.send(sender, "no-permission");
            return;
        }
        Currency chosen = currency;
        String name = targetName;
        this.async(() -> {
            EcoService service = this.plugin.service();
            UUID uuid;
            String shownName;
            if (name == null) {
                Player player = (Player) sender;
                uuid = player.getUniqueId();
                shownName = player.getName();
            } else {
                EcoService.OfflineTarget target = service.find(name);
                if (target == null) {
                    this.send(sender, "player-not-found", "%player%", name);
                    return;
                }
                uuid = target.uuid();
                shownName = target.name();
            }
            boolean self = sender instanceof Player player && player.getUniqueId().equals(uuid);
            String current = service.groupOf(uuid);
            if (chosen == null) {
                this.send(sender, self ? "balance-header-self" : "balance-header-other", "%player%", shownName,
                        "%map%", this.plugin.groupDisplayName(current, sender));
                for (Currency each : service.currencyManager().all()) {
                    if (this.canUse(sender, each)) {
                        BigDecimal value = service.accounts().balance(uuid, each, current);
                        this.raw(sender, "balance-line", "%currency%", each.namePlural(), "%amount%", each.format(value));
                    }
                }
                return;
            }
            if (!chosen.perWorldGroup() || service.accounts().isExternal(chosen)) {
                BigDecimal value = service.accounts().balance(uuid, chosen, current);
                this.send(sender, self ? "balance-single-self" : "balance-single-other", "%player%", shownName,
                        "%currency%", chosen.namePlural(), "%amount%", chosen.format(value));
                return;
            }
            this.send(sender, self ? "balance-groups-self" : "balance-groups-other", "%player%", shownName, "%currency%", chosen.namePlural());
            service.accounts().balance(uuid, chosen, current);
            Map<String, BigDecimal> groups = service.accounts().balancesByGroup(uuid, chosen);
            for (Map.Entry<String, BigDecimal> entry : groups.entrySet()) {
                this.raw(sender, entry.getKey().equals(current) ? "balance-group-line-current" : "balance-group-line",
                        "%map%", this.plugin.groupDisplayName(entry.getKey(), sender), "%amount%", chosen.format(entry.getValue()));
            }
        });
    }

    @Override
    protected List<String> complete(CommandSender sender, String[] args) {
        List<String> options = new ArrayList<>();
        if (this.fixed == null) {
            options.addAll(this.currencyIds(sender));
        }
        if (sender.hasPermission("ibeconomy.balance.others")) {
            options.addAll(players());
        }
        return args.length <= 2 ? options : List.of();
    }
}

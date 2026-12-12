package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/** Общая основа команд. / Common base of the commands. */
public abstract class BaseCommand extends Command implements PluginIdentifiableCommand {
    protected final IBEconomy plugin;

    protected BaseCommand(IBEconomy plugin, String name, List<String> aliases, String permission) {
        super(name, "IB Economy", "/" + name, aliases == null ? List.of() : aliases);
        this.plugin = plugin;
        if (permission != null) {
            this.setPermission(permission);
        }
    }

    @Override
    public Plugin getPlugin() {
        return this.plugin;
    }

    @Override
    public final boolean execute(CommandSender sender, String label, String[] args) {
        if (this.getPermission() != null && !sender.hasPermission(this.getPermission())) {
            this.plugin.lang().send(sender, "no-permission");
            return true;
        }
        try {
            this.run(sender, label, args);
        } catch (RuntimeException exception) {
            this.plugin.lang().send(sender, "error", "%error%", String.valueOf(exception.getMessage()));
            this.plugin.getLogger().log(java.util.logging.Level.WARNING, "Command /" + label + " failed", exception);
        }
        return true;
    }

    protected abstract void run(CommandSender sender, String label, String[] args);

    @Override
    public List<String> tabComplete(CommandSender sender, String alias, String[] args) {
        if (this.getPermission() != null && !sender.hasPermission(this.getPermission())) {
            return List.of();
        }
        return filter(this.complete(sender, args), args.length == 0 ? "" : args[args.length - 1]);
    }

    protected List<String> complete(CommandSender sender, String[] args) {
        return List.of();
    }

    // ------------------------------------------------------------------ helpers

    protected void send(CommandSender sender, String key, Object... placeholders) {
        this.plugin.lang().send(sender, key, placeholders);
    }

    protected void raw(CommandSender sender, String key, Object... placeholders) {
        this.plugin.lang().sendRaw(sender, key, placeholders);
    }

    protected void async(Runnable task) {
        this.plugin.tasks().async(task);
    }

    /** Сумма > 0 или сообщение об ошибке. / Amount > 0 or an error message. */
    protected BigDecimal amount(CommandSender sender, Currency currency, String input) {
        BigDecimal value = Money.parse(input);
        if (value == null || currency.scale(value).signum() <= 0) {
            this.send(sender, "invalid-amount", "%input%", input);
            return null;
        }
        return currency.scale(value);
    }

    protected boolean canUse(CommandSender sender, Currency currency) {
        return currency.permission() == null || sender.hasPermission(currency.permission());
    }

    protected List<String> currencyIds(CommandSender sender) {
        List<String> ids = new ArrayList<>();
        for (Currency currency : this.plugin.service().currencyManager().all()) {
            if (this.canUse(sender, currency)) {
                ids.add(currency.id());
            }
        }
        return ids;
    }

    protected static List<String> players() {
        List<String> names = new ArrayList<>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            names.add(player.getName());
        }
        return names;
    }

    protected static List<String> filter(List<String> values, String prefix) {
        String lower = prefix.toLowerCase(Locale.ROOT);
        List<String> result = new ArrayList<>();
        if (values == null) {
            return result;
        }
        for (String value : values) {
            if (value != null && value.toLowerCase(Locale.ROOT).startsWith(lower)) {
                result.add(value);
            }
        }
        return result;
    }
}

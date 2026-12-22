package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

/**
 * 1.5.0: платные команды любых плагинов: /home, /rtp, /fly... Цена 0 — бесплатно, «50» — основная валюта, «5 rubies» — рубины.
 * 1.5.0: paid commands of any plugin: /home, /rtp, /fly... Price 0 — free, "50" — the primary currency, "5 rubies" — rubies.
 */
public final class CommandCosts extends Feature implements Listener {
    /** Цена команды. / A command's price. */
    record Cost(BigDecimal amount, Currency currency) {
    }

    /** "home" или "kit vip" → цена (нижний регистр). / "home" or "kit vip" → price (lower case). */
    private final Map<String, Cost> costs = new TreeMap<>();
    /** Подтверждение дорогих команд: uuid → [команда, до]. / Confirmation of expensive commands. */
    private final Map<UUID, Object[]> confirm = new ConcurrentHashMap<>();

    public CommandCosts(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "command-costs";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected void reloaded() {
        this.costs.clear();
        ConfigurationSection list = this.config.getConfigurationSection("commands");
        if (list == null) {
            return;
        }
        for (String key : list.getKeys(false)) {
            Cost cost = this.parse(list.getString(key));
            if (cost == null) {
                this.plugin.getLogger().warning("command-costs: bad price of /" + key + ": " + list.getString(key));
            } else if (cost.amount().signum() > 0) {
                this.costs.put(normal(key), cost);
            }
        }
    }

    private static String normal(String command) {
        String text = command.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");
        return text.startsWith("/") ? text.substring(1) : text;
    }

    /** «50», «50 dollars», «5 rubies»; null — не понять. / null — can't be parsed. */
    Cost parse(String text) {
        String[] parts = text == null ? new String[0] : text.trim().split("\\s+");
        if (parts.length == 0 || parts.length > 2) {
            return null;
        }
        BigDecimal amount = parts[0].equals("0") ? BigDecimal.ZERO : Money.parse(parts[0]);
        Currency currency = parts.length == 1 ? this.currency() : this.plugin.service().currencyManager().get(parts[1]);
        return amount == null || amount.signum() < 0 || currency == null ? null : new Cost(currency.scale(amount), currency);
    }

    /** Самая длинная подходящая запись: «kit vip» важнее «kit». / The longest matching entry: "kit vip" beats "kit". */
    static String match(Map<String, ?> costs, List<String> names, String arguments) {
        String best = null;
        int length = -1;
        for (String name : names) {
            String full = arguments.isEmpty() ? name : name + " " + arguments;
            for (String entry : costs.keySet()) {
                if (entry.length() > length && (full.equals(entry) || full.startsWith(entry + " "))) {
                    best = entry;
                    length = entry.length();
                }
            }
        }
        return best;
    }

    /** Имя, под которым команду ввели, и её настоящее имя с алиасами. / The typed name plus the real name and aliases. */
    private static List<String> names(String label) {
        List<String> names = new ArrayList<>();
        names.add(label);
        if (label.contains(":")) {
            names.add(label.substring(label.indexOf(':') + 1));
        }
        Command command = command(label);
        if (command != null) {
            names.add(command.getName().toLowerCase(Locale.ROOT));
            command.getAliases().forEach(alias -> names.add(alias.toLowerCase(Locale.ROOT)));
        }
        return names;
    }

    private static Command command(String label) {
        try {
            return Bukkit.getServer().getCommandMap().getCommand(label);
        } catch (Throwable missing) {
            return Bukkit.getPluginCommand(label); // Spigot: без getCommandMap / Spigot: no getCommandMap
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        if (!this.enabled || this.costs.isEmpty()) {
            return;
        }
        String line = normal(event.getMessage());
        int space = line.indexOf(' ');
        String label = space < 0 ? line : line.substring(0, space);
        List<String> names = names(label);
        String entry = match(this.costs, names, space < 0 ? "" : line.substring(space + 1));
        if (entry == null) {
            return;
        }
        Player player = event.getPlayer();
        Command command = command(label);
        String group = this.group(player.getUniqueId());
        // нет прав на саму команду — платить не за что / no permission for the command itself — nothing to pay for
        if (command != null && !command.testPermissionSilent(player) || player.hasPermission("ibeconomy.commandcost.bypass")
                || player.hasPermission("ibeconomy.commandcost.free." + entry.replace(' ', '.')) || this.onMap(this.list("disabled-maps"), group)) {
            return;
        }
        Cost cost = this.costs.get(entry);
        BigDecimal ask = this.money("confirm-from", "0");
        if (ask.signum() > 0 && cost.amount().compareTo(ask) >= 0) {
            Object[] wait = this.confirm.remove(player.getUniqueId());
            if (wait == null || !wait[0].equals(line) || (long) wait[1] < System.currentTimeMillis()) {
                this.confirm.put(player.getUniqueId(), new Object[] {line, System.currentTimeMillis() + 15_000L});
                this.send(player, "cost-confirm", "%command%", entry, "%price%", cost.currency().format(cost.amount()));
                event.setCancelled(true);
                return;
            }
        }
        EconomyResult result = this.accounts().withdraw(player.getUniqueId(), cost.currency(), cost.currency().storageGroup(group), cost.amount(),
                TxType.COMMAND, player.getName(), null, "/" + entry);
        if (!result.success()) {
            event.setCancelled(true);
            this.send(player, "cost-no-money", "%command%", entry, "%price%", cost.currency().format(cost.amount()),
                    "%balance%", cost.currency().format(this.accounts().balance(player.getUniqueId(), cost.currency(), group)));
            return;
        }
        if (this.config.getBoolean("notify", true)) {
            this.send(player, "cost-paid", "%command%", entry, "%price%", cost.currency().format(cost.amount()));
        }
        if (this.config.getBoolean("to-treasury", true)) {
            this.plugin.tasks().async(() -> this.treasury().collect("commands", cost.currency(), cost.currency().storageGroup(group), cost.amount(), "/" + entry));
        }
    }

    @Override
    public List<BaseCommand> commands() {
        CommandCosts feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("cmdprices"), this.commandAliases(List.of()), "ibeconomy.commandcost.list") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (feature.costs.isEmpty()) {
                    this.send(sender, "cost-list-empty");
                    return;
                }
                this.send(sender, "cost-list");
                feature.costs.forEach((name, cost) -> this.raw(sender, "cost-line", "%command%", name, "%price%", cost.currency().format(cost.amount())));
            }
        });
    }

    /** %ibeco_command_price_&lt;команда&gt;% (пробел — «_»). / (a space is "_"). */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("command_price_")) {
            return null;
        }
        String name = params.substring(14);
        Cost cost = this.costs.getOrDefault(name, this.costs.get(name.replace('_', ' ')));
        return cost == null ? this.currency().format(BigDecimal.ZERO) : cost.currency().format(cost.amount());
    }
}

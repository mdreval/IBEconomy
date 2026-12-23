package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.gui.TopMenu;
import com.igrobar.ibeconomy.storage.Rows;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/** /baltop [валюта] [страница] [карта] [-text]. */
public final class BaltopCommand extends BaseCommand {
    private static final int PER_PAGE = 10;
    private final Currency fixed;

    public BaltopCommand(IBEconomy plugin, String name, List<String> aliases, Currency fixed) {
        super(plugin, name, aliases, "ibeconomy.baltop");
        this.fixed = fixed;
    }

    @Override
    protected void run(CommandSender sender, String label, String[] args) {
        show(this.plugin, sender, args, this.fixed);
    }

    static void show(IBEconomy plugin, CommandSender sender, String[] args, Currency fixed) {
        // 1.2.0: /baltop <карта> season [номер] — зал славы прошлых сезонов / hall of fame of past seasons
        for (String arg : args) {
            if ((arg.equalsIgnoreCase("season") || arg.equalsIgnoreCase("hof")) && plugin.extras() != null && plugin.extras().seasons().enabled()) {
                plugin.extras().seasons().show(sender, "halloffame", args, fixed);
                return;
            }
        }
        Currency currency = fixed;
        int page = 1;
        String group = null;
        boolean text = !(sender instanceof Player) || !plugin.settings().topMenu;
        for (String arg : args) {
            if (arg.equalsIgnoreCase("-text") || arg.equalsIgnoreCase("text")) {
                text = true;
                continue;
            }
            Currency asCurrency = plugin.service().currencyManager().get(arg);
            if (asCurrency != null && currency == null) {
                currency = asCurrency;
                continue;
            }
            try {
                page = Math.max(1, Integer.parseInt(arg));
                continue;
            } catch (NumberFormatException ignored) {
                // не число
            }
            if (plugin.service().groups().server(arg)) {
                group = com.igrobar.ibeconomy.config.WorldGroups.SERVER; // 1.5.2: /baltop all — весь сервер / the whole server
                continue;
            }
            String resolved = plugin.service().groups().resolve(arg);
            if (resolved != null) {
                group = resolved;
            }
        }
        if (currency == null) {
            currency = plugin.service().currencyManager().primary();
        }
        if (currency.permission() != null && !sender.hasPermission(currency.permission())) {
            plugin.lang().send(sender, "no-permission");
            return;
        }
        if (group == null) {
            group = sender instanceof Player player ? plugin.service().groupOf(player.getUniqueId())
                    : com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP;
        }
        Currency chosen = currency;
        String chosenGroup = group;
        int chosenPage = page;
        boolean asText = text;
        if (sender instanceof Player self) {
            plugin.syncTopExempt(self);
        }
        plugin.tasks().async(() -> {
            plugin.top().refresh(chosen, chosenGroup);
            List<Rows.Top> top = plugin.top().top(chosen, chosenGroup);
            if (!asText && sender instanceof Player player) {
                plugin.tasks().player(player, () -> TopMenu.open(plugin, player, chosen, chosenGroup, chosenPage - 1));
                return;
            }
            int pages = Math.max(1, (top.size() + PER_PAGE - 1) / PER_PAGE);
            int shown = Math.min(chosenPage, pages);
            String map = chosen.perWorldGroup() ? plugin.groupDisplayName(chosen.storageGroup(chosenGroup), sender) : "-";
            plugin.lang().send(sender, "top-header", "%currency%", chosen.namePlural(), "%map%", map, "%page%", String.valueOf(shown),
                    "%pages%", String.valueOf(pages));
            if (top.isEmpty()) {
                plugin.lang().sendRaw(sender, "top-empty");
                return;
            }
            for (int i = (shown - 1) * PER_PAGE; i < Math.min(top.size(), shown * PER_PAGE); i++) {
                Rows.Top entry = top.get(i);
                plugin.lang().sendRaw(sender, "top-line", "%position%", String.valueOf(i + 1),
                        "%player%", entry.name() == null ? "?" : entry.name(), "%amount%", chosen.format(entry.balance()));
            }
            if (sender instanceof Player player) {
                int position = plugin.top().position(chosen, chosenGroup, player.getUniqueId());
                if (position > 0) {
                    plugin.lang().sendRaw(sender, "top-your-position", "%position%", String.valueOf(position));
                }
            }
        });
    }

    @Override
    protected List<String> complete(CommandSender sender, String[] args) {
        List<String> options = new ArrayList<>();
        if (this.fixed == null) {
            options.addAll(this.currencyIds(sender));
        }
        options.addAll(this.plugin.service().groups().names());
        options.add("all");
        options.add("-text");
        options.add("season");
        return options;
    }
}

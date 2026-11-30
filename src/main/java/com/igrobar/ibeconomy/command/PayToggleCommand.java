package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/** /paytoggle — запретить или разрешить входящие переводы. */
public final class PayToggleCommand extends BaseCommand {

    public PayToggleCommand(IBEconomy plugin, String name, List<String> aliases) {
        super(plugin, name, aliases, "ibeconomy.paytoggle");
    }

    @Override
    protected void run(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            this.send(sender, "players-only");
            return;
        }
        var accounts = this.plugin.service().accounts();
        boolean off = !accounts.account(player.getUniqueId()).payToggleOff();
        accounts.setPayToggleOff(player.getUniqueId(), off);
        this.send(sender, off ? "paytoggle-off" : "paytoggle-on");
    }
}

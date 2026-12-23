package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * 1.5.2: донатный маркет — игроки продают вещи друг другу за донатную валюту (рубины). Отдельное меню, свои лимиты и налог.
 * Обычный аукцион остаётся за игровые деньги. Лоты и почта общие с аукционом, поэтому рубиновые лоты с аукциона уже здесь.
 * 1.5.2: the donation market — players sell items to each other for the donation currency (rubies). Its own menu, limits and tax.
 * The ordinary auction stays for game money. Lots and mail are shared with the auction, so its ruby lots are here already.
 */
public final class DonationMarket extends Feature {
    public DonationMarket(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "donation-market";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Валюты маркета. / The market's currencies. */
    List<Currency> currencies() {
        List<Currency> out = new ArrayList<>();
        for (String id : this.list("currencies")) {
            Currency currency = this.plugin.service().currencyManager().get(id);
            if (currency != null && !out.contains(currency)) {
                out.add(currency);
            }
        }
        return out;
    }

    /** Маркет работает: включён и его валюта есть на сервере. / Working: on, and its currency exists on the server. */
    boolean open() {
        return this.enabled && !this.currencies().isEmpty();
    }

    /** Лоты за эту валюту — на донатном маркете, а не на аукционе. / Lots for this currency are here, not on the auction. */
    boolean owns(String currency) {
        return this.enabled && currency != null && this.currencies().stream().anyMatch(one -> one.id().equalsIgnoreCase(currency));
    }

    @Override
    public List<BaseCommand> commands() {
        DonationMarket market = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("dmarket"), this.commandAliases(List.of("rubymarket")), "ibeconomy.dmarket") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!market.open()) {
                    this.send(sender, "feature-disabled");
                    return;
                }
                this.plugin.extras().auction().command(sender, label, args, true);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return this.plugin.extras().auction().complete(sender, args, true);
            }
        });
    }

    /** %ibeco_dmarket_lots%, _limit%, _total%, _total_<карта|all>% */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("dmarket_")) {
            return null;
        }
        Auction auction = this.plugin.extras().auction();
        String key = params.substring(8);
        if (key.equals("lots")) {
            return player == null ? "0" : String.valueOf(auction.activeLots(player.getUniqueId(), true));
        }
        if (key.equals("limit")) {
            Player online = player == null ? null : player.getPlayer();
            return online == null ? "0" : String.valueOf(auction.limit(online, true));
        }
        if (key.equals("total") || key.startsWith("total_")) {
            String arg = key.equals("total") ? null : key.substring(6);
            String group = arg == null ? player == null ? null : this.group(player.getUniqueId()) : MapPick.resolve(this.plugin, arg);
            return String.valueOf(auction.total(group, true));
        }
        return null;
    }
}

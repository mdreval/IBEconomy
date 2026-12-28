package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.command.PayCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/** /payrequest &lt;игрок&gt; &lt;сумма&gt; [валюта]: у игрока появляются кнопки «Оплатить» и «Отклонить». */
public final class PayRequests {
    private static final long EXPIRE_MILLIS = 120_000L;

    private record Request(UUID from, String fromName, UUID to, BigDecimal amount, Currency currency, long expires) {
    }

    private final IBEconomy plugin;
    private final Map<String, Request> requests = new ConcurrentHashMap<>();

    public PayRequests(IBEconomy plugin) {
        this.plugin = plugin;
    }

    public BaseCommand command(String name, List<String> aliases) {
        PayRequests self = this;
        return new BaseCommand(this.plugin, name, aliases, "ibeconomy.payrequest") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0 && com.igrobar.ibeconomy.extra.Windows.show(this.plugin, player, "payrequest", "")) {
                    return; // 1.5.7
                }
                if (args.length == 2 && (args[0].equalsIgnoreCase("accept") || args[0].equalsIgnoreCase("deny"))) {
                    self.answer(player, args[1], args[0].equalsIgnoreCase("accept"));
                    return;
                }
                if (args.length < 2) {
                    this.send(sender, "usage-payrequest", "%label%", label);
                    return;
                }
                Currency currency = args.length > 2 ? this.plugin.service().currencyManager().get(args[2]) : this.plugin.service().currencyManager().primary();
                if (currency == null || !this.canUse(sender, currency) || !currency.transferable()) {
                    this.send(sender, "unknown-currency", "%input%", args.length > 2 ? args[2] : "?", "%currencies%", String.join(", ", this.currencyIds(sender)));
                    return;
                }
                BigDecimal amount = this.amount(sender, currency, args[1]);
                if (amount == null) {
                    return;
                }
                Player target = Bukkit.getPlayerExact(args[0]);
                if (target == null || target.equals(player)) {
                    this.send(sender, "payrequest-offline", "%player%", args[0]);
                    return;
                }
                String id = Long.toString(System.nanoTime(), 36);
                self.requests.put(id, new Request(player.getUniqueId(), player.getName(), target.getUniqueId(), amount, currency, System.currentTimeMillis() + EXPIRE_MILLIS));
                this.send(sender, "payrequest-sent", "%player%", target.getName(), "%amount%", currency.format(amount));
                self.prompt(target, player.getName(), currency.format(amount), label, id);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? players() : args.length == 3 ? this.currencyIds(sender) : List.of();
            }
        };
    }

    private void prompt(Player target, String from, String amount, String label, String id) {
        var lang = this.plugin.lang();
        target.sendMessage(lang.get(target, "prefix") + lang.get(target, "payrequest-received", "%player%", from, "%amount%", amount));
        TextComponent accept = new TextComponent(TextComponent.fromLegacyText(lang.get(target, "payrequest-button-pay")));
        accept.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " accept " + id));
        TextComponent space = new TextComponent("  ");
        TextComponent deny = new TextComponent(TextComponent.fromLegacyText(lang.get(target, "payrequest-button-deny")));
        deny.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " deny " + id));
        try {
            target.spigot().sendMessage(new BaseComponent[]{accept, space, deny});
        } catch (Throwable throwable) {
            target.sendMessage(Text.color("&a/" + label + " accept " + id + " &7| &c/" + label + " deny " + id));
        }
    }

    private void answer(Player player, String id, boolean accept) {
        Request request = this.requests.get(id.toLowerCase(Locale.ROOT));
        if (request == null || !request.to().equals(player.getUniqueId()) || request.expires() < System.currentTimeMillis()) {
            this.requests.remove(id);
            this.plugin.lang().send(player, "payrequest-expired");
            return;
        }
        this.requests.remove(id);
        Player requester = Bukkit.getPlayer(request.from());
        if (!accept) {
            this.plugin.lang().send(player, "payrequest-denied-you");
            if (requester != null) {
                this.plugin.lang().send(requester, "payrequest-denied", "%player%", player.getName());
            }
            return;
        }
        PayCommand.pay(this.plugin, player, request.fromName(), request.amount().toPlainString(), request.currency(), true);
    }

}

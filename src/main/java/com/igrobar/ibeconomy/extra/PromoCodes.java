package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Промокоды (по умолчанию выключено): коды в config.yml, сумма, валюта, сколько раз всего и на игрока, срок, команды.
 * Promo codes (off by default): codes in config.yml with amount, currency, total and per-player uses, expiry, commands.
 * Запись: kind "promo", uuid — игрок, extra — код. / Record: kind "promo", extra — the code.
 */
public final class PromoCodes extends Feature {
    static final String KIND = "promo";

    public PromoCodes(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "promo-codes";
    }

    @Override
    protected boolean enabledByDefault() {
        return false;
    }

    private ConfigurationSection code(String input) {
        ConfigurationSection codes = this.config.getConfigurationSection("codes");
        if (codes == null) {
            return null;
        }
        for (String key : codes.getKeys(false)) {
            if (key.equalsIgnoreCase(input)) {
                return codes.getConfigurationSection(key);
            }
        }
        return null;
    }

    @Override
    public List<BaseCommand> commands() {
        PromoCodes feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("promo"), this.commandAliases(List.of("promocode")), "ibeconomy.promo") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length < 1 && this.plugin.extras().windows().on()) {
                    // 1.5.7: спросить код, а не показывать, как пишется команда / ask for the code instead of showing the command
                    this.plugin.extras().chatInput().ask(player, "ww-ask-promo", text -> this.run(player, label, new String[] {text.trim()}));
                    return;
                }
                if (args.length < 1) {
                    this.send(sender, "promo-usage", "%label%", label);
                    return;
                }
                ConfigurationSection code = feature.code(args[0]);
                if (code == null) {
                    this.send(sender, "promo-unknown");
                    return;
                }
                this.async(() -> feature.redeem(player, code));
            }
        });
    }

    synchronized void redeem(Player player, ConfigurationSection code) {
        String name = code.getName().toUpperCase(Locale.ROOT);
        String expires = code.getString("expires", "");
        if (expires != null && !expires.isBlank()) {
            try {
                if (LocalDate.now().isAfter(LocalDate.parse(expires.trim()))) {
                    this.send(player, "promo-expired");
                    return;
                }
            } catch (RuntimeException ignored) {
                // неверная дата — без срока / bad date — no expiry
            }
        }
        String permission = code.getString("permission", "");
        if (permission != null && !permission.isBlank() && !player.hasPermission(permission)) {
            this.send(player, "no-permission");
            return;
        }
        UUID uuid = player.getUniqueId();
        int total = 0;
        int mine = 0;
        try {
            for (Rows.Record record : this.storage().records(KIND, null)) {
                if (name.equalsIgnoreCase(record.extra())) {
                    total++;
                    if (uuid.equals(record.uuid())) {
                        mine++;
                    }
                }
            }
        } catch (SQLException exception) {
            this.send(player, "promo-unknown");
            return;
        }
        int uses = code.getInt("uses", 0);
        if (uses > 0 && total >= uses) {
            this.send(player, "promo-used-up");
            return;
        }
        if (mine >= Math.max(1, code.getInt("per-player", 1))) {
            this.send(player, "promo-already");
            return;
        }
        Currency currency = this.currency(code.getString("currency", ""));
        BigDecimal amount = currency.scale(this.money(code, "amount", "0"));
        String group = currency.storageGroup(this.plugin.service().groupOf(uuid));
        List<String> items = code.getStringList("items"); // 1.6.0
        if ((amount.signum() > 0 || !items.isEmpty()) && this.plugin.noIncome(player, currency, group)) {
            return; // промокод на доллары — не в хабе / a dollar promo code — not in the hub
        }
        try {
            this.storage().addRecord(KIND, uuid, group, currency.id(), amount, name, 0L);
        } catch (SQLException exception) {
            this.send(player, "promo-unknown");
            return;
        }
        if (amount.signum() > 0) {
            this.accounts().deposit(uuid, currency, group, amount, TxType.PROMO, "promo", null, "promo " + name);
        }
        if (!items.isEmpty()) {
            new Prize(BigDecimal.ZERO, "", items, List.of(), "").give(this.plugin, uuid, player.getName(), this.plugin.service().groupOf(uuid), TxType.PROMO, "promo " + name);
        }
        ConsoleLine.run(this.plugin, code.getStringList("commands"), player.getName(), uuid);
        this.send(player, "promo-done", "%code%", name, "%amount%", items.isEmpty() ? currency.format(amount) : new Prize(amount, currency.id(), items, List.of(), "").describe(this.plugin, player));
        this.plugin.audit("promo " + name + " " + player.getName() + " " + amount.toPlainString());
    }
}

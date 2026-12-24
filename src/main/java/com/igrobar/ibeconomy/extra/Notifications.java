package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/**
 * «+500$» над хотбаром и звук монетки, когда приходят деньги. / "+500$" above the hotbar and a coin sound on income.
 */
public final class Notifications extends Feature {

    public Notifications(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "notifications";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Вызывается при любом изменении баланса. / Called on every balance change. */
    public void changed(UUID uuid, Currency currency, TxType type, BigDecimal oldBalance, BigDecimal newBalance) {
        if (!this.enabled || currency.id().endsWith("-bank")) {
            return;
        }
        BigDecimal delta = newBalance.subtract(oldBalance);
        boolean incomeOnly = this.config.getBoolean("income-only", true);
        if (delta.signum() == 0 || incomeOnly && delta.signum() < 0 || delta.abs().compareTo(this.money("min-amount", "0")) < 0) {
            return;
        }
        List<String> types = this.list("types");
        if (!types.isEmpty() && !types.contains(type.name())) {
            return;
        }
        if (type == TxType.JOB && this.plugin.extras().zones().quiet(uuid)) {
            return; // шахта и лес пишут сами / the mine and the forest write themselves
        }
        Player player = Bukkit.getPlayer(uuid);
        if (player == null) {
            return;
        }
        String key = delta.signum() > 0 ? "actionbar-income" : "actionbar-expense";
        this.plugin.tasks().player(player, () -> {
            if (this.config.getBoolean("actionbar", true)) {
                String text = this.plugin.lang().get(player, key, "%amount%", currency.format(delta.abs()), "%balance%", currency.format(newBalance));
                try {
                    player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(text));
                } catch (Throwable ignored) {
                    // старое ядро / old core
                }
            }
            String sound = this.config.getString("sound", "entity.experience_orb.pickup");
            if (sound != null && !sound.isBlank() && delta.signum() > 0) {
                try {
                    player.playSound(player.getLocation(), sound.toLowerCase(java.util.Locale.ROOT).replace("minecraft:", ""),
                            (float) this.config.getDouble("volume", 0.6), (float) this.config.getDouble("pitch", 1.4));
                } catch (Throwable ignored) {
                    // неверный звук / bad sound
                }
            }
        });
    }
}

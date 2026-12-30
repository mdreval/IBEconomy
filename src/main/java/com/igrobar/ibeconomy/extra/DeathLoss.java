package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

/**
 * Потеря денег при смерти (по картам): часть кошелька достаётся убийце, выпадает чеком или уходит в казну.
 * Money loss on death (per map): part of the wallet goes to the killer, drops as a banknote or goes to the treasury.
 */
public final class DeathLoss extends Feature implements Listener {

    public DeathLoss(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "death-loss";
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDeath(PlayerDeathEvent event) {
        if (!this.enabled || !this.plugin.settings().ownsMoney()) {
            return;
        }
        Player victim = event.getEntity();
        if (this.plugin.extras().arenas().counts(victim)) {
            return; // 1.6.0: на арене деньги остаются, там своя награда и ставки / in an arena the money stays: it has its own prize and stakes
        }
        Player killer = victim.getKiller();
        if (this.config.getBoolean("only-pvp", true) && (killer == null || killer.equals(victim))) {
            return;
        }
        if (victim.hasPermission("ibeconomy.deathloss.exempt")) {
            return;
        }
        String group = this.group(victim.getUniqueId());
        List<String> maps = this.list("maps");
        if (!maps.isEmpty() && !this.onMap(maps, group)) {
            return;
        }
        Currency currency = this.currency();
        String storage = currency.storageGroup(group);
        BigDecimal wallet = this.accounts().balance(victim.getUniqueId(), currency, storage);
        if (wallet.compareTo(this.money("min-balance", "0")) <= 0) {
            return;
        }
        BigDecimal loss = percent(wallet, this.money("percent", "10"));
        BigDecimal max = this.money("max", "0");
        if (max.signum() > 0) {
            loss = loss.min(max);
        }
        // 1.2.0: страховка снимает всю потерю или её часть. / Insurance covers all or part of the loss.
        BigDecimal cover = this.plugin.extras().insurance().cover(victim.getUniqueId());
        if (cover.signum() > 0) {
            BigDecimal saved = currency.scale(loss.multiply(cover));
            loss = loss.subtract(saved);
            if (saved.signum() > 0) {
                this.send(victim, "insurance-saved", "%amount%", currency.format(saved));
            }
        }
        loss = currency.scale(loss);
        if (loss.signum() <= 0) {
            return;
        }
        String target = this.config.getString("to", "killer").toLowerCase(Locale.ROOT);
        if (target.equals("killer") && (killer == null || killer.equals(victim))) {
            target = this.config.getString("no-killer", "banknote").toLowerCase(Locale.ROOT);
        }
        if (!this.accounts().withdraw(victim.getUniqueId(), currency, storage, loss, TxType.DEATH_LOSS, "death", killer == null ? null : killer.getUniqueId(),
                "death").success()) {
            return;
        }
        this.send(victim, "death-lost", "%amount%", currency.format(loss));
        switch (target) {
            case "killer" -> {
                this.accounts().deposit(killer.getUniqueId(), currency, storage, loss, TxType.DEATH_GAIN, "death", victim.getUniqueId(), "kill " + victim.getName());
                this.send(killer, "death-gained", "%amount%", currency.format(loss), "%player%", victim.getName());
            }
            case "banknote" -> {
                if (this.plugin.banknotes() == null) {
                    this.treasury().collect("death", currency, storage, loss, victim.getName());
                    return;
                }
                ItemStack note = this.plugin.banknotes().issue(victim, currency, loss, storage, victim.getName(), victim.getUniqueId());
                event.getDrops().add(note);
            }
            case "treasury" -> this.treasury().collect("death", currency, storage, loss, victim.getName());
            default -> {
                // none: деньги пропадают / money is gone
            }
        }
    }
}

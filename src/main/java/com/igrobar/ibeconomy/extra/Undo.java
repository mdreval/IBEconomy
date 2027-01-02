package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.sql.SQLException;
import org.bukkit.command.CommandSender;

/**
 * /eco undo &lt;номер&gt;: отменить операцию из истории (перевод — обе половины). Каждую операцию можно отменить один раз.
 * /eco undo &lt;id&gt;: revert an operation from the history (a transfer — both halves). Each one can be reverted once.
 */
public final class Undo extends Feature {

    public Undo(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "undo";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Вызывать в фоне. / Call in background. */
    public synchronized void undo(CommandSender sender, long id) {
        try {
            this.accounts().flush();
            Rows.TxEntry entry = this.storage().transaction(id);
            if (entry == null) {
                this.send(sender, "undo-not-found", "%id%", String.valueOf(id));
                return;
            }
            if (this.storage().getMeta("undo:" + id) != null) {
                this.send(sender, "undo-already", "%id%", String.valueOf(id));
                return;
            }
            Rows.Transaction tx = entry.tx();
            Currency currency = this.plugin.service().currencyManager().get(tx.currency());
            TxType type;
            try {
                type = TxType.valueOf(tx.type());
            } catch (IllegalArgumentException exception) {
                type = TxType.SET;
            }
            if (currency == null) {
                this.send(sender, "undo-unsupported", "%type%", this.plugin.lang().raw(this.plugin.lang().languageOf(sender), "tx-" + tx.type().toLowerCase(java.util.Locale.ROOT)));
                return;
            }
            String actor = sender.getName();
            String reason = "undo #" + id + " by " + actor;
            if (type == TxType.PAY_OUT || type == TxType.PAY_IN) {
                Rows.TxEntry other = this.storage().counterpart(entry, type == TxType.PAY_OUT ? "PAY_IN" : "PAY_OUT");
                if (other == null) {
                    this.send(sender, "undo-unsupported", "%type%", this.plugin.lang().raw(this.plugin.lang().languageOf(sender), "tx-" + tx.type().toLowerCase(java.util.Locale.ROOT)));
                    return;
                }
                Rows.TxEntry incoming = type == TxType.PAY_IN ? entry : other;
                Rows.TxEntry outgoing = type == TxType.PAY_OUT ? entry : other;
                Rows.Transaction in = incoming.tx();
                if (!this.accounts().withdraw(in.uuid(), currency, in.group(), in.amount(), TxType.UNDO, actor, outgoing.tx().uuid(), reason).success()) {
                    this.send(sender, "undo-not-enough", "%amount%", currency.format(in.amount()));
                    return;
                }
                this.accounts().deposit(outgoing.tx().uuid(), currency, outgoing.tx().group(), in.amount(), TxType.UNDO, actor, in.uuid(), reason);
                this.storage().setMeta("undo:" + incoming.id(), actor);
                this.storage().setMeta("undo:" + outgoing.id(), actor);
            } else if (type.direction() > 0) {
                if (!this.accounts().withdraw(tx.uuid(), currency, tx.group(), tx.amount(), TxType.UNDO, actor, null, reason).success()) {
                    this.send(sender, "undo-not-enough", "%amount%", currency.format(tx.amount()));
                    return;
                }
                this.storage().setMeta("undo:" + id, actor);
            } else if (type.direction() < 0) {
                this.accounts().deposit(tx.uuid(), currency, tx.group(), tx.amount(), TxType.UNDO, actor, null, reason);
                this.storage().setMeta("undo:" + id, actor);
            } else {
                this.send(sender, "undo-unsupported", "%type%", this.plugin.lang().raw(this.plugin.lang().languageOf(sender), "tx-" + tx.type().toLowerCase(java.util.Locale.ROOT)));
                return;
            }
            this.send(sender, "undo-tx-done", "%id%", String.valueOf(id), "%amount%", currency.format(tx.amount()));
            this.plugin.audit(actor + " reverted operation #" + id + " (" + tx.type() + " " + tx.amount().toPlainString() + " " + tx.currency() + ")");
        } catch (SQLException exception) {
            this.send(sender, "error", "%error%", exception.getMessage());
        }
    }
}

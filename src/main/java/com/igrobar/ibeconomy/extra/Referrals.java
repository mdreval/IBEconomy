package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Реферальная система: новичок пишет /referral <кто пригласил>. Когда новичок наиграет required-minutes,
 * награду получают оба. С одного IP (твинк) — нельзя. / Referrals: a newcomer types /referral <inviter>.
 * When the newcomer has played required-minutes, both get a reward. Not allowed from the same IP (an alt).
 * Запись: kind "referral", uuid — пригласивший, extra — "uuid новичка;имя;оплачено". / Record layout.
 */
public final class Referrals extends Feature {
    static final String KIND = "referral";
    static final String KEY = "referrer";
    /** Уже проверены в этом запуске. / Already checked this run. */
    private final java.util.Set<UUID> checked = java.util.concurrent.ConcurrentHashMap.newKeySet();

    public Referrals(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "referrals";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Уже сказал, кто его пригласил. / Has already told who invited them. */
    boolean told(UUID uuid) {
        return this.data(uuid, KEY) != null;
    }

    int invites(UUID referrer, boolean paidOnly) {
        int count = 0;
        try {
            for (Rows.Record record : this.storage().records(KIND, referrer)) {
                if (!paidOnly || record.extra() != null && record.extra().endsWith(";1")) {
                    count++;
                }
            }
        } catch (SQLException exception) {
            return 0;
        }
        return count;
    }

    @Override
    public List<BaseCommand> commands() {
        Referrals feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("referral"), this.commandAliases(List.of("ref", "invitedby")), "ibeconomy.referral") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0 && Windows.show(this.plugin, player, "referral", "")) {
                    return; // 1.5.7
                }
                if (args.length < 1) {
                    this.async(() -> feature.info(player, label));
                    return;
                }
                this.async(() -> feature.claim(player, args[0]));
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? filter(players(), args[0]) : List.of();
            }
        });
    }

    void info(Player player, String label) {
        Currency currency = this.currency();
        this.send(player, "ref-info", "%label%", label, "%minutes%", String.valueOf(this.config.getInt("required-minutes", 120)),
                "%reward%", currency.format(this.money("reward-referrer", "500")), "%newbie%", currency.format(this.money("reward-invitee", "250")),
                "%invited%", String.valueOf(this.invites(player.getUniqueId(), false)), "%paid%", String.valueOf(this.invites(player.getUniqueId(), true)));
    }

    synchronized void claim(Player player, String inviterName) {
        UUID uuid = player.getUniqueId();
        if (this.data(uuid, KEY) != null) {
            this.send(player, "ref-already");
            return;
        }
        int window = this.config.getInt("claim-within-minutes", 60);
        if (window > 0 && this.plugin.minutesPlayed(player) > window && !player.hasPermission("ibeconomy.referral.late")) {
            this.send(player, "ref-too-late", "%minutes%", String.valueOf(window));
            return;
        }
        @SuppressWarnings("deprecation")
        var known = this.plugin.service().find(inviterName);
        OfflinePlayer inviter = known == null ? null : Bukkit.getOfflinePlayer(known.uuid());
        if (inviter == null || inviter.getUniqueId().equals(uuid)) {
            this.send(player, "ref-unknown", "%player%", inviterName);
            return;
        }
        AltGuard alts = this.plugin.extras().altGuard();
        if (this.config.getBoolean("block-same-ip", true) && alts != null && alts.sameIp(uuid, inviter.getUniqueId())) {
            this.send(player, "ref-same-ip");
            this.plugin.audit("referral same ip " + player.getName() + " -> " + inviterName);
            return;
        }
        int max = this.config.getInt("max-per-player", 20);
        if (max > 0 && this.invites(inviter.getUniqueId(), false) >= max) {
            this.send(player, "ref-limit", "%player%", inviterName);
            return;
        }
        try {
            this.storage().addRecord(KIND, inviter.getUniqueId(), "", this.currency().id(), BigDecimal.ZERO, uuid + ";" + player.getName() + ";0", 0L);
        } catch (SQLException exception) {
            return;
        }
        this.data(uuid, KEY, inviter.getUniqueId().toString());
        this.checked.remove(uuid);
        this.send(player, "ref-saved", "%player%", inviterName, "%minutes%", String.valueOf(this.config.getInt("required-minutes", 120)));
        this.tell(inviter.getUniqueId(), "ref-new", "%player%", player.getName());
    }

    /** Раз в минуту: кто из новичков наиграл нужное время — платим. / Once a minute: pay for newcomers who played enough. */
    @Override
    public void minute() {
        int need = this.config.getInt("required-minutes", 120);
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (this.plugin.minutesPlayed(player) < need) {
                continue;
            }
            UUID uuid = player.getUniqueId();
            if (this.checked.add(uuid)) {
                this.plugin.tasks().async(() -> this.payout(player, uuid));
            }
        }
    }

    private synchronized void payout(Player player, UUID uuid) {
        String referrer = this.data(uuid, KEY);
        if (referrer == null || "paid".equals(this.data(uuid, "referral-paid"))) {
            return;
        }
        UUID inviter;
        try {
            inviter = UUID.fromString(referrer);
        } catch (IllegalArgumentException exception) {
            return;
        }
        Rows.Record found = null;
        try {
            for (Rows.Record record : this.storage().records(KIND, inviter)) {
                if (record.extra() != null && record.extra().startsWith(uuid + ";")) {
                    found = record;
                    break;
                }
            }
        } catch (SQLException exception) {
            return;
        }
        this.data(uuid, "referral-paid", "paid");
        if (found == null) {
            return;
        }
        try {
            String extra = found.extra();
            this.storage().updateRecord(found.id(), found.amount(), found.amount(), extra.substring(0, extra.length() - 1) + "1", 0L);
        } catch (SQLException ignored) {
            // отметка не обязательна / the mark is optional
        }
        Currency currency = this.currency();
        BigDecimal toInviter = this.money("reward-referrer", "500");
        BigDecimal toNewbie = this.money("reward-invitee", "250");
        String newbieGroup = currency.storageGroup(this.plugin.service().groupOf(uuid));
        String inviterGroup = currency.storageGroup(this.plugin.service().groupOf(inviter));
        if (toNewbie.signum() > 0) {
            this.accounts().deposit(uuid, currency, newbieGroup, toNewbie, TxType.REFERRAL, "referral", inviter, "referral bonus");
        }
        if (toInviter.signum() > 0) {
            this.accounts().deposit(inviter, currency, inviterGroup, toInviter, TxType.REFERRAL, "referral", uuid, "referral " + player.getName());
        }
        this.send(player, "ref-paid-newbie", "%amount%", currency.format(toNewbie));
        this.tell(inviter, "ref-paid", "%player%", player.getName(), "%amount%", currency.format(toInviter));
        for (String command : this.config.getStringList("commands")) {
            String line = command.replace("%player%", player.getName()).replace("%inviter%", String.valueOf(this.plugin.service().nameOf(inviter)));
            this.plugin.tasks().global(() -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), line));
        }
    }

    /** %ibeco_referrals% — приглашено; %ibeco_referrals_paid% — засчитано. / Invited; counted. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !(params.equals("referrals") || params.equals("referrals_paid"))) {
            return null;
        }
        return String.valueOf(this.invites(player.getUniqueId(), params.endsWith("_paid")));
    }
}

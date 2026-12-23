package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Казна клана или города: общий счёт создаётся сам по названию клана из плейсхолдера (SimpleClans, Towny и любые другие).
 * Снимать может только лидер; по желанию — налог с участников раз в N дней.
 * Clan or town bank: the shared account appears by the clan name from a placeholder (SimpleClans, Towny, any other plugin).
 * Only the leader can withdraw; optionally members pay a tax every N days.
 */
public final class Clans extends Feature {
    /** Название клана игрока (обновляется, пока он в сети). / Player's clan name (refreshed while online). */
    private final Map<UUID, String> clanOf = new ConcurrentHashMap<>();
    private final Map<UUID, Long> taxNext = new ConcurrentHashMap<>();

    public Clans(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.taxNext.remove(uuid);
    }

    @Override
    protected String path() {
        return "clans";
    }

    public static UUID accountId(String clan) {
        return UUID.nameUUIDFromBytes(("IBEconomy:clan:" + clan.toLowerCase(Locale.ROOT)).getBytes(StandardCharsets.UTF_8));
    }

    /** Название клана или null (поток игрока). / Clan name or null (player's thread). */
    String clan(Player player) {
        if (this.plugin.extras().clanSystem().active()) {
            Clan own = this.plugin.extras().clanSystem().clanOf(player.getUniqueId());
            return own == null ? null : own.name;
        }
        String raw = Papi.apply(player, this.config.getString("clan-placeholder", "%simpleclans_clan_tag%"));
        String clan = raw == null ? "" : com.igrobar.ibeconomy.util.Text.strip(raw).trim();
        if (clan.isEmpty() || clan.startsWith("%") || clan.equalsIgnoreCase("none") || clan.equals("-")) {
            this.clanOf.remove(player.getUniqueId());
            return null;
        }
        this.clanOf.put(player.getUniqueId(), clan);
        return clan;
    }

    boolean leader(Player player) {
        String value = Papi.apply(player, this.config.getString("leader-placeholder", "%simpleclans_is_leader%"));
        if (value == null) {
            return false;
        }
        String clean = com.igrobar.ibeconomy.util.Text.strip(value).trim();
        for (String accepted : this.config.getStringList("leader-values").isEmpty() ? List.of("yes", "true") : this.config.getStringList("leader-values")) {
            if (accepted.equalsIgnoreCase(clean)) {
                return true;
            }
        }
        return false;
    }

    void prepare(UUID id, String clan) {
        this.accounts().markNoStartingBalance(id);
        boolean hidden = !this.config.getBoolean("show-in-top", false);
        if (this.accounts().account(id).hiddenFromTop() != hidden) {
            this.accounts().setHiddenFromTop(id, hidden);
        }
        if (this.accounts().account(id).name() == null) {
            String name = "[" + clan + "]";
            this.accounts().setOnline(id, name.length() > 32 ? name.substring(0, 32) : name, false, null);
        }
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().player(player, () -> this.clan(player));
    }

    @Override
    public void minute() {
        if (!this.config.getBoolean("tax.enabled", false) || this.plugin.extras().clanSystem().active()) {
            return;
        }
        long now = System.currentTimeMillis();
        long every = Math.max(1, this.config.getLong("tax.every-days", 7)) * 86_400_000L;
        for (Player player : Bukkit.getOnlinePlayers()) {
            String clan = this.clanOf.get(player.getUniqueId());
            if (clan == null) {
                continue;
            }
            long next = this.taxNext.computeIfAbsent(player.getUniqueId(), uuid -> {
                long value = number(this.data(uuid, "clan-tax"), 0);
                if (value == 0) {
                    value = now + every;
                    this.data(uuid, "clan-tax", String.valueOf(value));
                }
                return value;
            });
            if (next > now) {
                continue;
            }
            Currency currency = this.currency();
            String group = currency.storageGroup(this.group(player.getUniqueId()));
            BigDecimal amount = currency.scale(this.money("tax.amount", "100"));
            UUID account = accountId(clan);
            this.prepare(account, clan);
            if (this.accounts().withdraw(player.getUniqueId(), currency, group, amount, TxType.CLAN_IN, "clan-tax", account, "clan tax " + clan).success()) {
                this.accounts().deposit(account, currency, group, amount, TxType.DEPOSIT, player.getName(), player.getUniqueId(), "clan tax");
                this.send(player, "clan-tax-paid", "%amount%", currency.format(amount), "%clan%", clan);
            } else {
                this.send(player, "clan-tax-failed", "%amount%", currency.format(amount), "%clan%", clan);
            }
            this.taxNext.put(player.getUniqueId(), now + every);
            this.data(player.getUniqueId(), "clan-tax", String.valueOf(now + every));
        }
    }

    @Override
    public List<BaseCommand> commands() {
        Clans clans = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("clanbank"), this.commandAliases(List.of("cbank")), "ibeconomy.clanbank") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                ClanSystem own = this.plugin.extras().clanSystem();
                if (own.active()) { // 1.5.2: свои кланы — их казна / the plugin's own clans — their bank
                    String[] full = new String[args.length + 1];
                    full[0] = "bank";
                    System.arraycopy(args, 0, full, 1, args.length);
                    own.command(player, own.commandName("clan"), full.length > 1 && full[1].equalsIgnoreCase("info") ? new String[] {"bank"} : full);
                    return;
                }
                if (!Papi.present()) {
                    this.send(sender, "clan-no-papi");
                    return;
                }
                String clan = clans.clan(player);
                if (clan == null) {
                    this.send(sender, "clan-none");
                    return;
                }
                UUID account = accountId(clan);
                Currency currency = clans.currency();
                String group = currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
                String action = args.length == 0 ? "info" : args[0].toLowerCase(Locale.ROOT);
                if (action.equals("deposit") || action.equals("withdraw")) {
                    if (args.length < 2) {
                        this.send(sender, "usage-clanbank", "%label%", label);
                        return;
                    }
                    boolean in = action.equals("deposit");
                    if (!in && !clans.leader(player)) {
                        this.send(sender, "clan-not-leader");
                        return;
                    }
                    if (clans.blocked(player) || in && !this.plugin.canSendMoney(player)) {
                        return;
                    }
                    BigDecimal amount = this.amount(sender, currency, args[1]);
                    if (amount == null) {
                        return;
                    }
                    this.async(() -> {
                        clans.prepare(account, clan);
                        UUID from = in ? player.getUniqueId() : account;
                        UUID to = in ? account : player.getUniqueId();
                        TxType type = in ? TxType.CLAN_IN : TxType.CLAN_OUT;
                        if (!clans.accounts().withdraw(from, currency, group, amount, in ? type : TxType.WITHDRAW, player.getName(), to, "clan " + clan).success()) {
                            this.send(sender, in ? "result-not-enough" : "clan-not-enough", "%balance%", currency.format(clans.accounts().balance(from, currency, group)));
                            return;
                        }
                        clans.accounts().deposit(to, currency, group, amount, in ? TxType.DEPOSIT : type, player.getName(), from, "clan " + clan);
                        this.send(sender, in ? "clan-deposited" : "clan-withdrawn", "%amount%", currency.format(amount), "%clan%", clan,
                                "%balance%", currency.format(clans.accounts().balance(account, currency, group)));
                    });
                    return;
                }
                this.async(() -> {
                    clans.prepare(account, clan);
                    this.send(sender, "clan-info", "%clan%", clan, "%balance%", currency.format(clans.accounts().balance(account, currency, group)));
                    this.raw(sender, "usage-clanbank", "%label%", label);
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("info", "deposit", "withdraw") : args.length == 2 ? List.of("100", "1000") : List.of();
            }
        });
    }

    /** %ibeco_clan_balance% (+ _formatted / _short), %ibeco_clan_name%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("clan_") || player == null) {
            return null;
        }
        String clan = this.clanOf.get(player.getUniqueId());
        if (unstyled(params).equals("clan_name")) {
            return clan == null ? "" : clan;
        }
        if (!unstyled(params).equals("clan_balance")) {
            return null;
        }
        Currency currency = this.currency();
        if (clan == null) {
            return style(currency, BigDecimal.ZERO, params);
        }
        return style(currency, this.accounts().balance(accountId(clan), currency, currency.storageGroup(this.group(player.getUniqueId()))), params);
    }
}

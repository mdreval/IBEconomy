package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Страховка: игрок платит взнос за N дней, и при смерти не теряет деньги (или теряет меньше — cover-percent).
 * Работает вместе с разделом death-money-loss. / Insurance: pay a premium for N days and lose no money on death
 * (or less — cover-percent). Works with the death-money-loss section.
 */
public final class Insurance extends Feature {
    static final String KEY = "insured-until";

    public Insurance(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "insurance";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    public long until(UUID uuid) {
        return number(this.data(uuid, KEY), 0L);
    }

    /** Какую часть потери снять (0..1). / Share of the loss that is covered (0..1). */
    public BigDecimal cover(UUID uuid) {
        if (!this.enabled || this.until(uuid) < System.currentTimeMillis()) {
            return BigDecimal.ZERO;
        }
        BigDecimal percent = this.money("cover-percent", "100").max(BigDecimal.ZERO).min(BigDecimal.valueOf(100));
        return percent.movePointLeft(2);
    }

    @Override
    public List<BaseCommand> commands() {
        Insurance feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("insurance"), this.commandAliases(List.of("insure")), "ibeconomy.insurance") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0 && Windows.show(this.plugin, player, "insurance", "")) {
                    return; // 1.5.7
                }
                Currency currency = feature.currency();
                BigDecimal perDay = feature.money("price-per-day", "100");
                int maxDays = Math.max(1, feature.config.getInt("max-days", 30));
                if (args.length < 2 || !args[0].equalsIgnoreCase("buy")) {
                    this.async(() -> {
                        long until = feature.until(player.getUniqueId());
                        if (until > System.currentTimeMillis()) {
                            this.send(sender, "insurance-active", "%left%", duration(until - System.currentTimeMillis()),
                                    "%cover%", feature.money("cover-percent", "100").stripTrailingZeros().toPlainString());
                        } else {
                            this.send(sender, "insurance-none");
                        }
                        this.raw(sender, "insurance-price", "%price%", currency.format(perDay), "%max%", String.valueOf(maxDays), "%label%", label,
                                "%cover%", feature.money("cover-percent", "100").stripTrailingZeros().toPlainString());
                    });
                    return;
                }
                long days = number(args[1], -1);
                if (days < 1 || days > maxDays) {
                    this.send(sender, "insurance-days", "%max%", String.valueOf(maxDays));
                    return;
                }
                if (feature.blocked(player)) {
                    return;
                }
                this.async(() -> {
                    UUID uuid = player.getUniqueId();
                    String group = currency.storageGroup(this.plugin.service().groupOf(uuid));
                    long now = System.currentTimeMillis();
                    long start = Math.max(now, feature.until(uuid));
                    if (start + days * 86_400_000L - now > maxDays * 86_400_000L) {
                        this.send(sender, "insurance-days", "%max%", String.valueOf(maxDays));
                        return;
                    }
                    BigDecimal price = currency.scale(perDay.multiply(BigDecimal.valueOf(days)));
                    if (!feature.accounts().withdraw(uuid, currency, group, price, TxType.INSURANCE, player.getName(), null, "insurance " + days + "d").success()) {
                        this.send(sender, "result-not-enough", "%balance%", currency.format(feature.accounts().balance(uuid, currency, group)));
                        return;
                    }
                    feature.treasury().collect("insurance", currency, group, price, "insurance " + player.getName());
                    long until = start + days * 86_400_000L;
                    feature.data(uuid, KEY, String.valueOf(until));
                    this.send(sender, "insurance-bought", "%days%", String.valueOf(days), "%price%", currency.format(price), "%left%", duration(until - now));
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return filter(List.of("buy"), args[0]);
                }
                return args.length == 2 ? filter(List.of("1", "3", "7", "14", "30"), args[1]) : List.of();
            }
        });
    }

    /** %ibeco_insurance% — сколько осталось или "-"; %ibeco_insured% — true/false. / Time left; insured flag. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !(params.equals("insurance") || params.equals("insured"))) {
            return null;
        }
        long left = this.until(player.getUniqueId()) - System.currentTimeMillis();
        if (params.equals("insured")) {
            return String.valueOf(left > 0);
        }
        return left > 0 ? duration(left) : "-";
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Регулярные платежи: раз в N дней с игроков с нужным правом списывается сумма (аренда привата, взнос, подписка).
 * Сумма может считаться из плейсхолдера (например, число блоков привата × цена). Не хватило денег — команды on-fail.
 * Recurring payments: every N days players with a permission pay (claim rent, fee, subscription).
 * The amount can come from a placeholder (e.g. claimed blocks × price). Not enough money — on-fail commands.
 * Данные: player_data "sub:&lt;id&gt;" = время следующего списания. / Data: next charge time.
 */
public final class Subscriptions extends Feature {
    private final Map<String, Long> next = new ConcurrentHashMap<>();

    record Plan(String id, String name, String permission, String currency, BigDecimal amount, String unitPlaceholder, BigDecimal perUnit,
                long everyMillis, boolean toTreasury, List<String> onSuccess, List<String> onFail, long retryMillis) {
    }

    public Subscriptions(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "subscriptions";
    }

    List<Plan> plans() {
        List<Plan> plans = new ArrayList<>();
        ConfigurationSection list = this.config.getConfigurationSection("list");
        if (list == null) {
            return plans;
        }
        for (String id : list.getKeys(false)) {
            ConfigurationSection plan = list.getConfigurationSection(id);
            if (plan == null) {
                continue;
            }
            BigDecimal amount = Money.parse(plan.getString("amount", "0"));
            BigDecimal perUnit = Money.parse(plan.getString("per-unit", "0"));
            plans.add(new Plan(id, plan.getString("name", id), plan.getString("permission", ""), plan.getString("currency", ""),
                    amount == null ? BigDecimal.ZERO : amount, plan.getString("unit-placeholder", ""), perUnit == null ? BigDecimal.ZERO : perUnit,
                    Math.max(1, plan.getLong("every-days", 7)) * 86_400_000L, "treasury".equalsIgnoreCase(plan.getString("to", "treasury")),
                    plan.getStringList("on-success"), plan.getStringList("on-fail"), Math.max(1, plan.getLong("retry-hours", 24)) * 3_600_000L));
        }
        return plans;
    }

    private long nextTime(UUID uuid, Plan plan) {
        return this.next.computeIfAbsent(uuid + ":" + plan.id(), key -> {
            String value = this.data(uuid, "sub:" + plan.id());
            if (value == null) {
                // первое списание — через полный срок после того, как игрок попал под подписку / first charge after a full period
                long first = System.currentTimeMillis() + plan.everyMillis();
                this.data(uuid, "sub:" + plan.id(), String.valueOf(first));
                return first;
            }
            return number(value, System.currentTimeMillis() + plan.everyMillis());
        });
    }

    private void setNext(UUID uuid, Plan plan, long time) {
        this.next.put(uuid + ":" + plan.id(), time);
        this.data(uuid, "sub:" + plan.id(), String.valueOf(time));
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().async(() -> this.next.keySet().removeIf(key -> key.startsWith(player.getUniqueId() + ":")));
    }

    @Override
    public void minute() {
        long now = System.currentTimeMillis();
        List<Plan> plans = this.plans();
        for (Player player : Bukkit.getOnlinePlayers()) {
            for (Plan plan : plans) {
                if (!plan.permission().isBlank() && !player.hasPermission(plan.permission())) {
                    continue;
                }
                if (this.nextTime(player.getUniqueId(), plan) > now) {
                    continue;
                }
                if (plan.unitPlaceholder().isBlank()) {
                    this.charge(player, plan, plan.amount());
                } else {
                    // плейсхолдеры читаем в потоке игрока / placeholders are read on the player's thread
                    this.plugin.tasks().player(player, () -> {
                        BigDecimal units = Money.parse(Papi.apply(player, plan.unitPlaceholder()).replaceAll("[^0-9.,-]", ""));
                        BigDecimal amount = plan.amount().add(units == null ? BigDecimal.ZERO : units.multiply(plan.perUnit()));
                        this.plugin.tasks().async(() -> this.charge(player, plan, amount));
                    });
                }
            }
        }
    }

    synchronized void charge(Player player, Plan plan, BigDecimal rawAmount) {
        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();
        if (this.nextTime(uuid, plan) > now) {
            return;
        }
        Currency currency = this.currency(plan.currency().isBlank() ? null : plan.currency());
        BigDecimal amount = currency.scale(rawAmount);
        String group = currency.storageGroup(this.group(uuid));
        boolean paid = amount.signum() <= 0
                || this.accounts().withdraw(uuid, currency, group, amount, TxType.SUBSCRIPTION, plan.id(), null, "subscription " + plan.id()).success();
        if (paid) {
            if (plan.toTreasury() && amount.signum() > 0) {
                this.treasury().collect("subscriptions", currency, group, amount, plan.id());
            }
            this.setNext(uuid, plan, now + plan.everyMillis());
            this.send(player, "sub-paid", "%name%", plan.name(), "%amount%", currency.format(amount), "%time%", duration(plan.everyMillis()));
            this.run(plan.onSuccess(), player, amount);
        } else {
            this.setNext(uuid, plan, now + plan.retryMillis());
            this.send(player, "sub-failed", "%name%", plan.name(), "%amount%", currency.format(amount));
            this.run(plan.onFail(), player, amount);
        }
    }

    private void run(List<String> commands, Player player, BigDecimal amount) {
        if (commands.isEmpty()) {
            return;
        }
        String name = player.getName();
        this.plugin.tasks().global(() -> {
            for (String command : commands) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command.replace("%player%", name).replace("%amount%", amount.toPlainString()));
            }
        });
    }

    @Override
    public List<BaseCommand> commands() {
        Subscriptions subscriptions = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("subscriptions"), this.commandAliases(List.of("subs")), "ibeconomy.subscriptions") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                this.async(() -> {
                    this.send(sender, "sub-header");
                    int count = 0;
                    for (Plan plan : subscriptions.plans()) {
                        if (!plan.permission().isBlank() && !player.hasPermission(plan.permission())) {
                            continue;
                        }
                        Currency currency = subscriptions.currency(plan.currency().isBlank() ? null : plan.currency());
                        String amount = plan.unitPlaceholder().isBlank() ? currency.format(plan.amount())
                                : currency.format(plan.amount()) + " + " + currency.format(plan.perUnit()) + " × " + plan.unitPlaceholder();
                        this.raw(sender, "sub-line", "%name%", plan.name(), "%amount%", amount,
                                "%time%", duration(subscriptions.nextTime(player.getUniqueId(), plan) - System.currentTimeMillis()));
                        count++;
                    }
                    if (count == 0) {
                        this.raw(sender, "sub-none");
                    }
                });
            }
        });
    }
}

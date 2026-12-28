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
                long everyMillis, boolean toTreasury, List<String> onSuccess, List<String> onFail, long retryMillis, List<String> maps) {
    }

    public Subscriptions(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.next.keySet().removeIf(key -> key.startsWith(uuid + ":"));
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
            if (plan == null || !plan.getBoolean("enabled", true)) {
                continue; // 1.4.4: enabled: false у платежа — выключен / a payment with enabled: false is off
            }
            BigDecimal amount = Money.parse(plan.getString("amount", "0"));
            BigDecimal perUnit = Money.parse(plan.getString("per-unit", "0"));
            plans.add(new Plan(id, plan.getString("name", id), plan.getString("permission", ""), plan.getString("currency", ""),
                    amount == null ? BigDecimal.ZERO : amount, plan.getString("unit-placeholder", ""), perUnit == null ? BigDecimal.ZERO : perUnit,
                    Math.max(1, plan.getLong("every-days", 7)) * 86_400_000L, "treasury".equalsIgnoreCase(plan.getString("to", "treasury")),
                    plan.getStringList("on-success"), plan.getStringList("on-fail"), Math.max(1, plan.getLong("retry-hours", 24)) * 3_600_000L,
                    plan.getStringList("maps").stream().filter(map -> map != null && !map.isBlank()).map(String::trim).toList()));
        }
        return plans;
    }

    long nextTime(UUID uuid, Plan plan) {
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
                        BigDecimal amount = this.total(player, plan);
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
        String group = this.chargeGroup(currency, this.group(uuid), plan);
        if (group == null) {
            return; // 1.4.3: игрок в хабе (no-income-maps) — спишем, когда зайдёт на карту / in the hub — charged on a real map
        }
        if (amount.signum() <= 0) {
            // 1.4.4: нечего платить (например, 0 приватов) — молча на следующий срок / nothing to pay — silently next period
            this.setNext(uuid, plan, now + plan.everyMillis());
            return;
        }
        boolean paid = this.accounts().withdraw(uuid, currency, group, amount, TxType.SUBSCRIPTION, plan.id(), null, "subscription " + plan.id()).success();
        if (paid) {
            if (plan.toTreasury() && amount.signum() > 0) {
                this.treasury().collect("subscriptions", currency, group, amount, plan.id());
            }
            this.setNext(uuid, plan, now + plan.everyMillis());
            this.send(player, "sub-paid", "%name%", this.name(player, plan), "%amount%", currency.format(amount), "%time%", duration(plan.everyMillis()));
            this.run(plan.onSuccess(), player, amount);
        } else {
            this.setNext(uuid, plan, now + plan.retryMillis());
            this.send(player, "sub-failed", "%name%", this.name(player, plan), "%amount%", currency.format(amount));
            this.run(plan.onFail(), player, amount);
        }
    }

    /** 1.4.4: название на языке игрока: {t:ключ} — текст из lang. / The name in the player's language: {t:key} — a lang text. */
    String name(Player player, Plan plan) {
        String name = plan.name();
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("^\\{t:([A-Za-z0-9_.-]+)}$").matcher(name.trim());
        return matcher.find() ? this.plugin.lang().get(player, matcher.group(1)) : com.igrobar.ibeconomy.util.Text.color(name);
    }

    /** Сумма для игрока: amount + per-unit × плейсхолдер (не подставился — 0 единиц). / The player's amount. */
    BigDecimal total(Player player, Plan plan) {
        if (plan.unitPlaceholder().isBlank()) {
            return plan.amount();
        }
        String placeholder = plan.unitPlaceholder().trim();
        String text;
        if (placeholder.matches("%ibeco_[a-z0-9_]+%") && this.plugin.extras() != null) {
            // 1.4.4: свои плейсхолдеры (%ibeco_privat_count%) — без PlaceholderAPI / own placeholders — no PlaceholderAPI needed
            text = this.plugin.extras().placeholder(player, placeholder.substring(7, placeholder.length() - 1));
        } else {
            text = Papi.apply(player, placeholder);
        }
        BigDecimal units = text == null || text.contains("%") ? null : Money.parse(text.replaceAll("[^0-9.,-]", ""));
        return plan.amount().add(units == null ? BigDecimal.ZERO : units.multiply(plan.perUnit()));
    }

    /**
     * 1.4.3: с какой карты списывать. maps задан — с карты из списка (своя, если игрок на ней, иначе первая), где бы игрок ни был.
     * maps пуст — с карты игрока, но не в хабе (no-income-maps): null — подождать. Общая валюта — общий баланс.
     * Which map pays. maps set — a listed map (the player's own if on it, else the first), wherever the player is.
     * maps empty — the player's map, but never the hub (no-income-maps): null — wait. A global currency — the global balance.
     */
    String chargeGroup(Currency currency, String current, Plan plan) {
        if (!currency.perWorldGroup()) {
            return currency.storageGroup(current);
        }
        if (!plan.maps().isEmpty()) {
            if (current != null && this.onMap(plan.maps(), current)) {
                return current;
            }
            String first = plan.maps().get(0);
            String resolved = this.plugin.service().groups().resolve(first);
            return resolved == null ? first : resolved;
        }
        return current == null || this.plugin.noIncome(currency, current) ? null : current;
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
                if (args.length == 0 && Windows.show(this.plugin, player, "subscriptions", "")) {
                    return; // 1.5.7
                }
                // 1.4.3: итоговая сумма игрока — плейсхолдеры читаем в его потоке; не подставился — только базовая сумма
                // 1.4.3: the player's total — placeholders on the player's thread; not resolved — the base amount only
                List<Plan> plans = new ArrayList<>();
                List<BigDecimal> totals = new ArrayList<>();
                for (Plan plan : subscriptions.plans()) {
                    if (!plan.permission().isBlank() && !player.hasPermission(plan.permission())) {
                        continue;
                    }
                    plans.add(plan);
                    totals.add(subscriptions.total(player, plan));
                }
                this.async(() -> {
                    this.send(sender, "sub-header");
                    for (int i = 0; i < plans.size(); i++) {
                        Plan plan = plans.get(i);
                        Currency currency = subscriptions.currency(plan.currency().isBlank() ? null : plan.currency());
                        this.raw(sender, "sub-line", "%name%", subscriptions.name(player, plan), "%amount%", currency.format(totals.get(i)),
                                "%time%", duration(subscriptions.nextTime(player.getUniqueId(), plan) - System.currentTimeMillis()));
                    }
                    if (plans.isEmpty()) {
                        this.raw(sender, "sub-none");
                    }
                });
            }
        });
    }
}

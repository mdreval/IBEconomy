package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Срочные вклады: деньги замораживаются на срок под процент. Забрал раньше — проценты сгорают.
 * Term deposits: money is locked for a term at interest. Closing early loses the interest.
 * Запись: amount = вклад, extra = "план;процент", until = конец срока. / Record layout.
 */
public final class TermDeposits extends Feature {
    public static final String KIND = "term";

    public TermDeposits(IBEconomy plugin) {
        super(plugin);
        this.window = new TermWindow(plugin, this);
    }

    @Override
    protected String path() {
        return "term-deposits";
    }

    private final TermWindow window;

    /** Из банка во вклады; «Назад» вернёт в банк. / From the bank to the deposits; Back returns to the bank. */
    public static void fromBank(IBEconomy plugin, Player player) {
        plugin.extras().mainMenu().cameFrom(player, "act:bank");
        Actions.run(plugin, player, "deposits");
    }

    int maxActive() {
        return this.config.getInt("max-active", 3);
    }

    boolean fromTreasury() {
        return this.config.getBoolean("interest-from-treasury", false);
    }

    record Plan(String id, long days, BigDecimal percent, BigDecimal min, BigDecimal max) {
    }

    List<Plan> plans() {
        List<Plan> plans = new ArrayList<>();
        ConfigurationSection section = this.config.getConfigurationSection("plans");
        if (section == null) {
            return plans;
        }
        for (String id : section.getKeys(false)) {
            ConfigurationSection plan = section.getConfigurationSection(id);
            if (plan != null) {
                plans.add(new Plan(id.toLowerCase(Locale.ROOT), Math.max(1, plan.getLong("days", 7)), this.money(plan, "percent", "0"),
                        this.money(plan, "min", "1"), this.money(plan, "max", "0")));
            }
        }
        return plans;
    }

    List<Rows.Record> deposits(UUID uuid) {
        try {
            return this.storage().records(KIND, uuid);
        } catch (SQLException exception) {
            return List.of();
        }
    }

    @Override
    public void minute() {
        if (!this.primary()) {
            return;
        }
        try {
            for (Rows.Record record : this.storage().recordsDue(KIND, System.currentTimeMillis())) {
                this.close(record, true);
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Term deposits: " + exception.getMessage());
        }
    }

    /** Закрыть вклад: с процентами (срок вышел) или без. / Close a deposit with or without interest. */
    boolean close(Rows.Record record, boolean matured) throws SQLException {
        if (!this.storage().deleteRecord(record.id())) {
            return false;
        }
        Currency currency = this.currency(record.currency());
        this.accounts().deposit(record.uuid(), currency, record.group(), record.amount(), TxType.TERM_CLOSE, "term", null, "term #" + record.id());
        BigDecimal interest = BigDecimal.ZERO;
        // на картах без дохода (хаб) проценты не начисляются / no interest on no-income maps (the hub)
        if (matured && !this.plugin.noIncome(currency, record.group())) {
            String[] parts = record.extra() == null ? new String[0] : record.extra().split(";");
            BigDecimal percent = parts.length > 1 ? new BigDecimal(parts[1]) : BigDecimal.ZERO;
            interest = currency.scale(percent(record.amount(), percent));
            if (interest.signum() > 0) {
                if (this.config.getBoolean("interest-from-treasury", false)) {
                    if (!this.treasury().pay(record.uuid(), currency, record.group(), interest, "term", "term #" + record.id() + " interest").success()) {
                        interest = BigDecimal.ZERO;
                    }
                } else {
                    this.accounts().deposit(record.uuid(), currency, record.group(), interest, TxType.INTEREST, "term", null, "term #" + record.id() + " interest");
                }
            }
        }
        this.tell(record.uuid(), matured ? "term-matured" : "term-closed", "%amount%", currency.format(record.amount()),
                "%interest%", currency.format(interest), "%id%", String.valueOf(record.id()));
        return true;
    }

    @Override
    public List<BaseCommand> commands() {
        TermDeposits terms = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("termdeposit"), this.commandAliases(List.of("term")), "ibeconomy.termdeposit") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                String action = args.length == 0 ? "window" : args[0].toLowerCase(Locale.ROOT);
                switch (action) {
                    case "open" -> this.open(player, label, args);
                    case "close" -> this.close(player, label, args);
                    case "window" -> {
                        // 1.5.7: окно вместо строк в чате; строки остались в /termdeposit list / a window instead of chat lines; those stay in /termdeposit list
                        if (!this.plugin.extras().windows().on()) {
                            this.async(() -> terms.list(player, label));
                        } else if (this.plugin.extras().mainMenu().dialogs(player)) {
                            this.async(() -> DialogScreens.deposits(this.plugin, player));
                        } else {
                            terms.window.open(player);
                        }
                    }
                    default -> this.async(() -> terms.list(player, label));
                }
            }

            private void open(Player player, String label, String[] args) {
                if (args.length < 3) {
                    this.send(player, "usage-term", "%label%", label);
                    return;
                }
                Plan plan = null;
                for (Plan candidate : terms.plans()) {
                    if (candidate.id().equalsIgnoreCase(args[1])) {
                        plan = candidate;
                    }
                }
                if (plan == null) {
                    this.send(player, "term-unknown-plan", "%plan%", args[1]);
                    return;
                }
                BigDecimal amount = this.amount(player, terms.currency(), args[2]);
                if (amount != null) {
                    terms.start(player, plan, amount, null);
                }
            }

            private void close(Player player, String label, String[] args) {
                if (args.length < 2) {
                    // без номера — список вкладов с кнопками / no id — the list of deposits with buttons
                    this.async(() -> terms.list(player, label));
                    return;
                }
                this.async(() -> {
                    long id = number(args[1].replace("#", ""), -1);
                    for (Rows.Record record : terms.deposits(player.getUniqueId())) {
                        if (record.id() == id) {
                            try {
                                terms.close(record, record.until() <= System.currentTimeMillis());
                            } catch (SQLException exception) {
                                this.send(player, "error", "%error%", exception.getMessage());
                            }
                            return;
                        }
                    }
                    this.send(player, "term-not-found", "%id%", args[1]);
                    terms.list(player, label);
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return List.of("list", "open", "close");
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("open")) {
                    List<String> ids = new ArrayList<>();
                    for (Plan plan : terms.plans()) {
                        ids.add(plan.id());
                    }
                    return ids;
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("close") && sender instanceof Player player) {
                    List<String> ids = new ArrayList<>();
                    for (Rows.Record record : terms.deposits(player.getUniqueId())) {
                        ids.add(String.valueOf(record.id()));
                    }
                    return ids;
                }
                return args.length == 3 ? List.of("1000", "10000") : List.of();
            }
        });
    }

    /** Открыть вклад: проверки, списание, запись; done — потом (окно). / Open a deposit: checks, the withdrawal, the record; done — afterwards (the window). */
    void start(Player player, Plan plan, BigDecimal amount, Runnable done) {
        if (this.blocked(player)) {
            return;
        }
        Currency currency = this.currency();
        if (amount.compareTo(plan.min()) < 0 || plan.max().signum() > 0 && amount.compareTo(plan.max()) > 0) {
            this.send(player, "term-limits", "%min%", currency.format(plan.min()), "%max%", plan.max().signum() > 0 ? currency.format(plan.max()) : "∞");
            return;
        }
        String group = currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
        if (this.plugin.noIncome(player, currency, group)) {
            return;
        }
        this.plugin.tasks().async(() -> {
            this.put(player, plan, amount, currency, group);
            if (done != null) {
                done.run();
            }
        });
    }

    private void put(Player player, Plan plan, BigDecimal amount, Currency currency, String group) {
        UUID uuid = player.getUniqueId();
        if (this.deposits(uuid).size() >= this.maxActive()) {
            this.send(player, "term-max", "%max%", String.valueOf(this.maxActive()));
            return;
        }
        if (!this.accounts().withdraw(uuid, currency, group, amount, TxType.TERM_OPEN, player.getName(), null, "term " + plan.id()).success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(uuid, currency, group)));
            return;
        }
        long id;
        try {
            id = this.storage().addRecord(KIND, uuid, group, currency.id(), amount, plan.id() + ";" + plan.percent().toPlainString(),
                    System.currentTimeMillis() + plan.days() * 86_400_000L);
        } catch (SQLException exception) {
            this.accounts().deposit(uuid, currency, group, amount, TxType.DEPOSIT, "refund", null, "term failed");
            this.send(player, "error", "%error%", exception.getMessage());
            return;
        }
        this.send(player, "term-opened", "%amount%", currency.format(amount), "%days%", String.valueOf(plan.days()),
                "%interest%", currency.format(currency.scale(percent(amount, plan.percent()))), "%id%", String.valueOf(id));
    }

    void list(Player player, String label) {
        Currency currency = this.currency();
        this.send(player, "term-plans");
        for (Plan plan : this.plans()) {
            this.raw(player, "term-plan-line", "%plan%", plan.id(), "%days%", String.valueOf(plan.days()), "%percent%", plan.percent().toPlainString(),
                    "%min%", currency.format(plan.min()), "%max%", plan.max().signum() > 0 ? currency.format(plan.max()) : "∞");
        }
        List<Rows.Record> deposits = this.deposits(player.getUniqueId());
        this.raw(player, "term-active", "%count%", String.valueOf(deposits.size()));
        for (Rows.Record record : deposits) {
            Currency recordCurrency = this.currency(record.currency());
            String[] parts = record.extra() == null ? new String[] {"?"} : record.extra().split(";");
            String text = this.plugin.lang().get(player, "term-line", "%id%", String.valueOf(record.id()), "%plan%", parts[0],
                    "%amount%", recordCurrency.format(record.amount()), "%time%", duration(record.until() - System.currentTimeMillis()),
                    "%map%", this.mapName(recordCurrency, record.group(), player));
            // кнопка «Закрыть» подставляет команду в чат: досрочное закрытие без процентов
            // the Close button puts the command into the chat: closing early pays no interest
            net.md_5.bungee.api.chat.TextComponent button = new net.md_5.bungee.api.chat.TextComponent(
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(" " + this.plugin.lang().get(player, "term-close-button")));
            button.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.SUGGEST_COMMAND,
                    "/" + label + " close " + record.id()));
            button.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                    new net.md_5.bungee.api.chat.hover.content.Text(this.plugin.lang().get(player, "term-close-hover"))));
            net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent(
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(text));
            line.addExtra(button);
            this.plugin.tasks().player(player, () -> player.spigot().sendMessage(line));
        }
        // после строк вкладов (они уходят в поток игрока) / after the deposit lines (they go to the player's thread)
        this.plugin.tasks().player(player, () -> this.raw(player, "usage-term", "%label%", label));
    }

    /** %ibeco_terms_count%, %ibeco_terms_total% (+ _formatted / _short). */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("terms_") || player == null) {
            return null;
        }
        List<Rows.Record> deposits = this.deposits(player.getUniqueId());
        String base = unstyled(params);
        if (base.equals("terms_count")) {
            return String.valueOf(deposits.size());
        }
        if (base.equals("terms_total")) {
            BigDecimal total = BigDecimal.ZERO;
            for (Rows.Record record : deposits) {
                total = total.add(record.amount());
            }
            return style(this.currency(), total, params);
        }
        return null;
    }
}

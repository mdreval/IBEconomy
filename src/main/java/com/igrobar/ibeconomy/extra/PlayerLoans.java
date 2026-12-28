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
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Займы между игроками под процент. Игрок предлагает (/lend), другой принимает (/lend accept).
 * В срок должник возвращает (/lend repay), после срока долг списывается с его денег автоматически.
 * Player-to-player loans at interest. One offers (/lend), the other accepts (/lend accept).
 * The borrower repays (/lend repay); after the due date the debt is taken from their money automatically.
 * Запись: kind "p2p", uuid — должник, amount — остаток, extra = "кредитор;сумма;вернуть;ник кредитора;ник должника".
 */
public final class PlayerLoans extends Feature {
    static final String KIND = "p2p";

    /** Предложение займа (живёт 2 минуты). / A loan offer (lives 2 minutes). */
    record Offer(UUID lender, String lenderName, UUID borrower, Currency currency, String group, BigDecimal amount, BigDecimal percent,
                 int days, long expires) {
        BigDecimal total() {
            return this.currency.scale(this.amount.add(Feature.percent(this.amount, this.percent)));
        }
    }

    private final Map<UUID, Offer> offers = new ConcurrentHashMap<>();
    private final Set<UUID> overdue = ConcurrentHashMap.newKeySet();
    /** Номера долгов для подсказок. / Debt numbers for tab completion. */
    final Map<UUID, List<String>> debtIds = new ConcurrentHashMap<>();

    public PlayerLoans(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "player-loans";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Предложение займа, которое ждёт ответа. / A loan offer waiting for an answer. */
    Offer offer(UUID borrower) {
        Offer offer = this.offers.get(borrower);
        return offer == null || offer.expires() < System.currentTimeMillis() ? null : offer;
    }

    static String[] parts(Rows.Record record) {
        String[] parts = record.extra() == null ? new String[0] : record.extra().split(";", 5);
        return parts.length == 5 ? parts : null;
    }

    /** Есть ли просроченный долг игроку (переводы запрещены). / Whether the player owes an overdue debt. */
    public boolean blocksTransfers(UUID uuid) {
        return this.enabled && this.config.getBoolean("overdue-blocks-transfers", true) && this.overdue.contains(uuid);
    }

    void refreshIds(UUID borrower) {
        List<String> ids = new ArrayList<>();
        for (Rows.Record record : this.debts(borrower)) {
            ids.add(String.valueOf(record.id()));
        }
        this.debtIds.put(borrower, ids);
    }

    List<Rows.Record> debts(UUID borrower) {
        try {
            return this.storage().records(KIND, borrower);
        } catch (SQLException exception) {
            return List.of();
        }
    }

    List<Rows.Record> credits(UUID lender) {
        List<Rows.Record> list = new ArrayList<>();
        try {
            for (Rows.Record record : this.storage().records(KIND, null)) {
                String[] parts = parts(record);
                if (parts != null && parts[0].equals(lender.toString())) {
                    list.add(record);
                }
            }
        } catch (SQLException ignored) {
            // пусто / empty
        }
        return list;
    }

    @Override
    public List<BaseCommand> commands() {
        PlayerLoans feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("lend"), this.commandAliases(List.of("p2ploan")), "ibeconomy.lend") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0 && Windows.show(this.plugin, sender, "lend", "")) {
                    return; // 1.5.7
                }
                String action = args.length == 0 ? "list" : args[0].toLowerCase(Locale.ROOT);
                switch (action) {
                    case "accept" -> this.async(() -> feature.accept(player));
                    case "deny" -> {
                        Offer offer = feature.offers.remove(player.getUniqueId());
                        this.send(sender, offer == null ? "lend-no-offer" : "lend-denied");
                        if (offer != null) {
                            feature.tell(offer.lender(), "lend-denied-lender", "%player%", player.getName());
                        }
                    }
                    case "repay" -> {
                        if (feature.blocked(player)) {
                            return;
                        }
                        this.async(() -> feature.repay(player, args.length >= 2 ? args[1] : null, args.length >= 3 ? args[2] : null));
                    }
                    case "list" -> this.async(() -> feature.list(player, label));
                    default -> {
                        if (args.length < 4) {
                            this.send(sender, "lend-usage", "%label%", label);
                            return;
                        }
                        feature.offer(player, label, args);
                    }
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                String first = args[0].toLowerCase(Locale.ROOT);
                if (args.length == 1) {
                    List<String> options = new ArrayList<>(List.of("accept", "deny", "repay", "list"));
                    for (String name : players()) {
                        if (!name.equalsIgnoreCase(sender.getName())) {
                            options.add(name);
                        }
                    }
                    return filter(options, args[0]);
                }
                if (first.equals("repay") && sender instanceof Player player) {
                    if (args.length == 2) {
                        // Номера своих долгов (обновляются в фоне). / Own debt numbers (refreshed in the background).
                        this.plugin.tasks().async(() -> feature.refreshIds(player.getUniqueId()));
                        return filter(feature.debtIds.getOrDefault(player.getUniqueId(), List.of()), args[1]);
                    }
                    return args.length == 3 ? filter(List.of("100", "500", "1000"), args[2]) : List.of();
                }
                if (List.of("accept", "deny", "list").contains(first)) {
                    return List.of();
                }
                return switch (args.length) {
                    case 2 -> filter(List.of("100", "500", "1000", "5000"), args[1]);
                    case 3 -> filter(List.of("5", "10", "15", "20"), args[2]);
                    case 4 -> filter(List.of("1", "3", "7", "14"), args[3]);
                    default -> List.of();
                };
            }
        });
    }

    void offer(Player lender, String label, String[] args) {
        Player borrower = Bukkit.getPlayerExact(args[0]);
        if (borrower == null || borrower.equals(lender)) {
            this.send(lender, "player-not-found", "%player%", args[0]);
            return;
        }
        Currency currency = this.currency();
        BigDecimal amount = com.igrobar.ibeconomy.util.Money.parse(args[1]);
        BigDecimal percent = com.igrobar.ibeconomy.util.Money.parse(args[2].replace("%", ""));
        long days = number(args[3], -1);
        BigDecimal maxPercent = this.money("max-percent", "30");
        int maxDays = Math.max(1, this.config.getInt("max-days", 14));
        if (amount == null || amount.signum() <= 0 || percent == null || percent.signum() < 0 || days < 1) {
            this.send(lender, "lend-usage", "%label%", label);
            return;
        }
        amount = currency.scale(amount);
        BigDecimal min = this.money("min-amount", "10");
        BigDecimal max = this.money("max-amount", "0");
        if (amount.compareTo(min) < 0 || max.signum() > 0 && amount.compareTo(max) > 0 || percent.compareTo(maxPercent) > 0 || days > maxDays) {
            this.send(lender, "lend-limits", "%min%", currency.format(min), "%max%", max.signum() > 0 ? currency.format(max) : "∞",
                    "%percent%", maxPercent.stripTrailingZeros().toPlainString(), "%days%", String.valueOf(maxDays));
            return;
        }
        if (this.blocked(lender) || !this.plugin.canSendMoney(lender)) {
            return;
        }
        String group = currency.storageGroup(this.plugin.service().groupOf(lender.getUniqueId()));
        Offer offer = new Offer(lender.getUniqueId(), lender.getName(), borrower.getUniqueId(), currency, group, amount, percent, (int) days,
                System.currentTimeMillis() + 120_000L);
        this.offers.put(borrower.getUniqueId(), offer);
        this.send(lender, "lend-sent", "%player%", borrower.getName(), "%amount%", currency.format(amount), "%total%", currency.format(offer.total()),
                "%days%", String.valueOf(days));
        this.send(borrower, "lend-offer", "%player%", lender.getName(), "%amount%", currency.format(amount), "%total%", currency.format(offer.total()),
                "%percent%", percent.stripTrailingZeros().toPlainString(), "%days%", String.valueOf(days),
                "%map%", this.plugin.groupDisplayName(group, borrower), "%label%", label);
        this.buttons(borrower, label);
    }

    /** Кнопки [Принять] [Отказаться] под предложением. / [Accept] [Deny] buttons under the offer. */
    private void buttons(Player borrower, String label) {
        net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent("");
        for (String[] button : new String[][] {{"lend-button-accept", "/" + label + " accept"}, {"lend-button-deny", "/" + label + " deny"}}) {
            net.md_5.bungee.api.chat.TextComponent part = new net.md_5.bungee.api.chat.TextComponent(
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(borrower, button[0]) + "  "));
            part.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, button[1]));
            line.addExtra(part);
        }
        this.plugin.tasks().player(borrower, () -> borrower.spigot().sendMessage(line));
    }

    synchronized void accept(Player borrower) {
        Offer offer = this.offers.remove(borrower.getUniqueId());
        if (offer == null || offer.expires() < System.currentTimeMillis()) {
            this.send(borrower, "lend-no-offer");
            return;
        }
        int maxActive = this.config.getInt("max-active-per-borrower", 3);
        if (maxActive > 0 && this.debts(borrower.getUniqueId()).size() >= maxActive) {
            this.send(borrower, "lend-too-many", "%max%", String.valueOf(maxActive));
            return;
        }
        Player lender = Bukkit.getPlayer(offer.lender());
        AltGuard alts = this.plugin.extras().altGuard();
        if (lender != null && alts != null && !alts.allow(lender, borrower.getUniqueId(), borrower.getName(), "lend")) {
            this.send(borrower, "lend-failed");
            return;
        }
        Currency currency = offer.currency();
        if (!this.accounts().withdraw(offer.lender(), currency, offer.group(), offer.amount(), TxType.P2P_LEND, offer.lenderName(), borrower.getUniqueId(),
                "loan to " + borrower.getName()).success()) {
            this.send(borrower, "lend-lender-poor", "%player%", offer.lenderName());
            this.tell(offer.lender(), "result-not-enough", "%balance%", currency.format(this.accounts().balance(offer.lender(), currency, offer.group())));
            return;
        }
        long due = System.currentTimeMillis() + offer.days() * 86_400_000L;
        BigDecimal total = offer.total();
        try {
            this.storage().addRecord(KIND, borrower.getUniqueId(), offer.group(), currency.id(), total,
                    offer.lender() + ";" + offer.amount().toPlainString() + ";" + total.toPlainString() + ";" + offer.lenderName() + ";" + borrower.getName(), due);
        } catch (SQLException exception) {
            this.accounts().deposit(offer.lender(), currency, offer.group(), offer.amount(), TxType.DEPOSIT, "refund", null, "loan refund");
            this.send(borrower, "lend-failed");
            return;
        }
        this.accounts().deposit(borrower.getUniqueId(), currency, offer.group(), offer.amount(), TxType.P2P_GET, offer.lenderName(), offer.lender(),
                "loan from " + offer.lenderName());
        this.send(borrower, "lend-accepted", "%player%", offer.lenderName(), "%amount%", currency.format(offer.amount()),
                "%total%", currency.format(total), "%days%", String.valueOf(offer.days()));
        this.tell(offer.lender(), "lend-accepted-lender", "%player%", borrower.getName(), "%amount%", currency.format(offer.amount()),
                "%total%", currency.format(total), "%days%", String.valueOf(offer.days()));
        this.plugin.audit("p2p loan " + offer.lenderName() + " -> " + borrower.getName() + " " + offer.amount().toPlainString());
    }

    void list(Player player, String label) {
        List<Rows.Record> debts = this.debts(player.getUniqueId());
        List<Rows.Record> credits = this.credits(player.getUniqueId());
        if (debts.isEmpty() && credits.isEmpty()) {
            this.send(player, "lend-empty", "%label%", label);
            return;
        }
        long now = System.currentTimeMillis();
        for (Rows.Record record : debts) {
            String[] parts = parts(record);
            Currency currency = this.currency(record.currency());
            String text = this.plugin.lang().get(player, "lend-debt-line", "%id%", String.valueOf(record.id()), "%player%", parts == null ? "?" : parts[3],
                    "%left%", currency.format(record.amount()), "%due%", record.until() > now ? duration(record.until() - now) : "!", "%label%", label);
            net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent(
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(text + " "));
            net.md_5.bungee.api.chat.TextComponent pay = new net.md_5.bungee.api.chat.TextComponent(
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(player, "lend-button-repay")));
            pay.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, "/" + label + " repay " + record.id()));
            line.addExtra(pay);
            this.plugin.tasks().player(player, () -> player.spigot().sendMessage(line));
        }
        for (Rows.Record record : credits) {
            String[] parts = parts(record);
            Currency currency = this.currency(record.currency());
            this.raw(player, "lend-credit-line", "%id%", String.valueOf(record.id()), "%player%", parts == null ? "?" : parts[4],
                    "%left%", currency.format(record.amount()), "%due%", record.until() > now ? duration(record.until() - now) : "!");
        }
    }

    synchronized void repay(Player player, String idText, String amountText) {
        List<Rows.Record> debts = this.debts(player.getUniqueId());
        Rows.Record record = null;
        long id = number(idText, -1);
        for (Rows.Record debt : debts) {
            if (id < 0 || debt.id() == id) {
                record = debt;
                break;
            }
        }
        if (record == null) {
            this.send(player, "lend-no-debt");
            return;
        }
        Currency currency = this.currency(record.currency());
        BigDecimal pay = record.amount();
        if (amountText != null) {
            BigDecimal wanted = com.igrobar.ibeconomy.util.Money.parse(amountText);
            if (wanted == null || wanted.signum() <= 0) {
                this.send(player, "invalid-amount");
                return;
            }
            pay = currency.scale(wanted.min(record.amount()));
        }
        if (!this.accounts().withdraw(player.getUniqueId(), currency, record.group(), pay, TxType.P2P_REPAY, player.getName(), null, "repay loan").success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, record.group())));
            return;
        }
        BigDecimal left = this.settle(record, pay);
        if (left == null) {
            this.accounts().deposit(player.getUniqueId(), currency, record.group(), pay, TxType.DEPOSIT, "refund", null, "repay refund");
            this.send(player, "lend-failed");
            return;
        }
        this.send(player, left.signum() > 0 ? "lend-repaid-part" : "lend-repaid", "%amount%", currency.format(pay), "%left%", currency.format(left));
    }

    /**
     * Записать оплату и отдать деньги кредитору. null — запись уже изменилась (гонка), деньги надо вернуть.
     * Record a payment and give the money to the lender. null — the record changed meanwhile; refund the payer.
     */
    private BigDecimal settle(Rows.Record record, BigDecimal pay) {
        String[] parts = parts(record);
        if (parts == null) {
            return null;
        }
        BigDecimal left = record.amount().subtract(pay);
        try {
            boolean ok = left.signum() <= 0 ? this.storage().deleteRecord(record.id())
                    : this.storage().updateRecord(record.id(), record.amount(), left, record.extra(), record.until());
            if (!ok) {
                return null;
            }
        } catch (SQLException exception) {
            return null;
        }
        UUID lender = UUID.fromString(parts[0]);
        Currency currency = this.currency(record.currency());
        this.accounts().deposit(lender, currency, record.group(), pay, TxType.P2P_RECEIVE, parts[4], record.uuid(), "loan repaid by " + parts[4]);
        this.tell(lender, "lend-received", "%player%", parts[4], "%amount%", currency.format(pay), "%left%", currency.format(left.max(BigDecimal.ZERO)));
        return left.max(BigDecimal.ZERO);
    }

    /** Раз в минуту: просроченные долги списываются с денег должника, сколько есть. / Overdue debts are collected. */
    @Override
    public void minute() {
        long now = System.currentTimeMillis();
        this.offers.values().removeIf(offer -> offer.expires() < now);
        if (!this.primary()) {
            return;
        }
        List<Rows.Record> due;
        try {
            due = this.storage().recordsDue(KIND, now);
        } catch (SQLException exception) {
            return;
        }
        Set<UUID> late = ConcurrentHashMap.newKeySet();
        for (Rows.Record record : due) {
            Currency currency = this.currency(record.currency());
            BigDecimal balance = this.accounts().balance(record.uuid(), currency, record.group());
            BigDecimal take = currency.scale(balance.min(record.amount()));
            if (take.signum() > 0 && this.accounts().withdraw(record.uuid(), currency, record.group(), take, TxType.P2P_REPAY, "auto", null, "overdue loan").success()) {
                BigDecimal left = this.settle(record, take);
                if (left == null) {
                    this.accounts().deposit(record.uuid(), currency, record.group(), take, TxType.DEPOSIT, "refund", null, "overdue refund");
                    late.add(record.uuid());
                } else if (left.signum() > 0) {
                    late.add(record.uuid());
                }
            } else {
                late.add(record.uuid());
            }
        }
        this.overdue.clear();
        this.overdue.addAll(late);
    }

    /** %ibeco_debt% — сколько игрок должен другим; %ibeco_lent% — сколько должны ему. / Owed to others; owed to them. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        String base = unstyled(params);
        if (player == null || !(base.equals("debt") || base.equals("lent"))) {
            return null;
        }
        BigDecimal sum = BigDecimal.ZERO;
        for (Rows.Record record : base.equals("debt") ? this.debts(player.getUniqueId()) : this.credits(player.getUniqueId())) {
            sum = sum.add(record.amount());
        }
        return style(this.currency(), sum, params);
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.7: вклады на срок окном: планы, выбор суммы, что вернётся в конце, свои вклады и «забрать раньше». Раньше всё писалось в чат.
 * 1.5.7: term deposits as a window: the plans, the amount, what comes back at the end, own deposits and taking one early. It used to be chat only.
 */
final class TermWindow {
    /** Места своих вкладов. / Where own deposits go. */
    private static final int[] OWN = {28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};

    private final IBEconomy plugin;
    private final TermDeposits terms;

    TermWindow(IBEconomy plugin, TermDeposits terms) {
        this.plugin = plugin;
        this.terms = terms;
    }

    /** Главное окно: сверху планы, ниже свои вклады. / The main window: the plans on top, own deposits below. */
    void open(Player player) {
        this.plugin.tasks().async(() -> {
            List<Rows.Record> own = this.terms.deposits(player.getUniqueId());
            this.plugin.tasks().player(player, () -> this.show(player, own));
        });
    }

    private void show(Player player, List<Rows.Record> own) {
        List<TermDeposits.Plan> plans = this.terms.plans();
        Currency currency = this.terms.currency();
        int max = this.terms.maxActive();
        int rows = own.size() > 7 ? 6 : 5;
        Menu menu = new Menu(rows, this.lang(player, "tw-title"));
        Look help = new Look(this.plugin, player).text("tw-help");
        if (this.plugin.bank() != null) {
            help.gap().text("tw-help-bank");
        }
        if (this.terms.fromTreasury()) {
            help.gap().text("tw-help-treasury");
        }
        menu.set(4, help.gap().text("tw-count", "%count%", String.valueOf(own.size()), "%max%", String.valueOf(max))
                .on(Material.KNOWLEDGE_BOOK, this.lang(player, "tw-help-name")), null);

        BigDecimal wallet = this.wallet(player, currency);
        for (int i = 0; i < Math.min(14, plans.size()); i++) {
            TermDeposits.Plan plan = plans.get(i);
            boolean full = own.size() >= max;
            boolean hub = this.plugin.noIncome(currency, currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId())));
            boolean poor = wallet.compareTo(plan.min()) < 0;
            Look look = new Look(this.plugin, player).gap().text("tw-plan-limits", "%min%", currency.format(plan.min()),
                    "%max%", plan.max().signum() > 0 ? currency.format(plan.max()) : "∞");
            BigDecimal example = this.clamp(plan, BigDecimal.valueOf(10000));
            look.text("tw-plan-example", "%amount%", currency.format(example), "%back%", currency.format(example.add(this.interest(currency, example, plan.percent()))));
            look.text("tw-wallet", "%color%", poor ? "&c" : "&a", "%amount%", currency.format(wallet));
            ItemStack icon = look.click(hub ? "tw-plan-hub" : full ? "tw-plan-full" : poor ? "tw-plan-poor" : "tw-plan-click").on(Material.CLOCK, this.name(player, plan));
            menu.set(place(i, plans.size()), hub || full || poor ? icon : Menu.glow(icon), hub || full || poor ? null : click -> this.amounts(click.player(), plan));
        }

        if (own.isEmpty()) {
            menu.set(31, Menu.item(Material.GRAY_DYE, this.lang(player, "dlg-term-none"), List.of(this.lang(player, "tw-none").split("\n"))), null);
        }
        for (int i = 0; i < Math.min(OWN.length, own.size()); i++) {
            Rows.Record record = own.get(i);
            menu.set(OWN[i], this.own(player, record).click("tw-own-click").on(Material.GOLD_INGOT, this.ownName(player, record)),
                    click -> this.early(click.player(), record));
        }
        if (this.plugin.bank() != null && player.hasPermission("ibeconomy.bank")) {
            menu.set(menu.size() - 1, new Look(this.plugin, player).text("tw-bank-lore").click("look-open").on(Material.GOLD_BLOCK, this.lang(player, "tw-bank")), click -> {
                this.plugin.extras().mainMenu().cameFrom(click.player(), "act:deposits");
                Actions.run(this.plugin, click.player(), "bank");
            });
        }
        menu.open(player);
    }

    /** Сколько положить: наименьшее, 25%, 50%, всё или своя сумма. / How much: the minimum, 25%, 50%, all or an own amount. */
    private void amounts(Player player, TermDeposits.Plan plan) {
        Currency currency = this.terms.currency();
        BigDecimal wallet = this.wallet(player, currency);
        Menu menu = new Menu(4, this.lang(player, "tw-amount-title"));
        menu.set(4, new Look(this.plugin, player).gap().text("tw-plan-limits", "%min%", currency.format(plan.min()),
                "%max%", plan.max().signum() > 0 ? currency.format(plan.max()) : "∞").text("tw-wallet", "%color%", "&a", "%amount%", currency.format(wallet))
                .on(Material.CLOCK, this.name(player, plan)), null);
        BigDecimal all = plan.max().signum() > 0 ? wallet.min(plan.max()) : wallet;
        this.choice(player, menu, 10, plan, plan.min(), "tw-min", Material.IRON_NUGGET);
        this.choice(player, menu, 12, plan, share(wallet, 25), "tw-quarter", Material.GOLD_NUGGET);
        this.choice(player, menu, 14, plan, share(wallet, 50), "tw-half", Material.GOLD_INGOT);
        this.choice(player, menu, 16, plan, all, all.compareTo(wallet) < 0 ? "tw-max" : "tw-all", Material.GOLD_BLOCK);
        menu.set(22, new Look(this.plugin, player).text("tw-own-sum-lore").click("tw-own-sum-click").on(Material.OAK_SIGN, this.lang(player, "tw-own-sum")), click -> {
            click.player().closeInventory();
            this.plugin.extras().chatInput().ask(click.player(), "tw-ask", text -> {
                BigDecimal typed = Money.parse(text);
                BigDecimal amount = typed == null ? BigDecimal.ZERO : currency.scale(typed);
                if (!this.fits(plan, amount)) {
                    this.plugin.lang().send(player, "term-limits", "%min%", currency.format(plan.min()), "%max%", plan.max().signum() > 0 ? currency.format(plan.max()) : "∞");
                    this.amounts(player, plan);
                } else if (this.wallet(player, currency).compareTo(amount) < 0) {
                    this.plugin.lang().send(player, "result-not-enough", "%balance%", currency.format(this.wallet(player, currency)));
                    this.amounts(player, plan);
                } else {
                    this.confirm(player, plan, amount);
                }
            }, "%min%", currency.format(plan.min()), "%max%", plan.max().signum() > 0 ? currency.format(plan.max()) : "∞");
        });
        menu.set(27, Menu.item(Material.ARROW, this.lang(player, "ah-back"), List.of()), click -> this.open(click.player()));
        menu.open(player);
    }

    private void choice(Player player, Menu menu, int slot, TermDeposits.Plan plan, BigDecimal raw, String key, Material icon) {
        Currency currency = this.terms.currency();
        BigDecimal amount = currency.scale(raw);
        if (!this.fits(plan, amount)) {
            boolean small = amount.compareTo(plan.min()) < 0;
            menu.set(slot, new Look(this.plugin, player).text(small ? "tw-small" : "tw-big", "%amount%", currency.format(amount),
                    "%limit%", currency.format(small ? plan.min() : plan.max())).on(Material.GRAY_DYE, this.lang(player, key)), null);
            return;
        }
        menu.set(slot, this.outcome(player, plan, amount).click("look-choose").on(icon, this.lang(player, key)), click -> this.confirm(click.player(), plan, amount));
    }

    /** Что вернётся и когда. / What comes back and when. */
    private Look outcome(Player player, TermDeposits.Plan plan, BigDecimal amount) {
        Currency currency = this.terms.currency();
        BigDecimal interest = this.interest(currency, amount, plan.percent());
        return new Look(this.plugin, player).gap().text("tw-outcome", "%amount%", currency.format(amount), "%interest%", currency.format(interest),
                "%back%", currency.format(amount.add(interest)), "%days%", String.valueOf(plan.days()));
    }

    private void confirm(Player player, TermDeposits.Plan plan, BigDecimal amount) {
        Menu menu = new Menu(3, this.lang(player, "menu-confirm-title")).noHome();
        menu.set(13, this.outcome(player, plan, amount).gap().text("tw-confirm-note").on(Material.CLOCK, this.name(player, plan)), null);
        menu.set(11, Menu.item(Material.LIME_WOOL, this.lang(player, "tw-yes"), List.of(this.lang(player, "tw-yes-lore").split("\n"))), click -> {
            click.player().closeInventory();
            this.terms.start(click.player(), plan, amount, () -> this.open(click.player()));
        });
        menu.set(15, Menu.item(Material.RED_WOOL, this.lang(player, "ah-back"), List.of(this.lang(player, "tw-no-lore"))), click -> this.amounts(click.player(), plan));
        menu.open(player);
    }

    /** Забрать раньше срока: сумма вернётся, прибавка сгорит. / Taking it early: the amount comes back, the bonus is lost. */
    private void early(Player player, Rows.Record record) {
        Currency currency = this.terms.currency(record.currency());
        Menu menu = new Menu(3, this.lang(player, "tw-early-title")).noHome();
        menu.set(13, this.own(player, record).on(Material.GOLD_INGOT, this.ownName(player, record)), null);
        menu.set(11, new Look(this.plugin, player).text("tw-early-lore", "%amount%", currency.format(record.amount()),
                "%interest%", currency.format(this.interest(currency, record.amount(), percentOf(record)))).on(Material.RED_WOOL, this.lang(player, "tw-early")), click -> {
            click.player().closeInventory();
            this.plugin.tasks().async(() -> {
                try {
                    this.terms.close(record, record.until() <= System.currentTimeMillis());
                } catch (SQLException exception) {
                    this.plugin.lang().send(click.player(), "error", "%error%", exception.getMessage());
                }
                this.open(click.player());
            });
        });
        menu.set(15, Menu.item(Material.LIME_WOOL, this.lang(player, "tw-keep"), List.of(this.lang(player, "tw-keep-lore"))), click -> this.open(click.player()));
        menu.open(player);
    }

    private Look own(Player player, Rows.Record record) {
        Currency currency = this.terms.currency(record.currency());
        BigDecimal interest = this.interest(currency, record.amount(), percentOf(record));
        long now = System.currentTimeMillis();
        double share = record.until() <= record.created() ? 1 : Math.max(0, Math.min(1, (now - record.created()) / (double) (record.until() - record.created())));
        return new Look(this.plugin, player).gap().text("tw-own-lore", "%amount%", currency.format(record.amount()), "%interest%", currency.format(interest),
                "%back%", currency.format(record.amount().add(interest)), "%time%", Look.time(this.plugin, player, record.until() - now),
                "%map%", this.terms.mapName(currency, record.group(), player)).raw(ProgressBar.of(share, null, true));
    }

    private String ownName(Player player, Rows.Record record) {
        return this.lang(player, "tw-own", "%id%", String.valueOf(record.id()), "%amount%", this.terms.currency(record.currency()).format(record.amount()));
    }

    private String name(Player player, TermDeposits.Plan plan) {
        return this.lang(player, "tw-plan", "%days%", String.valueOf(plan.days()), "%percent%", plan.percent().stripTrailingZeros().toPlainString());
    }

    private static BigDecimal percentOf(Rows.Record record) {
        String[] parts = record.extra() == null ? new String[0] : record.extra().split(";");
        return parts.length > 1 ? new BigDecimal(parts[1]) : BigDecimal.ZERO;
    }

    private BigDecimal interest(Currency currency, BigDecimal amount, BigDecimal percent) {
        return currency.scale(Feature.percent(amount, percent));
    }

    private BigDecimal wallet(Player player, Currency currency) {
        UUID uuid = player.getUniqueId();
        return this.plugin.service().accounts().balance(uuid, currency, currency.storageGroup(this.plugin.service().groupOf(uuid)));
    }

    private boolean fits(TermDeposits.Plan plan, BigDecimal amount) {
        return amount.signum() > 0 && amount.compareTo(plan.min()) >= 0 && (plan.max().signum() <= 0 || amount.compareTo(plan.max()) <= 0);
    }

    private BigDecimal clamp(TermDeposits.Plan plan, BigDecimal amount) {
        BigDecimal low = amount.max(plan.min());
        return plan.max().signum() > 0 ? low.min(plan.max()) : low;
    }

    private static BigDecimal share(BigDecimal wallet, int percent) {
        return wallet.multiply(BigDecimal.valueOf(percent)).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN);
    }

    /** До трёх планов — через клетку посередине, больше — подряд. / Up to three plans are spaced in the middle, more go in a row. */
    private static int place(int index, int count) {
        if (count <= 3) {
            return 14 - count + index * 2;
        }
        int line = index / 7;
        int inLine = Math.min(7, count - line * 7);
        return 9 * (line + 1) + (9 - inLine) / 2 + index % 7;
    }

    private String lang(Player player, String key, Object... placeholders) {
        return this.plugin.lang().get(player, key, placeholders);
    }
}

package com.igrobar.ibeconomy.extra;

import com.google.gson.JsonObject;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.entity.Player;

/**
 * 1.4.3: окна-диалоги для функций-форм (банк, вклады, обмен, лотерея, страховка, награды за голову, общие счета, цели,
 * ежедневная награда, топ). Кнопки выполняют обычные команды плагина — права и проверки те же. Окно показывается, только
 * если игроку можно (1.21.6+, MainMenu.dialogs), иначе работает старое меню-сундук или чат.
 * 1.4.3: dialog windows for form-like features. Buttons run the plugin's normal commands — same permissions and checks.
 * A window is shown only when the player can get one (1.21.6+), otherwise the old chest menu or chat works.
 */
public final class DialogScreens {
    private DialogScreens() {
    }

    /**
     * Открыть окно действия, если оно есть. false — окна нет, пусть работает обычное действие.
     * Open the action's window if there is one. false — no window, the normal action runs.
     */
    static boolean open(IBEconomy plugin, Player player, String action) {
        Extras extras = plugin.extras();
        if (extras == null || !extras.mainMenu().dialogs(player)) {
            return false;
        }
        String rest = action.contains(":") ? action.substring(action.indexOf(':') + 1).trim() : "";
        switch (Actions.base(action)) {
            case "bank" -> bank(plugin, player);
            case "deposits" -> {
                if (!extras.terms().enabled()) {
                    return false;
                }
                plugin.tasks().async(() -> deposits(plugin, player));
            }
            case "exchange" -> {
                if (plugin.settings().exchangeRates.isEmpty()) {
                    return false;
                }
                exchange(plugin, player);
            }
            case "lottery" -> {
                if (!extras.lottery().enabled()) {
                    return false;
                }
                plugin.tasks().async(() -> lottery(plugin, player));
            }
            case "insurance" -> {
                if (!extras.insurance().enabled()) {
                    return false;
                }
                insurance(plugin, player);
            }
            case "bounty" -> {
                if (!extras.bounties().enabled()) {
                    return false;
                }
                bounty(plugin, player);
            }
            case "account" -> account(plugin, player);
            case "goals" -> {
                if (!extras.serverGoals().enabled()) {
                    return false;
                }
                goals(plugin, player, rest);
            }
            case "daily" -> {
                if (!extras.daily().enabled()) {
                    return false;
                }
                plugin.tasks().async(() -> daily(plugin, player));
            }
            case "top" -> {
                if (!rest.isEmpty()) {
                    return false; // top:<валюта>:<карта> — меню топа / the top menu
                }
                plugin.tasks().async(() -> top(plugin, player));
            }
            default -> {
                return false;
            }
        }
        return true;
    }

    private static MainMenu menu(IBEconomy plugin) {
        return plugin.extras().mainMenu();
    }

    private static String t(IBEconomy plugin, Player player, String key, Object... placeholders) {
        return plugin.lang().get(player, key, placeholders);
    }

    // ------------------------------------------------------------------ bank

    /** Банк: уровень, вклад, проценты; положить / снять (с полем суммы), всё, повысить уровень. / The bank window. */
    public static void bank(IBEconomy plugin, Player player) {
        var bank = plugin.bank();
        if (bank == null) {
            Actions.run(plugin, player, "command:" + Actions.core(plugin, "bank", "bank"));
            return;
        }
        plugin.tasks().async(() -> {
            Currency wallet = bank.walletCurrency();
            UUID uuid = player.getUniqueId();
            Object[] info = bank.summary(uuid);
            String body = t(plugin, player, "dlg-bank-body", "%level%", String.valueOf(info[0]), "%saved%", wallet.format(bank.saved(uuid)),
                    "%capacity%", wallet.format((BigDecimal) info[1]), "%interest%", String.valueOf(info[2]),
                    "%minutes%", String.valueOf(plugin.settings().bankInterestMinutes),
                    "%wallet%", wallet.format(plugin.service().balance(uuid, wallet)));
            String label = Actions.core(plugin, "bank", "bank");
            plugin.tasks().player(player, () -> {
                MainMenu menu = menu(plugin);
                List<JsonObject> buttons = new ArrayList<>();
                buttons.add(menu.commandButton(t(plugin, player, "dlg-deposit"), null, menu.menuCommand() + " form bank-deposit"));
                buttons.add(menu.commandButton(t(plugin, player, "dlg-withdraw"), null, menu.menuCommand() + " form bank-withdraw"));
                buttons.add(menu.commandButton(t(plugin, player, "dlg-deposit-all"), null, label + " deposit all"));
                buttons.add(menu.commandButton(t(plugin, player, "dlg-withdraw-all"), null, label + " withdraw all"));
                if (info[3] != null) {
                    buttons.add(menu.commandButton(t(plugin, player, "dlg-upgrade", "%cost%", wallet.format((BigDecimal) info[3])), null, label + " upgrade"));
                }
                menu.window(player, t(plugin, player, "action-bank"), body, buttons, menu.menuCommand());
            });
        });
    }

    // ------------------------------------------------------------------ term deposits

    static void deposits(IBEconomy plugin, Player player) {
        TermDeposits terms = plugin.extras().terms();
        Currency currency = terms.currency();
        String label = Actions.label(terms, "termdeposit");
        StringBuilder body = new StringBuilder();
        List<String[]> plans = new ArrayList<>();
        for (TermDeposits.Plan plan : terms.plans()) {
            body.append(t(plugin, player, "dlg-term-plan", "%plan%", plan.id(), "%days%", String.valueOf(plan.days()),
                    "%percent%", plan.percent().stripTrailingZeros().toPlainString(), "%min%", currency.format(plan.min()))).append('\n');
            plans.add(new String[] {plan.id(), plan.id() + " (" + plan.days() + "d, +" + plan.percent().stripTrailingZeros().toPlainString() + "%)"});
        }
        List<Rows.Record> open = terms.deposits(player.getUniqueId());
        if (open.isEmpty()) {
            body.append(t(plugin, player, "dlg-term-none"));
        }
        plugin.tasks().player(player, () -> {
            MainMenu menu = menu(plugin);
            List<JsonObject> buttons = new ArrayList<>();
            if (!plans.isEmpty()) {
                buttons.add(menu.commandButton(t(plugin, player, "dlg-term-open"), null, menu.menuCommand() + " form term-open"));
            }
            for (Rows.Record record : open) {
                long left = record.until() - System.currentTimeMillis();
                buttons.add(menu.commandButton(t(plugin, player, "dlg-term-close", "%id%", String.valueOf(record.id()),
                        "%amount%", currency.format(record.amount())), left > 0 ? t(plugin, player, "dlg-term-left", "%time%", Feature.duration(left)) : null,
                        label + " close " + record.id()));
            }
            menu.window(player, t(plugin, player, "action-deposits"), body.toString().trim(), buttons, menu.menuCommand());
        });
    }

    // ------------------------------------------------------------------ forms

    /**
     * Окна с полями, которые открывают кнопки (/ibmenu form &lt;id&gt;). false — нет такой формы.
     * Form windows opened by buttons (/ibmenu form &lt;id&gt;). false — no such form.
     */
    static boolean form(IBEconomy plugin, Player player, String id) {
        MainMenu menu = menu(plugin);
        if (!menu.dialogs(player)) {
            return false;
        }
        String amount = t(plugin, player, "menu-input-amount");
        String back = menu.menuCommand();
        Extras extras = plugin.extras();
        switch (id) {
            case "bank-deposit", "bank-withdraw" -> {
                String label = Actions.core(plugin, "bank", "bank");
                menu.formWindow(player, t(plugin, player, id.equals("bank-deposit") ? "dlg-deposit" : "dlg-withdraw"), null,
                        List.of(MainMenu.textInput("amount", amount, "")),
                        label + (id.equals("bank-deposit") ? " deposit" : " withdraw") + " $(amount)", back + " open bank");
            }
            case "term-open" -> {
                TermDeposits terms = extras.terms();
                List<String[]> plans = new ArrayList<>();
                for (TermDeposits.Plan plan : terms.plans()) {
                    plans.add(new String[] {plan.id(), plan.id() + " (" + plan.days() + "d, +" + plan.percent().stripTrailingZeros().toPlainString() + "%)"});
                }
                if (plans.isEmpty()) {
                    return false;
                }
                menu.formWindow(player, t(plugin, player, "dlg-term-open"), null,
                        List.of(MainMenu.optionInput("plan", t(plugin, player, "menu-input-plan"), plans), MainMenu.textInput("amount", amount, "")),
                        Actions.label(terms, "termdeposit") + " open $(plan) $(amount)", back + " open deposits");
            }
            case "bounty-set" -> menu.formWindow(player, t(plugin, player, "dlg-bounty-set"), null,
                    List.of(MainMenu.textInput("player", t(plugin, player, "menu-input-player"), ""), MainMenu.textInput("amount", amount, "")),
                    Actions.label(extras.bounties(), "bounty") + " set $(player) $(amount)", back + " open bounty");
            case "account-create" -> menu.formWindow(player, t(plugin, player, "dlg-account-create"), null,
                    List.of(MainMenu.textInput("name", t(plugin, player, "menu-input-name"), "")),
                    Actions.core(plugin, "account", "account") + " create $(name)", back + " open account");
            case "account-deposit", "account-withdraw" -> menu.formWindow(player,
                    t(plugin, player, id.equals("account-deposit") ? "dlg-account-deposit" : "dlg-account-withdraw"), null,
                    List.of(MainMenu.textInput("name", t(plugin, player, "menu-input-name"), ""), MainMenu.textInput("amount", amount, "")),
                    Actions.core(plugin, "account", "account") + (id.equals("account-deposit") ? " deposit" : " withdraw") + " $(name) $(amount)",
                    back + " open account");
            default -> {
                if (id.startsWith("goal:")) {
                    String goal = id.substring(5);
                    menu.formWindow(player, t(plugin, player, "dlg-goal", "%goal%", goal), null, List.of(MainMenu.textInput("amount", amount, "")),
                            Actions.label(extras.serverGoals(), "goal") + " give " + goal + " $(amount)", back + " open goals");
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------ exchange

    static void exchange(IBEconomy plugin, Player player) {
        MainMenu menu = menu(plugin);
        List<String[]> pairs = new ArrayList<>();
        StringBuilder body = new StringBuilder();
        for (Map.Entry<String, String> rate : plugin.settings().exchangeRates.entrySet()) {
            String[] ids = rate.getKey().split("-", 2);
            Currency from = plugin.service().currencyManager().get(ids[0]);
            Currency to = ids.length > 1 ? plugin.service().currencyManager().get(ids[1]) : null;
            if (from != null && to != null) {
                pairs.add(new String[] {from.id() + " " + to.id(), from.namePlural() + " → " + to.namePlural()});
                body.append(t(plugin, player, "dlg-exchange-rate", "%from%", from.namePlural(), "%to%", to.namePlural(), "%rate%", rate.getValue())).append('\n');
            }
        }
        if (pairs.isEmpty()) {
            Actions.run(plugin, player, "exchange");
            return;
        }
        menu.formWindow(player, t(plugin, player, "action-exchange"), body.toString().trim(),
                List.of(MainMenu.optionInput("pair", t(plugin, player, "menu-input-pair"), pairs),
                        MainMenu.textInput("amount", t(plugin, player, "menu-input-amount"), "")),
                Actions.core(plugin, "exchange", "exchange") + " $(pair) $(amount)", menu.menuCommand());
    }

    // ------------------------------------------------------------------ lottery, insurance, bounty, account, goals

    static void lottery(IBEconomy plugin, Player player) {
        Lottery lottery = plugin.extras().lottery();
        Currency currency = lottery.currency();
        String group = currency.storageGroup(plugin.service().groupOf(player.getUniqueId()));
        String body = t(plugin, player, "dlg-lottery-body", "%pot%", currency.format(lottery.pot(group)), "%map%", lottery.mapName(currency, group, player));
        String label = Actions.label(lottery, "lottery");
        plugin.tasks().player(player, () -> {
            MainMenu menu = menu(plugin);
            List<JsonObject> buttons = new ArrayList<>();
            for (int count : new int[] {1, 5, 10}) {
                buttons.add(menu.commandButton(t(plugin, player, "suggest-lottery", "%count%", String.valueOf(count)), null, label + " buy " + count));
            }
            buttons.add(menu.commandButton(t(plugin, player, "dlg-info"), null, label));
            menu.window(player, t(plugin, player, "action-lottery"), body, buttons, menu.menuCommand());
        });
    }

    static void insurance(IBEconomy plugin, Player player) {
        Insurance insurance = plugin.extras().insurance();
        MainMenu menu = menu(plugin);
        String label = Actions.label(insurance, "insurance");
        int max = Math.max(1, insurance.config.getInt("max-days", 30));
        List<JsonObject> buttons = new ArrayList<>();
        List<Integer> seen = new ArrayList<>();
        for (int days : new int[] {1, 3, 7, 14, max}) {
            if (days <= max && !seen.contains(days)) {
                seen.add(days);
                buttons.add(menu.commandButton(t(plugin, player, "suggest-insurance", "%days%", String.valueOf(days)), null, label + " buy " + days));
            }
        }
        buttons.add(menu.commandButton(t(plugin, player, "dlg-info"), null, label));
        menu.window(player, t(plugin, player, "action-insurance"), null, buttons, menu.menuCommand());
    }

    static void bounty(IBEconomy plugin, Player player) {
        MainMenu menu = menu(plugin);
        String label = Actions.label(plugin.extras().bounties(), "bounty");
        menu.window(player, t(plugin, player, "action-bounty"), null, List.of(
                menu.commandButton(t(plugin, player, "dlg-bounty-set"), null, menu.menuCommand() + " form bounty-set"),
                menu.commandButton(t(plugin, player, "dlg-bounty-list"), null, label + " list")), menu.menuCommand());
    }

    static void account(IBEconomy plugin, Player player) {
        MainMenu menu = menu(plugin);
        String label = Actions.core(plugin, "account", "account");
        menu.window(player, t(plugin, player, "action-account"), null, List.of(
                menu.commandButton(t(plugin, player, "dlg-account-create"), null, menu.menuCommand() + " form account-create"),
                menu.commandButton(t(plugin, player, "dlg-account-deposit"), null, menu.menuCommand() + " form account-deposit"),
                menu.commandButton(t(plugin, player, "dlg-account-withdraw"), null, menu.menuCommand() + " form account-withdraw"),
                menu.commandButton(t(plugin, player, "dlg-info"), null, label)), menu.menuCommand());
    }

    static void goals(IBEconomy plugin, Player player, String only) {
        MainMenu menu = menu(plugin);
        List<JsonObject> buttons = new ArrayList<>();
        for (String id : plugin.extras().serverGoals().ids()) {
            if (only.isEmpty() || only.equalsIgnoreCase(id)) {
                buttons.add(menu.commandButton(t(plugin, player, "dlg-goal", "%goal%", id), null, menu.menuCommand() + " form goal:" + id));
            }
        }
        buttons.add(menu.commandButton(t(plugin, player, "dlg-info"), null, Actions.label(plugin.extras().serverGoals(), "goal")));
        menu.window(player, t(plugin, player, "action-goals"), null, buttons, menu.menuCommand());
    }

    // ------------------------------------------------------------------ daily, top

    static void daily(IBEconomy plugin, Player player) {
        Daily daily = plugin.extras().daily();
        long[] state = daily.state(player.getUniqueId());
        long wait = daily.waitLeft(player.getUniqueId());
        String body = t(plugin, player, "dlg-daily-streak", "%streak%", String.valueOf(state[1])) + "\n"
                + (wait <= 0 ? t(plugin, player, "dlg-daily-ready") : t(plugin, player, "dlg-daily-wait", "%time%", Feature.duration(wait)));
        String label = Actions.label(daily, "daily");
        plugin.tasks().player(player, () -> {
            MainMenu menu = menu(plugin);
            List<JsonObject> buttons = new ArrayList<>();
            if (wait <= 0) {
                buttons.add(menu.commandButton(t(plugin, player, "dlg-daily-claim"), null, label));
            }
            menu.window(player, t(plugin, player, "action-daily"), body, buttons, menu.menuCommand());
        });
    }

    static void top(IBEconomy plugin, Player player) {
        Currency currency = plugin.service().currencyManager().primary();
        String group = currency.storageGroup(plugin.service().groupOf(player.getUniqueId()));
        List<Rows.Top> rows = plugin.top().top(currency, group);
        StringBuilder body = new StringBuilder();
        int position = 0;
        for (Rows.Top row : rows) {
            if (++position > 10) {
                break;
            }
            body.append(t(plugin, player, "dlg-top-line", "%pos%", String.valueOf(position), "%name%", row.name() == null ? "?" : row.name(),
                    "%balance%", currency.format(row.balance()))).append('\n');
        }
        if (position == 0) {
            body.append(t(plugin, player, "dlg-top-none"));
        }
        plugin.tasks().player(player, () -> {
            MainMenu menu = menu(plugin);
            menu.window(player, t(plugin, player, "action-top") + " · " + plugin.groupDisplayName(group, player), body.toString().trim(),
                    List.of(menu.commandButton(t(plugin, player, "dlg-top-full"), null, menu.menuCommand() + " chest top")), menu.menuCommand());
        });
    }
}

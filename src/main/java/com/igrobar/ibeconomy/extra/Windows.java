package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.feature.SharedAccounts;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.7: окна вместо «напишите команду в чат»: обмен, лотерея, кредит, займы игрокам, страховка, общие счета, цели сервера, деньги между
 * картами, зал славы, призы за топы, приглашения, монеты, чеки, запрос денег. Окно само выполняет ту же команду, поэтому команды работают
 * как раньше и все проверки одни и те же. menu.windows: false — по-старому, в чате.
 * 1.5.7: windows instead of "write a command in the chat": exchange, lottery, loan, loans between players, insurance, shared accounts, server
 * goals, money between maps, the hall of fame, top prizes, invites, coins, banknotes, money requests. A window runs the very same command, so
 * the commands work as before and every check is shared. menu.windows: false — the old way, in the chat.
 */
public final class Windows {
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);
    private static final int[] INNER = Auction.INNER;

    private final IBEconomy plugin;

    Windows(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private Extras x() {
        return this.plugin.extras();
    }

    /** Открыть окно; false — окна нет или они выключены: пусть отвечает чат. / Open a window; false — none or switched off: the chat answers. */
    public static boolean show(IBEconomy plugin, org.bukkit.command.CommandSender sender, String name, String rest) {
        return sender instanceof Player player && plugin.extras() != null && plugin.extras().windows().open(player, name, rest);
    }

    boolean on() {
        return this.plugin.getConfig().getBoolean("menu.windows", true);
    }

    boolean open(Player player, String name, String rest) {
        if (!this.on()) {
            return false;
        }
        if (DialogScreens.open(this.plugin, player, rest == null || rest.isBlank() ? name : name + ":" + rest)) {
            return true;
        }
        Consumer<Player> window = switch (name) {
            case "exchange" -> this::exchange;
            case "account" -> this::accounts;
            case "lottery" -> p -> this.lottery(p, rest);
            case "goals" -> this::goals;
            case "insurance" -> this::insurance;
            case "referral" -> this::referral;
            case "loan" -> this::loan;
            case "lend" -> this::lend;
            case "mapmoney" -> this::mapMoney;
            case "halloffame" -> p -> this.fame(p, rest, 0);
            case "toprewards" -> this::prizes;
            case "coins" -> this::coins;
            case "banknote" -> this::banknotes;
            case "payrequest" -> this::request;
            case "subscriptions" -> this::subscriptions;
            case "treasury" -> this::treasury;
            case "trade" -> p -> this.pick(p, this.t(p, "ww-trade-who"), (q, who) -> {
                q.closeInventory();
                this.run(q, this.x().trade(), who);
            }, false, null, 0);
            default -> null;
        };
        if (window == null) {
            return false;
        }
        this.plugin.tasks().player(player, () -> window.accept(player));
        return true;
    }

    // ------------------------------------------------------------------ building blocks

    private String t(Player player, String key, Object... placeholders) {
        return this.plugin.lang().get(player, key, placeholders);
    }

    private Look look(Player player) {
        return new Look(this.plugin, player);
    }

    private BigDecimal have(Player player, Currency currency) {
        return this.have(player, currency, this.group(player));
    }

    private BigDecimal have(Player player, Currency currency, String map) {
        return this.plugin.service().accounts().balance(player.getUniqueId(), currency, currency.storageGroup(map));
    }

    private String group(Player player) {
        return this.plugin.service().groupOf(player.getUniqueId());
    }

    /** На этой карте таких денег нет (хаб). / No such money on this map (the hub). */
    private boolean hub(Player player, Currency currency) {
        return this.plugin.noIncome(currency, currency.storageGroup(this.group(player)));
    }

    void close(Menu menu, Player player, Consumer<Player> back) {
        if (back != null) {
            menu.set(menu.size() - 9, Menu.item(Material.ARROW, this.t(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        }
    }

    private static InventoryHolder top(Player player) {
        return player.getOpenInventory() == null || player.getOpenInventory().getTopInventory() == null ? null : player.getOpenInventory().getTopInventory().getHolder();
    }

    /**
     * Выполнить команду и показать окно заново с новыми числами — если игрок за это время не открыл другое.
     * Run the command and show the window again with the new numbers — unless the player has opened something else meanwhile.
     */
    void act(Player player, Runnable command, Consumer<Player> next) {
        InventoryHolder holder = top(player);
        command.run();
        this.plugin.tasks().playerLater(player, () -> {
            InventoryHolder now = top(player);
            if (player.isOnline() && (now == holder || !(now instanceof com.igrobar.ibeconomy.gui.MenuHolder))) {
                next.accept(player);
            }
        }, 12L);
    }

    /** Команда функции с аргументами. / A feature's command with arguments. */
    private void run(Player player, Feature feature, String... args) {
        Actions.feature(this.plugin, player, feature, args);
    }

    private void core(Player player, String key, String fallback, String line) {
        player.performCommand(Actions.core(this.plugin, key, fallback) + " " + line);
    }

    /** Окно выбора суммы. / The amount window. */
    private record Sum(String title, Material icon, String name, List<String> about, Currency currency, BigDecimal min, BigDecimal max, BigDecimal all,
                       List<BigDecimal> fixed, Function<BigDecimal, String> note, BiConsumer<Player, BigDecimal> done, Consumer<Player> back) {
    }

    /**
     * Сумма кликом: самое меньшее, 25%, 50%, всё — или своя в чат. all — сколько есть; fixed — готовые суммы вместо процентов.
     * The amount by a click: the least, 25%, 50%, everything — or an own one in the chat. all — what there is; fixed — ready amounts instead.
     */
    private void sum(Player player, Sum sum) {
        Menu menu = new Menu(4, sum.title());
        menu.set(4, this.look(player).gap().raw(sum.about()).on(sum.icon(), sum.name()), null);
        AtomicBoolean used = new AtomicBoolean();
        if (sum.fixed() != null) {
            for (int i = 0; i < Math.min(7, sum.fixed().size()); i++) {
                this.choice(player, menu, 10 + i, sum, sum.fixed().get(i), null, used);
            }
        } else {
            BigDecimal top = sum.max() != null && sum.max().signum() > 0 ? sum.all().min(sum.max()) : sum.all();
            boolean least = sum.min() != null && sum.min().signum() > 0;
            this.choice(player, menu, 10, sum, least ? sum.min() : share(sum.all(), 10), least ? this.t(player, "ww-least") : this.t(player, "ww-share", "%percent%", "10"), used);
            this.choice(player, menu, 12, sum, share(sum.all(), 25), this.t(player, "ww-share", "%percent%", "25"), used);
            this.choice(player, menu, 14, sum, share(sum.all(), 50), this.t(player, "ww-share", "%percent%", "50"), used);
            this.choice(player, menu, 16, sum, top, this.t(player, top.compareTo(sum.all()) < 0 ? "ww-most" : "ww-everything"), used);
        }
        menu.set(22, this.look(player).text("tw-own-sum-lore").click("tw-own-sum-click").on(Material.OAK_SIGN, this.t(player, "tw-own-sum")), click -> {
            click.player().closeInventory();
            this.x().chatInput().ask(click.player(), "ww-ask-sum", text -> {
                BigDecimal typed = Money.parse(text);
                BigDecimal amount = typed == null ? BigDecimal.ZERO : sum.currency().scale(typed);
                String wrong = amount.signum() <= 0 ? this.t(player, "invalid-amount", "%input%", text) : this.wrong(player, sum, amount);
                if (wrong != null) {
                    player.sendMessage(this.t(player, "prefix") + wrong.replace("\n", " "));
                    this.sum(player, sum);
                } else {
                    sum.done().accept(player, amount);
                }
            });
        });
        this.close(menu, player, sum.back());
        menu.open(player);
    }

    private String wrong(Player player, Sum sum, BigDecimal amount) {
        if (sum.min() != null && amount.compareTo(sum.min()) < 0) {
            return this.t(player, "ww-small", "%limit%", sum.currency().format(sum.min()));
        }
        if (sum.max() != null && sum.max().signum() > 0 && amount.compareTo(sum.max()) > 0) {
            return this.t(player, "ww-big", "%limit%", sum.currency().format(sum.max()));
        }
        return sum.all() != null && amount.compareTo(sum.all()) > 0 ? this.t(player, "ww-poor", "%have%", sum.currency().format(sum.all())) : null;
    }

    private void choice(Player player, Menu menu, int slot, Sum sum, BigDecimal raw, String hint, AtomicBoolean used) {
        BigDecimal amount = sum.currency().scale(raw);
        String wrong = amount.signum() <= 0 ? this.t(player, "ww-nothing") : this.wrong(player, sum, amount);
        Look look = this.look(player);
        if (hint != null) {
            look.raw(hint);
        }
        if (wrong != null) {
            menu.set(slot, look.raw(wrong).on(Material.GRAY_DYE, "§7" + Text.strip(sum.currency().format(amount))), null);
            return;
        }
        String note = sum.note() == null ? null : sum.note().apply(amount);
        if (note != null) {
            look.gap().raw(note);
        }
        menu.set(slot, look.click("look-choose").on(slot == 16 ? Material.GOLD_BLOCK : slot >= 14 ? Material.GOLD_INGOT : Material.GOLD_NUGGET,
                "§a§l" + Text.strip(sum.currency().format(amount))), click -> {
                    if (used.compareAndSet(false, true)) {
                        sum.done().accept(click.player(), amount);
                    }
                });
    }

    private static BigDecimal share(BigDecimal all, int percent) {
        return all.multiply(BigDecimal.valueOf(percent)).divide(HUNDRED, 8, RoundingMode.DOWN);
    }

    /** Игрок кликом по голове; nobody из списка — ник в чат. / A player by a click on the head; not in the list — the name in the chat. */
    void pick(Player player, String title, BiConsumer<Player, String> done, boolean typed, Consumer<Player> back, int page) {
        List<Player> online = new ArrayList<>(Bukkit.getOnlinePlayers());
        online.remove(player);
        online.removeIf(other -> !player.canSee(other));
        online.sort(Comparator.comparing(Player::getName, String.CASE_INSENSITIVE_ORDER));
        int pages = Math.max(1, (online.size() + INNER.length - 1) / INNER.length);
        int current = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, title);
        for (int i = 0; i < INNER.length && current * INNER.length + i < online.size(); i++) {
            Player other = online.get(current * INNER.length + i);
            menu.set(INNER[i], Menu.head(other.getUniqueId(), "§e" + other.getName(), List.of(this.t(player, "look-choose"))), click -> done.accept(click.player(), other.getName()));
        }
        if (online.isEmpty()) {
            menu.set(22, Menu.item(Material.GRAY_DYE, this.t(player, "ww-nobody"), List.of()), null);
        }
        if (typed) {
            menu.set(49, this.look(player).text("ww-type-lore").click("tw-own-sum-click").on(Material.OAK_SIGN, this.t(player, "ww-type")), click -> {
                click.player().closeInventory();
                this.x().chatInput().ask(click.player(), "ww-ask-name", text -> done.accept(player, text.trim().split("\\s+")[0]));
            });
        }
        if (current > 0) {
            menu.set(48, Menu.item(Material.SPECTRAL_ARROW, this.t(player, "menu-previous"), List.of()), click -> this.pick(click.player(), title, done, typed, back, current - 1));
        }
        if (current < pages - 1) {
            menu.set(50, Menu.item(Material.SPECTRAL_ARROW, this.t(player, "menu-next"), List.of()), click -> this.pick(click.player(), title, done, typed, back, current + 1));
        }
        this.close(menu, player, back);
        menu.open(player);
    }

    /** «Точно?»: слева да, справа назад. / "Sure?": yes on the left, back on the right. */
    private void sure(Player player, ItemStack what, String yes, Consumer<Player> done, Consumer<Player> back) {
        Menu menu = new Menu(3, this.t(player, "menu-confirm-title")).noHome();
        AtomicBoolean used = new AtomicBoolean();
        menu.set(13, what, null);
        menu.set(11, Menu.item(Material.LIME_WOOL, yes, List.of(this.t(player, "look-choose"))), click -> {
            if (used.compareAndSet(false, true)) {
                done.accept(click.player());
            }
        });
        menu.set(15, Menu.item(Material.RED_WOOL, this.t(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        menu.open(player);
    }

    /** До трёх — через клетку посередине строки, больше — подряд. / Up to three are spaced in the middle of the row, more go in a row. */
    private static int place(int row, int index, int count) {
        return count <= 3 ? row * 9 + 5 - count + index * 2 : row * 9 + (9 - Math.min(7, count)) / 2 + index;
    }

    // ------------------------------------------------------------------ exchange

    private void exchange(Player player) {
        var currencies = this.plugin.service().currencyManager();
        List<Currency[]> pairs = new ArrayList<>();
        List<BigDecimal> rates = new ArrayList<>();
        for (Map.Entry<String, String> entry : this.plugin.settings().exchangeRates.entrySet()) {
            String[] ids = entry.getKey().split("-", 2);
            Currency from = currencies.get(ids[0]);
            Currency to = ids.length > 1 ? currencies.get(ids[1]) : null;
            BigDecimal rate = Money.parse(entry.getValue());
            if (from != null && to != null && rate != null && rate.signum() > 0 && allowed(player, from) && allowed(player, to)) {
                pairs.add(new Currency[] {from, to});
                rates.add(rate);
            }
        }
        BigDecimal percent = Money.parse(this.plugin.settings().exchangeFeePercent);
        BigDecimal fee = percent == null ? BigDecimal.ZERO : percent;
        Menu menu = new Menu(pairs.size() > 7 ? 6 : 3, this.t(player, "ww-exchange-title"));
        for (int i = 0; i < Math.min(28, pairs.size()); i++) {
            Currency from = pairs.get(i)[0];
            Currency to = pairs.get(i)[1];
            BigDecimal rate = rates.get(i);
            // обе валюты «по картам», а здесь дохода нет — обменять нельзя / both are per map and there is no income here — not possible
            boolean closed = from.perWorldGroup() && this.hub(player, to);
            Look look = this.look(player).gap().text("exchange-rate-line", "%from%", from.format(BigDecimal.ONE), "%to%", to.format(rate));
            if (fee.signum() > 0) {
                look.text("ww-fee", "%percent%", fee.stripTrailingZeros().toPlainString());
            }
            look.text("ww-you-have", "%amount%", from.format(this.have(player, from)));
            menu.set(pairs.size() > 7 ? INNER[i] : place(1, i, pairs.size()), look.click(closed ? "ww-not-here" : "look-choose")
                    .on(closed ? Material.GRAY_DYE : Menu.material(to.icon(), Material.SUNFLOWER), "§e§l" + from.namePlural() + " §7→ §a§l" + to.namePlural()), closed ? null
                    : click -> this.sum(click.player(), new Sum(this.t(player, "ww-exchange-title"), Menu.material(from.icon(), Material.SUNFLOWER), "§e" + from.namePlural(),
                            List.of(this.t(player, "ww-you-have", "%amount%", from.format(this.have(click.player(), from)))), from, null, null, this.have(click.player(), from), null,
                            amount -> this.t(player, "ww-you-get", "%amount%", to.format(to.scale(amount.multiply(rate).multiply(HUNDRED.subtract(fee)).divide(HUNDRED, 8, RoundingMode.DOWN)))),
                            (p, amount) -> {
                                String line = from.id() + " " + to.id() + " " + amount.toPlainString();
                                if (this.hub(p, to)) {
                                    p.closeInventory(); // карту игрок выбирает кнопками в чате / the player picks the map with chat buttons
                                    this.core(p, "exchange", "exchange", line);
                                } else {
                                    this.act(p, () -> this.core(p, "exchange", "exchange", line), this::exchange);
                                }
                            }, this::exchange)));
        }
        menu.open(player);
    }

    private static boolean allowed(Player player, Currency currency) {
        return currency.permission() == null || player.hasPermission(currency.permission());
    }

    // ------------------------------------------------------------------ shared accounts

    private void accounts(Player player) {
        this.plugin.tasks().async(() -> {
            List<SharedAccounts.View> list = SharedAccounts.of(this.plugin, player);
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(list.size() > 7 ? 6 : 4, this.t(player, "ww-account-title"));
                menu.set(4, this.look(player).text("ww-account-help").on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
                for (int i = 0; i < Math.min(28, list.size()); i++) {
                    SharedAccounts.View one = list.get(i);
                    Look look = this.look(player).gap().text("ww-account-owner", "%player%", one.owner()).text("ww-account-members", "%count%", String.valueOf(one.members().size() + 1));
                    one.balances().forEach((currency, amount) -> look.raw("§7• §a" + currency.format(amount)));
                    menu.set(INNER[i], look.click("look-open").on(Material.ENDER_CHEST, "§e§l" + one.name()), click -> this.account(click.player(), one.name()));
                }
                menu.set(menu.size() - 5, this.look(player).text("ww-account-create-lore").click("tw-own-sum-click").on(Material.LIME_DYE, this.t(player, "ww-account-create")), click -> {
                    click.player().closeInventory();
                    this.x().chatInput().ask(click.player(), "ww-ask-account", text -> this.act(player, () -> this.core(player, "account", "account", "create " + text.trim().replace(' ', '_')), this::accounts));
                });
                menu.open(player);
            });
        });
    }

    private void account(Player player, String name) {
        this.plugin.tasks().async(() -> {
            SharedAccounts.View one = SharedAccounts.of(this.plugin, player).stream().filter(view -> view.name().equalsIgnoreCase(name)).findFirst().orElse(null);
            this.plugin.tasks().player(player, () -> {
                if (one == null) {
                    this.accounts(player);
                    return;
                }
                Consumer<Player> again = p -> this.account(p, name);
                boolean mine = one.ownerId().equals(player.getUniqueId());
                Menu menu = new Menu(6, this.t(player, "ww-account-one", "%name%", one.name()));
                int i = 0;
                for (Map.Entry<Currency, BigDecimal> entry : one.balances().entrySet()) {
                    if (i >= 7) {
                        break;
                    }
                    Currency currency = entry.getKey();
                    BigDecimal there = entry.getValue();
                    menu.set(10 + i++, this.look(player).gap().text("ww-account-there", "%amount%", currency.format(there))
                            .text("ww-you-have", "%amount%", currency.format(this.have(player, currency))).click("ww-account-click")
                            .on(Menu.material(currency.icon(), Material.SUNFLOWER), "§e§l" + currency.namePlural()), click -> {
                                boolean out = click.right();
                                BigDecimal all = out ? there : this.have(click.player(), currency);
                                this.sum(click.player(), new Sum(this.t(player, out ? "ww-account-out" : "ww-account-in"), Menu.material(currency.icon(), Material.SUNFLOWER),
                                        "§e" + one.name(), List.of(this.t(player, "ww-account-there", "%amount%", currency.format(there)),
                                        this.t(player, "ww-you-have", "%amount%", currency.format(this.have(click.player(), currency)))), currency, null, null, all, null, null,
                                        (p, amount) -> this.act(p, () -> this.core(p, "account", "account", (out ? "withdraw " : "deposit ") + one.name() + " " + amount.toPlainString() + " " + currency.id()), again), again));
                            });
                }
                List<Map.Entry<UUID, String>> members = new ArrayList<>(one.members().entrySet());
                menu.set(28, Menu.head(one.ownerId(), "§6" + one.owner(), List.of(this.t(player, "ww-account-is-owner"))), null);
                for (int m = 0; m < Math.min(13, members.size()); m++) {
                    String who = members.get(m).getValue();
                    menu.set(m < 6 ? 29 + m : 37 + m - 6, Menu.head(members.get(m).getKey(), "§e" + who, mine ? List.of(this.t(player, "ww-account-kick")) : List.of()), !mine ? null : click -> {
                        if (click.shift() && click.right()) {
                            this.act(click.player(), () -> this.core(click.player(), "account", "account", "remove " + one.name() + " " + who), again);
                        }
                    });
                }
                if (mine) {
                    menu.set(48, this.look(player).text("ww-account-add-lore").click("look-choose").on(Material.PLAYER_HEAD, "§e§l" + Text.strip(this.t(player, "ww-account-add"))), click ->
                            this.pick(click.player(), this.t(player, "ww-account-add"), (p, who) -> this.act(p, () -> this.core(p, "account", "account", "add " + one.name() + " " + who), again), true, again, 0));
                    menu.set(50, this.look(player).text("ww-account-delete-lore").on(Material.LAVA_BUCKET, this.t(player, "ww-account-delete")), click -> {
                        if (click.shift() && click.right()) {
                            this.act(click.player(), () -> this.core(click.player(), "account", "account", "delete " + one.name()), this::accounts);
                        }
                    });
                }
                this.close(menu, player, this::accounts);
                menu.open(player);
            });
        });
    }

    // ------------------------------------------------------------------ lottery

    private void lottery(Player player, String map) {
        Lottery lottery = this.x().lottery();
        Currency currency = lottery.currency();
        String asked = map == null || map.isBlank() ? this.group(player) : MapPick.resolve(this.plugin, map);
        String here = asked == null ? this.group(player) : asked;
        String group = currency.storageGroup(here);
        // в хабе своей лотереи нет: сверху лотереи всех карт / the hub has no lottery of its own: the lotteries of every map are on top
        List<String> maps = currency.perWorldGroup() && this.plugin.noIncome(currency, currency.storageGroup(this.group(player)))
                ? lottery.realMaps().stream().filter(one -> !this.plugin.noIncome(currency, currency.storageGroup(this.full(one)))).limit(7).toList() : List.of();
        boolean choose = !maps.isEmpty() && this.plugin.noIncome(currency, group);
        this.plugin.tasks().async(() -> {
            BigDecimal pot = lottery.pot(group);
            Rows.Record ticket = lottery.ticket(player.getUniqueId(), group);
            long mine = ticket == null ? 0 : ticket.amount().longValue();
            List<String> pots = maps.stream().map(one -> currency.format(lottery.pot(currency.storageGroup(this.full(one))))).toList();
            String time = Look.time(this.plugin, player, lottery.next() - System.currentTimeMillis());
            this.plugin.tasks().player(player, () -> {
                long max = Math.max(1, lottery.config.getLong("max-tickets", 10));
                BigDecimal price = currency.scale(lottery.money("ticket-price", "100"));
                BigDecimal wallet = this.have(player, currency, here);
                Menu menu = new Menu(4, this.t(player, "ww-lottery-title"));
                if (choose) {
                    menu.set(4, this.look(player).text("ww-lottery-help").text("ww-lottery-time", "%time%", time).on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
                    for (int i = 0; i < maps.size(); i++) {
                        String one = MapPick.shortName(maps.get(i));
                        menu.set(place(2, i, maps.size()), this.look(player).gap().text("ww-lottery-pot", "%amount%", pots.get(i)).click("look-open")
                                .on(this.x().customMenus().mapIcon(one, Material.GRASS_BLOCK), "§e§l" + Text.strip(this.plugin.groupDisplayName(this.full(maps.get(i)), player))), click -> this.lottery(click.player(), one));
                    }
                    menu.open(player);
                    return;
                }
                menu.set(4, this.look(player).text("ww-lottery-help").gap().text("ww-lottery-pot", "%amount%", currency.format(pot)).text("ww-lottery-mine", "%count%", String.valueOf(mine), "%max%", String.valueOf(max))
                        .text("ww-lottery-time", "%time%", time).text("ww-map", "%map%", lottery.mapName(currency, group, player)).on(Material.SUNFLOWER, "§6§l" + Text.strip(currency.format(pot))), null);
                long left = Math.max(0, max - mine);
                List<Long> counts = new ArrayList<>();
                for (long count : new long[] {1, 5, 10, left}) {
                    if (count > 0 && !counts.contains(count) && (count <= left || counts.isEmpty())) {
                        counts.add(count);
                    }
                }
                AtomicBoolean used = new AtomicBoolean();
                for (int i = 0; i < counts.size(); i++) {
                    long count = counts.get(i);
                    BigDecimal cost = currency.scale(price.multiply(BigDecimal.valueOf(count)));
                    boolean poor = wallet.compareTo(cost) < 0;
                    Look look = this.look(player).gap().price("look-price", currency, cost);
                    ItemStack icon = look.click(left <= 0 ? "ww-lottery-full" : poor ? "ww-no-money" : "ww-buy").on(left <= 0 || poor ? Material.GRAY_DYE : Material.PAPER, this.t(player, "ww-lottery-buy", "%count%", String.valueOf(count)));
                    icon.setAmount((int) Math.min(64, count));
                    menu.set(place(2, i, counts.size()), icon, left <= 0 || poor ? null : click -> {
                        if (used.compareAndSet(false, true)) {
                            this.act(click.player(), () -> this.run(click.player(), lottery, "buy", String.valueOf(count), MapPick.shortName(here)), p -> this.lottery(p, map));
                        }
                    });
                }
                if (!maps.isEmpty()) {
                    this.close(menu, player, p -> this.lottery(p, null));
                }
                menu.open(player);
            });
        });
    }

    private String full(String map) {
        String resolved = this.plugin.service().groups().resolve(map);
        return resolved == null ? map : resolved;
    }

    // ------------------------------------------------------------------ server goals

    private void goals(Player player) {
        ServerGoals goals = this.x().serverGoals();
        boolean admin = player.hasPermission("ibeconomy.goal.admin");
        this.plugin.tasks().async(() -> {
            List<String> ids = goals.ids();
            List<BigDecimal> sums = ids.stream().map(goals::collected).toList();
            List<BigDecimal> own = ids.stream().map(id -> goals.contributions(id).getOrDefault(player.getUniqueId(), BigDecimal.ZERO)).toList();
            List<Boolean> done = ids.stream().map(goals::done).toList();
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(ids.size() > 7 ? 6 : 4, this.t(player, "ww-goals-title"));
                menu.set(4, this.look(player).text("ww-goals-help").on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
                for (int i = 0; i < Math.min(28, ids.size()); i++) {
                    String id = ids.get(i);
                    ConfigurationSection goal = goals.goal(id);
                    if (goal == null) {
                        continue;
                    }
                    Currency currency = goals.currency(goal.getString("currency", ""));
                    BigDecimal target = goals.money(goal, "target", "0");
                    BigDecimal left = target.subtract(sums.get(i)).max(BigDecimal.ZERO);
                    boolean ready = done.get(i);
                    Look look = this.look(player).gap().raw(ProgressBar.of(ready ? 1 : ServerGoals.percentOf(sums.get(i), target) / 100.0, null, true))
                            .text("ww-goals-sum", "%amount%", currency.format(ready ? target : sums.get(i)), "%target%", currency.format(target));
                    if (own.get(i).signum() > 0) {
                        look.text("ww-goals-mine", "%amount%", currency.format(own.get(i)));
                    }
                    look.click(ready ? "ww-goals-done" : "ww-goals-click");
                    if (admin) {
                        look.text("ww-goals-admin");
                    }
                    menu.set(INNER[i], look.on(ready ? Material.EMERALD_BLOCK : Material.BEACON, goals.title(goal)), click -> {
                        if (admin && click.right()) {
                            this.goal(click.player(), id);
                        } else if (!ready) {
                            this.sum(click.player(), new Sum(this.t(player, "ww-goals-title"), Material.BEACON, goals.title(goal), List.of(this.t(player, "ww-goals-left", "%amount%", currency.format(left)),
                                    this.t(player, "ww-you-have", "%amount%", currency.format(this.have(click.player(), currency)))), currency, null, left, this.have(click.player(), currency), null, null,
                                    (p, amount) -> this.act(p, () -> this.run(p, goals, "give", id, amount.toPlainString()), this::goals), this::goals));
                        }
                    });
                }
                if (ids.isEmpty()) {
                    menu.set(22 - 9, Menu.item(Material.GRAY_DYE, this.t(player, "ww-goals-none"), List.of()), null);
                }
                if (admin) {
                    menu.set(menu.size() - 5, this.look(player).text("ww-goals-new-lore").click("tw-own-sum-click").on(Material.LIME_DYE, this.t(player, "ww-goals-new")), click -> {
                        click.player().closeInventory();
                        this.x().chatInput().ask(click.player(), "ww-ask-goal", name -> this.x().chatInput().ask(player, "ww-ask-goal-sum", text -> {
                            int number = 1;
                            while (goals.goal("goal" + number) != null) {
                                number++;
                            }
                            String id = "goal" + number;
                            this.act(player, () -> this.run(player, goals, "create", id, text.replace(" ", ""), name), this::goals);
                        }));
                    });
                }
                menu.open(player);
            });
        });
    }

    /** Карточка цели для админа. / A goal's card for an admin. */
    private void goal(Player player, String id) {
        ServerGoals goals = this.x().serverGoals();
        ConfigurationSection goal = goals.goal(id);
        if (goal == null) {
            this.goals(player);
            return;
        }
        Consumer<Player> again = p -> this.goal(p, id);
        Menu menu = new Menu(3, this.t(player, "ww-goals-title"));
        List<String> commands = goal.getStringList("commands");
        Look look = this.look(player).gap().text("ww-goal-commands");
        commands.stream().limit(10).forEach(line -> look.raw("§8/" + line));
        if (commands.isEmpty()) {
            look.raw("§8-");
        }
        menu.set(4, look.on(Material.BEACON, goals.title(goal)), null);
        menu.set(11, this.look(player).text("ww-goal-add-lore").click("tw-own-sum-click").on(Material.COMMAND_BLOCK, this.t(player, "ww-goal-add")), click -> {
            click.player().closeInventory();
            this.x().chatInput().ask(click.player(), "ww-ask-command", text -> this.act(player, () -> this.run(player, goals, "addcmd", id, text), again));
        });
        menu.set(13, this.look(player).text("ww-shift-right").on(Material.PAPER, this.t(player, "ww-goal-clear")), click -> {
            if (click.shift() && click.right()) {
                this.act(click.player(), () -> this.run(click.player(), goals, "clearcmd", id), again);
            }
        });
        menu.set(15, this.look(player).text("ww-goal-reset-lore").text("ww-shift-right").on(Material.CLOCK, this.t(player, "ww-goal-reset")), click -> {
            if (click.shift() && click.right()) {
                this.act(click.player(), () -> this.run(click.player(), goals, "reset", id), this::goals);
            }
        });
        menu.set(16, this.look(player).text("ww-shift-right").on(Material.LAVA_BUCKET, this.t(player, "ww-goal-delete")), click -> {
            if (click.shift() && click.right()) {
                this.act(click.player(), () -> this.run(click.player(), goals, "delete", id), this::goals);
            }
        });
        this.close(menu, player, this::goals);
        menu.open(player);
    }

    // ------------------------------------------------------------------ bounty

    /** Кнопка «Назначить награду» в списке наград. / The "Put a bounty" button of the bounty list. */
    void bountyButton(Player player, Menu menu, int slot) {
        Bounties bounties = this.x().bounties();
        String group = this.group(player);
        List<String> maps = bounties.list("maps");
        boolean closed = !maps.isEmpty() && !bounties.onMap(maps, group) || bounties.onMap(bounties.list("disabled-maps"), group);
        Consumer<Player> list = p -> this.run(p, bounties, "list");
        Currency currency = bounties.currency();
        BigDecimal fee = bounties.money("fee-percent", "5");
        BigDecimal min = bounties.money("min", "100");
        BigDecimal max = bounties.money("max", "0");
        menu.set(slot, this.look(player).text("ww-bounty-lore").click(closed ? "ww-not-here" : "look-choose").on(closed ? Material.GRAY_DYE : Material.IRON_SWORD, this.t(player, "ww-bounty")), closed ? null : click ->
                this.pick(click.player(), this.t(player, "ww-bounty-who"), (p, who) -> this.sum(p, new Sum(this.t(p, "ww-bounty-sum"), Material.SKELETON_SKULL, "§c" + who,
                        List.of(this.t(p, "ww-you-have", "%amount%", currency.format(this.have(p, currency)))), currency, min, max,
                        this.have(p, currency).multiply(HUNDRED).divide(HUNDRED.add(fee), 8, RoundingMode.DOWN), null, amount -> this.t(p, "ww-bounty-cost", "%amount%", currency.format(amount.add(currency.scale(Feature.percent(amount, fee)))), "%percent%", fee.stripTrailingZeros().toPlainString()),
                        (q, amount) -> this.act(q, () -> this.run(q, bounties, "set", who, amount.toPlainString()), list), list)), true, list, 0));
    }

    // ------------------------------------------------------------------ insurance

    private void insurance(Player player) {
        Insurance insurance = this.x().insurance();
        Currency currency = insurance.currency();
        this.plugin.tasks().async(() -> {
            long left = insurance.until(player.getUniqueId()) - System.currentTimeMillis();
            this.plugin.tasks().player(player, () -> {
                int max = Math.max(1, insurance.config.getInt("max-days", 30));
                BigDecimal perDay = insurance.money("price-per-day", "100");
                BigDecimal wallet = this.have(player, currency);
                Menu menu = new Menu(4, this.t(player, "ww-insurance-title"));
                Look about = this.look(player).text("ww-insurance-help", "%percent%", insurance.money("cover-percent", "100").stripTrailingZeros().toPlainString()).gap();
                if (left > 0) {
                    about.text("ww-insurance-on", "%time%", Look.time(this.plugin, player, left));
                } else {
                    about.text("ww-insurance-off");
                }
                ItemStack shield = about.on(Material.SHIELD, this.t(player, "ww-insurance-name"));
                menu.set(4, left > 0 ? Menu.glow(shield) : shield, null);
                List<Integer> days = new ArrayList<>();
                for (int count : new int[] {1, 3, 7, 14, 30, max}) {
                    if (count <= max && !days.contains(count) && days.size() < 7) {
                        days.add(count);
                    }
                }
                AtomicBoolean used = new AtomicBoolean();
                for (int i = 0; i < days.size(); i++) {
                    int count = days.get(i);
                    BigDecimal cost = currency.scale(perDay.multiply(BigDecimal.valueOf(count)));
                    boolean much = Math.max(0, left) + count * 86_400_000L > max * 86_400_000L;
                    boolean poor = wallet.compareTo(cost) < 0;
                    ItemStack icon = this.look(player).gap().price("look-price", currency, cost).click(much ? "ww-insurance-much" : poor ? "ww-no-money" : "ww-buy")
                            .on(much || poor ? Material.GRAY_DYE : Material.PAPER, this.t(player, "ww-days", "%days%", String.valueOf(count)));
                    icon.setAmount(Math.min(64, count));
                    menu.set(place(2, i, days.size()), icon, much || poor ? null : click -> {
                        if (used.compareAndSet(false, true)) {
                            this.act(click.player(), () -> this.run(click.player(), insurance, "buy", String.valueOf(count)), this::insurance);
                        }
                    });
                }
                menu.open(player);
            });
        });
    }

    // ------------------------------------------------------------------ referrals

    private void referral(Player player) {
        Referrals referrals = this.x().referrals();
        Currency currency = referrals.currency();
        this.plugin.tasks().async(() -> {
            int invited = referrals.invites(player.getUniqueId(), false);
            int paid = referrals.invites(player.getUniqueId(), true);
            boolean told = referrals.told(player.getUniqueId());
            this.plugin.tasks().player(player, () -> {
                int window = referrals.config.getInt("claim-within-minutes", 60);
                boolean late = window > 0 && this.plugin.minutesPlayed(player) > window && !player.hasPermission("ibeconomy.referral.late");
                Menu menu = new Menu(3, this.t(player, "ww-ref-title"));
                menu.set(11, this.look(player).text("ww-ref-help", "%minutes%", String.valueOf(referrals.config.getInt("required-minutes", 120)),
                        "%reward%", currency.format(referrals.money("reward-referrer", "500")), "%newbie%", currency.format(referrals.money("reward-invitee", "250")))
                        .on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
                menu.set(13, this.look(player).gap().text("ww-ref-count", "%invited%", String.valueOf(invited), "%paid%", String.valueOf(paid)).on(Material.CAKE, this.t(player, "ww-ref-mine")), null);
                menu.set(15, this.look(player).text("ww-ref-who-lore").click(told ? "ww-ref-told" : late ? "ww-ref-late" : "look-choose").on(told || late ? Material.GRAY_DYE : Material.PLAYER_HEAD, "§e§l" + Text.strip(this.t(player, "ww-ref-who"))),
                        told || late ? null : click -> this.pick(click.player(), this.t(player, "ww-ref-who"), (p, who) -> this.sure(p, this.look(p).text("ww-ref-once").on(Material.PLAYER_HEAD, "§e" + who),
                                this.t(p, "menu-confirm-yes"), q -> this.act(q, () -> this.run(q, referrals, who), this::referral), this::referral), true, this::referral, 0));
                menu.open(player);
            });
        });
    }

    // ------------------------------------------------------------------ loans

    private void loan(Player player) {
        Loans loans = this.x().loans();
        this.plugin.tasks().async(() -> {
            Rows.Record record = loans.loan(player.getUniqueId());
            BigDecimal max = loans.limit(player.getUniqueId());
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(3, this.t(player, "ww-loan-title"));
                BigDecimal percent = loans.money("interest-percent", "10");
                String days = String.valueOf(Math.max(1, loans.config.getLong("term-days", 7)));
                menu.set(11, this.look(player).text("ww-loan-help", "%percent%", percent.stripTrailingZeros().toPlainString(), "%days%", days).on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
                if (record == null) {
                    Currency currency = loans.currency();
                    BigDecimal min = loans.money("min-amount", "100");
                    long need = loans.config.getLong("min-playtime-hours", 5);
                    boolean early = loans.hoursPlayed(player) < need;
                    boolean closed = this.hub(player, currency);
                    menu.set(15, this.look(player).gap().text("ww-loan-max", "%amount%", currency.format(max)).click(closed ? "ww-not-here" : early ? "ww-loan-early" : "look-choose", "%hours%", String.valueOf(need))
                            .on(closed || early ? Material.GRAY_DYE : Material.EMERALD, this.t(player, "ww-loan-take")), closed || early ? null : click ->
                                    this.sum(click.player(), new Sum(this.t(player, "ww-loan-take-title"), Material.EMERALD, this.t(player, "ww-loan-take"), List.of(this.t(player, "ww-loan-max", "%amount%", currency.format(max))),
                                            currency, min, null, max, null, amount -> this.t(player, "ww-loan-back", "%amount%", currency.format(amount.add(currency.scale(Feature.percent(amount, percent)))), "%days%", days),
                                            (p, amount) -> this.act(p, () -> this.run(p, loans, "take", amount.toPlainString()), this::loan), this::loan)));
                } else {
                    Currency currency = loans.currency(record.currency());
                    long left = record.until() - System.currentTimeMillis();
                    BigDecimal wallet = this.plugin.service().accounts().balance(player.getUniqueId(), currency, record.group());
                    Look debt = this.look(player).gap().text("ww-loan-debt", "%amount%", currency.format(record.amount()));
                    if (left > 0) {
                        debt.text("ww-loan-left", "%time%", Look.time(this.plugin, player, left));
                    } else {
                        debt.text("ww-loan-late");
                    }
                    debt.text("ww-map", "%map%", loans.mapName(currency, record.group(), player)).text("ww-you-have", "%amount%", currency.format(wallet));
                    menu.set(15, debt.click("ww-loan-click").on(Material.REDSTONE, this.t(player, "ww-loan-debt-name")), click ->
                            this.sum(click.player(), new Sum(this.t(player, "ww-loan-pay-title"), Material.REDSTONE, this.t(player, "ww-loan-debt-name"), List.of(this.t(player, "ww-loan-debt", "%amount%", currency.format(record.amount())),
                                    this.t(player, "ww-you-have", "%amount%", currency.format(wallet))), currency, null, record.amount(), wallet, null, null,
                                    (p, amount) -> this.act(p, () -> this.run(p, loans, "repay", amount.toPlainString()), this::loan), this::loan)));
                }
                menu.open(player);
            });
        });
    }

    private void lend(Player player) {
        PlayerLoans loans = this.x().playerLoans();
        this.plugin.tasks().async(() -> {
            List<Rows.Record> debts = loans.debts(player.getUniqueId());
            List<Rows.Record> credits = loans.credits(player.getUniqueId());
            PlayerLoans.Offer offer = loans.offer(player.getUniqueId());
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(6, this.t(player, "ww-lend-title"));
                long now = System.currentTimeMillis();
                menu.set(4, this.look(player).text("ww-lend-help").on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
                if (offer != null) {
                    Currency currency = offer.currency();
                    ItemStack paper = this.look(player).gap().text("ww-lend-offer", "%player%", offer.lenderName(), "%amount%", currency.format(offer.amount()), "%total%", currency.format(offer.total()), "%days%", String.valueOf(offer.days()))
                            .click("ww-lend-offer-click").on(Material.WRITABLE_BOOK, this.t(player, "ww-lend-offer-name"));
                    menu.set(13, Menu.glow(paper), click -> this.act(click.player(), () -> this.run(click.player(), loans, click.right() ? "deny" : "accept"), this::lend));
                }
                for (int i = 0; i < Math.min(7, debts.size()); i++) {
                    Rows.Record record = debts.get(i);
                    Currency currency = loans.currency(record.currency());
                    String[] parts = PlayerLoans.parts(record);
                    BigDecimal wallet = this.plugin.service().accounts().balance(player.getUniqueId(), currency, record.group());
                    Look look = this.look(player).gap().text("ww-lend-owe", "%player%", parts == null ? "?" : parts[3], "%amount%", currency.format(record.amount()));
                    if (record.until() > now) {
                        look.text("ww-loan-left", "%time%", Look.time(this.plugin, player, record.until() - now));
                    } else {
                        look.text("ww-loan-late");
                    }
                    menu.set(19 + i, look.text("ww-map", "%map%", loans.mapName(currency, record.group(), player)).click("ww-loan-click").on(Material.REDSTONE, this.t(player, "ww-loan-debt-name")), click ->
                            this.sum(click.player(), new Sum(this.t(player, "ww-loan-pay-title"), Material.REDSTONE, this.t(player, "ww-loan-debt-name"), List.of(this.t(player, "ww-loan-debt", "%amount%", currency.format(record.amount())),
                                    this.t(player, "ww-you-have", "%amount%", currency.format(wallet))), currency, null, record.amount(), wallet, null, null,
                                    (p, amount) -> this.act(p, () -> this.run(p, loans, "repay", String.valueOf(record.id()), amount.toPlainString()), this::lend), this::lend)));
                }
                for (int i = 0; i < Math.min(7, credits.size()); i++) {
                    Rows.Record record = credits.get(i);
                    Currency currency = loans.currency(record.currency());
                    String[] parts = PlayerLoans.parts(record);
                    Look look = this.look(player).gap().text("ww-lend-owed", "%player%", parts == null ? "?" : parts[4], "%amount%", currency.format(record.amount()));
                    if (record.until() > now) {
                        look.text("ww-loan-left", "%time%", Look.time(this.plugin, player, record.until() - now));
                    } else {
                        look.text("ww-loan-late");
                    }
                    menu.set(28 + i, look.on(Material.EMERALD, this.t(player, "ww-lend-owed-name")), null);
                }
                if (debts.isEmpty() && credits.isEmpty()) {
                    menu.set(22, Menu.item(Material.GRAY_DYE, this.t(player, "ww-lend-none"), List.of()), null);
                }
                menu.set(49, this.look(player).text("ww-lend-give-lore").click("look-choose").on(Material.GOLD_INGOT, this.t(player, "ww-lend-give")), click ->
                        this.pick(click.player(), this.t(player, "ww-lend-who"), this::lendTo, false, this::lend, 0));
                menu.open(player);
            });
        });
    }

    private void lendTo(Player player, String who) {
        PlayerLoans loans = this.x().playerLoans();
        Currency currency = loans.currency();
        this.sum(player, new Sum(this.t(player, "ww-lend-sum"), Material.GOLD_INGOT, "§e" + who, List.of(this.t(player, "ww-you-have", "%amount%", currency.format(this.have(player, currency)))), currency,
                loans.money("min-amount", "10"), loans.money("max-amount", "0"), this.have(player, currency), null, null,
                (p, amount) -> this.numbers(p, this.t(p, "ww-lend-percent"), new int[] {0, 5, 10, 15, 20, 25, 30}, loans.money("max-percent", "30").intValue(), "ww-percent",
                        percent -> this.t(p, "ww-lend-total", "%amount%", currency.format(amount.add(currency.scale(Feature.percent(amount, BigDecimal.valueOf(percent)))))),
                        (q, percent) -> this.numbers(q, this.t(q, "ww-lend-days"), new int[] {1, 2, 3, 5, 7, 14, 30}, Math.max(1, loans.config.getInt("max-days", 14)), "ww-days", null,
                                (r, days) -> this.sure(r, this.look(r).gap().text("ww-lend-check", "%player%", who, "%amount%", currency.format(amount),
                                        "%total%", currency.format(amount.add(currency.scale(Feature.percent(amount, BigDecimal.valueOf(percent))))), "%days%", String.valueOf(days)).on(Material.GOLD_INGOT, "§e" + who),
                                        this.t(r, "ww-lend-send"), s -> this.act(s, () -> this.run(s, loans, who, amount.toPlainString(), String.valueOf(percent), String.valueOf(days)), this::lend), this::lend),
                                this::lend), this::lend), this::lend));
    }

    /** Число кликом: проценты или дни, не больше max. / A number by a click: a percent or days, max at most. */
    private void numbers(Player player, String title, int[] values, int max, String key, Function<Integer, String> note, BiConsumer<Player, Integer> done, Consumer<Player> back) {
        List<Integer> list = new ArrayList<>();
        for (int value : values) {
            if (value <= max) {
                list.add(value);
            }
        }
        if (list.isEmpty() || !list.contains(max) && max < values[values.length - 1]) {
            list.add(max);
        }
        Menu menu = new Menu(3, title);
        for (int i = 0; i < Math.min(7, list.size()); i++) {
            int value = list.get(i);
            Look look = this.look(player);
            if (note != null) {
                look.gap().raw(note.apply(value));
            }
            ItemStack icon = look.click("look-choose").on(Material.PAPER, this.t(player, key, key.equals("ww-days") ? "%days%" : "%percent%", String.valueOf(value)));
            icon.setAmount(Math.max(1, Math.min(64, value)));
            menu.set(place(1, i, list.size()), icon, click -> done.accept(click.player(), value));
        }
        this.close(menu, player, back);
        menu.open(player);
    }

    // ------------------------------------------------------------------ money between maps

    private void mapMoney(Player player) {
        MapTransfer transfer = this.x().mapTransfer();
        Currency currency = transfer.currency();
        if (!currency.perWorldGroup()) {
            this.plugin.lang().send(player, "mapmoney-global", "%currency%", currency.namePlural());
            return;
        }
        boolean oneWay = transfer.config.getBoolean("no-return", true);
        this.plugin.tasks().async(() -> {
            List<String[]> ways = new ArrayList<>();
            List<MapTransfer.Route> routes = transfer.routes();
            List<String> maps = new ArrayList<>(this.plugin.service().groups().asMap().keySet());
            for (String from : maps) {
                for (String to : maps) {
                    MapTransfer.Route route = MapTransfer.find(routes, from, to);
                    if (route != null && !this.plugin.noIncome(currency, currency.storageGroup(from)) && !this.plugin.noIncome(currency, currency.storageGroup(to))) {
                        boolean shut = oneWay && transfer.data(player.getUniqueId(), MapTransfer.key(to, from)) != null
                                || transfer.config.getBoolean("once", false) && transfer.data(player.getUniqueId(), MapTransfer.key(from, to)) != null;
                        ways.add(new String[] {from, to, route.fee().stripTrailingZeros().toPlainString(), shut ? "1" : ""});
                    }
                }
            }
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(ways.size() > 7 ? 6 : 4, this.t(player, "ww-map-title"));
                Look help = this.look(player).text("ww-map-help");
                if (oneWay) {
                    help.gap().text("ww-map-once");
                }
                menu.set(4, help.on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
                for (int i = 0; i < Math.min(28, ways.size()); i++) {
                    String[] way = ways.get(i);
                    String from = this.plugin.groupDisplayName(way[0], player);
                    String to = this.plugin.groupDisplayName(way[1], player);
                    boolean shut = !way[3].isEmpty();
                    BigDecimal fee = new BigDecimal(way[2]);
                    BigDecimal there = this.have(player, currency, way[0]);
                    menu.set(ways.size() > 7 ? INNER[i] : place(2, i, ways.size()), this.look(player).gap().text("ww-map-there", "%map%", from, "%amount%", currency.format(there)).text("ww-fee", "%percent%", way[2])
                            .click(shut ? "ww-map-shut" : "look-choose").on(shut ? Material.GRAY_DYE : this.x().customMenus().mapIcon(MapPick.shortName(way[1]), Material.MAP), "§e" + from + " §7→ §a" + to), shut ? null : click ->
                                    this.sum(click.player(), new Sum(this.t(player, "ww-map-title"), Material.MAP, "§e" + from + " §7→ §a" + to, List.of(this.t(player, "ww-map-there", "%map%", from, "%amount%", currency.format(there))), currency,
                                            transfer.money("min", "0"), transfer.money("daily-limit", "0"), there, null, amount -> this.t(player, "ww-map-get", "%map%", to, "%amount%", currency.format(MapTransfer.split(currency, amount, fee)[1])),
                                            (p, amount) -> this.act(p, () -> this.run(p, transfer, way[0], way[1], amount.toPlainString()), this::mapMoney), this::mapMoney)));
                }
                if (ways.isEmpty()) {
                    menu.set(22, Menu.item(Material.GRAY_DYE, this.t(player, "ww-map-none"), List.of()), null);
                }
                menu.open(player);
            });
        });
    }

    // ------------------------------------------------------------------ hall of fame

    private void fame(Player player, String map, int season) {
        Seasons seasons = this.x().seasons();
        Currency currency = this.plugin.service().currencyManager().primary();
        String asked = map == null || map.isBlank() ? null : this.plugin.service().groups().resolve(map);
        String group = asked == null ? this.group(player) : asked;
        // в хабе своего топа нет — первая карта с деньгами / the hub has no top of its own — the first map with money
        List<String> maps = currency.perWorldGroup() ? this.plugin.service().groups().asMap().keySet().stream().filter(one -> !this.plugin.noIncome(currency, currency.storageGroup(one))).limit(9).toList() : List.of();
        String here = maps.isEmpty() || maps.contains(group) ? group : maps.get(0);
        String storage = currency.storageGroup(here);
        this.plugin.tasks().async(() -> {
            int last = seasons.last(currency, storage);
            int shown = season <= 0 || season > last ? last : season;
            List<Seasons.Place> places = last == 0 ? List.of() : seasons.season(currency, storage, shown);
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(6, last == 0 ? "§8" + Text.strip(this.t(player, "ww-fame-name")) : this.t(player, "ww-fame-title", "%season%", String.valueOf(shown)));
                menu.set(4, this.look(player).text("ww-fame-help").gap().text("ww-map", "%map%", seasons.mapName(currency, storage, player)).raw(last == 0 ? "" : this.t(player, "ww-fame-season", "%season%", String.valueOf(shown), "%seasons%", String.valueOf(last)))
                        .on(Material.TOTEM_OF_UNDYING, this.t(player, "ww-fame-name")), null);
                for (int i = 0; i < Math.min(21, places.size()); i++) {
                    Seasons.Place place = places.get(i);
                    menu.set(INNER[i], Menu.head(place.uuid(), "§6" + place.place() + ". §e" + place.name(), List.of("§a" + currency.format(place.balance()))), null);
                }
                if (places.isEmpty()) {
                    menu.set(22, Menu.item(Material.GRAY_DYE, this.t(player, "ww-fame-none"), List.of(this.t(player, "ww-fame-none-lore").split("\n"))), null);
                }
                if (shown > 1) {
                    menu.set(47, Menu.item(Material.SPECTRAL_ARROW, this.t(player, "ww-fame-older"), List.of()), click -> this.fame(click.player(), here, shown - 1));
                }
                if (shown < last) {
                    menu.set(51, Menu.item(Material.SPECTRAL_ARROW, this.t(player, "ww-fame-newer"), List.of()), click -> this.fame(click.player(), here, shown + 1));
                }
                if (maps.size() > 1) {
                    // карта меняется кликом прямо здесь / the map changes by a click right here
                    int at = Math.max(0, maps.indexOf(here));
                    Look look = this.look(player).gap();
                    maps.forEach(one -> look.raw((one.equals(here) ? "§a▸ " : "§8• §7") + this.plugin.groupDisplayName(one, player)));
                    menu.set(49, look.click("ww-next-map").on(Material.COMPASS, this.t(player, "ww-map-name")), click -> this.fame(click.player(), maps.get(Math.floorMod(at + (click.right() ? -1 : 1), maps.size())), 0));
                }
                menu.open(player);
            });
        });
    }

    // ------------------------------------------------------------------ top prizes

    private void prizes(Player player) {
        TopRewards rewards = this.x().topRewards();
        Currency currency = rewards.currency();
        this.plugin.tasks().async(() -> {
            String group = currency.storageGroup(this.group(player));
            List<String> groups = rewards.groups(currency);
            String target = groups.contains(group) ? group : groups.isEmpty() ? null : groups.get(0);
            List<TopRewards.Period> periods = rewards.periods();
            List<Long> starts = periods.stream().map(period -> target == null ? 0L : rewards.periodStart(period, currency, target)).toList();
            List<String> board = this.x().activityRewards().enabled() ? this.x().activityRewards().board(this.plugin.lang().languageOf(player), 3) : List.of();
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(3, this.t(player, "ww-prizes-title"));
                int count = Math.min(7, periods.size() + (board.isEmpty() ? 0 : 1));
                int at = 0;
                for (TopRewards.Period period : periods) {
                    if (at >= count) {
                        break;
                    }
                    Look look = this.look(player).text("ww-prizes-rich").gap();
                    for (int i = 0; i < Math.min(10, period.prizes().size()); i++) {
                        look.raw("§7" + (i + 1) + ". §a" + currency.format(period.prizes().get(i)));
                    }
                    long start = starts.get(at);
                    if (start > 0) {
                        look.gap().text("ww-prizes-left", "%time%", Look.time(this.plugin, player, Math.max(0, TopRewards.nextPayout(start, period.days()) - System.currentTimeMillis())));
                    }
                    menu.set(place(1, at, count), look.on(Material.NETHER_STAR, this.t(player, "ww-prizes-for", "%days%", String.valueOf(period.days()))), null);
                    at++;
                }
                if (!board.isEmpty() && at < count) {
                    menu.set(place(1, at, count), this.look(player).gap().raw(board).on(Material.IRON_SWORD, this.t(player, "ww-prizes-active")), null);
                }
                if (count == 0) {
                    menu.set(13, Menu.item(Material.GRAY_DYE, this.t(player, "toprewards-none"), List.of()), null);
                }
                menu.open(player);
            });
        });
    }

    // ------------------------------------------------------------------ coins, banknotes, requests

    private void coins(Player player) {
        Coins coins = this.x().coins();
        Currency currency = coins.currency();
        BigDecimal wallet = this.have(player, currency);
        boolean closed = this.hub(player, currency);
        Menu menu = new Menu(3, this.t(player, "ww-coins-title"));
        BigDecimal least = coins.denominations().isEmpty() ? BigDecimal.ONE : coins.denominations().lastKey();
        menu.set(11, this.look(player).text("ww-coins-out-lore").gap().text("ww-you-have", "%amount%", currency.format(wallet)).click(closed ? "ww-not-here" : "look-choose")
                .on(closed ? Material.GRAY_DYE : Material.GOLD_NUGGET, this.t(player, "ww-coins-out")), closed ? null : click -> this.sum(click.player(), new Sum(this.t(player, "ww-coins-out"), Material.GOLD_NUGGET, this.t(player, "ww-coins-out"),
                        List.of(this.t(player, "ww-you-have", "%amount%", currency.format(wallet))), currency, least, null, wallet, null, null,
                        (p, amount) -> this.act(p, () -> this.run(p, coins, "withdraw", amount.toPlainString()), this::coins), this::coins)));
        menu.set(13, this.look(player).text("ww-coins-help").on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
        menu.set(15, this.look(player).text("ww-coins-in-lore").click("ww-coins-in-click").on(Material.HOPPER, this.t(player, "ww-coins-in")), click ->
                this.act(click.player(), () -> this.run(click.player(), coins, "deposit", "all"), this::coins));
        menu.open(player);
    }

    private void banknotes(Player player) {
        List<Currency> list = new ArrayList<>();
        for (Currency currency : this.plugin.service().currencyManager().all()) {
            if (currency.transferable() && allowed(player, currency)) {
                list.add(currency);
            }
        }
        Menu menu = new Menu(3, this.t(player, "ww-note-title"));
        menu.set(4, this.look(player).text("ww-note-help").on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
        int count = Math.min(7, list.size());
        BigDecimal min = Money.parse(this.plugin.settings().banknoteMinimum);
        for (int i = 0; i < count; i++) {
            Currency currency = list.get(i);
            BigDecimal wallet = this.have(player, currency);
            menu.set(place(1, i, count), this.look(player).gap().text("ww-you-have", "%amount%", currency.format(wallet)).click("look-choose").on(Menu.material(currency.icon(), Material.PAPER), "§e§l" + currency.namePlural()), click ->
                    this.sum(click.player(), new Sum(this.t(player, "ww-note-title"), Material.PAPER, "§e" + currency.namePlural(), List.of(this.t(player, "ww-you-have", "%amount%", currency.format(wallet))), currency, min, null, wallet, null, null,
                            (p, amount) -> this.act(p, () -> this.core(p, "withdraw", "withdraw", amount.toPlainString() + " " + currency.id()), this::banknotes), this::banknotes)));
        }
        menu.open(player);
    }

    private void request(Player player) {
        this.pick(player, this.t(player, "ww-request-who"), (p, who) -> {
            Currency currency = this.plugin.service().currencyManager().primary();
            this.sum(p, new Sum(this.t(p, "ww-request-sum"), Material.WRITABLE_BOOK, "§e" + who, List.of(this.t(p, "ww-request-lore")), currency, null, null, null,
                    List.of(BigDecimal.valueOf(50), BigDecimal.valueOf(100), BigDecimal.valueOf(500), BigDecimal.valueOf(1000), BigDecimal.valueOf(5000), BigDecimal.valueOf(10000), BigDecimal.valueOf(50000)), null,
                    (q, amount) -> {
                        q.closeInventory();
                        this.core(q, "payrequest", "payrequest", who + " " + amount.toPlainString());
                    }, this::request));
        }, false, null, 0);
    }

    // ------------------------------------------------------------------ treasury

    /** Казна: сколько где лежит; админ кликает по строке — выдать, добавить, убрать. / The treasury: what is where; an admin clicks a line to pay, add or remove. */
    private void treasury(Player player) {
        Treasury treasury = this.x().treasury();
        boolean manage = player.hasPermission("ibeconomy.treasury.manage");
        this.plugin.tasks().async(() -> {
            List<Object[]> list = new ArrayList<>();
            for (Currency currency : this.plugin.service().currencyManager().all()) {
                List<String> maps = currency.perWorldGroup() ? new ArrayList<>(this.plugin.service().groups().asMap().keySet()) : List.of(this.group(player));
                for (String map : maps.isEmpty() ? List.of(this.group(player)) : maps) {
                    BigDecimal amount = treasury.balance(currency, currency.storageGroup(map));
                    if (amount.signum() > 0 || manage && !this.plugin.noIncome(currency, currency.storageGroup(map))) {
                        list.add(new Object[] {currency, map, amount});
                    }
                }
            }
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(6, this.t(player, "ww-treasury-title"));
                menu.set(4, this.look(player).text("ww-treasury-help").on(Material.KNOWLEDGE_BOOK, this.t(player, "tw-help-name")), null);
                for (int i = 0; i < Math.min(28, list.size()); i++) {
                    Currency currency = (Currency) list.get(i)[0];
                    String map = (String) list.get(i)[1];
                    BigDecimal amount = (BigDecimal) list.get(i)[2];
                    Look look = this.look(player).gap().text("ww-map", "%map%", currency.perWorldGroup() ? this.plugin.groupDisplayName(map, player) : this.t(player, "holo-map-global"));
                    menu.set(INNER[i], (manage ? look.click("look-choose") : look).on(Menu.material(currency.icon(), Material.SUNFLOWER), "§a§l" + Text.strip(currency.format(amount))),
                            manage ? click -> this.vault(click.player(), currency, map, amount) : null);
                }
                if (list.isEmpty()) {
                    menu.set(22, Menu.item(Material.GRAY_DYE, this.t(player, "treasury-empty"), List.of()), null);
                }
                menu.open(player);
            });
        });
    }

    private void vault(Player player, Currency currency, String map, BigDecimal there) {
        Treasury treasury = this.x().treasury();
        String tail = currency.id() + " " + MapPick.shortName(map);
        List<BigDecimal> ready = List.of(BigDecimal.valueOf(100), BigDecimal.valueOf(500), BigDecimal.valueOf(1000), BigDecimal.valueOf(5000), BigDecimal.valueOf(10000), BigDecimal.valueOf(50000), BigDecimal.valueOf(100000));
        Consumer<Player> again = this::treasury;
        Menu menu = new Menu(3, this.t(player, "ww-treasury-title"));
        menu.set(4, this.look(player).gap().text("ww-map", "%map%", currency.perWorldGroup() ? this.plugin.groupDisplayName(map, player) : this.t(player, "holo-map-global"))
                .on(Menu.material(currency.icon(), Material.SUNFLOWER), "§a§l" + Text.strip(currency.format(there))), null);
        menu.set(11, this.look(player).text("ww-treasury-give-lore").click("look-choose").on(Material.PLAYER_HEAD, this.t(player, "ww-treasury-give")), click ->
                this.pick(click.player(), this.t(player, "ww-treasury-title"), (p, who) -> this.sum(p, new Sum(this.t(p, "ww-treasury-title"), Material.PLAYER_HEAD, "§e" + who, List.of("§a" + currency.format(there)), currency, null, null, there, null, null,
                        (q, amount) -> this.act(q, () -> this.run(q, treasury, ("give " + who + " " + amount.toPlainString() + " " + tail).split(" ")), again), again)), true, again, 0));
        menu.set(13, this.look(player).text("ww-treasury-add-lore").click("look-choose").on(Material.LIME_DYE, this.t(player, "ww-treasury-add")), click ->
                this.sum(click.player(), new Sum(this.t(player, "ww-treasury-title"), Material.LIME_DYE, this.t(player, "ww-treasury-add"), List.of("§a" + currency.format(there)), currency, null, null, null, ready, null,
                        (q, amount) -> this.act(q, () -> this.run(q, treasury, ("add " + amount.toPlainString() + " " + tail).split(" ")), again), again)));
        menu.set(15, this.look(player).text("ww-treasury-take-lore").click("look-choose").on(Material.RED_DYE, this.t(player, "ww-treasury-take")), click ->
                this.sum(click.player(), new Sum(this.t(player, "ww-treasury-title"), Material.RED_DYE, this.t(player, "ww-treasury-take"), List.of("§a" + currency.format(there)), currency, null, null, there, null, null,
                        (q, amount) -> this.act(q, () -> this.run(q, treasury, ("take " + amount.toPlainString() + " " + tail).split(" ")), again), again)));
        this.close(menu, player, again);
        menu.open(player);
    }

    // ------------------------------------------------------------------ subscriptions

    private void subscriptions(Player player) {
        Subscriptions subscriptions = this.x().subscriptions();
        List<Subscriptions.Plan> plans = subscriptions.plans().stream().filter(plan -> plan.permission().isBlank() || player.hasPermission(plan.permission())).limit(28).toList();
        List<BigDecimal> totals = plans.stream().map(plan -> subscriptions.total(player, plan)).toList();
        this.plugin.tasks().async(() -> {
            List<Long> next = plans.stream().map(plan -> subscriptions.nextTime(player.getUniqueId(), plan)).toList();
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(plans.size() > 7 ? 6 : 3, this.t(player, "ww-subs-title"));
                for (int i = 0; i < plans.size(); i++) {
                    Subscriptions.Plan plan = plans.get(i);
                    Currency currency = subscriptions.currency(plan.currency().isBlank() ? null : plan.currency());
                    menu.set(plans.size() > 7 ? INNER[i] : place(1, i, plans.size()), this.look(player).gap().price("look-price", currency, totals.get(i))
                            .text("ww-subs-next", "%time%", Look.time(this.plugin, player, next.get(i) - System.currentTimeMillis())).on(Material.CLOCK, "§e" + subscriptions.name(player, plan)), null);
                }
                if (plans.isEmpty()) {
                    menu.set(13, Menu.item(Material.GRAY_DYE, this.t(player, "ww-subs-none"), List.of()), null);
                }
                menu.open(player);
            });
        });
    }

    // ------------------------------------------------------------------ buttons with fields (/ibmenu)

    /**
     * Кнопка меню с полями (игрок, сумма…): по одному — игрок кликом, остальное в чат, потом выполняется её команда.
     * A menu button with fields (player, amount…): one by one — the player by a click, the rest in the chat, then its command runs.
     */
    void fields(Player player, String title, List<String> keys, Function<String, String> names, Consumer<String[]> done, Consumer<Player> back) {
        this.field(player, title, keys, new String[keys.size()], 0, names, done, back);
    }

    private void field(Player player, String title, List<String> keys, String[] values, int at, Function<String, String> names, Consumer<String[]> done, Consumer<Player> back) {
        if (at >= keys.size()) {
            done.accept(values);
            return;
        }
        if (keys.get(at).equals("player")) {
            this.pick(player, title, (p, who) -> {
                values[at] = who;
                p.closeInventory();
                this.field(p, title, keys, values, at + 1, names, done, back);
            }, true, back, 0);
            return;
        }
        this.x().chatInput().ask(player, "ww-ask-field", text -> {
            values[at] = text.trim();
            this.field(player, title, keys, values, at + 1, names, done, back);
        }, "%field%", names.apply(keys.get(at)).toLowerCase(Locale.ROOT));
    }
}

package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.config.Settings;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.gui.MenuHolder;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * Банк: вклад отдельно от кошелька, уровни с вместимостью и процентами.
 * Bank: savings separate from the wallet, levels with capacity and interest. Can be disabled in config.yml.
 */
public final class Bank {
    private final IBEconomy plugin;
    private final Map<UUID, Integer> levels = new ConcurrentHashMap<>();

    public Bank(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** Валюта кошелька, к которой относится банк. / The wallet currency the bank belongs to. */
    public Currency walletCurrency() {
        String id = this.plugin.settings().bankCurrency;
        Currency currency = id == null || id.isBlank() ? null : this.plugin.service().currencyManager().get(id);
        return currency == null ? this.plugin.service().currencyManager().primary() : currency;
    }

    /** Отдельная «валюта» для вкладов: id валюты + "-bank". / A separate "currency" for savings. */
    public static Currency savings(Currency wallet) {
        return new Currency(wallet.id() + "-bank", wallet.name(), wallet.namePlural(), wallet.symbol(), "{amount}{symbol}", wallet.decimals(),
                BigDecimal.ZERO, new HashMap<>(), BigDecimal.ZERO, null, wallet.perWorldGroup(), false, false, BigDecimal.ZERO, BigDecimal.ZERO,
                0, wallet.protectedFromWipes(), null, null, List.of(), wallet.icon(), false);
    }

    public int level(UUID uuid) {
        Integer cached = this.levels.get(uuid);
        if (cached != null) {
            return cached;
        }
        int level = 1;
        try {
            String value = this.plugin.service().accounts().storage().getData(uuid, "bank_level");
            if (value != null) {
                level = Integer.parseInt(value);
            }
        } catch (SQLException | NumberFormatException ignored) {
            // уровень 1
        }
        this.levels.put(uuid, level);
        return level;
    }

    private Settings.BankLevel levelSettings(int level) {
        List<Settings.BankLevel> all = this.plugin.settings().bankLevels;
        Settings.BankLevel result = all.isEmpty() ? new Settings.BankLevel(1, "10000", "1", "500", "0") : all.get(0);
        for (Settings.BankLevel each : all) {
            if (each.level() <= level) {
                result = each;
            }
        }
        return result;
    }

    private Settings.BankLevel next(int level) {
        for (Settings.BankLevel each : this.plugin.settings().bankLevels) {
            if (each.level() > level) {
                return each;
            }
        }
        return null;
    }

    private static BigDecimal number(String value) {
        BigDecimal parsed = Money.parse(value);
        return parsed == null ? BigDecimal.ZERO : parsed;
    }

    private BigDecimal capacity(UUID uuid) {
        return number(this.levelSettings(this.level(uuid)).capacity());
    }

    public BigDecimal saved(UUID uuid) {
        Currency wallet = this.walletCurrency();
        return this.plugin.service().accounts().balance(uuid, savings(wallet), this.plugin.service().groupOf(uuid));
    }

    /** Положить в банк. / Deposit into the bank. */
    public void deposit(Player player, BigDecimal requested) {
        Currency wallet = this.walletCurrency();
        Currency savings = savings(wallet);
        UUID uuid = player.getUniqueId();
        String group = this.plugin.service().groupOf(uuid);
        var accounts = this.plugin.service().accounts();
        BigDecimal space = this.capacity(uuid).subtract(accounts.balance(uuid, savings, group));
        BigDecimal amount = wallet.scale(requested.min(space));
        if (amount.signum() <= 0) {
            this.plugin.lang().send(player, "bank-full", "%capacity%", wallet.format(this.capacity(uuid)));
            return;
        }
        EconomyResult taken = accounts.withdraw(uuid, wallet, group, amount, TxType.BANK_IN, player.getName(), null, "bank deposit");
        if (!taken.success()) {
            this.plugin.lang().send(player, "result-not-enough", "%balance%", wallet.format(taken.balance()));
            return;
        }
        EconomyResult stored = accounts.deposit(uuid, savings, group, amount, TxType.BANK_IN, player.getName(), null, "bank deposit");
        if (!stored.success()) {
            accounts.deposit(uuid, wallet, group, amount, TxType.DEPOSIT, "refund", null, "bank deposit failed");
            this.plugin.lang().send(player, "result-failed", "%error%", stored.status().name());
            return;
        }
        if (this.plugin.extras() != null) {
            this.plugin.extras().quests().progress(uuid, "bank", null, 1); // 1.5.7
        }
        this.plugin.lang().send(player, "bank-deposited", "%amount%", wallet.format(amount), "%saved%", wallet.format(stored.balance()));
    }

    /** Снять из банка. / Withdraw from the bank. */
    public void withdraw(Player player, BigDecimal requested) {
        if (this.plugin.guard() != null && this.plugin.guard().blocked(player)) {
            return;
        }
        Currency wallet = this.walletCurrency();
        Currency savings = savings(wallet);
        UUID uuid = player.getUniqueId();
        String group = this.plugin.service().groupOf(uuid);
        var accounts = this.plugin.service().accounts();
        BigDecimal amount = wallet.scale(requested.min(accounts.balance(uuid, savings, group)));
        if (amount.signum() <= 0) {
            this.plugin.lang().send(player, "bank-empty");
            return;
        }
        EconomyResult taken = accounts.withdraw(uuid, savings, group, amount, TxType.BANK_OUT, player.getName(), null, "bank withdraw");
        if (!taken.success()) {
            this.plugin.lang().send(player, "bank-empty");
            return;
        }
        EconomyResult given = accounts.deposit(uuid, wallet, group, amount, TxType.BANK_OUT, player.getName(), null, "bank withdraw");
        if (!given.success()) {
            accounts.deposit(uuid, savings, group, amount, TxType.DEPOSIT, "refund", null, "bank withdraw failed");
            this.plugin.lang().send(player, "result-limit", "%max%", wallet.maxBalance() == null ? "-" : wallet.format(wallet.maxBalance()));
            return;
        }
        this.plugin.lang().send(player, "bank-withdrawn", "%amount%", wallet.format(amount), "%saved%", wallet.format(taken.balance()));
    }

    /** Повысить уровень банка. / Upgrade the bank level. */
    public void upgrade(Player player) {
        int current = this.level(player.getUniqueId());
        Settings.BankLevel next = this.next(current);
        Currency wallet = this.walletCurrency();
        if (next == null) {
            this.plugin.lang().send(player, "bank-max-level");
            return;
        }
        BigDecimal cost = number(next.upgradeCost());
        String group = this.plugin.service().groupOf(player.getUniqueId());
        if (cost.signum() > 0) {
            EconomyResult paid = this.plugin.service().accounts().withdraw(player.getUniqueId(), wallet, group, cost, TxType.BANK_UPGRADE,
                    player.getName(), null, "bank level " + next.level());
            if (!paid.success()) {
                this.plugin.lang().send(player, "result-not-enough", "%balance%", wallet.format(paid.balance()));
                return;
            }
        }
        try {
            this.plugin.service().accounts().storage().setData(player.getUniqueId(), "bank_level", String.valueOf(next.level()));
        } catch (SQLException exception) {
            if (cost.signum() > 0) {
                this.plugin.service().accounts().deposit(player.getUniqueId(), wallet, group, cost, TxType.DEPOSIT, "refund", null, "bank upgrade failed");
            }
            this.plugin.lang().send(player, "error", "%error%", exception.getMessage());
            return;
        }
        this.levels.put(player.getUniqueId(), next.level());
        this.plugin.lang().send(player, "bank-upgraded", "%level%", String.valueOf(next.level()),
                "%capacity%", wallet.format(number(next.capacity())), "%interest%", next.interestPercent());
    }

    /** Начислить проценты (по таймеру, в фоне). / Pay interest (timer, background). */
    public void payInterest() {
        Currency wallet = this.walletCurrency();
        Currency savings = savings(wallet);
        var accounts = this.plugin.service().accounts();
        // Кому начислять: только онлайн или всем, у кого есть вклад. / Who gets interest: online only or every saver.
        Map<UUID, java.util.Set<String>> savers = new HashMap<>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            savers.computeIfAbsent(player.getUniqueId(), key -> new java.util.HashSet<>()).add(savings.storageGroup(this.plugin.service().groupOf(player.getUniqueId())));
        }
        if (!this.plugin.settings().bankInterestOnlyOnline) {
            accounts.flush();
            try {
                for (var row : accounts.storage().allBalances()) {
                    if (row.currency().equals(savings.id()) && row.balance().signum() > 0) {
                        savers.computeIfAbsent(row.uuid(), key -> new java.util.HashSet<>()).add(row.group());
                    }
                }
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("Bank interest: " + exception.getMessage());
            }
        }
        for (Map.Entry<UUID, java.util.Set<String>> saver : savers.entrySet()) {
          for (String group : saver.getValue()) {
            UUID uuid = saver.getKey();
            Player player = Bukkit.getPlayer(uuid);
            // AFK-игрокам проценты не идут (иначе AFK-фермы). / No interest for AFK players (stops AFK farms).
            if (this.plugin.settings().bankInterestOnlyOnline && this.plugin.rewards() != null
                    && this.plugin.rewards().isAfk(uuid, this.plugin.settings().bankAfkMinutes)) {
                continue;
            }
            if (this.plugin.noIncome(wallet, group)) {
                continue; // в хабе проценты не начисляются / no interest in the hub
            }
            BigDecimal saved = accounts.balance(uuid, savings, group);
            if (saved.signum() <= 0) {
                continue;
            }
            Settings.BankLevel level = this.levelSettings(this.level(uuid));
            BigDecimal interest = this.interestOf(level, saved);
            if (interest.signum() > 0 && accounts.deposit(uuid, savings, group, interest, TxType.INTEREST, "bank", null, "interest").success()
                    && player != null) {
                this.plugin.lang().send(player, "bank-interest", "%amount%", wallet.format(interest), "%saved%", wallet.format(saved.add(interest)));
            }
          }
        }
    }

    public void forget(UUID uuid) {
        this.levels.remove(uuid);
    }

    // ------------------------------------------------------------------ command and menu

    public BaseCommand command(String name, List<String> aliases) {
        Bank bank = this;
        return new BaseCommand(this.plugin, name, aliases, "ibeconomy.bank") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                String action = args.length == 0 ? "menu" : args[0].toLowerCase(Locale.ROOT);
                Currency wallet = bank.walletCurrency();
                // на картах без заработка (хаб, no-income-maps) банк закрыт: иначе проценты капали бы в хабе
                // the bank is closed on no-income maps (the hub): otherwise interest would grow in the hub
                if (this.plugin.noIncome(player, wallet, wallet.storageGroup(this.plugin.service().groupOf(player.getUniqueId())))) {
                    return;
                }
                switch (action) {
                    case "deposit", "put", "withdraw", "take" -> {
                        if (args.length < 2) {
                            this.send(sender, "usage-bank", "%label%", label);
                            return;
                        }
                        boolean in = action.equals("deposit") || action.equals("put");
                        this.async(() -> {
                            BigDecimal amount;
                            if (args[1].equalsIgnoreCase("all")) {
                                amount = in ? this.plugin.service().balance(player.getUniqueId(), wallet) : bank.saved(player.getUniqueId());
                            } else {
                                amount = this.amount(sender, wallet, args[1]);
                                if (amount == null) {
                                    return;
                                }
                            }
                            if (in) {
                                bank.deposit(player, amount);
                            } else {
                                bank.withdraw(player, amount);
                            }
                        });
                    }
                    case "upgrade" -> this.async(() -> bank.upgrade(player));
                    case "info" -> this.async(() -> bank.info(player));
                    default -> this.plugin.tasks().player(player, () -> bank.openMenu(player));
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("deposit", "withdraw", "upgrade", "info") : args.length == 2 ? List.of("100", "1000", "all") : List.of();
            }
        };
    }

    /**
     * 1.4.3: сведения для окна банка: уровень, вместимость, процент, стоимость следующего уровня (null — максимум).
     * 1.4.3: data for the bank window: level, capacity, interest, next level cost (null — max level).
     */
    public Object[] summary(UUID uuid) {
        int level = this.level(uuid);
        Settings.BankLevel settings = this.levelSettings(level);
        Settings.BankLevel next = this.next(level);
        return new Object[] {level, number(settings.capacity()), settings.interestPercent(), next == null ? null : number(next.upgradeCost())};
    }

    /** 1.4.3: открыть банк — окном (1.21.6+) или меню-сундуком. / Open the bank — a window (1.21.6+) or a chest menu. */
    public void openMenu(Player player) {
        var menu = this.plugin.extras() == null ? null : this.plugin.extras().mainMenu();
        if (menu != null && menu.dialogs(player)) {
            com.igrobar.ibeconomy.extra.DialogScreens.bank(this.plugin, player);
        } else {
            BankMenu.open(this.plugin, this, player);
        }
    }

    /** Больше этого за раз не начислят. / No more than this per payout. */
    private static String limit(Currency wallet, Settings.BankLevel level) {
        BigDecimal max = number(level.maxInterest());
        return max.signum() > 0 ? wallet.format(max) : "∞";
    }

    /** Проценты за один раз с такой суммы. / The interest of one payout for this amount. */
    private BigDecimal interestOf(Settings.BankLevel level, BigDecimal saved) {
        BigDecimal interest = saved.multiply(number(level.interestPercent())).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN);
        BigDecimal max = number(level.maxInterest());
        return this.walletCurrency().scale((max.signum() > 0 ? interest.min(max) : interest).min(number(level.capacity()).subtract(saved)).max(BigDecimal.ZERO));
    }

    /** 1.5.7: в окне банка: сколько процентов и сколько прибавится сейчас. / In the bank window: the interest and what it adds right now. */
    private String interestLines(IBEconomy plugin, Player player, int level, BigDecimal saved) {
        Currency wallet = this.walletCurrency();
        Settings.BankLevel settings = this.levelSettings(level);
        BigDecimal now = this.interestOf(settings, saved);
        StringBuilder text = new StringBuilder(plugin.lang().get(player, "bank-w-interest", "%interest%", settings.interestPercent(),
                "%minutes%", String.valueOf(plugin.settings().bankInterestMinutes), "%max%", limit(wallet, settings)));
        if (saved.signum() > 0) {
            boolean full = saved.compareTo(number(settings.capacity())) >= 0;
            text.append('\n').append(full ? plugin.lang().get(player, "bank-w-full") : plugin.lang().get(player, "bank-w-now", "%amount%", wallet.format(now)));
        }
        if (plugin.settings().bankInterestOnlyOnline) {
            text.append('\n').append(plugin.lang().get(player, "bank-w-online"));
        }
        return text.append("\n \n").append(plugin.lang().get(player, "bank-w-any")).toString();
    }

    void info(Player player) {
        Currency wallet = this.walletCurrency();
        int level = this.level(player.getUniqueId());
        Settings.BankLevel settings = this.levelSettings(level);
        Settings.BankLevel next = this.next(level);
        this.plugin.lang().send(player, "bank-info", "%level%", String.valueOf(level), "%saved%", wallet.format(this.saved(player.getUniqueId())),
                "%capacity%", wallet.format(number(settings.capacity())), "%interest%", settings.interestPercent(),
                "%minutes%", String.valueOf(this.plugin.settings().bankInterestMinutes),
                "%next%", next == null ? "-" : wallet.format(number(next.upgradeCost())));
    }

    /** Меню банка: положить/снять 25%, 50%, 100% и повысить уровень. */
    static final class BankMenu implements MenuHolder {
        private final Bank bank;
        private Inventory inventory;

        private BankMenu(Bank bank) {
            this.bank = bank;
        }

        @Override
        public Inventory getInventory() {
            return this.inventory;
        }

        static final int HOME_SLOT = 18;
        static final int TERMS_SLOT = 26;

        static void open(IBEconomy plugin, Bank bank, Player player) {
            BankMenu menu = new BankMenu(bank);
            Currency wallet = bank.walletCurrency();
            UUID uuid = player.getUniqueId();
            menu.inventory = Bukkit.createInventory(menu, 27, plugin.lang().get(player, "menu-bank-title"));
            BigDecimal inWallet = plugin.service().balance(uuid, wallet);
            BigDecimal saved = bank.saved(uuid);
            int level = bank.level(uuid);
            menu.inventory.setItem(10, button(Material.LIME_DYE, plugin.lang().get(player, "menu-bank-deposit", "%percent%", "25")));
            menu.inventory.setItem(11, button(Material.LIME_DYE, plugin.lang().get(player, "menu-bank-deposit", "%percent%", "50")));
            menu.inventory.setItem(12, button(Material.EMERALD, plugin.lang().get(player, "menu-bank-deposit", "%percent%", "100")));
            menu.inventory.setItem(13, button(Material.GOLD_BLOCK, plugin.lang().get(player, "menu-bank-info", "%wallet%", wallet.format(inWallet),
                    "%saved%", wallet.format(saved), "%level%", String.valueOf(level), "%capacity%", wallet.format(bank.capacity(uuid)))
                    + "\n \n" + bank.interestLines(plugin, player, level, saved)));
            menu.inventory.setItem(14, button(Material.REDSTONE, plugin.lang().get(player, "menu-bank-withdraw", "%percent%", "100")));
            menu.inventory.setItem(15, button(Material.RED_DYE, plugin.lang().get(player, "menu-bank-withdraw", "%percent%", "50")));
            menu.inventory.setItem(16, button(Material.RED_DYE, plugin.lang().get(player, "menu-bank-withdraw", "%percent%", "25")));
            Settings.BankLevel next = bank.next(level);
            menu.inventory.setItem(22, button(Material.EXPERIENCE_BOTTLE, next == null ? plugin.lang().get(player, "menu-bank-max")
                    : plugin.lang().get(player, "menu-bank-upgrade", "%level%", String.valueOf(next.level()), "%cost%", wallet.format(number(next.upgradeCost())))
                    + "\n" + plugin.lang().get(player, "bank-w-upgrade", "%capacity%", wallet.format(number(next.capacity())), "%interest%", next.interestPercent(),
                    "%max%", limit(wallet, next))));
            var terms = plugin.extras() == null ? null : plugin.extras().terms();
            if (terms != null && terms.enabled() && player.hasPermission("ibeconomy.termdeposit")) {
                menu.inventory.setItem(TERMS_SLOT, button(Material.CLOCK, plugin.lang().get(player, "bank-w-terms"))); // 1.5.7
            }
            ItemStack home = com.igrobar.ibeconomy.extra.MainMenu.homeItem(plugin, player);
            if (home != null) {
                menu.inventory.setItem(HOME_SLOT, home); // 1.4.4: назад в главное меню / back to the main menu
            }
            com.igrobar.ibeconomy.extra.Look.dress(menu.inventory, 0);
            player.openInventory(menu.inventory);
        }

        private static ItemStack button(Material material, String text) {
            ItemStack item = new ItemStack(material);
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                String[] lines = text.split("\n");
                meta.setDisplayName(lines[0]);
                if (lines.length > 1) {
                    meta.setLore(List.of(lines).subList(1, lines.length));
                }
                item.setItemMeta(meta);
            }
            return item;
        }

        @Override
        public void click(IBEconomy plugin, Player player, int slot, boolean shift, boolean right) {
            if (slot == HOME_SLOT) {
                if (this.inventory.getItem(HOME_SLOT) != null) {
                    com.igrobar.ibeconomy.extra.MainMenu.goHome(plugin, player);
                }
                return;
            }
            if (slot == TERMS_SLOT) {
                if (this.inventory.getItem(TERMS_SLOT) != null) {
                    com.igrobar.ibeconomy.extra.TermDeposits.fromBank(plugin, player);
                }
                return;
            }
            int percent = switch (slot) {
                case 10, 16 -> 25;
                case 11, 15 -> 50;
                case 12, 14 -> 100;
                default -> 0;
            };
            plugin.tasks().async(() -> {
                Currency wallet = this.bank.walletCurrency();
                if (slot >= 10 && slot <= 12) {
                    BigDecimal amount = plugin.service().balance(player.getUniqueId(), wallet).multiply(BigDecimal.valueOf(percent)).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN);
                    this.bank.deposit(player, amount);
                } else if (slot >= 14 && slot <= 16) {
                    BigDecimal amount = this.bank.saved(player.getUniqueId()).multiply(BigDecimal.valueOf(percent)).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN);
                    this.bank.withdraw(player, amount);
                } else if (slot == 22) {
                    this.bank.upgrade(player);
                } else {
                    return;
                }
                plugin.tasks().player(player, () -> open(plugin, this.bank, player));
            });
        }
    }
}

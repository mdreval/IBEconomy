package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * Общая основа игр казино: настройки, ставка, лимиты, выигрыш, проигрыш, возврат, статистика.
 * Деньги всегда списываются в момент ставки; незавершённая игра при выключении или выходе возвращается.
 * Shared base of casino games: settings, the bet, limits, win, loss, refund, statistics.
 * Money is always taken when the bet is placed; an unfinished game is refunded on shutdown or quit.
 */
abstract class CasinoGame {
    final Casino casino;
    final IBEconomy plugin;
    final String id;
    ConfigurationSection cfg = new YamlConfiguration();

    /** Ставка игрока: кто, в какой валюте, на какой карте и сколько. / A player's stake. */
    record Stake(UUID uuid, String name, Currency currency, String group, BigDecimal amount) {
    }

    CasinoGame(Casino casino, String id) {
        this.casino = casino;
        this.plugin = casino.plugin;
        this.id = id;
    }

    void load(ConfigurationSection section) {
        this.cfg = section == null ? new YamlConfiguration() : section;
        this.reloaded();
    }

    void reloaded() {
    }

    /** Игра против сервера (лимит в день, преимущество сервера). / A game against the server. */
    abstract boolean house();

    abstract Material icon();

    /** Открыть игру из меню казино, кнопки или NPC. / Open the game from the casino menu, a button or an NPC. */
    abstract void open(Player player);

    /**
     * Кнопки после конца игры: «Назад» — меню казино, «Ещё раз» — меню этой игры (againSlot &lt; 0 — без неё).
     * Ставятся только когда раунд уже сыгран, поэтому уйти, не доиграв, нельзя.
     * Buttons after the game is over: Back — the casino menu, Play again — this game's menu.
     */
    void endButtons(Player player, Menu menu, int backSlot, int againSlot) {
        menu.set(backSlot, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        if (againSlot >= 0) {
            menu.set(againSlot, Menu.item(Material.LIME_CONCRETE, this.casino.text(player, "casino-again"), List.of()),
                    click -> this.plugin.tasks().player(click.player(), () -> this.open(click.player())));
        }
    }

    /** Открытые меню, которые обновляются на лету (краш, рулетка). / Menus updated live (crash, roulette). */
    final java.util.Map<UUID, Menu> watching = new java.util.concurrent.ConcurrentHashMap<>();

    void watch(Player player, Menu menu) {
        UUID uuid = player.getUniqueId();
        this.watching.put(uuid, menu);
        menu.onClose(closer -> this.watching.remove(closer.getUniqueId(), menu));
    }

    /** Обновить все открытые меню (в потоке игрока). / Refresh every open menu (on the player's thread). */
    void refreshWatchers(java.util.function.BiConsumer<Player, Menu> update) {
        for (java.util.Map.Entry<UUID, Menu> entry : this.watching.entrySet()) {
            Player player = Bukkit.getPlayer(entry.getKey());
            if (player == null) {
                this.watching.remove(entry.getKey(), entry.getValue());
                continue;
            }
            Menu menu = entry.getValue();
            this.plugin.tasks().player(player, () -> {
                if (this.watching.get(player.getUniqueId()) == menu) {
                    update.accept(player, menu);
                }
            });
        }
    }

    List<BaseCommand> commands() {
        return List.of();
    }

    void minute() {
    }

    void join(Player player) {
        // незавершённая игра после падения сервера — вернуть ставку / an unfinished game after a crash — refund
        if (this.house()) {
            UUID uuid = player.getUniqueId();
            this.plugin.tasks().async(() -> {
                String open = this.casino.dataOf(uuid, "casino_open:" + this.id);
                if (open != null) {
                    this.casino.dataSet(uuid, "casino_open:" + this.id, null);
                    String[] parts = open.split("\\|");
                    Currency currency = parts.length > 2 ? this.plugin.service().currencyManager().get(parts[0]) : null;
                    BigDecimal amount = parts.length > 2 ? Money.parse(parts[2]) : null;
                    if (currency != null && amount != null && amount.signum() > 0) {
                        this.casino.accountsOf().deposit(uuid, currency, parts[1], amount, TxType.CASINO_REFUND, "casino", null, "casino " + this.id + " refund");
                        this.plugin.tasks().player(player, () -> this.casino.say(player, "casino-refund", "%game%", this.name(player),
                                "%amount%", currency.format(amount)));
                    }
                }
            });
        }
    }

    /** Выключение плагина: вернуть или доиграть открытые ставки. / Plugin shutdown: refund or settle open bets. */
    void shutdown() {
    }

    String placeholder(OfflinePlayer player, String params) {
        return null;
    }

    // ------------------------------------------------------------------ settings

    boolean enabled() {
        return this.casino.enabled() && this.cfg.getBoolean("enabled", true);
    }

    String permission() {
        return "ibeconomy.casino." + this.id;
    }

    boolean allowed(CommandSender sender) {
        return sender.hasPermission(this.permission());
    }

    String commandName() {
        String name = this.cfg.getString("command", this.id);
        return name == null || name.isBlank() ? this.id : name.trim();
    }

    List<String> commandAliases(List<String> fallback) {
        return this.cfg.contains("aliases") ? this.cfg.getStringList("aliases") : fallback;
    }

    /** Валюта игры; рубины и другие доп. валюты — только если разрешены. / The game currency; extra currencies only when allowed. */
    Currency currency() {
        var manager = this.plugin.service().currencyManager();
        String wanted = this.cfg.getString("currency", "");
        Currency currency = wanted == null || wanted.isBlank() ? null : manager.get(wanted);
        if (currency == null) {
            return manager.primary();
        }
        return currency.primary() || this.casino.allowExtraCurrencies() ? currency : manager.primary();
    }

    /** Карта ставки: выбранная голограммой/NPC/кнопкой или та, где игрок стоит. / The map of the bet. */
    String group(UUID uuid) {
        return this.currency().storageGroup(this.casino.effectiveGroup(uuid));
    }

    BigDecimal min() {
        return this.money("min", "10");
    }

    BigDecimal max() {
        return this.money("max", "100000");
    }

    /** Налог с банка игроков (в казну), %. / The tax on the players' pot (to the treasury), %. */
    BigDecimal fee() {
        return this.money("fee-percent", "5");
    }

    /** Преимущество сервера, %. / The house edge, %. */
    double edge() {
        // счастливый час (economy-events: casino-edge-minus) уменьшает преимущество сервера / a happy hour lowers the edge
        double minus = this.plugin.extras() == null || this.plugin.extras().events() == null ? 0 : this.plugin.extras().events().casinoEdgeMinus(null);
        return Math.max(0, Math.min(50, this.cfg.getDouble("house-edge", 10.0) - minus));
    }

    int dailyPlays() {
        return Math.max(0, this.cfg.getInt("daily-plays", this.house() ? 10 : 0));
    }

    BigDecimal money(String key, String fallback) {
        BigDecimal value = Money.parse(this.cfg.getString(key, fallback));
        return value == null ? Money.parse(fallback) : value;
    }

    String name(CommandSender viewer) {
        return this.plugin.lang().get(viewer, "casino-game-" + this.id);
    }

    String name(String language) {
        return Text.color(this.plugin.lang().raw(language, "casino-game-" + this.id));
    }

    // ------------------------------------------------------------------ the bet

    /** Проверки без денег: игра включена, право, лимиты ставки. / Checks without money. */
    boolean canBet(Player player, BigDecimal amount) {
        if (!this.enabled()) {
            this.casino.say(player, "casino-game-off", "%game%", this.name(player));
            return false;
        }
        if (!this.allowed(player)) {
            this.casino.say(player, "no-permission");
            return false;
        }
        if (this.casino.isBlocked(player) || !this.casino.checkMap(player)) {
            return false;
        }
        this.casino.touchPlayGroup(player.getUniqueId());
        Currency currency = this.currency();
        BigDecimal max = this.max();
        if (amount == null || amount.signum() <= 0 || amount.compareTo(this.min()) < 0 || max.signum() > 0 && amount.compareTo(max) > 0) {
            this.casino.say(player, "casino-bet-limits", "%min%", currency.format(this.min()), "%max%", max.signum() > 0 ? currency.format(max) : "∞");
            return false;
        }
        return true;
    }

    /**
     * Взять ставку: лимиты дня, деньги. Затем then — в потоке игрока.
     * Take the bet: daily limits, money. Then — on the player's thread.
     */
    void bet(Player player, BigDecimal raw, Consumer<Stake> then) {
        this.bet(player, raw, then, null);
    }

    /** То же, onFail — если ставку взять не удалось (в потоке игрока). / Same, onFail — when the bet failed. */
    void bet(Player player, BigDecimal raw, Consumer<Stake> then, Runnable onFail) {
        Currency currency = this.currency();
        BigDecimal amount = raw == null ? null : currency.scale(raw);
        Runnable fail = onFail == null ? () -> { } : onFail;
        if (!this.canBet(player, amount)) {
            fail.run();
            return;
        }
        UUID uuid = player.getUniqueId();
        String group = this.group(uuid);
        String name = player.getName();
        boolean unlimited = player.hasPermission("ibeconomy.casino.unlimited");
        this.plugin.tasks().async(() -> {
            synchronized (this.casino.lock(uuid)) {
                int limit = this.dailyPlays();
                int played = this.playsToday(uuid);
                if (!unlimited && limit > 0 && played >= limit) {
                    this.plugin.tasks().player(player, () -> {
                        this.casino.say(player, "casino-limit-plays", "%game%", this.name(player), "%max%", String.valueOf(limit));
                        fail.run();
                    });
                    return;
                }
                BigDecimal lossLimit = this.casino.dailyLossLimit();
                if (!unlimited && lossLimit.signum() > 0) {
                    BigDecimal lost = this.casino.lostToday(uuid, currency);
                    if (lost.add(amount).compareTo(lossLimit) > 0) {
                        BigDecimal left = lossLimit.subtract(lost).max(BigDecimal.ZERO);
                        this.plugin.tasks().player(player, () -> {
                            this.casino.say(player, "casino-limit-loss", "%limit%", currency.format(lossLimit), "%left%", currency.format(left));
                            fail.run();
                        });
                        return;
                    }
                }
                TxType type = this.house() ? TxType.HOUSE_BET : TxType.CASINO_BET;
                if (!this.casino.accountsOf().withdraw(uuid, currency, group, amount, type, name, null, "casino " + this.id).success()) {
                    BigDecimal balance = this.casino.accountsOf().balance(uuid, currency, group);
                    this.plugin.tasks().player(player, () -> {
                        this.casino.say(player, "result-not-enough", "%balance%", currency.format(balance));
                        fail.run();
                    });
                    return;
                }
                this.casino.dataSet(uuid, "casino_plays:" + this.id, today() + ":" + (played + 1));
                this.casino.addLoss(uuid, currency, amount);
                Stake stake = new Stake(uuid, name, currency, group, amount);
                if (this.house()) {
                    this.casino.dataSet(uuid, "casino_open:" + this.id, currency.id() + "|" + group + "|" + amount.toPlainString());
                }
                this.plugin.tasks().player(player, () -> then.accept(stake));
            }
        });
    }

    int playsToday(UUID uuid) {
        String value = this.casino.dataOf(uuid, "casino_plays:" + this.id);
        if (value == null || !value.startsWith(today() + ":")) {
            return 0;
        }
        try {
            return Integer.parseInt(value.substring(value.indexOf(':') + 1));
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    /** Осталось игр сегодня, -1 — без лимита. / Games left today, -1 — unlimited. */
    int playsLeft(UUID uuid) {
        int limit = this.dailyPlays();
        return limit <= 0 ? -1 : Math.max(0, limit - this.playsToday(uuid));
    }

    static String today() {
        return java.time.LocalDate.now().toString();
    }

    // ------------------------------------------------------------------ results

    /**
     * Выигрыш: payout — всё, что игрок получает (вместе со ставкой). Без сообщения, если silent.
     * A win: payout — everything the player gets back (stake included).
     */
    void win(Stake stake, BigDecimal payout, boolean silent) {
        BigDecimal prize = stake.currency().scale(payout);
        this.plugin.tasks().async(() -> {
            this.closeOpen(stake.uuid());
            if (prize.signum() > 0) {
                TxType type = this.house() ? TxType.HOUSE_WIN : TxType.CASINO_WIN;
                this.casino.accountsOf().deposit(stake.uuid(), stake.currency(), stake.group(), prize, type, "casino", null, "casino " + this.id);
            }
            this.casino.addLoss(stake.uuid(), stake.currency(), prize.negate());
            this.casino.record(stake.uuid(), this.id, stake.group(), true, stake.amount(), prize.subtract(stake.amount()));
        });
        Player player = Bukkit.getPlayer(stake.uuid());
        if (!silent && player != null) {
            // экран — только когда выиграл больше, чем поставил / the screen — only when more than the bet was won
            boolean seen = prize.compareTo(stake.amount()) > 0 && this.plugin.extras().winScreen().money(stake.uuid(), "casino", stake.currency(), prize);
            if (!seen) {
                this.plugin.tasks().player(player, () -> this.casino.say(player, "casino-win", "%game%", this.name(player), "%amount%", stake.currency().format(prize)));
            }
        }
        BigDecimal bigWin = this.casino.broadcastMin();
        if (bigWin.signum() > 0 && prize.subtract(stake.amount()).compareTo(bigWin) >= 0) {
            this.casino.broadcast("casino-big-win", "%player%", stake.name(), "%amount%", stake.currency().format(prize), "%game%", this.id);
        }
    }

    void lose(Stake stake, boolean silent) {
        this.plugin.tasks().async(() -> {
            this.closeOpen(stake.uuid());
            this.casino.record(stake.uuid(), this.id, stake.group(), false, stake.amount(), stake.amount().negate());
        });
        Player player = Bukkit.getPlayer(stake.uuid());
        if (!silent && player != null) {
            this.plugin.tasks().player(player, () -> this.casino.say(player, "casino-lose", "%game%", this.name(player),
                    "%amount%", stake.currency().format(stake.amount())));
        }
    }

    /** Вернуть ставку (игра не состоялась): лимит игр тоже возвращается. / Refund (the game did not happen). */
    void refund(Stake stake, boolean silent) {
        this.plugin.tasks().async(() -> {
            this.closeOpen(stake.uuid());
            this.casino.accountsOf().deposit(stake.uuid(), stake.currency(), stake.group(), stake.amount(), TxType.CASINO_REFUND, "casino", null,
                    "casino " + this.id + " refund");
            this.casino.addLoss(stake.uuid(), stake.currency(), stake.amount().negate());
            int played = this.playsToday(stake.uuid());
            if (played > 0) {
                this.casino.dataSet(stake.uuid(), "casino_plays:" + this.id, today() + ":" + (played - 1));
            }
        });
        Player player = Bukkit.getPlayer(stake.uuid());
        if (!silent && player != null) {
            this.plugin.tasks().player(player, () -> this.casino.say(player, "casino-refund", "%game%", this.name(player),
                    "%amount%", stake.currency().format(stake.amount())));
        }
    }

    private void closeOpen(UUID uuid) {
        if (this.house()) {
            this.casino.dataSet(uuid, "casino_open:" + this.id, null);
        }
    }

    /** Налог с банка игроков (PvP) в казну; возвращает, сколько остаётся победителю. / Tax on a PvP pot. */
    BigDecimal taxPot(Currency currency, String group, BigDecimal pot) {
        BigDecimal fee = currency.scale(percent(pot, this.fee()));
        if (fee.signum() > 0) {
            this.casino.collect(this.id.equals("coinflip") ? "coinflip" : "casino", currency, group, fee, this.id);
        }
        return pot.subtract(fee);
    }

    static BigDecimal percent(BigDecimal amount, BigDecimal percent) {
        if (amount == null || percent == null || percent.signum() <= 0) {
            return BigDecimal.ZERO;
        }
        return amount.multiply(percent).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN);
    }

    /** Множитель с учётом преимущества сервера. / A multiplier after the house edge. */
    double withEdge(double fair) {
        return fair * (1 - this.edge() / 100.0);
    }

    static String mult(double multiplier) {
        return String.format(Locale.ROOT, "%.2f", multiplier);
    }

    // ------------------------------------------------------------------ menu helpers

    /** Строка «сумма» для кнопок ставки. / Bet button amounts. */
    List<BigDecimal> quickBets() {
        List<BigDecimal> out = new ArrayList<>();
        for (String text : this.cfg.getStringList("quick-bets")) {
            BigDecimal value = Money.parse(text);
            if (value != null && value.signum() > 0) {
                out.add(value);
            }
        }
        if (out.isEmpty()) {
            for (String text : List.of("100", "500", "1000", "5000")) {
                out.add(new BigDecimal(text));
            }
        }
        return out;
    }

    /** Спросить сумму в чате и сделать ставку. / Ask the amount in chat and bet. */
    void askAmount(Player player, Consumer<BigDecimal> then) {
        Currency currency = this.currency();
        this.casino.ask(player, "casino-amount-prompt", text -> {
            BigDecimal value = Money.parse(text.trim());
            if (value == null || value.signum() <= 0) {
                this.casino.say(player, "invalid-amount", "%input%", text);
                return;
            }
            then.accept(currency.scale(value));
        }, "%min%", currency.format(this.min()), "%max%", this.max().signum() > 0 ? currency.format(this.max()) : "∞");
    }
}

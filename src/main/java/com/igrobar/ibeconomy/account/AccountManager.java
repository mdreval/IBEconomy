package com.igrobar.ibeconomy.account;

import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.storage.Storage;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Все деньги проходят здесь. Балансы держатся в памяти и пишутся в базу пачками в фоне.
 * All money goes through here. Balances are kept in memory and written to the database in background batches.
 */
public final class AccountManager {

    /** События до и после операции (в плагине — события Bukkit). / Events before and after an operation. */
    public interface Events {
        boolean allow(UUID player, Currency currency, String group, TxType type, BigDecimal amount, String actor, String reason);

        void changed(UUID player, Currency currency, String group, TxType type, BigDecimal oldBalance, BigDecimal newBalance, String actor, String reason);

        Events NONE = new Events() {
            @Override
            public boolean allow(UUID player, Currency currency, String group, TxType type, BigDecimal amount, String actor, String reason) {
                return true;
            }

            @Override
            public void changed(UUID player, Currency currency, String group, TxType type, BigDecimal oldBalance, BigDecimal newBalance, String actor, String reason) {
            }
        };
    }

    /**
     * Сеть серверов (BungeeCord / Velocity): изменения сразу пишутся в общую базу, а другим серверам уходит сообщение.
     * null — один сервер (обычный режим: деньги в памяти, запись в базу пачками).
     * Server network (BungeeCord / Velocity): changes go straight to the shared database and other servers get a message.
     * null — single server (normal mode: money in memory, written to the database in batches).
     */
    public interface Network {
        void publish(String message);
    }

    private final Storage storage;
    private final Logger logger;
    private final Map<UUID, Account> accounts = new ConcurrentHashMap<>();
    private final ConcurrentLinkedQueue<Rows.Transaction> pendingTransactions = new ConcurrentLinkedQueue<>();
    private final ReentrantLock flushLock = new ReentrantLock();
    private final java.util.Set<UUID> noStartingBalance = ConcurrentHashMap.newKeySet();
    private volatile Events events = Events.NONE;
    private volatile Network network;
    private volatile ExternalBackend external;
    private volatile Currency externalCurrency;
    private volatile boolean logTransactions = true;
    private volatile long offlineCacheMillis = 5 * 60_000L;

    public AccountManager(Storage storage, Logger logger) {
        this.storage = storage;
        this.logger = logger;
    }

    public void setEvents(Events events) {
        this.events = events == null ? Events.NONE : events;
    }

    public void setLogTransactions(boolean logTransactions) {
        this.logTransactions = logTransactions;
    }

    public void setOfflineCacheMinutes(int minutes) {
        this.offlineCacheMillis = Math.max(1, minutes) * 60_000L;
    }

    /** Основная валюта хранится в другом плагине. null — в нашем. / Primary currency lives in another plugin. */
    public void setExternal(ExternalBackend backend, Currency primary) {
        this.external = backend;
        this.externalCurrency = backend == null ? null : primary;
    }

    public ExternalBackend external() {
        return this.external;
    }

    public boolean isExternal(Currency currency) {
        return this.external != null && this.externalCurrency != null && this.externalCurrency.id().equals(currency.id());
    }

    public Storage storage() {
        return this.storage;
    }

    public void setNetwork(Network network) {
        this.network = network;
    }

    public boolean networked() {
        return this.network != null;
    }

    // ------------------------------------------------------------------ loading

    /** Загрузить игрока (в фоне при входе). / Load a player (in background on join). */
    public Account load(UUID uuid, String name) {
        Account account = this.account(uuid);
        if (name != null && !name.equals(account.name)) {
            account.name = name;
            account.playerDirty = true;
        }
        return account;
    }

    /** Аккаунт из памяти или из базы. / Account from memory or from the database. */
    public Account account(UUID uuid) {
        Account account = this.accounts.computeIfAbsent(uuid, this::read);
        account.lastAccess = System.currentTimeMillis();
        return account;
    }

    public Account cached(UUID uuid) {
        return this.accounts.get(uuid);
    }

    public Collection<Account> cachedAccounts() {
        return Collections.unmodifiableCollection(this.accounts.values());
    }

    private Account read(UUID uuid) {
        Account account = new Account(uuid);
        try {
            account.balances.putAll(this.storage.loadBalances(uuid));
            Rows.Player player = this.storage.loadPlayer(uuid);
            if (player != null) {
                account.name = player.name();
                account.lastSeen = player.lastSeen();
                account.currentGroup = player.lastGroup();
                account.payToggleOff = player.payToggleOff();
                account.hiddenTop = player.hiddenTop();
            }
        } catch (SQLException exception) {
            this.logger.log(Level.SEVERE, "Could not load account " + uuid, exception);
            throw new IllegalStateException("Database error while loading " + uuid, exception);
        }
        return account;
    }

    public void setOnline(UUID uuid, String name, boolean online, String worldGroup) {
        Account account = this.load(uuid, name);
        account.online = online;
        if (worldGroup != null && !worldGroup.equals(account.currentGroup)) {
            account.currentGroup = worldGroup;
            account.playerDirty = true;
        }
        if (!online) {
            account.lastSeen = System.currentTimeMillis();
            account.playerDirty = true;
        }
    }

    public void setGroup(UUID uuid, String worldGroup) {
        Account account = this.account(uuid);
        if (worldGroup != null && !worldGroup.equals(account.currentGroup)) {
            account.currentGroup = worldGroup;
            account.playerDirty = true;
        }
    }

    public void setPayToggleOff(UUID uuid, boolean off) {
        Account account = this.account(uuid);
        account.payToggleOff = off;
        account.playerDirty = true;
    }

    /** Счета без стартового баланса (общие счета). / Accounts without a starting balance (shared accounts). */
    public void markNoStartingBalance(UUID uuid) {
        this.noStartingBalance.add(uuid);
    }

    /** Скрыть или показать вручную (/ibe hide|unhide, общие счета). / Hide or show by hand (/ibe hide|unhide, shared accounts). */
    public void setHiddenFromTop(UUID uuid, boolean hidden) {
        Account account = this.account(uuid);
        account.hiddenTop = hidden ? 1 : 0;
        account.playerDirty = true;
    }

    /**
     * Скрытие по праву ibeconomy.top.exempt: не трогает скрытие командой.
     * Hiding by the ibeconomy.top.exempt permission: never undoes a hide made by command.
     */
    public void setHiddenByPermission(UUID uuid, boolean exempt) {
        Account account = this.account(uuid);
        if (exempt && account.hiddenTop == 0) {
            account.hiddenTop = 2;
            account.playerDirty = true;
        } else if (!exempt && account.hiddenTop == 2) {
            account.hiddenTop = 0;
            account.playerDirty = true;
        }
    }

    // ------------------------------------------------------------------ reading

    public BigDecimal balance(UUID uuid, Currency currency, String worldGroup) {
        if (this.isExternal(currency)) {
            return currency.scale(this.external.balance(uuid));
        }
        Account account = this.account(uuid);
        synchronized (account) {
            return this.current(account, currency, currency.storageGroup(worldGroup));
        }
    }

    /** Все сохранённые группы валюты у игрока. / All stored groups of a currency for a player. */
    public Map<String, BigDecimal> balancesByGroup(UUID uuid, Currency currency) {
        Account account = this.account(uuid);
        Map<String, BigDecimal> result = new java.util.TreeMap<>();
        String prefix = currency.id() + ":";
        synchronized (account) {
            for (Map.Entry<String, BigDecimal> entry : account.balances.entrySet()) {
                if (entry.getKey().startsWith(prefix)) {
                    result.put(entry.getKey().substring(prefix.length()), entry.getValue());
                }
            }
        }
        return result;
    }

    private BigDecimal current(Account account, Currency currency, String storageGroup) {
        String key = Account.key(currency.id(), storageGroup);
        BigDecimal value = account.balances.get(key);
        if (value == null) {
            value = this.startFor(account.uuid, currency, storageGroup);
            account.balances.put(key, value);
            if (this.network == null) {
                // В сети стартовый баланс создаётся в базе при первой операции. / In a network it is created on the first operation.
                account.dirty.add(key);
            }
        }
        return value;
    }

    private BigDecimal startFor(UUID uuid, Currency currency, String storageGroup) {
        return this.noStartingBalance.contains(uuid) ? BigDecimal.ZERO : currency.scale(currency.startingBalance(storageGroup));
    }

    // ------------------------------------------------------------------ changing

    public EconomyResult deposit(UUID uuid, Currency currency, String worldGroup, BigDecimal amount, TxType type, String actor, UUID other, String reason) {
        return this.change(uuid, currency, worldGroup, amount, type, actor, other, reason, Mode.ADD);
    }

    public EconomyResult withdraw(UUID uuid, Currency currency, String worldGroup, BigDecimal amount, TxType type, String actor, UUID other, String reason) {
        return this.change(uuid, currency, worldGroup, amount, type, actor, other, reason, Mode.SUBTRACT);
    }

    public EconomyResult set(UUID uuid, Currency currency, String worldGroup, BigDecimal amount, TxType type, String actor, String reason) {
        return this.change(uuid, currency, worldGroup, amount, type, actor, null, reason, Mode.SET);
    }

    private enum Mode { ADD, SUBTRACT, SET }

    private EconomyResult change(UUID uuid, Currency currency, String worldGroup, BigDecimal rawAmount, TxType type, String actor,
                                 UUID other, String reason, Mode mode) {
        if (rawAmount == null) {
            return EconomyResult.fail(EconomyResult.Status.INVALID_AMOUNT, "null");
        }
        BigDecimal amount = currency.scale(rawAmount);
        if (mode != Mode.SET && amount.signum() <= 0) {
            return EconomyResult.fail(EconomyResult.Status.INVALID_AMOUNT, amount, BigDecimal.ZERO);
        }
        String group = currency.storageGroup(worldGroup);
        if (!this.events.allow(uuid, currency, group, type, amount, actor, reason)) {
            return EconomyResult.fail(EconomyResult.Status.CANCELLED, amount, BigDecimal.ZERO);
        }
        if (this.isExternal(currency)) {
            return this.changeExternal(uuid, currency, group, amount, type, actor, other, reason, mode);
        }
        if (this.network != null) {
            return this.changeNetwork(uuid, currency, group, amount, type, actor, other, reason, mode);
        }
        Account account = this.account(uuid);
        BigDecimal before;
        BigDecimal after;
        synchronized (account) {
            before = this.current(account, currency, group);
            after = switch (mode) {
                case ADD -> before.add(amount);
                case SUBTRACT -> before.subtract(amount);
                case SET -> amount;
            };
            EconomyResult.Status problem = this.check(currency, before, after, mode);
            if (problem != null) {
                return EconomyResult.fail(problem, amount, before);
            }
            String key = Account.key(currency.id(), group);
            account.balances.put(key, after);
            account.dirty.add(key);
            account.lastAccess = System.currentTimeMillis();
        }
        this.record(uuid, currency, group, type, mode == Mode.SET ? after : amount, after, actor, other, reason);
        this.events.changed(uuid, currency, group, type, before, after, actor, reason);
        return EconomyResult.ok(amount, after);
    }

    /** Изменение в сети: сразу в базу одной атомарной командой. / Network change: straight to the database, atomically. */
    private EconomyResult changeNetwork(UUID uuid, Currency currency, String group, BigDecimal amount, TxType type, String actor,
                                        UUID other, String reason, Mode mode) {
        Account account = this.account(uuid);
        String key = Account.key(currency.id(), group);
        BigDecimal before;
        BigDecimal after;
        synchronized (account) {
            try {
                BigDecimal start = this.startFor(uuid, currency, group);
                this.storage.ensureBalance(uuid, currency.id(), group, start);
                if (mode == Mode.SET) {
                    before = orElse(this.storage.readBalance(uuid, currency.id(), group), start);
                    EconomyResult.Status problem = this.check(currency, before, amount, Mode.SET);
                    if (problem != null) {
                        account.balances.put(key, before);
                        return EconomyResult.fail(problem, amount, before);
                    }
                    this.storage.saveBalances(List.of(new Rows.Balance(uuid, currency.id(), group, amount)));
                    after = amount;
                } else {
                    BigDecimal delta = mode == Mode.ADD ? amount : amount.negate();
                    if (!this.storage.addBalance(uuid, currency.id(), group, delta, currency.minBalance(), currency.maxBalance())) {
                        BigDecimal now = orElse(this.storage.readBalance(uuid, currency.id(), group), start);
                        account.balances.put(key, now);
                        EconomyResult.Status problem = this.check(currency, now, now.add(delta), mode);
                        return EconomyResult.fail(problem == null ? EconomyResult.Status.NOT_ENOUGH : problem, amount, now);
                    }
                    after = orElse(this.storage.readBalance(uuid, currency.id(), group), start);
                    before = after.subtract(delta);
                }
            } catch (SQLException exception) {
                this.logger.log(Level.SEVERE, "Network balance change failed for " + uuid, exception);
                return EconomyResult.fail(EconomyResult.Status.FAILED, String.valueOf(exception.getMessage()));
            }
            account.balances.put(key, after);
            account.dirty.remove(key);
            account.lastAccess = System.currentTimeMillis();
        }
        this.announce(uuid, key, after);
        this.record(uuid, currency, group, type, mode == Mode.SET ? after : amount, after, actor, other, reason);
        this.events.changed(uuid, currency, group, type, before, after, actor, reason);
        return EconomyResult.ok(amount, after);
    }

    private static BigDecimal orElse(BigDecimal value, BigDecimal fallback) {
        return value == null ? fallback : value;
    }

    /** Сообщить другим серверам новый баланс. / Tell the other servers the new balance. */
    private void announce(UUID uuid, String key, BigDecimal balance) {
        Network current = this.network;
        if (current != null) {
            // Только «изменился»: получатель сам перечитает из базы, так порядок сообщений не важен.
            // Only "changed": the receiver re-reads from the database, so message order does not matter.
            current.publish("B\t" + uuid + "\t" + key);
        }
    }

    /** Сообщение от другого сервера. / A message from another server. */
    public void applyRemote(String message) {
        String[] parts = message.split("\t");
        switch (parts[0]) {
            case "B" -> {
                if (parts.length < 3) {
                    return;
                }
                UUID uuid = UUID.fromString(parts[1]);
                Account account = this.accounts.get(uuid);
                int split = parts[2].indexOf(':');
                if (account == null || split <= 0) {
                    return;
                }
                synchronized (account) {
                    if (account.dirty.contains(parts[2])) {
                        return;
                    }
                    try {
                        BigDecimal fresh = this.storage.readBalance(uuid, parts[2].substring(0, split), parts[2].substring(split + 1));
                        if (fresh == null) {
                            account.balances.remove(parts[2]);
                        } else {
                            account.balances.put(parts[2], fresh);
                        }
                    } catch (SQLException exception) {
                        this.logger.log(Level.WARNING, "Could not refresh " + uuid, exception);
                    }
                }
            }
            case "G" -> {
                // игрок теперь на другом сервере, его карта — та / the player is on another server now and their map is that one
                Account account = parts.length < 3 ? null : this.accounts.get(UUID.fromString(parts[1]));
                if (account != null && !account.online) {
                    account.currentGroup = parts[2];
                    account.playerDirty = false;
                }
            }
            case "R" -> this.reloadAll();
            default -> {
                // неизвестное сообщение / unknown message
            }
        }
    }

    /** Перечитать балансы игрока из базы. / Re-read a player's balances from the database. */
    public void refresh(UUID uuid) {
        Account account = this.accounts.get(uuid);
        if (account == null) {
            return;
        }
        try {
            Map<String, BigDecimal> fresh = this.storage.loadBalances(uuid);
            synchronized (account) {
                account.balances.keySet().removeIf(key -> !account.dirty.contains(key) && !fresh.containsKey(key));
                for (Map.Entry<String, BigDecimal> entry : fresh.entrySet()) {
                    if (!account.dirty.contains(entry.getKey())) {
                        account.balances.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        } catch (SQLException exception) {
            this.logger.log(Level.WARNING, "Could not refresh " + uuid, exception);
        }
    }

    /** Перечитать всех игроков в памяти (после вайпа, восстановления или обрыва связи). */
    public void reloadAll() {
        for (UUID uuid : new ArrayList<>(this.accounts.keySet())) {
            this.refresh(uuid);
        }
    }

    private EconomyResult changeExternal(UUID uuid, Currency currency, String group, BigDecimal amount, TxType type, String actor,
                                         UUID other, String reason, Mode mode) {
        ExternalBackend backend = this.external;
        BigDecimal before = currency.scale(backend.balance(uuid));
        BigDecimal delta = switch (mode) {
            case ADD -> amount;
            case SUBTRACT -> amount.negate();
            case SET -> amount.subtract(before);
        };
        BigDecimal after = before.add(delta);
        EconomyResult.Status problem = this.check(currency, before, after, mode);
        if (problem != null) {
            return EconomyResult.fail(problem, amount, before);
        }
        boolean ok = delta.signum() == 0 || (delta.signum() > 0 ? backend.deposit(uuid, delta) : backend.withdraw(uuid, delta.negate()));
        if (!ok) {
            return EconomyResult.fail(EconomyResult.Status.FAILED, backend.pluginName());
        }
        after = currency.scale(backend.balance(uuid));
        this.record(uuid, currency, group, type, mode == Mode.SET ? after : amount, after, actor, other, reason);
        this.events.changed(uuid, currency, group, type, before, after, actor, reason);
        return EconomyResult.ok(amount, after);
    }

    private EconomyResult.Status check(Currency currency, BigDecimal before, BigDecimal after, Mode mode) {
        if (after.compareTo(currency.minBalance()) < 0 && after.compareTo(before) < 0) {
            return mode == Mode.SET ? EconomyResult.Status.INVALID_AMOUNT : EconomyResult.Status.NOT_ENOUGH;
        }
        if (currency.maxBalance() != null && after.compareTo(currency.maxBalance()) > 0 && after.compareTo(before) > 0) {
            return EconomyResult.Status.LIMIT_REACHED;
        }
        return null;
    }

    /**
     * Перевод между игроками. Налог снимается с отправителя сверх суммы и уходит из экономики.
     * Transfer between players. The tax is taken from the sender on top of the amount and leaves the economy.
     */
    public EconomyResult transfer(UUID from, UUID to, Currency currency, String fromWorldGroup, String toWorldGroup, BigDecimal rawAmount,
                                  BigDecimal rawTax, String reason) {
        if (from.equals(to)) {
            return EconomyResult.fail(EconomyResult.Status.SAME_ACCOUNT, "same");
        }
        BigDecimal amount = currency.scale(rawAmount);
        BigDecimal tax = rawTax == null ? BigDecimal.ZERO : currency.scale(rawTax);
        if (amount.signum() <= 0) {
            return EconomyResult.fail(EconomyResult.Status.INVALID_AMOUNT, amount, BigDecimal.ZERO);
        }
        if (this.isExternal(currency)) {
            EconomyResult taken = this.withdraw(from, currency, fromWorldGroup, amount.add(tax), TxType.PAY_OUT, from.toString(), to, reason);
            if (!taken.success()) {
                return taken;
            }
            EconomyResult given = this.deposit(to, currency, toWorldGroup, amount, TxType.PAY_IN, from.toString(), from, reason);
            if (!given.success()) {
                this.deposit(from, currency, fromWorldGroup, amount.add(tax), TxType.DEPOSIT, "refund", to, "refund: " + reason);
                return given;
            }
            return EconomyResult.ok(amount, taken.balance());
        }
        String fromGroup = currency.storageGroup(fromWorldGroup);
        String toGroup = currency.storageGroup(toWorldGroup);
        if (!this.events.allow(from, currency, fromGroup, TxType.PAY_OUT, amount.add(tax), from.toString(), reason)
                || !this.events.allow(to, currency, toGroup, TxType.PAY_IN, amount, from.toString(), reason)) {
            return EconomyResult.fail(EconomyResult.Status.CANCELLED, amount, BigDecimal.ZERO);
        }
        if (this.network != null) {
            return this.transferNetwork(from, to, currency, fromGroup, toGroup, amount, tax, reason);
        }
        Account sender = this.account(from);
        Account receiver = this.account(to);
        Account first = from.compareTo(to) < 0 ? sender : receiver;
        Account second = first == sender ? receiver : sender;
        BigDecimal senderBefore;
        BigDecimal senderAfter;
        BigDecimal receiverBefore;
        BigDecimal receiverAfter;
        synchronized (first) {
            synchronized (second) {
                senderBefore = this.current(sender, currency, fromGroup);
                receiverBefore = this.current(receiver, currency, toGroup);
                senderAfter = senderBefore.subtract(amount).subtract(tax);
                receiverAfter = receiverBefore.add(amount);
                EconomyResult.Status problem = this.check(currency, senderBefore, senderAfter, Mode.SUBTRACT);
                if (problem != null) {
                    return EconomyResult.fail(problem, amount, senderBefore);
                }
                EconomyResult.Status receiverProblem = this.check(currency, receiverBefore, receiverAfter, Mode.ADD);
                if (receiverProblem != null) {
                    return EconomyResult.fail(receiverProblem, amount, senderBefore);
                }
                String fromKey = Account.key(currency.id(), fromGroup);
                String toKey = Account.key(currency.id(), toGroup);
                sender.balances.put(fromKey, senderAfter);
                sender.dirty.add(fromKey);
                receiver.balances.put(toKey, receiverAfter);
                receiver.dirty.add(toKey);
            }
        }
        String actor = from.toString();
        this.record(from, currency, fromGroup, TxType.PAY_OUT, amount, senderAfter.add(tax), actor, to, reason);
        if (tax.signum() > 0) {
            this.record(from, currency, fromGroup, TxType.PAY_TAX, tax, senderAfter, actor, to, reason);
        }
        this.record(to, currency, toGroup, TxType.PAY_IN, amount, receiverAfter, actor, from, reason);
        this.events.changed(from, currency, fromGroup, TxType.PAY_OUT, senderBefore, senderAfter, actor, reason);
        this.events.changed(to, currency, toGroup, TxType.PAY_IN, receiverBefore, receiverAfter, actor, reason);
        return EconomyResult.ok(amount, senderAfter);
    }

    /** Перевод в сети: списание и зачисление атомарными командами; при ошибке зачисления — возврат. */
    private EconomyResult transferNetwork(UUID from, UUID to, Currency currency, String fromGroup, String toGroup, BigDecimal amount,
                                          BigDecimal tax, String reason) {
        Account sender = this.account(from);
        Account receiver = this.account(to);
        String fromKey = Account.key(currency.id(), fromGroup);
        String toKey = Account.key(currency.id(), toGroup);
        BigDecimal total = amount.add(tax);
        BigDecimal senderAfter;
        BigDecimal receiverAfter;
        Account first = from.compareTo(to) < 0 ? sender : receiver;
        Account second = first == sender ? receiver : sender;
        // Блокировки держатся всю операцию, чтобы сообщение с другого сервера не записало в память старое значение.
        // The locks are held for the whole operation so a message from another server cannot write an old value.
        synchronized (first) {
          synchronized (second) {
        boolean debited = false;
        try {
            this.storage.ensureBalance(from, currency.id(), fromGroup, this.startFor(from, currency, fromGroup));
            this.storage.ensureBalance(to, currency.id(), toGroup, this.startFor(to, currency, toGroup));
            if (!this.storage.addBalance(from, currency.id(), fromGroup, total.negate(), currency.minBalance(), currency.maxBalance())) {
                BigDecimal now = orElse(this.storage.readBalance(from, currency.id(), fromGroup), BigDecimal.ZERO);
                sender.balances.put(fromKey, now);
                return EconomyResult.fail(EconomyResult.Status.NOT_ENOUGH, amount, now);
            }
            debited = true;
            if (!this.storage.addBalance(to, currency.id(), toGroup, amount, currency.minBalance(), currency.maxBalance())) {
                this.storage.addBalance(from, currency.id(), fromGroup, total, currency.minBalance(), null);
                debited = false;
                BigDecimal now = orElse(this.storage.readBalance(from, currency.id(), fromGroup), BigDecimal.ZERO);
                return EconomyResult.fail(EconomyResult.Status.LIMIT_REACHED, amount, now);
            }
            senderAfter = orElse(this.storage.readBalance(from, currency.id(), fromGroup), BigDecimal.ZERO);
            receiverAfter = orElse(this.storage.readBalance(to, currency.id(), toGroup), BigDecimal.ZERO);
        } catch (SQLException exception) {
            this.logger.log(Level.SEVERE, "Network transfer failed " + from + " -> " + to, exception);
            if (debited) {
                try {
                    this.storage.addBalance(from, currency.id(), fromGroup, total, currency.minBalance(), null);
                } catch (SQLException refund) {
                    this.logger.log(Level.SEVERE, "REFUND FAILED: " + from + " lost " + total + " " + currency.id(), refund);
                }
            }
            return EconomyResult.fail(EconomyResult.Status.FAILED, String.valueOf(exception.getMessage()));
        }
        sender.balances.put(fromKey, senderAfter);
        sender.dirty.remove(fromKey);
        receiver.balances.put(toKey, receiverAfter);
        receiver.dirty.remove(toKey);
          }
        }
        BigDecimal senderBefore = senderAfter.add(total);
        BigDecimal receiverBefore = receiverAfter.subtract(amount);
        this.announce(from, fromKey, senderAfter);
        this.announce(to, toKey, receiverAfter);
        String actor = from.toString();
        this.record(from, currency, fromGroup, TxType.PAY_OUT, amount, senderAfter.add(tax), actor, to, reason);
        if (tax.signum() > 0) {
            this.record(from, currency, fromGroup, TxType.PAY_TAX, tax, senderAfter, actor, to, reason);
        }
        this.record(to, currency, toGroup, TxType.PAY_IN, amount, receiverAfter, actor, from, reason);
        this.events.changed(from, currency, fromGroup, TxType.PAY_OUT, senderBefore, senderAfter, actor, reason);
        this.events.changed(to, currency, toGroup, TxType.PAY_IN, receiverBefore, receiverAfter, actor, reason);
        return EconomyResult.ok(amount, senderAfter);
    }

    private void record(UUID uuid, Currency currency, String group, TxType type, BigDecimal amount, BigDecimal balance, String actor,
                        UUID other, String reason) {
        if (this.logTransactions) {
            this.pendingTransactions.add(new Rows.Transaction(System.currentTimeMillis(), uuid, currency.id(), group, type.name(),
                    amount, balance, actor, other, reason));
        }
    }

    /** Записать операцию без изменения баланса (например, импорт). / Log an operation without changing the balance. */
    public void log(UUID uuid, Currency currency, String group, TxType type, BigDecimal amount, BigDecimal balance, String actor, String reason) {
        this.record(uuid, currency, group, type, amount, balance, actor, null, reason);
    }

    // ------------------------------------------------------------------ wipe

    /**
     * Вайп: всем, у кого есть баланс валюты в группе, поставить сумму. Возвращает число игроков.
     * Wipe: set the amount for everyone who has a balance of the currency in the group. Returns the number of players.
     */
    public int resetGroup(Currency currency, String storageGroup, BigDecimal rawAmount, String actor) throws SQLException {
        BigDecimal amount = currency.scale(rawAmount);
        this.flush();
        List<UUID> holders = this.storage.holders(currency.id(), storageGroup);
        this.storage.setAll(currency.id(), storageGroup, amount);
        String key = Account.key(currency.id(), storageGroup);
        java.util.Set<UUID> counted = new java.util.HashSet<>(holders);
        for (Account account : this.accounts.values()) {
            synchronized (account) {
                BigDecimal before = account.balances.get(key);
                if (before != null) {
                    account.balances.put(key, amount);
                    account.dirty.add(key);
                    counted.add(account.uuid);
                }
            }
        }
        for (UUID uuid : counted) {
            this.record(uuid, currency, storageGroup, TxType.RESET, amount, amount, actor, null, "reset " + storageGroup);
        }
        this.flush();
        if (this.network != null) {
            this.network.publish("R");
        }
        return counted.size();
    }

    /**
     * Восстановить балансы из резервной копии. Возвращает число записанных строк.
     * Restore balances from a backup. Returns the number of rows written.
     */
    public int restore(List<Rows.Balance> rows, String actor) throws SQLException {
        this.flush();
        this.storage.saveBalances(rows);
        long now = System.currentTimeMillis();
        for (Rows.Balance row : rows) {
            Account account = this.accounts.get(row.uuid());
            if (account != null) {
                synchronized (account) {
                    String key = Account.key(row.currency(), row.group());
                    account.balances.put(key, row.balance());
                    account.dirty.remove(key);
                }
            }
            if (this.logTransactions) {
                this.pendingTransactions.add(new Rows.Transaction(now, row.uuid(), row.currency(), row.group(), TxType.RESTORE.name(),
                        row.balance(), row.balance(), actor, null, "restore"));
            }
        }
        this.flush();
        if (this.network != null) {
            this.network.publish("R");
        }
        return rows.size();
    }

    // ------------------------------------------------------------------ saving

    /** Записать всё изменённое в базу. Безопасно вызывать из любого потока. / Write all changes to the database. */
    public void flush() {
        this.flushLock.lock();
        try {
            List<Rows.Balance> balances = new ArrayList<>();
            List<Rows.Player> players = new ArrayList<>();
            List<Account> touched = new ArrayList<>();
            for (Account account : this.accounts.values()) {
                synchronized (account) {
                    if (!account.dirty.isEmpty()) {
                        for (String key : account.dirty) {
                            BigDecimal value = account.balances.get(key);
                            int split = key.indexOf(':');
                            if (value != null && split > 0) {
                                balances.add(new Rows.Balance(account.uuid, key.substring(0, split), key.substring(split + 1), value));
                            }
                        }
                        account.dirty.clear();
                        touched.add(account);
                    }
                    if (account.playerDirty) {
                        players.add(new Rows.Player(account.uuid, account.name, account.online ? System.currentTimeMillis() : account.lastSeen,
                                account.currentGroup, account.payToggleOff, account.hiddenTop));
                        account.playerDirty = false;
                    }
                }
            }
            try {
                this.storage.savePlayers(players);
                this.storage.saveBalances(balances);
            } catch (SQLException exception) {
                this.logger.log(Level.SEVERE, "Could not save balances, will retry", exception);
                for (Rows.Balance row : balances) {
                    Account account = this.accounts.get(row.uuid());
                    if (account != null) {
                        account.dirty.add(Account.key(row.currency(), row.group()));
                    }
                }
                for (Rows.Player row : players) {
                    Account account = this.accounts.get(row.uuid());
                    if (account != null) {
                        account.playerDirty = true;
                    }
                }
                return;
            }
            List<Rows.Transaction> transactions = new ArrayList<>();
            Rows.Transaction transaction;
            while ((transaction = this.pendingTransactions.poll()) != null) {
                transactions.add(transaction);
            }
            try {
                this.storage.logTransactions(transactions);
            } catch (SQLException exception) {
                this.logger.log(Level.WARNING, "Could not write transaction history", exception);
            }
        } finally {
            this.flushLock.unlock();
        }
    }

    /** Убрать из памяти давно не используемых игроков не в сети. / Drop long-unused offline players from memory. */
    public int evictIdle() {
        long border = System.currentTimeMillis() - this.offlineCacheMillis;
        int removed = 0;
        for (Account account : this.accounts.values()) {
            synchronized (account) {
                if (!account.online && account.dirty.isEmpty() && !account.playerDirty && account.lastAccess < border) {
                    this.accounts.remove(account.uuid, account);
                    removed++;
                }
            }
        }
        return removed;
    }

    public int pendingTransactionCount() {
        return this.pendingTransactions.size();
    }
}

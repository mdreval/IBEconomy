package com.igrobar.ibeconomy.network;

import com.igrobar.ibeconomy.storage.Rows;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.logging.Level;

/**
 * 1.5.2: данные, общие для всех серверов сети (лоты, почта, заявки, контракты…).
 * Один сервер: всё в памяти, после каждого изменения вызывается saver (файл, как раньше).
 * Сеть: правда — в таблице shared, в памяти только копия для показа. Любое изменение читает строку из базы заново и
 * записывает её только если версия не поменялась; удаляет строку ровно один сервер. Поэтому один лот нельзя купить
 * дважды, а две ставки или сдачи в одну и ту же секунду не затирают друг друга.
 *
 * 1.5.2: data shared by all servers of a network (lots, mail, orders, contracts…).
 * One server: everything is in memory and saver (a file, as before) runs after each change.
 * A network: the truth is the shared table, memory is only a copy for showing. Every change re-reads the row and writes it
 * only while its version is unchanged; exactly one server deletes a row. So a lot can't be bought twice, and two bids or
 * hand-ins in the same second don't overwrite each other.
 */
public final class SharedMap<T> {
    /** Изменилась копия в памяти: old/now = null — не было/не стало. / The copy in memory changed: null — absent. */
    public interface Listener<T> {
        void changed(String id, T old, T now, boolean remote);
    }

    private record Entry<T>(long version, T value) {
    }

    private static final int TRIES = 60;
    private final String kind;
    private final Supplier<Link> link;
    private final Function<T, String> write;
    private final BiFunction<String, String, T> read;
    private final Runnable saver;
    private final Map<String, Entry<T>> memory = new ConcurrentHashMap<>();
    private final Object[] locks = new Object[64];
    private volatile Listener<T> listener = (id, old, now, remote) -> {
    };

    /**
     * @param link  сеть; get() = null — один сервер / the network; get() = null — a single server
     * @param write значение → текст строки / a value → row text
     * @param read  id, текст → значение (null — испорчено) / id, text → a value (null — broken)
     * @param saver запись файла, когда сервер один / file saving on a single server
     */
    public SharedMap(String kind, Supplier<Link> link, Function<T, String> write, BiFunction<String, String, T> read, Runnable saver) {
        this.kind = kind;
        this.link = link;
        this.write = write;
        this.read = read;
        this.saver = saver;
        for (int i = 0; i < this.locks.length; i++) {
            this.locks[i] = new Object();
        }
    }

    public String kind() {
        return this.kind;
    }

    public SharedMap<T> listen(Listener<T> listener) {
        this.listener = listener;
        return this;
    }

    public boolean networked() {
        return this.link.get() != null;
    }

    // ------------------------------------------------------------------ the copy in memory (fast, for menus and holograms)

    public T get(String id) {
        Entry<T> entry = this.memory.get(id);
        return entry == null ? null : entry.value();
    }

    public List<T> values() {
        List<T> out = new ArrayList<>(this.memory.size());
        this.memory.values().forEach(entry -> out.add(entry.value()));
        return out;
    }

    public Set<String> ids() {
        return Set.copyOf(this.memory.keySet());
    }

    public int size() {
        return this.memory.size();
    }

    /** Положить в память при загрузке файла. / Put into memory while loading a file. */
    public void fill(String id, T value) {
        this.remember(id, 0, value, false);
    }

    private void remember(String id, long version, T value, boolean remote) {
        Entry<T> old = this.memory.put(id, new Entry<>(version, value));
        this.listener.changed(id, old == null ? null : old.value(), value, remote);
    }

    private void forget(String id, boolean remote) {
        Entry<T> old = this.memory.remove(id);
        if (old != null) {
            this.listener.changed(id, old.value(), null, remote);
        }
    }

    private Object lock(String id) {
        return this.locks[Math.floorMod(id.hashCode(), this.locks.length)];
    }

    // ------------------------------------------------------------------ changes

    private static long firstVersion() {
        // новая строка с тем же id никогда не получит старую версию / a new row with the same id never gets an old version
        return (System.currentTimeMillis() << 16) | ThreadLocalRandom.current().nextInt(1 << 15);
    }

    /** Добавить; false — такой id уже есть или база недоступна. / Add; false — the id exists or the database is unavailable. */
    public boolean add(String id, T value) {
        return this.add(id, value, false);
    }

    /** Добавить то, что нельзя потерять: база недоступна — запишется позже. / Add what must not be lost: saved later if the database is down. */
    public void keep(String id, T value) {
        this.add(id, value, true);
    }

    private boolean add(String id, T value, boolean must) {
        Link net = this.link.get();
        if (net == null) {
            synchronized (this.lock(id)) {
                if (this.memory.containsKey(id)) {
                    return false;
                }
                this.remember(id, 0, value, false);
            }
            this.saver.run();
            return true;
        }
        String text = this.write.apply(value);
        try {
            synchronized (this.lock(id)) {
                long version = firstVersion();
                if (!net.storage().sharedInsert(this.kind, id, version, text)) {
                    return false;
                }
                this.remember(id, version, value, false);
            }
        } catch (SQLException exception) {
            this.failed(net, "add " + id, exception);
            if (must) {
                net.later(this.kind, id, text);
            }
            return false;
        }
        this.tell(net, id);
        return true;
    }

    /**
     * Забрать себе: строка исчезает у всех, и значение получает ровно один сервер. null — уже забрали, условие не подошло
     * или база недоступна. / Take it: the row disappears everywhere and exactly one server gets the value. null — already
     * taken, the condition doesn't hold or the database is unavailable.
     */
    public T take(String id, Predicate<T> condition) {
        Link net = this.link.get();
        if (net == null) {
            T value;
            synchronized (this.lock(id)) {
                value = this.get(id);
                if (value == null || !condition.test(value)) {
                    return null;
                }
                this.forget(id, false);
            }
            this.saver.run();
            return value;
        }
        T taken = null;
        try {
            synchronized (this.lock(id)) {
                for (int i = 0; i < TRIES; i++) {
                    Rows.Shared row = this.fresh(net, id);
                    T value = row == null ? null : this.read.apply(id, row.data());
                    if (value == null || !condition.test(value)) {
                        return null;
                    }
                    if (net.storage().sharedDelete(this.kind, id, row.version())) {
                        this.forget(id, false);
                        taken = value;
                        break;
                    }
                    pause(i);
                }
            }
        } catch (SQLException exception) {
            this.failed(net, "take " + id, exception);
            return null;
        }
        if (taken != null) {
            this.tell(net, id);
        }
        return taken;
    }

    public T take(String id) {
        return this.take(id, value -> true);
    }

    /**
     * Изменить: edit получает самое свежее значение, меняет его и возвращает true (false — ничего не делать, и тогда менять
     * его нельзя). Может вызываться несколько раз, если другой сервер успел раньше. Возвращает новое значение; null — нет
     * такой строки, отказ или база недоступна. / Change: edit gets the freshest value, changes it and returns true (false —
     * do nothing, and then it must not be touched). It may run several times when another server was first. Returns the new
     * value; null — no such row, refused or the database is unavailable.
     */
    public T change(String id, Predicate<T> edit) {
        return this.change(id, null, edit);
    }

    /** То же, но если строки нет — начать с create. / The same, but start from create when there is no row. */
    public T change(String id, Supplier<T> create, Predicate<T> edit) {
        Link net = this.link.get();
        if (net == null) {
            T value;
            synchronized (this.lock(id)) {
                value = this.get(id);
                if (value == null) {
                    value = create == null ? null : create.get();
                }
                if (value == null || !edit.test(value)) {
                    return null;
                }
                this.remember(id, 0, value, false);
            }
            this.saver.run();
            return value;
        }
        T done = null;
        try {
            synchronized (this.lock(id)) {
                for (int i = 0; i < TRIES && done == null; i++) {
                    Rows.Shared row = this.fresh(net, id);
                    T value = row != null ? this.read.apply(id, row.data()) : create == null ? null : create.get();
                    if (value == null || !edit.test(value)) {
                        return null;
                    }
                    long next = row == null ? firstVersion() : row.version() + 1;
                    String text = this.write.apply(value);
                    if (row == null ? net.storage().sharedInsert(this.kind, id, next, text)
                            : net.storage().sharedUpdate(this.kind, id, row.version(), next, text)) {
                        this.remember(id, next, value, false);
                        done = value;
                    } else {
                        pause(i);
                    }
                }
            }
        } catch (SQLException exception) {
            this.failed(net, "change " + id, exception);
            return null;
        }
        if (done != null) {
            this.tell(net, id);
        }
        return done;
    }

    /** Строка из базы; заодно обновляет копию в памяти, если она отстала. / The row from the database; also refreshes a stale copy. */
    private Rows.Shared fresh(Link net, String id) throws SQLException {
        Rows.Shared row = net.storage().sharedGet(this.kind, id);
        Entry<T> known = this.memory.get(id);
        if (row == null) {
            this.forget(id, true);
        } else if (known == null || known.version() != row.version()) {
            T value = this.read.apply(id, row.data());
            if (value != null) {
                this.remember(id, row.version(), value, true);
            }
        }
        return row;
    }

    private static void pause(int attempt) {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(1, 3 + Math.min(20, attempt)));
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        }
    }

    private void tell(Link net, String id) {
        net.publish("S\t" + this.kind + "\t" + id);
    }

    private void failed(Link net, String what, SQLException exception) {
        net.logger().log(Level.SEVERE, "Network data (" + this.kind + "): could not " + what, exception);
    }

    // ------------------------------------------------------------------ keeping the copy fresh

    /** Перечитать одну строку (пришло сообщение). / Re-read one row (a message came). */
    public void refresh(String id) {
        Link net = this.link.get();
        if (net == null) {
            return;
        }
        try {
            synchronized (this.lock(id)) {
                this.fresh(net, id);
            }
        } catch (SQLException exception) {
            net.logger().warning("Network data (" + this.kind + "): " + exception.getMessage());
        }
    }

    /** Загрузить всё (при запуске). / Load everything (on start). */
    public void loadAll() throws SQLException {
        Link net = this.link.get();
        for (Map.Entry<String, Rows.Shared> row : net.storage().sharedAll(this.kind).entrySet()) {
            T value = this.read.apply(row.getKey(), row.getValue().data());
            if (value == null) {
                net.logger().warning("Network data (" + this.kind + "): bad row " + row.getKey());
                continue;
            }
            this.memory.put(row.getKey(), new Entry<>(row.getValue().version(), value));
            this.listener.changed(row.getKey(), null, value, true);
        }
    }

    /** Сверить копию с базой по версиям: чинит всё, что пропустили сообщения. / Compare versions: repairs whatever the messages missed. */
    public void check() throws SQLException {
        Link net = this.link.get();
        if (net == null) {
            return;
        }
        Collection<String> known = new ArrayList<>(this.memory.keySet());
        Map<String, Long> versions = net.storage().sharedVersions(this.kind);
        versions.forEach((id, version) -> {
            Entry<T> entry = this.memory.get(id);
            if (entry == null || entry.version() != version) {
                this.refresh(id);
            }
        });
        for (String id : known) {
            if (!versions.containsKey(id)) {
                this.refresh(id);
            }
        }
    }

    /** Следующий номер, единый для всей сети (для #номера лота). / The next number, one for the whole network (a lot's #number). */
    public static long nextNumber(Link net, String kind) throws SQLException {
        return net.storage().addMeta("shared.next." + kind, java.math.BigDecimal.ONE).longValue();
    }
}

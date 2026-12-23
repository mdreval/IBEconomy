package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.network.SharedMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.DoubleUnaryOperator;

/**
 * 1.5.2: сколько всего продано и куплено (для плавающих цен) — одно число на всю сеть. Продажи копятся две секунды и
 * прибавляются к общему, поэтому сервера не затирают друг друга и не пишут в базу на каждый клик.
 * 1.5.2: how much was sold and bought (for floating prices) — one number for the whole network. Sales gather for two seconds
 * and are added to the shared number, so servers neither overwrite each other nor write to the database on every click.
 */
final class NetVolume {
    private static final String ROW = "all";
    private final IBEconomy plugin;
    private final SharedMap<Map<String, Double>> shared;
    private final Map<String, Double> pending = new ConcurrentHashMap<>();
    private final AtomicBoolean planned = new AtomicBoolean();

    NetVolume(IBEconomy plugin, SharedMap<Map<String, Double>> shared) {
        this.plugin = plugin;
        this.shared = shared;
    }

    static String write(Map<String, Double> values) {
        StringBuilder out = new StringBuilder();
        values.forEach((key, value) -> out.append(key).append('=').append(String.format(Locale.ROOT, "%.3f", value)).append('\n'));
        return out.toString();
    }

    static Map<String, Double> read(String id, String text) {
        Map<String, Double> out = new HashMap<>();
        for (String line : text.split("\n")) {
            int eq = line.lastIndexOf('=');
            if (eq > 0) {
                try {
                    out.put(line.substring(0, eq), Double.parseDouble(line.substring(eq + 1)));
                } catch (NumberFormatException ignored) {
                    // испорченная строка / a broken line
                }
            }
        }
        return out;
    }

    SharedMap<Map<String, Double>> shared() {
        return this.shared;
    }

    double get(String key) {
        Map<String, Double> all = this.shared.get(ROW);
        return (all == null ? 0 : all.getOrDefault(key, 0.0)) + this.pending.getOrDefault(key, 0.0);
    }

    void add(String key, double amount) {
        this.pending.merge(key, amount, Double::sum);
        if (this.planned.compareAndSet(false, true)) {
            this.plugin.tasks().globalLater(() -> this.plugin.tasks().async(this::flush), 40L);
        }
    }

    synchronized void flush() {
        this.planned.set(false);
        Map<String, Double> part = new HashMap<>(this.pending);
        if (part.isEmpty()) {
            return;
        }
        if (this.shared.change(ROW, HashMap::new, all -> {
            part.forEach((key, value) -> all.merge(key, value, Double::sum));
            return true;
        }) != null) {
            part.forEach((key, value) -> this.pending.compute(key, (k, now) -> now == null || Math.abs(now - value) < 1e-9 ? null : now - value));
        }
    }

    /** Возврат цен со временем: делает один сервер. Почти нулевые исчезают. / Prices recover over time: one server does it. */
    void decay(DoubleUnaryOperator step, double nothing) {
        this.flush();
        Map<String, Double> now = this.shared.get(ROW);
        if (now == null || now.isEmpty()) {
            return;
        }
        this.shared.change(ROW, all -> {
            all.replaceAll((key, value) -> step.applyAsDouble(value));
            all.values().removeIf(value -> Math.abs(value) < nothing);
            return true;
        });
    }
}

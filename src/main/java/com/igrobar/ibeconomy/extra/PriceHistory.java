package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.0: история цен аукциона — за сколько предметы продавались на самом деле. По дням, отдельно по картам и валютам.
 * Считаются только обычные предметы (без названия, чар и износа): у них цена за штуку сравнима.
 * 1.5.0: auction price history — what items really sold for. By day, per map and currency.
 * Only plain items count (no name, enchantments or wear): their price per item is comparable.
 */
final class PriceHistory {
    /** День: штук, сумма, мин., макс. цена за штуку. / A day: items, sum, lowest and highest price per item. */
    static final class Day {
        long count;
        BigDecimal sum = BigDecimal.ZERO;
        BigDecimal min;
        BigDecimal max;
    }

    /** Итог за период. / Totals for a period. */
    record Summary(long count, BigDecimal average, BigDecimal min, BigDecimal max) {
    }

    private final IBEconomy plugin;
    private final Auction auction;
    /** "карта|валюта|МАТЕРИАЛ" → день → данные. / "map|currency|MATERIAL" → day → data. */
    private final Map<String, TreeMap<LocalDate, Day>> data = new ConcurrentHashMap<>();
    private boolean loaded;

    PriceHistory(IBEconomy plugin, Auction auction) {
        this.plugin = plugin;
        this.auction = auction;
    }

    boolean enabled() {
        return this.auction.config.getBoolean("price-history.enabled", true);
    }

    private int days() {
        return Math.max(1, this.auction.config.getInt("price-history.days", 30));
    }

    private File file() {
        return this.plugin.file("auction-prices.yml");
    }

    synchronized void load() {
        if (this.loaded) {
            return;
        }
        this.loaded = true;
        if (this.auction.network() != null) {
            this.net = this.auction.<TreeMap<LocalDate, Day>>shared("price", PriceHistory::write, (id, text) -> read(text), () -> {
            }).listen((id, old, now, remote) -> {
                if (now == null) {
                    this.data.remove(id);
                } else {
                    this.data.put(id, now);
                }
            });
            this.auction.joinNetwork(this.file(), () -> {
                Map<String, TreeMap<LocalDate, Day>> shared = new java.util.HashMap<>(this.data);
                this.data.clear();
                this.readFile(this.auction.moved);
                Map<String, TreeMap<LocalDate, Day>> own = new java.util.HashMap<>(this.data);
                this.data.clear();
                this.data.putAll(shared);
                own.forEach(this.net::add);
            }, this.net);
            return;
        }
        if (this.file().isFile()) {
            this.readFile(this.file());
        }
    }

    /** 1.5.2: в сети история цен общая: строка на предмет карты. / In a network the history is shared: a row per item of a map. */
    private com.igrobar.ibeconomy.network.SharedMap<TreeMap<LocalDate, Day>> net;

    static String write(TreeMap<LocalDate, Day> days) {
        StringBuilder out = new StringBuilder();
        days.forEach((day, d) -> out.append(day).append('|').append(d.count).append('|').append(d.sum.toPlainString()).append('|')
                .append(d.min.toPlainString()).append('|').append(d.max.toPlainString()).append('\n'));
        return out.toString();
    }

    static TreeMap<LocalDate, Day> read(String text) {
        TreeMap<LocalDate, Day> out = new TreeMap<>();
        for (String line : text.split("\n")) {
            String[] p = line.split("\\|");
            if (p.length == 5) {
                Day day = new Day();
                day.count = Long.parseLong(p[1]);
                day.sum = new BigDecimal(p[2]);
                day.min = new BigDecimal(p[3]);
                day.max = new BigDecimal(p[4]);
                out.put(LocalDate.parse(p[0]), day);
            }
        }
        return out;
    }

    private void readFile(File file) {
        for (String line : YamlConfiguration.loadConfiguration(file).getStringList("sales")) {
            // карта|валюта|МАТЕРИАЛ|день|штук|сумма|мин|макс
            String[] p = line.split("\\|");
            try {
                Day day = new Day();
                day.count = Long.parseLong(p[4]);
                day.sum = new BigDecimal(p[5]);
                day.min = new BigDecimal(p[6]);
                day.max = new BigDecimal(p[7]);
                this.data.computeIfAbsent(p[0] + "|" + p[1] + "|" + p[2], k -> new TreeMap<>()).put(LocalDate.parse(p[3]), day);
            } catch (RuntimeException ignored) {
                // испорченная строка / a broken line
            }
        }
    }

    private void save() {
        List<String> lines = new ArrayList<>();
        LocalDate border = LocalDate.now().minusDays(this.days());
        for (Map.Entry<String, TreeMap<LocalDate, Day>> entry : this.data.entrySet()) {
            entry.getValue().headMap(border).clear();
            for (Map.Entry<LocalDate, Day> day : entry.getValue().entrySet()) {
                Day d = day.getValue();
                lines.add(entry.getKey() + "|" + day.getKey() + "|" + d.count + "|" + d.sum.toPlainString() + "|" + d.min.toPlainString() + "|" + d.max.toPlainString());
            }
        }
        this.data.values().removeIf(Map::isEmpty);
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("sales", lines);
        DataFile.save(this.plugin, this.file(), yaml.saveToString());
    }

    private static String key(String group, String currency, Material material) {
        return group.toLowerCase(Locale.ROOT) + "|" + currency.toLowerCase(Locale.ROOT) + "|" + material.name();
    }

    private static void count(TreeMap<LocalDate, Day> days, int amount, BigDecimal total, BigDecimal each) {
        Day day = days.computeIfAbsent(LocalDate.now(), k -> new Day());
        day.count += amount;
        day.sum = day.sum.add(total);
        day.min = day.min == null ? each : day.min.min(each);
        day.max = day.max == null ? each : day.max.max(each);
    }

    void add(String group, String currency, ItemStack item, BigDecimal total) {
        if (!this.enabled() || item == null || item.hasItemMeta() || item.getAmount() <= 0) {
            return;
        }
        BigDecimal each = total.divide(BigDecimal.valueOf(item.getAmount()), 4, RoundingMode.HALF_UP);
        String key = key(group, currency, item.getType());
        if (this.net != null) {
            LocalDate border = LocalDate.now().minusDays(this.days());
            this.net.change(key, TreeMap::new, days -> {
                days.headMap(border).clear();
                count(days, item.getAmount(), total, each);
                return true;
            });
            return;
        }
        synchronized (this) {
            count(this.data.computeIfAbsent(key, k -> new TreeMap<>()), item.getAmount(), total, each);
            this.save();
        }
    }

    /** Итог за последние дни; null — продаж не было. / Totals for the last days; null — no sales. */
    synchronized Summary summary(String group, String currency, Material material, int days) {
        TreeMap<LocalDate, Day> map = this.data.get(key(group, currency, material));
        if (map == null) {
            return null;
        }
        long count = 0;
        BigDecimal sum = BigDecimal.ZERO;
        BigDecimal min = null;
        BigDecimal max = null;
        for (Day day : map.tailMap(LocalDate.now().minusDays(days - 1L)).values()) {
            count += day.count;
            sum = sum.add(day.sum);
            min = min == null ? day.min : min.min(day.min);
            max = max == null ? day.max : max.max(day.max);
        }
        return count == 0 ? null : new Summary(count, sum.divide(BigDecimal.valueOf(count), 4, RoundingMode.HALF_UP), min, max);
    }

    /** Мини-график средних цен по дням: ▁▃▅█. / A tiny chart of daily averages. */
    synchronized String chart(String group, String currency, Material material, int days) {
        TreeMap<LocalDate, Day> map = this.data.get(key(group, currency, material));
        List<BigDecimal> values = new ArrayList<>();
        for (int i = days - 1; i >= 0; i--) {
            Day day = map == null ? null : map.get(LocalDate.now().minusDays(i));
            values.add(day == null ? null : day.sum.divide(BigDecimal.valueOf(day.count), 4, RoundingMode.HALF_UP));
        }
        return bars(values);
    }

    static String bars(List<BigDecimal> values) {
        BigDecimal min = values.stream().filter(java.util.Objects::nonNull).min(Comparator.naturalOrder()).orElse(BigDecimal.ZERO);
        BigDecimal max = values.stream().filter(java.util.Objects::nonNull).max(Comparator.naturalOrder()).orElse(BigDecimal.ZERO);
        double span = max.subtract(min).doubleValue();
        StringBuilder out = new StringBuilder();
        for (BigDecimal value : values) {
            if (value == null) {
                out.append("&8·");
            } else {
                int level = span <= 0 ? 3 : (int) Math.round(value.subtract(min).doubleValue() / span * 7);
                out.append("&a").append("▁▂▃▄▅▆▇█".charAt(Math.max(0, Math.min(7, level))));
            }
        }
        return out.toString();
    }

    /** Строка в описании лота: средняя цена за штуку. / A lot lore line: the average price per item. */
    String lotLine(Player viewer, String group, Currency currency, ItemStack item) {
        if (!this.enabled() || item == null || item.hasItemMeta()) {
            return null;
        }
        Summary summary = this.summary(group, currency.id(), item.getType(), this.days());
        return summary == null ? null : this.plugin.lang().get(viewer, "ah-lore-average", "%price%", currency.format(summary.average()),
                "%count%", String.valueOf(summary.count()));
    }

    List<String> lore(CommandSender viewer, String group, Currency currency, Material material) {
        List<String> lore = new ArrayList<>();
        for (int days : new int[] {1, 7, this.days()}) {
            Summary s = this.summary(group, currency.id(), material, days);
            lore.add(s == null ? this.plugin.lang().get(viewer, "ah-hist-none", "%days%", String.valueOf(days))
                    : this.plugin.lang().get(viewer, "ah-hist-line", "%days%", String.valueOf(days), "%price%", currency.format(s.average()),
                            "%min%", currency.format(s.min()), "%max%", currency.format(s.max()), "%count%", String.valueOf(s.count())));
        }
        lore.add(Text.color(this.chart(group, currency.id(), material, 14)));
        return lore;
    }

    /** Меню: самые продаваемые предметы карты. / A menu: the map's best-selling items. */
    void open(Player player, String group, String search, int page) {
        record Row(Material material, Currency currency, long count) {
        }
        List<Row> rows = new ArrayList<>();
        for (String key : this.data.keySet()) {
            String[] p = key.split("\\|");
            Material material = p.length < 3 ? null : Material.matchMaterial(p[2]);
            Currency currency = p.length < 3 ? null : this.plugin.service().currencyManager().get(p[1]);
            if (material == null || currency == null || !p[0].equalsIgnoreCase(group)
                    || !search.isEmpty() && !material.name().toLowerCase(Locale.ROOT).replace('_', ' ').contains(search.replace('_', ' '))) {
                continue;
            }
            Summary s = this.summary(group, currency.id(), material, this.days());
            if (s != null) {
                rows.add(new Row(material, currency, s.count()));
            }
        }
        rows.sort(Comparator.comparingLong(Row::count).reversed());
        int pages = Math.max(1, (rows.size() + Auction.INNER.length - 1) / Auction.INNER.length);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.plugin.lang().get(player, "ah-hist-title", "%map%", this.plugin.groupDisplayName(group, player)));
        this.auction.frame(menu, Material.CYAN_STAINED_GLASS_PANE);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < rows.size(); i++) {
            Row row = rows.get(at * Auction.INNER.length + i);
            menu.set(Auction.INNER[i], Menu.item(row.material(), Text.color("&e") + Auction.itemName(new ItemStack(row.material())),
                    this.lore(player, group, row.currency(), row.material())), null);
        }
        if (rows.isEmpty()) {
            menu.set(22, Menu.item(Material.PAPER, this.plugin.lang().get(player, "ah-hist-empty"), List.of()), null);
        }
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.open(player, group, search, next));
        menu.set(4, Menu.item(Material.SPYGLASS, this.plugin.lang().get(player, "ah-search"), List.of()), click -> {
            click.player().closeInventory();
            this.plugin.extras().chatInput().ask(click.player(), "ah-search-ask", text -> this.open(player, group, text.toLowerCase(Locale.ROOT), 0));
        });
        menu.set(8, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-back"), List.of()), click -> this.auction.browse(click.player()));
        menu.open(player);
    }
}

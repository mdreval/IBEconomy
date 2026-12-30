package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.0: биржа. Сервер покупает и продаёт обычные предметы, а цена живёт: покупают — растёт, продают — падает,
 * со временем возвращается к базовой. Купить и сразу продать обратно всегда невыгодно (разница цен — spread).
 * Товары — в файле exchange-market.yml.
 * 1.5.0: the market. The server buys and sells plain items and the price lives: buying raises it, selling lowers it, over
 * time it returns to the base. Buying and selling right back always loses (the spread). Goods are in exchange-market.yml.
 */
public final class Market extends Feature {
    /** Товар. / A good. */
    record Good(Material material, BigDecimal base, double min, double max, double step) {
    }

    /** Состояние цены: чистый спрос и цены по часам. / Price state: net demand and hourly prices. */
    static final class State {
        double demand;
        final Deque<BigDecimal> hours = new ArrayDeque<>();
    }

    private static final int HOURS = 48;
    private final Map<Material, Good> goods = new LinkedHashMap<>();
    private final MapView views = new MapView(this.plugin, this::mapAllowed);
    private final Map<String, State> states = new ConcurrentHashMap<>();
    private final Map<UUID, Object[]> sold = new ConcurrentHashMap<>();
    private long hour;
    private boolean loaded;
    private int minutes;

    public Market(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.sold.remove(uuid);
    }

    @Override
    protected String path() {
        return "market";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    File goodsFile() {
        return this.plugin.file("exchange-market.yml");
    }

    @Override
    protected void reloaded() {
        if (!this.goodsFile().isFile() && this.plugin.getResource("exchange-market.yml") != null) {
            this.plugin.saveFile("exchange-market.yml");
        }
        Map<Material, Good> read = new LinkedHashMap<>();
        ConfigurationSection list = YamlConfiguration.loadConfiguration(this.goodsFile()).getConfigurationSection("goods");
        if (list != null) {
            for (String key : list.getKeys(false)) {
                Material material = Material.matchMaterial(key);
                if (material == null || !material.isItem() || material.isAir()) {
                    this.plugin.getLogger().warning("exchange-market.yml: unknown item " + key);
                    continue;
                }
                ConfigurationSection s = list.getConfigurationSection(key);
                String price = s == null ? list.getString(key, "auto") : s.getString("price", "auto");
                // auto — база считается от цены /sell / auto — the base comes from the /sell price
                BigDecimal base = price == null || price.equalsIgnoreCase("auto") ? null : Money.parse(price);
                read.put(material, new Good(material, base, this.value(s, "min-percent", 80) / 100, this.value(s, "max-percent", 120) / 100,
                        Math.max(1, this.value(s, "step", 256))));
            }
        }
        synchronized (this) {
            this.goods.clear();
            this.goods.putAll(read);
        }
        if (!this.loaded) {
            this.loaded = true;
            this.loadState();
        }
    }

    private double value(ConfigurationSection section, String key, double fallback) {
        return section != null && section.contains(key) ? section.getDouble(key) : this.config.getDouble(key, fallback);
    }

    private File stateFile() {
        return this.plugin.file("market-data.yml");
    }

    // 1.5.2: в сети спрос и история цен — в общей базе, по строке на карту / in a network demand and price history are shared, a row per map
    private com.igrobar.ibeconomy.network.SharedMap<Map<String, Double>> netDemand;
    private com.igrobar.ibeconomy.network.SharedMap<Map<String, String>> netHours;

    private static String join(Deque<BigDecimal> hours) {
        return String.join(",", hours.stream().map(BigDecimal::toPlainString).toList());
    }

    private void loadNetwork() {
        this.netDemand = this.<Map<String, Double>>shared("market", NetVolume::write, NetVolume::read, () -> {
        }).listen((map, old, now, remote) -> {
            if (now != null) {
                synchronized (this) {
                    now.forEach((material, demand) -> this.states.computeIfAbsent(map + "|" + material, key -> new State()).demand = demand);
                }
            }
        });
        this.netHours = this.<Map<String, String>>shared("market-hours", values -> {
            StringBuilder out = new StringBuilder();
            values.forEach((key, value) -> out.append(key).append('=').append(value).append('\n'));
            return out.toString();
        }, (id, text) -> {
            Map<String, String> out = new java.util.TreeMap<>();
            for (String line : text.split("\n")) {
                int eq = line.indexOf('=');
                if (eq > 0) {
                    out.put(line.substring(0, eq), line.substring(eq + 1));
                }
            }
            return out;
        }, () -> {
        }).listen((map, old, now, remote) -> {
            if (now != null && remote) {
                synchronized (this) {
                    now.forEach((material, prices) -> {
                        if (!material.startsWith("#")) {
                            State state = this.states.computeIfAbsent(map + "|" + material, key -> new State());
                            state.hours.clear();
                            for (String price : prices.split(",")) {
                                if (!price.isBlank()) {
                                    state.hours.addLast(new BigDecimal(price));
                                }
                            }
                        }
                    });
                }
            }
        });
        this.joinNetwork(this.stateFile(), () -> {
            this.readFile(this.moved);
            Map<String, Map<String, Double>> demand = new java.util.HashMap<>();
            Map<String, Map<String, String>> hours = new java.util.HashMap<>();
            this.states.forEach((key, state) -> {
                String map = key.substring(0, key.indexOf('|'));
                String material = key.substring(key.indexOf('|') + 1);
                demand.computeIfAbsent(map, k -> new java.util.HashMap<>()).put(material, state.demand);
                hours.computeIfAbsent(map, k -> new java.util.TreeMap<>()).put(material, join(state.hours));
            });
            demand.forEach(this.netDemand::add); // уже есть в базе — остаётся общее / already in the database — the shared one stays
            hours.forEach(this.netHours::add);
            for (String map : demand.keySet()) {
                this.netDemand.refresh(map);
            }
        }, this.netDemand, this.netHours);
    }

    /** Сделка: body меняет спрос; в сети — по самым свежим данным и ровно один раз. / A trade: body changes the demand; once and on fresh data. */
    private boolean trade(String group, Material material, java.util.function.BooleanSupplier body) {
        if (this.network() == null || this.netDemand == null) {
            synchronized (this) {
                return body.getAsBoolean();
            }
        }
        State state = this.state(group, material);
        double before = state.demand;
        boolean done = this.netDemand.change(this.mapKey(group), java.util.HashMap::new, all -> {
            synchronized (this) {
                if (!body.getAsBoolean()) {
                    return false;
                }
                all.put(material.name(), state.demand);
                return true;
            }
        }) != null;
        if (!done && state.demand != before) {
            state.demand = before;
        }
        return done;
    }

    private String mapKey(String group) {
        return this.config.getBoolean("per-map", true) ? group.toLowerCase(Locale.ROOT) : "*";
    }

    private void loadState() {
        if (this.network() != null) {
            this.loadNetwork();
            return;
        }
        this.readFile(this.stateFile());
    }

    private void readFile(File file) {
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        this.hour = yaml.getLong("hour", 0);
        for (String line : yaml.getStringList("prices")) {
            // карта|МАТЕРИАЛ=спрос;цена,цена...
            try {
                int eq = line.indexOf('=');
                int semi = line.indexOf(';', eq);
                State state = new State();
                state.demand = Double.parseDouble(line.substring(eq + 1, semi));
                for (String price : line.substring(semi + 1).split(",")) {
                    if (!price.isBlank()) {
                        state.hours.addLast(new BigDecimal(price));
                    }
                }
                this.states.put(line.substring(0, eq), state);
            } catch (RuntimeException ignored) {
                // испорченная строка / a broken line
            }
        }
    }

    private synchronized void saveState() {
        if (this.netDemand != null) {
            return; // в сети всё уже в базе / in a network everything is in the database already
        }
        List<String> lines = new ArrayList<>();
        for (Map.Entry<String, State> entry : this.states.entrySet()) {
            lines.add(entry.getKey() + "=" + String.format(Locale.ROOT, "%.3f", entry.getValue().demand) + ";"
                    + String.join(",", entry.getValue().hours.stream().map(BigDecimal::toPlainString).toList()));
        }
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("hour", this.hour);
        yaml.set("prices", lines);
        DataFile.save(this.plugin, this.stateFile(), yaml.saveToString());
    }

    public void shutdown() {
        if (this.enabled && this.loaded) {
            this.saveState();
        }
    }

    // ------------------------------------------------------------------ prices

    boolean mapAllowed(String group) {
        return this.realMap(group) && !this.onMap(this.list("disabled-maps"), group);
    }

    private State state(String group, Material material) {
        String map = this.mapKey(group);
        return this.states.computeIfAbsent(map + "|" + material.name(), key -> new State());
    }

    /** Базовая цена: своя или цена /sell × sell-price-multiplier. / The base price: own or the /sell price × sell-price-multiplier. */
    BigDecimal base(Good good, String group) {
        if (good.base() != null) {
            return good.base();
        }
        BigDecimal sell = this.plugin.extras().sell().price(good.material(), group);
        return sell == null ? null : sell.multiply(BigDecimal.valueOf(Math.max(0.01, this.config.getDouble("sell-price-multiplier", 1.65))));
    }

    /** Рост цены за один купленный предмет (в логарифме). / Price growth per bought item (log scale). */
    private double growth(Good good) {
        return Math.log(1 + Math.max(0, this.config.getDouble("move-percent", 5)) / 100) / good.step();
    }

    static double factor(double demand, double growth, double min, double max) {
        return Math.max(min, Math.min(max, Math.exp(demand * growth)));
    }

    /** Держать спрос в пределах, где цена ещё меняется. / Keep demand where the price still moves. */
    static double clamp(double demand, double growth, double min, double max) {
        return growth <= 0 ? 0 : Math.max(Math.log(min) / growth, Math.min(Math.log(max) / growth, demand));
    }

    /** Сумма за n штук, начиная со спроса demand (покупка: цена растёт, продажа: падает). / The sum for n items. */
    static double sum(double base, double demand, double growth, double min, double max, int n, boolean buy) {
        double total = 0;
        double at = demand;
        for (int i = 0; i < n; i++) {
            // середина шага: купить и продать обратно даёт ту же сумму / mid-step: buying and selling back gives the same sum
            total += base * factor(at + (buy ? 0.5 : -0.5), growth, min, max);
            at = clamp(at + (buy ? 1 : -1), growth, min, max);
        }
        return total;
    }

    private double spread() {
        return Math.max(0, this.config.getDouble("spread-percent", 6)) / 200.0;
    }

    /** Текущая середина цены; null — не торгуется. / The current mid price; null — not traded. */
    BigDecimal price(Material material, String group) {
        Good good = this.goods.get(material);
        BigDecimal base = good == null ? null : this.base(good, group);
        return base == null ? null : base.multiply(BigDecimal.valueOf(factor(this.state(group, material).demand, this.growth(good), good.min(), good.max())));
    }

    /** Изменение за сутки, %. / Change over a day, %. */
    double change(Material material, String group) {
        BigDecimal now = this.price(material, group);
        List<BigDecimal> hours = this.hours(material, group);
        if (now == null || hours.isEmpty()) {
            return 0;
        }
        BigDecimal old = hours.get(Math.max(0, hours.size() - 24));
        return old.signum() <= 0 ? 0 : now.divide(old, 6, RoundingMode.HALF_UP).doubleValue() * 100 - 100;
    }

    private synchronized List<BigDecimal> hours(Material material, String group) {
        return new ArrayList<>(this.state(group, material).hours);
    }

    /** Цена /sell этого игрока со всеми его бонусами: дешевле биржа не продаёт, иначе печатали бы деньги. */
    private BigDecimal floor(Player player, Material material, String group) {
        BigDecimal sell = this.plugin.extras().sell().price(material, group);
        if (sell == null) {
            return BigDecimal.ZERO;
        }
        double bonus = this.plugin.extras().sell().bonus(player.getUniqueId(), group) * (1 + this.plugin.extras().cases().sellBonus(player) / 100.0);
        return sell.multiply(BigDecimal.valueOf(bonus * 1.05));
    }

    BigDecimal buyCost(Player player, Good good, String group, int n) {
        BigDecimal base = this.base(good, group);
        if (base == null) {
            return null;
        }
        double sum = sum(base.doubleValue(), this.state(group, good.material()).demand, this.growth(good), good.min(), good.max(), n, true) * (1 + this.spread());
        return BigDecimal.valueOf(sum).max(this.floor(player, good.material(), group).multiply(BigDecimal.valueOf(n)))
                .max(this.shopPrice(good.material(), group).multiply(BigDecimal.valueOf(n)));
    }

    /** 1.6.0: цена этой вещи в /shop карты, за штуку; 0 — нет или market.shop-floor: false. / The item's price in the map's /shop, per piece; 0 — none or switched off. */
    private BigDecimal shopPrice(Material material, String group) {
        BigDecimal shop = this.config.getBoolean("shop-floor", true) ? this.plugin.extras().serverShop().offer(material, group, this.currency()) : null;
        return shop == null ? BigDecimal.ZERO : shop;
    }

    /** 1.6.0: больше этого биржа за штуку не заплатит никогда; null — не торгует. / The most the market ever pays per piece; null — not traded. */
    BigDecimal top(Material material, String group, Currency currency) {
        Good good = this.goods.get(material);
        BigDecimal base = good == null || !this.enabled || !this.mapAllowed(group) || !currency.id().equals(this.currency().id()) ? null : this.base(good, group);
        return base == null ? null : base.multiply(BigDecimal.valueOf(good.max() * (1 - this.spread())));
    }

    BigDecimal sellIncome(Good good, String group, int n) {
        BigDecimal base = this.base(good, group);
        return base == null ? null : BigDecimal.valueOf(sum(base.doubleValue(), this.state(group, good.material()).demand, this.growth(good),
                good.min(), good.max(), n, false) * (1 - this.spread()));
    }

    // ------------------------------------------------------------------ trading

    private static int count(Player player, Material material) {
        int total = 0;
        for (ItemStack stack : player.getInventory().getStorageContents()) {
            if (stack != null && stack.getType() == material && !stack.hasItemMeta()) {
                total += stack.getAmount();
            }
        }
        return total;
    }

    private static int room(Player player, Material material) {
        int space = 0;
        for (ItemStack stack : player.getInventory().getStorageContents()) {
            if (stack == null || stack.getType().isAir()) {
                space += material.getMaxStackSize();
            } else if (stack.getType() == material && !stack.hasItemMeta()) {
                space += Math.max(0, material.getMaxStackSize() - stack.getAmount());
            }
        }
        return space;
    }

    private String check(Player player) {
        String group = this.views.of(player);
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return null;
        }
        if (!this.mapAllowed(group)) {
            this.send(player, "feature-not-here");
            return null;
        }
        if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR) {
            this.send(player, "sell-creative");
            return null;
        }
        return this.blocked(player) ? null : group;
    }

    void buy(Player player, Material material, int amount, Runnable after) {
        String group = this.check(player);
        Good good = this.goods.get(material);
        if (group == null || good == null) {
            return;
        }
        // из хаба: деньги карты, вещи — в почту этой карты / from the hub: that map's money, the goods go to that map's mail
        boolean remote = this.views.remote(player);
        if (remote && !this.plugin.extras().auction().enabled()) {
            this.send(player, "feature-not-here"); // без аукциона нет почты / no auction — no mail
            return;
        }
        int n = Math.min(Math.min(amount, Math.max(1, this.config.getInt("max-per-trade", 2304))), remote ? Integer.MAX_VALUE : room(player, material));
        if (n <= 0) {
            this.send(player, "sign-inventory-full");
            return;
        }
        Currency currency = this.currency();
        State state = this.state(group, material);
        BigDecimal[] sum = new BigDecimal[1];
        double[] step = new double[1];
        if (!this.trade(group, material, () -> {
            sum[0] = this.buyCost(player, good, group, n);
            if (sum[0] == null) {
                return false;
            }
            double before = state.demand;
            state.demand = clamp(before + n, this.growth(good), good.min(), good.max());
            step[0] = state.demand - before;
            return true;
        })) {
            this.send(player, "market-off");
            return;
        }
        BigDecimal cost = sum[0].setScale(currency.decimals(), RoundingMode.UP);
        double moved = step[0];
        this.plugin.tasks().async(() -> {
            EconomyResult result = this.accounts().withdraw(player.getUniqueId(), currency, currency.storageGroup(group), cost, TxType.MARKET_BUY, "market", null,
                    "market " + n + "x " + material);
            if (!result.success()) {
                this.trade(group, material, () -> {
                    state.demand -= moved;
                    return true;
                });
                com.igrobar.ibeconomy.command.Messages.result(this.plugin, player, result, currency);
                return;
            }
            ItemStack item = new ItemStack(material);
            for (ItemStack stack : Orders.stacks(item, n)) {
                if (remote) {
                    this.plugin.extras().auction().addMail(player.getUniqueId(), group, Signs.encode(stack), "market", "ah-reason-market");
                } else {
                    this.plugin.extras().auction().giveBack(player, group, stack, "ah-reason-market");
                }
            }
            this.send(player, "market-bought", "%item%", Auction.itemName(item), "%amount%", String.valueOf(n), "%price%", currency.format(cost));
            if (remote) {
                this.send(player, "market-mail", "%map%", this.plugin.groupDisplayName(group, player));
            }
            this.plugin.tasks().playerLater(player, after, 2L);
        });
    }

    void sell(Player player, Material material, int amount, Runnable after) {
        String group = this.check(player);
        Good good = this.goods.get(material);
        if (group == null || good == null) {
            return;
        }
        if (this.views.remote(player)) {
            // вещи одной карты нельзя превращать в деньги другой / items of one map must not become money of another
            this.send(player, "market-sell-there", "%map%", this.plugin.groupDisplayName(group, player));
            return;
        }
        Currency currency = this.currency();
        String storage = currency.storageGroup(group);
        if (this.plugin.noIncome(player, currency, storage)) {
            return;
        }
        int n = Math.min(Math.min(amount, Math.max(1, this.config.getInt("max-per-trade", 2304))), count(player, material));
        if (n <= 0) {
            this.send(player, "order-no-items", "%item%", Auction.itemName(new ItemStack(material)));
            return;
        }
        UUID uuid = player.getUniqueId();
        BigDecimal limit = this.limit(player);
        int wanted = n;
        int[] count = new int[1];
        BigDecimal[] paid = new BigDecimal[1];
        boolean traded = this.trade(group, material, () -> {
            int part = wanted;
            BigDecimal income = this.sellIncome(good, group, part);
            paid[0] = income;
            count[0] = 0;
            if (income == null) {
                return false;
            }
            if (limit.signum() > 0) {
                // дневной лимит жёсткий: продаётся только то, что в него влезает / the daily limit is hard: only what fits is sold
                BigDecimal room = limit.subtract(this.soldToday(uuid));
                while (part > 0 && income.compareTo(room) > 0) {
                    part = income.signum() <= 0 ? 0 : Math.min(part - 1, room.max(BigDecimal.ZERO).multiply(BigDecimal.valueOf(part)).divide(income, 0, RoundingMode.DOWN).intValue());
                    income = part <= 0 ? BigDecimal.ZERO : this.sellIncome(good, group, part);
                }
            }
            count[0] = part;
            paid[0] = income;
            if (part <= 0) {
                return false;
            }
            State state = this.state(group, material);
            state.demand = clamp(state.demand - part, this.growth(good), good.min(), good.max());
            return true;
        });
        if (!traded) {
            if (paid[0] != null && count[0] <= 0) {
                this.send(player, "market-limit", "%limit%", currency.format(limit));
            } else {
                this.send(player, "market-off");
            }
            return;
        }
        n = count[0];
        BigDecimal income = paid[0];
        BigDecimal money = income.setScale(currency.decimals(), RoundingMode.DOWN);
        int left = n;
        ItemStack[] contents = player.getInventory().getStorageContents();
        for (int i = 0; i < contents.length && left > 0; i++) {
            ItemStack stack = contents[i];
            if (stack != null && stack.getType() == material && !stack.hasItemMeta()) {
                int part = Math.min(left, stack.getAmount());
                left -= part;
                if (part >= stack.getAmount()) {
                    contents[i] = null;
                } else {
                    stack.setAmount(stack.getAmount() - part);
                }
            }
        }
        player.getInventory().setStorageContents(contents);
        this.addSold(uuid, money);
        int done = n;
        this.plugin.tasks().async(() -> {
            if (money.signum() > 0) {
                this.accounts().deposit(uuid, currency, storage, money, TxType.MARKET_SELL, "market", null, "market " + done + "x " + material);
            }
            this.send(player, "market-sold", "%item%", Auction.itemName(new ItemStack(material)), "%amount%", String.valueOf(done), "%price%", currency.format(money));
            this.plugin.tasks().playerLater(player, after, 2L);
        });
    }

    private BigDecimal limit(Player player) {
        return BigDecimal.valueOf(Auction.ladderValue(Auction.ladder(this.config.getConfigurationSection("daily-sell-limit")), player::hasPermission, true, 0));
    }

    private BigDecimal soldToday(UUID uuid) {
        Object[] state = this.sold.computeIfAbsent(uuid, key -> {
            String value = this.data(key, "marketsold");
            BigDecimal sum = value != null && value.startsWith(today() + ";") ? Money.parse(value.substring(value.indexOf(';') + 1)) : null;
            return new Object[] {today(), sum == null ? BigDecimal.ZERO : sum};
        });
        if (!today().equals(state[0])) {
            state[0] = today();
            state[1] = BigDecimal.ZERO;
        }
        return (BigDecimal) state[1];
    }

    private void addSold(UUID uuid, BigDecimal money) {
        BigDecimal sum = this.soldToday(uuid).add(money);
        Object[] state = this.sold.get(uuid);
        if (state != null) {
            state[1] = sum;
        }
        String value = today() + ";" + sum.toPlainString();
        this.plugin.tasks().async(() -> this.data(uuid, "marketsold", value));
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().async(() -> {
            this.sold.remove(player.getUniqueId());
            this.soldToday(player.getUniqueId());
        });
    }

    // ------------------------------------------------------------------ time

    @Override
    public void minute() {
        double recover = Math.max(0, Math.min(100, this.config.getDouble("recover-percent-per-hour", 5))) / 100;
        double keep = Math.pow(1 - recover, 1 / 60.0);
        double noise = Math.max(0, this.config.getDouble("noise-percent", 1)) / 100 / Math.sqrt(60);
        long now = System.currentTimeMillis() / 3_600_000L;
        if (this.netDemand != null) {
            if (this.network() != null && this.network().lease("market", 90_000L)) {
                this.networkMinute(now, keep, noise); // цены сети ведёт один сервер / one server runs the network's prices
            }
            return;
        }
        boolean tick = now != this.hour;
        synchronized (this) {
            List<String> maps = this.config.getBoolean("per-map", true) ? this.realMaps() : List.of("*");
            for (String map : maps) {
                if (!map.equals("*") && !this.mapAllowed(map)) {
                    continue;
                }
                for (Good good : this.goods.values()) {
                    State state = this.state(map, good.material());
                    double growth = this.growth(good);
                    double demand = state.demand * keep;
                    if (noise > 0 && growth > 0) {
                        demand += ThreadLocalRandom.current().nextGaussian() * noise / growth;
                    }
                    state.demand = clamp(demand, growth, good.min(), good.max());
                    if (tick) {
                        BigDecimal price = this.price(good.material(), map);
                        if (price != null) {
                            state.hours.addLast(price.setScale(4, RoundingMode.HALF_UP));
                            while (state.hours.size() > HOURS) {
                                state.hours.removeFirst();
                            }
                        }
                    }
                }
            }
            this.hour = now;
        }
        if (tick || ++this.minutes % 5 == 0) {
            this.saveState();
        }
    }

    private void networkMinute(long now, double keep, double noise) {
        List<String> maps = this.config.getBoolean("per-map", true) ? this.realMaps() : List.of("*");
        List<Good> list;
        synchronized (this) {
            list = new ArrayList<>(this.goods.values());
        }
        for (String map : maps) {
            if (!map.equals("*") && !this.mapAllowed(map)) {
                continue;
            }
            String id = this.mapKey(map);
            this.netDemand.change(id, java.util.HashMap::new, all -> {
                for (Good good : list) {
                    double growth = this.growth(good);
                    double demand = all.getOrDefault(good.material().name(), 0.0) * keep;
                    if (noise > 0 && growth > 0) {
                        demand += ThreadLocalRandom.current().nextGaussian() * noise / growth;
                    }
                    all.put(good.material().name(), clamp(demand, growth, good.min(), good.max()));
                }
                return true;
            });
            String hourNow = String.valueOf(now);
            this.netHours.change(id, java.util.TreeMap::new, all -> {
                if (hourNow.equals(all.get("#hour"))) {
                    return false;
                }
                all.put("#hour", hourNow);
                synchronized (this) {
                    for (Good good : list) {
                        BigDecimal price = this.price(good.material(), map);
                        if (price != null) {
                            State state = this.state(map, good.material());
                            state.hours.addLast(price.setScale(4, RoundingMode.HALF_UP));
                            while (state.hours.size() > HOURS) {
                                state.hours.removeFirst();
                            }
                            all.put(good.material().name(), join(state.hours));
                        }
                    }
                }
                return true;
            });
        }
    }

    // ------------------------------------------------------------------ menus

    private String arrow(double change) {
        String text = String.format(Locale.ROOT, "%.1f%%", Math.abs(change));
        return Text.color(change > 0.05 ? "&a▲ " + text : change < -0.05 ? "&c▼ " + text : "&7● 0%");
    }

    /** Биржа карты, даже из хаба (market:anarchy). / A map's market, even from the hub (market:anarchy). */
    void openMap(Player player, String map) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
        } else if (this.views.open(player, map)) {
            this.open(player, 0);
        } else {
            this.views.offer(player, this.openMaps(), this.commandName("market"));
        }
    }

    private List<String> openMaps() {
        return this.realMaps().stream().filter(this::mapAllowed).toList();
    }

    void open(Player player, int page) {
        String group = this.views.of(player);
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        if (!this.mapAllowed(group)) {
            this.views.offer(player, this.openMaps(), this.commandName("market"));
            return;
        }
        Currency currency = this.currency();
        List<Good> list = new ArrayList<>();
        for (Good good : this.goods.values()) {
            if (this.base(good, group) != null) {
                list.add(good);
            }
        }
        int size = Auction.INNER.length;
        int pages = Math.max(1, (list.size() + size - 1) / size);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.plugin.lang().get(player, "market-title", "%map%", this.plugin.groupDisplayName(group, player)));
        this.plugin.extras().auction().frame(menu, Material.BLUE_STAINED_GLASS_PANE);
        for (int i = 0; i < size && at * size + i < list.size(); i++) {
            Good good = list.get(at * size + i);
            List<String> lore = new ArrayList<>(this.lore(player, good, group, currency));
            lore.add("");
            lore.add(this.plugin.lang().get(player, "market-lore-open"));
            menu.set(Auction.INNER[i], Menu.item(good.material(), Text.color("&e") + Auction.itemName(new ItemStack(good.material())), lore),
                    click -> this.good(click.player(), good.material(), at));
        }
        if (list.isEmpty()) {
            menu.set(22, Menu.item(Material.PAPER, this.plugin.lang().get(player, "market-empty"), List.of()), null);
        }
        menu.set(4, Menu.item(Material.KNOWLEDGE_BOOK, this.plugin.lang().get(player, "ah-help-title"),
                List.of(this.plugin.lang().get(player, "market-help").split("\n"))), null);
        if (this.plugin.extras().auction().enabled()) {
            menu.set(0, Menu.item(Material.ANVIL, this.plugin.lang().get(player, "action-auction"), List.of()),
                    click -> this.plugin.extras().auction().openMap(click.player(), group));
        }
        menu.set(8, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.open(player, next));
        menu.open(player);
    }

    private List<String> lore(Player player, Good good, String group, Currency currency) {
        BigDecimal limit = this.limit(player);
        List<String> lore = new ArrayList<>();
        for (String line : this.plugin.lang().get(player, "market-lore", "%buy%", currency.format(this.buyCost(player, good, group, 1)),
                "%sell%", currency.format(this.sellIncome(good, group, 1)), "%change%", this.arrow(this.change(good.material(), group))).split("\n")) {
            lore.add(line);
        }
        BigDecimal shop = this.shopPrice(good.material(), group);
        if (shop.signum() > 0 && this.buyCost(player, good, group, 1).compareTo(shop) <= 0) {
            lore.add(this.plugin.lang().get(player, "market-lore-shop"));
        }
        List<BigDecimal> hours = this.hours(good.material(), group);
        if (hours.size() > 1) {
            lore.add(Text.color(PriceHistory.bars(hours.subList(Math.max(0, hours.size() - 24), hours.size()))));
        }
        if (limit.signum() > 0) {
            lore.add(this.plugin.lang().get(player, "market-lore-limit", "%left%", currency.format(limit.subtract(this.soldToday(player.getUniqueId())).max(BigDecimal.ZERO)),
                    "%limit%", currency.format(limit)));
        }
        return lore;
    }

    /** Окно товара: график за 9 точек и кнопки. / A good's window: a 9-point chart and buttons. */
    private void good(Player player, Material material, int back) {
        String group = this.views.of(player);
        boolean remote = this.views.remote(player);
        String map = this.plugin.groupDisplayName(group, player);
        Good good = this.goods.get(material);
        if (good == null || !this.mapAllowed(group) || this.base(good, group) == null) {
            this.open(player, back);
            return;
        }
        Currency currency = this.currency();
        String name = Auction.itemName(new ItemStack(material));
        Menu menu = new Menu(6, this.plugin.lang().get(player, "market-good-title", "%item%", name));
        List<BigDecimal> hours = this.hours(material, group);
        hours.add(this.price(material, group));
        // график: 9 столбцов, каждый — 2 часа / the chart: 9 columns, 2 hours each
        List<BigDecimal> points = new ArrayList<>();
        for (int i = hours.size() - 1; i >= 0 && points.size() < 9; i -= 2) {
            points.add(hours.get(i));
        }
        Collections.reverse(points);
        double min = points.stream().mapToDouble(BigDecimal::doubleValue).min().orElse(0);
        double max = points.stream().mapToDouble(BigDecimal::doubleValue).max().orElse(0);
        for (int i = 0; i < points.size(); i++) {
            int column = 9 - points.size() + i;
            double value = points.get(i).doubleValue();
            int height = max - min < 1e-9 ? 2 : 1 + (int) Math.round((value - min) / (max - min) * 3);
            boolean up = i == 0 || value >= points.get(i - 1).doubleValue();
            int ago = (points.size() - 1 - i) * 2;
            for (int row = 0; row < height; row++) {
                menu.set((3 - row) * 9 + column, Menu.item(up ? Material.LIME_STAINED_GLASS_PANE : Material.RED_STAINED_GLASS_PANE,
                        this.plugin.lang().get(player, "market-point", "%price%", currency.format(points.get(i)), "%hours%", String.valueOf(ago)), List.of()), null);
            }
        }
        int[] amounts = {1, 16, 64};
        for (int i = 0; i < amounts.length; i++) {
            int n = amounts[i];
            menu.set(36 + i, amount(Menu.item(Material.LIME_DYE, this.plugin.lang().get(player, "market-buy", "%amount%", String.valueOf(n),
                    "%price%", currency.format(this.buyCost(player, good, group, n))), remote ? List.of(this.plugin.lang().get(player, "market-mail", "%map%", map)) : List.of()), n),
                    click -> this.buy(click.player(), material, n, () -> this.refresh(click.player(), menu, material, back)));
            if (remote) {
                continue;
            }
            menu.set(42 + i, amount(Menu.item(Material.RED_DYE, this.plugin.lang().get(player, "market-sell", "%amount%", String.valueOf(n),
                    "%price%", currency.format(this.sellIncome(good, group, n))), List.of()), n),
                    click -> this.sell(click.player(), material, n, () -> this.refresh(click.player(), menu, material, back)));
        }
        menu.set(40, Menu.item(material, Text.color("&e") + name, this.lore(player, good, group, currency)), click -> this.good(click.player(), material, back));
        if (remote) {
            menu.set(43, Menu.item(Material.GRAY_DYE, this.plugin.lang().get(player, "market-sell-there", "%map%", map), List.of()), null);
        }
        int have = count(player, material);
        menu.set(53, remote ? null : Menu.item(Material.HOPPER, this.plugin.lang().get(player, "market-sell-all", "%amount%", String.valueOf(have)), List.of()),
                click -> this.sell(click.player(), material, Integer.MAX_VALUE, () -> this.refresh(click.player(), menu, material, back)));
        menu.set(49, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-back"), List.of()), click -> this.open(click.player(), back));
        menu.open(player);
    }

    private static ItemStack amount(ItemStack item, int n) {
        item.setAmount(Math.min(64, n));
        return item;
    }

    private void refresh(Player player, Menu menu, Material material, int back) {
        if (player.isOnline() && player.getOpenInventory().getTopInventory().getHolder() == menu) {
            this.good(player, material, back);
        }
    }

    // ------------------------------------------------------------------ command and placeholders

    @Override
    public List<BaseCommand> commands() {
        Market market = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("market"), this.commandAliases(List.of()), "ibeconomy.market") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                market.views.clear(player);
                if (args.length == 0) {
                    market.open(player, 0);
                    return;
                }
                if (args.length == 1 && Material.matchMaterial(args[0]) == null && MapPick.resolve(this.plugin, args[0]) != null) {
                    market.openMap(player, args[0]); // /market anarchy — и из хаба / from the hub too
                    return;
                }
                String action = args[0].toLowerCase(Locale.ROOT);
                boolean trade = action.equals("buy") || action.equals("sell");
                Material material = Material.matchMaterial(trade ? args.length > 1 ? args[1] : "" : args[0]);
                if (material == null || !market.goods.containsKey(material)) {
                    this.send(player, "market-usage", "%label%", label);
                    return;
                }
                int n = args.length > 2 ? args[2].equalsIgnoreCase("all") ? Integer.MAX_VALUE : (int) Math.max(1, number(args[2], 1)) : 1;
                Runnable none = () -> {
                };
                if (!trade) {
                    market.good(player, material, 0);
                } else if (action.equals("buy")) {
                    market.buy(player, material, n, none);
                } else {
                    market.sell(player, material, n, none);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> names = new ArrayList<>(market.goods.keySet().stream().map(m -> m.name().toLowerCase(Locale.ROOT)).toList());
                if (args.length == 1) {
                    names.addAll(List.of("buy", "sell"));
                    return names;
                }
                return args.length == 2 ? names : args.length == 3 ? List.of("1", "16", "64", "all") : List.of();
            }
        });
    }

    Map<Material, Good> goods() {
        synchronized (this) {
            return new HashMap<>(this.goods);
        }
    }

    /**
     * Карта, чьи цены показать на голограмме: просили карту с биржей — её, иначе (хаб) первую карту, где биржа открыта; null — нет.
     * The map whose prices a hologram shows: the asked one if it has a market, otherwise (the hub) the first map with one; null — none.
     */
    String showMap(String group) {
        if (!this.enabled) {
            return null;
        }
        return this.mapAllowed(group) ? group : this.realMaps().stream().filter(this::mapAllowed).findFirst().orElse(null);
    }

    /**
     * Строки голограммы: {market:DIAMOND,COAL} — эти товары, {market:5} — пять самых изменившихся за сутки. Товаров, которых на
     * бирже нет, в списке не будет. / Hologram lines: these goods, or the five that changed most over a day; unknown goods are skipped.
     */
    List<String> holoRows(String wanted, String group, java.util.function.Function<Material, String> name) {
        List<Good> list = new ArrayList<>();
        if (wanted.matches("\\d{1,2}")) {
            list.addAll(this.goods.values());
            list.sort(java.util.Comparator.comparingDouble((Good good) -> -Math.abs(this.change(good.material(), group))));
            list = list.subList(0, Math.min(list.size(), Integer.parseInt(wanted)));
        } else {
            for (String part : wanted.split(",")) {
                Material material = Material.matchMaterial(part.trim());
                Good good = material == null ? null : this.goods.get(material);
                if (good != null) {
                    list.add(good);
                }
            }
        }
        List<String> rows = new ArrayList<>();
        for (Good good : list) {
            BigDecimal price = this.price(good.material(), group);
            if (price != null) {
                rows.add("&f" + name.apply(good.material()) + "  &a" + this.currency().format(price.multiply(BigDecimal.valueOf(1 + this.spread())))
                        + " &8/ &6" + this.currency().format(price.multiply(BigDecimal.valueOf(1 - this.spread())))
                        + "  " + this.arrow(this.change(good.material(), group)));
            }
        }
        return rows;
    }

    /** %ibeco_market_&lt;предмет&gt;%, _buy, _sell, _change. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("market_")) {
            return null;
        }
        String rest = params.substring(7);
        String kind = rest.endsWith("_change") ? "_change" : rest.endsWith("_buy") ? "_buy" : rest.endsWith("_sell") ? "_sell" : "";
        Material material = Material.matchMaterial(rest.substring(0, rest.length() - kind.length()));
        Good good = material == null ? null : this.goods.get(material);
        String group = player == null ? this.realMaps().get(0) : this.group(player.getUniqueId());
        if (good != null && !this.mapAllowed(group)) {
            // в хабе — цена первой карты с биржей / in the hub — the price of the first map with a market
            group = this.realMaps().stream().filter(this::mapAllowed).findFirst().orElse(null);
        }
        BigDecimal price = good == null || group == null ? null : this.price(material, group);
        if (price == null) {
            return "";
        }
        if (kind.equals("_change")) {
            return this.arrow(this.change(material, group));
        }
        double side = kind.equals("_buy") ? 1 + this.spread() : kind.equals("_sell") ? 1 - this.spread() : 1;
        return this.currency().format(price.multiply(BigDecimal.valueOf(side)));
    }
}

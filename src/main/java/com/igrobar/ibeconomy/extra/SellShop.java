package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * Продажа предметов серверу: /sell hand|all|&lt;предмет&gt;, /worth. Цены — в prices.yml, на каждой карте свои.
 * Selling items to the server: /sell hand|all|&lt;item&gt;, /worth. Prices live in prices.yml, per map.
 */
public final class SellShop extends Feature {
    private final Map<String, Map<Material, BigDecimal>> prices = new HashMap<>();
    /** Продано за сегодня: uuid → [день, сумма]. / Sold today. */
    private final Map<UUID, Object[]> sold = new ConcurrentHashMap<>();
    /** Плавающие цены: сколько продано (затухает со временем). / Floating prices: how much was sold (decays over time). */
    /** Проданный объём: «карта|МАТЕРИАЛ» (1.4.0: у каждой карты свой). / Sold volume: "map|MATERIAL" (1.4.0: per map). */
    private final Map<String, Double> volume = new ConcurrentHashMap<>();
    private volatile boolean volumeLoaded;
    private volatile boolean volumeChanged;

    public SellShop(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.sold.remove(uuid);
    }

    @Override
    protected String path() {
        return "sell";
    }

    @Override
    protected void reloaded() {
        this.prices.clear();
        // Цены читаются и при выключенной /sell: ими пользуются таблички [SellAll]. / Prices load even with /sell off: [SellAll] signs use them.
        File file = this.plugin.file("prices.yml");
        if (!file.exists() && this.plugin.getResource("prices.yml") != null) {
            this.plugin.saveFile("prices.yml");
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        // 1.4.8: полный список цен на все предметы заменяет старый prices.yml у всех (один раз, по prices-version).
        // Старый файл сохраняется рядом: prices.yml.before-1.4.8.
        // 1.4.8: the full price list for every item replaces the old prices.yml everywhere (once, by prices-version).
        // The old file is kept next to it: prices.yml.before-1.4.8.
        if (yaml.getInt("prices-version", 1) < 2 && this.plugin.getResource("prices.yml") != null) {
            try (java.io.InputStream stream = this.plugin.getResource("prices.yml")) {
                java.nio.file.Files.copy(file.toPath(), this.plugin.file("prices.yml.before-1.4.8").toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                java.nio.file.Files.copy(stream, file.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                yaml = YamlConfiguration.loadConfiguration(file);
                this.plugin.getLogger().info("prices.yml was replaced with the 1.4.8 price list for every vanilla item (the old file: prices.yml.before-1.4.8).");
            } catch (java.io.IOException exception) {
                this.plugin.getLogger().warning("prices.yml: " + exception.getMessage());
            }
        }
        // 1.5.4, один раз: цены на предметы новых версий (1.21.4 – 26.x) дописываются, ваши цены не меняются.
        // 1.5.4, once: prices for items of newer versions (1.21.4 – 26.x) are added, your prices stay.
        if (yaml.getInt("prices-version", 1) == 2 && this.plugin.getResource("prices.yml") != null) {
            yaml = this.newItems(file, yaml);
        }
        this.prices.put("", this.read(yaml.getConfigurationSection("default")));
        ConfigurationSection maps = yaml.getConfigurationSection("maps");
        if (maps != null) {
            for (String map : maps.getKeys(false)) {
                String resolved = this.plugin.groups().resolve(map);
                this.prices.put((resolved == null ? map : resolved).toLowerCase(Locale.ROOT), this.read(maps.getConfigurationSection(map)));
            }
        }
    }

    private YamlConfiguration newItems(File file, YamlConfiguration yaml) {
        java.nio.charset.Charset utf = java.nio.charset.StandardCharsets.UTF_8;
        try (java.io.InputStream in = this.plugin.getResource("prices.yml")) {
            // только список 1.5.4: цену, которую вы убрали сами, назад не возвращаем / the 1.5.4 list only: a price you removed never comes back
            String stock = new String(in.readAllBytes(), utf);
            YamlConfiguration part = new YamlConfiguration();
            part.loadFromString("default:\n" + stock.substring(stock.indexOf("  # 1.5.4:"), stock.indexOf("\nmaps:")));
            ConfigurationSection fresh = part.getConfigurationSection("default");
            ConfigurationSection own = yaml.getConfigurationSection("default");
            String text = java.nio.file.Files.readString(file.toPath(), utf);
            java.util.regex.Matcher top = java.util.regex.Pattern.compile("(?m)^default:[ \\t]*\\r?\\n").matcher(text);
            if (fresh == null || own == null || !top.find()) {
                return yaml;
            }
            StringBuilder add = new StringBuilder("  # 1.5.4: предметы новых версий / items of newer versions\n");
            int count = 0;
            for (String key : fresh.getKeys(false)) {
                if (!own.contains(key)) {
                    add.append("  ").append(key).append(": ").append(fresh.getString(key)).append('\n');
                    count++;
                }
            }
            String updated = count == 0 ? text : text.substring(0, top.end()) + add + text.substring(top.end());
            updated = updated.replaceFirst("(?m)^prices-version:.*$", "prices-version: 3");
            com.igrobar.ibeconomy.config.ConfigUpgrade.write(file.toPath(), updated);
            if (count > 0) {
                this.plugin.getLogger().info("prices.yml: added prices for " + count + " items of newer Minecraft versions (your prices are kept).");
            }
            return YamlConfiguration.loadConfiguration(file);
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning("prices.yml: " + exception.getMessage());
            return yaml;
        }
    }

    private Map<Material, BigDecimal> read(ConfigurationSection section) {
        Map<Material, BigDecimal> result = new HashMap<>();
        if (section == null) {
            return result;
        }
        for (String key : section.getKeys(false)) {
            Material material = Material.matchMaterial(key);
            BigDecimal price = Money.parse(section.getString(key));
            if (material != null && price != null && price.signum() >= 0) {
                result.put(material, price);
            }
        }
        return result;
    }

    /** Цена за 1 штуку на карте (null — не покупается). / Price per item on a map (null — not bought). */
    /** Есть ли хоть одна цена в prices.yml. / Whether prices.yml has any price. */
    boolean hasPrices() {
        for (Map<Material, BigDecimal> map : this.prices.values()) {
            if (!map.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    BigDecimal price(Material material, String group) {
        BigDecimal price = this.rawPrice(material, group);
        // 1.5.0: автобаланс двигает все цены /sell разом / auto-balance moves every /sell price at once
        double factor = price == null ? 1 : this.plugin.extras().autoBalance().factor("sell");
        return factor == 1 ? price : price.multiply(BigDecimal.valueOf(factor));
    }

    /** Цена, записанная в самом разделе (map = null — default); null — нет. / The price written in the section itself. */
    BigDecimal own(Material material, String map) {
        return this.prices.getOrDefault(map == null ? "" : map.toLowerCase(Locale.ROOT), Map.of()).get(material);
    }

    /** Под каким именем карта записана в prices.yml. / The name the map has in prices.yml. */
    public String priceMap(String group) {
        return this.mapKey(group);
    }

    /** Цена для всех карт (для веб-панели). / The price for every map (for the web panel). */
    public BigDecimal shownPrice(Material material) {
        return this.own(material, null);
    }

    String mapKey(String group) {
        ConfigurationSection maps = YamlConfiguration.loadConfiguration(this.plugin.file("prices.yml")).getConfigurationSection("maps");
        if (maps != null) {
            for (String key : maps.getKeys(false)) {
                if (group.equalsIgnoreCase(this.plugin.groups().resolve(key))) {
                    return key;
                }
            }
        }
        return MapPick.shortName(group);
    }

    BigDecimal rawPrice(Material material, String group) {
        Map<Material, BigDecimal> map = this.prices.get(group.toLowerCase(Locale.ROOT));
        if (map != null && map.containsKey(material)) {
            BigDecimal price = map.get(material);
            return price.signum() > 0 ? price : null;
        }
        BigDecimal price = this.prices.getOrDefault("", Map.of()).get(material);
        return price == null || price.signum() <= 0 ? null : price;
    }

    boolean floating() {
        return this.config.getBoolean("floating.enabled", false);
    }

    /**
     * Множитель цены при плавающих ценах: каждые step проданных предметов цена падает на drop-percent, но не ниже min-percent.
     * Price multiplier for floating prices: every step items sold lower the price by drop-percent, never below min-percent.
     */
    /** Ключ объёма: своя цена у каждой карты (floating.per-map), иначе общая. / The volume key: per map or shared. */
    String volumeKey(Material material, String group) {
        return (this.config.getBoolean("floating.per-map", true) && group != null ? group.toLowerCase(Locale.ROOT) : "") + "|" + material.name();
    }

    double multiplier(Material material, double extra) {
        return this.multiplier(material, null, extra);
    }

    double multiplier(Material material, String group, double extra) {
        if (!this.floating()) {
            return 1.0;
        }
        double step = Math.max(1, this.config.getDouble("floating.step", 640));
        double drop = Math.max(0, this.config.getDouble("floating.drop-percent", 5)) / 100.0;
        double min = Math.max(0, Math.min(100, this.config.getDouble("floating.min-percent", 30))) / 100.0;
        double sold = this.volumeOf(this.volumeKey(material, group)) + extra;
        return Math.max(min, 1.0 - sold / step * drop);
    }

    /** Текущая цена с учётом плавающей цены. / Current price including the floating price. */
    BigDecimal current(Material material, String group) {
        BigDecimal base = this.price(material, group);
        return base == null ? null : base.multiply(BigDecimal.valueOf(this.multiplier(material, group, 0)));
    }

    /** 1.5.2: в сети — один объём на все серверы. / In a network — one volume for all servers. */
    private NetVolume net;

    private double volumeOf(String key) {
        return this.net != null ? this.net.get(key) : this.volume.getOrDefault(key, 0.0);
    }

    private void sold(String key, double amount) {
        if (this.net != null) {
            this.net.add(key, amount);
            return;
        }
        this.volume.merge(key, amount, Double::sum);
        this.volumeChanged = true;
    }

    private void loadVolume() {
        if (this.volumeLoaded) {
            return;
        }
        this.volumeLoaded = true;
        if (this.network() != null) {
            this.net = new NetVolume(this.plugin, this.shared("sell", NetVolume::write, NetVolume::read, () -> {
            }));
            this.joinNetwork(null, null, this.net.shared());
            return;
        }
        try {
            String saved = this.storage().getMeta("sell.volume");
            if ("@file".equals(saved)) {
                File file = this.plugin.file("sell-volume.txt");
                saved = file.isFile() ? java.nio.file.Files.readString(file.toPath(), java.nio.charset.StandardCharsets.UTF_8) : null;
            }
            if (saved != null) {
                for (String part : saved.split(";")) {
                    int eq = part.indexOf('=');
                    String key = eq > 0 ? part.substring(0, eq) : "";
                    // старый формат без карты (до 1.4.0) — общий объём / the old format without a map — shared volume
                    String name = key.contains("|") ? key.substring(key.indexOf('|') + 1) : key;
                    Material material = name.isEmpty() ? null : Material.matchMaterial(name);
                    if (material != null) {
                        try {
                            this.volume.merge(key.contains("|") ? key : "|" + material.name(), Double.parseDouble(part.substring(eq + 1)), Double::sum);
                        } catch (NumberFormatException ignored) {
                            // пропустить / skip
                        }
                    }
                }
            }
        } catch (java.sql.SQLException | java.io.IOException exception) {
            this.plugin.getLogger().warning("sell: " + exception.getMessage());
        }
    }

    @Override
    public void minute() {
        if (!this.floating()) {
            return;
        }
        this.loadVolume();
        double recover = Math.max(0, Math.min(100, this.config.getDouble("floating.recover-percent-per-hour", 10))) / 100.0;
        double factor = Math.pow(1.0 - recover, 1.0 / 60.0);
        if (this.net != null) {
            if (recover > 0 && this.network() != null && this.network().lease("sell", 90_000L)) {
                this.net.decay(sold -> sold * factor, 0.5);
            }
            return;
        }
        this.volume.replaceAll((material, sold) -> sold * factor);
        this.volume.values().removeIf(sold -> sold < 0.5);
        if (this.volumeChanged || recover > 0) {
            this.volumeChanged = false;
            StringBuilder value = new StringBuilder();
            for (Map.Entry<String, Double> entry : this.volume.entrySet()) {
                if (value.length() > 0) {
                    value.append(';');
                }
                value.append(entry.getKey()).append('=').append(String.format(Locale.ROOT, "%.1f", entry.getValue()));
            }
            try {
                this.storage().setMeta("sell.volume", value.length() == 0 ? null : value.length() > 250 ? null : value.toString());
                if (value.length() > 250) {
                    this.saveLongVolume(value.toString());
                }
            } catch (java.sql.SQLException exception) {
                this.plugin.getLogger().warning("sell: " + exception.getMessage());
            }
        }
    }

    /** meta хранит до 255 символов — длинный список пишем в файл. / meta keeps up to 255 chars — a long list goes to a file. */
    private void saveLongVolume(String value) {
        try {
            java.nio.file.Files.writeString(this.plugin.file("sell-volume.txt").toPath(), value, java.nio.charset.StandardCharsets.UTF_8);
            this.storage().setMeta("sell.volume", "@file");
        } catch (Exception exception) {
            this.plugin.getLogger().warning("sell: " + exception.getMessage());
        }
    }

    boolean sellable(ItemStack item, String group) {
        if (item == null || item.getType() == Material.AIR || this.price(item.getType(), group) == null) {
            return false;
        }
        ItemMeta meta = item.hasItemMeta() ? item.getItemMeta() : null;
        if (meta == null) {
            return true;
        }
        if (this.plugin.extras().battleItems().special(item)) {
            return false; // талисман не сдать по цене тотема, как бы ни стояло plain-items-only / a talisman can't go for a totem's price, whatever plain-items-only says
        }
        // 1.4.8: ящик с вещами внутри (шалкер и т. п.) не скупается — вещи пропали бы
        // 1.4.8: a box with items inside (a shulker etc.) is not bought — the items would be lost
        if (meta instanceof org.bukkit.inventory.meta.BlockStateMeta state && state.hasBlockState()
                && state.getBlockState() instanceof org.bukkit.block.Container container && !container.getInventory().isEmpty()) {
            return false;
        }
        if (meta instanceof org.bukkit.inventory.meta.BundleMeta bundle && bundle.hasItems()) {
            return false;
        }
        if (this.durability(item) < 1.0 && "none".equalsIgnoreCase(this.config.getString("damaged-items", "scaled"))) {
            return false;
        }
        if (this.config.getBoolean("plain-items-only", true)) {
            return !meta.hasDisplayName() && !meta.hasLore() && !meta.hasEnchants();
        }
        return true;
    }

    /**
     * 1.4.8: доля оставшейся прочности (1.0 — новая или без прочности). / The share of durability left (1.0 — new or none).
     */
    private double durability(ItemStack item) {
        int max = item.getType().getMaxDurability();
        if (max <= 0 || !item.hasItemMeta() || !(item.getItemMeta() instanceof org.bukkit.inventory.meta.Damageable damageable)
                || !damageable.hasDamage()) {
            return 1.0;
        }
        return Math.max(0.0, Math.min(1.0, (max - damageable.getDamage()) / (double) max));
    }

    /** Множитель цены за износ (damaged-items). / The wear price multiplier (damaged-items). */
    private double wear(ItemStack item) {
        return "scaled".equalsIgnoreCase(this.config.getString("damaged-items", "scaled")) ? this.durability(item) : 1.0;
    }

    private BigDecimal soldToday(UUID uuid) {
        Object[] state = this.sold.computeIfAbsent(uuid, key -> {
            String value = this.data(key, "sold");
            if (value == null || !value.startsWith(today() + ";")) {
                return new Object[] {today(), BigDecimal.ZERO};
            }
            BigDecimal sum = Money.parse(value.substring(value.indexOf(';') + 1));
            return new Object[] {today(), sum == null ? BigDecimal.ZERO : sum};
        });
        if (!today().equals(state[0])) {
            state[0] = today();
            state[1] = BigDecimal.ZERO;
        }
        return (BigDecimal) state[1];
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().async(() -> {
            this.sold.remove(player.getUniqueId());
            this.soldToday(player.getUniqueId());
        });
    }

    @Override
    public List<BaseCommand> commands() {
        SellShop shop = this;
        List<BaseCommand> commands = new ArrayList<>();
        commands.add(new BaseCommand(this.plugin, this.commandName("sell"), this.commandAliases(List.of()), "ibeconomy.sell") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                String mode = args.length == 0 ? "hand" : args[0].toLowerCase(Locale.ROOT);
                shop.sell(player, mode, label);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("hand", "all") : List.of();
            }
        });
        String worth = this.config.getString("worth-command", "worth");
        if (worth != null && !worth.isBlank()) {
            commands.add(new BaseCommand(this.plugin, worth.toLowerCase(Locale.ROOT), List.of(), "ibeconomy.worth") {
                @Override
                protected void run(CommandSender sender, String label, String[] args) {
                    Currency currency = shop.currency();
                    String group = sender instanceof Player player ? this.plugin.service().groupOf(player.getUniqueId())
                            : com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP;
                    Material material = args.length > 0 ? Material.matchMaterial(args[0])
                            : sender instanceof Player player ? player.getInventory().getItemInMainHand().getType() : null;
                    if (material == null || material == Material.AIR) {
                        this.send(sender, "sell-unknown-item", "%item%", args.length > 0 ? args[0] : "-");
                        return;
                    }
                    BigDecimal price = shop.price(material, group);
                    if (price == null) {
                        this.send(sender, "sell-not-bought", "%item%", material.name().toLowerCase(Locale.ROOT));
                        return;
                    }
                    double multiplier = shop.multiplier(material, group, 0);
                    price = currency.scale(price.multiply(BigDecimal.valueOf(multiplier)));
                    this.send(sender, "sell-worth", "%item%", material.name().toLowerCase(Locale.ROOT), "%price%", currency.format(price),
                            "%stack%", currency.format(price.multiply(BigDecimal.valueOf(material.getMaxStackSize()))));
                    if (multiplier < 0.999) {
                        this.send(sender, "sell-worth-floating", "%percent%", String.valueOf(Math.round((1 - multiplier) * 100)));
                    }
                }

                @Override
                protected List<String> complete(CommandSender sender, String[] args) {
                    List<String> names = new ArrayList<>();
                    for (Material material : shop.prices.getOrDefault("", Map.of()).keySet()) {
                        names.add(material.name().toLowerCase(Locale.ROOT));
                    }
                    return args.length == 1 ? names : List.of();
                }
            });
        }
        return commands;
    }

    /** Множитель выручки игрока: ивент и бустер. / The player's payout multiplier: event and booster. */
    double bonus(UUID uuid, String group) {
        return this.plugin.extras().events().sellMultiplier(group) * this.plugin.extras().boosters().multiplier(uuid, "sell");
    }

    /** Итог продажи содержимого сундука. / The result of selling a container's contents. */
    record Sale(int count, BigDecimal money, boolean limited) {
    }

    /**
     * 1.5.0: продать содержимое сундука по ценам /sell — не больше room денег (null — без лимита). Вызывать в потоке блока.
     * Предметы забираются сразу, деньги начисляет вызывающий.
     * 1.5.0: sells a container's contents at /sell prices, for at most room money (null — no limit). Call on the block's thread.
     * Items are taken at once, the caller pays the money.
     */
    Sale sellContents(org.bukkit.inventory.Inventory inventory, String group, double multiplier, BigDecimal room) {
        BigDecimal total = BigDecimal.ZERO;
        int count = 0;
        boolean limited = false;
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            if (!this.sellable(item, group)) {
                continue;
            }
            int amount = item.getAmount();
            BigDecimal price = this.price(item.getType(), group).multiply(BigDecimal.valueOf(this.multiplier(item.getType(), group, amount / 2.0)))
                    .multiply(BigDecimal.valueOf(this.wear(item) * multiplier));
            if (price.signum() <= 0) {
                continue;
            }
            if (room != null) {
                int fits = room.subtract(total).max(BigDecimal.ZERO).divide(price, 0, java.math.RoundingMode.DOWN).min(BigDecimal.valueOf(amount)).intValue();
                if (fits < amount) {
                    limited = true;
                    amount = fits;
                }
                if (amount <= 0) {
                    continue;
                }
            }
            total = total.add(price.multiply(BigDecimal.valueOf(amount)));
            count += amount;
            if (this.floating()) {
                this.sold(this.volumeKey(item.getType(), group), amount);
            }
            if (amount >= item.getAmount()) {
                inventory.setItem(slot, null);
            } else {
                item.setAmount(item.getAmount() - amount);
                inventory.setItem(slot, item);
            }
        }
        return new Sale(count, total, limited);
    }

    /** Продажа — в потоке игрока (инвентарь). / Selling runs on the player's thread (inventory). */
    void sell(Player player, String mode, String label) {
        this.sell(player, mode, Integer.MAX_VALUE);
    }

    /** 1.5.4: не больше most предметов; вернёт, сколько продано. / At most most items; returns how many were sold. */
    int sell(Player player, String mode, int most) {
        if (!this.allowed(player)) {
            return 0;
        }
        Currency currency = this.currency();
        PlayerInventory inventory = player.getInventory();
        List<Integer> slots = new ArrayList<>();
        Material only = null;
        if (mode.equals("hand")) {
            slots.add(inventory.getHeldItemSlot());
        } else {
            if (!mode.equals("all")) {
                only = Material.matchMaterial(mode);
                if (only == null) {
                    this.send(player, "sell-unknown-item", "%item%", mode);
                    return 0;
                }
            }
            for (int slot = 0; slot < 36; slot++) {
                slots.add(slot);
            }
        }
        Material material = only;
        Batch batch = this.sell(player, inventory, slots, item -> material == null || item.getType() == material, most);
        if (batch.count() > 0) {
            this.send(player, "sell-done", "%count%", String.valueOf(batch.count()), "%amount%", currency.format(batch.money()));
        }
        return batch.count();
    }

    /**
     * 1.5.4: что купят из этих ячеек: штук, денег (с бонусами), не принимается штук, упёрлись ли в дневной лимит.
     * 1.5.4: what is bought from these slots: items, money (with bonuses), items refused, whether the daily limit was hit.
     */
    record Batch(int count, BigDecimal money, int refused, boolean limited) {
    }

    /** Посчитать, ничего не продавая. / Count without selling. */
    Batch quote(Player player, org.bukkit.inventory.Inventory inventory, List<Integer> slots) {
        return this.pass(player, inventory, slots, item -> true, Integer.MAX_VALUE, true);
    }

    /** Продать из любого окна (поток игрока): предметы забираются, деньги зачисляются. / Sell from any window: items are taken, money is paid. */
    Batch sell(Player player, org.bukkit.inventory.Inventory inventory, List<Integer> slots, java.util.function.Predicate<ItemStack> only, int most) {
        String group = this.group(player.getUniqueId());
        Currency currency = this.currency();
        Batch batch = this.pass(player, inventory, slots, only, most, false);
        if (batch.count() == 0) {
            this.send(player, batch.limited() ? "sell-limit" : "sell-nothing", "%limit%", currency.format(this.money("daily-limit", "0")));
            return batch;
        }
        String storage = currency.storageGroup(group);
        this.accounts().deposit(player.getUniqueId(), currency, storage, batch.money(), TxType.SELL, "sell", null, "sold " + batch.count() + " items");
        this.soldToday(player.getUniqueId());
        Object[] state = this.sold.get(player.getUniqueId());
        if (state != null) {
            state[1] = ((BigDecimal) state[1]).add(batch.money());
            String value = today() + ";" + ((BigDecimal) state[1]).toPlainString();
            this.plugin.tasks().async(() -> this.data(player.getUniqueId(), "sold", value));
        }
        UUID seller = player.getUniqueId();
        long earned = batch.money().longValue();
        this.plugin.tasks().async(() -> {
            this.plugin.extras().quests().progress(seller, "sell-money", null, earned);
            this.plugin.extras().quests().progress(seller, "sell-items", null, batch.count());
        });
        return batch;
    }

    /** Можно ли продавать здесь и сейчас (с сообщением). / Whether selling works here and now (with a message). */
    boolean allowed(Player player) {
        if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR) {
            this.send(player, "sell-creative");
            return false;
        }
        String group = this.group(player.getUniqueId());
        if (this.offHere(player, "config.yml → sell")) {
            return false;
        }
        Currency currency = this.currency();
        if (this.blocked(player)) {
            return false;
        }
        if (this.plugin.noIncome(player, currency, currency.storageGroup(group))) {
            if (player.hasPermission("ibeconomy.admin")) {
                this.raw(player, "no-income-admin", "%map%", group);
            }
            return false;
        }
        return true;
    }

    /** Заработано на продаже сегодня и дневной предел (0 — нет). / Earned by selling today and the daily limit (0 — none). */
    BigDecimal[] day(UUID uuid) {
        return new BigDecimal[] {this.soldToday(uuid), this.money("daily-limit", "0")};
    }

    private Batch pass(Player player, org.bukkit.inventory.Inventory inventory, List<Integer> slots, java.util.function.Predicate<ItemStack> only, int most, boolean dry) {
        String group = this.group(player.getUniqueId());
        BigDecimal limit = this.money("daily-limit", "0");
        BigDecimal already = this.soldToday(player.getUniqueId());
        BigDecimal total = BigDecimal.ZERO;
        int count = 0;
        int refused = 0;
        boolean limited = false;
        Map<String, Integer> before = new HashMap<>(); // при подсчёте цена тоже падает от стопки к стопке / counting lowers a floating price too
        for (int slot : slots) {
            if (count >= most) {
                break;
            }
            ItemStack item = inventory.getItem(slot);
            if (item == null || item.getType() == Material.AIR) {
                continue;
            }
            if (!this.sellable(item, group) || !only.test(item)) {
                refused += item.getAmount();
                continue;
            }
            int amount = Math.min(item.getAmount(), most - count);
            String key = this.volumeKey(item.getType(), group);
            BigDecimal price = this.price(item.getType(), group)
                    .multiply(BigDecimal.valueOf(this.multiplier(item.getType(), group, amount / 2.0 + before.getOrDefault(key, 0))))
                    .multiply(BigDecimal.valueOf(this.wear(item) * this.plugin.extras().buyer().factor(player.getUniqueId(), group, item.getType())));
            if (price.signum() <= 0) {
                refused += item.getAmount();
                continue;
            }
            if (limit.signum() > 0) {
                BigDecimal room = limit.subtract(already).subtract(total);
                int fits = room.signum() <= 0 ? 0 : room.divide(price, 0, java.math.RoundingMode.DOWN).min(BigDecimal.valueOf(amount)).intValue();
                if (fits < amount) {
                    limited = true;
                    refused += amount - fits;
                    amount = fits;
                }
                if (amount <= 0) {
                    continue;
                }
            }
            total = total.add(price.multiply(BigDecimal.valueOf(amount)));
            count += amount;
            if (dry) {
                before.merge(key, amount, Integer::sum);
                continue;
            }
            if (this.floating()) {
                this.sold(key, amount);
            }
            if (amount >= item.getAmount()) {
                inventory.setItem(slot, null);
            } else {
                item.setAmount(item.getAmount() - amount);
                inventory.setItem(slot, item);
            }
        }
        // ивент «продажа ×N», бустер и магический тотем удачи во второй руке / a "sell ×N" event, a booster and a luck totem in the off hand
        total = total.multiply(BigDecimal.valueOf(this.plugin.extras().events().sellMultiplier(group)))
                .multiply(BigDecimal.valueOf(this.plugin.extras().boosters().multiplier(player.getUniqueId(), "sell")));
        double bonus = this.plugin.extras().cases().sellBonus(player);
        if (bonus > 0) {
            total = total.add(total.multiply(BigDecimal.valueOf(bonus / 100.0)));
        }
        return new Batch(count, this.currency().scale(total), refused, limited);
    }
}

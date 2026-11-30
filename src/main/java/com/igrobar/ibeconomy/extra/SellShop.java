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

    public SellShop(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "sell";
    }

    @Override
    protected void reloaded() {
        this.prices.clear();
        if (!this.enabled) {
            return;
        }
        File file = new File(this.plugin.getDataFolder(), "prices.yml");
        if (!file.exists() && this.plugin.getResource("prices.yml") != null) {
            this.plugin.saveResource("prices.yml", false);
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        this.prices.put("", this.read(yaml.getConfigurationSection("default")));
        ConfigurationSection maps = yaml.getConfigurationSection("maps");
        if (maps != null) {
            for (String map : maps.getKeys(false)) {
                String resolved = this.plugin.groups().resolve(map);
                this.prices.put((resolved == null ? map : resolved).toLowerCase(Locale.ROOT), this.read(maps.getConfigurationSection(map)));
            }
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
    BigDecimal price(Material material, String group) {
        Map<Material, BigDecimal> map = this.prices.get(group.toLowerCase(Locale.ROOT));
        if (map != null && map.containsKey(material)) {
            BigDecimal price = map.get(material);
            return price.signum() > 0 ? price : null;
        }
        BigDecimal price = this.prices.getOrDefault("", Map.of()).get(material);
        return price == null || price.signum() <= 0 ? null : price;
    }

    private boolean sellable(ItemStack item, String group) {
        if (item == null || item.getType() == Material.AIR || this.price(item.getType(), group) == null) {
            return false;
        }
        if (this.config.getBoolean("plain-items-only", true) && item.hasItemMeta()) {
            ItemMeta meta = item.getItemMeta();
            return meta == null || !meta.hasDisplayName() && !meta.hasLore() && !meta.hasEnchants();
        }
        return true;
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
                    this.send(sender, "sell-worth", "%item%", material.name().toLowerCase(Locale.ROOT), "%price%", currency.format(price),
                            "%stack%", currency.format(price.multiply(BigDecimal.valueOf(material.getMaxStackSize()))));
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

    /** Продажа — в потоке игрока (инвентарь). / Selling runs on the player's thread (inventory). */
    void sell(Player player, String mode, String label) {
        if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR) {
            this.send(player, "sell-creative");
            return;
        }
        String group = this.group(player.getUniqueId());
        if (this.onMap(this.list("disabled-maps"), group)) {
            this.send(player, "feature-not-here");
            return;
        }
        if (this.blocked(player)) {
            return;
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
                    return;
                }
            }
            for (int slot = 0; slot < 36; slot++) {
                slots.add(slot);
            }
        }
        BigDecimal limit = this.money("daily-limit", "0");
        BigDecimal already = this.soldToday(player.getUniqueId());
        BigDecimal total = BigDecimal.ZERO;
        int count = 0;
        for (int slot : slots) {
            ItemStack item = inventory.getItem(slot);
            if (!this.sellable(item, group) || only != null && item.getType() != only) {
                continue;
            }
            BigDecimal price = this.price(item.getType(), group);
            int amount = item.getAmount();
            if (limit.signum() > 0) {
                BigDecimal room = limit.subtract(already).subtract(total);
                if (room.signum() <= 0) {
                    break;
                }
                int fits = room.divide(price, 0, java.math.RoundingMode.DOWN).intValue();
                amount = Math.min(amount, fits);
                if (amount <= 0) {
                    break;
                }
            }
            total = total.add(price.multiply(BigDecimal.valueOf(amount)));
            count += amount;
            if (amount >= item.getAmount()) {
                inventory.setItem(slot, null);
            } else {
                item.setAmount(item.getAmount() - amount);
            }
        }
        if (count == 0) {
            this.send(player, limit.signum() > 0 && already.compareTo(limit) >= 0 ? "sell-limit" : "sell-nothing", "%limit%", currency.format(limit));
            return;
        }
        BigDecimal money = currency.scale(total);
        String storage = currency.storageGroup(group);
        this.accounts().deposit(player.getUniqueId(), currency, storage, money, TxType.SELL, "sell", null, "sold " + count + " items");
        Object[] state = this.sold.get(player.getUniqueId());
        if (state != null) {
            state[1] = ((BigDecimal) state[1]).add(money);
            String value = today() + ";" + ((BigDecimal) state[1]).toPlainString();
            this.plugin.tasks().async(() -> this.data(player.getUniqueId(), "sold", value));
        }
        this.send(player, "sell-done", "%count%", String.valueOf(count), "%amount%", currency.format(money));
    }
}

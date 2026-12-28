package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MerchantInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

/**
 * Физические монеты: деньги превращаются в складываемые предметы разных номиналов и обратно.
 * Защита от дюпа: сервер помнит, сколько монет выпущено на каждой карте; положить больше нельзя, админы получают сигнал.
 * Physical coins: money becomes stackable items of several denominations and back.
 * Dupe protection: the server remembers how much was issued per map; depositing more is refused and admins are alerted.
 */
public final class Coins extends Feature implements Listener {
    private NamespacedKey key;

    public Coins(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "coins";
    }

    private NamespacedKey key() {
        if (this.key == null) {
            this.key = new NamespacedKey(this.plugin, "coin");
        }
        return this.key;
    }

    /** Номиналы от большего к меньшему. / Denominations from largest to smallest. */
    TreeMap<BigDecimal, Material> denominations() {
        TreeMap<BigDecimal, Material> result = new TreeMap<>(java.util.Comparator.reverseOrder());
        ConfigurationSection section = this.config.getConfigurationSection("denominations");
        if (section != null) {
            for (String value : section.getKeys(false)) {
                BigDecimal amount = com.igrobar.ibeconomy.util.Money.parse(value);
                if (amount != null && amount.signum() > 0) {
                    result.put(amount, Menu.material(section.getString(value), Material.GOLD_NUGGET));
                }
            }
        }
        if (result.isEmpty()) {
            result.put(BigDecimal.valueOf(100), Material.GOLD_BLOCK);
            result.put(BigDecimal.TEN, Material.GOLD_INGOT);
            result.put(BigDecimal.ONE, Material.GOLD_NUGGET);
        }
        return result;
    }

    ItemStack coin(Player viewer, Currency currency, String storageGroup, BigDecimal value, Material material, int amount) {
        ItemStack item = new ItemStack(material, amount);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(Text.color(this.config.getString("name", "&6Coin %value%").replace("%value%", currency.format(value))));
            List<String> lore = new ArrayList<>();
            lore.add(this.plugin.lang().get(viewer, "coin-lore"));
            if (currency.perWorldGroup()) {
                lore.add(this.plugin.lang().get(viewer, "banknote-lore-map", "%map%", this.plugin.groupDisplayName(storageGroup, viewer)));
            }
            meta.setLore(lore);
            meta.getPersistentDataContainer().set(this.key(), PersistentDataType.STRING, currency.id() + ";" + storageGroup + ";" + value.toPlainString());
            item.setItemMeta(meta);
        }
        return item;
    }

    private String ledgerKey(Currency currency, String group) {
        return "coins:" + currency.id() + ":" + group;
    }

    private synchronized boolean ledger(Currency currency, String group, BigDecimal delta) throws SQLException {
        String key = this.ledgerKey(currency, group);
        for (int i = 0; i < 100; i++) {
            String value = this.storage().getMeta(key);
            BigDecimal next = (value == null ? BigDecimal.ZERO : new BigDecimal(value)).add(delta);
            if (next.signum() < 0) {
                return false;
            }
            if (this.storage().swapMeta(key, value, next.toPlainString())) {
                return true; // иначе счёт только что изменил другой сервер сети / else another network server has just changed it
            }
        }
        return false;
    }

    @Override
    public List<BaseCommand> commands() {
        Coins coins = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("coins"), this.commandAliases(List.of("coin")), "ibeconomy.coins") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0 && Windows.show(this.plugin, sender, "coins", "")) {
                    return; // 1.5.7
                }
                String action = args.length == 0 ? "help" : args[0].toLowerCase(Locale.ROOT);
                switch (action) {
                    case "withdraw", "take" -> {
                        if (args.length < 2) {
                            this.send(sender, "usage-coins", "%label%", label);
                            return;
                        }
                        if (coins.blocked(player) || !this.plugin.canSendMoney(player)) {
                            return;
                        }
                        Currency currency = coins.currency();
                        BigDecimal amount = this.amount(sender, currency, args[1]);
                        if (amount != null) {
                            this.async(() -> coins.withdraw(player, currency, amount));
                        }
                    }
                    case "deposit", "put" -> coins.depositInventory(player, args.length > 1 && args[1].equalsIgnoreCase("all"));
                    default -> this.send(sender, "usage-coins", "%label%", label);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return List.of("withdraw", "deposit");
                }
                return args.length == 2 && args[0].equalsIgnoreCase("deposit") ? List.of("hand", "all") : args.length == 2 ? List.of("100", "1000") : List.of();
            }
        });
    }

    void withdraw(Player player, Currency currency, BigDecimal amount) {
        String group = currency.storageGroup(this.group(player.getUniqueId()));
        Map<BigDecimal, Integer> split = new TreeMap<>(java.util.Comparator.reverseOrder());
        BigDecimal left = amount;
        for (BigDecimal value : this.denominations().keySet()) {
            int count = left.divide(value, 0, java.math.RoundingMode.DOWN).intValue();
            if (count > 0) {
                split.put(value, count);
                left = left.subtract(value.multiply(BigDecimal.valueOf(count)));
            }
        }
        BigDecimal real = amount.subtract(left);
        if (real.signum() <= 0) {
            this.send(player, "coins-too-small", "%amount%", currency.format(this.denominations().lastKey()));
            return;
        }
        if (!this.accounts().withdraw(player.getUniqueId(), currency, group, real, TxType.NOTE_OUT, player.getName(), null, "coins").success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group)));
            return;
        }
        try {
            this.ledger(currency, group, real);
        } catch (SQLException exception) {
            this.accounts().deposit(player.getUniqueId(), currency, group, real, TxType.DEPOSIT, "refund", null, "coins failed");
            this.send(player, "error", "%error%", exception.getMessage());
            return;
        }
        TreeMap<BigDecimal, Material> denominations = this.denominations();
        this.plugin.tasks().player(player, () -> {
            for (Map.Entry<BigDecimal, Integer> entry : split.entrySet()) {
                int count = entry.getValue();
                Material material = denominations.get(entry.getKey());
                while (count > 0) {
                    int stack = Math.min(count, material.getMaxStackSize());
                    for (ItemStack rest : player.getInventory().addItem(this.coin(player, currency, group, entry.getKey(), material, stack)).values()) {
                        player.getWorld().dropItemNaturally(player.getLocation(), rest);
                    }
                    count -= stack;
                }
            }
            this.send(player, "coins-withdrawn", "%amount%", currency.format(real));
        });
    }

    /** Сдать монеты из руки или всего инвентаря (поток игрока). / Deposit coins from the hand or the whole inventory. */
    void depositInventory(Player player, boolean all) {
        if (this.blocked(player)) {
            return;
        }
        String playerGroup = this.group(player.getUniqueId());
        Map<String, BigDecimal> totals = new TreeMap<>();
        List<ItemStack> removed = new ArrayList<>();
        int from = all ? 0 : player.getInventory().getHeldItemSlot();
        int to = all ? 36 : from + 1;
        boolean wrongMap = false;
        for (int slot = from; slot < to; slot++) {
            ItemStack item = player.getInventory().getItem(slot);
            String[] coin = this.read(item);
            if (coin == null) {
                continue;
            }
            Currency currency = this.plugin.service().currencyManager().get(coin[0]);
            if (currency == null) {
                continue;
            }
            if (currency.perWorldGroup() && this.config.getBoolean("same-map-only", true) && !coin[1].equals(currency.storageGroup(playerGroup))) {
                wrongMap = true;
                continue;
            }
            BigDecimal value = new BigDecimal(coin[2]).multiply(BigDecimal.valueOf(item.getAmount()));
            totals.merge(coin[0] + ";" + coin[1], value, BigDecimal::add);
            removed.add(item.clone());
            player.getInventory().setItem(slot, null);
        }
        if (totals.isEmpty()) {
            this.send(player, wrongMap ? "coins-wrong-map" : "coins-none");
            return;
        }
        this.plugin.tasks().async(() -> {
            for (Map.Entry<String, BigDecimal> entry : totals.entrySet()) {
                String[] parts = entry.getKey().split(";", 2);
                Currency currency = this.plugin.service().currencyManager().get(parts[0]);
                try {
                    if (!this.ledger(currency, parts[1], entry.getValue().negate())) {
                        this.send(player, "coins-fake");
                        this.plugin.audit("Coins: " + player.getName() + " tried to deposit " + entry.getValue().toPlainString() + " " + parts[0]
                                + " but only fewer coins were issued on " + parts[1] + " — possible duplicated coins, removed");
                        continue;
                    }
                } catch (SQLException exception) {
                    this.plugin.tasks().player(player, () -> removed.forEach(item -> player.getInventory().addItem(item)));
                    this.send(player, "error", "%error%", exception.getMessage());
                    return;
                }
                this.accounts().deposit(player.getUniqueId(), currency, parts[1], entry.getValue(), TxType.NOTE_IN, player.getName(), null, "coins");
                this.send(player, "coins-deposited", "%amount%", currency.format(entry.getValue()));
            }
        });
    }

    /**
     * 1.4.1: монеты, отданные торговцу в окне торговли, уходят из обращения — вычитаем их из счёта выпущенных,
     * чтобы защита от дюпа оставалась точной.
     * 1.4.1: coins given to a merchant leave circulation — take them off the issued count so the dupe guard stays exact.
     */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTrade(InventoryClickEvent event) {
        if (!(event.getInventory() instanceof MerchantInventory inventory) || event.getRawSlot() != 2
                || !(event.getWhoClicked() instanceof Player player)) {
            return;
        }
        ItemStack result = inventory.getItem(2);
        if (result == null || result.getType().isAir()) {
            return;
        }
        Map<String, BigDecimal> before = this.coinsIn(inventory);
        if (before.isEmpty()) {
            return;
        }
        this.plugin.tasks().playerLater(player, () -> {
            Map<String, BigDecimal> after = this.coinsIn(inventory);
            Map<String, BigDecimal> spent = spent(before, after);
            if (spent.isEmpty()) {
                return;
            }
            this.plugin.tasks().async(() -> {
                for (Map.Entry<String, BigDecimal> entry : spent.entrySet()) {
                    String[] parts = entry.getKey().split(";", 2);
                    Currency currency = this.plugin.service().currencyManager().get(parts[0]);
                    if (currency == null) {
                        continue;
                    }
                    try {
                        this.retire(currency, parts[1], entry.getValue());
                    } catch (SQLException exception) {
                        this.plugin.getLogger().warning("Coins: " + exception.getMessage());
                    }
                }
            });
        }, 1L);
    }

    /** Монеты в двух ячейках цены окна торговли. / Coins in the two cost slots of the trade window. */
    private Map<String, BigDecimal> coinsIn(MerchantInventory inventory) {
        Map<String, BigDecimal> totals = new TreeMap<>();
        for (int slot = 0; slot < 2; slot++) {
            ItemStack item = inventory.getItem(slot);
            String[] coin = this.read(item);
            if (coin == null) {
                continue;
            }
            try {
                totals.merge(coin[0] + ";" + coin[1], new BigDecimal(coin[2]).multiply(BigDecimal.valueOf(item.getAmount())), BigDecimal::add);
            } catch (NumberFormatException ignored) {
                // испорченная монета / a broken coin
            }
        }
        return totals;
    }

    /** Сколько монет ушло: было минус стало (только положительное). / How many coins left: before minus after. */
    static Map<String, BigDecimal> spent(Map<String, BigDecimal> before, Map<String, BigDecimal> after) {
        Map<String, BigDecimal> out = new TreeMap<>();
        for (Map.Entry<String, BigDecimal> entry : before.entrySet()) {
            BigDecimal left = after.getOrDefault(entry.getKey(), BigDecimal.ZERO);
            BigDecimal gone = entry.getValue().subtract(left);
            if (gone.signum() > 0) {
                out.put(entry.getKey(), gone);
            }
        }
        return out;
    }

    /** Убрать из счёта выпущенных (не ниже нуля). / Take off the issued count (not below zero). */
    synchronized void retire(Currency currency, String group, BigDecimal amount) throws SQLException {
        String key = this.ledgerKey(currency, group);
        for (int i = 0; i < 100; i++) {
            String value = this.storage().getMeta(key);
            BigDecimal next = (value == null ? BigDecimal.ZERO : new BigDecimal(value)).subtract(amount);
            if (this.storage().swapMeta(key, value, (next.signum() < 0 ? BigDecimal.ZERO : next).toPlainString())) {
                return;
            }
        }
    }

    private String[] read(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return null;
        }
        PersistentDataContainer data = item.getItemMeta().getPersistentDataContainer();
        String value = data.get(this.key(), PersistentDataType.STRING);
        if (value == null) {
            return null;
        }
        String[] parts = value.split(";");
        return parts.length == 3 ? parts : null;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onUse(PlayerInteractEvent event) {
        if (!this.enabled || event.getHand() != EquipmentSlot.HAND
                || event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        if (this.read(event.getItem()) == null) {
            return;
        }
        event.setCancelled(true);
        if (this.config.getBoolean("right-click-deposit", true)) {
            this.depositInventory(event.getPlayer(), false);
        }
    }
}

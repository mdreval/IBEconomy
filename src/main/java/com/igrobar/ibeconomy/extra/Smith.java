package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * 1.5.4: кузнец /smith (shops/smith.yml): починить вещь в руке или всё сразу, поставить и усилить чары. Цена — за сломанную часть и за уровень,
 * скидка — у привилегии (smith-discount в game/ranks.yml).
 * 1.5.4: the smith /smith (shops/smith.yml): repair the item in hand or everything, add and raise enchantments. The price is for the broken part
 * and for the level; a privilege gives a discount (smith-discount in game/ranks.yml).
 */
public final class Smith extends Feature {
    private static final String FILE = "smith.yml";

    public Smith(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "smith";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    private Currency currencyOf() {
        String id = this.config.getString("currency", "");
        return this.currency(id == null || id.isBlank() ? null : id);
    }

    private BigDecimal off(Player player, double price) {
        return this.currencyOf().scale(this.plugin.extras().ranks().discount(player, BigDecimal.valueOf(price), Ranks.Rank::smithDiscount));
    }

    // ------------------------------------------------------------------ repair

    private static int damage(ItemStack item) {
        return item == null || item.getType().getMaxDurability() <= 0 || !item.hasItemMeta() || !(item.getItemMeta() instanceof Damageable meta) || !meta.hasDamage() ? 0 : meta.getDamage();
    }

    /** Полная цена починки по материалу. / The full repair price by material. */
    private double full(Material material) {
        String name = material.name();
        double best = this.config.getDouble("repair.prices.default", 400);
        for (String key : this.config.getConfigurationSection("repair.prices") == null ? List.<String>of() : this.config.getConfigurationSection("repair.prices").getKeys(false)) {
            if (!key.equals("default") && (name.equals(key.toUpperCase(Locale.ROOT)) || name.startsWith(key.toUpperCase(Locale.ROOT) + "_"))) {
                best = this.config.getDouble("repair.prices." + key, best);
            }
        }
        return best;
    }

    private BigDecimal repair(Player player, ItemStack item) {
        int damage = damage(item);
        if (damage <= 0) {
            return BigDecimal.ZERO;
        }
        int levels = item.getEnchantments().values().stream().mapToInt(Integer::intValue).sum();
        double part = damage / (double) item.getType().getMaxDurability();
        double price = this.full(item.getType()) * part * (1 + levels * Math.max(0, this.config.getDouble("repair.percent-per-enchant-level", 5)) / 100.0);
        return this.off(player, Math.max(this.config.getDouble("repair.min-price", 10), price));
    }

    private static void mend(ItemStack item) {
        if (item.getItemMeta() instanceof Damageable meta) {
            meta.setDamage(0);
            item.setItemMeta(meta);
        }
    }

    private List<Integer> broken(Player player) {
        List<Integer> slots = new ArrayList<>();
        for (int slot = 0; slot < 41; slot++) { // 36–39 броня, 40 вторая рука / armour and the off hand
            if (slot < player.getInventory().getSize() && damage(player.getInventory().getItem(slot)) > 0) {
                slots.add(slot);
            }
        }
        return slots;
    }

    private boolean pay(Player player, BigDecimal price, String what) {
        if (this.blocked(player) || this.closed(player)) {
            return false;
        }
        Currency currency = this.currencyOf();
        String map = this.group(player.getUniqueId());
        String group = currency.storageGroup(map);
        if (!this.accounts().withdraw(player.getUniqueId(), currency, group, price, TxType.SMITH, "smith", null, what).success()) {
            Look.poor(this.plugin, player, currency, price, map);
            return false;
        }
        this.plugin.tasks().async(() -> this.treasury().collect("shop", currency, group, price, what));
        return true;
    }

    // ------------------------------------------------------------------ menus

    void open(Player player) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        if (!this.hereOrPreview(player, this.list("maps"), FILE)) {
            this.onlyHere(player, this.list("maps"), FILE);
            return;
        }
        if (this.offHere(player, FILE)) {
            return;
        }
        Menu menu = new Menu(4, this.plugin.lang().get(player, "sm-title"));
        PlayerInventory inventory = player.getInventory();
        ItemStack hand = inventory.getItemInMainHand();
        boolean tool = hand.getType() != Material.AIR && hand.getType().getMaxDurability() > 0;
        String group = this.group(player.getUniqueId());
        Currency currency = this.currencyOf();
        menu.set(4, tool ? hand.clone() : new Look(this.plugin, player).gap().text("sm-hand-lore").on(Material.ARMOR_STAND, this.plugin.lang().get(player, "sm-hand")), null);
        if (this.config.getBoolean("repair.enabled", true)) {
            BigDecimal one = tool ? this.repair(player, hand) : BigDecimal.ZERO;
            Look look = new Look(this.plugin, player).gap();
            if (one.signum() > 0) {
                look.text("sm-wear", "%percent%", String.valueOf(Math.max(1, damage(hand) * 100 / hand.getType().getMaxDurability()))).price("look-price", currency, one).balance(currency, group, one).click("sm-click-repair");
            } else {
                look.text(tool ? "sm-whole" : "sm-hand-lore");
            }
            menu.set(20, look.on(Material.ANVIL, this.plugin.lang().get(player, "sm-repair")), one.signum() <= 0 ? null : click -> {
                ItemStack now = click.player().getInventory().getItemInMainHand();
                BigDecimal price = this.repair(click.player(), now);
                if (price.signum() > 0 && price.compareTo(one) == 0 && this.pay(click.player(), price, "repair " + now.getType().name())) {
                    mend(now);
                    click.player().getInventory().setItemInMainHand(now);
                    this.repaired(click.player(), 1, price);
                }
                this.open(click.player());
            });
            List<Integer> broken = this.broken(player);
            BigDecimal all = broken.stream().map(slot -> this.repair(player, inventory.getItem(slot))).reduce(BigDecimal.ZERO, BigDecimal::add);
            Look every = new Look(this.plugin, player).gap();
            if (broken.isEmpty()) {
                every.text("sm-all-whole");
            } else {
                every.text("sm-count", "%count%", String.valueOf(broken.size())).price("look-price", currency, all).balance(currency, group, all).click("sm-click-repair");
            }
            menu.set(22, every.on(Material.DIAMOND_CHESTPLATE, this.plugin.lang().get(player, "sm-repair-all")), broken.isEmpty() ? null : click -> {
                Player who = click.player();
                List<Integer> slots = this.broken(who);
                BigDecimal price = slots.stream().map(slot -> this.repair(who, who.getInventory().getItem(slot))).reduce(BigDecimal.ZERO, BigDecimal::add);
                if (price.signum() > 0 && price.compareTo(all) == 0 && this.pay(who, price, "repair all")) {
                    for (int slot : slots) {
                        ItemStack item = who.getInventory().getItem(slot);
                        mend(item);
                        who.getInventory().setItem(slot, item);
                    }
                    this.repaired(who, slots.size(), price);
                }
                this.open(who);
            });
        }
        if (this.config.getBoolean("enchant.enabled", true)) {
            boolean can = tool && hand.getAmount() == 1;
            menu.set(24, new Look(this.plugin, player).gap().text(can ? "sm-enchant-lore" : "sm-hand-lore").click(can ? "look-open" : "sm-need-hand")
                    .on(Material.ENCHANTING_TABLE, this.plugin.lang().get(player, "sm-enchant")), can ? click -> this.enchants(click.player()) : null);
        }
        Ranks.Rank rank = this.plugin.extras().ranks().of(player);
        if (rank != null && rank.smithDiscount() > 0) {
            menu.set(31, new Look(this.plugin, player).gap().text("sm-discount-lore", "%percent%", String.valueOf(rank.smithDiscount())).on(Material.NETHER_STAR, this.plugin.lang().get(player, "sm-discount")), null);
        }
        menu.open(player);
    }

    private void repaired(Player player, int count, BigDecimal price) {
        this.send(player, "sm-repaired", "%count%", String.valueOf(count), "%price%", this.currencyOf().format(price));
        CustomMenus.playSound(player, "BLOCK_ANVIL_USE");
    }

    private int most(Enchantment enchant) {
        String key = enchant.getKey().getKey();
        int own = this.config.getInt("enchant.max-level." + key, 0);
        return own > 0 ? own : enchant.getMaxLevel();
    }

    private BigDecimal price(Player player, Enchantment enchant, int level) {
        double base = this.config.getDouble("enchant.prices." + enchant.getKey().getKey(), this.config.getDouble("enchant.prices.default", 800));
        return this.off(player, base * level);
    }

    private static Enchantment conflict(ItemStack item, Enchantment enchant) {
        return item.getEnchantments().keySet().stream().filter(other -> !other.equals(enchant) && enchant.conflictsWith(other)).findFirst().orElse(null);
    }

    private List<Enchantment> fitting(ItemStack item) {
        List<String> off = this.config.getStringList("enchant.disabled");
        List<Enchantment> list = new ArrayList<>();
        for (Enchantment enchant : Enchantment.values()) {
            // цена 0 — не продаётся; чары датапаков продаются по цене default / price 0 — not sold; datapack enchantments cost the default price
            if (enchant != null && !off.contains(enchant.getKey().getKey()) && enchant.canEnchantItem(item)
                    && this.config.getDouble("enchant.prices." + enchant.getKey().getKey(), this.config.getDouble("enchant.prices.default", 800)) > 0) {
                list.add(enchant);
            }
        }
        list.sort(java.util.Comparator.comparing(enchant -> enchant.getKey().getKey()));
        return list;
    }

    /** Название чары на языке игрока. / The enchantment's name in the player's language. */
    @SuppressWarnings("deprecation")
    private static void name(ItemStack icon, Enchantment enchant, int level, String color) {
        ItemMeta meta = icon.getItemMeta();
        String roman = level > 0 ? " " + roman(level) : "";
        try {
            meta.displayName(net.kyori.adventure.text.Component.translatable(enchant.translationKey()).append(net.kyori.adventure.text.Component.text(roman))
                    .color(net.kyori.adventure.text.format.TextColor.fromHexString(color)).decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
        } catch (Throwable spigot) {
            String key = enchant.getKey().getKey().replace('_', ' ');
            meta.setDisplayName("§b" + Character.toUpperCase(key.charAt(0)) + key.substring(1) + roman);
        }
        icon.setItemMeta(meta);
    }

    static String roman(int level) {
        String[] small = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};
        return level > 0 && level < small.length ? small[level] : String.valueOf(level);
    }

    private void enchants(Player player) {
        ItemStack hand = player.getInventory().getItemInMainHand();
        if (hand.getType() == Material.AIR || hand.getAmount() != 1 || hand.getType().getMaxDurability() <= 0) {
            this.open(player);
            return;
        }
        List<Enchantment> list = this.fitting(hand);
        int rows = Math.max(4, Math.min(6, (list.size() + 6) / 7 + 3));
        Menu menu = new Menu(rows, this.plugin.lang().get(player, "sm-enchant-title"));
        menu.set(4, hand.clone(), null);
        Currency currency = this.currencyOf();
        String group = this.group(player.getUniqueId());
        int index = 0;
        for (Enchantment enchant : list) {
            int slot = 9 + index / 7 * 9 + 1 + index % 7;
            index++;
            if (slot >= rows * 9 - 9) {
                break;
            }
            int level = hand.getEnchantmentLevel(enchant);
            int most = this.most(enchant);
            Enchantment against = conflict(hand, enchant);
            Look look = new Look(this.plugin, player).gap().text("sm-level", "%level%", String.valueOf(level), "%max%", String.valueOf(most));
            boolean can = level < most && against == null;
            BigDecimal next = can ? this.price(player, enchant, level + 1) : BigDecimal.ZERO;
            if (can) {
                look.price("look-price", currency, next).balance(currency, group, next).click("sm-click-level");
                if (most - level > 1) {
                    look.text("sm-click-max", "%level%", roman(most), "%price%", currency.format(this.total(player, enchant, level, most)));
                }
            } else {
                look.click(against != null ? "sm-conflict" : "sm-max");
            }
            ItemStack icon = look.on(level > 0 ? Material.ENCHANTED_BOOK : can ? Material.BOOK : Material.GRAY_DYE, null);
            name(icon, enchant, level > 0 ? level : 0, against != null ? "#FF5555" : level >= most ? "#FFAA00" : "#55FFFF");
            menu.set(slot, icon, !can ? null : click -> {
                Player who = click.player();
                ItemStack now = who.getInventory().getItemInMainHand();
                // в руке должна быть та же вещь с теми же чарами / the same item with the same enchantments must still be in hand
                if (now.isSimilar(hand) && now.getAmount() == 1) {
                    int to = click.shift() ? most : level + 1;
                    BigDecimal price = this.total(who, enchant, level, to);
                    if (this.pay(who, price, "enchant " + enchant.getKey().getKey() + " " + to)) {
                        now.addUnsafeEnchantment(enchant, to);
                        who.getInventory().setItemInMainHand(now);
                        this.send(who, "sm-enchanted", "%level%", String.valueOf(to), "%price%", currency.format(price));
                        CustomMenus.playSound(who, "BLOCK_ENCHANTMENT_TABLE_USE");
                    }
                }
                this.enchants(who);
            });
        }
        menu.set(rows * 9 - 9, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.open(click.player()));
        menu.open(player);
    }

    private BigDecimal total(Player player, Enchantment enchant, int from, int to) {
        BigDecimal sum = BigDecimal.ZERO;
        for (int level = from + 1; level <= to; level++) {
            sum = sum.add(this.price(player, enchant, level));
        }
        return sum;
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("smith"), this.commandAliases(List.of()), "ibeconomy.smith") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    Smith.this.open(player);
                } else {
                    this.send(sender, "players-only");
                }
            }
        });
    }
}

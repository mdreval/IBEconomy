package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.Tag;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.Container;
import org.bukkit.block.Sign;
import org.bukkit.block.data.type.WallSign;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;

/**
 * Таблички магазина в стиле EssentialsX.
 *   [Buy]  / [Sell]  — серверный магазин без сундука (создают админы).
 *   [Trade] — магазин игрока на сундуке: ПКМ — купить, ЛКМ — продать владельцу; деньги идут владельцу.
 * Строки: 1 — тег, 2 — количество, 3 — предмет (или hand — предмет в руке), 4 — цена [валюта] (для [Trade]: B 10 : S 5).
 * EssentialsX-style shop signs.
 *   [Buy]  / [Sell]  — server shop without a chest (made by admins).
 *   [Trade] — a player shop on a chest: right click buys, left click sells to the owner; money goes to the owner.
 * Lines: 1 — tag, 2 — amount, 3 — item (or hand — the item in hand), 4 — price [currency] (for [Trade]: B 10 : S 5).
 */
public final class Signs extends Feature implements Listener {
    private final NamespacedKey keyType;
    private final NamespacedKey keyAmount;
    private final NamespacedKey keyItem;
    private final NamespacedKey keyBuy;
    private final NamespacedKey keySell;
    private final NamespacedKey keyCurrency;
    private final NamespacedKey keyOwner;
    private final Set<String> busy = ConcurrentHashMap.newKeySet();
    private final Map<UUID, Long> clicks = new ConcurrentHashMap<>();

    /** Данные таблички. / Sign data. */
    record Shop(String type, int amount, ItemStack item, BigDecimal buy, BigDecimal sell, Currency currency, UUID owner) {
    }

    public Signs(IBEconomy plugin) {
        super(plugin);
        this.keyType = new NamespacedKey(plugin, "sign_type");
        this.keyAmount = new NamespacedKey(plugin, "sign_amount");
        this.keyItem = new NamespacedKey(plugin, "sign_item");
        this.keyBuy = new NamespacedKey(plugin, "sign_buy");
        this.keySell = new NamespacedKey(plugin, "sign_sell");
        this.keyCurrency = new NamespacedKey(plugin, "sign_currency");
        this.keyOwner = new NamespacedKey(plugin, "sign_owner");
    }

    @Override
    protected String path() {
        return "signs";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    private String tag(String type) {
        if (type.equals("sellall")) {
            return this.config.getString("tags.sellall", "[SellAll]");
        }
        return this.config.getString("tags." + type, "[" + Character.toUpperCase(type.charAt(0)) + type.substring(1) + "]");
    }

    private String typeOf(String firstLine) {
        String line = com.igrobar.ibeconomy.util.Text.strip(firstLine == null ? "" : firstLine).trim();
        for (String type : List.of("buy", "sell", "trade", "sellall")) {
            if (line.equalsIgnoreCase(com.igrobar.ibeconomy.util.Text.strip(this.tag(type)))) {
                return type;
            }
        }
        if (line.equalsIgnoreCase("[SellAll]") || line.equalsIgnoreCase("[Sell All]")) {
            return "sellall";
        }
        return null;
    }

    // ------------------------------------------------------------------ create

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onCreate(SignChangeEvent event) {
        if (!this.enabled) {
            return;
        }
        String type = this.typeOf(event.getLine(0));
        if (type == null) {
            return;
        }
        Player player = event.getPlayer();
        if (!player.hasPermission("ibeconomy.sign.create." + type)) {
            this.send(player, "no-permission");
            event.setCancelled(true);
            return;
        }
        if (type.equals("sellall")) {
            this.createSellAll(event, player);
            return;
        }
        Integer amount = parseAmount(event.getLine(1));
        if (amount == null) {
            this.send(player, "sign-bad-amount", "%input%", String.valueOf(event.getLine(1)));
            event.setCancelled(true);
            return;
        }
        String itemLine = event.getLine(2) == null ? "" : com.igrobar.ibeconomy.util.Text.strip(event.getLine(2)).trim();
        ItemStack item;
        if (itemLine.equalsIgnoreCase("hand") || itemLine.isEmpty()) {
            ItemStack hand = player.getInventory().getItemInMainHand();
            item = hand == null || hand.getType().isAir() ? null : hand.clone();
        } else {
            Material material = Material.matchMaterial(itemLine.replace(' ', '_'));
            item = material == null || !material.isItem() || material.isAir() ? null : new ItemStack(material);
        }
        if (item == null) {
            this.send(player, "sign-bad-item", "%input%", itemLine);
            event.setCancelled(true);
            return;
        }
        item.setAmount(1);
        if (type.equals("trade") && this.plugin.extras().battleItems().onlyAuction(item)) {
            this.send(player, "bi-only-auction");
            event.setCancelled(true);
            return;
        }
        String priceLine = com.igrobar.ibeconomy.util.Text.strip(event.getLine(3) == null ? "" : event.getLine(3)).trim();
        Currency currency = this.currency();
        BigDecimal buy = null;
        BigDecimal sell = null;
        String[] words = priceLine.replace(":", " ").trim().split("\\s+");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            Currency asked = this.plugin.service().currencyManager().get(word);
            if (asked != null) {
                currency = asked;
                continue;
            }
            String upper = word.toUpperCase(Locale.ROOT);
            boolean sellPart = upper.startsWith("S");
            boolean buyPart = upper.startsWith("B");
            String number = (sellPart || buyPart) ? word.substring(1) : word;
            if (number.isEmpty() && i + 1 < words.length) {
                number = words[++i];
            }
            BigDecimal value = Money.parse(number.replaceAll("[^0-9.,kKmMbB]", ""));
            if (value == null || value.signum() <= 0) {
                continue;
            }
            if (sellPart) {
                sell = value;
            } else {
                buy = value;
            }
        }
        if (type.equals("sell") && sell == null) {
            sell = buy;
            buy = null;
        }
        if ((type.equals("buy") && buy == null) || (type.equals("sell") && sell == null) || (type.equals("trade") && buy == null && sell == null)) {
            this.send(player, "sign-bad-price", "%input%", priceLine);
            event.setCancelled(true);
            return;
        }
        Block block = event.getBlock();
        if (type.equals("trade")) {
            Container container = this.container(block);
            if (container == null) {
                this.send(player, "sign-no-container");
                event.setCancelled(true);
                return;
            }
            UUID other = this.containerOwner(container.getBlock());
            if (other != null && !other.equals(player.getUniqueId()) && !player.hasPermission("ibeconomy.sign.admin")) {
                this.send(player, "sign-not-yours");
                event.setCancelled(true);
                return;
            }
        }
        Currency chosen = currency;
        BigDecimal buyPrice = buy == null ? null : chosen.scale(buy);
        BigDecimal sellPrice = sell == null ? null : chosen.scale(sell);
        event.setLine(0, com.igrobar.ibeconomy.util.Text.color(this.config.getString("colors." + type, "&1") + this.tag(type)));
        event.setLine(1, String.valueOf(amount));
        event.setLine(2, cut(itemName(item), 15));
        if (type.equals("trade")) {
            String prices = (buyPrice != null ? "B " + chosen.formatShort(buyPrice) : "") + (buyPrice != null && sellPrice != null ? " : " : "")
                    + (sellPrice != null ? "S " + chosen.formatShort(sellPrice) : "");
            event.setLine(2, cut(amount + " " + itemName(item), 15));
            event.setLine(1, cut(com.igrobar.ibeconomy.util.Text.strip(prices), 15));
            event.setLine(3, cut(player.getName(), 15));
        } else {
            event.setLine(3, cut(com.igrobar.ibeconomy.util.Text.strip(chosen.format(type.equals("buy") ? buyPrice : sellPrice)), 15));
        }
        String encoded = encode(item);
        UUID owner = type.equals("trade") ? player.getUniqueId() : null;
        String finalType = type;
        // данные пишем на следующем тике, когда табличка уже сохранена / data is written next tick, once the sign is saved
        this.plugin.tasks().playerLater(player, () -> {
            if (!(block.getState() instanceof Sign sign)) {
                return;
            }
            PersistentDataContainer data = sign.getPersistentDataContainer();
            data.set(this.keyType, PersistentDataType.STRING, finalType);
            data.set(this.keyAmount, PersistentDataType.INTEGER, amount);
            data.set(this.keyItem, PersistentDataType.STRING, encoded);
            if (buyPrice != null) {
                data.set(this.keyBuy, PersistentDataType.STRING, buyPrice.toPlainString());
            }
            if (sellPrice != null) {
                data.set(this.keySell, PersistentDataType.STRING, sellPrice.toPlainString());
            }
            data.set(this.keyCurrency, PersistentDataType.STRING, chosen.id());
            if (owner != null) {
                data.set(this.keyOwner, PersistentDataType.STRING, owner.toString());
            }
            try {
                sign.setWaxed(true); // защита от редактирования / protection against editing
            } catch (Throwable ignored) {
                // старое ядро / old server core
            }
            sign.update(true, false);
            this.plugin.extras().playerShops().register(block); // 1.5.0: витрина и /findshop / showcase and /findshop
        }, 1L);
        this.send(player, "sign-created");
    }

    /**
     * [SellAll]: клик — продать серверу всё из инвентаря по ценам prices.yml (как /sell all). Строка 2 — пусто или all,
     * либо один предмет (например, iron_ingot) — тогда продаётся только он.
     * [SellAll]: a click sells everything in the inventory at prices.yml prices (like /sell all). Line 2 — empty or all,
     * or one item (for example iron_ingot) — then only that item is sold.
     */
    private void createSellAll(SignChangeEvent event, Player player) {
        String filter = com.igrobar.ibeconomy.util.Text.strip(event.getLine(1) == null ? "" : event.getLine(1)).trim();
        if (filter.isEmpty()) {
            filter = com.igrobar.ibeconomy.util.Text.strip(event.getLine(2) == null ? "" : event.getLine(2)).trim();
        }
        Material only = null;
        if (!filter.isEmpty() && !filter.equalsIgnoreCase("all") && !filter.equals("*")) {
            only = Material.matchMaterial(filter.replace(' ', '_'));
            if (only == null || !only.isItem() || only.isAir()) {
                this.send(player, "sign-bad-item", "%input%", filter);
                event.setCancelled(true);
                return;
            }
        }
        event.setLine(0, com.igrobar.ibeconomy.util.Text.color(this.config.getString("colors.sellall", "&1") + this.tag("sellall")));
        event.setLine(1, only == null ? cut(this.plugin.lang().get(player, "sign-sellall-everything"), 15) : cut(itemName(new ItemStack(only)), 15));
        event.setLine(2, "");
        event.setLine(3, cut(com.igrobar.ibeconomy.util.Text.color(this.plugin.lang().get(player, "sign-sellall-click")), 15));
        String encoded = encode(new ItemStack(only == null ? Material.CHEST : only));
        int amount = only == null ? 0 : 1; // 0 — всё / 0 — everything
        Block block = event.getBlock();
        this.plugin.tasks().playerLater(player, () -> {
            if (!(block.getState() instanceof Sign sign)) {
                return;
            }
            PersistentDataContainer data = sign.getPersistentDataContainer();
            data.set(this.keyType, PersistentDataType.STRING, "sellall");
            data.set(this.keyAmount, PersistentDataType.INTEGER, amount);
            data.set(this.keyItem, PersistentDataType.STRING, encoded);
            try {
                sign.setWaxed(true);
            } catch (Throwable ignored) {
                // старое ядро / old server core
            }
            sign.update(true, false);
        }, 1L);
        if (!this.plugin.extras().sell().hasPrices()) {
            this.send(player, "sign-sellall-no-prices");
        }
        this.send(player, "sign-created");
    }

    private static Integer parseAmount(String line) {
        try {
            int value = Integer.parseInt(com.igrobar.ibeconomy.util.Text.strip(line == null ? "" : line).trim());
            return value >= 1 && value <= 2304 ? value : null;
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    private static String cut(String text, int max) {
        return text.length() > max ? text.substring(0, max) : text;
    }

    static String itemName(ItemStack item) {
        if (item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
            return com.igrobar.ibeconomy.util.Text.strip(item.getItemMeta().getDisplayName());
        }
        String name = item.getType().name().toLowerCase(Locale.ROOT).replace('_', ' ');
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    static String encode(ItemStack item) {
        try (ByteArrayOutputStream bytes = new ByteArrayOutputStream(); BukkitObjectOutputStream out = new BukkitObjectOutputStream(bytes)) {
            out.writeObject(item);
            out.flush();
            return Base64.getEncoder().encodeToString(bytes.toByteArray());
        } catch (Exception exception) {
            return "material:" + item.getType().name();
        }
    }

    static ItemStack decode(String text) {
        if (text == null) {
            return null;
        }
        if (text.startsWith("material:")) {
            Material material = Material.matchMaterial(text.substring(9));
            return material == null ? null : new ItemStack(material);
        }
        try (BukkitObjectInputStream in = new BukkitObjectInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(text)))) {
            return (ItemStack) in.readObject();
        } catch (Exception exception) {
            return null;
        }
    }

    // ------------------------------------------------------------------ read

    Shop shop(Block block) {
        if (block == null || !Tag.ALL_SIGNS.isTagged(block.getType()) || !(block.getState() instanceof Sign sign)) {
            return null;
        }
        PersistentDataContainer data = sign.getPersistentDataContainer();
        String type = data.get(this.keyType, PersistentDataType.STRING);
        if (type == null) {
            return null;
        }
        Integer amount = data.get(this.keyAmount, PersistentDataType.INTEGER);
        ItemStack item = decode(data.get(this.keyItem, PersistentDataType.STRING));
        Currency currency = this.plugin.service().currencyManager().get(data.getOrDefault(this.keyCurrency, PersistentDataType.STRING, ""));
        String owner = data.get(this.keyOwner, PersistentDataType.STRING);
        if (amount == null || item == null) {
            return null;
        }
        return new Shop(type, amount, item, Money.parse(data.get(this.keyBuy, PersistentDataType.STRING)), Money.parse(data.get(this.keySell, PersistentDataType.STRING)),
                currency == null ? this.currency() : currency, owner == null ? null : UUID.fromString(owner));
    }

    /** Сундук, к которому прикреплена табличка (на стене или сверху). / The container the sign is attached to. */
    Container container(Block sign) {
        Block attached;
        if (sign.getBlockData() instanceof WallSign wall) {
            attached = sign.getRelative(wall.getFacing().getOppositeFace());
        } else {
            attached = sign.getRelative(BlockFace.DOWN);
        }
        return attached.getState() instanceof Container container ? container : null;
    }

    /** Владелец сундука по табличкам [Trade] рядом (или null). / Owner of a container by nearby [Trade] signs. */
    UUID containerOwner(Block container) {
        UUID owner = this.ownerOfHalf(container);
        if (owner != null) {
            return owner;
        }
        // двойной сундук: проверить вторую половину / double chest: check the other half
        if (container.getState() instanceof org.bukkit.block.Chest chest && chest.getInventory().getHolder() instanceof org.bukkit.block.DoubleChest pair) {
            for (Object side : new Object[]{pair.getLeftSide(), pair.getRightSide()}) {
                if (side instanceof org.bukkit.block.Chest half && !half.getBlock().equals(container)) {
                    owner = this.ownerOfHalf(half.getBlock());
                    if (owner != null) {
                        return owner;
                    }
                }
            }
        }
        return null;
    }

    private UUID ownerOfHalf(Block container) {
        for (BlockFace face : new BlockFace[]{BlockFace.UP, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST}) {
            Block near = container.getRelative(face);
            if (!Tag.ALL_SIGNS.isTagged(near.getType())) {
                continue;
            }
            Shop shop = this.shop(near);
            if (shop != null && shop.owner() != null) {
                Container attached = this.container(near);
                if (attached != null && attached.getBlock().equals(container)) {
                    return shop.owner();
                }
            }
        }
        return null;
    }

    // ------------------------------------------------------------------ use

    @EventHandler(priority = EventPriority.HIGH)
    public void onInteract(PlayerInteractEvent event) {
        if (!this.enabled || event.getClickedBlock() == null || (event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.LEFT_CLICK_BLOCK)) {
            return;
        }
        Block block = event.getClickedBlock();
        Player player = event.getPlayer();
        Material clickedType = block.getType();
        boolean sign = Tag.ALL_SIGNS.isTagged(clickedType);
        if (!sign && clickedType != Material.CHEST && clickedType != Material.TRAPPED_CHEST && clickedType != Material.BARREL) {
            return;
        }
        if (!sign && event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            UUID owner = this.containerOwner(block);
            if (owner != null && !owner.equals(player.getUniqueId()) && !player.hasPermission("ibeconomy.sign.admin")) {
                event.setCancelled(true);
                this.send(player, "sign-chest-locked");
            }
            return;
        }
        Shop shop = this.shop(block);
        if (shop == null) {
            return;
        }
        boolean right = event.getAction() == Action.RIGHT_CLICK_BLOCK;
        boolean owner = shop.owner() != null && shop.owner().equals(player.getUniqueId());
        if (!right && (owner || player.getGameMode() == org.bukkit.GameMode.CREATIVE) && player.isSneaking()) {
            return; // владелец ломает свою табличку с Shift / the owner breaks their sign with Shift
        }
        event.setCancelled(true);
        long now = System.currentTimeMillis();
        Long last = this.clicks.put(player.getUniqueId(), now);
        if (last != null && now - last < 300) {
            return; // защита от двойного клика / double click protection
        }
        if (!player.hasPermission("ibeconomy.sign.use") || this.blocked(player)) {
            if (!player.hasPermission("ibeconomy.sign.use")) {
                this.send(player, "no-permission");
            }
            return;
        }
        if (shop.type().equals("buy") || shop.type().equals("sell")) {
            this.plugin.extras().playerShops().register(block); // старые таблички попадают в /findshop с первого клика / old signs join /findshop on the first click
        }
        switch (shop.type()) {
            case "buy" -> this.serverBuy(player, shop);
            case "sell" -> this.serverSell(player, shop);
            case "sellall" -> this.plugin.extras().sell().sell(player, shop.amount() == 0 ? "all" : shop.item().getType().name().toLowerCase(Locale.ROOT), "sign");
            default -> {
                this.plugin.extras().playerShops().register(block);
                if (owner) {
                    Container container = this.container(block);
                    int stock = container == null ? 0 : count(container.getInventory(), shop.item());
                    this.send(player, "sign-own-shop", "%stock%", String.valueOf(stock));
                } else if (this.plugin.extras().battleItems().onlyAuction(shop.item())) {
                    this.send(player, "bi-only-auction");
                } else if (right && shop.buy() != null) {
                    this.tradeBuy(player, block, shop);
                } else if (!right && shop.sell() != null) {
                    this.tradeSell(player, block, shop);
                } else {
                    this.send(player, right ? "sign-no-buy" : "sign-no-sell");
                }
            }
        }
    }

    /** Одинаковые предметы; метка поиска дюпа не мешает. / The same items; the dupe-watch mark doesn't matter. */
    private static boolean same(ItemStack stack, ItemStack item) {
        return stack.isSimilar(item) || stack.getType() == item.getType() && DupeWatch.clean(stack.clone()).isSimilar(DupeWatch.clean(item.clone()));
    }

    static int count(Inventory inventory, ItemStack item) {
        int total = 0;
        for (ItemStack stack : inventory.getStorageContents()) {
            if (stack != null && same(stack, item)) {
                total += stack.getAmount();
            }
        }
        return total;
    }

    private static void remove(Inventory inventory, ItemStack item, int amount) {
        int left = amount;
        ItemStack[] contents = inventory.getStorageContents();
        for (int i = 0; i < contents.length && left > 0; i++) {
            ItemStack stack = contents[i];
            if (stack != null && same(stack, item)) {
                int take = Math.min(left, stack.getAmount());
                stack.setAmount(stack.getAmount() - take);
                contents[i] = stack.getAmount() <= 0 ? null : stack;
                left -= take;
            }
        }
        inventory.setStorageContents(contents);
    }

    private static boolean fits(Inventory inventory, ItemStack item, int amount) {
        int space = 0;
        int max = item.getMaxStackSize();
        for (ItemStack stack : inventory.getStorageContents()) {
            if (stack == null || stack.getType().isAir()) {
                space += max;
            } else if (stack.isSimilar(item)) {
                space += Math.max(0, max - stack.getAmount());
            }
            if (space >= amount) {
                return true;
            }
        }
        return space >= amount;
    }

    private static ItemStack[] stacks(ItemStack item, int amount) {
        int max = Math.max(1, item.getMaxStackSize());
        int count = (amount + max - 1) / max;
        ItemStack[] result = new ItemStack[count];
        for (int i = 0; i < count; i++) {
            ItemStack stack = item.clone();
            stack.setAmount(Math.min(max, amount - i * max));
            result[i] = stack;
        }
        return result;
    }

    private void giveItems(Player player, ItemStack item, int amount) {
        this.plugin.extras().dupeWatch().explain(player.getUniqueId(), item, amount);
        for (ItemStack rest : player.getInventory().addItem(stacks(item, amount)).values()) {
            player.getWorld().dropItemNaturally(player.getLocation(), rest);
        }
    }

    private String label(Shop shop) {
        return shop.amount() + " × " + itemName(shop.item());
    }

    /** [Buy]: игрок платит серверу и получает предметы. / [Buy]: the player pays the server and gets the items. */
    private void serverBuy(Player player, Shop shop) {
        Currency currency = shop.currency();
        BigDecimal price = shop.buy();
        String group = this.group(player.getUniqueId());
        this.plugin.tasks().async(() -> {
            EconomyResult result = this.accounts().withdraw(player.getUniqueId(), currency, group, price, TxType.SIGN_BUY, player.getName(), null,
                    "sign buy " + this.label(shop));
            if (!result.success()) {
                com.igrobar.ibeconomy.command.Messages.result(this.plugin, player, result, currency);
                return;
            }
            this.plugin.tasks().player(player, () -> {
                this.giveItems(player, shop.item(), shop.amount());
                this.send(player, "sign-bought", "%item%", this.label(shop), "%price%", currency.format(price), "%balance%", currency.format(result.balance()));
            });
        });
    }

    /** [Sell]: игрок сдаёт предметы серверу и получает деньги. / [Sell]: the player hands items to the server for money. */
    private void serverSell(Player player, Shop shop) {
        Currency currency = shop.currency();
        BigDecimal price = shop.sell();
        if (count(player.getInventory(), shop.item()) < shop.amount()) {
            this.send(player, "sign-no-items", "%item%", this.label(shop));
            return;
        }
        String group = this.group(player.getUniqueId());
        if (this.plugin.noIncome(player, currency, currency.storageGroup(group))) {
            return; // no-income-maps (хаб) / the hub
        }
        remove(player.getInventory(), shop.item(), shop.amount());
        this.plugin.tasks().async(() -> {
            EconomyResult result = this.accounts().deposit(player.getUniqueId(), currency, group, price, TxType.SIGN_SELL, player.getName(), null,
                    "sign sell " + this.label(shop));
            this.plugin.tasks().player(player, () -> {
                if (!result.success()) {
                    this.giveItems(player, shop.item(), shop.amount()); // вернуть предметы / give the items back
                    com.igrobar.ibeconomy.command.Messages.result(this.plugin, player, result, currency);
                    return;
                }
                this.send(player, "sign-sold", "%item%", this.label(shop), "%price%", currency.format(price), "%balance%", currency.format(result.balance()));
            });
        });
    }

    private static String key(Block block) {
        return block.getWorld().getName() + ":" + block.getX() + ":" + block.getY() + ":" + block.getZ();
    }

    /** [Trade] ПКМ: покупатель платит владельцу, предметы из сундука. / [Trade] right click: buy from the chest. */
    private void tradeBuy(Player player, Block signBlock, Shop shop) {
        Container container = this.container(signBlock);
        if (container == null) {
            this.send(player, "sign-no-container");
            return;
        }
        if (count(container.getInventory(), shop.item()) < shop.amount()) {
            this.send(player, "sign-out-of-stock");
            return;
        }
        if (!fits(player.getInventory(), shop.item(), shop.amount())) {
            this.send(player, "sign-inventory-full");
            return;
        }
        String lock = key(signBlock);
        if (!this.busy.add(lock)) {
            return;
        }
        Currency currency = shop.currency();
        BigDecimal price = shop.buy();
        String group = this.group(player.getUniqueId());
        this.plugin.tasks().async(() -> {
            EconomyResult result = this.accounts().transfer(player.getUniqueId(), shop.owner(), currency, group, group, price, BigDecimal.ZERO,
                    "sign trade " + player.getName() + " buys " + this.label(shop));
            this.plugin.tasks().player(player, () -> {
                try {
                    if (!result.success()) {
                        com.igrobar.ibeconomy.command.Messages.result(this.plugin, player, result, currency);
                        return;
                    }
                    Container now = this.container(signBlock);
                    if (now == null || count(now.getInventory(), shop.item()) < shop.amount()) {
                        // товар закончился за это время — вернуть деньги / stock ran out meanwhile — refund
                        this.plugin.tasks().async(() -> this.accounts().transfer(shop.owner(), player.getUniqueId(), currency, group, group, price,
                                BigDecimal.ZERO, "sign trade refund " + player.getName()));
                        this.send(player, "sign-out-of-stock");
                        return;
                    }
                    remove(now.getInventory(), shop.item(), shop.amount());
                    this.giveItems(player, shop.item(), shop.amount());
                    this.send(player, "sign-bought", "%item%", this.label(shop), "%price%", currency.format(price), "%balance%", currency.format(result.balance()));
                    this.tell(shop.owner(), "sign-owner-sold", "%player%", player.getName(), "%item%", this.label(shop), "%price%", currency.format(price));
                } finally {
                    this.busy.remove(lock);
                }
            });
        });
    }

    /** [Trade] ЛКМ: игрок продаёт владельцу, предметы в сундук. / [Trade] left click: sell into the chest. */
    private void tradeSell(Player player, Block signBlock, Shop shop) {
        Container container = this.container(signBlock);
        if (container == null) {
            this.send(player, "sign-no-container");
            return;
        }
        if (count(player.getInventory(), shop.item()) < shop.amount()) {
            this.send(player, "sign-no-items", "%item%", this.label(shop));
            return;
        }
        if (!fits(container.getInventory(), shop.item(), shop.amount())) {
            this.send(player, "sign-chest-full");
            return;
        }
        String lock = key(signBlock);
        if (!this.busy.add(lock)) {
            return;
        }
        Currency currency = shop.currency();
        BigDecimal price = shop.sell();
        String group = this.group(player.getUniqueId());
        if (this.plugin.noIncome(player, currency, currency.storageGroup(group))) {
            this.busy.remove(lock);
            return; // no-income-maps (хаб) / the hub
        }
        remove(player.getInventory(), shop.item(), shop.amount());
        this.plugin.tasks().async(() -> {
            EconomyResult result = this.accounts().transfer(shop.owner(), player.getUniqueId(), currency, group, group, price, BigDecimal.ZERO,
                    "sign trade " + player.getName() + " sells " + this.label(shop));
            this.plugin.tasks().player(player, () -> {
                try {
                    if (!result.success()) {
                        this.giveItems(player, shop.item(), shop.amount());
                        this.send(player, "sign-owner-poor");
                        return;
                    }
                    Container now = this.container(signBlock);
                    if (now == null) {
                        this.giveItems(player, shop.item(), shop.amount());
                        return;
                    }
                    for (ItemStack rest : now.getInventory().addItem(stacks(shop.item(), shop.amount())).values()) {
                        signBlock.getWorld().dropItemNaturally(signBlock.getLocation(), rest);
                    }
                    BigDecimal balance = this.accounts().balance(player.getUniqueId(), currency, group);
                    this.send(player, "sign-sold", "%item%", this.label(shop), "%price%", currency.format(price), "%balance%", currency.format(balance));
                    this.tell(shop.owner(), "sign-owner-bought", "%player%", player.getName(), "%item%", this.label(shop), "%price%", currency.format(price));
                } finally {
                    this.busy.remove(lock);
                }
            });
        });
    }

    // ------------------------------------------------------------------ protection

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        Player player = event.getPlayer();
        UUID owner = null;
        if (Tag.ALL_SIGNS.isTagged(block.getType())) {
            Shop shop = this.shop(block);
            if (shop == null) {
                return;
            }
            if (shop.owner() == null) {
                if (!player.hasPermission("ibeconomy.sign.create." + shop.type()) && !player.hasPermission("ibeconomy.sign.admin")) {
                    event.setCancelled(true);
                } else {
                    this.plugin.extras().playerShops().unregister(block);
                }
                return;
            }
            owner = shop.owner();
        } else if (block.getState() instanceof Container) {
            owner = this.containerOwner(block);
        }
        if (owner != null && !owner.equals(player.getUniqueId()) && !player.hasPermission("ibeconomy.sign.admin")) {
            event.setCancelled(true);
            this.send(player, "sign-not-yours");
            return;
        }
        if (Tag.ALL_SIGNS.isTagged(block.getType())) {
            this.plugin.extras().playerShops().unregister(block);
        }
    }

    private boolean protectedBlock(Block block) {
        if (Tag.ALL_SIGNS.isTagged(block.getType())) {
            return this.shop(block) != null;
        }
        return this.containerOwner(block) != null;
    }

    private void explode(List<Block> blocks) {
        if (!this.enabled) {
            return;
        }
        Iterator<Block> iterator = blocks.iterator();
        while (iterator.hasNext()) {
            Block block = iterator.next();
            Material type = block.getType();
            if ((Tag.ALL_SIGNS.isTagged(type) || type == Material.CHEST || type == Material.TRAPPED_CHEST || type == Material.BARREL) && this.protectedBlock(block)) {
                iterator.remove();
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onEntityExplode(EntityExplodeEvent event) {
        this.explode(event.blockList());
    }

    @EventHandler(ignoreCancelled = true)
    public void onBlockExplode(BlockExplodeEvent event) {
        this.explode(event.blockList());
    }

    /** Воронки не вытягивают товар из сундука магазина. / Hoppers can't pull goods out of a shop chest. */
    @EventHandler(ignoreCancelled = true)
    public void onHopper(InventoryMoveItemEvent event) {
        if (!this.enabled) {
            return;
        }
        Object holder = event.getSource().getHolder();
        Block block = holder instanceof BlockState state ? state.getBlock()
                : holder instanceof org.bukkit.block.DoubleChest pair && pair.getLeftSide() instanceof org.bukkit.block.Chest left ? left.getBlock() : null;
        if (block == null) {
            return;
        }
        Material type = block.getType();
        if ((type == Material.CHEST || type == Material.TRAPPED_CHEST || type == Material.BARREL) && this.containerOwner(block) != null) {
            event.setCancelled(true);
        }
    }

    /** Имя владельца для сообщений. / Owner name for messages. */
    static String name(UUID uuid) {
        OfflinePlayer player = Bukkit.getOfflinePlayer(uuid);
        return player.getName() == null ? uuid.toString().substring(0, 8) : player.getName();
    }
}

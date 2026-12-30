package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.Container;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Display;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * 1.5.0: витрина магазинов-табличек [Trade]: товар парит над сундуком, /findshop ищет, где купить или продать, /myshops — свои
 * магазины и остатки. Сами магазины по-прежнему таблички ({@link Signs}); здесь — их список (shops.yml) и показ.
 * 1.5.0: a showcase for [Trade] sign shops: the item floats above the chest, /findshop finds where to buy or sell, /myshops lists
 * your shops and stock. The shops are still signs ({@link Signs}); this class keeps their list (shops.yml) and shows them.
 */
public final class PlayerShops extends Feature {
    /** Магазин в списке. / A listed shop. */
    static final class Entry {
        String world;
        int x;
        int y;
        int z;
        /** null — серверная табличка [Buy] / [Sell]. / null — a server [Buy] / [Sell] sign. */
        UUID owner;
        String ownerName;
        ItemStack item;
        int amount;
        BigDecimal buy;
        BigDecimal sell;
        String currency;
        volatile int stock;
        /** Блок сундука. / The chest block. */
        volatile Location chest;

        boolean server() {
            return this.owner == null;
        }

        /** Есть что продать (у сервера товар не кончается). / Has something to sell (the server never runs out). */
        boolean stocked() {
            return this.server() || this.stock >= this.amount;
        }

        String key() {
            return this.world + ":" + this.x + ":" + this.y + ":" + this.z;
        }
    }

    /** Парящий товар над сундуком. / The floating item above a chest. */
    private static final class Showcase {
        ItemDisplay item;
        TextDisplay text;
        Location at;
        int turn;
    }

    private final Map<String, Entry> shops = new ConcurrentHashMap<>();
    private final Map<String, Showcase> showcases = new ConcurrentHashMap<>();
    private final Map<UUID, Long> teleports = new ConcurrentHashMap<>();
    private Tasks.Handle timer;
    private boolean loaded;
    private volatile boolean changed;
    private volatile int pass;

    public PlayerShops(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "player-shops";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    private File file() {
        return this.plugin.file("shops.yml");
    }

    @Override
    protected void reloaded() {
        if (!this.loaded) {
            this.loaded = true;
            for (Map<?, ?> row : YamlConfiguration.loadConfiguration(this.file()).getMapList("shops")) {
                try {
                    Entry entry = new Entry();
                    String[] at = String.valueOf(row.get("at")).split(":");
                    entry.world = String.join(":", java.util.Arrays.copyOf(at, at.length - 3));
                    entry.x = Integer.parseInt(at[at.length - 3]);
                    entry.y = Integer.parseInt(at[at.length - 2]);
                    entry.z = Integer.parseInt(at[at.length - 1]);
                    entry.owner = row.get("owner") == null ? null : UUID.fromString(String.valueOf(row.get("owner")));
                    entry.ownerName = row.get("name") == null ? "" : String.valueOf(row.get("name"));
                    entry.item = Signs.decode(String.valueOf(row.get("item")));
                    entry.amount = Integer.parseInt(String.valueOf(row.get("amount")));
                    entry.buy = row.get("buy") == null ? null : new BigDecimal(String.valueOf(row.get("buy")));
                    entry.sell = row.get("sell") == null ? null : new BigDecimal(String.valueOf(row.get("sell")));
                    entry.currency = String.valueOf(row.get("currency"));
                    entry.stock = Integer.parseInt(String.valueOf(row.get("stock")));
                    if (entry.item != null) {
                        this.shops.put(entry.key(), entry);
                    }
                } catch (RuntimeException exception) {
                    this.plugin.getLogger().warning("shops.yml: bad shop " + row.get("at"));
                }
            }
        }
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        this.clear();
        if (this.enabled) {
            long period = Math.max(1, this.config.getLong("showcase.update-seconds", 4)) * 20L;
            this.timer = this.plugin.tasks().globalTimer(this::tick, 60L, period);
        }
    }

    private void clear() {
        for (Showcase showcase : this.showcases.values()) {
            if (this.plugin.isEnabled()) {
                this.plugin.tasks().location(showcase.at, () -> remove(showcase));
            } else {
                remove(showcase);
            }
        }
        this.showcases.clear();
    }

    private static void remove(Showcase showcase) {
        try {
            if (showcase.item != null) {
                showcase.item.remove();
            }
            if (showcase.text != null) {
                showcase.text.remove();
            }
        } catch (RuntimeException ignored) {
            // при выключении Folia / on Folia shutdown
        }
    }

    public void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        this.clear();
        if (this.changed) {
            this.save();
        }
    }

    private void save() {
        this.changed = false;
        List<Map<String, Object>> rows = new ArrayList<>();
        for (Entry entry : this.shops.values()) {
            Map<String, Object> row = new java.util.LinkedHashMap<>();
            row.put("at", entry.key());
            if (!entry.server()) {
                row.put("owner", entry.owner.toString());
                row.put("name", entry.ownerName);
            }
            row.put("item", Signs.encode(entry.item));
            row.put("amount", entry.amount);
            if (entry.buy != null) {
                row.put("buy", entry.buy.toPlainString());
            }
            if (entry.sell != null) {
                row.put("sell", entry.sell.toPlainString());
            }
            row.put("currency", entry.currency);
            row.put("stock", entry.stock);
            rows.add(row);
        }
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("shops", rows);
        DataFile.save(this.plugin, this.file(), yaml.saveToString());
    }

    @Override
    public void minute() {
        if (this.changed) {
            this.save();
        }
    }

    // ------------------------------------------------------------------ registry

    /** Записать или обновить магазин по табличке (в потоке блока). / Add or refresh a shop by its sign (on the block's thread). */
    void register(Block sign) {
        Signs signs = this.plugin.extras().signs();
        Signs.Shop shop = signs.shop(sign);
        String key = sign.getWorld().getName() + ":" + sign.getX() + ":" + sign.getY() + ":" + sign.getZ();
        Container container = shop == null || shop.owner() == null ? null : signs.container(sign);
        // 1.5.0: серверные [Buy] и [Sell] — без сундука и хозяина / server [Buy] and [Sell] signs have no chest and no owner
        boolean server = shop != null && shop.owner() == null && (shop.type().equals("buy") || shop.type().equals("sell"));
        if (container == null && !server) {
            if (this.shops.remove(key) != null) {
                this.changed = true;
            }
            return;
        }
        Entry entry = new Entry();
        entry.world = sign.getWorld().getName();
        entry.x = sign.getX();
        entry.y = sign.getY();
        entry.z = sign.getZ();
        entry.owner = shop.owner();
        entry.item = shop.item();
        entry.amount = shop.amount();
        entry.buy = shop.buy();
        entry.sell = shop.sell();
        entry.currency = shop.currency().id();
        entry.stock = server ? 0 : Signs.count(container.getInventory(), shop.item());
        entry.chest = server ? null : container.getLocation();
        Entry known = this.shops.get(key);
        entry.ownerName = server ? "" : known != null && entry.owner.equals(known.owner) ? known.ownerName : Signs.name(shop.owner());
        Entry old = this.shops.put(key, entry);
        if (old == null || old.stock != entry.stock || !java.util.Objects.equals(old.buy, entry.buy) || !java.util.Objects.equals(old.sell, entry.sell)) {
            this.changed = true;
        }
    }

    void unregister(Block sign) {
        if (this.shops.remove(sign.getWorld().getName() + ":" + sign.getX() + ":" + sign.getY() + ":" + sign.getZ()) != null) {
            this.changed = true;
        }
    }

    // ------------------------------------------------------------------ showcase

    private void tick() {
        this.pass++;
        Map<String, List<Entry>> chests = new HashMap<>();
        for (Entry entry : this.shops.values()) {
            World world = Bukkit.getWorld(entry.world);
            if (world == null || !world.isChunkLoaded(entry.x >> 4, entry.z >> 4)) {
                continue;
            }
            Location at = new Location(world, entry.x, entry.y, entry.z);
            if (entry.server()) {
                // без витрины; изредка проверить, что табличка ещё стоит / no showcase; now and then check that the sign is still there
                if ((this.pass + Math.floorMod(entry.x, 30)) % 30 == 0) {
                    this.plugin.tasks().location(at, () -> this.register(at.getBlock()));
                }
                continue;
            }
            Location chest = entry.chest;
            if (chest == null) {
                this.plugin.tasks().location(at, () -> this.register(at.getBlock())); // первый раз после запуска / the first time after a start
                continue;
            }
            chests.computeIfAbsent(chest.getBlockX() + ":" + chest.getBlockY() + ":" + chest.getBlockZ() + ":" + entry.world, k -> new ArrayList<>()).add(entry);
        }
        for (String key : new ArrayList<>(this.showcases.keySet())) {
            if (!chests.containsKey(key)) {
                Showcase showcase = this.showcases.remove(key);
                this.plugin.tasks().location(showcase.at, () -> remove(showcase));
            }
        }
        for (Map.Entry<String, List<Entry>> chest : chests.entrySet()) {
            List<Entry> list = chest.getValue();
            Location at = list.get(0).chest;
            this.plugin.tasks().location(at, () -> this.update(chest.getKey(), at, list));
        }
    }

    /** В потоке блока: проверить таблички, остаток и обновить витрину. / On the block's thread: check signs, stock and the showcase. */
    private void update(String key, Location chest, List<Entry> list) {
        List<Entry> alive = new ArrayList<>();
        for (Entry entry : list) {
            // табличка и остаток перечитываются реже, чем крутится витрина / the sign and stock are re-read less often than the showcase turns
            if ((this.pass + Math.floorMod(entry.x, 5)) % 5 == 0) {
                this.register(new Location(chest.getWorld(), entry.x, entry.y, entry.z).getBlock());
            }
            Entry fresh = this.shops.get(entry.key());
            if (fresh != null && (fresh.stock >= fresh.amount || fresh.buy == null || !this.config.getBoolean("showcase.hide-empty", true))) {
                alive.add(fresh);
            }
        }
        boolean off = !this.enabled || !this.config.getBoolean("showcase.enabled", true) || alive.isEmpty()
                || this.onMap(this.list("showcase.disabled-maps"), this.plugin.service().groups().groupOf(chest.getWorld().getName()));
        if (off) {
            Showcase old = this.showcases.remove(key);
            if (old != null) {
                remove(old);
            }
            return;
        }
        Showcase showcase = this.showcases.computeIfAbsent(key, k -> new Showcase());
        alive.sort(Comparator.comparing(Entry::key));
        Entry shown = alive.get(showcase.turn++ % alive.size()); // несколько табличек на сундуке — по очереди / several signs take turns
        double height = this.config.getDouble("showcase.height", 1.35);
        if (!chest.getBlock().getRelative(0, 1, 0).getType().isAir()) {
            height += 1; // на крышке стоит табличка или блок — товар парит над ними / a sign or block on the lid — float above it
        }
        Location at = chest.clone().add(0.5, height, 0.5);
        if (showcase.at != null && showcase.at.distanceSquared(at) > 0.001) {
            remove(showcase); // табличку переставили — показать на новой высоте / the sign moved — show at the new height
            showcase.item = null;
            showcase.text = null;
        }
        showcase.at = at;
        ItemStack icon = shown.item.clone();
        icon.setAmount(1);
        try {
            if (showcase.item == null || !showcase.item.isValid()) {
                showcase.item = chest.getWorld().spawn(at, ItemDisplay.class, spawned -> {
                    spawned.setPersistent(false);
                    spawned.setBillboard(Display.Billboard.VERTICAL);
                    spawned.setItemStack(icon);
                    spawned.setViewRange((float) Math.max(0.1, this.config.getDouble("showcase.view-range", 0.4)));
                });
                DisplayUtil.transform(showcase.item, 0f, 0f, (float) this.config.getDouble("showcase.scale", 0.5));
            } else if (!icon.equals(showcase.item.getItemStack())) {
                showcase.item.setItemStack(icon);
            }
            if (this.config.getBoolean("showcase.text", true)) {
                String text = this.label(shown);
                HoloCare.heal(showcase.text, "showcase:" + at.getWorld().getName() + at.getBlockX() + "," + at.getBlockY() + "," + at.getBlockZ());
                if (showcase.text == null || !showcase.text.isValid()) {
                    showcase.text = chest.getWorld().spawn(at.clone().add(0, 0.4, 0), TextDisplay.class, spawned -> {
                        spawned.setPersistent(false);
                        spawned.setBillboard(Display.Billboard.CENTER);
                        spawned.setText(text);
                        spawned.setViewRange((float) Math.max(0.1, this.config.getDouble("showcase.view-range", 0.4)));
                    });
                    DisplayUtil.transform(showcase.text, 0f, 0f, 0.6f);
                } else if (!text.equals(showcase.text.getText())) {
                    showcase.text.setText(text);
                }
            }
        } catch (RuntimeException | LinkageError exception) {
            this.plugin.getLogger().fine("showcase: " + exception.getMessage()); // ядро без дисплеев / a core without displays
        }
    }

    private String label(Entry entry) {
        var currency = this.currency(entry.currency);
        StringBuilder text = new StringBuilder("&f").append(entry.amount).append(" × ").append(Signs.itemName(entry.item)).append("\n");
        if (entry.buy != null) {
            text.append("&a▲ ").append(Text.strip(currency.formatShort(entry.buy)));
        }
        if (entry.sell != null) {
            text.append(entry.buy == null ? "" : "  ").append("&6▼ ").append(Text.strip(currency.formatShort(entry.sell)));
        }
        return Text.color(text.toString());
    }

    // ------------------------------------------------------------------ menus

    void find(Player player, String search, int page) {
        String group = this.group(player.getUniqueId());
        String wanted = search.toLowerCase(Locale.ROOT).replace('_', ' ').trim();
        List<Entry> list = new ArrayList<>();
        boolean server = this.config.getBoolean("server-signs", true);
        for (Entry entry : this.shops.values()) {
            if ((server || !entry.server()) && this.plugin.service().groups().groupOf(entry.world).equalsIgnoreCase(group) && (wanted.isEmpty()
                    || (entry.item.getType().name().replace('_', ' ') + " " + Signs.itemName(entry.item) + " " + entry.ownerName).toLowerCase(Locale.ROOT).contains(wanted))) {
                list.add(entry);
            }
        }
        // сначала магазины с товаром, затем дешевле за штуку / shops with stock first, then cheaper per item
        list.sort(Comparator.comparing((Entry e) -> e.buy != null && e.stocked() ? 0 : e.sell != null ? 1 : 2)
                .thenComparing(e -> e.buy == null ? Double.MAX_VALUE : e.buy.doubleValue() / e.amount));
        this.show(player, list, page, "shops-find-title", next -> this.find(player, search, next), search);
    }

    void mine(Player player, int page) {
        List<Entry> list = new ArrayList<>(this.shops.values().stream().filter(entry -> player.getUniqueId().equals(entry.owner)).toList());
        list.sort(Comparator.comparingInt((Entry e) -> e.stock));
        this.show(player, list, page, "shops-my-title", next -> this.mine(player, next), null);
    }

    private void show(Player player, List<Entry> list, int page, String title, java.util.function.IntConsumer open, String search) {
        int size = Auction.INNER.length;
        int pages = Math.max(1, (list.size() + size - 1) / size);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.plugin.lang().get(player, title));
        this.plugin.extras().auction().frame(menu, search == null ? Material.LIGHT_BLUE_STAINED_GLASS_PANE : Material.GREEN_STAINED_GLASS_PANE);
        boolean teleport = this.config.getBoolean("teleport.enabled", false) && player.hasPermission("ibeconomy.findshop.teleport");
        for (int i = 0; i < size && at * size + i < list.size(); i++) {
            Entry entry = list.get(at * size + i);
            ItemStack icon = entry.item.clone();
            icon.setAmount(Math.max(1, Math.min(icon.getMaxStackSize(), entry.amount)));
            ItemMeta meta = icon.getItemMeta();
            if (meta != null) {
                var currency = this.currency(entry.currency);
                List<String> lore = meta.hasLore() && meta.getLore() != null ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
                lore.add(entry.server() ? this.plugin.lang().get(player, "shops-lore-server") : this.plugin.lang().get(player, "ah-lore-seller", "%player%", entry.ownerName));
                if (entry.buy != null) {
                    lore.add(this.plugin.lang().get(player, "shops-lore-buy", "%amount%", String.valueOf(entry.amount), "%price%", currency.format(entry.buy)));
                }
                if (entry.sell != null) {
                    lore.add(this.plugin.lang().get(player, "shops-lore-sell", "%amount%", String.valueOf(entry.amount), "%price%", currency.format(entry.sell)));
                }
                if (!entry.server()) {
                    lore.add(this.plugin.lang().get(player, entry.stocked() ? "shops-lore-stock" : "shops-lore-empty", "%stock%", String.valueOf(entry.stock)));
                }
                if (search == null || this.config.getBoolean("show-coordinates", true)) {
                    boolean here = player.getWorld().getName().equals(entry.world);
                    double distance = here ? player.getLocation().distance(new Location(player.getWorld(), entry.x, entry.y, entry.z)) : 0;
                    lore.add(this.plugin.lang().get(player, "shops-lore-where", "%world%", entry.world, "%x%", String.valueOf(entry.x),
                            "%y%", String.valueOf(entry.y), "%z%", String.valueOf(entry.z), "%distance%", here ? String.valueOf(Math.round(distance)) : "?"));
                }
                if (teleport) {
                    lore.add(this.plugin.lang().get(player, "shops-lore-teleport"));
                }
                meta.setLore(lore);
                icon.setItemMeta(meta);
            }
            menu.set(Auction.INNER[i], icon, teleport ? click -> this.teleport(click.player(), entry) : null);
        }
        if (list.isEmpty()) {
            menu.set(22, Menu.item(Material.OAK_SIGN, this.plugin.lang().get(player, "shops-empty"),
                    List.of(this.plugin.lang().get(player, "shops-help").split("\n"))), null);
        }
        menu.set(0, Menu.item(Material.KNOWLEDGE_BOOK, this.plugin.lang().get(player, "ah-help-title"),
                List.of(this.plugin.lang().get(player, "shops-help").split("\n"))), null);
        menu.set(4, Menu.item(Material.SPYGLASS, this.plugin.lang().get(player, "ah-search"),
                List.of(this.plugin.lang().get(player, "ah-search-lore", "%search%", search == null || search.isEmpty() ? "-" : search).split("\n"))), click -> {
            if (click.right()) {
                this.find(click.player(), "", 0);
                return;
            }
            click.player().closeInventory();
            this.plugin.extras().chatInput().ask(click.player(), "ah-search-ask", text -> this.find(click.player(), text, 0));
        });
        menu.set(47, Menu.head(player.getUniqueId(), this.plugin.lang().get(player, search == null ? "shops-all" : "shops-my"), List.of()), click -> {
            if (search == null) {
                this.find(click.player(), "", 0);
            } else {
                this.mine(click.player(), 0);
            }
        });
        menu.set(8, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        Paging.buttons(this.plugin, player, menu, at, pages, open);
        menu.open(player);
    }

    /** Телепорт к магазину: перед табличкой, если там есть где встать. / Teleport to a shop: in front of the sign when there is room. */
    private void teleport(Player player, Entry entry) {
        if (this.plugin.extras().combat().stop(player)) {
            return;
        }
        World world = Bukkit.getWorld(entry.world);
        long wait = Math.max(0, this.config.getLong("teleport.cooldown-seconds", 60)) * 1000L;
        long now = System.currentTimeMillis();
        long last = this.teleports.getOrDefault(player.getUniqueId(), 0L);
        if (world == null || !this.plugin.service().groups().groupOf(entry.world).equalsIgnoreCase(this.group(player.getUniqueId()))) {
            return;
        }
        if (now - last < wait) {
            this.send(player, "shops-tp-wait", "%time%", String.valueOf((last + wait - now) / 1000 + 1));
            return;
        }
        Location sign = new Location(world, entry.x, entry.y, entry.z);
        player.closeInventory();
        this.plugin.tasks().location(sign, () -> {
            Location target = null;
            for (int[] d : new int[][] {{0, 0}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}, {2, 0}, {-2, 0}, {0, 2}, {0, -2}}) {
                for (int dy = 0; dy >= -2 && target == null; dy--) {
                    Block feet = world.getBlockAt(entry.x + d[0], entry.y + dy, entry.z + d[1]);
                    Block below = feet.getRelative(0, -1, 0);
                    if (feet.isPassable() && !feet.isLiquid() && feet.getRelative(0, 1, 0).isPassable() && below.getType().isSolid()
                            && below.getType() != Material.MAGMA_BLOCK && below.getType() != Material.CACTUS && below.getType() != Material.CAMPFIRE
                            && feet.getType() != Material.FIRE && feet.getType() != Material.SOUL_FIRE) {
                        target = feet.getLocation().add(0.5, 0, 0.5);
                    }
                }
            }
            if (target == null) {
                this.send(player, "shops-tp-unsafe");
                return;
            }
            Location spot = target;
            spot.setDirection(sign.clone().add(0.5, 0, 0.5).toVector().subtract(spot.toVector()).setY(-0.3));
            this.teleports.put(player.getUniqueId(), now);
            this.plugin.tasks().player(player, () -> Actions.teleport(player, spot.clone().subtract(0.5, 0, 0.5)));
        });
    }

    // ------------------------------------------------------------------ commands and placeholders

    @Override
    public List<BaseCommand> commands() {
        PlayerShops shops = this;
        String mine = this.config.getString("my-command", "myshops");
        List<BaseCommand> list = new ArrayList<>();
        list.add(new BaseCommand(this.plugin, this.commandName("findshop"), this.commandAliases(List.of()), "ibeconomy.findshop") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    String text = String.join(" ", args);
                    shops.find(player, text.equalsIgnoreCase("hand") ? player.getInventory().getItemInMainHand().getType().name() : text, 0);
                } else {
                    this.send(sender, "players-only");
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? new ArrayList<>(shops.shops.values().stream().map(e -> e.item.getType().name().toLowerCase(Locale.ROOT)).distinct().toList())
                        : List.of();
            }
        });
        if (mine != null && !mine.isBlank()) {
            list.add(new BaseCommand(this.plugin, mine.trim().toLowerCase(Locale.ROOT), List.of(), "ibeconomy.findshop") {
                @Override
                protected void run(CommandSender sender, String label, String[] args) {
                    if (sender instanceof Player player) {
                        shops.mine(player, 0);
                    } else {
                        this.send(sender, "players-only");
                    }
                }
            });
        }
        return list;
    }

    /** %ibeco_shops_mine%, %ibeco_shops_empty%, %ibeco_shops_total%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        UUID uuid = player == null ? null : player.getUniqueId();
        return switch (params) {
            case "shops_mine" -> String.valueOf(this.shops.values().stream().filter(e -> uuid != null && uuid.equals(e.owner)).count());
            case "shops_empty" -> String.valueOf(this.shops.values().stream().filter(e -> uuid != null && uuid.equals(e.owner) && e.buy != null && e.stock < e.amount).count());
            case "shops_total" -> String.valueOf(this.shops.values().stream().filter(e -> !e.server()).count());
            default -> null;
        };
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.BundleMeta;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * 1.5.8: перенос вещей и денег с одной Анархии на другую за рубины (game/item-transfer.yml). Вещи уходят из инвентаря в почту нужной карты,
 * поэтому инвентари карт (Multiverse-Inventories) не трогаются, а в сети серверов вещь получает ровно один сервер.
 * 1.5.8: moving items and money from one Anarchy to another for rubies (game/item-transfer.yml). Items go from the inventory into the mail of the
 * wanted map, so the maps' inventories (Multiverse-Inventories) are not touched, and in a network exactly one server hands an item out.
 */
public final class ItemTransfer extends Feature implements Listener {
    static final String FILE = "item-transfer.yml";
    static final String REASON = "ah-reason-moved";
    private static final int CELLS = 45;
    private static final int BACK = 45;
    private static final int ALL = 47;
    private static final int PAY = 49;
    private static final int MONEY = 51;
    private static final int INFO = 53;
    private static final long SURE = 8_000L;
    /** Свои вещи плагина, которые живут только на своей карте. / The plugin's own items that belong to their map. */
    private static final List<String> OWN = List.of("note_id", "coin", "privat_type", "menu_item", "mine_wand");

    /** Карта списка. / A map of the list. */
    record Target(String id, String group, boolean on, BigDecimal price, String name, Material icon, LocalDate opened) {
    }

    static final class Window implements InventoryHolder {
        private Inventory inventory;
        private String from;
        private String to;
        private int cells;
        /** Сколько процентов денег карты взять с собой. / The percent of the map's money to take along. */
        private int percent;
        private BigDecimal money = BigDecimal.ZERO;
        private long armed;
        /** Сколько переносов уже было сегодня. / How many moves there were today. */
        private int used;
        private boolean closed;
        private boolean queued;

        @Override
        public Inventory getInventory() {
            return this.inventory;
        }
    }

    private final Map<UUID, Window> open = new ConcurrentHashMap<>();
    private final Map<UUID, Long> fights = new ConcurrentHashMap<>();
    private volatile List<Target> targets = List.of();

    public ItemTransfer(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "item-transfer";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void reloaded() {
        List<Target> all = new ArrayList<>();
        ConfigurationSection maps = this.config.getConfigurationSection("maps");
        for (String id : maps == null ? List.<String>of() : new ArrayList<>(maps.getKeys(false))) {
            ConfigurationSection one = maps.getConfigurationSection(id);
            String group = this.plugin.service().groups().resolve(id);
            LocalDate opened = null;
            try {
                opened = one == null || one.getString("opened", "").isBlank() ? null : LocalDate.parse(one.getString("opened").trim());
            } catch (java.time.format.DateTimeParseException bad) {
                this.plugin.getLogger().warning("game/" + FILE + ": maps." + id + ".opened — 2026-12-28");
            }
            all.add(new Target(id, group == null ? id.toLowerCase(Locale.ROOT) : group, one == null || one.getBoolean("enabled", true),
                    one != null && one.contains("price") ? this.money(one, "price", "50") : this.money("price", "50"), one == null ? "" : one.getString("name", ""),
                    Menu.material(one == null ? null : one.getString("icon"), null), opened));
        }
        this.targets = List.copyOf(all);
    }

    // ------------------------------------------------------------------ settings

    private Currency payCurrency() {
        String id = this.config.getString("currency", "");
        return id == null || id.isBlank() ? this.plugin.extras().donations().donationCurrency() : this.currency(id);
    }

    private Target target(String group) {
        return this.targets.stream().filter(one -> one.group().equalsIgnoreCase(group)).findFirst().orElse(null);
    }

    /** Работает ли здесь житель; список пуст — ставить его можно где угодно. / Whether the villager works here; an empty list — it may stand anywhere. */
    boolean listed(String group) {
        return this.targets.isEmpty() || this.source(group) != null;
    }

    /**
     * Откуда можно уносить вещи: любая карта списка и любая карта, где админ поставил жителя. Название карты ни на что не влияет.
     * Where items may be taken from: any listed map and any map where an admin has placed the villager. The map's name doesn't matter.
     */
    Target source(String group) {
        Target one = this.target(group);
        return one != null || group == null || !this.plugin.extras().traders().maps("moveitems").contains(group.toLowerCase(Locale.ROOT)) ? one : new Target(group, group, false, BigDecimal.ZERO, "", null, null);
    }

    /** Похоже ли имя на Анархию: только чтобы показать её в редакторе первой. / Whether the name looks like an Anarchy: only to show it first in the editor. */
    static boolean anarchy(String name) {
        String lower = name.toLowerCase(Locale.ROOT);
        return lower.contains("anarch") || lower.contains("анарх");
    }

    private String name(Target one, CommandSender viewer) {
        return one.name().isBlank() ? this.plugin.groupDisplayName(one.group(), viewer) : Text.color(one.name());
    }

    private Material icon(Target one) {
        return one.icon() != null && one.icon().isItem() ? one.icon() : this.plugin.extras().customMenus().mapIcon(MapPick.shortName(one.group()), Material.NETHERRACK);
    }

    /** До какого дня новая карта закрыта; null — открыта. / Until which day a new map is closed; null — open. */
    private LocalDate closedUntil(Target one) {
        int days = this.config.getInt("new-map-days", 0);
        LocalDate until = days <= 0 || one.opened() == null ? null : one.opened().plusDays(days);
        return until != null && LocalDate.now().isBefore(until) ? until : null;
    }

    private int perDay(Player player) {
        return player.hasPermission("ibeconomy.moveitems.unlimited") ? 0 : Math.max(0, this.config.getInt("per-day", 3));
    }

    private int usedToday(UUID uuid) {
        String raw = this.data(uuid, "moveitems_day");
        return raw != null && raw.startsWith(today() + ":") ? (int) number(raw.substring(raw.indexOf(':') + 1), 0) : 0;
    }

    private boolean fighting(Player player) {
        long wait = this.config.getInt("combat-seconds", 15) * 1000L - (System.currentTimeMillis() - this.fights.getOrDefault(player.getUniqueId(), 0L));
        if (wait <= 0) {
            return false;
        }
        this.send(player, "mv-combat", "%seconds%", String.valueOf(wait / 1000 + 1));
        return true;
    }

    /** Можно ли начать отсюда; null — нет, и игрок уже знает почему. / Whether one can start from here; null — no, and the player has been told why. */
    private Target start(Player player) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return null;
        }
        boolean admin = player.hasPermission("ibeconomy.admin");
        String here = this.group(player.getUniqueId());
        Target from = this.source(here);
        if (this.targets.stream().noneMatch(one -> one.on() && !one.group().equalsIgnoreCase(here))) { // хватит и одной карты, лишь бы не этой / one map is enough, just not this one
            this.send(player, "mv-no-maps");
            if (admin) {
                this.raw(player, "mv-no-maps-admin");
            }
            return null;
        }
        if (from == null) {
            java.util.Set<String> maps = new java.util.LinkedHashSet<>();
            for (String group : this.plugin.service().groups().names()) {
                Target one = this.source(group);
                if (one != null && this.target(group) == null) {
                    maps.add(Text.strip(this.name(one, player)));
                }
            }
            this.targets.forEach(one -> maps.add(Text.strip(this.name(one, player))));
            this.send(player, "mv-only-from", "%maps%", String.join(Text.color("&7, &f"), maps));
            if (admin) {
                this.raw(player, "mv-only-from-admin", "%map%", this.group(player.getUniqueId()));
            }
        }
        return from;
    }

    // ------------------------------------------------------------------ the list of Anarchies

    /** map — сразу окно этой карты. / map — that map's window at once. */
    void open(Player player, String map) {
        Target from = this.start(player);
        if (from == null) {
            return;
        }
        if (map != null && !map.isBlank()) {
            String group = MapPick.resolve(this.plugin, map.trim());
            Target to = this.target(group == null ? map.trim() : group);
            int limit = this.perDay(player);
            if (to != null && to != from && to.on() && this.closedUntil(to) == null && (limit == 0 || this.usedToday(player.getUniqueId()) < limit)) { // иначе список: там написано почему / otherwise the list: it says why
                this.window(player, from, to);
                return;
            }
        }
        this.list(player, 0);
    }

    private void list(Player player, int page) {
        Target from = this.start(player);
        if (from == null) {
            return;
        }
        List<Target> all = this.targets.stream().filter(one -> one.on() && one != from).toList();
        boolean small = all.size() <= 7;
        int at = small ? 0 : Editor.page(page, all.size());
        Menu menu = new Menu(small ? 4 : 6, this.plugin.lang().get(player, "mv-title"));
        if (!small) {
            this.plugin.extras().auction().frame(menu, Material.RED_STAINED_GLASS_PANE);
            menu.framed();
            Paging.buttons(this.plugin, player, menu, at, Editor.pages(all.size()), next -> this.list(player, next));
        }
        Currency currency = this.payCurrency();
        int limit = this.perDay(player);
        int left = limit == 0 ? 1 : Math.max(0, limit - this.usedToday(player.getUniqueId()));
        Look about = new Look(this.plugin, player).gap().text("mv-help").gap().text("mv-from", "%map%", this.name(from, player));
        if (limit > 0) {
            about.text("mv-left", "%left%", String.valueOf(left), "%limit%", String.valueOf(limit));
        }
        menu.set(4, about.on(Material.KNOWLEDGE_BOOK, this.plugin.lang().get(player, "mv-name")), null);
        for (int i = 0; i < (small ? all.size() : Auction.INNER.length) && at * Auction.INNER.length + i < all.size(); i++) {
            Target one = all.get(at * Auction.INNER.length + i);
            LocalDate closed = this.closedUntil(one);
            Look look = new Look(this.plugin, player).gap().text("mv-online", "%count%", String.valueOf(this.onlineOn(one.group())));
            if (one.price().signum() > 0) {
                look.price("look-price", currency, one.price());
            } else {
                look.text("mv-free");
            }
            if (closed != null) {
                look.click("mv-new-map", "%date%", date(closed));
            } else {
                look.click(left == 0 ? "mv-day-over" : "mv-click");
            }
            boolean grey = closed != null || left == 0;
            menu.set(small ? Windows.place(2, i, all.size()) : Auction.INNER[i], look.on(grey ? Material.GRAY_DYE : this.icon(one), this.name(one, player)),
                    grey ? null : click -> this.window(click.player(), from, one));
        }
        long waiting = this.waiting(player.getUniqueId(), from.group());
        if (waiting > 0) {
            menu.set(small ? 35 : 53, Menu.glow(new Look(this.plugin, player).gap().text("mv-waiting-lore", "%count%", String.valueOf(waiting)).click("look-open")
                    .on(Material.CHEST_MINECART, this.plugin.lang().get(player, "mv-waiting-name"))), click -> this.plugin.extras().auction().mailbox(click.player()));
        }
        menu.open(player);
    }

    private static String date(LocalDate day) {
        return String.format("%02d.%02d.%d", day.getDayOfMonth(), day.getMonthValue(), day.getYear());
    }

    /** Сколько перенесённых вещей ждёт на этой карте. / How many moved items wait on this map. */
    private long waiting(UUID uuid, String group) {
        return this.plugin.extras().auction().mailOf(uuid).stream().filter(one -> one.item != null && REASON.equals(one.reason) && group.equalsIgnoreCase(one.group)).count();
    }

    // ------------------------------------------------------------------ the window for items

    private void window(Player player, Target from, Target to) {
        if (this.blocked(player) || this.fighting(player)) {
            return;
        }
        Window before = this.open.remove(player.getUniqueId());
        if (before != null) {
            this.giveBack(player, before);
        }
        Window window = new Window();
        window.from = from.group();
        window.to = to.group();
        window.used = this.usedToday(player.getUniqueId());
        window.cells = Math.max(1, Math.min(CELLS, this.config.getInt("slots", CELLS)));
        window.inventory = Bukkit.createInventory(window, 54, Menu.fit(this.plugin.lang().get(player, "mv-window", "%map%", Text.strip(this.name(to, player)))));
        for (int slot = window.cells; slot < 54; slot++) {
            window.inventory.setItem(slot, Menu.item(slot < CELLS ? Material.GRAY_STAINED_GLASS_PANE : Material.BLACK_STAINED_GLASS_PANE, " ", List.of()));
        }
        window.inventory.setItem(BACK, new Look(this.plugin, player).gap().text("mv-back-lore").on(Material.ARROW, this.plugin.lang().get(player, "menu-back")));
        window.inventory.setItem(ALL, new Look(this.plugin, player).gap().text("mv-all-lore").click("mv-all-click").on(Material.HOPPER, this.plugin.lang().get(player, "mv-all")));
        this.refresh(player, window);
        player.openInventory(window.inventory);
        if (window(player.getOpenInventory().getTopInventory()) == window) {
            this.open.put(player.getUniqueId(), window); // после открытия: прошлое окно уже закрылось / after opening: the previous window has closed
        }
    }

    private List<ItemStack> items(Window window) {
        List<ItemStack> out = new ArrayList<>();
        for (int slot = 0; slot < window.cells; slot++) {
            ItemStack item = window.inventory.getItem(slot);
            if (item != null && item.getType() != Material.AIR) {
                out.add(item);
            }
        }
        return out;
    }

    private boolean moneyOn() {
        return this.config.getBoolean("money.enabled", true) && this.plugin.service().currencyManager().primary().perWorldGroup();
    }

    /** Сколько денег пойдёт с вещами: процент кошелька, но не больше предела. / How much money goes along: a percent of the wallet, up to the limit. */
    private BigDecimal share(Player player, Window window) {
        Currency currency = this.plugin.service().currencyManager().primary();
        BigDecimal wallet = this.accounts().balance(player.getUniqueId(), currency, currency.storageGroup(window.from));
        BigDecimal part = currency.scale(wallet.multiply(BigDecimal.valueOf(window.percent)).divide(BigDecimal.valueOf(100), 8, RoundingMode.DOWN));
        BigDecimal max = this.money("money.max", "0");
        return (max.signum() > 0 ? part.min(max) : part).max(BigDecimal.ZERO);
    }

    private void refresh(Player player, Window window) {
        Target to = this.target(window.to);
        if (to == null) {
            return;
        }
        int count = this.items(window).size();
        window.money = window.percent > 0 && this.moneyOn() ? this.share(player, window) : BigDecimal.ZERO;
        boolean any = count > 0 || window.money.signum() > 0;
        boolean sure = any && window.armed > System.currentTimeMillis();
        Currency currency = this.payCurrency();
        Look look = new Look(this.plugin, player).gap().text("mv-to", "%map%", this.name(to, player));
        if (any) {
            look.text("mv-count", "%count%", String.valueOf(count));
            if (window.money.signum() > 0) {
                look.text("mv-money-with", "%amount%", this.plugin.service().currencyManager().primary().format(window.money));
            }
        }
        if (to.price().signum() > 0) {
            look.gap().price("look-price", currency, to.price()).balance(currency, window.from, to.price());
        } else {
            look.gap().text("mv-free");
        }
        look.click(!any ? "mv-put-here" : sure ? "mv-click-sure" : "mv-click-pay");
        ItemStack pay = look.on(!any ? Material.RED_STAINED_GLASS_PANE : sure ? Material.LIME_CONCRETE : Material.LIME_STAINED_GLASS_PANE, this.plugin.lang().get(player, sure ? "mv-sure" : "mv-pay"));
        window.inventory.setItem(PAY, sure ? Menu.glow(pay) : pay);
        if (this.moneyOn()) {
            Look money = new Look(this.plugin, player).gap().text("mv-money-lore", "%amount%", this.plugin.service().currencyManager().primary().format(window.money), "%percent%", String.valueOf(window.percent));
            BigDecimal fee = this.money("money.fee-percent", "0");
            if (fee.signum() > 0) {
                money.text("mv-money-fee", "%percent%", fee.stripTrailingZeros().toPlainString());
            }
            window.inventory.setItem(MONEY, money.click("mv-money-click").on(window.percent > 0 ? Material.GOLD_BLOCK : Material.GOLD_INGOT, this.plugin.lang().get(player, "mv-money")));
        }
        int limit = this.perDay(player);
        Look info = new Look(this.plugin, player).gap().text("mv-rules", "%no%", this.plugin.lang().get(player, this.config.getBoolean("private-blocks", false) ? "mv-rules-no-privates" : "mv-rules-no"));
        if (limit > 0) {
            info.gap().text("mv-left", "%left%", String.valueOf(Math.max(0, limit - window.used)), "%limit%", String.valueOf(limit));
        }
        window.inventory.setItem(INFO, info.on(Material.BOOK, this.plugin.lang().get(player, "mv-rules-name")));
    }

    /** Почему вещь не переносится; null — можно. / Why an item can't be moved; null — it can. */
    private String refused(ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            return null;
        }
        ItemMeta meta = item.hasItemMeta() ? item.getItemMeta() : null;
        if (meta != null) {
            var data = meta.getPersistentDataContainer();
            for (String key : OWN) {
                if (key.equals("privat_type") && this.config.getBoolean("private-blocks", false)) {
                    continue;
                }
                if (data != null && data.has(new NamespacedKey(this.plugin, key))) {
                    return key.equals("note_id") || key.equals("coin") ? "mv-refused-money" : "mv-refused";
                }
            }
            if (meta instanceof BundleMeta bundle && bundle.hasItems()) {
                return "mv-refused-inside";
            }
            if (meta instanceof BlockStateMeta block && block.hasBlockState() && block.getBlockState() instanceof InventoryHolder holder && !holder.getInventory().isEmpty()) {
                return "mv-refused-inside";
            }
        }
        if (meta != null && Signs.encode(item).startsWith("material:")) {
            return "mv-refused"; // не записывается целиком: чары и имя пропали бы / can't be stored whole: enchantments and the name would be lost
        }
        String type = item.getType().name();
        return this.list("blocked").stream().anyMatch(mask -> type.matches(mask.toUpperCase(Locale.ROOT).replace("*", ".*"))) ? "mv-refused" : null;
    }

    private boolean refuse(Player player, ItemStack item) {
        String why = this.refused(item);
        if (why != null) {
            this.send(player, why, "%item%", Auction.itemName(item));
        }
        return why != null;
    }

    private static Window window(Inventory inventory) {
        return inventory != null && inventory.getHolder() instanceof Window window ? window : null;
    }

    /** Пересчитать после того, как вещь легла. / Recount after the item has landed. */
    private void later(Player player, Window window) {
        window.armed = 0;
        if (window.queued) {
            return;
        }
        window.queued = true;
        this.plugin.tasks().playerLater(player, () -> {
            window.queued = false;
            if (!window.closed && player.isOnline()) {
                this.refresh(player, window);
            }
        }, 1L);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onClick(InventoryClickEvent event) {
        Window window = window(event.getView().getTopInventory());
        if (window == null) {
            return;
        }
        Player player = (Player) event.getWhoClicked();
        if (window.closed) {
            event.setCancelled(true);
            return;
        }
        int raw = event.getRawSlot();
        if (raw >= window.cells && raw < 54) {
            event.setCancelled(true);
            if (event.isLeftClick() || event.isRightClick()) {
                this.button(player, window, raw, event.isRightClick());
            }
            return;
        }
        if (event.getAction() == InventoryAction.COLLECT_TO_CURSOR) {
            event.setCancelled(true); // двойной клик собрал бы и кнопки / a double click could collect the buttons
            return;
        }
        ItemStack coming = raw >= 54 ? event.isShiftClick() ? event.getCurrentItem() : null
                : event.getClick() == ClickType.NUMBER_KEY ? player.getInventory().getItem(event.getHotbarButton())
                : event.getClick() == ClickType.SWAP_OFFHAND ? player.getInventory().getItemInOffHand() : event.getCursor();
        if (this.refuse(player, coming)) {
            event.setCancelled(true);
            return;
        }
        this.later(player, window);
    }

    private void button(Player player, Window window, int slot, boolean right) {
        switch (slot) {
            case BACK -> this.plugin.tasks().player(player, () -> {
                player.closeInventory();
                this.open(player, null);
            });
            case ALL -> {
                boolean full = false;
                for (int from = 0; from < 36 && !full; from++) {
                    ItemStack item = player.getInventory().getItem(from);
                    if (item == null || item.getType() == Material.AIR || this.refused(item) != null) {
                        continue;
                    }
                    int free = 0;
                    while (free < window.cells && window.inventory.getItem(free) != null && window.inventory.getItem(free).getType() != Material.AIR) {
                        free++;
                    }
                    full = free >= window.cells;
                    if (!full) {
                        window.inventory.setItem(free, item.clone());
                        player.getInventory().setItem(from, null);
                    }
                }
                window.armed = 0;
                this.refresh(player, window);
            }
            case MONEY -> {
                if (this.moneyOn()) {
                    window.percent = right ? 0 : window.percent >= 100 ? 0 : window.percent + 25;
                    window.armed = 0;
                    this.refresh(player, window);
                }
            }
            case PAY -> this.press(player, window);
            default -> {
                // стекло / glass
            }
        }
    }

    private void press(Player player, Window window) {
        Target to = this.target(window.to);
        if (!this.enabled || to == null || !to.on() || this.closedUntil(to) != null || this.source(window.from) == null || !window.from.equalsIgnoreCase(this.group(player.getUniqueId()))) {
            this.send(player, "mv-changed");
            this.plugin.tasks().player(player, player::closeInventory); // вещи вернутся / the items come back
            return;
        }
        List<ItemStack> items = this.items(window);
        if (items.stream().anyMatch(item -> this.refuse(player, item)) || this.blocked(player) || this.fighting(player)) {
            return;
        }
        BigDecimal before = window.money;
        this.refresh(player, window);
        if (items.isEmpty() && window.money.signum() <= 0) {
            CustomMenus.playSound(player, "ENTITY_VILLAGER_NO");
            return;
        }
        int limit = this.perDay(player);
        int used = this.usedToday(player.getUniqueId());
        if (limit > 0 && used >= limit) {
            this.send(player, "mv-day-over");
            return;
        }
        Currency currency = this.payCurrency();
        String group = currency.storageGroup(window.from);
        if (to.price().signum() > 0 && this.accounts().balance(player.getUniqueId(), currency, group).compareTo(to.price()) < 0) {
            Look.poor(this.plugin, player, currency, to.price(), window.from);
            return;
        }
        if (window.money.signum() > 0 && !this.plugin.canSendMoney(player)) {
            return;
        }
        if (window.armed < System.currentTimeMillis() || before.compareTo(window.money) != 0) {
            window.armed = System.currentTimeMillis() + SURE; // второй клик — оплата / the second click pays
            this.refresh(player, window);
            return;
        }
        this.move(player, window, to, currency, group, used);
    }

    /** Оплата и перенос: сначала деньги, потом вещи из окна — в почту другой карты. / Payment and the move: money first, then the window's items into the other map's mail. */
    private void move(Player player, Window window, Target to, Currency currency, String group, int used) {
        UUID uuid = player.getUniqueId();
        BigDecimal price = to.price();
        String what = window.from + " -> " + to.group();
        if (price.signum() > 0 && !this.accounts().withdraw(uuid, currency, group, price, TxType.ITEM_MOVE, "moveitems", null, what).success()) {
            Look.poor(this.plugin, player, currency, price, window.from);
            return;
        }
        BigDecimal arrived = BigDecimal.ZERO;
        if (window.money.signum() > 0) {
            Currency primary = this.plugin.service().currencyManager().primary();
            String here = primary.storageGroup(window.from);
            BigDecimal fee = primary.scale(percent(window.money, this.money("money.fee-percent", "0")));
            BigDecimal sum = window.money.subtract(fee);
            boolean taken = this.accounts().withdraw(uuid, primary, here, window.money, TxType.MAP_OUT, player.getName(), null, "map " + what).success();
            if (taken && !this.accounts().deposit(uuid, primary, primary.storageGroup(to.group()), sum, TxType.MAP_IN, player.getName(), null, "map " + what).success()) {
                this.accounts().deposit(uuid, primary, here, window.money, TxType.DEPOSIT, "refund", null, "map move refund");
                taken = false;
            }
            if (!taken) {
                // деньги не ушли — рубины обратно, вещи на месте / the money didn't go — the rubies come back, the items stay
                if (price.signum() > 0) {
                    this.accounts().deposit(uuid, currency, group, price, TxType.DEPOSIT, "refund", null, "moveitems refund");
                }
                this.send(player, "mapmoney-failed");
                return;
            }
            arrived = sum;
            this.plugin.tasks().async(() -> this.treasury().collect("map-transfer", primary, here, fee, "map move fee " + player.getName()));
        }
        List<String> letters = new ArrayList<>();
        for (ItemStack item : this.takeBack(window)) {
            letters.add(Signs.encode(item));
        }
        this.plugin.extras().auction().addMails(uuid, to.group(), letters, Text.strip(this.plugin.groupDisplayName(window.from, player)), REASON);
        this.data(uuid, "moveitems_day", today() + ":" + (used + 1));
        try {
            player.saveData(); // инвентарь и почта записаны вместе: после падения сервера вещь не окажется в двух местах / both are saved together
        } catch (RuntimeException ignored) {
            // сохранит сам сервер / the server will save it itself
        }
        if (price.signum() > 0) {
            this.plugin.tasks().async(() -> this.treasury().collect("shop", currency, group, price, "moveitems " + what));
        }
        this.plugin.audit(player.getName() + " moved " + letters.size() + " item stacks and " + window.money.toPlainString() + " of money " + what);
        UsageStats.touch("item-transfer");
        String map = this.name(to, player);
        if (!letters.isEmpty()) {
            this.send(player, "mv-done", "%count%", String.valueOf(letters.size()), "%map%", map);
        }
        if (arrived.signum() > 0) {
            this.send(player, "mv-done-money", "%amount%", this.plugin.service().currencyManager().primary().format(arrived), "%map%", map);
        }
        CustomMenus.playSound(player, "ENTITY_PLAYER_LEVELUP");
        this.plugin.tasks().player(player, player::closeInventory);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onDrag(InventoryDragEvent event) {
        Window window = window(event.getView().getTopInventory());
        if (window == null) {
            return;
        }
        boolean top = event.getRawSlots().stream().anyMatch(slot -> slot < 54);
        if (window.closed || event.getRawSlots().stream().anyMatch(slot -> slot >= window.cells && slot < 54) || top && this.refuse((Player) event.getWhoClicked(), event.getOldCursor())) {
            event.setCancelled(true);
            return;
        }
        this.later((Player) event.getWhoClicked(), window);
    }

    /** Вещи карты остаются на карте: окно закрывается до телепорта. / The map's items stay on the map: the window closes before a teleport. */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onTeleport(PlayerTeleportEvent event) {
        if (this.open.containsKey(event.getPlayer().getUniqueId()) && event.getTo() != null && event.getFrom().getWorld() != event.getTo().getWorld()) {
            event.getPlayer().closeInventory();
        }
    }

    /** Вещи из окна; второй раз — пусто. / The window's items; the second call gives nothing. */
    private List<ItemStack> takeBack(Window window) {
        List<ItemStack> out = new ArrayList<>();
        if (!window.closed) {
            window.closed = true;
            for (int slot = 0; slot < window.cells; slot++) {
                ItemStack item = window.inventory.getItem(slot);
                if (item != null && item.getType() != Material.AIR) {
                    out.add(item.clone());
                    window.inventory.setItem(slot, null);
                }
            }
        }
        return out;
    }

    private void giveBack(Player player, Window window) {
        List<ItemStack> items = this.takeBack(window);
        if (items.isEmpty()) {
            return;
        }
        if (player.isDead()) {
            items.forEach(item -> player.getWorld().dropItemNaturally(player.getLocation(), item));
            return;
        }
        for (ItemStack rest : player.getInventory().addItem(items.toArray(new ItemStack[0])).values()) {
            player.getWorld().dropItemNaturally(player.getLocation(), rest);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onClose(InventoryCloseEvent event) {
        Window window = window(event.getInventory());
        if (window != null) {
            this.open.remove(event.getPlayer().getUniqueId(), window);
            this.giveBack((Player) event.getPlayer(), window);
        }
    }

    /** Умер с открытым окном: вещи падают вместе с остальными. / Died with the window open: the items drop with the rest. */
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDeath(PlayerDeathEvent event) {
        Window window = this.open.remove(event.getEntity().getUniqueId());
        if (window == null) {
            return;
        }
        List<ItemStack> items = this.takeBack(window);
        if (event.getKeepInventory()) {
            event.getEntity().getInventory().addItem(items.toArray(new ItemStack[0])).values().forEach(event.getDrops()::add);
        } else {
            event.getDrops().addAll(items);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        Window window = this.open.remove(uuid);
        if (window != null) {
            this.giveBack(event.getPlayer(), window);
        }
        this.fights.remove(uuid);
    }

    /** Бой между игроками. / A fight between players. */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onFight(EntityDamageByEntityEvent event) {
        if (!this.enabled || !(event.getEntity() instanceof Player victim)) {
            return;
        }
        Object by = event.getDamager() instanceof Projectile shot ? shot.getShooter() : event.getDamager();
        if (by instanceof Player attacker && attacker != victim) {
            long now = System.currentTimeMillis();
            this.fights.put(victim.getUniqueId(), now);
            this.fights.put(attacker.getUniqueId(), now);
        }
    }

    /** Пришёл на карту, где ждут вещи. / Came to the map where the items wait. */
    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorld(PlayerChangedWorldEvent event) {
        Player player = event.getPlayer();
        String before = this.plugin.service().groupOfWorld(event.getFrom().getName());
        this.plugin.tasks().playerLater(player, () -> {
            String now = this.group(player.getUniqueId());
            long count = player.isOnline() && !now.equalsIgnoreCase(before) ? this.waiting(player.getUniqueId(), now) : 0;
            if (count > 0) {
                this.send(player, "mv-arrived", "%count%", String.valueOf(count));
            }
        }, 40L);
    }

    void shutdown() {
        this.open.forEach((uuid, window) -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                this.giveBack(player, window); // сервер останавливается: вещи — обратно, до сохранения игроков / the server stops: items go back before players are saved
                try {
                    player.closeInventory();
                } catch (Throwable folia) {
                    // Folia при остановке не даёт закрыть окно — вещи уже возвращены / Folia may refuse on shutdown — the items are already back
                }
            }
        });
        this.open.clear();
    }

    // ------------------------------------------------------------------ command, placeholders

    @Override
    public List<BaseCommand> commands() {
        ItemTransfer feature = this;
        List<BaseCommand> list = new ArrayList<>();
        String mail = this.plugin.extras().auction().ownMail();
        if (!mail.isEmpty() && !this.plugin.getConfig().getBoolean("auction.enabled", true)) { // аукцион выключен, а вещи ждут в почте / the auction is off, but the items wait in the mail
            list.add(new BaseCommand(this.plugin, mail, List.of(), "ibeconomy.moveitems") {
                @Override
                protected void run(CommandSender sender, String label, String[] args) {
                    if (sender instanceof Player player) {
                        feature.plugin.extras().auction().mailbox(player);
                    }
                }
            });
        }
        list.add(0, new BaseCommand(this.plugin, this.commandName("moveitems"), this.commandAliases(List.of("itemmove")), "ibeconomy.moveitems") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                feature.open(player, args.length == 0 ? null : args[0]);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? filter(feature.targets.stream().filter(Target::on).map(one -> MapPick.shortName(one.group())).toList(), args[0]) : List.of();
            }
        });
        return list;
    }

    /** %ibeco_moveitems_left% — сколько переносов осталось сегодня; %ibeco_moveitems_price% — общая цена. / Moves left today; the common price. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        String key = unstyled(params);
        if (key.equals("moveitems_price")) {
            return style(this.payCurrency(), this.money("price", "50"), params);
        }
        if (!key.equals("moveitems_left")) {
            return null;
        }
        Player online = player == null ? null : player.getPlayer();
        int limit = online == null ? Math.max(0, this.config.getInt("per-day", 3)) : this.perDay(online);
        return limit == 0 ? "∞" : String.valueOf(player == null ? limit : Math.max(0, limit - this.usedToday(player.getUniqueId())));
    }
}

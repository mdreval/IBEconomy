package com.igrobar.ibeconomy.extra;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * 1.4.3: главное меню /ibmenu — все функции плагина в одном окне и раздел для админов.
 * На сервере и клиенте 1.21.6+ — окно-диалог Minecraft (без ресурспака), иначе — меню-сундук с теми же кнопками.
 * 1.4.3: the main menu /ibmenu — every plugin feature in one window plus an admin section.
 * Server and client 1.21.6+ — a Minecraft dialog window (no resource pack), otherwise a chest menu with the same buttons.
 */
public final class MainMenu extends Feature implements org.bukkit.event.Listener {
    /** Протокол клиента 1.21.6 (ViaVersion). / The 1.21.6 client protocol (ViaVersion). */
    static final int DIALOG_PROTOCOL = 771;
    private static final Pattern SAFE = Pattern.compile("[\\p{L}\\p{N}_.,:+-]{1,48}");
    private static final Pattern SAFE_TEXT = Pattern.compile("[^/\\\\\"§&;|]{1,100}");
    /** Поля, которые могут быть с пробелами (только последним). / Inputs that may contain spaces (only the last one). */
    private static final List<String> TEXT_INPUTS = List.of("text", "reason", "message");

    /** Кнопка меню. / A menu button. */
    record Button(String key, boolean admin, String action, String command, List<String> inputs, String icon, String color,
                  String title, String permission, String symbol) {
        String id() {
            return (this.admin ? "admin." : "") + this.key;
        }
    }

    /** Значки кнопок по умолчанию (шрифт Minecraft их знает). / Default button symbols (the Minecraft font has them). */
    static final java.util.Map<String, String> SYMBOLS = java.util.Map.ofEntries(
            java.util.Map.entry("bank", "⛃"), java.util.Map.entry("deposits", "⌛"), java.util.Map.entry("pay", "➜"),
            java.util.Map.entry("history", "✎"), java.util.Map.entry("shop", "✦"), java.util.Map.entry("auction", "⚒"),
            java.util.Map.entry("quests", "✔"), java.util.Map.entry("pass", "★"), java.util.Map.entry("casino", "♣"),
            java.util.Map.entry("top", "♛"), java.util.Map.entry("daily", "☀"), java.util.Map.entry("mail", "✉"),
            java.util.Map.entry("realty", "⌂"), java.util.Map.entry("exchange", "⇄"), java.util.Map.entry("bounty", "☠"),
            java.util.Map.entry("lottery", "✿"), java.util.Map.entry("players", "☺"), java.util.Map.entry("give", "✚"),
            java.util.Map.entry("take", "✖"), java.util.Map.entry("set", "✎"), java.util.Map.entry("treasury", "⛃"),
            java.util.Map.entry("holograms", "✧"), java.util.Map.entry("traders", "☻"), java.util.Map.entry("backup", "⬇"),
            java.util.Map.entry("update", "⟳"), java.util.Map.entry("reload", "↻"), java.util.Map.entry("insurance", "☂"),
            java.util.Map.entry("account", "⚿"), java.util.Map.entry("goals", "⚑"), java.util.Map.entry("sell", "♻"),
            java.util.Map.entry("events", "✷"), java.util.Map.entry("mapmoney", "⇆"), java.util.Map.entry("referral", "☘"),
            java.util.Map.entry("toprewards", "♕"), java.util.Map.entry("halloffame", "✪"),
            java.util.Map.entry("orders", "✍"), java.util.Map.entry("market", "↗"), java.util.Map.entry("dmarket", "◆"), java.util.Map.entry("clan", "⚑"), java.util.Map.entry("privat-shop", "⛨"), java.util.Map.entry("findshop", "⌕"),
            java.util.Map.entry("achievements", "☆"), java.util.Map.entry("collections", "❖"), java.util.Map.entry("contracts", "⚖"),
            java.util.Map.entry("liveauction", "♪"), java.util.Map.entry("mystats", "Σ"), java.util.Map.entry("store", "⛏"),
            java.util.Map.entry("vote", "✔"), java.util.Map.entry("sellchest", "▣"), java.util.Map.entry("editor", "✎"));

    public MainMenu(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "menu";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected boolean enabledWithoutSection() {
        return true;
    }

    // ------------------------------------------------------------------ buttons

    List<Button> buttons(boolean admin) {
        List<Button> list = new ArrayList<>();
        ConfigurationSection section = admin ? this.config.getConfigurationSection("admin.buttons") : this.config.getConfigurationSection("buttons");
        if (section == null) {
            return admin ? List.of() : defaults();
        }
        for (String key : section.getKeys(false)) {
            ConfigurationSection button = section.getConfigurationSection(key);
            if (button == null) {
                continue;
            }
            String action = button.getString("action", admin || button.contains("command") ? "" : key);
            list.add(new Button(key.toLowerCase(Locale.ROOT), admin, action == null ? "" : action.trim(), moved(button.getString("command", "").trim()),
                    button.getStringList("inputs").stream().map(input -> input.trim().toLowerCase(Locale.ROOT)).filter(input -> !input.isEmpty()).toList(),
                    button.getString("icon", ""), button.getString("color", ""), button.getString("title", ""), button.getString("permission", ""),
                    button.contains("symbol") ? button.getString("symbol", "") : SYMBOLS.getOrDefault(key.toLowerCase(Locale.ROOT), "")));
        }
        return list;
    }

    private static List<Button> defaults() {
        List<Button> list = new ArrayList<>();
        for (String key : List.of("bank", "deposits", "pay", "history", "shop", "auction", "quests", "pass", "casino", "top", "daily", "mail",
                "realty", "exchange", "bounty", "lottery", "insurance", "account", "goals", "sell", "events", "mapmoney", "referral",
                "traders", "halloffame", "orders", "market", "dmarket", "findshop", "sellchest", "vote",
                "achievements", "collections", "contracts", "liveauction", "mystats", "clan", "privat-shop", "store")) {
            list.add(new Button(key, false, key.equals("casino") ? "casino:menu" : key.equals("traders") ? "open:traders" : key, key.equals("pay") ? "pay {player} {amount}" : "",
                    key.equals("pay") ? List.of("player", "amount") : List.of(), "", "", "", "", SYMBOLS.getOrDefault(key, "")));
        }
        return list;
    }

    /** Видит ли игрок кнопку: право, функция включена. / Whether the player sees the button. */
    boolean visible(Player player, Button button) {
        if (!button.permission().isBlank() && !player.hasPermission(button.permission())) {
            return false;
        }
        if (button.action().isBlank() || !this.config.getBoolean("hide-unavailable", true)) {
            return true;
        }
        if (button.action().equalsIgnoreCase("dmarket")) {
            // 1.5.4: на карте, где маркет выключен, нет и кнопки (в хабе она выбирает карту) / no button on a map with the market off (in the hub it picks a map)
            String group = this.plugin.service().groupOf(player.getUniqueId());
            if (this.realMap(group) && !this.plugin.extras().auction().mapAllowed(group, true)) {
                return false;
            }
        }
        return available(this.plugin, button.action()) && this.marked(button.action());
    }

    /** 1.6.0: функции по картам: не отмечена ни одна — нет и кнопки. / Functions by maps: none marked — no button. */
    private boolean marked(String action) {
        Extras extras = this.plugin.extras();
        return switch (Actions.base(action)) {
            case "battleitems" -> extras.battleItems().marked();
            case "arena" -> !extras.arenas().arenaMaps().isEmpty();
            case "duel" -> !extras.duels().duelMaps().isEmpty();
            case "mapevents" -> extras.liveEvents().marked();
            case "courier" -> !extras.courier().eventMaps().isEmpty();
            default -> true;
        };
    }

    /** Кнопка «Главное меню» из config.yml: вместо неё — «Назад». / The Main menu button of config.yml: Back replaces it. */
    private boolean leadsHome(Button button) {
        return button.action().equalsIgnoreCase("open:main") || button.action().equalsIgnoreCase("open:" + this.config.getString("home-menu", ""));
    }

    /** Включена ли функция действия. / Whether the action's feature is on. */
    static boolean available(IBEconomy plugin, String action) {
        Extras extras = plugin.extras();
        if (extras == null) {
            return false;
        }
        return switch (Actions.base(action)) {
            case "shop" -> extras.shop().enabled();
            case "store" -> extras.serverShop().enabled();
            case "stickers" -> extras.stickers().enabled();
            case "buyer" -> extras.buyer().enabled();
            case "storage" -> extras.storages().enabled();
            case "smith" -> extras.smith().enabled();
            case "moveitems" -> extras.itemTransfer().enabled();
            case "tops" -> extras.topsMenu().enabled();
            case "arena", "arenaleave" -> extras.arenas().enabled();
            case "duel" -> extras.duels().enabled();
            case "mapevents" -> extras.liveEvents().enabled();
            case "contest" -> extras.contests().enabled();
            case "boss" -> extras.boss().enabled();
            case "courier" -> extras.courier().enabled();
            case "battleitems" -> extras.battleItems().enabled() || extras.trap().enabled();
            case "helper" -> extras.helpers().enabled();
            case "drinks" -> extras.drinks().enabled();
            case "kits" -> extras.joinKits().enabled();
            case "ranks", "rankperks" -> extras.ranks().enabled();
            case "orders" -> extras.orders().enabled();
            case "achievements" -> extras.achievements().enabled();
            case "collections" -> extras.collections().enabled();
            case "contracts" -> extras.contracts().enabled();
            case "liveauction" -> extras.liveAuction().enabled();
            case "mystats" -> extras.myStats().enabled();
            case "market" -> extras.market().enabled();
            case "dmarket" -> extras.donationMarket().open();
            case "clan", "clantop" -> extras.clanSystem().active();
            case "topkills", "toponline" -> extras.activityTops().enabled();
            case "findshop", "myshops" -> extras.playerShops().enabled();
            case "vote" -> extras.votes().enabled() && extras.votes().ready();
            case "sellchest" -> extras.sellChests().enabled();
            case "auction", "mail" -> extras.auction().enabled();
            case "quests" -> extras.quests().enabled();
            case "pass" -> extras.pass().enabled();
            case "events" -> extras.events().enabled();
            case "daily" -> extras.daily().enabled();
            case "lottery" -> extras.lottery().enabled();
            case "goals" -> extras.serverGoals().enabled();
            case "realty" -> extras.realty().enabled();
            case "privat-shop" -> extras.privateBlocks().enabled();
            case "toprewards" -> extras.topRewards().enabled();
            case "bounty" -> extras.bounties().enabled();
            case "sell" -> extras.sell().enabled();
            case "halloffame" -> extras.seasons().enabled();
            case "mapmoney" -> extras.mapTransfer().enabled();
            case "insurance" -> extras.insurance().enabled();
            case "referral" -> extras.referrals().enabled();
            case "casino" -> extras.casino().enabled();
            case "case" -> extras.cases().enabled();
            case "trader" -> extras.traders().enabled();
            case "deposits" -> extras.terms().enabled();
            case "exchange" -> plugin.settings().exchangeEnabled && !plugin.settings().exchangeRates.isEmpty();
            case "bank" -> plugin.settings().bankEnabled && plugin.bank() != null;
            case "account" -> plugin.settings().sharedEnabled;
            case "loan" -> extras.loans().enabled();
            case "privats" -> extras.privateBlocks().enabled();
            case "trade" -> extras.trade().enabled();
            case "lend" -> extras.playerLoans().enabled();
            case "coins" -> extras.coins().enabled();
            case "promo" -> extras.promoCodes().enabled();
            case "banknote" -> plugin.settings().banknotesEnabled;
            case "payrequest" -> plugin.settings().payRequests;
            case "menu" -> false;
            case "boosters" -> extras.boosters().enabled();
            case "jobs", "job" -> extras.jobs().enabled();
            case "open" -> extras.customMenus().enabled() && extras.customMenus().exists(action.substring(action.indexOf(':') + 1).trim());
            default -> true;
        };
    }

    /** Название со значком. / The name with the symbol. */
    String label(Player player, Button button) {
        String title = this.title(player, button);
        return button.symbol() == null || button.symbol().isBlank() ? title : button.symbol() + " " + title;
    }

    String title(Player player, Button button) {
        if (!button.title().isBlank()) {
            return com.igrobar.ibeconomy.util.Text.color(button.title());
        }
        String key = button.admin() ? "mm-admin-" + button.key()
                : button.action().isBlank() || Actions.base(button.action()).equals("open") ? "menu-" + button.key() : Actions.titleKey(button.action());
        String text = this.plugin.lang().get(player, key);
        return text.equals(key) ? button.key() : text;
    }

    /** 1.5.4: что делает кнопка: ml-<ключ> (mla-<ключ> у админа); своя кнопка админа — null. / What the button does; a custom button — null. */
    private String about(Player player, Button button) {
        for (String key : button.admin() ? List.of("mla-" + button.key()) : List.of("ml-" + button.key(), "ml-" + Actions.base(button.action()), "mp-lore-" + Actions.base(button.action()),
                "cmx-lore-" + Actions.base(button.action()))) {
            String text = this.plugin.lang().get(player, key);
            if (!text.equals(key)) {
                return text;
            }
        }
        String more = "about-" + Actions.base(button.action()); // 1.6.0: описание действия из редактора / the action's description from the editor
        String text = button.admin() || button.action().isBlank() ? more : this.plugin.lang().get(player, more);
        return text.equals(more) ? null : String.join("\n", this.plugin.extras().editor().wrap(text)).replace("\u00a7f", "\u00a77");
    }

    /** Подсказка кнопки: сайт, что это, что будет по клику. / A button's tooltip: the site, what it is, what a click does. */
    private Look tooltip(Player player, Button button) {
        Look look = new Look(this.plugin, player).gap();
        String about = this.about(player, button);
        if (about != null) {
            look.raw(about);
        }
        if (!button.inputs().isEmpty() && button.action().isBlank()) {
            return look.click(this.plugin.extras().windows().on() ? "ml-fields" : "ml-to-chat", "%inputs%", String.join(", ", button.inputs().stream().map(key -> this.inputName(player, key)).toList()));
        }
        return look.click(button.action().isBlank() || button.action().equals("sell") ? "ml-run" : "look-open");
    }

    Material icon(Button button) {
        Material fallback = button.action().isBlank() ? Material.PAPER : Actions.icon(button.action());
        return Menu.material(button.icon().isBlank() ? null : button.icon(), fallback);
    }

    Button find(String id) {
        boolean admin = id.startsWith("admin.");
        String key = admin ? id.substring(6) : id;
        for (Button button : this.buttons(admin)) {
            if (button.key().equalsIgnoreCase(key)) {
                return button;
            }
        }
        return null;
    }

    boolean adminAllowed(Player player) {
        return this.config.getBoolean("admin.enabled", true)
                && player.hasPermission(this.config.getString("admin.permission", "ibeconomy.menu.admin"));
    }

    /** 1.6.2: окно игроков переехало с /ibe menu на /ibe players; кнопка из старых настроек ведёт туда же. / The players' window moved from /ibe menu to /ibe players; a button from older settings still leads there. */
    private static String moved(String command) {
        return command.equalsIgnoreCase("ibeconomy menu") || command.equalsIgnoreCase("ibe menu") ? "ibeconomy players" : command;
    }

    // ------------------------------------------------------------------ home (1.4.4)

    /**
     * 1.5.4: след окон игрока, сверху — предыдущее: "custom:<меню> [аргументы]", "menu" (/ibmenu), "admin", "store:<магазин>", "act:<действие>".
     * «Назад» всегда открывает верхнее. Пусто — открыли командой, NPC или предметом.
     * 1.5.4: the trail of the player's windows, the previous one on top. Back always opens the top one. Empty — opened by a command, an
     * NPC or an item.
     */
    private final java.util.Map<java.util.UUID, java.util.Deque<String>> trail = new java.util.concurrent.ConcurrentHashMap<>();

    /** Кнопка возврата: куда ведёт. / A way back: where it leads. */
    record Way(Material icon, String name, java.util.function.Consumer<Player> go) {
        org.bukkit.inventory.ItemStack item() {
            return Menu.item(this.icon, this.name, List.of());
        }
    }

    /** Из окна where открывают следующее. / The next window is being opened from the window where. */
    void cameFrom(Player player, String where) {
        java.util.Deque<String> stack = this.trail.computeIfAbsent(player.getUniqueId(), uuid -> new java.util.concurrent.ConcurrentLinkedDeque<>());
        this.arrived(player, where);
        stack.push(where);
        while (stack.size() > 20) {
            stack.pollLast();
        }
    }

    /** Окно открылось: если оно уже было в следе, всё после него забывается. / A window opened: if it was in the trail, everything after it is forgotten. */
    void arrived(Player player, String where) {
        java.util.Deque<String> stack = this.trail.get(player.getUniqueId());
        if (stack != null && stack.contains(where)) {
            while (!stack.isEmpty() && !where.equals(stack.poll())) {
                continue;
            }
        }
    }

    /** Есть куда вернуться. / There is a window to go back to. */
    boolean hasBack(Player player) {
        java.util.Deque<String> stack = this.trail.get(player.getUniqueId());
        return stack != null && !stack.isEmpty();
    }

    void forget(Player player) {
        this.trail.remove(player.getUniqueId());
    }

    /** Открыть предыдущее окно; некуда — меню этой карты, нет его — меню экономики. / Open the previous window; none — this map's menu, else the economy one. */
    void back(Player player) {
        java.util.Deque<String> stack = this.trail.get(player.getUniqueId());
        CustomMenus custom = this.plugin.extras().customMenus();
        for (String where = stack == null ? null : stack.poll(); where != null; where = stack.poll()) {
            String rest = where.substring(where.indexOf(':') + 1);
            if (where.equals("menu") || where.equals("admin") && this.adminAllowed(player)) {
                this.open(player, where.equals("admin"));
                return;
            } else if (where.startsWith("custom:") && custom.enabled() && custom.exists(rest.split(" ", 2)[0])) {
                custom.open(player, rest, false, false);
                return;
            } else if (where.startsWith("store:")) {
                this.plugin.extras().serverShop().open(player, rest);
                return;
            } else if (where.startsWith("act:") && Actions.run(this.plugin, player, rest)) {
                return;
            }
        }
        String home = custom.homeFor(player);
        if (home != null) {
            custom.open(player, home, false, false);
        } else {
            this.open(player, false);
        }
    }

    /** Свои команды окон: след не стирают. / Our own window commands keep the trail. */
    private static final java.util.Set<String> INNER = java.util.Set.of("click", "run", "form", "answer", "back", "open", "chest", "section", "previous");

    /** Команда, набранная игроком, — уже не «из меню». / A command typed by the player isn't "from a menu" any more. */
    @org.bukkit.event.EventHandler(priority = org.bukkit.event.EventPriority.LOWEST)
    public void onCommand(org.bukkit.event.player.PlayerCommandPreprocessEvent event) {
        String[] words = event.getMessage().substring(1).split(" ", 3);
        if (words.length < 2 || !words[0].equalsIgnoreCase(this.label()) || !INNER.contains(words[1].toLowerCase(Locale.ROOT))) {
            this.forget(event.getPlayer());
        }
    }

    /** Клик в мире (предмет, NPC, голограмма): окна уже закрыты. / A click in the world: the windows are closed already. */
    @org.bukkit.event.EventHandler(priority = org.bukkit.event.EventPriority.LOWEST)
    public void onUse(org.bukkit.event.player.PlayerInteractEvent event) {
        if (event.getAction() != org.bukkit.event.block.Action.PHYSICAL) {
            this.forget(event.getPlayer());
        }
    }

    @org.bukkit.event.EventHandler(priority = org.bukkit.event.EventPriority.LOWEST)
    public void onEntity(org.bukkit.event.player.PlayerInteractEntityEvent event) {
        this.forget(event.getPlayer());
    }

    @org.bukkit.event.EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        this.forget(event.getPlayer());
        this.asked.remove(event.getPlayer().getUniqueId());
    }

    /**
     * 1.5.4: одна кнопка — «Назад», в предыдущее окно. admin — меню админа: в раздел админа.
     * 1.5.4: one button — Back, to the previous window. admin — an admin menu: to the admin section.
     */
    static List<Way> ways(IBEconomy plugin, Player player, boolean admin) {
        MainMenu menu = plugin.extras() == null ? null : plugin.extras().mainMenu();
        if (menu == null || !menu.enabled() || !menu.config.getBoolean("home-button", true)) {
            return List.of();
        }
        java.util.Deque<String> stack = menu.trail.get(player.getUniqueId());
        if (admin && menu.adminAllowed(player) && (stack == null || !"admin".equals(stack.peek()))) {
            return List.of(new Way(Material.COMPASS, plugin.lang().get(player, "menu-home-admin"), p -> menu.open(p, true)));
        }
        return List.of(new Way(Material.ARROW, plugin.lang().get(player, "menu-back"), menu::back));
    }

    static void go(IBEconomy plugin, Player player, Way way) {
        player.closeInventory();
        plugin.tasks().player(player, () -> way.go().accept(player));
    }

    /** Кнопка возврата в меню-сундуках без класса Menu; null — выключена. / The way-back button for other chest menus; null — off. */
    public static org.bukkit.inventory.ItemStack homeItem(IBEconomy plugin, Player player) {
        List<Way> ways = ways(plugin, player, false);
        return ways.isEmpty() ? null : ways.get(0).item();
    }

    /** Назад туда, откуда пришёл. / Back to where the player came from. */
    public static void goHome(IBEconomy plugin, Player player) {
        List<Way> ways = ways(plugin, player, false);
        if (ways.isEmpty()) {
            player.closeInventory();
        } else {
            go(plugin, player, ways.get(0));
        }
    }

    // ------------------------------------------------------------------ open

    /** Открыть меню: диалог, если можно, иначе сундук. / Open the menu: a dialog when possible, otherwise a chest. */
    public void open(Player player, boolean admin) {
        if (!this.enabled()) {
            this.send(player, "feature-disabled");
            return;
        }
        if (admin && !this.adminAllowed(player)) {
            this.send(player, "no-permission");
            return;
        }
        this.did(player.getUniqueId(), "menu", "main");
        this.arrived(player, admin ? "admin" : "menu");
        this.plugin.tasks().async(() -> {
            String header = this.header(player);
            this.plugin.tasks().player(player, () -> {
                if (this.useDialog(player)) {
                    String json = this.dialog(player, admin, header);
                    this.show(player, json, () -> this.chest(player, admin, header));
                } else {
                    this.chest(player, admin, header);
                }
            });
        });
    }

    private String header(Player player) {
        Currency currency = this.plugin.service().currencyManager().primary();
        String group = this.plugin.service().groupOf(player.getUniqueId());
        String balance;
        try {
            balance = currency.format(this.plugin.service().balance(player.getUniqueId(), currency));
        } catch (RuntimeException exception) {
            balance = "-";
        }
        String text = this.plugin.lang().get(player, "menu-header", "%balance%", balance, "%map%", this.mapName(currency, group, player),
                "%player%", player.getName());
        List<String> lines = new ArrayList<>(List.of(text));
        for (String line : this.config.getStringList("extra-lines")) {
            lines.add(com.igrobar.ibeconomy.util.Text.color(Papi.apply(player, line.replace("%player%", player.getName()))));
        }
        return String.join("\n", lines);
    }

    /** Диалог: style auto/dialog, сервер и клиент 1.21.6+, не Bedrock. / Dialog: style, server and client 1.21.6+, not Bedrock. */
    boolean useDialog(Player player) {
        String style = this.config.getString("style", "chest").toLowerCase(Locale.ROOT);
        if (style.equals("chest")) {
            return false;
        }
        if (BedrockMenus.bedrock(player.getUniqueId())) {
            this.why("Bedrock player " + player.getName());
            return false;
        }
        String version = minecraftVersion();
        if (!style.equals("dialog") && !serverDialogs(version)) {
            this.why("server version " + version + " is below 1.21.6");
            return false;
        }
        int protocol = clientProtocol(player.getUniqueId());
        if (protocol >= 0 && protocol < DIALOG_PROTOCOL) {
            this.why(player.getName() + " joined with an old client (ViaVersion protocol " + protocol + ")");
            return false;
        }
        return true;
    }

    private final java.util.Set<String> told = java.util.concurrent.ConcurrentHashMap.newKeySet();

    /** Почему открыт сундук — один раз в консоль. / Why a chest was opened — once to the console. */
    void why(String reason) {
        if (this.told.add(reason)) {
            this.plugin.getLogger().info("menu: a chest menu instead of a dialog window — " + reason + ".");
        }
    }

    /** Версия Minecraft: Paper getMinecraftVersion, иначе getBukkitVersion. / The Minecraft version. */
    static String minecraftVersion() {
        try {
            Object value = Bukkit.class.getMethod("getMinecraftVersion").invoke(null);
            if (value instanceof String text && !text.isBlank()) {
                return text;
            }
        } catch (ReflectiveOperationException | LinkageError | RuntimeException ignored) {
            // не Paper / not Paper
        }
        return Bukkit.getBukkitVersion();
    }

    /** Версия сервера 1.21.6+ (или новая нумерация 26.x). / Server version 1.21.6+ (or the new 26.x numbering). */
    static boolean serverDialogs(String bukkitVersion) {
        if (bukkitVersion == null) {
            return false;
        }
        // 1.21.1-R0.1-SNAPSHOT, 1.21.10, 26.3, 26.3.build.15-alpha... — берём первые числа / take the leading numbers
        java.util.regex.Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))?(?:\\.(\\d+))?").matcher(bukkitVersion);
        if (!matcher.find()) {
            return false;
        }
        int major = Integer.parseInt(matcher.group(1));
        int minor = matcher.group(2) == null ? 0 : Integer.parseInt(matcher.group(2));
        int patch = matcher.group(3) == null ? 0 : Integer.parseInt(matcher.group(3));
        if (major != 1) {
            return major > 1;
        }
        return minor > 21 || (minor == 21 && patch >= 6);
    }

    /** Протокол клиента через ViaVersion, -1 — неизвестно. / Client protocol via ViaVersion, -1 — unknown. */
    static int clientProtocol(UUID uuid) {
        try {
            if (!Bukkit.getPluginManager().isPluginEnabled("ViaVersion")) {
                return -1;
            }
            ClassLoader loader = Bukkit.getPluginManager().getPlugin("ViaVersion").getClass().getClassLoader();
            Class<?> via = Class.forName("com.viaversion.viaversion.api.Via", true, loader);
            Object api = via.getMethod("getAPI").invoke(null);
            Object value = api.getClass().getMethod("getPlayerVersion", UUID.class).invoke(api, uuid);
            return value instanceof Number number ? number.intValue() : -1;
        } catch (ReflectiveOperationException | LinkageError | RuntimeException exception) {
            return -1;
        }
    }

    // ------------------------------------------------------------------ dialog

    /** Можно ли показать этому игроку окно (меню включено, 1.21.6+). / Whether this player can get a window. */
    public boolean dialogs(Player player) {
        return this.enabled() && this.config.getBoolean("dialog-screens", true) && this.useDialog(player);
    }

    // ------------------------------------------------------------------ 1.5.3: a question in a window

    /** Заданный в окне вопрос: ответ годится один раз и только этому игроку. / A question asked in a window: one answer, this player only. */
    private record Asked(String token, int fields, java.util.function.Consumer<String[]> action, Runnable back, long until) {
    }

    /** Знак между полями в команде ответа. / The sign between fields in the answer command. */
    private static final String SPLIT = "\u241E";
    private final java.util.Map<UUID, Asked> asked = new java.util.concurrent.ConcurrentHashMap<>();

    /** Окна ввода для кланов: menu.clan-dialogs. / Input windows for clans. */
    boolean clanDialogs(Player player) {
        // style: dialog на старом сервере окон не даёт — тогда сразу чат / style: dialog can't make windows on an old server — chat at once
        return this.config.getBoolean("clan-dialogs", true) && this.dialogs(player) && serverDialogs(minecraftVersion());
    }

    /**
     * Спросить в окне: поля inputs с ключами f0, f1…; ответ получает action (в потоке игрока), «Назад» — back.
     * Окно не показалось — fallback (вопрос в чате).
     * Ask in a window: fields f0, f1…; action gets the answer (on the player's thread), Back runs back. No window — fallback (chat).
     */
    void ask(Player player, String title, String body, List<JsonObject> inputs, Runnable back, java.util.function.Consumer<String[]> action, Runnable fallback) {
        String token = Long.toString(java.util.concurrent.ThreadLocalRandom.current().nextLong(Long.MAX_VALUE), 36);
        UUID uuid = player.getUniqueId();
        this.asked.put(uuid, new Asked(token, inputs.size(), action, back, System.currentTimeMillis() + 600_000L));
        StringBuilder template = new StringBuilder(this.label()).append(" answer ").append(token).append(' ');
        for (int i = 0; i < inputs.size(); i++) {
            template.append(i == 0 ? "" : SPLIT).append("$(f").append(i).append(')');
        }
        this.formWindow(player, title, body, inputs, template.toString(), this.label() + " back " + token, () -> {
            this.asked.remove(uuid);
            fallback.run();
        });
    }

    private void answered(Player player, String[] args, boolean back) {
        Asked question = args.length < 2 ? null : this.asked.get(player.getUniqueId());
        if (question == null || !question.token().equals(args[1]) || !this.asked.remove(player.getUniqueId(), question)
                || question.until() < System.currentTimeMillis()) {
            return;
        }
        if (back) {
            question.back().run();
            return;
        }
        // игра экранирует кавычки и \ в полях / the game escapes quotes and \ in the fields
        String text = String.join(" ", java.util.Arrays.copyOfRange(args, 2, args.length)).replaceAll("\\\\(.)", "$1");
        String[] values = java.util.Arrays.copyOf(text.split(SPLIT, -1), question.fields());
        for (int i = 0; i < values.length; i++) {
            values[i] = values[i] == null ? "" : values[i].trim();
        }
        question.action().accept(values);
    }

    /** Команда меню (для кнопки «Назад»). / The menu command (for the Back button). */
    String menuCommand() {
        return this.label() + " previous";
    }

    /** Кнопка с командой игрока. / A button running a player command. */
    JsonObject commandButton(String label, String tooltip, String command) {
        return this.button(label, tooltip, runCommand(command), Math.max(40, Math.min(1024, this.config.getInt("button-width", 150))));
    }

    /** Кнопка, открывающая окно с полями: команда с $(ключ). / A button with a dynamic command. */
    JsonObject templateButton(String label, String template) {
        JsonObject action = new JsonObject();
        action.addProperty("type", "minecraft:dynamic/run_command");
        action.addProperty("template", template);
        return this.button(label, null, action, 150);
    }

    static JsonObject textInput(String key, String label, String initial) {
        return textInput(key, label, initial, 48);
    }

    static JsonObject textInput(String key, String label, String initial, int length) {
        JsonObject input = new JsonObject();
        input.addProperty("type", "minecraft:text");
        input.addProperty("key", key);
        input.add("label", component(label));
        input.addProperty("width", 200);
        input.addProperty("max_length", length);
        if (initial != null && !initial.isEmpty()) {
            input.addProperty("initial", initial.length() > length ? initial.substring(0, length) : initial);
        }
        return input;
    }

    /** Выбор из списка: варианты [id, подпись]. / A choice from a list: options [id, label]. */
    static JsonObject optionInput(String key, String label, List<String[]> options) {
        JsonObject input = new JsonObject();
        input.addProperty("type", "minecraft:single_option");
        input.addProperty("key", key);
        input.add("label", component(label));
        input.addProperty("width", 200);
        JsonArray list = new JsonArray();
        for (int i = 0; i < options.size(); i++) {
            JsonObject option = new JsonObject();
            option.addProperty("id", options.get(i)[0]);
            option.add("display", component(options.get(i)[1]));
            if (i == 0) {
                option.addProperty("initial", true);
            }
            list.add(option);
        }
        input.add("options", list);
        return input;
    }

    /** Окно: заголовок, текст, кнопки, внизу «Назад» (back — команда). / A window: title, text, buttons, Back at the bottom. */
    void window(Player player, String title, String body, List<JsonObject> buttons, String back) {
        JsonObject dialog = new JsonObject();
        dialog.addProperty("type", "minecraft:multi_action");
        dialog.add("title", component(title));
        JsonArray bodies = new JsonArray();
        if (body != null && !body.isBlank()) {
            bodies.add(message(body));
        }
        dialog.add("body", bodies);
        JsonArray actions = new JsonArray();
        buttons.forEach(actions::add);
        if (actions.isEmpty()) {
            actions.add(this.commandButton(this.plugin.lang().get(player, "menu-back"), null, back));
        }
        dialog.add("actions", actions);
        dialog.addProperty("columns", Math.max(1, Math.min(4, this.config.getInt("columns", 2))));
        JsonObject exit = new JsonObject();
        exit.add("label", component(this.plugin.lang().get(player, "menu-back")));
        exit.addProperty("width", Math.max(40, Math.min(1024, this.config.getInt("button-width", 150))));
        exit.add("action", runCommand(back));
        dialog.add("exit_action", exit);
        this.show(player, new GsonBuilder().disableHtmlEscaping().create().toJson(dialog), () -> { });
    }

    /** Окно с полями и кнопкой «Подтвердить» (template — команда с $(ключ)). / A form window. */
    void formWindow(Player player, String title, String body, List<JsonObject> inputs, String template, String back) {
        this.formWindow(player, title, body, inputs, template, back, () -> { });
    }

    private void formWindow(Player player, String title, String body, List<JsonObject> inputs, String template, String back, Runnable fallback) {
        JsonObject dialog = new JsonObject();
        dialog.addProperty("type", "minecraft:confirmation");
        dialog.add("title", component(title));
        JsonArray bodies = new JsonArray();
        if (body != null && !body.isBlank()) {
            bodies.add(message(body));
        }
        dialog.add("body", bodies);
        JsonArray list = new JsonArray();
        inputs.forEach(list::add);
        dialog.add("inputs", list);
        dialog.add("yes", this.templateButton(this.plugin.lang().get(player, "menu-confirm"), template));
        dialog.add("no", this.button(this.plugin.lang().get(player, "menu-back"), null, runCommand(back), 150));
        this.show(player, new GsonBuilder().disableHtmlEscaping().create().toJson(dialog), fallback);
    }

    /**
     * Показать окно: сначала напрямую пакетом (Paper, Mojang-имена), затем ванильной командой /dialog, иначе fallback.
     * Show the window: first directly as a packet (Paper, Mojang names), then the vanilla /dialog command, otherwise fallback.
     */
    void show(Player player, String json, Runnable fallback) {
        this.plugin.tasks().player(player, () -> {
            try {
                sendPacket(player, json);
                return;
            } catch (Throwable throwable) {
                this.why("direct dialog failed: " + reason(throwable));
            }
            this.plugin.tasks().global(() -> {
                boolean shown;
                try {
                    shown = Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "minecraft:dialog show " + player.getUniqueId() + " " + json);
                } catch (RuntimeException exception) {
                    shown = false;
                    this.why("the /dialog command failed: " + reason(exception));
                }
                if (!shown) {
                    this.plugin.tasks().player(player, fallback);
                }
            });
        });
    }

    /** Самая глубокая причина ошибки. / The deepest cause of an error. */
    static String reason(Throwable throwable) {
        Throwable cause = throwable;
        while (cause.getCause() != null && cause.getCause() != cause) {
            cause = cause.getCause();
        }
        return cause.getClass().getSimpleName() + ": " + cause.getMessage();
    }

    /** Окно-диалог пакетом ClientboundShowDialogPacket (Paper 1.21.6+). / A dialog window as a packet. */
    static void sendPacket(Player player, String json) throws Exception {
        ClassLoader loader = Bukkit.getServer().getClass().getClassLoader();
        Class<?> dialogType = Class.forName("net.minecraft.server.dialog.Dialog", true, loader);
        Object codec = dialogType.getField("DIRECT_CODEC").get(null);
        Class<?> dynamicOps = Class.forName("com.mojang.serialization.DynamicOps", true, loader);
        Object jsonOps = Class.forName("com.mojang.serialization.JsonOps", true, loader).getField("INSTANCE").get(null);
        Object server = Class.forName("net.minecraft.server.MinecraftServer", true, loader).getMethod("getServer").invoke(null);
        Object registries = server.getClass().getMethod("registryAccess").invoke(server);
        Object ops = null;
        for (java.lang.reflect.Method method : Class.forName("net.minecraft.resources.RegistryOps", true, loader).getMethods()) {
            if (method.getName().equals("create") && method.getParameterCount() == 2
                    && java.lang.reflect.Modifier.isStatic(method.getModifiers()) && method.getParameterTypes()[1].isInstance(registries)) {
                ops = method.invoke(null, jsonOps, registries);
                break;
            }
        }
        if (ops == null) {
            throw new IllegalStateException("RegistryOps.create not found");
        }
        Object element = Class.forName("com.google.gson.JsonParser", true, loader).getMethod("parseString", String.class).invoke(null, json);
        Object result = Class.forName("com.mojang.serialization.Decoder", true, loader).getMethod("parse", dynamicOps, Object.class)
                .invoke(codec, ops, element);
        Class<?> dataResult = Class.forName("com.mojang.serialization.DataResult", true, loader);
        Object error = dataResult.getMethod("error").invoke(result);
        if (error instanceof java.util.Optional<?> optional && optional.isPresent()) {
            Object partial = optional.get();
            throw new IllegalArgumentException(String.valueOf(partial.getClass().getMethod("message").invoke(partial)));
        }
        Object dialog = ((java.util.Optional<?>) dataResult.getMethod("result").invoke(result)).orElseThrow();
        Class<?> holderType = Class.forName("net.minecraft.core.Holder", true, loader);
        Object holder = holderType.getMethod("direct", Object.class).invoke(null, dialog);
        Object packet = Class.forName("net.minecraft.network.protocol.common.ClientboundShowDialogPacket", true, loader)
                .getConstructor(holderType).newInstance(holder);
        Object handle = player.getClass().getMethod("getHandle").invoke(player);
        Object connection = handle.getClass().getField("connection").get(handle);
        Class<?> packetType = Class.forName("net.minecraft.network.protocol.Packet", true, loader);
        java.lang.reflect.Method send = null;
        for (Class<?> type = connection.getClass(); type != null && send == null; type = type.getSuperclass()) {
            try {
                send = type.getMethod("send", packetType);
            } catch (NoSuchMethodException ignored) {
                // ищем выше / look higher
            }
        }
        if (send == null) {
            throw new IllegalStateException("connection.send not found");
        }
        send.invoke(connection, packet);
    }

    private String label() {
        return this.registered.isEmpty() ? this.commandName("ibmenu") : this.registered.get(0).getName();
    }

    static JsonElement component(String legacy) {
        net.md_5.bungee.api.chat.BaseComponent[] parts = net.md_5.bungee.api.chat.TextComponent.fromLegacyText(legacy == null ? "" : legacy);
        return JsonParser.parseString(net.md_5.bungee.chat.ComponentSerializer.toString(parts));
    }

    private static JsonObject runCommand(String command) {
        JsonObject action = new JsonObject();
        action.addProperty("type", "minecraft:run_command");
        action.addProperty("command", command);
        return action;
    }

    private JsonObject button(String label, String tooltip, JsonObject action, int width) {
        JsonObject button = new JsonObject();
        button.add("label", component(label));
        if (tooltip != null && !tooltip.isBlank()) {
            button.add("tooltip", component(tooltip));
        }
        button.addProperty("width", width);
        button.add("action", action);
        return button;
    }

    private static JsonObject message(String text) {
        JsonObject body = new JsonObject();
        body.addProperty("type", "minecraft:plain_message");
        body.add("contents", component(text));
        body.addProperty("width", 300);
        return body;
    }

    /** JSON окна главного меню или раздела админа. / JSON of the main or admin dialog. */
    String dialog(Player player, boolean admin, String header) {
        String label = this.label();
        int width = Math.max(40, Math.min(1024, this.config.getInt("button-width", 150)));
        JsonObject dialog = new JsonObject();
        dialog.addProperty("type", "minecraft:multi_action");
        dialog.add("title", component(this.plugin.lang().get(player, admin ? "mm-admin-title" : "menu-title")));
        JsonArray body = new JsonArray();
        body.add(message(header));
        dialog.add("body", body);
        JsonArray actions = new JsonArray();
        for (Button button : this.buttons(admin)) {
            if (!this.visible(player, button) || this.leadsHome(button)) {
                continue;
            }
            String color = button.color().isBlank() ? "" : com.igrobar.ibeconomy.util.Text.color(button.color());
            String about = this.about(player, button);
            String form = button.inputs().isEmpty() ? null : this.plugin.lang().get(player, "menu-form-hint");
            String hint = about == null ? form : form == null ? about : about + "\n" + form;
            actions.add(this.button(color + this.label(player, button), hint, runCommand(label + " click " + button.id()), width));
        }
        if (admin) {
            actions.add(this.button(this.plugin.lang().get(player, "menu-back"), null, runCommand(label + " previous"), width));
        } else {
            if (this.adminAllowed(player)) {
                actions.add(this.button(this.plugin.lang().get(player, "menu-admin"), null, runCommand(label + " section"), width));
            }
            if (this.hasBack(player) || this.plugin.extras().customMenus().homeFor(player) != null) {
                actions.add(this.button(this.plugin.lang().get(player, "menu-back"), null, runCommand(label + " previous"), width));
            }
        }
        dialog.add("actions", actions);
        dialog.addProperty("columns", Math.max(1, Math.min(4, this.config.getInt("columns", 2))));
        JsonObject exit = new JsonObject();
        exit.add("label", component(this.plugin.lang().get(player, "menu-close")));
        exit.addProperty("width", width);
        dialog.add("exit_action", exit);
        return new GsonBuilder().disableHtmlEscaping().create().toJson(dialog);
    }

    /** JSON окна с полями (перевод, выдать деньги...). / JSON of a form window (pay, give money...). */
    String form(Player player, Button button) {
        String label = this.label();
        JsonObject dialog = new JsonObject();
        dialog.addProperty("type", "minecraft:confirmation");
        dialog.add("title", component(this.title(player, button)));
        JsonArray inputs = new JsonArray();
        StringBuilder template = new StringBuilder(label + " run " + button.id());
        for (String key : button.inputs()) {
            JsonObject input = new JsonObject();
            input.addProperty("type", "minecraft:text");
            input.addProperty("key", key.replaceAll("[^a-z0-9_]", "_"));
            String text = this.plugin.lang().get(player, "menu-input-" + key);
            input.add("label", component(text.equals("menu-input-" + key) ? key : text));
            input.addProperty("width", 200);
            input.addProperty("max_length", TEXT_INPUTS.contains(key) ? 100 : 48);
            inputs.add(input);
            template.append(" $(").append(key.replaceAll("[^a-z0-9_]", "_")).append(')');
        }
        dialog.add("inputs", inputs);
        JsonObject yesAction = new JsonObject();
        yesAction.addProperty("type", "minecraft:dynamic/run_command");
        yesAction.addProperty("template", template.toString());
        dialog.add("yes", this.button(this.plugin.lang().get(player, "menu-confirm"), null, yesAction, 150));
        dialog.add("no", this.button(this.plugin.lang().get(player, "menu-back"), null, runCommand(label + " previous"), 150));
        return new GsonBuilder().disableHtmlEscaping().create().toJson(dialog);
    }

    // ------------------------------------------------------------------ chest

    /** Кнопок на одной странице сундука: 4 ряда по 7. / Buttons per chest page: 4 rows of 7. */
    static final int PER_PAGE = 28;

    void chest(Player player, boolean admin, String header) {
        this.chest(player, admin, header, 0);
    }

    /**
     * Меню-сундук. Больше 28 кнопок — страницы со стрелками внизу (1.4.5); 28 и меньше — без стрелок.
     * The chest menu. More than 28 buttons — pages with arrows at the bottom (1.4.5); 28 or fewer — no arrows.
     */
    void chest(Player player, boolean admin, String header, int page) {
        List<Button> shown = new ArrayList<>();
        for (Button button : this.buttons(admin)) {
            if (this.visible(player, button) && !this.leadsHome(button)) {
                shown.add(button);
            }
        }
        int pages = Math.max(1, (shown.size() + PER_PAGE - 1) / PER_PAGE);
        int current = Math.max(0, Math.min(page, pages - 1));
        List<Button> onPage = shown.subList(current * PER_PAGE, Math.min(shown.size(), (current + 1) * PER_PAGE));
        int buttonRows = pages > 1 ? 4 : Math.max(1, Math.min(4, (onPage.size() + 6) / 7));
        int rows = buttonRows + 2;
        String title = this.plugin.lang().get(player, admin ? "mm-admin-title" : "menu-title");
        if (pages > 1) {
            title = title + " " + (current + 1) + "/" + pages;
        }
        Menu menu = new Menu(rows, title).noHome();
        List<String> lore = new ArrayList<>(List.of(header.split("\n")));
        menu.set(4, Menu.head(player.getUniqueId(), "§f" + player.getName(), lore), null);
        for (int i = 0; i < onPage.size() && i < buttonRows * 7; i++) {
            Button button = onPage.get(i);
            int slot = (1 + i / 7) * 9 + 1 + i % 7;
            String color = button.color().isBlank() ? "§e" : com.igrobar.ibeconomy.util.Text.color(button.color());
            menu.set(slot, this.tooltip(player, button).on(this.icon(button), color + this.label(player, button)), click -> {
                player.closeInventory();
                this.plugin.tasks().player(player, () -> this.press(player, button, false));
            });
        }
        int last = (rows - 1) * 9;
        menu.set(last + 4, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "menu-close"), List.of()), click -> player.closeInventory());
        // 1.5.4: «Назад» — в окно, откуда пришли / Back — to the window the player came from
        if (this.hasBack(player) || admin || this.plugin.extras().customMenus().homeFor(player) != null) {
            menu.set(last + 3, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> {
                if (admin && !this.hasBack(click.player())) {
                    this.open(click.player(), false);
                } else {
                    this.back(click.player());
                }
            });
        }
        if (!admin && this.adminAllowed(player)) {
            menu.set(last + 5, new Look(this.plugin, player).gap().text("menu-admin-lore").click("look-open").on(Material.COMMAND_BLOCK, this.plugin.lang().get(player, "menu-admin")), click -> {
                this.cameFrom(click.player(), "menu");
                this.open(click.player(), true);
            });
        }
        if (pages > 1) {
            // стрелки страниц по краям нижнего ряда / page arrows at the edges of the bottom row
            List<String> pageLore = List.of(this.plugin.lang().get(player, "menu-page", "%page%", String.valueOf(current + 1),
                    "%pages%", String.valueOf(pages)));
            if (current > 0) {
                menu.set(last, Menu.item(Material.SPECTRAL_ARROW, this.plugin.lang().get(player, "menu-previous"), pageLore),
                        click -> this.chest(player, admin, header, current - 1));
            }
            if (current < pages - 1) {
                menu.set(last + 8, Menu.item(Material.SPECTRAL_ARROW, this.plugin.lang().get(player, "menu-next"), pageLore),
                        click -> this.chest(player, admin, header, current + 1));
            }
        }
        menu.open(player);
    }

    // ------------------------------------------------------------------ clicks

    /**
     * Нажатие кнопки. dialog — из окна-диалога: кнопка с полями открывает форму; из сундука — действие или подсказка в чат.
     * A button press. From a dialog a button with inputs opens a form; from a chest — the action or a chat suggestion.
     */
    void press(Player player, Button button, boolean dialog) {
        if (!this.visible(player, button) || (button.admin() && !this.adminAllowed(player))) {
            this.send(player, "no-permission");
            return;
        }
        this.cameFrom(player, button.admin() ? "admin" : "menu");
        if (dialog && !button.inputs().isEmpty() && !button.command().isBlank()) {
            this.show(player, this.form(player, button), () -> this.press(player, button, false));
            return;
        }
        if (!button.action().isBlank()) {
            if (dialog && DialogScreens.open(this.plugin, player, button.action())) {
                return;
            }
            if (!Actions.run(this.plugin, player, button.action())) {
                this.send(player, "menu-unknown-button", "%button%", button.key());
            }
            return;
        }
        if (button.command().isBlank()) {
            return;
        }
        if (!button.inputs().isEmpty()) {
            if (this.plugin.extras().windows().on()) {
                // 1.5.7: игрока выбирают кликом по голове, сумму спрашивает чат / the player is picked by a head, the chat asks for the amount
                this.plugin.extras().windows().fields(player, this.title(player, button), button.inputs(), key -> this.inputName(player, key),
                        values -> this.submit(player, button, values), button.admin() ? p -> this.open(p, true) : p -> this.open(p, false));
                return;
            }
            // сундук: команда в строку чата, игрок дописывает / chest: the command goes into the chat line
            String command = button.command();
            int brace = command.indexOf('{');
            String prefix = (brace < 0 ? command : command.substring(0, brace)).trim();
            Actions.suggest(this.plugin, player, List.<String[]>of(new String[] {this.title(player, button), "/" + prefix + " "}));
            return;
        }
        this.perform(player, button.command());
    }

    /** Форма отправлена: проверить поля и выполнить команду кнопки. / A form is sent: check the inputs and run the command. */
    void submit(Player player, Button button, String[] values) {
        if (!this.visible(player, button) || (button.admin() && !this.adminAllowed(player)) || button.command().isBlank()) {
            this.send(player, "no-permission");
            return;
        }
        String command = button.command();
        List<String> inputs = button.inputs();
        for (int i = 0; i < inputs.size(); i++) {
            String key = inputs.get(i);
            boolean lastText = i == inputs.size() - 1 && TEXT_INPUTS.contains(key);
            String value = lastText ? String.join(" ", java.util.Arrays.copyOfRange(values, Math.min(i, values.length), values.length)).trim()
                    : i < values.length ? values[i].trim() : "";
            if (value.isEmpty() || !(lastText ? SAFE_TEXT : SAFE).matcher(value).matches()) {
                this.send(player, "menu-bad-input", "%field%", this.inputName(player, key));
                return;
            }
            command = command.replace("{" + key + "}", value);
        }
        this.perform(player, command);
    }

    private String inputName(Player player, String key) {
        String text = this.plugin.lang().get(player, "menu-input-" + key);
        return text.equals("menu-input-" + key) ? key : text;
    }

    private void perform(Player player, String command) {
        String line = command.startsWith("/") ? command.substring(1) : command;
        player.performCommand(line.replace("%player%", player.getName()));
    }

    // ------------------------------------------------------------------ command

    @Override
    public List<BaseCommand> commands() {
        MainMenu menu = this;
        // 1.5.4: /ibm — меню карты, где стоит игрок; нет своего — меню экономики / the menu of the player's map; none — the economy menu
        List<String> aliases = new ArrayList<>(this.commandAliases(List.of()));
        if (aliases.stream().noneMatch(alias -> alias.equalsIgnoreCase("ibm")) && !this.plugin.extras().customMenus().exists("main")) {
            aliases.add("ibm");
        }
        return List.of(new BaseCommand(this.plugin, this.commandName("ibmenu"), aliases, "ibeconomy.menu") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0 && label.toLowerCase(Locale.ROOT).endsWith("ibm")) {
                    String map = menu.plugin.extras().customMenus().homeFor(player);
                    if (map != null) {
                        menu.plugin.extras().customMenus().open(player, map, false, false);
                        return;
                    }
                }
                String sub = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
                switch (sub) {
                    case "admin" -> menu.open(player, true);
                    case "section" -> {
                        menu.cameFrom(player, "menu");
                        menu.open(player, true);
                    }
                    case "previous" -> menu.back(player);
                    case "form" -> {
                        // окно с полями из DialogScreens / a form window from DialogScreens
                        if (args.length < 2 || !DialogScreens.form(this.plugin, player, args[1].toLowerCase(Locale.ROOT))) {
                            this.send(sender, "menu-unknown-button", "%button%", args.length < 2 ? "" : args[1]);
                        }
                    }
                    case "answer" -> menu.answered(player, args, false);
                    case "back" -> menu.answered(player, args, true);
                    case "open" -> {
                        // окно функции, если есть, иначе обычное действие / the feature's window, otherwise the normal action
                        if (args.length >= 2 && !DialogScreens.open(this.plugin, player, args[1]) && !Actions.run(this.plugin, player, args[1])) {
                            this.send(sender, "menu-unknown-button", "%button%", args[1]);
                        }
                    }
                    case "chest" -> {
                        if (args.length >= 2 && !Actions.run(this.plugin, player, args[1])) {
                            this.send(sender, "menu-unknown-button", "%button%", args[1]);
                        }
                    }
                    case "debug" -> {
                        if (!menu.adminAllowed(player)) {
                            this.send(sender, "no-permission");
                            return;
                        }
                        // что видит плагин: версия, клиент, стиль, итог / what the plugin sees
                        sender.sendMessage("§7menu: version §f" + minecraftVersion() + "§7, dialogs on server: §f" + serverDialogs(minecraftVersion())
                                + "§7, client protocol: §f" + clientProtocol(player.getUniqueId()) + "§7, bedrock: §f" + BedrockMenus.bedrock(player.getUniqueId())
                                + "§7, style: §f" + menu.config.getString("style", "chest") + "§7, window: §f" + menu.useDialog(player));
                    }
                    case "click", "run" -> {
                        Button button = args.length < 2 ? null : menu.find(args[1].toLowerCase(Locale.ROOT));
                        if (button == null) {
                            this.send(sender, "menu-unknown-button", "%button%", args.length < 2 ? "" : args[1]);
                        } else if (sub.equals("click")) {
                            menu.press(player, button, menu.useDialog(player));
                        } else {
                            menu.submit(player, button, java.util.Arrays.copyOfRange(args, 2, args.length));
                        }
                    }
                    default -> menu.open(player, false);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 && sender instanceof Player player && menu.adminAllowed(player) ? List.of("admin") : List.of();
            }
        });
    }
}

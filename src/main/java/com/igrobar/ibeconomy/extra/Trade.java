package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

/**
 * Безопасный обмен /trade: общее окно, у каждого своя половина для предметов и денег.
 * Любое изменение снимает оба подтверждения; обмен проходит, только когда подтвердили оба.
 * Safe /trade: a shared window, each player has a half for items and money.
 * Any change clears both confirmations; the trade runs only when both have confirmed.
 */
public final class Trade extends Feature implements Listener {
    private static final int[] LEFT = slots(0);
    private static final int[] RIGHT = slots(5);
    private static final int[] LEFT_ADD = {36, 37, 38};
    private static final int[] RIGHT_ADD = {42, 43, 44};
    private static final int LEFT_CUSTOM = 39, RIGHT_CUSTOM = 41;
    private static final int LEFT_MONEY = 45, RIGHT_MONEY = 53;
    private static final int LEFT_OK = 47, RIGHT_OK = 51;
    private static final int CANCEL = 49;

    private record Request(UUID from, long until) {
    }

    private final Map<UUID, Request> requests = new ConcurrentHashMap<>();
    private final Map<UUID, Session> sessions = new ConcurrentHashMap<>();

    public Trade(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "trade";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    private static int[] slots(int column) {
        int[] result = new int[16];
        for (int row = 0, i = 0; row < 4; row++) {
            for (int c = 0; c < 4; c++) {
                result[i++] = row * 9 + column + c;
            }
        }
        return result;
    }

    // ------------------------------------------------------------------ session

    /** Окно обмена двух игроков. / Trade window of two players. */
    final class Session implements InventoryHolder {
        final Player left;
        final Player right;
        final Currency currency;
        final Inventory inventory;
        BigDecimal leftMoney = BigDecimal.ZERO;
        BigDecimal rightMoney = BigDecimal.ZERO;
        boolean leftOk;
        boolean rightOk;
        boolean finished;
        UUID reopening;
        /** 1.5.0: карты игроков при открытии: вещи возвращаются только туда. / The players' maps at opening: items only go back there. */
        final String leftMap;
        final String rightMap;

        Session(Player left, Player right, Currency currency) {
            this.left = left;
            this.right = right;
            this.currency = currency;
            this.leftMap = Trade.this.mapOf(left);
            this.rightMap = Trade.this.mapOf(right);
            String title = Trade.this.plugin.lang().get(left, "trade-title", "%left%", left.getName(), "%right%", right.getName());
            this.inventory = Bukkit.createInventory(this, 54, title.length() > 64 ? title.substring(0, 64) : title);
            this.redraw();
        }

        @Override
        public Inventory getInventory() {
            return this.inventory;
        }

        boolean isLeft(Player player) {
            return player.getUniqueId().equals(this.left.getUniqueId());
        }

        Player other(Player player) {
            return this.isLeft(player) ? this.right : this.left;
        }

        void changed() {
            this.leftOk = false;
            this.rightOk = false;
            this.redraw();
        }

        void redraw() {
            var lang = Trade.this.plugin.lang();
            ItemStack glass = Menu.item(Material.BLACK_STAINED_GLASS_PANE, " ", List.of());
            for (int row = 0; row < 6; row++) {
                this.inventory.setItem(row * 9 + 4, glass);
            }
            this.inventory.setItem(46, glass);
            this.inventory.setItem(48, glass);
            this.inventory.setItem(50, glass);
            this.inventory.setItem(52, glass);
            this.inventory.setItem(40, glass);
            List<String> steps = Trade.this.steps();
            for (int i = 0; i < 3; i++) {
                String step = i < steps.size() ? steps.get(i) : null;
                if (step == null) {
                    this.inventory.setItem(LEFT_ADD[i], glass);
                    this.inventory.setItem(RIGHT_ADD[i], glass);
                    continue;
                }
                BigDecimal value = Money.parse(step);
                String name = "§a+" + (value == null ? step : this.currency.format(this.currency.scale(value)));
                this.inventory.setItem(LEFT_ADD[i], button(Material.GOLD_NUGGET, name, List.of(lang.get(this.left, "trade-add-lore"))));
                this.inventory.setItem(RIGHT_ADD[i], button(Material.GOLD_NUGGET, name, List.of(lang.get(this.right, "trade-add-lore"))));
            }
            this.inventory.setItem(LEFT_CUSTOM, button(Material.NAME_TAG, lang.get(this.left, "trade-custom"), List.of(lang.get(this.left, "paymenu-custom-lore"))));
            this.inventory.setItem(RIGHT_CUSTOM, button(Material.NAME_TAG, lang.get(this.right, "trade-custom"), List.of(lang.get(this.right, "paymenu-custom-lore"))));
            this.inventory.setItem(LEFT_MONEY, button(Material.GOLD_INGOT, lang.get(this.left, "trade-money", "%player%", this.left.getName(),
                    "%amount%", this.currency.format(this.leftMoney)), List.of(lang.get(this.left, "trade-money-lore"))));
            this.inventory.setItem(RIGHT_MONEY, button(Material.GOLD_INGOT, lang.get(this.right, "trade-money", "%player%", this.right.getName(),
                    "%amount%", this.currency.format(this.rightMoney)), List.of(lang.get(this.right, "trade-money-lore"))));
            this.inventory.setItem(LEFT_OK, okItem(this.left, this.leftOk));
            this.inventory.setItem(RIGHT_OK, okItem(this.right, this.rightOk));
            this.inventory.setItem(CANCEL, button(Material.BARRIER, lang.get(this.left, "trade-cancel"), List.of()));
        }

        private static ItemStack button(Material material, String name, List<String> lore) {
            return Look.signed(Menu.item(material, name, lore));
        }

        private ItemStack okItem(Player owner, boolean ok) {
            var lang = Trade.this.plugin.lang();
            return button(ok ? Material.LIME_WOOL : Material.RED_WOOL,
                    lang.get(owner, ok ? "trade-ready" : "trade-not-ready", "%player%", owner.getName()),
                    List.of(lang.get(owner, "trade-ready-lore")));
        }
    }

    List<String> steps() {
        return this.config.isList("money-buttons") ? this.config.getStringList("money-buttons") : List.of("100", "1000", "10000");
    }

    Currency tradeCurrency() {
        return this.currency();
    }

    // ------------------------------------------------------------------ command

    @Override
    public List<BaseCommand> commands() {
        Trade feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("trade"), this.commandAliases(List.of("ibtrade")), "ibeconomy.trade") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0 && Windows.show(this.plugin, player, "trade", "")) {
                    return; // 1.5.7
                }
                if (args.length == 0) {
                    this.send(sender, "trade-usage", "%label%", label);
                    return;
                }
                String action = args[0].toLowerCase(Locale.ROOT);
                if (action.equals("accept")) {
                    feature.accept(player);
                } else if (action.equals("deny")) {
                    Request request = feature.requests.remove(player.getUniqueId());
                    this.send(player, request == null ? "trade-no-request" : "trade-denied");
                    Player from = request == null ? null : Bukkit.getPlayer(request.from());
                    if (from != null) {
                        feature.send(from, "trade-denied-other", "%player%", player.getName());
                    }
                } else {
                    feature.request(player, args[0], label);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    List<String> options = new ArrayList<>(players());
                    options.remove(sender.getName());
                    options.add("accept");
                    options.add("deny");
                    return options;
                }
                return List.of();
            }
        });
    }

    /** Карта, где игрок стоит прямо сейчас. / The map the player stands on right now. */
    String mapOf(Player player) {
        return this.plugin.service().groupOf(player);
    }

    private String problem(Player a, Player b) {
        if (this.sessions.containsKey(a.getUniqueId()) || this.sessions.containsKey(b.getUniqueId())) {
            return "trade-busy";
        }
        double distance = this.config.getDouble("max-distance", 32);
        if (distance > 0 && (!a.getWorld().equals(b.getWorld()) || a.getLocation().distanceSquared(b.getLocation()) > distance * distance)) {
            return "trade-too-far";
        }
        // 1.5.0: разные карты — обмена нет, даже при max-distance: 0 / different maps — no trade, even with max-distance: 0
        if (this.config.getBoolean("same-map", true) && !this.mapOf(a).equalsIgnoreCase(this.mapOf(b))) {
            return "trade-other-map";
        }
        return null;
    }

    void request(Player player, String targetName, String label) {
        Player target = Bukkit.getPlayerExact(targetName);
        if (target == null || !player.canSee(target)) {
            this.send(player, "player-not-found", "%player%", targetName);
            return;
        }
        if (target.equals(player)) {
            this.send(player, "trade-self");
            return;
        }
        String problem = this.problem(player, target);
        if (problem != null) {
            this.send(player, problem, "%distance%", String.valueOf((int) this.config.getDouble("max-distance", 32)));
            return;
        }
        this.requests.put(target.getUniqueId(), new Request(player.getUniqueId(), System.currentTimeMillis() + 60_000L));
        this.send(player, "trade-sent", "%player%", target.getName());
        var lang = this.plugin.lang();
        this.plugin.tasks().player(target, () -> {
            lang.send(target, "trade-request", "%player%", player.getName());
            TextComponent accept = new TextComponent(TextComponent.fromLegacyText(lang.get(target, "trade-button-accept")));
            accept.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " accept"));
            TextComponent deny = new TextComponent(TextComponent.fromLegacyText(lang.get(target, "trade-button-deny")));
            deny.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + label + " deny"));
            target.spigot().sendMessage(new BaseComponent[]{accept, new TextComponent("  "), deny});
        });
    }

    void accept(Player target) {
        Request request = this.requests.remove(target.getUniqueId());
        Player from = request == null ? null : Bukkit.getPlayer(request.from());
        if (request == null || request.until() < System.currentTimeMillis() || from == null) {
            this.send(target, "trade-no-request");
            return;
        }
        String problem = this.problem(from, target);
        if (problem != null) {
            this.send(target, problem, "%distance%", String.valueOf((int) this.config.getDouble("max-distance", 32)));
            return;
        }
        Session session = new Session(from, target, this.tradeCurrency());
        this.sessions.put(from.getUniqueId(), session);
        this.sessions.put(target.getUniqueId(), session);
        this.plugin.tasks().player(from, () -> from.openInventory(session.inventory));
        this.plugin.tasks().player(target, () -> target.openInventory(session.inventory));
    }

    // ------------------------------------------------------------------ clicks

    @EventHandler(priority = EventPriority.LOWEST)
    public void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof Session session) || !(event.getWhoClicked() instanceof Player player)) {
            return;
        }
        event.setCancelled(true); // всё перемещение делаем сами / we move items ourselves
        if (session.finished) {
            return;
        }
        boolean left = session.isLeft(player);
        Inventory clicked = event.getClickedInventory();
        if (clicked == null) {
            return;
        }
        if (clicked != session.inventory) {
            // свой инвентарь → своя половина / own inventory → own half
            ItemStack item = event.getCurrentItem();
            if (item == null || item.getType().isAir()) {
                return;
            }
            for (int slot : left ? LEFT : RIGHT) {
                ItemStack there = session.inventory.getItem(slot);
                if (there == null || there.getType().isAir()) {
                    session.inventory.setItem(slot, item.clone());
                    clicked.setItem(event.getSlot(), null);
                    session.changed();
                    return;
                }
            }
            this.send(player, "trade-full");
            return;
        }
        int slot = event.getRawSlot();
        int[] own = left ? LEFT : RIGHT;
        for (int mine : own) {
            if (mine == slot) {
                ItemStack item = session.inventory.getItem(slot);
                if (item != null && !item.getType().isAir()) {
                    this.plugin.extras().dupeWatch().explain(player.getUniqueId(), item);
                    Map<Integer, ItemStack> rest = player.getInventory().addItem(item.clone());
                    if (rest.isEmpty()) {
                        session.inventory.setItem(slot, null);
                    } else {
                        session.inventory.setItem(slot, rest.values().iterator().next());
                    }
                    session.changed();
                }
                return;
            }
        }
        if (slot == CANCEL) {
            this.cancel(session, player);
            return;
        }
        int[] adds = left ? LEFT_ADD : RIGHT_ADD;
        for (int i = 0; i < adds.length; i++) {
            if (adds[i] == slot && i < this.steps().size()) {
                BigDecimal step = Money.parse(this.steps().get(i));
                if (step != null && step.signum() > 0) {
                    this.offer(session, player, (left ? session.leftMoney : session.rightMoney).add(session.currency.scale(step)));
                }
                return;
            }
        }
        if (slot == (left ? LEFT_MONEY : RIGHT_MONEY)) {
            this.offer(session, player, BigDecimal.ZERO);
        } else if (slot == (left ? LEFT_CUSTOM : RIGHT_CUSTOM)) {
            this.plugin.extras().chatInput().ask(player, "trade-type-amount", text -> {
                BigDecimal value = Money.parse(text);
                if (value == null || value.signum() < 0) {
                    this.send(player, "invalid-amount", "%input%", text);
                } else if (!session.finished) {
                    this.offer(session, player, session.currency.scale(value));
                }
                if (!session.finished) {
                    player.openInventory(session.inventory);
                }
            }, "%currency%", session.currency.namePlural());
            session.reopening = player.getUniqueId();
            this.plugin.tasks().playerLater(player, player::closeInventory, 1L);
            // сумму так и не ввели — вернуть окно, чтобы вещи не зависли / no amount typed — reopen the window so items don't get stuck
            this.plugin.tasks().playerLater(player, () -> {
                if (!session.finished && player.isOnline() && player.getOpenInventory().getTopInventory().getHolder() != session) {
                    player.openInventory(session.inventory);
                }
            }, 61 * 20L);
        } else if (slot == (left ? LEFT_OK : RIGHT_OK)) {
            if (left) {
                session.leftOk = !session.leftOk;
            } else {
                session.rightOk = !session.rightOk;
            }
            session.redraw();
            if (session.leftOk && session.rightOk) {
                this.complete(session);
            }
        }
    }

    private void offer(Session session, Player player, BigDecimal amount) {
        if (amount.signum() > 0) {
            // те же защиты, что у /pay: твинки, просроченный кредит, лимит в сутки / same guards as /pay
            if (this.blocked(player) || !this.plugin.canSendMoney(player) || !session.currency.transferable()
                    || !this.plugin.extras().payLimit().allow(player, session.currency, amount)) {
                return;
            }
        }
        String group = this.plugin.service().groupOf(player.getUniqueId());
        BigDecimal balance = this.accounts().balance(player.getUniqueId(), session.currency, group);
        if (amount.compareTo(balance) > 0) {
            this.send(player, "result-not-enough", "%balance%", session.currency.format(balance));
            amount = session.currency.scale(balance.max(BigDecimal.ZERO));
        }
        if (session.isLeft(player)) {
            session.leftMoney = amount;
        } else {
            session.rightMoney = amount;
        }
        session.changed();
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDrag(InventoryDragEvent event) {
        if (event.getInventory().getHolder() instanceof Session) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        if (!(event.getInventory().getHolder() instanceof Session session) || !(event.getPlayer() instanceof Player player) || session.finished) {
            return;
        }
        if (player.getUniqueId().equals(session.reopening)) {
            session.reopening = null; // закрыли для ввода суммы / closed to type an amount
            return;
        }
        this.cancel(session, player);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.requests.remove(event.getPlayer().getUniqueId());
        Session session = this.sessions.get(event.getPlayer().getUniqueId());
        if (session != null && !session.finished) {
            this.cancel(session, event.getPlayer());
        }
    }

    /**
     * 1.5.0: игрок уходит на другую карту — обмен отменяется, пока он ещё здесь: вещи возвращаются на своей карте. Раньше можно было
     * положить вещи, нажать «своя сумма», уйти на другую карту и забрать их там.
     * 1.5.0: a player leaves for another map — the trade is cancelled while they are still here, items go back on their own map.
     */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        this.leaving(event.getPlayer(), event.getTo());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPortal(PlayerPortalEvent event) {
        this.leaving(event.getPlayer(), event.getTo());
    }

    /** Переход без телепорта (порталы модов). / A change without a teleport event (mod portals). */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onWorld(PlayerChangedWorldEvent event) {
        this.leaving(event.getPlayer(), event.getPlayer().getLocation());
    }

    private void leaving(Player player, org.bukkit.Location to) {
        Session session = this.sessions.get(player.getUniqueId());
        if (session == null || session.finished || to == null || to.getWorld() == null) {
            return;
        }
        String map = this.plugin.service().groupOfWorld(to.getWorld().getName());
        if (!map.equalsIgnoreCase(session.isLeft(player) ? session.leftMap : session.rightMap)) {
            this.cancel(session, player);
        }
    }

    /** Выключение сервера: вернуть вещи сразу, без планировщика. / Server stop: return items at once, without the scheduler. */
    public void shutdown() {
        for (Session session : new java.util.HashSet<>(this.sessions.values())) {
            if (session.finished) {
                continue;
            }
            session.finished = true;
            for (boolean leftSide : new boolean[]{true, false}) {
                Player owner = leftSide ? session.left : session.right;
                List<ItemStack> items = this.take(session, leftSide ? LEFT : RIGHT);
                try {
                    items.forEach(item -> this.plugin.extras().dupeWatch().explain(owner.getUniqueId(), item));
                    for (ItemStack rest : owner.getInventory().addItem(items.toArray(new ItemStack[0])).values()) {
                        owner.getWorld().dropItem(owner.getLocation(), rest);
                    }
                    owner.closeInventory();
                } catch (RuntimeException exception) {
                    this.plugin.getLogger().warning("Trade: could not return items to " + owner.getName() + ": " + exception.getMessage());
                }
            }
        }
        this.sessions.clear();
    }

    // ------------------------------------------------------------------ finish

    private List<ItemStack> take(Session session, int[] slots) {
        List<ItemStack> items = new ArrayList<>();
        for (int slot : slots) {
            ItemStack item = session.inventory.getItem(slot);
            if (item != null && !item.getType().isAir()) {
                items.add(item.clone());
            }
            session.inventory.setItem(slot, null);
        }
        return items;
    }

    /** map — карта, которой принадлежат вещи; игрок уже на другой или вышел — вещи ждут в /mail. / Items belong to map; elsewhere or offline — /mail. */
    private void give(Player player, List<ItemStack> items, String map) {
        if (items.isEmpty()) {
            return;
        }
        Auction auction = this.plugin.extras().auction();
        if (auction != null && auction.enabled() && (!player.isOnline() || !map.equalsIgnoreCase(this.mapOf(player)))) {
            for (ItemStack item : items) {
                auction.addMail(player.getUniqueId(), map, Signs.encode(item), player.getName(), "ah-reason-returned");
            }
            this.send(player, "ah-to-mail", "%map%", this.plugin.groupDisplayName(map, player));
            return;
        }
        this.plugin.tasks().player(player, () -> {
            items.forEach(item -> this.plugin.extras().dupeWatch().explain(player.getUniqueId(), item));
            for (ItemStack rest : player.getInventory().addItem(items.toArray(new ItemStack[0])).values()) {
                player.getWorld().dropItemNaturally(player.getLocation(), rest);
            }
        });
    }

    private void end(Session session) {
        session.finished = true;
        this.sessions.remove(session.left.getUniqueId(), session);
        this.sessions.remove(session.right.getUniqueId(), session);
        for (Player player : List.of(session.left, session.right)) {
            this.plugin.tasks().playerLater(player, () -> {
                if (player.getOpenInventory().getTopInventory().getHolder() == session) {
                    player.closeInventory();
                }
            }, 1L);
        }
    }

    /** Отмена: каждому вернуть его предметы. / Cancel: everyone gets their own items back. */
    void cancel(Session session, Player by) {
        if (session.finished) {
            return;
        }
        List<ItemStack> leftItems = this.take(session, LEFT);
        List<ItemStack> rightItems = this.take(session, RIGHT);
        this.end(session);
        this.give(session.left, leftItems, session.leftMap);
        this.give(session.right, rightItems, session.rightMap);
        this.send(session.other(by), "trade-cancelled-by", "%player%", by.getName());
        this.send(by, "trade-cancelled");
    }

    /** Оба подтвердили: деньги, потом предметы. / Both confirmed: money first, then items. */
    private void complete(Session session) {
        session.finished = true;
        BigDecimal leftMoney = session.leftMoney;
        BigDecimal rightMoney = session.rightMoney;
        Currency currency = session.currency;
        Player left = session.left;
        Player right = session.right;
        this.plugin.tasks().async(() -> {
            String leftGroup = this.plugin.service().groupOf(left.getUniqueId());
            String rightGroup = this.plugin.service().groupOf(right.getUniqueId());
            String failed = null;
            boolean leftPaid = false;
            if (!currency.storageGroup(leftGroup).equals(currency.storageGroup(rightGroup)) && (leftMoney.signum() > 0 || rightMoney.signum() > 0)) {
                failed = "trade-other-map";
            }
            if (failed == null && !this.plugin.extras().altGuard().allow(left, right.getUniqueId(), right.getName(), "trade")) {
                failed = "trade-alt-blocked";
            }
            if (failed == null && leftMoney.signum() > 0) {
                EconomyResult result = this.accounts().transfer(left.getUniqueId(), right.getUniqueId(), currency, leftGroup, rightGroup, leftMoney,
                        BigDecimal.ZERO, "trade " + left.getName() + " -> " + right.getName());
                if (result.success()) {
                    leftPaid = true;
                } else {
                    failed = "trade-money-failed";
                }
            }
            if (failed == null && rightMoney.signum() > 0) {
                EconomyResult result = this.accounts().transfer(right.getUniqueId(), left.getUniqueId(), currency, rightGroup, leftGroup, rightMoney,
                        BigDecimal.ZERO, "trade " + right.getName() + " -> " + left.getName());
                if (!result.success()) {
                    failed = "trade-money-failed";
                    if (leftPaid) {
                        // вернуть первый перевод / return the first transfer
                        this.accounts().transfer(right.getUniqueId(), left.getUniqueId(), currency, rightGroup, leftGroup, leftMoney,
                                BigDecimal.ZERO, "trade refund " + left.getName());
                    }
                }
            }
            String problem = failed;
            this.plugin.tasks().player(left, () -> {
                if (problem != null) {
                    // деньги не прошли — окно остаётся, подтверждения сняты / money failed — window stays, confirmations cleared
                    session.finished = false;
                    session.changed();
                    this.send(left, problem);
                    this.send(right, problem);
                    // кто-то закрыл окно, пока проверялись деньги, — вернуть вещи / someone closed the window meanwhile — return the items
                    for (Player player : List.of(left, right)) {
                        if (!player.isOnline() || player.getOpenInventory().getTopInventory().getHolder() != session) {
                            this.cancel(session, player);
                            break;
                        }
                    }
                    return;
                }
                List<ItemStack> leftItems = this.take(session, LEFT);
                List<ItemStack> rightItems = this.take(session, RIGHT);
                if (leftMoney.signum() > 0) {
                    this.plugin.extras().payLimit().add(left.getUniqueId(), currency, leftMoney);
                }
                if (rightMoney.signum() > 0) {
                    this.plugin.extras().payLimit().add(right.getUniqueId(), currency, rightMoney);
                }
                session.finished = false;
                this.end(session);
                this.give(right, leftItems, session.rightMap);
                this.give(left, rightItems, session.leftMap);
                this.send(left, "trade-done", "%player%", right.getName());
                this.send(right, "trade-done", "%player%", left.getName());
                this.plugin.getLogger().info("Trade " + left.getName() + " <-> " + right.getName() + ": " + leftItems.size() + " stacks + "
                        + leftMoney.toPlainString() + " / " + rightItems.size() + " stacks + " + rightMoney.toPlainString() + " " + currency.id());
            });
        });
    }
}

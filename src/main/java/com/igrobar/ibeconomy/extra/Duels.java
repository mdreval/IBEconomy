package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * 1.6.2: три варианта: kit — на китах сервера, свой инвентарь убран и возвращается; money — своими вещами, вещи остаются у обоих; all — и на инвентарь тоже.
 * Ставка — в любом, может быть 0. / Three ways: kit — with the server's kits, own things are put away and come back; money — with own things, both keep them;
 * all — for the inventory too. A stake in any of them, it may be 0.
 * 1.6.0: дуэли на ставку (pvp/duels.yml): спор двух игроков. Идут на арене для дуэлей, а если её нет — на обычной арене вместе со всеми. Победил только тот,
 * кто сам убил соперника: вмешался чужой — ставки возвращаются. Ничья, кик, остановка сервера — тоже.
 * 1.6.0: duels for a stake (pvp/duels.yml): a bet between two players. Fought in a duel arena, or in a common arena among the others when there is none. Only the
 * one who killed the rival himself wins: a stranger's kill returns the stakes. So do a draw, a kick and a server stop.
 */
public final class Duels extends Feature implements Listener {
    static final String FILE = "duels.yml";
    private static final String DATA = "duels-data.yml";

    static final List<String> MODES = List.of("kit", "money", "all");

    private record Call(UUID from, UUID to, BigDecimal stake, String currency, String mode, String kit, long until) {
    }

    static final class Duel {
        final UUID one;
        final UUID two;
        final String nameOne;
        final String nameTwo;
        final BigDecimal stake;
        final Currency currency;
        final String group;
        final String arena;
        final boolean own;
        final long ends;
        /** Админ пробует арену один: без соперника, ставок и топов. / An admin tries the arena alone: no rival, stakes or tops. */
        final boolean test;
        /** kit, money, all; у пробы — "". / kit, money, all; a try has "". */
        final String mode;
        final String kit;
        boolean over;
        /** Кто-то из двоих уже попал: выйти со ставкой больше нельзя. / One of the two has already landed a hit: no leaving with the stake any more. */
        volatile boolean fought;
        /** Последний удар между ними: давно не дрались — ничья. / The last hit between them: no fight for long — a draw. */
        volatile long hitAt = System.currentTimeMillis();
        volatile boolean warned;

        Duel(Player one, String rival, Currency currency, String group, Arenas.Arena arena, long ends) {
            this.one = one.getUniqueId();
            this.two = new UUID(0, 0);
            this.nameOne = one.getName();
            this.nameTwo = rival;
            this.stake = BigDecimal.ZERO;
            this.currency = currency;
            this.group = group;
            this.arena = arena.id;
            this.own = arena.duel;
            this.ends = ends;
            this.test = true;
            this.mode = "";
            this.kit = "";
        }

        Duel(Player one, Player two, String mode, String kit, BigDecimal stake, Currency currency, String group, Arenas.Arena arena, long ends) {
            this.one = one.getUniqueId();
            this.two = two.getUniqueId();
            this.nameOne = one.getName();
            this.nameTwo = two.getName();
            this.stake = stake;
            this.currency = currency;
            this.group = group;
            this.arena = arena.id;
            this.own = arena.duel;
            this.ends = ends;
            this.test = false;
            this.mode = mode;
            this.kit = kit == null ? "" : kit;
        }

        UUID other(UUID uuid) {
            return this.one.equals(uuid) ? this.two : this.one;
        }

        String name(UUID uuid) {
            return this.one.equals(uuid) ? this.nameOne : this.nameTwo;
        }
    }

    private final Map<UUID, Call> calls = new ConcurrentHashMap<>();
    private final Map<UUID, Duel> duels = new ConcurrentHashMap<>();
    private final Map<UUID, BigDecimal> chosen = new ConcurrentHashMap<>();
    private final java.util.Set<String> reserved = ConcurrentHashMap.newKeySet();
    private com.igrobar.ibeconomy.platform.Tasks.Handle timer;
    private boolean restored;

    public Duels(IBEconomy plugin) {
        super(plugin);
        this.kits = new DuelKits(plugin, this);
    }

    private final DuelKits kits;
    private boolean listening;

    DuelKits kits() {
        return this.kits;
    }

    /** Дерётся китом сервера. / Fights with a server kit. */
    boolean kitted(UUID uuid) {
        return this.kits.kitted(uuid);
    }

    /** Вариант дуэли игрока; null — не в дуэли или проба. / The way of the player's duel; null — not in a duel or a try. */
    String mode(UUID uuid) {
        Duel duel = this.duels.get(uuid);
        return duel == null || duel.test ? null : duel.mode;
    }

    /** Без регистра, ё = е. / Case is ignored. */
    static String plain(String text) {
        return Text.strip(Text.color(text)).trim().toLowerCase(java.util.Locale.ROOT).replace('ё', 'е');
    }

    /** Включённые варианты; киты — когда есть хоть один кит. / The ways that are on; kits — when there is at least one. */
    private List<String> modes(Player player) {
        return MODES.stream().filter(mode -> this.config.getBoolean("modes." + mode, true) && (!mode.equals("kit") || !this.kits.ids(player).isEmpty())).toList();
    }

    /** Вариант по слову команды: kit, киты… / The way by the command's word. */
    private String modeOf(Player player, String typed) {
        String word = plain(typed);
        return MODES.stream().filter(mode -> mode.equals(word) || plain(this.plugin.lang().get(player, "du-word-" + mode)).equals(word)).findFirst().orElse(null);
    }

    /** На что дерутся — словами: «киты сервера «Мечник», ставка 1000». / What the fight is for, in words. */
    private String what(CommandSender viewer, String mode, String kit, BigDecimal stake) {
        return this.plugin.lang().get(viewer, "du-what-" + mode + (stake.signum() > 0 ? "" : "-free"), "%stake%", this.currency().format(stake), "%kit%", mode.equals("kit") ? Text.strip(Text.color(this.kits.name(kit, viewer))) : "");
    }

    boolean commandAllowed(String command) {
        String bare = command.contains(":") ? command.substring(command.indexOf(':') + 1) : command;
        return this.list("kit-commands").stream().anyMatch(one -> one.replace("/", "").trim().equalsIgnoreCase(bare));
    }

    @Override
    protected String path() {
        return "duels";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void reloaded() {
        this.kits.load();
        if (!this.listening) {
            this.listening = true;
            Bukkit.getPluginManager().registerEvents(this.kits, this.plugin);
        }
        if (!this.completed) {
            this.completed = true;
            this.complete();
        }
        if (this.timer == null) {
            this.timer = this.plugin.tasks().globalTimer(this::tick, 20L, 20L);
        }
        if (!this.restored) {
            this.restored = true;
            this.plugin.tasks().globalLater(() -> this.plugin.tasks().async(this::restore), 60L);
        }
    }

    private boolean completed;

    /** Файл, созданный раньше: недостающие настройки дописываются, свои значения остаются. / A file made earlier: missing settings are added, own values stay. */
    private void complete() {
        File file = this.plugin.file(FILE);
        try (var defaults = this.plugin.getResource(FILE)) {
            com.igrobar.ibeconomy.config.ConfigUpgrade.appendMissing(defaults, file, List.of("leave-seconds", "idle-minutes", "modes", "kit-reward", "kit-reward-per-day", "kit-commands"));
            // пробные сборки: 5 секунд — мало, чтобы собрать вещи / the test builds: 5 seconds is too short to pick the items up
            String text = file.isFile() ? DataFile.read(file) : "";
            YamlConfiguration now = YamlConfiguration.loadConfiguration(file);
            for (String key : List.of("modes", "kit-reward", "kit-reward-per-day", "kit-commands")) {
                if (!this.config.isSet(key) && now.isSet(key)) {
                    this.config.set(key, now.get(key));
                }
            }
            if (!text.contains("собрать вещи")) {
                String next = text.replaceFirst("(?m)^return-seconds: 5[ \\t]*$", "# Победителю — столько секунд собрать вещи, потом возвращает. / The winner has so many seconds to pick the items up, then goes back.\nreturn-seconds: 10");
                if (!next.equals(text)) {
                    DataFile.save(this.plugin, file, next);
                    this.config.set("return-seconds", 10);
                }
            }
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning(FILE + ": " + exception.getMessage());
        }
    }

    boolean works(String group) {
        return this.enabled && this.worksOn(this.list("maps"), group);
    }

    List<String> duelMaps() {
        return this.enabled ? this.workMaps(this.list("maps")) : List.of();
    }

    /** Дерутся друг с другом на ставку. / Fight each other for a stake. */
    boolean pair(UUID one, UUID two) {
        Duel duel = this.duels.get(one);
        return duel != null && duel.other(one).equals(two);
    }

    /** Хотя бы один из двоих в дуэли, и не друг с другом: бить нельзя ни тому, ни другому. / At least one of the two is in a duel, and not with the other: neither may hit. */
    boolean apart(UUID one, UUID two) {
        return !this.duels.isEmpty() && !one.equals(two) && (this.busy(one) || this.busy(two)) && !this.pair(one, two) && this.config.getBoolean("protect", true);
    }

    // ------------------------------------------------------------------ strangers can't touch a duel, and a duelist can't touch strangers

    /** Кто взорвал кристалл или якорь. / Who blew up a crystal or an anchor. */
    private final Map<UUID, UUID> crystals = new ConcurrentHashMap<>();
    private volatile UUID anchorBy;
    private volatile long anchorAt;

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onSplash(org.bukkit.event.entity.PotionSplashEvent event) {
        if (!this.duels.isEmpty() && event.getEntity().getShooter() instanceof Player by) {
            for (org.bukkit.entity.LivingEntity target : List.copyOf(event.getAffectedEntities())) {
                if (target instanceof Player && this.apart(target.getUniqueId(), by.getUniqueId())) {
                    event.setIntensity(target, 0);
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onCloud(org.bukkit.event.entity.AreaEffectCloudApplyEvent event) {
        if (!this.duels.isEmpty() && event.getEntity().getSource() instanceof Player by) {
            event.getAffectedEntities().removeIf(target -> target instanceof Player && this.apart(target.getUniqueId(), by.getUniqueId()));
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onRod(org.bukkit.event.player.PlayerFishEvent event) {
        if (event.getState() == org.bukkit.event.player.PlayerFishEvent.State.CAUGHT_ENTITY && event.getCaught() instanceof Player caught && this.apart(caught.getUniqueId(), event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onAnchor(org.bukkit.event.player.PlayerInteractEvent event) {
        if (!this.duels.isEmpty() && event.getClickedBlock() != null && event.getClickedBlock().getType() == Material.RESPAWN_ANCHOR) {
            this.anchorBy = event.getPlayer().getUniqueId();
            this.anchorAt = System.currentTimeMillis();
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onBlast(org.bukkit.event.entity.EntityDamageEvent event) {
        if (this.duels.isEmpty()) {
            return;
        }
        if (event instanceof org.bukkit.event.entity.EntityDamageByEntityEvent hit) {
            if (hit.getEntity() instanceof org.bukkit.entity.EnderCrystal crystal) {
                Player by = Combat.attacker(hit.getDamager());
                if (by != null) {
                    if (this.crystals.size() > 200) {
                        this.crystals.clear();
                    }
                    this.crystals.put(crystal.getUniqueId(), by.getUniqueId());
                }
            } else if (hit.getEntity() instanceof Player victim && hit.getDamager() instanceof org.bukkit.entity.EnderCrystal crystal) {
                UUID by = this.crystals.get(crystal.getUniqueId());
                if (by != null && this.apart(victim.getUniqueId(), by)) {
                    event.setCancelled(true);
                }
            }
        } else if (event.getEntity() instanceof Player victim && event.getCause() == org.bukkit.event.entity.EntityDamageEvent.DamageCause.BLOCK_EXPLOSION) {
            UUID by = this.anchorBy;
            if (by != null && System.currentTimeMillis() - this.anchorAt < 1500 && this.apart(victim.getUniqueId(), by)) {
                event.setCancelled(true);
            }
        }
    }

    UUID rival(UUID uuid) {
        Duel duel = this.duels.get(uuid);
        return duel == null ? null : duel.other(uuid);
    }

    /** Идёт ли у него дуэль. / Whether he is in a duel. */
    boolean busy(UUID uuid) {
        return this.duels.containsKey(uuid);
    }

    // ------------------------------------------------------------------ windows

    void open(Player player, int page) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        String group = this.group(player.getUniqueId());
        if (!this.works(group)) {
            this.plugin.extras().liveEvents().notHere(player, this.duelMaps());
            return;
        }
        if (this.arenas(group).isEmpty()) {
            this.send(player, "du-no-arena");
            if (player.hasPermission("ibeconomy.admin")) {
                this.raw(player, "ar-none-admin");
            }
            return;
        }
        if (this.busy(player.getUniqueId())) {
            this.send(player, "du-you-busy");
            return;
        }
        List<Player> others = new ArrayList<>(Bukkit.getOnlinePlayers().stream().filter(one -> !one.equals(player) && group.equalsIgnoreCase(this.group(one.getUniqueId()))).map(Player.class::cast).toList());
        others.sort(java.util.Comparator.comparing(Player::getName, String.CASE_INSENSITIVE_ORDER));
        int at = Editor.page(page, others.size());
        WindowLooks looks = this.plugin.extras().windowLooks();
        boolean small = others.size() <= 7;
        Menu menu = looks.menu(player, "duel", small ? 4 : 6, "du-title");
        menu.set(4, new Look(this.plugin, player).gap().text("du-help").on(Material.BOOK, this.plugin.lang().get(player, "du-help-name")), null);
        if (others.isEmpty()) {
            menu.set(13, new Look(this.plugin, player).gap().text("du-nobody-lore").on(Material.GRAY_DYE, this.plugin.lang().get(player, "du-nobody")), null);
        }
        for (int i = 0; i < (small ? 7 : Auction.INNER.length) && at * Auction.INNER.length + i < others.size(); i++) {
            Player rival = others.get(at * Auction.INNER.length + i);
            Look look = new Look(this.plugin, player).gap().click(this.busy(rival.getUniqueId()) ? "du-he-busy" : "du-pick-click");
            menu.set(small ? Windows.place(1, i, others.size()) : Auction.INNER[i], Menu.head(rival.getUniqueId(), Text.color("&e") + rival.getName(), look.lines()), click -> {
                this.ways(click.player(), rival);
            });
        }
        int bottom = small ? 27 : 45;
        if (!small) {
            Paging.buttons(this.plugin, player, menu, at, Editor.pages(others.size()), next -> this.open(player, next));
        }
        looks.open(player, menu, "duel");
    }

    /** Кнопки ставки: меньше, сколько, больше. / The stake's buttons: less, how much, more. */
    private void stakes(Player player, Menu menu, int bottom, boolean small, BigDecimal stake, java.util.function.Consumer<Player> again) {
        BigDecimal step = this.money("step", "500");
        menu.set(bottom + 2, new Look(this.plugin, player).click("du-less-click").on(Material.RED_DYE, this.plugin.lang().get(player, "du-less", "%step%", this.currency().format(step))), click -> {
            this.choose(click.player(), stake.subtract(step));
            again.accept(click.player());
        });
        menu.set(bottom + 3, new Look(this.plugin, player).gap().text("du-limits", "%min%", this.currency().format(this.money("min-stake", "0")), "%max%", this.currency().format(this.money("max-stake", "100000"))).click("du-type-click")
                .on(Material.GOLD_INGOT, this.plugin.lang().get(player, "du-stake", "%stake%", this.currency().format(stake))), click -> {
                    click.player().closeInventory();
                    this.plugin.extras().chatInput().ask(click.player(), "du-ask-stake", typed -> {
                        BigDecimal value = com.igrobar.ibeconomy.util.Money.parse(typed.trim());
                        if (value != null) {
                            this.choose(player, value);
                        }
                        again.accept(player);
                    });
                });
        if (!small) {
            // листать — в 48 и 50, ставка — левее / pages are at 48 and 50, the stake is to the left
            menu.set(bottom + 1, new Look(this.plugin, player).click("du-more-click").on(Material.LIME_DYE, this.plugin.lang().get(player, "du-more", "%step%", this.currency().format(step))), click -> {
                this.choose(click.player(), stake.add(step));
                again.accept(click.player());
            });
        } else {
            menu.set(bottom + 5, new Look(this.plugin, player).click("du-more-click").on(Material.LIME_DYE, this.plugin.lang().get(player, "du-more", "%step%", this.currency().format(step))), click -> {
                this.choose(click.player(), stake.add(step));
                again.accept(click.player());
            });
        }
    }

    /** Соперник выбран — какая дуэль. Включён один вариант — сразу он. / The rival is chosen — which duel. Only one way is on — straight to it. */
    void ways(Player player, Player rival) {
        List<String> modes = this.modes(player);
        if (modes.isEmpty()) {
            this.send(player, "du-no-modes");
            return;
        }
        if (modes.size() == 1) {
            this.chosen(player, rival, modes.get(0));
            return;
        }
        WindowLooks looks = this.plugin.extras().windowLooks();
        Menu menu = looks.menu(player, "duel", 4, "du-mode-title");
        menu.set(4, Menu.head(rival.getUniqueId(), Text.color("&e") + rival.getName(), List.of()), null);
        for (int i = 0; i < modes.size(); i++) {
            String mode = modes.get(i);
            Look look = new Look(this.plugin, player).gap().text("du-mode-" + mode + "-lore").gap().text("du-stake-now", "%stake%", this.currency().format(this.stake(player)));
            menu.set(Windows.place(1, i, modes.size()), look.click(mode.equals("kit") ? "du-kit-click" : "du-call-click")
                    .on(mode.equals("kit") ? Material.IRON_CHESTPLATE : mode.equals("money") ? Material.GOLD_INGOT : Material.NETHERITE_SWORD, this.plugin.lang().get(player, "du-mode-" + mode)), click -> this.chosen(click.player(), rival, mode));
        }
        menu.set(27, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-back"), List.of()), click -> this.open(click.player(), 0));
        this.stakes(player, menu, 27, true, this.stake(player), who -> this.ways(who, rival));
        looks.open(player, menu, "duel");
    }

    private void chosen(Player player, Player rival, String mode) {
        if (mode.equals("kit")) {
            List<String> ids = this.kits.ids(player);
            if (ids.size() > 1) {
                this.pickKit(player, rival);
                return;
            }
            player.closeInventory();
            this.call(player, rival, mode, ids.isEmpty() ? null : ids.get(0), this.stake(player));
            return;
        }
        player.closeInventory();
        this.call(player, rival, mode, null, this.stake(player));
    }

    /** Какой кит: в описании — всё, что в нём. / Which kit: the description holds all that is in it. */
    private void pickKit(Player player, Player rival) {
        List<String> ids = this.kits.ids(player);
        WindowLooks looks = this.plugin.extras().windowLooks();
        boolean small = ids.size() <= 7;
        Menu menu = looks.menu(player, "duel", small ? 4 : 6, "du-kit-title");
        int bottom = small ? 27 : 45;
        BigDecimal stake = this.stake(player);
        for (int i = 0; i < Math.min(ids.size(), Auction.INNER.length); i++) {
            String id = ids.get(i);
            menu.set(small ? Windows.place(1, i, ids.size()) : Auction.INNER[i], new Look(this.plugin, player).gap().raw(this.kits.lines(id)).gap().text("du-stake-now", "%stake%", this.currency().format(stake)).click("du-call-click")
                    .on(this.kits.icon(id), this.kits.name(id, player)), click -> {
                        click.player().closeInventory();
                        this.call(click.player(), rival, "kit", id, this.stake(click.player()));
                    });
        }
        menu.set(bottom, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-back"), List.of()), click -> this.ways(click.player(), rival));
        this.stakes(player, menu, bottom, true, stake, who -> this.pickKit(who, rival));
        looks.open(player, menu, "duel");
    }

    /** Команда без суммы: на китах — просто так, иначе — ставка из окна. / A command without a sum: with kits — just for fun, otherwise — the window's stake. */
    private BigDecimal stake(Player player, String mode) {
        return mode.equals("kit") ? this.within(BigDecimal.ZERO) : this.stake(player);
    }

    private BigDecimal stake(Player player) {
        return this.within(this.chosen.getOrDefault(player.getUniqueId(), this.money("default-stake", "1000")));
    }

    private BigDecimal within(BigDecimal value) {
        BigDecimal max = this.money("max-stake", "100000");
        if (value.signum() <= 0) {
            return this.currency().scale(BigDecimal.ZERO); // 1.6.2: без ставки — всегда можно; наименьшая — для тех, кто играет на деньги / no stake is always possible; the smallest one is for those who play for money
        }
        BigDecimal out = value.max(this.money("min-stake", "0"));
        return this.currency().scale(max.signum() > 0 ? out.min(max) : out);
    }

    private void choose(Player player, BigDecimal value) {
        this.chosen.put(player.getUniqueId(), this.within(value));
    }

    // ------------------------------------------------------------------ the challenge

    private List<Arenas.Arena> arenas(String group) {
        Arenas all = this.plugin.extras().arenas();
        List<Arenas.Arena> own = all.on(group, true);
        return !own.isEmpty() || !this.config.getBoolean("on-common-arena", true) ? own : all.on(group, false);
    }

    void call(Player player, Player rival, String mode, String kit, BigDecimal wanted) {
        UUID uuid = player.getUniqueId();
        String group = this.group(uuid);
        if (!this.works(group)) {
            this.plugin.extras().liveEvents().notHere(player, this.duelMaps());
            return;
        }
        if (rival == null || rival.equals(player) || !rival.isOnline() || !group.equalsIgnoreCase(this.group(rival.getUniqueId()))) {
            this.send(player, "du-not-here");
            return;
        }
        if (this.busy(uuid) || this.busy(rival.getUniqueId())) {
            this.send(player, this.busy(uuid) ? "du-you-busy" : "du-he-busy-msg", "%player%", rival.getName());
            return;
        }
        if (this.arenas(group).isEmpty()) {
            this.send(player, "du-no-arena");
            return;
        }
        if (!this.modes(player).contains(mode) || mode.equals("kit") && !this.kits.ids(player).contains(kit)) {
            this.send(player, "du-no-modes");
            return;
        }
        if (this.blocked(player) || this.plugin.extras().combat().stop(player)) {
            return;
        }
        if (!this.config.getBoolean("allow-same-ip", false) && this.sameIp(player, rival)) {
            this.send(player, "du-same-ip");
            return;
        }
        BigDecimal stake = this.within(wanted);
        if (!this.rich(player, group, stake)) {
            Look.poor(this.plugin, player, this.currency(), stake, group);
            return;
        }
        if (!this.rich(rival, group, stake)) {
            this.send(player, "du-he-poor", "%player%", rival.getName());
            return;
        }
        long wait = Math.max(10, this.config.getLong("accept-seconds", 60)) * 1000L;
        Call old = this.calls.get(rival.getUniqueId());
        if (old != null && old.from().equals(uuid) && old.until() > System.currentTimeMillis() && old.stake().compareTo(stake) == 0 && old.mode().equals(mode) && java.util.Objects.equals(old.kit(), kit)) {
            this.send(player, "du-sent-already", "%player%", rival.getName());
            return;
        }
        this.calls.put(rival.getUniqueId(), new Call(uuid, rival.getUniqueId(), stake, this.currency().id(), mode, kit, System.currentTimeMillis() + wait));
        String shown = this.currency().format(stake);
        this.send(player, "du-sent", "%player%", rival.getName(), "%what%", this.what(player, mode, kit, stake), "%stake%", shown);
        String command = this.commandName("duel");
        this.send(rival, "du-called", "%player%", player.getName(), "%what%", this.what(rival, mode, kit, stake), "%stake%", shown, "%seconds%", String.valueOf(wait / 1000));
        try {
            net.md_5.bungee.api.chat.TextComponent accept = new net.md_5.bungee.api.chat.TextComponent(net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(rival, "trade-button-accept")));
            accept.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, "/" + command + " accept"));
            net.md_5.bungee.api.chat.TextComponent deny = new net.md_5.bungee.api.chat.TextComponent(net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(rival, "trade-button-deny")));
            deny.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, "/" + command + " deny"));
            rival.spigot().sendMessage(accept, new net.md_5.bungee.api.chat.TextComponent("  "), deny);
        } catch (RuntimeException | LinkageError exception) {
            rival.sendMessage(Text.color("&a/" + command + " accept &7| &c/" + command + " deny"));
        }
        CustomMenus.playSound(rival, "BLOCK_NOTE_BLOCK_PLING");
    }

    private boolean sameIp(Player one, Player two) {
        return one.getAddress() != null && two.getAddress() != null && one.getAddress().getAddress() != null && one.getAddress().getAddress().equals(two.getAddress().getAddress());
    }

    private boolean rich(Player player, String group, BigDecimal stake) {
        Currency currency = this.currency();
        return this.accounts().balance(player.getUniqueId(), currency, currency.storageGroup(group)).compareTo(stake) >= 0;
    }

    void answer(Player player, boolean yes) {
        Call call = this.calls.remove(player.getUniqueId());
        Player from = call == null ? null : Bukkit.getPlayer(call.from());
        if (call == null || call.until() < System.currentTimeMillis() || from == null) {
            this.send(player, "du-no-call");
            return;
        }
        if (!yes) {
            this.send(player, "du-declined");
            this.send(from, "du-he-declined", "%player%", player.getName());
            return;
        }
        this.begin(from, player, call.mode(), call.kit(), call.stake());
    }

    private void begin(Player one, Player two, String mode, String kit, BigDecimal stake) {
        String group = this.group(two.getUniqueId());
        if (!group.equalsIgnoreCase(this.group(one.getUniqueId())) || this.busy(one.getUniqueId()) || this.busy(two.getUniqueId()) || !this.works(group)) {
            this.send(two, "du-not-here");
            return;
        }
        for (Player each : List.of(one, two)) {
            if (this.blocked(each) || this.plugin.extras().combat().left(each.getUniqueId()) > 0) {
                this.send(one, "du-in-fight", "%player%", each.getName());
                this.send(two, "du-in-fight", "%player%", each.getName());
                return;
            }
        }
        Arenas arenas = this.plugin.extras().arenas();
        Arenas.Arena arena = this.arenas(group).stream().filter(each -> !each.duel && !this.plugin.extras().boss().inArena(each.id) || each.duel && arenas.fighters(each) == 0 && !this.reserved.contains(each.id)).findFirst().orElse(null);
        if (arena == null) {
            this.send(one, "du-arena-busy");
            this.send(two, "du-arena-busy");
            return;
        }
        this.reserved.add(arena.id);
        arenas.spot(arena, null, first -> {
            if (first == null) {
                this.reserved.remove(arena.id);
                this.send(one, "ar-no-spot");
                this.send(two, "ar-no-spot");
                return;
            }
            arenas.spot(arena, first, second -> this.plugin.tasks().async(() -> this.pay(one, two, mode, kit, stake, group, arena, first, second == null ? first : second)));
        });
    }

    /** Ставки снимаются сразу с обоих; не вышло у второго — первому вернуть. / The stakes are taken from both at once; failed with the second — the first gets his back. */
    private void pay(Player one, Player two, String mode, String kit, BigDecimal stake, String group, Arenas.Arena arena, Location first, Location second) {
        Currency currency = this.currency();
        String where = currency.storageGroup(group);
        if (stake.signum() > 0) {
            if (!this.accounts().withdraw(one.getUniqueId(), currency, where, stake, TxType.DUEL_BET, "duel", null, "duel with " + two.getName()).success()) {
                this.reserved.remove(arena.id);
                this.send(two, "du-he-poor", "%player%", one.getName());
                this.send(one, "du-he-poor", "%player%", one.getName());
                return;
            }
            if (!this.accounts().withdraw(two.getUniqueId(), currency, where, stake, TxType.DUEL_BET, "duel", null, "duel with " + one.getName()).success()) {
                this.accounts().deposit(one.getUniqueId(), currency, where, stake, TxType.DUEL_REFUND, "duel", null, "duel refund");
                this.reserved.remove(arena.id);
                this.send(one, "du-he-poor", "%player%", two.getName());
                this.send(two, "du-he-poor", "%player%", two.getName());
                return;
            }
        }
        int start = Math.max(0, this.config.getInt("start-seconds", 5));
        Duel duel = new Duel(one, two, mode, kit, stake, currency, group, arena, this.ends(start));
        duel.hitAt += start * 1000L; // отсчёт перед боем не в счёт / the countdown before the fight doesn't count
        this.duels.put(duel.one, duel);
        this.duels.put(duel.two, duel);
        this.keep();
        this.plugin.tasks().global(() -> {
            if (!one.isOnline() || !two.isOnline()) {
                this.end(duel, null, "du-cancelled");
                return;
            }
            this.place(one, arena, first, second, start, duel);
            this.place(two, arena, second, first, start, duel);
            this.reserved.remove(arena.id);
            for (Player online : Bukkit.getOnlinePlayers()) {
                if (group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                    this.send(online, "du-begins", "%one%", one.getName(), "%two%", two.getName(), "%what%", this.what(online, mode, kit, stake), "%stake%", currency.format(stake));
                }
            }
        });
    }

    private void place(Player player, Arenas.Arena arena, Location at, Location look, int start, Duel duel) {
        Location to = at.clone();
        if (!at.equals(look)) {
            to.setDirection(look.toVector().subtract(at.toVector())); // лицом к сопернику / facing the rival
        }
        Arenas arenas = this.plugin.extras().arenas();
        Arenas.Session now = arenas.session(player.getUniqueId());
        this.plugin.tasks().player(player, () -> {
            if (now != null && now.arena.id.equals(arena.id)) {
                now.safeUntil = System.currentTimeMillis() + start * 1000L; // уже на этой арене — дерутся отсюда / already in this arena — they fight from here
                Spot.teleport(player, to);
            } else {
                if (now != null) {
                    arenas.out(player, null);
                }
                arenas.put(player, arena, to, start);
            }
            if (duel.mode.equals("kit")) {
                // после телепорта: плагины отдельных инвентарей уже сделали своё / after the teleport: plugins of separate inventories have done their part
                this.plugin.tasks().playerLater(player, () -> {
                    if (!duel.over && player.isOnline() && !player.isDead() && !this.kits.equip(player, duel.kit)) {
                        this.end(duel, null, "du-cancelled");
                    }
                }, 3L);
            }
            player.sendTitle(this.plugin.lang().get(player, "du-vs", "%player%", duel.name(duel.other(player.getUniqueId()))), this.plugin.lang().get(player, "du-vs-sub", "%seconds%", String.valueOf(start), "%what%", duel.test ? "-" : this.what(player, duel.mode, duel.kit, duel.stake), "%stake%", duel.currency.format(duel.stake)), 5, 50, 10);
        });
    }

    // ------------------------------------------------------------------ a try alone

    /** /duel test и кнопка в карточке: посмотреть арену, точки и табло одному. / /duel test and the button in the card: see the arena, points and sidebar alone. */
    void test(Player player, String id) {
        Arenas arenas = this.plugin.extras().arenas();
        String here = this.group(player.getUniqueId());
        Arenas.Arena arena = id != null && !id.isBlank() ? arenas.arena(id) : arenas.all().values().stream().filter(one -> one.duel)
                .min(java.util.Comparator.comparing(one -> !arenas.group(one).equalsIgnoreCase(here))).orElse(null);
        if (!this.enabled || arena == null) {
            this.send(player, this.enabled ? "du-no-arena" : "feature-disabled");
            return;
        }
        if (this.busy(player.getUniqueId()) || this.plugin.extras().combat().stop(player)) {
            return;
        }
        if (arenas.fighters(arena) > 0 || this.reserved.contains(arena.id)) {
            this.send(player, "du-arena-busy");
            return;
        }
        arenas.spot(arena, null, first -> {
            if (first == null) {
                this.send(player, "ar-no-spot");
                return;
            }
            arenas.spot(arena, first, second -> this.plugin.tasks().global(() -> {
                if (!player.isOnline() || this.busy(player.getUniqueId()) || arenas.fighters(arena) > 0) {
                    return;
                }
                Duel duel = new Duel(player, this.plugin.lang().get(player, "du-test-rival"), this.currency(), arenas.group(arena), arena, this.ends(0));
                this.duels.put(duel.one, duel);
                this.place(player, arena, first, second == null ? first : second, 0, duel);
                this.send(player, "du-test");
            }));
        });
    }

    @EventHandler(priority = org.bukkit.event.EventPriority.MONITOR, ignoreCancelled = true)
    public void onDuelHit(org.bukkit.event.entity.EntityDamageByEntityEvent event) {
        Duel duel = this.duels.isEmpty() || !(event.getEntity() instanceof Player) ? null : this.duels.get(event.getEntity().getUniqueId());
        if (duel != null) {
            Player attacker = Combat.attacker(event.getDamager());
            if (attacker != null && this.pair(attacker.getUniqueId(), event.getEntity().getUniqueId())) {
                duel.fought = true;
                duel.hitAt = System.currentTimeMillis();
                duel.warned = false;
            }
        }
    }

    /**
     * 1.6.0: житель «Выход» или /arena leave, пока боя не было: сколько секунд постоять; -1 — уже дрались, выхода нет.
     * 1.6.0: the "Exit" villager or /arena leave while there was no fight: how many seconds to stand still; -1 — they have fought, no exit.
     */
    int leaving(Player player) {
        Duel duel = this.duels.get(player.getUniqueId());
        if (duel == null || duel.fought) {
            this.send(player, "du-no-leave");
            return -1;
        }
        int seconds = Math.max(0, this.config.getInt("leave-seconds", 5));
        Player rival = duel.test ? null : Bukkit.getPlayer(duel.other(player.getUniqueId()));
        if (rival != null && seconds > 0) {
            this.send(rival, "du-he-leaves", "%player%", player.getName(), "%seconds%", String.valueOf(seconds));
        }
        return seconds;
    }

    /** Постоял и ушёл: дуэль отменяется, ставки обоим. / Has stood still and leaves: the duel is off, the stakes go back to both. */
    void walkAway(Player player) {
        Duel duel = this.duels.get(player.getUniqueId());
        if (duel == null || duel.test) {
            this.stopTest(player);
            return;
        }
        this.end(duel, null, "du-cancelled");
        this.plugin.extras().arenas().out(player, null);
    }

    boolean testing(UUID uuid) {
        Duel duel = this.duels.get(uuid);
        return duel != null && duel.test;
    }

    /** Закончить пробу. / Finish the try. */
    void stopTest(Player player) {
        Duel duel = this.duels.get(player.getUniqueId());
        if (duel != null && duel.test) {
            duel.over = true;
            this.duels.remove(duel.one, duel);
            this.plugin.extras().arenas().out(player, "du-test-over");
        }
    }

    // ------------------------------------------------------------------ the end

    /** Кто-то из дуэли умер или сбежал. / Someone of a duel has died or escaped. */
    void died(Player victim, UUID by) {
        Duel duel = this.duels.get(victim.getUniqueId());
        if (duel == null) {
            return;
        }
        if (duel.test) {
            duel.over = true;
            this.duels.remove(duel.one, duel);
            return;
        }
        UUID rival = duel.other(victim.getUniqueId());
        if (by == null || by.equals(rival)) {
            this.end(duel, rival, null); // упал сам или сбежал — тоже проиграл / fell or ran away by himself — lost too
        } else {
            this.end(duel, null, "du-stranger"); // убил чужой — спор не решён / a stranger killed — the bet is not settled
        }
    }

    /** Кик или остановка сервера. / A kick or a server stop. */
    void cancelled(UUID uuid) {
        Duel duel = this.duels.get(uuid);
        if (duel != null && duel.test) {
            duel.over = true;
            this.duels.remove(duel.one, duel);
        } else if (duel != null) {
            this.end(duel, null, "du-cancelled");
        }
    }

    private void end(Duel duel, UUID winner, String why) {
        synchronized (duel) {
            if (duel.over) {
                return;
            }
            duel.over = true;
        }
        this.duels.remove(duel.one, duel);
        this.duels.remove(duel.two, duel);
        for (UUID uuid : List.of(duel.one, duel.two)) { // киты — обратно серверу, своё — игрокам / the kits go back to the server, own things — to the players
            Player player = this.kits.kitted(uuid) ? Bukkit.getPlayer(uuid) : null;
            if (player != null && this.plugin.isEnabled() && com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
                this.plugin.tasks().player(player, () -> this.kits.giveBack(player));
            } else if (player != null) {
                this.kits.giveBack(player);
            }
        }
        String where = duel.currency.storageGroup(duel.group);
        Runnable money = () -> {
            if (winner != null) {
                BigDecimal bank = duel.stake.multiply(BigDecimal.valueOf(2));
                BigDecimal tax = duel.currency.scale(percent(bank, this.money("tax-percent", "5")));
                BigDecimal won = duel.currency.scale(bank.subtract(tax));
                if (won.signum() > 0) {
                    this.accounts().deposit(winner, duel.currency, where, won, TxType.DUEL_WIN, "duel", null, "duel with " + duel.name(duel.other(winner)));
                    if (tax.signum() > 0) {
                        this.treasury().collect("casino", duel.currency, duel.group, tax, "duel");
                    }
                }
                this.data(winner, "duel_wins", String.valueOf(number(this.data(winner, "duel_wins"), 0) + 1));
                UUID loser = duel.other(winner);
                this.data(loser, "duel_losses", String.valueOf(number(this.data(loser, "duel_losses"), 0) + 1));
                this.plugin.extras().quests().progress(winner, "duel-win", null, 1);
                this.reward(duel, winner);
                this.sayMap(duel.group, won.signum() > 0 ? "du-won" : "du-won-free", "%winner%", duel.name(winner), "%loser%", duel.name(loser), "%amount%", duel.currency.format(won));
            } else if (duel.stake.signum() > 0) {
                this.accounts().deposit(duel.one, duel.currency, where, duel.stake, TxType.DUEL_REFUND, "duel", null, "duel refund");
                this.accounts().deposit(duel.two, duel.currency, where, duel.stake, TxType.DUEL_REFUND, "duel", null, "duel refund");
            }
            this.keep();
        };
        if (this.plugin.isEnabled()) {
            this.plugin.tasks().async(money);
        } else {
            money.run();
            return;
        }
        for (UUID uuid : List.of(duel.one, duel.two)) {
            Player player = Bukkit.getPlayer(uuid);
            if (player == null) {
                continue;
            }
            if (why != null) {
                this.send(player, why, "%player%", duel.name(duel.other(uuid)));
            }
            if (uuid.equals(winner)) {
                player.sendTitle(this.plugin.lang().get(player, "du-win-title"), this.plugin.lang().get(player, duel.stake.signum() > 0 ? "du-win-sub" : "du-win-free"), 5, 50, 10);
            }
            Arenas.Session session = this.plugin.extras().arenas().session(uuid);
            if (session == null) {
                continue;
            }
            int seconds = Math.max(0, this.config.getInt("return-seconds", 10));
            boolean loot = uuid.equals(winner) && duel.mode.equals("all"); // ничья или отмена — собирать нечего / a draw or a cancel — nothing to pick up
            if (!loot) {
                seconds = Math.min(5, seconds);
            }
            session.safeUntil = System.currentTimeMillis() + seconds * 1000L;
            session.loot = loot;
            if (loot && seconds > 0) {
                this.send(player, "du-loot", "%seconds%", String.valueOf(seconds));
            }
            this.plugin.tasks().playerLater(player, () -> {
                if (this.plugin.extras().arenas().session(uuid) == session && !this.busy(uuid)) {
                    this.plugin.extras().arenas().out(player, "ar-left");
                }
            }, Math.max(1, seconds * 20L));
        }
    }

    /** Награда сервера за победу на китах: только за настоящий бой и не больше стольких раз в день. / The server's reward for a win with kits: only for a real fight and so many times a day at most. */
    private void reward(Duel duel, UUID winner) {
        BigDecimal reward = duel.currency.scale(this.money("kit-reward", "0"));
        if (!duel.mode.equals("kit") || reward.signum() <= 0 || !duel.fought || !this.config.getBoolean("allow-same-ip", false) && this.plugin.extras().altGuard().sameIp(winner, duel.other(winner))) {
            return;
        }
        long limit = this.config.getLong("kit-reward-per-day", 10);
        String raw = this.data(winner, "duel_rewards");
        long before = raw != null && raw.startsWith(today() + ":") ? number(raw.substring(raw.indexOf(':') + 1), 0) : 0;
        if (limit > 0 && before >= limit) {
            this.tell(winner, "du-reward-limit", "%limit%", String.valueOf(limit));
            return;
        }
        if (this.accounts().deposit(winner, duel.currency, duel.currency.storageGroup(duel.group), reward, TxType.DUEL_WIN, "duel", null, "kit duel reward").success()) {
            this.data(winner, "duel_rewards", today() + ":" + (before + 1));
            this.tell(winner, "du-reward", "%amount%", duel.currency.format(reward));
        }
    }

    /** Когда ничья по времени; max-minutes: 0 — никогда, дерутся до победы. / When the time runs out; max-minutes: 0 — never, they fight until one wins. */
    private long ends(int start) {
        long minutes = Math.max(0, this.config.getLong("max-minutes", 5));
        return minutes == 0 ? Long.MAX_VALUE : System.currentTimeMillis() + start * 1000L + minutes * 60_000L;
    }

    /** Давно никто никого не ударил: предупредить за 30 секунд, потом ничья — арена нужна другим. / Nobody has hit anyone for long: a warning 30 seconds before, then a draw — others need the arena. */
    private void idle(Duel duel, long now) {
        long limit = Math.round(this.config.getDouble("idle-minutes", 2) * 60_000L);
        long left = duel.hitAt + limit - now;
        if (limit <= 0 || left > 30_000L) {
            return;
        }
        if (left <= 0) {
            this.end(duel, null, "du-idle");
        } else if (!duel.warned && limit > 30_000L) {
            duel.warned = true;
            for (UUID uuid : List.of(duel.one, duel.two)) {
                Player player = Bukkit.getPlayer(uuid);
                if (player != null) {
                    this.send(player, "du-idle-soon", "%seconds%", String.valueOf((left + 999) / 1000));
                }
            }
        }
    }

    private void tick() {
        long now = System.currentTimeMillis();
        this.calls.values().removeIf(call -> call.until() < now);
        for (Duel duel : new java.util.HashSet<>(this.duels.values())) {
            if (now > duel.ends && duel.test) {
                Player alone = Bukkit.getPlayer(duel.one);
                if (alone != null) {
                    this.plugin.tasks().player(alone, () -> this.stopTest(alone));
                }
            } else if (now > duel.ends) {
                this.end(duel, null, "du-draw");
            } else if (!duel.test) {
                this.idle(duel, now);
            }
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.calls.remove(event.getPlayer().getUniqueId());
        this.chosen.remove(event.getPlayer().getUniqueId());
    }

    // ------------------------------------------------------------------ stakes survive a crash

    private synchronized void keep() {
        YamlConfiguration yaml = new YamlConfiguration();
        int index = 0;
        for (Duel duel : new java.util.HashSet<>(this.duels.values())) {
            if (duel.test) {
                continue;
            }
            String path = "duels.d" + index++;
            yaml.set(path + ".one", duel.one.toString());
            yaml.set(path + ".two", duel.two.toString());
            yaml.set(path + ".stake", duel.stake.toPlainString());
            yaml.set(path + ".currency", duel.currency.id());
            yaml.set(path + ".group", duel.group);
        }
        DataFile.save(this.plugin, this.plugin.file(DATA), yaml.saveToString());
    }

    /** Сервер упал во время дуэли — ставки вернуть. / The server crashed during a duel — give the stakes back. */
    private void restore() {
        File file = this.plugin.file(DATA);
        var all = YamlConfiguration.loadConfiguration(file).getConfigurationSection("duels");
        if (all == null || !this.duels.isEmpty()) {
            return;
        }
        DataFile.save(this.plugin, file, new YamlConfiguration().saveToString());
        for (String key : all.getKeys(false)) {
            Currency currency = this.currency(all.getString(key + ".currency"));
            BigDecimal stake = Goods.money(all.getString(key + ".stake"));
            for (String side : List.of("one", "two")) {
                try {
                    if (stake.signum() > 0) {
                        this.accounts().deposit(UUID.fromString(all.getString(key + "." + side, "")), currency, currency.storageGroup(all.getString(key + ".group")), stake, TxType.DUEL_REFUND, "duel", null, "duel refund after a restart");
                    }
                } catch (IllegalArgumentException exception) {
                    this.plugin.getLogger().warning("duels: " + exception.getMessage());
                }
            }
        }
    }

    // ------------------------------------------------------------------ sidebar values, command, placeholders

    String value(Player player, String key) {
        Duel duel = this.duels.get(player.getUniqueId());
        if (duel == null) {
            return "-";
        }
        UUID rival = duel.other(player.getUniqueId());
        Player other = duel.test ? player : Bukkit.getPlayer(rival);
        return switch (key) {
            case "enemy" -> duel.name(rival);
            case "enemy_health" -> other == null ? "0" : (int) Math.ceil(other.getHealth()) + "/" + (int) Math.round(MapEvent.health(other));
            case "enemy_hearts" -> String.format(java.util.Locale.ROOT, "%.1f", other == null ? 0 : other.getHealth() + other.getAbsorptionAmount()) + "❤"; // с золотыми / with the golden ones
            case "ping" -> String.valueOf(player.getPing());
            case "enemy_ping" -> other == null ? "-" : String.valueOf(other.getPing());
            case "stake" -> duel.test || duel.stake.signum() > 0 ? duel.currency.format(duel.stake) : Text.strip(this.plugin.lang().get(player, "du-mode-" + duel.mode));
            case "mode" -> duel.test ? "-" : Text.strip(this.plugin.lang().get(player, "du-mode-" + duel.mode));
            case "kit" -> duel.kit.isEmpty() ? "-" : Text.strip(Text.color(this.kits.name(duel.kit, player)));
            case "time" -> duel.ends == Long.MAX_VALUE ? this.plugin.lang().get(player, "du-no-limit") : Airdrop.clock(duel.ends - System.currentTimeMillis());
            default -> "";
        };
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("duel"), this.commandAliases(List.of("duels")), "ibeconomy.duel") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0) {
                    Duels.this.open(player, 0);
                } else if (args[0].equalsIgnoreCase("accept") || args[0].equalsIgnoreCase("deny")) {
                    Duels.this.answer(player, args[0].equalsIgnoreCase("accept"));
                } else if (args[0].equalsIgnoreCase("test") && player.hasPermission(MoreEditor.PERMISSION) && Bukkit.getPlayerExact(args[0]) == null) {
                    Duels.this.test(player, args.length > 1 ? args[1] : null);
                } else {
                    Duels.this.command(player, label, args);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    List<String> names = new ArrayList<>(List.of("accept", "deny"));
                    if (sender.hasPermission(MoreEditor.PERMISSION)) {
                        names.add("test");
                    }
                    Bukkit.getOnlinePlayers().stream().filter(one -> !one.equals(sender)).forEach(one -> names.add(one.getName()));
                    return names;
                }
                return sender instanceof Player player ? Duels.this.hints(player, args) : List.of();
            }
        });
    }

    /** /duel Ник [вариант] [кит] [ставка], порядок любой; без варианта — окно. / /duel Name [way] [kit] [stake] in any order; without a way — the window. */
    private void command(Player player, String label, String[] args) {
        Player rival = Bukkit.getPlayerExact(args[0]);
        String mode = null;
        String kit = null;
        BigDecimal stake = null;
        for (int i = 1; i < args.length; i++) {
            BigDecimal number = com.igrobar.ibeconomy.util.Money.parse(args[i]);
            String way = mode == null ? this.modeOf(player, args[i]) : null;
            String found = way == null && number == null ? this.kits.find(player, args[i]) : null;
            if (way != null) {
                mode = way;
            } else if (found != null) {
                kit = found;
            } else if (number != null && number.signum() >= 0) {
                stake = number;
            } else {
                this.send(player, "du-usage", "%label%", label);
                return;
            }
        }
        if (kit != null && mode == null) {
            mode = "kit";
        }
        if (rival == null || rival.equals(player) || !this.group(player.getUniqueId()).equalsIgnoreCase(this.group(rival.getUniqueId()))) {
            this.send(player, "du-not-here");
            return;
        }
        if (mode == null || mode.equals("kit") && kit == null) {
            if (!this.works(this.group(player.getUniqueId())) || this.busy(player.getUniqueId()) || this.arenas(this.group(player.getUniqueId())).isEmpty()) {
                this.open(player, 0); // там и скажут, в чём дело / it says what is wrong
                return;
            }
            if (stake != null) {
                this.choose(player, stake);
            }
            if (mode == null) {
                this.ways(player, rival);
            } else {
                this.chosen(player, rival, mode);
            }
            return;
        }
        this.call(player, rival, mode, mode.equals("kit") ? kit : null, stake != null ? stake : this.stake(player, mode));
    }

    private List<String> hints(Player player, String[] args) {
        if (args.length == 2 && !List.of("accept", "deny", "test").contains(args[0].toLowerCase(java.util.Locale.ROOT))) {
            return this.modes(player).stream().map(mode -> Text.strip(this.plugin.lang().get(player, "du-word-" + mode))).toList();
        }
        if (args.length == 3 && "kit".equals(this.modeOf(player, args[1]))) {
            return this.kits.ids(player).stream().map(id -> this.kits.word(id, player)).toList();
        }
        return args.length == 3 || args.length == 4 && "kit".equals(this.modeOf(player, args[1])) ? List.of("0", "500", "1000", "5000") : List.of();
    }

    /** duel, duel_mode, duel_kit, duel_enemy, duel_enemy_health, duel_stake, duel_time, duel_wins, duel_losses. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !params.equals("duel") && !params.startsWith("duel_")) {
            return null;
        }
        return switch (params) {
            case "duel" -> String.valueOf(this.busy(player.getUniqueId()));
            case "duel_wins", "duel_losses" -> String.valueOf(number(this.data(player.getUniqueId(), params), 0));
            case "duel_mode", "duel_kit", "duel_enemy", "duel_enemy_health", "duel_stake", "duel_time" -> player.getPlayer() == null ? "-" : this.value(player.getPlayer(), params.substring(5));
            default -> null;
        };
    }

    void shutdown() {
        for (Duel duel : new java.util.HashSet<>(this.duels.values())) {
            this.end(duel, null, null);
        }
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
    }
}

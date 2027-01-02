package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.util.Text;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.Statistic;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;

/**
 * 1.6.0: режим боя (pvp/combat.yml) вместо отдельного плагина: после удара несколько секунд нет команд и полёта, вышел из игры — считается убитым;
 * сообщения об убийствах, здоровье противника вверху, защита новичка, пауза на зачарованное яблоко, /pvp. Работает на отмеченных картах и на аренах.
 * 1.6.0: combat mode (pvp/combat.yml) instead of a separate plugin: a few seconds after a hit there are no commands and no flight, leaving the game counts as
 * death; kill messages, the opponent's health at the top, newbie protection, a pause for the enchanted apple, /pvp. Works on the marked maps and in arenas.
 */
public final class Combat extends Feature implements Listener {
    static final String FILE = "combat.yml";
    /** С ними наш режим боя не включается: двойного боя не будет. / With these our combat mode stays off: no double combat. */
    private static final List<String> OTHERS = List.of("DeluxeCombat", "CombatLogX", "PvPManager", "UltCombat");

    static final class Fight {
        UUID last;
        long until;
        /** Кто бил последним и когда: ему и засчитают убийство. / Who hit last and when: the kill is his. */
        UUID hitter;
        long hitAt;
    }

    private final Map<UUID, Fight> fights = new ConcurrentHashMap<>();
    private final Map<UUID, BossBar> bars = new ConcurrentHashMap<>();
    private final Map<UUID, Long> barUntil = new ConcurrentHashMap<>();
    private final Map<UUID, Map<String, Long>> cooldowns = new ConcurrentHashMap<>();
    private final java.util.Set<UUID> peaceful = ConcurrentHashMap.newKeySet();
    private final Map<UUID, Long> toggled = new ConcurrentHashMap<>();
    private final java.util.Set<UUID> kicked = ConcurrentHashMap.newKeySet();
    private final NamespacedKey recipe;
    private com.igrobar.ibeconomy.platform.Tasks.Handle timer;
    private boolean other;
    private boolean told;

    public Combat(IBEconomy plugin) {
        super(plugin);
        this.recipe = new NamespacedKey(plugin, "enchanted_apple");
    }

    @Override
    protected String path() {
        return "combat";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void reloaded() {
        this.other = OTHERS.stream().anyMatch(name -> Bukkit.getPluginManager().isPluginEnabled(name));
        if (this.other && this.enabled && !this.told && !this.list("maps").isEmpty()) {
            this.told = true;
            this.plugin.getLogger().info(this.plugin.lang().server("log-combat-other", "%plugin%", String.join(", ", OTHERS.stream().filter(name -> Bukkit.getPluginManager().isPluginEnabled(name)).toList())));
        }
        if (this.timer == null) {
            this.timer = this.plugin.tasks().globalTimer(this::tick, 20L, 10L);
        }
        this.plugin.tasks().global(this::recipe);
    }

    /** Чужой плагин боя стоит — наш молчит. / Another combat plugin is installed — ours stays silent. */
    boolean other() {
        return this.other;
    }

    boolean works(Player player) {
        return this.enabled && !this.other && (this.worksOn(player, this.list("maps")) || this.plugin.extras().arenas().counts(player));
    }

    // ------------------------------------------------------------------ the fight

    int seconds() {
        return Math.max(1, this.config.getInt("seconds", 15));
    }

    /** Секунд до конца боя; 0 — боя нет. / Seconds until the fight ends; 0 — no fight. */
    int left(UUID uuid) {
        Fight fight = this.fights.get(uuid);
        return fight == null ? 0 : (int) Math.max(0, (fight.until - System.currentTimeMillis() + 999) / 1000);
    }

    /** Идёт бой — сказать и не пускать. / A fight is on — say so and stop. */
    boolean stop(Player player) {
        int left = this.left(player.getUniqueId());
        if (left <= 0) {
            return false;
        }
        this.send(player, "cb-no-leave", "%seconds%", String.valueOf(left));
        return true;
    }

    void calm(UUID uuid) {
        this.fights.remove(uuid);
    }

    /** Соперник погиб: бой окончен, если больше ни с кем не дрались. / The rival is dead: the fight is over unless there was another one. */
    void calm(UUID uuid, UUID dead) {
        this.fights.computeIfPresent(uuid, (key, fight) -> dead.equals(fight.last) ? null : fight);
    }

    UUID killer(Player victim) {
        UUID arena = this.plugin.extras().arenas().killedBy(victim.getUniqueId());
        if (arena != null) {
            return arena;
        }
        Player killer = victim.getKiller();
        if (killer != null && !killer.getUniqueId().equals(victim.getUniqueId())) {
            return killer.getUniqueId();
        }
        Fight fight = this.fights.get(victim.getUniqueId());
        return fight != null && fight.hitter != null && System.currentTimeMillis() - fight.hitAt < this.seconds() * 1000L ? fight.hitter : null;
    }

    static Player attacker(Entity damager) {
        if (damager instanceof Player player) {
            return player;
        }
        if (damager instanceof Projectile projectile && projectile.getShooter() instanceof Player player) {
            return player;
        }
        return damager instanceof TNTPrimed tnt && tnt.getSource() instanceof Player player ? player : null;
    }

    /** Защита новичка и мирные игроки: удара не будет. / Newbie protection and peaceful players: no hit. */
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onHitFirst(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player victim)) {
            return;
        }
        Player attacker = attacker(event.getDamager());
        if (attacker == null || attacker.equals(victim) || !this.works(victim) || this.plugin.extras().arenas().inside(victim) != null) {
            return; // на арене мирных и новичков нет / there are no peaceful players or newbies in an arena
        }
        if (this.newbie(victim) > 0) {
            event.setCancelled(true);
            this.hint(attacker, "cb-newbie", "%player%", victim.getName());
        } else if (this.newbie(attacker) > 0) {
            event.setCancelled(true);
            this.hint(attacker, "cb-you-newbie", "%time%", Look.time(this.plugin, attacker, this.newbie(attacker)));
        } else if (this.toggle() && (this.peaceful.contains(victim.getUniqueId()) || this.peaceful.contains(attacker.getUniqueId()))) {
            event.setCancelled(true);
            this.hint(attacker, this.peaceful.contains(attacker.getUniqueId()) ? "cb-you-peaceful" : "cb-peaceful", "%player%", victim.getName());
        }
    }

    private final Map<UUID, Long> hinted = new ConcurrentHashMap<>();

    void hint(Player player, String key, Object... values) {
        long now = System.currentTimeMillis();
        if (now - this.hinted.getOrDefault(player.getUniqueId(), 0L) > 2000) {
            this.hinted.put(player.getUniqueId(), now);
            this.send(player, key, values);
        }
    }

    /** Прошёл любой удар между игроками — начался бой (WorldGuard уже решил, можно ли). / Any hit between players has gone through — a fight is on (WorldGuard has already decided whether it may). */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player victim) || !this.works(victim)) {
            return;
        }
        Player attacker = attacker(event.getDamager());
        if (attacker == null || attacker.equals(victim) || event.getDamage() <= 0 && !(event.getDamager() instanceof Projectile)) {
            return; // удар в золотые сердца или в щит — тоже бой / a hit into golden hearts or a shield is a fight too
        }
        this.mark(victim, attacker.getUniqueId(), true);
        this.mark(attacker, victim.getUniqueId(), false);
        // сразу после удара — настоящее здоровье: частые удары игра засчитывает не целиком
        // right after the hit — the real health: the game doesn't count quick hits in full
        double before = victim.getHealth() + victim.getAbsorptionAmount();
        double wanted = event.getFinalDamage();
        this.plugin.tasks().locationLater(victim.getLocation(), () -> {
            double health = victim.isDead() ? 0 : victim.getHealth();
            double gold = victim.isDead() ? 0 : victim.getAbsorptionAmount();
            this.hitLine(attacker, victim, health, gold, before - health - gold > 0 ? before - health - gold : wanted);
            this.healthBar(attacker, victim, health);
        }, 1);
    }

    /** 1.6.0: можно ли сейчас вредить этому игроку: новички и мирные защищены. / Whether this player may be harmed now: newbies and peaceful ones are protected. */
    boolean open(Player attacker, Player victim) {
        if (!this.works(victim) || this.plugin.extras().arenas().inside(victim) != null) {
            return true;
        }
        return this.newbie(victim) <= 0 && this.newbie(attacker) <= 0 && !(this.toggle() && (this.peaceful.contains(victim.getUniqueId()) || this.peaceful.contains(attacker.getUniqueId())));
    }

    /** Предмет для боя подействовал — это тоже бой. / A battle item has worked — that is a fight too. */
    void fight(Player attacker, Player victim) {
        if (this.works(victim)) {
            this.mark(victim, attacker.getUniqueId(), true);
            this.mark(attacker, victim.getUniqueId(), false);
        }
    }

    private void mark(Player player, UUID other, boolean hit) {
        if (player.getGameMode() == GameMode.CREATIVE || player.hasPermission("ibeconomy.combat.bypass") && !player.isOp()) {
            return;
        }
        boolean fresh = this.left(player.getUniqueId()) == 0;
        Fight fight = this.fights.computeIfAbsent(player.getUniqueId(), key -> new Fight());
        fight.last = other;
        fight.until = System.currentTimeMillis() + this.seconds() * 1000L;
        if (hit) {
            fight.hitter = other;
            fight.hitAt = System.currentTimeMillis();
        }
        if (fresh) {
            this.send(player, "cb-start", "%seconds%", String.valueOf(this.seconds()));
        }
        if (this.config.getBoolean("no-flight", true) && player.isFlying()) {
            player.setFlying(false);
            player.setAllowFlight(false);
        }
        if (this.config.getBoolean("no-elytra", false) && player.isGliding()) {
            player.setGliding(false);
        }
    }

    private final Map<UUID, Object[]> hitLines = new ConcurrentHashMap<>();

    /** 1.6.2: над панелью на пару секунд: «Steve ❤❤❤❤❤ (-3.5)»; не бьёшь — строки нет. / Above the hotbar for a couple of seconds: "Steve ❤❤❤❤❤ (-3.5)"; no hits — no line. */
    private void hitLine(Player viewer, Player victim, double health, double gold, double damage) {
        if (!this.config.getBoolean("health-bar", true)) {
            return;
        }
        int full = (int) Math.max(0, Math.min(10, Math.ceil(health / Math.max(1, MapEvent.health(victim)) * 10)));
        int extra = (int) Math.min(10, Math.ceil(Math.max(0, gold) / 2));
        String hearts = Text.color("&c" + "❤".repeat(full) + "&8" + "❤".repeat(10 - full) + (extra > 0 ? "&e" + "❤".repeat(extra) : ""));
        String line = this.plugin.lang().get(viewer, "cb-hit", "%player%", victim.getName(), "%hearts%", hearts, "%damage%", String.format(Locale.ROOT, "%.1f", Math.max(0, damage)));
        this.hitLines.put(viewer.getUniqueId(), new Object[] {line, System.currentTimeMillis() + Math.max(1, this.config.getInt("hit-seconds", 2)) * 1000L});
        this.bar(viewer, line);
    }

    /** Строка удара ещё на экране: время боя подождёт. / The hit's line is still on the screen: the fight's time waits. */
    private String hitLine(UUID uuid) {
        Object[] line = this.hitLines.get(uuid);
        if (line != null && System.currentTimeMillis() < (long) line[1]) {
            return (String) line[0];
        }
        if (line != null) {
            this.hitLines.remove(uuid);
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                this.bar(player, "");
            }
        }
        return null;
    }

    private void tick() {
        for (UUID uuid : this.hitLines.keySet()) {
            String line = this.hitLine(uuid);
            Player player = line == null ? null : Bukkit.getPlayer(uuid);
            if (player != null) {
                this.bar(player, line);
            }
        }
        long now = System.currentTimeMillis();
        for (Map.Entry<UUID, Fight> entry : this.fights.entrySet()) {
            Player player = Bukkit.getPlayer(entry.getKey());
            if (player == null) {
                this.fights.remove(entry.getKey());
                continue;
            }
            int left = this.left(entry.getKey());
            if (left <= 0) {
                this.fights.remove(entry.getKey());
                this.bar(player, this.plugin.lang().get(player, "cb-end-bar"));
                this.send(player, "cb-end");
            } else if (this.config.getBoolean("action-bar", true) && !this.hitLines.containsKey(entry.getKey())) {
                int all = this.seconds();
                int lit = Math.max(0, Math.min(20, left * 20 / all));
                this.bar(player, this.plugin.lang().get(player, "cb-bar", "%bar%", Text.color("&c" + "|".repeat(lit) + "&8" + "|".repeat(20 - lit)), "%seconds%", String.valueOf(left)));
            }
        }
        for (UUID uuid : this.cooldowns.keySet()) { // вышел босс — начатая пауза тоже снимается / a boss has come out — a pause already running ends too
            Player player = Bukkit.getPlayer(uuid);
            if (player != null && this.atBoss(player)) {
                this.cooldowns.remove(uuid);
                try {
                    player.setCooldown(Material.ENCHANTED_GOLDEN_APPLE, 0);
                    player.setCooldown(Material.GOLDEN_APPLE, 0);
                } catch (RuntimeException exception) {
                    // без шторки на предмете / no sweep on the item
                }
            }
        }
        for (Player player : this.topBar() ? Bukkit.getOnlinePlayers() : List.<Player>of()) { // 1.6.2: в дуэли здоровье соперника видно всё время и обоим / in a duel both see the rival's health all the time
            UUID rival = this.plugin.extras().duels().rival(player.getUniqueId());
            Player other = rival == null ? null : Bukkit.getPlayer(rival);
            if (other != null && !other.isDead()) {
                this.healthBar(player, other, other.getHealth());
                this.barUntil.computeIfPresent(player.getUniqueId(), (key, until) -> now + 1500L);
            }
        }
        this.barUntil.forEach((uuid, until) -> {
            if (now > until) {
                this.barUntil.remove(uuid);
                BossBar bar = this.bars.remove(uuid);
                if (bar != null) {
                    bar.removeAll();
                }
            }
        });
    }

    void bar(Player player, String text) {
        try {
            player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR, net.md_5.bungee.api.chat.TextComponent.fromLegacyText(text));
        } catch (RuntimeException | LinkageError exception) {
            // нет строки над панелью / no action bar
        }
    }

    /** Полоса вверху экрана: сначала выключена, верх — для босса. / The bar at the top: off at first, the top is for the boss. */
    private boolean topBar() {
        return this.config.getBoolean("top-bar", false);
    }

    /** Вверху экрана — кого бьёшь и сколько у него здоровья. / At the top — who you hit and how much health he has. */
    private void healthBar(Player viewer, Player victim, double health) {
        if (!this.topBar()) {
            return;
        }
        double max = Math.max(1, MapEvent.health(victim));
        BossBar bar = this.bars.get(viewer.getUniqueId());
        if (bar == null) {
            bar = Bukkit.createBossBar(" ", BarColor.RED, BarStyle.SEGMENTED_10);
            if (bar == null) {
                return;
            }
            bar.addPlayer(viewer);
            this.bars.put(viewer.getUniqueId(), bar);
        }
        bar.setTitle(this.plugin.lang().get(viewer, "cb-health", "%player%", victim.getName(), "%health%", String.valueOf((int) Math.ceil(health)), "%max%", String.valueOf((int) Math.round(max)))
                + (victim.getAbsorptionAmount() >= 0.5 && health > 0 ? Text.color(" &e+" + (int) Math.ceil(victim.getAbsorptionAmount())) : "")); // золотые сердца / golden hearts
        bar.setProgress(Math.max(0, Math.min(1, health / max)));
        this.barUntil.put(viewer.getUniqueId(), System.currentTimeMillis() + 8000L);
    }

    // ------------------------------------------------------------------ what a fight forbids

    @EventHandler(priority = EventPriority.LOWEST)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        int left = this.left(player.getUniqueId());
        if (left <= 0 || !this.config.getBoolean("block-commands", true) || player.hasPermission("ibeconomy.combat.bypass")) {
            return;
        }
        String command = event.getMessage().substring(1).split("\\s+")[0].toLowerCase(Locale.ROOT);
        String bare = command.contains(":") ? command.substring(command.indexOf(':') + 1) : command;
        if (this.list("allowed-commands").stream().noneMatch(one -> one.replace("/", "").equalsIgnoreCase(bare))) {
            event.setCancelled(true);
            this.send(player, "cb-no-command", "%seconds%", String.valueOf(left));
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onFly(PlayerToggleFlightEvent event) {
        if (event.isFlying() && this.left(event.getPlayer().getUniqueId()) > 0 && this.config.getBoolean("no-flight", true) && event.getPlayer().getGameMode() != GameMode.CREATIVE) {
            event.setCancelled(true);
            this.hint(event.getPlayer(), "cb-no-flight");
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onGlide(EntityToggleGlideEvent event) {
        if (event.isGliding() && event.getEntity() instanceof Player player && this.left(player.getUniqueId()) > 0 && this.config.getBoolean("no-elytra", false)) {
            event.setCancelled(true);
            this.hint(player, "cb-no-elytra");
        }
    }

    /** Пауза на яблоки, чтобы их не ели подряд. / A pause for apples so that they aren't eaten one after another. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEat(PlayerItemConsumeEvent event) {
        Material type = event.getItem().getType();
        String key = type == Material.ENCHANTED_GOLDEN_APPLE ? "enchanted-apple" : type == Material.GOLDEN_APPLE ? "golden-apple" : null;
        Player player = event.getPlayer();
        if (key == null || !this.works(player) || this.atBoss(player)) {
            return;
        }
        int pause = this.config.getInt("cooldowns." + key, key.equals("enchanted-apple") ? 20 : 0);
        if (pause <= 0 || this.config.getBoolean("cooldowns.only-in-combat", true) && this.left(player.getUniqueId()) <= 0 && this.plugin.extras().arenas().inside(player) == null) {
            return;
        }
        Map<String, Long> mine = this.cooldowns.computeIfAbsent(player.getUniqueId(), uuid -> new ConcurrentHashMap<>());
        long wait = mine.getOrDefault(key, 0L) - System.currentTimeMillis();
        if (wait > 0) {
            event.setCancelled(true);
            this.send(player, "cb-apple-wait", "%seconds%", String.valueOf((wait + 999) / 1000));
            return;
        }
        mine.put(key, System.currentTimeMillis() + pause * 1000L);
        try {
            player.setCooldown(type, pause * 20);
        } catch (RuntimeException exception) {
            // без шторки на предмете / no sweep on the item
        }
    }

    /** 1.6.2: на арене босс, а с игроками он не дерётся: паузы между яблоками нет. / A boss is in the arena and there is no fight with players: no pause between apples. */
    private boolean atBoss(Player player) {
        Arenas.Arena arena = this.plugin.extras().arenas().inside(player);
        return arena != null && !this.config.getBoolean("cooldowns.at-boss", false) && !this.plugin.extras().duels().busy(player.getUniqueId()) && this.plugin.extras().boss().inArena(arena.id)
                && (this.plugin.extras().boss().noPvp(arena.id) || this.left(player.getUniqueId()) <= 0);
    }

    // ------------------------------------------------------------------ leaving and death

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onKick(PlayerKickEvent event) {
        this.kicked.add(event.getPlayer().getUniqueId()); // кик и остановка сервера — не побег / a kick and a server stop are no escape
    }

    /** Выгнал сервер, а не сам вышел. / Kicked by the server, not left by himself. */
    boolean wasKicked(UUID uuid) {
        return this.kicked.contains(uuid);
    }

    /** Арена и дуэли спрашивают первыми (их слушатель LOWEST). / The arena and duels ask first (their listener is LOWEST). */
    boolean escaping(Player player) {
        return this.plugin.isEnabled() && this.config.getBoolean("quit-is-death", true) && !this.kicked.contains(player.getUniqueId()) && this.left(player.getUniqueId()) > 0 && this.works(player);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        if (this.escaping(player)) {
            Fight fight = this.fights.get(uuid);
            Player winner = fight == null || fight.last == null ? null : Bukkit.getPlayer(fight.last);
            this.sayMap(this.group(uuid), "cb-escaped", "%player%", player.getName(), "%killer%", winner == null ? "-" : winner.getName());
            if (this.plugin.extras().arenas().inside(player) == null && player.getHealth() > 0) {
                player.setHealth(0); // вещи выпадают как при обычной смерти / items drop as on a normal death
            }
        }
        this.fights.remove(uuid);
        this.kicked.remove(uuid);
        this.cooldowns.remove(uuid);
        this.hitLines.remove(uuid);
        this.hinted.remove(uuid);
        BossBar bar = this.bars.remove(uuid);
        if (bar != null) {
            bar.removeAll();
        }
        this.barUntil.remove(uuid);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        if (!this.works(victim)) {
            return;
        }
        UUID by = this.killer(victim);
        Player killer = by == null ? null : Bukkit.getPlayer(by);
        this.plugin.tasks().playerLater(victim, () -> this.calm(victim.getUniqueId()), 2L);
        if (by != null && event.getKeepInventory() && this.config.getBoolean("always-drop", false) && !this.plugin.extras().arenas().counts(victim)) {
            // 1.6.2: убил игрок — вещи выпадают, даже если в мире keepInventory / killed by a player — items drop even with keepInventory in the world
            event.setKeepInventory(false);
            if (event.getDrops().isEmpty()) {
                for (ItemStack item : victim.getInventory().getContents()) {
                    if (item != null && !item.getType().isAir() && !item.containsEnchantment(org.bukkit.enchantments.Enchantment.VANISHING_CURSE) && !this.plugin.extras().menuItems().ours(item)) {
                        event.getDrops().add(item.clone());
                    }
                }
            }
        }
        if (killer == null || !this.config.getBoolean("kill-messages", true)) {
            return;
        }
        ItemStack weapon = killer.getInventory().getItemInMainHand();
        String with = weapon == null || weapon.getType() == Material.AIR ? null : Auction.itemName(weapon);
        List<String> lines = this.config.getStringList("messages");
        String line = lines.isEmpty() ? "{t:cb-kill-1}" : lines.get(ThreadLocalRandom.current().nextInt(lines.size()));
        String group = this.group(victim.getUniqueId());
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                online.sendMessage(Text.color(Look.text(this.plugin, online, line).replace("%killer%", killer.getName()).replace("%victim%", victim.getName())
                        .replace("%weapon%", with == null ? this.plugin.lang().get(online, "cb-fists") : with).replace("%health%", String.valueOf((int) Math.ceil(killer.getHealth())))));
            }
        }
        event.setDeathMessage(null); // вместо ванильного — своё / our message instead of the vanilla one
    }

    // ------------------------------------------------------------------ newbies and /pvp

    /** Сколько ещё защищён новичок, мс; 0 — нет. / How long a newbie is still protected, ms; 0 — no. */
    long newbie(Player player) {
        long minutes = this.config.getLong("newbie-minutes", 30);
        if (minutes <= 0 || "1".equals(this.off.get(player.getUniqueId()))) {
            return 0;
        }
        try {
            return Math.max(0, minutes * 60_000L - player.getStatistic(Statistic.PLAY_ONE_MINUTE) * 50L);
        } catch (RuntimeException exception) {
            return 0;
        }
    }

    /** Кто сам снял защиту новичка. / Who has taken his newbie protection off. */
    private final Map<UUID, String> off = new ConcurrentHashMap<>();

    boolean toggle() {
        return this.config.getBoolean("toggle.enabled", false);
    }

    @Override
    public void join(Player player) {
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            if ("off".equals(this.data(uuid, "pvp_mode"))) {
                this.peaceful.add(uuid);
            } else {
                this.peaceful.remove(uuid);
            }
            String done = this.data(uuid, "pvp_newbie");
            if (done != null) {
                this.off.put(uuid, done);
            }
        });
    }

    void command(Player player, String[] args) {
        UUID uuid = player.getUniqueId();
        if (!this.works(player)) {
            this.plugin.extras().liveEvents().notHere(player, this.enabled && !this.other ? this.workNames(this.list("maps")) : List.of());
            return;
        }
        long left = this.newbie(player);
        if (left > 0) {
            if (args.length > 0 && args[0].equalsIgnoreCase("on")) {
                this.off.put(uuid, "1");
                this.plugin.tasks().async(() -> this.data(uuid, "pvp_newbie", "1"));
                this.send(player, "cb-newbie-off");
            } else {
                this.send(player, "cb-newbie-left", "%time%", Look.time(this.plugin, player, left));
            }
            return;
        }
        if (!this.toggle() || !player.hasPermission("ibeconomy.pvp.toggle")) {
            this.send(player, this.left(uuid) > 0 ? "cb-status" : "cb-status-free", "%seconds%", String.valueOf(this.left(uuid)));
            return;
        }
        if (this.stop(player)) {
            return;
        }
        long wait = this.toggled.getOrDefault(uuid, 0L) + this.config.getLong("toggle.cooldown-minutes", 30) * 60_000L - System.currentTimeMillis();
        if (wait > 0 && !player.hasPermission("ibeconomy.admin")) {
            this.send(player, "cb-toggle-wait", "%time%", Look.time(this.plugin, player, wait));
            return;
        }
        boolean peace = args.length > 0 ? args[0].equalsIgnoreCase("off") : !this.peaceful.contains(uuid);
        if (peace) {
            this.peaceful.add(uuid);
        } else {
            this.peaceful.remove(uuid);
        }
        this.toggled.put(uuid, System.currentTimeMillis());
        this.plugin.tasks().async(() -> this.data(uuid, "pvp_mode", peace ? "off" : "on"));
        this.send(player, peace ? "cb-toggle-off" : "cb-toggle-on");
    }

    @Override
    public List<BaseCommand> commands() {
        List<BaseCommand> all = new java.util.ArrayList<>(List.of(this.mode(this.ownName() ? "pvpmode" : this.commandName("pvpmode"), this.commandAliases(List.of()))));
        if (this.ownName() && !this.plugin.extras().arenas().enabled()) {
            all.add(this.mode("pvp", List.of())); // арен нет — /pvp как раньше / no arenas — /pvp as before
        }
        return all;
    }

    /** 1.6.2: /pvp ведёт на арену, а режим зовётся /pvpmode; старое «command: pvp» — то же самое. Своё имя в настройках — /pvp не занимаем. / /pvp leads to the arena and the mode is /pvpmode; the old "command: pvp" means the same. An own name in the settings — /pvp isn't taken. */
    boolean ownName() {
        String name = this.commandName("pvpmode");
        return name.equals("pvp") || name.equals("pvpmode");
    }

    private BaseCommand mode(String name, List<String> aliases) {
        return new BaseCommand(this.plugin, name, aliases, "ibeconomy.pvp") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    Combat.this.command(player, args);
                } else {
                    this.send(sender, "players-only");
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("on", "off") : List.of();
            }
        };
    }

    // ------------------------------------------------------------------ the enchanted apple

    private void recipe() {
        boolean want = this.enabled && this.config.getBoolean("enchanted-apple-recipe", false);
        try {
            boolean have = Bukkit.getRecipe(this.recipe) != null;
            if (want && !have) {
                ShapedRecipe apple = new ShapedRecipe(this.recipe, new ItemStack(Material.ENCHANTED_GOLDEN_APPLE));
                apple.shape("GGG", "GAG", "GGG");
                apple.setIngredient('G', Material.GOLD_BLOCK);
                apple.setIngredient('A', Material.APPLE);
                Bukkit.addRecipe(apple);
            } else if (!want && have) {
                Bukkit.removeRecipe(this.recipe);
            }
        } catch (RuntimeException exception) {
            this.plugin.getLogger().warning("combat.yml: enchanted-apple-recipe: " + exception.getMessage());
        }
    }

    /** combat — true/false, combat_left — секунд, combat_enemy — с кем. / combat — true/false, combat_left — seconds, combat_enemy — with whom. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !params.equals("combat") && !params.equals("combat_left") && !params.equals("combat_enemy")) {
            return null;
        }
        int left = this.left(player.getUniqueId());
        Fight fight = this.fights.get(player.getUniqueId());
        return switch (params) {
            case "combat" -> String.valueOf(left > 0);
            case "combat_left" -> String.valueOf(left);
            default -> left <= 0 || fight == null || fight.last == null || Bukkit.getPlayer(fight.last) == null ? "-" : Bukkit.getPlayer(fight.last).getName();
        };
    }

    void shutdown() {
        this.bars.values().forEach(BossBar::removeAll);
        this.bars.clear();
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
    }
}

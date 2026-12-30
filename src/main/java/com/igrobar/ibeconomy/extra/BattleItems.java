package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

/**
 * 1.6.0: предметы для боя (pvp/battle-items.yml): дезориентация, явная пыль, божья аура, огненный смерч, снежок-заморозка, талисманы и сферы.
 * В предмете записан только его id: сила, радиус и время берутся из файла, поэтому правка действует и на уже выданные.
 * 1.6.0: battle items (pvp/battle-items.yml): disorientation, revealing dust, divine aura, a fire tornado, a freezing snowball, talismans and spheres.
 * An item holds only its id: strength, radius and time come from the file, so an edit works on the ones already given out too.
 */
public final class BattleItems extends Feature implements Listener {
    static final String FILE = "battle-items.yml";
    static final String ADMIN = "ibeconomy.battleitems.admin";
    static final List<String> KINDS = List.of("disorientation", "dust", "aura", "tornado", "freeze", "talisman");
    static final List<String> STATS = List.of("attack_damage", "max_health", "armor", "armor_toughness", "movement_speed", "attack_speed");
    private static final Set<String> PERCENT = Set.of("movement_speed", "attack_speed");
    private static final Set<String> BAD = Set.of("blindness", "nausea", "poison", "wither", "slowness", "weakness", "mining_fatigue", "hunger", "darkness", "unluck", "levitation", "infested", "oozing", "weaving", "wind_charged", "glowing");

    private final NamespacedKey key;
    private final Map<UUID, Map<String, Long>> next = new ConcurrentHashMap<>();
    private final Map<UUID, Long> frozen = new ConcurrentHashMap<>();
    /** Что сейчас даёт талисман: id и числа; поменялись — ставится заново. / What the talisman gives now: the id and the numbers; changed — put on again. */
    private final Map<UUID, String> worn = new ConcurrentHashMap<>();
    private final List<NamespacedKey> recipes = new ArrayList<>();
    private com.igrobar.ibeconomy.platform.Tasks.Handle timer;

    public BattleItems(IBEconomy plugin) {
        super(plugin);
        this.key = new NamespacedKey(plugin, "battle_item");
    }

    @Override
    protected String path() {
        return "battle-items";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    boolean inSafeZones() {
        return this.config.getBoolean("in-safe-zones", false);
    }

    /** Пробная сборка: у трапки был свой список карт; он переходит сюда, теперь список один. / A test build: the trap had its own list of maps; it moves here, there is one list now. */
    @Override
    public void load(org.bukkit.configuration.file.FileConfiguration root) {
        File file = this.plugin.file(FILE);
        File trap = this.plugin.file(Trap.FILE);
        YamlConfiguration old = trap.isFile() ? YamlConfiguration.loadConfiguration(trap) : new YamlConfiguration();
        if (old.isSet("maps")) {
            if (!file.isFile()) {
                this.plugin.saveFile(FILE);
            }
            try {
                List<String> maps = new ArrayList<>(YamlConfiguration.loadConfiguration(file).getStringList("maps"));
                old.getStringList("maps").stream().filter(map -> maps.stream().noneMatch(map::equalsIgnoreCase)).forEach(maps::add);
                String text = YamlCards.set(Files.readString(file.toPath(), StandardCharsets.UTF_8), maps, List.of("maps"));
                String left = YamlCards.set(Files.readString(trap.toPath(), StandardCharsets.UTF_8), null, List.of("maps"));
                if (text != null && left != null) {
                    com.igrobar.ibeconomy.config.ConfigUpgrade.write(file.toPath(), text);
                    com.igrobar.ibeconomy.config.ConfigUpgrade.write(trap.toPath(), left.replaceFirst("(?m)^# Карты, где это работает:.*\\R(?:^#.*\\R)*", ""));
                }
            } catch (java.io.IOException exception) {
                this.plugin.getLogger().warning(FILE + ": " + exception.getMessage());
            }
        }
        super.load(root);
    }

    @Override
    protected void reloaded() {
        this.plugin.tasks().global(this::recipes);
        if (this.timer == null) {
            this.timer = this.plugin.tasks().globalTimer(() -> Bukkit.getOnlinePlayers().forEach(player -> this.plugin.tasks().player(player, () -> this.wear(player))), 20L, 10L);
        }
    }

    boolean works(String group) {
        return this.enabled && this.worksOn(this.list("maps"), group);
    }

    /** На отмеченной карте, а ещё на арене и в дуэли, где они разрешены, даже если арена стоит на другой карте. / On a marked map, and in an arena or a duel where they are allowed, even if the arena is on another map. */
    private boolean works(Player player) {
        return this.here(player) || this.plugin.extras().arenas().itemsHere(player) && !this.itemMaps().isEmpty();
    }

    /** Игрок на отмеченной карте. / The player is on a marked map. */
    boolean here(Player player) {
        return this.enabled && this.worksOn(player, this.list("maps"));
    }

    List<String> names() {
        return this.enabled ? this.workNames(this.list("maps")) : List.of();
    }

    boolean marked() {
        return !this.itemMaps().isEmpty() || !this.plugin.extras().trap().trapMaps().isEmpty();
    }

    List<String> maps() {
        return this.itemMaps();
    }

    private List<String> itemMaps() {
        return this.enabled ? this.workMaps(this.list("maps")) : List.of();
    }

    ConfigurationSection one(String id) {
        ConfigurationSection one = id == null ? null : this.config.getConfigurationSection("items." + id.toLowerCase(Locale.ROOT));
        return one == null || !one.getBoolean("enabled", true) ? null : one;
    }

    List<String> ids() {
        ConfigurationSection items = this.config.getConfigurationSection("items");
        return items == null ? List.of() : items.getKeys(false).stream().filter(id -> this.one(id) != null).toList();
    }

    private static String kind(ConfigurationSection one) {
        return lower(one.getString("kind", "talisman"));
    }

    // ------------------------------------------------------------------ the donation shop

    /** feature товара: "" — обычный, trap, battle — кнопка окна, item:<id> — предмет. / A good's feature: "" — an ordinary one, trap, battle — the window's button, item:<id> — an item. */
    boolean offered(String feature, String group) {
        String what = lower(feature);
        if (what.isEmpty() || group == null) {
            return true;
        }
        if (what.equals("trap")) {
            return this.plugin.extras().trap().works(group);
        }
        if (what.equals("battle")) {
            return this.works(group) || this.plugin.extras().trap().works(group);
        }
        return !what.startsWith("item:") || this.works(group) && this.one(what.substring(5)) != null;
    }

    /** Описание вещи в магазине — сверху, строки магазина — под ним. / The item's description in the shop goes first, the shop's lines below. */
    List<String> shopLore(String feature, List<String> own) {
        String what = lower(feature);
        ConfigurationSection one = what.startsWith("item:") ? this.one(what.substring(5)) : null;
        if (one == null && !what.equals("trap")) {
            return own;
        }
        List<String> all = new ArrayList<>(one == null ? this.plugin.extras().trap().item(1).getItemMeta().getLore() : this.lore(one, Bukkit.getConsoleSender()));
        all.addAll(own);
        return all;
    }

    // ------------------------------------------------------------------ the item

    ItemStack item(String id, int amount) {
        ConfigurationSection one = this.config.getConfigurationSection("items." + id);
        if (one == null) {
            return null;
        }
        Material type = Menu.material(one.getString("item"), Material.PAPER);
        ItemStack item = new ItemStack(type.isItem() && !type.isAir() ? type : Material.PAPER);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            CommandSender console = Bukkit.getConsoleSender();
            meta.setDisplayName(Look.text(this.plugin, console, one.getString("name", id)));
            meta.setLore(this.lore(one, console));
            meta.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, id.toLowerCase(Locale.ROOT));
            item.setItemMeta(meta);
            if (one.getBoolean("glow", true)) {
                item = Menu.glow(item);
            }
        }
        item.setAmount(Math.max(1, Math.min(Math.max(1, item.getMaxStackSize()), amount)));
        return item;
    }

    private List<String> lore(ConfigurationSection one, CommandSender viewer) {
        String kind = kind(one);
        List<String> lore = new ArrayList<>(List.of(this.plugin.lang().get(viewer, "bi-lore-" + (KINDS.contains(kind) ? kind : "talisman"), "%radius%", String.valueOf(one.getInt("radius", 5)),
                "%seconds%", String.valueOf(one.getInt(kind.equals("freeze") ? "freeze-seconds" : "fire-seconds", 3))).split("\n")));
        if (kind.equals("talisman")) {
            for (String stat : STATS) {
                double value = one.getDouble("stats." + stat, 0);
                if (value != 0) {
                    lore.add(Text.color(value > 0 ? "&a+" : "&c") + YamlCards.neat(value) + (PERCENT.contains(stat) ? "%" : "") + " " + this.plugin.lang().get(viewer, "bi-stat-" + stat));
                }
            }
            return lore;
        }
        for (String line : one.getStringList("effects")) {
            String[] parts = line.split(";");
            String name = this.plugin.lang().get(viewer, "effect-" + parts[0].trim().toLowerCase(Locale.ROOT));
            int level = (int) number(parts.length > 1 ? parts[1] : null, 1);
            lore.add(this.plugin.lang().get(viewer, "dr-effect", "%effect%", (name.startsWith("effect-") ? parts[0].trim() : name) + (level > 1 ? " " + Smith.roman(level) : ""), "%time%", Airdrop.clock((long) number(parts.length > 2 ? parts[2] : null, 5) * 1000L)));
        }
        lore.add(this.plugin.lang().get(viewer, "bi-lore-use", "%cooldown%", String.valueOf(one.getInt("cooldown-seconds", 30))));
        return lore;
    }

    String of(ItemStack item) {
        return item == null || !item.hasItemMeta() || item.getItemMeta().getPersistentDataContainer() == null ? null : item.getItemMeta().getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
    }

    /** Предмет для боя или трапка: скупщик ресурсов их не берёт никогда. / A battle item or a trap: the resource buyer never takes them. */
    boolean special(ItemStack item) {
        return this.of(item) != null || this.plugin.extras().trap().ours(item);
    }

    /** Продавать их игрокам можно только через аукцион (auction-only). / They may be sold to players only at the auction (auction-only). */
    boolean onlyAuction(ItemStack item) {
        return this.config.getBoolean("auction-only", true) && this.special(item);
    }

    private String name(String id, CommandSender viewer) {
        ConfigurationSection one = this.config.getConfigurationSection("items." + id);
        return Text.color(this.plugin.extras().shop().localize(one == null ? id : one.getString("name", id), viewer));
    }

    // ------------------------------------------------------------------ recipes

    static List<Material> grid(List<String> lines) {
        List<Material> out = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            Material material = i < lines.size() ? Material.matchMaterial(String.valueOf(lines.get(i)).trim()) : null;
            out.add(material == null || !material.isItem() || material.isAir() ? null : material);
        }
        return out;
    }

    private boolean craftable(ConfigurationSection one) {
        return one != null && one.getBoolean("recipe.enabled", true) && grid(one.getStringList("recipe.grid")).stream().anyMatch(Objects::nonNull);
    }

    private void recipes() {
        this.recipes.forEach(Bukkit::removeRecipe);
        this.recipes.clear();
        if (!this.enabled || this.list("maps").isEmpty()) {
            return;
        }
        for (String id : this.ids()) {
            ConfigurationSection one = this.one(id);
            if (!this.craftable(one)) {
                continue;
            }
            try {
                NamespacedKey name = new NamespacedKey(this.plugin, "battle_" + id.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_./-]", "_"));
                List<Material> grid = grid(one.getStringList("recipe.grid"));
                StringBuilder cells = new StringBuilder();
                for (int i = 0; i < 9; i++) {
                    cells.append(grid.get(i) == null ? ' ' : (char) ('A' + i));
                }
                ShapedRecipe shaped = new ShapedRecipe(name, this.item(id, Math.max(1, one.getInt("recipe.amount", 1))));
                shaped.shape(cells.substring(0, 3), cells.substring(3, 6), cells.substring(6, 9));
                for (int i = 0; i < 9; i++) {
                    if (grid.get(i) != null) {
                        shaped.setIngredient((char) ('A' + i), grid.get(i));
                    }
                }
                Bukkit.removeRecipe(name);
                Bukkit.addRecipe(shaped);
                this.recipes.add(name);
            } catch (RuntimeException exception) {
                this.plugin.getLogger().warning(FILE + ": " + id + ": recipe: " + exception.getMessage());
            }
        }
    }

    /** Крафтится только на отмеченных картах; сам предмет в чужой рецепт не идёт. / Crafted only on the marked maps; the item itself isn't an ingredient. */
    @EventHandler(priority = EventPriority.HIGH)
    public void onCraft(PrepareItemCraftEvent event) {
        for (ItemStack item : event.getInventory().getMatrix()) {
            if (this.of(item) != null) {
                event.getInventory().setResult(null);
                return;
            }
        }
        if (this.of(event.getInventory().getResult()) != null && event.getView().getPlayer() instanceof Player player && !this.here(player)) {
            event.getInventory().setResult(null);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onDispense(BlockDispenseEvent event) {
        if (this.of(event.getItem()) != null) {
            event.setCancelled(true); // раздатчик не выстрелит предметом впустую / a dispenser won't waste the item
        }
    }

    // ------------------------------------------------------------------ using

    @EventHandler(priority = EventPriority.LOW)
    public void onUse(PlayerInteractEvent event) {
        String id = event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK ? null : this.of(event.getItem());
        if (id == null) {
            return;
        }
        ConfigurationSection one = this.one(id);
        if (one != null && kind(one).equals("talisman")) {
            return; // просто в руке: сундук под рукой откроется / just held: a chest in front opens
        }
        event.setCancelled(true);
        this.use(event.getPlayer(), id, one, event.getHand() == EquipmentSlot.OFF_HAND);
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntity(PlayerInteractEntityEvent event) {
        ItemStack item = event.getHand() == EquipmentSlot.OFF_HAND ? event.getPlayer().getInventory().getItemInOffHand() : event.getPlayer().getInventory().getItemInMainHand();
        ConfigurationSection one = this.one(this.of(item));
        if (one != null && !kind(one).equals("talisman")) {
            event.setCancelled(true); // пылью не кормят лошадей / dust isn't for feeding horses
            this.use(event.getPlayer(), this.of(item), one, event.getHand() == EquipmentSlot.OFF_HAND);
        }
    }

    private void use(Player player, String id, ConfigurationSection one, boolean off) {
        if (!player.hasPermission("ibeconomy.battleitems")) {
            this.send(player, "no-permission");
            return;
        }
        if (this.plugin.extras().arenas().noItems(player, true)) {
            return;
        }
        if (one == null || !this.works(player)) {
            this.plugin.extras().liveEvents().notHere(player, one == null ? List.of() : this.names());
            return;
        }
        if (this.blocked(player) || player.getGameMode() == GameMode.SPECTATOR) {
            return;
        }
        if (this.plugin.extras().arenas().inside(player) == null && !this.config.getBoolean("in-safe-zones", false) && WorldGuardBridge.noPvp(player.getLocation())) {
            this.send(player, "bi-safe-zone");
            return;
        }
        long now = System.currentTimeMillis();
        Map<String, Long> mine = this.next.computeIfAbsent(player.getUniqueId(), key -> new ConcurrentHashMap<>());
        long wait = mine.getOrDefault(id, 0L) - now;
        if (wait > 0) {
            this.send(player, "bi-wait", "%item%", this.name(id, player), "%seconds%", String.valueOf((wait + 999) / 1000));
            return;
        }
        double radius = Math.max(1, Math.min(50, one.getDouble("radius", 5)));
        String kind = kind(one);
        int hit = switch (kind) {
            case "disorientation" -> this.disorient(player, one, radius);
            case "dust" -> this.reveal(player, one, radius);
            case "aura" -> this.bless(player, one, radius);
            case "tornado" -> this.burn(player, one, radius);
            case "freeze" -> this.launch(player, id);
            default -> -1;
        };
        if (hit < 0) {
            return;
        }
        mine.put(id, now + Math.max(0, one.getLong("cooldown-seconds", 30)) * 1000L);
        if (player.getGameMode() != GameMode.CREATIVE) {
            ItemStack hand = off ? player.getInventory().getItemInOffHand() : player.getInventory().getItemInMainHand();
            if (id.equals(this.of(hand))) {
                ItemStack rest = hand.clone();
                rest.setAmount(hand.getAmount() - 1);
                ItemStack put = rest.getAmount() < 1 ? null : rest;
                if (off) {
                    player.getInventory().setItemInOffHand(put);
                } else {
                    player.getInventory().setItemInMainHand(put);
                }
            }
        }
        if (!kind.equals("freeze") && !kind.equals("aura")) {
            this.send(player, "bi-done", "%item%", this.name(id, player), "%count%", String.valueOf(hit));
        }
    }

    /** Свой: сам игрок или соклановец. / A friend: the player himself or a clanmate. */
    private boolean friend(Player player, Player other) {
        if (player.equals(other)) {
            return true;
        }
        Object clan = this.plugin.extras().clanSystem().clanOf(player.getUniqueId());
        return clan != null && clan.equals(this.plugin.extras().clanSystem().clanOf(other.getUniqueId()));
    }

    /** Кому можно навредить: рядом, не свой, на той же арене, не чужой дуэлянт, не новичок и не в зоне без боя. / Who may be harmed: near, no friend, in the same arena, no stranger's duellist, no newbie, not in a no-fight zone. */
    private List<Player> enemies(Player player, Location at, double radius) {
        Extras extras = this.plugin.extras();
        Arenas.Session mine = extras.arenas().session(player.getUniqueId());
        List<Player> out = new ArrayList<>();
        for (Player other : at.getWorld().getPlayers()) {
            if (other.isDead() || other.getGameMode() == GameMode.CREATIVE || other.getGameMode() == GameMode.SPECTATOR || other.getLocation().distanceSquared(at) > radius * radius) {
                continue;
            }
            boolean duel = extras.duels().pair(player.getUniqueId(), other.getUniqueId());
            Arenas.Session theirs = extras.arenas().session(other.getUniqueId());
            boolean together = mine == null ? theirs == null : theirs != null && theirs.arena.id.equals(mine.arena.id) && theirs.safeUntil < System.currentTimeMillis();
            if (!together || !duel && (this.friend(player, other) || extras.duels().apart(player.getUniqueId(), other.getUniqueId())) || player.equals(other)
                    || mine != null && !duel && extras.boss().noPvp(mine.arena.id) || !extras.combat().open(player, other) || mine == null && !this.config.getBoolean("in-safe-zones", false) && WorldGuardBridge.noPvp(other.getLocation())) {
                continue;
            }
            out.add(other);
        }
        return out;
    }

    private static List<PotionEffect> effects(ConfigurationSection one) {
        List<PotionEffect> out = new ArrayList<>();
        for (String line : one.getStringList("effects")) {
            String[] parts = line.split(";");
            PotionEffectType type = PrivateBlocks.effectType(parts[0].trim());
            if (type != null) {
                out.add(new PotionEffect(type, Math.max(1, (int) number(parts.length > 2 ? parts[2] : null, 5)) * 20, Math.max(0, (int) number(parts.length > 1 ? parts[1] : null, 1) - 1)));
            }
        }
        return out;
    }

    private int disorient(Player player, ConfigurationSection one, double radius) {
        List<Player> enemies = this.enemies(player, player.getLocation(), radius);
        for (Player other : enemies) {
            effects(one).forEach(other::addPotionEffect);
            this.plugin.extras().combat().fight(player, other);
        }
        MapEvent.effect(player.getLocation().add(0, 1, 0), Particle.SONIC_BOOM, 3, 1);
        MapEvent.sound(player.getLocation(), "entity.warden.sonic_boom", 1f);
        return enemies.size();
    }

    private int reveal(Player player, ConfigurationSection one, double radius) {
        List<Player> enemies = this.enemies(player, player.getLocation(), radius);
        for (Player other : enemies) {
            other.removePotionEffect(PotionEffectType.INVISIBILITY);
            effects(one).forEach(other::addPotionEffect);
            this.plugin.extras().combat().fight(player, other);
        }
        MapEvent.effect(player.getLocation().add(0, 1, 0), Particle.END_ROD, 120, radius / 3);
        MapEvent.sound(player.getLocation(), "block.amethyst_block.chime", 2f);
        return enemies.size();
    }

    /** Себе и соклановцам рядом: плохое долой, хорошее — из effects. / For himself and clanmates near: the bad goes, the good comes from effects. */
    private int bless(Player player, ConfigurationSection one, double radius) {
        int count = 0;
        for (Player other : player.getWorld().getPlayers()) {
            if (other.isDead() || !this.friend(player, other) || other.getLocation().distanceSquared(player.getLocation()) > radius * radius || this.plugin.extras().duels().apart(player.getUniqueId(), other.getUniqueId()) && !player.equals(other)) {
                continue;
            }
            for (PotionEffect effect : List.copyOf(other.getActivePotionEffects())) {
                if (BAD.contains(effect.getType().getKey().getKey())) {
                    other.removePotionEffect(effect.getType());
                }
            }
            this.frozen.remove(other.getUniqueId());
            other.setFreezeTicks(0);
            other.setFireTicks(0);
            effects(one).forEach(other::addPotionEffect);
            count++;
        }
        MapEvent.effect(player.getLocation().add(0, 1, 0), Particle.HAPPY_VILLAGER, 60, 1.2);
        MapEvent.sound(player.getLocation(), "block.beacon.activate", 1f);
        return count;
    }

    private int burn(Player player, ConfigurationSection one, double radius) {
        List<Player> enemies = this.enemies(player, player.getLocation(), radius);
        for (Player other : enemies) {
            other.setFireTicks(Math.max(other.getFireTicks(), Math.max(1, one.getInt("fire-seconds", 8)) * 20));
            this.plugin.extras().combat().fight(player, other);
        }
        this.spiral(player.getLocation(), radius, 0);
        MapEvent.sound(player.getLocation(), "entity.blaze.shoot", 1.5f);
        return enemies.size();
    }

    /** Огонь закручивается от игрока к краю; блоки не горят. / The fire winds from the player to the edge; no block burns. */
    private void spiral(Location centre, double radius, int step) {
        if (step >= 20) {
            return;
        }
        double far = radius * (step + 1) / 20;
        for (int arm = 0; arm < 4; arm++) {
            double angle = step * 0.5 + arm * Math.PI / 2;
            MapEvent.effect(centre.clone().add(Math.cos(angle) * far, 0.3 + step * 0.1, Math.sin(angle) * far), Particle.FLAME, 6, 0.15);
        }
        this.plugin.tasks().locationLater(centre, () -> this.spiral(centre, radius, step + 1), 1L);
    }

    private int launch(Player player, String id) {
        Snowball ball = player.launchProjectile(Snowball.class);
        ball.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, id);
        MapEvent.sound(player.getLocation(), "entity.snowball.throw", 1f);
        return 0;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onLand(ProjectileHitEvent event) {
        String id = !(event.getEntity() instanceof Snowball ball) || ball.getPersistentDataContainer() == null ? null : ball.getPersistentDataContainer().get(this.key, PersistentDataType.STRING);
        ConfigurationSection one = this.one(id);
        if (one == null || !(event.getEntity().getShooter() instanceof Player player) || !player.isOnline()) {
            return;
        }
        Location at = event.getEntity().getLocation();
        int seconds = Math.max(1, Math.min(30, one.getInt("freeze-seconds", 3)));
        if (!at.getWorld().equals(player.getWorld())) {
            return;
        }
        for (Player other : this.enemies(player, at, Math.max(1, one.getDouble("radius", 3)))) {
            this.frozen.put(other.getUniqueId(), System.currentTimeMillis() + seconds * 1000L);
            other.setFreezeTicks(Math.max(other.getFreezeTicks(), seconds * 20 + 40));
            this.send(other, "bi-frozen", "%seconds%", String.valueOf(seconds));
            this.plugin.extras().combat().fight(player, other);
        }
        MapEvent.effect(at, Particle.SNOWFLAKE, 80, 1.2);
        MapEvent.sound(at, "block.glass.break", 1.5f);
    }

    /** Застыл: повернуть голову можно, идти и прыгать нельзя, падать можно. / Frozen: may turn the head, can't walk or jump, may fall. */
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        if (this.frozen.isEmpty() || event.getTo() == null || event instanceof org.bukkit.event.player.PlayerTeleportEvent) {
            return;
        }
        Long until = this.frozen.get(event.getPlayer().getUniqueId());
        if (until == null) {
            return;
        }
        if (until < System.currentTimeMillis()) {
            this.frozen.remove(event.getPlayer().getUniqueId());
            return;
        }
        Location from = event.getFrom();
        Location to = event.getTo();
        if (from.getX() != to.getX() || from.getZ() != to.getZ() || to.getY() > from.getY()) {
            Location stay = to.clone();
            stay.setX(from.getX());
            stay.setZ(from.getZ());
            stay.setY(Math.min(from.getY(), to.getY()));
            event.setTo(stay);
        }
    }

    // ------------------------------------------------------------------ talismans and spheres

    /** Талисман в левой руке действует, пока он там. / A talisman in the left hand works while it is there. */
    private void wear(Player player) {
        ConfigurationSection one = null;
        String id = null;
        if (this.enabled && player.isOnline() && !player.isDead()) {
            id = this.of(player.getInventory().getItemInOffHand());
            one = id == null || !this.works(player) || this.plugin.extras().arenas().noItems(player, false) ? null : this.one(id);
        }
        if (one != null && !kind(one).equals("talisman")) {
            one = null;
        }
        StringBuilder now = new StringBuilder();
        if (one != null) {
            now.append(id);
            for (String stat : STATS) {
                now.append(';').append(one.getDouble("stats." + stat, 0));
            }
        }
        String before = this.worn.getOrDefault(player.getUniqueId(), "");
        if (before.contentEquals(now)) {
            return;
        }
        this.strip(player);
        if (one == null) {
            this.worn.remove(player.getUniqueId());
            return;
        }
        this.worn.put(player.getUniqueId(), now.toString());
        for (String stat : STATS) {
            double value = one.getDouble("stats." + stat, 0);
            AttributeInstance attribute = value == 0 ? null : Attributes.get(player, stat);
            if (attribute != null) {
                attribute.addModifier(new AttributeModifier(new NamespacedKey(this.plugin, "talisman_" + stat), PERCENT.contains(stat) ? value / 100 : value,
                        PERCENT.contains(stat) ? AttributeModifier.Operation.ADD_SCALAR : AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
            }
        }
        this.plugin.extras().combat().bar(player, this.plugin.lang().get(player, "bi-worn", "%item%", this.name(id, player)));
    }

    /** Снять всё, что дал талисман, — и то, что осталось после падения сервера. / Take off everything a talisman gave, and what was left after a crash. */
    private void strip(Player player) {
        for (String stat : STATS) {
            AttributeInstance attribute = Attributes.get(player, stat);
            if (attribute == null) {
                continue;
            }
            for (AttributeModifier modifier : List.copyOf(attribute.getModifiers())) {
                if (modifier.getKey().equals(new NamespacedKey(this.plugin, "talisman_" + stat))) {
                    attribute.removeModifier(modifier);
                }
            }
        }
    }

    @Override
    public void join(Player player) {
        super.join(player);
        this.plugin.tasks().playerLater(player, () -> {
            if (!this.worn.containsKey(player.getUniqueId())) {
                this.strip(player);
            }
            if (this.here(player)) {
                for (NamespacedKey recipe : List.copyOf(this.recipes)) {
                    try {
                        player.discoverRecipe(recipe);
                    } catch (RuntimeException | LinkageError exception) {
                        return; // нет книги рецептов / no recipe book
                    }
                }
            }
        }, 40L);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.frozen.remove(event.getPlayer().getUniqueId());
        if (this.worn.remove(event.getPlayer().getUniqueId()) != null) {
            this.strip(event.getPlayer());
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onRespawn(PlayerRespawnEvent event) {
        this.frozen.remove(event.getPlayer().getUniqueId());
        this.worn.put(event.getPlayer().getUniqueId(), "?"); // проверить заново / check again
    }

    void shutdown() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (this.worn.remove(player.getUniqueId()) != null) {
                this.strip(player);
            }
        }
    }

    @Override
    protected void forget(UUID uuid) {
        Map<String, Long> mine = this.next.get(uuid);
        if (mine != null && mine.values().stream().allMatch(at -> at < System.currentTimeMillis())) {
            this.next.remove(uuid); // перезашёл — откат не сбросился / rejoining doesn't reset the cooldown
        }
    }

    // ------------------------------------------------------------------ /battleitems

    /** Список: что бывает; клик — рецепт. / The list: what there is; a click — the recipe. */
    void open(Player player) {
        String group = this.group(player.getUniqueId());
        boolean trap = this.plugin.extras().trap().works(group);
        List<String> ids = this.works(group) ? this.ids() : List.of();
        if (!trap && ids.isEmpty()) {
            java.util.Set<String> maps = new java.util.LinkedHashSet<>(this.itemMaps());
            maps.addAll(this.plugin.extras().trap().trapMaps());
            this.plugin.extras().liveEvents().notHere(player, new ArrayList<>(maps));
            if (maps.isEmpty()) {
                return;
            }
            trap = !this.plugin.extras().trap().trapMaps().isEmpty(); // на другой карте рецепты всё равно видно / the recipes can be seen on another map too
            ids = this.itemMaps().isEmpty() ? List.of() : this.ids();
        }
        Map<ItemStack, Runnable> all = new LinkedHashMap<>();
        if (trap) {
            all.put(this.shown(this.plugin.extras().trap().item(1), null, player, true), () -> this.plugin.extras().trap().open(player));
        }
        for (String id : ids) {
            boolean craft = this.craftable(this.one(id));
            all.put(this.shown(this.item(id, 1), id, player, craft), craft ? () -> this.recipe(player, id) : null);
        }
        int rows = Math.max(3, Math.min(6, (all.size() + 6) / 7 + 2));
        Menu menu = new Menu(rows, this.plugin.lang().get(player, "bi-title-window")).framed();
        int i = 0;
        for (Map.Entry<ItemStack, Runnable> one : all.entrySet()) {
            int slot = 9 + i / 7 * 9 + 1 + i % 7;
            i++;
            if (slot >= rows * 9 - 9) {
                break;
            }
            menu.set(slot, one.getKey(), one.getValue() == null ? null : click -> {
                this.plugin.extras().mainMenu().cameFrom(click.player(), "act:battleitems"); // «Назад» из рецепта — в этот список / Back from a recipe — to this list
                one.getValue().run();
            });
        }
        menu.open(player);
    }

    private ItemStack shown(ItemStack item, String id, Player player, boolean craft) {
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            List<String> lore = new ArrayList<>(id == null ? meta.hasLore() ? meta.getLore() : List.<String>of() : this.lore(this.one(id), player));
            if (id != null) {
                meta.setDisplayName(this.name(id, player));
            }
            lore.add("");
            lore.add(this.plugin.lang().get(player, craft ? "bi-click-recipe" : "bi-no-recipe"));
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }

    private void recipe(Player player, String id) {
        ConfigurationSection one = this.one(id);
        if (one == null) {
            return;
        }
        Menu menu = new Menu(5, this.name(id, player)).framed();
        List<Material> grid = grid(one.getStringList("recipe.grid"));
        for (int i = 0; i < 9; i++) {
            menu.set(Trap.CELLS[i], grid.get(i) == null ? null : new ItemStack(grid.get(i)), null);
        }
        menu.set(23, new Look(this.plugin, player).gap().text("tp-craft-lore").on(Material.CRAFTING_TABLE, this.plugin.lang().get(player, "tp-craft")), null);
        ItemStack show = this.item(id, Math.max(1, one.getInt("recipe.amount", 1)));
        ItemMeta meta = show.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(this.name(id, player));
            meta.setLore(this.lore(one, player));
            show.setItemMeta(meta);
        }
        menu.set(25, show, null);
        menu.open(player);
    }

    @Override
    public List<BaseCommand> commands() {
        BattleItems self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("battleitems"), this.commandAliases(List.of()), "ibeconomy.battleitems") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length >= 3 && args[0].equalsIgnoreCase("give") && sender.hasPermission(ADMIN)) {
                    Player target = Bukkit.getPlayerExact(args[1]);
                    ItemStack item = self.item(args[2].toLowerCase(Locale.ROOT), 1);
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", args[1]);
                    } else if (item == null) {
                        this.send(sender, "bi-usage", "%label%", label, "%list%", String.join(", ", self.ids()));
                    } else {
                        int amount = args.length > 3 && args[3].matches("\\d{1,3}") ? Math.max(1, Math.min(640, Integer.parseInt(args[3]))) : 1;
                        self.plugin.tasks().player(target, () -> Goods.give(self.plugin, target, item, amount));
                        this.send(sender, "bi-given", "%player%", target.getName(), "%item%", self.name(args[2].toLowerCase(Locale.ROOT), sender), "%amount%", String.valueOf(amount));
                    }
                } else if (sender instanceof Player player && args.length == 0) {
                    self.open(player);
                } else {
                    this.send(sender, "bi-usage", "%label%", label, "%list%", String.join(", ", self.ids()));
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return !sender.hasPermission(ADMIN) ? List.of() : args.length == 1 ? List.of("give") : args.length == 2 ? null : args.length == 3 ? self.ids() : args.length == 4 ? List.of("1", "4", "16") : List.of();
            }
        });
    }
}

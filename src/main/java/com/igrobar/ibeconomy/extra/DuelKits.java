package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Allay;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Hanging;
import org.bukkit.entity.Player;
import org.bukkit.entity.Trident;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.hanging.HangingPlaceEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerArmorStandManipulateEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerPickupArrowEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 1.6.2: киты сервера для дуэлей (pvp/duel-kits.yml). На время боя свои вещи игрока лежат в памяти и в его собственных данных: они сохраняются вместе с
 * инвентарём, поэтому после падения сервера ничего не теряется и не удваивается. Вынести кит из боя нельзя.
 * 1.6.2: the server's kits for duels (pvp/duel-kits.yml). During the fight the player's own things are kept in memory and in his own data: they are saved
 * together with the inventory, so nothing is lost or doubled after a crash. A kit can't be taken out of the fight.
 */
final class DuelKits implements Listener {
    static final String FILE = "duel-kits.yml";

    private record Own(ItemStack[] items, int level, float exp, int food, float saturation, double health, List<PotionEffect> effects) {
    }

    private final IBEconomy plugin;
    private final Duels duels;
    private final NamespacedKey key;
    private final NamespacedKey shot;
    private final Map<UUID, Own> held = new ConcurrentHashMap<>();
    private volatile YamlConfiguration yaml = new YamlConfiguration();

    DuelKits(IBEconomy plugin, Duels duels) {
        this.plugin = plugin;
        this.duels = duels;
        this.key = new NamespacedKey(plugin, "duel_own");
        this.shot = new NamespacedKey(plugin, "duel_shot");
    }

    void load() {
        this.plugin.saveFile(FILE);
        YamlConfiguration next = new YamlConfiguration();
        try {
            next.load(this.plugin.file(FILE));
            this.yaml = next;
        } catch (java.io.IOException | org.bukkit.configuration.InvalidConfigurationException exception) {
            this.plugin.getLogger().warning("pvp/" + FILE + ": " + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------ the kits

    private ConfigurationSection kit(String id) {
        return id == null ? null : this.yaml.getConfigurationSection("kits." + id);
    }

    /** Киты, которые можно выбрать этому игроку. / The kits this player may choose. */
    List<String> ids(Player player) {
        ConfigurationSection all = this.yaml.getConfigurationSection("kits");
        if (all == null) {
            return List.of();
        }
        return all.getKeys(false).stream().filter(id -> {
            ConfigurationSection kit = all.getConfigurationSection(id);
            String need = kit == null ? "" : kit.getString("permission", "");
            return kit != null && kit.getBoolean("enabled", true) && (need.isBlank() || player.hasPermission(need)) && !this.items(kit).isEmpty();
        }).toList();
    }

    String name(String id, CommandSender viewer) {
        ConfigurationSection kit = this.kit(id);
        return kit == null ? String.valueOf(id) : Look.text(this.plugin, viewer, kit.getString("name", id));
    }

    /** Одним словом для команды: «мечник». / One word for the command. */
    String word(String id, CommandSender viewer) {
        String word = Text.strip(Text.color(this.name(id, viewer))).trim().replaceAll("\\s+", "_").toLowerCase(Locale.ROOT);
        return word.isEmpty() ? id : word;
    }

    /** Кит по слову из команды: id или название. / A kit by the command's word: the id or the name. */
    String find(Player player, String typed) {
        String word = Duels.plain(typed);
        return this.ids(player).stream().filter(id -> Duels.plain(id).equals(word) || Duels.plain(this.word(id, player)).equals(word)).findFirst().orElse(null);
    }

    Material icon(String id) {
        return Menu.material(this.kit(id) == null ? null : this.kit(id).getString("icon"), Material.IRON_CHESTPLATE);
    }

    /** Место → вещь. / Place → item. */
    private Map<Integer, ItemStack> items(ConfigurationSection kit) {
        Map<Integer, ItemStack> out = new LinkedHashMap<>();
        ConfigurationSection items = kit == null ? null : kit.getConfigurationSection("items");
        if (items == null) {
            return out;
        }
        for (String place : items.getKeys(false)) {
            ConfigurationSection one = items.getConfigurationSection(place);
            ItemStack stack = one == null ? null : Goods.item(this.plugin, one);
            if (stack == null) {
                continue; // такой вещи нет на этой версии / no such item on this version
            }
            for (int slot : places(place)) {
                out.put(slot, stack.clone());
            }
        }
        return out;
    }

    private static final List<String> WORN = List.of("boots", "leggings", "chestplate", "helmet", "offhand");

    /** "5-20", "helmet" → ячейки инвентаря. / → the inventory's slots. */
    private static List<Integer> places(String place) {
        int worn = WORN.indexOf(place.toLowerCase(Locale.ROOT));
        if (worn >= 0) {
            return List.of(36 + worn);
        }
        String[] parts = place.split("-");
        int from = (int) Feature.number(parts[0], -1);
        int to = parts.length > 1 ? (int) Feature.number(parts[1], -1) : from;
        List<Integer> out = new ArrayList<>();
        for (int slot = Math.max(0, from); slot <= Math.min(40, to); slot++) {
            out.add(slot);
        }
        return out;
    }

    /** Для редактора: каждая ячейка отдельно, как записана в файле. / For the editor: every slot by itself, as written in the file. */
    Map<Integer, Map<String, Object>> raw(String id) {
        Map<Integer, Map<String, Object>> out = new java.util.TreeMap<>();
        ConfigurationSection items = this.kit(id) == null ? null : this.kit(id).getConfigurationSection("items");
        for (String place : items == null ? java.util.Set.<String>of() : items.getKeys(false)) {
            ConfigurationSection one = items.getConfigurationSection(place);
            for (int slot : one == null ? List.<Integer>of() : places(place)) {
                out.put(slot, new LinkedHashMap<>(one.getValues(false)));
            }
        }
        return out;
    }

    /** Ячейки обратно в настройки. / The slots back into the settings. */
    static Map<String, Object> places(Map<Integer, Map<String, Object>> raw) {
        Map<String, Object> out = new LinkedHashMap<>();
        raw.forEach((slot, one) -> out.put(slot < 36 ? String.valueOf(slot) : WORN.get(slot - 36), one));
        return out;
    }

    ItemStack one(Map<String, Object> raw) {
        return Goods.item(this.plugin, new org.bukkit.configuration.MemoryConfiguration().createSection("one", raw));
    }

    static Map<String, Object> write(ItemStack stack) {
        Map<String, Object> one = new LinkedHashMap<>();
        ItemStack clean = DupeWatch.clean(stack.clone());
        one.put("item", clean.hasItemMeta() ? "data:" + Signs.encode(clean) : clean.getType().name());
        one.put("amount", clean.getAmount());
        return one;
    }

    /** Что в ките, строками. / What is in the kit, as lines. */
    List<String> lines(String id) {
        Map<String, Integer> all = new LinkedHashMap<>();
        this.items(this.kit(id)).values().forEach(stack -> all.merge(title(stack), stack.getAmount(), Integer::sum));
        List<String> out = new ArrayList<>();
        for (Map.Entry<String, Integer> one : all.entrySet()) {
            if (out.size() >= 14) {
                out.add(Text.color("&8…"));
                break;
            }
            out.add(Text.color("&8• &f" + one.getKey() + (one.getValue() > 1 ? " &7×" + one.getValue() : "")));
        }
        return out;
    }

    private static String title(ItemStack stack) {
        if (stack.hasItemMeta() && stack.getItemMeta().hasDisplayName()) {
            return Auction.itemName(stack);
        }
        if (stack.getItemMeta() instanceof org.bukkit.inventory.meta.PotionMeta potion) {
            try {
                if (potion.getBasePotionType() != null) {
                    String type = potion.getBasePotionType().name().toLowerCase(Locale.ROOT);
                    boolean strong = type.startsWith("strong_");
                    return Look.mark(stack, type.replaceFirst("^(strong|long)_", "")) + (strong ? " II" : "");
                }
            } catch (RuntimeException | LinkageError exception) {
                // название зелья не важно / the potion's name doesn't matter
            }
        }
        ItemStack one = stack.clone();
        one.setAmount(1);
        return Look.mark(one); // название на языке игрока / the name in the player's language
    }

    /** Инвентарь админа — в настройки кита. / The admin's inventory into the kit's settings. */
    Map<String, Object> snapshot(Player player) {
        Map<String, Object> out = new LinkedHashMap<>();
        ItemStack[] all = player.getInventory().getContents();
        for (int i = 0; i < Math.min(41, all.length); i++) {
            ItemStack stack = all[i];
            if (stack == null || stack.getType().isAir() || this.plugin.extras().menuItems().ours(stack)) {
                continue;
            }
            out.put(i < 36 ? String.valueOf(i) : WORN.get(i - 36), write(stack));
        }
        return out;
    }

    /** Посмотреть: вещи кита в инвентарь админа, лишнее — под ноги. / To look: the kit's items into the admin's inventory. */
    void hand(Player player, String id) {
        this.items(this.kit(id)).values().forEach(stack -> {
            this.plugin.extras().dupeWatch().explain(player.getUniqueId(), stack);
            int free = player.getInventory().firstEmpty(); // целой стопкой, даже 99 зелий / as a whole stack, even 99 potions
            if (free >= 0) {
                player.getInventory().setItem(free, stack);
            } else {
                player.getWorld().dropItemNaturally(player.getLocation(), stack);
            }
        });
    }

    // ------------------------------------------------------------------ own things away and back

    /** Сейчас с китом сервера: своих вещей при нём нет. / With a server kit now: none of his own things are on him. */
    boolean kitted(UUID uuid) {
        return this.held.containsKey(uuid);
    }

    /** Убрать свои вещи и выдать кит; false — вещи не удалось сохранить, ничего не тронуто. / Put own things away and hand the kit out; false — couldn't save them, nothing is touched. */
    boolean equip(Player player, String id) {
        UUID uuid = player.getUniqueId();
        if (this.held.containsKey(uuid)) {
            return true;
        }
        player.closeInventory(); // вещи с курсора и из сетки крафта вернутся в инвентарь / things on the cursor and in the crafting grid go back to the inventory
        PlayerInventory inventory = player.getInventory();
        ItemStack[] items = copy(inventory.getContents());
        Own own = new Own(items, player.getLevel(), player.getExp(), player.getFoodLevel(), player.getSaturation(), player.getHealth(), List.copyOf(player.getActivePotionEffects()));
        byte[] data = pack(own);
        Own check = data == null ? null : unpack(data);
        if (check == null || count(check.items()) != count(items)) {
            this.plugin.getLogger().warning("duels: " + player.getName() + "'s items can't be stored on this server, the kit duel is cancelled.");
            return false;
        }
        player.getPersistentDataContainer().set(this.key, PersistentDataType.BYTE_ARRAY, data);
        this.held.put(uuid, own);
        inventory.clear();
        own.effects().forEach(effect -> player.removePotionEffect(effect.getType()));
        player.setHealth(MapEvent.health(player));
        player.setFoodLevel(20);
        player.setSaturation(10);
        player.setFireTicks(0);
        this.items(this.kit(id)).forEach(inventory::setItem);
        inventory.setHeldItemSlot(0);
        for (String line : this.kit(id) == null ? List.<String>of() : this.kit(id).getStringList("effects")) {
            PotionEffect effect = Goods.effect(line);
            if (effect != null) {
                player.addPotionEffect(effect);
            }
        }
        player.updateInventory();
        return true;
    }

    /** Забрать кит и вернуть своё. Мёртвому — только вещи и опыт. / Take the kit away and give own things back. To a dead one — only the things and the experience. */
    void giveBack(Player player) {
        Own own = this.held.remove(player.getUniqueId());
        if (own != null) {
            try { // брошенный из кита жемчуг уже никуда не перенесёт / a pearl thrown from the kit won't take him anywhere any more
                for (org.bukkit.entity.EnderPearl pearl : player.getWorld().getEntitiesByClass(org.bukkit.entity.EnderPearl.class)) {
                    if (player.equals(pearl.getShooter())) {
                        pearl.remove();
                    }
                }
            } catch (RuntimeException exception) {
                // Folia: чужой участок мира / another region of the world
            }
            this.back(player, own);
        }
    }

    private void back(Player player, Own own) {
        if (!player.isDead()) {
            player.closeInventory();
        }
        player.setItemOnCursor(null);
        PlayerInventory inventory = player.getInventory();
        inventory.clear();
        inventory.setContents(own.items());
        player.getPersistentDataContainer().remove(this.key);
        player.setLevel(own.level());
        player.setExp(Math.max(0, Math.min(1, own.exp())));
        if (!player.isDead() && player.getHealth() > 0) {
            List.copyOf(player.getActivePotionEffects()).forEach(effect -> player.removePotionEffect(effect.getType()));
            own.effects().forEach(player::addPotionEffect);
            player.setHealth(Math.max(1, Math.min(MapEvent.health(player), own.health())));
            player.setFoodLevel(own.food());
            player.setSaturation(own.saturation());
            player.setFireTicks(0);
        }
        player.updateInventory();
    }

    private static ItemStack[] copy(ItemStack[] items) {
        ItemStack[] out = new ItemStack[items.length];
        for (int i = 0; i < items.length; i++) {
            out[i] = items[i] == null || items[i].getType().isAir() ? null : items[i].clone();
        }
        return out;
    }

    private static int count(ItemStack[] items) {
        int count = 0;
        for (ItemStack item : items) {
            count += item == null || item.getType().isAir() ? 0 : item.getAmount();
        }
        return count;
    }

    private static byte[] pack(Own own) {
        try (ByteArrayOutputStream bytes = new ByteArrayOutputStream(); BukkitObjectOutputStream out = new BukkitObjectOutputStream(bytes)) {
            out.writeInt(own.items().length);
            for (ItemStack item : own.items()) {
                out.writeObject(item);
            }
            out.writeInt(own.level());
            out.writeFloat(own.exp());
            out.writeInt(own.food());
            out.writeFloat(own.saturation());
            out.writeDouble(own.health());
            out.writeInt(own.effects().size());
            for (PotionEffect effect : own.effects()) {
                out.writeObject(effect);
            }
            out.flush();
            return bytes.toByteArray();
        } catch (Exception exception) {
            return null;
        }
    }

    private static Own unpack(byte[] data) {
        try (BukkitObjectInputStream in = new BukkitObjectInputStream(new ByteArrayInputStream(data))) {
            ItemStack[] items = new ItemStack[in.readInt()];
            for (int i = 0; i < items.length; i++) {
                items[i] = (ItemStack) in.readObject();
            }
            int level = in.readInt();
            float exp = in.readFloat();
            int food = in.readInt();
            float saturation = in.readFloat();
            double health = in.readDouble();
            List<PotionEffect> effects = new ArrayList<>();
            for (int left = in.readInt(); left > 0; left--) {
                effects.add((PotionEffect) in.readObject());
            }
            return new Own(items, level, exp, food, saturation, health, effects);
        } catch (Exception exception) {
            return null;
        }
    }

    /** Сервер упал во время боя: при входе кит исчезает, своё возвращается. / The server crashed during a fight: on joining the kit vanishes and own things come back. */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        byte[] data = player.getPersistentDataContainer() == null ? null : player.getPersistentDataContainer().get(this.key, PersistentDataType.BYTE_ARRAY);
        if (data == null || this.held.containsKey(player.getUniqueId())) {
            return;
        }
        Own own = unpack(data);
        if (own == null) {
            this.plugin.getLogger().severe("duels: couldn't read " + player.getName() + "'s own items after a restart; the data is kept in the player's file.");
            return;
        }
        this.back(player, own);
        this.plugin.getLogger().info("duels: " + player.getName() + "'s own items are back after an interrupted kit duel.");
    }

    /** Последняя страховка: вышел — с собой только своё. / The last safeguard: one leaves only with his own things. */
    @EventHandler(priority = EventPriority.LOW)
    public void onQuit(PlayerQuitEvent event) {
        this.giveBack(event.getPlayer());
    }

    // ------------------------------------------------------------------ a kit stays in the fight

    private boolean has(org.bukkit.entity.HumanEntity player) {
        return !this.held.isEmpty() && this.held.containsKey(player.getUniqueId());
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onDrop(PlayerDropItemEvent event) {
        if (this.has(event.getPlayer())) {
            event.setCancelled(true);
            this.plugin.extras().combat().hint(event.getPlayer(), "du-kit-stays");
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPickup(EntityPickupItemEvent event) {
        if (event.getEntity() instanceof Player player && this.has(player)) {
            event.setCancelled(true); // подобранное исчезло бы вместе с китом / what is picked up would vanish with the kit
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onOpen(InventoryOpenEvent event) {
        if (this.has(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBlock(PlayerInteractEvent event) {
        if (event.getAction() == Action.RIGHT_CLICK_BLOCK && this.has(event.getPlayer())) {
            event.setUseInteractedBlock(Event.Result.DENY);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onEntity(PlayerInteractEntityEvent event) {
        Entity entity = event.getRightClicked();
        if ((entity instanceof Hanging || entity instanceof Allay || entity instanceof org.bukkit.entity.ArmorStand) && this.has(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onStand(PlayerArmorStandManipulateEvent event) {
        if (this.has(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onHang(HangingPlaceEvent event) {
        if (event.getPlayer() != null && this.has(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    /** Стрелы кита не подбирают, трезубец — только сам дуэлянт, пока идёт бой. / A kit's arrows aren't picked up, a trident — only by a duelist while the fight is on. */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onShoot(ProjectileLaunchEvent event) {
        if (event.getEntity() instanceof AbstractArrow arrow && arrow.getShooter() instanceof Player player && this.has(player)) {
            arrow.getPersistentDataContainer().set(this.shot, PersistentDataType.BYTE, (byte) 1);
            if (!(arrow instanceof Trident)) {
                arrow.setPickupStatus(AbstractArrow.PickupStatus.DISALLOWED);
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onArrow(PlayerPickupArrowEvent event) {
        boolean kit = event.getArrow().getPersistentDataContainer().has(this.shot, PersistentDataType.BYTE);
        boolean has = this.has(event.getPlayer());
        if (kit != has) {
            event.setCancelled(true);
            if (kit) {
                event.getArrow().remove();
            }
        }
    }

    /** Команды с китом в руках — только из списка: иначе кит можно продать. / Commands with a kit in hands — only from the list: a kit could be sold otherwise. */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        if (!this.has(event.getPlayer())) {
            return;
        }
        String command = event.getMessage().substring(1).trim().split("\\s+")[0].toLowerCase(Locale.ROOT);
        if (!this.duels.commandAllowed(command)) {
            event.setCancelled(true);
            this.duels.send(event.getPlayer(), "du-kit-command");
        }
    }
}

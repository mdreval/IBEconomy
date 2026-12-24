package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.RayTraceResult;

/**
 * 1.5.4: инструменты 3×3 (game/big-tools.yml). Соседние блоки ломаются обычной поломкой от имени игрока: на каждый приходит своё
 * событие, поэтому любой приват решает сам за каждый блок, а прочность тратится как всегда.
 * 1.5.4: 3×3 tools (game/big-tools.yml). The blocks around are broken by an ordinary break made by the player: each one gets its own
 * event, so any protection decides for every block, and durability is spent as usual.
 */
final class BigTools extends Feature implements Listener {
    private static final String FILE = "big-tools.yml";
    /** Сейчас ломаются соседние блоки этого игрока. / This player's extra blocks are being broken right now. */
    private final Set<UUID> busy = ConcurrentHashMap.newKeySet();
    private final Map<UUID, Long> warned = new ConcurrentHashMap<>();

    BigTools(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "big-tools";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    private NamespacedKey key() {
        return new NamespacedKey(this.plugin, "big_tool");
    }

    List<String> ids() {
        ConfigurationSection tools = this.config.getConfigurationSection("tools");
        return tools == null ? List.of() : new ArrayList<>(tools.getKeys(false));
    }

    /** Соседний блок, который ломает инструмент 3×3: за него не платят. / An extra block broken by a 3×3 tool: it doesn't pay. */
    boolean extra(Player player) {
        return this.busy.contains(player.getUniqueId());
    }

    /** Товар магазина (tool: drill). / A shop good (tool: drill). */
    ItemStack create(Material fallback, ConfigurationSection good) {
        return this.create(good.getString("tool", ""));
    }

    ItemStack create(String id) {
        ConfigurationSection tool = this.config.getConfigurationSection("tools." + id);
        Material material = tool == null || !this.enabled ? null : Material.matchMaterial(tool.getString("item", ""));
        if (material == null || !material.isItem()) {
            return null;
        }
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        CommandSender console = Bukkit.getConsoleSender();
        meta.setDisplayName(Look.text(this.plugin, console, tool.getString("name", id)));
        List<String> lore = new ArrayList<>();
        for (String line : tool.getStringList("lore")) {
            lore.addAll(List.of(Look.text(this.plugin, console, line).split("\n")));
        }
        meta.setLore(lore);
        Goods.enchants(tool.getStringList("enchants")).forEach((enchantment, level) -> meta.addEnchant(enchantment, level, true));
        meta.setUnbreakable(tool.getBoolean("unbreakable", false));
        meta.getPersistentDataContainer().set(this.key(), PersistentDataType.STRING, id);
        item.setItemMeta(meta);
        return item;
    }

    String of(ItemStack item) {
        return item == null || item.getType().isAir() || !item.hasItemMeta() ? null
                : item.getItemMeta().getPersistentDataContainer().get(this.key(), PersistentDataType.STRING);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        if (!this.enabled || this.busy.contains(player.getUniqueId()) || player.getGameMode() != GameMode.SURVIVAL) {
            return;
        }
        ItemStack hand = player.getInventory().getItemInMainHand();
        String id = this.of(hand);
        ConfigurationSection tool = id == null ? null : this.config.getConfigurationSection("tools." + id);
        if (tool == null || player.isSneaking() && this.config.getBoolean("sneak-breaks-one", true)) {
            return;
        }
        Block center = event.getBlock();
        String denied = this.denied(player, center);
        if (denied != null) {
            this.warn(player, denied);
            return;
        }
        float hardness = center.getType().getHardness();
        if (hardness <= 0 || !center.isPreferredTool(hand)) {
            return; // трава, факел, чужой для инструмента блок / grass, a torch, a block for another tool
        }
        BlockFace face = this.face(player, center);
        int radius = Math.max(1, Math.min(2, (tool.getInt("size", 3) - 1) / 2));
        List<Block> blocks = around(center, face, radius);
        float limit = hardness + (float) this.config.getDouble("harder-by", 1.5);
        List<String> never = this.config.getStringList("never-break");
        blocks.removeIf(block -> block.getType().isAir() || block.isLiquid() || block.getType().getHardness() < 0 || block.getType().getHardness() > limit
                || !block.isPreferredTool(hand) || block.getState() instanceof org.bukkit.block.TileState || listed(never, block.getType().name())
                || this.special(block) || this.denied(player, block) != null);
        if (blocks.isEmpty()) {
            return;
        }
        // после этого события: ядро сначала само сломает блок в центре / after this event: the server breaks the centre block first
        int slot = player.getInventory().getHeldItemSlot();
        this.plugin.tasks().playerLater(player, () -> this.dig(player, id, slot, blocks), 1L);
    }

    private void dig(Player player, String id, int slot, List<Block> blocks) {
        if (!player.isOnline() || !this.busy.add(player.getUniqueId())) {
            return;
        }
        UsageStats.touch("3x3 tools");
        try {
            for (Block block : blocks) {
                // инструмент сломался или его убрали из руки — дальше не копаем / the tool broke or left the hand — stop
                if (player.getInventory().getHeldItemSlot() != slot || !id.equals(this.of(player.getInventory().getItemInMainHand()))) {
                    return;
                }
                if (!block.getType().isAir()) {
                    player.breakBlock(block); // приваты получают обычное событие поломки / protections get an ordinary break event
                }
            }
        } finally {
            this.busy.remove(player.getUniqueId());
        }
    }

    /** Почему здесь 3×3 не работает: ключ сообщения или null. / Why 3×3 is off here: a message key or null. */
    private String denied(Player player, Block block) {
        List<String> maps = this.list("maps");
        String group = this.plugin.service().groupOfWorld(block.getWorld().getName());
        if (!maps.isEmpty() && !this.onMap(maps, group) || this.onMap(this.list("disabled-maps"), group)) {
            return "bt-not-here";
        }
        Mines mines = this.plugin.extras().mines();
        if (!this.config.getBoolean("work-in-mines", false) && mines.enabled() && mines.inMine(block.getLocation())) {
            return "bt-not-in-mine";
        }
        if (this.plugin.extras().zones().inForest(block.getLocation())) {
            return "bt-not-in-mine"; // лесопилка: дерево и так падает целиком / a sawmill: the whole tree falls anyway
        }
        return null;
    }

    /** Блок-приват и сердце клана не ломаем никогда, даже свои. / A privat block and a clan heart are never broken, not even your own. */
    private boolean special(Block block) {
        return this.plugin.extras().privateBlocks().core(block) != null || this.plugin.extras().clanSystem().bases.heart(block) != null;
    }

    private void warn(Player player, String key) {
        long now = System.currentTimeMillis();
        Long last = this.warned.get(player.getUniqueId());
        if (last == null || now - last > 30_000L) {
            this.warned.put(player.getUniqueId(), now);
            this.send(player, key);
        }
    }

    private static boolean listed(List<String> names, String material) {
        for (String name : names) {
            String wanted = name.trim().toUpperCase(Locale.ROOT);
            if (wanted.startsWith("*") ? material.endsWith(wanted.substring(1)) : wanted.endsWith("*")
                    ? material.startsWith(wanted.substring(0, wanted.length() - 1)) : material.equals(wanted)) {
                return true;
            }
        }
        return false;
    }

    private BlockFace face(Player player, Block block) {
        RayTraceResult hit = player.rayTraceBlocks(7, FluidCollisionMode.NEVER);
        if (hit != null && hit.getHitBlockFace() != null && block.equals(hit.getHitBlock())) {
            return hit.getHitBlockFace();
        }
        float pitch = player.getLocation().getPitch();
        return pitch > 45 ? BlockFace.UP : pitch < -45 ? BlockFace.DOWN : player.getFacing().getOppositeFace();
    }

    /** Квадрат вокруг блока в плоскости грани, по которой ударили. / The square around a block in the plane of the face that was hit. */
    static List<Block> around(Block center, BlockFace face, int radius) {
        List<Block> blocks = new ArrayList<>();
        for (int a = -radius; a <= radius; a++) {
            for (int b = -radius; b <= radius; b++) {
                if (a == 0 && b == 0) {
                    continue;
                }
                blocks.add(face.getModY() != 0 ? center.getRelative(a, 0, b) : face.getModX() != 0 ? center.getRelative(0, a, b) : center.getRelative(a, b, 0));
            }
        }
        return blocks;
    }

    @EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        this.warned.remove(event.getPlayer().getUniqueId());
    }

    @Override
    public List<BaseCommand> commands() {
        BigTools self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("ibtool"), this.commandAliases(List.of()), "ibeconomy.bigtools.admin") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                Player target = args.length >= 3 ? Bukkit.getPlayerExact(args[1]) : null;
                if (args.length < 3 || !args[0].equalsIgnoreCase("give")) {
                    this.send(sender, "bt-usage", "%label%", label, "%list%", String.join(", ", self.ids()));
                    return;
                }
                if (target == null) {
                    this.send(sender, "player-not-found", "%player%", args[1]);
                    return;
                }
                ItemStack item = self.create(args[2]);
                if (item == null) {
                    this.send(sender, "bt-unknown", "%name%", args[2], "%list%", String.join(", ", self.ids()));
                    return;
                }
                self.plugin.tasks().player(target, () -> Goods.give(self.plugin, target, item, 1));
                this.send(sender, "bt-given", "%item%", item.getItemMeta().getDisplayName(), "%player%", target.getName());
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? List.of("give") : args.length == 2 ? null : args.length == 3 ? self.ids() : List.of();
            }
        });
    }
}

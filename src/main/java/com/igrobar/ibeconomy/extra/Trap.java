package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.TileState;
import org.bukkit.block.data.BlockData;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.world.PortalCreateEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.6.0: трапка (pvp/trap.yml): правый клик — вокруг игрока на несколько секунд вырастает закрытый куб, который нельзя сломать; потом всё как было.
 * 1.6.0: the trap (pvp/trap.yml): a right click — for some seconds a closed cube nobody can break grows around the player; then everything is as it was.
 */
public final class Trap extends Feature implements Listener {
    static final String FILE = "trap.yml";
    static final String ADMIN = "ibeconomy.trap.admin";
    private static final String DATA = "trap-data.yml";

    private record Pos(String world, int x, int y, int z) {
        static Pos of(Block block) {
            return new Pos(block.getWorld().getName(), block.getX(), block.getY(), block.getZ());
        }
    }

    /** Стоящий куб: что было на месте каждого блока. / A standing cube: what was in place of every block. */
    private static final class Cube {
        final Material block;
        final Location centre;
        final Map<Pos, BlockData> before = new LinkedHashMap<>();
        boolean over;

        Cube(Material block, Location centre) {
            this.block = block;
            this.centre = centre;
        }
    }

    private final Map<Pos, Cube> blocks = new ConcurrentHashMap<>();
    private final java.util.Set<Cube> cubes = ConcurrentHashMap.newKeySet();
    private final Map<UUID, Long> next = new ConcurrentHashMap<>();
    private final NamespacedKey key;
    private final NamespacedKey recipe;
    private boolean restored;

    public Trap(IBEconomy plugin) {
        super(plugin);
        this.key = new NamespacedKey(plugin, "trap");
        this.recipe = new NamespacedKey(plugin, "trap");
    }

    @Override
    protected String path() {
        return "trap";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void reloaded() {
        this.plugin.tasks().global(this::recipe);
        if (!this.restored) {
            this.restored = true;
            this.plugin.tasks().globalLater(this::restore, 20L);
        }
    }

    boolean works(String group) {
        return this.enabled && this.plugin.extras().battleItems().works(group); // карты одни на все предметы для боя / the maps are the same for all battle items
    }

    private boolean here(Player player) {
        return this.enabled && this.plugin.extras().battleItems().here(player);
    }

    List<String> trapMaps() {
        return this.enabled ? this.plugin.extras().battleItems().maps() : List.of();
    }

    int seconds() {
        return Math.max(1, Math.min(600, this.config.getInt("seconds", 10)));
    }

    int cooldown() {
        return Math.max(0, this.config.getInt("cooldown-seconds", 30));
    }

    // ------------------------------------------------------------------ the item

    ItemStack item(int amount) {
        Material type = Menu.material(this.config.getString("item"), Material.NETHERITE_SCRAP);
        ItemStack item = new ItemStack(type.isItem() && !type.isAir() ? type : Material.NETHERITE_SCRAP);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            CommandSender console = Bukkit.getConsoleSender();
            meta.setDisplayName(Look.text(this.plugin, console, this.config.getString("name", "{t:tp-name}")));
            meta.setLore(this.lore(console));
            meta.getPersistentDataContainer().set(this.key, PersistentDataType.STRING, "trap");
            item.setItemMeta(meta);
            if (this.config.getBoolean("glow", true)) {
                item = Menu.glow(item);
            }
        }
        item.setAmount(Math.max(1, Math.min(Math.max(1, item.getMaxStackSize()), amount)));
        return item;
    }

    private List<String> lore(CommandSender viewer) {
        return List.of(this.plugin.lang().get(viewer, "tp-lore", "%seconds%", String.valueOf(this.seconds()), "%cooldown%", String.valueOf(this.cooldown())).split("\n"));
    }

    boolean ours(ItemStack item) {
        return item != null && item.hasItemMeta() && item.getItemMeta().getPersistentDataContainer() != null && item.getItemMeta().getPersistentDataContainer().has(this.key, PersistentDataType.STRING);
    }

    // ------------------------------------------------------------------ the recipe

    /** Девять клеток; null — пусто. / Nine cells; null — empty. */
    List<Material> grid() {
        List<Material> out = new ArrayList<>();
        List<String> lines = this.config.getStringList("recipe.grid");
        for (int i = 0; i < 9; i++) {
            Material material = i < lines.size() ? Material.matchMaterial(String.valueOf(lines.get(i)).trim()) : null;
            out.add(material == null || !material.isItem() || material.isAir() ? null : material);
        }
        return out;
    }

    boolean craftable() {
        return this.enabled && this.config.getBoolean("recipe.enabled", true) && !this.trapMaps().isEmpty() && this.grid().stream().anyMatch(java.util.Objects::nonNull);
    }

    private void recipe() {
        try {
            Bukkit.removeRecipe(this.recipe);
            if (!this.craftable()) {
                return;
            }
            List<Material> grid = this.grid();
            StringBuilder cells = new StringBuilder();
            for (int i = 0; i < 9; i++) {
                cells.append(grid.get(i) == null ? ' ' : (char) ('A' + i));
            }
            ShapedRecipe shaped = new ShapedRecipe(this.recipe, this.item(Math.max(1, this.config.getInt("recipe.amount", 1))));
            shaped.shape(cells.substring(0, 3), cells.substring(3, 6), cells.substring(6, 9));
            for (int i = 0; i < 9; i++) {
                if (grid.get(i) != null) {
                    shaped.setIngredient((char) ('A' + i), grid.get(i));
                }
            }
            Bukkit.addRecipe(shaped);
        } catch (RuntimeException exception) {
            this.plugin.getLogger().warning(FILE + ": recipe: " + exception.getMessage());
        }
    }

    /** Рецепт появляется в книге рецептов там, где трапка работает. / The recipe shows up in the recipe book where the trap works. */
    @Override
    public void join(Player player) {
        super.join(player);
        this.plugin.tasks().playerLater(player, () -> {
            try {
                if (this.craftable() && this.here(player)) {
                    player.discoverRecipe(this.recipe);
                }
            } catch (RuntimeException | LinkageError exception) {
                // нет книги рецептов / no recipe book
            }
        }, 40L);
    }

    /** Не на той карте не крафтится; сама трапка не идёт в слиток как обломок. / Can't be crafted on another map; the trap itself isn't scrap for an ingot. */
    @EventHandler(priority = EventPriority.HIGH)
    public void onCraft(PrepareItemCraftEvent event) {
        for (ItemStack item : event.getInventory().getMatrix()) {
            if (this.ours(item)) {
                event.getInventory().setResult(null);
                return;
            }
        }
        if (this.ours(event.getInventory().getResult()) && !event.isRepair() && event.getView().getPlayer() instanceof Player player && !this.here(player)) {
            event.getInventory().setResult(null);
        }
    }

    // ------------------------------------------------------------------ using it

    @EventHandler(priority = EventPriority.LOW)
    public void onUse(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK || !this.ours(event.getItem())) {
            return;
        }
        event.setCancelled(true);
        this.use(event.getPlayer(), event.getHand() == EquipmentSlot.OFF_HAND);
    }

    private void use(Player player, boolean off) {
        if (!player.hasPermission("ibeconomy.trap")) {
            this.send(player, "no-permission");
            return;
        }
        Arenas arenas = this.plugin.extras().arenas();
        Arenas.Arena arena = arenas.inside(player);
        if (arenas.noItems(player, true)) {
            return;
        }
        if (!this.here(player) && !(arenas.itemsHere(player) && !this.trapMaps().isEmpty())) {
            this.plugin.extras().liveEvents().notHere(player, this.trapMaps().isEmpty() ? List.of() : this.plugin.extras().battleItems().names());
            return;
        }
        if (this.blocked(player) || player.getGameMode() == GameMode.SPECTATOR) {
            return;
        }
        long now = System.currentTimeMillis();
        long wait = this.next.getOrDefault(player.getUniqueId(), 0L) - now;
        if (wait > 0) {
            this.send(player, "tp-wait", "%seconds%", String.valueOf((wait + 999) / 1000));
            return;
        }
        Location at = player.getLocation().getBlock().getLocation();
        if (arena == null && !this.plugin.extras().battleItems().inSafeZones() && WorldGuardBridge.noPvp(at)) {
            this.send(player, "tp-safe-zone");
            return;
        }
        List<Block> shell = this.shell(at);
        if (shell.stream().anyMatch(block -> arena == null ? arenas.at(block.getLocation()) != null : !arena.flat(block.getX() + 0.5, block.getZ() + 0.5, 0))) {
            this.send(player, "tp-arena"); // стену арены куб не пересекает / the cube doesn't cross the arena's wall
            return;
        }
        int reach = Math.max(3, Math.min(11, this.config.getInt("size", 5))) / 2 + 1;
        if (at.getWorld().getPlayers().stream().anyMatch(other -> this.plugin.extras().duels().apart(player.getUniqueId(), other.getUniqueId()) && other.getGameMode() != GameMode.SPECTATOR
                && Math.abs(other.getLocation().getBlockX() - at.getBlockX()) <= reach && Math.abs(other.getLocation().getBlockZ() - at.getBlockZ()) <= reach && Math.abs(other.getLocation().getY() - at.getY()) <= reach + 3)) {
            this.send(player, "tp-no-room"); // рядом чужая дуэль: в неё не вмешиваются / someone else's duel is near: no meddling
            return;
        }
        if (!this.build(player, at, shell)) {
            this.send(player, "tp-no-room");
            return;
        }
        this.next.put(player.getUniqueId(), now + this.cooldown() * 1000L);
        if (player.getGameMode() != GameMode.CREATIVE) {
            ItemStack hand = off ? player.getInventory().getItemInOffHand() : player.getInventory().getItemInMainHand();
            if (this.ours(hand)) {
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
        try {
            player.setCooldown(Menu.material(this.config.getString("item"), Material.NETHERITE_SCRAP), this.cooldown() * 20);
        } catch (RuntimeException exception) {
            // просто нет полоски отката на предмете / just no cooldown overlay on the item
        }
        this.send(player, "tp-done", "%seconds%", String.valueOf(this.seconds()));
    }

    /** Блоки стен, крыши и пола. / The blocks of the walls, the roof and the floor. */
    private List<Block> shell(Location at) {
        int size = Math.max(3, Math.min(11, this.config.getInt("size", 5)));
        int r = size / 2;
        int top = Math.max(2, size - 2);
        World world = at.getWorld();
        List<Block> out = new ArrayList<>();
        for (int y = -1; y <= top; y++) {
            int level = at.getBlockY() + y;
            if (level < world.getMinHeight() || level >= world.getMaxHeight()) {
                continue;
            }
            for (int x = -r; x <= r; x++) {
                for (int z = -r; z <= r; z++) {
                    if (y == -1 || y == top || Math.abs(x) == r || Math.abs(z) == r) {
                        out.add(world.getBlockAt(at.getBlockX() + x, level, at.getBlockZ() + z));
                    }
                }
            }
        }
        return out;
    }

    private Material box() {
        Material type = Menu.material(this.config.getString("block"), Material.OBSIDIAN);
        return type.isBlock() && type.isSolid() ? type : Material.OBSIDIAN;
    }

    /** Сундуки, кровати, двери, бедрок и чужой куб остаются как есть. / Chests, beds, doors, bedrock and another cube stay as they are. */
    private boolean fits(Block block) {
        Material type = block.getType();
        BlockData data = block.getBlockData();
        return !this.blocks.containsKey(Pos.of(block)) && !(block.getState() instanceof TileState) && !(data instanceof org.bukkit.block.data.type.Door) && !(data instanceof org.bukkit.block.data.type.Bed)
                && !(data instanceof org.bukkit.block.data.type.PistonHead) && !(data instanceof org.bukkit.block.data.type.Piston piston && piston.isExtended())
                && type != Material.NETHER_PORTAL && type != Material.END_PORTAL && type != Material.END_GATEWAY && (type.isAir() || block.isLiquid() || type.getHardness() >= 0);
    }

    private boolean build(Player owner, Location at, List<Block> shell) {
        Material type = this.box();
        Cube cube = new Cube(type, at.clone().add(0.5, 1, 0.5));
        List<Block> put = new ArrayList<>();
        for (Block block : shell) {
            if (this.fits(block)) {
                cube.before.put(Pos.of(block), block.getBlockData());
                put.add(block);
            }
        }
        if (put.isEmpty()) {
            return false;
        }
        int r = Math.max(3, Math.min(11, this.config.getInt("size", 5))) / 2;
        for (Player other : at.getWorld().getPlayers()) { // кто стоял в стене — оказывается внутри, а не в обсидиане / whoever stood in the wall gets inside, not into the obsidian
            if (other.equals(owner) || other.getGameMode() == GameMode.SPECTATOR || other.getLocation().distanceSquared(cube.centre) > (r + 4) * (r + 4) * 2) {
                continue;
            }
            Location feet = other.getLocation();
            Pos low = Pos.of(feet.getBlock());
            Pos high = Pos.of(feet.clone().add(0, 1, 0).getBlock());
            if (cube.before.containsKey(low) || cube.before.containsKey(high)) {
                Location inside = at.clone().add(0.5, 0, 0.5);
                inside.setX(Math.max(at.getBlockX() - r + 1.5, Math.min(at.getBlockX() + r - 0.5, feet.getX())));
                inside.setZ(Math.max(at.getBlockZ() - r + 1.5, Math.min(at.getBlockZ() + r - 0.5, feet.getZ())));
                inside.setYaw(feet.getYaw());
                inside.setPitch(feet.getPitch());
                if (inside.getBlock().isPassable() && inside.clone().add(0, 1, 0).getBlock().isPassable()) {
                    Spot.teleport(other, inside);
                } else {
                    cube.before.remove(low);
                    cube.before.remove(high);
                }
            }
        }
        put.removeIf(block -> !cube.before.containsKey(Pos.of(block)));
        this.cubes.add(cube);
        put.forEach(block -> this.blocks.put(Pos.of(block), cube));
        this.keep();
        this.plugin.tasks().locationLater(cube.centre, () -> this.gone(cube), this.seconds() * 20L);
        put.forEach(block -> block.setType(type, false));
        MapEvent.sound(cube.centre, "block.anvil.place", 1f);
        MapEvent.effect(cube.centre, Particle.CLOUD, 40, 1.5);
        return true;
    }

    /** Куб исчезает, всё как было. / The cube goes away, everything is as it was. */
    private void gone(Cube cube) {
        if (cube.over) {
            return;
        }
        cube.over = true;
        World world = cube.centre.getWorld();
        cube.before.forEach((pos, data) -> {
            this.blocks.remove(pos, cube);
            Block block = world.getBlockAt(pos.x(), pos.y(), pos.z());
            if (block.getType() == cube.block) { // блок уже поменяли (WorldEdit) — не трогаем / the block has been changed (WorldEdit) — leave it
                block.setBlockData(data, false);
            }
        });
        this.cubes.remove(cube);
        this.keep();
        MapEvent.sound(cube.centre, "block.glass.break", 1f);
    }

    void shutdown() {
        List.copyOf(this.cubes).forEach(this::gone);
    }

    // ------------------------------------------------------------------ after a crash

    /** Что было на месте кубов — чтобы вернуть и после падения сервера. / What was in the cubes' place — to put it back even after a crash. */
    private synchronized void keep() {
        List<String> lines = new ArrayList<>();
        for (Cube cube : this.cubes) {
            StringBuilder line = new StringBuilder(cube.centre.getWorld().getName()).append('|').append(cube.block.name());
            cube.before.forEach((pos, data) -> line.append('|').append(pos.x()).append(' ').append(pos.y()).append(' ').append(pos.z()).append(' ').append(data.getAsString()));
            lines.add(line.toString());
        }
        File file = this.plugin.file(DATA);
        if (lines.isEmpty() && !file.isFile()) {
            return;
        }
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("cubes", lines);
        DataFile.save(this.plugin, file, yaml.saveToString());
    }

    private void restore() {
        File file = this.plugin.file(DATA);
        List<String> lines = file.isFile() ? YamlConfiguration.loadConfiguration(file).getStringList("cubes") : List.of();
        for (String line : lines) {
            String[] parts = line.split("\\|");
            World world = Bukkit.getWorld(parts[0]);
            Material type = parts.length < 3 ? null : Material.matchMaterial(parts[1]);
            if (world == null || type == null) {
                continue;
            }
            for (int i = 2; i < parts.length; i++) {
                String[] one = parts[i].split(" ", 4);
                try {
                    Location at = new Location(world, Integer.parseInt(one[0]), Integer.parseInt(one[1]), Integer.parseInt(one[2]));
                    BlockData was = Bukkit.createBlockData(one[3]);
                    this.plugin.tasks().location(at, () -> {
                        if (at.getBlock().getType() == type) {
                            at.getBlock().setBlockData(was, false);
                        }
                    });
                } catch (RuntimeException exception) {
                    this.plugin.getLogger().warning(DATA + ": " + parts[i]);
                }
            }
        }
        if (!lines.isEmpty()) {
            this.keep();
        }
    }

    // ------------------------------------------------------------------ the cube can't be broken

    private boolean holds(Block block) {
        return block != null && !this.blocks.isEmpty() && this.blocks.containsKey(Pos.of(block));
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBreak(BlockBreakEvent event) {
        if (this.holds(event.getBlock())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onBreakLast(BlockBreakEvent event) {
        if (this.holds(event.getBlock())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onExplode(EntityExplodeEvent event) {
        if (!this.blocks.isEmpty()) {
            event.blockList().removeIf(this::holds);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlast(BlockExplodeEvent event) {
        if (!this.blocks.isEmpty()) {
            event.blockList().removeIf(this::holds);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPush(BlockPistonExtendEvent event) {
        if (!this.blocks.isEmpty() && event.getBlocks().stream().anyMatch(this::holds)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPull(BlockPistonRetractEvent event) {
        if (!this.blocks.isEmpty() && event.getBlocks().stream().anyMatch(this::holds)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onChange(EntityChangeBlockEvent event) {
        if (this.holds(event.getBlock())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPortal(PortalCreateEvent event) {
        if (!this.blocks.isEmpty() && event.getBlocks().stream().anyMatch(state -> this.holds(state.getBlock()))) {
            event.setCancelled(true);
        }
    }

    // ------------------------------------------------------------------ /trap

    static final int[] CELLS = {10, 11, 12, 19, 20, 21, 28, 29, 30};

    /** Игроку: рецепт и как пользоваться. / For a player: the recipe and how to use it. */
    void open(Player player) {
        if (!this.here(player)) {
            this.plugin.extras().liveEvents().notHere(player, this.trapMaps().isEmpty() ? List.of() : this.plugin.extras().battleItems().names());
            if (this.trapMaps().isEmpty()) {
                return;
            }
        }
        Menu menu = new Menu(5, this.plugin.lang().get(player, "tp-title")).framed();
        List<Material> grid = this.grid();
        boolean craft = this.craftable();
        for (int i = 0; i < 9 && craft; i++) {
            menu.set(CELLS[i], grid.get(i) == null ? null : new ItemStack(grid.get(i)), null);
        }
        if (craft) {
            menu.set(23, new Look(this.plugin, player).gap().text("tp-craft-lore").on(Material.CRAFTING_TABLE, this.plugin.lang().get(player, "tp-craft")), null);
        }
        ItemStack show = this.item(craft ? Math.max(1, this.config.getInt("recipe.amount", 1)) : 1);
        ItemMeta meta = show.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(Text.color(this.plugin.extras().shop().localize(this.config.getString("name", "{t:tp-name}"), player)));
            meta.setLore(this.lore(player));
            show.setItemMeta(meta);
        }
        menu.set(craft ? 25 : 22, show, null);
        menu.open(player);
    }

    @Override
    protected void forget(UUID uuid) {
        this.next.computeIfPresent(uuid, (key, at) -> at < System.currentTimeMillis() ? null : at); // перезашёл — откат не сбросился / rejoining doesn't reset the cooldown
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("trap"), this.commandAliases(List.of()), "ibeconomy.trap") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length >= 2 && args[0].equalsIgnoreCase("give") && sender.hasPermission(ADMIN)) {
                    Player target = Bukkit.getPlayerExact(args[1]);
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", args[1]);
                        return;
                    }
                    int amount = args.length > 2 && args[2].matches("\\d{1,3}") ? Math.max(1, Math.min(640, Integer.parseInt(args[2]))) : 1;
                    Trap.this.plugin.tasks().player(target, () -> Goods.give(Trap.this.plugin, target, Trap.this.item(1), amount));
                    this.send(sender, "tp-given", "%player%", target.getName(), "%amount%", String.valueOf(amount));
                } else if (sender instanceof Player player) {
                    Trap.this.open(player);
                } else {
                    this.send(sender, "tp-usage", "%label%", label);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return !sender.hasPermission(ADMIN) ? List.of() : args.length == 1 ? List.of("give") : args.length == 2 ? null : args.length == 3 ? List.of("1", "4", "16") : List.of();
            }
        });
    }
}

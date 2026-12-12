package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * Слоты на блоке: админ смотрит на блок и ставит автомат (/slots create <id>). ПКМ по блоку — три барабана в меню.
 * Выплаты — symbols в config.yml: три одинаковых — pay3 × ставка, два (если pay2 > 0) — pay2 × ставка.
 * Slots on a block: an admin looks at a block and places a machine. A right click — three reels in a menu.
 */
final class CasinoSlots extends CasinoGame {
    private final SecureRandom random = new SecureRandom();
    /** Автоматы: id → место блока. / Machines: id → block position. */
    final Map<String, Location> machines = new ConcurrentHashMap<>();
    private final Map<UUID, BigDecimal> chosenBet = new ConcurrentHashMap<>();
    private final Set<UUID> spinning = ConcurrentHashMap.newKeySet();
    private List<Symbol> symbols = List.of();
    private File file;

    record Symbol(Material item, int weight, double pay3, double pay2) {
    }

    CasinoSlots(Casino casino) {
        super(casino, "slots");
    }

    @Override
    boolean house() {
        return true;
    }

    @Override
    Material icon() {
        return Material.LEVER;
    }

    @Override
    void reloaded() {
        List<Symbol> loaded = new ArrayList<>();
        for (Map<?, ?> row : this.cfg.getMapList("symbols")) {
            Material item = Menu.material(String.valueOf(row.get("item")), null);
            if (item == null) {
                continue;
            }
            loaded.add(new Symbol(item, intOf(row.get("weight"), 10), doubleOf(row.get("pay3"), 0), doubleOf(row.get("pay2"), 0)));
        }
        this.symbols = loaded.isEmpty() ? defaults() : loaded;
        this.file = new File(this.plugin.getDataFolder(), "casino-slots.yml");
        this.machines.clear();
        this.maps.clear();
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file);
        ConfigurationSection section = yaml.getConfigurationSection("machines");
        if (section != null) {
            for (String id : section.getKeys(false)) {
                ConfigurationSection m = section.getConfigurationSection(id);
                World world = m == null ? null : Bukkit.getWorld(m.getString("world", ""));
                if (world != null) {
                    this.machines.put(id.toLowerCase(java.util.Locale.ROOT), new Location(world, m.getInt("x"), m.getInt("y"), m.getInt("z")));
                    String map = m.getString("map", "");
                    if (!map.isBlank()) {
                        this.maps.put(id.toLowerCase(java.util.Locale.ROOT), map);
                    }
                }
            }
        }
    }

    static List<Symbol> defaults() {
        return List.of(new Symbol(Material.SWEET_BERRIES, 35, 5, 1.5), new Symbol(Material.APPLE, 25, 10, 0), new Symbol(Material.GOLD_INGOT, 18, 20, 0),
                new Symbol(Material.EMERALD, 12, 40, 0), new Symbol(Material.DIAMOND, 7, 80, 0), new Symbol(Material.NETHER_STAR, 3, 250, 0));
    }

    static int intOf(Object value, int fallback) {
        try {
            return value == null ? fallback : Integer.parseInt(String.valueOf(value));
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    static double doubleOf(Object value, double fallback) {
        try {
            return value == null ? fallback : Double.parseDouble(String.valueOf(value));
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    /** Возврат игроку на длинной дистанции (RTP), 0..1. / The return to player over time. */
    static double rtp(List<Symbol> symbols) {
        double total = 0;
        for (Symbol symbol : symbols) {
            total += symbol.weight();
        }
        double rtp = 0;
        for (Symbol symbol : symbols) {
            double p = symbol.weight() / total;
            rtp += p * p * p * symbol.pay3();
            rtp += 3 * p * p * (1 - p) * symbol.pay2();
        }
        return rtp;
    }

    /** Выплата за три символа (× ставки). / The payout for three symbols (× the bet). */
    static double payout(Symbol a, Symbol b, Symbol c) {
        if (a == b && b == c) {
            return a.pay3();
        }
        Symbol pair = a == b || a == c ? a : b == c ? b : null;
        return pair == null ? 0 : pair.pay2();
    }

    private Symbol roll() {
        int total = 0;
        for (Symbol symbol : this.symbols) {
            total += symbol.weight();
        }
        int value = this.random.nextInt(Math.max(1, total));
        for (Symbol symbol : this.symbols) {
            value -= symbol.weight();
            if (value < 0) {
                return symbol;
            }
        }
        return this.symbols.get(0);
    }

    // ------------------------------------------------------------------ machines

    /** Карта автомата: на неё идут ставки (пусто — карта, где стоит игрок). / The machine's map. */
    final Map<String, String> maps = new java.util.concurrent.ConcurrentHashMap<>();

    String mapOf(String machine) {
        return machine == null ? null : this.maps.get(machine);
    }

    String at(Block block) {
        Location location = block.getLocation();
        for (Map.Entry<String, Location> entry : this.machines.entrySet()) {
            Location machine = entry.getValue();
            if (machine.getWorld() != null && machine.getWorld().equals(location.getWorld()) && machine.getBlockX() == location.getBlockX()
                    && machine.getBlockY() == location.getBlockY() && machine.getBlockZ() == location.getBlockZ()) {
                return entry.getKey();
            }
        }
        return null;
    }

    private void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        for (Map.Entry<String, Location> entry : this.machines.entrySet()) {
            Location l = entry.getValue();
            String path = "machines." + entry.getKey() + ".";
            yaml.set(path + "world", l.getWorld() == null ? "" : l.getWorld().getName());
            yaml.set(path + "x", l.getBlockX());
            yaml.set(path + "y", l.getBlockY());
            yaml.set(path + "z", l.getBlockZ());
            if (this.maps.containsKey(entry.getKey())) {
                yaml.set(path + "map", this.maps.get(entry.getKey()));
            }
        }
        try {
            yaml.save(this.file);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not save casino-slots.yml: " + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------ play

    @Override
    void open(Player player) {
        this.machine(player);
    }

    void machine(Player player) {
        Currency currency = this.currency();
        List<BigDecimal> bets = this.quickBets();
        BigDecimal amount = this.chosenBet.getOrDefault(player.getUniqueId(), bets.get(0));
        Menu menu = new Menu(5, this.casino.text(player, "slots-title"));
        Casino.ItemStackFill.fill(menu, 5);
        for (int reel = 0; reel < 3; reel++) {
            for (int row = 1; row <= 3; row++) {
                menu.set(row * 9 + 2 + reel * 2, Menu.item(this.symbols.get((reel + row) % this.symbols.size()).item(), " ", List.of()), null);
            }
        }
        menu.set(19, Menu.item(Material.ORANGE_STAINED_GLASS_PANE, " ", List.of()), null);
        menu.set(25, Menu.item(Material.ORANGE_STAINED_GLASS_PANE, " ", List.of()), null);
        menu.set(39, Menu.item(Material.GOLD_INGOT, this.casino.text(player, "casino-bet-current", "%amount%", currency.format(amount)),
                List.of(this.casino.text(player, "casino-bet-change"))), click -> this.plugin.tasks().player(click.player(), () -> {
                    if (this.spinning.contains(click.player().getUniqueId())) {
                        return;
                    }
                    int index = bets.indexOf(this.chosenBet.getOrDefault(click.player().getUniqueId(), bets.get(0)));
                    this.chosenBet.put(click.player().getUniqueId(), bets.get(Math.floorMod(index + (click.right() ? -1 : 1), bets.size())));
                    this.machine(click.player());
                }));
        menu.set(40, Menu.item(Material.LEVER, this.casino.text(player, "slots-spin", "%amount%", currency.format(amount)), List.of()),
                click -> this.spin(click.player(), menu));
        List<String> table = new ArrayList<>();
        for (Symbol symbol : this.symbols) {
            table.add(this.casino.text(player, "slots-pay-line", "%item%", nice(symbol.item()), "%pay3%", mult(symbol.pay3()),
                    "%pay2%", symbol.pay2() > 0 ? "×" + mult(symbol.pay2()) : "-"));
        }
        table.add(this.casino.text(player, "slots-rtp", "%rtp%", String.format(java.util.Locale.ROOT, "%.1f", rtp(this.symbols) * 100)));
        menu.set(41, Menu.item(Material.BOOK, this.casino.text(player, "slots-paytable"), table), null);
        menu.set(36, Menu.item(Material.ARROW, this.casino.text(player, "casino-back"), List.of()),
                click -> this.plugin.tasks().player(click.player(), () -> this.casino.openMenu(click.player())));
        menu.open(player);
    }

    static String nice(Material material) {
        String name = material.name().toLowerCase(java.util.Locale.ROOT).replace('_', ' ');
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    private void spin(Player player, Menu menu) {
        UUID uuid = player.getUniqueId();
        if (!this.spinning.add(uuid)) {
            return;
        }
        BigDecimal amount = this.chosenBet.getOrDefault(uuid, this.quickBets().get(0));
        this.bet(player, amount, stake -> {
            Symbol[] result = {this.roll(), this.roll(), this.roll()};
            double pay = payout(result[0], result[1], result[2]);
            int[] stops = {12, 18, 24};
            long delay = 0;
            for (int frame = 0; frame <= stops[2]; frame++) {
                int f = frame;
                delay += 2;
                this.plugin.tasks().playerLater(player, () -> {
                    if (!player.isOnline()) {
                        return;
                    }
                    for (int reel = 0; reel < 3; reel++) {
                        boolean stopped = f >= stops[reel];
                        for (int row = 1; row <= 3; row++) {
                            Material shown = stopped && row == 2 ? result[reel].item() : this.roll().item();
                            menu.set(row * 9 + 2 + reel * 2, Menu.item(shown, " ", List.of()), null);
                        }
                    }
                    try {
                        player.playSound(player.getLocation(), f == stops[0] || f == stops[1] || f == stops[2] ? Sound.BLOCK_NOTE_BLOCK_BASEDRUM
                                : Sound.UI_BUTTON_CLICK, 0.4f, 1.4f);
                    } catch (Throwable ignored) {
                        // нет звука / no sound
                    }
                    if (f == stops[2]) {
                        this.spinning.remove(uuid);
                        if (pay > 0) {
                            this.win(stake, stake.amount().multiply(BigDecimal.valueOf(pay)), false);
                        } else {
                            this.lose(stake, false);
                        }
                    }
                }, delay);
            }
        }, () -> this.spinning.remove(uuid));
    }

    @Override
    void shutdown() {
        this.spinning.clear();
    }

    // ------------------------------------------------------------------ commands

    @Override
    List<BaseCommand> commands() {
        CasinoSlots game = this;
        return List.of(new BaseCommand(this.plugin, this.commandName(), this.commandAliases(List.of()), null) {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                boolean admin = sender.hasPermission("ibeconomy.casino.admin");
                String action = args.length == 0 ? "" : args[0].toLowerCase(java.util.Locale.ROOT);
                if (admin && action.equals("list")) {
                    if (game.machines.isEmpty()) {
                        this.send(sender, "slots-none", "%label%", label);
                    }
                    for (Map.Entry<String, Location> entry : new LinkedHashMap<>(game.machines).entrySet()) {
                        Location l = entry.getValue();
                        this.raw(sender, "slots-list-line", "%id%", entry.getKey(), "%where%",
                                (l.getWorld() == null ? "?" : l.getWorld().getName()) + " " + l.getBlockX() + " " + l.getBlockY() + " " + l.getBlockZ()
                                + (game.maps.containsKey(entry.getKey()) ? " → " + game.plugin.groupDisplayName(game.maps.get(entry.getKey())) : ""));
                    }
                    return;
                }
                if (admin && action.equals("delete") && args.length > 1) {
                    game.maps.remove(args[1].toLowerCase(java.util.Locale.ROOT));
                    if (game.machines.remove(args[1].toLowerCase(java.util.Locale.ROOT)) == null) {
                        this.send(sender, "slots-unknown", "%id%", args[1]);
                        return;
                    }
                    game.save();
                    this.send(sender, "slots-deleted", "%id%", args[1]);
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (admin && action.equals("create") && args.length > 1) {
                    String id = args[1].toLowerCase(java.util.Locale.ROOT);
                    if (!id.matches("[a-z0-9_-]{1,32}") || game.machines.containsKey(id)) {
                        this.send(sender, "slots-exists", "%id%", id);
                        return;
                    }
                    Block block = player.getTargetBlockExact(6);
                    if (block == null || block.getType().isAir()) {
                        this.send(sender, "case-look-at-block");
                        return;
                    }
                    if (game.at(block) != null) {
                        this.send(sender, "slots-exists", "%id%", game.at(block));
                        return;
                    }
                    String map = null;
                    if (args.length > 2) {
                        map = game.plugin.service().groups().resolve(args[2]);
                        if (map == null) {
                            this.send(sender, "unknown-map", "%input%", args[2], "%maps%", String.join(", ", game.plugin.service().groups().names()));
                            return;
                        }
                        if (!game.casino.mapAllowed(map)) {
                            this.send(sender, "casino-map-off", "%map%", game.plugin.groupDisplayName(map));
                            return;
                        }
                        game.maps.put(id, map);
                    }
                    game.machines.put(id, block.getLocation());
                    game.save();
                    this.send(sender, "slots-created", "%id%", id, "%label%", label);
                    return;
                }
                if (!game.enabled() || !game.allowed(player)) {
                    this.send(sender, game.enabled() ? "no-permission" : "casino-game-off", "%game%", game.name(sender));
                    return;
                }
                if (game.cfg.getBoolean("play-by-command", false)) {
                    game.machine(player);
                    return;
                }
                this.send(sender, admin ? "slots-help-admin" : "slots-help", "%label%", label);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (!sender.hasPermission("ibeconomy.casino.admin")) {
                    return List.of();
                }
                if (args.length == 1) {
                    return List.of("create", "delete", "list");
                }
                if (args.length == 3 && args[0].equalsIgnoreCase("create")) {
                    return new ArrayList<>(game.plugin.service().groups().names());
                }
                return args.length == 2 && args[0].equalsIgnoreCase("delete") ? new ArrayList<>(game.machines.keySet()) : List.of();
            }
        });
    }
}

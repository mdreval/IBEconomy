package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.inventory.ItemStack;

/**
 * 1.4.6: наборы при входе (вторая половина ItemJoin): обычные предметы, которые остаются у игрока, — один раз навсегда
 * или раз в N часов, на нужных мирах, по праву, отдельно на каждой карте. Пример — набор новичка на выживании.
 * 1.4.6: join kits (the other half of ItemJoin): ordinary items the player keeps — once forever or every N hours, in the
 * worlds you choose, by permission, separately on every map. Example — a starter kit on survival.
 */
public final class JoinKits extends Feature implements Listener {

    public JoinKits(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "join-kits";
    }

    @Override
    public void join(Player player) {
        if (this.enabled) {
            this.later(player);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorld(PlayerChangedWorldEvent event) {
        if (this.enabled && this.config.getBoolean("on-world-change", true)) {
            this.later(event.getPlayer());
        }
    }

    private void later(Player player) {
        long delay = Math.max(1, this.config.getLong("delay-ticks", 20));
        this.plugin.tasks().playerLater(player, () -> this.check(player, false), delay);
    }

    /** Подходящие наборы для мира игрока. / Kits that fit the player's world. */
    private List<ConfigurationSection> kitsFor(Player player) {
        List<ConfigurationSection> result = new ArrayList<>();
        ConfigurationSection kits = this.config.getConfigurationSection("kits");
        if (kits == null) {
            return result;
        }
        String world = player.getWorld().getName();
        for (String id : kits.getKeys(false)) {
            ConfigurationSection kit = kits.getConfigurationSection(id);
            if (kit == null || !kit.getBoolean("enabled", true)) {
                continue;
            }
            List<String> worlds = kit.getStringList("worlds");
            boolean any = worlds.isEmpty() || worlds.contains("*");
            if (!any && worlds.stream().noneMatch(w -> w.equalsIgnoreCase(world))) {
                continue;
            }
            if (kit.getStringList("except-worlds").stream().anyMatch(w -> w.equalsIgnoreCase(world))) {
                continue;
            }
            String permission = kit.getString("permission", "");
            if (permission != null && !permission.isBlank() && !player.hasPermission(permission)) {
                continue;
            }
            result.add(kit);
        }
        return result;
    }

    /** Ключ отметки «выдано»: на всём сервере или на карте. / The "given" mark key: server-wide or per map. */
    private String key(Player player, ConfigurationSection kit) {
        String key = "kit:" + kit.getName().toLowerCase(Locale.ROOT);
        if (kit.getBoolean("per-map", false)) {
            key += ":" + this.plugin.service().groupOfWorld(player.getWorld().getName());
        }
        return key;
    }

    /** Проверить и выдать (force — без проверки времени, для /ibkits give). / Check and give (force — ignore the timer). */
    private void check(Player player, boolean force) {
        if (!player.isOnline()) {
            return;
        }
        List<ConfigurationSection> kits = this.kitsFor(player);
        if (kits.isEmpty()) {
            return;
        }
        UUID uuid = player.getUniqueId();
        List<String> keys = new ArrayList<>();
        for (ConfigurationSection kit : kits) {
            keys.add(this.key(player, kit));
        }
        // отметки читаем в фоне (база), выдаём в потоке игрока / marks are read in the background (database), given on the player's thread
        this.plugin.tasks().async(() -> {
            List<ConfigurationSection> due = new ArrayList<>();
            long now = System.currentTimeMillis();
            for (int i = 0; i < kits.size(); i++) {
                ConfigurationSection kit = kits.get(i);
                long last = number(this.data(uuid, keys.get(i)), 0);
                double hours = kit.getDouble("repeat-hours", 0);
                boolean ready = force || last <= 0 || (hours > 0 && now - last >= (long) (hours * 3_600_000L));
                if (ready) {
                    due.add(kit);
                    this.data(uuid, keys.get(i), String.valueOf(now));
                }
            }
            if (!due.isEmpty()) {
                this.plugin.tasks().player(player, () -> due.forEach(kit -> this.give(player, kit)));
            }
        });
    }

    /** Выдать набор: предметы (лишнее — под ноги) и действия. / Give a kit: items (extras drop at the feet) and actions. */
    private void give(Player player, ConfigurationSection kit) {
        if (!player.isOnline()) {
            return;
        }
        CustomMenus menus = this.plugin.extras().customMenus();
        ConfigurationSection items = kit.getConfigurationSection("items");
        if (items != null) {
            for (String id : items.getKeys(false)) {
                ConfigurationSection item = items.getConfigurationSection(id);
                if (item == null) {
                    continue;
                }
                ItemStack stack = menus.build(player, item);
                if (stack == null) {
                    continue;
                }
                int slot = item.getInt("slot", -1);
                if (slot >= 0 && slot <= 40) {
                    ItemStack current = player.getInventory().getItem(slot);
                    if (current == null || current.getType().isAir()) {
                        player.getInventory().setItem(slot, stack);
                        continue;
                    }
                }
                for (ItemStack left : player.getInventory().addItem(stack).values()) {
                    player.getWorld().dropItemNaturally(player.getLocation(), left);
                }
            }
        }
        menus.run(player, CustomMenus.strings(kit, "actions"), null);
        String message = kit.getString("message", "");
        if (message != null && !message.isBlank()) {
            player.sendMessage(menus.text(player, message));
        }
    }

    // ------------------------------------------------------------------ admin command

    @Override
    public List<BaseCommand> commands() {
        JoinKits self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("ibkits"), this.commandAliases(List.of("joinkits")),
                "ibeconomy.kits.admin") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String sub = args.length == 0 ? "list" : args[0].toLowerCase(Locale.ROOT);
                ConfigurationSection kits = self.config.getConfigurationSection("kits");
                switch (sub) {
                    case "give", "reset" -> {
                        if (args.length < 3) {
                            this.send(sender, "kits-usage", "%label%", label);
                            return;
                        }
                        String kitId = args[2].toLowerCase(Locale.ROOT);
                        ConfigurationSection kit = kits == null ? null : kits.getConfigurationSection(kitId);
                        if (kit == null) {
                            this.send(sender, "kits-not-found", "%kit%", args[2], "%kits%", kits == null ? "-" : String.join(", ", kits.getKeys(false)));
                            return;
                        }
                        if (sub.equals("give")) {
                            Player target = Bukkit.getPlayerExact(args[1]);
                            if (target == null) {
                                this.send(sender, "player-not-found", "%player%", args[1]);
                                return;
                            }
                            this.plugin.tasks().player(target, () -> self.give(target, kit));
                            this.send(sender, "kits-given", "%kit%", kitId, "%player%", target.getName());
                            return;
                        }
                        // reset: снять отметки (и на всех картах) — набор выдастся снова / clear the marks (all maps) — the kit is given again
                        @SuppressWarnings("deprecation")
                        OfflinePlayer target = Bukkit.getOfflinePlayer(args[1]);
                        UUID uuid = target.getUniqueId();
                        String base = "kit:" + kitId;
                        List<String> keys = new ArrayList<>();
                        keys.add(base);
                        for (String name : self.plugin.service().groups().names()) {
                            String resolved = self.plugin.service().groups().resolve(name);
                            keys.add(base + ":" + (resolved == null ? name : resolved));
                        }
                        self.plugin.tasks().async(() -> keys.forEach(k -> self.data(uuid, k, "0")));
                        this.send(sender, "kits-reset", "%kit%", kitId, "%player%", args[1]);
                    }
                    default -> this.send(sender, "kits-list", "%kits%", kits == null || kits.getKeys(false).isEmpty() ? "-"
                            : String.join(", ", kits.getKeys(false)), "%label%", label);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return List.of("give", "reset", "list");
                }
                if (args.length == 2) {
                    return players();
                }
                ConfigurationSection kits = self.config.getConfigurationSection("kits");
                if (args.length == 3 && kits != null) {
                    return new ArrayList<>(kits.getKeys(false));
                }
                return List.of();
            }
        });
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.util.Text;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.1: коллекции — собери и сдай набор предметов (рыба, руды, цветы…), получи награду. Список — game/collections.yml.
 * 1.5.1: collections — gather and hand in a set of items (fish, ores, flowers…) and get a prize. The list is in game/collections.yml.
 */
public final class Collections extends MapFeature implements Listener {
    record Piece(String key, ItemStack item, int amount) {
    }

    record Set(String id, String name, Material icon, List<String> maps, List<Piece> pieces, Prize prize) {
    }

    private final Map<String, Set> sets = new LinkedHashMap<>();
    private final Map<String, Achievements.State> cache = new ConcurrentHashMap<>();

    public Collections(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.cache.keySet().removeIf(key -> key.startsWith(uuid + ":"));
    }

    @Override
    protected String path() {
        return "collections";
    }

    @Override
    protected String label() {
        return this.commandName("collections");
    }

    @Override
    protected void reloaded() {
        java.io.File file = this.plugin.file("collections.yml");
        boolean fresh = !file.isFile();
        this.plugin.saveFile("collections.yml");
        if (fresh && file.isFile() && !this.plugin.service().groups().asMap().isEmpty()
                && this.plugin.service().groups().resolve("anarchy") == null && this.plugin.service().groups().resolve("survival") == null) {
            // на сервере нет карт с такими именами: коллекции выживания — на все карты / no such maps here: survival sets work on every map
            try {
                String text = java.nio.file.Files.readString(file.toPath());
                java.nio.file.Files.writeString(file.toPath(), text.replace("maps: [survival]", "maps: []"));
            } catch (java.io.IOException exception) {
                this.plugin.getLogger().warning("collections.yml: " + exception.getMessage());
            }
        }
        Map<String, Set> read = new LinkedHashMap<>();
        ConfigurationSection section = YamlConfiguration.loadConfiguration(file).getConfigurationSection("collections");
        if (section != null) {
            for (String id : section.getKeys(false)) {
                ConfigurationSection c = section.getConfigurationSection(id);
                if (c == null || !c.getBoolean("enabled", true) || id.matches(".*[;=|,:].*")) {
                    continue;
                }
                Set set = parse(id, c, line -> this.plugin.getLogger().warning("collections.yml: " + id + ": unknown item " + line)); // предмет из другой версии игры
                if (set != null) {
                    read.put(id, set);
                }
            }
        }
        synchronized (this) {
            this.sets.clear();
            this.sets.putAll(read);
        }
    }

    /** Коллекция из файла; null — нет ни одного предмета. / A collection from the file; null — no items. */
    static Set parse(String id, ConfigurationSection c, java.util.function.Consumer<String> unknown) {
        List<Piece> pieces = new ArrayList<>();
        for (String line : c.getStringList("items")) {
            String[] parts = line.trim().split(":", 2);
            Material material = Menu.material(parts[0].trim(), null);
            if (material == null || !material.isItem()) {
                unknown.accept(line);
                continue;
            }
            pieces.add(new Piece(material.name(), new ItemStack(material), (int) Math.max(1, number(parts.length > 1 ? parts[1] : "1", 1))));
        }
        return pieces.isEmpty() ? null : new Set(id, c.getString("name", id), Menu.material(c.getString("icon"), pieces.get(0).item().getType()),
                c.getStringList("maps"), pieces, Prize.read(c.getConfigurationSection("reward")));
    }

    List<Set> sets(String group) {
        synchronized (this) {
            return this.sets.values().stream().filter(set -> set.maps().isEmpty() || this.onMap(set.maps(), group)).toList();
        }
    }

    private static String key(String group) {
        return "col_" + group.toLowerCase(Locale.ROOT);
    }

    private Achievements.State state(UUID uuid, String group) {
        return this.cache.computeIfAbsent(uuid + ":" + group.toLowerCase(Locale.ROOT), k -> Achievements.decode(this.longData(uuid, key(group))));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.cache.keySet().removeIf(k -> k.startsWith(event.getPlayer().getUniqueId() + ":"));
    }

    /** Вайп карты: коллекции начинаются заново (reset-on-wipe). / A map wipe: collections start over (reset-on-wipe). */
    void wiped(String group) {
        if (!this.config.getBoolean("reset-on-wipe", false)) {
            return;
        }
        this.cache.keySet().removeIf(k -> k.endsWith(":" + group.toLowerCase(Locale.ROOT)));
        try {
            for (UUID uuid : this.storage().allData(key(group)).keySet()) {
                this.data(uuid, key(group), null);
            }
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning("collections: " + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------ handing in

    /** Сдать всё подходящее в коллекцию (only — один предмет, null — всё). В потоке игрока. / Hand in everything that fits. */
    private void hand(Player player, String group, Set set, Achievements.State state, Piece only) {
        if (!this.canHandIn(player, group)) {
            return;
        }
        int taken = 0;
        boolean complete;
        synchronized (state) {
            if (state.done.contains(set.id())) {
                return;
            }
            for (Piece piece : only == null ? set.pieces() : List.of(only)) {
                String id = set.id() + ":" + piece.key();
                long before = state.progress.getOrDefault(id, 0L);
                int need = (int) Math.max(0, piece.amount() - before);
                int got = need == 0 ? 0 : take(player, piece.item(), need);
                if (got > 0) {
                    state.progress.put(id, before + got);
                    taken += got;
                }
            }
            complete = set.pieces().stream().allMatch(piece -> state.progress.getOrDefault(set.id() + ":" + piece.key(), 0L) >= piece.amount());
            if (complete) {
                state.done.add(set.id());
                state.progress.keySet().removeIf(id -> id.startsWith(set.id() + ":"));
            }
        }
        if (taken == 0 && !complete) {
            this.send(player, "col-nothing");
            return;
        }
        UUID uuid = player.getUniqueId();
        int count = taken;
        this.plugin.tasks().async(() -> {
            synchronized (state) {
                this.longData(uuid, key(group), Achievements.encode(state));
            }
            if (complete) {
                this.complete(player, group, set);
            } else {
                this.send(player, "col-handed", "%count%", String.valueOf(count), "%name%", this.localize(set.name(), player));
            }
            this.show(player, group, set.id());
        });
    }

    private void complete(Player player, String group, Set set) {
        UUID uuid = player.getUniqueId();
        PlayerStats.add(this.plugin, "col", uuid, group);
        set.prize().give(this.plugin, uuid, player.getName(), group, TxType.COLLECTION, "collection " + set.id());
        this.plugin.getLogger().info(player.getName() + " completed collection " + set.id() + " on " + group);
        this.plugin.extras().achievements().progress(uuid, "collection", set.id(), 1);
        this.send(player, "col-done", "%name%", this.localize(set.name(), player), "%reward%", set.prize().describe(this.plugin, player));
        if (this.config.getBoolean("broadcast", true)) {
            for (Player other : Bukkit.getOnlinePlayers()) {
                if (other != player && group.equalsIgnoreCase(this.group(other.getUniqueId()))) {
                    this.send(other, "col-broadcast", "%player%", player.getName(), "%name%", this.localize(set.name(), other));
                }
            }
        }
        this.plugin.tasks().player(player, () -> player.playSound(player.getLocation(), "minecraft:ui.toast.challenge_complete", 0.7f, 1f));
    }

    // ------------------------------------------------------------------ menus

    @Override
    protected void show(Player player, int page) {
        String group = this.views.of(player);
        this.plugin.tasks().async(() -> {
            Achievements.State state = this.state(player.getUniqueId(), group);
            this.plugin.tasks().player(player, () -> this.list(player, group, state, page));
        });
    }

    private void list(Player player, String group, Achievements.State state, int page) {
        List<Set> all = this.sets(group);
        int per = Auction.INNER.length;
        int pages = Math.max(1, (all.size() + per - 1) / per);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.text(player, "col-title", "%map%", this.plugin.groupDisplayName(group, player)));
        this.plugin.extras().auction().frame(menu, Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        menu.set(4, Menu.item(Material.CHEST, this.text(player, "col-title", "%map%", this.plugin.groupDisplayName(group, player)),
                this.lines(player, all.isEmpty() ? "col-empty" : "col-help")), null);
        for (int i = 0; i < per && at * per + i < all.size(); i++) {
            Set set = all.get(at * per + i);
            long[] total = this.count(set, state);
            boolean done = total[0] >= total[1];
            List<String> lore = new ArrayList<>();
            lore.add(Text.color(Quests.bar(total[0], total[1])));
            lore.add(this.text(player, "q-reward", "%reward%", set.prize().describe(this.plugin, player)));
            lore.add(this.text(player, done ? "q-completed" : "col-open"));
            menu.set(Auction.INNER[i], Menu.item(done ? Material.LIME_DYE : set.icon(), this.localize(set.name(), player), lore),
                    click -> this.plugin.tasks().async(() -> this.show(click.player(), group, set.id())));
        }
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.show(player, next));
        menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    /** {сдано, нужно}. / {handed in, needed}. */
    private long[] count(Set set, Achievements.State state) {
        long need = set.pieces().stream().mapToLong(Piece::amount).sum();
        synchronized (state) {
            return new long[] {state.done.contains(set.id()) ? need
                    : set.pieces().stream().mapToLong(p -> Math.min(p.amount(), state.progress.getOrDefault(set.id() + ":" + p.key(), 0L))).sum(), need};
        }
    }

    /** Одна коллекция; вызывать в фоне. / One collection; call in the background. */
    private void show(Player player, String group, String id) {
        Achievements.State state = this.state(player.getUniqueId(), group);
        Set set = this.sets(group).stream().filter(s -> s.id().equals(id)).findFirst().orElse(null);
        if (set == null) {
            return;
        }
        this.plugin.tasks().player(player, () -> {
            Menu menu = new Menu(6, this.localize(set.name(), player));
            this.plugin.extras().auction().frame(menu, Material.LIGHT_BLUE_STAINED_GLASS_PANE);
            boolean here = group.equalsIgnoreCase(this.group(player.getUniqueId()));
            boolean done;
            Map<String, Long> progress;
            synchronized (state) {
                done = state.done.contains(set.id());
                progress = new LinkedHashMap<>(state.progress);
            }
            int i = 0;
            for (Piece piece : set.pieces()) {
                if (i >= Auction.INNER.length) {
                    break;
                }
                long value = done ? piece.amount() : progress.getOrDefault(set.id() + ":" + piece.key(), 0L);
                boolean full = value >= piece.amount();
                List<String> lore = new ArrayList<>();
                lore.add(this.text(player, "q-progress", "%value%", String.valueOf(value), "%target%", String.valueOf(piece.amount())));
                if (full) {
                    lore.add(this.text(player, "q-completed"));
                } else if (here) {
                    lore.add(this.text(player, "col-have", "%count%", String.valueOf(have(player, piece.item()))));
                }
                menu.set(Auction.INNER[i++], Menu.item(full ? Material.LIME_STAINED_GLASS_PANE : piece.item().getType(),
                        Text.color(full ? "&a" : "&f") + Auction.itemName(piece.item()), lore), full ? null : click -> this.hand(click.player(), group, set, state, piece));
            }
            menu.set(4, Menu.item(set.icon(), this.localize(set.name(), player), List.of(
                    this.text(player, "q-reward", "%reward%", set.prize().describe(this.plugin, player)))), null);
            if (!done) {
                menu.set(49, Menu.item(Material.HOPPER, this.text(player, "col-hand-all"),
                        this.lines(player, here ? "col-hand-lore" : "col-remote", "%map%", this.plugin.groupDisplayName(group, player))),
                        click -> this.hand(click.player(), group, set, state, null));
            }
            menu.set(45, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.show(click.player(), 0));
            menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
            menu.open(player);
        });
    }

    @Override
    public List<BaseCommand> commands() {
        Collections self = this;
        return List.of(new BaseCommand(this.plugin, this.label(), this.commandAliases(List.of("collection")), "ibeconomy.collections") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    self.open(player, args.length > 0 ? args[0] : null);
                } else {
                    this.send(sender, "players-only");
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? self.openMaps().stream().map(MapPick::shortName).toList() : List.of();
            }
        });
    }

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !params.startsWith("collections_done") && !params.startsWith("collections_total")) {
            return null;
        }
        boolean count = params.startsWith("collections_done");
        int cut = count ? 16 : 17;
        String group = this.placeholderMap(player, params.length() > cut + 1 ? params.substring(cut + 1) : null);
        if (group == null || !this.mapAllowed(group)) {
            return "-";
        }
        List<Set> list = this.sets(group);
        if (!count) {
            return String.valueOf(list.size());
        }
        Achievements.State state = this.state(player.getUniqueId(), group);
        synchronized (state) {
            return String.valueOf(list.stream().filter(set -> state.done.contains(set.id())).count());
        }
    }
}

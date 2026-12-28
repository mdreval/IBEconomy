package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * 1.5.7: скопировать всё, что стоит на одной карте (хабе), на другую: голограммы, кнопки, торговцев, статуи, кейсы, шахты и лесопилки.
 * Названия прежнего мира внутри (карта голограммы, действие кнопки) меняются на новый мир. Копию можно сохранить в файл
 * plugins/IBEconomy/copies/&lt;мир&gt;.yml и перенести на другой сервер. Дома не копируются: у них владельцы и регионы.
 * 1.5.7: copy everything placed on one map (a hub) to another: holograms, buttons, traders, statues, cases, mines and sawmills.
 * The former world's name inside (a hologram's map, a button's action) becomes the new world. A copy can be saved to the file
 * plugins/IBEconomy/copies/&lt;world&gt;.yml and taken to another server. Houses aren't copied: they have owners and regions.
 */
final class MapCopy {
    private static final List<String> KINDS = List.of("holograms", "traders", "statues", "cases", "mines");
    private static final Map<String, Material> ICONS = Map.of("holograms", Material.NAME_TAG, "traders", Material.VILLAGER_SPAWN_EGG,
            "statues", Material.ARMOR_STAND, "cases", Material.CHEST, "mines", Material.IRON_PICKAXE);
    /** Куда ставить: те же координаты, от точки возрождения, от места, где стоит игрок. / Where to: the same coordinates, by the spawn points, from where the player stands. */
    private static final List<String> PLACES = List.of("same", "spawn", "here");

    /** Что выбрали в окне. / What was chosen in the window. */
    private static final class Choice {
        String source; // мир или файл: имя / a world, or a file: name
        boolean file;
        YamlConfiguration copy;
        final Set<String> off = new TreeSet<>();
        String place = "same";
    }

    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    private final Map<UUID, Choice> choices = new ConcurrentHashMap<>();

    MapCopy(IBEconomy plugin, Editor editor, PlacedEditor placed) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
    }

    static boolean allowed(Player player) {
        return List.of("ibeconomy.holo", "ibeconomy.trader.admin", "ibeconomy.statues.admin", PlacedEditor.CASES, PlacedEditor.MINES).stream().allMatch(player::hasPermission);
    }

    private File folder() {
        return new File(this.plugin.getDataFolder(), "copies");
    }

    private String text(Player player, String key, Object... values) {
        return this.placed.text(player, key, values);
    }

    // ------------------------------------------------------------------ taking

    /** Копия мира: всё, что на нём стоит, и точка возрождения. / A copy of a world: everything placed there and the spawn point. */
    private YamlConfiguration take(World world) {
        Extras extras = this.plugin.extras();
        YamlConfiguration copy = new YamlConfiguration();
        copy.set("world", world.getName());
        copy.set("group", this.plugin.service().groupOfWorld(world.getName()));
        Location spawn = world.getSpawnLocation();
        copy.set("spawn", List.of(spawn.getBlockX(), spawn.getBlockY(), spawn.getBlockZ()));
        extras.holograms().copyOut(world.getName(), copy.createSection("holograms"));
        extras.traders().copyOut(world.getName(), copy.createSection("traders"));
        extras.statues().copyOut(world.getName(), copy.createSection("statues"));
        extras.cases().copyOut(world.getName(), copy.createSection("cases"));
        extras.mines().copyOut(world.getName(), copy.createSection("mines"));
        extras.zones().copyOut(world.getName(), copy.createSection("forests"));
        return copy;
    }

    private static int count(ConfigurationSection copy, String kind) {
        ConfigurationSection list = copy.getConfigurationSection(kind);
        int size = list == null ? 0 : list.getKeys(false).size();
        return kind.equals("mines") ? size + count(copy, "forests") : size;
    }

    private static int total(ConfigurationSection copy) {
        return KINDS.stream().mapToInt(kind -> count(copy, kind)).sum();
    }

    private String counts(Player player, ConfigurationSection copy) {
        List<String> parts = new ArrayList<>();
        for (String kind : KINDS) {
            if (count(copy, kind) > 0) {
                parts.add("&7" + Text.strip(this.text(player, "ed-copy-" + kind)) + ": &f" + count(copy, kind));
            }
        }
        return String.join("\n", parts);
    }

    /** Записать копию мира, где стоит игрок, в файл. / Write a copy of the player's world to a file. */
    private void save(Player player) {
        World world = player.getWorld();
        YamlConfiguration copy = this.take(world);
        if (total(copy) == 0) {
            this.plugin.lang().send(player, "ed-copy-empty", "%world%", world.getName());
            return;
        }
        copy.options().header("IB Economy " + this.plugin.getDescription().getVersion() + ": копия карты " + world.getName() + " / a copy of the map " + world.getName()
                + "\nПоложите файл в plugins/IBEconomy/copies другого сервера, там: /ibe editor -> Копировать карту"
                + "\nPut the file into plugins/IBEconomy/copies of another server, there: /ibe editor -> Copy a map");
        this.plugin.tasks().async(() -> {
            File file = new File(this.folder(), world.getName().replaceAll("[^\\p{L}\\p{N}_.-]", "_") + ".yml");
            try {
                this.folder().mkdirs();
                copy.save(file);
                this.plugin.lang().send(player, "ed-copy-saved", "%file%", "plugins/" + this.plugin.getDataFolder().getName() + "/copies/" + file.getName());
                this.plugin.audit(player.getName() + " saved a copy of the map " + world.getName());
            } catch (IOException exception) {
                this.plugin.lang().send(player, "error", "%error%", String.valueOf(exception.getMessage()));
            }
        });
    }

    // ------------------------------------------------------------------ windows

    void open(Player player, int page) {
        this.placed.leaveNear(player);
        if (!allowed(player)) {
            this.plugin.lang().send(player, "no-permission");
            return;
        }
        String here = player.getWorld().getName();
        List<Object> sources = new ArrayList<>();
        Map<World, YamlConfiguration> copies = new LinkedHashMap<>();
        for (World world : Bukkit.getWorlds()) {
            YamlConfiguration copy = world.getName().equals(here) ? null : this.take(world);
            if (copy != null && total(copy) > 0) {
                copies.put(world, copy);
                sources.add(world);
            }
        }
        File[] files = this.folder().listFiles((dir, name) -> name.toLowerCase(Locale.ROOT).endsWith(".yml"));
        if (files != null) {
            java.util.Arrays.sort(files);
            sources.addAll(List.of(files));
        }
        int at = Editor.page(page, sources.size());
        Menu menu = this.editor.list(player, this.text(player, "ed-copy"), at, Editor.pages(sources.size()), next -> this.open(player, next), this.editor::open);
        menu.set(4, this.placed.item(player, Material.WRITABLE_BOOK, "ed-copy-save", "%world%", here), click -> {
            if (click.shift()) {
                click.player().closeInventory();
                this.save(click.player());
            }
        });
        this.placed.undoButton(player, menu, 5, who -> this.open(who, at));
        if (sources.isEmpty()) {
            menu.set(22, this.placed.item(player, Material.PAPER, "ed-copy-none"), null);
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < sources.size(); i++) {
            Object source = sources.get(at * Auction.INNER.length + i);
            if (source instanceof World world) {
                List<String> lore = new ArrayList<>(List.of(Text.color(this.counts(player, copies.get(world))).split("\n")));
                lore.addAll(this.placed.lines(player, "ed-copy-pick"));
                menu.set(Auction.INNER[i], Menu.item(Material.GRASS_BLOCK, Text.color("&e") + world.getName(), lore), click -> this.choose(click.player(), world.getName(), false, this.take(world)));
            } else if (source instanceof File file) {
                List<String> lore = new ArrayList<>(this.placed.lines(player, "ed-copy-file"));
                lore.addAll(this.placed.lines(player, "ed-copy-pick"));
                menu.set(Auction.INNER[i], Menu.item(Material.BOOK, Text.color("&b") + file.getName(), lore), click -> {
                    YamlConfiguration copy = new YamlConfiguration();
                    try {
                        copy.load(file);
                    } catch (IOException | org.bukkit.configuration.InvalidConfigurationException broken) {
                        this.plugin.lang().send(click.player(), "ed-copy-broken", "%file%", file.getName());
                        return;
                    }
                    this.choose(click.player(), file.getName(), true, copy);
                });
            }
        }
        menu.open(player);
    }

    private void choose(Player player, String source, boolean file, YamlConfiguration copy) {
        Choice choice = new Choice();
        choice.source = source;
        choice.file = file;
        choice.copy = copy;
        this.choices.put(player.getUniqueId(), choice);
        this.window(player, choice);
    }

    private int[] shift(Player player, Choice choice) {
        List<Integer> spawn = choice.copy.getIntegerList("spawn");
        if (choice.place.equals("same") || spawn.size() < 3) {
            return new int[] {0, 0, 0};
        }
        Location to = choice.place.equals("spawn") ? player.getWorld().getSpawnLocation() : player.getLocation();
        return new int[] {to.getBlockX() - spawn.get(0), to.getBlockY() - spawn.get(1), to.getBlockZ() - spawn.get(2)};
    }

    private void window(Player player, Choice choice) {
        String here = player.getWorld().getName();
        Menu menu = new Menu(5, Menu.fit(this.text(player, "ed-copy-title", "%from%", choice.source, "%to%", here))).framed();
        menu.set(36, Menu.item(Material.ARROW, this.text(player, "ah-back"), List.of()), click -> this.open(click.player(), 0));
        this.placed.undoButton(player, menu, 40, who -> this.window(who, choice));
        menu.set(4, this.placed.item(player, choice.file ? Material.BOOK : Material.GRASS_BLOCK, "ed-copy-about", "%from%", choice.source, "%to%", here), null);
        int slot = 11;
        for (String kind : KINDS) {
            int count = count(choice.copy, kind);
            boolean on = count > 0 && !choice.off.contains(kind);
            Material icon = count == 0 ? Material.GRAY_DYE : ICONS.get(kind);
            org.bukkit.inventory.ItemStack item = Menu.item(icon, this.text(player, "ed-copy-" + kind),
                    this.placed.lines(player, count == 0 ? "ed-copy-zero" : "ed-copy-kind", "%count%", String.valueOf(count), "%value%", this.text(player, on ? "ed-on" : "ed-off")));
            menu.set(slot++, on ? Menu.glow(item) : item, count == 0 ? null : click -> {
                if (!choice.off.remove(kind)) {
                    choice.off.add(kind);
                }
                this.window(click.player(), choice);
            });
        }
        int[] shift = this.shift(player, choice);
        menu.set(20, this.placed.item(player, Material.COMPASS, "ed-copy-place", "%value%", this.text(player, "ed-copy-place-" + choice.place),
                "%about%", this.text(player, "ed-copy-place-" + choice.place + "-about"), "%shift%", shift[0] + " " + shift[1] + " " + shift[2]), click -> {
            int now = PLACES.indexOf(choice.place);
            choice.place = PLACES.get((now + (click.right() ? PLACES.size() - 1 : 1)) % PLACES.size());
            this.window(click.player(), choice);
        });
        boolean any = KINDS.stream().anyMatch(kind -> count(choice.copy, kind) > 0 && !choice.off.contains(kind));
        menu.set(24, any ? Menu.glow(this.placed.item(player, Material.EMERALD_BLOCK, "ed-copy-paste", "%to%", here)) : this.placed.item(player, Material.BARRIER, "ed-copy-nothing"), !any ? null : click -> {
            if (click.shift() && this.choices.remove(click.player().getUniqueId(), choice)) {
                click.player().closeInventory();
                this.paste(click.player(), choice);
            }
        });
        menu.open(player);
    }

    // ------------------------------------------------------------------ pasting

    /** Прежние имена → новые: мир и, если карты разные, группа карт. / Former names → new ones: the world and, for different maps, the map group. */
    static UnaryOperator<String> names(String world, String group, String toWorld, String toGroup) {
        Map<String, String> names = new LinkedHashMap<>();
        if (!group.isEmpty() && !group.equalsIgnoreCase(toGroup) && !group.equalsIgnoreCase("default")) {
            names.put(group.toLowerCase(Locale.ROOT), toGroup);
            names.put(group.toLowerCase(Locale.ROOT).replaceFirst("_group$", ""), toGroup.replaceFirst("_group$", ""));
        }
        names.put(world.toLowerCase(Locale.ROOT), toWorld);
        return word -> names.getOrDefault(word.toLowerCase(Locale.ROOT), word);
    }

    private static final Pattern HOLDER = Pattern.compile("%[^%\\s]+%|\\{[^{}]+}");

    /** Слово целиком, часть действия (world:hub) или плейсхолдера (%ibeco_online_hub%). / A whole word, a part of an action or of a placeholder. */
    static String rename(String value, UnaryOperator<String> names, String world, String toWorld) {
        String whole = names.apply(value);
        if (!whole.equals(value)) {
            return whole;
        }
        if (value.indexOf(':') > 0 && value.indexOf(' ') < 0) {
            String[] parts = value.split(":", -1);
            for (int i = 1; i < parts.length; i++) {
                parts[i] = names.apply(parts[i]);
            }
            value = String.join(":", parts);
        }
        Matcher matcher = HOLDER.matcher(value);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            // имя мира внутри %…% или {…}, но не часть другого имени: hub, а не hub2 / the world's name inside %…% or {…}, but not a part of another name
            String fresh = matcher.group().replaceAll("(?i)(?<![\\p{L}\\p{N}])" + Pattern.quote(world) + "(?![\\p{L}\\p{N}])", Matcher.quoteReplacement(toWorld));
            matcher.appendReplacement(out, Matcher.quoteReplacement(fresh));
        }
        return matcher.appendTail(out).toString();
    }

    private static void rename(ConfigurationSection section, UnaryOperator<String> names, String world, String toWorld) {
        for (String key : List.of("map", "arg", "click", "action", "title")) {
            String value = section.getString(key);
            if (value != null && !value.isBlank()) {
                section.set(key, rename(value, names, world, toWorld));
            }
        }
        for (String key : List.of("text", "subtitle")) {
            if (section.isList(key)) {
                section.set(key, section.getStringList(key).stream().map(line -> rename(line, names, world, toWorld)).toList());
            }
        }
    }

    private void paste(Player player, Choice choice) {
        World world = player.getWorld();
        int[] shift = this.shift(player, choice);
        String from = choice.copy.getString("world", choice.source);
        UnaryOperator<String> names = names(from, choice.copy.getString("group", ""), world.getName(), String.valueOf(this.plugin.service().groupOfWorld(world.getName())));
        Map<String, List<String>> made = new HashMap<>();
        List<BlockShot> shots = new ArrayList<>();
        int[] same = {0};
        Set<String> missing = new TreeSet<>();
        ConfigurationSection copy = choice.copy;
        Set<String> off = Set.copyOf(choice.off);
        this.place(player, copy, off, world, shift, from, names, made, shots, same, missing);
        int count = made.values().stream().mapToInt(List::size).sum();
        this.plugin.lang().send(player, "ed-copy-done", "%from%", choice.source, "%to%", world.getName(), "%count%", String.valueOf(count));
        if (same[0] > 0) {
            this.plugin.lang().send(player, "ed-copy-same", "%count%", String.valueOf(same[0]));
        }
        if (!missing.isEmpty()) {
            this.plugin.lang().send(player, "ed-copy-missing", "%names%", String.join(", ", missing));
        }
        if (count > 0) {
            this.plugin.audit(player.getName() + " copied " + count + " things from " + choice.source + " to " + world.getName());
            java.util.function.Supplier<String> back = () -> {
                this.done(made, true);
                for (int i = shots.size() - 1; i >= 0; i--) {
                    shots.get(i).restore(); // на месте шахт — прежние блоки / the former blocks where the mines were
                }
                return world.getName();
            };
            this.editor.undo().push(player, "create", "copy", world.getName(), back, EditorUndo.flip(back, () -> {
                made.clear();
                shots.clear();
                this.place(player, copy, off, world, shift, from, names, made, shots, new int[1], new TreeSet<>());
                return made.isEmpty() ? null : world.getName();
            }));
        }
    }

    /** Поставить всё из копии; made и shots — что появилось и что было на этом месте. / Place everything of the copy; made and shots — what has appeared and what was there. */
    private void place(Player player, ConfigurationSection copy, Set<String> off, World world, int[] shift, String from, UnaryOperator<String> names, Map<String, List<String>> made,
                       List<BlockShot> shots, int[] same, Set<String> missing) {
        Extras extras = this.plugin.extras();
        Map<String, String> podiums = new HashMap<>();
        Map<String, String> mines = new HashMap<>();
        // шахты первыми: голограммы шахт ссылаются на их новые имена / the mines first: mine holograms point at their new names
        for (String kind : List.of("mines", "forests", "statues", "cases", "traders", "holograms")) {
            ConfigurationSection list = copy.getConfigurationSection(kind);
            if (list == null || off.contains(kind.equals("forests") ? "mines" : kind)) {
                continue;
            }
            for (String name : list.getKeys(false)) {
                ConfigurationSection source = list.getConfigurationSection(name);
                if (source == null) {
                    continue;
                }
                YamlConfiguration one = new YamlConfiguration();
                source.getValues(true).forEach((key, value) -> {
                    if (!(value instanceof ConfigurationSection)) {
                        one.set(key, value);
                    }
                });
                if (one.contains("x")) {
                    one.set("x", kind.equals("cases") ? (Object) (one.getInt("x") + shift[0]) : (Object) (one.getDouble("x") + shift[0]));
                    one.set("y", kind.equals("cases") ? (Object) (one.getInt("y") + shift[1]) : (Object) (one.getDouble("y") + shift[1]));
                    one.set("z", kind.equals("cases") ? (Object) (one.getInt("z") + shift[2]) : (Object) (one.getDouble("z") + shift[2]));
                }
                rename(one, names, from, world.getName());
                if (kind.equals("holograms") && one.getString("template", "").startsWith("mine")) {
                    one.set("arg", mines.getOrDefault(one.getString("arg", ""), one.getString("arg")));
                }
                String fresh = switch (kind) {
                    case "mines" -> extras.mines().copyIn(player, name, one, world, shift, shots);
                    case "forests" -> extras.zones().copyIn(player, name, one, world, shift);
                    case "statues" -> extras.statues().copyIn(name, one, world, podiums);
                    case "cases" -> extras.cases().copyIn(one, world);
                    case "traders" -> extras.traders().copyIn(name, one, world);
                    default -> extras.holograms().copyIn(name, one, world);
                };
                if (fresh != null && fresh.startsWith("=")) {
                    mines.put(name, fresh.substring(1));
                    fresh = "";
                }
                if (fresh == null) {
                    missing.add(one.getString("template", name));
                } else if (fresh.isEmpty()) {
                    same[0]++;
                } else {
                    made.computeIfAbsent(kind, key -> new ArrayList<>()).add(fresh);
                    if (kind.equals("mines")) {
                        mines.put(name, fresh);
                    }
                }
            }
        }
        this.done(made, false);
    }

    /** Записать файлы; gone — убрать всё, что поставила копия. / Write the files; gone — remove everything the copy placed. */
    private void done(Map<String, List<String>> made, boolean gone) {
        Extras extras = this.plugin.extras();
        if (made.containsKey("holograms")) {
            extras.holograms().copyDone(gone ? made.get("holograms") : List.of());
        }
        if (made.containsKey("traders")) {
            extras.traders().copyDone(gone ? made.get("traders") : List.of());
        }
        if (made.containsKey("statues")) {
            extras.statues().copyDone(gone ? made.get("statues") : List.of());
        }
        if (made.containsKey("cases")) {
            extras.cases().copyDone(gone ? made.get("cases") : List.of());
        }
        if (made.containsKey("mines")) {
            extras.mines().copyDone(made.get("mines"), gone);
        }
        if (gone) {
            made.getOrDefault("forests", List.of()).forEach(extras.zones()::remove);
        }
    }
}

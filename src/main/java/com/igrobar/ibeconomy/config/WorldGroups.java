package com.igrobar.ibeconomy.config;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;

/**
 * Группы миров («карты»): у миров одной группы общий баланс.
 * World groups ("maps"): worlds of one group share a balance.
 */
public final class WorldGroups {
    public static final String DEFAULT_GROUP = "default";
    /** 1.5.2: «весь сервер» — все карты вместе, только для топов. / The whole server — every map together, for tops only. */
    public static final String SERVER = "*";

    /** all, server, * — весь сервер (если такой карты нет). / The whole server (when there is no such map). */
    public boolean server(String input) {
        return input != null && (input.equals(SERVER) || (input.equalsIgnoreCase("all") || input.equalsIgnoreCase("server")) && this.resolve(input) == null);
    }

    private final Map<String, String> worldToGroup = new LinkedHashMap<>();
    private final Map<String, List<String>> groups = new LinkedHashMap<>();

    public void load(ConfigurationSection section) {
        this.worldToGroup.clear();
        this.groups.clear();
        if (section == null) {
            return;
        }
        for (String group : section.getKeys(false)) {
            String groupName = group.toLowerCase(Locale.ROOT);
            List<String> worlds = section.isList(group) ? section.getStringList(group) : section.getStringList(group + ".worlds");
            this.groups.put(groupName, new ArrayList<>(worlds));
            for (String world : worlds) {
                this.worldToGroup.put(world.toLowerCase(Locale.ROOT), groupName);
            }
        }
    }

    public String groupOf(String world) {
        if (world == null) {
            return DEFAULT_GROUP;
        }
        String group = this.worldToGroup.get(world.toLowerCase(Locale.ROOT));
        if (group == null && (world.equalsIgnoreCase("DIM-1") || world.equalsIgnoreCase("DIM1"))) {
            // 1.5.1: на Forge/NeoForge-серверах так называются ад и край главного мира / the Nether and the End of the main world there
            String main = mainWorld();
            group = main == null ? null : this.worldToGroup.get(main.toLowerCase(Locale.ROOT));
        }
        return group == null ? DEFAULT_GROUP : group;
    }

    private static String mainWorld() {
        try {
            List<org.bukkit.World> worlds = org.bukkit.Bukkit.getWorlds();
            return worlds.isEmpty() ? null : worlds.get(0).getName();
        } catch (RuntimeException exception) {
            return null; // сервер ещё запускается / the server is still starting
        }
    }

    /** Все группы, включая default. / All groups, including default. */
    public List<String> names() {
        List<String> names = new ArrayList<>(this.groups.keySet());
        if (!names.contains(DEFAULT_GROUP)) {
            names.add(DEFAULT_GROUP);
        }
        return names;
    }

    public List<String> worlds(String group) {
        return Collections.unmodifiableList(this.groups.getOrDefault(group, List.of()));
    }

    public Map<String, List<String>> asMap() {
        return Collections.unmodifiableMap(this.groups);
    }

    /** Имя группы, короткое имя (survival → survival_group) или имя мира. null — не найдено. */
    public String resolve(String input) {
        if (input == null) {
            return null;
        }
        String lower = input.toLowerCase(Locale.ROOT);
        if (this.groups.containsKey(lower) || DEFAULT_GROUP.equals(lower)) {
            return lower;
        }
        if (this.groups.containsKey(lower + "_group")) {
            return lower + "_group";
        }
        return this.worldToGroup.get(lower);
    }
}

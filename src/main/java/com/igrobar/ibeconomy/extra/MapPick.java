package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
import org.bukkit.entity.Player;

/**
 * Карты функции (1.4.0): список maps из настроек (пусто — все карты), без disabled-maps; кнопки карт в чате.
 * A feature's maps (1.4.0): the maps list from the settings (empty — every map) minus disabled-maps; map buttons in chat.
 */
final class MapPick {
    private MapPick() {
    }

    /** Карты, где функция работает. / The maps where the feature works. */
    static List<String> maps(IBEconomy plugin, List<String> configured, List<String> disabled) {
        List<String> source = new ArrayList<>();
        for (String entry : configured) {
            String resolved = plugin.service().groups().resolve(entry);
            source.add(resolved == null ? entry : resolved);
        }
        if (source.isEmpty()) {
            source.addAll(plugin.service().groups().asMap().keySet());
        }
        List<String> out = new ArrayList<>();
        for (String group : source) {
            boolean off = false;
            for (String entry : disabled) {
                String resolved = plugin.service().groups().resolve(entry);
                if (group.equalsIgnoreCase(resolved == null ? entry : resolved)) {
                    off = true;
                    break;
                }
            }
            if (!off && !out.contains(group) && !group.equalsIgnoreCase("default")) {
                out.add(group);
            }
        }
        return out;
    }

    static boolean contains(List<String> maps, String group) {
        return group != null && maps.stream().anyMatch(group::equalsIgnoreCase);
    }

    /** Короткое имя карты для команды (anarchy_group → anarchy). / The short map name for a command. */
    static String shortName(String group) {
        return group.endsWith("_group") ? group.substring(0, group.length() - "_group".length()) : group;
    }

    /** Кнопки карт в чате: клик выполняет command.apply(короткое имя). / Map buttons in chat: a click runs the command. */
    static void offer(IBEconomy plugin, Player player, List<String> maps, Function<String, String> command) {
        if (maps.isEmpty()) {
            return;
        }
        List<BaseComponent> line = new ArrayList<>();
        for (String map : maps) {
            if (!line.isEmpty()) {
                line.add(new TextComponent(" "));
            }
            String name = plugin.groupDisplayName(map, player);
            TextComponent button = new TextComponent(TextComponent.fromLegacyText(plugin.lang().get(player, "daily-map-button", "%map%", name)));
            button.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command.apply(shortName(map))));
            button.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Text(plugin.lang().get(player, "map-open-hover", "%map%", name))));
            line.add(button);
        }
        plugin.tasks().player(player, () -> player.spigot().sendMessage(line.toArray(new BaseComponent[0])));
    }

    /** Карта из аргумента (anarchy, anarchy_group, мир) или null. / A map from an argument or null. */
    static String resolve(IBEconomy plugin, String input) {
        if (input == null || input.isBlank() || input.equalsIgnoreCase("all")) {
            return null;
        }
        return plugin.service().groups().resolve(input.trim());
    }
}

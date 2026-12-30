package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/**
 * 1.6.0: команда консоли из настроек (призы, товары, задания, голоса...) — везде по одним правилам: «/» впереди не мешает, %player%, {player}
 * и %player_name% — ник, %uuid% — UUID, свои слова функции (%place%, %level%...), а если игрок в сети — и любые плейсхолдеры PlaceholderAPI.
 * 1.6.0: a console command from the settings (prizes, goods, quests, votes...) — the same rules everywhere: a leading "/" does no harm, %player%,
 * {player} and %player_name% — the name, %uuid% — the UUID, the function's own words (%place%, %level%...), and any PlaceholderAPI placeholder
 * while the player is online.
 */
public final class ConsoleLine {
    private ConsoleLine() {
    }

    /** more — пары «слово, чем заменить». / more — pairs "word, its value". */
    public static void run(IBEconomy plugin, List<String> commands, String name, UUID uuid, String... more) {
        if (commands == null || commands.isEmpty()) {
            return;
        }
        plugin.tasks().global(() -> {
            for (String command : commands) {
                String line = fill(command, name, uuid, more);
                if (!line.isBlank()) {
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), line);
                }
            }
        });
    }

    static String fill(String command, String name, UUID uuid, String... more) {
        String line = command == null ? "" : command.strip();
        line = line.startsWith("/") ? line.substring(1) : line;
        for (int i = 0; i + 1 < more.length; i += 2) {
            line = line.replace(more[i], more[i + 1]);
        }
        if (name != null) {
            line = line.replace("%player%", name).replace("{player}", name).replace("%player_name%", name);
        }
        if (uuid == null) {
            return line;
        }
        line = line.replace("%uuid%", uuid.toString());
        Player player = line.indexOf('%') < 0 ? null : Bukkit.getPlayer(uuid);
        return player == null ? line : Papi.apply(player, line);
    }
}

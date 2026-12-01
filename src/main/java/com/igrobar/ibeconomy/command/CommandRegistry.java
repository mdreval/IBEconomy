package com.igrobar.ibeconomy.command;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/**
 * Регистрирует команды на лету: имена и алиасы берутся из config.yml, а не из plugin.yml.
 * Registers commands at runtime: names and aliases come from config.yml, not plugin.yml.
 */
public final class CommandRegistry {
    private final Plugin plugin;
    private final List<Command> registered = new ArrayList<>();
    private final List<Command> overridden = new ArrayList<>();
    private CommandMap map;

    public CommandRegistry(Plugin plugin) {
        this.plugin = plugin;
    }

    private CommandMap map() {
        if (this.map == null) {
            try {
                // Paper: Server#getCommandMap(); Spigot: тот же метод есть у CraftServer, но не в интерфейсе
                Method method = Bukkit.getServer().getClass().getMethod("getCommandMap");
                this.map = (CommandMap) method.invoke(Bukkit.getServer());
            } catch (ReflectiveOperationException exception) {
                throw new IllegalStateException("Cannot access the command map", exception);
            }
        }
        return this.map;
    }

    @SuppressWarnings("unchecked")
    private Map<String, Command> known() {
        CommandMap commandMap = this.map();
        try {
            Method method = commandMap.getClass().getMethod("getKnownCommands");
            return (Map<String, Command>) method.invoke(commandMap);
        } catch (ReflectiveOperationException ignored) {
            // старый Spigot: поле knownCommands
        }
        try {
            Field field = SimpleCommandMap.class.getDeclaredField("knownCommands");
            field.setAccessible(true);
            return (Map<String, Command>) field.get(commandMap);
        } catch (ReflectiveOperationException exception) {
            return null;
        }
    }

    /** override — занять имя, даже если его уже взял другой плагин (CMI, EssentialsX). */
    public void register(Command command, boolean override) {
        String fallback = this.plugin.getName().toLowerCase(Locale.ROOT);
        if (override) {
            Map<String, Command> known = this.known();
            if (known != null) {
                List<String> labels = new ArrayList<>(command.getAliases());
                labels.add(command.getName());
                for (String label : labels) {
                    Command existing = known.get(label.toLowerCase(Locale.ROOT));
                    if (existing != null && existing != command) {
                        known.remove(label.toLowerCase(Locale.ROOT));
                    }
                }
            }
        }
        this.map().register(fallback, command);
        this.registered.add(command);
        if (override) {
            this.overridden.add(command);
        }
    }

    /**
     * Вернуть наши имена, если другой плагин (CMI) занял их уже после нас. Вызывать после запуска сервера.
     * Take our names back if another plugin (CMI) took them after us. Call after the server has started.
     * @return сколько имён возвращено / how many names were taken back
     */
    public int reassert() {
        Map<String, Command> known = this.known();
        if (known == null) {
            return 0;
        }
        int taken = 0;
        for (Command command : this.overridden) {
            List<String> labels = new ArrayList<>(command.getAliases());
            labels.add(command.getName());
            for (String label : labels) {
                String key = label.toLowerCase(Locale.ROOT);
                if (known.get(key) != command) {
                    known.put(key, command);
                    taken++;
                }
            }
        }
        return taken;
    }

    public void unregisterAll() {
        Map<String, Command> known = this.known();
        for (Command command : this.registered) {
            command.unregister(this.map());
            if (known != null) {
                known.values().removeIf(value -> value == command);
            }
        }
        this.registered.clear();
        this.overridden.clear();
    }

    /** Обновить подсказки команд у игроков (после /ibeconomy reload). */
    public void syncPlayers() {
        try {
            Method sync = Bukkit.getServer().getClass().getMethod("syncCommands");
            sync.setAccessible(true);
            sync.invoke(Bukkit.getServer());
        } catch (ReflectiveOperationException ignored) {
            // необязательно
        } catch (RuntimeException exception) {
            this.plugin.getLogger().log(Level.FINE, "syncCommands failed", exception);
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            try {
                player.updateCommands();
            } catch (Throwable ignored) {
                // необязательно
            }
        }
    }
}

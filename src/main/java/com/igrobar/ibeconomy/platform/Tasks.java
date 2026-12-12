package com.igrobar.ibeconomy.platform;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/**
 * Планировщик, одинаково работающий на Bukkit/Spigot/Paper и на Folia.
 * Scheduler that works the same on Bukkit/Spigot/Paper and on Folia.
 */
public interface Tasks {

    /** Задача, которую можно отменить. / A task that can be cancelled. */
    interface Handle {
        void cancel();
    }

    /** Глобальный поток (главный поток на Bukkit). / Global thread (main thread on Bukkit). */
    void global(Runnable task);

    void globalLater(Runnable task, long delayTicks);

    Handle globalTimer(Runnable task, long delayTicks, long periodTicks);

    /** Фоновый поток. / Background thread. */
    void async(Runnable task);

    Handle asyncTimer(Runnable task, long delayTicks, long periodTicks);

    /** Поток, владеющий игроком (Folia) или главный поток. / Thread owning the player (Folia) or main thread. */
    void player(Player player, Runnable task);

    /** Через delayTicks в потоке игрока. / After delayTicks on the player's thread. */
    void playerLater(Player player, Runnable task, long delayTicks);

    /** Поток региона, где находится место (Folia) или главный поток. / Thread of the location's region (Folia) or main thread. */
    void location(org.bukkit.Location location, Runnable task);

    /** Через delayTicks в потоке региона места. / After delayTicks on the location's region thread. */
    void locationLater(org.bukkit.Location location, Runnable task, long delayTicks);

    void cancelAll();

    static boolean isFolia() {
        try {
            Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            return true;
        } catch (ClassNotFoundException exception) {
            return false;
        }
    }

    static Tasks create(Plugin plugin) {
        // Класс FoliaTasks загружается только на Folia, поэтому на Spigot нет NoClassDefFoundError.
        return isFolia() ? new FoliaTasks(plugin) : new BukkitTasks(plugin);
    }
}

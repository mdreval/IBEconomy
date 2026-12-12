package com.igrobar.ibeconomy.platform;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

final class BukkitTasks implements Tasks {
    private final Plugin plugin;

    BukkitTasks(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void global(Runnable task) {
        if (Bukkit.isPrimaryThread()) {
            task.run();
        } else {
            Bukkit.getScheduler().runTask(this.plugin, task);
        }
    }

    @Override
    public void globalLater(Runnable task, long delayTicks) {
        Bukkit.getScheduler().runTaskLater(this.plugin, task, Math.max(1L, delayTicks));
    }

    @Override
    public Handle globalTimer(Runnable task, long delayTicks, long periodTicks) {
        BukkitTask bukkitTask = Bukkit.getScheduler().runTaskTimer(this.plugin, task, Math.max(1L, delayTicks), Math.max(1L, periodTicks));
        return bukkitTask::cancel;
    }

    @Override
    public void async(Runnable task) {
        Bukkit.getScheduler().runTaskAsynchronously(this.plugin, task);
    }

    @Override
    public Handle asyncTimer(Runnable task, long delayTicks, long periodTicks) {
        BukkitTask bukkitTask = Bukkit.getScheduler().runTaskTimerAsynchronously(this.plugin, task, Math.max(1L, delayTicks), Math.max(1L, periodTicks));
        return bukkitTask::cancel;
    }

    @Override
    public void player(Player player, Runnable task) {
        this.global(task);
    }

    @Override
    public void playerLater(Player player, Runnable task, long delayTicks) {
        this.globalLater(task, delayTicks);
    }

    @Override
    public void location(org.bukkit.Location location, Runnable task) {
        this.global(task);
    }

    @Override
    public void locationLater(org.bukkit.Location location, Runnable task, long delayTicks) {
        this.globalLater(task, delayTicks);
    }

    @Override
    public void cancelAll() {
        Bukkit.getScheduler().cancelTasks(this.plugin);
    }
}

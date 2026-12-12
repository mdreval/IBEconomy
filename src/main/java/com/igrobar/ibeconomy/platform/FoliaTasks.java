package com.igrobar.ibeconomy.platform;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.concurrent.TimeUnit;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

final class FoliaTasks implements Tasks {
    private final Plugin plugin;

    FoliaTasks(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void global(Runnable task) {
        Bukkit.getGlobalRegionScheduler().execute(this.plugin, task);
    }

    @Override
    public void globalLater(Runnable task, long delayTicks) {
        Bukkit.getGlobalRegionScheduler().runDelayed(this.plugin, scheduled -> task.run(), Math.max(1L, delayTicks));
    }

    @Override
    public Handle globalTimer(Runnable task, long delayTicks, long periodTicks) {
        ScheduledTask scheduled = Bukkit.getGlobalRegionScheduler().runAtFixedRate(this.plugin, ignored -> task.run(),
                Math.max(1L, delayTicks), Math.max(1L, periodTicks));
        return scheduled::cancel;
    }

    @Override
    public void async(Runnable task) {
        Bukkit.getAsyncScheduler().runNow(this.plugin, scheduled -> task.run());
    }

    @Override
    public Handle asyncTimer(Runnable task, long delayTicks, long periodTicks) {
        ScheduledTask scheduled = Bukkit.getAsyncScheduler().runAtFixedRate(this.plugin, ignored -> task.run(),
                Math.max(1L, delayTicks) * 50L, Math.max(1L, periodTicks) * 50L, TimeUnit.MILLISECONDS);
        return scheduled::cancel;
    }

    @Override
    public void player(Player player, Runnable task) {
        player.getScheduler().run(this.plugin, scheduled -> task.run(), null);
    }

    @Override
    public void playerLater(Player player, Runnable task, long delayTicks) {
        player.getScheduler().runDelayed(this.plugin, scheduled -> task.run(), null, Math.max(1L, delayTicks));
    }

    @Override
    public void location(org.bukkit.Location location, Runnable task) {
        Bukkit.getRegionScheduler().execute(this.plugin, location, task);
    }

    @Override
    public void locationLater(org.bukkit.Location location, Runnable task, long delayTicks) {
        Bukkit.getRegionScheduler().runDelayed(this.plugin, location, scheduled -> task.run(), Math.max(1L, delayTicks));
    }

    @Override
    public void cancelAll() {
        Bukkit.getGlobalRegionScheduler().cancelTasks(this.plugin);
        Bukkit.getAsyncScheduler().cancelTasks(this.plugin);
    }
}

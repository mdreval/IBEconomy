package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;

/**
 * 1.6.0: как найти место на карте: полоска-компас вверху экрана для игроков и кнопка «Телепортироваться» в чате для админов.
 * 1.6.0: how to find a place on a map: a compass strip at the top of the screen for players and a "Teleport" button in chat for admins.
 */
final class Pointer {
    /** Текст полосы для игрока и её заполнение 0…1. / The bar's text for a player and how full it is, 0…1. */
    interface Title {
        String text(Player player, String compass, String distance);
    }

    private final IBEconomy plugin;
    private final Location to;
    private final BooleanSupplier on;
    private final Predicate<Player> who;
    private final Supplier<BarColor> color;
    private final Supplier<Double> full;
    private final Title title;
    private final Map<UUID, BossBar> bars = new ConcurrentHashMap<>();
    private com.igrobar.ibeconomy.platform.Tasks.Handle timer;
    private volatile boolean over;

    Pointer(IBEconomy plugin, Location to, BooleanSupplier on, Predicate<Player> who, Supplier<BarColor> color, Supplier<Double> full, Title title) {
        this.plugin = plugin;
        this.to = to;
        this.on = on;
        this.who = who;
        this.color = color;
        this.full = full;
        this.title = title;
        this.timer = plugin.tasks().globalTimer(this::tick, 5L, 5L);
    }

    private void tick() {
        this.bars.keySet().stream().filter(uuid -> Bukkit.getPlayer(uuid) == null).toList().forEach(this::hide);
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.plugin.tasks().player(player, () -> this.show(player));
        }
    }

    private void show(Player player) {
        if (this.over || !this.on.getAsBoolean() || !player.getWorld().equals(this.to.getWorld()) || !this.who.test(player)) {
            this.hide(player.getUniqueId());
            return;
        }
        BossBar bar = this.bars.get(player.getUniqueId());
        if (bar == null) {
            bar = Bukkit.createBossBar(" ", this.color.get(), BarStyle.SOLID);
            if (bar == null) {
                return;
            }
            bar.addPlayer(player);
            this.bars.put(player.getUniqueId(), bar);
        }
        bar.setTitle(com.igrobar.ibeconomy.util.Text.color(this.title.text(player, Courier.compass(player.getLocation(), this.to), String.valueOf((int) Courier.far(player, this.to)))));
        bar.setProgress(Math.max(0, Math.min(1, this.full.get())));
        if (this.over) {
            this.hide(player.getUniqueId()); // событие кончилось, пока рисовали / the event ended meanwhile
        }
    }

    private void hide(UUID uuid) {
        BossBar bar = this.bars.remove(uuid);
        if (bar != null) {
            bar.removeAll();
        }
    }

    void stop() {
        this.over = true;
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        java.util.List.copyOf(this.bars.keySet()).forEach(this::hide);
    }

    // ------------------------------------------------------------------ for admins

    /** Админам — строка с кнопкой: args — что после /mapevents tp. / Admins get a line with a button: args — what follows /mapevents tp. */
    static void offer(IBEconomy plugin, String group, Location to, String args, String key, Object... values) {
        LiveEvents events = plugin.extras().liveEvents();
        if (events.registered.isEmpty()) {
            return;
        }
        String command = "/" + Actions.label(events, "mapevents") + " tp " + args;
        for (Player admin : Bukkit.getOnlinePlayers()) {
            if (!admin.hasPermission(LiveEvents.ADMIN)) {
                continue;
            }
            java.util.List<Object> all = new java.util.ArrayList<>(java.util.List.of(values));
            all.addAll(java.util.List.of("%map%", com.igrobar.ibeconomy.util.Text.strip(plugin.groupDisplayName(group, admin)), "%where%", Spot.words(to)));
            String line = plugin.lang().get(admin, key, all.toArray());
            if (BedrockMenus.bedrock(admin.getUniqueId())) {
                plugin.tasks().player(admin, () -> admin.sendMessage(line + " " + command)); // в чате Bedrock кликать нельзя / Bedrock chat isn't clickable
                continue;
            }
            TextComponent button = new TextComponent(TextComponent.fromLegacyText(plugin.lang().get(admin, "mx-tp-button")));
            button.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command));
            button.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Text(plugin.lang().get(admin, "mx-tp-hover"))));
            BaseComponent[] whole = {new TextComponent(TextComponent.fromLegacyText(line)), new TextComponent(" "), button};
            plugin.tasks().player(admin, () -> admin.spigot().sendMessage(whole));
        }
    }

    /** Поставить рядом, лицом к месту. / Put him nearby, facing the place. */
    static void bring(IBEconomy plugin, Player player, Location to, Runnable none) {
        plugin.tasks().location(to, () -> {
            Location place = Spot.beside(to);
            if (place == null) {
                none.run();
                return;
            }
            place.setDirection(to.clone().add(0, 1, 0).toVector().subtract(place.clone().add(0, 1.6, 0).toVector()));
            plugin.tasks().player(player, () -> {
                plugin.extras().courier().free(player.getUniqueId());
                Spot.teleport(player, place);
            });
        });
    }
}

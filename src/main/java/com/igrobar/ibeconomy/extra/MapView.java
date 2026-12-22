package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import org.bukkit.entity.Player;

/**
 * 1.5.0: меню карты, открытое издалека (биржа и заявки Анархии из хаба, как аукцион): какую карту игрок сейчас смотрит.
 * 1.5.0: a map's menu opened from afar (the Anarchy market and orders from the hub, like the auction): which map a player is viewing.
 */
final class MapView {
    private final IBEconomy plugin;
    private final Predicate<String> allowed;
    private final Map<UUID, String> views = new ConcurrentHashMap<>();

    MapView(IBEconomy plugin, Predicate<String> allowed) {
        this.plugin = plugin;
        this.allowed = allowed;
    }

    private String here(Player player) {
        return this.plugin.service().groupOf(player.getUniqueId());
    }

    /** Чью карту показывает меню игрока. / Whose map the player's menu shows. */
    String of(Player player) {
        return this.views.getOrDefault(player.getUniqueId(), this.here(player));
    }

    /** Меню другой карты, а не той, где игрок. / A menu of a map other than the player's own. */
    boolean remote(Player player) {
        return !this.of(player).equalsIgnoreCase(this.here(player));
    }

    void clear(Player player) {
        this.views.remove(player.getUniqueId());
    }

    /** Выбрать карту (anarchy, anarchy_group, мир); false — такой нет или там закрыто. / Choose a map; false — unknown or closed there. */
    boolean open(Player player, String map) {
        String group = MapPick.resolve(this.plugin, map);
        if (group == null || !this.allowed.test(group)) {
            return false;
        }
        if (group.equalsIgnoreCase(this.here(player))) {
            this.clear(player);
        } else {
            this.views.put(player.getUniqueId(), group);
        }
        return true;
    }

    /** Здесь не работает: предложить кнопки карт. / Closed here: offer map buttons. */
    void offer(Player player, List<String> maps, String command) {
        this.plugin.lang().send(player, maps.isEmpty() ? "feature-not-here" : "map-pick");
        MapPick.offer(this.plugin, player, maps, map -> "/" + command + " " + map);
    }
}

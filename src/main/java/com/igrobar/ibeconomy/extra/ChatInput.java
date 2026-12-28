package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Ввод суммы в чат (меню /pay, /trade): следующее сообщение игрока не уходит в чат, а передаётся действию.
 * Amount typed in chat (/pay menu, /trade): the player's next message is not shown in chat but handed to an action.
 */
public final class ChatInput implements Listener {
    private record Wait(Consumer<String> action, long until, boolean dash) {
    }

    /** Здесь тире — это ответ («пусто»), а не отмена. / Here a dash is an answer ("empty"), not a cancel. */
    private static final java.util.Set<String> DASH = java.util.Set.of("ed-search-type", "cd-ask-line", "cd-ask-text", "cd-ask-prizes", "se-ask-name");

    private final IBEconomy plugin;
    private final Map<UUID, Wait> waiting = new ConcurrentHashMap<>();

    public ChatInput(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** Ждать ввод 60 секунд; действие выполняется в потоке игрока. / Wait 60 s; the action runs on the player's thread. */
    public void ask(Player player, String promptKey, Consumer<String> action, Object... placeholders) {
        this.waiting.put(player.getUniqueId(), new Wait(action, System.currentTimeMillis() + 60_000L, DASH.contains(promptKey)));
        this.plugin.lang().send(player, promptKey, placeholders);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onChat(AsyncPlayerChatEvent event) {
        Wait wait = this.waiting.remove(event.getPlayer().getUniqueId());
        if (wait == null || wait.until() < System.currentTimeMillis()) {
            return;
        }
        event.setCancelled(true);
        String text = event.getMessage().trim();
        Player player = event.getPlayer();
        if (text.equalsIgnoreCase("cancel") || text.equalsIgnoreCase("отмена") || text.equals("-") && !wait.dash()) {
            this.plugin.lang().send(player, "confirm-cancelled");
            return;
        }
        this.plugin.tasks().player(player, () -> wait.action().accept(text));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.waiting.remove(event.getPlayer().getUniqueId());
    }
}

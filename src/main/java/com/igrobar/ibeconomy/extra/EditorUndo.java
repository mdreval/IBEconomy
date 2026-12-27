package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * 1.5.6: «Вернуть»: последние действия админа с голограммами, торговцами, статуями, кейсами и шахтами — и мышкой, и командами.
 * У каждого админа свой список, хранится до перезапуска сервера.
 * 1.5.6: undo: an admin's last actions with holograms, traders, statues, cases and mines — by mouse and by commands.
 * Every admin has an own list, kept until the server restarts.
 */
final class EditorUndo {
    /** Одно действие; back возвращает всё как было и даёт имя (null — не вышло). / One action; back puts it back and gives the name (null — failed). */
    record Step(long at, String what, String kind, String name, Supplier<String> back) {
    }

    private static final int LIMIT = 30;
    private final IBEconomy plugin;
    private final Map<UUID, Deque<Step>> steps = new ConcurrentHashMap<>();

    EditorUndo(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** what: delete, move, edit, create; kind: holo, trader, statue, case, mine. */
    void push(CommandSender who, String what, String kind, String name, Supplier<String> back) {
        if (!(who instanceof Player player)) {
            return;
        }
        Deque<Step> list = this.steps.computeIfAbsent(player.getUniqueId(), key -> new ArrayDeque<>());
        synchronized (list) {
            list.push(new Step(System.currentTimeMillis(), what, kind, name, back));
            while (list.size() > LIMIT) {
                list.removeLast();
            }
        }
        if (what.equals("delete")) {
            // кнопка в чате: удалили случайно — вернуть одним кликом / a chat button: deleted by accident — one click brings it back
            TextComponent button = new TextComponent(TextComponent.fromLegacyText(this.plugin.lang().get(player, "undo-chat", "%what%", this.title(player, list.peek()))));
            button.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/ibe editor undo"));
            button.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new net.md_5.bungee.api.chat.hover.content.Text(
                    this.plugin.lang().get(player, "undo-chat-hover"))));
            player.spigot().sendMessage(button);
        }
    }

    /** Последние действия, новые первыми. / The last actions, newest first. */
    List<Step> last(Player player) {
        Deque<Step> list = this.steps.get(player.getUniqueId());
        if (list == null) {
            return List.of();
        }
        synchronized (list) {
            return new ArrayList<>(list);
        }
    }

    /** «Удаление: голограмма top-1». / "Deleted: hologram top-1". */
    String title(Player player, Step step) {
        return this.plugin.lang().get(player, "undo-what-" + step.what(), "%name%", this.plugin.lang().get(player, "undo-kind-" + step.kind()) + " " + step.name());
    }

    void undo(Player player) {
        Deque<Step> list = this.steps.get(player.getUniqueId());
        Step step = null;
        if (list != null) {
            synchronized (list) {
                step = list.poll();
            }
        }
        if (step == null) {
            this.plugin.lang().send(player, "undo-nothing");
            return;
        }
        String title = this.title(player, step);
        String name = step.back().get();
        if (name == null) {
            this.plugin.lang().send(player, "undo-failed", "%what%", title);
            return;
        }
        this.plugin.audit(player.getName() + " undid: " + step.what() + " " + step.kind() + " " + step.name());
        this.plugin.lang().send(player, name.equalsIgnoreCase(step.name()) ? "undo-done" : "undo-done-as", "%what%", title, "%name%", name);
    }
}

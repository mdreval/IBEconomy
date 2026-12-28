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
    /**
     * Одно действие; back возвращает всё как было и даёт имя (null — не вышло). now запоминает, как сейчас, и даёт такой же возврат — из него
     * получается «вперёд»; null — вперёд нельзя.
     * One action; back puts it back and gives the name (null — failed). now remembers the present state and gives a way back to it — that is how
     * "forward" is made; null — no way forward.
     */
    record Step(long at, String what, String kind, String name, Supplier<String> back, Supplier<Supplier<String>> now) {
    }

    private static final int LIMIT = 30;
    private final IBEconomy plugin;
    private final Map<UUID, Deque<Step>> steps = new ConcurrentHashMap<>();
    /** Отменённое: «вперёд» делает его снова; новое действие список очищает. / What was undone: "forward" does it again; a new action clears the list. */
    private final Map<UUID, Deque<Step>> undone = new ConcurrentHashMap<>();

    EditorUndo(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** what: delete, move, edit, create; kind: holo, trader, statue, case, mine. */
    void push(CommandSender who, String what, String kind, String name, Supplier<String> back) {
        this.push(who, what, kind, name, back, null);
    }

    /** Два состояния: туда и обратно одними и теми же действиями. / Two states: there and back by the same two actions. */
    static Supplier<Supplier<String>> flip(Supplier<String> back, Supplier<String> forward) {
        boolean[] gone = {false};
        return () -> (gone[0] = !gone[0]) ? forward : back;
    }

    void push(CommandSender who, String what, String kind, String name, Supplier<String> back, Supplier<Supplier<String>> now) {
        if (!(who instanceof Player player)) {
            return;
        }
        Deque<Step> list = this.steps.computeIfAbsent(player.getUniqueId(), key -> new ArrayDeque<>());
        this.undone.remove(player.getUniqueId());
        put(list, new Step(System.currentTimeMillis(), what, kind, name, back, now));
        if (what.equals("delete")) {
            // кнопка в чате: удалили случайно — вернуть одним кликом / a chat button: deleted by accident — one click brings it back
            TextComponent button = new TextComponent(TextComponent.fromLegacyText(this.plugin.lang().get(player, "undo-chat", "%what%", this.title(player, list.peek()))));
            button.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/ibe editor undo"));
            button.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new net.md_5.bungee.api.chat.hover.content.Text(
                    this.plugin.lang().get(player, "undo-chat-hover"))));
            player.spigot().sendMessage(button);
        }
    }

    private static void put(Deque<Step> list, Step step) {
        synchronized (list) {
            list.push(step);
            while (list.size() > LIMIT) {
                list.removeLast();
            }
        }
    }

    private static List<Step> copy(Deque<Step> list) {
        if (list == null) {
            return List.of();
        }
        synchronized (list) {
            return new ArrayList<>(list);
        }
    }

    /** Последние действия, новые первыми. / The last actions, newest first. */
    List<Step> last(Player player) {
        return copy(this.steps.get(player.getUniqueId()));
    }

    /** Что можно сделать снова. / What can be done again. */
    List<Step> next(Player player) {
        return copy(this.undone.get(player.getUniqueId()));
    }

    /** «Удаление: голограмма top-1». / "Deleted: hologram top-1". */
    String title(Player player, Step step) {
        return this.plugin.lang().get(player, "undo-what-" + step.what(), "%name%", this.plugin.lang().get(player, "undo-kind-" + step.kind()) + " " + step.name());
    }

    void undo(Player player) {
        this.turn(player, true);
    }

    void redo(Player player) {
        this.turn(player, false);
    }

    private void turn(Player player, boolean undo) {
        Map<UUID, Deque<Step>> from = undo ? this.steps : this.undone;
        Map<UUID, Deque<Step>> to = undo ? this.undone : this.steps;
        Deque<Step> list = from.get(player.getUniqueId());
        Step step = null;
        if (list != null) {
            synchronized (list) {
                step = list.poll();
            }
        }
        if (step == null) {
            this.plugin.lang().send(player, undo ? "undo-nothing" : "redo-nothing");
            return;
        }
        String title = this.title(player, step);
        Supplier<String> other = step.now() == null ? null : step.now().get();
        String name = step.back().get();
        if (name == null) {
            this.undone.remove(player.getUniqueId()); // порядок нарушен — вперёд больше нельзя / the order is broken — no way forward any more
            this.plugin.lang().send(player, undo ? "undo-failed" : "redo-failed", "%what%", title);
            return;
        }
        boolean same = name.equalsIgnoreCase(step.name());
        if (other != null && same) {
            put(to.computeIfAbsent(player.getUniqueId(), key -> new ArrayDeque<>()), new Step(step.at(), step.what(), step.kind(), step.name(), other, step.now()));
        } else if (undo) {
            this.undone.remove(player.getUniqueId());
        }
        this.plugin.audit(player.getName() + (undo ? " undid: " : " redid: ") + step.what() + " " + step.kind() + " " + step.name());
        this.plugin.lang().send(player, !undo ? "redo-done" : same ? "undo-done" : "undo-done-as", "%what%", title, "%name%", name);
    }
}

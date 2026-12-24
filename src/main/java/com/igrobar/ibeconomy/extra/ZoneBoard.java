package com.igrobar.ibeconomy.extra;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

/**
 * 1.5.4: табло справа для одного игрока. TAB и похожие плагины видят чужое табло, прячут своё и возвращают его, когда наше закрылось.
 * 1.5.4: a sidebar for one player. TAB and the like notice another plugin's sidebar, hide theirs and bring it back when ours closes.
 */
final class ZoneBoard {
    /** Folia: табло не поддерживается, больше не пробуем. / Folia has no sidebars; don't try again. */
    private static volatile boolean unsupported;

    private final Scoreboard board;
    private final Scoreboard before;
    private final Objective objective;
    private String title = "";
    private List<String> lines = List.of();

    private ZoneBoard(Scoreboard board, Scoreboard before, Objective objective) {
        this.board = board;
        this.before = before;
        this.objective = objective;
    }

    /** null — на этом ядре табло нет (Folia). / null — no sidebar on this server (Folia). */
    @SuppressWarnings("deprecation")
    static ZoneBoard open(Player player) {
        if (unsupported) {
            return null;
        }
        try {
            Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
            Objective objective = board.registerNewObjective("ibzone", "dummy", " ");
            objective.setDisplaySlot(DisplaySlot.SIDEBAR);
            try {
                Numbers.hide(objective); // без красных цифр (Paper 1.20.4+) / no red numbers
            } catch (Throwable ignored) {
                // старое ядро — цифры видны / an old server shows the numbers
            }
            ZoneBoard zone = new ZoneBoard(board, player.getScoreboard(), objective);
            player.setScoreboard(board);
            return zone;
        } catch (Throwable none) {
            unsupported = true;
            return null;
        }
    }

    @SuppressWarnings("deprecation")
    void show(Player player, String title, List<String> next) {
        if (player.getScoreboard() != this.board) {
            return; // другой плагин поставил своё табло — не спорим / another plugin set its own — no fighting
        }
        if (!title.equals(this.title)) {
            this.objective.setDisplayName(title);
            this.title = title;
        }
        for (int i = 0; i < Math.max(next.size(), this.lines.size()); i++) {
            String entry = "§" + Integer.toHexString(i) + "§r";
            Team team = this.board.getTeam("l" + i);
            if (i >= next.size()) {
                this.board.resetScores(entry);
                continue;
            }
            if (team == null) {
                team = this.board.registerNewTeam("l" + i);
                team.addEntry(entry);
            }
            if (i >= this.lines.size() || !this.lines.get(i).equals(next.get(i))) {
                team.setPrefix(next.get(i));
            }
            if (i >= this.lines.size() || next.size() != this.lines.size()) {
                this.objective.getScore(entry).setScore(next.size() - i);
            }
        }
        this.lines = new ArrayList<>(next);
    }

    void close(Player player) {
        try {
            this.objective.unregister();
            if (player.isOnline() && player.getScoreboard() == this.board) {
                player.setScoreboard(this.before);
            }
        } catch (RuntimeException ignored) {
            // табло уже закрыто / already closed
        }
    }

    /** Отдельный класс: на старом ядре этих типов нет. / A class of its own: an old server has no such types. */
    private static final class Numbers {
        static void hide(Objective objective) {
            objective.numberFormat(io.papermc.paper.scoreboard.numbers.NumberFormat.blank());
        }
    }
}

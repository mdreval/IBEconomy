package com.igrobar.ibeconomy.extra;

import java.util.List;
import org.bukkit.command.CommandSender;

/** 1.6.0: событие, которое идёт на PvP-аренах: босс, сундук смерти. / An event held in PvP arenas: the boss, the death chest. */
interface ArenaEvent {
    String EVERY = "all";

    /** Все включённые PvP-арены. / All the PvP arenas that are on. */
    List<Arenas.Arena> all();

    /** Идёт сейчас на этой арене. / On in this arena now. */
    boolean inArena(String arena);

    void admin(CommandSender sender, List<Arenas.Arena> where, boolean start, String what);

    List<String> ids();
}

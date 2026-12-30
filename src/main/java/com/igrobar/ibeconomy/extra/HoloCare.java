package com.igrobar.ibeconomy.extra;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;

/**
 * 1.6.0: надписи не пропадают. Бывает, что сущность на сервере есть, а игроку рядом она не отправлена (телепорт, выгрузка чанка, гибридные ядра):
 * тогда она убирается и создаётся снова. А если место надписи занято блоком, она видна сквозь него.
 * 1.6.0: labels don't vanish. Sometimes the entity is on the server but was never sent to a player nearby (a teleport, a chunk unload, hybrid cores):
 * then it is removed and made again. And when a block stands where the label is, the label is seen through it.
 */
final class HoloCare {
    private static final double NEAR = 24;
    private static final long WAIT = 4000L;
    private static final long REST = 600000L;

    /** Когда заметили и сколько раз уже чинили. / When it was noticed and how many times it was already repaired. */
    private static final class Miss {
        long since;
        int checks;
        int repaired;
        long last;
    }

    private static final Map<String, Miss> MISSES = new ConcurrentHashMap<>();

    private HoloCare() {
    }

    /** Вызывать раз в секунду в потоке места. true — сущность убрана, её надо создать снова. / Call once a second on the location's thread. true — removed, make it again. */
    static boolean heal(Entity entity, String key) {
        try {
            if (entity == null || !entity.isValid()) {
                return false;
            }
            if (!unseen(entity)) {
                Miss miss = MISSES.get(key);
                if (miss != null) {
                    miss.since = 0;
                    if (miss.repaired == 0) {
                        MISSES.remove(key);
                    }
                }
                return false;
            }
            long now = System.currentTimeMillis();
            Miss miss = MISSES.computeIfAbsent(key, id -> new Miss());
            if (miss.since == 0) {
                miss.since = now;
                miss.checks = 0;
            }
            if (now - miss.last > REST) {
                miss.repaired = 0;
            }
            // три раза не помогло — дело не в этом, не мигаем / three times didn't help — the reason is another, no blinking
            if (++miss.checks < 4 || now - miss.since < WAIT || miss.repaired >= 3) {
                return false;
            }
            miss.repaired++;
            miss.last = now;
            miss.since = 0;
            entity.remove();
            return true;
        } catch (RuntimeException | LinkageError exception) {
            return false; // ядро не знает, кому сущность отправлена / the core can't tell whom the entity was sent to
        }
    }

    private static boolean unseen(Entity entity) {
        Location at = entity.getLocation();
        if (at == null || at.getWorld() == null) {
            return false;
        }
        Set<Player> sent = null;
        for (Player player : at.getWorld().getPlayers()) {
            Location eyes = player.getLocation();
            if (player.isDead() || !at.getWorld().equals(eyes.getWorld()) || eyes.distanceSquared(at) > NEAR * NEAR || !player.canSee(entity)) {
                continue;
            }
            if (sent == null) {
                sent = entity.getTrackedBy();
                if (sent == null) {
                    return false;
                }
            }
            if (sent.stream().noneMatch(one -> one.getUniqueId().equals(player.getUniqueId()))) {
                return true;
            }
        }
        return false;
    }

    /** Надпись внутри блока (низкий потолок, навес) видна сквозь него. / A label inside a block (a low ceiling, a canopy) is seen through it. */
    static void uncover(TextDisplay label) {
        try {
            Location at = label.getLocation();
            boolean covered = false;
            for (double up : new double[] {0.1, 0.6, 1.0}) {
                covered |= at.clone().add(0, up, 0).getBlock().getType().isOccluding();
            }
            if (label.isSeeThrough() != covered) {
                label.setSeeThrough(covered);
            }
        } catch (RuntimeException | LinkageError exception) {
            // старое ядро / an old core
        }
    }
}

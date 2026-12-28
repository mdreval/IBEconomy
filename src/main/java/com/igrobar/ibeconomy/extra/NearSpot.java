package com.igrobar.ibeconomy.extra;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;

/**
 * 1.5.7: где встать рядом с блоком, даже если он под землёй или в стене. Сначала — место, куда от блока можно дойти по воздуху
 * (та же комната), потом — любое место внутри своей зоны, потом — поверхность над ней.
 * 1.5.7: where to stand near a block, even when it is underground or in a wall. First a spot reachable from the block through the air
 * (the same room), then any spot inside its own zone, then the surface above it.
 */
final class NearSpot {
    /** Как далеко искать. / How far to look. */
    private static final int REACH = 6;
    private static final int ZONE = 12;
    private static final int[][] SIDES = {{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {0, 1, 0}, {0, -1, 0}};

    private final World world;
    private final int x;
    private final int y;
    private final int z;
    /** Внутри своей зоны. / Inside its own zone. */
    private final Predicate<Location> own;
    /** Здесь нельзя: чужая зона. / Not here: someone else's zone. */
    private final Predicate<Location> foreign;
    private int[] best;
    private int cost;

    private NearSpot(World world, int x, int y, int z, Predicate<Location> own, Predicate<Location> foreign) {
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
        this.own = own;
        this.foreign = foreign;
    }

    /** Место лицом к блоку или null: встать негде. / A spot facing the block, or null: nowhere to stand. */
    static Location find(World world, int x, int y, int z, Predicate<Location> own, Predicate<Location> foreign) {
        NearSpot near = new NearSpot(world, x, y, z, own, foreign);
        near.room();
        if (near.best == null) {
            near.zone();
        }
        if (near.best == null) {
            near.surface();
        }
        return near.best == null ? null : near.result();
    }

    /** Та же комната: идём от блока по воздуху; через двери — только внутри своей зоны. / The same room: through the air; doors only inside the own zone. */
    private void room() {
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0, 0});
        seen.add(key(0, 0, 0));
        while (!queue.isEmpty()) {
            int[] at = queue.poll();
            for (int[] side : SIDES) {
                int dx = at[0] + side[0];
                int dy = at[1] + side[1];
                int dz = at[2] + side[2];
                if (Math.abs(dx) > REACH || Math.abs(dy) > REACH || Math.abs(dz) > REACH || !this.inWorld(this.y + dy) || !seen.add(key(dx, dy, dz))) {
                    continue;
                }
                Block block = this.world.getBlockAt(this.x + dx, this.y + dy, this.z + dz);
                if (!open(block) && !(door(block) && this.own.test(block.getLocation()))) {
                    continue;
                }
                queue.add(new int[] {dx, dy, dz});
                this.offer(dx, dy, dz);
            }
        }
    }

    /** Блок замурован: ближайшее место внутри своей зоны. / The block is walled in: the nearest spot inside the own zone. */
    private void zone() {
        for (int dx = -ZONE; dx <= ZONE; dx++) {
            for (int dz = -ZONE; dz <= ZONE; dz++) {
                for (int dy = -ZONE; dy <= ZONE; dy++) {
                    if (this.inWorld(this.y + dy) && this.own.test(new Location(this.world, this.x + dx, this.y + dy, this.z + dz))) {
                        this.offer(dx, dy, dz);
                    }
                }
            }
        }
    }

    /** Поверхность над блоком; в Незере сверху крыша из бедрока — туда нельзя. / The surface above; in the Nether that is the bedrock roof — never. */
    private void surface() {
        if (this.world.getEnvironment() == World.Environment.NETHER) {
            return;
        }
        for (int far = 0; far <= REACH && this.best == null; far++) {
            for (int dx = -far; dx <= far; dx++) {
                for (int dz = -far; dz <= far; dz++) {
                    if (Math.max(Math.abs(dx), Math.abs(dz)) == far) {
                        this.offer(dx, this.world.getHighestBlockYAt(this.x + dx, this.z + dz) + 1 - this.y, dz);
                    }
                }
            }
        }
        int top = this.world.getHighestBlockYAt(this.x, this.z);
        if (this.best == null && this.inWorld(top + 1) && this.world.getBlockAt(this.x, top, this.z).getType() == org.bukkit.Material.WATER) {
            this.best = new int[] {0, top + 1 - this.y, 0}; // посреди воды — на воду / in the middle of water — onto the water
        }
    }

    private void offer(int dx, int dy, int dz) {
        int flat = Math.max(Math.abs(dx), Math.abs(dz));
        // лучше всего в 2 блоках сбоку, на той же высоте; на самом блоке — если больше негде
        // best is 2 blocks to the side at the same height; on top of the block itself only when there is nothing else
        int price = dx * dx + dz * dz + 2 * dy * dy + (flat == 0 ? 400 : flat == 1 ? 4 : 0);
        if (this.best != null && price >= this.cost || !Actions.standable(this.world, this.x + dx, this.y + dy, this.z + dz)) {
            return;
        }
        Location at = new Location(this.world, this.x + dx, this.y + dy, this.z + dz);
        if (!this.own.test(at)) {
            price += 60;
            if (this.best != null && price >= this.cost || this.foreign.test(at)) {
                return;
            }
        }
        this.best = new int[] {dx, dy, dz};
        this.cost = price;
    }

    private Location result() {
        Location at = new Location(this.world, this.x + this.best[0] + 0.5, this.y + this.best[1], this.z + this.best[2] + 0.5);
        if (this.best[0] != 0 || this.best[2] != 0) {
            at.setYaw((float) Math.toDegrees(Math.atan2(this.best[0], -this.best[2])));
        }
        at.setPitch(10f);
        return at;
    }

    private boolean inWorld(int height) {
        return height > this.world.getMinHeight() && height < this.world.getMaxHeight() - 1;
    }

    private static boolean open(Block block) {
        return block.isPassable() && !block.isLiquid();
    }

    private static boolean door(Block block) {
        String name = block.getType().name();
        return name.endsWith("DOOR") || name.endsWith("FENCE_GATE");
    }

    private static long key(int dx, int dy, int dz) {
        return (dx + 64L) << 16 | (dy + 64L) << 8 | dz + 64L;
    }
}

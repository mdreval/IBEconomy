package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Player;

/**
 * 1.5.7: блоки места до того, как там встала шахта: «Вернуть как было» ставит их обратно, сундуки — с вещами. По чанкам (Folia тоже).
 * 1.5.7: the blocks of a place before a mine appeared there: undo puts them back, chests — with their items. Chunk by chunk (Folia too).
 */
final class BlockShot {
    private final IBEconomy plugin;
    private final World world;
    private final int[] min;
    private final int[] max;
    /** Номер в палитре с 1; 0 — не трогать. / A palette index from 1; 0 — leave alone. */
    private final Map<BlockData, Integer> palette = new LinkedHashMap<>();
    private final ConcurrentLinkedQueue<BlockState> tiles = new ConcurrentLinkedQueue<>();
    private char[] blocks;
    private volatile byte[] packed;
    private boolean ready;
    private boolean cancelled;

    BlockShot(IBEconomy plugin, World world, int[] min, int[] max) {
        this.plugin = plugin;
        this.world = world;
        this.min = min;
        this.max = max;
    }

    private int index(int x, int y, int z) {
        return ((x - this.min[0]) * (this.max[2] - this.min[2] + 1) + z - this.min[2]) * (this.max[1] - this.min[1] + 1) + y - this.min[1];
    }

    private void chunks(java.util.function.Consumer<List<int[]>> work, Runnable last) {
        Map<Long, List<int[]>> chunks = new HashMap<>();
        for (int x = this.min[0]; x <= this.max[0]; x++) {
            for (int z = this.min[2]; z <= this.max[2]; z++) {
                chunks.computeIfAbsent(((long) (x >> 4) << 32) ^ ((z >> 4) & 0xffffffffL), key -> new ArrayList<>()).add(new int[] {x, z});
            }
        }
        AtomicInteger left = new AtomicInteger(chunks.size());
        for (List<int[]> columns : chunks.values()) {
            this.plugin.tasks().location(new Location(this.world, columns.get(0)[0], this.min[1], columns.get(0)[1]), () -> {
                try {
                    work.accept(columns);
                } finally {
                    if (left.decrementAndGet() == 0) {
                        last.run();
                    }
                }
            });
        }
    }

    /** Запомнить блоки, потом then: до этого на месте ничего менять нельзя. / Remember the blocks, then run then: nothing may change there before that. */
    void take(Runnable then) {
        this.blocks = new char[(this.max[0] - this.min[0] + 1) * (this.max[1] - this.min[1] + 1) * (this.max[2] - this.min[2] + 1)];
        this.chunks(columns -> {
            for (BlockState tile : this.world.getChunkAt(columns.get(0)[0] >> 4, columns.get(0)[1] >> 4).getTileEntities()) {
                if (tile.getX() >= this.min[0] && tile.getX() <= this.max[0] && tile.getY() >= this.min[1] && tile.getY() <= this.max[1] && tile.getZ() >= this.min[2] && tile.getZ() <= this.max[2]) {
                    this.tiles.add(tile); // сундук с вещами, табличка с текстом / a chest with items, a sign with a text
                }
            }
            for (int[] column : columns) {
                for (int y = this.min[1]; y <= this.max[1]; y++) {
                    Block block = this.world.getBlockAt(column[0], y, column[1]);
                    BlockData data = block.getBlockData();
                    int index;
                    synchronized (this.palette) {
                        index = this.palette.computeIfAbsent(data, key -> this.palette.size() + 1);
                    }
                    this.blocks[this.index(column[0], y, column[1])] = index > Character.MAX_VALUE ? 0 : (char) index;
                }
            }
        }, () -> {
            synchronized (this) {
                this.ready = true;
                if (this.cancelled) {
                    return; // отменили раньше, чем шахта встала / undone before the mine appeared
                }
            }
            then.run();
            this.plugin.tasks().async(this::pack);
        });
    }

    /** Миллион блоков занимает два мегабайта, сжатый — считаные килобайты. / A million blocks takes two megabytes, packed — a few kilobytes. */
    private void pack() {
        char[] all = this.blocks;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (GZIPOutputStream out = new GZIPOutputStream(bytes, 8192)) {
            byte[] raw = new byte[all.length * 2];
            for (int i = 0; i < all.length; i++) {
                raw[i * 2] = (byte) (all[i] >> 8);
                raw[i * 2 + 1] = (byte) all[i];
            }
            out.write(raw);
        } catch (IOException impossible) {
            return;
        }
        this.packed = bytes.toByteArray();
        this.blocks = null;
    }

    private char[] unpack() {
        char[] all = this.blocks;
        if (all != null) {
            return all;
        }
        try (GZIPInputStream in = new GZIPInputStream(new ByteArrayInputStream(this.packed))) {
            byte[] raw = in.readAllBytes();
            all = new char[raw.length / 2];
            for (int i = 0; i < all.length; i++) {
                all[i] = (char) ((raw[i * 2] & 0xFF) << 8 | raw[i * 2 + 1] & 0xFF);
            }
            return all;
        } catch (IOException impossible) {
            return new char[0];
        }
    }

    /** Поставить всё, как было. / Put everything back as it was. */
    void restore() {
        synchronized (this) {
            this.cancelled = true;
            if (!this.ready) {
                return;
            }
        }
        char[] all = this.unpack();
        if (all.length == 0) {
            return;
        }
        BlockData[] datas = this.palette.keySet().toArray(new BlockData[0]);
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.plugin.tasks().player(player, () -> this.lift(player, all, datas));
        }
        this.chunks(columns -> {
            for (int[] column : columns) {
                for (int y = this.min[1]; y <= this.max[1]; y++) {
                    int index = all[this.index(column[0], y, column[1])];
                    Block block = this.world.getBlockAt(column[0], y, column[1]);
                    if (index > 0 && !block.getBlockData().equals(datas[index - 1])) {
                        block.setBlockData(datas[index - 1], false);
                    }
                }
            }
            for (BlockState tile : this.tiles) {
                if (tile.getX() >> 4 == columns.get(0)[0] >> 4 && tile.getZ() >> 4 == columns.get(0)[1] >> 4) {
                    tile.update(true, false);
                }
            }
        }, () -> { });
    }

    private boolean solid(int x, int y, int z, char[] all, BlockData[] datas) {
        if (y < this.min[1] || y > this.max[1]) {
            return this.world.getBlockAt(x, y, z).getType().isSolid();
        }
        int index = all[this.index(x, y, z)];
        return index > 0 && datas[index - 1].getMaterial().isSolid();
    }

    /** Кто стоит в шахте там, где снова будет камень, поднимается до первого свободного места. / Whoever stands where stone comes back is lifted to the first free place. */
    private void lift(Player player, char[] all, BlockData[] datas) {
        Location at = player.getLocation();
        int x = at.getBlockX();
        int z = at.getBlockZ();
        int y = at.getBlockY();
        if (at.getWorld() != this.world || x < this.min[0] || x > this.max[0] || z < this.min[2] || z > this.max[2] || y + 1 < this.min[1] || y > this.max[1]) {
            return;
        }
        int to = y;
        while (to < this.world.getMaxHeight() && (this.solid(x, to, z, all, datas) || this.solid(x, to + 1, z, all, datas))) {
            to++;
        }
        if (to != y) {
            at.setY(to);
            player.teleport(at);
        }
    }
}

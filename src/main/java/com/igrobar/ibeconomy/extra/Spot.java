package com.igrobar.ibeconomy.extra;

import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

/**
 * 1.6.0: места на карте: запись «мир;x;y;z;yaw;pitch» и поиск случайного безопасного места на земле.
 * 1.6.0: places on a map: the record "world;x;y;z;yaw;pitch" and a search for a random safe place on the ground.
 */
final class Spot {
    private Spot() {
    }

    static String write(Location at) {
        return String.format(Locale.ROOT, "%s;%.2f;%.2f;%.2f;%.1f;%.1f", at.getWorld().getName(), at.getX(), at.getY(), at.getZ(), at.getYaw(), at.getPitch());
    }

    static Location read(String text) {
        String[] parts = text == null ? new String[0] : text.split(";");
        World world = parts.length < 4 ? null : Bukkit.getWorld(parts[0].trim());
        if (world == null) {
            return null;
        }
        try {
            return new Location(world, Double.parseDouble(parts[1]), Double.parseDouble(parts[2]), Double.parseDouble(parts[3]),
                    parts.length > 4 ? Float.parseFloat(parts[4]) : 0, parts.length > 5 ? Float.parseFloat(parts[5]) : 0);
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    /** Места, чей мир загружен. / The places whose world is loaded. */
    static List<Location> read(List<String> lines) {
        return lines.stream().map(Spot::read).filter(java.util.Objects::nonNull).toList();
    }

    static <T> T any(List<T> list) {
        return list.isEmpty() ? null : list.get(ThreadLocalRandom.current().nextInt(list.size()));
    }

    /** На Folia — teleportAsync, иначе обычный. / teleportAsync on Folia, a plain one elsewhere. */
    static void teleport(Player player, Location place) {
        if (com.igrobar.ibeconomy.platform.Tasks.isFolia()) {
            player.teleportAsync(place);
        } else {
            player.teleport(place);
        }
    }

    static String words(Location at) {
        return at.getBlockX() + " " + at.getBlockY() + " " + at.getBlockZ();
    }

    /** Точка кольца min…max вокруг центра. / A point of the ring min…max around a centre. */
    static Location ring(World world, double x, double z, double min, double max) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double angle = random.nextDouble(Math.PI * 2);
        double far = Math.sqrt(random.nextDouble() * (max * max - min * min) + min * min);
        return new Location(world, Math.floor(x + Math.cos(angle) * far) + 0.5, 0, Math.floor(z + Math.sin(angle) * far) + 0.5);
    }

    /**
     * Земля под открытым небом в этой точке: не вода, не лава, не листва, два блока воздуха над ней. null — не подходит. Вызывать в потоке места.
     * The ground under the open sky at this point: no water, lava or leaves, two blocks of air above. null — unfit. Call on the location's thread.
     */
    static Location ground(Location at) {
        World world = at.getWorld();
        if (world.getEnvironment() == World.Environment.NETHER) { // у Ада потолок: ищем пол снизу вверх / the nether has a roof: look for a floor from below
            for (int y = 32; y < 118; y++) {
                Location place = stands(world.getBlockAt(at.getBlockX(), y, at.getBlockZ()));
                if (place != null) {
                    return place;
                }
            }
            return null;
        }
        return stands(world.getHighestBlockAt(at.getBlockX(), at.getBlockZ()));
    }

    /**
     * Безопасное место примерно в 10 блоках: на той же высоте, под крышей или под открытым небом. null — вокруг вода или пустота.
     * A safe place about 10 blocks away: at the same height, under a roof or the open sky. null — water or void all around.
     */
    static Location beside(Location to) {
        Location spare = null;
        double turn = ThreadLocalRandom.current().nextDouble(Math.PI * 2);
        for (int far : new int[]{10, 9, 11, 8, 12, 7, 14, 6, 17, 5}) {
            for (int i = 0; i < 16; i++) {
                double angle = turn + Math.PI * i / 8;
                Location at = new Location(to.getWorld(), Math.floor(to.getX() + Math.cos(angle) * far) + 0.5, to.getBlockY(), Math.floor(to.getZ() + Math.sin(angle) * far) + 0.5);
                if (to.getWorld().getWorldBorder() != null && !to.getWorld().getWorldBorder().isInside(at)) {
                    continue;
                }
                Location top = ground(at);
                if (top != null && Math.abs(top.getY() - to.getY()) <= 4) {
                    return top;
                }
                for (int y = 0; y <= 6; y++) { // 0, 1, -1, 2, -2…: пол того же этажа / the floor of the same storey
                    Location floor = stands(to.getWorld().getBlockAt(at.getBlockX(), to.getBlockY() - 1 + (y % 2 == 0 ? -y / 2 : (y + 1) / 2), at.getBlockZ()));
                    if (floor != null) {
                        return floor;
                    }
                }
                spare = spare == null ? top : spare;
            }
        }
        return spare;
    }

    private static Location stands(Block floor) {
        Material type = floor.getType();
        String name = type.name();
        if (floor.isPassable() || floor.isLiquid() || name.endsWith("LEAVES") || name.equals("CACTUS") || name.equals("MAGMA_BLOCK") || name.contains("CAMPFIRE") || name.equals("BEDROCK") || name.equals("BARRIER")
                || floor.getY() <= floor.getWorld().getMinHeight()) {
            return null;
        }
        for (int i = 1; i <= 2; i++) {
            Block air = floor.getRelative(0, i, 0);
            if (!air.isPassable() || air.isLiquid() || air.getType() == Material.FIRE || air.getType().name().equals("POWDER_SNOW")) {
                return null;
            }
        }
        return floor.getLocation().add(0.5, 1, 0.5);
    }
}

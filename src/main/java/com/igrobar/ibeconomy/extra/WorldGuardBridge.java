package com.igrobar.ibeconomy.extra;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

/**
 * Доступ к регионам WorldGuard 7 без жёсткой зависимости (через отражение): плагин работает и без WorldGuard.
 * Access to WorldGuard 7 regions without a hard dependency (reflection): the plugin also works without WorldGuard.
 */
public final class WorldGuardBridge {
    /** Регион: id, мир, углы. / A region: id, world, corners. */
    public record Region(String id, String world, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
        public int centerX() {
            return (this.minX + this.maxX) / 2;
        }

        public int centerZ() {
            return (this.minZ + this.maxZ) / 2;
        }
    }

    private WorldGuardBridge() {
    }

    /** Установлен и включён ли WorldGuard. / Whether WorldGuard is installed and enabled. */
    public static boolean available() {
        return Bukkit.getPluginManager().isPluginEnabled("WorldGuard");
    }

    private static ClassLoader loader() {
        var plugin = Bukkit.getPluginManager().getPlugin("WorldGuard");
        return plugin == null ? WorldGuardBridge.class.getClassLoader() : plugin.getClass().getClassLoader();
    }

    private static Class<?> type(String name) throws ClassNotFoundException {
        return Class.forName(name, true, loader());
    }

    private static Object manager(World world) throws ReflectiveOperationException {
        Class<?> worldGuard = type("com.sk89q.worldguard.WorldGuard");
        Object instance = worldGuard.getMethod("getInstance").invoke(null);
        Object platform = instance.getClass().getMethod("getPlatform").invoke(instance);
        Object container = platform.getClass().getMethod("getRegionContainer").invoke(platform);
        Class<?> adapter = type("com.sk89q.worldedit.bukkit.BukkitAdapter");
        Object weWorld = adapter.getMethod("adapt", World.class).invoke(null, world);
        Method get = null;
        for (Method method : container.getClass().getMethods()) {
            if (method.getName().equals("get") && method.getParameterCount() == 1) {
                get = method;
                break;
            }
        }
        return get == null ? null : get.invoke(container, weWorld);
    }

    private static Object region(World world, String id) throws ReflectiveOperationException {
        Object manager = manager(world);
        return manager == null ? null : manager.getClass().getMethod("getRegion", String.class).invoke(manager, id);
    }

    private static int coord(Object vector, String axis) throws ReflectiveOperationException {
        for (String name : new String[] {axis, "get" + Character.toUpperCase(axis.charAt(0)), "getBlock" + Character.toUpperCase(axis.charAt(0))}) {
            try {
                Object value = vector.getClass().getMethod(name).invoke(vector);
                return ((Number) value).intValue();
            } catch (NoSuchMethodException ignored) {
                // другая версия WorldEdit / another WorldEdit version
            }
        }
        throw new NoSuchMethodException(axis);
    }

    /** Регион по id в мире или null. / A region by id in a world, or null. */
    public static Region find(String worldName, String id) {
        World world = Bukkit.getWorld(worldName);
        if (world == null || !available()) {
            return null;
        }
        try {
            Object region = region(world, id);
            if (region == null) {
                return null;
            }
            Object min = region.getClass().getMethod("getMinimumPoint").invoke(region);
            Object max = region.getClass().getMethod("getMaximumPoint").invoke(region);
            String realId = (String) region.getClass().getMethod("getId").invoke(region);
            return new Region(realId, world.getName(), coord(min, "x"), coord(min, "y"), coord(min, "z"), coord(max, "x"), coord(max, "y"), coord(max, "z"));
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return null;
        }
    }

    /** Id регионов в точке. / Region ids at a location. */
    public static List<String> at(Location location) {
        List<String> ids = new ArrayList<>();
        if (location.getWorld() == null || !available()) {
            return ids;
        }
        try {
            Object manager = manager(location.getWorld());
            if (manager == null) {
                return ids;
            }
            Class<?> adapter = type("com.sk89q.worldedit.bukkit.BukkitAdapter");
            Object vector = adapter.getMethod("asBlockVector", Location.class).invoke(null, location);
            Method applicable = null;
            for (Method method : manager.getClass().getMethods()) {
                if (method.getName().equals("getApplicableRegions") && method.getParameterCount() == 1
                        && method.getParameterTypes()[0].isInstance(vector)) {
                    applicable = method;
                    break;
                }
            }
            if (applicable == null) {
                return ids;
            }
            Object set = applicable.invoke(manager, vector);
            for (Object region : (Iterable<?>) set) {
                ids.add((String) region.getClass().getMethod("getId").invoke(region));
            }
        } catch (ReflectiveOperationException | RuntimeException | LinkageError ignored) {
            // нет WorldGuard / no WorldGuard
        }
        return ids;
    }

    /** Владельцы региона. / Region owners. */
    @SuppressWarnings("unchecked")
    public static Set<UUID> owners(String worldName, String id) {
        World world = Bukkit.getWorld(worldName);
        if (world == null || !available()) {
            return Set.of();
        }
        try {
            Object region = region(world, id);
            if (region == null) {
                return Set.of();
            }
            Object owners = region.getClass().getMethod("getOwners").invoke(region);
            return Set.copyOf((Collection<UUID>) owners.getClass().getMethod("getUniqueIds").invoke(owners));
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return Set.of();
        }
    }

    /**
     * Сделать игрока единственным владельцем (members очищаются); null — освободить регион.
     * Make the player the only owner (members are cleared); null — free the region.
     */
    public static boolean setOwner(String worldName, String id, UUID owner) {
        World world = Bukkit.getWorld(worldName);
        if (world == null || !available()) {
            return false;
        }
        try {
            Object region = region(world, id);
            if (region == null) {
                return false;
            }
            Object owners = region.getClass().getMethod("getOwners").invoke(region);
            Object members = region.getClass().getMethod("getMembers").invoke(region);
            owners.getClass().getMethod("removeAll").invoke(owners);
            members.getClass().getMethod("removeAll").invoke(members);
            if (owner != null) {
                owners.getClass().getMethod("addPlayer", UUID.class).invoke(owners, owner);
            }
            Object manager = manager(world);
            try {
                manager.getClass().getMethod("saveChanges").invoke(manager);
            } catch (ReflectiveOperationException ignored) {
                // WorldGuard сохранит сам / WorldGuard saves by itself
            }
            return true;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return false;
        }
    }
}

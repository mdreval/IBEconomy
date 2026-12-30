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

    /** 1.6.0: бой здесь запрещён регионом (pvp: deny, решает самый важный регион); приваты и дома кланов плагина не считаются. / A region forbids fights here (pvp: deny, the most important region decides); the plugin's privates and clan homes don't count. */
    static boolean noPvp(Location location) {
        try {
            Integer best = null;
            boolean deny = false;
            List<String> ids = new ArrayList<>(at(location));
            if (location.getWorld() != null && available()) {
                ids.add("__global__");
            }
            for (String id : ids) {
                if (id.startsWith(PrivateBlocks.REGION_PREFIX) || id.startsWith("ibe_clan")) {
                    continue;
                }
                Object region = region(location.getWorld(), id);
                if (region == null) {
                    continue;
                }
                int priority = id.equals("__global__") ? Integer.MIN_VALUE : (Integer) region.getClass().getMethod("getPriority").invoke(region);
                for (java.util.Map.Entry<?, ?> entry : ((java.util.Map<?, ?>) region.getClass().getMethod("getFlags").invoke(region)).entrySet()) {
                    if ("pvp".equals(String.valueOf(entry.getKey().getClass().getMethod("getName").invoke(entry.getKey()))) && (best == null || priority >= best)) {
                        best = priority;
                        deny = "DENY".equalsIgnoreCase(String.valueOf(entry.getValue()));
                    }
                }
            }
            return deny;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError ignored) {
            return false; // нет WorldGuard / no WorldGuard
        }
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

    // ------------------------------------------------------------------ 1.2.1: регионы приватов / private block regions

    /** Регион, который пересекается с новым: id, владельцы, участники, приоритет. / An overlapping region. */
    public record Overlap(String id, Set<UUID> owners, Set<UUID> members, int priority) {
    }

    private static Object vector(int x, int y, int z) throws ReflectiveOperationException {
        return type("com.sk89q.worldedit.math.BlockVector3").getMethod("at", int.class, int.class, int.class).invoke(null, x, y, z);
    }

    private static Object cuboid(String id, int[] min, int[] max) throws ReflectiveOperationException {
        Class<?> cuboid = type("com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion");
        Object a = vector(min[0], min[1], min[2]);
        Object b = vector(max[0], max[1], max[2]);
        for (java.lang.reflect.Constructor<?> constructor : cuboid.getConstructors()) {
            Class<?>[] types = constructor.getParameterTypes();
            if (types.length == 3 && types[0] == String.class) {
                return constructor.newInstance(id, a, b);
            }
        }
        for (java.lang.reflect.Constructor<?> constructor : cuboid.getConstructors()) {
            Class<?>[] types = constructor.getParameterTypes();
            if (types.length == 4 && types[0] == String.class && types[1] == boolean.class) {
                return constructor.newInstance(id, true, a, b);
            }
        }
        throw new NoSuchMethodException("ProtectedCuboidRegion");
    }

    private static void save(Object manager) {
        try {
            manager.getClass().getMethod("saveChanges").invoke(manager);
        } catch (ReflectiveOperationException | RuntimeException ignored) {
            // WorldGuard сохранит сам / WorldGuard saves by itself
        }
    }

    /** Регионы, которые пересекаются с кубом (кроме __global__). / Regions overlapping a cuboid (except __global__). */
    @SuppressWarnings("unchecked")
    public static List<Overlap> overlapping(World world, int[] min, int[] max) {
        List<Overlap> found = new ArrayList<>();
        if (world == null || !available()) {
            return found;
        }
        try {
            Object manager = manager(world);
            if (manager == null) {
                return found;
            }
            Object probe = cuboid("ibe_probe", min, max);
            Method applicable = null;
            for (Method method : manager.getClass().getMethods()) {
                if (method.getName().equals("getApplicableRegions") && method.getParameterCount() == 1
                        && method.getParameterTypes()[0].isInstance(probe)) {
                    applicable = method;
                    break;
                }
            }
            if (applicable == null) {
                return found;
            }
            for (Object region : (Iterable<?>) applicable.invoke(manager, probe)) {
                String id = (String) region.getClass().getMethod("getId").invoke(region);
                if ("__global__".equalsIgnoreCase(id)) {
                    continue;
                }
                Object owners = region.getClass().getMethod("getOwners").invoke(region);
                Object members = region.getClass().getMethod("getMembers").invoke(region);
                int priority = ((Number) region.getClass().getMethod("getPriority").invoke(region)).intValue();
                found.add(new Overlap(id, Set.copyOf((Collection<UUID>) owners.getClass().getMethod("getUniqueIds").invoke(owners)),
                        Set.copyOf((Collection<UUID>) members.getClass().getMethod("getUniqueIds").invoke(members)), priority));
            }
        } catch (ReflectiveOperationException | RuntimeException | LinkageError ignored) {
            // нет WorldGuard / no WorldGuard
        }
        return found;
    }

    /**
     * Создать куб-регион с владельцем, приоритетом и флагами (имя флага → значение: allow, deny, текст, число).
     * Create a cuboid region with an owner, priority and flags (flag name → value: allow, deny, text, number).
     */
    public static boolean create(World world, String id, int[] min, int[] max, UUID owner, int priority, java.util.Map<String, String> flags) {
        return create(world, id, min, max, owner, Set.of(), priority, flags);
    }

    /** 1.5.3: то же, сразу с участниками. / 1.5.3: the same, with members at once. */
    public static boolean create(World world, String id, int[] min, int[] max, UUID owner, Collection<UUID> others, int priority,
                                 java.util.Map<String, String> flags) {
        if (world == null || !available()) {
            return false;
        }
        try {
            Object manager = manager(world);
            if (manager == null) {
                return false;
            }
            return add(manager, cuboid(id, min, max), owner, others, priority, flags);
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            Bukkit.getLogger().warning("[IBEconomy] WorldGuard region " + id + ": " + exception);
            return false;
        }
    }

    /** 1.6.0: регион-многоугольник (круглая арена): точки {x, z}, высота от и до. / A polygon region (a round arena): points {x, z}, the height from and to. */
    public static boolean polygon(World world, String id, List<int[]> points, int minY, int maxY, int priority, java.util.Map<String, String> flags) {
        if (world == null || !available()) {
            return false;
        }
        try {
            Object manager = manager(world);
            if (manager == null) {
                return false;
            }
            Method at = type("com.sk89q.worldedit.math.BlockVector2").getMethod("at", int.class, int.class);
            List<Object> all = new ArrayList<>();
            for (int[] point : points) {
                all.add(at.invoke(null, point[0], point[1]));
            }
            Object region = type("com.sk89q.worldguard.protection.regions.ProtectedPolygonalRegion").getConstructor(String.class, List.class, int.class, int.class).newInstance(id, all, minY, maxY);
            return add(manager, region, null, Set.of(), priority, flags);
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            Bukkit.getLogger().warning("[IBEconomy] WorldGuard region " + id + ": " + exception);
            return false;
        }
    }

    private static boolean add(Object manager, Object region, UUID owner, Collection<UUID> others, int priority, java.util.Map<String, String> flags) throws ReflectiveOperationException {
        {
            Object owners = region.getClass().getMethod("getOwners").invoke(region);
            if (owner != null) {
                owners.getClass().getMethod("addPlayer", UUID.class).invoke(owners, owner);
            }
            Object members = region.getClass().getMethod("getMembers").invoke(region);
            for (UUID other : others) {
                members.getClass().getMethod("addPlayer", UUID.class).invoke(members, other);
            }
            region.getClass().getMethod("setPriority", int.class).invoke(region, priority);
            setFlags(region, flags);
            Class<?> protectedRegion = type("com.sk89q.worldguard.protection.regions.ProtectedRegion");
            manager.getClass().getMethod("addRegion", protectedRegion).invoke(manager, region);
            save(manager);
            return true;
        }
    }

    private static void setFlags(Object region, java.util.Map<String, String> flags) throws ReflectiveOperationException {
        if (flags == null || flags.isEmpty()) {
            return;
        }
        Object instance = type("com.sk89q.worldguard.WorldGuard").getMethod("getInstance").invoke(null);
        Object registry = instance.getClass().getMethod("getFlagRegistry").invoke(instance);
        Method get = registry.getClass().getMethod("get", String.class);
        Class<?> flagType = type("com.sk89q.worldguard.protection.flags.Flag");
        Method set = region.getClass().getMethod("setFlag", flagType, Object.class);
        for (java.util.Map.Entry<String, String> entry : flags.entrySet()) {
            Object flag = get.invoke(registry, entry.getKey().toLowerCase(java.util.Locale.ROOT));
            if (flag == null) {
                Bukkit.getLogger().warning("[IBEconomy] Unknown WorldGuard flag: " + entry.getKey());
                continue;
            }
            Object value = flagValue(flag, entry.getValue());
            if (value != null) {
                set.invoke(region, flag, value);
            }
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static Object flagValue(Object flag, String input) throws ReflectiveOperationException {
        String text = input == null ? "" : input.trim();
        if (type("com.sk89q.worldguard.protection.flags.StateFlag").isInstance(flag)) {
            Class state = type("com.sk89q.worldguard.protection.flags.StateFlag$State");
            return Enum.valueOf(state, text.toUpperCase(java.util.Locale.ROOT));
        }
        if (type("com.sk89q.worldguard.protection.flags.StringFlag").isInstance(flag)) {
            return org.bukkit.ChatColor.translateAlternateColorCodes('&', text);
        }
        if (type("com.sk89q.worldguard.protection.flags.BooleanFlag").isInstance(flag)) {
            return Boolean.parseBoolean(text);
        }
        if (type("com.sk89q.worldguard.protection.flags.IntegerFlag").isInstance(flag)) {
            return Integer.parseInt(text);
        }
        if (type("com.sk89q.worldguard.protection.flags.DoubleFlag").isInstance(flag)) {
            return Double.parseDouble(text);
        }
        Bukkit.getLogger().warning("[IBEconomy] WorldGuard flag type is not supported here: " + flag);
        return null;
    }

    /** Удалить регион. / Remove a region. */
    public static boolean remove(World world, String id) {
        if (world == null || !available()) {
            return false;
        }
        try {
            Object manager = manager(world);
            if (manager == null) {
                return false;
            }
            manager.getClass().getMethod("removeRegion", String.class).invoke(manager, id);
            save(manager);
            return true;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return false;
        }
    }

    /** 1.5.6: приоритет региона; нет региона — null. / A region's priority; no region — null. */
    static Integer priority(World world, String id) {
        try {
            Object region = world == null || !available() ? null : region(world, id);
            return region == null ? null : ((Number) region.getClass().getMethod("getPriority").invoke(region)).intValue();
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return null;
        }
    }

    static boolean setPriority(World world, String id, int priority) {
        try {
            Object region = world == null || !available() ? null : region(world, id);
            if (region == null) {
                return false;
            }
            region.getClass().getMethod("setPriority", int.class).invoke(region, priority);
            save(manager(world));
            return true;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return false;
        }
    }

    /** 1.5.6: снять регион целиком, с флагами и участниками, чтобы потом вернуть его putBack. / Take a region off whole, flags and members included, for putBack. */
    static Object take(World world, String id) {
        try {
            Object region = world == null || !available() ? null : region(world, id);
            return region != null && remove(world, id) ? region : null;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return null;
        }
    }

    /**
     * 1.5.7: новые границы региона; владельцы, участники, флаги и приоритет остаются. Возвращает прежний регион для putBack; null — не вышло
     * (региона нет или он не прямоугольный).
     * 1.5.7: new borders of a region; owners, members, flags and the priority stay. Returns the former region for putBack; null — failed
     * (no region or it isn't a cuboid).
     */
    static Object resize(World world, String id, int[] min, int[] max) {
        if (world == null || !available()) {
            return null;
        }
        try {
            Object old = region(world, id);
            if (old == null || !type("com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion").isInstance(old)) {
                return null;
            }
            Object fresh = cuboid((String) old.getClass().getMethod("getId").invoke(old), min, max);
            fresh.getClass().getMethod("copyFrom", type("com.sk89q.worldguard.protection.regions.ProtectedRegion")).invoke(fresh, old);
            return putBack(world, fresh) ? old : null;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            Bukkit.getLogger().warning("[IBEconomy] WorldGuard region " + id + ": " + exception);
            return null;
        }
    }

    static boolean putBack(World world, Object region) {
        if (world == null || region == null || !available()) {
            return false;
        }
        try {
            Object manager = manager(world);
            manager.getClass().getMethod("addRegion", type("com.sk89q.worldguard.protection.regions.ProtectedRegion")).invoke(manager, region);
            save(manager);
            return true;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return false;
        }
    }

    /** 1.5.6: весь мир закрыт общим регионом __global__ (build или passthrough: deny). / The whole world is closed by __global__. */
    static boolean closed(World world) {
        try {
            Object region = world == null || !available() ? null : region(world, "__global__");
            if (region == null) {
                return false;
            }
            for (java.util.Map.Entry<?, ?> entry : ((java.util.Map<?, ?>) region.getClass().getMethod("getFlags").invoke(region)).entrySet()) {
                String flag = String.valueOf(entry.getKey().getClass().getMethod("getName").invoke(entry.getKey()));
                if (List.of("build", "passthrough", "block-break").contains(flag) && "DENY".equalsIgnoreCase(String.valueOf(entry.getValue()))) {
                    return true;
                }
            }
        } catch (ReflectiveOperationException | RuntimeException | LinkageError ignored) {
            // нет WorldGuard / no WorldGuard
        }
        return false;
    }

    /** Есть ли регион. / Whether the region exists. */
    public static boolean exists(World world, String id) {
        try {
            return world != null && available() && region(world, id) != null;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return true; // не знаем — считаем, что есть / unknown — assume it exists
        }
    }

    /** Участники региона. / Region members. */
    @SuppressWarnings("unchecked")
    public static Set<UUID> members(World world, String id) {
        if (world == null || !available()) {
            return Set.of();
        }
        try {
            Object region = region(world, id);
            if (region == null) {
                return Set.of();
            }
            Object members = region.getClass().getMethod("getMembers").invoke(region);
            return Set.copyOf((Collection<UUID>) members.getClass().getMethod("getUniqueIds").invoke(members));
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return Set.of();
        }
    }

    /** Добавить (true) или убрать (false) участника. / Add (true) or remove (false) a member. */
    public static boolean member(World world, String id, UUID player, boolean add) {
        if (world == null || !available()) {
            return false;
        }
        try {
            Object manager = manager(world);
            Object region = manager == null ? null : region(world, id);
            if (region == null) {
                return false;
            }
            Object members = region.getClass().getMethod("getMembers").invoke(region);
            members.getClass().getMethod(add ? "addPlayer" : "removePlayer", UUID.class).invoke(members, player);
            save(manager);
            return true;
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            return false;
        }
    }
}

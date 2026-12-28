package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.platform.Tasks;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;

/**
 * 1.5.6: «Продаётся» на боковых гранях дома: по надписи посередине каждой стороны, лицом наружу, на высоте второго блока от земли.
 * Клик игрока — купить, Shift+клик админа — карточка. Дом заняли — надписи пропали, освободился — вернулись.
 * 1.5.6: "For sale" on the side faces of a house: one label in the middle of every side, facing out, at the height of the second block above
 * the ground. A player's click buys, an admin's Shift+click opens the card. Taken — the labels go, free again — they are back.
 */
final class RealtyLabels {
    static final String PREFIX = "realty#";
    static final List<String> SIDES = List.of("north", "south", "east", "west");

    private final IBEconomy plugin;
    private final RealtyMarket market;
    private Tasks.Handle timer;
    private List<RealtyMarket.Listing> last;
    private int ticks;

    RealtyLabels(IBEconomy plugin, RealtyMarket market) {
        this.plugin = plugin;
        this.market = market;
    }

    void restart() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
        this.last = null;
        this.ticks = 0;
        if (this.market.enabled()) {
            this.plugin.tasks().async(this.market::listings);
            this.timer = this.plugin.tasks().globalTimer(this::tick, 60L, 20L);
        } else {
            this.plugin.extras().holograms().dropLabels(PREFIX, Set.of());
        }
    }

    /** 1.5.7: дом изменил размер — поставить надписи заново. / A house changed its size — put the labels anew. */
    void moved() {
        this.last = null;
    }

    /** Раз в секунду: список поменялся или прошла минута — всё заново; иначе только те, чей чанк только что загрузился. / Once a second. */
    private void tick() {
        List<RealtyMarket.Listing> now = this.market.known();
        boolean all = now != this.last || ++this.ticks >= 60;
        if (all) {
            this.last = now;
            this.ticks = 0;
        }
        Holograms holograms = this.plugin.extras().holograms();
        Set<String> wanted = new HashSet<>();
        if (this.market.labels()) {
            for (RealtyMarket.Listing listing : now) {
                if (listing.label() && listing.owner() == null) {
                    this.show(holograms, listing, all, wanted);
                }
            }
        }
        if (all) {
            holograms.dropLabels(PREFIX, wanted);
        }
    }

    static String id(RealtyMarket.Listing listing, String side) {
        return PREFIX + listing.record().id() + "#" + side;
    }

    private void show(Holograms holograms, RealtyMarket.Listing listing, boolean all, Set<String> wanted) {
        String name = this.market.world(listing);
        World world = name == null ? null : Bukkit.getWorld(name);
        if (world == null) {
            return;
        }
        WorldGuardBridge.Region region = null;
        for (String side : this.market.labelSides()) {
            String id = id(listing, side);
            wanted.add(id);
            if (!all && holograms.labelled(id)) {
                continue;
            }
            region = region == null ? WorldGuardBridge.find(name, listing.region()) : region;
            if (region == null) {
                wanted.remove(id); // регион удалили / the region was removed
                return;
            }
            int[] min = {region.minX(), region.minY(), region.minZ()};
            int[] max = {region.maxX(), region.maxY(), region.maxZ()};
            boolean alongX = side.equals("north") || side.equals("south");
            int x = alongX ? Math.floorDiv(min[0] + max[0], 2) : side.equals("east") ? max[0] + 1 : min[0] - 1;
            int z = alongX ? side.equals("south") ? max[2] + 1 : min[2] - 1 : Math.floorDiv(min[2] + max[2], 2);
            if (!world.isChunkLoaded(x >> 4, z >> 4)) {
                continue; // рядом никого; прежняя надпись остаётся / nobody around; the old label stays
            }
            this.plugin.tasks().location(new Location(world, x, min[1], z), () -> {
                Location spot = spot(world, min, max, side, this.market.labelHeight());
                if (spot == null) {
                    holograms.dropLabel(id);
                } else {
                    holograms.label(id, spot, this.market.labelTemplate(), this.vars(listing), Map.of("facing", side), "realty:" + listing.region());
                }
            });
        }
    }

    private Map<String, String> vars(RealtyMarket.Listing listing) {
        Map<String, String> vars = new HashMap<>();
        vars.put("realty-title", listing.rent() ? "{t:ht-house-rent}" : "{t:ht-house-sale}");
        vars.put("realty-name", listing.region());
        vars.put("realty-price", this.market.currencyOf(listing).format(listing.record().amount()));
        vars.put("realty-term", listing.rent() ? "{t:ht-house-term}: " + listing.days() : "");
        vars.put("realty-hint", listing.rent() ? "{t:ht-house-hint-rent}" : "{t:ht-house-hint-buy}");
        return vars;
    }

    /**
     * Место надписи на одной стороне: у самой грани, перед ней пусто. Середина занята (стена соседа, дерево) — ищем в сторону; негде — null.
     * The place on one side: right at the face, with free space in front. The middle is taken (a neighbour's wall, a tree) — look aside; none — null.
     */
    static Location spot(World world, int[] min, int[] max, String side, double height) {
        boolean alongX = side.equals("north") || side.equals("south");
        int axis = alongX ? 0 : 2;
        int middle = Math.floorDiv(min[axis] + max[axis], 2);
        boolean plus = side.equals("south") || side.equals("east");
        int out = alongX ? plus ? max[2] + 1 : min[2] - 1 : plus ? max[0] + 1 : min[0] - 1;
        double face = plus ? out + 0.1 : out + 0.9;
        boolean tall = max[1] - min[1] > 100;
        for (boolean ground : new boolean[] {true, false}) {
            for (int step = 0; step <= 48; step++) {
                int at = middle + (step % 2 == 0 ? step / 2 : -(step + 1) / 2);
                if (at < min[axis] || at > max[axis]) {
                    continue;
                }
                int x = alongX ? at : out;
                int z = alongX ? out : at;
                Integer feet = feet(world, x, z, min[1], tall, ground);
                if (feet != null) {
                    double exact = step == 0 ? (min[axis] + max[axis] + 1) / 2.0 : at + 0.5;
                    return new Location(world, alongX ? exact : face, feet + height, alongX ? face : exact);
                }
            }
        }
        return null;
    }

    /** Первый свободный блок над землёй у этой грани; ground = false — земли рядом нет (этаж в воздухе), хватит пустого места. / The first free block above the ground. */
    private static Integer feet(World world, int x, int z, int bottom, boolean tall, boolean ground) {
        int level = tall ? world.getHighestBlockYAt(x, z) + 1 : bottom + 1;
        int reach = tall ? 12 : 4;
        for (int step = 0; step <= reach * 2; step++) {
            int y = level + (step % 2 == 0 ? step / 2 : -(step + 1) / 2);
            if (ground ? Actions.standable(world, x, y, z) : y >= level && free(world.getBlockAt(x, y, z)) && free(world.getBlockAt(x, y + 1, z))) {
                return y;
            }
        }
        return null;
    }

    private static boolean free(Block block) {
        return block.isPassable() && !block.isLiquid();
    }

    /** Стороны из настроек; неизвестные пропускаем. / The sides from the settings; unknown ones are skipped. */
    static List<String> sides(List<String> written) {
        List<String> list = new ArrayList<>();
        for (String side : written) {
            String one = side.trim().toLowerCase(Locale.ROOT);
            if (SIDES.contains(one) && !list.contains(one)) {
                list.add(one);
            }
        }
        return list;
    }
}

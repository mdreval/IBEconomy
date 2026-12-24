package com.igrobar.ibeconomy.extra;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.bukkit.Material;

/**
 * 1.5.4: сам раскладывает все предметы Minecraft по категориям магазина. Предметы новых версий попадают в свою категорию
 * по имени, поэтому список не надо обновлять руками.
 * 1.5.4: sorts every Minecraft item into the shop categories by itself. Items of newer versions find their category by name,
 * so the list needs no manual updates.
 */
final class ShopCatalog {
    static final List<String> GROUPS = List.of("blocks", "wood", "decor", "color", "mechanisms", "ores", "food", "farm", "tools",
            "armor", "loot", "misc");

    private static final List<String> COLORS = List.of("WHITE_", "ORANGE_", "MAGENTA_", "LIGHT_BLUE_", "YELLOW_", "LIME_", "PINK_", "GRAY_",
            "LIGHT_GRAY_", "CYAN_", "PURPLE_", "BLUE_", "BROWN_", "GREEN_", "RED_", "BLACK_");
    private static final List<String> WOODS = List.of("OAK", "SPRUCE", "BIRCH", "JUNGLE", "ACACIA", "DARK_OAK", "PALE_OAK", "MANGROVE", "CHERRY",
            "BAMBOO", "CRIMSON", "WARPED");
    private static final Set<String> FOOD = Set.of("APPLE", "GOLDEN_APPLE", "ENCHANTED_GOLDEN_APPLE", "BREAD", "PORKCHOP", "COOKED_PORKCHOP",
            "COD", "SALMON", "TROPICAL_FISH", "PUFFERFISH", "COOKED_COD", "COOKED_SALMON", "CAKE", "COOKIE", "MELON_SLICE", "DRIED_KELP", "BEEF",
            "COOKED_BEEF", "CHICKEN", "COOKED_CHICKEN", "ROTTEN_FLESH", "CARROT", "GOLDEN_CARROT", "POTATO", "BAKED_POTATO", "POISONOUS_POTATO",
            "PUMPKIN_PIE", "RABBIT", "COOKED_RABBIT", "RABBIT_STEW", "MUSHROOM_STEW", "MUTTON", "COOKED_MUTTON", "BEETROOT", "BEETROOT_SOUP",
            "SWEET_BERRIES", "GLOW_BERRIES", "HONEY_BOTTLE", "CHORUS_FRUIT", "SUSPICIOUS_STEW");
    private static final Set<String> LOOT = Set.of("BONE", "STRING", "GUNPOWDER", "SPIDER_EYE", "FERMENTED_SPIDER_EYE", "ENDER_PEARL", "ENDER_EYE",
            "BLAZE_ROD", "BLAZE_POWDER", "GHAST_TEAR", "MAGMA_CREAM", "SLIME_BALL", "FEATHER", "LEATHER", "RABBIT_HIDE", "RABBIT_FOOT", "INK_SAC",
            "GLOW_INK_SAC", "PHANTOM_MEMBRANE", "PRISMARINE_SHARD", "PRISMARINE_CRYSTALS", "NAUTILUS_SHELL", "HEART_OF_THE_SEA", "SHULKER_SHELL",
            "NETHER_STAR", "DRAGON_BREATH", "TURTLE_SCUTE", "ARMADILLO_SCUTE", "SCUTE", "BREEZE_ROD", "WIND_CHARGE", "HONEYCOMB", "EGG", "BLUE_EGG", "BROWN_EGG",
            "ECHO_SHARD", "DISC_FRAGMENT_5", "TRIAL_KEY", "OMINOUS_TRIAL_KEY", "HEAVY_CORE", "GLOWSTONE_DUST", "TOTEM_OF_UNDYING", "GOAT_HORN",
            "RESIN_CLUMP", "SNOWBALL", "FLINT", "CLAY_BALL", "SUGAR", "PAPER", "BOOK", "STICK", "BOWL", "BRICK", "NETHER_BRICK", "RESIN_BRICK", "POPPED_CHORUS_FRUIT");
    private static final Set<String> MECHANISMS = Set.of("REDSTONE", "REDSTONE_TORCH", "REDSTONE_BLOCK", "REPEATER", "COMPARATOR", "PISTON", "STICKY_PISTON",
            "SLIME_BLOCK", "HONEY_BLOCK", "OBSERVER", "HOPPER", "DISPENSER", "DROPPER", "CRAFTER", "LEVER", "TARGET", "DAYLIGHT_DETECTOR", "TRIPWIRE_HOOK",
            "TRAPPED_CHEST", "TNT", "REDSTONE_LAMP", "NOTE_BLOCK", "RAIL", "POWERED_RAIL", "DETECTOR_RAIL", "ACTIVATOR_RAIL", "LIGHTNING_ROD",
            "SCULK_SENSOR", "CALIBRATED_SCULK_SENSOR", "SCULK_SHRIEKER", "STONE_BUTTON", "POLISHED_BLACKSTONE_BUTTON", "STONE_PRESSURE_PLATE",
            "POLISHED_BLACKSTONE_PRESSURE_PLATE", "HEAVY_WEIGHTED_PRESSURE_PLATE", "LIGHT_WEIGHTED_PRESSURE_PLATE", "IRON_DOOR", "IRON_TRAPDOOR",
            "MINECART", "HOPPER_MINECART", "TNT_MINECART", "CHEST_MINECART", "FURNACE_MINECART", "JUKEBOX", "BELL");
    private static final Set<String> TOOLS = Set.of("SHEARS", "FLINT_AND_STEEL", "FISHING_ROD", "COMPASS", "RECOVERY_COMPASS", "CLOCK", "SPYGLASS",
            "BRUSH", "LEAD", "NAME_TAG", "SADDLE", "CARROT_ON_A_STICK", "WARPED_FUNGUS_ON_A_STICK", "BUCKET", "WATER_BUCKET", "LAVA_BUCKET",
            "POWDER_SNOW_BUCKET", "MILK_BUCKET", "MAP", "WRITABLE_BOOK", "BUNDLE");
    private static final Set<String> WEAPONS = Set.of("BOW", "CROSSBOW", "TRIDENT", "MACE", "SHIELD", "ARROW", "SPECTRAL_ARROW", "TURTLE_HELMET", "ELYTRA",
            "WOLF_ARMOR", "FIREWORK_ROCKET", "FIRE_CHARGE", "END_CRYSTAL");
    private static final Set<String> DECOR = Set.of("CHEST", "ENDER_CHEST", "BARREL", "CRAFTING_TABLE", "FURNACE", "BLAST_FURNACE", "SMOKER", "ANVIL",
            "CHIPPED_ANVIL", "DAMAGED_ANVIL", "GRINDSTONE", "STONECUTTER", "SMITHING_TABLE", "LOOM", "CARTOGRAPHY_TABLE", "FLETCHING_TABLE", "LECTERN",
            "COMPOSTER", "CAULDRON", "BREWING_STAND", "ENCHANTING_TABLE", "BOOKSHELF", "CHISELED_BOOKSHELF", "BEEHIVE", "BEE_NEST", "LODESTONE",
            "RESPAWN_ANCHOR", "BEACON", "CONDUIT", "TORCH", "SOUL_TORCH", "COPPER_TORCH", "LANTERN", "SOUL_LANTERN", "CAMPFIRE", "SOUL_CAMPFIRE",
            "END_ROD", "SEA_LANTERN", "GLOWSTONE", "SHROOMLIGHT", "OCHRE_FROGLIGHT", "VERDANT_FROGLIGHT", "PEARLESCENT_FROGLIGHT", "ITEM_FRAME",
            "GLOW_ITEM_FRAME", "PAINTING", "ARMOR_STAND", "FLOWER_POT", "DECORATED_POT", "LADDER", "SCAFFOLDING", "CHAIN", "IRON_CHAIN", "IRON_BARS",
            "COBWEB", "CANDLE", "POINTED_DRIPSTONE", "AMETHYST_CLUSTER", "LARGE_AMETHYST_BUD", "MEDIUM_AMETHYST_BUD", "SMALL_AMETHYST_BUD",
            "CREAKING_HEART", "DRIED_GHAST", "JACK_O_LANTERN", "CARVED_PUMPKIN");
    private static final Set<String> ORES = Set.of("COAL", "CHARCOAL", "DIAMOND", "EMERALD", "LAPIS_LAZULI", "QUARTZ", "AMETHYST_SHARD", "NETHERITE_SCRAP",
            "ANCIENT_DEBRIS", "GILDED_BLACKSTONE", "COAL_BLOCK", "IRON_BLOCK", "GOLD_BLOCK", "DIAMOND_BLOCK", "EMERALD_BLOCK", "LAPIS_BLOCK", "NETHERITE_BLOCK",
            "COPPER_BLOCK", "RAW_IRON", "RAW_GOLD", "RAW_COPPER", "RAW_IRON_BLOCK", "RAW_GOLD_BLOCK", "RAW_COPPER_BLOCK");
    private static final List<String> FARM_WORDS = List.of("SEEDS", "SAPLING", "LEAVES", "PROPAGULE", "TULIP", "CORAL", "ROOTS", "VINE", "FUNGUS", "MOSS",
            "DRIPLEAF", "EYEBLOSSOM", "MUSHROOM", "AZALEA");
    private static final Set<String> FARM = Set.of("WHEAT", "BONE_MEAL", "HAY_BLOCK", "MELON", "PUMPKIN", "SUGAR_CANE", "CACTUS", "BAMBOO", "KELP",
            "DRIED_KELP_BLOCK", "SEAGRASS", "SEA_PICKLE", "COCOA_BEANS", "NETHER_WART", "LILY_PAD", "DANDELION", "POPPY", "BLUE_ORCHID", "ALLIUM", "AZURE_BLUET",
            "OXEYE_DAISY", "CORNFLOWER", "LILY_OF_THE_VALLEY", "WITHER_ROSE", "TORCHFLOWER", "PITCHER_PLANT", "PITCHER_POD", "SUNFLOWER", "LILAC", "ROSE_BUSH",
            "PEONY", "SHORT_GRASS", "GRASS", "FERN", "TALL_GRASS", "LARGE_FERN", "DEAD_BUSH", "PINK_PETALS", "SPORE_BLOSSOM", "GLOW_LICHEN", "NETHER_SPROUTS",
            "CHORUS_FLOWER", "TURTLE_EGG", "SNIFFER_EGG", "BUSH", "FIREFLY_BUSH", "SHORT_DRY_GRASS", "TALL_DRY_GRASS", "WILDFLOWERS", "LEAF_LITTER",
            "CACTUS_FLOWER", "GOLDEN_DANDELION", "NETHER_WART_BLOCK", "WARPED_WART_BLOCK", "SPONGE", "WET_SPONGE");

    private ShopCatalog() {
    }

    /** Категория предмета. / The item's category. */
    static String group(String name, boolean block) {
        if (FOOD.contains(name)) {
            return "food";
        }
        if (LOOT.contains(name)) {
            return "loot";
        }
        if (MECHANISMS.contains(name) || name.endsWith("LIGHTNING_ROD") || name.endsWith("COPPER_BULB")) {
            return "mechanisms";
        }
        if (ORES.contains(name) || name.endsWith("_ORE") || name.endsWith("_INGOT") || name.endsWith("_NUGGET")) {
            return "ores";
        }
        if (WEAPONS.contains(name) || name.endsWith("_SWORD") || name.endsWith("_SPEAR") || name.endsWith("_HELMET") || name.endsWith("_CHESTPLATE")
                || name.endsWith("_LEGGINGS") || name.endsWith("_BOOTS") || name.endsWith("_HORSE_ARMOR") || name.endsWith("_NAUTILUS_ARMOR")) {
            return "armor";
        }
        if (TOOLS.contains(name) || name.endsWith("_PICKAXE") || name.endsWith("_AXE") || name.endsWith("_SHOVEL") || name.endsWith("_HOE")
                || name.endsWith("_HARNESS") || name.endsWith("_BUCKET")) {
            return "tools";
        }
        if (name.endsWith("_DYE") || name.endsWith("CANDLE") || name.endsWith("SHULKER_BOX")) {
            return "color";
        }
        for (String color : COLORS) {
            if (name.startsWith(color) && !name.endsWith("_TULIP") && !name.contains("ORCHID") && !name.contains("MUSHROOM") && !name.endsWith("_ICE")
                    && !name.contains("SAND") && !name.contains("NETHER_BRICK") && !name.endsWith("_PETALS") && !name.endsWith("_EGG")) {
                return "color";
            }
        }
        if (name.equals("GLASS") || name.equals("GLASS_PANE") || name.equals("TINTED_GLASS") || name.equals("TERRACOTTA")) {
            return "color";
        }
        if (FARM.contains(name)) {
            return "farm";
        }
        for (String word : FARM_WORDS) {
            if (name.contains(word) && !name.startsWith("MOSSY") && !name.equals("MOSS_BLOCK") && !name.equals("PALE_MOSS_BLOCK") && !name.startsWith("MUDDY")) {
                return "farm";
            }
        }
        if (DECOR.contains(name) || name.endsWith("_SHELF") || name.endsWith("COPPER_CHEST") || name.endsWith("COPPER_LANTERN") || name.endsWith("COPPER_CHAIN")
                || name.endsWith("COPPER_BARS") || name.endsWith("GOLEM_STATUE") || name.endsWith("_HEAD") || name.endsWith("_SKULL")
                || name.endsWith("COPPER_GRATE")) {
            return "decor";
        }
        if (name.endsWith("_BOAT") || name.endsWith("_RAFT")) {
            return "tools";
        }
        for (String wood : WOODS) {
            if (name.startsWith(wood + "_") || name.startsWith("STRIPPED_" + wood + "_")) {
                return "wood";
            }
        }
        return block ? "blocks" : "misc";
    }

    /** Все предметы категории, которые есть на этом сервере, по порядку Minecraft. / Every item of a category on this server, in Minecraft order. */
    static Map<Material, String> all() {
        Map<Material, String> result = new EnumMap<>(Material.class);
        for (Material material : Material.values()) {
            String name = material.name();
            if (name.startsWith("LEGACY_") || material.isAir() || !material.isItem()) {
                continue;
            }
            result.put(material, group(name.toUpperCase(Locale.ROOT), material.isBlock()));
        }
        return result;
    }

    static List<Material> of(Map<Material, String> all, String group) {
        List<Material> result = new ArrayList<>();
        all.forEach((material, own) -> {
            if (own.equals(group)) {
                result.add(material);
            }
        });
        return result;
    }
}

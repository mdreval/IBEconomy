package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.extra.YamlCards.Book;
import com.igrobar.ibeconomy.extra.YamlCards.Field;
import com.igrobar.ibeconomy.extra.YamlCards.Kind;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.bukkit.Material;

/**
 * 1.6.0: книги второй страницы редактора: какие кнопки есть у каждой карточки.
 * 1.6.0: the books of the editor's second page: which buttons every card has.
 */
final class MoreBooks {
    static final List<String> DAYS = List.of("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN");

    private MoreBooks() {
    }

    static Field n(String key, Material icon, double step) {
        return new Field(key, icon, step);
    }

    /** Число в границах. / A number within limits. */
    static Field n(String key, Material icon, double step, double from, double to) {
        return new Field(key, Kind.NUMBER, icon, step, List.of(String.valueOf(from), String.valueOf(to)));
    }

    static Field t(String key, Material icon) {
        return new Field(key, Kind.TEXT, icon);
    }

    static Field b(String key, Material icon) {
        return new Field(key, Kind.BOOL, icon);
    }

    /** Включено, пока не выключат. / On until switched off. */
    static Field on(String key, Material icon) {
        return new Field(key, Kind.BOOL, icon, 1, List.of("on"));
    }

    static Field l(String key, Material icon) {
        return new Field(key, Kind.LIST, icon);
    }

    static Field c(String key) {
        return new Field(key, Kind.CURRENCY, Material.EMERALD);
    }

    static Field items(String key, Material icon, String... options) {
        return new Field(key, Kind.ITEMS, icon, 1, List.of(options));
    }

    static Field spots(String key) {
        return new Field(key, Kind.SPOTS, Material.ENDER_PEARL);
    }

    static Field choice(String key, Material icon, String... options) {
        return new Field(key, Kind.CHOICE, icon, 1, List.of(options));
    }

    static Field flags(String key, Material icon, List<String> options) {
        return new Field(key, Kind.FLAGS, icon, 1, options);
    }

    static Field pay(String key, Material icon, String... options) {
        return new Field(key, Kind.PAY, icon, 1, List.of(options));
    }

    static Field icon(String key) {
        return new Field(key, Kind.ICON, Material.ITEM_FRAME);
    }

    static Field maps() {
        return l("maps", Material.MAP);
    }

    static Field notMaps() {
        return l("disabled-maps", Material.BARRIER);
    }

    static Field enabled() {
        return new Field("enabled", Kind.BOOL, Material.LEVER);
    }

    static Field name() {
        return t("name", Material.NAME_TAG);
    }

    static Map<String, Object> map(Object... pairs) {
        return YamlCards.map(pairs);
    }

    /** Книга-список. / A book with a list. */
    static Book book(String id, String file, String base, Material icon, List<Field> fields, List<Field> common, String commonBase, Map<String, Object> fresh, boolean ordered) {
        return new Book(id, file, List.of(base.split("\\.")), icon, fields, common, commonBase.isEmpty() ? List.of() : List.of(commonBase.split("\\.")), fresh, false, ordered);
    }

    /** Готовые записи, новых не добавить. / Ready entries, no new ones. */
    static Book fixed(String id, String file, String base, Material icon, List<Field> fields, List<Field> common, String commonBase, Map<String, Object> entries) {
        return new Book(id, file, List.of(base.split("\\.")), icon, fields, common, commonBase.isEmpty() ? List.of() : List.of(commonBase.split("\\.")), entries, true, false);
    }

    /** Одна карточка настроек без списка. / One card of settings without a list. */
    static Book card(String id, String file, String base, Material icon, Field... fields) {
        return new Book(id, file, List.of("-"), icon, List.of(), List.of(fields), base.isEmpty() ? List.of() : List.of(base.split("\\.")), Map.of(), false, false);
    }

    /** Награда: деньги, валюта, вещи, команды. / A prize: money, currency, items, commands. */
    static List<Field> prize(String at) {
        return List.of(n(at + "money", Material.GOLD_INGOT, 50), c(at + "currency"), items(at + "items", Material.CHEST).as("cd-prize-items"), l(at + "commands", Material.COMMAND_BLOCK));
    }

    static List<Field> all(Object... parts) {
        List<Field> all = new ArrayList<>();
        for (Object part : parts) {
            if (part instanceof Field field) {
                all.add(field);
            } else {
                ((List<?>) part).forEach(one -> all.add((Field) one));
            }
        }
        return List.copyOf(all);
    }

    // ------------------------------------------------------------------ 1.6.0: windows for older features

    static Book pass() {
        return book("pass", "config.yml", "pass.levels", Material.EXPERIENCE_BOTTLE, List.of(n("free.money", Material.GOLD_INGOT, 50).as("cd-free-money"), c("free.currency").as("cd-free-currency"), items("free.items", Material.CHEST).as("cd-free-items"),
                l("free.commands", Material.COMMAND_BLOCK).as("cd-free-commands"), t("free.text", Material.PAPER).as("cd-free-text"), n("premium.money", Material.GOLD_BLOCK, 50).as("cd-premium-money"), c("premium.currency").as("cd-premium-currency"),
                items("premium.items", Material.ENDER_CHEST).as("cd-premium-items"), l("premium.commands", Material.CHAIN_COMMAND_BLOCK).as("cd-premium-commands"), t("premium.text", Material.MAP).as("cd-premium-text")),
                List.of(enabled(), choice("mode", Material.COMPASS, "per-map", "server").as("cd-pass-mode"), maps(), notMaps(), choice("reset", Material.CLOCK, "monthly", "weekly", "never").as("cd-pass-reset"), n("xp-per-level", Material.EXPERIENCE_BOTTLE, 10, 1, 1000000),
                        t("premium-permission", Material.TRIPWIRE_HOOK), t("premium-name", Material.NAME_TAG)), "pass", map("free", map("money", 100)), false);
    }

    static Book events() {
        return book("events", "config.yml", "economy-events.list", Material.FIREWORK_ROCKET, List.of(name(), enabled(), flags("days", Material.SUNFLOWER, DAYS).as("cd-week-days"), t("from", Material.CLOCK), t("to", Material.CLOCK), n("earnings-multiplier", Material.IRON_SWORD, 0.5),
                n("sell-multiplier", Material.HOPPER, 0.1), n("quest-xp-multiplier", Material.EXPERIENCE_BOTTLE, 0.5), n("shop-discount", Material.RED_DYE, 5, 0, 100), n("casino-edge-minus", Material.GOLD_NUGGET, 1, 0, 100), maps()),
                List.of(enabled(), on("announce", Material.BELL).as("cd-say")), "economy-events", map("name", "&e{new:event}", "enabled", false, "days", List.of(), "from", "18:00", "to", "22:00", "earnings-multiplier", 2, "maps", List.of()), false);
    }

    static final List<String> GOALS = List.of("earn-money", "sell-items", "sell-money", "mine", "kill", "quest", "case-open", "auction-sell", "auction-buy", "daily-streak", "collection", "contract", "arena-kill", "duel-win", "airdrop", "contest", "boss", "courier");

    static Book achievements() {
        return book("achievements", "achievements.yml", "achievements", Material.GOLDEN_APPLE, all(name(), icon("icon"), new Field("type", Kind.CHOICE, Material.COMPASS, 1, GOALS), n("target", Material.TARGET, 10), t("filter", Material.HOPPER), t("title", Material.OAK_SIGN).as("cd-ach-title"), maps(),
                prize("reward."), t("reward.text", Material.PAPER)), List.of(), "", map("type", "mine", "target", 100, "icon", "GOLD_NUGGET", "name", "&e{new:achievement}", "reward", map("money", 100)), true);
    }

    static Book achievementsCommon() {
        return card("achievements", "config.yml", "achievements", Material.GOLDEN_APPLE, enabled(), notMaps(), b("broadcast", Material.BELL).as("cd-say"), b("reset-on-wipe", Material.TNT));
    }

    static Book smith() {
        return card("smith", "smith.yml", "", Material.SMITHING_TABLE, enabled(), maps(), notMaps(), c("currency"), b("repair.enabled", Material.ANVIL), pay("repair.prices", Material.IRON_PICKAXE).as("cd-repair-prices"), n("repair.percent-per-enchant-level", Material.LAPIS_LAZULI, 1),
                n("repair.min-price", Material.GOLD_NUGGET, 5), b("enchant.enabled", Material.ENCHANTING_TABLE), pay("enchant.prices", Material.ENCHANTED_BOOK, "lower").as("cd-enchant-prices"), pay("enchant.max-level", Material.EXPERIENCE_BOTTLE, "lower").as("cd-enchant-max"),
                l("enchant.disabled", Material.BARRIER).as("cd-enchant-disabled"));
    }

    static Book drinks(String section) {
        boolean vapes = section.equals("vapes");
        List<Field> fields = new ArrayList<>(List.of(name(), YamlCards.paint("color"), icon("icon"), n("price", Material.GOLD_INGOT, 50), c("currency"), n("cooldown-seconds", Material.CLOCK, 5),
                new Field("effects", Kind.EFFECTS, Material.BREWING_STAND), on("enabled", Material.LEVER)));
        List<Field> common = new ArrayList<>(List.of(enabled(), maps(), notMaps(), b("sections." + section + ".enabled", Material.BREWING_STAND).as(section.equals("vapes") ? "cd-vapes-section" : "cd-drinks-section")));
        if (vapes) {
            fields.add(4, n("puffs", Material.HOPPER, 5, 1, 10000));
            common.add(b("sections.vapes.in-drinks", Material.POTION).as("cd-vapes-drinks"));
        }
        return book("drinks", "drinks.yml", "sections." + section + ".items", Material.POTION, fields, common, "",
                vapes ? map("name", "{new:vape}", "color", "&b", "icon", "BLAZE_ROD", "price", 300, "puffs", 20, "cooldown-seconds", 60, "effects", List.of("speed;1;300"))
                        : map("name", "{new:drink}", "color", "&e", "icon", "POTION", "price", 200, "cooldown-seconds", 30, "effects", List.of("speed;1;60")), false);
    }

    /** Набор стикеров: сами стикеры — в своём окне (StickerEditor). / A sticker pack: the stickers themselves are in an own window (StickerEditor). */
    static Book stickers() {
        List<Field> common = new ArrayList<>(List.of(enabled(), notMaps(), t("format", Material.OAK_SIGN).as("cd-sticker-format")));
        for (String rarity : StickerEditor.RARITIES) {
            common.add(YamlCards.paint("rarities." + rarity));
        }
        return book("stickers", "stickers.yml", "packs", Material.NAME_TAG, List.of(name(), YamlCards.paint("color"), icon("icon"), n("price", Material.EMERALD, 10), new Field("currency", Kind.CURRENCY, Material.AMETHYST_SHARD, 1, List.of("rubies")), on("enabled", Material.LEVER)), List.copyOf(common), "", map(), true);
    }

    /** Один свой стикер набора. / One own sticker of a pack. */
    static Book sticker(String pack) {
        return new Book("sticker", "stickers.yml", List.of("packs", pack, "own"), Material.NAME_TAG, List.of(name(), YamlCards.paint("color"), on("enabled", Material.LEVER)), List.of(), List.of(), map(), false, false);
    }

    static Book boosters() {
        return book("boosters", "config.yml", "boosters.list", Material.HONEY_BOTTLE, List.of(name(), icon("icon"), n("multiplier", Material.BLAZE_POWDER, 0.25, 1, 100), n("minutes", Material.CLOCK, 5, 1, 100000), n("price", Material.GOLD_INGOT, 50), c("currency"),
                b("global", Material.BEACON).as("cd-booster-global"), t("permission", Material.TRIPWIRE_HOOK)),
                List.of(enabled(), flags("applies-to", Material.HOPPER, List.of("earnings", "sell", "jobs")), b("stack", Material.SLIME_BALL).as("cd-booster-stack"), b("to-treasury", Material.RAW_GOLD_BLOCK)), "boosters",
                map("name", "&a{new:booster}", "multiplier", 2, "minutes", 30, "price", 5000, "currency", "", "global", false, "icon", "LIME_DYE"), false);
    }

    static Book storage() {
        return book("storage", "storage.yml", "pages", Material.BARREL, List.of(n("price", Material.GOLD_INGOT, 500), c("currency")), List.of(enabled(), maps(), notMaps(), l("blocked", Material.SHULKER_BOX).as("cd-storage-blocked"),
                pay("gift-pages", Material.CHEST, "lower").as("cd-gift-pages"), b("clear-on-wipe", Material.TNT)), "", map("price", 10000), true);
    }

    static Book promo() {
        return book("promo", "config.yml", "promo-codes.codes", Material.PAPER, all(n("amount", Material.GOLD_INGOT, 50).as("cd-money"), c("currency"), items("items", Material.CHEST).as("cd-prize-items"), l("commands", Material.COMMAND_BLOCK), n("uses", Material.HOPPER, 5),
                n("per-player", Material.PLAYER_HEAD, 1, 1, 1000), t("expires", Material.CLOCK), t("permission", Material.TRIPWIRE_HOOK)), List.of(enabled()), "promo-codes",
                map("amount", 500, "currency", "", "uses", 0, "per-player", 1, "expires", "", "permission", "", "commands", List.of()), false);
    }

    static Book announce() {
        return card("announce", "announce.yml", "", Material.WRITABLE_BOOK, enabled(), maps(), notMaps(), n("price", Material.GOLD_INGOT, 100), c("currency"), n("cooldown-minutes", Material.CLOCK, 1), n("pause-seconds", Material.CLOCK, 5), n("min-length", Material.STRING, 1), n("max-length", Material.LEAD, 5),
                b("links", Material.CHAIN), t("sound", Material.NOTE_BLOCK), l("format", Material.OAK_SIGN).as("cd-announce-format"));
    }

    static Book casino() {
        List<Field> fields = new ArrayList<>(List.of(enabled(), c("currency"), n("min", Material.GOLD_NUGGET, 10).as("cd-bet-min"), n("max", Material.GOLD_BLOCK, 1000).as("cd-bet-max")));
        for (Field field : List.of(n("fee-percent", Material.PAPER, 1, 0, 100), n("house-edge", Material.PAPER, 1, 0, 100), n("daily-plays", Material.CLOCK, 1), n("max-open", Material.CHEST, 1), n("expire-minutes", Material.CLOCK, 1), n("expire-seconds", Material.CLOCK, 5),
                n("duration-seconds", Material.CLOCK, 5), n("wait-minutes", Material.CLOCK, 1), n("max-players", Material.PLAYER_HEAD, 1), n("pick-seconds", Material.CLOCK, 1), n("betting-seconds", Material.CLOCK, 1), n("round-seconds", Material.CLOCK, 5), n("speed", Material.SUGAR, 0.01),
                n("max-multiplier", Material.BLAZE_POWDER, 5), n("payout-red", Material.RED_DYE, 0.1), n("payout-black", Material.BLACK_DYE, 0.1), n("payout-green", Material.GREEN_DYE, 1), n("default-mines", Material.TNT, 1, 1, 24), n("broadcast-bet", Material.BELL, 1000),
                l("quick-bets", Material.GOLD_INGOT), b("play-by-command", Material.COMMAND_BLOCK))) {
            fields.add(new Field(field.key(), field.kind(), field.icon(), field.step(), YamlCards.with(field.choices(), "if-present")));
        }
        return fixed("casino", "config.yml", "casino", Material.GOLD_NUGGET, List.copyOf(fields), List.of(enabled(), n("daily-loss-limit", Material.SHIELD, 1000), n("broadcast-win", Material.BELL, 1000), b("block-alts", Material.IRON_BARS), b("allow-extra-currencies", Material.EMERALD), notMaps()), "casino",
                map("coinflip", Material.SUNFLOWER, "jackpot", Material.GOLD_BLOCK, "rps", Material.SHEARS, "crash", Material.FIREWORK_ROCKET, "roulette", Material.RED_CONCRETE, "mines", Material.TNT, "tower", Material.LADDER, "slots", Material.LEVER, "blackjack", Material.PAPER));
    }

    static Book slots() {
        return book("slots", "config.yml", "casino.slots.symbols", Material.LEVER, List.of(new Field("item", Kind.ITEM, Material.ITEM_FRAME), n("weight", Material.IRON_INGOT, 1), n("pay3", Material.GOLD_BLOCK, 1), n("pay2", Material.GOLD_NUGGET, 0.5)), List.of(), "", map("weight", 10, "pay3", 10, "pay2", 0), true);
    }

    // ------------------------------------------------------------------ 1.6.0: map events, combat, arenas, duels

    /** Ни одной карты — не работает нигде. / No map — works nowhere. */
    static Field workMaps() {
        return l("maps", Material.MAP).as("cd-work-maps");
    }

    private static List<Field> schedule() {
        return List.of(enabled(), workMaps(), on("schedule", Material.CLOCK), n("every-minutes", Material.CLOCK, 10, 1, 100000).as("cd-event-every"), n("spread-minutes", Material.RABBIT_FOOT, 5, 0, 100000), n("min-players", Material.PLAYER_HEAD, 1, 1, 1000), flags("days", Material.SUNFLOWER, DAYS).as("cd-week-days"), t("from", Material.CLOCK), t("to", Material.CLOCK));
    }

    private static final List<String> BAR = List.of("PINK", "BLUE", "RED", "GREEN", "YELLOW", "PURPLE", "WHITE");

    private static Field bar() {
        return new Field("bar-color", Kind.CHOICE, Material.LIME_DYE, 1, BAR);
    }

    private static Field worlds() {
        return l("worlds", Material.GRASS_BLOCK).as("cd-event-worlds");
    }

    static Book airdrop() {
        return book("airdrop", "airdrop.yml", "list", Material.CHEST, List.of(name(), on("enabled", Material.LEVER), icon("block").as("cd-crate-block"), n("weight", Material.IRON_INGOT, 1, 0, 10000).as("cd-weight-often"), n("min-items", Material.HOPPER, 1, 1, 27).as("cd-min-loot"), n("max-items", Material.HOPPER, 1, 1, 27), items("items", Material.CHEST, "chance").as("cd-loot")),
                all(schedule(), worlds(), n("min-distance", Material.COMPASS, 50, 0, 1000000), n("max-distance", Material.COMPASS, 100, 1, 1000000), n("open-after-seconds", Material.CLOCK, 30, 0, 100000), n("stay-minutes", Material.CLOCK, 1, 1, 10000), on("tell-place", Material.BELL), on("beam", Material.END_ROD), b("compass", Material.RECOVERY_COMPASS), bar(), on("admin-teleport", Material.ENDER_PEARL),
                        b("call.enabled", Material.GOLD_BLOCK).as("cd-call-enabled"), n("call.price", Material.GOLD_INGOT, 10).as("cd-call-price"), c("call.currency").as("cd-call-currency"), n("call.cooldown-minutes", Material.CLOCK, 10).as("cd-call-cooldown")), "",
                map("name", "&6{new:airdrop}", "enabled", true, "block", "CHEST", "weight", 10, "min-items", 5, "max-items", 9, "items", List.of("DIAMOND:4;60", "GOLDEN_APPLE:2;60", "ENDER_PEARL:8;60", "EXPERIENCE_BOTTLE:16;60", "IRON_INGOT:32;60")), false);
    }

    static Book trader() {
        return card("trader", "secret-trader.yml", "", Material.WANDERING_TRADER_SPAWN_EGG, all(schedule(), worlds(), name().as("cd-npc-name"), choice("place", Material.COMPASS, "random", "spots").as("cd-event-place"), spots("spots"), n("min-distance", Material.COMPASS, 50, 0, 1000000), n("max-distance", Material.COMPASS, 100, 1, 1000000), choice("hint", Material.BELL, "exact", "area", "none").as("cd-trader-hint"), b("compass", Material.RECOVERY_COMPASS), bar(), on("admin-teleport", Material.ENDER_PEARL),
                n("stay-minutes", Material.CLOCK, 1, 1, 10000), n("goods-count", Material.HOPPER, 1, 1, 21), choice("profession", Material.LEATHER_CHESTPLATE, "CARTOGRAPHER", "CLERIC", "LIBRARIAN", "WEAPONSMITH", "ARMORER", "BUTCHER", "FARMER", "FISHERMAN", "FLETCHER", "LEATHERWORKER", "MASON", "SHEPHERD", "TOOLSMITH", "NITWIT")).toArray(new Field[0]));
    }

    static Book traderGoods() {
        return book("trader-goods", "secret-trader.yml", "goods", Material.EMERALD, List.of(new Field("item", Kind.ITEM, Material.ITEM_FRAME), n("price", Material.GOLD_INGOT, 100), c("currency"), n("stock", Material.CHEST, 1, 1, 10000).as("cd-secret-stock"), n("per-player", Material.PLAYER_HEAD, 1, 0, 10000), n("weight", Material.IRON_INGOT, 1, 0, 10000).as("cd-weight-often"), on("enabled", Material.LEVER)), List.of(), "",
                map("item", "DIAMOND", "price", 1000, "currency", "", "stock", 5, "per-player", 1, "weight", 10), false);
    }

    private static Map<String, Object> place(String item) {
        return map("money", 0, "currency", "", "items", List.of(item), "commands", List.of());
    }

    /** 1.6.2: призы трёх мест — у каждого босса свои. / Prizes of three places — every boss has its own. */
    static Book bossPlaces(String boss) {
        return places("boss-prizes", Boss.FILE, "list." + boss + ".prizes");
    }

    /** Призы трёх мест: по карточке на место. / Prizes of three places: a card for each. */
    static Book places(String id, String file) {
        return places(id, file, "prizes");
    }

    private static Book places(String id, String file, String base) {
        return fixed(id, file, base, Material.GOLD_BLOCK, List.of(n("money", Material.GOLD_INGOT, 100), c("currency"), items("items", Material.CHEST).as("cd-prize-items"), l("commands", Material.COMMAND_BLOCK), t("text", Material.PAPER)), List.of(), "", map("1", Material.GOLD_BLOCK, "2", Material.IRON_BLOCK, "3", Material.COPPER_BLOCK));
    }

    static Book contests() {
        return book("contest", "contests.yml", "list", Material.GOLDEN_HELMET, List.of(name(), new Field("type", Kind.CHOICE, Material.COMPASS, 1, Contests.TYPES).as("cd-contest-type"), n("minutes", Material.CLOCK, 1, 1, 10000), on("enabled", Material.LEVER)), all(schedule(), l("worlds", Material.GRASS_BLOCK).as("cd-contest-worlds"), on("boss-bar", Material.PURPLE_DYE), bar(), n("min-score", Material.TARGET, 1, 1, 100000)), "",
                map("name", "&e{new:contest}", "type", "fish", "minutes", 10, "enabled", true), false);
    }

    /** Боссу не нужны карты: он выходит на аренах, хоть и на пустом сервере. / The boss needs no maps: it comes out in arenas, even on an empty server. */
    private static List<Field> bossSchedule() {
        List<Field> fields = new java.util.ArrayList<>(schedule());
        fields.set(1, l("arenas", Material.IRON_SWORD).as("cd-boss-arenas"));
        fields.replaceAll(field -> field.key().equals("min-players") ? n("min-players", Material.PLAYER_HEAD, 1, 0, 1000).as("cd-boss-players") : field);
        fields.add(2, choice("start-on", Material.NETHER_STAR, "all", "random"));
        return fields;
    }

    static Book boss() {
        return book("boss", "boss.yml", "list", Material.WITHER_SKELETON_SKULL, List.of(name(), YamlCards.paint("color").as("cd-boss-color"), icon("icon"), on("enabled", Material.LEVER), new Field("tier", Kind.CHOICE, Material.NETHER_STAR, 1, Boss.TIERS).as("cd-boss-tier"), n("chance", Material.RABBIT_FOOT, 5, 0, 1000).as("cd-boss-chance"), new Field("mob", Kind.CHOICE, Material.ZOMBIE_HEAD, 1, Boss.MOBS), n("health", Material.REDSTONE, 50, 1, 1000000), n("damage", Material.IRON_SWORD, 1, 0, 1000), n("speed", Material.SUGAR, 0.02, 0.05, 1).as("cd-boss-speed"), n("size", Material.SLIME_BALL, 0.25, 0.3, 8).as("cd-boss-size"), on("glow", Material.GLOWSTONE_DUST),
                n("minutes", Material.CLOCK, 1, 1, 10000), n("money", Material.GOLD_INGOT, 1000).as("cd-boss-money"), c("currency"), flags("abilities", Material.BLAZE_POWDER, Boss.ABILITIES), n("ability-seconds", Material.CLOCK, 1, 3, 600), new Field("minions.mob", Kind.CHOICE, Material.SKELETON_SKULL, 1, Boss.MOBS).as("cd-minions-mob"), n("minions.count", Material.HOPPER, 1, 0, 20).as("cd-minions-count"), new Field("weapon", Kind.CHOICE, Material.IRON_AXE, 1, Boss.WEAPONS).as("cd-boss-weapon")),
                all(bossSchedule(), on("no-pvp", Material.SHIELD), on("boss-bar", Material.PURPLE_DYE), bar(),
                        n("min-damage-percent", Material.PAPER, 1, 0, 100)), "", map("name", "&5{new:boss}", "tier", "common", "chance", 10, "icon", "WITHER_SKELETON_SKULL", "mob", "ZOMBIE", "health", 500, "damage", 8, "speed", 0.27, "size", 2, "glow", true, "minutes", 10, "money", 10000, "currency", "", "abilities", List.of("shockwave", "rage"), "ability-seconds", 10,
                        "minions", map("mob", "ZOMBIE", "count", 3), "prizes", map("1", place("GOLDEN_APPLE:4"), "2", place("GOLDEN_APPLE:2"), "3", place("GOLDEN_APPLE"))), false);
    }

    /** Предметы для боя: у каждого свои настройки, лишних не видно. / Battle items: each has its own settings, the others aren't shown. */
    static Book battle() {
        return book("battle", "battle-items.yml", "items", Material.NETHERITE_SWORD, List.of(name(), on("enabled", Material.LEVER), icon("item").as("cd-trap-item"), on("glow", Material.GLOWSTONE_DUST), n("cooldown-seconds", Material.CLOCK, 5, 0, 100000).ifPresent().as("cd-trap-cooldown"), n("radius", Material.ENDER_PEARL, 1, 1, 50).ifPresent().as("cd-battle-radius"),
                new Field("effects", Kind.EFFECTS, Material.BREWING_STAND).ifPresent(), n("fire-seconds", Material.FIRE_CHARGE, 1, 1, 60).ifPresent(), n("freeze-seconds", Material.BLUE_ICE, 1, 1, 30).ifPresent(), n("stats.attack_damage", Material.IRON_SWORD, 0.5, -20, 100).ifPresent().as("cd-stat-damage"), n("stats.max_health", Material.REDSTONE, 1, -19, 200).ifPresent().as("cd-stat-health"),
                n("stats.armor", Material.IRON_CHESTPLATE, 1, -30, 30).ifPresent().as("cd-stat-armor"), n("stats.armor_toughness", Material.NETHERITE_CHESTPLATE, 1, -20, 20).ifPresent().as("cd-stat-toughness"), n("stats.movement_speed", Material.SUGAR, 5, -90, 300).ifPresent().as("cd-stat-speed"), n("stats.attack_speed", Material.FEATHER, 5, -90, 300).ifPresent().as("cd-stat-attack-speed"),
                b("recipe.enabled", Material.CRAFTING_TABLE).as("cd-trap-recipe"), n("recipe.amount", Material.HOPPER, 1, 1, 64).as("cd-trap-amount")), List.of(enabled(), workMaps(), b("in-safe-zones", Material.SHIELD).as("cd-trap-safe"), on("auction-only", Material.GOLD_INGOT)), "",
                map("kind", "talisman", "name", "&d{new:talisman}", "enabled", true, "item", "AMETHYST_SHARD", "glow", true, "stats", map("attack_damage", 1, "max_health", 0, "armor", 0, "armor_toughness", 0, "movement_speed", 0, "attack_speed", 0),
                        "recipe", map("enabled", true, "amount", 1, "grid", List.of("DIAMOND", "-", "DIAMOND", "-", "TOTEM_OF_UNDYING", "-", "DIAMOND", "-", "DIAMOND"))), false);
    }

    static Book deathChest() {
        List<Field> fields = new java.util.ArrayList<>(schedule());
        fields.set(1, l("arenas", Material.IRON_SWORD).as("cd-death-arenas"));
        fields.replaceAll(field -> field.key().equals("min-players") ? n("min-players", Material.PLAYER_HEAD, 1, 0, 1000).as("cd-boss-players") : field);
        fields.add(2, choice("start-on", Material.NETHER_STAR, "all", "random"));
        return book("deathchest", "death-chest.yml", "list", Material.TRAPPED_CHEST, airdrop().fields(), all(fields, n("open-after-seconds", Material.CLOCK, 30, 0, 100000), n("stay-minutes", Material.CLOCK, 1, 1, 10000), on("beam", Material.END_ROD)), "",
                map("name", "&4{new:chest}", "enabled", true, "block", "CHEST", "weight", 10, "min-items", 5, "max-items", 9, "items", List.of("DIAMOND:8;60", "GOLDEN_APPLE:4;60", "ENDER_PEARL:16;60", "EXPERIENCE_BOTTLE:32;60", "OBSIDIAN:32;60")), false);
    }

    static Book trap() {
        return card("trap", "trap.yml", "", Material.NETHERITE_SCRAP, enabled(), n("seconds", Material.CLOCK, 1, 1, 600).as("cd-trap-seconds"), n("cooldown-seconds", Material.CLOCK, 5, 0, 100000).as("cd-trap-cooldown"), n("size", Material.SLIME_BALL, 2, 3, 11).as("cd-trap-size"), icon("block").as("cd-trap-block"), icon("item").as("cd-trap-item"),
                name(), on("glow", Material.GLOWSTONE_DUST), b("recipe.enabled", Material.CRAFTING_TABLE).as("cd-trap-recipe"), n("recipe.amount", Material.HOPPER, 1, 1, 64).as("cd-trap-amount"));
    }

    static Book courier() {
        return card("courier", "courier.yml", "", Material.LEATHER_BOOTS, enabled(), workMaps(), l("worlds", Material.GRASS_BLOCK).as("cd-courier-worlds"), c("currency"), n("pay.base", Material.GOLD_INGOT, 50).as("cd-pay-base"), n("pay.per-100-blocks", Material.GOLD_BLOCK, 50).as("cd-pay-far"), n("pay.max", Material.GOLD_NUGGET, 500).as("cd-pay-max"), n("min-distance", Material.COMPASS, 50, 1, 1000000), n("max-distance", Material.COMPASS, 50, 1, 1000000),
                n("time.base-seconds", Material.CLOCK, 10, 0, 100000).as("cd-time-base"), n("time.seconds-per-100-blocks", Material.CLOCK, 5, 0, 100000).as("cd-time-far"), n("per-day", Material.SUNFLOWER, 1, 0, 100000).as("cd-courier-day"), on("lose-on-teleport", Material.ENDER_PEARL), on("lose-on-death", Material.SKELETON_SKULL), on("compass", Material.RECOVERY_COMPASS), bar(), on("admin-teleport", Material.ENDER_PEARL));
    }

    static Book powerBlocks() {
        return book("powerblocks", "power-blocks.yml", "blocks", Material.BLAST_FURNACE, List.of(name(), icon("item").as("cd-power-item"), n("speed", Material.SUGAR, 1, 1, 100).as("cd-power-speed"), n("luck", Material.RABBIT_FOOT, 1, 1, 16).as("cd-power-luck"), n("fuel", Material.COAL, 1, 1, 100).as("cd-power-fuel"),
                n("radius", Material.ENDER_PEARL, 1, 0, 8).ifPresent().as("cd-power-radius"), n("hours", Material.CLOCK, 1, 1, 100000).ifPresent().as("cd-power-hours"), b("glow", Material.GLOWSTONE_DUST)),
                List.of(enabled(), notMaps(), n("loaders.per-player", Material.PLAYER_HEAD, 1, 0, 1000).as("cd-loaders-mine"), n("loaders.per-server", Material.BEACON, 1, 0, 10000).as("cd-loaders-all"), l("no-luck", Material.WET_SPONGE).as("cd-power-noluck")), "",
                map("item", "FURNACE", "name", "&e{new:block}", "lore", List.of(), "speed", 2, "luck", 1, "fuel", 1), false);
    }

    static Book combat() {
        return card("combat", "combat.yml", "", Material.DIAMOND_SWORD, enabled(), workMaps(), n("seconds", Material.CLOCK, 1, 1, 600).as("cd-fight-seconds"), on("block-commands", Material.COMMAND_BLOCK), l("allowed-commands", Material.WRITABLE_BOOK), on("no-flight", Material.FEATHER), b("no-elytra", Material.ELYTRA), on("action-bar", Material.OAK_SIGN), on("health-bar", Material.REDSTONE), n("hit-seconds", Material.CLOCK, 1, 1, 30).as("cd-hit-seconds"), b("top-bar", Material.RED_DYE).as("cd-top-bar"), on("quit-is-death", Material.SKELETON_SKULL), b("always-drop", Material.CHEST).as("cd-always-drop"),
                on("kill-messages", Material.BELL), l("messages", Material.PAPER).as("cd-kill-lines"), n("newbie-minutes", Material.OAK_SAPLING, 5, 0, 100000), n("cooldowns.enchanted-apple", Material.ENCHANTED_GOLDEN_APPLE, 5, 0, 3600).as("cd-god-apple-pause"), n("cooldowns.golden-apple", Material.GOLDEN_APPLE, 1, 0, 3600).as("cd-apple-pause"), on("cooldowns.only-in-combat", Material.IRON_SWORD).as("cd-apple-fight"), b("cooldowns.at-boss", Material.WITHER_SKELETON_SKULL).as("cd-apple-boss"),
                b("enchanted-apple-recipe", Material.CRAFTING_TABLE), b("toggle.enabled", Material.LEVER).as("cd-pvp-toggle"), n("toggle.cooldown-minutes", Material.CLOCK, 5, 0, 100000).as("cd-pvp-toggle-pause"));
    }

    static Book arenas() {
        return book("arenas", "arenas.yml", "arenas", Material.IRON_SWORD, all(name(), icon("icon"), on("enabled", Material.LEVER), choice("type", Material.GOLDEN_SWORD, "pvp", "duel").as("cd-arena-type"), n("radius", Material.ENDER_PEARL, 1, 3, 500).ifPresent(), n("min-y", Material.BEDROCK, 1, -64, 2000), n("max-y", Material.GLASS, 1, -64, 2000), choice("entry", Material.COMPASS, "random", "points"), spots("points").as("cd-arena-points"),
                n("protect-seconds", Material.SHIELD, 1, 0, 600), n("leave-seconds", Material.CLOCK, 1, 0, 600), on("keep-items", Material.CHEST), on("keep-levels", Material.EXPERIENCE_BOTTLE), b("heal-on-kill", Material.GLISTERING_MELON_SLICE), n("max-players", Material.PLAYER_HEAD, 1, 0, 1000), n("entry-price", Material.GOLD_NUGGET, 50),
                flags("allow", Material.WRITABLE_BOOK, Arenas.RULES), l("forbidden", Material.BARRIER), on("closed", Material.IRON_DOOR).as("cd-arena-closed"), choice("roof", Material.GLASS_PANE, "flat", "dome"), n("dome-height", Material.LADDER, 1, 0, 300), n("priority", Material.LADDER, 1, 0, 1000).as("cd-region-priority"), prize("reward.")),
                List.of(enabled(), workMaps(), n("same-victim-per-day", Material.SKELETON_SKULL, 1, 0, 10000), b("count-same-ip", Material.IRON_BARS), l("blocked-commands", Material.COMMAND_BLOCK).as("cd-arena-commands"), on("board.enabled", Material.OAK_SIGN).as("cd-arena-board"), choice("board.mode", Material.PAINTING, "own", "off").as("cd-board-mode"), t("board.title", Material.NAME_TAG).as("cd-board-title"), l("board.lines", Material.PAPER).as("cd-board-lines"),
                        t("board.duel-title", Material.NAME_TAG).as("cd-duel-title"), l("board.duel-lines", Material.PAPER).as("cd-duel-lines")), "", Map.of(), false);
    }

    static Book duels() {
        return card("duels", "duels.yml", "", Material.GOLDEN_SWORD, enabled(), workMaps(), c("currency"), n("min-stake", Material.GOLD_NUGGET, 100).as("cd-duel-min"), n("max-stake", Material.GOLD_BLOCK, 1000).as("cd-duel-max"), n("default-stake", Material.GOLD_INGOT, 100).as("cd-duel-default"), n("step", Material.LADDER, 100).as("cd-duel-step"), n("tax-percent", Material.PAPER, 1, 0, 100).as("cd-duel-tax"),
                n("accept-seconds", Material.CLOCK, 5, 10, 3600), n("start-seconds", Material.CLOCK, 1, 0, 600), n("max-minutes", Material.CLOCK, 1, 0, 1000).as("cd-duel-minutes"), n("idle-minutes", Material.RECOVERY_COMPASS, 1, 0, 1000).as("cd-duel-idle"), n("return-seconds", Material.CLOCK, 1, 0, 600), n("leave-seconds", Material.OAK_DOOR, 1, 0, 600).as("cd-duel-leave"), on("on-common-arena", Material.IRON_SWORD), on("protect", Material.SHIELD).as("cd-duel-protect"), b("allow-same-ip", Material.IRON_BARS),
                on("modes.kit", Material.IRON_CHESTPLATE).as("cd-duel-kit"), on("modes.money", Material.GOLD_INGOT).as("cd-duel-money"), on("modes.all", Material.NETHERITE_SWORD).as("cd-duel-all"), n("kit-reward", Material.EMERALD, 50).as("cd-duel-reward"), n("kit-reward-per-day", Material.SUNFLOWER, 1, 0, 10000).as("cd-duel-reward-day"), l("kit-commands", Material.COMMAND_BLOCK).as("cd-duel-commands"));
    }

    static Book duelKits() {
        return book("duelkits", DuelKits.FILE, "kits", Material.IRON_CHESTPLATE, List.of(name(), icon("icon"), on("enabled", Material.LEVER), t("permission", Material.TRIPWIRE_HOOK), new Field("effects", Kind.EFFECTS, Material.BREWING_STAND).as("cd-duelkit-effects")), List.of(), "",
                map("name", "&e{new:kit}", "icon", "IRON_SWORD", "enabled", true, "permission", "", "effects", List.of(), "items", map("0", map("item", "IRON_SWORD"))), true);
    }

    // ------------------------------------------------------------------ clans

    static final String CLANS = "clans.yml";

    static Book clanCommon() {
        return card("clan-common", CLANS, "", Material.WHITE_BANNER, n("create.price", Material.GOLD_INGOT, 1000).as("cd-clan-price"), n("create.name-min", Material.STRING, 1, 1, 32), n("create.name-max", Material.LEAD, 1, 1, 32), n("create.tag-min", Material.STRING, 1, 1, 16), n("create.tag-max", Material.LEAD, 1, 1, 16),
                l("create.banned-words", Material.BARRIER), b("create.announce", Material.BELL).as("cd-say"), notMaps(), n("rejoin-hours", Material.CLOCK, 1), n("novice-days", Material.OAK_SAPLING, 1), n("invite-hours", Material.PAPER, 1), b("friendly-fire.protect", Material.SHIELD).as("cd-clan-protect"), b("friendly-fire.allow-toggle", Material.LEVER),
                b("chat.enabled", Material.WRITABLE_BOOK).as("cd-clan-chat"), t("chat.format", Material.OAK_SIGN).as("cd-clan-chat-format"), b("home.enabled", Material.RED_BED).as("cd-clan-home"), n("home.warmup-seconds", Material.CLOCK, 1), n("home.cooldown-seconds", Material.CLOCK, 10),
                n("inactive.leader-days", Material.SKELETON_SKULL, 5), n("inactive.disband-days", Material.TNT, 5), n("alliances.max", Material.PINK_BANNER, 1).as("cd-clan-allies"));
    }

    static Book clanMoney() {
        return card("clan-money", CLANS, "", Material.GOLD_BLOCK, b("bank.enabled", Material.GOLD_BLOCK).as("cd-clan-bank"), b("bank.fee.enabled", Material.GOLD_NUGGET).as("cd-clan-fee"), n("bank.fee.every-days", Material.CLOCK, 1).as("cd-clan-fee-days"), n("bank.fee.max", Material.GOLD_INGOT, 1000).as("cd-clan-fee-max"),
                b("bank.percent.enabled", Material.PAPER).as("cd-clan-percent"), n("bank.percent.max", Material.PAPER, 1, 0, 100).as("cd-clan-percent-max"), b("vault.enabled", Material.CHEST).as("cd-clan-vault"), l("vault.blocked", Material.SHULKER_BOX).as("cd-storage-blocked"), n("salaries.every-days", Material.CLOCK, 1).as("cd-clan-salary-days"),
                n("salaries.max", Material.GOLD_INGOT, 1000).as("cd-clan-salary-max"), b("rubies.enabled", Material.AMETHYST_SHARD).as("cd-clan-rubies"), n("rubies.rename-price", Material.NAME_TAG, 10), n("rubies.icon-price", Material.ITEM_FRAME, 10), n("rubies.second-home-price", Material.RED_BED, 10),
                n("wipe.keep-bank-percent", Material.TNT, 5, 0, 100), b("wipe.clear-vault", Material.TNT), b("wipe.clear-homes", Material.TNT));
    }

    static Book clanRoles() {
        return fixed("clan-roles", CLANS, "roles", Material.PLAYER_HEAD, List.of(flags("perms", Material.WRITABLE_BOOK, List.of("vault", "invite", "kick", "withdraw", "sethome", "settings", "roles", "upgrade")), n("withdraw-per-day", Material.GOLD_INGOT, 1000)), List.of(), "",
                map("deputy", Material.DIAMOND_HELMET, "officer", Material.IRON_HELMET, "member", Material.LEATHER_HELMET, "novice", Material.TURTLE_HELMET));
    }

    static Book clanLevels() {
        return book("clan-levels", CLANS, "levels", Material.EXPERIENCE_BOTTLE, List.of(n("xp", Material.EXPERIENCE_BOTTLE, 500).as("cd-clan-need-xp"), n("members", Material.PLAYER_HEAD, 1), n("vault", Material.CHEST, 9, 0, 54).as("cd-clan-cells"), n("bank", Material.GOLD_BLOCK, 50000).as("cd-clan-bank-max"), n("homes", Material.RED_BED, 1).as("cd-clan-homes")), List.of(), "",
                map("xp", 50000, "members", 25, "vault", 54, "bank", 20000000, "homes", 1), true);
    }

    static Book clanXp() {
        return fixed("clan-xp", CLANS, "xp.sources", Material.LAPIS_LAZULI, List.of(n("each", Material.HOPPER, 1), n("xp", Material.EXPERIENCE_BOTTLE, 1).as("cd-clan-gives-xp")), List.of(n("daily-limit-per-player", Material.CLOCK, 10), b("count-same-ip", Material.IRON_BARS)), "xp",
                map("sell-money", Material.HOPPER, "mine", Material.IRON_PICKAXE, "kill", Material.IRON_SWORD, "player-kill", Material.NETHERITE_SWORD, "quest", Material.BOOK, "online", Material.CLOCK));
    }

    static Book clanTasks() {
        return book("clan-tasks", CLANS, "tasks.list", Material.LECTERN, List.of(choice("type", Material.COMPASS, "sell-money", "kill", "mine", "quest", "online", "player-kill", "auction-sell", "daily"), n("amount", Material.TARGET, 10), n("money", Material.GOLD_INGOT, 1000), n("xp", Material.EXPERIENCE_BOTTLE, 10).as("cd-clan-gives-xp"), maps()),
                List.of(n("per-week", Material.CLOCK, 1)), "tasks", map("type", "mine", "amount", 500, "money", 10000, "xp", 100), true);
    }

    static Book clanBoosters() {
        return book("clan-boosters", CLANS, "boosters.list", Material.HONEY_BOTTLE, List.of(icon("icon"), n("multiplier", Material.BLAZE_POWDER, 0.05, 1, 100), n("minutes", Material.CLOCK, 5, 1, 100000), n("price", Material.GOLD_INGOT, 1000), c("currency")), List.of(n("max-hours", Material.CLOCK, 1)), "boosters",
                map("multiplier", 1.5, "minutes", 60, "price", 50000, "currency", "", "icon", "HONEY_BOTTLE"), false);
    }

    static Book clanStyles() {
        return book("clan-styles", CLANS, "tag-styles", Material.NAME_TAG, List.of(name(), t("format", Material.OAK_SIGN).as("cd-clan-style"), n("price", Material.AMETHYST_SHARD, 10)), List.of(), "", map("name", "{new:style}", "format", "&8[&a%tag%&8]", "price", 50), true);
    }

    static Book clanBase() {
        return card("clan-base", CLANS, "base", Material.LODESTONE, icon("block").as("cd-base-block"), l("raid-maps", Material.TNT), b("closed-on-raid-maps", Material.IRON_DOOR), b("pvp-on-raid-maps", Material.IRON_SWORD), n("grace-days", Material.CLOCK, 1), n("destroyed-hours", Material.CLOCK, 1), n("damage-radius", Material.TNT, 0.5),
                n("offline-damage", Material.SHIELD, 0.1, 0, 1), n("raid-seconds", Material.CLOCK, 10), n("repair-price", Material.ANVIL, 1000), choice("shield.mode", Material.SHIELD, "parts", "strict").as("cd-shield-mode"), n("shield.price-per-hour", Material.GOLD_INGOT, 500), n("shield.max-hours", Material.CLOCK, 1),
                n("shield.refill-hours", Material.CLOCK, 1), n("shield.cooldown-hours", Material.CLOCK, 1), n("shield.min-pause-hours", Material.CLOCK, 1), b("shield.closes-entry", Material.IRON_DOOR), n("animated-label-price", Material.OAK_SIGN, 10));
    }

    static Book clanBaseLevels() {
        return book("clan-base-levels", CLANS, "base.levels", Material.LADDER, List.of(n("size", Material.MAP, 10, 3, 501).as("cd-base-size"), n("hp", Material.REDSTONE, 1), n("price", Material.GOLD_INGOT, 10000), n("upkeep", Material.GOLD_NUGGET, 500)), List.of(), "", map("size", 71, "hp", 30, "price", 4000000, "upkeep", 30000), true);
    }

    static Book clanWars() {
        return card("clan-wars", CLANS, "", Material.NETHERITE_SWORD, l("wars.maps", Material.MAP).as("cd-war-maps"), n("wars.min-stake", Material.GOLD_NUGGET, 1000), n("wars.max-stake", Material.GOLD_BLOCK, 10000), n("wars.tax-percent", Material.PAPER, 1, 0, 100), n("wars.prepare-hours", Material.CLOCK, 1), n("wars.fight-hours", Material.CLOCK, 1),
                n("wars.points-to-win", Material.TARGET, 5), n("wars.same-victim-minutes", Material.CLOCK, 1), n("wars.again-hours", Material.CLOCK, 1), l("points.maps", Material.MAP).as("cd-point-maps"), n("points.capture-seconds", Material.CLOCK, 10), n("points.income-per-hour", Material.GOLD_INGOT, 100),
                n("points.per-clan", Material.WHITE_BANNER, 1), n("points.radius", Material.COMPASS, 1), b("fame.enabled", Material.GOLDEN_HELMET).as("cd-fame"), new Field("fame.prizes", Kind.PRIZES, Material.GOLD_BLOCK).as("cd-fame-prizes"));
    }

    static Book clanKits() {
        return book("clan-kits", CLANS, "kit.levels", Material.CHEST, List.of(items("items", Material.CHEST, "maps").as("cd-kit-items")), List.of(enabled(), n("every-hours", Material.CLOCK, 1), n("member-hours", Material.OAK_SAPLING, 1), maps()), "kit", map("items", List.of()), false);
    }
}

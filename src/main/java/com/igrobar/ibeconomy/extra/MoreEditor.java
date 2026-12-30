package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.Player;

/**
 * 1.6.0: вторая страница /ibe editor: пропуск, ивенты, достижения, кузнец, напитки, стикеры, бустеры, склад, промокоды, казино, кланы, объявления,
 * события на картах, бой, арены и дуэли.
 * 1.6.0: the second page of /ibe editor: the pass, events, achievements, the smith, drinks, stickers, boosters, the storage, promo codes, the casino,
 * clans, announcements, map events, combat, arenas and duels.
 */
final class MoreEditor {
    static final String PERMISSION = "ibeconomy.admin";
    static final int NEXT = 50;
    static final int PREVIOUS = 48;

    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    private final YamlCards cards;
    private final StoreEditor stores;
    private final PvpEditor pvp;

    MoreEditor(IBEconomy plugin, Editor editor, PlacedEditor placed, YamlCards cards) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
        this.cards = cards;
        this.stores = new StoreEditor(plugin, editor, placed, cards);
        this.pvp = new PvpEditor(plugin, editor, placed, cards);
        new StickerEditor(plugin, editor, placed, cards);
        cards.above.put("achievements", (player, menu, again) -> menu.set(3, placed.item(player, Material.COMPARATOR, "cd-common"), click -> cards.card(click.player(), MoreBooks.achievementsCommon(), null, again)));
        cards.above.put("casino", (player, menu, again) -> menu.set(6, placed.item(player, Material.LEVER, "me2-slots"), click -> cards.list(click.player(), MoreBooks.slots(), 0, again)));
    }

    YamlCards cards() {
        return this.cards;
    }

    private interface Open {
        void at(Player player, Consumer<Player> back);
    }

    private Open list(YamlCards.Book book) {
        return (player, back) -> this.cards.list(player, book, 0, back);
    }

    private Open card(YamlCards.Book book) {
        return (player, back) -> this.cards.card(player, book, null, back);
    }

    /** Окно с кнопками разделов. / A window with buttons of sections. */
    private void window(Player player, String title, int rows, Map<Integer, Object[]> buttons, int back, Consumer<Player> to) {
        Menu menu = new Menu(rows, this.placed.text(player, title)).admin().framed();
        Consumer<Player> again = who -> this.window(who, title, rows, buttons, back, to);
        this.placed.undoButton(player, menu, 4, again);
        buttons.forEach((slot, one) -> menu.set(slot, this.placed.item(player, (Material) one[0], (String) one[1]), click -> ((Open) one[2]).at(click.player(), again)));
        menu.set(back, Menu.item(Material.ARROW, this.placed.text(player, back == PREVIOUS ? "ed-page-back" : "ah-back"), List.of()), click -> to.accept(click.player()));
        menu.set(rows * 9 - 5, Menu.item(Material.BARRIER, this.placed.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    private static Object[] at(Material icon, String key, Open open) {
        return new Object[] {icon, key, open};
    }

    void open(Player player) {
        if (!player.hasPermission(PERMISSION)) {
            this.plugin.lang().send(player, "no-permission");
            return;
        }
        Map<Integer, Object[]> all = new LinkedHashMap<>();
        all.put(10, at(Material.EXPERIENCE_BOTTLE, "me2-pass", this.list(MoreBooks.pass())));
        all.put(11, at(Material.FIREWORK_ROCKET, "me2-events", this.list(MoreBooks.events())));
        all.put(12, at(Material.GOLDEN_APPLE, "me2-achievements", this.list(MoreBooks.achievements())));
        all.put(13, at(Material.NAME_TAG, "me2-stickers", this.list(MoreBooks.stickers())));
        all.put(14, at(Material.HONEY_BOTTLE, "me2-boosters", this.list(MoreBooks.boosters())));
        all.put(15, at(Material.PAPER, "me2-promo", this.list(MoreBooks.promo())));
        all.put(16, at(Material.WRITABLE_BOOK, "me2-announce", this.card(MoreBooks.announce())));
        all.put(19, at(Material.SMITHING_TABLE, "me2-smith", this.card(MoreBooks.smith())));
        all.put(20, at(Material.POTION, "me2-drinks", this::drinks));
        all.put(21, at(Material.BARREL, "me2-storage", this.list(MoreBooks.storage())));
        all.put(22, at(Material.GOLD_NUGGET, "me2-casino", this.list(MoreBooks.casino())));
        all.put(23, at(Material.WHITE_BANNER, "me2-clans", this::clans));
        all.put(24, at(Material.EMERALD_BLOCK, "me2-stores", this.stores::shops));
        all.put(28, at(Material.CHEST, "me2-airdrop", this.list(MoreBooks.airdrop())));
        all.put(29, at(Material.WANDERING_TRADER_SPAWN_EGG, "me2-trader", this::trader));
        all.put(30, at(Material.GOLDEN_HELMET, "me2-contest", this::contest));
        all.put(31, at(Material.WITHER_SKELETON_SKULL, "me2-boss", this::boss));
        all.put(32, at(Material.LEATHER_BOOTS, "me2-courier", this.card(MoreBooks.courier())));
        all.put(37, at(Material.IRON_SWORD, "me2-arenas", this.list(MoreBooks.arenas())));
        all.put(38, at(Material.GOLDEN_SWORD, "me2-duels", this.card(MoreBooks.duels())));
        all.put(39, at(Material.DIAMOND_SWORD, "me2-combat", this.card(MoreBooks.combat())));
        all.put(33, at(Material.TRAPPED_CHEST, "me2-deathchest", this.list(MoreBooks.deathChest())));
        all.put(40, at(Material.NETHERITE_SWORD, "me2-battle", this.list(MoreBooks.battle())));
        this.window(player, "ed-title-2", 6, all, PREVIOUS, this.editor::open);
    }

    void arenas(Player player) {
        if (player.hasPermission(PERMISSION)) {
            this.cards.list(player, MoreBooks.arenas(), 0, this::open);
        } else {
            this.plugin.lang().send(player, "no-permission");
        }
    }

    /** Новая арена по отметкам топорика. / A new arena from the axe's marks. */
    void arena(Player player, boolean duel) {
        if (player.hasPermission(PERMISSION)) {
            this.pvp.make(player, duel);
        } else {
            this.plugin.lang().send(player, "no-permission");
        }
    }

    private void trader(Player player, Consumer<Player> back) {
        this.window(player, "me2-trader-title", 4, new LinkedHashMap<>(Map.of(12, at(Material.COMPARATOR, "me2-settings", this.card(MoreBooks.trader())), 14, at(Material.EMERALD, "me2-goods", this.list(MoreBooks.traderGoods())))), 27, back);
    }

    private void contest(Player player, Consumer<Player> back) {
        this.window(player, "me2-contest-title", 4, new LinkedHashMap<>(Map.of(12, at(Material.COMPARATOR, "me2-contest-list", this.list(MoreBooks.contests())), 14, at(Material.GOLD_BLOCK, "me2-prizes", this.list(MoreBooks.places("contest-prizes", "contests.yml"))))), 27, back);
    }

    private void boss(Player player, Consumer<Player> back) {
        this.window(player, "me2-boss-title", 4, new LinkedHashMap<>(Map.of(12, at(Material.WITHER_SKELETON_SKULL, "me2-boss-list", this.list(MoreBooks.boss())), 14, at(Material.GOLD_BLOCK, "me2-prizes", this.list(MoreBooks.places("boss-prizes", "boss.yml"))))), 27, back);
    }

    private void drinks(Player player, Consumer<Player> back) {
        this.window(player, "me2-drinks-title", 4, new LinkedHashMap<>(Map.of(12, at(Material.POTION, "me2-drinks-list", this.list(MoreBooks.drinks("drinks"))), 14, at(Material.CAMPFIRE, "me2-vapes-list", this.list(MoreBooks.drinks("vapes"))))), 27, back);
    }

    private void clans(Player player, Consumer<Player> back) {
        Map<Integer, Object[]> all = new LinkedHashMap<>();
        all.put(10, at(Material.WHITE_BANNER, "me2-clan-common", this.card(MoreBooks.clanCommon())));
        all.put(11, at(Material.GOLD_BLOCK, "me2-clan-money", this.card(MoreBooks.clanMoney())));
        all.put(12, at(Material.PLAYER_HEAD, "me2-clan-roles", this.list(MoreBooks.clanRoles())));
        all.put(13, at(Material.EXPERIENCE_BOTTLE, "me2-clan-levels", this.list(MoreBooks.clanLevels())));
        all.put(14, at(Material.LAPIS_LAZULI, "me2-clan-xp", this.list(MoreBooks.clanXp())));
        all.put(15, at(Material.LECTERN, "me2-clan-tasks", this.list(MoreBooks.clanTasks())));
        all.put(16, at(Material.HONEY_BOTTLE, "me2-clan-boosters", this.list(MoreBooks.clanBoosters())));
        all.put(19, at(Material.NAME_TAG, "me2-clan-styles", this.list(MoreBooks.clanStyles())));
        all.put(20, at(Material.CHEST, "me2-clan-kits", this.list(MoreBooks.clanKits())));
        all.put(21, at(Material.LODESTONE, "me2-clan-base", this.card(MoreBooks.clanBase())));
        all.put(22, at(Material.LADDER, "me2-clan-base-levels", this.list(MoreBooks.clanBaseLevels())));
        all.put(23, at(Material.NETHERITE_SWORD, "me2-clan-wars", this.card(MoreBooks.clanWars())));
        this.window(player, "me2-clans-title", 4, all, 27, back);
    }

    static String plain(String text) {
        return Text.strip(Text.color(text));
    }
}

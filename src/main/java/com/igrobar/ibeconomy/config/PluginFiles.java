package com.igrobar.ibeconomy.config;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * 1.5.1: где лежит каждый файл плагина. Имена файлов прежние, но они разложены по папкам: shops, cases, holograms, game, data.
 * Старые файлы из корня переносятся один раз при запуске; если файл есть и там и там, старый не трогается.
 * 1.5.1: where every plugin file lives. The names are the same, the files are sorted into folders: shops, cases, holograms,
 * game, data. Old files are moved from the root once on start; if a file exists in both places the old one is left alone.
 */
public final class PluginFiles {
    /** Имя → папка. / Name → folder. */
    private static final Map<String, String> FOLDERS = new LinkedHashMap<>();

    static {
        put("shops", "prices.yml", "shop.yml", "traders.yml", "traders-templates.yml", "exchange-market.yml", "live-auction.yml", "server-shops.yml", "buyer.yml", "storage.yml", "smith.yml", "drinks.yml", "announce.yml");
        put("cases", "cases.yml", "cases-templates.yml");
        put("holograms", "holograms.yml", "holograms-templates.yml", "statues.yml");
        put("game", "kits.yml", "goals.yml", "mines.yml", "achievements.yml", "collections.yml", "contracts.yml", "big-tools.yml", "power-blocks.yml", "ranks.yml", "stickers.yml", "zones.yml", "win-screen.yml", "tops.yml", "quest-npcs.yml", "newbie-path.yml", "item-transfer.yml", "windows.yml");
        put("events", "airdrop.yml", "secret-trader.yml", "contests.yml", "boss.yml", "courier.yml", "death-chest.yml");
        put("pvp", "combat.yml", "arenas.yml", "duels.yml", "duel-kits.yml", "trap.yml", "battle-items.yml");
        put("data", "auction-data.yml", "auction-prices.yml", "market-data.yml", "orders-data.yml", "shops.yml", "traders-state.yml",
                "menus-prices.yml", "sell-chests.yml", "sell-volume.txt", "boosters.yml", "casino-slots.yml", "heads.yml",
                "contracts-data.yml", "live-auction-data.yml", "gifts.yml", "clans-data.yml", "clans-vaults.yml", "clans-log.yml",
                "clans-bases.yml", "clans-tasks.yml", "clans-wars.yml", "clans-points.yml", "clans-fame.yml", "forests.yml", "events-data.yml", "trap-data.yml", "death-chest-data.yml", "duels-data.yml", "chunk-loaders.yml");
        put("clans", "clans.yml");
    }

    private PluginFiles() {
    }

    private static void put(String folder, String... names) {
        for (String name : names) {
            FOLDERS.put(name, folder);
        }
    }

    /** Папка файла ("" — корень плагина). / The file's folder ("" — the plugin root). */
    public static String folder(String name) {
        return FOLDERS.getOrDefault(name, "");
    }

    /** Файл на своём месте; папка создаётся сама. / The file in its place; the folder is created. */
    public static File file(File root, String name) {
        String folder = folder(name);
        if (folder.isEmpty()) {
            // копии старых файлов (prices.yml.before-1.4.8, shop-old.yml…) / copies of old files
            if (isCopy(name)) {
                return new File(dir(root, "backups" + File.separator + "old-files"), name);
            }
            return new File(root, name);
        }
        return new File(dir(root, folder), name);
    }

    private static File dir(File root, String folder) {
        File dir = new File(root, folder);
        if (!dir.isDirectory()) {
            dir.mkdirs();
        }
        return dir;
    }

    static boolean isCopy(String name) {
        return name.matches(".+\\.(before-[\\w.-]+|old-\\d+|1\\.3\\.0\\.bak|empty-\\d+)") || name.equals("shop-old.yml");
    }

    /** Файл из jar на своё место, если его ещё нет. / A bundled file to its place when it isn't there yet. */
    public static void saveDefault(File root, String name, Function<String, InputStream> resources) throws IOException {
        File file = file(root, name);
        if (file.exists()) {
            return;
        }
        try (InputStream in = resources.apply(name)) {
            if (in != null) {
                Files.copy(in, file.toPath());
            }
        }
    }

    /**
     * Перенести старые файлы из корня. Возвращает, что перенесено; warnings — что осталось на месте и почему.
     * Move old files from the root. Returns what was moved; warnings — what stayed and why.
     */
    public static List<String> migrate(File root, List<String> warnings) {
        List<String> moved = new ArrayList<>();
        File[] files = root.listFiles();
        if (files == null) {
            return moved;
        }
        java.util.Arrays.sort(files);
        for (File old : files) {
            String name = old.getName();
            if (old.isDirectory()) {
                if (name.equals("mines")) {
                    move(old, new File(dir(root, "game"), "mines"), "mines/", "game/mines/", moved, warnings);
                }
                continue;
            }
            // недописанные временные файлы прошлых запусков / leftover temp files
            String base = name.endsWith(".tmp") ? name.substring(0, name.length() - 4) : name;
            if (!base.equals(name) && FOLDERS.containsKey(base)) {
                old.delete();
                continue;
            }
            File target = file(root, name);
            if (!target.getParentFile().equals(root)) {
                move(old, target, name, target.getParentFile().getName().equals("old-files") ? "backups/old-files/" + name : folder(name) + "/" + name,
                        moved, warnings);
            }
        }
        return moved;
    }

    private static void move(File old, File target, String from, String to, List<String> moved, List<String> warnings) {
        if (target.exists()) {
            warnings.add(from + " -> " + to + ": the new file already exists and is used, the old one in the plugin folder is ignored");
            return;
        }
        try {
            try {
                Files.move(old.toPath(), target.toPath(), StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException exception) {
                Files.move(old.toPath(), target.toPath());
            }
            moved.add(to);
        } catch (IOException exception) {
            warnings.add(from + " -> " + to + ": " + exception.getMessage());
        }
    }

    /** Подсказка, что где лежит. / A hint on what is where. */
    public static void readme(File root) {
        String text = """
                IB Economy - что где лежит / what is where
                ==========================================
                config.yml       включить и выключить функции, общие и небольшие настройки, база, сеть серверов /
                                 features on and off, general and small settings, the database, the server network
                                 Большие разделы лежат в своих файлах ниже, в config.yml у них строка enabled и путь. /
                                 The big sections are in their own files below; config.yml has their enabled line and the path.
                currencies/      валюты / currencies
                lang/            тексты на 10 языках / texts in 10 languages
                menus/           меню: main, hub, выбор сервера, anarchy, survival и свои / menus: main, hub, the server choice, anarchy, survival and yours

                economy/         bank.yml, loans.yml, term-deposits.yml, treasury.yml (казна и налоги / treasury and taxes),
                                 auto-balance.yml, economy-events.yml, map-transfer.yml, earnings.yml (заработок / earnings),
                                 command-costs.yml (платные команды / paid commands), subscriptions.yml
                shops/           sell.yml (/sell), market.yml (биржа / exchange), auction.yml, donation-market.yml, orders.yml,
                                 sell-chests.yml, signs.yml, player-shops.yml, donations.yml, traders-settings.yml (настройки / settings),
                                 prices.yml (/sell), shop.yml (донат-магазин / donation shop), traders.yml, traders-templates.yml (NPC),
                                 exchange-market.yml (/market), live-auction.yml (живые торги / live auction),
                                 server-shops.yml (магазин по категориям /shop / the shop by category),
                                 buyer.yml (скупщик /buyer: прокачка цены, автопродажа / the buyer: price upgrades, auto-sell),
                                 storage.yml (личный склад / personal storage), smith.yml (кузнец / the smith),
                                 drinks.yml (напитки / drinks), announce.yml (платные объявления / paid announcements)
                land/            private-blocks.yml (приваты блоками / block claims), realty.yml (дома и участки / houses and plots)
                interface/       menu.yml (настройки и кнопки меню / menu settings and buttons), menu-items.yml (предметы-меню / menu items),
                                 custom-menus.yml (настройки своих меню / settings of your own menus)
                admin/           web-panel.yml, dupe-watch.yml, wipe-schedule.yml, join-message.yml, commands.yml (названия команд / command names)
                cases/           cases-settings.yml (настройки / settings), cases-templates.yml (призы кейсов / case prizes), cases.yml (где стоят / where they stand)
                clans/           clan-system.yml (части кланов / clan parts), clans.yml (кланы: цены, роли, уровни, теги / clans: prices, roles, levels, tags)
                holograms/       holograms-settings.yml, player-tops.yml, top-statues.yml, top-rewards.yml, public-top.yml (настройки / settings),
                                 holograms-templates.yml (вид / look), holograms.yml, statues.yml (где стоят / where they stand)
                game/            jobs.yml, quests.yml, pass.yml, daily.yml, playtime-rewards.yml, boosters.yml, casino.yml, votes.yml,
                                 mines-settings.yml, contracts-settings.yml (настройки / settings),
                                 kits.yml, achievements.yml, collections.yml, contracts.yml, goals.yml, mines.yml,
                                 big-tools.yml (инструменты 3×3 / 3×3 tools), power-blocks.yml (прокачанные блоки / upgraded blocks), ranks.yml (привилегии / privileges),
                                 stickers.yml (стикеры / stickers),
                                 zones.yml (шахта и лесопилка / the mine and the sawmill),
                                 win-screen.yml (выигрыш на весь экран / wins on the whole screen), tops.yml (окно топов / the tops window),
                                 quest-npcs.yml (квестовые жители и доверие / quest villagers and trust),
                                 newbie-path.yml (путь новичка: шаги и награды / the newbie path: steps and rewards),
                                 item-transfer.yml (перенос вещей между Анархиями / moving items between Anarchies),
                                 windows.yml (вид окон арены и событий / the look of the arena and event windows)
                events/          airdrop.yml (аирдроп / airdrop), secret-trader.yml (тайный торговец / the secret trader),
                                 contests.yml (соревнования / contests), boss.yml (босс / the boss), courier.yml (курьер / the courier)
                pvp/             combat.yml (режим боя / the combat mode), arenas.yml (арены / arenas), duels.yml (дуэли / duels), duel-kits.yml (киты для дуэлей / duel kits)

                data/            данные плагина, руками не менять / plugin data, do not edit
                data.db          база: балансы и история, не удалять / the database: balances and history, do not delete
                backups/         копии балансов, настроек и старых файлов / copies of balances, settings and old files

                После правки файла / after editing a file: /ibe reload
                """;
        File file = new File(root, "FILES.txt");
        try {
            if (!file.isFile() || !Files.readString(file.toPath(), StandardCharsets.UTF_8).equals(text)) {
                Files.writeString(file.toPath(), text, StandardCharsets.UTF_8);
            }
        } catch (IOException ignored) {
            // подсказка необязательна / the hint is optional
        }
    }
}

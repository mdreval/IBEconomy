package com.igrobar.ibeconomy.command;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.importer.Importer;
import com.igrobar.ibeconomy.util.Money;
import java.io.File;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/** /ibeconomy — управление плагином. / Plugin management. */
public final class MainCommand extends BaseCommand {
    private static final long CONFIRM_MILLIS = 30_000L;

    private record Pending(String description, Runnable action, long expires) {
    }

    private final Map<String, Pending> pending = new ConcurrentHashMap<>();

    public MainCommand(IBEconomy plugin, String name, List<String> aliases) {
        super(plugin, name, aliases, "ibeconomy.admin");
    }

    private static String key(CommandSender sender) {
        return sender instanceof Player player ? player.getUniqueId().toString() : "console:" + sender.getName();
    }

    private void ask(CommandSender sender, String label, String descriptionKey, Runnable action, Object... placeholders) {
        this.pending.put(key(sender), new Pending(descriptionKey, action, System.currentTimeMillis() + CONFIRM_MILLIS));
        this.send(sender, descriptionKey, placeholders);
        this.raw(sender, "confirm-hint", "%label%", label);
    }

    @Override
    protected void run(CommandSender sender, String label, String[] args) {
        String action = args.length == 0 ? "help" : args[0].toLowerCase(Locale.ROOT);
        switch (action) {
            case "reload" -> {
                this.plugin.reload();
                this.send(sender, "reloaded");
            }
            case "info" -> this.info(sender);
            case "network", "servers", "net" -> this.network(sender);
            case "currencies" -> {
                this.send(sender, "currencies-header");
                for (Currency currency : this.plugin.service().currencyManager().all()) {
                    this.raw(sender, "currencies-line", "%id%", currency.id(), "%name%", currency.namePlural(),
                            "%primary%", currency.primary() ? this.plugin.lang().raw(this.plugin.lang().languageOf(sender), "word-primary") : "",
                            "%mode%", this.plugin.lang().raw(this.plugin.lang().languageOf(sender), currency.perWorldGroup() ? "word-per-map" : "word-global"),
                            "%start%", currency.format(currency.defaultStartingBalance()));
                }
            }
            case "groups", "maps" -> {
                this.send(sender, "groups-header");
                for (String group : this.plugin.service().groups().names()) {
                    List<String> worlds = this.plugin.service().groups().worlds(group);
                    this.raw(sender, "groups-line", "%map%", group, "%name%", this.plugin.groupDisplayName(group),
                            "%worlds%", worlds.isEmpty() ? this.plugin.lang().raw(this.plugin.lang().languageOf(sender), "word-other-worlds") : String.join(", ", worlds));
                }
            }
            case "reset", "wipe" -> this.reset(sender, label, args);
            case "confirm" -> {
                Pending request = this.pending.remove(key(sender));
                if (request == null || request.expires() < System.currentTimeMillis()) {
                    this.send(sender, "confirm-nothing");
                } else {
                    request.action().run();
                }
            }
            case "cancel" -> this.send(sender, this.pending.remove(key(sender)) != null ? "confirm-cancelled" : "confirm-nothing");
            case "startbalance", "start" -> this.startBalance(sender, label, args);
            case "import" -> this.importData(sender, label, args);
            case "history" -> {
                if (args.length < 2) {
                    this.send(sender, "usage-history", "%label%", label);
                    return;
                }
                String[] ecoArgs = new String[args.length];
                ecoArgs[0] = "history";
                System.arraycopy(args, 1, ecoArgs, 1, args.length - 1);
                EcoCommand.execute(this.plugin, sender, label, ecoArgs, null);
            }
            case "hide", "unhide" -> {
                if (args.length < 2) {
                    this.send(sender, "usage-hide", "%label%", label);
                    return;
                }
                boolean hide = action.equals("hide");
                this.async(() -> {
                    EcoService.OfflineTarget target = this.plugin.service().find(args[1]);
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", args[1]);
                        return;
                    }
                    this.plugin.service().accounts().setHiddenFromTop(target.uuid(), hide);
                    this.send(sender, hide ? "top-hidden" : "top-shown", "%player%", target.name());
                    Player online = org.bukkit.Bukkit.getPlayer(target.uuid());
                    if (!hide && online != null && online.hasPermission("ibeconomy.top.exempt")) {
                        // право снова скроет игрока — подсказываем, что убрать / the permission would hide them again
                        this.send(sender, "top-still-exempt", "%player%", target.name());
                        this.plugin.service().accounts().setHiddenByPermission(target.uuid(), true);
                    }
                });
            }
            case "open" -> this.openFor(sender, label, args);
            case "update", "updates", "version" -> this.plugin.extras().updateChecker().manual(sender);
            case "welcome", "motd", "greeting" -> {
                // 1.1.5: показать приветствие себе или о другом игроке / show the greeting for yourself or about another player
                Player target = args.length >= 2 ? org.bukkit.Bukkit.getPlayerExact(args[1]) : sender instanceof Player self ? self : null;
                if (target == null) {
                    if (args.length >= 2) {
                        this.send(sender, "player-not-found", "%player%", args[1]);
                    } else {
                        this.send(sender, "players-only");
                    }
                } else {
                    this.plugin.extras().welcome().show(sender, target);
                }
            }
            case "holo", "hologram", "holograms" -> this.plugin.extras().holograms().handle(sender, label + " holo",
                    java.util.Arrays.copyOfRange(args, 1, args.length));
            case "language", "lang" -> {
                // 1.5.0: язык плагина одной командой / the plugin's language with one command
                if (args.length > 1) {
                    if (!this.plugin.extras().editor().setLanguage(sender, args[1])) {
                        this.send(sender, "language-usage", "%label%", label);
                    }
                } else if (sender instanceof Player player) {
                    this.plugin.extras().editor().openLanguages(player);
                } else {
                    this.send(sender, "language-usage", "%label%", label);
                }
            }
            case "search", "find" -> {
                // 1.5.7: поиск по настройкам / settings search
                if (sender instanceof Player player) {
                    this.plugin.extras().editor().search(player, String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)));
                } else {
                    this.send(sender, "players-only");
                }
            }
            case "editor", "edit", "setup", "wizard" -> {
                // 1.5.0: правка цен, наборов и функций мышкой; мастер первой настройки / the in-game editor; the setup wizard
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                } else if (action.startsWith("edit") && args.length > 1 && args[1].equalsIgnoreCase("undo")) {
                    this.plugin.extras().editor().undo(player); // 1.5.6: кнопка «Вернуть» в чате / the undo button in the chat
                } else if (action.startsWith("edit") && args.length > 1 && args[1].equalsIgnoreCase("redo")) {
                    this.plugin.extras().editor().redo(player); // 1.5.7: снова сделать отменённое / do the undone again
                } else if (action.startsWith("edit") && args.length > 1 && args[1].equalsIgnoreCase("mine")) {
                    this.plugin.extras().editor().openMine(player); // 1.5.6: кнопки в чате после двух углов / chat buttons after two corners
                } else if (action.startsWith("edit") && args.length > 1 && args[1].equalsIgnoreCase("arena")) {
                    this.plugin.extras().editor().newArena(player, false); // 1.6.0: углы отмечены — новая арена / the corners are marked — a new arena
                } else if (action.startsWith("edit") && args.length > 1 && args[1].equalsIgnoreCase("duel")) {
                    this.plugin.extras().editor().newArena(player, true);
                } else if (action.startsWith("edit") && args.length > 1 && args[1].equalsIgnoreCase("arenas")) {
                    this.plugin.extras().editor().arenas(player); // 1.6.0: список арен / the list of arenas
                } else if (action.startsWith("edit") && args.length > 1 && args[1].equalsIgnoreCase("realty")) {
                    this.plugin.extras().editor().openRealty(player);
                } else if (action.startsWith("edit") && args.length > 1 && args[1].equalsIgnoreCase("resize")) {
                    this.plugin.extras().editor().resume(player); // 1.5.7: новые углы отмечены / the new corners are marked
                } else if (action.startsWith("edit")) {
                    this.plugin.extras().editor().open(player);
                } else {
                    this.plugin.extras().setup().open(player);
                }
            }
            case "menu" -> { // 1.6.2: меню карты, как /ibm; игроки — /ibe players / the map's menu, as /ibm; the players are /ibe players
                if (sender instanceof Player player) {
                    if (!this.plugin.extras().customMenus().openHome(player)) {
                        this.plugin.extras().mainMenu().open(player, false);
                    }
                } else {
                    this.send(sender, "players-only");
                }
            }
            case "players" -> {
                if (sender instanceof Player player) {
                    com.igrobar.ibeconomy.feature.AdminMenu.openPlayers(this.plugin, player);
                } else {
                    this.send(sender, "players-only");
                }
            }
            // 1.5.1
            case "doctor", "check" -> this.plugin.tasks().global(() -> com.igrobar.ibeconomy.extra.Doctor.run(this.plugin, sender, label));
            case "report" -> this.async(() -> {
                String text = this.plugin.extras().dailyReport().text();
                for (String line : text.split("\n")) {
                    sender.sendMessage(line);
                }
                if (args.length > 1 && args[1].equalsIgnoreCase("discord")) {
                    this.plugin.discord().send(text);
                }
            });
            case "backup" -> this.async(() -> {
                try {
                    java.io.File file = this.plugin.backups().export();
                    this.send(sender, "backup-done", "%file%", file.getName());
                    if (this.plugin.backups().fullOn()) {
                        java.io.File full = this.plugin.backups().full();
                        this.send(sender, "backup-full-done", "%file%", full.getName(), "%size%", String.format(java.util.Locale.ROOT, "%.1f", full.length() / 1048576.0));
                    }
                    if (this.plugin.mysqlFiles().on()) {
                        this.send(sender, "backup-mysql-done", "%count%", String.valueOf(this.plugin.mysqlFiles().sync()), "%label%", label);
                    }
                    this.plugin.audit(sender.getName() + " made a backup " + file.getName());
                } catch (Exception exception) {
                    this.send(sender, "error", "%error%", exception.getMessage());
                }
            });
            case "backups" -> {
                List<String> names = this.plugin.backups().names();
                this.send(sender, "backup-list", "%list%", names.isEmpty() ? "-" : String.join(", ", names.subList(0, Math.min(10, names.size()))));
            }
            case "restore" -> this.restore(sender, label, args);
            case "freeze", "unfreeze" -> {
                if (args.length < 2) {
                    this.send(sender, "usage-freeze", "%label%", label);
                    return;
                }
                boolean freeze = action.equals("freeze");
                this.async(() -> {
                    EcoService.OfflineTarget target = this.plugin.service().find(args[1]);
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", args[1]);
                        return;
                    }
                    try {
                        this.plugin.guard().setFrozen(target.uuid(), freeze, "by " + sender.getName());
                    } catch (SQLException exception) {
                        this.send(sender, "error", "%error%", exception.getMessage());
                        return;
                    }
                    this.send(sender, freeze ? "protection-frozen-done" : "protection-unfrozen-done", "%player%", target.name());
                    this.plugin.audit(sender.getName() + (freeze ? " froze " : " unfroze ") + target.name());
                });
            }
            case "frozen" -> {
                List<String> names = new ArrayList<>();
                for (java.util.UUID uuid : this.plugin.guard().frozen()) {
                    String name = org.bukkit.Bukkit.getOfflinePlayer(uuid).getName();
                    names.add(name == null ? uuid.toString() : name);
                }
                this.send(sender, "protection-frozen-list", "%list%", names.isEmpty() ? "-" : String.join(", ", names));
            }
            default -> this.send(sender, "help-admin", "%label%", label);
        }
    }

    // ------------------------------------------------------------------ backups

    private void restore(CommandSender sender, String label, String[] args) {
        if (args.length < 2) {
            this.send(sender, "usage-restore", "%label%", label);
            return;
        }
        if (args[1].equalsIgnoreCase("cancel")) {
            try {
                com.igrobar.ibeconomy.feature.FullBackup.order(this.plugin.getDataFolder(), null);
                this.send(sender, "restore-full-cancelled");
            } catch (java.io.IOException exception) {
                this.send(sender, "error", "%error%", exception.getMessage());
            }
            return;
        }
        if (args[1].equalsIgnoreCase("mysql")) {
            this.restoreMysql(sender, label, args);
            return;
        }
        java.io.File file = new java.io.File(this.plugin.backups().folder(), args[1]);
        if (!file.isFile() || args[1].contains("/") || args[1].contains("\\") || args[1].contains("..")) {
            this.send(sender, "backup-not-found", "%file%", args[1]);
            return;
        }
        if (args[1].endsWith(".zip")) { // 1.6.0: полная копия возвращается при запуске / a full copy is brought back at a start
            if (!com.igrobar.ibeconomy.feature.FullBackup.good(file)) {
                this.send(sender, "backup-not-found", "%file%", args[1]);
                return;
            }
            this.ask(sender, label, "restore-full-ask", () -> {
                try {
                    com.igrobar.ibeconomy.feature.FullBackup.order(this.plugin.getDataFolder(), file.getName());
                    this.send(sender, "restore-full-ready", "%file%", file.getName(), "%label%", label);
                    this.plugin.audit(sender.getName() + " ordered a full restore from " + file.getName());
                } catch (java.io.IOException exception) {
                    this.send(sender, "error", "%error%", exception.getMessage());
                }
            }, "%file%", file.getName());
            return;
        }
        this.async(() -> {
            List<com.igrobar.ibeconomy.storage.Rows.Balance> rows;
            try {
                rows = com.igrobar.ibeconomy.feature.Backups.read(file);
            } catch (java.io.IOException exception) {
                this.send(sender, "error", "%error%", exception.getMessage());
                return;
            }
            this.ask(sender, label, "restore-ask", () -> this.async(() -> {
                try {
                    // Сначала свежая копия текущего состояния — восстановление можно откатить.
                    this.plugin.backups().export();
                    int done = this.plugin.service().accounts().restore(rows, sender.getName());
                    this.plugin.top().refreshAll();
                    this.send(sender, "restore-done", "%count%", String.valueOf(done), "%file%", file.getName());
                    this.plugin.audit(sender.getName() + " restored " + done + " balances from " + file.getName());
                } catch (Exception exception) {
                    this.send(sender, "error", "%error%", exception.getMessage());
                }
            }), "%file%", file.getName(), "%count%", String.valueOf(rows.size()));
        });
    }

    /** 1.6.0: файлы из копии в MySQL: список или возврат при запуске. / Files from the copy in MySQL: the list, or bringing one back at a start. */
    private void restoreMysql(CommandSender sender, String label, String[] args) {
        var files = this.plugin.mysqlFiles();
        if (!files.mysql()) {
            this.send(sender, "restore-mysql-off");
            return;
        }
        this.async(() -> {
            try {
                var copies = files.copies();
                if (copies.isEmpty()) {
                    this.send(sender, "restore-mysql-none", "%label%", label);
                    return;
                }
                if (args.length < 3) {
                    this.send(sender, "restore-mysql-list");
                    for (var copy : copies.subList(0, Math.min(15, copies.size()))) {
                        this.raw(sender, "restore-mysql-line", "%time%", com.igrobar.ibeconomy.feature.MysqlFiles.time(copy.at()),
                                "%count%", String.valueOf(copy.files()), "%label%", label, "%server%", copy.server());
                    }
                    return;
                }
                var chosen = copies.stream().filter(copy -> copy.server().equalsIgnoreCase(args[2])).findFirst().orElse(null);
                if (chosen == null) {
                    this.send(sender, "backup-not-found", "%file%", args[2]);
                    return;
                }
                this.ask(sender, label, "restore-mysql-ask", () -> this.async(() -> {
                    try {
                        java.io.File zip = files.zip(chosen.server());
                        com.igrobar.ibeconomy.feature.FullBackup.order(this.plugin.getDataFolder(), zip.getName());
                        this.send(sender, "restore-full-ready", "%file%", zip.getName(), "%label%", label);
                        this.plugin.audit(sender.getName() + " ordered a restore of files from MySQL: " + chosen.server());
                    } catch (Exception exception) {
                        this.send(sender, "error", "%error%", exception.getMessage());
                    }
                }), "%server%", chosen.server(), "%time%", com.igrobar.ibeconomy.feature.MysqlFiles.time(chosen.at()), "%count%", String.valueOf(chosen.files()));
            } catch (SQLException exception) {
                this.send(sender, "error", "%error%", exception.getMessage());
            }
        });
    }

    private void info(CommandSender sender) {
        var service = this.plugin.service();
        String provider = service.accounts().external() == null ? "IB Economy" : service.accounts().external().pluginName();
        this.send(sender, "info", "%version%", this.plugin.getDescription().getVersion(), "%provider%", provider,
                "%storage%", this.plugin.settings().storageType, "%currencies%", String.join(", ", service.currencyManager().ids()),
                "%maps%", String.join(", ", service.groups().names()), "%platform%", this.plugin.platformName(),
                "%cached%", String.valueOf(service.accounts().cachedAccounts().size()));
        var network = this.plugin.network();
        if (network == null) {
            this.raw(sender, this.plugin.settings().networkEnabled ? "info-network-failed" : "info-network-off");
        } else {
            String name = this.plugin.settings().networkServerName;
            this.raw(sender, "info-network-on", "%server%", name == null || name.isBlank() ? "?" : name, "%sync%", network.syncName());
        }
    }

    /** 1.5.2: какие серверы сети видит этот. / Which network servers this one sees. */
    private void network(CommandSender sender) {
        var network = this.plugin.network();
        if (network == null) {
            this.raw(sender, this.plugin.settings().networkEnabled ? "info-network-failed" : "info-network-off");
            return;
        }
        var peers = network.known();
        this.send(sender, "net-title", "%count%", String.valueOf(1 + peers.stream().filter(network::alive).count()), "%sync%", network.syncName());
        this.raw(sender, "net-self", "%server%", network.serverName(), "%version%", this.plugin.getDescription().getVersion(),
                "%players%", String.valueOf(org.bukkit.Bukkit.getOnlinePlayers().size()), "%maps%", this.mapNames(network.ownMaps(), sender));
        for (var peer : peers) {
            if (network.alive(peer)) {
                this.raw(sender, "net-peer", "%server%", peer.name(), "%version%", peer.version(), "%players%", String.valueOf(peer.total()),
                        "%maps%", this.mapNames(peer.maps(), sender));
            } else {
                this.raw(sender, "net-dead", "%server%", peer.name(), "%time%", String.valueOf(Math.max(1, (network.now() - peer.seen()) / 60_000L)));
            }
        }
        if (peers.isEmpty()) {
            this.raw(sender, "net-alone");
        }
        if (network.sameName()) {
            this.raw(sender, "doc-net-name", "%server%", network.serverName());
        }
        this.raw(sender, network.leader() ? "net-leader" : "net-not-leader");
    }

    private String mapNames(List<String> maps, CommandSender viewer) {
        return maps.isEmpty() ? "-" : String.join(", ", maps.stream().map(map -> this.plugin.groupDisplayName(map, viewer)).toList());
    }

    /** /ibe import sqlite: data.db → MySQL, одной транзакцией. / data.db → MySQL, in one transaction. */
    private void importSqlite(CommandSender sender, String label) {
        File file = new File(this.plugin.getDataFolder(), "data.db");
        if (this.plugin.settings().storageType.equals("sqlite")) {
            this.send(sender, "import-sqlite-need");
            return;
        }
        if (!file.isFile()) {
            this.send(sender, "import-not-found", "%path%", file.getPath());
            return;
        }
        this.ask(sender, label, "import-sqlite-ask", () -> this.async(() -> {
            try {
                var moved = com.igrobar.ibeconomy.storage.SqliteMove.run(file, this.plugin.settings().tablePrefix, this.plugin.service().accounts().storage());
                // второй раз те же данные не перенести: файл переименован / the same data can't be moved twice: the file is renamed
                if (!file.renameTo(new File(file.getParentFile(), "data.db.moved-to-mysql"))) {
                    this.plugin.getLogger().warning("data.db could not be renamed: delete it or move it away, do not import it twice");
                }
                this.plugin.service().accounts().reloadAll();
                this.send(sender, "import-sqlite-done", "%players%", String.valueOf(moved.get("players")), "%balances%", String.valueOf(moved.get("balances")),
                        "%records%", String.valueOf(moved.get("records")));
                this.plugin.audit(sender.getName() + " moved data.db to MySQL: " + moved);
            } catch (SQLException exception) {
                this.send(sender, "error", "%error%", exception.getMessage());
            }
        }));
    }

    // ------------------------------------------------------------------ reset

    private void reset(CommandSender sender, String label, String[] args) {
        if (args.length < 4) {
            this.send(sender, "usage-reset", "%label%", label);
            return;
        }
        Currency currency = this.plugin.service().currencyManager().get(args[1]);
        if (currency == null) {
            this.send(sender, "unknown-currency", "%input%", args[1], "%currencies%", String.join(", ", this.plugin.service().currencyManager().ids()));
            return;
        }
        boolean force = args.length > 4 && args[4].equalsIgnoreCase("--force");
        if (currency.protectedFromWipes() && !force) {
            this.send(sender, "reset-protected", "%currency%", currency.namePlural(), "%label%", label);
            return;
        }
        BigDecimal parsed = Money.parse(args[3]);
        if (parsed == null) {
            this.send(sender, "invalid-amount", "%input%", args[3]);
            return;
        }
        BigDecimal amount = currency.scale(parsed);
        String groupInput = args[2];
        this.async(() -> {
            Set<String> groups = new LinkedHashSet<>();
            try {
                if (groupInput.equalsIgnoreCase("all")) {
                    groups.addAll(this.plugin.service().accounts().storage().groupsOf(currency.id()));
                    if (currency.perWorldGroup()) {
                        groups.addAll(this.plugin.service().groups().names());
                    } else {
                        groups.add(Currency.GLOBAL_GROUP);
                    }
                } else if (!currency.perWorldGroup()) {
                    groups.add(Currency.GLOBAL_GROUP);
                } else {
                    String group = this.plugin.service().groups().resolve(groupInput);
                    if (group == null) {
                        this.send(sender, "unknown-map", "%input%", groupInput, "%maps%", String.join(", ", this.plugin.service().groups().names()));
                        return;
                    }
                    groups.add(group);
                }
                this.plugin.service().accounts().flush();
                int players = 0;
                for (String group : groups) {
                    players += this.plugin.service().accounts().storage().holders(currency.id(), group).size();
                }
                int count = players;
                this.ask(sender, label, "reset-preview", () -> this.async(() -> this.doReset(sender, currency, groups, amount)),
                        "%currency%", currency.namePlural(), "%maps%", String.join(", ", groups), "%amount%", currency.format(amount),
                        "%count%", String.valueOf(count));
            } catch (SQLException exception) {
                this.send(sender, "error", "%error%", exception.getMessage());
            }
        });
    }

    private void doReset(CommandSender sender, Currency currency, Set<String> groups, BigDecimal amount) {
        com.igrobar.ibeconomy.extra.Wipe.run(this.plugin, sender, sender.getName(), currency, groups, amount); // 1.5.1: тот же вайп и у расписания / shared with the schedule
    }

    // ------------------------------------------------------------------ start balance

    private void startBalance(CommandSender sender, String label, String[] args) {
        if (args.length < 4) {
            this.send(sender, "usage-startbalance", "%label%", label);
            return;
        }
        Currency currency = this.plugin.service().currencyManager().get(args[1]);
        if (currency == null) {
            this.send(sender, "unknown-currency", "%input%", args[1], "%currencies%", String.join(", ", this.plugin.service().currencyManager().ids()));
            return;
        }
        String group = currency.perWorldGroup() ? this.plugin.service().groups().resolve(args[2]) : Currency.GLOBAL_GROUP;
        if (group == null) {
            this.send(sender, "unknown-map", "%input%", args[2], "%maps%", String.join(", ", this.plugin.service().groups().names()));
            return;
        }
        BigDecimal value = null;
        if (!args[3].equalsIgnoreCase("default")) {
            value = Money.parse(args[3]);
            if (value == null) {
                this.send(sender, "invalid-amount", "%input%", args[3]);
                return;
            }
        }
        this.plugin.setStartingBalance(currency, group, value);
        Currency updated = this.plugin.service().currencyManager().get(currency.id());
        this.send(sender, "startbalance-set", "%currency%", updated.namePlural(), "%map%", this.plugin.groupDisplayName(group, sender),
                "%amount%", updated.format(updated.startingBalance(group)));
        this.plugin.audit(sender.getName() + " startbalance " + currency.id() + " " + group + " " + (value == null ? "default" : value.toPlainString()));
    }

    // ------------------------------------------------------------------ import

    private void importData(CommandSender sender, String label, String[] args) {
        if (args.length < 2) {
            this.send(sender, "usage-import", "%label%", label);
            return;
        }
        String source = args[1].toLowerCase(Locale.ROOT);
        File plugins = this.plugin.getDataFolder().getParentFile();
        var currencies = this.plugin.service().currencyManager();
        switch (source) {
            case "sqlite", "data.db" -> this.importSqlite(sender, label);
            case "easyeco" -> {
                // /ibe import easyeco [наша валюта] [валюта EasyEco]
                Currency target = args.length > 2 ? currencies.get(args[2]) : currencies.primary();
                if (target == null) {
                    this.send(sender, "unknown-currency", "%input%", args[2], "%currencies%", String.join(", ", currencies.ids()));
                    return;
                }
                File database = new File(plugins, "EasyEco/database.db");
                if (!database.isFile()) {
                    this.send(sender, "import-not-found", "%path%", database.getPath());
                    return;
                }
                this.async(() -> {
                    try {
                        List<String> available = Importer.easyEcoCurrencies(database);
                        String ecoCurrency = args.length > 3 ? args[3] : (available.contains(target.id()) ? target.id()
                                : available.isEmpty() ? "dollars" : available.get(0));
                        List<Importer.Entry> entries = Importer.easyEco(database, ecoCurrency);
                        Map<String, List<String>> ecoGroups = Importer.easyEcoGroups(new File(plugins, "EasyEco/config.yml"));
                        boolean copyGroups = this.plugin.service().groups().asMap().isEmpty() && !ecoGroups.isEmpty();
                        this.preview(sender, label, "EasyEco (" + ecoCurrency + ")", target, entries, null, copyGroups ? ecoGroups : null);
                    } catch (SQLException exception) {
                        this.send(sender, "error", "%error%", exception.getMessage());
                    }
                });
            }
            case "essentials" -> {
                Currency target = args.length > 2 ? currencies.get(args[2]) : currencies.primary();
                if (target == null) {
                    this.send(sender, "unknown-currency", "%input%", args[2], "%currencies%", String.join(", ", currencies.ids()));
                    return;
                }
                String group = args.length > 3 ? this.plugin.service().groups().resolve(args[3]) : null;
                File userdata = new File(plugins, "Essentials/userdata");
                if (!userdata.isDirectory()) {
                    this.send(sender, "import-not-found", "%path%", userdata.getPath());
                    return;
                }
                this.async(() -> this.preview(sender, label, "EssentialsX", target, Importer.essentials(userdata), group, null));
            }
            case "playerpoints" -> {
                Currency target = args.length > 2 ? currencies.get(args[2]) : null;
                if (target == null) {
                    this.send(sender, "usage-import", "%label%", label);
                    return;
                }
                File database = new File(plugins, "PlayerPoints/playerpoints.db");
                if (!database.isFile()) {
                    this.send(sender, "import-not-found", "%path%", database.getPath());
                    return;
                }
                this.async(() -> {
                    try {
                        this.preview(sender, label, "PlayerPoints", target, Importer.playerPoints(database), null, null);
                    } catch (SQLException exception) {
                        this.send(sender, "error", "%error%", exception.getMessage());
                    }
                });
            }
            case "cmi", "xconomy", "tne", "theneweconomy" -> {
                // /ibe import cmi|xconomy|tne [наша валюта] [карта] [валюта в их базе]
                Currency target = args.length > 2 ? currencies.get(args[2]) : currencies.primary();
                if (target == null) {
                    this.send(sender, "unknown-currency", "%input%", args[2], "%currencies%", String.join(", ", currencies.ids()));
                    return;
                }
                String group = args.length > 3 ? this.plugin.service().groups().resolve(args[3]) : null;
                String theirCurrency = args.length > 4 ? args[4] : null;
                String folderName = switch (source) {
                    case "cmi" -> "CMI";
                    case "xconomy" -> "XConomy";
                    default -> "TheNewEconomy";
                };
                List<String> tables = switch (source) {
                    case "cmi" -> List.of("users", "CMI_users");
                    case "xconomy" -> List.of("xconomy");
                    default -> List.of("ecoholdings", "tne_holdings", "holdings", "ecobalances", "tne_balances");
                };
                File folder = new File(plugins, folderName);
                if (source.startsWith("t") && !folder.isDirectory()) {
                    folder = new File(plugins, "TNE");
                }
                File finalFolder = folder;
                this.async(() -> {
                    List<File> files = Importer.sqliteFiles(finalFolder);
                    Importer.Detected found = null;
                    for (File file : files) {
                        try {
                            Importer.Detected detected = Importer.detect(file, tables, theirCurrency);
                            if (detected != null && (found == null || detected.entries().size() > found.entries().size())) {
                                found = detected;
                            }
                        } catch (SQLException exception) {
                            // не та база / not the right database
                        }
                    }
                    if (found == null) {
                        // MySQL или H2 — читаем через их Vault, пока плагин стоит / MySQL or H2 — read through their Vault while installed
                        this.send(sender, "import-detect-failed", "%plugin%", folderName, "%path%", finalFolder.getPath(), "%label%", label);
                        return;
                    }
                    this.preview(sender, label, folderName + " (" + found.where() + ")", target, found.entries(), group, null);
                });
            }
            case "shopgui", "shopguiplus", "shopgui+", "economyshopgui", "eshopgui" -> this.importShops(sender, label, source.startsWith("shopgui"), plugins);
            case "vault" -> {
                // /ibe import vault <плагин> [наша валюта] [карта]
                if (args.length < 3) {
                    this.send(sender, "usage-import", "%label%", label);
                    return;
                }
                Currency target = args.length > 3 ? currencies.get(args[3]) : currencies.primary();
                String group = args.length > 4 ? this.plugin.service().groups().resolve(args[4]) : null;
                Object provider = this.plugin.vaultProvider(args[2]);
                if (provider == null || target == null) {
                    this.send(sender, "import-no-provider", "%plugin%", args[2]);
                    return;
                }
                this.collectVault(sender, label, args[2], provider, target, group);
            }
            default -> this.send(sender, "usage-import", "%label%", label);
        }
    }

    /** 1.5.1: магазины ShopGUI+ / EconomyShopGUI → menus/. / 1.5.1: ShopGUI+ / EconomyShopGUI shops → menus/. */
    private void importShops(CommandSender sender, String label, boolean shopGui, File plugins) {
        File folder = null;
        for (String name : shopGui ? List.of("ShopGUIPlus", "ShopGUI+") : List.of("EconomyShopGUI-Premium", "EconomyShopGUI")) {
            if (new File(plugins, name + "/shops").isDirectory()) {
                folder = new File(plugins, name);
                break;
            }
        }
        if (folder == null) {
            this.send(sender, "import-not-found", "%path%", (shopGui ? "plugins/ShopGUIPlus" : "plugins/EconomyShopGUI") + "/shops");
            return;
        }
        File found = folder;
        this.async(() -> {
            var result = shopGui ? com.igrobar.ibeconomy.extra.ShopImport.shopGui(found) : com.igrobar.ibeconomy.extra.ShopImport.economyShopGui(found);
            if (result.categories.isEmpty()) {
                this.send(sender, "import-shops-none", "%path%", found.getName() + "/shops");
                return;
            }
            for (var category : result.categories) {
                this.raw(sender, "import-shops-line", "%name%", category.title(), "%count%", String.valueOf(category.goods().size()));
            }
            if (!result.skipped.isEmpty()) {
                this.raw(sender, "import-shops-skipped", "%count%", String.valueOf(result.skipped.size()),
                        "%list%", String.join(", ", result.skipped.subList(0, Math.min(8, result.skipped.size()))) + (result.skipped.size() > 8 ? "…" : ""));
            }
            for (String loop : result.loops.subList(0, Math.min(10, result.loops.size()))) {
                this.raw(sender, "import-shops-loop", "%item%", loop);
            }
            String prefix = shopGui ? "shopgui" : "eshop";
            this.ask(sender, label, "import-shops-preview", () -> this.async(() -> {
                try {
                    com.igrobar.ibeconomy.extra.ShopImport.write(new File(this.plugin.getDataFolder(), "menus"), com.igrobar.ibeconomy.extra.ShopImport.menus(prefix, result));
                    this.plugin.audit(sender.getName() + " imported shops from " + found.getName() + ": " + result.goods());
                    this.plugin.tasks().global(() -> {
                        this.plugin.reload();
                        this.send(sender, "import-shops-done", "%menu%", prefix, "%count%", String.valueOf(result.categories.size()));
                    });
                } catch (java.io.IOException exception) {
                    this.send(sender, "error", "%error%", exception.getMessage());
                }
            }), "%shops%", String.valueOf(result.categories.size()), "%count%", String.valueOf(result.goods()));
        });
    }

    /** Читает балансы через чужой Vault понемногу в основном потоке. */
    private void collectVault(CommandSender sender, String label, String pluginName, Object provider, Currency target, String group) {
        OfflinePlayer[] players = Bukkit.getOfflinePlayers();
        List<Importer.Entry> entries = new ArrayList<>();
        this.send(sender, "import-reading", "%count%", String.valueOf(players.length));
        int[] index = {0};
        Runnable[] step = new Runnable[1];
        step[0] = () -> {
            int end = Math.min(players.length, index[0] + 200);
            for (; index[0] < end; index[0]++) {
                OfflinePlayer player = players[index[0]];
                try {
                    double balance = com.igrobar.ibeconomy.hook.VaultHook.importBalance(provider, player);
                    entries.add(new Importer.Entry(player.getUniqueId(), player.getName(), null, BigDecimal.valueOf(balance)));
                } catch (Throwable ignored) {
                    // у этого игрока нет счёта
                }
            }
            if (index[0] < players.length) {
                this.plugin.tasks().globalLater(step[0], 1L);
            } else {
                this.async(() -> this.preview(sender, label, pluginName, target, entries, group, null));
            }
        };
        this.plugin.tasks().global(step[0]);
    }

    private void preview(CommandSender sender, String label, String source, Currency target, List<Importer.Entry> entries, String group,
                         Map<String, List<String>> copyGroups) {
        BigDecimal sum = BigDecimal.ZERO;
        for (Importer.Entry entry : entries) {
            sum = sum.add(entry.balance());
        }
        this.ask(sender, label, copyGroups == null ? "import-preview" : "import-preview-groups",
                () -> this.async(() -> this.plugin.applyImport(sender, source, target, entries, group, copyGroups)),
                "%source%", source, "%count%", String.valueOf(entries.size()), "%currency%", target.namePlural(),
                "%sum%", target.format(sum), "%maps%", copyGroups == null ? "" : String.join(", ", copyGroups.keySet()));
    }

    /**
     * /ibe open &lt;игрок&gt; &lt;top|history|bank|shop|команда...&gt; — открыть меню игроку (для NPC, голограмм, кнопок).
     * /ibe open &lt;player&gt; &lt;top|history|bank|shop|command...&gt; — opens a menu for a player (NPCs, holograms, buttons).
     */
    private void openFor(CommandSender sender, String label, String[] args) {
        if (!sender.hasPermission("ibeconomy.open")) {
            this.send(sender, "no-permission");
            return;
        }
        if (args.length < 3) {
            this.send(sender, "usage-open", "%label%", label);
            return;
        }
        Player target = org.bukkit.Bukkit.getPlayerExact(args[1]);
        if (target == null) {
            this.send(sender, "player-not-found", "%player%", args[1]);
            return;
        }
        String what = String.join(" ", java.util.Arrays.copyOfRange(args, 2, args.length));
        this.plugin.tasks().player(target, () -> {
            // bank, top, history, shop, pay, daily, lottery, goals, realty, privat-shop, exchange, toprewards, bounty, sell,
            // trader:<id>, command:<...>, console:<...>; иначе — команда плагина от имени игрока / otherwise a command as the player
            String action = what.toLowerCase(Locale.ROOT).equals("baltop") ? "top" : what.toLowerCase(Locale.ROOT).equals("donateshop") ? "shop" : what;
            if (action.toLowerCase(Locale.ROOT).startsWith("trader ")) {
                action = "trader:" + action.substring(7).trim();
            }
            if (!com.igrobar.ibeconomy.extra.Actions.valid(action) || !com.igrobar.ibeconomy.extra.Actions.run(this.plugin, target, action)) {
                target.performCommand(what);
            }
        });
    }

    @Override
    protected List<String> complete(CommandSender sender, String[] args) {
        if (args.length == 1) {
            return List.of("help", "reload", "info", "network", "currencies", "groups", "reset", "confirm", "cancel", "startbalance", "import", "history", "hide", "unhide", "menu", "players", "backup", "backups", "restore", "freeze", "unfreeze", "frozen", "open", "holo", "update", "welcome", "editor", "search", "setup", "language", "doctor", "report");
        }
        if (args[0].equalsIgnoreCase("holo")) {
            return this.plugin.extras().holograms().complete(java.util.Arrays.copyOfRange(args, 1, args.length));
        }
        if (args[0].equalsIgnoreCase("language") || args[0].equalsIgnoreCase("lang")) {
            return args.length == 2 ? com.igrobar.ibeconomy.extra.Editor.languageIds() : List.of();
        }
        if (args[0].equalsIgnoreCase("open")) {
            if (args.length == 2) {
                return players();
            }
            return args.length == 3 ? com.igrobar.ibeconomy.extra.Actions.complete(this.plugin, args[2]) : List.of();
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        var currencies = this.plugin.service().currencyManager();
        var groups = this.plugin.service().groups();
        switch (action) {
            case "reset", "wipe", "startbalance", "start" -> {
                if (args.length == 2) {
                    return currencies.ids();
                }
                if (args.length == 3) {
                    List<String> options = new ArrayList<>(groups.names());
                    if (!action.startsWith("start")) {
                        options.add("all");
                    }
                    return options;
                }
                if (args.length == 4) {
                    return action.startsWith("start") ? List.of("0", "500", "default") : List.of("0", "500");
                }
            }
            case "import" -> {
                if (args.length == 2) {
                    return List.of("sqlite", "easyeco", "essentials", "playerpoints", "cmi", "xconomy", "tne", "vault", "shopgui", "economyshopgui");
                }
                if (args[1].equalsIgnoreCase("vault") && args.length == 3) {
                    return this.plugin.vaultProviderNames();
                }
                return currencies.ids();
            }
            case "history", "hide", "unhide", "freeze", "unfreeze", "welcome" -> {
                return args.length == 2 ? players() : List.of();
            }
            case "report" -> {
                return args.length == 2 ? List.of("discord") : List.of();
            }
            case "restore" -> {
                if (args.length == 3) {
                    return args[1].equalsIgnoreCase("mysql") ? this.plugin.mysqlFiles().names() : List.of();
                }
                if (args.length != 2) {
                    return List.of();
                }
                List<String> files = new ArrayList<>(this.plugin.backups().names());
                if (this.plugin.mysqlFiles().mysql()) {
                    files.add(0, "mysql");
                }
                files.add("cancel");
                return files;
            }
            default -> {
                return List.of();
            }
        }
        return List.of();
    }
}

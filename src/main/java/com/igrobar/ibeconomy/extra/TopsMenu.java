package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.4: окно топов /tops (game/tops.yml): деньги, заработок, убийства, время в игре, кланы; период и карта переключаются кнопками, внизу —
 * своё место.
 * 1.5.4: the tops window /tops (game/tops.yml): money, earnings, kills, play time, clans; buttons switch the period and the map, the player's own
 * place is at the bottom.
 */
public final class TopsMenu extends Feature {
    static final List<String> KINDS = List.of("money", "earned", "kills", "arena", "duels", "online", "clans");
    private static final int[] CELLS = {10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43};
    private static final int FAR = 500;

    private record Loaded(List<Rows.Top> rows, long at) {
    }

    private final Map<String, Loaded> cache = new ConcurrentHashMap<>();

    public TopsMenu(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "tops-menu";
    }

    @Override
    protected String ownFile() {
        return "tops.yml";
    }

    @Override
    protected void reloaded() {
        this.cache.clear();
        this.addKinds();
    }

    /** 1.6.0, один раз: вкладки арены и дуэлей дописываются в прежний файл; видны они, только когда арены есть. / Once: the arena and duel tabs are added to a former file; they show only when there are arenas. */
    private void addKinds() {
        java.io.File file = this.plugin.file("tops.yml");
        try (var stream = this.plugin.getResource("tops.yml")) {
            String text = file.isFile() ? DataFile.read(file) : "duels";
            if (stream == null || text.contains("duels")) {
                return;
            }
            List<String> kinds = new ArrayList<>(this.config.getStringList("kinds"));
            int at = kinds.contains("arena") ? kinds.indexOf("arena") + 1 : kinds.contains("kills") ? kinds.indexOf("kills") + 1 : kinds.size();
            kinds.add(at, "duels");
            if (!kinds.contains("arena")) {
                kinds.add(at, "arena");
            }
            String next = YamlCards.set(text, kinds, List.of("kinds"));
            if (next == null) {
                return;
            }
            for (String line : new String(stream.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8).split("\\R")) {
                for (String start : List.of("# Какие топы показывать", "# Which tops:")) {
                    if (line.startsWith(start)) {
                        next = next.replaceFirst("(?m)^" + java.util.regex.Pattern.quote(start) + ".*$", java.util.regex.Matcher.quoteReplacement(line));
                    }
                }
            }
            DataFile.save(this.plugin, file, next.contains("duels (") ? next : next.stripTrailing() + "\n# duels (1.6.0)\n");
            this.config.set("kinds", kinds);
            this.plugin.getLogger().info("tops.yml: the arena and duel tabs were added.");
        } catch (java.io.IOException exception) {
            this.plugin.getLogger().warning("tops.yml: " + exception.getMessage());
        }
    }

    /** Есть ли в окне такой топ. / Whether the window has this top. */
    boolean shows(String kind) {
        return this.enabled && (this.on(kind) || this.extra(kind));
    }

    /** 1.6.0: арены есть — их топ открывается и там, где в kinds его нет (просто без вкладки у других). / Arenas exist — their top opens even without arena in kinds. */
    private boolean arena() {
        return this.plugin.extras().arenas().enabled() && !this.plugin.extras().arenas().all().isEmpty();
    }

    private boolean extra(String kind) {
        return "arena".equals(kind) && this.arena() || "duels".equals(kind) && this.plugin.extras().duels().enabled() && this.arena();
    }

    private boolean on(String kind) {
        if (!this.config.getStringList("kinds").contains(kind)) {
            return false;
        }
        return switch (kind) {
            case "kills", "online" -> this.plugin.extras().activityTops().enabled();
            case "clans" -> this.plugin.extras().clanSystem().active();
            case "arena", "duels" -> this.extra(kind);
            default -> true;
        };
    }

    private static List<String> periods(String kind) {
        return switch (kind) {
            case "earned" -> List.of("day", "week", "month");
            case "kills", "online", "arena", "duels" -> ActivityTops.PERIODS;
            default -> List.of("all");
        };
    }

    private List<Rows.Top> load(String kind, String period, String group) throws SQLException {
        Currency currency = this.plugin.service().currencyManager().primary();
        String storage = currency.storageGroup(group);
        return switch (kind) {
            case "kills", "online", "arena", "duels" -> this.plugin.extras().activityTops().top(kind, group, period, FAR);
            case "earned" -> {
                long day = Holograms.dayStart();
                yield this.plugin.extras().topRewards().earned(currency, storage, period.equals("day") ? day : period.equals("week") ? Holograms.weekStart() : day - 29L * 86_400_000L, FAR);
            }
            default -> {
                this.plugin.top().refresh(currency, storage); // свежие балансы, не чаще раза в 20 секунд / fresh balances, at most every 20 s
                yield this.plugin.top().top(currency, storage);
            }
        };
    }

    void open(Player player, String kind, String period, String group) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        String here = group == null ? this.group(player.getUniqueId()) : group;
        List<String> maps = this.maps();
        String map = maps.stream().anyMatch(here::equalsIgnoreCase) || maps.isEmpty() ? here : maps.get(0); // хаб — первая карта / the hub — the first map
        List<String> kinds = KINDS.stream().filter(one -> this.on(one) || one.equals(kind) && this.extra(one)).toList();
        if (kinds.isEmpty()) {
            this.send(player, "feature-disabled");
            return;
        }
        String wanted = kind != null && kinds.contains(kind) && !kind.equals("clans") ? kind : kinds.get(0);
        String when = period != null && periods(wanted).contains(period) ? period : periods(wanted).get(0);
        String key = wanted + "|" + when + "|" + map.toLowerCase(Locale.ROOT);
        this.plugin.tasks().async(() -> {
            Loaded loaded = this.cache.get(key);
            if (loaded == null || System.currentTimeMillis() - loaded.at() > 20_000L) {
                try {
                    loaded = new Loaded(this.load(wanted, when, map), System.currentTimeMillis());
                    this.cache.put(key, loaded);
                } catch (SQLException exception) {
                    this.plugin.getLogger().warning("tops: " + exception.getMessage());
                    loaded = new Loaded(List.of(), 0);
                }
            }
            List<Rows.Top> rows = loaded.rows();
            this.plugin.tasks().player(player, () -> this.draw(player, kinds, wanted, when, map, maps, rows));
        });
    }

    private List<String> maps() {
        List<String> out = new ArrayList<>();
        for (String group : this.plugin.service().groups().asMap().keySet()) {
            if (!this.onMap(this.list("skip-maps"), group)) {
                out.add(group);
            }
        }
        return out;
    }

    private String value(String kind, BigDecimal value, Player player) {
        return ActivityTops.KINDS.contains(kind) ? this.plugin.extras().activityTops().amount(kind, value.longValue(), this.plugin.lang().languageOf(player))
                : this.plugin.service().currencyManager().primary().format(value);
    }

    private void draw(Player player, List<String> kinds, String kind, String period, String group, List<String> maps, List<Rows.Top> rows) {
        if (!player.isOnline()) {
            return;
        }
        Menu menu = new Menu(6, Menu.fit(this.plugin.lang().get(player, "tm-title", "%top%", this.plugin.lang().get(player, "tm-kind-" + kind))));
        int tab = kinds.size() > 6 ? 1 : 2;
        for (String other : kinds) {
            Material icon = switch (other) {
                case "money" -> Material.GOLD_INGOT;
                case "earned" -> Material.EMERALD;
                case "kills" -> Material.IRON_SWORD;
                case "online" -> Material.CLOCK;
                case "arena" -> Material.NETHERITE_SWORD;
                case "duels" -> Material.GOLDEN_SWORD;
                default -> Material.SHIELD;
            };
            Look look = new Look(this.plugin, player).gap().text("tm-lore-" + other).click(other.equals(kind) ? "tm-now" : "look-open");
            ItemStack item = look.on(icon, "&6&l" + this.plugin.lang().get(player, "tm-kind-" + other));
            menu.set(tab++, other.equals(kind) ? Menu.glow(item) : item, click -> {
                if (other.equals("clans")) {
                    this.plugin.extras().mainMenu().cameFrom(click.player(), "act:tops");
                    Actions.run(this.plugin, click.player(), "clantop");
                } else {
                    this.open(click.player(), other, period, group);
                }
            });
        }
        UUID me = player.getUniqueId();
        int place = 0;
        for (int i = 0; i < rows.size(); i++) {
            if (rows.get(i).uuid().equals(me)) {
                place = i + 1;
            }
        }
        for (int i = 0; i < CELLS.length && i < rows.size(); i++) {
            Rows.Top row = rows.get(i);
            String color = i == 0 ? "&6" : i == 1 ? "&f" : i == 2 ? "&c" : "&7";
            Look look = new Look(this.plugin, player).gap().text("tm-value", "%value%", this.value(kind, row.balance(), player));
            if (row.uuid().equals(me)) {
                look.gap().text("tm-you");
            }
            ItemStack head = Menu.head(row.uuid(), " ", List.of());
            menu.set(CELLS[i], look.on(head, color + "&l#" + (i + 1) + " &f" + (row.name() == null ? "?" : row.name())), null);
        }
        if (rows.isEmpty()) {
            menu.set(22, new Look(this.plugin, player).gap().text("tm-empty-lore").on(Material.PAPER, this.plugin.lang().get(player, "tm-empty")), null);
        }
        List<String> periods = periods(kind);
        if (periods.size() > 1) {
            Look look = new Look(this.plugin, player).gap();
            for (String one : periods) {
                look.raw((one.equals(period) ? "&a▸ " : "&8▸ &7") + this.plugin.lang().get(player, "tm-period-" + one));
            }
            menu.set(47, look.click("tm-next-period").text("click-back").on(Material.CLOCK, this.plugin.lang().get(player, "tm-period")),
                    click -> this.open(click.player(), kind, periods.get((periods.indexOf(period) + (click.right() ? periods.size() - 1 : 1)) % periods.size()), group));
        }
        BigDecimal mine = place > 0 ? rows.get(place - 1).balance() : kind.equals("money")
                ? this.accounts().balance(me, this.plugin.service().currencyManager().primary(), this.plugin.service().currencyManager().primary().storageGroup(group)) : BigDecimal.ZERO;
        Look own = new Look(this.plugin, player).gap().text("tm-place", "%place%", place > 0 ? "#" + place : rows.size() >= FAR ? ">" + FAR : "-").text("tm-value", "%value%", this.value(kind, mine, player));
        if (place > 1) {
            own.text("tm-to-next", "%place%", String.valueOf(place - 1), "%value%", this.value(kind, rows.get(place - 2).balance().subtract(mine), player));
        }
        menu.set(49, own.on(Menu.head(me, " ", List.of()), this.plugin.lang().get(player, "tm-mine")), null);
        if (maps.size() > 1) {
            Look look = new Look(this.plugin, player).gap();
            int at = 0;
            for (int i = 0; i < maps.size(); i++) {
                boolean now = maps.get(i).equalsIgnoreCase(group);
                at = now ? i : at;
                look.raw((now ? "&a▸ " : "&8▸ &7") + plain(this.plugin.groupDisplayName(maps.get(i), player)));
            }
            int index = at;
            menu.set(51, look.click("tm-next-map").text("click-back").on(Material.FILLED_MAP, this.plugin.lang().get(player, "tm-map")),
                    click -> this.open(click.player(), kind, period, maps.get((index + (click.right() ? maps.size() - 1 : 1)) % maps.size())));
        }
        menu.open(player);
    }

    private static String plain(String name) {
        return com.igrobar.ibeconomy.util.Text.strip(com.igrobar.ibeconomy.util.Text.color(name));
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("tops"), this.commandAliases(List.of()), "ibeconomy.tops") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    TopsMenu.this.open(player, args.length > 0 ? args[0].toLowerCase(Locale.ROOT) : null, args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : null,
                            args.length > 2 ? MapPick.resolve(this.plugin, args[2]) : null);
                } else {
                    this.send(sender, "players-only");
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? filter(KINDS, args[0]) : args.length == 2 ? filter(periods(args[0]), args[1]) : List.of();
            }
        });
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/** 1.5.3: окна базы, заданий, усилителей, зарплат, союзов, войн и зала славы. / Windows of the base, tasks, boosters, salaries, alliances, wars, fame. */
final class ClanMore {
    /** Виды записей журнала о деньгах. / Journal kinds about money. */
    static final Set<String> MONEY = Set.of("base", "base-repair", "base-shield", "upkeep", "task", "boost", "salary", "war-stake", "war-win", "war-back", "point", "fame", "refund");

    private final IBEconomy plugin;
    private final ClanSystem clans;

    ClanMore(IBEconomy plugin, ClanSystem clans) {
        this.plugin = plugin;
        this.clans = clans;
    }

    private String text(Player player, String key, Object... placeholders) {
        return this.plugin.lang().get(player, key, placeholders);
    }

    private ItemStack item(Player player, Material material, String key, Object... placeholders) {
        return this.clans.menus.item(player, material, key, placeholders);
    }

    private String money(BigDecimal amount) {
        return this.clans.primary0().format(amount);
    }

    private String map(Player player, String group) {
        return this.plugin.groupDisplayName(group, player);
    }

    private void async(Runnable task) {
        this.plugin.tasks().async(task);
    }

    /** Кнопки второй строки главного меню клана. / Second-row buttons of the clan's main menu. */
    void buttons(Player player, Clan clan, String group, boolean here, Menu menu) {
        if (this.clans.part("base")) {
            ClanBases.Base base = here ? this.clans.bases.of(clan, group) : null;
            menu.set(11, this.item(player, this.clans.bases.block(), "cl-more-base", "%map%", this.map(player, group), "%level%", base == null ? "-" : String.valueOf(base.level)),
                    click -> this.base(click.player()));
        }
        if (this.clans.part("tasks")) {
            List<ClanTasks.Task> tasks = here ? this.clans.tasks.tasks(group) : List.of();
            int done = here ? this.clans.tasks.state(clan, group).done.size() : 0;
            menu.set(12, this.item(player, Material.FILLED_MAP, "cl-more-tasks", "%map%", this.map(player, group), "%done%", done + "/" + tasks.size()), click -> this.tasks(click.player()));
        }
        if (this.clans.part("boosters")) {
            double boost = ClanSystem.boost(clan, group);
            menu.set(13, this.item(player, Material.DRAGON_BREATH, "cl-more-boost", "%now%", boost > 1 ? "x" + Boosters.format(boost) + " (" + Feature.duration(ClanSystem.boostEnds(clan, group)
                    - System.currentTimeMillis()) + ")" : "-"), click -> this.boosters(click.player()));
        }
        if (this.clans.part("alliances")) {
            menu.set(14, this.item(player, Material.PINK_BANNER, "cl-more-allies", "%count%", String.valueOf(clan.allies.size()), "%max%", this.clans.yml().getString("alliances.max", "3")),
                    click -> this.allies(click.player()));
        }
        if (this.clans.part("wars")) {
            ClanWars.War war = this.clans.wars.current(clan.id, null);
            ItemStack icon = this.item(player, Material.CROSSBOW, "cl-more-wars", "%now%", war == null ? "-" : war.enemyName(clan.id) + " " + war.score(clan.id) + ":" + war.against(clan.id),
                    "%asks%", String.valueOf(this.clans.wars.asks(clan.id).stream().filter(w -> w.b.equals(clan.id)).count()));
            menu.set(15, war == null ? icon : Menu.glow(icon), click -> this.wars(click.player()));
        }
    }

    private Clan own(Player player, String part) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (clan == null || !this.clans.part(part)) {
            this.clans.send(player, clan == null ? "clan-none" : "feature-disabled");
            return null;
        }
        return clan;
    }

    // ------------------------------------------------------------------ the base

    void base(Player player) {
        Clan clan = this.own(player, "base");
        if (clan == null) {
            return;
        }
        String group = this.clans.group(player.getUniqueId());
        ClanBases bases = this.clans.bases;
        ClanBases.Base base = bases.of(clan, group);
        boolean may = this.clans.allowed(clan, player.getUniqueId(), "upgrade");
        int rows = base == null || !may ? 4 : 5; // пятый ряд — надпись над базой / the fifth row — the label above the base
        Menu menu = this.clans.menus.frame(rows, this.text(player, "cl-base-title", "%map%", this.map(player, group)), Material.CYAN_STAINED_GLASS_PANE);
        this.clans.menus.back(menu, player, rows * 9 - 9, this.clans.menus::main);
        if (base == null) {
            ClanBases.Level first = bases.levels().get(0);
            boolean raids = bases.raids(group);
            menu.set(4, this.item(player, bases.block(), raids ? "cl-base-about-raid" : "cl-base-about", "%days%", this.clans.yml().getString("base.grace-days", "7")), null);
            int slot = 10;
            for (ClanBases.Level level : bases.levels()) {
                if (slot < 17) {
                    menu.set(slot++, this.item(player, Material.GRAY_DYE, raids ? "cl-base-level-raid" : "cl-base-level", "%level%", String.valueOf(level.number()), "%size%", level.size() + "x" + level.size(),
                            "%price%", this.money(level.price()), "%upkeep%", this.money(level.upkeep()), "%hp%", String.valueOf(level.hp())), null);
                }
            }
            if (this.clans.mapOk(group)) {
                menu.set(22, this.item(player, Material.EMERALD_BLOCK, may ? "cl-base-place" : "cl-base-place-no", "%price%", this.money(first.price())), !may ? null : click -> {
                    this.clans.menus.confirm(click.player(), "cl-base-confirm", () -> this.plugin.tasks().player(player, () -> bases.place(player)),
                            "%price%", this.money(first.price()), "%upkeep%", this.money(first.upkeep()), "%size%", first.size() + "x" + first.size());
                });
            }
            this.clans.menus.show(player, menu);
            return;
        }
        long now = System.currentTimeMillis();
        ClanBases.Level level = bases.level(base);
        boolean raids = bases.raids(group);
        List<String> about = new ArrayList<>(List.of(this.text(player, "cl-base-info", "%level%", String.valueOf(level.number()), "%size%", level.size() + "x" + level.size(),
                "%upkeep%", this.money(level.upkeep()), "%coords%", base.x + " " + base.y + " " + base.z).split("\n")));
        if (raids) {
            about.add(this.text(player, "cl-base-info-hp", "%hp%", ClanBases.points(base.hp) + "/" + level.hp()));
        }
        about.add(this.text(player, !bases.guarded(base) ? "cl-base-label-open" : base.paid < now ? "cl-base-label-debt" : "cl-base-info-paid", "%time%",
                Feature.duration((base.paid < now ? bases.graceEnds(base) : base.paid) - now)));
        menu.set(4, Menu.item(bases.block(), about.get(0), about.subList(1, about.size())), null);
        if (level.number() < bases.levels().size()) {
            ClanBases.Level next = bases.levels().get(level.number());
            menu.set(10, this.item(player, Material.EXPERIENCE_BOTTLE, "cl-base-upgrade", "%size%", next.size() + "x" + next.size(), "%price%", this.money(next.price()), "%upkeep%", this.money(next.upkeep())),
                    !may ? null : click -> this.clans.menus.confirm(click.player(), "cl-base-upgrade-ask", () -> bases.upgrade(player, base), "%price%", this.money(next.price()), "%size%", next.size() + "x" + next.size()));
        }
        if (raids) {
            menu.set(11, this.item(player, Material.ANVIL, "cl-base-repair", "%hp%", ClanBases.points(base.hp) + "/" + level.hp(), "%price%", this.money(bases.repairPrice(base))),
                    !may ? null : click -> this.then(click.player(), () -> bases.repair(player, base)));
            long[] can = bases.shieldLeft(base);
            int most = (int) can[0];
            BigDecimal hour = new BigDecimal(this.clans.yml().getString("base.shield.price-per-hour", "5000"));
            menu.set(12, this.item(player, Material.CLOCK, most > 0 ? "cl-base-shield-buy" : "cl-base-shield-rest", "%now%", base.shield > now ? Feature.duration(base.shield - now) : "-",
                            "%price%", this.money(hour), "%left%", String.valueOf(most), "%six%", String.valueOf(Math.min(6, most)), "%all%", this.money(hour.multiply(BigDecimal.valueOf(most))),
                            "%time%", Feature.duration(can[1])),
                    !may ? null : click -> this.then(click.player(), () -> bases.shield(player, base, click.shift() ? Math.max(1, most) : click.right() ? 6 : 1)));
        }
        if (!bases.fights(group)) {
            menu.set(13, this.item(player, Material.IRON_SWORD, "cl-base-pvp", "%value%", this.text(player, base.pvp ? "ed-on" : "ed-off")), !may ? null : click -> bases.set(click.player(), base, b -> {
                b.pvp = !b.pvp;
                return true;
            }, () -> this.base(click.player())));
        }
        if (bases.closable(group)) {
            menu.set(14, this.item(player, Material.IRON_DOOR, "cl-base-entry", "%value%", this.text(player, base.closed ? "cl-base-entry-closed" : "cl-base-entry-open")), !may ? null
                    : click -> bases.set(click.player(), base, b -> {
                        b.closed = !b.closed;
                        return true;
                    }, () -> this.base(click.player())));
        }
        menu.set(15, this.item(player, Material.CHAINMAIL_HELMET, "cl-base-access"), !may ? null : click -> this.access(click.player()));
        if (this.clans.part("alliances")) {
            menu.set(16, this.item(player, Material.PINK_BANNER, "cl-base-ally", "%value%", this.text(player, "cl-base-ally-" + Math.min(3, Math.max(0, base.ally)))), !may ? null
                    : click -> bases.set(click.player(), base, b -> {
                        b.ally = (b.ally + 1) % 4;
                        return true;
                    }, () -> this.base(click.player())));
        }
        menu.set(20, this.item(player, Material.RED_BED, "cl-menu-home", "%map%", this.map(player, group),
                "%count%", String.valueOf(clan.homes.keySet().stream().filter(key -> key.startsWith(group + "#")).count()), "%max%", String.valueOf(this.clans.homesAllowed(clan))), click -> {
            click.player().closeInventory();
            if (click.right()) {
                this.clans.setHome(click.player(), click.shift() ? 2 : 1);
            } else {
                this.clans.home(click.player(), click.shift() ? 2 : 1);
            }
        });
        menu.set(21, this.item(player, Material.CHEST, "cl-menu-vault", "%map%", this.map(player, group), "%slots%", String.valueOf(this.clans.level(clan).vault())), click -> {
            click.player().closeInventory();
            this.clans.vault(click.player());
        });
        if (may) {
            this.label(player, menu, clan, base);
            menu.set(25, this.item(player, Material.BARRIER, "cl-base-remove"), click -> this.clans.menus.confirm(click.player(), "cl-base-remove-ask", () -> bases.remove(player, base)));
        }
        this.clans.menus.show(player, menu);
    }

    /** Какая строка надписи выбрана у игрока. / Which line of the label the player has chosen. */
    private final Map<java.util.UUID, Integer> lines = new java.util.concurrent.ConcurrentHashMap<>();

    /** 1.5.6: ряд «надпись над базой»: выбор строки, вкл/выкл, стиль, текст, новая строка. / The label row: pick a line, on/off, style, text, a new line. */
    private void label(Player player, Menu menu, Clan clan, ClanBases.Base base) {
        ClanBases bases = this.clans.bases;
        List<String> all = bases.labelLines(base);
        int now = Math.min(all.size() - 1, this.lines.getOrDefault(player.getUniqueId(), 0));
        String line = all.get(now);
        boolean name = line.equals("name");
        int own = line.startsWith("own") ? Integer.parseInt(line.substring(3)) : -1;
        String title = own >= 0 ? base.own.get(own) : name ? clan.name : this.text(player, "cl-label-" + line);
        menu.set(29, this.item(player, Material.OAK_SIGN, "cl-label-line", "%n%", String.valueOf(now + 1), "%all%", String.valueOf(all.size()), "%line%", title), click -> {
            this.lines.put(click.player().getUniqueId(), (now + (click.right() ? all.size() - 1 : 1)) % all.size());
            this.base(click.player());
        });
        if (name) {
            boolean bought = clan.owned.contains("holo");
            menu.set(30, this.item(player, bought ? Material.GLOW_INK_SAC : Material.INK_SAC, bought ? "cl-label-run" : "cl-label-run-no", "%value%", this.text(player, base.hidden.contains("run") ? "ed-off" : "ed-on")),
                    bought ? click -> this.flip(click.player(), base, "run") : click -> this.clans.menus.shop(click.player()));
            menu.set(31, this.item(player, Material.GRAY_DYE, "cl-label-name"), null);
        } else {
            boolean may = bases.canHide(line);
            boolean on = !base.hidden.contains(line) || !may;
            menu.set(30, this.item(player, on ? Material.LIME_DYE : Material.GRAY_DYE, may ? "cl-label-show" : "cl-label-show-no", "%value%", this.text(player, on ? "ed-on" : "ed-off")),
                    !may ? null : click -> this.flip(click.player(), base, line));
            List<String> styles = new ArrayList<>(List.of("default", "none"));
            styles.addAll(bases.labelStyles());
            if (!line.equals("hp") && styles.size() > 2) {
                String style = styles.contains(base.styles.get(line)) ? base.styles.get(line) : "default";
                String shown = this.text(player, style.equals("default") ? "cl-label-default" : "ed-style-" + style);
                String spec = Holograms.TITLE_STYLES.get(style);
                menu.set(31, this.item(player, Material.MAGENTA_DYE, "cl-label-style", "%value%", spec == null ? shown
                        : HoloAnim.render("{anim:" + spec.replace(",bold", "") + ":" + shown + "}", 3, true)), click -> {
                    String next = styles.get((styles.indexOf(style) + (click.right() ? styles.size() - 1 : 1)) % styles.size());
                    bases.set(click.player(), base, b -> {
                        if (next.equals("default")) {
                            b.styles.remove(line);
                        } else {
                            b.styles.put(line, next);
                        }
                        return true;
                    }, () -> this.base(click.player()));
                });
            }
        }
        if (own >= 0) {
            menu.set(32, this.item(player, Material.WRITABLE_BOOK, "cl-label-text", "%value%", title), click -> {
                if (click.shift() && click.right()) {
                    bases.set(click.player(), base, b -> {
                        if (own < b.own.size() && b.own.get(own).equals(title)) {
                            ClanBases.dropOwn(b, own);
                        }
                        return true;
                    }, () -> this.base(click.player()));
                } else if (!click.right()) {
                    this.write(click.player(), base, own);
                }
            });
        }
        if (bases.canTurn()) {
            List<String> faces = List.of("player", "vertical", "north", "south", "east", "west");
            String face = faces.contains(base.face) ? base.face : "player";
            menu.set(28, this.item(player, Material.COMPASS, "cl-label-face", "%value%", this.text(player, "ed-face-" + face)), click -> {
                String next = faces.get((faces.indexOf(face) + (click.right() ? faces.size() - 1 : 1)) % faces.size());
                bases.set(click.player(), base, b -> {
                    b.face = next;
                    return true;
                }, () -> this.base(click.player()));
            });
            boolean still = !face.equals("player") && !face.equals("vertical");
            menu.set(34, this.item(player, still ? Material.MAP : Material.PAPER, still ? "cl-label-both" : "cl-label-both-no", "%value%", this.text(player, base.both ? "ed-on" : "ed-off")), !still ? null
                    : click -> bases.set(click.player(), base, b -> {
                        b.both = !b.both;
                        return true;
                    }, () -> this.base(click.player())));
        }
        if (bases.ownLines() > 0) {
            boolean room = base.own.size() < bases.ownLines();
            menu.set(33, this.item(player, room ? Material.EMERALD : Material.BARRIER, room ? "cl-label-add" : "cl-label-add-full", "%count%", String.valueOf(base.own.size()),
                    "%max%", String.valueOf(bases.ownLines())), !room ? null : click -> this.write(click.player(), base, -1));
        }
    }

    private void flip(Player player, ClanBases.Base base, String what) {
        this.clans.bases.set(player, base, b -> {
            if (!b.hidden.remove(what)) {
                b.hidden.add(what);
            }
            return true;
        }, () -> this.base(player));
    }

    /** Спросить текст в чате; index −1 — новая строка. / Ask for a text in the chat; index −1 — a new line. */
    private void write(Player player, ClanBases.Base base, int index) {
        player.closeInventory();
        ClanBases bases = this.clans.bases;
        this.plugin.extras().chatInput().ask(player, "cl-ask-label", input -> {
            String text = bases.cleanLine(input);
            if (text == null) {
                this.plugin.tasks().player(player, () -> this.base(player));
                return;
            }
            bases.set(player, base, b -> {
                if (index < 0) {
                    if (b.own.size() >= bases.ownLines()) {
                        return false;
                    }
                    b.own.add(text);
                    this.lines.put(player.getUniqueId(), 1 + b.own.size()); // выбрана новая строка / the new line is chosen
                } else if (index < b.own.size()) {
                    b.own.set(index, text);
                }
                return true;
            }, () -> {
                this.plugin.audit(player.getName() + " wrote on the label of the clan base " + base.key() + ": " + text);
                this.plugin.tasks().player(player, () -> this.base(player));
            });
        }, "%max%", String.valueOf(bases.lineLength()));
    }

    private void then(Player player, Runnable action) {
        player.closeInventory();
        action.run();
    }

    /** Кто что может на базе: та же таблица, что у приватов. / Who may do what on the base: the same table as privates have. */
    void access(Player player) {
        Clan clan = this.own(player, "base");
        ClanBases.Base base = clan == null ? null : this.clans.bases.of(clan, this.clans.group(player.getUniqueId()));
        if (base == null) {
            return;
        }
        int now = base.mask;
        Menu menu = this.clans.menus.frame(5, this.text(player, "cl-base-access").split("\n")[0], Material.CYAN_STAINED_GLASS_PANE);
        Material[] icons = {Material.OAK_DOOR, Material.CHEST, Material.BRICKS};
        Material[] heads = {Material.LEATHER_HELMET, Material.CHAINMAIL_HELMET, Material.IRON_HELMET, Material.DIAMOND_HELMET, Material.GOLDEN_HELMET};
        for (int role = 0; role < 5; role++) {
            menu.set(3 + role, Menu.item(heads[role], "§e§l" + this.clans.roleName(clan, Clan.ROLES.get(role), player), List.of()), null);
        }
        for (int what = 0; what < 3; what++) {
            String name = this.text(player, "cl-may-" + PrivateBlocks.CLAN_ACCESS.get(what));
            menu.set(10 + what * 9, Menu.item(icons[what], name, List.of()), null);
            for (int role = 0; role < 5; role++) {
                int bit = 1 << role * 3 + what;
                boolean on = (now & bit) != 0;
                menu.set(12 + what * 9 + role, Menu.item(on ? Material.LIME_CONCRETE : Material.RED_CONCRETE, this.text(player, on ? "cl-access-on" : "cl-access-off"),
                        List.of(name, "§f" + this.clans.roleName(clan, Clan.ROLES.get(role), player))), click -> this.clans.bases.set(click.player(), base, b -> {
                            b.mask ^= bit;
                            return true;
                        }, () -> this.access(click.player())));
            }
        }
        this.clans.menus.back(menu, player, 36, this::base);
        this.clans.menus.show(player, menu);
    }

    // ------------------------------------------------------------------ tasks

    void tasks(Player player) {
        Clan clan = this.own(player, "tasks");
        if (clan == null) {
            return;
        }
        String here = this.clans.group(player.getUniqueId());
        List<String> maps = this.clans.maps();
        this.tasks(player, clan, this.clans.mapOk(here) || maps.isEmpty() ? here : maps.get(0));
    }

    private void tasks(Player player, Clan clan, String group) {
        ClanTasks.State state = this.clans.tasks.state(clan, group);
        long left = Holograms.weekStart() + 7 * 86_400_000L - System.currentTimeMillis();
        Menu menu = this.clans.menus.frame(3, this.text(player, "cl-tasks-title", "%map%", this.map(player, group)), Material.LIME_STAINED_GLASS_PANE);
        menu.set(4, this.item(player, Material.CLOCK, "cl-tasks-about", "%time%", Feature.duration(left)), null);
        int slot = 11;
        for (ClanTasks.Task task : this.clans.tasks.tasks(group)) {
            if (slot > 15) {
                break;
            }
            long have = Math.min(task.amount(), state.progress.getOrDefault(task.type(), 0L));
            boolean done = state.done.contains(task.type());
            ItemStack icon = this.item(player, done ? Material.LIME_DYE : icon(task.type()), "cl-task-item", "%task%", this.taskName(player, task.type(), task.amount()),
                    "%bar%", ProgressBar.of(have, task.amount()) + " &7" + have + "/" + task.amount(), "%money%", this.money(task.money()), "%xp%", String.valueOf(task.xp()));
            menu.set(slot++, done ? Menu.glow(icon) : icon, null);
        }
        List<String> maps = this.clans.maps();
        if (maps.size() > 1) {
            String next = maps.get((maps.indexOf(group) + 1) % maps.size());
            menu.set(22, this.item(player, Material.MAP, "cl-top-map", "%map%", this.map(player, group)), click -> this.tasks(click.player(), clan, next));
        }
        this.clans.menus.back(menu, player, 18, this.clans.menus::main);
        this.clans.menus.show(player, menu);
    }

    String taskName(Player player, String type, long amount) {
        String key = "cl-task-" + type;
        String name = this.text(player, key, "%amount%", String.valueOf(amount));
        return name.equals(key) ? type + " " + amount : name;
    }

    private static Material icon(String type) {
        return switch (type) {
            case "sell-money", "sell-items" -> Material.EMERALD;
            case "kill" -> Material.ZOMBIE_HEAD;
            case "mine" -> Material.IRON_PICKAXE;
            case "quest", "daily" -> Material.WRITABLE_BOOK;
            case "online" -> Material.CLOCK;
            case "player-kill" -> Material.IRON_SWORD;
            case "auction-sell", "auction-buy" -> Material.GOLD_INGOT;
            default -> Material.PAPER;
        };
    }

    // ------------------------------------------------------------------ boosters and salaries

    void boosters(Player player) {
        Clan clan = this.own(player, "boosters");
        if (clan == null) {
            return;
        }
        String group = this.clans.group(player.getUniqueId());
        Menu menu = this.clans.menus.frame(3, this.text(player, "cl-boost-title", "%map%", this.map(player, group)), Material.ORANGE_STAINED_GLASS_PANE);
        double now = ClanSystem.boost(clan, group);
        menu.set(4, this.item(player, Material.CLOCK, "cl-boost-about", "%now%", now > 1 ? "x" + Boosters.format(now) + " (" + Feature.duration(ClanSystem.boostEnds(clan, group) - System.currentTimeMillis()) + ")" : "-"), null);
        ConfigurationSection list = this.clans.yml().getConfigurationSection("boosters.list");
        int slot = 11;
        for (String id : list == null ? Set.<String>of() : list.getKeys(false)) {
            ConfigurationSection one = list.getConfigurationSection(id);
            Currency donate = one == null || one.getString("currency", "").isBlank() ? null : this.clans.rubies();
            if (one == null || slot > 15 || donate == null && !one.getString("currency", "").isBlank()) {
                continue;
            }
            BigDecimal price = new BigDecimal(one.getString("price", "0"));
            String cost = donate == null ? this.money(price) : donate.format(price);
            String times = Boosters.format(one.getDouble("multiplier", 1.25));
            menu.set(slot++, this.item(player, Menu.material(one.getString("icon", ""), Material.EXPERIENCE_BOTTLE), donate == null ? "cl-boost-item" : "cl-boost-item-rubies", "%multiplier%", times,
                    "%minutes%", one.getString("minutes", "60"), "%price%", cost), click -> this.clans.menus.confirm(click.player(), "cl-buy-confirm", () -> this.async(() -> this.clans.buyBoost(player, id)),
                    "%item%", "x" + times, "%price%", cost));
        }
        this.clans.menus.back(menu, player, 18, this.clans.menus::main);
        this.clans.menus.show(player, menu);
    }

    void salaries(Player player) {
        Clan clan = this.own(player, "salaries");
        if (clan == null) {
            return;
        }
        String group = this.clans.group(player.getUniqueId());
        boolean leader = player.getUniqueId().equals(clan.leader);
        Menu menu = this.clans.menus.frame(3, this.text(player, "cl-salary-title", "%map%", this.map(player, group)), Material.YELLOW_STAINED_GLASS_PANE);
        long next = clan.payday.getOrDefault(group, 0L);
        menu.set(4, this.item(player, Material.RAW_GOLD, "cl-salary-about", "%days%", this.clans.yml().getString("salaries.every-days", "7"),
                "%time%", next == 0 ? "-" : Feature.duration(next - System.currentTimeMillis())), null);
        Material[] heads = {Material.LEATHER_HELMET, Material.CHAINMAIL_HELMET, Material.IRON_HELMET, Material.DIAMOND_HELMET, Material.GOLDEN_HELMET};
        for (int role = 0; role < 5; role++) {
            String id = Clan.ROLES.get(role);
            long people = clan.members.entrySet().stream().filter(e -> (e.getKey().equals(clan.leader) ? "leader" : e.getValue().role).equals(id)).count();
            menu.set(11 + role, this.item(player, heads[role], leader ? "cl-salary-item-leader" : "cl-salary-item", "%role%", this.clans.roleName(clan, id, player), "%people%", String.valueOf(people),
                    "%amount%", this.money(clan.salaries.getOrDefault(group + "#" + id, BigDecimal.ZERO))), !leader ? null
                    : click -> this.clans.menus.askMoney(click.player(), this.clans.menus.title(player, "cl-form-salary", "%role%", this.clans.roleName(clan, id, player)), () -> this.text(player, "cl-form-zero"),
                            null, clan.salaries.getOrDefault(group + "#" + id, BigDecimal.ZERO), this::salaries, amount -> this.clans.setSalary(click.player(), id, amount)));
        }
        if (this.clans.allowed(clan, player.getUniqueId(), "withdraw")) {
            menu.set(22, this.item(player, Material.CAKE, "cl-bonus-button"), click -> this.clans.menus.askMoney(click.player(), this.clans.menus.title(player, "cl-bonus-button"),
                    () -> this.text(player, "cl-form-bonus", "%people%", String.valueOf(clan.members.size() - 1)) + "\n" + this.clans.menus.moneyNow(player, clan), null, null, this::salaries, amount -> {
                if (amount.signum() > 0) {
                    this.async(() -> this.clans.bonus(click.player(), this.clans.primary0().scale(amount)));
                }
            }));
        }
        this.clans.menus.back(menu, player, 18, this.clans.menus::bank);
        this.clans.menus.show(player, menu);
    }

    // ------------------------------------------------------------------ alliances

    void allies(Player player) {
        Clan clan = this.own(player, "alliances");
        if (clan == null) {
            return;
        }
        boolean may = this.clans.allowed(clan, player.getUniqueId(), "upgrade");
        long now = System.currentTimeMillis();
        Menu menu = this.clans.menus.frame(4, this.text(player, "cl-ally-title"), Material.PINK_STAINED_GLASS_PANE);
        menu.set(4, this.item(player, Material.PINK_BANNER, "cl-ally-about", "%max%", this.clans.yml().getString("alliances.max", "3")), null);
        int slot = 10;
        for (String id : clan.allies.keySet()) {
            Clan ally = this.clans.byId(id);
            if (ally != null && slot < 17) {
                menu.set(slot++, this.clans.menus.icon(ally, this.clans.tag(ally) + " §f" + ally.name, this.clans.menus.lines(player, may ? "cl-ally-lore" : "cl-ally-lore-view",
                        "%online%", String.valueOf(this.clans.online(ally)))), click -> {
                    if (may && click.right()) {
                        this.clans.menus.confirm(click.player(), "cl-ally-end-ask", () -> this.async(() -> this.clans.wars.unally(player, ally)), "%clan%", ally.name);
                    } else {
                        this.clans.menus.view(click.player(), ally);
                    }
                });
            }
        }
        slot = 19;
        for (Map.Entry<String, Long> ask : clan.allyAsks.entrySet()) {
            Clan other = this.clans.byId(ask.getKey());
            if (other != null && ask.getValue() > now && slot < 26) {
                menu.set(slot++, this.clans.menus.icon(other, this.clans.tag(other) + " §f" + other.name, this.clans.menus.lines(player, "cl-ally-ask-lore")), !may ? null : click -> {
                    click.player().closeInventory();
                    this.async(() -> {
                        if (click.right()) {
                            this.clans.wars.unally(player, other);
                        } else {
                            this.clans.wars.ally(player, other);
                        }
                    });
                });
            }
        }
        this.clans.menus.back(menu, player, 27, this.clans.menus::main);
        if (may) {
            menu.set(31, this.item(player, Material.WRITABLE_BOOK, "cl-ally-new"), click -> this.pick(click.player(), "cl-ally-new", other -> this.async(() -> this.clans.wars.ally(player, other))));
        }
        this.clans.menus.show(player, menu);
    }

    /** Выбрать чужой клан из списка. / Pick another clan from a list. */
    private void pick(Player player, String title, java.util.function.Consumer<Clan> action) {
        Clan own = this.clans.clanOf(player.getUniqueId());
        Menu menu = this.clans.menus.frame(6, this.text(player, title).split("\n")[0], Material.GRAY_STAINED_GLASS_PANE);
        int i = 0;
        for (Clan clan : this.clans.clans.values().stream().filter(c -> c != own && own != null && !own.allies.containsKey(c.id))
                .sorted(java.util.Comparator.comparingLong((Clan c) -> c.xp).reversed()).limit(Auction.INNER.length).toList()) {
            menu.set(Auction.INNER[i++], this.clans.menus.icon(clan, this.clans.tag(clan) + " §f" + clan.name, this.clans.menus.lines(player, "cl-pick-lore", "%leader%", clan.leaderName(),
                    "%level%", String.valueOf(this.clans.level(clan).number()), "%members%", String.valueOf(clan.members.size()), "%wins%", String.valueOf(clan.wins("*")))), click -> {
                click.player().closeInventory();
                action.accept(clan);
            });
        }
        this.clans.menus.back(menu, player, 45, this.clans.menus::main);
        this.clans.menus.show(player, menu);
    }

    // ------------------------------------------------------------------ wars

    void wars(Player player) {
        if (!this.clans.active() || !this.clans.part("wars")) {
            this.clans.send(player, "feature-disabled");
            return;
        }
        Clan clan = this.clans.clanOf(player.getUniqueId()); // без клана — только посмотреть / without a clan — just look
        ClanWars wars = this.clans.wars;
        boolean may = clan != null && this.clans.allowed(clan, player.getUniqueId(), "upgrade");
        String language = this.plugin.lang().languageOf(player);
        Menu menu = this.clans.menus.frame(4, this.text(player, "cl-war-title"), Material.RED_STAINED_GLASS_PANE);
        menu.set(4, this.item(player, Material.CROSSBOW, "cl-war-about", "%goal%", String.valueOf(wars.goal()), "%prepare%", this.clans.yml().getString("wars.prepare-hours", "24"),
                "%fight%", this.clans.yml().getString("wars.fight-hours", "72"), "%tax%", this.clans.yml().getString("wars.tax-percent", "5"),
                "%maps%", String.join(", ", wars.maps().stream().map(map -> this.map(player, map)).toList()),
                "%wins%", clan == null ? "-" : String.valueOf(clan.wins("*")), "%losses%", clan == null ? "-" : String.valueOf(clan.losses.values().stream().mapToLong(Long::longValue).sum())), null);
        int slot = 10;
        for (ClanWars.War war : wars.live("*")) {
            if (slot > 16) {
                break;
            }
            ItemStack icon = Menu.item(clan != null && war.has(clan.id) ? Material.DIAMOND_SWORD : Material.IRON_SWORD, Text.color(wars.line(war, language)),
                    this.clans.menus.lines(player, "cl-war-lore", "%map%", this.map(player, war.group), "%stake%", this.money(war.stake.add(war.stake))));
            menu.set(slot++, clan != null && war.has(clan.id) ? Menu.glow(icon) : icon, null);
        }
        if (slot == 10) {
            menu.set(13, Menu.item(Material.PAPER, "§7" + this.text(player, "cl-war-quiet"), List.of()), null);
        }
        slot = 19;
        for (ClanWars.War war : clan == null ? List.<ClanWars.War>of() : wars.asks(clan.id)) {
            if (slot > 25) {
                break;
            }
            boolean mine = war.a.equals(clan.id);
            menu.set(slot++, this.item(player, mine ? Material.PAPER : Material.WRITTEN_BOOK, mine ? "cl-war-mine" : "cl-war-theirs", "%clan%", war.enemyName(clan.id), "%stake%", this.money(war.stake),
                    "%map%", this.map(player, war.group), "%time%", Feature.duration(war.until - System.currentTimeMillis())), !may ? null : click -> {
                if (!mine && !click.right()) {
                    this.clans.menus.confirm(click.player(), "cl-war-accept-ask", () -> this.async(() -> wars.answer(player, war, true)), "%stake%", this.money(war.stake), "%clan%", war.nameA);
                } else {
                    click.player().closeInventory();
                    this.async(() -> wars.answer(player, war, false));
                }
            });
        }
        this.clans.menus.back(menu, player, 27, this.clans.menus::main);
        if (may) {
            menu.set(31, this.item(player, Material.TNT, "cl-war-new"), click -> this.pick(click.player(), "cl-war-new",
                    other -> this.clans.menus.askMoney(player, this.clans.menus.title(player, "cl-form-war", "%clan%", other.name),
                            () -> this.text(player, "cl-form-stake", "%min%", this.money(wars.money("min-stake", "10000")), "%max%", this.money(wars.money("max-stake", "1000000"))) + "\n" + this.clans.menus.moneyNow(player, clan),
                            null, null, this::wars, amount -> this.async(() -> wars.challenge(player, other, amount)))));
            if (wars.current(clan.id, null) != null) {
                menu.set(35, this.item(player, Material.WHITE_BANNER, "cl-war-surrender"), click -> wars.surrender(click.player()));
            }
        }
        this.clans.menus.show(player, menu);
    }

    // ------------------------------------------------------------------ hall of fame

    void fame(Player player, String group) {
        if (!this.clans.active()) {
            this.clans.send(player, "feature-disabled");
            return;
        }
        Menu menu = this.clans.menus.frame(6, this.text(player, "cl-fame-title"), Material.YELLOW_STAINED_GLASS_PANE);
        int i = 0;
        for (String[] row : this.clans.fame(group)) {
            if (i >= Auction.INNER.length) {
                break;
            }
            List<String> lore = new ArrayList<>();
            String[] medals = {"§#", "§e❶ ", "§7❷ ", "§6❸ "};
            for (int k = 2, place = 1; k + 2 < row.length && place <= 3; k += 3, place++) {
                lore.add(medals[place] + "§8[§f" + row[k + 1] + "§8] §f" + row[k] + " §8» §e" + this.money(new BigDecimal(row[k + 2])));
            }
            menu.set(Auction.INNER[i++], Menu.item(Material.TOTEM_OF_UNDYING, "§6§l" + this.map(player, row[0]) + " §7" + java.time.LocalDate.ofInstant(java.time.Instant.ofEpochMilli(Long.parseLong(row[1])),
                    java.time.ZoneId.systemDefault()), lore), null);
        }
        if (i == 0) {
            menu.set(22, this.item(player, Material.PAPER, "cl-fame-empty"), null);
        }
        this.clans.menus.back(menu, player, 45, who -> this.clans.menus.top(who, "level", "*"));
        this.clans.menus.show(player, menu);
    }
}

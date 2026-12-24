package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/** 1.5.2: меню клана (/clan). Открываются в потоке игрока, балансы читаются в фоне. / The clan menus (/clan). */
final class ClanMenus {
    private static final int[] INNER = Auction.INNER;
    private final IBEconomy plugin;
    private final ClanSystem clans;

    ClanMenus(IBEconomy plugin, ClanSystem clans) {
        this.plugin = plugin;
        this.clans = clans;
    }

    String text(Player player, String key, Object... placeholders) {
        return this.plugin.lang().get(player, key, placeholders);
    }

    List<String> lines(Player player, String key, Object... placeholders) {
        return new ArrayList<>(List.of(this.text(player, key, placeholders).split("\n")));
    }

    ItemStack item(Player player, Material material, String key, Object... placeholders) {
        List<String> all = this.lines(player, key, placeholders);
        return Menu.item(material, all.get(0), all.subList(1, all.size()));
    }

    Menu frame(int rows, String title, Material glass) {
        Menu menu = new Menu(rows, Menu.fit(title)).framed();
        ItemStack pane = Menu.item(glass, " ", List.of());
        for (int i = 0; i < rows * 9; i++) {
            if (i < 9 || i >= rows * 9 - 9 || i % 9 == 0 || i % 9 == 8) {
                menu.set(i, pane, null);
            }
        }
        return menu;
    }

    void show(Player player, Menu menu) {
        this.plugin.tasks().player(player, () -> {
            if (player.isOnline()) {
                menu.open(player);
                menu.animate(this.plugin, player);
            }
        });
    }

    /** Значок клана с тегом в названии; бегущий тег бежит и здесь. / A clan icon with the tag in its name; a running tag runs here too. */
    private void clanIcon(Menu menu, int slot, Clan clan, String before, String after, List<String> lore, Consumer<Menu.Click> click) {
        menu.set(slot, this.icon(clan, before + this.clans.tag(clan) + after + clan.name, lore), click);
        if (this.clans.runs(clan)) {
            menu.live(slot, meta -> meta.setDisplayName(before + this.clans.tag(clan) + after + clan.name));
        }
    }

    private void async(Runnable task) {
        this.plugin.tasks().async(task);
    }

    void back(Menu menu, Player player, int slot, Consumer<Player> to) {
        menu.set(slot, Menu.item(Material.ARROW, this.text(player, "menu-back"), List.of()), click -> to.accept(click.player()));
    }

    private void pages(Menu menu, Player player, int page, int count, IntConsumer open) {
        this.pages(menu, player, page, count, INNER.length, open);
    }

    private void pages(Menu menu, Player player, int page, int count, int size, IntConsumer open) {
        int pages = Math.max(1, (count + size - 1) / size);
        if (page > 0) {
            menu.set(48, Menu.item(Material.SPECTRAL_ARROW, "§e◀ " + page + "/" + pages, List.of()), click -> open.accept(page - 1));
        }
        if (page < pages - 1) {
            menu.set(50, Menu.item(Material.SPECTRAL_ARROW, "§e" + (page + 2) + "/" + pages + " ▶", List.of()), click -> open.accept(page + 1));
        }
    }

    ItemStack icon(Clan clan, String name, List<String> lore) {
        Material own = clan.icon.isBlank() ? null : Material.matchMaterial(clan.icon);
        return own == null ? Menu.head(clan.leader, name, lore) : Menu.item(own, name, lore);
    }

    /** Кто и что может: своё право или закрытая кнопка. / A right or a closed button. */
    private boolean can(Player player, Clan clan, String perm) {
        return this.clans.allowed(clan, player.getUniqueId(), perm);
    }

    // ------------------------------------------------------------------ main

    void main(Player player) {
        this.async(() -> {
            Clan clan = this.clans.clanOf(player.getUniqueId());
            this.show(player, clan == null ? this.nobody(player) : this.own(player, clan));
        });
    }

    private Menu nobody(Player player) {
        Menu menu = this.frame(3, this.text(player, "cl-menu-title"), Material.GRAY_STAINED_GLASS_PANE);
        Currency currency = this.plugin.service().currencyManager().primary();
        BigDecimal price = Money.parse(this.clans.yml().getString("create.price", "10000"));
        menu.set(11, this.item(player, Material.NETHER_STAR, "cl-menu-create", "%price%", currency.format(price == null ? BigDecimal.ZERO : price)), click -> {
            click.player().closeInventory();
            this.askCreate(click.player());
        });
        menu.set(13, this.item(player, Material.BOOK, "cl-menu-list", "%count%", String.valueOf(this.clans.clans.size())), click -> this.list(click.player(), 0));
        long now = System.currentTimeMillis();
        List<Clan> invited = this.clans.clans.values().stream().filter(c -> c.invites.getOrDefault(player.getUniqueId(), 0L) > now).toList();
        menu.set(15, this.item(player, Material.PAPER, "cl-menu-invites", "%count%", String.valueOf(invited.size()),
                "%clans%", invited.isEmpty() ? "-" : String.join(", ", invited.stream().map(c -> c.name).toList())), invited.isEmpty() ? null : click -> this.view(click.player(), invited.get(0)));
        return menu;
    }

    private Menu own(Player player, Clan clan) {
        UUID uuid = player.getUniqueId();
        ClanSystem.Level level = this.clans.level(clan);
        List<ClanSystem.Level> levels = this.clans.levels();
        ClanSystem.Level next = level.number() < levels.size() ? levels.get(level.number()) : null;
        String group = this.plugin.service().groupOf(uuid);
        boolean here = this.clans.mapOk(group);
        Currency currency = this.plugin.service().currencyManager().primary();
        String map = this.plugin.groupDisplayName(group, player);
        String bar = next == null ? "§a" + this.text(player, "cl-max-level")
                : ProgressBar.of(clan.xp - level.xp(), Math.max(1, next.xp() - level.xp())) + " §7" + clan.xp + "/" + next.xp();
        Menu menu = this.frame(5, this.text(player, "cl-menu-own", "%clan%", clan.name), Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        String role = uuid.equals(clan.leader) ? "leader" : clan.member(uuid).role;
        this.clanIcon(menu, 4, clan, "", " §f§l", this.lines(player, "cl-menu-head", "%leader%", clan.leaderName(),
                "%role%", this.clans.roleName(clan, role, player), "%level%", String.valueOf(level.number()), "%bar%", bar,
                "%place%", String.valueOf(1 + this.clans.clans.values().stream().filter(c -> c.xp > clan.xp).count()),
                "%desc%", clan.desc.isEmpty() ? "-" : clan.desc), null);
        this.clans.more.buttons(player, clan, group, here, menu);
        menu.set(20, this.item(player, Material.PLAYER_HEAD, "cl-menu-members", "%members%", String.valueOf(clan.members.size()), "%max%", String.valueOf(level.members()),
                "%online%", String.valueOf(this.clans.online(clan))), click -> this.members(click.player(), 0));
        menu.set(21, this.item(player, Material.GOLD_BLOCK, here ? "cl-menu-bank" : "cl-menu-bank-hub", "%map%", map,
                "%balance%", here ? currency.format(this.clans.bank(clan, group)) : "-"), click -> this.bank(click.player()));
        menu.set(22, this.item(player, Material.CHEST, here ? "cl-menu-vault" : "cl-menu-vault-hub", "%map%", map, "%slots%", String.valueOf(level.vault())), click -> {
            click.player().closeInventory();
            this.clans.vault(click.player());
        });
        menu.set(23, this.item(player, Material.RED_BED, "cl-menu-home", "%map%", map,
                "%count%", String.valueOf(clan.homes.keySet().stream().filter(key -> key.startsWith(group + "#")).count()), "%max%", String.valueOf(this.clans.homesAllowed(clan))), click -> {
            click.player().closeInventory();
            if (click.right()) {
                this.clans.setHome(click.player(), click.shift() ? 2 : 1);
            } else {
                this.clans.home(click.player(), click.shift() ? 2 : 1);
            }
        });
        menu.set(24, this.item(player, Material.EXPERIENCE_BOTTLE, "cl-menu-levels", "%level%", String.valueOf(level.number())), click -> this.levels(click.player()));
        Currency rubies = this.clans.rubies();
        if (rubies != null) {
            menu.set(29, this.item(player, Material.AMETHYST_SHARD, "cl-menu-shop", "%balance%", rubies.format(this.clans.rubies(clan))), click -> this.shop(click.player()));
        }
        menu.set(30, this.item(player, Material.GOLDEN_HELMET, "cl-menu-top"), click -> this.top(click.player(), "level", "*"));
        menu.set(31, this.item(player, Material.WRITABLE_BOOK, "cl-menu-chat"), click -> {
            click.player().closeInventory();
            this.clans.toggleChat(click.player());
        });
        if (this.can(player, clan, "invite")) {
            menu.set(32, this.item(player, Material.NAME_TAG, "cl-menu-requests", "%count%", String.valueOf(clan.requests.size())),
                    click -> {
                        if (click.right()) {
                            this.invite(click.player(), 0);
                        } else {
                            this.requests(click.player(), 0);
                        }
                    });
        }
        org.bukkit.configuration.ConfigurationSection kit = here ? this.clans.kitOf(clan) : null;
        int first = here && kit == null ? this.clans.firstKit() : 0;
        if (first > 0) {
            // 1.5.4: набора ещё нет — серая кнопка: с какого уровня и что внутри / no kit yet — a grey button: from which level and what is inside
            menu.set(25, this.item(player, Material.GRAY_DYE, "cl-menu-kit-locked", "%level%", String.valueOf(first),
                    "%items%", com.igrobar.ibeconomy.util.Text.color(String.join("\n", this.inside(this.clans.kitOf(first))))), click -> this.levels(click.player()));
        }
        if (kit != null) {
            List<String> inside = this.inside(kit);
            long wait = this.clans.kitWait(uuid, group);
            menu.set(25, this.item(player, Material.CHEST_MINECART, "cl-menu-kit", "%items%", com.igrobar.ibeconomy.util.Text.color(String.join("\n", inside)),
                    "%when%", wait > 0 ? "§c" + Look.time(this.plugin, player, wait) : this.text(player, "cl-kit-ready")), click -> {
                click.player().closeInventory();
                this.clans.kit(click.player());
            });
        }
        menu.set(33, this.item(player, Material.COMPARATOR, "cl-menu-settings"), click -> this.settings(click.player()));
        menu.set(40, this.item(player, Material.OAK_DOOR, uuid.equals(clan.leader) ? "cl-menu-disband" : "cl-menu-leave"), click -> {
            click.player().closeInventory();
            this.clans.command(click.player(), this.clans.commandName("clan"), new String[] {uuid.equals(clan.leader) ? "disband" : "leave"});
        });
        return menu;
    }

    // ------------------------------------------------------------------ typing in chat

    /** Первая строка надписи — заголовок окна. / The first line of a text — the window title. */
    String title(Player player, String key, Object... placeholders) {
        return this.text(player, key, placeholders).split("\n")[0];
    }

    private String limits(Player player, String key, String what) {
        return this.text(player, key, "%min%", this.clans.yml().getString("create." + what + "-min"), "%max%", this.clans.yml().getString("create." + what + "-max"));
    }

    /** Название и тег: одно окно с двумя полями (1.21.6+) или два вопроса в чате. / The name and tag: one window or two chat questions. */
    private void askNames(Player player, String title, String body, String oldName, String oldTag, java.util.function.BiConsumer<String, String> action) {
        player.closeInventory();
        Runnable chat = () -> this.plugin.extras().chatInput().ask(player, "cl-ask-name", name -> this.plugin.extras().chatInput().ask(player, "cl-ask-tag",
                tag -> action.accept(name, tag),
                "%min%", this.clans.yml().getString("create.tag-min"), "%max%", this.clans.yml().getString("create.tag-max")),
                "%min%", this.clans.yml().getString("create.name-min"), "%max%", this.clans.yml().getString("create.name-max"));
        MainMenu menu = this.plugin.extras().mainMenu();
        if (!menu.clanDialogs(player)) {
            chat.run();
            return;
        }
        menu.ask(player, title, body, List.of(MainMenu.textInput("f0", this.limits(player, "cl-form-name", "name"), oldName),
                MainMenu.textInput("f1", this.limits(player, "cl-form-tag", "tag"), oldTag)), () -> this.main(player), values -> action.accept(values[0], values[1]), chat);
    }

    void askCreate(Player player) {
        BigDecimal price = Money.parse(this.clans.yml().getString("create.price", "10000"));
        this.askNames(player, this.title(player, "cl-form-create"), this.text(player, "cl-form-price", "%price%",
                this.clans.primary0().format(price == null ? BigDecimal.ZERO : price)), "", "", (name, tag) -> this.async(() -> {
                    if (this.clans.create(player, name, tag)) {
                        this.main(player);
                    }
                }));
    }

    void askRename(Player player) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (clan == null || !player.getUniqueId().equals(clan.leader)) {
            this.clans.send(player, "cl-leader-only");
            return;
        }
        this.askNames(player, this.title(player, "cl-form-rename"), null, clan.name, clan.tag, (name, tag) -> this.async(() -> this.clans.rename(player, clan, name, tag, false)));
    }

    /** Одно поле: окно (1.21.6+) или вопрос в чате. / One field: a window (1.21.6+) or a question in chat. */
    void askText(Player player, String title, java.util.function.Supplier<String> body, String label, String initial, int length, String chatKey,
            Consumer<Player> back, Consumer<String> action) {
        player.closeInventory();
        Runnable chat = () -> this.plugin.extras().chatInput().ask(player, chatKey, action);
        MainMenu menu = this.plugin.extras().mainMenu();
        if (!menu.clanDialogs(player)) {
            chat.run();
            return;
        }
        // текст окна читает балансы, поэтому не в потоке игры / the window text reads balances, so off the game thread
        this.async(() -> menu.ask(player, title, body == null ? null : body.get(), List.of(MainMenu.textInput("f0", label, initial, length)),
                () -> back.accept(player), values -> action.accept(values[0]), chat));
    }

    /** Сумма: что уже стоит — сразу в поле. / An amount: the current value is already in the field. */
    void askMoney(Player player, String title, java.util.function.Supplier<String> body, String label, BigDecimal now, Consumer<Player> back, Consumer<BigDecimal> action) {
        this.askText(player, title, body, label == null ? this.text(player, "menu-input-amount") : label,
                now == null || now.signum() < 0 ? "" : now.stripTrailingZeros().toPlainString(), 48, "cl-ask-amount", back, input -> {
                    BigDecimal amount = Money.parse(input);
                    if (amount == null || amount.signum() < 0) {
                        this.clans.send(player, "invalid-amount", "%input%", input);
                    } else {
                        action.accept(amount);
                    }
                });
    }

    /** «В казне … · у вас …» на карте игрока. / "In the bank … · you have …" on the player's map. */
    String moneyNow(Player player, Clan clan) {
        Currency currency = this.clans.primary0();
        return this.text(player, "cl-form-money", "%bank%", currency.format(this.clans.bank(clan, this.plugin.service().groupOf(player.getUniqueId()))),
                "%wallet%", currency.format(this.plugin.service().balance(player.getUniqueId(), currency)));
    }

    // ------------------------------------------------------------------ other clans

    private String joinText(Player player, Clan clan) {
        return this.text(player, "cl-join-" + clan.join);
    }

    private List<String> about(Player player, Clan clan) {
        return this.lines(player, "cl-clan-lore", "%leader%", clan.leaderName(), "%level%", String.valueOf(this.clans.level(clan).number()),
                "%members%", String.valueOf(clan.members.size()), "%max%", String.valueOf(this.clans.level(clan).members()), "%online%", String.valueOf(this.clans.online(clan)),
                "%percent%", String.valueOf(clan.percent), "%join%", this.joinText(player, clan), "%desc%", clan.desc.isEmpty() ? "-" : clan.desc);
    }

    void list(Player player, int page) {
        this.async(() -> {
            List<Clan> all = this.clans.clans.values().stream().sorted(Comparator.comparingLong((Clan c) -> -c.xp).thenComparing(c -> c.name)).toList();
            Menu menu = this.frame(6, this.text(player, "cl-menu-list-title"), Material.GRAY_STAINED_GLASS_PANE);
            for (int i = 0; i < INNER.length && page * INNER.length + i < all.size(); i++) {
                Clan clan = all.get(page * INNER.length + i);
                this.clanIcon(menu, INNER[i], clan, "", " §f", this.about(player, clan), click -> this.view(click.player(), clan));
            }
            this.pages(menu, player, page, all.size(), next -> this.list(player, next));
            this.back(menu, player, 45, this::main);
            this.show(player, menu);
        });
    }

    void view(Player player, Clan clan) {
        this.async(() -> {
            Menu menu = this.frame(6, this.text(player, "cl-menu-own", "%clan%", clan.name), Material.GRAY_STAINED_GLASS_PANE);
            this.clanIcon(menu, 4, clan, "", " §f", this.about(player, clan), null);
            List<Map.Entry<UUID, Clan.Member>> members = this.sorted(clan);
            for (int i = 0; i < INNER.length && i < members.size(); i++) {
                Clan.Member member = members.get(i).getValue();
                menu.set(INNER[i], Menu.head(members.get(i).getKey(), "§f" + member.name, List.of("§7" + this.clans.roleName(clan, member.role, player))), null);
            }
            if (this.clans.clanOf(player.getUniqueId()) == null) {
                menu.set(49, this.item(player, Material.LIME_DYE, clan.invites.getOrDefault(player.getUniqueId(), 0L) > System.currentTimeMillis() || clan.join.equals("open")
                        ? "cl-btn-join-now" : "cl-btn-request"), click -> {
                    click.player().closeInventory();
                    this.async(() -> this.clans.join(click.player(), clan));
                });
            }
            this.back(menu, player, 45, who -> this.list(who, 0));
            this.show(player, menu);
        });
    }

    void top(Player player, String kind, String group) {
        this.async(() -> {
            List<ClanSystem.Row> rows = this.clans.top(kind, group);
            String language = this.plugin.lang().languageOf(player);
            Menu menu = this.frame(6, this.text(player, "cl-top-" + kind) + " §8" + (group.equals("*") ? this.text(player, "holo-server") : this.plugin.groupDisplayName(group, player)),
                    Material.YELLOW_STAINED_GLASS_PANE);
            for (int i = 0; i < INNER.length && i < rows.size(); i++) {
                Clan clan = rows.get(i).clan();
                List<String> lore = new ArrayList<>(List.of("§e" + this.clans.topValue(kind, rows.get(i), language)));
                lore.addAll(this.about(player, clan));
                this.clanIcon(menu, INNER[i], clan, "§6#" + (i + 1) + " ", " §f", lore, click -> this.view(click.player(), clan));
            }
            if (rows.isEmpty()) {
                menu.set(22, Menu.item(Material.PAPER, this.text(player, "holo-empty"), List.of()), null);
            }
            int slot = 47;
            for (String other : ClanSystem.TOPS) {
                ItemStack icon = Menu.item(switch (other) {
                    case "money" -> Material.GOLD_INGOT;
                    case "kills" -> Material.IRON_SWORD;
                    case "wins" -> Material.CROSSBOW;
                    default -> Material.EXPERIENCE_BOTTLE;
                }, this.text(player, "cl-top-" + other), List.of());
                menu.set(slot++, other.equals(kind) ? Menu.glow(icon) : icon, click -> this.top(click.player(), other, other.equals("level") ? "*" : group));
            }
            if (!kind.equals("level")) {
                List<String> maps = new ArrayList<>(List.of("*"));
                maps.addAll(this.clans.maps());
                String next = maps.get((maps.indexOf(group) + 1) % maps.size());
                menu.set(51, this.item(player, Material.MAP, "cl-top-map", "%map%", group.equals("*") ? this.text(player, "holo-server") : this.plugin.groupDisplayName(group, player)),
                        click -> this.top(click.player(), kind, next));
            }
            menu.set(53, this.item(player, Material.TOTEM_OF_UNDYING, "cl-fame-button"), click -> this.clans.more.fame(click.player(), "*"));
            this.back(menu, player, 45, this::main);
            this.show(player, menu);
        });
    }

    private List<String> inside(org.bukkit.configuration.ConfigurationSection kit) {
        return this.clans.kitItems(kit).stream().map(one -> "&8• &f" + Look.mark(one)).toList();
    }

    /** 1.5.4: какой набор даёт уровень. / Which kit a level gives. */
    private void kitLines(Player player, ItemStack icon, int level) {
        org.bukkit.inventory.meta.ItemMeta meta = icon.getItemMeta();
        if (meta == null || this.clans.firstKit() == 0) {
            return;
        }
        org.bukkit.configuration.ConfigurationSection kit = this.clans.kitOf(level);
        List<String> lore = new ArrayList<>(meta.getLore() == null ? List.of() : meta.getLore());
        lore.add("");
        if (kit == null) {
            lore.add(this.text(player, "cl-level-kit-none"));
        } else {
            lore.add(this.text(player, "cl-level-kit", "%hours%", this.clans.yml().getString("kit.every-hours", "24")));
            this.inside(kit).forEach(line -> lore.add(com.igrobar.ibeconomy.util.Text.color(line)));
        }
        meta.setLore(lore);
        icon.setItemMeta(meta);
    }

    void levels(Player player) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        Currency currency = this.plugin.service().currencyManager().primary();
        Menu menu = this.frame(5, this.text(player, "cl-menu-levels-title"), Material.LIME_STAINED_GLASS_PANE);
        int have = clan == null ? 0 : this.clans.level(clan).number();
        int i = 0;
        for (ClanSystem.Level level : this.clans.levels()) {
            if (i >= INNER.length || INNER[i] >= 36) {
                break;
            }
            ItemStack icon = this.item(player, level.number() <= have ? Material.LIME_DYE : Material.GRAY_DYE, "cl-level-item", "%level%", String.valueOf(level.number()),
                    "%xp%", String.valueOf(level.xp()), "%members%", String.valueOf(level.members()), "%slots%", String.valueOf(level.vault()),
                    "%bank%", level.bank().signum() < 0 ? "∞" : currency.format(level.bank()), "%homes%", String.valueOf(level.homes()));
            this.kitLines(player, icon, level.number());
            menu.set(INNER[i++], level.number() == have ? Menu.glow(icon) : icon, null);
        }
        List<String> how = this.lines(player, "cl-xp-how");
        for (String type : List.of("quest", "player-kill", "sell-money", "mine", "kill", "online")) {
            var source = this.clans.yml().getConfigurationSection("xp.sources." + type);
            if (source != null && source.getDouble("xp") > 0) {
                how.add(this.text(player, "cl-xp-" + type, "%each%", Boosters.format(source.getDouble("each", 1)), "%xp%", Boosters.format(source.getDouble("xp"))));
            }
        }
        how.add(this.text(player, "cl-xp-cap", "%cap%", String.valueOf(this.clans.yml().getInt("xp.daily-limit-per-player", 100))));
        menu.set(40, Menu.item(Material.KNOWLEDGE_BOOK, how.get(0), how.subList(1, how.size())), null);
        this.back(menu, player, 36, this::main);
        this.show(player, menu);
    }

    // ------------------------------------------------------------------ members

    private List<Map.Entry<UUID, Clan.Member>> sorted(Clan clan) {
        return clan.members.entrySet().stream().sorted(Comparator.comparingInt((Map.Entry<UUID, Clan.Member> e) -> -Clan.rank(e.getValue().role))
                .thenComparing(e -> e.getValue().name)).toList();
    }

    void members(Player player, int page) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (clan == null) {
            return;
        }
        Currency currency = this.plugin.service().currencyManager().primary();
        String storage = currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
        List<Map.Entry<UUID, Clan.Member>> all = this.sorted(clan);
        Menu menu = this.frame(6, this.text(player, "cl-menu-members-title", "%clan%", clan.name), Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        for (int i = 0; i < INNER.length && page * INNER.length + i < all.size(); i++) {
            UUID uuid = all.get(page * INNER.length + i).getKey();
            Clan.Member member = all.get(page * INNER.length + i).getValue();
            boolean online = Bukkit.getPlayer(uuid) != null;
            boolean mayAct = clan.rank(uuid) < clan.rank(player.getUniqueId()) && (this.can(player, clan, "roles") || this.can(player, clan, "kick"));
            List<String> lore = this.lines(player, "cl-member-lore", "%role%", this.clans.roleName(clan, member.role, player), "%xp%", String.valueOf(member.xp),
                    "%given%", currency.format(member.given.getOrDefault(storage, BigDecimal.ZERO)), "%rubies%", member.given.getOrDefault("*", BigDecimal.ZERO).stripTrailingZeros().toPlainString(),
                    "%seen%", online ? this.text(player, "cl-online") : Feature.duration(System.currentTimeMillis() - member.seen));
            if (mayAct) {
                lore.addAll(this.lines(player, "cl-member-click"));
            }
            menu.set(INNER[i], Menu.head(uuid, (online ? "§a" : "§7") + member.name, lore), mayAct ? click -> this.member(click.player(), uuid) : null);
        }
        this.pages(menu, player, page, all.size(), next -> this.members(player, next));
        this.back(menu, player, 45, this::main);
        this.show(player, menu);
    }

    private void member(Player player, UUID target) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        Clan.Member member = clan == null ? null : clan.member(target);
        if (member == null) {
            return;
        }
        Menu menu = this.frame(3, "§8" + member.name, Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        menu.set(4, Menu.head(target, "§f" + member.name, List.of("§7" + this.clans.roleName(clan, member.role, player))), null);
        int slot = 10;
        if (this.can(player, clan, "roles")) {
            Material[] icons = {Material.WOODEN_SWORD, Material.STONE_SWORD, Material.IRON_SWORD, Material.DIAMOND_SWORD};
            for (int i = 0; i < 4; i++) {
                String role = Clan.ROLES.get(i);
                if (Clan.rank(role) < clan.rank(player.getUniqueId())) {
                    ItemStack icon = this.item(player, icons[i], "cl-set-role", "%role%", this.clans.roleName(clan, role, player));
                    menu.set(slot, member.role.equals(role) ? Menu.glow(icon) : icon, click -> {
                        this.clans.role(click.player(), target, role);
                        this.plugin.tasks().playerLater(click.player(), () -> this.members(click.player(), 0), 5L);
                    });
                }
                slot++;
            }
        }
        if (player.getUniqueId().equals(clan.leader)) {
            menu.set(15, this.item(player, Material.GOLDEN_HELMET, "cl-make-leader"), click -> {
                click.player().closeInventory();
                this.clans.transfer(click.player(), target, this.clans.commandName("clan"));
            });
        }
        if (this.can(player, clan, "kick") && clan.rank(target) < clan.rank(player.getUniqueId())) {
            boolean muted = member.muted > System.currentTimeMillis();
            menu.set(14, this.item(player, muted ? Material.LIME_DYE : Material.INK_SAC, muted ? "cl-unmute" : "cl-mute"), click -> {
                click.player().closeInventory();
                this.clans.mute(click.player(), target, muted ? 0 : click.right() ? 1440 : 60);
            });
        }
        if (this.can(player, clan, "kick")) {
            menu.set(16, this.item(player, Material.BARRIER, "cl-kick"), click -> {
                click.player().closeInventory();
                this.clans.kick(click.player(), target);
            });
        }
        this.back(menu, player, 18, who -> this.members(who, 0));
        this.show(player, menu);
    }

    void requests(Player player, int page) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (clan == null || !this.can(player, clan, "invite")) {
            this.clans.send(player, "cl-no-right");
            return;
        }
        List<Map.Entry<UUID, String>> all = new ArrayList<>(clan.requests.entrySet());
        all.sort(Map.Entry.comparingByValue());
        Menu menu = this.frame(6, this.text(player, "cl-menu-requests-title"), Material.ORANGE_STAINED_GLASS_PANE);
        for (int i = 0; i < INNER.length && page * INNER.length + i < all.size(); i++) {
            UUID uuid = all.get(page * INNER.length + i).getKey();
            menu.set(INNER[i], Menu.head(uuid, "§f" + all.get(page * INNER.length + i).getValue(), this.lines(player, "cl-request-lore")), click -> {
                this.clans.answer(click.player(), uuid, !click.right());
                this.plugin.tasks().playerLater(click.player(), () -> this.requests(click.player(), 0), 5L);
            });
        }
        this.pages(menu, player, page, all.size(), next -> this.requests(player, next));
        menu.set(49, this.item(player, Material.NAME_TAG, "cl-btn-invite"), click -> this.invite(click.player(), 0));
        this.back(menu, player, 45, this::main);
        this.show(player, menu);
    }

    void invite(Player player, int page) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (clan == null || !this.can(player, clan, "invite")) {
            this.clans.send(player, "cl-no-right");
            return;
        }
        List<Player> free = new ArrayList<>();
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (this.clans.clanOf(online.getUniqueId()) == null && player.canSee(online) && !online.equals(player)) {
                free.add(online);
            }
        }
        free.sort(Comparator.comparing(Player::getName));
        Menu menu = this.frame(6, this.text(player, "cl-menu-invite-title"), Material.ORANGE_STAINED_GLASS_PANE);
        for (int i = 0; i < INNER.length && page * INNER.length + i < free.size(); i++) {
            Player one = free.get(page * INNER.length + i);
            menu.set(INNER[i], Menu.head(one.getUniqueId(), "§f" + one.getName(), this.lines(player, "cl-invite-lore")), click -> {
                click.player().closeInventory();
                this.clans.invite(click.player(), one.getName());
            });
        }
        this.pages(menu, player, page, free.size(), next -> this.invite(player, next));
        this.back(menu, player, 45, this::main);
        this.show(player, menu);
    }

    // ------------------------------------------------------------------ the bank

    void bank(Player player) {
        UUID uuid = player.getUniqueId();
        Clan clan = this.clans.clanOf(uuid);
        if (clan == null) {
            return;
        }
        String group = this.plugin.service().groupOf(uuid);
        this.async(() -> {
            Currency currency = this.plugin.service().currencyManager().primary();
            boolean here = this.clans.mapOk(group);
            boolean leader = uuid.equals(clan.leader);
            Menu menu = this.frame(4, this.text(player, "cl-bank-title", "%map%", this.plugin.groupDisplayName(group, player)), Material.YELLOW_STAINED_GLASS_PANE);
            List<String> maps = new ArrayList<>();
            for (String map : this.clans.maps()) {
                maps.add("§7" + this.plugin.groupDisplayName(map, player) + ": §f" + currency.format(this.clans.bank(clan, map)));
            }
            BigDecimal cap = this.clans.level(clan).bank();
            List<String> about = this.lines(player, "cl-bank-about", "%cap%", cap.signum() < 0 ? "∞" : currency.format(cap));
            about.addAll(1, maps);
            menu.set(4, Menu.item(Material.GOLD_BLOCK, about.get(0), about.subList(1, about.size())), null);
            if (here) {
                BigDecimal limit = this.clans.limit(clan, leader ? "leader" : clan.member(uuid).role);
                menu.set(11, this.item(player, Material.LIME_DYE, "cl-bank-put"), click -> this.askMoney(click.player(), this.title(player, "cl-bank-put"), () -> this.moneyNow(click.player(), clan), null, null, this::bank, amount -> this.async(() -> this.clans.deposit(click.player(), currency.scale(amount)))));
                menu.set(12, this.item(player, Material.RED_DYE, "cl-bank-take", "%limit%", limit.signum() < 0 ? "∞" : currency.format(limit)),
                        click -> this.askMoney(click.player(), this.title(player, "cl-bank-take"), () -> this.moneyNow(click.player(), clan), null, null, this::bank, amount -> {
                            if (currency.scale(amount).signum() > 0) {
                                this.async(() -> this.clans.withdraw(click.player(), currency.scale(amount), null));
                            }
                        }));
                BigDecimal fee = clan.fees.getOrDefault(group, BigDecimal.ZERO);
                menu.set(14, this.item(player, Material.CLOCK, leader ? "cl-bank-fee-leader" : "cl-bank-fee", "%amount%", currency.format(fee), "%days%", this.clans.yml().getString("bank.fee.every-days", "7")),
                        leader ? click -> this.askMoney(click.player(), this.title(player, "cl-form-fee"), () -> this.text(player, "cl-form-zero"), null, fee, this::bank, amount -> this.clans.setFee(click.player(), amount)) : null);
            }
            menu.set(15, this.item(player, Material.SHEARS, leader ? "cl-bank-percent-leader" : "cl-bank-percent", "%percent%", String.valueOf(clan.percent),
                    "%max%", this.clans.yml().getString("bank.percent.max", "10")), leader ? click -> this.askMoney(click.player(), this.title(player, "cl-form-percent"), () -> this.text(player, "cl-form-zero"),
                            this.text(player, "cl-form-percent-field", "%max%", this.clans.yml().getString("bank.percent.max", "10")), BigDecimal.valueOf(clan.percent), this::bank, amount -> this.clans.setPercent(click.player(), amount.intValue())) : null);
            List<String> log = this.lines(player, "cl-bank-log");
            this.clans.journal(clan.id, kind -> kind.startsWith("bank") || kind.equals("fee") || kind.equals("percent") || kind.equals("admin") || ClanMore.MONEY.contains(kind)).stream().limit(12)
                    .forEach(line -> log.add(this.clans.logLine(player, line)));
            menu.set(22, Menu.item(Material.WRITABLE_BOOK, log.get(0), log.subList(1, log.size())), click -> {
                click.player().closeInventory();
                this.clans.command(click.player(), this.clans.commandName("clan"), new String[] {"bank", "log"});
            });
            if (here && this.clans.part("salaries")) {
                menu.set(13, this.item(player, Material.RAW_GOLD, "cl-salary-button"), click -> this.clans.more.salaries(click.player()));
            }
            this.back(menu, player, 27, this::main);
            this.show(player, menu);
        });
    }

    // ------------------------------------------------------------------ the ruby shop

    /** Стили и покупки клана: по 21 стилю на странице. / Styles and clan purchases: 21 styles per page. */
    private static final int STYLES = 21;

    void shop(Player player) {
        this.shop(player, 0);
    }

    void shop(Player player, int page) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        Currency rubies = this.clans.rubies();
        if (clan == null) {
            return;
        }
        this.async(() -> {
            boolean leader = player.getUniqueId().equals(clan.leader);
            Menu menu = this.frame(6, this.text(player, "cl-shop-title"), Material.PURPLE_STAINED_GLASS_PANE);
            if (rubies != null) {
                menu.set(4, this.item(player, Material.AMETHYST_SHARD, "cl-shop-balance", "%balance%", rubies.format(this.clans.rubies(clan))),
                        click -> this.askMoney(click.player(), this.title(player, "cl-form-rubies"), () -> this.text(player, "cl-form-rubies-have", "%amount%",
                                rubies.format(this.plugin.service().balance(player.getUniqueId(), rubies))), null, null, this::shop, amount -> {
                            if (rubies.scale(amount).signum() > 0) {
                                this.confirm(click.player(), "cl-rubies-confirm", () -> this.async(() -> this.clans.giveRubies(click.player(), rubies.scale(amount))), "%amount%", rubies.format(amount));
                            }
                        }));
            }
            int i = 0;
            List<ClanSystem.Style> all = List.copyOf(this.clans.styles().values());
            for (ClanSystem.Style style : all.subList(Math.min(all.size(), page * STYLES), Math.min(all.size(), (page + 1) * STYLES))) {
                boolean owned = style.price().signum() <= 0 || clan.owned.contains("style:" + style.id());
                List<String> lore = new ArrayList<>(List.of(ClanSystem.styled(style.format(), clan.tag), ""));
                lore.add(owned ? this.text(player, "cl-shop-owned") : rubies == null ? "§c-" : this.text(player, "cl-shop-price", "%price%", rubies.format(style.price())));
                if (leader && (owned || rubies != null)) {
                    lore.addAll(this.lines(player, owned ? "cl-shop-use" : "cl-shop-buy"));
                }
                String name = Text.color(this.plugin.extras().shop().localize(style.name(), player));
                ItemStack icon = Menu.item(Material.NAME_TAG, name, lore);
                if (ClanSystem.running(style)) {
                    menu.live(INNER[i], meta -> {
                        List<String> now = meta.hasLore() ? new ArrayList<>(meta.getLore()) : new ArrayList<>(List.of(""));
                        now.set(0, ClanSystem.styled(style.format(), clan.tag));
                        meta.setLore(now);
                    });
                }
                menu.set(INNER[i++], clan.style.equals(style.id()) ? Menu.glow(icon) : icon, !leader || !owned && rubies == null ? null : click -> {
                    Runnable go = () -> this.async(() -> {
                        this.clans.style(click.player(), style);
                        this.shop(click.player(), page);
                    });
                    if (owned) {
                        go.run();
                    } else {
                        this.confirm(click.player(), "cl-buy-confirm", go, "%item%", name, "%price%", rubies.format(style.price()));
                    }
                });
            }
            if (rubies != null && this.clans.part("base")) {
                boolean owned = clan.owned.contains("holo");
                BigDecimal price = this.price("base.animated-label-price", "150");
                menu.set(42, this.item(player, Material.GLOW_ITEM_FRAME, owned ? "cl-shop-holo-owned" : "cl-shop-holo", "%price%", rubies.format(price)), !leader || owned ? null
                        : click -> this.confirm(click.player(), "cl-buy-confirm", () -> this.async(() -> {
                            this.clans.buy(click.player(), price, "holo", c -> c.owned.add("holo"));
                            this.shop(click.player());
                        }), "%item%", this.lines(player, "cl-shop-holo", "%price%", "").get(0), "%price%", rubies.format(price)));
            }
            if (rubies != null) {
                BigDecimal rename = this.price("rubies.rename-price", "100");
                BigDecimal icon = this.price("rubies.icon-price", "50");
                BigDecimal home = this.price("rubies.second-home-price", "150");
                menu.set(39, this.item(player, Material.ANVIL, "cl-shop-rename", "%price%", rubies.format(rename)), !leader ? null : click -> {
                    click.player().closeInventory();
                    this.askRename(click.player());
                });
                menu.set(40, this.item(player, Material.PAINTING, "cl-shop-icon", "%price%", rubies.format(icon)), !leader ? null : click -> this.pickIcon(click.player(), icon));
                boolean second = clan.owned.contains("home");
                menu.set(41, this.item(player, Material.RED_BED, second ? "cl-shop-home-owned" : "cl-shop-home", "%price%", rubies.format(home)), !leader || second ? null
                        : click -> this.confirm(click.player(), "cl-buy-confirm", () -> this.async(() -> {
                            this.clans.buy(click.player(), home, "home", c -> c.owned.add("home"));
                            this.shop(click.player());
                        }), "%item%", this.lines(player, "cl-shop-home", "%price%", "").get(0), "%price%", rubies.format(home)));
            }
            this.pages(menu, player, page, all.size(), STYLES, next -> this.shop(player, next));
            this.back(menu, player, 45, this::main);
            this.show(player, menu);
        });
    }

    private BigDecimal price(String key, String fallback) {
        BigDecimal value = Money.parse(this.clans.yml().getString(key, fallback));
        return value == null ? new BigDecimal(fallback) : value;
    }

    private void pickIcon(Player player, BigDecimal price) {
        Menu menu = this.frame(3, this.text(player, "cl-icon-title"), Material.PURPLE_STAINED_GLASS_PANE);
        menu.set(13, this.item(player, Material.HOPPER, "cl-icon-help"), null);
        this.back(menu, player, 18, this::shop);
        menu.onInventory(item -> {
            String type = item.getType().name();
            Currency rubies = this.clans.rubies();
            if (rubies != null) {
                this.confirm(player, "cl-buy-confirm", () -> this.async(() -> {
                    this.clans.buy(player, price, "icon", c -> {
                        c.icon = type;
                        return true;
                    });
                    this.shop(player);
                }), "%item%", type.toLowerCase(java.util.Locale.ROOT).replace('_', ' '), "%price%", rubies.format(price));
            }
        });
        this.show(player, menu);
    }

    void confirm(Player player, String key, Runnable yes, Object... placeholders) {
        Menu menu = this.frame(3, this.text(player, "cl-confirm-title"), Material.GRAY_STAINED_GLASS_PANE);
        menu.set(13, this.item(player, Material.PAPER, key, placeholders), null);
        menu.set(11, Menu.item(Material.LIME_CONCRETE, this.text(player, "cl-yes"), List.of()), click -> {
            click.player().closeInventory();
            yes.run();
        });
        menu.set(15, Menu.item(Material.RED_CONCRETE, this.text(player, "cl-no"), List.of()), click -> click.player().closeInventory());
        this.show(player, menu);
    }

    // ------------------------------------------------------------------ settings and roles

    private void change(Player player, String perm, java.util.function.Predicate<Clan> change, Runnable after) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (clan == null || !this.can(player, clan, perm)) {
            this.clans.send(player, "cl-no-right");
            return;
        }
        this.async(() -> {
            this.clans.clans.change(clan.id, change);
            after.run();
        });
    }

    void settings(Player player) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (clan == null) {
            return;
        }
        boolean may = this.can(player, clan, "settings");
        boolean leader = player.getUniqueId().equals(clan.leader);
        Menu menu = this.frame(3, this.text(player, "cl-settings-title"), Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        List<String> modes = List.of("open", "request", "invite");
        menu.set(10, this.item(player, Material.OAK_DOOR, "cl-set-join", "%join%", this.joinText(player, clan)), !may ? null : click -> this.change(click.player(), "settings", c -> {
            c.join = modes.get((modes.indexOf(c.join) + 1) % 3);
            return true;
        }, () -> this.settings(click.player())));
        menu.set(11, this.item(player, Material.OAK_SIGN, "cl-set-desc", "%desc%", clan.desc.isEmpty() ? "-" : clan.desc), !may ? null
                : click -> this.askText(click.player(), this.title(player, "cl-form-desc"), null, this.text(player, "cl-form-desc-field"), clan.desc, 100, "cl-ask-desc", this::settings,
                        input -> this.clans.command(click.player(), this.clans.commandName("clan"), ("desc " + input).split(" "))));
        if (this.clans.yml().getBoolean("friendly-fire.protect", true) && this.clans.yml().getBoolean("friendly-fire.allow-toggle", true)) {
            menu.set(12, this.item(player, Material.IRON_SWORD, "cl-set-ff", "%value%", this.text(player, clan.friendlyFire ? "ed-on" : "ed-off")), !may ? null
                    : click -> this.change(click.player(), "settings", c -> {
                        c.friendlyFire = !c.friendlyFire;
                        return true;
                    }, () -> this.settings(click.player())));
        }
        menu.set(13, this.item(player, Material.BOOK, "cl-set-rules", "%count%", String.valueOf(clan.rules.isBlank() ? 0 : clan.rules.split(";").length)), click -> {
            if (may && click.right()) {
                this.askText(click.player(), this.title(player, "cl-form-rules"), null, this.text(player, "cl-form-rules-field"), clan.rules, 400, "cl-ask-rules", this::settings,
                        input -> this.clans.command(click.player(), this.clans.commandName("clan"), ("rules " + input).split(" ")));
            } else {
                click.player().closeInventory();
                this.clans.showRules(click.player(), clan);
            }
        });
        menu.set(14, this.item(player, Material.GOLDEN_SWORD, "cl-set-roles"), !leader ? null : click -> this.roles(click.player()));
        menu.set(15, this.item(player, Material.NAME_TAG, "cl-set-tag"), click -> this.shop(click.player()));
        menu.set(16, this.item(player, Material.WRITABLE_BOOK, "cl-set-log"), click -> {
            click.player().closeInventory();
            this.clans.command(click.player(), this.clans.commandName("clan"), new String[] {"log"});
        });
        this.back(menu, player, 18, this::main);
        this.show(player, menu);
    }

    private void roles(Player player) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (clan == null || !player.getUniqueId().equals(clan.leader)) {
            return;
        }
        Currency currency = this.plugin.service().currencyManager().primary();
        Menu menu = this.frame(6, this.text(player, "cl-roles-title"), Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        Material[] icons = {Material.DIAMOND_SWORD, Material.IRON_SWORD, Material.STONE_SWORD, Material.WOODEN_SWORD};
        String[] roles = {"deputy", "officer", "member", "novice"};
        for (int row = 0; row < 4; row++) {
            String role = roles[row];
            int start = 9 * (row + 1);
            BigDecimal limit = this.clans.limit(clan, role);
            menu.set(start, this.item(player, icons[row], "cl-role-item", "%role%", this.clans.roleName(clan, role, player), "%limit%", limit.signum() < 0 ? "∞" : currency.format(limit)), click -> {
                click.player().closeInventory();
                if (click.right()) {
                    this.askMoney(click.player(), this.title(player, "cl-form-limit", "%role%", this.clans.roleName(clan, role, player)), null, null, limit, this::roles, amount -> this.change(click.player(), "roles", c -> {
                        c.limits.put(role, amount);
                        return true;
                    }, () -> this.roles(click.player())));
                } else {
                    this.askText(click.player(), this.title(player, "cl-form-role"), null, this.text(player, "cl-form-role-field"), Text.strip(this.clans.roleName(clan, role, player)), 16, "cl-ask-role", this::roles, input -> {
                        String name = Text.strip(input);
                        this.change(click.player(), "roles", c -> {
                            c.roleNames.put(role, name.length() > 16 ? name.substring(0, 16) : name);
                            return true;
                        }, () -> this.roles(click.player()));
                    });
                }
            });
            for (int i = 0; i < Clan.PERMS.size(); i++) {
                String perm = Clan.PERMS.get(i);
                boolean on = this.clans.roleAllowed(clan, role, perm);
                menu.set(start + 1 + i, Menu.item(on ? Material.LIME_DYE : Material.GRAY_DYE, (on ? "§a✔ " : "§c✖ ") + this.text(player, "cl-perm-" + perm),
                        this.lines(player, "ed-click-toggle")), click -> this.change(click.player(), "roles", c -> {
                    c.perms.put(role + "." + perm, !on);
                    return true;
                }, () -> this.roles(click.player())));
            }
        }
        this.back(menu, player, 45, this::settings);
        this.show(player, menu);
    }
}

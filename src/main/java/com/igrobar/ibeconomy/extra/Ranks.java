package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Particle;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * 1.5.4: привилегии (game/ranks.yml): группа LuckPerms → приваты, лоты, налог, зарплата, работы, киты, скидки и свои фишки (префикс, след из
 * частиц, молния и сообщение при входе). Красивое меню со звёздами. Дома и команды выдаёт CMI, здесь они только показаны.
 * 1.5.4: privileges (game/ranks.yml): a LuckPerms group → claims, lots, tax, salary, jobs, kits, discounts and own perks (a prefix, a particle
 * trail, lightning and a message on join). A menu with stars. Homes and commands come from CMI, here they are only shown.
 */
public final class Ranks extends Feature implements Listener {
    private static final String FILE = "ranks.yml";

    /** Привилегия. Фишки прошлых привилегий уже внутри. / A privilege. The perks of the lower ones are already inside. */
    record Rank(int index, String id, String group, String name, String color, Material icon, int slot, List<String> perks, int privates, int lots, int homes,
                double tax, BigDecimal salary, int jobs, int smithDiscount, int shieldDiscount, Set<String> flags, BigDecimal price, String currency,
                List<String> commands, int days) {
    }

    private final List<Rank> ranks = new ArrayList<>();
    private WordFilter filter = new WordFilter(List.of(), List.of());
    /** Свои настройки игрока: prefix, trail, join, lightning. / A player's own settings. */
    private final Map<UUID, Map<String, String>> own = new ConcurrentHashMap<>();
    private final Map<UUID, Integer> worked = new ConcurrentHashMap<>();
    private final Map<UUID, Long> fought = new ConcurrentHashMap<>();
    private com.igrobar.ibeconomy.platform.Tasks.Handle trails;

    public Ranks(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "ranks";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void forget(UUID uuid) {
        this.own.remove(uuid);
    }

    @Override
    protected void reloaded() {
        this.ranks.clear();
        this.filter = new WordFilter(this.config.getStringList("words.bad"), this.config.getStringList("words.allowed"));
        ConfigurationSection list = this.config.getConfigurationSection("ranks");
        if (list != null) {
            Rank last = null;
            for (String id : list.getKeys(false)) {
                ConfigurationSection one = list.getConfigurationSection(id);
                if (one == null || !one.getBoolean("enabled", true)) {
                    continue;
                }
                Rank low = one.getBoolean("inherit", true) ? last : null;
                Set<String> flags = new HashSet<>(low == null ? Set.of() : low.flags());
                one.getStringList("flags").forEach(flag -> flags.add(flag.trim().toLowerCase(Locale.ROOT)));
                last = new Rank(this.ranks.size() + 1, id.toLowerCase(Locale.ROOT), one.getString("group", id), one.getString("name", id), one.getString("color", "&f"),
                        Menu.material(one.getString("icon"), Material.LIME_STAINED_GLASS), one.getInt("slot", -1), one.getStringList("perks"),
                        one.getInt("privates", low == null ? 0 : low.privates()), one.getInt("lots", low == null ? 0 : low.lots()), one.getInt("homes", low == null ? 0 : low.homes()),
                        one.getDouble("auction-tax", low == null ? -1 : low.tax()), one.contains("salary") ? Goods.money(one.getString("salary")) : low == null ? BigDecimal.ZERO : low.salary(),
                        one.getInt("jobs", low == null ? 0 : low.jobs()), one.getInt("smith-discount", low == null ? 0 : low.smithDiscount()),
                        one.getInt("shield-discount", low == null ? 0 : low.shieldDiscount()), flags, Goods.money(one.getString("price")), one.getString("currency", "rubies"),
                        one.getStringList("commands"), one.getInt("days", 30));
                this.ranks.add(last);
            }
        }
        if (this.trails != null) {
            this.trails.cancel();
            this.trails = null;
        }
        if (this.enabled && !this.ranks.isEmpty() && this.config.getBoolean("trail.enabled", true)) {
            long period = Math.max(2, this.config.getLong("trail.period-ticks", 5));
            this.trails = this.plugin.tasks().asyncTimer(this::trails, 40L, period);
        }
    }

    void shutdown() {
        if (this.trails != null) {
            this.trails.cancel();
        }
    }

    List<Rank> all() {
        return this.ranks;
    }

    // ------------------------------------------------------------------ who has what

    /**
     * Самая высокая привилегия игрока. Группа должна быть выдана в LuckPerms: ОП без группы привилегией не считается.
     * The player's highest privilege. The group must be given in LuckPerms: an operator without a group has none.
     */
    Rank of(Player player) {
        if (!this.enabled || player == null) {
            return null;
        }
        for (int i = this.ranks.size() - 1; i >= 0; i--) {
            String permission = "group." + this.ranks.get(i).group();
            if (player.isPermissionSet(permission) && player.hasPermission(permission)) {
                return this.ranks.get(i);
            }
        }
        return null;
    }

    /** Фишка по привилегии или по отдельному праву ibeconomy.rank.<фишка>. / A perk from a privilege or the permission ibeconomy.rank.<perk>. */
    boolean has(Player player, String flag) {
        Rank rank = this.of(player);
        return this.enabled && (rank != null && rank.flags().contains(flag) || player.isPermissionSet("ibeconomy.rank." + flag) && player.hasPermission("ibeconomy.rank." + flag));
    }

    /** 1.5.4: плохое слово в обычной фразе (по словам, а не через пробелы) или null. / A bad word in an ordinary phrase, or null. */
    String badWord(String text) {
        StringBuilder letters = new StringBuilder();
        for (String word : (text + " ").split("\\s", -1)) {
            String bare = word.replaceAll("[\\p{Punct}]", "");
            if (bare.length() == 1) {
                letters.append(bare); // «п л о х о» по буквам / a word spelled with spaces
                continue;
            }
            for (String part : new String[] {word, letters.length() > 2 ? letters.toString() : ""}) {
                String found = part.isEmpty() ? null : this.filter.find(part);
                if (found != null) {
                    return found;
                }
            }
            letters.setLength(0);
        }
        return null;
    }

    /** Больше из двух: предел из config.yml и из привилегии. / The bigger of the two: the config.yml limit and the privilege's. */
    int most(Player player, int value, Function<Rank, Integer> of) {
        Rank rank = this.of(player);
        return rank == null ? value : Math.max(value, of.apply(rank));
    }

    double tax(Player player, double value) {
        Rank rank = this.of(player);
        return rank == null || rank.tax() < 0 ? value : Math.min(value, rank.tax());
    }

    /** Цена со скидкой привилегии. / A price with the privilege's discount. */
    BigDecimal discount(Player player, BigDecimal price, Function<Rank, Integer> of) {
        Rank rank = this.of(player);
        int percent = rank == null ? 0 : Math.max(0, Math.min(100, of.apply(rank)));
        return percent == 0 ? price : price.multiply(BigDecimal.valueOf(100 - percent)).movePointLeft(2);
    }

    String nameOf(Rank rank, String language) {
        return Text.color(Traders.translate(rank.color() + rank.name(), key -> this.plugin.lang().raw(language, key)));
    }

    // ------------------------------------------------------------------ own settings

    private Map<String, String> own(UUID uuid) {
        return this.own.computeIfAbsent(uuid, key -> {
            Map<String, String> map = new ConcurrentHashMap<>();
            for (String name : List.of("prefix", "trail", "join", "lightning")) {
                String value = this.data(key, "rank_" + name);
                if (value != null && !value.isBlank()) {
                    map.put(name, value);
                }
            }
            return map;
        });
    }

    private void keep(UUID uuid, String name, String value) {
        Map<String, String> map = this.own(uuid);
        if (value == null || value.isBlank()) {
            map.remove(name);
        } else {
            map.put(name, value);
        }
        this.data(uuid, "rank_" + name, value == null ? "" : value);
    }

    @Override
    public void join(Player player) {
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            this.own.remove(uuid);
            Map<String, String> mine = this.own(uuid);
            this.plugin.tasks().playerLater(player, () -> {
                if (!player.isOnline()) {
                    return;
                }
                // с сети серверов: «вошёл» — только один раз за заход / the greeting plays once per visit
                if (this.has(player, "lightning") && !"off".equals(mine.get("lightning")) && player.getGameMode() != GameMode.SPECTATOR && !hidden(player)) {
                    player.getWorld().strikeLightningEffect(player.getLocation());
                }
                String text = mine.get("join");
                if (text != null && this.has(player, "join-text") && !hidden(player)) {
                    String line = this.plugin.lang().raw(this.plugin.lang().serverLanguage(), "rk-join", "%player%", player.getName(), "%text%", text);
                    Bukkit.getOnlinePlayers().forEach(online -> online.sendMessage(Text.color(line)));
                }
            }, 30L);
        });
    }

    private static boolean hidden(Player player) {
        return player.hasMetadata("vanished") && player.getMetadata("vanished").stream().anyMatch(org.bukkit.metadata.MetadataValue::asBoolean);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        this.own.remove(uuid);
        this.fought.remove(uuid);
        this.steps.remove(uuid);
    }

    // ------------------------------------------------------------------ teleport home without waiting

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onFight(EntityDamageByEntityEvent event) {
        Player attacker = event.getDamager() instanceof Player direct ? direct
                : event.getDamager() instanceof org.bukkit.entity.Projectile shot && shot.getShooter() instanceof Player shooter ? shooter : null;
        if (this.enabled && attacker != null && event.getEntity() instanceof Player victim && attacker != victim) {
            long now = System.currentTimeMillis();
            this.fought.put(attacker.getUniqueId(), now);
            this.fought.put(victim.getUniqueId(), now);
        }
    }

    /** Домой в приват сразу, но не из боя. / Home to a claim at once, but not out of a fight. */
    boolean instantHome(Player player) {
        Long last = this.fought.get(player.getUniqueId());
        return this.has(player, "instant-home") && (last == null || System.currentTimeMillis() - last > this.config.getLong("instant-home-fight-seconds", 15) * 1000L);
    }

    // ------------------------------------------------------------------ salary

    @Override
    public void minute() {
        int every = Math.max(1, this.config.getInt("salary.every-minutes", 30));
        int afk = this.config.getInt("salary.afk-minutes", 5);
        for (Player player : Bukkit.getOnlinePlayers()) {
            Rank rank = this.of(player);
            String group = this.group(player.getUniqueId());
            Currency currency = this.currency(this.config.getString("salary.currency", null));
            if (rank == null || rank.salary().signum() <= 0 || !this.config.getBoolean("salary.enabled", true) || this.onMap(this.config.getStringList("salary.disabled-maps"), group)
                    || this.plugin.noIncome(currency, currency.storageGroup(group)) || this.plugin.rewards() != null && this.plugin.rewards().isAfk(player.getUniqueId(), afk)) {
                continue;
            }
            if (this.worked.merge(player.getUniqueId(), 1, Integer::sum) >= every) {
                this.worked.remove(player.getUniqueId());
                BigDecimal amount = currency.scale(rank.salary());
                this.accounts().deposit(player.getUniqueId(), currency, currency.storageGroup(group), amount, TxType.SALARY, "ranks", null, "salary " + rank.id());
                this.send(player, "rk-salary-paid", "%amount%", currency.format(amount), "%rank%", this.nameOf(rank, this.plugin.lang().languageOf(player)));
            }
        }
    }

    // ------------------------------------------------------------------ particle trail

    private void trails() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            Map<String, String> mine = this.own.get(player.getUniqueId());
            String id = mine == null ? null : mine.get("trail");
            if (id != null) {
                this.plugin.tasks().player(player, () -> this.trail(player, id));
            }
        }
    }

    private final Map<UUID, Location> steps = new ConcurrentHashMap<>();

    private void trail(Player player, String id) {
        Location now = player.getLocation();
        Location last = this.steps.put(player.getUniqueId(), now);
        // стоит, крадётся, невидим — следа нет: он не должен выдавать спрятавшегося / standing, sneaking, invisible — no trail: it must not give away a hider
        if (last == null || last.getWorld() != now.getWorld() || last.distanceSquared(now) < 0.01 || player.isSneaking() || player.isInvisible() || hidden(player)
                || player.hasPotionEffect(org.bukkit.potion.PotionEffectType.INVISIBILITY) || player.getGameMode() == GameMode.SPECTATOR || !this.has(player, "trail")
                || this.onMap(this.config.getStringList("trail.disabled-maps"), this.group(player.getUniqueId()))) {
            return;
        }
        Particle particle = particle(this.config.getString("trail.list." + id + ".particle", ""));
        if (particle != null) {
            now.getWorld().spawnParticle(particle, now.clone().add(0, 0.2, 0), Math.max(1, this.config.getInt("trail.list." + id + ".count", 3)), 0.2, 0.1, 0.2, 0.01);
        }
    }

    private static Particle particle(String name) {
        try {
            Particle particle = Particle.valueOf(name.trim().toUpperCase(Locale.ROOT));
            return particle.getDataType() == Void.class ? particle : null;
        } catch (RuntimeException unknown) {
            return null; // такой частицы нет на этой версии / no such particle on this version
        }
    }

    // ------------------------------------------------------------------ menu

    private static String stars(String color, int lit, int all) {
        return color + "★".repeat(Math.max(0, lit)) + "&8" + "★".repeat(Math.max(0, all - lit));
    }

    private DonationShop.Shop shop(Player player) {
        return new DonationShop.Shop("ranks", this.config, this.group(player.getUniqueId()), true);
    }

    private DonationShop.Offer offer(Rank rank) {
        return new DonationShop.Offer(rank.id(), 0, rank.icon(), rank.color() + "&l" + rank.name() + (rank.days() > 0 ? " &7(" + rank.days() + " {t:shop-days})" : ""), List.of(), rank.price(),
                rank.currency(), rank.commands(), "", "", "group." + rank.group(), DonationShop.discounts(this.config), false, false, 0, 0, 0);
    }

    /** Клетка привилегии: своя (slot) или по порядку. / A privilege's cell: its own (slot) or by its order. */
    static int cell(int slot, int index) {
        return slot >= 0 && slot < 45 ? slot : Math.min(44, index <= 7 ? 9 + index : index <= 14 ? 13 + index : index <= 21 ? 15 + index : 0);
    }

    public void open(Player player) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        String own = this.config.getString("window.title", "");
        Menu menu = new Menu(5, PrivatWindow.tint(own == null || own.isBlank() ? this.plugin.lang().get(player, "rk-title") : Menu.fit(this.plugin.extras().customMenus().text(player, own)), this.config.getString("window.title-color", "")));
        Rank mine = this.of(player);
        for (Rank rank : this.ranks) {
            int slot = cell(rank.slot(), rank.index());
            menu.set(slot, this.look(player, rank, mine), click -> this.choose(click.player(), rank));
        }
        menu.set(40, new Look(this.plugin, player).gap().text("rk-settings-lore").click("look-open").on(Material.NETHER_STAR, this.plugin.lang().get(player, "rk-settings")),
                click -> this.settings(click.player()));
        String site = Look.site(this.plugin, "menus");
        menu.set(41, new Look(this.plugin, player).gap().text(site.isEmpty() ? "rk-how" : "rk-how-site", "%site%", site).on(Material.BOOK, this.plugin.lang().get(player, "rk-how-title")), null);
        java.util.Set<Integer> used = new java.util.HashSet<>(List.of(40, 41));
        this.ranks.forEach(rank -> used.add(cell(rank.slot(), rank.index())));
        PrivatWindow.decorate(this.plugin, player, menu, PrivatWindow.look(this.config.getConfigurationSection("window")), 5, used);
        menu.backAt(38, 37).open(player);
    }

    private org.bukkit.inventory.ItemStack look(Player player, Rank rank, Rank mine) {
        String c = rank.color();
        String language = this.plugin.lang().languageOf(player);
        Look look = new Look(this.plugin, player);
        look.text("rk-rating", "%stars%", stars(c, rank.index(), this.ranks.size())).gap();
        if (rank.index() > 1) {
            look.text("rk-includes", "%rank%", this.nameOf(this.ranks.get(rank.index() - 2), language), "%c%", c);
        }
        for (String perk : rank.perks()) {
            look.raw(c + "• &f" + Look.text(this.plugin, player, perk).replace("%c%", Text.color(c)));
        }
        if (rank.lots() > 0) {
            look.text("rk-lots", "%n%", String.valueOf(rank.lots()), "%c%", c);
        }
        if (rank.privates() > 0) {
            look.text("rk-privates", "%n%", String.valueOf(rank.privates()), "%c%", c);
        }
        if (rank.homes() > 0) {
            look.text("rk-homes", "%n%", String.valueOf(rank.homes()), "%c%", c);
        }
        if (rank.jobs() > 1) {
            look.text("rk-jobs", "%n%", String.valueOf(rank.jobs()), "%c%", c);
        }
        if (rank.tax() >= 0) {
            look.text("rk-tax", "%n%", Boosters.format(rank.tax()), "%c%", c);
        }
        if (rank.salary().signum() > 0 && this.config.getBoolean("salary.enabled", true)) {
            look.text("rk-salary", "%n%", this.currency(this.config.getString("salary.currency", null)).format(rank.salary()),
                    "%minutes%", String.valueOf(Math.max(1, this.config.getInt("salary.every-minutes", 30))), "%c%", c);
        }
        if (rank.price().signum() > 0 && !rank.commands().isEmpty()) {
            Currency currency = this.currency(rank.currency());
            BigDecimal price = this.priceFor(player, rank);
            look.gap().price("look-price", currency, price).balance(currency, this.group(player.getUniqueId()), price);
            if (rank.days() > 0) {
                look.text("rk-days", "%days%", String.valueOf(rank.days()));
            }
        }
        if (mine != null && mine.index() >= rank.index()) {
            look.click(mine == rank ? "rk-yours" : "rk-yours-higher");
        } else if (rank.price().signum() > 0 && !rank.commands().isEmpty()) {
            look.click("look-buy");
        }
        org.bukkit.inventory.ItemStack icon = look.on(rank.icon(), this.plugin.lang().get(player, "rk-name", "%rank%", c + "&l" + Text.strip(this.nameOf(rank, language))));
        icon.setAmount(Math.max(1, Math.min(64, rank.index())));
        return mine == rank ? Menu.glow(icon) : icon;
    }

    private BigDecimal priceFor(Player player, Rank rank) {
        DonationShop shop = this.plugin.extras().shop();
        return DonationShop.discounted(this.currency(rank.currency()), rank.price(), shop.bestDiscount(player, this.shop(player), this.offer(rank), null));
    }

    private void choose(Player player, Rank rank) {
        Rank mine = this.of(player);
        if (mine != null && mine.index() >= rank.index()) {
            this.send(player, "rk-have", "%rank%", this.nameOf(mine, this.plugin.lang().languageOf(player)));
            return;
        }
        if (rank.price().signum() <= 0 || rank.commands().isEmpty()) {
            return;
        }
        Currency currency = this.currency(rank.currency());
        BigDecimal price = this.priceFor(player, rank);
        if (this.accounts().balance(player.getUniqueId(), currency, currency.storageGroup(this.group(player.getUniqueId()))).compareTo(price) < 0) {
            Look.poor(this.plugin, player, currency, price, this.group(player.getUniqueId()));
            return;
        }
        this.plugin.extras().shop().buy(player, this.shop(player), this.offer(rank), price);
    }

    /** Мои фишки: префикс, след, сообщение и молния при входе. / My perks: the prefix, the trail, the join message and lightning. */
    void settings(Player player) {
        Menu menu = new Menu(3, this.plugin.lang().get(player, "rk-settings-title"));
        Map<String, String> mine = this.own.getOrDefault(player.getUniqueId(), Map.of());
        String none = this.plugin.lang().get(player, "rk-none");
        this.perk(player, menu, 10, "own-prefix", Material.NAME_TAG, "rk-prefix", mine.get("prefix") == null ? none : Text.color(mine.get("prefix")), click -> {
            if (click.right()) {
                this.change(click.player(), "prefix", null, "rk-prefix-removed");
            } else {
                this.askPrefix(click.player());
            }
        });
        String trail = mine.get("trail");
        this.perk(player, menu, 12, "trail", Material.BLAZE_POWDER, "rk-trail", trail == null ? none : Look.text(this.plugin, player, this.config.getString("trail.list." + trail + ".name", trail)),
                click -> this.chooseTrail(click.player()));
        this.perk(player, menu, 14, "join-text", Material.OAK_SIGN, "rk-join-text", mine.get("join") == null ? none : Text.color(mine.get("join")), click -> {
            if (click.right()) {
                this.change(click.player(), "join", null, "rk-join-removed");
            } else {
                this.askJoin(click.player());
            }
        });
        boolean on = !"off".equals(mine.get("lightning"));
        this.perk(player, menu, 16, "lightning", Material.LIGHTNING_ROD, "rk-lightning", this.plugin.lang().get(player, on ? "rk-on" : "rk-off"),
                click -> this.change(click.player(), "lightning", on ? "off" : null, null));
        menu.set(18, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.open(click.player()));
        menu.open(player);
    }

    private void perk(Player player, Menu menu, int slot, String flag, Material icon, String key, String now, java.util.function.Consumer<Menu.Click> action) {
        boolean has = this.has(player, flag);
        Look look = new Look(this.plugin, player).gap().text(key + "-lore");
        if (has) {
            look.gap().text("rk-now", "%now%", now).click(key + "-click");
        } else {
            Rank from = this.ranks.stream().filter(rank -> rank.flags().contains(flag)).findFirst().orElse(null);
            look.gap().text("rk-locked", "%rank%", from == null ? "-" : this.nameOf(from, this.plugin.lang().languageOf(player)));
        }
        menu.set(slot, look.on(has ? icon : Material.GRAY_DYE, this.plugin.lang().get(player, key)), click -> {
            if (this.has(click.player(), flag)) {
                action.accept(click);
            } else {
                this.send(click.player(), "rk-no-perk");
            }
        });
    }

    private void change(Player player, String name, String value, String message) {
        this.plugin.tasks().async(() -> {
            this.keep(player.getUniqueId(), name, value);
            this.plugin.tasks().player(player, () -> {
                if (message != null) {
                    this.send(player, message);
                }
                this.settings(player);
            });
        });
    }

    private void chooseTrail(Player player) {
        ConfigurationSection list = this.config.getConfigurationSection("trail.list");
        List<String> ids = list == null ? List.of() : list.getKeys(false).stream().filter(id -> particle(list.getString(id + ".particle", "")) != null).toList();
        Menu menu = new Menu(Math.min(6, ids.size() / 9 + 3), this.plugin.lang().get(player, "rk-trail-title"));
        String now = this.own.getOrDefault(player.getUniqueId(), Map.of()).get("trail");
        menu.set(0, new Look(this.plugin, player).click(now == null ? "rk-chosen" : "look-choose").on(Material.BARRIER, this.plugin.lang().get(player, "rk-trail-off")),
                click -> this.change(click.player(), "trail", null, null));
        for (int i = 0; i < ids.size() && i + 1 < menu.size() - 9; i++) {
            String id = ids.get(i);
            org.bukkit.inventory.ItemStack icon = new Look(this.plugin, player).click(id.equals(now) ? "rk-chosen" : "look-choose")
                    .on(Menu.material(list.getString(id + ".icon"), Material.FIREWORK_STAR), Look.text(this.plugin, player, list.getString(id + ".name", id)));
            menu.set(i + 1, id.equals(now) ? Menu.glow(icon) : icon, click -> this.change(click.player(), "trail", id, null));
        }
        menu.set(menu.size() - 9, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.settings(click.player()));
        menu.open(player);
    }

    private void askPrefix(Player player) {
        int max = this.config.getInt("prefix.max-length", 12);
        this.plugin.extras().clanSystem().menus.askText(player, this.plugin.lang().get(player, "rk-prefix"),
                () -> this.plugin.lang().get(player, "rk-prefix-body", "%max%", String.valueOf(max)), this.plugin.lang().get(player, "rk-prefix-label"),
                this.own(player.getUniqueId()).getOrDefault("prefix", ""), 64, "rk-ask-prefix", this::settings, text -> this.setPrefix(player, text));
    }

    void setPrefix(Player player, String text) {
        String error = this.check(text, this.config.getInt("prefix.min-length", 2), this.config.getInt("prefix.max-length", 12), true);
        if (error != null) {
            this.send(player, error, "%min%", String.valueOf(this.config.getInt("prefix.min-length", 2)), "%max%", String.valueOf(this.config.getInt("prefix.max-length", 12)));
            return;
        }
        this.plugin.audit(player.getName() + " set the prefix " + text);
        this.change(player, "prefix", clean(text), "rk-prefix-set");
    }

    private void askJoin(Player player) {
        int max = this.config.getInt("join-text.max-length", 50);
        this.plugin.extras().clanSystem().menus.askText(player, this.plugin.lang().get(player, "rk-join-text"),
                () -> this.plugin.lang().get(player, "rk-join-body", "%player%", player.getName(), "%max%", String.valueOf(max)), this.plugin.lang().get(player, "rk-join-label"),
                this.own(player.getUniqueId()).getOrDefault("join", ""), 100, "rk-ask-join", this::settings, text -> {
                    String error = this.check(text, 2, max, false);
                    if (error != null) {
                        this.send(player, error, "%min%", "2", "%max%", String.valueOf(max));
                        return;
                    }
                    this.plugin.audit(player.getName() + " set the join message " + text);
                    this.change(player, "join", clean(text), "rk-join-set");
                });
    }

    /** Без «мигающих» букв и переносов. / No "magic" letters and line breaks. */
    private static String clean(String text) {
        return text.trim().replace('§', '&').replaceAll("(?i)&k", "").replaceAll("[\\r\\n\\t]+", " ");
    }

    /** null — текст годится, иначе ключ сообщения. / null — the text is fine, otherwise a message key. */
    String check(String text, int min, int max, boolean prefix) {
        String plain = Text.strip(Text.color(clean(text)));
        if (plain.trim().length() < min || plain.length() > max) {
            return "rk-bad-length";
        }
        // видимые знаки, без символов, которыми рисуют чужие префиксы / visible characters only
        if (plain.chars().anyMatch(c -> Character.isISOControl(c) || Character.getType(c) == Character.FORMAT || Character.getType(c) == Character.PRIVATE_USE)
                || plain.contains("%") || plain.toLowerCase(Locale.ROOT).matches(".*(https?:|www\\.|\\.(ru|com|net|org|gg|su|me)\\b).*")) {
            return "rk-bad-signs";
        }
        if (this.filter.find(plain) != null) {
            return "rk-bad-word";
        }
        if (prefix && new WordFilter(this.config.getStringList("words.reserved"), List.of()).find(plain) != null) {
            return "rk-reserved";
        }
        return null;
    }

    // ------------------------------------------------------------------ commands, placeholders

    @Override
    public List<BaseCommand> commands() {
        Ranks self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("ranks"), this.commandAliases(List.of("privileges")), "ibeconomy.ranks") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String sub = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
                if (sub.equals("removeprefix") || sub.equals("removejoin")) {
                    if (!sender.hasPermission("ibeconomy.ranks.admin")) {
                        this.send(sender, "no-permission");
                        return;
                    }
                    if (args.length < 2) {
                        this.send(sender, "rk-usage", "%label%", label);
                        return;
                    }
                    String what = sub.equals("removeprefix") ? "prefix" : "join";
                    this.async(() -> {
                        var target = this.plugin.service().find(args[1]);
                        if (target == null) {
                            this.send(sender, "player-not-found", "%player%", args[1]);
                            return;
                        }
                        self.keep(target.uuid(), what, null);
                        self.plugin.audit(sender.getName() + " removed the " + what + " of " + args[1]);
                        this.send(sender, "rk-admin-removed", "%player%", args[1]);
                    });
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (sub.equals("my") || sub.equals("settings")) {
                    self.settings(player);
                } else if (sub.equals("prefix")) {
                    if (!self.has(player, "own-prefix")) {
                        this.send(player, "rk-no-perk");
                    } else if (args.length > 1) {
                        self.setPrefix(player, String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)));
                    } else {
                        self.askPrefix(player);
                    }
                } else {
                    self.open(player);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return sender.hasPermission("ibeconomy.ranks.admin") ? List.of("my", "prefix", "removeprefix", "removejoin") : List.of("my", "prefix");
                }
                return args.length == 2 && args[0].toLowerCase(Locale.ROOT).startsWith("remove") ? null : List.of();
            }
        });
    }

    /**
     * rank — название на языке сервера (чат), rank_own — на языке самого игрока, rank_id, rank_stars, prefix — свой префикс, rank_prefix — свой префикс
     * или название. %rel_ibeco_rank% — на языке того, кто смотрит (TAB, над головой).
     * rank — the name in the server language (chat), rank_own — in the player's own, rank_id, rank_stars, prefix — the own prefix, rank_prefix — the own
     * prefix or the name. %rel_ibeco_rank% — in the viewer's language (TAB, above the head).
     */
    @Override
    public String placeholder(OfflinePlayer who, String params) {
        if (who == null || !(params.equals("rank") || params.equals("prefix") || Set.of("rank_own", "rank_id", "rank_stars", "rank_prefix").contains(params))) {
            return null;
        }
        Player player = who.getPlayer();
        Rank rank = this.of(player);
        if (rank == null && !params.contains("prefix")) {
            return "";
        }
        return switch (params) {
            case "rank" -> this.nameOf(rank, this.plugin.lang().serverLanguage());
            case "rank_own" -> this.nameOf(rank, this.plugin.lang().languageOf(player));
            case "rank_id" -> rank.id();
            case "rank_stars" -> Text.color(stars(rank.color(), rank.index(), this.ranks.size()));
            default -> {
                String own = player == null ? "" : this.prefixOf(player);
                yield !own.isEmpty() || params.equals("prefix") ? own : rank == null ? "" : this.nameOf(rank, this.plugin.lang().serverLanguage());
            }
        };
    }

    /** %rel_ibeco_rank%, %rel_ibeco_rank_prefix%: на языке смотрящего. / In the viewer's language. */
    public String relational(Player viewer, Player target, String params) {
        Rank rank = this.of(target);
        String own = params.equals("rank_prefix") ? this.prefixOf(target) : "";
        return !own.isEmpty() ? own : rank == null ? "" : this.nameOf(rank, this.plugin.lang().languageOf(viewer));
    }

    private String prefixOf(Player player) {
        String text = this.own.getOrDefault(player.getUniqueId(), Map.of()).get("prefix");
        return text == null || !this.has(player, "own-prefix") ? "" : Text.color(this.config.getString("prefix.format", "%prefix%").replace("%prefix%", text));
    }

    static Predicate<Rank> flag(String flag) {
        return rank -> rank.flags().contains(flag);
    }
}

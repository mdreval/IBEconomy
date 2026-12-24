package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * 1.4.5: бустеры заработка — «×2 на 30 минут» для себя или на весь сервер, за обычные деньги или донат-валюту.
 * Множат деньги с мобов и руды, /sell и профессий (applies-to).
 * 1.4.5: earning boosters — "×2 for 30 minutes" for yourself or the whole server, for normal money or donation currency.
 * They multiply mob/ore money, /sell and jobs (applies-to).
 */
public final class Boosters extends Feature {

    record Kind(String id, String name, double multiplier, long minutes, BigDecimal price, String currency, boolean global,
                Material icon, String permission) {
    }

    private final Map<String, Kind> kinds = new LinkedHashMap<>();
    /** Личные: uuid → [множитель, до]. / Personal: uuid → [multiplier, until]. */
    private final Map<UUID, double[]> personal = new ConcurrentHashMap<>();
    private volatile double[] global = {1, 0};
    private volatile String globalBy = "";

    public Boosters(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.personal.remove(uuid);
        if (Bukkit.getPlayer(uuid) != null) {
            this.personal(uuid);
        }
    }

    @Override
    protected String path() {
        return "boosters";
    }

    @Override
    protected void reloaded() {
        this.kinds.clear();
        ConfigurationSection list = this.config.getConfigurationSection("list");
        if (list != null) {
            for (String id : list.getKeys(false)) {
                ConfigurationSection one = list.getConfigurationSection(id);
                if (one == null || !one.getBoolean("enabled", true)) {
                    continue;
                }
                BigDecimal price = Money.parse(one.getString("price", "0"));
                this.kinds.put(id.toLowerCase(Locale.ROOT), new Kind(id.toLowerCase(Locale.ROOT), one.getString("name", "&ax" + one.getDouble("multiplier", 2)),
                        Math.max(1, one.getDouble("multiplier", 2)), Math.max(1, one.getLong("minutes", 30)),
                        price == null ? BigDecimal.ZERO : price, one.getString("currency", ""), one.getBoolean("global", false),
                        Menu.material(one.getString("icon", ""), Material.EXPERIENCE_BOTTLE), one.getString("permission", "")));
            }
        }
        File file = this.plugin.file("boosters.yml");
        if (this.network() != null) {
            if (this.net == null) {
                this.net = this.<String[]>shared("booster", row -> row[0], (id, text) -> new String[] {text}, () -> {
                }).listen((id, old, now, remote) -> {
                    String[] parts = (now == null ? "1;0;" : now[0]).split(";", 3);
                    this.global = new double[] {Double.parseDouble(parts[0]), Double.parseDouble(parts[1])};
                    this.globalBy = parts[2];
                });
                this.joinNetwork(null, null, this.net);
            }
            return;
        }
        if (file.isFile()) {
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
            this.global = new double[] {yaml.getDouble("global.multiplier", 1), yaml.getDouble("global.until", 0)};
            this.globalBy = yaml.getString("global.by", "");
        }
    }

    /** 1.5.2: общий бустер действует на всех серверах сети. / The global booster works on every server of the network. */
    private com.igrobar.ibeconomy.network.SharedMap<String[]> net;

    private void saveGlobal() {
        if (this.net != null) {
            String value = this.global[0] + ";" + this.global[1] + ";" + this.globalBy;
            this.plugin.tasks().async(() -> this.net.change("global", () -> new String[1], row -> {
                row[0] = value;
                return true;
            }));
            return;
        }
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("global.multiplier", this.global[0]);
        yaml.set("global.until", this.global[1]);
        yaml.set("global.by", this.globalBy);
        try {
            yaml.save(this.plugin.file("boosters.yml"));
        } catch (Exception exception) {
            this.plugin.getLogger().warning("boosters.yml: " + exception.getMessage());
        }
    }

    public Map<String, Kind> kinds() {
        return this.kinds;
    }

    // ------------------------------------------------------------------ multipliers

    /** Действует ли на это (earnings, sell, jobs). / Whether it applies to this. */
    private boolean appliesTo(String target) {
        List<String> list = this.config.getStringList("applies-to");
        return list.isEmpty() || list.stream().anyMatch(entry -> entry.equalsIgnoreCase(target));
    }

    /** Личный × общий множитель. / Personal × global multiplier. */
    public double multiplier(UUID uuid, String target) {
        if (!this.appliesTo(target)) {
            return 1;
        }
        double result = this.plugin.extras().clanSystem().boost(uuid); // 1.5.3: усилитель клана работает и без /booster / works without /booster too
        if (!this.enabled) {
            return result;
        }
        long now = System.currentTimeMillis();
        double[] own = uuid == null ? null : this.personal.get(uuid);
        if (own != null && own[1] > now) {
            result *= own[0];
        }
        if (this.global[1] > now) {
            result = this.config.getBoolean("stack", true) ? result * this.global[0] : Math.max(result, this.global[0]);
        }
        return result;
    }

    private double[] personal(UUID uuid) {
        double[] cached = this.personal.get(uuid);
        if (cached != null) {
            return cached;
        }
        String raw = this.data(uuid, "booster");
        double[] state = {1, 0};
        if (raw != null && raw.contains(";")) {
            String[] parts = raw.split(";");
            try {
                state = new double[] {Double.parseDouble(parts[0]), Double.parseDouble(parts[1])};
            } catch (NumberFormatException ignored) {
                // битые данные / broken data
            }
        }
        this.personal.put(uuid, state);
        return state;
    }

    @Override
    public void join(Player player) {
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            this.personal.remove(uuid);
            double[] own = this.personal(uuid);
            long now = System.currentTimeMillis();
            if (own[1] > now) {
                this.send(player, "booster-active", "%multiplier%", format(own[0]), "%time%", duration((long) own[1] - now));
            }
            if (this.global[1] > now) {
                this.send(player, "booster-global-active", "%multiplier%", format(this.global[0]), "%time%", duration((long) this.global[1] - now),
                        "%player%", this.globalBy);
            }
        });
    }

    static String format(double value) {
        return value == Math.floor(value) ? String.valueOf((long) value) : String.valueOf(Math.round(value * 100) / 100.0);
    }

    // ------------------------------------------------------------------ buying

    /** Купить бустер (в фоне). / Buy a booster (background). */
    void buy(Player player, Kind kind) {
        if (!kind.permission().isBlank() && !player.hasPermission(kind.permission())) {
            this.send(player, "no-permission");
            return;
        }
        Currency currency = this.currency(kind.currency().isBlank() ? null : kind.currency());
        String group = currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            synchronized (this) {
                long now = System.currentTimeMillis();
                double[] current = kind.global() ? this.global : this.personal(uuid);
                boolean active = current[1] > now;
                if (active && current[0] > kind.multiplier()) {
                    this.send(player, "booster-stronger", "%multiplier%", format(current[0]), "%time%", duration((long) current[1] - now));
                    return;
                }
                BigDecimal price = currency.scale(kind.price());
                if (price.signum() > 0 && !this.accounts().withdraw(uuid, currency, group, price, TxType.BOOSTER, "booster", null,
                        "booster " + kind.id()).success()) {
                    this.send(player, "booster-no-money", "%price%", currency.format(price));
                    return;
                }
                if (price.signum() > 0 && this.config.getBoolean("to-treasury", true)) {
                    this.treasury().collect("booster", currency, group, price, kind.id());
                }
                long add = kind.minutes() * 60_000L;
                // тот же множитель — время складывается, больший — заменяет / same multiplier adds time, a bigger one replaces
                long until = active && current[0] == kind.multiplier() ? (long) current[1] + add : now + add;
                double[] state = {kind.multiplier(), until};
                if (kind.global()) {
                    if (this.net != null) {
                        // в эту же секунду такой же бустер могли купить на другом сервере — время сложится
                        // the same booster could be bought on another server this very second — the time adds up
                        this.net.change("global", () -> new String[] {"1;0;"}, row -> {
                            String[] parts = row[0].split(";", 3);
                            double have = Double.parseDouble(parts[0]);
                            double end = Double.parseDouble(parts[1]);
                            row[0] = kind.multiplier() + ";" + (end > now && have == kind.multiplier() ? end + add : (double) (now + add)) + ";" + player.getName();
                            return true;
                        });
                    } else {
                        this.global = state;
                        this.globalBy = player.getName();
                        this.saveGlobal();
                    }
                    String name = Text.color(this.name(kind, null));
                    this.sayMap(null, "booster-global-started", "%player%", player.getName(), "%booster%", name,
                            "%multiplier%", format(kind.multiplier()), "%time%", duration((long) this.global[1] - now));
                } else {
                    this.personal.put(uuid, state);
                    this.data(uuid, "booster", state[0] + ";" + until);
                    this.send(player, "booster-bought", "%booster%", Text.color(this.name(kind, player)),
                            "%multiplier%", format(kind.multiplier()), "%time%", duration(until - now), "%price%", currency.format(price));
                }
            }
        });
    }

    String name(Kind kind, CommandSender viewer) {
        String language = viewer == null ? this.plugin.lang().serverLanguage() : this.plugin.lang().languageOf(viewer);
        return Traders.translate(kind.name(), key -> this.plugin.lang().raw(language, key));
    }

    /** Меню бустеров. / The boosters menu. */
    public void open(Player player) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        int rows = Math.max(3, Math.min(6, (this.kinds.size() + 8) / 9 + 2));
        Menu menu = new Menu(rows, this.plugin.lang().get(player, "booster-menu-title"));
        long now = System.currentTimeMillis();
        double[] own = this.personal.getOrDefault(player.getUniqueId(), new double[] {1, 0});
        List<String> info = new ArrayList<>();
        info.add(own[1] > now ? this.plugin.lang().get(player, "booster-info-own", "%multiplier%", format(own[0]), "%time%", duration((long) own[1] - now))
                : this.plugin.lang().get(player, "booster-info-none"));
        if (this.global[1] > now) {
            info.add(this.plugin.lang().get(player, "booster-info-global", "%multiplier%", format(this.global[0]),
                    "%time%", duration((long) this.global[1] - now), "%player%", this.globalBy));
        }
        menu.set(4, Menu.item(Material.CLOCK, this.plugin.lang().get(player, "booster-info-title"), info), null);
        int slot = 10;
        for (Kind kind : this.kinds.values()) {
            if (slot % 9 == 8) {
                slot += 2;
            }
            if (slot >= rows * 9 - 9) {
                break;
            }
            Currency currency = this.currency(kind.currency().isBlank() ? null : kind.currency());
            List<String> lore = new ArrayList<>();
            lore.add(this.plugin.lang().get(player, "booster-lore-multiplier", "%multiplier%", format(kind.multiplier())));
            lore.add(this.plugin.lang().get(player, "booster-lore-time", "%time%", Look.time(this.plugin, player, kind.minutes() * 60_000L)));
            lore.add(this.plugin.lang().get(player, kind.global() ? "booster-lore-global" : "booster-lore-personal"));
            lore.add(this.plugin.lang().get(player, "booster-lore-applies", "%list%", String.join(", ", this.config.getStringList("applies-to").stream().map(type -> { String text = this.plugin.lang().get(player, "booster-type-" + type.toLowerCase(java.util.Locale.ROOT)); return text.startsWith("booster-type-") ? type : text; }).toList())));
            lore.add("");
            lore.add(this.plugin.lang().get(player, "booster-lore-price", "%price%", currency.format(currency.scale(kind.price()))));
            lore.add(this.plugin.lang().get(player, "booster-lore-click"));
            menu.set(slot, Menu.item(kind.icon(), Text.color(this.name(kind, player)), lore),
                    click -> {
                        click.player().closeInventory();
                        this.buy(click.player(), kind);
                    });
            slot++;
        }
        menu.open(player);
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        Boosters self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("booster"), this.commandAliases(List.of("boosters", "boost")), "ibeconomy.booster") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String sub = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
                if (sub.equals("give") || sub.equals("clear")) {
                    if (!sender.hasPermission("ibeconomy.booster.admin")) {
                        this.send(sender, "no-permission");
                        return;
                    }
                    if (args.length < 2) {
                        this.send(sender, "booster-usage-admin", "%label%", label);
                        return;
                    }
                    OfflinePlayer target = Bukkit.getOfflinePlayer(self.plugin.service().named(args[1]).uuid());
                    UUID uuid = target.getUniqueId();
                    if (sub.equals("clear")) {
                        self.personal.put(uuid, new double[] {1, 0});
                        this.async(() -> self.data(uuid, "booster", "1;0"));
                        this.send(sender, "booster-cleared", "%player%", args[1]);
                        return;
                    }
                    Kind kind = args.length >= 3 ? self.kinds.get(args[2].toLowerCase(Locale.ROOT)) : null;
                    if (kind == null) {
                        this.send(sender, "booster-unknown", "%name%", args.length >= 3 ? args[2] : "", "%list%", String.join(", ", self.kinds.keySet()));
                        return;
                    }
                    long minutes = args.length >= 4 ? number(args[3], kind.minutes()) : kind.minutes();
                    long until = System.currentTimeMillis() + minutes * 60_000L;
                    if (kind.global()) {
                        self.global = new double[] {kind.multiplier(), until};
                        self.globalBy = sender.getName();
                        self.saveGlobal();
                    } else {
                        self.personal.put(uuid, new double[] {kind.multiplier(), until});
                        this.async(() -> self.data(uuid, "booster", kind.multiplier() + ";" + until));
                        self.tell(uuid, "booster-given", "%multiplier%", format(kind.multiplier()), "%time%", duration(minutes * 60_000L));
                    }
                    this.send(sender, "booster-gave", "%player%", args[1], "%multiplier%", format(kind.multiplier()), "%time%", duration(minutes * 60_000L));
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (sub.equals("buy") && args.length >= 2) {
                    Kind kind = self.kinds.get(args[1].toLowerCase(Locale.ROOT));
                    if (kind == null) {
                        this.send(sender, "booster-unknown", "%name%", args[1], "%list%", String.join(", ", self.kinds.keySet()));
                        return;
                    }
                    self.buy(player, kind);
                    return;
                }
                this.plugin.tasks().player(player, () -> self.open(player));
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return sender.hasPermission("ibeconomy.booster.admin") ? List.of("buy", "give", "clear") : List.of("buy");
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("buy")) {
                    return new ArrayList<>(self.kinds.keySet());
                }
                if (args.length == 2) {
                    return players();
                }
                if (args.length == 3 && args[0].equalsIgnoreCase("give")) {
                    return new ArrayList<>(self.kinds.keySet());
                }
                return List.of();
            }
        });
    }

    /** %ibeco_booster%, %ibeco_booster_left%, %ibeco_booster_global%, %ibeco_booster_global_left%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("booster")) {
            return null;
        }
        long now = System.currentTimeMillis();
        return switch (params) {
            case "booster" -> {
                if (player == null) {
                    yield "";
                }
                double[] own = this.personal.getOrDefault(player.getUniqueId(), new double[] {1, 0});
                yield own[1] > now ? "x" + format(own[0]) : "";
            }
            case "booster_left" -> {
                if (player == null) {
                    yield "";
                }
                double[] own = this.personal.getOrDefault(player.getUniqueId(), new double[] {1, 0});
                yield own[1] > now ? duration((long) own[1] - now) : "";
            }
            case "booster_global" -> this.global[1] > now ? "x" + format(this.global[0]) : "";
            case "booster_global_left" -> this.global[1] > now ? duration((long) this.global[1] - now) : "";
            case "booster_total" -> "x" + format(this.multiplier(player == null ? null : player.getUniqueId(), "earnings"));
            default -> null;
        };
    }
}

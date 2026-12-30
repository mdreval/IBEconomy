package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * 1.5.4: стикеры (game/stickers.yml): слово после ника. Игрок покупает набор и ставит из него любой стикер; редкость — это цвет.
 * %ibeco_sticker% — в чат и TAB.
 * 1.5.4: stickers (game/stickers.yml): a word after the nick. A player buys a pack and puts on any sticker of it; the rarity is its colour.
 * %ibeco_sticker% — for the chat and TAB.
 */
public final class Stickers extends Feature implements Listener {
    private static final String FILE = "stickers.yml";

    /** Свой стикер, переехавший из строк редкости: номер у игроков прежний. / An own sticker moved from the lines of a rarity: the players' id stays. */
    static final String OLD = "old-";

    static String key(String text) {
        return text.startsWith("{t:") ? text.substring(3, text.length() - 1) : Integer.toHexString(text.hashCode());
    }

    private record Sticker(String id, String text, String color) {
    }

    private record Pack(String id, String name, String color, Material icon, BigDecimal price, String currency, Map<String, Sticker> stickers) {
    }

    private final Map<String, Pack> packs = new LinkedHashMap<>();
    /** Что стоит и какие наборы куплены. / What is on and which packs are bought. */
    private final Map<UUID, String> worn = new ConcurrentHashMap<>();
    private final Map<UUID, Set<String>> bought = new ConcurrentHashMap<>();

    public Stickers(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "stickers";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void forget(UUID uuid) {
        this.worn.remove(uuid);
        this.bought.remove(uuid);
        this.plugin.tasks().async(() -> this.load(uuid));
    }

    @Override
    protected void reloaded() {
        this.packs.clear();
        ConfigurationSection list = this.config.getConfigurationSection("packs");
        if (list == null) {
            return;
        }
        for (String id : list.getKeys(false)) {
            ConfigurationSection one = list.getConfigurationSection(id);
            if (one == null || !one.getBoolean("enabled", true)) {
                continue;
            }
            ConfigurationSection stickers = one.getConfigurationSection("stickers");
            Map<String, Sticker> map = new LinkedHashMap<>();
            for (String rarity : stickers == null ? Set.<String>of() : stickers.getKeys(false)) {
                String color = this.config.getString("rarities." + rarity, "&7");
                for (String text : stickers.getStringList(rarity)) {
                    // номер стикера — его текст: переставили строки, а выбор игрока не сбился / the id is the text itself: reordering keeps choices
                    String key = key(text);
                    map.put(key, new Sticker(key, text, color));
                }
            }
            ConfigurationSection own = one.getConfigurationSection("own"); // 1.6.0: свои стикеры со своим цветом / own stickers with an own colour
            for (String key : own == null ? Set.<String>of() : own.getKeys(false)) {
                String text = own.getString(key + ".name", "");
                if (!text.isBlank() && own.getBoolean(key + ".enabled", true)) {
                    String mark = key.startsWith(OLD) ? key.substring(OLD.length()) : key;
                    map.put(mark, new Sticker(mark, text, own.getString(key + ".color", "&f")));
                }
            }
            if (map.isEmpty()) {
                continue; // 1.6.0: в новом наборе ещё нет стикеров / a new pack has no stickers yet
            }
            String key = id.toLowerCase(Locale.ROOT);
            this.packs.put(key, new Pack(key, one.getString("name", id), one.getString("color", "&f"), Menu.material(one.getString("icon"), Material.NAME_TAG),
                    Goods.money(one.getString("price")), one.getString("currency", "rubies"), map));
        }
    }

    // ------------------------------------------------------------------ data

    private void load(UUID uuid) {
        String worn = this.data(uuid, "sticker");
        String packs = this.data(uuid, "sticker_packs");
        Set<String> set = ConcurrentHashMap.newKeySet();
        if (packs != null && !packs.isBlank()) {
            set.addAll(List.of(packs.split(",")));
        }
        this.bought.put(uuid, set);
        if (worn != null && !worn.isBlank()) {
            this.worn.put(uuid, worn);
        } else {
            this.worn.remove(uuid);
        }
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().async(() -> this.load(player.getUniqueId()));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.worn.remove(event.getPlayer().getUniqueId());
        this.bought.remove(event.getPlayer().getUniqueId());
    }

    private Sticker sticker(String ref) {
        int cut = ref == null ? -1 : ref.indexOf(':');
        Pack pack = cut < 0 ? null : this.packs.get(ref.substring(0, cut));
        return pack == null ? null : pack.stickers().get(ref.substring(cut + 1));
    }

    private boolean owns(Player player, Pack pack) {
        return pack.price().signum() <= 0 || this.bought.getOrDefault(player.getUniqueId(), Set.of()).contains(pack.id()) || this.plugin.extras().ranks().has(player, "free-stickers");
    }

    private void wear(Player player, String ref) {
        UUID uuid = player.getUniqueId();
        if (ref == null) {
            this.worn.remove(uuid);
        } else {
            this.worn.put(uuid, ref);
            UsageStats.touch("Stickers");
        }
        this.plugin.tasks().async(() -> this.data(uuid, "sticker", ref == null ? "" : ref));
        if (ref == null) {
            this.send(player, "st-removed");
        } else {
            this.send(player, "st-set", "%sticker%", this.shown(this.sticker(ref), this.plugin.lang().languageOf(player)));
        }
        CustomMenus.playSound(player, "UI_BUTTON_CLICK");
    }

    private String shown(Sticker sticker, String language) {
        return Text.color(Traders.translate(sticker.color() + sticker.text(), key -> this.plugin.lang().raw(language, key)));
    }

    // ------------------------------------------------------------------ menus

    public void open(Player player) {
        if (this.closed(player)) {
            return;
        }
        int rows = Math.min(6, (this.packs.size() + 6) / 7 + 3);
        Menu menu = new Menu(rows, this.plugin.lang().get(player, "st-title"));
        int index = 0;
        for (Pack pack : this.packs.values()) {
            int slot = 9 + index / 7 * 9 + 1 + index % 7;
            index++;
            if (slot >= rows * 9 - 9) {
                break;
            }
            boolean own = this.owns(player, pack);
            Look look = new Look(this.plugin, player).gap().text("st-pack-count", "%count%", String.valueOf(pack.stickers().size())).gap();
            // три примера: простой, редкий и самый редкий / three samples: common, rare and the rarest
            List<Sticker> all = new ArrayList<>(pack.stickers().values());
            String language = this.plugin.lang().languageOf(player);
            for (int at : new int[] {0, all.size() / 2, all.size() - 1}) {
                look.raw("&8• &f" + player.getName() + " " + this.shown(all.get(at), language));
            }
            Currency currency = this.currency(pack.currency());
            look.gap();
            if (own) {
                look.text("st-owned").click("st-click-choose");
            } else {
                look.price("look-price", currency, pack.price()).balance(currency, this.group(player.getUniqueId()), pack.price()).click("st-click-pack");
            }
            org.bukkit.inventory.ItemStack icon = look.on(pack.icon(), pack.color() + "&l" + Look.text(this.plugin, player, pack.name()));
            menu.set(slot, own && pack.price().signum() > 0 ? Menu.glow(icon) : icon, click -> {
                if (click.right() && !this.owns(click.player(), pack)) {
                    this.buy(click.player(), pack);
                    this.open(click.player());
                } else {
                    this.pack(click.player(), pack);
                }
            });
        }
        int bottom = rows * 9 - 9;
        Sticker now = this.sticker(this.worn.get(player.getUniqueId()));
        Look mine = new Look(this.plugin, player).gap();
        mine.raw("&f" + player.getName() + " " + (now == null ? this.plugin.lang().get(player, "rk-none") : this.shown(now, this.plugin.lang().languageOf(player))));
        if (now != null) {
            mine.click("st-click-remove");
        }
        menu.set(bottom + 4, mine.on(now == null ? Material.GRAY_DYE : Material.BARRIER, this.plugin.lang().get(player, "st-now")), now == null ? null : click -> {
            this.wear(click.player(), null);
            this.open(click.player());
        });
        menu.set(bottom + 5, new Look(this.plugin, player).gap().text("st-help").on(Material.BOOK, this.plugin.lang().get(player, "st-help-title")), null);
        menu.open(player);
    }

    private void pack(Player player, Pack pack) {
        this.pack(player, pack, 0);
    }

    private void pack(Player player, Pack pack, int page) {
        int pages = Math.max(1, (pack.stickers().size() + 44) / 45);
        int at = Math.max(0, Math.min(pages - 1, page));
        int rows = Math.max(3, Math.min(6, (pack.stickers().size() + 8) / 9 + 1));
        Menu menu = new Menu(rows, Menu.fit("§8" + Text.strip(this.plugin.lang().get(player, "st-title")) + " » " + Text.strip(Look.text(this.plugin, player, pack.name()))));
        boolean own = this.owns(player, pack);
        String language = this.plugin.lang().languageOf(player);
        String now = this.worn.get(player.getUniqueId());
        int slot = 0;
        for (Sticker sticker : pack.stickers().values().stream().skip(at * 45L).toList()) {
            if (slot >= rows * 9 - 9) {
                break;
            }
            String ref = pack.id() + ":" + sticker.id();
            Look look = new Look(this.plugin, player).gap().text("st-looks").raw("&f" + player.getName() + " " + this.shown(sticker, language));
            look.click(ref.equals(now) ? "rk-chosen" : own ? "st-click-set" : "st-need-pack");
            org.bukkit.inventory.ItemStack icon = look.on(dye(sticker.color()), this.shown(sticker, language));
            menu.set(slot++, ref.equals(now) ? Menu.glow(icon) : icon, click -> {
                if (this.owns(click.player(), pack)) {
                    this.wear(click.player(), ref);
                } else {
                    this.send(click.player(), "st-buy-first", "%pack%", pack.color() + Look.text(this.plugin, click.player(), pack.name()));
                }
                this.pack(click.player(), pack, at);
            });
        }
        if (pages > 1) {
            Paging.buttons(this.plugin, player, menu, at, pages, next -> this.pack(player, pack, next));
        }
        int bottom = rows * 9 - 9;
        menu.set(bottom, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.open(click.player()));
        if (!own) {
            Currency currency = this.currency(pack.currency());
            menu.set(bottom + 8, new Look(this.plugin, player).gap().text("st-buy-lore").gap().price("look-price", currency, pack.price())
                    .balance(currency, this.group(player.getUniqueId()), pack.price()).click("look-buy").on(Material.DIAMOND, this.plugin.lang().get(player, "st-buy")), click -> {
                        this.buy(click.player(), pack);
                        this.pack(click.player(), pack);
                    });
        }
        menu.open(player);
    }

    /** Краска цвета. / A dye of the colour. */
    static Material dye(String color) {
        String code = color.length() > 1 && color.charAt(1) != '#' ? color.substring(0, 2).toLowerCase(Locale.ROOT) : color;
        return switch (code) {
            case "&f" -> Material.WHITE_DYE;
            case "&8" -> Material.GRAY_DYE;
            case "&0" -> Material.BLACK_DYE;
            case "&c" -> Material.RED_DYE;
            case "&4" -> Material.NETHER_WART;
            case "&6" -> Material.ORANGE_DYE;
            case "&e" -> Material.YELLOW_DYE;
            case "&a" -> Material.LIME_DYE;
            case "&2" -> Material.GREEN_DYE;
            case "&b" -> Material.LIGHT_BLUE_DYE;
            case "&3" -> Material.CYAN_DYE;
            case "&9" -> Material.LAPIS_LAZULI;
            case "&1" -> Material.BLUE_DYE;
            case "&d" -> Material.PINK_DYE;
            case "&5" -> Material.PURPLE_DYE;
            case "&7" -> Material.LIGHT_GRAY_DYE;
            default -> color.startsWith("&#") ? Material.NAME_TAG : Material.LIGHT_GRAY_DYE;
        };
    }

    private void buy(Player player, Pack pack) {
        if (this.blocked(player) || this.closed(player) || this.owns(player, pack)) {
            return;
        }
        UUID uuid = player.getUniqueId();
        Set<String> mine = this.bought.get(uuid);
        if (mine == null) {
            return; // ещё грузится / still loading
        }
        Currency currency = this.currency(pack.currency());
        String group = currency.storageGroup(this.group(uuid));
        BigDecimal price = currency.scale(pack.price());
        if (!this.accounts().withdraw(uuid, currency, group, price, TxType.STICKER, "stickers", null, "sticker pack " + pack.id()).success()) {
            Look.poor(this.plugin, player, currency, price, this.group(uuid));
            return;
        }
        mine.add(pack.id());
        String value = String.join(",", mine);
        this.plugin.tasks().async(() -> {
            this.data(uuid, "sticker_packs", value);
            this.treasury().collect("shop", currency, group, price, "stickers " + pack.id());
        });
        this.send(player, "st-bought", "%pack%", pack.color() + Look.text(this.plugin, player, pack.name()), "%price%", currency.format(price));
        CustomMenus.playSound(player, "ENTITY_PLAYER_LEVELUP");
    }

    // ------------------------------------------------------------------ commands, placeholders

    @Override
    public List<BaseCommand> commands() {
        Stickers self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("stickers"), this.commandAliases(List.of("sticker")), "ibeconomy.stickers") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length >= 2 && args[0].equalsIgnoreCase("give") && sender.hasPermission("ibeconomy.stickers.admin")) {
                    // /stickers give <игрок> <набор|all> — для кейсов и доната / for cases and donations
                    String wanted = args.length >= 3 ? args[2].toLowerCase(Locale.ROOT) : "all";
                    if (!wanted.equals("all") && !self.packs.containsKey(wanted)) {
                        this.send(sender, "st-unknown", "%name%", wanted, "%list%", String.join(", ", self.packs.keySet()));
                        return;
                    }
                    this.async(() -> {
                        var target = this.plugin.service().find(args[1]);
                        if (target == null) {
                            this.send(sender, "player-not-found", "%player%", args[1]);
                            return;
                        }
                        String old = self.data(target.uuid(), "sticker_packs");
                        Set<String> set = new java.util.LinkedHashSet<>(old == null || old.isBlank() ? List.of() : List.of(old.split(",")));
                        set.addAll(wanted.equals("all") ? self.packs.keySet() : Set.of(wanted));
                        self.data(target.uuid(), "sticker_packs", String.join(",", set));
                        if (Bukkit.getPlayer(target.uuid()) != null) {
                            self.load(target.uuid());
                        }
                        this.send(sender, "st-given", "%player%", args[1], "%pack%", wanted);
                    });
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                } else if (args.length > 0 && args[0].equalsIgnoreCase("off")) {
                    self.wear(player, null);
                } else {
                    self.open(player);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                boolean admin = sender.hasPermission("ibeconomy.stickers.admin");
                if (args.length == 1) {
                    return admin ? List.of("off", "give") : List.of("off");
                }
                if (admin && args.length == 3) {
                    List<String> ids = new ArrayList<>(self.packs.keySet());
                    ids.add("all");
                    return ids;
                }
                return admin && args.length == 2 ? null : List.of();
            }
        });
    }

    /**
     * sticker — с пробелом перед ним, на языке сервера; sticker_own — на языке самого игрока; sticker_raw — без оформления format.
     * %rel_ibeco_sticker% — на языке смотрящего. / sticker — with a space before it, in the server language; sticker_own — in the player's own;
     * sticker_raw — without the format. %rel_ibeco_sticker% — in the viewer's language.
     */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !Set.of("sticker", "sticker_own", "sticker_raw").contains(params)) {
            return null;
        }
        String language = params.equals("sticker_own") && player.getPlayer() != null ? this.plugin.lang().languageOf(player.getPlayer()) : this.plugin.lang().serverLanguage();
        return this.text(player.getUniqueId(), language, params.equals("sticker_raw"));
    }

    public String text(UUID uuid, String language, boolean raw) {
        Sticker sticker = this.enabled ? this.sticker(this.worn.get(uuid)) : null;
        if (sticker == null) {
            return "";
        }
        String text = this.shown(sticker, language);
        return raw ? text : Text.color(this.config.getString("format", " %sticker%")).replace("%sticker%", text);
    }
}

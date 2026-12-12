package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.feature.ConfirmMenu;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;

/**
 * Магазин за донат-валюту: меню из shop.yml, покупка выполняет консольные команды (префикс, ключ, набор).
 * У каждой карты может быть свой магазин (shops.&lt;карта&gt;), shops.default — для карт без своего, shops.hub — только
 * привилегии. Магазин карты можно открыть и из хаба (кнопка shop:virus): деньги списываются на той карте, а товар с
 * доставкой «на карту» ждёт, пока игрок туда зайдёт.
 * Donation shop: a menu from shop.yml, a purchase runs console commands (prefix, key, kit). Every map can have its own
 * shop (shops.&lt;map&gt;), shops.default serves maps without one, shops.hub sells privileges only. A map's shop can be
 * opened from the hub (a shop:virus button): the money is taken on that map, and goods delivered "to the map" wait
 * until the player enters it.
 */
public final class DonationShop extends Feature implements Listener {
    private YamlConfiguration shop = new YamlConfiguration();

    record Offer(String id, int slot, Material icon, String name, List<String> lore, BigDecimal price, String currency, List<String> commands,
                 String permission, boolean once, boolean onMap) {
    }

    /** Магазин карты: ключ раздела (или "" — старый файл без shops), сам раздел, карта. / A map's shop. */
    record Shop(String key, ConfigurationSection section, String group) {
        boolean legacy() {
            return this.key.isEmpty();
        }
    }

    private static final String PENDING = "shop_pending";

    public DonationShop(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "donation-shop";
    }

    @Override
    protected void reloaded() {
        File file = new File(this.plugin.getDataFolder(), "shop.yml");
        // старый shop.yml (до 1.3.4) переводится в магазины по картам один раз / an old shop.yml becomes per-map shops once
        if (file.isFile()) {
            try (java.io.InputStream defaults = this.plugin.getResource("shop.yml")) {
                if (defaults != null && migrate(file, new String(defaults.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8))) {
                    this.plugin.getLogger().info("shop.yml was moved to per-map shops (shops.hub, shops.default); your items are in shops.default, "
                            + "the old file is saved as shop-old.yml");
                }
            } catch (Exception exception) {
                this.plugin.getLogger().warning("Could not update shop.yml: " + exception.getMessage());
            }
        }
        if (!this.enabled) {
            this.shop = new YamlConfiguration();
            return;
        }
        if (!file.exists() && this.plugin.getResource("shop.yml") != null) {
            this.plugin.saveResource("shop.yml", false);
        }
        this.shop = YamlConfiguration.loadConfiguration(file);
    }

    /**
     * Старый shop.yml (title/rows/items сверху) → новый: шапка и магазин хаба из шаблона, свои товары — в shops.default
     * (название карты в заголовке, выдача на карте). Старый файл сохраняется как shop-old.yml. false — переводить нечего.
     * An old shop.yml (title/rows/items at the top) → the new one: the header and the hub shop come from the template,
     * the admin's items go to shops.default (map name in the title, given on the map). The old file is kept as shop-old.yml.
     */
    public static boolean migrate(File file, String template) throws java.io.IOException {
        YamlConfiguration old = YamlConfiguration.loadConfiguration(file);
        ConfigurationSection items = old.getConfigurationSection("items");
        if (old.isConfigurationSection("shops") || items == null) {
            return false;
        }
        int start = template.indexOf("\n  default:\n");
        int itemsAt = start < 0 ? -1 : template.indexOf("    items:\n", start);
        int end = template.indexOf("\n  # ", itemsAt < 0 ? 0 : itemsAt);
        if (start < 0 || itemsAt < 0) {
            return false;
        }
        YamlConfiguration own = new YamlConfiguration();
        for (String id : items.getKeys(false)) {
            // стандартный VIP из старого файла теперь в магазине хаба / the stock VIP of the old file now lives in the hub shop
            if (id.equals("vip") && items.getStringList(id + ".commands").equals(List.of("lp user %player% parent addtemp vip 30d"))
                    && items.getInt(id + ".price") == 300 && items.getString(id + ".name", "").startsWith("&6VIP (30")) {
                continue;
            }
            own.set(id, items.get(id));
        }
        StringBuilder body = new StringBuilder();
        for (String line : own.saveToString().split("\n")) {
            if (!line.isBlank()) {
                body.append("      ").append(line).append('\n');
            }
        }
        String title = old.getString("title", "{t:shop-title}");
        if (title.equals("{t:shop-title}")) {
            title = "{t:shop-title-map}";
        } else if (!title.contains("%map%")) {
            title = title + " &8· %map%";
        }
        String head = "  default:\n    title: \"" + title.replace("\\", "\\\\").replace("\"", "\\\"") + "\"\n    rows: "
                + Math.max(1, Math.min(6, old.getInt("rows", 3))) + "\n    delivery: map\n    items:\n";
        String updated = template.substring(0, start + 1) + head + body + (end < 0 ? "" : template.substring(end + 1));
        java.nio.file.Files.copy(file.toPath(), new File(file.getParentFile(), "shop-old.yml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        java.nio.file.Files.writeString(file.toPath(), updated, java.nio.charset.StandardCharsets.UTF_8);
        return true;
    }

    // ------------------------------------------------------------------ which shop

    /** Закрыт ли магазин на этой карте без своего раздела (donation-shop.disabled-maps). / Closed here without own section. */
    boolean mapDisabled(String group) {
        return this.onMap(this.list("disabled-maps"), group);
    }

    /**
     * Магазин для карты: свой раздел shops.&lt;карта&gt;, иначе shops.default (если карта не в disabled-maps),
     * для старого файла без shops — общий список items. null — здесь магазина нет.
     * The shop for a map: its own shops.&lt;map&gt;, else shops.default (unless the map is in disabled-maps); an old file
     * without shops — the common items list. null — no shop here.
     */
    Shop shopFor(String group) {
        ConfigurationSection shops = this.shop.getConfigurationSection("shops");
        if (shops == null) {
            return this.mapDisabled(group) || this.shop.getConfigurationSection("items") == null ? null : new Shop("", this.shop, group);
        }
        for (String key : shops.getKeys(false)) {
            if (key.equalsIgnoreCase("default") || !shops.isConfigurationSection(key)) {
                continue;
            }
            String resolved = this.plugin.service().groups().resolve(key);
            if (key.equalsIgnoreCase(group) || (resolved != null && resolved.equalsIgnoreCase(group))) {
                return new Shop(key, shops.getConfigurationSection(key), group);
            }
        }
        ConfigurationSection fallback = shops.getConfigurationSection("default");
        return fallback == null || this.mapDisabled(group) ? null : new Shop("default", fallback, group);
    }

    /** Карты, где есть магазин (для подсказок Tab). / Maps that have a shop (for Tab hints). */
    public List<String> shopMaps() {
        List<String> maps = new ArrayList<>();
        for (String name : this.plugin.service().groups().names()) {
            String group = this.plugin.service().groups().resolve(name);
            // default — миры вне групп, не карта / default — worlds outside groups, not a map
            if ("default".equalsIgnoreCase(name) || "default".equalsIgnoreCase(group)) {
                continue;
            }
            if (this.shopFor(group == null ? name : group) != null) {
                maps.add(name.endsWith("_group") ? name.substring(0, name.length() - 6) : name);
            }
        }
        return maps;
    }

    List<Offer> offers(Shop shop) {
        List<Offer> offers = new ArrayList<>();
        ConfigurationSection items = shop.section().getConfigurationSection("items");
        if (items == null) {
            return offers;
        }
        // доставка: map — товар выдаётся на карте магазина, now — сразу (привилегии). Старый файл тоже map:
        // купил из хаба для survival — ключ ждёт на survival. / delivery: map — goods are given on the shop's map,
        // now — at once (privileges). An old file is map too: bought from the hub for survival — the key waits there.
        String delivery = shop.section().getString("delivery", "map");
        int next = 0;
        for (String id : items.getKeys(false)) {
            ConfigurationSection item = items.getConfigurationSection(id);
            if (item == null) {
                continue;
            }
            BigDecimal price = Money.parse(item.getString("price", "0"));
            boolean onMap = "map".equalsIgnoreCase(item.getString("delivery", delivery));
            offers.add(new Offer(id, item.getInt("slot", next), Menu.material(item.getString("icon"), Material.CHEST), item.getString("name", id),
                    item.getStringList("lore"), price == null ? BigDecimal.ZERO : price, item.getString("currency", ""), item.getStringList("commands"),
                    item.getString("permission", ""), item.getBoolean("once", false), onMap));
            next++;
        }
        return offers;
    }

    /** Все товары всех магазинов (для проверок). / Every offer of every shop (for checks). */
    List<Offer> offers() {
        ConfigurationSection shops = this.shop.getConfigurationSection("shops");
        if (shops == null) {
            return this.offers(new Shop("", this.shop, ""));
        }
        List<Offer> all = new ArrayList<>();
        for (String key : shops.getKeys(false)) {
            if (shops.isConfigurationSection(key)) {
                all.addAll(this.offers(new Shop(key, shops.getConfigurationSection(key), key)));
            }
        }
        return all;
    }

    @Override
    public List<BaseCommand> commands() {
        DonationShop donation = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("donateshop"), this.commandAliases(List.of("dshop")), "ibeconomy.shop") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                donation.open(player, args.length > 0 ? args[0] : null);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? donation.shopMaps() : List.of();
            }
        });
    }

    private static final java.util.regex.Pattern KEY_TOKEN = java.util.regex.Pattern.compile("\\{key:([A-Za-z0-9_-]+)}");

    /**
     * Текст на языке игрока: {t:ключ} — строка из lang, {key:шаблон} — название ключа от кейса.
     * Text in the player's language: {t:key} — a lang line, {key:template} — the case key name.
     */
    String localize(String text, Player player) {
        if (text == null) {
            return "";
        }
        String out = text;
        if (out.contains("{key:")) {
            Cases cases = this.plugin.extras() == null ? null : this.plugin.extras().cases();
            java.util.regex.Matcher matcher = KEY_TOKEN.matcher(out);
            StringBuilder built = new StringBuilder();
            while (matcher.find()) {
                String id = matcher.group(1);
                matcher.appendReplacement(built, java.util.regex.Matcher.quoteReplacement(cases == null ? id : cases.keyName(id, player)));
            }
            matcher.appendTail(built);
            out = built.toString();
        }
        String language = this.plugin.lang().languageOf(player);
        return Text.color(Traders.translate(out, key -> this.plugin.lang().raw(language, key)));
    }

    public void open(Player player) {
        this.open(player, null);
    }

    /**
     * Открыть магазин карты: map — карта кнопки/голограммы/команды, null — карта, где стоит игрок.
     * Open a map's shop: map — the map of the button/hologram/command, null — the map the player stands on.
     */
    public void open(Player player, String map) {
        String group;
        if (map != null && !map.isBlank()) {
            group = this.plugin.service().groups().resolve(map.trim());
            if (group == null) {
                this.send(player, "unknown-map", "%input%", map, "%maps%", String.join(", ", this.shopMaps()));
                return;
            }
        } else {
            group = this.plugin.service().groupOf(player.getUniqueId());
        }
        Shop shop = this.shopFor(group);
        if (shop == null) {
            this.send(player, "shop-not-here", "%map%", this.plugin.groupDisplayName(group, player));
            return;
        }
        String mapName = this.plugin.groupDisplayName(group, player);
        int rows = Math.max(1, Math.min(6, shop.section().getInt("rows", 3)));
        String title = shop.section().getString("title", "{t:shop-title-map}");
        // старый файл: «Донат-магазин» → «Донат-магазин · карта» / an old file: the title gets the map name too
        if (shop.legacy() && (title.equals("{t:shop-title}") || !title.contains("%map%"))) {
            title = title.equals("{t:shop-title}") ? "{t:shop-title-map}" : title + " &8· %map%";
        }
        Menu menu = new Menu(rows, this.localize(title, player).replace("%map%", Text.color(mapName)));
        for (Offer offer : this.offers(shop)) {
            Currency currency = this.currency(offer.currency().isBlank() ? null : offer.currency());
            List<String> lore = new ArrayList<>();
            for (String line : offer.lore()) {
                for (String part : this.localize(line.replace("%price%", currency.format(offer.price())).replace("%map%", mapName), player).split("\n", -1)) {
                    lore.add(part);
                }
            }
            menu.set(offer.slot(), Menu.item(offer.icon(), this.localize(offer.name(), player), lore), click -> this.buy(click.player(), shop, offer));
        }
        menu.open(player);
    }

    void buy(Player player, Shop shop, Offer offer) {
        if (!offer.permission().isBlank() && !player.hasPermission(offer.permission())) {
            this.send(player, "no-permission");
            return;
        }
        if (this.blocked(player)) {
            return;
        }
        Currency currency = this.currency(offer.currency().isBlank() ? null : offer.currency());
        String description = this.plugin.lang().get(player, "shop-confirm", "%item%", this.localize(offer.name(), player), "%price%", currency.format(offer.price()));
        player.closeInventory();
        ConfirmMenu.open(this.plugin, player, description, () -> this.plugin.tasks().async(() -> this.pay(player, shop, offer, currency)));
    }

    /** Ключ «куплено один раз»: в старом файле общий, в магазинах карт — свой у каждой карты. / The "bought once" key. */
    static String onceKey(Shop shop, Offer offer) {
        return shop.legacy() ? "shop:" + offer.id() : "shop:" + shop.group().toLowerCase(Locale.ROOT) + ":" + offer.id();
    }

    void pay(Player player, Shop shop, Offer offer, Currency currency) {
        String once = onceKey(shop, offer);
        if (offer.once() && this.data(player.getUniqueId(), once) != null) {
            this.send(player, "shop-once");
            return;
        }
        // деньги — на карте магазина (для общей валюты это всё равно один баланс) / money on the shop's map
        String group = currency.storageGroup(shop.group());
        if (!this.accounts().withdraw(player.getUniqueId(), currency, group, offer.price(), TxType.SHOP_BUY, player.getName(), null, "shop " + offer.id()).success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(player.getUniqueId(), currency, group)));
            return;
        }
        if (offer.once()) {
            this.data(player.getUniqueId(), once, String.valueOf(System.currentTimeMillis()));
        }
        this.treasury().collect("shop", currency, group, offer.price(), offer.id());
        String name = player.getName();
        String item = this.localize(offer.name(), player);
        this.send(player, "shop-bought", "%item%", item, "%price%", currency.format(offer.price()));
        this.plugin.audit(name + " bought " + offer.id() + " for " + offer.price().toPlainString() + " " + currency.id() + " (" + shop.group() + ")");
        String here = this.plugin.service().groupOf(player.getUniqueId());
        if (offer.onMap() && !shop.group().equalsIgnoreCase(here)) {
            // игрок не на карте магазина (купил из хаба) — товар ждёт его там / not on the shop's map — the goods wait there
            this.addPending(player.getUniqueId(), shop.group(), offer.name(), offer.commands());
            this.send(player, "shop-pending", "%item%", item, "%map%", this.plugin.groupDisplayName(shop.group(), player));
            return;
        }
        this.run(name, player.getUniqueId(), offer.commands());
    }

    private void run(String name, java.util.UUID uuid, List<String> commands) {
        this.plugin.tasks().global(() -> {
            for (String command : commands) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command.replace("%player%", name).replace("%uuid%", uuid.toString()));
            }
        });
    }

    // ------------------------------------------------------------------ waiting goods

    /**
     * Ожидающие товары: строки «карта TAB название TAB команда␟команда». Хранятся в базе, переживают перезапуск.
     * Waiting goods: lines "map TAB name TAB command␟command", kept in the database across restarts.
     */
    static String encode(String group, String name, List<String> commands) {
        return group + "\t" + name.replace("\t", " ").replace("\n", " ") + "\t" + String.join("\u001F", commands).replace("\n", " ");
    }

    static Map<String, List<String[]>> decode(String raw) {
        Map<String, List<String[]>> out = new LinkedHashMap<>();
        if (raw == null || raw.isBlank()) {
            return out;
        }
        for (String line : raw.split("\n")) {
            String[] parts = line.split("\t", 3);
            if (parts.length == 3) {
                out.computeIfAbsent(parts[0].toLowerCase(Locale.ROOT), key -> new ArrayList<>()).add(parts);
            }
        }
        return out;
    }

    private void addPending(java.util.UUID uuid, String group, String name, List<String> commands) {
        synchronized (this) {
            String raw = this.data(uuid, PENDING);
            String line = encode(group, name, commands);
            this.data(uuid, PENDING, raw == null || raw.isBlank() ? line : raw + "\n" + line);
        }
    }

    /** Выдать то, что ждёт игрока на карте, где он сейчас. / Give what waits for the player on the map they are on now. */
    private void deliver(Player player) {
        if (!this.enabled) {
            return;
        }
        java.util.UUID uuid = player.getUniqueId();
        String name = player.getName();
        String group = this.plugin.service().groupOf(uuid);
        this.plugin.tasks().async(() -> {
            List<String[]> ready;
            synchronized (this) {
                String raw = this.data(uuid, PENDING);
                if (raw == null || raw.isBlank()) {
                    return;
                }
                Map<String, List<String[]>> all = decode(raw);
                ready = all.remove(group.toLowerCase(Locale.ROOT));
                if (ready == null) {
                    return;
                }
                List<String> rest = new ArrayList<>();
                all.values().forEach(list -> list.forEach(parts -> rest.add(String.join("\t", parts))));
                this.data(uuid, PENDING, rest.isEmpty() ? "" : String.join("\n", rest));
            }
            for (String[] parts : ready) {
                this.run(name, uuid, List.of(parts[2].split("\u001F")));
                this.plugin.tasks().player(player, () -> this.send(player, "shop-delivered", "%item%", this.localize(parts[1], player),
                        "%map%", this.plugin.groupDisplayName(group, player)));
            }
        });
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().playerLater(player, () -> this.deliver(player), 40L);
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent event) {
        Player player = event.getPlayer();
        this.plugin.tasks().playerLater(player, () -> this.deliver(player), 20L);
    }
}

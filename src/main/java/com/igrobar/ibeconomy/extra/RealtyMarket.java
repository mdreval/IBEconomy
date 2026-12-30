package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.feature.ConfirmMenu;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Магазин регионов WorldGuard: админ выставляет готовые регионы (дома) на продажу или в аренду.
 * Цена — в деньгах той карты, где регион. Покупатель становится владельцем региона в WorldGuard.
 * WorldGuard region shop: an admin lists prepared regions (houses) for sale or rent. The price is in the money of
 * the region's map. The buyer becomes the region owner in WorldGuard.
 * Запись: kind "realty", uuid — служебный, amount — цена, extra = "мир|регион|sale/rent|дни|владелец|предупреждён",
 * until — конец аренды. 1.5.6: седьмым «made» — регион сделан кнопкой редактора и удаляется вместе с объявлением.
 * «label» — на гранях дома стоят надписи «Продаётся».
 * Record layout. 1.5.6: "label" — "For sale" labels stand on the faces of the house; a seventh part "made" — the region was made by the editor and goes away with the listing.
 */
public final class RealtyMarket extends Feature {
    static final String KIND = "realty";
    static final UUID SERVER = UUID.nameUUIDFromBytes("IBEconomy:realty".getBytes(StandardCharsets.UTF_8));

    /** Объявление. / A listing. */
    record Listing(Rows.Record record, String world, String region, boolean rent, int days, UUID owner, boolean warned, boolean made, boolean label) {
        static Listing of(Rows.Record record) {
            String[] parts = record.extra() == null ? new String[0] : record.extra().split("\\|", -1);
            if (parts.length < 6) {
                return null;
            }
            UUID owner = null;
            try {
                owner = parts[4].isEmpty() || parts[4].equals("-") ? null : UUID.fromString(parts[4]);
            } catch (IllegalArgumentException ignored) {
                // нет владельца / no owner
            }
            return new Listing(record, parts[0], parts[1], parts[2].equals("rent"), (int) number(parts[3], 0), owner, parts[5].equals("1"),
                    List.of(parts).subList(6, parts.length).contains("made"), List.of(parts).subList(6, parts.length).contains("label"));
        }

        String extra(UUID newOwner, boolean newWarned) {
            return this.world + "|" + this.region + "|" + (this.rent ? "rent" : "sale") + "|" + this.days + "|"
                    + (newOwner == null ? "-" : newOwner.toString()) + "|" + (newWarned ? "1" : "0") + (this.made ? "|made" : "") + (this.label ? "|label" : "");
        }
    }

    public RealtyMarket(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "realty";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    List<Listing> listings() {
        List<Listing> list = new ArrayList<>();
        try {
            for (Rows.Record record : this.storage().records(KIND, SERVER)) {
                Listing listing = Listing.of(record);
                if (listing != null) {
                    list.add(listing);
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("realty: " + exception.getMessage());
            return list;
        }
        if (!list.equals(this.known)) {
            this.known = List.copyOf(list);
        }
        return list;
    }

    // ------------------------------------------------------------------ 1.5.6: labels on the faces

    private final RealtyLabels labels = new RealtyLabels(this.plugin, this);

    void moveLabels() {
        this.labels.moved();
    }

    @Override
    protected void reloaded() {
        this.labels.restart();
    }

    boolean labels() {
        return this.enabled && this.config.getBoolean("label.enabled", true);
    }

    /** Ставить ли надписи новым домам. / Whether new houses get labels. */
    boolean labelNew() {
        return this.labels() && this.config.getBoolean("label.new-houses", true);
    }

    List<String> labelSides() {
        return this.config.isList("label.sides") ? RealtyLabels.sides(this.config.getStringList("label.sides")) : RealtyLabels.SIDES;
    }

    double labelHeight() {
        return Math.max(0, Math.min(10, this.config.getDouble("label.height", 1.2)));
    }

    String labelTemplate() {
        return this.config.getString("label.template", "house");
    }

    private volatile List<Listing> known = List.of();

    /** Последний прочитанный список, без базы («Что рядом»); обновляется раз в минуту и при каждом открытии. / The last list read, no database. */
    List<Listing> known() {
        return this.known;
    }

    Listing find(String region) {
        Listing far = null;
        for (Listing listing : this.listings()) {
            if (listing.region().equalsIgnoreCase(region)) {
                if (this.hosted(listing)) {
                    return listing;
                }
                far = listing;
            }
        }
        return far;
    }

    /** 1.5.2: мир региона на этом сервере или null — регион на другом сервере сети. / The region's world here or null — it is on another server. */
    String world(Listing listing) {
        String local = this.plugin.localWorld(listing.world());
        return local == null || this.network() != null && Bukkit.getWorld(local) == null ? null : local;
    }

    /**
     * 1.5.6: карта, где стоит дом. У рубинов и других общих валют группа — global, её игроку не показываем.
     * 1.5.6: the map the house is on. Rubies and other shared currencies have the group global, players shouldn't see that.
     */
    String map(Listing listing, CommandSender viewer) {
        String group = listing.record().group();
        if (Currency.GLOBAL_GROUP.equalsIgnoreCase(group)) {
            String world = this.world(listing);
            if (world == null) {
                return listing.world().substring(listing.world().lastIndexOf(':') + 1);
            }
            group = this.plugin.service().groupOfWorld(world);
        }
        return this.plugin.groupDisplayName(group, viewer);
    }

    boolean hosted(Listing listing) {
        return this.world(listing) != null;
    }

    /** Регион на другом сервере: купить и телепортироваться можно только там; сообщение и true. / The region is on another server: a message and true. */
    boolean far(CommandSender sender, Listing listing) {
        if (this.hosted(listing)) {
            return false;
        }
        this.send(sender, "map-only-there", "%map%", this.map(listing, sender));
        return true;
    }

    int owned(UUID uuid) {
        int count = 0;
        for (Listing listing : this.listings()) {
            if (uuid.equals(listing.owner())) {
                count++;
            }
        }
        return count;
    }

    Currency currencyOf(Listing listing) {
        return this.currency(listing.record().currency());
    }

    @Override
    public List<BaseCommand> commands() {
        RealtyMarket feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("realty"), this.commandAliases(List.of("estate", "houses")), "ibeconomy.realty") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String action = args.length == 0 ? "menu" : args[0].toLowerCase(Locale.ROOT);
                boolean admin = sender.hasPermission("ibeconomy.realty.admin");
                switch (action) {
                    case "add" -> {
                        if (admin) {
                            feature.add(sender, label, args);
                        } else {
                            this.send(sender, "no-permission");
                        }
                    }
                    case "remove", "free" -> {
                        if (!admin || args.length < 2) {
                            this.send(sender, admin ? "realty-admin-usage" : "no-permission", "%label%", label);
                            return;
                        }
                        this.async(() -> feature.remove(sender, args[1], action.equals("remove")));
                    }
                    case "cleanup" -> {
                        if (!admin) {
                            this.send(sender, "no-permission");
                            return;
                        }
                        feature.cleanup(sender, label, args);
                    }
                    case "list" -> {
                        int page = args.length > 1 ? (int) Math.max(1, number(args[1], 1)) : 1;
                        this.async(() -> feature.list(sender, label, page));
                    }
                    case "info" -> this.async(() -> feature.info(sender, args.length >= 2 ? args[1] : feature.here(sender)));
                    case "my" -> {
                        if (sender instanceof Player player) {
                            this.async(() -> feature.my(player, label));
                        }
                    }
                    case "buy", "rent", "extend" -> {
                        if (!(sender instanceof Player player)) {
                            this.send(sender, "players-only");
                            return;
                        }
                        String region = args.length >= 2 ? args[1] : feature.here(sender);
                        if (region == null || feature.blocked(player)) {
                            this.send(sender, "realty-usage", "%label%", label);
                            return;
                        }
                        this.async(() -> feature.prepare(player, region, label));
                    }
                    case "sell" -> {
                        if (sender instanceof Player player && args.length >= 2) {
                            this.async(() -> feature.sellBack(player, args[1]));
                        } else {
                            this.send(sender, "realty-usage", "%label%", label);
                        }
                    }
                    case "tp" -> {
                        if (sender instanceof Player player && args.length >= 2 && sender.hasPermission("ibeconomy.realty.tp")) {
                            this.async(() -> feature.teleport(player, args[1]));
                        } else {
                            this.send(sender, "realty-usage", "%label%", label);
                        }
                    }
                    default -> {
                        if (sender instanceof Player player) {
                            int page = args.length > 0 ? (int) Math.max(1, number(args[0], 1)) : 1;
                            this.async(() -> feature.menu(player, label, page));
                        } else {
                            this.async(() -> feature.list(sender, label, 1));
                        }
                    }
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    List<String> options = new ArrayList<>(List.of("list", "buy", "rent", "extend", "my", "info", "sell"));
                    if (sender.hasPermission("ibeconomy.realty.tp")) {
                        options.add("tp");
                    }
                    if (sender.hasPermission("ibeconomy.realty.admin")) {
                        options.addAll(List.of("add", "remove", "free", "cleanup"));
                    }
                    return filter(options, args[0]);
                }
                if (args.length >= 2 && args[0].equalsIgnoreCase("cleanup") && sender.hasPermission("ibeconomy.realty.admin")) {
                    // 1.4.4: дни (не меньше min-days), карта, confirm / days (at least min-days), map, confirm
                    List<String> options = new ArrayList<>(List.of(String.valueOf(feature.minDays()), "365", "confirm"));
                    options.addAll(this.plugin.service().groups().names());
                    return filter(options, args[args.length - 1]);
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("add") && sender instanceof Player player) {
                    return filter(WorldGuardBridge.at(player.getLocation()), args[1]);
                }
                if (args.length == 2 && !args[0].equalsIgnoreCase("add")) {
                    List<String> regions = new ArrayList<>();
                    for (Listing listing : feature.listings()) {
                        regions.add(listing.region());
                    }
                    return filter(regions, args[1]);
                }
                if (args.length == 3 && args[0].equalsIgnoreCase("add")) {
                    return filter(List.of("sale", "rent"), args[2]);
                }
                if (args.length == 4 && args[0].equalsIgnoreCase("add")) {
                    return filter(List.of("10000", "50000", "100000"), args[3]);
                }
                if (args.length == 5 && args[0].equalsIgnoreCase("add") && args[2].equalsIgnoreCase("rent")) {
                    return filter(List.of("1", "3", "7", "14", "30"), args[4]);
                }
                return List.of();
            }
        });
    }

    /** Регион, в котором стоит игрок и который есть в продаже. / A listed region the player is standing in. */
    String here(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            return null;
        }
        List<String> ids = WorldGuardBridge.at(player.getLocation());
        for (Listing listing : this.listings()) {
            if (player.getWorld().getName().equals(this.world(listing)) && ids.contains(listing.region().toLowerCase(Locale.ROOT))) {
                return listing.region();
            }
        }
        return ids.isEmpty() ? null : ids.get(0);
    }

    // ------------------------------------------------------------------ admin

    /** /realty add <регион> sale <цена> [валюта] | add <регион> rent <цена> <дни> [валюта]. */
    void add(CommandSender sender, String label, String[] args) {
        if (args.length < 4 || !(sender instanceof Player) && args.length < 5) {
            this.send(sender, "realty-admin-usage", "%label%", label);
            return;
        }
        if (!WorldGuardBridge.available()) {
            this.send(sender, "realty-no-worldguard");
            return;
        }
        boolean rent = args[2].equalsIgnoreCase("rent");
        if (!rent && !args[2].equalsIgnoreCase("sale")) {
            this.send(sender, "realty-admin-usage", "%label%", label);
            return;
        }
        BigDecimal price = com.igrobar.ibeconomy.util.Money.parse(args[3]);
        int days = rent && args.length >= 5 ? (int) number(args[4], 0) : 0;
        int next = rent ? 5 : 4;
        Currency currency = args.length > next ? this.plugin.service().currencyManager().get(args[next]) : null;
        currency = currency == null ? this.currency() : currency;
        if (price == null || price.signum() < 0 || rent && days <= 0) {
            this.send(sender, "realty-admin-usage", "%label%", label);
            return;
        }
        String worldName = sender instanceof Player player ? player.getWorld().getName() : null;
        if (args.length > next + 1) {
            worldName = args[next + 1];
        }
        WorldGuardBridge.Region region = worldName == null ? null : WorldGuardBridge.find(worldName, args[1]);
        if (region == null) {
            this.send(sender, "realty-no-region", "%region%", args[1], "%world%", String.valueOf(worldName));
            return;
        }
        Currency chosen = currency;
        BigDecimal scaled = currency.scale(price);
        String group = this.plugin.service().groupOfWorld(region.world());
        this.plugin.tasks().async(() -> {
            Listing same = this.find(region.id());
            if (same != null && this.hosted(same)) {
                this.send(sender, "realty-exists", "%region%", region.id());
                return;
            }
            Listing draft = new Listing(null, this.plugin.worldKey(region.world()), region.id(), rent, days, null, false, false, this.labelNew());
            try {
                this.storage().addRecord(KIND, SERVER, chosen.storageGroup(group), chosen.id(), scaled, draft.extra(null, false), 0L);
            } catch (SQLException exception) {
                this.send(sender, "realty-no-region", "%region%", region.id(), "%world%", region.world());
                return;
            }
            this.listings();
            this.send(sender, rent ? "realty-added-rent" : "realty-added-sale", "%region%", region.id(), "%price%", chosen.format(scaled),
                    "%days%", String.valueOf(days), "%map%", this.plugin.groupDisplayName(group, sender));
            this.plugin.audit("realty add " + region.id() + " " + (rent ? "rent" : "sale") + " " + scaled.toPlainString() + " by " + sender.getName());
        });
    }

    void remove(CommandSender sender, String region, boolean delete) {
        Listing listing = this.find(region);
        if (listing == null) {
            this.send(sender, "realty-unknown", "%region%", region);
            return;
        }
        if (this.far(sender, listing)) {
            return;
        }
        try {
            if (delete) {
                this.storage().deleteRecord(listing.record().id());
            } else {
                this.storage().updateRecord(listing.record().id(), listing.record().amount(), listing.record().amount(), listing.extra(null, false), 0L);
            }
        } catch (SQLException exception) {
            return;
        }
        if (listing.owner() != null) {
            this.plugin.tasks().global(() -> WorldGuardBridge.setOwner(this.world(listing), listing.region(), null));
        }
        this.listings(); // надписи на гранях / the labels on the faces
        this.send(sender, delete ? "realty-removed" : "realty-freed", "%region%", listing.region());
        this.plugin.audit("realty " + (delete ? "remove " : "free ") + listing.region() + " by " + sender.getName());
    }

    // ------------------------------------------------------------------ players

    static final int LIST_PAGE = 10;

    void list(CommandSender sender, String label, int requestedPage) {
        List<Listing> listings = this.listings();
        if (listings.isEmpty()) {
            this.send(sender, "realty-empty");
            return;
        }
        listings.sort(java.util.Comparator.comparingInt((Listing listing) -> listing.owner() == null ? 0 : 1)
                .thenComparing(Listing::region, String.CASE_INSENSITIVE_ORDER));
        int pages = Math.max(1, (listings.size() + LIST_PAGE - 1) / LIST_PAGE);
        int page = Math.max(1, Math.min(pages, requestedPage));
        this.send(sender, "realty-list-title");
        long now = System.currentTimeMillis();
        for (Listing listing : listings.subList((page - 1) * LIST_PAGE, Math.min(listings.size(), page * LIST_PAGE))) {
            Currency currency = this.currencyOf(listing);
            String map = this.map(listing, sender);
            String key;
            if (listing.owner() == null) {
                key = listing.rent() ? "realty-line-rent" : "realty-line-sale";
            } else {
                key = "realty-line-owned";
            }
            String owner = listing.owner() == null ? "" : String.valueOf(this.plugin.service().nameOf(listing.owner()));
            String text = this.plugin.lang().get(sender, key, "%region%", listing.region(), "%price%", currency.format(listing.record().amount()),
                    "%days%", String.valueOf(listing.days()), "%map%", map, "%owner%", owner,
                    "%left%", listing.record().until() > now ? duration(listing.record().until() - now) : "-");
            if (sender instanceof Player player && listing.owner() == null) {
                net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent(
                        net.md_5.bungee.api.chat.TextComponent.fromLegacyText(text + " "));
                net.md_5.bungee.api.chat.TextComponent button = new net.md_5.bungee.api.chat.TextComponent(
                        net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(player, listing.rent() ? "realty-button-rent" : "realty-button-buy")));
                button.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND,
                        "/" + label + " " + (listing.rent() ? "rent " : "buy ") + listing.region()));
                line.addExtra(button);
                player.spigot().sendMessage(line);
            } else {
                sender.sendMessage(text);
            }
        }
        if (pages > 1) {
            this.raw(sender, "realty-list-page", "%page%", String.valueOf(page), "%pages%", String.valueOf(pages), "%label%", label,
                    "%next%", String.valueOf(Math.min(pages, page + 1)));
        }
    }

    static final int PER_PAGE = 45;

    /**
     * Меню объявлений по 45 на странице, внизу кнопки страниц (на Bedrock превращается в форму).
     * Listings menu, 45 per page with page buttons at the bottom (becomes a form on Bedrock).
     */
    void menu(Player player, String label, int requestedPage) {
        List<Listing> listings = this.listings();
        if (listings.isEmpty()) {
            this.send(player, "realty-empty");
            return;
        }
        // Сначала свободные, потом свои, потом занятые. / Free first, then own, then taken.
        listings.sort(java.util.Comparator.comparingInt((Listing listing) -> listing.owner() == null ? 0 : player.getUniqueId().equals(listing.owner()) ? 1 : 2)
                .thenComparing(Listing::region, String.CASE_INSENSITIVE_ORDER));
        int pages = Math.max(1, (listings.size() + PER_PAGE - 1) / PER_PAGE);
        int page = Math.max(1, Math.min(pages, requestedPage));
        List<Listing> shown = listings.subList((page - 1) * PER_PAGE, Math.min(listings.size(), page * PER_PAGE));
        int rows = pages > 1 ? 6 : Math.min(6, Math.max(1, (shown.size() + 8) / 9));
        String title = this.plugin.lang().get(player, "realty-menu-title") + (pages > 1 ? " (" + page + "/" + pages + ")" : "");
        Menu menu = new Menu(rows, title);
        long now = System.currentTimeMillis();
        int slot = 0;
        for (Listing listing : shown) {
            Currency currency = this.currencyOf(listing);
            boolean mine = player.getUniqueId().equals(listing.owner());
            boolean free = listing.owner() == null;
            Material material = mine ? Material.LIME_BED : free ? (listing.rent() ? Material.YELLOW_BED : Material.GREEN_BED) : Material.RED_BED;
            List<String> lore = new ArrayList<>();
            lore.add(this.plugin.lang().get(player, "realty-lore-map", "%map%", this.map(listing, player)));
            lore.add(this.plugin.lang().get(player, listing.rent() ? "realty-lore-rent" : "realty-lore-sale",
                    "%price%", currency.format(listing.record().amount()), "%days%", String.valueOf(listing.days())));
            if (!free) {
                lore.add(this.plugin.lang().get(player, "realty-lore-owner", "%owner%", String.valueOf(this.plugin.service().nameOf(listing.owner())),
                        "%left%", listing.record().until() > now ? duration(listing.record().until() - now) : "-"));
            }
            lore.add(this.plugin.lang().get(player, mine && listing.rent() ? "realty-lore-click-extend" : free ? listing.rent() ? "realty-lore-click-rent" : "realty-lore-click" : "realty-lore-taken"));
            String region = listing.region();
            menu.set(slot++, Menu.item(material, "§f" + region, lore), click -> {
                click.player().closeInventory();
                if (free || mine && listing.rent()) {
                    this.plugin.tasks().async(() -> this.prepare(click.player(), region, label));
                }
            });
        }
        if (page > 1) {
            menu.set(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-previous"), List.of()),
                    click -> this.plugin.tasks().async(() -> this.menu(click.player(), label, page - 1)));
        }
        if (page < pages) {
            menu.set(53, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-next"), List.of()),
                    click -> this.plugin.tasks().async(() -> this.menu(click.player(), label, page + 1)));
        }
        this.plugin.tasks().player(player, () -> menu.open(player));
    }

    void my(Player player, String label) {
        long now = System.currentTimeMillis();
        boolean any = false;
        for (Listing listing : this.listings()) {
            if (player.getUniqueId().equals(listing.owner())) {
                any = true;
                this.raw(player, listing.rent() ? "realty-my-rent" : "realty-my-sale", "%region%", listing.region(),
                        "%map%", this.map(listing, player),
                        "%left%", listing.record().until() > now ? duration(listing.record().until() - now) : "-", "%label%", label);
            }
        }
        if (!any) {
            this.send(player, "realty-my-none", "%label%", label);
        }
    }

    void info(CommandSender sender, String region) {
        Listing listing = region == null ? null : this.find(region);
        if (listing == null) {
            this.send(sender, "realty-unknown", "%region%", String.valueOf(region));
            return;
        }
        Currency currency = this.currencyOf(listing);
        long now = System.currentTimeMillis();
        this.send(sender, "realty-info", "%region%", listing.region(), "%map%", this.map(listing, sender),
                "%mode%", this.plugin.lang().get(sender, listing.rent() ? "realty-mode-rent" : "realty-mode-sale"),
                "%price%", currency.format(listing.record().amount()), "%days%", String.valueOf(listing.days()),
                "%owner%", listing.owner() == null ? "-" : String.valueOf(this.plugin.service().nameOf(listing.owner())),
                "%left%", listing.record().until() > now ? duration(listing.record().until() - now) : "-");
    }

    /** Подтверждение покупки/аренды. / Purchase or rent confirmation. */
    void prepare(Player player, String region, String label) {
        Listing listing = this.find(region);
        if (listing == null) {
            this.send(player, "realty-unknown", "%region%", region);
            return;
        }
        Currency currency = this.currencyOf(listing);
        if (this.far(player, listing)) {
            return;
        }
        UUID uuid = player.getUniqueId();
        boolean extend = uuid.equals(listing.owner()) && listing.rent();
        if (listing.owner() != null && !extend) {
            this.send(player, "realty-taken", "%region%", listing.region());
            return;
        }
        int max = this.config.getInt("max-owned", 3);
        if (!extend && max > 0 && this.owned(uuid) >= max && !player.hasPermission("ibeconomy.realty.unlimited")) {
            this.send(player, "realty-max", "%max%", String.valueOf(max));
            return;
        }
        String description = this.plugin.lang().get(player, extend ? "realty-confirm-extend" : listing.rent() ? "realty-confirm-rent" : "realty-confirm-buy",
                "%region%", listing.region(), "%price%", currency.format(listing.record().amount()), "%days%", String.valueOf(listing.days()),
                "%map%", this.map(listing, player));
        if (!this.config.getBoolean("confirm-menu", true)) {
            this.buy(player, listing.region());
            return;
        }
        this.plugin.tasks().player(player, () -> ConfirmMenu.open(this.plugin, player, description,
                () -> this.plugin.tasks().async(() -> this.buy(player, listing.region()))));
    }

    synchronized void buy(Player player, String region) {
        Listing listing = this.find(region);
        if (listing == null) {
            this.send(player, "realty-unknown", "%region%", region);
            return;
        }
        if (this.far(player, listing)) {
            return;
        }
        UUID uuid = player.getUniqueId();
        boolean extend = uuid.equals(listing.owner()) && listing.rent();
        if (listing.owner() != null && !extend) {
            this.send(player, "realty-taken", "%region%", listing.region());
            return;
        }
        if (!WorldGuardBridge.available() || WorldGuardBridge.find(this.world(listing), listing.region()) == null) {
            this.send(player, "realty-no-region", "%region%", listing.region(), "%world%", listing.world());
            return;
        }
        Currency currency = this.currencyOf(listing);
        BigDecimal price = listing.record().amount();
        String group = listing.record().group();
        TxType type = listing.rent() ? TxType.REGION_RENT : TxType.REGION_BUY;
        if (price.signum() > 0 && !this.accounts().withdraw(uuid, currency, group, price, type, player.getName(), null, "region " + listing.region()).success()) {
            this.send(player, currency.perWorldGroup() ? "realty-poor" : "realty-poor-shared", "%price%", currency.format(price), "%map%", this.map(listing, player),
                    "%balance%", currency.format(this.accounts().balance(uuid, currency, group)));
            return;
        }
        long now = System.currentTimeMillis();
        long until = listing.rent() ? Math.max(now, listing.record().until()) + listing.days() * 86_400_000L : 0L;
        try {
            if (!this.storage().updateRecord(listing.record().id(), listing.record().amount(), listing.record().amount(), listing.extra(uuid, false), until)) {
                throw new SQLException("changed");
            }
        } catch (SQLException exception) {
            if (price.signum() > 0) {
                this.accounts().deposit(uuid, currency, group, price, TxType.DEPOSIT, "refund", null, "region refund");
            }
            this.send(player, "realty-taken", "%region%", listing.region());
            return;
        }
        if (price.signum() > 0) {
            this.treasury().collect("realty", currency, group, price, "region " + listing.region());
        }
        if (!extend) {
            this.listings();
            this.plugin.tasks().global(() -> WorldGuardBridge.setOwner(this.world(listing), listing.region(), uuid));
        }
        if (!extend) {
            this.did(uuid, "realty", listing.region());
        }
        this.send(player, extend ? "realty-extended" : listing.rent() ? "realty-rented" : "realty-bought", "%region%", listing.region(),
                "%price%", currency.format(price), "%left%", until > 0 ? duration(until - now) : "-");
        this.plugin.audit("realty " + (extend ? "extend " : listing.rent() ? "rent " : "buy ") + listing.region() + " " + player.getName() + " " + price.toPlainString());
    }

    /** Продать купленный регион обратно серверу за sell-back-percent %. / Sell a bought region back to the server. */
    synchronized void sellBack(Player player, String region) {
        Listing listing = this.find(region);
        BigDecimal percent = this.money("sell-back-percent", "50");
        if (listing == null || listing.rent() || !player.getUniqueId().equals(listing.owner()) || percent.signum() <= 0) {
            this.send(player, "realty-not-yours", "%region%", region);
            return;
        }
        if (this.far(player, listing)) {
            return;
        }
        Currency currency = this.currencyOf(listing);
        BigDecimal back = currency.scale(percent(listing.record().amount(), percent));
        try {
            if (!this.storage().updateRecord(listing.record().id(), listing.record().amount(), listing.record().amount(), listing.extra(null, false), 0L)) {
                return;
            }
        } catch (SQLException exception) {
            return;
        }
        this.plugin.tasks().global(() -> WorldGuardBridge.setOwner(this.world(listing), listing.region(), null));
        if (back.signum() > 0) {
            this.accounts().deposit(player.getUniqueId(), currency, listing.record().group(), back, TxType.DEPOSIT, "realty", null, "region sold back " + listing.region());
        }
        this.listings();
        this.send(player, "realty-sold-back", "%region%", listing.region(), "%amount%", currency.format(back));
    }

    void teleport(Player player, String region) {
        if (this.plugin.extras().combat().stop(player)) {
            return;
        }
        Listing listing = this.find(region);
        if (listing != null && this.far(player, listing)) {
            return;
        }
        WorldGuardBridge.Region found = listing == null ? null : WorldGuardBridge.find(this.world(listing), listing.region());
        World world = found == null ? null : Bukkit.getWorld(found.world());
        if (world == null) {
            this.send(player, "realty-unknown", "%region%", region);
            return;
        }
        // 1.5.6: рядом с домом, а не на крышу / beside the house, not onto its roof
        int[] min = {found.minX(), found.minY(), found.minZ()};
        int[] max = {found.maxX(), found.maxY(), found.maxZ()};
        this.plugin.tasks().location(new Location(world, found.centerX(), found.minY(), found.centerZ()), () -> {
            int level = Actions.ground(world, min, max);
            Actions.beside(this.plugin, player, world, min, max, level);
        });
    }

    // ------------------------------------------------------------------ 1.4.4: cleanup of inactive owners

    long minDays() {
        return Math.max(1, this.config.getLong("cleanup.min-days", 180));
    }

    /** Купленные (не аренда) дома тех, кто не заходил days дней. / Bought (not rented) homes of players away days days. */
    List<Listing> inactive(long days, String map) {
        String group = map == null ? null : this.plugin.service().groups().resolve(map);
        List<Listing> found = new ArrayList<>();
        for (Listing listing : this.listings()) {
            if (listing.rent() || listing.owner() == null || !this.hosted(listing)) {
                continue;
            }
            if (map != null && !map.equalsIgnoreCase(this.world(listing)) && !(group != null && group.equalsIgnoreCase(listing.record().group()))) {
                continue;
            }
            if (Inactivity.away(listing.owner(), days)) {
                found.add(listing);
            }
        }
        return found;
    }

    /**
     * /realty cleanup [дни] [карта] [confirm] — не меньше min-days (180); без confirm только показывает.
     * /realty cleanup [days] [map] [confirm] — at least min-days (180); without confirm only shows.
     */
    void cleanup(CommandSender sender, String label, String[] args) {
        long days = Math.max(1, this.config.getLong("cleanup.command-days", 180));
        String map = null;
        boolean confirm = false;
        for (int i = 1; i < args.length; i++) {
            String arg = args[i];
            if (arg.equalsIgnoreCase("confirm")) {
                confirm = true;
            } else if (arg.matches("\\d+")) {
                days = Long.parseLong(arg);
            } else {
                map = arg;
            }
        }
        if (days < this.minDays()) {
            this.send(sender, "realty-cleanup-min", "%min%", String.valueOf(this.minDays()));
            return;
        }
        long chosenDays = days;
        String chosenMap = map;
        boolean run = confirm;
        this.plugin.tasks().async(() -> {
            List<Listing> found = this.inactive(chosenDays, chosenMap);
            if (found.isEmpty()) {
                this.send(sender, "realty-cleanup-none", "%days%", String.valueOf(chosenDays));
                return;
            }
            BigDecimal percent = this.money("cleanup.refund-percent", "75");
            if (!run) {
                this.send(sender, "realty-cleanup-preview", "%count%", String.valueOf(found.size()), "%days%", String.valueOf(chosenDays),
                        "%percent%", percent.stripTrailingZeros().toPlainString());
                for (int i = 0; i < found.size() && i < 10; i++) {
                    Listing listing = found.get(i);
                    Currency currency = this.currencyOf(listing);
                    this.raw(sender, "realty-cleanup-line", "%region%", listing.region(), "%owner%", this.ownerName(listing.owner()),
                            "%away%", String.valueOf(Inactivity.daysAway(listing.owner())),
                            "%refund%", currency.format(currency.scale(percent(listing.record().amount(), percent))));
                }
                if (found.size() > 10) {
                    this.raw(sender, "realty-cleanup-more", "%count%", String.valueOf(found.size() - 10));
                }
                this.raw(sender, "realty-cleanup-confirm", "%command%", "/" + label + " cleanup " + chosenDays + (chosenMap == null ? "" : " " + chosenMap) + " confirm");
                return;
            }
            int freed = this.freeInactive(found, sender.getName(), chosenDays);
            this.send(sender, "realty-cleanup-done", "%count%", String.valueOf(freed), "%days%", String.valueOf(chosenDays));
        });
    }

    private String ownerName(UUID uuid) {
        String name = this.plugin.service().nameOf(uuid);
        return name == null ? uuid.toString().substring(0, 8) : name;
    }

    /**
     * Снять дома с неактивных владельцев: снова на продажу, владельцу — refund-percent % цены (75), отчёт в cleanup/realty.log.
     * Take homes from inactive owners: back on sale, the owner gets refund-percent % of the price (75), report in cleanup/realty.log.
     */
    synchronized int freeInactive(List<Listing> found, String by, long days) {
        BigDecimal percent = this.money("cleanup.refund-percent", "75");
        List<String> report = new ArrayList<>();
        String now = java.time.LocalDateTime.now().withNano(0).toString();
        int freed = 0;
        for (Listing old : found) {
            Listing listing = this.find(old.region());
            if (listing == null || listing.rent() || listing.owner() == null || !listing.owner().equals(old.owner())
                    || !Inactivity.away(listing.owner(), days)) {
                continue; // уже продан, освобождён или владелец зашёл / sold, freed or the owner came back
            }
            try {
                if (!this.storage().updateRecord(listing.record().id(), listing.record().amount(), listing.record().amount(), listing.extra(null, false), 0L)) {
                    continue;
                }
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("realty: " + exception.getMessage());
                continue;
            }
            this.plugin.tasks().global(() -> WorldGuardBridge.setOwner(this.world(listing), listing.region(), null));
            Currency currency = this.currencyOf(listing);
            BigDecimal back = currency.scale(percent(listing.record().amount(), percent));
            if (back.signum() > 0) {
                this.accounts().deposit(listing.owner(), currency, listing.record().group(), back, TxType.DEPOSIT, "realty", null,
                        "region freed for inactivity " + listing.region());
            }
            report.add(now + " " + by + " freed " + listing.region() + " (" + listing.world() + ") of " + this.ownerName(listing.owner()) + " ("
                    + listing.owner() + "), away " + Inactivity.daysAway(listing.owner()) + " days, refund " + back.toPlainString() + " " + currency.id());
            freed++;
        }
        Inactivity.report(this.plugin.getDataFolder(), "realty", report);
        if (freed > 0) {
            this.listings();
            this.plugin.audit(by + " freed " + freed + " realty region(s) of owners away " + days + "+ days");
            this.plugin.getLogger().info("realty: freed " + freed + " region(s) of owners away " + days + "+ days (cleanup/realty.log).");
        }
        return freed;
    }

    /** Автоочистка домов: выключена по умолчанию, раз в сутки, срок auto-days (365). / Auto cleanup: off by default, daily. */
    private void autoCleanup() {
        if (!this.config.getBoolean("cleanup.auto", false)) {
            return;
        }
        long now = System.currentTimeMillis();
        String value;
        try {
            value = this.storage().getMeta(this.plugin.worldKey("realty-cleanup-last"));
        } catch (SQLException exception) {
            return;
        }
        if (now - number(value, 0) < Inactivity.DAY) {
            return;
        }
        try {
            this.storage().setMeta(this.plugin.worldKey("realty-cleanup-last"), String.valueOf(now));
        } catch (SQLException exception) {
            return;
        }
        long days = Math.max(this.minDays(), this.config.getLong("cleanup.auto-days", 365));
        this.freeInactive(this.inactive(days, null), "auto-cleanup", days);
    }

    /** Раз в минуту: конец аренды и предупреждение за сутки. / Once a minute: rent ends and a one-day warning. */
    @Override
    public void minute() {
        // аренду считает сервер, где стоит регион / rents are handled by the server the region is on
        this.autoCleanup();
        long now = System.currentTimeMillis();
        long warn = this.config.getLong("warn-hours", 24) * 3_600_000L;
        for (Listing listing : this.listings()) {
            if (!listing.rent() || listing.owner() == null || listing.record().until() <= 0 || !this.hosted(listing)) {
                continue;
            }
            long left = listing.record().until() - now;
            try {
                if (left <= 0) {
                    if (this.storage().updateRecord(listing.record().id(), listing.record().amount(), listing.record().amount(), listing.extra(null, false), 0L)) {
                        this.plugin.tasks().global(() -> WorldGuardBridge.setOwner(this.world(listing), listing.region(), null));
                        this.listings();
                        this.tell(listing.owner(), "realty-expired", "%region%", listing.region());
                        this.plugin.audit("realty expired " + listing.region());
                    }
                } else if (left <= warn && !listing.warned() && Bukkit.getPlayer(listing.owner()) != null) {
                    this.storage().updateRecord(listing.record().id(), listing.record().amount(), listing.record().amount(), listing.extra(listing.owner(), true),
                            listing.record().until());
                    this.tell(listing.owner(), "realty-expires-soon", "%region%", listing.region(), "%left%", duration(left));
                }
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("realty: " + exception.getMessage());
            }
        }
    }

    /** %ibeco_realty_owned% — сколько регионов у игрока; %ibeco_realty_free% — свободных объявлений. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (params.equals("realty_owned")) {
            return player == null ? "0" : String.valueOf(this.owned(player.getUniqueId()));
        }
        if (params.equals("realty_free")) {
            int free = 0;
            for (Listing listing : this.listings()) {
                if (listing.owner() == null) {
                    free++;
                }
            }
            return String.valueOf(free);
        }
        return null;
    }
}

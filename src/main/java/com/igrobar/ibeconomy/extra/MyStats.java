package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.1: /mystats — откуда пришли и куда ушли деньги игрока: за день, неделю, месяц, со столбиками. /history остаётся.
 * 1.5.1: /mystats — where a player's money came from and went: a day, a week, a month, with bars. /history stays.
 */
public final class MyStats extends Feature {
    /** Столбик: начало и конец. / A bar: from and to. */
    record Slice(long from, long to, String label) {
    }

    record Sum(BigDecimal in, BigDecimal out) {
        BigDecimal net() {
            return this.in.subtract(this.out);
        }
    }

    static final List<String> RANGES = List.of("day", "week", "month");

    public MyStats(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "my-stats";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    /** Приход и расход: установка баланса и неизвестные типы не считаются. / In and out: balance sets and unknown types don't count. */
    static Sum sum(Map<String, BigDecimal> flows) {
        BigDecimal in = BigDecimal.ZERO;
        BigDecimal out = BigDecimal.ZERO;
        for (Map.Entry<String, BigDecimal> flow : fold(flows).entrySet()) {
            int direction = direction(flow.getKey());
            BigDecimal value = flow.getValue().abs();
            if (direction > 0) {
                in = in.add(value);
            } else if (direction < 0) {
                out = out.add(value);
            }
        }
        return new Sum(in, out);
    }

    /** Возвраты вычитаются из трат: перебитая ставка — не доход. / Refunds reduce expenses: an outbid bid isn't income. */
    static Map<String, BigDecimal> fold(Map<String, BigDecimal> flows) {
        Map<String, BigDecimal> out = new java.util.HashMap<>();
        flows.forEach((type, value) -> out.put(type, value.abs()));
        for (String[] pair : new String[][] {{"AUCTION_REFUND", "AUCTION_BID"}, {"ORDER_REFUND", "ORDER_LOCK"}, {"CASINO_REFUND", "CASINO_BET"},
                {"CASE_REFUND", "CASE_OPEN"}, {"TERM_CLOSE", "TERM_OPEN"}}) {
            BigDecimal back = out.remove(pair[0]);
            if (back == null) {
                continue;
            }
            BigDecimal left = out.getOrDefault(pair[1], BigDecimal.ZERO).subtract(back);
            out.remove(pair[1]);
            if (left.signum() > 0) {
                out.put(pair[1], left);
            } else if (left.signum() < 0) {
                out.put(pair[0], left.negate()); // заплачено раньше этого срока / paid before this period
            }
        }
        return out;
    }

    static int direction(String type) {
        try {
            return TxType.valueOf(type).direction();
        } catch (IllegalArgumentException exception) {
            return 0;
        }
    }

    static List<Slice> slices(String range, long now, ZoneId zone) {
        List<Slice> out = new ArrayList<>();
        LocalDate today = java.time.Instant.ofEpochMilli(now).atZone(zone).toLocalDate();
        if (range.equals("day")) {
            for (int i = 0; i < 6; i++) {
                long from = today.atTime(i * 4, 0).atZone(zone).toInstant().toEpochMilli();
                long to = i == 5 ? today.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli() : today.atTime(i * 4 + 4, 0).atZone(zone).toInstant().toEpochMilli();
                out.add(new Slice(from, to, String.format("%02d:00–%02d:00", i * 4, i * 4 + 4)));
            }
            return out;
        }
        int bars = range.equals("week") ? 7 : 6;
        int days = range.equals("week") ? 1 : 5;
        java.time.format.DateTimeFormatter format = java.time.format.DateTimeFormatter.ofPattern("dd.MM");
        for (int i = bars - 1; i >= 0; i--) {
            LocalDate end = today.minusDays((long) i * days);
            LocalDate start = end.minusDays(days - 1L);
            out.add(new Slice(start.atStartOfDay(zone).toInstant().toEpochMilli(), end.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli(),
                    days == 1 ? start.format(format) : start.format(format) + "–" + end.format(format)));
        }
        return out;
    }

    /** Высота столбика 0–3. / The bar height 0–3. */
    static int height(BigDecimal value, BigDecimal max) {
        if (value.signum() <= 0 || max.signum() <= 0) {
            return 0;
        }
        return Math.max(1, value.multiply(BigDecimal.valueOf(3)).divide(max, 0, RoundingMode.HALF_UP).intValue());
    }

    /** owner — чья статистика (админ может смотреть чужую). / owner — whose stats (an admin may view another's). */
    void open(Player viewer, UUID owner, String ownerName, String range, Currency currency, String map) {
        String group = currency.storageGroup(map);
        this.plugin.tasks().async(() -> {
            this.accounts().flush();
            List<Slice> slices = slices(range, System.currentTimeMillis(), ZoneId.systemDefault());
            List<Sum> bars = new ArrayList<>();
            Map<String, BigDecimal> total = new java.util.HashMap<>();
            try {
                for (Slice slice : slices) {
                    Map<String, BigDecimal> flows = this.storage().playerFlows(owner, currency.id(), group, slice.from(), slice.to());
                    flows.forEach((type, value) -> total.merge(type, value.abs(), BigDecimal::add));
                    bars.add(sum(flows));
                }
            } catch (java.sql.SQLException exception) {
                this.send(viewer, "error", "%error%", exception.getMessage());
                return;
            }
            Map<String, BigDecimal> folded = fold(total);
            BigDecimal balance = this.accounts().balance(owner, currency, group);
            this.plugin.tasks().player(viewer, () -> this.show(viewer, owner, ownerName, range, currency, map, slices, bars, folded, balance));
        });
    }

    private void show(Player viewer, UUID owner, String ownerName, String range, Currency currency, String map, List<Slice> slices, List<Sum> bars,
            Map<String, BigDecimal> total, BigDecimal balance) {
        Menu menu = new Menu(6, this.plugin.lang().get(viewer, "ms-title", "%player%", ownerName, "%range%", this.plugin.lang().get(viewer, "ms-" + range))).backAt(27, 18);
        Sum all = sum(total);
        String mapName = this.mapName(currency, map, viewer);
        menu.set(4, Menu.head(owner, this.plugin.lang().get(viewer, "ms-total", "%map%", mapName), this.lines(viewer, "ms-total-lore",
                "%in%", currency.format(all.in()), "%out%", currency.format(all.out()), "%net%", signed(currency, all.net()), "%balance%", currency.format(balance))), null);
        Material[] icons = {Material.SUNFLOWER, Material.CLOCK, Material.FILLED_MAP};
        for (int i = 0; i < 3; i++) {
            String other = RANGES.get(i);
            ItemStack icon = Menu.item(icons[i], Text.color(other.equals(range) ? "&a▶ " : "&e") + this.plugin.lang().get(viewer, "ms-" + other), List.of());
            menu.set(i, icon, click -> this.open(click.player(), owner, ownerName, other, currency, map));
        }
        List<Currency> currencies = new ArrayList<>(this.plugin.service().currencyManager().all());
        if (currencies.size() > 1) {
            menu.set(6, Menu.item(Material.GOLD_INGOT, this.plugin.lang().get(viewer, "ms-currency", "%currency%", currency.namePlural()), List.of()), click ->
                    this.open(click.player(), owner, ownerName, range, currencies.get((currencies.indexOf(currency) + 1) % currencies.size()), map));
        }
        List<String> maps = this.realMaps();
        if (currency.perWorldGroup() && maps.size() > 1) {
            menu.set(7, Menu.item(Material.MAP, this.plugin.lang().get(viewer, "ms-map", "%map%", mapName), List.of()), click ->
                    this.open(click.player(), owner, ownerName, range, currency, maps.get((maps.indexOf(map) + 1) % maps.size())));
        }
        menu.set(8, Menu.item(Material.BARRIER, this.plugin.lang().get(viewer, "ah-close"), List.of()), click -> click.player().closeInventory());
        BigDecimal max = bars.stream().map(sum -> sum.in().max(sum.out())).max(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
        int first = 1;
        for (int i = 0; i < bars.size(); i++) {
            Sum bar = bars.get(i);
            int column = first + i;
            List<String> lore = this.lines(viewer, "ms-bar-lore", "%in%", currency.format(bar.in()), "%out%", currency.format(bar.out()), "%net%", signed(currency, bar.net()));
            boolean plus = bar.net().signum() >= 0;
            int height = height(bar.in().max(bar.out()), max);
            for (int row = 0; row < 3; row++) {
                Material glass = row >= height ? Material.LIGHT_GRAY_STAINED_GLASS_PANE : plus ? Material.LIME_STAINED_GLASS_PANE : Material.RED_STAINED_GLASS_PANE;
                menu.set((3 - row) * 9 + column, Menu.item(glass, Text.color("&f" + slices.get(i).label()), lore), null);
            }
        }
        this.row(viewer, menu, 37, currency, total, 1, Material.LIME_DYE);
        this.row(viewer, menu, 46, currency, total, -1, Material.RED_DYE);
        menu.set(36, Menu.item(Material.EMERALD, this.plugin.lang().get(viewer, "ms-from"), List.of()), null);
        menu.set(45, Menu.item(Material.REDSTONE, this.plugin.lang().get(viewer, "ms-to"), List.of()), null);
        menu.set(53, Menu.item(Material.WRITABLE_BOOK, this.plugin.lang().get(viewer, "action-history"), List.of()), click -> this.plugin.tasks().async(() ->
                com.igrobar.ibeconomy.feature.HistoryMenu.open(this.plugin, click.player(), owner, ownerName, currency, 0)));
        menu.open(viewer);
    }

    /** Семь главных источников или трат. / The seven biggest sources or expenses. */
    private void row(Player viewer, Menu menu, int from, Currency currency, Map<String, BigDecimal> total, int direction, Material icon) {
        String language = this.plugin.lang().languageOf(viewer);
        Sum all = sum(total);
        BigDecimal whole = direction > 0 ? all.in() : all.out();
        List<Map.Entry<String, BigDecimal>> list = new ArrayList<>(total.entrySet().stream().filter(e -> direction(e.getKey()) == direction && e.getValue().signum() > 0)
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed()).toList());
        for (int i = 0; i < Math.min(7, list.size()); i++) {
            BigDecimal value = list.get(i).getValue();
            String name = this.plugin.lang().raw(language, "tx-" + list.get(i).getKey().toLowerCase(Locale.ROOT));
            int percent = whole.signum() == 0 ? 0 : value.multiply(BigDecimal.valueOf(100)).divide(whole, 0, RoundingMode.HALF_UP).intValue();
            menu.set(from + i, Menu.item(icon(list.get(i).getKey(), icon), Text.color((direction > 0 ? "&a" : "&c") + name),
                    List.of(Text.color("&f" + currency.format(value) + " &7(" + percent + "%)"))), null);
        }
    }

    /** Свой значок у каждого вида операций. / Every operation type has its own icon. */
    static Material icon(String type, Material fallback) {
        return switch (type) {
            case "SELL" -> Material.HOPPER;
            case "CHEST_SELL" -> Material.BARREL;
            case "TRADER_SELL", "TRADER_BUY" -> Material.VILLAGER_SPAWN_EGG;
            case "SIGN_SELL", "SIGN_BUY" -> Material.OAK_SIGN;
            case "EARN" -> Material.IRON_PICKAXE;
            case "JOB" -> Material.LEATHER_CHESTPLATE;
            case "QUEST" -> Material.BOOK;
            case "PASS" -> Material.NETHER_STAR;
            case "DAILY" -> Material.CHEST;
            case "VOTE" -> Material.BELL;
            case "ACHIEVEMENT" -> Material.GOLDEN_HELMET;
            case "COLLECTION" -> Material.ITEM_FRAME;
            case "CONTRACT" -> Material.LECTERN;
            case "PAY_IN", "PAY_OUT" -> Material.PLAYER_HEAD;
            case "CASE_WIN", "CASE_OPEN", "CASE_REFUND" -> Material.ENDER_CHEST;
            case "CASINO_WIN", "CASINO_BET", "HOUSE_WIN", "HOUSE_BET", "CASINO_REFUND" -> Material.GOLD_NUGGET;
            case "AUCTION_SELL", "AUCTION_BUY", "AUCTION_FEE" -> Material.ANVIL;
            case "AUCTION_BID", "AUCTION_REFUND" -> Material.GOLDEN_AXE;
            case "MARKET_SELL", "MARKET_BUY" -> Material.DIAMOND;
            case "ORDER_SELL", "ORDER_LOCK", "ORDER_REFUND" -> Material.MAP;
            case "TAX", "PAY_TAX" -> Material.SHEARS;
            case "SHOP_BUY" -> Material.PURPLE_SHULKER_BOX;
            case "COMMAND" -> Material.COMMAND_BLOCK;
            case "DEATH_LOSS", "DEATH_GAIN" -> Material.SKELETON_SKULL;
            default -> fallback;
        };
    }

    private static String signed(Currency currency, BigDecimal value) {
        return Text.color(value.signum() < 0 ? "&c−" : "&a+") + currency.format(value.abs());
    }

    private List<String> lines(Player player, String key, Object... placeholders) {
        return List.of(this.plugin.lang().get(player, key, placeholders).split("\n"));
    }

    void open(Player player) {
        String map = this.group(player.getUniqueId());
        this.open(player, player.getUniqueId(), player.getName(), "week", this.plugin.service().currencyManager().primary(),
                this.realMap(map) ? map : this.realMaps().get(0));
    }

    @Override
    public List<BaseCommand> commands() {
        MyStats self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("mystats"), this.commandAliases(List.of("moneystats")), "ibeconomy.mystats") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                String range = "week";
                String map = self.group(player.getUniqueId());
                String other = null;
                for (String arg : args) {
                    String group = MapPick.resolve(this.plugin, arg);
                    if (RANGES.contains(arg.toLowerCase(Locale.ROOT))) {
                        range = arg.toLowerCase(Locale.ROOT);
                    } else if (group != null) {
                        map = group;
                    } else if (sender.hasPermission("ibeconomy.mystats.others")) {
                        other = arg;
                    }
                }
                String chosenRange = range;
                String chosenMap = self.realMap(map) ? map : self.realMaps().get(0);
                Currency currency = this.plugin.service().currencyManager().primary();
                if (other == null) {
                    self.open(player, player.getUniqueId(), player.getName(), chosenRange, currency, chosenMap);
                    return;
                }
                String name = other;
                this.async(() -> {
                    var target = this.plugin.service().find(name);
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", name);
                    } else {
                        self.open(player, target.uuid(), target.name(), chosenRange, currency, chosenMap);
                    }
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> out = new ArrayList<>(RANGES);
                self.realMaps().forEach(map -> out.add(MapPick.shortName(map)));
                if (sender.hasPermission("ibeconomy.mystats.others")) {
                    Bukkit.getOnlinePlayers().forEach(player -> out.add(player.getName()));
                }
                return out;
            }
        });
    }

    /** mystats_&lt;day|week|month&gt;_&lt;in|out|net&gt;[_formatted|_short] — на карте игрока. / on the player's map. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !params.startsWith("mystats_")) {
            return null;
        }
        String[] parts = unstyled(params).split("_");
        if (parts.length != 3 || !RANGES.contains(parts[1])) {
            return null;
        }
        Currency currency = this.plugin.service().currencyManager().primary();
        List<Slice> slices = slices(parts[1], System.currentTimeMillis(), ZoneId.systemDefault());
        try {
            Sum sum = sum(this.storage().playerFlows(player.getUniqueId(), currency.id(), currency.storageGroup(this.group(player.getUniqueId())),
                    slices.get(0).from(), slices.get(slices.size() - 1).to()));
            BigDecimal value = parts[2].equals("in") ? sum.in() : parts[2].equals("out") ? sum.out() : sum.net();
            return style(currency, value, params);
        } catch (java.sql.SQLException exception) {
            return "0";
        }
    }
}

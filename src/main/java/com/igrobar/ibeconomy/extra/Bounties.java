package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

/**
 * Награда за голову: игрок назначает сумму за другого, её получает убийца. Не забрали за срок — деньги возвращаются.
 * Bounties: a player puts money on another one's head, the killer gets it. Not claimed in time — money goes back.
 * Запись: uuid = цель, extra = uuid заказчика, until = срок. / Record: uuid = target, extra = setter, until = expiry.
 */
public final class Bounties extends Feature implements Listener {
    public static final String KIND = "bounty";

    public Bounties(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "bounty";
    }

    List<Rows.Record> all() {
        try {
            return this.storage().records(KIND, null);
        } catch (SQLException exception) {
            return List.of();
        }
    }

    /** Сумма наград за игрока на карте. / Total bounty on a player on a map. */
    BigDecimal total(UUID target, String storageGroup) {
        BigDecimal total = BigDecimal.ZERO;
        try {
            for (Rows.Record record : this.storage().records(KIND, target)) {
                if (storageGroup == null || record.group().equals(storageGroup)) {
                    total = total.add(record.amount());
                }
            }
        } catch (SQLException ignored) {
            // нет данных / no data
        }
        return total;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onDeath(PlayerDeathEvent event) {
        if (!this.enabled) {
            return;
        }
        Player victim = event.getEntity();
        Player killer = victim.getKiller();
        if (killer == null || killer.equals(victim)) {
            return;
        }
        Currency currency = this.currency();
        String storage = currency.storageGroup(this.group(killer.getUniqueId()));
        UUID victimId = victim.getUniqueId();
        UUID killerId = killer.getUniqueId();
        String victimName = victim.getName();
        String killerName = killer.getName();
        this.plugin.tasks().async(() -> {
            BigDecimal won = BigDecimal.ZERO;
            try {
                for (Rows.Record record : this.storage().records(KIND, victimId)) {
                    if (!record.group().equals(storage) || killerId.toString().equals(record.extra())) {
                        continue;
                    }
                    if (this.storage().deleteRecord(record.id())) {
                        this.accounts().deposit(killerId, currency, storage, record.amount(), TxType.BOUNTY_WIN, "bounty", victimId, "bounty on " + victimName);
                        won = won.add(record.amount());
                    }
                }
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("Bounty: " + exception.getMessage());
            }
            if (won.signum() > 0) {
                String amount = currency.format(won);
                this.sayMap(null, "bounty-claimed", "%killer%", killerName, "%player%", victimName, "%amount%", amount);
                this.plugin.notify(IBEconomy.Notice.BOUNTY, "\uD83C\uDFAF " + killerName + " \u2192 " + victimName + ": " + com.igrobar.ibeconomy.util.Text.strip(amount));
            }
        });
    }

    @Override
    public void minute() {
        if (!this.primary()) {
            return;
        }
        try {
            for (Rows.Record record : this.storage().recordsDue(KIND, System.currentTimeMillis())) {
                if (!this.storage().deleteRecord(record.id())) {
                    continue;
                }
                Currency currency = this.currency(record.currency());
                try {
                    UUID setter = UUID.fromString(record.extra());
                    this.accounts().deposit(setter, currency, record.group(), record.amount(), TxType.DEPOSIT, "bounty", record.uuid(), "bounty expired");
                    this.tell(setter, "bounty-expired", "%amount%", currency.format(record.amount()));
                } catch (IllegalArgumentException exception) {
                    this.treasury().collect("bounty", currency, record.group(), record.amount(), "expired");
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Bounty: " + exception.getMessage());
        }
    }

    @Override
    public List<BaseCommand> commands() {
        Bounties bounties = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("bounty"), this.commandAliases(List.of("hunt")), "ibeconomy.bounty") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String action = args.length == 0 ? "list" : args[0].toLowerCase(Locale.ROOT);
                switch (action) {
                    case "set", "add" -> this.set(sender, label, args);
                    case "list", "top" -> this.list(sender, label);
                    default -> this.info(sender, args[0]);
                }
            }

            private void set(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length < 3) {
                    this.send(sender, "usage-bounty", "%label%", label);
                    return;
                }
                if (bounties.blocked(player) || !this.plugin.canSendMoney(player)) {
                    return;
                }
                Currency currency = bounties.currency();
                BigDecimal amount = this.amount(sender, currency, args[2]);
                if (amount == null) {
                    return;
                }
                BigDecimal min = bounties.money("min", "100");
                BigDecimal max = bounties.money("max", "0");
                if (amount.compareTo(min) < 0 || max.signum() > 0 && amount.compareTo(max) > 0) {
                    this.send(sender, "bounty-limits", "%min%", currency.format(min), "%max%", max.signum() > 0 ? currency.format(max) : "∞");
                    return;
                }
                String group = this.plugin.service().groupOf(player.getUniqueId());
                List<String> maps = bounties.list("maps");
                if (!maps.isEmpty() && !bounties.onMap(maps, group)) {
                    this.send(sender, "feature-not-here");
                    return;
                }
                // disabled-maps: здесь награды не ставят (хаб) / no bounties are set here (the hub)
                if (bounties.onMap(bounties.list("disabled-maps"), group)) {
                    this.send(sender, "bounty-map-off", "%map%", bounties.plugin.groupDisplayName(group, player));
                    return;
                }
                String storage = currency.storageGroup(group);
                this.async(() -> {
                    EcoService.OfflineTarget target = this.plugin.service().find(args[1]);
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", args[1]);
                        return;
                    }
                    if (target.uuid().equals(player.getUniqueId())) {
                        this.send(sender, "bounty-self");
                        return;
                    }
                    Player online = Bukkit.getPlayer(target.uuid());
                    if (online != null && online.hasPermission("ibeconomy.bounty.exempt")) {
                        this.send(sender, "bounty-exempt", "%player%", target.name());
                        return;
                    }
                    BigDecimal fee = currency.scale(percent(amount, bounties.money("fee-percent", "5")));
                    BigDecimal cost = amount.add(fee);
                    if (!bounties.accounts().withdraw(player.getUniqueId(), currency, storage, cost, TxType.BOUNTY_SET, player.getName(), target.uuid(),
                            "bounty on " + target.name()).success()) {
                        this.send(sender, "result-not-enough", "%balance%", currency.format(bounties.accounts().balance(player.getUniqueId(), currency, storage)));
                        return;
                    }
                    bounties.treasury().collect("bounty", currency, storage, fee, "bounty fee");
                    long days = Math.max(1, bounties.config.getLong("expire-days", 7));
                    try {
                        bounties.storage().addRecord(KIND, target.uuid(), storage, currency.id(), amount, player.getUniqueId().toString(),
                                System.currentTimeMillis() + days * 86_400_000L);
                    } catch (SQLException exception) {
                        bounties.accounts().deposit(player.getUniqueId(), currency, storage, cost, TxType.DEPOSIT, "refund", null, "bounty failed");
                        this.send(sender, "error", "%error%", exception.getMessage());
                        return;
                    }
                    String total = currency.format(bounties.total(target.uuid(), storage));
                    bounties.sayMap(null, "bounty-set", "%setter%", player.getName(), "%player%", target.name(), "%amount%", currency.format(amount), "%total%", total);
                });
            }

            private void info(CommandSender sender, String name) {
                this.async(() -> {
                    EcoService.OfflineTarget target = this.plugin.service().find(name);
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", name);
                        return;
                    }
                    Currency currency = bounties.currency();
                    this.send(sender, "bounty-info", "%player%", target.name(), "%amount%", currency.format(bounties.total(target.uuid(), null)));
                });
            }

            private void list(CommandSender sender, String label) {
                this.async(() -> {
                    Map<UUID, BigDecimal> totals = new LinkedHashMap<>();
                    // по картам: где выставлена награда (её забирают только там) / per map: where the bounty is (claimed only there)
                    Map<UUID, Map<String, BigDecimal>> byMap = new LinkedHashMap<>();
                    for (Rows.Record record : bounties.all()) {
                        totals.merge(record.uuid(), record.amount(), BigDecimal::add);
                        byMap.computeIfAbsent(record.uuid(), key -> new LinkedHashMap<>()).merge(record.group(), record.amount(), BigDecimal::add);
                    }
                    List<Map.Entry<UUID, BigDecimal>> sorted = new ArrayList<>(totals.entrySet());
                    sorted.sort(Map.Entry.<UUID, BigDecimal>comparingByValue().reversed());
                    Currency currency = bounties.currency();
                    if (sender instanceof Player player && bounties.config.getBoolean("menu", true)) {
                        this.plugin.tasks().player(player, () -> {
                            Menu menu = new Menu(6, this.plugin.lang().get(player, "menu-bounty-title"));
                            int slot = 0;
                            for (Map.Entry<UUID, BigDecimal> entry : sorted) {
                                if (slot >= 45) {
                                    break;
                                }
                                OfflinePlayer target = Bukkit.getOfflinePlayer(entry.getKey());
                                String name = target.getName() == null ? "?" : target.getName();
                                List<String> lore = new ArrayList<>();
                                lore.add(this.plugin.lang().get(player, "menu-bounty-lore", "%amount%", currency.format(entry.getValue())));
                                lore.add(this.plugin.lang().get(player, "menu-bounty-maps"));
                                for (Map.Entry<String, BigDecimal> map : byMap.getOrDefault(entry.getKey(), Map.of()).entrySet()) {
                                    lore.add(this.plugin.lang().get(player, "menu-bounty-map-line", "%map%", this.plugin.groupDisplayName(map.getKey(), player),
                                            "%amount%", currency.format(map.getValue())));
                                }
                                menu.set(slot++, Menu.head(entry.getKey(), this.plugin.lang().get(player, "menu-bounty-entry", "%player%", name), lore), null);
                            }
                            if (slot == 0) {
                                menu.set(22, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "menu-bounty-empty"), List.of()), null);
                            }
                            if (this.plugin.extras().windows().on()) {
                                this.plugin.extras().windows().bountyButton(player, menu, 49);
                            }
                            menu.open(player);
                        });
                        return;
                    }
                    this.send(sender, "bounty-list-header");
                    if (sorted.isEmpty()) {
                        this.raw(sender, "bounty-list-empty");
                    }
                    for (Map.Entry<UUID, BigDecimal> entry : sorted.subList(0, Math.min(10, sorted.size()))) {
                        OfflinePlayer target = Bukkit.getOfflinePlayer(entry.getKey());
                        this.raw(sender, "bounty-list-line", "%player%", target.getName() == null ? "?" : target.getName(), "%amount%", currency.format(entry.getValue()));
                        for (Map.Entry<String, BigDecimal> map : byMap.getOrDefault(entry.getKey(), Map.of()).entrySet()) {
                            this.raw(sender, "menu-bounty-map-line", "%map%", this.plugin.groupDisplayName(map.getKey(), sender instanceof Player p ? p : null),
                                    "%amount%", currency.format(map.getValue()));
                        }
                    }
                    this.raw(sender, "usage-bounty", "%label%", label);
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    List<String> options = new ArrayList<>(List.of("list", "set"));
                    options.addAll(players());
                    return options;
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("set")) {
                    return players();
                }
                return args.length == 3 ? List.of("1000", "5000") : List.of();
            }
        });
    }

    /** %ibeco_bounty% — награда за игрока на его карте (+ _formatted / _short). */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!unstyled(params).equals("bounty") || player == null) {
            return null;
        }
        Currency currency = this.currency();
        return style(currency, this.total(player.getUniqueId(), currency.storageGroup(this.group(player.getUniqueId()))), params);
    }
}

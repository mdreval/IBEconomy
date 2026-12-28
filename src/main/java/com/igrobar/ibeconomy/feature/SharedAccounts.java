package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.EcoService;
import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Общие счета (клан, город, команда): владелец, участники, свой баланс в каждой валюте.
 * Shared accounts (clan, town, team): an owner, members and their own balance in every currency.
 *
 * /account create &lt;name&gt; · /account &lt;name&gt; · /account deposit|withdraw &lt;name&gt; &lt;amount&gt; [currency]
 * /account add|remove &lt;name&gt; &lt;player&gt; · /account delete &lt;name&gt; · /account list
 */
public final class SharedAccounts {
    private static final Pattern NAME = Pattern.compile("[A-Za-z0-9_\\-]{3,24}");
    private final IBEconomy plugin;

    public SharedAccounts(IBEconomy plugin) {
        this.plugin = plugin;
        plugin.tasks().async(() -> {
            try {
                for (UUID id : plugin.service().accounts().storage().allData("shared_owner").keySet()) {
                    plugin.service().accounts().markNoStartingBalance(id);
                }
            } catch (SQLException exception) {
                plugin.getLogger().warning("Could not load shared accounts: " + exception.getMessage());
            }
        });
    }

    /** UUID счёта зависит только от имени. / The account UUID depends only on its name. */
    public static UUID idOf(String name) {
        return UUID.nameUUIDFromBytes(("IBEconomy:shared:" + name.toLowerCase(Locale.ROOT)).getBytes(StandardCharsets.UTF_8));
    }

    private static Set<String> split(String value) {
        Set<String> result = new LinkedHashSet<>();
        if (value != null && !value.isBlank()) {
            result.addAll(Arrays.asList(value.split(",")));
        }
        return result;
    }

    private record Info(UUID id, String name, UUID owner, Set<String> members) {
        boolean member(UUID player) {
            return this.owner.equals(player) || this.members.contains(player.toString());
        }
    }

    private Info info(String name) throws SQLException {
        UUID id = idOf(name);
        this.plugin.service().accounts().markNoStartingBalance(id);
        var storage = this.plugin.service().accounts().storage();
        String owner = storage.getData(id, "shared_owner");
        if (owner == null) {
            return null;
        }
        return new Info(id, storage.getData(id, "shared_name"), UUID.fromString(owner), split(storage.getData(id, "shared_members")));
    }

    private void link(UUID player, String name, boolean add) throws SQLException {
        var storage = this.plugin.service().accounts().storage();
        Set<String> names = split(storage.getData(player, "shared_accounts"));
        names.removeIf(each -> each.equalsIgnoreCase(name));
        if (add) {
            names.add(name);
        }
        storage.setData(player, "shared_accounts", names.isEmpty() ? null : String.join(",", names));
    }

    /** 1.5.7: счёт для окна. / An account for the window. */
    public record View(String name, UUID ownerId, String owner, java.util.Map<UUID, String> members, java.util.Map<Currency, BigDecimal> balances) {
    }

    /** Счета игрока (в фоне): участники и сколько лежит на этой карте. / The player's accounts (background): members and what is there on this map. */
    public static List<View> of(IBEconomy plugin, Player player) {
        List<View> list = new ArrayList<>();
        EcoService service = plugin.service();
        var storage = service.accounts().storage();
        String group = service.groupOf(player.getUniqueId());
        try {
            for (String name : split(storage.getData(player.getUniqueId(), "shared_accounts"))) {
                UUID id = idOf(name);
                service.accounts().markNoStartingBalance(id);
                String owner = storage.getData(id, "shared_owner");
                if (owner == null) {
                    continue;
                }
                java.util.Map<UUID, String> members = new java.util.LinkedHashMap<>();
                for (String member : split(storage.getData(id, "shared_members"))) {
                    members.put(UUID.fromString(member), known(service, UUID.fromString(member)));
                }
                java.util.Map<Currency, BigDecimal> balances = new java.util.LinkedHashMap<>();
                for (Currency currency : service.currencyManager().all()) {
                    if (currency.permission() == null || player.hasPermission(currency.permission())) {
                        balances.put(currency, service.accounts().balance(id, currency, group));
                    }
                }
                list.add(new View(name, UUID.fromString(owner), known(service, UUID.fromString(owner)), members, balances));
            }
        } catch (SQLException | IllegalArgumentException exception) {
            plugin.getLogger().warning("Shared accounts: " + exception.getMessage());
        }
        return list;
    }

    private static String known(EcoService service, UUID uuid) {
        String name = service.nameOf(uuid);
        return name == null ? uuid.toString().substring(0, 8) : name;
    }

    public BaseCommand command(String commandName, List<String> aliases) {
        SharedAccounts self = this;
        return new BaseCommand(this.plugin, commandName, aliases, "ibeconomy.account") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0 && com.igrobar.ibeconomy.extra.Windows.show(this.plugin, player, "account", "")) {
                    return; // 1.5.7
                }
                if (args.length == 0) {
                    this.send(sender, "usage-account", "%label%", label);
                    return;
                }
                this.async(() -> {
                    try {
                        self.handle(this, player, label, args);
                    } catch (SQLException exception) {
                        this.send(sender, "error", "%error%", exception.getMessage());
                    }
                });
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return List.of("create", "deposit", "withdraw", "add", "remove", "delete", "list");
                }
                if (args.length == 3 && (args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("remove"))) {
                    return players();
                }
                if (args.length == 4) {
                    return this.currencyIds(sender);
                }
                return List.of();
            }
        };
    }

    private void handle(BaseCommand command, Player player, String label, String[] args) throws SQLException {
        var lang = this.plugin.lang();
        EcoService service = this.plugin.service();
        UUID me = player.getUniqueId();
        String action = args[0].toLowerCase(Locale.ROOT);
        switch (action) {
            case "list" -> {
                String names = this.plugin.service().accounts().storage().getData(me, "shared_accounts");
                lang.send(player, "account-list", "%list%", names == null ? "-" : names.replace(",", ", "));
            }
            case "create" -> {
                if (args.length < 2 || !NAME.matcher(args[1]).matches()) {
                    lang.send(player, "account-bad-name");
                    return;
                }
                String owned = this.plugin.service().accounts().storage().getData(me, "shared_owned");
                int count = owned == null ? 0 : Integer.parseInt(owned);
                int max = this.plugin.settings().sharedMaxPerPlayer;
                if (count >= max && !player.hasPermission("ibeconomy.admin")) {
                    lang.send(player, "account-limit", "%max%", String.valueOf(max));
                    return;
                }
                if (this.info(args[1]) != null) {
                    lang.send(player, "account-exists", "%name%", args[1]);
                    return;
                }
                UUID id = idOf(args[1]);
                var storage = service.accounts().storage();
                storage.setData(id, "shared_owner", me.toString());
                storage.setData(id, "shared_name", args[1]);
                storage.setData(me, "shared_owned", String.valueOf(count + 1));
                service.accounts().setHiddenFromTop(id, true);
                this.link(me, args[1], true);
                lang.send(player, "account-created", "%name%", args[1], "%label%", label);
            }
            case "deposit", "withdraw" -> {
                if (args.length < 3) {
                    lang.send(player, "usage-account", "%label%", label);
                    return;
                }
                Info info = this.info(args[1]);
                if (info == null || !info.member(me)) {
                    lang.send(player, "account-not-member", "%name%", args[1]);
                    return;
                }
                if (this.plugin.guard() != null && this.plugin.guard().blocked(player)) {
                    return;
                }
                if (args[0].equalsIgnoreCase("deposit") && !this.plugin.canSendMoney(player)) {
                    return;
                }
                Currency currency = args.length > 3 ? service.currencyManager().get(args[3]) : service.currencyManager().primary();
                if (currency == null || !(currency.permission() == null || player.hasPermission(currency.permission()))) {
                    lang.send(player, "unknown-currency", "%input%", args.length > 3 ? args[3] : "?", "%currencies%", String.join(", ", service.currencyManager().ids()));
                    return;
                }
                BigDecimal amount = currency.scale(com.igrobar.ibeconomy.util.Money.parse(args[2]) == null ? BigDecimal.ZERO : com.igrobar.ibeconomy.util.Money.parse(args[2]));
                if (amount.signum() <= 0) {
                    lang.send(player, "invalid-amount", "%input%", args[2]);
                    return;
                }
                String group = service.groupOf(me);
                boolean in = action.equals("deposit");
                UUID from = in ? me : info.id();
                UUID to = in ? info.id() : me;
                EconomyResult result = service.accounts().transfer(from, to, currency, group, group, amount, BigDecimal.ZERO,
                        (in ? "to account " : "from account ") + info.name() + " by " + player.getName());
                if (!result.success()) {
                    lang.send(player, result.status() == EconomyResult.Status.NOT_ENOUGH ? (in ? "result-not-enough" : "account-not-enough") : "result-failed",
                            "%balance%", currency.format(result.balance()), "%error%", result.status().name());
                    return;
                }
                BigDecimal now = service.accounts().balance(info.id(), currency, group);
                lang.send(player, in ? "account-deposited" : "account-withdrawn", "%amount%", currency.format(amount), "%name%", info.name(),
                        "%balance%", currency.format(now));
            }
            case "add", "remove" -> {
                if (args.length < 3) {
                    lang.send(player, "usage-account", "%label%", label);
                    return;
                }
                Info info = this.info(args[1]);
                if (info == null || !info.owner().equals(me)) {
                    lang.send(player, "account-not-owner", "%name%", args[1]);
                    return;
                }
                EcoService.OfflineTarget target = service.find(args[2]);
                if (target == null || target.uuid().equals(me)) {
                    lang.send(player, "player-not-found", "%player%", args[2]);
                    return;
                }
                Set<String> members = new LinkedHashSet<>(info.members());
                boolean add = action.equals("add");
                if (add) {
                    members.add(target.uuid().toString());
                } else {
                    members.remove(target.uuid().toString());
                }
                service.accounts().storage().setData(info.id(), "shared_members", members.isEmpty() ? null : String.join(",", members));
                this.link(target.uuid(), info.name(), add);
                lang.send(player, add ? "account-member-added" : "account-member-removed", "%player%", target.name(), "%name%", info.name());
                Player online = Bukkit.getPlayer(target.uuid());
                if (online != null && add) {
                    lang.send(online, "account-you-added", "%name%", info.name(), "%player%", player.getName());
                }
            }
            case "delete" -> {
                Info info = args.length < 2 ? null : this.info(args[1]);
                if (info == null || !(info.owner().equals(me) || player.hasPermission("ibeconomy.admin"))) {
                    lang.send(player, "account-not-owner", "%name%", args.length < 2 ? "?" : args[1]);
                    return;
                }
                for (Currency currency : service.currencyManager().all()) {
                    for (String group : service.accounts().storage().groupsOf(currency.id())) {
                        if (service.accounts().balance(info.id(), currency, group).signum() > 0) {
                            lang.send(player, "account-not-empty", "%name%", info.name());
                            return;
                        }
                    }
                }
                var storage = service.accounts().storage();
                for (String member : info.members()) {
                    this.link(UUID.fromString(member), info.name(), false);
                }
                this.link(info.owner(), info.name(), false);
                String owned = storage.getData(info.owner(), "shared_owned");
                storage.setData(info.owner(), "shared_owned", String.valueOf(Math.max(0, (owned == null ? 1 : Integer.parseInt(owned)) - 1)));
                storage.setData(info.id(), "shared_owner", null);
                storage.setData(info.id(), "shared_members", null);
                storage.setData(info.id(), "shared_name", null);
                lang.send(player, "account-deleted", "%name%", info.name());
            }
            default -> {
                Info info = this.info(args[0]);
                if (info == null || !(info.member(me) || player.hasPermission("ibeconomy.admin"))) {
                    lang.send(player, "account-not-member", "%name%", args[0]);
                    return;
                }
                String group = service.groupOf(me);
                List<String> balances = new ArrayList<>();
                for (Currency currency : service.currencyManager().all()) {
                    balances.add(currency.format(service.accounts().balance(info.id(), currency, group)));
                }
                List<String> members = new ArrayList<>();
                for (String member : info.members()) {
                    OfflinePlayer offline = Bukkit.getOfflinePlayer(UUID.fromString(member));
                    members.add(offline.getName() == null ? member.substring(0, 8) : offline.getName());
                }
                OfflinePlayer owner = Bukkit.getOfflinePlayer(info.owner());
                lang.send(player, "account-info", "%name%", info.name(), "%owner%", owner.getName() == null ? "?" : owner.getName(),
                        "%members%", members.isEmpty() ? "-" : String.join(", ", members), "%balances%", String.join(", ", balances),
                        "%map%", this.plugin.groupDisplayName(group, player));
            }
        }
    }
}

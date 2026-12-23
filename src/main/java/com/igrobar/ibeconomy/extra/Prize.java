package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.1: награда достижений, коллекций, контрактов и вайпа: деньги, предметы, команды. Игрок не в сети — деньги приходят сразу,
 * а предметы и команды ждут, пока игрок зайдёт на карту приза.
 * 1.5.1: a prize of achievements, collections, contracts, the live auction and wipes: money, items, commands. Money comes at once;
 * items and commands wait until the player enters the prize's map.
 */
public record Prize(BigDecimal money, String currency, List<String> items, List<String> commands, String text) {
    static final Prize NONE = new Prize(BigDecimal.ZERO, "", List.of(), List.of(), "");
    private static final String QUEUE = "prize_commands";
    static final String REASON = "ah-reason-prize";
    private static final String MARK = "\u0001";

    static Prize read(ConfigurationSection section) {
        if (section == null) {
            return NONE;
        }
        BigDecimal money = Money.parse(section.getString("money", "0"));
        return new Prize(money == null ? BigDecimal.ZERO : money, section.getString("currency", ""), section.getStringList("items"),
                section.getStringList("commands"), section.getString("text", ""));
    }

    boolean empty() {
        return this.money.signum() <= 0 && this.items.isEmpty() && this.commands.isEmpty();
    }

    Currency currencyOf(IBEconomy plugin) {
        Currency chosen = this.currency.isBlank() ? null : plugin.service().currencyManager().get(this.currency);
        return chosen == null ? plugin.service().currencyManager().primary() : chosen;
    }

    /** «500$, обычный ключ». / "500$, a common key". */
    String describe(IBEconomy plugin, CommandSender viewer) {
        List<String> parts = new ArrayList<>();
        if (this.money.signum() > 0) {
            parts.add(this.currencyOf(plugin).format(this.money));
        }
        for (String item : this.items) {
            ItemStack stack = Cases.safeItem(item);
            if (stack != null) {
                parts.add(Auction.itemName(stack) + (stack.getAmount() > 1 ? " x" + stack.getAmount() : ""));
            }
        }
        if (!this.text.isBlank()) {
            parts.add(plugin.extras().shop().localize(this.text, viewer));
        } else if (!this.commands.isEmpty()) {
            parts.add(plugin.lang().get(viewer, "q-bonus"));
        }
        return parts.isEmpty() ? "-" : String.join("&7, &f".replace('&', '§'), parts);
    }

    /** Выдать на карте group (вызывать не в основном потоке). / Give on map group (call off the main thread). */
    void give(IBEconomy plugin, UUID uuid, String name, String group, TxType type, String reason) {
        if (this.money.signum() > 0) {
            Currency paid = this.currencyOf(plugin);
            var result = plugin.service().accounts().deposit(uuid, paid, paid.storageGroup(group), paid.scale(this.money), type, "server", null, reason);
            if (!result.success()) {
                plugin.getLogger().warning(reason + ": could not pay " + this.money + " to " + name);
            }
        }
        Player player = Bukkit.getPlayer(uuid);
        // приз выдаётся на своей карте: в хабе или на другой карте он ждёт / a prize is given on its map: in the hub or elsewhere it waits
        boolean here = player != null && group.equalsIgnoreCase(plugin.service().groupOf(uuid));
        for (String line : this.items) {
            ItemStack item = Cases.safeItem(line);
            if (item == null) {
                continue;
            }
            if (here) {
                plugin.extras().auction().giveBack(player, group, item, REASON);
            } else {
                plugin.extras().auction().addMail(uuid, group, Signs.encode(item), "server", REASON);
            }
        }
        if (!this.commands.isEmpty()) {
            List<String> ready = this.commands.stream().map(command -> command.replace("%map%", MapPick.shortName(group))).toList();
            if (here) {
                run(plugin, player, ready);
            } else {
                this.queue(plugin, uuid, name, group, ready, reason);
            }
        }
        if (player == null && plugin.network() != null && !(this.items.isEmpty() && this.commands.isEmpty())) {
            plugin.network().wake(uuid); // игрок может быть на другом сервере сети — тот выдаст сразу / may be on another server — it will give it at once
        }
        if (player != null && !here && !(this.items.isEmpty() && this.commands.isEmpty())) {
            plugin.lang().send(player, "prize-waits", "%map%", plugin.groupDisplayName(group, player));
        }
    }

    private void queue(IBEconomy plugin, UUID uuid, String name, String group, List<String> commands, String reason) {
        var shared = plugin.extras().prizes();
        if (shared != null) {
            // в сети у каждого приза своя строка: выдаст её ровно один сервер / in a network every prize has its own row: exactly one server gives it
            shared.keep(uuid + ":" + UUID.randomUUID(), new String[] {String.join("\n", commands.stream().map(command -> MARK + group + MARK + command).toList())});
            return;
        }
        synchronized (Prize.class) {
            try {
                MapFeature data = plugin.extras().achievements(); // длинные данные по частям / long data in parts
                String queued = data.longData(uuid, QUEUE);
                String lines = String.join("\n", commands.stream().map(command -> MARK + group + MARK + command).toList());
                data.longData(uuid, QUEUE, (queued == null || queued.isBlank() ? "" : queued + "\n") + lines);
            } catch (RuntimeException exception) {
                plugin.getLogger().warning(reason + ": " + exception.getMessage() + " — not given to " + name + ": " + commands);
            }
        }
    }

    private static void run(IBEconomy plugin, Player player, List<String> commands) {
        String name = player.getName();
        String uuid = player.getUniqueId().toString();
        plugin.tasks().global(() -> commands.forEach(command -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(),
                (command.startsWith("/") ? command.substring(1) : command).replace("%player%", name).replace("%uuid%", uuid))));
    }

    /** Карта строки очереди, "" — любая. / The map of a queued line, "" — any. */
    static String mapOf(String line) {
        int end = line.startsWith(MARK) ? line.indexOf(MARK, MARK.length()) : -1;
        return end < 0 ? "" : line.substring(MARK.length(), end);
    }

    static String commandOf(String line) {
        int end = line.startsWith(MARK) ? line.indexOf(MARK, MARK.length()) : -1;
        return end < 0 ? line : line.substring(end + MARK.length());
    }

    /**
     * Игрок вошёл на сервер или на карту: выдать призы этой карты (через 4 с, когда плагин инвентарей уже загрузил свой).
     * The player joined or entered a map: give this map's prizes (in 4 s, when the inventories plugin has loaded its own).
     */
    public static void arrived(IBEconomy plugin, Player player) {
        plugin.tasks().playerLater(player, () -> {
            String here = plugin.service().groupOf(player);
            plugin.extras().auction().claimPrizes(player, here);
            plugin.tasks().async(() -> commands(plugin, player, here));
        }, 80L);
    }

    private static void commands(IBEconomy plugin, Player player, String here) {
        List<String> now = new ArrayList<>();
        List<String> later = new ArrayList<>();
        var shared = plugin.extras().prizes();
        if (shared != null && player.isOnline()) {
            for (String id : shared.ids()) {
                String[] waiting = id.startsWith(player.getUniqueId() + ":") ? shared.get(id) : null;
                if (waiting == null) {
                    continue;
                }
                String map = mapOf(waiting[0]);
                if (map.isEmpty() || map.equalsIgnoreCase(here)) {
                    String[] mine = shared.take(id);
                    if (mine != null) {
                        for (String line : mine[0].split("\n")) {
                            now.add(commandOf(line));
                        }
                    }
                }
            }
            if (!now.isEmpty()) {
                run(plugin, player, List.copyOf(now));
                plugin.lang().send(player, "prize-given");
                now.clear();
            }
        }
        synchronized (Prize.class) {
            MapFeature data = plugin.extras().achievements();
            String queued = data.longData(player.getUniqueId(), QUEUE);
            if (queued == null || queued.isBlank() || !player.isOnline()) {
                return;
            }
            for (String line : queued.split("\n")) {
                String map = mapOf(line);
                if (map.isEmpty() || map.equalsIgnoreCase(here)) {
                    now.add(commandOf(line));
                } else {
                    later.add(line);
                }
            }
            if (now.isEmpty()) {
                return;
            }
            data.longData(player.getUniqueId(), QUEUE, later.isEmpty() ? null : String.join("\n", later));
        }
        run(plugin, player, now);
        plugin.lang().send(player, "prize-given");
    }
}

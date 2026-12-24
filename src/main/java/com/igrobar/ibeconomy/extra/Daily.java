package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Ежедневная награда с серией: каждый день подряд сумма растёт, пропуск сбрасывает серию.
 * Daily reward with a streak: the amount grows every day in a row, missing a day resets the streak.
 * Данные: player_data "daily" = "время;серия". / Data: "time;streak".
 */
public final class Daily extends Feature {
    private final Map<UUID, long[]> cache = new ConcurrentHashMap<>();

    public Daily(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        this.cache.remove(uuid);
    }

    @Override
    protected String path() {
        return "daily";
    }

    /** [время последней награды, серия]. / [last claim time, streak]. */
    long[] state(UUID uuid) {
        return this.cache.computeIfAbsent(uuid, key -> {
            String value = this.data(key, "daily");
            if (value == null) {
                return new long[] {0, 0};
            }
            String[] parts = value.split(";");
            return new long[] {number(parts[0], 0), parts.length > 1 ? number(parts[1], 0) : 0};
        });
    }

    long cooldown() {
        return Math.max(1, this.config.getLong("cooldown-hours", 20)) * 3_600_000L;
    }

    long waitLeft(UUID uuid) {
        long[] state = this.state(uuid);
        return state[0] + this.cooldown() - System.currentTimeMillis();
    }

    /** Сколько дадут за серию streak с учётом прав игрока. / Amount for a streak including permissions. */
    BigDecimal amount(Player player, long streak) {
        BigDecimal base = this.money("amount", "100");
        BigDecimal bonus = this.money("streak-bonus", "50");
        long max = Math.max(1, this.config.getLong("max-streak", 7));
        BigDecimal value = base.add(bonus.multiply(BigDecimal.valueOf(Math.min(streak, max) - 1)));
        BigDecimal multiplier = BigDecimal.ONE;
        ConfigurationSection multipliers = this.config.getConfigurationSection("multipliers");
        if (multipliers != null) {
            for (String permission : multipliers.getKeys(true)) {
                if (multipliers.isConfigurationSection(permission) || !player.hasPermission(permission)) {
                    continue;
                }
                BigDecimal candidate = this.money(multipliers, permission, "1");
                if (candidate.compareTo(multiplier) > 0) {
                    multiplier = candidate;
                }
            }
        }
        return value.multiply(multiplier);
    }

    @Override
    public void join(Player player) {
        this.plugin.tasks().async(() -> {
            this.cache.remove(player.getUniqueId());
            if (this.config.getBoolean("remind-on-join", true) && this.waitLeft(player.getUniqueId()) <= 0) {
                this.send(player, "daily-ready");
            }
        });
    }

    @Override
    public List<BaseCommand> commands() {
        Daily daily = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("daily"), this.commandAliases(List.of("reward")), "ibeconomy.daily") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                String group = this.plugin.service().groupOf(player.getUniqueId());
                if (daily.onMap(daily.list("disabled-maps"), group)) {
                    this.send(sender, "feature-not-here");
                    return;
                }
                Currency currency = daily.currency();
                if (!currency.perWorldGroup()) {
                    // общая валюта (рубины) — карта не важна / global currency — the map does not matter
                    this.async(() -> daily.claim(player, group));
                    return;
                }
                List<String> maps = daily.rewardMaps();
                if (args.length >= 1 && !maps.isEmpty()) {
                    String wanted = daily.resolve(args[0]);
                    if (!maps.contains(wanted)) {
                        this.send(sender, "daily-map-unknown", "%map%", args[0], "%maps%", daily.mapList(maps, sender));
                        return;
                    }
                    this.async(() -> daily.claim(player, wanted));
                    return;
                }
                if (maps.isEmpty() || maps.contains(group)) {
                    this.async(() -> daily.claim(player, group));
                    return;
                }
                if (!daily.config.getBoolean("choose-map", true)) {
                    this.send(sender, "feature-not-here");
                    return;
                }
                // хаб: игрок выбирает карту кнопками / hub: the player picks a map with buttons
                daily.offerMaps(player, label, maps);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length != 1) {
                    return List.of();
                }
                List<String> names = new ArrayList<>();
                for (String map : daily.rewardMaps()) {
                    names.add(daily.shortName(map));
                }
                return names;
            }
        });
    }

    /**
     * Карты, куда можно получить награду: reward-maps или все карты из world-groups, без hub-maps и disabled-maps.
     * Пусто — карта не выбирается (сервер без карт).
     * Maps the reward can go to: reward-maps or every world-groups map, without hub-maps and disabled-maps.
     * Empty — no map choice (a server without maps).
     */
    List<String> rewardMaps() {
        var groups = this.plugin.service().groups();
        List<String> source = new ArrayList<>();
        List<String> configured = this.list("reward-maps");
        if (!configured.isEmpty()) {
            for (String entry : configured) {
                source.add(this.resolve(entry));
            }
        } else {
            source.addAll(groups.asMap().keySet());
        }
        List<String> excluded = new ArrayList<>();
        for (String entry : this.list("hub-maps")) {
            excluded.add(this.resolve(entry));
        }
        for (String entry : this.list("disabled-maps")) {
            excluded.add(this.resolve(entry));
        }
        List<String> result = new ArrayList<>();
        for (String map : source) {
            if (!excluded.contains(map) && !result.contains(map)) {
                result.add(map);
            }
        }
        return result;
    }

    /** Группа по имени, короткому имени или миру. / Group by name, short name or world. */
    String resolve(String input) {
        String resolved = this.plugin.service().groups().resolve(input);
        return resolved == null ? input.toLowerCase(java.util.Locale.ROOT) : resolved;
    }

    /** survival_group → survival (для команды) / for the command. */
    String shortName(String group) {
        return group.endsWith("_group") ? group.substring(0, group.length() - "_group".length()) : group;
    }

    String mapList(List<String> maps, CommandSender viewer) {
        List<String> names = new ArrayList<>();
        for (String map : maps) {
            names.add(this.plugin.groupDisplayName(map, viewer));
        }
        return String.join(", ", names);
    }

    /** Кнопки выбора карты. / Map choice buttons. */
    void offerMaps(Player player, String label, List<String> maps) {
        if (this.waitLeft(player.getUniqueId()) > 0) {
            this.send(player, "daily-wait", "%time%", duration(this.waitLeft(player.getUniqueId())));
            return;
        }
        this.send(player, "daily-choose-map");
        List<net.md_5.bungee.api.chat.BaseComponent> line = new ArrayList<>();
        for (String map : maps) {
            if (!line.isEmpty()) {
                line.add(new net.md_5.bungee.api.chat.TextComponent(" "));
            }
            String name = this.plugin.groupDisplayName(map, player);
            net.md_5.bungee.api.chat.TextComponent button = new net.md_5.bungee.api.chat.TextComponent(
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.plugin.lang().get(player, "daily-map-button", "%map%", name)));
            button.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND,
                    "/" + label + " " + this.shortName(map)));
            button.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                    new net.md_5.bungee.api.chat.hover.content.Text(this.plugin.lang().get(player, "daily-map-hover", "%map%", name))));
            line.add(button);
        }
        player.spigot().sendMessage(line.toArray(new net.md_5.bungee.api.chat.BaseComponent[0]));
    }

    synchronized void claim(Player player, String group) {
        UUID uuid = player.getUniqueId();
        long left = this.waitLeft(uuid);
        if (left > 0) {
            this.send(player, "daily-wait", "%time%", duration(left));
            return;
        }
        long[] state = this.state(uuid);
        long now = System.currentTimeMillis();
        long reset = Math.max(1, this.config.getLong("reset-after-hours", 48)) * 3_600_000L;
        long streak = state[0] > 0 && now - state[0] <= reset ? state[1] + 1 : 1;
        Currency currency = this.currency();
        BigDecimal amount = currency.scale(this.amount(player, streak));
        if (!this.accounts().deposit(uuid, currency, currency.storageGroup(group), amount, TxType.DAILY, "daily", null, "daily day " + streak).success()) {
            this.send(player, "result-failed", "%error%", "deposit");
            return;
        }
        state[0] = now;
        state[1] = streak;
        this.data(uuid, "daily", now + ";" + streak);
        this.plugin.extras().quests().progress(uuid, "daily", null, 1);
        this.plugin.extras().achievements().reach(uuid, group, "daily-streak", streak); // 1.5.1
        if (!this.plugin.extras().winScreen().money(uuid, "daily", currency, amount)) {
            this.send(player, "daily-claimed", "%amount%", currency.format(amount), "%streak%", String.valueOf(streak));
        }
        if (currency.perWorldGroup()) {
            this.send(player, "daily-claimed-map", "%map%", this.plugin.groupDisplayName(currency.storageGroup(group), player));
        }
        this.milestone(player, group, streak);
    }

    /**
     * 1.4.5: награды за серию: milestones: {7: {amount: 1000, currency: "", commands: [...]}}. Выдаются в день серии N.
     * 1.4.5: streak rewards: given on streak day N.
     */
    private void milestone(Player player, String group, long streak) {
        org.bukkit.configuration.ConfigurationSection section = this.config.getConfigurationSection("milestones." + streak);
        if (section == null) {
            return;
        }
        Currency currency = this.currency(section.getString("currency", "").isBlank() ? null : section.getString("currency"));
        BigDecimal amount = currency.scale(this.money(section, "amount", "0"));
        if (amount.signum() > 0) {
            this.accounts().deposit(player.getUniqueId(), currency, currency.storageGroup(group), amount, TxType.DAILY, "daily", null,
                    "daily streak " + streak);
        }
        for (String command : section.getStringList("commands")) {
            String filled = command.replace("%player%", player.getName()).replace("%streak%", String.valueOf(streak));
            this.plugin.tasks().global(() -> org.bukkit.Bukkit.dispatchCommand(org.bukkit.Bukkit.getConsoleSender(), filled));
        }
        this.send(player, "daily-milestone", "%streak%", String.valueOf(streak), "%amount%", amount.signum() > 0 ? currency.format(amount) : "-");
        if (section.getBoolean("broadcast", false)) {
            for (Player online : org.bukkit.Bukkit.getOnlinePlayers()) {
                if (online != player) {
                    this.send(online, "daily-milestone-broadcast", "%player%", player.getName(), "%streak%", String.valueOf(streak));
                }
            }
        }
    }

    /** %ibeco_daily_streak%, %ibeco_daily_ready%, %ibeco_daily_next%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("daily_") || player == null) {
            return null;
        }
        UUID uuid = player.getUniqueId();
        return switch (params) {
            case "daily_streak" -> {
                long[] state = this.state(uuid);
                long reset = Math.max(1, this.config.getLong("reset-after-hours", 48)) * 3_600_000L;
                yield String.valueOf(state[0] > 0 && System.currentTimeMillis() - state[0] <= reset ? state[1] : 0);
            }
            case "daily_ready" -> String.valueOf(this.waitLeft(uuid) <= 0);
            case "daily_next_milestone" -> {
                long[] state = this.state(uuid);
                long next = 0;
                org.bukkit.configuration.ConfigurationSection milestones = this.config.getConfigurationSection("milestones");
                if (milestones != null) {
                    for (String key : milestones.getKeys(false)) {
                        long day = number(key, 0);
                        if (day > state[1] && (next == 0 || day < next)) {
                            next = day;
                        }
                    }
                }
                yield String.valueOf(next);
            }
            case "daily_next" -> {
                long left = this.waitLeft(uuid);
                yield left <= 0 ? "0m" : duration(left);
            }
            default -> null;
        };
    }
}

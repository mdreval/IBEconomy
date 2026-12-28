package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Сбор на общую цель сервера: игроки скидываются, при наборе суммы выполняются команды и всем приходит сообщение.
 * Server-wide goal: players chip in; when the sum is reached commands run and everyone gets a message.
 * Запись: kind "goal", uuid — игрок, amount — вклад, extra — id цели. Готово — meta "goal-done:<id>".
 */
public final class ServerGoals extends Feature {
    static final String KIND = "goal";

    /** Цели, созданные командами (goals.yml). / Goals made with commands (goals.yml). */
    private org.bukkit.configuration.file.YamlConfiguration made = new org.bukkit.configuration.file.YamlConfiguration();

    public ServerGoals(IBEconomy plugin) {
        super(plugin);
    }

    private java.io.File file() {
        return this.plugin.file("goals.yml");
    }

    @Override
    protected void reloaded() {
        this.made = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(this.file());
    }

    private List<ConfigurationSection> roots() {
        List<ConfigurationSection> roots = new ArrayList<>();
        ConfigurationSection fromConfig = this.config.getConfigurationSection("goals");
        if (fromConfig != null) {
            roots.add(fromConfig);
        }
        ConfigurationSection fromFile = this.made.getConfigurationSection("goals");
        if (fromFile != null) {
            roots.add(fromFile);
        }
        return roots;
    }

    @Override
    protected String path() {
        return "server-goals";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    List<String> ids() {
        java.util.LinkedHashSet<String> ids = new java.util.LinkedHashSet<>();
        for (ConfigurationSection root : this.roots()) {
            ids.addAll(root.getKeys(false));
        }
        return new ArrayList<>(ids);
    }

    ConfigurationSection goal(String id) {
        for (ConfigurationSection root : this.roots()) {
            for (String key : root.getKeys(false)) {
                if (key.equalsIgnoreCase(id) && root.isConfigurationSection(key)) {
                    return root.getConfigurationSection(key);
                }
            }
        }
        return null;
    }

    /** Цель из goals.yml (её можно менять командами). / A goal from goals.yml (editable by commands). */
    private boolean madeByCommand(ConfigurationSection goal) {
        return goal != null && goal.getRoot() == this.made;
    }

    String title(ConfigurationSection goal) {
        return Text.color(goal.getString("name", goal.getName()));
    }

    /** Собрано и вклады игроков. / Collected and per-player sums. */
    Map<UUID, BigDecimal> contributions(String id) {
        Map<UUID, BigDecimal> sums = new HashMap<>();
        try {
            for (Rows.Record record : this.storage().records(KIND, null)) {
                if (id.equalsIgnoreCase(record.extra())) {
                    sums.merge(record.uuid(), record.amount(), BigDecimal::add);
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("server-goals: " + exception.getMessage());
        }
        return sums;
    }

    BigDecimal collected(String id) {
        BigDecimal total = BigDecimal.ZERO;
        for (BigDecimal value : this.contributions(id).values()) {
            total = total.add(value);
        }
        return total;
    }

    boolean done(String id) {
        try {
            return this.storage().getMeta("goal-done:" + id.toLowerCase(java.util.Locale.ROOT)) != null;
        } catch (SQLException exception) {
            return false;
        }
    }

    static int percentOf(BigDecimal collected, BigDecimal target) {
        if (target.signum() <= 0) {
            return 100;
        }
        return collected.multiply(BigDecimal.valueOf(100)).divide(target, 0, RoundingMode.DOWN).min(BigDecimal.valueOf(100)).intValue();
    }

    static String bar(int percent) {
        return ProgressBar.of(percent / 100.0, null, false);
    }

    @Override
    public List<BaseCommand> commands() {
        ServerGoals feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("goal"), this.commandAliases(List.of("goals", "crowdfund")), "ibeconomy.goal") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length == 0 && Windows.show(this.plugin, sender, "goals", "")) {
                    return; // 1.5.7
                }
                if (args.length >= 3 && (args[0].equalsIgnoreCase("give") || args[0].equalsIgnoreCase("donate"))) {
                    if (!(sender instanceof Player player)) {
                        this.send(sender, "players-only");
                        return;
                    }
                    ConfigurationSection goal = feature.goal(args[1]);
                    if (goal == null) {
                        this.send(sender, "goal-unknown", "%goal%", args[1]);
                        return;
                    }
                    Currency currency = feature.currency(goal.getString("currency", ""));
                    BigDecimal amount = this.amount(sender, currency, args[2]);
                    if (amount == null || feature.blocked(player) || !this.plugin.canSendMoney(player)) {
                        return;
                    }
                    this.async(() -> feature.give(player, goal, currency, amount));
                    return;
                }
                String action = args.length == 0 ? "" : args[0].toLowerCase(java.util.Locale.ROOT);
                if (List.of("create", "delete", "reset", "addcmd", "clearcmd").contains(action)) {
                    if (!sender.hasPermission("ibeconomy.goal.admin")) {
                        this.send(sender, "no-permission");
                        return;
                    }
                    feature.admin(sender, label, action, args);
                    return;
                }
                this.async(() -> feature.show(sender, label));
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                boolean admin = sender.hasPermission("ibeconomy.goal.admin");
                if (args.length == 1) {
                    return filter(admin ? List.of("give", "create", "delete", "reset", "addcmd", "clearcmd") : List.of("give"), args[0]);
                }
                String action = args[0].toLowerCase(java.util.Locale.ROOT);
                if (args.length == 2 && !action.equals("create")) {
                    return filter(feature.ids(), args[1]);
                }
                if (args.length == 3 && (action.equals("give") || action.equals("create"))) {
                    return filter(action.equals("give") ? List.of("100", "500", "1000", "5000") : List.of("10000", "50000", "100000"), args[2]);
                }
                return List.of();
            }
        });
    }

    /**
     * Цели из игры: create <id> <сумма> [название...], delete <id>, reset <id>, addcmd <id> <команда...>, clearcmd <id>.
     * Сохраняется в goals.yml, config.yml не трогается. / Goals from in game; saved to goals.yml, config.yml is not touched.
     */
    void admin(CommandSender sender, String label, String action, String[] args) {
        if (args.length < 2 || action.equals("create") && args.length < 3 || action.equals("addcmd") && args.length < 3) {
            this.send(sender, "goal-admin-usage", "%label%", label);
            return;
        }
        String id = args[1].toLowerCase(java.util.Locale.ROOT);
        ConfigurationSection goal = this.goal(id);
        switch (action) {
            case "create" -> {
                BigDecimal target = com.igrobar.ibeconomy.util.Money.parse(args[2]);
                if (target == null || target.signum() <= 0 || !id.matches("[a-z0-9_-]+")) {
                    this.send(sender, "goal-admin-usage", "%label%", label);
                    return;
                }
                String name = args.length > 3 ? String.join(" ", java.util.Arrays.copyOfRange(args, 3, args.length)) : id;
                if (goal != null && !this.madeByCommand(goal)) {
                    this.send(sender, "goal-in-config", "%goal%", goal.getName());
                    return;
                }
                String base = "goals." + id + ".";
                this.made.set(base + "name", name);
                this.made.set(base + "currency", goal == null ? "" : goal.getString("currency", ""));
                this.made.set(base + "target", target.stripTrailingZeros().toPlainString());
                if (goal == null) {
                    this.made.set(base + "commands", new ArrayList<String>());
                }
                this.save();
                this.send(sender, "goal-created", "%goal%", Text.color(name), "%id%", id, "%target%", this.currency("").format(target), "%label%", label);
            }
            case "delete" -> {
                if (goal == null) {
                    this.send(sender, "goal-unknown", "%goal%", id);
                    return;
                }
                if (!this.madeByCommand(goal)) {
                    this.send(sender, "goal-in-config", "%goal%", goal.getName());
                    return;
                }
                this.made.set("goals." + goal.getName(), null);
                this.save();
                this.plugin.tasks().async(() -> this.reset(null, goal.getName()));
                this.send(sender, "goal-deleted", "%goal%", goal.getName());
            }
            case "reset" -> {
                if (goal == null) {
                    this.send(sender, "goal-unknown", "%goal%", id);
                    return;
                }
                this.plugin.tasks().async(() -> this.reset(sender, goal.getName()));
            }
            case "addcmd", "clearcmd" -> {
                if (goal == null) {
                    this.send(sender, "goal-unknown", "%goal%", id);
                    return;
                }
                if (!this.madeByCommand(goal)) {
                    this.send(sender, "goal-in-config", "%goal%", goal.getName());
                    return;
                }
                List<String> commands = new ArrayList<>(goal.getStringList("commands"));
                if (action.equals("addcmd")) {
                    String command = String.join(" ", java.util.Arrays.copyOfRange(args, 2, args.length));
                    commands.add(command.startsWith("/") ? command.substring(1) : command);
                } else {
                    commands.clear();
                }
                goal.set("commands", commands);
                this.save();
                this.send(sender, "goal-commands", "%goal%", goal.getName(), "%count%", String.valueOf(commands.size()));
            }
            default -> this.send(sender, "goal-admin-usage", "%label%", label);
        }
    }

    private void save() {
        String text = this.made.saveToString();
        this.plugin.tasks().async(() -> {
            synchronized (this) {
                try {
                    java.nio.file.Files.writeString(this.file().toPath(), text, java.nio.charset.StandardCharsets.UTF_8);
                } catch (java.io.IOException exception) {
                    this.plugin.getLogger().warning("Could not save goals.yml: " + exception.getMessage());
                }
            }
        });
    }

    void show(CommandSender sender, String label) {
        List<String> ids = this.ids();
        if (ids.isEmpty()) {
            this.send(sender, "goal-none");
            return;
        }
        this.send(sender, "goal-title");
        for (String id : ids) {
            ConfigurationSection goal = this.goal(id);
            Currency currency = this.currency(goal.getString("currency", ""));
            BigDecimal target = this.money(goal, "target", "0");
            BigDecimal collected = this.collected(id);
            int percent = percentOf(collected, target);
            this.raw(sender, this.done(id) ? "goal-line-done" : "goal-line", "%goal%", this.title(goal), "%id%", id,
                    "%collected%", currency.format(collected), "%target%", currency.format(target), "%percent%", String.valueOf(percent),
                    "%bar%", Text.color(bar(percent)), "%label%", label);
        }
        this.raw(sender, "goal-hint", "%label%", label);
    }

    synchronized void give(Player player, ConfigurationSection goal, Currency currency, BigDecimal amount) {
        String id = goal.getName();
        if (this.done(id)) {
            this.send(player, "goal-already-done", "%goal%", this.title(goal));
            return;
        }
        BigDecimal target = this.money(goal, "target", "0");
        BigDecimal collected = this.collected(id);
        BigDecimal pay = target.signum() > 0 ? amount.min(target.subtract(collected)) : amount;
        if (pay.signum() <= 0) {
            return;
        }
        UUID uuid = player.getUniqueId();
        String group = currency.storageGroup(this.plugin.service().groupOf(uuid));
        if (!this.accounts().withdraw(uuid, currency, group, pay, TxType.GOAL, player.getName(), null, "goal " + id).success()) {
            this.send(player, "result-not-enough", "%balance%", currency.format(this.accounts().balance(uuid, currency, group)));
            return;
        }
        try {
            this.storage().addRecord(KIND, uuid, group, currency.id(), pay, id, 0L);
        } catch (SQLException exception) {
            this.accounts().deposit(uuid, currency, group, pay, TxType.DEPOSIT, "refund", null, "goal refund");
            return;
        }
        BigDecimal now = collected.add(pay);
        this.send(player, "goal-given", "%amount%", currency.format(pay), "%goal%", this.title(goal),
                "%collected%", currency.format(now), "%target%", currency.format(target), "%percent%", String.valueOf(percentOf(now, target)));
        BigDecimal announce = this.money("announce-from", "0");
        if (announce.signum() > 0 && pay.compareTo(announce) >= 0) {
            this.broadcast("goal-announce", "%player%", player.getName(), "%amount%", currency.format(pay), "%goal%", this.title(goal),
                    "%percent%", String.valueOf(percentOf(now, target)));
        }
        if (target.signum() > 0 && now.compareTo(target) >= 0) {
            this.complete(goal, currency, target);
        }
    }

    private void complete(ConfigurationSection goal, Currency currency, BigDecimal target) {
        String id = goal.getName();
        try {
            if (!this.storage().swapMeta("goal-done:" + id.toLowerCase(java.util.Locale.ROOT), null, String.valueOf(System.currentTimeMillis()))) {
                return; // цель только что закрыл другой сервер сети / another network server has just completed it
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("server-goals: " + exception.getMessage());
        }
        this.broadcast("goal-complete", "%goal%", this.title(goal), "%target%", currency.format(target));
        for (String command : goal.getStringList("commands")) {
            this.plugin.tasks().global(() -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command));
        }
        this.plugin.audit("goal complete " + id);
    }

    void reset(CommandSender sender, String id) {
        try {
            for (Rows.Record record : this.storage().records(KIND, null)) {
                if (id.equalsIgnoreCase(record.extra())) {
                    this.storage().deleteRecord(record.id());
                }
            }
            this.storage().setMeta("goal-done:" + id.toLowerCase(java.util.Locale.ROOT), null);
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("server-goals: " + exception.getMessage());
        }
        if (sender != null) {
            this.send(sender, "goal-reset", "%goal%", id);
        }
    }

    private void broadcast(String key, Object... placeholders) {
        this.plugin.tasks().global(() -> this.sayMap(null, key, placeholders));
    }

    /** %ibeco_goal_<id>_collected|target|percent|left[_formatted|_short]%, %ibeco_goal_<id>_name%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("goal_")) {
            return null;
        }
        String base = unstyled(params.substring("goal_".length()));
        int cut = base.lastIndexOf('_');
        if (cut < 0) {
            return "";
        }
        ConfigurationSection goal = this.goal(base.substring(0, cut));
        if (goal == null) {
            return "";
        }
        Currency currency = this.currency(goal.getString("currency", ""));
        BigDecimal target = this.money(goal, "target", "0");
        BigDecimal collected = this.collected(goal.getName());
        return switch (base.substring(cut + 1)) {
            case "name" -> this.title(goal);
            case "collected" -> style(currency, collected, params);
            case "target" -> style(currency, target, params);
            case "left" -> style(currency, target.subtract(collected).max(BigDecimal.ZERO), params);
            case "percent" -> String.valueOf(percentOf(collected, target));
            case "mine" -> player == null ? "0" : style(currency, this.contributions(goal.getName()).getOrDefault(player.getUniqueId(), BigDecimal.ZERO), params);
            default -> "";
        };
    }
}

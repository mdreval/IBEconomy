package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Сезонный пропуск (1.4.0): опыт за задания поднимает уровень; на каждом уровне — награда бесплатной ветки и награда
 * премиум-ветки (для игроков с premium-permission, например group.vip). Сезон сбрасывается раз в месяц (reset: monthly).
 * mode: per-map — у каждой карты из maps свой пропуск (свой опыт, награды, деньги этой карты); server — один на сервер,
 * деньги — на карте игрока, в хабе игрок выбирает карту кнопкой в чате.
 * Season pass (1.4.0): quest XP raises the level; every level has a free reward and a premium reward (for players with
 * premium-permission, e.g. group.vip). mode: per-map — every map has its own pass; server — one pass, money on the
 * player's map, in the hub the player picks a map with a chat button.
 */
public final class SeasonPass extends Feature {
    record Reward(BigDecimal money, String currency, List<String> commands, List<String> items, String text, Material icon) {
        boolean empty() {
            return (this.money == null || this.money.signum() <= 0) && this.commands.isEmpty() && this.items.isEmpty();
        }
    }

    public SeasonPass(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "pass";
    }

    String season() {
        String reset = this.config.getString("reset", "monthly").toLowerCase(Locale.ROOT);
        LocalDate now = LocalDate.now();
        return switch (reset) {
            case "never" -> "all";
            case "weekly" -> Quests.periodId("weekly", now);
            default -> now.getYear() + "-" + now.getMonthValue();
        };
    }

    /** true — свой пропуск у каждой карты. / true — every map has its own pass. */
    boolean perMap() {
        return !this.config.getString("mode", "per-map").equalsIgnoreCase("server");
    }

    /** Карты с пропуском (per-map). / The maps with a pass (per-map). */
    List<String> passMaps() {
        return MapPick.maps(this.plugin, this.list("maps"), this.config.contains("disabled-maps") ? this.list("disabled-maps") : List.of("hub"));
    }

    /**
     * Пропуск для карты: per-map — сама карта (или null, если на ней пропуска нет); server — "" (один на сервер).
     * The pass for a map: per-map — the map itself (or null if it has none); server — "" (one for the server).
     */
    String scope(String group) {
        if (!this.perMap()) {
            return "";
        }
        return MapPick.contains(this.passMaps(), group) ? group : null;
    }

    private static String key(String base, String scope) {
        return scope == null || scope.isEmpty() ? base : base + "_" + scope.toLowerCase(Locale.ROOT);
    }

    int xpPerLevel() {
        return Math.max(1, this.config.getInt("xp-per-level", 100));
    }

    /** Уровни карты: map-levels.<карта>, если есть, иначе levels. / The map's levels: map-levels.<map> or levels. */
    ConfigurationSection levelsSection(String scope) {
        if (scope != null && !scope.isEmpty()) {
            ConfigurationSection own = this.config.getConfigurationSection("map-levels");
            if (own != null) {
                for (String map : own.getKeys(false)) {
                    String resolved = this.plugin.service().groups().resolve(map);
                    if (scope.equalsIgnoreCase(resolved == null ? map : resolved)) {
                        return own.getConfigurationSection(map);
                    }
                }
            }
        }
        return this.config.getConfigurationSection("levels");
    }

    int levels(String scope) {
        ConfigurationSection levels = this.levelsSection(scope);
        int max = 0;
        if (levels != null) {
            for (String key : levels.getKeys(false)) {
                max = Math.max(max, (int) number(key, 0));
            }
        }
        return max;
    }

    Reward reward(String scope, int level, String branch) {
        ConfigurationSection levels = this.levelsSection(scope);
        ConfigurationSection s = levels == null ? null : levels.getConfigurationSection(level + "." + branch);
        if (s == null) {
            return new Reward(BigDecimal.ZERO, "", List.of(), List.of(), "", Material.CHEST);
        }
        BigDecimal money = Money.parse(s.getString("money", "0"));
        return new Reward(money == null ? BigDecimal.ZERO : money, s.getString("currency", ""), s.getStringList("commands"), s.getStringList("items"), s.getString("text", ""),
                Menu.material(s.getString("icon"), this.firstItem(s, branch.equals("premium") ? Material.GOLD_BLOCK : Material.CHEST)));
    }

    private Material firstItem(ConfigurationSection s, Material other) {
        org.bukkit.inventory.ItemStack item = s.getStringList("items").isEmpty() ? null : Cases.safeItem(s.getStringList("items").get(0));
        return item == null ? other : item.getType();
    }

    /** Опыт игрока в этом сезоне (старый сезон — 0). / The player's XP this season. */
    long xp(UUID uuid, String scope) {
        String raw = this.data(uuid, key("pass_xp", scope));
        if (raw == null || !raw.contains(":")) {
            return 0;
        }
        String[] parts = raw.split(":", 2);
        return parts[0].equals(this.season()) ? number(parts[1], 0) : 0;
    }

    /**
     * Опыт за задание, выполненное на карте group: per-map — в пропуск этой карты, server — в общий.
     * XP for a quest done on the map group: per-map — into that map's pass, server — into the shared one.
     */
    public synchronized void addXp(UUID uuid, long amount, String group) {
        String scope = this.scope(group);
        if (!this.enabled || amount <= 0 || scope == null) {
            return;
        }
        long before = this.xp(uuid, scope);
        long after = before + amount;
        this.data(uuid, key("pass_xp", scope), this.season() + ":" + after);
        int levelBefore = (int) Math.min(this.levels(scope), before / this.xpPerLevel());
        int levelAfter = (int) Math.min(this.levels(scope), after / this.xpPerLevel());
        if (levelAfter > levelBefore) {
            this.tell(uuid, "pass-level-up", "%level%", String.valueOf(levelAfter));
        }
    }

    Set<String> claimed(UUID uuid, String scope) {
        String raw = this.data(uuid, key("pass_claimed", scope));
        Set<String> out = new LinkedHashSet<>();
        if (raw == null || !raw.contains(":")) {
            return out;
        }
        String[] parts = raw.split(":", 2);
        if (parts[0].equals(this.season()) && !parts[1].isBlank()) {
            out.addAll(List.of(parts[1].split(",")));
        }
        return out;
    }

    boolean premium(Player player) {
        String permission = this.config.getString("premium-permission", "group.vip");
        return permission == null || permission.isBlank() || player.hasPermission(permission);
    }

    @Override
    public List<BaseCommand> commands() {
        SeasonPass pass = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("pass"), this.commandAliases(List.of("battlepass")), "ibeconomy.pass") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length >= 3 && args[0].equalsIgnoreCase("addxp") && sender.hasPermission("ibeconomy.pass.admin")) {
                    OfflinePlayer target = Bukkit.getOfflinePlayer(pass.plugin.service().named(args[1]).uuid());
                    long amount = number(args[2], 0);
                    // /pass addxp <игрок> <опыт> [карта]: per-map без карты — карта, где игрок сейчас / without a map — the player's map
                    String map = args.length >= 4 ? MapPick.resolve(pass.plugin, args[3]) : null;
                    String group = map != null ? map : pass.plugin.service().groupOf(target.getUniqueId());
                    if (pass.scope(group) == null) {
                        this.send(sender, "pass-map-off", "%map%", pass.plugin.groupDisplayName(group, sender), "%maps%", pass.mapNames(sender));
                        return;
                    }
                    pass.plugin.tasks().async(() -> pass.addXp(target.getUniqueId(), amount, group));
                    this.send(sender, "pass-xp-given", "%player%", args[1], "%xp%", String.valueOf(amount));
                    return;
                }
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                // /pass claim <уровень> <ветка> <карта> — кнопка выбора карты для денег (mode: server)
                // /pass claim <level> <branch> <map> — the map button for money (mode: server)
                if (args.length >= 4 && args[0].equalsIgnoreCase("claim")) {
                    String map = MapPick.resolve(pass.plugin, args[3]);
                    if (map != null) {
                        pass.claim(player, "", (int) number(args[1], 0), args[2].equalsIgnoreCase("premium") ? "premium" : "free", map);
                    }
                    return;
                }
                pass.open(player, args.length >= 1 ? args[0] : null, 0);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    List<String> out = new ArrayList<>();
                    if (pass.perMap()) {
                        for (String map : pass.passMaps()) {
                            out.add(MapPick.shortName(map));
                        }
                    }
                    if (sender.hasPermission("ibeconomy.pass.admin")) {
                        out.add("addxp");
                    }
                    return out;
                }
                return args.length == 2 && args[0].equalsIgnoreCase("addxp") ? null : List.of();
            }
        });
    }

    String mapNames(CommandSender viewer) {
        List<String> names = new ArrayList<>();
        for (String map : this.passMaps()) {
            names.add(this.plugin.groupDisplayName(map, viewer));
        }
        return names.isEmpty() ? "-" : String.join(", ", names);
    }

    /** Открыть пропуск карты (null — карта игрока). / Open a map's pass (null — the player's map). */
    public void open(Player player, String map, int page) {
        String group = map == null ? this.plugin.service().groupOf(player.getUniqueId()) : MapPick.resolve(this.plugin, map);
        if (group == null) {
            group = this.plugin.service().groupOf(player.getUniqueId());
        }
        String scope = this.scope(group);
        if (scope == null) {
            // на этой карте пропуска нет: кнопки карт с пропуском / no pass on this map: buttons of the maps with one
            this.send(player, "pass-map-off", "%map%", this.plugin.groupDisplayName(group, player), "%maps%", this.mapNames(player));
            MapPick.offer(this.plugin, player, this.passMaps(), m -> "/" + this.commandName("pass") + " " + m);
            return;
        }
        this.openScope(player, scope, page);
    }

    void openScope(Player player, String scope, int page) {
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            long xp = this.xp(uuid, scope);
            Set<String> claimed = this.claimed(uuid, scope);
            this.plugin.tasks().player(player, () -> this.show(player, scope, page, xp, claimed));
        });
    }

    private void show(Player player, String scope, int page, long xp, Set<String> claimed) {
        int levels = this.levels(scope);
        int level = (int) Math.min(levels, xp / this.xpPerLevel());
        int pages = Math.max(1, (levels + 8) / 9);
        int current = Math.max(0, Math.min(page, pages - 1));
        String title = this.plugin.lang().get(player, "pass-title", "%level%", String.valueOf(level), "%max%", String.valueOf(levels));
        if (!scope.isEmpty()) {
            title = title + Text.color(" &8· ") + this.plugin.groupDisplayName(scope, player);
        }
        Menu menu = new Menu(4, title);
        boolean premium = this.premium(player);
        for (int i = 0; i < 9; i++) {
            int lvl = current * 9 + i + 1;
            if (lvl > levels) {
                break;
            }
            boolean reached = level >= lvl;
            menu.set(i, Menu.item(reached ? Material.LIME_STAINED_GLASS_PANE : Material.GRAY_STAINED_GLASS_PANE,
                    this.plugin.lang().get(player, "pass-level", "%level%", String.valueOf(lvl)),
                    List.of(this.plugin.lang().get(player, "pass-need", "%xp%", String.valueOf((long) lvl * this.xpPerLevel())))), click -> {
                    });
            this.rewardSlot(menu, 9 + i, player, scope, lvl, "free", reached, claimed, true);
            this.rewardSlot(menu, 18 + i, player, scope, lvl, "premium", reached, claimed, premium);
        }
        if (current > 0) {
            menu.set(27, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-prev"), List.of()), click -> this.openScope(click.player(), scope, current - 1));
        }
        long into = xp - (long) level * this.xpPerLevel();
        List<String> lore = new ArrayList<>();
        lore.add(Text.color(Quests.bar(level >= levels ? 1 : into, level >= levels ? 1 : this.xpPerLevel())));
        lore.add(this.plugin.lang().get(player, premium ? "pass-premium-on" : "pass-premium-off"));
        lore.addAll(List.of(this.plugin.lang().get(player, "pass-how").split("\n")));
        menu.set(31, Menu.item(Material.EXPERIENCE_BOTTLE, this.plugin.lang().get(player, "pass-xp", "%xp%", String.valueOf(xp)), lore), click -> {
            if (this.plugin.extras().quests().enabled()) {
                this.plugin.extras().mainMenu().cameFrom(click.player(), scope.isEmpty() ? "act:pass" : "act:pass:" + scope);
                this.plugin.extras().quests().open(click.player(), scope.isEmpty() ? null : scope);
            }
        });
        if (current < pages - 1) {
            menu.set(35, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-next"), List.of()), click -> this.openScope(click.player(), scope, current + 1));
        }
        menu.open(player);
    }

    private void rewardSlot(Menu menu, int slot, Player player, String scope, int level, String branch, boolean reached, Set<String> claimed, boolean allowed) {
        Reward reward = this.reward(scope, level, branch);
        if (reward.empty()) {
            return;
        }
        String key = level + branch.substring(0, 1);
        boolean taken = claimed.contains(key);
        List<String> lore = new ArrayList<>();
        lore.add(this.plugin.lang().get(player, branch.equals("premium") ? "pass-branch-premium" : "pass-branch-free"));
        lore.add(this.plugin.lang().get(player, "q-reward", "%reward%", this.text(reward, player)));
        lore.add(this.plugin.lang().get(player, taken ? "pass-taken" : !allowed ? "pass-locked" : reached ? "pass-claim" : "pass-not-yet"));
        Material icon = taken ? Material.MINECART : reward.icon();
        menu.set(slot, Menu.item(icon, this.plugin.lang().get(player, "pass-reward", "%level%", String.valueOf(level)), lore), click -> {
            if (taken || !reached) {
                return;
            }
            if (!allowed) {
                this.send(click.player(), "pass-locked-msg", "%rank%", this.config.getString("premium-name", "VIP"));
                return;
            }
            this.claim(click.player(), scope, level, branch, null);
        });
    }

    String text(Reward reward, Player player) {
        if (!reward.text().isBlank()) {
            return this.plugin.extras().shop().localize(reward.text(), player);
        }
        if (!reward.items().isEmpty()) { // 1.6.0
            return new Prize(reward.money(), reward.currency(), reward.items(), reward.commands(), "").describe(this.plugin, player);
        }
        if (reward.money().signum() > 0) {
            return this.currency(reward.currency().isBlank() ? null : reward.currency()).format(reward.money());
        }
        return this.plugin.lang().get(player, "q-bonus");
    }

    /**
     * Забрать награду. Деньги: per-map — на карту пропуска; server — на карту игрока, а где деньги не начисляются
     * (хаб) — игрок выбирает карту кнопкой (target).
     * Claim a reward. Money: per-map — to the pass's map; server — to the player's map, where money can't be credited
     * (the hub) the player picks a map with a button (target).
     */
    void claim(Player player, String scope, int level, String branch, String target) {
        UUID uuid = player.getUniqueId();
        Reward reward = this.reward(scope, level, branch);
        Currency currency = this.currency(reward.currency().isBlank() ? null : reward.currency());
        String group = !scope.isEmpty() ? scope : target != null ? target : this.plugin.service().groupOf(uuid);
        if ((reward.money().signum() > 0 || !reward.items().isEmpty()) && this.plugin.noIncome(currency, currency.storageGroup(group))) {
            if (scope.isEmpty() && target == null) {
                List<String> maps = new ArrayList<>();
                for (String map : this.plugin.service().groups().asMap().keySet()) {
                    if (!map.equalsIgnoreCase("default") && !this.plugin.noIncome(currency, currency.storageGroup(map))) {
                        maps.add(map);
                    }
                }
                player.closeInventory();
                this.send(player, "pass-choose-map", "%reward%", this.text(reward, player));
                MapPick.offer(this.plugin, player, maps, m -> "/" + this.commandName("pass") + " claim " + level + " " + branch + " " + m);
            } else {
                this.plugin.noIncome(player, currency, currency.storageGroup(group));
            }
            return;
        }
        if (!this.premium(player) && branch.equals("premium")) {
            return;
        }
        this.plugin.tasks().async(() -> {
            String key = level + branch.substring(0, 1);
            synchronized (this) {
                if (this.xp(uuid, scope) < (long) level * this.xpPerLevel()) {
                    return;
                }
                Set<String> claimed = this.claimed(uuid, scope);
                if (!claimed.add(key)) {
                    return;
                }
                this.data(uuid, key("pass_claimed", scope), this.season() + ":" + String.join(",", claimed));
            }
            if (reward.money().signum() > 0) {
                this.accounts().deposit(uuid, currency, currency.storageGroup(group), reward.money(), TxType.PASS, "pass", null, "pass level " + level);
            }
            if (!reward.items().isEmpty()) {
                new Prize(BigDecimal.ZERO, "", reward.items(), List.of(), "").give(this.plugin, uuid, player.getName(), group, TxType.PASS, "pass level " + level);
            }
            if (!reward.commands().isEmpty()) {
                ConsoleLine.run(this.plugin, reward.commands(), player.getName(), uuid);
            }
            this.send(player, "pass-claimed", "%level%", String.valueOf(level), "%reward%", this.text(reward, player)
                    + (reward.money().signum() > 0 ? Text.color(" &8(") + this.plugin.groupDisplayName(group, player) + Text.color("&8)") : ""));
            if (target == null) {
                this.plugin.tasks().player(player, () -> this.openScope(player, scope, (level - 1) / 9));
            }
        });
    }

    /**
     * pass_level, pass_xp, pass_max, pass_map — пропуск карты игрока; с картой в конце (pass_level_anarchy) — этой карты;
     * _all — карта игрока. pass_season — сезон.
     * The player's map pass; with a map suffix — that map's; _all — the player's map. pass_season — the season.
     */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("pass_")) {
            return null;
        }
        if (params.equals("pass_season")) {
            return this.season();
        }
        if (player == null) {
            return "";
        }
        String rest = params.substring(5);
        String kind = rest.contains("_") ? rest.substring(0, rest.indexOf('_')) : rest;
        String mapArg = rest.contains("_") ? rest.substring(rest.indexOf('_') + 1) : null;
        if (!List.of("xp", "level", "max", "map").contains(kind)) {
            return null;
        }
        String group = MapPick.resolve(this.plugin, mapArg);
        if (group == null) {
            group = this.plugin.service().groupOf(player.getUniqueId());
        }
        String scope = this.scope(group);
        if (kind.equals("map")) {
            return scope == null ? "-" : scope.isEmpty() ? "" : this.plugin.groupDisplayName(scope);
        }
        if (scope == null) {
            return kind.equals("max") ? "0" : "-";
        }
        long xp = this.xp(player.getUniqueId(), scope);
        return switch (kind) {
            case "xp" -> String.valueOf(xp);
            case "level" -> String.valueOf(Math.min(this.levels(scope), xp / this.xpPerLevel()));
            default -> String.valueOf(this.levels(scope));
        };
    }
}

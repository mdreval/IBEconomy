package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.4: квестовые жители (game/quest-npcs.yml): шахтёр, лесник, фермер, рыбак, охотник просят принести вещи, платят и начинают доверять.
 * Чем выше доверие, тем больше платят, тем интереснее просьбы, а за каждый новый уровень — подарок. На каждой карте доверие своё.
 * 1.5.4: quest villagers (game/quest-npcs.yml): a miner, a forester, a farmer, a fisher and a hunter ask for items, pay and start to trust the
 * player. The higher the trust, the better the pay and the tasks, and every new level brings a gift. Trust is separate on every map.
 */
public final class Helpers extends Feature {
    private static final String FILE = "quest-npcs.yml";

    private record Task(String id, Material item, int amount, int level, int trust, BigDecimal money) {
    }

    private record Gift(BigDecimal money, List<ItemStack> items, List<String> commands) {
    }

    private record Npc(String id, String name, String color, Material icon, String hello, List<Task> tasks, Map<Integer, Gift> gifts) {
    }

    private static final class State {
        int trust;
        String day = "";
        final Set<String> done = new LinkedHashSet<>();
    }

    private final Map<String, Npc> npcs = new LinkedHashMap<>();
    private final Map<String, State> states = new ConcurrentHashMap<>();

    public Helpers(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "quest-npcs";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void forget(UUID uuid) {
        this.states.keySet().removeIf(key -> key.startsWith(uuid.toString()));
    }

    @Override
    protected void reloaded() {
        this.npcs.clear();
        ConfigurationSection list = this.config.getConfigurationSection("npcs");
        for (String id : list == null ? Set.<String>of() : list.getKeys(false)) {
            ConfigurationSection one = list.getConfigurationSection(id);
            if (one == null || !one.getBoolean("enabled", true)) {
                continue;
            }
            List<Task> tasks = new ArrayList<>();
            for (Map<?, ?> raw : one.getMapList("tasks")) {
                Material item = Material.matchMaterial(String.valueOf(raw.get("item")));
                if (item != null) { // предмета нет на этой версии — просьбы нет / no such item on this version — no such task
                    int amount = (int) Math.max(1, number(text(raw, "amount"), 16));
                    tasks.add(new Task(item.name() + amount, item, amount, (int) Math.max(1, number(text(raw, "level"), 1)), (int) Math.max(0, number(text(raw, "trust"), 1)),
                            raw.get("money") == null ? null : Goods.money(text(raw, "money"))));
                }
            }
            Map<Integer, Gift> gifts = new LinkedHashMap<>();
            ConfigurationSection rewards = one.getConfigurationSection("gifts");
            for (String level : rewards == null ? Set.<String>of() : rewards.getKeys(false)) {
                List<ItemStack> items = new ArrayList<>();
                for (Map<?, ?> raw : rewards.getMapList(level + ".items")) {
                    YamlConfiguration line = new YamlConfiguration();
                    raw.forEach((key, value) -> line.set(String.valueOf(key), value));
                    ItemStack item = Goods.item(this.plugin, line);
                    if (item != null) {
                        items.add(item);
                    }
                }
                gifts.put((int) number(level, 0), new Gift(Goods.money(rewards.getString(level + ".money")), items, rewards.getStringList(level + ".commands")));
            }
            this.npcs.put(id.toLowerCase(Locale.ROOT), new Npc(id.toLowerCase(Locale.ROOT), one.getString("name", id), one.getString("color", "&f"),
                    Menu.material(one.getString("icon"), Material.VILLAGER_SPAWN_EGG), one.getString("hello", ""), tasks, gifts));
        }
    }

    private static String text(Map<?, ?> map, String key) {
        return map.get(key) == null ? null : String.valueOf(map.get(key));
    }

    /** 1.5.6: имя жителя для кнопок-голограмм. / A villager's name for button holograms. */
    Material iconOf(String id) {
        Npc npc = this.npcs.get(id.toLowerCase(Locale.ROOT));
        return npc == null ? null : npc.icon();
    }

    String titleOf(String id) {
        Npc npc = this.npcs.get(id.toLowerCase(Locale.ROOT));
        return npc == null ? null : npc.name();
    }

    List<String> ids() {
        return new ArrayList<>(this.npcs.keySet());
    }

    // ------------------------------------------------------------------ trust

    /** Сколько доверия нужно на каждый уровень. / Trust needed for every level. */
    private List<Integer> steps() {
        List<Integer> steps = this.config.getIntegerList("levels");
        return steps.isEmpty() ? List.of(0, 10, 30, 70, 140) : steps;
    }

    private int level(int trust) {
        List<Integer> steps = this.steps();
        int level = 1;
        for (int i = 1; i < steps.size(); i++) {
            level = trust >= steps.get(i) ? i + 1 : level;
        }
        return level;
    }

    private State state(UUID uuid, String group, Npc npc) {
        String key = uuid + "|" + group.toLowerCase(Locale.ROOT) + "|" + npc.id();
        State state = this.states.computeIfAbsent(key, k -> {
            State fresh = new State();
            String raw = this.data(uuid, dataKey(group, npc));
            String[] parts = raw == null ? new String[0] : raw.split(";", -1);
            fresh.trust = parts.length > 0 ? (int) number(parts[0], 0) : 0;
            if (parts.length > 2) {
                fresh.day = parts[1];
                for (String done : parts[2].split(",")) {
                    if (!done.isBlank()) {
                        fresh.done.add(done);
                    }
                }
            }
            return fresh;
        });
        synchronized (state) {
            if (!state.day.equals(today())) {
                state.day = today();
                state.done.clear();
            }
        }
        return state;
    }

    private static String dataKey(String group, Npc npc) {
        return "npc_" + group.toLowerCase(Locale.ROOT) + "_" + npc.id();
    }

    /** Просьбы на сегодня: одни и те же весь день. / Today's tasks: the same all day. */
    private List<Task> today(UUID uuid, String group, Npc npc, int level) {
        List<Task> fit = new ArrayList<>(npc.tasks().stream().filter(task -> task.level() <= level).toList());
        Collections.shuffle(fit, new Random((uuid + today() + group.toLowerCase(Locale.ROOT) + npc.id() + level).hashCode()));
        return fit.subList(0, Math.min(fit.size(), Math.max(1, Math.min(7, this.config.getInt("tasks-per-day", 4)))));
    }

    /** Плата: своя (money) или цена /sell × pay-factor; доверие добавляет процент. / The pay: its own (money) or the /sell price × pay-factor; trust adds a percent. */
    private BigDecimal pay(Task task, String group, int level) {
        BigDecimal base = task.money();
        if (base == null) {
            BigDecimal price = this.plugin.extras().sell().price(task.item(), group);
            base = (price == null ? BigDecimal.ONE : price).multiply(BigDecimal.valueOf(task.amount() * Math.max(0, this.config.getDouble("pay-factor", 1.6))))
                    .max(BigDecimal.valueOf(this.config.getDouble("min-pay", 40)));
        }
        double more = 1 + (level - 1) * Math.max(0, this.config.getDouble("percent-per-level", 10)) / 100.0;
        return this.currency().scale(base.multiply(BigDecimal.valueOf(more)));
    }

    /** Сколько таких простых вещей с собой. / How many such plain items the player has. */
    private int have(Player player, Material item) {
        int count = 0;
        for (int slot = 0; slot < 36; slot++) {
            ItemStack stack = player.getInventory().getItem(slot);
            if (plain(stack, item)) {
                count += stack.getAmount();
            }
        }
        return count;
    }

    private static boolean plain(ItemStack stack, Material item) {
        if (stack == null || stack.getType() != item) {
            return false;
        }
        return !stack.hasItemMeta() || !stack.getItemMeta().hasDisplayName() && !stack.getItemMeta().hasLore() && !stack.getItemMeta().hasEnchants();
    }

    // ------------------------------------------------------------------ menus

    void open(Player player, String id) {
        if (!this.enabled || this.npcs.isEmpty()) {
            this.send(player, "feature-disabled");
            return;
        }
        if (!this.hereOrPreview(player, this.list("maps"), FILE)) {
            this.onlyHere(player, this.list("maps"), FILE);
            return;
        }
        if (this.offHere(player, FILE)) {
            return;
        }
        if (this.plugin.noIncome(player, this.currency(), this.currency().storageGroup(this.group(player.getUniqueId())))) {
            return; // карта без дохода: деньги жителя пропали бы на её счету / a no-income map: the pay would be stuck on its balance
        }
        Npc npc = id == null || id.isBlank() ? null : this.npcs.get(id.trim().toLowerCase(Locale.ROOT));
        String group = this.group(player.getUniqueId());
        this.plugin.tasks().async(() -> {
            // состояние читается из базы не в основном потоке / the state is read from the database off the main thread
            (npc == null ? this.npcs.values() : List.of(npc)).forEach(one -> this.state(player.getUniqueId(), group, one));
            this.plugin.tasks().player(player, () -> {
                if (npc == null) {
                    this.all(player, group);
                } else {
                    this.one(player, group, npc);
                }
            });
        });
    }

    private Look trust(Player player, Look look, int trust) {
        List<Integer> steps = this.steps();
        int level = this.level(trust);
        look.text("hp-level", "%level%", String.valueOf(level), "%max%", String.valueOf(steps.size()));
        if (level < steps.size()) {
            int from = steps.get(level - 1);
            int to = steps.get(level);
            look.text("hp-trust", "%trust%", String.valueOf(trust), "%need%", String.valueOf(to)).raw(ProgressBar.of(trust - from, Math.max(1, to - from)));
        } else {
            look.text("hp-max");
        }
        return level > 1 ? look.text("hp-bonus", "%percent%", String.valueOf(Math.round((level - 1) * this.config.getDouble("percent-per-level", 10)))) : look;
    }

    private void all(Player player, String group) {
        Menu menu = new Menu(3, this.plugin.lang().get(player, "hp-title"));
        int count = Math.min(7, this.npcs.size());
        int slot = 13 - count / 2;
        for (Npc npc : this.npcs.values()) {
            if (slot > 16) {
                break;
            }
            State state = this.state(player.getUniqueId(), group, npc);
            List<Task> tasks = this.today(player.getUniqueId(), group, npc, this.level(state.trust));
            long left = tasks.stream().filter(task -> !state.done.contains(task.id())).count();
            Look look = this.trust(player, new Look(this.plugin, player).gap(), state.trust).gap().text(left > 0 ? "hp-tasks-left" : "hp-tasks-none", "%count%", String.valueOf(left)).click("look-open");
            menu.set(slot++, look.on(npc.icon(), npc.color() + "&l" + Look.text(this.plugin, player, npc.name())), click -> this.one(click.player(), group, npc));
        }
        menu.open(player);
    }

    private void one(Player player, String group, Npc npc) {
        UUID uuid = player.getUniqueId();
        State state = this.state(uuid, group, npc);
        int level = this.level(state.trust);
        Menu menu = new Menu(5, Menu.fit("§8" + Text.strip(Look.text(this.plugin, player, npc.name()))));
        Look head = new Look(this.plugin, player).gap();
        if (!npc.hello().isBlank()) {
            head.raw("&f&o" + Look.text(this.plugin, player, npc.hello())).gap();
        }
        menu.set(4, this.trust(player, head, state.trust).on(npc.icon(), npc.color() + "&l" + Look.text(this.plugin, player, npc.name())), null);
        List<Task> tasks = this.today(uuid, group, npc, level);
        int slot = 22 - tasks.size() / 2;
        Currency currency = this.currency();
        for (Task task : tasks) {
            if (tasks.size() % 2 == 0 && slot == 22) {
                slot++; // чётное число — без середины / an even number — no middle one
            }
            boolean done = state.done.contains(task.id());
            int have = this.have(player, task.item());
            BigDecimal pay = this.pay(task, group, level);
            Look look = new Look(this.plugin, player).gap().text("hp-bring", "%amount%", String.valueOf(task.amount()))
                    .text(have >= task.amount() ? "hp-have" : "hp-have-few", "%count%", String.valueOf(have)).text("hp-pay", "%price%", currency.format(pay)).text("hp-gives", "%trust%", String.valueOf(task.trust()));
            look.click(done ? "hp-done" : have >= task.amount() ? "hp-click" : "hp-need-more");
            ItemStack icon = look.on(done ? Material.LIME_DYE : task.item(), null);
            icon.setAmount(done ? 1 : Math.max(1, Math.min(icon.getMaxStackSize(), task.amount())));
            if (done) {
                Look.tint(icon, "green");
            } else {
                Look.tint(icon, have >= task.amount() ? "yellow" : "white");
            }
            menu.set(slot++, icon, done ? null : click -> {
                this.hand(click.player(), group, npc, task);
                this.one(click.player(), group, npc);
            });
        }
        int gift = 40 - (this.steps().size() - 1) / 2;
        for (int next = 2; next <= this.steps().size(); next++) {
            Gift present = npc.gifts().get(next);
            if (present == null || gift > 44) {
                continue;
            }
            Look look = new Look(this.plugin, player).gap();
            if (present.money().signum() > 0) {
                look.raw("&8• &e" + currency.format(currency.scale(present.money())));
            }
            for (ItemStack item : present.items()) {
                look.raw("&8• &f" + Look.mark(item));
            }
            look.click(next <= level ? "hp-gift-taken" : "hp-gift-wait", "%level%", String.valueOf(next));
            ItemStack icon = look.on(next <= level ? Material.MINECART : Material.CHEST_MINECART, this.plugin.lang().get(player, "hp-gift", "%level%", String.valueOf(next)));
            menu.set(gift++, next <= level ? icon : Menu.glow(icon), null);
        }
        menu.open(player);
    }

    /** Отдать вещи: забираются только простые, без названия и чар. / Hand the items in: only plain ones are taken, no names or enchantments. */
    private void hand(Player player, String group, Npc npc, Task task) {
        if (this.blocked(player) || !this.enabled || !group.equalsIgnoreCase(this.group(player.getUniqueId())) || player.getGameMode() == org.bukkit.GameMode.CREATIVE
                || this.plugin.noIncome(this.currency(), this.currency().storageGroup(group))) {
            return;
        }
        UUID uuid = player.getUniqueId();
        State state = this.state(uuid, group, npc);
        int before = this.level(state.trust);
        // задания дня зависят от уровня: старая кнопка после повышения не сработает / today's tasks depend on the level: an old button won't work after a rise
        if (state.done.contains(task.id()) || !this.today(uuid, group, npc, before).contains(task)) {
            return;
        }
        if (this.have(player, task.item()) < task.amount()) {
            this.send(player, "hp-not-enough", "%count%", String.valueOf(task.amount() - this.have(player, task.item())));
            return;
        }
        int left = task.amount();
        for (int slot = 35; slot >= 0 && left > 0; slot--) {
            ItemStack stack = player.getInventory().getItem(slot);
            if (plain(stack, task.item())) {
                int take = Math.min(left, stack.getAmount());
                left -= take;
                if (take >= stack.getAmount()) {
                    player.getInventory().setItem(slot, null);
                } else {
                    stack.setAmount(stack.getAmount() - take);
                    player.getInventory().setItem(slot, stack);
                }
            }
        }
        BigDecimal pay = this.pay(task, group, before);
        String save;
        int after;
        synchronized (state) {
            state.done.add(task.id());
            state.trust += task.trust();
            after = this.level(state.trust);
            save = state.trust + ";" + state.day + ";" + String.join(",", state.done);
        }
        Currency currency = this.currency();
        UsageStats.touch("Quest villagers");
        this.accounts().deposit(uuid, currency, currency.storageGroup(group), pay, TxType.QUEST, "quest-npc", null, "helper " + npc.id());
        String name = npc.color() + Look.text(this.plugin, player, npc.name());
        this.plugin.tasks().async(() -> {
            this.data(uuid, dataKey(group, npc), save.length() > 250 ? save.substring(0, 250) : save);
            this.plugin.extras().quests().progress(uuid, "helper", npc.id(), 1);
        });
        this.send(player, "hp-thanks", "%name%", name, "%price%", currency.format(pay), "%trust%", String.valueOf(task.trust()));
        CustomMenus.playSound(player, "ENTITY_VILLAGER_YES");
        for (int level = before + 1; level <= after; level++) {
            this.send(player, "hp-level-up", "%name%", name, "%level%", String.valueOf(level));
            CustomMenus.playSound(player, "ENTITY_PLAYER_LEVELUP");
            Gift gift = npc.gifts().get(level);
            if (gift == null) {
                continue;
            }
            if (gift.money().signum() > 0) {
                this.accounts().deposit(uuid, currency, currency.storageGroup(group), currency.scale(gift.money()), TxType.QUEST, "quest-npc", null, "gift " + npc.id() + " " + level);
            }
            gift.items().forEach(item -> Goods.give(this.plugin, player, item, item.getAmount()));
            Goods.run(player, this.plugin, gift.commands());
        }
    }

    // ------------------------------------------------------------------ commands, placeholders

    /** npc_<id>_level, npc_<id>_trust, npc_<id>_left (просьб осталось сегодня / tasks left today). */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !params.startsWith("npc_")) {
            return null;
        }
        int cut = params.lastIndexOf('_');
        Npc npc = cut <= 4 ? null : this.npcs.get(params.substring(4, cut));
        if (npc == null) {
            return null;
        }
        String group = this.group(player.getUniqueId());
        State state = this.state(player.getUniqueId(), group, npc);
        return switch (params.substring(cut + 1)) {
            case "level" -> String.valueOf(this.level(state.trust));
            case "trust" -> String.valueOf(state.trust);
            case "left" -> String.valueOf(this.today(player.getUniqueId(), group, npc, this.level(state.trust)).stream().filter(task -> !state.done.contains(task.id())).count());
            default -> null;
        };
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("helpers"), this.commandAliases(List.of()), "ibeconomy.helpers") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    Helpers.this.open(player, args.length > 0 ? args[0] : null);
                } else {
                    this.send(sender, "players-only");
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 ? filter(Helpers.this.ids(), args[0]) : List.of();
            }
        });
    }
}

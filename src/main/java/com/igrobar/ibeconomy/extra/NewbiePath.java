package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;

/**
 * 1.5.7: путь новичка (/path): новый игрок проходит шаги по порядку, у каждой карты свои; за шаг — награда, в конце — большой приз. Один раз
 * на игрока: старым игрокам не показывается. Считает те же события, что и задания. Шаги — в newbie-path.yml или мышкой в /ibe editor.
 * 1.5.7: the newbie path (/path): a new player goes through the steps in order, every map has its own; a reward for each step, a big prize at the
 * end. Once per player: old players never see it. Counts the same events as quests. Steps — in newbie-path.yml or with the mouse in /ibe editor.
 */
public final class NewbiePath extends Feature implements Listener {
    record Step(String id, String type, String filter, long target, String name, String hint, Material icon, String open, BigDecimal money, String currency, List<String> commands) {
    }

    record Path(String id, List<String> maps, String name, Material icon, String go, List<Step> steps, BigDecimal money, String currency, List<String> commands) {
    }

    /** Пройденные шаги, число у текущего и события, что уже были. / Done steps, the current step's number and the events that happened already. */
    private static final class State {
        final Set<String> done = new LinkedHashSet<>();
        final Set<String> seen = new LinkedHashSet<>();
        String current = "";
        long value;
    }

    static final String FINISH = "#";
    private static final String SKIPPED = "~";

    /** Ячейка базы — 255 знаков, а шагов много: вместо имени — 4 знака. / A database cell is 255 characters and there are many steps: 4 characters instead of an id. */
    private static String token(String id) {
        return id.length() == 1 ? id : Integer.toString(id.hashCode() & 0xFFFFF, 36);
    }

    private final Map<String, Path> paths = new LinkedHashMap<>();
    private final Map<String, State> states = new ConcurrentHashMap<>();
    /** Идёт ли игрок по пути. / Whether the player walks the path. */
    private final Map<UUID, Boolean> walks = new ConcurrentHashMap<>();
    private final Map<UUID, Long> reminded = new ConcurrentHashMap<>();

    public NewbiePath(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "newbie-path";
    }

    @Override
    protected String ownFile() {
        return "newbie-path.yml";
    }

    @Override
    protected void forget(UUID uuid) {
        this.walks.remove(uuid);
        this.reminded.remove(uuid);
        this.states.keySet().removeIf(key -> key.startsWith(uuid + ":"));
    }

    private static BigDecimal money(String text) {
        BigDecimal value = Money.parse(text);
        return value == null || value.signum() < 0 ? BigDecimal.ZERO : value;
    }

    @Override
    protected void reloaded() {
        this.paths.clear();
        ConfigurationSection all = this.config.getConfigurationSection("paths");
        if (all == null) {
            return;
        }
        for (String id : all.getKeys(false)) {
            ConfigurationSection one = all.getConfigurationSection(id);
            ConfigurationSection list = one == null ? null : one.getConfigurationSection("steps");
            if (list == null) {
                continue;
            }
            List<Step> steps = new ArrayList<>();
            for (String key : list.getKeys(false)) {
                ConfigurationSection s = list.getConfigurationSection(key);
                if (s != null) {
                    steps.add(new Step(key, s.getString("type", "mine").toLowerCase(Locale.ROOT), s.getString("filter", "").toUpperCase(Locale.ROOT), Math.max(1, s.getLong("target", 1)),
                            s.getString("name", key), s.getString("hint", ""), Menu.material(s.getString("icon"), icon(s.getString("type", ""))), s.getString("open", ""),
                            money(s.getString("reward.money", "0")), s.getString("reward.currency", ""), s.getStringList("reward.commands")));
                }
            }
            this.paths.put(id.toLowerCase(Locale.ROOT), new Path(id.toLowerCase(Locale.ROOT), one.getStringList("maps"), one.getString("name", id), Menu.material(one.getString("icon"), Material.MAP),
                    one.getString("go", ""), steps, money(one.getString("finish.money", "0")), one.getString("finish.currency", ""), one.getStringList("finish.commands")));
        }
    }

    /** Значок события (и валюты) для списков выбора. / The icon of an event (and a currency) for pickers. */
    static Material icon(String type) {
        return switch (type) {
            case "sell-money", "sell-items" -> Material.HOPPER;
            case "mine" -> Material.IRON_PICKAXE;
            case "kill" -> Material.IRON_SWORD;
            case "chop" -> Material.IRON_AXE;
            case "auction-lot", "auction-sell", "auction-buy" -> Material.ANVIL;
            case "case-open" -> Material.CHEST;
            case "casino-play" -> Material.GOLD_NUGGET;
            case "daily" -> Material.SUNFLOWER;
            case "helper" -> Material.VILLAGER_SPAWN_EGG;
            case "job-join" -> Material.LEATHER_CHESTPLATE;
            case "clan-join" -> Material.WHITE_BANNER;
            case "privat-place" -> Material.DIAMOND_BLOCK;
            case "shop-buy" -> Material.EMERALD;
            case "kit" -> Material.CHEST_MINECART;
            case "menu" -> Material.CLOCK;
            case "bank" -> Material.GOLD_BLOCK;
            case "pay" -> Material.PLAYER_HEAD;
            case "order" -> Material.WRITABLE_BOOK;
            case "realty" -> Material.OAK_DOOR;
            case "map-visit" -> Material.COMPASS;
            case "arena-kill" -> Material.NETHERITE_SWORD;
            case "duel-win" -> Material.GOLDEN_SWORD;
            case "airdrop" -> Material.CHEST_MINECART;
            case "contest" -> Material.GOLDEN_HELMET;
            case "boss" -> Material.WITHER_SKELETON_SKULL;
            case "courier" -> Material.LEATHER_BOOTS;
            default -> Material.PAPER;
        };
    }

    /** Функция шага выключена на сервере — шаг пропускается сам. / The step's feature is off — the step is skipped by itself. */
    private boolean possible(Step step) {
        Extras extras = this.plugin.extras();
        String action = switch (step.type()) {
            case "sell-money", "sell-items" -> "sell";
            case "auction-lot", "auction-sell", "auction-buy" -> "auction";
            case "case-open" -> "case";
            case "casino-play" -> "casino";
            case "daily" -> "daily";
            case "job-join" -> "jobs";
            case "clan-join" -> "clan";
            case "bank" -> "bank";
            case "order" -> "orders";
            case "realty" -> "realty";
            case "arena-kill" -> "arena";
            case "duel-win" -> "duel";
            case "contest", "boss", "courier" -> step.type();
            case "menu" -> "";
            default -> "";
        };
        return switch (step.type()) {
            case "chop" -> extras.zones().enabled() && !extras.zones().forestNames().isEmpty();
            case "helper" -> extras.helpers().enabled();
            case "mine", "kill" -> extras.earnings().enabled();
            case "privat-place" -> extras.privateBlocks().enabled() && WorldGuardBridge.available();
            case "kit" -> extras.joinKits().enabled();
            case "shop-buy" -> extras.serverShop().enabled() || extras.traders().enabled();
            default -> action.isEmpty() || MainMenu.available(this.plugin, action);
        };
    }

    List<String> pathIds() {
        return new ArrayList<>(this.paths.keySet());
    }

    private Path pathOn(String group) {
        return this.paths.values().stream().filter(one -> !one.maps().isEmpty() && this.onMap(one.maps(), group)).findFirst().orElse(null);
    }

    // ------------------------------------------------------------------ state

    private boolean walking(UUID uuid) {
        return this.walks.computeIfAbsent(uuid, key -> "new".equals(this.data(key, "newbie")));
    }

    private State state(UUID uuid, Path path) {
        return this.states.computeIfAbsent(uuid + ":" + path.id(), key -> {
            State state = new State();
            String raw = this.data(uuid, "newbie_" + path.id());
            if (raw != null) {
                String[] parts = raw.split("\\|", -1);
                add(state.done, parts, 0);
                add(state.seen, parts, 1);
                state.current = parts.length > 2 ? parts[2] : "";
                state.value = parts.length > 3 ? number(parts[3], 0) : 0;
            }
            return state;
        });
    }

    private static void add(Set<String> into, String[] parts, int index) {
        if (parts.length > index && !parts[index].isBlank()) {
            into.addAll(List.of(parts[index].split(",")));
        }
    }

    private void store(UUID uuid, Path path, State state) {
        this.data(uuid, "newbie_" + path.id(), String.join(",", state.done) + "|" + String.join(",", state.seen) + "|" + state.current + "|" + state.value);
    }

    private Step current(Path path, State state) {
        for (Step step : path.steps()) {
            if (!state.done.contains(token(step.id())) && this.possible(step)) {
                return step;
            }
        }
        return null;
    }

    // ------------------------------------------------------------------ progress

    /** То же событие, что у заданий; вызывается в фоне. / The same event as for quests; called in the background. */
    void progress(UUID uuid, String type, String detail, long amount) {
        if (!this.enabled || amount <= 0 || this.paths.isEmpty() || !this.walking(uuid)) {
            return;
        }
        String group = this.plugin.service().groupOf(uuid);
        Path path = this.pathOn(group);
        if (path == null) {
            return;
        }
        synchronized (this) {
            State state = this.state(uuid, path);
            if (state.done.contains(FINISH)) {
                return;
            }
            boolean fresh = path.steps().stream().anyMatch(one -> one.type().equals(type)) && state.seen.add(token(type));
            Step step = this.current(path, state);
            boolean moved = step != null && step.type().equals(type) && (step.filter().isEmpty() || detail != null && detail.toUpperCase(Locale.ROOT).contains(step.filter()));
            if (moved) {
                if (!state.current.equals(token(step.id()))) {
                    state.current = token(step.id());
                    state.value = 0;
                }
                state.value += amount;
                if (state.value >= step.target()) {
                    this.finish(uuid, group, path, state, step, true);
                }
            }
            if (moved || fresh) {
                this.store(uuid, path, state);
            }
        }
    }

    /** Шаг пройден: награда, следующий; то, что игрок уже сделал раньше, засчитывается сразу. / A step is done: a reward, the next one; what the player did before counts at once. */
    private void finish(UUID uuid, String group, Path path, State state, Step step, boolean paid) {
        Player player = Bukkit.getPlayer(uuid);
        while (step != null) {
            state.done.add(token(step.id()));
            state.current = "";
            state.value = 0;
            if (!paid) {
                state.done.add(SKIPPED); // большой приз — тем, кто прошёл сам / the big prize is for those who did it themselves
            } else {
                this.reward(uuid, group, step.money(), step.currency(), step.commands(), "path " + path.id() + "/" + step.id());
            }
            if (player != null) {
                this.send(player, paid ? "nw-step-done" : "nw-step-skipped", "%step%", this.words(player, step.name(), step.target()), "%reward%", this.prize(player, step.money(), step.currency(), step.commands()));
            }
            step = this.current(path, state);
            paid = true;
            if (step == null || step.target() > 1 || !step.filter().isEmpty() || !state.seen.contains(token(step.type()))) {
                break;
            }
        }
        if (step == null) {
            state.done.add(FINISH);
            boolean skipped = state.done.contains(SKIPPED);
            if (!skipped) {
                this.reward(uuid, group, path.money(), path.currency(), path.commands(), "path " + path.id());
            }
            this.plugin.audit((player == null ? uuid.toString() : player.getName()) + " finished the newbie path " + path.id());
            if (player != null) {
                this.send(player, skipped ? "nw-finished-skipped" : "nw-finished", "%path%", this.words(player, path.name(), 0), "%reward%", this.prize(player, path.money(), path.currency(), path.commands()));
                this.sound(player, "UI_TOAST_CHALLENGE_COMPLETE");
            }
        } else if (player != null) {
            this.sound(player, "ENTITY_PLAYER_LEVELUP");
            this.tell(player, path, state);
        }
    }

    private void sound(Player player, String name) {
        this.plugin.tasks().player(player, () -> player.playSound(player.getLocation(), "minecraft:" + name.toLowerCase(Locale.ROOT).replace("ui_toast_challenge_complete", "ui.toast.challenge_complete").replace("entity_player_levelup", "entity.player.levelup"), 0.6f, 1f));
    }

    private void reward(UUID uuid, String group, BigDecimal money, String currencyId, List<String> commands, String note) {
        if (money.signum() > 0) {
            Currency currency = this.currency(currencyId.isBlank() ? null : currencyId);
            this.accounts().deposit(uuid, currency, currency.storageGroup(group), money, TxType.QUEST, "newbie", null, note);
        }
        Player player = Bukkit.getPlayer(uuid);
        if (!commands.isEmpty() && player != null) {
            ConsoleLine.run(this.plugin, commands, player.getName(), uuid);
        }
    }

    private String prize(Player player, BigDecimal money, String currencyId, List<String> commands) {
        List<String> parts = new ArrayList<>();
        if (money.signum() > 0) {
            parts.add(this.currency(currencyId.isBlank() ? null : currencyId).format(money));
        }
        if (!commands.isEmpty()) {
            parts.add(this.plugin.lang().get(player, "nw-gift"));
        }
        return parts.isEmpty() ? "-" : String.join(" + ", parts);
    }

    private String words(Player player, String text, long target) {
        return Text.color(this.plugin.extras().quests().localize(text, player).replace("{target}", String.valueOf(target)));
    }

    // ------------------------------------------------------------------ telling

    @Override
    public void join(Player player) {
        UUID uuid = player.getUniqueId();
        boolean first = !player.hasPlayedBefore();
        this.plugin.tasks().async(() -> {
            if (first && this.data(uuid, "newbie") == null && !this.known(uuid)) {
                this.data(uuid, "newbie", "new");
                this.walks.put(uuid, true);
            }
            if (this.walking(uuid)) {
                this.plugin.tasks().playerLater(player, () -> this.now(player), Math.max(20L, this.config.getLong("join-delay-seconds", 8) * 20L));
            }
        });
    }

    /** Уже играл: файлы игроков удалили при вайпе или он с другого сервера сети. / Has played already: player files were wiped or they come from another server of the network. */
    private boolean known(UUID uuid) {
        try {
            return this.storage().activityOf("online", com.igrobar.ibeconomy.config.WorldGroups.SERVER, 0, 1, uuid) > 0;
        } catch (java.sql.SQLException exception) {
            return false;
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorld(PlayerChangedWorldEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        String from = this.plugin.service().groupOfWorld(event.getFrom().getName());
        String to = this.plugin.service().groupOfWorld(player.getWorld().getName());
        if (to.equals(from)) {
            return;
        }
        this.plugin.tasks().async(() -> this.plugin.extras().quests().progress(uuid, "map-visit", to, 1));
        if (this.enabled && Boolean.TRUE.equals(this.walks.get(uuid))) {
            this.plugin.tasks().playerLater(player, () -> this.now(player), 60L);
        }
    }

    /** Показать текущий шаг этой карты, а в хабе — куда идти. / Show the current step of this map, in the hub — where to go. */
    private void now(Player player) {
        if (!player.isOnline() || !this.enabled) {
            return;
        }
        UUID uuid = player.getUniqueId();
        String group = this.plugin.service().groupOf(player);
        this.plugin.tasks().async(() -> {
            if (!this.walking(uuid)) {
                return;
            }
            Path path = this.pathOn(group);
            this.reminded.put(uuid, System.currentTimeMillis());
            if (path != null) {
                State state = this.state(uuid, path);
                if (!state.done.contains(FINISH) && this.current(path, state) != null) {
                    this.tell(player, path, state);
                }
            } else if (this.config.getBoolean("hub-hint", true) && this.paths.values().stream().anyMatch(one -> !this.state(uuid, one).done.contains(FINISH))) {
                TextComponent line = new TextComponent(TextComponent.fromLegacyText(this.plugin.lang().get(player, "nw-hub") + " "));
                for (Path one : this.paths.values()) {
                    if (!this.state(uuid, one).done.contains(FINISH)) {
                        line.addExtra(this.button("§a[" + Text.strip(this.words(player, one.name(), 0)) + "] ", this.label() + " " + one.id(), this.plugin.lang().get(player, "nw-hub-hover")));
                    }
                }
                player.spigot().sendMessage(line);
            }
        });
    }

    private String label() {
        return "/" + Actions.label(this, "path");
    }

    private TextComponent button(String text, String command, String hover) {
        TextComponent button = new TextComponent(TextComponent.fromLegacyText(text));
        button.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command));
        button.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new net.md_5.bungee.api.chat.hover.content.Text(hover)));
        return button;
    }

    private void tell(Player player, Path path, State state) {
        Step step = this.current(path, state);
        if (step == null) {
            return;
        }
        List<Step> all = path.steps().stream().filter(this::possible).toList();
        this.plugin.lang().sendRaw(player, this.plugin.lang().get(player, "nw-now", "%n%", String.valueOf(all.indexOf(step) + 1), "%all%", String.valueOf(all.size()),
                "%step%", this.words(player, step.name(), step.target()), "%reward%", this.prize(player, step.money(), step.currency(), step.commands())));
        if (!step.hint().isBlank()) {
            this.plugin.lang().sendRaw(player, "§7" + this.words(player, step.hint(), step.target()));
        }
        TextComponent line = new TextComponent("");
        if (!step.open().isBlank()) {
            line.addExtra(this.button(this.plugin.lang().get(player, "nw-open") + " ", this.label() + " go", this.plugin.lang().get(player, "nw-open-hover")));
        }
        line.addExtra(this.button(this.plugin.lang().get(player, "nw-all"), this.label(), this.plugin.lang().get(player, "nw-all-hover")));
        player.spigot().sendMessage(line);
    }

    @Override
    public void minute() {
        long every = this.config.getLong("remind-minutes", 10) * 60_000L;
        if (every <= 0) {
            return;
        }
        long time = System.currentTimeMillis();
        this.reminded.forEach((uuid, last) -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null && time - last >= every) {
                this.now(player);
            }
        });
    }

    // ------------------------------------------------------------------ window

    private void open(Player player, String which) {
        UUID uuid = player.getUniqueId();
        String group = this.plugin.service().groupOf(player);
        this.plugin.tasks().async(() -> {
            Path here = this.pathOn(group);
            Path path = which == null ? here : this.paths.get(which.toLowerCase(Locale.ROOT));
            boolean walks = this.walking(uuid);
            if (!walks && !player.hasPermission("ibeconomy.admin")) {
                this.send(player, "nw-not-new");
                return;
            }
            Map<String, State> all = new LinkedHashMap<>();
            this.paths.values().forEach(one -> all.put(one.id(), this.state(uuid, one)));
            this.plugin.tasks().player(player, () -> {
                if (path == null) {
                    this.choice(player, all);
                } else {
                    this.steps(player, path, all.get(path.id()), path == here, 0);
                }
            });
        });
    }

    private String percent(Path path, State state) {
        List<Step> all = path.steps().stream().filter(this::possible).toList();
        long done = all.stream().filter(step -> state.done.contains(token(step.id()))).count();
        return done + "/" + all.size();
    }

    private void choice(Player player, Map<String, State> states) {
        Menu menu = new Menu(3, this.plugin.lang().get(player, "nw-title")).framed();
        int slot = 11;
        for (Path path : this.paths.values()) {
            State state = states.get(path.id());
            List<String> lore = new ArrayList<>(List.of(this.plugin.lang().get(player, "nw-choice-lore", "%done%", this.percent(path, state),
                    "%reward%", this.prize(player, path.money(), path.currency(), path.commands())).split("\n")));
            menu.set(slot, Menu.item(path.icon(), this.words(player, path.name(), 0), lore), click -> this.steps(click.player(), path, state, false, 0));
            slot += 2;
            if (slot > 15) {
                break;
            }
        }
        menu.open(player);
    }

    private void steps(Player player, Path path, State state, boolean here, int page) {
        List<Step> all = path.steps().stream().filter(this::possible).toList();
        int at = Editor.page(page, all.size());
        Menu menu = new Menu(6, Menu.fit(Text.strip(this.words(player, path.name(), 0)) + " · " + this.percent(path, state)));
        this.plugin.extras().auction().frame(menu, Material.LIME_STAINED_GLASS_PANE);
        Paging.buttons(this.plugin, player, menu, at, Editor.pages(all.size()), next -> this.steps(player, path, state, here, next));
        menu.set(8, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        Step now = this.current(path, state);
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            Step step = all.get(at * Auction.INNER.length + i);
            boolean done = state.done.contains(token(step.id()));
            boolean current = step == now;
            List<String> lore = new ArrayList<>();
            if (!step.hint().isBlank()) {
                lore.addAll(this.plugin.extras().editor().wrap(Text.strip(this.words(player, step.hint(), step.target()))));
            }
            lore.add("");
            lore.addAll(List.of(this.plugin.lang().get(player, done ? "nw-lore-done" : current ? "nw-lore-now" : "nw-lore-later",
                    "%value%", String.valueOf(token(step.id()).equals(state.current) ? Math.min(state.value, step.target()) : 0), "%target%", String.valueOf(step.target()),
                    "%reward%", this.prize(player, step.money(), step.currency(), step.commands())).split("\n")));
            if (current && here) {
                if (!step.open().isBlank()) {
                    lore.addAll(List.of(this.plugin.lang().get(player, "nw-lore-open").split("\n")));
                }
                if (this.config.getBoolean("allow-skip", true)) {
                    lore.addAll(List.of(this.plugin.lang().get(player, "nw-lore-skip").split("\n")));
                }
            }
            var item = Menu.item(done ? Material.LIME_DYE : current ? step.icon() : Material.GRAY_DYE, Text.color(done ? "&a✔ " : current ? "&e▸ " : "&8") + (at * Auction.INNER.length + i + 1) + ". " + this.words(player, step.name(), step.target()), lore);
            menu.set(Auction.INNER[i], current ? Menu.glow(item) : item, !current || !here ? null : click -> {
                if (click.shift() && click.right() && this.config.getBoolean("allow-skip", true)) {
                    click.player().closeInventory();
                    this.skip(click.player(), path, step);
                } else if (!step.open().isBlank()) {
                    Actions.run(this.plugin, click.player(), step.open());
                }
            });
        }
        menu.set(4, Menu.item(state.done.contains(FINISH) ? Material.ENDER_CHEST : Material.CHEST, this.plugin.lang().get(player, "nw-prize"),
                List.of(this.plugin.lang().get(player, state.done.contains(SKIPPED) ? "nw-prize-lost" : state.done.contains(FINISH) ? "nw-prize-done" : "nw-prize-lore", "%reward%", this.prize(player, path.money(), path.currency(), path.commands())).split("\n"))), null);
        if (!here) {
            String map = Text.strip(this.words(player, path.name(), 0));
            menu.set(49, Menu.item(Material.ENDER_PEARL, this.plugin.lang().get(player, "nw-go"), List.of(this.plugin.lang().get(player, "nw-go-lore", "%map%", map).split("\n"))), click -> {
                click.player().closeInventory();
                this.travel(click.player(), path);
            });
        }
        menu.open(player);
    }

    /** Кнопка «На эту карту»: своё действие (go), иначе карта самого пути. / The "To this map" button: its own action (go), otherwise the map of the path itself. */
    private void travel(Player player, Path path) {
        if (!path.go().isBlank()) {
            Actions.run(this.plugin, player, path.go());
            return;
        }
        World to = this.place(path);
        CustomMenus menus = this.plugin.extras().customMenus();
        if (to != null) {
            // из хаба сразу, с другой карты — постоять 5 секунд: не сбежать из боя / from the hub at once, from another map stand still for 5 seconds: no escape from a fight
            boolean hub = player.getWorld().getName().equalsIgnoreCase(this.plugin.getConfig().getString("menu.hub-world", "hub"));
            Actions.goWorld(this.plugin, player, to.getName() + (hub ? "" : " 5"));
        } else if (menus.enabled() && menus.exists("hub")) {
            menus.open(player, "hub", true, false); // карта на другом сервере: в меню хаба её кнопка / the map is on another server: its button is in the hub menu
        } else {
            this.plugin.extras().mainMenu().open(player, false);
        }
    }

    /**
     * 1.5.8: куда отправить новичка: первая карта пути, которая есть на сервере. В её группе миров — хаб или лобби, нет их — обычный мир.
     * 1.5.8: where to send the newcomer: the first map of the path this server has. In its world group — a hub or a lobby, without them — a normal world.
     */
    private World place(Path path) {
        var groups = this.plugin.service().groups();
        for (String entry : path.maps()) {
            String name = entry.trim();
            String group = groups.resolve(name);
            boolean whole = group != null && (group.equalsIgnoreCase(name) || group.equalsIgnoreCase(name + "_group"));
            List<World> worlds = new ArrayList<>();
            for (String world : whole ? groups.worlds(group) : List.of(name)) {
                Bukkit.getWorlds().stream().filter(one -> one.getName().equalsIgnoreCase(world.trim())).findFirst().ifPresent(worlds::add);
            }
            World normal = worlds.stream().filter(one -> LOBBY.matcher(one.getName()).find()).min(java.util.Comparator.comparing(one -> one.getEnvironment() != World.Environment.NORMAL))
                    .orElse(worlds.stream().filter(one -> one.getEnvironment() == World.Environment.NORMAL).findFirst().orElse(worlds.isEmpty() ? null : worlds.get(0)));
            if (normal != null) {
                return normal;
            }
        }
        return null;
    }

    /** Anarchy_Hub, anarchyLobby, survival_spawn, lobby2. */
    private static final java.util.regex.Pattern LOBBY = java.util.regex.Pattern.compile("(?i)(?:^|[^a-z])(?:hub|lobby|spawn)|(?-i:Hub|Lobby|Spawn)|(?i:hub|lobby|spawn)\\d*$");

    private void skip(Player player, Path path, Step step) {
        UUID uuid = player.getUniqueId();
        String group = this.plugin.service().groupOf(player);
        this.plugin.tasks().async(() -> {
            synchronized (this) {
                State state = this.state(uuid, path);
                if (this.walking(uuid) && this.current(path, state) == step) {
                    this.finish(uuid, group, path, state, step, false);
                    this.store(uuid, path, state);
                }
            }
        });
    }

    /** Кнопка «Открыть» в чате: меню текущего шага. / The Open button in the chat: the current step's menu. */
    private void go(Player player) {
        UUID uuid = player.getUniqueId();
        String group = this.plugin.service().groupOf(player);
        this.plugin.tasks().async(() -> {
            Path path = this.pathOn(group);
            Step step = path == null || !this.walking(uuid) ? null : this.current(path, this.state(uuid, path));
            this.plugin.tasks().player(player, () -> {
                if (step == null || step.open().isBlank()) {
                    this.open(player, null);
                } else {
                    Actions.run(this.plugin, player, step.open());
                }
            });
        });
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        NewbiePath feature = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("path"), this.commandAliases(List.of("newbie")), "ibeconomy.path") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                boolean admin = sender.hasPermission("ibeconomy.admin");
                if (args.length >= 1 && admin && (args[0].equalsIgnoreCase("start") || args[0].equalsIgnoreCase("stop"))) {
                    Player target = args.length > 1 ? Bukkit.getPlayerExact(args[1]) : sender instanceof Player self ? self : null;
                    if (target == null) {
                        this.send(sender, "player-not-found", "%player%", args.length > 1 ? args[1] : "?");
                        return;
                    }
                    feature.restart(sender, target, args[0].equalsIgnoreCase("start"));
                } else if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                } else if (args.length >= 1 && args[0].equalsIgnoreCase("go")) {
                    feature.go(player);
                } else {
                    feature.open(player, args.length >= 1 && feature.paths.containsKey(args[0].toLowerCase(Locale.ROOT)) ? args[0] : null);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> out = new ArrayList<>();
                if (args.length == 1) {
                    out.addAll(feature.pathIds());
                    if (sender.hasPermission("ibeconomy.admin")) {
                        out.addAll(List.of("start", "stop"));
                    }
                } else if (args.length == 2 && sender.hasPermission("ibeconomy.admin")) {
                    Bukkit.getOnlinePlayers().forEach(online -> out.add(online.getName()));
                }
                return out;
            }
        });
    }

    /** Начать путь заново (проверить самому или дать старому игроку) или убрать. / Start the path anew (to test or for an old player) or take it away. */
    private void restart(CommandSender who, Player target, boolean start) {
        UUID uuid = target.getUniqueId();
        this.plugin.tasks().async(() -> {
            synchronized (this) {
                this.data(uuid, "newbie", start ? "new" : "off");
                this.walks.put(uuid, start);
                if (start) {
                    for (Path path : this.paths.values()) {
                        this.states.put(uuid + ":" + path.id(), new State());
                        this.store(uuid, path, new State());
                    }
                }
            }
            this.send(who, start ? "nw-started" : "nw-stopped", "%player%", target.getName());
            if (start) {
                this.plugin.tasks().player(target, () -> this.now(target));
            }
        });
    }

    /** %ibeco_path% — текущий шаг, %ibeco_path_step% — 2/9. / The current step; 2/9. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !params.equals("path") && !params.equals("path_step")) {
            return null;
        }
        UUID uuid = player.getUniqueId();
        Path path = this.enabled && this.walking(uuid) ? this.pathOn(this.plugin.service().groupOf(uuid)) : null;
        if (path == null || !(player instanceof Player online)) {
            return "";
        }
        State state = this.state(uuid, path);
        Step step = this.current(path, state);
        return step == null || state.done.contains(FINISH) ? "" : params.equals("path") ? this.words(online, step.name(), step.target()) : this.percent(path, state);
    }
}

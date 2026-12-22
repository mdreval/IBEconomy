package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.1: контракты сервера — «сдать 5000 железа за 24 часа»: сдаёт вся карта вместе, награда делится по вкладу.
 * Заготовки — game/contracts.yml, идущие контракты — data/contracts-data.yml.
 * 1.5.1: server contracts — "hand in 5000 iron in 24 hours": the whole map works together, the reward is split by contribution.
 */
public final class Contracts extends MapFeature {
    /** Заготовка. / A preset. money == null — auto. */
    record Preset(String id, ItemStack item, int amount, double hours, List<String> maps, BigDecimal money, Prize prize, boolean auto) {
    }

    static final class Contract {
        long id;
        String preset = "";
        String group;
        ItemStack item;
        int amount;
        int done;
        long until;
        BigDecimal money = BigDecimal.ZERO;
        String currency = "";
        List<String> items = List.of();
        List<String> commands = List.of();
        String text = "";
        boolean auto;
        boolean warned;
        final Map<UUID, Integer> parts = new LinkedHashMap<>();
        final Map<UUID, String> names = new LinkedHashMap<>();

        int left() {
            return Math.max(0, this.amount - this.done);
        }
    }

    private final Map<String, Preset> presets = new LinkedHashMap<>();
    private final Map<Long, Contract> active = new ConcurrentHashMap<>();
    private final Map<String, Long> nextAuto = new ConcurrentHashMap<>();
    private long nextId = 1;
    private boolean loaded;

    public Contracts(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "contracts";
    }

    @Override
    protected String label() {
        return this.commandName("contracts");
    }

    // ------------------------------------------------------------------ files

    @Override
    protected void reloaded() {
        this.plugin.saveFile("contracts.yml");
        Map<String, Preset> read = new LinkedHashMap<>();
        ConfigurationSection section = YamlConfiguration.loadConfiguration(this.plugin.file("contracts.yml")).getConfigurationSection("contracts");
        if (section != null) {
            for (String id : section.getKeys(false)) {
                Preset preset = preset(id, section.getConfigurationSection(id));
                if (preset == null) {
                    this.plugin.getLogger().warning("contracts.yml: " + id + ": unknown item or amount");
                } else {
                    read.put(id, preset);
                }
            }
        }
        synchronized (this) {
            this.presets.clear();
            this.presets.putAll(read);
            if (!this.loaded) {
                this.loaded = true;
                this.loadActive();
            }
        }
    }

    static Preset preset(String id, ConfigurationSection c) {
        if (c == null) {
            return null;
        }
        Object raw = c.get("item");
        ItemStack item = Cases.safeItem(raw);
        int amount = c.getInt("amount", 0);
        if (item == null || item.getType().isAir() || amount <= 0) {
            return null;
        }
        item = DupeWatch.clean(item);
        item.setAmount(1);
        String money = c.getString("reward.money", "auto");
        return new Preset(id, item, amount, Math.max(0.05, c.getDouble("hours", 24)), c.getStringList("maps"),
                "auto".equalsIgnoreCase(money) ? null : Money.parse(money), Prize.read(c.getConfigurationSection("reward")), c.getBoolean("auto", true));
    }

    List<Preset> presets() {
        synchronized (this) {
            return new ArrayList<>(this.presets.values());
        }
    }

    private File data() {
        return this.plugin.file("contracts-data.yml");
    }

    private void loadActive() {
        if (!this.data().isFile()) {
            return;
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.data());
        this.nextId = yaml.getLong("next-id", 1);
        ConfigurationSection next = yaml.getConfigurationSection("next-auto");
        if (next != null) {
            next.getKeys(false).forEach(map -> this.nextAuto.put(map, next.getLong(map)));
        }
        ConfigurationSection section = yaml.getConfigurationSection("active");
        if (section == null) {
            return;
        }
        for (String key : section.getKeys(false)) {
            try {
                ConfigurationSection s = section.getConfigurationSection(key);
                Contract c = new Contract();
                c.id = Long.parseLong(key);
                c.preset = s.getString("preset", "");
                c.group = s.getString("map");
                c.item = Signs.decode(s.getString("item"));
                c.amount = s.getInt("amount");
                c.done = s.getInt("done");
                c.until = s.getLong("until");
                c.money = new BigDecimal(s.getString("money", "0"));
                c.currency = s.getString("currency", "");
                c.items = s.getStringList("items");
                c.commands = s.getStringList("commands");
                c.text = s.getString("text", "");
                c.auto = s.getBoolean("auto");
                c.warned = s.getBoolean("warned");
                ConfigurationSection parts = s.getConfigurationSection("parts");
                if (parts != null) {
                    for (String uuid : parts.getKeys(false)) {
                        c.parts.put(UUID.fromString(uuid), parts.getInt(uuid + ".count"));
                        c.names.put(UUID.fromString(uuid), parts.getString(uuid + ".name", "?"));
                    }
                }
                if (c.item != null && c.group != null) {
                    this.active.put(c.id, c);
                }
            } catch (RuntimeException exception) {
                this.plugin.getLogger().warning("contracts-data.yml: bad contract " + key);
            }
        }
    }

    private synchronized void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("next-id", this.nextId);
        this.nextAuto.forEach((map, time) -> yaml.set("next-auto." + map, time));
        for (Contract c : this.active.values()) {
            String p = "active." + c.id + ".";
            yaml.set(p + "preset", c.preset);
            yaml.set(p + "map", c.group);
            yaml.set(p + "item", Signs.encode(c.item));
            yaml.set(p + "amount", c.amount);
            yaml.set(p + "done", c.done);
            yaml.set(p + "until", c.until);
            yaml.set(p + "money", c.money.toPlainString());
            yaml.set(p + "currency", c.currency);
            yaml.set(p + "items", c.items);
            yaml.set(p + "commands", c.commands);
            yaml.set(p + "text", c.text);
            yaml.set(p + "auto", c.auto);
            yaml.set(p + "warned", c.warned);
            c.parts.forEach((uuid, count) -> {
                yaml.set(p + "parts." + uuid + ".count", count);
                yaml.set(p + "parts." + uuid + ".name", c.names.getOrDefault(uuid, "?"));
            });
        }
        DataFile.save(this.plugin, this.data(), yaml.saveToString());
    }

    // ------------------------------------------------------------------ start

    Currency currencyOf(Contract c) {
        return this.currency(c.currency.isBlank() ? null : c.currency);
    }

    /** Награда auto: цена /sell × количество × auto-reward-multiplier. / An auto reward: /sell price × amount × the multiplier. */
    BigDecimal autoMoney(Material material, int amount, String group) {
        BigDecimal price = this.plugin.extras().sell().rawPrice(material, group);
        if (price == null || price.signum() <= 0) {
            price = BigDecimal.ONE;
        }
        return price.multiply(BigDecimal.valueOf(amount)).multiply(BigDecimal.valueOf(this.config.getDouble("auto-reward-multiplier", 1.5))).setScale(0, RoundingMode.UP);
    }

    List<Contract> on(String group) {
        return this.active.values().stream().filter(c -> c.group.equalsIgnoreCase(group)).sorted(Comparator.comparingLong(c -> c.until)).toList();
    }

    /** Начать контракт. Возвращает null, если на карте их уже слишком много. / Start a contract; null — the map has too many. */
    Contract start(Preset preset, String group, boolean auto) {
        Contract c = new Contract();
        synchronized (this) {
            if (this.on(group).size() >= Math.max(1, this.config.getInt("max-active", 3))) {
                return null;
            }
            c.id = this.nextId++;
            c.preset = preset.id();
            c.group = group;
            c.item = preset.item().clone();
            c.amount = preset.amount();
            c.until = System.currentTimeMillis() + (long) (preset.hours() * 3_600_000L);
            c.money = preset.money() == null ? this.autoMoney(preset.item().getType(), preset.amount(), group) : preset.money();
            c.currency = preset.prize().currency();
            c.items = preset.prize().items();
            c.commands = preset.prize().commands();
            c.text = preset.prize().text();
            c.auto = auto;
            this.active.put(c.id, c);
        }
        this.save();
        this.plugin.getLogger().info("contract #" + c.id + " started on " + group + ": " + c.amount + " " + c.item.getType() + " for " + c.money.toPlainString());
        this.announce(group, "ct-started", "%item%", Auction.itemName(c.item), "%amount%", String.valueOf(c.amount),
                "%time%", duration(c.until - System.currentTimeMillis()), "%reward%", this.currencyOf(c).format(c.money), "%label%", this.label());
        return c;
    }

    private void announce(String group, String key, Object... placeholders) {
        if (this.config.getBoolean("announce", true)) {
            for (Player online : Bukkit.getOnlinePlayers()) {
                if (group.equalsIgnoreCase(this.group(online.getUniqueId()))) {
                    this.send(online, key, placeholders);
                }
            }
        }
    }

    @Override
    public void minute() {
        long now = System.currentTimeMillis();
        long warn = this.config.getLong("warn-minutes", 60) * 60_000L;
        for (Contract c : List.copyOf(this.active.values())) {
            if (c.until <= now) {
                this.finish(c, false);
            } else if (!c.warned && warn > 0 && c.until - now <= warn && c.amount > 0) {
                c.warned = true;
                this.announce(c.group, "ct-soon", "%item%", Auction.itemName(c.item), "%done%", String.valueOf(c.done), "%amount%", String.valueOf(c.amount),
                        "%time%", duration(c.until - now), "%label%", this.label());
            }
        }
        if (!this.config.getBoolean("auto.enabled", true)) {
            return;
        }
        long pause = Math.max(0, this.config.getLong("auto.pause-minutes", 60)) * 60_000L;
        int need = Math.max(0, this.config.getInt("auto.min-players", 1));
        for (String group : this.openMaps()) {
            if (this.on(group).stream().anyMatch(c -> c.auto)) {
                this.nextAuto.put(group, 0L); // отсчёт паузы начнётся с его конца / the pause starts when it ends
                continue;
            }
            long next = this.nextAuto.getOrDefault(group, now);
            if (next == 0L) {
                this.nextAuto.put(group, now + pause);
                this.save();
                continue;
            }
            if (next > now || Bukkit.getOnlinePlayers().stream().filter(p -> group.equalsIgnoreCase(this.group(p.getUniqueId()))).count() < need) {
                continue;
            }
            List<Preset> fit = this.presets().stream().filter(p -> p.auto() && (p.maps().isEmpty() || this.onMap(p.maps(), group))).toList();
            if (!fit.isEmpty()) {
                this.start(fit.get(ThreadLocalRandom.current().nextInt(fit.size())), group, true);
            }
        }
    }

    // ------------------------------------------------------------------ hand in and finish

    void hand(Player player, long id, int wanted) {
        Contract c = this.active.get(id);
        if (c == null) {
            this.send(player, "ct-gone");
            return;
        }
        if (!this.canHandIn(player, c.group)) {
            return;
        }
        int taken;
        boolean full;
        synchronized (c) {
            if (this.active.get(id) != c || c.left() == 0 || c.until <= System.currentTimeMillis()) {
                this.send(player, "ct-gone");
                return;
            }
            int limit = this.config.getInt("max-share-percent", 100);
            int mine = c.parts.getOrDefault(player.getUniqueId(), 0);
            int room = limit >= 100 || limit <= 0 ? c.left() : Math.min(c.left(), Math.max(0, (int) ((long) c.amount * limit / 100) - mine));
            if (room == 0) {
                this.send(player, "ct-share-limit", "%percent%", String.valueOf(limit));
                return;
            }
            taken = take(player, c.item, Math.min(wanted, room));
            if (taken > 0) {
                c.done += taken;
                c.parts.merge(player.getUniqueId(), taken, Integer::sum);
                c.names.put(player.getUniqueId(), player.getName());
            }
            full = c.left() == 0;
        }
        if (taken == 0) {
            this.send(player, "order-no-items", "%item%", Auction.itemName(c.item));
            return;
        }
        this.save();
        this.send(player, "ct-handed", "%count%", String.valueOf(taken), "%item%", Auction.itemName(c.item), "%done%", String.valueOf(c.done),
                "%amount%", String.valueOf(c.amount));
        if (full) {
            this.plugin.tasks().async(() -> this.finish(c, true));
        } else {
            this.show(player, 0);
        }
    }

    /** Доля участника (вниз). / A participant's share (rounded down). */
    static BigDecimal share(BigDecimal pool, int part, int total, int decimals) {
        return total <= 0 ? BigDecimal.ZERO : pool.multiply(BigDecimal.valueOf(part)).divide(BigDecimal.valueOf(total), decimals, RoundingMode.DOWN);
    }

    /** Не успели: награда за сданную часть. / Out of time: the reward for the part handed in. */
    static BigDecimal pool(BigDecimal money, int done, int amount, boolean partial) {
        return done >= amount ? money : partial && amount > 0 ? money.multiply(BigDecimal.valueOf(done)).divide(BigDecimal.valueOf(amount), 8, RoundingMode.DOWN) : BigDecimal.ZERO;
    }

    /** Закончить контракт и раздать награду (в фоне). / Finish a contract and hand out the reward (in the background). */
    private void finish(Contract c, boolean full) {
        Map<UUID, Integer> parts;
        int done;
        synchronized (c) {
            if (!this.active.remove(c.id, c)) {
                return; // уже закончен / already finished
            }
            done = c.done;
            parts = new LinkedHashMap<>(c.parts);
        }
        this.save();
        Currency currency = this.currencyOf(c);
        BigDecimal pool = pool(c.money, done, c.amount, this.config.getBoolean("pay-partial", true));
        double minimum = this.config.getDouble("bonus-min-percent", 5);
        Prize bonus = new Prize(BigDecimal.ZERO, "", c.items, c.commands, c.text);
        for (Map.Entry<UUID, Integer> part : parts.entrySet()) {
            UUID uuid = part.getKey();
            BigDecimal money = currency.scale(share(pool, part.getValue(), done, 8));
            String name = c.names.getOrDefault(uuid, "?");
            if (money.signum() > 0) {
                this.accounts().deposit(uuid, currency, currency.storageGroup(c.group), money, TxType.CONTRACT, "server", null, "contract #" + c.id);
            }
            boolean extra = full && !bonus.empty() && part.getValue() * 100.0 / c.amount >= minimum;
            if (extra) {
                bonus.give(this.plugin, uuid, name, c.group, TxType.CONTRACT, "contract #" + c.id);
            }
            PlayerStats.add(this.plugin, "contract", uuid, c.group);
            this.plugin.extras().achievements().contract(uuid, c.group);
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                this.send(player, "ct-paid", "%count%", String.valueOf(part.getValue()), "%item%", Auction.itemName(c.item),
                        "%reward%", currency.format(money) + (extra ? "§7, §f" + bonus.describe(this.plugin, player) : ""));
            }
        }
        this.announce(c.group, full ? "ct-done" : parts.isEmpty() ? "ct-failed-none" : "ct-failed", "%item%", Auction.itemName(c.item), "%done%", String.valueOf(done),
                "%amount%", String.valueOf(c.amount), "%players%", String.valueOf(parts.size()));
        this.plugin.getLogger().info("contract #" + c.id + " on " + c.group + " ended: " + done + "/" + c.amount + ", paid " + pool.toPlainString() + " " + currency.id());
    }

    /** Остановить (админ): награда за уже сданное. / Stop (admin): the reward for what was handed in. */
    void stop(long id) {
        Contract c = this.active.get(id);
        if (c != null) {
            this.plugin.tasks().async(() -> this.finish(c, false));
        }
    }

    // ------------------------------------------------------------------ menu

    @Override
    protected void show(Player player, int page) {
        this.plugin.tasks().player(player, () -> this.menu(player));
    }

    private void menu(Player player) {
        String group = this.views.of(player);
        List<Contract> list = this.on(group);
        boolean here = !this.views.remote(player);
        Menu menu = new Menu(4, this.text(player, "ct-title", "%map%", this.plugin.groupDisplayName(group, player))).framed();
        menu.set(4, Menu.item(Material.WRITABLE_BOOK, this.text(player, "ct-title", "%map%", this.plugin.groupDisplayName(group, player)),
                this.lines(player, list.isEmpty() ? "ct-none" : here ? "ct-help" : "ct-help-remote", "%map%", this.plugin.groupDisplayName(group, player))), null);
        int[] slots = list.size() == 1 ? new int[] {13} : list.size() == 2 ? new int[] {12, 14} : new int[] {10, 11, 12, 13, 14, 15, 16};
        for (int i = 0; i < Math.min(slots.length, list.size()); i++) {
            Contract c = list.get(i);
            Currency currency = this.currencyOf(c);
            int mine = c.parts.getOrDefault(player.getUniqueId(), 0);
            List<String> lore = new ArrayList<>(this.lines(player, "ct-lore", "%done%", String.valueOf(c.done), "%amount%", String.valueOf(c.amount),
                    "%bar%", Text.color(Quests.bar(c.done, c.amount)), "%time%", duration(c.until - System.currentTimeMillis()),
                    "%reward%", currency.format(c.money), "%mine%", String.valueOf(mine),
                    "%share%", currency.format(currency.scale(share(c.money, mine, c.amount, 8)))));
            Prize bonus = new Prize(BigDecimal.ZERO, "", c.items, c.commands, c.text);
            if (!bonus.empty()) {
                lore.add(this.text(player, "ct-bonus", "%reward%", bonus.describe(this.plugin, player), "%percent%", String.valueOf(this.config.getInt("bonus-min-percent", 5))));
            }
            for (String row : this.leaders(c, 3)) {
                lore.add(Text.color(row));
            }
            if (here) {
                lore.add(this.text(player, "col-have", "%count%", String.valueOf(have(player, c.item))));
                lore.addAll(this.lines(player, "ct-click"));
            }
            ItemStack icon = c.item.clone();
            var meta = icon.getItemMeta();
            if (meta != null) {
                meta.setLore(lore);
                icon.setItemMeta(meta);
            }
            menu.set(slots[i], icon, here ? click -> this.hand(click.player(), c.id, click.shift() ? Integer.MAX_VALUE : 64) : null);
        }
        menu.set(35, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    private List<String> leaders(Contract c, int size) {
        List<Map.Entry<UUID, Integer>> parts;
        synchronized (c) {
            parts = new ArrayList<>(new LinkedHashMap<>(c.parts).entrySet());
        }
        parts.sort(Map.Entry.<UUID, Integer>comparingByValue().reversed());
        List<String> rows = new ArrayList<>();
        for (int i = 0; i < Math.min(size, parts.size()); i++) {
            rows.add("&e" + (i + 1) + ". &f" + c.names.getOrDefault(parts.get(i).getKey(), "?") + " &7— &a" + parts.get(i).getValue());
        }
        return rows;
    }

    @Override
    public List<BaseCommand> commands() {
        Contracts self = this;
        return List.of(new BaseCommand(this.plugin, this.label(), this.commandAliases(List.of("contract")), "ibeconomy.contracts") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String action = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
                if (List.of("start", "stop").contains(action) && sender.hasPermission("ibeconomy.contracts.admin")) {
                    self.admin(sender, label, args);
                } else if (sender instanceof Player player) {
                    self.open(player, args.length > 0 ? args[0] : null);
                } else {
                    this.send(sender, "players-only");
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> out = new ArrayList<>();
                boolean admin = sender.hasPermission("ibeconomy.contracts.admin");
                if (args.length == 1) {
                    self.openMaps().forEach(map -> out.add(MapPick.shortName(map)));
                    if (admin) {
                        out.addAll(List.of("start", "stop"));
                    }
                } else if (admin && args.length == 2 && args[0].equalsIgnoreCase("start")) {
                    out.add("random");
                    self.presets().forEach(preset -> out.add(preset.id()));
                } else if (admin && args.length == 2 && args[0].equalsIgnoreCase("stop")) {
                    self.active.keySet().forEach(id -> out.add(String.valueOf(id)));
                } else if (admin && args.length == 3 && args[0].equalsIgnoreCase("start")) {
                    self.openMaps().forEach(map -> out.add(MapPick.shortName(map)));
                }
                return out;
            }
        });
    }

    private void admin(CommandSender sender, String label, String[] args) {
        if (args[0].equalsIgnoreCase("stop")) {
            Contract c = args.length < 2 ? null : this.active.get(number(args[1], -1));
            if (c == null) {
                this.send(sender, "ct-gone");
                return;
            }
            this.stop(c.id);
            this.send(sender, "ct-stopped", "%id%", String.valueOf(c.id));
            return;
        }
        String group = args.length > 2 ? MapPick.resolve(this.plugin, args[2])
                : sender instanceof Player player ? this.group(player.getUniqueId()) : null;
        if (args.length < 2 || group == null || !this.mapAllowed(group)) {
            this.send(sender, "ct-usage", "%label%", label);
            return;
        }
        List<Preset> list = this.presets().stream().filter(p -> args[1].equalsIgnoreCase("random")
                ? p.maps().isEmpty() || this.onMap(p.maps(), group) : p.id().equalsIgnoreCase(args[1])).toList();
        if (list.isEmpty()) {
            this.send(sender, "ct-unknown", "%name%", args[1], "%list%", String.join(", ", this.presets().stream().map(Preset::id).toList()));
        } else if (this.start(list.get(ThreadLocalRandom.current().nextInt(list.size())), group, false) == null) {
            this.send(sender, "ct-too-many", "%max%", String.valueOf(this.config.getInt("max-active", 3)));
        } else {
            this.send(sender, "ct-started-admin", "%map%", this.plugin.groupDisplayName(group, sender));
        }
    }

    // ------------------------------------------------------------------ holograms, placeholders

    /** Строки голограммы: предмет, полоса, сколько осталось. / Hologram rows: the item, a bar, the time left. */
    List<String> holoRows(String group, int size, String format, java.util.function.Function<ItemStack, String> name) {
        List<String> rows = new ArrayList<>();
        for (Contract c : this.on(group)) {
            if (rows.size() >= size) {
                break;
            }
            rows.add(format.replace("%item%", name.apply(c.item)).replace("%done%", String.valueOf(c.done)).replace("%amount%", String.valueOf(c.amount))
                    .replace("%percent%", String.valueOf(100L * c.done / Math.max(1, c.amount))).replace("%time%", duration(c.until - System.currentTimeMillis()))
                    .replace("%reward%", this.currencyOf(c).format(c.money)));
        }
        return rows;
    }

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("contract_")) {
            return null;
        }
        String[] parts = params.substring(9).split("_", 2);
        if (!List.of("item", "done", "amount", "percent", "time", "reward", "mine").contains(parts[0])) {
            return null;
        }
        String group = this.placeholderMap(player, parts.length > 1 ? parts[1] : null);
        List<Contract> list = group == null ? List.of() : this.on(group);
        if (list.isEmpty()) {
            return "-";
        }
        Contract c = list.get(0);
        return switch (parts[0]) {
            case "item" -> Auction.itemName(c.item);
            case "done" -> String.valueOf(c.done);
            case "amount" -> String.valueOf(c.amount);
            case "percent" -> String.valueOf(100L * c.done / Math.max(1, c.amount));
            case "time" -> duration(c.until - System.currentTimeMillis());
            case "reward" -> this.currencyOf(c).format(c.money);
            default -> String.valueOf(player == null ? 0 : c.parts.getOrDefault(player.getUniqueId(), 0));
        };
    }
}

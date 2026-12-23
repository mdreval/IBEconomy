package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;

/**
 * Наборы (киты): обычные предметы, которые остаются у игрока. 1.4.6 — выдача при входе; 1.4.7 — отдельный файл kits.yml,
 * получение командой /ibkit и кликом (kit:имя), перезарядка, цена, плейсхолдер отсчёта, импорт из CMI.
 * Kits: ordinary items the player keeps. 1.4.6 — given on join; 1.4.7 — a separate kits.yml, claiming with /ibkit and
 * by click (kit:name), cooldowns, a price, a countdown placeholder, import from CMI.
 */
public final class JoinKits extends Feature implements Listener {

    private File file;
    private YamlConfiguration kits = new YamlConfiguration();
    /** Кэш отметок «когда выдан» (для плейсхолдеров). / Cache of "when given" marks (for placeholders). */
    private final Map<UUID, Map<String, Long>> marks = new ConcurrentHashMap<>();

    public JoinKits(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected void forget(UUID uuid) {
        if (org.bukkit.Bukkit.getPlayer(uuid) != null) {
            this.load(uuid);
        }
    }

    @Override
    protected String path() {
        return "join-kits";
    }

    @Override
    protected void reloaded() {
        this.file = this.plugin.file("kits.yml");
        if (!this.file.exists()) {
            ConfigurationSection old = this.config.getConfigurationSection("kits");
            if (old != null && !old.getKeys(false).isEmpty()) {
                // 1.4.6 → 1.4.7: наборы из config.yml переезжают в kits.yml (раздел в config.yml остаётся, но больше не читается)
                // 1.4.6 → 1.4.7: kits move from config.yml to kits.yml (the config.yml section stays but is no longer read)
                YamlConfiguration moved = new YamlConfiguration();
                moved.options().setHeader(List.of(
                        "IB Economy — наборы (киты) / kits. Перенесено из config.yml (join-kits.kits) / moved from config.yml.",
                        "Описание всех настроек: kits.yml из jar или гайд / every option: the jar's kits.yml or the guide:",
                        "https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#join-kits"));
                for (String id : old.getKeys(false)) {
                    ConfigurationSection kit = old.getConfigurationSection(id);
                    if (kit != null) {
                        moved.createSection(id, plain(kit));
                    }
                }
                try {
                    moved.save(this.file);
                    this.plugin.getLogger().info("Kits moved from config.yml (join-kits.kits) to kits.yml: " + String.join(", ", old.getKeys(false)));
                } catch (Exception exception) {
                    this.plugin.getLogger().warning("kits.yml: " + exception.getMessage());
                }
            } else if (this.plugin.getResource("kits.yml") != null) {
                this.plugin.saveFile("kits.yml");
            }
        }
        this.kits = YamlConfiguration.loadConfiguration(this.file);
        this.marks.clear();
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.load(player.getUniqueId());
        }
    }

    /** Раздел → обычная карта (вложенные разделы тоже). / A section → a plain map (nested sections too). */
    private static Map<String, Object> plain(ConfigurationSection section) {
        Map<String, Object> result = new java.util.LinkedHashMap<>();
        for (String key : section.getKeys(false)) {
            Object value = section.get(key);
            result.put(key, value instanceof ConfigurationSection child ? plain(child) : value);
        }
        return result;
    }

    // ------------------------------------------------------------------ kits

    /** 1.5.0, редактор / the editor. */
    ConfigurationSection create(String id) {
        return this.kits.createSection(id);
    }

    void delete(String id) {
        this.kits.set(id, null);
        this.store();
    }

    void store() {
        DataFile.save(this.plugin, this.file, this.kits.saveToString());
    }

    /** Предмет набора; data — предмет целиком (чары, название), записанный редактором. / A kit item; data — a whole item saved by the editor. */
    ItemStack item(Player player, ConfigurationSection item) {
        String data = item.getString("data");
        if (data == null) {
            return this.plugin.extras().customMenus().build(player, item);
        }
        return Signs.decode(data);
    }

    /** Добавить предмет в набор; slot -1 — в любое место. / Add an item to a kit; slot -1 — anywhere. */
    void addItem(ConfigurationSection kit, ItemStack stack, int slot) {
        ConfigurationSection items = kit.getConfigurationSection("items");
        if (items == null) {
            items = kit.createSection("items");
        }
        int index = 1;
        while (items.contains("i" + index)) {
            index++;
        }
        ConfigurationSection item = items.createSection("i" + index);
        ItemStack clean = DupeWatch.clean(stack.clone());
        item.set("material", clean.getType().name());
        item.set("amount", clean.getAmount());
        if (clean.hasItemMeta()) {
            item.set("data", Signs.encode(clean));
        }
        if (slot >= 0) {
            item.set("slot", slot);
        }
    }

    /** Другое количество предмета набора (1..стак). / Another amount of a kit item (1..a stack). */
    void amount(ConfigurationSection item, int amount) {
        ItemStack stack = item.getString("data") == null ? null : Signs.decode(item.getString("data"));
        org.bukkit.Material material = stack != null ? stack.getType() : Menu.material(item.getString("material"), null);
        int value = Math.max(1, Math.min(material == null ? 64 : material.getMaxStackSize(), amount));
        item.set("amount", value);
        if (stack != null) {
            stack.setAmount(value);
            item.set("data", Signs.encode(stack));
        }
    }

    ConfigurationSection kit(String id) {
        if (id == null) {
            return null;
        }
        ConfigurationSection kit = this.kits.getConfigurationSection(id.toLowerCase(Locale.ROOT));
        if (kit == null) {
            for (String key : this.kits.getKeys(false)) {
                if (key.equalsIgnoreCase(id)) {
                    return this.kits.getConfigurationSection(key);
                }
            }
        }
        return kit;
    }

    List<String> ids() {
        List<String> result = new ArrayList<>();
        for (String id : this.kits.getKeys(false)) {
            if (this.kits.isConfigurationSection(id)) {
                result.add(id);
            }
        }
        return result;
    }

    private static boolean inWorld(ConfigurationSection kit, String world) {
        List<String> worlds = kit.getStringList("worlds");
        boolean any = worlds.isEmpty() || worlds.contains("*");
        if (!any && worlds.stream().noneMatch(w -> w.equalsIgnoreCase(world))) {
            return false;
        }
        return kit.getStringList("except-worlds").stream().noneMatch(w -> w.equalsIgnoreCase(world));
    }

    private static boolean allowed(Player player, ConfigurationSection kit) {
        String permission = kit.getString("permission", "");
        return permission == null || permission.isBlank() || player.hasPermission(permission);
    }

    /** Ключ отметки «выдано»: на всём сервере или на карте. / The "given" mark key: server-wide or per map. */
    private String key(String world, ConfigurationSection kit) {
        String key = "kit:" + kit.getName().toLowerCase(Locale.ROOT);
        if (kit.getBoolean("per-map", false)) {
            key += ":" + this.plugin.service().groupOfWorld(world);
        }
        return key;
    }

    private long cooldownMillis(ConfigurationSection kit) {
        double hours = kit.getDouble("repeat-hours", 0);
        return hours > 0 ? (long) (hours * 3_600_000L) : 0;
    }

    /** Сколько ждать (0 — можно; -1 — больше никогда). / How long to wait (0 — now; -1 — never again). */
    private long waitMillis(long last, ConfigurationSection kit, long now) {
        if (last <= 0 || kit.getDouble("repeat-hours", 0) < 0) {
            return 0; // -1 — без ограничения (например, платный) / -1 — no limit (e.g. a paid kit)
        }
        long cooldown = this.cooldownMillis(kit);
        if (cooldown <= 0) {
            return -1;
        }
        return Math.max(0, last + cooldown - now);
    }

    // ------------------------------------------------------------------ cache

    private void load(UUID uuid) {
        List<String> keys = new ArrayList<>();
        for (String id : this.ids()) {
            ConfigurationSection kit = this.kits.getConfigurationSection(id);
            String base = "kit:" + id.toLowerCase(Locale.ROOT);
            keys.add(base);
            if (kit != null && kit.getBoolean("per-map", false)) {
                for (String name : this.plugin.service().groups().names()) {
                    String resolved = this.plugin.service().groups().resolve(name);
                    keys.add(base + ":" + (resolved == null ? name : resolved));
                }
            }
        }
        this.plugin.tasks().async(() -> {
            Map<String, Long> values = new ConcurrentHashMap<>();
            for (String key : keys) {
                long value = number(this.data(uuid, key), 0);
                if (value > 0) {
                    values.put(key, value);
                }
            }
            this.marks.put(uuid, values);
        });
    }

    private long cached(UUID uuid, String key) {
        Map<String, Long> values = this.marks.get(uuid);
        return values == null ? 0 : values.getOrDefault(key, 0L);
    }

    private void mark(UUID uuid, String key, long time) {
        this.marks.computeIfAbsent(uuid, k -> new ConcurrentHashMap<>()).put(key, time);
        this.data(uuid, key, String.valueOf(time));
    }

    // ------------------------------------------------------------------ on join

    @Override
    public void join(Player player) {
        this.load(player.getUniqueId());
        if (this.enabled) {
            this.later(player);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.marks.remove(event.getPlayer().getUniqueId());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorld(PlayerChangedWorldEvent event) {
        if (this.enabled && this.config.getBoolean("on-world-change", true)) {
            this.later(event.getPlayer());
        }
    }

    private void later(Player player) {
        long delay = Math.max(1, this.config.getLong("delay-ticks", 20));
        this.plugin.tasks().playerLater(player, () -> this.onJoin(player), delay);
    }

    /** Наборы «при входе», которым пора. / "On join" kits that are due. */
    private void onJoin(Player player) {
        if (!player.isOnline()) {
            return;
        }
        String world = player.getWorld().getName();
        List<ConfigurationSection> list = new ArrayList<>();
        List<String> keys = new ArrayList<>();
        for (String id : this.ids()) {
            ConfigurationSection kit = this.kits.getConfigurationSection(id);
            if (kit == null || !kit.getBoolean("enabled", true) || !kit.getBoolean("on-join", true)
                    || !inWorld(kit, world) || !allowed(player, kit)) {
                continue;
            }
            // платный набор при входе не выдаётся / a paid kit is never given on join
            if (kit.getDouble("price", 0) > 0) {
                continue;
            }
            list.add(kit);
            keys.add(this.key(world, kit));
        }
        if (list.isEmpty()) {
            return;
        }
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            List<ConfigurationSection> due = new ArrayList<>();
            long now = System.currentTimeMillis();
            for (int i = 0; i < list.size(); i++) {
                long last = number(this.data(uuid, keys.get(i)), 0);
                if (this.waitMillis(last, list.get(i), now) == 0 && player.isOnline()) {
                    due.add(list.get(i));
                    this.mark(uuid, keys.get(i), now);
                }
            }
            if (!due.isEmpty()) {
                this.plugin.tasks().player(player, () -> due.forEach(kit -> this.give(player, kit, true)));
            }
        });
    }

    // ------------------------------------------------------------------ claim (/ibkit, kit:<name>)

    /** Получить набор командой или кликом. / Claim a kit with a command or a click. */
    public void claim(Player player, String id) {
        ConfigurationSection kit = this.kit(id);
        if (kit == null || !kit.getBoolean("enabled", true) || !kit.getBoolean("claim", true)) {
            this.send(player, "kits-not-found", "%kit%", id == null ? "" : id, "%kits%", String.join(", ", this.available(player)));
            return;
        }
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        if (!allowed(player, kit)) {
            this.send(player, "no-permission");
            return;
        }
        String world = player.getWorld().getName();
        if (!inWorld(kit, world)) {
            this.send(player, "kits-world", "%kit%", this.name(kit, player));
            return;
        }
        String key = this.key(world, kit);
        UUID uuid = player.getUniqueId();
        double priceValue = kit.getDouble("price", 0);
        Currency currency = priceValue > 0 ? this.currency(kit.getString("currency", "")) : null;
        String group = currency == null ? null : currency.storageGroup(this.plugin.service().groupOf(uuid));
        this.plugin.tasks().async(() -> {
            synchronized (this) {
                long now = System.currentTimeMillis();
                long last = number(this.data(uuid, key), 0);
                long wait = this.waitMillis(last, kit, now);
                if (wait < 0) {
                    this.send(player, "kits-once", "%kit%", this.name(kit, player));
                    return;
                }
                if (wait > 0) {
                    this.send(player, "kits-wait", "%kit%", this.name(kit, player), "%time%", duration(wait));
                    return;
                }
                if (currency != null) {
                    if (group == null) {
                        return;
                    }
                    BigDecimal price = currency.scale(BigDecimal.valueOf(priceValue));
                    if (!this.accounts().withdraw(uuid, currency, group, price, TxType.KIT, "kit", null, "kit " + kit.getName()).success()) {
                        this.send(player, "kits-no-money", "%kit%", this.name(kit, player), "%price%", currency.format(price));
                        return;
                    }
                    if (this.config.getBoolean("to-treasury", true)) {
                        this.treasury().collect("kit", currency, group, price, kit.getName());
                    }
                }
                this.mark(uuid, key, now);
            }
            this.plugin.tasks().player(player, () -> this.give(player, kit, false));
        });
    }

    /** Наборы, которые игрок может взять (для списка и подсказок). / Kits the player can claim. */
    private List<String> available(Player player) {
        List<String> result = new ArrayList<>();
        for (String id : this.ids()) {
            ConfigurationSection kit = this.kits.getConfigurationSection(id);
            if (kit != null && kit.getBoolean("enabled", true) && kit.getBoolean("claim", true) && allowed(player, kit)) {
                result.add(id);
            }
        }
        return result;
    }

    private String name(ConfigurationSection kit, Player viewer) {
        String raw = kit.getString("name", kit.getName());
        String language = viewer == null ? this.plugin.lang().serverLanguage() : this.plugin.lang().languageOf(viewer);
        return com.igrobar.ibeconomy.util.Text.color(Traders.translate(raw, key -> this.plugin.lang().raw(language, key)));
    }

    /** Выдать набор: предметы (лишнее — под ноги) и действия. / Give a kit: items (extras drop at the feet) and actions. */
    private void give(Player player, ConfigurationSection kit, boolean onJoin) {
        if (!player.isOnline()) {
            return;
        }
        CustomMenus menus = this.plugin.extras().customMenus();
        ConfigurationSection items = kit.getConfigurationSection("items");
        if (items != null) {
            for (String id : items.getKeys(false)) {
                ConfigurationSection item = items.getConfigurationSection(id);
                if (item == null) {
                    continue;
                }
                ItemStack stack = this.item(player, item);
                if (stack == null) {
                    continue;
                }
                int slot = item.getInt("slot", -1);
                if (slot >= 0 && slot <= 40) {
                    ItemStack current = player.getInventory().getItem(slot);
                    if (current == null || current.getType().isAir()) {
                        player.getInventory().setItem(slot, stack);
                        continue;
                    }
                }
                this.plugin.extras().dupeWatch().explain(player.getUniqueId(), stack);
                for (ItemStack left : player.getInventory().addItem(stack).values()) {
                    player.getWorld().dropItemNaturally(player.getLocation(), left);
                }
            }
        }
        menus.run(player, CustomMenus.strings(kit, "actions"), null);
        String message = kit.getString("message", "");
        if (message != null && !message.isBlank()) {
            player.sendMessage(menus.text(player, message.replace("{kit}", this.name(kit, player))));
        } else if (!onJoin) {
            this.send(player, "kits-claimed", "%kit%", this.name(kit, player));
        }
    }

    // ------------------------------------------------------------------ placeholders

    /**
     * %ibeco_kit_&lt;имя&gt;% — сколько ждать («Готово», если можно); %ibeco_kit_&lt;имя&gt;_ready% — true/false.
     * %ibeco_kit_&lt;name&gt;% — time left ("Ready" when it can be taken); %ibeco_kit_&lt;name&gt;_ready% — true/false.
     */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !params.startsWith("kit_")) {
            return null;
        }
        String rest = params.substring(4);
        boolean ready = rest.endsWith("_ready");
        String id = ready ? rest.substring(0, rest.length() - 6) : rest;
        ConfigurationSection kit = this.kit(id);
        if (kit == null) {
            return null;
        }
        Player online = player.getPlayer();
        String world = online != null ? online.getWorld().getName() : Bukkit.getWorlds().get(0).getName();
        long wait = this.waitMillis(this.cached(player.getUniqueId(), this.key(world, kit)), kit, System.currentTimeMillis());
        if (ready) {
            return String.valueOf(wait == 0);
        }
        String language = online == null ? this.plugin.lang().serverLanguage() : this.plugin.lang().languageOf(online);
        if (wait == 0) {
            return com.igrobar.ibeconomy.util.Text.color(this.plugin.lang().raw(language, "kits-ph-ready"));
        }
        if (wait < 0) {
            return com.igrobar.ibeconomy.util.Text.color(this.plugin.lang().raw(language, "kits-ph-taken"));
        }
        return com.igrobar.ibeconomy.util.Text.color(this.plugin.lang().raw(language, "kits-ph-wait").replace("%time%", duration(wait)));
    }

    // ------------------------------------------------------------------ CMI import

    /** Импорт китов CMI (plugins/CMI/Kits). / Import CMI kits. */
    private void importCmi(CommandSender sender, String path, boolean overwrite) {
        File plugins = this.plugin.getDataFolder().getAbsoluteFile().getParentFile();
        File source = null;
        if (path != null && !path.isBlank()) {
            // путь как есть, от папки сервера или от папки plugins; можно файл или папку
            // the path as is, from the server folder or from plugins; a file or a folder
            for (File candidate : List.of(new File(path), new File(plugins.getParentFile(), path), new File(plugins, path))) {
                if (candidate.exists()) {
                    source = candidate;
                    break;
                }
            }
        }
        if (source == null) {
            File cmiFolder = null;
            File[] folders = plugins.listFiles(File::isDirectory);
            if (folders != null) {
                for (File folder : folders) {
                    if (folder.getName().equalsIgnoreCase("CMI")) {
                        cmiFolder = folder;
                        break;
                    }
                }
            }
            if (cmiFolder != null) {
                // новые CMI: папка plugins/CMI/Kits с файлами; старые: Saves/Kits.yml / new CMI: a Kits folder; old: Saves/Kits.yml
                File[] inside = cmiFolder.listFiles();
                if (inside != null) {
                    for (File file : inside) {
                        if (file.isDirectory() && file.getName().equalsIgnoreCase("kits")) {
                            source = file;
                            break;
                        }
                    }
                }
                if (source == null) {
                    try (java.util.stream.Stream<java.nio.file.Path> walk = java.nio.file.Files.walk(cmiFolder.toPath(), 3)) {
                        source = walk.filter(p -> p.getFileName().toString().equalsIgnoreCase("kits.yml"))
                                .map(java.nio.file.Path::toFile).filter(File::isFile).findFirst().orElse(null);
                    } catch (Exception ignored) {
                        // нет доступа / no access
                    }
                }
            }
        }
        if (source == null || !source.exists()) {
            this.send(sender, "kits-import-nofile", "%file%", "plugins/CMI/Kits");
            return;
        }
        // все .yml из папки (или один файл) — в одну конфигурацию / every .yml of the folder (or one file) — into one config
        YamlConfiguration cmi = new YamlConfiguration();
        List<File> files = new ArrayList<>();
        if (source.isDirectory()) {
            try (java.util.stream.Stream<java.nio.file.Path> walk = java.nio.file.Files.walk(source.toPath(), 2)) {
                walk.map(java.nio.file.Path::toFile).filter(f -> f.isFile() && f.getName().toLowerCase(Locale.ROOT).endsWith(".yml"))
                        .sorted().forEach(files::add);
            } catch (Exception ignored) {
                // нет доступа / no access
            }
        } else {
            files.add(source);
        }
        for (File file : files) {
            YamlConfiguration part = YamlConfiguration.loadConfiguration(file);
            for (String key : part.getKeys(false)) {
                ConfigurationSection section = part.getConfigurationSection(key);
                if (section == null) {
                    continue;
                }
                // файл с одним китом без заголовка (поля сверху) — имя кита = имя файла
                // a file holding one kit without a header (fields at the top) — the kit name = the file name
                if (section.getName().equals("Items") || part.contains("CommandName") && !part.isConfigurationSection(key + ".Items")) {
                    String name = file.getName().replaceAll("(?i)\\.yml$", "");
                    cmi.createSection(name, plain(part));
                    break;
                }
                cmi.createSection(key, plain(section));
            }
        }
        List<String> added = new ArrayList<>();
        List<String> skipped = new ArrayList<>();
        for (String name : cmi.getKeys(false)) {
            ConfigurationSection from = cmi.getConfigurationSection(name);
            if (from == null) {
                continue;
            }
            String id = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "_");
            if (this.kits.contains(id) && !overwrite) {
                skipped.add(id);
                continue;
            }
            this.kits.set(id, null);
            ConfigurationSection kit = this.kits.createSection(id);
            kit.set("enabled", true);
            kit.set("name", "&e" + from.getString("CommandName", name));
            List<String> description = from.getStringList("Description");
            if (!description.isEmpty()) {
                kit.set("description", description);
            }
            // CMI выдаёт киты по команде, не при входе / CMI kits are claimed by command, not on join
            kit.set("on-join", false);
            kit.set("claim", true);
            kit.set("worlds", List.of("*"));
            long delay = from.getLong("Delay", 0);
            // Delay в секундах → часы; Delay: 0 в CMI — без ограничения → -1 / Delay in seconds → hours; CMI 0 — no limit → -1
            kit.set("repeat-hours", delay <= 0 ? -1 : Math.round(delay / 36.0) / 100.0);
            double cost = from.getDouble("MoneyCost", 0);
            if (cost > 0) {
                kit.set("price", cost);
            }
            List<String> conditions = from.getStringList("Conditions");
            String permission = conditions.stream().filter(c -> !c.contains(" ") && c.contains(".")).findFirst().orElse("");
            kit.set("permission", permission);
            ConfigurationSection items = from.getConfigurationSection("Items");
            if (items != null) {
                ConfigurationSection to = kit.createSection("items");
                int index = 0;
                for (String key : items.getKeys(false)) {
                    ConfigurationSection item = items.getConfigurationSection(key);
                    if (item == null) {
                        continue;
                    }
                    index++;
                    ConfigurationSection out = to.createSection("i" + index);
                    out.set("material", item.getString("type", item.getString("id", "STONE")).toUpperCase(Locale.ROOT));
                    int amount = item.getInt("amount", 1);
                    if (amount > 1) {
                        out.set("amount", amount);
                    }
                    ConfigurationSection meta = item.getConfigurationSection("meta");
                    String display = item.getString("name", meta == null ? null : meta.getString("display-name"));
                    if (display != null && !display.isBlank()) {
                        out.set("name", display);
                    }
                    List<String> lore = item.getStringList("lore");
                    if (lore.isEmpty() && meta != null) {
                        lore = meta.getStringList("lore");
                    }
                    if (!lore.isEmpty()) {
                        out.set("lore", lore);
                    }
                    ConfigurationSection enchants = item.getConfigurationSection("enchants");
                    if (enchants == null && meta != null) {
                        enchants = meta.getConfigurationSection("enchants");
                    }
                    if (enchants != null) {
                        List<String> list = new ArrayList<>();
                        for (String enchant : enchants.getKeys(false)) {
                            list.add(enchant.toLowerCase(Locale.ROOT) + ";" + enchants.getInt(enchant, 1));
                        }
                        out.set("enchantments", list);
                    }
                    if (item.contains("color")) {
                        out.set("color", item.getInt("color"));
                    } else if (meta != null && meta.isConfigurationSection("color")) {
                        ConfigurationSection c = meta.getConfigurationSection("color");
                        out.set("color", c.getInt("RED") + "," + c.getInt("GREEN") + "," + c.getInt("BLUE"));
                    }
                }
            }
            List<String> actions = new ArrayList<>();
            for (String command : from.getStringList("Commands")) {
                actions.add(cmiCommand(command, from.getString("CommandName", name)));
            }
            if (!actions.isEmpty()) {
                kit.set("actions", actions);
            }
            added.add(id);
        }
        try {
            this.kits.save(this.file);
        } catch (Exception exception) {
            this.send(sender, "kits-import-error", "%error%", String.valueOf(exception.getMessage()));
            return;
        }
        this.load(sender instanceof Player p ? p.getUniqueId() : new UUID(0, 0));
        this.send(sender, "kits-imported", "%count%", String.valueOf(added.size()), "%kits%", added.isEmpty() ? "-" : String.join(", ", added),
                "%skipped%", skipped.isEmpty() ? "-" : String.join(", ", skipped), "%file%", source.getPath());
    }

    /** Команда CMI → наше действие. / A CMI command → our action. */
    static String cmiCommand(String raw, String kitName) {
        String text = raw.trim().replace("[playerName]", "%player%").replace("{KITNAME}", kitName == null ? "" : kitName);
        boolean console = false;
        if (text.toLowerCase(Locale.ROOT).startsWith("asconsole!")) {
            console = true;
            text = text.substring("asConsole!".length()).trim();
        }
        if (text.toLowerCase(Locale.ROOT).startsWith("msg!")) {
            text = text.substring(4).trim();
            if (text.startsWith("%player%")) {
                text = text.substring("%player%".length()).trim();
            }
            return "[message] " + text;
        }
        if (text.toLowerCase(Locale.ROOT).startsWith("broadcast!")) {
            return "[broadcast] " + text.substring("broadcast!".length()).trim();
        }
        return (console ? "[console] " : "[player] ") + text;
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        JoinKits self = this;
        BaseCommand player = new BaseCommand(this.plugin, this.commandName("ibkit"), this.commandAliases(List.of()), "ibeconomy.kit") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player p)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0) {
                    // список наборов со статусом / the list of kits with their status
                    List<String> lines = new ArrayList<>();
                    for (String id : self.available(p)) {
                        String status = self.placeholder(p, "kit_" + id);
                        lines.add(id + " &7— " + (status == null ? "" : status));
                    }
                    this.send(sender, "kits-mine", "%kits%", lines.isEmpty() ? "-" : String.join("&7, &f", lines), "%label%", label);
                    return;
                }
                self.claim(p, args[0]);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return args.length == 1 && sender instanceof Player p ? self.available(p) : List.of();
            }
        };
        BaseCommand admin = new BaseCommand(this.plugin, this.commandName("ibkits"), this.commandAliases(List.of("joinkits")),
                "ibeconomy.kits.admin") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String sub = args.length == 0 ? "list" : args[0].toLowerCase(Locale.ROOT);
                switch (sub) {
                    case "import" -> {
                        // /ibkits import cmi [файл] [overwrite] / /ibkits import cmi [file] [overwrite]
                        if (args.length < 2 || !args[1].equalsIgnoreCase("cmi")) {
                            this.send(sender, "kits-usage", "%label%", label);
                            return;
                        }
                        boolean overwrite = List.of(args).contains("overwrite");
                        String path = args.length > 2 && !args[2].equalsIgnoreCase("overwrite") ? args[2] : null;
                        self.plugin.tasks().async(() -> {
                            synchronized (self) {
                                self.importCmi(sender, path, overwrite);
                            }
                        });
                    }
                    case "reload" -> {
                        self.kits = YamlConfiguration.loadConfiguration(self.file);
                        for (Player online : Bukkit.getOnlinePlayers()) {
                            self.load(online.getUniqueId());
                        }
                        this.send(sender, "kits-reloaded", "%count%", String.valueOf(self.ids().size()));
                    }
                    case "give", "reset" -> {
                        if (args.length < 3) {
                            this.send(sender, "kits-usage", "%label%", label);
                            return;
                        }
                        ConfigurationSection kit = self.kit(args[2]);
                        if (kit == null) {
                            this.send(sender, "kits-not-found", "%kit%", args[2], "%kits%", String.join(", ", self.ids()));
                            return;
                        }
                        if (sub.equals("give")) {
                            Player target = Bukkit.getPlayerExact(args[1]);
                            if (target == null) {
                                this.send(sender, "player-not-found", "%player%", args[1]);
                                return;
                            }
                            this.plugin.tasks().player(target, () -> self.give(target, kit, false));
                            this.send(sender, "kits-given", "%kit%", kit.getName(), "%player%", target.getName());
                            return;
                        }
                        // reset: снять отметки (и на всех картах) — набор снова доступен / clear the marks (all maps) — the kit is available again
                        @SuppressWarnings("deprecation")
                        OfflinePlayer target = Bukkit.getOfflinePlayer(self.plugin.service().named(args[1]).uuid());
                        UUID uuid = target.getUniqueId();
                        String base = "kit:" + kit.getName().toLowerCase(Locale.ROOT);
                        List<String> keys = new ArrayList<>();
                        keys.add(base);
                        for (String name : self.plugin.service().groups().names()) {
                            String resolved = self.plugin.service().groups().resolve(name);
                            keys.add(base + ":" + (resolved == null ? name : resolved));
                        }
                        Map<String, Long> cache = self.marks.get(uuid);
                        if (cache != null) {
                            keys.forEach(cache::remove);
                        }
                        self.plugin.tasks().async(() -> keys.forEach(k -> self.data(uuid, k, "0")));
                        this.send(sender, "kits-reset", "%kit%", kit.getName(), "%player%", args[1]);
                    }
                    default -> this.send(sender, "kits-list", "%kits%", self.ids().isEmpty() ? "-" : String.join(", ", self.ids()), "%label%", label);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return List.of("give", "reset", "list", "import", "reload");
                }
                if (args.length == 2) {
                    return args[0].equalsIgnoreCase("import") ? List.of("cmi") : players();
                }
                if (args.length == 3 && !args[0].equalsIgnoreCase("import")) {
                    return self.ids();
                }
                return List.of();
            }
        };
        return List.of(player, admin);
    }
}

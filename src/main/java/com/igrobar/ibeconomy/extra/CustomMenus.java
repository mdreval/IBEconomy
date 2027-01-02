package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.gui.MenuHolder;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * 1.4.5: свои меню из папки menus/ (как DeluxeMenus): любые иконки в любых ячейках, описание, условия, цены, действия
 * на ЛКМ / ПКМ / Shift / колёсико, страницы, кнопки «назад», товары «купить / продать» с плавающей ценой.
 * Понимает и файлы DeluxeMenus как есть (menu_title, open_command, left_click_commands, [player], [console]...).
 * 1.4.5: custom menus from the menus/ folder (like DeluxeMenus): any icons in any slots, lore, requirements, prices,
 * actions on left / right / shift / middle click, pages, back buttons, buy / sell goods with floating prices.
 * DeluxeMenus files work as they are too (menu_title, open_command, left_click_commands, [player], [console]...).
 */
public final class CustomMenus extends Feature implements Listener {

    /** Готовые меню, которые кладутся в menus/ при первом запуске. / Stock menus copied into menus/ on first start. */
    static final List<String> DEFAULTS = List.of("hub.yml", "shop-example.yml", "example.yml", "traders.yml", "anarchy.yml", "survival.yml", "anarchy-servers.yml", "survival-servers.yml");

    private static final Pattern DELAY = Pattern.compile("<delay=(\\d+)>");
    private static final Pattern CHANCE = Pattern.compile("<chance=(\\d+(?:\\.\\d+)?)>");
    private static final Pattern ACTION = Pattern.compile("^\\s*\\[([a-zA-Z_-]+)]\\s*(.*)$");
    private static final Pattern OWN = Pattern.compile("%ibeco_([A-Za-z0-9_:.-]+)%");
    private static final Pattern COMPARE = Pattern.compile("^(.+?)\\s*(>=|<=|==|!=|>|<)\\s*(.+)$");

    private final Map<String, YamlConfiguration> menus = new LinkedHashMap<>();
    /** 1.4.6: аргументы открытого меню игрока ({имя} → значение). / 1.4.6: the player's open menu arguments ({name} → value). */
    private final Map<UUID, Map<String, String>> arguments = new ConcurrentHashMap<>();
    /** Плавающие цены: «карта|МАТЕРИАЛ» → чистый объём (купили +, продали −). / Floating prices: net volume. */
    private final Map<String, Double> volume = new ConcurrentHashMap<>();
    private volatile boolean volumeChanged;
    private long lastRecover = System.currentTimeMillis();

    public CustomMenus(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "custom-menus";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected boolean enabledWithoutSection() {
        return true;
    }

    private File folder() {
        String name = this.config.getString("folder", "menus");
        return new File(this.plugin.getDataFolder(), name == null || name.isBlank() ? "menus" : name);
    }

    @Override
    protected void reloaded() {
        this.menus.clear();
        if (!this.enabled) {
            return;
        }
        File folder = this.folder();
        folder.mkdirs();
        // готовые меню (список в .installed): новое из обновления появится, нетронутое обновится, правленое и удалённое вами не трогается
        // stock menus (listed in .installed): a new one appears, an unedited one updates, one you edited or deleted is left alone
        File installed = new File(folder, ".installed");
        java.util.Set<String> done = new java.util.LinkedHashSet<>();
        try {
            if (installed.isFile()) {
                done.addAll(java.nio.file.Files.readAllLines(installed.toPath(), java.nio.charset.StandardCharsets.UTF_8));
            }
        } catch (Exception ignored) {
            // нет списка / no list
        }
        boolean changed = false;
        // 1.5.4, один раз: все готовые меню плагина (список DEFAULTS) — новые, стандартные, и правленые, и удалённые.
        // Прежние файлы — в menus/before-1.5.4/. Свои меню с другими именами не трогаются.
        // 1.5.4, once: every stock menu of the plugin becomes the new default, edited and deleted ones too.
        // The old files are in menus/before-1.5.4/. Your own menus with other names are not touched.
        if (!done.contains("reset 1.5.4")) {
            File backup = new File(folder, "before-1.5.4");
            boolean replaced = true;
            for (String name : DEFAULTS) {
                File current = new File(folder, name);
                String hash = hashResource(name);
                if (hash == null) {
                    continue;
                }
                if (current.isFile() && !hash.equals(hashFile(current))) {
                    try {
                        backup.mkdirs();
                        java.nio.file.Files.copy(current.toPath(), new File(backup, name).toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                        java.nio.file.Files.delete(current.toPath());
                    } catch (Exception exception) {
                        replaced = false; // попробуем при следующем запуске / try again on the next start
                        this.plugin.getLogger().warning("menus/" + name + ": " + exception.getMessage());
                        continue;
                    }
                }
                if (!current.isFile()) {
                    done.removeIf(line -> line.equals(name) || line.startsWith(name + " "));
                }
            }
            if (replaced) {
                done.addAll(List.of("reset 1.4.8", "reset 1.5.0", "reset 1.5.4"));
            }
            changed = true;
            if (backup.isDirectory()) {
                this.plugin.getLogger().info("The stock menus were reset to the 1.5.4 defaults; the old files: menus/before-1.5.4/");
            }
        }
        if (!done.contains("no main 1.5.4")) {
            File backup = new File(folder, "before-1.5.4");
            boolean moved = true;
            // общего «Главного меню» (main.yml) больше нет: у карт свои меню, остальное — в /ibmenu / no common main menu any more: maps have their own
            File main = new File(folder, "main.yml");
            if (main.isFile()) {
                try {
                    backup.mkdirs();
                    java.nio.file.Files.move(main.toPath(), new File(backup, "main.yml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                } catch (Exception exception) {
                    moved = false;
                    this.plugin.getLogger().warning("menus/main.yml: " + exception.getMessage());
                }
            }
            done.removeIf(line -> line.equals("main.yml") || line.startsWith("main.yml "));
            if (moved) {
                done.add("no main 1.5.4");
            }
            changed = true;
        }
        // 1.5.7, один раз: меню хаба, Анархии и Выживания — новые у всех, и правленые тоже: «Привилегии» и «Донат-магазин» отдельными кнопками.
        // Прежние файлы — в menus/before-1.5.7/. Удалённые меню не возвращаются.
        // 1.5.7, once: the hub, Anarchy and Survival menus are new for everyone, edited ones too: "Privileges" and "Donation shop" are separate
        // buttons. The old files are in menus/before-1.5.7/. Deleted menus don't come back.
        Map<String, YamlConfiguration> kept = new java.util.LinkedHashMap<>();
        if (!done.contains("new menus 1.5.7")) {
            File backup = new File(folder, "before-1.5.7");
            boolean replaced = true;
            for (String name : List.of("hub.yml", "anarchy.yml", "survival.yml")) {
                File current = new File(folder, name);
                String hash = hashResource(name);
                if (hash == null || !current.isFile() || hash.equals(hashFile(current))) {
                    continue;
                }
                try {
                    YamlConfiguration old = YamlConfiguration.loadConfiguration(current);
                    backup.mkdirs();
                    File copy = new File(backup, name);
                    if (!copy.exists()) { // самая первая копия — главная / the very first copy is the one that matters
                        java.nio.file.Files.copy(current.toPath(), copy.toPath());
                    }
                    java.nio.file.Files.delete(current.toPath());
                    kept.put(name, old);
                    done.removeIf(line -> line.equals(name) || line.startsWith(name + " "));
                } catch (Exception exception) {
                    replaced = false; // попробуем при следующем запуске / try again on the next start
                    this.plugin.getLogger().warning("menus/" + name + ": " + exception.getMessage());
                }
            }
            if (replaced) {
                done.add("new menus 1.5.7");
            }
            changed = true;
            if (!kept.isEmpty()) {
                this.plugin.getLogger().info("New menus with the Donation shop and Privileges buttons: " + String.join(", ", kept.keySet()) + "; the old files: menus/before-1.5.7/");
            }
        }
        for (String name : DEFAULTS) {
            String hash = hashResource(name);
            String mark = name + " " + hash;
            File current = new File(folder, name);
            if (done.contains(mark)) {
                continue;
            }
            String recorded = done.stream().filter(line -> line.startsWith(name + " ")).findFirst().orElse(null);
            if (recorded != null || done.contains(name)) {
                // уже ставилось: обновляем, только если файл не правили (совпадает с прошлой версией) / installed before: update only an unedited file
                String old = recorded == null ? null : recorded.substring(name.length() + 1);
                boolean stock = old != null ? old.equals(hashFile(current)) : stockExample(name, current);
                if (current.isFile() && stock && hash != null) {
                    current.delete();
                } else {
                    // правили («!») или удалили («-») — больше не трогаем / edited ("!") or deleted ("-") — never touched again
                    String keep = name + (current.isFile() ? " !" : " -");
                    if (!keep.equals(recorded) || done.contains(name)) {
                        done.remove(name);
                        if (recorded != null) {
                            done.remove(recorded);
                        }
                        done.add(keep);
                        changed = true;
                    }
                    continue;
                }
                done.remove(recorded);
                done.remove(name);
            }
            File target = new File(folder, name);
            boolean own = target.exists(); // свой файл с таким именем — не трогаем / your own file with this name — kept
            if (!own && this.plugin.getResource("menus/" + name) != null) {
                this.plugin.saveResource("menus/" + name, false);
                if (!folder.getName().equals("menus")) {
                    File saved = new File(this.plugin.getDataFolder(), "menus/" + name);
                    if (saved.renameTo(target)) {
                        new File(this.plugin.getDataFolder(), "menus").delete();
                    }
                }
            }
            done.add(own ? name + " !" : new File(folder, name).isFile() ? name + " " + hashFile(new File(folder, name)) : mark);
            changed = true;
        }
        if (!done.contains("smith 1.5.5")) {
            // 1.5.5, один раз: кнопка кузнеца и в тех меню, которые админ правил; остальные кнопки на месте
            // 1.5.5, once: the smith's button also in the menus the admin edited; the other buttons stay
            for (String name : List.of("anarchy.yml", "survival.yml")) {
                File current = new File(folder, name);
                try (java.io.InputStream in = this.plugin.getResource("menus/" + name)) {
                    if (in == null || !current.isFile()) {
                        continue;
                    }
                    String stock = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                    String fresh = com.igrobar.ibeconomy.config.ConfigUpgrade.menuButton(java.nio.file.Files.readString(current.toPath()), stock, "smith", "smith");
                    if (fresh != null) {
                        java.nio.file.Files.writeString(current.toPath(), fresh);
                        this.plugin.getLogger().info("menus/" + name + ": the smith's button was added.");
                    }
                } catch (java.io.IOException exception) {
                    this.plugin.getLogger().warning("menus/" + name + ": " + exception.getMessage());
                }
            }
            done.add("smith 1.5.5");
            changed = true;
        }
        if (!done.contains("arena 1.6.0")) {
            // 1.6.0, один раз: меч «PvP-арена» открывает окно арены плагина и в меню, которые админ правил; пока арен нет — та же команда /warp pvp
            // 1.6.0, once: the "PvP arena" sword opens the plugin's arena window in edited menus too; while there are no arenas — the same command /warp pvp
            for (String name : List.of("anarchy.yml", "survival.yml")) {
                File current = new File(folder, name);
                try {
                    String text = current.isFile() ? java.nio.file.Files.readString(current.toPath()) : "";
                    String fresh = arenaButton(text);
                    if (!fresh.equals(text)) {
                        java.nio.file.Files.writeString(current.toPath(), fresh);
                        this.plugin.getLogger().info("menus/" + name + ": the PvP button opens the arena window (/warp pvp while there are no arenas).");
                    }
                } catch (java.io.IOException exception) {
                    this.plugin.getLogger().warning("menus/" + name + ": " + exception.getMessage());
                }
            }
            done.add("arena 1.6.0");
            changed = true;
        }
        if (!kept.isEmpty()) {
            // свои карты, команда и предмет в руке остаются от прежнего меню / the maps, the command and the hand item stay from the former menu
            kept.forEach((name, old) -> {
                File current = new File(folder, name);
                try {
                    String text = java.nio.file.Files.readString(current.toPath());
                    for (String key : List.of("maps", "command", "hand-item")) {
                        if (old.isSet(key) && !old.get(key).equals(YamlConfiguration.loadConfiguration(current).get(key))) {
                            String next = YamlCards.set(text, old.get(key), List.of(key));
                            text = next == null ? text : next;
                        }
                    }
                    java.nio.file.Files.writeString(current.toPath(), text);
                } catch (java.io.IOException exception) {
                    this.plugin.getLogger().warning("menus/" + name + ": " + exception.getMessage());
                }
            });
            // значения перенесены — для следующих обновлений это снова готовое меню / with the values carried over it is a stock menu again for later updates
            kept.keySet().forEach(name -> {
                done.removeIf(line -> line.equals(name) || line.startsWith(name + " "));
                done.add(name + (hashResource(name) != null && hashResource(name).equals(hashFile(new File(folder, name))) ? " " + hashResource(name) : " !"));
            });
        }
        if (changed) {
            try {
                java.nio.file.Files.write(installed.toPath(), done, java.nio.charset.StandardCharsets.UTF_8);
            } catch (Exception exception) {
                this.plugin.getLogger().fine("menus/.installed: " + exception.getMessage());
            }
        }
        this.loadFolder(folder, "");
        this.loadVolume();
    }

    private void loadFolder(File folder, String prefix) {
        File[] files = folder.listFiles();
        if (files == null) {
            return;
        }
        java.util.Arrays.sort(files);
        for (File file : files) {
            if (file.isDirectory()) {
                if (file.getName().startsWith("before-")) {
                    continue; // 1.4.8: копии старых меню — не загружаются / old menu copies are not loaded
                }
                this.loadFolder(file, prefix + file.getName() + "/");
                continue;
            }
            if (!file.getName().endsWith(".yml")) {
                continue;
            }
            YamlConfiguration yaml = new YamlConfiguration();
            try {
                yaml.load(file);
            } catch (Exception exception) {
                this.plugin.getLogger().warning("menus/" + prefix + file.getName() + ": " + exception.getMessage());
                continue;
            }
            String name = file.getName().substring(0, file.getName().length() - 4).toLowerCase(Locale.ROOT);
            this.menus.put(name, yaml);
        }
    }

    /** 1.5.6: заголовок меню для кнопок-голограмм, без страниц. / A menu's title for button holograms, without the pages. */
    String titleOf(String name) {
        ConfigurationSection menu = this.menus.get(name);
        String title = menu == null ? "" : str(menu, "title", str(menu, "menu-title", str(menu, "menu_title", "")));
        title = title.replaceAll("\\(?\\{page\\}.*$|%[^%\\s]+%", "").trim();
        return Text.strip(Text.color(title)).isBlank() ? name : title;
    }

    /** 1.5.7: значок карты — как у её кнопки в меню хаба. / A map's icon — the one of its button in the hub menu. */
    Material mapIcon(String map, Material other) {
        ConfigurationSection items = sub(this.menus.get("hub"), "items");
        String wanted = map.toLowerCase(Locale.ROOT);
        for (String id : items == null ? List.<String>of() : new ArrayList<>(items.getKeys(false))) {
            ConfigurationSection one = items.getConfigurationSection(id);
            if (one != null && strings(one, "actions.any").stream().anyMatch(line -> line.toLowerCase(Locale.ROOT).matches("\\[(?:action|open)].*\\b" + java.util.regex.Pattern.quote(wanted) + "\\b.*"))) {
                Material icon = Menu.material(str(one, "material", ""), null);
                if (icon != null && icon.isItem()) {
                    return icon;
                }
            }
        }
        return other;
    }

    public Collection<String> names() {
        return this.menus.keySet();
    }

    /**
     * 1.5.4: меню этой карты, которое открывает предмет в руке (hand-item: true и своя карта в maps); null — нет такого.
     * 1.5.4: this map's menu opened by the hand item (hand-item: true and the map listed in maps); null — none.
     */
    String handMenu(Player player) {
        for (Map.Entry<String, YamlConfiguration> entry : this.menus.entrySet()) {
            List<String> maps = strings(entry.getValue(), "maps");
            if (!maps.isEmpty() && bool(entry.getValue(), "hand-item", false) && this.here(player, maps)) {
                return entry.getKey();
            }
        }
        return null;
    }

    /**
     * 1.5.4: главное меню для игрока: на карте со своим меню (hand-item: true) — оно, на остальных — menu.home-menu; null — нет.
     * 1.5.4: the player's main menu: on a map with its own menu (hand-item: true) — that one, elsewhere menu.home-menu; null — none.
     */
    public boolean openHome(Player player) {
        String map = this.homeFor(player);
        if (map != null) {
            this.open(player, map, false, false);
        }
        return map != null;
    }

    String homeFor(Player player) {
        String map = this.enabled ? this.handMenu(player) : null;
        String home = this.plugin.getConfig().getString("menu.home-menu", "");
        if (map != null || home == null || home.isBlank()) {
            return map;
        }
        // 1.5.7: в настройке осталось меню, которого больше нет (main до 1.5.4), — меню хаба / the setting names a menu that is gone (main before 1.5.4) — the hub menu
        return this.exists(home) ? home : this.exists("hub") ? "hub" : null;
    }

    // ------------------------------------------------------------------ 1.5.5: one-world servers

    /** Меню какой карты игрок смотрел последним на сервере с одним миром. / Which map's menu the player viewed last on a one-world server. */
    private final Map<UUID, List<String>> viewed = new java.util.concurrent.ConcurrentHashMap<>();
    private final Map<UUID, Map.Entry<String, Long>> noticed = new java.util.concurrent.ConcurrentHashMap<>();

    /**
     * 1.5.5: новый сервер: обычный мир один, он не хаб и не вписан ни в одно меню карт. Тогда меню и магазины других карт открываются
     * для просмотра с подсказкой в чате. Выключается сам, как только карты настроены; menu.one-world-preview: false — никогда.
     * 1.5.5: a new server: one normal world, not a hub and not listed in any map menu. Then menus and shops of other maps open to look
     * around, with a hint in the chat. Goes off by itself once maps are set up; menu.one-world-preview: false — never.
     */
    boolean preview() {
        if (!this.plugin.getConfig().getBoolean("menu.one-world-preview", true) || this.plugin.settings().networkEnabled) {
            return false;
        }
        List<org.bukkit.World> normal = Bukkit.getWorlds().stream().filter(world -> world.getEnvironment() == org.bukkit.World.Environment.NORMAL).toList();
        if (normal.size() != 1 || List.of("hub", "lobby", "spawn").contains(normal.get(0).getName().toLowerCase(Locale.ROOT))) {
            return false;
        }
        for (YamlConfiguration menu : this.menus.values()) {
            for (String map : bool(menu, "hand-item", false) ? strings(menu, "maps") : List.<String>of()) {
                if (this.groupNamed(map) != null || Bukkit.getWorld(map.trim()) != null) {
                    return false;
                }
            }
        }
        return true;
    }

    /** Смотрел ли игрок меню одной из этих карт. / Whether the player viewed a menu of one of these maps. */
    boolean viewed(Player player, List<String> maps) {
        List<String> last = this.viewed.get(player.getUniqueId());
        return last != null && maps.stream().anyMatch(map -> last.stream().anyMatch(map.trim()::equalsIgnoreCase));
    }

    boolean viewedAny(Player player) {
        return this.viewed.containsKey(player.getUniqueId());
    }

    /** «Карты пока нет, открыто для просмотра» — не чаще раза в минуту про одно и то же. / "No such map yet" — once a minute per file. */
    void previewNotice(Player player, List<String> maps, String file) {
        Map.Entry<String, Long> last = this.noticed.get(player.getUniqueId());
        long now = System.currentTimeMillis();
        if (last != null && last.getKey().equals(file) && now - last.getValue() < 60_000L) {
            return;
        }
        this.noticed.put(player.getUniqueId(), Map.entry(file, now));
        this.send(player, "one-world-open", "%map%", maps.get(0));
        if (player.hasPermission("ibeconomy.admin")) {
            this.raw(player, "one-world-admin", "%file%", file, "%world%", player.getWorld().getName());
        }
    }

    /** Мира кнопки нет, сервер с одним миром: открыть меню этой карты; меню нет — сказать, что кнопка для примера. / The button's world is missing. */
    boolean previewWorld(Player player, String wanted) {
        if (!this.enabled || !this.preview()) {
            return false;
        }
        List<String> names = List.of(wanted.split("\\|"));
        String key = null;
        for (Map.Entry<String, YamlConfiguration> entry : this.menus.entrySet()) {
            if (key == null && strings(entry.getValue(), "maps").stream().anyMatch(map -> names.stream().anyMatch(map.trim()::equalsIgnoreCase))) {
                key = entry.getKey();
            }
        }
        if (key == null && wanted.equalsIgnoreCase(this.plugin.getConfig().getString("menu.hub-world", "hub")) && this.exists("hub")) {
            key = "hub";
        }
        if (key == null) {
            this.send(player, "one-world-example", "%world%", names.get(0));
            if (player.hasPermission("ibeconomy.admin")) {
                this.raw(player, "one-world-example-admin", "%file%", "menus/hub.yml");
            }
            return true;
        }
        String menu = key;
        // после [close] той же кнопки / after the same button's [close]
        this.plugin.tasks().playerLater(player, () -> this.open(player, menu, true, false), 1L);
        return true;
    }

    @EventHandler
    public void onLeave(org.bukkit.event.player.PlayerQuitEvent event) {
        this.viewed.remove(event.getPlayer().getUniqueId());
        this.noticed.remove(event.getPlayer().getUniqueId());
    }

    /** Сменил карту — «Назад» не ведёт в меню прежней. / Another map — Back never leads to the previous map's menu. */
    @EventHandler
    public void onWorld(org.bukkit.event.player.PlayerChangedWorldEvent event) {
        this.plugin.extras().mainMenu().forget(event.getPlayer());
    }

    public boolean exists(String name) {
        return name != null && this.menus.containsKey(name.toLowerCase(Locale.ROOT));
    }

    // ------------------------------------------------------------------ keys: ours (kebab) or DeluxeMenus (snake)

    static Object opt(ConfigurationSection section, String key) {
        if (section == null) {
            return null;
        }
        Object value = section.get(key);
        if (value == null) {
            value = section.get(key.replace('-', '_'));
        }
        return value;
    }

    static String str(ConfigurationSection section, String key, String fallback) {
        Object value = opt(section, key);
        return value == null ? fallback : String.valueOf(value);
    }

    static List<String> strings(ConfigurationSection section, String key) {
        Object value = opt(section, key);
        List<String> result = new ArrayList<>();
        if (value instanceof List<?> list) {
            for (Object entry : list) {
                if (entry != null) {
                    result.add(String.valueOf(entry));
                }
            }
        } else if (value != null && !(value instanceof ConfigurationSection)) {
            result.add(String.valueOf(value));
        }
        return result;
    }

    static ConfigurationSection sub(ConfigurationSection section, String key) {
        Object value = opt(section, key);
        return value instanceof ConfigurationSection child ? child : null;
    }

    static int integer(ConfigurationSection section, String key, int fallback) {
        Object value = opt(section, key);
        if (value instanceof Number number) {
            return number.intValue();
        }
        try {
            return value == null ? fallback : Integer.parseInt(String.valueOf(value).trim());
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    static boolean bool(ConfigurationSection section, String key, boolean fallback) {
        Object value = opt(section, key);
        return value == null ? fallback : Boolean.parseBoolean(String.valueOf(value));
    }

    /** Команды открытия меню. / The menu's open commands. */
    static List<String> commandsOf(ConfigurationSection menu) {
        List<String> result = new ArrayList<>();
        for (String key : new String[] {"command", "open-command", "commands", "open-commands-names"}) {
            for (String value : strings(menu, key)) {
                String clean = value.trim().toLowerCase(Locale.ROOT);
                if (clean.startsWith("/")) {
                    clean = clean.substring(1);
                }
                if (!clean.isEmpty() && !clean.contains(" ") && !result.contains(clean)) {
                    result.add(clean);
                }
            }
        }
        return result;
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        CustomMenus self = this;
        List<BaseCommand> list = new ArrayList<>();
        list.add(new BaseCommand(this.plugin, this.commandName("ibmenus"), this.commandAliases(List.of("cmenu")), null) {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                String sub = args.length == 0 ? "list" : args[0].toLowerCase(Locale.ROOT);
                switch (sub) {
                    case "open" -> {
                        // /ibmenus open <меню> [игрок|-] [аргументы...] / /ibmenus open <menu> [player|-] [arguments...]
                        if (args.length < 2) {
                            this.send(sender, "cm-usage", "%label%", label);
                            return;
                        }
                        String extra = args.length > 3 ? " " + String.join(" ", java.util.Arrays.copyOfRange(args, 3, args.length)) : "";
                        Player target = sender instanceof Player player ? player : null;
                        if (args.length >= 3 && !args[2].equals("-")) {
                            if (!sender.hasPermission("ibeconomy.menus.admin")) {
                                this.send(sender, "no-permission");
                                return;
                            }
                            target = Bukkit.getPlayerExact(args[2]);
                            if (target == null) {
                                this.send(sender, "player-not-found", "%player%", args[2]);
                                return;
                            }
                            Player finalTarget = target;
                            this.plugin.tasks().player(target, () -> self.open(finalTarget, args[1] + extra, true, false));
                            return;
                        }
                        if (target == null) {
                            this.send(sender, "players-only");
                            return;
                        }
                        Player finalTarget = target;
                        this.plugin.tasks().player(target, () -> self.open(finalTarget, args[1] + extra, false, false));
                    }
                    case "reload" -> {
                        if (!sender.hasPermission("ibeconomy.menus.admin")) {
                            this.send(sender, "no-permission");
                            return;
                        }
                        this.plugin.reload();
                        this.send(sender, "cm-reloaded", "%count%", String.valueOf(self.menus.size()));
                    }
                    default -> {
                        if (!sender.hasPermission("ibeconomy.menus.admin")) {
                            this.send(sender, "cm-usage", "%label%", label);
                            return;
                        }
                        List<String> lines = new ArrayList<>();
                        for (Map.Entry<String, YamlConfiguration> entry : self.menus.entrySet()) {
                            List<String> commands = commandsOf(entry.getValue());
                            lines.add(entry.getKey() + (commands.isEmpty() ? "" : " (/" + String.join(", /", commands) + ")"));
                        }
                        this.send(sender, "cm-list", "%count%", String.valueOf(lines.size()), "%menus%", String.join(", ", lines));
                    }
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return sender.hasPermission("ibeconomy.menus.admin") ? List.of("open", "list", "reload") : List.of("open");
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("open")) {
                    return new ArrayList<>(self.menus.keySet());
                }
                if (args.length == 3 && args[0].equalsIgnoreCase("open")) {
                    return players();
                }
                return List.of();
            }
        });
        // своя команда у каждого меню / every menu's own command
        List<String> taken = new ArrayList<>();
        for (Map.Entry<String, YamlConfiguration> entry : this.menus.entrySet()) {
            List<String> commands = commandsOf(entry.getValue());
            commands.removeIf(taken::contains);
            if (commands.isEmpty()) {
                continue;
            }
            taken.addAll(commands);
            String name = entry.getKey();
            list.add(new BaseCommand(this.plugin, commands.get(0), commands.subList(1, commands.size()), null) {
                @Override
                protected void run(CommandSender sender, String label, String[] args) {
                    if (sender instanceof Player player) {
                        // /shop ores — слова после команды становятся аргументами меню / words after the command are the menu's arguments
                        String line = args.length == 0 ? name : name + " " + String.join(" ", args);
                        this.plugin.tasks().player(player, () -> self.open(player, line, false, false));
                    } else {
                        this.send(sender, "players-only");
                    }
                }
            });
        }
        return list;
    }

    // ------------------------------------------------------------------ opening

    /**
     * Открыть меню. force — без проверки прав и условий (админ открыл игроку). fromMenu — открыто из другого меню
     * (для кнопки «назад»). Возвращает false, если меню нет.
     * Open a menu. force — skip permissions and requirements. fromMenu — opened from another menu (for [back]).
     */
    public boolean open(Player player, String name, boolean force, boolean fromMenu) {
        return this.open(player, name, force, fromMenu, 0);
    }

    boolean open(Player player, String name, boolean force, boolean fromMenu, int page) {
        if (!this.enabled || name == null) {
            return false;
        }
        String trimmed = name.trim();
        int space = trimmed.indexOf(' ');
        String key = (space < 0 ? trimmed : trimmed.substring(0, space)).toLowerCase(Locale.ROOT);
        String given = space < 0 ? "" : trimmed.substring(space + 1).trim();
        if (!force && (key.equals("main") || !key.equals("hub") && key.equalsIgnoreCase(this.plugin.getConfig().getString("menu.home-menu", "")))) {
            // 1.5.4: главное меню — это меню карты, на которой стоит игрок (/ibm, старые кнопки, NPC) / the main menu is the menu of the player's map
            String map = this.handMenu(player);
            if (map == null && key.equals("main")) {
                map = this.homeFor(player);
            }
            if (map != null) {
                key = map.toLowerCase(Locale.ROOT);
            }
        }
        if (key.equals("main") && !this.menus.containsKey(key)) {
            this.plugin.extras().mainMenu().open(player, false); // main.yml больше нет — меню экономики / main.yml is gone — the economy menu
            return true;
        }
        YamlConfiguration menu = this.menus.get(key);
        if (menu == null) {
            this.send(player, "cm-not-found", "%menu%", key, "%menus%", String.join(", ", this.menus.keySet()));
            return false;
        }
        // 1.5.4: maps: [anarchy] — меню только этих карт, даже если его открывает админ или кнопка / a menu of these maps only, whoever opens it
        List<String> maps = strings(menu, "maps");
        if (!this.here(player, maps)) {
            if (!this.preview()) {
                this.onlyHere(player, maps, "menus/" + key + ".yml");
                return true;
            }
            this.viewed.put(player.getUniqueId(), maps);
            this.previewNotice(player, maps, "menus/" + key + ".yml");
        }
        if (!fromMenu) {
            this.did(player.getUniqueId(), "menu", key); // 1.5.7
        }
        // аргументы: args: [category] — /shop ores → {category} = ores; последний берёт остаток строки
        // arguments: args: [category] — /shop ores → {category} = ores; the last one takes the rest of the line
        List<String> names = strings(menu, "args");
        Map<String, String> values = new HashMap<>();
        if (!names.isEmpty()) {
            String[] parts = given.isEmpty() ? new String[0] : given.split("\\s+", names.size());
            if (parts.length < names.size()) {
                String usage = str(menu, "args-usage-message", "");
                List<String> commands = commandsOf(menu);
                String shown = "<" + String.join("> <", names) + ">";
                if (usage.isBlank()) {
                    this.send(player, "cm-args-usage", "%command%", commands.isEmpty() ? "ibmenus open " + key + " -" : commands.get(0),
                            "%args%", shown);
                } else {
                    player.sendMessage(this.text(player, usage.replace("{args}", shown)));
                }
                return true;
            }
            for (int i = 0; i < names.size(); i++) {
                values.put(names.get(i), parts[i]);
            }
        }
        Map<String, String> before = this.arguments.get(player.getUniqueId());
        this.arguments.put(player.getUniqueId(), values);
        if (!force) {
            String permission = str(menu, "permission", "");
            if (!permission.isBlank() && !player.hasPermission(permission)) {
                String deny = str(menu, "permission-message", "");
                if (deny.isBlank()) {
                    this.send(player, "no-permission");
                } else {
                    player.sendMessage(this.text(player, deny));
                }
                this.restore(player, before);
                return true;
            }
            ConfigurationSection requirement = sub(menu, "open-requirement");
            if (requirement != null && !this.requirements(player, requirement, null)) {
                this.restore(player, before);
                return true;
            }
        }
        View current = player.getOpenInventory().getTopInventory().getHolder() instanceof View view ? view : null;
        MainMenu trail = this.plugin.extras().mainMenu();
        if (fromMenu && current != null && !(current.name.equals(key) && current.args.equals(given))) {
            trail.cameFrom(player, current.token());
        }
        trail.arrived(player, "custom:" + (given.isEmpty() ? key : key + " " + given));
        View view = new View(this, key, given, menu, player, Math.max(0, page));
        view.render();
        view.switching = current != null;
        player.openInventory(view.inventory);
        this.run(player, strings(menu, "open-commands"), view);
        int seconds = integer(menu, "update-interval", 0);
        if (seconds > 0) {
            this.schedule(view, seconds);
        }
        return true;
    }

    private void schedule(View view, int seconds) {
        this.plugin.tasks().playerLater(view.player, () -> {
            if (view.player.isOnline() && view.player.getOpenInventory().getTopInventory().getHolder() == view) {
                view.render();
                this.schedule(view, seconds);
            }
        }, Math.max(1, seconds) * 20L);
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        if (event.getInventory().getHolder() instanceof View view && event.getPlayer() instanceof Player player) {
            this.run(player, strings(view.menu, "close-commands"), null);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.arguments.remove(event.getPlayer().getUniqueId());
    }

    // ------------------------------------------------------------------ the view

    /** Открытое меню игрока. / A player's open menu. */
    static final class View implements MenuHolder {
        final CustomMenus owner;
        final String name;
        /** Это меню в следе окон. / This menu in the trail of windows. */
        String token() {
            return "custom:" + (this.args.isEmpty() ? this.name : this.name + " " + this.args);
        }

        /** Аргументы, с которыми открыто (для страниц и «назад»). / The arguments it was opened with (for pages and back). */
        final String args;
        final YamlConfiguration menu;
        final Player player;
        final Inventory inventory;
        final Map<Integer, ConfigurationSection> shown = new HashMap<>();
        int page;
        int pages = 1;
        boolean switching;

        View(CustomMenus owner, String name, String args, YamlConfiguration menu, Player player, int page) {
            this.owner = owner;
            this.name = name;
            this.args = args;
            this.menu = menu;
            this.player = player;
            int size = integer(menu, "size", 0);
            int rows = integer(menu, "rows", 0);
            if (size <= 0) {
                size = (rows > 0 ? rows : 3) * 9;
            }
            size = Math.max(9, Math.min(54, (size + 8) / 9 * 9));
            this.pages = Math.max(1, integer(menu, "pages", 0));
            ConfigurationSection items = sub(menu, "items");
            if (items != null) {
                for (String key : items.getKeys(false)) {
                    ConfigurationSection item = items.getConfigurationSection(key);
                    if (item != null) {
                        this.pages = Math.max(this.pages, integer(item, "page", 1));
                    }
                }
            }
            this.page = Math.min(page, this.pages - 1);
            String title = owner.text(player, str(menu, "title", str(menu, "menu-title", "&8" + name))
                    .replace("{page}", String.valueOf(this.page + 1)).replace("{pages}", String.valueOf(this.pages)));
            // без обрезки: цвета HEX/градиент удлиняют строку, а видимый текст короткий / no cut: HEX colours make the string long
            this.inventory = Bukkit.createInventory(this, size, PrivatWindow.tint(title, str(menu, "title-color", "")));
        }

        @Override
        public Inventory getInventory() {
            return this.inventory;
        }

        void render() {
            this.inventory.clear();
            this.shown.clear();
            int size = this.inventory.getSize();
            // рамка и заливка / frame and fill
            String frame = str(this.menu, "frame", "");
            if (!frame.isBlank()) {
                ItemStack pane = this.owner.pane(this.player, Menu.material(frame, Material.GRAY_STAINED_GLASS_PANE), strings(this.menu, "frame-lore"));
                for (int slot = 0; slot < size; slot++) {
                    int row = slot / 9;
                    int column = slot % 9;
                    if (row == 0 || row == size / 9 - 1 || column == 0 || column == 8) {
                        this.inventory.setItem(slot, pane);
                    }
                }
            }
            ConfigurationSection items = sub(this.menu, "items");
            if (items != null) {
                // кандидаты на ячейку: по priority (меньше — важнее) / candidates per slot by priority (lower wins)
                Map<Integer, List<ConfigurationSection>> bySlot = new HashMap<>();
                for (String key : items.getKeys(false)) {
                    ConfigurationSection item = items.getConfigurationSection(key);
                    if (item == null) {
                        continue;
                    }
                    int page = integer(item, "page", 1);
                    if (page > 0 && page - 1 != this.page) {
                        continue;
                    }
                    for (int slot : slots(item, size)) {
                        bySlot.computeIfAbsent(slot, s -> new ArrayList<>()).add(item);
                    }
                }
                for (Map.Entry<Integer, List<ConfigurationSection>> entry : bySlot.entrySet()) {
                    List<ConfigurationSection> list = entry.getValue();
                    list.sort((a, b) -> Integer.compare(integer(a, "priority", 0), integer(b, "priority", 0)));
                    for (ConfigurationSection item : list) {
                        if (!this.owner.visible(this.player, item)) {
                            continue;
                        }
                        ItemStack stack = this.owner.build(this.player, item);
                        if (stack != null) {
                            // 1.5.4: сайт — первой строкой, если он задан; site: false в файле меню — без него / the site goes first when set; site: false — without it
                            this.inventory.setItem(entry.getKey(), bool(this.menu, "site", true) ? Look.signed(stack) : stack);
                            this.shown.put(entry.getKey(), item);
                        }
                        break;
                    }
                }
            }
            String fill = str(this.menu, "fill", "");
            if (!fill.isBlank()) {
                ItemStack pane = this.owner.pane(this.player, Menu.material(fill, Material.BLACK_STAINED_GLASS_PANE), strings(this.menu, "fill-lore"));
                for (int slot = 0; slot < size; slot++) {
                    ItemStack current = this.inventory.getItem(slot);
                    if (current == null || current.getType() == Material.AIR) {
                        this.inventory.setItem(slot, pane);
                    }
                }
            }
        }

        @Override
        public void click(IBEconomy plugin, Player player, int slot, boolean shift, boolean right) {
            this.click(plugin, player, slot, shift ? (right ? ClickType.SHIFT_RIGHT : ClickType.SHIFT_LEFT) : (right ? ClickType.RIGHT : ClickType.LEFT));
        }

        @Override
        public void click(IBEconomy plugin, Player player, int slot, ClickType type) {
            ConfigurationSection item = this.shown.get(slot);
            if (item != null) {
                // следующим тиком: из обработчика клика нельзя безопасно открывать другое окно
                // next tick: opening another window from inside the click handler is unsafe
                plugin.tasks().player(player, () -> this.owner.clicked(player, this, item, type));
            }
        }
    }

    /** 1.5.8: стекло рамки или заливки с надписью при наведении: первая строка — название, остальные под ним; пусто — без надписи. / A pane with a text on hover: the first line is the name, the rest go below; empty — no text. */
    ItemStack pane(Player player, Material material, List<String> lines) {
        List<String> shown = new ArrayList<>();
        for (String line : lines) {
            if (line.contains("%ibeco_site%") && Look.site(this.plugin, "menus").isEmpty()) {
                continue;
            }
            shown.addAll(List.of(this.text(player, line).split("\\n", -1)));
        }
        if (shown.stream().allMatch(line -> Text.strip(line).isBlank())) {
            return blank(material);
        }
        return Menu.item(material, shown.get(0).isBlank() ? " " : shown.get(0), new ArrayList<>(shown.subList(1, shown.size())));
    }

    static ItemStack blank(Material material) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(" ");
            item.setItemMeta(meta);
        }
        return item;
    }

    /** slot: 13, slots: [0-8, 45, "46,47"]. */
    static List<Integer> slots(ConfigurationSection item, int size) {
        List<String> raw = new ArrayList<>(strings(item, "slots"));
        raw.addAll(strings(item, "slot"));
        List<Integer> result = new ArrayList<>();
        for (String entry : raw) {
            for (String part : entry.split(",")) {
                String clean = part.trim();
                if (clean.isEmpty()) {
                    continue;
                }
                try {
                    int dash = clean.indexOf('-', 1);
                    if (dash > 0) {
                        int from = Integer.parseInt(clean.substring(0, dash).trim());
                        int to = Integer.parseInt(clean.substring(dash + 1).trim());
                        for (int slot = Math.min(from, to); slot <= Math.max(from, to); slot++) {
                            if (slot >= 0 && slot < size && !result.contains(slot)) {
                                result.add(slot);
                            }
                        }
                    } else {
                        int slot = Integer.parseInt(clean);
                        if (slot >= 0 && slot < size && !result.contains(slot)) {
                            result.add(slot);
                        }
                    }
                } catch (NumberFormatException ignored) {
                    // не число / not a number
                }
            }
        }
        return result;
    }

    // ------------------------------------------------------------------ texts

    /** {t:ключ}, %player%, {player}, PlaceholderAPI, цвета. / {t:key}, %player%, PlaceholderAPI, colours. */
    String text(Player player, String raw) {
        if (raw == null) {
            return "";
        }
        String language = this.plugin.lang().languageOf(player);
        String result = this.actionTexts(player, Traders.translate(raw, key -> this.plugin.lang().raw(language, key)));
        if (player != null) {
            result = this.args(player, result);
            result = this.own(player, result.replace("%player%", player.getName()).replace("{player}", player.getName()));
            result = Papi.apply(player, result);
        }
        return Text.color(result);
    }

    private static final java.util.regex.Pattern ACTION_TEXT = java.util.regex.Pattern.compile("\\{action-(name|about):([^{}]+)}");

    /**
     * 1.5.8: {action-name:bank} и {action-about:bank} — название и описание действия плагина на языке того, кто смотрит.
     * 1.5.8: {action-name:bank} and {action-about:bank} — the name and the description of a plugin action in the viewer's language.
     */
    String actionTexts(Player player, String text) {
        if (text == null || !text.contains("{action-")) {
            return text;
        }
        java.util.regex.Matcher matcher = ACTION_TEXT.matcher(text);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            String action = matcher.group(2).trim();
            String value = matcher.group(1).equals("name") ? this.plugin.extras().holograms().actionTitle(action, this.plugin.lang().languageOf(player))
                    : player == null ? "" : String.join("\n", this.plugin.extras().editor().aboutAction(player, action)).replace("\u00a7f", "&7");
            matcher.appendReplacement(out, java.util.regex.Matcher.quoteReplacement(value));
        }
        return matcher.appendTail(out).toString();
    }

    /** {имя} → значение аргумента открытого меню. / {name} → the open menu's argument value. */
    private String args(Player player, String text) {
        Map<String, String> values = this.arguments.get(player.getUniqueId());
        if (values == null || values.isEmpty() || text.indexOf('{') < 0) {
            return text;
        }
        String result = text;
        for (Map.Entry<String, String> entry : values.entrySet()) {
            result = result.replace("{" + entry.getKey() + "}", entry.getValue());
        }
        return result;
    }

    private void restore(Player player, Map<String, String> before) {
        if (before == null) {
            this.arguments.remove(player.getUniqueId());
        } else {
            this.arguments.put(player.getUniqueId(), before);
        }
    }

    /** Свои %ibeco_…% — работают и без PlaceholderAPI. / Our own %ibeco_…% — work without PlaceholderAPI too. */
    private String own(Player player, String text) {
        if (text.indexOf("%ibeco_") < 0) {
            return text;
        }
        Matcher matcher = OWN.matcher(text);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            String value = com.igrobar.ibeconomy.hook.Placeholders.resolve(this.plugin, player, matcher.group(1));
            if (value == null || value.isEmpty()) {
                value = this.plugin.extras().placeholder(player, matcher.group(1).toLowerCase(Locale.ROOT));
            }
            matcher.appendReplacement(out, Matcher.quoteReplacement(value == null ? matcher.group(0) : value));
        }
        matcher.appendTail(out);
        return out.toString();
    }

    // ------------------------------------------------------------------ items

    boolean visible(Player player, ConfigurationSection item) {
        // feature: bank — кнопка видна, только если функция включена / shown only when the feature is on
        // 1.5.4: worlds — кнопка только в этих мирах, if-world — только если такой мир есть / only in these worlds; only if such a world exists
        List<String> worlds = strings(item, "worlds");
        if (!worlds.isEmpty() && worlds.stream().noneMatch(world -> world.trim().equalsIgnoreCase(player.getWorld().getName()))) {
            return false;
        }
        String must = str(item, "if-world", "");
        if (!must.isBlank() && Bukkit.getWorlds().stream().noneMatch(world -> world.getName().equalsIgnoreCase(must.trim()))) {
            return false;
        }
        String feature = str(item, "feature", "");
        if (!feature.isBlank() && !MainMenu.available(this.plugin, feature)) {
            return false;
        }
        // 1.5.5: товар, которого нет в версии сервера, не продаётся / goods this server version doesn't have are not sold
        ConfigurationSection goods = sub(item, "shop");
        if (goods != null && Menu.missing(str(goods, "item", "").isBlank() ? str(item, "material", "STONE") : str(goods, "item", ""))) {
            return false;
        }
        String permission = str(item, "permission", "");
        if (!permission.isBlank()) {
            boolean negate = permission.startsWith("!");
            if (player.hasPermission(negate ? permission.substring(1) : permission) == negate) {
                return false;
            }
        }
        ConfigurationSection requirement = sub(item, "view-requirement");
        return requirement == null || this.check(player, requirement, null, false);
    }

    ItemStack build(Player player, ConfigurationSection item) {
        String materialName = this.text(player, str(item, "material", str(item, "icon", "STONE"))).trim();
        ItemStack stack = this.material(player, materialName);
        int amount = integer(item, "amount", 1);
        stack.setAmount(Math.max(1, Math.min(stack.getMaxStackSize(), amount)));
        ItemMeta meta = stack.getItemMeta();
        if (meta == null) {
            return stack;
        }
        String name = str(item, "name", str(item, "display-name", null));
        if (name != null) {
            meta.setDisplayName(this.text(player, name));
        }
        List<String> lore = new ArrayList<>();
        for (String line : strings(item, "lore")) {
            if (line.contains("%ibeco_site%") && Look.site(this.plugin, "menus").isEmpty()) {
                continue; // 1.5.4: сайт не задан — строки нет / no site — no line
            }
            for (String part : this.text(player, line).split("\\n")) {
                lore.add(part);
            }
        }
        ConfigurationSection shop = sub(item, "shop");
        if (shop != null && bool(shop, "lore", true)) {
            lore.addAll(this.shopLore(player, item, shop));
        }
        if (!lore.isEmpty()) {
            meta.setLore(lore);
        }
        int model = integer(item, "model-data", integer(item, "custom-model-data", 0));
        if (model > 0) {
            try {
                meta.setCustomModelData(model);
            } catch (Throwable ignored) {
                // старое ядро / old server
            }
        }
        String itemModel = str(item, "item-model", "");
        if (!itemModel.isBlank()) {
            try {
                NamespacedKey key = NamespacedKey.fromString(itemModel.toLowerCase(Locale.ROOT));
                meta.getClass().getMethod("setItemModel", NamespacedKey.class).invoke(meta, key);
            } catch (Throwable ignored) {
                // до 1.21.4 нет item-model / no item-model before 1.21.4
            }
        }
        for (String line : strings(item, "enchantments")) {
            String[] parts = line.split("[;:]");
            Enchantment enchantment = enchantment(parts[0]);
            if (enchantment != null) {
                int level = parts.length > 1 ? Math.max(1, (int) number(parts[1], 1)) : 1;
                meta.addEnchant(enchantment, level, true);
            }
        }
        // 1.4.7: цвет кожаной брони: 10511680, "#A06540" или "160,101,64" / leather armour colour
        String color = str(item, "color", "");
        if (!color.isBlank() && meta instanceof org.bukkit.inventory.meta.LeatherArmorMeta leather) {
            org.bukkit.Color parsed = color(color);
            if (parsed != null) {
                leather.setColor(parsed);
            }
        }
        if (bool(item, "unbreakable", false)) {
            meta.setUnbreakable(true);
        }
        if (bool(item, "glow", false)) {
            Enchantment glow = enchantment("unbreaking");
            if (glow != null) {
                meta.addEnchant(glow, 1, true);
            }
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        }
        if (bool(item, "hide-attributes", false) || bool(item, "hide-flags", false)) {
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        }
        if (bool(item, "hide-enchantments", false) || bool(item, "hide-flags", false)) {
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        }
        if (bool(item, "hide-flags", false)) {
            for (ItemFlag flag : ItemFlag.values()) {
                try {
                    meta.addItemFlags(flag);
                } catch (Throwable ignored) {
                    // флаг не поддерживается / unsupported flag
                }
            }
        }
        stack.setItemMeta(meta);
        return stack;
    }

    /** Цвет: число RGB, #RRGGBB или r,g,b. / A colour: an RGB number, #RRGGBB or r,g,b. */
    static org.bukkit.Color color(String value) {
        try {
            String text = value.trim();
            if (text.startsWith("#")) {
                return org.bukkit.Color.fromRGB(Integer.parseInt(text.substring(1), 16));
            }
            if (text.contains(",")) {
                String[] parts = text.split(",");
                return org.bukkit.Color.fromRGB(Integer.parseInt(parts[0].trim()), Integer.parseInt(parts[1].trim()), Integer.parseInt(parts[2].trim()));
            }
            return org.bukkit.Color.fromRGB(Integer.parseInt(text) & 0xFFFFFF);
        } catch (Exception exception) {
            return null;
        }
    }

    @SuppressWarnings("deprecation")
    static Enchantment enchantment(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        String key = name.trim().toLowerCase(Locale.ROOT);
        Enchantment enchantment = Enchantment.getByKey(NamespacedKey.minecraft(key));
        if (enchantment == null) {
            enchantment = Enchantment.getByName(name.trim().toUpperCase(Locale.ROOT));
        }
        if (enchantment == null && key.equals("durability")) {
            enchantment = Enchantment.getByKey(NamespacedKey.minecraft("unbreaking"));
        }
        return enchantment;
    }

    /**
     * Материал: DIAMOND, head-self, head-&lt;ник&gt;, basehead-&lt;base64&gt;, texture-&lt;id&gt;, hdb-… (голова),
     * placeholder-%…% (материал из плейсхолдера).
     */
    ItemStack material(Player player, String value) {
        String lower = value.toLowerCase(Locale.ROOT);
        if (lower.equals("head-self") || lower.equals("self-head") || lower.equals("player-head-self")) {
            return Heads.headItem(player.getUniqueId(), player.getName());
        }
        if (lower.startsWith("head-")) {
            String name = value.substring(5);
            Player online = Bukkit.getPlayerExact(name);
            if (online != null) {
                return Heads.headItem(online.getUniqueId(), online.getName());
            }
            @SuppressWarnings("deprecation")
            org.bukkit.OfflinePlayer offline = Bukkit.getOfflinePlayer(name);
            return Heads.headItem(offline.getUniqueId(), name);
        }
        if (lower.startsWith("basehead-") || lower.startsWith("texture-")) {
            return Heads.textureHead(value.substring(value.indexOf('-') + 1));
        }
        if (lower.startsWith("hdb-") || lower.startsWith("itemsadder-") || lower.startsWith("oraxen-") || lower.startsWith("nexo-")) {
            return new ItemStack(Material.PLAYER_HEAD);
        }
        if (lower.startsWith("placeholder-")) {
            value = value.substring("placeholder-".length());
        }
        Material material = Material.matchMaterial(value.trim());
        if (material == null) {
            material = Material.matchMaterial(value.trim().toUpperCase(Locale.ROOT).replace(' ', '_'));
        }
        if (material == null || material == Material.AIR || !material.isItem()) {
            material = Material.BARRIER;
        }
        return new ItemStack(material);
    }

    // ------------------------------------------------------------------ clicks

    void clicked(Player player, View view, ConfigurationSection item, ClickType type) {
        String kind = switch (type) {
            case LEFT -> "left";
            case RIGHT -> "right";
            case SHIFT_LEFT -> "shift-left";
            case SHIFT_RIGHT -> "shift-right";
            case MIDDLE -> "middle";
            default -> "";
        };
        if (kind.isEmpty() && type != ClickType.DOUBLE_CLICK) {
            return;
        }
        if (kind.isEmpty()) {
            kind = "left";
        }
        // требование: своё для вида клика, иначе общее / requirement: per click kind, else common
        ConfigurationSection requirement = sub(item, kind + "-click-requirement");
        if (requirement == null) {
            requirement = sub(item, "click-requirement");
        }
        if (requirement == null) {
            requirement = sub(item, "requirements");
        }
        if (requirement != null && !this.requirements(player, requirement, view)) {
            return;
        }
        List<String> actions = this.actionsFor(item, kind);
        ConfigurationSection shop = sub(item, "shop");
        String price = str(item, "price", "");
        if (shop != null) {
            this.shopClick(player, view, item, shop, kind, actions);
            return;
        }
        if (!price.isBlank() && !actions.isEmpty()) {
            Object[] cost = this.cost(price);
            if (cost == null) {
                this.run(player, actions, view);
                return;
            }
            Currency currency = (Currency) cost[0];
            BigDecimal amount = (BigDecimal) cost[1];
            String group = currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
            this.plugin.tasks().async(() -> {
                boolean paid = this.accounts().withdraw(player.getUniqueId(), currency, group, amount, TxType.MENU, "menu", null,
                        "menu " + view.name).success();
                this.plugin.tasks().player(player, () -> {
                    if (paid) {
                        this.run(player, actions, view);
                    } else {
                        this.send(player, "cm-not-enough", "%price%", currency.format(amount));
                    }
                });
            });
            return;
        }
        if (actions.isEmpty() && this.config.getBoolean("click-sound-on-empty", false)) {
            return;
        }
        this.run(player, actions, view);
    }

    List<String> actionsFor(ConfigurationSection item, String kind) {
        ConfigurationSection actions = sub(item, "actions");
        if (actions != null) {
            List<String> list = strings(actions, kind);
            if (list.isEmpty()) {
                list = strings(actions, "any");
            }
            if (list.isEmpty()) {
                list = strings(actions, "click");
            }
            return list;
        }
        List<String> list = strings(item, kind + "-click-commands");
        if (list.isEmpty()) {
            list = strings(item, "click-commands");
        }
        if (list.isEmpty()) {
            list = strings(item, "actions");
        }
        return list;
    }

    /** "500" — основная валюта; "50 rubies" — 50 рубинов. / "500" — primary; "50 rubies" — 50 rubies. */
    Object[] cost(String price) {
        String[] parts = price.trim().split("\\s+");
        BigDecimal amount = Money.parse(parts[0]);
        if (amount == null || amount.signum() <= 0) {
            return null;
        }
        Currency currency = parts.length > 1 ? this.plugin.service().currencyManager().get(parts[1]) : null;
        if (currency == null) {
            currency = this.plugin.service().currencyManager().primary();
        }
        return new Object[] {currency, currency.scale(amount)};
    }

    // ------------------------------------------------------------------ requirements (DeluxeMenus-compatible)

    /** Проверить блок требований; при отказе выполнить deny-команды. / Check a requirement block; run deny on failure. */
    boolean requirements(Player player, ConfigurationSection block, View view) {
        return this.check(player, block, view, true);
    }

    private boolean check(Player player, ConfigurationSection block, View view, boolean act) {
        ConfigurationSection list = sub(block, "requirements");
        if (list == null) {
            list = block;
        }
        int needed = integer(block, "minimum-requirements", -1);
        int passed = 0;
        int total = 0;
        boolean stopAtSuccess = bool(block, "stop-at-success", false);
        boolean failed = false;
        for (String key : list.getKeys(false)) {
            ConfigurationSection requirement = list.getConfigurationSection(key);
            if (requirement == null || opt(requirement, "type") == null) {
                continue;
            }
            boolean optional = bool(requirement, "optional", false);
            if (!optional) {
                total++;
            }
            boolean ok = this.test(player, requirement);
            if (ok) {
                passed++;
                if (act) {
                    this.run(player, strings(requirement, "success-commands"), view);
                }
                if (stopAtSuccess) {
                    break;
                }
            } else {
                if (act) {
                    this.run(player, strings(requirement, "deny-commands"), view);
                }
                if (!optional) {
                    failed = true;
                }
            }
        }
        boolean result = needed >= 0 ? passed >= needed : !failed;
        if (!result && act) {
            this.run(player, strings(block, "deny-commands"), view);
        }
        return result;
    }

    private boolean test(Player player, ConfigurationSection requirement) {
        String type = str(requirement, "type", "").trim().toLowerCase(Locale.ROOT);
        boolean negate = type.startsWith("!");
        if (negate) {
            type = type.substring(1).trim();
        }
        boolean result;
        switch (type) {
            case "has permission", "permission" -> result = player.hasPermission(str(requirement, "permission", ""));
            case "has command", "command exists" -> result = commandExists(str(requirement, "command", ""));
            case "has money", "money" -> {
                BigDecimal amount = Money.parse(this.apply(player, str(requirement, "amount", "0")));
                Currency currency = this.plugin.service().currencyManager().get(str(requirement, "currency", ""));
                if (currency == null) {
                    currency = this.plugin.service().currencyManager().primary();
                }
                String group = currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
                BigDecimal balance = this.accounts().balance(player.getUniqueId(), currency, group);
                result = amount == null || balance.compareTo(amount) >= 0;
            }
            case "has item", "item" -> {
                Material material = Menu.material(this.apply(player, str(requirement, "material", "")), null);
                int amount = integer(requirement, "amount", 1);
                result = material != null && count(player, material) >= amount;
            }
            case "has exp", "exp" -> {
                int amount = integer(requirement, "amount", 0);
                result = bool(requirement, "level", false) ? player.getLevel() >= amount : player.getTotalExperience() >= amount;
            }
            case "string equals" -> result = this.apply(player, str(requirement, "input", "")).equals(this.apply(player, str(requirement, "output", "")));
            case "string equals ignorecase" -> result = this.apply(player, str(requirement, "input", ""))
                    .equalsIgnoreCase(this.apply(player, str(requirement, "output", "")));
            case "string contains" -> result = this.apply(player, str(requirement, "input", "")).contains(this.apply(player, str(requirement, "output", "")));
            case "regex matches" -> {
                boolean match;
                try {
                    match = Pattern.compile(str(requirement, "regex", "")).matcher(this.apply(player, str(requirement, "input", ""))).find();
                } catch (RuntimeException exception) {
                    match = false;
                }
                result = match;
            }
            case ">=", "<=", "==", "!=", ">", "<" -> result = compare(this.apply(player, str(requirement, "input", "0")), type,
                    this.apply(player, str(requirement, "output", "0")));
            case "is near" -> result = false;
            default -> {
                Matcher matcher = COMPARE.matcher(type);
                result = matcher.matches() && compare(this.apply(player, matcher.group(1)), matcher.group(2), this.apply(player, matcher.group(3)));
            }
        }
        return negate != result;
    }

    static boolean compare(String left, String operator, String right) {
        Double a = parse(left);
        Double b = parse(right);
        if (a == null || b == null) {
            int c = left.trim().compareTo(right.trim());
            return switch (operator) {
                case "==" -> c == 0;
                case "!=" -> c != 0;
                default -> false;
            };
        }
        return switch (operator) {
            case ">=" -> a >= b;
            case "<=" -> a <= b;
            case "==" -> a.doubleValue() == b.doubleValue();
            case "!=" -> a.doubleValue() != b.doubleValue();
            case ">" -> a > b;
            case "<" -> a < b;
            default -> false;
        };
    }

    static Double parse(String value) {
        try {
            return Double.parseDouble(value.trim().replace(",", "").replace(" ", ""));
        } catch (RuntimeException exception) {
            return null;
        }
    }

    private String apply(Player player, String raw) {
        String text = raw == null ? "" : this.args(player, raw).replace("%player%", player.getName()).replace("{player}", player.getName()).replace("%uuid%", player.getUniqueId().toString());
        return Papi.apply(player, this.own(player, text));
    }

    static int count(Player player, Material material) {
        int total = 0;
        for (ItemStack stack : player.getInventory().getStorageContents()) {
            if (stack != null && stack.getType() == material && plain(stack)) {
                total += stack.getAmount();
            }
        }
        return total;
    }

    static boolean plain(ItemStack stack) {
        if (!stack.hasItemMeta()) {
            return true;
        }
        ItemMeta meta = stack.getItemMeta();
        return meta == null || (!meta.hasDisplayName() && !meta.hasEnchants() && !meta.hasLore());
    }

    /** [player] warp pvp → [action] arena:/warp pvp; подпись «телепорт» у этой кнопки — «открыть». / The same for the "teleport" line of this button. */
    static String arenaButton(String text) {
        String fresh = text.replaceAll("(?m)(\"\\[close]\",[ ]*)?\"\\[player] warp pvp\"", "\"[action] arena:/warp pvp\"").replaceAll("(?m)^([ ]*- )\\[player] warp pvp[ ]*$", "$1\"[action] arena:/warp pvp\"");
        int at = fresh.equals(text) ? -1 : fresh.indexOf("[action] arena:/warp pvp");
        int from = at < 0 ? -1 : fresh.lastIndexOf("{t:look-teleport}", at);
        java.util.regex.Matcher next = java.util.regex.Pattern.compile("(?m)^  [A-Za-z0-9_-]+:").matcher(fresh);
        return from < 0 || next.region(from, at).find() ? fresh : fresh.substring(0, from) + "{t:look-open}" + fresh.substring(from + "{t:look-teleport}".length());
    }

    // ------------------------------------------------------------------ actions

    /** Выполнить действия по порядку (с &lt;delay=тики&gt; и &lt;chance=%&gt;). / Run actions in order. */
    void run(Player player, List<String> actions, View view) {
        if (actions == null || actions.isEmpty()) {
            return;
        }
        for (String raw : actions) {
            if (raw == null || raw.isBlank()) {
                continue;
            }
            String line = raw;
            Matcher chance = CHANCE.matcher(line);
            if (chance.find()) {
                double percent = Double.parseDouble(chance.group(1));
                line = chance.replaceAll("");
                if (ThreadLocalRandom.current().nextDouble(100) >= percent) {
                    continue;
                }
            }
            Matcher delay = DELAY.matcher(line);
            long ticks = 0;
            if (delay.find()) {
                ticks = Long.parseLong(delay.group(1));
                line = delay.replaceAll("");
            }
            String action = line.trim();
            if (ticks > 0) {
                this.plugin.tasks().playerLater(player, () -> this.one(player, action, view), ticks);
            } else {
                this.one(player, action, view);
            }
        }
    }

    private void one(Player player, String line, View view) {
        if (!player.isOnline()) {
            return;
        }
        Matcher matcher = ACTION.matcher(line);
        String type = matcher.matches() ? matcher.group(1).toLowerCase(Locale.ROOT).replace('_', '-') : "player";
        String value = matcher.matches() ? matcher.group(2) : line;
        String filled = this.apply(player, value);
        switch (type) {
            case "player", "command" -> {
                if (view != null) {
                    this.plugin.extras().mainMenu().cameFrom(player, view.token()); // /ibmenu admin, /clan... — «Назад» сюда / Back leads here
                }
                String command = filled.startsWith("/") ? filled.substring(1) : filled;
                if (!commandExists(command)) {
                    // 1.5.4: псевдонимы CMI и похожих плагинов ловят саму строку, а не команду — даём им шанс
                    // 1.5.4: aliases of CMI and the like catch the typed line, not a command — give them a chance
                    org.bukkit.event.player.PlayerCommandPreprocessEvent typed = new org.bukkit.event.player.PlayerCommandPreprocessEvent(player, "/" + command,
                            new java.util.HashSet<>(Bukkit.getOnlinePlayers()));
                    Bukkit.getPluginManager().callEvent(typed);
                    if (typed.isCancelled()) {
                        return; // другой плагин выполнил сам / another plugin did it
                    }
                    if (!commandExists(typed.getMessage())) {
                        this.send(player, "cm-command-missing", "%command%", command.split(" ")[0]);
                        if (player.hasPermission("ibeconomy.menus.admin")) {
                            // подсказка админу: такой команды нет / a hint for admins: no such command
                            this.send(player, "cm-no-command", "%command%", command.split(" ")[0], "%menu%", view == null ? "?" : view.name);
                        }
                        return;
                    }
                    command = typed.getMessage().substring(1);
                }
                player.performCommand(command);
            }
            case "console" -> {
                String command = filled.startsWith("/") ? filled.substring(1) : filled;
                this.plugin.tasks().global(() -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command));
            }
            case "chat" -> player.chat(filled);
            case "message", "minimessage", "msg" -> player.sendMessage(this.text(player, value));
            case "broadcast", "minibroadcast" -> {
                String text = this.text(player, value);
                for (Player online : Bukkit.getOnlinePlayers()) {
                    online.sendMessage(text);
                }
            }
            case "actionbar" -> player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.text(player, value)));
            case "title" -> {
                String[] parts = value.split(";", 2);
                player.sendTitle(this.text(player, parts[0]), parts.length > 1 ? this.text(player, parts[1]) : "", 10, 50, 10);
            }
            case "sound" -> playSound(player, filled);
            case "close" -> {
                // 1.5.7: закрывается это меню, а не окно, которое только что открыла команда (/ibe editor, /ah...) / closes this menu, not the window a command has just opened
                org.bukkit.inventory.Inventory top = player.getOpenInventory().getTopInventory();
                boolean other = view != null && view.inventory != null && top != null && top != view.inventory && !top.equals(view.inventory)
                        && top.getType() != org.bukkit.event.inventory.InventoryType.CRAFTING && top.getType() != org.bukkit.event.inventory.InventoryType.CREATIVE;
                if (!other) {
                    player.closeInventory();
                }
            }
            case "refresh" -> {
                if (view != null) {
                    view.render();
                }
            }
            case "open", "openguimenu", "openmenu", "menu" -> this.open(player, filled.trim(), false, true);
            case "connect", "server" -> Actions.connect(this.plugin, player, filled.trim());
            case "back" -> {
                // [back] hub — куда вернуться, если меню открыли командой / where to go when the menu was opened by a command
                if (!this.plugin.extras().mainMenu().hasBack(player) && (this.exists(filled.trim()) || view != null && view.name.equalsIgnoreCase(this.homeFor(player)))) {
                    if (this.exists(filled.trim())) {
                        this.open(player, filled.trim(), false, false);
                    } else {
                        player.closeInventory(); // это и есть главное меню / this is the main menu itself
                    }
                } else {
                    this.plugin.extras().mainMenu().back(player);
                }
            }
            case "next-page", "nextpage" -> {
                if (view != null && view.page + 1 < view.pages) {
                    this.open(player, view.args.isEmpty() ? view.name : view.name + " " + view.args, true, true, view.page + 1); // история сохраняется / history kept
                }
            }
            case "prev-page", "previous-page", "prevpage", "previouspage" -> {
                if (view != null && view.page > 0) {
                    this.open(player, view.args.isEmpty() ? view.name : view.name + " " + view.args, true, true, view.page - 1);
                }
            }
            case "action", "ib" -> {
                String act = filled.trim();
                // 1.4.8: торговец из меню (не у NPC) — только с правом traders.remote-permission
                // 1.4.8: a trader from a menu (not at its NPC) — only with traders.remote-permission
                if (act.toLowerCase(Locale.ROOT).startsWith("trader:")
                        && !this.plugin.extras().traders().remoteAllowed(player, act.substring(7).trim())) {
                    this.plugin.lang().send(player, "trader-remote-denied");
                    return;
                }
                if (act.toLowerCase(Locale.ROOT).startsWith("trader:") && view != null) {
                    this.plugin.extras().traders().openedFrom(player, view.name);
                }
                if (view != null) {
                    this.plugin.extras().mainMenu().cameFrom(player, view.token()); // 1.5.1
                }
                if (!Actions.run(this.plugin, player, act)) {
                    this.plugin.getLogger().warning("menus/" + (view == null ? "?" : view.name) + ": unknown action " + act);
                }
            }
            case "takemoney", "take" -> this.money(player, filled, false, view);
            case "givemoney", "give" -> this.money(player, filled, true, view);
            case "giveexp", "takeexp" -> {
                String clean = filled.trim().toUpperCase(Locale.ROOT);
                boolean levels = clean.endsWith("L");
                int amount = (int) number(levels ? clean.substring(0, clean.length() - 1) : clean, 0);
                int signed = type.equals("giveexp") ? amount : -amount;
                if (levels) {
                    player.giveExpLevels(signed);
                } else {
                    player.giveExp(signed);
                }
            }
            default -> player.performCommand(filled);
        }
    }

    static void playSound(Player player, String spec) {
        String[] parts = spec.trim().split("\\s+");
        if (parts.length == 0 || parts[0].isBlank()) {
            return;
        }
        float volume = parts.length > 1 ? (float) number(parts[1], 1) : 1f;
        float pitch = parts.length > 2 ? (float) number(parts[2], 1) : 1f;
        try {
            Sound sound = org.bukkit.Registry.SOUNDS.get(NamespacedKey.minecraft(parts[0].toLowerCase(Locale.ROOT).replace('_', '.')));
            if (sound == null) {
                player.playSound(player.getLocation(), parts[0].toLowerCase(Locale.ROOT), volume, pitch);
            } else {
                player.playSound(player.getLocation(), sound, volume, pitch);
            }
        } catch (Throwable throwable) {
            try {
                player.playSound(player.getLocation(), parts[0].toLowerCase(Locale.ROOT).replace('_', '.'), volume, pitch);
            } catch (Throwable ignored) {
                // нет такого звука / no such sound
            }
        }
    }

    /** Пример из сборки 1.4.5 до учёта версий: обновляем, если шапка не тронута. / A pre-tracking 1.4.5 example: update while its header is stock. */
    private static boolean stockExample(String name, File file) {
        if (!name.contains("example") || !file.isFile()) {
            return false;
        }
        try {
            String text = java.nio.file.Files.readString(file.toPath(), java.nio.charset.StandardCharsets.UTF_8);
            return text.contains("IB Economy 1.4.5 — пример");
        } catch (Exception exception) {
            return false;
        }
    }

    private String hashResource(String name) {
        try (java.io.InputStream in = this.plugin.getResource("menus/" + name)) {
            return in == null ? null : hash(in.readAllBytes());
        } catch (Exception exception) {
            return null;
        }
    }

    private static String hashFile(File file) {
        try {
            return hash(java.nio.file.Files.readAllBytes(file.toPath()));
        } catch (Exception exception) {
            return "-";
        }
    }

    private static String hash(byte[] data) throws Exception {
        String text = new String(data, java.nio.charset.StandardCharsets.UTF_8).replace("\r\n", "\n");
        byte[] digest = java.security.MessageDigest.getInstance("SHA-1").digest(text.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            out.append(String.format("%02x", digest[i]));
        }
        return out.toString();
    }

    /** Есть ли такая команда на сервере (любого плагина). / Whether the server has this command (any plugin). */
    static boolean commandExists(String command) {
        String name = command.trim();
        if (name.startsWith("/")) {
            name = name.substring(1);
        }
        int space = name.indexOf(' ');
        if (space > 0) {
            name = name.substring(0, space);
        }
        if (name.isEmpty()) {
            return false;
        }
        if (Bukkit.getPluginCommand(name) != null) {
            return true;
        }
        try {
            Object map = Bukkit.getServer().getClass().getMethod("getCommandMap").invoke(Bukkit.getServer());
            if (map instanceof org.bukkit.command.CommandMap commandMap) {
                return commandMap.getCommand(name.toLowerCase(Locale.ROOT)) != null;
            }
        } catch (Exception ignored) {
            // нет доступа — считаем, что есть / no access — assume it exists
        }
        return true;
    }

    static double number(String text, double fallback) {
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (RuntimeException exception) {
            return fallback;
        }
    }

    /** [takemoney] 500 [валюта] [карта] / [givemoney] 500 rubies. */
    private void money(Player player, String spec, boolean give, View view) {
        String[] parts = spec.trim().split("\\s+");
        BigDecimal amount = parts.length > 0 ? Money.parse(parts[0]) : null;
        if (amount == null || amount.signum() <= 0) {
            return;
        }
        Currency currency = parts.length > 1 ? this.plugin.service().currencyManager().get(parts[1]) : null;
        if (currency == null) {
            currency = this.plugin.service().currencyManager().primary();
        }
        String map = parts.length > 2 ? this.plugin.service().groups().resolve(parts[2]) : null;
        String group = currency.storageGroup(map == null ? this.plugin.service().groupOf(player.getUniqueId()) : map);
        BigDecimal scaled = currency.scale(amount);
        // на картах без заработка (no-income-maps, хаб) меню не выдаёт деньги этой карты / no money of a no-income map (hub)
        if (give && this.plugin.noIncome(player, currency, group)) {
            return;
        }
        Currency finalCurrency = currency;
        this.plugin.tasks().async(() -> {
            if (give) {
                this.accounts().deposit(player.getUniqueId(), finalCurrency, group, scaled, TxType.MENU, "menu", null,
                        "menu " + (view == null ? "" : view.name));
            } else {
                this.accounts().withdraw(player.getUniqueId(), finalCurrency, group, scaled, TxType.MENU, "menu", null,
                        "menu " + (view == null ? "" : view.name));
            }
        });
    }

    // ------------------------------------------------------------------ shop goods

    /** 1.5.1: каждый товар меню (для /ibe doctor). / Every good of the menus (for /ibe doctor). */
    interface GoodVisitor {
        void good(String menu, ConfigurationSection shop, Material material);
    }

    void goods(GoodVisitor visitor) {
        this.menus.forEach((name, yaml) -> {
            ConfigurationSection items = yaml.getConfigurationSection("items");
            if (items == null || name.startsWith("shop-example")) {
                return;
            }
            for (String key : items.getKeys(false)) {
                ConfigurationSection shop = items.getConfigurationSection(key + ".shop");
                if (shop != null) {
                    visitor.good(name, shop, Menu.material(shop.getString("item", items.getString(key + ".material")), null));
                }
            }
        });
    }

    private Material shopMaterial(Player player, ConfigurationSection item, ConfigurationSection shop) {
        Material material = Menu.material(str(shop, "item", ""), null);
        if (material == null) {
            material = Menu.material(this.text(player, str(item, "material", "STONE")), Material.STONE);
        }
        return material;
    }

    private Currency shopCurrency(ConfigurationSection shop) {
        Currency currency = this.plugin.service().currencyManager().get(str(shop, "currency", ""));
        return currency == null ? this.plugin.service().currencyManager().primary() : currency;
    }

    /** Цена с учётом плавающей цены. / The price with the floating price applied. */
    BigDecimal shopPrice(Player player, ConfigurationSection shop, Material material, boolean buy) {
        BigDecimal base = Money.parse(str(shop, buy ? "buy" : "sell", "0"));
        if (base == null || base.signum() <= 0) {
            return BigDecimal.ZERO;
        }
        double factor = this.factor(this.volumeKey(player, material));
        return base.multiply(BigDecimal.valueOf(factor)).setScale(2, RoundingMode.HALF_UP);
    }

    private List<String> shopLore(Player player, ConfigurationSection item, ConfigurationSection shop) {
        Material material = this.shopMaterial(player, item, shop);
        Currency currency = this.shopCurrency(shop);
        int stack = Math.max(1, integer(shop, "stack", material.getMaxStackSize()));
        BigDecimal buy = currency.scale(this.shopPrice(player, shop, material, true));
        BigDecimal sell = currency.scale(this.shopPrice(player, shop, material, false));
        List<String> lore = new ArrayList<>();
        String language = this.plugin.lang().languageOf(player);
        lore.add("");
        if (buy.signum() > 0) {
            lore.add(this.plugin.lang().raw(language, "cm-shop-buy", "%price%", currency.format(buy)));
            if (stack > 1) {
                lore.add(this.plugin.lang().raw(language, "cm-shop-buy-stack", "%amount%", String.valueOf(stack),
                        "%price%", currency.format(buy.multiply(BigDecimal.valueOf(stack)))));
            }
        }
        if (sell.signum() > 0) {
            lore.add(this.plugin.lang().raw(language, "cm-shop-sell", "%price%", currency.format(sell)));
            if (stack > 1) {
                lore.add(this.plugin.lang().raw(language, "cm-shop-sell-stack", "%amount%", String.valueOf(stack),
                        "%price%", currency.format(sell.multiply(BigDecimal.valueOf(stack)))));
            }
            lore.add(this.plugin.lang().raw(language, "cm-shop-sell-all", "%count%", String.valueOf(count(player, material))));
        }
        double factor = this.factor(this.volumeKey(player, material));
        if (this.dynamic() && Math.abs(factor - 1) > 0.005) {
            lore.add(this.plugin.lang().raw(language, factor > 1 ? "cm-shop-price-up" : "cm-shop-price-down",
                    "%percent%", String.valueOf(Math.round(Math.abs(factor - 1) * 100))));
        }
        return lore;
    }

    private void shopClick(Player player, View view, ConfigurationSection item, ConfigurationSection shop, String kind, List<String> extra) {
        Material material = this.shopMaterial(player, item, shop);
        Currency currency = this.shopCurrency(shop);
        int stack = Math.max(1, integer(shop, "stack", material.getMaxStackSize()));
        String group = currency.storageGroup(this.plugin.service().groupOf(player.getUniqueId()));
        String disabled = str(shop, "maps", "");
        if (!disabled.isBlank() && !this.onMap(strings(shop, "maps"), this.plugin.service().groupOf(player.getUniqueId()))) {
            this.send(player, "feature-not-here");
            return;
        }
        switch (kind) {
            case "left", "shift-left" -> {
                int amount = kind.equals("left") ? 1 : stack;
                BigDecimal unit = currency.scale(this.shopPrice(player, shop, material, true));
                if (unit.signum() <= 0) {
                    this.send(player, "cm-shop-not-sold");
                    return;
                }
                BigDecimal total = currency.scale(unit.multiply(BigDecimal.valueOf(amount)));
                this.plugin.tasks().async(() -> {
                    boolean paid = this.accounts().withdraw(player.getUniqueId(), currency, group, total, TxType.SHOP_BUY, "menu", null,
                            "menu " + view.name + " " + material.name() + " x" + amount).success();
                    if (paid) {
                        UsageStats.touch("Menu shops");
                    }
                    this.plugin.tasks().player(player, () -> {
                        if (!paid) {
                            this.send(player, "cm-not-enough", "%price%", currency.format(total));
                            playSound(player, "ENTITY_VILLAGER_NO");
                            return;
                        }
                        this.plugin.extras().dupeWatch().explain(player.getUniqueId(), new ItemStack(material), amount);
                        Map<Integer, ItemStack> left = player.getInventory().addItem(split(material, amount));
                        for (ItemStack rest : left.values()) {
                            player.getWorld().dropItemNaturally(player.getLocation(), rest);
                        }
                        this.traded(player, material, amount);
                        this.send(player, "cm-shop-bought", "%amount%", String.valueOf(amount), "%item%", nice(material),
                                "%price%", currency.format(total));
                        playSound(player, this.config.getString("buy-sound", "ENTITY_EXPERIENCE_ORB_PICKUP"));
                        this.run(player, extra, view);
                        view.render();
                    });
                });
            }
            case "right", "shift-right", "middle" -> {
                if (this.plugin.noIncome(player, currency, group)) {
                    return; // на хабе не скупаем / nothing is bought on the hub
                }
                BigDecimal unit = currency.scale(this.shopPrice(player, shop, material, false));
                if (unit.signum() <= 0) {
                    this.send(player, "cm-shop-not-bought");
                    return;
                }
                int have = count(player, material);
                int amount = kind.equals("right") ? 1 : kind.equals("shift-right") ? stack : have;
                if (have <= 0 || have < amount) {
                    this.send(player, "cm-shop-no-items", "%item%", nice(material));
                    playSound(player, "ENTITY_VILLAGER_NO");
                    return;
                }
                remove(player, material, amount);
                BigDecimal total = currency.scale(unit.multiply(BigDecimal.valueOf(amount)));
                this.plugin.tasks().async(() -> {
                    boolean paid = this.accounts().deposit(player.getUniqueId(), currency, group, total, TxType.SELL, "menu", null,
                            "menu " + view.name + " " + material.name() + " x" + amount).success();
                    this.plugin.tasks().player(player, () -> {
                        if (!paid) {
                            player.getInventory().addItem(split(material, amount)); // вернуть предметы / give the items back
                            this.send(player, "result-failed", "%error%", "deposit");
                            return;
                        }
                        this.traded(player, material, -amount);
                        this.send(player, "cm-shop-sold", "%amount%", String.valueOf(amount), "%item%", nice(material),
                                "%price%", currency.format(total));
                        playSound(player, this.config.getString("sell-sound", "ENTITY_EXPERIENCE_ORB_PICKUP"));
                        this.run(player, extra, view);
                        view.render();
                    });
                });
            }
            default -> {
            }
        }
    }

    static ItemStack[] split(Material material, int amount) {
        List<ItemStack> stacks = new ArrayList<>();
        int left = amount;
        int max = Math.max(1, material.getMaxStackSize());
        while (left > 0) {
            int part = Math.min(max, left);
            stacks.add(new ItemStack(material, part));
            left -= part;
        }
        return stacks.toArray(new ItemStack[0]);
    }

    static void remove(Player player, Material material, int amount) {
        int left = amount;
        ItemStack[] contents = player.getInventory().getStorageContents();
        for (int i = 0; i < contents.length && left > 0; i++) {
            ItemStack stack = contents[i];
            if (stack == null || stack.getType() != material || !plain(stack)) {
                continue;
            }
            int take = Math.min(left, stack.getAmount());
            stack.setAmount(stack.getAmount() - take);
            contents[i] = stack.getAmount() <= 0 ? null : stack;
            left -= take;
        }
        player.getInventory().setStorageContents(contents);
    }

    static String nice(Material material) {
        String name = material.name().toLowerCase(Locale.ROOT).replace('_', ' ');
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    // ------------------------------------------------------------------ floating prices

    private boolean dynamic() {
        return this.config.getBoolean("dynamic-prices.enabled", false);
    }

    private String volumeKey(Player player, Material material) {
        String map = this.config.getBoolean("dynamic-prices.per-map", true) ? this.plugin.service().groupOf(player.getUniqueId()) : "";
        return map + "|" + material.name();
    }

    /** Множитель цены: купили много — дороже, продали много — дешевле. / Price factor: bought a lot — dearer, sold — cheaper. */
    double factor(String key) {
        if (!this.dynamic()) {
            return 1;
        }
        double net = this.netVolume != null ? this.netVolume.get(key) : this.volume.getOrDefault(key, 0.0);
        double step = Math.max(1, this.config.getDouble("dynamic-prices.step", 64));
        double change = Math.max(0, this.config.getDouble("dynamic-prices.change-percent", 5)) / 100.0;
        double min = Math.max(1, this.config.getDouble("dynamic-prices.min-percent", 50)) / 100.0;
        double max = Math.max(100, this.config.getDouble("dynamic-prices.max-percent", 200)) / 100.0;
        double factor = 1 + Math.floor(Math.abs(net) / step) * change * Math.signum(net);
        return Math.max(min, Math.min(max, factor));
    }

    private void traded(Player player, Material material, int amount) {
        if (!this.dynamic()) {
            return;
        }
        if (this.netVolume != null) {
            this.netVolume.add(this.volumeKey(player, material), amount);
            return;
        }
        this.volume.merge(this.volumeKey(player, material), (double) amount, Double::sum);
        this.volumeChanged = true;
    }

    private File volumeFile() {
        return this.plugin.file("menus-prices.yml");
    }

    /** 1.5.2: в сети — одни цены на все серверы. / In a network — the same prices on all servers. */
    private NetVolume netVolume;

    private void loadVolume() {
        if (this.network() != null) {
            if (this.netVolume == null) {
                this.netVolume = new NetVolume(this.plugin, this.shared("menu-prices", NetVolume::write, NetVolume::read, () -> {
                }));
                this.joinNetwork(null, null, this.netVolume.shared());
            }
            return;
        }
        this.volume.clear();
        File file = this.volumeFile();
        if (!file.isFile()) {
            return;
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        for (String key : yaml.getKeys(false)) {
            this.volume.put(key.replace("::", "|"), yaml.getDouble(key));
        }
    }

    @Override
    public void minute() {
        long now = System.currentTimeMillis();
        if (now - this.lastRecover >= 3_600_000L) {
            this.lastRecover = now;
            double recover = Math.max(0, this.config.getDouble("dynamic-prices.recover-percent-per-hour", 10)) / 100.0;
            if (this.netVolume != null) {
                if (this.network() != null && this.network().lease("menu-prices", 3_500_000L)) {
                    this.netVolume.decay(value -> value * (1 - recover), 1);
                }
                return;
            }
            for (Map.Entry<String, Double> entry : this.volume.entrySet()) {
                double value = entry.getValue() * (1 - recover);
                entry.setValue(Math.abs(value) < 1 ? 0 : value);
                this.volumeChanged = true;
            }
            this.volume.values().removeIf(value -> value == 0);
        }
        if (this.volumeChanged) {
            this.volumeChanged = false;
            YamlConfiguration yaml = new YamlConfiguration();
            this.volume.forEach((key, value) -> yaml.set(key.replace("|", "::"), value));
            try {
                yaml.save(this.volumeFile());
            } catch (Exception exception) {
                this.plugin.getLogger().fine("menus-prices.yml: " + exception.getMessage());
            }
        }
    }
}

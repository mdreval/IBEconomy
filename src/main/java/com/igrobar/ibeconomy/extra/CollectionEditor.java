package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.ConfigEdit;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.1: коллекции мышкой (/ibe editor → Коллекции): предметы — кликом из своего инвентаря, количество, название, карта, деньги, ключ.
 * 1.5.1: collections with the mouse (/ibe editor → Collections): items by a click in the inventory, amount, name, map, money, key.
 */
final class CollectionEditor {
    private static final Pattern KEY = Pattern.compile("/?\\S+ givekey %player% (\\S+)(?: (\\d+))?");
    private static final int MAX = Auction.INNER.length;

    static final class Draft {
        String id;
        String name = "";
        Material icon;
        List<String> maps = List.of();
        final Map<Material, Integer> pieces = new LinkedHashMap<>();
        BigDecimal money = BigDecimal.valueOf(1000);
        String currency = "";
        List<String> items = List.of();
        List<String> commands = List.of();
        String text = "";

        Material icon() {
            return this.icon != null ? this.icon : this.pieces.isEmpty() ? Material.CHEST : this.pieces.keySet().iterator().next();
        }

        static Draft of(Collections.Set set) {
            Draft draft = new Draft();
            draft.id = set.id();
            draft.name = set.name();
            draft.icon = set.icon();
            draft.maps = set.maps();
            set.pieces().forEach(piece -> draft.pieces.merge(piece.item().getType(), piece.amount(), Integer::sum));
            draft.money = set.prize().money();
            draft.currency = set.prize().currency();
            draft.items = set.prize().items();
            draft.commands = set.prize().commands();
            draft.text = set.prize().text();
            return draft;
        }

        /** {кейс, количество} или null. / {case, count} or null. */
        String[] key() {
            for (String command : this.commands) {
                Matcher matcher = KEY.matcher(command.trim());
                if (matcher.matches()) {
                    return new String[] {matcher.group(1), matcher.group(2) == null ? "1" : matcher.group(2)};
                }
            }
            return null;
        }

        /** Другой ключ (null — без ключа); остальные команды остаются. / Another key (null — none); other commands stay. */
        void key(String label, String id, int count) {
            List<String> left = new ArrayList<>(this.commands.stream().filter(command -> !KEY.matcher(command.trim()).matches()).toList());
            if (id != null) {
                left.add(label + " givekey %player% " + id + " " + count);
            }
            this.commands = left;
            this.text = id == null ? "" : (count > 1 ? count + " × " : "") + "{key:" + id + "}";
        }

        String itemsYml() {
            return this.pieces.entrySet().stream().map(e -> ConfigEdit.quote(e.getKey().name() + ":" + e.getValue())).collect(Collectors.joining(", ", "[", "]"));
        }

        String rewardYml() {
            List<String> parts = new ArrayList<>();
            parts.add("money: " + this.money.stripTrailingZeros().toPlainString());
            if (!this.currency.isBlank()) {
                parts.add("currency: " + ConfigEdit.quote(this.currency));
            }
            if (!this.items.isEmpty()) {
                parts.add("items: " + list(this.items));
            }
            if (!this.commands.isEmpty()) {
                parts.add("commands: " + list(this.commands));
            }
            if (!this.text.isBlank()) {
                parts.add("text: " + ConfigEdit.quote(this.text));
            }
            return "{" + String.join(", ", parts) + "}";
        }

        static String list(List<String> values) {
            return values.stream().map(ConfigEdit::quote).collect(Collectors.joining(", ", "[", "]"));
        }
    }

    private final IBEconomy plugin;
    private final Map<UUID, Draft> drafts = new ConcurrentHashMap<>();

    CollectionEditor(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private Collections collections() {
        return this.plugin.extras().collections();
    }

    private String text(Player player, String key, Object... placeholders) {
        return this.plugin.lang().get(player, key, placeholders);
    }

    private List<String> lines(Player player, String key, Object... placeholders) {
        return List.of(this.text(player, key, placeholders).split("\n"));
    }

    private void ask(Player player, String key, Consumer<String> action, Object... placeholders) {
        player.closeInventory();
        this.plugin.extras().chatInput().ask(player, key, action, placeholders);
    }

    private String maps(Player player, List<String> maps) {
        return maps.isEmpty() ? this.text(player, "ed-all-maps") : String.join(", ", maps);
    }

    // ------------------------------------------------------------------ list

    void open(Player player, int page) {
        ConfigurationSection section = YamlConfiguration.loadConfiguration(this.plugin.file("collections.yml")).getConfigurationSection("collections");
        List<Collections.Set> sets = new ArrayList<>();
        java.util.Set<String> off = new java.util.HashSet<>();
        if (section != null) {
            for (String id : section.getKeys(false)) {
                ConfigurationSection c = section.getConfigurationSection(id);
                Collections.Set set = c == null ? null : Collections.parse(id, c, line -> { });
                if (set != null) {
                    sets.add(set);
                    if (!c.getBoolean("enabled", true)) {
                        off.add(id);
                    }
                }
            }
        }
        int pages = Math.max(1, (sets.size() + MAX - 1) / MAX);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.text(player, "cle-title"));
        this.plugin.extras().auction().frame(menu, Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        for (int i = 0; i < MAX && at * MAX + i < sets.size(); i++) {
            Collections.Set set = sets.get(at * MAX + i);
            boolean on = !off.contains(set.id());
            menu.set(Auction.INNER[i], Menu.item(on ? set.icon() : Material.GRAY_DYE, this.collections().localize(set.name(), player), this.lines(player, "cle-set-lore",
                    "%maps%", this.maps(player, set.maps()), "%count%", String.valueOf(set.pieces().size()), "%reward%", set.prize().describe(this.plugin, player),
                    "%state%", this.text(player, on ? "ed-on" : "ed-off"))), click -> {
                if (click.shift() && click.right()) {
                    if (this.write(player, null, set.id())) {
                        this.audit(player, "deleted", set.id());
                        this.open(click.player(), at);
                    }
                } else if (click.right()) {
                    if (this.write(player, String.valueOf(!on), set.id(), "enabled")) {
                        this.open(click.player(), at);
                    }
                } else {
                    this.drafts.put(player.getUniqueId(), Draft.of(set));
                    this.builder(click.player());
                }
            });
        }
        menu.set(4, Menu.item(Material.LIME_DYE, this.text(player, "cle-new"), this.lines(player, "cle-new-lore")), click -> {
            Draft draft = new Draft();
            String here = this.plugin.service().groupOf(player.getUniqueId());
            draft.maps = this.collections().mapAllowed(here) ? List.of(MapPick.shortName(here)) : List.of();
            this.drafts.put(player.getUniqueId(), draft);
            this.builder(click.player());
        });
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.open(player, next));
        menu.set(45, Menu.item(Material.OAK_DOOR, this.text(player, "ah-back"), List.of()), click -> this.plugin.extras().editor().open(click.player()));
        menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    private void audit(Player player, String what, String id) {
        this.plugin.audit(player.getName() + " " + what + " collection " + id);
    }

    private boolean write(Player player, String rendered, String id, String... rest) {
        String[] path = new String[rest.length + 2];
        path[0] = "collections";
        path[1] = id;
        System.arraycopy(rest, 0, path, 2, rest.length);
        try {
            ConfigEdit.set(this.plugin.file("collections.yml"), rendered, path);
            this.collections().load(this.plugin.getConfig());
            return true;
        } catch (IOException exception) {
            this.plugin.lang().send(player, "error", "%error%", "collections.yml: " + exception.getMessage());
            return false;
        }
    }

    // ------------------------------------------------------------------ builder

    private void add(Player player, Draft draft, ItemStack item) {
        if (!item.isSimilar(new ItemStack(item.getType()))) {
            this.plugin.lang().send(player, "cle-plain");
            return;
        }
        if (!draft.pieces.containsKey(item.getType()) && draft.pieces.size() >= MAX) {
            this.plugin.lang().send(player, "cle-full", "%max%", String.valueOf(MAX));
            return;
        }
        draft.pieces.merge(item.getType(), item.getAmount(), Integer::sum);
        this.builder(player);
    }

    private void builder(Player player) {
        Draft draft = this.drafts.computeIfAbsent(player.getUniqueId(), uuid -> new Draft());
        Menu menu = new Menu(6, this.text(player, "cle-builder"));
        this.plugin.extras().auction().frame(menu, Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        menu.onInventory(item -> this.add(player, draft, item));
        int i = 0;
        for (Map.Entry<Material, Integer> piece : new ArrayList<>(draft.pieces.entrySet())) {
            Material material = piece.getKey();
            int amount = piece.getValue();
            if (i >= MAX) {
                break;
            }
            ItemStack icon = Menu.item(material, Text.color("&f") + Auction.itemName(new ItemStack(material)) + Text.color(" &e× " + amount), this.lines(player, "cle-piece-lore"));
            icon.setAmount(Math.max(1, Math.min(material.getMaxStackSize(), amount)));
            menu.set(Auction.INNER[i++], icon, click -> {
                if (click.shift() && click.right()) {
                    draft.pieces.remove(material);
                } else if (click.shift()) {
                    this.ask(player, "ed-ask-number", input -> {
                        draft.pieces.put(material, (int) Math.max(1, Math.min(1_000_000, Feature.number(input, amount))));
                        this.builder(player);
                    }, "%now%", String.valueOf(amount));
                    return;
                } else {
                    draft.pieces.put(material, Math.max(1, amount + (click.right() ? -1 : 1)));
                }
                this.builder(click.player());
            });
        }
        String name = draft.name.isBlank() ? this.text(player, "cle-no-name") : this.collections().localize(draft.name, player);
        menu.set(2, Menu.item(Material.NAME_TAG, this.text(player, "cle-name", "%value%", name), this.lines(player, "cle-name-lore")), click ->
                this.ask(player, "cle-ask-name", input -> {
                    draft.name = input.length() > 60 ? input.substring(0, 60) : input;
                    this.builder(player);
                }));
        List<String> choices = new ArrayList<>(List.of(""));
        this.collections().openMaps().forEach(map -> choices.add(MapPick.shortName(map)));
        menu.set(3, Menu.item(Material.FILLED_MAP, this.text(player, "ed-map", "%map%", this.maps(player, draft.maps)), this.lines(player, "cte-map-lore")), click -> {
            String next = choices.get((choices.indexOf(draft.maps.isEmpty() ? "" : draft.maps.get(0)) + 1) % choices.size());
            draft.maps = next.isEmpty() ? List.of() : List.of(next);
            this.builder(click.player());
        });
        menu.set(4, Menu.item(draft.icon(), name, this.lines(player, "cle-icon-lore")), click -> {
            List<Material> icons = new ArrayList<>(draft.pieces.keySet());
            if (!icons.isEmpty()) {
                draft.icon = icons.get((icons.indexOf(draft.icon()) + 1) % icons.size());
                this.builder(click.player());
            }
        });
        var paid = new Prize(draft.money, draft.currency, List.of(), List.of(), "").currencyOf(this.plugin);
        menu.set(5, Menu.item(Material.GOLD_INGOT, this.text(player, "cle-money", "%value%", paid.format(draft.money)), this.lines(player, "cle-money-lore")), click ->
                this.ask(player, "ed-ask-number", input -> {
                    BigDecimal value = Money.parse(input);
                    if (value == null || value.signum() < 0) {
                        this.plugin.lang().send(player, "invalid-amount", "%input%", input);
                    } else {
                        draft.money = value;
                    }
                    this.builder(player);
                }, "%now%", draft.money.stripTrailingZeros().toPlainString()));
        Cases cases = this.plugin.extras().cases();
        String[] key = draft.key();
        String keyName = key == null ? this.text(player, "cle-key-none") : cases.displayName(key[0], player) + Text.color(" &f× " + key[1]);
        menu.set(6, Menu.item(Material.TRIPWIRE_HOOK, this.text(player, "cle-key", "%value%", keyName), this.lines(player, "cle-key-lore")), click -> {
            List<String> ids = cases.templateIds();
            String label = cases.commandName("ibcase");
            int count = key == null ? 1 : (int) Feature.number(key[1], 1);
            if (click.right()) {
                if (key != null) {
                    draft.key(label, key[0], count >= 10 ? 1 : count + 1);
                }
            } else {
                int next = key == null ? 0 : ids.indexOf(key[0]) + 1;
                draft.key(label, next < ids.size() ? ids.get(next) : null, count);
            }
            this.builder(click.player());
        });
        menu.set(45, Menu.item(Material.OAK_DOOR, this.text(player, "ah-back"), List.of()), click -> this.open(click.player(), 0));
        menu.set(49, Menu.item(Material.LIME_WOOL, this.text(player, "cle-save"), this.lines(player, "cle-save-lore")), click -> this.save(click.player(), draft));
        menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    private void save(Player player, Draft draft) {
        if (draft.pieces.isEmpty() || draft.name.isBlank()) {
            this.plugin.lang().send(player, "cle-empty");
            return;
        }
        if (draft.id == null) {
            ConfigurationSection section = YamlConfiguration.loadConfiguration(this.plugin.file("collections.yml")).getConfigurationSection("collections");
            int number = 1;
            while (section != null && section.contains("own-" + number)) {
                number++;
            }
            draft.id = "own-" + number;
        }
        String id = draft.id;
        if (this.write(player, Draft.list(draft.maps), id, "maps") && this.write(player, draft.icon().name(), id, "icon")
                && this.write(player, ConfigEdit.quote(draft.name), id, "name") && this.write(player, draft.itemsYml(), id, "items")
                && this.write(player, draft.rewardYml(), id, "reward")) {
            this.audit(player, "saved", id);
            this.plugin.lang().send(player, "cle-saved", "%name%", this.collections().localize(draft.name, player));
            this.open(player, 0);
        }
    }
}

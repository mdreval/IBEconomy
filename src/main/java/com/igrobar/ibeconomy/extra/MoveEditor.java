package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * 1.5.8: «Перенос вещей» в /ibe editor: карты, между которыми переносят, их цены, общие настройки и житель.
 * 1.5.8: "Moving items" in /ibe editor: the maps items are moved between, their prices, the common settings and the villager.
 */
final class MoveEditor {
    static final String PERMISSION = "ibeconomy.admin";
    static final String PRESET = "item-mover";

    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    private final YamlCards cards;

    MoveEditor(IBEconomy plugin, Editor editor, PlacedEditor placed, YamlCards cards) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
        this.cards = cards;
    }

    void open(Player player) {
        this.cards.list(player, YamlCards.moves(), 0, this.editor::open);
    }

    /** Кнопки над списком карт. / The buttons above the list of maps. */
    void buttons(Player player, Menu menu, Consumer<Player> again) {
        YamlConfiguration yaml = this.cards.yaml(ItemTransfer.FILE);
        boolean on = yaml.getBoolean("enabled", true);
        List<String> ready = this.cards.ids(YamlCards.moves()).stream().filter(one -> yaml.getBoolean("maps." + one + ".enabled", true)).toList();
        java.util.Set<String> from = new java.util.HashSet<>(this.plugin.extras().traders().maps("moveitems"));
        ready.stream().map(this.plugin.service().groups()::resolve).filter(java.util.Objects::nonNull).forEach(from::remove);
        boolean works = ready.size() > 1 || ready.size() == 1 && !from.isEmpty(); // одной карты хватит, если житель стоит на другой / one map is enough when the villager stands on another
        String state = this.placed.text(player, works ? "mve-state-ready" : "mve-state-none", "%count%", String.valueOf(ready.size()));
        menu.set(2, Menu.item(on ? Material.LIME_DYE : Material.GRAY_DYE, this.placed.text(player, "mve-switch", "%value%", this.placed.text(player, on ? "ed-on" : "ed-off")), this.placed.lines(player, "mve-switch-lore", "%state%", state)), click -> {
            this.cards.write(click.player(), ItemTransfer.FILE, Text.strip(this.placed.text(click.player(), "cd-book-moves")), "edit", YamlCards.single(List.of("enabled"), !on));
            again.accept(click.player());
        });
        menu.set(4, this.placed.item(player, Material.LIME_CONCRETE, "mve-add"), click -> this.add(click.player(), again));
        if (player.hasPermission("ibeconomy.trader.admin")) {
            menu.set(6, this.placed.item(player, Material.VILLAGER_SPAWN_EGG, "mve-villager"), click -> {
                if (click.shift() && !click.right()) {
                    click.player().closeInventory();
                    this.plugin.extras().traders().place(click.player(), PRESET, "");
                }
            });
        }
        menu.set(7, this.placed.item(player, Material.SPYGLASS, "mve-look"), click -> {
            click.player().closeInventory();
            this.plugin.extras().itemTransfer().open(click.player(), null);
        });
    }

    /** Карты, которых в списке ещё нет: сначала Анархии. / The maps not in the list yet: Anarchies first. */
    private void add(Player player, Consumer<Player> again) {
        List<String> now = this.cards.ids(YamlCards.moves());
        List<PlacedEditor.Option> free = new ArrayList<>(this.placed.mapOptions(player, now, this.placed.lines(player, "mve-add-click")));
        List<String> anarchies = free.stream().filter(one -> ItemTransfer.anarchy(one.value()) || ItemTransfer.anarchy(Text.strip(one.name()))).filter(one -> !this.onlyHub(one.value()))
                .map(PlacedEditor.Option::value).toList();
        free.sort(java.util.Comparator.comparingInt(one -> anarchies.contains(one.value()) ? 0 : 1));
        if (anarchies.size() > 1) {
            free.add(0, new PlacedEditor.Option("#all", Material.CHEST, this.placed.text(player, "mve-add-all", "%count%", String.valueOf(anarchies.size())), this.placed.lines(player, "mve-add-all-lore", "%maps%", String.join(", ", anarchies))));
        }
        free.add(new PlacedEditor.Option("#own", Material.NAME_TAG, this.placed.text(player, "mve-add-own"), this.placed.lines(player, "mve-add-own-lore")));
        this.placed.pick(player, Text.strip(this.placed.text(player, "mve-add")), free, "", 0, chosen -> {
            if (chosen.equals("#own")) {
                this.editor.ask(player, "cd-ask-map", typed -> {
                    this.write(player, List.of(typed.strip()));
                    again.accept(player);
                }, "%name%", Text.strip(this.placed.text(player, "cd-book-moves")));
                return;
            }
            this.write(player, chosen.equals("#all") ? anarchies : List.of(chosen));
            again.accept(player);
        }, again);
    }

    /** Карта, где поставили жителя, сама попадает в список, как бы она ни называлась. / The map the villager was placed on joins the list by itself, whatever its name. */
    void here(Player player) {
        String group = this.plugin.service().groupOf(player.getUniqueId());
        String id = group == null ? "" : MapPick.shortName(group).toLowerCase(Locale.ROOT);
        if (group == null || this.cards.ids(YamlCards.moves()).stream().anyMatch(one -> group.equalsIgnoreCase(this.plugin.service().groups().resolve(one)))) {
            return;
        }
        if (!group.equalsIgnoreCase(this.plugin.service().groups().resolve(id))) {
            id = group.toLowerCase(Locale.ROOT);
        }
        if (this.cards.write(player, ItemTransfer.FILE, Text.strip(this.plugin.groupDisplayName(group, player)), "create", Map.of(List.of("maps", id, "opened"), LocalDate.now().toString()))) {
            this.plugin.lang().send(player, "mve-here", "%map%", this.plugin.groupDisplayName(group, player));
        }
    }

    /** Группа из одного хаба, без самой Анархии. / A group of the hub alone, without the Anarchy itself. */
    private boolean onlyHub(String map) {
        String group = this.plugin.service().groups().resolve(map);
        List<String> worlds = group == null ? List.of() : this.plugin.service().groups().worlds(group);
        return !worlds.isEmpty() && worlds.stream().allMatch(one -> one.toLowerCase(Locale.ROOT).contains("hub"));
    }

    private void write(Player player, List<String> maps) {
        List<String> now = this.cards.ids(YamlCards.moves());
        Map<List<String>, Object> all = new LinkedHashMap<>();
        for (String map : maps) {
            String id = map.toLowerCase(Locale.ROOT).replace(' ', '_');
            if (!id.matches("[a-z0-9_-]{1,48}")) {
                this.plugin.lang().send(player, "cd-bad-id");
            } else if (now.stream().anyMatch(one -> id.equalsIgnoreCase(one) || this.plugin.service().groups().resolve(id) != null
                    && this.plugin.service().groups().resolve(id).equalsIgnoreCase(this.plugin.service().groups().resolve(one)))) { // мир той же группы — та же карта / a world of the same group is the same map
                this.plugin.lang().send(player, "cd-taken", "%name%", id);
            } else {
                all.put(List.of("maps", id, "opened"), LocalDate.now().toString());
            }
        }
        if (!all.isEmpty()) {
            this.cards.write(player, ItemTransfer.FILE, String.join(", ", maps), "create", all);
        }
    }
}

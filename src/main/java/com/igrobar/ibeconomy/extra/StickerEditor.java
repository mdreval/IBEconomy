package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * 1.6.0: стикеры мышкой: набор открывается и показывает все свои стикеры, свои можно добавить, покрасить и удалить. Наборы и стикеры плагина удалить нельзя.
 * 1.6.0: stickers with the mouse: a pack opens and shows all its stickers, own ones can be added, painted and deleted. The plugin's packs and stickers can't be deleted.
 */
final class StickerEditor {
    static final List<String> RARITIES = List.of("common", "uncommon", "rare", "epic", "legendary");
    private static final String FILE = "stickers.yml";

    /** key — запись в own; null — строка редкости. / key — an entry of own; null — a line of a rarity. */
    private record One(String key, String text, String color, String rarity, boolean enabled) {
        boolean ours() {
            return this.rarity != null && this.text.startsWith("{t:");
        }
    }

    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    private final YamlCards cards;
    private Set<String> standard;

    StickerEditor(IBEconomy plugin, Editor editor, PlacedEditor placed, YamlCards cards) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
        this.cards = cards;
        cards.locked.put("stickers", this::standard);
        cards.above.put("stickers", (player, menu, again) -> menu.set(4, placed.item(player, Material.LIME_DYE, "sk-new-pack"), click -> this.newPack(click.player(), again)));
        cards.inside.put("stickers", (player, menu, id, again) -> {
            if (id != null) {
                List<One> all = this.all(id);
                menu.set(22, placed.item(player, Material.BOOKSHELF, "sk-open", "%count%", String.valueOf(all.size()), "%own%", String.valueOf(all.stream().filter(one -> !one.ours()).count())), click -> this.open(click.player(), id, 0, again));
            }
        });
    }

    /** Набор, который идёт с плагином. / A pack that comes with the plugin. */
    private boolean standard(String id) {
        if (this.standard == null) {
            Set<String> ids = Set.of();
            try (Reader reader = new InputStreamReader(java.util.Objects.requireNonNull(this.plugin.getResource(FILE)), StandardCharsets.UTF_8)) {
                ConfigurationSection packs = YamlConfiguration.loadConfiguration(reader).getConfigurationSection("packs");
                ids = packs == null ? ids : Set.copyOf(packs.getKeys(false));
            } catch (IOException | RuntimeException exception) {
                this.plugin.getLogger().fine("stickers: " + exception.getMessage());
            }
            this.standard = ids;
        }
        return this.standard.contains(id);
    }

    private List<One> all(String pack) {
        YamlConfiguration yaml = this.cards.yaml(FILE);
        List<One> all = new ArrayList<>();
        ConfigurationSection own = yaml.getConfigurationSection("packs." + pack + ".own");
        for (String key : own == null ? Set.<String>of() : own.getKeys(false)) {
            all.add(new One(key, own.getString(key + ".name", ""), own.getString(key + ".color", "&f"), null, own.getBoolean(key + ".enabled", true)));
        }
        ConfigurationSection lines = yaml.getConfigurationSection("packs." + pack + ".stickers");
        for (String rarity : lines == null ? Set.<String>of() : lines.getKeys(false)) {
            lines.getStringList(rarity).forEach(text -> all.add(new One(null, text, yaml.getString("rarities." + rarity, "&7"), rarity, true)));
        }
        all.sort(java.util.Comparator.comparing(One::ours)); // свои первыми / own ones first
        return all;
    }

    private void newPack(Player player, Consumer<Player> back) {
        this.editor.ask(player, "sk-ask-pack", typed -> {
            List<String> ids = this.cards.ids(MoreBooks.stickers());
            String id = "own-1";
            for (int i = 2; ids.contains(id); i++) {
                id = "own-" + i;
            }
            Map<List<String>, Object> changes = new LinkedHashMap<>();
            Map<String, Object> values = YamlCards.map("name", typed.strip(), "color", "&e", "icon", "NAME_TAG", "price", 80, "currency", "rubies");
            for (Map.Entry<String, Object> one : values.entrySet()) {
                changes.put(List.of("packs", id, one.getKey()), one.getValue());
            }
            if (this.cards.write(player, FILE, typed.strip(), "create", changes)) {
                this.cards.card(player, MoreBooks.stickers(), id, back);
            } else {
                back.accept(player);
            }
        });
    }

    private void open(Player player, String pack, int page, Consumer<Player> back) {
        List<One> all = this.all(pack);
        int at = Editor.page(page, all.size());
        Consumer<Player> again = who -> this.open(who, pack, at, back);
        YamlConfiguration yaml = this.cards.yaml(FILE);
        String name = Text.strip(this.cards.name(player, MoreBooks.stickers(), pack, yaml.getConfigurationSection("packs." + pack)));
        Menu menu = this.editor.list(player, Menu.fit(Text.strip(this.placed.text(player, "cd-book-stickers")) + ": " + name), at, Editor.pages(all.size()), next -> this.open(player, pack, next, back), back);
        this.placed.undoButton(player, menu, 5, again);
        menu.set(3, this.placed.item(player, Material.COMPARATOR, "sk-rarities"), click -> this.cards.card(click.player(), MoreBooks.stickers(), null, again));
        menu.set(4, this.placed.item(player, Material.LIME_DYE, "sk-new"), click -> this.fresh(click.player(), pack, again));
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            One one = all.get(at * Auction.INNER.length + i);
            String word = Text.color(one.color() + Traders.translate(one.text(), key -> this.plugin.lang().raw(this.plugin.lang().languageOf(player), key)));
            List<String> lore = new ArrayList<>(List.of(Text.color("&f") + player.getName() + " " + word));
            lore.addAll(this.placed.lines(player, one.ours() ? "sk-ours" : "sk-own"));
            menu.set(Auction.INNER[i], Menu.item(one.enabled() ? Stickers.dye(one.color()) : Material.GRAY_DYE, word, lore), one.ours() ? null : click -> {
                if (click.shift() && click.right()) {
                    this.cards.write(click.player(), FILE, Text.strip(word), "delete", this.without(pack, one));
                    again.accept(click.player());
                } else if (one.key() != null) {
                    this.cards.card(click.player(), MoreBooks.sticker(pack), one.key(), again);
                } else {
                    // строка редкости становится своей записью; у игроков, кто её носит, она остаётся / a line of a rarity becomes an own entry; the players who wear it keep it
                    String key = Stickers.OLD + Stickers.key(one.text());
                    Map<List<String>, Object> changes = this.without(pack, one);
                    changes.put(List.of("packs", pack, "own", key, "name"), one.text());
                    changes.put(List.of("packs", pack, "own", key, "color"), one.color());
                    if (this.cards.write(click.player(), FILE, Text.strip(word), "edit", changes)) {
                        this.cards.card(click.player(), MoreBooks.sticker(pack), key, again);
                    }
                }
            });
        }
        menu.open(player);
    }

    private Map<List<String>, Object> without(String pack, One one) {
        Map<List<String>, Object> changes = new LinkedHashMap<>();
        if (one.key() != null) {
            changes.put(List.of("packs", pack, "own", one.key()), null);
        } else {
            List<String> lines = new ArrayList<>(this.cards.yaml(FILE).getStringList("packs." + pack + ".stickers." + one.rarity()));
            lines.remove(one.text());
            changes.put(List.of("packs", pack, "stickers", one.rarity()), lines);
        }
        return changes;
    }

    /** Слово, потом цвет — и стикер готов. / The word, then the colour — and the sticker is ready. */
    private void fresh(Player player, String pack, Consumer<Player> back) {
        this.editor.ask(player, "sk-ask", typed -> {
            String word = typed.strip();
            this.cards.paint(player, Text.strip(Text.color(word)), "", code -> {
                String key = "s" + Long.toString(System.currentTimeMillis(), 36); // номер удалённого не повторится: его носили игроки / a deleted one's id never comes again: players wore it
                Map<List<String>, Object> changes = new LinkedHashMap<>();
                changes.put(List.of("packs", pack, "own", key, "name"), word);
                changes.put(List.of("packs", pack, "own", key, "color"), code);
                this.cards.write(player, FILE, word, "create", changes);
                back.accept(player);
            }, back);
        });
    }
}

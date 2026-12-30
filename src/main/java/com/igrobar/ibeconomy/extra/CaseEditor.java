package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * 1.5.1: кейсы мышкой (/ibe editor → Кейсы): клик по вещи в своём инвентаре добавляет её в кейс, клики по призу меняют шанс и
 * редкость, деньги, ранги, ключи и остальное — кнопками, сверху выбирается карта. Пишет в cases-templates.yml, как и команды.
 * 1.5.1: cases with the mouse (/ibe editor → Cases): a click on an item in your inventory adds it, clicks on a prize change its chance
 * and rarity, money, ranks, keys and the rest are buttons, the map is chosen on top. Writes to cases-templates.yml like the commands.
 */
final class CaseEditor {
    private final IBEconomy plugin;

    CaseEditor(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private Cases cases() {
        return this.plugin.extras().cases();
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

    // ------------------------------------------------------------------ all cases

    void open(Player player, int page) {
        List<String> ids = this.cases().templateIds();
        int per = Auction.INNER.length;
        int pages = Math.max(1, (ids.size() + per - 1) / per);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.text(player, "ce-title"));
        this.plugin.extras().auction().frame(menu, Material.PURPLE_STAINED_GLASS_PANE);
        for (int i = 0; i < per && at * per + i < ids.size(); i++) {
            Cases.Template template = this.cases().template(ids.get(at * per + i));
            menu.set(Auction.INNER[i], Menu.item(template.icon, this.cases().displayName(template.id, player), this.lines(player, "ce-case-lore", "%id%", template.id,
                    "%count%", String.valueOf(template.rewards.size()), "%maps%", template.maps.isEmpty() ? "-" : String.join(", ", template.maps.keySet()))),
                    click -> this.edit(click.player(), template.id, null, 0));
        }
        menu.set(4, Menu.item(Material.LIME_DYE, this.text(player, "ce-new"), this.lines(player, "ce-new-lore")), click -> this.ask(player, "ce-ask-name", input -> {
            String id = input.toLowerCase(Locale.ROOT).trim();
            player.performCommand(this.command() + " template create " + id.replace(' ', '_'));
            if (this.cases().template(id.replace(' ', '_')) != null) {
                this.edit(player, id.replace(' ', '_'), null, 0);
            }
        }));
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.open(player, next));
        menu.set(45, Menu.item(Material.OAK_DOOR, this.text(player, "ah-back"), List.of()), click -> this.plugin.extras().editor().open(click.player()));
        menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    private String command() {
        return Actions.label(this.cases(), "ibcase");
    }

    // ------------------------------------------------------------------ one case

    /** group — карта, чьи призы правим; null — общие. / group — whose prizes are edited; null — the common ones. */
    void edit(Player player, String id, String group, int page) {
        Cases.Template template = this.cases().template(id);
        if (template == null) {
            this.open(player, 0);
            return;
        }
        String key = group == null ? null : this.cases().mapKey(template, group);
        boolean own = group == null || key != null;
        List<Cases.Reward> prizes = key == null ? template.rewards : template.maps.get(key);
        String mapName = group == null ? this.text(player, "case-maps-common") : this.plugin.groupDisplayName(group, player);
        int per = Auction.INNER.length;
        int pages = Math.max(1, (prizes.size() + per - 1) / per);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.text(player, "ce-edit-title", "%case%", this.cases().displayName(id, player), "%map%", mapName));
        this.plugin.extras().auction().frame(menu, own ? Material.PURPLE_STAINED_GLASS_PANE : Material.GRAY_STAINED_GLASS_PANE);
        double total = prizes.stream().mapToInt(prize -> Math.max(0, prize.weight)).sum();
        for (int i = 0; i < per && at * per + i < prizes.size(); i++) {
            int index = at * per + i;
            Cases.Reward prize = prizes.get(index);
            menu.set(Auction.INNER[i], this.prizeIcon(player, prize, total, own ? "ce-prize-lore" : "ce-prize-view"), own ? click -> {
                if (click.shift() && click.right()) {
                    this.prize(click.player(), id, group, index, at);
                } else if (click.shift()) {
                    List<String> rarities = this.cases().rarityIds();
                    String next = rarities.get((rarities.indexOf(prize.rarity) + 1) % rarities.size());
                    this.change(click.player(), id, group, index, at, "rarity", next);
                } else {
                    this.change(click.player(), id, group, index, at, "weight", Math.max(1, prize.weight + (click.right() ? -1 : 1)));
                }
            } : null);
        }
        List<String> maps = new ArrayList<>(this.cases().realMaps().stream().filter(this.cases()::mapAllowed).toList());
        menu.set(0, Menu.item(Material.FILLED_MAP, this.text(player, "ed-map", "%map%", mapName), this.lines(player, "ce-map-lore")), click -> {
            int next = group == null ? 0 : maps.indexOf(group) + 1;
            this.edit(click.player(), id, next >= maps.size() ? null : maps.get(next), 0);
        });
        menu.set(9, Menu.item(Material.KNOWLEDGE_BOOK, this.text(player, "ah-help-title"), this.lines(player, own ? "ce-help" : "ce-help-common", "%map%", mapName)), null);
        if (own) {
            this.addButtons(player, menu, id, group);
            menu.onInventory(item -> {
                ItemStack copy = item.clone();
                Map<String, Object> reward = this.fresh();
                reward.put("item", copy.isSimilar(new ItemStack(copy.getType())) ? copy.getType().name() + ":" + copy.getAmount() : copy);
                this.add(player, id, group, reward);
            });
        } else {
            menu.set(46, Menu.item(Material.LIME_WOOL, this.text(player, "ce-own-copy", "%map%", mapName), this.lines(player, "ce-own-copy-lore")),
                    click -> this.own(click.player(), id, group, "copy"));
            menu.set(47, Menu.item(Material.GLASS, this.text(player, "ce-own-empty", "%map%", mapName), this.lines(player, "ce-own-empty-lore")),
                    click -> this.own(click.player(), id, group, "empty"));
        }
        if (key != null) {
            menu.set(46, Menu.item(Material.LAVA_BUCKET, this.text(player, "ce-own-reset"), this.lines(player, "ce-own-reset-lore")), click -> {
                if (click.shift()) {
                    this.own(click.player(), id, group, "reset");
                }
            });
        }
        menu.set(51, Menu.item(Material.GOLD_INGOT, this.text(player, "ce-price", "%value%", template.price.stripTrailingZeros().toPlainString()
                + (template.currency.isBlank() ? "" : " " + template.currency)), this.lines(player, "ce-price-lore")), click -> this.ask(player, "ed-ask-cost", input -> {
            CommandCosts.Cost cost = this.plugin.extras().commandCosts().parse(input);
            if (cost == null) {
                this.plugin.lang().send(player, "invalid-amount", "%input%", input);
            } else {
                this.cases().edit(id, yaml -> {
                    yaml.set("cases." + id + ".price", cost.amount().doubleValue());
                    if (cost.amount().signum() > 0) {
                        yaml.set("cases." + id + ".currency", cost.currency().id());
                    }
                });
            }
            this.edit(player, id, group, at);
        }));
        menu.set(52, Menu.item(template.key ? Material.TRIPWIRE_HOOK : Material.STRING, this.text(player, "ce-key", "%value%", this.text(player, template.key ? "ed-on" : "ed-off")),
                this.lines(player, "ce-key-lore")), click -> {
            this.cases().edit(id, yaml -> yaml.set("cases." + id + ".key", !template.key));
            this.edit(click.player(), id, group, at);
        });
        // 1.5.2: надпись над кейсом: включить или выключить / the label above the case: on or off
        boolean label = this.cases().labelOn(template);
        menu.set(53, Menu.item(Material.OAK_SIGN, this.text(player, "ce-label", "%value%", this.text(player, label ? "ed-on" : "ed-off")),
                this.lines(player, label ? "ce-label-lore" : "ce-label-off-lore")), click -> {
            if (!label || click.shift()) { // выключить — только Shift+клик: раньше надпись пропадала от случайного клика / off only by Shift+click: a stray click used to hide it
                this.cases().edit(id, yaml -> yaml.set("cases." + id + ".hologram", !label));
                if (label) {
                    this.cases().labelsLikeKind(id);
                }
            }
            this.edit(click.player(), id, group, at);
        });
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.edit(player, id, group, next));
        menu.set(45, Menu.item(Material.OAK_DOOR, this.text(player, "ah-back"), List.of()), click -> this.open(click.player(), 0));
        menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    private ItemStack prizeIcon(Player player, Cases.Reward prize, double total, String key) {
        ItemStack icon = this.cases().icon(prize).clone();
        ItemMeta meta = icon.getItemMeta();
        if (meta != null) {
            double chance = total <= 0 ? 0 : 100.0 * Math.max(0, prize.weight) / total;
            meta.setDisplayName(this.cases().prizeName(prize, player));
            meta.setLore(this.lines(player, key, "%rarity%", this.cases().rarityName(prize.rarity, player), "%weight%", String.valueOf(prize.weight),
                    "%chance%", String.format(Locale.ROOT, chance < 1 ? "%.2f" : "%.1f", chance)));
            icon.setItemMeta(meta);
        }
        return icon;
    }

    private void own(Player player, String id, String group, String how) {
        player.performCommand(this.command() + " template map " + id + " " + MapPick.shortName(group) + " " + how);
        this.edit(player, id, group, 0);
    }

    private void change(Player player, String id, String group, int index, int page, String field, Object value) {
        this.cases().editPrizes(id, group, list -> {
            if (index < list.size()) {
                Map<String, Object> copy = new LinkedHashMap<>();
                list.get(index).forEach((k, v) -> copy.put(String.valueOf(k), v));
                copy.put(field, value);
                list.set(index, copy);
            }
        });
        this.edit(player, id, group, page);
    }

    // ------------------------------------------------------------------ one prize

    private void prize(Player player, String id, String group, int index, int page) {
        Cases.Template template = this.cases().template(id);
        String key = group == null ? null : this.cases().mapKey(template, group);
        List<Cases.Reward> prizes = key == null ? template.rewards : template.maps.get(key);
        if (index >= prizes.size()) {
            this.edit(player, id, group, page);
            return;
        }
        Cases.Reward prize = prizes.get(index);
        double total = prizes.stream().mapToInt(one -> Math.max(0, one.weight)).sum();
        Menu menu = new Menu(3, this.text(player, "ce-prize-title"));
        menu.set(4, this.prizeIcon(player, prize, total, "ce-prize-view"), null);
        int[] steps = {-10, -1, 1, 10};
        Material[] icons = {Material.RED_CONCRETE, Material.RED_DYE, Material.LIME_DYE, Material.LIME_CONCRETE};
        for (int i = 0; i < steps.length; i++) {
            int step = steps[i];
            menu.set(i < 2 ? 10 + i : 13 + i - 1, Menu.item(icons[i], Text.color((step < 0 ? "&c" : "&a+") + step), List.of()), click -> {
                this.cases().editPrizes(id, group, list -> set(list, index, "weight", Math.max(1, prize.weight + step)));
                this.prize(click.player(), id, group, index, page);
            });
        }
        menu.set(12, Menu.item(Material.PAPER, this.text(player, "ce-weight", "%value%", String.valueOf(prize.weight)), this.lines(player, "ed-click-number")), click ->
                this.ask(player, "ed-ask-number", input -> {
                    long value = Feature.number(input, 0);
                    if (value < 1 || value > 1_000_000) {
                        this.plugin.lang().send(player, "invalid-amount", "%input%", input);
                    } else {
                        this.cases().editPrizes(id, group, list -> set(list, index, "weight", (int) value));
                    }
                    this.prize(player, id, group, index, page);
                }, "%now%", String.valueOf(prize.weight)));
        List<String> rarities = this.cases().rarityIds();
        menu.set(16, Menu.item(Material.AMETHYST_SHARD, this.text(player, "ce-rarity", "%value%", this.cases().rarityName(prize.rarity, player)), this.lines(player, "ed-click-toggle")), click -> {
            this.cases().editPrizes(id, group, list -> set(list, index, "rarity", rarities.get((rarities.indexOf(prize.rarity) + 1) % rarities.size())));
            this.prize(click.player(), id, group, index, page);
        });
        menu.set(18, Menu.item(Material.OAK_DOOR, this.text(player, "ah-back"), List.of()), click -> this.edit(click.player(), id, group, page));
        menu.set(26, Menu.item(Material.LAVA_BUCKET, this.text(player, "ed-delete"), this.lines(player, "ed-delete-lore")), click -> {
            if (click.shift()) {
                this.cases().editPrizes(id, group, list -> {
                    if (index < list.size()) {
                        list.remove(index);
                    }
                });
                this.edit(click.player(), id, group, page);
            }
        });
        menu.open(player);
    }

    private static void set(List<Map<?, ?>> list, int index, String field, Object value) {
        if (index < list.size()) {
            Map<String, Object> copy = new LinkedHashMap<>();
            list.get(index).forEach((k, v) -> copy.put(String.valueOf(k), v));
            copy.put(field, value);
            list.set(index, copy);
        }
    }

    // ------------------------------------------------------------------ new prizes

    private Map<String, Object> fresh() {
        Map<String, Object> reward = new LinkedHashMap<>();
        reward.put("rarity", this.cases().rarityIds().get(0));
        reward.put("weight", 10);
        return reward;
    }

    private void add(Player player, String id, String group, Map<String, Object> reward) {
        this.cases().editPrizes(id, group, list -> list.add(reward));
        this.edit(player, id, group, Integer.MAX_VALUE);
    }

    /** Приз словами, как в /ibcase addprize: тип и значения. / A prize in words, as in /ibcase addprize. */
    private void typed(Player player, String id, String group, String type, String input) {
        Map<String, Object> reward = this.fresh();
        String problem = this.cases().prize(reward, type, input.trim().split("\\s+"));
        if (problem != null) {
            this.plugin.lang().send(player, "case-template-bad-value", "%field%", type, "%value%", input, "%hint%", problem);
            this.edit(player, id, group, Integer.MAX_VALUE);
        } else {
            this.add(player, id, group, reward);
        }
    }

    private void addButtons(Player player, Menu menu, String id, String group) {
        menu.set(1, Menu.item(Material.GOLD_NUGGET, this.text(player, "ce-add-money"), this.lines(player, "ce-add-money-lore")),
                click -> this.ask(player, "ce-ask-money", input -> this.typed(player, id, group, "money", input),
                        "%currencies%", String.join(", ", this.plugin.service().currencyManager().ids())));
        menu.set(2, Menu.item(Material.NAME_TAG, this.text(player, "ce-add-rank"), this.lines(player, "ce-add-rank-lore")),
                click -> this.pick(player, id, group, this.cases().rankIds(), rank -> Material.GOLDEN_HELMET,
                        rank -> this.ask(player, "ce-ask-time", input -> this.typed(player, id, group, "rank", rank + (input.trim().equals("0") ? "" : " " + input.trim())))));
        menu.set(3, Menu.item(Menu.material("TRIAL_KEY", Material.SHEARS), this.text(player, "ce-add-key"), this.lines(player, "ce-add-key-lore")),
                click -> this.pick(player, id, group, this.cases().templateIds(), key -> this.cases().template(key).icon,
                        key -> this.typed(player, id, group, "key", key + " 1")));
        menu.set(5, Menu.item(Material.TOTEM_OF_UNDYING, this.text(player, "ce-add-totem"), this.lines(player, "ce-add-totem-lore")),
                click -> this.pick(player, id, group, this.cases().totemIds(), this.cases()::totemIcon, totem -> this.typed(player, id, group, "totem", totem)));
        menu.set(4, Menu.item(Material.CHEST_MINECART, this.text(player, "ce-add-kit"), this.lines(player, "ce-add-kit-lore")),
                click -> this.pick(player, id, group, this.plugin.extras().joinKits().ids(), this.plugin.extras().joinKits()::iconOf, kit -> this.typed(player, id, group, "kit", kit)));
        menu.set(6, Menu.item(Material.EXPERIENCE_BOTTLE, this.text(player, "ce-add-xp"), this.lines(player, "ce-add-xp-lore")),
                click -> this.ask(player, "ce-ask-xp", input -> this.typed(player, id, group, "xp", input)));
        menu.set(7, Menu.item(Material.COMMAND_BLOCK, this.text(player, "ce-add-command"), this.lines(player, "ce-add-command-lore")),
                click -> this.ask(player, "ce-ask-command", input -> this.typed(player, id, group, "command", input)));
    }

    /** Выбор из списка мышкой. / A choice from a list with the mouse. */
    private void pick(Player player, String id, String group, Collection<String> ids, Function<String, Material> icon, Consumer<String> action) {
        Menu menu = new Menu(6, this.text(player, "ce-pick"));
        this.plugin.extras().auction().frame(menu, Material.PURPLE_STAINED_GLASS_PANE);
        int i = 0;
        for (String one : ids) {
            if (i >= Auction.INNER.length) {
                break;
            }
            menu.set(Auction.INNER[i++], Menu.item(icon.apply(one), Text.color("&e") + one, List.of()), click -> action.accept(one));
        }
        menu.set(45, Menu.item(Material.OAK_DOOR, this.text(player, "ah-back"), List.of()), click -> this.edit(click.player(), id, group, 0));
        menu.open(player);
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.ConfigEdit;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.1: контракты мышкой (/ibe editor → Контракты): идущие, заготовки и новый — предмет кликом из инвентаря, количество, срок,
 * награда, карта. / 1.5.1: contracts with the mouse (/ibe editor → Contracts): running ones, presets and a new one.
 */
final class ContractEditor {
    private static final class Draft {
        ItemStack item = new ItemStack(Material.IRON_INGOT);
        int amount = 1000;
        double hours = 24;
        BigDecimal money; // null — auto
        String map;
        String id;
    }

    private final IBEconomy plugin;
    private final Map<UUID, Draft> drafts = new ConcurrentHashMap<>();

    ContractEditor(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private Contracts contracts() {
        return this.plugin.extras().contracts();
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

    // ------------------------------------------------------------------ list

    void open(Player player, int page) {
        Contracts contracts = this.contracts();
        List<Contracts.Contract> running = new ArrayList<>();
        contracts.openMaps().forEach(map -> running.addAll(contracts.on(map)));
        List<Contracts.Preset> presets = contracts.presets();
        int per = Auction.INNER.length;
        int size = running.size() + presets.size();
        int pages = Math.max(1, (size + per - 1) / per);
        int at = Math.max(0, Math.min(page, pages - 1));
        Menu menu = new Menu(6, this.text(player, "cte-title"));
        this.plugin.extras().auction().frame(menu, Material.BROWN_STAINED_GLASS_PANE);
        for (int i = 0; i < per && at * per + i < size; i++) {
            int index = at * per + i;
            if (index < running.size()) {
                Contracts.Contract c = running.get(index);
                menu.set(Auction.INNER[i], this.icon(c.item, this.text(player, "cte-running", "%item%", Auction.itemName(c.item)), this.lines(player, "cte-running-lore",
                        "%map%", this.plugin.groupDisplayName(c.group, player), "%done%", String.valueOf(c.done), "%amount%", String.valueOf(c.amount),
                        "%time%", Feature.duration(c.until - System.currentTimeMillis())), true), click -> {
                    if (click.shift() && click.right()) {
                        contracts.stop(c.id);
                        this.plugin.tasks().playerLater(player, () -> this.open(player, at), 10L);
                    }
                });
                continue;
            }
            Contracts.Preset preset = presets.get(index - running.size());
            menu.set(Auction.INNER[i], this.icon(preset.item(), Text.color("&e") + preset.id(), this.lines(player, "cte-preset-lore", "%item%", Auction.itemName(preset.item()),
                    "%amount%", String.valueOf(preset.amount()), "%hours%", number(preset.hours()), "%reward%", preset.money() == null ? "auto" : preset.money().toPlainString(),
                    "%maps%", preset.maps().isEmpty() ? this.text(player, "ed-all-maps") : String.join(", ", preset.maps()),
                    "%auto%", this.text(player, preset.auto() ? "ed-on" : "ed-off")), false), click -> {
                if (click.shift() && click.right()) {
                    if (this.write(player, null, "contracts", preset.id())) {
                        this.open(click.player(), at);
                    }
                } else if (click.right()) {
                    if (this.write(player, String.valueOf(!preset.auto()), "contracts", preset.id(), "auto")) {
                        this.open(click.player(), at);
                    }
                } else {
                    Draft draft = new Draft();
                    draft.item = preset.item().clone();
                    draft.amount = preset.amount();
                    draft.hours = preset.hours();
                    draft.money = preset.money();
                    draft.map = preset.maps().isEmpty() ? null : MapPick.resolve(this.plugin, preset.maps().get(0));
                    draft.id = preset.id();
                    this.drafts.put(player.getUniqueId(), draft);
                    this.builder(click.player());
                }
            });
        }
        menu.set(4, Menu.item(Material.LIME_DYE, this.text(player, "cte-new"), this.lines(player, "cte-new-lore")), click -> {
            this.drafts.put(player.getUniqueId(), new Draft());
            this.builder(click.player());
        });
        Paging.buttons(this.plugin, player, menu, at, pages, next -> this.open(player, next));
        menu.set(45, Menu.item(Material.OAK_DOOR, this.text(player, "ah-back"), List.of()), click -> this.plugin.extras().editor().open(click.player()));
        menu.set(8, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    private static String number(double value) {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }

    private ItemStack icon(ItemStack item, String name, List<String> lore, boolean glow) {
        ItemStack icon = item.clone();
        icon.setAmount(1);
        var meta = icon.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLore(lore);
            icon.setItemMeta(meta);
        }
        return glow ? Menu.glow(icon) : icon;
    }

    private boolean write(Player player, String rendered, String... path) {
        try {
            ConfigEdit.set(this.plugin.file("contracts.yml"), rendered, path);
            this.contracts().load(this.plugin.getConfig());
            return true;
        } catch (IOException exception) {
            this.plugin.lang().send(player, "error", "%error%", "contracts.yml: " + exception.getMessage());
            return false;
        }
    }

    // ------------------------------------------------------------------ builder

    private void builder(Player player) {
        Draft draft = this.drafts.computeIfAbsent(player.getUniqueId(), uuid -> new Draft());
        Contracts contracts = this.contracts();
        List<String> maps = contracts.openMaps();
        if (maps.isEmpty()) {
            this.plugin.lang().send(player, "feature-not-here");
            return;
        }
        String here = this.plugin.service().groupOf(player.getUniqueId());
        String map = draft.map != null && contracts.mapAllowed(draft.map) ? draft.map : contracts.mapAllowed(here) ? here : maps.get(0);
        draft.map = map;
        BigDecimal money = draft.money == null ? contracts.autoMoney(draft.item.getType(), draft.amount, map) : draft.money;
        Menu menu = new Menu(4, this.text(player, "cte-builder"));
        menu.set(4, this.icon(draft.item, Text.color("&e") + Auction.itemName(draft.item), this.lines(player, "cte-item-lore"), false), null);
        menu.onInventory(item -> {
            draft.item = DupeWatch.clean(item.clone());
            draft.item.setAmount(1);
            this.builder(player);
        });
        menu.set(10, Menu.item(Material.CHEST, this.text(player, "cte-amount", "%value%", String.valueOf(draft.amount)), this.lines(player, "cte-step-lore", "%step%", "100")), click -> {
            if (click.shift()) {
                this.ask(player, "ed-ask-number", input -> {
                    draft.amount = (int) Math.max(1, Math.min(10_000_000, Feature.number(input, draft.amount)));
                    this.builder(player);
                }, "%now%", String.valueOf(draft.amount));
                return;
            }
            draft.amount = Math.max(1, click.right() ? draft.amount - 100 : draft.amount == 1 ? 100 : draft.amount + 100);
            this.builder(click.player());
        });
        menu.set(12, Menu.item(Material.CLOCK, this.text(player, "cte-hours", "%value%", number(draft.hours)), this.lines(player, "cte-step-lore", "%step%", "1")), click -> {
            if (click.shift()) {
                this.ask(player, "ed-ask-number", input -> {
                    BigDecimal value = Money.parse(input);
                    draft.hours = value == null ? draft.hours : Math.max(0.05, Math.min(8760, value.doubleValue()));
                    this.builder(player);
                }, "%now%", number(draft.hours));
                return;
            }
            draft.hours = Math.max(1, draft.hours + (click.right() ? -1 : 1));
            this.builder(click.player());
        });
        menu.set(14, Menu.item(Material.GOLD_INGOT, this.text(player, "cte-money", "%value%", this.plugin.service().currencyManager().primary().format(money)
                + (draft.money == null ? " (auto)" : "")), this.lines(player, "cte-money-lore")), click -> {
            if (click.right()) {
                draft.money = null;
                this.builder(click.player());
                return;
            }
            this.ask(player, "ed-ask-number", input -> {
                BigDecimal value = Money.parse(input);
                if (value == null || value.signum() <= 0) {
                    this.plugin.lang().send(player, "invalid-amount", "%input%", input);
                } else {
                    draft.money = value;
                }
                this.builder(player);
            }, "%now%", money.toPlainString());
        });
        menu.set(16, Menu.item(Material.FILLED_MAP, this.text(player, "ed-map", "%map%", this.plugin.groupDisplayName(map, player)), this.lines(player, "cte-map-lore")), click -> {
            draft.map = maps.get((maps.indexOf(map) + 1) % maps.size());
            this.builder(click.player());
        });
        menu.set(21, Menu.item(Material.LIME_WOOL, this.text(player, "cte-start"), this.lines(player, "cte-start-lore")), click -> {
            click.player().closeInventory();
            Contracts.Preset preset = new Contracts.Preset(draft.id == null ? "" : draft.id, draft.item, draft.amount, draft.hours, List.of(), draft.money,
                    this.bonus(draft.id), true);
            if (contracts.start(preset, map, false) == null) {
                this.plugin.lang().send(player, "ct-too-many", "%max%", String.valueOf(contracts.config.getInt("max-active", 3)));
            } else {
                this.plugin.audit(player.getName() + " started a contract: " + draft.amount + " " + draft.item.getType() + " on " + map);
                this.plugin.lang().send(player, "ct-started-admin", "%map%", this.plugin.groupDisplayName(map, player));
            }
        });
        menu.set(23, Menu.item(Material.WRITABLE_BOOK, this.text(player, "cte-save"), this.lines(player, "cte-save-lore")), click -> this.save(click.player(), draft));
        menu.set(27, Menu.item(Material.OAK_DOOR, this.text(player, "ah-back"), List.of()), click -> this.open(click.player(), 0));
        menu.set(35, Menu.item(Material.BARRIER, this.text(player, "ah-close"), List.of()), click -> click.player().closeInventory());
        menu.open(player);
    }

    /** Предметы и команды заготовки остаются и при запуске из редактора. / A preset's items and commands stay when started here. */
    private Prize bonus(String id) {
        return this.contracts().presets().stream().filter(preset -> preset.id().equals(id)).map(Contracts.Preset::prize).findFirst().orElse(Prize.NONE);
    }

    private void save(Player player, Draft draft) {
        if (!draft.item.isSimilar(new ItemStack(draft.item.getType()))) {
            this.plugin.lang().send(player, "cte-plain-only"); // в файле — только обычные предметы / the file holds plain items only
            return;
        }
        String id = draft.id;
        if (id == null) {
            id = draft.item.getType().name().toLowerCase(Locale.ROOT);
            String base = id;
            List<String> taken = this.contracts().presets().stream().map(Contracts.Preset::id).toList();
            for (int i = 2; taken.contains(id); i++) {
                id = base + "-" + i;
            }
            draft.id = id;
        }
        if (this.write(player, draft.item.getType().name(), "contracts", id, "item") && this.write(player, String.valueOf(draft.amount), "contracts", id, "amount")
                && this.write(player, number(draft.hours), "contracts", id, "hours") && this.write(player, "[" + MapPick.shortName(draft.map) + "]", "contracts", id, "maps")
                && this.write(player, draft.money == null ? "auto" : draft.money.toPlainString(), "contracts", id, "reward", "money")) {
            this.plugin.lang().send(player, "cte-saved", "%name%", id);
            this.open(player, 0);
        }
    }
}

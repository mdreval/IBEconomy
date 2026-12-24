package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * 1.5.4: история продаж и покупок игрока на аукционе и рубиновом рынке: последние 45 сделок, общая для сети серверов.
 * 1.5.4: a player's sales and purchases on the auction and the ruby market: the last 45 deals, shared by the network.
 */
final class SaleLog {
    private static final String KIND = "ahlog";
    private static final int KEEP = 45;

    /** Сделка: sold — я продал, иначе купил. / A deal: sold — I sold, otherwise bought. */
    record Deal(long time, boolean sold, String type, String name, int amount, BigDecimal price, String currency, String other, String group) {
    }

    private final IBEconomy plugin;

    SaleLog(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private static String clean(String text) {
        return text == null ? "" : text.replace('\n', ' ').replace('\t', ' ');
    }

    /** В фоне. / Off the main thread. */
    void add(UUID owner, boolean sold, ItemStack item, BigDecimal price, Currency currency, String other, String group) {
        if (owner == null || item == null) {
            return;
        }
        String name = item.hasItemMeta() && item.getItemMeta().hasDisplayName() ? item.getItemMeta().getDisplayName() : "";
        String line = String.join("\t", String.valueOf(System.currentTimeMillis()), sold ? "s" : "b", item.getType().name(), clean(name), String.valueOf(item.getAmount()),
                price.toPlainString(), currency.id(), clean(other), group);
        try {
            for (int i = 0; i < 5; i++) {
                Rows.Shared row = this.plugin.service().accounts().storage().sharedGet(KIND, owner.toString());
                List<String> lines = new ArrayList<>(List.of(line));
                if (row != null) {
                    lines.addAll(List.of(row.data().split("\n")));
                }
                String text = String.join("\n", lines.subList(0, Math.min(KEEP, lines.size())));
                if (row == null ? this.plugin.service().accounts().storage().sharedInsert(KIND, owner.toString(), 1, text)
                        : this.plugin.service().accounts().storage().sharedUpdate(KIND, owner.toString(), row.version(), row.version() + 1, text)) {
                    return;
                }
            }
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning("auction sales: " + exception.getMessage());
        }
    }

    private List<Deal> read(UUID owner) {
        List<Deal> out = new ArrayList<>();
        try {
            Rows.Shared row = this.plugin.service().accounts().storage().sharedGet(KIND, owner.toString());
            for (String line : row == null ? new String[0] : row.data().split("\n")) {
                String[] p = line.split("\t", -1);
                if (p.length >= 9) {
                    out.add(new Deal(Long.parseLong(p[0]), p[1].equals("s"), p[2], p[3], Integer.parseInt(p[4]), new BigDecimal(p[5]), p[6], p[7], p[8]));
                }
            }
        } catch (java.sql.SQLException | NumberFormatException exception) {
            this.plugin.getLogger().warning("auction sales: " + exception.getMessage());
        }
        return out;
    }

    void open(Player player, java.util.function.Consumer<Player> back) {
        this.plugin.tasks().async(() -> {
            List<Deal> deals = this.read(player.getUniqueId());
            this.plugin.tasks().player(player, () -> {
                Menu menu = new Menu(6, this.plugin.lang().get(player, "sl-title"));
                int slot = 0;
                BigDecimal[] sum = {BigDecimal.ZERO, BigDecimal.ZERO};
                for (Deal deal : deals) {
                    Currency currency = this.plugin.service().currencyManager().get(deal.currency());
                    if (currency == null) {
                        continue;
                    }
                    if (currency == this.plugin.service().currencyManager().primary()) {
                        sum[deal.sold() ? 0 : 1] = sum[deal.sold() ? 0 : 1].add(deal.price());
                    }
                    Look look = new Look(this.plugin, player).gap().text(deal.sold() ? "sl-sold" : "sl-bought", "%price%", currency.format(deal.price()))
                            .text(deal.sold() ? "sl-buyer" : "sl-seller", "%player%", deal.other()).text("sl-map", "%map%", this.plugin.groupDisplayName(deal.group(), player))
                            .text("sl-ago", "%time%", Look.time(this.plugin, player, System.currentTimeMillis() - deal.time()));
                    ItemStack icon = look.on(Menu.material(deal.type(), Material.PAPER), deal.name().isEmpty() ? null : deal.name());
                    icon.setAmount(Math.max(1, Math.min(icon.getMaxStackSize(), deal.amount())));
                    Look.tint(icon, deal.sold() ? "green" : "aqua");
                    menu.set(slot++, icon, null);
                }
                Currency primary = this.plugin.service().currencyManager().primary();
                menu.set(49, new Look(this.plugin, player).gap().text(deals.isEmpty() ? "sl-empty" : "sl-total", "%sold%", primary.format(sum[0]), "%bought%", primary.format(sum[1]))
                        .on(Material.BOOK, this.plugin.lang().get(player, "sl-name")), null);
                menu.set(45, Menu.item(Material.ARROW, this.plugin.lang().get(player, "ah-back"), List.of()), click -> back.accept(click.player()));
                menu.open(player);
            });
        });
    }
}

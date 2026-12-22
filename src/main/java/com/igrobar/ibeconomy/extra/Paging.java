package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.List;
import java.util.function.IntConsumer;
import org.bukkit.Material;
import org.bukkit.entity.Player;

/** Кнопки страниц в меню 6×9. / Page buttons of a 6×9 menu. */
final class Paging {
    private Paging() {
    }

    static void buttons(IBEconomy plugin, Player player, Menu menu, int page, int pages, IntConsumer open) {
        if (page > 0) {
            menu.set(48, Menu.item(Material.ARROW, plugin.lang().get(player, "ah-prev"), List.of()), click -> open.accept(page - 1));
        }
        menu.set(49, Menu.item(Material.PAPER, plugin.lang().get(player, "ah-page", "%page%", String.valueOf(page + 1), "%pages%", String.valueOf(pages)),
                List.of()), click -> open.accept(page));
        if (page < pages - 1) {
            menu.set(50, Menu.item(Material.ARROW, plugin.lang().get(player, "ah-next"), List.of()), click -> open.accept(page + 1));
        }
    }
}

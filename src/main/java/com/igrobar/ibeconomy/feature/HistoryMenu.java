package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.gui.MenuHolder;
import com.igrobar.ibeconomy.storage.Rows;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/** /history — своя история операций в меню. / Your own operation history in a menu. */
public final class HistoryMenu implements MenuHolder {
    private static final int PER_PAGE = 45;
    private static final int BACK_SLOT = 49;
    private final UUID owner;
    private final String ownerName;
    private final Currency filter;
    private final int page;
    /** Открыто из меню админа: кнопка «Назад» ведёт к балансам игрока. / Opened from the admin menu: Back leads to the player's balances. */
    private final boolean adminBack;
    private Inventory inventory;

    private HistoryMenu(UUID owner, String ownerName, Currency filter, int page, boolean adminBack) {
        this.owner = owner;
        this.ownerName = ownerName;
        this.filter = filter;
        this.page = page;
        this.adminBack = adminBack;
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    public static BaseCommand command(IBEconomy plugin, String name, List<String> aliases) {
        return new BaseCommand(plugin, name, aliases, "ibeconomy.history") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                Currency filter = null;
                int page = 0;
                for (String arg : args) {
                    Currency currency = this.plugin.service().currencyManager().get(arg);
                    if (currency != null) {
                        filter = currency;
                    } else {
                        try {
                            page = Math.max(0, Integer.parseInt(arg) - 1);
                        } catch (NumberFormatException ignored) {
                            // не число
                        }
                    }
                }
                open(this.plugin, player, player.getUniqueId(), player.getName(), filter, page);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                return this.currencyIds(sender);
            }
        };
    }

    /** Загрузка в фоне, открытие в потоке игрока. / Loads in background, opens on the player's thread. */
    public static void open(IBEconomy plugin, Player viewer, UUID owner, String ownerName, Currency filter, int page) {
        open(plugin, viewer, owner, ownerName, filter, page, false);
    }

    /** adminBack — показать кнопку «Назад» в меню админа. / adminBack — show a Back button to the admin menu. */
    public static void open(IBEconomy plugin, Player viewer, UUID owner, String ownerName, Currency filter, int page, boolean adminBack) {
        plugin.tasks().async(() -> {
            plugin.service().accounts().flush();
            List<Rows.Transaction> rows;
            try {
                rows = plugin.service().accounts().storage().history(owner, filter == null ? null : filter.id(), PER_PAGE + 1, page * PER_PAGE);
            } catch (SQLException exception) {
                plugin.lang().send(viewer, "error", "%error%", exception.getMessage());
                return;
            }
            plugin.tasks().player(viewer, () -> show(plugin, viewer, owner, ownerName, filter, page, rows, adminBack));
        });
    }

    private static void show(IBEconomy plugin, Player viewer, UUID owner, String ownerName, Currency filter, int page, List<Rows.Transaction> rows,
            boolean adminBack) {
        HistoryMenu menu = new HistoryMenu(owner, ownerName, filter, page, adminBack);
        menu.inventory = Bukkit.createInventory(menu, 54, plugin.lang().get(viewer, "menu-history-title", "%player%", ownerName, "%page%", String.valueOf(page + 1)));
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        String language = plugin.lang().languageOf(viewer);
        for (int i = 0; i < Math.min(PER_PAGE, rows.size()); i++) {
            Rows.Transaction row = rows.get(i);
            Currency currency = plugin.service().currencyManager().get(row.currency());
            boolean income = switch (row.type()) {
                case "DEPOSIT", "PAY_IN", "ADMIN_GIVE", "REWARD", "EXCHANGE_IN", "BANK_OUT", "INTEREST", "NOTE_IN", "DONATE" -> true;
                default -> false;
            };
            ItemStack item = new ItemStack(income ? Material.LIME_STAINED_GLASS_PANE : Material.RED_STAINED_GLASS_PANE);
            if (row.type().equals("SET") || row.type().equals("ADMIN_SET") || row.type().equals("RESET") || row.type().equals("IMPORT")) {
                item = new ItemStack(Material.YELLOW_STAINED_GLASS_PANE);
            }
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                String amount = currency == null ? row.amount().toPlainString() : currency.format(row.amount());
                meta.setDisplayName(plugin.lang().get(viewer, "menu-history-entry", "%type%",
                        plugin.lang().raw(language, "tx-" + row.type().toLowerCase(Locale.ROOT)), "%amount%", amount));
                String other = "";
                if (row.other() != null) {
                    OfflinePlayer player = Bukkit.getOfflinePlayer(row.other());
                    other = player.getName() == null ? "" : player.getName();
                }
                List<String> lore = new ArrayList<>();
                for (String line : plugin.lang().get(viewer, "menu-history-lore", "%time%", format.format(new Date(row.time())),
                        "%balance%", currency == null ? row.balance().toPlainString() : currency.format(row.balance()),
                        "%map%", plugin.groupDisplayName(row.group(), viewer), "%other%", other.isEmpty() ? "-" : other,
                        "%reason%", row.reason() == null ? "-" : row.reason()).split("\n")) {
                    lore.add(line);
                }
                meta.setLore(lore);
                item.setItemMeta(meta);
            }
            menu.inventory.setItem(i, item);
        }
        if (page > 0) {
            menu.inventory.setItem(45, button(Material.ARROW, plugin.lang().get(viewer, "menu-previous")));
        }
        if (adminBack) {
            menu.inventory.setItem(BACK_SLOT, button(Material.OAK_DOOR, plugin.lang().get(viewer, "menu-back")));
        } else {
            ItemStack home = com.igrobar.ibeconomy.extra.MainMenu.homeItem(plugin, viewer);
            if (home != null) {
                menu.inventory.setItem(BACK_SLOT, home); // 1.4.4: назад в главное меню / back to the main menu
            }
        }
        if (rows.size() > PER_PAGE) {
            menu.inventory.setItem(53, button(Material.ARROW, plugin.lang().get(viewer, "menu-next")));
        }
        com.igrobar.ibeconomy.extra.Look.dress(menu.inventory, 0);
        viewer.openInventory(menu.inventory);
    }

    private static ItemStack button(Material material, String name) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            item.setItemMeta(meta);
        }
        return item;
    }

    @Override
    public void click(IBEconomy plugin, Player player, int slot, boolean shift, boolean right) {
        if (slot == 45 && this.page > 0) {
            open(plugin, player, this.owner, this.ownerName, this.filter, this.page - 1, this.adminBack);
        } else if (slot == 53) {
            open(plugin, player, this.owner, this.ownerName, this.filter, this.page + 1, this.adminBack);
        } else if (slot == BACK_SLOT && this.adminBack && player.hasPermission("ibeconomy.admin")) {
            AdminMenu.openPlayer(plugin, player, this.owner, this.ownerName);
        } else if (slot == BACK_SLOT && !this.adminBack && this.inventory.getItem(BACK_SLOT) != null) {
            com.igrobar.ibeconomy.extra.MainMenu.goHome(plugin, player);
        }
    }
}

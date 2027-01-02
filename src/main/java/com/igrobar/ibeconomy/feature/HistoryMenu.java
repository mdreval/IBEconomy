package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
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
    private static final int KIND_SLOT = 47;
    private final UUID owner;
    private final String ownerName;
    private final Currency filter;
    private final int page;
    /** Открыто из меню админа: кнопка «Назад» ведёт к балансам игрока. / Opened from the admin menu: Back leads to the player's balances. */
    private final boolean adminBack;
    /** Что показывать: вид из TxType.KINDS. / What to show: one of TxType.KINDS. */
    private final String kind;
    private Inventory inventory;

    private HistoryMenu(UUID owner, String ownerName, Currency filter, int page, boolean adminBack, String kind) {
        this.kind = kind;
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

    private static final int CHAT_SLOT = 51;
    private static volatile String commandName = "history";

    public static BaseCommand command(IBEconomy plugin, String name, List<String> aliases) {
        commandName = name;
        return new BaseCommand(plugin, name, aliases, "ibeconomy.history") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                Currency filter = null;
                int page = 0;
                String kind = "all";
                boolean chat = false;
                for (String arg : args) {
                    if (arg.equalsIgnoreCase("chat")) { // 1.6.2: строками в чат / as lines in the chat
                        chat = true;
                        continue;
                    }
                    if (TxType.KINDS.contains(arg.toLowerCase(Locale.ROOT)) && this.plugin.service().currencyManager().get(arg) == null) {
                        kind = arg.toLowerCase(Locale.ROOT);
                        continue;
                    }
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
                if (chat) {
                    Currency currency = filter;
                    String shown = kind;
                    int at = page + 1;
                    this.plugin.tasks().async(() -> com.igrobar.ibeconomy.command.History.own(this.plugin, player, commandName, currency, shown, at));
                    return;
                }
                open(this.plugin, player, player.getUniqueId(), player.getName(), filter, page, false, kind);
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                List<String> options = new ArrayList<>(this.currencyIds(sender));
                options.addAll(TxType.KINDS);
                options.add("chat");
                return options;
            }
        };
    }

    /** Загрузка в фоне, открытие в потоке игрока. / Loads in background, opens on the player's thread. */
    public static void open(IBEconomy plugin, Player viewer, UUID owner, String ownerName, Currency filter, int page) {
        open(plugin, viewer, owner, ownerName, filter, page, false);
    }

    /** adminBack — показать кнопку «Назад» в меню админа. / adminBack — show a Back button to the admin menu. */
    public static void open(IBEconomy plugin, Player viewer, UUID owner, String ownerName, Currency filter, int page, boolean adminBack) {
        open(plugin, viewer, owner, ownerName, filter, page, adminBack, "all");
    }

    public static void open(IBEconomy plugin, Player viewer, UUID owner, String ownerName, Currency filter, int page, boolean adminBack, String kind) {
        plugin.tasks().async(() -> {
            plugin.service().accounts().flush();
            List<Rows.Transaction> rows;
            try {
                rows = plugin.service().accounts().storage().history(owner, filter == null ? null : filter.id(), kind, PER_PAGE + 1, page * PER_PAGE);
            } catch (SQLException exception) {
                plugin.lang().send(viewer, "error", "%error%", exception.getMessage());
                return;
            }
            plugin.tasks().player(viewer, () -> show(plugin, viewer, owner, ownerName, filter, page, rows, adminBack, kind));
        });
    }

    private static void show(IBEconomy plugin, Player viewer, UUID owner, String ownerName, Currency filter, int page, List<Rows.Transaction> rows,
            boolean adminBack, String kind) {
        HistoryMenu menu = new HistoryMenu(owner, ownerName, filter, page, adminBack, kind);
        menu.inventory = Bukkit.createInventory(menu, 54, plugin.lang().get(viewer, "menu-history-title", "%player%", ownerName, "%page%", String.valueOf(page + 1)));
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        String language = plugin.lang().languageOf(viewer);
        for (int i = 0; i < Math.min(PER_PAGE, rows.size()); i++) {
            Rows.Transaction row = rows.get(i);
            Currency currency = plugin.service().currencyManager().get(row.currency());
            int sign = TxType.sign(row.type());
            ItemStack item = new ItemStack(sign > 0 ? Material.LIME_STAINED_GLASS_PANE : sign < 0 ? Material.RED_STAINED_GLASS_PANE : Material.YELLOW_STAINED_GLASS_PANE);
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                String amount = currency == null ? row.amount().toPlainString() : currency.format(row.amount());
                meta.setDisplayName(plugin.lang().get(viewer, "menu-history-entry", "%type%",
                        plugin.lang().raw(language, "tx-" + row.type().toLowerCase(Locale.ROOT)), "%amount%", TxType.colored(row.type(), amount)));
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
        ItemStack hopper = button(Material.HOPPER, plugin.lang().get(viewer, "hf-title"));
        ItemMeta shown = hopper.getItemMeta();
        if (shown != null) {
            List<String> lines = new ArrayList<>();
            for (String one : TxType.KINDS) {
                lines.add((one.equals(kind) ? "§a▸ " : "§8  ") + plugin.lang().get(viewer, "hf-" + one));
            }
            lines.add("");
            lines.add(plugin.lang().get(viewer, "hf-hint"));
            shown.setLore(lines);
            hopper.setItemMeta(shown);
        }
        menu.inventory.setItem(KIND_SLOT, hopper);
        if (owner.equals(viewer.getUniqueId()) || viewer.hasPermission("ibeconomy.eco.history") || viewer.hasPermission("ibeconomy.eco")) {
            menu.inventory.setItem(CHAT_SLOT, button(Material.WRITABLE_BOOK, plugin.lang().get(viewer, "history-to-chat")));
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
            open(plugin, player, this.owner, this.ownerName, this.filter, this.page - 1, this.adminBack, this.kind);
        } else if (slot == CHAT_SLOT && this.inventory.getItem(CHAT_SLOT) != null && this.inventory.getItem(CHAT_SLOT).getType() == Material.WRITABLE_BOOK) {
            player.closeInventory();
            String tail = " " + this.kind + (this.filter == null ? "" : " " + this.filter.id());
            player.performCommand((this.owner.equals(player.getUniqueId()) ? commandName + " chat" : "eco history " + this.ownerName) + tail);
        } else if (slot == KIND_SLOT) {
            int next = Math.floorMod(TxType.KINDS.indexOf(this.kind) + (right ? -1 : 1), TxType.KINDS.size());
            open(plugin, player, this.owner, this.ownerName, this.filter, 0, this.adminBack, TxType.KINDS.get(next));
        } else if (slot == 53 && this.inventory.getItem(53) != null && this.inventory.getItem(53).getType() == Material.ARROW) {
            open(plugin, player, this.owner, this.ownerName, this.filter, this.page + 1, this.adminBack, this.kind);
        } else if (slot == BACK_SLOT && this.adminBack && player.hasPermission("ibeconomy.admin")) {
            AdminMenu.openPlayer(plugin, player, this.owner, this.ownerName);
        } else if (slot == BACK_SLOT && !this.adminBack && this.inventory.getItem(BACK_SLOT) != null) {
            com.igrobar.ibeconomy.extra.MainMenu.goHome(plugin, player);
        }
    }
}

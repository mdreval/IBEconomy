package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.EconomyResult;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.gui.MenuHolder;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

/**
 * Меню админа: список игроков онлайн → балансы игрока. ЛКМ — выдать шаг, ПКМ — снять шаг, с Shift — ×10.
 * Admin menu: online players → a player's balances. Left — give a step, right — take a step, Shift — ×10.
 */
public final class AdminMenu implements MenuHolder {
    /** Кнопка «Назад» в меню игрока. / The Back button in the player menu. */
    static final int BACK_SLOT = 18;
    private final List<UUID> players = new ArrayList<>();
    private final UUID target;
    private final String targetName;
    private final List<Currency> currencies = new ArrayList<>();
    private Inventory inventory;

    private AdminMenu(UUID target, String targetName) {
        this.target = target;
        this.targetName = targetName;
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    public static void openPlayers(IBEconomy plugin, Player admin) {
        plugin.tasks().player(admin, () -> {
            AdminMenu menu = new AdminMenu(null, null);
            menu.inventory = Bukkit.createInventory(menu, 54, plugin.lang().get(admin, "menu-admin-title"));
            int slot = 0;
            for (Player online : Bukkit.getOnlinePlayers()) {
                if (slot >= 54) {
                    break;
                }
                ItemStack head = new ItemStack(Material.PLAYER_HEAD);
                ItemMeta meta = head.getItemMeta();
                if (meta instanceof SkullMeta skull) {
                    skull.setOwningPlayer(online);
                }
                if (meta != null) {
                    meta.setDisplayName("§f" + online.getName());
                    head.setItemMeta(meta);
                }
                menu.inventory.setItem(slot++, head);
                menu.players.add(online.getUniqueId());
            }
            admin.openInventory(menu.inventory);
        });
    }

    public static void openPlayer(IBEconomy plugin, Player admin, UUID target, String targetName) {
        plugin.tasks().async(() -> {
            AdminMenu menu = new AdminMenu(target, targetName);
            List<ItemStack> items = new ArrayList<>();
            BigDecimal step = Money.parse(plugin.settings().adminMenuStep);
            for (Currency currency : plugin.service().currencyManager().all()) {
                BigDecimal balance = plugin.service().accounts().balance(target, currency, plugin.service().groupOf(target));
                Material icon = Material.matchMaterial(currency.icon());
                ItemStack item = new ItemStack(icon == null ? Material.GOLD_INGOT : icon);
                ItemMeta meta = item.getItemMeta();
                if (meta != null) {
                    meta.setDisplayName("§e" + currency.namePlural() + ": §f" + currency.format(balance));
                    List<String> lore = new ArrayList<>();
                    for (String line : plugin.lang().get(admin, "menu-admin-currency-lore", "%step%", currency.format(step == null ? BigDecimal.ONE : step),
                            "%step10%", currency.format((step == null ? BigDecimal.ONE : step).multiply(BigDecimal.TEN))).split("\n")) {
                        lore.add(line);
                    }
                    meta.setLore(lore);
                    item.setItemMeta(meta);
                }
                items.add(item);
                menu.currencies.add(currency);
            }
            plugin.tasks().player(admin, () -> {
                menu.inventory = Bukkit.createInventory(menu, 27, plugin.lang().get(admin, "menu-admin-player-title", "%player%", targetName));
                for (int i = 0; i < items.size() && i < BACK_SLOT; i++) {
                    menu.inventory.setItem(i, items.get(i));
                }
                ItemStack history = new ItemStack(Material.BOOK);
                ItemMeta meta = history.getItemMeta();
                if (meta != null) {
                    meta.setDisplayName(plugin.lang().get(admin, "menu-admin-history"));
                    history.setItemMeta(meta);
                }
                menu.inventory.setItem(22, history);
                // 1.1.4: назад к списку игроков / back to the player list
                ItemStack back = new ItemStack(Material.ARROW);
                ItemMeta backMeta = back.getItemMeta();
                if (backMeta != null) {
                    backMeta.setDisplayName(plugin.lang().get(admin, "menu-back"));
                    back.setItemMeta(backMeta);
                }
                menu.inventory.setItem(BACK_SLOT, back);
                admin.openInventory(menu.inventory);
            });
        });
    }

    @Override
    public void click(IBEconomy plugin, Player admin, int slot, boolean shift, boolean right) {
        if (!admin.hasPermission("ibeconomy.admin")) {
            admin.closeInventory();
            return;
        }
        if (this.target == null) {
            if (slot >= 0 && slot < this.players.size()) {
                UUID uuid = this.players.get(slot);
                Player online = Bukkit.getPlayer(uuid);
                openPlayer(plugin, admin, uuid, online == null ? uuid.toString() : online.getName());
            }
            return;
        }
        if (slot == BACK_SLOT) {
            openPlayers(plugin, admin);
            return;
        }
        if (slot == 22) {
            HistoryMenu.open(plugin, admin, this.target, this.targetName, null, 0, true);
            return;
        }
        if (slot < 0 || slot >= BACK_SLOT || slot >= this.currencies.size()) {
            return;
        }
        Currency currency = this.currencies.get(slot);
        BigDecimal step = Money.parse(plugin.settings().adminMenuStep);
        BigDecimal amount = (step == null ? BigDecimal.ONE : step).multiply(shift ? BigDecimal.TEN : BigDecimal.ONE);
        plugin.tasks().async(() -> {
            String group = plugin.service().groupOf(this.target);
            EconomyResult result = right
                    ? plugin.service().accounts().withdraw(this.target, currency, group, amount, TxType.ADMIN_TAKE, admin.getName(), null, "admin menu " + admin.getName())
                    : plugin.service().accounts().deposit(this.target, currency, group, amount, TxType.ADMIN_GIVE, admin.getName(), null, "admin menu " + admin.getName());
            if (result.success()) {
                plugin.audit(admin.getName() + (right ? " took " : " gave ") + amount.toPlainString() + " " + currency.id() + " " + this.targetName + " (menu)");
            }
            openPlayer(plugin, admin, this.target, this.targetName);
        });
    }
}

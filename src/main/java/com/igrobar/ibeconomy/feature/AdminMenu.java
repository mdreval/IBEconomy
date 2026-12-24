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
    /** 1.4.4: кнопка выбора карты для валют по картам. / 1.4.4: the map button for per-map currencies. */
    static final int MAP_SLOT = 26;
    /** 1.4.4: «Главное меню» в списке игроков (до 45 голов). / Main menu in the player list (up to 45 heads). */
    static final int HOME_SLOT = 45;
    private final List<UUID> players = new ArrayList<>();
    private final UUID target;
    private final String targetName;
    private final List<Currency> currencies = new ArrayList<>();
    /** Карта (группа миров), на которой меняются доллары. / The map (world group) where dollars are changed. */
    private String map;
    private List<String> maps = List.of();
    private Inventory inventory;

    private AdminMenu(UUID target, String targetName) {
        this.target = target;
        this.targetName = targetName;
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    /**
     * Карты, где можно выдавать и снимать валюту по картам: группы из world-groups, кроме no-income-maps (хаб).
     * default (миры без группы) не предлагается, пока есть хоть одна группа.
     * Maps where per-map money can be given and taken: world-groups groups except no-income-maps (the hub).
     * default (worlds without a group) is not offered while there is at least one group.
     */
    static List<String> moneyMaps(IBEconomy plugin) {
        Currency perMap = null;
        for (Currency currency : plugin.service().currencyManager().all()) {
            if (currency.perWorldGroup()) {
                perMap = currency;
                break;
            }
        }
        List<String> out = new ArrayList<>();
        if (perMap == null) {
            return out;
        }
        List<String> groups = new ArrayList<>(plugin.service().groups().asMap().keySet());
        groups.remove(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP);
        if (groups.isEmpty()) {
            groups.add(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP); // карты не разделены — один общий баланс / no maps — one balance
        }
        for (String group : groups) {
            if (!plugin.noIncome(perMap, group)) {
                out.add(group);
            }
        }
        return out;
    }

    public static void openPlayers(IBEconomy plugin, Player admin) {
        plugin.tasks().player(admin, () -> {
            AdminMenu menu = new AdminMenu(null, null);
            menu.inventory = Bukkit.createInventory(menu, 54, plugin.lang().get(admin, "menu-admin-title"));
            int slot = 0;
            for (Player online : Bukkit.getOnlinePlayers()) {
                if (slot >= HOME_SLOT) {
                    break;
                }
                ItemStack head = new ItemStack(Material.PLAYER_HEAD);
                ItemMeta meta = head.getItemMeta();
                if (meta instanceof SkullMeta skull) {
                    skull.setOwningPlayer(online);
                }
                if (meta != null) {
                    meta.setDisplayName("§f" + online.getName());
                    List<String> lore = new ArrayList<>(List.of(""));
                    lore.addAll(List.of(plugin.lang().get(admin, "mla-head").split("\n")));
                    lore.add("");
                    lore.add(plugin.lang().get(admin, "look-open"));
                    meta.setLore(lore);
                    head.setItemMeta(meta);
                }
                menu.inventory.setItem(slot++, head);
                menu.players.add(online.getUniqueId());
            }
            // 1.4.4: назад в главное меню (раздел админа) / back to the main menu (admin section)
            ItemStack home = com.igrobar.ibeconomy.extra.MainMenu.homeItem(plugin, admin);
            if (home != null) {
                menu.inventory.setItem(HOME_SLOT, home);
            }
            com.igrobar.ibeconomy.extra.Look.dress(menu.inventory, 0);
            admin.openInventory(menu.inventory);
        });
    }

    public static void openPlayer(IBEconomy plugin, Player admin, UUID target, String targetName) {
        openPlayer(plugin, admin, target, targetName, null);
    }

    /** map — выбранная карта; null — карта игрока (если в хабе — первая карта с заработком). / null — the player's map. */
    public static void openPlayer(IBEconomy plugin, Player admin, UUID target, String targetName, String map) {
        plugin.tasks().async(() -> {
            AdminMenu menu = new AdminMenu(target, targetName);
            String current = plugin.service().groupOf(target);
            menu.maps = moneyMaps(plugin);
            if (map != null && menu.maps.contains(map)) {
                menu.map = map;
            } else if (menu.maps.contains(current)) {
                menu.map = current;
            } else if (!menu.maps.isEmpty()) {
                menu.map = menu.maps.get(0); // игрок в хабе или в мире без группы — первая карта / in the hub or an ungrouped world — the first map
            } else {
                menu.map = null; // карт с деньгами нет — доллары не выдаются / no money maps — no dollars
            }
            String mapName = menu.map == null ? "-" : plugin.groupDisplayName(menu.map, admin);
            List<ItemStack> items = new ArrayList<>();
            BigDecimal step = Money.parse(plugin.settings().adminMenuStep);
            for (Currency currency : plugin.service().currencyManager().all()) {
                BigDecimal balance = plugin.service().accounts().balance(target, currency, menu.map == null ? current : menu.map);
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
                    if (currency.perWorldGroup() && menu.map != null && !com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP.equals(menu.map)) {
                        lore.add(plugin.lang().get(admin, "menu-admin-currency-map", "%map%", mapName));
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
                // 1.4.4: выбор карты — доллары выдаются на выбранную карту, не в хаб / map choice — dollars go to the chosen map, not the hub
                if (!menu.maps.isEmpty() && !(menu.maps.size() == 1 && com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP.equals(menu.maps.get(0)))) {
                    ItemStack mapItem = new ItemStack(Material.MAP);
                    ItemMeta mapMeta = mapItem.getItemMeta();
                    if (mapMeta != null) {
                        mapMeta.setDisplayName(plugin.lang().get(admin, "menu-admin-map", "%map%", mapName));
                        List<String> lore = new ArrayList<>();
                        List<String> names = new ArrayList<>();
                        for (String group : menu.maps) {
                            String name = plugin.groupDisplayName(group, admin);
                            names.add(group.equals(menu.map) ? "§a▶ " + name : "§7" + name);
                        }
                        lore.add(String.join("§8, ", names));
                        for (String line : plugin.lang().get(admin, "menu-admin-map-lore").split("\n")) {
                            lore.add(line);
                        }
                        mapMeta.setLore(lore);
                        mapItem.setItemMeta(mapMeta);
                    }
                    menu.inventory.setItem(MAP_SLOT, mapItem);
                }
                com.igrobar.ibeconomy.extra.Look.dress(menu.inventory, 0);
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
            if (slot == HOME_SLOT && this.inventory.getItem(HOME_SLOT) != null) {
                com.igrobar.ibeconomy.extra.MainMenu.goHome(plugin, admin);
                return;
            }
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
        if (slot == MAP_SLOT && !this.maps.isEmpty()) {
            int index = this.maps.indexOf(this.map);
            int next = right ? index - 1 : index + 1;
            next = ((next % this.maps.size()) + this.maps.size()) % this.maps.size();
            openPlayer(plugin, admin, this.target, this.targetName, this.maps.get(next));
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
        if (currency.perWorldGroup() && this.map == null) {
            plugin.noIncome(admin, currency, plugin.service().groupOf(this.target));
            return; // нет карты с деньгами / no map with money
        }
        plugin.tasks().async(() -> {
            String group = this.map == null ? plugin.service().groupOf(this.target) : this.map; // общая валюта: группа не важна / global: group ignored
            EconomyResult result = right
                    ? plugin.service().accounts().withdraw(this.target, currency, group, amount, TxType.ADMIN_TAKE, admin.getName(), null, "admin menu " + admin.getName())
                    : plugin.service().accounts().deposit(this.target, currency, group, amount, TxType.ADMIN_GIVE, admin.getName(), null, "admin menu " + admin.getName());
            if (result.success()) {
                plugin.audit(admin.getName() + (right ? " took " : " gave ") + amount.toPlainString() + " " + currency.id() + " " + this.targetName
                        + (currency.perWorldGroup() ? " on " + group : "") + " (menu)");
            }
            openPlayer(plugin, admin, this.target, this.targetName, this.map);
        });
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * 1.5.4: один вид подсказок во всех окнах: сайт, описание, «┃ Цена ›», «┃ Ваш баланс ›», «▸ Нажмите…».
 * 1.5.4: one tooltip look in every window: the site, a description, "┃ Price ›", "┃ Your balance ›", "▸ Click…".
 */
public final class Look {
    private final IBEconomy plugin;
    private final Player viewer;
    private final List<String> lines = new ArrayList<>();

    Look(IBEconomy plugin, Player viewer) {
        this.plugin = plugin;
        this.viewer = viewer;
        String site = site(plugin, "menus");
        if (!site.isEmpty()) {
            this.lines.add(Text.color("&7" + site));
        }
    }

    /** Адрес сайта; пусто — не задан или выключен в этом месте (site-show). / The site; empty — not set or off in this place. */
    static String site(IBEconomy plugin, String place) {
        String site = plugin.getConfig().getString("server-site", "");
        return site == null || site.isBlank() || place != null && !plugin.getConfig().getBoolean("site-show." + place, true) ? "" : site.trim();
    }

    /** Метка в описании: название предмета на языке игрока (см. {@link #named}). / A mark in a description: the item's name in the player's language. */
    static String mark(ItemStack item) {
        return "\u27e6" + item.getType().name() + "\u27e7" + (item.getAmount() > 1 ? " §7×" + item.getAmount() : "");
    }

    /** 1.6.2: зелье — по ключу игры, с действием: «Взрывное зелье силы» / a potion goes by the game's key, with its effect: "Splash Potion of Strength". */
    static String mark(ItemStack item, String potion) {
        return "\u27e6item.minecraft." + item.getType().getKey().getKey() + ".effect." + potion + "\u27e7";
    }

    private static String key(String mark) {
        return mark.indexOf('.') >= 0 ? mark : Material.valueOf(mark).getTranslationKey();
    }

    private static String plain(String mark) {
        String[] parts = mark.split("\\.");
        return parts.length < 5 ? CustomMenus.nice(Material.valueOf(mark)) : CustomMenus.nice(Material.valueOf(parts[2].toUpperCase(java.util.Locale.ROOT))) + " (" + parts[4].replace('_', ' ') + ")";
    }

    /** 1.5.4: метки предметов в описании → названия на языке игрока (Paper); на Spigot — английские. / Item marks → names in the player's language. */
    static ItemStack named(ItemStack item) {
        ItemMeta meta = item == null || !item.hasItemMeta() ? null : item.getItemMeta();
        List<String> lore = meta == null || !meta.hasLore() ? null : meta.getLore();
        if (lore == null || lore.stream().noneMatch(line -> line.indexOf('\u27e6') >= 0)) {
            return item;
        }
        ItemStack copy = item.clone();
        try {
            var legacy = net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection();
            List<net.kyori.adventure.text.Component> out = new ArrayList<>();
            for (String line : lore) {
                int from = line.indexOf('\u27e6');
                int to = line.indexOf('\u27e7');
                net.kyori.adventure.text.Component text = from < 0 || to < from ? legacy.deserialize(line) : net.kyori.adventure.text.Component.text().append(legacy.deserialize(line.substring(0, from)))
                        .append(net.kyori.adventure.text.Component.translatable(key(line.substring(from + 1, to))).color(net.kyori.adventure.text.format.NamedTextColor.WHITE))
                        .append(legacy.deserialize(line.substring(to + 1))).build();
                out.add(text.decorationIfAbsent(net.kyori.adventure.text.format.TextDecoration.ITALIC, net.kyori.adventure.text.format.TextDecoration.State.FALSE));
            }
            meta.lore(out);
        } catch (Throwable spigot) {
            meta.setLore(lore.stream().map(line -> {
                int from = line.indexOf('\u27e6');
                int to = line.indexOf('\u27e7');
                return from < 0 || to < from ? line : line.substring(0, from) + "§f" + plain(line.substring(from + 1, to)) + line.substring(to + 1);
            }).toList());
        }
        copy.setItemMeta(meta);
        return copy;
    }

    /** 1.5.4: сайт первой серой строкой в любом описании, если он задан и его там ещё нет. / The site as the first grey line of any description. */
    static ItemStack signed(ItemStack item) {
        ItemMeta bare = item == null || !item.hasItemMeta() ? null : item.getItemMeta();
        if (bare != null && bare.hasDisplayName() && (!bare.hasLore() || bare.getLore() == null || bare.getLore().isEmpty())) {
            // кнопка без описания: берём его по названию / a button without a description: take it by the name
            List<String> hint = Hints.of(org.bukkit.plugin.java.JavaPlugin.getPlugin(IBEconomy.class), bare.getDisplayName());
            if (!hint.isEmpty()) {
                item = item.clone();
                bare.setLore(hint);
                item.setItemMeta(bare);
            }
        }
        String site = site(org.bukkit.plugin.java.JavaPlugin.getPlugin(IBEconomy.class), "menus");
        ItemMeta meta = site.isEmpty() || item == null || !item.hasItemMeta() ? null : item.getItemMeta();
        List<String> lore = meta == null || !meta.hasLore() || meta.getLore() == null ? List.of() : meta.getLore();
        // стёкла рамки без названия не подписываем / nameless frame panes stay clean
        if (meta == null || lore.isEmpty() && (!meta.hasDisplayName() || Text.strip(meta.getDisplayName()).isBlank()) || lore.stream().anyMatch(line -> line.contains(site))) {
            return item;
        }
        List<String> next = new ArrayList<>();
        next.add(Text.color("&7" + site));
        if (!lore.isEmpty() && !lore.get(0).isEmpty()) {
            next.add("");
        }
        next.addAll(lore);
        ItemStack copy = item.clone();
        meta.setLore(next);
        copy.setItemMeta(meta);
        return copy;
    }

    /** 1.5.4: сайт на кнопках окна без класса Menu (банк, топ, история…). skip — ячейки с вещами игроков. / The site on the buttons of other windows; skip — players' items. */
    public static void dress(org.bukkit.inventory.Inventory inventory, int from) {
        for (int slot = from; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            ItemStack next = item == null ? null : signed(item);
            if (next != item) {
                inventory.setItem(slot, next);
            }
        }
    }

    /** Пустая строка, но не две подряд. / An empty line, never two in a row. */
    Look gap() {
        if (this.lines.isEmpty() || !this.lines.get(this.lines.size() - 1).isEmpty()) {
            this.lines.add("");
        }
        return this;
    }

    /** Текст из lang; \n — новая строка. / Text from lang; \n — a new line. */
    Look text(String key, Object... placeholders) {
        return this.raw(this.plugin.lang().get(this.viewer, key, placeholders));
    }

    Look raw(String text) {
        if (text != null && !text.isEmpty()) {
            for (String line : Text.color(text).split("\n", -1)) {
                this.lines.add(line);
            }
        }
        return this;
    }

    Look raw(List<String> text) {
        text.forEach(this::raw);
        return this;
    }

    /** «┃ Цена › 5 000$». / "┃ Price › $5,000". */
    Look price(String key, Currency currency, BigDecimal price) {
        return this.raw(this.plugin.lang().get(this.viewer, key, "%price%", currency.format(price)));
    }

    /** «┃ Ваш баланс ›»: зелёный — хватает, красный — нет. / "┃ Your balance ›": green — enough, red — not. */
    Look balance(Currency currency, String group, BigDecimal price) {
        BigDecimal have = this.plugin.service().accounts().balance(this.viewer.getUniqueId(), currency, currency.storageGroup(group));
        boolean enough = price == null || have.compareTo(price) >= 0;
        return this.raw(this.plugin.lang().get(this.viewer, "look-balance", "%color%", enough ? "&a" : "&c", "%balance%", currency.format(have)));
    }

    /** «▸ Нажмите, чтобы …». / "▸ Click to …". */
    Look click(String key, Object... placeholders) {
        return this.gap().text(key, placeholders);
    }

    List<String> lines() {
        while (!this.lines.isEmpty() && this.lines.get(this.lines.size() - 1).isEmpty()) {
            this.lines.remove(this.lines.size() - 1);
        }
        return this.lines;
    }

    /** Поставить описание на предмет; name = null — название на языке игрока. / Put it on an item; name = null — the client's own name. */
    ItemStack on(ItemStack item, String name) {
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            if (name != null) {
                meta.setDisplayName(Text.color(name));
            }
            meta.setLore(this.lines());
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            item.setItemMeta(meta);
        }
        return item;
    }

    ItemStack on(Material material, String name) {
        return this.on(new ItemStack(material), name);
    }

    // ------------------------------------------------------------------ shared

    /**
     * Название предмета своим цветом, но на языке игрока (Paper); на Spigot — цвет редкости.
     * The item's own name in a colour, still in the player's language (Paper); on Spigot — the rarity colour.
     */
    static void tint(ItemStack item, String color) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null || color == null || color.isBlank() || meta.hasDisplayName()) {
            return;
        }
        try {
            net.kyori.adventure.text.format.TextColor tone = color.startsWith("#") ? net.kyori.adventure.text.format.TextColor.fromHexString(color)
                    : net.kyori.adventure.text.format.NamedTextColor.NAMES.value(color.toLowerCase(java.util.Locale.ROOT));
            meta.displayName(net.kyori.adventure.text.Component.translatable(item.getType().getTranslationKey()).color(tone)
                    .decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
        } catch (Throwable old) {
            try {
                meta.setRarity(switch (color.toLowerCase(java.util.Locale.ROOT)) {
                    case "red", "dark_red", "light_purple" -> org.bukkit.inventory.ItemRarity.EPIC;
                    case "yellow", "gold" -> org.bukkit.inventory.ItemRarity.UNCOMMON;
                    case "green", "aqua" -> org.bukkit.inventory.ItemRarity.RARE;
                    default -> org.bukkit.inventory.ItemRarity.COMMON;
                });
            } catch (Throwable ignored) {
                // до 1.20.5 нет редкости / no rarity before 1.20.5
            }
        }
        item.setItemMeta(meta);
    }

    /**
     * Сообщение с %item% — название предмета на языке самого игрока. / A message with %item% — the item's name in the player's own language.
     */
    static void item(IBEconomy plugin, Player player, String key, ItemStack item, Object... placeholders) {
        ItemMeta meta = item.getItemMeta();
        if (meta != null && meta.hasDisplayName()) {
            plugin.lang().send(player, key, with(placeholders, meta.getDisplayName()));
            return;
        }
        try {
            String language = plugin.lang().languageOf(player);
            String text = Text.color(plugin.lang().raw(language, "prefix") + plugin.lang().raw(language, key, placeholders));
            int at = text.indexOf("%item%");
            if (at < 0) {
                player.sendMessage(text);
                return;
            }
            net.md_5.bungee.api.chat.TextComponent message = new net.md_5.bungee.api.chat.TextComponent();
            for (net.md_5.bungee.api.chat.BaseComponent part : net.md_5.bungee.api.chat.TextComponent.fromLegacyText(text.substring(0, at))) {
                message.addExtra(part);
            }
            net.md_5.bungee.api.chat.TranslatableComponent name = new net.md_5.bungee.api.chat.TranslatableComponent(item.getType().getTranslationKey());
            name.setColor(net.md_5.bungee.api.ChatColor.WHITE);
            message.addExtra(name);
            String tail = text.substring(at + 6);
            for (net.md_5.bungee.api.chat.BaseComponent part : net.md_5.bungee.api.chat.TextComponent.fromLegacyText(tail)) {
                message.addExtra(part);
            }
            player.spigot().sendMessage(message);
        } catch (Throwable old) {
            plugin.lang().send(player, key, with(placeholders, CustomMenus.nice(item.getType())));
        }
    }

    private static Object[] with(Object[] placeholders, String name) {
        Object[] all = java.util.Arrays.copyOf(placeholders, placeholders.length + 2);
        all[placeholders.length] = "%item%";
        all[placeholders.length + 1] = name;
        return all;
    }

    /** «Не хватает N. Пополнить: сайт» — сайт кликабельный. / "N short. Top up: site" — the site is clickable. */
    static void poor(IBEconomy plugin, Player player, Currency currency, BigDecimal price, String group) {
        BigDecimal have = plugin.service().accounts().balance(player.getUniqueId(), currency, currency.storageGroup(group));
        plugin.lang().send(player, "look-not-enough", "%missing%", currency.format(price.subtract(have).max(BigDecimal.ZERO)), "%price%", currency.format(price));
        String site = site(plugin, null);
        // пополнить можно только донатную валюту / only a donation currency can be topped up
        if (!site.isEmpty() && !currency.id().equals(plugin.service().currencyManager().primary().id())) {
            try {
                net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent();
                for (net.md_5.bungee.api.chat.BaseComponent part : net.md_5.bungee.api.chat.TextComponent.fromLegacyText(plugin.lang().get(player, "look-top-up", "%site%", site))) {
                    line.addExtra(part);
                }
                line.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.OPEN_URL, site.startsWith("http") ? site : "https://" + site));
                player.spigot().sendMessage(line);
            } catch (Throwable old) {
                plugin.lang().sendRaw(player, "look-top-up", "%site%", site);
            }
        }
    }

    /** «2 д 3 ч», «15 мин» на языке смотрящего, без нулей. / "2 d 3 h", "15 min" in the viewer's language, without zeros. */
    static String time(IBEconomy plugin, CommandSender viewer, long millis) {
        long minutes = Math.max(0, millis + 59_999L) / 60_000L;
        StringBuilder out = new StringBuilder();
        long[] parts = {minutes / 1440, minutes % 1440 / 60, minutes % 60};
        String[] keys = {"time-days", "time-hours", "time-minutes"};
        int shown = 0;
        for (int i = 0; i < 3 && shown < 2; i++) {
            if (parts[i] > 0) {
                out.append(out.length() == 0 ? "" : " ").append(plugin.lang().get(viewer, keys[i], "%n%", String.valueOf(parts[i])));
                shown++;
            }
        }
        return out.length() == 0 ? plugin.lang().get(viewer, "time-minutes", "%n%", "0") : out.toString();
    }

    static String text(IBEconomy plugin, CommandSender viewer, String raw) {
        String language = plugin.lang().languageOf(viewer);
        return Text.color(Traders.translate(raw == null ? "" : raw, key -> plugin.lang().raw(language, key)));
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;

/**
 * 1.5.4: товар магазина целиком: предмет с чарами, книга, зелье, спавнер с мобом, инструмент 3×3, уровни опыта или команды.
 * 1.5.4: a whole shop good: an item with enchantments, a book, a potion, a spawner with a mob, a 3×3 tool, XP levels or commands.
 */
final class Goods {
    /** Товар. / A good. item == null — выдаются уровни или команды / levels or commands are given. */
    record Good(String id, ItemStack item, Material icon, String name, String color, List<String> lore, int levels, List<String> commands,
                BigDecimal price, String currency, BigDecimal price2, String currency2, int slot, String permission, boolean glow) {
        /** Как выглядит в меню. / How it looks in a menu. */
        ItemStack look() {
            ItemStack look = this.item == null ? new ItemStack(this.icon) : this.item.clone();
            if (this.item != null && this.icon != this.item.getType()) {
                // спавнеры все на одно лицо: в меню — яйцо моба, название от самого товара / spawners all look alike: the menu shows the mob's egg
                look = new ItemStack(this.icon);
                look.setItemMeta(org.bukkit.Bukkit.getItemFactory().asMetaFor(this.item.getItemMeta(), this.icon));
            }
            Look.tint(look, this.color);
            return this.glow ? Menu.glow(look) : look;
        }
    }

    private Goods() {
    }

    /** null — такого предмета на этой версии нет, строка пропускается. / null — no such item on this version, the line is skipped. */
    static Good read(IBEconomy plugin, String id, ConfigurationSection section, String currency) {
        String type = section.getString("item", "");
        int levels = section.getInt("levels", 0);
        List<String> commands = section.getStringList("commands");
        boolean service = levels > 0 || !commands.isEmpty();
        ItemStack item = service && type.isBlank() ? null : item(plugin, section);
        if (item == null && !service) {
            return null;
        }
        Material egg = section.isSet("spawner") ? Menu.material(section.getString("spawner", "").toUpperCase(Locale.ROOT) + "_SPAWN_EGG", null) : null;
        Material icon = Menu.material(section.getString("icon"), egg != null ? egg : item != null ? item.getType() : levels > 0 ? Material.EXPERIENCE_BOTTLE : Material.PAPER);
        if (service) {
            item = null;
        }
        return new Good(id, item, icon, section.getString("name"), section.getString("color", ""), section.getStringList("lore"), levels, commands,
                money(section.getString("price")), section.getString("currency", currency), money(section.getString("price2")), section.getString("currency2", ""),
                section.getInt("slot", -1), section.getString("permission", ""), section.getBoolean("glow", false));
    }

    static BigDecimal money(String text) {
        BigDecimal value = text == null ? null : Money.parse(text);
        return value == null ? BigDecimal.ZERO : value;
    }

    /** Сколько таких вещей помещается в ячейку, с учётом своей величины стопки. / How many of these fit into a slot, an own stack size counts too. */
    static int room(ItemStack item) {
        int room = Math.max(1, item.getMaxStackSize());
        try {
            ItemMeta meta = item.getItemMeta();
            return meta != null && meta.hasMaxStackSize() ? Math.max(1, meta.getMaxStackSize()) : room;
        } catch (RuntimeException | LinkageError old) {
            return room;
        }
    }

    /** Предмет из строк item, amount, enchants, potion, effects, spawner, tool. / An item from item, amount, enchants, potion, effects, spawner, tool. */
    static ItemStack item(IBEconomy plugin, ConfigurationSection section) {
        if (section.isSet("vape")) {
            return plugin.extras().drinks().vape(section.getString("vape", ""), 0); // 1.6.0
        }
        String saved = section.getString("item", "");
        ItemStack whole = saved.startsWith("data:") ? Cases.safeItem(saved) : null; // 1.6.0: вещь целиком из редактора / a whole item from the editor
        Material material = whole != null ? whole.getType() : Material.matchMaterial(saved);
        if (material == null || !material.isItem() || material.isAir()) {
            return null;
        }
        if (section.isSet("tool")) {
            return plugin.extras().bigTools().create(material, section);
        }
        if (section.isSet("power")) { // 1.6.2: прокачанный блок / an upgraded block
            ItemStack block = plugin.extras().powerBlocks().create(section.getString("power", ""));
            if (block != null) {
                block.setAmount(Math.max(1, Math.min(block.getMaxStackSize(), section.getInt("amount", 1))));
            }
            return block;
        }
        if (section.isSet("spawner")) {
            EntityType mob = Spawners.type(section.getString("spawner"));
            return mob == null ? null : Spawners.create(plugin, mob, section.getInt("amount", 1));
        }
        ItemStack item = whole != null ? whole : new ItemStack(material);
        int stack = Math.min(99, section.getInt("max-stack", 0)); // 1.6.2: сколько таких в одной ячейке, до 99 / how many of them fit into one slot, up to 99
        if (stack > 0 && material.getMaxDurability() == 0 && item.getItemMeta() != null) {
            ItemMeta big = item.getItemMeta();
            try {
                big.setMaxStackSize(stack);
                item.setItemMeta(big);
            } catch (RuntimeException | LinkageError old) {
                // сервер так не умеет: обычная стопка / the server can't do that: a usual stack
            }
        }
        item.setAmount(Math.max(1, Math.min(room(item), section.getInt("amount", whole != null ? whole.getAmount() : 1))));
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        for (Map.Entry<Enchantment, Integer> entry : enchants(section.getStringList("enchants")).entrySet()) {
            if (meta instanceof EnchantmentStorageMeta book) {
                book.addStoredEnchant(entry.getKey(), entry.getValue(), true);
            } else {
                meta.addEnchant(entry.getKey(), entry.getValue(), true);
            }
        }
        if (meta instanceof PotionMeta potion) {
            String base = section.getString("potion", "");
            if (!base.isBlank()) {
                try {
                    potion.setBasePotionType(PotionType.valueOf(base.trim().toUpperCase(Locale.ROOT)));
                } catch (Throwable unknown) {
                    return null; // такого зелья нет на этой версии / no such potion on this version
                }
            }
            for (String line : section.getStringList("effects")) {
                PotionEffect effect = effect(line);
                if (effect != null) {
                    potion.addCustomEffect(effect, true);
                }
            }
            org.bukkit.Color color = CustomMenus.color(section.getString("potion-color", ""));
            if (color != null) {
                potion.setColor(color);
            }
        }
        if (section.getBoolean("unbreakable", false)) {
            meta.setUnbreakable(true);
        }
        List<String> powers = section.getStringList("attributes");
        if (!powers.isEmpty()) {
            Attributes.apply(plugin, material, meta, powers); // 1.6.2
        }
        if (section.getBoolean("shine", false)) {
            try {
                meta.setEnchantmentGlintOverride(true);
            } catch (RuntimeException | LinkageError old) {
                // без блеска / no glint
            }
        }
        String trim = section.getString("trim", "");
        if (meta instanceof org.bukkit.inventory.meta.ArmorMeta armour && !trim.isBlank()) { // "wayfinder:amethyst" — узор и материал / the pattern and the material
            String[] parts = trim.toLowerCase(Locale.ROOT).split(":");
            try {
                armour.setTrim(new org.bukkit.inventory.meta.trim.ArmorTrim(org.bukkit.Registry.TRIM_MATERIAL.get(NamespacedKey.minecraft(parts.length > 1 ? parts[1] : "amethyst")),
                        org.bukkit.Registry.TRIM_PATTERN.get(NamespacedKey.minecraft(parts[0]))));
            } catch (RuntimeException | LinkageError wrong) {
                plugin.getLogger().warning("server-shops.yml: trim: " + trim + "?");
            }
        }
        if (section.isSet("self-igniting")) {
            SpecialTnt.mark(plugin, meta, section.getInt("obsidian-chance", 0));
        }
        List<String> about = section.getStringList("item-lore");
        if (!about.isEmpty()) {
            List<String> lines = new ArrayList<>();
            about.forEach(line -> lines.addAll(List.of(Look.text(plugin, org.bukkit.Bukkit.getConsoleSender(), line).split("\n"))));
            meta.setLore(lines);
        }
        // имя на самом предмете — только если попросили / a name on the item itself — only when asked for
        String own = section.getString("item-name", "");
        if (!own.isBlank()) {
            meta.setDisplayName(Look.text(plugin, org.bukkit.Bukkit.getConsoleSender(), own));
        }
        item.setItemMeta(meta);
        return item;
    }

    /** "sharpness:5" или "sharpness 5"; неизвестные чары пропускаются. / Unknown enchantments are skipped. */
    static Map<Enchantment, Integer> enchants(List<String> lines) {
        Map<Enchantment, Integer> result = new java.util.LinkedHashMap<>();
        for (String line : lines) {
            String[] parts = line.trim().split("[:; ]+");
            Enchantment enchantment = CustomMenus.enchantment(parts[0]);
            if (enchantment != null) {
                result.put(enchantment, parts.length > 1 ? Math.max(1, (int) CustomMenus.number(parts[1], 1)) : 1);
            }
        }
        return result;
    }

    /** "speed:2:180" — эффект, уровень, секунды. / effect, level, seconds. */
    static PotionEffect effect(String line) {
        String[] parts = line.trim().split("[:; ]+");
        PotionEffectType type = PotionEffectType.getByKey(NamespacedKey.minecraft(parts[0].toLowerCase(Locale.ROOT)));
        if (type == null) {
            return null;
        }
        int level = parts.length > 1 ? Math.max(1, (int) CustomMenus.number(parts[1], 1)) : 1;
        int seconds = parts.length > 2 ? Math.max(1, (int) CustomMenus.number(parts[2], 60)) : 60;
        return new PotionEffect(type, seconds * 20, level - 1);
    }

    /** Отдать товар (поток игрока): место проверено заранее. / Hand the good over (the player's thread): the room was checked before. */
    static void give(IBEconomy plugin, org.bukkit.entity.Player player, ItemStack sample, int amount) {
        List<ItemStack> parts = new ArrayList<>();
        int max = Math.max(1, sample.getMaxStackSize());
        for (int left = amount; left > 0; left -= max) {
            ItemStack part = sample.clone();
            part.setAmount(Math.min(max, left));
            parts.add(part);
            plugin.extras().dupeWatch().explain(player.getUniqueId(), part);
        }
        for (ItemStack rest : player.getInventory().addItem(parts.toArray(new ItemStack[0])).values()) {
            player.getWorld().dropItemNaturally(player.getLocation(), rest);
        }
    }

    static void run(org.bukkit.entity.Player player, IBEconomy plugin, List<String> commands) {
        ConsoleLine.run(plugin, commands, player.getName(), player.getUniqueId());
    }
}

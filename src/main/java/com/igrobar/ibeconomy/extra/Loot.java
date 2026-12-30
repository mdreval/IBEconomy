package com.igrobar.ibeconomy.extra;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;

/**
 * 1.6.0: вещь с шансом в yml: "DIAMOND:5;50" — 5 алмазов с шансом 50%, "data:…;50" — вещь целиком (чары, название), без «;» — всегда.
 * 1.6.0: an item with a chance in yml: "DIAMOND:5;50" — 5 diamonds with a 50% chance, "data:…;50" — a whole item, without ";" — always.
 */
record Loot(ItemStack item, double chance) {
    static Loot read(Object raw) {
        if (raw instanceof ConfigurationSection section) {
            raw = section.getValues(false);
        }
        if (raw instanceof Map<?, ?> map) {
            Object amount = map.get("amount");
            ItemStack item = Cases.safeItem(map.get("item"));
            if (item != null && amount != null) {
                item.setAmount((int) Math.max(1, CustomMenus.number(String.valueOf(amount), 1)));
            }
            return new Loot(item, map.get("chance") == null ? 100 : CustomMenus.number(String.valueOf(map.get("chance")), 100));
        }
        String text = String.valueOf(raw).trim();
        int cut = text.lastIndexOf(';');
        double chance = cut < 0 ? 100 : CustomMenus.number(text.substring(cut + 1).replace("%", "").trim(), 100);
        return new Loot(Cases.safeItem(cut < 0 ? text : text.substring(0, cut).trim()), chance);
    }

    /** Вещь одной строкой: простая — словами, с чарами или названием — целиком. / An item as one line: a plain one in words, one with enchantments or a name — whole. */
    static String write(ItemStack stack) {
        ItemStack clean = DupeWatch.clean(stack.clone());
        return clean.hasItemMeta() ? "data:" + Signs.encode(clean) : clean.getType().name() + (clean.getAmount() > 1 ? ":" + clean.getAmount() : "");
    }

    Loot with(int amount, double chance) {
        ItemStack next = this.item.clone();
        next.setAmount(Math.max(1, Math.min(Math.max(1, next.getMaxStackSize()), amount)));
        return new Loot(next, chance);
    }

    Object text(boolean chance, boolean map) {
        if (map) {
            Map<String, Object> one = new LinkedHashMap<>();
            ItemStack single = this.item.clone();
            boolean plain = !single.hasItemMeta();
            one.put("item", plain ? single.getType().name() : write(single));
            one.put("amount", this.item.getAmount());
            return one;
        }
        return write(this.item) + (chance && this.chance < 100 ? ";" + YamlCards.neat(this.chance) : "");
    }

    /** Бросок: что выпало; пусто не бывает, если список не пуст. / A roll: what has dropped; never empty when the list isn't. */
    static List<ItemStack> roll(List<?> lines, int max) {
        return roll(lines, 1, max);
    }

    /** least — разных вещей не меньше: не хватило бросков — добираются самые частые. / least — at least so many different items: too few rolls — the likeliest are added. */
    static List<ItemStack> roll(List<?> lines, int least, int max) {
        List<Loot> all = new ArrayList<>();
        for (Object line : lines) {
            Loot loot = read(line);
            if (loot.item() != null) {
                all.add(loot);
            }
        }
        java.util.Collections.shuffle(all);
        List<ItemStack> out = new ArrayList<>();
        List<Loot> missed = new ArrayList<>();
        for (Loot loot : all) {
            if (out.size() < max && ThreadLocalRandom.current().nextDouble(100) < loot.chance()) {
                out.add(loot.item().clone());
            } else {
                missed.add(loot);
            }
        }
        missed.sort(java.util.Comparator.comparingDouble(Loot::chance).reversed());
        for (int i = 0; i < missed.size() && out.size() < Math.min(max, Math.max(1, least)); i++) {
            out.add(missed.get(i).item().clone());
        }
        return out;
    }
}

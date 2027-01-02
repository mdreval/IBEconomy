package com.igrobar.ibeconomy.extra;

import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.LivingEntity;

/** 1.6.0: атрибуты: в 1.21.1 они generic.max_health, с 1.21.3 — max_health. / Attributes: generic.max_health in 1.21.1, max_health since 1.21.3. */
final class Attributes {
    private Attributes() {
    }

    static AttributeInstance get(LivingEntity entity, String name) {
        try {
            for (String key : new String[] {name, "generic." + name}) {
                Attribute attribute = Registry.ATTRIBUTE.get(NamespacedKey.minecraft(key));
                if (attribute != null) {
                    return entity.getAttribute(attribute);
                }
            }
        } catch (RuntimeException | LinkageError exception) {
            // такого атрибута на этой версии нет / no such attribute on this version
        }
        return null;
    }

    /** Атрибут по названию: attack_damage, block_break_speed… / An attribute by its name. */
    static Attribute find(String name) {
        for (String key : new String[] {name, "generic." + name, "player." + name}) {
            Attribute attribute = Registry.ATTRIBUTE.get(NamespacedKey.minecraft(key));
            if (attribute != null) {
                return attribute;
            }
        }
        return null;
    }

    /**
     * 1.6.2: свойства вещи: "offhand attack_damage +30%", "offhand max_health -4". Своя защита брони остаётся. / An item's properties; the armour's own protection stays.
     */
    static void apply(org.bukkit.plugin.Plugin plugin, org.bukkit.Material material, org.bukkit.inventory.meta.ItemMeta meta, java.util.List<String> lines) {
        try {
            for (org.bukkit.inventory.EquipmentSlot slot : org.bukkit.inventory.EquipmentSlot.values()) {
                material.getDefaultAttributeModifiers(slot).forEach((attribute, modifier) -> {
                    if (meta.getAttributeModifiers(attribute) == null || !meta.getAttributeModifiers(attribute).contains(modifier)) {
                        meta.addAttributeModifier(attribute, modifier);
                    }
                });
            }
        } catch (RuntimeException | LinkageError exception) {
            // у этой вещи своих свойств нет / this item has no own properties
        }
        int number = 0;
        for (String line : lines) {
            String[] parts = line.trim().toLowerCase(java.util.Locale.ROOT).split("\\s+");
            number++;
            try {
                org.bukkit.inventory.EquipmentSlotGroup place = parts.length == 3 ? org.bukkit.inventory.EquipmentSlotGroup.getByName(parts[0]) : null;
                Attribute attribute = place == null ? null : find(parts[1]);
                if (attribute == null) {
                    continue; // такого на этой версии нет / no such one on this version
                }
                boolean percent = parts[2].endsWith("%");
                double value = Double.parseDouble(parts[2].replace("%", "").replace("+", "").replace(',', '.'));
                meta.addAttributeModifier(attribute, new org.bukkit.attribute.AttributeModifier(new NamespacedKey(plugin, parts[0] + "_" + parts[1] + "_" + number), percent ? value / 100 : value,
                        percent ? org.bukkit.attribute.AttributeModifier.Operation.ADD_SCALAR : org.bukkit.attribute.AttributeModifier.Operation.ADD_NUMBER, place));
            } catch (RuntimeException | LinkageError exception) {
                plugin.getLogger().warning("server-shops.yml: attributes: \"" + line + "\": " + exception.getMessage());
            }
        }
    }

    static AttributeInstance maxHealth(LivingEntity entity) {
        return get(entity, "max_health");
    }

    static void set(LivingEntity entity, String name, double value) {
        AttributeInstance one = get(entity, name);
        if (one != null) {
            one.setBaseValue(value);
        }
    }
}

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

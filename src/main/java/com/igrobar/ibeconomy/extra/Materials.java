package com.igrobar.ibeconomy.extra;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Material;

/** Имена предметов для Tab и поиска. / Item names for Tab completion and search. */
final class Materials {
    private static List<String> names;

    private Materials() {
    }

    static synchronized List<String> names() {
        if (names == null) {
            List<String> list = new ArrayList<>();
            for (Material material : Material.values()) {
                if (!material.isLegacy() && material.isItem() && !material.isAir()) {
                    list.add(material.name().toLowerCase(Locale.ROOT));
                }
            }
            names = List.copyOf(list);
        }
        return names;
    }
}

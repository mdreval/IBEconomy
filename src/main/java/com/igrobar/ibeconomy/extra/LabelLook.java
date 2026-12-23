package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.util.Text;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.TextDisplay;

/**
 * 1.5.2: свой вид надписи у одного поставленного NPC, кейса или статуи: выключить, поднять, сдвинуть, увеличить, свой текст.
 * Хранится рядом с самим NPC (раздел holo), шаблоны и остальные надписи не меняются.
 * 1.5.2: the look of one placed NPC's, case's or statue's label: hide, lift, move, scale, own text. Kept next to the NPC itself
 * (the holo section); templates and other labels stay as they are.
 */
final class LabelLook {
    /** Что можно менять у простой надписи. / What a simple label can change. */
    static final List<String> KEYS = List.of("on", "off", "default", "height", "x", "z", "scale", "background", "width", "text");
    private static final List<String> SWITCH = List.of("on", "off", "default", "reset");

    private LabelLook() {
    }

    static Map<String, String> read(ConfigurationSection section) {
        Map<String, String> out = new LinkedHashMap<>();
        if (section != null) {
            for (String key : section.getKeys(false)) {
                out.put(key.toLowerCase(Locale.ROOT), String.valueOf(section.get(key)));
            }
        }
        return out;
    }

    static Map<String, String> forFile(Map<String, String> look) {
        return look.isEmpty() ? null : new LinkedHashMap<>(look);
    }

    /** true / false — у надписи свой выключатель, null — как у всех. / Own switch, null — as everywhere. */
    static Boolean shown(Map<String, String> look) {
        String value = look.get("show");
        return value == null ? null : value.equals("true");
    }

    /**
     * Поменять одну настройку. / Change one setting. null — готово / done, "" — не понято / not understood,
     * иначе — подсказка, какие значения бывают / otherwise the possible values.
     */
    static String change(Map<String, String> look, String key, String value) {
        String low = value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
        if (SWITCH.contains(key)) {
            switch (key) {
                case "on" -> look.put("show", "true");
                case "off" -> look.put("show", "false");
                default -> look.clear();
            }
            return null;
        }
        if (low.isEmpty()) {
            return hint(key);
        }
        if (low.equals("default")) {
            look.remove(key);
            return hint(key).isEmpty() ? "" : null;
        }
        switch (key) {
            case "height", "x", "z" -> {
                return number(look, key, low, -5, 10);
            }
            case "scale" -> {
                return number(look, key, low, 0.3, 5);
            }
            case "width" -> {
                return number(look, key, low, 50, 1000);
            }
            case "background" -> {
                if (!low.equals("none") && !low.matches("#[0-9a-f]{6}([0-9a-f]{2})?")) {
                    return hint(key);
                }
                look.put(key, low.equals("none") ? "none" : low.toUpperCase(Locale.ROOT));
                return null;
            }
            case "text" -> {
                look.put(key, value.trim());
                return null;
            }
            default -> {
                return "";
            }
        }
    }

    private static String number(Map<String, String> look, String key, String value, double min, double max) {
        try {
            double number = Double.parseDouble(value.replace(',', '.'));
            if (!(number >= min && number <= max)) {
                return hint(key);
            }
            look.put(key, java.math.BigDecimal.valueOf(number).stripTrailingZeros().toPlainString());
            return null;
        } catch (NumberFormatException exception) {
            return hint(key);
        }
    }

    static String hint(String key) {
        return switch (key) {
            case "height", "x", "z" -> "-5 … 10, default";
            case "scale" -> "0.3 … 5, default";
            case "width" -> "50 … 1000, default";
            case "background" -> "none, #AARRGGBB, default";
            case "text" -> "&aTEXT\\n&7TEXT, default";
            default -> "";
        };
    }

    static List<String> complete(String key) {
        return switch (key) {
            case "height" -> List.of("0", "0.3", "0.5", "1", "-0.3", "default");
            case "x", "z" -> List.of("0", "0.5", "-0.5", "default");
            case "scale" -> List.of("0.8", "1", "1.2", "1.5", "2", "default");
            case "width" -> List.of("150", "220", "320", "default");
            case "background" -> List.of("none", "#90101018", "#00000000", "default");
            case "text" -> List.of("<&atext\\n&7text>", "default");
            default -> List.of();
        };
    }

    static double number(Map<String, String> look, String key, double fallback) {
        try {
            return look.containsKey(key) ? Double.parseDouble(look.get(key)) : fallback;
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    /** height — выше или ниже обычного места, x и z — в сторону. / height — above or below the usual place, x and z — sideways. */
    static Location shift(Location at, Map<String, String> look) {
        return look.isEmpty() ? at : at.add(number(look, "x", 0), number(look, "height", 0), number(look, "z", 0));
    }

    static void apply(TextDisplay display, Map<String, String> look) {
        String background = look.get("background");
        if (background != null) {
            display.setBackgroundColor(Holograms.argb(background));
        }
        if (look.containsKey("width")) {
            display.setLineWidth((int) number(look, "width", 220));
        }
        if (look.containsKey("scale")) {
            DisplayUtil.transform(display, 0f, 0f, (float) number(look, "scale", 1));
        }
    }

    static List<String> lines(Map<String, String> look) {
        String text = look.get("text");
        return text == null || text.isBlank() ? List.of() : new ArrayList<>(List.of(text.split("\\\\n|\n")));
    }

    /** «height 0.5, scale 1.2» — для чата. / For chat. */
    static String describe(Map<String, String> look) {
        List<String> parts = new ArrayList<>();
        look.forEach((key, value) -> parts.add(key.equals("show") ? value.equals("true") ? "on" : "off" : key + " " + Text.strip(Text.color(value))));
        return parts.isEmpty() ? "default" : String.join(", ", parts);
    }
}

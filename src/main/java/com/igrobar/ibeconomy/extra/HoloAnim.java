package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.util.Text;
import java.awt.Color;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Анимации текста голограмм. В строке шаблона: {anim:вид[,опции]:текст}.
 * Text animations for holograms. In a template line: {anim:kind[,options]:text}.
 * <ul>
 * <li>shimmer,#c1,#c2 — блик цвета c2 бежит по тексту цвета c1 / a c2 glint runs over c1 text</li>
 * <li>gradient,#c1,#c2 — переливающийся градиент / a flowing gradient</li>
 * <li>wave,#c1,#c2 — цветная волна / a colour wave</li>
 * <li>rainbow — радуга / rainbow</li>
 * <li>cycle,#c1,#c2,#c3… — любые цвета бегут по кругу / any colours running in a circle</li>
 * <li>pulse,#c1,#c2 — весь текст плавно меняет цвет / the whole text fades between two colours</li>
 * <li>blink[,&amp;c] — мигает, гаснет до серого / blinks, fades to grey</li>
 * <li>type[,&amp;e] — печатная машинка / typewriter</li>
 * <li>scroll[,ширина,&amp;f] — бегущая строка / marquee</li>
 * </ul>
 * Опция bold — жирный шрифт. Без анимации (animation: false) показывается неподвижный вариант.
 * The bold option makes the text bold. With animation off a still version is shown.
 */
public final class HoloAnim {
    private static final Pattern ANIM = Pattern.compile("\\{anim:([a-z]+)((?:,[^:}]*)*):([^}]*)}");

    private HoloAnim() {
    }

    /** Есть ли в тексте анимация. / Whether the text has an animation. */
    public static boolean animated(String text) {
        return text != null && text.contains("{anim:");
    }

    /**
     * Подставить кадр всех анимаций строки. frame — номер кадра (растёт на 1 каждые animation-ticks), still — без движения.
     * Render one frame of every animation in the text. frame grows by 1 every animation-ticks; still — no motion.
     */
    public static String render(String text, long frame, boolean still) {
        if (!animated(text)) {
            return text;
        }
        Matcher matcher = ANIM.matcher(text);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            String kind = matcher.group(1).toLowerCase(Locale.ROOT);
            String[] options = matcher.group(2).isEmpty() ? new String[0] : matcher.group(2).substring(1).split(",");
            String inner = matcher.group(3);
            matcher.appendReplacement(out, Matcher.quoteReplacement(one(kind, options, inner, frame, still)));
        }
        matcher.appendTail(out);
        return out.toString();
    }

    private static String one(String kind, String[] options, String inner, long frame, boolean still) {
        boolean bold = false;
        String c1 = null;
        String c2 = null;
        String code = null;
        int width = 0;
        for (String option : options) {
            String value = option.trim();
            if (value.equalsIgnoreCase("bold")) {
                bold = true;
            } else if (value.startsWith("#") && value.length() == 7) {
                if (c1 == null) {
                    c1 = value;
                } else {
                    c2 = value;
                }
            } else if (value.startsWith("&")) {
                code = value;
            } else if (value.matches("\\d+")) {
                width = Integer.parseInt(value);
            }
        }
        String plain = Text.strip(Text.color(inner));
        if (kind.equals("cycle")) { // бегущий тег клана / a running clan tag
            String[] colors = java.util.Arrays.stream(options).map(String::trim).filter(option -> option.matches("#[0-9A-Fa-f]{6}")).toArray(String[]::new);
            return colors.length == 0 ? plain : ClanSystem.paint(plain, colors, still ? 0 : frame % 40 / 40.0);
        }
        String fmt = bold ? "&l" : "";
        return switch (kind) {
            case "shimmer" -> shimmer(plain, color(c1, "#FFD36E"), color(c2, "#FFFFFF"), frame, still, fmt);
            case "gradient" -> gradient(plain, color(c1, "#FFB800"), color(c2, "#FF4D6D"), still ? 0 : frame * 0.08, fmt);
            case "wave" -> wave(plain, color(c1, "#38BDF8"), color(c2, "#A78BFA"), still ? 0 : frame, fmt);
            case "rainbow" -> rainbow(plain, still ? 0 : frame, fmt);
            case "pulse" -> {
                double t = still ? 0 : (Math.sin(frame * 0.25) + 1) / 2;
                yield hex(mix(color(c1, "#FF5555"), color(c2, "#FFE066"), t)) + fmt + plain;
            }
            case "blink" -> {
                String prefix = (code == null ? "" : code) + fmt;
                // 1.5.6: гаснет до серого, а не до пробелов: пробел уже буквы, и фон голограммы прыгал то шире, то уже
                // 1.5.6: fades to grey, not to spaces: a space is narrower than a letter and the background kept jumping wider and narrower
                yield still || (frame / 6) % 2 == 0 ? prefix + inner : dim(prefix + inner);
            }
            case "type" -> {
                String prefix = (code == null ? "" : code) + fmt;
                if (still) {
                    yield prefix + plain;
                }
                int cycle = plain.length() + 25; // печатает, потом держит паузу / types, then holds
                int shown = (int) Math.min(plain.length(), frame % cycle);
                yield prefix + plain.substring(0, shown) + (shown < plain.length() ? "&7_" : "");
            }
            case "scroll" -> {
                String prefix = (code == null ? "" : code) + fmt;
                int size = width <= 0 ? 24 : width;
                if (plain.length() <= size) {
                    yield prefix + plain;
                }
                String loop = plain + "   •   ";
                int start = still ? 0 : (int) ((frame / 2) % loop.length());
                String doubled = loop + loop;
                yield prefix + doubled.substring(start, start + size);
            }
            default -> inner;
        };
    }

    /** Тот же текст тёмно-серым: цвета заменены, жирность и буквы прежние, поэтому ширина та же. / The same text in dark grey: same letters and bold, same width. */
    static String dim(String text) {
        return "&8" + text.replaceAll("(?i)&#[0-9a-f]{6}|§x(§[0-9a-f]){6}|[&§][0-9a-fr]", "&8");
    }

    private static Color color(String hex, String fallback) {
        try {
            return Color.decode(hex == null ? fallback : hex);
        } catch (NumberFormatException exception) {
            return Color.decode(fallback);
        }
    }

    static String hex(Color color) {
        return String.format(Locale.ROOT, "&#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
    }

    static Color mix(Color a, Color b, double t) {
        double k = Math.max(0, Math.min(1, t));
        return new Color((int) Math.round(a.getRed() + (b.getRed() - a.getRed()) * k),
                (int) Math.round(a.getGreen() + (b.getGreen() - a.getGreen()) * k),
                (int) Math.round(a.getBlue() + (b.getBlue() - a.getBlue()) * k));
    }

    private static String shimmer(String text, Color base, Color glint, long frame, boolean still, String fmt) {
        if (still) {
            return gradient(text, base, mix(base, glint, 0.5), 0, fmt);
        }
        int length = text.length();
        int span = length + 12; // блик уходит за край и возвращается / the glint leaves and comes back
        double position = (frame % span) - 4;
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char c = text.charAt(i);
            if (c == ' ') {
                out.append(' ');
                continue;
            }
            double distance = Math.abs(i - position);
            double t = distance >= 3 ? 0 : 1 - distance / 3;
            out.append(hex(mix(base, glint, t))).append(fmt).append(c);
        }
        return out.toString();
    }

    private static String gradient(String text, Color a, Color b, double phase, String fmt) {
        int length = Math.max(1, text.length());
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == ' ') {
                out.append(' ');
                continue;
            }
            double t = (Math.sin((double) i / length * Math.PI * 2 - phase) + 1) / 2;
            out.append(hex(mix(a, b, phase == 0 ? (double) i / length : t))).append(fmt).append(c);
        }
        return out.toString();
    }

    private static String wave(String text, Color a, Color b, long frame, String fmt) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == ' ') {
                out.append(' ');
                continue;
            }
            double t = (Math.sin(i * 0.6 - frame * 0.35) + 1) / 2;
            out.append(hex(mix(a, b, t))).append(fmt).append(c);
        }
        return out.toString();
    }

    private static String rainbow(String text, long frame, String fmt) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == ' ') {
                out.append(' ');
                continue;
            }
            float hue = (float) (((i * 0.06) + frame * 0.02) % 1.0);
            out.append(hex(Color.getHSBColor(hue, 0.75f, 1f))).append(fmt).append(c);
        }
        return out.toString();
    }
}

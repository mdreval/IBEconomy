package com.igrobar.ibeconomy.extra;

import java.util.ArrayList;
import java.util.List;

/**
 * Рамка голограммы: внутренние отступы, закреплённые ширина и высота фона. Текст переносится по словам сам,
 * фон не меняет размер, когда текст мигает или меняется.
 * A hologram box: inner padding, fixed background width and height. Text wraps by words by itself,
 * the background keeps its size when the text blinks or changes.
 *
 * @param width     ширина фона в пикселях, 0 — по тексту / background width in pixels, 0 — fits the text
 * @param rows      высота фона в строках, 0 — по тексту / background height in lines, 0 — fits the text
 * @param padding   отступ слева и справа в пикселях / left and right padding in pixels
 * @param top       пустых строк сверху, можно дробно (0.5) / empty lines on top, fractions work (0.5)
 * @param bottom    пустых строк снизу, можно дробно / empty lines at the bottom, fractions work
 */
record HoloBox(int width, int rows, int padding, double top, double bottom) {

    static final HoloBox NONE = new HoloBox(0, 0, 0, 0, 0);

    /** Целых пустых строк сверху / снизу и дробные остатки. / Whole empty lines on top / at the bottom and the fractions. */
    int topLines() {
        return (int) Math.floor(this.top + 1e-9);
    }

    int bottomLines() {
        return (int) Math.floor(this.bottom + 1e-9);
    }

    double topFraction() {
        return Math.max(0, this.top - this.topLines());
    }

    double bottomFraction() {
        return Math.max(0, this.bottom - this.bottomLines());
    }

    boolean active() {
        return this.width > 0 || this.rows > 0 || this.padding > 0 || this.top > 0 || this.bottom > 0;
    }

    /** Ширина для TextDisplay: с запасом, чтобы клиент сам не переносил строки. / Line width with room so the client never re-wraps. */
    int lineWidth(int wrap) {
        return Math.max(this.width, wrap + 2 * this.padding) + 64;
    }

    private record Glyph(char c, String codes, String state, int w) {
    }

    /**
     * Разложить готовый текст (с кодами §) по рамке. / Lay out a finished text (with § codes) into the box.
     *
     * @param text цветной текст, строки через \n / colored text, lines split by \n
     * @param wrap ширина переноса из настройки width / the wrap width from the width setting
     */
    String layout(String text, int wrap) {
        if (!this.active()) {
            return text;
        }
        int inner = Math.max(20, (this.width > 0 ? this.width : wrap) - 2 * Math.max(0, this.padding));
        List<List<Glyph>> lines = new ArrayList<>();
        for (String raw : text.split("\n", -1)) {
            lines.addAll(wrap(glyphs(raw), inner));
        }
        int widest = 0;
        for (List<Glyph> line : lines) {
            widest = Math.max(widest, width(line));
        }
        int target = this.width > 0 ? this.width : widest + 2 * Math.max(0, this.padding);
        List<String> out = new ArrayList<>();
        for (int i = 0; i < this.topLines(); i++) {
            out.add(spaces(target));
        }
        for (List<Glyph> line : lines) {
            out.add(pad(line, target));
        }
        for (int i = 0; i < this.bottomLines(); i++) {
            out.add(spaces(target));
        }
        while (this.rows > 0 && out.size() < this.rows) {
            out.add(spaces(target));
        }
        return String.join("\n", out);
    }

    /** Число строк после раскладки. / The line count after the layout. */
    static int count(String laid) {
        int lines = 1;
        for (int i = 0; i < laid.length(); i++) {
            if (laid.charAt(i) == '\n') {
                lines++;
            }
        }
        return lines;
    }

    /** Ширина самой широкой строки в пикселях. / The widest line in pixels. */
    static int widest(String laid) {
        int widest = 0;
        for (String raw : laid.split("\n", -1)) {
            widest = Math.max(widest, width(glyphs(raw)));
        }
        return widest;
    }

    private static List<Glyph> glyphs(String raw) {
        List<Glyph> out = new ArrayList<>();
        String color = "";
        StringBuilder formats = new StringBuilder();
        StringBuilder pending = new StringBuilder();
        boolean bold = false;
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (c == '§' && i + 1 < raw.length()) {
                char code = Character.toLowerCase(raw.charAt(i + 1));
                if (code == 'x' && i + 14 <= raw.length()) {
                    String hex = raw.substring(i, i + 14);
                    color = hex;
                    formats.setLength(0);
                    bold = false;
                    pending.append(hex);
                    i += hex.length() - 1;
                    continue;
                }
                String two = raw.substring(i, i + 2);
                if ("0123456789abcdef".indexOf(code) >= 0) {
                    color = two;
                    formats.setLength(0);
                    bold = false;
                } else if (code == 'r') {
                    color = "";
                    formats.setLength(0);
                    bold = false;
                } else if ("klmno".indexOf(code) >= 0) {
                    formats.append(two);
                    bold |= code == 'l';
                }
                pending.append(two);
                i++;
                continue;
            }
            out.add(new Glyph(c, pending.toString(), "§r" + color + formats, advance(c) + (bold ? 1 : 0)));
            pending.setLength(0);
        }
        return out;
    }

    private static List<List<Glyph>> wrap(List<Glyph> glyphs, int inner) {
        List<List<Glyph>> lines = new ArrayList<>();
        List<Glyph> line = new ArrayList<>();
        int width = 0;
        int lastSpace = -1;
        for (Glyph glyph : glyphs) {
            if (width + glyph.w() > inner && !line.isEmpty()) {
                if (glyph.c() == ' ') {
                    lines.add(line);
                    line = new ArrayList<>();
                    width = 0;
                    lastSpace = -1;
                    continue;
                }
                if (lastSpace > 0) {
                    List<Glyph> rest = new ArrayList<>(line.subList(lastSpace + 1, line.size()));
                    lines.add(new ArrayList<>(line.subList(0, lastSpace)));
                    line = rest;
                } else {
                    lines.add(line);
                    line = new ArrayList<>();
                }
                width = width(line);
                lastSpace = -1;
            }
            if (glyph.c() == ' ') {
                lastSpace = line.size();
            }
            line.add(glyph);
            width += glyph.w();
        }
        lines.add(line);
        return lines;
    }

    private static String pad(List<Glyph> line, int target) {
        int free = Math.max(0, target - width(line));
        int side = free / 2 / 4;
        StringBuilder out = new StringBuilder();
        if (side > 0) {
            out.append("§r").append(" ".repeat(side));
        }
        for (int i = 0; i < line.size(); i++) {
            Glyph glyph = line.get(i);
            out.append(i == 0 ? glyph.state() : glyph.codes()).append(glyph.c());
        }
        if (side > 0) {
            out.append("§r").append(" ".repeat(side));
        }
        return out.toString();
    }

    static String spaces(int target) {
        return "§r" + " ".repeat(Math.max(1, target / 4));
    }

    /** 1.5.6: полоса ровно такой ширины: жирный пробел на пиксель шире. / A strip of exactly this width: a bold space is a pixel wider. */
    static String strip(int target) {
        int bold = target % 4;
        int plain = (target - bold * 5) / 4;
        return plain < 1 ? spaces(target) : "§r" + " ".repeat(plain) + (bold == 0 ? "" : "§l" + " ".repeat(bold));
    }

    private static int width(List<Glyph> line) {
        int width = 0;
        for (Glyph glyph : line) {
            width += glyph.w();
        }
        return width;
    }

    /** Ширина символа шрифта Minecraft с промежутком, в пикселях. / A Minecraft font glyph advance in pixels. */
    static int advance(char c) {
        if (c >= 0x2E80) {
            return 9; // иероглифы / CJK
        }
        return switch (c) {
            case 'i', '!', '.', ',', ':', ';', '|', '\'' -> 2;
            case 'l', '`' -> 3;
            case 't', 'I', '[', ']', ' ' -> 4;
            case 'f', 'k', '<', '>', '"', '(', ')', '*', '{', '}' -> 5;
            case '@', '~' -> 7;
            default -> 6;
        };
    }
}

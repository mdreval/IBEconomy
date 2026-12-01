package com.igrobar.ibeconomy.feature;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.Function;

/**
 * Простые SVG-графики без JavaScript (страница работает при строгом CSP).
 * Simple SVG charts without JavaScript (the page works under a strict CSP).
 */
final class Charts {
    static final String GREEN = "#2e8b57";
    static final String RED = "#c0392b";
    static final String BLUE = "#2f6fb0";
    private static final int W = 900;
    private static final int H = 260;
    private static final int LEFT = 70;
    private static final int RIGHT = 16;
    private static final int TOP = 14;
    private static final int BOTTOM = 34;

    private Charts() {
    }

    private static double max(List<BigDecimal> values) {
        double max = 0;
        for (BigDecimal value : values) {
            max = Math.max(max, value == null ? 0 : value.doubleValue());
        }
        return max <= 0 ? 1 : max;
    }

    private static double min(List<BigDecimal> values) {
        double min = Double.MAX_VALUE;
        for (BigDecimal value : values) {
            min = Math.min(min, value == null ? 0 : value.doubleValue());
        }
        return min == Double.MAX_VALUE ? 0 : min;
    }

    private static String grid(double low, double high, Function<BigDecimal, String> format) {
        StringBuilder svg = new StringBuilder();
        for (int i = 0; i <= 4; i++) {
            double y = TOP + (H - TOP - BOTTOM) * (1 - i / 4.0);
            double value = low + (high - low) * i / 4.0;
            svg.append("<line x1='").append(LEFT).append("' x2='").append(W - RIGHT).append("' y1='").append(f(y)).append("' y2='").append(f(y))
                    .append("' stroke='#e6e2da'/><text x='").append(LEFT - 6).append("' y='").append(f(y + 4))
                    .append("' text-anchor='end' font-size='11' fill='#77716a'>").append(WebPanel.esc(format.apply(BigDecimal.valueOf(value)))).append("</text>");
        }
        return svg.toString();
    }

    private static String labels(List<String> labels) {
        StringBuilder svg = new StringBuilder();
        int count = labels.size();
        int step = Math.max(1, (int) Math.ceil(count / 10.0));
        double width = (W - LEFT - RIGHT) / (double) Math.max(1, count);
        for (int i = 0; i < count; i += step) {
            double x = LEFT + width * (i + 0.5);
            svg.append("<text x='").append(f(x)).append("' y='").append(H - 12).append("' text-anchor='middle' font-size='11' fill='#77716a'>")
                    .append(WebPanel.esc(labels.get(i))).append("</text>");
        }
        return svg.toString();
    }

    private static String open() {
        return "<svg viewBox='0 0 " + W + " " + H + "' width='100%' role='img' style='background:#fff;margin:8px 0'>";
    }

    /** Линия (например, сколько денег на сервере). / Line chart (e.g. money on the server). */
    static String line(List<String> labels, List<BigDecimal> values, Function<BigDecimal, String> format) {
        if (values.isEmpty()) {
            return "";
        }
        double low = min(values);
        double high = max(values);
        if (high - low < 1e-9) {
            low = Math.max(0, low - 1);
            high = high + 1;
        } else {
            low = Math.max(0, low - (high - low) * 0.1);
        }
        StringBuilder svg = new StringBuilder(open()).append(grid(low, high, format));
        double width = (W - LEFT - RIGHT) / (double) Math.max(1, values.size());
        StringBuilder points = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            double x = LEFT + width * (i + 0.5);
            double y = TOP + (H - TOP - BOTTOM) * (1 - (values.get(i).doubleValue() - low) / (high - low));
            points.append(f(x)).append(',').append(f(y)).append(' ');
            svg.append("<circle cx='").append(f(x)).append("' cy='").append(f(y)).append("' r='3' fill='").append(BLUE).append("'><title>")
                    .append(WebPanel.esc(labels.get(i) + ": " + format.apply(values.get(i)))).append("</title></circle>");
        }
        svg.append("<polyline fill='none' stroke='").append(BLUE).append("' stroke-width='2' points='").append(points.toString().trim()).append("'/>");
        return svg.append(labels(labels)).append("</svg>").toString();
    }

    /** Два столбца на интервал: пришло (зелёный) и ушло (красный). / Two bars per interval: in (green) and out (red). */
    static String bars(List<String> labels, List<BigDecimal> in, List<BigDecimal> out, Function<BigDecimal, String> format) {
        if (labels.isEmpty()) {
            return "";
        }
        double high = Math.max(max(in), max(out));
        StringBuilder svg = new StringBuilder(open()).append(grid(0, high, format));
        double width = (W - LEFT - RIGHT) / (double) labels.size();
        double bar = Math.max(1, width * 0.38);
        double base = H - BOTTOM;
        for (int i = 0; i < labels.size(); i++) {
            double x = LEFT + width * i + width * 0.1;
            double a = (H - TOP - BOTTOM) * in.get(i).doubleValue() / high;
            double b = (H - TOP - BOTTOM) * out.get(i).doubleValue() / high;
            svg.append("<rect x='").append(f(x)).append("' y='").append(f(base - a)).append("' width='").append(f(bar)).append("' height='").append(f(a))
                    .append("' fill='").append(GREEN).append("'><title>").append(WebPanel.esc(labels.get(i) + " +" + format.apply(in.get(i)))).append("</title></rect>");
            svg.append("<rect x='").append(f(x + bar)).append("' y='").append(f(base - b)).append("' width='").append(f(bar)).append("' height='").append(f(b))
                    .append("' fill='").append(RED).append("'><title>").append(WebPanel.esc(labels.get(i) + " -" + format.apply(out.get(i)))).append("</title></rect>");
        }
        return svg.append(labels(labels)).append("</svg>").toString();
    }

    /** Горизонтальные столбцы по видам операций. / Horizontal bars by operation type. */
    static String horizontal(List<String> names, List<BigDecimal> values, List<String> colors, Function<BigDecimal, String> format) {
        if (names.isEmpty()) {
            return "";
        }
        int row = 24;
        int height = names.size() * row + 10;
        double high = max(values);
        StringBuilder svg = new StringBuilder("<svg viewBox='0 0 " + W + " " + height + "' width='100%' role='img' style='background:#fff;margin:8px 0'>");
        int labelWidth = 230;
        for (int i = 0; i < names.size(); i++) {
            double y = 6 + i * row;
            double w = (W - labelWidth - 140) * values.get(i).doubleValue() / high;
            svg.append("<text x='").append(labelWidth - 8).append("' y='").append(f(y + 15)).append("' text-anchor='end' font-size='12' fill='#1f1d1a'>")
                    .append(WebPanel.esc(names.get(i))).append("</text><rect x='").append(labelWidth).append("' y='").append(f(y + 3)).append("' width='")
                    .append(f(Math.max(1, w))).append("' height='16' fill='").append(colors.get(i)).append("'/><text x='").append(f(labelWidth + w + 6))
                    .append("' y='").append(f(y + 15)).append("' font-size='12' fill='#77716a'>").append(WebPanel.esc(format.apply(values.get(i)))).append("</text>");
        }
        return svg.append("</svg>").toString();
    }

    private static String f(double value) {
        return String.format(java.util.Locale.ROOT, "%.1f", value);
    }
}

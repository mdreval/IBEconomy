package com.igrobar.ibeconomy.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/** Разбор и форматирование сумм. / Parsing and formatting of amounts. */
public final class Money {
    private static final String[] SUFFIXES = {"", "k", "m", "b", "t", "q"};
    private static String thousands = " ";
    private static String decimal = ".";

    private Money() {
    }

    public static void configure(String thousandsSeparator, String decimalSeparator) {
        thousands = thousandsSeparator == null ? "" : thousandsSeparator;
        decimal = decimalSeparator == null || decimalSeparator.isEmpty() ? "." : decimalSeparator;
    }

    /**
     * Разбирает ввод игрока: 100, 10.5, 10,5, 1.5k, 2m, 3b. Возвращает null, если ввод неверный.
     * Parses player input: 100, 10.5, 10,5, 1.5k, 2m, 3b. Returns null if the input is invalid.
     */
    public static BigDecimal parse(String input) {
        if (input == null) {
            return null;
        }
        String text = input.trim().toLowerCase(Locale.ROOT).replace(" ", "").replace("_", "");
        if (text.isEmpty()) {
            return null;
        }
        BigDecimal multiplier = BigDecimal.ONE;
        char last = text.charAt(text.length() - 1);
        for (int i = 1; i < SUFFIXES.length; i++) {
            if (SUFFIXES[i].charAt(0) == last) {
                multiplier = BigDecimal.TEN.pow(3 * i);
                text = text.substring(0, text.length() - 1);
                break;
            }
        }
        // 1,5 → 1.5; 1,000 (тысячи) тоже станет 1.000 = 1 — поэтому запятую считаем десятичной, только если она одна
        if (text.indexOf(',') >= 0) {
            if (text.indexOf('.') >= 0 || text.indexOf(',') != text.lastIndexOf(',')) {
                text = text.replace(",", "");
            } else {
                text = text.replace(',', '.');
            }
        }
        try {
            BigDecimal value = new BigDecimal(text).multiply(multiplier);
            return value.signum() < 0 ? null : value;
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    public static BigDecimal scale(BigDecimal value, int decimals) {
        return value.setScale(decimals, RoundingMode.DOWN);
    }

    /** 12345.6 → "12 345.60" (по настройкам разделителей). */
    public static String plain(BigDecimal value, int decimals) {
        BigDecimal scaled = value.setScale(decimals, RoundingMode.DOWN);
        String raw = scaled.abs().toPlainString();
        String integer = raw;
        String fraction = "";
        int dot = raw.indexOf('.');
        if (dot >= 0) {
            integer = raw.substring(0, dot);
            fraction = raw.substring(dot + 1);
        }
        StringBuilder grouped = new StringBuilder();
        for (int i = 0; i < integer.length(); i++) {
            if (i > 0 && (integer.length() - i) % 3 == 0) {
                grouped.append(thousands);
            }
            grouped.append(integer.charAt(i));
        }
        String sign = scaled.signum() < 0 ? "-" : "";
        return fraction.isEmpty() ? sign + grouped : sign + grouped + decimal + fraction;
    }

    /** 12500 → "12.5k", 3400000 → "3.4m". */
    public static String shortForm(BigDecimal value) {
        BigDecimal abs = value.abs();
        int index = 0;
        BigDecimal thousand = BigDecimal.valueOf(1000);
        while (abs.compareTo(thousand) >= 0 && index < SUFFIXES.length - 1) {
            abs = abs.divide(thousand, 4, RoundingMode.DOWN);
            index++;
        }
        BigDecimal shown = abs.setScale(abs.compareTo(BigDecimal.valueOf(100)) >= 0 || index == 0 ? 0 : 1, RoundingMode.DOWN)
                .stripTrailingZeros();
        String text = shown.toPlainString().replace(".", decimal);
        return (value.signum() < 0 ? "-" : "") + text + SUFFIXES[index];
    }
}

package com.igrobar.ibeconomy.extra;

import java.util.HashMap;
import java.util.Map;

/** 1.5.2: строка общих данных сети: «ключ=значение» построчно. / A shared network row: "key=value" lines. */
final class Fields {
    private final Map<String, String> values = new HashMap<>();

    static String write(Object... pairs) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            if (pairs[i + 1] != null) {
                out.append(pairs[i]).append('=').append(String.valueOf(pairs[i + 1]).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "")).append('\n');
            }
        }
        return out.toString();
    }

    static Fields read(String text) {
        Fields fields = new Fields();
        for (String line : text.split("\n")) {
            int eq = line.indexOf('=');
            if (eq > 0) {
                fields.values.put(line.substring(0, eq), unescape(line.substring(eq + 1)));
            }
        }
        return fields;
    }

    private static String unescape(String text) {
        if (text.indexOf('\\') < 0) {
            return text;
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '\\' && i + 1 < text.length()) {
                char next = text.charAt(++i);
                out.append(next == 'n' ? '\n' : next);
            } else {
                out.append(c);
            }
        }
        return out.toString();
    }

    java.util.Set<String> keys() {
        return this.values.keySet();
    }

    /** null — нет такого поля. / null — no such field. */
    String get(String key) {
        return this.values.get(key);
    }

    String get(String key, String fallback) {
        return this.values.getOrDefault(key, fallback);
    }

    long number(String key) {
        String value = this.values.get(key);
        return value == null || value.isBlank() ? 0 : Long.parseLong(value);
    }

    java.math.BigDecimal decimal(String key) {
        String value = this.values.get(key);
        return value == null || value.isBlank() ? java.math.BigDecimal.ZERO : new java.math.BigDecimal(value);
    }

    boolean flag(String key) {
        return "true".equals(this.values.get(key));
    }

    java.util.UUID uuid(String key) {
        String value = this.values.get(key);
        return value == null || value.isBlank() ? null : java.util.UUID.fromString(value);
    }
}

package com.igrobar.ibeconomy.extra;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * 1.5.4: ищет плохие слова в коротком тексте игрока (свой префикс, сообщение входа). Видит похожие буквы (a и а), цифры вместо букв,
 * точки и пробелы между буквами, повторы и русские слова латиницей.
 * 1.5.4: finds bad words in a player's short text (own prefix, join message). It sees look-alike letters, digits instead of letters, dots and
 * spaces between letters, repeats and Russian words written in Latin.
 */
final class WordFilter {
    /** Русское чтение похожих знаков. / How look-alike characters read in Russian. */
    private static final Map<Character, Character> TO_RU = table("aаbвcсeеhнkкmмoоpрtтxхyуuиnпrгiи0о3з4ч6б@а$с1и!и|и");
    /** Латинское чтение похожих знаков. / How look-alike characters read in Latin. */
    private static final Map<Character, Character> TO_EN = table("аaвbсcеeнhкkмmоoрpтtхxуyиuіiпn0o1i!i|i3e4a5s7t8b9g@a$s+tёe");
    private static final String[][] TRANSLIT = {{"shch", "щ"}, {"sch", "щ"}, {"yo", "е"}, {"zh", "ж"}, {"kh", "х"}, {"ts", "ц"}, {"ch", "ч"}, {"sh", "ш"}, {"yu", "ю"},
            {"ya", "я"}, {"ye", "е"}, {"iy", "ий"}, {"a", "а"}, {"b", "б"}, {"v", "в"}, {"g", "г"}, {"d", "д"}, {"e", "е"}, {"z", "з"}, {"i", "и"}, {"j", "й"}, {"y", "й"},
            {"k", "к"}, {"l", "л"}, {"m", "м"}, {"n", "н"}, {"o", "о"}, {"p", "п"}, {"r", "р"}, {"s", "с"}, {"t", "т"}, {"u", "у"}, {"f", "ф"}, {"h", "х"}, {"x", "х"},
            {"c", "ц"}, {"w", "в"}, {"q", "к"}, {"0", "о"}, {"3", "з"}, {"4", "ч"}, {"6", "б"}, {"1", "и"}, {"@", "а"}, {"$", "с"}, {"!", "и"}};

    private final List<String> words = new ArrayList<>();
    private final List<String> allowed = new ArrayList<>();

    WordFilter(List<String> words, List<String> allowed) {
        words.stream().filter(word -> word != null && !word.isBlank()).forEach(word -> this.words.add(word.trim().toLowerCase(Locale.ROOT).replace('ё', 'е')));
        allowed.stream().filter(word -> word != null && !word.isBlank()).forEach(word -> this.allowed.add(word.trim().toLowerCase(Locale.ROOT).replace('ё', 'е')));
    }

    private static Map<Character, Character> table(String pairs) {
        Map<Character, Character> map = new java.util.HashMap<>();
        for (int i = 0; i + 1 < pairs.length(); i += 2) {
            map.put(pairs.charAt(i), pairs.charAt(i + 1));
        }
        return map;
    }

    /** Найденное плохое слово или null. / The bad word found, or null. */
    String find(String text) {
        String lower = text.toLowerCase(Locale.ROOT).replace('ё', 'е');
        for (String word : this.allowed) {
            lower = lower.replace(word, " ");
        }
        List<String> forms = List.of(letters(swap(lower, TO_RU)), letters(swap(lower.replace('4', 'а'), TO_RU)), letters(swap(lower, TO_EN)), letters(translit(lower)), letters(lower));
        for (String word : this.words) {
            // «=слово» — только если это весь текст / "=word" — only when it is the whole text
            boolean whole = word.startsWith("=");
            String wanted = letters(whole ? word.substring(1) : word);
            if (wanted.isEmpty()) {
                continue;
            }
            for (String form : forms) {
                if (whole ? form.equals(wanted) || single(form).equals(single(wanted)) : form.contains(wanted) || single(form).contains(single(wanted)) && wanted.length() > 3) {
                    return whole ? word.substring(1) : word;
                }
            }
        }
        return null;
    }

    private static String swap(String text, Map<Character, Character> table) {
        StringBuilder out = new StringBuilder(text.length());
        for (char c : text.toCharArray()) {
            out.append(table.getOrDefault(c, c).charValue());
        }
        return out.toString();
    }

    private static String translit(String text) {
        StringBuilder out = new StringBuilder(text.length());
        int i = 0;
        next:
        while (i < text.length()) {
            for (String[] pair : TRANSLIT) {
                if (text.startsWith(pair[0], i)) {
                    out.append(pair[1]);
                    i += pair[0].length();
                    continue next;
                }
            }
            out.append(text.charAt(i++));
        }
        return out.toString();
    }

    private static String letters(String text) {
        StringBuilder out = new StringBuilder(text.length());
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                out.append(c);
            }
        }
        return out.toString();
    }

    /** «ппривет» → «привет». */
    private static String single(String text) {
        StringBuilder out = new StringBuilder(text.length());
        for (char c : text.toCharArray()) {
            if (out.length() == 0 || out.charAt(out.length() - 1) != c) {
                out.append(c);
            }
        }
        return out.toString();
    }
}

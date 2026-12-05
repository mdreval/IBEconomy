package com.igrobar.ibeconomy.util;

import java.util.ArrayList;
import java.util.List;

/**
 * Логотип IB Economy в консоли при запуске: рамка, название и сведения о сервере. Только ASCII — ровно в любой консоли.
 * The IB Economy logo in the console on startup: a frame, the name and server details. ASCII only — even in any console.
 */
public final class StartupBanner {
    static final String[] LOGO = {
            " ___  ___    ___                                  ",
            "|_ _|| _ )  | __| __  ___  _ _   ___  _ __   _  _ ",
            " | | | _ \\  | _| / _|/ _ \\| ' \\ / _ \\| '  \\ | || |",
            "|___||___/  |___|\\__|\\___/|_||_|\\___/|_|_|_| \\_, |",
            "                                             |__/ "};
    /** Столбцы «IB» в логотипе (золотые), дальше «Economy». / Columns of "IB" in the logo (gold), then "Economy". */
    static final int IB_WIDTH = 11;
    static final String FRAME = "§8";
    static final String LABEL = "§7";
    static final String VALUE = "§f";

    private StartupBanner() {
    }

    /** Одна строка сведений: подпись и значение. / One info row: a label and a value. */
    public record Row(String label, String value) {
    }

    /**
     * Строки баннера с цветовыми кодами §. rows — сведения под логотипом, footer — строка внизу (ссылка).
     * Banner lines with § colour codes. rows — details under the logo, footer — the bottom line (a link).
     */
    public static List<String> lines(List<Row> rows, String footer) {
        int labelWidth = 0;
        for (Row row : rows) {
            labelWidth = Math.max(labelWidth, row.label().length());
        }
        List<String> body = new ArrayList<>();
        for (String line : LOGO) {
            body.add("§6§l" + line.substring(0, IB_WIDTH) + "§r§e" + line.substring(IB_WIDTH));
        }
        body.add("");
        for (Row row : rows) {
            body.add(LABEL + pad(row.label(), labelWidth + 2) + VALUE + row.value());
        }
        if (footer != null && !footer.isEmpty()) {
            body.add("");
            body.add(LABEL + footer);
        }
        int width = 0;
        for (String line : body) {
            width = Math.max(width, visible(line));
        }
        String edge = FRAME + "+" + "-".repeat(width + 4) + "+";
        List<String> out = new ArrayList<>();
        out.add(edge);
        for (String line : body) {
            out.add(FRAME + "|  " + line + " ".repeat(width - visible(line)) + FRAME + "  |");
        }
        out.add(edge);
        return out;
    }

    /** Длина без цветовых кодов. / Length without colour codes. */
    static int visible(String text) {
        int length = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == '§' && i + 1 < text.length()) {
                i++;
            } else {
                length++;
            }
        }
        return length;
    }

    static String pad(String text, int width) {
        return text.length() >= width ? text : text + " ".repeat(width - text.length());
    }
}

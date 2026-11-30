package com.igrobar.ibeconomy.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

/** Отдельный класс: грузится только если на сервере есть Adventure (Paper). */
final class MiniBridge {
    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.builder()
            .character('§').hexColors().useUnusualXRepeatedCharacterHexFormat().build();
    private static final LegacyComponentSerializer AMPERSAND = LegacyComponentSerializer.legacyAmpersand();

    private MiniBridge() {
    }

    static String toLegacy(String text) {
        // & коды внутри MiniMessage сначала превращаем в теги, затем всё в § строку
        Component legacyPart = AMPERSAND.deserialize(text);
        String asMini = MiniMessage.miniMessage().serialize(legacyPart).replace("\\<", "<");
        return LEGACY.serialize(MiniMessage.miniMessage().deserialize(asMini));
    }
}

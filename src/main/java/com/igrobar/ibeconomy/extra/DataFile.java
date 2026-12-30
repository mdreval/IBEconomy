package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Запись файлов данных: в фоне, через временный файл, всегда последняя версия. При выключении дописывается всё.
 * Data file writing: in the background, through a temp file, always the latest version. Everything is flushed on shutdown.
 */
final class DataFile {
    private static final Map<File, String> PENDING = new ConcurrentHashMap<>();

    private DataFile() {
    }

    static void save(IBEconomy plugin, File file, String text) {
        PENDING.put(file, text);
        if (plugin.isEnabled()) {
            plugin.tasks().async(() -> write(plugin, file));
        } else {
            write(plugin, file);
        }
    }

    /** Текст файла вместе с тем, что ещё не дописано на диск. / The file's text, with what has not reached the disk yet. */
    static synchronized String read(File file) throws IOException {
        String waits = PENDING.get(file);
        return waits != null ? waits : Files.readString(file.toPath(), StandardCharsets.UTF_8);
    }

    /** Записать всё, что ждёт. / Write everything that waits. */
    static void flush(IBEconomy plugin) {
        for (File file : java.util.List.copyOf(PENDING.keySet())) {
            write(plugin, file);
        }
    }

    private static synchronized void write(IBEconomy plugin, File file) {
        String text = PENDING.remove(file);
        if (text == null) {
            return; // уже записана более новая версия / a newer version is already written
        }
        try {
            File temp = new File(file.getParentFile(), file.getName() + ".tmp");
            Files.writeString(temp.toPath(), text, StandardCharsets.UTF_8);
            try {
                Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException exception) {
                Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            plugin.getLogger().warning("Could not save " + file.getName() + ": " + exception.getMessage());
        }
    }
}

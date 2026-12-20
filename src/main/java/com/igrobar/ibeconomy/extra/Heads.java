package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

/**
 * Лица игроков 8×8 из скина, который у них на сервере (CMI, SkinsRestorer…) — работает и в оффлайн-режиме.
 * Запоминаются в heads.yml, чтобы публичный топ показывал лица и тех, кто сейчас не в сети.
 * Players' 8×8 faces from the skin they have on the server (CMI, SkinsRestorer…) — works in offline mode too.
 * Kept in heads.yml so the public top shows faces of offline players as well.
 */
public final class Heads implements Listener {

    static final int SIZE = 8;
    private static Heads instance;

    private final IBEconomy plugin;
    private final File file;
    private final Map<UUID, int[][]> faces = new ConcurrentHashMap<>();
    /** Ссылка на скин (для голов-статуй и голов в меню). / The skin URL (for statue heads and menu heads). */
    private final Map<UUID, String> skins = new ConcurrentHashMap<>();

    public Heads(IBEconomy plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "heads.yml");
        instance = this;
        plugin.tasks().async(this::load);
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            this.refresh(player, 20L);
        }
    }

    public static Heads get() {
        return instance;
    }

    /** Лицо из кэша или null. / Cached face or null. */
    public int[][] face(UUID uuid) {
        return uuid == null ? null : this.faces.get(uuid);
    }

    /** Ссылка на скин игрока или null. / The player's skin URL or null. */
    public String skin(UUID uuid) {
        return uuid == null ? null : this.skins.get(uuid);
    }

    /**
     * Голова игрока со скином: онлайн — из профиля, иначе — по запомненной ссылке. / A player head with the skin.
     */
    public static org.bukkit.inventory.ItemStack headItem(UUID uuid, String name) {
        org.bukkit.inventory.ItemStack item = new org.bukkit.inventory.ItemStack(org.bukkit.Material.PLAYER_HEAD);
        if (!(item.getItemMeta() instanceof org.bukkit.inventory.meta.SkullMeta meta)) {
            return item;
        }
        try {
            Player online = uuid == null ? null : org.bukkit.Bukkit.getPlayer(uuid);
            if (online != null) {
                meta.setOwnerProfile(online.getPlayerProfile());
            } else {
                org.bukkit.profile.PlayerProfile profile = org.bukkit.Bukkit.createPlayerProfile(
                        uuid == null ? UUID.nameUUIDFromBytes(("x" + name).getBytes()) : uuid, name == null || name.isBlank() ? "head" : name);
                String url = instance == null || uuid == null ? null : instance.skin(uuid);
                if (url != null) {
                    profile.getTextures().setSkin(new URL(url));
                }
                meta.setOwnerProfile(profile);
            }
        } catch (Throwable old) {
            if (uuid != null) {
                meta.setOwningPlayer(org.bukkit.Bukkit.getOfflinePlayer(uuid));
            }
        }
        item.setItemMeta(meta);
        return item;
    }

    /** Голова по текстуре base64 (как basehead- в DeluxeMenus). / A head from a base64 texture. */
    public static org.bukkit.inventory.ItemStack textureHead(String value) {
        org.bukkit.inventory.ItemStack item = new org.bukkit.inventory.ItemStack(org.bukkit.Material.PLAYER_HEAD);
        if (!(item.getItemMeta() instanceof org.bukkit.inventory.meta.SkullMeta meta) || value == null || value.isBlank()) {
            return item;
        }
        try {
            String url = value.trim();
            if (!url.startsWith("http")) {
                if (url.matches("[0-9a-fA-F]{40,}")) {
                    url = "http://textures.minecraft.net/texture/" + url;
                } else {
                    String json = new String(java.util.Base64.getDecoder().decode(url), java.nio.charset.StandardCharsets.UTF_8);
                    java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("\"url\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
                    if (!matcher.find()) {
                        return item;
                    }
                    url = matcher.group(1);
                }
            }
            org.bukkit.profile.PlayerProfile profile = org.bukkit.Bukkit.createPlayerProfile(UUID.nameUUIDFromBytes(url.getBytes()), "head");
            profile.getTextures().setSkin(new URL(url));
            meta.setOwnerProfile(profile);
            item.setItemMeta(meta);
        } catch (Throwable ignored) {
            // старое ядро или плохая текстура / old server or a bad texture
        }
        return item;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(PlayerJoinEvent event) {
        // Плагины скинов ставят скин чуть позже входа. / Skin plugins apply the skin a moment after joining.
        this.refresh(event.getPlayer(), 60L);
    }

    private void refresh(Player player, long delay) {
        this.plugin.tasks().playerLater(player, () -> {
            if (!player.isOnline()) {
                return;
            }
            URL skin;
            try {
                skin = player.getPlayerProfile().getTextures().getSkin();
            } catch (Throwable old) {
                return;
            }
            if (skin == null) {
                return;
            }
            UUID uuid = player.getUniqueId();
            this.plugin.tasks().async(() -> {
                try {
                    int[][] face = read(skin);
                    if (face != null) {
                        this.faces.put(uuid, face);
                        this.skins.put(uuid, skin.toString());
                        this.save();
                    }
                } catch (Exception | LinkageError exception) {
                    this.plugin.getLogger().fine("Could not read the skin of " + uuid + ": " + exception.getMessage());
                }
            });
        }, delay);
    }

    /** Лицо (с верхним слоем) по ссылке на скин. / The face (with the hat layer) from a skin URL. */
    public static int[][] read(URL skin) throws Exception {
        java.net.URLConnection connection = skin.openConnection();
        try {
            connection.setConnectTimeout(4000);
            connection.setReadTimeout(6000);
            connection.setRequestProperty("User-Agent", "IBEconomy");
            if (connection instanceof HttpURLConnection http && http.getResponseCode() != 200) {
                return null;
            }
            try (InputStream input = connection.getInputStream()) {
                BufferedImage image = ImageIO.read(input);
                if (image == null || image.getWidth() < 64) {
                    return null;
                }
                int unit = image.getWidth() / 64; // HD-скины / HD skins
                int[][] face = new int[SIZE][SIZE];
                for (int y = 0; y < SIZE; y++) {
                    for (int x = 0; x < SIZE; x++) {
                        int base = image.getRGB((8 + x) * unit, (8 + y) * unit);
                        int hat = image.getRGB((40 + x) * unit, (8 + y) * unit);
                        face[y][x] = ((hat >>> 24) > 0x40 ? hat : base) & 0xFFFFFF;
                    }
                }
                return face;
            }
        } finally {
            if (connection instanceof HttpURLConnection http) {
                http.disconnect();
            }
        }
    }

    /** PNG лица size×size (без размытия). / A size×size PNG of the face (sharp pixels). */
    public static byte[] png(int[][] face, int size) throws Exception {
        int scale = Math.max(1, size / SIZE);
        BufferedImage image = new BufferedImage(SIZE * scale, SIZE * scale, BufferedImage.TYPE_INT_RGB);
        for (int y = 0; y < SIZE * scale; y++) {
            for (int x = 0; x < SIZE * scale; x++) {
                image.setRGB(x, y, face[y / scale][x / scale]);
            }
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return out.toByteArray();
    }

    private void load() {
        if (!this.file.isFile()) {
            return;
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(this.file);
        for (String key : yaml.getKeys(false)) {
            try {
                String hex = yaml.isConfigurationSection(key) ? yaml.getString(key + ".face", "") : yaml.getString(key, "");
                String url = yaml.getString(key + ".skin", "");
                if (yaml.isConfigurationSection(key) && !url.isBlank()) {
                    this.skins.putIfAbsent(UUID.fromString(key), url);
                }
                if (hex.length() != SIZE * SIZE * 6) {
                    continue;
                }
                int[][] face = new int[SIZE][SIZE];
                for (int i = 0; i < SIZE * SIZE; i++) {
                    face[i / SIZE][i % SIZE] = Integer.parseInt(hex.substring(i * 6, i * 6 + 6), 16);
                }
                this.faces.putIfAbsent(UUID.fromString(key), face);
            } catch (RuntimeException ignored) {
                // битая строка — пропускаем / broken line — skip
            }
        }
    }

    private synchronized void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        for (Map.Entry<UUID, int[][]> entry : this.faces.entrySet()) {
            StringBuilder hex = new StringBuilder(SIZE * SIZE * 6);
            for (int[] row : entry.getValue()) {
                for (int color : row) {
                    hex.append(String.format("%06x", color & 0xFFFFFF));
                }
            }
            yaml.set(entry.getKey() + ".face", hex.toString());
            String url = this.skins.get(entry.getKey());
            if (url != null) {
                yaml.set(entry.getKey() + ".skin", url);
            }
        }
        try {
            yaml.save(this.file);
        } catch (Exception exception) {
            this.plugin.getLogger().fine("Could not save heads.yml: " + exception.getMessage());
        }
    }
}

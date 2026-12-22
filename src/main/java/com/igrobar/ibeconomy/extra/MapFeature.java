package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.List;
import org.bukkit.entity.Player;

/**
 * 1.5.1: функция «по картам»: у каждой карты своё, в хабе (disabled-maps) не работает, но из хаба можно открыть и посмотреть
 * выбранную карту (contracts:anarchy). / A per-map feature: every map has its own, nothing works in the hub (disabled-maps),
 * but a chosen map can be opened and viewed from the hub (contracts:anarchy).
 */
abstract class MapFeature extends Feature {
    protected final MapView views = new MapView(this.plugin, this::mapAllowed);

    protected MapFeature(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    boolean mapAllowed(String group) {
        List<String> off = this.config.isList("disabled-maps") ? this.list("disabled-maps") : List.of("hub", "lobby", "spawn");
        return this.realMap(group) && !this.onMap(off, group);
    }

    List<String> openMaps() {
        return this.realMaps().stream().filter(this::mapAllowed).toList();
    }

    protected abstract String label();

    /** Показать меню карты views.of(player). / Show the menu of the map views.of(player). */
    protected abstract void show(Player player, int page);

    /** Открыть: map — выбранная карта или null (карта игрока). / Open: map — a chosen map or null (the player's map). */
    void open(Player player, String map) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        if (map == null || map.isBlank()) {
            this.views.clear(player);
        } else if (!this.views.open(player, map)) {
            this.views.offer(player, this.openMaps(), this.label());
            return;
        }
        if (this.mapAllowed(this.views.of(player))) {
            this.show(player, 0);
        } else {
            this.views.offer(player, this.openMaps(), this.label());
        }
    }

    /** Карта для голограммы: просили подходящую — её, иначе (хаб) первую, где функция работает. / The map for a hologram. */
    String showMap(String group) {
        if (!this.enabled) {
            return null;
        }
        if (group != null && this.mapAllowed(group)) {
            return group;
        }
        List<String> maps = this.openMaps();
        return maps.isEmpty() ? null : maps.get(0);
    }

    /** Карта плейсхолдера: суффикс или карта игрока. / A placeholder's map: the suffix or the player's map. */
    protected String placeholderMap(org.bukkit.OfflinePlayer player, String suffix) {
        String group = MapPick.resolve(this.plugin, suffix);
        return group != null ? group : player == null ? null : this.plugin.service().groupOf(player.getUniqueId());
    }

    protected String text(Player player, String key, Object... placeholders) {
        return this.plugin.lang().get(player, key, placeholders);
    }

    protected List<String> lines(Player player, String key, Object... placeholders) {
        return List.of(this.text(player, key, placeholders).split("\n"));
    }

    /** Название из файла: {t:ключ} — на языке игрока. / A name from the file: {t:key} — in the player's language. */
    protected String localize(String text, org.bukkit.command.CommandSender viewer) {
        return this.plugin.extras().shop().localize(text, viewer);
    }

    // ------------------------------------------------------------------ long data

    private static final int PART = 240;

    /** Данные длиннее 255 знаков (столько вмещает MySQL): key, key#2, key#3… / Data longer than MySQL's 255 characters. */
    protected String longData(java.util.UUID uuid, String key) {
        String first = this.data(uuid, key);
        if (first == null || !first.startsWith("@")) {
            return first;
        }
        int bar = first.indexOf('|');
        int parts = (int) number(first.substring(1, Math.max(1, bar)), 1);
        StringBuilder out = new StringBuilder(first.substring(bar + 1));
        for (int i = 2; i <= parts; i++) {
            String part = this.data(uuid, key + "#" + i);
            out.append(part == null ? "" : part);
        }
        return out.toString();
    }

    protected void longData(java.util.UUID uuid, String key, String value) {
        List<String> parts = split(value);
        for (int i = parts.size(); i >= 1; i--) {
            this.data(uuid, i == 1 ? key : key + "#" + i, parts.get(i - 1));
        }
    }

    static List<String> split(String value) {
        List<String> parts = new java.util.ArrayList<>();
        if (value == null || value.length() <= PART) {
            parts.add(value);
            return parts;
        }
        for (int at = 0; at < value.length(); at += PART) {
            parts.add(value.substring(at, Math.min(value.length(), at + PART)));
        }
        parts.set(0, "@" + parts.size() + "|" + parts.get(0));
        return parts;
    }

    // ------------------------------------------------------------------ handing items in

    static int have(Player player, org.bukkit.inventory.ItemStack sample) {
        int total = 0;
        for (org.bukkit.inventory.ItemStack stack : player.getInventory().getStorageContents()) {
            if (same(sample, stack)) {
                total += stack.getAmount();
            }
        }
        return total;
    }

    static boolean same(org.bukkit.inventory.ItemStack sample, org.bukkit.inventory.ItemStack stack) {
        return stack != null && stack.getType() == sample.getType() && DupeWatch.clean(stack.clone()).isSimilar(sample);
    }

    /** Забрать до max предметов (в потоке игрока). Возвращает, сколько взято. / Take up to max items (on the player's thread). */
    static int take(Player player, org.bukkit.inventory.ItemStack sample, int max) {
        int rest = max;
        org.bukkit.inventory.ItemStack[] contents = player.getInventory().getStorageContents();
        for (int i = 0; i < contents.length && rest > 0; i++) {
            if (same(sample, contents[i])) {
                int part = Math.min(rest, contents[i].getAmount());
                rest -= part;
                if (part >= contents[i].getAmount()) {
                    contents[i] = null;
                } else {
                    contents[i].setAmount(contents[i].getAmount() - part);
                }
            }
        }
        player.getInventory().setStorageContents(contents);
        return max - rest;
    }

    /** Сдавать можно только на самой карте и не в креативе. / Hand in only on the map itself and not in creative mode. */
    protected boolean canHandIn(Player player, String group) {
        if (player.getGameMode() == org.bukkit.GameMode.CREATIVE || player.getGameMode() == org.bukkit.GameMode.SPECTATOR) {
            this.send(player, "sell-creative");
            return false;
        }
        if (this.blocked(player)) {
            return false;
        }
        if (!group.equalsIgnoreCase(this.group(player.getUniqueId()))) {
            this.send(player, "map-only-there", "%map%", this.plugin.groupDisplayName(group, player));
            return false;
        }
        return true;
    }
}

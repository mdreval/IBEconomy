package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/**
 * Защита от твинков: запоминает последние IP игроков; переводы, обмены и займы между аккаунтами с общего IP
 * помечаются (сообщение админам) или запрещаются. Реферальная система тоже использует эту проверку.
 * Alt protection: remembers players' last IPs; transfers, trades and loans between accounts with a shared IP
 * are flagged (a message to admins) or blocked. The referral system uses this check too.
 */
public final class AltGuard extends Feature {
    static final String KEY = "ips";

    public AltGuard(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "alt-protection";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    public void join(Player player) {
        InetSocketAddress address = player.getAddress();
        if (address == null || address.getAddress() == null) {
            return;
        }
        String ip = address.getAddress().getHostAddress();
        UUID uuid = player.getUniqueId();
        int keep = Math.max(1, this.config.getInt("remember-ips", 5));
        this.plugin.tasks().async(() -> this.data(uuid, KEY, remember(this.data(uuid, KEY), ip, keep)));
    }

    /** Новый IP в начало списка, без повторов, не больше keep. / New IP first, no repeats, at most keep. */
    static String remember(String stored, String ip, int keep) {
        Set<String> ips = new LinkedHashSet<>();
        ips.add(ip);
        ips.addAll(split(stored));
        List<String> list = new ArrayList<>(ips);
        return String.join(",", list.subList(0, Math.min(keep, list.size())));
    }

    static List<String> split(String stored) {
        List<String> ips = new ArrayList<>();
        if (stored != null) {
            for (String ip : stored.split(",")) {
                if (!ip.isBlank()) {
                    ips.add(ip.trim());
                }
            }
        }
        return ips;
    }

    /** Есть ли у двух списков общий IP. / Whether two lists share an IP. */
    static boolean shared(String first, String second) {
        List<String> a = split(first);
        for (String ip : split(second)) {
            if (a.contains(ip)) {
                return true;
            }
        }
        return false;
    }

    /** Были ли игроки с одного IP (работает и без этой функции — для рефералов). / Whether the players shared an IP. */
    public boolean sameIp(UUID first, UUID second) {
        return !first.equals(second) && shared(this.data(first, KEY), this.data(second, KEY));
    }

    /**
     * Можно ли отправить деньги/вещи этому игроку. false — запрещено (игроку уже сказано почему).
     * Вызывать в фоновом потоке. / Whether money or items may go to this player. Call off the main thread.
     */
    public boolean allow(Player sender, UUID target, String targetName, String action) {
        if (!this.enabled || sender.hasPermission("ibeconomy.alts.bypass") || !this.list("checks").contains(action) && !this.list("checks").isEmpty()) {
            return true;
        }
        if (!this.sameIp(sender.getUniqueId(), target)) {
            return true;
        }
        boolean block = "block".equalsIgnoreCase(this.config.getString("mode", "notify"));
        String text = this.plugin.lang().server("alt-alert", "%player%", sender.getName(), "%target%", targetName, "%action%", action,
                "%result%", this.plugin.lang().server(block ? "alt-result-blocked" : "alt-result-allowed"));
        this.plugin.getLogger().info(com.igrobar.ibeconomy.util.Text.strip(text));
        this.plugin.tasks().global(() -> {
            for (Player online : Bukkit.getOnlinePlayers()) {
                if (online.hasPermission("ibeconomy.protection.alerts")) {
                    this.send(online, "alt-alert", "%player%", sender.getName(), "%target%", targetName, "%action%", action,
                            "%result%", this.plugin.lang().get(online, block ? "alt-result-blocked" : "alt-result-allowed"));
                }
            }
        });
        this.plugin.audit("alt " + action + " " + sender.getName() + " -> " + targetName + (block ? " blocked" : " allowed"));
        if (block) {
            this.send(sender, "alt-blocked", "%player%", targetName);
            return false;
        }
        return true;
    }

    /** Проверки по умолчанию. / Default checks. */
    static List<String> defaultChecks() {
        return Arrays.asList("pay", "trade", "lend", "referral");
    }
}

package com.igrobar.ibeconomy.network;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.Settings;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/**
 * Сетевой режим (BungeeCord, Velocity, Waterfall): общий MySQL + сообщения между серверами.
 * Network mode (BungeeCord, Velocity, Waterfall): shared MySQL + messages between servers.
 *
 * Сообщения / messages:
 *   B  uuid key balance        — новый баланс / new balance
 *   R                          — перечитать всех / reload everyone
 *   N  uuid langKey k v k v…   — сообщение игроку, если он на этом сервере / a message for the player if they are here
 *   F  uuid 0|1                — заморозка защиты / protection freeze
 */
public final class NetworkSync {
    private static final char FIELD = '\t';
    private final IBEconomy plugin;
    private Messenger messenger;

    public NetworkSync(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** Запустить; false — сетевой режим не включён (причина в консоли). / Start; false — not enabled. */
    public boolean start() {
        Settings settings = this.plugin.settings();
        String origin = settings.networkServerName;
        if (origin == null || origin.isBlank()) {
            origin = "server-" + Integer.toHexString(Bukkit.getPort());
        }
        if ("redis".equalsIgnoreCase(settings.networkSync)) {
            this.messenger = new RedisMessenger(settings.redisHost, settings.redisPort, settings.redisUsername, settings.redisPassword,
                    settings.redisChannel, origin, this.plugin.getLogger());
        } else {
            this.messenger = new DatabaseMessenger(this.plugin.service().accounts().storage(), origin, settings.networkPollMillis,
                    this.plugin.getLogger());
        }
        try {
            this.messenger.start(this::receive, () -> this.plugin.service().accounts().reloadAll());
        } catch (Exception exception) {
            this.plugin.getLogger().severe(this.plugin.lang().server("log-network-failed", "%sync%", this.messenger.name(),
                    "%error%", String.valueOf(exception.getMessage())));
            this.messenger = null;
            return false;
        }
        this.plugin.service().accounts().setNetwork(this.messenger::publish);
        this.plugin.getLogger().info(this.plugin.lang().server("log-network-started", "%server%", origin, "%sync%", this.messenger.name()));
        return true;
    }

    public void stop() {
        if (this.messenger != null) {
            this.plugin.service().accounts().setNetwork(null);
            this.messenger.stop();
            this.messenger = null;
        }
    }

    public String syncName() {
        return this.messenger == null ? "-" : this.messenger.name();
    }

    private void receive(String message) {
        if (message.startsWith("N" + FIELD)) {
            String[] parts = message.split(String.valueOf(FIELD));
            if (parts.length < 3) {
                return;
            }
            Player player = Bukkit.getPlayer(UUID.fromString(parts[1]));
            if (player != null) {
                String[] placeholders = new String[parts.length - 3];
                System.arraycopy(parts, 3, placeholders, 0, placeholders.length);
                this.plugin.lang().send(player, parts[2], placeholders);
            }
            return;
        }
        if (message.startsWith("F" + FIELD)) {
            String[] parts = message.split(String.valueOf(FIELD));
            if (parts.length == 3 && this.plugin.guard() != null) {
                this.plugin.guard().applyRemote(UUID.fromString(parts[1]), "1".equals(parts[2]));
            }
            return;
        }
        this.plugin.service().accounts().applyRemote(message);
    }

    /**
     * Отправить игроку сообщение на том сервере, где он сейчас (если не на этом).
     * Send a message to the player on whichever server they are on (if not this one).
     */
    public void notify(UUID player, String langKey, String... placeholders) {
        if (this.messenger == null || Bukkit.getPlayer(player) != null) {
            return;
        }
        StringBuilder builder = new StringBuilder("N").append(FIELD).append(player).append(FIELD).append(langKey);
        for (String value : placeholders) {
            builder.append(FIELD).append(value.replace(FIELD, ' '));
        }
        this.messenger.publish(builder.toString());
    }

    public void freeze(UUID player, boolean frozen) {
        if (this.messenger != null) {
            this.messenger.publish("F" + FIELD + player + FIELD + (frozen ? "1" : "0"));
        }
    }
}

package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/** Уведомления в Discord через webhook (без DiscordSRV). / Discord notifications via webhook. */
public final class Discord {
    private final IBEconomy plugin;
    private HttpClient client;

    public Discord(IBEconomy plugin) {
        this.plugin = plugin;
    }

    public void send(String text) {
        var settings = this.plugin.settings();
        if (!settings.discordEnabled || settings.discordWebhook == null || !settings.discordWebhook.startsWith("https://")) {
            return;
        }
        this.plugin.tasks().async(() -> {
            try {
                if (this.client == null) {
                    this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
                }
                String body = "{\"username\":\"IB Economy\",\"content\":\"" + escape(text) + "\"}";
                HttpRequest request = HttpRequest.newBuilder(URI.create(settings.discordWebhook)).timeout(Duration.ofSeconds(10))
                        .header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(body)).build();
                HttpResponse<Void> response = this.client.send(request, HttpResponse.BodyHandlers.discarding());
                if (response.statusCode() >= 300) {
                    this.plugin.getLogger().warning("Discord webhook answered " + response.statusCode());
                }
            } catch (Exception exception) {
                this.plugin.getLogger().warning("Discord webhook failed: " + exception.getMessage());
            }
        });
    }

    static String escape(String text) {
        StringBuilder builder = new StringBuilder();
        for (char c : text.replaceAll("§[0-9a-fk-orx]", "").toCharArray()) {
            switch (c) {
                case '"' -> builder.append("\\\"");
                case '\\' -> builder.append("\\\\");
                case '\n' -> builder.append("\\n");
                case '\r' -> { }
                case '@' -> builder.append("@​");
                default -> builder.append(c < 0x20 ? ' ' : c);
            }
        }
        String result = builder.toString();
        return result.length() > 1900 ? result.substring(0, 1900) : result;
    }
}

package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;

/**
 * Проверка обновлений: при запуске и раз в interval-hours спрашивает последнюю версию (GitHub Releases или Spigot)
 * и пишет в консоль и админам при входе. Ничего не скачивает и не устанавливает.
 * Update check: on startup and every interval-hours asks for the latest version (GitHub Releases or Spigot)
 * and tells the console and admins on join. Nothing is downloaded or installed.
 */
public final class UpdateChecker extends Feature {
    static final String GITHUB_API = "https://api.github.com/repos/mdreval/IBEconomy/releases/latest";
    static final String GITHUB_PAGE = "https://github.com/mdreval/IBEconomy/releases/latest";
    private static final Pattern TAG = Pattern.compile("\"tag_name\"\\s*:\\s*\"v?([^\"]+)\"");

    private volatile String latest;
    private volatile long lastCheck;
    private volatile boolean scheduled;

    public UpdateChecker(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "update-check";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected void reloaded() {
        if (this.enabled && !this.scheduled) {
            this.scheduled = true;
            // через 10 секунд после запуска, чтобы не мешать загрузке / 10 s after startup so it doesn't slow loading
            this.plugin.tasks().globalLater(() -> this.plugin.tasks().async(this::check), 200L);
        }
    }

    @Override
    public void minute() {
        long interval = Math.max(1, this.config.getLong("interval-hours", 12)) * 3_600_000L;
        if (this.lastCheck > 0 && System.currentTimeMillis() - this.lastCheck >= interval) {
            this.check();
        }
    }

    /** Страница загрузки. / Download page. */
    String downloadUrl() {
        long id = this.config.getLong("spigot-resource-id", 141083);
        if (id > 0) {
            return "https://www.spigotmc.org/resources/" + id + "/updates";
        }
        return GITHUB_PAGE;
    }

    void check() {
        this.lastCheck = System.currentTimeMillis();
        try {
            String found = this.fetch();
            if (found == null || found.isBlank()) {
                return;
            }
            String current = this.plugin.getDescription().getVersion();
            boolean wasKnown = found.equals(this.latest);
            this.latest = found;
            if (newer(found, current) && !wasKnown) {
                this.plugin.getLogger().warning(com.igrobar.ibeconomy.util.Text.strip(this.plugin.lang().server("update-available",
                        "%latest%", found, "%current%", current, "%url%", this.downloadUrl())));
            }
        } catch (Exception exception) {
            this.plugin.getLogger().fine("Update check failed: " + exception.getMessage());
        }
    }

    private String fetch() throws Exception {
        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).followRedirects(HttpClient.Redirect.NORMAL).build();
        long id = this.config.getLong("spigot-resource-id", 141083);
        boolean spigot = id > 0 && !"github".equalsIgnoreCase(this.config.getString("source", "auto"));
        String url = spigot ? "https://api.spigotmc.org/legacy/update.php?resource=" + id : GITHUB_API;
        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(10))
                .header("User-Agent", "IBEconomy/" + this.plugin.getDescription().getVersion())
                .header("Accept", spigot ? "text/plain" : "application/vnd.github+json").GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            return null;
        }
        String body = response.body().trim();
        if (spigot) {
            return body.length() > 32 ? null : body.replaceFirst("^v", "");
        }
        Matcher matcher = TAG.matcher(body);
        return matcher.find() ? matcher.group(1) : null;
    }

    /** a новее b? 1.1.10 > 1.1.9, 1.2 > 1.1.5. / Is a newer than b? */
    static boolean newer(String a, String b) {
        String[] x = a.split("[.\\-+]");
        String[] y = b.split("[.\\-+]");
        for (int i = 0; i < Math.max(x.length, y.length); i++) {
            int p = i < x.length ? number(x[i]) : 0;
            int q = i < y.length ? number(y[i]) : 0;
            if (p != q) {
                return p > q;
            }
        }
        return false;
    }

    private static int number(String part) {
        String digits = part.replaceAll("\\D.*$", "");
        try {
            return digits.isEmpty() ? 0 : Integer.parseInt(digits);
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    @Override
    public void join(Player player) {
        String found = this.latest;
        if (found == null || !this.config.getBoolean("notify-admins", true) || !player.hasPermission("ibeconomy.update.notify")
                || !newer(found, this.plugin.getDescription().getVersion())) {
            return;
        }
        String url = this.downloadUrl();
        this.plugin.tasks().playerLater(player, () -> {
            if (!player.isOnline()) {
                return;
            }
            this.send(player, "update-available-player", "%latest%", found, "%current%", this.plugin.getDescription().getVersion());
            TextComponent link = new TextComponent(TextComponent.fromLegacyText(this.plugin.lang().get(player, "update-download")));
            link.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, url));
            player.spigot().sendMessage(link);
        }, 60L);
    }
}

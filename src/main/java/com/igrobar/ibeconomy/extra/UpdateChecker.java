package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.platform.Tasks;
import com.igrobar.ibeconomy.util.Text;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Проверка обновлений: при запуске и раз в interval-seconds спрашивает последнюю версию у Spigot,
 * а если Spigot не ответил — у GitHub Releases. Пишет в консоль и админам при входе. Ничего не скачивает.
 * Update check: on startup and every interval-seconds asks Spigot for the latest version,
 * and GitHub Releases when Spigot does not answer. Tells the console and admins on join. Nothing is downloaded.
 */
public final class UpdateChecker extends Feature {
    static final String GITHUB_API = "https://api.github.com/repos/mdreval/IBEconomy/releases/latest";
    static final String GITHUB_PAGE = "https://github.com/mdreval/IBEconomy/releases/latest";
    static final long DEFAULT_INTERVAL = 3600;
    static final long MIN_INTERVAL = 60;
    private static final Pattern TAG = Pattern.compile("\"tag_name\"\\s*:\\s*\"v?([^\"]+)\"");

    /** Ответ проверки. / Check result. */
    record Result(String version, String source, String url, String error) {
        boolean ok() {
            return this.version != null;
        }
    }

    /** Источник ответил не так, как нужно. / The source did not answer as expected. */
    static final class CheckFailed extends IOException {
        CheckFailed(String reason) {
            super(reason);
        }
    }

    private volatile String latest;
    private volatile String latestUrl;
    private volatile String lastError;
    private volatile boolean started;
    private Tasks.Handle timer;
    private long timerInterval;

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

    /** Проверка включена, даже если раздела нет в config.yml. / Enabled even without the section in config.yml. */
    @Override
    protected boolean enabledWithoutSection() {
        return true;
    }

    @Override
    protected synchronized void reloaded() {
        if (!this.enabled) {
            this.stopTimer();
            return;
        }
        long interval = this.intervalSeconds();
        if (this.timer != null && this.timerInterval == interval) {
            return;
        }
        this.stopTimer();
        // первая проверка через 10 секунд после запуска, после /ibe reload — через интервал
        // first check 10 s after startup, after /ibe reload — after the interval
        long delay = this.started ? interval * 20L : 200L;
        this.started = true;
        this.timerInterval = interval;
        this.timer = this.plugin.tasks().asyncTimer(this::check, delay, interval * 20L);
    }

    private void stopTimer() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer = null;
        }
    }

    /** Интервал в секундах (старое interval-hours тоже понимается). / Interval in seconds (old interval-hours is understood too). */
    long intervalSeconds() {
        long seconds;
        if (this.config.contains("interval-seconds")) {
            seconds = this.config.getLong("interval-seconds", DEFAULT_INTERVAL);
        } else if (this.config.contains("interval-hours")) {
            seconds = this.config.getLong("interval-hours", 1) * 3600L;
        } else {
            seconds = DEFAULT_INTERVAL;
        }
        return Math.max(MIN_INTERVAL, seconds);
    }

    /** Порядок источников по настройке source. / Source order by the source setting. */
    String[] sources() {
        String source = lower(this.config.getString("source", "auto"));
        long id = this.spigotId();
        if ("github".equals(source) || id <= 0) {
            return new String[] {"GitHub"};
        }
        if ("spigot".equals(source) || !this.config.getBoolean("github-fallback", true)) {
            return new String[] {"Spigot"};
        }
        return new String[] {"Spigot", "GitHub"};
    }

    long spigotId() {
        return this.config.getLong("spigot-resource-id", 141083);
    }

    String pageOf(String source) {
        return "Spigot".equals(source) ? "https://www.spigotmc.org/resources/" + this.spigotId() + "/updates" : GITHUB_PAGE;
    }

    /** Фоновая проверка по таймеру. / Background check by the timer. */
    void check() {
        Result result = this.lookup();
        if (!result.ok()) {
            return;
        }
        String current = this.plugin.getDescription().getVersion();
        boolean wasKnown = result.version().equals(this.latest);
        this.latest = result.version();
        this.latestUrl = result.url();
        if (newer(result.version(), current) && !wasKnown) {
            this.plugin.getLogger().warning(Text.strip(this.plugin.lang().server("update-available",
                    "%latest%", result.version(), "%current%", current, "%url%", result.url())));
        }
    }

    /**
     * Спрашивает источники по очереди. Ошибку пишет в консоль один раз, пока она не изменится.
     * Asks the sources in turn. An error goes to the console once until it changes.
     */
    synchronized Result lookup() {
        StringBuilder errors = new StringBuilder();
        for (String source : this.sources()) {
            try {
                String version = this.fetch(source);
                if (this.lastError != null) {
                    this.plugin.getLogger().info(Text.strip(this.plugin.lang().server("update-check-works", "%source%", source)));
                }
                this.lastError = null;
                return new Result(version, source, this.pageOf(source), null);
            } catch (Exception | LinkageError exception) {
                String reason = reason(exception);
                if (errors.length() > 0) {
                    errors.append("; ");
                }
                errors.append(source).append(": ").append(reason);
            }
        }
        String error = errors.toString();
        if (!error.equals(this.lastError)) {
            this.plugin.getLogger().warning(Text.strip(this.plugin.lang().server("update-check-failed", "%reason%", error)));
        }
        this.lastError = error;
        return new Result(null, null, null, error);
    }

    /** Понятная причина ошибки. / Readable error reason. */
    static String reason(Throwable exception) {
        if (exception instanceof CheckFailed) {
            return exception.getMessage();
        }
        if (exception instanceof SocketTimeoutException) {
            return "timeout";
        }
        if (exception instanceof UnknownHostException) {
            return "unknown host " + exception.getMessage();
        }
        String message = exception.getMessage();
        return exception.getClass().getSimpleName() + (message == null || message.isBlank() ? "" : " (" + message + ")");
    }

    private String fetch(String source) throws IOException {
        boolean spigot = "Spigot".equals(source);
        String url = spigot ? "https://api.spigotmc.org/legacy/update.php?resource=" + this.spigotId() : GITHUB_API;
        String body = get(url, spigot ? "text/plain" : "application/vnd.github+json",
                "IBEconomy/" + this.plugin.getDescription().getVersion());
        return parse(source, body);
    }

    /** Разбор ответа. / Parses the answer. */
    static String parse(String source, String body) throws CheckFailed {
        String text = body == null ? "" : body.trim();
        if ("Spigot".equals(source)) {
            if (text.isEmpty() || text.length() > 32 || text.contains("<") || text.contains("{")) {
                throw new CheckFailed("unexpected answer" + (text.isEmpty() ? " (empty)" : ""));
            }
            return text.replaceFirst("^[vV]", "");
        }
        Matcher matcher = TAG.matcher(text);
        if (!matcher.find()) {
            throw new CheckFailed("no releases found");
        }
        return matcher.group(1);
    }

    /** Простой GET через HttpURLConnection. / Plain GET via HttpURLConnection. */
    static String get(String url, String accept, String userAgent) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) URI.create(url).toURL().openConnection();
        try {
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(10000);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", userAgent);
            connection.setRequestProperty("Accept", accept);
            int code = connection.getResponseCode();
            if (code != 200) {
                throw new CheckFailed("HTTP " + code);
            }
            try (InputStream input = connection.getInputStream()) {
                return new String(input.readNBytes(256 * 1024), StandardCharsets.UTF_8);
            }
        } finally {
            connection.disconnect();
        }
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

    /**
     * /ibe update — проверить сейчас (работает и при enabled: false).
     * /ibe update — check right now (works with enabled: false too).
     */
    public void manual(CommandSender sender) {
        this.send(sender, "update-checking");
        this.plugin.tasks().async(() -> {
            Result result = this.lookup();
            String current = this.plugin.getDescription().getVersion();
            if (result.ok()) {
                this.latest = result.version();
                this.latestUrl = result.url();
            }
            Runnable reply = () -> {
                if (!result.ok()) {
                    this.send(sender, "update-check-failed-command", "%reason%", result.error());
                } else if (newer(result.version(), current)) {
                    this.send(sender, "update-available-player", "%latest%", result.version(), "%current%", current);
                    this.link(sender, result.url());
                } else {
                    this.send(sender, "update-latest", "%current%", current, "%source%", result.source());
                }
            };
            if (sender instanceof Player player) {
                this.plugin.tasks().player(player, () -> {
                    if (player.isOnline()) {
                        reply.run();
                    }
                });
            } else {
                this.plugin.tasks().global(reply);
            }
        });
    }

    private void link(CommandSender sender, String url) {
        if (sender instanceof Player player) {
            TextComponent link = new TextComponent(TextComponent.fromLegacyText(this.plugin.lang().get(player, "update-download")));
            link.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, url));
            player.spigot().sendMessage(link);
        } else {
            sender.sendMessage(url);
        }
    }

    @Override
    public void join(Player player) {
        String found = this.latest;
        String url = this.latestUrl;
        if (found == null || url == null || !this.config.getBoolean("notify-admins", true) || !player.hasPermission("ibeconomy.update.notify")
                || !newer(found, this.plugin.getDescription().getVersion())) {
            return;
        }
        this.plugin.tasks().playerLater(player, () -> {
            if (!player.isOnline()) {
                return;
            }
            this.send(player, "update-available-player", "%latest%", found, "%current%", this.plugin.getDescription().getVersion());
            this.link(player, url);
        }, 60L);
    }
}

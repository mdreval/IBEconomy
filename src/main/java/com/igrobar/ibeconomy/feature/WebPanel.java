package com.igrobar.ibeconomy.feature;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;

/**
 * Веб-панель только для чтения: сводка по валютам и картам, топ, поиск игрока с балансами и историей.
 * Вход по токену (файл plugins/IBEconomy/web-token.txt или web-panel.token в config.yml).
 *
 * Read-only web panel: totals per currency and map, the top, player lookup with balances and history.
 * Login with a token (plugins/IBEconomy/web-token.txt or web-panel.token in config.yml).
 */
public final class WebPanel {
    private static final long SESSION_MILLIS = 12 * 3_600_000L;
    private final IBEconomy plugin;
    private final Map<String, Long> sessions = new ConcurrentHashMap<>();
    private final Map<String, int[]> failures = new ConcurrentHashMap<>();
    private final Map<String, Long> blockedUntil = new ConcurrentHashMap<>();
    private HttpServer server;
    private ExecutorService executor;
    private String token;

    public WebPanel(IBEconomy plugin) {
        this.plugin = plugin;
    }

    public void start() {
        var settings = this.plugin.settings();
        this.token = settings.webToken == null || settings.webToken.isBlank() ? this.fileToken() : settings.webToken;
        try {
            this.server = HttpServer.create(new InetSocketAddress(settings.webBind, settings.webPort), 0);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Web panel could not start on " + settings.webBind + ":" + settings.webPort + " — " + exception.getMessage());
            return;
        }
        this.executor = Executors.newFixedThreadPool(2, runnable -> {
            Thread thread = new Thread(runnable, "IBEconomy-Web");
            thread.setDaemon(true);
            return thread;
        });
        this.server.setExecutor(this.executor);
        this.server.createContext("/", this::handle);
        this.server.start();
        this.plugin.getLogger().info("Web panel: http://" + settings.webBind + ":" + settings.webPort + "/ (token in web-token.txt)");
    }

    public void stop() {
        if (this.server != null) {
            this.server.stop(0);
            this.server = null;
        }
        if (this.executor != null) {
            this.executor.shutdownNow();
            this.executor = null;
        }
        this.sessions.clear();
    }

    private String fileToken() {
        File file = new File(this.plugin.getDataFolder(), "web-token.txt");
        try {
            if (file.isFile()) {
                String saved = Files.readString(file.toPath(), StandardCharsets.UTF_8).trim();
                if (saved.length() >= 16) {
                    return saved;
                }
            }
            byte[] bytes = new byte[24];
            new SecureRandom().nextBytes(bytes);
            String created = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
            Files.writeString(file.toPath(), created + System.lineSeparator(), StandardCharsets.UTF_8);
            return created;
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Could not read or write web-token.txt: " + exception.getMessage());
            return UUID.randomUUID().toString();
        }
    }

    // ------------------------------------------------------------------ http

    private void handle(HttpExchange exchange) throws IOException {
        try {
            String path = exchange.getRequestURI().getPath();
            String ip = exchange.getRemoteAddress().getAddress().getHostAddress();
            if (path.equals("/login")) {
                this.login(exchange, ip);
                return;
            }
            if (!this.authorized(exchange)) {
                this.redirect(exchange, "/login", null);
                return;
            }
            Map<String, String> query = parse(exchange.getRequestURI().getRawQuery());
            switch (path) {
                case "/" -> this.html(exchange, 200, this.page(this.t("web-summary"), this.summary()));
                case "/top" -> this.html(exchange, 200, this.page(this.t("web-top"), this.top(query.get("c"), query.get("g"))));
                case "/player" -> this.html(exchange, 200, this.page(this.t("web-player"), this.player(query.get("name"))));
                case "/stats" -> this.html(exchange, 200, this.page(this.t("web-stats"), this.stats()));
                case "/logout" -> {
                    String session = this.cookie(exchange);
                    if (session != null) {
                        this.sessions.remove(session);
                    }
                    this.redirect(exchange, "/login", "ibe_session=; Max-Age=0; Path=/; HttpOnly; SameSite=Strict");
                }
                default -> this.html(exchange, 404, this.page("404", "<p>Not found</p>"));
            }
        } catch (Exception exception) {
            this.html(exchange, 500, "<pre>" + esc(String.valueOf(exception.getMessage())) + "</pre>");
        } finally {
            exchange.close();
        }
    }

    private void login(HttpExchange exchange, String ip) throws IOException {
        if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            Long blocked = this.blockedUntil.get(ip);
            if (blocked != null && blocked > System.currentTimeMillis()) {
                this.html(exchange, 429, this.loginPage(this.t("web-blocked")));
                return;
            }
            String body;
            try (InputStream in = exchange.getRequestBody()) {
                body = new String(in.readNBytes(4096), StandardCharsets.UTF_8);
            }
            String given = parse(body).getOrDefault("token", "");
            if (MessageDigest.isEqual(given.trim().getBytes(StandardCharsets.UTF_8), this.token.getBytes(StandardCharsets.UTF_8))) {
                this.failures.remove(ip);
                byte[] bytes = new byte[24];
                new SecureRandom().nextBytes(bytes);
                String session = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
                this.sessions.put(session, System.currentTimeMillis() + SESSION_MILLIS);
                this.plugin.audit("Web panel login from " + ip);
                this.redirect(exchange, "/", "ibe_session=" + session + "; Path=/; HttpOnly; SameSite=Strict; Max-Age=" + SESSION_MILLIS / 1000);
                return;
            }
            int[] count = this.failures.computeIfAbsent(ip, key -> new int[1]);
            if (++count[0] >= 5) {
                count[0] = 0;
                this.blockedUntil.put(ip, System.currentTimeMillis() + 300_000L);
                this.plugin.getLogger().warning("Web panel: 5 wrong tokens from " + ip + ", blocked for 5 minutes");
            }
            this.html(exchange, 401, this.loginPage(this.t("web-wrong-token")));
            return;
        }
        this.html(exchange, 200, this.loginPage(""));
    }

    private boolean authorized(HttpExchange exchange) {
        String session = this.cookie(exchange);
        if (session == null) {
            return false;
        }
        Long until = this.sessions.get(session);
        if (until == null || until < System.currentTimeMillis()) {
            this.sessions.remove(session);
            return false;
        }
        return true;
    }

    private String cookie(HttpExchange exchange) {
        List<String> headers = exchange.getRequestHeaders().get("Cookie");
        if (headers == null) {
            return null;
        }
        for (String header : headers) {
            for (String part : header.split(";")) {
                String trimmed = part.trim();
                if (trimmed.startsWith("ibe_session=")) {
                    return trimmed.substring("ibe_session=".length());
                }
            }
        }
        return null;
    }

    private void redirect(HttpExchange exchange, String to, String cookie) throws IOException {
        exchange.getResponseHeaders().add("Location", to);
        if (cookie != null) {
            exchange.getResponseHeaders().add("Set-Cookie", cookie);
        }
        exchange.sendResponseHeaders(303, -1);
    }

    private void html(HttpExchange exchange, int status, String html) throws IOException {
        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
        exchange.getResponseHeaders().set("X-Frame-Options", "DENY");
        exchange.getResponseHeaders().set("Content-Security-Policy", "default-src 'none'; style-src 'unsafe-inline'; form-action 'self'");
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    static Map<String, String> parse(String raw) {
        Map<String, String> result = new HashMap<>();
        if (raw == null || raw.isEmpty()) {
            return result;
        }
        for (String pair : raw.split("&")) {
            int eq = pair.indexOf('=');
            if (eq > 0) {
                result.put(URLDecoder.decode(pair.substring(0, eq), StandardCharsets.UTF_8), URLDecoder.decode(pair.substring(eq + 1), StandardCharsets.UTF_8));
            }
        }
        return result;
    }

    static String esc(String text) {
        if (text == null) {
            return "";
        }
        StringBuilder builder = new StringBuilder(text.length());
        for (char c : text.replaceAll("§[0-9a-fk-orx]", "").toCharArray()) {
            switch (c) {
                case '<' -> builder.append("&lt;");
                case '>' -> builder.append("&gt;");
                case '&' -> builder.append("&amp;");
                case '"' -> builder.append("&quot;");
                case '\'' -> builder.append("&#39;");
                default -> builder.append(c);
            }
        }
        return builder.toString();
    }

    private static String url(String text) {
        return java.net.URLEncoder.encode(text, StandardCharsets.UTF_8);
    }

    private String t(String key) {
        return esc(this.plugin.lang().raw(this.plugin.settings().language, key).replaceAll("&[0-9a-fk-or]", ""));
    }

    // ------------------------------------------------------------------ pages

    private static final String STYLE = "body{font:15px/1.5 system-ui,sans-serif;margin:0;background:#f6f5f2;color:#1f1d1a}"
            + "header{background:#1f1d1a;color:#f6f5f2;padding:12px 24px;display:flex;gap:20px;align-items:center}"
            + "header a{color:#f2c14e;text-decoration:none}header b{color:#fff;margin-right:auto}"
            + "main{max-width:1000px;margin:24px auto;padding:0 16px}table{border-collapse:collapse;width:100%;background:#fff;margin:12px 0}"
            + "th,td{text-align:left;padding:6px 10px;border-bottom:1px solid #e6e2da}th{background:#efece6}td.n{text-align:right;font-variant-numeric:tabular-nums}"
            + "form{margin:12px 0}input{padding:6px 10px;font:inherit}button{padding:6px 14px;font:inherit;background:#1f1d1a;color:#fff;border:0;cursor:pointer}"
            + ".err{color:#b3261e}.muted{color:#77716a}";

    private String page(String title, String body) {
        return "<!DOCTYPE html><html><head><meta charset=utf-8><meta name=viewport content='width=device-width,initial-scale=1'><title>IB Economy — "
                + title + "</title><style>" + STYLE + "</style></head><body><header><b>IB Economy</b><a href='/'>" + this.t("web-summary")
                + "</a><a href='/player'>" + this.t("web-player") + "</a><a href='/stats'>" + this.t("web-stats") + "</a><a href='/logout'>" + this.t("web-logout") + "</a></header><main><h2>"
                + title + "</h2>" + body + "<p class=muted>" + this.t("web-read-only") + "</p></main></body></html>";
    }

    private String loginPage(String error) {
        return "<!DOCTYPE html><html><head><meta charset=utf-8><meta name=viewport content='width=device-width,initial-scale=1'><title>IB Economy</title><style>"
                + STYLE + "</style></head><body><main><h2>IB Economy</h2><form method=post action='/login'><input type=password name=token placeholder='token' autofocus> <button>"
                + this.t("web-login") + "</button></form>" + (error.isEmpty() ? "" : "<p class=err>" + error + "</p>")
                + "<p class=muted>" + this.t("web-token-hint") + "</p></main></body></html>";
    }

    /** Статистика экономики: деньги по дням, откуда пришли и куда ушли, казна. / Economy stats page. */
    private String stats() throws Exception {
        var extras = this.plugin.extras();
        if (extras == null || !extras.stats().enabled()) {
            return "<p class=muted>" + this.t("feature-disabled") + "</p>";
        }
        this.plugin.service().accounts().flush();
        StringBuilder html = new StringBuilder();
        List<Rows.Flow> flows = extras.stats().flows(7);
        for (Currency currency : this.plugin.service().currencyManager().all()) {
            html.append("<h3>").append(esc(currency.namePlural())).append("</h3><table><tr><th>").append(this.t("web-day")).append("</th><th>")
                    .append(this.t("web-total")).append("</th></tr>");
            List<Map.Entry<String, java.math.BigDecimal>> days = new java.util.ArrayList<>(extras.stats().daily(currency).entrySet());
            days.sort(Map.Entry.<String, java.math.BigDecimal>comparingByKey().reversed());
            for (Map.Entry<String, java.math.BigDecimal> day : days.subList(0, Math.min(14, days.size()))) {
                html.append("<tr><td>").append(esc(day.getKey())).append("</td><td class=n>").append(esc(currency.format(day.getValue()))).append("</td></tr>");
            }
            html.append("</table><table><tr><th>").append(this.t("web-flow")).append("</th><th>7d</th><th>#</th></tr>");
            for (Rows.Flow flow : flows) {
                if (flow.currency().equals(currency.id())) {
                    String type = this.plugin.lang().raw(this.plugin.lang().serverLanguage(), "tx-" + flow.type().toLowerCase(java.util.Locale.ROOT));
                    html.append("<tr><td>").append(esc(type)).append("</td><td class=n>").append(esc(currency.format(flow.sum())))
                            .append("</td><td class=n>").append(flow.count()).append("</td></tr>");
                }
            }
            html.append("</table>");
        }
        if (extras.treasury().enabled()) {
            html.append("<h3>").append(this.t("web-treasury")).append("</h3><table>");
            for (Map.Entry<String, java.math.BigDecimal> entry : extras.treasury().all().entrySet()) {
                String[] key = entry.getKey().split(":", 2);
                Currency currency = this.plugin.service().currencyManager().get(key[0]);
                String amount = currency == null ? entry.getValue().toPlainString() : currency.format(entry.getValue());
                html.append("<tr><td>").append(esc(currency == null ? key[0] : currency.namePlural())).append("</td><td>")
                        .append(esc(key.length > 1 ? this.plugin.groupDisplayName(key[1]) : "")).append("</td><td class=n>").append(esc(amount)).append("</td></tr>");
            }
            html.append("</table>");
        }
        return html.toString();
    }

    private List<String> groupsOf(Currency currency) throws Exception {
        if (!currency.perWorldGroup()) {
            return List.of(Currency.GLOBAL_GROUP);
        }
        return this.plugin.service().accounts().storage().groupsOf(currency.id());
    }

    private String summary() throws Exception {
        StringBuilder html = new StringBuilder("<table><tr><th>" + this.t("web-currency") + "</th><th>" + this.t("web-map") + "</th><th>"
                + this.t("web-total") + "</th><th>" + this.t("web-richest") + "</th></tr>");
        var top = this.plugin.top();
        for (Currency currency : this.plugin.service().currencyManager().all()) {
            for (String group : this.groupsOf(currency)) {
                List<Rows.Top> rows = top.top(currency, group);
                String richest = rows.isEmpty() ? "-" : esc(rows.get(0).name()) + " (" + esc(currency.format(rows.get(0).balance())) + ")";
                html.append("<tr><td>").append(esc(currency.namePlural())).append("</td><td><a href='/top?c=").append(url(currency.id())).append("&g=")
                        .append(url(group)).append("'>").append(esc(this.plugin.groupDisplayName(group))).append("</a></td><td class=n>")
                        .append(esc(currency.format(top.total(currency, group)))).append("</td><td>").append(richest).append("</td></tr>");
            }
        }
        html.append("</table><p class=muted>").append(this.t("web-online")).append(": ").append(org.bukkit.Bukkit.getOnlinePlayers().size())
                .append(" · ").append(this.t("web-frozen")).append(": ").append(this.plugin.guard() == null ? 0 : this.plugin.guard().frozen().size()).append("</p>");
        return html.toString();
    }

    private String top(String currencyId, String group) throws Exception {
        Currency currency = currencyId == null ? null : this.plugin.service().currencyManager().get(currencyId);
        if (currency == null || group == null) {
            return "<p class=err>?</p>";
        }
        StringBuilder html = new StringBuilder("<p>" + esc(currency.namePlural()) + " · " + esc(this.plugin.groupDisplayName(group)) + "</p><table><tr><th>#</th><th>"
                + this.t("web-player") + "</th><th>" + this.t("web-balance") + "</th></tr>");
        int place = 1;
        for (Rows.Top row : this.plugin.top().top(currency, group)) {
            html.append("<tr><td>").append(place++).append("</td><td><a href='/player?name=").append(url(String.valueOf(row.name()))).append("'>")
                    .append(esc(row.name())).append("</a></td><td class=n>").append(esc(currency.format(row.balance()))).append("</td></tr>");
        }
        return html.append("</table>").toString();
    }

    private String player(String name) throws Exception {
        StringBuilder html = new StringBuilder("<form method=get action='/player'><input name=name value='" + esc(name) + "' placeholder='nick'> <button>"
                + this.t("web-search") + "</button></form>");
        if (name == null || name.isBlank()) {
            return html.toString();
        }
        var target = this.plugin.service().find(name);
        if (target == null) {
            return html.append("<p class=err>").append(this.t("web-not-found")).append("</p>").toString();
        }
        var accounts = this.plugin.service().accounts();
        accounts.flush();
        Map<String, BigDecimal> balances = accounts.storage().loadBalances(target.uuid());
        html.append("<h3>").append(esc(target.name())).append(" <span class=muted>").append(target.uuid()).append("</span>");
        if (this.plugin.guard() != null && this.plugin.guard().isFrozen(target.uuid())) {
            html.append(" <span class=err>").append(this.t("web-frozen")).append("</span>");
        }
        html.append("</h3><table><tr><th>").append(this.t("web-currency")).append("</th><th>").append(this.t("web-map")).append("</th><th>")
                .append(this.t("web-balance")).append("</th></tr>");
        for (Map.Entry<String, BigDecimal> entry : balances.entrySet()) {
            String[] key = entry.getKey().split(":", 2);
            Currency currency = this.plugin.service().currencyManager().get(key[0]);
            String amount = currency == null ? entry.getValue().toPlainString() : currency.format(entry.getValue());
            html.append("<tr><td>").append(esc(currency == null ? key[0] : currency.namePlural())).append("</td><td>")
                    .append(esc(key.length > 1 ? this.plugin.groupDisplayName(key[1]) : "")).append("</td><td class=n>").append(esc(amount)).append("</td></tr>");
        }
        html.append("</table><h3>").append(this.t("web-history")).append("</h3><table><tr><th>").append(this.t("web-time")).append("</th><th>")
                .append(this.t("web-type")).append("</th><th>").append(this.t("web-amount")).append("</th><th>").append(this.t("web-balance"))
                .append("</th><th>").append(this.t("web-note")).append("</th></tr>");
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
        String language = this.plugin.settings().language;
        for (Rows.Transaction row : accounts.storage().history(target.uuid(), null, 100, 0)) {
            Currency currency = this.plugin.service().currencyManager().get(row.currency());
            html.append("<tr><td>").append(format.format(new Date(row.time()))).append("</td><td>")
                    .append(esc(this.plugin.lang().raw(language, "tx-" + row.type().toLowerCase(java.util.Locale.ROOT)))).append("</td><td class=n>")
                    .append(esc(currency == null ? row.amount().toPlainString() + " " + row.currency() : currency.format(row.amount()))).append("</td><td class=n>")
                    .append(esc(currency == null ? row.balance().toPlainString() : currency.format(row.balance()))).append("</td><td>")
                    .append(esc(row.reason())).append("</td></tr>");
        }
        return html.append("</table>").toString();
    }
}

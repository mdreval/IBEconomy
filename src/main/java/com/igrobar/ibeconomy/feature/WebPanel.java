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
 * Веб-панель; управление (1.5.1) выключено, пока его не включит админ: сводка по валютам и картам, топ, поиск игрока с балансами и историей.
 * Вход по токену (файл plugins/IBEconomy/web-token.txt или web-panel.token в config.yml).
 *
 * Web panel; managing (1.5.1) is off until the admin turns it on: totals per currency and map, the top, player lookup with balances and history.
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
                case "/stats" -> this.html(exchange, 200, this.page(this.t("web-stats"), this.stats(query.get("r"))));
                case "/manage" -> this.manage(exchange, query, ip);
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
            + "form{margin:12px 0}td form{margin:0}select{padding:6px 10px;font:inherit}input{padding:6px 10px;font:inherit}button{padding:6px 14px;font:inherit;background:#1f1d1a;color:#fff;border:0;cursor:pointer}"
            + ".err{color:#b3261e}.muted{color:#77716a}.tab{display:inline-block;padding:4px 12px;margin-right:4px;background:#efece6;color:#1f1d1a;text-decoration:none}"
            + "b.tab{background:#1f1d1a;color:#fff}h4{margin:18px 0 0;font-weight:600}.legend{font-weight:400;font-size:13px;color:#77716a;margin-left:12px}"
            + ".legend i{display:inline-block;width:10px;height:10px;margin:0 4px 0 10px}";

    private String page(String title, String body) {
        return "<!DOCTYPE html><html><head><meta charset=utf-8><meta name=viewport content='width=device-width,initial-scale=1'><title>IB Economy — "
                + title + "</title><style>" + STYLE + "</style></head><body><header><b>IB Economy</b><a href='/'>" + this.t("web-summary")
                + "</a><a href='/player'>" + this.t("web-player") + "</a><a href='/stats'>" + this.t("web-stats") + "</a>" + (this.managing() ? "<a href='/manage'>" + this.t("web-manage") + "</a>" : "") + "<a href='/logout'>" + this.t("web-logout") + "</a></header><main><h2>"
                + title + "</h2>" + body + "<p class=muted>" + this.t(this.managing() ? "web-manage-on" : "web-read-only") + "</p></main></body></html>";
    }

    // ------------------------------------------------------------------ 1.5.1: managing

    private com.igrobar.ibeconomy.extra.WebManage rights() {
        return this.plugin.extras() == null ? null : this.plugin.extras().webManage();
    }

    private boolean managing() {
        return this.rights() != null && this.rights().enabled();
    }

    /** Метка формы: чужой сайт не сможет отправить её за админа. / A form mark: another site can't submit it for the admin. */
    private String mark(HttpExchange exchange) {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256").digest((this.token + "|" + this.cookie(exchange)).getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
        } catch (java.security.NoSuchAlgorithmException exception) {
            throw new IllegalStateException(exception);
        }
    }

    private void manage(HttpExchange exchange, Map<String, String> query, String ip) throws Exception {
        if (!this.managing()) {
            this.html(exchange, 403, this.page(this.t("web-manage"), "<p class=err>" + this.t("web-manage-off") + "</p>"));
            return;
        }
        String mark = this.mark(exchange);
        String note = "";
        if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            String body;
            try (InputStream in = exchange.getRequestBody()) {
                body = new String(in.readNBytes(8192), StandardCharsets.UTF_8);
            }
            Map<String, String> form = parse(body);
            if (!MessageDigest.isEqual(mark.getBytes(StandardCharsets.UTF_8), form.getOrDefault("mark", "").getBytes(StandardCharsets.UTF_8))) {
                this.html(exchange, 403, this.page(this.t("web-manage"), "<p class=err>403</p>"));
                return;
            }
            String problem = switch (form.getOrDefault("do", "")) {
                case "money" -> this.changeMoney(form, ip);
                case "price" -> this.changePrice(form, ip);
                case "feature" -> this.changeFeature(form, ip);
                default -> "?";
            };
            if (problem == null) {
                this.redirect(exchange, "/manage?ok=1", null); // обновление страницы не повторит действие / a refresh won't repeat it
                return;
            }
            note = "<p class=err>" + problem + "</p>";
        } else if (query.containsKey("ok")) {
            note = "<p><b>" + this.t("web-manage-done") + "</b></p>";
        }
        this.html(exchange, 200, this.page(this.t("web-manage"), note + this.manageForms(mark, query.getOrDefault("q", ""))));
    }

    private String changeMoney(Map<String, String> form, String ip) throws Exception {
        if (!this.rights().allows("money")) {
            return this.t("web-manage-off");
        }
        var target = this.plugin.service().find(form.getOrDefault("player", "").trim());
        if (target == null) {
            return this.t("web-not-found");
        }
        Currency currency = this.plugin.service().currencyManager().get(form.getOrDefault("currency", ""));
        BigDecimal amount = com.igrobar.ibeconomy.util.Money.parse(form.getOrDefault("amount", ""));
        String map = form.getOrDefault("map", "");
        BigDecimal most = this.rights().maxAmount();
        if (currency == null || amount == null || amount.signum() <= 0 || currency.perWorldGroup() && !this.maps().contains(map)
                || most.signum() > 0 && amount.compareTo(most) > 0) {
            return this.t("web-manage-bad");
        }
        boolean give = !"take".equals(form.get("way"));
        String group = currency.storageGroup(map);
        String why = "web panel: " + form.getOrDefault("why", "").replaceAll("[\\r\\n§]", " ").trim();
        why = why.length() > 200 ? why.substring(0, 200) : why;
        var accounts = this.plugin.service().accounts();
        var result = give ? accounts.deposit(target.uuid(), currency, group, currency.scale(amount), com.igrobar.ibeconomy.account.TxType.ADMIN_GIVE, "web", null, why)
                : accounts.withdraw(target.uuid(), currency, group, currency.scale(amount), com.igrobar.ibeconomy.account.TxType.ADMIN_TAKE, "web", null, why);
        if (!result.success()) {
            return this.t("web-manage-failed");
        }
        this.plugin.audit("Web panel (" + ip + "): " + (give ? "gave " : "took ") + amount.toPlainString() + " " + currency.id() + " " + group
                + (give ? " to " : " from ") + target.name() + " (" + why + ")");
        return null;
    }

    private String changePrice(Map<String, String> form, String ip) throws Exception {
        if (!this.rights().allows("prices")) {
            return this.t("web-manage-off");
        }
        org.bukkit.Material material = org.bukkit.Material.matchMaterial(form.getOrDefault("item", "").trim());
        BigDecimal price = "0".equals(form.getOrDefault("price", "").trim()) ? BigDecimal.ZERO : com.igrobar.ibeconomy.util.Money.parse(form.getOrDefault("price", ""));
        String map = form.getOrDefault("map", "");
        if (material == null || !material.isItem() || price == null || price.signum() < 0 || !map.isEmpty() && !this.maps().contains(map)) {
            return this.t("web-manage-bad");
        }
        var sell = this.plugin.extras().sell();
        String[] path = map.isEmpty() ? new String[] {"default", material.name()} : new String[] {"maps", sell.priceMap(map), material.name()};
        synchronized (this) {
            com.igrobar.ibeconomy.config.ConfigEdit.set(this.plugin.file("prices.yml"), price.toPlainString(), path);
        }
        this.plugin.tasks().global(() -> sell.load(this.plugin.getConfig()));
        this.plugin.audit("Web panel (" + ip + "): /sell price " + material.name() + " = " + price.toPlainString() + (map.isEmpty() ? "" : " on " + map));
        return null;
    }

    private String changeFeature(Map<String, String> form, String ip) throws Exception {
        String path = form.getOrDefault("feature", "");
        var feature = this.plugin.extras().editor().switchable().stream().filter(one -> one[0].equals(path)).findFirst().orElse(null);
        // само управление с сайта сайтом не включается и не выключается / managing itself is never switched from the site
        if (!this.rights().allows("features") || feature == null || path.equals("web-panel.manage")) {
            return this.t("web-manage-bad");
        }
        boolean on = "1".equals(form.get("on"));
        List<String> keys = new java.util.ArrayList<>(List.of(path.split("\\.")));
        keys.add("enabled");
        synchronized (this) {
            String own = this.plugin.extras().ownFileOf(path); // 1.5.4: функция со своим файлом / a feature with its own file
            com.igrobar.ibeconomy.config.ConfigEdit.set(own == null ? new File(this.plugin.getDataFolder(), "config.yml") : this.plugin.file(own), String.valueOf(on),
                    own == null ? keys.toArray(new String[0]) : new String[] {"enabled"});
        }
        this.plugin.audit("Web panel (" + ip + "): " + path + (on ? " on" : " off"));
        this.plugin.tasks().globalLater(() -> this.plugin.reload(), 10L);
        return null;
    }

    private List<String> maps() {
        return List.copyOf(this.plugin.service().groups().asMap().keySet());
    }

    private String mapSelect(boolean common) {
        StringBuilder out = new StringBuilder("<select name=map>");
        if (common) {
            out.append("<option value=''>").append(this.t("web-manage-all-maps")).append("</option>");
        }
        for (String map : this.maps()) {
            out.append("<option value='").append(esc(map)).append("'>").append(esc(this.plugin.groupDisplayName(map))).append("</option>");
        }
        return out.append("</select> ").toString();
    }

    private static String form(String what, String mark) {
        return "<form method=post action='/manage'><input type=hidden name=mark value='" + mark + "'><input type=hidden name=do value='" + what + "'>";
    }

    private String manageForms(String mark, String search) {
        StringBuilder html = new StringBuilder();
        if (this.rights().allows("money")) {
            html.append("<h3>").append(this.t("web-manage-money")).append("</h3>").append(form("money", mark))
                    .append("<select name=way><option value=give>+ ").append(this.t("web-manage-give")).append("</option><option value=take>− ").append(this.t("web-manage-take"))
                    .append("</option></select> <input name=player required placeholder='").append(this.t("web-player")).append("'> <input name=amount required size=10 placeholder='")
                    .append(this.t("web-amount")).append("'> <select name=currency>");
            for (Currency currency : this.plugin.service().currencyManager().all()) {
                html.append("<option value='").append(esc(currency.id())).append("'>").append(esc(currency.namePlural())).append("</option>");
            }
            html.append("</select> ").append(this.mapSelect(false)).append("<input name=why placeholder='").append(this.t("web-note")).append("'> <button>OK</button></form>");
        }
        if (this.rights().allows("prices")) {
            html.append("<h3>").append(this.t("web-manage-prices")).append("</h3>").append(form("price", mark)).append("<input name=item required list=items placeholder='DIAMOND'> ")
                    .append("<input name=price required size=10 placeholder='").append(this.t("web-amount")).append("'> ").append(this.mapSelect(true))
                    .append("<button>OK</button></form><form method=get action='/manage'><input name=q value='").append(esc(search)).append("' placeholder='diamond'> <button>")
                    .append(this.t("web-search")).append("</button></form>");
            if (!search.isBlank()) {
                var sell = this.plugin.extras().sell();
                String wanted = search.trim().toUpperCase(java.util.Locale.ROOT).replace(' ', '_');
                html.append("<table>");
                int rows = 0;
                for (org.bukkit.Material material : org.bukkit.Material.values()) {
                    if (material.isLegacy() || !material.name().contains(wanted) || rows >= 40) {
                        continue;
                    }
                    BigDecimal price = sell.shownPrice(material);
                    if (price != null) {
                        rows++;
                        html.append("<tr><td>").append(material.name()).append("</td><td class=n>").append(price.toPlainString()).append("</td></tr>");
                    }
                }
                html.append("</table>");
            }
        }
        if (this.rights().allows("features")) {
            html.append("<h3>").append(this.t("web-manage-features")).append("</h3><table>");
            for (String[] feature : this.plugin.extras().editor().switchable()) {
                if (feature[0].equals("web-panel.manage")) {
                    continue;
                }
                boolean on = feature[1].equals("true");
                html.append("<tr><td>").append(on ? "● " : "○ ").append((this.t(feature[2]).split("\n")[0].replace("%map%", esc(feature[0].substring(feature[0].lastIndexOf('.') + 1))))).append("</td><td class=muted>").append(esc(feature[0])).append("</td><td>")
                        .append(form("feature", mark)).append("<input type=hidden name=feature value='").append(esc(feature[0])).append("'><input type=hidden name=on value=")
                        .append(on ? "0" : "1").append("><button>").append(this.t(on ? "web-manage-turn-off" : "web-manage-turn-on")).append("</button></form></td></tr>");
            }
            html.append("</table>");
        }
        return html.toString();
    }

    private String loginPage(String error) {
        return "<!DOCTYPE html><html><head><meta charset=utf-8><meta name=viewport content='width=device-width,initial-scale=1'><title>IB Economy</title><style>"
                + STYLE + "</style></head><body><main><h2>IB Economy</h2><form method=post action='/login'><input type=password name=token placeholder='token' autofocus> <button>"
                + this.t("web-login") + "</button></form>" + (error.isEmpty() ? "" : "<p class=err>" + error + "</p>")
                + "<p class=muted>" + this.t("web-token-hint") + "</p></main></body></html>";
    }

    /** Статистика экономики графиками: день / неделя / месяц / полгода. / Economy stats as charts: day / week / month / half a year. */
    private String stats(String rangeInput) throws Exception {
        var extras = this.plugin.extras();
        if (extras == null || !extras.stats().enabled()) {
            return "<p class=muted>" + this.t("feature-disabled") + "</p>";
        }
        int days = switch (rangeInput == null ? "7" : rangeInput) {
            case "1" -> 1;
            case "30" -> 30;
            case "182", "180" -> 182;
            default -> 7;
        };
        this.plugin.service().accounts().flush();
        StringBuilder html = new StringBuilder("<p>");
        for (int option : new int[]{1, 7, 30, 182}) {
            String name = this.t(switch (option) {
                case 1 -> "web-range-day";
                case 7 -> "web-range-week";
                case 30 -> "web-range-month";
                default -> "web-range-half-year";
            });
            html.append(option == days ? "<b class=tab>" + name + "</b>" : "<a class=tab href='/stats?r=" + option + "'>" + name + "</a>").append(' ');
        }
        html.append("</p>");
        java.time.ZoneId zone = java.time.ZoneId.systemDefault();
        long now = System.currentTimeMillis();
        long offset = zone.getRules().getOffset(java.time.Instant.ofEpochMilli(now)).getTotalSeconds() * 1000L;
        long bucket = days == 1 ? 3_600_000L : 86_400_000L;
        long since = days == 1 ? now - 24 * 3_600_000L : java.time.LocalDate.now().minusDays(days - 1).atStartOfDay(zone).toInstant().toEpochMilli();
        java.time.format.DateTimeFormatter dayFormat = java.time.format.DateTimeFormatter.ofPattern(days > 30 ? "dd.MM" : "dd.MM");
        for (Currency currency : this.plugin.service().currencyManager().all()) {
            java.util.function.Function<java.math.BigDecimal, String> format = currency::formatShort;
            html.append("<h3>").append(esc(currency.namePlural())).append("</h3>");
            // 1) деньги на сервере по дням / money on the server per day
            List<String> supplyLabels = new java.util.ArrayList<>();
            List<java.math.BigDecimal> supply = new java.util.ArrayList<>();
            Map<String, java.math.BigDecimal> daily = extras.stats().daily(currency);
            String first = java.time.LocalDate.now().minusDays(Math.max(days, 2) - 1).toString();
            for (Map.Entry<String, java.math.BigDecimal> entry : new java.util.TreeMap<>(daily).entrySet()) {
                if (entry.getKey().compareTo(first) >= 0) {
                    supplyLabels.add(java.time.LocalDate.parse(entry.getKey()).format(dayFormat));
                    supply.add(entry.getValue());
                }
            }
            supplyLabels.add(this.t("web-now"));
            supply.add(this.plugin.service().accounts().storage().totalAll(currency.id()));
            html.append("<h4>").append(this.t("web-chart-supply")).append("</h4>").append(Charts.line(supplyLabels, supply, format));
            // 2) создано и уничтожено / created and destroyed
            java.util.TreeMap<Long, Map<String, java.math.BigDecimal>> buckets = this.plugin.service().accounts().storage()
                    .bucketFlows(currency.id(), since, bucket, offset);
            List<String> labels = new java.util.ArrayList<>();
            List<java.math.BigDecimal> created = new java.util.ArrayList<>();
            List<java.math.BigDecimal> destroyed = new java.util.ArrayList<>();
            Map<String, java.math.BigDecimal> byType = new java.util.HashMap<>();
            long firstBucket = (since + offset) / bucket;
            long lastBucket = (now + offset) / bucket;
            for (long b = firstBucket; b <= lastBucket; b++) {
                java.time.Instant start = java.time.Instant.ofEpochMilli(b * bucket - offset);
                labels.add(days == 1 ? String.format("%02d:00", start.atZone(zone).getHour()) : start.atZone(zone).toLocalDate().format(dayFormat));
                java.math.BigDecimal in = java.math.BigDecimal.ZERO;
                java.math.BigDecimal out = java.math.BigDecimal.ZERO;
                for (Map.Entry<String, java.math.BigDecimal> entry : buckets.getOrDefault(b, Map.of()).entrySet()) {
                    byType.merge(entry.getKey(), entry.getValue(), java.math.BigDecimal::add);
                    try {
                        com.igrobar.ibeconomy.account.TxType type = com.igrobar.ibeconomy.account.TxType.valueOf(entry.getKey());
                        if (type.isSource()) {
                            in = in.add(entry.getValue());
                        } else if (type.isSink()) {
                            out = out.add(entry.getValue());
                        }
                    } catch (IllegalArgumentException ignored) {
                        // тип из будущей версии / type from a newer version
                    }
                }
                created.add(in);
                destroyed.add(out);
            }
            html.append("<h4>").append(this.t("web-chart-flow")).append(" <span class=legend><i style='background:").append(Charts.GREEN).append("'></i>")
                    .append(this.t("web-chart-created")).append(" <i style='background:").append(Charts.RED).append("'></i>").append(this.t("web-chart-destroyed"))
                    .append("</span></h4>").append(Charts.bars(labels, created, destroyed, format));
            // 3) по видам операций / by operation type
            List<Map.Entry<String, java.math.BigDecimal>> types = new java.util.ArrayList<>(byType.entrySet());
            types.sort(Map.Entry.<String, java.math.BigDecimal>comparingByValue().reversed());
            List<String> names = new java.util.ArrayList<>();
            List<java.math.BigDecimal> values = new java.util.ArrayList<>();
            List<String> colors = new java.util.ArrayList<>();
            for (Map.Entry<String, java.math.BigDecimal> entry : types.subList(0, Math.min(15, types.size()))) {
                names.add(this.plugin.lang().raw(this.plugin.lang().serverLanguage(), "tx-" + entry.getKey().toLowerCase(java.util.Locale.ROOT)));
                values.add(entry.getValue());
                int direction = 0;
                try {
                    direction = com.igrobar.ibeconomy.account.TxType.valueOf(entry.getKey()).direction();
                } catch (IllegalArgumentException ignored) {
                    // неизвестный тип / unknown type
                }
                colors.add(direction > 0 ? Charts.GREEN : direction < 0 ? Charts.RED : "#8a8378");
            }
            if (!names.isEmpty()) {
                html.append("<h4>").append(this.t("web-chart-types")).append("</h4>").append(Charts.horizontal(names, values, colors, format));
            } else {
                html.append("<p class=muted>").append(this.t("web-no-data")).append("</p>");
            }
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

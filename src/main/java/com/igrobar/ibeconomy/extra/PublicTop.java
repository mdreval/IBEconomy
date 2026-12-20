package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Публичная страница топа на своём порту, отдельно от админ-панели и без входа: только ники и суммы.
 * Public top page on its own port, separate from the admin panel and without login: only names and amounts.
 */
public final class PublicTop extends Feature {
    private HttpServer server;
    private ExecutorService executor;
    private String running = "";
    private final Map<String, Object[]> cache = new ConcurrentHashMap<>();

    public PublicTop(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "public-top";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected void reloaded() {
        String wanted = this.enabled ? this.config.getString("bind", "0.0.0.0") + ":" + this.config.getInt("port", 8156) : "";
        this.cache.clear();
        if (wanted.equals(this.running)) {
            return;
        }
        this.stop();
        if (this.enabled) {
            this.start();
        }
    }

    private void start() {
        String bind = this.config.getString("bind", "0.0.0.0");
        int port = this.config.getInt("port", 8156);
        try {
            this.server = HttpServer.create(new InetSocketAddress(bind, port), 0);
        } catch (IOException exception) {
            this.plugin.getLogger().warning("Public top page could not start on " + bind + ":" + port + " — " + exception.getMessage()
                    + " (change public-top.port or set public-top.enabled: false)");
            return;
        }
        this.executor = Executors.newFixedThreadPool(2, runnable -> {
            Thread thread = new Thread(runnable, "IBEconomy-PublicTop");
            thread.setDaemon(true);
            return thread;
        });
        this.server.setExecutor(this.executor);
        this.server.createContext("/", this::handle);
        this.server.start();
        this.running = bind + ":" + port;
        this.plugin.getLogger().info("Public top page: http://" + (bind.equals("0.0.0.0") ? "<server-ip>" : bind) + ":" + port + "/");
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
        this.running = "";
    }

    private void handle(HttpExchange exchange) throws IOException {
        try {
            String path = exchange.getRequestURI().getPath();
            if (path.startsWith("/head/") && path.endsWith(".png")) {
                this.sendHead(exchange, path.substring(6, path.length() - 4));
                return;
            }
            if (!path.equals("/") && !path.equals("/index.html")) {
                this.send(exchange, 404, "<!DOCTYPE html><p>Not found</p>");
                return;
            }
            Map<String, String> query = parse(exchange.getRequestURI().getRawQuery());
            String key = query.getOrDefault("c", "") + "|" + query.getOrDefault("m", "") + "|" + query.getOrDefault("t", "");
            Object[] cached = this.cache.get(key);
            long now = System.currentTimeMillis();
            if (cached == null || (long) cached[1] < now) {
                if (this.cache.size() > 200) {
                    this.cache.clear(); // защита от перебора адресов / protection against URL spam
                }
                cached = new Object[]{this.render(query), now + Math.max(10, this.config.getInt("cache-seconds", 60)) * 1000L};
                this.cache.put(key, cached);
            }
            this.send(exchange, 200, (String) cached[0]);
        } catch (Exception exception) {
            this.send(exchange, 500, "<!DOCTYPE html><p>Error</p>");
        } finally {
            exchange.close();
        }
    }

    /** Лицо игрока из его скина на сервере (1.4.5). / The player's face from their skin on the server (1.4.5). */
    private void sendHead(HttpExchange exchange, String raw) throws Exception {
        Heads heads = Heads.get();
        int[][] face = null;
        try {
            face = heads == null ? null : heads.face(java.util.UUID.fromString(raw));
        } catch (IllegalArgumentException ignored) {
            // не UUID / not a UUID
        }
        if (face == null) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }
        byte[] bytes = Heads.png(face, 32);
        exchange.getResponseHeaders().set("Content-Type", "image/png");
        exchange.getResponseHeaders().set("Cache-Control", "max-age=600");
        exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    private boolean skinHeads() {
        return !"url".equalsIgnoreCase(this.config.getString("head-source", "skin"));
    }

    private void send(HttpExchange exchange, int status, String html) throws IOException {
        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
        String heads = this.config.getString("head-url", "https://mc-heads.net/avatar/{name}/32");
        String imageSource = heads == null || heads.isBlank()
                ? (this.skinHeads() ? " img-src 'self';" : "")
                : " img-src " + (this.skinHeads() ? "'self' " : "") + origin(heads) + ";";
        exchange.getResponseHeaders().set("Content-Security-Policy", "default-src 'none'; style-src 'unsafe-inline';" + imageSource);
        exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    private static String origin(String url) {
        try {
            java.net.URI uri = java.net.URI.create(url.replace("{name}", "x").replace("{uuid}", "x"));
            return uri.getScheme() + "://" + uri.getHost() + (uri.getPort() > 0 ? ":" + uri.getPort() : "");
        } catch (RuntimeException exception) {
            return "'none'";
        }
    }

    private static Map<String, String> parse(String raw) {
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

    private static String esc(String text) {
        if (text == null) {
            return "";
        }
        return text.replaceAll("§[0-9a-fk-orx]", "").replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }

    private String t(String key, Object... placeholders) {
        String language = this.config.getString("language", "");
        if (language == null || language.isBlank()) {
            language = this.plugin.lang().serverLanguage();
        }
        return esc(com.igrobar.ibeconomy.util.Text.strip(com.igrobar.ibeconomy.util.Text.color(this.plugin.lang().raw(language, key, placeholders))));
    }

    /** Валюты, которые показывать: currencies из настроек или все с показом в топе. / Currencies to show. */
    private List<Currency> currencies() {
        List<Currency> list = new ArrayList<>();
        List<String> wanted = this.list("currencies");
        for (Currency currency : this.plugin.service().currencyManager().all()) {
            if (wanted.isEmpty() ? currency.showInTop() : wanted.contains(currency.id())) {
                list.add(currency);
            }
        }
        if (list.isEmpty()) {
            list.add(this.plugin.service().currencyManager().primary());
        }
        return list;
    }

    private List<String> maps(Currency currency) {
        if (!currency.perWorldGroup()) {
            return List.of(Currency.GLOBAL_GROUP);
        }
        List<String> maps = new ArrayList<>();
        List<String> wanted = this.list("maps");
        if (!wanted.isEmpty()) {
            for (String entry : wanted) {
                String resolved = this.plugin.service().groups().resolve(entry);
                String group = currency.storageGroup(resolved == null ? entry : resolved);
                if (!maps.contains(group)) {
                    maps.add(group);
                }
            }
            return maps;
        }
        try {
            maps.addAll(this.storage().groupsOf(currency.id()));
        } catch (java.sql.SQLException exception) {
            maps.add(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP);
        }
        if (maps.isEmpty()) {
            maps.add(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP);
        }
        return maps;
    }

    private static String link(String c, String m, String t) {
        return "/?c=" + URLEncoder.encode(c, StandardCharsets.UTF_8) + "&amp;m=" + URLEncoder.encode(m, StandardCharsets.UTF_8) + "&amp;t=" + t;
    }

    private String render(Map<String, String> query) {
        List<Currency> currencies = this.currencies();
        Currency currency = currencies.get(0);
        for (Currency candidate : currencies) {
            if (candidate.id().equalsIgnoreCase(query.getOrDefault("c", ""))) {
                currency = candidate;
            }
        }
        List<String> maps = this.maps(currency);
        String map = maps.get(0);
        for (String candidate : maps) {
            if (candidate.equalsIgnoreCase(query.getOrDefault("m", ""))) {
                map = candidate;
            }
        }
        String kind = query.getOrDefault("t", "top");
        if (!Holograms.KINDS.contains(kind)) {
            kind = "top";
        }
        int size = Math.max(3, Math.min(100, this.config.getInt("size", 25)));
        List<Rows.Top> rows = this.plugin.extras().holograms().rows(kind, currency, map, size);
        String title = this.config.getString("title", "");
        if (title == null || title.isBlank()) {
            title = this.t("public-title");
        } else {
            title = esc(title);
        }
        String accent = this.config.getString("accent-color", "#f2c14e").replaceAll("[^#0-9a-fA-F]", "");
        StringBuilder html = new StringBuilder("<!DOCTYPE html><html><head><meta charset=utf-8><meta name=viewport content='width=device-width,initial-scale=1'>")
                .append("<meta http-equiv=refresh content='").append(Math.max(30, this.config.getInt("refresh-seconds", 60))).append("'><title>").append(title)
                .append("</title><style>body{margin:0;font:16px/1.5 system-ui,sans-serif;background:#16151a;color:#eceae4}main{max-width:760px;margin:0 auto;padding:28px 16px}")
                .append("h1{margin:0 0 4px;font-size:28px}.sub{color:#9a958c;margin:0 0 20px}nav{display:flex;flex-wrap:wrap;gap:6px;margin:10px 0}")
                .append("nav a,nav b{padding:6px 14px;border-radius:999px;background:#25232b;color:#eceae4;text-decoration:none;font-size:14px}")
                .append("nav b{background:").append(accent).append(";color:#16151a}table{width:100%;border-collapse:collapse;margin-top:14px}")
                .append("td{padding:10px 8px;border-bottom:1px solid #2a2830}td.p{width:44px;color:#9a958c;font-variant-numeric:tabular-nums}")
                .append("td.a{text-align:right;font-variant-numeric:tabular-nums;color:").append(accent).append(";font-weight:600}")
                .append("tr:nth-child(1) td.p{color:#ffd54a;font-weight:700}tr:nth-child(2) td.p{color:#cfd8dc;font-weight:700}tr:nth-child(3) td.p{color:#d7a26a;font-weight:700}")
                .append("img{width:28px;height:28px;border-radius:4px;vertical-align:middle;margin-right:10px;image-rendering:pixelated}.e{color:#9a958c;padding:24px 0}")
                .append("footer{margin-top:28px;color:#6d6961;font-size:13px}</style></head><body><main><h1>").append(title).append("</h1><p class=sub>")
                .append(this.t("public-subtitle")).append("</p><nav>");
        for (String option : Holograms.KINDS) {
            String name = this.t("public-tab-" + option);
            html.append(option.equals(kind) ? "<b>" + name + "</b>" : "<a href='" + link(currency.id(), map, option) + "'>" + name + "</a>");
        }
        html.append("</nav>");
        if (currencies.size() > 1) {
            html.append("<nav>");
            for (Currency option : currencies) {
                String name = esc(option.namePlural());
                html.append(option == currency ? "<b>" + name + "</b>" : "<a href='" + link(option.id(), "", kind) + "'>" + name + "</a>");
            }
            html.append("</nav>");
        }
        if (maps.size() > 1) {
            html.append("<nav>");
            for (String option : maps) {
                String name = esc(this.plugin.groupDisplayName(option));
                html.append(option.equals(map) ? "<b>" + name + "</b>" : "<a href='" + link(currency.id(), option, kind) + "'>" + name + "</a>");
            }
            html.append("</nav>");
        }
        String heads = this.config.getString("head-url", "https://mc-heads.net/avatar/{name}/32");
        html.append("<table>");
        for (int i = 0; i < rows.size(); i++) {
            Rows.Top row = rows.get(i);
            String name = row.name() == null ? row.uuid().toString().substring(0, 8) : row.name();
            html.append("<tr><td class=p>#").append(i + 1).append("</td><td>");
            // 1.4.5: сначала скин игрока на сервере (/head/<uuid>.png), потом head-url. / Server skin first, then head-url.
            Heads known = this.skinHeads() ? Heads.get() : null;
            if (known != null && known.face(row.uuid()) != null) {
                html.append("<img alt='' loading=lazy src='/head/").append(row.uuid()).append(".png'>");
            } else if (heads != null && !heads.isBlank()) {
                html.append("<img alt='' loading=lazy src='").append(esc(heads.replace("{name}", URLEncoder.encode(name, StandardCharsets.UTF_8))
                        .replace("{uuid}", row.uuid().toString()))).append("'>");
            }
            html.append(esc(name)).append("</td><td class=a>").append(esc(currency.format(row.balance()))).append("</td></tr>");
        }
        html.append("</table>");
        if (rows.isEmpty()) {
            html.append("<p class=e>").append(this.t("public-empty")).append("</p>");
        }
        html.append("<footer>").append(this.t(kind.equals("top") ? "public-footer-top" : "public-footer-" + kind))
                .append(" · IB Economy</footer></main></body></html>");
        return html.toString();
    }
}

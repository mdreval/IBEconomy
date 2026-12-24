package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.WorldGroups;
import com.igrobar.ibeconomy.currency.Currency;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

/**
 * Приветствие при входе: голова игрока из квадратиков, деньги по картам (без хаба), рубины, банк, кредит,
 * награда дня, место в топе и кнопки. С AuthMe показывается после входа в аккаунт.
 * Join greeting: the player's head drawn with blocks, money per map (without the hub), global currencies, bank,
 * loan, daily reward, place in the top and buttons. With AuthMe it is shown after logging in.
 */
public final class Welcome extends Feature implements Listener {
    static final String BLOCK = "█";
    static final int SIZE = 8;
    /** Лицо Стива, если скин не загрузился. / Steve's face when the skin could not be loaded. */
    static final int[][] STEVE = steve();

    private final Map<String, int[][]> heads = new ConcurrentHashMap<>();
    private final Set<UUID> waitingLogin = ConcurrentHashMap.newKeySet();
    private volatile boolean authMeHooked;
    private volatile boolean hintShown;

    public Welcome(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "join-message";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected boolean enabledWithoutSection() {
        return true;
    }

    @Override
    protected void reloaded() {
        this.forgetHeads();
        if (!this.enabled) {
            return;
        }
        // после запуска всех плагинов: AuthMe и CMI / after all plugins started: AuthMe and CMI
        this.plugin.tasks().globalLater(() -> {
            this.hookAuthMe();
            this.cmiHint();
        }, 1L);
    }

    // ------------------------------------------------------------------ join and AuthMe

    @Override
    public void join(Player player) {
        if (this.authMeHooked && this.config.getBoolean("wait-for-login", true)) {
            this.waitingLogin.add(player.getUniqueId());
            return;
        }
        this.schedule(player);
    }

    private void schedule(Player player) {
        long delay = Math.max(1, this.config.getLong("delay-ticks", 20));
        this.plugin.tasks().playerLater(player, () -> {
            if (player.isOnline() && this.enabled) {
                this.show(player, player);
            }
        }, delay);
    }

    /** AuthMe: приветствие после /login. / AuthMe: greeting after /login. */
    @SuppressWarnings("unchecked")
    private void hookAuthMe() {
        if (this.authMeHooked) {
            return;
        }
        Plugin authMe = Bukkit.getPluginManager().getPlugin("AuthMe");
        if (authMe == null || !authMe.isEnabled()) {
            return;
        }
        try {
            Class<?> type = Class.forName("fr.xephi.authme.events.LoginEvent", true, authMe.getClass().getClassLoader());
            java.lang.reflect.Method getPlayer = type.getMethod("getPlayer");
            Bukkit.getPluginManager().registerEvent((Class<? extends Event>) type, this, EventPriority.MONITOR, (listener, event) -> {
                if (!type.isInstance(event)) {
                    return;
                }
                try {
                    Player player = (Player) getPlayer.invoke(event);
                    if (player != null && this.waitingLogin.remove(player.getUniqueId()) && this.enabled) {
                        this.schedule(player);
                    }
                } catch (ReflectiveOperationException ignored) {
                    // не наш случай / not our case
                }
            }, this.plugin);
            this.authMeHooked = true;
        } catch (ReflectiveOperationException | LinkageError exception) {
            this.plugin.getLogger().fine("AuthMe login event not found: " + exception.getMessage());
        }
    }

    @org.bukkit.event.EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        this.waitingLogin.remove(event.getPlayer().getUniqueId());
    }

    /** Подсказка в консоль, если CMI тоже здоровается. / Console hint when CMI greets players too. */
    private void cmiHint() {
        if (this.hintShown || !this.config.getBoolean("cmi-hint", true)) {
            return;
        }
        Plugin cmi = Bukkit.getPluginManager().getPlugin("CMI");
        if (cmi == null) {
            return;
        }
        File file = new File(cmi.getDataFolder(), "config.yml");
        String motd = file.isFile() ? YamlConfiguration.loadConfiguration(file).getString("Motd", "") : "";
        if (motd != null && !motd.isBlank() && !motd.equalsIgnoreCase("none")) {
            this.hintShown = true;
            this.plugin.getLogger().warning(com.igrobar.ibeconomy.util.Text.strip(this.plugin.lang().server("join-cmi-hint", "%motd%", motd)));
        }
        // CMI может показывать свой текст при входе и через Settings/EventCommands.yml (joinServer → cmi ctext ...)
        // CMI can also show its own text on join through Settings/EventCommands.yml (joinServer → cmi ctext ...)
        File events = new File(cmi.getDataFolder(), "Settings/EventCommands.yml");
        if (events.isFile()) {
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(events);
            if (yaml.getBoolean("joinServer.Enabled", false)) {
                for (String command : yaml.getStringList("joinServer.Commands")) {
                    if (command != null && command.toLowerCase(Locale.ROOT).contains("ctext")) {
                        this.hintShown = true;
                        this.plugin.getLogger().warning(com.igrobar.ibeconomy.util.Text.strip(this.plugin.lang().server("join-cmi-hint-event", "%command%", command.trim())));
                        break;
                    }
                }
            }
        }
    }

    // ------------------------------------------------------------------ the greeting

    /**
     * Собирает приветствие в фоне и показывает viewer (о target). /ibe welcome показывает его админу.
     * Builds the greeting in background and shows it to viewer (about target). /ibe welcome shows it to an admin.
     */
    public void show(CommandSender viewer, Player target) {
        String name = target.getName();
        this.plugin.tasks().async(() -> {
            List<String> text = this.lines(viewer, target);
            int[][] head = this.config.getBoolean("head.enabled", true) ? this.head(name) : null;
            List<String> out = new ArrayList<>();
            String separator = this.plugin.lang().get(viewer, "join-separator");
            if (!separator.isBlank()) {
                out.add(separator);
            }
            // 1.5.4: длинная строка переносится сама и остаётся справа от головы / a long line wraps by itself and stays next to the head
            int room = Math.max(160, this.config.getInt("chat-width", CHAT)) - (head == null ? 0 : SIZE * BLOCK_WIDTH + 12);
            List<String> wrapped = new ArrayList<>();
            text.forEach(line -> wrapped.addAll(wrap(line, room)));
            out.addAll(compose(head, wrapped, this.plugin.lang().get(viewer, "join-indent")));
            List<BaseComponent> buttons = this.buttons(viewer, target);
            Runnable send = () -> {
                for (String line : out) {
                    viewer.sendMessage(line);
                }
                if (!buttons.isEmpty() && viewer instanceof Player player) {
                    player.spigot().sendMessage(buttons.toArray(new BaseComponent[0]));
                }
                if (!separator.isBlank()) {
                    viewer.sendMessage(separator);
                }
            };
            if (viewer instanceof Player player) {
                this.plugin.tasks().player(player, () -> {
                    if (player.isOnline()) {
                        send.run();
                    }
                });
            } else {
                this.plugin.tasks().global(send);
            }
        });
    }

    /** Строки текста справа от головы. / Text lines next to the head. */
    List<String> lines(CommandSender viewer, Player target) {
        var lang = this.plugin.lang();
        var service = this.plugin.service();
        UUID uuid = target.getUniqueId();
        List<String> lines = new ArrayList<>();
        lines.add(lang.get(viewer, "join-hello", "%player%", target.getName()));
        if (this.config.getBoolean("show.balances", true)) {
            List<Currency> perMap = new ArrayList<>();
            List<Currency> global = new ArrayList<>();
            for (Currency currency : service.currencyManager().all()) {
                (currency.perWorldGroup() ? perMap : global).add(currency);
            }
            List<String> maps = this.maps();
            Currency primary = service.currencyManager().primary();
            boolean bank = this.config.getBoolean("show.bank", true) && this.plugin.settings().bankEnabled && this.plugin.bank() != null;
            Currency bankCurrency = bank ? this.plugin.bank().walletCurrency() : null;
            boolean top = this.config.getBoolean("show.top", true);
            boolean hideEmpty = this.config.getBoolean("hide-empty-maps", false);
            if (!perMap.isEmpty()) {
                List<String> mapLines = new ArrayList<>();
                for (String group : maps) {
                    List<String> amounts = new ArrayList<>();
                    boolean any = false;
                    for (Currency currency : perMap) {
                        BigDecimal balance = service.accounts().balance(uuid, currency, group);
                        any |= balance.signum() != 0;
                        amounts.add(currency.format(balance));
                    }
                    StringBuilder line = new StringBuilder(String.join(lang.raw(lang.languageOf(viewer), "join-amount-separator"), amounts));
                    if (bankCurrency != null && bankCurrency.perWorldGroup()) {
                        BigDecimal saved = service.accounts().balance(uuid, com.igrobar.ibeconomy.feature.Bank.savings(bankCurrency), group);
                        if (saved.signum() > 0) {
                            any = true;
                            line.append(lang.get(viewer, "join-part-bank", "%amount%", bankCurrency.format(saved)));
                        }
                    }
                    if (top && primary.perWorldGroup()) {
                        int place = this.plugin.top().position(primary, group, uuid);
                        if (place > 0) {
                            line.append(lang.get(viewer, "join-part-top", "%place%", String.valueOf(place)));
                        }
                    }
                    if (hideEmpty && !any) {
                        continue;
                    }
                    mapLines.add(maps.size() == 1 && WorldGroups.DEFAULT_GROUP.equals(group)
                            ? lang.get(viewer, "join-balance", "%amounts%", line.toString())
                            : lang.get(viewer, "join-map-line", "%map%", this.plugin.groupDisplayName(group, viewer), "%amounts%", line.toString()));
                }
                if (!mapLines.isEmpty()) {
                    if (mapLines.size() > 1 || !maps.contains(WorldGroups.DEFAULT_GROUP)) {
                        lines.add(lang.get(viewer, "join-maps-title"));
                    }
                    lines.addAll(mapLines);
                }
            }
            for (Currency currency : global) {
                BigDecimal balance = service.accounts().balance(uuid, currency, WorldGroups.DEFAULT_GROUP);
                StringBuilder line = new StringBuilder(lang.get(viewer, "join-currency", "%currency%", currency.namePlural(), "%amount%", currency.format(balance)));
                if (bankCurrency != null && !bankCurrency.perWorldGroup() && bankCurrency.id().equals(currency.id())) {
                    BigDecimal saved = service.accounts().balance(uuid, com.igrobar.ibeconomy.feature.Bank.savings(bankCurrency), WorldGroups.DEFAULT_GROUP);
                    if (saved.signum() > 0) {
                        line.append(lang.get(viewer, "join-part-bank", "%amount%", bankCurrency.format(saved)));
                    }
                }
                if (top && currency.id().equals(primary.id())) {
                    int place = this.plugin.top().position(currency, WorldGroups.DEFAULT_GROUP, uuid);
                    if (place > 0) {
                        line.append(lang.get(viewer, "join-part-top", "%place%", String.valueOf(place)));
                    }
                }
                lines.add(line.toString());
            }
        }
        Extras extras = this.plugin.extras();
        if (extras != null && this.config.getBoolean("show.loan", true) && extras.loans().enabled()) {
            String due = extras.placeholder(target, "loan_due");
            if (due != null && !due.isBlank() && !"-".equals(due)) {
                String debt = extras.placeholder(target, "loan_debt_formatted");
                boolean overdue = "true".equals(extras.placeholder(target, "loan_overdue"));
                lines.add(lang.get(viewer, overdue ? "join-loan-overdue" : "join-loan", "%amount%", debt, "%time%", due));
            }
        }
        if (extras != null && this.config.getBoolean("show.daily", true) && extras.daily().enabled() && target.hasPermission("ibeconomy.daily")) {
            boolean ready = "true".equals(extras.placeholder(target, "daily_ready"));
            lines.add(ready ? lang.get(viewer, "join-daily-ready")
                    : lang.get(viewer, "join-daily-wait", "%time%", String.valueOf(extras.placeholder(target, "daily_next"))));
        }
        for (String own : this.list("extra-lines")) {
            lines.add(this.ownLine(target, own));
        }
        return lines;
    }

    /** Своя строка из config.yml с плейсхолдерами. / Own line from config.yml with placeholders. */
    private String ownLine(Player target, String line) {
        String text = line.replace("%player%", target.getName());
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            try {
                text = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(target, text);
            } catch (RuntimeException | LinkageError ignored) {
                // без PlaceholderAPI / without PlaceholderAPI
            }
        }
        return ChatColor.translateAlternateColorCodes('&', text);
    }

    /**
     * Карты для списка: maps из config.yml, иначе все группы world-groups; без hide-maps (хаб, лобби).
     * Maps for the list: maps from config.yml, otherwise every world-groups group; without hide-maps (hub, lobby).
     */
    List<String> maps() {
        WorldGroups groups = this.plugin.service().groups();
        Set<String> hidden = new LinkedHashSet<>();
        for (String entry : this.list("hide-maps")) {
            String resolved = groups.resolve(entry);
            hidden.add((resolved == null ? entry : resolved).toLowerCase(Locale.ROOT));
        }
        List<String> wanted = new ArrayList<>();
        List<String> configured = this.list("maps");
        if (!configured.isEmpty()) {
            for (String entry : configured) {
                String resolved = groups.resolve(entry);
                wanted.add(resolved == null ? entry.toLowerCase(Locale.ROOT) : resolved);
            }
        } else {
            wanted.addAll(groups.asMap().keySet());
            if (wanted.isEmpty()) {
                wanted.add(WorldGroups.DEFAULT_GROUP);
            }
        }
        List<String> result = new ArrayList<>();
        for (String group : wanted) {
            if (!hidden.contains(group.toLowerCase(Locale.ROOT)) && !result.contains(group)) {
                result.add(group);
            }
        }
        return result;
    }

    /** Кнопки под приветствием. / Buttons below the greeting. */
    private List<BaseComponent> buttons(CommandSender viewer, Player target) {
        List<BaseComponent> result = new ArrayList<>();
        if (!this.config.getBoolean("show.buttons", true)) {
            return result;
        }
        Extras extras = this.plugin.extras();
        Map<String, Boolean> available = new LinkedHashMap<>();
        available.put("bank", this.plugin.settings().bankEnabled && target.hasPermission("ibeconomy.bank"));
        available.put("daily", extras != null && extras.daily().enabled() && target.hasPermission("ibeconomy.daily"));
        available.put("top", target.hasPermission("ibeconomy.baltop"));
        available.put("history", target.hasPermission("ibeconomy.history"));
        var section = this.config.getConfigurationSection("buttons");
        if (section == null) {
            return result;
        }
        String language = this.plugin.lang().languageOf(viewer);
        for (String key : section.getKeys(false)) {
            String command = section.getString(key, "");
            if (command == null || command.isBlank() || !available.getOrDefault(key, true)) {
                continue;
            }
            String run = command.startsWith("/") ? command : "/" + command;
            if (!result.isEmpty()) {
                result.add(new TextComponent(" "));
            }
            String label = this.plugin.lang().raw(language, "join-button-" + key);
            if (label == null || label.isBlank() || label.equals("join-button-" + key)) {
                label = "&a[" + key + "]";
            }
            TextComponent button = new TextComponent(TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&', label)));
            button.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, run));
            button.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Text(this.plugin.lang().get(viewer, "join-button-hover", "%command%", run))));
            result.add(button);
        }
        return result;
    }

    // ------------------------------------------------------------------ the head

    /** Голова 8×8: из кэша, по ссылке head.url или лицо Стива. / 8×8 head: cached, from head.url or Steve's face. */
    int[][] head(String name) {
        String key = name.toLowerCase(Locale.ROOT);
        int[][] face = null;
        // 1.4.5: сначала скин самого игрока на сервере (профиль со скином от CMI/SkinsRestorer — работает и на
        // оффлайн-сервере), потом head.url по нику, потом Стив.
        // First the player's own skin on the server (the profile carries the CMI/SkinsRestorer skin — works on offline
        // servers too), then head.url by name, then Steve.
        try {
            face = this.skinFace(name);
        } catch (Exception | LinkageError exception) {
            this.plugin.getLogger().fine("Could not read the skin of " + name + ": " + exception.getMessage());
        }
        if (face != null) {
            return face;
        }
        int[][] cached = this.heads.get(key);
        if (cached != null) {
            return cached;
        }
        String url = this.config.getString("head.url", "https://mc-heads.net/avatar/{name}/8");
        if (face == null && url != null && !url.isBlank()) {
            try {
                face = download(url.replace("{name}", URLEncoder.encode(name, StandardCharsets.UTF_8)));
            } catch (Exception | LinkageError exception) {
                this.plugin.getLogger().fine("Could not load the head of " + name + ": " + exception.getMessage());
            }
        }
        if (face == null) {
            face = STEVE;
        } else {
            this.heads.put(key, face);
        }
        return face;
    }

    /** Лицо из скина игрока на сервере; null — нет скина. / The face from the player's skin on the server. */
    private int[][] skinFace(String name) throws Exception {
        org.bukkit.entity.Player player = org.bukkit.Bukkit.getPlayerExact(name);
        if (player == null) {
            return null;
        }
        // Скин часто приходит через 1–3 с после входа — ждём до head.wait-seconds (мы уже в фоновом потоке).
        // The skin often arrives 1–3 s after joining — wait up to head.wait-seconds (we are already on a background thread).
        long until = System.currentTimeMillis() + Math.max(0, this.config.getLong("head.wait-seconds", 5)) * 1000L;
        while (true) {
            java.net.URL skin = player.isOnline() ? player.getPlayerProfile().getTextures().getSkin() : null;
            if (skin != null) {
                int[][] face = Heads.read(skin);
                if (face != null) {
                    return face;
                }
            }
            if (!player.isOnline() || System.currentTimeMillis() >= until) {
                break;
            }
            Thread.sleep(500);
        }
        // Нет свежего скина — лицо, запомненное с прошлого входа. / No fresh skin — the face remembered from last time.
        Heads heads = Heads.get();
        return heads == null ? null : heads.face(player.getUniqueId());
    }

    static int[][] download(String url) throws Exception {
        HttpURLConnection connection = (HttpURLConnection) URI.create(url).toURL().openConnection();
        try {
            connection.setConnectTimeout(4000);
            connection.setReadTimeout(6000);
            connection.setRequestProperty("User-Agent", "IBEconomy");
            if (connection.getResponseCode() != 200) {
                return null;
            }
            try (InputStream input = connection.getInputStream()) {
                BufferedImage image = ImageIO.read(input);
                return image == null ? null : pixels(image);
            }
        } finally {
            connection.disconnect();
        }
    }

    /** Картинка любого размера → 8×8 цветов. / An image of any size → 8×8 colors. */
    static int[][] pixels(BufferedImage image) {
        int[][] face = new int[SIZE][SIZE];
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                int px = Math.min(image.getWidth() - 1, x * image.getWidth() / SIZE + image.getWidth() / (SIZE * 2));
                int py = Math.min(image.getHeight() - 1, y * image.getHeight() / SIZE + image.getHeight() / (SIZE * 2));
                face[y][x] = image.getRGB(px, py) & 0xFFFFFF;
            }
        }
        return face;
    }

    /** Строка головы из цветных квадратиков. / A head row drawn with colored blocks. */
    static String row(int[] colors) {
        StringBuilder builder = new StringBuilder();
        for (int color : colors) {
            builder.append(ChatColor.of(String.format("#%06x", color & 0xFFFFFF))).append(BLOCK);
        }
        return builder.toString();
    }

    /** Ширина чата Minecraft по умолчанию, в пикселях. / The default Minecraft chat width in pixels. */
    static final int CHAT = 320;

    /** Квадратик головы шире букв: 9 пикселей (1.5.5: считался за 6, и строка залезала на лицо). / A head block is wider than letters: 9 pixels. */
    static final int BLOCK_WIDTH = 9;

    /** Ширина текста с кодами цвета в пикселях чата. / The width of a text with colour codes in chat pixels. */
    static int width(String text) {
        int width = 0;
        boolean bold = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == ChatColor.COLOR_CHAR && i + 1 < text.length()) {
                char code = Character.toLowerCase(text.charAt(++i));
                bold = code == 'l' || bold && "kmno".indexOf(code) >= 0;
            } else {
                width += (c == BLOCK.charAt(0) ? BLOCK_WIDTH : HoloBox.advance(c)) + (bold ? 1 : 0);
            }
        }
        return width;
    }

    /**
     * Перенести длинную строку: сначала по частям (« · банк», « · топ», « | »), и только потом по пробелам. Цвет сохраняется.
     * Wrap a long line: by its parts first (" · bank", " · top", " | "), then by spaces. The colour is kept.
     */
    static List<String> wrap(String line, int room) {
        List<String> out = new ArrayList<>();
        String rest = line;
        while (width(rest) > room) {
            int part = -1;
            int space = -1;
            for (int i = 1; i < rest.length() - 1 && width(rest.substring(0, i)) <= room; i++) {
                if (rest.charAt(i) == ' ' && !org.bukkit.ChatColor.stripColor(rest.substring(0, i)).isBlank()) {
                    space = i;
                    String after = org.bukkit.ChatColor.stripColor(rest.substring(i + 1));
                    if (after.startsWith("·") || after.startsWith("|")) {
                        part = i;
                    }
                }
            }
            int at = part > 0 ? part : space;
            if (at <= 0) {
                break; // одно длинное слово — как есть / a single long word stays as it is
            }
            String next = "  " + org.bukkit.ChatColor.getLastColors(rest.substring(0, at)) + rest.substring(at + 1);
            if (width(next) >= width(rest)) {
                break;
            }
            out.add(rest.substring(0, at));
            rest = next;
        }
        out.add(rest);
        return out;
    }

    /**
     * Голова слева, текст справа (по центру по высоте); лишние строки — ниже с отступом.
     * Head on the left, text on the right (centered vertically); extra lines go below with an indent.
     */
    static List<String> compose(int[][] head, List<String> text, String indent) {
        List<String> out = new ArrayList<>();
        if (head == null) {
            out.addAll(text);
            return out;
        }
        int start = Math.max(0, (SIZE - text.size()) / 2);
        int index = 0;
        for (int y = 0; y < SIZE; y++) {
            String line = row(head[y]);
            if (y >= start && index < text.size()) {
                line += ChatColor.RESET + "  " + text.get(index++);
            }
            out.add(line);
        }
        String pad = indent == null ? "" : indent;
        while (index < text.size()) {
            out.add(pad + text.get(index++));
        }
        return out;
    }

    private static int[][] steve() {
        int h = 0x2f200d, s = 0xb4846d, w = 0xffffff, b = 0x523d89, n = 0x94603f, m = 0x6a4030;
        return new int[][] {
                {h, h, h, h, h, h, h, h},
                {h, h, h, h, h, h, h, h},
                {h, s, s, s, s, s, s, h},
                {s, s, s, s, s, s, s, s},
                {s, w, b, s, s, b, w, s},
                {s, s, s, n, n, s, s, s},
                {s, s, m, s, s, m, s, s},
                {s, s, m, m, m, m, s, s}};
    }

    // ------------------------------------------------------------------ placeholders for CMI and others

    /**
     * %ibeco_balances% / %ibeco_balances_<currency>% — деньги по картам одной строкой, без hide-maps.
     * Money per map in one line, without hide-maps.
     */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        String base = unstyled(params);
        if (!base.equals("balances") && !base.startsWith("balances_") || player == null) {
            return null;
        }
        Currency currency = base.length() > "balances_".length()
                ? this.plugin.service().currencyManager().get(base.substring("balances_".length()))
                : this.plugin.service().currencyManager().primary();
        if (currency == null) {
            return "";
        }
        if (!currency.perWorldGroup()) {
            return style(currency, this.plugin.service().accounts().balance(player.getUniqueId(), currency, WorldGroups.DEFAULT_GROUP),
                    params.endsWith("_short") ? params : params + "_formatted");
        }
        CommandSender viewer = player.getPlayer();
        List<String> parts = new ArrayList<>();
        for (String group : this.maps()) {
            BigDecimal balance = this.plugin.service().accounts().balance(player.getUniqueId(), currency, group);
            String amount = params.endsWith("_short") ? currency.formatShort(balance) : currency.format(balance);
            parts.add(this.plugin.lang().get(viewer, "join-placeholder-part", "%map%", this.plugin.groupDisplayName(group, viewer), "%amount%", amount));
        }
        return String.join(this.plugin.lang().raw(this.plugin.lang().languageOf(viewer), "join-placeholder-separator"), parts);
    }

    /** Головы скачиваются заново после /ibe reload. / Heads are downloaded again after /ibe reload. */
    void forgetHeads() {
        this.heads.clear();
    }
}

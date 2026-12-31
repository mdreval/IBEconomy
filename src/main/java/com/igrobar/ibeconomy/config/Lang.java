package com.igrobar.ibeconomy.config;

import com.igrobar.ibeconomy.util.Text;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Тексты на нескольких языках. Язык сервера задаётся в config.yml; при language: auto
 * каждый игрок видит свой язык клиента (если он есть), иначе — язык по умолчанию.
 */
public final class Lang {
    public static final List<String> LANGUAGES = List.of("en", "ru", "uk", "de", "es", "fr", "pl", "pt", "tr", "zh");
    public static final String FALLBACK = "en";

    private final Map<String, Map<String, String>> texts = new HashMap<>();
    private String serverLanguage = FALLBACK;
    private boolean perPlayer;

    public Lang() {
        for (String code : LANGUAGES) {
            this.texts.put(code, defaults(code));
        }
    }

    public void load(JavaPlugin plugin, String configured, boolean usePlayerLocale) {
        this.perPlayer = usePlayerLocale;
        String code = normalize(configured);
        if (code == null) {
            plugin.getLogger().warning("Unknown language '" + configured + "', using en.");
            code = FALLBACK;
        }
        this.serverLanguage = code;
        YamlConfiguration previous = previous();
        for (String language : LANGUAGES) {
            File file = new File(plugin.getDataFolder(), "lang/" + language + ".yml");
            if (!file.exists() && plugin.getResource("lang/" + language + ".yml") != null) {
                plugin.saveResource("lang/" + language + ".yml", false);
            }
            Map<String, String> merged = defaults(language);
            if (file.isFile()) {
                try {
                    int removed = removeRepeats(file);
                    if (removed > 0) {
                        plugin.getLogger().info("lang/" + language + ".yml: removed " + removed + " repeated lines");
                    }
                } catch (IOException exception) {
                    plugin.getLogger().warning("Could not clean lang/" + language + ".yml: " + exception.getMessage());
                }
                YamlConfiguration custom = YamlConfiguration.loadConfiguration(file);
                Map<String, String> outdated = new LinkedHashMap<>();
                Map<String, String> missing = new LinkedHashMap<>();
                for (Map.Entry<String, String> entry : merged.entrySet()) {
                    String key = entry.getKey();
                    if (!custom.isString(key)) {
                        missing.put(key, entry.getValue());
                        continue;
                    }
                    String own = custom.getString(key);
                    if (lacksPlaceholder(own, entry.getValue()) || (REVISED.containsKey(key) && REVISED.get(key).test(own))
                            || former(previous, language, key, own, entry.getValue())) {
                        // в новой версии в текст добавили плейсхолдер (например, %id%) — берём новый текст
                        // a placeholder was added to this text in a new version (for example %id%) — use the new text
                        outdated.put(key, entry.getValue());
                    } else {
                        entry.setValue(own);
                    }
                }
                // 1.5.8: свои ключи админа, например my-pyramid, — для {t:my-pyramid} в меню, голограммах и магазинах / the admin's own keys, for {t:my-pyramid} in menus, holograms and shops
                for (String key : custom.getKeys(false)) {
                    if (!merged.containsKey(key) && custom.isString(key)) {
                        merged.put(key, custom.getString(key));
                    }
                }
                if (!outdated.isEmpty() || !missing.isEmpty()) {
                    try {
                        upgradeFile(file, outdated, missing);
                        plugin.getLogger().info("lang/" + language + ".yml: added " + missing.size() + " new texts, updated " + outdated.size()
                                + (outdated.isEmpty() ? "" : " " + outdated.keySet()));
                    } catch (IOException exception) {
                        plugin.getLogger().warning("Could not update lang/" + language + ".yml: " + exception.getMessage());
                    }
                }
            }
            this.texts.put(language, merged);
        }
    }

    /**
     * Тексты, переписанные в новой версии без нового плейсхолдера: ключ → «это старый текст».
     * Texts rewritten in a new version without a new placeholder: key → "this is the old text".
     */
    static final Map<String, java.util.function.Predicate<String>> REVISED = Map.ofEntries(
            // 1.1.3: имя голограммы необязательно; 1.3.0: шаблоны / 1.1.3: the name is optional; 1.3.0: templates
            Map.entry("holo-usage", own -> !own.contains("templates")),
            Map.entry("holo-none", own -> !own.contains("templates")),
            Map.entry("holo-set-usage", own -> !own.contains("animation")), // 1.3.0: анимации, значок, клик... / animations, icon, click...
            Map.entry("usage-open", own -> !own.contains("case:")), // 1.3.0: торговцы и все меню, 1.3.1: кейсы / traders and every menu, 1.3.1: cases
            Map.entry("help-admin", own -> !own.contains("/slots ") || !own.matches("(?s).*create <id> <[^>]+> \\[.*")), // 1.1.4: /ibe update, 1.1.5: /ibe welcome, 1.2.0: /realty, /ibmine, /goal, 1.2.1: /toprewards, /treasury add, /privat, 1.3.1: /ibtrader, /ibcase, 1.3.2: /ibcase template, 1.3.3: /slots, /casino
            Map.entry("case-help", own -> !own.contains("template create") || !own.matches("(?s).*create <id> <[^>]+> \\[.*")), // 1.3.2: свои кейсы командами, 1.3.3: карта кейса / own cases by commands, the case map
            Map.entry("usage-treasury", own -> !own.contains(" add ")), // 1.2.1: /treasury add
            Map.entry("usage-exchange", own -> !own.contains("> [")), // 1.3.5: карта для зачисления / the map to credit
            Map.entry("shop-mixed-title", own -> java.util.Set.of("&8Rank shop · %map%", "&8Магазин привилегий · %map%", "&8Магазин привілеїв · %map%", "&8Rang-Shop · %map%", "&8Tienda de rangos · %map%", "&8Boutique des grades · %map%", "&8Sklep rang · %map%", "&8Loja de cargos · %map%", "&8Rütbe mağazası · %map%", "&8特权商店 · %map%").contains(own)), // 1.3.6: «магазин для всех» / "shop for everyone"
            Map.entry("ht-shop-mixed-title", own -> java.util.Set.of("Rank shop", "Магазин привилегий", "Магазин привілеїв", "Rang-Shop", "Tienda de rangos", "Boutique des grades", "Sklep rang", "Loja de cargos", "Rütbe mağazası", "特权商店").contains(own)), // 1.3.6: «магазин для всех» / "shop for everyone"
            Map.entry("ht-shop-mixed-line", own -> java.util.Set.of("Items for every rank", "Товары для каждой привилегии", "Товари для кожного привілею", "Artikel für jeden Rang", "Artículos para cada rango", "Des articles pour chaque grade", "Towary dla każdej rangi", "Itens para cada cargo", "Her rütbeye ürünler", "每个特权都有商品").contains(own)), // 1.3.6: «магазин для всех» / "shop for everyone"
            Map.entry("ht-desc-shop-mixed", own -> java.util.Set.of("the rank shop from shop.yml (click — shop:mixed)", "магазин привилегий из shop.yml (клик — shop:mixed)", "магазин привілеїв із shop.yml (клік — shop:mixed)", "der Rang-Shop aus shop.yml (Klick — shop:mixed)", "la tienda de rangos de shop.yml (clic — shop:mixed)", "la boutique des grades de shop.yml (clic — shop:mixed)", "sklep rang z shop.yml (klik — shop:mixed)", "a loja de cargos do shop.yml (clique — shop:mixed)", "shop.yml rütbe mağazası (tıkla — shop:mixed)", "shop.yml 中的特权商店（点击 —— shop:mixed）").contains(own)), // 1.3.6: «магазин для всех» / "shop for everyone"
            Map.entry("holo-name-taken", own -> own.contains(" move ")), // 1.3.0: занятое имя — создаётся под свободным / a taken name gets a free one
            Map.entry("join-indent", own -> own.length() < 20), // 1.1.5: отступ под головой / indent under the head
            // 1.3.1: ключ из кейса — виртуальный / a key from a case is virtual
            Map.entry("case-reward-key", own -> java.util.Set.of("&f%amount% × key to %case%", "&f%amount% × ключ от %case%", "&f%amount% × ключ від %case%", "&f%amount% × Schlüssel für %case%", "&f%amount% × llave de %case%", "&f%amount% × clé de %case%", "&f%amount% × klucz do %case%", "&f%amount% × chave de %case%", "&f%amount% × %case% anahtarı", "&f%amount% × %case% 钥匙").contains(own)),
            // 1.3.3: монетка с доской ставок и /slots, /casino / coinflip board and /slots, /casino
            Map.entry("usage-coinflip", own -> !own.contains("toggle")));

    /**
     * 1.5.1: хеши прежних текстов плагина (lang-previous.yml): текст в файле не меняли — берём новый; свой текст не трогаем.
     * 1.5.1: hashes of the plugin's former texts (lang-previous.yml): an untouched text gets the new one; an own text stays.
     */
    static YamlConfiguration previous() {
        try (InputStream stream = Lang.class.getResourceAsStream("/lang-previous.yml")) {
            return stream == null ? new YamlConfiguration() : YamlConfiguration.loadConfiguration(new InputStreamReader(stream, StandardCharsets.UTF_8));
        } catch (IOException exception) {
            return new YamlConfiguration();
        }
    }

    static boolean former(YamlConfiguration previous, String language, String key, String own, String fresh) {
        return !own.equals(fresh) && previous.getIntegerList(language + "." + key).contains(own.hashCode());
    }

    /** В своём тексте нет плейсхолдера, который есть в новом тексте. / The own text misses a placeholder of the new text. */
    static boolean lacksPlaceholder(String own, String fresh) {
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("%[a-z_]+%").matcher(fresh);
        while (matcher.find()) {
            if (!own.contains(matcher.group())) {
                return true;
            }
        }
        return false;
    }

    /**
     * 1.6.1: убрать тексты, записанные в файле дважды. Работает только последний, поэтому удаляются те, что выше.
     * Если после этого хоть один текст стал бы другим, файл не меняется. Возвращает, сколько текстов убрано.
     * 1.6.1: remove texts written twice in the file. Only the last one works, so the ones above it go.
     * If any text would change because of that, the file is left alone. Returns how many texts were removed.
     */
    static int removeRepeats(File file) throws IOException {
        List<String> lines = java.nio.file.Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
        Map<String, Integer> last = new java.util.HashMap<>();
        for (int i = 0; i < lines.size(); i++) {
            String key = topKey(lines.get(i));
            if (key != null) {
                last.put(key, i);
            }
        }
        List<String> kept = new java.util.ArrayList<>(lines.size());
        int removed = 0;
        boolean skip = false;
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            String key = topKey(line);
            if (key != null) {
                skip = last.get(key) != i;
                removed += skip ? 1 : 0;
            } else if (line.isBlank() || line.startsWith("#")) {
                skip = false;
            }
            if (skip || line.isBlank() && removed > 0 && !kept.isEmpty() && kept.get(kept.size() - 1).isBlank()
                    && i > 0 && !lines.get(i - 1).isBlank()) {
                continue; // повтор или пустая строка, оставшаяся после него / a repeat, or the blank line left after it
            }
            kept.add(line);
        }
        if (removed == 0) {
            return 0;
        }
        YamlConfiguration before = new YamlConfiguration();
        YamlConfiguration after = new YamlConfiguration();
        try {
            before.loadFromString(String.join("\n", lines));
            after.loadFromString(String.join("\n", kept));
        } catch (org.bukkit.configuration.InvalidConfigurationException exception) {
            return 0;
        }
        if (!sameTexts(before, after)) {
            return 0;
        }
        java.nio.file.Files.write(file.toPath(), kept, StandardCharsets.UTF_8);
        return removed;
    }

    private static boolean sameTexts(YamlConfiguration before, YamlConfiguration after) {
        if (!before.getKeys(false).equals(after.getKeys(false))) {
            return false;
        }
        for (String key : before.getKeys(false)) {
            if (!String.valueOf(before.get(key)).equals(String.valueOf(after.get(key)))) {
                return false;
            }
        }
        return true;
    }

    /** Ключ строки «ключ: текст» без отступа, иначе null. / The key of an unindented "key: text" line, otherwise null. */
    private static String topKey(String line) {
        int colon = line.indexOf(':');
        if (colon <= 0 || line.startsWith(" ") || line.startsWith("#") || line.startsWith("-") || line.startsWith("\t")
                || line.startsWith("\"") || line.startsWith("'") || colon + 1 < line.length() && line.charAt(colon + 1) != ' ') {
            return null;
        }
        return line.substring(0, colon).trim();
    }

    /** Заменить устаревшие строки и дописать новые ключи, не трогая остальное. / Replace outdated lines, append new keys. */
    static void upgradeFile(File file, Map<String, String> outdated, Map<String, String> missing) throws IOException {
        List<String> lines = new java.util.ArrayList<>(java.nio.file.Files.readAllLines(file.toPath(), StandardCharsets.UTF_8));
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            int colon = line.indexOf(':');
            if (colon <= 0 || line.startsWith(" ") || line.startsWith("#")) {
                continue;
            }
            String key = line.substring(0, colon).trim();
            if (outdated.containsKey(key)) {
                lines.set(i, key + ": " + quote(outdated.get(key)));
            }
        }
        if (!missing.isEmpty()) {
            lines.add("");
            lines.add("# --- new in this version / новое в этой версии ---");
            for (Map.Entry<String, String> entry : missing.entrySet()) {
                lines.add(entry.getKey() + ": " + quote(entry.getValue()));
            }
        }
        java.nio.file.Files.write(file.toPath(), lines, StandardCharsets.UTF_8);
    }

    private static String quote(String value) {
        return "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n") + "\"";
    }

    public String serverLanguage() {
        return this.serverLanguage;
    }

    /** ru_ru, ru, Русский → ru; null — неизвестный. */
    public static String normalize(String value) {
        if (value == null || value.isBlank()) {
            return FALLBACK;
        }
        String lower = value.trim().toLowerCase(Locale.ROOT);
        if (lower.startsWith("рус")) {
            return "ru";
        }
        if (lower.startsWith("укр") || lower.startsWith("ua")) {
            return "uk";
        }
        if (lower.startsWith("zh") || lower.startsWith("cn")) {
            return "zh";
        }
        String two = lower.length() >= 2 ? lower.substring(0, 2) : lower;
        return LANGUAGES.contains(two) ? two : null;
    }

    public String languageOf(CommandSender sender) {
        if (this.perPlayer && sender instanceof Player player) {
            try {
                String code = normalize(player.getLocale());
                if (code != null) {
                    return code;
                }
            } catch (Throwable ignored) {
                // старые/необычные ядра
            }
        }
        return this.serverLanguage;
    }

    /** Сырой текст без цвета. / Raw text without colors. */
    public String raw(String language, String key, Object... placeholders) {
        Map<String, String> map = this.texts.getOrDefault(language, this.texts.get(FALLBACK));
        String text = map.get(key);
        if (text == null) {
            text = this.texts.get(FALLBACK).getOrDefault(key, key);
        }
        for (int i = 0; i + 1 < placeholders.length; i += 2) {
            text = text.replace(String.valueOf(placeholders[i]), String.valueOf(placeholders[i + 1]));
        }
        return text;
    }

    public String get(CommandSender sender, String key, Object... placeholders) {
        return Text.color(this.raw(this.languageOf(sender), key, placeholders));
    }

    public String server(String key, Object... placeholders) {
        return Text.color(this.raw(this.serverLanguage, key, placeholders));
    }

    /** Отправить с префиксом. / Send with prefix. */
    public void send(CommandSender sender, String key, Object... placeholders) {
        String language = this.languageOf(sender);
        String text = this.raw(language, key, placeholders);
        if (text.isEmpty()) {
            return;
        }
        this.deliver(sender, Text.color(this.raw(language, "prefix") + text));
    }

    /** Отправить без префикса. / Send without prefix. */
    public void sendRaw(CommandSender sender, String key, Object... placeholders) {
        String text = this.raw(this.languageOf(sender), key, placeholders);
        if (!text.isEmpty()) {
            this.deliver(sender, Text.color(text));
        }
    }

    /** Команда в тексте: /слово и аргументы до знака препинания. / A command in text: /word and arguments up to punctuation. */
    static final java.util.regex.Pattern COMMAND = java.util.regex.Pattern.compile(
            "(?<![^\\s(«\"'])/[A-Za-z][\\w:-]*(?: (?:[^\\s,;)!?«»\"']|\\.(?=\\S))+)*");

    /**
     * 1.4.3: всё, что похоже на команду, кликабельно — клик вставляет её в строку чата (до первого &lt;аргумента&gt;).
     * 1.4.3: anything that looks like a command is clickable — a click puts it into the chat line (up to the first &lt;argument&gt;).
     */
    void deliver(CommandSender sender, String colored) {
        if (sender instanceof Player player && MAIL.matcher(colored).find()) {
            String open = this.mail.apply(player);
            if (open != null && this.deliverMail(player, colored, open)) {
                return;
            }
        }
        if (!(sender instanceof Player player) || colored.indexOf('/') < 0 || !COMMAND.matcher(org.bukkit.ChatColor.stripColor(colored)).find()) {
            sender.sendMessage(colored);
            return;
        }
        try {
            player.spigot().sendMessage(clickable(colored, command -> this.get(player, "suggest-hover", "%command%", command)));
        } catch (RuntimeException | LinkageError exception) {
            sender.sendMessage(colored);
        }
    }

    /** /mail в тексте, но не /mail send. / /mail in a text, but not /mail send. */
    private static final java.util.regex.Pattern MAIL = java.util.regex.Pattern.compile("(?:(?<=§.)|(?<![\\w/]))/(?:mail|ibmail)(?![\\w:-]| send)");
    private volatile java.util.function.Function<Player, String> mail = player -> null;

    /**
     * 1.5.8: чем открыть НАШУ почту: /mail бывает занята другим плагином (CMI, EssentialsX). null — текст остаётся как есть.
     * 1.5.8: what opens OUR mail: /mail may belong to another plugin (CMI, EssentialsX). null — the text stays as it is.
     */
    public void mail(java.util.function.Function<Player, String> command) {
        this.mail = command;
    }

    private boolean deliverMail(Player player, String colored, String open) {
        if (com.igrobar.ibeconomy.extra.BedrockMenus.bedrock(player.getUniqueId())) {
            player.sendMessage(MAIL.matcher(colored).replaceAll(java.util.regex.Matcher.quoteReplacement(open))); // в чате Bedrock кликать нельзя / Bedrock chat isn't clickable
            return true;
        }
        try {
            List<net.md_5.bungee.api.chat.BaseComponent> out = new java.util.ArrayList<>(List.of(clickable(MAIL.matcher(colored).replaceAll(java.util.regex.Matcher.quoteReplacement(open)), command -> this.get(player, "suggest-hover", "%command%", command))));
            for (net.md_5.bungee.api.chat.BaseComponent part : out) {
                if (part.getClickEvent() != null && part.getClickEvent().getValue().trim().equals(open)) {
                    this.opens(player, part, open);
                }
            }
            net.md_5.bungee.api.chat.TextComponent button = new net.md_5.bungee.api.chat.TextComponent(net.md_5.bungee.api.chat.TextComponent.fromLegacyText(this.get(player, "mail-button")));
            this.opens(player, button, open);
            out.add(new net.md_5.bungee.api.chat.TextComponent(" "));
            out.add(button);
            player.spigot().sendMessage(out.toArray(new net.md_5.bungee.api.chat.BaseComponent[0]));
            return true;
        } catch (RuntimeException | LinkageError exception) {
            return false;
        }
    }

    private void opens(Player player, net.md_5.bungee.api.chat.BaseComponent part, String command) {
        part.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, command));
        part.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, new net.md_5.bungee.api.chat.hover.content.Text(this.get(player, "mail-button-hover"))));
    }

    /** Текст с кликабельными командами. / Text with clickable commands. */
    static net.md_5.bungee.api.chat.BaseComponent[] clickable(String colored, java.util.function.Function<String, String> hover) {
        List<net.md_5.bungee.api.chat.BaseComponent> out = new java.util.ArrayList<>();
        for (net.md_5.bungee.api.chat.BaseComponent part : net.md_5.bungee.api.chat.TextComponent.fromLegacyText(colored)) {
            if (!(part instanceof net.md_5.bungee.api.chat.TextComponent text) || part.getClickEvent() != null) {
                out.add(part);
                continue;
            }
            String value = text.getText();
            java.util.regex.Matcher matcher = COMMAND.matcher(value);
            int last = 0;
            while (matcher.find()) {
                if (matcher.start() > last) {
                    out.add(copy(text, value.substring(last, matcher.start())));
                }
                String shown = matcher.group();
                net.md_5.bungee.api.chat.TextComponent command = copy(text, shown);
                String suggest = suggestion(shown);
                command.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.SUGGEST_COMMAND, suggest));
                command.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                        new net.md_5.bungee.api.chat.hover.content.Text(hover.apply(suggest.trim()))));
                out.add(command);
                last = matcher.end();
            }
            out.add(last == 0 ? text : copy(text, value.substring(last)));
        }
        return out.toArray(new net.md_5.bungee.api.chat.BaseComponent[0]);
    }

    private static net.md_5.bungee.api.chat.TextComponent copy(net.md_5.bungee.api.chat.TextComponent style, String text) {
        net.md_5.bungee.api.chat.TextComponent part = new net.md_5.bungee.api.chat.TextComponent(style);
        part.setText(text);
        return part;
    }

    /** Что вставить: команда до первого &lt;, [, {, | (тогда с пробелом в конце). / What to insert. */
    static String suggestion(String shown) {
        int cut = shown.length();
        for (char mark : new char[] {'<', '[', '{', '|'}) {
            int at = shown.indexOf(mark);
            if (at >= 0 && at < cut) {
                cut = at;
            }
        }
        if (cut == shown.length()) {
            return shown.trim();
        }
        String head = shown.substring(0, cut);
        int space = head.lastIndexOf(' ');
        // "set <имя> animation|scale" — обрезаем по слову перед |, а не посреди / cut at the word before |
        if (shown.charAt(cut) == '|' && space > 0) {
            head = head.substring(0, space);
        }
        return head.trim() + " ";
    }

    public Map<String, String> texts(String language) {
        return this.texts.get(language);
    }

    public static Map<String, String> defaults(String language) {
        String code = LANGUAGES.contains(language) ? language : FALLBACK;
        Map<String, String> result = new LinkedHashMap<>();
        if (!code.equals(FALLBACK)) {
            result.putAll(read(FALLBACK));
        }
        result.putAll(read(code));
        return result;
    }

    private static Map<String, String> read(String code) {
        try (InputStream stream = Lang.class.getResourceAsStream("/lang/" + code + ".yml")) {
            if (stream == null) {
                return new LinkedHashMap<>();
            }
            return parse(new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8)));
        } catch (IOException exception) {
            return new LinkedHashMap<>();
        }
    }

    /** \\\\n — это буквы «\\n», а не перенос строки. / \\\\n is the letters "\\n", not a line break. */
    private static String unescape(String value) {
        if (value.indexOf('\\') < 0) {
            return value;
        }
        StringBuilder out = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            char next = c == '\\' && i + 1 < value.length() ? value.charAt(i + 1) : 0;
            if (next == 'n' || next == '"' || next == '\\') {
                out.append(next == 'n' ? '\n' : next);
                i++;
            } else {
                out.append(c);
            }
        }
        return out.toString();
    }

    /** Плоский YAML key: "value". / Flat YAML key: "value". */
    static Map<String, String> parse(BufferedReader reader) throws IOException {
        Map<String, String> result = new LinkedHashMap<>();
        String line;
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                continue;
            }
            int colon = trimmed.indexOf(':');
            if (colon <= 0) {
                continue;
            }
            String key = trimmed.substring(0, colon).trim();
            String value = trimmed.substring(colon + 1).trim();
            if (value.length() >= 2 && value.startsWith("\"") && value.endsWith("\"")) {
                value = unescape(value.substring(1, value.length() - 1));
            } else if (value.length() >= 2 && value.startsWith("'") && value.endsWith("'")) {
                value = value.substring(1, value.length() - 1).replace("''", "'");
            }
            result.put(key, value);
        }
        return result;
    }
}

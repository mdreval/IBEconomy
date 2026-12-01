package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import com.igrobar.ibeconomy.util.Text;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

/**
 * Команды в Discord через DiscordSRV: !balance, !top. Аккаунты связываются стандартной командой DiscordSRV (/discord link).
 * Работает без зависимости от DiscordSRV при сборке: всё через отражение, при любой ошибке просто выключается.
 * Discord commands through DiscordSRV: !balance, !top. Accounts are linked with the standard DiscordSRV command (/discord link).
 * No build dependency on DiscordSRV: everything goes through reflection and turns itself off on any error.
 */
public final class DiscordBridge extends Feature {
    private Object jda;
    private Object listener;

    public DiscordBridge(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "discord-bot";
    }

    /** Подключиться к DiscordSRV (через несколько секунд после запуска). / Attach to DiscordSRV. */
    public void start() {
        this.stop();
        if (!this.enabled || Bukkit.getPluginManager().getPlugin("DiscordSRV") == null) {
            return;
        }
        try {
            Class<?> main = Class.forName("github.scarsz.discordsrv.DiscordSRV");
            Object discordsrv = main.getMethod("getPlugin").invoke(null);
            Object jda = main.getMethod("getJda").invoke(discordsrv);
            if (jda == null) {
                this.plugin.getLogger().warning("Discord bot: DiscordSRV is not connected yet, try /ibeconomy reload later.");
                return;
            }
            String name = jda.getClass().getName();
            int internal = name.indexOf(".internal.");
            String base = internal > 0 ? name.substring(0, internal) : "net.dv8tion.jda";
            Class<?> eventListener = Class.forName(base + ".api.hooks.EventListener", false, jda.getClass().getClassLoader());
            InvocationHandler handler = (proxy, method, args) -> {
                if (method.getName().equals("onEvent") && args != null && args.length == 1) {
                    this.onEvent(args[0], discordsrv);
                    return null;
                }
                return switch (method.getName()) {
                    case "hashCode" -> System.identityHashCode(proxy);
                    case "equals" -> proxy == args[0];
                    case "toString" -> "IBEconomyDiscordListener";
                    default -> null;
                };
            };
            Object proxy = Proxy.newProxyInstance(eventListener.getClassLoader(), new Class<?>[] {eventListener}, handler);
            Method add = jda.getClass().getMethod("addEventListener", Object[].class);
            add.invoke(jda, (Object) new Object[] {proxy});
            this.jda = jda;
            this.listener = proxy;
            this.plugin.getLogger().info("Discord bot commands are on (DiscordSRV).");
        } catch (Throwable throwable) {
            this.plugin.getLogger().warning("Discord bot: could not attach to DiscordSRV (" + throwable + ").");
        }
    }

    public void stop() {
        if (this.jda != null && this.listener != null) {
            try {
                this.jda.getClass().getMethod("removeEventListener", Object[].class).invoke(this.jda, (Object) new Object[] {this.listener});
            } catch (Throwable ignored) {
                // уже отключено / already detached
            }
        }
        this.jda = null;
        this.listener = null;
    }

    private void onEvent(Object event, Object discordsrv) {
        // Только MessageReceivedEvent: он есть и в JDA 4 (DiscordSRV), и в JDA 5. В JDA 4 на одно сообщение в канале
        // приходит ещё и GuildMessageReceivedEvent — если слушать оба, бот отвечает дважды.
        // Only MessageReceivedEvent: it exists in JDA 4 (DiscordSRV) and JDA 5. JDA 4 also fires GuildMessageReceivedEvent
        // for the same channel message — listening to both made the bot answer twice.
        if (!event.getClass().getSimpleName().equals("MessageReceivedEvent")) {
            return;
        }
        try {
            Object author = call(event, "getAuthor");
            if (author == null || Boolean.TRUE.equals(call(author, "isBot"))) {
                return;
            }
            Object message = call(event, "getMessage");
            String content = String.valueOf(call(message, "getContentRaw")).trim();
            String prefix = this.config.getString("prefix", "!");
            if (!content.startsWith(prefix)) {
                return;
            }
            Object channel = call(event, "getChannel");
            List<String> channels = this.list("channels");
            if (!channels.isEmpty() && !channels.contains(String.valueOf(call(channel, "getId")))) {
                return;
            }
            String[] words = content.substring(prefix.length()).trim().split("\\s+");
            String command = words[0].toLowerCase(Locale.ROOT);
            String balanceCommand = this.config.getString("commands.balance", "balance");
            String topCommand = this.config.getString("commands.top", "top");
            String discordId = String.valueOf(call(author, "getId"));
            this.plugin.tasks().async(() -> {
                String reply = null;
                if (command.equals(balanceCommand)) {
                    reply = this.balance(discordsrv, discordId, words.length > 1 ? words[1] : null);
                } else if (command.equals(topCommand)) {
                    reply = this.top(words.length > 1 ? words[1] : null, words.length > 2 ? words[2] : null);
                }
                if (reply != null) {
                    this.reply(channel, reply);
                }
            });
        } catch (Throwable throwable) {
            this.plugin.getLogger().fine("Discord bot: " + throwable);
        }
    }

    private String balance(Object discordsrv, String discordId, String name) {
        UUID uuid = null;
        String player = name;
        if (name != null) {
            var target = this.plugin.service().find(name);
            if (target != null) {
                uuid = target.uuid();
                player = target.name();
            }
        } else {
            try {
                Object manager = call(discordsrv, "getAccountLinkManager");
                Object linked = manager.getClass().getMethod("getUuid", String.class).invoke(manager, discordId);
                if (linked instanceof UUID id) {
                    uuid = id;
                    player = Bukkit.getOfflinePlayer(id).getName();
                }
            } catch (Throwable ignored) {
                // не связан / not linked
            }
        }
        if (uuid == null) {
            return this.text(name == null ? "discord-not-linked" : "player-not-found", "%player%", name == null ? "" : name);
        }
        StringBuilder builder = new StringBuilder(this.text("discord-balance-header", "%player%", player == null ? "?" : player));
        for (Currency currency : this.plugin.service().currencyManager().all()) {
            for (Map.Entry<String, BigDecimal> entry : this.accounts().balancesByGroup(uuid, currency).entrySet()) {
                if (entry.getValue().signum() == 0) {
                    continue;
                }
                String map = currency.perWorldGroup() ? " (" + this.plugin.groupDisplayName(entry.getKey()) + ")" : "";
                builder.append('\n').append(Text.strip(currency.format(entry.getValue()))).append(map);
            }
        }
        return builder.toString();
    }

    /**
     * !top [валюта] [карта] или !top [карта]. Без карты — карты из top-map: одна, список, через запятую или all.
     * !top [currency] [map] or !top [map]. Without a map — the maps from top-map: one, a list, comma separated or all.
     */
    private String top(String first, String second) {
        var currencies = this.plugin.service().currencyManager();
        Currency currency = first == null ? currencies.primary() : currencies.get(first);
        String map = second;
        if (currency == null && second == null && this.plugin.service().groups().resolve(first) != null) {
            currency = currencies.primary();
            map = first;
        }
        if (currency == null) {
            return this.text("unknown-currency", "%input%", first, "%currencies%", String.join(", ", currencies.ids()));
        }
        if (map != null) {
            String resolved = this.plugin.service().groups().resolve(map);
            if (resolved == null) {
                return this.text("unknown-map", "%input%", map, "%maps%", String.join(", ", this.plugin.service().groups().names()));
            }
            return this.topOf(currency, resolved, this.config.getInt("top-size", 10));
        }
        if (!currency.perWorldGroup()) {
            return this.topOf(currency, com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP, this.config.getInt("top-size", 10));
        }
        List<String> maps = this.topMaps();
        int size = this.config.getInt("top-size", maps.size() > 1 ? 5 : 10);
        java.util.LinkedHashSet<String> groups = new java.util.LinkedHashSet<>();
        for (String entry : maps) {
            String resolved = this.plugin.service().groups().resolve(entry);
            groups.add(currency.storageGroup(resolved == null ? entry : resolved));
        }
        StringBuilder builder = new StringBuilder();
        for (String group : groups) {
            if (builder.length() > 0) {
                builder.append("\n\n");
            }
            builder.append(this.topOf(currency, group, size));
        }
        return builder.toString();
    }

    /** Карты из top-map: список, строка через запятую, all — все группы. / Maps from top-map. */
    private List<String> topMaps() {
        List<String> maps = new java.util.ArrayList<>();
        if (this.config.isList("top-map")) {
            maps.addAll(this.config.getStringList("top-map"));
        } else {
            for (String part : this.config.getString("top-map", com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP).split(",")) {
                maps.add(part.trim());
            }
        }
        maps.removeIf(String::isBlank);
        if (maps.size() == 1 && maps.get(0).equalsIgnoreCase("all")) {
            maps = new java.util.ArrayList<>(this.plugin.service().groups().names());
            maps.remove(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP);
        }
        if (maps.isEmpty()) {
            maps.add(com.igrobar.ibeconomy.config.WorldGroups.DEFAULT_GROUP);
        }
        return maps;
    }

    private String topOf(Currency currency, String group, int size) {
        group = currency.storageGroup(group);
        // онлайн-игрокам сначала обновляем скрытие по праву / refresh the permission hide of online players first
        for (org.bukkit.entity.Player online : Bukkit.getOnlinePlayers()) {
            this.plugin.syncTopExempt(online);
        }
        this.plugin.top().refresh(currency, group);
        List<Rows.Top> top = this.plugin.top().top(currency, group);
        String title = currency.namePlural() + (currency.perWorldGroup() ? " (" + this.plugin.groupDisplayName(group) + ")" : "");
        StringBuilder builder = new StringBuilder(this.text("discord-top-header", "%currency%", title));
        for (int i = 0; i < Math.min(Math.max(1, size), top.size()); i++) {
            builder.append('\n').append(i + 1).append(". ").append(top.get(i).name()).append(" — ").append(Text.strip(currency.format(top.get(i).balance())));
        }
        if (top.isEmpty()) {
            builder.append("\n—");
        }
        return builder.toString();
    }

    private String text(String key, Object... placeholders) {
        return Text.strip(this.plugin.lang().raw(this.plugin.lang().serverLanguage(), key, placeholders));
    }

    /** Discord принимает до 2000 символов — длинный ответ режется по строкам. / Discord allows 2000 chars per message. */
    private void reply(Object channel, String text) {
        List<String> parts = new java.util.ArrayList<>();
        StringBuilder part = new StringBuilder();
        for (String line : text.split("\n", -1)) {
            if (part.length() + line.length() + 1 > 1900 && part.length() > 0) {
                parts.add(part.toString());
                part.setLength(0);
            }
            if (part.length() > 0) {
                part.append('\n');
            }
            part.append(line);
        }
        parts.add(part.toString());
        try {
            for (String message : parts) {
                Object action = channel.getClass().getMethod("sendMessage", CharSequence.class).invoke(channel, message);
                action.getClass().getMethod("queue").invoke(action);
            }
        } catch (Throwable throwable) {
            this.plugin.getLogger().fine("Discord bot reply failed: " + throwable);
        }
    }

    private static Object call(Object target, String method) throws ReflectiveOperationException {
        Method found = target.getClass().getMethod(method);
        found.setAccessible(true);
        return found.invoke(target);
    }

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        return null;
    }
}

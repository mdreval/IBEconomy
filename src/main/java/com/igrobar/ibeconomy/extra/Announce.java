package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * 1.5.4: платное объявление в чат /announce (shops/announce.yml): сначала игрок видит, как оно будет выглядеть, потом платит. Плохие слова не
 * проходят (список — words в game/ranks.yml).
 * 1.5.4: a paid chat announcement /announce (shops/announce.yml): the player sees it first, then pays. Bad words don't pass (the list is words in
 * game/ranks.yml).
 */
public final class Announce extends Feature {
    private final Map<UUID, String> drafts = new ConcurrentHashMap<>();
    private final Map<UUID, Long> last = new ConcurrentHashMap<>();
    private volatile long lastAny;

    public Announce(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "announce";
    }

    @Override
    protected String ownFile() {
        return "announce.yml";
    }

    @Override
    protected void forget(UUID uuid) {
        this.drafts.remove(uuid);
    }

    private Currency currencyOf() {
        String id = this.config.getString("currency", "");
        return this.currency(id == null || id.isBlank() ? null : id);
    }

    /** Секунд до следующего объявления; 0 — можно. / Seconds to the next announcement; 0 — now. */
    private long wait(Player player) {
        if (player.hasPermission("ibeconomy.announce.bypass")) {
            return 0;
        }
        long now = System.currentTimeMillis();
        long own = this.last.getOrDefault(player.getUniqueId(), 0L) + this.config.getLong("cooldown-minutes", 10) * 60_000L - now;
        long any = this.lastAny + this.config.getLong("pause-seconds", 60) * 1000L - now;
        return Math.max(0, (Math.max(own, any) + 999) / 1000);
    }

    private boolean ready(Player player) {
        if (!this.hereOrPreview(player, this.list("maps"), "announce.yml")) {
            this.onlyHere(player, this.list("maps"), "announce.yml");
            return false;
        }
        if (this.offHere(player, "announce.yml")) {
            return false;
        }
        long wait = this.wait(player);
        if (wait > 0) {
            this.send(player, "an-wait", "%time%", wait < 60 ? wait + " " + this.plugin.lang().get(player, "an-seconds") : Look.time(this.plugin, player, wait * 1000L));
            return false;
        }
        return !this.blocked(player) && !this.closed(player);
    }

    private void draft(Player player, String raw) {
        if (!this.ready(player)) {
            return;
        }
        // цвета — по праву; «&k» и переносы не проходят никогда / colours need a permission; "&k" and line breaks never pass
        String text = raw.replaceAll("[\\p{Cntrl}§]", "").replaceAll("(?i)&k", "").replaceAll("\\s+", " ").trim();
        if (!player.hasPermission("ibeconomy.announce.color")) {
            text = Text.strip(Text.color(text));
        }
        String plain = Text.strip(Text.color(text)).trim();
        int min = Math.max(1, this.config.getInt("min-length", 5));
        int max = Math.max(min, this.config.getInt("max-length", 120));
        if (plain.length() < min || plain.length() > max) {
            this.send(player, "an-length", "%min%", String.valueOf(min), "%max%", String.valueOf(max));
            return;
        }
        String bad = this.plugin.extras().ranks().badWord(plain);
        if (bad != null) {
            this.send(player, "an-bad-word", "%word%", bad);
            return;
        }
        if (!this.config.getBoolean("links", false) && plain.matches("(?i).*(https?://|www\\.|discord\\.gg|\\b[a-z0-9-]{2,}\\.(ru|com|net|org|gg|me|su|xyz|io|fun|pro|online|site|club|top|info)\\b|\\b\\d{1,3}(\\.\\d{1,3}){3}\\b).*")) {
            this.send(player, "an-no-links");
            return;
        }
        this.drafts.put(player.getUniqueId(), text);
        Currency currency = this.currencyOf();
        this.raw(player, "an-preview");
        this.show(player, player.getName(), text);
        BigDecimal price = currency.scale(this.money("price", "1500"));
        try {
            net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent();
            for (String[] button : new String[][] {{"an-button-send", "send"}, {"an-button-cancel", "cancel"}}) {
                net.md_5.bungee.api.chat.TextComponent part = new net.md_5.bungee.api.chat.TextComponent(net.md_5.bungee.api.chat.TextComponent.fromLegacyText(
                        this.plugin.lang().get(player, button[0], "%price%", currency.format(price)) + "  "));
                part.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.RUN_COMMAND, "/" + this.commandName("announce") + " " + button[1]));
                line.addExtra(part);
            }
            player.spigot().sendMessage(line);
        } catch (Throwable old) {
            this.raw(player, "an-button-send", "%price%", currency.format(price));
        }
    }

    private void show(Player to, String author, String text) {
        for (String line : this.config.getStringList("format")) {
            String done = line.replace("%player%", author);
            to.sendMessage(this.plugin.extras().customMenus().text(to, done).replace("%text%", Text.color(text)));
        }
    }

    private void send(Player player) {
        String text = this.drafts.get(player.getUniqueId());
        if (text == null) {
            this.send(player, "an-no-draft", "%command%", this.commandName("announce"));
            return;
        }
        if (!this.ready(player)) {
            return;
        }
        Currency currency = this.currencyOf();
        String map = this.group(player.getUniqueId());
        String group = currency.storageGroup(map);
        BigDecimal price = currency.scale(this.money("price", "1500"));
        if (price.signum() > 0 && !this.accounts().withdraw(player.getUniqueId(), currency, group, price, TxType.ANNOUNCE, "announce", null, "announcement").success()) {
            Look.poor(this.plugin, player, currency, price, map);
            return;
        }
        this.drafts.remove(player.getUniqueId());
        this.last.put(player.getUniqueId(), System.currentTimeMillis());
        this.plugin.tasks().async(() -> this.treasury().collect("shop", currency, group, price, "announcement"));
        this.all(player.getName(), text);
        if (this.network() != null) {
            this.network().action("announce", player.getName(), text); // остальные серверы сети / the other servers of the network
        }
        this.plugin.getLogger().info("Announcement by " + player.getName() + ": " + Text.strip(Text.color(text)));
    }

    /** Показать всем на этом сервере. / Show it to everyone on this server. */
    public void all(String author, String text) {
        this.lastAny = System.currentTimeMillis();
        String sound = this.config.getString("sound", "BLOCK_NOTE_BLOCK_PLING");
        for (Player online : Bukkit.getOnlinePlayers()) {
            this.plugin.tasks().player(online, () -> {
                this.show(online, author, text);
                if (sound != null && !sound.isBlank()) {
                    CustomMenus.playSound(online, sound);
                }
            });
        }
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("announce"), this.commandAliases(List.of()), "ibeconomy.announce") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                if (args.length == 0) {
                    this.send(sender, "an-usage", "%command%", label, "%price%", Announce.this.currencyOf().format(Announce.this.money("price", "1500")));
                } else if (args.length == 1 && args[0].equalsIgnoreCase("send")) {
                    Announce.this.send(player);
                } else if (args.length == 1 && args[0].equalsIgnoreCase("cancel")) {
                    if (Announce.this.drafts.remove(player.getUniqueId()) != null) {
                        this.send(sender, "an-cancelled");
                    }
                } else {
                    Announce.this.draft(player, String.join(" ", args));
                }
            }
        });
    }
}

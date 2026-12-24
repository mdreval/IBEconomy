package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * 1.5.4: выигрыш на весь экран (game/win-screen.yml): кейс, казино, лотерея, скупщик, ежедневная награда, достижение, приз за топ — каждое место
 * настраивается отдельно, текст на языке игрока.
 * 1.5.4: a win on the whole screen (game/win-screen.yml): a crate, the casino, the lottery, the buyer, the daily reward, an achievement, a top
 * prize — every place is set up on its own, the text is in the player's language.
 */
public final class WinScreen extends Feature {
    public WinScreen(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "win-screen";
    }

    @Override
    protected String ownFile() {
        return "win-screen.yml";
    }

    /** Выиграны деньги. / Money was won. @return true — в чат писать не надо (chat: false) / no chat message is needed (chat: false) */
    boolean money(UUID uuid, String place, Currency currency, BigDecimal amount) {
        return this.show(uuid, place, currency, amount, currency.format(amount), 0);
    }

    /**
     * currency и amount — для порога min-amount (null — не деньги), what — готовый текст приза, rarity — редкость приза кейса (0 — обычный).
     * currency and amount are for the min-amount threshold (null — not money), what — the prize text, rarity — a crate prize's rarity (0 — common).
     */
    boolean show(UUID uuid, String place, Currency currency, BigDecimal amount, String what, int rarity) {
        ConfigurationSection section = this.enabled ? this.config.getConfigurationSection("places." + place) : null;
        if (section == null || !section.getBoolean("enabled", true) || rarity < section.getInt("min-rarity", 0)) {
            return false;
        }
        if (currency != null && amount != null) {
            boolean main = currency.id().equals(this.plugin.service().currencyManager().primary().id());
            if (amount.compareTo(BigDecimal.valueOf(section.getDouble(main ? "min-amount" : "min-amount-other", 0))) < 0) {
                return false;
            }
        }
        Player player = Bukkit.getPlayer(uuid);
        if (player == null) {
            if (this.network() != null) {
                this.network().action("win", uuid, place, what); // игрок может быть на другом сервере сети / the player may be on another server
            }
            return false;
        }
        this.draw(player, place, what);
        return !section.getBoolean("chat", true);
    }

    /** Показать игроку этого сервера. / Show it to a player of this server. */
    public void draw(Player player, String place, String what) {
        ConfigurationSection section = this.enabled ? this.config.getConfigurationSection("places." + place) : null;
        if (section == null || !this.here(player, this.list("maps"))) {
            return;
        }
        this.plugin.tasks().playerLater(player, () -> {
            CustomMenus menus = this.plugin.extras().customMenus();
            String title = menus.text(player, section.getString("title", "&6&l{t:win-title}")).replace("%prize%", Text.color(what)).replace("%player%", player.getName());
            String subtitle = menus.text(player, section.getString("subtitle", "%prize%")).replace("%prize%", Text.color(what)).replace("%player%", player.getName());
            player.sendTitle(title, subtitle, Math.max(0, this.ticks(section, "fade-in", 0.3)), Math.max(1, this.ticks(section, "stay", 2.5)), Math.max(0, this.ticks(section, "fade-out", 0.7)));
            String sound = section.getString("sound", this.config.getString("sound", "UI_TOAST_CHALLENGE_COMPLETE"));
            if (sound != null && !sound.isBlank()) {
                CustomMenus.playSound(player, sound);
            }
        }, Math.max(1, section.getLong("delay-ticks", 1)));
    }

    private int ticks(ConfigurationSection section, String key, double fallback) {
        return (int) Math.round(section.getDouble(key, this.config.getDouble(key, fallback)) * 20);
    }
}

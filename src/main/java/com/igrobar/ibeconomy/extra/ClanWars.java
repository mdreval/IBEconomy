package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.network.NetworkSync;
import com.igrobar.ibeconomy.network.SharedMap;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

/**
 * 1.5.3: союзы и войны кланов. Война: вызов со ставкой → подготовка (состав закрыт) → бои до points-to-win или до срока.
 * Обе ставки заморожены в записи войны, поэтому перезапуск ничего не теряет.
 * 1.5.3: alliances and clan wars. A war: a challenge with a stake → preparation (rosters are closed) → fights until points-to-win
 * or the deadline. Both stakes are kept in the war's record, so a restart loses nothing.
 */
final class ClanWars implements Listener {
    static final class War {
        String id = "";
        String a = "";
        String b = "";
        String nameA = "";
        String nameB = "";
        String group = "";
        BigDecimal stake = BigDecimal.ZERO;
        /** ask | prep | fight | done. */
        String state = "ask";
        /** Когда кончится эта часть. / When this part ends. */
        long until;
        int scoreA;
        int scoreB;
        String rosterA = "";
        String rosterB = "";
        String winner = "";

        boolean has(String clan) {
            return this.a.equals(clan) || this.b.equals(clan);
        }

        boolean live() {
            return this.state.equals("prep") || this.state.equals("fight");
        }

        String enemy(String clan) {
            return this.a.equals(clan) ? this.b : this.a;
        }

        String enemyName(String clan) {
            return this.a.equals(clan) ? this.nameB : this.nameA;
        }

        int score(String clan) {
            return this.a.equals(clan) ? this.scoreA : this.scoreB;
        }

        int against(String clan) {
            return this.a.equals(clan) ? this.scoreB : this.scoreA;
        }
    }

    private static final long HOUR = 3_600_000L;
    private final IBEconomy plugin;
    private final ClanSystem clans;
    final SharedMap<War> wars;
    /** «клан врага>жертва» → когда за неё дали очко. / "enemy clan>victim" → when a point was given for them. */
    private final Map<String, Long> victims = new ConcurrentHashMap<>();

    ClanWars(IBEconomy plugin, ClanSystem clans, Runnable saver) {
        this.plugin = plugin;
        this.clans = clans;
        this.wars = clans.shared("clanwar", ClanWars::write, ClanWars::read, saver);
    }

    static String write(War w) {
        return Fields.write("a", w.a, "b", w.b, "nameA", w.nameA, "nameB", w.nameB, "group", w.group, "stake", w.stake.toPlainString(), "state", w.state,
                "until", w.until, "scoreA", w.scoreA, "scoreB", w.scoreB, "rosterA", w.rosterA, "rosterB", w.rosterB, "winner", w.winner);
    }

    static War read(String id, String text) {
        try {
            Fields f = Fields.read(text);
            War w = new War();
            w.id = id;
            w.a = f.get("a");
            w.b = f.get("b");
            w.nameA = f.get("nameA", "?");
            w.nameB = f.get("nameB", "?");
            w.group = f.get("group");
            w.stake = new BigDecimal(f.get("stake", "0"));
            w.state = f.get("state", "done");
            w.until = f.number("until");
            w.scoreA = (int) f.number("scoreA");
            w.scoreB = (int) f.number("scoreB");
            w.rosterA = f.get("rosterA", "");
            w.rosterB = f.get("rosterB", "");
            w.winner = f.get("winner", "");
            return w.a == null || w.b == null || w.group == null ? null : w;
        } catch (RuntimeException exception) {
            return null;
        }
    }

    private ConfigurationSection cfg() {
        ConfigurationSection section = this.clans.yml().getConfigurationSection("wars");
        return section == null ? new org.bukkit.configuration.file.YamlConfiguration() : section;
    }

    boolean on() {
        return this.clans.part("wars");
    }

    private long hours(String key, double fallback) {
        return (long) (this.cfg().getDouble(key, fallback) * HOUR);
    }

    BigDecimal money(String key, String fallback) {
        BigDecimal value = Money.parse(this.cfg().getString(key, fallback));
        return value == null ? new BigDecimal(fallback) : value;
    }

    int goal() {
        return Math.max(1, this.cfg().getInt("points-to-win", 50));
    }

    List<String> maps() {
        return this.clans.maps().stream().filter(map -> this.clans.onMap(this.cfg().getStringList("maps"), map)).toList();
    }

    /** Идущая война клана на карте или null. / The clan's current war on a map or null. */
    War current(String clan, String group) {
        return this.wars.values().stream().filter(w -> w.live() && w.has(clan) && (group == null || w.group.equalsIgnoreCase(group))).findFirst().orElse(null);
    }

    List<War> asks(String clan) {
        long now = System.currentTimeMillis();
        return this.wars.values().stream().filter(w -> w.state.equals("ask") && w.until > now && w.has(clan)).toList();
    }

    /** Идущие войны, самые горячие сверху. / Current wars, the hottest first. */
    List<War> live(String group) {
        return this.wars.values().stream().filter(w -> w.live() && ("*".equals(group) || w.group.equalsIgnoreCase(group)))
                .sorted(Comparator.comparingInt((War w) -> w.scoreA + w.scoreB).reversed().thenComparingLong(w -> w.until)).toList();
    }

    private Clan boss(Player player, boolean part) {
        Clan clan = this.clans.clanOf(player.getUniqueId());
        if (clan == null || !part) {
            this.clans.send(player, clan == null ? "clan-none" : "feature-disabled");
            return null;
        }
        if (!this.clans.allowed(clan, player.getUniqueId(), "upgrade")) {
            this.clans.send(player, "cl-no-right");
            return null;
        }
        return clan;
    }

    // ------------------------------------------------------------------ alliances

    boolean alliances() {
        return this.clans.part("alliances");
    }

    boolean allied(Clan a, Clan b) {
        return a != null && b != null && this.alliances() && a.allies.containsKey(b.id) && b.allies.containsKey(a.id);
    }

    /** Предложить союз или принять чужое предложение (в фоне). / Offer an alliance or accept one (background). */
    void ally(Player player, Clan other) {
        Clan clan = this.boss(player, this.alliances());
        if (clan == null) {
            return;
        }
        if (clan.id.equals(other.id) || this.allied(clan, other)) {
            this.clans.send(player, "cl-ally-already");
            return;
        }
        if (this.wars.values().stream().anyMatch(w -> w.live() && w.has(clan.id) && w.has(other.id))) {
            this.clans.send(player, "cl-ally-war");
            return;
        }
        int max = Math.max(1, this.clans.yml().getInt("alliances.max", 3));
        if (clan.allies.size() >= max || other.allies.size() >= max) {
            this.clans.send(player, "cl-ally-max", "%max%", String.valueOf(max));
            return;
        }
        long now = System.currentTimeMillis();
        if (clan.allyAsks.getOrDefault(other.id, 0L) > now) {
            boolean one = this.clans.clans.change(clan.id, c -> c.allyAsks.remove(other.id) != null && c.allies.size() < max && c.allies.put(other.id, now) == null) != null;
            if (one && this.clans.clans.change(other.id, c -> {
                c.allyAsks.remove(clan.id);
                return c.allies.size() < max && c.allies.put(clan.id, now) == null;
            }) == null) {
                this.clans.clans.change(clan.id, c -> c.allies.remove(other.id) != null);
                one = false;
            }
            if (!one) {
                this.clans.send(player, "cl-error");
                return;
            }
            this.clans.log(clan.id, "ally", player.getName(), "", "", other.name);
            this.clans.log(other.id, "ally", player.getName(), "", "", clan.name);
            this.clans.tellClan(clan, "cl-ally-done", "%clan%", other.name);
            this.clans.tellClan(other, "cl-ally-done", "%clan%", clan.name);
            return;
        }
        long until = now + (long) (this.clans.yml().getDouble("alliances.ask-hours", 48) * HOUR);
        this.clans.clans.change(other.id, c -> {
            c.allyAsks.put(clan.id, until);
            return true;
        });
        this.clans.send(player, "cl-ally-sent", "%clan%", other.name);
        for (UUID uuid : other.members.keySet()) {
            if (this.clans.allowed(other, uuid, "upgrade")) {
                this.clans.tell(uuid, "cl-ally-ask", "%clan%", clan.name, "%tag%", clan.tag);
            }
        }
    }

    /** Разорвать союз или отклонить предложение. / Break an alliance or decline an offer. */
    void unally(Player player, Clan other) {
        Clan clan = this.boss(player, this.alliances());
        if (clan == null) {
            return;
        }
        boolean was = clan.allies.containsKey(other.id);
        this.clans.clans.change(clan.id, c -> c.allies.remove(other.id) != null | c.allyAsks.remove(other.id) != null);
        this.clans.clans.change(other.id, c -> c.allies.remove(clan.id) != null | c.allyAsks.remove(clan.id) != null);
        if (was) {
            this.clans.tellClan(clan, "cl-ally-end", "%clan%", other.name);
            this.clans.tellClan(other, "cl-ally-end", "%clan%", clan.name);
        } else {
            this.clans.send(player, "cl-saved");
        }
    }

    // ------------------------------------------------------------------ a challenge

    void challenge(Player player, Clan other, BigDecimal amount) {
        Clan clan = this.boss(player, this.on());
        if (clan == null) {
            return;
        }
        String group = this.clans.group(player.getUniqueId());
        if (this.maps().stream().noneMatch(group::equalsIgnoreCase)) {
            this.clans.send(player, "cl-war-maps", "%maps%", String.join(", ", this.maps().stream().map(map -> this.plugin.groupDisplayName(map, player)).toList()));
            return;
        }
        if (clan.id.equals(other.id) || this.allied(clan, other)) {
            this.clans.send(player, "cl-war-ally");
            return;
        }
        Currency currency = this.clans.primary0();
        BigDecimal stake = currency.scale(amount);
        BigDecimal min = this.money("min-stake", "10000");
        BigDecimal max = this.money("max-stake", "1000000");
        if (stake.compareTo(min) < 0 || stake.compareTo(max) > 0) {
            this.clans.send(player, "cl-war-stake", "%min%", currency.format(min), "%max%", currency.format(max));
            return;
        }
        if (clan.frozen || other.frozen) {
            this.clans.send(player, "cl-frozen");
            return;
        }
        long now = System.currentTimeMillis();
        long young = this.hours("new-clan-hours", 72);
        if (now - other.created < young || now - clan.created < young) {
            this.clans.send(player, "cl-war-young", "%time%", Feature.duration(young - (now - Math.max(other.created, clan.created))));
            return;
        }
        if (this.current(clan.id, group) != null || this.current(other.id, group) != null) {
            this.clans.send(player, "cl-war-busy");
            return;
        }
        for (War war : this.wars.values()) {
            if (!war.has(clan.id) || !war.has(other.id) || war.until <= now) {
                continue;
            }
            if (war.state.equals("done")) {
                this.clans.send(player, "cl-war-again", "%time%", Feature.duration(war.until - now));
                return;
            }
            if (war.state.equals("ask")) {
                this.clans.send(player, war.b.equals(clan.id) ? "cl-war-answer-first" : "cl-war-asked");
                return;
            }
        }
        if (this.clans.bank(clan, group).compareTo(stake) < 0) {
            this.clans.send(player, "clan-not-enough", "%balance%", currency.format(this.clans.bank(clan, group)));
            return;
        }
        War war = new War();
        war.id = Long.toString(now, 36) + Integer.toString(java.util.concurrent.ThreadLocalRandom.current().nextInt(1296), 36);
        war.a = clan.id;
        war.b = other.id;
        war.nameA = clan.name;
        war.nameB = other.name;
        war.group = group;
        war.stake = stake;
        war.until = now + this.hours("ask-hours", 24);
        if (!this.wars.add(war.id, war)) {
            this.clans.send(player, "cl-error");
            return;
        }
        this.clans.tellClan(clan, "cl-war-sent", "%player%", player.getName(), "%clan%", other.name, "%stake%", currency.format(stake));
        this.clans.tellClan(other, "cl-war-ask", "%clan%", clan.name, "%tag%", clan.tag, "%stake%", currency.format(stake), "%map%", NetworkSync.map(group),
                "%time%", Feature.duration(war.until - now));
    }

    /** Ответ на вызов или отзыв своего (в фоне). / Answer a challenge or take back your own (background). */
    void answer(Player player, War war, boolean yes) {
        Clan clan = this.boss(player, this.on());
        if (clan == null || !war.has(clan.id)) {
            return;
        }
        Clan one = this.clans.byId(war.a);
        Clan two = this.clans.byId(war.b);
        if (!yes || one == null || two == null) {
            if (this.wars.take(war.id, w -> w.state.equals("ask")) != null) {
                this.tellBoth(war, war.a.equals(clan.id) ? "cl-war-taken-back" : "cl-war-refused", "%clan%", clan.name);
            }
            return;
        }
        if (!war.b.equals(clan.id)) {
            return;
        }
        if (this.current(war.a, war.group) != null || this.current(war.b, war.group) != null) {
            this.clans.send(player, "cl-war-busy");
            return;
        }
        Currency currency = this.clans.primary0();
        // сначала деньги обоих, потом запись: на половине пути всё возвращается / both stakes first, then the record; half-way — all back
        if (!this.clans.spend(two, war.group, war.stake, player.getName(), "war-stake", one.name)) {
            this.clans.send(player, "clan-not-enough", "%balance%", currency.format(this.clans.bank(two, war.group)));
            return;
        }
        if (!this.clans.spend(one, war.group, war.stake, "", "war-stake", two.name)) {
            this.clans.income(two, war.group, war.stake, "refund", "");
            this.clans.send(player, "cl-war-poor", "%clan%", one.name);
            return;
        }
        long now = System.currentTimeMillis();
        War done = this.wars.change(war.id, w -> {
            if (!w.state.equals("ask")) {
                return false;
            }
            w.state = "prep";
            w.until = now + this.hours("prepare-hours", 24);
            w.rosterA = String.join(",", one.members.keySet().stream().map(UUID::toString).toList());
            w.rosterB = String.join(",", two.members.keySet().stream().map(UUID::toString).toList());
            return true;
        });
        if (done == null) {
            this.clans.income(two, war.group, war.stake, "refund", "");
            this.clans.income(one, war.group, war.stake, "refund", "");
            this.clans.send(player, "cl-error");
            return;
        }
        this.clans.sayMap(war.group, "cl-war-start", "%a%", one.name, "%b%", two.name, "%stake%", currency.format(war.stake.add(war.stake)),
                "%time%", Feature.duration(this.hours("prepare-hours", 24)));
    }

    void surrender(Player player) {
        Clan clan = this.boss(player, this.on());
        War war = clan == null ? null : this.current(clan.id, null);
        if (war == null) {
            if (clan != null) {
                this.clans.send(player, "cl-war-none");
            }
            return;
        }
        this.clans.menus.confirm(player, "cl-war-surrender-ask", () -> this.plugin.tasks().async(() -> this.finish(war, war.enemy(clan.id), "surrender")),
                "%stake%", this.clans.primary0().format(war.stake), "%clan%", war.enemyName(clan.id));
    }

    // ------------------------------------------------------------------ the fight

    @EventHandler(priority = EventPriority.MONITOR)
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Player killer = victim.getKiller();
        if (killer == null || !this.on() || killer.getUniqueId().equals(victim.getUniqueId())) {
            return;
        }
        Clan own = this.clans.clanOf(killer.getUniqueId());
        Clan enemy = this.clans.clanOf(victim.getUniqueId());
        if (own == null || enemy == null || own == enemy) {
            return;
        }
        War war = this.current(own.id, this.plugin.service().groupOfWorld(victim.getWorld().getName()));
        if (war == null || !war.state.equals("fight") || !war.has(enemy.id)) {
            return;
        }
        UUID by = killer.getUniqueId();
        UUID who = victim.getUniqueId();
        boolean first = war.a.equals(own.id);
        if (!(first ? war.rosterA : war.rosterB).contains(by.toString()) || !(first ? war.rosterB : war.rosterA).contains(who.toString())) {
            this.clans.send(killer, "cl-war-roster");
            return;
        }
        long now = System.currentTimeMillis();
        long wait = (long) (this.cfg().getDouble("same-victim-minutes", 10) * 60_000L);
        this.victims.values().removeIf(at -> now - at > wait);
        if (this.victims.putIfAbsent(own.id + ">" + who, now) != null) {
            return;
        }
        this.plugin.tasks().async(() -> {
            if (this.plugin.extras().altGuard().sameIp(by, who)) {
                return;
            }
            War done = this.wars.change(war.id, w -> {
                if (!w.state.equals("fight")) {
                    return false;
                }
                if (first) {
                    w.scoreA++;
                } else {
                    w.scoreB++;
                }
                return true;
            });
            if (done == null) {
                return;
            }
            this.tellBoth(done, "cl-war-point", "%player%", killer.getName(), "%victim%", victim.getName(), "%a%", done.nameA, "%b%", done.nameB,
                    "%score%", done.scoreA + ":" + done.scoreB);
            if (Math.max(done.scoreA, done.scoreB) >= this.goal()) {
                this.finish(done, done.scoreA > done.scoreB ? done.a : done.b, "points");
            }
        });
    }

    private void tellBoth(War war, String key, Object... placeholders) {
        for (String id : List.of(war.a, war.b)) {
            Clan clan = this.clans.byId(id);
            if (clan != null) {
                this.clans.tellClan(clan, key, placeholders);
            }
        }
    }

    /** Закончить войну; winner = null — ничья. / Finish the war; winner = null — a draw. */
    void finish(War war, String winner, String reason) {
        long now = System.currentTimeMillis();
        War done = this.wars.change(war.id, w -> {
            if (!w.live()) {
                return false;
            }
            w.state = "done";
            w.winner = winner == null ? "" : winner;
            w.until = now + this.hours("again-hours", 72);
            return true;
        });
        if (done == null) {
            return;
        }
        Currency currency = this.clans.primary0();
        Clan a = this.clans.byId(done.a);
        Clan b = this.clans.byId(done.b);
        if (winner == null) {
            for (Clan clan : new Clan[] {a, b}) {
                if (clan != null) {
                    this.clans.income(clan, done.group, done.stake, "war-back", "");
                }
            }
            this.clans.sayMap(done.group, reason.equals("wipe") ? "cl-war-stopped" : "cl-war-draw", "%a%", done.nameA, "%b%", done.nameB, "%score%", done.scoreA + ":" + done.scoreB);
            return;
        }
        Clan win = winner.equals(done.a) ? a : b;
        Clan lose = winner.equals(done.a) ? b : a;
        BigDecimal both = done.stake.add(done.stake);
        BigDecimal tax = currency.scale(Feature.percent(both, this.money("tax-percent", "5")));
        if (win != null) {
            this.clans.income(win, done.group, both.subtract(tax), "war-win", done.enemyName(winner));
            this.clans.clans.change(win.id, c -> c.wins.merge(done.group, 1L, Long::sum) > 0);
        }
        if (tax.signum() > 0) {
            this.plugin.extras().treasury().collect("clan-wars", currency, currency.storageGroup(done.group), tax, done.nameA + " - " + done.nameB);
        }
        if (lose != null) {
            this.clans.clans.change(lose.id, c -> c.losses.merge(done.group, 1L, Long::sum) > 0);
        }
        this.clans.dropTops();
        this.clans.sayMap(done.group, "cl-war-won", "%clan%", winner.equals(done.a) ? done.nameA : done.nameB, "%enemy%", done.enemyName(winner),
                "%score%", winner.equals(done.a) ? done.scoreA + ":" + done.scoreB : done.scoreB + ":" + done.scoreA, "%prize%", currency.format(both.subtract(tax)),
                "%how%", reason.equals("surrender") ? "⚑" : "");
        this.plugin.audit("Clan war " + done.nameA + " - " + done.nameB + " " + done.scoreA + ":" + done.scoreB + " (" + reason + "), stake " + done.stake.toPlainString());
    }

    void minute() {
        if (!this.clans.primary()) {
            return;
        }
        long now = System.currentTimeMillis();
        for (War war : this.wars.values()) {
            if (war.until > now) {
                continue;
            }
            switch (war.state) {
                case "ask" -> {
                    if (this.wars.take(war.id, w -> w.state.equals("ask") && w.until <= now) != null) {
                        this.tellBoth(war, "cl-war-expired", "%a%", war.nameA, "%b%", war.nameB);
                    }
                }
                case "prep" -> {
                    if (this.wars.change(war.id, w -> {
                        if (!w.state.equals("prep") || w.until > now) {
                            return false;
                        }
                        w.state = "fight";
                        w.until = now + this.hours("fight-hours", 72);
                        return true;
                    }) != null) {
                        this.clans.sayMap(war.group, "cl-war-fight", "%a%", war.nameA, "%b%", war.nameB, "%goal%", String.valueOf(this.goal()),
                                "%time%", Feature.duration(this.hours("fight-hours", 72)));
                    }
                }
                case "fight" -> this.finish(war, war.scoreA == war.scoreB ? null : war.scoreA > war.scoreB ? war.a : war.b, "time");
                default -> this.wars.take(war.id, w -> w.state.equals("done") && w.until <= now);
            }
        }
    }

    /** Клан распустили: война проиграна, союзы сняты. Вызывать до раздела казны. / Disbanded: the war is lost, alliances end. Before the bank is shared. */
    void clanGone(String id) {
        for (War war : this.wars.values()) {
            if (war.has(id)) {
                if (war.live()) {
                    this.finish(war, war.enemy(id), "disband");
                } else {
                    this.wars.take(war.id);
                }
            }
        }
        for (Clan other : this.clans.clans.values()) {
            if (other.allies.containsKey(id) || other.allyAsks.containsKey(id)) {
                this.clans.clans.change(other.id, c -> c.allies.remove(id) != null | c.allyAsks.remove(id) != null);
            }
        }
    }

    /** Вайп карты: войны на ней прекращаются, ставки возвращаются до обнуления. / A map's wipe: its wars stop, stakes go back before the reset. */
    void wiped(List<String> maps) {
        for (War war : this.wars.values()) {
            if (war.live() && maps.stream().anyMatch(war.group::equalsIgnoreCase)) {
                this.finish(war, null, "wipe");
            }
        }
    }

    /** Строка войны для меню и голограммы. / A war's line for menus and holograms. */
    String line(War war, String language) {
        int total = war.scoreA + war.scoreB;
        String bar = total == 0 ? "&7" + ("▰".repeat(5)) + "&8" + "▰".repeat(5) : "&a" + "▰".repeat((int) Math.round(10.0 * war.scoreA / total)) + "&c"
                + "▰".repeat(10 - (int) Math.round(10.0 * war.scoreA / total));
        long left = Math.max(0, war.until - System.currentTimeMillis());
        return "&f" + war.nameA + " &a" + war.scoreA + " " + bar + " &c" + war.scoreB + " &f" + war.nameB + " &8• &7"
                + this.plugin.lang().raw(language, "cl-war-state-" + war.state, "%time%", Feature.duration(left));
    }

    List<String> lines(String group, int size, String language) {
        List<String> out = new ArrayList<>();
        if (this.on()) {
            for (War war : this.live(group)) {
                if (out.size() < size) {
                    out.add(Text.color(this.line(war, language)));
                }
            }
        }
        return out;
    }

    /** Кто сейчас союзник по чату: свой клан и союзные. / Who hears the alliance chat: the own clan and allied ones. */
    List<Clan> circle(Clan clan) {
        List<Clan> out = new ArrayList<>(List.of(clan));
        for (String id : clan.allies.keySet()) {
            Clan ally = this.clans.byId(id);
            if (this.allied(clan, ally)) {
                out.add(ally);
            }
        }
        return out;
    }

    static int online(List<Clan> circle) {
        return (int) circle.stream().flatMap(c -> c.members.keySet().stream()).filter(uuid -> Bukkit.getPlayer(uuid) != null).count();
    }
}

package com.igrobar.ibeconomy.extra;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 1.5.2: один клан: состав, роли, уровень, дома, вклады. Общий на весь сервер (и на всю сеть).
 * 1.5.2: one clan: members, roles, level, homes, contributions. One for the whole server (and the whole network).
 */
final class Clan {
    /** Роли по старшинству. / Roles, lowest first. */
    static final List<String> ROLES = List.of("novice", "member", "officer", "deputy", "leader");
    /** Что можно разрешить роли. / What a role may be allowed. */
    static final List<String> PERMS = List.of("vault", "invite", "kick", "withdraw", "sethome", "settings", "roles", "upgrade");

    static final class Member {
        String name = "?";
        String role = "novice";
        long joined;
        long seen;
        /** Опыт, который игрок принёс клану. / XP the player brought. */
        long xp;
        String xpDay = "";
        int xpToday;
        String tookDay = "";
        /** Снято из казны сегодня по картам. / Taken from the bank today, per map. */
        final Map<String, BigDecimal> took = new ConcurrentHashMap<>();
        /** Вложено за всё время: карта → деньги, "*" — донат-валюта. / Put in overall: map → money, "*" — donation currency. */
        final Map<String, BigDecimal> given = new ConcurrentHashMap<>();
        /** Когда следующий взнос на карте. / When the next fee is due on a map. */
        final Map<String, Long> fee = new ConcurrentHashMap<>();
        /** 1.5.4: до какого времени молчит в чате клана. / Muted in the clan chat until. */
        long muted;
    }

    String id;
    String name = "";
    String tag = "";
    /** Стиль тега из clans.yml. / Tag style from clans.yml. */
    String style = "";
    String icon = "";
    String desc = "";
    /** 1.5.4: правила клана, строки через «;». / The clan rules, lines split by ";". */
    String rules = "";
    /** open | request | invite. */
    String join = "request";
    UUID leader;
    long created;
    long xp;
    boolean friendlyFire;
    boolean frozen;
    /** Процент с заработка в казну. / Percent of earnings for the bank. */
    int percent;
    /** Сколько игроков убили участники: карта → число. / Players killed by members: map → count. */
    final Map<String, Long> kills = new ConcurrentHashMap<>();
    /** Взнос раз в неделю: карта → сумма. / The weekly fee: map → amount. */
    final Map<String, BigDecimal> fees = new ConcurrentHashMap<>();
    /** «карта#номер» → точка дома. / "map#number" → the home point. */
    final Map<String, String> homes = new ConcurrentHashMap<>();
    /** Куплено за донат-валюту: style:…, icon, home. / Bought for donation currency. */
    final Set<String> owned = ConcurrentHashMap.newKeySet();
    /** Свои названия ролей. / Custom role names. */
    final Map<String, String> roleNames = new ConcurrentHashMap<>();
    /** «роль.право» → да/нет; «роль.limit» хранится в limits. / "role.permission" → yes/no. */
    final Map<String, Boolean> perms = new ConcurrentHashMap<>();
    /** Дневной лимит снятия по ролям; нет — из clans.yml. / Daily withdraw limits by role; absent — from clans.yml. */
    final Map<String, BigDecimal> limits = new ConcurrentHashMap<>();
    // 1.5.3
    /** Победы и поражения в войнах по картам. / Wars won and lost per map. */
    final Map<String, Long> wins = new ConcurrentHashMap<>();
    final Map<String, Long> losses = new ConcurrentHashMap<>();
    /** Усилитель карты: «множитель;до». / The map's booster: "multiplier;until". */
    final Map<String, String> boosts = new ConcurrentHashMap<>();
    /** Союзники: клан → с какого времени. / Allies: clan → since when. */
    final Map<String, Long> allies = new ConcurrentHashMap<>();
    /** Кто предложил союз: клан → до какого времени ждём. / Who offered an alliance: clan → valid until. */
    final Map<String, Long> allyAsks = new ConcurrentHashMap<>();
    /** Карта → когда снова можно ставить базу. / Map → when a base may be placed again. */
    final Map<String, Long> baseAgain = new ConcurrentHashMap<>();
    /** «карта#роль» → зарплата. / "map#role" → salary. */
    final Map<String, BigDecimal> salaries = new ConcurrentHashMap<>();
    /** Карта → следующая выплата. / Map → the next payday. */
    final Map<String, Long> payday = new ConcurrentHashMap<>();
    final Map<UUID, Member> members = new ConcurrentHashMap<>();
    /** Заявки: игрок → ник. / Requests: player → name. */
    final Map<UUID, String> requests = new ConcurrentHashMap<>();
    /** Приглашения: игрок → до какого времени. / Invitations: player → until when. */
    final Map<UUID, Long> invites = new ConcurrentHashMap<>();

    Member member(UUID uuid) {
        return uuid == null ? null : this.members.get(uuid);
    }

    static int rank(String role) {
        return Math.max(0, ROLES.indexOf(role));
    }

    int rank(UUID uuid) {
        Member member = this.member(uuid);
        return member == null ? -1 : rank(member.role);
    }

    String leaderName() {
        Member member = this.member(this.leader);
        return member == null ? "?" : member.name;
    }

    long kills(String group) {
        return "*".equals(group) ? this.kills.values().stream().mapToLong(Long::longValue).sum() : this.kills.getOrDefault(group, 0L);
    }

    long wins(String group) {
        return "*".equals(group) ? this.wins.values().stream().mapToLong(Long::longValue).sum() : this.wins.getOrDefault(group, 0L);
    }

    /** Счёт клана (казна по картам и донат-валюта). / The clan's account (bank per map and donation currency). */
    UUID account() {
        return Clans.accountId("id:" + this.id);
    }

    // ------------------------------------------------------------------ text

    private static String amounts(Map<String, BigDecimal> map) {
        List<String> out = new ArrayList<>();
        map.forEach((key, value) -> out.add(key + ">" + value.toPlainString()));
        return String.join(",", out);
    }

    private static void amounts(String text, Map<String, BigDecimal> to) {
        for (String part : text.split(",")) {
            int cut = part.lastIndexOf('>');
            if (cut > 0) {
                to.put(part.substring(0, cut), new BigDecimal(part.substring(cut + 1)));
            }
        }
    }

    static String write(Clan clan) {
        List<Object> out = new ArrayList<>(List.of("name", clan.name, "tag", clan.tag, "style", clan.style, "icon", clan.icon, "desc", clan.desc, "rules", clan.rules,
                "join", clan.join, "leader", clan.leader, "created", clan.created, "xp", clan.xp, "ff", clan.friendlyFire, "frozen", clan.frozen,
                "percent", clan.percent));
        out.addAll(List.of("owned", String.join(",", clan.owned), "fees", amounts(clan.fees), "limits", amounts(clan.limits)));
        clan.kills.forEach((group, count) -> out.addAll(List.of("k." + group, count)));
        clan.wins.forEach((group, count) -> out.addAll(List.of("w." + group, count)));
        clan.losses.forEach((group, count) -> out.addAll(List.of("l." + group, count)));
        clan.boosts.forEach((group, text) -> out.addAll(List.of("b." + group, text)));
        clan.allies.forEach((id, since) -> out.addAll(List.of("a." + id, since)));
        clan.allyAsks.forEach((id, until) -> out.addAll(List.of("q." + id, until)));
        clan.baseAgain.forEach((group, at) -> out.addAll(List.of("z." + group, at)));
        clan.salaries.forEach((key, amount) -> out.addAll(List.of("s." + key, amount.toPlainString())));
        clan.payday.forEach((group, at) -> out.addAll(List.of("t." + group, at)));
        clan.homes.forEach((key, point) -> out.addAll(List.of("h." + key, point)));
        clan.roleNames.forEach((role, name) -> out.addAll(List.of("n." + role, name)));
        clan.perms.forEach((key, on) -> out.addAll(List.of("p." + key, on)));
        clan.requests.forEach((uuid, name) -> out.addAll(List.of("r." + uuid, name)));
        clan.invites.forEach((uuid, until) -> out.addAll(List.of("i." + uuid, until)));
        clan.members.forEach((uuid, m) -> {
            List<String> fee = new ArrayList<>();
            m.fee.forEach((group, at) -> fee.add(group + ">" + at));
            out.addAll(List.of("m." + uuid, String.join(";", m.role, m.name, String.valueOf(m.joined), String.valueOf(m.seen), String.valueOf(m.xp), m.xpDay,
                    String.valueOf(m.xpToday), m.tookDay, amounts(m.took), amounts(m.given), String.join(",", fee), String.valueOf(m.muted))));
        });
        return Fields.write(out.toArray());
    }

    static Clan read(String id, String text) {
        try {
            Fields f = Fields.read(text);
            Clan clan = new Clan();
            clan.id = id;
            clan.name = f.get("name", id);
            clan.tag = f.get("tag", id);
            clan.style = f.get("style", "");
            clan.icon = f.get("icon", "");
            clan.desc = f.get("desc", "");
            clan.rules = f.get("rules", "");
            clan.join = f.get("join", "request");
            clan.leader = f.uuid("leader");
            clan.created = f.number("created");
            clan.xp = f.number("xp");
            clan.friendlyFire = f.flag("ff");
            clan.frozen = f.flag("frozen");
            clan.percent = (int) f.number("percent");
            for (String one : f.get("owned", "").split(",")) {
                if (!one.isBlank()) {
                    clan.owned.add(one);
                }
            }
            amounts(f.get("fees", ""), clan.fees);
            amounts(f.get("limits", ""), clan.limits);
            for (String key : f.keys()) {
                if (key.length() < 3 || key.charAt(1) != '.') {
                    continue;
                }
                String rest = key.substring(2);
                switch (key.charAt(0)) {
                    case 'k' -> clan.kills.put(rest, f.number(key));
                    case 'w' -> clan.wins.put(rest, f.number(key));
                    case 'l' -> clan.losses.put(rest, f.number(key));
                    case 'b' -> clan.boosts.put(rest, f.get(key));
                    case 'a' -> clan.allies.put(rest, f.number(key));
                    case 'q' -> clan.allyAsks.put(rest, f.number(key));
                    case 'z' -> clan.baseAgain.put(rest, f.number(key));
                    case 's' -> clan.salaries.put(rest, new BigDecimal(f.get(key)));
                    case 't' -> clan.payday.put(rest, f.number(key));
                    case 'h' -> clan.homes.put(rest, f.get(key));
                    case 'n' -> clan.roleNames.put(rest, f.get(key));
                    case 'p' -> clan.perms.put(rest, f.flag(key));
                    case 'r' -> clan.requests.put(UUID.fromString(rest), f.get(key));
                    case 'i' -> clan.invites.put(UUID.fromString(rest), f.number(key));
                    case 'm' -> {
                        String[] p = f.get(key).split(";", -1);
                        Member m = new Member();
                        m.role = ROLES.contains(p[0]) ? p[0] : "novice";
                        m.name = p[1];
                        m.joined = Long.parseLong(p[2]);
                        m.seen = Long.parseLong(p[3]);
                        m.xp = Long.parseLong(p[4]);
                        m.xpDay = p[5];
                        m.xpToday = Integer.parseInt(p[6]);
                        m.tookDay = p[7];
                        amounts(p[8], m.took);
                        amounts(p[9], m.given);
                        for (String part : p[10].split(",")) {
                            int cut = part.lastIndexOf('>');
                            if (cut > 0) {
                                m.fee.put(part.substring(0, cut), Long.parseLong(part.substring(cut + 1)));
                            }
                        }
                        m.muted = p.length > 11 && !p[11].isBlank() ? Long.parseLong(p[11]) : 0;
                        clan.members.put(UUID.fromString(rest), m);
                    }
                    default -> {
                    }
                }
            }
            return clan.leader == null ? null : clan;
        } catch (RuntimeException exception) {
            return null;
        }
    }
}

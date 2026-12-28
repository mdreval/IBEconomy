package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.storage.Rows;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Зал славы: перед вайпом карты (/ibe reset) топ этой карты сохраняется как сезон, а перед вайпом делается резервная копия.
 * Hall of fame: before a map wipe (/ibe reset) the map's top is saved as a season, and a backup is made first.
 * Запись: uuid — игрок, amount — баланс, extra = "сезон;место;ник". / Record: extra = "season;place;name".
 */
public final class Seasons extends Feature {
    static final String KIND = "season";

    public Seasons(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "seasons";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    private static String metaKey(Currency currency, String group) {
        return "season:" + currency.id() + ":" + group;
    }

    /** Номер последнего сохранённого сезона (0 — ещё не было). / Last saved season number. */
    public int last(Currency currency, String group) {
        try {
            return (int) number(this.storage().getMeta(metaKey(currency, group)), 0);
        } catch (SQLException exception) {
            return 0;
        }
    }

    /** Резервная копия всех балансов перед вайпом. / Backup of all balances before a wipe. */
    public String backupBeforeWipe() {
        if (!this.enabled || !this.config.getBoolean("backup-before-wipe", true) || this.plugin.backups() == null) {
            return null;
        }
        try {
            return this.plugin.backups().export().getName();
        } catch (Exception exception) {
            this.plugin.getLogger().warning("Backup before wipe failed: " + exception.getMessage());
            return null;
        }
    }

    /**
     * Сохранить топ карты как новый сезон. Возвращает номер сезона или 0.
     * Save the map's top as a new season. Returns the season number or 0.
     */
    public int archive(Currency currency, String group) {
        if (!this.enabled) {
            return 0;
        }
        int keep = Math.max(1, this.config.getInt("keep-top", 10));
        this.plugin.top().refresh(currency, group);
        List<Rows.Top> top = this.plugin.top().top(currency, group);
        if (top.isEmpty()) {
            return 0;
        }
        try {
            int season = this.last(currency, group) + 1;
            for (int i = 0; i < Math.min(keep, top.size()); i++) {
                Rows.Top row = top.get(i);
                this.storage().addRecord(KIND, row.uuid(), group, currency.id(), row.balance(), season + ";" + (i + 1) + ";" + row.name(), 0L);
            }
            this.storage().setMeta(metaKey(currency, group), String.valueOf(season));
            this.counted = 0;
            return season;
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Seasons: " + exception.getMessage());
            return 0;
        }
    }

    /** Строка сезона: место, ник, баланс. / A season row. */
    public record Place(int place, UUID uuid, String name, java.math.BigDecimal balance) {
    }

    public List<Place> season(Currency currency, String group, int season) {
        List<Place> places = new ArrayList<>();
        try {
            for (Rows.Record record : this.storage().records(KIND, null)) {
                if (!group.equals(record.group()) || !currency.id().equals(record.currency()) || record.extra() == null) {
                    continue;
                }
                String[] parts = record.extra().split(";", 3);
                if (parts.length == 3 && parts[0].equals(String.valueOf(season))) {
                    places.add(new Place((int) number(parts[1], 0), record.uuid(), parts[2], record.amount()));
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Seasons: " + exception.getMessage());
        }
        places.sort(Comparator.comparingInt(Place::place));
        return places;
    }

    /** 1.5.2: медали игрока за все сезоны на всех картах. / A player's medals for all seasons on every map. */
    public static final class Medals {
        String name = "";
        long named;
        final int[] places = new int[3];
    }

    private List<Medals> medals = List.of();
    private int played;
    private long counted;

    /** 1.5.2: зал славы всего сервера: кто больше раз был 1-м, 2-м, 3-м. / The whole server's hall of fame: most 1st, 2nd, 3rd places. */
    synchronized List<Medals> medals() {
        long now = System.currentTimeMillis();
        if (now - this.counted < 30_000L) {
            return this.medals;
        }
        this.counted = now;
        java.util.Map<UUID, Medals> players = new java.util.HashMap<>();
        java.util.Set<String> seasons = new java.util.HashSet<>();
        String primary = this.plugin.service().currencyManager().primary().id();
        try {
            for (Rows.Record record : this.storage().records(KIND, null)) {
                String[] parts = record.extra() == null ? new String[0] : record.extra().split(";", 3);
                if (parts.length < 3 || !primary.equals(record.currency())) {
                    continue;
                }
                seasons.add(record.group() + ";" + parts[0]);
                int place = (int) number(parts[1], 0);
                if (place < 1 || place > 3) {
                    continue;
                }
                Medals own = players.computeIfAbsent(record.uuid(), uuid -> new Medals());
                own.places[place - 1]++;
                if (record.created() >= own.named) {
                    own.named = record.created();
                    own.name = parts[2]; // последний ник / the latest name
                }
            }
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("Seasons: " + exception.getMessage());
            return this.medals;
        }
        List<Medals> sorted = new ArrayList<>(players.values());
        sorted.sort(Comparator.<Medals>comparingInt(m -> -m.places[0]).thenComparingInt(m -> -m.places[1]).thenComparingInt(m -> -m.places[2]).thenComparing(m -> m.name));
        this.played = seasons.size();
        this.medals = List.copyOf(sorted);
        return this.medals;
    }

    private String medalText(String language, Medals row) {
        return this.plugin.lang().raw(language, "hof-medals", "%gold%", String.valueOf(row.places[0]), "%silver%", String.valueOf(row.places[1]),
                "%bronze%", String.valueOf(row.places[2]));
    }

    private void showServer(CommandSender sender) {
        this.plugin.tasks().async(() -> {
            List<Medals> rows = this.medals();
            if (rows.isEmpty()) {
                this.send(sender, "hof-empty", "%map%", this.plugin.lang().get(sender, "holo-server"));
                return;
            }
            this.send(sender, "hof-server-title", "%seasons%", String.valueOf(this.played));
            for (int i = 0; i < Math.min(10, rows.size()); i++) {
                this.raw(sender, "hof-line", "%place%", String.valueOf(i + 1), "%player%", rows.get(i).name,
                        "%balance%", this.medalText(this.plugin.lang().languageOf(sender), rows.get(i)));
            }
        });
    }

    @Override
    public List<BaseCommand> commands() {
        Seasons seasons = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("halloffame"), this.commandAliases(List.of("hof", "seasons")), "ibeconomy.halloffame") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (args.length == 0 && Windows.show(this.plugin, sender, "halloffame", "")) {
                    return; // 1.5.7
                }
                seasons.show(sender, label, args, null);
            }
        });
    }

    /**
     * Показать сезон: аргументы — карта, номер сезона, валюта в любом порядке. Тоже работает /baltop <карта> season [номер].
     * Show a season: args — map, season number, currency in any order. /baltop <map> season [number] works too.
     */
    public void show(CommandSender sender, String label, String[] args, Currency fixed) {
        Currency currency = fixed == null ? this.plugin.service().currencyManager().primary() : fixed;
        String group = sender instanceof Player player ? this.plugin.service().groupOf(player.getUniqueId()) : null;
        int season = 0;
        for (String arg : args) {
            if (this.plugin.service().groups().server(arg)) {
                this.showServer(sender); // 1.5.2: /halloffame all — весь сервер / the whole server
                return;
            }
            if (arg.equalsIgnoreCase("season") || arg.equalsIgnoreCase("hof") || arg.equalsIgnoreCase("text") || arg.equalsIgnoreCase("-text")) {
                continue;
            }
            Currency asCurrency = this.plugin.service().currencyManager().get(arg);
            if (asCurrency != null && fixed == null) {
                currency = asCurrency;
                continue;
            }
            long number = number(arg, -1);
            if (number > 0) {
                season = (int) number;
                continue;
            }
            String resolved = this.plugin.service().groups().resolve(arg);
            if (resolved != null) {
                group = resolved;
            }
        }
        if (group == null) {
            this.send(sender, "hof-usage", "%label%", label);
            return;
        }
        Currency chosen = currency;
        String storage = currency.storageGroup(group);
        int wanted = season;
        this.plugin.tasks().async(() -> {
            int last = this.last(chosen, storage);
            if (last == 0) {
                this.send(sender, "hof-empty", "%map%", this.mapName(chosen, storage, sender));
                return;
            }
            int shown = wanted <= 0 || wanted > last ? last : wanted;
            this.send(sender, "hof-title", "%map%", this.mapName(chosen, storage, sender), "%season%", String.valueOf(shown),
                    "%seasons%", String.valueOf(last), "%currency%", chosen.namePlural());
            for (Place place : this.season(chosen, storage, shown)) {
                this.raw(sender, "hof-line", "%place%", String.valueOf(place.place()), "%player%", place.name(),
                        "%balance%", chosen.format(place.balance()));
            }
            if (last > 1) {
                this.raw(sender, "hof-more", "%label%", label, "%seasons%", String.valueOf(last));
            }
        });
    }

    /**
     * %ibeco_season_<карта>% — номер последнего сезона; %ibeco_hof_<карта>_<место>_name|value[_formatted|_short]% — прошлый сезон.
     * %ibeco_season_<map>% — last season number; %ibeco_hof_<map>_<place>_name|value% — the last season.
     */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        Currency currency = this.plugin.service().currencyManager().primary();
        if (params.startsWith("season_")) {
            String map = params.substring("season_".length());
            if (this.plugin.service().groups().server(map)) {
                this.medals();
                return String.valueOf(this.played);
            }
            String group = this.plugin.service().groups().resolve(map);
            return group == null ? "0" : String.valueOf(this.last(currency, currency.storageGroup(group)));
        }
        if (!params.startsWith("hof_")) {
            return null;
        }
        String base = unstyled(params.substring("hof_".length()));
        int cut = base.lastIndexOf('_');
        if (cut < 0) {
            return "";
        }
        String field = base.substring(cut + 1);
        String rest = base.substring(0, cut);
        int cut2 = rest.lastIndexOf('_');
        if (cut2 < 0) {
            return "";
        }
        int place = (int) number(rest.substring(cut2 + 1), 0);
        if (place > 0 && this.plugin.service().groups().server(rest.substring(0, cut2))) {
            List<Medals> rows = this.medals();
            return place > rows.size() ? field.equals("name") ? "-" : "" : field.equals("name") ? rows.get(place - 1).name
                    : this.medalText(this.plugin.lang().languageOf(player == null ? null : player.getPlayer()), rows.get(place - 1));
        }
        String group = this.plugin.service().groups().resolve(rest.substring(0, cut2));
        if (group == null || place <= 0) {
            return "";
        }
        String storage = currency.storageGroup(group);
        int last = this.last(currency, storage);
        for (Place row : this.season(currency, storage, last)) {
            if (row.place() == place) {
                return field.equals("name") ? row.name() : style(currency, row.balance(), params);
            }
        }
        return "";
    }
}

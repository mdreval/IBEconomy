package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import com.igrobar.ibeconomy.command.BaseCommand;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * Экономические ивенты по расписанию (1.4.0): в заданные дни и часы действуют множители — деньги за мобов и руду,
 * продажа /sell, опыт заданий, скидка донат-магазина, бонус казино. Начало и конец объявляются в чате.
 * Scheduled economy events (1.4.0): on given days and hours multipliers apply — mob and ore money, /sell, quest XP,
 * a donation shop discount, a casino bonus. Start and end are announced in chat.
 */
public final class EconomyEvents extends Feature {
    record Event(String id, String name, Set<DayOfWeek> days, LocalTime from, LocalTime to, List<String> maps,
                 double earnings, double sell, double questXp, int shopDiscount, double casinoEdge) {
        boolean activeAt(LocalDateTime time) {
            if (!this.days.isEmpty() && !this.days.contains(time.getDayOfWeek())) {
                return false;
            }
            LocalTime now = time.toLocalTime();
            return this.from.isBefore(this.to) ? !now.isBefore(this.from) && now.isBefore(this.to) : !now.isBefore(this.from) || now.isBefore(this.to);
        }
    }

    private final Map<String, Event> events = new LinkedHashMap<>();
    private final Set<String> running = ConcurrentHashMap.newKeySet();

    public EconomyEvents(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "economy-events";
    }

    @Override
    protected void reloaded() {
        this.events.clear();
        ConfigurationSection list = this.config.getConfigurationSection("list");
        if (list == null) {
            return;
        }
        for (String id : list.getKeys(false)) {
            ConfigurationSection s = list.getConfigurationSection(id);
            if (s == null || !s.getBoolean("enabled", true)) {
                continue;
            }
            Set<DayOfWeek> days = new java.util.HashSet<>();
            for (String day : s.getStringList("days")) {
                DayOfWeek parsed = day(day);
                if (parsed != null) {
                    days.add(parsed);
                }
            }
            this.events.put(id, new Event(id, s.getString("name", id), days, time(s.getString("from", "00:00")), time(s.getString("to", "23:59")),
                    s.getStringList("maps"), s.getDouble("earnings-multiplier", 1), s.getDouble("sell-multiplier", 1), s.getDouble("quest-xp-multiplier", 1),
                    s.getInt("shop-discount", 0), s.getDouble("casino-edge-minus", 0)));
        }
    }

    static DayOfWeek day(String text) {
        String t = text.trim().toUpperCase(Locale.ROOT);
        for (DayOfWeek day : DayOfWeek.values()) {
            if (day.name().startsWith(t) && t.length() >= 2) {
                return day;
            }
        }
        return null;
    }

    static LocalTime time(String text) {
        try {
            return LocalTime.parse(text.length() == 4 ? "0" + text : text);
        } catch (RuntimeException exception) {
            return LocalTime.MIDNIGHT;
        }
    }

    /** Ивенты, которые идут сейчас на этой карте (group == null — любые). / Events running now on this map. */
    List<Event> active(String group) {
        List<Event> out = new ArrayList<>();
        if (!this.enabled) {
            return out;
        }
        LocalDateTime now = LocalDateTime.now();
        for (Event event : this.events.values()) {
            if (event.activeAt(now) && (group == null || event.maps().isEmpty() || this.onMap(event.maps(), group))) {
                out.add(event);
            }
        }
        return out;
    }

    public double earningsMultiplier(String group) {
        return this.active(group).stream().mapToDouble(Event::earnings).max().orElse(1);
    }

    public double sellMultiplier(String group) {
        return this.active(group).stream().mapToDouble(Event::sell).max().orElse(1);
    }

    public double questXpMultiplier(String group) {
        return this.active(group).stream().mapToDouble(Event::questXp).max().orElse(1);
    }

    public int shopDiscount(String group) {
        return this.active(group).stream().mapToInt(Event::shopDiscount).max().orElse(0);
    }

    public double casinoEdgeMinus(String group) {
        return this.active(group).stream().mapToDouble(Event::casinoEdge).max().orElse(0);
    }

    /** Когда ближайший старт или конец (минуты до). / Minutes to the nearest start or end. */
    long minutesLeft(Event event) {
        LocalDateTime now = LocalDateTime.now();
        for (int minutes = 1; minutes <= 8 * 24 * 60; minutes++) {
            if (event.activeAt(now.plusMinutes(minutes)) != event.activeAt(now)) {
                return minutes;
            }
        }
        return -1;
    }

    @Override
    public void minute() {
        if (!this.enabled) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        for (Event event : this.events.values()) {
            boolean on = event.activeAt(now);
            if (on && this.running.add(event.id())) {
                this.broadcast("ev-start", event);
            } else if (!on && this.running.remove(event.id())) {
                this.broadcast("ev-end", event);
            }
        }
    }

    /**
     * Название ивента на языке игрока; без игрока (общая голограмма) — на языке сервера.
     * The event name in the player's language; without a player (a shared hologram) — in the server language.
     */
    String title(Event event, Player player) {
        String language = this.plugin.lang().languageOf(player);
        return com.igrobar.ibeconomy.util.Text.color(Traders.translate(event.name(), key -> this.plugin.lang().raw(language, key)));
    }

    private void broadcast(String key, Event event) {
        if (!this.config.getBoolean("announce", true)) {
            return;
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            String name = this.plugin.extras().shop().localize(event.name(), player);
            this.plugin.tasks().player(player, () -> this.send(player, key, "%event%", name, "%time%", duration(this.minutesLeft(event) * 60_000L)));
        }
    }

    @Override
    public List<BaseCommand> commands() {
        EconomyEvents events = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("events"), this.commandAliases(List.of("ecoevents")), "ibeconomy.events") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    events.show(player);
                } else {
                    events.chat(sender);
                }
            }
        });
    }

    /**
     * Список ивентов: click: chat — в чат, click: menu — в меню (голограмма, кнопка, /events).
     * The event list: click: chat — in chat, click: menu — in a menu (hologram, button, /events).
     */
    public void show(Player player) {
        if (this.plugin.extras().windows().on() || this.config.getString("click", "chat").equalsIgnoreCase("menu")) {
            this.menu(player);
        } else {
            this.chat(player);
        }
    }

    /** Все ивенты по порядку: сначала идущие, потом по времени до начала. / All events: running first, then by time to start. */
    List<Event> ordered() {
        List<Event> list = new ArrayList<>(this.events.values());
        LocalDateTime now = LocalDateTime.now();
        list.sort(java.util.Comparator.comparing((Event e) -> !e.activeAt(now)).thenComparingLong(this::minutesLeft));
        return list;
    }

    String status(Event event, CommandSender viewer) {
        boolean on = event.activeAt(LocalDateTime.now());
        return this.plugin.lang().get(viewer, on ? "ev-status-on" : "ev-status-off", "%time%", duration(this.minutesLeft(event) * 60_000L));
    }

    String schedule(Event event, CommandSender viewer) {
        String language = this.plugin.lang().languageOf(viewer);
        Locale locale = Locale.forLanguageTag(language);
        String days;
        if (event.days().isEmpty()) {
            days = this.plugin.lang().raw(language, "ev-everyday");
        } else {
            List<String> names = new ArrayList<>();
            for (DayOfWeek day : DayOfWeek.values()) {
                if (event.days().contains(day)) {
                    names.add(day.getDisplayName(java.time.format.TextStyle.SHORT, locale));
                }
            }
            days = String.join(", ", names);
        }
        String maps = "";
        if (!event.maps().isEmpty()) {
            List<String> names = new ArrayList<>();
            for (String map : event.maps()) {
                String resolved = this.plugin.service().groups().resolve(map);
                names.add(this.plugin.groupDisplayName(resolved == null ? map : resolved, viewer));
            }
            maps = String.join(", ", names);
        }
        return this.plugin.lang().get(viewer, maps.isEmpty() ? "ev-schedule" : "ev-schedule-maps", "%days%", days,
                "%from%", event.from().toString(), "%to%", event.to().toString(), "%maps%", maps);
    }

    List<String> bonuses(Event event, CommandSender viewer) {
        List<String> out = new ArrayList<>();
        if (event.earnings() != 1) {
            out.add(this.plugin.lang().get(viewer, "ev-bonus-earnings", "%value%", Auction.trim(event.earnings())));
        }
        if (event.sell() != 1) {
            out.add(this.plugin.lang().get(viewer, "ev-bonus-sell", "%value%", Auction.trim(event.sell())));
        }
        if (event.questXp() != 1) {
            out.add(this.plugin.lang().get(viewer, "ev-bonus-quest-xp", "%value%", Auction.trim(event.questXp())));
        }
        if (event.shopDiscount() > 0) {
            out.add(this.plugin.lang().get(viewer, "ev-bonus-shop", "%value%", String.valueOf(event.shopDiscount())));
        }
        if (event.casinoEdge() > 0) {
            out.add(this.plugin.lang().get(viewer, "ev-bonus-casino", "%value%", Auction.trim(event.casinoEdge())));
        }
        return out;
    }

    void chat(CommandSender viewer) {
        Player player = viewer instanceof Player p ? p : null;
        this.raw(viewer, "ev-list-title");
        if (this.events.isEmpty()) {
            this.raw(viewer, "ev-none");
            return;
        }
        for (Event event : this.ordered()) {
            viewer.sendMessage(this.plugin.lang().get(viewer, "ev-list-line", "%status%", this.status(event, viewer), "%event%", this.title(event, player)));
            viewer.sendMessage("  " + this.schedule(event, viewer));
            for (String bonus : this.bonuses(event, viewer)) {
                viewer.sendMessage("  " + bonus);
            }
        }
    }

    void menu(Player player) {
        List<Event> list = this.ordered();
        int rows = Math.max(1, Math.min(6, (list.size() + 8) / 9));
        Menu menu = new Menu(rows, this.plugin.lang().get(player, "ev-menu-title"));
        LocalDateTime now = LocalDateTime.now();
        for (int i = 0; i < list.size() && i < rows * 9; i++) {
            Event event = list.get(i);
            List<String> lore = new ArrayList<>();
            lore.add(this.status(event, player));
            lore.add(this.schedule(event, player));
            lore.addAll(this.bonuses(event, player));
            menu.set(i, Menu.item(event.activeAt(now) ? Material.FIREWORK_ROCKET : Material.CLOCK, this.title(event, player), lore), click -> {
            });
        }
        if (list.isEmpty()) {
            menu.set(4, Menu.item(Material.BARRIER, this.plugin.lang().get(player, "ev-none"), List.of()), click -> {
            });
        }
        menu.open(player);
    }

    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (!params.startsWith("event_")) {
            return null;
        }
        String group = player == null ? null : this.plugin.service().groupOf(player.getUniqueId());
        List<Event> active = this.active(group);
        Player online = player == null ? null : player.getPlayer();
        switch (params) {
            case "event_active":
                return active.isEmpty() ? "" : this.title(active.get(0), online);
            case "event_on":
                return String.valueOf(!active.isEmpty());
            case "event_left":
                return active.isEmpty() ? "" : duration(this.minutesLeft(active.get(0)) * 60_000L);
            case "event_next": {
                Event next = null;
                long best = Long.MAX_VALUE;
                for (Event event : this.events.values()) {
                    if (!event.activeAt(LocalDateTime.now())) {
                        long left = this.minutesLeft(event);
                        if (left > 0 && left < best) {
                            best = left;
                            next = event;
                        }
                    }
                }
                return next == null ? "" : this.title(next, online);
            }
            case "event_next_in": {
                long best = Long.MAX_VALUE;
                for (Event event : this.events.values()) {
                    if (!event.activeAt(LocalDateTime.now())) {
                        long left = this.minutesLeft(event);
                        if (left > 0) {
                            best = Math.min(best, left);
                        }
                    }
                }
                return best == Long.MAX_VALUE ? "" : duration(best * 60_000L);
            }
            default:
                return null;
        }
    }
}

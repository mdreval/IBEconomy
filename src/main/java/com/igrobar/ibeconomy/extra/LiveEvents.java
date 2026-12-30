package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.util.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * 1.6.0: окно «События» /mapevents: что идёт на этой карте и когда следующее; админ начинает и останавливает события командой.
 * 1.6.0: the "Events" window /mapevents: what is on on this map and when the next one is; an admin starts and stops events by command.
 */
public final class LiveEvents extends Feature {
    static final String ADMIN = "ibeconomy.mapevents.admin";

    public LiveEvents(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "map-events";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    @Override
    protected boolean enabledWithoutSection() {
        return true;
    }

    List<MapEvent> all() {
        Extras extras = this.plugin.extras();
        return List.of(extras.airdrop(), extras.secretTrader(), extras.contests(), extras.boss(), extras.deathChest());
    }

    MapEvent one(String kind) {
        return this.all().stream().filter(event -> event.kind().equalsIgnoreCase(kind)).findFirst().orElse(null);
    }

    static Material icon(String kind) {
        return switch (kind) {
            case "airdrop" -> Material.CHEST;
            case "trader" -> Material.WANDERING_TRADER_SPAWN_EGG;
            case "contest" -> Material.GOLDEN_HELMET;
            case "deathchest" -> Material.TRAPPED_CHEST;
            default -> Material.WITHER_SKELETON_SKULL;
        };
    }

    /** «Работает только на картах: …»; ни одной — админу подсказка, где отметить. / "Works only on the maps: …"; none — a hint for an admin where to mark them. */
    void notHere(Player player, List<String> maps) {
        if (maps.isEmpty()) {
            this.send(player, "mx-no-maps");
            if (player.hasPermission("ibeconomy.admin")) {
                this.raw(player, "mx-no-maps-admin");
            }
            return;
        }
        this.send(player, "only-on-maps", "%maps%", String.join(", ", maps.stream().map(map -> Text.strip(this.plugin.groupDisplayName(map, player))).toList()));
    }

    /** Отмечена ли хоть одна карта хоть у одного события. / Whether any event has a marked map. */
    boolean marked() {
        return this.all().stream().anyMatch(event -> !event.eventMaps().isEmpty());
    }

    void open(Player player) {
        String group = this.group(player.getUniqueId());
        List<MapEvent> here = this.all().stream().filter(event -> event.works(group)).toList();
        if (here.isEmpty()) {
            java.util.Set<String> maps = new java.util.LinkedHashSet<>();
            this.all().forEach(event -> maps.addAll(event.eventMaps()));
            this.notHere(player, new ArrayList<>(maps));
            return;
        }
        WindowLooks looks = this.plugin.extras().windowLooks();
        Menu menu = looks.menu(player, "events", 3, "mx-title");
        for (int i = 0; i < here.size(); i++) {
            MapEvent event = here.get(i);
            boolean live = event.live(group);
            Look look = new Look(this.plugin, player).gap().text("mx-about-" + event.kind()).gap();
            if (live) {
                look.raw(java.util.Objects.requireNonNullElse(event.now(group, player), "-"));
            } else {
                look.text("mx-next", "%time%", event.nextIn(group, player));
            }
            boolean call = event instanceof Airdrop drop && !live && drop.callable();
            if (call) {
                Airdrop drop = (Airdrop) event;
                look.gap().price("look-price", drop.callCurrency(), drop.callPrice()).balance(drop.callCurrency(), group, drop.callPrice()).click("ad-call-click");
            } else if (event instanceof Contests || event instanceof Boss) {
                look.click("look-open");
            }
            org.bukkit.inventory.ItemStack icon = look.on(icon(event.kind()), this.plugin.lang().get(player, "mx-name-" + event.kind()));
            menu.set(Windows.place(1, i, here.size()), live ? Menu.glow(icon) : icon, call ? click -> {
                click.player().closeInventory();
                ((Airdrop) event).call(click.player());
            } : event instanceof Contests contests ? click -> {
                this.plugin.extras().mainMenu().cameFrom(click.player(), "act:mapevents"); // «Назад» — в события / Back — to the events
                contests.open(click.player());
            } : event instanceof Boss boss ? click -> {
                this.plugin.extras().mainMenu().cameFrom(click.player(), "act:mapevents");
                boss.open(click.player());
            } : null);
        }
        looks.open(player, menu, "events");
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("mapevents"), this.commandAliases(List.of()), "ibeconomy.mapevents") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                boolean admin = sender.hasPermission(ADMIN);
                if (args.length >= 2 && admin && args[0].equalsIgnoreCase("tp") && sender instanceof Player player) {
                    LiveEvents.this.teleport(player, args, label);
                    return;
                }
                if (args.length >= 2 && admin && List.of("start", "stop").contains(args[0].toLowerCase(Locale.ROOT))) {
                    MapEvent event = LiveEvents.this.one(args[1]);
                    if (event instanceof ArenaEvent boss) {
                        // босс живёт на аренах: all, арена или карта (все её арены) / the boss lives in arenas: all, an arena or a map (all its arenas)
                        boolean start = args[0].equalsIgnoreCase("start");
                        String where = args.length > 2 ? args[2] : ArenaEvent.EVERY;
                        String map = MapPick.resolve(this.plugin, where);
                        List<Arenas.Arena> all = boss.all();
                        List<Arenas.Arena> fit = where.equalsIgnoreCase(ArenaEvent.EVERY) ? all : all.stream().filter(arena -> arena.id.equalsIgnoreCase(where)).toList();
                        boss.admin(sender, fit.isEmpty() ? all.stream().filter(arena -> this.plugin.extras().arenas().group(arena).equalsIgnoreCase(map)).toList() : fit, start, args.length > 3 ? args[3] : "");
                        return;
                    }
                    String group = args.length > 2 ? MapPick.resolve(this.plugin, args[2]) : sender instanceof Player player ? this.plugin.service().groupOf(player.getUniqueId()) : null;
                    if (event == null || group == null) {
                        this.send(sender, "mx-usage", "%label%", label);
                        return;
                    }
                    LiveEvents.this.admin(sender, event, group, args[0].equalsIgnoreCase("start"), args.length > 3 ? args[3] : "");
                    return;
                }
                if (sender instanceof Player player) {
                    LiveEvents.this.open(player);
                } else {
                    this.send(sender, "mx-usage", "%label%", label);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (!sender.hasPermission(ADMIN)) {
                    return List.of();
                }
                if (args.length > 1 && args[0].equalsIgnoreCase("tp")) {
                    return args.length == 2 ? List.of("airdrop", "trader", "courier") : args.length > 3 ? List.of() : args[1].equalsIgnoreCase("courier") ? this.plugin.extras().courier().carriers()
                            : LiveEvents.this.realMaps().stream().filter(map -> LiveEvents.this.place(args[1], map) != null).map(MapPick::shortName).toList();
                }
                return switch (args.length) {
                    case 1 -> List.of("start", "stop", "tp");
                    case 2 -> MapEvent.KINDS;
                    case 3 -> LiveEvents.this.one(args[1]) instanceof ArenaEvent ? java.util.stream.Stream.concat(java.util.stream.Stream.of(ArenaEvent.EVERY), this.plugin.extras().boss().all().stream().map(arena -> arena.id)).toList() : LiveEvents.this.realMaps().stream().map(MapPick::shortName).toList();
                    case 4 -> args[1].equalsIgnoreCase("airdrop") ? this.plugin.extras().airdrop().ids() : args[1].equalsIgnoreCase("contest") ? this.plugin.extras().contests().ids() : LiveEvents.this.one(args[1]) instanceof ArenaEvent arenaEvent ? arenaEvent.ids() : List.of();
                    default -> List.of();
                };
            }
        });
    }

    private org.bukkit.Location place(String kind, String group) {
        MapEvent event = this.one(kind);
        return event == null || group == null ? null : event.place(group);
    }

    /** /mapevents tp airdrop|trader [карта], courier [ник]: рядом, лицом к месту. / Nearby, facing the place. */
    private void teleport(Player player, String[] args, String label) {
        org.bukkit.Location to;
        if (args[1].equalsIgnoreCase("courier")) {
            Player carrier = args.length > 2 ? org.bukkit.Bukkit.getPlayerExact(args[2]) : player;
            to = carrier == null ? null : this.plugin.extras().courier().place(carrier.getUniqueId());
        } else if (args[1].equalsIgnoreCase("airdrop") || args[1].equalsIgnoreCase("trader")) {
            to = this.place(args[1], args.length > 2 ? MapPick.resolve(this.plugin, args[2]) : this.group(player.getUniqueId()));
        } else {
            this.send(player, "mx-usage", "%label%", label);
            return;
        }
        if (to == null) {
            this.send(player, "mx-tp-gone");
            return;
        }
        Pointer.bring(this.plugin, player, to, () -> this.send(player, "mx-no-place"));
    }

    /** Кнопка редактора и команда: начать или остановить сейчас. / The editor's button and the command: start or stop now. */
    void admin(CommandSender sender, MapEvent event, String group, boolean start, String what) {
        String map = this.plugin.groupDisplayName(group, sender);
        if (!event.works(group)) {
            this.send(sender, "mx-map-off", "%map%", map);
            return;
        }
        if (start == event.live(group)) {
            this.send(sender, start ? "mx-already" : "mx-not-live");
            return;
        }
        this.plugin.audit(sender.getName() + (start ? " started " : " stopped ") + event.kind() + " on " + group);
        this.plugin.tasks().global(() -> {
            if (start) {
                event.start(group, what, sender);
            } else {
                event.stop(group);
            }
        });
        this.send(sender, start ? "mx-started" : "mx-stopped", "%map%", map);
    }
}

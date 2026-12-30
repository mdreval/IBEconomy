package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import com.igrobar.ibeconomy.currency.Currency;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

/**
 * Действия по клику (голограммы, торговцы, /ibe open): открыть меню плагина или выполнить команду.
 * Click actions (holograms, traders, /ibe open): open a plugin menu or run a command.
 * bank, top, history, shop, pay, daily, lottery, goals, realty, privat-shop, exchange, toprewards, bounty, sell, halloffame,
 * mapmoney, account, insurance, referral, menu, deposits, trader:&lt;id&gt;, command:&lt;команда игрока&gt;, console:&lt;команда консоли, %player%&gt;
 */
public final class Actions {
    public static final List<String> NAMES = List.of("bank", "top", "history", "shop", "pay", "daily", "lottery", "goals", "realty",
            "privat-shop", "exchange", "toprewards", "bounty", "sell", "halloffame", "mapmoney", "account", "insurance", "referral",
            "auction", "mail", "quests", "pass", "events", "menu", "deposits", "boosters", "jobs",
            "orders", "market", "dmarket", "findshop", "myshops", "vote", "sellchest",
            "achievements", "collections", "contracts", "liveauction", "mystats", "topkills", "toponline", "clan", "clantop",
            "store", "ranks", "rankperks", "kits", "stickers", "buyer", "storage", "smith", "drinks", "tops", "helper", "rtp",
            "loan", "lend", "coins", "banknote", "payrequest", "promo", "privats", "trade", "moveitems",
            "arena", "arenaleave", "duel", "mapevents", "contest", "boss", "courier", "battleitems");

    /** 1.5.7: у этих действий есть окно (Windows). / These actions have a window (Windows). */
    private static final java.util.Set<String> WINDOWS = java.util.Set.of("exchange", "account", "lottery", "goals", "insurance", "referral", "mapmoney", "halloffame",
            "toprewards", "loan", "lend", "coins", "banknote", "payrequest");

    private Actions() {
    }

    /** Названия для Tab: готовые действия, trader:&lt;id&gt;, command:, console:. / Names for Tab completion. */
    public static List<String> complete(IBEconomy plugin) {
        List<String> names = new ArrayList<>(NAMES);
        if (plugin.extras() != null) {
            for (String id : plugin.extras().traders().ids()) {
                names.add("trader:" + id);
            }
            // 1.4.8: заготовки работают и без NPC (trader:builder) / presets work without an NPC too
            for (String id : plugin.extras().traders().presetIds()) {
                if (!names.contains("trader:" + id)) {
                    names.add("trader:" + id);
                }
            }
            for (String id : plugin.extras().cases().templateIds()) {
                names.add("case:" + id);
            }
            names.add("casino");
            names.add("casino:menu");
            for (String id : plugin.extras().casino().gameIds()) {
                names.add("casino:" + id);
            }
        }
        if (plugin.extras() != null) {
            for (String menu : plugin.extras().customMenus().names()) {
                names.add("open:" + menu);
            }
            for (String job : plugin.extras().jobs().ids()) {
                names.add("job:" + job);
            }
            for (String target : plugin.extras().serverShop().targets()) {
                names.add("store:" + target);
            }
            for (String id : plugin.extras().helpers().ids()) {
                names.add("helper:" + id);
            }
            for (String target : plugin.extras().buyer().targets()) {
                names.add("buyer:" + target);
            }
        }
        names.add("command:");
        names.add("console:");
        return names;
    }

    /**
     * Подсказки с учётом набранного: после «case:donate» или «casino:crash» — ещё и с картой («case:donate:virus»).
     * Карты, закрытые в cases/casino.disabled-maps, не подсказываются.
     * Suggestions for what is typed: after "case:donate" or "casino:crash" — also with a map ("case:donate:virus").
     */
    public static List<String> complete(IBEconomy plugin, String typed) {
        List<String> names = complete(plugin);
        if (typed == null || plugin.extras() == null) {
            return names;
        }
        String low = typed.toLowerCase(java.util.Locale.ROOT);
        int first = low.indexOf(':');
        if (first < 0) {
            return names;
        }
        if (low.startsWith("shop:")) {
            for (String map : plugin.extras().shop().shopTargets(null)) {
                names.add("shop:" + map); // карты и магазины с именем / maps and named shops
            }
            return names;
        }
        String base = low.substring(0, first);
        int second = low.indexOf(':', first + 1);
        String id = second < 0 ? low.substring(first + 1) : low.substring(first + 1, second);
        boolean known = base.equals("case") ? plugin.extras().cases().template(id) != null
                : base.equals("casino") && (id.equals("menu") || plugin.extras().casino().game(id) != null);
        if (!known) {
            return names;
        }
        for (String map : plugin.service().groups().names()) {
            String group = plugin.service().groups().resolve(map);
            boolean allowed = base.equals("case") ? plugin.extras().cases().mapAllowed(group == null ? map : group)
                    : plugin.extras().casino().mapAllowed(group == null ? map : group);
            if (allowed) {
                names.add(base + ":" + id + ":" + (map.endsWith("_group") ? map.substring(0, map.length() - 6) : map));
            }
        }
        return names;
    }

    /** Значок действия (кнопки-голограммы, торговцы-«служащие»). / The action's icon. */
    public static Material icon(String action) {
        String name = base(action);
        return switch (name) {
            case "bank" -> Material.GOLD_BLOCK;
            case "loan" -> Material.EMERALD;
            case "privats" -> Material.IRON_BLOCK;
            case "moveitems" -> Material.OAK_CHEST_BOAT;
            case "arena" -> Material.IRON_SWORD;
            case "arenaleave" -> Material.OAK_DOOR;
            case "duel" -> Material.GOLDEN_SWORD;
            case "mapevents" -> Material.FIREWORK_ROCKET;
            case "contest" -> Material.GOLDEN_HELMET;
            case "boss" -> Material.WITHER_SKELETON_SKULL;
            case "courier" -> Material.LEATHER_BOOTS;
            case "battleitems" -> Material.NETHERITE_SWORD;
            case "trade" -> Material.CHEST;
            case "lend" -> Material.GOLD_INGOT;
            case "coins" -> Material.GOLD_NUGGET;
            case "banknote", "promo" -> Material.PAPER;
            case "payrequest" -> Material.WRITABLE_BOOK;
            case "orders" -> Material.LECTERN;
            case "achievements" -> Material.DIAMOND_HELMET;
            case "collections" -> Material.ITEM_FRAME;
            case "contracts" -> Material.FLETCHING_TABLE;
            case "liveauction" -> Material.GOLDEN_AXE;
            case "mystats" -> Material.PAINTING;
            case "market" -> Material.DIAMOND;
            case "dmarket" -> Material.AMETHYST_CLUSTER;
            case "clan" -> Material.SHIELD;
            case "clantop" -> Material.GOLDEN_HELMET;
            case "topkills" -> Material.NETHERITE_SWORD;
            case "toponline" -> Material.RECOVERY_COMPASS;
            case "findshop" -> Material.SPYGLASS;
            case "myshops" -> Material.OAK_SIGN;
            case "vote" -> Material.BELL;
            case "sellchest" -> Material.BARREL;
            case "top" -> Material.GOLDEN_HELMET;
            case "history" -> Material.WRITABLE_BOOK;
            case "shop" -> Material.EMERALD;
            case "store" -> Material.BARREL;
            case "stickers" -> Material.NAME_TAG;
            case "buyer" -> Material.HOPPER;
            case "storage" -> Material.ENDER_CHEST;
            case "smith" -> Material.ANVIL;
            case "tops" -> Material.FEATHER;
            case "helper" -> Material.WRITABLE_BOOK;
            case "drinks" -> Material.HONEY_BOTTLE;
            case "ranks", "rankperks" -> Material.DIAMOND;
            case "auction" -> Material.ANVIL;
            case "mail" -> Material.CHEST_MINECART;
            case "quests" -> Material.WRITABLE_BOOK;
            case "pass" -> Material.NETHER_STAR;
            case "events" -> Material.FIREWORK_ROCKET;
            case "pay" -> Material.GOLD_INGOT;
            case "daily" -> Material.CHEST;
            case "lottery" -> Material.SUNFLOWER;
            case "goals" -> Material.BEACON;
            case "realty" -> Material.OAK_DOOR;
            case "privat-shop" -> Material.DIAMOND_BLOCK;
            case "exchange" -> Material.AMETHYST_SHARD;
            case "toprewards" -> Material.NETHER_STAR;
            case "bounty" -> Material.SKELETON_SKULL;
            case "sell" -> Material.HOPPER;
            case "halloffame" -> Material.TOTEM_OF_UNDYING;
            case "mapmoney" -> Material.MAP;
            case "account" -> Material.ENDER_CHEST;
            case "insurance" -> Material.SHIELD;
            case "referral" -> Material.CAKE;
            case "menu" -> Material.COMPASS;
            case "deposits" -> Material.CLOCK;
            case "trader" -> Material.EMERALD;
            case "case" -> Material.CHEST;
            case "casino" -> Material.GOLD_NUGGET;
            case "open" -> Material.BOOK;
            case "spawn" -> Material.END_CRYSTAL;
            case "hub", "world", "rtp" -> Material.ENDER_EYE;
            case "connect", "server" -> Material.ENDER_PEARL;
            case "kit", "kits" -> Material.CHEST;
            case "boosters" -> Material.EXPERIENCE_BOTTLE;
            case "jobs", "job" -> Material.IRON_PICKAXE;
            default -> Material.PAPER;
        };
    }

    /** Ключ текста-названия действия в lang. / Lang key of the action's title. */
    public static String titleKey(String action) {
        return "action-" + base(action);
    }

    /**
     * Действие с картой: auction → auction:anarchy, shop:Igrobar → shop:Igrobar:anarchy, casino → casino:menu:anarchy,
     * case:common → case:common:anarchy. Действию без карт (bank, mail, events…) карта не нужна — null.
     * An action with a map. An action that has no maps (bank, mail, events…) — null.
     */
    static String withMap(String action, String map) {
        String base = base(action);
        String rest = action.contains(":") ? action.substring(action.indexOf(':') + 1).trim() : "";
        String first = rest.contains(":") ? rest.substring(0, rest.indexOf(':')) : rest;
        if ((base.equals("topkills") || base.equals("toponline")) && first.matches("(?i)day|week|wipe|all")) {
            return base + ":" + first + ":" + map; // 1.5.6: период остаётся / the period stays
        }
        return switch (base) {
            case "auction", "dmarket", "topkills", "toponline", "quests", "pass", "market", "orders", "achievements", "collections", "contracts", "privat-shop", "lottery" -> base + ":" + map;
            case "shop" -> first.isEmpty() || first.equals("maps") ? "shop:" + map : "shop:" + first + ":" + map;
            case "casino" -> "casino:" + (first.isEmpty() ? "menu" : first) + ":" + map;
            case "case" -> first.isEmpty() ? null : "case:" + first + ":" + map;
            default -> null;
        };
    }

    static String base(String action) {
        String lower = action == null ? "" : action.trim().toLowerCase(Locale.ROOT);
        int colon = lower.indexOf(':');
        return colon < 0 ? lower : lower.substring(0, colon);
    }

    /** Известно ли такое действие. / Whether the action is known. */
    public static boolean valid(String action) {
        String name = base(action);
        return NAMES.contains(name) || name.equals("open") || name.equals("job") || name.equals("trader") || name.equals("case") || name.equals("casino") || name.equals("command") || name.equals("console")
                || List.of("spawn", "hub", "world", "connect", "server", "kit").contains(name);
    }

    static String core(IBEconomy plugin, String key, String fallback) {
        var settings = plugin.settings().commands.get(key);
        return settings == null || settings.name() == null || settings.name().isBlank() ? fallback : settings.name();
    }

    static String label(Feature feature, String fallback) {
        if (feature != null && !feature.registered.isEmpty()) {
            return feature.registered.get(0).getName();
        }
        return feature == null ? fallback : feature.commandName(fallback);
    }

    /**
     * Команда функции — напрямую, без поиска по имени (не попадёт в чужой /bounty другого плагина).
     * Выключена — сообщение. Возвращает true, если команда выполнена.
     * The feature's own command, called directly (never another plugin's /bounty). Off — a message.
     */
    static boolean feature(IBEconomy plugin, Player player, Feature feature, String... args) {
        if (feature == null || !feature.enabled()) {
            plugin.lang().send(player, "feature-disabled");
            return false;
        }
        if (feature.registered.isEmpty()) {
            player.performCommand((feature.commandName("") + " " + String.join(" ", args)).trim());
            return true;
        }
        com.igrobar.ibeconomy.command.BaseCommand command = feature.registered.get(0);
        command.execute(player, command.getName(), args);
        return true;
    }

    /**
     * Кнопки в чате: клик вставляет команду в строку чата, игрок дописывает и жмёт Enter.
     * Chat buttons: a click puts the command into the chat line, the player finishes it and presses Enter.
     */
    static void suggest(IBEconomy plugin, Player player, List<String[]> buttons) {
        if (buttons.isEmpty()) {
            return;
        }
        net.md_5.bungee.api.chat.TextComponent line = new net.md_5.bungee.api.chat.TextComponent(
                net.md_5.bungee.api.chat.TextComponent.fromLegacyText(plugin.lang().get(player, "suggest-hint") + " "));
        for (String[] button : buttons) {
            net.md_5.bungee.api.chat.TextComponent part = new net.md_5.bungee.api.chat.TextComponent(
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(button[0]));
            part.setClickEvent(new net.md_5.bungee.api.chat.ClickEvent(net.md_5.bungee.api.chat.ClickEvent.Action.SUGGEST_COMMAND, button[1]));
            part.setHoverEvent(new net.md_5.bungee.api.chat.HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT,
                    new net.md_5.bungee.api.chat.hover.content.Text(plugin.lang().get(player, "suggest-hover", "%command%", button[1].trim()))));
            line.addExtra(part);
            line.addExtra(new net.md_5.bungee.api.chat.TextComponent(" "));
        }
        player.spigot().sendMessage(line);
    }

    /** В мир по имени (без учёта регистра), на его точку появления. / To a world by name (any case), at its spawn point. */
    static void goWorld(IBEconomy plugin, Player player, String name) {
        String wanted = name == null ? "" : name.trim();
        // 1.5.4: world:anarchy_hub 5 — постоять 5 секунд: не сбежать из боя / stand still for 5 seconds: no escape from a fight
        java.util.regex.Matcher wait = java.util.regex.Pattern.compile("^(.+?)\\s+(\\d+)$").matcher(wanted);
        if (wait.matches() && world(wanted) == null) {
            int seconds = Math.min(60, Integer.parseInt(wait.group(2)));
            org.bukkit.Location start = player.getLocation();
            double health = player.getHealth();
            plugin.lang().send(player, "privat-home-wait", "%seconds%", String.valueOf(seconds));
            plugin.tasks().playerLater(player, () -> {
                if (!player.isOnline() || player.isDead()) {
                    return;
                }
                org.bukkit.Location now = player.getLocation();
                if (now.getWorld() != start.getWorld() || now.distanceSquared(start) > 1.0 || player.getHealth() < health) {
                    plugin.lang().send(player, "privat-home-cancelled");
                } else {
                    goWorld(plugin, player, wait.group(1));
                }
            }, Math.max(1L, seconds * 20L));
            return;
        }
        for (org.bukkit.World world : Bukkit.getWorlds()) {
            if (world.getName().equalsIgnoreCase(wanted)) {
                teleport(player, world.getSpawnLocation());
                return;
            }
        }
        if (wanted.contains("|")) {
            // 1.5.4: world:anarchy_hub|anarchy — первый мир, который есть на сервере / the first world this server has
            for (String one : wanted.split("\\|")) {
                if (world(one) != null) {
                    goWorld(plugin, player, one);
                    return;
                }
            }
        }
        if (plugin.extras().customMenus().previewWorld(player, wanted)) {
            return; // 1.5.5: на сервере один мир / one world on the server
        }
        plugin.lang().send(player, "world-not-found", "%world%", wanted,
                "%worlds%", String.join(", ", Bukkit.getWorlds().stream().map(org.bukkit.World::getName).toList()));
    }

    private static org.bukkit.World world(String name) {
        for (org.bukkit.World world : Bukkit.getWorlds()) {
            if (world.getName().equalsIgnoreCase(name.trim())) {
                return world;
            }
        }
        return null;
    }

    /**
     * 1.5.4: rtp:anarchy_hub>anarchy — из хаба карты случайная точка на самой карте; на любой другой карте — обычный /rtp.
     * Пары через запятую. BetterRTP и CMI умеют отправить сразу на другую карту; с другим плагином — сначала на карту, потом /rtp.
     * 1.5.4: rtp:anarchy_hub>anarchy — from the map's hub to a random place of the map itself; on any other map a plain /rtp.
     * Pairs are split by a comma. BetterRTP and CMI can send to another map at once; with any other plugin — the map first, then /rtp.
     */
    static void rtp(IBEconomy plugin, Player player, String rest) {
        CustomMenus menus = plugin.extras().customMenus();
        List<String> plain = List.of("[player] rtp");
        String here = player.getWorld().getName();
        org.bukkit.World to = null;
        for (String pair : rest.split(",")) {
            String[] ends = pair.split(">", 2);
            if (ends.length == 2 && ends[0].trim().equalsIgnoreCase(here)) {
                to = world(ends[1]);
                break;
            }
        }
        if (to == null || to == player.getWorld()) {
            menus.run(player, plain, null);
            return;
        }
        String target = to.getName();
        if (plugin.getServer().getPluginManager().isPluginEnabled("BetterRTP")) {
            if (betterOverride(plugin, here)) {
                menus.run(player, plain, null); // BetterRTP сам знает, куда / BetterRTP already knows where
            } else if (player.hasPermission("betterrtp.world." + target) && player.hasPermission("betterrtp.world")) {
                menus.run(player, List.of("[player] betterrtp world " + target), null);
            } else {
                menus.run(player, List.of("[console] betterrtp player " + player.getName() + " " + target), null);
            }
        } else if (plugin.getServer().getPluginManager().isPluginEnabled("CMI")) {
            menus.run(player, List.of("[console] cmi rt " + player.getName() + " " + target), null);
        } else {
            teleport(player, to.getSpawnLocation());
            plugin.tasks().playerLater(player, () -> {
                if (player.isOnline() && player.getWorld().getName().equals(target)) {
                    menus.run(player, plain, null);
                }
            }, 20L);
        }
    }

    /** Есть ли в BetterRTP своя строка Overrides для этого мира. / Whether BetterRTP has its own Overrides line for this world. */
    private static boolean betterOverride(IBEconomy plugin, String from) {
        java.io.File file = new java.io.File(plugin.getDataFolder().getParentFile(), "BetterRTP/config.yml");
        if (!file.isFile()) {
            return false;
        }
        for (java.util.Map<?, ?> line : org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(file).getMapList("Overrides")) {
            for (java.util.Map.Entry<?, ?> entry : line.entrySet()) {
                if (from.equalsIgnoreCase(String.valueOf(entry.getKey())) && world(String.valueOf(entry.getValue())) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 1.4.6: на другой сервер сети BungeeCord / Velocity (канал BungeeCord, команда Connect).
     * 1.4.6: to another server of a BungeeCord / Velocity network (the BungeeCord channel, Connect).
     */
    static void connect(IBEconomy plugin, Player player, String server) {
        String target = server == null ? "" : server.trim();
        if (target.isEmpty()) {
            return;
        }
        try {
            var messenger = plugin.getServer().getMessenger();
            if (!messenger.isOutgoingChannelRegistered(plugin, "BungeeCord")) {
                messenger.registerOutgoingPluginChannel(plugin, "BungeeCord");
            }
            java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream();
            java.io.DataOutputStream out = new java.io.DataOutputStream(bytes);
            out.writeUTF("Connect");
            out.writeUTF(target);
            player.sendPluginMessage(plugin, "BungeeCord", bytes.toByteArray());
        } catch (Exception exception) {
            plugin.getLogger().warning("connect " + target + ": " + exception.getMessage());
        }
    }

    /**
     * 1.5.6: встать перед жителем или статуей лицом к ним; впереди стена — встать на их место.
     * 1.5.6: stand in front of a villager or a statue, facing it; a wall in front — stand right there.
     */
    static void visit(IBEconomy plugin, Player player, org.bukkit.Location spot, double steps) {
        plugin.tasks().location(spot, () -> {
            double radians = Math.toRadians(spot.getYaw());
            org.bukkit.Location to = spot.clone().add(-Math.sin(radians) * steps, 0, Math.cos(radians) * steps);
            boolean free;
            try {
                free = to.getBlock().isPassable() && to.clone().add(0, 1, 0).getBlock().isPassable() && !to.clone().add(0, -1, 0).getBlock().isPassable();
            } catch (RuntimeException exception) {
                free = false;
            }
            org.bukkit.Location target = free ? to : spot.clone();
            target.setYaw(free ? spot.getYaw() + 180f : spot.getYaw());
            target.setPitch(0f);
            target.subtract(0.5, 0, 0.5); // teleport() ставит в середину блока / teleport() centres the block
            plugin.tasks().player(player, () -> teleport(player, target));
        });
    }

    /**
     * 1.5.6: место рядом с зоной или блоком: в gap блоках сбоку, на твёрдой земле, лицом к ней; ближе к высоте level. Негде — null.
     * 1.5.6: a spot beside a zone or a block: gap blocks to the side, on solid ground, facing it; as close to the height level as possible. None — null.
     */
    static org.bukkit.Location besideSpot(org.bukkit.World world, int[] min, int[] max, int level, int gap) {
        int middleX = Math.floorDiv(min[0] + max[0], 2);
        int middleZ = Math.floorDiv(min[2] + max[2], 2);
        int reach = Math.min(40, Math.max(12, max[1] - min[1] + 4));
        for (int far = gap; far <= gap + 4; far += 2) {
            org.bukkit.Location best = null;
            int bestUp = Integer.MAX_VALUE;
            // сначала середины сторон, потом к углам / the middles of the sides first, then towards the corners
            for (int along = 0; along <= 24; along += 2) {
                for (int side = 0; side < 8; side++) {
                    int shift = side < 4 ? along : -along;
                    boolean alongX = side % 4 < 2;
                    int x = alongX ? middleX + shift : side % 4 == 2 ? max[0] + far : min[0] - far;
                    int z = alongX ? side % 4 == 0 ? max[2] + far : min[2] - far : middleZ + shift;
                    if (alongX ? x < min[0] || x > max[0] : z < min[2] || z > max[2]) {
                        continue;
                    }
                    for (int step = 0; step <= reach * 2 && (step + 1) / 2 < bestUp; step++) {
                        int up = step % 2 == 0 ? step / 2 : -(step + 1) / 2;
                        if (standable(world, x, level + up, z)) {
                            best = new org.bukkit.Location(world, x, level + up, z);
                            bestUp = Math.abs(up);
                            break;
                        }
                    }
                }
                if (bestUp <= 1) {
                    break;
                }
            }
            if (best != null) {
                double toX = Math.max(min[0], Math.min(max[0], best.getX())) - best.getX();
                double toZ = Math.max(min[2], Math.min(max[2], best.getZ())) - best.getZ();
                best.setYaw((float) Math.toDegrees(Math.atan2(-toX, toZ)));
                best.setPitch(10f);
                return best;
            }
        }
        return null;
    }

    /** Можно ли здесь стоять: два пустых блока, под ногами твёрдое, без лавы, воды и огня. / Whether one can stand here. */
    static boolean standable(org.bukkit.World world, int x, int y, int z) {
        if (y <= world.getMinHeight()) {
            return false;
        }
        org.bukkit.block.Block feet = world.getBlockAt(x, y, z);
        org.bukkit.block.Block head = world.getBlockAt(x, y + 1, z);
        org.bukkit.block.Block floor = world.getBlockAt(x, y - 1, z);
        if (!feet.isPassable() || !head.isPassable() || feet.isLiquid() || head.isLiquid() || floor.isPassable()) {
            return false;
        }
        String under = floor.getType().name();
        String in = feet.getType().name();
        return !in.endsWith("FIRE") && !in.endsWith("PORTAL") && !in.equals("END_GATEWAY") && !in.equals("COBWEB") && !in.equals("SWEET_BERRY_BUSH") && !in.equals("WITHER_ROSE")
                && !in.equals("POWDER_SNOW") && !under.endsWith("_FENCE") && !under.endsWith("_WALL") && !under.endsWith("FENCE_GATE") && !under.equals("MAGMA_BLOCK") && !under.equals("CACTUS") && !under.endsWith("CAMPFIRE") && !under.endsWith("_LEAVES");
    }

    /** 1.5.6: телепорт рядом с зоной; рядом негде встать — на её верх. / Teleport beside a zone; nowhere to stand — onto its top. */
    static void beside(IBEconomy plugin, Player player, org.bukkit.World world, int[] min, int[] max, int level) {
        org.bukkit.Location middle = new org.bukkit.Location(world, Math.floorDiv(min[0] + max[0], 2), Math.min(max[1] + 1, world.getMaxHeight() - 2), Math.floorDiv(min[2] + max[2], 2),
                player.getLocation().getYaw(), 30f);
        plugin.tasks().location(middle, () -> {
            org.bukkit.Location spot = besideSpot(world, min, max, level, 2);
            for (int up = 0; spot == null && up < 40; up++) {
                if (standable(world, middle.getBlockX(), middle.getBlockY() + up, middle.getBlockZ())) {
                    spot = middle.clone().add(0, up, 0);
                }
            }
            org.bukkit.Location target = spot == null ? middle : spot;
            plugin.tasks().player(player, () -> teleport(player, target));
        });
    }

    /** Высота, у которой искать землю: дом от бедрока до неба — по поверхности, иначе у пола. / Where to look for the ground. */
    static int ground(org.bukkit.World world, int[] min, int[] max) {
        return max[1] - min[1] > 100 ? world.getHighestBlockYAt(Math.floorDiv(min[0] + max[0], 2), max[2] + 2) + 1 : min[1] + 1;
    }

    /** Телепорт, безопасный для Folia. / A Folia-safe teleport. */
    static void teleport(Player player, org.bukkit.Location to) {
        try {
            player.getClass().getMethod("teleportAsync", org.bukkit.Location.class).invoke(player, to.clone().add(0.5, 0, 0.5));
        } catch (Exception exception) {
            player.teleport(to.clone().add(0.5, 0, 0.5));
        }
    }

    /**
     * Выполнить действие для игрока (в его потоке). Возвращает false, если действие неизвестно.
     * Run the action for the player (on the player's thread). Returns false if the action is unknown.
     */
    public static boolean run(IBEconomy plugin, Player player, String action) {
        if (action == null || action.isBlank()) {
            return false;
        }
        String trimmed = action.trim();
        String name = base(trimmed);
        String rest = trimmed.contains(":") ? trimmed.substring(trimmed.indexOf(':') + 1).trim() : "";
        Extras extras = plugin.extras();
        var service = plugin.service();
        if (WINDOWS.contains(name) && extras.windows().on() && MainMenu.available(plugin, trimmed)) {
            if (!player.hasPermission("ibeconomy." + (name.equals("goals") ? "goal" : name))) {
                plugin.lang().send(player, "no-permission");
                return true;
            }
            extras.windows().open(player, name, rest);
            return true;
        }
        if (java.util.Set.of("spawn", "hub", "rtp", "world", "connect", "server").contains(name) && extras.combat().stop(player)) {
            return true; // 1.6.0: из боя не телепортируются / no teleporting out of a fight
        }
        String needed = switch (name) { // 1.6.0
            case "arena", "arenaleave" -> "ibeconomy.arena";
            case "duel", "mapevents", "contest", "courier", "battleitems" -> "ibeconomy." + name;
            case "boss" -> "ibeconomy.mapevents";
            default -> null;
        };
        if (needed != null && !player.hasPermission(needed)) {
            plugin.lang().send(player, "no-permission");
            return true;
        }
        switch (name) {
            case "arena" -> { // arena, arena:pvp-1, arena:/warp pvp — команда, пока своих арен нет / a command while there are no arenas
                if (rest.startsWith("/") && extras.arenas().arenaMaps().isEmpty()) {
                    player.closeInventory();
                    String command = rest.substring(1);
                    if (!CustomMenus.commandExists(command)) {
                        // псевдонимы CMI ловят саму строку, а не команду — даём им шанс / aliases of CMI catch the typed line, not a command — give them a chance
                        org.bukkit.event.player.PlayerCommandPreprocessEvent typed = new org.bukkit.event.player.PlayerCommandPreprocessEvent(player, "/" + command, new java.util.HashSet<>(org.bukkit.Bukkit.getOnlinePlayers()));
                        org.bukkit.Bukkit.getPluginManager().callEvent(typed);
                        if (typed.isCancelled()) {
                            return true; // другой плагин выполнил сам / another plugin did it
                        }
                        if (!CustomMenus.commandExists(typed.getMessage())) {
                            plugin.lang().send(player, "ar-not-set");
                            if (player.hasPermission("ibeconomy.admin")) {
                                plugin.lang().send(player, "ar-not-set-admin");
                            }
                            return true;
                        }
                        command = typed.getMessage().substring(1);
                    }
                    player.performCommand(command);
                } else {
                    extras.arenas().openWindow(player, rest.startsWith("/") ? "" : rest);
                }
            }
            case "arenaleave" -> extras.arenas().leave(player);
            case "duel" -> extras.duels().open(player, 0);
            case "mapevents" -> extras.liveEvents().open(player);
            case "contest" -> extras.contests().open(player);
            case "boss" -> extras.boss().open(player);
            case "courier" -> extras.courier().open(player);
            case "battleitems" -> extras.battleItems().open(player);
            case "top" -> {
                // top:<валюта>:<карта> — топ той карты, что показывает голограмма / the map the hologram shows
                String[] parts = rest.isEmpty() ? new String[0] : rest.split(":", 2);
                Currency currency = parts.length > 0 ? service.currencyManager().get(parts[0]) : null;
                if (currency == null) {
                    currency = service.currencyManager().primary();
                }
                String group = parts.length > 1 && !parts[1].isBlank() ? parts[1] : service.groupOf(player.getUniqueId());
                com.igrobar.ibeconomy.gui.TopMenu.open(plugin, player, currency, group, 0);
            }
            case "history" -> plugin.tasks().async(() -> com.igrobar.ibeconomy.feature.HistoryMenu.open(plugin, player,
                    player.getUniqueId(), player.getName(), null, 0));
            case "shop" -> {
                if (extras.shop().enabled()) {
                    extras.shop().open(player, rest); // shop:<карта> — магазин этой карты / that map's shop
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "stickers" -> extras.stickers().open(player);
            case "storage" -> extras.storages().open(player, 1);
            case "smith" -> extras.smith().open(player);
            case "moveitems" -> { // moveitems, moveitems:anarchy2
                if (player.hasPermission("ibeconomy.moveitems")) {
                    extras.itemTransfer().open(player, rest);
                } else {
                    plugin.lang().send(player, "no-permission");
                }
            }
            case "helper" -> extras.helpers().open(player, rest); // helper — все, helper:miner — один / helper — all of them, helper:miner — one
            case "tops" -> { // tops, tops:kills, tops:kills:week
                String[] parts = rest == null ? new String[0] : rest.toLowerCase(java.util.Locale.ROOT).split(":");
                extras.topsMenu().open(player, parts.length > 0 ? parts[0] : null, parts.length > 1 ? parts[1] : null, null);
            }
            case "drinks" -> extras.drinks().open(player);
            case "buyer" -> extras.buyer().open(player, rest); // buyer, buyer:put, buyer:auto, buyer:<категория> / <category>
            case "kits" -> extras.joinKits().open(player);
            case "ranks" -> extras.ranks().open(player);
            case "rankperks" -> extras.ranks().settings(player);
            case "store" -> extras.serverShop().open(player, rest); // 1.5.4: store, store:<категория> / store, store:<category>
            case "auction" -> {
                if (extras.auction().enabled()) {
                    if (rest != null && !rest.isBlank()) {
                        extras.auction().openMap(player, rest); // auction:anarchy — аукцион этой карты / that map's auction
                    } else {
                        extras.auction().command(player, extras.auction().commandName("ah"), new String[0], false);
                    }
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "dmarket" -> {
                if (!extras.donationMarket().open()) {
                    plugin.lang().send(player, "feature-disabled");
                } else if (rest != null && !rest.isBlank()) {
                    extras.auction().openMap(player, rest, true); // dmarket:anarchy — маркет этой карты / that map's market
                } else {
                    extras.auction().command(player, extras.donationMarket().commandName("dmarket"), new String[0], true);
                }
            }
            case "clan" -> {
                // 1.5.3: clan:wars, clan:fame, clan:base, clan:tasks... — сразу это окно / that window at once
                String[] parts = rest.split(":", 2);
                if (rest.isEmpty() || !extras.clanSystem().openPart(player, parts[0].toLowerCase(java.util.Locale.ROOT), parts.length > 1 ? parts[1] : "")) {
                    extras.clanSystem().open(player);
                }
            }
            case "clantop" -> extras.clanSystem().openTop(player, rest);
            case "topkills" -> feature(plugin, player, extras.activityTops(), rest.isBlank() ? new String[0] : new String[] {rest});
            case "toponline" -> extras.activityTops().show(player, "online", rest);
            case "mail" -> {
                if (extras.auction().enabled() || extras.itemTransfer().enabled()) { // 1.5.8: перенесённые вещи ждут в почте и без аукциона / moved items wait in the mail even without the auction
                    extras.auction().mailbox(player);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "quests" -> {
                if (extras.quests().enabled()) {
                    extras.quests().open(player, rest == null || rest.isBlank() ? null : rest);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "events" -> {
                if (extras.events().enabled()) {
                    extras.events().show(player);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "pass" -> {
                if (extras.pass().enabled()) {
                    extras.pass().open(player, rest == null || rest.isBlank() ? null : rest, 0);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "pay" -> {
                if (extras.payMenu().enabled()) {
                    extras.payMenu().openPlayers(player, null, 0);
                } else {
                    player.performCommand(core(plugin, "pay", "pay"));
                }
            }
            case "trader" -> {
                if (!extras.traders().open(player, rest)) {
                    plugin.lang().send(player, "trader-not-found", "%name%", rest);
                }
            }
            case "case" -> {
                if (!extras.cases().openMenu(player, rest)) {
                    plugin.lang().send(player, "case-template-unknown", "%name%", rest, "%templates%", String.join(", ", extras.cases().templateIds()));
                }
            }
            case "casino" -> {
                if (!extras.casino().open(player, rest)) {
                    plugin.lang().send(player, "casino-unknown", "%name%", rest, "%games%", String.join(", ", extras.casino().gameIds()));
                }
            }
            case "command" -> {
                if (!rest.isEmpty()) {
                    player.performCommand(ConsoleLine.fill(rest, player.getName(), player.getUniqueId()));
                }
            }
            case "console" -> {
                if (!rest.isEmpty()) {
                    ConsoleLine.run(plugin, List.of(rest), player.getName(), player.getUniqueId());
                }
            }
            case "spawn" -> {
                // есть /spawn (CMI, EssentialsX...) — он; нет — точка появления текущего мира
                // a /spawn command (CMI, EssentialsX...) if any; otherwise the current world's spawn point
                if (CustomMenus.commandExists("spawn")) {
                    player.performCommand("spawn");
                } else {
                    teleport(player, player.getWorld().getSpawnLocation());
                }
            }
            case "hub" -> {
                String world = rest.isEmpty() ? plugin.getConfig().getString("menu.hub-world", "hub") : rest;
                if (rest.isEmpty() && plugin.getConfig().getBoolean("menu.hub-use-command", true) && CustomMenus.commandExists("hub")) {
                    player.performCommand("hub");
                } else {
                    goWorld(plugin, player, world);
                }
            }
            case "rtp" -> rtp(plugin, player, rest);
            case "world" -> goWorld(plugin, player, rest);
            case "connect", "server" -> connect(plugin, player, rest);
            case "kit" -> plugin.extras().joinKits().claim(player, rest);
            case "bank" -> player.performCommand(core(plugin, "bank", "bank"));
            case "exchange" -> {
                String label = core(plugin, "exchange", "exchange");
                player.performCommand(label);
                List<String[]> buttons = new ArrayList<>();
                for (String pair : plugin.settings().exchangeRates.keySet()) {
                    String[] ids = pair.split("-", 2);
                    Currency from = service.currencyManager().get(ids[0]);
                    Currency to = ids.length > 1 ? service.currencyManager().get(ids[1]) : null;
                    if (from != null && to != null) {
                        buttons.add(new String[] {plugin.lang().get(player, "suggest-exchange", "%from%", from.namePlural(), "%to%", to.namePlural()),
                                "/" + label + " " + from.id() + " " + to.id() + " "});
                    }
                }
                suggest(plugin, player, buttons);
            }
            case "account" -> {
                // каждый видит свои общие счета: участников и баланс, плюс кнопки «положить / снять»
                // everyone sees their own shared accounts: members and balance, plus deposit / withdraw buttons
                String label = core(plugin, "account", "account");
                plugin.tasks().async(() -> {
                    String names;
                    try {
                        names = service.accounts().storage().getData(player.getUniqueId(), "shared_accounts");
                    } catch (Exception exception) {
                        names = null;
                    }
                    List<String> list = new ArrayList<>();
                    if (names != null) {
                        for (String part : names.split(",")) {
                            if (!part.isBlank()) {
                                list.add(part.trim());
                            }
                        }
                    }
                    plugin.tasks().player(player, () -> {
                        List<String[]> buttons = new ArrayList<>();
                        if (list.isEmpty()) {
                            player.performCommand(label);
                            buttons.add(new String[] {plugin.lang().get(player, "suggest-account-create"), "/" + label + " create "});
                        } else {
                            for (String acc : list) {
                                player.performCommand(label + " " + acc);
                                buttons.add(new String[] {plugin.lang().get(player, "suggest-account-deposit", "%name%", acc),
                                        "/" + label + " deposit " + acc + " "});
                                buttons.add(new String[] {plugin.lang().get(player, "suggest-account-withdraw", "%name%", acc),
                                        "/" + label + " withdraw " + acc + " "});
                            }
                        }
                        // сведения о счёте приходят из фона — кнопки чуть позже, под ними / account info comes async — buttons a bit later
                        plugin.tasks().playerLater(player, () -> suggest(plugin, player, buttons), 10L);
                    });
                });
            }
            case "daily" -> feature(plugin, player, extras.daily());
            case "lottery" -> {
                if (feature(plugin, player, extras.lottery(), rest.isEmpty() ? new String[0] : new String[] {"info", rest})) {
                    String label = label(extras.lottery(), "lottery");
                    List<String[]> buttons = new ArrayList<>();
                    for (int count : new int[] {1, 5, 10}) {
                        buttons.add(new String[] {plugin.lang().get(player, "suggest-lottery", "%count%", String.valueOf(count)),
                                "/" + label + " buy " + count + (rest.isEmpty() ? "" : " " + rest)});
                    }
                    suggest(plugin, player, buttons);
                }
            }
            case "goals" -> {
                if (feature(plugin, player, extras.serverGoals())) {
                    String label = label(extras.serverGoals(), "goal");
                    List<String[]> buttons = new ArrayList<>();
                    List<String> ids = extras.serverGoals().ids();
                    if (!rest.isEmpty() && ids.stream().anyMatch(rest::equalsIgnoreCase)) {
                        ids = List.of(rest);
                    }
                    for (String id : ids) {
                        buttons.add(new String[] {plugin.lang().get(player, "suggest-goal", "%goal%", id), "/" + label + " give " + id + " "});
                    }
                    suggest(plugin, player, buttons);
                }
            }
            case "realty" -> feature(plugin, player, extras.realty(), rest.isEmpty() ? new String[0] : new String[] {"buy", rest}); // 1.5.6: realty:house-1
            case "privat-shop" -> feature(plugin, player, extras.privateBlocks(), rest.isEmpty() ? new String[] {"shop"} : new String[] {"shop", rest});
            case "toprewards" -> feature(plugin, player, extras.topRewards());
            case "bounty" -> {
                if (feature(plugin, player, extras.bounties(), "list")) {
                    suggest(plugin, player, List.<String[]>of(new String[] {plugin.lang().get(player, "suggest-bounty"),
                            "/" + label(extras.bounties(), "bounty") + " set "}));
                }
            }
            case "sell" -> feature(plugin, player, extras.sell(), "all");
            case "halloffame" -> feature(plugin, player, extras.seasons(), rest.isEmpty() ? service.groupOf(player.getUniqueId()) : rest);
            case "mapmoney" -> feature(plugin, player, extras.mapTransfer());
            case "insurance" -> {
                if (feature(plugin, player, extras.insurance())) {
                    String label = label(extras.insurance(), "insurance");
                    int max = Math.max(1, extras.insurance().config.getInt("max-days", 30));
                    List<String[]> buttons = new ArrayList<>();
                    for (int days : new int[] {1, 7, max}) {
                        if (days <= max && buttons.stream().noneMatch(b -> b[1].endsWith(" " + days))) {
                            buttons.add(new String[] {plugin.lang().get(player, "suggest-insurance", "%days%", String.valueOf(days)),
                                    "/" + label + " buy " + days});
                        }
                    }
                    suggest(plugin, player, buttons);
                }
            }
            case "referral" -> feature(plugin, player, extras.referrals());
            case "menu" -> extras.mainMenu().open(player, false);
            case "boosters" -> {
                if (extras.boosters().enabled()) {
                    extras.boosters().open(player);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "jobs" -> {
                if (extras.jobs().enabled()) {
                    extras.jobs().open(player);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "job" -> {
                // job:<профессия> — устроиться / уволиться (для NPC) / join or quit (for NPCs)
                if (extras.jobs().enabled()) {
                    extras.jobs().npc(player, rest);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "open" -> {
                // 1.4.5: open:<меню из menus/> / open:<a menu from menus/>
                if (!extras.customMenus().open(player, rest, false, false)) {
                    return true;
                }
            }
            case "deposits" -> feature(plugin, player, extras.terms());
            // 1.5.1: achievements:anarchy, collections:survival, contracts:anarchy — меню этой карты, даже из хаба / that map's menu, even from the hub
            case "achievements" -> extras.achievements().open(player, rest);
            case "collections" -> extras.collections().open(player, rest);
            case "contracts" -> extras.contracts().open(player, rest);
            case "liveauction" -> extras.liveAuction().open(player);
            case "mystats" -> {
                if (extras.myStats().enabled()) {
                    extras.myStats().open(player);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "orders" -> {
                if (rest != null && !rest.isBlank()) {
                    extras.orders().openMap(player, rest); // orders:anarchy — заявки этой карты / that map's orders
                } else {
                    feature(plugin, player, extras.orders());
                }
            }
            case "market" -> {
                if (rest != null && !rest.isBlank()) {
                    extras.market().openMap(player, rest); // market:anarchy — биржа этой карты / that map's market
                } else {
                    feature(plugin, player, extras.market());
                }
            }
            case "findshop" -> {
                if (extras.playerShops().enabled()) {
                    extras.playerShops().find(player, rest, 0); // findshop:diamond — сразу поиск / a search at once
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "myshops" -> {
                if (extras.playerShops().enabled()) {
                    extras.playerShops().mine(player, 0);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "vote" -> {
                if (extras.votes().enabled()) {
                    extras.votes().show(player);
                } else {
                    plugin.lang().send(player, "feature-disabled");
                }
            }
            case "sellchest" -> feature(plugin, player, extras.sellChests());
            case "loan" -> feature(plugin, player, extras.loans());
            case "privats" -> feature(plugin, player, extras.privateBlocks());
            case "trade" -> feature(plugin, player, extras.trade());
            case "lend" -> feature(plugin, player, extras.playerLoans());
            case "coins" -> feature(plugin, player, extras.coins());
            case "promo" -> feature(plugin, player, extras.promoCodes());
            case "banknote" -> player.performCommand(core(plugin, "withdraw", "withdraw"));
            case "payrequest" -> player.performCommand(core(plugin, "payrequest", "payrequest"));
            default -> {
                return false;
            }
        }
        return true;
    }
}

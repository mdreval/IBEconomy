package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.util.Text;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

/**
 * 1.6.0: кнопки редактора у арен, дуэлей и событий: топор, новая арена, граница, невидимая ограда, жители, «начать сейчас».
 * 1.6.0: the editor's buttons of arenas, duels and events: the axe, a new arena, the border, the invisible fence, villagers, "start now".
 */
final class PvpEditor {
    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    private final YamlCards cards;

    PvpEditor(IBEconomy plugin, Editor editor, PlacedEditor placed, YamlCards cards) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
        this.cards = cards;
        cards.bossArenas = this::bossArenas;
        cards.above.put("arenas", this::arenas);
        cards.inside.put("arenas", this::arena);
        cards.inside.put("duels", (player, menu, id, again) -> {
            this.npc(player, menu, 2, "pe-npc-duel", "duelist", "");
            this.look(player, menu, 3, "duel", Material.DIAMOND_SWORD, again);
            menu.set(5, this.placed.item(player, Material.IRON_CHESTPLATE, "pe-duel-kits"), click -> this.cards.list(click.player(), MoreBooks.duelKits(), 0, again));
        });
        cards.inside.put("duelkits", (player, menu, id, again) -> {
            if (id == null) {
                return;
            }
            DuelKits kits = this.plugin.extras().duels().kits();
            menu.set(2, this.placed.item(player, Material.LIME_DYE, "pe-kit-save"), click -> {
                Map<String, Object> mine = click.shift() ? kits.snapshot(click.player()) : Map.of();
                if (click.shift() && mine.isEmpty()) {
                    this.plugin.lang().send(click.player(), "pe-kit-empty");
                } else if (click.shift()) {
                    this.cards.write(click.player(), DuelKits.FILE, id, "edit", Map.of(List.of("kits", id, "items"), mine));
                    again.accept(click.player());
                }
            });
            List<String> inside = new ArrayList<>(kits.lines(id));
            inside.addAll(this.placed.lines(player, "pe-kit-inside-lore"));
            menu.set(3, Menu.item(Material.BOOK, Text.color(this.plugin.lang().get(player, "pe-kit-inside")), inside), click -> this.kit(click.player(), id, kits.raw(id), again));
            menu.set(5, this.placed.item(player, Material.CHEST, "pe-kit-take"), click -> kits.hand(click.player(), id));
        });
        cards.inside.put("trap", (player, menu, id, again) -> {
            menu.set(2, this.placed.item(player, Material.CRAFTING_TABLE, "pe-recipe"), click -> this.recipe(click.player(), Trap.FILE, List.of("recipe", "grid"), this.plugin.extras().trap().item(1), -1, again));
            menu.set(4, this.plugin.extras().trap().item(1), null);
            menu.set(5, this.placed.item(player, Material.CHEST, "pe-take"), click -> Goods.give(this.plugin, click.player(), this.plugin.extras().trap().item(1), 1));
            menu.set(6, this.placed.item(player, Material.EMERALD, "pe-trap-shop"), null);
        });
        cards.first.put("battle", new YamlCards.First() {
            @Override
            public org.bukkit.inventory.ItemStack icon(Player viewer) {
                Trap trap = PvpEditor.this.plugin.extras().trap();
                List<String> lore = new java.util.ArrayList<>(PvpEditor.this.placed.lines(viewer, !trap.enabled() ? "pe-trap-off" : trap.trapMaps().isEmpty() ? "pe-trap-nomap" : "pe-trap-on"));
                return Menu.item(trap.enabled() ? trap.item(1).getType() : Material.GRAY_DYE, trap.item(1).getItemMeta().getDisplayName(), lore);
            }

            @Override
            public void open(Player viewer, Consumer<Player> back) {
                PvpEditor.this.cards.card(viewer, MoreBooks.trap(), null, back);
            }
        });
        cards.inside.put("battle", (player, menu, id, again) -> {
            org.bukkit.inventory.ItemStack item = id == null ? null : this.plugin.extras().battleItems().item(id, 1);
            if (item == null) {
                return;
            }
            menu.set(2, this.placed.item(player, Material.CRAFTING_TABLE, "pe-recipe"), click -> this.recipe(click.player(), BattleItems.FILE, List.of("items", id, "recipe", "grid"), item, -1, again));
            menu.set(4, item, null);
            menu.set(5, this.placed.item(player, Material.CHEST, "pe-take"), click -> Goods.give(this.plugin, click.player(), item, 1));
            menu.set(6, this.placed.item(player, Material.EMERALD, "pe-battle-shop"), null);
        });
        cards.inside.put("courier", (player, menu, id, again) -> {
            this.npc(player, menu, 2, "pe-npc-courier", "courier", "");
            this.look(player, menu, 3, "courier", Material.LEATHER_BOOTS, again);
        });
        for (String kind : List.of("trader")) {
            cards.inside.put(kind, (player, menu, id, again) -> this.event(player, menu, kind, "", again));
        }
        for (String kind : List.of("airdrop", "contest", "boss", "deathchest")) {
            cards.above.put(kind, (player, menu, again) -> this.event(player, menu, kind, "", again));
            cards.inside.put(kind, (player, menu, id, again) -> this.event(player, menu, kind, id == null ? "" : id, again));
        }
    }

    /** 1.6.2: вещи кита по местам: количество, убрать, добавить. / The kit's items in their places: the amount, remove, add. */
    private void kit(Player player, String id, Map<Integer, Map<String, Object>> now, Consumer<Player> back) {
        DuelKits kits = this.plugin.extras().duels().kits();
        Menu menu = new Menu(6, Menu.fit(Text.strip(this.placed.text(player, "pe-kit-inside")) + ": " + Text.strip(Text.color(kits.name(id, player))))).admin();
        now.forEach((slot, raw) -> {
            org.bukkit.inventory.ItemStack icon = kits.one(raw);
            if (icon == null) {
                return;
            }
            Material material = icon.getType();
            int most = material.getMaxDurability() > 0 ? 1 : 99;
            int amount = icon.getAmount();
            org.bukkit.inventory.meta.ItemMeta meta = icon.getItemMeta();
            if (meta != null) {
                List<String> lore = new ArrayList<>(meta.hasLore() && meta.getLore() != null ? meta.getLore() : List.of());
                lore.addAll(this.placed.lines(player, most == 1 ? "pe-kit-one-lore" : "pe-kit-slot-lore", "%amount%", String.valueOf(amount)));
                meta.setLore(lore);
                icon.setItemMeta(meta);
            }
            menu.set(cell(slot), icon, click -> {
                int step = click.shift() ? 16 : 1;
                int next = click.right() ? amount - step : Math.min(most, amount == 1 && step > 1 ? step : amount + step);
                if (next == amount) {
                    return;
                }
                if (next <= 0) {
                    now.remove(slot);
                } else {
                    raw.put("amount", next);
                    if (next > material.getMaxStackSize()) {
                        raw.put("max-stack", 99);
                    }
                }
                this.saveKit(click.player(), id, now, back);
            });
        });
        menu.set(8, this.placed.item(player, Material.BOOK, "pe-kit-help"), null);
        menu.set(45, Menu.item(Material.ARROW, this.placed.text(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        menu.onInventory(item -> {
            int free = java.util.stream.IntStream.range(0, 36).filter(i -> !now.containsKey(i)).findFirst().orElse(-1);
            if (free >= 0 && !this.plugin.extras().menuItems().ours(item)) {
                now.put(free, DuelKits.write(item));
                this.saveKit(player, id, now, back);
            }
        });
        menu.open(player);
    }

    /** Ячейка инвентаря → место в окне: броня и вторая рука вверху, нижний ряд внизу. / A slot → the place in the window: armour and the second hand on top, the hotbar below. */
    private static int cell(int slot) {
        return slot < 9 ? 36 + slot : slot < 36 ? slot : slot == 40 ? 4 : 39 - slot;
    }

    private void saveKit(Player player, String id, Map<Integer, Map<String, Object>> now, Consumer<Player> back) {
        this.cards.write(player, DuelKits.FILE, id, "edit", Map.of(List.of("kits", id, "items"), DuelKits.places(now)));
        this.kit(player, id, now, back);
    }

    private void npc(Player player, Menu menu, int slot, String key, String preset, String action) {
        menu.set(slot, this.placed.item(player, Material.VILLAGER_SPAWN_EGG, key), click -> {
            click.player().closeInventory();
            if (this.plugin.extras().traders().enabled()) {
                this.plugin.extras().traders().place(click.player(), preset, "", action);
            } else {
                this.plugin.lang().send(click.player(), "feature-disabled");
            }
        });
    }

    /** Вид окна: заголовок, цвет, рамка. / The window's look: the title, colour, frame. */
    private void look(Player player, Menu menu, int slot, String id, Material icon, Consumer<Player> again) {
        menu.set(slot, this.placed.item(player, Material.PAINTING, "pe-look"), click -> this.cards.card(click.player(), WindowLooks.book(id, icon), null, again));
    }

    // ------------------------------------------------------------------ events

    private void event(Player player, Menu menu, String kind, String what, Consumer<Player> again) {
        MapEvent event = this.plugin.extras().liveEvents().one(kind);
        if (event instanceof ArenaEvent boss) {
            this.boss(player, menu, boss, what, again);
            this.npc(player, menu, 6, "pe-npc-events", "event-keeper", "");
            this.look(player, menu, 7, kind, LiveEvents.icon(kind), again);
            if (kind.equals("boss") && !what.isBlank()) { // 1.6.2: призы — в карточке босса / the prizes are in the boss's card
                menu.set(3, this.placed.item(player, Material.GOLD_BLOCK, "me2-boss-prizes"), click -> this.cards.list(click.player(), MoreBooks.bossPlaces(what), 0, again));
            }
            return;
        }
        List<String> maps = event.eventMaps();
        String here = this.plugin.service().groupOf(player.getUniqueId());
        String live = maps.stream().filter(event::live).map(map -> Text.strip(this.plugin.groupDisplayName(map, player))).collect(java.util.stream.Collectors.joining(", "));
        menu.set(2, this.placed.item(player, Material.LIME_DYE, "pe-start", "%live%", live.isEmpty() ? "-" : live), click -> this.on(click.player(), maps, here, again, map -> this.plugin.extras().liveEvents().admin(player, event, map, true, what)));
        menu.set(1, this.placed.item(player, Material.RED_DYE, "pe-stop", "%live%", live.isEmpty() ? "-" : live), click -> {
            maps.stream().filter(event::live).forEach(map -> this.plugin.extras().liveEvents().admin(player, event, map, false, what));
            this.plugin.tasks().playerLater(click.player(), () -> again.accept(click.player()), 5L);
        });
        this.npc(player, menu, 6, "pe-npc-events", "event-keeper", "");
        this.look(player, menu, 7, kind, LiveEvents.icon(kind), again);
    }

    /** Рецепт трапки по клеткам: клик по клетке, потом по вещи в своём инвентаре. / The trap's recipe cell by cell: click a cell, then an item in the own inventory. */
    private void recipe(Player player, String file, List<String> path, org.bukkit.inventory.ItemStack result, int chosen, Consumer<Player> back) {
        List<String> now = new ArrayList<>(this.cards.yaml(file).getStringList(String.join(".", path)));
        while (now.size() < 9) {
            now.add("-");
        }
        Menu menu = new Menu(5, Text.strip(this.placed.text(player, "pe-recipe"))).admin().framed();
        for (int i = 0; i < 9; i++) {
            int cell = i;
            Material material = Material.matchMaterial(now.get(i));
            boolean empty = material == null || !material.isItem() || material.isAir();
            org.bukkit.inventory.ItemStack icon = this.placed.item(player, empty ? Material.LIGHT_GRAY_STAINED_GLASS_PANE : material, cell == chosen ? "pe-cell-on" : "pe-cell", "%item%", empty ? "-" : Auction.itemName(new org.bukkit.inventory.ItemStack(material)));
            menu.set(Trap.CELLS[i], cell == chosen ? Menu.glow(icon) : icon, click -> {
                if (click.right() && !empty) {
                    now.set(cell, "-");
                    this.saveRecipe(click.player(), file, path, result, now, back);
                } else {
                    this.recipe(click.player(), file, path, result, cell, back);
                }
            });
        }
        menu.set(25, result, null);
        menu.set(23, this.placed.item(player, Material.BOOK, "pe-recipe-help"), null);
        menu.set(36, Menu.item(Material.ARROW, this.placed.text(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        menu.onInventory(item -> {
            int cell = chosen >= 0 ? chosen : java.util.stream.IntStream.range(0, 9).filter(i -> now.get(i).equals("-")).findFirst().orElse(-1);
            if (cell >= 0) {
                now.set(cell, item.getType().name());
                this.saveRecipe(player, file, path, result, now, back);
            }
        });
        menu.open(player);
    }

    private void saveRecipe(Player player, String file, List<String> path, org.bukkit.inventory.ItemStack result, List<String> cells, Consumer<Player> back) {
        this.cards.write(player, file, Text.strip(this.placed.text(player, "pe-recipe")), "edit", Map.of(path, new ArrayList<>(cells)));
        this.recipe(player, file, path, result, -1, back);
    }

    /** Босс: на какой арене начать или остановить — выбор из всех PvP-арен, первой строкой «на всех». / The boss: where to start or stop — a choice of all the PvP arenas, "in all" goes first. */
    private void boss(Player player, Menu menu, ArenaEvent boss, String what, Consumer<Player> again) {
        List<Arenas.Arena> on = boss.all().stream().filter(arena -> boss.inArena(arena.id)).toList();
        String live = on.isEmpty() ? "-" : String.join(", ", on.stream().map(arena -> Text.strip(this.plugin.extras().arenas().name(arena, player))).toList());
        menu.set(2, this.placed.item(player, Material.LIME_DYE, "pe-start", "%live%", live), click -> this.arena(click.player(), boss, boss.all(), true, what, again));
        menu.set(1, this.placed.item(player, Material.RED_DYE, "pe-stop-boss", "%live%", live), click -> this.arena(click.player(), boss, boss.all().stream().filter(arena -> boss.inArena(arena.id)).toList(), false, what, again));
    }

    private void arena(Player player, ArenaEvent boss, List<Arenas.Arena> all, boolean start, String what, Consumer<Player> again) {
        if (all.size() < 2) {
            player.closeInventory();
            boss.admin(player, all, start, what);
            return;
        }
        List<PlacedEditor.Option> options = new ArrayList<>();
        options.add(new PlacedEditor.Option(ArenaEvent.EVERY, Material.NETHER_STAR, this.placed.text(player, "bo-all-arenas"), List.of()));
        all.forEach(arena -> options.add(this.option(player, boss, arena, start ? Material.IRON_SWORD : Material.RED_DYE, List.of())));
        this.placed.pick(player, Text.strip(this.placed.text(player, start ? "pe-start" : "pe-stop-boss", "%live%", "-")), options, "", 0, id -> {
            player.closeInventory();
            boss.admin(player, id.equals(ArenaEvent.EVERY) ? all : all.stream().filter(arena -> arena.id.equals(id)).toList(), start, what);
        }, again);
    }

    private PlacedEditor.Option option(Player player, ArenaEvent boss, Arenas.Arena arena, Material icon, List<String> more) {
        Arenas arenas = this.plugin.extras().arenas();
        List<String> lore = new ArrayList<>(List.of(Text.color("&7" + Text.strip(this.plugin.groupDisplayName(arenas.group(arena), player)))));
        if (boss.inArena(arena.id)) {
            lore.add(this.placed.text(player, boss instanceof Boss ? "bo-here" : "dc-here"));
        }
        lore.addAll(more);
        return new PlacedEditor.Option(arena.id, icon, Text.color("&f") + arenas.name(arena, player), lore);
    }

    /** Настройка «На каких аренах»: зелёные — отмечены. / The "Which arenas" setting: the green ones are marked. */
    void bossArenas(Player player, String label, List<String> now, Consumer<List<String>> save, Consumer<Player> back) {
        ArenaEvent boss = label.equals("cd-death-arenas") ? this.plugin.extras().deathChest() : this.plugin.extras().boss();
        boolean every = now.stream().anyMatch(ArenaEvent.EVERY::equalsIgnoreCase);
        List<String> on = List.of(Text.color("&a✔"));
        List<String> off = List.of(); // «клик — выбрать» добавит само окно / the window adds "click to pick" itself
        List<PlacedEditor.Option> options = new ArrayList<>();
        options.add(new PlacedEditor.Option(ArenaEvent.EVERY, every ? Material.LIME_DYE : Material.GRAY_DYE, this.placed.text(player, "bo-all-arenas"), every ? on : off));
        for (Arenas.Arena arena : boss.all()) {
            boolean marked = !every && now.stream().anyMatch(arena.id::equalsIgnoreCase);
            options.add(this.option(player, boss, arena, marked ? Material.LIME_DYE : Material.GRAY_DYE, marked ? on : off));
        }
        this.placed.pick(player, Text.strip(this.placed.text(player, label)), options, "", 0, id -> {
            List<String> next = new ArrayList<>(id.equals(ArenaEvent.EVERY) || every ? List.of() : now);
            if (id.equals(ArenaEvent.EVERY) ? !every : !next.removeIf(id::equalsIgnoreCase)) {
                next.add(id);
            }
            save.accept(next);
        }, back);
    }

    /** На своей карте — сразу; иначе выбрать из отмеченных. / On the own map at once; else pick one of the marked maps. */
    private void on(Player player, List<String> maps, String here, Consumer<Player> again, Consumer<String> done) {
        if (maps.isEmpty()) {
            this.plugin.lang().send(player, "mx-no-maps");
            this.plugin.lang().sendRaw(player, "mx-no-maps-admin");
            return;
        }
        String one = maps.contains(here) ? here : maps.size() == 1 ? maps.get(0) : null;
        if (one != null) {
            player.closeInventory();
            done.accept(one);
            return;
        }
        List<PlacedEditor.Option> options = maps.stream().map(map -> new PlacedEditor.Option(map, Material.FILLED_MAP, Text.color("&a") + Text.strip(this.plugin.groupDisplayName(map, player)), List.of())).toList();
        this.placed.pick(player, Text.strip(this.placed.text(player, "pe-start", "%live%", "-")), options, "", 0, map -> {
            player.closeInventory();
            done.accept(map);
        }, again);
    }

    // ------------------------------------------------------------------ the list of arenas

    private void arenas(Player player, Menu menu, Consumer<Player> again) {
        menu.set(1, this.placed.item(player, Material.GOLDEN_AXE, "pe-axe"), click -> {
            click.player().closeInventory();
            this.plugin.extras().mines().giveWand(click.player());
        });
        Location[] marked = this.plugin.extras().mines().marked(player);
        String now = marked == null ? this.placed.text(player, "pe-not-marked") : this.placed.text(player, "pe-marked", "%size%", String.valueOf(size(marked)), "%radius%", String.valueOf((int) Math.round(radius(marked))));
        menu.set(4, this.placed.item(player, Material.IRON_SWORD, "pe-new-pvp", "%now%", now), click -> this.shape(click.player(), false, again));
        menu.set(6, this.placed.item(player, Material.GOLDEN_SWORD, "pe-new-duel", "%now%", now), click -> this.shape(click.player(), true, again));
        this.look(player, menu, 7, "arena", Material.IRON_SWORD, again);
        menu.set(2, this.placed.item(player, Material.VILLAGER_SPAWN_EGG, "pe-npcs"), click -> this.npcs(click.player(), again));
    }

    private void npcs(Player player, Consumer<Player> back) {
        Menu menu = new Menu(3, this.placed.text(player, "pe-npcs")).admin().framed();
        this.npc(player, menu, 11, "pe-npc-enter", "arena-keeper", "");
        this.npc(player, menu, 13, "pe-npc-exit", "arena-exit", "");
        this.npc(player, menu, 15, "pe-npc-duel", "duelist", "");
        menu.set(18, Menu.item(Material.ARROW, this.placed.text(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        menu.open(player);
    }

    private static double radius(Location[] marked) {
        return Math.max(3, Math.hypot(marked[0].getX() - marked[1].getX(), marked[0].getZ() - marked[1].getZ()));
    }

    private static String size(Location[] marked) {
        return (Math.abs(marked[0].getBlockX() - marked[1].getBlockX()) + 1) + "×" + (Math.abs(marked[0].getBlockZ() - marked[1].getBlockZ()) + 1);
    }

    /** Кнопка в чате после двух углов. / The chat button after two corners. */
    void make(Player player, boolean duel) {
        this.shape(player, duel, this.plugin.extras().editor()::arenas);
    }

    /** Круг или прямоугольник. / A circle or a rectangle. */
    private void shape(Player player, boolean duel, Consumer<Player> again) {
        Location[] marked = this.plugin.extras().mines().marked(player);
        if (marked == null) {
            player.closeInventory();
            this.plugin.lang().send(player, "pe-mark-first");
            this.plugin.extras().mines().giveWand(player);
            return;
        }
        this.pickShape(player, marked, circle -> this.create(player, duel, circle, marked, again), again);
    }

    private void pickShape(Player player, Location[] marked, Consumer<Boolean> done, Consumer<Player> back) {
        Menu menu = new Menu(3, this.placed.text(player, "pe-shape")).admin().framed();
        menu.set(11, this.placed.item(player, Material.ENDER_PEARL, "pe-circle", "%radius%", String.valueOf((int) Math.round(radius(marked)))), click -> done.accept(true));
        menu.set(15, this.placed.item(player, Material.MAP, "pe-box", "%size%", size(marked)), click -> done.accept(false));
        menu.set(18, Menu.item(Material.ARROW, this.placed.text(player, "ah-back"), List.of()), click -> back.accept(click.player()));
        menu.open(player);
    }

    /** Место арены из отметки топора. / The arena's place from the axe's marks. */
    private static Map<String, Object> area(Location[] marked, boolean circle) {
        Location a = marked[0];
        Location b = marked[1];
        int marks = Math.min(a.getBlockY(), b.getBlockY());
        boolean tall = !circle && Math.abs(a.getBlockY() - b.getBlockY()) >= 4;
        int low = tall ? marks : ground(marked, circle, marks);
        int high = Math.max(a.getBlockY(), b.getBlockY());
        Map<String, Object> all = new LinkedHashMap<>();
        all.put("world", a.getWorld().getName());
        all.put("shape", circle ? "circle" : "box");
        all.put("x", a.getBlockX() + 0.5);
        all.put("z", a.getBlockZ() + 0.5);
        if (circle) {
            all.put("radius", (double) Math.round(radius(marked)));
        } else {
            all.put("x2", b.getBlockX() + 0.5);
            all.put("z2", b.getBlockZ() + 0.5);
        }
        // низ — самый низкий пол внутри, верх — 20 блоков над ним, но не ниже отметки; прямоугольнику отметили дно и верх — ровно их
        // the bottom is the lowest floor inside, the top is 20 blocks above it but not below the mark; a rectangle marked bottom and top — exactly them
        all.put("level", circle ? a.getBlockY() : low);
        all.put("min-y", low);
        all.put("max-y", Math.min(a.getWorld().getMaxHeight() - 2, tall ? high : Math.max(high, low + 20)));
        return all;
    }

    /** Самый низкий пол внутри отметки: в середине может быть постамент, а отмечать могли край ямы. / The lowest floor inside the marks: there may be a pedestal in the middle, or the pit's edge was marked. */
    private static int ground(Location[] marked, boolean circle, int from) {
        org.bukkit.World world = marked[0].getWorld();
        double radius = circle ? radius(marked) - 1 : 0;
        int x1 = circle ? (int) (marked[0].getX() - radius) : Math.min(marked[0].getBlockX(), marked[1].getBlockX());
        int x2 = circle ? (int) (marked[0].getX() + radius) : Math.max(marked[0].getBlockX(), marked[1].getBlockX());
        int z1 = circle ? (int) (marked[0].getZ() - radius) : Math.min(marked[0].getBlockZ(), marked[1].getBlockZ());
        int z2 = circle ? (int) (marked[0].getZ() + radius) : Math.max(marked[0].getBlockZ(), marked[1].getBlockZ());
        int step = Math.max(1, Math.max(x2 - x1, z2 - z1) / 40);
        int low = from;
        try {
            for (int x = x1; x <= x2; x += step) {
                for (int z = z1; z <= z2; z += step) {
                    if (circle && Math.hypot(x + 0.5 - marked[0].getX(), z + 0.5 - marked[0].getZ()) > radius || !world.isChunkLoaded(x >> 4, z >> 4)) {
                        continue;
                    }
                    for (int y = from; y >= Math.max(world.getMinHeight(), from - 16); y--) {
                        if (!world.getBlockAt(x, y, z).isPassable()) {
                            low = Math.min(low, y);
                            break; // глубже 16 — это уже не пол, а пропасть / deeper than 16 is an abyss, not a floor
                        }
                    }
                }
            }
        } catch (RuntimeException exception) {
            return from - 5; // чужой регион Folia / another Folia region
        }
        return low;
    }

    private void create(Player player, boolean duel, boolean circle, Location[] marked, Consumer<Player> back) {
        List<String> ids = this.cards.ids(MoreBooks.arenas());
        int number = 1;
        while (ids.contains((duel ? "duel-" : "pvp-") + number)) {
            number++;
        }
        String id = (duel ? "duel-" : "pvp-") + number;
        Map<String, Object> one = new LinkedHashMap<>();
        one.put("type", duel ? "duel" : "pvp");
        one.put("name", (duel ? "{t:ar-name-duel} " : "{t:ar-name-pvp} ") + number); // на языке каждого игрока / in every player's language
        one.put("icon", duel ? "GOLDEN_SWORD" : "IRON_SWORD");
        one.put("enabled", true);
        one.putAll(area(marked, circle));
        one.put("entry", "random");
        one.put("points", List.of());
        one.put("exit", "");
        one.put("protect-seconds", 5);
        one.put("leave-seconds", 0);
        one.put("keep-items", false);
        one.put("keep-levels", true);
        one.put("heal-on-kill", false);
        one.put("max-players", 0);
        one.put("entry-price", 0);
        one.put("closed", true);
        one.put("roof", "flat");
        one.put("dome-height", 0);
        one.put("priority", 15);
        one.put("allow", Arenas.RULES.stream().filter(rule -> !List.of("chorus", "elytra", "fly").contains(rule)).toList());
        one.put("forbidden", List.of());
        Map<List<String>, Object> all = new LinkedHashMap<>();
        one.forEach((key, value) -> all.put(List.of("arenas", id, key), value));
        Map.<String, Object>of("money", duel ? 0 : 100, "currency", "", "items", List.of(), "commands", List.of()).forEach((key, value) -> all.put(List.of("arenas", id, "reward", key), value));
        this.joinMaps(Arenas.FILE, marked[0].getWorld().getName(), all);
        if (this.cards.write(player, Arenas.FILE, id, "create", all)) {
            if (duel) { // дуэли без карты не работают: карта арены отмечается и там / duels don't work without a map: the arena's map is marked there too
                Map<List<String>, Object> more = new LinkedHashMap<>();
                this.joinMaps(Duels.FILE, marked[0].getWorld().getName(), more);
                if (!more.isEmpty()) {
                    this.cards.write(player, Duels.FILE, id, "edit", more);
                }
            }
            this.plugin.extras().mines().unmark(player);
            this.plugin.lang().send(player, "pe-created", "%name%", id, "%map%", this.plugin.groupDisplayName(this.map(marked[0].getWorld().getName()), player));
            this.plugin.lang().sendRaw(player, "pe-heights", "%low%", String.valueOf(one.get("min-y")), "%high%", String.valueOf(one.get("max-y")));
            if (duel) {
                this.plugin.lang().sendRaw(player, "pe-two-points");
            }
            if (!WorldGuardBridge.available()) {
                this.plugin.lang().sendRaw(player, "pe-no-worldguard");
            }
            this.cards.card(player, MoreBooks.arenas(), id, back);
        } else {
            back.accept(player);
        }
    }

    /** Как отметить этот мир: его карта, а вне world-groups — он сам. / How to mark this world: its map, and outside world-groups — the world itself. */
    private String map(String world) {
        String group = this.plugin.service().groupOfWorld(world);
        return group.equals("default") ? world : group;
    }

    /** Карта сама попадает в maps файла. / The map joins the file's maps by itself. */
    private void joinMaps(String file, String world, Map<List<String>, Object> changes) {
        String group = this.plugin.service().groupOfWorld(world);
        List<String> maps = new ArrayList<>(this.cards.yaml(file).getStringList("maps"));
        boolean known = maps.stream().anyMatch(one -> {
            String resolved = this.plugin.service().groups().resolve(one);
            return group.equalsIgnoreCase(resolved == null ? one : resolved) || group.equals("default") && one.equalsIgnoreCase(world);
        });
        if (!known) {
            maps.add(this.map(world));
            changes.put(List.of("maps"), maps);
        }
    }

    // ------------------------------------------------------------------ one arena

    private void arena(Player player, Menu menu, String id, Consumer<Player> again) {
        if (id == null) {
            return;
        }
        Arenas arenas = this.plugin.extras().arenas();
        Arenas.Arena arena = arenas.arena(id);
        ConfigurationSection cfg = this.cards.yaml(Arenas.FILE).getConfigurationSection("arenas." + id);
        if (cfg == null) {
            return;
        }
        boolean duel = cfg.getString("type", "pvp").toLowerCase(Locale.ROOT).equals("duel");
        menu.set(1, this.placed.item(player, Material.ENDER_PEARL, "pe-go"), arena == null ? null : click -> {
            Location at = arena.centre();
            if (at == null) {
                return;
            }
            click.player().closeInventory();
            at.setY(cfg.getDouble("level", arena.minY) + 1);
            Player who = click.player();
            at.setYaw(who.getLocation().getYaw());
            arenas.near(arena, at, place -> { // в середине постамент — встанем рядом или на него, не внутрь / a pedestal in the middle — beside it or on it, never inside
                if (place == null) {
                    this.plugin.lang().send(who, "ar-no-spot");
                } else {
                    this.plugin.tasks().player(who, () -> Spot.teleport(who, place));
                }
            });
        });
        menu.set(2, this.placed.item(player, Material.REDSTONE, "pe-border"), arena == null ? null : click -> {
            click.player().closeInventory();
            if (!click.player().getWorld().getName().equalsIgnoreCase(arena.world)) {
                this.plugin.lang().send(click.player(), "pe-other-world", "%world%", arena.world);
                return;
            }
            arenas.show(click.player(), arena);
            this.plugin.lang().send(click.player(), "pe-border-on");
        });
        boolean fenced = arena != null && arenas.fenced(arena);
        menu.set(3, this.placed.item(player, fenced ? Material.STRUCTURE_VOID : Material.BARRIER, fenced ? "pe-unfence" : "pe-fence"), arena == null ? null : click -> {
            click.player().closeInventory();
            if (arenas.fenced(arena)) {
                arenas.unfence(click.player(), arena);
            } else {
                arenas.fence(click.player(), arena);
            }
        });
        menu.set(5, this.placed.item(player, Material.GOLDEN_AXE, "pe-remark"), click -> {
            Location[] marked = this.plugin.extras().mines().marked(click.player());
            if (marked == null) {
                click.player().closeInventory();
                this.plugin.lang().send(click.player(), "pe-mark-first");
                this.plugin.extras().mines().giveWand(click.player());
                return;
            }
            this.pickShape(click.player(), marked, circle -> {
                Map<List<String>, Object> all = new LinkedHashMap<>();
                for (String key : List.of("radius", "x2", "z2")) {
                    if (cfg.isSet(key)) {
                        all.put(List.of("arenas", id, key), null);
                    }
                }
                area(marked, circle).forEach((key, value) -> all.put(List.of("arenas", id, key), value));
                this.joinMaps(Arenas.FILE, marked[0].getWorld().getName(), all);
                this.cards.write(player, Arenas.FILE, id, "edit", all);
                this.plugin.extras().mines().unmark(player);
                again.accept(player);
            }, again);
        });
        String exit = cfg.getString("exit", "");
        Location out = Spot.read(exit);
        menu.set(6, this.placed.item(player, Material.OAK_DOOR, "pe-exit", "%where%", out == null ? this.placed.text(player, "pe-exit-back") : out.getWorld().getName() + " " + Spot.words(out)), click -> {
            boolean clear = click.shift() && click.right();
            this.cards.write(click.player(), Arenas.FILE, id, "edit", YamlCards.single(List.of("arenas", id, "exit"), clear ? "" : Spot.write(click.player().getLocation())));
            again.accept(click.player());
        });
        if (duel) {
            this.npc(player, menu, 7, "pe-npc-duel", "duelist", "");
            this.npc(player, menu, 0, "pe-npc-duel-exit", "arena-exit", "");
            menu.set(8, this.placed.item(player, Material.SPYGLASS, "pe-test"), arena == null ? null : click -> {
                click.player().closeInventory();
                this.plugin.extras().duels().test(click.player(), id);
            });
        } else {
            this.npc(player, menu, 7, "pe-npc-this", "arena-keeper", "arena:" + id);
        }
    }
}

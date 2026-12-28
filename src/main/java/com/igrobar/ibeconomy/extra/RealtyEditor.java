package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;

/**
 * 1.5.6: недвижимость мышкой: отметили два угла топориком → продажа или аренда, цена, валюта, приоритет → «Создать». Регион WorldGuard
 * плагин делает сам. Правится копия (Draft): игроки видят старую цену, пока админ не нажмёт «Сохранить».
 * 1.5.6: realty with the mouse: two corners marked with the axe → sale or rent, price, currency, priority → Create. The plugin makes the
 * WorldGuard region itself. A copy (Draft) is edited: players see the old price until the admin presses Save.
 */
final class RealtyEditor {
    static final String PERMISSION = "ibeconomy.realty.admin";
    private static final long[] STEPS = {1, 5, 10, 50, 100, 500, 1_000, 5_000, 10_000, 50_000, 100_000, 1_000_000};
    private static final BigDecimal MAX_PRICE = new BigDecimal("1000000000000");
    private static final int MAX_DAYS = 365;

    /** Что собираются выставить или уже выставили. / What is about to be listed or already is. */
    private static final class Draft {
        RealtyMarket.Listing old; // null — новое / new
        String world;
        int[] min;
        int[] max;
        String name = "";
        boolean rent;
        int days = 7;
        String currency;
        /** Цена и шаг помнятся для каждой валюты: 10000 $ не превратятся в 10000 рубинов. / Price and step per currency: $10000 never turns into 10000 rubies. */
        final Map<String, BigDecimal> prices = new HashMap<>();
        final Map<String, Integer> steps = new HashMap<>();
        boolean tall;
        Boolean label; // null — как в настройках / as in the settings
        int priority;
    }

    private final IBEconomy plugin;
    private final Editor editor;
    private final PlacedEditor placed;
    /** Новая недвижимость: настройки не теряются, если окно закрыли, чтобы переставить углы. / A new one: kept when the window is closed to move the corners. */
    private final Map<UUID, Draft> drafts = new ConcurrentHashMap<>();

    RealtyEditor(IBEconomy plugin, Editor editor, PlacedEditor placed) {
        this.plugin = plugin;
        this.editor = editor;
        this.placed = placed;
    }

    private RealtyMarket market() {
        return this.plugin.extras().realty();
    }

    static int priority(int now, int by) {
        // к ближайшему кратному 5, если шаг 5: 3 → 5, 7 → 5 / to the nearest multiple of 5 when the step is 5
        int next = Math.abs(by) == 5 ? (by > 0 ? Math.floorDiv(now, 5) + 1 : -Math.floorDiv(-now, 5) - 1) * 5 : now + by;
        return Math.max(-100, Math.min(1000, next));
    }

    /** Цена по ступенькам: +500 от 1250 — это 1500, −500 — 1000. / Price by steps: +500 from 1250 is 1500, −500 is 1000. */
    static BigDecimal step(BigDecimal price, long step, int times, boolean more) {
        BigDecimal size = BigDecimal.valueOf(step);
        BigDecimal count = BigDecimal.valueOf(times);
        BigDecimal next = more ? price.divide(size, 0, RoundingMode.FLOOR).add(count).multiply(size)
                : price.divide(size, 0, RoundingMode.CEILING).subtract(count).multiply(size);
        return next.max(BigDecimal.ZERO).min(MAX_PRICE);
    }

    static Material icon(RealtyMarket.Listing listing) {
        return listing.owner() != null ? Material.RED_BED : listing.rent() ? Material.YELLOW_BED : Material.GREEN_BED;
    }

    private String text(Player player, String key, Object... values) {
        return this.placed.text(player, key, values);
    }

    // ------------------------------------------------------------------ list

    double far(Player player, RealtyMarket.Listing listing) {
        String world = this.market().world(listing);
        WorldGuardBridge.Region region = world == null ? null : WorldGuardBridge.find(world, listing.region());
        return region == null ? Double.POSITIVE_INFINITY
                : PlacedEditor.box(player, world, region.minX(), region.minY(), region.minZ(), region.maxX(), region.maxY(), region.maxZ());
    }

    List<String> about(Player player, RealtyMarket.Listing listing) {
        List<String> lore = new ArrayList<>();
        lore.add(this.text(player, "realty-lore-map", "%map%", this.market().map(listing, player)));
        lore.add(this.text(player, listing.rent() ? "realty-lore-rent" : "realty-lore-sale",
                "%price%", this.market().currencyOf(listing).format(listing.record().amount()), "%days%", String.valueOf(listing.days())));
        if (listing.owner() != null) {
            long left = listing.record().until() - System.currentTimeMillis();
            lore.add(this.text(player, "realty-lore-owner", "%owner%", String.valueOf(this.plugin.service().nameOf(listing.owner())),
                    "%left%", left > 0 ? Feature.duration(left) : "-"));
        } else {
            lore.add(this.text(player, "ed-realty-free-now"));
        }
        return lore;
    }

    /** Список читается из базы не в игровом потоке. / The list is read from the database off the game thread. */
    void list(Player player, int page) {
        this.plugin.tasks().async(() -> {
            List<RealtyMarket.Listing> all = this.market().listings();
            this.plugin.tasks().player(player, () -> this.show(player, page, all));
        });
    }

    private void show(Player player, int page, List<RealtyMarket.Listing> found) {
        this.placed.leaveNear(player);
        Map<Long, Double> far = new HashMap<>();
        found.forEach(one -> far.put(one.record().id(), this.far(player, one)));
        List<RealtyMarket.Listing> all = new ArrayList<>(found);
        all.sort(Comparator.comparingDouble((RealtyMarket.Listing one) -> far.get(one.record().id())).thenComparing(RealtyMarket.Listing::region, String.CASE_INSENSITIVE_ORDER));
        int at = Editor.page(page, all.size());
        Menu menu = this.editor.list(player, this.text(player, "ed-realty"), at, Editor.pages(all.size()), next -> this.list(player, next), this.editor::open);
        menu.set(3, this.placed.item(player, Material.GOLDEN_AXE, "ed-mine-axe"), click -> {
            click.player().closeInventory();
            this.plugin.extras().mines().giveWand(click.player());
        });
        menu.set(4, this.placed.item(player, Material.LIME_BED, "ed-realty-new"), click -> this.create(click.player()));
        this.placed.undoButton(player, menu, 5, who -> this.list(who, at));
        long labelled = all.stream().filter(RealtyMarket.Listing::label).count();
        if (this.market().labels() && !all.isEmpty()) {
            menu.set(6, this.placed.item(player, Material.OAK_SIGN, "ed-realty-labels", "%now%", String.valueOf(labelled), "%all%", String.valueOf(all.size())), click -> {
                if (click.shift()) {
                    this.labelAll(click.player(), !click.right(), at);
                }
            });
        }
        if (all.isEmpty()) {
            menu.set(22, this.placed.item(player, Material.PAPER, "ed-realty-none"), null);
        }
        for (int i = 0; i < Auction.INNER.length && at * Auction.INNER.length + i < all.size(); i++) {
            RealtyMarket.Listing one = all.get(at * Auction.INNER.length + i);
            List<String> lore = this.about(player, one);
            lore.add(this.editor.far(player, far.get(one.record().id())));
            lore.addAll(this.placed.lines(player, "ed-holo-click"));
            menu.set(Auction.INNER[i], Menu.item(icon(one), Text.color("&e") + one.region(), lore), click -> this.card(click.player(), one.record().id(), at));
        }
        menu.open(player);
    }

    /** Надписи «Продаётся» сразу всем домам этого сервера. / "For sale" labels for every house of this server at once. */
    private void labelAll(Player player, boolean on, int page) {
        this.plugin.tasks().async(() -> {
            for (RealtyMarket.Listing one : this.market().listings()) {
                if (one.label() != on && this.market().hosted(one)) {
                    String extra = new RealtyMarket.Listing(null, one.world(), one.region(), one.rent(), one.days(), null, false, one.made(), on).extra(one.owner(), one.warned());
                    this.rewrite(one, one.record().group(), one.record().currency(), one.record().amount(), extra, one.record().until());
                }
            }
            this.plugin.audit("realty labels " + (on ? "on" : "off") + " for all by " + player.getName());
            this.list(player, page);
        });
    }

    // ------------------------------------------------------------------ new

    void create(Player player) {
        this.placed.leaveNear(player);
        Draft draft = this.drafts.computeIfAbsent(player.getUniqueId(), key -> new Draft());
        this.plugin.tasks().async(() -> {
            this.market().listings(); // свежие имена / fresh names
            this.plugin.tasks().player(player, () -> this.form(player, draft, this.editor::open));
        });
    }

    /**
     * Взять отмеченные углы. Готовый регион здесь выбрать нельзя нарочно: случайным кликом можно было бы продать весь хаб; для него — /realty add.
     * Take the marked corners. A ready region can't be picked here on purpose: a stray click could sell the whole hub; use /realty add for it.
     */
    private void locate(Player player, Draft draft) {
        draft.min = null;
        draft.max = null;
        Location[] marked = this.plugin.extras().mines().marked(player);
        if (marked == null) {
            return;
        }
        World world = marked[0].getWorld();
        draft.world = world.getName();
        draft.min = new int[] {Math.min(marked[0].getBlockX(), marked[1].getBlockX()), Math.min(marked[0].getBlockY(), marked[1].getBlockY()), Math.min(marked[0].getBlockZ(), marked[1].getBlockZ())};
        draft.max = new int[] {Math.max(marked[0].getBlockX(), marked[1].getBlockX()), Math.max(marked[0].getBlockY(), marked[1].getBlockY()), Math.max(marked[0].getBlockZ(), marked[1].getBlockZ())};
        if (draft.tall) {
            draft.min[1] = world.getMinHeight();
            draft.max[1] = Math.max(draft.max[1], world.getMaxHeight() - 1);
        }
        if (draft.name.isEmpty() || this.taken(world, draft.name)) {
            int number = 1;
            while (this.taken(world, "house-" + number)) {
                number++;
            }
            draft.name = "house-" + number;
        }
    }

    private boolean taken(World world, String name) {
        return WorldGuardBridge.exists(world, name) || this.market().known().stream().anyMatch(one -> one.region().equalsIgnoreCase(name));
    }

    /** Чужие регионы на этом месте (без самого себя). / Other regions here (without this one). */
    private List<WorldGuardBridge.Overlap> around(Draft draft) {
        if (draft.min == null) {
            return List.of();
        }
        List<WorldGuardBridge.Overlap> list = new ArrayList<>(WorldGuardBridge.overlapping(Bukkit.getWorld(draft.world), draft.min, draft.max));
        list.removeIf(one -> draft.old != null && one.id().equalsIgnoreCase(draft.old.region()));
        return list;
    }

    // ------------------------------------------------------------------ card

    void card(Player player, long id, int page) {
        this.plugin.tasks().async(() -> {
            RealtyMarket.Listing listing = this.market().listings().stream().filter(one -> one.record().id() == id).findFirst().orElse(null);
            this.plugin.tasks().player(player, () -> {
                if (listing == null) {
                    this.placed.gone(player, who -> this.list(who, page));
                } else if (!this.market().far(player, listing)) {
                    this.form(player, this.draft(listing), who -> this.list(who, page));
                }
            });
        });
    }

    private Draft draft(RealtyMarket.Listing listing) {
        Draft draft = new Draft();
        draft.old = listing;
        draft.name = listing.region();
        draft.world = this.market().world(listing);
        WorldGuardBridge.Region region = WorldGuardBridge.find(draft.world, listing.region());
        if (region != null) {
            draft.min = new int[] {region.minX(), region.minY(), region.minZ()};
            draft.max = new int[] {region.maxX(), region.maxY(), region.maxZ()};
        }
        draft.label = listing.label();
        draft.rent = listing.rent();
        draft.days = listing.days() > 0 ? listing.days() : draft.days;
        draft.currency = this.market().currencyOf(listing).id();
        draft.prices.put(draft.currency, listing.record().amount());
        Integer priority = WorldGuardBridge.priority(Bukkit.getWorld(draft.world), listing.region());
        draft.priority = priority == null ? 0 : priority;
        return draft;
    }

    private Currency currency(Draft draft) {
        Currency currency = this.market().currency(draft.currency);
        draft.currency = currency.id();
        return currency;
    }

    private BigDecimal price(Draft draft) {
        Currency currency = this.currency(draft);
        return currency.scale(draft.prices.computeIfAbsent(currency.id(), key -> BigDecimal.valueOf(currency.primary() ? 5_000 : 50)));
    }

    private long step(Draft draft) {
        Currency currency = this.currency(draft);
        return STEPS[draft.steps.computeIfAbsent(currency.id(), key -> currency.primary() ? 5 : 1)];
    }

    private boolean changed(Draft draft) {
        RealtyMarket.Listing old = draft.old;
        Integer priority = WorldGuardBridge.priority(Bukkit.getWorld(draft.world), old.region());
        return this.listingChanged(draft) || priority != null && priority != draft.priority;
    }

    private boolean label(Draft draft) {
        return draft.label == null ? this.market().labelNew() : draft.label;
    }

    private boolean listingChanged(Draft draft) {
        RealtyMarket.Listing old = draft.old;
        return old.rent() != draft.rent || old.label() != this.label(draft) || draft.rent && old.days() != draft.days || !this.market().currencyOf(old).id().equals(draft.currency)
                || old.record().amount().compareTo(this.price(draft)) != 0;
    }

    /** Одно окно для новой и для уже выставленной. / One window for a new one and for a listed one. */
    private void form(Player player, Draft draft, Consumer<Player> list) {
        boolean fresh = draft.old == null;
        if (fresh) {
            this.locate(player, draft);
        }
        Consumer<Player> again = who -> this.form(who, draft, list);
        // после «Вернуть» показываем то, что в базе / after undo show what is in the database
        Consumer<Player> reload = fresh ? again : who -> this.card(who, draft.old.record().id(), 0);
        Menu menu = this.placed.card(player, fresh ? this.text(player, "ed-realty-new-title") : this.text(player, "ed-realty-title", "%name%", draft.name), list, reload);
        Currency currency = this.currency(draft);
        BigDecimal price = this.price(draft);
        long step = this.step(draft);
        List<WorldGuardBridge.Overlap> around = this.around(draft);
        boolean low = around.stream().anyMatch(one -> one.priority() >= draft.priority);
        String regions = around.isEmpty() ? this.text(player, "ed-region-none") : Mines.regionsText(around);
        int need = Mines.above(around);
        // куплено навсегда: условия сделки уже не меняются / bought for good: the terms no longer change
        boolean sold = !fresh && draft.old.owner() != null && !draft.old.rent();
        boolean busy = !fresh && draft.old.owner() != null;

        List<String> lore = new ArrayList<>();
        if (draft.min == null) {
            lore.addAll(this.placed.lines(player, !WorldGuardBridge.available() ? "ed-realty-nowg" : fresh ? "ed-realty-nomark" : "ed-realty-lost"));
        } else {
            lore.add(this.text(player, "ed-realty-place", "%world%", draft.world, "%size%", (draft.max[0] - draft.min[0] + 1) + "×" + (draft.max[1] - draft.min[1] + 1) + "×" + (draft.max[2] - draft.min[2] + 1)));
            lore.add(this.text(player, draft.rent ? "realty-lore-rent" : "realty-lore-sale", "%price%", currency.format(price), "%days%", String.valueOf(draft.days)));
            if (busy) {
                lore.add(this.about(player, draft.old).get(2));
            }
        }
        menu.set(4, Menu.item(fresh ? Material.LIME_BED : icon(draft.old), draft.name.isEmpty() ? this.text(player, "ed-realty-new") : Text.color("&e") + draft.name, lore), null);

        if (sold) {
            menu.set(22, this.placed.item(player, Material.PAPER, "ed-realty-sold"), null);
        } else {
            menu.set(10, this.placed.item(player, draft.rent ? Material.YELLOW_BED : Material.GREEN_BED, "ed-realty-kind", "%value%",
                    this.text(player, draft.rent ? "realty-mode-rent" : "realty-mode-sale")), click -> {
                if (busy) {
                    this.plugin.lang().send(click.player(), "ed-realty-busy");
                    return;
                }
                draft.rent = !draft.rent;
                again.accept(click.player());
            });
            List<Currency> currencies = new ArrayList<>(this.plugin.service().currencyManager().all());
            List<String> names = new ArrayList<>();
            currencies.forEach(one -> names.add(Text.color(one.id().equals(currency.id()) ? "&a▸ " : "&8   ") + Text.strip(Text.color(one.namePlural()))));
            org.bukkit.inventory.ItemStack money = this.placed.item(player, currency.primary() ? Material.GOLD_INGOT : Material.EMERALD, "ed-realty-currency", "%value%",
                    Text.strip(Text.color(currency.namePlural())), "%list%", String.join("\n", names));
            menu.set(12, money, click -> {
                int now = 0;
                for (int i = 0; i < currencies.size(); i++) {
                    now = currencies.get(i).id().equals(currency.id()) ? i : now;
                }
                draft.currency = currencies.get((now + (click.right() ? currencies.size() - 1 : 1)) % currencies.size()).id();
                again.accept(click.player());
            });
            if (draft.rent) {
                menu.set(14, this.placed.item(player, Material.CLOCK, "ed-realty-days", "%value%", String.valueOf(draft.days)), click -> {
                    int by = (click.shift() ? 7 : 1) * (click.right() ? -1 : 1);
                    draft.days = Math.max(1, Math.min(MAX_DAYS, draft.days + by));
                    again.accept(click.player());
                });
            }
            menu.set(19, this.placed.item(player, Material.RED_STAINED_GLASS_PANE, "ed-realty-less", "%step%", currency.format(BigDecimal.valueOf(step))), click -> {
                draft.prices.put(currency.id(), step(price, step, click.shift() ? 10 : 1, false));
                again.accept(click.player());
            });
            menu.set(20, this.placed.item(player, Material.GOLD_NUGGET, "ed-realty-price", "%value%", currency.format(price)), click ->
                    this.editor.ask(click.player(), "ed-realty-ask-price", typed -> {
                        BigDecimal value = Money.parse(typed);
                        if (value == null || value.signum() < 0 || value.compareTo(MAX_PRICE) > 0) {
                            this.plugin.lang().send(click.player(), "invalid-amount", "%input%", typed);
                        } else {
                            draft.prices.put(currency.id(), currency.scale(value));
                        }
                        again.accept(click.player());
                    }, "%now%", currency.format(price)));
            menu.set(21, this.placed.item(player, Material.LIME_STAINED_GLASS_PANE, "ed-realty-more", "%step%", currency.format(BigDecimal.valueOf(step))), click -> {
                draft.prices.put(currency.id(), step(price, step, click.shift() ? 10 : 1, true));
                again.accept(click.player());
            });
            menu.set(23, this.placed.item(player, Material.COMPARATOR, "ed-realty-step", "%value%", currency.format(BigDecimal.valueOf(step))), click -> {
                draft.steps.merge(currency.id(), 0, (now, none) -> Math.max(0, Math.min(STEPS.length - 1, now + (click.right() ? -1 : 1))));
                again.accept(click.player());
            });
        }
        if (this.market().labels() && !this.market().labelSides().isEmpty()) {
            boolean on = this.label(draft);
            menu.set(29, this.placed.item(player, on ? Material.OAK_SIGN : Material.STICK, "ed-realty-label", "%value%", this.text(player, on ? "ed-on" : "ed-off")), click -> {
                draft.label = !on;
                again.accept(click.player());
            });
        }
        menu.set(16, this.placed.item(player, low ? Material.RED_DYE : Material.ANVIL, low ? "ed-realty-priority-low" : "ed-realty-priority",
                "%value%", String.valueOf(draft.priority), "%regions%", regions, "%need%", String.valueOf(need)), click -> {
            draft.priority = priority(draft.priority, (click.shift() ? 1 : 5) * (click.right() ? -1 : 1));
            again.accept(click.player());
        });
        if (fresh) {
            this.freshButtons(player, menu, draft, again, low, regions, need);
        } else {
            this.listedButtons(player, menu, draft, list, busy);
        }
        menu.open(player);
    }

    private void freshButtons(Player player, Menu menu, Draft draft, Consumer<Player> again, boolean blocked, String regions, int need) {
        menu.set(25, this.placed.item(player, Material.LADDER, "ed-realty-tall", "%value%", this.text(player, draft.tall ? "ed-realty-tall-full" : "ed-realty-tall-marked")), click -> {
            draft.tall = !draft.tall;
            again.accept(click.player());
        });
        menu.set(28, this.placed.item(player, Material.NAME_TAG, "ed-realty-name", "%value%", draft.name.isEmpty() ? "house-1" : draft.name), click ->
                this.placed.askText(click.player(), "ed-realty-ask-name", draft.name, typed -> {
                    String name = typed.trim().toLowerCase(Locale.ROOT).replace(' ', '-');
                    if (!name.matches("[a-z0-9_-]{2,30}")) {
                        this.plugin.lang().send(click.player(), "ed-realty-bad-name");
                    } else if (this.taken(click.player().getWorld(), name)) {
                        this.plugin.lang().send(click.player(), "realty-exists", "%region%", name);
                    } else {
                        draft.name = name;
                    }
                    again.accept(click.player());
                }));
        if (draft.min == null) {
            menu.set(31, this.placed.item(player, Material.GOLDEN_AXE, "ed-mine-axe"), click -> {
                click.player().closeInventory();
                this.plugin.extras().mines().giveWand(click.player());
            });
        } else if (blocked) {
            menu.set(31, this.placed.item(player, Material.BARRIER, "ed-realty-blocked", "%regions%", regions, "%need%", String.valueOf(need)), null);
        } else {
            menu.set(31, Menu.glow(this.placed.item(player, Material.EMERALD_BLOCK, "ed-realty-create", "%name%", draft.name)), click -> {
                click.player().closeInventory(); // второй клик не создаст вторую / a second click can't make a second one
                this.build(click.player(), draft);
            });
        }
    }

    private void visit(Player player, Draft draft) {
        World world = Bukkit.getWorld(draft.world);
        this.placed.visitBeside(player, draft.world, draft.min, draft.max, world == null ? 0 : Actions.ground(world, draft.min, draft.max));
    }

    private void listedButtons(Player player, Menu menu, Draft draft, Consumer<Player> list, boolean busy) {
        RealtyMarket.Listing old = draft.old;
        if (draft.min != null) {
            this.placed.teleport(player, menu, 25, draft.world, who -> this.visit(who, draft));
        }
        if (busy) {
            menu.set(28, this.placed.item(player, Material.IRON_DOOR, "ed-realty-evict", "%owner%", String.valueOf(this.plugin.service().nameOf(old.owner()))), click -> {
                if (click.shift()) {
                    click.player().closeInventory();
                    this.evict(click.player(), old);
                }
            });
        }
        if (draft.min != null) {
            this.placed.sizeButton(player, menu, 33, old.region(), draft.world, draft.min, draft.max, busy ? "ed-size-note-busy" : "ed-size-note-house",
                    who -> this.card(who, old.record().id(), 0), (who, box) -> this.resize(who, draft, box));
        }
        boolean changed = draft.min != null && this.changed(draft);
        menu.set(31, changed ? Menu.glow(this.placed.item(player, Material.EMERALD_BLOCK, "ed-realty-save")) : this.placed.item(player, Material.GRAY_DYE, "ed-realty-saved"),
                !changed ? null : click -> {
                    click.player().closeInventory();
                    this.save(click.player(), draft);
                });
        menu.set(34, this.placed.item(player, Material.LAVA_BUCKET, busy ? "ed-realty-delete-busy" : old.made() ? "ed-realty-delete" : "ed-realty-delete-keep"), busy ? null : click -> {
            if (click.shift()) {
                click.player().closeInventory();
                this.delete(click.player(), old, list);
            }
        });
    }

    // ------------------------------------------------------------------ changes

    /** Пишем в базу под тем же замком, что и покупка: цена не сменится посреди сделки. / Written under the same lock as buying. */
    private boolean rewrite(RealtyMarket.Listing old, String group, String currency, BigDecimal amount, String extra, long until) {
        RealtyMarket market = this.market();
        synchronized (market) {
            try {
                return this.market().storage().rewriteRecord(old.record().id(), old.record().extra(), group, currency, amount, extra, until);
            } catch (SQLException exception) {
                this.plugin.getLogger().warning("realty: " + exception.getMessage());
                return false;
            } finally {
                market.listings();
            }
        }
    }

    private long insert(String group, String currency, BigDecimal amount, String extra) {
        try {
            return this.market().storage().addRecord(RealtyMarket.KIND, RealtyMarket.SERVER, group, currency, amount, extra, 0L);
        } catch (SQLException exception) {
            this.plugin.getLogger().warning("realty: " + exception.getMessage());
            return -1;
        }
    }

    private RealtyMarket.Listing byId(long id) {
        return this.market().listings().stream().filter(one -> one.record().id() == id).findFirst().orElse(null);
    }

    private void push(Player player, String what, String name, java.util.function.Supplier<String> back, java.util.function.Supplier<String> forward) {
        this.editor.undo().push(player, what, "realty", name, back, EditorUndo.flip(back, forward));
    }

    private RealtyMarket.Listing byRegion(String region) {
        return this.market().listings().stream().filter(one -> one.region().equalsIgnoreCase(region)).findFirst().orElse(null);
    }

    private void build(Player player, Draft draft) {
        World world = draft.min == null ? null : Bukkit.getWorld(draft.world);
        String name = draft.name;
        if (world == null || !WorldGuardBridge.available()) {
            this.plugin.lang().send(player, "realty-no-worldguard");
            return;
        }
        // пока окно было открыто, место могли занять / the place may have been taken while the window was open
        if (this.taken(world, name) || this.around(draft).stream().anyMatch(one -> one.priority() >= draft.priority)) {
            this.form(player, draft, this.editor::open);
            return;
        }
        if (!WorldGuardBridge.create(world, name, draft.min, draft.max, null, draft.priority, Map.of())) {
            this.plugin.lang().send(player, "ed-region-failed");
            return;
        }
        Currency currency = this.currency(draft);
        BigDecimal price = this.price(draft);
        int[] low = draft.min.clone();
        int[] high = draft.max.clone();
        int level = draft.priority;
        String group = currency.storageGroup(this.plugin.service().groupOfWorld(world.getName()));
        String extra = new RealtyMarket.Listing(null, this.plugin.worldKey(world.getName()), name, draft.rent, draft.rent ? draft.days : 0, null, false, true, this.label(draft)).extra(null, false);
        this.plugin.tasks().async(() -> {
            long id = this.insert(group, currency.id(), price, extra);
            this.market().listings();
            this.plugin.tasks().player(player, () -> {
                if (id < 0) {
                    WorldGuardBridge.remove(world, name);
                    this.plugin.lang().send(player, "ed-region-failed");
                    return;
                }
                this.plugin.extras().mines().unmark(player);
                draft.name = ""; // цена, валюта и приоритет остаются для следующей квартиры / price, currency and priority stay for the next flat
                this.plugin.lang().send(player, draft.rent ? "realty-added-rent" : "realty-added-sale", "%region%", name, "%price%", currency.format(price),
                        "%days%", String.valueOf(draft.days), "%map%", this.plugin.groupDisplayName(this.plugin.service().groupOfWorld(world.getName()), player));
                this.plugin.lang().send(player, "ed-realty-where", "%command%", "/" + Actions.label(this.market(), "realty"));
                this.plugin.audit("realty add " + name + " " + (draft.rent ? "rent" : "sale") + " " + price.toPlainString() + " " + currency.id() + " by " + player.getName());
                this.push(player, "create", name, () -> {
                    RealtyMarket.Listing now = this.byRegion(name);
                    if (now == null || now.owner() != null || !this.drop(now)) {
                        return null; // уже купили / already bought
                    }
                    WorldGuardBridge.remove(world, name);
                    return name;
                }, () -> {
                    if (this.byRegion(name) != null || WorldGuardBridge.exists(world, name) || !WorldGuardBridge.create(world, name, low, high, null, level, Map.of())) {
                        return null;
                    }
                    boolean again = this.insert(group, currency.id(), price, extra) >= 0;
                    this.market().listings();
                    return again ? name : null;
                });
                this.card(player, id, 0);
            });
        });
    }

    /** Удалить запись, если её никто не успел купить. / Delete the record unless somebody bought it meanwhile. */
    private boolean drop(RealtyMarket.Listing listing) {
        RealtyMarket market = this.market();
        synchronized (market) {
            RealtyMarket.Listing now = this.byId(listing.record().id());
            try {
                return now != null && now.owner() == null && this.market().storage().deleteRecord(now.record().id());
            } catch (SQLException exception) {
                return false;
            } finally {
                market.listings();
            }
        }
    }

    private void save(Player player, Draft draft) {
        RealtyMarket.Listing old = draft.old;
        World world = Bukkit.getWorld(draft.world);
        long id = old.record().id();
        boolean terms = this.listingChanged(draft);
        Currency currency = this.currency(draft);
        BigDecimal price = this.price(draft);
        String group = currency.storageGroup(this.plugin.service().groupOfWorld(draft.world));
        String extra = new RealtyMarket.Listing(null, old.world(), old.region(), draft.rent, draft.rent ? draft.days : 0, null, false, old.made(), this.label(draft)).extra(old.owner(), old.warned());
        Integer before = WorldGuardBridge.priority(world, old.region());
        int level = draft.priority;
        this.plugin.tasks().async(() -> {
            boolean saved = !terms || this.rewrite(old, group, currency.id(), price, extra, old.record().until());
            this.plugin.tasks().player(player, () -> {
                if (!saved) {
                    this.plugin.lang().send(player, "ed-realty-changed");
                    this.card(player, id, 0);
                    return;
                }
                if (before != null && before != draft.priority) {
                    WorldGuardBridge.setPriority(world, old.region(), draft.priority);
                }
                this.plugin.audit("realty edit " + old.region() + " " + (draft.rent ? "rent" : "sale") + " " + price.toPlainString() + " " + currency.id() + " by " + player.getName());
                this.push(player, "edit", old.region(), () -> {
                    RealtyMarket.Listing now = this.byId(id);
                    if (now == null || terms && !(extra.equals(now.record().extra())
                            && this.rewrite(now, old.record().group(), old.record().currency(), old.record().amount(), old.record().extra(), now.record().until()))) {
                        return null; // с тех пор купили или поменяли / bought or changed since
                    }
                    if (before != null) {
                        WorldGuardBridge.setPriority(world, old.region(), before);
                    }
                    return old.region();
                }, () -> {
                    RealtyMarket.Listing now = this.byId(id);
                    if (now == null || terms && !(old.record().extra().equals(now.record().extra()) && this.rewrite(now, group, currency.id(), price, extra, now.record().until()))) {
                        return null;
                    }
                    if (before != null) {
                        WorldGuardBridge.setPriority(world, old.region(), level);
                    }
                    return old.region();
                });
                this.card(player, id, 0);
            });
        });
    }

    /** 1.5.7: новые углы того же дома: владелец, цена, флаги и надписи остаются. / New corners of the same house: owner, price, flags and labels stay. */
    private void resize(Player player, Draft draft, int[][] box) {
        RealtyMarket.Listing old = draft.old;
        World world = Bukkit.getWorld(draft.world);
        if (world == null) {
            return;
        }
        if (draft.min[1] <= world.getMinHeight() && draft.max[1] >= world.getMaxHeight() - 1) {
            box[0][1] = draft.min[1]; // участок был от низа до неба — таким и остаётся / the plot went from the bottom to the sky — it stays so
            box[1][1] = draft.max[1];
        }
        Integer priority = WorldGuardBridge.priority(world, old.region());
        List<WorldGuardBridge.Overlap> around = new ArrayList<>(WorldGuardBridge.overlapping(world, box[0], box[1]));
        around.removeIf(one -> one.id().equalsIgnoreCase(old.region()) || priority != null && one.priority() < priority);
        if (!around.isEmpty()) {
            this.plugin.lang().send(player, "ed-size-blocked", "%regions%", Mines.regionsText(around), "%need%", String.valueOf(Mines.above(around)));
            return;
        }
        if (WorldGuardBridge.resize(world, old.region(), box[0], box[1]) == null) {
            this.plugin.lang().send(player, "ed-size-failed");
            return;
        }
        this.plugin.lang().send(player, "ed-size-done", "%name%", old.region(), "%size%", PlacedEditor.size(box[0], box[1]));
        this.plugin.audit(player.getName() + " resized the realty " + old.region() + " to " + PlacedEditor.size(box[0], box[1]));
        this.market().moveLabels(); // надписи переедут на новые стены / the labels move to the new walls
        int[] min = draft.min.clone();
        int[] max = draft.max.clone();
        this.push(player, "edit", old.region(), () -> {
            boolean back = WorldGuardBridge.resize(world, old.region(), min, max) != null;
            this.market().moveLabels();
            return back ? old.region() : null;
        }, () -> {
            boolean again = WorldGuardBridge.resize(world, old.region(), box[0], box[1]) != null;
            this.market().moveLabels();
            return again ? old.region() : null;
        });
    }

    /** Забрать у владельца: снова свободно. / Take it from the owner: free again. */
    private void evict(Player player, RealtyMarket.Listing old) {
        String world = this.market().world(old);
        String free = old.extra(null, false);
        this.plugin.tasks().async(() -> {
            boolean saved = this.rewrite(old, old.record().group(), old.record().currency(), old.record().amount(), free, 0L);
            this.plugin.tasks().player(player, () -> {
                if (!saved) {
                    this.plugin.lang().send(player, "ed-realty-changed");
                    this.card(player, old.record().id(), 0);
                    return;
                }
                WorldGuardBridge.setOwner(world, old.region(), null);
                this.plugin.lang().send(player, "realty-freed", "%region%", old.region());
                this.plugin.audit("realty free " + old.region() + " by " + player.getName());
                this.push(player, "edit", old.region(), () -> {
                    RealtyMarket.Listing now = this.byId(old.record().id());
                    if (now == null || now.owner() != null || old.rent() && old.record().until() <= System.currentTimeMillis()
                            || !this.rewrite(now, old.record().group(), old.record().currency(), old.record().amount(), old.record().extra(), old.record().until())) {
                        return null;
                    }
                    WorldGuardBridge.setOwner(world, old.region(), old.owner());
                    return old.region();
                }, () -> {
                    RealtyMarket.Listing now = this.byId(old.record().id());
                    if (now == null || !java.util.Objects.equals(now.owner(), old.owner()) || !this.rewrite(now, old.record().group(), old.record().currency(), old.record().amount(), free, 0L)) {
                        return null;
                    }
                    WorldGuardBridge.setOwner(world, old.region(), null);
                    return old.region();
                });
                this.card(player, old.record().id(), 0);
            });
        });
    }

    private void delete(Player player, RealtyMarket.Listing old, Consumer<Player> list) {
        World world = Bukkit.getWorld(this.market().world(old));
        this.plugin.tasks().async(() -> {
            boolean gone = this.drop(old);
            this.plugin.tasks().player(player, () -> {
                if (!gone) {
                    this.plugin.lang().send(player, "ed-realty-changed");
                    this.card(player, old.record().id(), 0);
                    return;
                }
                // регион, сделанный редактором, уходит вместе с объявлением; готовый регион админа остаётся / the editor's own region goes too, the admin's stays
                Object[] region = {old.made() ? WorldGuardBridge.take(world, old.region()) : null};
                this.plugin.lang().send(player, "realty-removed", "%region%", old.region());
                this.plugin.audit("realty remove " + old.region() + " by " + player.getName());
                this.push(player, "delete", old.region(), () -> {
                    if (this.market().listings().stream().anyMatch(one -> one.region().equalsIgnoreCase(old.region())) || old.made() && WorldGuardBridge.exists(world, old.region())
                            || region[0] != null && !WorldGuardBridge.putBack(world, region[0])) {
                        return null;
                    }
                    boolean back = this.insert(old.record().group(), old.record().currency(), old.record().amount(), old.extra(null, false)) >= 0;
                    this.market().listings();
                    return back ? old.region() : null;
                }, () -> {
                    RealtyMarket.Listing now = this.byRegion(old.region());
                    if (now == null || now.owner() != null || !this.drop(now)) {
                        return null; // уже купили / already bought
                    }
                    region[0] = old.made() ? WorldGuardBridge.take(world, old.region()) : null;
                    this.market().listings();
                    return old.region();
                });
                this.placed.gone(player, list);
            });
        });
    }
}

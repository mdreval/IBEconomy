package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

/**
 * 1.5.4: напитки /drinks (shops/drinks.yml): заплатил — эффект действует сразу, предмет в инвентарь не попадает, поэтому его нельзя
 * размножить или перепродать. Разделы с enabled: false не видны (вейпы выключены).
 * 1.5.4: drinks /drinks (shops/drinks.yml): pay and the effect works at once; no item goes to the inventory, so it can't be duplicated or resold.
 * Sections with enabled: false are not shown (vapes are off).
 */
public final class Drinks extends Feature implements org.bukkit.event.Listener {
    private static final String FILE = "drinks.yml";

    private record Drink(String id, String name, String color, Material icon, BigDecimal price, String currency, int cooldown, List<PotionEffect> effects, List<String> names, boolean smoke, boolean shown) {
    }

    private final Map<String, Drink> drinks = new LinkedHashMap<>();
    private final Map<UUID, Map<String, Long>> used = new ConcurrentHashMap<>();

    public Drinks(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "drinks";
    }

    @Override
    protected String ownFile() {
        return FILE;
    }

    @Override
    protected void reloaded() {
        this.drinks.clear();
        ConfigurationSection sections = this.config.getConfigurationSection("sections");
        if (sections == null) {
            return;
        }
        for (String part : sections.getKeys(false)) {
            ConfigurationSection section = sections.getConfigurationSection(part);
            ConfigurationSection items = section == null || !section.getBoolean("enabled", true) ? null : section.getConfigurationSection("items");
            for (String id : items == null ? List.<String>of() : items.getKeys(false)) {
                ConfigurationSection one = items.getConfigurationSection(id);
                if (one == null || !one.getBoolean("enabled", true)) {
                    continue;
                }
                List<PotionEffect> effects = new ArrayList<>();
                List<String> names = new ArrayList<>();
                for (String line : one.getStringList("effects")) {
                    String[] parts = line.split(";"); // speed;1;300 — эффект;уровень;секунд / effect;level;seconds
                    PotionEffectType type = PrivateBlocks.effectType(parts[0].trim());
                    if (type == null) {
                        this.plugin.getLogger().warning("drinks.yml: " + id + ": unknown effect " + parts[0]);
                        continue;
                    }
                    int level = (int) number(parts.length > 1 ? parts[1] : null, 1);
                    int seconds = (int) number(parts.length > 2 ? parts[2] : null, 60);
                    effects.add(new PotionEffect(type, Math.max(1, seconds) * 20, Math.max(0, level - 1)));
                    names.add(parts[0].trim().toLowerCase(Locale.ROOT));
                }
                if (!effects.isEmpty()) {
                    this.drinks.put(id.toLowerCase(Locale.ROOT), new Drink(id.toLowerCase(Locale.ROOT), one.getString("name", id), one.getString("color", "&f"), Menu.material(one.getString("icon"), Material.POTION),
                            Goods.money(one.getString("price")), one.getString("currency", ""), one.getInt("cooldown-seconds", 60), effects, names, section.getBoolean("smoke", false), section.getBoolean("in-drinks", true)));
                }
            }
        }
    }

    void open(Player player) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        if (!this.hereOrPreview(player, this.list("maps"), FILE)) {
            this.onlyHere(player, this.list("maps"), FILE);
            return;
        }
        if (this.offHere(player, FILE)) {
            return;
        }
        List<Drink> shown = this.drinks.values().stream().filter(Drink::shown).toList(); // вейпы — в магазине карты, если не in-drinks / vapes are in the map's shop unless in-drinks
        int rows = Math.max(4, Math.min(6, (shown.size() + 6) / 7 + 2));
        Menu menu = new Menu(rows, this.plugin.lang().get(player, "dr-title"));
        String group = this.group(player.getUniqueId());
        int index = 0;
        for (Drink drink : shown) {
            int slot = 9 + index / 7 * 9 + 1 + index % 7;
            index++;
            if (slot >= rows * 9 - 9) {
                break;
            }
            Currency currency = this.currency(drink.currency().isBlank() ? null : drink.currency());
            Look look = new Look(this.plugin, player).gap();
            for (int i = 0; i < drink.effects().size(); i++) {
                PotionEffect effect = drink.effects().get(i);
                String name = this.plugin.lang().get(player, "effect-" + drink.names().get(i));
                look.text("dr-effect", "%effect%", (name.startsWith("effect-") ? drink.names().get(i) : name) + (effect.getAmplifier() > 0 ? " " + Smith.roman(effect.getAmplifier() + 1) : ""),
                        "%time%", effect.getDuration() < 1200 ? effect.getDuration() / 20 + " " + this.plugin.lang().get(player, "an-seconds") : Look.time(this.plugin, player, effect.getDuration() * 50L));
            }
            BigDecimal price = currency.scale(drink.price());
            look.gap().price("look-price", currency, price).balance(currency, group, price).click("dr-click");
            ItemStack icon = look.on(drink.icon(), drink.color() + "&l" + Look.text(this.plugin, player, drink.name()));
            ItemMeta meta = icon.getItemMeta();
            if (meta instanceof PotionMeta potion) {
                try {
                    potion.setColor(this.tint(drink));
                    potion.addItemFlags(org.bukkit.inventory.ItemFlag.valueOf("HIDE_ADDITIONAL_TOOLTIP")); // «Нет эффектов» / "No effects"
                } catch (RuntimeException old) {
                    potion.addItemFlags(org.bukkit.inventory.ItemFlag.values());
                }
                icon.setItemMeta(potion);
            }
            menu.set(slot, icon, click -> {
                this.drink(click.player(), drink);
                this.open(click.player());
            });
        }
        menu.open(player);
    }

    private Color tint(Drink drink) {
        Color color = drink.effects().get(0).getType().getColor();
        return color == null ? Color.WHITE : color;
    }

    private void drink(Player player, Drink drink) {
        if (this.plugin.extras().arenas().noDrinks(player)) {
            return;
        }
        if (this.blocked(player) || this.closed(player) || !this.here(player, this.list("maps")) || this.onMap(this.list("disabled-maps"), this.group(player.getUniqueId()))) {
            return;
        }
        UUID uuid = player.getUniqueId();
        if (!this.ready(player, drink)) {
            return;
        }
        Currency currency = this.currency(drink.currency().isBlank() ? null : drink.currency());
        String map = this.group(uuid);
        String group = currency.storageGroup(map);
        BigDecimal price = currency.scale(drink.price());
        if (price.signum() > 0 && !this.accounts().withdraw(uuid, currency, group, price, TxType.DRINK, "drinks", null, "drink " + drink.id()).success()) {
            Look.poor(this.plugin, player, currency, price, map);
            return;
        }
        this.puff(player, drink);
        this.plugin.tasks().async(() -> this.treasury().collect("shop", currency, group, price, "drink " + drink.id()));
        this.send(player, "dr-done", "%drink%", drink.color() + Look.text(this.plugin, player, drink.name()), "%price%", currency.format(price));
    }

    /** Эффекты, дым и звук; следующая порция — после отката. / Effects, smoke and sound; the next portion — after the cooldown. */
    private void puff(Player player, Drink drink) {
        this.used.computeIfAbsent(player.getUniqueId(), key -> new ConcurrentHashMap<>()).put(drink.id(), System.currentTimeMillis() + drink.cooldown() * 1000L);
        for (PotionEffect effect : drink.effects()) {
            PotionEffect old = player.getPotionEffect(effect.getType());
            // такой же эффект уже есть — время складывается, но не больше трёх порций / the same effect is on — the time adds up, three portions at most
            int time = old != null && old.getAmplifier() == effect.getAmplifier() ? Math.min(effect.getDuration() * 3, old.getDuration() + effect.getDuration()) : effect.getDuration();
            player.addPotionEffect(new PotionEffect(effect.getType(), time, effect.getAmplifier()));
        }
        if (drink.smoke()) {
            player.getWorld().spawnParticle(Particle.CAMPFIRE_COSY_SMOKE, player.getEyeLocation().add(player.getLocation().getDirection().multiply(0.4)), 6, 0.08, 0.05, 0.08, 0.01);
        }
        CustomMenus.playSound(player, drink.smoke() ? "BLOCK_FIRE_EXTINGUISH" : "ENTITY_GENERIC_DRINK");
    }

    // ------------------------------------------------------------------ 1.6.0: a vape as an item in the /shop

    private org.bukkit.NamespacedKey vapeKey() {
        return new org.bukkit.NamespacedKey(this.plugin, "vape");
    }

    /**
     * Вейп предметом для магазина: puffs затяжек. null — раздел vapes в drinks.yml выключен или такого нет, тогда и товара в магазине нет.
     * A vape as an item for the shop: puffs puffs. null — the vapes section of drinks.yml is off or there is no such one, then the shop has no such good.
     */
    ItemStack vape(String id, int left) {
        this.plugin.saveFile(FILE);
        // магазин читается раньше напитков — поэтому прямо из файла / the shop loads before the drinks — so right from the file
        ConfigurationSection part = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(this.plugin.file(FILE)).getConfigurationSection("sections.vapes");
        ConfigurationSection one = part == null || !part.getBoolean("enabled", false) ? null : part.getConfigurationSection("items." + id);
        if (one == null || !one.getBoolean("enabled", true)) {
            return null;
        }
        Material type = Menu.material(one.getString("icon"), Material.BLAZE_ROD);
        ItemStack item = new ItemStack(type.isItem() && !type.isAir() ? type : Material.BLAZE_ROD);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        int puffs = left > 0 ? left : Math.max(1, one.getInt("puffs", part.getInt("puffs", 20)));
        org.bukkit.command.CommandSender console = org.bukkit.Bukkit.getConsoleSender();
        meta.setDisplayName(Look.text(this.plugin, console, one.getString("color", "&f") + "&l" + one.getString("name", id)));
        List<String> lore = new ArrayList<>();
        for (String line : one.getStringList("effects")) {
            String[] parts = line.split(";");
            String key = "effect-" + parts[0].trim().toLowerCase(Locale.ROOT);
            String name = this.plugin.lang().get(console, key);
            int level = (int) number(parts.length > 1 ? parts[1] : null, 1);
            lore.add(this.plugin.lang().get(console, "dr-effect", "%effect%", (name.startsWith("effect-") ? parts[0].trim() : name) + (level > 1 ? " " + Smith.roman(level) : ""), "%time%", Airdrop.clock((long) number(parts.length > 2 ? parts[2] : null, 60) * 1000L)));
        }
        lore.add("");
        lore.addAll(List.of(this.plugin.lang().get(console, "dr-vape-lore", "%puffs%", String.valueOf(puffs)).split("\n")));
        meta.setLore(lore);
        meta.getPersistentDataContainer().set(this.vapeKey(), org.bukkit.persistence.PersistentDataType.STRING, id + ";" + puffs);
        item.setItemMeta(meta);
        return item;
    }

    private String[] vapeOf(ItemStack item) {
        String tag = item == null || !item.hasItemMeta() || item.getItemMeta().getPersistentDataContainer() == null ? null : item.getItemMeta().getPersistentDataContainer().get(this.vapeKey(), org.bukkit.persistence.PersistentDataType.STRING);
        return tag == null || !tag.contains(";") ? null : tag.split(";");
    }

    /** Правый клик вейпом: эффект и дым, затяжкой меньше. / A right click with a vape: the effect and smoke, one puff less. */
    @org.bukkit.event.EventHandler(priority = org.bukkit.event.EventPriority.LOW)
    public void onPuff(org.bukkit.event.player.PlayerInteractEvent event) {
        if (event.getAction() != org.bukkit.event.block.Action.RIGHT_CLICK_AIR && event.getAction() != org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        String[] vape = this.vapeOf(event.getItem());
        if (vape == null) {
            return;
        }
        event.setCancelled(true);
        Player player = event.getPlayer();
        Drink drink = this.drinks.get(vape[0].toLowerCase(Locale.ROOT));
        if (drink == null || !this.enabled || !drink.smoke() && this.config.getBoolean("sections.vapes.smoke", true)) {
            this.send(player, "feature-disabled");
            return;
        }
        if (this.plugin.extras().arenas().noDrinks(player) || this.closed(player) || !this.ready(player, drink)) {
            return;
        }
        this.puff(player, drink);
        int left = (int) number(vape[1], 1) - 1;
        ItemStack hand = event.getItem().clone();
        ItemStack used = left > 0 ? this.vape(vape[0], left) : null;
        boolean off = event.getHand() == org.bukkit.inventory.EquipmentSlot.OFF_HAND;
        if (hand.getAmount() > 1) { // в стопке — начатый отдельно / from a stack — the started one goes apart
            hand.setAmount(hand.getAmount() - 1);
            if (used != null) {
                player.getInventory().addItem(used).values().forEach(rest -> player.getWorld().dropItemNaturally(player.getLocation(), rest));
            }
            used = hand;
        }
        if (off) {
            player.getInventory().setItemInOffHand(used);
        } else {
            player.getInventory().setItemInMainHand(used);
        }
        this.send(player, left > 0 ? "dr-puff" : "dr-puff-last", "%puffs%", String.valueOf(left));
    }

    /** Вейп — не палка ифрита: в крафт не идёт. / A vape isn't a blaze rod: not for crafting. */
    @org.bukkit.event.EventHandler(priority = org.bukkit.event.EventPriority.HIGH)
    public void onCraft(org.bukkit.event.inventory.PrepareItemCraftEvent event) {
        for (ItemStack item : event.getInventory().getMatrix()) {
            if (this.vapeOf(item) != null) {
                event.getInventory().setResult(null);
                return;
            }
        }
    }

    private boolean ready(Player player, Drink drink) {
        long wait = this.used.computeIfAbsent(player.getUniqueId(), key -> new ConcurrentHashMap<>()).getOrDefault(drink.id(), 0L) - System.currentTimeMillis();
        if (wait > 0) {
            this.send(player, "dr-wait", "%seconds%", String.valueOf((wait + 999) / 1000));
        }
        return wait <= 0;
    }

    @Override
    protected void forget(UUID uuid) {
        this.used.remove(uuid);
    }

    @Override
    public List<BaseCommand> commands() {
        return List.of(new BaseCommand(this.plugin, this.commandName("drinks"), this.commandAliases(List.of()), "ibeconomy.drinks") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (sender instanceof Player player) {
                    Drinks.this.open(player);
                } else {
                    this.send(sender, "players-only");
                }
            }
        });
    }
}

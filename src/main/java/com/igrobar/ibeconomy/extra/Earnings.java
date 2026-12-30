package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

/**
 * Деньги за убийство мобов и добычу руды. Защита от абуза: мобы со спавнеров, поставленные игроком блоки,
 * шёлковое касание, лимит в час. Начисляется раз в минуту одной строкой истории (EARN).
 * Money for killing mobs and mining ore. Anti-abuse: spawner mobs, player-placed blocks, silk touch, hourly cap.
 * Paid once a minute as one history line (EARN).
 */
public final class Earnings extends Feature implements Listener {
    private final NamespacedKey spawnerKey;
    private final NamespacedKey placedKey;
    private final Map<Object, BigDecimal> mobs = new HashMap<>();
    private final Map<Object, BigDecimal> ores = new HashMap<>();
    /** Ожидает зачисления: "uuid|группа" → сумма. / Pending: "uuid|group" → amount. */
    private final Map<String, BigDecimal> pending = new ConcurrentHashMap<>();
    /** Заработано за текущий час. / Earned this hour. */
    private final Map<UUID, BigDecimal> hour = new ConcurrentHashMap<>();
    private volatile long hourStamp;
    /** Убийства по чанкам за окно времени (против мобоферм). / Kills per chunk in a time window (against mob farms). */
    private final Map<String, long[]> chunkKills = new ConcurrentHashMap<>();

    public Earnings(IBEconomy plugin) {
        super(plugin);
        this.spawnerKey = new NamespacedKey(plugin, "spawner_mob");
        this.placedKey = new NamespacedKey(plugin, "placed_blocks");
    }

    @Override
    protected String path() {
        return "earnings";
    }

    @Override
    protected boolean enabledByDefault() {
        return false;
    }

    @Override
    protected void reloaded() {
        this.mobs.clear();
        this.ores.clear();
        read(this.config.getConfigurationSection("mobs"), this.mobs);
        read(this.config.getConfigurationSection("ores"), this.ores);
    }

    private static void read(ConfigurationSection section, Map<Object, BigDecimal> into) {
        if (section == null) {
            return;
        }
        for (String key : section.getKeys(false)) {
            BigDecimal value = Money.parse(section.getString(key, "0"));
            if (value != null && value.signum() > 0) {
                into.put(key.toUpperCase(Locale.ROOT), value);
            }
        }
    }

    /** Платят ли на этой карте. / Whether this map pays. */
    boolean paysOn(String group) {
        if (this.onMap(this.list("disabled-maps"), group) || this.plugin.noIncome(this.currency(), group)) {
            return false;
        }
        return this.list("maps").isEmpty() || this.onMap(this.list("maps"), group);
    }

    // ------------------------------------------------------------------ anti-abuse marks

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSpawn(CreatureSpawnEvent event) {
        if (this.enabled && this.config.getBoolean("anti-abuse.no-spawner-mobs", true)) {
            String reason = event.getSpawnReason().name();
            if (java.util.Set.of("SPAWNER", "SPAWNER_EGG", "TRIAL_SPAWNER", "DISPENSE_EGG", "BREEDING", "BUILD_IRONGOLEM", "BUILD_SNOWMAN",
                    "SLIME_SPLIT", "COMMAND").contains(reason)) {
                event.getEntity().getPersistentDataContainer().set(this.spawnerKey, PersistentDataType.BYTE, (byte) 1);
            }
        }
    }

    static long pack(Block block) {
        return (block.getX() & 15L) | ((block.getZ() & 15L) << 4) | ((block.getY() + 4096L) << 8);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        if (!this.enabled || !this.config.getBoolean("anti-abuse.no-placed-blocks", true)
                || !this.ores.containsKey(event.getBlockPlaced().getType().name())) {
            return;
        }
        Chunk chunk = event.getBlockPlaced().getChunk();
        long[] marks = chunk.getPersistentDataContainer().getOrDefault(this.placedKey, PersistentDataType.LONG_ARRAY, new long[0]);
        long mark = pack(event.getBlockPlaced());
        for (long value : marks) {
            if (value == mark) {
                return;
            }
        }
        long[] grown = Arrays.copyOf(marks, Math.min(marks.length + 1, 4096));
        grown[grown.length - 1] = mark;
        chunk.getPersistentDataContainer().set(this.placedKey, PersistentDataType.LONG_ARRAY, grown);
    }

    /** Убирает отметку «поставлено игроком»; true — она была. / Removes the "placed" mark; true if it was there. */
    /** 1.6.0: стоит ли отметка «поставлено игроком»; отметка остаётся. / Whether the "placed by a player" mark is there; the mark stays. */
    boolean placed(Block block) {
        long[] marks = this.enabled ? block.getChunk().getPersistentDataContainer().get(this.placedKey, PersistentDataType.LONG_ARRAY) : null;
        long mark = pack(block);
        return marks != null && Arrays.stream(marks).anyMatch(value -> value == mark);
    }

    private boolean unmark(Block block) {
        Chunk chunk = block.getChunk();
        long[] marks = chunk.getPersistentDataContainer().get(this.placedKey, PersistentDataType.LONG_ARRAY);
        if (marks == null) {
            return false;
        }
        long mark = pack(block);
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] == mark) {
                long[] left = new long[marks.length - 1];
                System.arraycopy(marks, 0, left, 0, i);
                System.arraycopy(marks, i + 1, left, i, marks.length - i - 1);
                if (left.length == 0) {
                    chunk.getPersistentDataContainer().remove(this.placedKey);
                } else {
                    chunk.getPersistentDataContainer().set(this.placedKey, PersistentDataType.LONG_ARRAY, left);
                }
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------ rewards

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (!this.enabled) {
            return;
        }
        Block block = event.getBlock();
        BigDecimal price = this.ores.get(block.getType().name());
        // В шахтах руду ставит админ или сама шахта — отметка «поставлено игроком» там не мешает.
        // In mines the ore is placed by an admin or the mine itself — the "placed by a player" mark doesn't count there.
        Mines mines = this.plugin.extras().mines();
        boolean inMine = price != null && mines != null && mines.enabled() && mines.inMine(block.getLocation());
        boolean marked = price != null && this.config.getBoolean("anti-abuse.no-placed-blocks", true) && this.unmark(block);
        boolean placed = marked && !inMine;
        Player player = event.getPlayer();
        if (price == null || placed || this.plugin.extras().bigTools().extra(player) || player.getGameMode().name().equals("CREATIVE") || !player.hasPermission("ibeconomy.earn")) {
            return;
        }
        if (this.config.getBoolean("ores-only-in-mines", false) && !inMine) {
            return;
        }
        if (this.config.getBoolean("anti-abuse.no-silk-touch", true)) {
            ItemStack tool = player.getInventory().getItemInMainHand();
            Enchantment silk = Enchantment.getByKey(NamespacedKey.minecraft("silk_touch"));
            if (silk != null && tool.containsEnchantment(silk)) {
                return;
            }
        }
        this.earn(player, price, block.getType().name());
        this.quest(player.getUniqueId(), "mine", block.getType().name());
    }

    /** Прогресс заданий «добыть» и «убить» (1.4.0). / Quest progress for mining and killing (1.4.0). */
    private void quest(UUID uuid, String type, String what) {
        this.plugin.tasks().async(() -> this.plugin.extras().quests().progress(uuid, type, what, 1));
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onDeath(EntityDeathEvent event) {
        LivingEntity entity = event.getEntity();
        Player killer = entity.getKiller();
        if (!this.enabled || killer == null || entity instanceof Player || !killer.hasPermission("ibeconomy.earn")) {
            return;
        }
        BigDecimal price = this.mobs.get(entity.getType().name());
        if (price == null || entity.getPersistentDataContainer().has(this.spawnerKey, PersistentDataType.BYTE)) {
            return;
        }
        if (!this.chunkAllows(entity.getLocation())) {
            return;
        }
        this.earn(killer, price, entity.getType().name());
        this.quest(killer.getUniqueId(), "kill", entity.getType().name());
    }

    /**
     * Не больше chunk-kill-limit оплачиваемых мобов в одном чанке за chunk-window-minutes минут:
     * мобоферма и AFK-гринд на одном месте быстро перестают приносить деньги.
     * At most chunk-kill-limit paid mobs in one chunk per chunk-window-minutes: a mob farm or AFK grinding in one spot stops paying.
     */
    boolean chunkAllows(org.bukkit.Location location) {
        int limit = this.config.getInt("chunk-kill-limit", 30);
        if (limit <= 0 || location.getWorld() == null) {
            return true;
        }
        long window = Math.max(1, this.config.getLong("chunk-window-minutes", 10)) * 60_000L;
        long now = System.currentTimeMillis();
        String key = location.getWorld().getName() + ":" + (location.getBlockX() >> 4) + ":" + (location.getBlockZ() >> 4);
        long[] entry = this.chunkKills.compute(key, (k, old) -> old == null || now - old[1] > window ? new long[] {0, now} : old);
        synchronized (entry) {
            if (entry[0] >= limit) {
                return false;
            }
            entry[0]++;
            return true;
        }
    }

    private void earn(Player player, BigDecimal price, String what) {
        UUID uuid = player.getUniqueId();
        String group = this.plugin.service().groupOfWorld(player.getWorld().getName());
        if (!this.paysOn(group)) {
            return;
        }
        BigDecimal amount = price;
        // ивент «деньги ×N» (economy-events) / a "money ×N" event
        double event = this.plugin.extras().events().earningsMultiplier(group);
        if (event != 1.0) {
            amount = amount.multiply(BigDecimal.valueOf(event));
        }
        // 1.4.5: бустер / booster
        double boost = this.plugin.extras().boosters().multiplier(uuid, "earnings") * this.plugin.extras().autoBalance().factor("earnings");
        if (boost != 1.0) {
            amount = amount.multiply(BigDecimal.valueOf(boost));
        }
        if (player.hasPermission("ibeconomy.earn.vip")) {
            amount = amount.multiply(BigDecimal.ONE.add(percent(BigDecimal.ONE, this.money("vip-bonus-percent", "0"))));
        }
        long stamp = System.currentTimeMillis() / 3_600_000L;
        if (stamp != this.hourStamp) {
            this.hourStamp = stamp;
            this.hour.clear();
        }
        BigDecimal cap = this.money("anti-abuse.hourly-cap", "0");
        BigDecimal earned = this.hour.getOrDefault(uuid, BigDecimal.ZERO);
        if (cap.signum() > 0) {
            if (earned.compareTo(cap) >= 0) {
                return;
            }
            amount = amount.min(cap.subtract(earned));
        }
        Currency currency = this.currency();
        amount = currency.scale(amount);
        if (amount.signum() <= 0) {
            return;
        }
        this.hour.merge(uuid, amount, BigDecimal::add);
        this.pending.merge(uuid + "|" + currency.storageGroup(group), amount, BigDecimal::add);
        if (this.config.getBoolean("action-bar", true)) {
            String text = this.plugin.lang().get(player, "earn-actionbar", "%amount%", currency.format(amount),
                    "%what%", what.toLowerCase(Locale.ROOT).replace('_', ' '));
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(text));
        }
    }

    @Override
    public void minute() {
        long window = Math.max(1, this.config.getLong("chunk-window-minutes", 10)) * 60_000L;
        long now = System.currentTimeMillis();
        this.chunkKills.values().removeIf(entry -> now - entry[1] > window);
        this.flush(null);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        this.plugin.tasks().async(() -> this.flush(uuid));
    }

    /** Зачислить накопленное (всем или одному). / Pay out what was gathered (everyone or one player). */
    public void flush(UUID only) {
        Currency currency = this.currency();
        for (String key : new java.util.ArrayList<>(this.pending.keySet())) {
            int cut = key.indexOf('|');
            UUID uuid = UUID.fromString(key.substring(0, cut));
            if (only != null && !only.equals(uuid)) {
                continue;
            }
            BigDecimal amount = this.pending.remove(key);
            if (amount != null && amount.signum() > 0) {
                this.accounts().deposit(uuid, currency, key.substring(cut + 1), amount, TxType.EARN, "earnings", null, "mobs and ores");
            }
        }
    }

    public void shutdown() {
        this.flush(null);
    }

    /** %ibeco_earned_hour% — сколько заработано за этот час. / Earned this hour. */
    @Override
    public String placeholder(org.bukkit.OfflinePlayer player, String params) {
        if (!unstyled(params).equals("earned_hour") || player == null) {
            return null;
        }
        long stamp = System.currentTimeMillis() / 3_600_000L;
        BigDecimal earned = stamp == this.hourStamp ? this.hour.getOrDefault(player.getUniqueId(), BigDecimal.ZERO) : BigDecimal.ZERO;
        return style(this.currency(), earned, params);
    }

    static boolean online(UUID uuid) {
        return Bukkit.getPlayer(uuid) != null;
    }
}

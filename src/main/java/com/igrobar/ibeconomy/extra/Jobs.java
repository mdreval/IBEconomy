package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.account.TxType;
import com.igrobar.ibeconomy.command.BaseCommand;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Text;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.block.Block;
import org.bukkit.block.data.Ageable;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.persistence.PersistentDataType;

/**
 * 1.4.5: профессии — лесоруб, шахтёр, фермер, охотник, рыбак (свои — в config.yml). Устроиться / уволиться в меню /jobs
 * или у NPC (действие job:&lt;профессия&gt;). За работу — деньги и опыт профессии, с уровнем оплата растёт.
 * 1.4.5: jobs — woodcutter, miner, farmer, hunter, fisher (add your own in config.yml). Join / quit in /jobs or at an NPC
 * (action job:&lt;job&gt;). Work pays money and job XP; the pay grows with the level.
 */
public final class Jobs extends Feature implements Listener {

    record Job(String id, String name, String description, Material icon, String permission,
               Map<String, Map<String, Double>> pays) {
    }

    /** Состояние профессии игрока. / A player's job state. */
    static final class Work {
        int level = 1;
        double xp;
        boolean active;
    }

    private final Map<String, Job> jobs = new LinkedHashMap<>();
    private final Map<UUID, Map<String, Work>> players = new ConcurrentHashMap<>();
    private final Map<String, BigDecimal> pending = new ConcurrentHashMap<>();
    private final Map<UUID, long[]> confirm = new ConcurrentHashMap<>();
    private final Map<UUID, Long> quitAt = new ConcurrentHashMap<>();
    private final NamespacedKey placedKey;
    private final NamespacedKey spawnerKey;

    public Jobs(IBEconomy plugin) {
        super(plugin);
        this.placedKey = new NamespacedKey(plugin, "job_placed");
        this.spawnerKey = new NamespacedKey(plugin, "job_spawner");
    }

    @Override
    protected void forget(UUID uuid) {
        this.players.remove(uuid);
        this.quitAt.remove(uuid);
    }

    @Override
    protected String path() {
        return "jobs";
    }

    @Override
    protected void reloaded() {
        this.jobs.clear();
        ConfigurationSection list = this.config.getConfigurationSection("list");
        if (list == null) {
            return;
        }
        for (String id : list.getKeys(false)) {
            ConfigurationSection one = list.getConfigurationSection(id);
            if (one == null || !one.getBoolean("enabled", true)) {
                continue;
            }
            Map<String, Map<String, Double>> pays = new LinkedHashMap<>();
            for (String type : List.of("break", "harvest", "kill", "fish", "place")) {
                ConfigurationSection section = one.getConfigurationSection(type);
                if (section == null) {
                    continue;
                }
                Map<String, Double> map = new LinkedHashMap<>();
                for (String key : section.getKeys(false)) {
                    map.put(key.toUpperCase(Locale.ROOT), section.getDouble(key));
                }
                pays.put(type, map);
            }
            String key = id.toLowerCase(Locale.ROOT);
            this.jobs.put(key, new Job(key, one.getString("name", id), one.getString("description", ""),
                    Menu.material(one.getString("icon", ""), Material.IRON_PICKAXE), one.getString("permission", ""), pays));
        }
    }

    public List<String> ids() {
        return new ArrayList<>(this.jobs.keySet());
    }

    String text(String raw, CommandSender viewer) {
        String language = viewer == null ? this.plugin.lang().serverLanguage() : this.plugin.lang().languageOf(viewer);
        return Text.color(Traders.translate(raw, key -> this.plugin.lang().raw(language, key)));
    }

    // ------------------------------------------------------------------ data

    private Map<String, Work> works(UUID uuid) {
        Map<String, Work> cached = this.players.get(uuid);
        if (cached != null) {
            return cached;
        }
        Map<String, Work> map = new ConcurrentHashMap<>();
        String raw = this.data(uuid, "jobs");
        if (raw != null && !raw.isBlank()) {
            for (String part : raw.split(";")) {
                String[] bits = part.split(":");
                if (bits.length >= 4) {
                    Work work = new Work();
                    work.level = (int) number(bits[1], 1);
                    try {
                        work.xp = Double.parseDouble(bits[2]);
                    } catch (NumberFormatException ignored) {
                        work.xp = 0;
                    }
                    work.active = bits[3].equals("1");
                    map.put(bits[0], work);
                }
            }
        }
        this.quitAt.put(uuid, number(this.data(uuid, "jobs_quit"), 0));
        this.players.put(uuid, map);
        return map;
    }

    private void save(UUID uuid) {
        Map<String, Work> map = this.works(uuid);
        StringBuilder out = new StringBuilder();
        for (Map.Entry<String, Work> entry : map.entrySet()) {
            if (out.length() > 0) {
                out.append(';');
            }
            Work work = entry.getValue();
            out.append(entry.getKey()).append(':').append(work.level).append(':').append(Math.round(work.xp * 100) / 100.0)
                    .append(':').append(work.active ? 1 : 0);
        }
        String value = out.toString();
        this.plugin.tasks().async(() -> this.data(uuid, "jobs", value));
    }

    @Override
    public void join(Player player) {
        UUID uuid = player.getUniqueId();
        this.plugin.tasks().async(() -> {
            this.players.remove(uuid);
            this.works(uuid);
        });
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        this.plugin.tasks().async(() -> {
            this.flush(uuid);
            this.players.remove(uuid);
        });
    }

    int maxJobs(Player player) {
        int max = Math.max(1, this.config.getInt("max-jobs", 1));
        ConfigurationSection extra = this.config.getConfigurationSection("max-jobs-permissions");
        if (extra != null) {
            for (String permission : extra.getKeys(false)) {
                if (player.hasPermission(permission)) {
                    max = Math.max(max, extra.getInt(permission));
                }
            }
        }
        return max;
    }

    double xpFor(int level) {
        double base = Math.max(1, this.config.getDouble("xp-base", 100));
        double power = Math.max(1, this.config.getDouble("xp-power", 1.5));
        return base * Math.pow(level, power);
    }

    // ------------------------------------------------------------------ join / quit

    /** Устроиться. / Join a job. */
    void hire(Player player, Job job) {
        if (!job.permission().isBlank() && !player.hasPermission(job.permission())) {
            this.send(player, "no-permission");
            return;
        }
        Map<String, Work> works = this.works(player.getUniqueId());
        Work work = works.get(job.id());
        if (work != null && work.active) {
            this.send(player, "job-already", "%job%", this.text(job.name(), player));
            return;
        }
        long active = works.values().stream().filter(w -> w.active).count();
        if (active >= this.maxJobs(player)) {
            this.send(player, "job-max", "%max%", String.valueOf(this.maxJobs(player)));
            return;
        }
        long cooldown = Math.max(0, this.config.getLong("rejoin-cooldown-minutes", 30)) * 60_000L;
        long left = this.quitAt.getOrDefault(player.getUniqueId(), 0L) + cooldown - System.currentTimeMillis();
        if (left > 0) {
            this.send(player, "job-cooldown", "%time%", duration(left));
            return;
        }
        if (work == null) {
            work = new Work();
            if (!this.config.getBoolean("keep-level", true)) {
                work.level = 1;
            }
            works.put(job.id(), work);
        }
        work.active = true;
        this.save(player.getUniqueId());
        this.send(player, "job-joined", "%job%", this.text(job.name(), player), "%level%", String.valueOf(work.level));
        CustomMenus.playSound(player, "ENTITY_VILLAGER_YES");
    }

    /** Уволиться. / Quit a job. */
    void quit(Player player, Job job) {
        Map<String, Work> works = this.works(player.getUniqueId());
        Work work = works.get(job.id());
        if (work == null || !work.active) {
            this.send(player, "job-not-working", "%job%", this.text(job.name(), player));
            return;
        }
        work.active = false;
        if (!this.config.getBoolean("keep-level", true)) {
            works.remove(job.id());
        }
        this.save(player.getUniqueId());
        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();
        this.quitAt.put(uuid, now);
        this.plugin.tasks().async(() -> this.data(uuid, "jobs_quit", String.valueOf(now)));
        this.send(player, "job-quit", "%job%", this.text(job.name(), player));
    }

    /**
     * NPC с действием job:&lt;профессия&gt;: первый клик — устроиться; если уже работает — сведения и
     * «нажмите ещё раз, чтобы уволиться». Без профессии — меню.
     * An NPC with job:&lt;job&gt;: first click — join; already working — info and "click again to quit". No job — the menu.
     */
    public void npc(Player player, String id) {
        Job job = id == null ? null : this.jobs.get(id.toLowerCase(Locale.ROOT).trim());
        if (job == null) {
            this.open(player);
            return;
        }
        this.plugin.tasks().async(() -> {
            Work work = this.works(player.getUniqueId()).get(job.id());
            this.plugin.tasks().player(player, () -> {
                if (work == null || !work.active) {
                    this.hire(player, job);
                    return;
                }
                long[] pending = this.confirm.get(player.getUniqueId());
                long now = System.currentTimeMillis();
                if (pending != null && pending[0] == job.id().hashCode() && now - pending[1] < 6000) {
                    this.confirm.remove(player.getUniqueId());
                    this.quit(player, job);
                    return;
                }
                this.confirm.put(player.getUniqueId(), new long[] {job.id().hashCode(), now});
                this.send(player, "job-npc-working", "%job%", this.text(job.name(), player), "%level%", String.valueOf(work.level),
                        "%xp%", String.valueOf(Math.round(work.xp)), "%need%", String.valueOf(Math.round(this.xpFor(work.level))));
                this.send(player, "job-npc-quit-hint");
            });
        });
    }

    /** Меню профессий. / The jobs menu. */
    public void open(Player player) {
        if (!this.enabled) {
            this.send(player, "feature-disabled");
            return;
        }
        this.plugin.tasks().async(() -> {
            Map<String, Work> works = this.works(player.getUniqueId());
            this.plugin.tasks().player(player, () -> this.show(player, works));
        });
    }

    private void show(Player player, Map<String, Work> works) {
        int rows = Math.max(3, Math.min(6, (this.jobs.size() + 6) / 7 + 2));
        Menu menu = new Menu(rows, this.plugin.lang().get(player, "job-menu-title"));
        int slot = 10;
        Currency currency = this.currency();
        double bonus = Math.max(0, this.config.getDouble("level-bonus-percent", 5));
        for (Job job : this.jobs.values()) {
            if (slot % 9 == 8) {
                slot += 2;
            }
            if (slot >= rows * 9 - 9) {
                break;
            }
            Work work = works.get(job.id());
            boolean active = work != null && work.active;
            int level = work == null ? 1 : work.level;
            List<String> lore = new ArrayList<>();
            if (!job.description().isBlank()) {
                for (String line : this.text(job.description(), player).split("\\n")) {
                    lore.add(line);
                }
                lore.add("");
            }
            lore.add(this.plugin.lang().get(player, "job-lore-level", "%level%", String.valueOf(level),
                    "%max%", String.valueOf(this.config.getInt("max-level", 50))));
            if (work != null) {
                lore.add(this.plugin.lang().get(player, "job-lore-xp", "%xp%", String.valueOf(Math.round(work.xp)),
                        "%need%", String.valueOf(Math.round(this.xpFor(level)))));
            }
            lore.add(this.plugin.lang().get(player, "job-lore-bonus", "%percent%", Boosters.format((level - 1) * bonus)));
            lore.add("");
            lore.add(this.plugin.lang().get(player, "job-lore-pays"));
            int shown = 0;
            for (Map.Entry<String, Map<String, Double>> type : job.pays().entrySet()) {
                for (Map.Entry<String, Double> entry : type.getValue().entrySet()) {
                    if (shown++ >= 6) {
                        break;
                    }
                    BigDecimal pay = currency.scale(BigDecimal.valueOf(entry.getValue() * (1 + (level - 1) * bonus / 100.0)));
                    lore.add(this.plugin.lang().get(player, "job-lore-pay-line", "%what%", this.plugin.lang().get(player, "job-type-" + type.getKey()),
                            "%item%", this.itemName(player, entry.getKey()), "%price%", currency.format(pay)));
                }
            }
            lore.add("");
            lore.add(this.plugin.lang().get(player, active ? "job-lore-working" : "job-lore-join"));
            org.bukkit.inventory.ItemStack icon = Menu.item(job.icon(), this.text(job.name(), player), lore);
            if (active) {
                var meta = icon.getItemMeta();
                if (meta != null) {
                    org.bukkit.enchantments.Enchantment glow = CustomMenus.enchantment("unbreaking");
                    if (glow != null) {
                        meta.addEnchant(glow, 1, true);
                    }
                    meta.addItemFlags(org.bukkit.inventory.ItemFlag.HIDE_ENCHANTS, org.bukkit.inventory.ItemFlag.HIDE_ATTRIBUTES);
                    icon.setItemMeta(meta);
                }
            }
            menu.set(slot, icon, click -> {
                if (active && click.right()) {
                    this.quit(click.player(), job);
                } else if (!active) {
                    this.hire(click.player(), job);
                }
                this.open(click.player());
            });
            slot++;
        }
        menu.open(player);
    }

    /** «*» — «всё остальное», «*_LOG» — «любое log». / "*" — "anything else", "*_LOG" — "any log". */
    private String itemName(Player player, String key) {
        if (key.equals("*")) {
            return this.plugin.lang().get(player, "job-any-other");
        }
        String clean = key.toLowerCase(Locale.ROOT).replace('_', ' ').trim();
        if (clean.contains("*")) {
            return this.plugin.lang().get(player, "job-any") + " " + clean.replace("*", "").trim();
        }
        return clean;
    }

    // ------------------------------------------------------------------ work

    /** Цена за дело: точное имя, потом «*_LOG»-маска, потом «*». / Pay: exact name, then a "*_LOG" mask, then "*". */
    static Double price(Map<String, Double> map, String name) {
        if (map == null) {
            return null;
        }
        Double exact = map.get(name);
        if (exact != null) {
            return exact;
        }
        for (Map.Entry<String, Double> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.contains("*") && !key.equals("*")) {
                String regex = key.replace("*", ".*");
                if (name.matches(regex)) {
                    return entry.getValue();
                }
            }
        }
        return map.get("*");
    }

    private void work(Player player, String type, String what) {
        if (!this.enabled || player.getGameMode().name().equals("CREATIVE") || player.getGameMode().name().equals("SPECTATOR")) {
            return;
        }
        String group = this.plugin.service().groupOfWorld(player.getWorld().getName());
        if (this.onMap(this.list("disabled-maps"), group)) {
            return;
        }
        Map<String, Work> works = this.players.get(player.getUniqueId());
        if (works == null) {
            return; // ещё грузится / still loading
        }
        for (Map.Entry<String, Work> entry : works.entrySet()) {
            Work work = entry.getValue();
            Job job = this.jobs.get(entry.getKey());
            if (!work.active || job == null) {
                continue;
            }
            Double base = price(job.pays().get(type), what);
            if (base == null || base <= 0) {
                continue;
            }
            double bonus = Math.max(0, this.config.getDouble("level-bonus-percent", 5));
            double amount = base * (1 + (work.level - 1) * bonus / 100.0);
            amount *= this.plugin.extras().events().earningsMultiplier(group);
            amount *= this.plugin.extras().boosters().multiplier(player.getUniqueId(), "jobs");
            amount *= this.plugin.extras().autoBalance().factor("jobs");
            Currency currency = this.currency();
            BigDecimal money = currency.scale(BigDecimal.valueOf(amount));
            if (money.signum() > 0) {
                this.pending.merge(player.getUniqueId() + "|" + currency.storageGroup(group), money, BigDecimal::add);
            }
            // опыт профессии / job XP
            int max = Math.max(1, this.config.getInt("max-level", 50));
            if (work.level < max) {
                work.xp += base * Math.max(0, this.config.getDouble("xp-per-money", 1));
                boolean up = false;
                while (work.level < max && work.xp >= this.xpFor(work.level)) {
                    work.xp -= this.xpFor(work.level);
                    work.level++;
                    up = true;
                }
                if (up) {
                    this.send(player, "job-level-up", "%job%", this.text(job.name(), player), "%level%", String.valueOf(work.level));
                    CustomMenus.playSound(player, "ENTITY_PLAYER_LEVELUP");
                    this.save(player.getUniqueId());
                    this.levelCommands(player, job, work.level);
                }
            }
            if (this.config.getBoolean("action-bar", true) && money.signum() > 0) {
                player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(this.plugin.lang().get(player,
                        "job-actionbar", "%job%", this.text(job.name(), player), "%amount%", currency.format(money),
                        "%xp%", String.valueOf(Math.round(work.xp)), "%need%", String.valueOf(Math.round(this.xpFor(work.level))))));
            }
        }
    }

    /** Команды за уровень: level-commands: {10: ["..."]}. / Commands for a level. */
    private void levelCommands(Player player, Job job, int level) {
        List<String> commands = this.config.getStringList("list." + job.id() + ".level-commands." + level);
        for (String command : commands) {
            String filled = command.replace("%player%", player.getName()).replace("%job%", job.id()).replace("%level%", String.valueOf(level));
            this.plugin.tasks().global(() -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), filled));
        }
    }

    @Override
    public void minute() {
        this.flush(null);
        long border = System.currentTimeMillis() - 10 * 60_000L;
        this.confirm.values().removeIf(value -> value[1] < border);
        // опыт сохраняется раз в минуту / XP is saved once a minute
        for (UUID uuid : this.players.keySet()) {
            if (Bukkit.getPlayer(uuid) != null) {
                this.save(uuid);
            }
        }
    }

    public void flush(UUID only) {
        Currency currency = this.currency();
        for (String key : new ArrayList<>(this.pending.keySet())) {
            int cut = key.indexOf('|');
            UUID uuid = UUID.fromString(key.substring(0, cut));
            if (only != null && !only.equals(uuid)) {
                continue;
            }
            BigDecimal amount = this.pending.remove(key);
            if (amount != null && amount.signum() > 0) {
                this.accounts().deposit(uuid, currency, key.substring(cut + 1), amount, TxType.JOB, "jobs", null, "jobs");
            }
        }
    }

    public void shutdown() {
        this.flush(null);
        for (UUID uuid : this.players.keySet()) {
            Map<String, Work> map = this.players.get(uuid);
            if (map == null) {
                continue;
            }
            StringBuilder out = new StringBuilder();
            for (Map.Entry<String, Work> entry : map.entrySet()) {
                if (out.length() > 0) {
                    out.append(';');
                }
                Work work = entry.getValue();
                out.append(entry.getKey()).append(':').append(work.level).append(':').append(Math.round(work.xp * 100) / 100.0)
                        .append(':').append(work.active ? 1 : 0);
            }
            this.data(uuid, "jobs", out.toString());
        }
    }

    // ------------------------------------------------------------------ events

    static long pack(Block block) {
        return (block.getX() & 15L) | ((block.getZ() & 15L) << 4) | ((block.getY() + 4096L) << 8);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        if (!this.enabled) {
            return;
        }
        Block block = event.getBlockPlaced();
        String name = block.getType().name();
        boolean wanted = false;
        for (Job job : this.jobs.values()) {
            if (price(job.pays().get("break"), name) != null || price(job.pays().get("harvest"), name) != null) {
                wanted = true;
            }
            Double place = price(job.pays().get("place"), name);
            if (place != null && place > 0) {
                this.work(event.getPlayer(), "place", name);
            }
        }
        if (!wanted) {
            return;
        }
        Chunk chunk = block.getChunk();
        long[] marks = chunk.getPersistentDataContainer().getOrDefault(this.placedKey, PersistentDataType.LONG_ARRAY, new long[0]);
        long mark = pack(block);
        for (long value : marks) {
            if (value == mark) {
                return;
            }
        }
        long[] grown = Arrays.copyOf(marks, Math.min(marks.length + 1, 8192));
        grown[grown.length - 1] = mark;
        chunk.getPersistentDataContainer().set(this.placedKey, PersistentDataType.LONG_ARRAY, grown);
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

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (!this.enabled) {
            return;
        }
        Block block = event.getBlock();
        String name = block.getType().name();
        boolean placed = this.unmark(block);
        boolean stem = name.equals("MELON") || name.equals("PUMPKIN") || name.equals("SUGAR_CANE") || name.equals("CACTUS")
                || name.equals("BAMBOO") || name.equals("KELP") || name.equals("KELP_PLANT");
        if (!stem && block.getBlockData() instanceof Ageable ageable) {
            // урожай платится, только если созрел / crops pay only when fully grown
            if (ageable.getAge() >= ageable.getMaximumAge()) {
                this.work(event.getPlayer(), "harvest", name);
            }
            return;
        }
        if (placed && this.config.getBoolean("anti-abuse.no-placed-blocks", true)) {
            return;
        }
        this.work(event.getPlayer(), stem ? "harvest" : "break", name);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSpawn(CreatureSpawnEvent event) {
        if (!this.enabled || !this.config.getBoolean("anti-abuse.no-spawner-mobs", true)) {
            return;
        }
        String reason = event.getSpawnReason().name();
        if (reason.equals("SPAWNER") || reason.equals("SPAWNER_EGG") || reason.equals("TRIAL_SPAWNER") || reason.equals("DISPENSE_EGG")
                || reason.equals("BUILD_IRONGOLEM") || reason.equals("BUILD_SNOWMAN") || reason.equals("SLIME_SPLIT")) {
            event.getEntity().getPersistentDataContainer().set(this.spawnerKey, PersistentDataType.BYTE, (byte) 1);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onKill(EntityDeathEvent event) {
        if (!this.enabled) {
            return;
        }
        LivingEntity entity = event.getEntity();
        Player killer = entity.getKiller();
        if (killer == null || entity instanceof Player || entity.getPersistentDataContainer().has(this.spawnerKey, PersistentDataType.BYTE)) {
            return;
        }
        this.work(killer, "kill", entity.getType().name());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onFish(PlayerFishEvent event) {
        if (!this.enabled || event.getState() != PlayerFishEvent.State.CAUGHT_FISH) {
            return;
        }
        Entity caught = event.getCaught();
        if (caught instanceof Item item) {
            this.work(event.getPlayer(), "fish", item.getItemStack().getType().name());
        }
    }

    // ------------------------------------------------------------------ commands

    @Override
    public List<BaseCommand> commands() {
        Jobs self = this;
        return List.of(new BaseCommand(this.plugin, this.commandName("jobs"), this.commandAliases(List.of("job")), "ibeconomy.jobs") {
            @Override
            protected void run(CommandSender sender, String label, String[] args) {
                if (!(sender instanceof Player player)) {
                    this.send(sender, "players-only");
                    return;
                }
                String sub = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
                Job job = args.length >= 2 ? self.jobs.get(args[1].toLowerCase(Locale.ROOT)) : null;
                if ((sub.equals("join") || sub.equals("quit") || sub.equals("leave")) && job == null) {
                    this.send(sender, "job-unknown", "%name%", args.length >= 2 ? args[1] : "", "%list%", String.join(", ", self.jobs.keySet()));
                    return;
                }
                switch (sub) {
                    case "join" -> this.async(() -> {
                        self.works(player.getUniqueId());
                        this.plugin.tasks().player(player, () -> self.hire(player, job));
                    });
                    case "quit", "leave" -> this.async(() -> {
                        self.works(player.getUniqueId());
                        this.plugin.tasks().player(player, () -> self.quit(player, job));
                    });
                    default -> self.open(player);
                }
            }

            @Override
            protected List<String> complete(CommandSender sender, String[] args) {
                if (args.length == 1) {
                    return List.of("join", "quit");
                }
                if (args.length == 2) {
                    return new ArrayList<>(self.jobs.keySet());
                }
                return List.of();
            }
        });
    }

    /** %ibeco_jobs%, %ibeco_job_&lt;id&gt;_level%. */
    @Override
    public String placeholder(OfflinePlayer player, String params) {
        if (player == null || !(params.equals("jobs") || params.startsWith("job_"))) {
            return null;
        }
        Map<String, Work> works = this.players.getOrDefault(player.getUniqueId(), Map.of());
        if (params.equals("jobs")) {
            List<String> names = new ArrayList<>();
            for (Map.Entry<String, Work> entry : works.entrySet()) {
                Job job = this.jobs.get(entry.getKey());
                if (job != null && entry.getValue().active) {
                    names.add(this.text(job.name(), null));
                }
            }
            return String.join(", ", names);
        }
        String rest = params.substring(4);
        for (String id : this.jobs.keySet()) {
            if (rest.equals(id + "_level")) {
                Work work = works.get(id);
                return String.valueOf(work == null ? 0 : work.level);
            }
            if (rest.equals(id)) {
                Work work = works.get(id);
                return String.valueOf(work != null && work.active);
            }
        }
        return null;
    }
}

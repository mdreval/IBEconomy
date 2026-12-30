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

    static final List<String> TYPES = List.of("break", "harvest", "kill", "fish", "place", "craft", "enchant");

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
    /** 1.5.4: сколько рабочих у каждой работы на всём сервере (в базе, ключ jobs.workers.*). / Workers of each job (in the database). */
    private final Map<String, Long> workers = new ConcurrentHashMap<>();
    /** 1.5.4: сломал свою постройку — столько следующих блоков не оплачивается. / Broke own build — that many next blocks don't pay. */
    private final Map<UUID, Integer> debt = new ConcurrentHashMap<>();
    private final NamespacedKey placedKey;
    private final NamespacedKey builtKey;
    private final NamespacedKey spawnerKey;

    public Jobs(IBEconomy plugin) {
        super(plugin);
        this.placedKey = new NamespacedKey(plugin, "job_placed");
        this.builtKey = new NamespacedKey(plugin, "job_built");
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
            for (String type : TYPES) {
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

    /** 1.5.6: название профессии для кнопок-голограмм. / A job's name for button holograms. */
    Material iconOf(String id) {
        Job job = this.jobs.get(id.toLowerCase(Locale.ROOT));
        return job == null ? null : job.icon();
    }

    String titleOf(String id) {
        Job job = this.jobs.get(id.toLowerCase(Locale.ROOT));
        return job == null ? id : job.name();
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
            Map<String, Work> works = this.works(uuid);
            // 1.5.4: кто устроился до обновления, попадает в число рабочих один раз / those hired before the update are counted once
            if (this.data(uuid, "jobs_counted") == null) {
                this.data(uuid, "jobs_counted", "1");
                works.forEach((id, work) -> {
                    if (work.active) {
                        this.count(id, 1);
                    }
                });
            }
        });
    }

    /** Число рабочих ±1 (в фоне). / Workers ±1 (background). */
    private void count(String id, int delta) {
        try {
            this.workers.put(id, Math.max(0, this.storage().addMeta("jobs.workers." + id, BigDecimal.valueOf(delta)).longValue()));
        } catch (java.sql.SQLException exception) {
            this.plugin.getLogger().warning("jobs: " + exception.getMessage());
        }
    }

    private void readWorkers() {
        for (String id : this.jobs.keySet()) {
            try {
                String value = this.storage().getMeta("jobs.workers." + id);
                BigDecimal count = value == null ? null : com.igrobar.ibeconomy.util.Money.parse(value);
                this.workers.put(id, count == null ? 0 : Math.max(0, count.longValue()));
            } catch (java.sql.SQLException exception) {
                return;
            }
        }
    }

    /** Общий уровень: сумма уровней всех работ, где игрок работал. / The total level: the sum of the levels of every job the player had. */
    private static int total(Map<String, Work> works) {
        return works.values().stream().mapToInt(work -> work.level).sum();
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        this.plugin.tasks().async(() -> {
            this.flush(uuid);
            this.debt.remove(uuid);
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
        return this.plugin.extras().ranks().most(player, max, Ranks.Rank::jobs); // 1.5.4: предел привилегии / the privilege's limit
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
        this.plugin.tasks().async(() -> this.count(job.id(), 1));
        this.save(player.getUniqueId());
        this.did(player.getUniqueId(), "job-join", job.id());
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
        this.plugin.tasks().async(() -> this.count(job.id(), -1));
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
            this.readWorkers();
            this.plugin.tasks().player(player, () -> this.show(player, works));
        });
    }

    private void show(Player player, Map<String, Work> works) {
        int perRow = this.jobs.size() > 10 ? 7 : 5;
        int rows = Math.min(6, (this.jobs.size() + perRow - 1) / perRow + 3);
        Menu menu = new Menu(rows, this.plugin.lang().get(player, "job-menu-title"));
        int index = 0;
        double bonus = Math.max(0, this.config.getDouble("level-bonus-percent", 5));
        for (Job job : this.jobs.values()) {
            int slot = 9 + index / perRow * 9 + (9 - perRow) / 2 + index % perRow;
            index++;
            if (slot >= rows * 9 - 9) {
                break;
            }
            Work work = works.get(job.id());
            boolean active = work != null && work.active;
            int level = work == null ? 1 : work.level;
            Look look = new Look(this.plugin, player).gap();
            look.text(active ? "job-status-yes" : "job-status-no").text("job-workers", "%count%", String.valueOf(this.workers.getOrDefault(job.id(), 0L)));
            if (work != null) {
                look.text("job-lore-level", "%level%", String.valueOf(level), "%max%", String.valueOf(this.config.getInt("max-level", 50)));
                look.text("job-lore-xp", "%xp%", String.valueOf(Math.round(work.xp)), "%need%", String.valueOf(Math.round(this.xpFor(level))));
                look.text("job-lore-bonus", "%percent%", Boosters.format((level - 1) * bonus));
            }
            if (!job.description().isBlank()) {
                look.gap().raw(this.text(job.description(), player));
            }
            look.click(active ? "job-lore-working" : "job-lore-join").text("job-lore-details");
            org.bukkit.inventory.ItemStack icon = look.on(job.icon(), this.text(job.name(), player));
            menu.set(slot, active ? Menu.glow(icon) : icon, click -> {
                if (click.shift()) {
                    this.pays(click.player(), job, level);
                    return;
                }
                if (active && click.right()) {
                    this.quit(click.player(), job);
                } else if (!active) {
                    this.hire(click.player(), job);
                } else {
                    return;
                }
                this.open(click.player());
            });
        }
        int bottom = rows * 9 - 9;
        long active = works.values().stream().filter(work -> work.active).count();
        Look mine = new Look(this.plugin, player).gap();
        mine.text("job-mine-count", "%count%", String.valueOf(active), "%max%", String.valueOf(this.maxJobs(player)));
        mine.text("job-mine-total", "%level%", String.valueOf(total(works)));
        works.forEach((id, work) -> {
            if (work.active && this.jobs.containsKey(id)) {
                mine.text("job-mine-line", "%job%", this.text(this.jobs.get(id).name(), player), "%level%", String.valueOf(work.level));
            }
        });
        menu.set(bottom + 4, mine.on(Material.NETHER_STAR, this.plugin.lang().get(player, "job-mine-title")), null);
        menu.set(bottom + 5, new Look(this.plugin, player).gap().text("job-help").on(Material.BOOK, this.plugin.lang().get(player, "job-help-title")), null);
        menu.backAt(bottom + 2, bottom + 1).open(player);
    }

    /** 1.5.4: за что платят: предметы со своими названиями на языке игрока. / What pays: items named in the player's own language. */
    private void pays(Player player, Job job, int level) {
        Currency currency = this.currency();
        double bonus = 1 + (level - 1) * Math.max(0, this.config.getDouble("level-bonus-percent", 5)) / 100.0;
        List<org.bukkit.inventory.ItemStack> icons = new ArrayList<>();
        job.pays().forEach((type, pays) -> pays.forEach((key, base) -> {
            if (absent(type, key)) {
                return; // этого нет в версии сервера / this server version has no such thing
            }
            Material material = sample(type, key);
            Look look = new Look(this.plugin, player).gap();
            String what = this.plugin.lang().get(player, "job-type-" + type);
            look.price("job-pay", currency, currency.scale(BigDecimal.valueOf(base * bonus)));
            look.raw(what.isBlank() ? "" : "&7" + what);
            boolean own = material != null && !key.contains("*") && !type.equals("kill");
            icons.add(look.on(material == null ? Material.PAPER : material, own ? null : "&f" + (type.equals("enchant") ? this.plugin.lang().get(player, "job-enchant-level")
                    : this.itemName(player, key))));
        }));
        int rows = Math.max(2, Math.min(6, (icons.size() + 8) / 9 + 1));
        Menu menu = new Menu(rows, Menu.fit("§8" + Text.strip(this.text(job.name(), player)) + " » " + this.plugin.lang().get(player, "job-pays-title")));
        for (int i = 0; i < icons.size() && i < rows * 9 - 9; i++) {
            menu.set(i, icons.get(i), null);
        }
        menu.set(rows * 9 - 9, Menu.item(Material.ARROW, this.plugin.lang().get(player, "menu-back"), List.of()), click -> this.open(click.player()));
        menu.open(player);
    }

    /** 1.5.5: такого предмета или моба нет в версии сервера. / This server version has no such item or mob. */
    private static boolean absent(String type, String key) {
        if (key.contains("*") || type.equals("enchant")) {
            return false;
        }
        if (type.equals("kill")) {
            try {
                org.bukkit.entity.EntityType.valueOf(key);
                return false;
            } catch (IllegalArgumentException exception) {
                return true;
            }
        }
        return Menu.missing(key);
    }

    /** Предмет-образец для строки оплаты ("*_LOG" → OAK_LOG, ZOMBIE → яйцо). / A sample item for a pay line. */
    private static Material sample(String type, String key) {
        if (type.equals("enchant")) {
            return Material.ENCHANTED_BOOK;
        }
        if (type.equals("kill")) {
            return Menu.material(key + "_SPAWN_EGG", Material.IRON_SWORD);
        }
        if (key.equals("*")) {
            return Material.CHEST;
        }
        if (!key.contains("*")) {
            Material exact = Menu.material(key, null);
            return exact != null && exact.isItem() ? exact : switch (key) {
                case "CARROTS" -> Material.CARROT;
                case "POTATOES" -> Material.POTATO;
                case "BEETROOTS" -> Material.BEETROOT;
                case "COCOA" -> Material.COCOA_BEANS;
                case "SWEET_BERRY_BUSH" -> Material.SWEET_BERRIES;
                default -> null;
            };
        }
        String regex = key.replace("*", ".*");
        for (Material material : Material.values()) {
            if (!material.name().startsWith("LEGACY_") && material.isItem() && material.name().matches(regex)) {
                return material;
            }
        }
        return null;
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
        this.work(player, type, what, 1);
    }

    private void work(Player player, String type, String what, int times) {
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
            Double one = price(job.pays().get(type), what);
            Double base = one == null ? null : one * times;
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
        ConsoleLine.run(this.plugin, commands, player.getName(), player.getUniqueId(), "%job%", job.id(), "%level%", String.valueOf(level));
    }

    @Override
    public void minute() {
        this.flush(null);
        this.readWorkers();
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
                UsageStats.touch("Jobs");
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
        boolean builds = false;
        for (Job job : this.jobs.values()) {
            if (price(job.pays().get("break"), name) != null || price(job.pays().get("harvest"), name) != null) {
                wanted = true;
            }
            Double place = price(job.pays().get("place"), name);
            builds |= place != null && place > 0;
        }
        if (builds && this.builder(event.getPlayer()) && this.newBuild(event.getPlayer(), block)) {
            this.work(event.getPlayer(), "place", name);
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

    /** Работает ли игрок там, где платят за стройку. / Whether the player has a job that pays for building. */
    private boolean builder(Player player) {
        Map<String, Work> works = this.players.get(player.getUniqueId());
        return works != null && works.entrySet().stream().anyMatch(entry -> entry.getValue().active && this.jobs.containsKey(entry.getKey())
                && this.jobs.get(entry.getKey()).pays().containsKey("place"));
    }

    /**
     * 1.5.4: стройка платится честно: одно и то же место — один раз, а сломал построенное — столько же следующих блоков бесплатно.
     * 1.5.4: building pays fairly: one place pays once, and after breaking what was built as many next blocks don't pay.
     */
    private boolean newBuild(Player player, Block block) {
        if (!this.config.getBoolean("anti-abuse.no-rebuild", true)) {
            return true;
        }
        Chunk chunk = block.getChunk();
        long[] marks = chunk.getPersistentDataContainer().getOrDefault(this.builtKey, PersistentDataType.LONG_ARRAY, new long[0]);
        long mark = pack(block);
        for (long value : marks) {
            if (value == mark) {
                return false;
            }
        }
        // старые отметки вытесняются новыми, чанк не разрастается / old marks give way to new ones, a chunk never grows
        long[] grown = marks.length >= 4096 ? Arrays.copyOfRange(marks, marks.length - 4095, marks.length + 1) : Arrays.copyOf(marks, marks.length + 1);
        grown[grown.length - 1] = mark;
        chunk.getPersistentDataContainer().set(this.builtKey, PersistentDataType.LONG_ARRAY, grown);
        Integer owed = this.debt.get(player.getUniqueId());
        if (owed != null && owed > 0) {
            if (owed == 1) {
                this.debt.remove(player.getUniqueId());
            } else {
                this.debt.put(player.getUniqueId(), owed - 1);
            }
            return false;
        }
        return true;
    }

    private void brokeBuild(Player player, Block block) {
        if (!this.builder(player) || !this.config.getBoolean("anti-abuse.no-rebuild", true)) {
            return;
        }
        long[] marks = block.getChunk().getPersistentDataContainer().get(this.builtKey, PersistentDataType.LONG_ARRAY);
        long mark = pack(block);
        if (marks != null && Arrays.stream(marks).anyMatch(value -> value == mark)) {
            this.debt.merge(player.getUniqueId(), 1, Integer::sum);
        }
    }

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

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (!this.enabled) {
            return;
        }
        Block block = event.getBlock();
        String name = block.getType().name();
        boolean placed = this.unmark(block);
        this.brokeBuild(event.getPlayer(), block);
        if (this.plugin.extras().bigTools().extra(event.getPlayer())) {
            return; // 1.5.4: инструмент 3×3 — платят только за блок в центре / a 3×3 tool: only the centre block pays
        }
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

    /** 1.5.4: оружейник — сколько вещей появилось у игрока на самом деле. / The weaponsmith: how many items really appeared. */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCraft(org.bukkit.event.inventory.CraftItemEvent event) {
        this.crafted(event);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSmith(org.bukkit.event.inventory.SmithItemEvent event) {
        this.crafted(event);
    }

    private void crafted(org.bukkit.event.inventory.InventoryClickEvent event) {
        org.bukkit.inventory.ItemStack result = event.getCurrentItem();
        if (!this.enabled || !(event.getWhoClicked() instanceof Player player) || result == null || result.getType().isAir()
                || this.jobs.values().stream().noneMatch(job -> price(job.pays().get("craft"), result.getType().name()) != null)) {
            return;
        }
        Material material = result.getType();
        int before = held(player, material);
        this.plugin.tasks().playerLater(player, () -> {
            int made = Math.min(64 * 9, held(player, material) - before);
            for (int i = 0; i < made; i++) {
                this.work(player, "craft", material.name());
            }
        }, 1L);
    }

    private static int held(Player player, Material material) {
        int count = 0;
        for (org.bukkit.inventory.ItemStack item : player.getInventory().getContents()) {
            count += item != null && item.getType() == material ? item.getAmount() : 0;
        }
        org.bukkit.inventory.ItemStack cursor = player.getItemOnCursor();
        return count + (cursor != null && cursor.getType() == material ? cursor.getAmount() : 0);
    }

    /** 1.5.4: чародей — платят за каждый требуемый уровень. / The enchanter: pays for every required level. */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEnchant(org.bukkit.event.enchantment.EnchantItemEvent event) {
        if (this.enabled) {
            this.work(event.getEnchanter(), "enchant", event.getItem().getType().name(), Math.max(1, Math.min(30, event.getExpLevelCost())));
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
        if (player == null || !(params.equals("jobs") || params.startsWith("jobs_") || params.startsWith("job_"))) {
            return null;
        }
        if (params.startsWith("jobs_")) {
            // 1.5.4: jobs_count, jobs_max, jobs_level (общий уровень), jobs_workers / the count, the limit, the total level, all workers
            Map<String, Work> own = this.players.getOrDefault(player.getUniqueId(), Map.of());
            return switch (params) {
                case "jobs_count" -> String.valueOf(own.values().stream().filter(work -> work.active).count());
                case "jobs_max" -> player.getPlayer() == null ? "" : String.valueOf(this.maxJobs(player.getPlayer()));
                case "jobs_level" -> String.valueOf(total(own));
                case "jobs_workers" -> String.valueOf(this.workers.values().stream().mapToLong(Long::longValue).sum());
                default -> null;
            };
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
            if (rest.equals(id + "_workers")) {
                return String.valueOf(this.workers.getOrDefault(id, 0L));
            }
            if (rest.equals(id)) {
                Work work = works.get(id);
                return String.valueOf(work != null && work.active);
            }
        }
        return null;
    }
}

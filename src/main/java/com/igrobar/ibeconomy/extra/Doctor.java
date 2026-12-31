package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import org.bukkit.inventory.RecipeChoice;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.inventory.StonecuttingRecipe;

/**
 * 1.5.1: /ibe doctor — ищет ошибки в настройках и подсказывает, как исправить. Ничего не меняет.
 * 1.5.1: /ibe doctor — looks for mistakes in the settings and hints how to fix them. Changes nothing.
 */
public final class Doctor {
    /** Находка: ключ текста и подстановки. / A finding: a text key and its placeholders. */
    record Finding(String key, Object[] values) {
    }

    /** Где и почём. / Where and for how much. */
    record Price(BigDecimal price, String where) {
    }

    private static final int LIMIT = 12;
    private final IBEconomy plugin;
    private final List<Finding> found = new ArrayList<>();

    private Doctor(IBEconomy plugin) {
        this.plugin = plugin;
    }

    /** Вызывать в основном потоке (рецепты и миры). / Call on the main thread (recipes and worlds). */
    public static void run(IBEconomy plugin, CommandSender sender, String label) {
        Doctor doctor = new Doctor(plugin);
        plugin.lang().send(sender, "doc-start");
        for (Runnable check : List.<Runnable>of(doctor::network, doctor::worlds, doctor::mapNames, doctor::prices, doctor::cases, doctor::rewards, doctor::discord, doctor::files)) {
            try {
                check.run();
            } catch (RuntimeException | LinkageError exception) {
                plugin.getLogger().log(java.util.logging.Level.WARNING, "doctor", exception);
            }
        }
        for (Finding finding : doctor.found) {
            plugin.lang().sendRaw(sender, finding.key(), finding.values());
        }
        plugin.lang().send(sender, doctor.found.isEmpty() ? "doc-fine" : "doc-end", "%count%", String.valueOf(doctor.found.size()), "%label%", label);
    }

    private void add(String key, Object... values) {
        this.found.add(new Finding(key, values));
    }

    // ------------------------------------------------------------------ worlds and map names

    /** 1.5.2: сеть серверов: имена, версии, валюты, карты, часы. / The server network: names, versions, currencies, maps, clocks. */
    private void network() {
        if (!this.plugin.settings().networkEnabled) {
            return;
        }
        var network = this.plugin.network();
        if (network == null) {
            this.add("info-network-failed");
            return;
        }
        String name = this.plugin.settings().networkServerName;
        if (name == null || name.isBlank()) {
            this.add("doc-net-noname");
        }
        if (network.sameName()) {
            this.add("doc-net-name", "%server%", network.serverName());
        }
        if (Math.abs(network.clockOffset()) > 30_000L) {
            this.add("doc-net-clock", "%seconds%", String.valueOf(Math.abs(network.clockOffset()) / 1000));
        }
        if (network.peers().isEmpty()) {
            this.add("doc-net-alone");
        }
        Set<String> hosted = new LinkedHashSet<>(network.ownMaps());
        String version = this.plugin.getDescription().getVersion();
        for (var peer : network.peers()) {
            hosted.addAll(peer.maps());
            if (!peer.version().equals(version)) {
                this.add("doc-net-version", "%server%", peer.name(), "%version%", peer.version(), "%own%", version);
            }
            if (!peer.currencies().equals(network.currencies())) {
                this.add("doc-net-currencies", "%server%", peer.name(), "%list%", peer.currencies(), "%own%", network.currencies());
            }
            for (String map : peer.maps()) {
                if (!this.plugin.service().groups().asMap().containsKey(map)) {
                    this.add("doc-net-map", "%server%", peer.name(), "%map%", map);
                }
            }
        }
        for (String map : this.plugin.service().groups().asMap().keySet()) {
            if (!network.peers().isEmpty() && !hosted.contains(map)) {
                this.add("doc-net-nobody", "%map%", map);
            }
        }
    }

    private void worlds() {
        Map<String, List<String>> groups = this.plugin.service().groups().asMap();
        if (groups.isEmpty()) {
            return;
        }
        Set<String> loaded = new LinkedHashSet<>();
        for (World world : Bukkit.getWorlds()) {
            loaded.add(world.getName().toLowerCase(Locale.ROOT));
            if ("default".equalsIgnoreCase(this.plugin.service().groupOfWorld(world.getName()))) {
                this.add("doc-world", "%world%", world.getName());
            }
        }
        groups.forEach((group, worlds) -> {
            if (this.plugin.network() != null && !this.plugin.network().hosts(group)) {
                return; // карта на другом сервере сети / the map is on another server of the network
            }
            for (String world : worlds) {
                if (!world.contains("*") && !loaded.contains(world.toLowerCase(Locale.ROOT))) {
                    this.add("doc-world-missing", "%world%", world, "%map%", group);
                }
            }
        });
    }

    /** Списки карт в config.yml: каждое имя должно быть группой или миром. / Map lists in config.yml: every name must be known. */
    private void mapNames() {
        if (this.plugin.service().groups().asMap().isEmpty()) {
            return;
        }
        for (String path : this.plugin.getConfig().getKeys(true)) {
            String key = path.substring(path.lastIndexOf('.') + 1);
            if (!List.of("maps", "disabled-maps", "no-income-maps", "reward-maps", "hub-maps").contains(key) || !this.plugin.getConfig().isList(path) || this.off(path)) {
                continue;
            }
            for (String map : this.plugin.getConfig().getStringList(path)) {
                if (!List.of("hub", "lobby", "spawn", "all", "*", "default").contains(map.toLowerCase(Locale.ROOT))
                        && this.plugin.service().groups().resolve(map) == null && Bukkit.getWorld(map) == null) {
                    this.add("doc-map-name", "%map%", map, "%path%", path,
                            "%file%", com.igrobar.ibeconomy.config.ConfigFiles.where(java.util.Arrays.asList(path.split("\\."))));
                }
            }
        }
    }

    /** Функция выключена — её карты не важны. / The feature is off — its maps don't matter. */
    private boolean off(String path) {
        for (int dot = path.lastIndexOf('.'); dot > 0; dot = path.lastIndexOf('.', dot - 1)) {
            if (!this.plugin.getConfig().getBoolean(path.substring(0, dot) + ".enabled", true)) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------ prices

    private static void cheaper(Map<Material, Price> map, Material material, BigDecimal price, String where) {
        if (material != null && price != null && price.signum() > 0) {
            map.merge(material, new Price(price, where), (a, b) -> a.price().compareTo(b.price()) <= 0 ? a : b);
        }
    }

    private static void dearer(Map<Material, Price> map, Material material, BigDecimal price, String where) {
        if (material != null && price != null && price.signum() > 0) {
            map.merge(material, new Price(price, where), (a, b) -> a.price().compareTo(b.price()) >= 0 ? a : b);
        }
    }

    private void prices() {
        Extras extras = this.plugin.extras();
        Currency primary = this.plugin.service().currencyManager().primary();
        Set<String> told = new LinkedHashSet<>();
        List<String> maps = extras.sell().realMaps();
        for (String map : maps) {
            Map<Material, Price> buy = new HashMap<>();
            Map<Material, Price> sell = new HashMap<>();
            if (extras.sell().enabled()) {
                for (String name : Materials.names()) {
                    Material material = Material.matchMaterial(name);
                    dearer(sell, material, extras.sell().rawPrice(material, map), "/sell");
                }
            }
            if (extras.traders().enabled()) {
                for (String id : extras.traders().ids()) {
                    Traders.Trader trader = extras.traders().get(id);
                    if (trader == null || !trader.mode.equals("shop") || !this.here(trader, map) || !this.primary(trader.currency, primary)) {
                        continue;
                    }
                    boolean preset = !trader.shop.isEmpty();
                    this.offers(buy, sell, extras.traders().offersOf(preset ? trader.shop : id, preset), id);
                }
            }
            if (extras.customMenus().enabled()) {
                extras.customMenus().goods((menu, shop, material) -> {
                    if (this.primary(shop.getString("currency", ""), primary)
                            && (shop.getStringList("maps").isEmpty() || extras.sell().onMap(shop.getStringList("maps"), map))) {
                        cheaper(buy, material, Money.parse(shop.getString("buy", "0")), "menus/" + menu);
                        dearer(sell, material, Money.parse(shop.getString("sell", "0")), "menus/" + menu);
                    }
                });
            }
            this.loops(map, buy, sell, told);
            this.crafting(map, buy, sell, told);
        }
    }

    private boolean primary(String id, Currency primary) {
        return id == null || id.isBlank() || id.equalsIgnoreCase(primary.id());
    }

    private boolean here(Traders.Trader trader, String map) {
        return trader.location != null && trader.location.getWorld() != null && map.equalsIgnoreCase(this.plugin.service().groupOfWorld(trader.location.getWorld().getName()));
    }

    private void offers(Map<Material, Price> buy, Map<Material, Price> sell, List<Traders.Offer> offers, String id) {
        if (offers == null) {
            return;
        }
        for (Traders.Offer offer : offers) {
            if (offer.item == null || !Traders.plain(offer.item) || !offer.commands.isEmpty()) {
                continue;
            }
            BigDecimal amount = BigDecimal.valueOf(Math.max(1, offer.amount));
            cheaper(buy, offer.item.getType(), offer.buy.divide(amount, 6, RoundingMode.HALF_UP), "NPC " + id);
            dearer(sell, offer.item.getType(), offer.sell.divide(amount, 6, RoundingMode.HALF_UP), "NPC " + id);
        }
    }

    private static String number(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
    }

    private void loops(String map, Map<Material, Price> buy, Map<Material, Price> sell, Set<String> told) {
        for (Map.Entry<Material, Price> entry : buy.entrySet()) {
            Price back = sell.get(entry.getKey());
            if (back != null && back.price().compareTo(entry.getValue().price()) > 0 && told.size() < LIMIT
                    && told.add(entry.getKey() + entry.getValue().where() + back.where())) {
                this.add("doc-loop", "%item%", Auction.itemName(new ItemStack(entry.getKey())), "%buy%", number(entry.getValue().price()), "%where%", entry.getValue().where(),
                        "%sell%", number(back.price()), "%to%", back.where(), "%map%", this.plugin.groupDisplayName(map));
            }
        }
    }

    /** Купил дёшево, скрафтил, продал дороже. / Buy cheap, craft, sell for more. */
    private void crafting(String map, Map<Material, Price> buy, Map<Material, Price> sell, Set<String> told) {
        if (buy.isEmpty()) {
            return;
        }
        Iterator<Recipe> recipes = Bukkit.recipeIterator();
        while (recipes.hasNext() && told.size() < LIMIT) {
            Recipe recipe;
            try {
                recipe = recipes.next();
            } catch (RuntimeException exception) {
                continue; // рецепт мода без Bukkit-вида / a mod's recipe without a Bukkit form
            }
            List<RecipeChoice> parts = new ArrayList<>();
            if (recipe instanceof ShapedRecipe shaped) {
                for (String row : shaped.getShape()) {
                    for (char c : row.toCharArray()) {
                        RecipeChoice choice = shaped.getChoiceMap().get(c);
                        if (choice != null) {
                            parts.add(choice);
                        }
                    }
                }
            } else if (recipe instanceof ShapelessRecipe shapeless) {
                parts.addAll(shapeless.getChoiceList());
            } else if (recipe instanceof StonecuttingRecipe cutting) {
                parts.add(cutting.getInputChoice());
            } else {
                continue;
            }
            ItemStack result = recipe.getResult();
            Price back = result == null ? null : sell.get(result.getType());
            if (back == null || parts.isEmpty() || !Traders.plain(result)) {
                continue;
            }
            BigDecimal cost = BigDecimal.ZERO;
            for (RecipeChoice part : parts) {
                BigDecimal best = null;
                if (part instanceof RecipeChoice.MaterialChoice choice) {
                    for (Material material : choice.getChoices()) {
                        Price price = buy.get(material);
                        best = price != null && (best == null || price.price().compareTo(best) < 0) ? price.price() : best;
                    }
                }
                if (best == null) {
                    cost = null;
                    break;
                }
                cost = cost.add(best);
            }
            if (cost == null) {
                continue;
            }
            BigDecimal income = back.price().multiply(BigDecimal.valueOf(result.getAmount()));
            if (income.compareTo(cost) > 0 && told.add("craft" + result.getType())) {
                this.add("doc-craft", "%item%", Auction.itemName(new ItemStack(result.getType())), "%amount%", String.valueOf(result.getAmount()), "%buy%", number(cost),
                        "%sell%", number(income), "%to%", back.where(), "%map%", this.plugin.groupDisplayName(map));
            }
        }
    }

    // ------------------------------------------------------------------ cases, rewards

    private void cases() {
        Cases cases = this.plugin.extras().cases();
        if (!cases.enabled()) {
            return;
        }
        for (String id : cases.placedIds()) {
            Cases.Placed one = cases.placedCase(id);
            if (one != null && !cases.labelShown(one)) {
                this.add("doc-case-label", "%case%", id); // 1.6.0: «пропала голограмма» / "the hologram is gone"
            }
        }
        for (String id : cases.templateIds()) {
            Cases.Template template = cases.template(id);
            this.prizes(cases, template, template.rewards, id);
            template.maps.forEach((map, prizes) -> this.prizes(cases, template, prizes, id + " @" + map));
        }
    }

    private void prizes(Cases cases, Cases.Template template, List<Cases.Reward> prizes, String where) {
        if (prizes.isEmpty()) {
            this.add("doc-case-empty", "%case%", where);
            return;
        }
        int number = 0;
        for (Cases.Reward prize : prizes) {
            number++;
            String problem = null;
            if (!prize.itemSpec.isBlank() && prize.item == null) {
                problem = prize.itemSpec;
            } else if (!prize.key.isBlank() && cases.template(prize.key) == null) {
                problem = "key: " + prize.key;
            } else if (!prize.rank.isBlank() && !cases.hasRank(prize.rank)) {
                problem = "rank: " + prize.rank;
            } else if (!prize.totem.isBlank() && !cases.hasTotem(prize.totem)) {
                problem = "totem: " + prize.totem;
            } else if (!prize.kit.isBlank() && !this.plugin.extras().joinKits().hasKit(prize.kit)) {
                problem = "kit: " + prize.kit; // 1.5.6: набора с таким именем нет / there is no kit with this name
            } else if (!prize.currency.isBlank() && this.plugin.service().currencyManager().get(prize.currency) == null) {
                problem = "currency: " + prize.currency;
            } else if (prize.weight <= 0) {
                problem = "weight: " + prize.weight;
            } else {
                for (String command : prize.commands) {
                    problem = problem == null ? this.badCommand(command) : problem;
                }
                if (problem == null && prize.item == null && prize.money == null && prize.key.isBlank() && prize.rank.isBlank() && prize.totem.isBlank() && prize.kit.isBlank()
                        && prize.xp <= 0 && prize.commands.isEmpty()) {
                    problem = "?";
                }
            }
            if (problem != null) {
                this.add("doc-case-prize", "%case%", where, "%number%", String.valueOf(number), "%problem%", problem);
            }
        }
        boolean ranks = prizes.stream().anyMatch(prize -> !prize.rank.isBlank());
        if (ranks && Bukkit.getPluginManager().getPlugin("LuckPerms") == null) {
            this.add("doc-case-ranks", "%case%", where);
        }
    }

    /** null — команда есть. / null — the command exists. */
    private String badCommand(String command) {
        String[] parts = (command.startsWith("/") ? command.substring(1) : command).trim().split("\\s+");
        if (!CustomMenus.commandExists(parts[0])) {
            return "/" + parts[0];
        }
        if (parts.length > 3 && parts[0].equalsIgnoreCase("ibcase") && parts[1].equalsIgnoreCase("givekey") && this.plugin.extras().cases().template(parts[3]) == null) {
            return "ibcase givekey … " + parts[3];
        }
        return null;
    }

    /** Награды и списки в своих файлах 1.5.1. / Rewards and lists in the 1.5.1 files. */
    private void rewards() {
        Extras extras = this.plugin.extras();
        this.section(extras.achievements(), "achievements.yml", "achievements", "reward");
        this.section(extras.collections(), "collections.yml", "collections", "reward");
        this.section(extras.contracts(), "contracts.yml", "contracts", "reward");
        this.section(extras.liveAuction(), "live-auction.yml", "lots", "");
    }

    private void section(Feature feature, String file, String root, String reward) {
        if (!feature.enabled()) {
            return;
        }
        ConfigurationSection section = YamlConfiguration.loadConfiguration(this.plugin.file(file)).getConfigurationSection(root);
        if (section == null) {
            this.add("doc-file-empty", "%file%", file);
            return;
        }
        for (String id : section.getKeys(false)) {
            ConfigurationSection prize = reward.isEmpty() ? section.getConfigurationSection(id) : section.getConfigurationSection(id + "." + reward);
            if (prize == null) {
                continue;
            }
            for (String command : prize.getStringList("commands")) {
                String problem = this.badCommand(command);
                if (problem != null) {
                    this.add("doc-reward", "%file%", file, "%name%", id, "%problem%", problem);
                }
            }
            for (String item : prize.getStringList("items")) {
                ItemStack stack = Cases.safeItem(item);
                if (stack == null || stack.getType().isAir()) {
                    this.add("doc-reward", "%file%", file, "%name%", id, "%problem%", item);
                }
            }
        }
    }

    private void discord() {
        boolean hook = this.plugin.settings().discordWebhook != null && this.plugin.settings().discordWebhook.startsWith("https://");
        if (this.plugin.settings().discordEnabled && !hook) {
            this.add("doc-discord");
        }
        if (this.plugin.extras().dailyReport().enabled() && !(this.plugin.settings().discordEnabled && hook)) {
            this.add("doc-report");
        }
        if (this.plugin.extras().wipeSchedule().enabled() && this.plugin.extras().wipeSchedule().planned() == 0) {
            this.add("doc-wipe");
        }
    }

    /** Файлы yml с ошибкой в отступах или кавычках. / yml files with broken indents or quotes. */
    private void files() {
        List<java.io.File> all = new ArrayList<>();
        for (String folder : List.of("", "shops", "cases", "holograms", "game", "menus", "lang", "currencies", "economy", "land", "interface", "admin", "clans", "events", "pvp")) {
            java.io.File[] list = new java.io.File(this.plugin.getDataFolder(), folder).listFiles((dir, name) -> name.endsWith(".yml"));
            if (list != null) {
                all.addAll(List.of(list));
            }
        }
        for (java.io.File file : all) {
            try {
                new YamlConfiguration().load(file);
            } catch (Exception exception) {
                String message = String.valueOf(exception.getMessage());
                java.util.regex.Matcher line = java.util.regex.Pattern.compile("line (\\d+)").matcher(message);
                this.add("doc-yaml", "%file%", file.getName(), "%line%", line.find() ? line.group(1) : "?");
            }
        }
    }
}

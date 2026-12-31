package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.config.ConfigEdit;
import com.igrobar.ibeconomy.currency.Currency;
import com.igrobar.ibeconomy.util.Money;
import com.igrobar.ibeconomy.util.Text;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;

/**
 * 1.5.0: мастер первой настройки (/ibe setup): семь вопросов кнопками в одном окне. Пока не нажато «Готово», не меняется
 * ничего; вопрос без ответа оставляет настройку как есть; перед записью файлы копируются в backups/.
 * 1.5.0: the first setup wizard (/ibe setup): seven questions as buttons in one window. Nothing changes until "Done"; an
 * unanswered question leaves its setting alone; the files are copied to backups/ before writing.
 */
public final class SetupWizard {
    private static final String HINT = "setup.hint";
    private static final List<String[]> SYMBOLS = List.of(new String[] {"Dollar", "Dollars", "$"}, new String[] {"Euro", "Euros", "€"},
            new String[] {"Рубль", "Рубли", "₽"}, new String[] {"Гривня", "Гривні", "₴"}, new String[] {"Coin", "Coins", "⛃"});
    private static final List<String> START = List.of("0", "100", "500", "1000", "5000");
    static final List<String> LANGUAGES = List.of("auto", "en", "ru", "uk", "de", "es", "fr", "pl", "pt", "tr", "zh");
    private static final Map<String, String> LANGUAGE_NAMES = Map.of("en", "English", "ru", "Русский", "uk", "Українська", "de", "Deutsch", "es", "Español",
            "fr", "Français", "pl", "Polski", "pt", "Português", "tr", "Türkçe", "zh", "中文");
    private static final List<String> TAXES = List.of("off", "light", "strong");

    /** Ответы; null — не трогать. / Answers; null — leave alone. */
    static final class Draft {
        String[] symbol;
        BigDecimal start;
        Boolean perMap;
        String taxes;
        String hub;
        /** auto — у каждого свой, иначе один для всех. / auto — everyone their own, otherwise one for all. */
        String language;
        /** Раздел функции → включить или выключить; только изменённые. / Feature section → on or off; changed ones only. */
        final Map<String, Boolean> features = new LinkedHashMap<>();
        /** Деньги у игроков уже есть — способ хранения менять нельзя. / Players already have money — storage can't be changed. */
        boolean money;
    }

    private final IBEconomy plugin;
    private final Map<UUID, Draft> drafts = new ConcurrentHashMap<>();

    SetupWizard(IBEconomy plugin) {
        this.plugin = plugin;
    }

    private String text(Player player, String key, Object... placeholders) {
        return this.plugin.lang().get(player, key, placeholders);
    }

    /** Самый первый запуск плагина: подсказать админу. / The very first start: hint the admin. */
    public void firstRun() {
        try {
            this.plugin.service().accounts().storage().setMeta(HINT, "1");
        } catch (SQLException exception) {
            this.plugin.getLogger().fine("setup: " + exception.getMessage());
        }
    }

    public void join(Player player) {
        if (!player.hasPermission("ibeconomy.admin")) {
            return;
        }
        this.plugin.tasks().async(() -> {
            try {
                if (this.plugin.service().accounts().storage().getMeta(HINT) != null) {
                    this.plugin.tasks().playerLater(player, () -> this.plugin.lang().send(player, "setup-hint"), 80L);
                }
            } catch (SQLException ignored) {
                // подсказка не важна / the hint doesn't matter
            }
        });
    }

    private void forgetHint() {
        this.plugin.tasks().async(() -> {
            try {
                this.plugin.service().accounts().storage().setMeta(HINT, null);
            } catch (SQLException ignored) {
                // подсказка не важна / the hint doesn't matter
            }
        });
    }

    public void open(Player player) {
        Draft draft = this.drafts.computeIfAbsent(player.getUniqueId(), key -> new Draft());
        this.plugin.tasks().async(() -> {
            try {
                this.plugin.service().accounts().flush();
                // стартовые деньги самого админа и новичков не считаются: иначе вопрос был бы закрыт и на новом сервере
                // starting money of the admin and newcomers doesn't count, or the question would be locked on a new server too
                Currency primary = this.plugin.service().currencyManager().primary();
                draft.money = this.plugin.service().accounts().storage().othersHaveMoney(primary.id(), player.getUniqueId(),
                        primary.scale(primary.defaultStartingBalance()));
            } catch (SQLException exception) {
                draft.money = true;
            }
            this.plugin.tasks().player(player, () -> this.show(player, draft));
        });
    }

    // ------------------------------------------------------------------ the window

    /** Описание вопроса, список ответов и отметка выбранного. / The question's text, its answers and the chosen mark. */
    private List<String> lore(Player player, String key, List<String> options, int chosen) {
        List<String> lore = new ArrayList<>(List.of(this.text(player, key).split("\n")));
        lore.add("");
        lore.add((chosen < 0 ? Text.color("&a▶ ") : Text.color("&7  ")) + this.text(player, "setup-keep"));
        for (int i = 0; i < options.size(); i++) {
            lore.add(Text.color((i == chosen ? "&a▶ &f" : "&7  ") + options.get(i)));
        }
        lore.add("");
        lore.add(this.text(player, "setup-click"));
        return lore;
    }

    /** -1 (как есть) → 0 → 1 → … → -1. */
    private static int next(int at, int size) {
        return at + 1 >= size ? -1 : at + 1;
    }

    private void show(Player player, Draft draft) {
        Currency currency = this.plugin.service().currencyManager().primary();
        Menu menu = new Menu(4, this.text(player, "setup-title")).noHome();
        // 1. валюта / the currency
        List<String> symbols = new ArrayList<>(SYMBOLS.stream().map(s -> s[2] + " " + s[1]).toList());
        int symbol = draft.symbol == null ? -1 : SYMBOLS.indexOf(draft.symbol);
        if (draft.symbol != null && symbol < 0) {
            symbols.add(draft.symbol[2] + " " + draft.symbol[1]);
            symbol = symbols.size() - 1;
        }
        int symbolAt = symbol;
        menu.set(10, Menu.item(Material.GOLD_INGOT, this.text(player, "setup-currency", "%now%", currency.symbol() + " " + currency.namePlural()),
                this.lore(player, "setup-currency-lore", symbols, symbol)), click -> {
            if (click.right()) {
                this.ask(player, "setup-ask-currency", input -> {
                    String[] parts = input.split("[;,]");
                    draft.symbol = parts.length < 3 ? new String[] {input.trim(), input.trim(), input.trim()} : new String[] {parts[0].trim(), parts[1].trim(), parts[2].trim()};
                    this.show(player, draft);
                });
                return;
            }
            int at = symbolAt >= SYMBOLS.size() ? -1 : next(symbolAt, SYMBOLS.size());
            draft.symbol = at < 0 ? null : SYMBOLS.get(at);
            this.show(player, draft);
        });
        // 2. стартовые деньги / starting money
        List<String> starts = new ArrayList<>(START);
        int start = draft.start == null ? -1 : START.indexOf(draft.start.toPlainString());
        if (draft.start != null && start < 0) {
            starts.add(draft.start.toPlainString());
            start = starts.size() - 1;
        }
        int startAt = start;
        menu.set(11, Menu.item(Material.EMERALD, this.text(player, "setup-start", "%now%", currency.format(currency.defaultStartingBalance())),
                this.lore(player, "setup-start-lore", starts, start)), click -> {
            if (click.right()) {
                this.ask(player, "setup-ask-start", input -> {
                    BigDecimal value = input.equals("0") ? BigDecimal.ZERO : Money.parse(input);
                    if (value == null || value.signum() < 0) {
                        this.plugin.lang().send(player, "invalid-amount", "%input%", input);
                    } else {
                        draft.start = value;
                    }
                    this.show(player, draft);
                });
                return;
            }
            int at = startAt >= START.size() ? -1 : next(startAt, START.size());
            draft.start = at < 0 ? null : new BigDecimal(START.get(at));
            this.show(player, draft);
        });
        // 3. общий баланс или по картам / shared or per map
        String now = this.text(player, currency.perWorldGroup() ? "setup-per-map" : "setup-shared");
        if (draft.money) {
            menu.set(12, Menu.item(Material.MAP, this.text(player, "setup-maps", "%now%", now), List.of(this.text(player, "setup-maps-locked").split("\n"))), null);
        } else {
            menu.set(12, Menu.item(Material.MAP, this.text(player, "setup-maps", "%now%", now), this.lore(player, "setup-maps-lore",
                    List.of(this.text(player, "setup-shared"), this.text(player, "setup-per-map")), draft.perMap == null ? -1 : draft.perMap ? 1 : 0)), click -> {
                draft.perMap = draft.perMap == null ? Boolean.FALSE : draft.perMap ? null : Boolean.TRUE;
                this.show(player, draft);
            });
        }
        // 4. налоги / taxes
        menu.set(13, Menu.item(Material.PAPER, this.text(player, "setup-taxes", "%now%", currency.payTaxPercent().stripTrailingZeros().toPlainString() + "%"),
                this.lore(player, "setup-taxes-lore", TAXES.stream().map(tax -> this.text(player, "setup-taxes-" + tax)).toList(),
                        draft.taxes == null ? -1 : TAXES.indexOf(draft.taxes))), click -> {
            int at = next(draft.taxes == null ? -1 : TAXES.indexOf(draft.taxes), TAXES.size());
            draft.taxes = at < 0 ? null : TAXES.get(at);
            this.show(player, draft);
        });
        // 5. хаб / the hub
        List<String> worlds = new ArrayList<>();
        worlds.add("");
        for (World world : Bukkit.getWorlds()) {
            if (base(world.getName()).equals(world.getName())) {
                worlds.add(world.getName());
            }
        }
        List<String> hubNow = this.plugin.getConfig().getStringList("no-income-maps");
        menu.set(14, Menu.item(Material.ENDER_EYE, this.text(player, "setup-hub", "%now%", hubNow.isEmpty() ? "-" : String.join(", ", hubNow)),
                this.lore(player, "setup-hub-lore", worlds.stream().map(world -> world.isEmpty() ? this.text(player, "setup-hub-none") : world).toList(),
                        draft.hub == null ? -1 : worlds.indexOf(draft.hub))), click -> {
            int at = next(draft.hub == null ? -1 : worlds.indexOf(draft.hub), worlds.size());
            draft.hub = at < 0 ? null : worlds.get(at);
            this.show(player, draft);
        });
        // 6. язык / the language
        boolean own = this.plugin.settings().perPlayerLanguage;
        menu.set(15, Menu.item(Material.WRITABLE_BOOK, this.text(player, "setup-language", "%now%", this.language(player, own ? "auto" : com.igrobar.ibeconomy.config.Lang.normalize(this.plugin.settings().language))),
                this.lore(player, "setup-language-lore", LANGUAGES.stream().map(language -> this.language(player, language)).toList(),
                        draft.language == null ? -1 : LANGUAGES.indexOf(draft.language))), click -> {
            int at = next(draft.language == null ? -1 : LANGUAGES.indexOf(draft.language), LANGUAGES.size());
            draft.language = at < 0 ? null : LANGUAGES.get(at);
            this.show(player, draft);
        });
        // 7. функции / features
        Editor editor = this.plugin.extras().editor();
        List<Feature> switches = editor.switches();
        long on = switches.stream().filter(feature -> this.value(draft, feature)).count();
        menu.set(16, Menu.item(Material.LEVER, this.text(player, "setup-features", "%on%", String.valueOf(on), "%total%", String.valueOf(switches.size())),
                List.of(this.text(player, "setup-features-lore", "%count%", String.valueOf(draft.features.size())).split("\n"))), click -> this.features(player, draft, 0));
        int answers = (draft.symbol == null ? 0 : 1) + (draft.start == null ? 0 : 1) + (draft.perMap == null ? 0 : 1)
                + (draft.taxes == null ? 0 : 1) + (draft.hub == null ? 0 : 1)
                + (draft.language == null ? 0 : 1) + draft.features.size();
        menu.set(4, Menu.item(Material.KNOWLEDGE_BOOK, this.text(player, "ah-help-title"), List.of(this.text(player, "setup-help").split("\n"))), null);
        menu.set(30, Menu.item(Material.LIME_WOOL, this.text(player, "setup-done"), List.of(this.text(player, "setup-done-lore", "%count%", String.valueOf(answers)).split("\n"))), click -> {
            this.drafts.remove(player.getUniqueId());
            player.closeInventory();
            this.forgetHint();
            this.apply(player, draft);
        });
        menu.set(32, Menu.item(Material.RED_WOOL, this.text(player, "setup-cancel"), List.of(this.text(player, "setup-cancel-lore").split("\n"))), click -> {
            this.drafts.remove(player.getUniqueId());
            this.forgetHint();
            player.closeInventory();
            this.plugin.lang().send(player, "confirm-cancelled");
        });
        menu.open(player);
    }

    /** Каким станет выключатель без списка функций: налоги меняет вопрос 4. / What a switch becomes without the list: question 4 changes the taxes. */
    private static boolean base(Draft draft, Feature feature) {
        return draft.taxes != null && (feature.path().equals("income-tax") || feature.path().equals("wealth-tax")) ? draft.taxes.equals("strong") : feature.enabled();
    }

    private boolean value(Draft draft, Feature feature) {
        return draft.features.getOrDefault(feature.path(), base(draft, feature));
    }

    /** Список функций внутри мастера: выбор запоминается и записывается только по «Готово». / The feature list inside the wizard: saved only on "Done". */
    private void features(Player player, Draft draft, int page) {
        this.plugin.extras().editor().switchList(player, page, next -> this.features(player, draft, next), back -> this.show(back, draft),
                feature -> this.value(draft, feature), feature -> draft.features.containsKey(feature.path()), feature -> {
                    boolean value = !this.value(draft, feature);
                    if (value == base(draft, feature)) {
                        draft.features.remove(feature.path());
                    } else {
                        draft.features.put(feature.path(), value);
                    }
                    this.features(player, draft, page);
                }).open(player);
    }

    /** auto → «у каждого свой», ru → «Русский». / auto → "everyone their own", ru → "Русский". */
    String language(Player player, String language) {
        return language.equals("auto") ? this.text(player, "setup-language-auto") : LANGUAGE_NAMES.getOrDefault(language, language);
    }

    /**
     * Есть ли на сервере хоть одна карта из death-loss.maps; если нет (на новом сервере нет «anarchy»), потеря денег не работала бы нигде.
     * Whether any map of death-loss.maps exists; if not (a new server has no "anarchy"), the money loss would work nowhere.
     */
    static boolean anyMap(List<String> maps, java.util.Collection<String> known) {
        for (String map : maps) {
            String name = map == null ? "" : map.trim().toLowerCase(Locale.ROOT);
            for (String group : known) {
                if (group.equalsIgnoreCase(name) || group.equalsIgnoreCase(name + "_group")) {
                    return true;
                }
            }
        }
        return false;
    }

    private void ask(Player player, String key, java.util.function.Consumer<String> action) {
        player.closeInventory();
        this.plugin.extras().chatInput().ask(player, key, action);
    }

    // ------------------------------------------------------------------ writing

    /** world_nether → world. */
    static String base(String world) {
        return world.replaceAll("(?i)_(nether|the_end|end)$", "");
    }

    /** Миры по картам: survival, survival_nether, survival_the_end → survival_group. / Worlds by map. */
    static Map<String, List<String>> groups(List<String> worlds) {
        Map<String, List<String>> out = new LinkedHashMap<>();
        for (String world : worlds) {
            out.computeIfAbsent(base(world).toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "_") + "_group", key -> new ArrayList<>()).add(world);
        }
        return out;
    }

    private void apply(Player player, Draft draft) {
        File folder = this.plugin.getDataFolder();
        File config = new File(folder, "config.yml");
        Currency primary = this.plugin.service().currencyManager().primary();
        File currency = new File(folder, "currencies" + File.separator + primary.id() + ".yml");
        List<String> done = new ArrayList<>();
        try {
            File backup = new File(folder, "backups" + File.separator + "setup-" + new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date()));
            Files.createDirectories(backup.toPath());
            Files.writeString(new File(backup, "config.yml").toPath(), com.igrobar.ibeconomy.config.ConfigFiles.read(config));
            if (currency.isFile()) {
                Files.copy(currency.toPath(), new File(backup, currency.getName()).toPath());
                if (draft.symbol != null) {
                    ConfigEdit.set(currency, ConfigEdit.quote(draft.symbol[0]), "name");
                    ConfigEdit.set(currency, ConfigEdit.quote(draft.symbol[1]), "name-plural");
                    ConfigEdit.set(currency, ConfigEdit.quote(draft.symbol[2]), "symbol");
                    done.add(draft.symbol[2] + " " + draft.symbol[1]);
                }
                if (draft.start != null) {
                    ConfigEdit.set(currency, draft.start.toPlainString(), "starting-balance");
                    done.add("starting-balance: " + draft.start.toPlainString());
                }
                if (draft.perMap != null && !draft.money) {
                    ConfigEdit.set(currency, draft.perMap.toString(), "per-world-group");
                    done.add("per-world-group: " + draft.perMap);
                }
                if (draft.taxes != null) {
                    ConfigEdit.set(currency, draft.taxes.equals("off") ? "0" : draft.taxes.equals("light") ? "2" : "5", "pay", "tax-percent");
                }
            }
            // карты ещё не описаны — собрать их по мирам / the maps are not described yet — build them from the worlds
            if (draft.perMap != null && draft.perMap && !draft.money && this.plugin.service().groups().asMap().isEmpty()) {
                for (Map.Entry<String, List<String>> group : groups(Bukkit.getWorlds().stream().map(World::getName).toList()).entrySet()) {
                    ConfigEdit.set(config, "[" + String.join(", ", group.getValue().stream().map(ConfigEdit::quote).toList()) + "]", "world-groups", group.getKey());
                    done.add(group.getKey());
                }
            }
            if (draft.taxes != null) {
                ConfigEdit.set(config, String.valueOf(draft.taxes.equals("strong")), "income-tax", "enabled");
                ConfigEdit.set(config, String.valueOf(draft.taxes.equals("strong")), "wealth-tax", "enabled");
                done.add("taxes: " + draft.taxes);
            }
            if (draft.hub != null) {
                ConfigEdit.set(config, draft.hub.isEmpty() ? "[]" : "[" + ConfigEdit.quote(draft.hub) + "]", "no-income-maps");
                done.add("no-income-maps: [" + draft.hub + "]");
            }
            if (draft.language != null) {
                boolean auto = draft.language.equals("auto");
                ConfigEdit.set(config, String.valueOf(auto), "use-player-language");
                if (!auto) {
                    ConfigEdit.set(config, draft.language, "language");
                }
                done.add("language: " + draft.language);
            }
            // последними: выбор в списке функций главнее ответа про налоги / last: the feature list wins over the taxes answer
            for (Map.Entry<String, Boolean> feature : draft.features.entrySet()) {
                List<String> path = new ArrayList<>(List.of(feature.getKey().split("\\.")));
                path.add("enabled");
                String own = this.plugin.extras().all().stream().filter(f -> f.ownFile() != null && f.path().equals(feature.getKey())).map(Feature::ownFile).findFirst().orElse(null);
                if (own != null) {
                    ConfigEdit.set(this.plugin.file(own), feature.getValue().toString(), "enabled");
                } else {
                    ConfigEdit.set(config, feature.getValue().toString(), path.toArray(new String[0]));
                }
                done.add((feature.getValue() ? "+" : "-") + feature.getKey());
            }
            if (Boolean.TRUE.equals(draft.features.get("death-loss"))) {
                List<String> maps = this.plugin.getConfig().getStringList("death-loss.maps");
                java.util.Set<String> known = new java.util.LinkedHashSet<>(this.plugin.service().groups().asMap().keySet());
                if (known.isEmpty() && draft.perMap != null && draft.perMap && !draft.money) {
                    known.addAll(groups(Bukkit.getWorlds().stream().map(World::getName).toList()).keySet());
                }
                if (!maps.isEmpty() && !anyMap(maps, known)) {
                    ConfigEdit.set(config, "[]", "death-loss", "maps"); // [] — на всех картах / [] — on every map
                }
            }
        } catch (IOException exception) {
            this.plugin.lang().send(player, "error", "%error%", String.valueOf(exception.getMessage()));
            return;
        }
        this.plugin.reload();
        this.plugin.audit(player.getName() + " finished /ibe setup: " + (done.isEmpty() ? "no changes" : String.join(", ", done)));
        this.plugin.lang().send(player, done.isEmpty() ? "setup-nothing" : "setup-finished", "%changes%", String.join(", ", done));
    }
}

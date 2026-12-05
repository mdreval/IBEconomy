package com.igrobar.ibeconomy.extra;

import com.igrobar.ibeconomy.IBEconomy;
import com.igrobar.ibeconomy.gui.MenuHolder;
import com.igrobar.ibeconomy.util.Text;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * Меню для игроков Bedrock (Geyser + Floodgate): любое меню-сундук плагина показывается формой с кнопками.
 * Кнопка = предмет меню, нажатие = клик по этому предмету. Без Floodgate ничего не делает.
 * Menus for Bedrock players (Geyser + Floodgate): every chest menu of the plugin is shown as a form with buttons.
 * A button = a menu item, pressing it = clicking that item. Does nothing without Floodgate.
 */
public final class BedrockMenus extends Feature implements Listener {
    /** Сколько форм уже показано игроку. / How many forms a player has been shown. */
    private final java.util.Map<UUID, Integer> shown = new java.util.concurrent.ConcurrentHashMap<>();

    public BedrockMenus(IBEconomy plugin) {
        super(plugin);
    }

    @Override
    protected String path() {
        return "bedrock-menus";
    }

    @Override
    protected boolean enabledByDefault() {
        return true;
    }

    private static ClassLoader loader() {
        var plugin = Bukkit.getPluginManager().getPlugin("floodgate");
        return plugin == null ? BedrockMenus.class.getClassLoader() : plugin.getClass().getClassLoader();
    }

    private static Object api() {
        try {
            if (!Bukkit.getPluginManager().isPluginEnabled("floodgate")) {
                return null;
            }
            Class<?> type = Class.forName("org.geysermc.floodgate.api.FloodgateApi", true, loader());
            return type.getMethod("getInstance").invoke(null);
        } catch (ReflectiveOperationException | LinkageError | RuntimeException exception) {
            return null;
        }
    }

    /** Игрок с Bedrock? / Is this a Bedrock player? */
    public static boolean bedrock(UUID uuid) {
        Object api = api();
        if (api == null) {
            return false;
        }
        try {
            Class<?> type = Class.forName("org.geysermc.floodgate.api.FloodgateApi", true, loader());
            return (boolean) type.getMethod("isFloodgatePlayer", UUID.class).invoke(api, uuid);
        } catch (ReflectiveOperationException | LinkageError | RuntimeException exception) {
            return false;
        }
    }

    /**
     * Показать простую форму: заголовок, текст, кнопки. onClick получает номер кнопки (-1 — закрыли).
     * Show a simple form: title, text, buttons. onClick gets the button index (-1 — closed).
     */
    public static boolean form(Player player, String title, String content, List<String> buttons, Consumer<Integer> onClick) {
        Object api = api();
        if (api == null) {
            return false;
        }
        try {
            ClassLoader loader = loader();
            Class<?> simpleForm = Class.forName("org.geysermc.cumulus.form.SimpleForm", true, loader);
            Class<?> builderType = Class.forName("org.geysermc.cumulus.form.SimpleForm$Builder", true, loader);
            Class<?> formBuilder = Class.forName("org.geysermc.cumulus.form.util.FormBuilder", true, loader);
            Class<?> response = Class.forName("org.geysermc.cumulus.response.SimpleFormResponse", true, loader);
            Object builder = simpleForm.getMethod("builder").invoke(null);
            formBuilder.getMethod("title", String.class).invoke(builder, title);
            builderType.getMethod("content", String.class).invoke(builder, content);
            for (String button : buttons) {
                builderType.getMethod("button", String.class).invoke(builder, button);
            }
            Method clicked = response.getMethod("clickedButtonId");
            Consumer<Object> valid = result -> {
                try {
                    onClick.accept((Integer) clicked.invoke(result));
                } catch (ReflectiveOperationException exception) {
                    onClick.accept(-1);
                }
            };
            formBuilder.getMethod("validResultHandler", Consumer.class).invoke(builder, valid);
            try {
                formBuilder.getMethod("closedOrInvalidResultHandler", Runnable.class).invoke(builder, (Runnable) () -> onClick.accept(-1));
            } catch (NoSuchMethodException ignored) {
                // старый Cumulus / older Cumulus
            }
            for (Method method : api.getClass().getMethods()) {
                if (method.getName().equals("sendForm") && method.getParameterCount() == 2 && method.getParameterTypes()[0] == UUID.class
                        && method.getParameterTypes()[1].isInstance(builder)) {
                    return (boolean) method.invoke(api, player.getUniqueId(), builder);
                }
            }
            Object form = formBuilder.getMethod("build").invoke(builder);
            for (Method method : api.getClass().getMethods()) {
                if (method.getName().equals("sendForm") && method.getParameterCount() == 2 && method.getParameterTypes()[0] == UUID.class
                        && method.getParameterTypes()[1].isInstance(form)) {
                    return (boolean) method.invoke(api, player.getUniqueId(), form);
                }
            }
        } catch (ReflectiveOperationException | LinkageError | RuntimeException exception) {
            return false;
        }
        return false;
    }

    /** Пустышки-разделители не нужны в форме. / Filler panes are not needed in a form. */
    static boolean filler(ItemStack item) {
        if (item == null || item.getType().isAir()) {
            return true;
        }
        String name = item.getType().name();
        if (!name.endsWith("STAINED_GLASS_PANE") && !name.equals("GLASS_PANE")) {
            return false;
        }
        ItemMeta meta = item.getItemMeta();
        return meta == null || !meta.hasDisplayName() || Text.strip(meta.getDisplayName()).isBlank();
    }

    static String label(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        String name = meta != null && meta.hasDisplayName() ? Text.strip(meta.getDisplayName()) : item.getType().name().toLowerCase().replace('_', ' ');
        if (meta != null && meta.hasLore() && meta.getLore() != null && !meta.getLore().isEmpty()) {
            String first = Text.strip(meta.getLore().get(0));
            if (!first.isBlank()) {
                name = name + "\n" + first;
            }
        }
        return name;
    }

    static List<String> labels(Inventory inventory) {
        List<String> labels = new ArrayList<>();
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            if (!filler(item)) {
                labels.add(label(item));
            }
        }
        return labels;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onOpen(InventoryOpenEvent event) {
        if (!this.enabled || !(event.getPlayer() instanceof Player player) || !(event.getInventory().getHolder() instanceof MenuHolder holder)
                || !bedrock(player.getUniqueId())) {
            return;
        }
        Inventory inventory = event.getInventory();
        List<Integer> slots = new ArrayList<>();
        List<String> buttons = new ArrayList<>();
        int max = Math.max(1, this.config.getInt("max-buttons", 54));
        for (int slot = 0; slot < inventory.getSize() && buttons.size() < max; slot++) {
            ItemStack item = inventory.getItem(slot);
            if (!filler(item)) {
                slots.add(slot);
                buttons.add(label(item));
            }
        }
        if (buttons.isEmpty()) {
            return;
        }
        String title = Text.strip(event.getView().getTitle());
        boolean sent = form(player, title, "", buttons, index -> {
            if (index == null || index < 0 || index >= slots.size()) {
                return;
            }
            int slot = slots.get(index);
            this.plugin.tasks().player(player, () -> {
                int before = this.shown.getOrDefault(player.getUniqueId(), 0);
                holder.click(this.plugin, player, slot, false, false);
                // Меню поменялось на месте (страница, переключатель) — показать форму заново.
                // The menu changed in place (a page, a toggle) — show the form again.
                this.plugin.tasks().playerLater(player, () -> {
                    if (this.shown.getOrDefault(player.getUniqueId(), 0) == before && !labels(inventory).equals(buttons)) {
                        player.openInventory(inventory);
                    }
                }, 3L);
            });
        });
        if (sent) {
            this.shown.merge(player.getUniqueId(), 1, Integer::sum);
            event.setCancelled(true);
        }
    }
}

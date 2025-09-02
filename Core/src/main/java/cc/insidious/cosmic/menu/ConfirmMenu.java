package cc.insidious.cosmic.menu;

import cc.insidious.cosmic.CosmicPlugin;
import com.cryptomorin.xseries.XMaterial;
import com.cryptomorin.xseries.XSound;
import com.samjakob.spigui.buttons.SGButton;
import com.samjakob.spigui.item.ItemBuilder;
import com.samjakob.spigui.menu.SGMenu;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;

import java.util.function.Consumer;

// NOTE: Not made by me dont yell at me scifi kys
public class ConfirmMenu {
    private final CosmicPlugin instance;
    private final Player player;
    private final Consumer<Player> onConfirm;
    private final Consumer<Player> onCancel;
    private boolean handled = false;

    public ConfirmMenu(CosmicPlugin instance, Player player, String title, Consumer<Player> onConfirm, Consumer<Player> onCancel) {
        this.instance = instance;
        this.player = player;
        this.onConfirm = onConfirm;
        this.onCancel = onCancel;

        instance.getServer().getScheduler().runTask(instance, () -> openMenu(title));
    }


    private void openMenu(String name) {
        SGMenu menu = instance.getSpiGUI().create("Confirmation Menu", 1);
        setupButtons(menu, name);
        registerCloseListener();
        player.playSound(player.getLocation(), XSound.ENTITY_BAT_TAKEOFF.get(), 1, 0.67F);
        player.openInventory(menu.getInventory());
    }

    private void setupButtons(SGMenu menu, String name) {
        SGButton confirm = createActionButton(XMaterial.LIME_STAINED_GLASS_PANE, "&a&l" + name, "&7Click to confirm", onConfirm);
        SGButton cancel = createActionButton(XMaterial.RED_STAINED_GLASS_PANE, "&c&lCANCEL", "&7Click to cancel", onCancel);
        SGButton filler = createFillerButton();

        for (int i = 0; i < 4; i++) menu.setButton(i, cancel);
        for (int i = 5; i < 9; i++) menu.setButton(i, confirm);
        menu.setButton(4, filler);
    }

    private SGButton createActionButton(XMaterial material, String name, String lore, Consumer<Player> action) {
        return new SGButton(new ItemBuilder(material.parseItem()).name(name).lore(lore).build())
                .withListener(e -> {
                    e.setCancelled(true);
                    Player clicker = (Player) e.getWhoClicked();
                    handled = true;
                    clicker.closeInventory();
                    action.accept(clicker);
                });
    }

    private SGButton createFillerButton() {
        return new SGButton(new ItemBuilder(XMaterial.GRAY_STAINED_GLASS_PANE.parseItem())
                .name("&7")
                .build());
    }

    private void registerCloseListener() {
        Listener listener = new Listener() {
            @EventHandler
            public void onClose(InventoryCloseEvent event) {
                if (event.getPlayer().equals(player)) {
                    Bukkit.getScheduler().runTaskLater(instance, () -> {
                        HandlerList.unregisterAll(this);
                        if (!handled) {
                            onCancel.accept(player);
                        }
                    }, 1L);
                }
            }
        };
        instance.getServer().getPluginManager().registerEvents(listener, instance);
    }
}

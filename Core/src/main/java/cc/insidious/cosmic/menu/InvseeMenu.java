package cc.insidious.cosmic.menu;

import cc.insidious.cosmic.CosmicPlugin;
import com.cryptomorin.xseries.XMaterial;
import com.samjakob.spigui.buttons.SGButton;
import com.samjakob.spigui.item.ItemBuilder;
import com.samjakob.spigui.menu.SGMenu;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Objects;

// "borrowed" from an older staffmode plugin I made so ignore most of ts fuck ass code
public class InvseeMenu {
    private final CosmicPlugin plugin;

    public InvseeMenu(CosmicPlugin plugin) {
        this.plugin = plugin;
    }

    public void openMenu(Player viewer, Player target) {
        SGMenu menu = plugin.getSpiGUI().create(target.getName() + "'s Inventory", 5);
        menu.setAutomaticPaginationEnabled(false);

        final ItemStack[] contents = target.getInventory().getContents();
        for (int slot = 0; slot < 36; slot++) {
            ItemStack item = contents[slot];
            if (Objects.nonNull(item)) {
                menu.setButton(slot, new SGButton(item));
            }
        }

        final ItemStack[] armor = target.getInventory().getArmorContents();
        for (int i = 0; i < armor.length && i < ARMOR_SLOTS.length; i++) {
            ItemStack item = armor[i];
            if (Objects.nonNull(item)) {
                menu.setButton(ARMOR_SLOTS[i], new SGButton(item));
            }
        }

        for (int fillerSlot : FILLER_SLOTS) {
            menu.setButton(fillerSlot, FILLER_BUTTON);
        }

        viewer.openInventory(menu.getInventory());
    }

    private final SGButton FILLER_BUTTON = new SGButton(
            new ItemBuilder(Objects.requireNonNull(XMaterial.GRAY_STAINED_GLASS_PANE.parseItem()))
                    .name("§7")
                    .build()
    );

    private final int[] ARMOR_SLOTS = {38, 39, 41, 42};

    private final int[] FILLER_SLOTS = {36, 37, 40, 43, 44};
}

package cc.insidious.cosmic.menu;

import cc.insidious.cosmic.CosmicPlugin;
import com.cryptomorin.xseries.XMaterial;
import com.samjakob.spigui.buttons.SGButton;
import com.samjakob.spigui.item.ItemBuilder;
import com.samjakob.spigui.menu.SGMenu;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Objects;

public class InvseeMenu {

    private final CosmicPlugin instance;
    private final int[] ARMOR_SLOTS = {38, 39, 41, 42};
    private final int[] FILLER_SLOTS = {36, 37, 40, 43, 44};

    public InvseeMenu(CosmicPlugin instance) {
        this.instance = instance;
    }

    public void openMenu(Player viewer, Player target) {
        SGMenu menu = instance.getSpiGUI().create(target.getName() + "'s Inventory", 5);
        menu.setAutomaticPaginationEnabled(false);

        this.fillInventory(menu, target);
        this.fillArmor(menu, target);

        for (int slot : FILLER_SLOTS) menu.setButton(slot, this.fillerButton);

        viewer.openInventory(menu.getInventory());
    }

    private void fillInventory(SGMenu menu, Player target) {
        ItemStack[] contents = target.getInventory().getContents();

        for (int slot = 0; slot < 36; slot++) {
            if(contents[slot] == null) continue;
            menu.setButton(slot, new SGButton(contents[slot]));
        }
    }

    private void fillArmor(SGMenu menu, Player target) {
        ItemStack[] armor = target.getInventory().getArmorContents();
        for (int i = 0; i < Math.min(armor.length, ARMOR_SLOTS.length); i++) {
            if(armor[i] == null) continue;
            menu.setButton(ARMOR_SLOTS[i], new SGButton(armor[i]));
        }
    }
    private final SGButton fillerButton = new SGButton(new ItemBuilder(XMaterial.GRAY_STAINED_GLASS_PANE.parseItem())
                .name("&7")
                .build());
}

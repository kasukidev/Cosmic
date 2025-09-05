package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.fethmusmioma.annotation.Command;

import cc.insidious.fethmusmioma.annotation.Parameter;
import com.cryptomorin.xseries.XMaterial;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Optional;

public class CommandItem {
    private final CosmicPlugin instance;

    public CommandItem(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "item", aliases = {"i"}, permission = "cosmic.item")
    public void executeItem(Player sender, @Parameter(name = "item") String itemName, @cc.insidious.fethmusmioma.annotation.Optional(value = "64") String amount) {
        Optional<XMaterial> item = XMaterial.matchXMaterial(itemName);

        if (!item.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_ITEM_FOUND.replace("%item_name%", itemName));
            return;
        }

        int amt = getAmount(sender, amount);

        if(amt < 0) return;

        ItemStack stack = item.get().parseItem();
        giveItems(sender, stack, amt);
        sender.getInventory().addItem(stack);
    }

    private int getAmount(Player sender, String number) {
        int amount = 64;
        try {
            amount = Integer.parseInt(number);
            amount-=1;
        } catch (NumberFormatException ignored) {
            CosmicUtil.sendError(sender, LangConfig.INVALID_AMOUNT_SPECIFIED);
            return -1;
        }
        return amount;
    }

    private void giveItems(Player player, ItemStack item, int amount) {
        int maxStackSize = item.getMaxStackSize();

        while (amount > 0) {
            int stackAmount = Math.min(amount, maxStackSize);
            ItemStack stack = item.clone();
            stack.setAmount(stackAmount);

            HashMap<Integer, ItemStack> leftoverSlots = player.getInventory().addItem(stack);
            if (!leftoverSlots.isEmpty()) {
                // Cancel cuz inventory full
                return;
            }

            amount -= maxStackSize;
        }
    }

}

package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class CommandMore {
    private final CosmicPlugin instance;

    public CommandMore(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "more", permission = "cosmic.more")
    public void executeMore(Player player){
        ItemStack currentItem = player.getItemInHand();
        if(currentItem == null || currentItem.getType().equals(Material.AIR)){
            CosmicUtil.sendError(player, "&cYou must hold a valid item!");
            return;
        }

        CosmicUtil.sendSuccess(player, "&aSetting your currently held item to 64x...");
        currentItem.setAmount(64);
    }
}

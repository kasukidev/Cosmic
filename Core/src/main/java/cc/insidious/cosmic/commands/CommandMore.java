package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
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
            CosmicUtil.sendError(player, LangConfig.MORE_INVALID_ITEM);
            return;
        }

        CosmicUtil.sendSuccess(player, LangConfig.MORE_SUCCESS);
        currentItem.setAmount(64);
    }
}

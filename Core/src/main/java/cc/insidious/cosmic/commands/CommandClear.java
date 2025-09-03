package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.menu.ConfirmMenu;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.entity.Player;

import java.util.Optional;

public class CommandClear {

    private final CosmicPlugin instance;

    public CommandClear(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "clear", permission = "cosmic.clear", aliases = {"ci", "clearinventory"})
    public void executeClear(Player sender, @cc.insidious.fethmusmioma.annotation.Optional("self") String target) {
        Optional<Player> playerOpt = CosmicUtil.getPlayerByName(target);

        if (!playerOpt.isPresent()) {
            CosmicUtil.sendError(
                    sender,
                    LangConfig.NO_PLAYER_FOUND.replace("%player_name%", target)
            );
            return;
        }

        Player player = playerOpt.get();
        boolean isSelf = sender.equals(player);

        if (isSelf && !player.hasPermission("cosmic.clear.others")) {
            CosmicUtil.sendError(player, LangConfig.NO_OTHER_CLEAR_PERM);
            return;
        }

        String confirmTitle = isSelf
                ? "CLEAR INVENTORY"
                : "CLEAR " + player.getName().toUpperCase() + "'S INVENTORY";

        String successMessage = isSelf
                ? LangConfig.CLEARING_INVENTORY
                : LangConfig.CLEARING_OTHER_INVENTORY.replace("%player_name%", player.getName());

        new ConfirmMenu(this.instance, sender, confirmTitle,
                onConfirm -> {
                    player.getInventory().clear();
                    CosmicUtil.sendSuccess(sender, successMessage.replace("%player_name%", player.getName()));

                    if (!isSelf) {
                        CosmicUtil.sendSuccess(
                                player,
                                LangConfig.YOUR_INVENTORY_CLEARED.replace("%staff_name%", sender.getName())
                        );
                    }
                },
                onCancel -> CosmicUtil.sendError(sender, LangConfig.CANCELLING_CLEAR)
        );
    }
}

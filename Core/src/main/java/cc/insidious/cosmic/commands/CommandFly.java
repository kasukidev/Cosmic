package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.entity.Player;

public class CommandFly {
    private final CosmicPlugin instance;

    public CommandFly(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "fly", permission = "cosmic.fly", aliases = {"flight", "flytoggle"})
    public void executeFly(Player player) {
        if (player.getAllowFlight()) {
            player.setAllowFlight(false);
            CosmicUtil.sendError(player, LangConfig.FLIGHT_DISABLED);
            return;
        }

        player.setAllowFlight(true);
        CosmicUtil.sendSuccess(player, LangConfig.FLIGHT_ENABLED);
    }
}

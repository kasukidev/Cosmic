package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.entity.Player;

public class CommandFly {
    private final CosmicPlugin instance;

    public CommandFly(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "fly", permission = "cosmic.fly", aliases = {"flight", "flytoggle"})
    public void executeFly(Player player){
        if(player.getAllowFlight()){
            player.setAllowFlight(false);
            player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &fYour flight has been &cdisabled&f!"));
            return;
        }

        player.setAllowFlight(true);
        player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &fYour flight has been &aenabled&f!"));
    }
}

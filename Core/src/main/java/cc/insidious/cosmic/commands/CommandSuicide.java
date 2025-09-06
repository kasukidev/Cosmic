package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.menu.ConfirmMenu;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.entity.Player;

public class CommandSuicide {
    private final CosmicPlugin instance;

    public CommandSuicide(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "suicide", permission = "cosmic.suicide")
    public void executeSuicide(Player player) {
        new ConfirmMenu(instance, player, "CONFIRM SUICIDE",
                plr -> {
                    plr.setHealth(0);
                    player.sendMessage(CC.chat(LangConfig.SUICIDE_COMMITTED));
                },
                plr -> {
                    player.sendMessage(CC.chat(LangConfig.SUICIDE_CANCELLED));
                });
    }
}

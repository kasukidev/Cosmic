package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.menu.InvseeMenu;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import org.bukkit.entity.Player;

import java.util.Optional;

public class CommandInvsee {
    private final CosmicPlugin instance;

    public CommandInvsee(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "invsee", permission = "cosmic.invsee", aliases = {"openinv"})
    public void executeInvsee(Player sender, @Parameter(name = "target") String name) {
        Optional<Player> playerOpt = CosmicUtil.getPlayerByName(name);

        if (!playerOpt.isPresent() || !playerOpt.get().isOnline()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PLAYER_FOUND.replace("%player_name%", name));
            return;
        }

        Player target = playerOpt.get();
        InvseeMenu invseeMenu = new InvseeMenu(this.instance);
        invseeMenu.openMenu(sender, target);
    }

}

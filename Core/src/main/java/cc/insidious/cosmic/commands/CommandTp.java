package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

import java.util.Optional;

public class CommandTp {
    private final CosmicPlugin instance;
    private final ITeleportHandler teleportHandler;

    public CommandTp(CosmicPlugin instance) {
        this.instance = instance;
        this.teleportHandler = instance.getCosmicAPI().get(ITeleportHandler.class);
    }

    @Command(label = "tp", aliases = {"teleport", "tpo"}, permission = "cosmic.tp")
    public void executeTeleport(Player sender, @Parameter(name = "player") String targetName) {
        Optional<Player> targetOpt = CosmicUtil.getPlayerByName(targetName);

        if (!targetOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PLAYER_FOUND.replace("%player_name%", targetName));
            return;
        }

        Player target = targetOpt.get();
        CosmicUtil.sendSuccess(sender, LangConfig.TP_PLAYER_SUCCESS.replace("%player_name%", target.getName()));
        this.teleportHandler.beginTeleportWarmup(sender, target.getLocation(), true);
    }

    @Command(label = "tphere", aliases = {"teleporthere", "tpohere"}, permission = "cosmic.tphere")
    public void executeTeleportHere(Player sender, @Parameter(name = "player") String targetName) {
        Optional<Player> targetOpt = CosmicUtil.getPlayerByName(targetName);

        if (!targetOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PLAYER_FOUND.replace("%player_name%", targetName));
            return;
        }

        Player target = targetOpt.get();
        CosmicUtil.sendSuccess(sender, LangConfig.TP_HERE_SUCCESS.replace("%player_name%", target.getName()));
        this.teleportHandler.beginTeleportWarmup(target, sender.getLocation(), true);
    }

    @Command(label = "tppos", permission = "cosmic.tppos")
    public void executeTeleportPos(Player sender, @Parameter(name = "x") double x, @Parameter(name = "y") double y, @Parameter(name = "z") double z) {
        World currentWorld = sender.getWorld();
        Location teleportLoc = new Location(currentWorld, x, y, z);
        CosmicUtil.sendSuccess(sender, LangConfig.TP_POS_SUCCESS.replace("%location%", LocationUtil.toString(teleportLoc)));
        this.teleportHandler.beginTeleportWarmup(sender, teleportLoc, true);
    }
}

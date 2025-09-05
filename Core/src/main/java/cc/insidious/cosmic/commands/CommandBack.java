package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.Optional;

public class CommandBack {
    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;
    private final ITeleportHandler teleportHandler;

    public CommandBack(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
        this.teleportHandler = instance.getCosmicAPI().get(ITeleportHandler.class);
    }

    @Command(label = "back", permission = "cosmic.back")
    public void executeBack(Player player){
        Optional<ProfileWrapper> wrapperOpt = profileHandler.getFromCache(player.getUniqueId());

        if(!wrapperOpt.isPresent()){
            CosmicUtil.sendError(player, LangConfig.NO_PROFILE_FOUND);
            return;
        }

        ProfileWrapper wrapper = wrapperOpt.get();

        if(!wrapper.getProfile().hasLastLocation()){
            // TODO: Make it so you cant /back into enemy territory, trials, dungeons, ruins, or end (once implemented)
            CosmicUtil.sendError(player, LangConfig.NO_PREVIOUS_LOCATION);
            return;
        }

        Location previousLocation = LocationUtil.toBukkit(wrapper.getLastLocation());
        this.teleportHandler.beginTeleportWarmup(player, previousLocation, false);
    }
}

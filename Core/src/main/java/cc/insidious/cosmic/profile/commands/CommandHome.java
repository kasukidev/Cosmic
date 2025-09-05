package cc.insidious.cosmic.profile.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.HomeWrapper;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.profile.menu.HomeMenu;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import cc.insidious.fethmusmioma.annotation.SubCommand;
import org.bukkit.entity.Player;

import java.util.Optional;

public class CommandHome {

    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;
    private final ITeleportHandler teleportHandler;

    public CommandHome(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
        this.teleportHandler = instance.getCosmicAPI().get(ITeleportHandler.class);
    }

    @Command(label = "home", aliases = {"homes"})
    public void executeHome(Player player, @cc.insidious.fethmusmioma.annotation.Optional("unspecified") String name) {
        getProfile(player).ifPresent(profile -> {
            Optional<HomeWrapper> homeOpt = profile.getHomeByName(name);
            if (homeOpt.isPresent()) {
                this.teleportHandler.beginTeleportWarmup(player, LocationUtil.toBukkit(homeOpt.get().getLocation()), false);
                return;
            }

            HomeMenu homeMenu = new HomeMenu(instance);
            homeMenu.openMenu(player, profile);
        });
    }

    @SubCommand(label = "set", parent = "home")
    public void executeSetHome(Player player, @Parameter(name = "name") String name) {

        getProfile(player).ifPresent(profile -> {
            boolean canProcess = profile.getHomeWrappers().size() <= MainConfig.MAX_HOMES;

            if(!canProcess){
                CosmicUtil.sendError(player, LangConfig.MAX_HOMES);
                return;
            }

            LocationOuterClass.Location loc = LocationUtil.fromBukkit(player.getLocation());

            HomeWrapper home = profile.getHomeByName(name)
                    .map(existing -> existing.setLocation(loc))
                    .orElseGet(() -> HomeWrapper.from(name, loc));

            profile = profile.addHome(home).setChanged(true);
            profileHandler.addToCache(profile);

            CosmicUtil.sendSuccess(player, LangConfig.HOME_SET);
        });
    }

    @SubCommand(label = "delete", parent = "home")
    public void executeDeleteHome(Player player, @Parameter(name = "name") String name) {
        getProfile(player).ifPresent(profile -> {
            Optional<HomeWrapper> homeOpt = profile.getHomeByName(name);
            if (!homeOpt.isPresent()) {
                CosmicUtil.sendError(player, LangConfig.NO_HOME_FOUND.replace("%name%", name));
                return;
            }

            profile = profile.removeHome(homeOpt.get()).setChanged(true);
            profileHandler.addToCache(profile);

            CosmicUtil.sendSuccess(player, LangConfig.HOME_DELETED);
        });
    }

    private Optional<ProfileWrapper> getProfile(Player player) {
        Optional<ProfileWrapper> profileOpt = profileHandler.getFromCache(player.getUniqueId());
        if (!profileOpt.isPresent()) {
            CosmicUtil.sendError(player, LangConfig.NO_PROFILE_FOUND);
        }
        return profileOpt;
    }
}

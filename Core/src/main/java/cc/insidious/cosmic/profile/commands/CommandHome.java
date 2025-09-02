package cc.insidious.cosmic.profile.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.home.IProfileHandler;
import cc.insidious.cosmic.api.home.wrapper.HomeWrapper;
import cc.insidious.cosmic.api.home.wrapper.ProfileWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.menu.HomeMenu;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import cc.insidious.fethmusmioma.annotation.SubCommand;
import com.cryptomorin.xseries.XSound;
import org.bukkit.entity.Player;

import java.util.Optional;

public class CommandHome {

    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;

    public CommandHome(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
    }


    @Command(label = "home", aliases = {"homes"})
    public void executeHome(Player player, @cc.insidious.fethmusmioma.annotation.Optional("unspecified") String name) {
        getProfile(player).ifPresent(profile -> {
            Optional<HomeWrapper> homeOpt = profile.getHomeByName(name);
            if (homeOpt.isPresent()) {
                instance.getWarmupManager().beginTeleportWarmup(player, LocationUtil.toBukkit(homeOpt.get().getLocation()));
                return;
            }

            HomeMenu homeMenu = new HomeMenu(instance);
            homeMenu.openMenu(player, profile);
        });
    }

    @SubCommand(label = "set", parent = "home")
    public void executeSetHome(Player player, @Parameter(name = "name") String name) {
        getProfile(player).ifPresent(profile -> {
            LocationOuterClass.Location loc = LocationUtil.fromBukkit(player.getLocation());

            HomeWrapper home = profile.getHomeByName(name)
                    .map(existing -> existing.setLocation(loc))
                    .orElseGet(() -> HomeWrapper.from(name, loc));

            profile = profile.addHome(home).setChanged(true);
            profileHandler.addToCache(profile);

            player.sendMessage(CC.chat(LangConfig.HOME_SET.replace("%prefix%", LangConfig.SERVER_PREFIX)));
            player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1f, 1f);
        });
    }

    @SubCommand(label = "delete", parent = "home")
    public void executeDeleteHome(Player player, @Parameter(name = "name") String name) {
        getProfile(player).ifPresent(profile -> {
            Optional<HomeWrapper> homeOpt = profile.getHomeByName(name);
            if (!homeOpt.isPresent()) {
                player.sendMessage(CC.chat(LangConfig.NO_HOME_FOUND.replace("%prefix%", LangConfig.SERVER_PREFIX).replace("%name%", name)));
                player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1f, 1f);
                return;
            }

            profile = profile.removeHome(homeOpt.get()).setChanged(true);
            profileHandler.addToCache(profile);
            player.sendMessage(CC.chat(LangConfig.HOME_DELETED.replace("%prefix%", LangConfig.SERVER_PREFIX)));
            player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
        });
    }

    private Optional<ProfileWrapper> getProfile(Player player) {
        Optional<ProfileWrapper> profileOpt = profileHandler.getFromCache(player.getUniqueId());
        if (!profileOpt.isPresent()) {
            player.sendMessage(CC.chat(LangConfig.NO_PROFILE_FOUND.replace("%prefix%", LangConfig.SERVER_PREFIX)));
            player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1f, 1f);
        }
        return profileOpt;
    }
}

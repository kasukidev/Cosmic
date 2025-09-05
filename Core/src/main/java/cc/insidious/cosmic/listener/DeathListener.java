package cc.insidious.cosmic.listener;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.Optional;

public class DeathListener implements Listener {
    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;

    public DeathListener(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event){
        Player player = event.getEntity();
        Optional<ProfileWrapper> wrapperOpt = profileHandler.getFromCache(player.getUniqueId());

        if(!wrapperOpt.isPresent()) return;
        ProfileWrapper wrapper = wrapperOpt.get();
        wrapper = wrapper
                .setLastLocation(LocationUtil.fromBukkit(player.getLocation()))
                .setChanged(true);
        profileHandler.addToCache(wrapper);
    }
}

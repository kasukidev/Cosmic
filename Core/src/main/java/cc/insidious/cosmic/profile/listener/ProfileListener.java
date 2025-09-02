package cc.insidious.cosmic.profile.listener;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.home.IProfileHandler;
import cc.insidious.cosmic.api.home.wrapper.ProfileWrapper;
import com.cryptomorin.xseries.XSound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.UUID;

public class ProfileListener implements Listener {

    private final IProfileHandler profileHandler;

    public ProfileListener(CosmicPlugin instance) {
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
    }

    @EventHandler
    public void onAsyncPlayerLogin(AsyncPlayerPreLoginEvent event) {
        UUID uuid = event.getUniqueId();

        if (this.profileHandler.getFromCache(uuid).isPresent()) {
            return;
        }

        this.profileHandler.getFromDatabase(
                uuid,
                optional -> {
                    if (optional.isPresent()) {
                        this.profileHandler.addToCache(optional.get());
                        return;
                    }

                    ProfileWrapper profileWrapper =
                            ProfileWrapper.from(uuid).setChanged(true);
                    this.profileHandler.addToCache(profileWrapper);
                });
    }
}
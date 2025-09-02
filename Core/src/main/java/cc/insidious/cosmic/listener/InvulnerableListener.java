package cc.insidious.cosmic.listener;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.Listener;


import java.util.Optional;

public class InvulnerableListener implements Listener {
    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;

    public InvulnerableListener(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onEntityDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) return;

        Player player = (Player) event.getEntity();
        Optional<ProfileWrapper> profileOpt = profileHandler.getFromCache(player.getUniqueId());

        if (!profileOpt.isPresent()) return;
        if (!profileOpt.get().getInvulnerable()) return;

        event.setCancelled(true);
        event.setDamage(0);
    }
}

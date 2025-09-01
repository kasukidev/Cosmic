package cc.insidious.cosmic.listener;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.MainConfig;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class FallListener implements Listener {
    private final CosmicPlugin instance;

    public FallListener(CosmicPlugin instance) {
        this.instance = instance;
    }

    @EventHandler
    public void onFallDamage(EntityDamageEvent event){
        if(!(event.getEntity() instanceof Player)) return;
        if(!event.getCause().equals(EntityDamageEvent.DamageCause.FALL)) return;
        if(!MainConfig.DISABLE_FALL_DAMAGE) return;

        event.setCancelled(true);
    }
}

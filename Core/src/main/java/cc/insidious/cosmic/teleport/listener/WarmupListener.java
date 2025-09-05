package cc.insidious.cosmic.teleport.listener;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.teleport.TeleportWarmupHandler;
import cc.insidious.cosmic.utilities.CC;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public class WarmupListener implements Listener {
    private CosmicPlugin instance;
    private ITeleportHandler teleportHandler;

    public WarmupListener(CosmicPlugin instance) {
        this.instance = instance;
        this.teleportHandler = instance.getCosmicAPI().get(ITeleportHandler.class);
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        if (!teleportHandler.getWarmupTasks().containsKey(player.getUniqueId())) return;

        if (hasMovedBlock(event)) {
            teleportHandler.cancelWarmup(player);
            player.sendMessage(CC.chat("&4&l(!) &4Pending teleport request cancelled due to movement."));
        }
    }

    @EventHandler
    public void onEntityDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        if (event.getCause() == EntityDamageEvent.DamageCause.SUFFOCATION) return;
        Player player = (Player) event.getEntity();

        if (!teleportHandler.getWarmupTasks().containsKey(player.getUniqueId())) return;

        teleportHandler.cancelWarmup(player);
        player.sendMessage(CC.chat("&4&l(!) &4Pending teleport request cancelled due to combat."));
    }

    private boolean hasMovedBlock(PlayerMoveEvent event) {
        return event.getFrom().getBlockX() != event.getTo().getBlockX()
                || event.getFrom().getBlockY() != event.getTo().getBlockY()
                || event.getFrom().getBlockZ() != event.getTo().getBlockZ();
    }
}

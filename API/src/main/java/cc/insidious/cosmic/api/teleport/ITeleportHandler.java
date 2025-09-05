package cc.insidious.cosmic.api.teleport;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.Map;
import java.util.UUID;

public interface ITeleportHandler {
    void beginTeleportWarmup(Player player, Location location, boolean instant);
    void cancelWarmup(Player player);
    Map<UUID, BukkitTask> getWarmupTasks();
}

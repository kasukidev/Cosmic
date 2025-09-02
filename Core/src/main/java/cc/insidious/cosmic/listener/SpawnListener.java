package cc.insidious.cosmic.listener;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.spawn.ISpawnHandler;
import cc.insidious.cosmic.api.spawn.wrapper.SpawnWrapper;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerRespawnEvent;

import java.util.Optional;

public class SpawnListener implements Listener {
    private final CosmicPlugin instance;

    private final ISpawnHandler spawnHandler;

    public SpawnListener(CosmicPlugin instance) {
        this.instance = instance;
        this.spawnHandler = instance.getCosmicAPI().get(ISpawnHandler.class);
    }

    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent event) {
        Player player = event.getPlayer();
        Optional<SpawnWrapper> spawnWrapperOpt = spawnHandler.getFromCache(MainConfig.SPAWN_WORLD_NAME.toLowerCase());

        if(!spawnWrapperOpt.isPresent()) return;
        if(Bukkit.getWorld(MainConfig.SPAWN_WORLD_NAME) == null) return;

        event.setRespawnLocation(LocationUtil.toBukkit(spawnWrapperOpt.get().getLocation()));
    }
}

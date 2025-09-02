package cc.insidious.cosmic.spawn.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.spawn.ISpawnHandler;
import cc.insidious.cosmic.api.spawn.wrapper.SpawnWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import cc.insidious.fethmusmioma.annotation.SubCommand;
import com.cryptomorin.xseries.XSound;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.util.Optional;

public class CommandSpawn {
    private final CosmicPlugin instance;
    private final ISpawnHandler spawnHandler;

    public CommandSpawn(CosmicPlugin instance) {
        this.instance = instance;
        this.spawnHandler = instance.getCosmicAPI().get(ISpawnHandler.class);
    }

    @Command(label = "spawn")
    public void executeSpawn(Player player) {
        World world = Bukkit.getWorld(MainConfig.SPAWN_WORLD_NAME);
        if (world == null) {
            sendError(player, LangConfig.SPAWN_WORLD_MISSING);
            return;
        }

        SpawnWrapper spawn = spawnHandler.getFromCache(MainConfig.SPAWN_WORLD_NAME.toLowerCase()).orElse(null);
        if (spawn == null) {
            sendError(player, LangConfig.SPAWN_NOT_SET);
            return;
        }

        instance.getWarmupManager().beginTeleportWarmup(player, LocationUtil.toBukkit(spawn.getLocation()));
    }

    @SubCommand(label = "set", parent = "spawn", permission = "cosmic.spawn.set")
    public void executeSetSpawn(Player player) {
        World world = player.getWorld();
        LocationOuterClass.Location protoLoc = LocationUtil.fromBukkit(player.getLocation());

        SpawnWrapper spawn = spawnHandler.getFromCache(world.getName())
                .map(s -> s.setLocation(protoLoc).setChanged(true))
                .orElseGet(() -> SpawnWrapper.from(world.getName(), protoLoc).setChanged(true));

        spawnHandler.addToCache(spawn);

        sendSuccess(player, LangConfig.SPAWN_SET.replace("%world_name%", world.getName()));
    }

    private void sendError(Player player, String message) {
        player.sendMessage(CC.chat(message.replace("%prefix%", LangConfig.SERVER_PREFIX)));
        player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
    }

    private void sendSuccess(Player player, String message) {
        player.sendMessage(CC.chat(message.replace("%prefix%", LangConfig.SERVER_PREFIX)));
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
    }

}

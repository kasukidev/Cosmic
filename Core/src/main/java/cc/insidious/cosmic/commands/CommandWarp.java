package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.api.warp.WarpOuterClass;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import cc.insidious.fethmusmioma.annotation.SubCommand;
import com.cryptomorin.xseries.XSound;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

import javax.swing.text.html.Option;
import java.util.Locale;
import java.util.Optional;

public class CommandWarp {
    private final CosmicPlugin instance;
    private final IWarpHandler warpHandler;

    public CommandWarp(CosmicPlugin instance) {
        this.instance = instance;
        this.warpHandler = instance.getCosmicAPI().get(IWarpHandler.class);
    }

    @Command(label = "warp")
    public void executeWarp(Player player, @Parameter(name = "name") String name){
        Optional<WarpWrapper> warpOpt = warpHandler.getFromCache(name.toLowerCase());
        if(!warpOpt.isPresent()){
            player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &cThere is no warp with that name!"));
            player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
            return;
        }

        WarpWrapper warp = warpOpt.get();
        player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &aTeleporting to " + warp.getID() + "!"));
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
        player.teleport(LocationUtil.toBukkit(warp.getLocation()), PlayerTeleportEvent.TeleportCause.PLUGIN);
    }

    @SubCommand(label = "delete", aliases = {"del", "remove"}, parent = "warp", permission = "warp.delete")
    public void executeDelete(Player player, @Parameter(name = "name") String name){
        Optional<WarpWrapper> warpOpt = warpHandler.getFromCache(name.toLowerCase());
        if(!warpOpt.isPresent()){
            player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &cThere is no warp with that name!"));
            player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
            return;
        }

        WarpWrapper warp = warpOpt.get();
        warpHandler.removeFromCache(warp.getID());
        warpHandler.removeFromDatabase(warp.getID());
        player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &aYou have successfully deleted the " + name.toLowerCase() + " warp!"));
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
    }

    @SubCommand(label = "create", aliases = {"new", "set"}, parent = "warp", permission = "warp.create")
    public void executeCreate(Player player, @Parameter(name = "name") String name){
        Optional<WarpWrapper> warpOpt = warpHandler.getFromCache(name.toLowerCase());
        if(warpOpt.isPresent()) {
            player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &cA warp under the name of " + name.toLowerCase() + " already exists!"));
            player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
            return;
        }

        LocationOuterClass.Location protoLoc = LocationUtil.fromBukkit(player.getLocation());
        WarpWrapper wrapper = WarpWrapper.from(name.toLowerCase(), protoLoc, true);
        warpHandler.addToCache(wrapper);
        player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &aSuccessfully a new warp named " + name.toLowerCase()));
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
    }

    @SubCommand(label = "setperm", aliases = {"setpermission"}, parent = "warp", permission = "warp.setperm")
    public void executeSetPerm(Player player, @Parameter(name = "name") String name, @Parameter(name = "permission") String permission) {
        Optional<WarpWrapper> warpOpt = warpHandler.getFromCache(name.toLowerCase());
        if(!warpOpt.isPresent()){
            player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &cThere is no warp with that name!"));
            player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
            return;
        }

        WarpWrapper wrapper = warpOpt.get()
                .setPermission(permission.toLowerCase())
                .setChanged(true);
        warpHandler.addToCache(wrapper);
        player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &aUpdated the permission of the " + name.toLowerCase() + " warp to " + permission.toLowerCase()));
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
    }
}

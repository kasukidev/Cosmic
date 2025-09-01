package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.api.warp.WarpOuterClass;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import cc.insidious.cosmic.warp.menu.WarpMenu;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import cc.insidious.fethmusmioma.annotation.SubCommand;
import com.cryptomorin.xseries.XSound;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

import java.util.Optional;

public class CommandWarp {
    private final CosmicPlugin instance;
    private final IWarpHandler warpHandler;

    public CommandWarp(CosmicPlugin instance) {
        this.instance = instance;
        this.warpHandler = instance.getCosmicAPI().get(IWarpHandler.class);
    }

    @Command(label = "warp", aliases = {"warps", "ewarp", "ewarps"})
    public void executeWarp(Player player, @cc.insidious.fethmusmioma.annotation.Optional(value = "n/a") String name){
        Optional<WarpWrapper> wrapperOpt = warpHandler.getFromCache(name);
        if(wrapperOpt.isPresent()){
            WarpWrapper warp = wrapperOpt.get();
            if(warp.getPermission() != null && !player.hasPermission(warp.getPermission())){
                sendError(player, "&cYou don't have permission to warp to " + warp.getID());
                return;
            }

            player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &aWarping to " + warp.getID() + "."));
            player.playSound(player.getLocation(), XSound.UI_BUTTON_CLICK.get(), 1F, 0.75F);
            player.teleport(LocationUtil.toBukkit(warp.getLocation()), PlayerTeleportEvent.TeleportCause.PLUGIN);
            return;
        }

        WarpMenu warpMenu = new WarpMenu(instance);
        warpMenu.openMenu(player);
    }

    @SubCommand(label = "delete", aliases = {"del", "remove"}, parent = "warp", permission = "cosmic.warp.delete")
    public void executeDelete(Player player, @Parameter(name = "name") String name){
        getWarpOrError(player, name).ifPresent(warp -> {
            warpHandler.removeFromCache(warp.getID());
            warpHandler.removeFromDatabase(warp.getID());
            sendSuccess(player, "&aYou have successfully deleted the " + name.toLowerCase() + " warp!");
        });
    }

    @SubCommand(label = "create", aliases = {"new", "set"}, parent = "warp", permission = "cosmic.warp.create")
    public void executeCreate(Player player, @Parameter(name = "name") String name){
        Optional<WarpWrapper> warp = warpHandler.getFromCache(name.toLowerCase());
        LocationOuterClass.Location protoLoc = LocationUtil.fromBukkit(player.getLocation());

        if (warp.isPresent()) {
            WarpWrapper currentWarp = warp.get();
            currentWarp = currentWarp
                    .setLocation(protoLoc)
                    .setChanged(true);
            warpHandler.addToCache(currentWarp);
            sendSuccess(player, "&aSuccessfully updated the location of the" + name.toLowerCase() + " warp");
            return;
        }

        WarpWrapper wrapper = WarpWrapper.from(name.toLowerCase(), protoLoc, true).setChanged(true);
        warpHandler.addToCache(wrapper);
        sendSuccess(player, "&aSuccessfully created a new warp named " + name.toLowerCase());
    }

    @SubCommand(label = "setperm", aliases = {"setpermission"}, parent = "warp", permission = "cosmic.warp.setperm")
    public void executeSetPerm(Player player, @Parameter(name = "name") String name, @Parameter(name = "permission") String permission) {
        getWarpOrError(player, name).ifPresent(warp -> {
            warp.setPermission(permission.toLowerCase()).setChanged(true);
            warpHandler.addToCache(warp);
            sendSuccess(player, "&aUpdated the permission of the " + name.toLowerCase() +
                    " warp to " + permission.toLowerCase());
        });
    }

    /* ------------------------------
     * Helper Methods
     * ------------------------------ */

    private Optional<WarpWrapper> getWarpOrError(Player player, String name) {
        Optional<WarpWrapper> warpOpt = warpHandler.getFromCache(name.toLowerCase());
        if (!warpOpt.isPresent()) {
            sendError(player, "&cThere is no warp with that name!");
        }
        return warpOpt;
    }

    private void sendError(Player player, String message) {
        player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " " + message));
        player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
    }

    private void sendSuccess(Player player, String message) {
        player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " " + message));
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
    }
}

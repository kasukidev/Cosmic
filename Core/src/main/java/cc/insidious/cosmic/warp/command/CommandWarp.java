package cc.insidious.cosmic.warp.command;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import cc.insidious.cosmic.warp.menu.WarpMenu;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import cc.insidious.fethmusmioma.annotation.SubCommand;
import com.cryptomorin.xseries.XSound;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.Optional;
import java.util.stream.Collectors;

public class CommandWarp {
    private final CosmicPlugin instance;
    private final IWarpHandler warpHandler;
    private final ITeleportHandler teleportHandler;

    public CommandWarp(CosmicPlugin instance) {
        this.instance = instance;
        this.warpHandler = instance.getCosmicAPI().get(IWarpHandler.class);
        this.teleportHandler = instance.getCosmicAPI().get(ITeleportHandler.class);
    }

    @Command(label = "warp", aliases = {"warps", "ewarp", "ewarps"})
    public void executeWarp(Player player, @cc.insidious.fethmusmioma.annotation.Optional(value = "n/a") String name) {
        Optional<WarpWrapper> wrapperOpt = warpHandler.getFromCache(name);

        if (!wrapperOpt.isPresent()) {
            new WarpMenu(instance).openMenu(player);
            return;
        }

        WarpWrapper warp = wrapperOpt.get();

        if (warp.hasPermission() && !player.hasPermission(warp.getPermission())) {
            CosmicUtil.sendError(player, LangConfig.NO_WARP_PERMISSION.replace("%warp%", warp.getID()));
            return;
        }

        if (!warp.getActive()) {
            CosmicUtil.sendError(player, LangConfig.WARP_DISABLED.replace("%warp%", warp.getID()));
            return;
        }

        player.sendMessage(CC.chat(LangConfig.WARP_TELEPORTING
                .replace("%prefix%", LangConfig.SERVER_PREFIX)
                .replace("%warp%", warp.getID()))
        );
        player.playSound(player.getLocation(), XSound.UI_BUTTON_CLICK.get(), 1F, 0.75F);
        this.teleportHandler.beginTeleportWarmup(player, LocationUtil.toBukkit(warp.getLocation()), false);
    }


    @SubCommand(label = "delete", aliases = {"del", "remove"}, parent = "warp", permission = "cosmic.warp.delete")
    public void executeDelete(Player player, @Parameter(name = "name") String name){
        getWarpOrError(player, name).ifPresent(warp -> {
            warpHandler.removeFromCache(warp.getID());
            warpHandler.removeFromDatabase(warp.getID());
            CosmicUtil.sendSuccess(player, LangConfig.WARP_DELETED.replace("%warp%", warp.getID()));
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
            CosmicUtil.sendSuccess(player, LangConfig.WARP_LOCATION_UPDATED.replace("%warp%", warp.get().getID()));
            return;
        }

        WarpWrapper wrapper = WarpWrapper.from(name.toLowerCase(), protoLoc, true).setChanged(true);
        warpHandler.addToCache(wrapper);
        CosmicUtil.sendSuccess(player, LangConfig.WARP_CREATED.replace("%warp%", wrapper.getID()));
    }

    @SubCommand(label = "setperm", aliases = {"setpermission"}, parent = "warp", permission = "cosmic.warp.setperm")
    public void executeSetPerm(Player player, @Parameter(name = "name") String name, @Parameter(name = "permission") String permission) {
        getWarpOrError(player, name).ifPresent(warp -> {
            warp = warp.setPermission(permission.toLowerCase()).setChanged(true);
            warpHandler.addToCache(warp);

            CosmicUtil.sendSuccess(player, LangConfig.WARP_PERMISSION_UPDATED
                    .replace("%warp%", warp.getID())
                    .replace("%perm%", permission.toLowerCase())
            );
        });
    }

    @SubCommand(label = "toggle", aliases = {"disable", "enable"}, parent = "warp", permission = "cosmic.warp.toggle")
    public void executeToggleWarp(Player player, @Parameter(name = "name") String name){
        getWarpOrError(player, name).ifPresent(warp -> {
            boolean newState = !warp.getActive();
            String stateStr = newState ? "&aenabled" : "&cdisabled";
            warp = warp.setActive(newState).setChanged(true);
            warpHandler.addToCache(warp);
            CosmicUtil.sendError(player, LangConfig.WARP_TOGGLE
                    .replace("%toggle_state%", stateStr)
                    .replace("%warp%", warp.getID())
            );
        });
    }

    @SubCommand(label = "list", parent = "warp", permission = "cosmic.warp.list")
    public void executeList(Player player) {
        Collection<WarpWrapper> warps = warpHandler.getAllFromCache();

        if (warps.isEmpty()) {
            CosmicUtil.sendError(player, LangConfig.NO_WARPS_AVAILABLE);
            return;
        }

        String formattedWarps = warps.stream()
                .map(warp -> (warp.getActive() ? "&a" : "&c") + warp.getID())
                .collect(Collectors.joining("&f, "));

        CosmicUtil.sendSuccess(player, LangConfig.WARP_LIST
                .replace("%warps%", formattedWarps));
    }

    private Optional<WarpWrapper> getWarpOrError(Player player, String name) {
        Optional<WarpWrapper> warpOpt = warpHandler.getFromCache(name.toLowerCase());
        if (!warpOpt.isPresent()) {
            CosmicUtil.sendError(player, LangConfig.WARP_NOT_FOUND.replace("%warp%", name.toLowerCase()));
        }
        return warpOpt;
    }
}

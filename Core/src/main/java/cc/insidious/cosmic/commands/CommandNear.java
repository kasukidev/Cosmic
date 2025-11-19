package cc.insidious.cosmic.commands;

import cc.insidious.armory.api.ArmoryAPI;
import cc.insidious.armory.api.perk.IPerkHandler;
import cc.insidious.armory.api.perk.data.PerkType;
import cc.insidious.armory.api.profile.IProfileHandler;
import cc.insidious.armory.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

import java.util.AbstractMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class CommandNear implements Listener {
    private final CosmicPlugin instance;
    private final IPerkHandler perkHandler;
    private final IProfileHandler profileHandler;

    public CommandNear(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = ArmoryAPI.getInstance().get(IProfileHandler.class);
        this.perkHandler = ArmoryAPI.getInstance().get(IPerkHandler.class);
    }

    @Command(label = "near", aliases = {"nearby"}, permission = "cosmic.near")
    public void executeNear(Player player) {
        Map<Player, Integer> nearbyPlayers = this.getNearbyPlayers(player, player.getLocation());
        if (nearbyPlayers.isEmpty()) {
            CosmicUtil.sendError(player, LangConfig.NO_PLAYERS_NEARBY);
            return;
        }

        String message = nearbyPlayers.entrySet().stream()
                .map(entry -> entry.getKey().getName() + " &B&l(&5" + entry.getValue() + "m&B&l)&f")
                .collect(Collectors.joining(", "));

        CosmicUtil.sendSuccess(player, LangConfig.PLAYERS_NEARBY.replace("%amount%", nearbyPlayers.size() + ""));
        player.sendMessage(CC.chat(message));
    }

    private Map<Player, Integer> getNearbyPlayers(Player sender, Location loc) {
        return Bukkit.getOnlinePlayers().stream()
                .filter(player -> player != sender && player.getWorld().equals(loc.getWorld()))
                .map(p -> {
                    double distanceSquared = p.getLocation().distanceSquared(loc);
                    return new AbstractMap.SimpleEntry<>(p, (int) Math.sqrt(distanceSquared));
                })
                .filter(entry -> entry.getValue() <= 200)
                .filter(entry -> this.shouldShow(entry.getKey()))
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    private boolean shouldShow(Player player){
        if(player.isOp()) return false;
        if(this.hasNearPerk(player)) return false;

        return true;
    }

    private boolean hasNearPerk(Player player){
        ProfileWrapper profileWrapper = this.profileHandler.getFromCache(player.getUniqueId()).orElse(null);
        if(profileWrapper == null) return false;

        return profileWrapper.hasPerkType(this.perkHandler, PerkType.NEAR_IMMUNITY);
    }
}

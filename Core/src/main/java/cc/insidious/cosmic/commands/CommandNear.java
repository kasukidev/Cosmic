package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.StringUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class CommandNear implements Listener {
    private final CosmicPlugin instance;

    public CommandNear(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "near", aliases = {"nearby"}, permission = "cosmic.near")
    public void executeNear(Player player){
        Map<Player, Integer> nearbyPlayers = getNearbyPlayers(player, player.getLocation());
        if(nearbyPlayers.isEmpty()){
            StringUtil.sendError(player, LangConfig.NO_PLAYERS_NEARBY);
            return;
        }

        String message = nearbyPlayers.entrySet().stream()
                .map(entry -> entry.getKey().getName() + " &B&l(&5" + entry.getValue() + "m&B&l)&f")
                .collect(Collectors.joining(", "));

        StringUtil.sendSuccess(player, LangConfig.PLAYERS_NEARBY.replace("%amount%", nearbyPlayers.size() + ""));
        player.sendMessage(CC.chat(message));
    }



    private Map<Player, Integer> getNearbyPlayers(Player player, Location loc) {
        return Bukkit.getOnlinePlayers().stream()
                .filter(p -> p != player && p.getWorld().equals(loc.getWorld()))
                .map(p -> {
                    double distanceSquared = p.getLocation().distanceSquared(loc);
                    return new AbstractMap.SimpleEntry<>(p, (int) Math.sqrt(distanceSquared));
                })
                .filter(entry -> entry.getValue() <= 200)
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }
}

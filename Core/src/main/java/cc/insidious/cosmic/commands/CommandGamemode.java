package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.SubCommand;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

import java.util.Optional;

public class CommandGamemode {
    private final CosmicPlugin instance;

    public CommandGamemode(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "gamemode", permission = "cosmic.gamemode")
    public void executeGamemode(Player player){
        player.sendMessage(CC.chat(LangConfig.GAMEMODE_USAGE.replace("%prefix%", LangConfig.SERVER_PREFIX)));
    }

    @SubCommand(label = "survival", parent = "gamemode", aliases = {"s", "0"}, permission = "cosmic.gamemode.survival")
    public void executeSurvival(Player player, @cc.insidious.fethmusmioma.annotation.Optional(value = "self") String target){
        setGamemode(player, target, GameMode.SURVIVAL);
    }


    @SubCommand(label = "creative", parent = "gamemode", aliases = {"c", "1"}, permission = "cosmic.gamemode.creative")
    public void executeCreative(Player player, @cc.insidious.fethmusmioma.annotation.Optional(value = "self") String target){
        setGamemode(player, target, GameMode.CREATIVE);
    }

    @SubCommand(label = "adventure", parent = "gamemode", aliases = {"a", "2"}, permission = "cosmic.gamemode.adventure")
    public void executeAdventure(Player player, @cc.insidious.fethmusmioma.annotation.Optional(value = "self") String target){
        setGamemode(player, target, GameMode.ADVENTURE);
    }

    @SubCommand(label = "spectator", parent = "gamemode", aliases = {"3", "sp"}, permission = "cosmic.gamemode.spectator")
    public void executeSpectator(Player player, @cc.insidious.fethmusmioma.annotation.Optional(value = "self") String target){
        setGamemode(player, target, GameMode.SPECTATOR);
    }


    private void setGamemode(Player sender, String name, GameMode gameMode){
        Optional<Player> playerOpt = CosmicUtil.getPlayerByName(name);

        if(!playerOpt.isPresent()){
            CosmicUtil.sendError(sender, LangConfig.NO_PLAYER_FOUND.replace("%player_name%", name));
            return;
        }

        Player player = playerOpt.get();
        player.setGameMode(gameMode);
        CosmicUtil.sendSuccess(player, LangConfig.GAMEMODE_UPDATED.replace("%gamemode%", gameMode.name()));

        if(sender != player) CosmicUtil.sendSuccess(sender, LangConfig.OTHER_GAMEMODE_UPDATED
                .replace("%gamemode%", gameMode.name())
                .replace("%player_name%", player.getName()));
    }

}

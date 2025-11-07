package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.chat.ChatUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import com.cryptomorin.xseries.XSound;
import com.google.common.collect.Lists;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class CommandBroadcast {
    private final CosmicPlugin instance;

    public CommandBroadcast(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "broadcast", permission = "cosmic.broadcast", aliases = {"alert"}, appendStrings = true)
    public void executeBroadcast(Player player, @Parameter(name = "message") String message) {
        List<String> broadcastMessage = CC.chat(Lists.newArrayList(
               "&8&m----------------------------------------",
                "",
                "&d&l↪ &b&lIntergalactic Broadcast &d&l↩",
                "&f" + message,
                "",
                "&8&m----------------------------------------"
        ), true);



        // tbh probably could just use Bukkit#Broadcast but i wanna add sounds and atp its likeeeeeeee
        Bukkit.getOnlinePlayers().forEach(plr -> {
            broadcastMessage.forEach(plr::sendMessage);
            plr.playSound(plr.getLocation(), XSound.ENTITY_BLAZE_HURT.get(), 1, 1);
        });
    }
}

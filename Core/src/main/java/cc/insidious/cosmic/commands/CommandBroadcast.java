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
                ChatUtil.generate("&8&m----------------------------------------"),
                "",
                ChatUtil.generate("&d&l↪ &b&lIntergalactic Broadcast &d&l↩"),
                ChatUtil.generate("&f" + message),
                "",
                ChatUtil.generate("&8&m----------------------------------------")
        ));

        Bukkit.getOnlinePlayers().forEach(plr -> {
            broadcastMessage.forEach(str -> plr.sendMessage(str));
            plr.playSound(plr.getLocation(), XSound.ENTITY_BLAZE_HURT.get(), 1, 1);
        });
    }
}

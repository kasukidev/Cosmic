package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.cooldown.Cooldown;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.entity.Player;

public class CommandFeed {
    private final CosmicPlugin instance;
    private final Cooldown cooldown;

    public CommandFeed(CosmicPlugin instance) {
        this.instance = instance;
        this.cooldown = new Cooldown();
    }

    @Command(label = "feed", permission = "cosmic.feed")
    public void executeFeed(Player player) {
        if (this.cooldown.isActive(player.getUniqueId()) && !player.hasPermission("cosmic.feed.bypass_cooldown")) {
            long timeLeft = (int) Math.ceil(cooldown.getRemaining(player.getUniqueId()) / 1000.0);
            player.sendMessage(CC.chat(LangConfig.COOLDOWN_ACTIVE
                    .replace("%time%", String.valueOf(timeLeft))
                    .replace("%prefix%", LangConfig.SERVER_PREFIX)
            ));
            return;
        }

        player.setFoodLevel(20);
        player.setSaturation(20);
        player.sendMessage(CC.chat(LangConfig.FEED_SUCCESS));
        cooldown.placeOnCooldown(player.getUniqueId(), MainConfig.FEED_COOLDOWN);
    }
}

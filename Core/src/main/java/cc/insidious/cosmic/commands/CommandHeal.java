package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.cooldown.Cooldown;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;

public class CommandHeal {
    private final CosmicPlugin instance;
    private final Cooldown cooldown;

    public CommandHeal(CosmicPlugin instance) {
        this.instance = instance;
        this.cooldown = new Cooldown();
    }

    @Command(label = "heal", permission = "cosmic.heal")
    public void executeHeal(Player player){
        if(this.cooldown.isActive(player.getUniqueId()) && !player.hasPermission("cosmic.heal.bypass_cooldown")){
            long timeLeft = (int) Math.ceil(cooldown.getRemaining(player.getUniqueId()) / 1000.0);
            player.sendMessage(CC.chat(LangConfig.COOLDOWN_ACTIVE
                    .replace("%time%", String.valueOf(timeLeft))
                    .replace("%prefix%", LangConfig.SERVER_PREFIX)
            ));
            return;
        }

        double maxHealth = player.getAttribute(Attribute.MAX_HEALTH).getValue();

        player.setHealth(maxHealth);
        player.setFireTicks(0);
        player.sendMessage(CC.chat(LangConfig.HEAL_SUCCESS));
        cooldown.placeOnCooldown(player.getUniqueId(), MainConfig.HEAL_COOLDOWN);
    }
}

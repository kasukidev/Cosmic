package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.cooldown.Cooldown;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.entity.Player;

public class CommandHeal {
    private final CosmicPlugin instance;
    private Cooldown cooldown;

    public CommandHeal(CosmicPlugin instance) {
        this.instance = instance;
        this.cooldown = new Cooldown();
    }

    @Command(label = "heal", permission = "cosmic.heal")
    public void executeHeal(Player player){
        if(this.cooldown.isActive(player.getUniqueId()) && !player.hasPermission("cosmic.heal.bypass_cooldown")){
            long timeLeft = (int) Math.ceil(cooldown.getRemaining(player.getUniqueId()) / 1000.0);
            player.sendMessage(CC.chat(LangConfig.SERVER_PREFIX + " &cYou are on cooldown! Try again in " +  timeLeft + "s"));
            return;
        }

        player.setHealth(player.getMaxHealth());
        player.sendMessage(CC.chat("&e&l/heal: &eYour health has been fully restored."));
        cooldown.placeOnCooldown(player.getUniqueId(), MainConfig.HEAL_COOLDOWN);
    }
}

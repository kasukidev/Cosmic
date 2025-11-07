package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.cooldown.Cooldown;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Optional;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.LightningStrike;
import org.bukkit.entity.Player;

import java.util.Set;
import java.util.UUID;

public class CommandSmite {

    private final CosmicPlugin instance;
    private final Cooldown cooldown;

    public CommandSmite(CosmicPlugin instance) {
        this.instance = instance;
        this.cooldown = new Cooldown();
    }

    @Command(label = "smite", aliases = {"lightning"}, permission = "cosmic.smite")
    public void executeSmite(Player sender, @Optional("self") String targetName) {
        UUID senderId = sender.getUniqueId();
        if (!this.checkCooldown(sender, senderId)) return;

        Player target = this.resolveTarget(sender, targetName);
        if (target == null) return;

        Block block = this.resolveTargetBlock(sender);
        if (block == null) return;

        cooldown.placeOnCooldown(senderId, MainConfig.SMITE_COOLDOWN);

        if (target.equals(sender)) {
            sender.getWorld().strikeLightning(block.getLocation());
            return;
        }

        this.smitePlayer(target);
        CosmicUtil.sendSuccess(sender, LangConfig.SMITE_SMITE_OTHER_PLAYER_SUCCESS.replace("%player_name%", target.getName()));
    }

    private boolean checkCooldown(Player sender, UUID senderId) {
        if (!cooldown.isActive(senderId) || sender.hasPermission("cosmic.smite.bypass_cooldown")) {
            return true;
        }

        long timeLeft = (long) Math.ceil(cooldown.getRemaining(senderId) / 1000.0);
        CosmicUtil.sendError(sender, LangConfig.COOLDOWN_ACTIVE.replace("%time%", String.valueOf(timeLeft)));
        return false;
    }

    private Player resolveTarget(Player sender, String targetName) {
        return CosmicUtil.getPlayerByName(targetName).orElseGet(() -> {
            CosmicUtil.sendError(sender, LangConfig.NO_PLAYER_FOUND.replace("%player_name%", targetName));
            return null;
        });
    }

    private Block resolveTargetBlock(Player sender) {
        Block block = sender.getTargetBlock((Set<Material>) null, 600);
        if (block == null || block.getType() == Material.AIR) return null;
        return block;
    }

    private void smitePlayer(Player player) {
        LightningStrike strike = player.getWorld().strikeLightningEffect(player.getLocation());
        player.damage(5, strike);
        player.sendMessage(CC.chat(LangConfig.YOU_WERE_SMITTEN
                .replace("%prefix%", LangConfig.SERVER_PREFIX)));
    }
}

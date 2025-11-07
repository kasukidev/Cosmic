package cc.insidious.cosmic.util;

import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.utilities.CC;
import com.cryptomorin.xseries.XSound;
import lombok.experimental.UtilityClass;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Optional;
import java.util.UUID;

@UtilityClass
public class CosmicUtil {

    public void sendError(Player player, String message) {
        player.sendMessage(CC.chat(message.replace("%prefix%", LangConfig.SERVER_PREFIX)));
        player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
    }

    public void sendSuccess(Player player, String message) {
        player.sendMessage(CC.chat(message.replace("%prefix%", LangConfig.SERVER_PREFIX)));
        player.playSound(player.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
    }

    public Optional<Player> getPlayerByUUID(UUID uuid) {
        Player player = Bukkit.getPlayer(uuid);
        return (player != null && player.isOnline()) ? Optional.of(player) : Optional.empty();
    }

    public Optional<Player> getPlayerByName(String name){
        return Optional.ofNullable(Bukkit.getPlayer(name));
    }
}

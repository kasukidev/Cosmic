package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import com.cryptomorin.xseries.XSound;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class CommandTpa {

    private final CosmicPlugin instance;

    public CommandTpa(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "tpa", permission = "cosmic.tpa", aliases = {"tpask"})
    public void executeTpa(Player sender, @Parameter(name = "player") String targetName) {
        Optional<Player> targetOpt = getOnlinePlayer(targetName);
        if (!targetOpt.isPresent()) return;

        Player target = targetOpt.get();
        if (target == sender) {
            CosmicUtil.sendError(sender, LangConfig.NO_TP_REQUESTS_TO_SELF);
            return;
        }

        Map<UUID, UUID> teleportRequests = instance.getTeleportRequests();

        if (hasPendingRequest(teleportRequests, sender, target)) {
            CosmicUtil.sendError(sender, LangConfig.TPA_REQUEST_ALREADY_PENDING
                    .replace("%player_name%", target.getName()));
            return;
        }

        teleportRequests.put(sender.getUniqueId(), target.getUniqueId());
        sendTpaReceivedMessage(sender, target);
        CosmicUtil.sendSuccess(sender, LangConfig.TPA_SENT
                .replace("%player_name%", target.getName()));
        target.playSound(target.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
    }

    @Command(label = "tpaccept", permission = "cosmic.tpa", aliases = {"tpyes", "tpayes"})
    public void executeTpAccept(Player sender, @cc.insidious.fethmusmioma.annotation.Optional("self") String targetName) {
        Map<UUID, UUID> teleportRequests = instance.getTeleportRequests();
        Optional<Player> targetOpt = targetName.equalsIgnoreCase(sender.getName())
                ? getLatestOnlineRequest(sender, teleportRequests)
                : getOnlinePlayer(targetName);

        if (!targetOpt.isPresent()) {
            String message = targetName.equalsIgnoreCase(sender.getName()) ? LangConfig.NO_PENDING_TP_REQUEST : LangConfig.NO_PLAYER_FOUND;
            CosmicUtil.sendError(sender, message.replace("player_name", targetName));
            return;
        }

        Player target = targetOpt.get();
        if (!hasPendingRequest(teleportRequests, target, sender)) {
            CosmicUtil.sendError(sender, LangConfig.NO_PENDING_TP_REQUEST);
            return;
        }

        acceptTeleport(sender, target, teleportRequests);
    }

    // ----------------- Helper Methods -----------------

    private Optional<Player> getOnlinePlayer(String name) {
        return CosmicUtil.getPlayerByName(name)
                .filter(Player::isOnline);
    }

    private boolean hasPendingRequest(Map<UUID, UUID> requests, Player sender, Player target) {
        return requests.containsKey(sender.getUniqueId()) &&
                requests.get(sender.getUniqueId()).equals(target.getUniqueId());
    }

    private void sendTpaReceivedMessage(Player sender, Player target) {
        LangConfig.TPA_RECEIVED.forEach(msg ->
                target.sendMessage(CC.chat(msg
                                .replace("%sender_name%", sender.getName())
                                .replace("%expire_time%", String.valueOf(MainConfig.TPA_EXPIRATION))))
        );
    }

    private Optional<Player> getLatestOnlineRequest(Player receiver, Map<UUID, UUID> requests) {
        return requests.entrySet().stream()
                .filter(entry -> entry.getValue().equals(receiver.getUniqueId()))
                .map(entry -> receiver.getServer().getPlayer(entry.getKey()))
                .filter(p -> p != null && p.isOnline())
                .reduce((first, second) -> second);
    }

    private void acceptTeleport(Player sender, Player target, Map<UUID, UUID> requests) {
        CosmicUtil.sendSuccess(sender, LangConfig.SENDER_TP_REQUEST_ACCEPTED);
        CosmicUtil.sendSuccess(
                target,
                LangConfig.RECEIVER_TP_REQUEST_ACCEPTED.replace("%player_name%", sender.getName())
        );

        instance.getWarmupManager().beginTeleportWarmup(target, sender.getLocation());
        requests.remove(target.getUniqueId());
    }
}

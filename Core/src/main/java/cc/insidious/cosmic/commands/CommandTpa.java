package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.tpa.TeleportRequest;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import com.cryptomorin.xseries.XSound;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class CommandTpa {

    private final CosmicPlugin instance;
    private final ITeleportHandler teleportHandler;

    public CommandTpa(CosmicPlugin instance) {
        this.instance = instance;
        this.teleportHandler = instance.getCosmicAPI().get(ITeleportHandler.class);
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

        Map<UUID, TeleportRequest> requests = instance.getTeleportRequests();
        if (requests.containsKey(target.getUniqueId())) {
            CosmicUtil.sendError(sender, LangConfig.TPA_REQUEST_ALREADY_PENDING.replace("%player_name%", target.getName()));
            return;
        }

        requests.put(target.getUniqueId(), new TeleportRequest(sender.getUniqueId(), target.getUniqueId(), false));
        sendRequestMessages(sender, target, false);
    }

    @Command(label = "tpahere", permission = "cosmic.tpahere", aliases = {"tpaskhere"})
    public void executeTpahere(Player sender, @Parameter(name = "player") String targetName) {
        Optional<Player> targetOpt = getOnlinePlayer(targetName);
        if (!targetOpt.isPresent()) return;

        Player target = targetOpt.get();

        if (target == sender) {
            CosmicUtil.sendError(sender, LangConfig.NO_TP_REQUESTS_TO_SELF);
            return;
        }

        Map<UUID, TeleportRequest> requests = instance.getTeleportRequests();
        if (requests.containsKey(target.getUniqueId())) {
            CosmicUtil.sendError(sender, LangConfig.TPA_REQUEST_ALREADY_PENDING.replace("%player_name%", target.getName()));
            return;
        }

        requests.put(target.getUniqueId(), new TeleportRequest(sender.getUniqueId(), target.getUniqueId(), true));
        sendRequestMessages(sender, target, true);
    }

    @Command(label = "tpaccept", permission = "cosmic.tpa", aliases = {"tpyes", "tpayes"})
    public void executeTpAccept(Player sender, @cc.insidious.fethmusmioma.annotation.Optional("self") String targetName) {
        Map<UUID, TeleportRequest> requests = instance.getTeleportRequests();
        TeleportRequest request = requests.get(sender.getUniqueId());

        if (request == null) {
            CosmicUtil.sendError(sender, LangConfig.NO_PENDING_TP_REQUEST);
            return;
        }

        Player requester = sender.getServer().getPlayer(request.getSender());
        if (requester == null || !requester.isOnline()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PLAYER_FOUND);
            requests.remove(sender.getUniqueId());
            return;
        }


        acceptTeleport(sender, requester, request);
    }

    // ----------------- Helper Methods -----------------

    private Optional<Player> getOnlinePlayer(String name) {
        return CosmicUtil.getPlayerByName(name).filter(Player::isOnline);
    }

    private void sendRequestMessages(Player sender, Player target, boolean here) {
        List<String> requestMessage = here ? LangConfig.TPAHERE_RECEIVED : LangConfig.TPA_RECEIVED;
        String senderMessage = here ? LangConfig.TPAHERE_SENT : LangConfig.TPA_SENT;

        requestMessage.forEach(msg ->
                target.sendMessage(CC.chat(msg
                        .replace("%sender_name%", sender.getName())
                        .replace("%expire_time%", String.valueOf(MainConfig.TPA_EXPIRATION))))
        );

        CosmicUtil.sendSuccess(sender, senderMessage.replace("%player_name%", target.getName()));

        target.playSound(target.getLocation(), XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get(), 1, 1);
    }


    private void acceptTeleport(Player receiver, Player requester, TeleportRequest request) {
        CosmicUtil.sendSuccess(receiver, LangConfig.SENDER_TP_REQUEST_ACCEPTED);
        CosmicUtil.sendSuccess(requester, LangConfig.RECEIVER_TP_REQUEST_ACCEPTED.replace("%player_name%", receiver.getName()));

        if (request.isHere()) {
            this.teleportHandler.beginTeleportWarmup(receiver, requester.getLocation(), false);
            return;
        }

        this.teleportHandler.beginTeleportWarmup(requester, receiver.getLocation(), false);
        instance.getTeleportRequests().remove(receiver.getUniqueId());
    }
}

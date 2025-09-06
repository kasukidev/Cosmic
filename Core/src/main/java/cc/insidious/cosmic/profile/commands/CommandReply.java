package cc.insidious.cosmic.profile.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Optional;
import java.util.UUID;

public class CommandReply {
    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;

    public CommandReply(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
    }

    @Command(label = "reply", aliases = {"r"}, permission = "cosmic.msg", appendStrings = true)
    public void executeReply(Player sender, @Parameter(name = "message") String message) {
        Optional<ProfileWrapper> senderProfileOpt = profileHandler.getFromCache(sender.getUniqueId());
        if (!senderProfileOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PROFILE_FOUND);
            return;
        }

        ProfileWrapper senderProfile = senderProfileOpt.get();

        if (!senderProfile.getProfile().hasLastPlayerMessagedUUID()) {
            CosmicUtil.sendError(sender, LangConfig.NOBODY_TO_REPLY_TO);
            return;
        }

        Optional<Player> targetOpt = getPlayerFromUUID(senderProfile.getLastMessagedUUID());
        if (!targetOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NOBODY_TO_REPLY_TO);
            return;
        }

        Player target = targetOpt.get();
        Optional<ProfileWrapper> targetProfileOpt = profileHandler.getFromCache(target.getUniqueId());
        if (!targetProfileOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PROFILE_FOUND);
            return;
        }

        ProfileWrapper targetProfile = targetProfileOpt.get();

        String socialSpyMessage = CC.chat(LangConfig.SOCIALSPY_MESSAGE_FORMAT
                .replace("%sender_name%", sender.getName())
                .replace("%receiver_name%", target.getName())
                .replace("%message%", message));

        sender.sendMessage(CC.chat(LangConfig.MESSAGE_SENT
                .replace("%player_name%", target.getName())
                .replace("%message%", message)));

        target.sendMessage(CC.chat(LangConfig.MESSAGE_RECEIVED
                .replace("%player_name%", sender.getName())
                .replace("%message%", message)));

        updateLastMessaged(senderProfile, target.getUniqueId());
        updateLastMessaged(targetProfile, sender.getUniqueId());
        sendSocialSpyMessage(socialSpyMessage);
    }

    private Optional<Player> getPlayerFromUUID(UUID uuid) {
        Player player = Bukkit.getPlayer(uuid);
        if (player == null || !player.isOnline()) {
            return Optional.empty();
        }
        return Optional.of(player);
    }

    private void updateLastMessaged(ProfileWrapper wrapper, UUID lastMessaged) {
        wrapper = wrapper.setLastMessagedUUID(lastMessaged).setChanged(true);
        profileHandler.addToCache(wrapper);
    }

    private void sendSocialSpyMessage(String message){
        profileHandler.getAllFromCache().forEach(wrapper -> {
            Player player = Bukkit.getPlayer(wrapper.getUniqueId());
            if(player == null){
                return;
            }

            if(!wrapper.getSocialSpy()){
                return;
            }

            player.sendMessage(CC.chat(message));
        });
    }
}

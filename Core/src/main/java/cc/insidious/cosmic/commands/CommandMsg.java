package cc.insidious.cosmic.commands;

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

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class CommandMsg {
    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;

    public CommandMsg(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
    }

    @Command(label = "msg", permission = "cosmic.msg", aliases = {"pm", "whisper", "message", "tell", "say"}, appendStrings = true)
    public void executeMsg(Player sender, @Parameter(name = "player") String targetName, @Parameter(name = "message") String message) {
        Optional<Player> targetOpt = CosmicUtil.getPlayerByName(targetName);
        if (!targetOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PLAYER_FOUND.replace("%player_name%", targetName));
            return;
        }

        Player target = targetOpt.get();
        Optional<ProfileWrapper> targetWrapperOpt = profileHandler.getFromCache(target.getUniqueId());
        Optional<ProfileWrapper> senderWrapperOpt = profileHandler.getFromCache(sender.getUniqueId());

        if (!targetWrapperOpt.isPresent() || !senderWrapperOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PROFILE_FOUND);
            return;
        }

        ProfileWrapper targetWrapper = targetWrapperOpt.get();
        ProfileWrapper senderWrapper = senderWrapperOpt.get();

        List<UUID> blockedIDs = targetWrapper.getBlockedUUIDs();
        if (blockedIDs.contains(sender.getUniqueId())) {
            CosmicUtil.sendError(sender, LangConfig.PLAYER_IS_BLOCKED);
            return;
        }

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

        sendSocialSpyMessage(socialSpyMessage);
        updateLastMessaged(senderWrapper, target.getUniqueId());
        updateLastMessaged(targetWrapper, sender.getUniqueId());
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

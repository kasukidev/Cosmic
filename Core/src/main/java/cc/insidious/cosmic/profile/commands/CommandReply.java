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

        UUID lastMessagedUUID = senderProfile.getLastMessagedUUID();
        Player target = CosmicUtil.getPlayerByUUID(lastMessagedUUID).orElse(null);
        if (target == null) {
            CosmicUtil.sendError(sender, LangConfig.NOBODY_TO_REPLY_TO);
            return;
        }

        Optional<ProfileWrapper> targetProfileOpt = profileHandler.getFromCache(target.getUniqueId());
        if (!targetProfileOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PROFILE_FOUND);
            return;
        }

        ProfileWrapper targetProfile = targetProfileOpt.get();
        this.sendPrivateMessage(sender, target, message);
        this.updateLastMessaged(senderProfile, target.getUniqueId());
        this.updateLastMessaged(targetProfile, sender.getUniqueId());
        this.notifySocialSpies(sender, target, message);
    }

    // Helper methods
    private void sendPrivateMessage(Player sender, Player target, String message) {
        sender.sendMessage(CC.chat(LangConfig.MESSAGE_SENT
                .replace("%player_name%", target.getName())
                .replace("%message%", message)));

        target.sendMessage(CC.chat(LangConfig.MESSAGE_RECEIVED
                .replace("%player_name%", sender.getName())
                .replace("%message%", message)));
    }

    private void notifySocialSpies(Player sender, Player target, String message) {
        String formatted = CC.chat(LangConfig.SOCIALSPY_MESSAGE_FORMAT
                .replace("%sender_name%", sender.getName())
                .replace("%receiver_name%", target.getName())
                .replace("%message%", message));

        this.sendToSocialSpies(formatted);
    }

    private void sendToSocialSpies(String message) {
        profileHandler.getAllFromCache().forEach(wrapper -> {
            if (!wrapper.getSocialSpy()) return;
            Player spy = Bukkit.getPlayer(wrapper.getUniqueId());
            if (spy != null) spy.sendMessage(CC.chat(message));
        });
    }

    private void updateLastMessaged(ProfileWrapper wrapper, UUID lastMessaged) {
        wrapper.setLastMessagedUUID(lastMessaged)
                .setChanged(true);
        profileHandler.addToCache(wrapper);
    }
}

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

        Optional<ProfileWrapper> senderProfileOpt = profileHandler.getFromCache(sender.getUniqueId());
        Optional<ProfileWrapper> targetProfileOpt = profileHandler.getFromCache(target.getUniqueId());

        if (!senderProfileOpt.isPresent() || !targetProfileOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PROFILE_FOUND);
            return;
        }

        ProfileWrapper senderProfile = senderProfileOpt.get();
        ProfileWrapper targetProfile = targetProfileOpt.get();

        if (targetProfile.getBlockedUUIDs().contains(sender.getUniqueId())) {
            CosmicUtil.sendError(sender, LangConfig.PLAYER_IS_BLOCKED);
            return;
        }

        this.sendPrivateMessage(sender, target, message);
        this.updateLastMessaged(senderProfile, target.getUniqueId());
        this.updateLastMessaged(targetProfile, sender.getUniqueId());
        this.notifySocialSpy(sender, target, message);
    }

    // Message helper methods
    private void sendPrivateMessage(Player sender, Player target, String message) {
        sender.sendMessage(CC.chat(LangConfig.MESSAGE_SENT
                .replace("%player_name%", target.getName())
                .replace("%message%", message)));

        target.sendMessage(CC.chat(LangConfig.MESSAGE_RECEIVED
                .replace("%player_name%", sender.getName())
                .replace("%message%", message)));
    }

    private void notifySocialSpy(Player sender, Player target, String message) {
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

    // Other helper

    private void updateLastMessaged(ProfileWrapper wrapper, UUID lastMessaged) {
        wrapper.setLastMessagedUUID(lastMessaged).setChanged(true);
        profileHandler.addToCache(wrapper);
    }
}

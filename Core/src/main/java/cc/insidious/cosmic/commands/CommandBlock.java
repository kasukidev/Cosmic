package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.Parameter;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiConsumer;

public class CommandBlock {
    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;

    public CommandBlock(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
    }

    @Command(label = "block", permission = "cosmic.msg", aliases = {"ignore"})
    public void executeBlock(Player sender, @Parameter(name = "target") String targetName) {
        this.handleBlockAction(sender, targetName, (wrapper, target) -> {
            List<UUID> blocked = wrapper.getBlockedUUIDs();
            if (blocked.contains(target.getUniqueId())) {
                CosmicUtil.sendError(sender, LangConfig.PLAYER_ALREADY_BLOCKED);
                return;
            }

            CosmicUtil.sendSuccess(sender, LangConfig.PLAYER_BLOCKED_SUCCESS.replace("%player_name%", target.getName()));
            wrapper = wrapper.addBlockUUID(target.getUniqueId()).setChanged(true);
            profileHandler.addToCache(wrapper.setChanged(true));
        });
    }

    @Command(label = "unblock", permission = "cosmic.msg", aliases = {"unignore"})
    public void executeUnblock(Player sender, @Parameter(name = "target") String targetName) {
        this.handleBlockAction(sender, targetName, (wrapper, target) -> {
            List<UUID> blocked = wrapper.getBlockedUUIDs();
            if (!blocked.contains(target.getUniqueId())) {
                CosmicUtil.sendError(sender, LangConfig.PLAYER_NOT_BLOCKED);
                return;
            }

            CosmicUtil.sendSuccess(sender, LangConfig.PLAYER_BLOCKED_REMOVED.replace("%player_name%", targetName));
            wrapper = wrapper.removeBlockedUUID(target.getUniqueId()).setChanged(true);
            profileHandler.addToCache(wrapper.setChanged(true));
        });
    }

    // Helper Methods
    private void handleBlockAction(Player sender, String targetName, BiConsumer<ProfileWrapper, Player> action) {
        Optional<Player> targetOpt = CosmicUtil.getPlayerByName(targetName);
        if (!targetOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PLAYER_FOUND.replace("%player_name%", targetName));
            return;
        }

        Optional<ProfileWrapper> wrapperOpt = profileHandler.getFromCache(sender.getUniqueId());
        if (!wrapperOpt.isPresent()) {
            CosmicUtil.sendError(sender, LangConfig.NO_PROFILE_FOUND);
            return;
        }

        action.accept(wrapperOpt.get(), targetOpt.get());
    }
}

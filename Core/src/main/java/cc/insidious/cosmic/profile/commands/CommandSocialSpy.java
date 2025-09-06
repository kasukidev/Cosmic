package cc.insidious.cosmic.profile.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.entity.Player;

import java.util.Optional;

public class CommandSocialSpy {
    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;

    public CommandSocialSpy(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
    }

    @Command(label = "socialspy", permission = "cosmic.socialspy")
    public void executeSocialSpy(Player sender){
        Optional<ProfileWrapper> profileOpt = profileHandler.getFromCache(sender.getUniqueId());

        if(!profileOpt.isPresent()){
            CosmicUtil.sendError(sender, LangConfig.NO_PROFILE_FOUND);
            return;
        }

        ProfileWrapper wrapper = profileOpt.get();
        boolean newState = !wrapper.getSocialSpy();
        String stateStr = newState ? "&aenabled" : "&cdisabled";

        wrapper = wrapper.setSocialSpy(newState).setChanged(true);
        profileHandler.addToCache(wrapper);
        CosmicUtil.sendSuccess(sender, LangConfig.SOCIALSPY_TOGGLE.replace("%toggle_state%", stateStr));
    }
}

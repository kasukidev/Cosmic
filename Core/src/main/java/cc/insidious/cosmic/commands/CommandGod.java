package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.StringUtil;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.fethmusmioma.annotation.Command;
import com.cryptomorin.xseries.XSound;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Optional;

public class CommandGod {

    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;

    public CommandGod(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
    }

    @Command(label = "god", permission = "cosmic.god")
    public void execute(Player player) {
        Optional<ProfileWrapper> optionalProfile = profileHandler.getFromCache(player.getUniqueId());

        if (optionalProfile.isEmpty()) {
            StringUtil.sendError(player, LangConfig.NO_PROFILE_FOUND);
            return;
        }

        ProfileWrapper profile = optionalProfile.get();
        boolean currentState = profile.getInvulnerable();
        boolean newState = !currentState;

        profile = profile.setInvulnerable(newState).setChanged(true);
        profileHandler.addToCache(profile);

        String stateStr = newState ? "&aenabled" : "&cdisabled";
        Sound sound = newState ? XSound.ENTITY_EXPERIENCE_ORB_PICKUP.get() : XSound.BLOCK_LAVA_POP.get();

        player.playSound(player.getLocation(), sound, 1, 1);
        StringUtil.sendSuccess(player, LangConfig.GOD_TOGGLE.replace("%toggle_state%", stateStr));
        player.setInvulnerable(newState);
    }
}

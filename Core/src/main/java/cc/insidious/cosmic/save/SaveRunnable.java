package cc.insidious.cosmic.save;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.profile.util.ProfileSaveUtil;
import cc.insidious.cosmic.warp.util.WarpSaveUtil;
import org.bukkit.scheduler.BukkitRunnable;

public class SaveRunnable extends BukkitRunnable {
    private final IWarpHandler warpHandler;
    private final IProfileHandler profileHandler;

    public SaveRunnable(CosmicPlugin instance){
        this.warpHandler = instance.getCosmicAPI().get(IWarpHandler.class);
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
        long delay = 20 * 60L;
        this.runTaskTimer(instance, delay, delay);
    }


    @Override
    public void run() {
        saveWarps();
        saveProfiles();
    }

    private void saveWarps(){
        if(this.warpHandler == null){
            return;
        }

        WarpSaveUtil.processWarpSaving(warpHandler);
    }

    private void saveProfiles(){
        if(this.profileHandler == null){
            return;
        }

        ProfileSaveUtil.processProfileSaving(profileHandler);
    }
}

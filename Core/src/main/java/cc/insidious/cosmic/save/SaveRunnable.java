package cc.insidious.cosmic.save;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.spawn.ISpawnHandler;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.profile.util.ProfileSaveUtil;
import cc.insidious.cosmic.spawn.util.SpawnSaveUtil;
import cc.insidious.cosmic.warp.util.WarpSaveUtil;
import org.bukkit.scheduler.BukkitRunnable;

public class SaveRunnable extends BukkitRunnable {
    private final IWarpHandler warpHandler;
    private final IProfileHandler profileHandler;
    private final ISpawnHandler spawnHandler;

    public SaveRunnable(CosmicPlugin instance){
        this.warpHandler = instance.getCosmicAPI().get(IWarpHandler.class);
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
        this.spawnHandler = instance.getCosmicAPI().get(ISpawnHandler.class);
        long delay = 20 * 60L;
        this.runTaskTimer(instance, delay, delay);
    }


    @Override
    public void run() {
        this.saveWarps();
        this.saveProfiles();
        this.saveSpawns();
    }

    private void saveWarps(){
        if(this.warpHandler == null){
            return;
        }

        WarpSaveUtil.processWarpSaving(warpHandler);
    }

    private void saveSpawns(){
        if(this.spawnHandler == null){
            return;
        }

        SpawnSaveUtil.processSpawnSaving(spawnHandler);
    }

    private void saveProfiles(){
        if(this.profileHandler == null){
            return;
        }

        ProfileSaveUtil.processProfileSaving(profileHandler);
    }
}

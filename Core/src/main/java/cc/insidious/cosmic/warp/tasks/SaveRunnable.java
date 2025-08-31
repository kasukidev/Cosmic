package cc.insidious.cosmic.warp.tasks;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.warp.util.WarpSaveUtil;
import org.bukkit.scheduler.BukkitRunnable;

public class SaveRunnable extends BukkitRunnable {
    private final IWarpHandler warpHandler;

    public SaveRunnable(CosmicPlugin instance){
        this.warpHandler = instance.getCosmicAPI().get(IWarpHandler.class);
        long delay = 20 * 60L;
        this.runTaskTimer(instance, delay, delay);
    }


    @Override
    public void run() {
        saveProfiles();
    }

    private void saveProfiles(){
        if(warpHandler == null){
            return;
        }

        WarpSaveUtil.processWarpSaving(warpHandler);
    }
}

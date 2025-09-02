package cc.insidious.cosmic.spawn.util;

import cc.insidious.cosmic.api.spawn.ISpawnHandler;
import cc.insidious.cosmic.api.spawn.wrapper.SpawnWrapper;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;
import lombok.experimental.UtilityClass;

import java.util.ArrayList;
import java.util.List;

@UtilityClass
public class SpawnSaveUtil {
    public final int BATCH_SIZE = 100;
    public void processWarpSaving(ISpawnHandler spawnHandler) {
        List<SpawnWrapper> spawnWrappers = new ArrayList<>(spawnHandler.getAllFromCache());
        spawnWrappers.removeIf(spawnWrapper -> !spawnWrapper.hasChanged());

        if (spawnWrappers.isEmpty()) {
            return;
        }

        int size = spawnWrappers.size();

        if (size <= BATCH_SIZE) {
            processBatch(spawnHandler, spawnWrappers);
            return;
        }

        for (int index = 0; index < size; index += BATCH_SIZE) {
            int end = Math.min(index + BATCH_SIZE, size);
            List<SpawnWrapper> batchList = spawnWrappers.subList(index, end);
            processBatch(spawnHandler, batchList);
        }
    }

    private void processBatch(ISpawnHandler spawnHandler, List<SpawnWrapper> spawnWrappers) {
        spawnHandler.saveAllToDatabase(spawnWrappers);
        spawnWrappers.forEach(profileWrapper -> {
            profileWrapper = profileWrapper.setChanged(false);
            spawnHandler.addToCache(profileWrapper);
        });
    }


}
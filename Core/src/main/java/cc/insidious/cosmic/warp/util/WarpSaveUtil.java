package cc.insidious.cosmic.warp.util;

import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;
import lombok.experimental.UtilityClass;

import java.util.ArrayList;
import java.util.List;

@UtilityClass
public class WarpSaveUtil {
    public final int BATCH_SIZE = 100;
    public void processWarpSaving(IWarpHandler warpHandler) {
        List<WarpWrapper> profileWrappers = new ArrayList<>(warpHandler.getAllFromCache());
        profileWrappers.removeIf(profileWrapper -> !profileWrapper.hasChanged());

        if (profileWrappers.isEmpty()) {
            return;
        }

        int size =  profileWrappers.size();

        if (size <= BATCH_SIZE) {
            processBatch(warpHandler, profileWrappers);
            return;
        }

        for (int index = 0; index < size; index += BATCH_SIZE) {
            int end = Math.min(index + BATCH_SIZE, size);
            List<WarpWrapper> batchList = profileWrappers.subList(index, end);
            processBatch(warpHandler, batchList);
        }
    }

    private void processBatch(IWarpHandler warpHandler, List<WarpWrapper> warpWrappers) {
        warpHandler.saveAllToDatabase(warpWrappers);
        warpWrappers.forEach(profileWrapper -> {
            profileWrapper = profileWrapper.setChanged(false);
            warpHandler.addToCache(profileWrapper);
        });
    }


}
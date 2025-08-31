package cc.insidious.cosmic.api.warp;

import cc.insidious.cosmic.api.data.ILoadable;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;

public interface IWarpHandler extends ILoadable {
    void addToCache(WarpWrapper warpWrapper);
    void removeFromCache(String id);
    Optional<WarpWrapper> getFromCache(String id);
    Collection<WarpWrapper> getAllFromCache();
    void saveToDatabase(WarpWrapper warpWrapper);
    void removeFromDatabase(String id);
    void saveAllToDatabase(Collection<WarpWrapper> warpWrappers);
    void removeAllFromDatabase(Collection<String> ids);
    void getFromDatabase(String id, Consumer<Optional<WarpWrapper>> consumer);
    void getAllFromDatabase(Consumer<Collection<WarpWrapper>> consumer);
}

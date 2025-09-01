package cc.insidious.cosmic.warp.cache;

import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class WarpCacheHandler {
    private final Map<String, WarpWrapper> cache = new ConcurrentHashMap<>();

    public void addToCache(WarpWrapper profileWrapper) {
        this.cache.put(profileWrapper.getID(), profileWrapper);
    }

    public void removeFromCache(String id) {
        this.cache.remove(id);
    }

    public Optional<WarpWrapper> getFromCache(String id) {
        return Optional.ofNullable(this.cache.get(id));
    }

    public Collection<WarpWrapper> getAllFromCache() {
        return this.cache.values();
    }
}

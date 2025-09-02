package cc.insidious.cosmic.spawn.cache;

import cc.insidious.cosmic.api.spawn.wrapper.SpawnWrapper;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class SpawnCacheHandler {
    private final Map<String, SpawnWrapper> cache = new ConcurrentHashMap<>();

    public void addToCache(SpawnWrapper spawnWrapper) {
        this.cache.put(spawnWrapper.getWorldName(), spawnWrapper);
    }

    public void removeFromCache(String worldName) {
        this.cache.remove(worldName);
    }

    public Optional<SpawnWrapper> getFromCache(String worldName) {
        return Optional.ofNullable(this.cache.get(worldName));
    }

    public Collection<SpawnWrapper> getAllFromCache() {
        return this.cache.values();
    }
}

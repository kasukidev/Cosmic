package cc.insidious.cosmic.api.spawn;

import cc.insidious.cosmic.api.data.ILoadable;
import cc.insidious.cosmic.api.spawn.wrapper.SpawnWrapper;

import java.util.Collection;
import java.util.Optional;
import java.util.function.Consumer;

public interface ISpawnHandler extends ILoadable {
    void addToCache(SpawnWrapper spawnWrapper);
    void removeFromCache(String worldName);
    Optional<SpawnWrapper> getFromCache(String worldName);
    Collection<SpawnWrapper> getAllFromCache();
    void saveToDatabase(SpawnWrapper spawnWrapper);
    void removeFromDatabase(String id);
    void saveAllToDatabase(Collection<SpawnWrapper> spawnWrappers);
    void removeAllFromDatabase(Collection<String> ids);
    void getFromDatabase(String id, Consumer<Optional<SpawnWrapper>> consumer);
    void getAllFromDatabase(Consumer<Collection<SpawnWrapper>> consumer);
}

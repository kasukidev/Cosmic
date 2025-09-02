package cc.insidious.cosmic.spawn;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.spawn.ISpawnHandler;
import cc.insidious.cosmic.api.spawn.SpawnOuterClass;
import cc.insidious.cosmic.api.spawn.repository.SQLiteSpawnRepository;
import cc.insidious.cosmic.api.spawn.wrapper.SpawnWrapper;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.api.warp.WarpOuterClass;
import cc.insidious.cosmic.api.warp.repository.SQLiteWarpRepository;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;
import cc.insidious.cosmic.spawn.cache.SpawnCacheHandler;
import cc.insidious.cosmic.spawn.util.SpawnSaveUtil;
import com.google.protobuf.InvalidProtocolBufferException;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class SQLiteSpawnHandler implements ISpawnHandler {
    private final SpawnCacheHandler spawnCacheHandler;
    private final SQLiteSpawnRepository sqLiteSpawnRepository;

    public SQLiteSpawnHandler(CosmicPlugin instance) {
        this.spawnCacheHandler = new SpawnCacheHandler();
        this.sqLiteSpawnRepository = new SQLiteSpawnRepository(instance);
    }

    @Override
    public void addToCache(SpawnWrapper warpWrapper) {
        this.spawnCacheHandler.addToCache(warpWrapper);
    }

    @Override
    public void removeFromCache(String worldName) {
        this.spawnCacheHandler.removeFromCache(worldName);
    }

    @Override
    public Optional<SpawnWrapper> getFromCache(String id) {
        return this.spawnCacheHandler.getFromCache(id);
    }

    @Override
    public Collection<SpawnWrapper> getAllFromCache() {
        return this.spawnCacheHandler.getAllFromCache();
    }

    @Override
    public void saveToDatabase(SpawnWrapper warpWrapper) {
        this.sqLiteSpawnRepository.saveToDatabase(warpWrapper.getWorldName(), warpWrapper.getSpawn().toByteArray());
    }

    @Override
    public void removeFromDatabase(String id) {
        this.sqLiteSpawnRepository.removeFromDatabase(id);
    }

    @Override
    public void saveAllToDatabase(Collection<SpawnWrapper> spawnWrappers) {
        Map<String, byte[]> map = new HashMap<>();
        for (SpawnWrapper warpWrapper : spawnWrappers) {
            map.put(warpWrapper.getWorldName(), warpWrapper.getSpawn().toByteArray());
        }

        this.sqLiteSpawnRepository.saveBatch(map);
    }

    @Override
    public void removeAllFromDatabase(Collection<String> worldNames) {
        this.sqLiteSpawnRepository.deleteBatch(worldNames);
    }

    private Optional<SpawnWrapper> processBytes(byte[] input) {
        try {
            SpawnOuterClass.Spawn warp = SpawnOuterClass.Spawn.parseFrom(input);
            return Optional.of(new SpawnWrapper(warp));
        } catch (InvalidProtocolBufferException exception) {
            exception.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public void getFromDatabase(String worldName, Consumer<Optional<SpawnWrapper>> consumer) {
        this.sqLiteSpawnRepository.getFromDatabase(
                worldName,
                optional -> {
                    if (!optional.isPresent()) {
                        consumer.accept(Optional.empty());
                        return;
                    }

                    consumer.accept(this.processBytes(optional.get()));
                });
    }

    @Override
    public void getAllFromDatabase(Consumer<Collection<SpawnWrapper>> consumer) {
        this.sqLiteSpawnRepository.getAllEntriesFromDatabase(
                list -> consumer.accept(
                        list.stream()
                                .map(this::processBytes)
                                .filter(Optional::isPresent)
                                .map(Optional::get)
                                .collect(Collectors.toList())));
    }

    @Override
    public void load() {
        this.getAllFromDatabase(list -> list.forEach(this::addToCache));
    }

    @Override
    public void unload() {
        SpawnSaveUtil.processWarpSaving(this);
    }
}

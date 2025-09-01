package cc.insidious.cosmic.warp;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.api.warp.WarpOuterClass;
import cc.insidious.cosmic.api.warp.repository.SQLiteWarpRepository;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;
import cc.insidious.cosmic.warp.cache.WarpCacheHandler;
import cc.insidious.cosmic.warp.util.WarpSaveUtil;
import com.google.protobuf.InvalidProtocolBufferException;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class SQLiteWarpHandler implements IWarpHandler {
    private final WarpCacheHandler warpCacheHandler;
    private final SQLiteWarpRepository sqLiteWarpRepository;

    public SQLiteWarpHandler(CosmicPlugin instance) {
        this.warpCacheHandler = new WarpCacheHandler();
        this.sqLiteWarpRepository = new SQLiteWarpRepository(instance);
    }

    @Override
    public void addToCache(WarpWrapper warpWrapper) {
        this.warpCacheHandler.addToCache(warpWrapper);
    }

    @Override
    public void removeFromCache(String id) {
        this.warpCacheHandler.removeFromCache(id);
    }

    @Override
    public Optional<WarpWrapper> getFromCache(String id) {
        return this.warpCacheHandler.getFromCache(id);
    }

    @Override
    public Collection<WarpWrapper> getAllFromCache() {
        return this.warpCacheHandler.getAllFromCache();
    }

    @Override
    public void saveToDatabase(WarpWrapper warpWrapper) {
        this.sqLiteWarpRepository.saveToDatabase(warpWrapper.getID(), warpWrapper.getWarp().toByteArray());
    }

    @Override
    public void removeFromDatabase(String id) {
        this.sqLiteWarpRepository.removeFromDatabase(id);
    }

    @Override
    public void saveAllToDatabase(Collection<WarpWrapper> warpWrappers) {
        Map<String, byte[]> map = new HashMap<>();
        for (WarpWrapper warpWrapper : warpWrappers) {
            map.put(warpWrapper.getID(), warpWrapper.getWarp().toByteArray());
        }

        this.sqLiteWarpRepository.saveBatch(map);
    }

    @Override
    public void removeAllFromDatabase(Collection<String> ids) {
        this.sqLiteWarpRepository.deleteBatch(ids);
    }

    private Optional<WarpWrapper> processBytes(byte[] input) {
        try {
            WarpOuterClass.Warp warp = WarpOuterClass.Warp.parseFrom(input);
            return Optional.of(new WarpWrapper(warp));
        } catch (InvalidProtocolBufferException exception) {
            exception.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public void getFromDatabase(String id, Consumer<Optional<WarpWrapper>> consumer) {
        this.sqLiteWarpRepository.getFromDatabase(
                id,
                optional -> {
                    if (!optional.isPresent()) {
                        consumer.accept(Optional.empty());
                        return;
                    }

                    consumer.accept(this.processBytes(optional.get()));
                });
    }

    @Override
    public void getAllFromDatabase(Consumer<Collection<WarpWrapper>> consumer) {
        this.sqLiteWarpRepository.getAllEntriesFromDatabase(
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
        WarpSaveUtil.processWarpSaving(this);
    }
}

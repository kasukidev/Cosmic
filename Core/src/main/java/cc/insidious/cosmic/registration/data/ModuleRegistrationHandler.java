package cc.insidious.cosmic.registration.data;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.CosmicAPI;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.registration.IRegistrationHandler;
import cc.insidious.cosmic.api.spawn.ISpawnHandler;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.profile.SQLiteProfileHandler;
import cc.insidious.cosmic.spawn.SQLiteSpawnHandler;
import cc.insidious.cosmic.teleport.TeleportWarmupHandler;
import cc.insidious.cosmic.utilities.pair.Pair;
import cc.insidious.cosmic.warp.SQLiteWarpHandler;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class ModuleRegistrationHandler implements IRegistrationHandler {

    private final CosmicPlugin instance;
    private final CosmicAPI cosmicAPI;

    @Override
    public void registerObjects() {
        Stream.of(
                        Pair.from(IWarpHandler.class, new SQLiteWarpHandler(this.instance)),
                        Pair.from(IProfileHandler.class, new SQLiteProfileHandler(this.instance)),
                        Pair.from(ISpawnHandler.class, new SQLiteSpawnHandler(this.instance)))
                .forEachOrdered(pair -> this.cosmicAPI.register(pair.getKey(), pair.getValue()));

        // Stuff that depends on profilehandler to register :P

        Stream.of(Pair.from(ITeleportHandler.class, new TeleportWarmupHandler(this.instance)))
                .forEachOrdered(pair -> this.cosmicAPI.register(pair.getKey(), pair.getValue()));
    }
}

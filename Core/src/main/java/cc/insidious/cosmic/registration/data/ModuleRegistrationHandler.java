package cc.insidious.cosmic.registration.data;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.CosmicAPI;
import cc.insidious.cosmic.api.registration.IRegistrationHandler;
import cc.insidious.cosmic.api.warp.IWarpHandler;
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
        Stream.of(Pair.from(IWarpHandler.class, new SQLiteWarpHandler(this.instance)))
                .forEachOrdered(pair -> this.cosmicAPI.register(pair.getKey(), pair.getValue()));
    }
}

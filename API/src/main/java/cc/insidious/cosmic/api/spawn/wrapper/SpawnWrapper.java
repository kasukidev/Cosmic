package cc.insidious.cosmic.api.spawn.wrapper;

import cc.insidious.cosmic.api.spawn.SpawnOuterClass;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor @Getter
public class SpawnWrapper {
    private final SpawnOuterClass.Spawn spawn;
    private boolean changed;

    public String getWorldName(){
        return this.spawn.getWorldName();
    }

    public LocationOuterClass.Location getLocation(){
        return this.spawn.getLocation();
    }

    public boolean hasChanged(){
        return this.changed;
    }

    public SpawnWrapper setLocation(LocationOuterClass.Location location){
        SpawnOuterClass.Spawn.Builder builder = this.spawn.toBuilder();
        builder.setLocation(location);
        return new SpawnWrapper(builder.build());
    }

    public SpawnWrapper setChanged(boolean changed){
        this.changed = changed;
        return this;
    }

    public static SpawnWrapper from(String worldName, LocationOuterClass.Location location){
        return new SpawnWrapper(SpawnOuterClass.Spawn.newBuilder()
                .setWorldName(worldName)
                .setLocation(location)
                .build());
    }
}

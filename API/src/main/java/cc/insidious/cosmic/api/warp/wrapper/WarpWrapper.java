package cc.insidious.cosmic.api.warp.wrapper;

import cc.insidious.cosmic.api.warp.WarpOuterClass;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor @Getter
public class WarpWrapper {
    private final WarpOuterClass.Warp warp;
    private boolean changed;

    public String getID(){
        return this.warp.getId();
    }

    public boolean getActive(){
        return this.warp.getActive();
    }

    public boolean hasPermission(){
        return this.warp.hasPermission();
    }

    public String getPermission(){
        return this.warp.getPermission();
    }

    public LocationOuterClass.Location getLocation(){
        return this.warp.getLocation();
    }

    public boolean hasChanged(){
        return this.changed;
    }

    public WarpWrapper setLocation(LocationOuterClass.Location location){
        WarpOuterClass.Warp.Builder builder = this.warp.toBuilder();
        builder.setLocation(location);
        return new WarpWrapper(builder.build());
    }

    public WarpWrapper setPermission(String permission){
        WarpOuterClass.Warp.Builder builder = this.warp.toBuilder();
        builder.setPermission(permission);
        return new WarpWrapper(builder.build());
    }

    public WarpWrapper setActive(boolean state){
        WarpOuterClass.Warp.Builder builder = this.warp.toBuilder();
        builder.setActive(state);
        return new WarpWrapper(builder.build());
    }

    public WarpWrapper setChanged(boolean changed){
        this.changed = changed;
        return this;
    }

    public static WarpWrapper from(String id, LocationOuterClass.Location location, boolean active){
        return new WarpWrapper(WarpOuterClass.Warp.newBuilder()
                .setId(id)
                .setActive(active)
                .setLocation(location)
                .build());
    }
}

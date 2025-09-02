package cc.insidious.cosmic.api.profile.wrapper;

import cc.insidious.cosmic.api.profile.HomeOuterClass;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor @Getter
public class HomeWrapper {
    private final HomeOuterClass.Home home;

    public String getHomeName() {
        return home.getHomeName();
    }

    public LocationOuterClass.Location getLocation() {
        return home.getLocation();
    }


    public HomeWrapper setLocation(LocationOuterClass.Location location) {
        HomeOuterClass.Home.Builder builder = this.home.toBuilder();
        builder.setLocation(location);
        return new HomeWrapper(builder.build());
    }

    public HomeWrapper setHomeName(String name) {
        HomeOuterClass.Home.Builder builder = this.home.toBuilder();
        builder.setHomeName(name);
        return new HomeWrapper(builder.build());
    }

    public static HomeWrapper from(String id, LocationOuterClass.Location location) {
        return new HomeWrapper(HomeOuterClass.Home.newBuilder()
                .setHomeName(id)
                .setLocation(location)
                .build());
    }
}

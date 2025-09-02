package cc.insidious.cosmic.api.home.wrapper;

import cc.insidious.cosmic.api.home.HomeOuterClass;
import cc.insidious.cosmic.api.profile.ProfileOuterClass;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor @Getter
public class ProfileWrapper {
    private final ProfileOuterClass.Profile profile;
    private boolean changed;

    public UUID getUniqueId() {
        try {
            return UUID.fromString(this.profile.getUniqueID());
        } catch (IllegalArgumentException exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public List<HomeWrapper> getHomeWrappers() {
        return profile.getHomeList()
                .stream()
                .map(HomeWrapper::new)
                .collect(Collectors.toList());
    }

    public Optional<HomeWrapper> getHomeByName(String name){
        return getHomeWrappers()
                .stream()
                .filter(home -> home.getHomeName().equalsIgnoreCase(name))
                .findAny();
    }

    public boolean hasChanged() {
        return this.changed;
    }

    public ProfileWrapper addHome(HomeWrapper wrapper){
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();
        builder.addHome(wrapper.getHome());
        return new ProfileWrapper(builder.build());
    }

    public ProfileWrapper removeHome(HomeWrapper wrapper){
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();

        builder.clearHome();
        profile.getHomeList().stream()
                .filter(home -> !home.equals(wrapper.getHome()))
                .forEach(builder::addHome);

        return new ProfileWrapper(builder.build());
    }

    public ProfileWrapper setChanged(boolean changed) {
        this.changed = changed;
        return this;
    }

    public static ProfileWrapper from(UUID uniqueId) {
        return new ProfileWrapper(ProfileOuterClass.Profile.newBuilder()
                .setUniqueID(uniqueId.toString())
                .build());
    }
}

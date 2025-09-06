package cc.insidious.cosmic.api.profile.wrapper;

import cc.insidious.cosmic.api.profile.ProfileOuterClass;
import cc.insidious.cosmic.utilities.location.LocationOuterClass;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Wrapper class for a ProfileOuterClass.Profile object.
 *
 * <p>Provides helper methods for managing homes, invulnerability status,
 * and tracking changes to the profile.
 */
@RequiredArgsConstructor
@Getter
public class ProfileWrapper {

    private final ProfileOuterClass.Profile profile;
    private boolean changed;

    /**
     * Returns the UUID of this profile.
     *
     * @return the UUID parsed from the profile, or null if invalid
     */
    public UUID getUniqueId() {
        try {
            return UUID.fromString(this.profile.getUniqueID());
        } catch (IllegalArgumentException exception) {
            exception.printStackTrace();
            return null;
        }
    }

    /**
     * Returns the UUID of the last player this profile messaged.
     *
     * @return the UUID parsed from the profile, or null if invalid
     */
    public UUID getLastMessagedUUID() {
        try {
            return UUID.fromString(this.profile.getLastPlayerMessagedUUID());
        } catch (IllegalArgumentException exception) {
            exception.printStackTrace();
            return null;
        }
    }

    /**
     * Returns a list of home wrappers for this profile.
     *
     * @return a list of {@link HomeWrapper} objects
     */
    public List<HomeWrapper> getHomeWrappers() {
        return profile.getHomeList()
                .stream()
                .map(HomeWrapper::new)
                .collect(Collectors.toList());
    }

    /**
     * Returns the list of blocked UUIDs associated with this profile.
     *
     * @return a list of {@link UUID} objects representing blocked players
     */
    public List<UUID> getBlockedUUIDs() {
        return profile.getBlockList()
                .stream()
                .map(UUID::fromString)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a home by its name, case-insensitive.
     *
     * @param name the name of the home
     * @return an {@link Optional} containing the home if found, otherwise empty
     */
    public Optional<HomeWrapper> getHomeByName(String name) {
        return getHomeWrappers()
                .stream()
                .filter(home -> home.getHomeName().equalsIgnoreCase(name))
                .findAny();
    }

    /**
     * Returns whether this profile is invulnerable.
     *
     * @return true if invulnerable, false otherwise
     */
    public boolean getInvulnerable() {
        return this.profile.getInvulnerable();
    }

    public boolean getSocialSpy() {
        return this.profile.getSocialSpy();
    }

    /**
     * Returns the last known location of this profile.
     *
     * @return the last {@link LocationOuterClass.Location} recorded
     */
    public LocationOuterClass.Location getLastLocation() {
        return this.profile.getLastLocation();
    }

    /**
     * Returns whether this profile has been changed.
     *
     * @return true if changed, false otherwise
     */
    public boolean hasChanged() {
        return this.changed;
    }

    /**
     * Adds a home to this profile.
     *
     * @param wrapper the {@link HomeWrapper} to add
     * @return a new {@link ProfileWrapper} with the home added
     */
    public ProfileWrapper addHome(HomeWrapper wrapper) {
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();
        builder.addHome(wrapper.getHome());
        return new ProfileWrapper(builder.build());
    }

    /**
     * Adds a blocked UUID to this profile.
     *
     * @param uuid the {@link UUID} of the player to block
     * @return a new {@link ProfileWrapper} with the UUID added to the block list
     */
    public ProfileWrapper addBlockUUID(UUID uuid) {
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();
        builder.addBlock(String.valueOf(uuid));
        return new ProfileWrapper(builder.build());
    }

    /**
     * Removes a home from this profile.
     *
     * <p>All other homes remain unchanged.
     *
     * @param wrapper the {@link HomeWrapper} to remove
     * @return a new {@link ProfileWrapper} with the home removed
     */
    public ProfileWrapper removeHome(HomeWrapper wrapper) {
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();

        builder.clearHome();
        profile.getHomeList().stream()
                .filter(home -> !home.equals(wrapper.getHome()))
                .forEach(builder::addHome);

        return new ProfileWrapper(builder.build());
    }

    /**
     * Removes a blocked UUID from this profile.
     *
     * @param uuid the {@link UUID} of the player to unblock
     * @return a new {@link ProfileWrapper} with the UUID removed from the block list
     */
    public ProfileWrapper removeBlockedUUID(UUID uuid) {
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();

        builder.clearBlock();
        profile.getBlockList().stream()
                .filter(blockedUUID -> !blockedUUID.equals(uuid.toString()))
                .forEach(builder::addBlock);

        return new ProfileWrapper(builder.build());
    }

    /**
     * Sets the invulnerability status of this profile.
     *
     * @param invulnerable true to make invulnerable, false otherwise
     * @return a new {@link ProfileWrapper} with the updated invulnerability
     */
    public ProfileWrapper setInvulnerable(boolean invulnerable) {
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();
        builder.setInvulnerable(invulnerable);
        return new ProfileWrapper(builder.build());
    }

    public ProfileWrapper setSocialSpy(boolean socialSpy) {
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();
        builder.setSocialSpy(socialSpy);
        return new ProfileWrapper(builder.build());
    }

    /**
     * Sets the last known location of this profile.
     *
     * @param location the {@link LocationOuterClass.Location} to set
     * @return a new {@link ProfileWrapper} with the updated location
     */
    public ProfileWrapper setLastLocation(LocationOuterClass.Location location) {
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();
        builder.setLastLocation(location);
        return new ProfileWrapper(builder.build());
    }

    /**
     * Sets the UUID of the last player this profile messaged.
     *
     * @param uuid the {@link UUID} of the player
     * @return a new {@link ProfileWrapper} with the updated last messaged UUID
     */
    public ProfileWrapper setLastMessagedUUID(UUID uuid) {
        ProfileOuterClass.Profile.Builder builder = this.profile.toBuilder();
        builder.setLastPlayerMessagedUUID(uuid.toString());
        return new ProfileWrapper(builder.build());
    }

    /**
     * Marks this profile as changed or unchanged.
     *
     * @param changed true to mark as changed, false otherwise
     * @return this {@link ProfileWrapper} instance for chaining
     */
    public ProfileWrapper setChanged(boolean changed) {
        this.changed = changed;
        return this;
    }

    /**
     * Creates a new {@link ProfileWrapper} from a UUID.
     *
     * @param uniqueId the UUID to use for the profile
     * @return a new {@link ProfileWrapper} instance
     */
    public static ProfileWrapper from(UUID uniqueId) {
        return new ProfileWrapper(ProfileOuterClass.Profile.newBuilder()
                .setUniqueID(uniqueId.toString())
                .build());
    }
}

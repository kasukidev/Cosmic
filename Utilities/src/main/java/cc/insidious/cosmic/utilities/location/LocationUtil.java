package cc.insidious.cosmic.utilities.location;

import lombok.experimental.UtilityClass;
import org.bukkit.Bukkit;
import org.bukkit.Location;

@UtilityClass
public class LocationUtil {

    public LocationOuterClass.Location fromBukkit(Location location) {
        return LocationOuterClass.Location.newBuilder()
                .setWorldId(location.getWorld().getName())
                .setX((float) location.getX())
                .setY((float) location.getY())
                .setZ((float) location.getZ())
                .setYaw(location.getYaw())
                .setPitch(location.getPitch())
                .build();
    }

    public Location toBukkit(LocationOuterClass.Location location) {
        return new Location(
                Bukkit.getWorld(location.getWorldId()),
                location.getX(),
                location.getY(),
                location.getZ(),
                location.getYaw(),
                location.getPitch()
                );


    }

    public String toString(Location location) {
        return location.getBlockX() + ", " + location.getBlockY() + ", " + location.getBlockZ() + ", " + location.getWorld().getName();
    }
}
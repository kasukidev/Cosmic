package cc.insidious.cosmic.config;

import cc.insidious.config.Config;
import cc.insidious.config.annotation.ConfigAnnotation;
import org.bukkit.plugin.java.JavaPlugin;

public class LangConfig extends Config {
    @ConfigAnnotation(path = "server.prefix")
    public static String SERVER_PREFIX = "&8[&b&lRavage&d&lPvP&8]";
    @ConfigAnnotation(path = "server.no_profile_found")
    public static String NO_PROFILE_FOUND = "%prefix% &cYou do not have a profile! Contact staff if this issue persist!";

    @ConfigAnnotation(path = "cooldown_active")
    public static String COOLDOWN_ACTIVE = "%prefix% &cYou are on cooldown! Try again in %time%s";

    @ConfigAnnotation(path = "heal_success")
    public static String HEAL_SUCCESS = "&e&l/heal: &eYour health has been fully restored.";

    @ConfigAnnotation(path = "feed_success")
    public static String FEED_SUCCESS = "&e&l/feed: &eYour hunger has been cleared.";

    @ConfigAnnotation(path = "flight.disabled")
    public static String FLIGHT_DISABLED = "%prefix% &fYour flight has been &cdisabled&f!";

    @ConfigAnnotation(path = "flight.enabled")
    public static String FLIGHT_ENABLED = "%prefix% &fYour flight has been &aenabled&f!";

    @ConfigAnnotation(path = "fix_success")
    public static String FIX_SUCCESS = "&e&l/fix: &eYour held item has been repaired.";

    @ConfigAnnotation(path = "fix_error")
    public static String FIX_ERROR = "%prefix% &cThis item cannot be repaired.";

    @ConfigAnnotation(path = "fix_all_success")
    public static String FIX_ALL_SUCCESS = "&e&l/fix all: &eAll items in your inventory have been repaired.";

    @ConfigAnnotation(path = "warps.god_toggle")
    public static String GOD_TOGGLE = "%prefix% &fYou have %toggle_state% &fgod mode.";

    @ConfigAnnotation(path = "warps.no_permission")
    public static String NO_WARP_PERMISSION = "%prefix% &cYou don't have permission to warp to %warp%";

    @ConfigAnnotation(path = "warps.disabled")
    public static String WARP_DISABLED = "%prefix% &cThe warp %warp% is temporarily disabled.";

    @ConfigAnnotation(path = "warps.teleporting")
    public static String WARP_TELEPORTING = "%prefix% &aWarping to %warp%.";

    @ConfigAnnotation(path = "warps.deleted")
    public static String WARP_DELETED = "%prefix% &aYou have successfully deleted the %warp% warp!";

    @ConfigAnnotation(path = "warps.location_update")
    public static String WARP_LOCATION_UPDATED = "%prefix% &aSuccessfully updated the location of the %warp% warp!";

    @ConfigAnnotation(path = "warps.created")
    public static String WARP_CREATED = "%prefix% &aSuccessfully created a new warp named %warp%.";

    @ConfigAnnotation(path = "warps.permission_updated")
    public static String WARP_PERMISSION_UPDATED = "%prefix% &aUpdated the permission of the %warp% warp to %perm%";

    @ConfigAnnotation(path = "warps.warp_toggle")
    public static String WARP_TOGGLE = "%prefix% &fYou have %toggle_state% &fthe use of the %warp% warp.";

    @ConfigAnnotation(path = "warps.warp_not_found")
    public static String WARP_NOT_FOUND = "%prefix% &cThere is no warp found with the name %warp%.";

    @ConfigAnnotation(path = "warps.warp_list")
    public static String WARP_LIST = "%prefix% &fAvailable warps: [%warps%&f]";

    @ConfigAnnotation(path = "warps.no_warps_available")
    public static String NO_WARPS_AVAILABLE = "%prefix% &cThere are currently no warps available!";

    @ConfigAnnotation(path = "homes.home_set")
    public static String HOME_SET = "%prefix% &aHome set to your current location.";

    @ConfigAnnotation(path = "homes.no_home_found")
    public static String NO_HOME_FOUND = "%prefix% &cThere is no profile with the name %name%.";

    @ConfigAnnotation(path = "homes.home_deleted")
    public static String HOME_DELETED = "%prefix% &aHome successfully removed.";

    @ConfigAnnotation(path = "homes.max_homes")
    public static String MAX_HOMES = "%prefix% &cYou have reached the maximum amount of homes!";

    @ConfigAnnotation(path = "spawn.spawn_set")
    public static String SPAWN_SET = "%prefix% &aYou have updated the spawn of %world_name% to your location!";

    @ConfigAnnotation(path = "spawn.spawn_world_missing")
    public static String SPAWN_WORLD_MISSING = "%prefix% &cThe default spawn world is missing! Contact staff if this issue persists.";

    @ConfigAnnotation(path = "spawn.spawn_not_set")
    public static String SPAWN_NOT_SET = "%prefix% &cThere is no spawn point currently set!";

    @ConfigAnnotation(path = "near.no_players_nearby")
    public static String NO_PLAYERS_NEARBY = "&e&l(!) &eThere is no one visible nearby...";

    @ConfigAnnotation(path = "near.players_nearby")
    public static String PLAYERS_NEARBY = "&b&l(!) &bThere are &5&l&n%amount%&b player(s) nearby:";



    public LangConfig(JavaPlugin plugin) {
        super(plugin, "lang");
    }
}

package cc.insidious.cosmic.config;

import cc.insidious.config.Config;
import cc.insidious.config.annotation.ConfigAnnotation;
import com.google.common.collect.Lists;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class LangConfig extends Config {
    @ConfigAnnotation(path = "server.prefix")
    public static String SERVER_PREFIX = "&8[&b&lRavage&d&lPvP&8]";

    @ConfigAnnotation(path = "server.no_profile_found")
    public static String NO_PROFILE_FOUND = "&C&l(!) &cNo profile was found! If this issue persists, please contact staff.";

    @ConfigAnnotation(path = "cooldown_active")
    public static String COOLDOWN_ACTIVE = "%prefix% &cYou are on cooldown! Try again in %time%s";

    @ConfigAnnotation(path = "nobody_to_reply_to")
    public static String NOBODY_TO_REPLY_TO = "%prefix% &cYou have nobody to reply to!";

    @ConfigAnnotation(path = "no_player_found")
    public static String NO_PLAYER_FOUND = "%prefix% &cNo player has been found named %player_name%";

    @ConfigAnnotation(path = "heal_success")
    public static String HEAL_SUCCESS = "&e&l/heal: &eYour health has been fully restored.";

    @ConfigAnnotation(path = "feed_success")
    public static String FEED_SUCCESS = "&e&l/feed: &eYour hunger has been cleared.";

    @ConfigAnnotation(path = "god_toggle")
    public static String GOD_TOGGLE = "%prefix% &fYou have %toggle_state% &fgod mode.";


    @ConfigAnnotation(path = "teleport.tp_success")
    public static String TP_PLAYER_SUCCESS = "%prefix% &aTeleporting to %player_name%...";

    @ConfigAnnotation(path = "teleport.tp_here_success")
    public static String TP_HERE_SUCCESS = "%prefix% &aTeleporting %player_name% to you...";

    @ConfigAnnotation(path = "teleport.tp_pos_success")
    public static String TP_POS_SUCCESS = "%prefix% &aTeleporting to %location%...";

    @ConfigAnnotation(path = "item.no_item_found")
    public static String NO_ITEM_FOUND = "%prefix% &cNo item found named %item_name%";

    @ConfigAnnotation(path = "item.invalid_amount_specified")
    public static String INVALID_AMOUNT_SPECIFIED = "%prefix% &cThe amount must be a real number!";

    @ConfigAnnotation(path = "msg.message_received")
    public static String MESSAGE_RECEIVED = "&e[&bFactions&e] &7[&e%player_name% &7-> &bme&7] &f%message%";

    @ConfigAnnotation(path = "msg.message_sent")
    public static String MESSAGE_SENT = "&e[&bFactions&e] &7[&bme &7-> &e%player_name%&7] &f%message%";

    @ConfigAnnotation(path = "block.player_not_blocked")
    public static String PLAYER_NOT_BLOCKED = "%prefix% &cThis player is not blocked!";

    @ConfigAnnotation(path = "block.block_added")
    public static String PLAYER_BLOCKED_SUCCESS = "%prefix% &aYou have successfully blocked %player_name%.";

    @ConfigAnnotation(path = "block.block_removed")
    public static String PLAYER_BLOCKED_REMOVED = "%prefix% &aYou have successfully unblocked %player_name%.";
    @ConfigAnnotation(path = "block.player_is_blocked")
    public static String PLAYER_IS_BLOCKED = "%prefix% &cYou may not message this player, as they have you blocked!";

    @ConfigAnnotation(path = "block.player_already_blocked")
    public static String PLAYER_ALREADY_BLOCKED = "%prefix% &cYou already have this player blocked! Type /unblock to unblock them.";

    @ConfigAnnotation(path = "flight.disabled")
    public static String FLIGHT_DISABLED = "%prefix% &fYour flight has been &cdisabled&f!";

    @ConfigAnnotation(path = "flight.enabled")
    public static String FLIGHT_ENABLED = "%prefix% &fYour flight has been &aenabled&f!";

    @ConfigAnnotation(path = "fix.fix_success")
    public static String FIX_SUCCESS = "&e&l/fix: &eYour held item has been repaired.";

    @ConfigAnnotation(path = "fix.fix_all_success")
    public static String FIX_ALL_SUCCESS = "&e&l/fix all: &eAll items in your inventory have been repaired.";

    @ConfigAnnotation(path = "fix.error")
    public static String FIX_ERROR = "%prefix% &cThis item cannot be repaired.";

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

    @ConfigAnnotation(path = "gamemode.gamemode_usage")
    public static String GAMEMODE_USAGE = "%prefix% &cUsage: /gamemode <survival:creative:adventure> [player]";

    @ConfigAnnotation(path = "gamemode.gamemode_updated")
    public static String GAMEMODE_UPDATED = "%prefix% &aYour gamemode has been updated to %gamemode%.";

    @ConfigAnnotation(path = "gamemode.other_gamemode_updated")
    public static String OTHER_GAMEMODE_UPDATED = "%prefix% &aYou have updated %player_name%'s gamemode to %gamemode%.";

    @ConfigAnnotation(path = "clear.cancelling_clear")
    public static String CANCELLING_CLEAR = "%prefix% &cCancelling pending inventory clear...";


    @ConfigAnnotation(path = "clear.inventory_cleared")
    public static String CLEARING_INVENTORY = "%prefix% &aClearing your inventory...";

    @ConfigAnnotation(path = "clear.clearing_other_inventory")
    public static String CLEARING_OTHER_INVENTORY = "%prefix% &aYou have cleared %player_name%'s inventory.";

    @ConfigAnnotation(path = "clear.your_inventory_cleared")
    public static String YOUR_INVENTORY_CLEARED = "%prefix% &aYour inventory has been cleared by %staff_name%.";

    @ConfigAnnotation(path = "clear.no_permission_for_other_inventory")
    public static String NO_OTHER_CLEAR_PERM = "%prefix% &cYou do not have permission to clear other players inventories!";

    @ConfigAnnotation(path = "tpa.tpa_request")
    public static List<String> TPA_RECEIVED = Lists.newArrayList(
            "&3&l[/TPA] %sender_name% &b&lhas requested to teleport to you.",
            "&bTo teleport, type &a/tpaccept %sender_name%",
            "&bTo deny this request, type &c/tpdeny",
            "&bThis request will timeout after &n%expire_time%&b seconds."
    );

    @ConfigAnnotation(path = "tpa.tpahere_request")
    public static List<String> TPAHERE_RECEIVED = Lists.newArrayList(
            "&3&l[/TPAHERE] %sender_name% &b&lhas requested for you to teleport to them.",
            "&bTo teleport, type &a/tpaccept %sender_name%",
            "&bTo deny this request, type &c/tpdeny",
            "&bThis request will timeout after &n%expire_time%&b seconds."
    );


    @ConfigAnnotation(path = "tpa.request_already_pending")
    public static String TPA_REQUEST_ALREADY_PENDING = "&c&l(!) &cYou already have a pending teleport request to %player_name%!";

    @ConfigAnnotation(path = "tpa.tpa_sent")
    public static String TPA_SENT = "%prefix% &aYou have sent a teleportation request to %player_name%!";

    @ConfigAnnotation(path = "tpa.tpahere_sent")
    public static String TPAHERE_SENT = "%prefix% &aYou have sent a tpahere request to %player_name%!";

    @ConfigAnnotation(path = "tpa.no_pending_request")
    public static String NO_PENDING_TP_REQUEST = "%prefix% &cYou do not have a pending request.";

    @ConfigAnnotation(path = "tpa.receiver_request_acceppted")
    public static String RECEIVER_TP_REQUEST_ACCEPTED = "%prefix% &a%player_name% has accepted your teleport request.";

    @ConfigAnnotation(path = "tpa.sender_request_accepted")
    public static String SENDER_TP_REQUEST_ACCEPTED = "%prefix% &aTeleport request accepted.";

    @ConfigAnnotation(path = "tpa.no_requests_to_self")
    public static String  NO_TP_REQUESTS_TO_SELF = "%prefix% &cYou may not send yourself teleport requests.";

    @ConfigAnnotation(path = "back.no_previous_location")
    public static String NO_PREVIOUS_LOCATION = "%prefix% &cNo previous death location has been found.";

    @ConfigAnnotation(path = "smite.smite_other_player_success")
    public static String SMITE_SMITE_OTHER_PLAYER_SUCCESS = "%prefix% &aYou have smitten %player_name%!";

    @ConfigAnnotation(path = "smite.you_were_smited")
    public static String YOU_WERE_SMITTEN = "%prefix% &6Thou hast been smitten!";

    @ConfigAnnotation(path = "suicide.cancelled")
    public static String SUICIDE_CANCELLED = "&c&l/suicide: &cYou have cancelled your suicide";

    @ConfigAnnotation(path = "suicide.committed")
    public static String SUICIDE_COMMITTED = "&e&l/suicide: &eYou have committed suicide!";

    @ConfigAnnotation(path = "socialspy.toggle")
    public static String SOCIALSPY_TOGGLE = "%prefix% &fYou have %toggle_state% &fsocial spy.";

    @ConfigAnnotation(path = "socialspy.message_format")
    public static String SOCIALSPY_MESSAGE_FORMAT = "&4&l[SOCIALSPY] &7[&e%sender_name% &7-> &b%receiver_name%&7] &f%message%";

    @ConfigAnnotation(path = "more.invalid_item")
    public static String MORE_INVALID_ITEM = "%prefix% &cYou must hold a valid item!";

    @ConfigAnnotation(path = "more.success")
    public static String MORE_SUCCESS = "%prefix% &aSetting your held item to 64x...";


    public LangConfig(JavaPlugin plugin) {
        super(plugin, "lang");
    }
}

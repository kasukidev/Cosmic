package cc.insidious.cosmic.config;

import cc.insidious.config.Config;
import cc.insidious.config.annotation.ConfigAnnotation;
import com.google.common.collect.Lists;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class MainConfig extends Config {
    @ConfigAnnotation(path = "spawn_world_name")
    public static String SPAWN_WORLD_NAME = "world";

    @ConfigAnnotation(path = "disable_fall_damage")
    public static boolean DISABLE_FALL_DAMAGE = true;

    @ConfigAnnotation(path = "feed_cooldown_ms")
    public static long FEED_COOLDOWN = 60000;

    @ConfigAnnotation(path = "heal_cooldown_ms")
    public static long HEAL_COOLDOWN = 60000;

    @ConfigAnnotation(path = "fix_all_cooldown_ms")
    public static long FIX_ALL_COOLDOWN = 60000;

    @ConfigAnnotation(path = "smite_cooldown_ms")
    public static long SMITE_COOLDOWN = 15000;

    @ConfigAnnotation(path = "max_homes")
    public static int MAX_HOMES = 10;

    @ConfigAnnotation(path = "tpa_expiration_s")
    public static int TPA_EXPIRATION = 120;

    @ConfigAnnotation(path = "item_default_amount")
    public static int ITEM_DEFAULT_AMOUNT = 63;


    @ConfigAnnotation(path = "aliases")
    public static List<String> ALIASES = Lists.newArrayList(
            "setwarp:warp set",
            "delwarp:warp delete",
            "delhome:home delete",
            "sethome:home set",
            "setspawn:spawn set",
            "fixall:fix all",
            "gms:gamemode 0",
            "gmc:gamemode 1",
            "gma:gamemode 2",
            "gmsp:gamemode 3"
    );

    public MainConfig(JavaPlugin plugin) {
        super(plugin, "config");
    }
}

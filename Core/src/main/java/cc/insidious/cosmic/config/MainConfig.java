package cc.insidious.cosmic.config;

import cc.insidious.config.Config;
import cc.insidious.config.annotation.ConfigAnnotation;
import org.bukkit.plugin.java.JavaPlugin;

public class MainConfig extends Config {
    @ConfigAnnotation(path = "disable_fall_damage")
    public static boolean DISABLE_FALL_DAMAGE = true;

    @ConfigAnnotation(path = "feed_cooldown_ms")
    public static long FEED_COOLDOWN = 60000;

    @ConfigAnnotation(path = "heal_cooldown_ms")
    public static long HEAL_COOLDOWN = 60000;

    public MainConfig(JavaPlugin plugin) {
        super(plugin, "config");
    }
}

package cc.insidious.cosmic.config;

import cc.insidious.config.Config;
import cc.insidious.config.annotation.ConfigAnnotation;
import org.bukkit.plugin.java.JavaPlugin;

public class LangConfig extends Config {
    @ConfigAnnotation(path = "server_prefix")
    public static String SERVER_PREFIX = "&8[&b&lRavage&d&lPvP&8]";

    public LangConfig(JavaPlugin plugin) {
        super(plugin, "lang");
    }
}

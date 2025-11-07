package cc.insidious.cosmic.listener;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.MainConfig;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.util.HashMap;
import java.util.Map;

// little alias thing in config bc i was lazy and didnt wanna have to recreate commands bc of sub cmds
public class AliasListener implements Listener {
    private final CosmicPlugin instance;
    private final Map<String, String> aliasMap = new HashMap<>();

    public AliasListener(CosmicPlugin instance) {
        this.instance = instance;
        this.setupAliasMap();
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        String msg = event.getMessage();
        if (!msg.startsWith("/")) return;

        String[] parts = msg.substring(1).split(" ", 2);
        String baseCmd = parts[0].toLowerCase();
        String args = parts.length > 1 ? parts[1] : "";

        if (aliasMap.containsKey(baseCmd)) {
            String newBase = aliasMap.get(baseCmd);
            String newCmd = "/" + newBase + (args.isEmpty() ? "" : " " + args);

            event.setMessage(newCmd);
        }
    }

    private void setupAliasMap(){
        MainConfig.ALIASES.forEach(entry -> {
            String[] split = entry.split(":", 2);
            if (split.length == 2) {
                aliasMap.put(split[0].toLowerCase(), split[1]);
            }
        });
    }
}

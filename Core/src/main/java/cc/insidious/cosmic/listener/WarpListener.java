package cc.insidious.cosmic.listener;

import cc.insidious.cosmic.CosmicPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class WarpListener implements Listener {
    private CosmicPlugin instance;

    public WarpListener(CosmicPlugin instance) {
        this.instance = instance;
    }
}

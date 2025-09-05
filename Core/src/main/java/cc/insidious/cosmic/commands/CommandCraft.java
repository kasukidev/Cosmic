package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.entity.Player;

// Niche command iykyk
public class CommandCraft {
    private final CosmicPlugin instance;

    public CommandCraft(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "craft", permission = "cosmic.craft")
    public void executeCraft(Player player) {
        player.openWorkbench(null, true);
    }
}

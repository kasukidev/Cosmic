package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.fethmusmioma.annotation.Command;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class CommandTrash {
    private final CosmicPlugin instance;

    public CommandTrash(CosmicPlugin instance) {
        this.instance = instance;
    }

    @Command(label = "trash", permission = "cosmic.trash", aliases = {"recycler", "bin"})
    public void executeTrash(Player player) {
        player.openInventory(Bukkit.createInventory(null, 27, "Ravage Bin"));
    }
}

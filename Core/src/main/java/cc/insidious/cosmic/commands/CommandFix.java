package cc.insidious.cosmic.commands;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.util.StringUtil;
import cc.insidious.cosmic.utilities.cooldown.Cooldown;
import cc.insidious.fethmusmioma.annotation.Command;
import cc.insidious.fethmusmioma.annotation.SubCommand;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class CommandFix {
    private final CosmicPlugin instance;
    private final Cooldown cooldown;

    public CommandFix(CosmicPlugin instance) {
        this.instance = instance;
        this.cooldown = new Cooldown();
    }

    @Command(label = "fix", permission = "cosmic.fix", aliases = {"repair"})
    public void executeFix(Player player) {
        ItemStack item = player.getInventory().getItemInMainHand();
        if (!repairItem(item)) return;

        StringUtil.sendSuccess(player, LangConfig.FIX_SUCCESS);
    }

    @SubCommand(label = "all", parent = "fix", permission = "cosmic.fix_all")
    public void executeFixAll(Player player) {
        if (cooldown.isActive(player.getUniqueId()) && !player.hasPermission("cosmic.fix_all.bypass_cooldown")) {
            long timeLeft = (long) Math.ceil(cooldown.getRemaining(player.getUniqueId()) / 1000.0);
            StringUtil.sendError(player, LangConfig.COOLDOWN_ACTIVE.replace("%time%", String.valueOf(timeLeft)));
            return;
        }

        Arrays.stream(player.getInventory().getContents()).forEach(this::repairItem);
        Arrays.stream(player.getInventory().getArmorContents()).forEach(this::repairItem);

        StringUtil.sendSuccess(player, LangConfig.FIX_ALL_SUCCESS);
        cooldown.placeOnCooldown(player.getUniqueId(), MainConfig.FIX_ALL_COOLDOWN);
    }

    /**
     * Repairs a single item if valid.
     *
     * @param item   ItemStack to repair
     * @return true if item was repaired, false if invalid
     */
    public boolean repairItem(ItemStack item) {
        if (item == null || item.getType() == Material.AIR) return false;

        ItemMeta meta = item.getItemMeta();
        if (meta instanceof Damageable damageable) {
            if (damageable.getDamage() == 0) return false;

            damageable.setDamage(0);
            item.setItemMeta(meta);
            return true;
        }

        return false;
    }
}

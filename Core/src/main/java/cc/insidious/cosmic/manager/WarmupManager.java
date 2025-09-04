package cc.insidious.cosmic.manager;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.exp.ExperienceUtil;
import com.cryptomorin.xseries.XPotion;
import com.cryptomorin.xseries.XSound;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitTask;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class WarmupManager implements Listener {

    private final CosmicPlugin instance;
    private final Map<UUID, BukkitTask> warmups = new ConcurrentHashMap<>();

    public WarmupManager(CosmicPlugin instance) {
        this.instance = instance;
        instance.getServer().getPluginManager().registerEvents(this, instance);
    }

    public void beginTeleportWarmup(Player player, Location targetLoc) {
        double warmupTime = getTeleportWarmupDelay(player);
        player.sendMessage(CC.chat("&e&l(!) &eYou will be teleported in &n" + warmupTime + "s&e... DON'T MOVE!"));
        player.sendMessage(CC.chat("&7Decrease this wait time by holding more vanilla XP."));

        startWarmup(player, warmupTime, p -> {
            player.removePotionEffect(XPotion.NAUSEA.getPotionEffectType());
            p.teleport(targetLoc, PlayerTeleportEvent.TeleportCause.COMMAND);
            p.playSound(p.getLocation(), XSound.ENTITY_BAT_TAKEOFF.get(), 1, 0.67f);
        });
    }

    private void startWarmup(Player player, double seconds, Consumer<Player> onComplete) {
        cancelWarmup(player);

        player.addPotionEffect(new PotionEffect(
                XPotion.NAUSEA.getPotionEffectType(),
                11 * 20,
                0,
                false,
                false
        ));

        BukkitTask task = instance.getServer().getScheduler().runTaskLater(instance, () -> {
            warmups.remove(player.getUniqueId());
            onComplete.accept(player);
        }, (long) (seconds * 20));

        warmups.put(player.getUniqueId(), task);
    }

    private void cancelWarmup(Player player) {
        BukkitTask task = warmups.remove(player.getUniqueId());
        if (task != null) {
            task.cancel();
            player.removePotionEffect(XPotion.NAUSEA.getPotionEffectType());
        }
    }

    private double getTeleportWarmupDelay(Player player) {
        double xp = ExperienceUtil.getTotalExperience(player);
        double delay = 7;
        if (xp <= 50_000) delay = delay - xp / 25_000.0;
        else if (xp <= 100_000) delay = delay - Math.max(2.0, xp / 25_000.0);
        else if (xp <= 500_000) delay = delay - Math.max(4.0, xp / 83_000.0 * 0.5);
        else delay = Math.max(0.5, delay - Math.max(6.0, xp / 75_000.0 * 0.5));

        return Math.round(delay * 1000.0) / 1000.0;
    }

    /* --------------------- Event Handlers --------------------- */

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        if (!warmups.containsKey(player.getUniqueId())) return;

        if (hasMovedBlock(event)) {
            cancelWarmup(player);
            player.sendMessage(CC.chat("&4&l(!) &4Pending teleport request cancelled due to movement."));
        }
    }

    @EventHandler
    public void onEntityDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        if (event.getCause() == EntityDamageEvent.DamageCause.SUFFOCATION) return;
        Player player = (Player) event.getEntity();

        if (!warmups.containsKey(player.getUniqueId())) return;

        cancelWarmup(player);
        player.sendMessage(CC.chat("&4&l(!) &4Pending teleport request cancelled due to combat."));
    }

    private boolean hasMovedBlock(PlayerMoveEvent event) {
        return event.getFrom().getBlockX() != event.getTo().getBlockX()
                || event.getFrom().getBlockY() != event.getTo().getBlockY()
                || event.getFrom().getBlockZ() != event.getTo().getBlockZ();
    }
}

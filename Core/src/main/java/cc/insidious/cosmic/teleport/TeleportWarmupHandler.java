package cc.insidious.cosmic.teleport;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.exp.ExperienceUtil;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import com.cryptomorin.xseries.XPotion;
import com.cryptomorin.xseries.XSound;
import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.scheduler.BukkitTask;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class TeleportWarmupHandler implements ITeleportHandler {

    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;

    @Getter
    public final Map<UUID, BukkitTask> warmupTasks = new ConcurrentHashMap<>();

    public TeleportWarmupHandler(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);

    }

    @Override
    public void beginTeleportWarmup(Player player, Location targetLoc, boolean force) {
        if(force){
            onFinish(player, targetLoc);
            return;
        }

        double warmupTime = getTeleportWarmupDelay(player);
        player.sendMessage(CC.chat("&e&l(!) &eYou will be teleported in &n" + warmupTime + "s&e... DON'T MOVE!"));
        player.sendMessage(CC.chat("&7Decrease this wait time by holding more vanilla XP."));

        startWarmup(player, warmupTime, p -> {
            onFinish(player, targetLoc);
        });
    }

    @Override
    public void cancelWarmup(Player player) {
        BukkitTask task = warmupTasks.remove(player.getUniqueId());
        if (task != null) {
            task.cancel();
            player.removePotionEffect(XPotion.NAUSEA.getPotionEffectType());
        }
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
            warmupTasks.remove(player.getUniqueId());
            onComplete.accept(player);
        }, (long) (seconds * 20));

        warmupTasks.put(player.getUniqueId(), task);
    }

    /* --------------------- Helper Methods --------------------- */

    private double getTeleportWarmupDelay(Player player) {
        double xp = ExperienceUtil.getTotalExperience(player);
        double delay = 7;
        if (xp <= 50_000) delay = delay - xp / 25_000.0;
        else if (xp <= 100_000) delay = delay - Math.max(2.0, xp / 25_000.0);
        else if (xp <= 500_000) delay = delay - Math.max(4.0, xp / 83_000.0 * 0.5);
        else delay = Math.max(0.5, delay - Math.max(6.0, xp / 75_000.0 * 0.5));

        return Math.round(delay * 1000.0) / 1000.0;
    }

    private void onFinish(Player player, Location targetLoc){
        player.removePotionEffect(XPotion.NAUSEA.getPotionEffectType());
        updateLastLocation(player);
        player.teleport(targetLoc, PlayerTeleportEvent.TeleportCause.COMMAND);
        player.playSound(player.getLocation(), XSound.ENTITY_BAT_TAKEOFF.get(), 1, 0.67f);
    }

    public void updateLastLocation(Player player){
        Optional<ProfileWrapper> wrapperOpt = profileHandler.getFromCache(player.getUniqueId());;

        if(!wrapperOpt.isPresent()){
            instance.getLogger().warning("Failed to get player profile inside of the WarmupManager");
            return;
        }

        ProfileWrapper wrapper = wrapperOpt.get();
        wrapper = wrapper
                .setLastLocation(LocationUtil.fromBukkit(player.getLocation()))
                .setChanged(true);
        profileHandler.addToCache(wrapper);
    }
}

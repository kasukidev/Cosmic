package cc.insidious.cosmic;

import cc.insidious.cosmic.api.CosmicAPI;
import cc.insidious.cosmic.api.profile.tpa.TeleportRequest;
import cc.insidious.cosmic.api.registration.IRegistrationHandler;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.manager.WarmupManager;
import cc.insidious.cosmic.registration.data.ConfigRegistrationHandler;
import cc.insidious.cosmic.registration.data.ModuleRegistrationHandler;
import cc.insidious.cosmic.registration.gameplay.CommandRegistrationHandler;
import cc.insidious.cosmic.registration.gameplay.ListenerRegistrationHandler;
import cc.insidious.cosmic.save.SaveRunnable;
import com.samjakob.spigui.SpiGUI;
import lombok.Getter;
import net.jodah.expiringmap.ExpiringMap;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

@Getter
public class CosmicPlugin extends JavaPlugin {

    private CosmicAPI cosmicAPI;
    private SpiGUI spiGUI;
    private WarmupManager warmupManager;

    // Key = receiver, Value = TeleportRequest
    public Map<UUID, TeleportRequest> teleportRequests = ExpiringMap.builder()
            .expiration(MainConfig.TPA_EXPIRATION, TimeUnit.SECONDS)
            .build();



    @Override
    public void onEnable() {
        new ConfigRegistrationHandler(this).registerObjects();
        this.cosmicAPI = new CosmicAPI();
        this.spiGUI = new SpiGUI(this);
        this.warmupManager = new WarmupManager(this);

        Stream.of(
                new ModuleRegistrationHandler(this, this.cosmicAPI),
                new CommandRegistrationHandler(this),
                new ListenerRegistrationHandler(this))
       .forEachOrdered(IRegistrationHandler::registerObjects);

        new SaveRunnable(this).run();
    }

    public void onDisable() {
        this.cosmicAPI.shutdown();
    }
}

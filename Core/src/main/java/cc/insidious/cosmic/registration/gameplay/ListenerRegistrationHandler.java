package cc.insidious.cosmic.registration.gameplay;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.registration.IRegistrationHandler;
import cc.insidious.cosmic.listener.AliasListener;
import cc.insidious.cosmic.listener.BackListener;
import cc.insidious.cosmic.listener.InvulnerableListener;
import cc.insidious.cosmic.listener.SpawnListener;
import cc.insidious.cosmic.profile.listener.ProfileListener;
import cc.insidious.cosmic.teleport.TeleportWarmupHandler;
import cc.insidious.cosmic.teleport.listener.WarmupListener;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginManager;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class ListenerRegistrationHandler implements IRegistrationHandler {

    private final CosmicPlugin instance;

    @Override
    public void registerObjects() {
        PluginManager manager = this.instance.getServer().getPluginManager();
        instance.setWarmupManager(new TeleportWarmupHandler(this.instance));
        Stream.of(new AliasListener(this.instance),
                        new ProfileListener(this.instance),
                        new SpawnListener(this.instance),
                        new InvulnerableListener(this.instance),
                        new BackListener(this.instance),
                        new WarmupListener(this.instance))
                .filter(Listener.class::isInstance)
                .map(Listener.class::cast)
                .forEach(listener -> manager.registerEvents(listener, this.instance));
    }
}

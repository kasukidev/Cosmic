package cc.insidious.cosmic.registration.data;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.registration.IRegistrationHandler;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.config.MainConfig;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ConfigRegistrationHandler implements IRegistrationHandler {

    private final CosmicPlugin instance;
    private LangConfig langConfig;
    private MainConfig mainConfig;

    @Override
    public void registerObjects() {
        this.mainConfig = new MainConfig(this.instance);
        this.langConfig = new LangConfig(this.instance);
    }
}

package cc.insidious.cosmic.api.profile.repository;

import cc.insidious.cosmic.api.constant.CosmicConstant;
import cc.insidious.cosmic.api.database.sqlite.AbstractSQLiteRepository;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

public class SQLiteProfileRepository extends AbstractSQLiteRepository<UUID> {

    public SQLiteProfileRepository(JavaPlugin instance) {
        super(instance, CosmicConstant.SQLITE_PROFILE_DATABASE, CosmicConstant.PROFILE_TABLE_NAME);
    }

    @Override
    public void close() throws Exception {

    }
}
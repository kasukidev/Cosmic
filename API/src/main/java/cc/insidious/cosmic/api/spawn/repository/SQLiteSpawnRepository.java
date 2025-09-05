package cc.insidious.cosmic.api.spawn.repository;

import cc.insidious.cosmic.api.constant.CosmicConstant;
import cc.insidious.cosmic.api.database.sqlite.AbstractSQLiteRepository;
import org.bukkit.plugin.java.JavaPlugin;


public class SQLiteSpawnRepository extends AbstractSQLiteRepository<String> {
    public SQLiteSpawnRepository(JavaPlugin instance) {
        super(instance, CosmicConstant.SQLITE_SERVER_DATABASE, CosmicConstant.SPAWN_TABLE_NAME);
    }

    @Override
    public void close() throws Exception {

    }
}

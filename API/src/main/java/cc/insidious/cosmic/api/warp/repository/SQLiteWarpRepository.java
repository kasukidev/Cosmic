package cc.insidious.cosmic.api.warp.repository;

import cc.insidious.cosmic.api.constant.CosmicConstant;
import cc.insidious.cosmic.api.database.sqlite.AbstractSQLiteRepository;
import org.bukkit.plugin.java.JavaPlugin;


public class SQLiteWarpRepository extends AbstractSQLiteRepository<String> {
    public SQLiteWarpRepository(JavaPlugin instance) {
        super(instance, CosmicConstant.SQLITE_SERVER_DATABASE, CosmicConstant.WARP_TABLE_NAME);
    }

    @Override
    public void close() throws Exception {

    }
}

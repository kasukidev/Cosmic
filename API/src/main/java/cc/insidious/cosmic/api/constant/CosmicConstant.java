package cc.insidious.cosmic.api.constant;

import lombok.experimental.UtilityClass;
import org.bukkit.Bukkit;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

@UtilityClass
public class CosmicConstant {

  public final Charset CHARSET = StandardCharsets.UTF_8;
  public final String NMS_VERSION = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
  public final String SQLITE_PROFILE_DATABASE = "cosmic-profile-database";
  public final String SQLITE_SERVER_DATABASE = "cosmic-server-database";
  public final String WARP_TABLE_NAME = "warp";
  public final String PROFILE_TABLE_NAME = "profiles";
  public final String SPAWN_TABLE_NAME = "spawn";


}

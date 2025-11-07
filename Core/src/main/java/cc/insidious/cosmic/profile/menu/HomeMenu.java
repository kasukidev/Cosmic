package cc.insidious.cosmic.profile.menu;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.profile.IProfileHandler;
import cc.insidious.cosmic.api.profile.wrapper.HomeWrapper;
import cc.insidious.cosmic.api.profile.wrapper.ProfileWrapper;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.config.MainConfig;
import cc.insidious.cosmic.menu.ConfirmMenu;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import com.cryptomorin.xseries.XMaterial;
import com.cryptomorin.xseries.XSound;
import com.google.common.collect.Lists;
import com.samjakob.spigui.buttons.SGButton;
import com.samjakob.spigui.item.ItemBuilder;
import com.samjakob.spigui.menu.SGMenu;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;

public class HomeMenu {
    private final CosmicPlugin instance;
    private final IProfileHandler profileHandler;
    private final ITeleportHandler teleportHandler;

    public HomeMenu(CosmicPlugin instance) {
        this.instance = instance;
        this.profileHandler = instance.getCosmicAPI().get(IProfileHandler.class);
        this.teleportHandler = instance.getCosmicAPI().get(ITeleportHandler.class);
    }

    public void openMenu(Player player, ProfileWrapper profileWrapper){
        int totalHomes = profileWrapper.getHomeWrappers().size();
        SGMenu menu = instance.getSpiGUI().create("Your Homes (" + totalHomes  +"/" + MainConfig.MAX_HOMES + ")", 1);
        menu.setAutomaticPaginationEnabled(true);

        profileWrapper.getHomeWrappers().forEach(home -> menu.addButton(getHomeButton(player, home, profileWrapper)));

        player.playSound(player.getLocation(), XSound.ENTITY_BAT_TAKEOFF.get(), 1, 0.67F);
        player.openInventory(menu.getInventory());
    }


    private SGButton getHomeButton(Player player, HomeWrapper home, ProfileWrapper profileWrapper){
        return new SGButton(new ItemBuilder(XMaterial.GRASS_BLOCK.parseItem())
                .name("&b&l" + home.getHomeName())
                .lore(Lists.newArrayList(
                        "&7Location: &f" + LocationUtil.toString(LocationUtil.toBukkit(home.getLocation())),
                        "&7World: &f" + home.getLocation().getWorldId(),
                        "",
                        "&7Left-Click to teleport",
                        "&7Right-Click to delete profile"
                ))
                .build()).withListener(event -> {
                    if(event.getClick().equals(ClickType.RIGHT)){
                        player.closeInventory();
                        new ConfirmMenu(instance, player, "DELETE HOME",
                                plr -> this.deleteHome(plr, home, profileWrapper),
                                plr -> this.openMenu(player, profileWrapper));
                        return;
                    }

                    player.closeInventory();
                    this.teleportHandler.beginTeleportWarmup(player, LocationUtil.toBukkit(home.getLocation()), false);
        });
    }

    private void deleteHome(Player player, HomeWrapper homeWrapper, ProfileWrapper profileWrapper){
        profileWrapper = profileWrapper.removeHome(homeWrapper).setChanged(true);
        profileHandler.addToCache(profileWrapper);
        openMenu(player, profileWrapper);
    }
}

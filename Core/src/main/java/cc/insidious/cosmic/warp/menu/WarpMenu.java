package cc.insidious.cosmic.warp.menu;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.utilities.CC;
import cc.insidious.cosmic.utilities.location.LocationUtil;
import com.cryptomorin.xseries.XMaterial;
import com.cryptomorin.xseries.XSound;
import com.google.common.collect.Lists;
import com.samjakob.spigui.buttons.SGButton;
import com.samjakob.spigui.item.ItemBuilder;
import com.samjakob.spigui.menu.SGMenu;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class WarpMenu {
    private final CosmicPlugin instance;
    private final IWarpHandler warpHandler;
    private final ITeleportHandler teleportHandler;

    public WarpMenu(CosmicPlugin instance) {
        this.instance = instance;
        this.warpHandler = instance.getCosmicAPI().get(IWarpHandler.class);
        this.teleportHandler = instance.getCosmicAPI().get(ITeleportHandler.class);
    }

    public void openMenu(Player player) {
        SGMenu warpMenu = instance.getSpiGUI().create("Ravage Warps", 1);

        Collection<WarpWrapper> warps = warpHandler.getAllFromCache();
        warps.stream()
                .filter(WarpWrapper::getActive)
                .map(this::getWarpButton)
                .filter(Objects::nonNull)
                .forEach(warpMenu::addButton);

        for (int i = 0; i < 9; i++) {
            warpMenu.addButton(FILLER_BUTTON);
        }

        player.openInventory(warpMenu.getInventory());
        player.playSound(player.getLocation(), XSound.ENTITY_BAT_TAKEOFF.get(), 1, 0.67F);
    }

    private SGButton getWarpButton(WarpWrapper wrapper) {
        IconData iconData = IconData.fromId(wrapper.getID());
        if (iconData == null) return null;

        int x = (int) wrapper.getLocation().getX();
        int z = (int) wrapper.getLocation().getZ();

        List<String> lore = Stream.of(
                Lists.newArrayList("&e" + x + "&lx, &e" + z + "&lz", ""),
                iconData.getLore(),
                Lists.newArrayList(
                        "",
                        "&e0 nearby player(s)",
                        "&c0 PvP-enabled player(s)",
                        "",
                        "&7Click to teleport to this warp!"
                )
        ).flatMap(List::stream).collect(Collectors.toList());


        ItemStack item = new ItemBuilder(iconData.getDisplayMaterial().parseItem())
                .name(iconData.formatName(wrapper.getID()))
                .lore(lore)
                .build();

        return new SGButton(item).withListener(event -> {
            Player player = (Player) event.getWhoClicked();

            if (wrapper.hasPermission() && !player.hasPermission(wrapper.getPermission())) {
                player.sendMessage(CC.chat(LangConfig.NO_WARP_PERMISSION
                        .replace("%prefix%", LangConfig.SERVER_PREFIX)
                        .replace("%warp%", wrapper.getID())
                ));
                player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
                player.closeInventory();
                return;
            }

            if(!wrapper.getActive()){
                player.sendMessage(CC.chat(LangConfig.WARP_DISABLED
                        .replace("%prefix%", LangConfig.SERVER_PREFIX)
                        .replace("%warp%", wrapper.getID()))
                );
                player.playSound(player.getLocation(), XSound.BLOCK_LAVA_POP.get(), 1, 1);
                return;
            }


            player.sendMessage(CC.chat(LangConfig.WARP_TELEPORTING
                    .replace("%prefix%", LangConfig.SERVER_PREFIX)
                    .replace("%warp%", wrapper.getID()))
            );
            player.playSound(player.getLocation(), XSound.UI_BUTTON_CLICK.get(), 1F, 0.75F);
            this.teleportHandler.beginTeleportWarmup(player, LocationUtil.toBukkit(wrapper.getLocation()), false);
        });
    }

    private final SGButton FILLER_BUTTON = new SGButton(new ItemBuilder(XMaterial.GRAY_STAINED_GLASS_PANE.get()).name("&8&l???").build());
}

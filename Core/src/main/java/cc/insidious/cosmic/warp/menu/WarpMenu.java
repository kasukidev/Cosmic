package cc.insidious.cosmic.warp.menu;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.teleport.ITeleportHandler;
import cc.insidious.cosmic.api.warp.IWarpHandler;
import cc.insidious.cosmic.api.warp.wrapper.WarpWrapper;
import cc.insidious.cosmic.config.LangConfig;
import cc.insidious.cosmic.util.CosmicUtil;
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
        SGMenu menu = instance.getSpiGUI().create("Intergalactic Warps", 1);
        menu.setAutomaticPaginationEnabled(false);

        this.addWarpButtons(menu);

        for (int i = 0; i < 9; i++) menu.addButton(this.createFillerButton());
        menu.setButton(7, this.createOutpostButton());
        menu.setButton(8, this.createKothButton());

        player.openInventory(menu.getInventory());
        player.playSound(player.getLocation(), XSound.ENTITY_BAT_TAKEOFF.get(), 1f, 0.67f);
    }

    private void addWarpButtons(SGMenu menu) {
        warpHandler.getAllFromCache().stream()
                .filter(WarpWrapper::getActive)
                .map(this::createWarpButton)
                .filter(Objects::nonNull)
                .forEach(menu::addButton);
    }

    // Warp button stuff
    private SGButton createWarpButton(WarpWrapper warp) {
        IconData icon = IconData.fromId(warp.getID());
        if (icon == null) return null;

        ItemStack iconItem = new ItemBuilder(icon.getDisplayMaterial().parseItem())
                .name(icon.formatName(warp.getID()))
                .lore(this.buildWarpLore(icon, warp))
                .build();

        return new SGButton(iconItem).withListener(event -> this.handleWarp((Player) event.getWhoClicked(), warp));
    }

    private List<String> buildWarpLore(IconData icon, WarpWrapper warp) {
        int x = (int) warp.getLocation().getX();
        int z = (int) warp.getLocation().getZ();

        List<String> coords = Lists.newArrayList("&e" + x + "&lx, &e" + z + "&lz", "");
        List<String> stats = Lists.newArrayList(
                "",
                "&e0 nearby player(s)",
                "&c0 PvP-enabled player(s)",
                "",
                "&7Click to teleport to this warp!"
        );

        return Stream.of(coords, icon.getLore(), stats)
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
    }

    private void handleWarp(Player player, WarpWrapper warp) {
        if (warp.hasPermission() && !player.hasPermission(warp.getPermission())) {
            this.sendWarpError(player, LangConfig.NO_WARP_PERMISSION, warp.getID());
            player.closeInventory();
            return;
        }

        if (!warp.getActive()) {
            this.sendWarpError(player, LangConfig.WARP_DISABLED, warp.getID());
            return;
        }

        player.playSound(player.getLocation(), XSound.UI_BUTTON_CLICK.get(), 1f, 0.75f);
        teleportHandler.beginTeleportWarmup(player, LocationUtil.toBukkit(warp.getLocation()), false);
        player.sendMessage(CC.chat(LangConfig.WARP_TELEPORTING
                .replace("%prefix%", LangConfig.SERVER_PREFIX)
                .replace("%warp%", warp.getID())));
    }

    private void sendWarpError(Player player, String message, String warpId) {
        CosmicUtil.sendError(player, message
                .replace("%prefix%", LangConfig.SERVER_PREFIX)
                .replace("%warp%", warpId));
    }

    // TODO: Implement these buttons
    private SGButton createFillerButton() {
        return new SGButton(
                new ItemBuilder(XMaterial.GRAY_STAINED_GLASS_PANE.parseItem())
                        .name("&8&l???")
                        .build()
        );
    }

    private SGButton createOutpostButton() {
        return new SGButton(
                new ItemBuilder(XMaterial.DIAMOND_CHESTPLATE.parseItem())
                        .name("&e&lOutpost /warp")
                        .lore(Lists.newArrayList(
                                "",
                                "&e24/7 running, capturable PvP zones.",
                                "&eUse /outpost for more information.",
                                "",
                                "&c&lVanilla:",
                                "&f&lUNCONTESTED &7[0.0]",
                                "",
                                "&8&lTrainee:",
                                "&f&lUNCONTESTED &7[0.0]",
                                "",
                                "&b&lHero:",
                                "&f&lUNCONTESTED &7[0.0]",
                                "",
                                "&6&lCosmonaut:",
                                "&f&lUNCONTESTED &7[0.0]",
                                "",
                                "&7Click to teleport to this warp!"
                        ))
                        .build()
        );
    }

    private SGButton createKothButton() {
        return new SGButton(
                new ItemBuilder(XMaterial.DIAMOND.parseItem())
                        .name("&d&lKoth /warp")
                        .lore(Lists.newArrayList(
                                "",
                                "&dKing of the Hill PvP Event.",
                                "&dUse /koth for more information.",
                                "",
                                "&d&lKOTH Status: &c&lCLOSED",
                                "&d&lFlag: &c&lCLAIMED",
                                "",
                                "&7Click to teleport to this warp!"
                        ))
                        .build()
        );
    }
}

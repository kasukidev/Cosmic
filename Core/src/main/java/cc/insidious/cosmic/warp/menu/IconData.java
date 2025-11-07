package cc.insidious.cosmic.warp.menu;

import com.cryptomorin.xseries.XMaterial;
import com.google.common.collect.Lists;
import lombok.Getter;

import java.util.List;

// TODO: uh redo this probably bc I lowky hate it but it works but i hate it </3
@Getter
public enum IconData {
    DESERT(
            XMaterial.SAND,
            "&6",
            "&e",
            Lists.newArrayList("&6An extensive flat desert biome,", "&6perfect for intense PvP.")
    );

    private final XMaterial displayMaterial;
    private final String primaryColor;
    private final String secondaryColor;
    private final List<String> lore;

    IconData(XMaterial mat, String primary, String secondary, List<String> lore) {
        this.displayMaterial = mat;
        this.primaryColor = primary;
        this.secondaryColor = secondary;
        this.lore = lore;
    }

    public String formatName(String id) {
        return primaryColor + "&l" + id.substring(0, 1).toUpperCase() + id.substring(1).toLowerCase() + " /warp";
    }

    public static IconData fromId(String id) {
        try {
            return IconData.valueOf(id.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}

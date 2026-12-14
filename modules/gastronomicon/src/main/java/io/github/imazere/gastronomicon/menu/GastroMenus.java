package io.github.imazere.gastronomicon.menu;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.machines.GastroRecipeMeta;
import io.github.imazere.gastronomicon.machines.GastroWorkstationSlots;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** BlockMenu presets sized to upstream GastroWorkstation 3×3 ingredient grids. */
public final class GastroMenus {
    private GastroMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(workstationPreset(Machines.CULINARY_WORKBENCH, "Culinary Workbench", false));
        menus.registerPreset(workstationPreset(Machines.MULTI_STOVE, "Multi-Stove", false));
        menus.registerPreset(workstationPreset(Machines.REFRIGERATOR, "Refrigerator", false));
        menus.registerPreset(workstationPreset(Machines.FERMENTER, "Fermenter", false));
        menus.registerPreset(workstationPreset(Machines.LARGE_FERMENTER, "Large Fermenter", false));
        menus.registerPreset(workstationPreset(Machines.GRAIN_MILL, "Grain Mill", false));
        menus.registerPreset(workstationPreset(Machines.MILL, "Grain Mill", false));
        menus.registerPreset(workstationPreset(Machines.ELECTRIC_STOVE, "Electric Stove", false));
        menus.registerPreset(workstationPreset(Machines.ELECTRIC_KITCHEN, "Electric Kitchen", true));
        menus.registerPreset(workstationPreset(Machines.ELECTRIC_KITCHEN_I, "Electric Kitchen", true));
        menus.registerPreset(workstationPreset(Machines.ELECTRIC_KITCHEN_II, "Electric Kitchen II", true));
        menus.registerPreset(workstationPreset(Machines.ELECTRIC_KITCHEN_III, "Electric Kitchen III", true));
        menus.registerPreset(workstationPreset(Machines.CHEF_ANDROID, "Chef Android", true));
        menus.registerPreset(fishingNetPreset(Machines.FISHING_NET, "Fishing Net"));
        menus.registerPreset(fishingNetPreset(Machines.FISHING_NET_I, "Fishing Net"));
        menus.registerPreset(fishingNetPreset(Machines.FISHING_NET_II, "Fishing Net II"));
        menus.registerPreset(fishingNetPreset(Machines.FISHING_NET_III, "Fishing Net III"));
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.HUNTING_TRAP)
                        .title("Hunting Trap")
                        .rows(3)
                        .outputSlots(13, 14, 15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CHEF_ANDROID_TRAINER)
                        .title("Chef Android Trainer")
                        .rows(3)
                        .inputSlots(11, 13)
                        .outputSlots(15)
                        .build());
    }

    private static BlockMenuPreset workstationPreset(SlimefunItemId id, String title, boolean chefAndroid) {
        var builder =
                BlockMenuPreset.builder(id)
                        .title(title)
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(33, 34);
        builder.slot(GastroRecipeMeta.TOOL_SLOT, MenuSlotRole.BOTH);
        for (int slot : GastroWorkstationSlots.TOOLS) {
            if (slot != GastroRecipeMeta.TOOL_SLOT) {
                builder.slot(slot, MenuSlotRole.BOTH);
            }
        }
        if (chefAndroid) {
            builder.slot(17, MenuSlotRole.BOTH);
        }
        return builder.build();
    }

    private static BlockMenuPreset fishingNetPreset(SlimefunItemId id, String title) {
        return BlockMenuPreset.builder(id)
                .title(title)
                .rows(3)
                .outputSlots(4, 5, 6, 7, 8, 13, 14, 15, 16, 17, 22, 23, 24, 25, 26)
                .build();
    }
}

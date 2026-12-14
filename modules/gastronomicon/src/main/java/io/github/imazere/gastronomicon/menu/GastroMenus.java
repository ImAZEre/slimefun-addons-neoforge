package io.github.imazere.gastronomicon.menu;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key Gastronomicon machines. */
public final class GastroMenus {
    private GastroMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_STOVE)
                        .title("Electric Stove")
                        .rows(3)
                        .slot(14, MenuSlotRole.BOTH)
                        .inputSlots(10, 11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FERMENTER)
                        .title("Fermenter")
                        .rows(3)
                        .slot(9, MenuSlotRole.BOTH)
                        .slot(14, MenuSlotRole.BOTH)
                        .inputSlots(10, 11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.GRAIN_MILL)
                        .title("Grain Mill")
                        .rows(3)
                        .slot(14, MenuSlotRole.BOTH)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_KITCHEN)
                        .title("Electric Kitchen")
                        .rows(4)
                        .slot(9, MenuSlotRole.BOTH)
                        .slot(13, MenuSlotRole.BOTH)
                        .slot(14, MenuSlotRole.BOTH)
                        .slot(17, MenuSlotRole.BOTH)
                        .slot(22, MenuSlotRole.BOTH)
                        .slot(23, MenuSlotRole.BOTH)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CULINARY_WORKBENCH)
                        .title("Culinary Workbench")
                        .rows(4)
                        .slot(9, MenuSlotRole.BOTH)
                        .slot(13, MenuSlotRole.BOTH)
                        .slot(14, MenuSlotRole.BOTH)
                        .slot(22, MenuSlotRole.BOTH)
                        .slot(23, MenuSlotRole.BOTH)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.REFRIGERATOR)
                        .title("Refrigerator")
                        .rows(4)
                        .slot(13, MenuSlotRole.BOTH)
                        .slot(14, MenuSlotRole.BOTH)
                        .inputSlots(10, 11, 12, 15, 16)
                        .outputSlots(19, 20, 21, 22, 23, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MULTI_STOVE)
                        .title("Multi-Stove")
                        .rows(3)
                        .slot(9, MenuSlotRole.BOTH)
                        .slot(10, MenuSlotRole.BOTH)
                        .slot(14, MenuSlotRole.BOTH)
                        .slot(16, MenuSlotRole.BOTH)
                        .inputSlots(11, 12)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.LARGE_FERMENTER)
                        .title("Large Fermenter")
                        .rows(3)
                        .slot(9, MenuSlotRole.BOTH)
                        .slot(14, MenuSlotRole.BOTH)
                        .inputSlots(10, 11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(workstationPreset(Machines.ELECTRIC_KITCHEN_I, "Electric Kitchen"));
        menus.registerPreset(workstationPreset(Machines.ELECTRIC_KITCHEN_II, "Electric Kitchen II"));
        menus.registerPreset(workstationPreset(Machines.ELECTRIC_KITCHEN_III, "Electric Kitchen III"));
        menus.registerPreset(workstationPreset(Machines.MILL, "Grain Mill"));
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
                BlockMenuPreset.builder(io.github.imazere.gastronomicon.items.Tools.CRAB_TRAP)
                        .title("Crab Trap")
                        .rows(3)
                        .outputSlots(13, 14, 15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CHEF_ANDROID)
                        .title("Chef Android")
                        .rows(4)
                        .slot(17, MenuSlotRole.BOTH)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CHEF_ANDROID_TRAINER)
                        .title("Chef Android Trainer")
                        .rows(3)
                        .inputSlots(11, 13)
                        .outputSlots(15)
                        .build());
    }

    private static BlockMenuPreset workstationPreset(
            io.github.imazere.slimefun.api.item.SlimefunItemId id, String title) {
        return BlockMenuPreset.builder(id)
                .title(title)
                .rows(4)
                .slot(9, MenuSlotRole.BOTH)
                .slot(13, MenuSlotRole.BOTH)
                .slot(14, MenuSlotRole.BOTH)
                .slot(17, MenuSlotRole.BOTH)
                .slot(22, MenuSlotRole.BOTH)
                .slot(23, MenuSlotRole.BOTH)
                .inputSlots(10, 11, 12, 19, 20, 21)
                .outputSlots(15, 16, 24, 25)
                .build();
    }

    private static BlockMenuPreset fishingNetPreset(
            io.github.imazere.slimefun.api.item.SlimefunItemId id, String title) {
        return BlockMenuPreset.builder(id)
                .title(title)
                .rows(3)
                .outputSlots(4, 5, 6, 7, 8, 13, 14, 15, 16, 17, 22, 23, 24, 25, 26)
                .build();
    }
}

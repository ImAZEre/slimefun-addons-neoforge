package io.github.imazere.gastronomicon.menu;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key Gastronomicon machines. */
public final class GastroMenus {
    private GastroMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_STOVE)
                        .title("Electric Stove")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FERMENTER)
                        .title("Fermenter")
                        .rows(3)
                        .inputSlots(10, 11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.GRAIN_MILL)
                        .title("Grain Mill")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_KITCHEN)
                        .title("Electric Kitchen")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CULINARY_WORKBENCH)
                        .title("Culinary Workbench")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.REFRIGERATOR)
                        .title("Refrigerator")
                        .rows(4)
                        .inputSlots(10, 11, 12, 13, 14, 15, 16)
                        .outputSlots(19, 20, 21, 22, 23, 24, 25)
                        .build());
    }
}

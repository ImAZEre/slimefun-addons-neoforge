package io.github.imazere.foxymachines.menu;

import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key FoxyMachines machines. */
public final class FoxyMenus {
    private FoxyMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_FURNACE)
                        .title("Electric Furnace")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.IMPROVEMENT_CHAMBER)
                        .title("Improvement Chamber")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_GOLD_REFINERY)
                        .title("Electric Gold Refinery")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.POTION_MIXER)
                        .title("Potion Mixer")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.IMPROVEMENT_FORGE)
                        .title("Improvement Forge")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());

        // Sacrificial altar: mat = catalyst + result; ring bricks = 1-slot pedestals.
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE)
                        .title("Sacrificial Altar")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS)
                        .title("Sacrificial Pedestal")
                        .rows(1)
                        .inputSlots(4)
                        .build());
    }
}

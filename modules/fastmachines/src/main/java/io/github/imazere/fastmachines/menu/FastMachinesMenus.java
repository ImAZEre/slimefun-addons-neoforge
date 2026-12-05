package io.github.imazere.fastmachines.menu;

import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for FastMachines machines. */
public final class FastMachinesMenus {
    private FastMachinesMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FAST_FURNACE)
                        .title("Fast Furnace")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FAST_CRUSHER)
                        .title("Fast Crusher")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FAST_SMELTERY)
                        .title("Fast Smeltery")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FAST_PRESS)
                        .title("Fast Press")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

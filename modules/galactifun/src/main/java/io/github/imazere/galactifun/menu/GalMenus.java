package io.github.imazere.galactifun.menu;

import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key Galactifun workshop machines. */
public final class GalMenus {
    private GalMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CIRCUIT_PRESS)
                        .title("Circuit Press")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.OXYGEN_COLLECTOR)
                        .title("Oxygen Collector")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.DIAMOND_ANVIL)
                        .title("Diamond Anvil")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ATMOSPHERIC_HARVESTER)
                        .title("Atmospheric Harvester")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CHEMICAL_REACTOR)
                        .title("Chemical Reactor")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTROLYZER)
                        .title("Electrolyzer")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FUSION_REACTOR)
                        .title("Fusion Reactor")
                        .rows(4)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ASSEMBLY_TABLE)
                        .title("Assembly Table")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(24, 25, 33, 34)
                        .build());
    }
}

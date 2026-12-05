package io.github.imazere.infinityexpansion.menu;

import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Generators;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key InfinityExpansion machines. */
public final class InfinityMenus {
    private InfinityMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.VOID_HARVESTER)
                        .title("Void Harvester")
                        .rows(3)
                        .outputSlots(13)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.INFINITE_VOID_HARVESTER)
                        .title("Infinite Void Harvester")
                        .rows(3)
                        .outputSlots(13)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.COBBLE_PRESS)
                        .title("Cobble Press")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.RESOURCE_SYNTHESIZER)
                        .title("Resource Synthesizer")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SINGULARITY_CONSTRUCTOR)
                        .title("Singularity Constructor")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Quarries.BASIC_QUARRY)
                        .title("Basic Quarry")
                        .rows(4)
                        .inputSlots(10)
                        .outputSlots(12, 13, 14, 15, 16, 21, 22, 23, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.BASIC_VIRTUAL_FARM)
                        .title("Basic Virtual Farm")
                        .rows(3)
                        .inputSlots(10, 11)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.GEO_QUARRY)
                        .title("Geo Quarry")
                        .rows(4)
                        .inputSlots(10)
                        .outputSlots(12, 13, 14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(MobData.MOB_SIMULATION_CHAMBER)
                        .title("Mob Simulation Chamber")
                        .rows(4)
                        .inputSlots(10, 11)
                        .outputSlots(14, 15, 16, 22, 23, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Generators.BASIC_PANEL)
                        .title("Basic Solar Panel")
                        .rows(3)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Generators.INFINITE_PANEL)
                        .title("Infinity Panel")
                        .rows(3)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(SlimefunExtension.ADVANCED_CHARGER)
                        .title("Advanced Charger")
                        .rows(3)
                        .inputSlots(13)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(SlimefunExtension.INFINITY_CHARGER)
                        .title("Infinity Charger")
                        .rows(3)
                        .inputSlots(13)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Storage.STORAGE_FORGE)
                        .title("Storage Forge")
                        .rows(4)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Storage.BASIC_STORAGE)
                        .title("Basic Storage Unit")
                        .rows(6)
                        .inputSlots(0, 1, 2)
                        .outputSlots(45, 46, 47, 48, 49, 50, 51, 52, 53)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Blocks.INFINITY_FORGE)
                        .title("Infinity Workbench")
                        .rows(6)
                        .inputSlots(0, 1, 2, 3, 4, 5, 9, 10, 11, 12, 13, 14, 18, 19, 20, 21, 22, 23)
                        .outputSlots(25)
                        .build());
    }
}

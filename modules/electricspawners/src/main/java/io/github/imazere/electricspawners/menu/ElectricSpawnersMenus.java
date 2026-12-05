package io.github.imazere.electricspawners.menu;

import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for ElectricSpawners machines. */
public final class ElectricSpawnersMenus {
    private ElectricSpawnersMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_SPAWNER_ZOMBIE)
                        .title("Electric Zombie Spawner")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_SPAWNER_SKELETON)
                        .title("Electric Skeleton Spawner")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_SPAWNER_COW)
                        .title("Electric Cow Spawner")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ESSENCE_EXTRACTOR)
                        .title("Essence Extractor")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

package io.github.imazere.supreme.menu;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key Supreme machines. */
public final class SupremeMenus {
    private SupremeMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CORE_FORGE)
                        .title("Core Forge")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SUPREME_SMELTERY)
                        .title("Supreme Smeltery")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FORGE_INGOT_I)
                        .title("Forge Ingot I")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FOUNDRY_I)
                        .title("Foundry I")
                        .rows(3)
                        .inputSlots(10, 11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MAGIC_ALTAR_I)
                        .title("Magic Altar I")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_CRAFTER_I)
                        .title("Electric Crafter I")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.COAL_QUARRY)
                        .title("Coal Quarry")
                        .rows(4)
                        .inputSlots(10)
                        .outputSlots(12, 13, 14, 15, 16, 21, 22, 23, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MOB_COLLECTOR_MACHINE_I)
                        .title("Mob Collector I")
                        .rows(3)
                        .outputSlots(11, 12, 13, 14, 15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SUPREME_GENERATOR)
                        .title("Supreme Generator")
                        .rows(3)
                        .inputSlots(13)
                        .build());
    }
}

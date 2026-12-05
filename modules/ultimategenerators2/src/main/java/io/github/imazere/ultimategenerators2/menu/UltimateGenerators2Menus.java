package io.github.imazere.ultimategenerators2.menu;

import io.github.imazere.ultimategenerators2.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for UltimateGenerators2 machines. */
public final class UltimateGenerators2Menus {
    private UltimateGenerators2Menus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.BIO_GENERATOR)
                        .title("Bio Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ADVANCED_SOLAR_GENERATOR)
                        .title("Advanced Solar Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ENDER_GENERATOR)
                        .title("Ender Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MAGMA_GENERATOR)
                        .title("Magma Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

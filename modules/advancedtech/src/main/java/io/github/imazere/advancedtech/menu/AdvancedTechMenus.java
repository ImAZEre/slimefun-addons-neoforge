package io.github.imazere.advancedtech.menu;

import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for AdvancedTech machines. */
public final class AdvancedTechMenus {
    private AdvancedTechMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ADVANCED_ASSEMBLER)
                        .title("Advanced Assembler")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MATTER_FABRICATOR)
                        .title("Matter Fabricator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.QUANTUM_GENERATOR)
                        .title("Quantum Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
            menus.registerPreset(
                BlockMenuPreset.builder(UpstreamBaseItems.COMMAND_HUB)
                        .title("Command Hub")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                        .title("Advanced Solar Generator")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
}
}

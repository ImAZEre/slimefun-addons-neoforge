package io.github.imazere.advancedtech.menu;

import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;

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

        // Upstream command_hub openGUI — 9-slot "Active Devices" status panel.
        // OUTPUT so CommandHubLogic can write status stacks (DECORATION forbids BlockMenu#set).
        BlockMenuPreset.Builder hub = BlockMenuPreset.builder(UpstreamBaseItems.COMMAND_HUB)
                .title("Active Devices")
                .rows(1);
        for (int i = 0; i < 9; i++) {
            hub.slot(i, MenuSlotRole.OUTPUT);
        }
        menus.registerPreset(hub.build());

        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                        .title("Advanced Solar Generator")
                        .rows(3)
                        .build());
    }
}

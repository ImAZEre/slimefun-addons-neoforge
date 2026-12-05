package io.github.imazere.worldeditslimefun.menu;

import io.github.imazere.worldeditslimefun.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for WorldEditSlimefun machines. */
public final class WorldEditSlimefunMenus {
    private WorldEditSlimefunMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SCHEMATIC_BINDER)
                        .title("Schematic Binder")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.REGION_SCANNER)
                        .title("Region Scanner")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

package io.github.imazere.compressioncraft.menu;

import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for CompressionCraft machines. */
public final class CompressionCraftMenus {
    private CompressionCraftMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.COMPACTOR)
                        .title("Compactor")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.DECOMPRESSOR)
                        .title("Decompressor")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTO_COMPRESSOR)
                        .title("Auto Compressor")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

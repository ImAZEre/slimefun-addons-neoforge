package io.github.imazere.compressioncraft.menu;

import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.compressioncraft.items.UpstreamCompressionCraft;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** BlockMenu presets for CompressionCraft machines (first-slice + upstream compressors). */
public final class CompressionCraftMenus {
    private CompressionCraftMenus() {}

    public static void register(BlockMenuRegistry menus) {
        registerConsumer(menus, Machines.COMPACTOR, "Compactor");
        registerConsumer(menus, Machines.DECOMPRESSOR, "Decompressor");
        registerConsumer(menus, Machines.AUTO_COMPRESSOR, "Auto Compressor");
        for (SlimefunItemId id : UpstreamCompressionCraft.machineIds()) {
            registerConsumer(menus, id, id.path());
        }
    }

    private static void registerConsumer(BlockMenuRegistry menus, SlimefunItemId id, String title) {
        // Match Slimefun AContainer layout used by CcItemCompressor / CcItemDecompressor.
        menus.registerPreset(
                BlockMenuPreset.builder(id)
                        .title(title)
                        .rows(6)
                        .inputSlots(19)
                        .outputSlots(24)
                        .build());
    }
}

package io.github.imazere.slimefunorechunks.menu;

import io.github.imazere.slimefunorechunks.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for SlimefunOreChunks machines. */
public final class SlimefunOreChunksMenus {
    private SlimefunOreChunksMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CHUNK_GRINDER)
                        .title("Chunk Grinder")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ORE_WASHER)
                        .title("Ore Washer")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CHUNK_SIEVE)
                        .title("Chunk Sieve")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

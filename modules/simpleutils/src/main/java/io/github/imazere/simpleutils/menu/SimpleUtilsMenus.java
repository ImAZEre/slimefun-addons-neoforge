package io.github.imazere.simpleutils.menu;

import io.github.imazere.simpleutils.items.Machines;
import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.simpleutils.machines.SimpleWorkbenchLogic;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for SimpleUtils machines. */
public final class SimpleUtilsMenus {
    private SimpleUtilsMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTO_CRAFTER)
                        .title("Auto Crafter")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.BLOCK_PLACER)
                        .title("Block Placer")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.BLOCK_BREAKER)
                        .title("Block Breaker")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamUtils.SIMPLE_WORKBENCH)
                        .title("Simple Workbench")
                        .rows(5)
                        .inputSlots(SimpleWorkbenchLogic.INPUT_SLOTS)
                        .outputSlots(SimpleWorkbenchLogic.OUTPUT_SLOT)
                        .build());
    }
}
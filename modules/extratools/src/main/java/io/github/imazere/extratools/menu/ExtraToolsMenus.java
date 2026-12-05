package io.github.imazere.extratools.menu;

import io.github.imazere.extratools.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for ExtraTools machines. */
public final class ExtraToolsMenus {
    private ExtraToolsMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.TOOL_FORGE)
                        .title("Tool Forge")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

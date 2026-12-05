package io.github.imazere.exoticgarden.menu;

import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for ExoticGarden kitchen (and related craft surfaces). */
public final class ExoticMenus {
    private ExoticMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Tools.KITCHEN)
                        .title("Kitchen")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(24)
                        .build());
    }
}

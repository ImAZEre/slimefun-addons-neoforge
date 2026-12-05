package io.github.imazere.sfcalc.menu;

import io.github.imazere.sfcalc.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for SFCalc machines. */
public final class SFCalcMenus {
    private SFCalcMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.RECIPE_ANALYZER)
                        .title("Recipe Analyzer")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.COST_PROJECTOR)
                        .title("Cost Projector")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

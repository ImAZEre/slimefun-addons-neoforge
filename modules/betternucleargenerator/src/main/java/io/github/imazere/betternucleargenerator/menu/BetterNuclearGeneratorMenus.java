package io.github.imazere.betternucleargenerator.menu;

import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for BetterNuclearGenerator machines. */
public final class BetterNuclearGeneratorMenus {
    private BetterNuclearGeneratorMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.NUCLEAR_REACTOR)
                        .title("Nuclear Reactor")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FUEL_ENRICHER)
                        .title("Fuel Enricher")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.COOLANT_INJECTOR)
                        .title("Coolant Injector")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

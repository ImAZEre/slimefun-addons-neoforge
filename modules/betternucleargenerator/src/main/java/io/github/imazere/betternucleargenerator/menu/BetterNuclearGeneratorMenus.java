package io.github.imazere.betternucleargenerator.menu;

import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;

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

        // Upstream Super Freezer: inputs 19,20 / outputs 24,25 (6-row chest).
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamReactor.SUPER_FREEZER)
                        .title("Super Freezer")
                        .rows(5)
                        .inputSlots(19, 20)
                        .outputSlots(24, 25)
                        .build());

        // Upstream Reactor Core: coolant inputs 19/28/37, uran 25/34/43, outputs 22/40, status 4.
        BlockMenuPreset.Builder core =
                BlockMenuPreset.builder(UpstreamReactor.REACTOR_CORE)
                        .title("Reactor Core")
                        .rows(6)
                        .inputSlots(19, 28, 37, 25, 34, 43)
                        .outputSlots(22, 40);
        core.slot(4, MenuSlotRole.DECORATION); // status (machine-written; click-locked)
        core.slot(30, MenuSlotRole.DECORATION); // coolant_status
        core.slot(32, MenuSlotRole.DECORATION); // uran_status
        menus.registerPreset(core.build());

        // Reactor Stop: graphite slots 12 + 14.
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamReactor.REACTOR_STOP)
                        .title("Reactor Stop")
                        .rows(3)
                        .inputSlots(12, 14)
                        .build());

        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamReactor.REACTOR_INPUT)
                        .title("Reactor Input")
                        .rows(6)
                        .inputSlots(
                                10, 11, 12, 13, 15, 16, 19, 20, 21, 22, 24, 25, 28, 29, 30, 31, 33,
                                34, 37, 38, 39, 40, 42, 43)
                        .build());

        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamReactor.REACTOR_OUTPUT)
                        .title("Reactor Output")
                        .rows(6)
                        .outputSlots(
                                10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30,
                                31, 32, 33, 34, 37, 38, 39, 40, 41, 42, 43)
                        .build());
    }
}

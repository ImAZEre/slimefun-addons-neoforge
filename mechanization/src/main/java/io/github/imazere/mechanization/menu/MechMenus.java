package io.github.imazere.mechanization.menu;

import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key Mechanization machines (logical GUI layouts). */
public final class MechMenus {
    private MechMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_FURNACE)
                        .title("Electric Furnace")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ALLOY_FURNACE)
                        .title("Alloy Furnace")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ARC_FURNACE)
                        .title("Arc Furnace")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.GRINDER)
                        .title("Grinder")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CASTING_BASIN)
                        .title("Casting Basin")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.QUARRY)
                        .title("Quarry")
                        .rows(4)
                        .inputSlots(10)
                        .outputSlots(12, 13, 14, 15, 16, 21, 22, 23, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTO_FARM)
                        .title("Auto Farm")
                        .rows(3)
                        .inputSlots(10, 11)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Nuclear.CENTRIFUGE)
                        .title("Centrifuge")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Nuclear.REACTOR_CORE)
                        .title("Reactor Core")
                        .rows(4)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Assembly.MSS_TERMINAL)
                        .title("MSS Terminal")
                        .rows(6)
                        .inputSlots(0, 1, 2)
                        .outputSlots(45, 46, 47, 48, 49, 50, 51, 52, 53)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Gadgets.CHARGING_STATION)
                        .title("Charging Station")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Gadgets.TINKER_TABLE)
                        .title("Tinker Table")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());
    }
}

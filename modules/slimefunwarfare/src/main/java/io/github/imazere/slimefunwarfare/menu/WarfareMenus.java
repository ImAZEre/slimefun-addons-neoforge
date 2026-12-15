package io.github.imazere.slimefunwarfare.menu;

import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key SlimefunWarfare machines. */
public final class WarfareMenus {
    private WarfareMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.BULLET_PRESS)
                        .title("Bullet Press")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(14, 15, 16, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.EXPLOSIVE_SYNTHESIZER)
                        .title("Explosive Synthesizer")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(14, 15, 16, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AIR_LIQUEFIER)
                        .title("Air Liquefier")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(14, 15, 16, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ION_EXCHANGE_SEPARATOR)
                        .title("Ion Exchange Separator")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(14, 15, 16, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.BOOMINATOR_9000)
                        .title("Boominator 9000")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(14, 15, 16, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.METEOR_ATTRACTOR)
                        .title("Meteor Attractor")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(14, 15, 16, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELEMENT_FORGE)
                        .title("Element Forge")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(14, 15, 16, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELEMENTAL_REACTOR)
                        .title("Elemental Reactor")
                        .rows(6)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(14, 15, 16, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ARMORY_BENCH)
                        .title("Armory Bench")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MODULE_MANIPULATOR)
                        .title("Module Manipulator")
                        .rows(3)
                        .inputSlots(11, 12)
                        .outputSlots(15)
                        .build());
    }
}

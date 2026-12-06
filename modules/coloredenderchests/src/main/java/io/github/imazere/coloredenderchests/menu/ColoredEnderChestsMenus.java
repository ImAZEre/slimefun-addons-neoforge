package io.github.imazere.coloredenderchests.menu;

import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** BlockMenu presets for first-slice machines + full 16^3 SMALL/BIG chests. */
public final class ColoredEnderChestsMenus {
    private ColoredEnderChestsMenus() {}

    public static void register(BlockMenuRegistry menus) {
        registerMachine(menus, Machines.WHITE_ENDER_CHEST, "White Ender Chest");
        registerMachine(menus, Machines.RED_ENDER_CHEST, "Red Ender Chest");
        registerMachine(menus, Machines.BLUE_ENDER_CHEST, "Blue Ender Chest");
        registerMachine(menus, Machines.GREEN_ENDER_CHEST, "Green Ender Chest");
        registerMachine(menus, Machines.ENDER_CHEST_LINKER, "Ender Chest Linker");

        for (int c1 = 0; c1 < UpstreamColoredChests.COLOR_COUNT; c1++) {
            for (int c2 = 0; c2 < UpstreamColoredChests.COLOR_COUNT; c2++) {
                for (int c3 = 0; c3 < UpstreamColoredChests.COLOR_COUNT; c3++) {
                    SlimefunItemId small = UpstreamColoredChests.small(c1, c2, c3);
                    SlimefunItemId big = UpstreamColoredChests.big(c1, c2, c3);
                    menus.registerPreset(
                            BlockMenuPreset.builder(small)
                                    .title("Colored Ender Chest (Small)")
                                    .rows(3)
                                    .build());
                    menus.registerPreset(
                            BlockMenuPreset.builder(big)
                                    .title("Colored Ender Chest (Big)")
                                    .rows(6)
                                    .build());
                }
            }
        }
    }

    private static void registerMachine(BlockMenuRegistry menus, SlimefunItemId id, String title) {
        menus.registerPreset(
                BlockMenuPreset.builder(id)
                        .title(title)
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

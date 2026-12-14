package io.github.imazere.electricspawners.menu;

import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.electricspawners.items.UpstreamSpawners;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** BlockMenu presets for ElectricSpawners machines. */
public final class ElectricSpawnersMenus {
    private ElectricSpawnersMenus() {}

    public static void register(BlockMenuRegistry menus) {
        registerSpawnerToggle(menus, Machines.ESSENCE_EXTRACTOR, "Essence Extractor");
        for (SlimefunItemId itemId : UpstreamSpawners.all()) {
            registerSpawnerToggle(menus, itemId, itemId.path());
        }
    }

    private static void registerSpawnerToggle(BlockMenuRegistry menus, SlimefunItemId itemId, String title) {
        menus.registerPreset(
                BlockMenuPreset.builder(itemId)
                        .title(title)
                        .rows(1)
                        .slot(4, MenuSlotRole.BOTH)
                        .build());
    }
}
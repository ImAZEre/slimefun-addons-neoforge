package io.github.imazere.fluffymachines.menu;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key FluffyMachines machines. */
public final class FluffyMenus {
    private FluffyMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.DUST_FABRICATOR)
                        .title("Dust Fabricator")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CHARGING_BENCH)
                        .title("Charging Bench")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTO_CRAFTING_TABLE)
                        .title("Auto Crafting Table")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTO_ENHANCED_CRAFTING_TABLE)
                        .title("Auto Enhanced Crafting Table")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.TABLE_SAW)
                        .title("Auto Table Saw")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTO_MAGIC_WORKBENCH)
                        .title("Auto Magic Workbench")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTO_ARMOR_FORGE)
                        .title("Auto Armor Forge")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AUTO_ANCIENT_ALTAR)
                        .title("Auto Ancient Altar")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21, 28, 29, 30)
                        .outputSlots(24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SMART_FACTORY)
                        .title("Smart Factory")
                        .rows(4)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ADVANCED_AUTO_DISENCHANTER)
                        .title("Advanced Auto Disenchanter")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.DUST_RECYCLER)
                        .title("Dust Recycler")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.BACKPACK_LOADER)
                        .title("Backpack Loader")
                        .rows(3)
                        .inputSlots(11, 13)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.BACKPACK_UNLOADER)
                        .title("Backpack Unloader")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(13, 15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MINI_FLUFFY_BARREL)
                        .title("Mini Fluffy Barrel")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.WARP_PAD)
                        .title("Warp Pad")
                        .rows(3)
                        .inputSlots(13)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SUPERHEATED_FURNACE)
                        .title("Superheated Furnace")
                        .rows(3)
                        .inputSlots(10)
                        .outputSlots(16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ALTERNATE_ELEVATOR_PLATE)
                        .title("Alternate Elevator")
                        .rows(1)
                        .inputSlots(4)
                        .build());
    }
}

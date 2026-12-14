package io.github.imazere.fastmachines.menu;

import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for FastMachines machines. */
public final class FastMachinesMenus {
    private FastMachinesMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FAST_CRUSHER)
                        .title("Fast Crusher")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FAST_PRESS)
                        .title("Fast Press")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_FURNACE)
                        .title("Fast Furnace")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_SMELTERY)
                        .title("Fast Smeltery")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_CRAFTING_TABLE)
                        .title("Fast Crafting Table")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_ENHANCED_CRAFTING_TABLE)
                        .title("Fast Enhanced Crafting Table")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_GRIND_STONE)
                        .title("Fast Grind Stone")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_JUICER)
                        .title("Fast Juicer")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_ORE_CRUSHER)
                        .title("Fast Ore Crusher")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_ORE_WASHER)
                        .title("Fast Ore Washer")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_COMPRESSOR)
                        .title("Fast Compressor")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_PRESSURE_CHAMBER)
                        .title("Fast Pressure Chamber")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(UpstreamFastMachines.FAST_ANCIENT_ALTAR)
                        .title("Fast Ancient Altar")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_ARMOR_FORGE, "Fast Armor Forge");
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_MAGIC_WORKBENCH, "Fast Magic Workbench");
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_TABLE_SAW, "Fast Table Saw");
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_COMPOSTER, "Fast Composter");
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_PANNING_MACHINE, "Fast Panning Machine");
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_INFINITY_WORKBENCH, "Fast Infinity Workbench");
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_MOB_DATA_INFUSER, "Fast Mob Data Infuser");
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_SLIMEFRAME_FOUNDRY, "Fast SlimeFrame Foundry");
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_INFINITY_WORKBENCH_2, "Fast Infinity Workbench II");
        registerFastMachineMenu(menus, UpstreamFastMachines.FAST_MOB_DATA_INFUSER_2, "Fast Mob Data Infuser II");
    }

    private static void registerFastMachineMenu(
            BlockMenuRegistry menus, io.github.imazere.slimefun.api.item.SlimefunItemId id, String title) {
        menus.registerPreset(
                BlockMenuPreset.builder(id)
                        .title(title)
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

package io.github.imazere.supreme.menu;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.UpstreamSupremeFabricators;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for key Supreme machines. */
public final class SupremeMenus {
    private SupremeMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.CORE_FORGE)
                        .title("Core Forge")
                        .rows(3)
                        .inputSlots(0, 1, 2, 9, 10, 11, 18, 19, 20)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SUPREME_SMELTERY)
                        .title("Supreme Smeltery")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.GEAR_FABRICATOR)
                        .title("Gear Fabricator")
                        .rows(3)
                        .inputSlots(0, 1, 2, 9, 10, 11, 18, 19, 20)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FORGE_INGOT_I)
                        .title("Forge Ingot I")
                        .rows(3)
                        .inputSlots(11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.FOUNDRY_I)
                        .title("Foundry I")
                        .rows(3)
                        .inputSlots(10, 11)
                        .outputSlots(15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MAGIC_ALTAR_I)
                        .title("Magic Altar I")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(15, 16, 24, 25)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.ELECTRIC_CRAFTER_I)
                        .title("Electric Crafter I")
                        .rows(4)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(24)
                        .build());
        quarryPreset(menus, Machines.STONE_QUARRY, "Stone Quarry");
        quarryPreset(menus, Machines.COAL_QUARRY, "Coal Quarry");
        quarryPreset(menus, Machines.IRON_QUARRY, "Iron Quarry");
        quarryPreset(menus, Machines.GOLD_QUARRY, "Gold Quarry");
        quarryPreset(menus, Machines.DIAMOND_QUARRY, "Diamond Quarry");
        quarryPreset(menus, Machines.THORNIUM_QUARRY, "Thornium Quarry");
        quarryPreset(menus, Machines.SUPREME_NUGGETS_QUARRY, "Supreme Nuggets Quarry");
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MOB_TECH_COLLECTOR_MACHINE)
                        .title("Mob Tech Collector")
                        .rows(3)
                        .outputSlots(11, 12, 13, 14, 15)
                        .build());
        fabricatorPreset(menus, UpstreamSupremeFabricators.ELECTRIC_CORE_I, "Electric Core I");
        fabricatorPreset(menus, UpstreamSupremeFabricators.ELECTRIC_CORE_II, "Electric Core II");
        fabricatorPreset(menus, UpstreamSupremeFabricators.ELECTRIC_CORE_III, "Electric Core III");
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.TECH_GENERATOR)
                        .title("Tech Generator")
                        .rows(3)
                        .inputSlots(11, 12, 13, 14, 15)
                        .outputSlots(16, 20, 21, 22, 23, 24)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.MOB_COLLECTOR_MACHINE_I)
                        .title("Mob Collector I")
                        .rows(3)
                        .outputSlots(11, 12, 13, 14, 15)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SUPREME_GENERATOR)
                        .title("Supreme Generator")
                        .rows(3)
                        .inputSlots(13)
                        .build());
        mobTechProcessorPreset(menus, Machines.TECH_ROBOTIC, "Tech Robotic");
        mobTechProcessorPreset(menus, Machines.TECH_ROBOTIC_II, "Tech Robotic II");
        mobTechProcessorPreset(menus, Machines.TECH_ROBOTIC_III, "Tech Robotic III");
        mobTechProcessorPreset(menus, Machines.TECH_MUTATION_I, "Tech Mutation I");
        mobTechProcessorPreset(menus, Machines.TECH_MUTATION_II, "Tech Mutation II");
        mobTechProcessorPreset(menus, Machines.TECH_MUTATION_III, "Tech Mutation III");
    }

    private static void mobTechProcessorPreset(
            BlockMenuRegistry menus, io.github.imazere.slimefun.api.item.SlimefunItemId id, String title) {
        menus.registerPreset(
                BlockMenuPreset.builder(id)
                        .title(title)
                        .rows(3)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(14, 15, 16)
                        .build());
    }

    private static void quarryPreset(
            BlockMenuRegistry menus, io.github.imazere.slimefun.api.item.SlimefunItemId id, String title) {
        menus.registerPreset(
                BlockMenuPreset.builder(id)
                        .title(title)
                        .rows(4)
                        .inputSlots(10)
                        .outputSlots(12, 13, 14, 15, 16, 21, 22, 23, 24, 25)
                        .build());
    }

    private static void fabricatorPreset(
            BlockMenuRegistry menus, io.github.imazere.slimefun.api.item.SlimefunItemId id, String title) {
        menus.registerPreset(
                BlockMenuPreset.builder(id)
                        .title(title)
                        .rows(3)
                        .inputSlots(10, 11, 12, 19, 20, 21)
                        .outputSlots(14, 15, 16)
                        .build());
    }
}

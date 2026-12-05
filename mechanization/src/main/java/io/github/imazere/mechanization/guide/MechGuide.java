package io.github.imazere.mechanization.guide;

import io.github.imazere.mechanization.Mechanization;
import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for Mechanization. */
public final class MechGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MATERIALS = id("guide_materials");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_ENERGY = id("guide_energy");
    public static final SlimefunItemId GROUP_GADGETS = id("guide_gadgets");
    public static final SlimefunItemId GROUP_NUCLEAR = id("guide_nuclear");
    public static final SlimefunItemId GROUP_ASSEMBLY = id("guide_assembly");

    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_POWER = id("research_power");
    public static final SlimefunItemId RESEARCH_NUCLEAR = id("research_nuclear");

    private MechGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Mechanization")
                                .tier(0)
                                .item(Materials.TIER1_MACHINE_FRAME)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MATERIALS)
                                .displayName("Materials")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Materials.STEEL_INGOT,
                                        Materials.TIN_INGOT,
                                        Materials.TITANIUM_INGOT,
                                        Materials.URANIUM_INGOT,
                                        Materials.CONDUCTIVE_INGOT,
                                        Materials.SUPER_CONDUCTIVE_INGOT,
                                        Materials.TIER1_MACHINE_FRAME,
                                        Materials.TIER2_MACHINE_FRAME,
                                        Materials.TIER3_MACHINE_FRAME)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ENERGY)
                                .displayName("Energy")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.SOLAR_PANEL,
                                        Machines.BIO_GENERATOR,
                                        Machines.STEAM_GENERATOR,
                                        Machines.THERMOELECTRIC_GENERATOR,
                                        Machines.LIGHTNING_GENERATOR,
                                        Machines.DIMENSIONAL_GENERATOR,
                                        Machines.TIER1_BATTERY,
                                        Machines.TIER2_BATTERY,
                                        Machines.TIER3_BATTERY,
                                        Machines.CREATIVE_BATTERY,
                                        Machines.COPPER_CABLE,
                                        Machines.CONDUCTIVE_CABLE,
                                        Machines.SUPER_CONDUCTIVE_CABLE,
                                        Machines.ENERGY_RELAY)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.ELECTRIC_FURNACE,
                                        Machines.ALLOY_FURNACE,
                                        Machines.ARC_FURNACE,
                                        Machines.GRINDER,
                                        Machines.QUARRY,
                                        Machines.AUTO_FARM,
                                        Machines.AUTO_FISHER,
                                        Machines.MOB_GRINDER,
                                        Machines.TELEPORTER)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_GADGETS)
                                .displayName("Gadgets")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Gadgets.DRILL,
                                        Gadgets.JETPACK,
                                        Gadgets.EPAC,
                                        Gadgets.CHARGING_STATION,
                                        Gadgets.TINKER_TABLE,
                                        Gadgets.PORTABLE_BATTERY)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_NUCLEAR)
                                .displayName("Nuclear")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        Nuclear.REACTOR_CORE,
                                        Nuclear.REACTOR_CELL,
                                        Nuclear.URANIUM_FUEL_ROD,
                                        Nuclear.PLUTONIUM_FUEL_ROD,
                                        Nuclear.CENTRIFUGE,
                                        Nuclear.ALCHEMY_CHAMBER)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ASSEMBLY)
                                .displayName("Assembly / MSS")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        Assembly.ITEM_PIPE,
                                        Assembly.ITEM_FILTER,
                                        Assembly.MSS_TERMINAL,
                                        Assembly.MSS_DRIVE_BAY,
                                        Assembly.MSS_STORAGE_DRIVE,
                                        Assembly.UNLIMITED_STORAGE_UNIT)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("Mechanization Basics")
                                .cost(10)
                                .unlock(Materials.TIER1_MACHINE_FRAME, Materials.STEEL_INGOT)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_POWER)
                                .displayName("Power Generation")
                                .cost(25)
                                .unlock(Machines.SOLAR_PANEL, Machines.TIER1_BATTERY)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_NUCLEAR)
                                .displayName("Nuclear Engineering")
                                .cost(50)
                                .unlock(Nuclear.REACTOR_CORE, Nuclear.URANIUM_FUEL_ROD)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Mechanization.MOD_ID, path);
    }
}

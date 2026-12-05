package io.github.imazere.galactifun.guide;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for Galactifun. */
public final class GalGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MATERIALS = id("guide_materials");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_SPACE = id("guide_space");

    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_WORKSHOP = id("research_workshop");
    public static final SlimefunItemId RESEARCH_FUSION = id("research_fusion");

    private GalGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Galactifun")
                                .tier(0)
                                .item(Materials.HEAVY_DUTY_SHEET)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MATERIALS)
                                .displayName("Materials")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Materials.ALUMINUM_COMPOSITE,
                                        Materials.HEAVY_DUTY_SHEET,
                                        Materials.REDSTONE_CIRCUIT,
                                        Materials.DIAMOND_CIRCUIT,
                                        Materials.ADVANCED_PROCESSING_UNIT,
                                        Materials.OXYGEN_CANISTER,
                                        Materials.ION_ENGINE,
                                        Materials.FUSION_PELLET)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Workshop")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.ASSEMBLY_TABLE,
                                        Machines.CIRCUIT_PRESS,
                                        Machines.OXYGEN_COLLECTOR,
                                        Machines.DIAMOND_ANVIL,
                                        Machines.ATMOSPHERIC_HARVESTER,
                                        Machines.CHEMICAL_REACTOR,
                                        Machines.ELECTROLYZER,
                                        Machines.FUSION_REACTOR)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_SPACE)
                                .displayName("Space Infrastructure")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        Machines.LAUNCH_PAD_CORE,
                                        Machines.LAUNCH_PAD_FLOOR,
                                        Machines.STARGATE_RING,
                                        Machines.STARGATE_CONTROLLER,
                                        Machines.OBSERVATORY,
                                        Machines.PLANETARY_ANALYZER,
                                        Machines.OXYGEN_SEALER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("Galactifun Basics")
                                .cost(10)
                                .unlock(Materials.HEAVY_DUTY_SHEET, Materials.REDSTONE_CIRCUIT)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_WORKSHOP)
                                .displayName("Orbital Workshop")
                                .cost(25)
                                .unlock(Machines.CIRCUIT_PRESS, Machines.OXYGEN_COLLECTOR)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_FUSION)
                                .displayName("Fusion Power")
                                .cost(50)
                                .unlock(Machines.FUSION_REACTOR, Materials.FUSION_PELLET)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Galactifun.MOD_ID, path);
    }
}

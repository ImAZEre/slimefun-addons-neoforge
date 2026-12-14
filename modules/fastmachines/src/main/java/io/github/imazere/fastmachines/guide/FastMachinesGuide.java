package io.github.imazere.fastmachines.guide;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.fastmachines.items.Materials;
import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + researches mirroring upstream FastMachines materials + machines. */
public final class FastMachinesGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_MATERIALS = id("research_materials");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");

    private FastMachinesGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("FastMachines")
                                .tier(0)
                                .item(Materials.SPEED_CIRCUIT)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Port Demo")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(Machines.FAST_CRUSHER, Machines.FAST_PRESS)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("FastMachines Basics")
                                .cost(10)
                                .unlock(Machines.FAST_CRUSHER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_MATERIALS)
                                .displayName("Fast Machine Materials")
                                .cost(4)
                                .unlock(
                                        UpstreamFastMachines.ETERNAL_FIRE,
                                        UpstreamFastMachines.FAST_CORE,
                                        UpstreamFastMachines.STACKED_ANCIENT_PEDESTAL)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        UpstreamFastMachines.ETERNAL_FIRE,
                                        UpstreamFastMachines.FAST_CORE,
                                        UpstreamFastMachines.STACKED_ANCIENT_PEDESTAL,
                                        UpstreamFastMachines.FAST_CRAFTING_TABLE,
                                        UpstreamFastMachines.FAST_FURNACE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Fast Machines")
                                .cost(40)
                                .unlock(upstreamMachineIds())
                                .build());
    }

    private static SlimefunItemId[] upstreamMachineIds() {
        return new SlimefunItemId[] {
            UpstreamFastMachines.FAST_CRAFTING_TABLE,
            UpstreamFastMachines.FAST_FURNACE,
            UpstreamFastMachines.FAST_ENHANCED_CRAFTING_TABLE,
            UpstreamFastMachines.FAST_GRIND_STONE,
            UpstreamFastMachines.FAST_ARMOR_FORGE,
            UpstreamFastMachines.FAST_ORE_CRUSHER,
            UpstreamFastMachines.FAST_COMPRESSOR,
            UpstreamFastMachines.FAST_SMELTERY,
            UpstreamFastMachines.FAST_PRESSURE_CHAMBER,
            UpstreamFastMachines.FAST_MAGIC_WORKBENCH,
            UpstreamFastMachines.FAST_ORE_WASHER,
            UpstreamFastMachines.FAST_TABLE_SAW,
            UpstreamFastMachines.FAST_COMPOSTER,
            UpstreamFastMachines.FAST_PANNING_MACHINE,
            UpstreamFastMachines.FAST_JUICER,
            UpstreamFastMachines.FAST_ANCIENT_ALTAR,
            UpstreamFastMachines.FAST_INFINITY_WORKBENCH,
            UpstreamFastMachines.FAST_MOB_DATA_INFUSER,
            UpstreamFastMachines.FAST_SLIMEFRAME_FOUNDRY,
            UpstreamFastMachines.FAST_INFINITY_WORKBENCH_2,
            UpstreamFastMachines.FAST_MOB_DATA_INFUSER_2,
        };
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FastMachines.MOD_ID, path);
    }
}
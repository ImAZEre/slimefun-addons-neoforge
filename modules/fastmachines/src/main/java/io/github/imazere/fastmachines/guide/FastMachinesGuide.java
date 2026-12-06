package io.github.imazere.fastmachines.guide;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.fastmachines.items.Materials;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for FastMachines. */
public final class FastMachinesGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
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
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.FAST_FURNACE,
                                        Machines.FAST_CRUSHER,
                                        Machines.FAST_SMELTERY,
                                        Machines.FAST_PRESS)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("FastMachines Basics")
                                .cost(10)
                                .unlock(Machines.FAST_FURNACE, Machines.FAST_CRUSHER, UpstreamFastMachines.FAST_CORE, UpstreamFastMachines.FAST_ANCIENT_ALTAR)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamFastMachines.FAST_CORE, UpstreamFastMachines.FAST_ANCIENT_ALTAR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamFastMachines.FAST_CORE, UpstreamFastMachines.FAST_ANCIENT_ALTAR)
                                .build());

    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FastMachines.MOD_ID, path);
    }
}

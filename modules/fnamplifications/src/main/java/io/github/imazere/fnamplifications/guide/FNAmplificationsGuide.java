package io.github.imazere.fnamplifications.guide;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.Materials;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for FNAmplifications. */
public final class FNAmplificationsGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");

    private FNAmplificationsGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("FNAmplifications")
                                .tier(0)
                                .item(Materials.SCRAP)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.SCRAP_RECYCLER,
                                        Machines.AMPLIFIER_STATION,
                                        Machines.FAL_GENERATOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("FNAmplifications Basics")
                                .cost(10)
                                .unlock(Machines.SCRAP_RECYCLER, Machines.AMPLIFIER_STATION, UpstreamFnMaterials.FN_METAL_SCRAPS, UpstreamFnMaterials.FN_ASSEMBLY_STATION)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamFnMaterials.FN_METAL_SCRAPS, UpstreamFnMaterials.FN_ASSEMBLY_STATION)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamFnMaterials.FN_METAL_SCRAPS, UpstreamFnMaterials.FN_ASSEMBLY_STATION)
                                .build());

    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FNAmplifications.MOD_ID, path);
    }
}

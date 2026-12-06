package io.github.imazere.simpleutils.guide;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.simpleutils.items.Materials;
import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.simpleutils.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for SimpleUtils. */
public final class SimpleUtilsGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");

    private SimpleUtilsGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("SimpleUtils")
                                .tier(0)
                                .item(Materials.UTILITY_CORE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.AUTO_CRAFTER,
                                        Machines.BLOCK_PLACER,
                                        Machines.BLOCK_BREAKER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("SimpleUtils Basics")
                                .cost(10)
                                .unlock(Machines.AUTO_CRAFTER, Machines.BLOCK_PLACER, UpstreamUtils.SIMPLE_WRENCH, UpstreamUtils.SIMPLE_WORKBENCH)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamUtils.SIMPLE_WRENCH, UpstreamUtils.SIMPLE_WORKBENCH)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamUtils.SIMPLE_WRENCH, UpstreamUtils.SIMPLE_WORKBENCH)
                                .build());

    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SimpleUtils.MOD_ID, path);
    }
}

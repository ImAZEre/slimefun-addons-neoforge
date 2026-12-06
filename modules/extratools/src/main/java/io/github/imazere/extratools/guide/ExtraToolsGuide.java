package io.github.imazere.extratools.guide;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.extratools.items.Materials;
import io.github.imazere.extratools.items.UpstreamMachines;
import io.github.imazere.extratools.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for ExtraTools. */
public final class ExtraToolsGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");

    private ExtraToolsGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("ExtraTools")
                                .tier(0)
                                .item(Materials.REINFORCED_HANDLE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.TOOL_FORGE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("ExtraTools Basics")
                                .cost(10)
                                .unlock(Machines.TOOL_FORGE, UpstreamMachines.GOLD_TRANSMUTER, UpstreamMachines.PULVERIZER)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamMachines.GOLD_TRANSMUTER, UpstreamMachines.PULVERIZER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamMachines.GOLD_TRANSMUTER, UpstreamMachines.PULVERIZER)
                                .build());

    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExtraTools.MOD_ID, path);
    }
}

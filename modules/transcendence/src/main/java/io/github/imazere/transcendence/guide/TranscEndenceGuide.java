package io.github.imazere.transcendence.guide;

import io.github.imazere.transcendence.TranscEndence;
import io.github.imazere.transcendence.items.Materials;
import io.github.imazere.transcendence.items.UpstreamEndence;
import io.github.imazere.transcendence.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for TranscEndence. */
public final class TranscEndenceGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");

    private TranscEndenceGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("TranscEndence")
                                .tier(0)
                                .item(Materials.END_FRAGMENT)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.VOID_COLLECTOR,
                                        Machines.TRANSCENDENT_ALTAR,
                                        Machines.HORIZON_GENERATOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("TranscEndence Basics")
                                .cost(10)
                                .unlock(Machines.VOID_COLLECTOR, Machines.TRANSCENDENT_ALTAR, UpstreamEndence.QUIRP_UP, UpstreamEndence.STABLEINGOT)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamEndence.QUIRP_UP, UpstreamEndence.STABLEINGOT)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamEndence.QUIRP_UP, UpstreamEndence.STABLEINGOT)
                                .build());

    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(TranscEndence.MOD_ID, path);
    }
}

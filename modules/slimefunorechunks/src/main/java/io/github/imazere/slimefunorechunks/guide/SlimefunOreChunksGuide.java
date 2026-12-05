package io.github.imazere.slimefunorechunks.guide;

import io.github.imazere.slimefunorechunks.SlimefunOreChunks;
import io.github.imazere.slimefunorechunks.items.Materials;
import io.github.imazere.slimefunorechunks.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for SlimefunOreChunks. */
public final class SlimefunOreChunksGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");

    private SlimefunOreChunksGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("SlimefunOreChunks")
                                .tier(0)
                                .item(Materials.IRON_ORE_CHUNK)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.CHUNK_GRINDER,
                                        Machines.ORE_WASHER,
                                        Machines.CHUNK_SIEVE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("SlimefunOreChunks Basics")
                                .cost(10)
                                .unlock(Machines.CHUNK_GRINDER, Machines.ORE_WASHER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunOreChunks.MOD_ID, path);
    }
}

package io.github.imazere.simpleutils.guide;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.simpleutils.items.Materials;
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
                                .unlock(Machines.AUTO_CRAFTER, Machines.BLOCK_PLACER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SimpleUtils.MOD_ID, path);
    }
}

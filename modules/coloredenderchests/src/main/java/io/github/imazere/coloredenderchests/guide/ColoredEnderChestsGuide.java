package io.github.imazere.coloredenderchests.guide;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.coloredenderchests.items.Materials;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + research for ColoredEnderChests (full 16^3 registered; guide shows samples). */
public final class ColoredEnderChestsGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");
    public static final SlimefunItemId RESEARCH_COLORED = id("research_colored_enderchests");
    public static final SlimefunItemId RESEARCH_BIG_COLORED = id("research_big_colored_enderchests");

    private ColoredEnderChestsGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("ColoredEnderChests")
                                .tier(0)
                                .item(Materials.ENDER_CHEST_FRAME)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.WHITE_ENDER_CHEST,
                                        Machines.RED_ENDER_CHEST,
                                        Machines.BLUE_ENDER_CHEST,
                                        Machines.GREEN_ENDER_CHEST,
                                        Machines.ENDER_CHEST_LINKER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("ColoredEnderChests Basics")
                                .cost(10)
                                .unlock(Machines.WHITE_ENDER_CHEST, Machines.RED_ENDER_CHEST, UpstreamColoredChests.SMALL_0_0_0, UpstreamColoredChests.SMALL_15_15_15)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        UpstreamColoredChests.SMALL_0_0_0,
                                        UpstreamColoredChests.SMALL_15_15_15,
                                        UpstreamColoredChests.BIG_0_0_0,
                                        UpstreamColoredChests.BIG_15_15_15)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamColoredChests.SMALL_0_0_0, UpstreamColoredChests.BIG_15_15_15)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_COLORED)
                                .displayName("Colored Ender Chests")
                                .cost(20)
                                .unlock(UpstreamColoredChests.SMALL_0_0_0, UpstreamColoredChests.SMALL_15_15_15)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BIG_COLORED)
                                .displayName("Big Colored Ender Chests")
                                .cost(30)
                                .unlock(UpstreamColoredChests.BIG_0_0_0, UpstreamColoredChests.BIG_15_15_15)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ColoredEnderChests.MOD_ID, path);
    }
}

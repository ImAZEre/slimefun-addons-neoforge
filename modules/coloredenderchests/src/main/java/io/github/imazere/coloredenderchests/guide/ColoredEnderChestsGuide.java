package io.github.imazere.coloredenderchests.guide;

import java.util.List;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.coloredenderchests.items.Materials;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Guide ItemGroups + research for ColoredEnderChests.
 *
 * <p>Upstream registers one item group with every SMALL+BIG chest and two researches (cost 20 /
 * 30) that unlock the full small / big matrices.
 */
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
        List<SlimefunItemId> allSmall = UpstreamColoredChests.allSmall();
        List<SlimefunItemId> allBig = UpstreamColoredChests.allBig();

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Colored Ender Chests")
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
                                .unlock(Machines.WHITE_ENDER_CHEST, Machines.RED_ENDER_CHEST)
                                .build());

        ItemGroup.Builder upstreamGroup =
                ItemGroup.builder(GROUP_UPSTREAM)
                        .displayName("Colored Ender Chests")
                        .parent(GROUP_ROOT)
                        .tier(2);
        for (SlimefunItemId id : allSmall) {
            upstreamGroup.item(id);
        }
        for (SlimefunItemId id : allBig) {
            upstreamGroup.item(id);
        }
        guide.itemGroups().register(upstreamGroup.build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamColoredChests.SMALL_0_0_0, UpstreamColoredChests.BIG_15_15_15)
                                .build());

        Research.Builder colored =
                Research.builder(RESEARCH_COLORED)
                        .displayName("Colored Ender Chests")
                        .cost(20);
        for (SlimefunItemId id : allSmall) {
            colored.unlock(id);
        }
        guide.researches().register(colored.build());

        Research.Builder bigColored =
                Research.builder(RESEARCH_BIG_COLORED)
                        .displayName("Big Colored Ender Chests")
                        .cost(30);
        for (SlimefunItemId id : allBig) {
            bigColored.unlock(id);
        }
        guide.researches().register(bigColored.build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ColoredEnderChests.MOD_ID, path);
    }
}

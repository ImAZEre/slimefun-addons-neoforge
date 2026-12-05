package io.github.imazere.worldeditslimefun.guide;

import io.github.imazere.worldeditslimefun.WorldEditSlimefun;
import io.github.imazere.worldeditslimefun.items.Materials;
import io.github.imazere.worldeditslimefun.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for WorldEditSlimefun. */
public final class WorldEditSlimefunGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");

    private WorldEditSlimefunGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("WorldEditSlimefun")
                                .tier(0)
                                .item(Materials.SCHEMATIC_TOKEN)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.SCHEMATIC_BINDER,
                                        Machines.REGION_SCANNER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("WorldEditSlimefun Basics")
                                .cost(10)
                                .unlock(Machines.SCHEMATIC_BINDER, Machines.REGION_SCANNER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(WorldEditSlimefun.MOD_ID, path);
    }
}

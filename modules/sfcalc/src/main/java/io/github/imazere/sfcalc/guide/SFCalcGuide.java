package io.github.imazere.sfcalc.guide;

import io.github.imazere.sfcalc.SFCalc;
import io.github.imazere.sfcalc.items.Materials;
import io.github.imazere.sfcalc.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for SFCalc. */
public final class SFCalcGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");

    private SFCalcGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("SFCalc")
                                .tier(0)
                                .item(Materials.CALC_CHIP)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.RECIPE_ANALYZER,
                                        Machines.COST_PROJECTOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("SFCalc Basics")
                                .cost(10)
                                .unlock(Machines.RECIPE_ANALYZER, Machines.COST_PROJECTOR)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SFCalc.MOD_ID, path);
    }
}

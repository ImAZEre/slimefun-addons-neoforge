package io.github.imazere.betternucleargenerator.guide;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.betternucleargenerator.items.Materials;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for BetterNuclearGenerator. */
public final class BetterNuclearGeneratorGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");

    private BetterNuclearGeneratorGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("BetterNuclearGenerator")
                                .tier(0)
                                .item(Materials.URANIUM_PELLET)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.NUCLEAR_REACTOR,
                                        Machines.FUEL_ENRICHER,
                                        Machines.COOLANT_INJECTOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("BetterNuclearGenerator Basics")
                                .cost(10)
                                .unlock(Machines.NUCLEAR_REACTOR, Machines.FUEL_ENRICHER, UpstreamReactor.BORIUM, UpstreamReactor.REACTOR_CORE)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamReactor.BORIUM, UpstreamReactor.REACTOR_CORE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamReactor.BORIUM, UpstreamReactor.REACTOR_CORE)
                                .build());

    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(BetterNuclearGenerator.MOD_ID, path);
    }
}

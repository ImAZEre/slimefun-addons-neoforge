package io.github.imazere.betternucleargenerator.guide;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.betternucleargenerator.items.Materials;
import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + researches for BetterNuclearGenerator. */
public final class BetterNuclearGeneratorGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");
    public static final SlimefunItemId RESEARCH_REACTOR = id("research_reactor");

    private BetterNuclearGeneratorGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Better Reactor")
                                .tier(0)
                                .item(UpstreamReactor.REACTOR_CORE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Demo Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.NUCLEAR_REACTOR,
                                        Machines.FUEL_ENRICHER,
                                        Machines.COOLANT_INJECTOR,
                                        Materials.URANIUM_PELLET,
                                        Materials.FUEL_ROD)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Better Reactor")
                                .parent(GROUP_ROOT)
                                .tier(0)
                                .items(
                                        UpstreamReactor.BORIUM,
                                        UpstreamReactor.GRAPHITE,
                                        UpstreamReactor.HEATED_COOLANT,
                                        UpstreamReactor.BORIUM_ROD,
                                        UpstreamReactor.LEAD_BLOCK,
                                        UpstreamReactor.LEAD_GLASS,
                                        UpstreamReactor.HEAT_SENSOR,
                                        UpstreamReactor.REACTOR_STOP,
                                        UpstreamReactor.REACTOR_INPUT,
                                        UpstreamReactor.REACTOR_OUTPUT,
                                        UpstreamReactor.REACTOR_HATCH,
                                        UpstreamReactor.SUPER_FREEZER,
                                        UpstreamReactor.REACTOR_CORE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("BetterNuclearGenerator Basics")
                                .cost(10)
                                .unlock(
                                        Machines.NUCLEAR_REACTOR,
                                        Machines.FUEL_ENRICHER,
                                        Materials.URANIUM_PELLET)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Reactor Materials")
                                .cost(25)
                                .unlock(
                                        UpstreamReactor.BORIUM,
                                        UpstreamReactor.GRAPHITE,
                                        UpstreamReactor.LEAD_BLOCK,
                                        UpstreamReactor.LEAD_GLASS,
                                        UpstreamReactor.BORIUM_ROD,
                                        UpstreamReactor.HEATED_COOLANT)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_REACTOR)
                                .displayName("Better Nuclear Reactor")
                                .cost(48)
                                .unlock(
                                        UpstreamReactor.REACTOR_CORE,
                                        UpstreamReactor.SUPER_FREEZER,
                                        UpstreamReactor.HEAT_SENSOR,
                                        UpstreamReactor.REACTOR_STOP,
                                        UpstreamReactor.REACTOR_INPUT,
                                        UpstreamReactor.REACTOR_OUTPUT,
                                        UpstreamReactor.REACTOR_HATCH)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(BetterNuclearGenerator.MOD_ID, path);
    }
}

package io.github.imazere.ultimategenerators2.guide;

import io.github.imazere.ultimategenerators2.UltimateGenerators2;
import io.github.imazere.ultimategenerators2.items.Materials;
import io.github.imazere.ultimategenerators2.items.UpstreamUg2;
import io.github.imazere.ultimategenerators2.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for UltimateGenerators2. */
public final class UltimateGenerators2Guide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");

    private UltimateGenerators2Guide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("UltimateGenerators2")
                                .tier(0)
                                .item(Materials.GENERATOR_CORE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.BIO_GENERATOR,
                                        Machines.ADVANCED_SOLAR_GENERATOR,
                                        Machines.ENDER_GENERATOR,
                                        Machines.MAGMA_GENERATOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("UltimateGenerators2 Basics")
                                .cost(10)
                                .unlock(Machines.BIO_GENERATOR, Machines.ADVANCED_SOLAR_GENERATOR, UpstreamUg2.DIESEL_GENERATOR, UpstreamUg2.ENDLESS_GENERATOR)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        UpstreamUg2.DIESEL_GENERATOR,
                                        UpstreamUg2.QUANTUM_SOLAR_GENERATOR,
                                        UpstreamUg2.BASIC_ELECTRICITY_STORAGE,
                                        UpstreamUg2.HEAVY_WATER_REFINING_MACHINE,
                                        UpstreamUg2.ENDLESS_GENERATOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamUg2.DIESEL_GENERATOR, UpstreamUg2.ENDLESS_GENERATOR)
                                .build());

    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(UltimateGenerators2.MOD_ID, path);
    }
}

package io.github.imazere.geneticchickengineering.guide;

import io.github.imazere.geneticchickengineering.GeneticChickengineering;
import io.github.imazere.geneticchickengineering.items.Materials;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.geneticchickengineering.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for GeneticChickengineering. */
public final class GeneticChickengineeringGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");
    /** Upstream NamespacedKey {@code genetic_chickengineering} / inventory {@code GENETIC_CHICKENGINEERING}. */
    public static final SlimefunItemId RESEARCH_GENETIC_CHICKENGINEERING = id("genetic_chickengineering");

    private GeneticChickengineeringGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("GeneticChickengineering")
                                .tier(0)
                                .item(Materials.CHICKEN_GENE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.GENE_SEQUENCER,
                                        Machines.CHICK_INCUBATOR,
                                        Machines.MUTATION_CHAMBER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("GeneticChickengineering Basics")
                                .cost(10)
                                .unlock(Machines.GENE_SEQUENCER, Machines.CHICK_INCUBATOR, UpstreamGce.CHICKEN_NET, UpstreamGce.GROWTH_CHAMBER)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamGce.CHICKEN_NET, UpstreamGce.GROWTH_CHAMBER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamGce.CHICKEN_NET, UpstreamGce.GROWTH_CHAMBER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_GENETIC_CHICKENGINEERING)
                                .displayName("Defying Nature")
                                .cost(13)
                                .unlock(
                                        UpstreamGce.CHICKEN_NET,
                                        UpstreamGce.GENETIC_SEQUENCER,
                                        UpstreamGce.GROWTH_CHAMBER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(GeneticChickengineering.MOD_ID, path);
    }
}

package io.github.imazere.extratools.guide;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.extratools.items.Materials;
import io.github.imazere.extratools.items.UpstreamMachines;
import io.github.imazere.extratools.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for ExtraTools. */
public final class ExtraToolsGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");
    /** Upstream {@code NamespacedKey(..., "HAMMER")}. */
    public static final SlimefunItemId RESEARCH_HAMMER = id("hammer");
    public static final SlimefunItemId RESEARCH_GOLD_TRANSMUTER = id("gold_transmuter");
    public static final SlimefunItemId RESEARCH_ELECTRIC_COMPOSTER = id("electric_composter");
    public static final SlimefunItemId RESEARCH_ELECTRIC_COMPOSTER_2 = id("electric_composter_2");
    public static final SlimefunItemId RESEARCH_COBBLESTONE_GENERATOR = id("cobblestone_generator");
    public static final SlimefunItemId RESEARCH_VAPORIZER = id("vaporizer");
    public static final SlimefunItemId RESEARCH_CONCRETE_FACTORY = id("concrete_factory");
    public static final SlimefunItemId RESEARCH_PULVERIZER = id("pulverizer");

    private ExtraToolsGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("ExtraTools")
                                .tier(0)
                                .item(Materials.REINFORCED_HANDLE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.TOOL_FORGE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("ExtraTools Basics")
                                .cost(10)
                                .unlock(Machines.TOOL_FORGE, UpstreamMachines.GOLD_TRANSMUTER, UpstreamMachines.PULVERIZER)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        UpstreamMachines.GOLD_TRANSMUTER,
                                        UpstreamMachines.ELECTRIC_COMPOSTER,
                                        UpstreamMachines.ELECTRIC_COMPOSTER_2,
                                        UpstreamMachines.COBBLESTONE_GENERATOR,
                                        UpstreamMachines.VAPORIZER,
                                        UpstreamMachines.CONCRETE_FACTORY,
                                        UpstreamMachines.PULVERIZER,
                                        Materials.HAMMER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamMachines.GOLD_TRANSMUTER, UpstreamMachines.PULVERIZER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_HAMMER)
                                .displayName("Hammer")
                                .cost(3)
                                .unlock(Materials.HAMMER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_GOLD_TRANSMUTER)
                                .displayName("Gold Transmuter")
                                .cost(8)
                                .unlock(UpstreamMachines.GOLD_TRANSMUTER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_ELECTRIC_COMPOSTER)
                                .displayName("Electric Composter")
                                .cost(10)
                                .unlock(UpstreamMachines.ELECTRIC_COMPOSTER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_ELECTRIC_COMPOSTER_2)
                                .displayName("Electric Composter II")
                                .cost(15)
                                .unlock(UpstreamMachines.ELECTRIC_COMPOSTER_2)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_COBBLESTONE_GENERATOR)
                                .displayName("Cobblestone Generator")
                                .cost(15)
                                .unlock(UpstreamMachines.COBBLESTONE_GENERATOR)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_VAPORIZER)
                                .displayName("Vaporizer")
                                .cost(15)
                                .unlock(UpstreamMachines.VAPORIZER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_CONCRETE_FACTORY)
                                .displayName("Concrete Factory")
                                .cost(15)
                                .unlock(UpstreamMachines.CONCRETE_FACTORY)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_PULVERIZER)
                                .displayName("Pulverizer")
                                .cost(15)
                                .unlock(UpstreamMachines.PULVERIZER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExtraTools.MOD_ID, path);
    }
}

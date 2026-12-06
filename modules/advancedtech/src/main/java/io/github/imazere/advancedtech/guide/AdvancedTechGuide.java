package io.github.imazere.advancedtech.guide;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.advancedtech.items.Materials;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for AdvancedTech. */
public final class AdvancedTechGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");
    /** Upstream NamespacedKey / inventory {@code ADVANCED_TECH}. */
    public static final SlimefunItemId RESEARCH_ADVANCED_TECH = id("advanced_tech");

    private AdvancedTechGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("AdvancedTech")
                                .tier(0)
                                .item(Materials.ADVANCED_CIRCUIT)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.ADVANCED_ASSEMBLER,
                                        Machines.MATTER_FABRICATOR,
                                        Machines.QUANTUM_GENERATOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("AdvancedTech Basics")
                                .cost(10)
                                .unlock(Machines.ADVANCED_ASSEMBLER, Machines.MATTER_FABRICATOR, UpstreamBaseItems.COMMAND_HUB, UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamBaseItems.COMMAND_HUB, UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamBaseItems.COMMAND_HUB, UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_ADVANCED_TECH)
                                .displayName("Advanced Tech")
                                .cost(65)
                                .unlock(Machines.ADVANCED_ASSEMBLER, UpstreamBaseItems.COMMAND_HUB)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(AdvancedTech.MOD_ID, path);
    }
}

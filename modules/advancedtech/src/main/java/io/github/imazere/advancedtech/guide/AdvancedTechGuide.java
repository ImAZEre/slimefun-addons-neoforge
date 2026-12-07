package io.github.imazere.advancedtech.guide;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.advancedtech.items.Materials;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + researches matching upstream AdvancedTech. */
public final class AdvancedTechGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");

    /** Upstream {@code advanced_tech_diggers} (cost 65). */
    public static final SlimefunItemId RESEARCH_DIGGERS = id("advanced_tech_diggers");
    /** Upstream {@code advanced_tech_resources} (cost 36). */
    public static final SlimefunItemId RESEARCH_RESOURCES = id("advanced_tech_resources");
    /** Upstream {@code advanced_tech_gens} (cost 105). */
    public static final SlimefunItemId RESEARCH_GENS = id("advanced_tech_gens");
    /** Legacy alias kept for older inventory rows ({@code ADVANCED_TECH}). */
    public static final SlimefunItemId RESEARCH_ADVANCED_TECH = id("advanced_tech");

    private AdvancedTechGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("AdvancedTech")
                                .tier(0)
                                .item(UpstreamBaseItems.BOOSTED_CARBONADO)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Advanced Tech")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        UpstreamBaseItems.BOOSTED_CARBONADO,
                                        UpstreamBaseItems.FRAMED_URANIUM,
                                        UpstreamBaseItems.FIRE_CAKE,
                                        UpstreamBaseItems.COMMAND_HUB_ENGINE,
                                        UpstreamBaseItems.COMMAND_HUB,
                                        UpstreamBaseItems.HANDHELD_DIGGER_1,
                                        UpstreamBaseItems.HANDHELD_DIGGER_2,
                                        UpstreamBaseItems.HANDHELD_DIGGER_3,
                                        UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Demo Machines")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        Materials.ADVANCED_CIRCUIT,
                                        Materials.NANO_WIRE,
                                        Materials.TECH_PLATE,
                                        Materials.QUANTUM_DUST,
                                        Machines.ADVANCED_ASSEMBLER,
                                        Machines.MATTER_FABRICATOR,
                                        Machines.QUANTUM_GENERATOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_DIGGERS)
                                .displayName("Advanced Tech")
                                .cost(65)
                                .unlock(
                                        UpstreamBaseItems.HANDHELD_DIGGER_1,
                                        UpstreamBaseItems.HANDHELD_DIGGER_2,
                                        UpstreamBaseItems.HANDHELD_DIGGER_3)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_RESOURCES)
                                .displayName("Advanced Tech")
                                .cost(36)
                                .unlock(UpstreamBaseItems.BOOSTED_CARBONADO, UpstreamBaseItems.FRAMED_URANIUM)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_GENS)
                                .displayName("Advanced Tech")
                                .cost(105)
                                .unlock(UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                                .build());

        // Keep legacy keys so prior inventory/progress rows stay valid.
        guide.researches()
                .register(
                        Research.builder(RESEARCH_ADVANCED_TECH)
                                .displayName("Advanced Tech")
                                .cost(65)
                                .unlock(
                                        UpstreamBaseItems.HANDHELD_DIGGER_1,
                                        UpstreamBaseItems.COMMAND_HUB)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("AdvancedTech Basics")
                                .cost(10)
                                .unlock(
                                        Machines.ADVANCED_ASSEMBLER,
                                        Machines.MATTER_FABRICATOR,
                                        UpstreamBaseItems.COMMAND_HUB,
                                        UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamBaseItems.COMMAND_HUB, UpstreamBaseItems.ADVANCED_SOLAR_GEN)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(AdvancedTech.MOD_ID, path);
    }
}

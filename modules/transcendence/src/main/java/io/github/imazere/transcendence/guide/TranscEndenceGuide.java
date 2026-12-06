package io.github.imazere.transcendence.guide;

import io.github.imazere.transcendence.TranscEndence;
import io.github.imazere.transcendence.items.Materials;
import io.github.imazere.transcendence.items.UpstreamEndence;
import io.github.imazere.transcendence.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for TranscEndence. */
public final class TranscEndenceGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");
    public static final SlimefunItemId RESEARCH_UNSTABLE = id("unstable");
    public static final SlimefunItemId RESEARCH_STABLE = id("stable");
    public static final SlimefunItemId RESEARCH_ZOTS = id("zots");
    public static final SlimefunItemId RESEARCH_DAXIS = id("daxis");
    public static final SlimefunItemId RESEARCH_POLARIZERS = id("polarizers");
    public static final SlimefunItemId RESEARCH_NANOBOT_CRAFTER = id("nanobot_crafter");
    public static final SlimefunItemId RESEARCH_QUIRP_OSCILLATOR = id("quirp_oscillator");
    public static final SlimefunItemId RESEARCH_QUIRP_ANNIHILATOR = id("quirp_annihilator");
    public static final SlimefunItemId RESEARCH_QUIRP_SCATTERER = id("quirp_scatterer");
    public static final SlimefunItemId RESEARCH_ZOT_OVERLOADER = id("zot_overloader");

    private TranscEndenceGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("TranscEndence")
                                .tier(0)
                                .item(Materials.END_FRAGMENT)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.VOID_COLLECTOR,
                                        Machines.TRANSCENDENT_ALTAR,
                                        Machines.HORIZON_GENERATOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("TranscEndence Basics")
                                .cost(10)
                                .unlock(Machines.VOID_COLLECTOR, Machines.TRANSCENDENT_ALTAR, UpstreamEndence.QUIRP_UP, UpstreamEndence.STABLEINGOT)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamEndence.QUIRP_UP, UpstreamEndence.STABLEINGOT)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamEndence.QUIRP_UP, UpstreamEndence.STABLEINGOT)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UNSTABLE)
                                .displayName("Unstable")
                                .cost(20)
                                .unlock(UpstreamEndence.QUIRP_UP)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_STABLE)
                                .displayName("Stable")
                                .cost(20)
                                .unlock(UpstreamEndence.STABLEINGOT)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_ZOTS)
                                .displayName("Zots")
                                .cost(25)
                                .unlock(UpstreamEndence.QUIRP_UP)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_DAXIS)
                                .displayName("Daxes")
                                .cost(25)
                                .unlock(UpstreamEndence.QUIRP_UP)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_POLARIZERS)
                                .displayName("Polarizers")
                                .cost(25)
                                .unlock(UpstreamEndence.VERTICAL_POLARIZER, UpstreamEndence.HORIZONTAL_POLARIZER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_NANOBOT_CRAFTER)
                                .displayName("Nanobot Crafter")
                                .cost(30)
                                .unlock(UpstreamEndence.NANOBOT_CRAFTER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_QUIRP_OSCILLATOR)
                                .displayName("Quirp Oscillator")
                                .cost(20)
                                .unlock(UpstreamEndence.QUIRP_OSCILLATOR)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_QUIRP_ANNIHILATOR)
                                .displayName("Quirp Annihilator")
                                .cost(25)
                                .unlock(UpstreamEndence.QUIRP_ANNIHILATOR)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_QUIRP_SCATTERER)
                                .displayName("Quirp Scatterer")
                                .cost(40)
                                .unlock(UpstreamEndence.QUIRP_SCATTERER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_ZOT_OVERLOADER)
                                .displayName("Zot Overloader")
                                .cost(35)
                                .unlock(UpstreamEndence.ZOT_OVERLOADER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(TranscEndence.MOD_ID, path);
    }
}

package io.github.imazere.soundmuffler.guide;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.soundmuffler.items.Materials;
import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.soundmuffler.items.UpstreamSoundMuffler;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for SoundMuffler. */
public final class SoundMufflerGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");
    /** Inventory soft-id {@code SOUND_MUFFLER_RESEARCH} (upstream key {@code sound_muffler}). */
    public static final SlimefunItemId RESEARCH_SOUND_MUFFLER = id("sound_muffler_research");

    private SoundMufflerGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("SoundMuffler")
                                .tier(0)
                                .item(Materials.ACOUSTIC_FOAM)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.SOUND_MUFFLER,
                                        Machines.AREA_MUFFLER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("SoundMuffler Basics")
                                .cost(10)
                                .unlock(Machines.SOUND_MUFFLER, Machines.AREA_MUFFLER, UpstreamSoundMuffler.SOUND_MUFFLER)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .item(UpstreamSoundMuffler.SOUND_MUFFLER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamSoundMuffler.SOUND_MUFFLER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_SOUND_MUFFLER)
                                .displayName("Sound Muffler")
                                .cost(11)
                                .unlock(Machines.SOUND_MUFFLER, UpstreamSoundMuffler.SOUND_MUFFLER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SoundMuffler.MOD_ID, path);
    }
}

package io.github.imazere.soundmuffler.guide;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.soundmuffler.items.Materials;
import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for SoundMuffler. */
public final class SoundMufflerGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");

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
                                .unlock(Machines.SOUND_MUFFLER, Machines.AREA_MUFFLER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SoundMuffler.MOD_ID, path);
    }
}

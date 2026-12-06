package io.github.imazere.soundmuffler.menu;

import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.soundmuffler.items.UpstreamSoundMuffler;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;

/** BlockMenu presets for SoundMuffler machines. */
public final class SoundMufflerMenus {
    private SoundMufflerMenus() {}

    public static void register(BlockMenuRegistry menus) {
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.SOUND_MUFFLER)
                        .title("Sound Muffler")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
        menus.registerPreset(
                BlockMenuPreset.builder(Machines.AREA_MUFFLER)
                        .title("Area Muffler")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
            menus.registerPreset(
                BlockMenuPreset.builder(UpstreamSoundMuffler.SOUND_MUFFLER)
                        .title("Sound Muffler")
                        .rows(3)
                        .inputSlots(10, 11, 12)
                        .outputSlots(14, 15, 16)
                        .build());
}
}

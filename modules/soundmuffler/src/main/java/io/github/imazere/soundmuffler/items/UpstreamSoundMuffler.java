package io.github.imazere.soundmuffler.items;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * PORT_ONLY duplicate id ({@code sound_muffler_machine}) — upstream roster consolidated onto
 * {@link Machines#SOUND_MUFFLER}.
 */
public final class UpstreamSoundMuffler {
    public static final int ITEM_COUNT = 1;

    public static final SlimefunItemId SOUND_MUFFLER = id("sound_muffler_machine");

    private UpstreamSoundMuffler() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, new SlimefunItem(SOUND_MUFFLER, "Sound Muffler (legacy id)"));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SoundMuffler.MOD_ID, path);
    }
}
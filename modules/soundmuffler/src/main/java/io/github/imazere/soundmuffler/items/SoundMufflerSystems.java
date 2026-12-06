package io.github.imazere.soundmuffler.items;

import java.util.Collections;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Catalog marker for the Bukkit packet-listener soft-id
 * {@code SOUND_MUFFLER_PACKET_LISTENER} (NeoForge uses event listeners instead).
 */
public final class SoundMufflerSystems {
    public static final SlimefunItemId SOUND_MUFFLER_PACKET_LISTENER = id("sound_muffler_packet_listener");

    private SoundMufflerSystems() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(SOUND_MUFFLER_PACKET_LISTENER, "Sound Muffler Packet Listener"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SOUND_MUFFLER_PACKET_LISTENER, RecipeType.NULL, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SoundMuffler.MOD_ID, path);
    }
}

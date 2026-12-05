package io.github.imazere.dynatech.content;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first playable DynaTech content pack into the core API + Minecraft bridge.
 */
public final class DynaContent {
    private DynaContent() {}

    public static void register(SlimefunApi api, MinecraftItemBridge bridge) {
        Materials.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
    }
}

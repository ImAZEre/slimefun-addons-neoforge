package io.github.imazere.fluffymachines.content;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first playable FluffyMachines content pack into the core API + Minecraft bridge.
 */
public final class FluffyContent {
    private FluffyContent() {}

    public static void register(SlimefunApi api, MinecraftItemBridge bridge) {
        ToolsAndMisc.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        ToolsAndMisc.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
    }
}

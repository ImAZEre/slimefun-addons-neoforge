package io.github.imazere.slimefunorechunks.content;

import io.github.imazere.slimefunorechunks.items.Machines;
import io.github.imazere.slimefunorechunks.items.Materials;
import io.github.imazere.slimefunorechunks.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-playable SlimefunOreChunks content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class SlimefunOreChunksContent {
    private SlimefunOreChunksContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        return MachineBehaviors.register(api);
    }
}

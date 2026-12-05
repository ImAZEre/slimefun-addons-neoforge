package io.github.imazere.fluffymachines.content;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.fluffymachines.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers FluffyMachines content into the core API + Minecraft bridge, and wires logical
 * machine tick/energy behaviours.
 */
public final class FluffyContent {
    private FluffyContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        ToolsAndMisc.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        ToolsAndMisc.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        return MachineBehaviors.register(api);
    }
}

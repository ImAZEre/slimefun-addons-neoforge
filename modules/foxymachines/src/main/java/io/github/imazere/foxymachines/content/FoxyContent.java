package io.github.imazere.foxymachines.content;

import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.foxymachines.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the FoxyMachines content pack into the core API + Minecraft bridge,
 * and wires logical tick/energy behaviours.
 */
public final class FoxyContent {
    private FoxyContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Gear.register(api.items(), bridge);
        Tools.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Gear.registerRecipes(api.recipes());
        Tools.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        return MachineBehaviors.register(api);
    }
}
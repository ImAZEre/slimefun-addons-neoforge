package io.github.imazere.exoticgarden.content;

import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.machines.PlantBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers ExoticGarden content into the core API + Minecraft bridge, and wires logical plant
 * growth tick behaviours.
 */
public final class ExoticContent {
    private ExoticContent() {}

    public static PlantBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Foods.registerTypes(api.recipes());
        Plants.register(api.items(), bridge);
        Foods.register(api.items(), bridge);
        Plants.registerRecipes(api.recipes());
        Foods.registerRecipes(api.recipes());
        return PlantBehaviors.register(api);
    }
}

package io.github.imazere.exoticgarden.content;

import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.exoticgarden.machines.PlantBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full ExoticGarden catalog into the core API + Minecraft bridge, and wires
 * logical plant growth / Kitchen tick behaviours.
 */
public final class ExoticContent {
    /** Expected Slimefun item count for the full catalog port. */
    public static final int CATALOG_ITEM_COUNT = 264;

    private ExoticContent() {}

    public static PlantBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Foods.registerTypes(api.recipes());
        Plants.register(api.items(), bridge);
        Trees.register(api.items(), bridge);
        MagicalPlants.register(api.items(), bridge);
        Foods.register(api.items(), bridge);
        Tools.register(api.items(), bridge);
        Plants.registerRecipes(api.recipes());
        Trees.registerRecipes(api.recipes());
        MagicalPlants.registerRecipes(api.recipes());
        Foods.registerRecipes(api.recipes());
        Tools.registerRecipes(api.recipes());
        return PlantBehaviors.register(api);
    }
}

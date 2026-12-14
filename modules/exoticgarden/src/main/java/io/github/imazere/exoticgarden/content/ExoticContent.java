package io.github.imazere.exoticgarden.content;

import io.github.imazere.exoticgarden.guide.ExoticGuide;
import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.EgBreakingGrassRecipes;
import io.github.imazere.exoticgarden.items.EgUpstreamRecipeExtras;
import io.github.imazere.exoticgarden.items.EgUpstreamRecipes;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.exoticgarden.food.ExoticFoodWiring;
import io.github.imazere.exoticgarden.listeners.ExoticListeners;
import io.github.imazere.exoticgarden.machines.PlantBehaviors;
import io.github.imazere.exoticgarden.menu.ExoticMenus;
import io.github.imazere.exoticgarden.worldgen.ExoticWorldgenWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full ExoticGarden catalog into the core API + Minecraft bridge, and wires menus,
 * guide, listeners, and plant/kitchen machine definitions.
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
        EgBreakingGrassRecipes.registerAll(api.recipes());
        EgUpstreamRecipes.registerAll(api.recipes(), api.catalog());
        EgUpstreamRecipeExtras.register(api.recipes(), api.catalog());

        ExoticMenus.register(api.menus());
        ExoticGuide.register(api.guide());
        ExoticListeners.register(api.listeners(), api.guide());
        ExoticFoodWiring.register(api);
        ExoticWorldgenWiring.register(api);

        return PlantBehaviors.register(api);
    }
}

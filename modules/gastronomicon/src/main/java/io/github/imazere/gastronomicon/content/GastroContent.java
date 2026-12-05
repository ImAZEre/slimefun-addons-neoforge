package io.github.imazere.gastronomicon.content;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Registers Gastronomicon catalog + logical tick/energy behaviours. */
public final class GastroContent {
    public static final int CATALOG_ITEM_COUNT = 191;

    private GastroContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Crops.register(api.items(), bridge);
        Tools.register(api.items(), bridge);
        Foods.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Crops.registerRecipes(api.recipes());
        Tools.registerRecipes(api.recipes());
        Foods.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());
        return MachineBehaviors.register(api);
    }
}

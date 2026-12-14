package io.github.imazere.gastronomicon.content;

import io.github.imazere.gastronomicon.crops.CropGrowthTicker;
import io.github.imazere.gastronomicon.guide.GastroGuide;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.food.GastroFoodWiring;
import io.github.imazere.gastronomicon.listeners.GastroListeners;
import io.github.imazere.gastronomicon.machines.MachineBehaviors;
import io.github.imazere.gastronomicon.menu.GastroMenus;
import io.github.imazere.gastronomicon.worldgen.GastroWorldgenWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Registers Gastronomicon catalog + logical tick/energy behaviours + menus/guide/listeners. */
public final class GastroContent {
    public static final int CATALOG_ITEM_COUNT = 294;

    private GastroContent() {}

    public static MachineBehaviors register(SlimefunApi api, MinecraftItemBridge bridge) {
        Machines.registerTypes(api.recipes());
        Materials.register(api.items(), bridge);
        Crops.register(api.items(), bridge);
        Tools.register(api.items(), bridge);
        Foods.register(api.items(), bridge);
        RemainingDishes.register(api.items(), bridge);
        Machines.register(api.items(), bridge);
        Materials.registerRecipes(api.recipes());
        Crops.registerRecipes(api.recipes());
        Tools.registerRecipes(api.recipes());
        Foods.registerRecipes(api.recipes());
        RemainingDishes.registerRecipes(api.recipes());
        Machines.registerRecipes(api.recipes());

        GastroMenus.register(api.menus());
        GastroGuide.register(api.guide());
        GastroListeners.register(api.listeners(), api.guide());
        GastroFoodWiring.register(api);
        GastroWorldgenWiring.register(api);

        api.ticker().register(new CropGrowthTicker());
        return MachineBehaviors.register(api);
    }
}

package io.github.imazere.fnamplifications.items;

import java.util.List;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** FNAmplifications machines — first playable slice. */
public final class Machines {
    public static final RecipeType SCRAP_RECYCLE_TYPE = new RecipeType(FNAmplifications.MOD_ID, "scrap_recycle");
    public static final RecipeType AMPLIFIER_TYPE = new RecipeType(FNAmplifications.MOD_ID, "amplifier");

    public static final SlimefunItemId SCRAP_RECYCLER = id("scrap_recycler");
    public static final SlimefunItemId AMPLIFIER_STATION = id("amplifier_station");
    public static final SlimefunItemId FAL_GENERATOR = id("fal_generator");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(SCRAP_RECYCLE_TYPE);
        recipes.registerType(AMPLIFIER_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(SCRAP_RECYCLER, "Scrap Recycler"));
        bridge.registerBoundMachine(items, item(AMPLIFIER_STATION, "Amplifier Station"));
        bridge.registerBoundMachine(items, item(FAL_GENERATOR, "FAL Generator"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SCRAP_RECYCLER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.SCRAP)));
        recipes.register(new SlimefunRecipe(AMPLIFIER_STATION, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.METAL_SCRAP)));
        recipes.register(new SlimefunRecipe(FAL_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.AMPLIFIER_CHIP)));
        recipes.register(new SlimefunRecipe(Materials.POWER_CRYSTAL, Machines.SCRAP_RECYCLE_TYPE, List.of(Materials.SCRAP)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FNAmplifications.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}

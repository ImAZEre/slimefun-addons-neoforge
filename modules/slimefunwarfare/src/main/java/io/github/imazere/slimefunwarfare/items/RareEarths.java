package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class RareEarths {
    public static final SlimefunItemId MONAZITE = id("monazite");
    public static final SlimefunItemId LANTHANUM_INGOT = id("lanthanum_ingot");
    public static final SlimefunItemId NEODYMIUM_INGOT = id("neodymium_ingot");
    public static final SlimefunItemId GADOLINIUM_INGOT = id("gadolinium_ingot");
    public static final SlimefunItemId TERBIUM_INGOT = id("terbium_ingot");
    public static final SlimefunItemId DYSPROSIUM_INGOT = id("dysprosium_ingot");
    public static final SlimefunItemId HOLMIUM_INGOT = id("holmium_ingot");
    public static final SlimefunItemId ERBIUM_INGOT = id("erbium_ingot");
    public static final SlimefunItemId YTTERBIUM_INGOT = id("ytterbium_ingot");
    public static final SlimefunItemId TERFENOL_D = id("terfenol_d");
    public static final SlimefunItemId TERFENOL_D_BLOCK = id("terfenol_d_block");
    public static final SlimefunItemId NDFEB_ALLOY = id("ndfeb_alloy");
    public static final SlimefunItemId NDFEB_ALLOY_BLOCK = id("ndfeb_alloy_block");

    private RareEarths() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(MONAZITE, "Monazite"));
        bridge.registerBoundItem(items, item(LANTHANUM_INGOT, "Lanthanum Ingot"));
        bridge.registerBoundItem(items, item(NEODYMIUM_INGOT, "Neodymium Ingot"));
        bridge.registerBoundItem(items, item(GADOLINIUM_INGOT, "Gadolinium Ingot"));
        bridge.registerBoundItem(items, item(TERBIUM_INGOT, "Terbium Ingot"));
        bridge.registerBoundItem(items, item(DYSPROSIUM_INGOT, "Dysprosium Ingot"));
        bridge.registerBoundItem(items, item(HOLMIUM_INGOT, "Holmium Ingot"));
        bridge.registerBoundItem(items, item(ERBIUM_INGOT, "Erbium Ingot"));
        bridge.registerBoundItem(items, item(YTTERBIUM_INGOT, "Ytterbium Ingot"));
        bridge.registerBoundItem(items, item(TERFENOL_D, "Terfenol-D"));
        bridge.registerBoundItem(items, item(TERFENOL_D_BLOCK, "Block of Terfenol-D"));
        bridge.registerBoundItem(items, item(NDFEB_ALLOY, "NdFeB Alloy"));
        // BoundBlock so nether structure placeBlock markers resolve in BuiltInRegistries.BLOCK.
        bridge.registerBoundBlock(items, item(NDFEB_ALLOY_BLOCK, "Block of NdFeB Alloy"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(MONAZITE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LANTHANUM_INGOT, Machines.ION_SEPARATOR_TYPE, List.of(MONAZITE)));
        recipes.register(new SlimefunRecipe(NEODYMIUM_INGOT, Machines.ION_SEPARATOR_TYPE, List.of(MONAZITE)));
        recipes.register(new SlimefunRecipe(GADOLINIUM_INGOT, Machines.ION_SEPARATOR_TYPE, List.of(MONAZITE)));
        recipes.register(new SlimefunRecipe(TERBIUM_INGOT, Machines.ION_SEPARATOR_TYPE, List.of(MONAZITE)));
        recipes.register(new SlimefunRecipe(DYSPROSIUM_INGOT, Machines.ION_SEPARATOR_TYPE, List.of(MONAZITE)));
        recipes.register(new SlimefunRecipe(HOLMIUM_INGOT, Machines.ION_SEPARATOR_TYPE, List.of(MONAZITE)));
        recipes.register(new SlimefunRecipe(ERBIUM_INGOT, Machines.ION_SEPARATOR_TYPE, List.of(MONAZITE)));
        recipes.register(new SlimefunRecipe(YTTERBIUM_INGOT, Machines.ION_SEPARATOR_TYPE, List.of(MONAZITE)));
        recipes.register(new SlimefunRecipe(TERFENOL_D, RecipeType.SMELTERY, List.of(TERBIUM_INGOT, GADOLINIUM_INGOT)));
        recipes.register(new SlimefunRecipe(TERFENOL_D_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TERFENOL_D)));
        recipes.register(new SlimefunRecipe(NDFEB_ALLOY, RecipeType.SMELTERY, List.of(NEODYMIUM_INGOT, Components.BORON)));
        recipes.register(new SlimefunRecipe(NDFEB_ALLOY_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(NDFEB_ALLOY)));
    }
}

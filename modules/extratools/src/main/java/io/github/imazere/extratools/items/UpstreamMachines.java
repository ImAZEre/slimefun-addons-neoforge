package io.github.imazere.extratools.items;

import java.util.List;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream ExtraTools machines from
 * https://github.com/Alessio-Colombo/ExtraTools ETItems.java.
 *
 * <p>Materials.HAMMER already matches upstream HAMMER. First-slice tool_forge stays.
 */
public final class UpstreamMachines {
    public static final int ITEM_COUNT = 7;

    public static final SlimefunItemId GOLD_TRANSMUTER = id("gold_transmuter");
    public static final SlimefunItemId ELECTRIC_COMPOSTER = id("electric_composter");
    public static final SlimefunItemId ELECTRIC_COMPOSTER_2 = id("electric_composter_2");
    public static final SlimefunItemId COBBLESTONE_GENERATOR = id("cobblestone_generator");
    public static final SlimefunItemId VAPORIZER = id("vaporizer");
    public static final SlimefunItemId CONCRETE_FACTORY = id("concrete_factory");
    public static final SlimefunItemId PULVERIZER = id("pulverizer");

    private UpstreamMachines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerMachine(bridge, items, GOLD_TRANSMUTER, "Gold Transmuter");
        registerMachine(bridge, items, ELECTRIC_COMPOSTER, "Electric Composter");
        registerMachine(bridge, items, ELECTRIC_COMPOSTER_2, "Electric Composter II");
        registerMachine(bridge, items, COBBLESTONE_GENERATOR, "Cobblestone Generator");
        registerMachine(bridge, items, VAPORIZER, "Vaporizer");
        registerMachine(bridge, items, CONCRETE_FACTORY, "Concrete Factory");
        registerMachine(bridge, items, PULVERIZER, "Pulverizer");
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId heating = catalogId(catalog, "heating_coil");
        SlimefunItemId goldDust = catalogId(catalog, "gold_dust");
        SlimefunItemId steelPlate = catalogId(catalog, "steel_plate");

        recipes.register(new SlimefunRecipe(GOLD_TRANSMUTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(goldDust, motor)));
        recipes.register(new SlimefunRecipe(ELECTRIC_COMPOSTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(heating, motor)));
        recipes.register(new SlimefunRecipe(ELECTRIC_COMPOSTER_2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ELECTRIC_COMPOSTER, motor)));
        recipes.register(new SlimefunRecipe(COBBLESTONE_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(steelPlate, motor)));
        recipes.register(new SlimefunRecipe(VAPORIZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(heating, steelPlate)));
        recipes.register(new SlimefunRecipe(CONCRETE_FACTORY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(steelPlate, heating)));
        recipes.register(new SlimefunRecipe(PULVERIZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.HAMMER, motor)));
    }

    private static void registerMachine(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId itemId, String name) {
        bridge.registerBoundMachine(items, new SlimefunItem(itemId, name));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExtraTools.MOD_ID, path);
    }
}

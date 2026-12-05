package io.github.imazere.infinityexpansion.items;

import java.util.List;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Full InfinityExpansion generators catalog (hydro / geothermal / solar / reactor).
 */
public final class Generators {
    public static final SlimefunItemId HYDRO_GENERATOR = id("hydro_generator");
    public static final SlimefunItemId REINFORCED_HYDRO_GENERATOR = id("reinforced_hydro_generator");
    public static final SlimefunItemId GEOTHERMAL_GENERATOR = id("geothermal_generator");
    public static final SlimefunItemId REINFORCED_GEOTHERMAL_GENERATOR = id("reinforced_geothermal_generator");
    public static final SlimefunItemId BASIC_PANEL = id("basic_panel");
    public static final SlimefunItemId ADVANCED_PANEL = id("advanced_panel");
    public static final SlimefunItemId CELESTIAL_PANEL = id("celestial_panel");
    public static final SlimefunItemId VOID_PANEL = id("void_panel");
    public static final SlimefunItemId INFINITE_PANEL = id("infinite_panel");
    public static final SlimefunItemId INFINITY_REACTOR = id("infinity_reactor");

    private Generators() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(HYDRO_GENERATOR, "Hydro Generator"));
        bridge.registerBoundMachine(items, item(REINFORCED_HYDRO_GENERATOR, "Reinforced Hydro Gen"));
        bridge.registerBoundMachine(items, item(GEOTHERMAL_GENERATOR, "Geothermal Generator"));
        bridge.registerBoundMachine(items, item(REINFORCED_GEOTHERMAL_GENERATOR, "Reinforced Geothermal Gen"));
        bridge.registerBoundMachine(items, item(BASIC_PANEL, "Basic Solar Panel"));
        bridge.registerBoundMachine(items, item(ADVANCED_PANEL, "Advanced Solar Panel"));
        bridge.registerBoundMachine(items, item(CELESTIAL_PANEL, "Celestial Panel"));
        bridge.registerBoundMachine(items, item(VOID_PANEL, "Void Panel"));
        bridge.registerBoundMachine(items, item(INFINITE_PANEL, "Infinity Panel"));
        bridge.registerBoundMachine(items, item(INFINITY_REACTOR, "Infinity Reactor"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                HYDRO_GENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MAGSTEEL)));
        recipes.register(new SlimefunRecipe(
                REINFORCED_HYDRO_GENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MAGSTEEL_PLATE, HYDRO_GENERATOR, Materials.TITANIUM)));
        recipes.register(new SlimefunRecipe(
                GEOTHERMAL_GENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MAGNONIUM, Materials.MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                REINFORCED_GEOTHERMAL_GENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, GEOTHERMAL_GENERATOR, Materials.ADAMANTITE)));
        recipes.register(new SlimefunRecipe(
                BASIC_PANEL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MAGSTEEL_PLATE)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_PANEL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.TITANIUM, BASIC_PANEL, Materials.TITANIUM)));
        recipes.register(new SlimefunRecipe(
                CELESTIAL_PANEL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MYTHRIL, ADVANCED_PANEL, Materials.MYTHRIL)));
        recipes.register(new SlimefunRecipe(
                VOID_PANEL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VOID_INGOT, CELESTIAL_PANEL, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITE_PANEL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, VOID_PANEL, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                INFINITY_REACTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.INFINITY_INGOT, Materials.INFINITY_CIRCUIT, Materials.INFINITY_INGOT,
                        Materials.VOID_INGOT, Materials.INFINITY_CORE, Materials.VOID_INGOT,
                        Materials.INFINITY_INGOT, Materials.INFINITY_CIRCUIT, Materials.INFINITY_INGOT)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(InfinityExpansion.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }

    private static List<SlimefunItemId> nineOf(SlimefunItemId id) {
        return List.of(id, id, id, id, id, id, id, id, id);
    }
}

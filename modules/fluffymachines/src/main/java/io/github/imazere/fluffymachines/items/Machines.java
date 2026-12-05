package io.github.imazere.fluffymachines.items;

import java.util.Collections;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice FluffyMachines placeable machines / components.
 *
 * <p>World tick / energy / inventory behaviour is not wired yet (no BlockEntity bridge in core).
 */
public final class Machines {
    public static final SlimefunItemId AUTO_CRAFTING_TABLE = id("auto_crafting_table");
    public static final SlimefunItemId WATER_SPRINKLER = id("water_sprinkler");
    public static final SlimefunItemId GENERATOR_CORE = id("generator_core");
    public static final SlimefunItemId MINI_FLUFFY_BARREL = id("mini_fluffy_barrel");

    private Machines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(AUTO_CRAFTING_TABLE, "Auto Crafting Table"));
        bridge.registerBoundBlock(items, item(WATER_SPRINKLER, "Water Sprinkler"));
        bridge.registerBoundBlock(items, item(GENERATOR_CORE, "Generator Core"));
        bridge.registerBoundBlock(items, item(MINI_FLUFFY_BARREL, "Mini Fluffy Barrel"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Crafting stubs: upstream recipes need Slimefun core motors/capacitors — TODO
        recipes.register(new SlimefunRecipe(
                AUTO_CRAFTING_TABLE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                WATER_SPRINKLER, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                GENERATOR_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                MINI_FLUFFY_BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FluffyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}

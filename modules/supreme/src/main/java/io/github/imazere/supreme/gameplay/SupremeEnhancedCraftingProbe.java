package io.github.imazere.supreme.gameplay;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.items.UpstreamSupreme;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Verifies upstream ECT paths via winning {@link RecipeRegistry#findCrafting} (no synthetic injection). */
public final class SupremeEnhancedCraftingProbe {
    private SupremeEnhancedCraftingProbe() {}

    public static boolean demonstratesWinningRecipe(SlimefunItemId result, SlimefunApi api) {
        Optional<SlimefunRecipe> recipe = winningCraft(api.recipes(), result, RecipeType.ENHANCED_CRAFTING_TABLE);
        if (recipe.isEmpty()) {
            return false;
        }
        List<LogicalItemStack> grid = craftingGrid(recipe.get());
        Optional<SlimefunRecipe> hit =
                api.recipes().findCrafting(RecipeType.ENHANCED_CRAFTING_TABLE, grid);
        return hit.isPresent() && result.equals(hit.get().result());
    }

    public static boolean isRoboticMobTechTierI(SlimefunItemId id) {
        if (!id.namespace().equals(Supreme.MOD_ID)) {
            return false;
        }
        String path = id.path();
        if (!path.endsWith("_i")) {
            return false;
        }
        return path.startsWith("acceleration_") || path.startsWith("efficiency_") || path.startsWith("cloning_");
    }

    public static Optional<SlimefunRecipe> winningCraft(
            RecipeRegistry recipes, SlimefunItemId result, RecipeType type) {
        for (SlimefunRecipe recipe : recipes.recipes()) {
            if (!result.equals(recipe.result())) {
                continue;
            }
            if (!type.equals(recipe.type())) {
                continue;
            }
            if (!recipe.result().namespace().equals(Supreme.MOD_ID)) {
                continue;
            }
            if (!UpstreamSupreme.ALL.contains(recipe.result())) {
                continue;
            }
            if (isWinning(recipes, recipe)) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    private static boolean isWinning(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (recipe.ingredients().size() != 9) {
            List<LogicalItemStack> offered = new ArrayList<>();
            for (RecipeIngredient ing : recipe.ingredients()) {
                if (!ing.isEmptySlot()) {
                    offered.add(ing.required());
                }
            }
            Optional<SlimefunRecipe> hit = recipes.findShapeless(recipe.type(), offered);
            return hit.isPresent() && hit.get().result().equals(recipe.result());
        }
        List<LogicalItemStack> grid = craftingGrid(recipe);
        Optional<SlimefunRecipe> hit = recipes.findCrafting(recipe.type(), grid);
        return hit.isPresent() && hit.get().result().equals(recipe.result());
    }

    private static List<LogicalItemStack> craftingGrid(SlimefunRecipe recipe) {
        List<LogicalItemStack> grid = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            grid.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
        }
        while (grid.size() < 9) {
            grid.add(LogicalItemStack.EMPTY);
        }
        return grid;
    }
}
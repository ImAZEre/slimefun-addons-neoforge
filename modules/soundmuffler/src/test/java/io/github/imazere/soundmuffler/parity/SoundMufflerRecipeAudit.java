package io.github.imazere.soundmuffler.parity;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** BFS obtainability for the single fillable {@link Machines#SOUND_MUFFLER}. */
final class SoundMufflerRecipeAudit {
    record Result(boolean recipeWins, boolean obtainable) {}

    private SoundMufflerRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        Optional<SlimefunRecipe> registered =
                recipes.byResult(Machines.SOUND_MUFFLER).stream().findFirst();
        boolean wins = registered.isPresent() && isWinningRecipe(recipes, registered.get());
        boolean obtainable = wins && bfsReachable(api, coreRecipeCount);
        return new Result(wins, obtainable);
    }

    private static boolean isWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (recipe.ingredients().size() != 9) {
            return false;
        }
        List<LogicalItemStack> grid = new ArrayList<>(9);
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            grid.add(logical(ingredient));
        }
        return recipes.findCrafting(recipe.type(), grid)
                .map(hit -> hit.result().equals(recipe.result()))
                .orElse(false);
    }

    private static boolean bfsReachable(SlimefunApi api, int ignoredCoreRecipeCount) {
        Set<SlimefunItemId> have = new LinkedHashSet<>();
        have.add(SlimefunItemId.parse("minecraft:white_wool"));
        for (var entry : api.catalog().entries()) {
            have.add(entry.id());
        }

        List<SlimefunRecipe> all = api.recipes().recipes();
        boolean changed = true;
        while (changed) {
            changed = false;
            for (SlimefunRecipe recipe : all) {
                if (recipe.type() == RecipeType.NULL) {
                    continue;
                }
                if (have.contains(recipe.result())) {
                    continue;
                }
                if (inputsSatisfied(recipe, have)) {
                    have.add(recipe.result());
                    changed = true;
                }
            }
        }
        return have.contains(Machines.SOUND_MUFFLER);
    }

    private static boolean inputsSatisfied(SlimefunRecipe recipe, Set<SlimefunItemId> have) {
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient.isEmptySlot()) {
                continue;
            }
            Optional<SlimefunItemId> id = ingredient.slimefunId();
            if (id.isPresent()) {
                if (!have.contains(id.get())) {
                    return false;
                }
                continue;
            }
            String vanilla = ingredient.vanillaItemId().orElse(null);
            if (vanilla != null && !have.contains(SlimefunItemId.parse(vanilla))) {
                return false;
            }
        }
        return true;
    }

    private static LogicalItemStack logical(RecipeIngredient ingredient) {
        if (ingredient == RecipeIngredient.EMPTY_SLOT) {
            return LogicalItemStack.EMPTY;
        }
        return ingredient
                .slimefunId()
                .map(id -> LogicalItemStack.ofSlimefun(id, 1))
                .orElseGet(() -> LogicalItemStack.ofVanilla(
                        ingredient.vanillaItemId().orElseThrow(), 1));
    }
}
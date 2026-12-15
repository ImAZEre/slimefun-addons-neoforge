package io.github.imazere.infinityexpansion.recipe;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** 9-slot shaped grids for {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry#findCrafting}. */
public final class IeRecipeShapes {
    private IeRecipeShapes() {}

    public static List<RecipeIngredient> fill3x3(SlimefunItemId id) {
        RecipeIngredient ing = RecipeIngredient.ofSlimefun(id);
        return List.of(ing, ing, ing, ing, ing, ing, ing, ing, ing);
    }

    public static List<RecipeIngredient> fill3x3Vanilla(String itemId) {
        RecipeIngredient ing = RecipeIngredient.ofVanilla(itemId, 1);
        return List.of(ing, ing, ing, ing, ing, ing, ing, ing, ing);
    }

    public static List<RecipeIngredient> shaped3x3(
            SlimefunItemId a,
            SlimefunItemId b,
            SlimefunItemId c,
            SlimefunItemId d,
            SlimefunItemId e,
            SlimefunItemId f,
            SlimefunItemId g,
            SlimefunItemId h,
            SlimefunItemId i) {
        return List.of(
                RecipeIngredient.ofSlimefun(a),
                RecipeIngredient.ofSlimefun(b),
                RecipeIngredient.ofSlimefun(c),
                RecipeIngredient.ofSlimefun(d),
                RecipeIngredient.ofSlimefun(e),
                RecipeIngredient.ofSlimefun(f),
                RecipeIngredient.ofSlimefun(g),
                RecipeIngredient.ofSlimefun(h),
                RecipeIngredient.ofSlimefun(i));
    }

    /** Center row of a 3×3 grid (common upstream 3-ingredient ECT layout). */
    public static List<RecipeIngredient> centerRow(SlimefunItemId left, SlimefunItemId center, SlimefunItemId right) {
        return List.of(
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(left),
                RecipeIngredient.ofSlimefun(center),
                RecipeIngredient.ofSlimefun(right),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT);
    }

    public static List<RecipeIngredient> centerRowVanilla(String left, String center, String right) {
        return List.of(
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla(left, 1),
                RecipeIngredient.ofVanilla(center, 1),
                RecipeIngredient.ofVanilla(right, 1),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT);
    }

    public static List<RecipeIngredient> shaped3x3Empty(SlimefunItemId... cornersAndCenter) {
        if (cornersAndCenter.length != 9) {
            throw new IllegalArgumentException("expected 9 slots");
        }
        List<RecipeIngredient> grid = new ArrayList<>(9);
        for (SlimefunItemId slot : cornersAndCenter) {
            grid.add(slot == null ? RecipeIngredient.EMPTY_SLOT : RecipeIngredient.ofSlimefun(slot));
        }
        return List.copyOf(grid);
    }
}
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

    /** 6×6 forge grid with a single ingredient in the center cell (index 21). */
    public static List<RecipeIngredient> forge6x6Center(SlimefunItemId center) {
        java.util.ArrayList<RecipeIngredient> grid = new java.util.ArrayList<>(36);
        for (int i = 0; i < 36; i++) {
            grid.add(RecipeIngredient.EMPTY_SLOT);
        }
        grid.set(21, RecipeIngredient.ofSlimefun(center));
        return List.copyOf(grid);
    }

    /** 6×6 ring of {@code ring} around {@code core} (upstream infinity forge layout). */
    public static List<RecipeIngredient> forge6x6Ring(SlimefunItemId ring, SlimefunItemId core) {
        java.util.ArrayList<RecipeIngredient> grid = new java.util.ArrayList<>(36);
        for (int i = 0; i < 36; i++) {
            int row = i / 6;
            int col = i % 6;
            boolean border = row == 0 || row == 5 || col == 0 || col == 5;
            boolean center = row >= 2 && row <= 3 && col >= 2 && col <= 3;
            if (center) {
                grid.add(RecipeIngredient.ofSlimefun(core));
            } else if (border) {
                grid.add(RecipeIngredient.ofSlimefun(ring));
            } else {
                grid.add(RecipeIngredient.EMPTY_SLOT);
            }
        }
        return List.copyOf(grid);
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
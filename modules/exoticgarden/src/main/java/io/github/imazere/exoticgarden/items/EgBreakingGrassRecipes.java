package io.github.imazere.exoticgarden.items;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Matcher-distinct {@link Foods#BREAKING_GRASS} grids: upstream uses weighted drops from one grass
 * break; the port assigns a unique (slot, vanilla grass block) pair per bush/sapling so
 * {@code RecipeRegistry.findCrafting} does not shadow siblings. Survival obtainability uses
 * {@link io.github.imazere.exoticgarden.world.EgBreakingGrassLoot} (runtime drops) plus the same
 * grids for matcher identity.
 */
public final class EgBreakingGrassRecipes {
    private static final String[] GRASS_BLOCKS = {
        "minecraft:short_grass",
        "minecraft:tall_grass",
        "minecraft:fern",
        "minecraft:large_fern"
    };

    private EgBreakingGrassRecipes() {}

    public static void registerAll(RecipeRegistry recipes) {
        List<SlimefunItemId> drops = new ArrayList<>();
        drops.addAll(Plants.ALL_BUSHES);
        drops.addAll(Trees.ALL_SAPLINGS);
        drops.add(Tools.GRASS_SEEDS);

        int variant = 0;
        for (int i = 0; i < drops.size(); i++) {
            int slot = i % 9;
            String block = GRASS_BLOCKS[variant];
            if (slot == 8) {
                variant = (variant + 1) % GRASS_BLOCKS.length;
            }
            recipes.register(SlimefunRecipe.ofIngredients(
                    drops.get(i),
                    Foods.BREAKING_GRASS,
                    grassGrid(slot, block)));
        }
    }

    private static List<RecipeIngredient> grassGrid(int grassSlot, String grassBlock) {
        List<RecipeIngredient> grid = new ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            if (i == grassSlot) {
                grid.add(RecipeIngredient.ofVanilla(grassBlock));
            } else {
                grid.add(RecipeIngredient.EMPTY_SLOT);
            }
        }
        return grid;
    }
}
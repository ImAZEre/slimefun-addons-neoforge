package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** NULL guide recipes for mutation tier {@code _i} (real craft is {@link SupremeTechMutationRecipes}). */
public final class SupremeMobTechMutationDisplays {
    private SupremeMobTechMutationDisplays() {}

    public static void register(RecipeRegistry recipes) {
        display(recipes, SupremeMobTech.MT_BerserkBeeI);
        display(recipes, SupremeMobTech.MT_IntelligenceBeeI);
        display(recipes, SupremeMobTech.MT_LuckBeeI);
        display(recipes, SupremeMobTech.MT_BerserkGolemI);
        display(recipes, SupremeMobTech.MT_IntelligenceGolemI);
        display(recipes, SupremeMobTech.MT_LockGolemI);
        display(recipes, SupremeMobTech.MT_BerserkZombieI);
        display(recipes, SupremeMobTech.MT_IntelligenceZombieI);
        display(recipes, SupremeMobTech.MT_LuckZombieI);
    }

    private static void display(RecipeRegistry recipes, SlimefunItemId tierI) {
        recipes.register(new SlimefunRecipe(tierI, RecipeType.NULL, List.of(Machines.TECH_MUTATION_I)));
    }
}
package io.github.imazere.galactifun.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** BFS survival reachability for galactifun recipes. */
public final class GalRecipeReachability {
    private static final Set<String> VANILLA_STARTERS =
            Set.of(
                    "minecraft:redstone_block",
                    "minecraft:diamond_block",
                    "minecraft:lapis_block",
                    "minecraft:glowstone",
                    "minecraft:creeper_head",
                    "minecraft:iron_block",
                    "minecraft:obsidian",
                    "minecraft:ender_pearl",
                    "minecraft:lava_bucket",
                    "minecraft:iron_trapdoor",
                    "minecraft:prismarine_crystals",
                    "minecraft:sticky_piston",
                    "minecraft:observer");

    private GalRecipeReachability() {}

    public static ReachabilityResult analyze(SlimefunApi api, Set<SlimefunItemId> seeds) {
        Set<SlimefunItemId> reachable = new HashSet<>(seeds);
        boolean changed = true;
        while (changed) {
            changed = false;
            for (SlimefunRecipe recipe : api.recipes().recipes()) {
                if (recipe.type() == RecipeType.NULL
                        || recipe.type().equals(io.github.imazere.galactifun.items.Machines.WORLD_GEN_TYPE)
                        || recipe.type().equals(io.github.imazere.galactifun.items.Machines.ALIEN_DROP_TYPE)) {
                    continue;
                }
                if (!ingredientsReachable(api, recipe, reachable)) {
                    continue;
                }
                SlimefunItemId result = recipe.result();
                if (api.items().contains(result) && reachable.add(result)) {
                    changed = true;
                }
            }
        }
        return new ReachabilityResult(Set.copyOf(reachable));
    }

    private static boolean ingredientsReachable(
            SlimefunApi api, SlimefunRecipe recipe, Set<SlimefunItemId> reachable) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            LogicalItemStack stack = stackForIngredient(ingredient, reachable);
            if (stack == null) {
                return false;
            }
            offered.add(stack);
        }
        var recipes = api.recipes();
        if (recipe.ingredients().size() == 9) {
            return recipes.findCrafting(recipe.type(), offered).filter(r -> r == recipe).isPresent();
        }
        return recipes.findShapeless(recipe.type(), offered).filter(r -> r == recipe).isPresent();
    }

    private static LogicalItemStack stackForIngredient(RecipeIngredient ingredient, Set<SlimefunItemId> reachable) {
        var slimefun = ingredient.slimefunId();
        if (slimefun.isPresent() && reachable.contains(slimefun.get())) {
            return LogicalItemStack.ofSlimefun(slimefun.get(), ingredient.count());
        }
        var vanilla = ingredient.vanillaItemId();
        if (vanilla.isPresent() && VANILLA_STARTERS.contains(vanilla.get())) {
            return LogicalItemStack.ofVanilla(vanilla.get(), ingredient.count());
        }
        return null;
    }

    public record ReachabilityResult(Set<SlimefunItemId> reachableIds) {}
}
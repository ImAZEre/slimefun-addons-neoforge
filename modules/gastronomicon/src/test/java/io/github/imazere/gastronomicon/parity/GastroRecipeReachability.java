package io.github.imazere.gastronomicon.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.gastronomicon.recipe.GastroRecipeMatching;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.gastronomicon.world.GastroObtainability;

/**
 * Survival reachability over shapeless recipes using core {@link RecipeMatcher} ingredient rules.
 */
public final class GastroRecipeReachability {
    private static final Set<String> VANILLA_STARTERS =
            Set.of(
                    "minecraft:wheat",
                    "minecraft:stick",
                    "minecraft:oak_planks",
                    "minecraft:oak_slab",
                    "minecraft:oak_fence",
                    "minecraft:iron_nugget",
                    "minecraft:iron_bars",
                    "minecraft:iron_trapdoor",
                    "minecraft:iron_block",
                    "minecraft:bucket",
                    "minecraft:bowl",
                    "minecraft:hopper",
                    "minecraft:barrel",
                    "minecraft:crafting_table",
                    "minecraft:dispenser",
                    "minecraft:blast_furnace",
                    "minecraft:andesite_slab",
                    "minecraft:polished_granite",
                    "minecraft:heavy_weighted_pressure_plate",
                    "minecraft:milk_bucket",
                    "minecraft:sugar",
                    "minecraft:glass_bottle",
                    "minecraft:bricks",
                    "minecraft:iron_ingot",
                    "minecraft:gold_ingot",
                    "minecraft:copper_ingot",
                    "minecraft:redstone",
                    "minecraft:coal",
                    "minecraft:flint",
                    "minecraft:clay_ball",
                    "minecraft:obsidian",
                    "minecraft:ender_pearl",
                    "minecraft:blaze_rod",
                    "minecraft:nether_star",
                    "minecraft:egg",
                    "minecraft:bread",
                    "minecraft:apple",
                    "minecraft:carrot",
                    "minecraft:potato",
                    "minecraft:beetroot",
                    "minecraft:kelp",
                    "minecraft:dried_kelp",
                    "minecraft:porkchop",
                    "minecraft:beef",
                    "minecraft:chicken",
                    "minecraft:mutton",
                    "minecraft:cod",
                    "minecraft:salmon",
                    "minecraft:cooked_porkchop",
                    "minecraft:cooked_beef",
                    "minecraft:water_bucket",
                    "minecraft:ink_sac",
                    "minecraft:glow_ink_sac",
                    "minecraft:cocoa_beans",
                    "minecraft:chorus_fruit",
                    "minecraft:ice",
                    "minecraft:honey_bottle",
                    "minecraft:melon_slice",
                    "minecraft:pink_dye");

    private GastroRecipeReachability() {}

    public static ReachabilityResult analyze(
            SlimefunApi api, Set<SlimefunItemId> gastroRegistered, Set<SlimefunItemId> worldSources) {
        return analyze(api, gastroRegistered, worldSources, true);
    }

    public static ReachabilityResult analyzeHonest(
            SlimefunApi api, Set<SlimefunItemId> gastroRegistered, Set<SlimefunItemId> worldSources) {
        return analyze(api, gastroRegistered, worldSources, false);
    }

    public static ReachabilityResult analyze(
            SlimefunApi api,
            Set<SlimefunItemId> gastroRegistered,
            Set<SlimefunItemId> worldSources,
            boolean seedPassiveMachineLoot) {
        Set<SlimefunItemId> reachable = new HashSet<>(worldSources);
        if (seedPassiveMachineLoot) {
            reachable.addAll(GastroObtainability.workstationSlimefunLoot());
        }
        reachable.addAll(GastroObtainability.expandPlantHarvest(reachable));
        boolean changed = true;
        while (changed) {
            changed = false;
            RecipeRegistry registry = api.recipes();
            for (SlimefunRecipe recipe : registry.recipes()) {
                if (recipe.type() == RecipeType.NULL) {
                    continue;
                }
                if (!ingredientsReachable(recipe, reachable)) {
                    continue;
                }
                SlimefunItemId result = recipe.result();
                if (api.items().contains(result) && reachable.add(result)) {
                    changed = true;
                }
            }
            Set<SlimefunItemId> harvested = GastroObtainability.expandPlantHarvest(reachable);
            if (reachable.addAll(harvested)) {
                changed = true;
            }
        }

        int full = 0;
        int missing = 0;
        for (SlimefunItemId id : gastroRegistered) {
            if (reachable.contains(id)) {
                full++;
            } else {
                missing++;
            }
        }
        return new ReachabilityResult(full, 0, missing, Set.copyOf(reachable));
    }

    private static boolean ingredientsReachable(SlimefunRecipe recipe, Set<SlimefunItemId> reachable) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            LogicalItemStack stack = stackForIngredient(ingredient, reachable);
            if (stack == null) {
                return false;
            }
            offered.add(stack);
        }
        if (recipe.ingredients().size() == 9) {
            return RecipeMatcher.matchesShaped(recipe, offered);
        }
        return RecipeMatcher.matchesShapeless(recipe, offered);
    }

    private static LogicalItemStack stackForIngredient(RecipeIngredient ingredient, Set<SlimefunItemId> reachable) {
        if (ingredient.isEmptySlot()) {
            return LogicalItemStack.EMPTY;
        }
        var slimefun = ingredient.slimefunId();
        if (slimefun.isPresent() && reachable.contains(slimefun.get())) {
            return LogicalItemStack.ofSlimefun(slimefun.get(), ingredient.count());
        }
        var vanilla = ingredient.vanillaItemId();
        if (vanilla.isPresent()) {
            return LogicalItemStack.ofVanilla(vanilla.get(), ingredient.count());
        }
        return null;
    }

    public record ReachabilityResult(int full, int partial, int missing, Set<SlimefunItemId> reachableIds) {}

    public static boolean menuRecipeMatches(RecipeRegistry recipes, RecipeType type, List<LogicalItemStack> offered) {
        return GastroRecipeMatching.findStationRecipe(recipes, type, offered).isPresent();
    }
}
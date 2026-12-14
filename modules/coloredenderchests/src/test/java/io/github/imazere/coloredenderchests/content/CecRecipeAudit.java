package io.github.imazere.coloredenderchests.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.coloredenderchests.items.Materials;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict parity counters for colored ender chest altar matching and survival obtainability. */
final class CecRecipeAudit {
    record Result(
            int smallWinning,
            int bigWinning,
            int smallShadowed,
            int bigShadowed,
            int smallObtainable,
            int bigObtainable,
            List<SlimefunItemId> shadowedSmall,
            List<SlimefunItemId> unobtainableSmall,
            List<SlimefunItemId> unobtainableBig) {}

    private CecRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();

        int smallWinning = 0;
        int bigWinning = 0;
        List<SlimefunItemId> shadowedSmall = new ArrayList<>();
        List<SlimefunItemId> shadowedBig = new ArrayList<>();
        List<Edge> edges = new ArrayList<>();

        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            SlimefunItemId result = recipe.result();
            if (!result.namespace().equals(ColoredEnderChests.MOD_ID) || isPortOnly(result)) {
                continue;
            }
            boolean winning = isWinningRecipe(recipes, recipe);
            if (result.path().startsWith("colored_ender_chest_small_")) {
                if (winning) {
                    smallWinning++;
                } else {
                    shadowedSmall.add(result);
                }
            } else if (result.path().startsWith("colored_ender_chest_big_")) {
                if (winning) {
                    bigWinning++;
                } else {
                    shadowedBig.add(result);
                }
            }
            if (!winning) {
                continue;
            }
            List<SlimefunItemId> inputs = new ArrayList<>();
            recipe.ingredients().forEach(ing -> ing.slimefunId().ifPresent(inputs::add));
            edges.add(new Edge(inputs, result));
        }

        Set<SlimefunItemId> have = new LinkedHashSet<>();
        boolean changed = true;
        while (changed) {
            changed = false;
            for (Edge edge : edges) {
                if (have.contains(edge.output)) {
                    continue;
                }
                boolean ok = true;
                for (SlimefunItemId input : edge.inputs) {
                    if (input.namespace().equals(ColoredEnderChests.MOD_ID) && !have.contains(input)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    have.add(edge.output);
                    changed = true;
                }
            }
        }

        List<SlimefunItemId> unobtainableSmall = new ArrayList<>();
        List<SlimefunItemId> unobtainableBig = new ArrayList<>();
        for (int c1 = 0; c1 < UpstreamColoredChests.COLOR_COUNT; c1++) {
            for (int c2 = 0; c2 < UpstreamColoredChests.COLOR_COUNT; c2++) {
                for (int c3 = 0; c3 < UpstreamColoredChests.COLOR_COUNT; c3++) {
                    SlimefunItemId small = UpstreamColoredChests.small(c1, c2, c3);
                    SlimefunItemId big = UpstreamColoredChests.big(c1, c2, c3);
                    if (!have.contains(small)) {
                        unobtainableSmall.add(small);
                    }
                    if (!have.contains(big)) {
                        unobtainableBig.add(big);
                    }
                }
            }
        }

        return new Result(
                smallWinning,
                bigWinning,
                shadowedSmall.size(),
                shadowedBig.size(),
                UpstreamColoredChests.COMBOS - unobtainableSmall.size(),
                UpstreamColoredChests.COMBOS - unobtainableBig.size(),
                shadowedSmall,
                unobtainableSmall,
                unobtainableBig);
    }

    private static boolean isPortOnly(SlimefunItemId id) {
        String path = id.path();
        return path.equals(Materials.ENDER_CHEST_FRAME.path())
                || path.equals(Materials.COLOR_MATRIX.path())
                || path.equals(Materials.LINKED_PEARL.path())
                || path.equals(Machines.WHITE_ENDER_CHEST.path())
                || path.equals(Machines.RED_ENDER_CHEST.path())
                || path.equals(Machines.BLUE_ENDER_CHEST.path())
                || path.equals(Machines.GREEN_ENDER_CHEST.path())
                || path.equals(Machines.ENDER_CHEST_LINKER.path());
    }

    private static boolean isWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            offered.add(ing.required());
        }
        List<LogicalItemStack> grid = offered;
        if (recipe.ingredients().size() == 9) {
            grid = new ArrayList<>();
            for (RecipeIngredient ing : recipe.ingredients()) {
                grid.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
            }
        }
        Optional<SlimefunRecipe> hit = recipe.ingredients().size() == 9
                ? recipes.findCrafting(recipe.type(), grid)
                : recipes.findShapeless(recipe.type(), offered);
        return hit.isPresent() && hit.get() == recipe;
    }

    private record Edge(List<SlimefunItemId> inputs, SlimefunItemId output) {}
}
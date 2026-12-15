package io.github.imazere.simpleutils.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** RecipeMatcher + obtainability for the frozen upstream 4-id bar. */
public final class SimpleUtilsRecipeAudit {
    public static final List<SlimefunItemId> UPSTREAM_BAR = List.of(
            UpstreamUtils.SIMPLE_WRENCH,
            UpstreamUtils.SIMPLE_SIEVE,
            UpstreamUtils.SIMPLE_ELEVATOR,
            UpstreamUtils.SIMPLE_WORKBENCH);

    public record Result(List<SlimefunItemId> shadowed, List<SlimefunItemId> unobtainable) {}

    private SimpleUtilsRecipeAudit() {}

    public static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();
        List<SlimefunItemId> shadowed = new ArrayList<>();
        List<Edge> edges = new ArrayList<>();

        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(SimpleUtils.MOD_ID)) {
                continue;
            }
            if (!UPSTREAM_BAR.contains(recipe.result())) {
                continue;
            }
            boolean winning = isWinningRecipe(recipes, recipe);
            if (!winning) {
                shadowed.add(recipe.result());
            } else {
                edges.add(edgeFrom(recipe));
            }
        }

        Set<SlimefunItemId> have = new LinkedHashSet<>();
        boolean changed = true;
        while (changed) {
            changed = false;
            for (Edge edge : edges) {
                if (have.contains(edge.output)) {
                    continue;
                }
                if (!inputsSatisfied(edge, have)) {
                    continue;
                }
                have.add(edge.output);
                changed = true;
            }
        }

        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (SlimefunItemId id : UPSTREAM_BAR) {
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }
        return new Result(List.copyOf(shadowed), List.copyOf(unobtainable));
    }

    public static boolean isWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            offered.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
        }
        Optional<SlimefunRecipe> hit;
        if (recipe.ingredients().size() == 9) {
            hit = recipes.findCrafting(recipe.type(), offered);
        } else {
            List<LogicalItemStack> shapeless = new ArrayList<>();
            for (RecipeIngredient ing : recipe.ingredients()) {
                if (!ing.isEmptySlot()) {
                    shapeless.add(ing.required());
                }
            }
            hit = recipes.findShapeless(recipe.type(), shapeless);
        }
        return hit.isPresent() && hit.get() == recipe;
    }

    private static boolean inputsSatisfied(Edge edge, Set<SlimefunItemId> have) {
        for (SlimefunItemId input : edge.inputs) {
            if (input.namespace().equals("slimefun")) {
                continue;
            }
            if (input.namespace().equals(SimpleUtils.MOD_ID) && !have.contains(input)) {
                return false;
            }
        }
        return true;
    }

    private static Edge edgeFrom(SlimefunRecipe recipe) {
        List<SlimefunItemId> inputs = new ArrayList<>();
        recipe.ingredients().forEach(ing -> ing.slimefunId().ifPresent(inputs::add));
        return new Edge(inputs, recipe.result());
    }

    private record Edge(List<SlimefunItemId> inputs, SlimefunItemId output) {}
}
package io.github.imazere.extratools.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.extratools.guide.ExtraToolsGuide;
import io.github.imazere.extratools.items.Machines;
import io.github.imazere.extratools.items.Materials;
import io.github.imazere.extratools.items.UpstreamMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict parity: RecipeMatcher identity + survival obtainability for upstream mechanics roster. */
final class ExtraToolsRecipeAudit {
    static final int MECHANICS_ROSTER = 8;

    static final List<SlimefunItemId> MECHANICS_IDS = List.of(
            Materials.HAMMER,
            UpstreamMachines.GOLD_TRANSMUTER,
            UpstreamMachines.ELECTRIC_COMPOSTER,
            UpstreamMachines.ELECTRIC_COMPOSTER_2,
            UpstreamMachines.COBBLESTONE_GENERATOR,
            UpstreamMachines.VAPORIZER,
            UpstreamMachines.CONCRETE_FACTORY,
            UpstreamMachines.PULVERIZER);

    record Result(
            int shadowedMechanicsRecipes,
            int mechanicsObtainable,
            List<SlimefunItemId> shadowedMechanics,
            List<SlimefunItemId> unobtainableMechanics) {}

    private ExtraToolsRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();

        List<SlimefunItemId> shadowedMechanics = new ArrayList<>();
        List<Edge> edges = new ArrayList<>();

        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(ExtraTools.MOD_ID)) {
                continue;
            }
            boolean winning = isWinningRecipe(recipes, recipe);
            if (MECHANICS_IDS.contains(recipe.result()) && !winning) {
                shadowedMechanics.add(recipe.result());
            }
            if (winning) {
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
        for (SlimefunItemId mechanicsId : MECHANICS_IDS) {
            if (!have.contains(mechanicsId)) {
                unobtainable.add(mechanicsId);
            }
        }

        return new Result(
                shadowedMechanics.size(),
                MECHANICS_ROSTER - unobtainable.size(),
                List.copyOf(shadowedMechanics),
                List.copyOf(unobtainable));
    }

    static boolean isPortOnly(SlimefunItemId id) {
        if (!id.namespace().equals(ExtraTools.MOD_ID)) {
            return false;
        }
        if (MECHANICS_IDS.contains(id)) {
            return false;
        }
        String path = id.path();
        return path.startsWith("guide_")
                || path.equals("research_basics")
                || path.equals("research_upstream")
                || path.equals("tool_forge")
                || path.equals("reinforced_handle")
                || path.equals("tool_alloy")
                || path.equals("excavator_head")
                || path.equals("lumber_axe_blade")
                || path.equals("hammer_core")
                || path.equals("vein_pickaxe")
                || path.equals("lumber_axe")
                || path.equals("excavator")
                || ExtraToolsGuide.RESEARCH_HAMMER.path().equals(path)
                || isMachineResearch(path);
    }

    private static boolean isMachineResearch(String path) {
        return path.equals("gold_transmuter")
                || path.equals("electric_composter")
                || path.equals("electric_composter_2")
                || path.equals("cobblestone_generator")
                || path.equals("vaporizer")
                || path.equals("concrete_factory")
                || path.equals("pulverizer");
    }

    private static boolean inputsSatisfied(Edge edge, Set<SlimefunItemId> have) {
        if (edge.station != null
                && edge.station.namespace().equals(ExtraTools.MOD_ID)
                && !have.contains(edge.station)) {
            return false;
        }
        for (SlimefunItemId input : edge.inputs) {
            if (input.namespace().equals(ExtraTools.MOD_ID) && !have.contains(input)) {
                return false;
            }
        }
        return true;
    }

    private static Edge edgeFrom(SlimefunRecipe recipe) {
        List<SlimefunItemId> inputs = new ArrayList<>();
        recipe.ingredients().forEach(ing -> ing.slimefunId().ifPresent(inputs::add));
        return new Edge(inputs, stationFor(recipe.type()), recipe.result());
    }

    private static SlimefunItemId stationFor(RecipeType type) {
        if (RecipeType.MAGIC_WORKBENCH.equals(type)) {
            return SlimefunItemId.parse("slimefun:magic_workbench");
        }
        if (Machines.TOOL_FORGE_TYPE.equals(type)) {
            return Machines.TOOL_FORGE;
        }
        return null;
    }

    static boolean isWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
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

    private record Edge(List<SlimefunItemId> inputs, SlimefunItemId station, SlimefunItemId output) {}
}
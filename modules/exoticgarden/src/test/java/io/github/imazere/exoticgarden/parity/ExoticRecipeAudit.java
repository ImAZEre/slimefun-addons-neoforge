package io.github.imazere.exoticgarden.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.guide.ExoticGuide;
import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.UpstreamExoticGarden;
import io.github.imazere.exoticgarden.world.ExoticObtainability;
import io.github.imazere.exoticgarden.world.ExoticSurvivalSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict parity: {@link RecipeRegistry#findCrafting} identity + survival obtainability. */
public final class ExoticRecipeAudit {
    record Snapshot(
            int shadowedRecipes,
            int winningRecipes,
            int obtainableStacks,
            int rosterStacks,
            int full,
            int partial,
            int missing,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> partialIds,
            List<SlimefunItemId> missingIds) {

        String summary() {
            return "FULL="
                    + full
                    + " PARTIAL="
                    + partial
                    + " MISSING="
                    + missing
                    + " shadowed="
                    + shadowedRecipes
                    + " obtainable="
                    + obtainableStacks
                    + "/"
                    + rosterStacks;
        }
    }

    private ExoticRecipeAudit() {}

    static Snapshot analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();

        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        Set<SlimefunItemId> winning = new LinkedHashSet<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(ExoticGarden.MOD_ID)) {
                continue;
            }
            if (isWinningRecipe(recipes, recipe)) {
                winning.add(recipe.result());
            } else if (!recipe.ingredients().isEmpty()) {
                shadowedResults.add(recipe.result());
            }
        }

        Set<SlimefunItemId> have = new HashSet<>(ExoticSurvivalSources.wildBootstrap());
        have = new HashSet<>(ExoticObtainability.expandHarvest(have));
        have.addAll(vanillaSlimefunStarters(api));

        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = coreRecipeCount; i < all.size(); i++) {
                SlimefunRecipe recipe = all.get(i);
                if (!recipe.result().namespace().equals(ExoticGarden.MOD_ID)) {
                    continue;
                }
                if (!isWinningRecipe(recipes, recipe)) {
                    continue;
                }
                if (have.contains(recipe.result())) {
                    continue;
                }
                if (ingredientsReachable(recipe, have)) {
                    have.add(recipe.result());
                    changed = true;
                }
            }
            have = new HashSet<>(ExoticObtainability.expandHarvest(have));
        }

        Set<SlimefunItemId> roster = rosterStackIds(api);
        List<SlimefunItemId> missing = new ArrayList<>();
        List<SlimefunItemId> partial = new ArrayList<>();
        int full = 0;
        for (SlimefunItemId id : fillableUnits(api)) {
            boolean survival = have.contains(id) || isMetaUnit(api, id);
            boolean matcher = matcherOk(recipes, id, winning);
            if (!survival) {
                missing.add(id);
            } else if (!matcher) {
                partial.add(id);
            } else {
                full++;
            }
        }
        int obtainableStacks = roster.size() - missing.size();
        return new Snapshot(
                shadowedResults.size(),
                winning.size(),
                obtainableStacks,
                roster.size(),
                full,
                partial.size(),
                missing.size(),
                shadowedResults,
                partial,
                missing);
    }

    private static Set<SlimefunItemId> rosterStackIds(SlimefunApi api) {
        Set<SlimefunItemId> roster = new LinkedHashSet<>();
        api.items()
                .all()
                .forEach(item -> {
                    SlimefunItemId id = item.getId();
                    if (ExoticGarden.MOD_ID.equals(id.namespace()) && !isPortOnly(id)) {
                        roster.add(id);
                    }
                });
        return roster;
    }

    private static List<SlimefunItemId> fillableUnits(SlimefunApi api) {
        List<SlimefunItemId> units = new ArrayList<>(rosterStackIds(api));
        for (var type : List.of(
                Foods.HARVEST_BUSH,
                Foods.HARVEST_TREE,
                Foods.BREAKING_GRASS,
                Foods.JUICER,
                Foods.KITCHEN)) {
            units.add(SlimefunItemId.parse(type.id()));
        }
        units.add(ExoticGuide.RESEARCH_KITCHEN);
        units.add(ExoticGuide.RESEARCH_MAGICAL);
        return units;
    }

    private static boolean isMetaUnit(SlimefunApi api, SlimefunItemId id) {
        if (api.recipes().getType(id.toString()).isPresent()) {
            return true;
        }
        return api.guide().researches().get(id).isPresent();
    }

    private static boolean matcherOk(
            RecipeRegistry recipes, SlimefunItemId id, Set<SlimefunItemId> winning) {
        if (recipes.getType(id.toString()).isPresent()
                || apiRecipeTypePath(id)
                || id.equals(ExoticGuide.RESEARCH_KITCHEN)
                || id.equals(ExoticGuide.RESEARCH_MAGICAL)) {
            return true;
        }
        Optional<SlimefunRecipe> recipe =
                recipes.recipes().stream().filter(r -> r.result().equals(id)).findFirst();
        if (recipe.isEmpty()) {
            return true;
        }
        if (recipe.get().ingredients().isEmpty()) {
            return false;
        }
        return winning.contains(id);
    }

    private static boolean isPortOnly(SlimefunItemId id) {
        return id.path().startsWith("guide_");
    }

    private static boolean apiRecipeTypePath(SlimefunItemId id) {
        if (!ExoticGarden.MOD_ID.equals(id.namespace())) {
            return false;
        }
        return switch (id.path()) {
            case "harvest_bush", "harvest_tree", "breaking_grass", "juicer", "kitchen" -> true;
            default -> false;
        };
    }

    private static Set<SlimefunItemId> vanillaSlimefunStarters(SlimefunApi api) {
        Set<SlimefunItemId> starters = new HashSet<>();
        api.catalog().entries().forEach(entry -> starters.add(entry.id()));
        return starters;
    }

    private static boolean ingredientsReachable(SlimefunRecipe recipe, Set<SlimefunItemId> have) {
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient.isEmptySlot()) {
                continue;
            }
            Optional<SlimefunItemId> slimefun = ingredient.slimefunId();
            if (slimefun.isPresent()
                    && slimefun.get().namespace().equals(ExoticGarden.MOD_ID)
                    && !have.contains(slimefun.get())) {
                return false;
            }
        }
        return true;
    }

    private static boolean isWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            offered.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
        }
        if (recipe.ingredients().isEmpty()) {
            return false;
        }
        Optional<SlimefunRecipe> hit = recipe.ingredients().size() == 9
                ? recipes.findCrafting(recipe.type(), offered)
                : recipes.findShapeless(recipe.type(), offered);
        return hit.isPresent() && hit.get().result().equals(recipe.result());
    }
}
package io.github.imazere.gastronomicon.items;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Hidden upstream {@code GN_PERFECT_*} stacks (one per edible gastro food). */
public final class GastroPerfectFoods {
    public static final String PERFECT_PREFIX = "perfect_";

    private GastroPerfectFoods() {}

    public static Set<SlimefunItemId> register(ItemRegistry items, MinecraftItemBridge bridge) {
        Set<SlimefunItemId> registered = new HashSet<>();
        for (SlimefunItemId base : GastroPerfectFoods.bases()) {
            SlimefunItemId perfect = perfectId(base);
            if (items.contains(perfect)) {
                continue;
            }
            bridge.registerBoundItem(
                    items,
                    GastroIds.item(perfect, "Perfect " + displaySuffix(base.path())));
            registered.add(perfect);
        }
        return Set.copyOf(registered);
    }

    public static void registerRecipes(RecipeRegistry recipes, Set<SlimefunItemId> perfectIds) {
        for (SlimefunItemId perfect : perfectIds) {
            SlimefunItemId base = baseId(perfect);
            Optional<SlimefunRecipe> baseRecipe =
                    recipes.recipes().stream().filter(r -> r.result().equals(base)).findFirst();
            if (baseRecipe.isEmpty() || baseRecipe.get().ingredients().isEmpty()) {
                continue;
            }
            SlimefunRecipe template = baseRecipe.get();
            recipes.register(
                    SlimefunRecipe.ofIngredients(perfect, template.type(), template.ingredients()));
        }
    }

    public static SlimefunItemId perfectId(SlimefunItemId base) {
        return GastroIds.id(PERFECT_PREFIX + base.path());
    }

    public static SlimefunItemId baseId(SlimefunItemId perfectOrBase) {
        String path = perfectOrBase.path();
        if (path.startsWith(PERFECT_PREFIX)) {
            return GastroIds.id(path.substring(PERFECT_PREFIX.length()));
        }
        return perfectOrBase;
    }

    public static boolean isPerfect(SlimefunItemId id) {
        return id.path().startsWith(PERFECT_PREFIX);
    }

    private static Set<SlimefunItemId> bases() {
        return Set.copyOf(io.github.imazere.gastronomicon.food.GastroFoodWiring.edibleIds());
    }

    private static String displaySuffix(String path) {
        String[] parts = path.split("_");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }
            if (!sb.isEmpty()) {
                sb.append(' ');
            }
            sb.append(Character.toUpperCase(part.charAt(0)));
            if (part.length() > 1) {
                sb.append(part.substring(1));
            }
        }
        return sb.toString();
    }
}
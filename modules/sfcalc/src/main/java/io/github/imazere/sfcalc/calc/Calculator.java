package io.github.imazere.sfcalc.calc;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Recursive ingredient calculator over the live {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry}.
 *
 * <p>Minimal NeoForge port of upstream SFCalc {@code Calculator}: walks recipe inputs until leaves
 * (no further Slimefun recipe) and aggregates counts.
 */
public final class Calculator {
    private final SlimefunApi api;
    private final StringRegistry strings = new StringRegistry();

    public Calculator(SlimefunApi api) {
        this.api = api;
    }

    public StringRegistry strings() {
        return strings;
    }

    public Optional<SlimefunItem> findItem(String rawId) {
        if (rawId == null || rawId.isBlank()) {
            return Optional.empty();
        }
        String trimmed = rawId.trim();
        Optional<SlimefunItemId> parsed = tryParse(trimmed);
        if (parsed.isPresent()) {
            return api.items().get(parsed.get());
        }
        // Bare path: search any namespace ending with the path.
        String path = trimmed.toLowerCase().replace(' ', '_');
        for (SlimefunItem item : api.items().all()) {
            if (item.getId().path().equals(path) || item.getId().toString().equalsIgnoreCase(trimmed)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    public Map<String, Long> calculate(SlimefunItemId result, long amount) {
        Map<String, Long> totals = new LinkedHashMap<>();
        accumulate(result, amount, totals, 0);
        return totals;
    }

    private void accumulate(SlimefunItemId id, long amount, Map<String, Long> totals, int depth) {
        if (amount <= 0 || depth > 32) {
            return;
        }
        Optional<SlimefunRecipe> recipe = api.recipes().recipes().stream()
                .filter(r -> r.result().equals(id))
                .findFirst();
        if (recipe.isEmpty() || recipe.get().ingredients().isEmpty()) {
            totals.merge(id.toString(), amount, Long::sum);
            return;
        }
        for (RecipeIngredient ingredient : recipe.get().ingredients()) {
            long need = amount * Math.max(1, ingredient.count());
            if (ingredient.slimefunId().isPresent()) {
                accumulate(ingredient.slimefunId().get(), need, totals, depth + 1);
            } else if (ingredient.vanillaItemId().isPresent()) {
                totals.merge(ingredient.vanillaItemId().get(), need, Long::sum);
            }
        }
    }

    private static Optional<SlimefunItemId> tryParse(String raw) {
        try {
            return Optional.of(SlimefunItemId.parse(raw.contains(":") ? raw : "slimefun:" + raw));
        } catch (RuntimeException ex) {
            return Optional.empty();
        }
    }
}

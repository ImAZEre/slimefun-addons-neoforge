package io.github.imazere.sfcalc.calc;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Recursive ingredient calculator over the live {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry}.
 *
 * <p>NeoForge port of upstream SFCalc {@code Calculator}: walks winning recipes ({@code findCrafting} /
 * shapeless fallback), applies ceiling division by recipe output amount, and honours craft blacklists.
 */
public final class Calculator {
    private final SlimefunApi api;
    private final StringRegistry strings = new StringRegistry();
    private final Set<RecipeType> blacklistedRecipeTypes = new HashSet<>();
    private final Set<String> blacklistedIds = new HashSet<>();
    private final ThreadLocal<SlimefunItemId> topItem = new ThreadLocal<>();

    public Calculator(SlimefunApi api) {
        this.api = Objects.requireNonNull(api, "api");
        applyUpstreamDefaults();
    }

    private void applyUpstreamDefaults() {
        blacklistedRecipeTypes.add(RecipeType.ORE_CRUSHER);
        blacklistedRecipeTypes.add(RecipeType.NULL);
        blacklistedIds.add("uu_matter");
        blacklistedIds.add("silicon");
        blacklistedIds.add("fallen_meteor");
        blacklistedIds.add("rubber");
        blacklistedIds.add("void_bit");
        blacklistedIds.add("carbon");
    }

    public StringRegistry strings() {
        return strings;
    }

    public Set<RecipeType> blacklistedRecipeTypes() {
        return Set.copyOf(blacklistedRecipeTypes);
    }

    public Set<String> blacklistedIds() {
        return Set.copyOf(blacklistedIds);
    }

    public void addBlacklistedRecipeType(RecipeType type) {
        blacklistedRecipeTypes.add(Objects.requireNonNull(type));
    }

    public void addBlacklistedId(String id) {
        Objects.requireNonNull(id, "id");
        blacklistedIds.add(normalizeBlacklistId(id));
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
        String path = trimmed.toLowerCase(Locale.ROOT).replace(' ', '_');
        for (SlimefunItem item : api.items().all()) {
            if (item.getId().path().equals(path) || item.getId().toString().equalsIgnoreCase(trimmed)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    /**
     * Full calculation map (may contain non-positive intermediate entries during expansion; display code
     * skips non-positive totals).
     */
    public Map<String, Long> calculate(SlimefunItemId result, long amount) {
        Map<String, Long> totals = new LinkedHashMap<>();
        topItem.set(result);
        try {
            uncraftTop(result, amount, totals);
            SlimefunItemId next = nextUncraftTarget(totals);
            while (next != null) {
                expandUncraft(next, totals);
                next = nextUncraftTarget(totals);
            }
        } finally {
            topItem.remove();
        }
        return totals;
    }

    /** Resolves the recipe that would win {@code findCrafting} / shapeless matching for {@code resultId}. */
    public Optional<SlimefunRecipe> winningRecipe(SlimefunItemId resultId) {
        return winningRecipe(resultId, false);
    }

    public Optional<SlimefunRecipe> winningRecipe(SlimefunItemId resultId, boolean bypassBlacklist) {
        for (SlimefunRecipe candidate : api.recipes().byResult(resultId)) {
            if (!bypassBlacklist && isBlacklistedUncraft(resultId, candidate)) {
                continue;
            }
            if (candidate.ingredients().isEmpty()) {
                continue;
            }
            Optional<SlimefunRecipe> matched = resolveWinningMatch(candidate);
            if (matched.isPresent() && matched.get().result().equals(resultId)) {
                return matched;
            }
        }
        return Optional.empty();
    }

    private Optional<SlimefunRecipe> resolveWinningMatch(SlimefunRecipe candidate) {
        Optional<SlimefunRecipe> registry = matchThroughRegistry(candidate);
        if (registry.isPresent() && registry.get().result().equals(candidate.result())) {
            return registry;
        }
        if (candidate.ingredients().size() == 9) {
            List<LogicalItemStack> grid = toShapedGrid(candidate.ingredients());
            if (RecipeMatcher.matchesShaped(candidate, grid)) {
                return Optional.of(candidate);
            }
        } else {
            List<LogicalItemStack> offered = toShapelessOffered(candidate.ingredients());
            if (RecipeMatcher.matchesShapeless(candidate, offered)) {
                return Optional.of(candidate);
            }
        }
        return Optional.empty();
    }

    public int recipeOutputAmount(SlimefunRecipe recipe) {
        Objects.requireNonNull(recipe, "recipe");
        // Upstream uses ItemStack recipe output size; core recipes are 1:1 until result-count exists.
        return 1;
    }

    public String displayKey(String mapKey) {
        return tryParse(mapKey)
                .flatMap(api.items()::get)
                .map(SlimefunItem::getDisplayName)
                .orElse(mapKey);
    }

    public String formatAmount(long amount, int maxStackSize) {
        if (amount <= maxStackSize) {
            return Long.toString(amount);
        }
        long stacks = (long) Math.floor(amount / (double) maxStackSize);
        long remainder = amount % maxStackSize;
        return StringRegistry.format(strings.stack(), amount, stacks, maxStackSize, remainder);
    }

    public int maxStackSizeForKey(String mapKey) {
        return 64;
    }

    private void uncraftTop(SlimefunItemId id, long amount, Map<String, Long> totals) {
        Optional<SlimefunRecipe> recipe = winningRecipe(id, true);
        if (recipe.isEmpty()) {
            merge(totals, mapKeySlimefun(id), amount);
            return;
        }
        long operations = ceilingOps(amount, recipeOutputAmount(recipe.get()));
        addIngredients(totals, recipe.get(), operations);
    }

    private void expandUncraft(SlimefunItemId id, Map<String, Long> totals) {
        String key = mapKeySlimefun(id);
        long have = totals.getOrDefault(key, 0L);
        if (have <= 0) {
            return;
        }
        Optional<SlimefunRecipe> recipe = winningRecipe(id, false);
        if (recipe.isEmpty()) {
            return;
        }
        int output = recipeOutputAmount(recipe.get());
        long operations = ceilingOps(have, output);
        merge(totals, key, -(long) output * operations);
        addIngredients(totals, recipe.get(), operations);
    }

    private void addIngredients(Map<String, Long> totals, SlimefunRecipe recipe, long operations) {
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient == null || ingredient.isEmptySlot()) {
                continue;
            }
            long need = operations * Math.max(1, ingredient.count());
            if (ingredient.slimefunId().isPresent()) {
                merge(totals, mapKeySlimefun(ingredient.slimefunId().get()), need);
            } else {
                ingredient.vanillaItemId().ifPresent(v -> merge(totals, mapKeyVanilla(v), need));
            }
        }
    }

    private SlimefunItemId nextUncraftTarget(Map<String, Long> totals) {
        SlimefunItemId top = topItem.get();
        for (Map.Entry<String, Long> entry : totals.entrySet()) {
            if (entry.getValue() <= 0) {
                continue;
            }
            Optional<SlimefunItemId> id = keyToSlimefun(entry.getKey());
            if (id.isEmpty()) {
                continue;
            }
            if (top != null && top.equals(id.get())) {
                continue;
            }
            Optional<SlimefunRecipe> recipe = winningRecipe(id.get(), false);
            if (recipe.isEmpty()) {
                continue;
            }
            if (isBlacklistedUncraft(id.get(), recipe.get())) {
                continue;
            }
            return id.get();
        }
        return null;
    }

    private Optional<SlimefunRecipe> matchThroughRegistry(SlimefunRecipe candidate) {
        List<RecipeIngredient> ingredients = candidate.ingredients();
        if (ingredients.size() == 9) {
            return api.recipes().findCrafting(candidate.type(), toShapedGrid(ingredients));
        }
        return api.recipes().findShapeless(candidate.type(), toShapelessOffered(ingredients));
    }

    private static List<LogicalItemStack> toShapedGrid(List<RecipeIngredient> ingredients) {
        List<LogicalItemStack> grid = new ArrayList<>(9);
        for (RecipeIngredient ingredient : ingredients) {
            grid.add(toLogicalStack(ingredient));
        }
        while (grid.size() < 9) {
            grid.add(LogicalItemStack.EMPTY);
        }
        return List.copyOf(grid);
    }

    private static List<LogicalItemStack> toShapelessOffered(List<RecipeIngredient> ingredients) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : ingredients) {
            if (ingredient == null || ingredient.isEmptySlot()) {
                continue;
            }
            offered.add(toLogicalStack(ingredient));
        }
        return List.copyOf(offered);
    }

    private static LogicalItemStack toLogicalStack(RecipeIngredient ingredient) {
        if (ingredient.isEmptySlot()) {
            return LogicalItemStack.EMPTY;
        }
        if (ingredient.slimefunId().isPresent()) {
            return LogicalItemStack.ofSlimefun(ingredient.slimefunId().get(), ingredient.count());
        }
        String vanilla = ingredient.vanillaItemId().orElseThrow();
        return LogicalItemStack.ofVanilla(vanilla, ingredient.count());
    }

    private boolean isBlacklistedUncraft(SlimefunItemId itemId, SlimefunRecipe recipe) {
        if (blacklistedRecipeTypes.contains(recipe.type())) {
            return true;
        }
        return blacklistedIds.contains(normalizeBlacklistId(itemId.path()))
                || blacklistedIds.contains(normalizeBlacklistId(itemId.toString()));
    }

    private static String normalizeBlacklistId(String raw) {
        String lower = raw.trim().toLowerCase(Locale.ROOT);
        int colon = lower.lastIndexOf(':');
        return colon >= 0 ? lower.substring(colon + 1) : lower;
    }

    private static long ceilingOps(long needed, int outputPerCraft) {
        int mult = Math.max(1, outputPerCraft);
        return (needed + mult - 1) / mult;
    }

    private static void merge(Map<String, Long> totals, String key, long delta) {
        if (delta == 0) {
            return;
        }
        totals.merge(key, delta, Long::sum);
    }

    private static String mapKeySlimefun(SlimefunItemId id) {
        return id.toString();
    }

    private static String mapKeyVanilla(String vanillaId) {
        return vanillaId;
    }

    private static Optional<SlimefunItemId> keyToSlimefun(String key) {
        return tryParse(key);
    }

    private static Optional<SlimefunItemId> tryParse(String raw) {
        try {
            return Optional.of(SlimefunItemId.parse(raw.contains(":") ? raw : "slimefun:" + raw));
        } catch (RuntimeException ex) {
            return Optional.empty();
        }
    }
}
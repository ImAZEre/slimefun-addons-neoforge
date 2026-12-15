package io.github.imazere.gastronomicon.food;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.DoubleSupplier;

import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream perfect-tier station outputs (craft proficiency roll, not NULL drops). */
public final class GastroPerfectCrafts {
    private static DoubleSupplier roll = Math::random;

    private GastroPerfectCrafts() {}

    /** Test-only hook for deterministic craft-chance rolls in [0, 1). */
    public static void setRollSupplierForTests(DoubleSupplier supplier) {
        roll = supplier != null ? supplier : Math::random;
    }

    public static void resetRollForTests() {
        roll = Math::random;
    }

    public static SlimefunItemId resolveCraftResult(SlimefunItemId recipeResult, Optional<UUID> crafter) {
        Objects.requireNonNull(recipeResult, "recipeResult");
        Objects.requireNonNull(crafter, "crafter");
        if (GastroPerfectFoods.isPerfect(recipeResult) || crafter.isEmpty()) {
            return recipeResult;
        }
        if (!GastroFoodEdibles.isEdible(recipeResult)) {
            return recipeResult;
        }
        UUID player = crafter.get();
        if (GastroProficiency.isPerfectTier(player, recipeResult)) {
            return GastroPerfectFoods.perfectId(recipeResult);
        }
        if (GastroProficiency.canTrain(player, recipeResult)
                && roll.getAsDouble() < GastroProficiency.perfectCraftChance(player, recipeResult)) {
            return GastroPerfectFoods.perfectId(recipeResult);
        }
        return recipeResult;
    }

    public static void recordSuccessfulCraft(Optional<UUID> crafter, SlimefunItemId produced) {
        if (crafter.isEmpty() || GastroPerfectFoods.isPerfect(produced)) {
            return;
        }
        if (GastroFoodEdibles.isEdible(produced)) {
            GastroProficiency.recordCraft(crafter.get(), GastroPerfectFoods.baseId(produced));
        }
    }
}
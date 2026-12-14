package io.github.imazere.gastronomicon.machines;

import java.util.HashMap;
import java.util.Map;

import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Required stove heat per recipe result (upstream {@code Temperature} on multi-stove crafts). */
public final class MultiStoveRecipeTemperatures {
    private static final Map<SlimefunItemId, MultiStoveTemperature> REQUIRED = new HashMap<>();

    static {
        registerLow(
                Foods.FRIED_EGG,
                Foods.HARD_BOILED_EGG,
                Foods.CARAMEL,
                Foods.BAKED_BEANS,
                Foods.RED_BEAN_PASTE,
                RemainingDishes.COOKED_RICE,
                RemainingDishes.POPPED_SORGHUM);
        registerHigh(
                RemainingDishes.BBQ_STEAK,
                RemainingDishes.BBQ_PORK,
                RemainingDishes.BBQ_CHICKEN,
                RemainingDishes.BBQ_MUTTON);
    }

    private MultiStoveRecipeTemperatures() {}

    public static MultiStoveTemperature required(SlimefunItemId result) {
        return REQUIRED.getOrDefault(result, MultiStoveTemperature.MEDIUM);
    }

    private static void registerLow(SlimefunItemId... ids) {
        for (SlimefunItemId id : ids) {
            REQUIRED.put(id, MultiStoveTemperature.LOW);
        }
    }

    private static void registerHigh(SlimefunItemId... ids) {
        for (SlimefunItemId id : ids) {
            REQUIRED.put(id, MultiStoveTemperature.HIGH);
        }
    }
}
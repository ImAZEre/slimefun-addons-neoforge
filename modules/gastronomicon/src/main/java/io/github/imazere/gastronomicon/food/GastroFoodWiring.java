package io.github.imazere.gastronomicon.food;

import java.util.List;
import java.util.Objects;

import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.food.FoodRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Registers upstream GastroFood hunger, saturation, and potion effects. */
public final class GastroFoodWiring {
    private GastroFoodWiring() {}

    public static int register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        FoodRegistry foods = api.foods();
        int count = 0;
        for (SlimefunItemId id : edibleIds()) {
            foods.register(component(id, id));
            count++;
        }
        return count;
    }

    public static int registerPerfectVariants(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        FoodRegistry foods = api.foods();
        int count = 0;
        for (SlimefunItemId base : edibleIds()) {
            SlimefunItemId perfect = GastroPerfectFoods.perfectId(base);
            if (!api.items().contains(perfect)) {
                continue;
            }
            foods.register(component(perfect, base));
            count++;
        }
        return count;
    }

    public static List<SlimefunItemId> edibleIds() {
        return List.copyOf(GastroFoodEdibles.IDS);
    }

    private static FoodComponent component(SlimefunItemId id, SlimefunItemId statsOf) {
        GastroUpstreamFoodStats.Stats stats =
                GastroUpstreamFoodStats.get(statsOf).orElse(new GastroUpstreamFoodStats.Stats(0, 0f));
        FoodComponent.Builder builder =
                FoodComponent.builder(id)
                        .nutrition(stats.hunger())
                        .saturation(stats.saturation())
                        .eatSeconds(2);
        GastroUpstreamFoodEffects.registerEffects(builder, statsOf);
        return builder.build();
    }
}

package io.github.imazere.gastronomicon.food;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.food.FoodRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Registers Gastronomicon dishes onto core {@link FoodRegistry}. */
public final class GastroFoodWiring {
    private static final Set<SlimefunItemId> MATERIAL_EDIBLES =
            Set.of(
                    Materials.DOUGH,
                    Materials.CHEESE,
                    Materials.TOMATO,
                    Materials.BUTTER,
                    Materials.BREAD_LOAF,
                    Materials.FERMENTED_MASH);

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
        for (SlimefunItemId base : GastroFoodEdibles.IDS) {
            SlimefunItemId perfect = GastroPerfectFoods.perfectId(base);
            if (!api.items().contains(perfect)) {
                continue;
            }
            GastroUpstreamFoodStats.Stats stats =
                    GastroUpstreamFoodStats.get(base).orElse(new GastroUpstreamFoodStats.Stats(0, 0f));
            FoodComponent.Builder builder =
                    FoodComponent.builder(perfect)
                            .nutrition((int) Math.ceil(stats.hunger() * 1.1))
                            .saturation(stats.saturation() * 1.1f)
                            .eatSeconds(2);
            GastroUpstreamFoodEffects.registerEffects(builder, base);
            foods.register(builder.build());
            count++;
        }
        return count;
    }

    public static List<SlimefunItemId> edibleIds() {
        List<SlimefunItemId> ids = new ArrayList<>(GastroFoodEdibles.IDS);
        ids.addAll(MATERIAL_EDIBLES);
        return List.copyOf(ids);
    }

    private static FoodComponent component(SlimefunItemId id, SlimefunItemId statsOf) {
        GastroUpstreamFoodStats.Stats stats =
                GastroUpstreamFoodStats.get(statsOf).orElse(materialFallback(statsOf));
        FoodComponent.Builder builder =
                FoodComponent.builder(id)
                        .nutrition(stats.hunger())
                        .saturation(stats.saturation())
                        .eatSeconds(2);
        GastroUpstreamFoodEffects.registerEffects(builder, statsOf);
        return builder.build();
    }

    private static GastroUpstreamFoodStats.Stats materialFallback(SlimefunItemId id) {
        return switch (id.path()) {
            case "dough" -> new GastroUpstreamFoodStats.Stats(2, 1.2f);
            case "cheese", "tomato", "butter", "bread_loaf" -> new GastroUpstreamFoodStats.Stats(2, 1.4f);
            case "fermented_mash" -> new GastroUpstreamFoodStats.Stats(1, 0.5f);
            default -> new GastroUpstreamFoodStats.Stats(0, 0f);
        };
    }
}
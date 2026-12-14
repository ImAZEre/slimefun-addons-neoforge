package io.github.imazere.gastronomicon.food;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.food.FoodEffect;
import io.github.imazere.slimefun.api.food.FoodRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Registers Gastronomicon dishes onto core {@link FoodRegistry}. */
public final class GastroFoodWiring {
    private static final Set<String> NON_EDIBLE_SUFFIXES =
            Set.of("_flour", "_starch", "_powder", "_paste", "soy_sauce", "ketchup", "ground_beef");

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
            FoodComponent.Builder builder =
                    FoodComponent.builder(id)
                            .nutrition(nutritionFor(id))
                            .saturation(saturationFor(id))
                            .eatSeconds(2);
            if (id.path().contains("soup") || id.path().contains("porridge") || id.path().contains("congee")) {
                builder.effect(FoodEffect.of("minecraft:saturation", 60, 0));
            }
            if (id.path().contains("glowing")) {
                builder.effect(FoodEffect.of("minecraft:glowing", 200, 0));
            }
            if (id.path().contains("beer") || id.path().contains("wine") || id.path().contains("cider")) {
                builder.effect(FoodEffect.of("minecraft:nausea", 100, 0));
            }
            if (id.path().contains("enchanted_golden_carrot")) {
                builder.effect(FoodEffect.of("minecraft:regeneration", 400, 1));
                builder.effect(FoodEffect.of("minecraft:absorption", 2400, 0));
            }
            if (id.path().contains("chorus")) {
                builder.effect(FoodEffect.of("minecraft:levitation", 60, 0));
            }
            GastroUpstreamFoodEffects.registerEffects(builder, id);
            foods.register(builder.build());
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
            FoodComponent.Builder builder =
                    FoodComponent.builder(perfect)
                            .nutrition((int) Math.ceil(nutritionFor(base) * 1.1))
                            .saturation(saturationFor(base) * 1.1f)
                            .eatSeconds(2);
            GastroUpstreamFoodEffects.registerEffects(builder, base);
            foods.register(builder.build());
            count++;
        }
        return count;
    }

    public static List<SlimefunItemId> edibleIds() {
        List<SlimefunItemId> ids = new ArrayList<>();
        collectEdibleIds(Foods.class, ids);
        collectEdibleIds(RemainingDishes.class, ids);
        ids.addAll(MATERIAL_EDIBLES);
        return List.copyOf(ids);
    }

    private static void collectEdibleIds(Class<?> holder, List<SlimefunItemId> ids) {
        for (Field field : holder.getFields()) {
            if (!Modifier.isStatic(field.getModifiers()) || field.getType() != SlimefunItemId.class) {
                continue;
            }
            try {
                SlimefunItemId id = (SlimefunItemId) field.get(null);
                if (id == null || isNonEdible(id)) {
                    continue;
                }
                ids.add(id);
            } catch (IllegalAccessException ignored) {
                // skip
            }
        }
    }

    private static boolean isNonEdible(SlimefunItemId id) {
        String path = id.path();
        for (String suffix : NON_EDIBLE_SUFFIXES) {
            if (path.endsWith(suffix) || path.equals(suffix)) {
                return true;
            }
        }
        return false;
    }

    private static int nutritionFor(SlimefunItemId id) {
        String path = id.path();
        if (path.contains("soup") || path.contains("pasta") || path.contains("casserole") || path.contains("ravioli")) {
            return 8;
        }
        if (path.contains("sandwich") || path.contains("salad") || path.contains("toast")) {
            return 6;
        }
        if (path.contains("egg") || path.contains("tofu") || path.contains("oatmeal") || path.contains("porridge")) {
            return 4;
        }
        return 3;
    }

    private static float saturationFor(SlimefunItemId id) {
        return nutritionFor(id) * 0.7f;
    }
}

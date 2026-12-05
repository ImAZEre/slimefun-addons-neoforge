package io.github.imazere.exoticgarden.food;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.food.FoodEffect;
import io.github.imazere.slimefun.api.food.FoodRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Registers ExoticGarden edible items onto core {@link FoodRegistry}. */
public final class ExoticFoodWiring {
    private ExoticFoodWiring() {}

    public static int register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        FoodRegistry foods = api.foods();
        int count = 0;
        for (SlimefunItemId id : edibleIds()) {
            FoodComponent.Builder builder =
                    FoodComponent.builder(id)
                            .nutrition(nutritionFor(id))
                            .saturation(saturationFor(id))
                            .eatSeconds(eatSecondsFor(id));
            if (id.path().contains("wine") || id.path().contains("tea")) {
                builder.effect(FoodEffect.of("minecraft:regeneration", 100, 0));
            }
            if (id.path().contains("smoothie") || id.path().contains("juice") || id.path().contains("milk")) {
                builder.alwaysEdible(true);
            }
            foods.register(builder.build());
            count++;
        }
        return count;
    }

    public static List<SlimefunItemId> edibleIds() {
        Set<SlimefunItemId> ids = new LinkedHashSet<>();
        collectFrom(Foods.class, ids, true);
        collectFrom(Plants.class, ids, false);
        collectFrom(Trees.class, ids, false);
        return List.copyOf(ids);
    }

    private static void collectFrom(Class<?> type, Set<SlimefunItemId> ids, boolean foodsClass) {
        for (Field field : type.getFields()) {
            if (!Modifier.isStatic(field.getModifiers()) || field.getType() != SlimefunItemId.class) {
                continue;
            }
            try {
                SlimefunItemId id = (SlimefunItemId) field.get(null);
                if (id == null) {
                    continue;
                }
                if (foodsClass) {
                    if (id.equals(Foods.ICE_CUBE)) {
                        continue;
                    }
                    ids.add(id);
                    continue;
                }
                if (isPlantOrTreeEdible(id)) {
                    ids.add(id);
                }
            } catch (IllegalAccessException ignored) {
                // skip inaccessible
            }
        }
    }

    private static boolean isPlantOrTreeEdible(SlimefunItemId id) {
        String path = id.path();
        if (path.endsWith("_bush")
                || path.endsWith("_sapling")
                || path.endsWith("_plant")
                || path.endsWith("_essence")
                || path.equals("harvest_bush")) {
            return false;
        }
        return path.endsWith("_juice")
                || path.endsWith("_smoothie")
                || path.endsWith("_pie")
                || path.endsWith("_sandwich")
                || path.endsWith("_milk")
                || path.contains("fruit")
                || !path.contains("_");
    }

    private static int nutritionFor(SlimefunItemId id) {
        String path = id.path();
        if (path.contains("cake") || path.contains("pie") || path.contains("burger") || path.contains("burrito")) {
            return 8;
        }
        if (path.contains("sandwich") || path.contains("salad") || path.contains("soup") || path.contains("curry")) {
            return 6;
        }
        if (path.contains("smoothie") || path.contains("pancake") || path.contains("muffin") || path.contains("bread")) {
            return 4;
        }
        if (path.contains("juice") || path.contains("tea") || path.contains("wine") || path.contains("lemonade")) {
            return 2;
        }
        return 3;
    }

    private static float saturationFor(SlimefunItemId id) {
        return nutritionFor(id) * 0.6f;
    }

    private static int eatSecondsFor(SlimefunItemId id) {
        String path = id.path();
        if (path.contains("juice") || path.contains("tea") || path.contains("smoothie") || path.contains("wine")) {
            return 1;
        }
        return 2;
    }
}

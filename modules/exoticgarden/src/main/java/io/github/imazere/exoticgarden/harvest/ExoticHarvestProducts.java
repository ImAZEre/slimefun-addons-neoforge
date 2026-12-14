package io.github.imazere.exoticgarden.harvest;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Maps bush/plant ids to harvest drops (upstream {@code HARVEST_BUSH} recipes). */
public final class ExoticHarvestProducts {
    private static final Map<SlimefunItemId, SlimefunItemId> CROP_BY_BUSH = new LinkedHashMap<>();

    static {
        CROP_BY_BUSH.put(Plants.GRAPE_BUSH, Plants.GRAPE);
        CROP_BY_BUSH.put(Plants.BLUEBERRY_BUSH, Plants.BLUEBERRY);
        CROP_BY_BUSH.put(Plants.ELDERBERRY_BUSH, Plants.ELDERBERRY);
        CROP_BY_BUSH.put(Plants.RASPBERRY_BUSH, Plants.RASPBERRY);
        CROP_BY_BUSH.put(Plants.BLACKBERRY_BUSH, Plants.BLACKBERRY);
        CROP_BY_BUSH.put(Plants.CRANBERRY_BUSH, Plants.CRANBERRY);
        CROP_BY_BUSH.put(Plants.COWBERRY_BUSH, Plants.COWBERRY);
        CROP_BY_BUSH.put(Plants.STRAWBERRY_BUSH, Plants.STRAWBERRY);
        CROP_BY_BUSH.put(Plants.TOMATO_BUSH, Plants.TOMATO);
        CROP_BY_BUSH.put(Plants.LETTUCE_BUSH, Plants.LETTUCE);
        CROP_BY_BUSH.put(Plants.TEA_LEAF_BUSH, Plants.TEA_LEAF);
        CROP_BY_BUSH.put(Plants.CABBAGE_BUSH, Plants.CABBAGE);
        CROP_BY_BUSH.put(Plants.SWEET_POTATO_BUSH, Plants.SWEET_POTATO);
        CROP_BY_BUSH.put(Plants.MUSTARD_SEED_BUSH, Plants.MUSTARD_SEED);
        CROP_BY_BUSH.put(Plants.CURRY_LEAF_BUSH, Plants.CURRY_LEAF);
        CROP_BY_BUSH.put(Plants.ONION_BUSH, Plants.ONION);
        CROP_BY_BUSH.put(Plants.GARLIC_BUSH, Plants.GARLIC);
        CROP_BY_BUSH.put(Plants.CILANTRO_BUSH, Plants.CILANTRO);
        CROP_BY_BUSH.put(Plants.BLACK_PEPPER_BUSH, Plants.BLACK_PEPPER);
        CROP_BY_BUSH.put(Plants.CORN_BUSH, Plants.CORN);
        CROP_BY_BUSH.put(Plants.PINEAPPLE_BUSH, Plants.PINEAPPLE);
        CROP_BY_BUSH.put(Plants.RED_BELL_PEPPER_BUSH, Plants.RED_BELL_PEPPER);
    }

    private ExoticHarvestProducts() {}

    public static Optional<SlimefunItemId> cropForBush(SlimefunItemId bushId) {
        return Optional.ofNullable(CROP_BY_BUSH.get(bushId));
    }
}
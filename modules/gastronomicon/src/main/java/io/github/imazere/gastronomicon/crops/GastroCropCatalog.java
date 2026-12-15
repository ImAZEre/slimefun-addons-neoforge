package io.github.imazere.gastronomicon.crops;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream seed kinds (SimpleSeed / CropSeed / FruitingSeed / VineSeed / SimpleSapling). */
public final class GastroCropCatalog {
    public enum Kind {
        SIMPLE,
        CROP_SEED,
        FRUITING,
        VINE,
        SAPLING
    }

    public record Spec(Kind kind, SlimefunItemId plantBlock, SlimefunItemId harvestCrop, Optional<SlimefunItemId> stemBlock) {
        public Spec(Kind kind, SlimefunItemId plantBlock, SlimefunItemId harvestCrop) {
            this(kind, plantBlock, harvestCrop, Optional.empty());
        }
    }

    private static final Map<SlimefunItemId, Spec> BY_HELD = Map.ofEntries(
            simple(RemainingDishes.RICE),
            simple(Crops.QUINOA),
            simple(Crops.OATS),
            simple(Crops.SOYBEANS),
            simple(Crops.BRUSSLES_SPROUTS),
            simple(Crops.CASSAVA),
            simple(Crops.LENTILS),
            simple(Crops.PEANUTS),
            simple(Crops.BEANS),
            simple(Crops.PEAS),
            simple(Crops.TURMERIC),
            simple(Crops.CUMIN_SEEDS),
            simple(Crops.RED_BEANS),
            simple(Crops.SESAME_SEEDS),
            simple(Crops.CELERY),
            crop(Crops.BARLEY_SEEDS, Crops.BARLEY),
            crop(Crops.RYE_SEEDS, Crops.RYE),
            crop(Crops.SORGHUM_SEEDS, Crops.SORGHUM),
            crop(Crops.TURNIP_SEEDS, Crops.TURNIP),
            crop(Crops.BOK_CHOY_SEEDS, Crops.BOK_CHOY),
            crop(Crops.BROCCOLI_SEEDS, Crops.BROCCOLI),
            crop(Crops.CUCUMBER_SEEDS, Crops.CUCUMBER),
            crop(Crops.BASIL_SEEDS, Crops.BASIL),
            crop(Crops.SPINACH_SEEDS, Crops.SPINACH),
            crop(Crops.MINT_SEEDS, Crops.MINT),
            crop(Crops.CHILI_PEPPER_SEEDS, Crops.CHILI_PEPPER),
            crop(Crops.PARSLEY_SEEDS, Crops.PARSLEY),
            crop(Crops.ASPARAGUS_SEEDS, Crops.ASPARAGUS),
            crop(Crops.GREEN_ONION_SEEDS, Crops.GREEN_ONION),
            crop(Crops.CAULIFLOWER_SEEDS, Crops.CAULIFLOWER),
            crop(Crops.AVOCADO_PIT, Crops.AVOCADO),
            fruiting(Crops.SQUASH_SEEDS, Crops.SQUASH_STEM, Crops.SQUASH),
            fruiting(Crops.CANTALOUPE_SEEDS, Crops.CANTALOUPE_STEM, Crops.CANTALOUPE),
            fruiting(Crops.HONEYDEW_MELON_SEEDS, Crops.HONEYDEW_MELON_STEM, Crops.HONEYDEW_MELON),
            Map.entry(
                    Crops.VANILLA_PLANT,
                    new Spec(Kind.VINE, Crops.VANILLA_PLANT, Crops.VANILLA_BEANS)),
            Map.entry(
                    Crops.LYCHEE_SAPLING,
                    new Spec(Kind.SAPLING, Crops.LYCHEE_SAPLING, Crops.LYCHEE)),
            Map.entry(
                    Crops.BANANA_SAPLING,
                    new Spec(Kind.SAPLING, Crops.BANANA_SAPLING, Crops.BANANA)));

    /** BoundBlocks that are not worldgen plant products (stems, saplings, rice, self-seeds). */
    public static final Set<SlimefunItemId> EXTRA_PLANT_BLOCKS =
            Set.of(
                    RemainingDishes.RICE,
                    Crops.CUMIN_SEEDS,
                    Crops.SESAME_SEEDS,
                    Crops.SQUASH_SEEDS,
                    Crops.SQUASH_STEM,
                    Crops.CANTALOUPE_SEEDS,
                    Crops.CANTALOUPE_STEM,
                    Crops.HONEYDEW_MELON_SEEDS,
                    Crops.HONEYDEW_MELON_STEM,
                    Crops.LYCHEE_SAPLING,
                    Crops.BANANA_SAPLING);

    private GastroCropCatalog() {}

    public static boolean isPlantable(SlimefunItemId held) {
        return BY_HELD.containsKey(held);
    }

    public static Optional<Spec> spec(SlimefunItemId heldOrPlant) {
        Spec direct = BY_HELD.get(heldOrPlant);
        if (direct != null) {
            return Optional.of(direct);
        }
        for (Spec spec : BY_HELD.values()) {
            if (spec.plantBlock().equals(heldOrPlant)
                    || spec.harvestCrop().equals(heldOrPlant)
                    || spec.stemBlock().filter(heldOrPlant::equals).isPresent()) {
                return Optional.of(spec);
            }
        }
        return Optional.empty();
    }

    public static boolean isPlantBlock(SlimefunItemId block) {
        if (EXTRA_PLANT_BLOCKS.contains(block) || Crops.WORLDGEN_PLANT_BLOCKS.contains(block)) {
            return true;
        }
        return spec(block).filter(s -> s.plantBlock().equals(block) || s.stemBlock().filter(block::equals).isPresent())
                .isPresent();
    }

    public static boolean isCropProductOnly(SlimefunItemId id) {
        for (Spec spec : BY_HELD.values()) {
            if (spec.kind() == Kind.CROP_SEED && spec.harvestCrop().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private static Map.Entry<SlimefunItemId, Spec> simple(SlimefunItemId id) {
        return Map.entry(id, new Spec(Kind.SIMPLE, id, id));
    }

    private static Map.Entry<SlimefunItemId, Spec> crop(SlimefunItemId seed, SlimefunItemId crop) {
        return Map.entry(seed, new Spec(Kind.CROP_SEED, crop, crop));
    }

    private static Map.Entry<SlimefunItemId, Spec> fruiting(
            SlimefunItemId seed, SlimefunItemId stem, SlimefunItemId fruit) {
        return Map.entry(seed, new Spec(Kind.FRUITING, seed, fruit, Optional.of(stem)));
    }
}
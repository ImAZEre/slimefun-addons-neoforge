package io.github.imazere.gastronomicon.world;

import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.gastronomicon.crops.GastroCropHarvestDrops;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.machines.GastroMachineRecipes;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Survival obtainability helpers (wild harvest, machines, planting harvest parity). */
public final class GastroObtainability {
    private static final Map<SlimefunItemId, SlimefunItemId> SEED_TO_CROP =
            Map.ofEntries(
                    Map.entry(Crops.BARLEY_SEEDS, Crops.BARLEY),
                    Map.entry(Crops.RYE_SEEDS, Crops.RYE),
                    Map.entry(Crops.SORGHUM_SEEDS, Crops.SORGHUM),
                    Map.entry(Crops.TURNIP_SEEDS, Crops.TURNIP),
                    Map.entry(Crops.SQUASH_SEEDS, Crops.SQUASH),
                    Map.entry(Crops.BOK_CHOY_SEEDS, Crops.BOK_CHOY),
                    Map.entry(Crops.BROCCOLI_SEEDS, Crops.BROCCOLI),
                    Map.entry(Crops.CUCUMBER_SEEDS, Crops.CUCUMBER),
                    Map.entry(Crops.BASIL_SEEDS, Crops.BASIL),
                    Map.entry(Crops.SPINACH_SEEDS, Crops.SPINACH),
                    Map.entry(Crops.MINT_SEEDS, Crops.MINT),
                    Map.entry(Crops.CHILI_PEPPER_SEEDS, Crops.CHILI_PEPPER),
                    Map.entry(Crops.PARSLEY_SEEDS, Crops.PARSLEY),
                    Map.entry(Crops.ASPARAGUS_SEEDS, Crops.ASPARAGUS),
                    Map.entry(Crops.GREEN_ONION_SEEDS, Crops.GREEN_ONION),
                    Map.entry(Crops.CAULIFLOWER_SEEDS, Crops.CAULIFLOWER),
                    Map.entry(Crops.CANTALOUPE_SEEDS, Crops.CANTALOUPE),
                    Map.entry(Crops.HONEYDEW_MELON_SEEDS, Crops.HONEYDEW_MELON),
                    Map.entry(Crops.AVOCADO_PIT, Crops.AVOCADO),
                    Map.entry(Crops.LYCHEE_SAPLING, Crops.LYCHEE),
                    Map.entry(Crops.BANANA_SAPLING, Crops.BANANA),
                    Map.entry(Crops.VANILLA_PLANT, Crops.VANILLA_BEANS));

    private GastroObtainability() {}

    public static Set<SlimefunItemId> expandPlantHarvest(Set<SlimefunItemId> obtainable) {
        Set<SlimefunItemId> expanded = new HashSet<>(obtainable);
        for (Map.Entry<SlimefunItemId, SlimefunItemId> entry : SEED_TO_CROP.entrySet()) {
            if (obtainable.contains(entry.getKey())) {
                expanded.add(entry.getValue());
            }
        }
        for (SlimefunItemId plant : GastroCropHarvestDrops.simplePlants()) {
            if (obtainable.contains(plant)) {
                expanded.add(plant);
            }
        }
        return Set.copyOf(expanded);
    }

    public static Optional<SlimefunItemId> cropForSeed(SlimefunItemId seed) {
        return Optional.ofNullable(SEED_TO_CROP.get(seed));
    }

    public static Set<SlimefunItemId> workstationSlimefunLoot() {
        HashSet<SlimefunItemId> ids = new HashSet<>();
        for (LogicalItemStack stack : GastroMachineRecipes.fishingLoot()) {
            stack.slimefunId().ifPresent(ids::add);
        }
        for (LogicalItemStack stack : GastroMachineRecipes.huntingTrapLoot()) {
            stack.slimefunId().ifPresent(ids::add);
        }
        return Set.copyOf(ids);
    }
}
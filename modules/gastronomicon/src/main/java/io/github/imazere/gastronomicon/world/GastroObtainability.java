package io.github.imazere.gastronomicon.world;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.gastronomicon.crops.GastroCropCatalog;
import io.github.imazere.gastronomicon.crops.GastroCropHarvestDrops;
import io.github.imazere.gastronomicon.machines.GastroMachineRecipes;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Survival obtainability helpers (wild harvest, machines, planting harvest parity). */
public final class GastroObtainability {
    private GastroObtainability() {}

    public static Set<SlimefunItemId> expandPlantHarvest(Set<SlimefunItemId> obtainable) {
        Set<SlimefunItemId> expanded = new HashSet<>(obtainable);
        for (SlimefunItemId seed : obtainable) {
            GastroCropCatalog.spec(seed).ifPresent(spec -> {
                expanded.add(spec.harvestCrop());
                expanded.add(spec.plantBlock());
                spec.stemBlock().ifPresent(expanded::add);
            });
        }
        for (SlimefunItemId plant : GastroCropHarvestDrops.simplePlants()) {
            if (obtainable.contains(plant)) {
                expanded.add(plant);
            }
        }
        return Set.copyOf(expanded);
    }

    public static Optional<SlimefunItemId> cropForSeed(SlimefunItemId seed) {
        return GastroCropCatalog.spec(seed).map(GastroCropCatalog.Spec::harvestCrop);
    }

    public static Set<SlimefunItemId> workstationSlimefunLoot() {
        HashSet<SlimefunItemId> ids = new HashSet<>();
        for (LogicalItemStack stack : GastroMachineRecipes.fishingLoot()) {
            stack.slimefunId().ifPresent(ids::add);
        }
        for (LogicalItemStack stack : GastroMachineRecipes.huntingTrapLoot()) {
            stack.slimefunId().ifPresent(ids::add);
        }
        ids.add(io.github.imazere.gastronomicon.items.Crops.CRAB);
        return Set.copyOf(ids);
    }
}
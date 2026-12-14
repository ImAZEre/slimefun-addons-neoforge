package io.github.imazere.exoticgarden.world;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import io.github.imazere.exoticgarden.items.MagicalPlants;

class ExoticEssenceObtainabilityTest {
    @Test
    void essenceMapsForEveryMagicalPlant() {
        for (var plant : MagicalPlants.ALL_PLANTS) {
            assertTrue(
                    ExoticObtainability.essenceForPlant(plant).isPresent(),
                    () -> "missing essence for " + plant);
        }
    }

    @Test
    void expandHarvestAddsEssenceWhenPlantReachableWithoutSeedingAllPlants() {
        Set<io.github.imazere.slimefun.api.item.SlimefunItemId> have = new HashSet<>();
        have.add(MagicalPlants.DIRT_PLANT);
        var expanded = ExoticObtainability.expandHarvest(have);
        assertTrue(expanded.contains(MagicalPlants.DIRT_ESSENCE));
    }
}
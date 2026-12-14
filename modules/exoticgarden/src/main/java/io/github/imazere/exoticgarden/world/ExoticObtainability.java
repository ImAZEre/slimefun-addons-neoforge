package io.github.imazere.exoticgarden.world;

import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.exoticgarden.harvest.ExoticHarvestProducts;
import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Expand wild bootstrap with harvest parity (bush → crop, magical plant → essence). */
public final class ExoticObtainability {
    private static final Map<SlimefunItemId, SlimefunItemId> ESSENCE_BY_PLANT =
            Map.ofEntries(
                    Map.entry(MagicalPlants.DIRT_PLANT, MagicalPlants.DIRT_ESSENCE),
                    Map.entry(MagicalPlants.COAL_PLANT, MagicalPlants.COAL_ESSENCE),
                    Map.entry(MagicalPlants.IRON_PLANT, MagicalPlants.IRON_ESSENCE),
                    Map.entry(MagicalPlants.GOLD_PLANT, MagicalPlants.GOLD_ESSENCE),
                    Map.entry(MagicalPlants.COPPER_PLANT, MagicalPlants.COPPER_ESSENCE),
                    Map.entry(MagicalPlants.ALUMINUM_PLANT, MagicalPlants.ALUMINUM_ESSENCE),
                    Map.entry(MagicalPlants.TIN_PLANT, MagicalPlants.TIN_ESSENCE),
                    Map.entry(MagicalPlants.SILVER_PLANT, MagicalPlants.SILVER_ESSENCE),
                    Map.entry(MagicalPlants.LEAD_PLANT, MagicalPlants.LEAD_ESSENCE),
                    Map.entry(MagicalPlants.REDSTONE_PLANT, MagicalPlants.REDSTONE_ESSENCE),
                    Map.entry(MagicalPlants.LAPIS_PLANT, MagicalPlants.LAPIS_ESSENCE),
                    Map.entry(MagicalPlants.ENDER_PLANT, MagicalPlants.ENDER_ESSENCE),
                    Map.entry(MagicalPlants.QUARTZ_PLANT, MagicalPlants.QUARTZ_ESSENCE),
                    Map.entry(MagicalPlants.DIAMOND_PLANT, MagicalPlants.DIAMOND_ESSENCE),
                    Map.entry(MagicalPlants.EMERALD_PLANT, MagicalPlants.EMERALD_ESSENCE),
                    Map.entry(MagicalPlants.NETHERITE_PLANT, MagicalPlants.NETHERITE_ESSENCE),
                    Map.entry(MagicalPlants.GLOWSTONE_PLANT, MagicalPlants.GLOWSTONE_ESSENCE),
                    Map.entry(MagicalPlants.OBSIDIAN_PLANT, MagicalPlants.OBSIDIAN_ESSENCE),
                    Map.entry(MagicalPlants.SLIME_PLANT, MagicalPlants.SLIME_ESSENCE));

    private ExoticObtainability() {}

    public static Set<SlimefunItemId> expandHarvest(Set<SlimefunItemId> obtainable) {
        Set<SlimefunItemId> expanded = new HashSet<>(obtainable);
        for (SlimefunItemId bush : Plants.ALL_BUSHES) {
            if (!obtainable.contains(bush)) {
                continue;
            }
            ExoticHarvestProducts.cropForBush(bush).ifPresent(expanded::add);
        }
        for (Map.Entry<SlimefunItemId, SlimefunItemId> entry : ESSENCE_BY_PLANT.entrySet()) {
            if (obtainable.contains(entry.getKey())) {
                expanded.add(entry.getValue());
            }
        }
        return Set.copyOf(expanded);
    }

    public static Optional<SlimefunItemId> essenceForPlant(SlimefunItemId plant) {
        return Optional.ofNullable(ESSENCE_BY_PLANT.get(plant));
    }
}
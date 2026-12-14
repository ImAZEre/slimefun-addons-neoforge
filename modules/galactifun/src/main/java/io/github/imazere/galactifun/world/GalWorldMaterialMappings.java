package io.github.imazere.galactifun.world;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Upstream {@code AlienWorld#addBlockMapping}: breaking a vanilla block on a planet drops a Galactifun
 * material.
 */
public final class GalWorldMaterialMappings {
    public record Mapping(String dimensionId, String brokenBlockId, SlimefunItemId drop) {}

    private static final List<Mapping> MAPPINGS = new ArrayList<>();

    private GalWorldMaterialMappings() {}

    public static void bootstrap() {
        if (!MAPPINGS.isEmpty()) {
            return;
        }
        map("galactifun:moon", "minecraft:light_gray_concrete_powder", Materials.MOON_DUST);
        map("galactifun:moon", "minecraft:andesite", Materials.MOON_ROCK);
        map("galactifun:moon", "minecraft:gold_ore", Materials.MOON_CHEESE);
        map("galactifun:mars", "minecraft:red_sand", Materials.MARS_DUST);
        map("galactifun:mars", "minecraft:terracotta", Materials.MARS_ROCK);
        map("galactifun:mars", Materials.FALLEN_METEOR.toString(), Materials.FALLEN_METEOR);
        map("galactifun:titan", "minecraft:packed_ice", Materials.DRY_ICE);
        map("galactifun:titan", "minecraft:blue_ice", Materials.METHANE_ICE);
        map("galactifun:titan", Materials.LASERITE_ORE.toString(), Materials.LASERITE_ORE);
        map("galactifun:venus", "minecraft:yellow_terracotta", Materials.SULFUR_BLOCK);
        map("galactifun:venus", "minecraft:magma_block", Materials.VENTSTONE);
        map("galactifun:io", "minecraft:yellow_terracotta", Materials.SULFUR_BLOCK);
    }

    public static List<Mapping> all() {
        return List.copyOf(MAPPINGS);
    }

    public static Optional<SlimefunItemId> dropFor(String dimensionId, String brokenBlockId) {
        for (Mapping mapping : MAPPINGS) {
            if (mapping.dimensionId().equals(dimensionId) && mapping.brokenBlockId().equals(brokenBlockId)) {
                return Optional.of(mapping.drop());
            }
        }
        return Optional.empty();
    }

    private static void map(String dimensionId, String brokenBlockId, SlimefunItemId drop) {
        MAPPINGS.add(new Mapping(dimensionId, brokenBlockId, drop));
    }
}
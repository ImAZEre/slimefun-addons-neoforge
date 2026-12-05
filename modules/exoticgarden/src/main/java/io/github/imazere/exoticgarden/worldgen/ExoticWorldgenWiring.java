package io.github.imazere.exoticgarden.worldgen;

import java.util.Objects;

import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.worldgen.PlantFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.StructureFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.WorldgenRegistry;

/** Registers ExoticGarden bushes / saplings into {@link WorldgenRegistry}. */
public final class ExoticWorldgenWiring {
    private ExoticWorldgenWiring() {}

    public static int register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        WorldgenRegistry worldgen = api.worldgen();
        int count = 0;

        for (SlimefunItemId bush : Plants.ALL_BUSHES) {
            worldgen.registerPlant(
                    PlantFeatureDefinition.builder(bush)
                            .plantBlock(bush)
                            .soilBlock("minecraft:grass_block")
                            .triesPerChunk(3)
                            .dimension("minecraft:overworld")
                            .biome("minecraft:plains")
                            .biome("minecraft:forest")
                            .build());
            count++;
        }

        for (SlimefunItemId sapling : saplings()) {
            worldgen.registerStructure(
                    StructureFeatureDefinition.builder(sapling)
                            .schematicId(sapling.namespace() + ":trees/" + sapling.path())
                            .rarityWeight(8)
                            .yRange(60, 120)
                            .dimension("minecraft:overworld")
                            .biome("minecraft:forest")
                            .build());
            count++;
        }
        return count;
    }

    private static SlimefunItemId[] saplings() {
        return new SlimefunItemId[] {
            Trees.OAK_APPLE_SAPLING,
            Trees.COCONUT_SAPLING,
            Trees.CHERRY_SAPLING,
            Trees.POMEGRANATE_SAPLING,
            Trees.LEMON_SAPLING,
            Trees.PLUM_SAPLING,
            Trees.LIME_SAPLING,
            Trees.ORANGE_SAPLING,
            Trees.PEACH_SAPLING,
            Trees.PEAR_SAPLING,
            Trees.DRAGON_FRUIT_SAPLING
        };
    }
}

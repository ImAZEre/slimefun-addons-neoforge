package io.github.imazere.exoticgarden.worldgen;

import java.util.Objects;

import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.worldgen.PlantFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.StructureFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.WorldgenRegistry;

/** Registers ExoticGarden bushes / saplings / magical plants into {@link WorldgenRegistry}. */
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
                            .biome("#minecraft:is_overworld")
                            .biome("#minecraft:is_forest")
                            .build());
            count++;
        }

        for (SlimefunItemId sapling : saplings()) {
            worldgen.registerStructure(
                    StructureFeatureDefinition.builder(sapling)
                            .schematicId(sapling.namespace() + ":trees/" + sapling.path())
                            .placeBlock(sapling.toString())
                            .rarityWeight(8)
                            .yRange(60, 120)
                            .dimension("minecraft:overworld")
                            .biome("#minecraft:is_forest")
                            .biome("#minecraft:is_jungle")
                            .build());
            count++;
        }

        // Magical nether / end plants — core nether/end biome_modifiers inject these features.
        worldgen.registerPlant(
                PlantFeatureDefinition.builder(MagicalPlants.NETHERITE_PLANT)
                        .plantBlock(MagicalPlants.NETHERITE_PLANT)
                        .soilBlock("minecraft:netherrack")
                        .triesPerChunk(1)
                        .dimension("minecraft:the_nether")
                        .biome("#minecraft:is_nether")
                        .build());
        count++;
        worldgen.registerPlant(
                PlantFeatureDefinition.builder(MagicalPlants.ENDER_PLANT)
                        .plantBlock(MagicalPlants.ENDER_PLANT)
                        .soilBlock("minecraft:end_stone")
                        .triesPerChunk(1)
                        .dimension("minecraft:the_end")
                        .biome("#minecraft:is_end")
                        .build());
        count++;
        worldgen.registerPlant(
                PlantFeatureDefinition.builder(MagicalPlants.GLOWSTONE_PLANT)
                        .plantBlock(MagicalPlants.GLOWSTONE_PLANT)
                        .soilBlock("minecraft:netherrack")
                        .triesPerChunk(2)
                        .dimension("minecraft:the_nether")
                        .biome("#minecraft:is_nether")
                        .build());
        count++;
        worldgen.registerPlant(
                PlantFeatureDefinition.builder(MagicalPlants.QUARTZ_PLANT)
                        .plantBlock(MagicalPlants.QUARTZ_PLANT)
                        .soilBlock("minecraft:netherrack")
                        .triesPerChunk(2)
                        .dimension("minecraft:the_nether")
                        .biome("#minecraft:is_nether")
                        .build());
        count++;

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

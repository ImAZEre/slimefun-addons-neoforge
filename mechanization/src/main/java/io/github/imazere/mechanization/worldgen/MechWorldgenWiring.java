package io.github.imazere.mechanization.worldgen;

import java.util.Objects;

import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.worldgen.OreFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.WorldgenRegistry;

/** Registers Mechanization tin / titanium / uranium ores into {@link WorldgenRegistry}. */
public final class MechWorldgenWiring {
    private MechWorldgenWiring() {}

    public static void register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        WorldgenRegistry worldgen = api.worldgen();

        // Y / vein sizes aligned to datapack register_ores.mcfunction scoreboards.
        worldgen.registerOre(
                OreFeatureDefinition.builder(Materials.TIN_ORE)
                        .oreBlock(Materials.TIN_ORE)
                        .replaceBlock("minecraft:stone")
                        .veinSize(6)
                        .countPerChunk(10)
                        .yRange(-16, 32)
                        .biome("#minecraft:is_overworld")
                        .dimension("minecraft:overworld")
                        .build());
        worldgen.registerOre(
                OreFeatureDefinition.builder(Materials.TIN_ORE_DEEPSLATE)
                        .oreBlock(Materials.TIN_ORE_DEEPSLATE)
                        .replaceBlock("minecraft:deepslate")
                        .veinSize(6)
                        .countPerChunk(8)
                        .yRange(-64, 0)
                        .biome("#minecraft:is_overworld")
                        .dimension("minecraft:overworld")
                        .build());
        worldgen.registerOre(
                OreFeatureDefinition.builder(Materials.TITANIUM_ORE)
                        .oreBlock(Materials.TITANIUM_ORE)
                        .replaceBlock("minecraft:stone")
                        .veinSize(4)
                        .countPerChunk(6)
                        .yRange(-60, -28)
                        .biome("#minecraft:is_overworld")
                        .dimension("minecraft:overworld")
                        .build());
        worldgen.registerOre(
                OreFeatureDefinition.builder(Materials.TITANIUM_ORE_DEEPSLATE)
                        .oreBlock(Materials.TITANIUM_ORE_DEEPSLATE)
                        .replaceBlock("minecraft:deepslate")
                        .veinSize(4)
                        .countPerChunk(5)
                        .yRange(-64, -28)
                        .biome("#minecraft:is_overworld")
                        .dimension("minecraft:overworld")
                        .build());
        worldgen.registerOre(
                OreFeatureDefinition.builder(Materials.URANIUM_ORE)
                        .oreBlock(Materials.URANIUM_ORE)
                        .replaceBlock("minecraft:stone")
                        .veinSize(3)
                        .countPerChunk(4)
                        .yRange(-48, -16)
                        .biome("#minecraft:is_overworld")
                        .dimension("minecraft:overworld")
                        .build());
        worldgen.registerOre(
                OreFeatureDefinition.builder(Materials.URANIUM_ORE_DEEPSLATE)
                        .oreBlock(Materials.URANIUM_ORE_DEEPSLATE)
                        .replaceBlock("minecraft:deepslate")
                        .veinSize(3)
                        .countPerChunk(3)
                        .yRange(-64, -16)
                        .biome("#minecraft:is_overworld")
                        .dimension("minecraft:overworld")
                        .build());
    }
}

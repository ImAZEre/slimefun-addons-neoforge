package io.github.imazere.slimefunwarfare.worldgen;

import java.util.Objects;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.worldgen.OreFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.StructureFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.WorldgenRegistry;
import io.github.imazere.slimefunwarfare.items.RareEarths;
import io.github.imazere.slimefunwarfare.items.SpaceResources;

/**
 * Registers Warfare monazite ore + rare-earth deposit structure markers into
 * {@link WorldgenRegistry}.
 */
public final class WarfareWorldgenWiring {
    private WarfareWorldgenWiring() {}

    public static void register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        WorldgenRegistry worldgen = api.worldgen();
        worldgen.registerOre(
                OreFeatureDefinition.builder(SpaceResources.OSMIUM_METEOR)
                        .oreBlock(SpaceResources.OSMIUM_METEOR)
                        .replaceBlock("minecraft:end_stone")
                        .veinSize(1)
                        .countPerChunk(2)
                        .yRange(20, 80)
                        .biome("#minecraft:is_end")
                        .dimension("minecraft:the_end")
                        .build());
        worldgen.registerOre(
                OreFeatureDefinition.builder(SpaceResources.SEGGANESSON_METEOR)
                        .oreBlock(SpaceResources.SEGGANESSON_METEOR)
                        .replaceBlock("minecraft:end_stone")
                        .veinSize(1)
                        .countPerChunk(1)
                        .yRange(30, 90)
                        .biome("#minecraft:is_end")
                        .dimension("minecraft:the_end")
                        .build());
        worldgen.registerOre(
                OreFeatureDefinition.builder(RareEarths.MONAZITE)
                        .oreBlock(RareEarths.MONAZITE)
                        .replaceBlock("minecraft:stone")
                        .veinSize(3)
                        .countPerChunk(4)
                        .yRange(-48, 32)
                        .biome("#minecraft:is_overworld")
                        .dimension("minecraft:overworld")
                        .build());

        // Datapack NBT under data/slimefunwarfare/structure/structures/ embeds BoundBlock ids
        // (monazite / ndfeb_alloy_block); placeBlock remains marker fallback if template missing.
        worldgen.registerStructure(
                StructureFeatureDefinition.builder(RareEarths.TERFENOL_D_BLOCK)
                        .schematicId("slimefunwarfare:structures/rare_earth_deposit")
                        .placeBlock(RareEarths.MONAZITE.toString())
                        .rarityWeight(24)
                        .yRange(40, 90)
                        .biome("#minecraft:is_overworld")
                        .dimension("minecraft:overworld")
                        .build());

        worldgen.registerStructure(
                StructureFeatureDefinition.builder(RareEarths.NDFEB_ALLOY_BLOCK)
                        .schematicId("slimefunwarfare:structures/nether_alloy_cache")
                        .placeBlock(RareEarths.NDFEB_ALLOY_BLOCK.toString())
                        .rarityWeight(40)
                        .yRange(20, 100)
                        .biome("#minecraft:is_nether")
                        .dimension("minecraft:the_nether")
                        .build());
    }
}

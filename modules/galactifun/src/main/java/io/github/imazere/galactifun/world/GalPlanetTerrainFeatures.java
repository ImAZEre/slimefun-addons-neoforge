package io.github.imazere.galactifun.world;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;

/** Upstream {@code LakePopulator}, {@code VolcanoPopulator}, and Mars {@code generateMore} / debris. */
public final class GalPlanetTerrainFeatures {
    private GalPlanetTerrainFeatures() {}

    private static final int SET_BLOCK_FLAGS = 3;

    public static void populateChunk(
            WorldGenLevel level,
            ChunkAccess chunk,
            GalPlanetTerrainProfile profile,
            GalSimplexOctave terrainNoise,
            GalSimplexOctave craterNoise,
            RandomSource random) {
        String dim = profile.dimensionKey();
        if (dim.equals("galactifun:venus") || dim.equals("galactifun:io")) {
            placeLavaLakes(level, chunk, profile, terrainNoise, craterNoise, random, 75);
            placeVolcano(level, chunk, profile, terrainNoise, craterNoise, random, 117);
        } else if (dim.equals("galactifun:titan")) {
            placeWaterLakes(level, chunk, profile, terrainNoise, craterNoise, random, 58);
        } else if (dim.equals("galactifun:mars")) {
            carveMarsCaves(level, chunk, profile, terrainNoise, craterNoise, random);
            placeMarsSurfaceFeatures(level, chunk, profile, terrainNoise, craterNoise, random);
            placeFallenMeteorDeposits(level, chunk, profile, terrainNoise, craterNoise, random);
        } else if (dim.equals("galactifun:moon")) {
            placeFallenMeteorDeposits(level, chunk, profile, terrainNoise, craterNoise, random);
        }
    }

    private static void placeFallenMeteorDeposits(
            WorldGenLevel level,
            ChunkAccess chunk,
            GalPlanetTerrainProfile profile,
            GalSimplexOctave terrainNoise,
            GalSimplexOctave craterNoise,
            RandomSource random) {
        if (random.nextFloat() > 0.06f) {
            return;
        }
        net.minecraft.world.level.block.Block meteor =
                net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(
                        net.minecraft.resources.Identifier.parse("galactifun:fallen_meteor"));
        if (meteor == null || meteor.defaultBlockState().isAir()) {
            return;
        }
        BlockState state = meteor.defaultBlockState();
        int worldX = chunk.getPos().getBlockX(random.nextInt(16));
        int worldZ = chunk.getPos().getBlockZ(random.nextInt(16));
        int surface =
                GalSimpleAlienWorldGenerator.surfaceHeight(
                        worldX, worldZ, profile, terrainNoise, craterNoise);
        BlockPos pos = new BlockPos(worldX, surface, worldZ);
        level.setBlock(pos, state, SET_BLOCK_FLAGS);
        for (int dy = 1; dy <= 2 && random.nextBoolean(); dy++) {
            level.setBlock(pos.below(dy), state, SET_BLOCK_FLAGS);
        }
    }

    private static void placeLavaLakes(
            WorldGenLevel level,
            ChunkAccess chunk,
            GalPlanetTerrainProfile profile,
            GalSimplexOctave terrainNoise,
            GalSimplexOctave craterNoise,
            RandomSource random,
            int maxY) {
        BlockState lava = Blocks.LAVA.defaultBlockState();
        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                int worldX = chunk.getPos().getBlockX(localX);
                int worldZ = chunk.getPos().getBlockZ(localZ);
                int surface =
                        GalSimpleAlienWorldGenerator.surfaceHeight(
                                worldX, worldZ, profile, terrainNoise, craterNoise);
                int fillTo = Math.min(maxY, surface);
                for (int y = level.getMinY() + 1; y < fillTo; y++) {
                    BlockPos pos = new BlockPos(worldX, y, worldZ);
                    if (level.getBlockState(pos).isAir()) {
                        level.setBlock(pos, lava, SET_BLOCK_FLAGS);
                    }
                }
            }
        }
    }

    private static void placeWaterLakes(
            WorldGenLevel level,
            ChunkAccess chunk,
            GalPlanetTerrainProfile profile,
            GalSimplexOctave terrainNoise,
            GalSimplexOctave craterNoise,
            RandomSource random,
            int maxY) {
        BlockState water = Blocks.WATER.defaultBlockState();
        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                int worldX = chunk.getPos().getBlockX(localX);
                int worldZ = chunk.getPos().getBlockZ(localZ);
                int surface =
                        GalSimpleAlienWorldGenerator.surfaceHeight(
                                worldX, worldZ, profile, terrainNoise, craterNoise);
                int fillTo = Math.min(maxY, surface);
                for (int y = level.getMinY() + 1; y < fillTo; y++) {
                    BlockPos pos = new BlockPos(worldX, y, worldZ);
                    if (level.getBlockState(pos).isAir()) {
                        level.setBlock(pos, water, SET_BLOCK_FLAGS);
                    }
                }
            }
        }
    }

    private static void placeVolcano(
            WorldGenLevel level,
            ChunkAccess chunk,
            GalPlanetTerrainProfile profile,
            GalSimplexOctave terrainNoise,
            GalSimplexOctave craterNoise,
            RandomSource random,
            int minSurfaceY) {
        int worldX = chunk.getPos().getBlockX(random.nextInt(16));
        int worldZ = chunk.getPos().getBlockZ(random.nextInt(16));
        int surface =
                GalSimpleAlienWorldGenerator.surfaceHeight(
                        worldX, worldZ, profile, terrainNoise, craterNoise);
        if (surface < minSurfaceY) {
            return;
        }
        BlockPos top = new BlockPos(worldX, surface + 1, worldZ);
        level.setBlock(top, Blocks.LAVA.defaultBlockState(), SET_BLOCK_FLAGS);
        for (int i = 1; i <= 7; i++) {
            level.setBlock(top.below(i), Blocks.MAGMA_BLOCK.defaultBlockState(), SET_BLOCK_FLAGS);
        }
    }

    private static void carveMarsCaves(
            WorldGenLevel level,
            ChunkAccess chunk,
            GalPlanetTerrainProfile profile,
            GalSimplexOctave terrainNoise,
            GalSimplexOctave craterNoise,
            RandomSource random) {
        long seed = level.getSeed();
        GalSimplexOctave caveNoise = new GalSimplexOctave(seed + 97, 4, 0.05);
        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                int worldX = chunk.getPos().getBlockX(localX);
                int worldZ = chunk.getPos().getBlockZ(localZ);
                int surface =
                        GalSimpleAlienWorldGenerator.surfaceHeight(
                                worldX, worldZ, profile, terrainNoise, craterNoise);
                int maxCarve = surface - 16;
                for (int y = level.getMinY() + 1; y < maxCarve; y++) {
                    double density =
                            caveNoise.noise(worldX + y * 0.31, worldZ - y * 0.17, 0.5, 0.5);
                    if (Math.abs(density) < 0.03) {
                        BlockPos pos = new BlockPos(worldX, y, worldZ);
                        BlockState state = level.getBlockState(pos);
                        if (!state.isAir() && !state.is(Blocks.BEDROCK)) {
                            level.setBlock(pos, Blocks.CAVE_AIR.defaultBlockState(), SET_BLOCK_FLAGS);
                        }
                    }
                }
            }
        }
    }

    private static void placeMarsSurfaceFeatures(
            WorldGenLevel level,
            ChunkAccess chunk,
            GalPlanetTerrainProfile profile,
            GalSimplexOctave terrainNoise,
            GalSimplexOctave craterNoise,
            RandomSource random) {
        if (random.nextFloat() < 0.01f) {
            int worldX = chunk.getPos().getBlockX(random.nextInt(16));
            int worldZ = chunk.getPos().getBlockZ(random.nextInt(16));
            int surface =
                    GalSimpleAlienWorldGenerator.surfaceHeight(
                            worldX, worldZ, profile, terrainNoise, craterNoise);
            BlockPos air = new BlockPos(worldX, surface + 1, worldZ);
            if (level.getBlockState(air).isAir()) {
                level.setBlock(air, Blocks.ANCIENT_DEBRIS.defaultBlockState(), SET_BLOCK_FLAGS);
            }
        }
        if (random.nextFloat() < 0.5f) {
            int radius = 1 + random.nextInt(4);
            int centerX = chunk.getPos().getBlockX(random.nextInt(16));
            int centerZ = chunk.getPos().getBlockZ(random.nextInt(16));
            int y = level.getMinY() + 1 + random.nextInt(30);
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (dx * dx + dz * dz > radius * radius) {
                        continue;
                    }
                    BlockPos pos = new BlockPos(centerX + dx, y, centerZ + dz);
                    if (!level.getBlockState(pos).isAir()) {
                        level.setBlock(pos, Blocks.PACKED_ICE.defaultBlockState(), SET_BLOCK_FLAGS);
                    }
                }
            }
        }
    }
}
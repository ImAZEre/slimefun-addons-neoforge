package io.github.imazere.galactifun.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;

/** Upstream {@code LakePopulator}, {@code VolcanoPopulator}, and Mars {@code generateMore} / debris. */
public final class GalPlanetTerrainFeatures {
    private GalPlanetTerrainFeatures() {}

    public static void populateChunk(
            ServerLevel level,
            LevelChunk chunk,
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
        }
    }

    private static void placeLavaLakes(
            ServerLevel level,
            LevelChunk chunk,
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
                        level.setBlockAndUpdate(pos, lava);
                    }
                }
            }
        }
    }

    private static void placeWaterLakes(
            ServerLevel level,
            LevelChunk chunk,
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
                        level.setBlockAndUpdate(pos, water);
                    }
                }
            }
        }
    }

    private static void placeVolcano(
            ServerLevel level,
            LevelChunk chunk,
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
        level.setBlockAndUpdate(top, Blocks.LAVA.defaultBlockState());
        for (int i = 1; i <= 7; i++) {
            level.setBlockAndUpdate(top.below(i), Blocks.MAGMA_BLOCK.defaultBlockState());
        }
    }

    private static void carveMarsCaves(
            ServerLevel level,
            LevelChunk chunk,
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
                            level.setBlockAndUpdate(pos, Blocks.CAVE_AIR.defaultBlockState());
                        }
                    }
                }
            }
        }
    }

    private static void placeMarsSurfaceFeatures(
            ServerLevel level,
            LevelChunk chunk,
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
                level.setBlockAndUpdate(air, Blocks.ANCIENT_DEBRIS.defaultBlockState());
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
                        level.setBlockAndUpdate(pos, Blocks.PACKED_ICE.defaultBlockState());
                    }
                }
            }
        }
    }
}
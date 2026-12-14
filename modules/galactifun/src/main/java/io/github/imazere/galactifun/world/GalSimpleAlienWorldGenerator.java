package io.github.imazere.galactifun.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * Upstream {@link io.github.addoncommunity.galactifun.api.worlds.SimpleAlienWorld} height + column
 * generation (Simplex + optional craters).
 */
public final class GalSimpleAlienWorldGenerator {
    private GalSimpleAlienWorldGenerator() {}

    /** Legacy chunk-load path; prefer {@link GalAlienChunkGenerator} native terrain. */
    @Deprecated
    public static void generateChunk(ServerLevel level, LevelChunk chunk, GalPlanetTerrainProfile profile) {
        generateChunk(chunk, level.getSeed(), profile);
    }

    public static void generateChunk(ChunkAccess chunk, long seed, GalPlanetTerrainProfile profile) {
        GalSimplexOctave terrainNoise = new GalSimplexOctave(seed, profile.octaves(), profile.scale());
        GalSimplexOctave craterNoise =
                profile.craterSettings() == null
                        ? null
                        : new GalSimplexOctave(
                                seed + 31,
                                profile.craterSettings().octaves(),
                                profile.craterSettings().scale());
        RandomSource random =
                RandomSource.create(seed ^ chunk.getPos().getBlockX(8) ^ chunk.getPos().getBlockZ(8));
        Heightmap oceanFloor = chunk.getOrCreateHeightmapUnprimed(Heightmap.Types.OCEAN_FLOOR_WG);
        Heightmap worldSurface = chunk.getOrCreateHeightmapUnprimed(Heightmap.Types.WORLD_SURFACE_WG);
        int minY = chunk.getMinY();

        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                int worldX = chunk.getPos().getBlockX(localX);
                int worldZ = chunk.getPos().getBlockZ(localZ);
                int height = surfaceHeight(worldX, worldZ, profile, terrainNoise, craterNoise);
                rebuildColumn(chunk, worldX, worldZ, height, profile, random, minY, oceanFloor, worldSurface);
            }
        }
    }

    static int surfaceHeight(
            int worldX,
            int worldZ,
            GalPlanetTerrainProfile profile,
            GalSimplexOctave terrainNoise,
            GalSimplexOctave craterNoise) {
        double noise =
                terrainNoise.noise(worldX, worldZ, profile.frequency(), profile.amplitude());
        if (profile.smoothenTerrain()) {
            noise *= noise;
        }
        if (craterNoise != null && profile.craterSettings() != null) {
            double crater =
                    craterNoise.noise(
                            worldX,
                            worldZ,
                            profile.craterSettings().frequency(),
                            profile.craterSettings().amplitude());
            crater += 1.0 - profile.craterSettings().noiseDepth();
            if (crater < 0) {
                noise += crater;
            }
        }
        double temp = profile.averageHeight() + profile.maxDeviation() * noise;
        int height = temp >= 0 ? (int) temp : (int) temp - 1;
        return Math.clamp(height, levelMin(profile) + 4, profile.averageHeight() + profile.maxDeviation() + 8);
    }

    private static int levelMin(GalPlanetTerrainProfile profile) {
        return -64;
    }

    private static void rebuildColumn(
            ChunkAccess chunk,
            int worldX,
            int worldZ,
            int surfaceY,
            GalPlanetTerrainProfile profile,
            RandomSource random,
            int minY,
            Heightmap oceanFloor,
            Heightmap worldSurface) {
        BlockState bedrock = Blocks.BEDROCK.defaultBlockState();
        setTerrainBlock(chunk, worldX, minY, worldZ, bedrock, oceanFloor, worldSurface);

        int bodyTop = surfaceY - profile.surfaceDepth();
        for (int y = minY + 1; y < bodyTop; y++) {
            BlockState filler = profile.filler().defaultBlockState();
            if (profile.rareOre().isPresent() && y > bodyTop - 4 && random.nextFloat() < profile.rareOreChance()) {
                filler = profile.rareOre().get().defaultBlockState();
            }
            if (profile.laseriteBlock().isPresent()
                    && profile.dimensionKey().equals("galactifun:titan")
                    && y > minY + 8
                    && random.nextFloat() < 0.008f) {
                filler = profile.laseriteBlock().get().defaultBlockState();
            }
            setTerrainBlock(chunk, worldX, y, worldZ, filler, oceanFloor, worldSurface);
        }

        int y = surfaceY;
        int placedSurface = 0;
        while (placedSurface < profile.surfaceDepth() && y > minY) {
            setTerrainBlock(
                    chunk,
                    worldX,
                    y,
                    worldZ,
                    profile.surface().defaultBlockState(),
                    oceanFloor,
                    worldSurface);
            placedSurface++;
            y--;
        }
        while (y > bodyTop - profile.subsurfaceDepth() && y > minY) {
            BlockState sub = profile.subsurface().defaultBlockState();
            if (profile.rareOre().isPresent() && random.nextFloat() < profile.rareOreChance() * 0.5f) {
                sub = profile.rareOre().get().defaultBlockState();
            }
            setTerrainBlock(chunk, worldX, y, worldZ, sub, oceanFloor, worldSurface);
            y--;
        }
        int maxY = minY + chunk.getHeight() - 1;
        for (int clearY = surfaceY + 1; clearY <= maxY; clearY++) {
            BlockPos pos = new BlockPos(worldX, clearY, worldZ);
            BlockState existing = chunk.getBlockState(pos);
            if (!existing.isAir() && !existing.liquid()) {
                setTerrainBlock(chunk, worldX, clearY, worldZ, Blocks.AIR.defaultBlockState(), oceanFloor, worldSurface);
            }
        }
    }

    private static void setTerrainBlock(
            ChunkAccess chunk,
            int worldX,
            int y,
            int worldZ,
            BlockState state,
            Heightmap oceanFloor,
            Heightmap worldSurface) {
        int localX = chunk.getPos().getBlockX(0);
        int localZ = chunk.getPos().getBlockZ(0);
        int lx = worldX - localX;
        int lz = worldZ - localZ;
        if (lx < 0 || lx >= 16 || lz < 0 || lz >= 16) {
            return;
        }
        chunk.setBlockState(new BlockPos(lx, y, lz), state, 0);
        oceanFloor.update(lx, y, lz, state);
        worldSurface.update(lx, y, lz, state);
    }
}
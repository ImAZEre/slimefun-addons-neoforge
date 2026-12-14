package io.github.imazere.galactifun.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;

/** Applies planet surface palettes to generated chunks (upstream custom alien generators). */
public final class GalPlanetTerrainDecorator {
    private GalPlanetTerrainDecorator() {}

    public static void decorateChunk(ServerLevel level, LevelChunk chunk, GalPlanetTerrainProfile profile) {
        RandomSource random = level.getRandom();
        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                int worldX = chunk.getPos().getBlockX(localX);
                int worldZ = chunk.getPos().getBlockZ(localZ);
                int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE, worldX, worldZ);
                paintColumn(level, worldX, worldZ, surfaceY, profile, random);
            }
        }
    }

    static void paintColumn(
            ServerLevel level,
            int worldX,
            int worldZ,
            int surfaceY,
            GalPlanetTerrainProfile profile,
            RandomSource random) {
        int y = surfaceY;
        int placedSurface = 0;
        while (placedSurface < profile.surfaceDepth() && y > level.getMinY()) {
            if (replaceIfSolid(level, new BlockPos(worldX, y, worldZ), profile.surface().defaultBlockState())) {
                placedSurface++;
            }
            y--;
        }
        int placedSub = 0;
        while (placedSub < profile.subsurfaceDepth() && y > level.getMinY()) {
            BlockState state = profile.subsurface().defaultBlockState();
            if (profile.rareOre().isPresent() && random.nextFloat() < profile.rareOreChance()) {
                state = profile.rareOre().get().defaultBlockState();
            }
            if (replaceIfSolid(level, new BlockPos(worldX, y, worldZ), state)) {
                placedSub++;
            }
            y--;
        }
    }

    private static boolean replaceIfSolid(ServerLevel level, BlockPos pos, BlockState target) {
        BlockState existing = level.getBlockState(pos);
        if (existing.isAir() || existing.liquid()) {
            return false;
        }
        if (existing.is(target.getBlock())) {
            return true;
        }
        level.setBlockAndUpdate(pos, target);
        return true;
    }
}
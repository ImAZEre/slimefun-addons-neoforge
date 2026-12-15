package io.github.imazere.galactifun.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;

import io.github.imazere.galactifun.bridge.GalAlienGameEvents;

/** Chunk-generation alien spawns (upstream natural mob economy vs player-proximity tick spawn). */
public final class GalAlienNaturalSpawns {
    private static final int MAX_SPAWNS_PER_CHUNK = 2;

    private GalAlienNaturalSpawns() {}

    public static void populateChunk(WorldGenRegion region, String dimensionId, RandomSource random) {
        if (GalAlienCatalog.pickForDimension(dimensionId, random).isEmpty()) {
            return;
        }
        ChunkPos chunkPos = region.getCenter();
        int baseX = chunkPos.getMinBlockX();
        int baseZ = chunkPos.getMinBlockZ();
        int attempts = 1 + random.nextInt(MAX_SPAWNS_PER_CHUNK);
        for (int i = 0; i < attempts; i++) {
            if (random.nextFloat() > 0.65f) {
                continue;
            }
            GalAlienCatalog.pickForDimension(dimensionId, random)
                    .ifPresent(alien -> spawnAlien(region, baseX, baseZ, alien, random));
        }
    }

    private static void spawnAlien(
            WorldGenRegion region, int baseX, int baseZ, GalAlienCatalog.Alien alien, RandomSource random) {
        if (alien.mob() == null) {
            return;
        }
        ServerLevel level = region.getLevel();
        Mob mob = (Mob) alien.mob().create(level, EntitySpawnReason.NATURAL);
        if (mob == null) {
            return;
        }
        int worldX = baseX + random.nextInt(16);
        int worldZ = baseZ + random.nextInt(16);
        int y = region.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, worldX, worldZ);
        mob.setPos(worldX + 0.5, y + 1, worldZ + 0.5);
        mob.setYRot(random.nextFloat() * 360f);
        GalAlienGameEvents.markAlien(mob, alien.id());
        if (region.noCollision(mob)) {
            region.addFreshEntity(mob);
        } else {
            mob.discard();
        }
    }

    /** Dimensions that populate aliens during chunk gen instead of player-proximity ticks. */
    public static boolean usesNaturalChunkSpawns(String dimensionId) {
        return dimensionId.startsWith("galactifun:")
                && !dimensionId.equals("galactifun:earth_orbit");
    }
}
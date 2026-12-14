package io.github.imazere.galactifun.bridge;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.ChunkEvent;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.world.GalPlanetTerrainFeatures;
import io.github.imazere.galactifun.world.GalPlanetTerrainProfile;
import io.github.imazere.galactifun.world.GalSimpleAlienWorldGenerator;
import io.github.imazere.galactifun.world.GalSimplexOctave;

import net.minecraft.util.RandomSource;

@EventBusSubscriber(modid = Galactifun.MOD_ID)
public final class GalPlanetTerrainGameEvents {
    private static final Set<String> DECORATED_CHUNKS = ConcurrentHashMap.newKeySet();

    private GalPlanetTerrainGameEvents() {}

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        if (!(event.getLevel() instanceof ServerLevel level) || !(event.getChunk() instanceof LevelChunk chunk)) {
            return;
        }
        String dimensionId = level.dimension().identifier().toString();
        GalPlanetTerrainProfile profile = GalPlanetTerrainProfile.forDimension(dimensionId).orElse(null);
        if (profile == null) {
            return;
        }
        String key =
                dimensionId
                        + '@'
                        + chunk.getPos().getBlockX(0)
                        + ','
                        + chunk.getPos().getBlockZ(0);
        if (!DECORATED_CHUNKS.add(key)) {
            return;
        }
        GalSimpleAlienWorldGenerator.generateChunk(level, chunk, profile);
        long seed = level.getSeed();
        GalSimplexOctave terrainNoise = new GalSimplexOctave(seed, profile.octaves(), profile.scale());
        GalSimplexOctave craterNoise =
                profile.craterSettings() == null
                        ? null
                        : new GalSimplexOctave(
                                seed + 31,
                                profile.craterSettings().octaves(),
                                profile.craterSettings().scale());
        RandomSource random = RandomSource.create(seed ^ chunk.getPos().hashCode());
        GalPlanetTerrainFeatures.populateChunk(
                level, chunk, profile, terrainNoise, craterNoise, random);
    }
}
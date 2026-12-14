package io.github.imazere.galactifun.world;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.codec.RegistryFixedCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import org.jspecify.annotations.Nullable;

import net.minecraft.core.registries.Registries;

/**
 * Native {@link ChunkGenerator} for galactifun alien dimensions (upstream {@code SimpleAlienWorld} parity vs
 * chunk-load rewrites).
 */
public final class GalAlienChunkGenerator extends ChunkGenerator {
    public static final MapCodec<GalAlienChunkGenerator> CODEC =
            RecordCodecBuilder.mapCodec(
                    i ->
                            i.group(
                                            Identifier.CODEC
                                                    .fieldOf("planet")
                                                    .forGetter(GalAlienChunkGenerator::planetId),
                                            RegistryFixedCodec.create(Registries.BIOME)
                                                    .fieldOf("biome")
                                                    .forGetter(GalAlienChunkGenerator::biome))
                                    .apply(i, GalAlienChunkGenerator::new));

    private final Identifier planetId;
    private final Holder<Biome> biome;

    public GalAlienChunkGenerator(Identifier planetId, Holder<Biome> biome) {
        super(new FixedBiomeSource(biome));
        this.planetId = planetId;
        this.biome = biome;
    }

    public Identifier planetId() {
        return planetId;
    }

    public Holder<Biome> biome() {
        return biome;
    }

  private GalPlanetTerrainProfile profile() {
        return GalPlanetTerrainProfile.forDimension(planetId.toString())
                .orElseThrow(
                        () ->
                                new IllegalStateException(
                                        "No GalPlanetTerrainProfile for planet " + planetId));
    }

    @Override
    protected MapCodec<? extends ChunkGenerator> codec() {
        return CODEC;
    }

    @Override
    public ChunkGeneratorStructureState createState(
            HolderLookup<StructureSet> structureSets, RandomState randomState, long levelSeed) {
        return ChunkGeneratorStructureState.createForFlat(
                randomState,
                levelSeed,
                getOrigin(randomState),
                biomeSource,
                Stream.empty());
    }

    @Override
    public CompletableFuture<ChunkAccess> buildTerrain(
            ChunkAccess chunk,
            Blender blender,
            RandomState randomState,
            StructureManager structureManager,
            BiomeManager biomeManager,
            @Nullable WorldGenRegion region,
            Set<Holder<Biome>> possibleBiomes) {
        GalPlanetTerrainProfile profile = profile();
        long seed = randomState.seed();
        GalSimpleAlienWorldGenerator.generateChunk(chunk, seed, profile);
        if (region != null) {
            GalSimplexOctave terrainNoise =
                    new GalSimplexOctave(seed, profile.octaves(), profile.scale());
            GalSimplexOctave craterNoise =
                    profile.craterSettings() == null
                            ? null
                            : new GalSimplexOctave(
                                    seed + 31,
                                    profile.craterSettings().octaves(),
                                    profile.craterSettings().scale());
            RandomSource random =
                    RandomSource.create(seed ^ chunk.getPos().getBlockX(8) ^ chunk.getPos().getBlockZ(8));
            GalPlanetTerrainFeatures.populateChunk(region, chunk, profile, terrainNoise, craterNoise, random);
        }
        return CompletableFuture.completedFuture(chunk);
    }

    @Override
    public int getBaseHeight(
            int x,
            int z,
            Heightmap.Types type,
            LevelHeightAccessor heightAccessor,
            RandomState randomState) {
        GalPlanetTerrainProfile profile = profile();
        GalSimplexOctave terrain =
                new GalSimplexOctave(randomState.seed(), profile.octaves(), profile.scale());
        GalSimplexOctave crater =
                profile.craterSettings() == null
                        ? null
                        : new GalSimplexOctave(
                                randomState.seed() + 31,
                                profile.craterSettings().octaves(),
                                profile.craterSettings().scale());
        int surface =
                GalSimpleAlienWorldGenerator.surfaceHeight(x, z, profile, terrain, crater);
        return Math.max(surface + 1, heightAccessor.getMinY());
    }

    @Override
    public NoiseColumn getBaseColumn(
            int x, int z, LevelHeightAccessor heightAccessor, RandomState randomState) {
        GalPlanetTerrainProfile profile = profile();
        GalSimplexOctave terrain =
                new GalSimplexOctave(randomState.seed(), profile.octaves(), profile.scale());
        GalSimplexOctave crater =
                profile.craterSettings() == null
                        ? null
                        : new GalSimplexOctave(
                                randomState.seed() + 31,
                                profile.craterSettings().octaves(),
                                profile.craterSettings().scale());
        int surface =
                GalSimpleAlienWorldGenerator.surfaceHeight(x, z, profile, terrain, crater);
        int minY = heightAccessor.getMinY();
        int height = heightAccessor.getHeight();
        BlockState[] states = new BlockState[height];
        for (int i = 0; i < height; i++) {
            states[i] = Blocks.AIR.defaultBlockState();
        }
        states[0] = Blocks.BEDROCK.defaultBlockState();
        int surfaceIndex = Math.clamp(surface - minY, 0, height - 1);
        states[surfaceIndex] = profile.surface().defaultBlockState();
        return new NoiseColumn(minY, states);
    }

    @Override
    public void addDebugScreenInfo(
            List<String> list, RandomState randomState, BlockPos pos, SamplerContext samplerContext) {
        list.add("Galactifun alien: " + planetId);
    }

    @Override
    public void spawnOriginalMobs(WorldGenRegion region) {}

    @Override
    public int getMinY() {
        return -64;
    }

    @Override
    public int getGenDepth() {
        return 384;
    }

    @Override
    public int getSeaLevel() {
        return -63;
    }

    @Override
    public int getSpawnHeight(LevelHeightAccessor heightAccessor) {
        return profile().averageHeight();
    }

    public static Optional<String> generatorTypeFromDimensionJson(String generatorType) {
        if ("galactifun:alien".equals(generatorType)) {
            return Optional.of("galactifun:alien");
        }
        return Optional.empty();
    }
}
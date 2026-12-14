package io.github.imazere.galactifun.world;

import java.util.Map;
import java.util.Optional;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.universe.GalUniverse;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Per-dimension {@code SimpleAlienWorld} parameters + block palette. */
public final class GalPlanetTerrainProfile {
    public record CraterSettings(
            int octaves, double scale, double frequency, double amplitude, double noiseDepth) {

        public static final CraterSettings DEFAULT = new CraterSettings(3, 0.01, 0.5, 0.1, 0.35);
    }

    private static final Map<String, GalPlanetTerrainProfile> BY_DIMENSION =
            Map.ofEntries(
                    Map.entry("galactifun:moon", moon()),
                    Map.entry("galactifun:mars", mars()),
                    Map.entry("galactifun:venus", venus()),
                    Map.entry("galactifun:io", io()),
                    Map.entry("galactifun:titan", titan()),
                    Map.entry("galactifun:europa", iceWorld("galactifun:europa", 62)),
                    Map.entry("galactifun:enceladus", iceWorld("galactifun:enceladus", 58)),
                    Map.entry("galactifun:earth_orbit", orbit()));

    private final String dimensionKey;
    private final Block surface;
    private final int surfaceDepth;
    private final Block subsurface;
    private final int subsurfaceDepth;
    private final Block filler;
    private final Block rareOre;
    private final float rareOreChance;
    private final Optional<Block> laseriteBlock;
    private final int averageHeight;
    private final int maxDeviation;
    private final int octaves;
    private final double scale;
    private final double frequency;
    private final double amplitude;
    private final boolean smoothenTerrain;
    private final CraterSettings craterSettings;

    private GalPlanetTerrainProfile(
            String dimensionKey,
            Block surface,
            int surfaceDepth,
            Block subsurface,
            int subsurfaceDepth,
            Block filler,
            Block rareOre,
            float rareOreChance,
            Optional<Block> laseriteBlock,
            int averageHeight,
            int maxDeviation,
            int octaves,
            double scale,
            double frequency,
            double amplitude,
            boolean smoothenTerrain,
            CraterSettings craterSettings) {
        this.dimensionKey = dimensionKey;
        this.surface = surface;
        this.surfaceDepth = surfaceDepth;
        this.subsurface = subsurface;
        this.subsurfaceDepth = subsurfaceDepth;
        this.filler = filler;
        this.rareOre = rareOre;
        this.rareOreChance = rareOreChance;
        this.laseriteBlock = laseriteBlock;
        this.averageHeight = averageHeight;
        this.maxDeviation = maxDeviation;
        this.octaves = octaves;
        this.scale = scale;
        this.frequency = frequency;
        this.amplitude = amplitude;
        this.smoothenTerrain = smoothenTerrain;
        this.craterSettings = craterSettings;
    }

    public String dimensionKey() {
        return dimensionKey;
    }

    public Block surface() {
        return surface;
    }

    public int surfaceDepth() {
        return surfaceDepth;
    }

    public Block subsurface() {
        return subsurface;
    }

    public int subsurfaceDepth() {
        return subsurfaceDepth;
    }

    public Block filler() {
        return filler;
    }

    public Optional<Block> rareOre() {
        return rareOre == Blocks.AIR ? Optional.empty() : Optional.of(rareOre);
    }

    public float rareOreChance() {
        return rareOreChance;
    }

    public Optional<Block> laseriteBlock() {
        return laseriteBlock;
    }

    public int averageHeight() {
        return averageHeight;
    }

    public int maxDeviation() {
        return maxDeviation;
    }

    public int octaves() {
        return octaves;
    }

    public double scale() {
        return scale;
    }

    public double frequency() {
        return frequency;
    }

    public double amplitude() {
        return amplitude;
    }

    public boolean smoothenTerrain() {
        return smoothenTerrain;
    }

    public CraterSettings craterSettings() {
        return craterSettings;
    }

    public static Optional<GalPlanetTerrainProfile> forDimension(String dimensionId) {
        if (dimensionId.equals(GalUniverse.EARTH.dimensionId())) {
            return Optional.empty();
        }
        return Optional.ofNullable(BY_DIMENSION.get(dimensionId));
    }

    private static GalPlanetTerrainProfile moon() {
        return base(
                        "galactifun:moon",
                        block("minecraft:light_gray_concrete_powder"),
                        2,
                        Blocks.ANDESITE,
                        6,
                        Blocks.STONE,
                        Blocks.GOLD_ORE,
                        0.02f,
                        50,
                        30)
                .craters(CraterSettings.DEFAULT)
                .build();
    }

    private static GalPlanetTerrainProfile mars() {
        return base(
                        "galactifun:mars",
                        Blocks.RED_SAND,
                        2,
                        Blocks.TERRACOTTA,
                        6,
                        Blocks.STONE,
                        Blocks.AIR,
                        0f,
                        68,
                        28)
                .craters(CraterSettings.DEFAULT)
                .smoothen(true)
                .build();
    }

    private static GalPlanetTerrainProfile venus() {
        return base(
                        "galactifun:venus",
                        block("minecraft:yellow_terracotta"),
                        2,
                        Blocks.MAGMA_BLOCK,
                        4,
                        Blocks.NETHERRACK,
                        Blocks.AIR,
                        0f,
                        72,
                        20)
                .build();
    }

    private static GalPlanetTerrainProfile io() {
        return venus().withDimension("galactifun:io");
    }

    private static GalPlanetTerrainProfile titan() {
        return base(
                        "galactifun:titan",
                        Blocks.PACKED_ICE,
                        2,
                        Blocks.BLUE_ICE,
                        6,
                        Blocks.SNOW_BLOCK,
                        Blocks.AIR,
                        0f,
                        64,
                        18)
                .laserite(registryBlock(Materials.LASERITE_ORE))
                .build();
    }

    private static GalPlanetTerrainProfile iceWorld(String dim, int averageHeight) {
        return base(
                        dim,
                        Blocks.SNOW_BLOCK,
                        1,
                        Blocks.BLUE_ICE,
                        4,
                        Blocks.ICE,
                        Blocks.AIR,
                        0f,
                        averageHeight,
                        8)
                .build();
    }

    private static GalPlanetTerrainProfile orbit() {
        return base(
                        "galactifun:earth_orbit",
                        Blocks.END_STONE,
                        1,
                        Blocks.END_STONE,
                        3,
                        Blocks.END_STONE,
                        Blocks.AIR,
                        0f,
                        80,
                        5)
                .build();
    }

    private GalPlanetTerrainProfile withDimension(String dim) {
        return new GalPlanetTerrainProfile(
                dim,
                surface,
                surfaceDepth,
                subsurface,
                subsurfaceDepth,
                filler,
                rareOre,
                rareOreChance,
                laseriteBlock,
                averageHeight,
                maxDeviation,
                octaves,
                scale,
                frequency,
                amplitude,
                smoothenTerrain,
                craterSettings);
    }

    private static Builder base(
            String dim,
            Block surface,
            int surfaceDepth,
            Block subsurface,
            int subsurfaceDepth,
            Block filler,
            Block rareOre,
            float rareOreChance,
            int averageHeight,
            int maxDeviation) {
        return new Builder(
                dim,
                surface,
                surfaceDepth,
                subsurface,
                subsurfaceDepth,
                filler,
                rareOre,
                rareOreChance,
                averageHeight,
                maxDeviation);
    }

    private static final class Builder {
        private final String dimensionKey;
        private final Block surface;
        private final int surfaceDepth;
        private final Block subsurface;
        private final int subsurfaceDepth;
        private final Block filler;
        private final Block rareOre;
        private final float rareOreChance;
        private final int averageHeight;
        private final int maxDeviation;
        private Optional<Block> laserite = Optional.empty();
        private int octaves = 8;
        private double scale = 0.01;
        private double frequency = 0.5;
        private double amplitude = 0.5;
        private boolean smoothen;
        private CraterSettings craters;

        private Builder(
                String dimensionKey,
                Block surface,
                int surfaceDepth,
                Block subsurface,
                int subsurfaceDepth,
                Block filler,
                Block rareOre,
                float rareOreChance,
                int averageHeight,
                int maxDeviation) {
            this.dimensionKey = dimensionKey;
            this.surface = surface;
            this.surfaceDepth = surfaceDepth;
            this.subsurface = subsurface;
            this.subsurfaceDepth = subsurfaceDepth;
            this.filler = filler;
            this.rareOre = rareOre;
            this.rareOreChance = rareOreChance;
            this.averageHeight = averageHeight;
            this.maxDeviation = maxDeviation;
        }

        Builder laserite(Block block) {
            this.laserite = Optional.ofNullable(block);
            return this;
        }

        Builder craters(CraterSettings settings) {
            this.craters = settings;
            return this;
        }

        Builder smoothen(boolean value) {
            this.smoothen = value;
            return this;
        }

        GalPlanetTerrainProfile build() {
            return new GalPlanetTerrainProfile(
                    dimensionKey,
                    surface,
                    surfaceDepth,
                    subsurface,
                    subsurfaceDepth,
                    filler,
                    rareOre,
                    rareOreChance,
                    laserite,
                    averageHeight,
                    maxDeviation,
                    octaves,
                    scale,
                    frequency,
                    amplitude,
                    smoothen,
                    craters);
        }
    }

    private static Block block(String id) {
        return BuiltInRegistries.BLOCK.getValue(Identifier.parse(id));
    }

    private static Block registryBlock(SlimefunItemId itemId) {
        Identifier blockId = Identifier.parse(itemId.namespace() + ":" + itemId.path());
        return BuiltInRegistries.BLOCK.getValue(blockId);
    }
}
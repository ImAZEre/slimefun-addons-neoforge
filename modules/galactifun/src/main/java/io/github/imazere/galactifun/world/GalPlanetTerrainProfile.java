package io.github.imazere.galactifun.world;

import java.util.Map;
import java.util.Optional;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import io.github.imazere.galactifun.universe.GalUniverse;

/** Surface palette per alien dimension (upstream {@code SimpleAlienWorld} materials). */
public final class GalPlanetTerrainProfile {
    private static final Map<String, GalPlanetTerrainProfile> BY_DIMENSION =
            Map.ofEntries(
                    Map.entry("galactifun:moon", moon()),
                    Map.entry("galactifun:mars", mars()),
                    Map.entry("galactifun:venus", venus()),
                    Map.entry("galactifun:io", io()),
                    Map.entry("galactifun:titan", titan()),
                    Map.entry("galactifun:europa", iceWorld()),
                    Map.entry("galactifun:enceladus", iceWorld()),
                    Map.entry("galactifun:earth_orbit", orbit()));

    private final Block surface;
    private final int surfaceDepth;
    private final Block subsurface;
    private final int subsurfaceDepth;
    private final Block rareOre;
    private final float rareOreChance;

    private GalPlanetTerrainProfile(
            Block surface,
            int surfaceDepth,
            Block subsurface,
            int subsurfaceDepth,
            Block rareOre,
            float rareOreChance) {
        this.surface = surface;
        this.surfaceDepth = surfaceDepth;
        this.subsurface = subsurface;
        this.subsurfaceDepth = subsurfaceDepth;
        this.rareOre = rareOre;
        this.rareOreChance = rareOreChance;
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

    public Optional<Block> rareOre() {
        return rareOre == Blocks.AIR ? Optional.empty() : Optional.of(rareOre);
    }

    public float rareOreChance() {
        return rareOreChance;
    }

    public static Optional<GalPlanetTerrainProfile> forDimension(String dimensionId) {
        if (dimensionId.equals(GalUniverse.EARTH.dimensionId())) {
            return Optional.empty();
        }
        return Optional.ofNullable(BY_DIMENSION.get(dimensionId));
    }

    private static GalPlanetTerrainProfile moon() {
        return new GalPlanetTerrainProfile(
                block("minecraft:light_gray_concrete_powder"),
                2,
                Blocks.ANDESITE,
                6,
                Blocks.GOLD_ORE,
                0.02f);
    }

    private static GalPlanetTerrainProfile mars() {
        return new GalPlanetTerrainProfile(Blocks.RED_SAND, 2, Blocks.TERRACOTTA, 6, Blocks.AIR, 0f);
    }

    private static GalPlanetTerrainProfile venus() {
        return new GalPlanetTerrainProfile(
                block("minecraft:yellow_terracotta"), 2, Blocks.MAGMA_BLOCK, 4, Blocks.AIR, 0f);
    }

    private static GalPlanetTerrainProfile io() {
        return venus();
    }

    private static GalPlanetTerrainProfile titan() {
        return new GalPlanetTerrainProfile(Blocks.PACKED_ICE, 2, Blocks.BLUE_ICE, 6, Blocks.AIR, 0f);
    }

    private static GalPlanetTerrainProfile iceWorld() {
        return new GalPlanetTerrainProfile(Blocks.SNOW_BLOCK, 1, Blocks.BLUE_ICE, 4, Blocks.AIR, 0f);
    }

    private static GalPlanetTerrainProfile orbit() {
        return new GalPlanetTerrainProfile(Blocks.END_STONE, 1, Blocks.END_STONE, 3, Blocks.AIR, 0f);
    }

    private static Block block(String id) {
        return BuiltInRegistries.BLOCK.getValue(Identifier.parse(id));
    }
}
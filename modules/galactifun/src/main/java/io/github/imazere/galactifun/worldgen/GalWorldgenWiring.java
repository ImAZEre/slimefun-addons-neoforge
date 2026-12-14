package io.github.imazere.galactifun.worldgen;

import java.util.List;

import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.Relics;
import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalUniverse;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.worldgen.OreFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.StructureFeatureDefinition;

/** Upstream {@code FallenSatellitePopulator} + Mars meteor markers via core worldgen registry. */
public final class GalWorldgenWiring {
    private GalWorldgenWiring() {}

    public static void register(SlimefunApi api) {
        List<String> alienDimensions =
                GalUniverse.travelDestinations().stream().map(GalPlanet::dimensionId).toList();

        var satellite =
                StructureFeatureDefinition.builder(Relics.FALLEN_SATELLITE_RELIC)
                        .schematicId("galactifun:fallen_satellite")
                        .placeBlock("galactifun:fallen_satellite_relic")
                        .rarityWeight(200)
                        .yRange(48, 128);
        alienDimensions.forEach(satellite::dimension);
        api.worldgen().registerStructure(satellite.build());

        var solar =
                StructureFeatureDefinition.builder(Relics.BROKEN_SOLAR_PANEL_RELIC)
                        .schematicId("galactifun:broken_solar_panel")
                        .placeBlock("galactifun:broken_solar_panel_relic")
                        .rarityWeight(400)
                        .yRange(48, 128);
        alienDimensions.forEach(solar::dimension);
        api.worldgen().registerStructure(solar.build());

        api.worldgen()
                .registerOre(
                        OreFeatureDefinition.builder(Materials.FALLEN_METEOR)
                                .veinSize(3)
                                .countPerChunk(1)
                                .yRange(16, 120)
                                .replaceBlock("minecraft:stone")
                                .dimension("galactifun:mars")
                                .dimension("galactifun:moon")
                                .build());
        api.worldgen()
                .registerOre(
                        OreFeatureDefinition.builder(Materials.LASERITE_ORE)
                                .veinSize(4)
                                .countPerChunk(2)
                                .yRange(20, 80)
                                .replaceBlock("minecraft:packed_ice")
                                .dimension("galactifun:titan")
                                .build());
    }
}
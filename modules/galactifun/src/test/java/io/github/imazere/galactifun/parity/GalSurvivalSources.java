package io.github.imazere.galactifun.parity;

import java.util.HashSet;
import java.util.Set;

import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.Relics;
import io.github.imazere.galactifun.world.GalAlienCatalog;
import io.github.imazere.galactifun.world.GalWorldMaterialMappings;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Survival seeds for Galactifun reachability (world + aliens + core catalog). */
public final class GalSurvivalSources {
    private static final Set<String> CATALOG_STARTERS =
            Set.of(
                    "aluminum_ingot",
                    "magnesium_dust",
                    "zinc_dust",
                    "tin_dust",
                    "aluminum_dust",
                    "silicon",
                    "gold_24k_block",
                    "compressed_carbon",
                    "steel_plate",
                    "reinforced_alloy_ingot",
                    "electric_motor",
                    "lead_ingot",
                    "copper_ingot",
                    "solder_ingot",
                    "oil_bucket",
                    "cooling_unit",
                    "heating_coil",
                    "programmable_android_miner",
                    "block_placer");

    private GalSurvivalSources() {}

    public static Set<SlimefunItemId> forReachability(SlimefunApi api) {
        GalWorldMaterialMappings.bootstrap();
        Set<SlimefunItemId> sources = new HashSet<>();
        IngredientCatalog catalog = api.catalog();
        for (String path : CATALOG_STARTERS) {
            SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
            if (catalog.get(id).isPresent() || api.items().contains(id)) {
                sources.add(id);
            }
        }
        for (var mapping : GalWorldMaterialMappings.all()) {
            sources.add(mapping.drop());
        }
        sources.addAll(worldMaterialBlocks());
        sources.addAll(GalAlienCatalog.survivalDropIds());
        sources.add(Relics.BROKEN_SOLAR_PANEL_RELIC);
        sources.add(Relics.FALLEN_SATELLITE_RELIC);
        sources.add(Gases.OXYGEN);
        sources.add(Gases.NITROGEN);
        sources.add(Gases.CARBON_DIOXIDE);
        sources.add(Gases.WATER);
        sources.add(Gases.HELIUM);
        sources.add(Gases.ARGON);
        sources.add(Gases.METHANE);
        sources.add(Gases.HYDROCARBONS);
        sources.add(Gases.HYDROGEN);
        sources.add(Gases.AMMONIA);
        return Set.copyOf(sources);
    }

    private static Set<SlimefunItemId> worldMaterialBlocks() {
        return Set.of(
                Materials.MOON_DUST,
                Materials.MOON_ROCK,
                Materials.MARS_DUST,
                Materials.MARS_ROCK,
                Materials.DRY_ICE,
                Materials.METHANE_ICE,
                Materials.SULFUR_BLOCK,
                Materials.VENTSTONE,
                Materials.FALLEN_METEOR,
                Materials.MOON_CHEESE,
                Materials.LASERITE_ORE,
                Materials.MUNPOWDER);
    }
}
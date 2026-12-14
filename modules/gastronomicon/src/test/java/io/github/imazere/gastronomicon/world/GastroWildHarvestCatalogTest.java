package io.github.imazere.gastronomicon.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.items.Crops;

class GastroWildHarvestCatalogTest {
    @Test
    void temperateGrassTableIncludesBarleySeeds() {
        WeightedGastroLoot loot =
                GastroWildHarvestCatalog.blockLoot(
                        net.minecraft.world.level.block.Blocks.SHORT_GRASS, GastroClimate.TEMPERATE);
        assertNotNull(loot);
        int hits = 0;
        for (int i = 0; i < 500; i++) {
            if (Crops.BARLEY_SEEDS.equals(loot.pick(net.minecraft.util.RandomSource.create(42L + i)))) {
                hits++;
            }
        }
        assertTrue(hits > 0);
    }

    @Test
    void mobTableMapsSquidToRawSquid() {
        assertEquals(
                Crops.RAW_SQUID,
                GastroWildHarvestCatalog.mobLoot(
                                net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getValue(
                                        net.minecraft.resources.Identifier.parse("minecraft:squid")))
                        .pick(net.minecraft.util.RandomSource.create(1L)));
    }
}
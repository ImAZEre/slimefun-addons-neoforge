package io.github.imazere.galactifun.catalog;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

class GalCatalogSeedsTest {
    @Test
    void registersOilBucketAliasForElectrolyzerRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        GalCatalogSeeds.register(api);
        assertTrue(api.catalog().get(SlimefunItemId.parse("slimefun:oil_bucket")).isPresent());
    }
}
package io.github.imazere.galactifun.catalog;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.IngredientCategory;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Extra catalog ids Galactifun recipes expect beyond {@code CoreCatalogSeeds}. */
public final class GalCatalogSeeds {
    private GalCatalogSeeds() {}

    public static void register(SlimefunApi api) {
        var catalog = api.catalog();
        SlimefunItemId oilBucket = SlimefunItemId.parse("slimefun:oil_bucket");
        if (catalog.get(oilBucket).isEmpty()) {
            catalog.register(oilBucket, IngredientCategory.MISC, "Bucket of Oil");
            catalog.materialize(api.items());
        }
    }
}
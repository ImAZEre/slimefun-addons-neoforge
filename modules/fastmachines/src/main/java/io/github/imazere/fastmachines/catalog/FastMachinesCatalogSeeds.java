package io.github.imazere.fastmachines.catalog;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.IngredientCategory;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Optional-addon catalog stand-ins for upstream FastMachines crafts (InfinityExpansion DATA_INFUSER, etc.).
 */
public final class FastMachinesCatalogSeeds {
    public static final SlimefunItemId INFINITY_EXPANSION_DATA_INFUSER =
            SlimefunItemId.parse("infinityexpansion:data_infuser");

    private FastMachinesCatalogSeeds() {}

    public static void register(SlimefunApi api) {
        var catalog = api.catalog();
        if (catalog.get(INFINITY_EXPANSION_DATA_INFUSER).isEmpty()) {
            catalog.register(INFINITY_EXPANSION_DATA_INFUSER, IngredientCategory.MISC, "Mob Data Infuser");
            catalog.materialize(api.items());
        }
    }
}
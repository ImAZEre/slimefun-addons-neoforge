package io.github.imazere.foxymachines.items;

/** Bukkit SlimefunItems id → core {@link io.github.imazere.slimefun.api.catalog.IngredientCatalog} paths. */
final class FoxyCatalogPaths {
    private FoxyCatalogPaths() {}

    static String resolve(String path) {
        return switch (path) {
            case "staff_fire" -> "staff_elemental_fire";
            case "staff_wind" -> "staff_elemental_wind";
            case "lightning_rune" -> "ancient_rune_lightning";
            default -> path;
        };
    }
}
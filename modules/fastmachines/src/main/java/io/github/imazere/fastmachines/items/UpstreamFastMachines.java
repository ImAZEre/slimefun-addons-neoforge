package io.github.imazere.fastmachines.items;

import java.util.List;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream FastMachines materials + core machines from
 * https://github.com/GuizhanCraft/FastMachines FMItems.kt (property-name IDs).
 */
public final class UpstreamFastMachines {
    public static final int ITEM_COUNT = 12;

    public static final SlimefunItemId ETERNAL_FIRE = id("eternal_fire");
    public static final SlimefunItemId FAST_CORE = id("fast_core");
    public static final SlimefunItemId STACKED_ANCIENT_PEDESTAL = id("stacked_ancient_pedestal");
    public static final SlimefunItemId FAST_CRAFTING_TABLE = id("fast_crafting_table");
    public static final SlimefunItemId FAST_ENHANCED_CRAFTING_TABLE = id("fast_enhanced_crafting_table");
    public static final SlimefunItemId FAST_GRIND_STONE = id("fast_grind_stone");
    public static final SlimefunItemId FAST_JUICER = id("fast_juicer");
    public static final SlimefunItemId FAST_ORE_CRUSHER = id("fast_ore_crusher");
    public static final SlimefunItemId FAST_ORE_WASHER = id("fast_ore_washer");
    public static final SlimefunItemId FAST_COMPRESSOR = id("fast_compressor");
    public static final SlimefunItemId FAST_PRESSURE_CHAMBER = id("fast_pressure_chamber");
    public static final SlimefunItemId FAST_ANCIENT_ALTAR = id("fast_ancient_altar");

    private UpstreamFastMachines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(ETERNAL_FIRE, "Eternal Fire"));
        bridge.registerBoundItem(items, new SlimefunItem(FAST_CORE, "Fast Core"));
        bridge.registerBoundBlock(items, new SlimefunItem(STACKED_ANCIENT_PEDESTAL, "Stacked Ancient Pedestal"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_CRAFTING_TABLE, "Fast Crafting Table"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_ENHANCED_CRAFTING_TABLE, "Fast Enhanced Crafting Table"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_GRIND_STONE, "Fast Grind Stone"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_JUICER, "Fast Juicer"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_ORE_CRUSHER, "Fast Ore Crusher"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_ORE_WASHER, "Fast Ore Washer"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_COMPRESSOR, "Fast Compressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_PRESSURE_CHAMBER, "Fast Pressure Chamber"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_ANCIENT_ALTAR, "Fast Ancient Altar"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId smallCap = catalogId(catalog, "small_capacitor");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");

        recipes.register(new SlimefunRecipe(ETERNAL_FIRE, RecipeType.MAGIC_WORKBENCH, List.of(motor)));
        recipes.register(new SlimefunRecipe(FAST_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(smallCap)));
        recipes.register(new SlimefunRecipe(STACKED_ANCIENT_PEDESTAL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAST_CORE)));
        recipes.register(new SlimefunRecipe(FAST_CRAFTING_TABLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAST_CORE)));
        recipes.register(new SlimefunRecipe(FAST_ENHANCED_CRAFTING_TABLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAST_CORE, motor)));
        recipes.register(new SlimefunRecipe(FAST_GRIND_STONE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAST_CORE)));
        recipes.register(new SlimefunRecipe(FAST_JUICER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAST_CORE)));
        recipes.register(new SlimefunRecipe(FAST_ORE_CRUSHER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAST_CORE, motor)));
        recipes.register(new SlimefunRecipe(FAST_ORE_WASHER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAST_CORE)));
        recipes.register(new SlimefunRecipe(FAST_COMPRESSOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAST_CORE, motor)));
        recipes.register(new SlimefunRecipe(FAST_PRESSURE_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FAST_CORE)));
        recipes.register(new SlimefunRecipe(FAST_ANCIENT_ALTAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STACKED_ANCIENT_PEDESTAL, FAST_CORE)));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FastMachines.MOD_ID, path);
    }
}

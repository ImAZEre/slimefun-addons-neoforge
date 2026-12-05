package io.github.imazere.fluffymachines.items;

import java.util.Collections;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * FluffyMachines placeable machines / components (first slice + deepen).
 *
 * <p>Logical tick/energy for selected machines is wired via
 * {@link io.github.imazere.fluffymachines.machines.MachineBehaviors}. World BlockEntity
 * placement still does not auto-spawn instances.
 */
public final class Machines {
    public static final SlimefunItemId AUTO_CRAFTING_TABLE = id("auto_crafting_table");
    public static final SlimefunItemId WATER_SPRINKLER = id("water_sprinkler");
    public static final SlimefunItemId GENERATOR_CORE = id("generator_core");
    public static final SlimefunItemId MINI_FLUFFY_BARREL = id("mini_fluffy_barrel");
    public static final SlimefunItemId DUST_FABRICATOR = id("dust_fabricator");
    public static final SlimefunItemId TABLE_SAW = id("table_saw");
    public static final SlimefunItemId AUTO_ANCIENT_ALTAR = id("auto_ancient_altar");
    public static final SlimefunItemId CHARGING_BENCH = id("charging_bench");
    public static final SlimefunItemId BACKPACK_LOADER = id("backpack_loader");

    private Machines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(AUTO_CRAFTING_TABLE, "Auto Crafting Table"));
        bridge.registerBoundBlock(items, item(WATER_SPRINKLER, "Water Sprinkler"));
        bridge.registerBoundBlock(items, item(GENERATOR_CORE, "Generator Core"));
        bridge.registerBoundBlock(items, item(MINI_FLUFFY_BARREL, "Mini Fluffy Barrel"));
        bridge.registerBoundBlock(items, item(DUST_FABRICATOR, "Dust Fabricator"));
        bridge.registerBoundBlock(items, item(TABLE_SAW, "Table Saw"));
        bridge.registerBoundBlock(items, item(AUTO_ANCIENT_ALTAR, "Auto Ancient Altar"));
        bridge.registerBoundBlock(items, item(CHARGING_BENCH, "Charging Bench"));
        bridge.registerBoundBlock(items, item(BACKPACK_LOADER, "Backpack Loader"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Crafting stubs: upstream recipes need Slimefun core motors/capacitors — TODO
        recipes.register(new SlimefunRecipe(
                AUTO_CRAFTING_TABLE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                WATER_SPRINKLER, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                GENERATOR_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                MINI_FLUFFY_BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                DUST_FABRICATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                TABLE_SAW, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                AUTO_ANCIENT_ALTAR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                CHARGING_BENCH, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                BACKPACK_LOADER, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FluffyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}

package io.github.imazere.betternucleargenerator.items;

import java.util.List;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream Better-Nuclear-Generator catalog from
 * https://github.com/CAPS123987/Better-Nuclear-Generator Items.java.
 */
public final class UpstreamReactor {
    public static final int ITEM_COUNT = 13;

    public static final SlimefunItemId REACTOR_CORE = id("reactor_core");
    public static final SlimefunItemId HEAT_SENSOR = id("heat_sensor");
    public static final SlimefunItemId REACTOR_STOP = id("reactor_stop");
    public static final SlimefunItemId HEATED_COOLANT = id("heated_coolant");
    public static final SlimefunItemId SUPER_FREEZER = id("super_freezer");
    public static final SlimefunItemId LEAD_BLOCK = id("lead_block");
    public static final SlimefunItemId LEAD_GLASS = id("lead_glass");
    public static final SlimefunItemId BORIUM_ROD = id("borium_rod");
    public static final SlimefunItemId BORIUM = id("borium");
    public static final SlimefunItemId GRAPHITE = id("graphite");
    public static final SlimefunItemId REACTOR_INPUT = id("reactor_input");
    public static final SlimefunItemId REACTOR_OUTPUT = id("reactor_output");
    // REACTOR_HATCH also upstream; keep as +1 if room — included below as BoundBlock
    public static final SlimefunItemId REACTOR_HATCH = id("reactor_hatch");

    private UpstreamReactor() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, BORIUM, "Borium");
        registerItem(bridge, items, GRAPHITE, "Graphite");
        registerItem(bridge, items, HEATED_COOLANT, "Heated Coolant");
        registerItem(bridge, items, BORIUM_ROD, "Borium Rod");
        registerBlock(bridge, items, LEAD_BLOCK, "Lead Block");
        registerBlock(bridge, items, LEAD_GLASS, "Lead Glass");
        registerBlock(bridge, items, HEAT_SENSOR, "Heat Sensor");
        registerBlock(bridge, items, REACTOR_STOP, "Reactor Stop");
        registerBlock(bridge, items, REACTOR_INPUT, "Reactor Input");
        registerBlock(bridge, items, REACTOR_OUTPUT, "Reactor Output");
        registerBlock(bridge, items, REACTOR_HATCH, "Reactor Hatch");
        registerMachine(bridge, items, SUPER_FREEZER, "Super Freezer");
        registerMachine(bridge, items, REACTOR_CORE, "Reactor Core");
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId lead = catalogId(catalog, "lead_ingot");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId magnet = catalogId(catalog, "electromagnet");

        recipes.register(new SlimefunRecipe(BORIUM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GRAPHITE)));
        recipes.register(new SlimefunRecipe(GRAPHITE, RecipeType.SMELTERY, List.of(lead)));
        recipes.register(new SlimefunRecipe(LEAD_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(lead, lead, lead)));
        recipes.register(new SlimefunRecipe(LEAD_GLASS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LEAD_BLOCK)));
        recipes.register(new SlimefunRecipe(BORIUM_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BORIUM, lead)));
        recipes.register(new SlimefunRecipe(HEAT_SENSOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LEAD_GLASS)));
        recipes.register(new SlimefunRecipe(REACTOR_STOP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LEAD_BLOCK, GRAPHITE)));
        recipes.register(new SlimefunRecipe(SUPER_FREEZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor, magnet)));
        recipes.register(new SlimefunRecipe(REACTOR_HATCH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(lead, motor, magnet)));
        recipes.register(new SlimefunRecipe(REACTOR_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LEAD_BLOCK, magnet)));
        recipes.register(new SlimefunRecipe(REACTOR_INPUT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LEAD_BLOCK, motor)));
        recipes.register(new SlimefunRecipe(REACTOR_OUTPUT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LEAD_BLOCK, motor)));
        recipes.register(new SlimefunRecipe(HEATED_COOLANT, RecipeType.NULL, java.util.Collections.emptyList()));
    }

    private static void registerItem(MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId itemId, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(itemId, name));
    }

    private static void registerBlock(MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId itemId, String name) {
        bridge.registerBoundBlock(items, new SlimefunItem(itemId, name));
    }

    private static void registerMachine(MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId itemId, String name) {
        bridge.registerBoundMachine(items, new SlimefunItem(itemId, name));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(BetterNuclearGenerator.MOD_ID, path);
    }
}

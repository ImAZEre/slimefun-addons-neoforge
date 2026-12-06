package io.github.imazere.transcendence.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.transcendence.TranscEndence;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream TranscEndence catalog from
 * https://github.com/Alessio-Colombo/TranscEndence TEItems.java.
 */
public final class UpstreamEndence {
    public static final int ITEM_COUNT = 34;

    public static final SlimefunItemId TE_INFO = id("te_info");
    public static final SlimefunItemId QUIRP_UP = id("quirp_up");
    public static final SlimefunItemId QUIRP_DOWN = id("quirp_down");
    public static final SlimefunItemId QUIRP_LEFT = id("quirp_left");
    public static final SlimefunItemId QUIRP_RIGHT = id("quirp_right");
    public static final SlimefunItemId QUIRPCONDENSATE = id("quirpcondensate");
    public static final SlimefunItemId UNSTABLEINGOT = id("unstableingot");
    public static final SlimefunItemId UNSTABLEINGOT2 = id("unstableingot2");
    public static final SlimefunItemId UNSTABLEINGOT3 = id("unstableingot3");
    public static final SlimefunItemId UNSTABLEINGOT4 = id("unstableingot4");
    public static final SlimefunItemId ZOT_UP = id("zot_up");
    public static final SlimefunItemId ZOT_DOWN = id("zot_down");
    public static final SlimefunItemId ZOT_LEFT = id("zot_left");
    public static final SlimefunItemId ZOT_RIGHT = id("zot_right");
    public static final SlimefunItemId ZOT_UP_2 = id("zot_up_2");
    public static final SlimefunItemId ZOT_DOWN_2 = id("zot_down_2");
    public static final SlimefunItemId ZOT_LEFT_2 = id("zot_left_2");
    public static final SlimefunItemId ZOT_RIGHT_2 = id("zot_right_2");
    public static final SlimefunItemId STABLEINGOT = id("stableingot");
    public static final SlimefunItemId STABLEBLOCK = id("stableblock");
    public static final SlimefunItemId DAXI_STRENGTH = id("daxi_strength");
    public static final SlimefunItemId DAXI_ABSORPTION = id("daxi_absorption");
    public static final SlimefunItemId DAXI_FORTITUDE = id("daxi_fortitude");
    public static final SlimefunItemId DAXI_SATURATION = id("daxi_saturation");
    public static final SlimefunItemId DAXI_REGENERATION = id("daxi_regeneration");
    public static final SlimefunItemId VERTICAL_POLARIZER = id("vertical_polarizer");
    public static final SlimefunItemId HORIZONTAL_POLARIZER = id("horizontal_polarizer");
    public static final SlimefunItemId NANOBOT_CRAFTER = id("nanobot_crafter");
    public static final SlimefunItemId QUIRP_OSCILLATOR = id("quirp_oscillator");
    public static final SlimefunItemId QUIRP_ANNIHILATOR = id("quirp_annihilator");
    public static final SlimefunItemId QUIRP_CYCLER = id("quirp_cycler");
    public static final SlimefunItemId STABILIZER = id("stabilizer");
    public static final SlimefunItemId QUIRP_SCATTERER = id("quirp_scatterer");
    public static final SlimefunItemId ZOT_OVERLOADER = id("zot_overloader");

    private UpstreamEndence() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, TE_INFO, "TranscEndence Info");
        registerItem(bridge, items, QUIRP_UP, "Quirp Up");
        registerItem(bridge, items, QUIRP_DOWN, "Quirp Down");
        registerItem(bridge, items, QUIRP_LEFT, "Quirp Left");
        registerItem(bridge, items, QUIRP_RIGHT, "Quirp Right");
        registerItem(bridge, items, QUIRPCONDENSATE, "Quirp Condensate");
        registerItem(bridge, items, UNSTABLEINGOT, "Unstable Ingot");
        registerItem(bridge, items, UNSTABLEINGOT2, "Unstable Ingot 75%");
        registerItem(bridge, items, UNSTABLEINGOT3, "Unstable Ingot 50%");
        registerItem(bridge, items, UNSTABLEINGOT4, "Unstable Ingot 25%");
        registerItem(bridge, items, ZOT_UP, "Zot Up");
        registerItem(bridge, items, ZOT_DOWN, "Zot Down");
        registerItem(bridge, items, ZOT_LEFT, "Zot Left");
        registerItem(bridge, items, ZOT_RIGHT, "Zot Right");
        registerItem(bridge, items, ZOT_UP_2, "Zot Up (Full)");
        registerItem(bridge, items, ZOT_DOWN_2, "Zot Down (Full)");
        registerItem(bridge, items, ZOT_LEFT_2, "Zot Left (Full)");
        registerItem(bridge, items, ZOT_RIGHT_2, "Zot Right (Full)");
        registerItem(bridge, items, STABLEINGOT, "Stable Ingot");
        registerBlock(bridge, items, STABLEBLOCK, "Stable Block");
        registerItem(bridge, items, DAXI_STRENGTH, "Daxi (S)");
        registerItem(bridge, items, DAXI_ABSORPTION, "Daxi (A)");
        registerItem(bridge, items, DAXI_FORTITUDE, "Daxi (F)");
        registerItem(bridge, items, DAXI_SATURATION, "Daxi (H)");
        registerItem(bridge, items, DAXI_REGENERATION, "Daxi (R)");
        registerItem(bridge, items, VERTICAL_POLARIZER, "Vertical Polarizer");
        registerItem(bridge, items, HORIZONTAL_POLARIZER, "Horizontal Polarizer");
        registerMachine(bridge, items, NANOBOT_CRAFTER, "Nanobot Crafter");
        registerMachine(bridge, items, QUIRP_OSCILLATOR, "Quirp Oscillator");
        registerMachine(bridge, items, QUIRP_ANNIHILATOR, "Quirp Annihilator");
        registerMachine(bridge, items, QUIRP_CYCLER, "Quirp Cycler");
        registerMachine(bridge, items, STABILIZER, "Stabilizer");
        registerMachine(bridge, items, QUIRP_SCATTERER, "Quirp Scatterer");
        registerMachine(bridge, items, ZOT_OVERLOADER, "Zot Overloader");
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId reinforced = catalogId(catalog, "reinforced_alloy_ingot");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");

        recipes.register(new SlimefunRecipe(TE_INFO, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(QUIRP_UP, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(QUIRP_DOWN, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(QUIRP_LEFT, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(QUIRP_RIGHT, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(QUIRPCONDENSATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_UP, QUIRP_DOWN)));
        recipes.register(new SlimefunRecipe(UNSTABLEINGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRPCONDENSATE, reinforced)));
        recipes.register(new SlimefunRecipe(UNSTABLEINGOT2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(UNSTABLEINGOT)));
        recipes.register(new SlimefunRecipe(UNSTABLEINGOT3, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(UNSTABLEINGOT2)));
        recipes.register(new SlimefunRecipe(UNSTABLEINGOT4, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(UNSTABLEINGOT3)));
        recipes.register(new SlimefunRecipe(STABLEINGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(UNSTABLEINGOT4, STABILIZER)));
        recipes.register(new SlimefunRecipe(STABLEBLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STABLEINGOT, STABLEINGOT)));
        recipes.register(new SlimefunRecipe(ZOT_UP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_UP, QUIRPCONDENSATE)));
        recipes.register(new SlimefunRecipe(ZOT_DOWN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_DOWN, QUIRPCONDENSATE)));
        recipes.register(new SlimefunRecipe(ZOT_LEFT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_LEFT, QUIRPCONDENSATE)));
        recipes.register(new SlimefunRecipe(ZOT_RIGHT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_RIGHT, QUIRPCONDENSATE)));
        recipes.register(new SlimefunRecipe(ZOT_UP_2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ZOT_UP)));
        recipes.register(new SlimefunRecipe(ZOT_DOWN_2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ZOT_DOWN)));
        recipes.register(new SlimefunRecipe(ZOT_LEFT_2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ZOT_LEFT)));
        recipes.register(new SlimefunRecipe(ZOT_RIGHT_2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ZOT_RIGHT)));
        recipes.register(new SlimefunRecipe(DAXI_STRENGTH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STABLEINGOT, ZOT_UP_2)));
        recipes.register(new SlimefunRecipe(DAXI_ABSORPTION, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STABLEINGOT, ZOT_DOWN_2)));
        recipes.register(new SlimefunRecipe(DAXI_FORTITUDE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STABLEINGOT, ZOT_LEFT_2)));
        recipes.register(new SlimefunRecipe(DAXI_SATURATION, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STABLEINGOT, ZOT_RIGHT_2)));
        recipes.register(new SlimefunRecipe(DAXI_REGENERATION, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STABLEINGOT, QUIRPCONDENSATE)));
        recipes.register(new SlimefunRecipe(VERTICAL_POLARIZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_UP, QUIRP_DOWN)));
        recipes.register(new SlimefunRecipe(HORIZONTAL_POLARIZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_LEFT, QUIRP_RIGHT)));
        recipes.register(new SlimefunRecipe(NANOBOT_CRAFTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STABLEBLOCK, motor)));
        recipes.register(new SlimefunRecipe(QUIRP_OSCILLATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor, largeCap)));
        recipes.register(new SlimefunRecipe(QUIRP_ANNIHILATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_OSCILLATOR, motor)));
        recipes.register(new SlimefunRecipe(QUIRP_CYCLER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_ANNIHILATOR)));
        recipes.register(new SlimefunRecipe(STABILIZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(QUIRP_CYCLER, reinforced)));
        recipes.register(new SlimefunRecipe(QUIRP_SCATTERER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STABILIZER, largeCap)));
        recipes.register(new SlimefunRecipe(ZOT_OVERLOADER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ZOT_UP_2, largeCap)));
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
        return new SlimefunItemId(TranscEndence.MOD_ID, path);
    }
}
